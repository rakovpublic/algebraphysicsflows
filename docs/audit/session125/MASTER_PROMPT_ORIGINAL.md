# SESSION 125 — 16-HOUR AUTONOMOUS, PROOF-FIRST STRUCTURAL STANDARD MODEL DERIVATION COMPLETION RUN

**Target repository:** `rakovpublic/algebraphysicsflows`  
**Target branch:** `ccdr-derivation-audit`  
**Starting reference observed during prompt preparation:** `20a825d34bba0eeab2c820c366f29a7a0ec689dd` (2026-12-30 16:27:33 UTC).  
**Latest recorded continuation at that reference:** S124c7; its ledger's next unused continuation task is `T15738`.  
**Required execution window:** 16 continuous elapsed hours from the actual start of this run.  
**Primary objective:** implement and verify the maximum possible portion of the real structural/algebraic Standard Model derivation, working continuously from the authoritative task queue and all connected unresolved dependencies—not merely produce another plan, report, or speculative derivation.

---

## 0. EXECUTION DIRECTIVE — THIS IS AN IMPLEMENTATION ASSIGNMENT

Execute this assignment in the repository. Do not respond with a plan for someone else to execute. Do not spend the session only researching, outlining, or creating future prompts. Read enough to establish the actual state, then implement, run exact checks, fix defects, update the queue, commit, and continue.

You have a wide mandate to complete the structural/algebraic Standard Model derivation in one continuous run. Work autonomously and make ordinary engineering and research decisions without asking for approval. You may alter the task order, eliminate redundant work, introduce a better mathematical formulation, change a proof strategy, or redirect effort when new evidence warrants it. Preserve the original task IDs, decision provenance, and falsification record when doing so.

**The 16-hour requirement is a hard execution window, not a task-count target.** At the beginning, record an immutable UTC start time and deadline (`deadline = start + 16 hours`). Continue active implementation and verification until that deadline. Do not stop after one campaign, one 170-task batch, one session report, one successful local theorem, or the current S124 backlog. Do not treat context compaction as the end of the run. On a normal context reset, reload the original prompt and durable run state and resume. If the platform itself imposes a hard stop that makes 16 hours impossible, preserve the complete continuation state and report the actual elapsed time honestly; never claim that 16 hours were completed when they were not.

At least 90% of the available run should be spent on actual task execution, implementation, mathematical proof, tests, and verification after the initial repository/queue reconciliation. Keep reconnaissance focused. Do not pad the run with idle waits, repeated status narration, redundant searches, or documentation-only tasks while executable blockers remain.

**Do not stop merely because a task is blocked.** Record its exact blocker and evidence, then work on other ready tasks, investigate the missing producer or premise, search for a different native route, or derive a sharper obstruction. A blocked task is not a reason to abandon the 16-hour run.

---

## 1. REPOSITORY CONTEXT AND VERIFIED STARTING FACTS

The public branch inspected before this run was:

- Repository: `https://github.com/rakovpublic/algebraphysicsflows`
- Branch: `ccdr-derivation-audit`
- Observed HEAD: `20a825d34bba0eeab2c820c366f29a7a0ec689dd`
- Parent: `45fe8123bea423135417cd716b530eda8fa17b6e`
- Latest recorded work: Session 124, continuations c1 through c7.
- Latest task-ledger pointer: `docs/audit/session124/continuation7/TASK_LEDGER.json`.
- Latest `next_unused`: `T15738`.

Reconfirm all of these at runtime. The branch may have advanced since this prompt was prepared. Do not reset, overwrite, or force the branch to the observed hash. Work from the actual current branch tip and record the difference.

### 1.1 The 4,096 issue — preserve the denominator, reconstruct the real queue

The latest S124c5/c7 accounting records:

```json
{
  "original_obligations": {
    "total": 4096,
    "references": 2207,
    "partial": 192,
    "scientific_or_original_unproved": 3,
    "not_executed": 3901,
    "new_full_original_physical_closures": 0
  }
}
```

These are ledger counters/attributes. Do **not** assume they are mutually exclusive or add them together. In particular:

- `4096` is the recorded total of original obligations.
- It is **not, by itself, proof that a flat active queue of 4,096 executable task records currently exists**.
- `3901` is the recorded `not_executed` counter, not permission to invent 3,901 new task descriptions.
- Continuation tasks use a later ID space (`T15660` onward); the S124c7 ledger points to `T15738` next.

Your first job is to locate and reconcile the actual canonical item-level queue, original obligation register, continuation ledgers, dependency graph, and current status records. Search the whole repository and all available session evidence—not only one JSON file. Determine whether the full 4,096 original items are individually materialized, distributed among files, represented by references, or only summarized by the aggregate counter. Record the answer with exact paths, counts, hashes and unresolved ambiguity.

**Never fabricate queue rows, renumber original obligations, collapse multiple originals into one without a mapping, or mark an item complete because a related continuation task was completed.** If an original task record is missing, classify it `NOT_RECOVERED` and search for it. If only the aggregate denominator is available, say so explicitly and preserve it as the denominator while executing all recoverable active task records plus new continuation work.

Create a machine-readable run queue (`docs/audit/session125/TASK_QUEUE_RUN.json`) that references—not replaces—the authoritative source ledgers. Each run-queue item must include as applicable:

- original task ID(s), continuation task ID, source file and source SHA;
- exact obligation text and dependency IDs;
- current source status and independently verified status;
- blockers, proof/evidence links and code/test locations;
- priority, priority rationale and downstream dependants;
- run status (`NOT_STARTED`, `IN_PROGRESS`, `IMPLEMENTED_UNVERIFIED`, `VERIFIED_SCOPED`, `DERIVED`, `NO_GO_SCOPED`, `BLOCKED_DEPENDENCY`, `UNDERDETERMINED`, `FALSIFIED`, `NOT_RECOVERED`, or a more precise established project status);
- actual terminal evidence, test commands and exit statuses.

