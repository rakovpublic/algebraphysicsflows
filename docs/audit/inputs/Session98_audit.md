# Session 98 audit (T7721–T7890) — input to Session 99

**Inputs audited:**
- S98 deliverables;
- `session98.bundle`, sha256 `89c4806941926613bb7c67825054636eb6be11f822fc9167c045b70ef76b4303`;
- the S98-FINAL source `f06095c07cc1db13bf6ca99c9a263d531f3fe60f`, tree `6d9c97f7…`;
- the live public head `bc3a78ded10a834bfa192e0b0dd038c289ed01b1`.

**Date:** 21 December 2026.

## 1. Verdict

S98 is a sound, reproducible release.
- The release figures reproduce.
- The rank theorem's four quantities are kept distinct.
- The KK carrier is derived source-conditionally with the full scalar metric.
- The ν bridge is honest.
- The four mandatory algebras exist and are wired.

But the core mathematical arrows remain where the GPT analysis puts them:
- no nonlinear fold event;
- no native direction geometry;
- no cascade dynamics (only a recurrence);
- Q data only at component roots;
- A3 recognised, not selected;
- E8 bounded rather than complete.

The S98 algebras succeed mainly on declared test families, not on native CCDR carriers. STRICT is 0/9, SPLIT_ALL 1/9; nothing adopted.

## 2. Reproduction

| Check | Result |
|---|---|
| Bundle | verifies; 99 refs incl. `session97-wip` `5196969d` (fixes the S97 E21 gap) |
| Release chain | MERGE `54659917` → PREREG `d773f685` → FLOW `7d1542de` → RESULTS `e1ae82d5` → VERIFY `d1f7edc5` → FINAL `f06095c0` |
| `check_independent98.py` | **109/109 PASS** |
| `verify_session98.py` | **147/147**; mutants **97/97** killed |
| `reproduce98.sh` | regenerated tree equals the committed tree (exit 0) |
| Ledger | PROVEN 107, CONDITIONAL 21, UNDERDETERMINED 15, NOT_DERIVED 26, NO_GO 1 |
| Maven | report: 9 chunks, 218 tests on groupimp tree `3a4937f9`; `all1880` pre-existing NPE (not rerun in this audit) |

## 3. Code and architecture findings (verified in the S98-FINAL source)

| ID | Finding | Where |
|---|---|---|
| E23 | `fold-bifurcation-adm` passes `CompactificationRankTheory.kasnerCircleTidal()` (diagonal `N_i(D−N_i)`, a **tidal** family) to `linearOnly`. The rank theorem's `kasner_circle_spectral_flow` uses the same family. This violates lock C2 (tidal ≠ ADM). | `CCDRFinitePathSession98Operations` l.56; `CompactificationRankTheory` l.82–97 |
| E24 | `fold-index-family` builds a fixed vacuum point `(−1/2, …)` inside a production op. | `CCDRFinitePathSession98Operations` l.89 |
| E25 | `CascadeRecurrence.select()` implements `SHORTEST_EXTENT` and `BRANCH_SELECTED` only; `LEAST_OCCUPANCY` and `SHORTEST_AT_TRIGGER` hit `default: return -1` and surface as `SELECTION_RULE_NOT_DEFINED`. They are unimplemented, not undefined. | `mathematics/topology/CascadeRecurrence.java` l.23–24 |
| E26 | `QStarStructureAnalysis` skips any pair unless both components have a Q basis **and** the shared vertex is the component root, so 276/277 are "undecided" because of missing local data, not because they fail. | `mathematics/jordan/QStarStructureAnalysis.java` l.30–31 |
| E27 | Evidence collapse: T7738, T7740, T7741, T7742, T7745, T7746 and T7747 all cite one Maven method; T7736/T7739 share a label. The S3, two-point and figure-eight examples are labelled `NATIVE`, though they are declared general-mathematics tests. | report task table |
| E28 | `fold-avalanche` still calls `FoldEventRankAnalysis.avalanche` (the report itself marks the reroute CONDITIONAL). | `CCDRFinitePathSession97Operations` l.74 |

Other limits:
- `fold-kk-reduce` accepts only vacuum input, so `K_{d,m}` with m ≥ 1 cannot be iterated through the op.
- `fold-rank-theorem` certifies R1 exhaustively only at n = 3 (5 points); n = 3..10 is in the checker.
- The four new algebra classes are thin (29–50 lines) and delegate to theory classes. This is acceptable as a pattern, but their vertical slices run on declared families.

## 4. Public tree (seventh consecutive session)

Live head `bc3a78de` ("upd", 21 Dec 08:48 +0200, parent `dce43eb2`) has the S98 code; the groupimp tree is identical to S98-FINAL. Versus S98-FINAL it has:

