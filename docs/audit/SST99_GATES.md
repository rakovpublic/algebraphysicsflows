# SST-99 gates

Session 99 (T7891-T8060), structural / algebraic only: no physical identification, no adoption (AD-97 NOT YET), STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

STRICT 0/10, SPLIT_ALL 1/10, FIXTURE 0/10; gate true, fixture gate false

| arrow | op | STRICT | SPLIT_ALL | FIXTURE | status (STRICT) |
|---|---|---|---|---|---|
| event (fold-event theorem E1-E6) | fold-event-theorem | False | False | False | CONDITIONAL FOLD_EVENT_THEOREM[E1 SOURCE_CONDITIONAL+FIXTURE (native UNDERDETERMINED); E2 SOURCE_CONDITIONAL+FIXTURE; E3 NOT_DERIVED; E4 q_source = 1 HARD_CORE, |
| mode->fold (native reset map) | fold-reset-map | False | False | False | COMPARATOR_REJECTED_IN_STRICT EXTERNAL_COMPARATOR NATIVE_RESET_ABSENT[q_event^native NOT_COMPUTABLE]; comparators 4 (q_event^cmp = spatial fibre dimension n - r |
| fold->post-fold carrier (KK) | fold-kk-reduce | False | True | False | SOURCE_CONDITIONAL CARRIER_PRESERVED[K_{4,1},SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation]][1 step(s) from K_{5,0}; sum rule and full constraint tra |
| carrier->re-trigger | fold-retrigger | False | False | False | CONDITIONAL RETRIGGER_IMMEDIATE[chi+ = 61/31 >= 1 at x+ = R(x-)] |
| re-trigger->cascade (dynamics) | fold-cascade-dynamics | False | False | False | CONDITIONAL CASCADE_DYNAMICS[D = 5, selection SHORTEST_AT_TRIGGER, timing RETRIGGER_BEFORE_RELAX: N_events = 1, q_eff = 1 <= min(D - 4, j*) = 1; stop ENDPOINT[d |
| fold->Q (global descent) | q-global-descent | False | False | False | NATIVE GLOBAL_Q_DESCENT_OBSTRUCTED[LOCAL_DATA_ABSENT on 15 of 17 components (no unique invariant 2-plane); overlap graph has 16 components (OVERLAP_GRAPH_DISCON |
| Q->A3 (native fold/Q selector) | a3-native-fold-q-selector | False | False | False | NATIVE A3_NOT_SELECTED[native fold direction (E3 DIRECTION_RULE_NOT_DERIVED[source directional saturation data chi_a; omega_a domain and normalisation (Q99-3.7. |
| A3->finite (spectral-triple constructor) | a3-spectral-triple-constructor | False | False | False | NATIVE A3_FINITE_MAP_NOT_DERIVED[missing: selected A3 configuration (A3_NOT_SELECTED); native finite algebra A from the A3 filtration; native Hilbert space H; n |
| finite->SM objects (E8 chain) | e8-sm-chain | False | False | False | NATIVE EMBEDDING_NOT_DERIVED[22/87 carrier classes reach a subalgebra containing A2 + A1 (types from invariants; first [5, 8, 10, 13, 14, 19, 23, 24, 26, 28, 29 |
| index / chirality (native action) | fold-kk-action | False | False | False | NATIVE NATIVE_ACTION_ABSENT[K_{5,0}: the source gives no reset map and no isometry of the removed direction (ABSENT[NATIVE_RESET_ABSENT: the source states that  |

Terminal: `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`. Common origin: `COMMON_ORIGIN_NOT_DERIVED[fold->Q false, Q->A3 false, E8 chain false]`. The gate consumes only same-run typed results (input hash verified); comparators are rejected in
STRICT (`COMPARATOR_REJECTED_IN_STRICT`); fixtures are confined to the FIXTURE record.
