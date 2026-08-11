# athatomain

**A COBOL source analyzer and code translator, written in C/C++.**

`athatomain` (internal name `cobmain`) parses COBOL source into an abstract
syntax tree, can analyze/dump the parsed program structure, and can generate
target-language source (currently Java) from it. It is an experimental,
work-in-progress compiler-style toolchain, not a production-ready converter.

## Status

🚧 **Work in progress.** The lexer, parser, and AST are functional for a
large subset of COBOL. Static analysis (via the `-a` flag) and code
generation (via the `-g` flag) are experimental and incomplete — see
[Roadmap / known limitations](#roadmap--known-limitations) below, and see
[`tasklist.md`](tasklist.md) for the detailed, actively-maintained gap
analysis and translation strategy (generator internals, the runtime
library contract, and a suggested order of work).

## The Athato project

`athatomain` is the command-line core of a larger toolchain spanning three
repositories:

| Repo | Role |
|---|---|
| **[`athatomain`](.)** (this repo) | The C++ analyzer/generator itself — everything described below. |
| **[`AthJavaLib`](https://github.com/dpurandare/AthJavaLib)** | Source of the Java runtime library generated code compiles and runs against. Vendored into this repo at [`runtime/com/athato/`](runtime/com/athato/) — see [Samples & runtime library](#samples--runtime-library). |
| **[`AthatoUI`](https://github.com/dpurandare/AthatoUI)** | A Qt desktop IDE ("Ath10", branded *COBOL-Java Modernize*) — workspace/project management, a COBOL editor with syntax highlighting, one-click *Compile*/*Build All*, and a panel listing the generated Java. It does not do any analysis or generation itself; it drives `athatomain` as a child process (see [CLI contract with AthatoUI](#cli-contract-with-athatoui) below) and displays the results. |

`athatomain` has no knowledge of `AthatoUI` and works standalone from the
command line — the UI is an optional front end, not a dependency.

### CLI contract with AthatoUI

`AthatoUI` invokes this tool as a subprocess (`QProcess`), located via an
`ATHEXE` environment variable pointing at the compiled `athatomain`
binary, as:

```
athatomain -f<free|fixed> -t<target folder> -x <source file>
```

A few things worth knowing if you're changing the CLI in `cobmain.c`,
since `AthatoUI` depends on today's exact behavior:

- **The target folder already exists when `athatomain` is invoked** —
  `AthatoUI` creates a `java/` subdirectory under the project folder
  itself before launching the process and passes that full path via
  `-t`. `athatomain` should not need to create any directory of its own.
- **`-t`'s argument is passed two different ways** depending on which
  `AthatoUI` code path runs (`compileFile()` joins it as one token,
  `"-t"+path`; `buildAll()` passes it as two, `"-t" << path`). Both forms
  are standard `getopt` syntax (`cobmain.c` uses `getopt(argc, argv,
  "f:t:i:dagxhc:")`, which accepts an option's argument either attached
  or as the next token), so this is very likely not a functional problem
  on `athatomain`'s side — but it's unverified against a real build, and
  is tracked as a small fix-either-side item in `tasklist.md`.

## How it works

`athatomain` is a small compiler pipeline built with classic Unix compiler
tools (Flex/Lex and Bison/Yacc), implemented in C and C++:

```
COBOL source (.cbl/.cob)
        │
        ▼
  Lexer (token.l → lex.yy.c)      tokenizes COBOL source, handles
        │                         fixed/free format, copybooks, reserved words
        ▼
  Parser (token.y → y.tab.c)      builds an in-memory Abstract Syntax Tree
        │                         (Bison grammar for COBOL divisions/sections/
        │                          statements)
        ▼
      AST (ast/, proc/)          C++ classes representing COBOL constructs:
        │                         divisions, sections, data records, and every
        │                         PROCEDURE DIVISION statement (MOVE, PERFORM,
        │                         IF, COMPUTE, CALL, file I/O, …)
        │
        ├──▶ Analyzer (analysis/)   walks the AST and emits an XML
        │                           representation of the program (via the
        │                           bundled PugiXML library)
        │
        └──▶ Generator (jgen/)      walks the AST and emits target-language
                                     source (Java today; C#/C++ are stubbed
                                     as future targets) plus build files
```

`cobmain.c` is the program entry point: it initializes the reserved-word
table and AST machinery, parses CLI options, invokes `yyparse()`, and then
dispatches to the dump/analyze/generate steps based on the flags supplied.

## Repository layout

| Path | Contents |
|---|---|
| `token.l` | Flex/Lex lexer grammar for COBOL source (fixed & free format) |
| `token.y` | Bison/Yacc parser grammar; builds the AST while parsing |
| `lex.yy.c`, `y.tab.c`, `y.tab.h`, `y.output`, `y.vcg` | Generated lexer/parser output, checked in for convenience (see [Building](#building)) |
| `cobmain.c`, `cobmain.h` | Program entry point, CLI argument handling |
| `global.cpp`, `global.h` | Global state, symbol tables, shared helpers used across the parser and AST |
| `procglobal.cpp`, `procglobal.h` | Global state specific to PROCEDURE DIVISION processing |
| `ast/` | AST node classes for IDENTIFICATION/ENVIRONMENT/DATA DIVISION constructs — e.g. `CobFile`, `CobDataDivision`, `CobWorkingStorageSection`, `CobFileControl`, `CobFieldRecord`, `CobProject` |
| `proc/` | AST node classes for every PROCEDURE DIVISION statement — e.g. `CobStmtMove`, `CobStmtPerform`, `CobStmtIfElse`, `CobStmtCall`, `CobStmtRead`/`Write`/`Open`/`Close`, `CobStmtCompute`, `CobStmtEvaluate`, `CobParagraphDeclaration`, `CobSectionDeclaration` |
| `analysis/` | `Analyzer` class that walks the AST and produces an XML dump; bundles [PugiXML](https://pugixml.org/) (`pugixml.cpp/.hpp`) as vendored source |
| `jgen/` | Java code generator: `JGenerator` (AST → Java source), `JGenConfig` (generation configuration/options), `JMetaClass`/`JMetaField`/`JMetaMethod` (generated-code metamodel), `JBuildFileGenerator` (emits a build file for the generated project) |
| `util/` | Shared utilities: `ConfigIO` (simple `key=value` config file reader), `genutil` (general helpers), `hashmap` (C hash table), `reswords` (COBOL reserved-word table) |
| `nbproject/` | NetBeans C/C++ project files; also the source of the checked-in `Makefile`s |
| `.vscode/` | VS Code editor settings |
| `Makefile`, `.dep.inc` | Top-level Make entry point (delegates to `nbproject/Makefile-impl.mk`) |
| `runtime/com/athato/` | The Java runtime library (`com.athato.fileio` + `com.athato.util`) that generated Java code compiles and runs against — field/record wrapper types, file I/O, call support, intrinsic functions. See [Samples & runtime library](#samples--runtime-library) below. |
| `samples/` | COBOL test programs, organized by feature area, many with a hand-written reference Java translation alongside them. See [Samples & runtime library](#samples--runtime-library) below. |
| `tasklist.md` | Detailed, file/line-referenced gap analysis of the generator, the runtime library contract, and the suggested order of work — the actively-maintained companion to this README's [Roadmap](#roadmap--known-limitations). |

## Requirements

- A C++11-compatible compiler (GCC, Clang, or MinGW on Windows). Newer C++
  standards have not been tested.
- [Flex](https://github.com/westes/flex) and [Bison](https://www.gnu.org/software/bison/)
  (only needed if you want to regenerate `lex.yy.c` / `y.tab.c` from
  `token.l` / `token.y`; the generated files are checked into the repo).
- [Boost](https://www.boost.org) — required by the C++ sources.
- [PugiXML](https://pugixml.org/) — already vendored as source under
  `analysis/pugixml.cpp` / `analysis/pugixml.hpp`, no separate install needed.
- GNU Make (or NetBeans, see below).

## Building

The project originated as a NetBeans "Make" C/C++ project. The checked-in
top-level `Makefile` and `nbproject/Makefile-*.mk` files were generated by
NetBeans and are plain-Make compatible, so you have two options:

### Option 1: NetBeans (recommended for debugging)

NetBeans' C/C++ (CND) tooling gives native Flex/Bison-aware debugging of the
lexer and parser. Open the project folder directly in NetBeans — it will
pick up `nbproject/project.xml` and the existing configurations
automatically.

### Option 2: Plain `make`

The Makefiles have been used successfully on macOS and on Windows (via
MinGW); any GNU Make + GCC/Clang toolchain should work in principle,
including Linux.

```sh
# Debug build (default configuration)
make CONF=Debug build

# Release build
make CONF=Release build

# Remove build artifacts for the active configuration
make clean

# Remove all build artifacts for every configuration
make clobber
```

The build produces a `cobmain` executable (invoked as `athatomain` in the
usage text below) under the NetBeans-style `dist/<CONF>/...` output
directory for the configuration you built.

> Editing day-to-day is commonly done in VS Code (see `.vscode/`), falling
> back to NetBeans only when native Lex/Yacc debugging is needed.

## Usage

```
athatomain [Options] <source file names>
```

| Flag | Meaning |
|---|---|
| `-f <free\|fixed>` | Source format of the COBOL input (default: `free`) |
| `-t <path>` | Target folder for generated files |
| `-i <path>` | Include folder containing copybooks |
| `-a` | Analyze the source (produces the XML dump via `analysis/Analyzer`) |
| `-g` | Generate target code (produces Java source via `jgen/JGenerator`) |
| `-x` | Shorthand for `-a -g` (analyze **and** generate) |
| `-c <path>` | Path to the code-generation configuration file (see below) |
| `-h` | Print the help/usage summary |

One or more COBOL source file names are passed as positional arguments at
the end of the command line. At least 4 arguments are required or the tool
just prints help and exits.

### Example

```sh
# Analyze and generate Java from a single free-format COBOL program,
# resolving copybooks from ./copybooks and writing output to ./out
./cobmain -f free -i ./copybooks -t ./out -c gen.cfg -x MyProgram.cbl
```

### Generation configuration

Code generation is driven by a simple `key=value` configuration file (read
by `util/ConfigIO`, interpreted by `jgen/JGenConfig`) that controls things
like:

- the target generation language (currently Java; C# and C++ are defined as
  future options but not implemented),
- the Java package name and class/id name prefixes,
- how COBOL sections/paragraphs map to generated classes vs. methods,
- the program's entry point and which file is treated as the "main" COBOL
  program when multiple source files are supplied.

## Samples & runtime library

- **`samples/`** — COBOL test programs organized by feature area:
  `beginner/`, `calling-subprogram/`, `direct-access/`, `initialfiles/`,
  `report-write/`, `selection-interaction/`, `sequentialaccess/`,
  `sort-merge/`, `string-handling/`, `tables/`, `prg/`. Most `.cbl`/`.CBL`
  files have a hand-written reference `.java` translation sitting right
  next to them, useful as golden-file targets when validating generator
  output. `samples/generated-reference/` is a step better: 100 files that
  are confirmed **real historical output of this tool** (not hand
  translations) — compiled and run against `runtime/` in this session,
  several confirmed to produce correct output. See `tasklist.md` section
  1.3 for which `samples/<topic>/` folder each one corresponds to.
- **`runtime/com/athato/`** — the Java runtime library generated code is
  meant to run against: `fileio/` (field/record wrappers, file I/O) and
  `util/` (call support, sort/merge, intrinsic functions, figurative
  constants). This is the library the generator was actually written
  against — confirmed by matching `import com.athato.util.*` statements the
  C++ side emits, and by a package name (`com.athato.*`) that only this
  library uses.

**Verified working, not just compiling.** A real historical output sample
(`Multiplier`/`MultiplierData`, generated by an earlier run of this exact
tool) was compiled and run against `runtime/` in this repo and produced the
correct result. The library itself compiles clean. What's *not* yet
verified is `athatomain` generating that same kind of output itself — no
automated smoke test exists yet tying the C++ tool's output to a `javac`/
`java` run. See `tasklist.md` section 1.3 for the full runtime-library
reconciliation (including a small number of methods/classes that were
missing outright and have been added as stubs) and section 6 for that
planned smoke test.

## Roadmap / known limitations

This is an active, evolving project. As of the current codebase, notably
incomplete or pending areas (tracked in comments in `cobmain.c`) include:

- Multi-line string constants in the lexer.
- Full preprocessing of COPY / copybooks.
- File handling for all organizations, including RDBMS-backed files.
- OCCURS, VALUE, and level 66/78/88 (condition-name) fields.
- USAGE clause handling and FILLER field generation.
- Nested programs, inter-program CALL semantics, and parameter passing.
- Persistence support (Hibernate-based) for generated Java code.
- Intrinsic function evaluation throughout the grammar.
- FUNCTION DIVISION support.

Treat generated output and analysis results as experimental until these
gaps are closed. This list is the high-level summary; **`tasklist.md`** is
the detailed, file/line-referenced version — including generator-internal
gaps (not just parser gaps) and the runtime-library reconciliation above —
and is the one being actively kept current as work proceeds.

## License

[GNU General Public License Version 3](LICENSE). Individual source files
also carry a GPLv3 header comment (see e.g. `cobmain.c`).

## Author

Deepak Purandare — Purandare Consulting
