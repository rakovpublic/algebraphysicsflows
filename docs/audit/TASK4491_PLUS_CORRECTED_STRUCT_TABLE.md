# T4502 corrected STRUCT table (Session 78 evidence, gate v14 rewiring, no Session 79 mathematics)

Method: the Java typed graph v14 with every Session 79 mathematical node set OPEN and only the Session 78 extensions enabled, re-propagated by `tools/session79/write_session79.py` (graph71.Ev + antichain closure).

## P1

| Comp | Author | All extensions | NTS | NTS + A3 | Antichain members (TS premises) |
|---|---|---|---|---|---|
| S1 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X7a) |
| S2 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X7a) |
| S3 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X5, X7a) |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X7a) |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X5, X7a) |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 2 (X16.P1, X5, X7a, X8) |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (H1) |
| S8 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (H1, Y1) |
| S9 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (H1) |
| S10 | BLOCKED | CONDITIONAL | CONDITIONAL | CONDITIONAL | 1 (-) |
| S11 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (H1) |
| GATE | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 2 (H1, X16.P1, X5, X7a, X8, Y1) |

## P7

| Comp | Author | All extensions | NTS | NTS + A3 | Antichain members (TS premises) |
|---|---|---|---|---|---|
| S1 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 3 (A3.P7, X14) |
| S2 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 3 (A3.P7, X14) |
| S3 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 3 (A3.P7, X14) |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 3 (A3.P7, X14) |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X16.P7) |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 3 (A3.P7, X14) |
| S8 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S9 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S10 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S11 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| GATE | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |

## P8

| Comp | Author | All extensions | NTS | NTS + A3 | Antichain members (TS premises) |
|---|---|---|---|---|---|
| S1 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S2 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S3 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X16.P8) |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S8 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S9 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14, X18.P8) |
| S10 | BLOCKED | CONDITIONAL | CONDITIONAL | CONDITIONAL | 1 (-) |
| S11 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| GATE | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |

## P9

| Comp | Author | All extensions | NTS | NTS + A3 | Antichain members (TS premises) |
|---|---|---|---|---|---|
| S1 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S2 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S3 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X16.P9) |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S8 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S9 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14, X18.P9) |
| S10 | BLOCKED | CONDITIONAL | CONDITIONAL | CONDITIONAL | 1 (-) |
| S11 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| GATE | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |

## Differences from STRUCT78 (all-extensions column)

| Path | Comp | STRUCT78 | Corrected | Classification |
|---|---|---|---|---|
| P1 | S9 | OPEN | CONDITIONAL | ARTEFACT_REPAIR (rewiring removes a non-structural dependency) |
| P1 | S11 | OPEN | CONDITIONAL | ARTEFACT_REPAIR (rewiring removes a non-structural dependency) |
| P7 | S3 | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | BLOCKED | GATE_V14_CLAUSE (the v14 component requires a clause whose proof is Session 79 mathematics: P7.L4.s3_real79, P7.L4.selection_chain79) |
| P7 | S8 | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | BLOCKED | GATE_V14_CLAUSE (the v14 component requires a clause whose proof is Session 79 mathematics: P7.L4.selection_chain79, P7.L6.yukawa79) |
| P7 | S9 | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X18.P7:SCENARIO] | BLOCKED | GATE_V14_CLAUSE (the v14 component requires a clause whose proof is Session 79 mathematics: P7.L4.s9_alg79, P7.L4.selection_chain79) |
| P7 | S10 | CONDITIONAL_ON[X17:SCENARIO] | BLOCKED | GATE_V14_CLAUSE (the v14 component requires a clause whose proof is Session 79 mathematics: P7.L1.s10_alg79) |

Reading: `ARTEFACT_REPAIR` = a component that the v14 rewiring frees from a non-structural dependency (M2 selection antichains instead of the single X14 branch; M3 S11 free of exotics71 / proton_protection71 / families_e7_72; M4 S7 normal78 route; M5 S9 / S10 without the frozen X18 signs / composite connection). `GATE_V14_CLAUSE` = the v14 component adds a structural clause (S3-REAL, S8 Yukawa, S9-ALG, S10-ALG, S11-ALG) that Session 78 evidence alone does not discharge; this is a stricter gate, not a mathematical status change of any Session 78 node (no Session 78 node changes status: regression [0, 0, 0, 0, 0, 0]).
