# athatomain — Code Quality Review

A source-level review of the parser/grammar, the AST layer, all 46
PROCEDURE DIVISION statement generators, the runtime library, and the
build system, done after several sessions of close reading (see
`tasklist.md` for the feature/gap analysis this review complements). This
document is an assessment of *how well the existing code is written*, not
a list of missing features — `tasklist.md` is the place for "what's not
built yet." Where the two overlap (e.g. a stub method is both "missing
behavior" and "a code smell"), it's noted here for the pattern and tracked
there for the fix.

Findings are organized by area, each with concrete evidence (file/line or
a reproducible count) rather than general impressions, so items can be
turned directly into `tasklist.md` entries without re-deriving the
analysis.

---

## The genuinely solid part: parsing and AST

The Flex/Bison grammar (`token.l`/`token.y`) and the AST layer (`ast/`,
`proc/`) are the strongest part of this codebase. A working hand-rolled
COBOL grammar covering this much of the language is real, nontrivial
engineering — COBOL's grammar is notoriously ugly (context-sensitive
keywords, optional noise words, multiple equivalent syntaxes for the same
statement), and this one handles a large practical subset of it. The AST
design is conventional and sound: one class per COBOL construct, a shared
`CobProcDivItem` base with virtual `gen()`/`dump()`/`proc_xml()`,
polymorphic dispatch driven by the parser as it builds the tree.
Destructors are correctly declared `virtual` where polymorphic deletion
happens (`CobObject`, `CobProcDivItem`) — a detail that's easy to get
wrong and wasn't gotten wrong here.

---

## Where it gets rougher: the generator and runtime layers

This is where "scaffolding" is the more accurate word than "incomplete."

### Stub density

**111 `// TBD` / `// implement...` / `// TODO` markers across ~12,300
lines** of `proc/`, `ast/`, `jgen/`, `util/` — roughly one every 110
lines. Method signatures were laid down widely, bodies filled in
narrowly.

### The runtime library mirrors this exactly

`runtime/com/athato/fileio/AthFieldData.copy()` (all 3 overloads),
`compareTo`, `setRedefine`, `runtime/com/athato/util/Sorter.sort()`,
`CobUtil.initialize()` — real signatures, empty or stub bodies. This
isn't a coincidence; it reads as one author building both sides of a
contract in lockstep and running out of runway on the semantics before
the shapes were done. See `tasklist.md` section 1.3 for the full
method-by-method inventory of what's real vs. stubbed.

### Essentially no error handling

One `try`/`catch` block in the entire `proc`/`ast`/`jgen`/`util`/
`analysis` tree. Everything else is null-pointer checks and silent
fallthrough. `dbg_print()` — a tracing function defined and wired into
`cobmain.c`'s CLI (`debug_level`, `DBG_TRACE`) — is called **zero times**
anywhere in the AST/generator code; `cout <<` (200 uses across `proc/`
and `ast/`) is the de facto logging mechanism instead. Debug
infrastructure was built and then not used.

### Pre-C++11 memory discipline in a codebase that claims C++11

218 `new` / 216 `delete` across `ast/`, `proc/`, `jgen/`, `global.cpp`,
zero smart pointers anywhere outside the vendored PugiXML. That
asymmetry (218 vs. 216) isn't proof of a leak by itself — conditional
paths explain small gaps — but it's the kind of number you can't get
confidence from just by reading; it would need a leak checker (e.g.
`valgrind` or ASan) to resolve, and nobody has run one.

### 55 empty-body copy constructors

`CobStmtX::CobStmtX(const CobStmtX& orig) { }` — declared, do nothing,
don't copy a single member. Example (`proc/CobStmtEvaluate.cpp`):

```cpp
CobStmtEvaluate::CobStmtEvaluate(const CobStmtEvaluate& orig) {
}
```

Harmless today only because everything is heap-allocated and passed by
pointer; a live landmine if anyone ever passes one of these by value.
This looks intentional (explicitly declared) but is very unlikely to be —
boilerplate copy-pasted across 55 files and never filled in.

### Generated Java is built by raw string concatenation

