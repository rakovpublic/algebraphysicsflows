# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW

# SESSION 99 — 170-TASK DECISIVE STRUCTURAL / ALGEBRAIC STANDARD-MODEL DERIVATION

## NATIVE FOLD-EVENT THEOREM (SOURCE-DERIVED TRIGGER, DIRECTIONAL SATURATION, TRANSVERSALITY, RESET MAP AND SPATIAL QUOTIENT RANK); DERIVE HOW MANY DIMENSIONS COMPACTIFY IN ONE LOCAL EVENT AND OVER A CASCADE; NEW MANDATORY `ConstrainedEvolutionEventAlgebra`; POST-FOLD CASCADE DYNAMICS; Q DESCENT; NATIVE A3 SELECTOR; E8 CLASSIFICATION; CHIRAL SECTOR

**SST-99 objective:**

1. Make the event mechanism explicit as one typed object: `C_D --Φ_t--> C_D`, `Σ_D = {x ∈ C_D : χ_D(x) = 1}`, source-supplied directional saturation data (if any), and a derived reset/quotient map. The generic investigation interface must admit `R_{D,q}: Σ_D → C_{D−q}`; the native CCDR branch remains constrained by §3.7.1 to one spatial direction per elementary event, but that rule is not a substitute for deriving the event dynamics. Implement the machinery in the mandatory `ConstrainedEvolutionEventAlgebra` (AD-206).
2. Prove or terminally classify the six parts of the **native fold-event theorem** (E1–E6, §3.2).
3. Settle the compactification-amount question as three separate quantities, `q_event`, `N_events` and `q_eff` (§3.3).
4. Turn the stage recurrence into cascade **dynamics** on the actual post-fold carrier (retrigger time, relaxation, selection).
5. Obtain one nontrivial, certified shared-vertex Q gluing from transported local data.
6. Build the A3 selector from native fold/Q data, not from a preconstructed star 71.
7. Replace the bounded E8 search with an exhaustive parametrisation plus a `G_0`-versus-`W` theorem.
8. Test chirality only on native actions and on complex/graded representations.

Every arrow is a typed construction with exact hypotheses, a falsifier, provenance and a terminal verdict.

| Item                | Value                                                                                                                                                                                                                                                    |
| ------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Session             | 99                                                                                                                                                                                                                                                       |
| Allocation          | **T7891–T8060, exactly 170 tasks**                                                                                                                                                                                                                       |
| Date                | 21 December 2026                                                                                                                                                                                                                                         |
| Repository / branch | `https://github.com/rakovpublic/algebraphysicsflows` / `ccdr-derivation-audit`                                                                                                                                                                           |
| Task pointer        | T7891                                                                                                                                                                                                                                                    |
| Mode                | Structural / algebraic; implementation-first; theorem- and terminal-status-driven; numerology firewall                                                                                                                                                   |
| Main focus          | Fold-event theorem and compactification amount; `ConstrainedEvolutionEventAlgebra`; cascade dynamics; Q descent; A3 selector; E8 completeness; chiral sector                                                                                             |
| Governing policy    | STRICT (AD-94); SPLIT_ALL recomputed separately; AD-85 pending                                                                                                                                                                                           |
| Hard core           | Local, asynchronous reduction; CCDR §3.7.1 prescribes one spatial direction per elementary native fold (`q_source = q_fold = 1`; HARD_CORE, not a derived dynamical theorem); local saturation `χ_D^sat → 1`. The actual native reset map and its spatial fibre rank `q_event^native` must still be derived or terminally classified. Generic `q`-rank maps are investigated as diagnostics/comparators only; no new premise is adopted.
| Decisions           | AD-1–199 as recorded (AD-195–199 still DEFAULT_PENDING_AUTHOR); **AD-200–205 ANSWERED_BY_AUTHOR (21 Dec 2026, §2.1)**; **AD-206 ANSWERED_BY_AUTHOR (`ConstrainedEvolutionEventAlgebra` + named extensions)**; AD-207–211 new fail-closed defaults (§2.2) |
| Adoption            | No new premise adopted; **AD-97 = NOT YET**                                                                                                                                                                                                              |
| Rules               | Rules 1–169 carried (incl. correction locks C1–C24); Rules 170–181 added (§3.12); correction locks C25–C39 added (§3.13)                                                                                                                                 |
| Next pointer        | T8061                                                                                                                                                                                                                                                    |

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Mission

The structural chain under test is:

`native constrained state C_D → native evolution Φ_t → source-defined saturation χ_D → trigger surface Σ_D → (source-defined directional saturation data, if any) → fold direction → derived spatial reset/quotient map R_{D,q} → post-fold carrier C_{D−q} → retrigger/relaxation → event sequence {(q_i)} → N_events and q_eff → native Q-fibres and descent → A3 selector → finite spectral data → exceptional / SM representation objects → native action, spin lift, index, chirality, anomalies`. On the native CCDR branch, the source rule requires q_source = 1 per elementary event; the investigation must test whether a native derivation realises that rule.

This is a test programme. A missing arrow stays `ABSENT`, `NOT_DERIVED`, `UNDERDETERMINED` or `NO_GO_SCOPED`. Never replace a missing arrow with any of the following:

- a supplied metric, plane, eigenvector or trigger surface;
- an invented update, relaxation or selection law;
- a numerical ν, length, tolerance or threshold;
- renormalised exponents;
- fixture integration input;
- an inserted orbifold, action, spin lift or boundary condition;
- a preconstructed star;
- a hard-coded SM subgroup, hypercharge or target count.

**Primary theorem target — the native fold-event theorem and the compactification amount (ASAP).**

| Claim                                 | Statement (to prove exactly, under stated hypotheses)                                                                                                                                    | Status entering S99                                                    |
| ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- |
| E1 trigger existence                  | `Σ_D ≠ ∅` is reached by the native flow from admissible data                                                                                                                             | `TRIGGER_TIME_UNDERDETERMINED` (content law FIXTURE only, AD-189)      |
| E2 transversality                     | `χ̇ = dχ_x(F(x)) ≠ 0` on `Σ_D`, with tangential crossings typed separately                                                                                                               | not defined natively                                                   |
| E3 direction selection                | the fold direction follows from the event dynamics and the constrained second variation, not from a "most negative eigenvalue" convention                                                | `AXIS_SELECTION_RULE_ABSENT`; `NATIVE_ROUTE_UNDERDETERMINED` (AD-201)  |
| E4 quotient rank                      | `q_event` = coordinate-independent spatial fibre dimension of the actual reset/quotient map; distinguish source-prescribed rank from rank computed from a derived map | `q_source = 1` HARD_CORE; `q_event^native` not yet computed because the native reset map is absent |
| E5 post-fold constraint               | `R_{D,q}(Σ_D) ⊂ C_{D−q}` with all fields transported; native CCDR branch checks `q_source=1` and `C_{D−1}`                                                                                                                                | SOURCE_CONDITIONAL[GR_BULK, KK, circle, isometry, truncation] (S98 R5) |
| E6 next-event compatibility           | the next local asynchronous event is defined on the actual output `x⁺ = R_{D,q}(x⁻)` on `C_{D−q}`                                                                                                         | `RELAXATION_LAW_ABSENT`, `TIMING_ORDER_UNDERDETERMINED` (AD-202)       |
| H1 gauge-reduced homogeneous spectrum | after quotienting time-translation and coordinate rescalings, the homogeneous Bianchi-I linearisation has **no physical growing mode in either orientation** (n−2 neutral Kasner moduli) | new (§3.4); resolves the S98 scaling-dependence of `q_mode`            |
| G1 genericity                         | selection ties on `Σ_D` meet generic trajectories only on a measure-zero set unless the tie stratum is flow-invariant                                                                    | new (§3.6)                                                             |
| G2 tie-orbit uniqueness               | at an `S_m`-symmetric tie, every admissible axis choice gives post-fold states isometric up to relabelling                                                                               | new (§3.6)                                                             |
| K1 KK-fold gauge/chirality comparator | `q` sequential circle folds give a flat `T^q` with `Isom_0 = U(1)^q` (abelian); the even-dimensional flat-twisted chiral Dirac index vanishes under the stated flatness hypotheses. For odd q, do not call the odd-dimensional Dirac operator a chiral index; report the relevant eta/spectral-flow/boundary invariant separately if defined.                                                           | new (§3.10), EXTERNAL_THEOREM comparator                               |

**Exit criterion.** Each E1–E6 has its own verdict (NATIVE / SOURCE_CONDITIONAL / EXTERNAL_COMPARATOR / NOT_DERIVED / NO_GO_SCOPED). The compactification table (§3.3) separately reports `q_source`, `q_sat` (only when directional source data exist), `q_event^native` (only from a derived native reset map), comparator ranks, `N_events`, and `q_eff`, with provenance per entry. No GR comparator closes a native arrow. A missing directional law must remain explicitly missing.

**Parallel targets.**

- Cascade dynamics (§3.7).
- Q descent (§3.8).
- A3 selector and spectral bridge (§3.9).
- E8 completeness (§3.10).
- Chiral sector (§3.11).
- Connected SM graph (§3.12).

## 0.2 Hard-core invariants

1. Local asynchrony and the CCDR source rule are binding: `q_source = q_fold = 1` per elementary native event. This is a governing hard-core statement, not a computational value to insert into the event algebra or a dynamical derivation. Compute `q_event^native` only from an actual derived native reset map. Generic `q>1` maps must be representable in the investigation/comparator layer and terminalised as `HARD_CORE_TENSION[...]`; they never replace the native rule without explicit author adoption.
2. Several contracting axes (`q_shrink > 1`), several physical modes, or several tied axes are not by themselves a simultaneous multidimensional compactification. Distinguish: (a) multiple axes shrinking; (b) multiple directional saturation conditions reached at exactly the same first-event time; (c) one reset map removing several spatial directions; and (d) separate local events in different regions that happen at the same coordinate time. Only (c) contributes `q_event>1` for one local event.
3. Local saturation `χ_D^sat → 1` is retained. Saturation is not rank-one purity and not a fold direction. A scalar χ reaching one does not, by itself, encode the multiplicity of independently saturated spatial directions. Do not manufacture directional saturation data from a scalar trigger.
4. Selection ≠ dynamics (Rule 149); degenerate eigenspace ≠ simultaneous fold (Rule 152); genericity ≠ derivation (Rule 175).
5. No target-shaped constants in production code:
   - no `q = 1`;
   - no numeric `ν`, `ν_bulk`, `γ`, `f`, `c_W`, `τ`, length or tolerance;
   - no family count, SM subgroup, hypercharge, representation dimension or selected star.
6. No new physical premise. AD-97 = NOT YET.
7. STRICT governs; SPLIT_ALL separate.
8. Every ★ task gets a terminal verdict.
9. Provenance classes: `NATIVE`, `DERIVED`, `SOURCE_CONDITIONAL[quote]`, `EXTERNAL_THEOREM[citation; hypotheses checked]`, `DECLARED`, `TRIVIAL_WITNESS`, `BY_CONSTRUCTION`, `HARD_CORE`, `FIXTURE`, `PREMISE_SUPPLIED`, `CONDITIONAL`, `NUMERIC_WITNESS`, `EXTERNAL_COMPARATOR`. A general-mathematics test example (S3 standard representation, two-point triple, figure-eight graph) is `DECLARED`, never `NATIVE` (E27).
10. Never call any of the following by the name on the right:
    | This                    | is not                  |
    | ----------------------- | ----------------------- |
    | a numerical observation | a proof                 |
    | a fixture               | a native input          |
    | a census                | a selection             |
    | an invariant            | a selector              |
    | an index                | a family count          |
    | a cohomology group      | a physical multiplicity |
    | a GR comparator         | a CCDR law              |
11. A task is terminal only when its evidence and limitations are recorded. Permitted non-success terminals are not disguised successes. They include:
    - `NOT_RUN_RESOURCE_LIMIT`, `NOT_IMPLEMENTED_RESOURCE_LIMIT`;
    - `SOURCE_INPUT_MISSING`, `UNDERDETERMINED`;
    - `NO_GO_SCOPED`, `NOT_DERIVED`.
12. A class skeleton, empty operation, placeholder predicate, or `law(...)` text without executable domain validation is not implementation. The new algebra and every extension need at least one substantive vertical slice through the production pipeline, **on native or source-conditional CCDR input**, not only on declared test families.
13. Separate mathematical-core completion from breadth of implementation. Report completed, conditional, blocked and resource-limited task counts separately.
14. A native reset map is not the same object as a KK comparator reset. The source-prescribed one-direction rule `q_source=1` remains binding, while `q_event^native` is a result to compute from the native map or mark `NOT_COMPUTABLE[NATIVE_RESET_ABSENT]`.
15. Simultaneity is exact, not tolerance-based: event-time equality must be proved symbolically/algebraically or with certified exact root isolation. Near-coincident events are sequential unless exact coincidence is established. Spatially separated local events are never merged into one local event rank.

## 0.3 S98 baseline to be reproduced, not silently rewritten

**S98 terminals.**

- STRICT 0/9, SPLIT_ALL 1/9, FIXTURE 0/9.
- Terminal `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`.
- `COMMON_ORIGIN_NOT_DERIVED[fold→Q false, Q→A3 false, E8 chain false]`.
- Ledger: PROVEN 107, CONDITIONAL 21, UNDERDETERMINED 15, NOT_DERIVED 26, PATH_DEPENDENT_OR_NO_GO 1.

Carried results (reproduce; do not re-derive by assertion):

- **Rank theorem (T7749–T7770).**
  - R1 PROVEN: `2 ≤ q_shrink_fwd ≤ n−1`, `1 ≤ q_shrink_bwd ≤ n−2`; witnesses n = 3..10 in the checker; the op itself certifies only n = 3, exhaustive on 5 points.
  - R2 (E22): full log-time state `[[0, I], [0, −p𝟙ᵀ]]` (non-diagonalisable; eigenvalues 0 ×5, −1 ×1 at n = 3); `A = −I − p𝟙ᵀ` is the δH block; `G = diag(1/p)` is ONLY_INDEFINITE; `q_mode` depends on the scaling (δH vs δh = tδH).
  - R3: `q_fold = 1` HARD_CORE. R4: `q_eff ≤ D−4` SOURCE_ENDPOINT_RULE.
  - Identification lemmas: all NOT_IDENTIFIED.
  - Worked point `(−1/3, 2/3, 2/3)`: tie {2,3}, `AXIS_SELECTION_RULE_ABSENT`.
- **Branching.**
  - `fold-bifurcation-adm` = `REDUCTION_LINEAR_ONLY`, computed on `kasnerCircleTidal()`, see E23.
  - The S3 cluster is an actual nonlinear EBL calculation on a declared example.
  - Mode→fold: `MODE_FOLD_MAP_ABSENT`.
- **KK carrier (R5).**
  - `CARRIER_PRESERVED[K_{4,1}]`, SOURCE_CONDITIONAL[GR_BULK, KK, circle, isometry, truncation].
  - Example: `K_{5,0}: (−1/2, 1/2, 1/2, 1/2) → K_{4,1}: (1/3, 1/3, 1/3)`, `v = −2/3`, `G'_{σσ} = 2(d−2)/(d−3)`.
  - The op accepts **vacuum input only** (`d = 5..11`).
  - Not derived: vector fluctuations, massive tower, radius stabilisation, matter, truncation consistency.
- **Occupancy.** Box Hessian `diag(4t)` on `Σdy = 0`; the operator exists only with a `DECLARED_COMPARATOR` Euclidean log-extent metric; trigger-surface direction NOT_DEFINED; S50 extremum retired.
- **ν bridge.**
  - `NU_TRIGGER_CONDITIONAL[RVM, k=4→3, local collapse law absent]`.
  - `ν_eff = (8πG/3)(c + 2αH²/H_I²)`.
  - Homogeneous `NO_GO` for `ν_eff < 1/3`; source relation omits `3Hρ_m`.
- **Cascade.**
  - `CASCADE_RECURRENCE_PROVED[conditional]`, `r_i = A_pre/A_post`.
  - `Q_EFF_BOUND[min(D−4, j*)]`.
  - Timing three-branch; `RELAXATION_LAW_ABSENT`.
  - Only 2 of 4 declared selection rules implemented (E25).
- **Deformation.**
  - Comparator `A_F` separable (dim 24) ⇒ rigid (`HH^{≥1} = 0`).
  - Native: `NATIVE_DEFORMATION_NOT_DEFINED`; `Q_EXTENSION_NOT_DEFINED`.
- **Q.**
  - 16 complexes, 17 components (2 with a unique local Q plane), 13 shared fibres.
  - 277 candidates: 1 certified, 0 failing, 276 undecided.
  - Result: `GLUING_ABSENT` (E26).
- **A3.** Star 71 invariant tuple (sl5 stabiliser 0, u(5) commutant 1, class 20); `A3_NOT_SELECTED`; `A3_FINITE_MAP_NOT_DERIVED`.
- **E8.**
  - Jacobi verified on 2,511,496 triples.
  - 22/87 classes reach A2+A1.
  - `G_0`-classes in [68, 87] at the 4000-candidate cap.
  - 248 branching vector-like (BY_CONSTRUCTION, C25).
  - `EMBEDDING_NOT_DERIVED`.
- **Index.** `INDEX_ACTION_NOT_DEFINED`, `BOUNDARY_INDEX_NOT_DEFINED`, `INDEX_FAMILY_NOT_DEFINED`.

**S98 validation (reproduced by the audit from `session98.bundle` at S98-FINAL).**

- `check_independent98` 109/109.
- `verify_session98` 147/147; mutants 97/97.
- `reproduce98.sh`: regenerated tree equals committed tree.
- Maven: 9 chunks, 218 tests on groupimp tree `3a4937f9…`; `all1880` has a pre-existing NPE.
- CI_NOT_RUN.

## 0.4 Audit findings binding on S99 (from [`Session98_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession98_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session98_audit.md"))

**Mathematical/code findings (verified in the S98-FINAL source).**

- **E23 — tidal used as ADM.** `fold-bifurcation-adm` passes `CompactificationRankTheory.kasnerCircleTidal()` (diagonal `N_i(D−N_i)`, a tidal family) to `linearOnly(...)`. The rank theorem's `kasner_circle_spectral_flow` uses the same family. This violates C2 (tidal ≠ ADM linearisation).
- **E24 — fixture inside a production op.** `fold-index-family` hard-codes a vacuum Kasner point inside a production op (`CCDRFinitePathSession98Operations`, line 89) instead of consuming a typed carrier.
- **E25 — silent selection fall-through.** `CascadeRecurrence.select()` implements only `SHORTEST_EXTENT` and `BRANCH_SELECTED`. `LEAST_OCCUPANCY` and `SHORTEST_AT_TRIGGER` fall to `default: return -1`, reported as `SELECTION_RULE_NOT_DEFINED`. A declared-but-unimplemented rule must be typed `NOT_IMPLEMENTED`, not silently "not defined".
- **E26 — root-only Q certification.** `QStarStructureAnalysis` (line 31) certifies a pair only when both components have a Q basis **and** the shared vertex is the component root. The 276 undecided cases are a data-distribution artefact (no transported local data at non-root vertices), not a count of mathematical failures.
- **E27 — collapsed evidence and provenance.**
  - T7738, T7740, T7741, T7742, T7745, T7746 and T7747 all cite one Maven method (`bifurcationAlgebraSpectralFlowMorseIsotropyBranching`).
  - T7736 and T7739 share one label.
  - General-mathematics examples (S3, two-point, figure-eight) are labelled `NATIVE`.