Retain every authoritative task ID and status in the source ledger. The run queue is an execution projection, not a replacement ledger.

### 1.2 Current S124c7 state — use as a starting point, not a ceiling

The freshest continuation ledger is `docs/audit/session124/continuation7/TASK_LEDGER.json`. It records `T15727`–`T15737`, `next_unused: T15738`, and the following immediate technical gap:

> Independent exact constraint-tangent square checks exist for 24 cases; the typed Java solver bound to actual affine reset parents remains outstanding.

The c7 derivation's next verification cut is to restrict the differential square to the **actual affine constraints** and bind the solver to the real reset parents. The current ambient coordinate-deletion square is not a substitute. The prototype checks include synthetic nonzero constraint examples; a native physical claim requires the actual constraints and their parent transport from the source model.

The c7 derivation also records the upstream source route as:

`SOURCE_EVENT_BLOCKED_MISSING_NATIVE_PRODUCERS`

The missing upstream producer chain includes the state-to-balance/entropy-area projection and complete native reset/physical leaf. The existing typed event and comparator objects do not yet produce the native state-to-labelled-spinor endpoint map. This is a central physics/derivation blocker, not a minor documentation omission.

### 1.3 S124C5 testing — specifically audit and close all real gaps

Inspect these exact artifacts before changing them:

- `docs/audit/session124/continuation5/TASK_LEDGER.json`
- `docs/audit/session124/continuation5/DERIVATION.md`
- `docs/audit/session124/continuation5/VERIFICATION.md`
- `docs/audit/session124/continuation5/evidence/`
- `tools/session124/independent124_c5_extensions.py`
- `tools/session124/verify124_c5_radials.py`
- `tools/session124/verify124_c5_diagram.py`
- `tools/session124/verify124_c5_forks.py`
- `tools/session124/verify124_c5_stabilizers.py`
- `groupimp/src/main/java/mathematics/jordan/Session124SourceExtensions.java`
- `Session124FiniteRadialExtension.java`
- `Session124ForkJetLifts.java`
- `Session124SourceDiagram.java`
- `Session124DiagramReduction.java`
- `Session124ExtensionSequence.java`
- `groupimp/src/test/java/mathematics/jordan/Session124SourceExtensionsTest.java`

S124c5 reports five passing independent Python exact checkers and 15 inherited exact receipts reproduced byte-for-byte. Its Java/Maven commands at the c5 code epoch stopped before compilation because Java and Maven were not present; zero Java tests were executed at that epoch. **Do not misstate this as proof that c5 Java code has never been tested:** the c7 verification later reports a successful 121-test focused Maven run that explicitly included `Session124SourceExtensionsTest`, the integrated c5 test class. That class exercises c5 extension, finite radial, fork, exact sequence, diagram/reduction and stabilizer paths, but much of this coverage is combined in one large test method. The c7 focused pass is useful later evidence; it does not establish the c5 historical run succeeded, does not prove every branch/boundary is covered, and does not replace a completed full clean module suite.

Your c5 recovery obligation is therefore precise:

1. Re-run all five c5 independent exact checkers from fresh inputs and compare each fresh receipt with its committed receipt using `cmp` (or byte-equivalent hash checks). Re-run inherited c1–c4 exact checkers and preserve dependency order.
2. Execute `Session124SourceExtensionsTest` alone at the current source epoch and confirm the actual class/test report. Then execute all affected S124 tests together.
3. Build a method/branch/claim-to-test matrix for every c5 production operation. Add targeted JUnit tests where the integrated method leaves a material gap; do not duplicate assertions merely to inflate test counts.
4. Cover, at minimum, the actual 28-arrow catalogue and its 12 nonidentity arrows; all 42 ordered compositions; all 16 fork pairs; identity and nonidentity arrows; affine, projective, strict-horizontal and common-orbit domains; pure/mixed/rank-seven stages; the 3→5 and 3→8 radial obstructions; the positive and rejected finite radial candidates; straight-versus-curved path behavior; parent-identity rejection; diagram consistency; and diagonal versus component-wise stabilizer distinctions.
5. Add adverse controls/mutation tests for wrong parent objects, wrong map direction, wrong dimensions/ranks, omitted arrows, false admission, an incorrect quadratic relation, a fabricated physical interpretation, and tampered receipts. Each negative test must reject the corruption for the intended reason.
6. Verify repeatability in one JVM, fixture clearing, deterministic catalogue generation, serialization where applicable, and source registration. Preserve the exact mathematical expectations; do not weaken tests to get green.
7. If a c5 result is already adequately covered, record the evidence and do not waste time rewriting it. The priority is missing coverage and a full, current, reproducible test result.

The c5 exact facts to preserve while testing include (within the stated finite hypotheses): the affine cokernel on the two source-3 refinements 3→5 and 3→8; projective lift surjectivity on the tested nonidentity arrows; the radial obstruction; the finite relation `λ₀ λ₂ − λ₁ λ₃ = 0`; the one-dimensional coherent fork obstruction at `5 ← 3 → 8`; the 16-object/28-arrow diagram; and the difference between simultaneous diagonal Spin action and the component-wise orbit quotient. These are scoped finite results, not physical gauge or family theorems.

---

## 2. NON-NEGOTIABLE SCIENTIFIC INVARIANTS AND GOVERNANCE

The goal is the strongest result the mathematics actually supports—not an appearance of completion.

### 2.1 The CCDR hard core is unchanged

Preserve the governing model:

- local asynchronous evolution;
- one-dimension-at-a-time dimensional reduction;
- local saturation `χ_D^sat → 1`;
- sequential cascade structure.

