# Session 71 structural Standard-Model report (T3131–T3300)

Input `b91db42c` (Session 70). Statuses NATIVE / ORBIT_INVARIANT / CONDITIONAL_ON[...] / NO_GO[...] / OPEN from `CCDRFinitePath.struct-gate-71`; the SM comparator is read only by `Session71StructGate`. Frozen P2–P6 rows are carried from their N-gates without upgrade.

**Result: no path reaches STRUCTURAL_SM_DERIVED or STRUCTURAL_SM_CONDITIONAL; all nine are BLOCKED in the author state and in the all-extensions counterfactual.** N-gates unchanged: author 0/0/54, all extensions 0/18/36.

## P1

| Comp | Author | All extensions | Witness | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X7a:SCENARIO, X7b:SCENARIO] | su3:8,su2:3,u1:1 | `P1.L3.hypercharge_ray_native` |
| S2 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X7a:SCENARIO, X7b:SCENARIO] | Z6 | `P1.L3.hypercharge_ray_native` |
| S3 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X5:SCENARIO, X6:SCENARIO, X7a:SCENARIO, X7b:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 | `P1.L1.taste_reduction_native`, `P1.L2.kd_real_structure`, `P1.L3.hypercharge_ray_native` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X7a:SCENARIO, X7b:SCENARIO] | 6Y:primitive | `P1.L3.hypercharge_ray_native` |
| S5 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X5:SCENARIO, X6:SCENARIO, X7a:SCENARIO, X7b:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even | `P1.L1.taste_reduction_native`, `P1.L2.kd_real_structure`, `P1.L3.hypercharge_ray_native` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X16.P1:SCENARIO, X5:SCENARIO, X6:SCENARIO, X7a:SCENARIO, X7b:SCENARIO] | 3 | `P1.L1.taste_reduction_native`, `P1.L2.kd_real_structure`, `P1.L3.hypercharge_ray_native`, `P1.L5.family_index_native` |
| S7 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[H1:SCENARIO] | (1,2)_1/2:1 | `P1.L4.one_higgs_doublet` |
| S8 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[H1:SCENARIO, X6:SCENARIO, Y1:SCENARIO] | QHu^c,QH~d^c,LH~e^c,LHnu^c | `P1.L2.kd_real_structure`, `P1.L4.one_higgs_doublet`, `P1.L6.yukawa_nonuniversal` |
| S9 | OPEN | OPEN | su3+u1em:9 | `P1.L4.ewsb` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P1.L3.local_gauge_fields` |
| S11 | OPEN | OPEN | - | `P1.L4.exotics71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

Minimum repair set (all-extensions state): extensions H1, X16.P1, X17, X5, X6, X7a, X7b, Y1; blocking nodes `P1.L4.ewsb`, `P1.L4.exotics71`.

## P7

| Comp | Author | All extensions | Witness | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | su3:8,su2:3,u1:1 | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S2 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | Z6 | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | 6Y:primitive | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X16.P7:SCENARIO] | 3 | `P7.L2.tripotent_native71`, `SHARED.families_e7` |
| S7 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | (1,2)_1/2:1 | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | QHu^c,QH~d^c,LH~e^c,LHnu^c | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | OPEN | su3+u1em:9 | `P7.L2.tripotent_native71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P7.L1.vertex_connection71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P7.L2.tripotent_native71`, `SHARED.exotics71`, `SHARED.families_e7`, `SHARED.proton_protection71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

Minimum repair set (all-extensions state): extensions X10.P7, X14, X16.P7, X17; blocking nodes `SHARED.ewsb_vacuum71`, `SHARED.exotics71`, `SHARED.families_e7`, `SHARED.proton_protection71`.

## P8

| Comp | Author | All extensions | Witness | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | su3:8,su2:3,u1:1 | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S2 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | Z6 | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | 6Y:primitive | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X16.P8:SCENARIO] | 3 | `P8.L2.bd_orbits71`, `SHARED.families_e7` |
| S7 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | (1,2)_1/2:1 | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | QHu^c,QH~d^c,LH~e^c,LHnu^c | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | OPEN | su3+u1em:9 | `P8.L2.bd_orbits71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P8.L1.vertex_connection71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P8.L2.bd_orbits71`, `SHARED.exotics71`, `SHARED.families_e7`, `SHARED.proton_protection71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