- **41 missing paths:**
  - `.gitattributes`;
  - 10 S97 `docs/audit/*`;
  - `SST96_LAYERED_STRUCTURAL_THEOREM.md`, **`SST98_GATES.md`**;
  - `evidence/session97/**` (22);
  - `inputs/Session92/93/96_audit.md`;
  - prompts SESSION93/94/97.
- a stale `.gitignore`;
- tracked `mathematics-coverage.json` and `pax_global_header`;
- 116 executable-bit losses.

`PUBLIC_FIX_S98_missing_paths.zip` has the exact files from `f06095c0`, the mode list and apply steps.

## 5. Mathematical checks done in this audit

- **R2 / gauge (resolves the S98 "q_mode is scaling-dependent" point).**
  - `δH = −εp/t²` solves `δḢ = −δH/t − p(𝟙ᵀδH)/t` exactly: it is time translation.
  - `δH = c/t` with `𝟙ᵀc = pᵀc = 0` are n−2 neutral Kasner-sphere moves.
  - Constant δβ are coordinate rescalings.
  - So the **physical homogeneous growing-mode count is 0** in both orientations. Any fold instability must be inhomogeneous, curvature-driven or nonlinear. This turns AD-200 into a scoped no-go for the homogeneous route.
- **Kinetic metric.**
  - On diagonal log-extents the DeWitt supermetric is `Σδβ² − (Σδβ)²`. It is Lorentzian, and its null cone is the Hamiltonian constraint.
  - Its restriction to volume-preserving variations is Euclidean.
  - So S98's "declared" Euclidean log-extent metric is derivable from the Einstein–Hilbert action, SOURCE_CONDITIONAL[GR_BULK]. That is a derivation from an action, not a convention, and is compatible with AD-201.
- **Nonlinear comparator.**
  - The Bianchi-II (BKL) Kasner transition `p₁' = −p₁/(1+2p₁)`, `p'_{2,3} = (p_{2,3}+2p₁)/(1+2p₁)` preserves `Σp = 1` and `Σp² = 1` (symbolic check).
  - It is a bounce, not a dimension-removing fold.
- **Billiard threshold.**
  - Stable vacuum Kasner (all `1 + p_a − p_b − p_c > 0`) appears first at spacetime **D = 11**: a three-value ansatz gives min-wall 0.0485 at D = 11 and 0 for D ≤ 10, consistent with Demaret–Henneaux–Spindel.
  - Firewall: this is a comparator coincidence with N ≤ 11, not an explanation.
- **KK landing.**
  - `p'_i = (p_i + p_a/(d−3))/(1 + p_a/(d−3))`.
  - Folding the negative axis of `W1` lands in the all-positive (scalar-quiescent) region for d = 5..11; folding a positive axis does not.
  - Caveat: this holds only in the truncated sector (KK-vector walls persist).
- **Chirality.**
  - The 248 branching is vector-like **by construction** (the adjoint is self-conjugate). Chirality must be tested on complex graded pieces.
  - Sequential circle folds give a flat `T^q`: abelian `U(1)^q`, flat-twisted Dirac index 0. This is a comparator no-go for SM structure or chirality from GR/KK folds alone.

## 6. Answers recorded

- **AD-200–205:** the author's answers (21 Dec 2026), recorded as ANSWERED_BY_AUTHOR:

  | AD | Answer |
  |---|---|
  | AD-200 | keep absent |
  | AD-201 | supply neither by convention |
  | AD-202 | keep three branches |
  | AD-203 | investigate only; first one certified gluing |
  | AD-204 | proof before budget |
  | AD-205 | yes, reroute |
- **AD-206:** answered YES. `ConstrainedEvolutionEventAlgebra` is mandatory and first, plus the five extension groups.
- **AD-207–211:** new defaults (GR comparators, DeWitt metric, KK circle action, Vinberg theorem, tie-orbit).
- AD-195–199 remain pending. Next is AD-212.

## 7. S99 design (T7891–T8060)

Primary target: the **native fold-event theorem E1–E6** and the **`q_event` / `N_events` / `q_eff` table**. These are built on `ConstrainedEvolutionEventAlgebra`, with:
- H1;
- the DeWitt metric;
- genericity G1 and tie-orbit G2;
- a GR comparator suite;
- a no-map route for AD-200.

The expected honest outcome is:
- `q_event = 1` stays HARD_CORE (BY_CONSTRUCTION for a circle reset);
- `N_events, q_eff ≤ D−4` as bounds with conditional per-branch values;
- `DIRECTION_RULE_NOT_DERIVED` and `RELAXATION_LAW_ABSENT` natively, unless the source supplies a law.

The other blocks are:

| Block | Content |
|---|---|
| C | cascade dynamics on the actual post-fold carrier, AD-205 |
| D | Q transport to non-root vertices and one certified gluing |
| E | A3 selector from native inputs and spectral-triple constructor |
| F | E8 exhaustive parametrisation with Vinberg closure for semisimple carriers |
| G | KK U(1) action, spin lifts, torus comparator |
| H | release |