Do not replace it with simultaneous/global collapse, a global clock, oscillating crystallization, time-crystal language, or a rank-one-purity postulate. Saturation is not purity. A geometric fold address, chart convention or finite label arrow is not automatically a native physical transition. Never promote prescribed rates or `N_PRESCRIBED_ONLY` quantities into physical rates.

### 2.2 Author decisions and extensions are binding constraints

Read the newest complete author-decision register and extension register at the actual HEAD. At minimum recover the relevant S96/S120 and all later decision records; do not assume a summarized decision is the original record. Preserve the exact decision source path, version and status.

The current S124 governance record carries, among others:

- AD-85: strict algebra/Lorentz separation remains distinct from SPLIT_ALL; do not infer a Lorentz split under STRICT.
- AD-92: state local results with an explicit orientation datum; this is not permission to invent a global physical orientation law.
- AD-93: `Q* = {F_UPDATE, D_FOLD, H_UNIQUE, CLIFFOLD}` remains conditional; no promotion of U-RESTRICT or related readings to adopted physics.
- AD-94: STRICT governs; report SPLIT_ALL separately.
- AD-95: retain the fold-reflection transport no-go and investigate alternatives; do not silently substitute fold reflection for physical transport.
- AD-96: establish a frame-free history carrier before an equivariant family index.
- AD-97: NOT YET; no new physical premise was adopted.
- AD-150: preserve the original fixed-`(A,J)`, `n>0` equipment bound and its exact scope.
- AD-226: sequential core retained; no global simultaneity or rank-one-purity replacement.
- AD-227: fixed-atlas reconciliation required; do not relabel a failing atlas as repaired.
- AD-228: report both alternatives; adopt neither without authorization.
- AD-229: no imported E8 induction as a proof of native induction.
- AD-230: no native update-law adoption yet.
- AD-231: no spectral-flag premise adoption.
- AD-232: no universal transporter adoption.
- AD-233/234: controlled theory revision and changing the mathematical object/mechanism after a proved obstruction are authorized, provided the original claim and its failure remain visible and no new physical premise is smuggled in.
- AD-235: any displayed subgroup chain must pass an exact group-theoretic audit.
- AD-236: the three-direction claim is a source assertion, not a family theorem.
- AD-237: no metric/tensor promotion without provenance.

These descriptions are a navigation aid only. Verify the full current author register before relying on them. Record any changed or superseding decision. No conditional, provisional, declared, supplied, comparison-only or author-definition item becomes an adopted physical premise by implication.

Preserve current extension status unless a later authoritative decision says otherwise. Historical records include X1a and X3 provisional, X4 adopted, and the specific native resolutions of X11/X15/X19. X23a remains bound to its author definition with A1 a separate predicate. Do not adopt `D_FOLD`, `H_UNIQUE`, `P_K_N_DEG`, `ISO_CARRIER`, S3 or any new physical interpretation without the required explicit decision.

### 2.3 Exact P7 gates — do not bypass or cosmetically redefine

P7 (CDT–EJP) is currently the strongest finite structural route, not an established physical theory. The current S124 governance records four major gates:

1. Fixed full P7 atlas: `UNREPAIRED 15:0 / DNT`.
2. Original AD-150 fixed-`(A,J)`, `n>0` bound: `12n ≤ rank_C(L+R−LR) ≤ 24n < 32n`.
3. Native AD-229 induction: unproved.
4. Completed-S-only equipment elimination: unproved.

Keep the old and revised formulations side by side if a legitimate counterexample forces a change. A changed object or premise must not be represented as closure of the original gate. Reconcile the atlas using the exact compatibility and transport conditions; do not alter its denominator, drop failing cases, weaken admission or import an external identification.

### 2.4 What must actually be derived before claiming “Standard Model derived”

Search, implement and prove the required dependency chain, including all dependencies exposed by the current repository:

- native asynchronous source/event and update/reset mechanism;
- actual state-to-label (spinor/source) map with identity/provenance to the native event parents;
- admissibility and event-selected local transition derivative/jet;
- a source-derived pairing, metric and kinetic/operator law (not a chosen comparator or a fitted operator);
- a proved physical field carrier and its grading/real/chiral structure;
- marked physical gauge action, global group, subgroup chain, quotient/kernel and exact charge lattice, including hypercharge normalization and any discrete quotient;
- matter representation, chirality, anomaly cancellation and family multiplicity from a frame-free native history/carrier/index mechanism;
- Higgs/scalar carrier, doublet–triplet distinction, interactions, Yukawa structure, neutrino/Majorana/Dirac channels where relevant;
- Lorentz/spacetime interpretation, continuum/local gauging and the mathematical domain of the physical operator;
- every required independent falsifiability/observable consequence that the research program actually supports.

This list is not a licence to hardcode familiar Standard Model answers. Derive each item from native algebra and flow, or state exactly why it remains conditional, underdetermined, falsified, no-go-scoped or blocked. No target values (gauge groups, charges, six sector types, family count three, Higgs doublet, anomaly cancellation) may appear as production inputs or be selected by target matching. No numerical coincidence or dimension match is a derivation.

---

## 3. FIRST-HOUR RECONCILIATION — THEN EXECUTE

Use the first part of the run to establish the state, not to create a long new investigation plan.

### 3.1 Protect the workspace

