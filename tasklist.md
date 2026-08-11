# athatomain — Task List: Completing the COBOL → Java Translator

This document is a working checklist for taking `athatomain` from its current
state (working lexer/parser/AST, partially-working analyzer, and a
**generator that is real but incomplete**) to a translator that can take one
of your target COBOL programs and produce Java that compiles and runs
against your Java runtime library.

It was built by reading the actual source (not just the comments in
`README.md`), specifically: `jgen/`, `proc/` (all 46 PROCEDURE DIVISION
statement classes), `ast/`, `util/genutil.*`, `util/ConfigIO.*`,
`analysis/Analyzer.cpp`, and `token.l`/`token.y`. File/function references
below point at exactly where the gap is, so items can be picked up without
re-deriving this analysis.

Check items off as they're completed. Where useful, a task links back to the
file(s) it touches.

---

## 0. Current state, in one paragraph

Parsing works: `token.l`/`token.y` build a full AST for a large subset of
COBOL, and every PROCEDURE DIVISION statement (`proc/CobStmt*.cpp`) already
has a working `gen()` method that emits Java statement text via
`JMetaMethod::addStatement()`. That's further along than "just a parser" —
**most statements really do generate something**. What's incomplete is (a) a
cluster of specific unhandled clauses/branches inside those `gen()` methods,
(b) the generator's own configuration/wiring layer (`jgen/JGenConfig`,
package names, entry-point selection), (c) COBOL features the parser doesn't
attempt at all yet (COPY/copybooks, OCCURS edge cases, nested programs), and
(d) the fact that none of this has ever been exercised end-to-end: there is
no runtime library checked in, no sample `.cbl` in the repo, and no test
harness, so we don't yet know which of the "working" code paths actually
produce compilable Java.

---

## 1. Translation strategy & mechanism

### 1.1 Pipeline (already in place — keep it)

```
COBOL source
   -> token.l / token.y (Flex/Bison)         parse to AST
   -> ast/*, proc/*  (CobFile, CobProject,    in-memory AST
      CobProcDivItem subclasses, ...)
   -> analysis/Analyzer.cpp                    AST -> XML dump  (diagnostic path)
   -> jgen/JGenerator + JMetaClass/            AST -> Java source (generation path)
      JMetaMethod/JMetaField
```

The generator is **not** a separate visitor pass over a neutral IR — each AST
node (`CobFile`, `CobDataDivision`, every `CobStmt*`) owns a `gen(...)`
method that directly appends Java source-text fragments to a
`JMetaMethod`/`JMetaClass` in-memory model, which `JMetaClass::serialize()`
then prints to a `.java` file. `JMetaClass`/`JMetaField`/`JMetaMethod` act as
a lightweight Java code DOM (fields, static block, constructor, methods,
per-method statement list) — this is a reasonable, keep-it-as-is design for
a project this size; **do not** rewrite it as a template engine or a
separate IR unless the gaps below turn out to require it.

**Decision for this project: extend the existing `gen()`-per-AST-node
mechanism to completion, rather than replacing it.** Revisit this only if,
after closing section 3 below, the design still can't express a required
COBOL construct (candidate: PERFORM THRU with complex fall-through, nested
programs, nested nested loops).

- [ ] Confirm this decision with whoever else works on the generator before
      large refactors — write it down (this file / a short ADR) so nobody
      re-litigates it mid-implementation.

### 1.2 Two consumers of the same AST, two different completeness bars

`Analyzer.cpp` (XML dump, `-a` flag) already walks the full procedure
division via `proc_xml()` on every statement — this path is structurally
complete (every statement type has *a* `proc_xml()`), even though several
implementations are marked `// TODO` and just emit an empty node (see
`CobStmtMove::proc_xml`, `CobStmtCall::proc_xml`). Treat the analyzer as the
cheaper, lower-risk place to validate AST correctness against real COBOL
before investing further in the generator — see section 6.

