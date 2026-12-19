# FAMILY CARRIER — Session 90 (T6476–T6495)

**[FAM]: `UNDERDETERMINED[family multiplicity]; diagnostic INDEX_ONLY`.** Carrier: `CARRIER_FRAME_FREE[conditional quotient stack]`.

## Action groupoids (T6476–T6480)
| d | k | ordered | #objects | #orbits | |Aut| | cardinality |
|---|---|---|---|---|---|---|
| 3 | 1 | 1 | 3 | 1 | 2 | 1/2 |
| 3 | 1 | 0 | 3 | 1 | 2 | 1/2 |
| 3 | 2 | 1 | 6 | 1 | 1 | 1 |
| 3 | 2 | 0 | 3 | 1 | 2 | 1/2 |
| 4 | 1 | 1 | 4 | 1 | 6 | 1/6 |
| 4 | 1 | 0 | 4 | 1 | 6 | 1/6 |
| 4 | 2 | 1 | 12 | 1 | 2 | 1/2 |
| 4 | 2 | 0 | 6 | 1 | 4 | 1/4 |
| 4 | 3 | 1 | 24 | 1 | 1 | 1 |
| 4 | 3 | 0 | 4 | 1 | 6 | 1/6 |
| 5 | 1 | 1 | 5 | 1 | 24 | 1/24 |
| 5 | 1 | 0 | 5 | 1 | 24 | 1/24 |
| 5 | 2 | 1 | 20 | 1 | 6 | 1/6 |
| 5 | 2 | 0 | 10 | 1 | 12 | 1/12 |
| 5 | 3 | 1 | 60 | 1 | 2 | 1/2 |
| 5 | 3 | 0 | 10 | 1 | 12 | 1/12 |
| 6 | 1 | 1 | 6 | 1 | 120 | 1/120 |
| 6 | 1 | 0 | 6 | 1 | 120 | 1/120 |
| 6 | 2 | 1 | 30 | 1 | 24 | 1/24 |
| 6 | 2 | 0 | 15 | 1 | 48 | 1/48 |
| 6 | 3 | 1 | 120 | 1 | 6 | 1/6 |
| 6 | 3 | 0 | 20 | 1 | 36 | 1/36 |

| task | ★ | title | status | result | evidence | limitation |
|---|---|---|---|---|---|---|
| T6476 | ★ | History category | PROVEN_AND_IMPLEMENTED | history category = action groupoid of S_d on k-histories: one orbit for every d = 3..6, k = 1..3; S89 re-run 20 histories, 10 targets, 2 per target | family-carrier-90 #6480/#6476 |  |
| T6477 | ★ | Auxiliary-frame group | PROVEN_AND_IMPLEMENTED | auxiliary-frame group = S_d permuting box axes (frame relabelling), separated from the physical Spin(10) | family-carrier-90 #6480 |  |
| T6478 | ★ | Order retention | PROVEN_AND_IMPLEMENTED | order retained: ordered vs unordered 2-histories in 5 axes give \|Aut\| 6 vs 12 (cardinality 1/6 vs 1/12) | family-carrier-90 #6480 |  |
| T6479 | ★ | Quotient construction | PROVEN_AND_IMPLEMENTED | quotient = quotient stack [histories / S_d], well defined (groupoid); a single point with automorphism group | family-carrier-90 #6480 |  |
| T6480 | ★ | Frame invariance | PROVEN_AND_IMPLEMENTED | frame invariance holds by construction of the quotient; S89 twisted frame 10 targets, 4 shared — explained by the stabiliser, not a frame defect | family-carrier-90 #6476 |  |
| T6481 | ★ | CARRIER terminal | CARRIER_FRAME_FREE[conditional quotient stack] | carrier code 1 | family-carrier-90 #6494 | conditional on the cascade premises |
| T6482 | ★ | Associated module | PROVEN_AND_IMPLEMENTED | associated module = representation of the stabiliser S_3 on the N block: trivial 1, sign 0, standard 1 | family-carrier-90 #6479 |  |
| T6483 | ★ | Gauge-algebra action | CONDITIONAL | gauge-algebra action on the module through the edge Levi; well defined only edge by edge (no section, T6464) | edge-intertwiner-90 |  |
| T6484 |  | Ext¹ reconciliation | PROVEN_AND_IMPLEMENTED | Ext¹_h(Q, N) = 1 (non-split 0); Ext¹_lc = 0 (split 1) | family-carrier-90 #6484 |  |
| T6485 |  | C_label | UNDERDETERMINED[C_label] | C_label re-scoped: labels of the quotient are orbits (one per (d, k)), not families | family-carrier-90 #6480 |  |
| T6486 | ★ | Equivariant index (gated, AD-96) | BLOCKED_WITH_EXACT_REASON | no Fredholm family is constructed (0); only a finite-dimensional index (1 = INDEX_ONLY) | family-carrier-90 #6489 |  |
| T6487 | ★ | Multiplicity theorem | NO_GO_SCOPED[multiplicity theorem] | frame-invariant integers available: #orbits 1, \|Aut\| 6; forced multiplicity 0; three forced 0; dim N = 3 is colour, not family (1) | family-carrier-90 #6491 |  |
| T6488 | ★ | Index label | INDEX_ONLY | INDEX_ONLY (never a family result, rule 54) | family-carrier-90 #6489 |  |
| T6489 |  | Common F | BLOCKED_WITH_EXACT_REASON | common F across edges needs a torsor section (T6464) |  |  |
| T6490 |  | No-count scan | PROVEN_AND_IMPLEMENTED | no-count scan: no integer family count emitted by any S90 operation | verify_session90 no-count check |  |
| T6491 |  | BWB | CARRIED | BWB MODULO (AD-83) | S89 |  |
| T6492 |  | Filtration and Betti | PROVEN_AND_IMPLEMENTED | Betti [1, 1, 1, 2, 2, 2, 2, 2, 1, 1, 1] sum 16, palindromic 1 — used only as a check | topology-90 #6504/#16504 |  |
| T6493 |  | Kostant H¹ | CARRIED | Kostant H¹ status carried from S89 | S89 |  |
| T6494 | ★ | [FAM] terminal | UNDERDETERMINED[family multiplicity] | [FAM] code 2; no family number appears | family-carrier-90 #6494 |  |
| T6495 |  | Document | RECORDED | FAMILY_CARRIER_S90.md | docs/audit/FAMILY_CARRIER_S90.md |  |
