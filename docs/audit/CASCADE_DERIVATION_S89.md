# Cascade derivation (Session 89, T6231–T6270)

Status: **SEQUENTIAL_CASCADE_CONDITIONAL[F_UPDATE,D_FOLD,H_UNIQUE,CLIFFOLD]**. cascade-terminal-89 row 6244 = `1 2 2 3 0 1 1`.

| step | verdict | evidence |
|---|---|---|
| T1 selector | TT_CONDITIONAL[frame] / TT_FRAME_COVARIANT_LINE[S-EIG-1] / TT_DEGENERATE[multiplicity] | SIMP3: 2132 simplices: 2122 simple, 8 multiplicity 2, 2 multiplicity 3; BOX d3 84 = 56+28, d4 210 = 126+84 (generic+degenerate) |
| T2 update | UPDATE_UNDERDETERMINED[update rule] | t2-update-89: candidates differ on 1605/1605 states; next fold differs on 450 |
| T3 re-trigger | RETRIGGER_CONDITIONAL[F_UPDATE, D_FOLD, H_UNIQUE, CLIFFOLD] | criterion 3458/3458; LC-1 vs LC-2 histograms differ (rows 6237); stopping (d3): empty 48, saturation 36, ties 28 |
| T4 history | HISTORY_PATH_DEPENDENT[witness] | t4-history-89 d3: 84 boxes = 35 unique / 21 order-only / 28 different planes; d4: 210 = 70/56/84 |
| T5 D_FOLD | TARGET_SHAPED | d-fold-89: DF-WITT plane depends on the frame; 10 planes, 10 A1; DF-PEIRCE/DF-TRIPOTENT statuses rows 6240 |
| genericity | PROVEN_AND_IMPLEMENTED | genericity: 40/40 generic orthogonal pairs give A1 edges; actual DF-WITT selector avoids the exceptional locus (row 36241 = 1/1); exceptional locus Gr 16, CP^4 8, codim 8; check_independent I5 |
| coherence | CONDITIONAL[H_UNIQUE] | cascade-coherence-89: common plane => common N (NPU/A3); different planes give different N (row 6242 = 2 1 1 0) |

Residual Q* = {F_UPDATE, D_FOLD, H_UNIQUE, CLIFFOLD}.

## Sequential versus simultaneous (T6249–T6251)
Two sequential one-dimensional folds are never read as a simultaneous two-dimensional event. Regression of S85 T5535 (cascade-regress-89 rows 26249):

| d | n | boxes | agree | path-dependent | multiplicity ≥ 2 |
|---|---|---|---|---|---|
| 4 | 2 | 210 | 178 | 6 | 84 |
| 5 | 2 | 462 | 411 | 0 | 210 |
| 5 | 3 | 462 | 289 | 7 | 210 |
| 6 | 2 | 924 | 837 | 0 | 462 |
| 6 | 3 | 924 | 757 | 0 | 462 |
| 6 | 4 | 924 | 378 | 6 | 462 |

Six quantities per reading (no equivalences inferred):

| reading | n_enc | n_geom | n_large | n_retrig | N_events | n_peaks |
|---|---|---|---|---|---|---|
| SEQUENTIAL (S-FRAME, LC-1) | 1 (S85 codim-1 boundary) | 1 per event | EXTERNAL (threshold) | d−1 (criterion 3458/3458) | d−1 | NOT_DEFINED |
| SEQUENTIAL LC-2, d=2 | 1 (S85) | 1 per event | EXTERNAL | histogram 0/28 | <= 1 | NOT_DEFINED |
| SEQUENTIAL LC-2, d=3 | 1 (S85) | 1 per event | EXTERNAL | histogram 36/0/48 | <= 2 | NOT_DEFINED |
| SEQUENTIAL LC-2, d=4 | 1 (S85) | 1 per event | EXTERNAL | histogram 132/10/0/68 | <= 3 | NOT_DEFINED |
| SEQUENTIAL LC-2, d=5 | 1 (S85) | 1 per event | EXTERNAL | histogram 355/31/11/0/65 | <= 4 | NOT_DEFINED |
| MULTI_DIM_EVENT_READING S-BLOCK (rank 2) | 1 | 2 | EXTERNAL | NOT_APPLICABLE | 1 per block | NOT_DEFINED |

## Text-ready statements
1. In S-EIG-1, the selector picks a frame-covariant line (TT_FRAME_COVARIANT_LINE). This gives neither an orientation nor an order.
2. No admissible update is forced: two candidates differ on 1605/1605 transition states.
3. Histories are path dependent: in d = 3, 28 of 84 boxes end at different planes.
4. Two generic orthogonal folds give an A1 edge (40/40). This is genericity, separate from avoidance by an actual selector.
