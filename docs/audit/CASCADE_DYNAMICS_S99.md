# Cascade dynamics S99

Session 99 (T7891-T8060), structural / algebraic only: no physical identification, no adoption (AD-97 NOT YET), STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

Pipeline (I1, D = 5): `CASCADE_DYNAMICS[D = 5, selection SHORTEST_AT_TRIGGER, timing RETRIGGER_BEFORE_RELAX: N_events = 1, q_eff = 1 <= min(D - 4, j*) = 1; stop ENDPOINT[d = 4]; CONDITIONAL (FIXTURE content, KK comparator resets, declared selection and timing), never a prediction]`

Retrigger on the post-fold carrier: `RETRIGGER_IMMEDIATE[chi+ = 61/31 >= 1 at x+ = R(x-)]` (chi+ = 122 / A(2,3,5) = 61/31, recomputed by checker R2).

| D | N_events | q_eff | stop | chi sequence (first 4) | selection | timing |
|---|---|---|---|---|---|---|
| 5 | 1 | 1 | ENDPOINT[d = 4] | 1, 154/47 | SHORTEST_AT_TRIGGER | RETRIGGER_BEFORE_RELAX |
| 6 | 2 | 2 | ENDPOINT[d = 4] | 1, 58/19, 522/37 | SHORTEST_AT_TRIGGER | RETRIGGER_BEFORE_RELAX |
| 7 | 3 | 3 | ENDPOINT[d = 4] | 1, 446/153, 4014/319, 8028/107 | SHORTEST_AT_TRIGGER | RETRIGGER_BEFORE_RELAX |
| 8 | 4 | 4 | ENDPOINT[d = 4] | 1, 962/341, 8658/743, 2664/41 | SHORTEST_AT_TRIGGER | RETRIGGER_BEFORE_RELAX |
| 9 | 5 | 5 | ENDPOINT[d = 4] | 1, 9218/3349, 27654/2509, 110616/1879 | SHORTEST_AT_TRIGGER | RETRIGGER_BEFORE_RELAX |
| 10 | 6 | 6 | ENDPOINT[d = 4] | 1, 9722/3601, 29166/2761, 116664/2131 | SHORTEST_AT_TRIGGER | RETRIGGER_BEFORE_RELAX |
| 11 | 7 | 7 | ENDPOINT[d = 4] | 1, 111982/42131, 335946/32891, 103368/1997 | SHORTEST_AT_TRIGGER | RETRIGGER_BEFORE_RELAX |

- relaxation: `RELAXATION_LAW_ABSENT`; timing branches collapsed: False
- direct vs sequential (full field content): {"d": 5, "q": 1, "sequential_p": ["1/3", "1/3", "1/3"], "direct_p": ["1/3", "1/3", "1/3"], "exponents_equal": true, "sequential_radion_metric": [["3"]], "direct_radion_metric": [["3"]], "field_redefinition": [["1"]], "metrics_equal_after_redefinition": true, "vectors": 1, "axions_sequential": 0, "offdiagonal_moduli_direct": 0, "truncation": "diagonal truncation (vectors and off-diagonal moduli zero) consistent: fixed set of the Z2^q reflections x_a -> -x_a", "sequential_carrier_valid": true}
- AD-205: `fold-avalanche` reroutes through `CCDRFinitePath.fold-cascade-recurrence` (MathTool); S97 hash `b9518643686e3e941bca2d0ccce87d59f87ef455b278a0d54983ae42f9aa652d` preserved; six acceptance tests `ad205*`.