- **E28 — legacy adapter route.** `fold-avalanche` still calls the legacy builder `FoldEventRankAnalysis.avalanche` (AD-205: reroute in S99).

**Structural points established by the audit (to be proved in S99, not assumed).**

- **H1 (gauge).**
  - δH ∝ p/t² solves the δH equation exactly: it is time translation `t → t+ε`.
  - Modes `δH = c/t` with `𝟙ᵀc = 0` and `pᵀc = 0` are the n−2 tangent moves on the Kasner sphere (neutral).
  - Constant δβ are coordinate rescalings.
  - So the S98 "q_mode is scaling-dependent" observation is a gauge artefact: the physical homogeneous growing-mode count is 0.
- **BKL check.** The Bianchi-II (BKL) Kasner transition `p₁' = −p₁/(1+2p₁)`, `p'_{2,3} = (p_{2,3}+2p₁)/(1+2p₁)` preserves `Σp = 1` and `Σp² = 1` exactly (symbolic check).
- **Billiard threshold.** Vacuum gravitational walls `1 + p_a − p_b − p_c > 0` (all distinct a, b, c) admit a Kasner solution only for spacetime `D ≥ 11`. A three-value ansatz gives min-wall 0.0485 at D = 11, and none for D ≤ 10 (consistent with Demaret–Henneaux–Spindel).
  - **Numerology firewall:** this coincidence with N ≤ 11 is never cited as an explanation.
- **KK landing.** For `K_{d,0} → K_{d−1,1}` along axis a: `p'_i = (p_i + p_a/(d−3)) / (1 + p_a/(d−3))`.
  - Folding the unique negative axis of `W1 = (−(n−2)/n, 2/n, …)` lands in the all-positive region for d = 5..11.
  - Folding a positive axis does not.
- **DeWitt metric.** On diagonal log-extents the DeWitt supermetric is `G(δβ,δβ) ∝ Σδβ² − (Σδβ)²`. It is Lorentzian; its null cone at the background is the Hamiltonian constraint; on volume-preserving variations it is Euclidean. So the S98 "declared" Euclidean metric is derivable SOURCE_CONDITIONAL[GR_BULK].

**Public tree (7th consecutive session).**

- Live head: `bc3a78ded10a834bfa192e0b0dd038c289ed01b1` ("upd", 21 Dec 08:48 +0200, parent `dce43eb2`, tree `29a7d57c…`). It carries the S98 code; the groupimp tree is identical to S98-FINAL.
- 41 paths are missing:
  - `.gitattributes`;
  - 10 S97 `docs/audit/*` documents;
  - `SST96_LAYERED_STRUCTURAL_THEOREM.md` and `SST98_GATES.md`;
  - `docs/audit/evidence/session97/**` (22 files);
  - `inputs/Session92/93/96_audit.md`;
  - prompts SESSION93/94/97.
- It also has a stale `.gitignore`, a tracked `mathematics-coverage.json`, `pax_global_header`, and 116 mode changes.
- Repair by a two-parent merge.
- `PUBLIC_FIX_S98_missing_paths.zip` (audit) contains the exact files.

## 0.5 Correction lock carried (binding)

C1–C24 remain binding verbatim (S97 C1–C12; S98 C13–C24). In short:

- tidal ≠ ADM linearisation;
- Kasner fixes no content law;
- `γ_(k,q)`; stage-indexed `f_i`, `γ_i`, `r_i = A_pre/A_post`;
- three timing orders;
- discrete transport ≠ Kato;
- supermodularity ≠ finiteness;
- Kempf = HN gated by model equivalence;
- support ≠ carrier;
- builders ≠ algebras;
- `K_{d,m}` with d = spacetime;
- full scalar transport and field metric;
- denominator positivity from the full constraint;
- nonlinear residual for branching;
- finite-group scope;
- `S_{m−j}×S_j` not complete;
- ADM state coordinates explicit;
- RVM continuity complete;
- positive measure ≠ PSD Hessian;
- free action ⇒ regular-representation character, not zero index;
- no E8 completeness without exhaustive parametrisation.

New locks C25–C39 are in §3.13.

## 0.6 Negative results are valid

Valid terminals include:

- **Event:** `FOLD_EVENT_THEOREM[E1..E6 verdicts]`, `MODE_FOLD_MAP_ABSENT`, `NO_GO_SCOPED[homogeneous: no physical unstable mode]`, `NO_MAP_THEOREM[...]`, `HARD_CORE_TENSION[...]`.
- **Trigger, direction and metric:** `TRIGGER_TANGENTIAL`, `DIRECTION_RULE_NOT_DERIVED`, `NATIVE_ROUTE_UNDERDETERMINED`, `KINETIC_METRIC_SOURCE_CONDITIONAL[GR_BULK]`.
- **Cascade:** `RELAXATION_LAW_ABSENT`, `TIMING_ORDER_UNDERDETERMINED`, `SELECTION_RULE_NOT_IMPLEMENTED[...]`.
- **Q:** `GLUING_ABSENT`, `GLUING_CERTIFIED_LOCAL[1 case]`, `DESCENT_OBSTRUCTED[cocycle]`.
- **A3 / spectral:** `A3_NOT_SELECTED`, `A3_FINITE_MAP_NOT_DERIVED`.
- **E8:** `E8_CARRIER_CLASSIFICATION_PARTIAL`, `E8_CLASSIFICATION_EXHAUSTIVE[scope]`.
- **Chiral sector:** `CHIRALITY_NOT_DERIVED`, `KK_ABELIAN_VECTORLIKE_NO_GO[comparator]`, `INDEX_ACTION_CONDITIONAL[KK circle]`.
- **Integration:** `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`.

---

## 0.7 Execution priority and resource discipline

The 170-task allocation is a tracking and evidence contract, not permission to overclaim. Execute in this order, without dropping or renumbering tasks:

1. **Mathematical core (Block B, then C):**
   - preflight and preregistration;
   - `ConstrainedEvolutionEventAlgebra` vertical slice on the GR_BULK Bianchi-I/Kasner–scalar system;
   - H1 gauge-reduced spectrum;
   - DeWitt kinetic metric;
   - transversality;
   - E1–E6 verdicts;
   - the `q_event`/`N_events`/`q_eff` table;
   - genericity / tie-orbit;
   - the GR comparator suite;
   - cascade retrigger on the post-fold carrier;
   - AD-205 reroute.

   These are the primary deliverables.
2. **Extension vertical slices:**
   - Q transport and one certified shared-vertex gluing;
   - the native A3 selector signature;
   - the E8 exhaustive parametrisation;
   - KK-circle native action and spin lifts.

   Broader operations may be individually terminalised `NOT_IMPLEMENTED_RESOURCE_LIMIT` rather than stubbed.
3. **Integration and release:** same-run typed SST-99, regression, verification, release.

At each block boundary, publish a compact capacity ledger:

- tasks completed with evidence;
- tasks conditional;
- exact no-gos;
- source-blocked;
- resource-limited.

Do not polish release prose while a core claim is unverified. Do not sacrifice a reproducible release to force a mathematical closure. The 170 task IDs remain contiguous and each receives one terminal status.

# 1. INPUT STATE, PREFLIGHT, AND PROVENANCE

## 1.1 Mandatory source order

1. Fetch the live branch; record full SHA, tree, parents, time and dirty state. Expected `bc3a78de…` (tree `29a7d57c…`); refresh, do not assume.
2. Verify `session98.bundle` and `RELEASE_S98.json`.
   - Bundle sha256: `89c4806941926613bb7c67825054636eb6be11f822fc9167c045b70ef76b4303`.
   - Refs: session80–86 and 88–98, plus `session97-wip` `5196969d…`. Session87 is void (AD-86).
   | Tag         | Commit                                                                                                                  |
   | ----------- | ----------------------------------------------------------------------------------------------------------------------- |
   | S98-MERGE   | `546599170b97d92cddf60c1a9c3a52ff20ec48ac`                                                                              |
   | S98-PREREG  | `d773f685e67a5ffff82f7ab408bb17c0546a9e3c`                                                                              |
   | S98-FLOW    | `7d1542de13c3ce7bf85f9c26f82c4a3237e45052`                                                                              |
   | S98-RESULTS | `e1ae82d50c518e014c29db0a21bb459f04b0330d`                                                                              |
   | S98-VERIFY  | `d1f7edc53e5b53175eccdab90fbd8ad6d4c6618d`                                                                              |
   | S98-FINAL   | `f06095c07cc1db13bf6ca99c9a263d531f3fe60f`, tree `6d9c97f7e8f3323a2d26af4afb916b7b31fcef2a` (groupimp tree `3a4937f9…`) |