1. Record `date -u` and an offset-aware local timestamp. Set `RUN_STARTED_AT_UTC` once and `RUN_DEADLINE_AT_UTC = RUN_STARTED_AT_UTC + 16h`. Store both. Never reset them after a context compaction or agent restart.
2. Run and save `git status --short --branch`, `git rev-parse HEAD`, `git branch --show-current`, `git remote -v`, `git diff --stat`, `git diff --cached --stat`, and relevant untracked-file inventory. Identify user changes. Do not discard, overwrite, clean, stash-drop, reset or commit unrelated user changes.
3. Confirm the current branch is `ccdr-derivation-audit`. If it is not, stop only the destructive operation, preserve the current worktree, and make the safest non-destructive correction possible. Never force-push or rewrite history.
4. Confirm whether the repository already contains `docs/audit/session125/`. If it exists, inspect and resume rather than overwrite it. Otherwise create the session folder.
5. Preserve this complete prompt byte-for-byte as `docs/audit/session125/MASTER_PROMPT_ORIGINAL.md`. Preserve the user's mandate separately as `USER_MANDATE.md`. Compute and store SHA-256 for both.
6. Snapshot the exact governing master/context documents and author-decision register paths/hashes that were present at run start. The repository's root `CCDR_MASTER_CHECKPOINT.md` is historically stale relative to S124; treat it as historical context unless a newly verified pointer makes it current. `docs/MASTER_PROMPT_32_CATEGORY_AUDIT.md` is a Campaign 32 mathematics-audit prompt, not automatically the current SM task queue or newest master mandate. Do not mistake either file for the complete current state.

### 3.2 Read in dependency-aware order

Read the following, then follow every referenced predecessor/decision/source needed to understand the active theorem:

1. `docs/audit/session124/continuation7/TASK_LEDGER.json`, `DERIVATION.md`, `VERIFICATION.md`.
2. `docs/audit/session124/continuation6/{TASK_LEDGER.json,DERIVATION.md,VERIFICATION.md}`.
3. `docs/audit/session124/continuation5/{TASK_LEDGER.json,DERIVATION.md,VERIFICATION.md}` and c5 evidence receipts.
4. `docs/audit/session124/{HANDOFF.md,GOVERNANCE.md,DEPENDENCIES.json,PATH_COMPARISON.md,DERIVATION.md,VERIFICATION.json,ARTICLE_DRAFT.md,REPRODUCE.md}`.
5. S123 root and continuation handoffs, particularly `docs/audit/session123/HANDOFF.md` and `docs/audit/session123/continuation3/HANDOFF.md`.
6. Latest applicable author-decision registers, rulebooks, extension registers, blocker/dependency ledgers, and source-identity/release bindings.
7. Current production implementations, registration owner, MathTool, typed graph and affected tests. Trace real call sites and actual object identity.
8. Historical master checkpoints and session reports only as needed to recover original obligations or earlier attempts. Mark stale/superseded evidence accurately.

Search all repository files for task queues, task ledgers, checkpoints, continuation pointers, `next_unused`, unresolved IDs, `NOT_EXECUTED`, `NOT_RECOVERED`, missing tests, and references to original 4096 obligations. Use machine parsing where possible. Reconcile conflicting records by source authority, timestamp, commit ancestry and exact code epoch; never choose the most convenient status.

### 3.3 Establish the immediate execution frontier

At the observed S124c7 state, begin with `T15738` unless a newer authoritative ledger has advanced it. T15738's likely technical scope is the actual affine-constraint tangent solver for the differential square. Confirm the real task definition and dependencies from the current ledger before coding.

At the same time, keep the deeper physical bridge on the critical path: the actual native state/event/reset-to-labelled-spinor producer and the source-derived update/jet/operator. Do not spend the entire 16 hours perfecting a conditional coordinate square while the native producer path remains uninvestigated.

---

## 4. HIGH-PRIORITY RESEARCH AND IMPLEMENTATION PROGRAM

Work across the following connected streams. Change their order dynamically based on exact evidence and dependencies.

### Stream A — Native asynchronous event → state → source/spinor label → selected jet

This is the central structural bottleneck.

1. Trace the complete production route from the native CCDR local state and event through balance/entropy-area projection, queue/cascade transition, reset and physical leaf to the actual labelled spinor/source data.
2. Identify every upstream producer, missing edge, declared-only substitute, state digest, adapter, fixture and type boundary. Distinguish a diagnostic hash from object identity and from a complete state fingerprint. Preserve strict parent identity and provenance.
3. Search prior sessions for attempts, counterexamples, rejected mappings, source-recovery records and shortcuts. Reuse verified producers if they genuinely have the right parents; do not create a second simulated event engine.
4. Prove the one-dimension-at-a-time local update and endpoint admissibility on actual pre/post states. A chart deletion, a fixed label injection or a comparator event is not a native event unless the native source mechanism proves it.
5. Construct an actual state-to-labelled-spinor evaluation only from real native state inputs. Reject dimension-, rank-, axis-, chart- or target-shaped label inference.
6. Establish the local tangent/jet from actual pre/post states and the admitted source map. Do not prescribe an affine representative derivative, common scale, pairing or operator.
7. Derive which pairing/kinetic/action operator is forced by the event, if any. Prove uniqueness or enumerate the exact residual freedom. A finite commuting square or a calibrated representative does not select the physical law.
8. If the present P7 label-restriction route is blocked, search another native source mechanism and compare it exactly. Do not claim a universal impossibility from failure of one finite route.

Use the c7 observations as exact conditional countermodels, not as assumptions: finite endpoint/ray data permit a common scale derivative ambiguity; a supplied coarse derivative may fail to lift through the label restriction; ambient deletion can hide a non-surjective constrained tangent map. Address these with native parents and actual constraints.

### Stream B — T15738 and the actual constrained differential square

Implement the next task only after reading its exact task record and source contracts.

For an affine reset `r(x)=Jx+t` carrying `A⁻x=b⁻` into `A⁺y=b⁺`, derive and implement the tangent map `J_t = J|ker(A⁻)` and verify the actual constraint transport. Do not infer tangent surjectivity from ambient surjectivity.

For each admitted chart/arrow/domain, compute exact image, kernel, cokernel and the obstruction to lifting a supplied coarse derivative through the actual label restriction. The c7 derivation gives the relevant conditional form: for `C:ker A⁺→G⁺` and `π:G⁺→coker R`, the obstruction is `π C|im(J_t)`; solutions, when they exist, differ by `Hom(ker A⁻,ker R)`. Derive this against the exact parents and data actually used in the repository; do not copy a formula without checking domains/codomains and assumptions.

