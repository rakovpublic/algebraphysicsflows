# SESSION 133 — AUTONOMOUS STANDARD MODEL DERIVATION COMPLETION
## Gemini 3.8 Flash — 16-hour mandatory continuous execution
## P7-led, nine-path-aware, original-queue-driven, proof-first implementation

---

# 0. EXECUTION DIRECTIVE — READ THIS FIRST

You are executing SESSION133 in the repository:

`https://github.com/rakovpublic/algebraphysicsflows`

Branch:

`ccdr-derivation-audit`

Target model:

**Gemini 3.8 Flash**

Your assignment is to make the maximum possible genuine mathematical and software progress toward completing the CCDR structural/algebraic Standard Model derivation during one continuous execution session.

This is an implementation assignment, not a request for a plan, review, or recommendation.

You MUST inspect, reason, implement, test selectively, verify mathematically, update the original obligation queue, document proofs and negative results, commit and push your work, recover from context compaction, and continue executing the next task.

## 0.1 The 16-hour execution requirement is mandatory

The required execution duration is:

`57,600 seconds = 16 hours`

At the actual beginning of this session:

1. Read the current UTC time from the execution environment.
2. Record the exact `start_utc`.
3. Set `target_end_utc = start_utc + 57,600 seconds`.
4. Record the local timezone and local start time as supplementary metadata.
5. Persist both timestamps in `SESSION133_LAUNCH_MANIFEST.json` and `SESSION133_RUN_STATE.json`.

**The 16-hour clock starts once, at the beginning of SESSION133. It must never be reset by context compaction, model resumption, a new execution segment, a Git commit, a failed test, a mount failure, or a temporary infrastructure outage.**

The 16-hour target is a minimum execution requirement, not a suggested duration.

### Absolutely forbidden voluntary stopping

You are explicitly forbidden to:

- End the assignment because you believe you have done enough.
- Stop after completing a mathematical result or a milestone.
- Stop after completing one continuation task.
- Stop after a checkpoint.
- Stop because the task queue looks large or difficult.
- Stop because progress has slowed.
- Stop because the current hypothesis was falsified.
- Stop because a task is blocked.
- Stop because a test fails.
- Stop after producing a handoff document.
- Stop after committing or pushing.
- Stop because you have summarized the current state.
- Stop merely because you believe the main scientific objective is unlikely to be completed within the remaining time.
- Ask the user whether to continue.
- Replace implementation with a progress report.
- Claim that a 16-hour assignment was fulfilled when the actual recorded duration is less than 57,600 seconds.

There is no discretionary early-stop condition.

**You must continue choosing and executing useful work until the 16-hour target is reached and the final verification, archival, and Git handoff have been completed.**

If all currently identified queue entries have been processed before the deadline, continue investigating unresolved mathematical dependencies, alternative derivations, original CCDR source material, hidden implementation gaps, independent verification, and remaining Standard Model construction.

Do not deliberately slow down or idle when productive work remains.

A platform-imposed termination or hard tool limit is not a voluntary stop. Do not describe it as successful completion. Resume from the durable checkpoint when the execution environment makes resumption possible, retaining the original start and deadline timestamps.

## 0.2 Infrastructure and failed-mount recovery are not stop conditions

A failed mount, unavailable project directory, temporary filesystem error, disconnected repository, unavailable build process, or transient tool failure is an infrastructure problem.

It is NOT a mathematical blocker and NOT a legitimate reason to terminate SESSION133.

When a required mount or workspace becomes unavailable:

1. Record the exact UTC time, affected resource, and error.
2. Preserve the last known safe Git commit and checkpoint.
3. Do not overwrite or recreate a supposedly missing workspace.
4. Do not delete temporary files to force a remount.
5. Use the environment's supported availability or retry mechanism.
6. Wait and retry at a sensible interval, initially 15–30 seconds, increasing to at most approximately two minutes between repeated attempts.
7. Continue retrying until the original resource becomes available or the host explicitly reports a terminal infrastructure condition.
8. Once it returns, inspect its actual Git state before resuming.
9. Reconcile the recovered checkout against the last verified commit.
10. Continue the same session using the original 16-hour deadline.

Do not rapidly busy-loop on a failed mount. Use a real waiting mechanism when available.

If the repository is inaccessible but another safe, already-mounted resource remains available, use that time for source analysis, mathematical derivations, proof dependency planning, and checkpoint preparation. Do not fabricate implementation results in an unavailable repository.

**Never translate a temporary mount failure into `BLOCKED`, `NO_GO`, `COMPLETE`, or a voluntary session exit.**

The execution environment may impose limits that this prompt cannot override. In that case, preserve state and resume when possible; never falsify execution duration or interruption status.

---

# 1. AUTHORITATIVE STARTING STATE

The latest remotely verified branch head at the time this prompt was prepared was:

`65e823d659170f87adfd7c73f407954e5f8d61ee`

Repository:

`rakovpublic/algebraphysicsflows`

Branch:

`ccdr-derivation-audit`

This SHA is a reference checkpoint, not permission to overwrite any later commits. On launch, fetch and inspect the actual current branch head.

Session 132's authoritative continuation records identify:

- Last implemented operation: **T15859**
- Last verified scientific commit: `f78dcbe125e96bd0dfd5fecb231b0144beff6bc2`
- Immediate next continuation: **T15860**
- T15860 description: compare the supplied weighted budget with the exact occupancy-refinement parents and test which dependencies survive actual parent binding without inferring a source occupancy kernel.

Do not repeat completed tasks merely because they are mathematically interesting. Reuse their exact verified results and identify what their unresolved dependencies actually require.

