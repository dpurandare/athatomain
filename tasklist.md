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
(d) the fact that none of this has ever been exercised end-to-end.

**Update:** (d) is now partially addressed — `samples/` (COBOL test
programs, several with hand-written reference Java translations already
sitting next to them) and `runtime/fileio/` (the Java runtime library) are
both in the repo as of this revision. Reading the actual runtime library
turned up two **compile-blocking mismatches** against what the generator
emits (package name, and the arity of `DspFieldData.setVal`) — see section
1.3. So "no test harness" is still true, and is now the most valuable next
step, but "we don't know which code paths produce compilable Java" has a
concrete first answer: none will, until those two mismatches are fixed.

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

### 1.3 The Java runtime library contract — reconciled against the real library

**Update:** the runtime library has been located and is now in this repo at
`runtime/fileio/` (package `fileio`, 9 classes, ~520 lines total — sourced
from `dpurandare/cobolsamp/round3/fileio`). It is real working code, but it
is an **earlier and noticeably smaller** iteration than what the C++
generator assumes. This section originally listed an *inferred* contract
reverse-engineered purely from generator-side snippets; that guess is now
replaced with an actual diff against `runtime/fileio/*.java`. Two of the
mismatches below are not just missing features — they mean **generated Java
will not compile against this library today**, so this is the real blocker
for the section-6 smoke test, ahead of any COBOL-feature work.

**Runtime classes, as they actually exist:**

| Class | Role | Key members |
|---|---|---|
| `DspFieldData` | elementary/group field wrapper | `setVal(String)`, `getval()`, `read/write(BufferedReader/Writer)`, `dump()`, `addchild()`/`children` (group nesting), `intValue`/`doubleValue`/`valueStr` by `dataType` |
| `DspDataRecord` | ordered list of `DspFieldData` (one record layout) | `addField`, `getField`, `readRecord2`, `writeRecord2`, `dump` |
| `DspDataItem` | ordered list of `DspDataRecord` | `addRecord`, `read`, `write`, `dump` |
| `DspFileObject` | file handle | `ACCESSMODE{UNDEFINED,READ,WRITE,READ_WRITE}`, `getReader()`/`getWriter()` (plain `FileReader`/`FileWriter`, **line/text based**), `close()` |
| `DspDataTypes` | type-code constants | `CB_NULL, CB_INT, CB_FLOAT, CB_CHRPTR, CB_ADDRESS, CB_BOOLEAN` |
| `DspConstants` | figurative constants | `SPACES`, `ZEROS` (2 constants only) |
| `ImplicitFunctions` | intrinsic functions | `get(int, DspFieldData)` — **date/time functions only** (CURRENT-DATE family); no string/numeric intrinsic functions |
| `CobUtil` | misc helper | `initialize(...)` — **method body is empty**, literally `// implement ...` |
| `ReplacingItem` | data holder for INSPECT REPLACING | 2 public fields, no logic |

**Mismatches vs. what the generator (C++ side) currently emits — fix these
before anything will compile:**

- [ ] **Package name mismatch (compile-blocking).** The library declares
      `package fileio;` (one flat package, no `util` sub-package). The
      generator emits `import com.athato.util.*;` and
      `import com.athato.fileio.*;` (see the file list in the original
      version of this section, still valid as a reference for *where* those
      imports are emitted: `proc/CobStmtAccept.cpp`, `CobStmtDelete.cpp`,
      `CobStmtInitialize.cpp`, `CobStmtPerform.cpp`, `CobStmtSort.cpp`,
      `CobStmtString.cpp`, `CobStmtUnstring.cpp`, `CobStmtWrite.cpp`,
      `ast/CobFieldRecord.cpp`, `CobFileDescription.cpp`,
      `CobFileSection.cpp`, `CobWorkingStorageSection.cpp`). **Decision
      needed:** either (a) repoint every `addextInclude(...)` call in those
      files to `import fileio.*;` and put the generated classes under a
      matching source root, or (b) split/repackage the library into
      `com.athato.util` + `com.athato.fileio` to match the generator.
      Recommend (a) — the library is small and already consistent
      internally; don't fragment 9 classes into two packages for no
      functional reason. Whichever is chosen, do it once and update this
      file.
