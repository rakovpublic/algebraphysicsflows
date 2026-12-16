# Session 73 structural Standard-Model report (T3471–T3640)

Input `c563872f` (Session 72). Gate definition unchanged (S1–S11); statuses from `CCDRFinitePath.struct-gate-73`; comparator read only inside `Session71StructGate.comparator()`.

**Result: no path reaches STRUCTURAL_SM_DERIVED or STRUCTURAL_SM_CONDITIONAL. All nine paths are BLOCKED in the author state and in the all-extensions counterfactual.** N-gates unchanged: author 0/0/54, all extensions 0/18/36.

**Falsification watch.** PR-MIN, PR-SH-1, PR-P8-3 (sigma8 = +1) and PR-P9-3 each select the ORTHOGONAL selector relation (u(4)); only PR-SEQ selects the colinear relation that gives su(3)+su(2)+u(1). The induced single-field sign selects the rank-2 orbit, and the doublet vs colour-breaking real-triplet orientation is a tie at fourth order.

**Path differentiation.** P7 S1/S2 are blocked by an UNDERDETERMINED relation, P8 and P9 by FALSIFIED relations; the other components are path-independent (SHARED via MAP).

## P1

| Comp | Author | All extensions | Native witness (comparator) | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L3.hypercharge_ray_native` |
| S2 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L3.hypercharge_ray_native` |
| S3 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X5:SCENARIO, X6:SCENARIO, X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L1.taste_reduction_native`, `P1.L2.kd_real_structure`, `P1.L3.hypercharge_ray_native` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L3.hypercharge_ray_native` |
| S5 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X5:SCENARIO, X6:SCENARIO, X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L1.taste_reduction_native`, `P1.L2.kd_real_structure`, `P1.L3.hypercharge_ray_native` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X16.P1:SCENARIO, X5:SCENARIO, X6:SCENARIO, X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L1.taste_reduction_native`, `P1.L2.kd_real_structure`, `P1.L3.hypercharge_ray_native`, `P1.L5.family_index_native` |
| S7 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[H1:SCENARIO] | - | `P1.L4.one_higgs_doublet` |
| S8 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[H1:SCENARIO, X6:SCENARIO, Y1:SCENARIO] | - | `P1.L2.kd_real_structure`, `P1.L4.one_higgs_doublet`, `P1.L6.yukawa_nonuniversal` |
| S9 | OPEN | OPEN | - | `P1.L4.ewsb` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P1.L3.local_gauge_fields` |
| S11 | OPEN | OPEN | - | `P1.L4.exotics71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

Minimum repair set (all-extensions state): extensions H1, X16.P1, X17, X5, X6, X7a, X7b, Y1; still-blocking nodes `P1.L4.ewsb`, `P1.L4.exotics71`.

## P7

| Comp | Author | All extensions | Native witness (comparator) | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X20.P7:SCENARIO, X21.P7:SCENARIO] | su3:8,su2:3,u1:1 (match) | `P7.L1.bosonic_carrier73`, `P7.L2.tripotent_native71`, `P7.L4.relation73`, `SHARED.selection_types71` |
| S2 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X21.P7:SCENARIO] | Z6 (match) | `P7.L2.tripotent_native71`, `P7.L4.relation73`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 (match) | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | 6Y:primitive (match) | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even (match) | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X16.P7:SCENARIO] | - | `P7.L2.tripotent_native71`, `SHARED.e8_families73` |
| S7 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X20.P7:SCENARIO] | (1,2)_1/2:1 (match) | `P7.L1.bosonic_carrier73`, `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | - | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X18.P7:SCENARIO] | su3+u1em:9 (match) | `P7.L2.tripotent_native71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71`, `SHARED.sh_orientation73` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P7.L1.vertex_connection71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P7.L2.tripotent_native71`, `SHARED.dt_moment73`, `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

Minimum repair set (all-extensions state): extensions X10.P7, X14, X16.P7, X17, X18.P7, X20.P7, X21.P7; still-blocking nodes `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71`.

## P8

| Comp | Author | All extensions | Native witness (comparator) | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[FALSIFIED|NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO, X20.P8:SCENARIO, X21.P8:SCENARIO] | su3:8,su2:3,u1:1 (match) | `P8.L1.bosonic_carrier73`, `P8.L2.bd_orbits71`, `P8.L4.relation73`, `SHARED.selection_types71` |
| S2 | NO_GO[FALSIFIED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO, X21.P8:SCENARIO] | Z6 (match) | `P8.L2.bd_orbits71`, `P8.L4.relation73`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 (match) | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | 6Y:primitive (match) | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even (match) | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X16.P8:SCENARIO] | - | `P8.L2.bd_orbits71`, `SHARED.e8_families73` |
| S7 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO, X20.P8:SCENARIO] | (1,2)_1/2:1 (match) | `P8.L1.bosonic_carrier73`, `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | - | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO, X18.P8:SCENARIO] | su3+u1em:9 (match) | `P8.L2.bd_orbits71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71`, `SHARED.sh_orientation73` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P8.L1.vertex_connection71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P8.L2.bd_orbits71`, `SHARED.dt_moment73`, `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

Minimum repair set (all-extensions state): extensions X10.P8, X14, X16.P8, X17, X18.P8, X20.P8, X21.P8; still-blocking nodes `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71`.

## P9

| Comp | Author | All extensions | Native witness (comparator) | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[FALSIFIED|NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO, X20.P9:SCENARIO, X21.P9:SCENARIO] | su3:8,su2:3,u1:1 (match) | `P9.L1.bosonic_carrier73`, `P9.L2.tripotent_native71`, `P9.L4.relation73`, `SHARED.selection_types71` |
| S2 | NO_GO[FALSIFIED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO, X21.P9:SCENARIO] | Z6 (match) | `P9.L2.tripotent_native71`, `P9.L4.relation73`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 (match) | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | 6Y:primitive (match) | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even (match) | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X16.P9:SCENARIO] | - | `P9.L2.tripotent_native71`, `SHARED.e8_families73` |
| S7 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO, X20.P9:SCENARIO] | (1,2)_1/2:1 (match) | `P9.L1.bosonic_carrier73`, `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | - | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO, X18.P9:SCENARIO] | su3+u1em:9 (match) | `P9.L2.tripotent_native71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71`, `SHARED.sh_orientation73` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P9.L1.local_covariance71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P9.L2.tripotent_native71`, `SHARED.dt_moment73`, `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

Minimum repair set (all-extensions state): extensions X10.P9, X14, X16.P9, X17, X18.P9, X20.P9, X21.P9; still-blocking nodes `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71`.

## Frozen paths P2–P6

| Path | Author | All extensions |
|---|---|---|
| P2 | BLOCKED | BLOCKED |
| P3 | BLOCKED | BLOCKED |
| P4 | BLOCKED | BLOCKED |
| P5 | BLOCKED | BLOCKED |
| P6 | BLOCKED | BLOCKED |
