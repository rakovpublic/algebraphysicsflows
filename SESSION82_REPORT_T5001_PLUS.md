# Session 82 Report — T5001–T5170 (structural mode)

**Session 82 CURRENT (T5001–T5170) — input `5044d5f7` + Session 81 tip `05d0594e`, structural mode, gate v17 (2026-12-17):** **SM NOT_DERIVED; D-AX and D1 NOT reached; D-AX-1F / D1-1F CONDITIONAL on A3; 0/54 N-gates.** θ-groups: Gr(k, Λ²C⁵) = θ-groups of D5, E6, E7, E8, E8-Z/5 (k = 1..5; module identification CONDITIONAL on cited irreducibility); D-STRAT: k = 1, 2, 8, 9 complete, k = 3, 4, 6, 7 CONDITIONAL on the cited count (lower bounds 17, 38 certified), k = 5 special strata BLOCKED (106 nilpotent orbits not enumerated). τ: edge pairing PROVEN (radicals = N, perfect, canonical); transport/connection only on the common-N (A3) stratum, holonomy −1 there. G_min: no generic selector, A3 irreducible on U82_star. Spin-Z4 (premise): d0 ≡ m mod 16, every m admissible; S6.count UNDERDETERMINED. MCDT endpoint CONDITIONAL (12 independent sufficient parts; minimality BLOCKED for the S6 premises outside G_min). Adoption NOT_YET; S3 frozen.

**Verification:** compile clean offline, exit 0, 21.8 s; focused Maven PASS 92/92 (failures 0, errors 0, skipped 0), exit 0, 261.7 s; independent Python PASS 11/11 (2.2 s); verify_session82 PASS 13/13. Full suite NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.

Base `5044d5f765b6b80dfe0de1d016c590d4e9085aa4`, Session 81 tip `05d0594eb74de3a6ddef76128c50015d07ef6973`, preregistration `d3391fd0ced8359daafbf1a5f631d70398bcb552`.

## Executive verdict

SM **NOT_DERIVED**. The decisive Session 82 questions resolve as: θ-group identification exact (module identification CONDITIONAL on cited irreducibility); D-STRAT complete for k = 0, 1, 2, 8, 9, 10, CONDITIONAL on the cited count for k = 3, 4, 6, 7 (lower bounds certified), k = 5 special strata BLOCKED; τ is a canonical edge pairing but not a connection off the A3 stratum; there is no generic selector in G_min; Spin-Z4 constrains d0 ≡ m and fixes no family number; the MCDT endpoint is CONDITIONAL with 12 independent sufficient parts and its §8.9 minimality is BLOCKED for the S6 premises. N-gates 0/54; adoption NOT_YET; S3 frozen.

## Task-by-task verdicts

### Block A — Branch, baseline and preregistration (T5001–T5015)

| task | title | verdict | result |
|---|---|---|---|
| T5001 | Branch and input snapshot | PROVEN_AND_IMPLEMENTED | Branch session82 = merge of public ccdr-derivation-audit HEAD 5044d5f7 with the verified Session 81 bundle tip 05d0594e; snapshot in the prereg ledger. |
| T5002 | Session 81 bundle verification | PROVEN_AND_IMPLEMENTED | session81.bundle verified: refs session81 05d0594e, session80 49e9db4e, session79 bb9e8c57; ancestry 49e9db4e <= 05d0594e checked. |
| T5003 | Full tree reconciliation | PROVEN_AND_IMPLEMENTED | Tree reconciliation recomputed for the merge (prereg commit d3391fd0); no content conflict; pax_global_header absent. |
| T5004 | S81 source audit | PROVEN_AND_IMPLEMENTED | S81 sources (ops *-81, graph v16 1364/3014/90 EXT, 4310 ops) audited and hashed in the ledger; no S81 verdict rewritten. |
| T5005 | Baseline reproduction | PROVEN_AND_IMPLEMENTED | Baseline offline compile reproduced on Temurin 17.0.21.1 / Maven 3.9.11 (exit 0); S81 critical tests re-run inside the S82 focused run (PASS 92/92 (failures 0, errors 0, skipped 0), exit 0, 261.7 s). |
| T5006 | Immutable evidence and errata | PROVEN_AND_IMPLEMENTED | Immutable S81 evidence untouched; S82 erratum: the prompt's E8 grading list omits one 40 (computed 40, 40, 30, 20, 10, 4). |
| T5007 | AD-34…AD-39 decision file | PROVEN_AND_IMPLEMENTED | AD-34..AD-39 recorded verbatim at the preregistration commit. |
| T5008 | Native operation inventory | PROVEN_AND_IMPLEMENTED | Native operation inventory 4310 (S81) -> 4324 (+14 CCDRFinitePath.*-82). |
| T5009 | Frozen S1–S11 source | PROVEN_AND_IMPLEMENTED | S1-S11 frozen from the S81 struct table (s1_s11_source in the ledger); S6 split into S6.count / S6.completeW / S6.align. |
| T5010 | T_nat inventory | PROVEN_AND_IMPLEMENTED | T_nat inventory: the hard-core atoms realised on U82_star (labelled star models), exported with the selector census. |
| T5011 | Finite selector signature | PROVEN_AND_IMPLEMENTED | Finite selector signature frozen before evaluation: d<=3, radius<=1, <=3 quantified variables, <=2 alternations, size<=12; sha256 f92c04a9. |
| T5012 | Typed graph v17 schema | PROVEN_AND_IMPLEMENTED | Typed graph v17 schema: v16 + STRUCT82 nodes, S6 three-node split, GATE nodes, mcdt_pmin export. |
| T5013 | Task/claim ledger | PROVEN_AND_IMPLEMENTED | Task/claim ledger: 170 IDs T5001-T5170, no gaps, no duplicates. |
| T5014 | Regression and resource plan | PROVEN_AND_IMPLEMENTED | Regression plan: v16 node statuses unchanged under v17; focused S71-S82 tests + coverage manifest; full suite labelled NOT_RUN_RESOURCE_LIMIT. |
| T5015 | S82 preregistration commit | PROVEN_AND_IMPLEMENTED | S82-PREREG committed (7 PR files, ledger, DAG A->B,C->D->E->T5115->F->G->H) before any implementation. |

### Block B — D-STRAT completion through theta-groups (T5016–T5040)

