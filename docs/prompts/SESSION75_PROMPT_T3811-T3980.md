# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 75 — 170-TASK STRUCTURAL (ALGEBRAIC) STANDARD-MODEL DERIVATION ON P1, P7, P8, P9

**Focus:** P7 selection nativeness (Whitney interpolation / CCDR saturation); S11 doublet–triplet separation from isotropic-subspace geometry; S9 with a selector background; S8/S2; family mechanisms; S10 with a derived stabiliser and explicitly conditional link variables.

- **Repository:** https://github.com/rakovpublic/algebraphysicsflows
- **Branch:** `ccdr-derivation-audit`
- **Previous session:** Session 74, tasks T3641–T3810
- **Expected input HEAD:** `55cbaaf85eac898826df017572fca6004465364f` (short SHA `55cbaaf`), parent `f2a210e`
- **Previous task pointer:** T3811
- **Session 75 allocation:** T3811–T3980, exactly 170 tasks
- **Paths in scope:** P1, P7, P8, P9; P2–P6 remain frozen
- **Strategy context:** session 2 of 5, `CCDR_structural_SM_5-session_strategy_S74-S78.md`
- **Primary objective:** an algebraic / structural Standard Model derivation, with every assumption, dependency, falsification and unresolved gap explicit.

---

## 0. MISSION AND NON-NEGOTIABLE RULES

This is an implementation and derivation session, not a documentation-only session. The main research targets are P7 S1/S2 nativeness and P7 S11/S9. Preserve mathematical honesty even when the result is negative.

The sequence is binding:

1. Reconcile Session 74, repair provenance and delivery, and commit the exact Session 75 prompt and pre-registration package before evaluating any new selection principle.
2. Complete Block B. **Every Block B ★ task must have a non-OPEN status before writing implementation code for Blocks C–G.** A precise blocker or scoped no-go is a valid non-OPEN outcome; silently omitting a ★ task is not.
3. Complete the S11 core in Block C using the pre-registered sign convention and distinguish a mass ordering from a natural light-doublet mechanism.
4. Complete Blocks D–G in the stated order, keeping native, author-defined and conditional model results separate.
5. Complete Block H regardless of how much of the physics succeeds.

Do not claim that a successful STRUCT result implies a physical Standard Model derivation. Do not promote a result because it matches the comparator.

### 0.1 Scientific status and verdict vocabulary

The baseline remains **SM NOT_DERIVED; STRUCT BLOCKED on all nine paths; N-gates 0/54**, unless new evidence actually changes those results.

Task-record verdicts form this closed enum:

`PROVEN_AND_IMPLEMENTED`, `PROVEN_COMPUTER_ASSISTED`, `PARTIALLY_PROVEN`, `CONDITIONAL`, `NUMERICAL`, `FALSIFIED`, `NO_GO`, `BLOCKED_WITH_EXACT_REASON`, `OPEN`.

- `NO_GO` must include the sub-label `UNDERDETERMINED` or `NO_GO_SCOPED` and its exact scope.
- `CONDITIONAL` must include `CONDITIONAL_ON[...]` with named dependencies.
- `FALSIFIED` must name the exact principle, functional, domain, configuration family and scope tested. Falsifying one principle does not falsify an entire path.
- `UNDERDETERMINED` is valid only after the path's own action / structure has been applied over the stated domain and the remaining non-uniqueness is demonstrated. Lack of implementation or lack of budget is not underdetermination.
- `BLOCKED_WITH_EXACT_REASON` is for a missing input, unavailable artifact, unimplemented prerequisite or resource limit. State the exact missing item and next dependency.
- `OPEN` means not resolved and not adequately tested. A ★ task may not be left OPEN without declaring a session defect.
- Never use `UNKNOWN`.

Keep three status systems separate:

1. **Task verdicts:** the enum above.
2. **STRUCT component statuses:** `NATIVE`, `ORBIT_INVARIANT`, `CONDITIONAL_ON[...]`, `NO_GO`, `OPEN`.
3. **Adoption states:** the extension-register values controlled by the author.

Do not put `NATIVE` or `ORBIT_INVARIANT` into the task-verdict enum. Do not promote an adoption state from a computed result; only the author may change adoption states.

### 0.2 Framework architecture and evidence

The required pipeline is:

`Algebra → concrete builder / registered operations → MathTool → typed flow`.

Extend the existing implementation; do not create a parallel engine, duplicate framework or wrapper-only result. Relevant existing classes and systems include:

- `Session74BlockB`, `Session74Cone`, `Session74Spectral`, `Session74Families`, `Session74P1`, `Session74StructGate`, `Session74TypedGraph`;
- the Session 73 classes and Session 63/68 Whitney-cochain machinery;
- Session 70–72 Jordan classes;
- `ExceptionalJordanPairAlgebra`;
- `CCDRFinitePathAlgebra`;
- `DAOModuleFlow`.

Every **new executable mathematical result** must have a registered `*-75` operation, typed flow, focused test, task record and independent Python check. An administrative or provenance task does not need an artificial mathematical operation; it must instead have a reproducible artifact/check and a record. Do not create dummy operations merely to satisfy a checklist.

No hardcoded Standard Model matrices, representation multiplicities, coupling constants, masses, hypercharges or target spectra. The comparator is read only by the designated gate-comparator method. Mutation tests must demonstrate that comparator access outside that method is detected.

Witnesses must be generated from the native path data and definitions, not copied from expected Standard Model content. Independent Python checks must reconstruct the mathematical result from declared inputs; they must not merely parse Java's answer and repeat it.

### 0.3 Path independence and shared results

- P1 and P7 interact only through `MAP.CDT_dynamics → P7`.
- Shared results enter a path only through `MAP.SHARED → Pk` nodes.
- P1 and exceptional Jordan-pair content are identified only through a proved bridge in Block G.
- P7, P8 and P9 count as separate evidence only when their own path data enters the gate inputs: cone constraint, interpolation, fermionic carrier, selector data and/or links.
- A P7 theorem transferred to P8/P9 is not native evidence for those paths. Each receiving path must satisfy the stated MAP contract and its own prerequisites.
- A common algebraic statement may be recorded as SHARED, but it must not bypass the path-specific witness requirement.

### 0.4 CCDR hard core

The hard core is **local asynchronous dimensional reduction, one dimension at a time**, with saturation limit `χ_D^sat → 1`. Do not replace it with time crystals, oscillating crystallisation, a global synchronous collapse or an unspecified simultaneous reduction. No extension changes the hard core.

The implication `χ_D^sat → 1 ⇒ local rank-one purity` is **not an axiom** in this session. It is the proposition tested in T3828–T3829. A limiting scalar or saturation parameter does not by itself establish purity unless the repository defines a normalized state space, a purity functional and a theorem connecting them.

### 0.5 Geometric hypotheses

Hypersphere geometry, compactification, parent dimension and any ambient dimension above the observed three spatial dimensions remain hypotheses or symbolic parameters. `3→2` is a conjectural target, not an established dimensional history. Do not insert a parent dimension, compactification pattern or chirality-producing dimension into a proof as a hidden assumption.

The `SpatialDimensionBridge` contract binds the “three lines” family route. Three lines must not be reinterpreted as three families unless the complete bridge proves a chiral, anomaly-free, `g″`-commuting multiplicity of exactly three.

### 0.6 Extension register v10 and authoritative author decisions

Carry the following state exactly; no other state changes are authorized in Session 75:

- `X1a = PROVISIONAL`.
- `X3 = PROVISIONAL` with the symbolic condition `α > 7/12`; do not choose a phase or trajectory.
- `X4 = ADOPTED`.
- `NATIVE_RESOLUTION`: `X11`, `X15`, `X19`.
- `NONE`: every other extension unless already explicitly named above, including `X22.Pk`, `X23b.Pk`, `X24.P1` and new `X25`.
- `X23a.P7 = AUTHOR_DEFINITION` under AD-2 below, **not NATIVE by adoption**. T3826 must determine whether the repository had already implemented this definition. If not, preserve the `AUTHOR_DEFINITION` provenance and make dependent claims conditional.

The following is the **single canonical author-decision table**. It replaces all older or duplicated AD tables. Do not append a contradictory second copy.

| ID | Author decision, binding | Required treatment |
|---|---|---|
| AD-1 | No assumption that `χ_D^sat → 1` means local rank-one purity at vertices or simplex interiors. | Attempt a theorem from the repository's saturation definition in T3828–T3829. A failed implication remains failed; do not redefine saturation to force purity. |
| AD-2 | YES: the intended P7 bosonic selector is a Whitney 0-cochain with canonical affine / barycentric extension. | Verify historical implementation and provenance in T3826–T3827. If already implemented, it may be NATIVE. If introduced now, it remains `AUTHOR_DEFINITION` and downstream results are conditional on that new definition. Do not retrospectively call it native. |
| AD-3 | Scenario A is the binding S11 gate: a native mechanism protecting a light doublet is required. Scenario B (native sign + doublet-below-triplet ordering + selection-scale gap) is an intermediate result only. | Keep A binding; report B separately. A tuned near-zero doublet without a native protection mechanism does not satisfy A. |
| AD-4 | `φ ∈ A0`: `X25 = NONE` initially. | First test whether a native, independent A0-valued bosonic field follows from P7 data. A0 being a representation space is not itself a field. If not, report `CONDITIONAL_ON[X25]`. |
| AD-5 | No adoption of X17 in the native baseline. | Evaluate minimal X17 as a conditional model with an independently assumed link/connection sector and the structure group derived from the point-and-line stabiliser. Do not insert the group by hand. |
| AD-6 | Continue the native family search; do not adopt a three-copy P7 construction. | Test candidate routes and list minimal declared routes without selecting one as native. |
| AD-7 | Partial consolidation only, as specified here. | Apply the exact state/metadata changes below; do not treat all suggested changes as approved conventions. |

AD-7 exact treatment:

- `X13`: a coordinate / gauge representative within the proven transitive `G₂` orbit is a convention if all claimed observables are orbit-invariant. This does not claim that dynamics selected a particular unit.
- `X10`: a representative convention within an already proven single orbit is permitted. Native frame selection remains open as `X10-SEL`. A representative convention does not prove native selection.
- `X8`: historical alias / topological-index sub-problem under `X16.P1`; preserve its provenance and do not erase the family-index question.
- `X9`: frozen for this session's structural scope, retained as a compactification-consistency requirement.
- `Y1`: frozen for this session's structural scope, retained for physical N5 / flavour analysis.
- `X1b`: keep coupling variables symbolic; choose no phase or critical trajectory.
- `X7b`: remains `NONE`. `σ ≠ 0` is physical B−L breaking, not a sign convention. A possible sign exchange `c=+1 ↔ c=−1` under a symmetry is a separate convention question and must not be conflated with `σ=0` versus `σ≠0`.
- `X2`: not adopted. Compare `M0`, `M1`, `G1` symbolically; select none. If metadata is needed, use `SYMBOLIC_UNSELECTED`, not an adoption state.

### 0.7 STRUCT gate: unchanged definition, with explicit promotion safeguards

