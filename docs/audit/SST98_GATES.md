# SST98_GATES — STRICT / SPLIT_ALL / FIXTURE (T7871–T7879)

Inputs: `SST98Inputs`, assembled by `Session98Pipeline.bind` from same-run typed op results (op id, input hash, result hash, upstream). Rejections tested: manually assembled inputs, stale run ids, hash mismatch, FIXTURE in STRICT, numeric ν.

Gate (`sst98-gate`, unary on SST98Result): **True**

## STRICT

`SST98_STRICT[0/9 arrows closed; terminal SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]; COMMON_ORIGIN_NOT_DERIVED[fold->Q false, Q->A3 false, E8 chain false]; AD-97 NOT YET; AD-85 pending]`

| arrow | op | closed | fixture input | status |
|---|---|---|---|---|
| mode->fold (rank R1-R5, identification) | `fold-rank-theorem` | False | False | DERIVED RANK_THEOREM_R1_R4[n = 3: R1 PROVEN (2 <= q_shrink_fwd <= n-1, 1 <= q_shrink_bwd <= n-2; exhaustive rational box 5 points, bounds true); R2 ADM operator |
| fold->post-fold carrier (KK) | `fold-kk-reduce` | False | False | SOURCE_CONDITIONAL CARRIER_PRESERVED[K_{4,1},SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation]][1 step(s) from K_{5,0}; sum rule and full constraint tra |
| carrier->re-trigger (nu bridge) | `fold-nu-bridge` | False | False | SOURCE_CONDITIONAL NU_TRIGGER_CONDITIONAL[RVM,k=4->3,local collapse law absent][exchange identity true, Raychaudhuri identity true; source relation omits 3 H rh |
| re-trigger->cascade (q_eff) | `fold-cascade-recurrence` | False | False | DERIVED CASCADE_RECURRENCE_PROVED[conditional: content-preserving quotient, r_i = A_pre/A_post, stage-indexed gamma_(k_i,1)]; Q_EFF_BOUND[min(D-4, j*) = 3 (no u |
| fold->Q (shared-vertex gluing) | `q-shared-vertex-morphism` | False | False | NATIVE GLUING_ABSENT[intertwining fails on 0 pair(s), 276 undecided][16 complexes, 17 Q components (2 with a unique local Q plane); shared fibres 13, candidate  |
| Q->A3 (native selector) | `a3-native-selector` | False | False | NATIVE A3_NOT_SELECTED[missing selector: no native map fold/Q history -> star configuration; invariants distinguish star 71: true (an invariant is not a selecto |
| A3->finite spectral data | `a3-finite-map` | False | False | NATIVE A3_FINITE_MAP_NOT_DERIVED[no native map from the A3 filtration / star configuration to finite spectral data (A, H, D, J, Gamma); deformation rigidity of  |
| finite->SM objects (E8 chain) | `e8-sm-chain` | False | False | NATIVE EMBEDDING_NOT_DERIVED[22/87 carrier classes reach a subalgebra containing A2 + A1 (types from invariants; first [5, 8, 10, 13, 14, 19, 23, 24, 26, 28, 29 |
| index / chirality | `fold-index-free-quotient` | False | False | NATIVE INDEX_ACTION_NOT_DEFINED[fold: S96/S97 supply a fixed-point-free fold description and a Z2 orientation datum, but no finite group action on the fold geom |

## SPLIT_ALL

`SST98_SPLIT_ALL[1/9 arrows closed; terminal SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]; COMMON_ORIGIN_NOT_DERIVED[fold->Q false, Q->A3 false, E8 chain false]; AD-97 NOT YET; AD-85 pending]`

| arrow | op | closed | fixture input | status |
|---|---|---|---|---|
| mode->fold (rank R1-R5, identification) | `fold-rank-theorem` | False | False | DERIVED RANK_THEOREM_R1_R4[n = 3: R1 PROVEN (2 <= q_shrink_fwd <= n-1, 1 <= q_shrink_bwd <= n-2; exhaustive rational box 5 points, bounds true); R2 ADM operator |
| fold->post-fold carrier (KK) | `fold-kk-reduce` | True | False | SOURCE_CONDITIONAL CARRIER_PRESERVED[K_{4,1},SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation]][1 step(s) from K_{5,0}; sum rule and full constraint tra |
| carrier->re-trigger (nu bridge) | `fold-nu-bridge` | False | False | SOURCE_CONDITIONAL NU_TRIGGER_CONDITIONAL[RVM,k=4->3,local collapse law absent][exchange identity true, Raychaudhuri identity true; source relation omits 3 H rh |
| re-trigger->cascade (q_eff) | `fold-cascade-recurrence` | False | False | DERIVED CASCADE_RECURRENCE_PROVED[conditional: content-preserving quotient, r_i = A_pre/A_post, stage-indexed gamma_(k_i,1)]; Q_EFF_BOUND[min(D-4, j*) = 3 (no u |
| fold->Q (shared-vertex gluing) | `q-shared-vertex-morphism` | False | False | NATIVE GLUING_ABSENT[intertwining fails on 0 pair(s), 276 undecided][16 complexes, 17 Q components (2 with a unique local Q plane); shared fibres 13, candidate  |
| Q->A3 (native selector) | `a3-native-selector` | False | False | NATIVE A3_NOT_SELECTED[missing selector: no native map fold/Q history -> star configuration; invariants distinguish star 71: true (an invariant is not a selecto |
| A3->finite spectral data | `a3-finite-map` | False | False | NATIVE A3_FINITE_MAP_NOT_DERIVED[no native map from the A3 filtration / star configuration to finite spectral data (A, H, D, J, Gamma); deformation rigidity of  |
| finite->SM objects (E8 chain) | `e8-sm-chain` | False | False | NATIVE EMBEDDING_NOT_DERIVED[22/87 carrier classes reach a subalgebra containing A2 + A1 (types from invariants; first [5, 8, 10, 13, 14, 19, 23, 24, 26, 28, 29 |
| index / chirality | `fold-index-free-quotient` | False | False | NATIVE INDEX_ACTION_NOT_DEFINED[fold: S96/S97 supply a fixed-point-free fold description and a Z2 orientation datum, but no finite group action on the fold geom |

## FIXTURE

`SST98_FIXTURE[0/9 arrows closed; terminal FIXTURE_ONLY[no verdict]; COMMON_ORIGIN_NOT_DERIVED[fold->Q false, Q->A3 false, E8 chain false]; AD-97 NOT YET; AD-85 pending]`

| arrow | op | closed | fixture input | status |
|---|---|---|---|---|
| mode->fold (rank R1-R5, identification) | `fold-rank-theorem` | False | False | DERIVED RANK_THEOREM_R1_R4[n = 3: R1 PROVEN (2 <= q_shrink_fwd <= n-1, 1 <= q_shrink_bwd <= n-2; exhaustive rational box 5 points, bounds true); R2 ADM operator |
| fold->post-fold carrier (KK) | `fold-kk-reduce` | False | False | SOURCE_CONDITIONAL CARRIER_PRESERVED[K_{4,1},SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation]][1 step(s) from K_{5,0}; sum rule and full constraint tra |
| carrier->re-trigger (nu bridge) | `fold-nu-bridge` | False | False | SOURCE_CONDITIONAL NU_TRIGGER_CONDITIONAL[RVM,k=4->3,local collapse law absent][exchange identity true, Raychaudhuri identity true; source relation omits 3 H rh |
| re-trigger->cascade (q_eff) | `fold-cascade-recurrence` | False | True | FIXTURE CASCADE_RECURRENCE_PROVED[conditional: content-preserving quotient, r_i = A_pre/A_post, stage-indexed gamma_(k_i,1)]; Q_EFF_BOUND[min(D-4, j*) = 3 (no u |
| fold->Q (shared-vertex gluing) | `q-shared-vertex-morphism` | False | False | NATIVE GLUING_ABSENT[intertwining fails on 0 pair(s), 276 undecided][16 complexes, 17 Q components (2 with a unique local Q plane); shared fibres 13, candidate  |
| Q->A3 (native selector) | `a3-native-selector` | False | False | NATIVE A3_NOT_SELECTED[missing selector: no native map fold/Q history -> star configuration; invariants distinguish star 71: true (an invariant is not a selecto |
| A3->finite spectral data | `a3-finite-map` | False | False | NATIVE A3_FINITE_MAP_NOT_DERIVED[no native map from the A3 filtration / star configuration to finite spectral data (A, H, D, J, Gamma); deformation rigidity of  |
| finite->SM objects (E8 chain) | `e8-sm-chain` | False | False | NATIVE EMBEDDING_NOT_DERIVED[22/87 carrier classes reach a subalgebra containing A2 + A1 (types from invariants; first [5, 8, 10, 13, 14, 19, 23, 24, 26, 28, 29 |
| index / chirality | `fold-index-free-quotient` | False | False | NATIVE INDEX_ACTION_NOT_DEFINED[fold: S96/S97 supply a fixed-point-free fold description and a Z2 orientation datum, but no finite group action on the fold geom |

STRICT governs (accepts NATIVE/DERIVED with the closing prefix). SPLIT_ALL is a separate record (AD-85 pending) that also accepts SOURCE_CONDITIONAL. FIXTURE never closes an arrow. AD-97 NOT YET; no adoption.