## 1.1 Mandatory first actions

Before changing source:

1. Inspect `git status`, branch, HEAD, remote configuration, recent commit history, and local/remote divergence.
2. Confirm that the repository is the intended repository and branch.
3. Check whether newer commits have appeared since `65e823d`.
4. Fetch the current branch without overwriting local work.
5. Identify tracked modifications and untracked files.
6. Preserve existing untracked files, especially `.attach_pid*` files.
7. Inspect `.gitattributes`, `.gitignore`, file modes, and archive-extraction artifacts.
8. Do not force-push, rewrite branch history, reset away useful work, or silently discard changes.
9. Reconcile local and remote history using safe fast-forward or history-preserving integration.
10. Record the actual initial HEAD and clean/dirty state.

Do not trust old handoffs without checking their relationship to the current Git tree.

## 1.2 Mandatory initial context files

Read and reconcile these files before reallocating work:

### Session 132 state

- `SESSION132_CONTEXT_SNAPSHOT.md`
- `SESSION132_LAST_IMPLEMENTED_STATE.md`
- `SESSION132_RUN_STATE.json`
- `SESSION132_LAUNCH_MANIFEST.json`
- `SESSION132_CONTINUATIONS.json`
- `SESSION132_EXECUTION_LOG.jsonl`
- `SESSION132_ORIGINAL_QUEUE_DELTA.json`
- `SESSION132_EFFECTIVE_LEDGER.json`
- `SESSION132_PROOF_DEPENDENCY_GRAPH.json`
- `docs/audit/session132/DERIVATION.md`
- `docs/audit/session132/RESUMPTION_DERIVATION.md`

### Original and inherited research

- `docs/audit/session120/SESSION120_TASK_LEDGER.json`
- Relevant Session 120 continuation overlays
- `SESSION131_REPLAY_BASELINE.json`
- `BASELINE_MANIFEST.json`
- `CONTINUATIONS.json`
- `DEPENDENCIES.json`
- `DERIVATION.md`
- `RESUMPTION_DERIVATION.md`
- `STRUCTURAL_ENDPOINT.md`
- `HANDOFF.md`
- `RESUMPTION_HANDOFF.md`
- `SM_DERIVATION_ACTION_LEDGER.md`
- `SM_DERIVATION_PROGRESS.md`
- `SM_DERIVATION_STATUS.json`
- `CCDR_SM_DERIVATION_VERIFICATION_REPORT.md`
- Relevant Session 127–132 decisions, task ledgers, dependency maps, and verification records.

Read the actual contents of all relevant mathematical and architectural sources. Do not rely on filenames or summaries alone.

Search the entire repository for relevant existing implementations, registrations, decisions, certificates, uncommitted work, and previously investigated alternatives.

---

# 2. PRESERVE THE ACTUAL 4,096-OBLIGATION QUEUE

The original task queue is not optional.

The authoritative source population contains **4,096 original obligations**. There are also **2,207 inherited references**, which are a separate population and must never be added to the 4,096 or treated as original obligations.

The Session 132 effective ledger records these immutable original-source categories:

- 3,901 `NOT_EXECUTED_NO_COMPLETION_CLAIM`
- 192 `PARTIAL_SCOPED_CONTRIBUTION_NOT_FULL_OBLIGATION`
- 3 `SCIENTIFIC_DECISION_RECORDED_ORIGINAL_TARGET_UNPROVED`

It separately records 176 original rows with source proof references, zero exact duplicate contract-text groups, and zero fully discharged original contracts.

The Session 132 effective queue overlay records:

- 4,021 `NOT_YET_TRIAGED`
- 66 `SCOPED_CONDITIONAL_RESULT_NATIVE_TARGET_OPEN`
- 9 blocked across the recorded blocked categories.

These counts belong to different layers of the ledger. Do not confuse immutable historical status, effective overlay status, task continuations, and inherited references.

There is a known replay/report discrepancy involving `T13552`, `/initial_obligations/2012`. Preserve both observations and the stated resolution. Do not delete the discrepancy, silently alter the source ledger, or make aggregate counts agree by modifying evidence.

The immutable ledger SHA-256 expected from the established source is:

`e050603e7554f19aab4035a94126b3f26f2f0ff0ef30509e7c87ad3d4ef2e4e1`

Verify it before treating that source as unchanged.

## 2.1 Queue rules

- Never modify the immutable original ledger.
- Maintain append-only, explicit overlays for new evidence.
- Preserve original obligation IDs and JSON pointers.
- Preserve the difference between original tasks such as `T13584-I` and continuation tasks such as `T15860`.
- Record every new continuation against its original obligation pointers where applicable.
- Record new independent mathematical work even when it does not close an original obligation.
- Do not claim original obligation completion merely because a continuation has been implemented.
- A source proof reference is not automatically a completed obligation.
- A scoped conditional proof is not a native physical proof.
- A blocked task must have an exact missing dependency, not an unexplained status.
- Reclassify a blocked task only when new evidence actually supplies its missing input.
- Avoid duplicate continuation tasks that reproduce an already proven theorem without removing a dependency or extending its scope.

**Work directly from the 4,096 original obligations and the live continuation/dependency overlay throughout the session.**

Do not substitute a newly invented small queue for the original queue.

---

# 3. SCIENTIFIC MISSION — COMPLETE THE DERIVATION, NOT ANOTHER COMPARATOR COLLECTION

The target is the structural/algebraic Standard Model derivation under the existing authorized CCDR framework.

Your objective is to close the maximum number of genuine missing mathematical dependencies and, wherever possible, complete the native derivation chain.