Required tests:

- actual native zero/nonzero constraint inputs, with parent identity and constraint-transport assertions;
- synthetic nonzero constraints clearly marked `SYNTHETIC_CONTROL`, not native evidence;
- one-axis deletion and general rank edge cases;
- affine and projected/ray domains separated;
- rejected obstruction columns retained and inspectable;
- no particular lift exposed for rejected squares;
- exact basis-change invariance, composition, and wrong-parent rejection;
- independent exact elimination from raw source data.

If the native constraints do not exist upstream, do not invent them. Still implement the correctly scoped typed algebraic solver, record its conditional scope, and move immediately to the missing producer and other ready work.

### Stream C — Complete P7 and all nine foundational route assessment

P7 remains the strongest existing finite route. Reassess P1–P5 and P8–P9 whenever a real shortcut or native functor is found. P6 is frozen unless an authoritative later decision explicitly unfreezes it.

For each route, test whether there is an actual source-preserving map carrying the algebra, grading, metric, action, state provenance, transition and field representation. A shared label or isomorphic dimension is not enough. Build exact commuting diagrams and independent checks. Do not transfer a P7 result to another route without proving the functor/intertwiner and all needed structures.

For P7, execute a full, exact reconciliation of the `15:0 / DNT` atlas and all four gates. If an obstruction points to a better object or mechanism, use the controlled theory-revision permission: retain the original theorem and failure, state the revised object, prove the relationship (or explicitly say there is none), and rerun all gates without quietly changing the denominator.

### Stream D — Physical gauge group, charge, matter, families, Higgs, interactions

After a native carrier/jet/operator exists—or in parallel with independent prerequisite tasks—close every downstream structural gap with real constructions:

- raw versus marked source stabilizer and the actual physical action;
- exact group generators, group closure, global form, centre/kernel and quotient;
- exact compactness, subgroup chain and any discrete quotient;
- hypercharge generator, normalization, charge lattice and representation weights;
- chiral matter representation, grading and real/anti-linear structure;
- family multiplicity from a frame-free history carrier and a justified equivariant index;
- exact anomaly cancellation for the physical spectrum, with local and global anomalies separated;
- Higgs module, doublet–triplet separation, potential, Yukawa maps and interaction terms;
- neutrino channels, mass terms and their permitted symmetries;
- Lorentz/spacetime representation and continuum/local gauge limit.

Do not turn earlier candidate results into facts. For example, the S124 finite raw-ray tangent/stabilizer is not automatically a marked gauge quotient; a neutral source coefficient is not a Higgs doublet; a finite split rank is not a family index; a declared pairing is not a selected kinetic operator; an anomaly calculation on a supplied spectrum is not derivation of that spectrum.

### Stream E — Exact software and research-program completeness

Audit all unresolved task records and tests beyond S124. Search for old blocker registers and source gaps hidden by summaries. Investigate whether completed lemmas make several queued tasks redundant or jointly solvable. Retain traceability to each original item. Run all required tasks executable under the current code architecture; do not limit work to a newly written continuation prompt or article.

---

## 5. STRATEGY: BE CREATIVE, SEARCH FOR SHORTCUTS, AND CHANGE PRIORITIES WHEN EVIDENCE REQUIRES IT

You are explicitly authorized to improve the strategy. Use this method:

1. **Recover the decision history.** Search author-decision JSON/Markdown, extension registers, session handoffs, blocker/dependency registers, falsification records, issue/PR discussions if available, and prior source diffs. Extract exact accepted/rejected shortcuts and abandoned routes.
2. **Search for already-proved lemmas and implemented primitives.** Inspect all relevant Java builders, typed operations, exact linear algebra, Lie/representation tools, graph/category structures, finite-path operators, certificates and independent verifiers. Prefer composition of existing primitives over new infrastructure.
3. **Build the dependency DAG.** Identify the smallest set of missing lemmas/producers on the critical path to physical selection. Prioritize a producer that unlocks multiple downstream tasks over a new catalogue comparison with no physical parent.
4. **Seek theorem shortcuts.** Look for exact universal properties, rank-nullity identities, quotient/extension sequences, polarization identities, invariant theory, orbit/stabilizer bounds, representation-theoretic classification, obstruction/cokernel arguments, functoriality, factorization, normal forms, exact symmetries, no-go theorems under stated hypotheses, and constructive uniqueness. Use them only when all hypotheses are proved in this model.
5. **Use minimal counterexamples early.** Before broad enumeration, derive the smallest exact witness that distinguishes candidate mechanisms. Expand only if needed for completeness or a physical claim.
6. **Exploit equivalence and redundancy.** If multiple queued items reduce to one theorem, prove the theorem once and map the proof to each original item without deleting its ID. If a task has become logically impossible under a proved obstruction, record a scoped terminal result and redirect dependants.
7. **Revise downstream priorities immediately.** After every major discovery, recompute the DAG and priority queue. Record `old_priority → new_priority`, the evidence and the expected downstream effect in `PRIORITY_DECISIONS.md`. Do not cling to a stale roadmap.
8. **Compare alternative mechanisms.** If a candidate no-go is route-specific, test other permitted carriers/paths. If an alternate mechanism works, show exactly which assumptions differ and whether it is native, conditional, declared or supplied.
9. **Preserve falsifications.** A failed conjecture is useful data. Never delete or rewrite its failure to make a later strategy look successful. Record the corrected statement and domain.
10. **Avoid research loops.** If two consecutive tasks reproduce the same obstruction without reducing its hypothesis set or exposing a new producer, stop that branch and pivot to the upstream cause or a distinct route.

