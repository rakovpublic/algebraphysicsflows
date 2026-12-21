# CORRECTIONS_S98 (T7726, T7881)

Errata found in the Session 97 release and their Session 98 repair. Correction locks C13–C24 are binding; the column *enforced by* names the code or check.

| id | location | finding | repair |
|---|---|---|---|
| E18 | docs/audit/ARCHITECTURE_INVENTORY_S97.md | component table iterates a string character by character (one row per letter) | T7730 regenerates ARCHITECTURE_INVENTORY_S98.md with a well-formedness test (>= 6 non-empty cells per row) |
| E19 | CCDRFinitePathSession97Operations (sst97-arrow-certificate, sst97-gate) -> Session97Integration.standardInputs() | the gate builds fixed sample inputs internally (Kasner p = (-2/7, 3/7, 6/7), fixture occupancy) | T7871-T7878: SST98Inputs assembled from same-run MathTool results with op ids and hashes; standardInputs() kept as FIXTURE for tests (sst98-fixture-gate) |
| E20 | FoldEventRankAnalysis.avalanche | one (chi0, f, gamma) fixture for all stages, immediate re-trigger, implicit shortest-extent selection | T7796-T7810: fold-cascade-recurrence with stage-indexed symbolic f_i, gamma_i, r_i = A_pre/A_post, declared selection rule, three timing branches; fold-avalanche becomes a deprecated adapter |
| E21 | session97.bundle / MAVEN_S97.json | refs/heads/session97-wip (5196969d) absent from the bundle; Maven chunks s95..s70_79 ran on the WIP-4 source tree | T7725 reruns the S97 chunks on the S97-FINAL tree; S98 bundle includes session97-wip; all S98 chunks run on the S98-FINAL groupimp tree (Rule 169) |
| E22 | S97 KasnerBianchiModel.update (T7597/T7598: full-state spectrum t*lambda in {0 (x3), -1 (x2), -2 (x1)}) | the full state operator was taken as the block [[0, I], [0, A]]; with the derived variables (delta beta, delta h = t delta H) in log time the autonomous system is [[0, I], [0, I + A]] = [[0, I], [0, -p 1^T]] | T7753-T7755 (C19) |

## Correction locks

| lock | name | enforced by |
|---|---|---|
| C13 | KK dimension | `FoldKKReduction` K_{d,m} labels; checker R5 |
| C14 | KK scalar carrier | `fold-kk-reduce` certificate (`G'` block, radion coefficient) |
| C15 | KK denominator | checker `R5 p_a lower bound`; `pa_lower_bound_first` |
| C16 | nonlinear branching | `fold-bifurcation-adm` → REDUCTION_LINEAR_ONLY; cluster uses an actual residual |
| C17 | finite-group scope | `EquivariantBifurcationAlgebra` finite-group predicates |
| C18 | axial completeness | isotropy-lattice census; checker S_m classes |
| C19 | ADM state coordinates | `fold-rank-theorem` R2 derivation (full state) |
| C20 | cascade ratio | `fold-cascade-recurrence` ratio_orientation = A_pre/A_post; checker |
| C21 | RVM conservation | `fold-nu-bridge` continuity_law |
| C22 | Hessian | `fold-bifurcation-occupancy` positivity_counterexample |
| C23 | free index | `EquivariantIndexAlgebra` −1×Reg; `fold-index-free-quotient` |
| C24 | bounded E8 search | `e8-g0-conjugacy` exhaustive_parametrisation_proof = false → PARTIAL |

T7883 (adapters): `fold-avalanche` output is byte-identical to the S97 build (SHA-256 in `Session98AdapterHashTest`) and is reproduced by the stage-indexed cascade FIXTURE; the adapter itself still calls the legacy builder, so E20's 'deprecated adapter' re-route is **CONDITIONAL**, not done (proposed AD-205).