| task | title | verdict | result |
|---|---|---|---|
| T5016 | Actual stabiliser representation | PROVEN_AND_IMPLEMENTED | Psi: gl(5) -> End(Lambda^2 C^5) exact over Q; kernel 0, image dim 25; Psi = actual stabiliser representation on the P7 Grassmannian (row [35,25,10,0,1]). |
| T5017 | Root-data engine | PROVEN_AND_IMPLEMENTED | Root-data engine from Cartan matrices: D5 20, E6 36, E7 63, E8 120 positive roots; all single-node Z-gradings computed. |
| T5018 | D5 grading census | PROVEN_AND_IMPLEMENTED | D5 spinor-node grading g0 = gl5 (25), g1 = 10 = dim Lambda^2 C^5. |
| T5019 | E6 grading census | PROVEN_AND_IMPLEMENTED | E6 grading with g0 = gl5+sl2 (28), g1 = 20 = 10 x 2. |
| T5020 | E7 grading census | PROVEN_AND_IMPLEMENTED | E7 grading with g0 = gl5+sl3 (33), g1 = 30 = 10 x 3. |
| T5021 | E8 grading census | PROVEN_AND_IMPLEMENTED | E8 mark-5 node: dims 40, 40, 30, 20, 10, 4 (g0 = gl5+sl4, g1 = 40 = 10 x 4); prompt list omitted one 40 (erratum). |
| T5022 | E8 Z/5 θ-representation audit | PROVEN_AND_IMPLEMENTED | E8 Z/5 grading: g0 = 48 (sl5+sl5), g_j = 50 for j = 1..4; g1 = 10 x 5. |
| T5023 | Identify candidate θ-group equivalences | CONDITIONAL [cited: Kac/Vinberg irreducibility of g1 for a single-node grading] | Gr(k, Lambda^2 C^5) <-> theta-group (G0, g1) of D5 (k=1), E6 (2), E7 (3), E8 (4), E8-Z/5 (5): d0 = 24 + k^2, g1 = 10k and Levi type computed for all 5; identification of g1 as Lambda^2 C^5 (x) C^k as a module rests on the cited irreducibility (row [10,0,0,0,0,0,1]). |
| T5024 | P7-to-θ slice map | PROVEN_AND_IMPLEMENTED | Slice map: GL5 orbit of U in Gr(k) = GL5 x GLk orbit of rank-k tensors; orbit dims of all 24 k<=3 representatives match the theta-side count (24/24). |
| T5025 | Cartan subspaces | CONDITIONAL [cited: Vinberg Cartan subspace theory] | k <= 4 (Z-gradings): finitely many orbits, Cartan subspace 0; k = 5 (Z/5): Cartan subspace dim 2 (rank of G16); the Cartan-subspace statement is cited. |
| T5026 | Little Weyl groups | PROVEN_COMPUTER_ASSISTED | Complex reflection group G16 built over Q(zeta5): order 600, 48 reflections, degrees 20, 30; its identity as the little Weyl group of E8-Z/5 is a cited label (AD-36). |
| T5027 | Invariant-ring cross-check | PROVEN_COMPUTER_ASSISTED | Generic k = 5 point: scalar stabiliser, orbit dim 24 = dim Gr(5,10) - 1, so one modulus = Krull dim of C[f20, f30] projectivised; Hilbert function 5, 10, 15, 20. |
| T5028 | Nilpotent-orbit theorem scope | BLOCKED_WITH_EXACT_REASON | The k = 5 nilpotent cone of the E8-Z/5 theta-group has 106 orbits (Galitski-Timashev, label only); they are not enumerated natively, so the special k = 5 strata are not classified. |
| T5029 | Special locus k=2 | PROVEN_COMPUTER_ASSISTED | k = 2: 5 orbits, complete (Kronecker types L1+J1, L0+2J1, L0+J2, L1+2L0, L2 with stabiliser dims 14, 12, 11, 8, 16). |
| T5030 | Special locus k=3 | CONDITIONAL [X.CITED_GR_CLASS] | k = 3: 17 distinct orbits certified (lower bound, pool search 26190 subsets); completeness = 17 rests on the cited Galitski-Timashev count. |
| T5031 | Special locus k=4 | CONDITIONAL [X.CITED_GR_CLASS] | k = 4: 38 distinct orbits certified (lower bound); completeness cited. |
| T5032 | Special locus k=5 | BLOCKED_WITH_EXACT_REASON | k = 5: generic stratum classified (1 modulus); special strata blocked by T5028 (106 nilpotent orbits plus mixed strata not enumerated). |
| T5033 | Special locus k=6 | CONDITIONAL [X.CITED_GR_CLASS] | k = 6 by annihilator duality with k = 4 (38): duality proven, completeness of k = 4 cited. |
| T5034 | Special locus k=7 | CONDITIONAL [X.CITED_GR_CLASS] | k = 7 by duality with k = 3 (17); completeness cited. |
| T5035 | Special locus k=8 | PROVEN_COMPUTER_ASSISTED | k = 8 by duality with k = 2: 5 orbits, complete (k = 9 <-> 1: 2 orbits). |
| T5036 | Kronecker finite-orbit cases | PROVEN_COMPUTER_ASSISTED | All 5 Kronecker block lists of 5 x 5 skew pencils enumerated and each realised (row [5,5,1]); finite-orbit cases k = 1, 2, 8, 9 complete. |
| T5037 | Orbit stabilisers and dimensions | PROVEN_COMPUTER_ASSISTED | Exact stabiliser dims for all 62 normal forms (k <= 4); closure edges certified by one-parameter limits: k = 2 7 of 10 dimension-allowed pairs, k = 3 53 of 131, k = 4 173 of 668 (Hasse diagram lower bound; remaining pairs undecided). |
| T5038 | Completeness certificate | CONDITIONAL [X.CITED_GR_CLASS] | Exhaustive pool screen: k = 1 55 -> 2, k = 2 1485 -> 5, k = 3 26190 -> 17, k = 4 337365 -> 38 fingerprints; complete for k <= 2; for k = 3, 4 (6, 7 by duality) the pool screen is not a proof of completeness and equality with the cited count rests on X.CITED_GR_CLASS. |
| T5039 | Comparator and six-strata isolation | NO_GO_SCOPED | The six Sigma_SM strata (S81) lie in torus-stable coordinate orbits; the orbit classification does not isolate the comparator (6 types, no orbit-intrinsic choice). |
| T5040 | D-STRAT terminal | BLOCKED_WITH_EXACT_REASON | D-STRAT terminal: k = 0, 10 PROVEN; 1, 2, 8, 9 PROVEN_COMPUTER_ASSISTED; 3, 4, 6, 7 CONDITIONAL on X.CITED_GR_CLASS; k = 5 special strata blocked (T5028). |

### Block C — tau edge pairing, transport and holonomy (T5041–T5060)