### 1.3 The Java runtime library contract (this is the part you need to reconcile with your library)

The generator was clearly written **against a specific runtime library** —
it hardcodes the package names `com.athato.util.*` and
`com.athato.fileio.*` as imports (see `proc/CobStmtAccept.cpp`,
`CobStmtDelete.cpp`, `CobStmtInitialize.cpp`, `CobStmtPerform.cpp`,
`CobStmtSort.cpp`, `CobStmtString.cpp`, `CobStmtUnstring.cpp`,
`CobStmtWrite.cpp`, `ast/CobFieldRecord.cpp`, `CobFileDescription.cpp`,
`CobFileSection.cpp`, `CobWorkingStorageSection.cpp`) and emits calls
against specific runtime types and methods. **When you locate your Java
library, the first job is to diff its actual API against this inferred
contract**, not to guess. Below is everything the current generator assumes
exists, gathered from the generated-code snippets in the C++ source:

**Field / data-item wrapper type** (whatever Java type backs a COBOL
elementary or group item — inferred from `CobStmtMove::gen`,
`CobFieldRecord.cpp`):
- [ ] `.copy(other)` — used for `MOVE CORRESPONDING` and group-to-group MOVE
- [ ] `.setVal(value, boolean)` — used for MOVE of a COBOL special register /
      figurative constant (TRUE/FALSE etc.)
- [ ] `.fill(value)` — used for `MOVE ... TO ... ALL`
- [ ] plain `=` assignment is used for the simple elementary-to-elementary
      case, implying either the wrapper overloads assignment semantics via a
      raw value, or (more likely, since Java has no operator overloading)
      **the field type for that path is a Java primitive/String, not the
      wrapper** — this ambiguity needs resolving once the real library is in
      hand (see task 3.4 below).
- [ ] `.initialize(...)` — used for the `INITIALIZE` statement
      (`CobStmtInitialize.cpp`)

**Inter-program call support** (`proc/CobStmtCall.cpp`):
- [ ] Every generated COBOL "program" is expected to be a Java class with a
      no-arg constructor, a `.run()` method (or `.perform()` for the main
      class — both names are used, see `CobProcedureDivision::generate()`
      vs. `CobStmtCall::gen()`; **this inconsistency itself is a task**, see
      3.5) and an `.addParam(CallParam)` method.
- [ ] `CallParam` — constructed as `new CallParam(value, isCopy)`, where
      `isCopy` is `true` for `BY CONTENT` and `false` for `BY REFERENCE` /
      default.

**String-handling helper types** (referenced in `CobStmtInspect.cpp`,
`CobStmtString.cpp`, `CobStmtUnstring.cpp`, `CobStmtSort.cpp`,
`CobStmtStart.cpp`):
- [ ] `BeforeAfterItem`, `ReplacingItem`, `TallyingItem`, `ConvertingItem`,
      `StringInspector` — support `INSPECT ... TALLYING/REPLACING/CONVERTING`
- [ ] `StartOptions`, `KeyType` — support `START` / indexed/keyed file access

**File I/O** (`com.athato.fileio.*`, referenced from `CobFileDescription`,
`CobFileSection`, `CobStmtDelete/String/Unstring/Write`):
- [ ] A file-handle type supporting OPEN/CLOSE/READ/WRITE/REWRITE/DELETE
      against sequential (and eventually indexed/relative) organizations —
      no concrete class name is visible from the generator side alone
      because these statements' `gen()` bodies mostly emit `// implement...`
      placeholders (see 3.3).

**Deliverable for this section:**
- [ ] Once you have the Java library, write `docs/runtime-contract.md`
      capturing the *actual* class/method signatures, and reconcile every
      bullet above against it (rename on the generator side if the library
      disagrees — the library is very likely the source of truth since you
      built it deliberately).
- [ ] Add the library's compiled jar (or its source, if you want it in-repo)
      as a build dependency for the generated-code compile/run step used in
      section 6's test harness.