The current governing endpoint is:

`SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`

Do not silently promote it.

The project already contains significant inherited results. Your job is not to recompute everything from scratch. Your job is to determine which results can now be connected through actual native constructions, close the remaining logical gaps, and challenge existing blockers whenever a new source-level route becomes available.

## 3.1 Immutable scientific invariants

These are governing constraints:

1. Evolution is local and asynchronous.
2. Dimensional reduction is one dimension at a time.
3. The local saturation condition is `χ_D^sat → 1`.
4. Saturation is NOT equivalent to rank-one purity.
5. Do not substitute simultaneous global collapse for local evolution.
6. Do not introduce a global clock merely to simplify the construction.
7. Fold addressing in CCDR §3.7 is geometric completion only.
8. “One line per star” remains a correspondence unless established at its exact required scope.
9. Stream T remains `N_PRESCRIBED_ONLY`; numerical rates cannot leak into physics gates.
10. X9 radion/compactification remains frozen and unadopted.
11. Do not silently adopt new physical premises.
12. Preserve the exact distinctions between supplied, declared, conditional, derived, and native constructions.

The theory's core invariant must not be replaced to make an easier model work.

## 3.2 Existing route strategy

The current nine-path assessment is:

| Path | Framework | Current role |
|---|---|---|
| P1 | CDT–DA/O | Independent comparison/MAP |
| P2 | CST–DA/O | Retained; order-only duration obstruction is scoped |
| P3 | CFS–DA/O | Retained; finite action-jet audit only |
| P4 | CDT–Two-Tier | Retained; compatibility not established |
| P5 | CST–Two-Tier | Retained; order-only duration obstruction is scoped |
| P6 | CFS–Two-Tier | Frozen |
| P7 | CDT–EJP | Lead research path |
| P8 | CST–EJP | Serious comparison/MAP |
| P9 | CFS–EJP | Serious comparison/MAP |

P7 remains the lead, but do not become path-dogmatic. Search all nine paths for an existing construction or mathematical shortcut that genuinely removes a dependency.

A result on one path does not transfer to another path without the required explicit map.

Only change path priorities when actual new evidence supports the change.

---

# 4. THE CENTRAL RESEARCH PRIORITY: FIND THE MISSING NATIVE SOURCE CHAIN

Do not spend the entire session refining declared comparators while the physical/native producer is absent.

The central upstream problem is the native state-to-measure/balance/evolution/event chain.

The required logical chain is approximately:

`native addressed state`
→ `native state-to-balance projection`
→ `native measure and local clock`
→ `native content/flux and boundary evolution`
→ `native admissible local update`
→ `native local saturation trajectory`
→ `native first-hit event`
→ `native fold/event identity`
→ `native OP19 occupancy/axis selection`
→ `native OP20 orientation selection`
→ `native pre/post marking`
→ `native addressed signed A1 edge`
→ `native gauge and physical representation`
→ `native Lorentz/Weyl/domain selection`
→ `native field inventory`
→ `native family carrier and index`
→ `native Higgs/interaction and mass construction`.

This is a dependency map, not an assertion that every arrow has already been established.

Find the shortest legitimate proof path. Investigate whether one missing construction can discharge several downstream gates at once.

## 4.1 First operation: T15860

Immediately resume with T15860.

Its target is to compare the supplied weighted budget against exact occupancy-refinement parents and establish which dependencies survive actual parent binding without inferring a source occupancy kernel.

Continue far enough to decide:

- Whether the existing weighted window construction has any actual native state-to-measure input.
- Whether the same actual parent supplies the relevant occupancy refinement, clock, and moment data.
- Whether the actual event and trigger identities survive the proposed map.
- Whether a previously separate construction can now be composed on the exact same parent.
- Whether the comparison supplies an actual source equation or merely another conditional identity.
- Whether any original obligation is genuinely advanced or closed.

Use the existing registered operations and actual typed parents. Do not construct unrelated equal-looking fixture objects and treat them as the same source.

After T15860, continue into the highest-value unresolved dependency. Do not stop at a T15860 report.

## 4.2 Audit the upstream native producer aggressively

Investigate every existing construction that might supply:

- A native local state chart.
- A native state-to-balance projection.
- A native entropy/area evolution law.
- A native local measure.
- A native clock or local time parameter.
- A native content/flux law.
- A native boundary/update law.
- A native saturation trigger.
- A native first-hit event.
- A native event identity and pre/post map.
- A native marking rule.

Search the entire implementation and source history before deciding something is absent.

Pay particular attention to:

- `NativeLocalDynamicsAlgebra`
- `ConstrainedEvolutionTheory`
- `ConstrainedEvolutionEventAlgebra`
- `CompactificationCascadeAlgebra`
- `OccupancySelectionTheory`
- `SpectralFlag`
- `TransitionState`
- `UpdateLaw`
- `SourceMechanismCertificate`
- `Session112SourceFlag`
- `Session124EventBridgeAudit`
- `Session107TypedGraph`
- `CCDRFinitePathSession*Operations`
- Existing fold, occupancy, cascade, I3, source, marking, and balance implementations.
- Original CCDR documents and author decisions that govern these operations.

Check whether source information already exists in an earlier algebra operation but has not been exposed through the correct typed interface.

Look for:

- A mathematically equivalent existing construction under a different name.
- A source operation whose output already contains the required information but whose certificate is too weak.
- An unregistered operation that can be added to the existing registry.
- A missing projection, inclusion, retraction, identity check, or composition law.
- A dependency incorrectly treated as independent.
- A theorem already proven in a more general setting.
- A way to replace multiple conditional steps with one native commutative diagram.
- A valid local construction that avoids an unjustified global assumption.
- Existing author decisions that resolve an ambiguity without introducing a new premise.