| task | title | verdict | result |
|---|---|---|---|
| T5041 | Define the A1 edge data | PROVEN_AND_IMPLEMENTED | A1 edge data: pure spinors x, y with dim(L_x cap L_y) = 3, N = L_x cap L_y, form g restricted to L_x x L_y. |
| T5042 | Left/right radical theorem | PROVEN_AND_IMPLEMENTED | Left and right radicals of g|L_x x L_y equal N (L_y = L_y^perp); verified on all 15 A1 edges (row [15,15,3,1]). |
| T5043 | Perfect quotient pairing | PROVEN_AND_IMPLEMENTED | tau: L_x/N x L_y/N -> C perfect (rank 2) on 15/15 edges; (L_x + L_y)/N rank 4 with complementary Lagrangians. |
| T5044 | Equivariance and canonicity | PROVEN_AND_IMPLEMENTED | tau is invariant under the edge stabiliser h (dim 28); Hom_h(L_x/N, L_y/N) = 0 and Hom_h(L_x/N, (L_y/N)*) = 1: tau is canonical up to scalar. |
| T5045 | Reverse-edge duality | PROVEN_AND_IMPLEMENTED | Reverse edge: tau_yx = tau_xy^T on all edges. |
| T5046 | Native builder provenance | PROVEN_AND_IMPLEMENTED | Builder provenance: only native Clifford data and Session 78-81 builders used (row [1,1,1,1]). |
| T5047 | Registered edge-pairing operation | PROVEN_AND_IMPLEMENTED | Registered operation tau-pairing-82 in DAOModuleFlow (adoption NOT_YET, AD-35). |
| T5048 | Edge-pairing test matrix | PROVEN_AND_IMPLEMENTED | Edge-pairing test matrix: 15 A1 edges positive, non-A1 pairs rejected; focused test. |
| T5049 | Consecutive-edge fibre comparison | PROVEN_COMPUTER_ASSISTED | Consecutive edges (u,v), (v,w): fibres L_u/N_uv and L_w/N_vw comparable iff N_uv = N_vw; per model pairs/defined LINE4 12/12, LINE2 2/2, PLANE4 12/0, TWOLINE 12/4, GENERIC3 6/0. |
| T5050 | Transport candidate | CONDITIONAL [X.A3 (common-N stratum)] | Transport T = tau_vw^{-1} tau_uv (= projection along L_v) defined and h-equivariant exactly on the common-N stratum; Hom_h3 = 0 off it. |
| T5051 | Composition law | PROVEN_AND_IMPLEMENTED | Composition law: transports along a fixed centre compose (projection argument); cocycle checked 24/24. |
| T5052 | Duality obstruction | PROVEN_AND_IMPLEMENTED | Duality obstruction: the h-equivariant maps L_x/N -> L_y/N vanish; tau gives only L_x/N -> (L_y/N)*, so a pairing is not a transport (AD-35). |
| T5053 | Common-N special case | PROVEN_AND_IMPLEMENTED | Common-N case: transport defined, equals the projection, h-equivariant (Hom = 1). |
| T5054 | Bundle construction | PROVEN_COMPUTER_ASSISTED | On the common-N label line P(Ann N) = P^1 the fibres L_y/N form E = O(-1)^2 (Plücker degree 2). |
| T5055 | Holonomy and path dependence | PROVEN_COMPUTER_ASSISTED | Loop holonomy on LINE4 is the scalar -1 (non-trivial, so the transport is not flat); off the common-N stratum the holonomy is undefined. |
| T5056 | Native catalogue scan | NO_GO_SCOPED | No registered operation (4324) produces an edge transport or connection off the common-N stratum. |
| T5057 | Hard-core-compatible obstruction model | PROVEN_COMPUTER_ASSISTED | Obstruction models PLANE4, TWOLINE_B0/BNZ, GENERIC3 satisfy the hard core and admit no equivariant transport on non-common-N pairs. |
| T5058 | Scoped transport no-go | NO_GO_SCOPED | Scoped no-go: no native h-equivariant transport between distinct annihilator fibres (Hom = 0). |
| T5059 | Four-level status matrix | PROVEN_AND_IMPLEMENTED | Four-level matrix: edge pairing PROVEN; path transport CONDITIONAL (A3) / NO_GO_SCOPED off; connection CONDITIONAL (A3); holonomy -1 on stratum, undefined off. |
| T5060 | Pairing/transport terminal | CONDITIONAL [X.A3] | Terminal: tau-pairing native (adoption NOT_YET); transport/connection exist only with A3; S81 blocked rows stay blocked. |

### Block D — Finite minimal-selector theorem (G_min) (T5061–T5085)

| task | title | verdict | result |
|---|---|---|---|
| T5061 | Freeze G_min | PROVEN_AND_IMPLEMENTED | G_min frozen (sha256 f92c04a9...) before the census. |
| T5062 | Grammar enumerator | PROVEN_AND_IMPLEMENTED | Enumerator: 56 atom instances, 50083 syntactic formulas, 3318 distinct truth matrices, 60 sentence extensions. |
| T5063 | Semantic equivalence quotient | PROVEN_AND_IMPLEMENTED | Semantic quotient on U82_star: 7 Gamma classes, 21 model pairs all separated; minimality judged on extensions, not syntax. |
| T5064 | Candidate selector census | PROVEN_COMPUTER_ASSISTED | Census: 128 realisable extensions; A3 extension = models {LINE4, LINE2, EDGE1}, cost 0 over A3 itself; no T_nat-implied formula selects it. |
| T5065 | Selector independence | PROVEN_COMPUTER_ASSISTED | A3 independent of T_nat: 4 countermodels (PLANE4, TWOLINE_B0, TWOLINE_BNZ, GENERIC3). |
| T5066 | Curie/stabiliser principle | PROVEN_COMPUTER_ASSISTED | Vertex stabiliser (dim 35) acts irreducibly on L_x (dim 5): the Curie principle selects no proper subspace at a vertex. |
| T5067 | Curie implication proof | PROVEN_COMPUTER_ASSISTED | Curie selection on stars holds iff A3 (7 models, 4 countermodels). |
| T5068 | Curie countermodels | PROVEN_COMPUTER_ASSISTED | Curie countermodels: 4 models where the star stabiliser fixes no common annihilator (h dims 21, 21, 19, 14). |
| T5069 | Invariant-ring selector basis | NO_GO_SCOPED | For k <= 4 the invariant ring is C (finite orbits): invariant selectors are orbit unions; selecting the A3 orbit is a naming (R1), not a generic selector. |
| T5070 | Selector under refinement | PROVEN_COMPUTER_ASSISTED | Refinement: selector extensions stable under the 28/28 star refinements. |
| T5071 | Selector under asynchronous patching | PROVEN_COMPUTER_ASSISTED | Asynchronous patching: the extension of A3 is closed under gluing of compatible stars (locality radius 1). |
| T5072 | Selector locality | PROVEN_AND_IMPLEMENTED | Locality: every atom reads only radius-1 star data (by construction of the signature). |
| T5073 | Selector portability | BLOCKED_WITH_EXACT_REASON | Portability to P1/P8/P9: those branches carry no star/annihilator structure, so no proof map exists. |
| T5074 | A3 independence | PROVEN_COMPUTER_ASSISTED | A3 independent (4 countermodels satisfy T_nat and not A3). |
| T5075 | N-DIST independence | PROVEN_COMPUTER_ASSISTED | N-DIST (GENERIC, in NTS) is necessary exactly for the 4 parts containing T-COLL (T-COLL = A3 only under N-DIST); the other 8 parts survive its deletion. |
| T5076 | X23a independence | PROVEN_COMPUTER_ASSISTED | X23a.P7 (AUTHOR_DEFINITION, AD-1) is necessary for the 8 parts containing A3 or T-COLL; the 4 count-only parts survive its deletion. |
| T5077 | X10 independence | PROVEN_COMPUTER_ASSISTED | X10.P7 (CONVENTION) is necessary for all 12 parts (no part derives the gate without it). |
| T5078 | SP-3 / SP-9 independence | PROVEN_COMPUTER_ASSISTED | SP-3 / SP-9 (provisional GENERIC, NOT_YET per AD-28) are redundant: all 12 parts derive the gate without either; neither is adopted. |
| T5079 | Necessary-premise deletion tests | PROVEN_COMPUTER_ASSISTED | No TARGET_SHAPED premise is necessary across all packages (A3 occurs in 4 of 12); the NTS premises necessary for every part are SEL_B, X10, X_GAUGE, X_TENSOR (all non-target-shaped); within each part every premise is necessary. |
| T5080 | Weaker-replacement tests | PROVEN_COMPUTER_ASSISTED | Weaker replacement: no G_min formula strictly weaker than A3 (on U82_star) yields the selection (A3 irreducible). |
| T5081 | Minimal antichains | PROVEN_COMPUTER_ASSISTED | Minimal antichains for P7.STRUCT82.GATE: 20 members, 12 minimal TARGET_SHAPED parts, sizes 2-3. |
| T5082 | Grammar sensitivity | PROVEN_COMPUTER_ASSISTED | Sensitivity: enlarging atoms to 83 adds 0 extensions; radius 2 not evaluated (outside the frozen signature). |
| T5083 | Selector target firewall | PROVEN_AND_IMPLEMENTED | Target firewall: no atom names S1-S11 or SM data (row [8,0,1,1]). |
| T5084 | Selector theorem terminal | NO_GO_SCOPED | Selector terminal: no generic G_min selector; A3 irreducible in G_min on U82_star. |
| T5085 | Minimality ledger | PROVEN_AND_IMPLEMENTED | Minimality ledger written. |