The STRUCT gate remains S1–S11 as defined in Sessions 71–73, with native witnesses and path-specific inputs. The component statuses are `NATIVE`, `ORBIT_INVARIANT`, `CONDITIONAL_ON[...]`, `NO_GO`, `OPEN`.

- `STRUCTURAL_SM_DERIVED(Pk)` may be claimed only if **all S1–S11** are `NATIVE` or `ORBIT_INVARIANT` for the same path, every relevant selection is pre-registered in a strict ancestor commit, the statistics separation is valid, there are no unexplained exotics and all path-specific dependencies are satisfied.
- A Lie-algebra stabiliser match does not establish the global gauge group or global form.
- S1 (gauge Lie algebra / stabiliser) and S2 (global group form / faithful quotient) are separate. Proving the point-plus-line stabiliser does not automatically prove S2.
- In particular, S2 requires a group-level calculation: connected and disconnected components, action on the actual carriers, faithful kernel and the exact central quotient. The Z6 check in T3905–T3906 is a prerequisite for any S2 promotion that depends on it.
- Gate-definition questions are labelled scenarios only; they do not alter the binding gate definition.
- The implication `(X22.P7 ∧ X23a.P7 ∧ X23b.P7) ⇒ X14.P7 content` may be recorded as a structural implication if proved. It does not, by itself, promote S1 or S2.

### 0.8 Pre-registration, ancestry and delivery protocol — binding

Use a **single pre-registration commit followed by a results commit**. This is the two-phase protocol; the pre-registration commit also contains the verbatim prompt so the prompt is an ancestor of every result.

**Pre-registration commit (`S75-PREREG`):**

- It is the first Session 75 commit on top of `55cbaaf`.
- It contains the verbatim prompt at `docs/prompts/SESSION75_PROMPT_T3811-T3980.md`, `docs/audit/AUTHOR_DECISIONS_S75.json`, the principle definition files and the immutable pre-registration ledger. It contains no result data, competing-configuration evaluations, computed signs, spectra, verdicts or implementation results.
- It must include exact pre-registrations for `PR-DT-5`, `PR-DT-6` and `PR-SH-3` before their computations. The texts are specified in T3853, T3857 and T3882; include them in the pre-registration package at the start. T3840 later verifies the hash and ancestry; it does not create a late pre-registration.
- Preserve the Session 74 ancestor pre-registration hash for `PR-P7-LIN` (`6b86938484a73d922b9c0706b05b9c4e5aeb74913026f496e2de0aa9eddd3b22` in the Session 74 ledger). Do not rewrite that historical registration or substitute a new hash for it. If the Session 74 ledger cannot be recovered, report the provenance blocker; do not fabricate the old hash.
- The ledger specifies, before evaluation: hypotheses, null alternatives, exact domain, sign conventions, observables, finite configurations, extension/refinement tests, stopping rules and falsification criteria.
- No competing configuration may be evaluated before this commit exists. If a relevant calculation has already been run, mark the result exploratory and do not call it pre-registered evidence.

**Results commit (`S75-RESULTS`):** all code, computation, evidence, records, graphs, reports and verification outputs. Every selection result references the hash of the pre-registration commit (or the strict ancestor Session 74 pre-registration for PR-P7-LIN).

**Delivery:**