---

## 2. Generator infrastructure gaps (fix these first — they block everything downstream)

- [ ] **`JGenConfig::loadConfig()` is empty** (`jgen/JGenConfig.cpp:22-24`).
      The `-c <config file>` CLI flag is accepted but does nothing. The
      underlying `util/ConfigIO` key=value reader is fully implemented
      (`keyExists`/`getValueOfKey` work) but is never called from
      `JGenConfig`. Wire it up: package name, class prefix, id prefix,
      entry-point mode, first-file mode should all come from the config
      file via `ConfigIO`.
- [ ] **Half of `JGenConfig`'s declared API has no implementation** —
      `getEntryPointCode()`, `getEntryPoint()`, `getFirstFileCode()`,
      `getClassPrefix()`, `getIDPrefix()`, `setFirstFile()`,
      `checkIfClassCandidate()` are declared in `JGenConfig.h` but have no
      corresponding definitions in `JGenConfig.cpp`. Anything that calls
      them will fail to link. Implement each, backed by the config file
      once 2's first item is done.
- [ ] **Package name is never emitted.** `JMetaClass::serialize()` has the
      `package ...;` line commented out (`jgen/JMetaClass.cpp:95-96`,
      literally `// package name ... implement...`). Every generated class
      is in the default package. Fix once `getPackageName()` is backed by
      real config.
- [ ] **Hardcoded default `mainfile = "Multiplier"`** in `JGenConfig.h:88`
      — leftover from whatever the author's original test program was
      named. Remove once first-file selection is driven by config/CLI
      properly.
- [ ] **`main()` vs. `perform()`/`run()` naming inconsistency** — the
      designated "first file" gets a `main(String[] arg)` that calls
      `objinst.perform()` (`ast/CobProcedureDivision.cpp:170`), but
      `CobStmtCall::gen()` generates callee invocations as `prgN.run()`
      (`proc/CobStmtCall.cpp:123-126`). Decide on one lifecycle method name
      for "execute this COBOL program's procedure division" and make every
      generator site and the runtime library agree on it.
- [ ] **Unique-name collision risk in generated code** —
      `CobStmtCall::gen()` uses `static int count`/`static int paramcount`
      function-local statics to number generated `prgN`/`pN` identifiers
      (`proc/CobStmtCall.cpp:44-45`). Since these are C++ function-statics,
      counters persist and keep incrementing across **every CALL statement
      compiled during the whole run**, not just within one method/class —
      confirm whether that's intended (globally unique across the output
      program) or a bug (should reset per class/method); either way,
      document the invariant once decided.
- [ ] **No target-language switch despite `JGenConfig::LANG_JAVA` /
      `LANG_CSHARP` / `LANG_CPP` constants existing** (`JGenConfig.h:37-39`)
      — only Java is wired up anywhere. Either scope the task list to "Java
      only" explicitly (recommended, since that's the actual goal) and
      remove the dead constants, or leave a one-line note that C#/C++ are
      aspirational and out of scope for now.

---

## 3. PROCEDURE DIVISION statement generator gaps

Every statement class already has a `gen()` — this section lists the
**specific unhandled branches** found by reading each implementation, not
"implement CALL from scratch" type items.

### 3.1 Control flow
- [ ] **`NEXT SENTENCE` is a literal unimplemented placeholder.**
      `CobStmtIfElse::gen()` emits the string `"Implement... NEXT SENTENCE"`
      as a Java statement for both the THEN and ELSE `NEXT SENTENCE` cases
      (`proc/CobStmtIfElse.cpp:105,121`) — this would not compile as-is.
      Needs real control-flow semantics (COBOL `NEXT SENTENCE` jumps to the
      end of the enclosing sentence, which in a flattened Java method body
      means either restructuring into labeled blocks or, more simply,
      wrapping sentence-scoped code so a `NEXT SENTENCE` becomes a Java
      `continue`/early-exit of that scope).