### Block E — Family index, Spin-Z4 anomaly and S6 split (T5086–T5115)

| task | title | verdict | result |
|---|---|---|---|
| T5086 | Family mechanism inventory | PROVEN_AND_IMPLEMENTED | 7 family mechanisms inventoried (5 carry an integer as input, 0 produce 3 natively). |
| T5087 | Integer-source theorem | UNDERDETERMINED | Every integer in the census is an input (flux, degree, multiplicity, order of an imported automorphism); m is not determined. |
| T5088 | τ-associated bundle candidate | PROVEN_COMPUTER_ASSISTED | tau-bundle candidate E = O(-1)^2 on P^1: chi(E(k)) = 2k, always even; 3 not attained. |
| T5089 | Native compact internal space | BLOCKED_WITH_EXACT_REASON | No native compact internal space carrying an odd index; the label line P^1 exists only on the A3 stratum and gives even indices. |
| T5090 | Bundle and K-theory classification | PROVEN_COMPUTER_ASSISTED | Bundles on P^1 = sums of O(a), K(P^1) = Z^2 (rank, degree); E classified. |
| T5091 | Index theorem hypotheses | PROVEN_COMPUTER_ASSISTED | Index hypotheses: Riemann-Roch on P^1 checked from section counts (h0 = k + 1). |
| T5092 | Exact index census | PROVEN_COMPUTER_ASSISTED | Index census: tau-bundle 2Z; T^2 flux any M (input); CP^1 twists k + 1 (input k); Gr/OG never 3 (S81). |
| T5093 | Lattice index/spectral flow | PROVEN_COMPUTER_ASSISTED | Lattice index = -Q (S81 exact inertia), flux Q chosen: spectral flow carries the input integer. |
| T5094 | Spin-Z4 structure identification | CONDITIONAL [X.SPINZ4.P7] | Native volume element omega: scalar on S+ and S- with c^2 = -prod g and c- = -c+, commutes with so(10), uniform charge 1; identification as a Spin-Z4 structure is the premise. |
| T5095 | Spin-Z4 bordism theorem | CONDITIONAL [X.SPINZ4.P7; cited: Omega5^{Spin-Z4} = Z16] | Bordism theorem cited (Garcia-Etxebarria-Montero) as a premise (AD-37). |
| T5096 | Weyl Z4 charge assignment | PROVEN_AND_IMPLEMENTED | Z4 charges: all 16 Weyl components charge 1; sector dims 6, 3, 3, 2, 1 (neutral), 1. |
| T5097 | Mod-16 anomaly formula | CONDITIONAL [X.SPINZ4.P7] | nu = 15 m + d0 mod 16 (15 charged + neutral counts, correct signs). |
| T5098 | Anomaly solution set | CONDITIONAL [X.SPINZ4.P7] | Solution set d0 = m mod 16 for every m = 0..6: the anomaly admits every family number. |
| T5099 | Gauge and gravitational anomalies | PROVEN_AND_IMPLEMENTED | Perturbative g'' anomalies cancel per copy; scalar U(1) Tr q^3 = 16 != 0 (not gaugeable as U(1)). |
| T5100 | Witten SU(2) anomaly | PROVEN_AND_IMPLEMENTED | Witten SU(2): even number of doublets per copy (cancels). |
| T5101 | Irreducibility of family sectors | PROVEN_AND_IMPLEMENTED | Family sectors pairwise inequivalent (S80 result reproduced). |
| T5102 | Fermion-field criterion | PROVEN_AND_IMPLEMENTED | Fermion-field criterion: W carries the (1/2,0) spinor (carried S80). |
| T5103 | Neutral singlet and Majorana channel | PROVEN_AND_IMPLEMENTED | Neutral singlet: one Y = 0 component per copy; single Majorana channel. |
| T5104 | S6.count | UNDERDETERMINED | S6.count underdetermined: no native constraint fixes m (all m anomaly-free under Spin-Z4). |
| T5105 | S6.completeW | CONDITIONAL [S6.count premise (MULT_F_3 or alternative); X.SPINZ4.P7 or D0_EQ_M] | S6.completeW conditional. |
| T5106 | S6.align | CONDITIONAL [F_ALIGN premise] | S6.align conditional. |
| T5107 | D0_EQ_M and X_TENSOR | CONDITIONAL [X.SPINZ4.P7] | D0_EQ_M follows mod 16 from Spin-Z4; X_TENSOR is not implied (independent). |
| T5108 | Family integer independence | UNDERDETERMINED | Family integer independent of all native constraints (every m realised). |
| T5109 | Flux insertion audit | NO_GO_SCOPED | Flux insertion: the flux integer is chosen, not derived (scoped no-go for a native 3). |
| T5110 | Candidate mechanism status matrix | PROVEN_AND_IMPLEMENTED | Mechanism status matrix written. |
| T5111 | PR-NATSRC-3 | NO_GO_SCOPED | PR-NATSRC-3: no native source of the family integer. |
| T5112 | Family and anomaly typed operations | PROVEN_AND_IMPLEMENTED | Family and anomaly typed operations registered. |
| T5113 | AD-38 freeze audit | PROVEN_AND_IMPLEMENTED | AD-38: external S3 frozen, TARGET_SHAPED, non-native, not adopted. |
| T5114 | Adoption packet preparation | PROVEN_AND_IMPLEMENTED | Adoption packet prepared; adoption NOT_YET (AD-39). |
| T5115 | STRUCT82 pre-pass / gate v17 freeze | PROVEN_AND_IMPLEMENTED | STRUCT82 pre-pass: v17 frozen before Block F; v16 regression 0 changes. |

### Block F — MCDT endpoint (T5116–T5135)