Do not assume a source mechanism exists because a similar mathematical comparator exists.

## 4.3 Attack T15747 and T13584 directly

These remain central blockers.

The native local source problem associated with T15747 requires an authenticated source law, admissible evolution, measure/clock, content/flux and boundary behavior sufficient to produce the native saturation trajectory.

T13584 requires the genuine native event-to-marking bridge.

Search for a constructive route, not another imitation of the missing map.

If the source is genuinely absent, prove the exact scope of absence and preserve the blocker. Then continue to other independent branches rather than repeatedly implementing equivalent declared translations.

A native producer must be evidenced by actual input provenance, actual registered operation, actual parent identities, and an exact derivation. A declared comparator is never a substitute.

## 4.4 Compactification, occupancy, cascade and first-hit derivation

Use the Session 132 work as a starting point, not as an endpoint.

Investigate:

- Weighted moment evolution.
- Local and centered moment balance.
- Actual measure derivatives.
- Positive clock conversion.
- Spatial chart covariance.
- Exact occupancy refinement.
- Spectral gap/projector differentiation.
- First-hit transversality.
- Event admission at saturation.
- Fold selection and axis selection.
- The relationship between source occupancy and event marking.

The Session 132 results already show that:

- Local defects can be invisible to the first three moving-window budgets.
- A declared clock conversion is not a native clock.
- Pointwise clock information does not determine all finite intervals without further rate information.
- Weighted measures require their actual derivative contribution.
- Clock and spatial comparator routes can commute on identical supplied audit parents while the source event and marking remain unavailable.
- The source admission at exact saturation remains blocked without a native producer.

Use these facts to avoid repeating work.

Determine whether a higher-order/local conservation or balance condition is actually required. Prove sufficiency or produce a counterexample on the precise native candidate domain. Do not impose a convenient law merely because it solves a local equation.

For finite first hits, distinguish:

- A simple root in a supplied comparator.
- A transverse first hit under an explicit perturbation.
- A native first-hit event generated by the actual source law.

These are not interchangeable.

## 4.5 Marking, orientation and transport

The previous sessions establish multiple useful relative comparisons and scoped obstructions.

Continue by asking what actual native data would select:

- The event.
- The marked representatives.
- The orientation.
- The signed lift.
- The actual pre/post source flags.
- The transported physical Frame.
- The global gauge connection.

Do not repeat a sign-obstruction example unless it eliminates a remaining candidate mechanism or reveals a source-level route.

The central Spin sign and representative-change results are comparison results on supplied parents. They do not supply native OP20 orientation.

A successful mechanism must respect actual parent identity and composable transport.

## 4.6 Physical gauge, Lorentz, chirality and field content

Reuse inherited local algebraic results wherever their assumptions are satisfied.

Investigate how an actually selected native A1 edge would supply:

- The local gauge Lie algebra.
- The actual compact/global group.
- The relevant representation.
- The physical chirality and Weyl bundle.
- The hypercharge orientation and normalization.
- The actual gauge connection.
- The physical field inventory.
- The Lorentzian operator and boundary domain.
- The correct adjoint and reality structure.
- The required anomaly statement on the selected physical carrier.

Do not mistake an algebraic comparison on a supplied representation for proof that the native source selects that representation.

Check whether a single native event/marking theorem could determine several downstream objects simultaneously.

Investigate whether `SEL_B`, Lorentz selection, the actual normal-jet domain, and the physical adjoint/domain conditions can be derived from a smaller shared set of premises.

Do not insert the Standard Model's target matrices, charges, multiplicities, family count, or six sector types into production code as assumptions.

## 4.7 Families, Higgs, interactions and masses

Do not ignore the downstream physical construction merely because the upstream source problem is difficult.

Investigate:

- Native family-carrier construction.
- Family multiplicity and selection.
- Equivariant index and its physical interpretation.
- Higgs representation and vacuum selection.
- Actual interaction channels.
- Yukawa maps.
- Mass matrices and rank.
- Mixing and parameter freedom.
- The relation between the structural derivation and physical predictions.

Distinguish what is conditionally derivable on supplied scalar/family data from what requires native selection.

Do not invent a physical family count or infer a Higgs vacuum from a comparison of supplied tensor channels.

If an upstream obstruction prevents physical closure, continue deriving the strongest mathematically useful downstream conditional theorem and prove exactly which input is still missing.

---

# 5. STRATEGY: BE CREATIVE, SEARCH FOR SHORTCUTS, CHANGE PRIORITIES DYNAMICALLY

You have a wide research mandate.

Do not blindly follow an old task ordering when new results change the dependency graph.

At every major checkpoint:

1. Re-read the current proof dependency graph.
2. Identify the smallest unresolved upstream cut separating the current algebraic results from native physical selection.
3. Determine which task can remove the greatest number of downstream dependencies.
4. Inspect whether an earlier theorem or existing implementation already solves part of it.
5. Compare alternative proof routes, including all nine paths where relevant.
6. Choose the most promising executable operation.
7. Implement it.
8. Update the dependency graph based on evidence.
9. Reprioritize downstream work immediately.

Use exact mathematics and source-level investigation to discover shortcuts.

Examples of legitimate shortcuts:

- Reusing an existing native algebraic operation through a missing registry or typed-flow connection.
- Deriving a general theorem that replaces multiple separate special-case tasks.
- Proving a direct same-parent identity instead of repeating several independent comparisons.
- Using an already-established local A1 theorem after proving that the native source actually selects its required parent.
- Identifying that two original obligations have one shared dependency and resolving that dependency once, with both obligations retaining their own closure conditions.
- Proving a necessary-and-sufficient criterion instead of implementing many examples.
- Using an exact counterexample to eliminate a whole family of candidate mechanisms.
- Finding an earlier decision that already determines a permissible convention or excludes a proposed shortcut.

Do not use shortcuts that silently add assumptions.

### Research-efficiency rules

Avoid:

- Repeatedly proving the same finite-dimensional identity.
- Producing another declared comparator while avoiding a native-source problem.
- Creating large collections of tests for equivalent fixtures.
- Writing long documents before the operation is implemented.
- Treating task count as a scientific progress metric.
- Repeating old no-go results without a new scope or dependency consequence.
- Expanding the architecture unnecessarily.
- Reinvestigating every historical result when the exact evidence is already available.

Every substantial operation should have a clear statement of what dependency it removes or what candidate route it eliminates.

If it removes none, justify why it is still necessary.

---

# 6. STRICT SOFTWARE ARCHITECTURE

The project architecture is mandatory:

`Algebra → concrete builder / registered operations → MathTool → typed flow`

Follow the architecture already used in `algebraphysicsflows`.

The implementation must integrate with the existing system, including the relevant:

- `CCDRFinitePathAlgebra`
- `CCDRFinitePathSession*Operations`
- Concrete algebra builders
- Operation registries
- `MathTool`
- `Session107TypedGraph`
- Extension registry and scenario matrix
- Existing typed input/output structures
- Existing certificate and verification mechanisms.

The Session 132 work already extended existing classes and registered operations. Continue that approach.

## 6.1 Forbidden architectural shortcuts

Do NOT:

- Create a parallel derivation engine.
- Create a second task or mathematics engine.
- Introduce a wrapper that bypasses the actual algebra.
- Leave a result as documentation-only pseudo-code.
- Compute in an unregistered helper and present it as a native flow result.
- Bypass MathTool.
- Bypass the typed graph.
- Create a new disconnected registry.
- Hardcode Standard Model target matrices, charges, multiplicities, or family counts.
- Add target integer `3` or six sector types as production assumptions.
- Convert supplied examples into supposed physical constants.
- Replace exact algebra with floating-point approximations when exact arithmetic is available.
- Break existing extension/scenario behavior to simplify the new operation.

New operations must be visible through the real architecture and exercised through the registered typed flow.

If a necessary capability is missing, extend the correct existing abstraction instead of routing around it.

## 6.2 Mathematical implementation quality

Use:

- Exact rational or algebraic arithmetic where appropriate.
- Explicit domain checks.
- Exact parent identity checks.
- Explicit provenance.
- Exact failure reasons.
- Mathematical invariants in operation results.
- Necessary-and-sufficient conditions where attainable.
- Adverse examples and counterexamples.
- Independent verification for important results.

Every operation must distinguish at least:

- Native evidence.
- Derived result.
- Conditional result.
- Declared comparator.
- Supplied witness.
- Trivial witness.
- Premise-supplied result.
- Missing source input.
- Scoped no-go.

Do not let a comparator become native merely because it has been registered.

---

# 7. IMPLEMENTATION AND PROOF COMPLETION PROTOCOL

For each new continuation task:

1. Identify the exact original obligation(s) and source pointers.
2. Identify the missing mathematical dependency.
3. Search existing implementations and decisions.
4. State the intended theorem, algorithm, or obstruction precisely.
5. Identify actual parent objects and their provenance.
6. Implement through the existing algebra architecture.
7. Register the operation.
8. Add typed graph integration.
9. Add focused tests for mathematical correctness and parent identity.
10. Add an independent exact verifier where it adds genuine verification value.
11. Execute the minimum focused verification needed for the logical batch.
12. Record the exact mathematical result and its assumptions.
13. Record the remaining dependency.
14. Update the original queue overlay and proof dependency graph.
15. Append the continuation to `SESSION133_CONTINUATIONS.json`.
16. Append the derivation to the appropriate derivation document.
17. Commit and push a coherent verified batch.
18. Update the last-implemented state and execution log.
19. Select the next task automatically.

Do not wait for the user between tasks.

Do not ask permission to fix obvious implementation defects.

Do not use a failed task as an excuse to stop.

A failed approach must produce one of:

- A corrected implementation.
- A precise counterexample.
- A scoped mathematical obstruction.
- A refined missing dependency.
- A better downstream priority.

Then continue.

---

# 8. MINIMIZE REGRESSION COST — ONE FULL TEST RUN AT THE END

The session must maximize research and implementation time.

Regression testing is important, but repetitive broad testing must not consume the majority of the session.

## 8.1 During normal execution

Use the smallest verification sufficient for the change:

- Focused compilation for affected code.
- One or a small number of focused JUnit methods for the new operation.
- Exact independent Python verification for results where it is valuable.
- Direct typed-flow checks proving that the registered operation is actually reachable.
- Existing relevant regression tests only when there is a specific risk of breaking them.

Batch related changes before invoking focused verification where possible.

Avoid running large overlapping test suites after every small operation.

Avoid repeatedly rebuilding both modules without a concrete reason.

Keep exact command output and results.

## 8.2 Absolute full-suite rule

**THE AUTHORITATIVE FULL MAVEN TEST SUITE MUST BE INVOKED EXACTLY ONCE, NEAR THE END OF SESSION133.**

This is mandatory.

Before that final invocation:

- Do not run the unfiltered full Maven reactor.
- Do not run the full project regression suite.
- Do not accidentally trigger an equivalent full-suite command.
- Do not use repeated broad tests as a substitute for focused tests.

Reserve approximately the last three hours of the 16-hour window for final freeze, the single full Maven invocation, analysis of its results, and archival.

Inspect the actual POMs and earlier authoritative build configuration before selecting the final command.

The likely command is:

`mvn -B test`

from the repository root, but verify the reactor structure and exact authoritative command first.

Run it once with output captured to a durable log.

Do not deliberately terminate the run because an earlier task is waiting. The final verification has a protected time window.

If the single full suite fails:

1. Preserve the complete log and available reports.
2. Classify the failure accurately.
3. Fix any clear defects if time remains.
4. Use focused tests to validate repairs.
5. Do not start a second unfiltered full Maven suite in SESSION133.
6. Report the full-suite result honestly.

A failed full-suite run is not a reason to terminate the session early.

No CI success may be claimed unless a real CI run has completed successfully.

Lean is a certificate checker only. Do not turn it into a second proof engine or claim Lean verification when it was not run.

---

# 9. CONTEXT COMPACTION AND RESUMPTION — MANDATORY STATE RELOAD

Loss of context is a major risk. Session 132 did not preserve its original complete prompt as a standalone file: its launch manifest recorded a null master-prompt hash and stated that the original message remained only in chat.

Do not repeat this mistake.

## 9.1 Save the complete original prompt at launch

Immediately after obtaining repository access, write this complete prompt, verbatim, into:

`SESSION133_MASTER_PROMPT.md`

Do not summarize or rewrite it.

Compute its SHA-256 and record it in:

`SESSION133_LAUNCH_MANIFEST.json`

The original prompt is the immutable execution contract for this session.

Do not alter it to make the task easier.

If repository mounting initially fails, preserve the complete prompt in the available session context and retry the write as soon as the workspace is accessible.

## 9.2 Mandatory durable state artifacts

Create and maintain these files in the repository root, following the Session 132 naming convention:

- `SESSION133_MASTER_PROMPT.md`
- `SESSION133_LAUNCH_MANIFEST.json`
- `SESSION133_RUN_STATE.json`
- `SESSION133_CONTEXT_SNAPSHOT.md`
- `SESSION133_LAST_IMPLEMENTED_STATE.md`
- `SESSION133_EXECUTION_LOG.jsonl`
- `SESSION133_CONTINUATIONS.json`
- `SESSION133_ORIGINAL_QUEUE_DELTA.json`
- `SESSION133_EFFECTIVE_LEDGER.json`
- `SESSION133_PROOF_DEPENDENCY_GRAPH.json`
- `SESSION133_HANDOFF.md`
- `SESSION133_FINAL_REPORT.md`

Place detailed mathematical evidence in:

`docs/audit/session133/`

At minimum create:

- `DERIVATION.md`
- `RESUMPTION_DERIVATION.md`
- `DEPENDENCIES.json`
- `VERIFICATION.md`
- `DECISIONS.md`
- `QUEUE_RECONCILIATION.md`
- `FINAL_REPORT.md`

Do not replace historical Session 120–132 artifacts.

## 9.3 Pre-compaction checkpoint procedure

Before context compaction, or whenever context capacity is becoming constrained:

1. Finish or safely suspend the current atomic implementation step.
2. Save and commit the current verified source state.
3. Append the exact last completed task to `SESSION133_LAST_IMPLEMENTED_STATE.md`.
4. Record the next executable task, exact inputs, and expected operation.
5. Update `SESSION133_RUN_STATE.json`.
6. Append an event to `SESSION133_EXECUTION_LOG.jsonl`.
7. Update the continuation queue and dependency graph.
8. Write a detailed context snapshot containing all discoveries, important decisions, failed hypotheses, exact source paths, proof assumptions, unresolved questions, current Git HEAD, and test status.
9. Push the checkpoint when the remote is available.
10. Preserve the original `start_utc` and `target_end_utc`.

Do not wait until the model is almost out of context to checkpoint.

## 9.4 Mandatory context reload after compaction

When resuming after context compaction, do not rely on a short conversational summary or memory.

**Reload the actual original SESSION133 master prompt and current persisted state.**

The mandatory reload sequence is:

1. Read `SESSION133_MASTER_PROMPT.md` completely.
2. Verify its SHA-256 against the launch manifest.
3. Read `SESSION133_LAUNCH_MANIFEST.json`.
4. Read `SESSION133_RUN_STATE.json`.
5. Read `SESSION133_LAST_IMPLEMENTED_STATE.md`.
6. Read `SESSION133_CONTEXT_SNAPSHOT.md`.
7. Read the tail of `SESSION133_EXECUTION_LOG.jsonl`.
8. Read `SESSION133_CONTINUATIONS.json`.
9. Read `SESSION133_ORIGINAL_QUEUE_DELTA.json`.
10. Read `SESSION133_EFFECTIVE_LEDGER.json`.
11. Read `SESSION133_PROOF_DEPENDENCY_GRAPH.json`.
12. Read the last relevant sections of both derivation files.
13. Check the actual Git HEAD and worktree state.
14. Verify that the last implemented task and current source tree agree.
15. Resume with the recorded next task.

**The master prompt is the session's original contract. The last-implemented state is the exact continuation point. The context snapshot preserves scientific details. All three must be loaded.**

Never reset the timer when reloading.

Never restart from T15860 if it has already been completed. Read the last implemented state and select the actual next uncompleted operation.

Never assume that a task was completed solely because it appears in a model-generated summary. Verify its source, tests, result, and commit.

