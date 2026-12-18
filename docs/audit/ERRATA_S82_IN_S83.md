# Errata to Session 82 issued in Session 83

| Id | Old result | New result | Affected |
|---|---|---|---|
| R2 | τ loop holonomy on a line star = −1 | loop transport = cross-ratio of the four labels; −1 is the harmonic case | SHARED.tau_ladder83 (new); S82 node text historical |
| R3 | STRUCT82 table column 'dstrat' showed P7.DSTRAT82 in every row (GATE row 'DERIVED') | v18 matrix: one own-node status per cell; D-STRAT in its own rows | TASK5171_PLUS_STRUCT83_MATRIX.json |
| R4 | G_min census treated NEQ3 and TCOMP as distinct atoms | NEQ3 = TCOMP = (N_e = N_f) on all 1842 pairs; R1 grammar drops them | SHARED.gmin_r1_83 |
| R5 | S82 weaker-selector test | could not succeed by construction (alias); replaced by the R1 forced-class criterion | SHARED.gmin_r1_83 |
| E83-4 | S82: 'TAU_TRANSPORT / CURIE never minimal' | artifact of S8–S11 consuming selection_chain79; with lifted consumers the routes are minimal (60 antichain members) | P7.*_s83 lifts, P7.STRUCT83.* |
| Hygiene | prompt: public .gitignore identical | it differs (duplicate pax line removed) | .gitignore |