- [ ] **`setVal` arity mismatch (compile-blocking).** Generator emits the
      two-argument form `lhs.setVal(rhs, true)` for figurative-constant
      MOVE (`proc/CobStmtMove.cpp`, search `setVal(`). The library only has
      **`setVal(String pval)`** — one argument, no boolean (`DspFieldData`
      line 32). Either add the overload to `DspFieldData` or change the
      generator to call the one-arg form and handle the figurative-constant
      case differently (e.g. resolve the constant to its string form in C++
      before emitting the call, since `DspConstants` only has 2 members
      today anyway — see next point).
- [ ] **No `.copy(other)` or `.fill(value)` methods on `DspFieldData`** —
      the generator emits both (`CobStmtMove::gen`, corresponding-move and
      `MOVE ... ALL` cases) but neither exists on the actual field type.
      Needs adding to `DspFieldData`, including the group-vs-elementary
      semantics `.copy()` implies (copy each child field by matching name/
      position — COBOL "MOVE CORRESPONDING" semantics).
- [ ] **`DspConstants` only defines `SPACES` and `ZEROS`.** COBOL has more
      figurative constants (`HIGH-VALUE(S)`, `LOW-VALUE(S)`, `QUOTE(S)`,
      `NULL`, etc.) — audit `mangleSpecialDataType()` /
      `gen_special_literal()` in `util/genutil.cpp` (C++ side) for the full
      set the parser recognizes, and make sure the library covers all of
      them, not just the two most common.
- [ ] **`CallParam` does not exist at all** in the library, but
      `proc/CobStmtCall.cpp` generates `new CallParam(value, isCopy)` and
      `prgN.addParam(...)` for every `CALL ... USING`. Every generated
      program class is also assumed to expose `.run()` (called from
      `CobStmtCall::gen()`) — no base class or interface for "a callable
      COBOL program" exists in the library yet. This is the biggest single
      gap for making `calling-subprogram`/`direct-access` samples work —
      see `samples/calling-subprogram/` for exactly the call shapes that
      need to work (`CALL "X" USING BY CONTENT ..., BY REFERENCE ...`,
      `GIVING`/`RETURNING`).
- [ ] **String-handling helper types the generator references don't exist**
      — `BeforeAfterItem`, `TallyingItem`, `ConvertingItem`,
      `StringInspector` (used by `CobStmtInspect.cpp`) and `StartOptions`,
      `KeyType` (used by `CobStmtSort.cpp`/`CobStmtStart.cpp`) are all
      absent. Only `ReplacingItem` exists, and it's a bare data holder (2
      fields, no behavior) — `INSPECT` codegen currently has nowhere to
      call into for the actual tallying/replacing/converting logic.
- [ ] **`CobUtil.initialize()` is an empty stub** — so even where the
      generator correctly emits a call to it (`INITIALIZE` statement
      support), it's a no-op at runtime today regardless of what the C++
      side does. This needs an actual implementation: reset each field to
      its class-appropriate default (SPACES for alphanumeric, ZEROS for
      numeric) honoring `REPLACING`/`filler` rules.
- [ ] **`DspFileObject` is sequential/text-only** — `getReader()`/
      `getWriter()` wrap plain `FileReader`/`FileWriter`
      (line-oriented). There is no support for fixed-length binary records,
      indexed (keyed) access, or relative-record access. This matches
      `samples/direct-access/` and `samples/sort-merge/` needing more than
      this class currently offers — expect this to be the largest runtime
      *design* gap (not just a missing method) once those samples are
      driven end-to-end.
- [ ] **No numeric/COMP-3 (packed decimal) representation** — `DspFieldData`
      stores numbers as Java `int`/`double` (`intValue`/`doubleValue`).
      COBOL fixed-point decimal semantics (exact digit/scale arithmetic,
      `ROUNDED`, `ON SIZE ERROR`) don't map cleanly onto `double`; likely
      needs `BigDecimal` internally once arithmetic-heavy samples
      (`tables/`, `sort-merge/`) are exercised. Flagging here since it's a
      runtime-library decision, not a generator one.

**What's *not* wrong / can stay as-is:**
- The group/elementary field hierarchy (`DspFieldData.children`,
  `addchild()`, `accumulate_length()`) is a reasonable, working model for
  nested COBOL group items and record layouts — matches what the AST side
  (`CobFieldRecord`) needs to hand off.