| task | title | verdict | result |
|---|---|---|---|
| T5116 | MCDT endpoint contract | PROVEN_AND_IMPLEMENTED | MCDT contract: sufficiency, necessity, independence, irreducibility in G_min (§8.9). |
| T5117 | MCDT universe | PROVEN_AND_IMPLEMENTED | Universe: 94 EXT premises of graph v17 plus G_min on U82_star. |
| T5118 | Premise universe enumeration | PROVEN_AND_IMPLEMENTED | Premise universe enumerated with classes (94 EXT, 34 TARGET_SHAPED ...). |
| T5119 | Entailment engine | PROVEN_AND_IMPLEMENTED | Entailment engine: graph evaluator (Java) reproduced by the independent Python evaluator. |
| T5120 | Target dependency matrix | PROVEN_AND_IMPLEMENTED | Target dependency matrix STRUCT82 x modes exported. |
| T5121 | Candidate premise packages | PROVEN_COMPUTER_ASSISTED | Candidate packages: 12 minimal TARGET_SHAPED parts (sizes 2-3) over NTS. |
| T5122 | Necessity of every selected premise | PROVEN_COMPUTER_ASSISTED | Necessity: 0 premises necessary across all packages; each premise necessary within its package. |
| T5123 | Independence of every selected premise | PROVEN_COMPUTER_ASSISTED | Independence: 12/12 parts independent by deletion. |
| T5124 | Irreducibility under weaker replacement | BLOCKED_WITH_EXACT_REASON | Irreducibility in G_min holds for A3; the S6 premises (multiplicity, alignment, external S3) are not expressible in the star grammar, so weaker replacements cannot be tested. |
| T5125 | Minimality antichain | PROVEN_COMPUTER_ASSISTED | Minimality antichain: 12 parts, pairwise incomparable. |
| T5126 | T_nat primacy audit | PROVEN_AND_IMPLEMENTED | T_nat primacy: no NTS premise alone derives the gate (0 NTS in parts). |
| T5127 | Countermodel coverage | PROVEN_COMPUTER_ASSISTED | Countermodel coverage: every deletion has a graph countermodel; A3 has 4 semantic countermodels. |
| T5128 | S1–S5 endpoint proof | CONDITIONAL [X.A3 + package] | S1-S5 derivable under NTS + A3. |
| T5129 | S6.count endpoint proof | CONDITIONAL [S6.count premise] | S6.count only with a multiplicity premise. |
| T5130 | S6.completeW endpoint proof | CONDITIONAL [S6.count + completion premise] | S6.completeW conditional. |
| T5131 | S6.align endpoint proof | CONDITIONAL [F_ALIGN] | S6.align conditional. |
| T5132 | S7–S11 endpoint proof | CONDITIONAL [X.A3 + package] | S7-S11 conditional. |
| T5133 | MCDT proof certificate | PROVEN_COMPUTER_ASSISTED | Certificate: P_min exported and re-propagated independently (C9). |
| T5134 | MCDT irreducibility terminal | BLOCKED_WITH_EXACT_REASON | Irreducibility terminal: blocked for the S6 premises (outside G_min); the 'minimal' claim is limited to the antichain sense (§8.9). |
| T5135 | MCDT endpoint verdict | CONDITIONAL [one P_min part] | MCDT endpoint CONDITIONAL: NTS + any one of the 12 parts derives the gate; not minimal in the §8.9 sense. |

### Block G — Gate v17, P1/P7/P8/P9 transfer and terminal theorems (T5136–T5155)

| task | title | verdict | result |
|---|---|---|---|
| T5136 | Final gate v17 construction | PROVEN_AND_IMPLEMENTED | Graph v17: 1452 nodes, 3260 edges, 94 EXT, 0 violations. |
| T5137 | Gate v16 regression | PROVEN_AND_IMPLEMENTED | v16 regression: 0 node statuses changed. |
| T5138 | STRUCT82 mode matrix | PROVEN_AND_IMPLEMENTED | STRUCT82 mode matrix (8 columns) exported. |
| T5139 | P7 D-AX assessment | CONDITIONAL [multiplicity premise] | P7 D-AX not reached natively; conditional. |
| T5140 | P7 D-AX-1F assessment | CONDITIONAL [X.A3] | P7 D-AX-1F conditional on A3. |
| T5141 | P7 D1 and D1-1F assessment | CONDITIONAL [X.A3 + package] | D1 / D1-1F classification conditional (AD-17). |
| T5142 | P7 full D-STRAT gate | BLOCKED_WITH_EXACT_REASON | Full D-STRAT gate blocked by the k = 5 special strata. |
| T5143 | P1 CDT correspondence | BLOCKED_WITH_EXACT_REASON | P1 CDT: no proof map from P7; no import. |
| T5144 | P1 one-dimension-at-a-time consistency | PROVEN_AND_IMPLEMENTED | P1 rows unchanged (regression). |
| T5145 | P1 native algebra route | BLOCKED_WITH_EXACT_REASON | P1 native algebra route: no proof map. |
| T5146 | P8 CST correspondence | BLOCKED_WITH_EXACT_REASON | P8 CST: no proof map; no import. |
| T5147 | P9 CFS correspondence | BLOCKED_WITH_EXACT_REASON | P9 CFS: no proof map; no import. |
| T5148 | Cross-branch common-core audit | PROVEN_AND_IMPLEMENTED | Cross-branch audit: no S82 node feeds P1/P8/P9. |
| T5149 | P7 selection terminal theorem | NO_GO_SCOPED | P7 selection terminal: selection requires the TARGET_SHAPED A3. |
| T5150 | P7 family terminal theorem | UNDERDETERMINED | P7 family terminal: m underdetermined. |
| T5151 | D-STRAT / θ-group terminal theorem | BLOCKED_WITH_EXACT_REASON | D-STRAT / theta terminal blocked at k = 5 special strata. |
| T5152 | Structural SM terminal matrix | PROVEN_AND_IMPLEMENTED | Structural SM terminal matrix: SM NOT_DERIVED. |
| T5153 | Physical-gate firewall | PROVEN_AND_IMPLEMENTED | Physical-gate firewall: N-gates 0/54. |
| T5154 | Final typed graph and machine-readable exports | PROVEN_AND_IMPLEMENTED | Final typed graph and exports written. |
| T5155 | Final structural report | PROVEN_AND_IMPLEMENTED | Final structural report. |

### Block H — Verification, telemetry and delivery (T5156–T5170)

| task | title | verdict | result |
|---|---|---|---|
| T5156 | Clean compile | PROVEN_AND_IMPLEMENTED | Clean compile: clean offline, exit 0, 21.8 s. |
| T5157 | Focused Maven tests | PROVEN_AND_IMPLEMENTED | Focused Maven: PASS 92/92 (failures 0, errors 0, skipped 0), exit 0, 261.7 s. |
| T5158 | Independent finite checks | PROVEN_COMPUTER_ASSISTED | Independent checks: PASS 11/11 (2.2 s). |
| T5159 | Session82 verifier | PROVEN_AND_IMPLEMENTED | Verifier: PASS 13/13. |
| T5160 | Mutation tests | PROVEN_AND_IMPLEMENTED | Mutation tests inside the verifier. |
| T5161 | Type/graph validation | PROVEN_AND_IMPLEMENTED | Type/graph validation: 0 violations. |
| T5162 | No-hardcode/source audit | PROVEN_AND_IMPLEMENTED | No-hardcode audit of S82 sources. |
| T5163 | Full Maven suite | BLOCKED_WITH_EXACT_REASON | Full Maven suite NOT_RUN_RESOURCE_LIMIT. |
| T5164 | CI status | BLOCKED_WITH_EXACT_REASON | CI_NOT_RUN: Co-Scientist cannot launch CI. |
| T5165 | Operation and graph telemetry | PROVEN_AND_IMPLEMENTED | Telemetry: 4324 ops, graph v17 1452/3260. |
| T5166 | Reproduction script | PROVEN_AND_IMPLEMENTED | Reproduction script. |
| T5167 | Evidence manifest and hashes | PROVEN_AND_IMPLEMENTED | Evidence manifest and hashes. |
| T5168 | Bundle/history delivery | PROVEN_AND_IMPLEMENTED | Bundle/history delivery (verified after creation). |
| T5169 | Handoff and adoption packet | PROVEN_AND_IMPLEMENTED | Handoff and adoption packet. |
| T5170 | Independent final audit | PROVEN_AND_IMPLEMENTED | Final audit. |