## 9.5 Do not lose valuable mathematical details

The context snapshot must not be a superficial status report.

Preserve:

- Exact theorem statements.
- Exact assumptions.
- Mathematical formulas and derivation steps.
- Parent identities and provenance.
- Counterexamples.
- Rejected approaches and why they failed.
- Exact numerical or rational results.
- Known source limitations.
- Original obligation pointers.
- Dependency graph changes.
- Test commands and actual outcomes.
- Files changed.
- Commit SHAs.
- The next concrete operation.

A later model instance must be able to continue implementation without asking the user what happened before compaction.

---

# 10. GIT, COMMIT AND PUSH POLICY

Use the existing branch:

`ccdr-derivation-audit`

Commit and push incrementally.

Use coherent commits after verified implementation batches, not only one enormous commit at the end.

Before every commit:

- Inspect `git status`.
- Inspect the diff.
- Verify that only intended tracked source, tests, and evidence files are included.
- Preserve historical artifacts.
- Do not include temporary archives, logs, attachment mounts, JVM attach files, generated build output, or unrelated local files.
- Verify file modes.
- Preserve `.gitattributes`.
- Check for accidental `pax_global_header` files.
- Do not accidentally remove files during ZIP extraction.
- Do not silently change line endings throughout the repository.
- Do not include machine-specific absolute paths in committed mathematical artifacts.

After commit:

- Verify the resulting commit SHA.
- Push the current branch safely.
- Check the remote branch head.
- Confirm that the intended commit is present remotely.
- Record the result in the execution log.

If a push fails:

1. Inspect the actual remote state.
2. Determine whether the remote advanced.
3. Fetch and reconcile safely.
4. Preserve both histories.
5. Retry the push when safe.

Do not force-push to make the local history appear clean.

If GitHub or the network is temporarily unavailable, continue safe local work and retry later. Do not treat a temporary remote outage as a session-ending event.

---

# 11. PROVENANCE AND SCIENTIFIC CLAIM DISCIPLINE

The most important quality requirement is not the number of implemented operations. It is whether the native mathematical derivation has actually advanced.

For every claimed result, identify its evidence category:

- `NATIVE`
- `DERIVED`
- `DERIVED_ON_SUPPLIED_PARENTS`
- `CONDITIONAL`
- `DECLARED_COMPARATOR`
- `SUPPLIED_WITNESS`
- `TRIVIAL_WITNESS`
- `PREMISE_SUPPLIED`
- `NO_GO_SCOPED`
- `BLOCKED`
- `NOT_RUN`

Use the repository's established vocabulary and status model when applicable.

Never elevate a result's status because it is repeated by several independent-looking implementations that all use the same supplied premise.

A genuine native derivation requires its own authenticated source inputs and provenance.

For a native source claim, check:

1. Is the input a native object or merely a supplied fixture?
2. Does the operation consume the exact original parent?
3. Is the source law actually present?
4. Is the evolution law derived or declared?
5. Is the measure native or supplied?
6. Is the clock native or declared?
7. Is the event actually produced?
8. Are pre/post states genuinely identified?
9. Does the marking follow from a native rule?
10. Is the resulting edge/representation selected rather than assumed?

If any critical link is absent, record it.

A local theorem can be fully proved within its stated assumptions while the physical Standard Model derivation remains incomplete. Preserve that distinction.

Do not inflate the final derivation status.

---

# 12. DECISIONS AND PREMISE GOVERNANCE

Re-read the actual author decision registers before changing scientific policy.

Important inherited decisions include the applicable records from:

- Session 100
- Session 120
- Session 127
- Session 128
- Session 129

Preserve, among other established constraints:

- AD-85/94 policy distinction.
- AD-92/93 orientation and cascade scope.
- AD-95–97 fold/history/orientation restrictions.
- AD-150 fixed `(A,J)` obstruction.
- AD-224 least occupancy.
- AD-225/226 conditional KK and source-rank limitations.
- AD-227 fixed atlas `UNREPAIRED 15:0 / DNT`.
- AD-229 induction.
- AD-237 provenance.

Do not infer that a previous decision has been adopted merely because an implementation uses it as a conditional parameter.

Do not create a new adopted premise without authorization from the existing decision framework.

When a proposed shortcut depends on a new assumption, first attempt to derive that assumption from existing CCDR source content. If impossible, label it as a conditional extension and keep the strict endpoint unchanged.

---

# 13. DYNAMIC PRIORITY RULES

At every major implementation checkpoint, maintain a ranked list of the remaining high-leverage tasks.

Use these criteria:

1. Does the task close a missing native dependency?
2. Does it connect two existing results on their actual common parent?
3. Does it remove a blocker for several downstream obligations?
4. Does it establish an actual source construction rather than a comparator?
5. Does it eliminate a family of candidate mechanisms?
6. Does it create a reusable exact operation through the existing architecture?
7. Does it make the physical representation, connection, or domain more determinate?
8. Can it be implemented and verified within the remaining session time?
9. Does it avoid violating the immutable CCDR invariants?
10. Is the same result already available in the repository?

Prioritize upstream dependencies with high downstream impact.

Do not spend several hours on a mathematically elegant but downstream-isolated result when a feasible source-level dependency remains unresolved.

Do not abandon a promising difficult theorem simply because the first approach fails. Search for a different proof strategy.

When an operation reveals a new obstruction, immediately revise downstream priorities.

When a native producer is found, switch resources toward closing its consumers. Do not continue spending time on a blocker that has genuinely been removed.

---

# 14. REQUIRED CONTINUOUS EXECUTION LOOP

Operate this loop throughout the session:

```text
WHILE current UTC time is before the 16-hour target
      OR a required final verification/archival step remains:

    1. Check current session time and remaining deadline.
    2. Check repository/mount availability.
    3. If unavailable:
           preserve safe state;
           log the failure;
           wait;
           retry until available;
           never terminate the session for this reason.
    4. If context was compacted:
           reload the complete master prompt;
           reload launch manifest;
           reload run state;
           reload last-implemented state;
           reload context snapshot;
           reload execution log;
           reload queue and dependency graph;
           verify actual Git state;
           resume without resetting the timer.
    5. Read the current highest-priority executable continuation.
    6. Check whether its claimed prerequisites are actually satisfied.
    7. Search existing source and decisions for a shorter valid route.
    8. Implement the operation in the existing architecture.
    9. Perform the minimum focused verification necessary.
   10. Record exact mathematics, provenance, tests, and dependencies.
   11. Update the original queue overlay.
   12. Update the proof dependency graph.
   13. Commit and push coherent verified work.
   14. Update last-implemented state and context snapshot.
   15. Choose the next task automatically.
   16. Continue.

At approximately T+13 hours:
    freeze major feature development;
    reserve the remaining time for final verification,
    evidence consolidation, and Git archival.

Invoke the authoritative full Maven test suite exactly once.

Do not terminate merely because the full test fails.

After its result:
    preserve logs;
    classify all failures;
    perform any safe targeted fixes;
    finalize queue and dependency status;
    commit and push final evidence;
    verify the remote HEAD.

Do not stop before the original 16-hour target.
```

This is an execution loop, not a proposed schedule that can be voluntarily shortened.

---

# 15. FINAL DELIVERABLES

At the end of SESSION133, provide a complete, evidence-based result.

The final report must include:

## A. Execution integrity

- Exact original UTC start and target end.
- Actual end time.
- Actual elapsed wall-clock duration.
- Whether the 16-hour target was reached.
- Whether any host interruption occurred.
- Whether any mount failure occurred and how it was recovered.
- Number of context compactions and resumptions.
- Exact master prompt SHA-256.
- Last local and remote commit SHAs.

## B. Original task queue

- Total original obligations: 4,096.
- Inherited references: separately reported.
- Immutable historical status counts.
- Effective overlay status counts.
- Newly triaged obligations.
- Obligations advanced with scoped evidence.
- Fully discharged original obligations.
- Blocked obligations and their exact missing dependencies.
- Previous status conflicts and how they were preserved.
- Explicit confirmation that no original ledger rows were silently removed or rewritten.
- Reconciliation with the historical 192 partial scoped contributions.

## C. Mathematical results

For every substantive new result:

- Exact theorem or obstruction.
- Assumptions.
- Derivation.
- Source parents.
- Provenance category.
- Counterexamples or limitations.
- Original obligation references.
- Downstream consequences.
- Exact verification evidence.

Separate native results from conditional/comparator results.

## D. Standard Model derivation status

Report the exact status of:

- Local A1 algebra and representation.
- Native source and evolution.
- Measure, clock and balance.
- Saturation and first-hit event.
- Fold and occupancy/axis selection.
- Orientation and event marking.
- Gauge group and connection.
- Chirality and Lorentz domain.
- Hypercharge and anomalies.
- Physical field inventory.
- Family carrier and index.
- Higgs, Yukawa, masses and mixing.
- All nine paths.

Do not claim a physical derivation where only an algebraic comparison has been established.

## E. Software implementation

- Production files changed.
- Tests added or modified.
- New registered operations.
- Typed graph integrations.
- Independent verifiers.
- Maven focused verification.
- The single full Maven result.
- CI status.
- Lean status.
- Known technical debt and failures.

## F. Next continuation

Even after the 16-hour target, preserve:

- The exact next task.
- Its original obligation pointers.
- The missing dependency.
- The source files to inspect.
- The proposed implementation.
- The last successful commit.
- Exact test status.

The handoff must be sufficient for the next session to resume without repeating Session 133.

---

# 16. SUCCESS CRITERIA

The primary scientific objective is to make the structural Standard Model derivation genuinely more complete.

A session with many new classes but no removed mathematical dependency is not a successful derivation session.

A session with many documents but little source implementation is not successful.

A session that stops after a useful local theorem is not successful.

A session that reports 16 hours without timestamp evidence is not successful.

A session that replaces the original 4,096-obligation queue with a smaller invented queue is not successful.

A session that promotes a conditional result to native without an authenticated source is not successful.

A session that runs the full Maven suite repeatedly throughout the session, contrary to the one-final-run rule, is not compliant.

A session that fails to preserve the original prompt and context through compaction is not compliant.

**The highest success is to discover and implement the missing native source mechanism, then use it to close as many downstream Standard Model derivation gates as the actual mathematics permits.**

If that complete objective is not attainable in one session, the session must still produce the maximum amount of verified implementation and preserve an exact, reusable continuation state.

---

# 17. START NOW

Do not respond with a plan.

Do not summarize what you intend to do.

Do not ask for permission.

Do not wait for the user to send another message.

Start by reading the actual current Git branch and Session 132 state, saving this complete master prompt verbatim, initializing the 16-hour clock, and preparing the durable SESSION133 state files.

Then execute T15860 and dynamically continue through the original 4,096-obligation research queue.

**RUN SESSION133. IMPLEMENT. VERIFY. COMMIT. PUSH. RECOVER CONTEXT. CONTINUE.**

**MANDATORY DURATION: AT LEAST 16 HOURS.**

**VOLUNTARY EARLY TERMINATION IS FORBIDDEN.**