3. Read the following; missing inputs are recorded, never synthesised:
   - `SESSION98_HANDOFF.md`, `SESSION98_REPORT_T7721_PLUS.md`;
   - `CORRECTIONS_S98.md`, `RANK_THEOREM_S98.md`, `CARRIER_KK_S98.md`, `NU_BRIDGE_S98.md`, `NEW_ALGEBRAS_S98.md`, `SST98_GATES.md`, `AUTHOR_QUESTIONS_S98.md`;
   - [`Session98_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession98_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session98_audit.md") (input `docs/audit/inputs/Session98_audit.md`) and `docs/audit/inputs/Session90–97_audit.md`.
4. Reproduce S98 verification at S99-MERGE (T7895) before any change.
5. Inventory every class/operation in §6.2 before editing.
6. Quote the CCDR source for:
   - χ_k, `U_a`, `c_W`;
   - §3.7.1 (one spatial direction; frame `e_0…e_{k−1}`; induced metric `h_ab`; KK tower `m_n ∼ n/r(n_k)`);
   - line \~273 (orientation, monotone reduction);
   - line \~341 (endpoint rule, N ≤ 11);
   - line \~1403 (k = 4 → 3 BH formation);
   - §1.3 RVM and lines \~15/21/77/519.

   Also record, as `SOURCE_INPUT_MISSING` where absent:
   - any nonlinear local update/evolution law;
   - any kinetic/variational structure for occupancy;
   - any relaxation criterion;
   - any next-axis selection law.

   Numeric values are quoted but firewalled.
7. Freeze the S99 preregistration before any production `src/main` edit. If probing precedes it, disclose it and **include every cited ref in the bundle**.

## 1.2 S98 terminal ledger carried into S99

| Area        | Carried state                                                                    |
| ----------- | -------------------------------------------------------------------------------- |
| Rank        | four quantities distinct; `q_fold` HARD_CORE; `q_eff ≤ min(D−4, j*)` conditional |
| Mode→fold   | absent; ADM op linear-only, on the wrong (tidal) family (E23)                    |
| Carrier     | KK `K_{d,0} → K_{d−1,1}` source-conditional; non-vacuum input unsupported        |
| Occupancy   | operator only with a declared metric; direction undefined                        |
| ν           | conditional at k = 4 → 3 only; homogeneous NO_GO                                 |
| Cascade     | recurrence, not dynamics; 2/4 selection rules                                    |
| Q           | 1/277 certified (root-only rule)                                                 |
| A3          | recognised, not selected                                                         |
| E8          | partial, bounded                                                                 |
| Index       | no native action                                                                 |
| Integration | 0/9 STRICT, 1/9 SPLIT_ALL                                                        |

## 1.3 Provenance and exactness

Every output record carries:

- operation ID and input carrier;
- assumptions, source quote ID, domain predicate;
- exact/numeric status and certificate;
- falsifier;
- provenance class and dependency IDs;
- terminal status;
- run ID, input hash and result hash.

Arithmetic and external theorems:

- Use exact arithmetic (ℚ, number fields, exact algebraic numbers) for all finite statements.
- Use certified intervals for transcendental quantities (e.g. retrigger times defined by transcendental equations).
- Every `EXTERNAL_THEOREM` or `EXTERNAL_COMPARATOR` record lists the citation, the exact hypotheses, and an exact check of each hypothesis on the instance.

---

# 2. DECISION LEDGER — AD-200–211

## 2.1 AD-200–206: answered by the author (21 December 2026) — binding

| Decision                                                 | Author answer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        | Operational consequence                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| -------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **AD-200 — Mode → fold map**                             | **KEEP ABSENT.** Do not adopt a map from ADM mode count to fold count.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | `MODE_FOLD_MAP_ABSENT` stands. Investigate three distinct routes: (i) a genuine nonlinear CCDR update law; (ii) a full nonlinear GR/Bianchi-I comparator with its assumptions identified; (iii) a theorem that the map cannot be defined from the available native data. Only (i) can close the native arrow.                                                                                                                                                                                                                         |
| **AD-201 — Occupancy inner product and trigger surface** | **SUPPLY NEITHER BY CONVENTION.** Do not adopt the Euclidean comparator metric or revive the S50 extremum.                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | Derive the metric from the source kinetic/variational structure and restrict it to the true constraint tangent space; report inertia (it may be indefinite). Derive `Σ_D = {χ_D^sat = 1}` from the native saturation law. The crossing direction comes from the evolution law and `dχ`, not from an eigenvector convention. Default `NATIVE_ROUTE_UNDERDETERMINED`.                                                                                                                                                                   |
| **AD-202 — Cascade relaxation law**                      | **KEEP THREE BRANCHES.**                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | Derive the post-fold evolution and a source-defined relaxation criterion; compute retrigger and relaxation times on the same post-fold trajectory. Until then, `RELAXATION_LAW_ABSENT` and `TIMING_ORDER_UNDERDETERMINED`. Retrigger-before-relaxation may conditionally support a rapid cascade, never as the native law.                                                                                                                                                                                                            |
| **AD-203 — Local Q data at shared vertices**             | **INVESTIGATE ONLY.**                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | Do not manually supply the 276 outcomes or assume Q-planes. Extend local Q to non-root vertices from native incidence and transport data; test path independence and exact intertwining. First success criterion: **one nontrivial certified shared-vertex case** with complete local data and a verified composition law; then scale. `GLUING_ABSENT` stays until then.                                                                                                                                                              |
| **AD-204 — E8 budget versus completeness**               | **PROOF BEFORE BUDGET EXPANSION.** 4000 stays an exploratory cap.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | First prove an exhaustive parametrisation of the admissible carrier class; then enumerate representatives, decide `W_0`- and `G_0`-equivalence separately, and certify stabilisers/centralisers. If only root-generated carriers are covered, prove that every admissible carrier is conjugate to one, or keep the non-regular cases explicitly outside the theorem. The vector-like 248 result is a real obstruction for that channel; other representations/graded embeddings only from native data. E8 stays PARTIAL until proved. |
| **AD-205 — Reroute the adapter**                         | **YES.**                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | `fold-avalanche` delegates to `fold-cascade-recurrence` through MathTool/typed flow. There are six acceptance tests (T7948–T7949). Byte identity is a regression property, not proof that the event law is native.                                                                                                                                                                                                                                                                                                                    |
| **AD-206 — New/extended algebras**                       | **YES.** Add `ConstrainedEvolutionEventAlgebra` (carrier `ConstrainedEvolutionSystem`), mandatory, first. Extend in place: (a) `FiniteCategoryAlgebra` + `TannakianReconstructionAlgebra` (Q descent); (b) `ReductiveIncidenceInvariantAlgebra` (A3 selection); (c) `RootSystemAlgebra` + `ExceptionalLieRepresentationAlgebra` + `MatrixLieRepresentationAlgebra` (E8 classification); (d) `SpinGeometryAlgebra` + `EquivariantIndexAlgebra` + `LocalBRSTCohomologyAlgebra` (chiral sector); (e) `SpectralTripleDeformationAlgebra` + `FiniteDiracModuliAlgebra` (spectral bridge). | `LocalQSystemAlgebra` or `RootSubsystemOrbitAlgebra` only if a written proof shows the existing carrier cannot represent the object (T7966, T8006). The new ops must consume native/source-conditional carriers. Acceleration must come from native input carriers and bridges, not from op count.                                                                                                                                                                                                                                    |

AD-195–199 remain DEFAULT_PENDING_AUTHOR with their S98 defaults (orientation; KK reading; ν vs ν_bulk; cited external theorems; release reproducibility). They are not reopened.

## 2.2 AD-207–211: new fail-closed defaults

| Decision                                    | Default                                                                                                                                                                                                                                                                                                                                                                        | Consequence                                                                                     |
| ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------- |
| **AD-207 — GR comparator suite**            | Bianchi-II/BKL transition, cosmological-billiard wall stability (Demaret–Henneaux–Spindel; Damour–Henneaux–Nicolai) and scalar quiescence (Belinskii–Khalatnikov; Andersson–Rendall) are `EXTERNAL_COMPARATOR` only, with hypotheses checked. They never close a native arrow. The D ≥ 11 billiard threshold is firewall-flagged, never an explanation of N ≤ 11.              | Block B §3.5, Block C.                                                                          |
| **AD-208 — DeWitt kinetic metric**          | The DeWitt supermetric derived from the Einstein–Hilbert action (plus the field-space metric of transported scalars) is `SOURCE_CONDITIONAL[GR_BULK]`. It is derived from an action, not a convention, so it is consistent with AD-201. It may convert Hessians to operators only inside the GR_BULK branch; the native occupancy metric stays `NATIVE_ROUTE_UNDERDETERMINED`. | §3.4. Question to author: may the GR_BULK kinetic metric govern the occupancy second variation? |
| **AD-209 — KK circle action and spin lift** | The U(1) isometry of the folded circle (S98 R5 hypothesis "circle, isometry") is a `SOURCE_CONDITIONAL[KK, circle]` native action candidate for the index. The two spin structures (periodic / antiperiodic) are a datum; both are reported, neither chosen.                                                                                                                   | Block G.                                                                                        |
| **AD-210 — Vinberg conjugacy theorem**      | For semisimple elements of a Cartan subspace `c ⊂ g_1` of a θ-group, `G_0`-conjugacy ⇔ `W(c)`-conjugacy (Vinberg 1976). It is used as `EXTERNAL_THEOREM` with every hypothesis checked, and only for carriers proved semisimple in `c`. Nilpotent/mixed carriers stay outside.                                                                                                 | Block F.                                                                                        |
| **AD-211 — Tie-orbit uniqueness**           | At an `S_m`-symmetric tie, uniqueness of the post-fold state up to relabelling is recorded `CONDITIONAL`. It removes the tie ambiguity only up to isometry. It is not a selection rule for untied cases and not a derivation of `q_event = 1`.                                                                                                                                 | §3.6.                                                                                           |

## 2.3 Adoption and unresolved decisions

No default is an adoption. AD-97 = NOT YET. AD-85 pending. AD-166–172, AD-180–186 and AD-195–199 remain as recorded. New questions start at **AD-212**.

---

# 3. MATHEMATICAL TARGETS AND CORRECTIONS

## 3.1 New algebra — `ConstrainedEvolutionEventAlgebra` (first, mandatory, AD-206)

**Carrier `ConstrainedEvolutionSystem`** (package `mathematics/analysis` or `mathematics/topology`, next to `CompactificationRankTheory`):

| Component             | Content                                                                                                                      |
| --------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| state                 | coordinates over ℚ (e.g. log-extents β, momenta/rates, scalar fields, region content), with dimension labels `K_{d,m}` (C13) |
| spatial configuration | `X_D` and spatial projection/fibration `π_D` over the non-spatial state/base, with source provenance; `ABSENT` if the source does not define one (never infer spatial rank from phase-space dimension) |
| constraints           | polynomial `h_j(x) = 0` (Hamiltonian, sum rules, volume normalisation); provenance per constraint                            |
| vector field          | `F` polynomial or rational in `(x, ln t)` / log time; provenance                                                             |
| kinetic metric        | `G` with provenance (`NATIVE`, `SOURCE_CONDITIONAL[GR_BULK]`, `DECLARED_COMPARATOR`, `ABSENT`)                               |
| saturation functional | `χ_D` with provenance (`FIXTURE` content law allowed only as FIXTURE, AD-189) |
| directional saturation data | optional source-defined direction-resolving object (e.g. source-defined subspace/projector/family/operator); provenance and transformation law mandatory; `ABSENT` if only scalar χ is supplied |
| reset map             | general candidate `R_{D,q}` with explicit domain, codomain, spatial fibration map, fibre data and provenance; native reset remains `ABSENT` unless source-derived; comparator/fixture maps are separate |
| source rank rule       | `q_source = 1` as HARD_CORE provenance from CCDR §3.7.1; stored as a source assertion, never as an algorithmic rank result |
| relaxation datum      | `ABSENT` unless source-derived                                                                                               |

**Domain predicate (executable, never `x -> true`):**

- dimensions consistent;
- constraints polynomial over ℚ;
- `F` defined on the regular part of `C_D`;
- **constraint preservation certified** — `L_F h_j ∈ ⟨h_1,…,h_k⟩` (ideal-membership certificate reusing `RationalMultivariatePolynomialAlgebra`), or an explicit failure record;
- provenance present for every component.

**Operations (17 total):** 15 S98-reused operations plus the two new source-aware operations `spatial-fibration` and `directional-saturation-data`.

- `constraint-manifold`: Jacobian rank, regular locus, tangent basis.
- `constraint-preserving-vector-field`: ideal-membership certificate.
- `native-kinetic-metric`: typed provenance; derivation record when derived from an action; inertia on the constraint tangent space.
- `constrained-hessian`: second variation restricted to `T C_D`; bilinear form + inertia; operator only with a metric of recorded provenance (C22).
- `nonlinear-flow`: exact flow when integrable in closed form (Kasner, Kasner–scalar, Bianchi II); otherwise certified enclosure or `NOT_INTEGRABLE_EXACTLY`.
- `saturation-functional`.
- `trigger-surface`: `Σ_D = {χ = 1} ∩ C_D`, regularity `dχ ∉ span(dh_j)`.
- `spatial-fibration`: validate/transport `X_D` and `π_D`; return `SPATIAL_FIBRATION_ABSENT` if not source-defined.
- `directional-saturation-data`: expose only source-supplied direction-resolving data; derive its active subspace and first-hitting-time data where possible; otherwise return `DIRECTIONAL_SATURATION_DATA_ABSENT`.
- `event-transversality`: sign of `χ̇ = dχ(F)` on `Σ_D`; tangential points typed.
- `fold-direction`: from `dχ`, `F` and the constrained second variation; no "most negative eigenvalue" convention; `DIRECTION_RULE_NOT_DERIVED` when no native rule.
- `fold-reset-map`.
- `post-fold-carrier`.
- `relaxation-dynamics`.
- `retrigger-time`: `τ_retrig = inf{t>0 : χ_{D−q}(Φ_t(x⁺))=1}` on the actual output carrier `C_{D−q}`; exact root isolation or certified interval.
- `event-sequence`: composition with typed stop reasons.
- `simultaneous-event-rank`: distinguish directional saturation multiplicity `q_sat` from reset-map rank `q_event`; compute exact first-hit simultaneity, tie strata/codimension and flow invariance only where source-defined directional data exist. Never infer `q_event` from `q_sat`.

**Laws:**

- `L_F h ∈ ⟨h⟩` (constraint preservation);
- autonomous flow group law `Φ_{s+t} = Φ_s ∘ Φ_t`, or the non-autonomous composition law `Φ_{t,s} = Φ_{t,u} ∘ Φ_{u,s}` with explicit time arguments; do not apply the autonomous law to `F(t,x)`;
- a candidate reset satisfies `R_{D,q}(Σ_D) ⊂ C_{D−q}`; the native CCDR branch additionally checks the source requirement `q_source=1` and codomain `C_{D−1}`;
- transversality implies local uniqueness of the crossing time under the stated regularity hypotheses;
- `q_event` is invariant under carrier diffeomorphisms preserving the spatial fibration; report stratum-dependent fibre dimensions if the map rank is not constant;
- the rank is spatial: phase-space variables, momenta, gauge/time variables and scalar-field variables are not counted as removed spatial dimensions.

It reuses:

- `RationalMultivariatePolynomialAlgebra`, `RationalPolynomialMapAlgebra` and `PolynomialDifferentialFormAlgebra` (constraints, vector fields, Lie derivatives);
- `OperatorEvolutionAlgebra` and `MatrixSpectralOperations` (linearisations);
- `EquivariantBifurcationAlgebra` (symmetric ties);
- `KaluzaKleinReduction` / `FoldTransportDynamics` (reset map).

There is no parallel engine.

**Instances (vertical slices).**

- (I1) GR_BULK Bianchi-I vacuum and Kasner–scalar `K_{d,m}` systems (SOURCE_CONDITIONAL[GR_BULK]).
- (I2) the Bianchi-II comparator system (EXTERNAL_COMPARATOR).
- (I3) the CCDR fold system: native `χ` quoted; content law FIXTURE; reset = KK conditional; direction and relaxation ABSENT.

The S98 declared families (S3 cluster etc.) stay as `DECLARED` unit tests only. Any general q-rank toy map is also `DECLARED`/comparator evidence and cannot close a native CCDR arrow.

## 3.2 The native fold-event theorem (E1–E6)

For each part, record separately:

- the native status (CCDR source alone);
- the source-conditional status (GR_BULK/KK);
- the comparator status (GR nonlinear);
- the exact missing object.

| Part | Required statement                                                                                                                                              | Expected verdict range                                                          |
| ---- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------- |
| E1   | the trajectory from admissible data reaches `Σ_D`; time bracketed exactly                                                                                       | FIXTURE-conditional only (content law, AD-189); native `UNDERDETERMINED`        |
| E2   | `χ̇ ≠ 0` on the reached point; sign per orientation                                                                                                             | computable on FIXTURE; `TRIGGER_TANGENTIAL` cases typed                         |
| E3   | direction derived from source-supplied `dχ`, `F`, directional saturation data (if any), and the constrained second variation on `T C_D` with a metric of recorded provenance | native `DIRECTION_RULE_NOT_DERIVED` unless the required source objects exist; GR_BULK candidates remain conditional |
| E4   | compute `q_event` as the spatial fibre dimension of the actual reset/quotient map, coordinate-free and possibly stratum-dependent; `rank(I−dR)` is diagnostic only under a declared pre/post identification | `q_source=1` HARD_CORE; `q_event=1` BY_CONSTRUCTION only for the one-circle KK map; native `q_event^native` remains uncomputed until a native reset is derived |
| E5   | `R_{D,q}(Σ_D) ⊂ C_{D−q}`, with full constraint and all retained scalar/field/moduli data transported; on the native CCDR branch check `q_source=1` and `C_{D−1}`                                                                                 | SOURCE_CONDITIONAL[GR_BULK, KK, circle, isometry, truncation]                   |
| E6   | next event defined from `x⁺ = R_D(x⁻)`; retrigger/relaxation compared on the same trajectory                                                                    | `RELAXATION_LAW_ABSENT`; three branches                                         |

**No-map theorem route (AD-200 iii).** Prove `NO_MAP_THEOREM` if the quoted source data (`χ`, §3.7.1, hard core, endpoint rule) admit two inequivalent reset/direction maps consistent with every quoted source constraint. Prefer an exact pair with the same prescribed rank `q_source=1` but different admissible axis/reset choices: this demonstrates that the source rank rule does not determine the event direction or reset law. If proposing different-rank maps, explicitly show why each remains consistent with the exact §3.7.1 wording; do not use such a pair to erase the explicit one-direction hard core. An exact pair is sufficient to establish non-uniqueness of the map, not to prove that the native dynamics has `q>1`.

## 3.3 Compactification amount — `q_event`, `N_events`, `q_eff`

| Quantity | Definition | S99 target | Provenance |
|---|---|---|---|
| `q_source` | rank prescribed by CCDR §3.7.1 per elementary native event | `1` | HARD_CORE; source assertion, not a derived result |
| `q_sat` | dimension/multiplicity of independently direction-resolved saturation at the same first local event | compute only if source-defined directional data exist; otherwise `DIRECTIONAL_SATURATION_DATA_ABSENT` | NATIVE / SOURCE_CONDITIONAL / ABSENT per input |
| `q_event^native` | spatial fibre dimension of an actually derived native reset/quotient map | derive, or `NOT_COMPUTABLE[NATIVE_RESET_ABSENT]`; compare with `q_source=1` | NATIVE / DERIVED / UNDERDETERMINED; never inserted from the hard core |
| `q_event^cmp` | spatial fibre dimension of an explicit GR/KK/comparator reset map | compute per map; circle reset is 1 by construction; general `q` maps are comparison objects | SOURCE_CONDITIONAL / EXTERNAL_COMPARATOR / BY_CONSTRUCTION |
| `N_events` | number of successfully completed local events along a specified event history | `≤ D−4` under the one-direction hard core; actual value requires E1/E6 at every post-event carrier | SOURCE_ENDPOINT_RULE bound; actual count conditional on event dynamics |
| `q_eff` | total spatial dimensions removed along one specified event history, `q_eff = Σ_{i=1}^{N_events} q_i` | `≤ D−4` (D=10: at most 6; not predicted) | exact accounting identity plus endpoint bound; per-stage provenance |
| `q_shrink`, `q_mode^phys` | shrinking directions and gauge-reduced physical modes | carried separately from S98/H1 | not identified with `q_sat`, `q_event`, `N_events` or `q_eff` |

Consequences and required tests:

- On the native hard-core branch, if every actual event map is proved to have `q_i=q_source=1`, then `q_eff=N_events`. This is an identity conditional on the event maps, not a prediction of `N_events`.
- For comparator or exploratory variable-rank histories, retain `q_eff=Σq_i`; do not equate it with `N_events`.
- **Multi-direction test.** Compute the dimension of the active directional saturation subspace and exact coincidence of first-hit times, where source-defined directional data exist. Then compute the spatial fibre rank of the actual reset map independently. A `q_sat>1` result does not prove `q_event>1`; a `q_event>1` comparator is `HARD_CORE_TENSION`, not adopted.
- If only scalar χ exists, do not split it into invented χ_a or assign eigen-directions. Report directional multiplicity as absent/underdetermined.
- Distinguish one local event removing q dimensions from q independent one-dimensional events, and from separate local events in different regions that occur at the same coordinate time.
- **Direct versus sequential.** Compare direct `T^q` reduction `K_{d,m} → K_{d−q,m+q}` with q sequential circle folds on the same full field content. Include all torus shape/off-diagonal moduli and KK vectors before specifying a truncation; a q-radion-only comparison is allowed only with an explicit consistent diagonal truncation. Report equality/difference of the reduced actions, field-space metrics, constraints and post-event carriers.

## 3.4 Homogeneous spectrum, gauge and kinetic metric (Bottlenecks A/B)

**H1 (to prove for general n).** Bianchi-I vacuum, lapse 1: `δḢ = −δH/t − p(𝟙ᵀδH)/t`, with linearised constraint `(𝟙ᵀδH − pᵀδH)/t = 0`, equivalently `(𝟙−p)ᵀδH=0`. Keep the common `1/t` factor on both sides; do not write `𝟙ᵀδH/t = pᵀδH`.

1. The `p`-mode `δH = −εp/t²` is time translation (exact).
2. Modes `δH = c/t` with `𝟙ᵀc = 0`, `pᵀc = 0` (dimension n−2) move along the Kasner sphere (neutral).
3. Constant δβ are coordinate rescalings.
4. Hence, in gauge-invariant relative variables, the physical homogeneous growing-mode count is 0 in both orientations.
5. Consequence: `NO_GO_SCOPED[homogeneous Bianchi-I: no physical instability; a fold instability, if any, is inhomogeneous, curvature-driven (walls) or nonlinear]`. This strengthens AD-200.

Also re-derive E22 in this gauge language and repair E23.

**Kinetic metric (AD-201/AD-208).**

- Derive the DeWitt supermetric from the Einstein–Hilbert action on diagonal metrics: `G(δβ,δβ) ∝ Σδβ_i² − (Σδβ_i)²`, plus the transported scalar block `G_AB` (C14).
- Report its signature (Lorentzian).
- Show that the Hamiltonian constraint is its null cone.
- Show that its restriction to volume-preserving variations is Euclidean.
- Relabel the S98 `DECLARED_COMPARATOR` metric as `SOURCE_CONDITIONAL[GR_BULK]` only if the identity is exact.
- Compute the constrained occupancy Hessian per branch with this metric (inertia reported).
- The native metric stays `NATIVE_ROUTE_UNDERDETERMINED`.

## 3.5 GR nonlinear comparator suite (AD-207; EXTERNAL_COMPARATOR)

1. **Bianchi II exact transition.** The exact Taub/Bianchi-II solution gives the BKL Kasner map `p₁' = −p₁/(1+2p₁)`, `p'_{2,3} = (p_{2,3}+2p₁)/(1+2p₁)` on the axis with `p₁ < 0`.
   - Prove the constraints are preserved and give the selected axis.
   - Classify it as a **bounce** event (no dimension removed).
   - Give the higher-n wall-reflection form in the DeWitt metric.
2. **Billiard walls.** Vacuum symmetry walls `β_b − β_a` and gravitational walls `α_{abc}(β) = 2β_a + Σ_{e∉{a,b,c}} β_e`. On Kasner, stability ⇔ `1 + p_a − p_b − p_c > 0` for all distinct a, b, c.
   - Give an exact rational witness for D = 11.
   - Give the non-existence for D ≤ 10 as EXTERNAL_THEOREM with hypotheses.
   - Firewall-flag the threshold.
3. **Scalar quiescence.**
   - d = 4 Kasner–scalar: all `p_i > 0` region is stable (Andersson–Rendall).
   - General d: dilaton-shifted walls.
4. **KK landing lemma.** Give the exact region of `(p, a)` with `p'_i > 0` for all i, i.e. `p_i > −p_a/(d−3)`. Note the **truncation caveat**: the untruncated D-dim billiard is unchanged by reduction (KK-vector walls), so quiescence after a fold holds only in the truncated sector.
5. **Comparator mapping.** Record which of E1–E6 the comparator supplies. None is native.

## 3.6 Genericity and tie-orbit (supports, never derives, the hard core)

- **G1.** Let `S : Σ_D → 2^{axes}` be a selection functional with tie set `T = {|S| ≥ 2}` of codim ≥ 1 in `Σ_D`. Generic trajectories cross `T` on a measure-zero set of initial data, unless `T` is flow-invariant. Tied Kasner/extent strata are flow-invariant. State the hypotheses (C¹ flow, transversality) exactly; a numerical sweep is not a proof.
- **G2.** At an `S_m`-symmetric tie, all choices of axis give post-fold states related by the residual symmetry, hence isometric. Prove this on the KK carrier map, including scalar/field metric, and on the worked point `(−1/3, 2/3, 2/3)`.

Label: `CONDITIONAL` (AD-211). Neither G1 nor G2 is a native selection rule or a derivation of `q_event = 1`.

## 3.7 Cascade dynamics (Bottleneck C)

1. Repair E25.
   - Implement `SHORTEST_AT_TRIGGER` on the trigger surface.
   - Implement `LEAST_OCCUPANCY` only with a defined occupancy functional on the post-fold carrier; otherwise type it `SELECTION_RULE_NOT_IMPLEMENTED[...]` / `UNDERDETERMINED`.
   - No silent `-1`.
2. Extend `fold-kk-reduce` to non-vacuum `K_{d,m}` input (scalar exponents and field metric transported) and iterate to `K_{4,D−4}`.
3. On the actual post-fold state `x⁺ = R(x⁻)`:
   - evolve `Φ_t`;
   - transport the region;
   - evaluate `χ_{D−1}` (FIXTURE content law);
   - compute `τ_retrig` exactly or as a certified interval, in both orientations.
4. Relaxation: search the source; `RELAXATION_LAW_ABSENT` unless a source criterion exists. GR attractor behaviour is EXTERNAL_COMPARATOR only.
5. Three timing branches, evaluated with the computed `τ_retrig`. Conditional `N_events` per branch; first-undershoot versus re-saturation checked exactly.
6. AD-205 reroute with six acceptance tests.

## 3.8 Q descent at shared vertices (Bottleneck D; AD-203)

1. Decide (T7966) whether `FiniteCategoryAlgebra` / `TannakianReconstructionAlgebra` carriers can represent local Q-fibres and their transport. Only a written negative proof licenses a `LocalQSystemAlgebra`.
2. Add these ops:
   - `local-q-fibre`;
   - `q-plane-transport` (S97 `DISCRETE_PROJECTOR_TRANSPORT` along in-component paths from the root to any vertex);
   - `overlap-intertwiner`;
   - `cocycle-obstruction`;
   - `shared-vertex-descent`;
   - `global-q-descent`.
3. Path independence: in-component holonomy must be identity, or record a typed obstruction.
4. Recompute the 13 shared fibres with transported data. Build exact intertwiners, test compatibility with the local Q operation, and test compositions on overlap triangles.
5. **First target:** one nontrivial certified shared-vertex gluing with complete local data and a verified composition law. Only then scale to all 277 candidates.
6. Global descent object or exact cocycle obstruction.

## 3.9 A3 selector and spectral bridge (Bottleneck E)

**`ReductiveIncidenceInvariantAlgebra` extension.**

- Add these ops:
  - `native-fold-q-selector`;
  - `equivariant-star-map`;
  - `hilbert-mumford-certificate`;
  - `kempf-optimality`;
  - `stable-orbit-uniqueness`.
- The selector consumes the typed event history (Block B/C) and Q descent result (Block D).
- The production code must not reference star 71 or any star index.
- Prove equivariance and orbit uniqueness. Then apply the HM/Kempf certificates to the actual image.
- An invariant that distinguishes star 71 is not a selector.

**`SpectralTripleDeformationAlgebra` + `FiniteDiracModuliAlgebra` extension.**

- Add a native A3 → `(A, H, D, J, Γ)` constructor.
- Add exact axiom checks: order zero, first order, `J² = ε`, `JD = ε'DJ`, `JΓ = ε''ΓJ`, `Γ` grading.
- The comparator rigidity result never stands in for the construction.

## 3.10 E8 completeness (Bottleneck F; AD-204, AD-210)

1. Define the admissible carrier class exactly (from S96/S97 Vinberg/root-support data).
2. Exhaustive parametrisation via the Borel–de Siebenthal / Dynkin closed-subsystem algorithm:
   - iterated extended-diagram deletions;
   - closure;
   - `W`-conjugacy, detecting non-conjugate same-type subsystems.
3. Exhaustive-coverage certificate. Then prove that every admissible carrier is conjugate to a parametrised one, or keep non-regular carriers explicitly outside.
4. Weyl orbit/stabiliser; centralisers.
5. `G_0` vs `W_0`. Apply the Vinberg theorem to carriers proved semisimple in a Cartan subspace; this closes the [68, 87] interval for that subset. The remainder stays in a bounded search under the 4000 cap.
6. Graded embedding tests. Test chirality on **complex graded pieces** (e.g. `g_1` as a `G_0`-module) and spinorial data derived from the carrier, never on the self-conjugate adjoint (C25).
7. No hard-coded SM data.

## 3.11 Chiral sector (SpinGeometry + EquivariantIndex + LocalBRST; AD-209)

1. Native action candidate: the U(1) isometry of the folded circle (SOURCE_CONDITIONAL[KK, circle]).
2. Spin lifts: both circle spin structures; lift cocycle; KK charge lattice `n/r`.
3. Equivariant Dirac on circle/torus fibres; index transport along `R_D`.
4. **K1 comparator theorem.**
   - q sequential circle folds give a flat `T^q` fibre: `Isom_0(T^q) = U(1)^q` (abelian; `q ≤ D−4`). This is a statement about the flat-torus comparator, not an assertion that native CCDR folds have been derived.
   - For positive even q, the flat-twisted chiral Dirac index on `T^q` vanishes under the checked spin/flat-bundle hypotheses (`Â=1`, flat Chern character with no positive-degree contribution). For odd q, a chiral index is not defined in the same even-dimensional sense; do not label it zero—record eta/spectral-flow/boundary data only if independently defined.
   - Verdict: `KK_ABELIAN_VECTORLIKE_NO_GO[GR_BULK/KK comparator]` within this comparator scope. It does not rule out the algebraic route and does not establish native CCDR chirality.
5. Repair E24: `fold-index-family` consumes a typed carrier.
6. Anomalies only on derived chiral representations; otherwise `ANOMALY_NOT_APPLICABLE`.

## 3.12 Track D — connected SM graph and added rulebook (Rules 170–181)

The graph gains a tenth arrow, **event** (`C_D → Σ_D → C_{D−q}` as the general typed investigation map; the native CCDR branch must satisfy `q_source=1` and land in `C_{D−1}`), ahead of mode→fold. `SST99Inputs` are same-run typed op results (run ID, op ID, input/result hashes, upstream hashes). Close an arrow only on native evidence.

170. **Event-map rule:** a fold event is a typed `ConstrainedEvolutionSystem` construction with trigger surface, transversality, direction, reset map, post-fold carrier and next-event data; each part has its own provenance and verdict.
171. **q_event rule:** `q_event` is the coordinate-free spatial fibre dimension of the reset/quotient map. `rank(I − dR)` is a diagnostic only under a declared identification. `q_event`, `N_events`, `q_eff`, `q_mode`, `q_shrink` are distinct.
172. **Gauge rule:** mode counts are reported only after quotienting gauge modes (time translation, coordinate rescalings); scaling-dependent counts are not physical.
173. **Kinetic-metric rule:** a metric enters only with provenance (native / derived from an action / declared). Inertia is reported; positivity is never forced.
174. **Comparator rule:** GR/BKL/billiard/quiescence results are EXTERNAL_COMPARATOR; they never close a native arrow; numerical coincidences (D ≥ 11) are firewall-flagged.
175. **Genericity rule:** genericity or measure-zero arguments support but do not derive the hard core.
176. **Tie-orbit rule:** tie uniqueness up to isometry is not a selection rule.
177. **Q-transport rule:** local Q data at non-root vertices come from a transport law with path-independence certificates, never from assignment.
178. **Selector-input rule:** the A3 selector consumes typed native fold/Q carriers; production code may not reference a preselected star.
179. **E8-completeness rule:** completeness requires an exhaustive parametrisation; `G_0 = W(c)` only via checked Vinberg hypotheses on semisimple carriers.
180. **Chirality rule:** chirality is tested only on complex/graded or spinorial representations with a native/conditional action and lift; a self-conjugate representation is vector-like by construction.
181. **Evidence-granularity rule:** each task's evidence points to a task-specific assertion (test method, assertion ID or typed-result field). One generic test may not serve as sole evidence for several tasks. General-mathematics examples are `DECLARED`.

## 3.13 S99 correction locks (C25–C39)

- **C25 — adjoint self-conjugacy:** the adjoint of a real form is self-conjugate; a vector-like adjoint branching is BY_CONSTRUCTION, not evidence about chirality.
- **C26 — tidal ≠ ADM (E23):** `fold-bifurcation-adm` and the Kasner-circle spectral flow must use the ADM δH operator / log-time state, not `kasnerCircleTidal()`.
- **C27 — gauge modes:** the δH `p`-mode is time translation and constant δβ are rescalings; quotient them before counting.
- **C28 — declared enum ≠ implemented:** an unimplemented declared rule returns `NOT_IMPLEMENTED`, never a silent fall-through.
- **C29 — no fixtures in production ops (E24):** production ops consume typed carriers; fixed points live in tests.
- **C30 — q_event definition:** fibre dimension, coordinate-free; `rank(I−dR)` needs a declared identification and is diagnostic only.
- **C31 — genericity:** measure-zero simultaneity is not a derivation of `q_event = 1`; flow-invariant tie strata must be handled explicitly.
- **C32 — Q transport (E26):** no plane assignment; transport plus holonomy certificate; root-only certification is a data limit, not a failure count.
- **C33 — evidence granularity (E27):** task-specific evidence; correct provenance for declared examples.
- **C34 — KK comparator scope:** the abelian/vector-like KK result is a GR_BULK/KK comparator NO_GO; it does not rule out the algebraic route and does not insert extra structure.
- **C35 — source rank versus derived rank:** `q_source=1` is the CCDR hard-core source assertion; `q_event^native` is computed only from an actual derived native reset map. Never present the source assertion as a dynamical derivation.
- **C36 — scalar trigger is not directional saturation:** scalar `χ_D` reaching one does not provide directional multiplicity or a selected spatial subspace. Directional data are source-supplied or typed ABSENT.
- **C37 — spatial rank only:** `q_event` is the spatial fibre dimension of the reset/quotient map, not a phase-space, tangent, momentum, scalar, gauge or time-variable rank. Stratum-dependent ranks are reported separately.
- **C38 — exact simultaneity:** simultaneous directions require proof that their first event times coincide exactly (or lie on a flow-invariant simultaneous stratum); tolerance-based near-coincidence and separate-region events do not count as one multidimensional local event.
- **C39 — time-dependent flow and torus field content:** non-autonomous flows use two-time composition; direct torus reductions retain all moduli/vectors before a declared consistent truncation; odd-dimensional Dirac data are not mislabeled as a chiral index.

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block     | Tasks           | Count   | Focus                                                                                                                                               |
| --------- | --------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| A         | T7891–T7905     | 15      | Preflight, S98 reproduction, hygiene merge, errata E23–E28, ADs, rules, inventory, preregistration                                                  |
| B         | T7906–T7945     | 40      | `ConstrainedEvolutionEventAlgebra`; H1 gauge spectrum; DeWitt metric; E1–E6; `q_event`/`N_events`/`q_eff`; G1/G2; GR comparator suite; no-map route |
| C         | T7946–T7965     | 20      | Cascade dynamics: selection repair, AD-205 reroute, non-vacuum KK iteration, retrigger on post-fold carrier, relaxation, timing                     |
| D         | T7966–T7985     | 20      | Q descent: local fibres, transport, one certified gluing, cocycle, global descent                                                                   |
| E         | T7986–T8005     | 20      | A3 native selector (RII extension); native A3 → spectral triple constructor                                                                         |
| F         | T8006–T8025     | 20      | E8 exhaustive parametrisation, Vinberg `G_0` closure, graded chirality                                                                              |
| G         | T8026–T8040     | 15      | Chiral sector: KK U(1) action, spin lifts, equivariant Dirac, K1 torus comparator, anomalies                                                        |
| H         | T8041–T8060     | 20      | Typed SST-99 integration, regressions, architecture acceptance, verification, release                                                               |
| **Total** | **T7891–T8060** | **170** |                                                                                                                                                     |

## Block A — Preflight, S98 reproduction, hygiene merge, errata E23–E28, ADs, rules, inventory, preregistration (T7891–T7905; 15 tasks)

**Execution control:** TIDs/counts remain fixed. Use §0.7 priority order; if capacity is insufficient, record explicit resource/source terminals rather than placeholder methods, incomplete proofs presented as completed, or unverified claims. Publish the capacity ledger at every block boundary.

**T7891 — ★ Live repository preflight.** Fetch `ccdr-derivation-audit`; record full commit/tree SHAs, parents, time, dirty state, remotes and divergence against S98-FINAL `f06095c0…`. Expected live head `bc3a78de…` (tree `29a7d57c…`, parent `dce43eb2…`); refresh, do not assume. Record the groupimp-tree identity check against `3a4937f9…`.

**T7892 — ★ S98 bundle and release verification.** `git bundle verify session98.bundle` (sha256 `89c48069…`). Check refs session80–86, 88–98 and `session97-wip` (`5196969d…`), and the chain MERGE `54659917…` → PREREG `d773f685…` → FLOW `7d1542de…` → RESULTS `e1ae82d5…` → VERIFY `d1f7edc5…` → FINAL `f06095c0…` against `RELEASE_S98.json`. Record that the handoff names `dce43eb2` as live head (superseded by `bc3a78de`). CI_NOT_RUN unless observed.

**T7893 — ★ Audit-input recovery.** Place [`Session98_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession98_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session98_audit.md") (author-supplied) at `docs/audit/inputs/Session98_audit.md`; verify that `inputs/Session90–97_audit.md` and prompts S93–S98 are present (restore from the bundle where the live head lacks them); record SHA-256 of each. Missing inputs are reported, never synthesised.

**T7894 — ★ S99-MERGE public reconciliation.** Two-parent merge of S98-FINAL and the live head `bc3a78de`. Restore the 41 missing paths (`.gitattributes`; 10 S97 `docs/audit/*`; `SST96_LAYERED_STRUCTURAL_THEOREM.md`; `SST98_GATES.md`; 22 `evidence/session97/**`; `inputs/Session92/93/96_audit.md`; prompts SESSION93/94/97). Delete tracked `mathematics-coverage.json` and `pax_global_header`; restore `.gitignore` and the 116 file modes. Diff the merged tree against S98-FINAL: only S99 inputs may differ.

**T7895 — ★ S98 reproduction at S99-MERGE.** Run `check_independent98.py` (expected 109/109), `verify_session98.py` (147/147; mutants 97/97) and `reproduce98.sh` (regenerated tree equals committed) from a fresh clone of `session98.bundle`. Rerun the S98 Maven chunks offline on the S98-FINAL groupimp tree; classify the pre-existing `all1880` NPE (location, first failing class) without masking it.

**T7896 — ★ Correction register E23–E28 and C35–C39.** Write `CORRECTIONS_S99.md`. E23: `fold-bifurcation-adm` and `kasner_circle_spectral_flow` run on `kasnerCircleTidal()` (tidal ≠ ADM, C2/C26). E24: `fold-index-family` hard-codes a vacuum point in a production op (C29). E25: `CascadeRecurrence.select()` silently returns −1 for `LEAST_OCCUPANCY`/`SHORTEST_AT_TRIGGER` (C28). E26: root-only Q certification (C32). E27: evidence collapse T7738/40/41/42/45/46/47 and T7736/T7739; declared examples labelled NATIVE (C33). E28: `fold-avalanche` legacy route. Each with exact file/line, repair task and test. Add C35–C39: source rank vs derived rank; scalar vs directional saturation; spatial fibre rank; exact simultaneity; non-autonomous flow/full torus field content.

**T7897 — ★ AD ledger.** Record AD-200–206 as ANSWERED_BY_AUTHOR (21 Dec 2026) verbatim with the §2.1 consequences; AD-207–211 as DEFAULT_PENDING_AUTHOR; AD-195–199 still DEFAULT_PENDING_AUTHOR; carry AD-1–194; AD-97 NOT YET; AD-85 pending; next AD-212. Emit `docs/audit/AUTHOR_DECISIONS_S99.json`.

**T7898 — ★ Rulebook 170–181 and locks C25–C39.** Encode Rules 170–181 and C25–C39 in `RULEBOOK_S99.json`, each with one positive and one negative executable test, plus carried Rules 1–169 and C1–C24.

**T7899 — ★ Architecture inventory.** Regenerate a well-formed `ARCHITECTURE_INVENTORY_S99.md`: the four S98 algebras (line counts, ops, delegated theory classes), `CompactificationRankTheory`, `KaluzaKleinReduction`, `OccupancyHessianAnalysis`, `CascadeRecurrence`, `QStarStructureAnalysis`; the reusable polynomial/flow algebras (`RationalMultivariatePolynomialAlgebra`, `RationalPolynomialMapAlgebra`, `PolynomialDifferentialFormAlgebra`, `OperatorEvolutionAlgebra`); the extension targets of AD-206 with their constructors and `ConcreteMathematics` lines (e.g. `FiniteCategoryAlgebra` field initialiser line 28; S98 algebras lines 344–347; registrar `CCDRFinitePathAlgebra` line 765).

**T7900 — ★ Native-input carrier audit.** For every S98 algebra op and every S98 CCDR op, classify its input as NATIVE, SOURCE_CONDITIONAL, DECLARED example or FIXTURE, and correct the provenance labels (E27). List exactly which S98 results were obtained only on declared families (S3 cluster, two-point triple, figure-eight graph).

**T7901 — ★ Typed schema plan.** Specify immutable records: `ConstrainedEvolutionSystem`, `ConstraintManifoldResult`, `KineticMetricResult`, `ConstrainedHessianResult`, `FlowResult`, `TriggerSurfaceResult`, `TransversalityResult`, `FoldDirectionResult`, `ResetMapResult`, `EventTheoremResult` (E1–E6), `CompactificationAmountResult`, `GenericityResult`, `ComparatorResult`, `CascadeDynamicsResult`, `QDescentResult`, `SelectorResult`, `SpectralTripleConstructionResult`, `E8ClassificationResult`, `ChiralSectorResult`, `SST99Inputs`/`SST99Result`. Each has provenance, hashes and verdict fields.

**T7902 — ★ Source quote pack for the event law.** Quote with IDs: χ_k, `U_a`, §3.7.1 (one direction; frame; `h_ab`; KK tower), line \~273, line \~341 (endpoint, N ≤ 11), line \~1403, §1.3 RVM. Record `SOURCE_INPUT_MISSING` for: nonlinear local update law; kinetic/variational structure for occupancy; relaxation criterion; next-axis selection law; Q transport law at non-root vertices; native A3 selector; native group action.

**T7903 — ★ Capacity plan.** Publish the §0.7 priority order with the block capacity-ledger template (completed with evidence / conditional / exact no-go / source-blocked / resource-limited). Pre-assign which tasks may terminate `NOT_IMPLEMENTED_RESOURCE_LIMIT` without breaching acceptance (extension breadth only; never Block B core).

**T7904 — ★ Preregistration.** Freeze predictions and limits before production edits. Predictions: H1 (`q_mode^phys = 0` homogeneous, both orientations); BKL map constraint preservation; billiard stability threshold D = 11 (firewall-flagged); KK landing region `p_i > −p_a/(d−3)`; G2 tie isometry on the worked point; Q target = one certified non-root gluing; Vinberg scope = semisimple carriers only; K1 = `U(1)^q`, index 0. Limits: E8 4000 candidates (AD-204), runtime/memory caps, stopping rules, independent-check requirements.

**T7905 — ★ S99-PREREG commit.** Commit the preregistration (S99-PREREG) as an ancestor of every production FLOW commit. Record SHA, tree and the list of probing commands run before it (disclosed; every cited ref in the bundle).

## Block B — `ConstrainedEvolutionEventAlgebra`, gauge-reduced spectrum, DeWitt metric, fold-event theorem E1–E6, compactification amount, genericity, GR comparator suite (T7906–T7945; 40 tasks)

**T7906 — ★ `ConstrainedEvolutionSystem` carrier.** Implement the carrier data class (state with `K_{d,m}` labels, polynomial constraints, vector field, kinetic metric, saturation functional, reset map, relaxation datum, provenance per component) in `mathematics/analysis` or `mathematics/topology`. Immutable; validated.

**T7907 — ★ Carrier predicate and constraint-preservation certificate.** Executable predicate: dimension consistency; constraints polynomial over ℚ; `L_F h_j ∈ ⟨h⟩` certified by ideal membership via `RationalMultivariatePolynomialAlgebra` (quotient/remainder certificate), else an explicit failure record; provenance non-empty. Negative tests: a non-preserving field; a missing provenance.

**T7908 — ★ Op `constraint-manifold`.** Jacobian rank, regular locus, tangent-space basis at a point of `C_D`, exact over ℚ. Test on Kasner (`Σp = 1`, `Σp² = 1`) and Kasner–scalar constraints.

**T7909 — ★ Op `constraint-preserving-vector-field`.** Return the ideal-membership certificate for `F` on `C_D`, or `CONSTRAINT_NOT_PRESERVED[h_j, remainder]`. Test: the ADM Bianchi-I field (positive), a perturbed field (negative).

**T7910 — ★ Op `native-kinetic-metric`.** Typed provenance: `NATIVE` / `SOURCE_CONDITIONAL[GR_BULK]` (with action-derivation record) / `DECLARED_COMPARATOR` / `ABSENT`. Report signature and inertia on `T C_D`. Default for the CCDR occupancy system: `NATIVE_ROUTE_UNDERDETERMINED` (AD-201).

**T7911 — ★ Op `constrained-hessian`.** Second variation of a functional restricted to `T C_D` (bordered Hessian / Lagrange multipliers); bilinear form, inertia; operator only with a metric of recorded provenance (C22). Positivity of an integrand never implies PSD (counterexample retained).

**T7912 — ★ Op `nonlinear-flow`.** Exact flow for closed-form systems (vacuum Kasner, Kasner–scalar, Bianchi II); check the autonomous group law `Φ_{s+t}=Φ_s∘Φ_t` only for autonomous fields. For explicitly time-dependent `F(t,x)`, check `Φ_{t,s}=Φ_{t,u}∘Φ_{u,s}` with exact time arguments; otherwise use certified enclosures or `NOT_INTEGRABLE_EXACTLY`.

**T7913 — ★ Ops `saturation-functional` and `trigger-surface`.** χ with provenance (FIXTURE content law only, AD-189); `Σ_D = {χ = 1} ∩ C_D` with regularity `dχ ∉ span(dh_j)`; non-regular points typed.

**T7914 — ★ Op `event-transversality`.** Compute `χ̇ = dχ(F)` on `Σ_D` exactly; sign per orientation; `TRIGGER_TANGENTIAL` when zero, with order of contact.

**T7915 — ★ Op `fold-direction`.** Direction must follow from source-defined directional saturation data, `dχ`, `F` and the constrained second variation on `T C_D`, using a metric of recorded provenance. If only scalar χ is supplied, return `DIRECTION_RULE_NOT_DERIVED` / `DIRECTIONAL_SATURATION_DATA_ABSENT`; do not manufacture axes. Forbidden: “most negative eigenvalue” convention and S50 extremum. Conditional candidates carry all premises.

**T7916 — ★ Ops `fold-reset-map` and `post-fold-carrier`.** Define the general typed reset-map interface `R_{D,q}: Σ_D→C_{D−q}` with an explicit spatial fibration, fibre and constraint-transport certificate. Keep the S98 one-circle KK map as a separate `SOURCE_CONDITIONAL[GR_BULK, KK, circle, isometry, truncation]` comparator with `q=1 BY_CONSTRUCTION`. The native CCDR reset map remains `ABSENT` until derived from source dynamics; do not populate it by wrapping the KK comparator. For the native branch, test consistency with `q_source=1` and `C_{D−1}`.

**T7917 — ★ Ops `spatial-fibration`, `directional-saturation-data`, `relaxation-dynamics`, `retrigger-time`, `event-sequence`, `simultaneous-event-rank`.** Directional data: source-only; scalar χ alone returns `DIRECTIONAL_SATURATION_DATA_ABSENT`. Compute `q_sat` only from a genuine source-defined directional object and prove exact first-hit simultaneity (not tolerance coincidence). Compute `q_event` independently from the reset-map spatial fibres, including stratum-dependent rank. Distinguish q_sat from q_event. Retrigger is `inf{t>0: χ_{D−q}(Φ_t(x⁺))=1}` on the actual post-map carrier. Relaxation remains `RELAXATION_LAW_ABSENT` unless source-derived. Sequence composes typed events with per-event q_i and stop reasons.

**T7918 — ★ Algebra class, laws and vertical slice.** `ConstrainedEvolutionEventAlgebra extends ConcreteAlgebra<ConstrainedEvolutionSystem>` with all 17 ops and laws (§3.1); instantiate in `ConcreteMathematics` before S99 extensions; test MathTool discovery; execute `event-transversality` and `simultaneous-event-rank` through typed flow on I1; run a source-faithful I3 slice that returns explicit ABSENT statuses where native direction/reset laws are missing. Positive and negative executable tests per op.

**T7919 — ★ Instance I1: GR_BULK Bianchi-I / Kasner–scalar system.** Build the vacuum and Kasner–scalar `K_{d,m}` systems from the ADM equations (lapse 1, shift 0, diagonal), constraints and field metric; certify constraint preservation; provenance SOURCE_CONDITIONAL[GR_BULK]. Exact for d = 4..11.

**T7920 — ★ H1: gauge-reduced homogeneous spectrum.** Prove for general n: the linearised constraint is `(𝟙−p)ᵀδH=0`; the δH `p`-mode `−εp/t²` is time translation; `δH=c/t` with `𝟙ᵀc=0=pᵀc` are n−2 neutral Kasner-sphere moves; constant δβ are coordinate rescalings; in gauge-invariant relative variables no physical homogeneous growing mode exists in either orientation. Certificate symbolic in n plus exact checks n=3..10. Reconcile S98 δH-vs-δh scaling dependence (E22).

**T7921 — ★ AD-200 scoped no-go for the homogeneous route.** From H1: `NO_GO_SCOPED[homogeneous Bianchi-I linearisation: no physical unstable mode; mode→fold map cannot be built from it]`; `MODE_FOLD_MAP_ABSENT` stands. List what a fold instability would need (inhomogeneous modes, curvature walls, nonlinear saturation).

**T7922 — ★ Repair E23 (tidal ≠ ADM).** Re-point `fold-bifurcation-adm` to the ADM δH operator family on the Kasner circle and to the gauge-reduced log-time state; relabel the tidal family; recompute `kasner_circle_spectral_flow` on the ADM family; regression test that the tidal family is never passed as ADM.

**T7923 — ★ DeWitt supermetric derivation (AD-208).** Derive from the Einstein–Hilbert action on diagonal metrics `G(δβ,δβ) ∝ Σδβ² − (Σδβ)²`, add the transported scalar block `G_AB` (C14); signature (Lorentzian); Hamiltonian constraint = null cone. Provenance SOURCE_CONDITIONAL[GR_BULK].

**T7924 — ★ DeWitt restriction and S98 relabel.** Prove the restriction to volume-preserving variations is Euclidean; compute inertia on the constraint tangent space at Kasner points (incl. `p` with negative entries; contrast with indefinite `diag(1/p)`); relabel the S98 `DECLARED_COMPARATOR` log-extent metric as SOURCE_CONDITIONAL[GR_BULK] only where the identity is exact.

**T7925 — ★ Occupancy constrained Hessian with the DeWitt metric.** Per branch (SOURCE_FAITHFUL, SIGNED, POSITIVE_MEASURE): constrained Hessian on `T C_D`, operator via DeWitt (GR_BULK), inertia, simple invariant directions. SOURCE_FAITHFUL stays `SOURCE_SPECIFICATION_INCOMPLETE`; native `NATIVE_ROUTE_UNDERDETERMINED`.

**T7926 — ★ E1/E2 on the FIXTURE content law.** Trigger existence (bracketed crossing time) and transversality `χ̇≠0` on I1 with the constant-comoving-content fixture (AD-189), both orientations; FIXTURE label; native `TRIGGER_TIME_UNDERDETERMINED`. Also establish whether the supplied χ is scalar-only and therefore insufficient to determine directional multiplicity.

**T7927 — ★ E3: direction candidates at the trigger.** First audit whether native directional saturation data exist. If present, compare source-derived active directions, `dχ` on `T C_D`, constrained-Hessian invariant subspaces and admissible reset directions; shortest extent/branch-selected axes remain declared comparison rules only. If χ is scalar-only, do not invent a directional decomposition. Agreement/disagreement table on preregistered points; native verdict remains `DIRECTION_RULE_NOT_DERIVED` unless a source law selects the map.

**T7928 — ★ E4: `q_event` definition and value.** Define `q_event` as the coordinate-independent spatial fibre dimension of an explicit reset/quotient map, not the phase-space dimension. Prove invariance under fibration-preserving carrier diffeomorphisms; report variable fibre dimensions by regular stratum where needed. `rank(I−dR)_spatial` is diagnostic only under a declared pre/post identification. Record separately: `q_source=1` HARD_CORE; `q_event=1` BY_CONSTRUCTION for the circle KK comparator; `q_event^native=NOT_COMPUTABLE[NATIVE_RESET_ABSENT]` unless a native map is derived. If a derived native map yields a rank inconsistent with q_source, report `HARD_CORE_TENSION[native_map_rank_vs_source_rule]`; do not overwrite the source rule or silently adopt the new rank. Never infer q_event from q_shrink, q_mode, q_sat or q_source. A native map rank inconsistent with q_source is a scoped tension/falsifier, not an author adoption.

**T7929 — ★ E5/E6 and the event theorem record.** E5 from the reset map (constraint, scalar, field metric transported); E6 from retrigger/relaxation on `x⁺` (Block C input). Assemble `EventTheoremResult` with six per-part verdicts × (native, source-conditional, comparator) and the exact missing object for each.

**T7930 — ★ G1: genericity of selection ties.** Prove the measure-zero statement only under explicit C¹ regularity, transversality, measure and codimension hypotheses. Determine whether the relevant tie strata are flow-invariant. Do not call genericity a proof that q_event=1, a proof that a directional source law exists, or a substitute for the reset map. Label CONDITIONAL (Rule 175).

**T7931 — ★ G2: tie-orbit uniqueness.** Prove that at an `S_m`-symmetric tie all axis choices give post-fold states (exponents, scalar velocities, field metric) related by the residual permutation, hence isometric. Exact on `(−1/3, 2/3, 2/3)` and on `S_m` ties for m ≤ 6, d ≤ 11. AD-211 CONDITIONAL; not a selection rule for untied data.

**T7932 — ★ Simultaneous versus sequential reduction.** Derive the direct `T^q` reduction `K_{d,m}→K_{d−q,m+q}` and compare with q sequential circle folds on identical input data. Include the complete torus reduction field content: q radion modes, internal shape/off-diagonal metric moduli, KK vectors and scalar metric. Only then analyse an explicitly stated consistent truncation. Prove equality or give exact differences in action, constraints, field-space metric and carrier. A direct rank-q event remains a `HARD_CORE_TENSION` comparator, not a native replacement.

**T7933 — ★ GR comparator 1: Bianchi II exact transition.** From the exact Bianchi-II solution derive the BKL map `p₁' = −p₁/(1+2p₁)`, `p'_{2,3} = (p_{2,3}+2p₁)/(1+2p₁)`; prove `Σp' = 1`, `Σp'² = 1`; identify the selected axis (negative exponent) and classify the event as a bounce (no dimension removed). Higher-n wall reflection in the DeWitt metric. EXTERNAL_COMPARATOR.

**T7934 — ★ GR comparator 2: billiard walls and the D ≥ 11 threshold.** Symmetry and gravitational wall forms; stability criterion `1 + p_a − p_b − p_c > 0` for distinct a, b, c; exact rational stable witness at D = 11; non-existence for D ≤ 10 as EXTERNAL_THEOREM (Demaret–Henneaux–Spindel; hypotheses checked). Firewall flag: never cited as explanation of N ≤ 11.

**T7935 — ★ GR comparator 3: scalar quiescence and KK landing.** Kasner–scalar quiescence (d = 4: all `p_i > 0`, Andersson–Rendall; general d: dilaton-shifted walls). Exact KK landing region `p_i > −p_a/(d−3)` for all `i ≠ a`; folding the unique negative axis of W1 lands in it for d = 5..11. Truncation caveat: untruncated D-dimensional walls (KK-vector walls) persist.

**T7936 — ★ Comparator-to-theorem map.** Table: which of E1–E6 each comparator supplies (BKL: E2/E3 analogue for bounces; billiards: stability; quiescence: E6 analogue). None NATIVE; no STRICT arrow closed by a comparator.

**T7937 — ★ Nonlinear CCDR law search.** Systematically scan the complete cited CCDR sources for nonlinear local evolution/update law, occupancy kinetic/variational structure, directional saturation data, simultaneous-event rule, reset/quotient prescription, post-fold carrier law, relaxation criterion and axis-selection law. Quote every hit with source ID and exact context. Record each absent object independently as `SOURCE_INPUT_MISSING`; scalar χ alone does not imply directional data.

**T7938 — ★ No-map theorem (AD-200 iii).** Construct two exact inequivalent native direction/reset maps consistent with every quoted source constraint, preferably both obeying `q_source=1` but removing different admissible axes. This proves direction/reset non-uniqueness while preserving the hard core. Separately test whether any q>1 map is actually consistent with the literal §3.7.1 source; otherwise classify it only as comparator/tension. Or prove the source determines a unique map. Verdict `NO_MAP_THEOREM[...]`, derived unique map, or exact scoped obstruction. Do not conflate rank-prescription with mechanism derivation.

**T7939 — ★ CCDR instance I3.** Build the CCDR fold system with native χ (quoted), FIXTURE content law, native reset/direction/relaxation ABSENT unless source-derived, and a separate SOURCE_CONDITIONAL KK comparator reset; run all 17 ops through MathTool. Ensure no comparator reset is presented as the native CCDR event map; every output is typed with provenance.

**T7940 — ★ Registration: event family.** Register `fold-event-system`, `fold-event-theorem`, `fold-gauge-reduced-spectrum`, `fold-kinetic-metric`, `fold-event-genericity`, `fold-tie-orbit`, `fold-gr-comparator`, `fold-no-map` in `CCDRFinitePathSession99Operations`; typed results; graph edges.

**T7941 — ★ Compactification-amount table.** Issue `CompactificationAmountResult` for D=5..11 with separate columns `q_source=1` (HARD_CORE), `q_sat` (derived only if source directional data exist), `q_event^native` (computed from a derived map or `NOT_COMPUTABLE`), `q_event^cmp` (per explicit comparator), `N_events`, and `q_eff=Σq_i`. Show `N_events≤D−4` under the native one-direction rule and `q_eff≤D−4` under the endpoint rule; under native q_i=1, show the conditional identity q_eff=N_events. For D=10 the upper bound is six, not a prediction. Keep q_mode and q_shrink distinct.

**T7942 — ★ Multi-direction event-rank investigation.** On preregistered source-conditional and comparator systems, investigate all admissible candidate ranks `q=1,…,D−4` without hard-coding one as the computed answer. Where directional source data exist, compute the dimension of the active saturation subspace, exact equality of first-hit times, tie-stratum symmetry/flow invariance, and the reset-map spatial fibre rank independently. Test whether q_sat equals q_event or differs. Where source directional data are absent, return `DIRECTIONAL_SATURATION_DATA_ABSENT`; do not fabricate χ_a. Any q_event>1 result is `HARD_CORE_TENSION` / comparator only. Multiple separate local events at the same coordinate time are not a single q>1 event.

**T7943 — ★ Independent checker: Block B.** Python, no session imports: H1 modes (n=3..10), corrected linearised constraint, DeWitt identities, non-autonomous flow composition, BKL constraints, billiard witness D=11 (exact rationals), KK landing region, G2 isometry, generic q-rank quotient examples, exact simultaneous-event time tests, q_eff=Σq_i accounting, full direct-vs-sequential torus field metric.

**T7944 — ★ Mutants: Block B.** At least 16 mutants: tidal as ADM; count the time-translation mode as physical; force positive kinetic metric; Euclidean metric labelled native; most-negative-eigenvalue direction; drop transversality; `rank(I−dR)` without identification; genericity as derivation; tie-orbit as selection rule; comparator closing STRICT; D≥11 used as explanation; BKL bounce counted as fold; infer q_sat from scalar χ; hard-code q_event=1 as a computed native result without a reset map; count near-coincident times as simultaneous; count phase-space/field variables as spatial rank; equate q_sat and q_event without a reset-map proof.

**T7945 — ★ Block B capacity ledger.** Publish completed/conditional/no-go/source-blocked/resource-limited counts for T7906–T7945 and the E1–E6 verdict table.

## Block C — Cascade dynamics on the post-fold carrier (T7946–T7965; 20 tasks)

**T7946 — ★ Repair E25: selection rules.** Implement `SHORTEST_AT_TRIGGER` on the trigger surface (needs `trigger-surface` and flow); implement `LEAST_OCCUPANCY` only with a defined occupancy functional on the post-fold carrier, otherwise `SELECTION_RULE_NOT_IMPLEMENTED[LEAST_OCCUPANCY: functional undefined on K_{d,m}]`. No `default: return -1`; exhaustive switch test.

**T7947 — ★ AD-205 reroute.** `fold-avalanche` delegates to `fold-cascade-recurrence` via MathTool/typed flow; legacy builder call removed from the production path.

**T7948 — ★ AD-205 acceptance tests 1–3.** (1) the adapter no longer invokes `FoldEventRankAnalysis.avalanche` (bytecode/call-graph scan); (2) legacy fixture inputs map to the new carrier with explicit parameter semantics; (3) the old fixture result hash is preserved.

**T7949 — ★ AD-205 acceptance tests 4–6.** (4) invalid selection/timing data give typed failures; (5) STRICT never consumes fixture provenance; (6) the cascade output is the sole authoritative implementation (no second code path). Byte identity recorded as regression only.

**T7950 — ★ Non-vacuum KK input.** Extend `fold-kk-reduce` to accept `K_{d,m}` (m ≥ 1) with scalar velocities and field metric; transport all exponents and the metric (C14); denominator positivity from the full constraint (C15).

**T7951 — ★ Full chain to `K_{4,D−4}`.** Iterate exactly from `K_{D,0}` for D = 5..11 under each declared selection rule; constraint and closure certificates at every stage; field metric at each dimension.

**T7952 — ★ Post-fold evolution.** On the actual output `x⁺ = R(x⁻)`, the exact Kasner–scalar flow `Φ_t` in the reduced Einstein frame (proper-time map `τ ∼ t^s`); both orientations.

**T7953 — ★ χ on the post-fold carrier.** Transport the region and content (FIXTURE law) to the actual reduced carrier `C_{D−q_i}`; evaluate `χ_{D−q_i}(Φ_t(x⁺))` with the stage-indexed `f_i`, `γ_i`, `r_i=A_pre/A_post` (C20). On the native one-direction branch q_i=1; keep comparator q_i values separate.

**T7954 — ★ Retrigger time.** `τ_retrig` by exact root isolation or certified interval; transversality at the retrigger point; `NO_RETRIGGER` when χ stays below 1 (exact proof).

**T7955 — ★ Relaxation.** Source search for a relaxation criterion; `RELAXATION_LAW_ABSENT` unless found. The GR quiescent attractor is recorded as EXTERNAL_COMPARATOR; no tolerance inserted.

**T7956 — ★ Timing comparison.** Evaluate the three branches `τ_retrig <, =, > τ_relax` with the computed `τ_retrig`; `TIMING_ORDER_UNDERDETERMINED` natively; conditional consequences per branch.

**T7957 — ★ Conditional `N_events` per branch.** Event sequence per D = 5..11 and branch; conditional `N_events` and `q_eff`; first-undershoot versus re-saturation checked exactly; never a prediction.

**T7958 — ★ Stage-wise tie handling.** Apply G2 at each stage; record where ties occur (flow-invariant strata) and that the post-fold state is unique up to isometry.

**T7959 — ★ Quiescence interaction.** At each stage report whether the post-fold point lies in the (truncated) quiescent region; implication for GR-driven retriggering (comparator only).

**T7960 — ★ Direct versus sequential in the cascade.** Compare the conditional sequential chain with direct `T^q` reductions on the same data; record equality/difference of final carriers.

**T7961 — ★ q_eff bound theorem.** Restate `q_eff ≤ min(D − 4, j*)` with the exact first-undershoot/re-saturation convention; prove; table D = 5..11.

**T7962 — ★ Typed `CascadeDynamicsResult` and registration.** Register `fold-cascade-dynamics` (stages, `x⁺`, `τ_retrig`, relaxation status, timing branch, selection rule, stop reason, provenance) and graph edges from `fold-reset-map`.

**T7963 — ★ Regression: S98 cascade.** S98 `fold-cascade-recurrence` outputs reproduced; fixture separation verified; new fields additive.

**T7964 — ★ Independent checker: Block C.** KK iteration on non-vacuum input, constraint closure, post-fold χ and retrigger roots (exact/interval), selection-rule exhaustiveness.

**T7965 — ★ Block C capacity ledger.** Counts for T7946–T7965; conditional `N_events` table.

## Block D — Q descent at shared vertices (T7966–T7985; 20 tasks)

**T7966 — ★ Carrier adequacy decision.** Decide whether `FiniteCategoryAlgebra`/`TannakianReconstructionAlgebra` carriers represent local Q-fibres and their transport; a written negative proof is required before any `LocalQSystemAlgebra` (AD-206).

**T7967 — ★ Op `local-q-fibre`.** Local Q-fibre at an arbitrary vertex of a complex from native incidence data; typed `LOCAL_DATA_ABSENT` where the source gives none.

**T7968 — ★ Op `q-plane-transport`.** S97 `DISCRETE_PROJECTOR_TRANSPORT` along in-component paths from the root (or any certified vertex) to every vertex; no assignment (C32).

**T7969 — ★ In-component holonomy.** Path-independence certificate: holonomy around every cycle of the component's incidence graph is identity, or typed obstruction with the loop.

**T7970 — ★ Recompute the 13 shared fibres.** With transported data at non-root occurrences; record which fibres now have complete local data on both sides.

**T7971 — ★ Op `overlap-intertwiner`.** Exact intertwiner between the two local Q data on a shared fibre; invertibility; isometry.

**T7972 — ★ First certified shared-vertex gluing.** Target: one nontrivial certified case (non-root on at least one side) with complete local data; certificate stored; or exact reason none exists.

**T7973 — ★ Compatibility with the local Q operation.** Verify that the intertwiner commutes with the local Q operation on both sides, exactly.

**T7974 — ★ Composition on overlap triangles.** For every triple of components sharing fibres, check `φ_{ac} = φ_{bc}∘φ_{ab}` exactly.

**T7975 — ★ Op `cocycle-obstruction`.** Čech-type 2-cocycle of the gluing data; class zero or nonzero with witness.

**T7976 — ★ Groupoid laws.** Identity, inverse, associativity of the certified morphisms; violations typed.

**T7977 — ★ Recount the 277 candidates.** Certified / failing / undecided with a reason per undecided case (data absent, transport obstructed, non-intertwining); S98 root-only counts kept separately.

**T7978 — ★ Groupoid connectivity.** Connected components of the certified groupoid; comparison with S98's 16 components.

**T7979 — ★ Op `shared-vertex-descent`.** Descent datum on each shared vertex from certified morphisms.

**T7980 — ★ Op `global-q-descent`.** Global descent object or exact obstruction class; `GLUING_ABSENT` stays unless all laws hold.

**T7981 — ★ Tannakian reconstruction of the descended object.** If a descent object exists, reconstruct its symmetry object; otherwise `NOT_APPLICABLE`.

**T7982 — ★ No-assignment scan.** Static and runtime scans: no Q plane enters except via `local-q-fibre`/`q-plane-transport`.

**T7983 — ★ Typed `QDescentResult` and registration.** Register `q-local-fibre`, `q-plane-transport`, `q-overlap-intertwiner`, `q-cocycle`, `q-global-descent` with graph edges.

**T7984 — ★ Regression and independent checker: Block D.** S98 1/277 under the root-only rule reproduced; independent transport/holonomy/intertwiner check.

**T7985 — ★ Block D capacity ledger.** Counts for T7966–T7985; certified gluing status.

## Block E — A3 native selector and spectral-triple constructor (T7986–T8005; 20 tasks)

**T7986 — ★ RII extension inventory.** List existing `ReductiveIncidenceInvariantAlgebra` ops (S96/S97 Mumford/HN/Kempf, S98 `kempf-certification-scope`) and the inputs each consumes.

**T7987 — ★ Op `native-fold-q-selector`.** Signature: consumes `EventTheoremResult`/`CascadeDynamicsResult` and `QDescentResult`; outputs a star configuration or `A3_NOT_SELECTED[missing input]`. Fail-closed when any input is ABSENT.

**T7988 — ★ Op `equivariant-star-map`.** Prove equivariance of the selector under the relevant relabelling/SL(5) action exactly.

**T7989 — ★ Op `stable-orbit-uniqueness`.** Uniqueness of the stable orbit in the selector's image, with certificate.

**T7990 — ★ Op `hilbert-mumford-certificate`.** HM certificate on the actual selector image (not on a preconstructed star).

**T7991 — ★ Op `kempf-optimality`.** Kempf optimal destabilising one-parameter subgroup on unstable images; Kempf = HN only with model equivalence.

**T7992 — ★ Selector run.** Run on the S99 typed inputs; verdict `A3_SELECTED[derived]` or `A3_NOT_SELECTED[exact missing input]`.

**T7993 — ★ Invariant ≠ selector test.** Negative test: an invariant distinguishing star 71 cannot produce a selector result.

**T7994 — ★ No-star-index scan.** Production code contains no reference to star 71 or any star index (Rule 178).

**T7995 — ★ Constructor signature: A3 → (A, H, D, J, Γ).** Add `native-spectral-triple-constructor` to `SpectralTripleDeformationAlgebra`/`FiniteDiracModuliAlgebra`; consumes the selector output; fail-closed.

**T7996 — ★ Constructor run.** Construct, or `A3_FINITE_MAP_NOT_DERIVED[missing objects]` with the exact list.

**T7997 — ★ Spectral-triple axiom checks.** Exact checks: order zero, first order, `J² = ε`, `JD = ε'DJ`, `JΓ = ε''ΓJ`, Γ grading; on constructor output and on the comparator `A_F` separately.

**T7998 — ★ Deformation complex of a constructed triple.** If constructed: governing complex, `H⁰/H¹/H²`; otherwise NOT_APPLICABLE.

**T7999 — ★ Comparator ≠ construction test.** Negative test: comparator rigidity cannot be returned as a constructor result.

**T8000 — ★ Native deformation definition search.** Source scan; `NATIVE_DEFORMATION_NOT_DEFINED` unless found.

**T8001 — ★ Q-extension uniqueness with descent data.** Rerun `q-extension-uniqueness` on `QDescentResult`.

**T8002 — ★ Typed results.** `SelectorResult`, `SpectralTripleConstructionResult` with provenance and hashes.

**T8003 — ★ Registration.** Register `a3-native-fold-q-selector`, `a3-equivariant-star-map`, `a3-spectral-triple-constructor` with graph edges from Block D outputs.

**T8004 — ★ Regression: S98 A3/deformation.** S98 star-71 invariants, separability rigidity and verdicts reproduced.

**T8005 — ★ Block E capacity ledger.** Counts for T7986–T8005.

## Block F — E8 exhaustive parametrisation, Vinberg closure, graded chirality (T8006–T8025; 20 tasks)

**T8006 — ★ E8 extension inventory.** `RootSystemAlgebra`, `ExceptionalLieRepresentationAlgebra`, `MatrixLieRepresentationAlgebra` ops and limits; decide whether a `RootSubsystemOrbitAlgebra` is needed (written negative proof required, AD-206).

**T8007 — ★ Admissible carrier class.** Define the class exactly from S96/S97 data (Vinberg / root-support carriers); state which members are root-generated, semisimple, nilpotent or mixed.

**T8008 — ★ Closed-subsystem parametrisation.** Borel–de Siebenthal / Dynkin algorithm: iterated extended-diagram deletions, closure, enumeration of closed root subsystems of E8.

**T8009 — ★ W-conjugacy.** Decide `W`-conjugacy of subsystems exactly, detecting non-conjugate same-type pairs.

**T8010 — ★ Exhaustive-coverage certificate.** Prove every admissible root-generated carrier is `W`-conjugate to a parametrised one; independent count check.

**T8011 — ★ Non-regular carriers.** Prove exclusion or keep them explicitly outside the theorem with a typed scope.

**T8012 — ★ Op Weyl orbit/stabiliser.** Orbit sizes and stabilisers exactly.

**T8013 — ★ Op centraliser classification.** Centralisers of carriers in E8; types and dimensions.

**T8014 — ★ Vinberg closure (AD-210).** For carriers proved semisimple in a Cartan subspace `c ⊂ g_1`: check Vinberg's hypotheses exactly; `G_0`-classes = `W(c)`-classes; close the [68, 87] interval for that subset.

**T8015 — ★ Bounded remainder.** Nilpotent/mixed carriers: bounded search under the 4000 cap; `E8_CARRIER_CLASSIFICATION_PARTIAL[scope]` if not closed.

**T8016 — ★ Graded embedding tests.** For each θ-grading from the carriers, compute graded pieces `g_i` as `G_0`-modules exactly.

**T8017 — ★ Graded chirality test.** Self-conjugacy of each complex graded piece as a `G_0`-module (derived, not prescribed); `CHIRAL_CANDIDATE[g_i]` or vector-like.

**T8018 — ★ C25 relabel.** Relabel the S98 248 vector-like result BY_CONSTRUCTION (adjoint self-conjugate).

**T8019 — ★ E8 → SM chain recompute.** Recompute `e8-sm-chain` on exact classes; no hard-coded SM data.

**T8020 — ★ SM-data non-insertion scan.** No hypercharge, family count, SM subgroup or representation dimension in production code.

**T8021 — ★ Independent checker: E8.** Independent subsystem enumeration and W-conjugacy counts; graded-piece dimensions.

**T8022 — ★ Typed `E8ClassificationResult`.** Parametrisation, coverage certificate, orbits, stabilisers, centralisers, `G_0`/`W` status, graded pieces.

**T8023 — ★ Registration.** Register `e8-subsystem-parametrisation`, `e8-vinberg-closure`, `e8-graded-chirality` with graph edges.

**T8024 — ★ Budget accounting.** Candidates used versus 4000; runtime/memory; stopping condition reached.

**T8025 — ★ Block F capacity ledger.** Counts for T8006–T8025; E8 terminal.

## Block G — Chiral sector: KK action, spin lifts, equivariant Dirac, torus comparator, anomalies (T8026–T8040; 15 tasks)

**T8026 — ★ Chiral-sector extension inventory.** `SpinGeometryAlgebra`, `EquivariantIndexAlgebra`, `LocalBRSTCohomologyAlgebra` ops and inputs; S98 `post-fold-spin-support`, `derived-mixed-anomaly`.

**T8027 — ★ Op `native-group-action`: KK circle U(1).** U(1) isometry of the folded circle from the R5 hypotheses; provenance SOURCE_CONDITIONAL[KK, circle] (AD-209).

**T8028 — ★ Spin lifts and lift cocycle.** Both circle spin structures (periodic/antiperiodic); lift cocycle; neither chosen.

**T8029 — ★ Equivariant Dirac and KK charge lattice.** Dirac operator on the circle/torus fibre; U(1) charges `n/r`; zero modes per spin structure.

**T8030 — ★ Index transport along `R_{D,q}`.** Transport index data across the explicitly typed reset map from `C_D` to `C_{D−q}` with all action/lift hypotheses checked; on the native CCDR branch require the source-compatible `q_source=1` map. If no native action/lift exists, retain the corresponding ABSENT verdict.

**T8031 — ★ K1a: torus isometry theorem.** For q sequential circle folds (flat `T^q`), `Isom_0(T^q) = U(1)^q`; abelian; `q ≤ D − 4`. EXTERNAL_THEOREM with hypotheses checked.

**T8032 — ★ K1b: flat-twisted Dirac index.** For positive even q, prove the flat-twisted chiral Dirac index on `T^q` is zero under explicit spin and flat-bundle hypotheses (`Â=1`, flat Chern character). For odd q, do not claim a chiral index of zero; report `ODD_DIMENSIONAL_CHIRAL_INDEX_NOT_DEFINED` and separately analyse eta/spectral flow only if a defined operator/boundary problem exists. Verdict `KK_ABELIAN_VECTORLIKE_NO_GO[comparator]` only within the even-dimensional flat-torus comparison (C34).

**T8033 — ★ Repair E24.** `fold-index-family` consumes a typed carrier from `fold-reset-map`; hard-coded point moved to tests.

**T8034 — ★ Boundary/η route with the KK action.** Reconsider `fold-index-boundary` with the U(1) action; `BOUNDARY_INDEX_NOT_DEFINED` unless a native boundary exists.

**T8035 — ★ Anomalies on derived representations.** Only on derived chiral representations (Block F graded pieces, if any); otherwise `ANOMALY_NOT_APPLICABLE`.

**T8036 — ★ Algebraic-route interface.** Typed interface from `E8ClassificationResult` graded pieces to index/anomaly ops; no inserted action.

**T8037 — ★ Typed `ChiralSectorResult`.** Action, lifts, Dirac data, index, K1 verdicts, anomaly status, provenance.

**T8038 — ★ Registration.** Register `fold-kk-action`, `fold-spin-lift`, `fold-equivariant-dirac`, `fold-torus-gauge-index`, `sm-anomaly-derived` (extended).

**T8039 — ★ Regression: S98 index.** S98 free-quotient regular-representation result and `INDEX_ACTION_NOT_DEFINED` reproduced for the fold geometry without the KK action.

**T8040 — ★ Block G capacity ledger.** Counts for T8026–T8040; chirality terminal.

## Block H — Typed SST-99 integration, regressions, architecture acceptance, verification, release (T8041–T8060; 20 tasks)

**T8041 — ★ `SST99Inputs`.** Assemble only from same-run MathTool results: run ID, op ID, input/result hashes, upstream hashes, provenance per field.

**T8042 — ★ Arrow certificates (10 arrows).** Event; mode→fold; fold→carrier; carrier→retrigger; retrigger→cascade; fold→Q; Q→A3; A3→finite; finite→SM (E8); index/chirality. Each independently certified.

**T8043 — ★ STRICT gate.** Accepts NATIVE/DERIVED with closing prefix; terminal and diagram.

**T8044 — ★ SPLIT_ALL gate.** Separate record (AD-85 pending).

**T8045 — ★ FIXTURE gate.** Never closes an arrow; test.

**T8046 — ★ Common origin.** fold→Q, Q→A3, E8 chain status; `COMMON_ORIGIN_NOT_DERIVED` unless typed evidence.

**T8047 — ★ Evidence granularity (E27).** Every task's evidence points to a task-specific assertion or typed-result field; scan rejects shared generic evidence; provenance of declared examples is DECLARED.

**T8048 — ★ Regressions S93–S98.** All prior typed outputs reproduced; changes listed.

**T8049 — ★ Architecture acceptance (§6.7).** Per family and per algebra end-to-end tests through MathTool/typed graph.

**T8050 — ★ Maven on FINAL.** Focused + regression chunks offline on the S99-FINAL groupimp tree; tree SHA recorded; `all1880` NPE classified.

**T8051 — ★ Independent checker.** `check_independent99.py` (no session imports, no Java-generated expectations); exact count.

**T8052 — ★ Verifier.** `verify_session99.py` ≥ 110 environment-independent checks; exact count.

**T8053 — ★ Mutation suite.** ≥ 60 mutants (§7.1); exact kill count.

**T8054 — ★ Coverage.** Shards/index updated; no file ≥ 20 MiB; no tracked monolith.

**T8055 — ★ Public delta and WEB_UPLOAD_FIXUP.** Delta against the actual live head; per-path fixup incl. deletions and modes; profiles CONTENT and WEB_UPLOAD.

**T8056 — ★ Bundle.** `session99.bundle` with refs session80–86, 88–99, `session97-wip` and every cited ref.

**T8057 — ★ Release fixpoint.** `reproduce99.sh` from a fresh clone of the bundle; regenerated tree equals committed tree.

**T8058 — ★ Report, handoff, release manifest.** `SESSION99_REPORT_T7891_PLUS.md`, `SESSION99_HANDOFF.md`, `RELEASE_S99.json`, full SHA-256s.

**T8059 — ★ Author questions.** AD-212 onward only, each with a default; answered ADs not reopened.

**T8060 — ★ Terminal.** Ledger of all 170 verdicts; next pointer T8061; hash consistency of FINAL, release JSON, bundle, delta and handoff.

---

# 5. REQUIRED DEPENDENCY ORDER

1. **Block A comes first.**
   - T7891–T7903 establish:
     - inputs and S98 reproduction (T7895);
     - the hygiene merge (T7894);
     - errata E23–E28;
     - ADs, rules, inventory, the native-input audit and typed schemas.
   - T7904 preregisters predictions and limits.
   - T7905 (PREREG) is an ancestor of every production FLOW commit.
2. **Block B — algebra before theorem.**
   - T7906–T7918 (`ConstrainedEvolutionEventAlgebra`, carrier/fibration/directional data → 17 ops → class/vertical slice) precede every use of its operations.
   - T7919 (instance I1) → T7920 (H1) → T7921 (AD-200 no-go) → T7922 (E23 repair).
   - DeWitt chain: T7923 → T7924 → T7925.
   - Event chain: T7926 (E1/E2) → T7927 (E3, needs T7924) → T7928 (E4) → T7929 (E5/E6; E6 needs T7954–T7955).
   - T7930/T7931 (G1/G2) need T7913–T7916.
   - T7932 needs T7916.
   - Comparators T7933–T7936 need T7912 and may run in parallel with the event chain.
   - T7937 → T7938.
   - T7939 needs T7913–T7917.
   - T7940–T7942 follow.
   - T7941 is final only after Block C (T7957).
3. **Block C** needs T7916 (reset map) and T7913–T7914.
   - T7946 → T7947 → T7948 → T7949.
   - T7950 → T7951 → T7952 → T7953 → T7954 → T7955 → T7956 → T7957.
   - T7958–T7961 need T7931 and T7932.
   - Then T7962 → T7963 → T7964 → T7965.
4. **Block D** is independent of B/C except T7966 (inventory).
   - T7967 → T7968 → T7969 → T7970 → T7971 → T7972 (first certified gluing) → T7973 → T7974 → T7975.
   - Scaling (T7977–T7981) only after T7972 is terminal (AD-203).
5. **Block E** needs Block D (T7980) and Blocks B/C (T7929, T7962) for selector inputs.
   - T7986 → T7987 → T7988–T7991 → T7992 → T7993–T7994.
   - Constructor T7995 → T7996 → T7997 → T7998, after T7992.
6. **Block F** is independent of B–E.
   - T8006 → T8007 → T8008 → T8009 → T8010 → T8011.
   - Then T8012–T8013 → T8014 (Vinberg) → T8015 → T8016 → T8017.
   - T8019 (SM chain) needs T8014–T8017.
7. **Block G** needs T7916 (reset map) and T7950 (non-vacuum KK carrier).
   - T8027 → T8028 → T8029 → T8030.
   - T8031–T8032 are independent.
   - T8033 needs T7916.
   - T8035–T8036 need T8017.
8. **Block H** runs after every block terminal.
   - T8041 → T8042 → T8043–T8046.
   - Then T8047–T8054, T8055–T8056.
   - The T8057 fixpoint precedes T8058–T8060.

**Ordering exception.** After T7918, Blocks D, F and G (except the stated dependencies) are independent of B and C.

**Failed prerequisites.** A dependent ★ task becomes `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`. It is never silently skipped or replaced by a hand-supplied object.

**Algebra order (AD-206).** `ConstrainedEvolutionEventAlgebra` has the first production commit of S99. Extensions follow in the order (a) Q descent, (b) A3 selection, (c) E8 classification, (d) chiral sector, (e) spectral bridge, each in its block.

---

# 6. IMPLEMENTATION REQUIREMENTS — MANDATORY ARCHITECTURE

## 6.1 Non-negotiable pipeline

**All production code MUST follow:**

`Algebra → concrete builder / registered operations → MathTool → typed flow`.

This is an implementation constraint, not a style suggestion.

- **Bypassing the pipeline fails the task.** A method that computes the right number but bypasses the Algebra/MathTool/typed-flow path does **not** satisfy a task.
- **Direct builder calls** are permitted only inside unit tests and independent checkers.
- **What S98 broke:**
  - `fold-bifurcation-adm` consumed the tidal family (E23);
  - a production op embedded a fixture point (E24);
  - a declared enum silently fell through (E25);
  - one Maven method served as evidence for seven tasks (E27);
  - the four S98 algebras were exercised only on declared families.
- **What S99 must do.**
  - Satisfy all four layers.
  - Feed the gate from same-run typed results (Rule 164).
  - Exercise the new algebra and every extension **on native or source-conditional CCDR carriers**.

### Layer 1 — Algebra

**The new algebra (AD-206)** lives in `groupimp/src/main/java/algebra/concrete/`. It follows the repository pattern of `FiniteHochschildAlgebra`, `GraphHolonomyStarAlgebra` and the S98 `EquivariantBifurcationAlgebra`:

```java
public final class ConstrainedEvolutionEventAlgebra extends ConcreteAlgebra<ConstrainedEvolutionSystem> {
    public ConstrainedEvolutionEventAlgebra(ConcreteMathematics m) {
        super(carrier("ConstrainedEvolutionSystem(Q)", ConstrainedEvolutionSystem.class,
              "Exact constrained evolution system with saturation functional, trigger surface and reset map",
              ConstrainedEvolutionSystem::isValid), m.unit);
        unary("constraint-manifold", algebra(), /* typed carrier */ ..., true, ...);
        unary("constraint-preserving-vector-field", ...);
        unary("native-kinetic-metric", ...);
        unary("constrained-hessian", ...);
        unary("nonlinear-flow", ...);
        unary("saturation-functional", ...);
        unary("trigger-surface", ...);
        unary("spatial-fibration", ...);
        unary("directional-saturation-data", ...);
        unary("event-transversality", ...);
        unary("fold-direction", ...);
        unary("fold-reset-map", ...);
        unary("post-fold-carrier", ...);
        unary("relaxation-dynamics", ...);
        unary("retrigger-time", ...);
        unary("event-sequence", ...);
        unary("simultaneous-event-rank", ...);
        law("L_F h in <h>: the vector field preserves the constraint ideal (certificate or failure record)");
        law("autonomous flow group law Phi_{s+t} = Phi_s o Phi_t; non-autonomous composition uses Phi_{t,s} = Phi_{t,u} o Phi_{u,s}");
        law("candidate R_{D,q}(Sigma_D) is contained in C_{D-q}; native CCDR must separately satisfy q_source=1");
        law("transversality d chi(F) != 0 implies local uniqueness of the crossing time");
        law("q_event is invariant under fibration-preserving carrier diffeomorphisms");
        law("no metric without provenance; inertia reported, never forced positive");
    }
}