Verdict counts: BLOCKED_WITH_EXACT_REASON 15, CONDITIONAL 25, NO_GO_SCOPED 8, PROVEN_AND_IMPLEMENTED 80, PROVEN_COMPUTER_ASSISTED 38, UNDERDETERMINED 4 (PARTIALLY_PROVEN 0).

## Theorems

| theorem | statement | assumptions | scope | implementation | test |
|---|---|---|---|---|---|
| Ψ | gl5 acts on Gr(k, Λ²C⁵) through Ψ, kernel 0 | none | all k | theta-identify-82 | Session82CriticalDerivationTest#blockBTheta |
| θ-map | Gr(k) orbits = θ-group orbits of D5/E6/E7/E8/E8-Z/5 | Kac/Vinberg irreducibility (cited) | k = 1..5 | root-grading-82, theta-identify-82 | blockBRootGradings |
| D-STRAT k ≤ 2 | 2 and 5 orbits, complete | Kronecker canonical form | k = 1, 2, 8, 9 | dstrat-orbits-82 | blockBDstrat |
| τ radical | radicals of g|L_x×L_y equal N; τ perfect, canonical | A1 edge | all A1 edges | tau-pairing-82 | blockCTau |
| transport | equivariant transport exists iff N equal | none | U82_star | tau-transport-82 | blockCTau |
| selector | no G_min formula implied by T_nat selects A3; A3 irreducible | PR-MINSEL-82 | U82_star | selector-grammar-82, curie-selector-82 | blockDSelector |
| anomaly | 15m + d0 ≡ 0 (16) ⇔ d0 ≡ m | X.SPINZ4.P7 + cited Z16 | m = 0..6 | spin-z4-anomaly-82 | blockEFamily |
| τ-bundle | E = O(−1)², χ(E(k)) = 2k | A3 label line | P¹ | family-census-82 | blockEFamily |
| MCDT | NTS + part ⇒ gate; parts independent | graph v17 | P7 | struct-gate-82 (Session82StructGate) | blockFGate |

## D-STRAT by k

| k | orbits | status | certificate | θ-group | note |
|---|---|---|---|---|---|
| 0 | 1 | PROVEN_AND_IMPLEMENTED | point | - | - |
| 1 | 2 | PROVEN_COMPUTER_ASSISTED | exact NF + pool screen 55 -> 2 | D5 θ-group | rank 2 / rank 4 |
| 2 | 5 | PROVEN_COMPUTER_ASSISTED | Kronecker types 5/5; screen 1485 -> 5; closure 7/10 | E6 θ-group | complete |
| 3 | 17 | CONDITIONAL [X.CITED_GR_CLASS] | lower bound 17 certified; screen 26190 -> 17; closure 53/131 | E7 θ-group | cited completeness |
| 4 | 38 | CONDITIONAL [X.CITED_GR_CLASS] | lower bound 38 certified; screen 337365 -> 38; closure 173/668 | E8 θ-group | cited completeness |
| 5 | ∞ (1 modulus) | BLOCKED_WITH_EXACT_REASON | generic: scalar stabiliser, orbit dim 24, Hilbert h(2..4) = 10, 15, 20 | E8-Z/5 θ-group, W = G16 | 106 nilpotent orbits + mixed strata not enumerated |
| 6 | 38 | CONDITIONAL [X.CITED_GR_CLASS] | duality with k = 4 (38/38) | dual E8 | via k = 4 |
| 7 | 17 | CONDITIONAL [X.CITED_GR_CLASS] | duality with k = 3 (17/17) | dual E7 | via k = 3 |
| 8 | 5 | PROVEN_COMPUTER_ASSISTED | duality with k = 2 | dual E6 | complete |
| 9 | 2 | PROVEN_COMPUTER_ASSISTED | duality with k = 1 | dual D5 | complete |
| 10 | 1 | PROVEN_AND_IMPLEMENTED | point | - | - |

## θ-groups

| k | θ-group | node | d0 (gl5 ⊕ sl_k) | g1 = 10k | graded dims | classifies P7 action? |
|---|---|---|---|---|---|---|
| 1 | D5 | 4 | 25 | 10 | 25, 10 | yes: Gr(k) orbits = GL5×GLk orbits of rank-k tensors (map Ψ exact; module iso via cited irreducibility) |
| 2 | E6 | 2 | 28 | 20 | 28, 20, 5 | yes: Gr(k) orbits = GL5×GLk orbits of rank-k tensors (map Ψ exact; module iso via cited irreducibility) |
| 3 | E7 | 4 | 33 | 30 | 33, 30, 15, 5 | yes: Gr(k) orbits = GL5×GLk orbits of rank-k tensors (map Ψ exact; module iso via cited irreducibility) |
| 4 | E8 | 4 | 40 | 40 | 40, 40, 30, 20, 10, 4 | yes: Gr(k) orbits = GL5×GLk orbits of rank-k tensors (map Ψ exact; module iso via cited irreducibility) |
| 5 | E8-Z/5 | Z/5 of node 4 | 48 | 50 | 48, 50, 50, 50, 50 | yes for the generic stratum; little Weyl group G16 (order 600, 48 reflections, degrees 20, 30) — label |

## τ status ladder

| level | status | evidence |
|---|---|---|
| edge pairing τ: L_x/N × L_y/N → C | PROVEN_AND_IMPLEMENTED (adoption NOT_YET, AD-35) | 15/15 A1 edges: radicals = N, rank 2, reverse = transpose, Hom_h(L_x/N, (L_y/N)*) = 1 |
| path transport τ_wv⁻¹ τ_uv | CONDITIONAL [X.A3] on the common-N stratum; NO_GO_SCOPED off it | defined iff N_uv = N_vw; Hom_h3 = 0 otherwise |
| connection (cocycle on stars) | CONDITIONAL [X.A3] | cocycle 24/24 at a fixed centre (LINE4) |
| holonomy | PROVEN_COMPUTER_ASSISTED on the stratum (value -1, non-flat); undefined off it | 15055 loop on LINE4; independent Fock-model value −1 (C5) |

## G_min

PR-MINSEL-82; 50083 syntactic formulas → 3318 truth matrices → 128 realisable extensions; 7 Γ classes.

