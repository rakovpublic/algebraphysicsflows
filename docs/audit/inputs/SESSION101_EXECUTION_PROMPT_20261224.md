# SOL 6.1 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 101 — 170-TASK DECISIVE NATIVE-DYNAMICS / RESET-RANK / P7 DERIVATION

**UPDATED MASTER PROMPT — S100 audit corrections, source/dynamics separation, exact reset-rank mathematics, queue semantics, frame-free spectral analysis, P7 obstruction and fermionic safeguards applied.**

**Native Local Update Law and `TransitionState`; Frame-Free Spectral Selection and `SpectralFlag`; Full-State Reset Differential and Spatial Fibre Rank; Local Event Queue / `CascadeState` Semantics; Constraint Transfer; Orientation Local System and P7 Transport; Exact P7 Invariant-Plane Obstruction and A3; Frame-Free Family Carrier; Fermionic / Lorentz / Chirality Derivation.**

---

## SESSION CONTROL

| Item | Value |
|---|---|
| Session | 101 |
| Allocation | T8231–T8400, exactly 170 tasks |
| Date | 24 December 2026 |
| Repository / branch | `https://github.com/rakovpublic/algebraphysicsflows` / `ccdr-derivation-audit` |
| Task pointer | T8231 |
| Mode | Structural / algebraic; implementation-first; proof- and terminal-status-driven; strict provenance; numerology firewall |
| Governing policy | STRICT (AD-94); SPLIT_ALL separately; AD-85 remains pending unless author ledger says otherwise |
| Main focus | Source-native local update law; `TransitionState`; source-frame versus frame-free occupancy; `SpectralFlag`; differentiable or stratified full reset; `q_event^native`; event queue and content transfer; `CascadeState`; constraint transport; P7 invariant-plane varieties, exact transport and orientation; A3; frame-free family carrier; actual fermionic/Lorentz/chirality derivations |
| Hard core | Local, asynchronous, one-spatial-direction-per-elementary-source-event; `q_source=1` is a source-quoted hard-core assertion, not a theorem derived from itself. Local saturation `χ_D→1`. No global simultaneous collapse is substituted. |
| Carry-forward | S100 AD-219–223 defaults and all earlier adopted author decisions remain binding; AD-224/225/228 statuses must be recovered from the authoritative decision ledger; AD-226/227/229 fail closed as specified in §2; no new premise is adopted by this prompt |
| Rules | Rules 1–196 carried; Rules 197–208 added. Locks C1–C60 carried; C61–C72 added. |
| Next pointer | T8401 |

## SOL 6.1 immediate execution directive

Inspect the current repository/worktree first. Identify the finished source-binding implementation. If the concise S101-PREREG commit is not already present, make that required prerequisite commit first; then commit the completed source-binding implementation without running further tests. If preregistration is already committed, commit the source-binding implementation immediately. Record `COMMITTED_UNVERIFIED / TESTS_DEFERRED_TO_FINAL_GATE`. Then continue through the next dependency-satisfied implementation batch. This directive is not permission to claim test success or to commit incomplete files.

## SST-101 objective

Determine whether the existing CCDR source material and the native algebraic flow actually supply a **local state-update law**, a mathematically defined transition, a complete reset map and an independently computable spatial reset-fibre rank. Do not confuse a source prescription for one-dimensional reduction with a derived nonlinear evolution law, a metric projection with a full-state reset, or a sequential event queue with a simultaneous multi-dimensional collapse.

In parallel, independently resolve the P7 structural chain: exact matrix-algebra decomposition, invariant-plane varieties, candidate transporter tests, orientation cocycle, path-groupoid consistency, Q extension/descent, A3 selector requirements, frame-free family-carrier existence, and actual fermionic/Lorentz/chirality construction. P7 results must not depend on compactification results unless a typed native bridge is proved.

The main questions are:

1. **Does a local update law exist in the source?** Find and hash an actual law `U_λ` or equivalent source-defined map. If absent, build only typed absence/conditional results; do not infer a generator from the monotone ordering `dτ>0`, an event queue, a cascade recurrence, or a desired endpoint.
3. **Can selection be made frame-free?** Establish the exact relation between the source-adapted frame rule, the self-adjoint occupancy operator and a canonical spectral flag `E_{≤k}(M)`. The proposed implication from `U-RESTRICT + S-EIG-1` is conditional under AD-93; never promote a reading into an adopted source axiom.
4. **What is the true event rank?** Find or rule out a source-native full-state reset `R_k`. When smooth, compute the spatial kernel of `D R_k` restricted to spatial tangent directions. Separately report full Jacobian nullity, metric-projection rank, nonlinear fibre dimension and comparator rank. When nonsmooth, use stratified/fibre analysis or return `DIFFERENTIAL_NOT_DEFINED`; do not force a Jacobian.
5. **What makes events occur in sequence?** Define the local event-queue boundary policy, tie handling, same-region ordering, content-transfer rule and post-fold state. Only then can `CascadeState` or a burst history be called native. A queue is not a dynamical law.
6. **Can P7 be decided without assigning a plane?** Export exact matrix data from existing Kato/Wedderburn/Holonomy infrastructure, compute Plücker varieties and exact invariant ranks, test all transporter candidates independently, and prove Q/descent/A3 or state a scoped obstruction.
7. **Is there a frame-free family carrier and a real fermionic theory?** Do not infer a family count from extension dimensions, a local history carrier, a circle orientation, a gauge table, or a bosonic dimension match. Require actual descent, spin/Lorentz action, chirality, Dirac/real structure and applicable anomaly certificates.

The compactification chain is tested arrow by arrow:

`source state space → source-native UpdateLaw U_λ (or SOURCE_INPUT_MISSING) → TransitionState → local constrained evolution → scalar trigger χ_D → trigger surface → occupancy tensor → source-frame selector / conditional SpectralFlag → metric projection → full reset R_k (or ABSENT) → D R_k / stratified fibre → q_event^native → post-reset state → constraint transport → content transfer f_i → local event queue → CascadeState / CascadeHistory → capacity and retrigger`.

The independent P7 chain is:

`P7 local algebra → exact matrix/*-algebra data → invariant-plane varieties → orientation local system → candidate equivariant transport → complete path-groupoid relations → Q extension / fibre products → global descent or obstruction → A3 existence/equivariance/uniqueness/compatibility → frame-free carrier → fermionic state carrier → Spin(1,3) compatibility → actual chirality → J/γ/D and anomalies`.

Every arrow has a typed input/output, exact hypotheses, provenance class, producer operation/run IDs, input/result hashes, a falsifier and a terminal verdict. No arrow is closed by a nearby theorem, a fixture, a numerical match, or a status inherited from another arrow.

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Source order and epistemic hierarchy

Use this order and record any conflict:

1. Current live repository and actual current branch state.
2. Verified `session100.bundle`, its full object database, refs and final release state; never assume the public API exposes every ref.
3. Actual S100 release manifest and S100 FINAL commit/tree resolved from the bundle. The short ID `de3578e283bfa43198e268b7a18bf1a9b24bbfb2` was not resolvable through the public GitHub API during S100 audit; the bundle is required to settle it.
4. S100 audit input, S100 report, S100 handoff, S100 correction register and the exact S100 prompt. `docs/audit/inputs/Session100_audit.md` was absent from the inspected public tree; search verified bundle/workspace before classifying it missing. Do not fabricate an original audit note.
5. Earlier source audit and author decision ledgers, including the S89/S90/S100 records. A prompt or generated summary is not an authority for a missing source file.
6. `CCDR_v7_10_EN.docx`, especially §§1.1, 1.3, 3.6, 3.7.1–3.7.3; exact surrounding text and source bytes must be re-read.
7. `Synthesis_v3_9_EN.docx`, especially §9.3 and every passage used for monotone ordering, frame transport, orientation, history or family carrier.
8. This prompt.

For every quoted premise, capture exact bytes, SHA-256, extraction method, page/paragraph/line locator, exact quote and quote hash. A quote proves that the source says something; it does not automatically prove its mathematical adequacy or provide an omitted evolution, transfer or transport map.

New S101 quote IDs use `Q101-*`. Re-verify earlier Q99/Q100 references from authoritative source bytes instead of copying their hashes. If source extraction is not reproducible, label `SOURCE_QUOTE_UNVERIFIED`.

## 0.2 Fixed hard core and distinct rank notions

The source hard core remains:

\[
q_{\rm source}=1
\]

for each elementary native `k→k−1` event. Provenance is `HARD_CORE[SOURCE_QUOTED]`; the prompt must not make this statement circularly “derived”. The project investigates whether a complete state map is consistent with it and whether any other rank is observable.

Keep the following quantities separate in every report and typed result:

| Quantity | Meaning | Permitted status |
|---|---|---|
| `q_source` | Number of spatial directions prescribed by source for one elementary event | `1 / HARD_CORE[SOURCE_QUOTED]`; not derived |
| `q_sel` | Multiplicity of the least eigenvalue of the spatial occupancy endomorphism | Exact spectral invariant if the tensor and spatial metric exist |
| `q_frame` | Number of admissible axes in the actual source-adapted frame attaining the minimum diagonal occupancy | Requires the actual source frame; distinct from `q_sel` |
| `q_flag(k)` | Rank of a canonical spectral subspace below a certified spectral gap | Canonical only when the cut does not split a degenerate eigenspace |
| `q_sat` | Multiplicity of source-defined directional saturation variables `χ_a` | Absent unless source-defined; never infer from occupancy |
| `q_metric` | Kernel/fibre rank of the quoted metric projection completion | Metric-component result only |
| `q_event^native` | Dimension of the spatial fibre kernel of a derived full-state reset, at a regular point | Not computable without `R_k`; for smooth maps use `ker(DR_k|_{T_xS})` |
| `q_fullJac` | Nullity of the full Jacobian `DR_k` on the entire state tangent space | Separate from spatial event rank |
| `q_fibre` | Local dimension of the nonlinear fibre `R_k^{-1}(R_k(x))` | Requires regularity/constant-rank or stratified certificate |
| `q_event^cmp` | Comparator reset spatial fibre rank | Comparator/by-construction only |
| `q_burst` | Count of sequential elementary events in one same-region queue word | Event count, not one simultaneous rank-q event |
| `N_events` | Completed elementary events in a specified local history | Requires valid event semantics and history |
| `q_eff` | Sum of certified spatial reset ranks over the history | Native only if every full reset/rank is native; otherwise report prescribed/metric/comparator sums separately |

A metric projection has no authority to determine matter, Weyl, gauge, fermion or constraint components of a full state. A full Jacobian kernel need not be a spatial kernel. A nonsmooth reset may have no Jacobian at the fold stratum; this is not proof that its fibre dimension is zero or one.

## 0.3 Source-frame and frame-free selection

The source's adapted-frame rule selects an axis by minimizing `U_a` over the axes it declares admissible. The spectral minimum of the self-adjoint spatial endomorphism

\[
M=U^\sharp=g^{-1}U
\]

minimizes the Rayleigh quotient over all unit spatial directions. These are identical only with a proved admissible-direction/frame hypothesis. A source frame that is not an eigenframe can still contain a minimum-eigenvector axis; in that case its minimum Rayleigh value equals `λ_min`. Do not incorrectly report a strict inequality merely because the frame is not globally an eigenframe. The correct statement is:

\[
\min_a U(e_a,e_a)\geq\lambda_{\min},
\]

with equality iff at least one admissible frame axis lies in `E_min`.

`sourceFrame` must distinguish at least `SOURCE_FRAME_DATA_ABSENT`, `OCCUPANCY_TENSOR_ABSENT`, `FRAME_AND_TENSOR_ABSENT`, and valid frame/tensor cases. Missing frame and missing tensor are not one condition.

A frame-free spectral flag is not automatically a unique rank-k subspace. If a spectral gap separates the first k eigenvalues from the rest, the corresponding spectral projector is canonical. If the cut passes through a repeated eigenvalue, only the entire tied eigenspace is canonical; a proper subspace inside it requires extra data and must be `MODULI` / `UNDERDETERMINED`, not arbitrarily selected.

## 0.4 S100 baseline facts to reproduce, not overstate

The following were observed in the S100 audit and are inputs to revalidation, not permission to skip it:

- Public branch `ccdr-derivation-audit` was at `5dcda20d3b899847d6fbc443cb89f34fb8e7eefc`; parent `fa02f96dbed8b8ba5b47cec48f028b3b77ca87b8`; root tree `c868b48eae43ecaadf74b49b3103eaa5bfe9d346`; `groupimp` subtree `e21fc48b835d257fa826977eae2c585e74caf667`. Re-fetch and refresh all values.
- Public root had 17,944 entries. `mathematics-coverage.json` and `pax_global_header` were still present; seven paths existed below `mathematics-coverage/`. The S100 audit input path was absent publicly; S99 audit input was present.
- S100-FINAL `de3578e283bfa43198e268b7a18bf1a9b24bbfb2` did not resolve through the public API. The actual `session100.bundle` is necessary to reconcile the claimed release, history and missing-path list.
- The S100 prompt's claimed 42 missing paths, 8 content regressions, 119 executable-mode losses and 2 extra paths were not independently recalculated because S100-FINAL was unavailable from the public API. Recalculate from the actual bundle; do not repeat as verified facts without proof.
- The combined status of the inspected latest public commit was clean. This does not prove that the local workspace is clean or that S100 release verification passed. CI was not run unless a real log says otherwise.
- `CompactificationCascadeTheory.burst` selected shortest axis; `burstHistory` and `endpoint` called that path with queue semantics enabled. `S100SystemBridge.productRegion` and `fibreVolumeArea` also passed `shortest(L)`. Demote **all** such calls to uniform-box comparator paths; do not patch only `burst`.
- `OccupancySelectionTheory.sourceFrame` conflated absent frame and absent tensor. Its strict `frame minimum > λ_min` test was mathematically too strong for a non-eigenframe containing a minimum eigenvector. Repair both.
- `S100SystemBridge.resetConstraintTransport` could test preservation on the pre-fold state when `postFold` was absent and return generic `CONSTRAINTS_PRESERVED`; required terminal is `RESET_TRANSPORT_NOT_DERIVED` until the actual post-reset state/map exists.
- The S100 gate had 10 arrows. Preserve this historical denominator; any refined list of 13 or more obligations is a separate refinement/mapping, not a denominator rewrite.
- A prior direct/sequential comparator's `HARD_CORE_INDISTINGUISHABLE` conclusion overclaimed from field-content equality. Use `FIELD_CONTENT_EQUAL` unless a full intertwining/equivalence certificate is supplied.
- `f<φ` gives an above-threshold post-fold scalar value only under its transfer/KK/product premises; it does not mean an event fires without queue semantics. `f=φ` is a boundary value; `f≥φ` alone does not prove a permanent endpoint.

