# Q_SELECTION_S91 — tensor catalogue, Q type, STAR-FRAME, matching, A1, locality (T6571–T6600)

Q type: Q_TYPE[COMPLEX_2_PLANE in L_x = C^5, Gr_C(2,5)]; MINIMAL_SELECTOR: none vertex-native (native-complex star fixes Q at 31/81). Full star stabiliser: STAR_FRAME_SCOPED[frame determined at 2/81 vertices; full stabiliser T^5 x| Pi with |Pi| = 6, 24]. The building stabiliser is not assumed to be S5: PROVEN[Pi != S5 (6, 24); orbits on line pairs 4, 2 vs S5 1].

## Frame vertices
| complex | vertex | |Pi| | full stabiliser order (2^5 |Pi|) | Pi-orbits on line pairs |
|---|---|---|---|---|
| 7 | 0 | 6 | 192 | 4 |
| 15 | 0 | 24 | 768 | 2 |

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6571 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN_AND_IMPLEMENTED[catalogue: vertex-native entries scalar on L_x; non-scalar entries need a neighbour/complex choice (commutant 13)] |
| T6572 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[stabiliser reductions: vertex-native U(5); with one neighbour U(3) x U(2) (complex commutant 13)] |
| T6573 | ★ | PROVEN | FINITE_COMPUTATION | Q_TYPE[COMPLEX_2_PLANE in L_x = C^5, Gr_C(2,5)]; MINIMAL_SELECTOR: none vertex-native (native-complex star fixes Q at 31/81) |
| T6574 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN_AND_IMPLEMENTED[81 stars; frame determined at 2; target-independent] |
| T6575 | ★ | UNDERDETERMINED | FINITE_COMPUTATION | STAR_FRAME_SCOPED[frame determined at 2/81 vertices; full stabiliser T^5 x\| Pi with \|Pi\| = 6, 24] |
| T6576 | ★ | PROVEN | THEOREM | PROVEN[realisation equivariance: 3 U(5) + 2 SO(10) exact tests, all vertices consistent] |
| T6577 | ★ | PROVEN | THEOREM | PROVEN[Th 4 consistent: full building star homogeneous; finite stars reduce U(5) at 81 vertices] |
| T6578 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[Pi != S5 (6, 24); orbits on line pairs 4, 2 vs S5 1] |
| T6579 | ★ | CONDITIONAL | PREMISE_SUPPLIED | MATCHING_SUPPLIED[no S5-equivariant axis matching: Pi != S5 at 2/2 frame vertices] |
| T6580 | ★ | CONDITIONAL | PREMISE_SUPPLIED | D_FOLD_CONDITIONAL[supplied Q; residual U(3) x U(2)] |
| T6581 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[E<=2 coordinate plane on boxes 56/84, 126/210; LCG 0/3994; star plane only under a supplied matching] |
| T6582 | ★ | CONDITIONAL | PREMISE_SUPPLIED | TT_CONDITIONAL[frame] retained (S-FRAME S_d-equivariant on boxes; no S5-equivariant identification) |
| T6583 | ★ | PROVEN | THEOREM | A1_GENERIC[symbolic proof; exceptional locus empty; 243/243 seeded Q exact] |
| T6584 | ★ | PROVEN | THEOREM | A1_AVOIDS_LOCUS[locus empty; 10 DF-WITT + 31 star Q] |
| T6585 | ★ | CONDITIONAL | PREMISE_SUPPLIED | A1_CONDITIONAL[Q supplied; residual U(3) x U(2)] |
| T6586 | ★ | CONDITIONAL | FINITE_COMPUTATION | LOCALITY_CANDIDATE[closed star in the native complex; \|R(x)\| 2..7; complex-relative] |
| T6587 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN_AND_IMPLEMENTED[overlaps non-empty: 129 incidence, 177 region, 129 transport] |
| T6588 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | HISTORY_PATH_DEPENDENT[(1,1,1,2); holonomy maps star frames to star frames at 0 frame vertices] |
| T6589 |  | CONDITIONAL | PREMISE_SUPPLIED | CONDITIONAL[coherence => NPU/A3 given a coherent Q-section; reducible on 16/17 components, witness CX86-PENCIL] |
| T6590 |  | CONDITIONAL | PREMISE_SUPPLIED | CASCADE_CONDITIONAL[Q*_91] |
| T6591 |  | PROVEN | THEOREM | PROVEN[Q*_91 minimal by removal: AD-104 (state type), DIRAC (update), matching (Q), locality (region) each necessary by T6552-T6554, T6579, T6586] |
| T6592 |  | PROVEN | FINITE_COMPUTATION | PROVEN[sigma-edge N + sigma Q depends only on Q; native edges equal the sigma-edge on 2/129] |
| T6593 |  | PROVEN | FINITE_COMPUTATION | PROVEN[N = L_x cap L_y complex rank 3 on 258 traversals; no multiplicity read] |
| T6594 |  | PROVEN | FINITE_COMPUTATION | PROVEN[frame changes: star torus fixes lines 2/2, moves no Q; U(5) and SO(10) move Q 7/7 covariantly] |
| T6595 |  | BLOCKED | FINITE_COMPUTATION | BLOCKED_WITH_EXACT_REASON[no vertex-native non-scalar tensor (T6573); AD-102] |
| T6596 |  | PROVEN | FINITE_COMPUTATION | PROVEN[sequential = simultaneous where unique: 35/84, 70/210; different planes 28, 84] |
| T6597 |  | PROVEN | FINITE_COMPUTATION | UNCHANGED[six quantities separate per route] |
| T6598 |  | PROVEN | THEOREM | PROVEN[Lean Lean (version 4.15.0 core: pi_CXPL, pi_PENCIL in formal/session91/S91Certificates.lean] |
| T6599 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CASCADE_CONDITIONAL[Q*_91 = MATCHING_SUPPLIED + AD-104 update + DIRAC; history path-dependent at (1,1,1,2)] |
