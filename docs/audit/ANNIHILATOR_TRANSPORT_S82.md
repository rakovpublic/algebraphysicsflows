# τ edge pairing, transport and holonomy (Session 82, T5041–T5060)

Native maps `CCDRFinitePath.tau-pairing-82`, `tau-transport-82`. A pairing is not a connection (AD-35): τ identifies L_x/N with the dual of L_y/N, and the edge stabiliser admits no nonzero equivariant map L_x/N → L_y/N.

## Status ladder

| level | status | evidence |
|---|---|---|
| edge pairing τ: L_x/N × L_y/N → C | PROVEN_AND_IMPLEMENTED (adoption NOT_YET, AD-35) | 15/15 A1 edges: radicals = N, rank 2, reverse = transpose, Hom_h(L_x/N, (L_y/N)*) = 1 |
| path transport τ_wv⁻¹ τ_uv | CONDITIONAL [X.A3] on the common-N stratum; NO_GO_SCOPED off it | defined iff N_uv = N_vw; Hom_h3 = 0 otherwise |
| connection (cocycle on stars) | CONDITIONAL [X.A3] | cocycle 24/24 at a fixed centre (LINE4) |
| holonomy | PROVEN_COMPUTER_ASSISTED on the stratum (value -1, non-flat); undefined off it | 15055 loop on LINE4; independent Fock-model value −1 (C5) |

## Models on U82_star

| model | pairs | transport defined | equivariant map | defined ⇔ N equal | A3 |
|---|---|---|---|---|---|
| LINE4 | 12 | 12 | 12 | 1 | 1 |
| LINE2 | 2 | 2 | 2 | 1 | 1 |
| EDGE1 | 0 | 0 | 0 | 1 | 1 |
| PLANE4 | 12 | 0 | 0 | 1 | 0 |
| TWOLINE_B0 | 12 | 4 | 4 | 1 | 0 |
| TWOLINE_BNZ | 12 | 4 | 4 | 1 | 0 |
| GENERIC3 | 6 | 0 | 0 | 1 | 0 |

Terminal (T5060): CONDITIONAL on X.A3 (= X.TAU_TRANSPORT, TARGET_SHAPED by R1). Session 81 blocked rows stay blocked.
