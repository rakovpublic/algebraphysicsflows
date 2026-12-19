# Selection and coherence (Session 89, T6271–T6290)

Status: **SELECTION: STRICT GRAPH_ONLY; SPLIT_ALL CONDITIONAL (provisional, AD-85 pending)**.

## L2 (Horn kernel over U_PM89)
| variant | subsets | entailing | minimal | min card |
|---|---|---|---|---|
| A (X23a base) | 2097152 | 135680 | 6 | 5 |
| B (X23a atom) | 4194304 | 135680 | 6 | 6 |
| S88 pool compat | 524288 | 30720 | 4 | 5 |

Minimal sets, Variant A: EXT_SEDS3,SEL_B,X_GAUGE,MAX_INSTABILITY,ORIENT; EXT_SEDS3,SEL_B,X_GAUGE,NPU,ORIENT; SEL_B,X_GAUGE,X_TENSOR_SECT,MULT_F_3,MAX_INSTABILITY,ORIENT; SEL_B,X_GAUGE,X_TENSOR_SECT,NPU,MULT_F_3,ORIENT; CLIFFOLD,D_FOLD,EXT_SEDS3,H_UNIQUE,SEL_B,X_GAUGE,F_UPDATE; CLIFFOLD,D_FOLD,H_UNIQUE,SEL_B,X_GAUGE,X_TENSOR_SECT,MULT_F_3,F_UPDATE.

## L3
STRICT: every P* is GRAPH_ONLY, because Lorentz / field-content clauses have no M89 interpretation. SPLIT_ALL: every P* is CONDITIONAL. SPLIT_ALL is provisional while AD-85 is pending.

## Flow runs and ablation
There are 12 P*-driven role-object runs: selector route 64 edges, cascade route 81 labels, with all per-output digests equal. Output classes are computed by edge reversal:

| output | class |
|---|---|
| gauge_algebra | ORIENTATION-SENSITIVE |
| hypercharge_on_oriented_edge | ORIENTATION-FREE |
| chirality_assignment | ORIENTATION-SENSITIVE |
| sector_content | ORIENTATION-SENSITIVE |
| family_structure | SELECTION-ROLE (excluded) |
| w_internal_trilinears | ORIENTATION-FREE |
| doublet_triplet_sector | SELECTION-ROLE (excluded) |
| anomaly_sums | ORIENTATION-SENSITIVE |
| s11_graded_doublet_triplet | SELECTION-ROLE (excluded) |
| gauge_link | SELECTION-ROLE (excluded) |
| orientation_datum | ORIENTATION-FREE |
| ideal_root_data | ORIENTATION-SENSITIVE |

Ablation: 960 cells = UNCHANGED 522, CHANGED 18, UNDEFINED 396, STATUS 24. S88 had 576 cells and 0 CHANGED, because its ablation was name-keyed (F1).
