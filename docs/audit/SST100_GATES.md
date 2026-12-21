# SST-100 gates

Session 100 (T8061-T8230), structural / algebraic only: no physical identification, no premise adoption (AD-97 NOT YET, AD-85 pending), q_source = 1 HARD_CORE, STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

STRICT 0/10, SPLIT_ALL 1/10, FIXTURE 0/10; gate true, fixture gate false

| arrow | op | STRICT | SPLIT_ALL | FIXTURE | status (STRICT) |
|---|---|---|---|---|---|
| event (first hit of the trigger surface on I3) | fold-trigger-reached | False | False | False | CONDITIONAL VECTOR_FIELD_ABSENT[ABSENT[SOURCE_INPUT_MISSING: nonlinear local update law for V_k between events] (AD-212)] |
| selection (E_min native) | fold-selection-subspace | False | False | False | CONDITIONAL E_MIN[q_sel = 1, lambda_min = 10/13, U# = g^-1 U; LEAST_OCCUPANCY_READING] |
| mode->fold (native reset) | fold-metric-reset | False | False | False | SOURCE_CONDITIONAL SOURCE_QUOTED_PARTIAL[metric component only: h = g - ...; q_metric = 1; full reset NOT_COMPUTABLE (AD-214)] |
| fold->capacity drop (CD1) | cascade-capacity-ratio | False | True | False | SOURCE_CONDITIONAL CAPACITY_RATIO[C_post / C_pre = 1 - phi = 31/61; chi+ = (1 - f) * 61/31] |
| capacity->cascade (burst) | cascade-burst | False | False | False | CONDITIONAL BURST_NOT_ESTABLISHED[event-queue semantics absent; conditional word of 4 rank-one events] |
| fold->Q (P7 descent) | p7-descent | False | False | False | NATIVE Q_DESCENT_OBSTRUCTED[glued atlas of 16 complexes: component through 26 fibres has empty Inv_2 ((1,1)(4,1))] |
| Q->A3 (selector theorem) | a3-selector-theorem | False | False | False | NATIVE A3_NOT_SELECTED[5 candidate selectors, each A3_TARGET_SHAPED with its failing condition; constructor: A3_FINITE_MAP_NOT_DERIVED] |
| A3->finite (fermionic realisation) | p7-fermionic-realization | False | False | False | CONDITIONAL FERMIONIC_REALIZATION_NOT_DERIVED[gauge rep CONDITIONAL; carrier BOSONIC_DIMENSION_MATCH_ONLY; Lorentz BLOCKED (product lemma exact, conditional); c |
| finite->SM objects (E8 Kac, native-induced) | e8-kac-scan | False | False | False | CONDITIONAL KAC_SCAN_COMPLETE[orders 2..16: 3285 Kac coordinates, 3080 primitive classes analysed; 56 g0 types; 163 with g1 = 0; among nonempty g1: 561 self-con |
| index / chirality (KK action criterion) | fold-kk-action-criterion | False | False | False | SOURCE_CONDITIONAL CRITERION_PARTIAL[2 of 6 criteria source-quoted; Killing field, action and truncation ABSENT; adoption NOT YET] |

Terminal: `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`. Common origin: `COMMON_ORIGIN_NOT_DERIVED[fold->Q false, Q->A3 false, E8 native-induced false]`. The gate consumes only same-run typed results (input hashes verified:
STRICT True, SPLIT_ALL True, FIXTURE True); SOURCE_CONDITIONAL and comparator results cannot close a STRICT arrow; fixtures are confined to the FIXTURE record.