- Restore the Session 74 bundle/history and audit evidence if available. Do not claim history is preserved after a squash.
- The primary delivery is `session75.bundle`, created from the exact Session 74 input base through the Session 75 result commit. The bundle must retain the pre-registration commit as an ancestor.
- The fallback ZIP must contain the complete source and documentation tree, including previously untracked deliverables. Do not include `pax_global_header` or other accidental archive metadata files.
- Before packaging, require `git status --porcelain` to be empty. Verify that every path named by a report exists in the committed tree and bundle/ZIP.
- The author imports the bundle with `git fetch session75.bundle HEAD:session75` (adjust only if the bundle's exact advertised ref requires it). Do not use a squash import when the pre-registration ancestry is required.
- Verifier behavior after a squash must be `ANCESTRY_UNVERIFIABLE_AFTER_SQUASH`, not a false pass.

### 0.9 Signs, relations and constraints — not magnitudes

Structural claims may use signs, algebraic relations, incidence, rank and cone constraints. Magnitudes, numerical fits or comparator values never enter STRUCT as native evidence.

A constraint is native only if it follows from the path's actual definitions and operations. If the path needs a new definition or principle, record it as an author item or conditional extension. This applies to `PR-SEQ`, the P7 line-in-cone principle and any proposed selector dynamics. Record provenance in the pre-registration ledger.

### 0.10 Statistics and carrier separation — binding

Every carrier and operator receives an explicit statistics tag:

- **Bosonic:** selector fields, Higgs fields, scalar fields, link variables and gauge connections.
- **Fermionic:** matter carrier `H_F`, including the Kähler–Dirac fermionic sector.

A finite fermionic Dirac operator acts on `H_F`. A bosonic scalar field is not automatically an inner fluctuation of that operator. The Session 74 baseline is `D_F = 0`; do not call an independent scalar a fluctuation of zero `D_F`.

A Yukawa interaction is a boson–fermion–fermion coupling. It is not a scalar mass term merely because it contains a fermion bilinear. A fermion mass arises only after an allowed bosonic background / vev and an actual Yukawa map are established.

Any calculation that mixes bosonic and fermionic carriers as though they were one representation is at most `SCOPED[statistics-inconsistent]` and must not feed STRUCT.

### 0.11 Orbit invariance and Michel analysis

`ORBIT_INVARIANT` requires all three:

1. a single established orbit for the relevant action;
2. equivariant invariants under the full action;
3. a native orbit-type or relation selection (not merely choosing a representative).

Record `MICHEL_CRITICAL`, `ORBIT_INVARIANT` and `NATIVELY_SELECTED` separately. A representative chosen by convention does not count as dynamical or native selection.

### 0.12 Resource limits, priority and path budget

**Verification budget (binding):**

- One clean offline compile, performed after implementation is complete and recorded.
- One focused Maven invocation, performed after the compile, including `Session75CriticalDerivationTest` and the critical Session 74, 73, 72 and 71 tests plus catalogue checks. Target under 10 minutes. Do not edit source between the compile and this invocation.
- `Session75CriticalDerivationTest` itself should finish in under 3 minutes within that one invocation.
- One run of `tools/session75/verify_session75.py` after all deliverables are present.
- P1 stack only if a P1 entry actually changes, at most 30 minutes. P1 is otherwise kept minimal.
- Full suites: `NOT_RUN_RESOURCE_LIMIT`.
- CI: `CI_NOT_RUN — Co-Scientist cannot launch CI in this session.` Never fabricate CI results.

T3815 must inspect and validate the already recorded Session 74 baseline logs/hashes; it must **not** consume a second clean compile or focused Maven run. If the baseline evidence is missing, record that exact blocker and use the final Session 75 run for the one permitted execution.

**Priority:**

1. Block A, including delivery repair and gate rewiring.
2. Block B, gated; complete every ★ task to a non-OPEN status before writing code for Blocks C–G.
3. Block C, with the pre-registered sign convention and the binding natural-protection criterion.
4. Block D (S9), then Block E (S8/S2/exotics).
5. Block F (families; Session 74 BLOCKED items first).
6. Block G (S10 with derived group, P8/P9 corroboration, P1 minimal).
7. Block H, always.

**Path-attribution budget:** count each task once by its primary path tag, not by every path it mentions. The allocation below is binding:

- P7-primary: at least 102/170 tasks (≥60%). The principal P7 research tasks are T3826–T3845, T3851–T3880, T3881–T3920, T3921–T3940 and T3941–T3949/T3960–T3963.
- P8/P9-primary combined: no more than 25/170 tasks (≤15%); only their specifically identified corroboration tasks are counted.
- P1-primary: no more than 17/170 tasks (≤10%); only T3956–T3957 are P1-primary in this allocation.
- The remaining tasks are cross-path governance, delivery, reporting or verification tasks. A cross-path task must not be relabelled P7 solely to inflate the P7 share.

Do not invent tasks. Every T3811–T3980 task appears exactly once. A task that cannot be executed retains its prompt title and receives an exact status and reason. Budget deferrals require timing / resource evidence.

### 0.13 Author decision artifact

Commit the canonical AD-1–AD-7 table from §0.6, without the stale contradictory version, as `docs/audit/AUTHOR_DECISIONS_S75.json`. Every dependent task records the AD branch it executes. The JSON must state that AD-2 is an intended author definition, not a retroactive proof of nativeness.

---

## 1. BASELINE — RECONCILE BEFORE WORK

### 1.1 Session 74 baseline at `55cbaaf`

Session 74 current result:

- Records: PAI 64, PCA 48, OPEN 23, NO_GO 16, PARTIAL 9, BLOCKED 7, CONDITIONAL 3.
- Catalogue: 4202 operations / 144 builders.
- STRUCT blocked on all nine paths; N-gates 0/54.
- No three-family claim.

**Session 74 Block B:**

- W-valued Kähler–Dirac `K_W` is self-adjoint, odd and k-equivariant. Its computed kernel is two W copies on the tested complexes; that count is tied to Betti data and is **not** the Kähler–Dirac taste count. Its index is zero on the tested cases.
- Regge tangent holonomy is `SO(1,1)` with rapidity proportional to the coordination defect on the tested triangulations.
- Reduction-residual edge transforms are functions of vertex data; they are not independent link variables.
- No canonical `g″` edge transport / internal connection was established.
- CFS holonomy lies in the commutant on the tested finite models.

**Line in cone:**

- The rank-one cone is the pure-spinor cone in the repository conventions.
- The point-plus-projective-decomposable-line stabiliser result was proved/computer-checked within the stated algebraic scope.
- `PR-P7-LIN` is `CONDITIONAL_ON[X22.P7, X23a.P7, X23b.P7]`. On tested `[3,2]` configurations, the conditional selection gave 7 identical + 20 colinear and 0 orthogonal relations. Geodesic interpolation admits all relation types; it does not select the line relation.
- P8 has no native interpolation on the tested construction.
- P9 minimisers were mixed for N≤6; no native line condition was established.
- Three distinct projective lines reduce the stabiliser further (reported stabiliser dimension 5 in the tested setup).
- `PR-SEQ` remains posited, not native.

**Spectral / Higgs baseline:**

- `H_F = W ⊕ W̄`, KO 6.
- No cubic invariant in the tested representation.
- Native `D_F = 0`; the Higgs is not an inner fluctuation. `φ` remains an independent bosonic parameter/field candidate, not yet a native field construction.
- The previous `μ² < 0` result for `f₂ > 0` is domain-specific and must not be transferred without checking the selector background and expansion domain.
- Doublet and real-triplet contributions tied at 4th and 6th order in the prior background-free setup.
- The joint Peirce eigenvalues were reported as H `(0, 1/2)`, H̃ `(1/2, 0)`, T `(0, 0)`, T̃ `(1/2, 1/2)`.
- Coefficient freedom allowed multiple spectra in the earlier unconstrained model.
- Both `QQT` and `QLT̃` couplings were present in the earlier Yukawa analysis; do not infer their suppression without new masses and couplings.

**Other Session 74 results:**

- No native chiral family source was found.
- Trinification, triality and the E8 Lorentz/branching/Jacobi work remained blocked by budget or incomplete implementation.
- P1 bridge over `Q(i, √3)` removed the norm obstruction but retained the Higgs-content obstruction; no MAP was established.

**Session 74 reported verification:** clean compile exit 0 (20.6 s); focused Maven 26/26 (118.6 s); P1 stack 321 s; verifier 12/12. Full suites not run; CI not run. External audit independently reproduced clean compile exit 0 (85.6 s) and focused Maven 26/26 (113 s), but the uploaded tree's verifier scored 5/11 because required audit files/history were missing. Treat these as distinct environments/results; do not merge or overstate them.

### 1.2 External audit of Session 74 — binding issues

- **H1 — delivery loss:** the uploaded tree omitted Session 74 `docs/audit/TASK3641_PLUS_*` files, `docs/audit/evidence/session74/`, pre-registration ledger, typed graph, statistics audit, `.gitattributes` and history. `pax_global_header` had been tracked again. The bundle had not been used.
- **H2 — task-ID fidelity:** the verbatim Session 74 prompt was not stored; record titles were paraphrases. Nativeness tasks corresponding to X22/X23 were not executed; 13 P1 tasks were invented and left OPEN.
- **H3 — gate double-counting:** X14 content is implied by X22 + X23a + X23b where the proved implication applies; X10 can be orbit metadata only if single-orbit and equivariance conditions hold.
- **H4 — P7 nativeness unresolved:** Whitney 0-forms are affine, but that generic fact does not prove the existing P7 selector uses the Whitney extension. X22/X23b may follow from saturation interpreted as purity, but the implication is not yet proved.
- **H5 — selector/Higgs:** the selector pair on the line has `q(e1,e2)=0` in the reported setup; therefore no selector-induced A0 bilinear / Higgs expectation value follows by the earlier argument.
- **H6 — isotropic geometry:** with `T=L1∩L2`, `T̄` in neither isotropic space, H̃ in L1 only and H in L2 only, `(P1−P2)^2` was reported as 1/4 on doublets and 0 on both triplets. Re-derive in repository conventions; do not import a sign for the coefficient.
- **H7 — S9 orientation:** the earlier orientation tie was computed without the selector background.
- **H8 — tastes:** the Kähler–Dirac zero-mode count is not the taste count. Four tastes / a 2+2 residual split were the audit's expected correction; Session 75 must re-derive the taste representation rather than assume the expected answer.
- **H9 — S10:** four scoped NO_GOs make minimal X17 a conditional link model with a group derived from the stabiliser; they do not make the connection native.
- **H10 — P1:** stop expanding P1. Keep only the declared dynamics-substrate role unless a P1 entry changes legitimately.

### 1.3 Files and sources to inspect

Read / recover where available:

- `SESSION74_REPORT_T3641_PLUS.md`, `SESSION74_HANDOFF.md`, `TASK3641_PLUS_TASK_RECORDS.json`;
- all Session 74 `docs/audit/` files and `docs/audit/evidence/session74/`;
- Session 74 pre-registration ledger and typed graph;
- `Session74BlockB.java`, `Session74Cone.java`, `Session74Spectral.java`, `Session74Families.java`, `Session74StructGate.java`;
- Session 63/68 Whitney-cochain sources and typed operations;
- `tools/session74/*`, especially `verify_session74.py` and `write_session74.py` if present;
- external `Session74_audit.md` if present.

The live Session 74 report and handoff are available on the branch, but the external audit reported the original audit bundle / prompt as missing. Do not assume the other files exist merely because a report names them.

### 1.4 Block map — 170 tasks

| Block | Tasks | Count | Primary content |
|---|---:|---:|---|
| A | T3811–T3825 | 15 | Preflight, delivery repair, verbatim prompt/task fidelity, gate rewiring, author inputs, register v10 |
| B | T3826–T3850 | 25 | GATED P7 nativeness of X22/X23a/X23b, every-edge / triangle / star theorems, q-pair lemma, P7 STRUCT |
| C | T3851–T3880 | 30 | GATED S11 isotropic decomposition, separator, sign κ, ordering/gap, pseudo-Goldstone, proton |
| D | T3881–T3900 | 20 | S9 bosonic φ, selector-background orientation, μ² / kinetic / domain / EWSB |
| E | T3901–T3920 | 20 | S8 Yukawa, S2 global form, Majorana, exotics |
| F | T3921–T3940 | 20 | Kähler–Dirac taste/chirality, rank-3, E8, trinification, triality, family routes |
| G | T3941–T3965 | 25 | S10 conditional links with derived group, P8/P9 corroboration, P1 minimal |
| H | T3966–T3980 | 15 | STRUCT and N-gates, records, verification, delivery |

---

## 2. BLOCK A — TASKS T3811–T3825 — PREFLIGHT, DELIVERY REPAIR, TASK-ID FIDELITY, GATE REWIRING, AUTHOR INPUTS, REGISTER v10

**T3811. Inspect the live repository and create the Session 75 pre-registration commit.** Confirm HEAD `55cbaaf` with parent `f2a210e`, branch cleanliness, author metadata and that T3811–T3980 are unused. Store this complete prompt verbatim at `docs/prompts/SESSION75_PROMPT_T3811-T3980.md`. Include the canonical AD JSON, principle definitions and empty pre-registration ledger in the `S75-PREREG` commit; include no computed results. Record the exact commit and tree hashes. If HEAD differs, stop and reconcile ancestry before editing.

**T3812. Restore Session 74 provenance and delivery artifacts.** If `session74.bundle`, the original Session 74 sandbox or an equivalent exact source is available, recover `docs/audit/TASK3641_PLUS_*`, `docs/audit/evidence/session74/`, pre-registration ledger, typed graph, statistics audit, `.gitattributes`, executable modes and history. If exact recovery is impossible, regenerate only from the committed Session 74 operations / source and label each regenerated artifact `REGENERATED_S75`; record input hashes, differences and unavailable originals. Never claim regenerated files are the historical originals. Re-run the Session 74 verifier only if its complete required inputs have been restored; otherwise record the exact missing inputs and do not report a historical 12/12 result.

**T3813. Repair repository hygiene and archive integrity.** Remove any tracked `pax_global_header` (`git rm --cached` where appropriate), restore `.gitattributes` and executable file modes, install the repository hook, and add a verifier assertion that no pax header or unintended archive metadata is tracked or packaged. Confirm the bundle/ZIP contains the required files.

**T3814. Enforce task-ID and title fidelity without inventing historical data.** For Session 75, every task record title must equal the first sentence of the corresponding task in the committed prompt verbatim. Add a verifier that compares them. Attempt to recover the original Session 74 prompt from history, bundle or source artifacts and reconstruct the Session 74 prompt-to-record map only from exact evidence. If the original prompt cannot be recovered, mark the historical mapping `BLOCKED_WITH_EXACT_REASON`; do not invent a reconstructed prompt, paraphrase it as verbatim or fabricate the 13 P1 tasks. List all identifiable Session 74 prompt tasks not executed, with provenance.

**T3815. Validate the Session 74 baseline without consuming the Session 75 verification budget.** Check the recorded Session 74 compile, Maven, P1-stack and verifier logs against available source / commit hashes and the external audit. Do not run another clean compile or focused Maven baseline. Report separately: original Session 74 self-reported verification, external audit reproduction and uploaded-tree verifier result. If logs or source hashes are missing, report the precise gap.

**T3816. Rewire the STRUCT graph without double-counting implied content.** Add the implication edge `(X22.P7 ∧ X23a.P7 ∧ X23b.P7) ⇒ X14.P7 content` only to the extent proved by the Session 74 line-in-cone theorem and rechecked in Session 75. Mark X10 as representative/orbit metadata only where a single orbit and equivariant invariants are demonstrated. Do not mark native frame selection. Recompute the Session 74 / current STRUCT tables and report every change and its proof dependency.

**T3817. Commit the canonical AD-1–AD-7 inputs.** Write `docs/audit/AUTHOR_DECISIONS_S75.json` from §0.6 and §0.13 exactly. Remove the stale contradictory AD table from all generated artifacts. Every dependent task must identify the AD branch it uses. Verify AD-2 explicitly distinguishes author definition from pre-existing native provenance.

**T3818. Create extension register v10.** Carry the adoption states exactly as specified in §0.6; add X25 for a possible independent bosonic Higgs carrier in A0 with adoption NONE; record X23a.P7 as AUTHOR_DEFINITION pending provenance; do not upgrade X22 or X23b. Preserve `SYMBOLIC_UNSELECTED` metadata for X2 comparisons without adopting a measure.

**T3819. Apply the AD-7 consolidation exactly.** Record X13 representative convention; X10 representative convention plus open X10-SEL; X8 alias/subproblem under X16.P1; X9 and Y1 frozen for this scope but retained as requirements; X1b symbolic; X7b physical B−L breaking and NONE; X2 symbolic comparison with no selection. Update gate repair-set logic without changing author adoption states.

**T3820. Create Decision Packet v8.** Include the binding AD inputs and computed consequences only after computation: X22/X23a/X23b nativeness, X25 status, S11 scenario A/B, X17-min conditional model, X16.P7 family routes, X10-SEL and X7b. Clearly separate author decisions, native results and conditional branches.

**T3821. Add Session75CriticalDerivationTest.** Implement fast exact checks for every new mathematical operation; the test class must finish in under 3 minutes. Do not launch an extra Maven invocation. Include this test in the single final focused Maven run.

**T3822. Write the Session 75 baseline artifact.** Create `docs/audit/TASK3811_PLUS_BASELINE.json` with input HEAD, parent, source hashes, Session 74 counts, H1–H10 audit outcomes, recovered versus regenerated files, gate-rewiring diff, AD hash and verification-budget plan.

**T3823. Implement the Session 75 verifier scaffold.** Create `tools/session75/verify_session75.py`. It must check ancestry, presence of every report-named file, prompt/task title fidelity, evidence references, comparator isolation, statistics tags, path tags, adoption-state immutability, pre-registration hashes, graph consistency and archive hygiene. Missing inputs must produce a structured FAIL / exact blocker, never an uncaught crash or a false pass. Run it only once after final deliverables are complete.

**T3824. Enforce the path-attribution budget.** Tag every task by one primary path or `CROSS_PATH` and generate the count report required by §0.12: P7 at least 102/170; P8/P9 combined no more than 25/170; P1 no more than 17/170. Count each task exactly once. Do not game the count by assigning cross-path governance tasks to P7.

**T3825. Publish the Block A summary.** State the verified input commit, pre-registration commit, recovered/regenerated artifacts, title-fidelity outcome, graph-rewiring diff, AD decisions, register version, path-budget check and exact remaining delivery blockers.

---

## 3. BLOCK B — TASKS T3826–T3850 — GATED: NATIVENESS OF P7 SELECTION ASSUMPTIONS

★ Tasks T3826–T3830 must each reach a non-OPEN verdict before any implementation code for Blocks C–G is written. A precise `BLOCKED_WITH_EXACT_REASON`, `FALSIFIED` or scoped `NO_GO` is non-OPEN. A mere plan is not.

**T3826. ★ Determine X23a.P7 provenance and nativeness.** Locate Session 63/68 Whitney-cochain classes, registered operations and typed flows. Trace the actual P7 selector definition from Session 70 rank-one labels on CDT vertices and the Session 73 bosonic carrier into simplex data. Decide whether the existing repository already makes it a Whitney 0-cochain with canonical affine/barycentric extension. If yes, provide the exact code and mathematical provenance and classify the result NATIVE. If no, classify the intended AD-2 construction as AUTHOR_DEFINITION, implement it only as an explicitly declared new definition/operation, and list every earlier result whose inputs or interpretation change. Do not retrospectively promote it to NATIVE.

**T3827. ★ Distinguish affine Whitney extension from geodesic / orbit-manifold interpolation.** Enumerate the native P7 operations acting on selector data (Kähler–Dirac operator, Whitney wedge, coboundary, Hodge star and all relevant builder operations). For each, prove which extension it uses. Test whether any native operation evaluates a geodesic or orbit-manifold interpolation. Generic facts about Whitney 0-forms are insufficient unless the P7 selector is shown to use them. A mixed implementation makes X23a non-native or conditional, with the exact operation and scope stated.

**T3828. ★ Test whether CCDR saturation implies rank-one purity.** Formalise the repository's exact definition of `χ_D^sat`, its state space, normalization, local variables and limiting procedure. Test the proposed equivalence `χ_D^sat → 1 ⇔ local Jordan-pair state is rank-one/pure` using no assumption beyond the existing definition (AD-1). Prove it or produce an exact counterexample / missing condition. Separate a scalar saturation limit from a purity functional; do not define a new purity functional merely to make the equivalence true. Report vertex and non-vertex cases separately.

**T3829. ★ Test X23b.P7 purity and cone admissibility throughout simplices.** Determine whether the actual saturation/purity result holds at every point of every simplex interior, not just at vertices. Establish whether affine interpolation preserves the rank-one cone between admissible endpoints; purity at vertices does not automatically imply purity along an affine segment because the cone is nonlinear. Prove the required implication or give the exact gap and a counterexample. Classify X23b as native, author-defined/conditional or scoped no-go accordingly.

**T3830. ★ Prove or refute the every-edge theorem.** Under the explicitly stated premises X22 + X23a + X23b, test whether every edge is identical or colinear-decomposable and whether orthogonal or rank-four edges are excluded. Derive the result from the exact line-in-cone criterion; do not assume the theorem from finite examples. Enumerate `[3,2]`, `[3,3]` and `[4,3]` as independent cross-checks and compare every exception with the theorem's exact domain.

**T3831. Classify admissible triangles.** Determine whether every admissible 2-simplex is a cone plane or a degenerate (identical/colinear) configuration. Prove the classification or give counterexamples, and calculate the induced vertex stabilisers in each case.

**T3832. Classify vertex-star consistency without assuming the answer.** Test the proposed statement that `g″` survives at a vertex if and only if every incident non-identical edge carries the same projective line. Compute stabiliser intersections for every admissible star class, including repeated, two-line and three-or-more-line configurations. Search explicitly for counterexamples. Decide whether the surviving group is `g″`, a subgroup, a normaliser or a larger group; do not pre-state an equivalence as a fact.

**T3833. Classify global configurations and stabilisers.** On `[3,3]` and `[4,3]`, count configurations whose vertex stars satisfy the proven local criterion, compute their orbits and the global stabiliser, and state whether local `g″` stabilisers glue to one global group or only to a groupoid/conjugacy class.

**T3834. Test refinement invariance.** Under barycentric subdivision and the actual affine Whitney map, test whether the admissible-relation set, vertex-star stabilisers and global selection are preserved. Prove exact invariance or give a minimal counterexample. Do not assume that subdivision preserves a nonlinear cone constraint.

**T3835. Test the CCDR one-dimension-at-a-time edge-selection claim.** Determine whether the local asynchronous reduction rule selects exactly one active edge per vertex and whether the edge's projective line equals the vertex's selected line. Identify all uniqueness assumptions and derive them from the existing reduction operation; if one reduction direction can touch several edges or none, report it.

**T3836. Prove the selector-pair quadratic lemma with the correct polarisation.** Define whether `q` is quadratic, Hermitian or bilinear in the repository convention. Derive the polar form from the exact identity `q(e1+t e2)` for the required scalar domain and prove or refute `q(e1,e2)=0` on the line. Independently compute `q(e1,f1)` for the orthogonal pair and show whether it is nonzero. State only the consequence supported by the calculation: no selector-induced A0 bilinear / vev follows from the line pair if the lemma is established.

**T3837. Prove the isotropic-subspace correspondence in repository conventions.** Establish the map from pure `e` to maximal isotropic `L_e ⊂ A0⊗C`. Prove or refute `line in the cone ⇔ dim(L1∩L2)=3`, identify the base field and complexification, and give explicit bases for L1 and L2 associated with the native e1 and e2. Record conventions needed by Block C.

**T3838. Test X20.P7 statistics separation.** Determine whether the bosonic selector carrier and fermionic W-valued Kähler–Dirac forms are genuinely distinct native carriers with compatible actions and couplings. Do not infer that the selector is bosonic merely because it is represented by a vector in A0. Give the actual construction or exact missing field/representation map.

**T3839. Test PL versus smooth dependence.** Revisit the Session 74 smooth-gradient counterexample (T3694, qRank 8). Prove whether the selection depends essentially on PL/affine simplicial structure, or whether a smooth formulation exists. State whether that conclusion is native to P7 or conditional on AD-2.

**T3840. Verify the pre-registration of Block C and D principles.** Check that `PR-DT-5`, `PR-DT-6` and `PR-SH-3` were included in the S75-PREREG commit before any corresponding calculation, that their exact texts and null alternatives are immutable, and that the ledger hash is a strict ancestor of the result commit. This task performs verification only; do not create a late registration or change a principle after seeing its result.

**T3841. Independently cross-check the Block B mathematics in Python.** Reconstruct the every-edge theorem, triangle classes, vertex-star stabilisers, refinement tests, q-pair polarisation and `dim(L1∩L2)=3` from explicit algebraic inputs. Python must be independent of Java outputs. Record exact field and arithmetic domain.

**T3842. Issue separate verdicts for X22.P7, X23a.P7, X23b.P7 and X20.P7.** Use only the closed task-verdict enum plus required sublabels. For each extension, state NATIVE, AUTHOR_DEFINITION / `CONDITIONAL_ON[...]`, `NO_GO_SCOPED`, FALSIFIED or BLOCKED at the STRUCT layer as appropriate; include proof reference, path data and AD branch. Do not silently equate AUTHOR_DEFINITION with NATIVE.

**T3843. Re-evaluate P7 STRUCT S1–S5, S7 and S8 after Block B.** Use the rewired graph and exact nativeness verdicts. Keep Lie algebra, global form, statistics, selection and family prerequisites distinct.

**T3844. Apply the conditional P7 S1/S2 promotion test.** If X22, X23a and X23b are all native, test S1 only after the full point-plus-line stabiliser, vertex-star gluing, statistics and native selection requirements pass. Test S2 separately: require the global group, connected/component group, faithful action and central quotient proof (including T3905–T3906 where applicable). The three X assumptions alone never certify both S1 and S2. Run gate mutation tests for each promoted component.

**T3845. If any of X22/X23a/X23b is not native, state the minimal conditional repair.** Identify the smallest author-defined premise set that makes P7 S1/S2 conditional, preserve the AUTHOR_DEFINITION provenance and show that no target-shaped extension has been added. Keep the native baseline unchanged.

**T3846. State the P8 consequence of the interpolation test.** Revisit Session 74 T3697 and establish why P8 lacks a native counterpart of X23a in the existing path definition. State the exact extra structure it would need, without adding it as an adoption or claiming P7 evidence transfers automatically.

**T3847. State the P9 consequence of the line-condition test.** Revisit the CFS kernel result mixed for N≤6 (Session 74 T3696/T3789). Determine the exact missing constraint or carrier feature. Do not invent a causal-compatibility condition unless it follows from P9's own path structure; any candidate remains a labelled, pre-registered conditional principle.

**T3848. Update the typed graph with Block B results.** Include native-selection nodes, author-definition nodes, implication edges, statistics tags, proof dependencies and path-specific MAP edges. Regenerate the graph from Java source data, not hand-edited JSON.

**T3849. Record timing and resource use for every ★ task.** Separate computation time, implementation time and unavailable prerequisites. A budget deferral requires actual timing/resource evidence.

**T3850. Publish the Block B gated summary.** List all ★ verdicts first. Any ★ task left OPEN is a session defect and must be reported before the scientific summary. Explicitly state which Block C–G work is now permitted.

---

## 4. BLOCK C — TASKS T3851–T3880 — GATED S11 CORE: DOUBLET–TRIPLET SEPARATION FROM ISOTROPIC-SUBSPACE GEOMETRY

The Block C calculations may begin only after all Block B ★ tasks are non-OPEN and the Block C/D principles have a valid pre-registration ancestor. The sign convention below is binding and must not be changed after inspecting results.

**S11 sign convention — binding:** Define

`S := (P1 − P2)^2`.

Re-derive the reported spectrum in repository conventions. If the spectrum is confirmed as `S=1/4` on H⊕H̃ and `S=0` on T⊕T̃, define the **portal contribution** to the quadratic mass operator as

`M²_portal := −κ S`.

With this convention,

`Δ_portal := m²_D − m²_T = −κ/4`.

Thus **κ > 0 lowers the doublet portal contribution relative to the triplet**. If the repository's actual action yields the opposite sign, report the contradiction; do not reverse the definition of κ. The total mass operator may contain other independently derived operators. Their contributions must be displayed separately; κ alone proves total doublet-below-triplet ordering only if those other terms do not reverse it. If `P1`, `P2` or `S` are normalized differently in the repository, derive the rescaling explicitly and update the spectrum before computing κ; do not silently reuse 1/4.

**T3851. ★ Decompose A0⊗C relative to the two maximal isotropic spaces.** Given and independently verify `dim(L1∩L2)=3`, derive `T=L1∩L2` in both isotropic spaces, identify T̄ and prove whether it lies in neither, and identify H̃⊂L1 only and H⊂L2 only. Match each subspace to the actual `g″` isotypic components and Session 74 joint Peirce eigenvalues (T3733). Give explicit bases and dimensions; report convention mismatches.

**T3852. ★ Prove the separator algebra.** Compute the action of `(P1−P2)^2` on every subspace and prove or refute eigenvalue 1/4 on H⊕H̃ and 0 on T⊕T̃. Compare `(P1+P2)^2`, `P1P2` and all swap-symmetric quadratic operators generated by P1 and P2. Classify the full algebra of such operators modulo repository identities and give its spectrum on each sector. Do not rely only on selected vectors.

**T3853. ★ Compute the pre-registered PR-DT-5 portal from the actual action.** Principle: “S11 portal ordering is controlled by the coefficient κ of `−(P1−P2)^2` in the native selector–Higgs quadratic operator, with selectors treated as bosonic background data and φ an independently established bosonic A0 field.” Expand the actual native P7 action, or an explicitly justified candidate trace functional, to quadratic order in φ and second order in selectors. State the field normalization, domain, trace, regulator and every coefficient. If no native φ field, selector–φ coupling or action exists, do not manufacture a portal; mark the result blocked or conditional on the exact missing input. A formal spectral trace `Tr f(D_φ²/Λ²)` is not automatically native when `D_F=0`.

**T3854. ★ Determine the sign of κ in the valid expansion domain.** Apply the F8 method only after the exact native action and field/operator definitions are established. Derive the coefficient with the fixed `M²_portal=−κS` convention. State whether κ is positive, negative, zero, non-real or undefined, and why. If there is no native portal, do not assign a sign. Show how all other quadratic terms contribute separately.

**T3855. ★ Prove the doublet–triplet ordering theorem or give its exact obstruction.** If κ>0 and the confirmed separator spectrum holds, derive the portal contribution `m²_D−m²_T=−κ/4`. Then include every other native quadratic operator and prove whether the **total** masses obey `m²_H,m²_H̃ < m²_T,m²_T̃`. State the exact hypotheses and gap. The portal contribution alone is not a proof of the total spectrum if other terms split or reverse it.

**T3856. ★ Distinguish a selection-scale gap from a naturally light doublet.** Show whether `m_D²≪m_T²` requires cancellation between a universal μ² term and the portal, and compute the codimension only after identifying the independent parameter space and constraints. If an exact native symmetry or moduli mechanism protects the doublet, show that mechanism instead. Scenario B (sign + ordering + gap) is an intermediate result. The binding scenario A is not satisfied by a tuned cancellation alone.

**T3857. ★ Execute the pre-registered PR-DT-6 pseudo-Goldstone test.** Determine whether H⊕H̃ directions arise from actual deformations of the selector line configuration through a native map from the line-configuration tangent space to A0. Distinguish (i) global symmetry orbit directions, (ii) gauge-orbit directions and (iii) physical scalar moduli. A gauge direction is eaten only if the corresponding gauge field sector exists; in the native baseline S10 has no independent connection. Prove the doublet modes are physical, normalisable and protected by a symmetry of the actual action, or show why not. An orbit tangent alone does not prove a pseudo-Goldstone Higgs.

**T3858. ★ If PR-DT-6 fails, state the exact obstruction.** Give the representation/dimension mismatch, absence of a native tangent-to-A0 map, explicit symmetry breaking or other precise obstruction. Use `NO_GO_SCOPED` only for the tested domain; use BLOCKED if required native action data is absent. This task must not relabel an untested model as falsified.

**T3859. Test a statistics-consistent missing-partner mechanism.** Use bosonic A0×bosonic-selector couplings only. Determine whether triplets T,T̃ pair with heavy bosonic partners while H,H̃ remain unpaired. Give the invariant tensors, field content, masses and exact representation proof. If an independent partner field is introduced, label the assumption and do not call it native.

**T3860. Test the one-loop selector-background correction.** Only if a well-defined bosonic fluctuation operator, spectrum, regulator and action have been established, compute the sign of the one-loop doublet–triplet correction from its trace/log-determinant. State renormalisation assumptions and whether the sign is scheme-independent. If these prerequisites fail, record the exact blocker; do not present a guessed “structural” loop sign.

**T3861. Assemble the complete S11 quadratic operator.** Include the universal μ² term, the fixed-convention portal, and every other operator actually derived from the native action. Give the full sector spectrum and triplet fate per path. Do not insert arbitrary `(P1+P2)^2` terms or tune signs to obtain the target.

**T3862. Derive the proton-exchange implication conditionally and exactly.** Given a positive heavy triplet mass and the actual Yukawa couplings, integrate out T/T̃ and derive the dimension-six baryon-violating operators and coefficient dependence (schematically `Y_u Y_d / m_T²`, with exact contractions). State whether the operators are actually present and under what conditions the gap suppresses them. Do not claim proton stability from a mass ordering alone.

**T3863. Check dimension-four B/L violation with correct statistics.** Enumerate all bosonic–fermionic interactions and allowed fermion invariants. Prove absence or presence of dimension-four B/L-violating operators in the actual representation and symmetry. Do not classify a boson–fermion coupling as a bosonic mass.

**T3864. Compute the bosonic selector fluctuation spectrum.** Determine the Hessian about the line configuration, including zero modes and massive modes. Do not call a mode “eaten” in the native baseline. Classify orbit directions as physical global Goldstones, accidental flat directions, lifted modes or (only in the X17 conditional gauge model) gauge-eaten modes. Recheck the quoted 46→25→12→9 chain only as a conditional group-breaking calculation, not as a native result.

**T3865. Determine stability of the line configuration.** Compute the selector-sector Hessian on and transverse to the line orbit. Establish signs of all non-Goldstone eigenvalues from the native potential. If no native selector potential exists, record the missing action and keep stability conditional.

**T3866. Test orbit invariance of S11.** Establish whether the S11 operator and spectrum are identical across the proven line orbit. Verify equivariance of the action, field normalization and invariants; a single representative computation is insufficient.

**T3867. Audit statistics for every Block C operator.** Check domains, codomains and bosonic/fermionic tags for P1, P2, φ, selectors, H_F, Yukawa maps and fluctuation operators. Any mixed-carrier shortcut is flagged and excluded from STRUCT.

**T3868. Independently cross-check Block C in Python.** Reconstruct isotropic decomposition, separator algebra, portal expansion, sign convention, total sector masses, PR-DT-6 tangent test and selector Hessian from exact rational/algebraic inputs. Do not use floating-point agreement alone when exact arithmetic is available.

**T3869. Evaluate S11 per path.** P7 is primary. P8/P9 may receive only SHARED results through explicit MAP edges and only if each path independently supplies the line configuration and field/action inputs. Apply binding scenario A; report scenario B separately. State the exact blocker for each path.

**T3870. Compare the separator with prior anti-splitting results.** Revisit Session 73/74 moment-map portal anti-split (T3567) and derive why the fixed `−κ(P1−P2)^2` term differs, if it does. Do not claim a difference unless the invariant spaces and operator normalization are comparable.

**T3871. Use literature mechanisms only as labels.** Compare the derived operator with the SO(10) Dimopoulos–Wilczek mechanism and pseudo-Goldstone Higgs constructions. State exact representation/action equivalence or the difference; literature analogy is not derivation evidence.

**T3872. Apply the pre-registered falsification rule.** If the native action exists and yields κ<0 in the fixed convention, record `PR-DT-5 FALSIFIED` for the stated domain and report the consequences. If κ is absent because no native portal exists, record BLOCKED / conditional, not FALSIFIED. If κ=0, state whether the portal principle is falsified or simply inactive under the exact preregistered hypothesis. Keep scenario B and any alternative mechanism separate.

**T3873. Update the typed graph for S11.** Add `SHARED.dt_isotropic75`, separator, portal sign and protection nodes; propagate only through MAP edges and keep conditional nodes out of native path gates.

**T3874. Record pre-registration ancestry.** Include the hash of `PR-DT-5` and `PR-DT-6` from the strict ancestor commit, exact principle-file hashes and evidence that results did not precede registration.

**T3875. Determine the X18.P7 consequence.** Decide whether the portal sign follows from an existing native X18 definition, a new conditional extension or an independent path action. Do not silently fold κ into X18.

**T3876. Determine the H2 consequence.** State whether any non-spectral term is still necessary for S11 and whether it is native, conditional or not needed. Compare full actions, not isolated coefficient signs.

**T3877. Determine the S9 input from the selector background.** State precisely which orientation-degeneracy terms are split by the actual line background and which couplings are missing. Do not transfer a Block C sign into S9 without matching operator normalization.

**T3878. Transfer the isotropic result to P8/P9 only through MAP.** State what P8 and P9 must provide independently (line configuration, compatible isotropic spaces, bosonic carrier and action) before the separator is relevant. Do not promote their S11 rows from P7 geometry alone.

**T3879. Update the S11 Decision Packet entry.** State what scenario A still requires, including a genuine native protection mechanism if PR-DT-6 or an equivalent symmetry test fails. Keep a tuned light doublet distinct from a protected light doublet.

**T3880. Publish the Block C summary.** Give the exact isotropic decomposition, separator spectrum, κ verdict and convention, ordering/gap, protection outcome, proton implication, conditional branches and unresolved dependencies.

---

## 5. BLOCK D — TASKS T3881–T3900 — S9: HIGGS SECTOR WITH CORRECT STATISTICS AND SELECTOR BACKGROUND

**T3881. Determine the native status of the A0-valued bosonic Higgs carrier φ.** Begin from native `D_F=0` and the T3836 selector-pair result. Attempt a P7-native field construction: actual bosonic configuration space, A0-valued field assignment on vertices/cells, transformation law, kinetic term, action/potential and coupling to H_F. A0 as a representation space or a vector in the algebra is not by itself a dynamical field. If no native construction exists, leave X25 NONE and mark later Higgs calculations `CONDITIONAL_ON[X25]`. Do not call φ an inner fluctuation of zero D_F.

**T3882. Evaluate the pre-registered PR-SH-3 coupling/trace principle.** Define an independent Yukawa intertwiner `Y` and its bosonic-field evaluation `Y_φ` only if their domain, codomain, statistics and equivariance are established. Test the candidate fermionic trace `Tr_HF f(Y_φ†Y_φ/Λ²)` to fourth order, with the selector background entering only through a derived coupling. This trace is not automatically a native bosonic action or a fluctuation of D_F=0. Determine whether the repository's native action actually contains the required functional and derive the scalar kinetic/potential terms separately. If not, keep PR-SH-3 conditional or blocked.

**T3883. Recompute scalar orientation with the selector background.** Test whether the doublet/real-triplet tie at fourth and sixth order from Session 74 is lifted by a proven line-background coupling. Give exact invariant coefficients and signs, or show that no native coupling feeds the background into the scalar functional.

**T3884. Determine the μ² sign in the valid expansion domain.** Reapply the F8 method with the selector background, exact trace convention and valid heat-kernel domain. Distinguish the old background-free `μ²<0` result from the new calculation. If no native action is defined, report the exact dependency rather than assigning a sign.

**T3885. Test kinetic positivity for φ.** Derive the kinetic operator from the statistics-consistent field/action construction. Check the sign, non-degeneracy and ghost-free condition; if φ is only a conditional parameter, label the result conditional.

**T3886. Establish the heat-kernel / trace expansion domain.** State spectral bounds, smoothness assumptions, cutoff, convergence and all remainder controls. Prove the expansion is valid where the sign conclusions are drawn. Do not extrapolate beyond the domain.

**T3887. Determine the vacuum manifold and stabiliser.** Minimise the actual derived or explicitly conditional scalar potential with selector background and compute the full stabiliser group and residual algebra. Treat `su(3)⊕u(1)_em` as a comparator target only, never as an input or optimisation constraint.

**T3888. Separate global Goldstones from gauge-boson masses.** Compute the vacuum-orbit tangent space and its stabiliser. Derive a three-Goldstone count only if the exact symmetry-breaking pattern gives it. In the native baseline, do not claim those modes are eaten or give W/Z-like masses because no independent native gauge connection has been established. A gauge-boson mass matrix and eaten-mode count belong to the explicitly conditional X17 model and must be labelled as such.

**T3889. Test custodial structure.** Determine whether the actual native potential and selector background preserve a custodial `su(2)`. Give the group action and invariant decomposition; do not assume custodial symmetry from the desired mass pattern.

**T3890. Test higher-order stability.** Determine whether sixth-order and higher terms can reverse the fourth-order orientation or vacuum selection within the proven expansion domain. Prove bounds or give a counterexample; do not assert that f6 cannot flip signs without a coefficient bound.

**T3891. Derive the hypercharge of the vacuum direction.** Use the actual runtime `6Y` action and verify compatibility with S4. Do not read hypercharge from the comparator.

**T3892. Resolve the two-doublet issue.** Determine whether the vacuum is in H, H̃ or a combination. Apply the actual J0 reality and X15 representation to count independent complex doublets. Distinguish conjugate/reality-related descriptions from independent scalar fields and show whether one doublet is selected natively.

**T3893. Test selector–Higgs vacuum alignment.** Only if both actions are defined, solve for joint minima and check whether the line configuration and doublet vacuum are a stable simultaneous minimum. If the selector potential or φ action is absent, state the exact dependency.

**T3894. Audit statistics of all S9 inputs.** Verify bosonic φ and selector fields, fermionic H_F, the Yukawa intertwiner and all traces. Separate a scalar potential from fermionic mass terms and record every coupling's carrier type.

**T3895. Independently cross-check S9 in Python.** Reconstruct Tr D² / Tr D⁴ or the justified Yφ trace, orientation, kinetic sign, vacuum stabiliser and Goldstone/gauge distinction. If the action is conditional, reconstruct it only in a clearly separate conditional model.

**T3896. Issue the X18.P7 verdict after Blocks C and D.** State whether X18 is native, conditional, falsified or blocked and list the exact S11/S9 inputs used.

**T3897. Re-evaluate STRUCT S7 and S9 per path.** Do not promote EWSB or Higgs content on the basis of a comparator match or conditional gauge-boson masses.

**T3898. Apply the colour-breaking falsification watch.** If a derived/conditional vacuum breaks colour, report it prominently with the exact potential/domain. Do not suppress a colour-breaking minimum because it disagrees with the desired vacuum.

**T3899. Update the typed graph for S9.** Add `SHARED.sh3_orientation75`, kinetic, field-carrier, vacuum and stabiliser nodes, keeping conditional branches separate.

**T3900. Publish the Block D summary.** State native φ-field status, PR-SH-3 outcome, orientation result, μ² sign/domain, kinetic positivity, vacuum stabiliser, global Goldstones versus conditional gauge modes, and exact STRUCT consequences.

---

## 6. BLOCK E — TASKS T3901–T3920 — S8 YUKAWA, S2 GLOBAL FORM, MAJORANA AND EXOTICS

**T3901. Independently reconstruct the Yukawa Clebsch–Gordan decomposition.** Rebuild the nine `(W_a, W_b, A0_r)` blocks from Session 74 T3738 using an independent Python implementation (T3748 was OPEN). State basis and representation conventions, dimensions and exact intertwiners.

**T3902. Decompose the unique candidate so(10) Yukawa into g″ monomials.** Use the actual Block C doublet carrier restriction. Determine which blocks survive for φ in H versus H̃ and whether this is invariant under the derived stabiliser. Keep any missing φ/Y map conditional.

**T3903. Derive structural Yukawa relations at the so(10) point.** Identify relations such as down-type/charged-lepton equality only if they follow from the exact representation and unique invariant. State their scope and the additional mechanism needed for realistic non-universality; Y1 remains frozen and is not adopted.

**T3904. Relate triplet Yukawas to doublet Yukawas.** Derive the QQT and QLT̃ couplings from the same invariant, compare their Clebsch coefficients with doublet Yukawas and carry their actual field/statistics tags. Do not infer proton suppression without the triplet masses from Block C.

**T3905. Prove the Z6 global form and faithful image.** Implement the triality / 3-versus-3bar centre-sign calculation and determine the kernel of the actual group action on the native W⊕A0 carriers. Prove or refute the faithful image `(SU(3)×SU(2)×U(1))/Z6` from the representation, including the exact generator of Z6. Do not assume Standard Model hypercharges or representations. A Lie-algebra match is insufficient.

**T3906. Compute the full group-level point-plus-line stabiliser.** Determine connected and disconnected components, global topology and centre, and compare with the Lie algebra `g″`. Verify the action on each carrier and the faithful quotient. This task supplies a necessary input to S2; it does not by itself certify S2 without the T3905 kernel calculation.

**T3907. Determine the νc Majorana coupling.** Identify whether an actual bosonic carrier (for example, a 16_H-type selector/field representation if present) supports an invariant Majorana coupling. Check statistics, representation product and symmetry. If no carrier/coupling exists, state that no Majorana mass is derived.

**T3908. Determine the native B−L status after selection.** Establish whether B−L is gauged, global, unbroken or broken from the actual group action and vacuum. Keep X7b NONE unless the author explicitly changes it; `σ≠0` is a physical B−L-breaking assumption, not a convention.

**T3909. Produce the complete exotic inventory.** List all exotic fermions and bosons from the actual representations, their quantum numbers, statistics, mass terms and fate under the derived/conditional scalar sector. No missing partner or exotic may be omitted because it is phenomenologically inconvenient.

**T3910. Check real forms and J0 consistency.** Derive the `V⁺→V⁻` involution on A0 and verify compatibility with J0, the real structure and the selected group. State which real form is actually native.

**T3911. Give the explicit M₃,₂(C) isomorphism.** Prove the map on all basis triples, verify multiplication, involution, grading and relevant representation actions. Record exact conventions and inverse map.

**T3912. Classify the variety of six-dimensional colinear subtriples.** Establish the correspondence between such subtriples and projective lines, including dimensions, orbit decomposition and stabilisers. State whether the result is a theorem or finite evidence.

**T3913. Independently cross-check Z6, Majorana and exotic results.** Use a separate Python exact-centre / representation calculation and independent invariant construction. Do not copy the Java matrices.

**T3914. Re-evaluate STRUCT S2, S8 and S11 per path.** S2 promotion requires the complete global-form and faithful-action proof; S8 requires actual Yukawa intertwiners; S11 remains subject to binding scenario A.

**T3915. Update the typed graph for Block E.** Add the group centre/kernel, carrier maps, Yukawa blocks, Majorana and exotic nodes with exact path and statistics edges.

**T3916. Update the Decision Packet entries for Y1 and H1.** Y1 stays frozen for physical N5 analysis. Revisit H1 only with exact evidence (including whether X15 resolves the stated issue on P7–P9); do not claim cross-path resolution without each path's own data.

**T3917. Audit Block E statistics.** Check every Yukawa, Majorana, exotic mass and scalar coupling for boson/fermion domain correctness.

**T3918. Verify comparator isolation for all Block E sources.** Grep source, builders, tests and generated evidence; only the designated comparator method may read comparator data. Include mutation tests.

**T3919. Record every structural relation claimed in Block E.** Provide equation, assumptions, exact representation domain, proof reference, path and verdict. Separate group-theoretic identities from phenomenological assumptions.

**T3920. Publish the Block E summary.** State Yukawa blocks, global form/faithful kernel, Majorana status, B−L, exotics, real-form result and exact STRUCT effects.

---

## 7. BLOCK F — TASKS T3921–T3940 — FAMILIES: TASTES, RANK-3, E8, TRINIFICATION AND TRIALITY

Do not equate Kähler–Dirac tastes, zero modes, families or chiral generations. A family route must produce exactly three chiral copies commuting with the derived gauge group and must pass anomaly checks.

**T3921. Re-derive the Kähler–Dirac taste representation on P7.** Decompose the actual W-valued cochain forms on the relevant four-dimensional slabs into spacetime spinor × taste × W where such a factorisation exists. Determine the number of tastes independently. Four is the Session 74 audit's expected correction to the old two-W-copy count, not a premise. Distinguish tastes from Betti-number zero modes and give exact operator representations.

**T3922. Derive taste reduction under the CDT foliation.** Restrict the actual taste representation under residual spatial symmetry and calculate its irreducible decomposition. Test the reported 2+2 possibility against 3+1 and all other allowed decompositions without bias. Prove the result or give a counterexample.

**T3923. Determine chirality per taste.** Separate internal chirality on W (dimension 16) from spacetime chirality. Explain exactly what the zero index means for family chirality and whether any net chiral family multiplicity can arise from the native boundary/topological data.

**T3924. Test the Albert rank-3 family route.** Determine whether the three diagonal idempotents of a native Albert rank-3 frame generate exactly three g″-isomorphic W copies in a native representation. Prove or refute multiplicity, chirality, gauge commutation and absence of extra/mirror copies. Do not equate rank three with three physical families without these checks.

**T3925. Re-open the E8 real-form / Lorentz-embedding search.** Treat E8(−24) with e6⊕su(3) as a candidate motivated by prior work, not a fixed answer. Compare admissible real forms and candidate Lorentz embeddings, prove the relevant subalgebra inclusions and check compatibility with the actual carrier. Do not insert a target subgroup merely because it yields familiar branching.

**T3926. Compute E8 family branching with the Lorentz factor.** Derive exact branching, reality and chirality; apply the Distler–Garibaldi scope check to the specific embedding. Distinguish algebraic branching from a physically admissible Lorentz representation.

**T3927. Test E8 mirror pairing.** Determine whether an invariant native bosonic carrier and coupling generate a mass for the 27bar / mirror copies while leaving the desired chiral copies. Check gauge invariance, Lorentz invariance, statistics and rank. If no such carrier exists, state the obstruction; do not assume a mirror mass.

**T3928. Implement and test trinification su(3)³⊂e6.** Derive the embedding from the actual frame or representation, branch the 27 and its conjugate, and test whether the content is chiral and compatible with the derived Lorentz/gauge group. No target-shaped branching assumptions.

**T3929. Implement the order-three triality automorphism on W.** Verify that the relevant algebra admits the claimed automorphism, act on all off-diagonal sectors and calculate fixed/invariant subspaces. Do not assume a D4 triality action on W without proving the representation map.

**T3930. Complete the E8 Jacobi test or provide a certified sparse scheme.** Run an exact Jacobi check for the relevant basis or prove a sparse scheme covers all brackets. If the budget prevents completion, provide timing, coverage and exact untested sector; do not label a partial check exhaustive.

**T3931. Test same-line multiplicity.** If all edges at a vertex carry one projective line, determine whether the line configuration itself has any native multiplicity beyond a single W copy. Establish whether points/parameters along the line give independent representations or merely coordinates of one representation.

**T3932. Enforce family-number integrality on every candidate route.** Compute exact multiplicity, conjugate content and index; discard fractional or non-representation counts with a proof.

**T3933. Compute anomalies for every surviving candidate family content.** Include perturbative gauge anomalies, mixed anomalies and global anomalies as applicable. Use the actual global group from Block E; report missing group data as a dependency.

**T3934. Derive family symmetry and Yukawa space.** For each surviving route, compute the family-symmetry group, invariant Yukawa tensors and rank/texture space. Do not import observed mixing angles or masses as derivation inputs.

**T3935. Apply the pre-registered family principle.** A family multiplicity must be chiral and commute with g″; the number three enters only through a labelled hypothesis X12 unless derived. Keep X8 as the topological-index sub-problem under X16.P1. List all assumed data and exact route dependency.

**T3936. Independently cross-check Block F.** Reconstruct taste decomposition, chirality/index, rank-3 multiplicity, E8 branching, trinification and triality in Python or exact algebra software independent of Java.

**T3937. Issue X16.P7 verdicts per family route.** AD-6 remains native search; adopt no three-copy P7 construction. List minimal candidate routes for information, but classify each as native, conditional, no-go or blocked with the exact proof and dependency.

**T3938. Report X16.P8 and X16.P9.** Give one honest status row for each path based on existing data. No new computation unless it is cheap and genuinely tests a path-native family mechanism. Do not transfer P7 taste/family evidence automatically.

**T3939. Re-evaluate STRUCT S6 per path.** Require exactly three chiral families, anomaly freedom and actual path-native source. A four-taste result is not a three-family result.

**T3940. Publish the Block F summary.** Report the true taste count, chirality, rank-3 route, E8/Lorentz, trinification, triality, candidate family routes and S6 blockers.

---

## 8. BLOCK G — TASKS T3941–T3965 — S10 WITH DERIVED GROUP; P8/P9 CORROBORATION; P1 MINIMAL

**T3941. Construct the minimal X17 link sector as a conditional model only.** AD-5 forbids adoption in the native baseline. Define independent link variables `U_e ∈ G″` only after Block B derives the relevant point-and-line stabiliser. The group is derived; the existence of independent links/connection variables is an explicit model assumption. Native S10 remains `NO_GO_SCOPED` unless a native transport is proved.

**T3942. Test local gauge covariance and gluing of derived stabilisers.** Determine whether vertex stars carry identical g″, conjugate g″ or varying subgroups. Derive the transition/groupoid data needed to define vertex gauge transformations and edge links. Do not assume a single global gauge group if local line configurations differ. Prove covariance of the conditional link model under the actual stabiliser bundle/groupoid.

**T3943. Derive the conditional plaquette action and continuum limit.** Construct gauge-invariant holonomy/plaquette terms from the assumed links with symbolic coefficients. Derive a Yang–Mills form only if a continuum limit, scaling, trace representation and smooth-connection correspondence are proved. Label the entire connection sector conditional on X17-min.

**T3944. Recompute the link–selector–Higgs breaking count conditionally.** Test the reported `46→25→12→9` chain and the 21/13/3 broken-generator differences using actual group inclusions and intersections. Determine which modes would be eaten only in the gauged X17 model. Do not count them as native Goldstone eating or use this count to promote native STRUCT.

**T3945. Search for a native-link residue.** Determine whether existing P7 edge/reduction data impose a native constraint on X17 links (for example, a canonical line transport) beyond the Session 74 result that residual transforms are functions of vertex data. Distinguish gauge fixing from a genuine independent connection. If no canonical transport exists, retain the scoped no-go.

**T3946. Test the Regge holonomy lift correctly.** Session 74 establishes an SO(1,1) tangent holonomy on the tested sector. Determine whether a compatible spin lift exists to Spin(1,1) for that subgroup. A lift to full Spin(4) or Spin(1,3) requires the corresponding full frame/connection and spin structure; do not infer it from an SO(1,1) factor alone. Derive or refute the Kähler–Dirac spin-bundle action, including signature hypotheses.

**T3947. Write the minimal X17 Decision Packet entry.** State exactly what is assumed (independent link variables/connection), what is derived (the stabiliser group, subject to Block B), and what remains unproved (native edge transport, continuum dynamics, gauge kinetic term). Keep this as a conditional branch.

**T3948. Independently cross-check the conditional link sector.** Reconstruct local group action, gluing, plaquette invariance and breaking counts with independent code. Tag every assumption.

**T3949. Evaluate STRUCT S10 per path.** Native baseline remains blocked unless the path produces its own connection. Report the conditional X17-min result separately and do not count an assumed link field as native evidence.

**T3950. Produce the P8 STRUCT row.** Apply the actual P8 no-native-interpolation result to S1/S2 only within the stated scope. Explain whether P8 can corroborate SHARED isotropic/S11 results while still failing the selector input. Use its own path data; do not transplant P7 selection.

**T3951. Test one P8 order-native interpolation candidate only if path-derived.** Pre-register the exact interval/poset-label candidate, null alternatives and domain before evaluating it. Determine whether the rule follows from P8 order operations or is an added selection principle. If not derivable or not worth the budget, skip with exact reason; do not adopt it.

**T3952. Complete the P8 exotics and STRUCT row.** Include actual statistics, mass fates and all path-specific blockers; do not infer them from P7 without a MAP witness.

**T3953. Test a P9 CFS line condition beyond the N≤6 census.** Start from the Session 74 mixed-minimiser result for N≤6. Propose only a constraint justified by P9's own causal/compatibility or kernel structure, pre-register it before calculation, and test at least N=7 if resources permit (one size beyond the previous census). If a valid N=7 instance cannot be constructed, state the exact builder/resource blocker; do not substitute N=3,4 as a claimed extension beyond the existing range. No target-shaped condition is allowed.

**T3954. Test the P9 frame+unit to point+line map.** Revisit carried T3278 and derive whether a CFS minimiser yields the required point and projective line. Prove the map and its equivariance or give a counterexample; finite coincidence is not enough.

**T3955. Complete P9 exotics and STRUCT row.** Include the native/conditional line condition, actual carrier statistics, exotic content and all CFS-specific blockers.

**T3956. Keep P1 minimal.** State P1's role only as the dynamics substrate through `MAP.CDT_dynamics→P7` (foliation, signature and critical point where actually proved). Do not expand P1. Close only the 13 specifically identifiable invented Session 74 P1 OPEN records as `BLOCKED_WITH_EXACT_REASON: out of scope / not prompt-authorised`; if those records cannot be identified exactly, report the provenance blocker instead of fabricating IDs. No new P1 task is permitted.

**T3957. Compare X2 measures symbolically without selecting one.** Compare M0, M1 and G1 on the existing P1 ensemble and identify which structural/dynamical statements depend on the choice. Preserve AD-7 `NONE` and `SYMBOLIC_UNSELECTED`; do not choose a measure or claim a P1 derivation.

**T3958. Produce the P7/P8/P9 cross-path comparison.** Trace every shared conclusion to the actual path inputs and MAP edges. Highlight differences in cone, interpolation, kernel, fermionic carrier and links.

**T3959. Update the typed graph for S10 and path rows.** Keep native and conditional links separate; encode local stabiliser gluing and MAP dependencies.

**T3960. Update the X17 Decision Packet entry.** State consequences of the conditional link assumption for S10, Goldstones, gauge boson masses, continuum limit and STRUCT. No native adoption.

**T3961. Complete the statistics audit of the link sector.** Verify link/gauge variables are bosonic, matter is fermionic and all couplings have consistent domains/codomains.

**T3962. Run the P7 end-to-end typed-flow dry run on [3,3].** Trace S1–S11 nodes and dependencies through the generated graph. List every native, author-defined, conditional and blocked node. This is a dry run of Session 77 integration, not a STRUCT pass by itself.

**T3963. Determine the minimum P7 STRUCT repair set.** Give the smallest unresolved proof/dependency set after this session. No target-shaped extension; preserve X10-SEL, family, global-form and native-connection blockers.

**T3964. Compare outcomes with the five-session strategy targets E75.1–E75.3.** Report completed, partial, blocked and falsified items with exact evidence. Do not inflate progress by counting conditional model results as native.

**T3965. Publish the Block G summary.** State native versus conditional S10, P8/P9 status, P1 minimal role, cross-path evidence and next dependencies.

---

## 9. BLOCK H — TASKS T3966–T3980 — STRUCT, N-GATES, RECORDS, VERIFICATION AND DELIVERY

**T3966. Evaluate STRUCT for all nine paths.** Use the unchanged gate definition, Block A rewiring and the author's adoption state. Report author baseline and all-extensions counterfactual separately; report S11 scenario A as binding and scenario B / X17-min as conditional branches. Do not promote N-gates from STRUCT. S2 requires the group/global-form checks; every S-component needs its own native witness.

**T3967. Compute minimum STRUCT repair sets for every path.** Give exact missing native nodes and dependencies. P7's set must not include a target-shaped extension or assume author definitions are native. Distinguish proof work from new model assumptions.

**T3968. Regenerate typed graph and status artifacts.** Generate `docs/audit/TASK3811_PLUS_TYPED_GRAPH.json`, schema and Markdown from Java source data, nine `PATH_STATUS` files and proof dependencies. Independently re-propagate in Python and require identity of node/edge/status results. Do not hand-edit generated JSON to pass the verifier.

**T3969. Finalise register v10 and Decision Packet v8.** Adoption states change only as authorised in §0.6. Include conditional branch outcomes and unresolved X10-SEL/X25/X17/X16 dependencies.

**T3970. Write the main structural report.** Create `docs/audit/TASK3811_PLUS_STRUCTURAL_SM_REPORT.md`, led by Block B nativeness verdicts, the S11 sign convention/result, native versus conditional Higgs results, global group proof, family status and S10.

**T3971. Write the mathematical and audit support artifacts.** Create `TASK3811_PLUS_MATHEMATICAL_RESULTS.md`, `..._GAP_REGISTER.md`, `..._SCENARIO_MATRIX.json`, `..._PREREGISTRATION_LEDGER.json`, `..._EVIDENCE_BUNDLE.json` and proof dependencies. Every result points to its source, test, independent check and pre-registration ancestor where applicable.

**T3972. Write complete task records and blocker/falsification registers.** `TASK3811_PLUS_TASK_RECORDS.json` must contain T3811–T3980 exactly once, with title equal to the task's first sentence verbatim, primary path tag, STRUCT components, closed-enum task verdict, sublabel/scope, conditional dependencies, AD branch, exact statement/domain, sources, tests or audit artifact, independent check where mathematically applicable, graph nodes, proof/provenance and next dependency. Include `..._BLOCKER_REGISTER.json` and `..._FALSIFICATIONS.json`. Non-code tasks cite reproducible audits rather than artificial operations.

**T3973. Perform the one clean offline compile.** Run it after all implementation changes and record exact command, environment, exit code, duration and logs. No later source edits.

**T3974. Perform the one focused Maven invocation.** Run `Session75CriticalDerivationTest` plus Session 74, 73, 72 and 71 critical tests and catalogue checks in a single invocation, target under 10 minutes. Record exact test counts, failures, errors, skips, exit status and duration. No source edits between T3973 and this task. Do not claim CI or full-suite results.

**T3975. Run the Session 75 verifier once.** Execute `tools/session75/verify_session75.py` after all outputs exist. It must validate bundle ancestry, absence of pax, report-file completeness, title fidelity, evidence presence, stats/path tags, pre-registration hashes/immutability, comparator isolation, mutation tests, implication edges, mathematical certificates and STRUCT propagation. Fix verifier/source defects before the one final run; do not weaken expectations to obtain a pass.

**T3976. Check registration, catalogue and coverage.** Verify every new operation is registered, every applicable result passes through a typed flow, all task IDs appear exactly once, the path-budget constraints hold and every report-named file is committed. Write `..._VERIFICATION_SUMMARY.json` and `..._SOURCE_MANIFEST.json`. State `CI_NOT_RUN — Co-Scientist cannot launch CI in this session.`

**T3977. Update project-level documentation in place.** Update the master checkpoint, README, SM progress/status and catalogue. Preserve historical entries; do not overwrite Session 74 results with Session 75 interpretations.

**T3978. Write Session 75 report and handoff.** Create `SESSION75_REPORT_T3811_PLUS.md` and `SESSION75_HANDOFF.md`. Report order: Block B ★ outcomes; S11 κ convention/sign and scenario A/B; S9 orientation/field status; Z6/global form; families; S10; P8/P9 rows; P1 minimal; verification and exact next task T3981.

**T3979. Create the result commit and deliver artifacts.** Commit all results, reports, sources and evidence after the pre-registration commit. Create `session75.bundle` preserving ancestry from the exact Session 74 base, plus a ZIP fallback containing all source/audit files including formerly untracked material. Require `git status --porcelain` empty before packaging. Confirm the bundle and ZIP can be enumerated and every report-named file is present.

**T3980. Final delivery integrity check.** Confirm `pax_global_header` and unintended archive metadata are absent from the tracked tree and ZIP; confirm pre-registration ancestry remains verifiable; confirm next pointer T3981 and record the exact next task. Report any packaging failure honestly.

---

## 10. IMPLEMENTATION AND VERIFICATION RULES FOR ALL 170 TASKS

### 10.1 Deliver actual mathematics

For every mathematical task, aim for at least one of:

- a proof with declared assumptions and domain;
- an exact algebraic certificate;
- an independent verification;
- a counterexample;
- a valid path-action-based underdetermination result;
- a scoped no-go;
- a precise conditional statement.

Extend every finite test one size beyond the last positive case where a corresponding builder and resource budget permit. If it does not permit, state the exact limitation. Do not turn a finite enumeration into an all-size theorem.

### 10.2 Structural discipline

Every task record has its correct primary path tag and STRUCT components. Shared results enter a path only through MAP nodes. Comparator data is read only by the gate's comparator method. All selection principles cite a pre-registration hash from a strict ancestor commit. Signs and algebraic relations may be native; magnitudes and numerical fits never enter STRUCT.

Statistics must remain separated: selector/Higgs/links are bosonic and matter is fermionic. A calculation that violates this is scoped as statistics-inconsistent and excluded from STRUCT. A bosonic field, its configuration space, action, kinetic term and coupling must be established separately; a representation space alone is not a field.

### 10.3 Mandatory directions

Each task must yield an implementation, exact result, counterexample, reproducible audit or explicit blocker:

- **Block A:** recover/reconcile Session 74; exact Session 75 prompt and task-title verifier; gate rewiring; canonical author decisions and register v10.
- **Block B ★:** nativeness of X23a, X22 and X23b on P7; affine versus geodesic interpolation; all-simplex purity; every-edge, triangle, vertex-star and refinement results; q-pair polarisation; isotropic-space intersection; X20 statistics.
- **Block C ★:** isotropic decomposition; separator algebra; pre-registered κ sign; total ordering/gap; light-doublet protection; pseudo-Goldstone global/gauge distinction; proton implications.
- **Block D:** native versus conditional φ; PR-SH-3; selector-background orientation; μ²/kinetic/domain; vacuum and Goldstone/gauge distinctions.
- **Block E:** Yukawa decomposition; faithful Z6 global form; Majorana; B−L; complete exotics.
- **Block F:** true taste representation; chirality/index; rank-3; E8/Lorentz; trinification; triality; three-family anomaly checks.
- **Block G:** S10 only conditional on independent links unless native transport emerges; local stabiliser gluing; P8/P9 rows; P1 minimal.
- **Block H:** full STRUCT tables; N-gate status; records; verification and ancestry-preserving delivery.

### 10.4 Verification requirements

`Session75CriticalDerivationTest` must exercise every new mathematical operation through registered typed flows and finish in under 3 minutes. It is included in the one focused Maven run; do not run a separate baseline invocation.

`tools/session75/verify_session75.py` is independent of Java outputs and checks:

- pre-registration and result ancestry, hashes and immutability;
- delivery files, report-named-file presence, bundle/ZIP integrity and no pax header;
- task IDs, verbatim prompt titles, path tags and adoption-state immutability;
- statistics tags on every carrier and operator;
- evidence bundle, source manifest and exact provenance;
- comparator isolation and mutation tests;
- Block A implication edges and X10 orbit metadata;
- every-edge, triangle, vertex-star and refinement results;
- q(e1,e2) polarisation and `dim(L1∩L2)=3`;
- isotropic decomposition and separator algebra;
- fixed κ sign convention, portal/total spectra and PR-DT-6 checks;
- PR-SH-3 trace derivation, field/kinetic status and orientation;
- Yukawa blocks, global Z6 kernel and Majorana/exotics;
- taste decomposition, rank-3, E8 branching and triality;
- conditional link sector and derived group;
- STRUCT recomputation from graph JSON, identical to Python re-propagation.

A missing input is a FAIL with an exact reason, never a crash or a silently skipped check. Fix the source/provenance, not the expectation. The verifier must not pretend to prove a theorem by checking only stored expected values.

### 10.5 Task records

Every task T3811–T3980 appears exactly once. Each record must carry:

- ID and exact title (the task's first sentence copied verbatim);
- primary path tag / `CROSS_PATH`, affected STRUCT components and dependencies;
- task verdict from the closed enum, sublabel and scope, and `CONDITIONAL_ON[...]` where applicable;
- exact mathematical statement, hypotheses, field/domain and proof or blocker;
- pre-registration hash and ancestor commit for selection-dependent results;
- AD branch and adoption-state impact (normally none);
- source operation, typed flow and test for executable mathematical results;
- reproducible audit artifact for administrative/provenance tasks;
- independent check for mathematical claims;
- graph nodes and MAP edges;
- provenance of every sign, relation and interpolation choice;
- limitations, timing where resource-deferred, and next dependency.

A ★ task not attempted is a session defect. Budget deferrals require timing/resource evidence. Do not invent a substitute task or rewrite a task title after execution.

### 10.6 Final deliverables

At minimum, commit:

- `SESSION75_REPORT_T3811_PLUS.md` and `SESSION75_HANDOFF.md`;
- `TASK3811_PLUS_TASK_RECORDS.json`, `TASK3811_PLUS_BLOCKER_REGISTER.json` and `TASK3811_PLUS_FALSIFICATIONS.json`;
- `docs/audit/TASK3811_PLUS_STRUCTURAL_SM_REPORT.md` (main report);
- `docs/audit/TASK3811_PLUS_EVIDENCE_BUNDLE.json` with logs, caches, pre-registration files, comparator-isolation evidence, restored/regenerated Session 74 evidence and checksums;
- `docs/audit/TASK3811_PLUS_BASELINE.json`;
- `docs/audit/TASK3811_PLUS_TYPED_GRAPH.json`, schema and Markdown;
- `docs/audit/TASK3811_PLUS_EXTENSION_REGISTER.json`;
- `docs/audit/TASK3811_PLUS_AUTHOR_DECISION_PACKET.md`;
- `docs/audit/TASK3811_PLUS_MATHEMATICAL_RESULTS.md`;
- `docs/audit/TASK3811_PLUS_GAP_REGISTER.md`;
- `docs/audit/TASK3811_PLUS_SCENARIO_MATRIX.json`;
- `docs/audit/TASK3811_PLUS_PREREGISTRATION_LEDGER.json`;
- `docs/audit/TASK3811_PLUS_PROOF_DEPENDENCIES.json`;
- `docs/audit/TASK3811_PLUS_VERIFICATION_SUMMARY.json` and `..._SOURCE_MANIFEST.json`;
- nine `PATH_STATUS.md` files;
- verbatim `docs/prompts/SESSION75_PROMPT_T3811-T3980.md`;
- `docs/audit/AUTHOR_DECISIONS_S75.json`;
- Session75 source classes, `*-75` operations, `Session75CriticalDerivationTest.java` and `tools/session75/*`;
- updated master checkpoint, README, SM progress/status and catalogue.

Deliver `session75.bundle` as primary and a complete ZIP fallback. Require empty `git status --porcelain` before packaging and verify no pax header is tracked or present in the ZIP.

### 10.7 Completion criteria and scientific honesty

Session 75 succeeds scientifically to the extent permitted by the mathematics if it delivers as many of the following as can actually be established:

1. All Block B ★ tasks have non-OPEN verdicts; X22/X23a/X23b nativeness is decided on P7. If all are native, S1 is tested for promotion; S2 still requires global-form / faithful-kernel proof.
2. All Block C ★ tasks are decided. The isotropic decomposition and separator are exact; κ is derived with the fixed sign convention or explicitly not derivable; scenario B is reported independently; scenario A passes only with a native light-doublet protection mechanism.
3. S9 has a native φ/action/Yukawa construction or an exact conditional/blocker result. Selector-background orientation, kinetic sign and expansion domain are not guessed.
4. Yukawa blocks are independently checked; Z6 and the faithful global group are proved or blocked; exotics and Majorana status are complete.
5. Taste/chirality are distinguished from family number; family routes are tested for exactly three chiral copies, gauge commutation and anomaly freedom. No three-family claim without this.
6. S10 is honest: a derived stabiliser can support a conditional X17 link model, but independent links are not native unless a separate proof establishes them.
7. P8/P9 rows use their own data; P1 remains minimal.
8. Delivery is verifiable: pre-registration is a strict ancestor, every report-named file exists, task titles are verbatim and no archive metadata contamination remains.

`STRUCTURAL_SM_DERIVED(Pk)` is claimed only when S1–S11 are all `NATIVE` or `ORBIT_INVARIANT` for that same path, the selection is pre-registered in an ancestor, statistics are separated, the global group and all path dependencies are proved, and no unexplained exotics remain. Conditional X17 links, author-defined Whitney interpolation, tuned Higgs masses, comparator matches or finite numerical coincidences do not satisfy this criterion.

The physical Standard Model remains **NOT_DERIVED** until all applicable N-gates pass. The report must name the highest-impact structural bottleneck per active path and the exact next task, **T3981**.