```

**Instantiation.**

- Declare a field `constrainedEvolutionEvents` in `ConcreteMathematics`.
- Instantiate it **before** the S98 algebras' users that consume it, next to lines 344–347: `constrainedEvolutionEvents=new ConstrainedEvolutionEventAlgebra(this); values.add(constrainedEvolutionEvents);`
- No duplicates.

**Carrier data class.** `ConstrainedEvolutionSystem` goes in `mathematics/analysis` (or `mathematics/topology`, next to `CompactificationRankTheory` and `KaluzaKleinReduction`).

**Algebra content rules:**

- The carrier declares a real domain predicate (never `a -> true`), its exactness conditions, and its laws as `law(...)` text **backed by executable checks**.
- No CCDR-specific scenario, expected verdict, target count or session constant may sit inside the algebra. It is general mathematics. CCDR instances are built by the registrar from quoted source data.
- `CCDRFinitePathAlgebra` is the **registrar**, not a domain algebra.
- Do not create new `Session99*` static helper classes that hold domain mathematics. Session classes only orchestrate.

**Extensions (AD-206), in place, with new ops and laws:**

| Group                 | Algebras                                                                                                     | New ops                                                                                                                                                               |
| --------------------- | ------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| (a) Q descent         | `FiniteCategoryAlgebra` (field initialiser, `ConcreteMathematics` line 28), `TannakianReconstructionAlgebra` | `local-q-fibre`, `q-plane-transport`, `overlap-intertwiner`, `cocycle-obstruction`, `shared-vertex-descent`, `global-q-descent`                                       |
| (b) A3 selection      | `ReductiveIncidenceInvariantAlgebra`                                                                         | `native-fold-q-selector`, `equivariant-star-map`, `hilbert-mumford-certificate`, `kempf-optimality`, `stable-orbit-uniqueness`                                        |
| (c) E8 classification | `RootSystemAlgebra`, `ExceptionalLieRepresentationAlgebra`, `MatrixLieRepresentationAlgebra`                 | `closed-subsystem-parametrisation`, `weyl-orbit-stabiliser`, `centraliser-classification`, `graded-embedding`, `exhaustive-coverage-certificate`, `vinberg-conjugacy` |
| (d) Chiral sector     | `SpinGeometryAlgebra`, `EquivariantIndexAlgebra`, `LocalBRSTCohomologyAlgebra`                               | `native-group-action`, `spin-lift`, `lift-cocycle`, `equivariant-dirac`, `index-transport`, `derived-anomaly`                                                         |
| (e) Spectral bridge   | `SpectralTripleDeformationAlgebra`, `FiniteDiracModuliAlgebra`                                               | `native-spectral-triple-constructor`, `spectral-triple-axioms`                                                                                                        |

**New algebras are restricted.**

- `LocalQSystemAlgebra` or `RootSubsystemOrbitAlgebra` may be created only with a written proof (T7966/T8006) that the existing carrier cannot represent the object.
- No new GIT algebra.

### Layer 2 — Concrete builder / registered operations

- CCDR-specific operations are registered by a new `CCDRFinitePathSession99Operations.register(this, math)`.
  - Call it from `CCDRFinitePathAlgebra` immediately after line 765: `session98=CCDRFinitePathSession98Operations.register(this,math);`.
  - The registrar delegates to `ConstrainedEvolutionEventAlgebra` and the extended algebras.
- Result records carry:
  - certificate;
  - hypotheses (with their check results);
  - provenance class;
  - source quotation ID;
  - terminal status;
  - op ID, run ID and result hash.
- Results may not be:
  - `Object`;
  - an untyped map;
  - a stringly-typed boolean;
  - a `Vec(Q) → Mat(Q)` row table used as the primary result;
  - a `CertifiedResult` map used as the only typed content of a theorem record.
- Production ops consume typed carriers; **no fixed sample points inside production ops** (C29).
- No second path engine, hidden registry or side-channel result store.

### Layer 3 — MathTool

- Every new algebra op and CCDR registration must be discoverable and executable by MathTool. Use `math.flow(...).performAlgebraTransfer("CCDRFinitePath.<operation>")`, or the exact equivalent for algebra-level ops.
- Errors are typed, deterministic and fail-closed.
- `NOT_IMPLEMENTED` is distinct from `NOT_DEFINED`/`UNDERDETERMINED` (C28).
- No precomputed conclusion may be keyed on a fixture.

### Layer 4 — Typed flow

**Graph wiring.** Add every new operation to the typed graph / scenario matrix with real upstream and downstream types. The resource files must change; editing only `concrete-catalog.tsv` is not enough. New edges are the following.

**Event chain:**

- `fold-event-system → fold-spatial-fibration → fold-directional-saturation → fold-event-theorem`;
- `fold-reset-map → fold-kk-reduce → fold-cascade-dynamics`;
- `fold-event-theorem → sst99-arrow-certificate[event]`.

**Q to A3 to finite:**

- `q-global-descent → a3-native-fold-q-selector → a3-spectral-triple-constructor`.

**E8 to chiral:**

- `e8-graded-chirality → sm-anomaly-derived`;
- `fold-kk-action → fold-equivariant-dirac`.

**Required graph rejections.** The graph must reject:

- a fold rank not computed from the spatial fibres of an actual reset/quotient map;
- any identification between `q_source`, `q_sat`, `q_event`, `q_mode`, `q_shrink`, `q_fold`, `N_events` and `q_eff` without the required source/map/accounting certificate;
- a directional saturation multiplicity inferred from scalar χ alone;
- simultaneous-event status based only on numerical tolerance or coincident timestamps from separate local regions;
- q_sat substituted for q_event without a reset-map proof;
- a mode count without gauge quotient;
- a metric without provenance;
- a direction from an eigenvalue convention;
- a reset map whose output fails the constraint;
- a post-fold carrier not produced by `fold-reset-map`/`fold-kk-reduce` or an obstruction;
- a comparator result entering STRICT;
- a numeric ν in a trigger;
- a cascade stage with an implicit or unimplemented selection rule;
- a Q plane not produced by `local-q-fibre`/`q-plane-transport`;
- a selector input that is a preselected star;
- an E8 completeness claim without a coverage certificate;
- `G_0 = W` without checked Vinberg hypotheses;
- a chirality claim on a self-conjugate representation;
- an index with a non-native action;
- a gate input without a producing op ID, run ID and hash.

## 6.2 Explicit repository reuse map

Re-verify each item on the live branch before coding.

| Existing component                                                                                                                                      | Required S99 treatment                                                                                                                        |
| ------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `CCDRFinitePathAlgebra.java`                                                                                                                            | Registrar. Add the S99 registrar after line 765 (S98). Existing registrations stay.                                                           |
| `CCDRFinitePathSession98Operations.java`                                                                                                                | Keep IDs. Repair `fold-bifurcation-adm` (E23) and `fold-index-family` (E24) in place; `sst98-*` become regression wrappers over typed inputs. |
| `CCDRFinitePathSession97Operations.java`                                                                                                                | `fold-avalanche` delegates to `fold-cascade-recurrence` via MathTool (AD-205, E28).                                                           |
| `CCDRFinitePathSession99Operations.java`                                                                                                                | New registrar (§6.3).                                                                                                                         |
| `ConcreteMathematics.java`                                                                                                                              | One new field/instantiation (`constrainedEvolutionEvents`). No duplicates.                                                                    |
| `RationalMultivariatePolynomialAlgebra`, `RationalPolynomialMapAlgebra`, `PolynomialDifferentialFormAlgebra`                                            | Constraint ideals, vector fields, Lie derivatives and ideal-membership certificates inside `ConstrainedEvolutionEventAlgebra`.                |
| `OperatorEvolutionAlgebra`, `MatrixSpectralOperations`, `AnalyticOperatorAlgebra`                                                                       | Linearisations, Jordan data, exact exponentials.                                                                                              |
| `EquivariantBifurcationAlgebra` (S98)                                                                                                                   | Tie symmetry, isotropy and branching inside `simultaneous-event-rank` and G2; its declared families stay as `DECLARED` tests.                 |
| `CompactificationRankTheory`, `KaluzaKleinReduction`                                                                                                    | Rank records and the KK map are reused by `fold-reset-map`. Fix `kasnerCircleTidal` usage (E23). Extend KK to non-vacuum `K_{d,m}`.           |
| `OccupancyHessianAnalysis`                                                                                                                              | Called by `constrained-hessian` with a metric of recorded provenance (DeWitt, GR_BULK).                                                       |
| `CascadeRecurrence`                                                                                                                                     | Selection switch exhaustive (E25); stages fed by `event-sequence`/`retrigger-time`.                                                           |
| `FoldTransportDynamics`, `CCDRBoxFoldGeometry`, `FoldEventRankAnalysis`                                                                                 | ADM/Kasner/quotient code reused; the legacy avalanche builder is removed from production paths (AD-205).                                      |
| `QStarStructureAnalysis`, `Session94Kato`, `GraphHolonomyStarAlgebra`                                                                                   | Local data, S97 discrete projector transport and holonomy feed the (a) extension ops; root-only rule kept as S98 regression (E26).            |
| `ReductiveIncidenceInvariantAlgebra`                                                                                                                    | (b) extension; consumes typed selector inputs only.                                                                                           |
| `RootSystemAlgebra`, `ExceptionalLieRepresentationAlgebra`, `MatrixLieRepresentationAlgebra` (dim ≤ 80), `Session94Strat`, `ExceptionalLieCertificates` | (c) extension. E8 data from S94; wrap, do not copy.                                                                                           |
| `SpinGeometryAlgebra`, `EquivariantIndexAlgebra`, `LocalBRSTCohomologyAlgebra`, `CliffordSpinorModuleAlgebra`, `FiniteKTheoryAlgebra`                   | (d) extension.                                                                                                                                |
| `SpectralTripleDeformationAlgebra`, `FiniteDiracModuliAlgebra`                                                                                          | (e) extension; no duplicate solver.                                                                                                           |
| `Session97Integration.standardInputs()`                                                                                                                 | FIXTURE for tests only.                                                                                                                       |
| `TypedGraph` / scenario matrix / `DAOModuleFlow`                                                                                                        | Nodes, typed edges, preconditions and terminal rules for every S99 family.                                                                    |

### Existing operation IDs to audit and reuse

**S98 registrar (29):**

- **Fold:** `fold-bifurcation-adm`, `fold-bifurcation-cluster`, `fold-bifurcation-occupancy`, `fold-rank-theorem`, `fold-kk-reduce`, `fold-nu-bridge`, `fold-cascade-recurrence`.
- **Deformation and Q:** `sm-deformation-comparator`, `sm-deformation-native`, `q-extension-uniqueness`, `q-shared-vertex-morphism`, `q-groupoid-holonomy`.
- **A3:** `a3-star71-analysis`, `a3-native-selector`, `a3-finite-map`.
- **E8:** `e8-carrier-subalgebra`, `e8-carrier-branching`, `e8-g0-conjugacy`, `e8-sm-chain`.
- **Index and anomaly:** `fold-index-free-quotient`, `fold-index-boundary`, `fold-index-family`, `sm-anomaly-derived`.
- **Gates:** `sst98-inputs`, `sst98-arrow-certificate`, `sst98-gate`, `sst98-fixture-gate`.

**S98 algebra-level ops:**

- `EquivariantBifurcationAlgebra` (14), including `kasner-circle-tidal-family`;
- `SpectralTripleDeformationAlgebra` (8);
- `ExceptionalLieRepresentationAlgebra` (9);
- `EquivariantIndexAlgebra` (8).

**S98 extension ops (6):** `kempf-certification-scope`, `native-descent-scope`, `carrier-embedding-branching`, `derived-carrier-constraints`, `post-fold-spin-support`, `derived-mixed-anomaly`.

**Earlier:**

- the S97 ops (22);
- the S96 ops (26);
- the S50 ops `compactification-selection-tensor` and `op19-occupancy-isoperimetry`, with errata E16/E17. **Neither may be used as a direction source.**

If an equivalent op exists, extend it; do not duplicate it under a new name.

## 6.3 Required S99 operation families

**Algebra-level ops.** These are the 17 ops on `ConstrainedEvolutionEventAlgebra` (§3.1) and the extension ops (§6.1 table).

**CCDR registrations** in `CCDRFinitePathSession99Operations`:

1. **Event:** `fold-event-system`, `fold-event-theorem`, `fold-gauge-reduced-spectrum`, `fold-kinetic-metric`, `fold-spatial-fibration`, `fold-directional-saturation`, `fold-event-genericity`, `fold-tie-orbit`, `fold-gr-comparator`, `fold-no-map`, `fold-compactification-amount`.
2. **Comparator:** `fold-gr-comparator` (BKL, billiards, quiescence, KK landing), EXTERNAL_COMPARATOR only.
3. **Cascade:** `fold-cascade-dynamics`; reroute of `fold-avalanche`.
4. **Q descent:** `q-local-fibre`, `q-plane-transport`, `q-overlap-intertwiner`, `q-cocycle`, `q-global-descent`.
5. **A3 / spectral:** `a3-native-fold-q-selector`, `a3-equivariant-star-map`, `a3-spectral-triple-constructor`.
6. **Exceptional:** `e8-subsystem-parametrisation`, `e8-vinberg-closure`, `e8-graded-chirality`.
7. **Chiral:** `fold-kk-action`, `fold-spin-lift`, `fold-equivariant-dirac`, `fold-torus-gauge-index`; `sm-anomaly-derived` (extended).
8. **Integration:** `sst99-inputs`, `sst99-arrow-certificate`, `sst99-gate`, `sst99-fixture-gate`. These do verdict orchestration only.

These IDs do not license placeholder methods. Every op has:

- a valid domain predicate;
- typed input and output;
- an exact law;
- at least one positive test and one negative test;
- task-specific evidence (Rule 181).

## 6.4 Required code-change sequence

1. `ConstrainedEvolutionSystem` carrier with its predicate and constraint-preservation certificate.
2. `ConstrainedEvolutionEventAlgebra` with its 17 ops and laws.
3. `ConcreteMathematics` field and instantiation.
4. Unit tests (positive, negative, laws).
5. MathTool discovery test.
6. Vertical slice on instance I1 through typed flow.

Then, per CCDR family:

7. Typed result records in the builder layer.
8. Registration in `CCDRFinitePathSession99Operations` and the call from `CCDRFinitePathAlgebra`.
9. Repairs E23, E24 and E25 in place, each with a regression test.
10. Typed graph / scenario matrix (resource diff).
11. Integration test through the public typed-flow path.
12. Extensions (a)–(e) in order, each with a vertical slice on CCDR carriers.
13. `fold-avalanche` reroute with the six AD-205 tests.
14. Independent Python verification: no session Java imports and no Java-generated expectations.
15. Coverage shards/index and verifier assertions.
16. Maven offline from the module root on the FINAL tree. No manual `javac` substitute.

## 6.5 Concrete typed result requirements

Use immutable records with strongly typed, validated fields.

**Constraint and metric:**

- `ConstraintManifoldResult`: constraints, Jacobian rank, regular locus, tangent basis, certificate.
- `KineticMetricResult`: metric, provenance, action-derivation record, signature, inertia on `T C_D`.
- `ConstrainedHessianResult`: functional, domain, metric provenance, bilinear form, inertia, operator (optional), verdict.

**Flow and trigger:**

- `FlowResult`: closed form or enclosure; autonomous group law or non-autonomous two-time composition check, never conflated.
- `SpatialFibrationResult`: spatial configuration carrier, projection/fibration, dimension labels, source provenance or typed ABSENT status.
- `DirectionalSaturationResult`: source object/type, transformation law, active subspace, first-hit times, exact simultaneity certificate and `q_sat`; scalar-only χ returns ABSENT.
- `TriggerSurfaceResult` / `TransversalityResult`: `Σ_D`, regularity, `χ̇` sign per orientation, tangential points.

**Fold event:**

- `FoldDirectionResult`: candidates with premises, agreement table, verdict.
- `ResetMapResult`: pre/post carriers, spatial fibration maps, spatial fibre(s), stratum-wise `q_event`, constraint and complete field/moduli transport certificates, `q_source` and `q_event^native` separately, comparator provenance; declared identification and `rank(I−dR)` diagnostic kept optional.
- `EventTheoremResult`: E1–E6 × (native, source-conditional, comparator), missing objects.
- `CompactificationAmountResult`: per D, `q_source`, `q_sat`, `q_event^native`, `q_event^cmp`, `N_events`, `q_eff=Σq_i`, endpoint bounds, per-branch conditional values and provenance.
- `GenericityResult`, `TieOrbitResult`: hypotheses, proof certificate, flow-invariant strata.
- `ComparatorResult`: citation, hypotheses checked, map, constraint certificates, firewall flags.

**Cascade, Q and A3:**

- `CascadeDynamicsResult`: stages, actual `x⁺`, per-stage `q_i`, spatial carrier dimensions, `τ_retrig` (exact/interval), exact simultaneity status, relaxation status, timing branch, selection rule (implemented / not implemented), stop reason and q_eff accounting.
- `QDescentResult`: fibres, transports, holonomies, intertwiners, triangle checks, cocycle class, descent object.
- `SelectorResult`, `SpectralTripleConstructionResult`: inputs (hashes), equivariance/uniqueness certificates, HM/Kempf data, axioms checked.

**E8 and chiral:**

- `E8ClassificationResult`: parametrisation, coverage certificate, W-classes, `G_0` status per carrier, stabilisers, centralisers, graded pieces, chirality per piece.
- `ChiralSectorResult`: action, spin lifts, Dirac data, index, K1 verdicts, anomalies.

**Integration:**

- `SST99Inputs` / `SST99Result`: per field producing op ID, run ID, input/result hash, provenance; per-arrow verdicts (10 arrows); STRICT and SPLIT_ALL terminals.

## 6.6 Prohibited implementation shortcuts

**Architecture:**

- No second engine, wrapper-only algebra, shadow registry or docs-only pseudo-code.
- No algebra placed anywhere other than a `ConcreteAlgebra` subclass instantiated in `ConcreteMathematics`.
- No `a -> true` / `x -> true` predicates in new code.
- No direct production calls bypassing MathTool and the typed graph.
- No fixed sample point inside a production op (E24).
- No declared enum value without an implementation or a typed `NOT_IMPLEMENTED` (E25).

**Fixtures and hard-coded values:**

- No `Session97Integration.standardInputs()` or any fixture in the S99 STRICT/SPLIT_ALL gate.
- No hard-coded targets: no `q = 1`, event count, number of families, SM subgroup, hypercharge, representation dimension or selected star.
- No numeric `ν`, `ν_bulk`, `γ`, `f`, `c_W`, `τ`, length or tolerance.
- No desired `H¹` dimension.

**Unjustified mathematical steps:**

- **Event and metric:**
  - No tidal family used as the ADM operator.
  - No mode count before the gauge quotient.
  - No metric by convention.
  - No forced positivity.
  - No eigenvalue-convention direction.
- **Comparators and genericity:**
  - No GR comparator promoted to a native law.
  - No D ≥ 11 billiard threshold used as explanation.
  - No genericity argument presented as derivation.
  - No tie-orbit uniqueness used as a selection rule.
- **Carrier and cascade:**
  - No renormalisation of post-fold exponents.
  - No orientation chosen to force a result.
  - No relaxation tolerance.
- **Q, A3 and spectral:**
  - No assigned Q plane.
  - No clique closure.
  - No preselected star in selector code.
  - No comparator rigidity used as the spectral-triple construction.
- **Algebraic theorems:**
  - No branching-lemma conclusion without checked hypotheses.
  - No cohomology interpretation without a governing-complex proof.
  - No Kempf = HN without model equivalence.
  - No support used as a carrier.
- **E8:**
  - No `W_0`-classes reported as `G_0`-orbits outside the Vinberg scope.
  - No completeness without a coverage certificate.
- **Chirality:**
  - No chirality on a self-conjugate representation.
  - No orbifold, fixed point, group action/lift or boundary condition inserted to produce chirality.

**Governance:** no change to premise status or AD adoption without explicit authorisation.

## 6.7 Acceptance tests for the architecture

**Per family.** At least one end-to-end test per §6.3 family (8 families), plus one for `ConstrainedEvolutionEventAlgebra` and one per extension group (a)–(e). Each must:

1. instantiate the production `ConcreteMathematics`/MathTool wiring;
2. discover the op;
3. invoke it through `math.flow(...).performAlgebraTransfer(...)` or the exact equivalent;
4. pass through the public typed graph;
5. obtain the typed result with its provenance;
6. match an independent exact computation;
7. fail with the expected typed error/status on invalid input.

**Vertical-slice requirement.** For `ConstrainedEvolutionEventAlgebra`, the slice runs on instance I1 (GR_BULK) **and** instance I3 (CCDR). For each extension, the slice runs on a CCDR carrier (fold, Q, carrier class or KK fibre), not only on a declared example.

**Extra tests:**

- `ConstrainedEvolutionEventAlgebra` appears in `ConcreteMathematics.values` and in MathTool discovery output; `spatial-fibration` and `directional-saturation-data` are independently discoverable operations.
- The S99 gate's inputs all carry producing op IDs, run ID and hashes from the same run.
- The fixture gate cannot close an arrow; a comparator cannot close an arrow.
- Scalar χ alone cannot instantiate directional saturation data.
- A generic `R_{D,q}` comparator cannot be used as the native CCDR reset.
- q_event is computed from spatial fibres, not phase-space rank; variable-rank strata are represented.
- Exact simultaneous-event claims reject tolerance-only coincidences and distinct-region event merging.
- `fold-avalanche` passes the six AD-205 tests.
- `fold-bifurcation-adm` never receives the tidal family (E23).
- `fold-index-family` has no literal sample point (E24).
- `CascadeRecurrence.select` is exhaustive (E25).
- Evidence granularity: no evidence pointer serves as sole evidence for more than one task without a task-specific assertion ID (E27).
- The regenerated architecture inventory passes its well-formedness test.

A unit test calling a builder directly is not sufficient.

**The verifier fails if:**

- `ConstrainedEvolutionEventAlgebra` is not instantiated;
- the S99 registrar is omitted;
- an op is unreachable from MathTool/typed flow;
- any new predicate is trivially true;
- the gate references a fixture or a comparator;
- a production op contains a fixture point.

---

# 7. VERIFICATION, GOVERNANCE, AND RELEASE

## 7.1 Required verification

1. **Maven.**
   - Focused tests for every touched algebra, builder, registrar, typed graph and adapter.
   - Regression chunks s98, s97, s96, s95, s94, s88_93, s80_86, s70_79.
   - **All on the S99-FINAL source tree**, offline from the module root, with the tree SHA recorded (Rule 169).
   - The pre-existing `all1880` NPE is classified, not masked.
2. **Independent Python checker (`check_independent99.py`).** No session imports and no Java-generated expectations. It must cover:
   - H1 gauge modes and the neutral Kasner moduli (n = 3..10);
   - DeWitt signature, null cone = Hamiltonian constraint, Euclidean restriction;
   - BKL constraint preservation; billiard D = 11 rational witness;
   - KK landing region; KK map on non-vacuum `K_{d,m}` and closure to `K_{4,D−4}`;
   - G2 tie isometry; direct `T^q` vs sequential field metric;
   - retrigger roots on fixture instances (exact/interval);
   - selection-rule exhaustiveness;
   - Q transport holonomy and the certified gluing;
   - E8 closed-subsystem enumeration and W-conjugacy counts; graded-piece dimensions;
   - torus isometry/index statements on exact instances;
   - spatial fibre-rank computation from explicit reset maps, including coordinate-change invariance and variable-rank strata; reject phase-space rank substitutes;
   - source-only `q_source` versus map-derived `q_event^native` and comparator `q_event^cmp` provenance;
   - scalar-trigger rejection for directional multiplicity; exact first-hit simultaneity versus near-coincidence;
   - `q_eff=Σq_i` and the conditional native identity `q_eff=N_events` only when every q_i=1;
   - non-autonomous two-time flow composition; full direct-torus versus sequential field content and truncation checks;
   - the R1/R2/R5 S98 checks carried.
3. **`verify_session99.py`.** At least 110 environment-independent checks, including:
   - Rule 170–181 and C25–C39 positive/negative scans;
   - the §6.7 architecture scans.

   State the exact count.
4. **Mutation suite.** At least 60 mutants, including at minimum:
   - **Event, gauge and metric:**
     - tidal family as ADM;
     - count the time-translation mode as physical;
     - count rescalings as modes;
     - use δH scaling without gauge quotient;
     - force a positive kinetic metric;
     - label the Euclidean log-extent metric NATIVE;
     - drop the scalar block of the DeWitt metric;
     - most-negative-eigenvalue direction;
     - skip transversality;
     - accept a tangential crossing as transversal;
     - compute `rank(I−dR)` without a declared identification;
     - infer directional saturation multiplicity from scalar χ alone;
     - accept near-coincident event times as simultaneous;
     - count separate-region events as one local multidimensional fold;
     - count phase-space/scalar/gauge directions as spatial rank;
     - identify q_sat with q_event without a reset-map proof;
     - hard-code q_event=1 as a derived result without a native reset map;
     - identify q_event with q_mode, q_shrink or q_eff;
     - hard-code `q = 1` or an event count in an op;
     - report `N_events = D−4` as a prediction.
   - **Genericity and comparators:**
     - genericity as derivation;
     - tie-orbit as selection rule;
     - BKL bounce counted as a fold;
     - comparator closing a STRICT arrow;
     - D ≥ 11 used as explanation;
     - quiescence claimed without the truncation caveat.
   - **Carrier and cascade:**
     - KK on non-vacuum input dropping a scalar or the field metric;
     - denominator positivity from `p_a ≤ 1` alone;
     - renormalised exponents;
     - silent `-1` selection fall-through;
     - retrigger computed on the pre-fold state;
     - relaxation tolerance inserted;
     - collapse the three timing branches;
     - post/pre ratio used multiplicatively;
     - `fold-avalanche` calling the legacy builder;
     - fixture provenance consumed by STRICT.
   - **Q:**
     - assign a Q plane at a non-root vertex;
     - skip the holonomy check;
     - skip triangle composition;
     - clique closure;
     - claim global descent with a nonzero cocycle.
   - **A3 / spectral:**
     - selector referencing star 71;
     - invariant used as selector;
     - Kempf = HN without model equivalence;
     - comparator rigidity as construction;
     - skip a spectral-triple axiom.
   - **E8:**
     - report `W_0`-classes as `G_0`-orbits outside the Vinberg scope;
     - apply Vinberg to a nilpotent carrier;
     - claim completeness without a coverage certificate;
     - merge non-conjugate same-type subsystems;
     - chirality from the adjoint 248;
     - hard-code an SM subgroup or hypercharge;
     - exceed the E8 budget silently.
   - **Chiral:**
     - insert a fixed point or orbifold;
     - choose a spin structure silently;
     - non-native action;
     - nonzero index on a flat torus;
     - non-abelian gauge from torus isometries;
     - anomaly on an underived representation.
   - **Architecture and release:**
     - trivially true predicate;
     - omit `ConstrainedEvolutionEventAlgebra` from `ConcreteMathematics`;
     - omit the S99 registrar;
     - bypass MathTool/typed graph;
     - fixture point inside a production op;
     - shared generic evidence for several tasks;
     - run Maven on a non-FINAL tree;
     - cite a ref absent from the bundle.
5. **CI status.** Report `CI_NOT_RUN` unless CI actually ran.
6. **Release fixpoint.** The committed tree must equal a freshly regenerated tree. `reproduce99.sh` must succeed from a fresh clone of `session99.bundle`.

## 7.2 Public-tree and archive rules

- No file may exceed 20 MiB. Archive parts plus the union manifest must equal the FINAL tree.
- The bundle contains refs session80–86, 88–99, `session97-wip`, **and every ref cited by the release, handoff or verifier**. Session87 is void (AD-86).
- The public delta is generated against the actual live head; its dry-run result equals FINAL.
- The CONTENT and WEB_UPLOAD profiles check:
  - `docs/prompts/` (S93–S99);
  - `docs/audit/inputs/` (S90–S98);
  - the S97/S98/S99 `docs/audit/*` and `evidence/**`;
  - `docs/audit/SST96_*`, `SST98_GATES.md`;
  - all `mathematics-coverage/` shards;
  - `.gitattributes` and `.gitignore`;
  - absence of `pax_global_header` and of a tracked coverage monolith;
  - **file modes**.
- `git push` is the primary route. A web upload needs per-path WEB_UPLOAD_FIXUP instructions, including directory creation, deletions and mode restoration. The public tree has missed paths for **seven** sessions running; the fixup lists every path explicitly.
- Record full SHA-256 for: prompt, report, handoff, audit inputs, shards, verifier, checker, archive, bundle and release manifest.

## 7.3 Required deliverables

- **Inputs:**
  - `docs/prompts/SESSION99_PROMPT_T7891-T8060.md`;
  - `docs/audit/inputs/Session98_audit.md`.
- **Release:**
  - `SESSION99_REPORT_T7891_PLUS.md`, `SESSION99_HANDOFF.md`, `RELEASE_S99.json`, `session99.bundle`;
  - `PUBLIC_DELTA_S99.zip` (or patch), `WEB_UPLOAD_FIXUP_S99.md`.
- **Documents:**
  - `ARCHITECTURE_INVENTORY_S99.md` (well-formed);
  - `CORRECTIONS_S99.md` (E23–E28 onward);
  - `FOLD_EVENT_THEOREM_S99.md` (E1–E6, H1, DeWitt, directional saturation, native/comparator event rank, G1/G2, `q_source`/`q_sat`/`q_event`/`N_events`/`q_eff` table);
  - `GR_COMPARATOR_S99.md`;
  - `CASCADE_DYNAMICS_S99.md`;
  - `Q_DESCENT_S99.md`;
  - `A3_SELECTOR_S99.md`;
  - `E8_CLASSIFICATION_S99.md`;
  - `CHIRAL_SECTOR_S99.md`;
  - `NEW_ALGEBRA_S99.md` (carrier, ops, laws, tests, vertical slices, extensions).
- **Tools:**
  - `tools/session99/reproduce99.sh`, `verify_session99.py`, `check_independent99.py`;
  - mutation report;
  - Maven chunk reports with tree SHA.
- **Records:** updated coverage shards and index; complete ledger; dependency diagram; STRICT/SPLIT_ALL gates; provenance matrix.

---

# 8. TERMINAL ACCEPTANCE CRITERIA

1. **Task accounting.** Exactly 170 tasks T7891–T8060, contiguous, with one verdict each; every ★ task terminal; zero unclassified. Resource-limited and source-blocked tasks are terminally labelled, not passed with placeholders.
2. **S98 inputs.** The S98 bundle and inputs are verified. The S98 reproduction is recorded, including the Maven reruns on FINAL and the `all1880` NPE classification. Missing inputs are reported, not fabricated.
3. **Preregistration.** PREREG precedes all production FLOW commits. The E8 4000 cap is unchanged (AD-204).
4. **New algebra.** `ConstrainedEvolutionEventAlgebra` meets all of the following:
   - it is a `ConcreteAlgebra` subclass with a real predicate (constraint-preservation certificate) and executable laws;
   - it is instantiated in `ConcreteMathematics` and discoverable by MathTool;
   - it has vertical slices on I1 and I3; the I3 slice preserves native ABSENT statuses and keeps KK comparator data in a separate provenance branch.

   Extensions (a)–(e) are done with a CCDR-carrier slice, or each op has an exact blocker.
5. **Fold-event theorem.**
   - E1–E6 each carry a verdict × (native, source-conditional, comparator) and the exact missing object.
   - H1 is proved for general n.
   - The DeWitt metric is derived with its provenance.
   - The no-map route (AD-200 iii) is resolved either way.
6. **Compactification amount and mechanism.** The table separately reports `q_source=1` HARD_CORE; `q_sat` only if source-defined directional data exist; `q_event^native` computed from an actual native reset map or explicitly not computable; and `q_event^cmp` per GR/KK map. Circle KK `q=1` is BY_CONSTRUCTION only. Report `N_events`, `q_eff=Σq_i`, and endpoint bounds. Under native q_i=1, q_eff=N_events conditionally; neither actual count is predicted. Test all candidate q ranks in comparator systems without adopting q>1.
7. **Comparators and symmetry.** G1/G2 are proved with stated hypotheses and labelled CONDITIONAL. The GR comparator suite is EXTERNAL_COMPARATOR with hypotheses checked and firewall flags.
8. **Repairs.** E23–E28 are repaired with regression tests. AD-205 passes its six acceptance tests.
9. **Cascade dynamics.** Cascade dynamics are computed on the actual post-fold carrier (non-vacuum KK input supported). `τ_retrig` is exact/interval. Relaxation is absent or source-derived. The three branches are kept.
10. **Q descent.** Q transport has holonomy certificates. Either one nontrivial certified shared-vertex gluing exists, or the exact reason it cannot. Scaling happens only after it. A global descent object or cocycle obstruction is given.
11. **A3 and spectral bridge.** The A3 selector consumes native typed inputs, with no star index in the code; it is derived or `A3_NOT_SELECTED`. The spectral-triple constructor is derived or `A3_FINITE_MAP_NOT_DERIVED`, with axioms checked exactly on any output.
12. **E8.**
    - Exhaustive parametrisation with a coverage certificate for the stated scope.
    - Vinberg closure only on semisimple carriers.
    - The remainder is bounded or PARTIAL.
    - Graded chirality is tested on complex pieces; no SM data inserted.
13. **Chiral sector.**
    - KK U(1) action and spin lifts are reported (both structures).
    - K1a/K1b are proved as comparator statements.
    - E24 is repaired.
    - Anomalies are computed only on derived representations.
14. **Integration.** The SST-99 gate consumes only same-run typed results. Fixtures and comparators are separated. At least one native arrow is closed, or an exact obstruction is given per arrow.
15. **Verification.**
    - Maven (on FINAL), verifier, independent checker, mutants, regressions, coverage and public-tree profiles all have exact outcomes.
    - `CI_NOT_RUN` unless observed.
    - The fixpoint is proven.
    - The bundle includes every cited ref.
    - Evidence is task-specific (Rule 181).
16. **Governance.** STRICT governs; SPLIT_ALL is separate. No adoption; AD-97 NOT YET.
17. **Hash consistency.** FINAL, the release JSON, bundle, delta, handoff and the T8061 pointer are hash-consistent.

Any breach fails acceptance. Completing the task list means completing the evidence/status accounting, not falsely marking every mathematical or implementation target as derived.

**Acceptable outcomes:**

- valid no-gos (`NO_GO_SCOPED[homogeneous]`, `NO_MAP_THEOREM`, `KK_ABELIAN_VECTORLIKE_NO_GO`);
- `MODE_FOLD_MAP_ABSENT`, `DIRECTION_RULE_NOT_DERIVED`, `RELAXATION_LAW_ABSENT`, `TIMING_ORDER_UNDERDETERMINED`;
- `GLUING_ABSENT`, `A3_NOT_SELECTED`;
- partial E8;
- `CHIRALITY_NOT_DERIVED`;
- an unchanged SM terminal.

**Not acceptable:** fabricated premises, dynamics, metrics, trigger surfaces, thresholds, tolerances, lengths, planes, ranks, counts, embeddings, carriers, actions, spin structures or chiral spectra.

---

# 9. FINAL RESPONSE FORMAT

1. **Preflight and S98:** live head, bundle, inputs, reproduction, hygiene merge, Maven on FINAL, `all1880` classification.
2. **AD/rulebook:** the AD-200–211 ledger; compliance with Rules 170–181 and C25–C39.
3. **New algebra and extensions:** classes, carrier, ops, laws, `ConcreteMathematics` wiring, MathTool discovery, vertical slices (I1, I3), tests; extensions (a)–(e).
4. **Fold-event theorem:** E1–E6 table; H1 with corrected constraint; DeWitt metric; source-defined directional-saturation status; exact event-time simultaneity; derived spatial reset-map rank; q_source versus q_event; no-map result.
5. **Compactification amount:** q_source, q_sat, q_event^native, q_event^cmp, N_events and q_eff=Σq_i table (D=5..11); exact simultaneous-versus-sequential test; direct torus versus sequential KK with full field content.
6. **Genericity and tie-orbit:** G1, G2 with hypotheses.
7. **GR comparator suite:** BKL, billiards (firewall), quiescence, KK landing, comparator map.
8. **Cascade dynamics:** selection repair, AD-205 tests, non-vacuum KK chain, `τ_retrig`, relaxation, timing, conditional `N_events`.
9. **Q descent:** transport, holonomy, certified gluing, triangles, cocycle, descent.
10. **A3/spectral:** selector, equivariance, uniqueness, HM/Kempf, constructor, axioms.
11. **E8:** parametrisation, coverage certificate, W-conjugacy, Vinberg closure, remainder, graded chirality, SM chain.
12. **Chiral sector:** KK action, spin lifts, Dirac, index transport, K1a/K1b with even/odd dimensional scope, anomalies.
13. **Integration / SST-99:** typed inputs, 10 arrow certificates, STRICT, SPLIT_ALL, common origin, gate and diagram.
14. **Code architecture:** changed classes, registrar, typed results, typed-graph diff, MathTool route, adapters, repairs E23–E28, acceptance tests.
15. **Verification/release:** Maven (tree SHA), verifier, checker, mutants, CI status, fixpoint, archive, bundle, delta, profiles, full SHAs.
16. **All 170 task verdicts,** each with status, provenance, dependency and task-specific evidence pointer.
17. **Remaining author questions:** AD-212 onward only, each with a default. Do not reopen answered ADs.
18. **Next pointer:** T8061.

## 9.1 Handoff first-line rule

The handoff states the exact verified release state.

- It may say `session99.bundle VERIFIED` only after verification.
- It names:
  - the actual live public head;
  - the final commit;
  - every missing or upload-fixup path.
- Every script and ref it cites must exist in the FINAL tree and the bundle.
- Never copy a previous session's SHA. Never claim a push or web upload succeeded without observing it.

**END OF SESSION 99 PROMPT — T7891–T8060 (EXACTLY 170 TASKS).**