- [ ] **`EVALUATE ... WHEN ANY`** — comment flags this as possibly wrong:
      `t << " true /* ANY : (XXX: 119-YTI): may be ignored */"`
      (`proc/CobStmtEvaluate.cpp:445`). Verify against real `EVALUATE`
      semantics with a sample program that uses `WHEN ANY`.
- [ ] **`CALL ... USING ... OMITTED`** — parameter marked `OMITTED` is
      silently dropped (`// implement ... check semantics of OMMITED`,
      `proc/CobStmtCall.cpp:106`).
- [ ] **Nested/multi-file CALL and multi-program COBOL sources** — flagged
      as future work directly in the source comment block at the bottom of
      `proc/CobStmtCall.cpp:145-163` ("Multi-file program and related
      logic... TODO"). This lines up with the `cobmain.c` Build 17
      objective "Restructuring of the programs... nested programs and
      programs calling other programs" — still open.
- [ ] **`STOP RUN` semantics under nested programs/CALL** —
      `// revisit when needed. specifically in the nested programs and CALL
      statements.` (`proc/CobStmtStop.cpp:47`).
- [ ] **`ALTER` statement** — has a `gen()` but ALTER is inherently
      incompatible with structured Java control flow (it rewrites a GOTO
      target at runtime); confirm current behavior against a real example,
      it's likely one of the riskiest statements to get right.

### 3.2 DISPLAY / ACCEPT
- [ ] **`DISPLAY ... UPON <mnemonic-name>`** (device routing) is explicitly
      ignored: `// the terminal display options are ignored in this
      version.` (`proc/CobStmtDisplay.cpp:143-148`). All DISPLAY currently
      goes to stdout regardless of UPON target.
- [ ] **`ACCEPT ... FROM <mnemonic> ... UNIT`** — semantics not implemented,
      `// don't know the semantics of UNIT. Implement... later.`
      (`proc/CobStmtAccept.cpp:119`).
- [ ] Duplicated logic across 3 call sites in `CobStmtAccept.cpp` flagged
      for refactor into a shared function (`proc/CobStmtAccept.cpp:169,350`)
      — cleanup, not a correctness bug, but worth doing while in that file.

### 3.3 File I/O
- [ ] **`DELETE FILE` form** (as opposed to `DELETE record`) not handled —
      `// implement... not found in many varients. This is DELETE FILE`
      (`proc/CobStmtDelete.cpp:82`).
- [ ] **`OPEN` locking/exclusivity options ignored** —
      `// 2. ignored : Exclusive flag, options of locking. implement ...
      next version` (`proc/CobStmtOpen.cpp:38`, also line 79).
- [ ] **`WRITE ... ADVANCING`** not implemented — `// implement ... ignoring
      the advancing clasue at this moment.` (`proc/CobStmtWrite.cpp:155`).
- [ ] **`SORT`/`MERGE` COLLATING SEQUENCE clause** not implemented in either
      statement — identical TODO in both
      (`proc/CobStmtSort.cpp:74`, `proc/CobStmtMerge.cpp:64`).
- [ ] **`UNSTRING ... DELIMITER IN ... COUNT IN`** — the delimiter/count
      output targets are parsed but not wired into codegen:
      `// ignoring the storing of delimiter and count data for now...`
      (`proc/CobStmtUnstring.cpp:75`).
- [ ] Indexed/relative file organization support is effectively unknown
      until the runtime library's file-handle API is confirmed (see 1.3) —
      revisit after that.

### 3.4 Data movement / arithmetic
- [ ] **Resolve the MOVE assignment-vs-wrapper ambiguity** noted in 1.3:
      `CobStmtMove::gen()` emits plain `lhs = rhs;` for simple elementary
      moves but `lhs.copy(rhs)` for group/CORRESPONDING moves
      (`proc/CobStmtMove.cpp:130-149`) — confirm both are valid against the
      real field-wrapper type once available; today this is untested
      against a real Java compiler.
- [ ] Audit `CobStmtCompute`, `CobStmtAdd`, `CobStmtSubtract`,
      `CobStmtMultiply`, `CobStmtDivide` for `ON SIZE ERROR` /
      `NOT ON SIZE ERROR` clause coverage and rounding (`ROUNDED`) — these
      files are comparatively short (80–182 lines) relative to their COBOL
      grammar surface, so treat as "probably partial" until verified against
      a sample program that actually exercises size-error handling.

### 3.5 Cross-cutting
- [ ] **`proc_xml()` bodies marked `// TODO` and left empty** on several
      statements even though the method exists (seen in
      `CobStmtMove::proc_xml`, `CobStmtCall::proc_xml`, and likely others —
      grep `// TODO` inside `void .*::proc_xml` across `proc/*.cpp` for the
      full list). Low priority relative to `gen()` gaps, but worth a pass
      since the XML/analysis path is the cheap way to validate the AST
      (see 1.2) and empty XML nodes reduce its diagnostic value.
- [ ] Do a systematic pass statement-by-statement against the actual ISO
      COBOL / your COBOL dialect's grammar for phrases the parser accepts
      but `gen()` silently drops (the list above is what's *marked* as
      incomplete in comments — there are likely silent gaps too, findable
      only by running real programs through — see section 6).

---

## 4. DATA DIVISION / AST gaps

- [ ] **OCCURS — only 3 of the documented forms are handled.** Explicit
      comment in the source: `getOccursString()` handles `OCCURS x TIMES`,
      `OCCURS x TO y TIMES`, and `...DEPENDING ON fldz`, but *not*
      `ASCENDING/DESCENDING KEY IS` or `INDEXED BY`
      (`ast/CobFieldRecord.cpp:334-342`, comment literally says "TBD").
      `INDEXED BY` in particular is commonly used with `SEARCH` — check
      `CobStmtSearch.cpp` for how (or whether) it currently copes with a
      table that has no generated index variable.
- [ ] **REDEFINES** — confirm codegen exists and produces correct aliasing
      in the Java field model (not found via the checks done so far;
      dedicated review needed).
- [ ] **Level 66 (RENAMES), 78 (symbolic constants), 88 (condition names)**
      — flagged as pending in `cobmain.c`'s Build 17 objectives; 88-level
      condition names have *some* support (`gen_88type_condition` exists in
      `util/genutil.h`, and `CobStmtDisplay.cpp:84` checks
      `fld->level == 88`), but 66 and 78 need dedicated verification.
- [ ] **USAGE clause** (COMP, COMP-3, DISPLAY, POINTER, etc.) — listed as
      pending in `cobmain.c`; confirm which USAGE forms currently map to
      which Java field types once the runtime library's field-wrapper type
      is confirmed (this blocks correct numeric codegen for packed-decimal
      data, which is extremely common in real COBOL).
- [ ] **FILLER field generation** — listed as pending in `cobmain.c`;
      confirm current behavior (are FILLER fields skipped, or generated
      with a synthetic name?).
- [ ] **VALUE clause** — listed as pending in `cobmain.c`'s Build 17
      objectives; confirm whether initial values currently reach the
      generated constructor/field initializer.

---

## 5. Parser/lexer gaps (unblock more COBOL, not Java-specific)

Carried over from the objectives already logged in `cobmain.c`, verified
still open by grep (`token.l` has **zero** matches for `copy`, case
insensitive):

- [ ] **COPY / copybook preprocessing** — not implemented at all in the
      lexer. This is likely the single highest-leverage parser gap since
      almost all real-world COBOL uses copybooks for record layouts; until
      this exists, any sample program that uses `COPY` won't even parse.
- [ ] **Multi-line string constants** in the lexer.
- [ ] **Intrinsic function evaluation** — "basic mechanism done, needs
      enhancement" per `cobmain.c`; needs a pass once sample programs
      reveal which functions are actually used.
- [ ] **FUNCTION DIVISION** — grammar rule exists
      (`token.y:572,645,665-667`, `cons_function_division`) but is
      effectively a stub; low priority unless a sample program needs it.

---

## 6. Testing & validation (do this in parallel with sections 2–3, not after)

There are currently **no automated tests, no sample `.cbl`/`.cob` files, and
no build step that compiles generated Java** anywhere in the repo. Given the
plan to bring in real target COBOL programs and the runtime Java library,
set up the harness now so every fix above is verified against something
real instead of by inspection:

- [ ] Create a `samples/` (or `testdata/`) directory; add the target COBOL
      program(s) once located, smallest/simplest first.
- [ ] Add the Java runtime library to the repo (as source or a vendored
      jar) once located, under e.g. `runtime/` — with a note on how it's
      built/packaged so `javac`/`java` can find it.
- [ ] Build a minimal end-to-end smoke test script:
      `athatomain -x -t <outdir> -c <config> sample.cbl` →
      `javac -cp <runtime> <outdir>/*.java` → `java -cp <runtime>:<outdir> Main`
      → compare output against expected. Start with a "hello world" COBOL
      program (DISPLAY + STOP RUN only) to validate the whole pipeline
      before tackling anything from sections 3–4.
- [ ] Once the smoke test passes, add one sample per COBOL feature area
      (arithmetic, IF/EVALUATE, PERFORM varieties, file I/O, table/OCCURS,
      CALL) and track pass/fail per sample here or in a small results table.
- [ ] Turn the `-a` (analyze/XML dump) path into a cheap regression check:
      since `Analyzer` already walks the whole AST, diffing its XML output
      across changes is a fast way to catch accidental AST/parse
      regressions even before the generator/runtime library are ready.
- [ ] Once a handful of samples pass, wire this into CI (see section 7).

---

## 7. Build & tooling (lower priority — do once the above stabilizes)

- [ ] The build is currently NetBeans-generated Makefiles only, tested on
      macOS/Windows-MinGW per `README.md`; confirm/fix a clean Linux build
      (this session's environment is Linux) since CI will need it.
- [ ] No CI currently exists — once section 6's smoke test script works
      locally, wrap it in a CI job (build the C++ tool, run it against
      `samples/`, compile+run the generated Java, assert expected output).
- [ ] Consider whether the checked-in generated parser files (`lex.yy.c`,
      `y.tab.c`, `y.tab.h`, `y.output`, `y.vcg`) should be regenerated as
      part of the build instead of hand-maintained/checked in, now that
      `token.l`/`token.y` will be under active change — stale generated
      files silently masking grammar edits is an easy way to lose time.

---

## 8. Suggested order of work

1. **Section 2** (generator infra) — nothing downstream is trustworthy
   until config loading, package names, and the main/perform/run naming
   are sorted out; this is small, contained, and unblocks everything else.
2. **Section 6, smoke test only** — get one trivial COBOL program compiling
   and running end to end (needs the runtime library located first, or a
   throwaway stub runtime with just enough of section 1.3's contract to
   prove the pipeline). This turns every subsequent fix into something you
   can verify instead of eyeball.
3. **Section 1.3** — once the real Java library is found, reconcile it
   against the inferred contract; fix naming mismatches on the generator
   side.
4. **Section 3** — work statement-by-statement against your actual sample
   programs, prioritizing whichever statements those programs use. Don't
   try to close every bullet in section 3 speculatively — let the samples
   drive priority.
5. **Section 4 and 5** — data division and parser gaps, again prioritized
   by what the samples actually need (e.g., if no sample uses `COPY`,
   copybook support can wait).
6. **Section 7** — build/CI hardening once the pipeline is proven.

---

*Generated from a source-level review of the `claude/kind-noether-xl7rdb`
branch. Line numbers refer to that snapshot; re-verify if the surrounding
code has moved since.*