No templating layer, no validation that the output is syntactically
valid Java — `stringstream <<` all the way down. The `"bool found =
false;"` bug found and fixed in a previous session (literal invalid Java
syntax in `proc/CobStmtSearch.cpp`, would have failed on the first real
`SEARCH` statement) is exactly the failure mode this approach invites,
and it's plausible there are siblings of it elsewhere that just haven't
been exercised yet.

### Mixed naming conventions within the same files

`delete_gnamelist()`/`dump_value()` (snake_case, older C-style helpers)
sit next to `addStatement()`/`assignDataTypes()` (camelCase) in the same
`.cpp` file. Cosmetic, but a real signal of code written in different
passes without a style pass to unify it.

---

## Testing and verification: none existed before recent sessions

Before this repo's `samples/`, `runtime/`, and `tasklist.md` work began,
there were zero automated tests, zero sample COBOL files, zero CI, and —
this is the part that most explains the bugs above — no evidence the
generator's output had ever been compiled, let alone run. The
`bool`/`boolean` bug is the smoking gun: that's not a subtle
COBOL-semantics mistake, it's Java that fails on line one of `javac`. It
survived because nothing had ever tried to compile it.

## What's changed, and what it proves (and doesn't)

Three programs have now been verified end-to-end (`Multiplier`,
`ShortestProgram`, `MileageCounter` — see `tasklist.md` section 1.3): real
proof this pipeline can produce *correct*, running output, not just
plausible-looking output. That's a meaningfully different confidence
level than existed before. But it's proof for a narrow slice — simple
WORKING-STORAGE, arithmetic, PERFORM — using **historical output from an
earlier run of the tool**, not output from a fresh `athatomain` build in
this repo. It generalizes to "the generator can work, for the cases it's
been tried on," not yet to "the generator works."

---

## Bottom line

This is a **capable solo/side-project codebase with a strong core and an
unfinished shell** — not unusual for something built incrementally over
years without a test harness forcing correctness along the way. The
parser and AST show real command of the problem domain. The generator and
runtime library show the opposite pattern from what you'd want: breadth
of surface area (every COBOL statement has *a* `gen()`, every runtime
method has *a* signature) without depth of correctness underneath most of
it, and until recently, zero mechanism to ever find out where the depth
was missing.

## Suggested actions (candidates for tasklist.md)

**Merged into `tasklist.md` section 8 ("Code quality hardening") and
section 9's order-of-work.** Track completion there — this list is kept
below as the review's own record of what it recommended, not as a live
checklist; don't check items off here.

- [ ] Build `athatomain` itself in this environment and run it against a
      real sample (`tasklist.md` section 6's smoke test) — the single
      highest-value next step; everything else in this review is easier
      to prioritize once real compiler/runtime errors exist to react to.
- [ ] Run a leak checker (valgrind/ASan) against `athatomain` on a
      representative input to resolve the `new`/`delete` asymmetry
      question one way or the other, rather than leaving it as a guess.
- [ ] Sweep `proc/*.cpp` and `ast/*.cpp` for the 55 empty-body copy
      constructors; either implement them properly (member-wise copy) or
      explicitly `= delete` them so an accidental pass-by-value fails to
      compile instead of silently corrupting state.
- [ ] Decide on and apply a consistent naming convention (camelCase vs.
      snake_case) across `proc/`/`ast/`/`util/`, at least for new code
      going forward.
- [ ] Either wire `dbg_print()` into the AST/generator code paths that
      currently use bare `cout <<`, or remove the unused debug
      infrastructure — having both a defined-but-unused logging facility
      and 200 raw `cout` calls is worse than picking one.
- [ ] Now that `athatomain` output will start being compiled for real
      (once the section-6 smoke test exists), treat every `javac` failure
      as a signal to grep `proc/*.cpp` for other C/C++-syntax-leaking-into
      -Java bugs of the same shape as the `bool`/`boolean` one — this
      class of bug is cheap to find once there's a compiler in the loop,
      and was undetectable before.
- [ ] Consider whether the raw-string-concatenation codegen approach in
      `proc/*.cpp` should eventually move to something with syntax
      awareness (even a lightweight one), given how easy it was for an
      invalid-Java bug to go unnoticed for the tool's whole history so
      far.

---

*This review reflects the `claude/kind-noether-xl7rdb` branch at the time
it was written. Counts and line references will drift as the codebase
changes — re-run the greps in the review process rather than trusting
these numbers indefinitely.*