Priority scoring should reward (i) direct progress on a physical critical-path dependency, (ii) a task that unblocks many downstream tasks, (iii) a known correctness defect or missing verification, (iv) a decisive exact theorem/counterexample, and (v) task readiness. Purely presentational work receives low priority until implementation and verification are complete. This priority score is an execution aid, not a change to the mathematical acceptance standard.

---

## 6. REQUIRED PRODUCTION ARCHITECTURE — NO PARALLEL ENGINE

Follow the repository's established architecture exactly:

`Algebra → existing concrete builder / registered operations → MathTool → typed flow / Session107TypedGraph`.

The S124 dependencies identify the production route as the existing `CCDRSession120Operations.Structural` owner, MathTool and `Session107TypedGraph`. Extend that owner, its established registered operation-input carriers, typed graph, scenario matrix/catalogue and tests. Continue using the existing exact engines (including Qi, RationalMatrix/RationalEchelon, ExactLieAlgebra, native Spin/isotropy infrastructure and the single S121 law evaluator) where applicable.

Rules:

- No parallel algebra engine, wrapper engine, shadow registry, duplicate dispatcher, independent task framework pretending to be production, docs-only pseudo-implementation, or new test-only production semantics.
- No hardcoded Standard Model matrices, gauge groups, charges, multiplicities, family count, six-sector answer, Higgs target or desired dimension.
- No silent use of fixture constants as native physical data. Fixtures must be labelled and typed by provenance.
- Use actual object identity for native parents where required; diagnostic state hashes are not parent identity.
- Make domain, source, parent, frame, orientation, grading, metric and provenance explicit in typed contracts.
- Reuse exact arithmetic and preserve exact signs, basis orders, coefficient fields and summation order where those are part of a verified contract.
- Register each new operation through the existing Algebra/MathTool/typed graph pathway. Update the full operation catalogue and coverage manifest deterministically.
- Preserve serialization compatibility and flow round-trips. Add no hidden mutable singleton state or fixture leakage.
- Do not move production code into tests, or tests into production, to bypass Maven.
- Do not introduce approximations, floating tolerances, random test fixtures without fixed seeds, or external scientific data as proof inputs.
- If an architecture change is genuinely necessary, prove why the established route cannot express the required construction, document the change as a reviewed architecture decision, and preserve a compatibility/reconciliation test. Do not use it to evade the architecture.

---

## 7. VERIFICATION, TESTS, AND BUILD GATES

Verification is part of implementation, not an optional final phase.

### 7.1 Toolchain and Maven

The project uses Maven; `groupimp/pom.xml` targets Java 8 source/bytecode, and S124c7 reports a provisioned Temurin JDK 17.0.21.1+2 with Maven 3.9.11. Start by checking the actual environment. If the repo's approved checksum-pinned bootstrap is available and the toolchain is missing, inspect and run `tools/bootstrap-java.sh` under its documented contract, then `source tools/java-env.sh`. Do not install arbitrary unpinned binaries.

Use Maven as the authoritative Java build/test path. **Never substitute manual `javac`** or claim Maven passed based on a compile-only workaround.

At the start, capture the pre-change focused and relevant baseline tests where feasible. After each task, run focused affected tests. At milestones, run the broader regression. Before stopping, run a clean full `groupimp` module test at the strongest feasible heap and the `testjson` module, and report what actually ran.

S124c7's documented full command is a useful reference, but verify current properties before use:

```bash
source tools/java-env.sh
MAVEN_OPTS=-Xmx500m mvn -B -f groupimp/pom.xml \
  -Ds101.build.directory=/tmp/session125-full -DargLine=-Xmx1500m clean test
mvn -B -f testjson/pom.xml clean test
```

Use separate build directories per epoch. Do not let stale target artifacts masquerade as a clean build. Preserve failed runs and their logs; a later pass supersedes them only for the exact same scope and source epoch.

The `testjson` module previously reported `No tests to run`; record the successful Maven exit separately from actual test coverage. Do not call it a meaningful test pass if it executes no tests.

S124c7 had a successful 121-test focused regression including S124, Session78 and Session94 tests, but its final full clean `groupimp` retry was not recorded as a complete suite pass. Prior full attempts exposed heap exhaustion in Session78 and Session94; c7 introduced exact sparse/streaming repairs and focused passes, but a completed full clean run remains required.

### 7.2 Exact independent Python verification

Independent verifiers must rebuild from original/raw source data and must not consume Java success flags as proof. Every receipt must carry code/source epoch, command, exit status, checker SHA, receipt SHA, scope, count and corruption controls. Run exact arithmetic; no floating approximations.

At minimum, rerun the full c5 checker set listed above and the c6/c7 checkers. Respect dependencies when a verifier consumes another verifier's receipt; do not race parallel processes that require a not-yet-written file. Compare byte-for-byte against committed receipts when reproducibility is claimed. If the expected receipt changes, explain why, regenerate it from raw inputs, review the diff and keep the prior receipt.

For every new theorem, develop a second derivation/check that is independent in the meaningful mathematical sense (different construction, direct matrix elimination, alternate identity, raw-input reconstruction, or proof checker). Merely translating the same implementation line-by-line into Python is not sufficient.

Use mutation/corruption controls to demonstrate that the proof and tests reject wrong parents, omitted rows, sign errors, wrong ranks, false physical provenance and incorrect target claims. Record surviving mutants as uncovered or untested; do not call an incomplete mutation sample comprehensive.

### 7.3 Additional mandatory checks

- `git diff --check` and whitespace/conflict-marker checks.
- Full operation/catalogue/coverage manifest regenerated and checked against runtime registration.
- Affected test isolation and full-suite test-name accounting; no fabricated single total from overlapping reports.
- Serialization round-trip, repeated invocation and fixture-reset tests for stateful operations.
- Independent source-file SHA/hash binding where release claims depend on it.
- If CI is available and authorized, execute it. Otherwise state `CI_NOT_RUN`; do not invent a CI result.
- Lean is a certificate checker only. Use it only for an actual supported proof obligation; do not claim a Lean proof unless a certificate was checked successfully.
- Keep all known failed, blocked, timed-out, superseded and resource-limited epochs in the verification report with precise scope.