P7 S100 observations to revalidate from exact sources:

- The root P7 atlas comprised 16 complexes and 17 components; prior counts included 2 determined components, 14 moduli components and 1 obstructed component, 13 shared fibres, 277 overlap candidates and a glued obstruction involving 26 fibres. These totals require same-input reconstruction before being treated as current.
- The cycle inventory reported 39 cycles and 16 non-identity holonomies. Non-identity holonomy alone is not a global no-go; determine whether the holonomy acts nontrivially on the relevant candidate invariant-plane variety.
- `Session94Kato.Comp` stores exact cycle holonomy matrices and generated algebra data. `Session95Holonomy.cert` calls `Session95Wedderburn.certify`, which contains exact block/*-algebra/idempotent machinery. Extend/reuse these rather than rebuilding from scratch.
- `LocalCarrierDescentTheory` had type/dimension descriptions but did not emit exact Plücker ideal generators. S101 must add the exact variety representation or return a mathematically scoped obstruction.
- A certified split of type `(1,1)(4,1)` permits invariant ranks `{0,1,4,5}` and therefore no rank-2 invariant plane. This is a scoped conclusion only after the split and module action are independently certified; do not generalize from a type label alone.
- Existing frame-dependent history carrier and extension results were reported as `Ext¹_h=1`, `Ext¹_lc=0`, history dimension `20→10` under frame restriction, and a frame-change comparison retaining `4/10`; no common carrier was established. Recompute exact inputs; do not call an extension dimension a family count.

## 0.5 S100 correction register carried forward

At minimum re-test:

1. E29 first-hit initial point had been placed on the trigger surface; classify as `BY_CONSTRUCTION`, and search for a genuine off-surface first-hit instance.
2. E30 occupancy tensor/selection was wrongly classified absent; keep it distinct from directional saturation `χ_a`, which remains absent absent new source evidence.
3. E31 `61/31` came from the exact comparator instance with `f=0`, `L_1=1`, box `(1,2,3,5)`; do not attribute it to a native content law.
4. E32 KK action criterion must be checked against exact §3.7.1c text.
5. E33 algebra extension list must be fully completed in-place or rejected with mathematical reasons.
6. E34 every task needs its own assertion/evidence ID; shared generic status is insufficient.
7. E35 duplicated `n=3` coverage rows must be regenerated and independently checked.
8. E36 public-tree hygiene, missing paths, coverage regressions, the tracked monolith, pax header, modes and flattened history must be compared against verified release inputs.
9. SF1: `argmin U_a` and `argmin I_{k−1}` can differ. Least occupancy is the source selection rule under AD-219; isoperimetric selection is a comparator, not an equivalent restatement.
10. Reset transport must not test pre-fold state as a substitute for absent post-fold data.
11. Frame absence and tensor absence must be separate terminal statuses.
12. Metric-component kernel and full-state reset rank must remain separate.

## 0.6 Mathematical locks

- All spectral statements use the positive-definite spatial metric on the pre-event slice and `M=U^sharp=g^{-1}U`; never diagonalize raw coordinate components as an invariant endomorphism.
- If `tr_g M=0`, normalized `M/tr_g M` is undefined. Type the zero-moment support or prove it is measure zero; no silent epsilon regularization.
- Positive-measure and signed-measure cases are separate. With signed effective density, `U` can be indefinite; λ_min exists but may not mean “least occupied”.
- Evenness of an averaging kernel does not imply a scale-covariant second moment. Prove the kernel family and normalization before using a formula proportional to `L_a²`.
- A spectral flag `E_{≤k}(M)` is canonical only at a gap. If k cuts a repeated eigenvalue, return the full tied spectral block and a rank ambiguity/moduli result.
- `U-RESTRICT + S-EIG-1` yields only a conditional spectral-restriction theorem unless the source semantics and all algebraic hypotheses are independently established. AD-93 remains binding; no premise adoption by code.
- A first-hit genericity claim requires transversality of the **first-hit occupancy map** to the relevant eigenvalue-multiplicity stratum. Trigger-surface transversality alone is not enough.
- Source `q_source=1` is not an eigenvalue multiplicity theorem, not a metric reset theorem and not a full-state differential theorem.
- For a block Jacobian `J=[[P,0],[B,C]]`, the spatial-restricted kernel is `ker(P)∩ker(B)`. If `ker(P)=span(n)`, it equals `span(n)` iff `Bn=0`. If C is invertible, the full kernel contains `{(a n,−a C^{-1}Bn)}` and can be one-dimensional even when the pure spatial kernel is zero. Never use full nullity as `q_event^native`.
- A nonsmooth or stratified reset may not have a classical Jacobian at the event. Report `DIFFERENTIAL_NOT_DEFINED[regularity/stratum]`, and then investigate local fibre/stratified rank; do not force a differentiable surrogate.
- A nonlinear reset's fibre dimension equals differential nullity only under the appropriate constant-rank/regularity hypotheses. State them.
- Constraint preservation must be checked on the actual post-reset state or by an actual transport map. Missing post-fold state ⇒ `RESET_TRANSPORT_NOT_DERIVED`, never `CONSTRAINTS_PRESERVED`.
- Event ordering is local and asynchronous. Same coordinate time in separate regions does not merge events. Sequential rank-one events do not become one simultaneous rank-q event.
- A queue policy is part of the mathematical model. Store its complete definition/version/hash with every history. Compose histories only when queue policies and local-region identities are compatible.
- `f<φ` is not a firing instruction. `f=φ` requires an explicit boundary convention. `f≥φ` is not a theorem of finality.
- A finite graph with cycles has infinitely many walks. Certify path independence through a spanning forest and a complete independent cycle/relation system, not sampled paths.
- A nonidentity holonomy is an obstruction only relative to the candidate carrier/plane/structure it fails to preserve.
- Čech H¹ is used only with a specified cover, coefficient group/sheaf and cocycle; otherwise report path-groupoid holonomy/cocycle data.
- A descent object is unique only up to its declared equivalence unless a separate section-uniqueness theorem is proved.
- A frame-free spectral object does not automatically determine a P7 family carrier. A native typed geometric-to-carrier bridge is required.
- Circle orientation alone does not establish four-dimensional chirality. Spin structure, boundary/domain data, representation and index hypotheses are independent.
- SU(n)^3 alone is not a complete anomaly audit. Include every applicable mixed, abelian and gravitational-abelian anomaly.

## 0.7 Negative results are valid and expected

Permitted outcomes include:

`SOURCE_INPUT_MISSING`; `UPDATE_LAW_ABSENT`; `UPDATE_LAW_UNDERDETERMINED`; `TRANSITION_NOT_WELL_POSED`; `TRANSITION_NOT_NATIVE`; `SOURCE_FRAME_DATA_ABSENT`; `OCCUPANCY_TENSOR_ABSENT`; `FRAME_AND_TENSOR_ABSENT`; `SPECTRAL_FLAG_NOT_CANONICAL[tie-at-cut]`; `CONDITIONAL_ON[AD-93]`; `RESET_ABSENT`; `RESET_TRANSPORT_NOT_DERIVED`; `DIFFERENTIAL_NOT_DEFINED`; `STRATIFIED_FIBRE_REQUIRED`; `SPATIAL_RESET_RANK_NOT_COMPUTABLE`; `FULL_NULLITY_NOT_SPATIAL_RANK`; `HARD_CORE_TENSION`; `HARD_CORE_UNTESTABLE`; `QUEUE_SEMANTICS_ABSENT`; `CASCADE_STATE_NOT_NATIVE`; `TRANSFER_LAW_ABSENT`; `EVENT_BOUNDARY_UNDERDETERMINED`; `ORIENTATION_COCYCLE_NONTRIVIAL`; `TRANSPORT_NOT_NATURAL`; `Q_DESCENT_MODULI[dim]`; `Q_DESCENT_OBSTRUCTED`; `GLUING_ABSENT[reason]`; `A3_TARGET_SHAPED[failing-condition]`; `FRAME_FREE_CARRIER_NOT_DERIVED`; `FERMIONIC_CARRIER_ABSENT`; `LORENTZ_BLOCKED[reason]`; `CHIRALITY_NOT_DERIVED`; `ANOMALY_PARTIAL`; `RESOURCE_LIMIT[cap]`; `CI_NOT_RUN`.

A scoped obstruction or absent source law is a valid scientific result. A fabricated positive derivation is not.

## 0.8 Execution priorities and resource discipline

Priority order:

A. S100 release/input recovery, source quote hashes, architecture inventory and preregistration.
B. Native update-law search, transition typing, occupancy/frame repair and exact frame-free spectral theorem.
C. Native queue/transfer/cascade semantics and cascade-algebra extension.
D. Full reset map, differential/stratified rank, block-Jacobian theorem and reset-constraint transport.
E. P7 exact matrix/variety/transport/orientation/Q/A3/frame-free-carrier line, independent of B–D except a proved typed bridge.
F. Actual fermionic/Lorentz/chirality/Dirac/anomaly derivations.
G. Cross-gates, independent checks and provenance reconciliation.
H. Release and handoff.

At each block boundary report completed, proven, conditional, exact no-go, source-blocked, dependency-blocked and resource-limited counts. Core tasks in B–F cannot be silently skipped. Heavy elimination or field-extension work may return `RESOURCE_LIMIT[exact-cap]` with saved exact partial certificates; do not turn a cap into a no-go.

P7 exact-work default caps (may be lowered to fit the actual environment, never silently raised): coefficient-field degree ≤64 per primitive extension (compositum cap ≤128); matrix dimension ≤32; exact scalar numerator/denominator bit length ≤4096; Plücker polynomial degree ≤256; generated ideal terms ≤1,000,000; stored matrix/cycle candidates ≤10,000; memory and wall/resource budget explicitly measured. On cap, report the exact frontier, arithmetic state and why it prevents a verdict. No floating-point fallback may be promoted to proof.

The priorities are dependency-aware, not a serial permission gate. Once the one-pass preflight has established enough information to work safely, begin implementation. A missing S100 bundle/source artifact blocks only tasks that rely on that artifact; it does not block independent P7 work, implementation of typed absence handling, or architecture work whose contracts are already established. Do not spend the session re-auditing the same baseline.

Work is scheduled in coherent dependency-linked batches, not one task per turn. Target 8–15 task IDs where feasible; continue to the next ready batch if fewer than that number can be closed because one branch is blocked.

## 0.8A SOL 6.1 EXECUTION-THROUGHPUT CONTRACT — BINDING

### 0.8A.1 Role and objective

Act as the implementation operator and mathematical investigator, not as a planning-only reviewer.
The task is to close original S101 requirements through code, exact mathematics or a precise terminal obstruction. Do not substitute a plan, audit document, test count, line count, or progress narrative for implementation or proof.

The 170 task IDs are the audit ledger, not 170 separate conversation turns. Execute dependency-linked groups in larger coherent batches. Do not stop after two or three tasks merely because a small local patch or checkpoint is complete.

### 0.8A.2 Batch size and continuation rule

- Build each work batch from the existing dependency graph. Target approximately 8–15 original task IDs per batch when dependencies and available inputs permit. A batch may include more when tasks share one implementation vertical slice.
- The target is a throughput guide, not permission to mark unfinished work complete. Never pad a batch or claim success to hit a count.
- If only 1–3 tasks in the current batch are blocked, immediately proceed to the next independent ready tasks or workstream. A blocker in one branch does not suspend P7, software architecture, mathematical counterexamples, or other independent work.
- Do not end a work cycle after a small patch while ready, dependency-satisfied work remains. Continue until the next genuine hard boundary: missing required user decision, unavailable source/input, tool failure that cannot be recovered, resource cap, or actual context/session limit.
- Do not ask the user to say “continue” when there is remaining in-scope work and the environment permits continuation.
- At the end of a cycle, state the exact closed task range, the next ready batch, and the one actual blocker (if any). Do not write a long status essay.

### 0.8A.3 Requirement closure — what counts as progress

A task is CLOSED only when its original requirement has one of these outcomes:

1. `IMPLEMENTED_UNVERIFIED`: production implementation exists in the mandatory architecture and is committed; evidence identifies the concrete classes, operations and graph path. This closes the implementation work item but remains explicitly unverified until T8386–T8390.
2. `IMPLEMENTED_VERIFIED`: implementation and final-gate verification both pass; use only after actual execution.
3. `PROVED`: exact mathematical result with hypotheses, proof/certificate and independent falsifier or counterexample check.
4. `TERMINAL_ABSENT`: the required source/input was searched with a bounded, reproducible scope and is genuinely absent; dependent native claims are blocked, but independent work continues.
5. `SCOPED_OBSTRUCTION`: a verified mathematical/software obstruction with exact scope and certificate.
6. `RESOURCE_LIMIT`: exact cap/frontier and reproducible partial state are recorded.
7. `BLOCKED_DEPENDENCY`: the precise upstream task and absent artifact are named; continue every independent task.

`INSPECTED`, `PLANNED`, `DOCUMENTED`, `TEST_WRITTEN`, `TEST_COUNTED`, `AUDITED` and `PARTIALLY_PATCHED` are not closure statuses. `IMPLEMENTED_UNVERIFIED` counts only as implementation completion, not as final acceptance or test success. They may be progress notes only.

For every task, the ledger must show: requirement; actual deliverable; changed production files or proof artifact; commit; evidence/provenance; dependencies; and terminal status. A task may be terminally absent/blocked only after the specified investigation is complete, not merely because it is inconvenient.

Track two separate metrics:
- `requirements_closed`: number of original S101 tasks with a genuine terminal outcome;
- `positive_implementation_or_proof`: number of tasks with an implemented or proved positive result.

Never inflate either metric by counting tests, documents, assertions, commits, subtasks or repeated checks as extra S101 tasks.

### 0.8A.4 Implementation-first batching

For each ready dependency cluster:
1. Read the relevant existing code once and identify the real extension point.
2. Map the cluster's task IDs to concrete production operations/classes and their typed inputs/outputs.
3. Implement the complete coherent vertical slice across all necessary files in one batch; do not split a naturally connected implementation into tiny patches.
4. Add the minimum provenance/evidence required directly to typed results and the task ledger while implementing.
5. Review the diff for architecture compliance and unintended scope.
6. Commit the coherent implementation batch.
7. Proceed to the next ready batch without waiting for the final test phase.

Do not produce a new implementation plan when the existing task/dependency plan already gives the next action. Do not repeatedly rediscover the architecture. The T8239 inventory is the baseline; update only entries changed by implementation.

### 0.8A.5 Bound planning, audit and provenance overhead

- Planning, inventory and release archaeology must be bounded to the evidence actually required by the current tasks. The preregistration is a concise mathematical lock, not a second research report.
- Do not create extra audit documents, duplicate ledgers, explanatory reports, diagrams or summaries unless an S101 task explicitly requires them.
- Do not repeat a repository-wide scan, source search, hash pass or architecture inventory when the underlying tree/source has not changed. Reuse verified outputs and record their exact commit/hash.
- Record evidence alongside the implementation: result certificate, source-quote ID, producer operation ID, run ID, input/output hash and task assertion ID. Do not postpone all provenance until a separate paperwork phase, but do not let provenance formatting delay the implementation.
- As a default, keep planning/audit/reporting below 10% of execution effort, excluding source research and exact proof work that is itself an original requirement. If the task genuinely requires more, state why.
- Never use a missing scientific premise to defer implementable software tasks. A native derivation may be `SOURCE_INPUT_MISSING`; the type, absence propagation, graph rejection, comparator boundary and independent tests around that absence may still be implemented.

### 0.8A.6 Testing policy — all broad execution at the final gate

- Do not run full Maven suites, regression chunks, independent checkers, verifier suites or the mutation campaign during implementation batches.
- Write or update the required tests/checkers as part of implementation, but defer execution to Block H / T8386–T8390.
- Do only static diff review and necessary non-test repository operations during implementation. If a command is a test, compile, verifier or regression run, defer it unless the user explicitly overrides this rule.
- In particular, the finished source-binding implementation is to be committed without further tests. Record `TESTS_DEFERRED_TO_FINAL_GATE` and do not imply it has been tested.
- At the final gate, run the complete required verification in the prescribed order, capture exact commands/tree hashes/exit codes, and classify every failure. A failed final test does not erase the implementation; it changes its acceptance status and creates a concrete repair task.
- Until final verification succeeds, use `IMPLEMENTED_UNVERIFIED` (or `COMMITTED_UNVERIFIED`) rather than `TESTED`, `VERIFIED` or `ACCEPTED`.

### 0.8A.7 Commits and clean checkpoints

- Commit completed coherent production batches; do not wait for the entire session to finish before committing valuable implementation.
- The immediate first action is to inspect the current worktree and identify the finished source-binding implementation. If the required S101-PREREG commit is not already present, create that concise prerequisite commit first; then commit the finished source-binding implementation without running more tests. If the prereg commit already exists, commit the source-binding implementation immediately. Do not rewrite it solely to create activity.
- Use a descriptive commit message naming the actual feature/task range. Record full commit and tree hashes in the task ledger.
- Do not commit half-written files or claim a commit when no repository write occurred.
- A checkpoint is a recovery boundary, not a reason to stop. After committing, continue to the next ready work batch.

### 0.8A.8 Parallelism and tool discipline

- Parallelize independent read-only investigations only when supported by the actual environment.
- Keep production writes serialized by dependency cluster. Do not create concurrent conflicting edits to shared files.
- If subagents are unavailable, execute directly and sequentially; never pretend that parallel agents ran.
- Batch related repository inspection and commands. Avoid repeated status calls, repeated test runs, and repeated full-tree scans without a changed input.
- If a tool call fails, attempt a bounded recovery and continue unrelated work. A tool failure is not a reason to return a plan instead of doing available work.

### 0.8A.9 Hard-stop rules

Stop only when no ready task can proceed without a missing user decision/source/input, a verified resource limit has been reached, the necessary tool is unavailable after recovery, or the actual session/context limit is reached. Before stopping, commit all complete work, persist the task ledger and next pointer, and list the next ready tasks. Never stop merely because a two- or three-task mini-batch has ended.
```

## 0.9 Rules 197–208 and correction locks C61–C72

The following rules are binding additions to Rules 1–196. Store them in `RULEBOOK_S101.json`; each must have a positive and a negative executable test. The locks are non-negotiable rejection conditions and are stored in `CORRECTION_LOCKS_S101.json`.

### Rules 197–208

| Rule | Binding requirement |
|---|---|
| Rule 197 — Native update-law evidence | A native `UpdateLaw` requires an exact source-defined map/generator or an exact derivation from verified source premises, with domain, codomain, regularity, locality and provenance. A class/interface or schedule is not a law. |
| Rule 198 — TransitionState provenance | `TransitionState` is `NATIVE` only when an actual native UpdateLaw produces its transition witness; otherwise it is `DERIVED`, `DECLARED`, `PREMISE_SUPPLIED` or absent as justified. |
| Rule 199 — Dynamics/queue separation | A local flow/update law, an event relation and an event-queue policy are different mathematical objects. Monotone `dτ>0`, burst recurrence or endpoint ordering cannot substitute for the update generator. |
| Rule 200 — Local asynchronous event identity | Every elementary event retains its region and event identity. Distinct regions remain distinct even at equal coordinate time; no global simultaneous collapse or cross-region burst is inferred. |
| Rule 201 — Occupancy/frame absence typing | Missing source frame and missing occupancy tensor are distinct states. `q_frame` and `q_sel` remain separate unless an admissible-frame/eigenframe certificate identifies them. |
| Rule 202 — Canonical spectral flag | `E_{≤k}(M)` is a canonical rank-k object only when a spectral gap separates the first k eigenvalues. A tied eigenvalue at the cut yields the full cluster and a rank ambiguity/moduli result. |
| Rule 203 — Conditional spectral restriction | `U-RESTRICT + S-EIG-1` can establish only the mathematical theorem under its exact hypotheses. AD-93 prevents promotion to a source-native claim without source/author adoption. |
| Rule 204 — Full reset prerequisite | A native event reset rank requires a full-state reset map or relation covering every relevant state component. Metric projection alone supplies only `q_metric`. |
| Rule 205 — Spatial reset rank | `q_event^native` is the kernel/fibre rank of the reset restricted to the spatial tangent subspace. Full Jacobian nullity is a separate quantity and cannot substitute for it. |
| Rule 206 — Nonsmooth reset handling | At non-differentiable/stratified reset points, report `DIFFERENTIAL_NOT_DEFINED` and use stratified/fibre methods if justified. Never force a classical Jacobian or a smooth surrogate. |
| Rule 207 — Post-reset constraint transport | Constraint preservation after a reset requires the actual post-reset state or a verified transport map. Missing post-reset data returns `RESET_TRANSPORT_NOT_DERIVED`; pre-reset verification cannot close it. |
| Rule 208 — Policy and transporter provenance | Every native cascade history stores an exact compatible queue-policy reference/hash. Orientation/edge transport candidates are independently tested; no silent fallback or preferred transporter is allowed. |

### Correction locks C61–C72

| Lock | Binding rejection / correction |
|---|---|
| C61 | Reject `dτ>0`, monotone ordering or an endpoint recurrence as a local generator/update law. |
| C62 | Reject a `TransitionState` labelled native without a verified producer map, pre/post state and exact provenance. |
| C63 | Keep `SOURCE_FRAME_DATA_ABSENT`, `OCCUPANCY_TENSOR_ABSENT` and both-absent outcomes distinct. |
| C64 | Do not infer `min_a U(e_a,e_a)>λ_min` solely because the source frame is not an eigenframe; equality holds if any admissible axis lies in `E_min`. |
| C65 | Reject a canonical rank-k `SpectralFlag` when the cut splits a repeated eigenvalue; return the full tied cluster. |
| C66 | Keep G7/U-RESTRICT/S-EIG-1 conditional under AD-93; no native source promotion without adoption. |
| C67 | Keep `q_metric`, `q_fullJac`, `q_event^native` and `q_fibre` separate; derive event rank from the spatial-restricted map only. |
| C68 | Permit nonsmooth/stratified reset maps; do not fabricate a Jacobian at a singular event stratum. |
| C69 | For block `J=[[P,0],[B,C]]`, use `ker(P)∩ker(B)` for the spatial restriction; full nullity is not spatial nullity. |
| C70 | A queue policy must be stored with version/hash and local-region identity; histories under incompatible policies cannot compose. |
| C71 | If `postFold` or reset transport is absent, return `RESET_TRANSPORT_NOT_DERIVED`; never test the pre-fold state as a substitute. |
| C72 | Test FOLD/POLAR/SIGMA/PAIRING/INTERTWINER independently; no automatic candidate preference, fallback or path-coherence inference. |

## 0.10 Provenance and evidence contract

Each task record has a mandatory provenance column and one or more assertion IDs. Allowed base provenance tags:

- `NATIVE` — directly produced by the native model/operation with no external supplied law.
- `DERIVED` — exact proof from declared inputs and verified hypotheses.
- `SOURCE_DERIVED[Q101-…]` — exact derivation from quoted source plus no hidden premise.
- `SOURCE_QUOTED` / `SOURCE_QUOTED_PARTIAL` — source says the statement / part of it.
- `SOURCE_CONDITIONAL[quote; premise]` — requires named extra premise.
- `DECLARED` — model convention/algorithm chosen explicitly, not a source claim.
- `TRIVIAL_WITNESS` — a test witness only.
- `PREMISE_SUPPLIED` — externally supplied premise; never counted as derived.
- `READING` — an interpretation of source wording, not author adoption.
- `EXTERNAL_THEOREM[citation; hypotheses checked]`.
- `FIXTURE`, `NUMERIC_WITNESS`, `EXTERNAL_COMPARATOR`, `BY_CONSTRUCTION`, `HARD_CORE`.

Every task evidence row must include `task_id`, unique `assertion_id`, exact verdict, provenance, dependency IDs, producer algebra/op ID, run ID, input SHA-256, output SHA-256, source quote IDs when relevant, certificate/checker ID, and falsifier/mutant. A shared block-level status is not task evidence.

No target-shaped constants in production: no hardcoded `q=1`, 3 spatial dimensions, family count, Standard Model subgroup, hypercharge, star/edge index, preferred transport, selected orientation, reset rank, numeric transfer `f`, `φ`, `ν`, `c_W`, `c_g`, γ, τ, kernel width or tolerance. Test fixtures can contain witnesses, clearly isolated from production.

---

# 1. INPUT STATE, PREFLIGHT AND SOURCE QUOTE PACK

## 1.1 Live branch and S100 release recovery

Refresh the live branch from Git; record HEAD, tree, parent chain, timestamps, branch/default-branch relation and workspace status. Compare with the S100 audit snapshot (`5dcda20d3b899847d6fbc443cb89f34fb8e7eefc`, parent `fa02f96dbed8b8ba5b47cec48f028b3b77ca87b8`, root tree `c868b48eae43ecaadf74b49b3103eaa5bfe9d346`, groupimp subtree `e21fc48b835d257fa826977eae2c585e74caf667`) but refresh every hash.

Locate and verify `session100.bundle`; resolve S100-FINAL and the exact release manifest from bundle data. Reconcile all bundle refs, release refs, public branch refs and web-upload evidence. Do not claim `S100_FINAL_VERIFIED` from a public commit hash that fails to resolve. Find the actual S100 audit input in bundle/workspace; if absent, record `SOURCE_INPUT_MISSING`. A reconstructed audit summary must be titled `RECONSTRUCTED_FROM_VERIFIED_EVIDENCE`, never represented as the missing original.

## 1.2 Mandatory S100 reproduction and public-tree reconciliation

Re-run only from identified commits/trees:

- S100 independent checker and verifier, with bundle and public-tree profiles separated.
- S100 Maven focused/regression chunks from the verified S100-FINAL tree.
- S100 mutation suite and coverage reconstruction.
- Exact comparison of S100-FINAL against live public HEAD: all additions/deletions, 42-path claim, 8 content regression claim, 119 mode-loss claim and 2-extra-path claim must be independently recomputed or left unverified.
- Hygiene: tracked monolith, `pax_global_header`, coverage JSON versus shards/index, `.gitattributes`, `.gitignore`, executable modes, public prompts/audit inputs, tree fixpoint.

Never convert a missing public ref into a zero-path diff. Do not use the public web API as a substitute for a verified local bundle object database.

## 1.3 Required quote pack

Re-verify applicable Q99/Q100 material: scalar trigger and total-content integral; §§3.7.1–3.7.3; local adapted frame and one-direction fold; metric projection; occupancy tensor and selection; cascade ordering; residual boundary; KK/isometry; orientation/fold-address data; fermion, spin, Lorentz, chirality, generation and field-content passages; Synthesis §9.3 monotone ordering.

Add Q101 quote groups for:

- Any purported local state space, local update map, generator, variational principle, constraint evolution or post-fold law.
- Any source definition of `U_λ`, transition parameter λ, update/restriction semantics or composition law.
- Any source-defined event ordering, event queue, tie convention, zero-time behavior, right/left continuity or transfer law.
- Any source-defined frame transport, orientation transport, fold address, orientation sign or equivalence `(n,ε)~(-n,-ε)`.
- Every P7 edge, overlap, local representation, transport, family/carrier and fermion premise used.

If none exists for a target, say so explicitly with the searches performed and exact source scope. Do not mint a source quote from a code comment or prompt sentence.

---

# 2. DECISION LEDGER — CARRY-FORWARD AND PENDING AD-226/227/229

## 2.1 Binding carry-forward

Carry all author-adopted decisions from the authoritative decision ledger. In particular:

- AD-94 STRICT governs; SPLIT_ALL is a separate recomputation; AD-85 remains pending unless the verified ledger states otherwise.
- AD-97 remains NOT YET.
- AD-212: keep I3/native nonlinear post-fold flow absent absent source law.
- AD-213: no directional saturation variable; occupancy is not `χ_a`.
- AD-214: no native full-state reset unless a complete native reset map is produced.
- AD-215: no non-root Q assignment; investigation only.
- AD-216: E8 Kac scan investigation only, maximum 4,000 candidates.
- AD-217: source-conditional KK action candidate criterion only.
- AD-218: CEEA operation groups; `CompactificationCascadeAlgebra`; P7 `EquivariantLocalCarrierDescentAlgebra`; A3 extension in place; variational algebra conditional on an actual native action.
- AD-219: least occupancy is the primary source direction rule; isoperimetric rule is comparator.
- AD-220: report SINGLE and PROJECTOR metric-component readings; adopt neither unless author ledger explicitly changes it.
- AD-221: KK relation is source-conditional.
- AD-222: no KK U(1) adoption merely from a quote; `SOURCE_QUOTED_ACTION_CANDIDATE` only.
- AD-223: preserve burst endpoint tension and do not invent a stopping law.

Recover the exact disposition of AD-224, AD-225 and AD-228 from the signed/authoritative ledger. Do not guess their question text or status. If the source record is missing, use `DECISION_RECORD_MISSING` and preserve the last verifiable state.

## 2.2 Pending AD-226, AD-227 and AD-229 — fail-closed defaults

The original question text for these IDs must be recovered verbatim from the S101 input/author decision register before any answer is claimed. The conservative defaults below govern until the author confirms or rejects them:

| AD | Pending subject to resolve from original record | Default pending author response | Consequence |
|---|---|---|---|
| AD-226 | Whether a candidate local update/evolution rule is admitted as native | **NO NEW UPDATE-LAW PREMISE.** A rule is native only if exact source definition and well-posed typed domain/codomain are verified; otherwise `SOURCE_INPUT_MISSING`, `READING` or `PREMISE_SUPPLIED`. | No `TransitionState` or native flow may be fabricated from a proposed `U_λ`. |
| AD-227 | Whether `U-RESTRICT + S-EIG-1` licenses a frame-free spectral flag | **CONDITIONAL ONLY.** Prove the mathematical theorem under explicit restriction/eigenvector/gap hypotheses, but do not promote the implication to source-native; AD-93 controls the source interpretation. | `SpectralFlag` can be `DERIVED[conditional hypotheses]`, not `SOURCE_DERIVED`, until the source/author premise is adopted. |
| AD-229 | Whether any orientation/frame/edge transporter is selected as native | **NO TRANSPORTER ADOPTED.** Test FOLD, POLAR, SIGMA, PAIRING and INTERTWINER separately; no default winner and no fallback chain. | A candidate can be `NATIVE` only with naturality, equivariance, path composition, inverse and source-provenance certificates. |

Do not reinterpret these defaults as author decisions. Record pending/answered status explicitly in `AUTHOR_DECISIONS_S101.json`.

---

# 3. MATHEMATICAL TARGETS AND REQUIRED RESULTS

## 3.1 Native local dynamics and UpdateLaw

Search the actual CCDR text, synthesis, verified code history and prior audit artifacts for a local state space `X_k`, a map `U_λ : X_k→X_{k−1}` or a generator/vector field `F_k`, its domain, parameter range, regularity and composition semantics. Distinguish:

- a quoted update rule;
- a derived mathematical map from an existing source law;
- a model declaration introduced for experimentation;
- an event scheduling policy;
- a cascade recurrence or endpoint constraint;
- a flow/vector field that actually defines time evolution.

Only the first two can be source-native/derived. `dτ>0` or monotone cascade ordering supplies a direction/order relation, not a local generator, a state-space map, an existence/uniqueness theorem or post-reset relaxation.

A valid `UpdateLaw` schema must declare source/target state spaces, parameter type, domain predicate, map or generator, regularity, locality, constraint action, composition/identity properties, and provenance. A `TransitionState` is a typed state plus a certified transition relation; it is not native merely because a class exists. If no map exists, return `UPDATE_LAW_ABSENT` and do not instantiate a physical transition from a test fixture.

## 3.2 Local well-posedness and asynchronous event semantics

For any proposed continuous or discrete local law, test existence, uniqueness, domain invariance, local Lipschitz/regularity requirements, constraints, and dependence on local data only. A globally ordered scalar τ is not a local time foliation unless the source supplies the relation. No simultaneous global collapse is permitted as a replacement for the local asynchronous hard core.

Discrete local updates require an explicit event relation with event address, region, pre-state, post-state, trigger condition, parameter and provenance. Continuous evolution requires a vector field/semigroup and its analytic assumptions. Event ordering is a separate scheduler object. Do not conflate them.

For any event queue, define at minimum: local region key, ordering/priority rule, same-time tie policy, boundary convention at χ=1, left/right continuity, zero-time closure policy, queue termination/fairness condition, event idempotence/re-entrancy semantics, and behavior when the next-event precondition is absent. If no source queue exists, it may be a `DECLARED_COMPARATOR_QUEUE` only.

## 3.3 Occupancy, source frame and frame-free SpectralFlag

Let `U_ab` be the symmetric covariant occupancy tensor on the pre-event spatial slice. Define `M=U^sharp=g^{-1}U`. For a spatially self-adjoint `M`, derive exact eigenvalues/eigenspaces and the frame-free flag. For distinct sorted eigenvalues `λ_1≤…≤λ_n`, define the spectral subspace below a gap at k by

\[
E_{\leq k}(M)=\bigoplus_{j\leq k}E_{\lambda_j},\qquad \lambda_k<\lambda_{k+1}.
\]

Its orthogonal projector is intrinsic and equivariant under spatial isometries. If `λ_k=λ_{k+1}`, no canonical rank-k subspace exists at the cut. Return the full cluster projector and `SPECTRAL_FLAG_NOT_CANONICAL[tie-at-cut]` for an attempted rank-k truncation. Never choose a basis vector or star index to force a result.

For source-adapted frame `{e_a}`, compute `q_frame` independently. Equality between frame minimum and `λ_min` occurs iff some allowed frame axis belongs to `E_min`; being a non-eigenframe is not alone sufficient for strict inequality. Missing frame and missing tensor have separate statuses.

## 3.4 Conditional U-RESTRICT + S-EIG-1 theorem (G7)

Prove a purely mathematical theorem under explicit hypotheses:

- `M_j` is self-adjoint on a finite-dimensional positive-definite spatial space `V_j`;
- the selected unit vector `v_j` is an eigenvector of `M_j` (S-EIG-1);
- the next space is exactly the orthogonal complement `V_{j+1}=v_j^\perp` (or the precisely declared restriction subspace);
- the next operator is the restriction/compression `M_{j+1}=P_jM_jP_j|_{V_{j+1}}` (U-RESTRICT), not an unrelated re-evaluation of the physical tensor;
- no hidden content update changes the operator, or such change is represented by a separate certified map.

Then derive when the residual spectral decomposition is the restriction of the original one and when an ordered spectral flag can be updated by deleting one eigenvector/eigenvalue occurrence. Handle repeated eigenvalues: any line in a degenerate eigenspace is invariant under M, but a canonical line is not selected by the eigenspace alone. If the selected vector is not an eigenvector, the residual compression can mix the old eigenspaces; derive the exact counterexample.

This theorem remains `DERIVED[U-RESTRICT,S-EIG-1,…]` / `CONDITIONAL_ON[AD-93]`, not a source-level conclusion. The theorem does not create a full reset or a native update law.

## 3.5 Frame-free covariance and orientation

Prove that the spectral projector associated with a separated eigenvalue cluster is basis-independent and equivariant under orthogonal changes of spatial frame. Separately determine whether an oriented fold address `(n,ε)` is invariant under `(n,ε)↔(−n,−ε)`. If source orientation data are insufficient, retain both orientation covers and do not quotient them.

An orientation local system requires a base groupoid/cover, fibre `Z₂` or a specified orientation line, transition signs, cocycle condition and gauge equivalence. A zero local cocycle and nonzero `H¹` rank are different statements; first define the cover/coefficient system. Do not infer orientability of the global family carrier from a local orientation sign.

## 3.6 Full-state reset and spatial event rank

A full reset is a map/relation on the complete typed state, not just a metric tensor. Inventory all state components: spatial metric/geometry, matter/content, effective Weyl contribution, gauge data, constraints, local carriers, orientation/fold address and any other source-defined field. A full reset candidate must specify what happens to every component.

For a smooth map `R_k:X_k→X_{k−1}` at a regular point x, let `T_xS_k` be the spatial tangent subspace embedded in the full state tangent space. Define

\[
q_{\mathrm{event}}^{\mathrm{native}}(x)=\dim\ker\left(DR_k(x)|_{T_xS_k}\right),
\]

only when the map and differential are native/derived and the restriction is well-defined. Report separately `nullity(DR_k)`, `rank(DR_k|_{T_xS_k})`, local nonlinear fibre dimension and the metric-only projection kernel.

Under a constant-rank theorem, relate differential nullity to the local fibre dimension with all hypotheses named. If the reset is piecewise smooth or stratified, compute on each stratum and report interface behavior. If no classical derivative exists at the fold, `DIFFERENTIAL_NOT_DEFINED` is the correct local verdict; investigate a stratified fibre/relation before any rank statement.

## 3.7 Block-Jacobian theorem and counterexample

For a block Jacobian relative to spatial and auxiliary variables,

\[
J=\begin{pmatrix}P&0\\B&C\end{pmatrix},
\]

prove:

\[
\ker(J|_{T_{\rm spatial}})=\ker P\cap\ker B.
\]

If `ker P=span(n)`, the spatial-restricted kernel is `span(n)` iff `Bn=0`. If `C` is invertible, the full kernel is

\[
\{(a n,-aC^{-1}Bn):a\in\mathbb F\},
\]

and can be one-dimensional even when the spatial-restricted kernel is zero. Generate exact rational counterexamples for `Bn≠0` and `Bn=0`. Do not infer `q_event^native=1` from full nullity.

## 3.8 Constraint transfer and post-reset state

Constraint preservation after a reset requires either an actual post-reset state `x⁺=R_k(x⁻)` or an explicit transport map on the constraint ideal/module. If `postFold` is absent, the operation must return `RESET_TRANSPORT_NOT_DERIVED`. It must not run preservation checks on `x⁻` and label them post-reset preservation.

For any claimed transport, verify ideal/module map, generators, closure, commutation with the reset, exact residuals and provenance. A purely metric projection certificate does not prove matter/gauge/fermion constraint transport.

## 3.9 Content transfer, capacity and queue firing

Keep the ratio symbolic. Under the declared product-region and KK premises, define `φ` from the exact boundary/volume ratio. A transfer parameter `f_i` is valid only if the content law explicitly states `S_i^+=(1−f_i)S_i^-` or an equivalent exact relation. Do not infer it from RVM energy exchange or a desired endpoint.

At `χ^-=1`, the algebraic formula gives `χ^+= (1−f)/(1−φ)` under its premises. `f<φ` gives `χ^+>1`; `f=φ` gives the boundary; `f>φ` gives `χ^+<1`. This is not yet an instruction to execute another event. Queue execution requires an explicit event-boundary convention and local state transition. `f≥φ` does not prove permanent termination.

`CascadeState` is `NATIVE` only if its pre/post states, queue policy, trigger, transfer, reset and constraint transport all have verified producers. Otherwise it is a declared symbolic/comparator state or absent. A `CascadeHistory` must store queue-policy ID/version/hash, region identity, event IDs, pre/post state hashes, producing reset/capacity op IDs and individual event-rank certificates. Compose histories only under identical/compatible policies.

## 3.10 P7 exact matrix algebra and invariant-plane varieties

Start from existing `Session94Kato.Comp`, `Session95Holonomy`, `Session95Wedderburn` and `LocalCarrierDescentTheory`. Reverify exact inputs and reuse existing cycle holonomies and Wedderburn certificates. Do not duplicate their algorithms in a parallel P7 engine.

For each actual P7 component and transporter, export exact matrices, base field, dimension, basis, generator set, relation ideal and provenance. Compute the actual generated algebra/*-algebra, exact Wedderburn blocks, central idempotents and commutants. A type/dimension summary is not a substitute for the matrix action.

For a candidate 2-plane, emit exact Plücker ideal equations and the invariant-subspace equations. The output must support emptiness, zero-dimensional points, irreducible components, dimensions, rational points and moduli classification. Do not merely label a component by type/dimension without the equations/certificate.

If a split representation of type `(1,1)(4,1)` is certified and invariant subspaces are sums of irreducible blocks, possible invariant ranks are `{0,1,4,5}`; hence there is no rank-2 invariant plane. Verify the actual module category, field, irreducibility and semisimplicity assumptions before using this conclusion. If not verified, report the missing condition.

## 3.11 Transport and path-groupoid consistency

Evaluate independently:

- `FOLD`: transporter induced by the geometric fold map;
- `POLAR`: polar/isometric component of a native linear map;
- `SIGMA`: transporter induced by a specified involution/symmetry;
- `PAIRING`: transporter induced by a native nondegenerate pairing;
- `INTERTWINER`: an exact map satisfying representation intertwining equations.

No candidate is selected because the others fail. Every candidate must pass domain/codomain compatibility, invertibility or declared partial-isomorphism conditions, naturality, equivariance, inverse compatibility, identity, composition on composable arrows, cycle closure and preservation of the actual invariant-plane variety/carrier. Pair-dependent maps must not be promoted to a global transport.

Build a spanning forest and a complete fundamental-cycle basis/relation set for the finite graph/groupoid. Verify exact holonomy on every generator and all defining relations. Identity on a complete generating set proves all-path identity only after the groupoid presentation is complete. Nonidentity holonomy is relevant only if it moves the candidate object or fails a required invariant.

## 3.12 Q extension, descent and A3 selector

No Q plane/label assignment may be inserted. For each root/non-root vertex classify `DETERMINED`, `MODULI[dim]`, `UNDERDETERMINED[datum]`, `OBSTRUCTED` or `ABSENT`. Glue exact overlap data using fibre products/equalisers on every shared fibre. Recount every overlap candidate and classify each missing datum individually.

A global descent conclusion requires compatible transport, exact overlap maps, cocycle/path consistency and the declared equivalence. Positive-dimensional fibre products are moduli; empty products are obstructions; absent maps are not filled.

A3 is a theorem, not a preferred star index. Require actual group action, equivariance, existence, uniqueness and compatibility with the native P7 edge/atlas/descent data. Invariant distinction alone is not selection. The spatial `SpectralFlag` may enter only through a certified native geometric-to-P7-carrier map. A3 failure must name the first exact failing condition; no star index or target-shaped selector.

## 3.13 Frame-free family carrier

Investigate intrinsic construction from exact local algebra, overlap groupoid and extension data without choosing a source frame. Test whether a canonical subobject/filtration exists under the actual symmetry action and whether its descent is unique. Distinguish:

- existence of a local carrier;
- frame independence of its isomorphism class;
- global descent;
- uniqueness up to equivalence;
- an equivariant index;
- family/generation count.

One does not imply the next. Extension dimensions, history dimensions, invariant ranks or multiplicities are not family counts. If no canonical frame-free carrier exists, give an exact obstruction or moduli dimension.

## 3.14 Fermions, Lorentz, chirality and circle compactification

Issue separate certificates for gauge representation, actual fermionic state carrier, Spin(1,3) compatibility, chirality of the actual representation, Dirac/real structure, index and applicable anomalies.

A circle orientation alone does not force a chiral 4D spectrum. Analyze spin structures and boundary/domain conditions explicitly: periodic and antiperiodic S¹ branches, zero-mode pairing, orbifold/parity projection only as an additional declared premise, and compatibility of the projection with the full operator. State which modes survive and whether conjugate pairs remain. Do not present a conditional orbifold projection as a result of CCDR unless the orbifold/source data are derived.

Separate spacetime spinors from the internal finite carrier; test product realization only with explicit commuting Spin(1,3) and gauge actions. A gauge charge table is not a fermionic module. Chirality must be derived from the actual Z₂ grading/module and operator. Dirac/real structure requires exact J/γ/D relations, first-order and KO-dimension. Anomalies require the full applicable suite.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block | Allocation | Count | Scope |
|---|---:|---:|---|
| A | T8231–T8242 | 12 | Preflight, S100 release recovery, quotes, AD/rule/architecture inventory, preregistration |
| B | T8243–T8270 | 28 | Native update law, TransitionState, occupancy/frame repair, frame-free spectral flag, G7 conditional theorem |
| C | T8271–T8295 | 25 | Local dynamics algebra, queue semantics, capacity/transfer, CascadeState and cascade extension |
| D | T8296–T8320 | 25 | Full reset, differential/stratified spatial rank, block theorem, constraint transport and second new algebra |
| E | T8321–T8350 | 30 | P7 exact matrix/Wedderburn, invariant-plane obstruction, orientation, transport, Q/A3 and frame-free carrier |
| F | T8351–T8370 | 20 | Fermionic carrier, Lorentz, chirality, spin structures, Dirac/index/anomalies |
| G | T8371–T8380 | 10 | Cross-stream integration, invariance, provenance and independent theorem reconciliation |
| H | T8381–T8400 | 20 | Production architecture, verification, regression, release, report and handoff |

The counts sum to 170 and the task IDs are contiguous. Every task is ★, with one terminal verdict, provenance, exact dependencies and a task-specific assertion/evidence ID.

## Block A — Preflight, S100 recovery, source and preregistration (T8231–T8242)

**T8231 — ★ Live repository snapshot.** Fetch actual `ccdr-derivation-audit`; record full HEAD/tree/parents/timestamps, default-branch relation, workspace dirtiness, full path inventory and current coverage/hygiene state. Compare with S100 snapshot hashes in §0.4, but refresh all values.

**T8232 — ★ S100 bundle and FINAL resolution.** Locate `session100.bundle`; compute full SHA-256; enumerate refs/objects; resolve S100-FINAL and all release commits/trees. The public API failure is not proof of absence in bundle. Record exact verified/unresolved refs.

**T8233 — ★ S100 audit-input recovery.** Search bundle, workspace and authoritative release paths for `Session100_audit.md`, S100 report/handoff and exact audit input. If unavailable, record `SOURCE_INPUT_MISSING`; any reconstruction must be explicitly labelled reconstructed and cannot claim to be the original.

**T8234 — ★ Public-tree reconciliation.** Diff the verified S100-FINAL tree against live public HEAD. Recompute all claimed missing paths, content regressions, executable-mode losses and extra paths; restore/delete only from exact verified manifest. Reconcile `.gitattributes`, `.gitignore`, coverage shards/index, tracked monolith and `pax_global_header`.

**T8235 — ★ S100 reproduction baseline.** Inspect the stored S100 independent-checker, verifier, mutation, Maven and regression artifacts and verify their provenance/tree hashes. Do not rerun broad tests during preflight. Record each prior result as verified-from-artifact, stale, missing or unverified. Defer all new S101 checker/verifier/mutation/Maven/regression execution to T8386–T8390. The baseline audit must not block independent implementation batches. CI is `CI_NOT_RUN` unless an observed CI job/log exists.

**T8236 — ★ S101 source quote pack.** Re-verify Q99/Q100 sources and add Q101 quote groups for update law, state space, transition, queue, transfer, orientation, P7 transport, family carrier and fermion/spin data. Each quote has exact bytes/hash/locator; absent premises are enumerated.

**T8237 — ★ Rules 197–208 and locks C61–C72.** Implement the rule/lock records and the positive/negative test cases in the existing verifier/graph-test architecture. Do not run the test suites during implementation; execution is deferred to T8388–T8390. Include the migration map in the existing rulebook rather than creating a duplicate audit document.

**T8238 — ★ Author decision ledger.** Carry all previous decisions; recover exact AD-224/225/228; record AD-226/227/229 question text and pending fail-closed defaults. Do not imply pending defaults are author-approved.

**T8239 — ★ Architecture inventory.** Inventory `TransitionState`, `UpdateLaw`, occupancy/spectral classes, reset and constraint operations, `CompactificationCascadeAlgebra`, `EquivariantLocalCarrierDescentAlgebra`, `Session94Kato.Comp`, `Session95Holonomy`, `Session95Wedderburn`, `LocalCarrierDescentTheory`, Spin/Dirac/BRST classes and all registrars. Include constructors/initialization order and identify duplicate abstractions to extend rather than recreate.

**T8240 — ★ Typed schema and provenance contract.** Define only the exact fields needed by the implementation cluster: `UpdateLaw`, `TransitionState`, `SpectralFlag`, `OrientationLocalSystem`, `ResetMapResult`, reset differential/stratified results, `ConstraintTransportResult`, `EventQueuePolicy`, `CascadeState`, `CascadeHistory`, P7 variety/transport results, `FrameFreeCarrierResult` and `SST101Result`. Put contracts in production types or the existing schema source; no separate design report.

**T8241 — ★ Preregistration and limits.** Freeze the mathematical hypotheses, counterexamples, transporter axioms, P7 caps and no-go outcomes in one concise preregistration record (target ≤2 pages). Do not use this task to generate a broad plan or duplicate the task list.

**T8242 — ★ S101-PREREG commit.** Commit the concise preregistration and required input/source records before production FLOW changes. Immediately continue into the first implementation batch; this commit is not a session checkpoint that permits stopping.

## Block B — Native update law, TransitionState and frame-free spectral flag (T8243–T8270)

**T8243 — ★ Source search: local update law.** Search source text and verified source history for a state update/generator/vector field. Record exact locations and negative search scope. Do not infer from synthesis ordering.

**T8244 — ★ State-space reconstruction.** If a law is found, identify exact pre/post state spaces and all components. Otherwise produce `UPDATE_LAW_ABSENT` with source-search evidence.

**T8245 — ★ UpdateLaw type contract.** Specify domain/codomain, λ parameter, locality, regularity, composition, identity, constraints, time semantics and provenance. A Java interface alone is not a physical law.

**T8246 — ★ Candidate Uλ derivation.** Derive an explicit `U_λ` only from source/verified premises; otherwise classify each candidate `READING`, `DECLARED` or `PREMISE_SUPPLIED`. No target-shaped update map.

**T8247 — ★ Update well-posedness.** For each actual candidate prove existence, uniqueness, domain invariance and regularity; classify missing hypotheses. No ODE/PDE generator from `dτ>0` alone.

**T8248 — ★ Locality and asynchronous compatibility.** Prove that updates depend only on the stated local region/state; test interactions between disjoint regions without merging their event identities or imposing global collapse.

**T8249 — ★ Constraint action of UpdateLaw.** Determine whether every source constraint is preserved/mapped by the law; absent image map stays absent. Distinguish pre-transition invariants from post-transition transport.

**T8250 — ★ TransitionState implementation schema.** Define typed state, transition witness, pre/post hashes, λ, region, producer op/run, hypotheses, constraints and provenance. No `NATIVE` label without actual map.

**T8251 — ★ Monotone-time non-implication.** Formalize why `dτ>0` gives ordering but not generator, local evolution, well-posedness or reset. Supply exact countermodels satisfying monotone ordering with distinct/no dynamics.

**T8252 — ★ OccupancySelection missing-data repair.** Split absent frame, absent occupancy tensor and both absent. Preserve valid but non-diagonal frame/tensor cases. Regression for each status.

**T8253 — ★ Source-frame minimum repair.** Correct the current strict inequality test: equality with λ_min holds iff some admissible frame axis lies in `E_min`; non-eigenframe status alone does not imply strict inequality. Exact counterexamples.

**T8254 — ★ Frame covariance.** Verify occupancy and Rayleigh values under exact orthonormal frame changes and metric changes. Distinguish tensor covariance from source's admissible-frame rule.

**T8255 — ★ Exact spectral data.** Compute exact λ_min, eigenvalue multiplicities and eigenspaces with rational/algebraic certificates; numerical eigensolver may only propose.

**T8256 — ★ SpectralFlag operation.** Construct `E_{≤k}(M)` and its exact projector only when a spectral gap at k is certified; emit gap certificate and equivariance proof.

**T8257 — ★ Tie-at-cut behavior.** Construct repeated-eigenvalue examples where no canonical rank-k spectral subspace exists. Return full cluster and typed moduli/ambiguity; reject arbitrary basis selection.

**T8258 — ★ Frame-free invariance theorem.** Prove the cluster projector is independent of basis and equivariant under orthogonal changes when the gap condition holds.

**T8259 — ★ G7 U-RESTRICT formal theorem.** Prove restricted-spectrum behavior under exact orthogonal restriction; enumerate all hypotheses and preserve multiplicities.

**T8260 — ★ G7 S-EIG-1 theorem.** Prove the selected eigenvector line yields invariant orthogonal complement for self-adjoint M; compare degeneracy and non-eigenvector counterexamples.

**T8261 — ★ G7 joint implication.** Derive the exact conditions under which U-RESTRICT+S-EIG-1 supports a spectral flag update. Label `CONDITIONAL_ON[AD-93]`; no source adoption.

**T8262 — ★ Restriction versus re-evaluation.** Compare `PMP|_{V'}` with a freshly recomputed post-fold occupancy tensor. Prove they need not agree unless content/tensor transport satisfies an explicit intertwining condition.

**T8263 — ★ Nonuniform occupancy witness.** Reproduce exact region extents `L=(1,2,3)` and content subbox extents `(1,1/10,3)` with `U=(300,3,2700)/1001`; least occupancy is axis 1 (second coordinate; zero-based index 1) while the shortest region axis is axis 0 (first coordinate; zero-based index 0). Verify exact normalization and no floating point dependence.

**T8264 — ★ Capacity mismatch witness.** For area `A=22`, shortest-axis deletion gives `V'=6`, `φ=6/11`; least-occupancy-axis deletion gives `V'=3`, `φ=3/11`. Derive exact values and demonstrate why shortest-axis queue code cannot stand in for source occupancy.

**T8265 — ★ Occupancy / saturation type firewall.** Ensure `U_ab`, `SpectralFlag`, `χ_D` and directional `χ_a` are separate types. `q_sat` remains absent absent source-defined directional saturation.

**T8266 — ★ Kernel and support exactness.** Prove normalization/support conditions for every kernel branch; evenness alone is not a scale-law. Handle zero trace and signed density.

**T8267 — ★ Source-frame vs frame-free classification.** For every actual source case classify `FRAME_AXIS_SELECTION`, `CONTINUOUS_SPECTRAL_SELECTION`, `EIGENFRAME_CASE`, `FRAME_DATA_ABSENT` or `UNDERDETERMINED`; never merge q_frame and q_sel by assumption.

**T8268 — ★ Production B vertical slice.** Route source-faithful/fixture cases through Algebra → registered ops → MathTool → typed flow. No direct production builder bypass.

**T8269 — ★ Independent B checker.** Independently verify Rayleigh result, frame-axis equality, spectral gaps/ties, G7 conditional theorem and exact nonuniform witness without importing Java outputs.

**T8270 — ★ Block B terminal ledger.** One assertion/provenance/evidence record per task; list native laws found or missing; next pointer T8271.

## Block C — Local event queue, content transfer and cascade extension (T8271–T8295)

**T8271 — ★ NativeLocalDynamicsAlgebra design.** Add `NativeLocalDynamicsAlgebra extends ConcreteAlgebra<TransitionState>` only if no equivalent algebra exists; otherwise extend the existing one and record the mapping. No second parallel engine.

**T8272 — ★ Register UpdateLaw operations.** Add source-law discovery/registration, exact law validation, apply-transition, transition-compose and invariant-check operations with typed results and fail-closed predicates.

**T8273 — ★ Local event relation.** Define the elementary event record including region, pre/post states, trigger surface, fold address, q_source provenance, transition producer and exact event identity.

**T8274 — ★ EventQueuePolicy type.** Define policy object with local-region identity, ordering, ties, χ=1 boundary, right/left continuity, zero-time processing, fairness/termination and re-entrancy fields. Distinguish source policy from declared comparator.

**T8275 — ★ Queue semantic inventory.** Audit existing cascade/burst/endpoint code for implicit queue assumptions. Enumerate every call site, including `CompactificationCascadeTheory.burst`, `burstHistory`, `endpoint`, `S100SystemBridge.productRegion` and `fibreVolumeArea`.

**T8276 — ★ Queue boundary theorem.** Derive separately the behavior for χ⁺>1, χ⁺=1 and χ⁺<1 under each explicitly declared boundary policy. No default firing on equality.

**T8277 — ★ Same-region asynchronous order.** Prove that a history is a same-region word of elementary events; events in distinct regions remain separate even at the same coordinate time.

**T8278 — ★ Tie and simultaneous event policy.** Exact ties are represented as tie sets or underdetermined events unless an explicit source rule orders them. No numerical tolerance and no hidden total-order tie-breaker.

**T8279 — ★ Transfer law source search.** Search for a content/entropy transfer law; distinguish matter conservation, Weyl fibre averaging, energy exchange and entropy/content loss. RVM is not a substitute.

**T8280 — ★ Symbolic transfer result.** Define symbolic `f_i` only from an explicit ratio equation `S_i^+=(1−f_i)S_i^-` or equivalent; otherwise `TRANSFER_LAW_ABSENT` and no numeric f.

**T8281 — ★ Capacity-ratio operation.** Recheck the product-boundary identity and conditional KK ratio. Preserve all exact hypotheses and non-product/warped failures.

**T8282 — ★ Trigger boundary operation.** Implement algebraic trichotomy; classify boundary equality without queue firing semantics.

**T8283 — ★ CascadeState status.** `CascadeState` is `NATIVE` only with native UpdateLaw, reset/post-state, queue, transfer and constraint transport. Otherwise use typed `DECLARED_COMPARATOR` or `CASCADE_STATE_NOT_NATIVE`.

**T8284 — ★ CascadeHistory policy metadata.** Store queue-policy ID/version/hash, region, event identities, pre/post state hashes, reset/capacity op IDs and rank certificates in every history.

**T8285 — ★ History composition.** Prove associative composition only for compatible local regions, policy hashes, transition codomains and event order. Reject mixed queue policies.

**T8286 — ★ Burst decomposition.** Derive unique maximal zero-time event subwords only under the actual queue semantics; no burst from scalar supersaturation alone.

**T8287 — ★ q_eff aggregation.** Aggregate only certified event spatial ranks; absent full resets yield `q_eff_NOT_NATIVE`, with source-prescribed event count kept separate.

**T8288 — ★ Direct versus sequential comparison.** Compare only exact state/carrier content under explicit truncation/intertwining. Use `FIELD_CONTENT_EQUAL` unless full equivalence is proved.

**T8289 — ★ Endpoint analysis.** Test D→4/5→4 stop conditions. `f≥φ` is not a finality theorem without queue and transfer; preserve endpoint tension otherwise.

**T8290 — ★ Remove shortest-axis production assumptions.** Convert every shortest-axis selection in cascade/system bridge to an explicit uniform-box comparator or route through occupancy selection. Cover all call sites and tests.

**T8291 — ★ Extend CompactificationCascadeAlgebra.** Add queue policy, local event word, transition refs, content-transfer status, state-hash compatibility, q_eff and endpoint checks without a parallel queue engine.

**T8292 — ★ Cascade domain laws.** Test domain predicates for locality, policy compatibility, source q rank, reset producer, capacity producer, post-state and trigger boundary.

**T8293 — ★ Cascade mutations.** Mutants: silent queue, mixed policy, cross-region merge, default tie order, f=φ auto-fire, f<φ auto-fire without policy, event without reset, old state used as post-state, shortest-axis substitution.

**T8294 — ★ Independent C checker.** Independently recompute queue traces, event counts, capacity formula and all rejected mutant outcomes.

**T8295 — ★ Block C ledger.** Report whether queue/transfer/cascade is native, conditional, declared or absent; do not promote `CascadeState` by type existence; next pointer T8296.

## Block D — Full reset, spatial differential rank and constraint transfer (T8296–T8320)

**T8296 — ★ Full-state component inventory.** Identify every source-defined state component touched by a fold/reset. A missing component map blocks a full reset claim.

**T8297 — ★ ResetMap source and code audit.** Search for a native `R_k` across all fields; distinguish the metric projection, comparator reset and full map. Preserve AD-214 until complete evidence exists.

**T8298 — ★ ResetMap typed contract.** Define domain/codomain, fibre address, field-component maps, regularity/stratification, locality, constraints, orientation, provenance and exact producer references.

**T8299 — ★ Spatial tangent embedding.** Specify `T_xS_k` inside the full state tangent space and prove it is the intended spatial variation subspace; reject ambiguous coordinate blocks.

**T8300 — ★ Differential certificate.** Compute exact Jacobian/Fréchet derivative only where regularity permits; store matrix, coefficient field, rank/nullity certificate and domain point.

**T8301 — ★ Spatial-restricted kernel rank.** Compute `ker(DR|_{T_xS})` and `q_event^native`; keep full Jacobian nullity separate.

**T8302 — ★ Nonlinear fibre theorem.** Relate spatial differential nullity to local reset fibre dimension only under constant-rank/regularity hypotheses; otherwise classify the gap.

**T8303 — ★ Block-Jacobian theorem.** Prove `ker(J|spatial)=ker P∩ker B` and the `Bn=0` criterion with full typed assumptions.

**T8304 — ★ Full-kernel counterexample.** Exact rational example with `C` invertible, `ker P=span(n)`, `Bn≠0`: full nullity one but spatial kernel zero.

**T8305 — ★ Positive block example.** Exact case `Bn=0`; certify the spatial one-dimensional kernel and show precisely which additional hypotheses make the conclusion valid.

**T8306 — ★ Metric-only reset comparison.** Reproduce `h=PgP` and q_metric for SINGLE/PROJECTOR. Never use this result as full `q_event^native`.

**T8307 — ★ Nonsmooth/stratified reset path.** Permit reset maps that are only piecewise smooth, set-valued or stratified. Use `DIFFERENTIAL_NOT_DEFINED` at singular strata and compute fibre/stratum dimensions where possible.

**T8308 — ★ Reset rank at interfaces.** Check one-sided derivatives, tangent cones, rank jumps and gluing across strata; avoid averaging incompatible ranks.

**T8309 — ★ q-source consistency.** Compare any derived native spatial reset rank against q_source=1 event by event. Report tension; do not change hard core.

**T8310 — ★ Reset map absent propagation.** Ensure no downstream task computes q_event or native q_eff when the complete reset map is absent.

**T8311 — ★ Post-reset state producer.** Build `x⁺` only from an actual reset operation. Ensure output hash and producing op/run are propagated.

**T8312 — ★ Constraint transport repair.** Replace the old fallback with `RESET_TRANSPORT_NOT_DERIVED` when postFold/map absent. Add a regression proving pre-fold constraint preservation cannot satisfy the post-fold claim.

**T8313 — ★ Constraint ideal/module transport.** For actual maps, test exact generator images, closure, commutation and residual certificates.

**T8314 — ★ Matter/Weyl transfer separation.** Separate metric map, matter map, Weyl term, gauge fields and entropy/content transfer; no one field's preservation proves another's.

**T8315 — ★ NativeResetDifferentialAlgebra design.** Add `NativeResetDifferentialAlgebra extends ConcreteAlgebra<ResetDifferentialCertificate>` only if no equivalent exists; otherwise extend existing differential/reset operation family. No duplicate reset engine.

**T8316 — ★ Register reset differential operations.** Register reset-map validation, differential, spatial-kernel, full-kernel, stratified-fibre, rank comparison and constraint transport operations through production registrar.

**T8317 — ★ Typed reset result.** Result carries `q_metric`, `q_fullJac`, `q_event^native`, `q_fibre`, regularity, stratum, hypotheses, provenance and exact certificate separately.

**T8318 — ★ Reset graph rejection rules.** Reject metric projection as full reset; full nullity as spatial rank; q-source hardcoding; absent post-state; forced derivative at nonsmooth point; numerical rank without exact certificate.

**T8319 — ★ Independent D checker.** Independently verify block theorem, exact counterexamples, rank certificates, stratified cases and absence propagation.

**T8320 — ★ Block D ledger.** Report native reset rank or exact reason it remains not computable; include task-specific provenance; next pointer T8321.

## Block E — P7 exact matrices, obstruction, orientation, transport, Q/A3 and frame-free carrier (T8321–T8350)

**T8321 — ★ Session94Kato exact input recovery.** Load actual `Session94Kato.Comp`; verify source matrices, cycle holonomies, generated algebra basis, field, dimensions and hashes. No reconstruction from prose.

**T8322 — ★ Session95Wedderburn reuse.** Re-run exact `Session95Wedderburn.certify` on same inputs; verify blocks, central idempotents, commutants and certificate provenance.

**T8323 — ★ Session95Holonomy path.** Reuse `Session95Holonomy.cert` and its existing path/cycle machinery. Record exact input/output IDs and avoid duplicate holonomy engine.

**T8324 — ★ LocalCarrierDescent gap closure.** Inventory what current `LocalCarrierDescentTheory` actually emits; add exact Plücker ideal generators and matrix actions or issue a scoped no-go. Type/dimension descriptions alone are insufficient.

**T8325 — ★ Exact matrix export.** Export every actual P7 component's matrix generators, coefficient field, basis, relations, action convention and provenance. Missing component matrices stay absent.

**T8326 — ★ Generated algebra and *-closure.** Independently verify generated algebra dimension, closure under multiplication/*, commutant and exact decomposition.

**T8327 — ★ Invariant-plane equations.** Construct exact Plücker/invariant-subspace equations for every component and candidate transporter. Store ideal generators and variable conventions.

**T8328 — ★ Variety decomposition.** Compute emptiness, irreducible components, dimensions and exact rational/algebraic points under stated caps. Resource cap is not obstruction.

**T8329 — ★ Rank obstruction test.** Recheck split `(1,1)(4,1)` and rank set `{0,1,4,5}` from exact semisimple representation certificate. Conclude no rank-2 invariant plane only for the components where all hypotheses hold.

**T8330 — ★ Component-level obstruction ledger.** Reclassify all 17 components using actual exact varieties; distinguish determined, moduli, obstructed, missing input and resource-limited.

**T8331 — ★ OrientationLocalSystem schema.** Define groupoid/cover, orientation fibre, transition signs, cocycle, equivalence and local/global obstruction result. No cohomology label without declared coefficient system.

**T8332 — ★ Orientation cocycle computation.** Recompute exact native orientation cocycles and compare with prior zero-cocycle/H¹ reports; distinguish a vanishing particular cocycle from the rank of a cohomology group.

**T8333 — ★ FOLD transporter candidate.** Test actual fold-induced map, domain/codomain, orientation behavior, composition and preservation of invariant-plane varieties.

**T8334 — ★ POLAR transporter candidate.** Test exact polar component where defined; singular/rank-deficient cases return precise absence, not regularized fake maps.

**T8335 — ★ SIGMA transporter candidate.** Test the specified involution/symmetry and its groupoid coherence. No implicit sign convention.

**T8336 — ★ PAIRING transporter candidate.** Test exact pairing nondegeneracy, naturality, isometry/intertwining and cycle composition.

**T8337 — ★ INTERTWINER candidate.** Solve exact linear equations for representation intertwiners; classify zero, unique up to scalar, moduli, invertible and non-invertible branches.

**T8338 — ★ Transporter comparison.** Compare candidate maps without fallback or winner selection. A candidate must satisfy identity, inverse, composition, equivariance, naturality and carrier preservation.

**T8339 — ★ Complete path-groupoid certificate.** Spanning forest, all independent fundamental cycles and defining relations; prove generator identity implies all-path independence under the presented groupoid.

**T8340 — ★ Holonomy action on varieties.** Determine whether each nonidentity holonomy actually moves/obstructs the relevant invariant-plane variety. Do not equate nonidentity holonomy with no-go.

**T8341 — ★ Q extension and overlap fibre products.** Recompute every non-root extension and all shared-fibre equaliser/fibre products using only exact native data.

**T8342 — ★ Full overlap recount.** Recount all 277 candidates (if verified as current); classify every unresolved/missing entry individually with exact reason. No default fills.

**T8343 — ★ Q global descent.** Prove existence and uniqueness up to declared equivalence, or exact obstruction/moduli. Global section uniqueness is separate.

**T8344 — ★ A3 prerequisite bridge.** Establish whether any spatial spectral data can map to P7 carrier by an explicit native typed bridge. If absent, exclude SpectralFlag from A3 inputs.

**T8345 — ★ A3 equivariance and existence.** Verify actual group, action, equivariance and selector existence on the exact descended object.

**T8346 — ★ A3 uniqueness and edge compatibility.** Prove unique star/local A1 edge and compatibility over every actual overlap; ties/absence remain typed.

**T8347 — ★ A3 theorem result.** `A3_SELECTED_NATIVE` only if all theorem conditions pass; otherwise state exact first failing condition. No star-index shortcut.

**T8348 — ★ Frame-free carrier construction.** Construct a carrier intrinsically from native algebra/descent data, with no source-frame assignment. Prove its object/isomorphism class is frame-independent and its descent is valid.

**T8349 — ★ Frame-change and family audit.** Recompute historical frame-dependent carrier dimensions, extension groups and common-carrier test. Separate frame independence, global descent, equivariant index and family count.

**T8350 — ★ Independent P7 obstruction checker.** Independently verify matrices, Wedderburn blocks, Plücker ideals, rank obstruction, path cycles, orientation and A3 conditions. Output P7 terminal without importing Java expected values.

## Block F — Fermionic, Lorentz, chirality, spin structures and anomalies (T8351–T8370)

**T8351 — ★ P7 gauge representation provenance.** Rebuild exact gauge representation from native P7 output; mark existing charge/16-Weyl tables as declared/conditional where appropriate.

**T8352 — ★ Fermionic state carrier.** Require actual Z₂-graded module and Clifford/CAR action; bosonic dimension match is insufficient.

**T8353 — ★ Spin(1,3) action.** Derive or rule out a true spacetime spinor factor with exact action and its commutation with internal gauge group.

**T8354 — ★ Product carrier.** Test `Γ(S_{1,3})⊗H_F` only when both factors and their group actions are defined; no unexplained Spin action on an internal finite carrier.

**T8355 — ★ Circle spin structures.** Analyze periodic and antiperiodic S¹ spin structures and exact zero-mode spectrum under a declared Dirac operator.

**T8356 — ★ Chirality pairing theorem.** Determine whether circle reduction produces paired opposite chiralities; prove the absence of a chiral asymmetry absent extra projection data.

**T8357 — ★ Orbifold/parity branch.** Analyze S¹/Z₂ parity projection as a separate conditional model. State boundary/domain data, action on spinors, surviving modes and added premise.

**T8358 — ★ Orientation versus chirality firewall.** Show whether the CCDR fold orientation datum acts on a true chiral grading; orientation alone cannot close this arrow.

**T8359 — ★ Actual chiral representation.** Derive chirality from the actual fermion module/grading and representation, not from charge-table column names.

**T8360 — ★ Dirac operator construction.** Construct only from an actual carrier, spin action, connection and domain; otherwise `DIRAC_NOT_DERIVED`.

**T8361 — ★ Real structure J.** Compute J action and exact commutation/KO-sign checks on the certified carrier.

**T8362 — ★ Grading γ.** Verify γ²=1, self-adjointness and required commutation/anticommutation with D/J; no assumed sign pattern.

**T8363 — ★ First-order and KO dimension.** Verify first-order condition and KO-dimension relations exactly; reject dimension-only claims.

**T8364 — ★ Fermionic carrier descent.** Descend actual local fermionic modules over P7 atlas using verified transport; missing local carrier blocks result.

**T8365 — ★ Index computation.** Compute index only for a defined elliptic operator, domain, spin structure and compactness/analytic hypotheses. Distinguish index from chirality count.

**T8366 — ★ Burst/index transport.** Compare sequential and direct index only under a certified action, spin structure, compatible domains and exact truncation/intertwining. No index inference from queue ordering.

**T8367 — ★ Full anomaly tests.** Run SU(n)^3 and every applicable mixed, abelian, gravitational-abelian and global anomaly test on actual derived modules.

**T8368 — ★ Fermionic five-way ledger.** Separate gauge rep, fermionic state carrier, Lorentz compatibility, actual chirality and J/γ/D consistency; add descent/index/anomaly as independent extensions.

**T8369 — ★ Fermionic mutant suite.** Mutants: chirality from orientation, orbifold projection silently adopted, bosonic carrier accepted, gauge table used as module, Spin action missing, paired modes mislabeled chiral, index without domain, incomplete anomalies.

**T8370 — ★ Independent fermionic checker and terminal.** Independent exact check; output `FERMIONIC_NATIVE`, `CONDITIONAL`, `BLOCKED` or scoped obstruction with evidence per component.

## Block G — Cross-stream theorem integration, provenance and independent reconciliation (T8371–T8380)

**T8371 — ★ Typed arrow map.** Map every compactification and P7 arrow to one typed producer and consumer with source, hypotheses, provenance and hash.

**T8372 — ★ Independence firewall.** Prove P7 status can be computed without compactification results and vice versa, except explicitly certified typed bridges.

**T8373 — ★ Provenance audit.** Verify `NATIVE`, `DERIVED`, `DECLARED`, `TRIVIAL_WITNESS`, `PREMISE_SUPPLIED` and `READING` remain distinct in code, graph, report and gate.

**T8374 — ★ S89/S90/S100 carry-forward ledger.** Reproduce relevant earlier terminals and ensure no historical status is silently overwritten. New result is an additive reclassification with new evidence.

**T8375 — ★ Gate denominator preservation.** Keep the historical 10-arrow S100 gate and add a separate 13-obligation/refined map if used. No denominator manipulation.

**T8376 — ★ STRICT/SPLIT_ALL/FIXTURE gates.** STRICT uses only NATIVE/DERIVED/SOURCE_DERIVED with hypotheses satisfied; SPLIT_ALL recomputed separately; fixture never closes a physical arrow.

**T8377 — ★ Common-origin gate.** Test fold→Q, Q→A3 and finite/fermion chain separately. `COMMON_ORIGIN_NOT_DERIVED` remains unless every intermediate arrow is independently certified.

**T8378 — ★ Architecture conformance audit.** Verify architecture conformance from the actual implementation diff, registrations and MathTool paths produced in T8239–T8377. Do not repeat a repository-wide inventory; identify only concrete deviations and fix them in the current implementation batch where possible.

**T8379 — ★ Resource and reproducibility summary.** Record exact algebraic field/matrix/Plücker limits, runtime/memory, seeds for numeric witnesses, source hashes and commands; distinguish incomplete from obstructed.

**T8380 — ★ Independent cross-stream checker.** Recompute decisive compactification and P7/fermion conclusions independently; identify every non-derivable bridge and terminal next pointer T8381.

## Block H — Production acceptance, verification, release and handoff (T8381–T8400)

**T8381 — ★ Architecture inventory final.** Generate the final inventory from the source tree and task ledger after implementation. Update only changed classes, operation IDs, registrations, graph edges and initialization order; do not recreate the T8239 inventory or write a parallel architecture report.

**T8382 — ★ Concrete mathematics registration.** Instantiate new algebras in dependency order; extend existing cascade/P7/A3 classes in place; no duplicate registrars or hidden state.

**T8383 — ★ Production vertical slices.** Implement the complete MathTool-discoverable and typed-flow-invocable production path for each new/extended operation family, including native-absent and comparator branches. Author the acceptance harness during implementation; defer actual discovery/invocation runs to T8386.

**T8384 — ★ Domain predicates and fail-closed behavior.** Implement explicit input types, domain predicates, output types, hypotheses and exact laws for every operation; author invalid-input test cases. Do not execute them before T8386.

**T8385 — ★ Typed graph rejection suite.** Implement rejection test cases for fabricated update law, queue without policy, CascadeState without post-state, metric-as-full reset, full-nullity-as-spatial rank, missing post-fold transport, arbitrary spectral flag at tie, sampled path test and unproven A3. Defer execution to T8386–T8389.

**T8386 — ★ Maven focused tests.** First full test-execution point for S101. Run Maven only from the correct module root and final implementation tree; record tree SHA, command, exit code and logs. Do not backfill earlier per-patch test runs.

**T8387 — ★ Maven regression chunks.** At the final gate, run the required S100, S99, S98, S97, S96, S95, S94 and earlier established chunks from the correct trees. Classify known failures and all NPEs; do not suppress.

**T8388 — ★ Independent checker.** Execute `check_independent101.py` only after the implementation batch is closed. It must use independently implemented exact mathematics and must not import Java-produced expected values.

**T8389 — ★ Session verifier.** Execute `verify_session101.py` only at the final gate. Verify Rules 197–208, Locks C61–C72, provenance, task evidence, schemas, graph, queue policies, reset ranks, P7 varieties and release hygiene. State exact check count/profile.

**T8390 — ★ Mutation suite.** Execute the ≥80 targeted mutants only at the final gate, after the implementation is frozen. Report every mutant result and any uncovered operation family.

**T8391 — ★ Coverage and repository hygiene.** Regenerate coverage shards/index; no tracked monolith ≥20 MiB; no pax header; correct `.gitattributes`/`.gitignore`, modes and public prompt paths. Fix duplicated coverage rows.

**T8392 — ★ Public-tree and bundle reconciliation.** Compare bundle FINAL with public branch; exact additions/deletions/modes/content, audit inputs and report artifacts. Preserve missing public-path evidence.

**T8393 — ★ S101 bundle creation.** Create `session101.bundle` with required S80–101 refs, S97-wip and all cited refs; verify full SHA-256 and resolvability.

**T8394 — ★ Release fixpoint.** Fresh clone from bundle, regenerate generated artifacts, confirm committed tree equals regenerated tree; otherwise name exact nondeterministic files.

**T8395 — ★ Documents.** Generate the required concise mathematical documents from completed proofs, certificates and committed code. Do not draft them before the corresponding result exists; do not duplicate the task ledger or use prose to substitute for a missing implementation/proof.

**T8396 — ★ Rule/decision/architecture records.** Produce `RULEBOOK_S101.json`, `CORRECTION_LOCKS_S101.json`, `AUTHOR_DECISIONS_S101.json`, `ARCHITECTURE_INVENTORY_S101.md`, updated coverage and task dependency/provenance records.

**T8397 — ★ Report and handoff.** Generate one report and one handoff directly from the final task ledger and committed evidence. Avoid duplicate status narratives. Include one row per task and every unresolved blocker.

**T8398 — ★ Release manifest and deltas.** Produce `RELEASE_S101.json`, public delta and WEB_UPLOAD_FIXUP with exact SHAs and per-path changes; do not upload monolith or stale shards.

**T8399 — ★ Hash consistency and CI status.** Verify FINAL, tree, release JSON, bundle, delta, handoff, report and next pointer hashes; state CI_NOT_RUN unless CI evidence exists.

**T8400 — ★ Terminal ledger and next session.** Exactly 170 terminal task rows; next pointer T8401. List unresolved ADs, all source-input gaps, no-go/conditional results, and the first decisive follow-up target.

---

# 5. DEPENDENCY ORDER

- T8231→T8232→T8233→T8234→T8235; quote pack, decision ledger, architecture inventory and preregistration T8236–T8242 must be completed before production FLOW.
- Block B: T8243–T8251 source/update-law chain; T8252–T8258 frame/spectral chain; T8259–T8262 G7 restriction chain; T8263–T8266 exact witness/kernel support; T8267–T8270 typed integration and independent check.
- Block C: T8271–T8273 local dynamics type; T8274–T8278 queue policy; T8279–T8282 transfer/capacity; T8283–T8288 cascade state/history/composition; T8289–T8295 endpoint, shortest-axis demotion, cascade registration and checker.
- Block D: T8296–T8299 reset/state/tangent input; T8300–T8305 differential and block theorem; T8306–T8310 metric/smoothness/rank firewall; T8311–T8314 post-state and constraint transport; T8315–T8320 algebra registration and checker.
- Block E is independent of B–D except T8344's optional spatial-to-P7 bridge. Exact matrix/variety: T8321–T8330; orientation/transport/groupoid: T8331–T8340; Q/A3: T8341–T8347; frame-free carrier: T8348–T8350. P7 tasks may not assume compactification results.
- Block F depends on actual P7 gauge/descent/fermionic outputs where available; if missing, preserve absent statuses rather than fill. Spin/circle branch tasks can proceed conditionally as independent mathematical analyses.
- Block G after B–F terminals; preserve the 10-arrow S100 gate denominator and separate expanded obligations.
- Block H after production terminals. Fresh bundle/fixpoint is required before final report.

A missing dependency yields `BLOCKED_WITH_EXACT_REASON`, `SOURCE_INPUT_MISSING` or `UNDERDETERMINED`; never a manually supplied object. P7 may proceed in parallel with B/C/D and must not wait for them.

Execution batching rule: task dependencies define the order inside a batch; they do not require a new assistant turn per task. Complete every ready task in the same dependency cluster before reporting a checkpoint. If one task is blocked, mark its precise blocker and continue all other ready tasks. The T8235 baseline reproduction is not a precondition for production work; saved baseline evidence is inspected in preflight and broad reruns occur at T8386–T8390. Source-law absence blocks native physical claims, not implementation of typed absence handling, graph rejection, comparators or independent P7 work.

---

# 6. IMPLEMENTATION REQUIREMENTS — MANDATORY ARCHITECTURE

## 6.1 Non-negotiable production pipeline

All production computation follows:

`Algebra → concrete builder / registered operations → MathTool → typed flow`.

Direct builder calls are permitted only in unit tests and independent checkers. Production code that bypasses MathTool or the public typed graph does not satisfy a task. No second path engine, hidden registry, shadow state, session-specific domain-math class, duplicated registrar or `Object`/`Map<String,Object>` result container.

## 6.2 Two new algebras; extend existing cascade and P7 algebras

Create or extend only after the T8239 inventory:

1. `NativeLocalDynamicsAlgebra extends ConcreteAlgebra<TransitionState>` — owns typed source-law/update validation and local transition results. Operations include `update-law-inspect`, `transition-apply`, `transition-compose`, `locality-check`, `well-posedness-check`, `constraint-action` and spectral-restriction bridge. It may return `UPDATE_LAW_ABSENT`; class existence is not law existence.
2. `NativeResetDifferentialAlgebra extends ConcreteAlgebra<ResetDifferentialCertificate>` — owns full reset differential, spatial-restricted kernel, full nullity, stratified fibre and constraint transport certificates. It must not treat metric projection as a full reset.

Extend, do not recreate:

- `CompactificationCascadeAlgebra` with `EventQueuePolicy`, policy-compatible `CascadeHistory`, conditional/native `CascadeState`, transfer and event-boundary semantics.
- `EquivariantLocalCarrierDescentAlgebra` with exact Plücker varieties, orientation local system, candidate transports, groupoid consistency, Q descent and A3 prerequisite mapping.
- Existing A3 selector and fermionic/Dirac classes in place.

If an equivalent existing algebra is found, extend it and document the mapping instead of creating a duplicate named class. If initialization order blocks registration, fix the order; do not report initialization order as a mathematical negative proof.

## 6.3 Typed result requirements

Every result is a typed class, never a string status alone. Required metadata:

- operation ID, run ID, input/output SHA-256;
- exact state-space/domain/codomain and region identity;
- hypotheses and regularity/stratum;
- provenance tag and quote IDs;
- exact certificate, coefficient field and arithmetic cap;
- producer references for upstream state, reset, capacity and queue policy;
- terminal status and falsifier/mutant ID.

`CascadeState` may be a type even when its provenance is `DECLARED` or its status is `CASCADE_STATE_NOT_NATIVE`; do not imply native physics from a schema.

## 6.4 Existing infrastructure reuse

Mandatory reuse/inventory includes:

- `ConstrainedEvolutionEventAlgebra` and its five S100 operation groups;
- `CompactificationCascadeAlgebra` and `CompactificationCascadeTheory` (repair selection/queue call sites);
- `SymmetricTensorSelection`, `MatrixSpectralOperations`, `OccupancySelectionTheory`;
- `FoldEventTheory`, `ResetMap` / `S100SystemBridge`, `PolynomialIdealCertificates`;
- `QDescentTheory`, `TannakianReconstructionAlgebra`, `FiniteCategoryAlgebra`, `LocalCarrierDescentTheory`;
- `Session94Kato.Comp`, `Session95Holonomy`, `Session95Wedderburn.certify`;
- `RootSystemAlgebra`, `MatrixLieRepresentationAlgebra`, `SpinGeometryAlgebra`, `EquivariantIndexAlgebra`, `LocalBRSTCohomologyAlgebra`, `FiniteDiracModuliAlgebra`, and existing A3 operations.

Do not duplicate exact holonomy, Wedderburn, path groupoid or A3 operations when an existing implementation can be extended. Reuse must be evidenced by actual calls/results, not a comment or wrapper that bypasses the core algorithm.

## 6.5 Mandatory operation/registrar order

Register dependencies in `ConcreteMathematics` in a reproducible order: spatial/occupancy and existing constrained evolution; `NativeLocalDynamicsAlgebra`; reset/differential operations; `CompactificationCascadeAlgebra`; finite category and matrix/*-algebra infrastructure; P7 descent/orientation; A3; spin/Dirac/BRST. Use actual constructor dependencies; do not assume this order is correct without checking fields.

Each operation must be discoverable through MathTool and invoked through the typed graph. Every valid operation gets positive, negative and mutation tests. A no-op, placeholder law, trivial `true` predicate, or empty operation does not satisfy implementation.

## 6.6 Typed graph rejection rules

The graph must reject:

- monotone `dτ>0` used as an update generator;
- event queue or cascade recurrence used as the state evolution law;
- `TransitionState` tagged native without an update producer;
- source-frame/tensor absence conflated;
- non-eigenframe always treated as strict `min>λ_min`;
- spectral flag rank cut through repeated eigenvalue without ambiguity;
- G7 implication promoted beyond AD-93;
- occupancy tensor used as directional saturation;
- event fired from `f<φ` without queue policy;
- equality boundary fired without convention;
- cross-region events merged;
- histories composed under incompatible queue policy hashes;
- `CascadeState` native without post-state, transfer/reset and queue producers;
- shortest-axis helper substituted for general occupancy selection;
- metric projection used as full state reset;
- full Jacobian nullity used as spatial event rank;
- nonlinear fibre dimension equated to differential nullity without regularity;
- Jacobian forced at nonsmooth/stratified fold;
- absent `postFold` tested using pre-fold state and labelled preserved;
- P7 type label used without exact matrices/variety;
- `(1,1)(4,1)` rank conclusion without certified split/irreducibility;
- nonidentity holonomy automatically labelled no-go;
- one transporter candidate silently used as fallback;
- sampled path list labelled all-path independence;
- Čech H¹ used without cover/coefficient group;
- spatial SpectralFlag used in A3 without geometric-to-carrier bridge;
- frame-dependent carrier labelled frame-free;
- extension multiplicity labelled family count;
- circle orientation labelled chirality;
- gauge table labelled fermionic carrier;
- orbifold projection silently adopted;
- SU(n)^3 test labelled complete anomaly freedom;
- fixture/comparator closes STRICT;
- result lacks assertion ID, provenance, producer IDs or hashes.

## 6.7 Architecture acceptance tests

At least one production vertical slice per new/extended algebra and per operation family. Each slice must:

1. instantiate the real `ConcreteMathematics` graph;
2. discover operation through MathTool;
3. invoke via MathTool;
4. produce typed output with provenance and exact producer IDs;
5. traverse the public typed graph;
6. pass an independent exact checker;
7. fail closed on absent inputs and invalid hypotheses.

A type skeleton or documentation-only operation is not an acceptance result.

Implement the vertical slice during the relevant production batch. Do not create a separate test-and-audit turn after every operation. Test code is authored alongside implementation; its execution is deferred to the final gate T8386–T8390. A vertical slice may be `IMPLEMENTED_UNVERIFIED` until that gate. Never claim it passed before actual execution.

---

# 7. VERIFICATION, GOVERNANCE AND RELEASE

## 7.1 Required test suites

Verification timing is binding: no full Maven, regression, checker, verifier or mutation-suite execution before Block H. During Blocks A–G, write required test/checker code and perform static diff review only. Run all verification once, against the final implementation tree, in T8386–T8390. Any explicitly user-requested exception must be recorded with scope and must not trigger repeated broad testing.

Run Maven only; no manual `javac`. Capture exact module root, tree SHA, command, environment and exit code. Focused tests then regression chunks for S100/S99/S98/S97/S96/S95/S94 and older established suites. Classify NPEs and known failures; do not mask them. CI is `CI_NOT_RUN` unless an observed CI job/log exists.

`check_independent101.py` must implement mathematical checks independently and must not import Java-produced expected values. It covers:

- update-law source status, typed map contracts, monotone-order countermodels and well-posedness hypotheses;
- Rayleigh/frame-axis equality, frame/tensor missing statuses, spectral gap/tie behavior, frame covariance and G7 conditional theorem;
- exact nonuniform occupancy and capacity mismatch witnesses;
- queue boundary branches, local-region separation, policy hash compatibility, history composition and event counts;
- block-Jacobian theorem, Bn counterexample, spatial-restricted versus full kernel, nonlinear fibre conditions and stratified reset cases;
- post-reset constraint transport guard and all missing-data propagation;
- exact matrices, Wedderburn, Plücker varieties, invariant ranks, orientation cocycle, all groupoid relations, Q fibre products/descent and A3;
- frame-free carrier tests; fermionic module, spin structures, chirality pairing, orbifold conditionality, J/γ/D, index and anomaly suite;
- carried S100 historical assertions and release hashes.

`verify_session101.py` must include all Rules 197–208 and Locks C61–C72, typed graph wiring, provenance and task assertion uniqueness, source quote hashes, queue policy persistence, reset rank distinctions, P7 exact variety evidence and release hygiene. Publish exact check count and separate bundle/public profiles.

Mutation suite minimum 80 mutations across every major operation. Required mutant classes include absent source law replaced by fixture; monotone dτ treated as generator; hidden frame defaults; spectral tie arbitrary basis; AD-93 unconditional; queue auto-fire; mixed policy composition; cross-region merge; missing f; missing post-state; metric/full-reset conflation; full nullity used as spatial rank; forced derivative on singular stratum; pre-fold constraint check accepted; P7 assigned plane; no Plücker equations; nonidentity holonomy overclaimed; transporter fallback; sampled path test; frame-dependent carrier; chirality from orientation; orbifold premise silently adopted; incomplete anomalies; provenance/status inflation; mode/coverage/pax defects.

## 7.2 Public tree and archive hygiene

No tracked file ≥20 MiB. `mathematics-coverage.json` is not uploaded as a tracked monolith; authoritative shards/index are regenerated. Remove `pax_global_header`. Preserve executable modes and correct `.gitattributes` / `.gitignore`. Public delta must be generated from exact S101-FINAL relative to the actual live head and include per-path additions, deletions, modes and content hashes. Git push is primary. Web upload fixups must be explicit and may not upload local monoliths or stale shards. Never claim push/upload success without observing it.

Bundle must include refs S80–101, S97-wip and every ref cited by reports/manifest. Verify from a fresh clone and prove release fixpoint: regenerated artifacts equal committed tree. Any environment-dependent check is explicitly listed.

## 7.3 Required deliverables

Prompt and decision records:

- `docs/prompts/SESSION101_PROMPT_T8231-T8400_UPDATED.md`
- `AUTHOR_DECISIONS_S101.json`
- `RULEBOOK_S101.json`
- `CORRECTION_LOCKS_S101.json`
- `ARCHITECTURE_INVENTORY_S101.md`

Mathematical documents:

- `NATIVE_LOCAL_DYNAMICS_S101.md`
- `RESET_RANK_THEOREM_S101.md`
- `QUEUE_TRANSFER_CASCADE_S101.md`
- `P7_EXACT_OBSTRUCTION_A3_S101.md`
- `FRAME_FREE_CARRIER_S101.md`
- `FERMIONIC_LORENTZ_CHIRALITY_S101.md`

Release/report:

- `SESSION101_REPORT_T8231_PLUS.md`
- `SESSION101_HANDOFF.md`
- `RELEASE_S101.json`
- `session101.bundle`
- `PUBLIC_DELTA_S101.zip`
- `WEB_UPLOAD_FIXUP_S101.md`
- regenerated coverage shards/index, task ledger, dependency graph, provenance matrix and test reports.

## 7.4 Handoff first-line rule

The handoff first line must state exact verified release state, actual public HEAD, S101 FINAL commit/tree, bundle SHA-256, manifest hash, unresolved/missing input refs, precise public fixup paths and CI status. Never claim `session101.bundle VERIFIED` without verifying it. Never copy a prior session's SHA or call an unresolved public commit verified.

---

# 8. TERMINAL ACCEPTANCE CRITERIA

Exactly 170 contiguous tasks T8231–T8400, one verdict per task. Every task has unique assertion ID, provenance, dependencies, producer/run IDs, hashes, certificate or precise absence reason, and falsifier.

**Local dynamics:** source-native update law found and fully typed, or exact `UPDATE_LAW_ABSENT` / scoped obstruction. Monotone `dτ>0`, queue semantics and cascade recurrence are never treated as a generator. `TransitionState` provenance matches actual evidence.

**Frame-free selection:** source frame/tensor absences separated; source-frame and spectral minimum distinction repaired; `SpectralFlag` canonical only at a gap; tie-at-cut returns a whole block/moduli; G7 theorem remains conditional under AD-93 unless author adopts a new premise.

**Reset rank:** full map covers all state components or remains absent. `q_metric`, `q_fullJac`, `q_event^native` and `q_fibre` separate. Block theorem and counterexample verified. Nonsmooth reset receives stratified treatment, not an invented Jacobian. Constraint transport uses actual post-reset state/map; absent state yields `RESET_TRANSPORT_NOT_DERIVED`.

**Queue and cascade:** boundary policy explicit; f/φ algebra is not an event instruction; queue policy identity/hash is stored and compatibility enforced; local asynchronous events remain separate; `CascadeState` native only if every required producer exists; every shortest-axis production caller is removed or typed comparator-only.

**P7:** exact inputs from Kato/Wedderburn/Holonomy; exact matrices and Plücker varieties; scoped rank-2 obstruction where hypotheses pass; all transporter candidates separately certified/rejected; orientation local system and complete groupoid relations; Q extension/descent; A3 four conditions; frame-free carrier proof or obstruction. No arbitrary Q assignments, star index or family count.

**Fermions:** actual gauge rep, fermionic module, Lorentz action, chirality, J/γ/D, index and full applicable anomalies separate. Circle orientation alone never closes chirality. Periodic/antiperiodic and orbifold branches are explicitly distinguished.

**Governance/release:** Rules 197–208, locks C61–C72; STRICT/SPLIT_ALL separated; 10-arrow historical denominator preserved; public tree, bundle, fixpoint, coverage and artifact hashes verified; `CI_NOT_RUN` unless CI was observed. No claim of progress beyond evidence.

Overall SM structural status is unchanged unless each required arrow is independently certified. A positive local dynamics result does not close P7. A P7 obstruction does not prove compactification. No unadopted premise is silently introduced.

**Execution-throughput acceptance:** report `requirements_closed` and `positive_implementation_or_proof` separately. Tasks merely inspected, planned, documented or test-written contribute zero to closure. Identify each coherent implementation batch, its original task IDs, production files, commit and deferred-test status. No batch is complete solely because tests were written or documents exist. The finished source-binding implementation must be committed without further tests and marked `COMMITTED_UNVERIFIED / TESTS_DEFERRED_TO_FINAL_GATE` until T8386–T8390. A stop after only 2–3 tasks is unacceptable when additional dependency-satisfied work remained available; if a genuine environment limit forced the stop, state it and list the exact ready tasks left untouched.

---

# 9. FINAL RESPONSE FORMAT

1. **Throughput and commits:** original task IDs closed; `requirements_closed`; `positive_implementation_or_proof`; coherent batches; production files changed; full commit/tree hashes; source-binding commit; deferred-test status.
2. **Work not counted as completion:** tasks only inspected/planned/documented/test-written; explain why they remain open.
3. **Release/preflight:** live HEAD/tree, S100 bundle/final resolution, audit inputs, public reconciliation, missing paths, verifier/Maven results and CI status.
4. **AD/rules:** carry-forward decisions, exact AD-224/225/228 recovery, AD-226/227/229 status and Rules 197–208 / C61–C72.
5. **Native dynamics:** source search, UpdateLaw status, `TransitionState`, well-posedness, locality and the monotone-order non-implication.
6. **Occupancy/frame-free selection:** source-frame versus spectral results, `q_sel`, `q_frame`, gap/tie behavior, G7 theorem and AD-93 boundary.
7. **Reset rank:** full-state reset map status, differential/stratified certificates, `q_metric`, `q_fullJac`, `q_event^native`, `q_fibre`, block theorem and constraint transport.
8. **Queue/transfer/cascade:** queue policy, transfer law, χ⁺ branches, `CascadeState`, policy-compatible histories, burst and endpoint.
9. **P7:** exact matrix/Wedderburn inputs, Plücker ideals, invariant-plane status, orientation, five transporter candidates, groupoid, Q/descent, A3 and frame-free carrier.
10. **Fermions:** gauge module, fermionic carrier, Spin(1,3), spin structures, actual chirality, J/γ/D, index and anomalies.
11. **Gates/provenance:** arrow map, STRICT/SPLIT_ALL, historical 10-arrow denominator, common-origin status and every non-derived bridge.
12. **Code/verification:** algebras, registrations, MathTool slices, independent checker, verifier, mutants, Maven, coverage, public delta, bundle and fixpoint.
13. **Task ledger:** all 170 task verdicts with assertion/provenance/evidence IDs; unresolved ADs and next pointer T8401.

**No false progress. No fabricated source law. No hidden queue policy. No reset-rank conflation. No target-shaped P7 assignment. No chirality by orientation. No status inflation.**

END OF UPDATED SESSION 101 PROMPT — T8231–T8400 (EXACTLY 170 TASKS).
