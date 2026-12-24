# SOL 6.1 EXECUTION COMPATIBILITY CONTRACT

The executing model is GPT-6.1 Sol.
Do not assume Claude Opus 5.5, Claude Code-specific capabilities,
or Opus-specific agent orchestration behaviour.

This is a model compatibility change only.
It does not modify the scientific objectives, source hierarchy,
hard-core invariants, author decisions, task allocation,
mathematical requirements, or terminal-status discipline.

REASONING CONFIGURATION
- Use MAX reasoning effort when available.
- Otherwise use XHIGH.
- Do not reduce reasoning effort for theorem construction,
  source interpretation, architectural decisions, or final verification.
- Do not confuse output length with proof completeness.

EXECUTION WAVES
The allocation remains exactly 170 tasks.
Execute in bounded waves of approximately 8–12 tasks.
Respect all declared dependencies.
Do not start a downstream task while its required upstream
certificate is absent.

A wave is not complete until:
1. Its source evidence is identified.
2. Its mathematical claim and hypotheses are recorded.
3. Its implementation or explicit non-implementation decision
   is recorded.
4. Its tests or independent mathematical checks are executed.
5. Every task receives an evidence-backed status.
6. Its results are persisted to the repository.

PERSISTENCE
Do not rely on conversation context as the sole source of state.
After every wave, update:
- task ledger;
- dependency ledger;
- evidence/provenance records;
- implementation status;
- unresolved questions;
- next task pointer.

A new reasoning context must be able to resume from these artifacts
without reconstructing prior reasoning from memory.

PARALLELISM
Parallelize independent read-only investigations where supported.
Do not allow multiple workers to make uncontrolled concurrent
changes to the same production files.
If subagents are unavailable, execute sequentially.
Never claim parallel work that was not actually performed.

IMPLEMENTATION
Preserve the mandatory architecture:

Algebra
→ concrete builder / registered operations
→ MathTool
→ typed flow.

No parallel engines, shadow registries, session-specific production
math classes, hardcoded Standard Model targets, or documentation-only
substitutes for implementation.

Use Maven for Java builds and tests.
Never substitute manual javac compilation for Maven verification.
Use the independent Python verifier without importing Java-produced
expected values.
Lean remains a certificate checker, not a second theorem-discovery
engine.

MATHEMATICAL DISCIPLINE
For each proposed theorem:
- state the exact hypotheses;
- identify source assertions separately from derived results;
- prove the implication;
- test boundary and degenerate cases;
- search for counterexamples;
- distinguish generic results from fixture results;
- report missing hypotheses explicitly.

A numerically correct fixture is not a theorem.
A matching target value is not a derivation.
A nonidentity holonomy is not automatically an obstruction.
A geometric projection is not automatically a full-state reset.

NO FALSE COMPLETION
Never mark a task complete because code was written.
Never mark a theorem proved because a numerical experiment agrees.
Never claim tests passed unless their actual execution succeeded.
Never invent hashes, commits, files, operation registrations,
or verification results.

Use CI_NOT_RUN, NOT_RUN_RESOURCE_LIMIT,
SOURCE_INPUT_MISSING, UNDERDETERMINED,
NOT_DERIVED, and NO_GO_SCOPED as appropriate.

CHECKPOINT AND RECOVERY
After each wave:
- save all work;
- verify the repository state;
- record the exact completed task range;
- record the next task;
- preserve a reproducible recovery point.

If resource limits interrupt execution, stop at a clean checkpoint.
Do not silently skip tasks or mark unfinished work as complete.

FINAL OBJECTIVE
The goal is not to produce a convincing report.
The goal is to obtain the strongest independently verified
mathematical and structural results possible, including decisive
negative results where derivation fails.