| model | #edges | T_nat | A3 (comparator, read after census) | cost of {m} | Curie: h_star dim | Curie selects |
|---|---|---|---|---|---|---|
| LINE4 | 4 | 1 | 1 | 3 | 27 | 1 |
| LINE2 | 2 | 1 | 1 | 3 | 27 | 1 |
| EDGE1 | 1 | 1 | 1 | 0 | 28 | 1 |
| PLANE4 | 4 | 1 | 0 | 3 | 21 | 0 |
| TWOLINE_B0 | 4 | 1 | 0 | 4 | 21 | 0 |
| TWOLINE_BNZ | 4 | 1 | 0 | 3 | 19 | 0 |
| GENERIC3 | 3 | 1 | 0 | 2 | 14 | 0 |

### Minimal antichains (P_min)

| # | P_min part (TARGET_SHAPED, over NTS) |
|---|---|
| 0 | A3.P7, EXT_SEDS3.P7 |
| 1 | A3.P7, MULT_F_3.P7 |
| 2 | EXT_SEDS3.P7, T_COLL.P7 |
| 3 | EXT_SEDS3.P7, X14 |
| 4 | MULT_F_3.P7, T_COLL.P7 |
| 5 | MULT_F_3.P7, X14 |
| 6 | A3.P7, INT_FLUX_SELECT.P7, INT_T2FLUX.P7 |
| 7 | A3.P7, INT_FLUX_SELECT.P7, SCALAR_U1_FLUX.P7 |
| 8 | INT_FLUX_SELECT.P7, INT_T2FLUX.P7, T_COLL.P7 |
| 9 | INT_FLUX_SELECT.P7, INT_T2FLUX.P7, X14 |
| 10 | INT_FLUX_SELECT.P7, SCALAR_U1_FLUX.P7, T_COLL.P7 |
| 11 | INT_FLUX_SELECT.P7, SCALAR_U1_FLUX.P7, X14 |

## Necessity

| premise | class | parts lost on deletion (of 12) | verdict |
|---|---|---|---|
| N_DIST.P7 | GENERIC | 4 | necessary for parts [2, 4, 8, 10] |
| X23a.P7 | AUTHOR_DEFINITION | 8 | necessary for parts [0, 1, 2, 4, 6, 7, 8, 10] |
| X10.P7 | CONVENTION | 12 | necessary for parts [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11] |
| SP_3.P7 | GENERIC | 0 | redundant for the gate |
| SP_9.P7 | GENERIC | 0 | redundant for the gate |
| SEL_B.P7 | GENERIC | 12 | necessary for every part |
| X_GAUGE.P7 | GENERIC | 12 | necessary for every part |
| X_TENSOR.P7 | GENERIC | 12 | necessary for every part |

## Independence and irreducibility

| TARGET_SHAPED premise | parts containing it | independent in each (deletion) | irreducible in G_min |
|---|---|---|---|
| A3.P7 | 4 | yes | yes (A3: no weaker G_min formula selects; 4 countermodels) |
| EXT_SEDS3.P7 | 3 | yes | BLOCKED: not expressible in the star grammar |
| INT_FLUX_SELECT.P7 | 6 | yes | BLOCKED: not expressible in the star grammar |
| INT_T2FLUX.P7 | 3 | yes | BLOCKED: not expressible in the star grammar |
| MULT_F_3.P7 | 3 | yes | BLOCKED: not expressible in the star grammar |
| SCALAR_U1_FLUX.P7 | 3 | yes | BLOCKED: not expressible in the star grammar |
| T_COLL.P7 | 4 | yes | BLOCKED: not expressible in the star grammar |
| X14 | 4 | yes | BLOCKED: not expressible in the star grammar |

## G1–G6 / R1–R5