Minimum repair set (all-extensions state): extensions X10.P8, X14, X16.P8, X17; blocking nodes `SHARED.ewsb_vacuum71`, `SHARED.exotics71`, `SHARED.families_e7`, `SHARED.proton_protection71`.

## P9

| Comp | Author | All extensions | Witness | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | su3:8,su2:3,u1:1 | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S2 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | Z6 | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | 6Y:primitive | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X16.P9:SCENARIO] | 3 | `P9.L2.tripotent_native71`, `SHARED.families_e7` |
| S7 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | (1,2)_1/2:1 | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | QHu^c,QH~d^c,LH~e^c,LHnu^c | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | OPEN | su3+u1em:9 | `P9.L2.tripotent_native71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P9.L1.local_covariance71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P9.L2.tripotent_native71`, `SHARED.exotics71`, `SHARED.families_e7`, `SHARED.proton_protection71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

Minimum repair set (all-extensions state): extensions X10.P9, X14, X16.P9, X17; blocking nodes `SHARED.ewsb_vacuum71`, `SHARED.exotics71`, `SHARED.families_e7`, `SHARED.proton_protection71`.

## Frozen paths P2–P6

| Path | Author | All extensions | Blocking (author) |
|---|---|---|---|
| P2 | BLOCKED | BLOCKED | S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11 |
| P3 | BLOCKED | BLOCKED | S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11 |
| P4 | BLOCKED | BLOCKED | S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11 |
| P5 | BLOCKED | BLOCKED | S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11 |
| P6 | BLOCKED | BLOCKED | S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11 |

## Stationarity, orbit invariance and selection (kept separate)

| Choice | MICHEL_CRITICAL | ORBIT_INVARIANT | NATIVELY_SELECTED | Author | All extensions |
|---|---|---|---|---|---|
| `SHARED.selection_chain71` | True | True | False | BLOCKED | CONDITIONAL |
| `P7.L2.selector71` | False | True | False | BLOCKED | CONDITIONAL |
| `P8.L2.selector71` | False | False | False | BLOCKED | CONDITIONAL |
| `P9.L2.selector71` | False | True | False | BLOCKED | CONDITIONAL |

## Selection chain E6 → SO(10)×U(1) → U(5) → SM

- g′ = Stab_so(10)(line e1) (25, A4 roots); g″ = Stab_so(10)(vector e1) ∩ Stab_so(10)(line e2) (12, A2+A1), equivalently L2 ∩ so(10) cut by tr(P½(e1)A) = 0.
- Rank-1 Albert orbit (Cayley plane, projective dim 16) and the pure-spinor orbit of e1 (projective dim 10) are Michel-isolated; both tripotent types e1 and e1+f are Michel-critical.
- Orbit type of the second tripotent (colinear → g″, orthogonal → u(4)-type) is not selected by native quartics: NO_GO[UNDERDETERMINED] → X14.
- Higgs: one complex doublet (J0 unique up to phase, X15 NATIVE_RESOLUTION); EWSB orbit unique (stabiliser su(3)+u(1)_em) but vacuum existence OPEN (S9).
- Yukawa: 9 invariants (4 doublet, 5 triplet), B−L conserved; QQT̄ and QLT both allowed → proton protection NO_GO_SCOPED (S11).
- Families: e7/Freudenthal 56 vector-like under e6+C → NO_GO_SCOPED; no route yields three chiral copies (S6 OPEN/NO_GO).
- S10: vertex-built links are flat on P7/P8, the P9 CFS action has only a global symmetry, P1 product fluctuations give no local gauge fields; independent links = X17 (never NATIVE).