### 7.4 What constitutes task completion

A task is not complete because code compiles, a Python script passes, a report is written, or a target number appears. Require, as applicable:

1. exact task definition and assumptions;
2. mathematical argument or explicit scoped no-go/underdetermination proof;
3. production implementation through the native architecture;
4. positive, boundary, negative and corruption tests;
5. independent exact reconstruction;
6. focused Maven run and affected regression;
7. provenance, parent identity and status classification;
8. updated dependencies, task ledger, derivation and verification records;
9. reproducible commands/evidence and commit identity.

If the environment blocks a gate, record `BLOCKED_TOOLCHAIN`, `NOT_RUN_RESOURCE_LIMIT`, `CI_NOT_RUN` or the actual precise status. Never mark a task `VERIFIED` by inference.

---

## 8. CONTEXT-COMPACTION AND SESSION-RECOVERY PROTOCOL — MANDATORY

Context compaction must not erase the original mandate, the start time, decisions, the current in-progress task, or valuable mathematical details. The repository's durable run files—not the conversation summary—are the source of truth.

### 8.1 Create these durable files immediately

Under `docs/audit/session125/` (or the existing session directory if resuming), maintain:

- `MASTER_PROMPT_ORIGINAL.md` — exact byte-for-byte copy of this entire prompt, immutable after initialization.
- `USER_MANDATE.md` — user's original request and any explicit scope constraints, unchanged.
- `START_CONTEXT_MANIFEST.json` — starting HEAD/tree, branch, remotes, start/deadline UTC, original prompt SHA-256, baseline master/context document paths and hashes, author-decision/extension register hashes, toolchain facts.
- `TASK_QUEUE_RUN.json` — reconciled executable projection of original and continuation task records, with preserved IDs.
- `RUN_STATE.json` — compact machine-readable live state.
- `RUN_CHECKPOINT.md` — human-readable mathematical/engineering continuation record.
- `PRIORITY_DECISIONS.md` — every material strategy/prioritization change, what evidence triggered it and which downstream tasks moved.
- `DECISIONS_APPLIED.md` — author decisions actually applied, exact source/version, and prohibited inferences.
- `DERIVATION.md` — cumulative theorem/lemma/obstruction statements, hypotheses, proof links and scope.
- `VERIFICATION.md` — exact commands, source epochs, receipts, exit statuses, failure history and test counts.
- `HANDOFF.md` — last completed task, current in-progress task, next exact action and recovery instructions.
- `evidence/` — raw inputs, independent receipts, Maven logs, manifests and checksums, organized by task/epoch.

Do not overwrite an earlier session's evidence or prompt. Add new continuation files or immutable versioned artifacts.

### 8.2 Checkpoint frequency

Write and flush a checkpoint:

- immediately after start-time/deadline capture;
- before any potentially destructive operation;
- after every completed task or logically complete task sub-step;
- after every important theorem, counterexample, route decision or new blocker;
- at least every 10 minutes during long tasks;
- before running a long Maven or independent job;
- after each long job completes or fails;
- before a predicted context-compaction boundary or any agent/session restart;
- at the end of the run.

A checkpoint must be useful enough that a fresh agent can resume without reading the entire chat history. Include exact code locations and equations; do not compress away the mathematical details needed to continue.

### 8.3 Required `RUN_STATE.json` fields

Keep at least:

```json
{
  "session": 125,
  "repository": "rakovpublic/algebraphysicsflows",
  "branch": "ccdr-derivation-audit",
  "run_started_at_utc": "FIXED_AT_LAUNCH",
  "run_deadline_at_utc": "FIXED_START_PLUS_16H",
  "starting_head": "ACTUAL_START_HEAD",
  "current_head": "LATEST_HEAD",
  "original_prompt_path": "docs/audit/session125/MASTER_PROMPT_ORIGINAL.md",
  "original_prompt_sha256": "...",
  "last_fully_implemented_task_id": "...",
  "in_progress_task_id": "...",
  "in_progress_task_status": "...",
  "last_checkpoint_at_utc": "...",
  "active_priority_frontier": ["..."],
  "blocked_tasks": [{"id":"...","reason":"...","evidence":"..."}],
  "uncommitted_changes": [{"path":"...","purpose":"...","state":"..."}],
  "last_verified_code_epoch": "...",
  "last_focused_maven_result": "...",
  "last_full_maven_result": "...",
  "last_independent_receipts": ["..."],
  "next_exact_action": "..."
}
```

Use actual values, not placeholders. Also record the original-obligation counters separately from the active continuation queue counts.

### 8.4 Exact actions when compaction is imminent or has just occurred

**Before compaction:**

1. Stop starting new high-risk edits.
2. Save all source changes and outputs; do not discard uncommitted work.
3. Write `RUN_STATE.json`, `RUN_CHECKPOINT.md`, `HANDOFF.md`, task queue updates and current diff/status.
4. Record the in-progress task's last fully verified step, exact pending step, relevant equations, test commands and temporary files.
5. Compute/record the prompt and checkpoint hashes; ensure the original prompt file is unchanged.
6. Commit a logically complete unit if safe. Do not commit unrelated user changes or half-baked results merely to get a clean tree.

**Immediately after compaction/restart:**