| premise | G1–G6 | class | R1–R5 note |
|---|---|---|---|
| CITED_GR_CLASS.P7 | 111111 | GENERIC | completeness of the cited GL(5)-orbit classification of Gr(k, Lambda^2 C^5) for k = 3, 4 (17, 38 orbits): uniform, no SM datum, not formulated against |
| CURIE.P7 | 110100 | TARGET_SHAPED | Curie selection (select the unique joint-stabiliser-invariant member of the edge annihilators): selects on U82_star exactly the A3 models (curie-selec |
| SPINZ4.P7 | 110110 | TARGET_SHAPED | the P7 symmetry structure is Spin x_{Z2} Z4 with Z4 generated by the native Clifford volume element (spin-z4-anomaly-82 mode 0: omega scalar, omega-ha |
| TAU_TRANSPORT.P7 | 110100 | TARGET_SHAPED | transport of edge fibres along two-step paths via tau_wv^{-1} tau_uv: defined iff the incident edge annihilators coincide (tau-transport-82 mode 0, eq |
| A3.P7 | 111100 | TARGET_SHAPED | single-line stars: selects the star orbit type whose stabiliser yields the SM (fails G5); equivalent to T-COLL under N-DIST (G6) |
| EXT_SEDS3.P7 | 100100 | TARGET_SHAPED | sedenion-induced Cl(10) S3 (psi_3 = Ad(v) o sigma): reproduced exactly (sedenion-s3-81); three linearly independent 32-dim sectors, each W (+) W* as g |
| INT_FLUX_SELECT.P7 | 100100 | TARGET_SHAPED | choice of flux / degree / bundle so that the index equals 3: SM datum (G2), formulated against the target (G3), selects by outcome (G5) |
| INT_T2FLUX.P7 | 110110 | TARGET_SHAPED | flat T^2 with line-bundle flux M as internal space: index M for every integer M (family-index-81 mode 0, lattice-index-81); no native X_F; the integer |
| MULT_F_3.P7 | 100110 | TARGET_SHAPED | MULT-F(3): charged multiplicity dimension 3; SM datum '3' (G2, G3) |
| SCALAR_U1_FLUX.P7 | 111100 | TARGET_SHAPED | flux of the scalar u(1) in h acting uniformly on W: commutes with g'' (family-index-81 mode 4); index = M copies of W for any M; not native (no native |
| T_COLL.P7 | 111110 | TARGET_SHAPED | triangle collinearity; proved equivalent to A3 under N-DIST on connected links (T4508, T4520), hence a relabelling of A3 (R1, fails G6) |
| X14 | 110100 | TARGET_SHAPED | content selection of the line orbit (Session 77); reverse-engineered from the SM comparator (fails G3) and selects by stabiliser (G5) |

## Index attainable sets

| mechanism | native | count-sensitive | fixes m = 3 | attainable set | source of the integer |
|---|---|---|---|---|---|
| Spin-Z4 constraint (d0 ≡ m mod 16) | 1 | 1 | 0 | every m (d0 = m) | cited bordism Ω5 = Z16 (premise X.SPINZ4.P7); charges native |
| perturbative lattice (charged all-equal, singlet free) | 1 | 1 | 0 | every m | native lattice (S80/S81) |
| Witten parity | 1 | 0 | 0 | every m (even doublets per copy) | native doublet count |
| T² index (flux M) | 0 | 1 | 0 | ℤ (input M) | chosen flux (X.INT_T2FLUX) |
| CP¹ index χ(O(k)) = k + 1 | 1 | 1 | 0 | ℤ (input k) | chosen degree |
| Gr(3,5) / OG(5,10) Euler characteristics | 0 | 1 | 0 | {…, 0, 1, 10, 50, …} / {…, 1, 16, 126, …}; 3 never | native Borel–Weil (S81) |
| τ-bundle twists χ(E(k)) = 2k | 1 | 1 | 0 | 2ℤ; 3 never | native τ-bundle on the A3 label line |

## Spin-Z4

| g'' sector | dim | neutral | Z4 charge |
|---|---|---|---|
| 0 | 6 | 0 | 1 |
| 1 | 3 | 0 | 1 |
| 2 | 3 | 0 | 1 |
| 3 | 2 | 0 | 1 |
| 4 | 1 | 1 | 1 |
| 5 | 1 | 0 | 1 |

| m (copies of W) | d0 solving 15m + d0 ≡ 0 (16) | perturbative | Witten |
|---|---|---|---|
| 0 | 0 | 1 | 1 |
| 1 | 1 | 1 | 1 |
| 2 | 2 | 1 | 1 |
| 3 | 3 | 1 | 1 |
| 4 | 4 | 1 | 1 |
| 5 | 5 | 1 | 1 |
| 6 | 6 | 1 | 1 |

## S6 components

| component | status | graph (P7, NTS) | graph (all ext.) | premises |
|---|---|---|---|---|
| S6.count | UNDERDETERMINED | UNDERDETERMINED | CONDITIONAL | MULT_F_3 or EXT_SEDS3 or INT_FLUX_SELECT + (INT_T2FLUX | SCALAR_U1_FLUX) |
| S6.completeW | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | S6.count + Spin-Z4 (D0_EQ_M) or X_TENSOR |
| S6.align | CONDITIONAL (inserted by premise) | UNDERDETERMINED | CONDITIONAL | alignment premise (X14 / T-COLL / A3 route) |

## MCDT certificate

| property (§8.9) | result | status |
|---|---|---|
| sufficiency | NTS ∪ part derives P7.STRUCT82.GATE for all 12 parts (Java + independent C9) | PROVEN_COMPUTER_ASSISTED |
| necessity | no TARGET_SHAPED premise in every part; NTS premises needed by every part: SEL_B.P7, X10.P7, X_GAUGE.P7, X_TENSOR.P7 | PROVEN_COMPUTER_ASSISTED (as a statement about alternatives) |
| independence | every premise of every part is needed by that part (12/12) | PROVEN_COMPUTER_ASSISTED |
| irreducibility in G_min | A3 irreducible; MULT_F_3, EXT_SEDS3, X14, T-COLL, INT_* not expressible in the star grammar | BLOCKED_WITH_EXACT_REASON |
| endpoint | NTS + one part ⇒ S1–S11 (gate) | CONDITIONAL |

## P1/P7/P8/P9 transfer matrix (GATE)

| path | Author | All ext. | NTS | No ext. | NTS + A3 | D-STRAT (scoped) | NTS + τ-transport | NTS + Spin-Z4 |
|---|---|---|---|---|---|---|---|---|
| P1 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | BLOCKED |
| P7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | BLOCKED |
| P8 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | DERIVED | BLOCKED | BLOCKED |
| P9 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | DERIVED | BLOCKED | BLOCKED |

## P7 STRUCT82 mode matrix

| component | Author | All ext. | NTS | No ext. | NTS + A3 | D-STRAT (scoped) | NTS + τ-transport | NTS + Spin-Z4 |
|---|---|---|---|---|---|---|---|---|
| S1 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | BLOCKED |
| S2 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | BLOCKED |
| S3 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | BLOCKED |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | BLOCKED |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | BLOCKED |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | BLOCKED |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | BLOCKED |
| S8 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | BLOCKED | BLOCKED |
| S9 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | BLOCKED | BLOCKED |
| S10 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | BLOCKED | BLOCKED |
| S11 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | BLOCKED | BLOCKED |
| GATE | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | BLOCKED |
| S6_count | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | BLOCKED |
| S6_completeW | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | BLOCKED |
| S6_align | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | BLOCKED |

## Gate v16 → v17 delta

| quantity | v16 (S81) | v17 (S82) |
|---|---|---|
| nodes | 1364 | 1452 |
| edges | 3014 | 3260 |
| EXT premises | 90 | 94 |
| violations | 0 | 0 |
| v16 nodes with changed status | - | 0 |
| added nodes | - | 88 |
| removed nodes | - | 0 |
| new premises | - | CITED_GR_CLASS.P7, CURIE.P7, SPINZ4.P7, TAU_TRANSPORT.P7 |

## Verification

| check | status |
|---|---|
| official clean offline compile | clean offline, exit 0, 21.8 s |
| focused Maven (S82 + S71–S81 critical + coverage) | PASS 92/92 (failures 0, errors 0, skipped 0), exit 0, 261.7 s |
| independent Python (check_independent82) | PASS 11/11 (2.2 s) |
| verify_session82 (incl. mutations) | PASS 13/13 |
| full Maven suite | NOT_RUN_RESOURCE_LIMIT |
| CI | CI_NOT_RUN |

## Telemetry

| quantity | value |
|---|---|
| registered operations | 4324 (+14: curie-selector-82, dstrat-orbits-82, family-census-82, gate-antichain-82, mcdt-endpoint-82, premise-classes-82, root-grading-82, selector-grammar-82, spin-z4-anomaly-82, struct-gate-82, tau-pairing-82, tau-transport-82, theta-identify-82, typed-graph-82) |
| graph v17 | 1452 nodes / 3260 edges / 94 EXT / 0 violations |
| Session 82 graph nodes | 88 |
| verdicts | BLOCKED_WITH_EXACT_REASON 15, CONDITIONAL 25, NO_GO_SCOPED 8, PROVEN_AND_IMPLEMENTED 80, PROVEN_COMPUTER_ASSISTED 38, UNDERDETERMINED 4 |
| export runtime | dstrat-orbits-82 mode 5 ≈ 200–500 s, mode 14 ≈ 180 s; all other modes < 16 s |
| focused test | PASS 92/92 (failures 0, errors 0, skipped 0), exit 0, 261.7 s |

## Reproduction

```
source env (JDK 17, Maven 3.9.x, offline repository)
mvn -o -q -f groupimp/pom.xml clean compile
mvn -o -f groupimp/pom.xml test -Dtest='Session82CriticalDerivationTest,Session8*CriticalDerivationTest,Session7*CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest'
java -cp groupimp/target/classes:<log4j> mathematics.jordan.Session82Export docs/audit/evidence/session82/OPS_ROWS_S82.json
java -cp groupimp/target/classes:<log4j> mathematics.topology.Session82StructGate docs/audit/TASK5001_PLUS_TYPED_GRAPH.json
python3 tools/session82/check_independent82.py && python3 tools/session82/write_session82.py && python3 tools/session82/verify_session82.py
# or: sh tools/session82/reproduce82.sh
```

**Next: T5171 — enumerate the k = 5 special strata (nilpotent cone of the E8-Z/5 θ-group) natively, decide the remaining closure pairs, and give a multiplicity-capable grammar in which the S6 premises' irreducibility can be tested.**