- `ImplicitFunctions` is a fine, small, working start for
  `FUNCTION CURRENT-DATE`-style intrinsics — just needs more functions as
  samples demand them (string functions like `FUNCTION TRIM`,
  `FUNCTION UPPER-CASE` are used nowhere yet but are common in real COBOL).

**Next step for this section:**
- [ ] Once the package-name and `setVal` arity decisions above are made,
      pick one trivial sample (recommend `samples/beginner/MULTIPLIER.CBL`
      — it already has a hand-written reference translation at
      `samples/beginner/Multiplier.java` to compare against) and hand-trace
      what `athatomain -x` would need to emit to compile against
      `runtime/fileio` as it stands today. That trace will surface any
      remaining mismatches faster than further static reading.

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
- [x] **MOVE assignment-vs-wrapper ambiguity — now confirmed, not just
      suspected.** `CobStmtMove::gen()` emits plain `lhs = rhs;` for simple
      elementary moves but `lhs.copy(rhs)` for group/CORRESPONDING moves
      (`proc/CobStmtMove.cpp:130-149`). Now that `runtime/fileio` is in the
      repo: `DspFieldData` has **no `.copy()` method at all**, so the
      group/CORRESPONDING path is confirmed broken, not just unverified
      (see section 1.3). The plain-`=` path's validity still depends on
      whether elementary fields end up typed as `DspFieldData` (in which
      case `=` reassigns the reference, not the value — almost certainly
      wrong) or as a raw Java primitive/`String` (in which case `=` is
      fine). Resolve this typing question before writing the `.copy()`
      implementation, since it affects both.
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

There is still **no automated test harness and no build step that compiles
generated Java** anywhere in the repo — `samples/` and `runtime/fileio/`
(both added since this section was first written, see the two checked-off
items just below) are raw material, not yet wired into anything that runs.
Set that harness up now so every fix above is verified against something
real instead of by inspection:

- [x] **`samples/` added** — sourced from `dpurandare/cobolsamp`, organized
      by feature area exactly as it arrived (10 topic folders +
      `prg/`): `beginner/`, `calling-subprogram/`, `direct-access/`,
      `initialfiles/`, `report-write/`, `selection-interaction/`,
      `sequentialaccess/`, `sort-merge/`, `string-handling/`, `tables/`,
      `prg/`. Left out: `bak/`/`bak2/` as folders (near-duplicates of
      what's already in the topic folders) and a handful of compiled
      GnuCOBOL binaries that were sitting alongside the sources in
      `sort-merge/` (`AromaSalesRpt`, `InputSORT`, `BestSellers` — build
      artifacts, not source). The small number of files from `bak/`,
      `bak2/`, and `round3/` that weren't duplicates were pulled in
      individually (see next item) — `cobolsamp` no longer needs to be kept
      around for `athatomain`'s sake. **Bonus:** most `.cbl`/`.CBL` files
      already have a **hand-written reference `.java` translation sitting
      right next to them** (e.g. `samples/beginner/MULTIPLIER.CBL` +
      `samples/beginner/Multiplier.java`) — these are exactly the
      golden-file targets the smoke test below should eventually compare
      generated output against, not just "does it compile" but "does it
      match a known-good translation."
- [x] **Java runtime library added** — `runtime/fileio/*.java` (package
      `fileio`, sourced from `dpurandare/cobolsamp/round3/fileio`, compiled
      `.class` files left behind since they're build artifacts). **This is
      an earlier/smaller iteration of the library than the generator
      assumes** — see the reconciliation in section 1.3 above; several
      mismatches there (package name, `setVal` arity, missing `CallParam`)
      block compilation of generator output today and are prerequisites for
      the smoke test below.
- [x] **A handful of non-duplicate samples rescued from `bak/`/`bak2/`/
      `round3/` before those were considered disposable**, placed into the
      closest-fitting topic folder (best-fit judgment calls, not the
      original author's own categorization — revisit if a better home
      turns out to exist):
  - `samples/beginner/hello.cbl` — trivial `DISPLAY` + `STOP RUN`. This is
    the single best candidate for the *very first* smoke-test run — smaller
    and simpler than `MULTIPLIER.CBL`/`ACCEPT.CBL`, no numeric or ACCEPT
    handling needed at all, just proves the pipeline emits a compilable
    `main`.
  - `samples/beginner/MULTIPLIER2.CBL` — a second, slightly differently
    authored MULTIPLY example alongside the existing `MULTIPLIER.CBL`.
  - `samples/selection-interaction/evalsamp.CBL` +
    `evaldemo.java` (paired reference translation) — exercises
    `EVALUATE TRUE ALSO <field>` with multiple `WHEN ... ALSO ... THRU ...`
    and `WHEN ... ALSO ANY` combinations, plus `PERFORM FOREVER` and
    `FUNCTION NUMVAL`. Directly exercises the `WHEN ANY` handling flagged
    as suspect in section 3.1 (`CobStmtEvaluate.cpp:445`) — good target
    once that's being worked.
  - `samples/selection-interaction/IterIf.cbl.1` — a superset variant of
    the existing `IterIf.cbl`, adding group-qualified `ACCEPT ... OF`,
    multi-target `ADD`/`SUBTRACT`, `GIVING` forms on `ADD`/`SUBTRACT`/
    `MULTIPLY`/`DIVIDE`, `REMAINDER`, and `ADD/SUBTRACT CORRESPONDING`.
    This is a direct, ready-made test case for the "audit
    `CobStmtAdd`/`Subtract`/`Multiply`/`Divide`" item in section 3.4 —
    prioritize this one.
  - `samples/tables/movesamp.CBL` (PROGRAM-ID `corrdemo`) — placed here as
    the closest fit (it uses `OCCURS`/group items) though it doesn't
    cleanly belong to any existing topic folder; it's really a MOVE/data-
    division stress test: `MOVE CORRESPONDING`, `REDEFINES`, level-66
    `RENAMES`, `MOVE ALL`, nested group items. This is the single most
    valuable sample for section 1.3's `.copy()`-doesn't-exist-yet gap and
    section 4's REDEFINES/level-66 gaps — both currently unverified against
    any real program. Prioritize this once `.copy()` is implemented.
  - `samples/calling-subprogram/recurse.cbl` — a **recursive** `CALL`
    (`factorial` calling itself). Directly tests the still-open "nested/
    multi-file CALL" gap in section 3.1 (`CobStmtCall.cpp:145-163`) and
    specifically recursion, which is a harder case than the other
    `calling-subprogram/` samples (those call *other* named programs, not
    themselves) — expect this to be one of the last calling-subprogram
    samples to pass, not the first.
- [ ] Resolve the compile-blocking items in section 1.3 (package name,
      `setVal` arity) — these gate everything below.
- [ ] Build a minimal end-to-end smoke test script:
      `athatomain -x -t <outdir> -c <config> sample.cbl` →
      `javac -cp runtime <outdir>/*.java` → `java -cp runtime:<outdir> Main`
      → compare output against expected. Start with
      `samples/beginner/MULTIPLIER.CBL` (already has a reference
      `Multiplier.java` to diff against) or `samples/beginner/ACCEPT.CBL` —
      these are the two smallest samples and good candidates for "validate
      the whole pipeline before tackling anything from sections 3–4."
- [ ] Once the smoke test passes, expand to one sample per COBOL feature
      area using the existing topic folders as the checklist (arithmetic
      and control flow via `selection-interaction/`, file I/O via
      `sequentialaccess/`/`direct-access/`, `SORT`/`MERGE` via
      `sort-merge/`, string handling via `string-handling/`, tables/OCCURS
      via `tables/`, inter-program `CALL` via `calling-subprogram/`) and
      track pass/fail per sample here or in a small results table.
      Diff against the paired reference `.java` file where one exists,
      not just "did it compile."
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

1. **Section 1.3's two compile-blocking items** (package name mismatch,
   `setVal` arity mismatch) — samples and runtime library are both in the
   repo now, so this is the actual next action, not a future one. Nothing
   downstream can be verified against real output until these are fixed.
2. **Section 2** (generator infra) — nothing downstream is trustworthy
   until config loading, package names, and the main/perform/run naming
   are sorted out; this is small, contained, and unblocks everything else.
3. **Section 6, smoke test only** — get `samples/beginner/MULTIPLIER.CBL`
   (or `ACCEPT.CBL`) compiling and running end to end against
   `runtime/fileio`, diffed against its paired reference `.java` file. This
   turns every subsequent fix into something you can verify instead of
   eyeball.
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