1. Re-open and read `MASTER_PROMPT_ORIGINAL.md` from disk in full. Verify its SHA-256 matches `START_CONTEXT_MANIFEST.json`. Do not rely on memory, a compacted transcript, or a short summary instead.
2. Re-read `USER_MANDATE.md`, `START_CONTEXT_MANIFEST.json`, `RUN_STATE.json`, `RUN_CHECKPOINT.md`, `HANDOFF.md`, and `TASK_QUEUE_RUN.json`.
3. Re-read `PRIORITY_DECISIONS.md` and `DECISIONS_APPLIED.md`.
4. Re-check actual `git status`, HEAD, branch, diff and untracked files. Reconcile the files with the last recorded code epoch; preserve all current modifications.
5. Re-open the authoritative current task ledger and the exact derivation/verification evidence for the in-progress task. If the branch advanced, compare it; never assume the old state is current.
6. Re-run the smallest relevant test or verifier if the last state is ambiguous. Do not mark the interrupted task complete based only on its prior status note.
7. Continue the exact in-progress task from its first unverified step, then continue the priority queue.
8. Preserve the original `RUN_STARTED_AT_UTC` and `RUN_DEADLINE_AT_UTC`. **Do not restart the 16-hour clock after compaction.**

The recovery sequence is mandatory for every compaction, not an optional suggestion. If the environment offers a persistent execution or agent-continuation mechanism, use it to keep the same run alive. If it does not, leave complete recovery state and accurately report the limitation rather than pretending that work continued.

---

## 9. TASK EXECUTION LOOP — REPEAT UNTIL THE FIXED 16-HOUR DEADLINE

Repeat this loop continuously:

1. Read `RUN_STATE.json` and the reconciled task queue. Check remaining wall-clock time against the fixed deadline.
2. Select the highest-value ready task on the current critical path, accounting for dependencies, source decisions, unresolved physical gates, test gaps and recent discoveries. Prefer the original dependency/order when priorities are equal.
3. Read its exact source task, previous decisions, current implementation and tests. Identify a concrete mathematical/engineering acceptance condition before coding.
4. Implement the smallest complete native change. Do not replace implementation with a plan.
5. Add/update tests and independent verifiers. Preserve old results and failure controls.
6. Run exact checks and affected Maven tests; fix regressions rather than weakening assertions.
7. Review the result for hidden target assumptions, synthetic/native scope confusion, provenance errors, wrong parent identity, sign conventions, non-exact arithmetic and accidental changes to governing invariants.
8. Update the derivation, dependencies, queue status, test matrix, evidence, checkpoint and priority decisions.
9. Commit coherent, tested work in small auditable commits. Preserve the existing branch history. Push to the same branch when the remote and credentials are available and the work is verified; never force-push. If pushing is unavailable, retain local commits and state the exact blocker.
10. Recompute downstream priorities and continue immediately.

Do not create a fixed arbitrary cap such as 50, 170 or 200 tasks. The 16-hour clock is the cap. Within that window, implement as many complete, high-value tasks as the actual queue and dependencies permit. Also do not claim all 4,096 original obligations are complete simply because many continuation tasks were executed.

A task with an exact scoped no-go may be terminal for that specific claim. Preserve its counterexample, assumptions and route scope. Then attempt a different route if it could still yield the physical theorem. A task with missing source data remains blocked; do not relabel absence as falsification of the theory.

---

## 10. SESSION DELIVERABLES AND RELEASE DISCIPLINE

At the end of the fixed run, leave a reproducible, auditable repository state. At minimum:

- all completed code/tests/independent verifiers and task evidence committed;
- original task IDs and all continuation IDs preserved;
- a reconciled `TASK_QUEUE_RUN.json` and source-ledger crosswalk;
- updated dependency graph and current critical path;
- exact mathematical derivation and a complete list of assumptions/conditional claims;
- all c5 regression and test-gap results;
- actual focused and full Maven results with test counts, failures, errors, skips and exit codes;
- independent exact checker receipts and hashes;
- unresolved blockers and scoped no-go/falsification records;
- exact changes to priorities and reasons;
- current source/branch/commit identity and clean/dirty worktree statement;
- `HANDOFF.md` whose first instruction is the next concrete task and exact command/path to resume.

Do not spend the last hour only writing a scientific article. Update the article/draft only where the implemented mathematics is mature and the statement of scope is accurate. The primary output is an implemented, tested and reproducible derivation program and its evidence.

### Final report requirements

State separately:

1. actual run start/end UTC and elapsed duration;
2. starting and final commit hashes, branch, push status and worktree status;
3. original-obligation denominator and its actual status counters, with an explicit statement about whether a 4,096-item item-level queue was found;
4. continuation IDs executed, their precise terminal states and original-task crosswalk;
5. what new theorem(s) were proved and their exact hypotheses;
6. what was implemented in production and where it is registered;
7. S124C5 recovery: fresh Python checker results, receipt comparisons, Java test classes/methods executed, added tests, and remaining limitations;
8. Maven test runs (focused and full) as separate scopes; explicitly state if full clean `groupimp` or `testjson` executed zero/partial/no tests;
9. independent verifiers, corruption controls and untested survivors;
10. which physical Standard Model components are genuinely derived, conditional, blocked, underdetermined, falsified or not attempted;
11. P7 gate-by-gate status and whether any route was validly reprioritized;
12. new blockers, no-go results, rejected shortcuts, and the next exact task;
13. exact locations of logs, evidence, reports and prompt/checkpoint files.

**The only acceptable final scientific label is the strongest one supported by actual evidence.** If the complete Standard Model remains not derived, state `NOT_DERIVED` clearly, even if substantial structural work was completed. Never promote code completion, a finite comparison, a prescribed operation, a conditional theorem or a matched target to a physical derivation.

---

## 11. START NOW

Begin by recording the fixed 16-hour start and deadline, safeguarding the worktree, saving this prompt and reconstructing the authoritative task queue. Then proceed into implementation. The first task is the actual current `next_unused` task (expected `T15738` if the branch remains at S124c7), with immediate priority also given to the missing native event/state-to-label producer chain and the unresolved S124C5 verification detail. Reprioritize as evidence requires. Continue through the fixed deadline.

**Do the work. Do not return another plan.**
