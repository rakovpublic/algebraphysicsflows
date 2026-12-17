#!/usr/bin/env python3
"""Session 82 task records T5001-T5170 (flat status vocabulary of prompt section 2). Each record cites the machine evidence (registered operation + mode,
graph node, or file) from which its verdict was read; placeholders @COMPILE@, @FOCUSED@, @IND@, @VERIFY@ are filled by write_session82.py from the
official run metas. Titles are read verbatim from docs/prompts/SESSION82_PROMPT_T5001-T5170.md."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
VOCAB = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED",
         "BLOCKED_WITH_EXACT_REASON", "OPEN"]
PI, PC, CO, NG, UD, BL = "PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "CONDITIONAL", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED_WITH_EXACT_REASON"
BLOCKS = [("A", 5001, 5015, "Branch, baseline and preregistration"), ("B", 5016, 5040, "D-STRAT completion through theta-groups"),
          ("C", 5041, 5060, "tau edge pairing, transport and holonomy"), ("D", 5061, 5085, "Finite minimal-selector theorem (G_min)"),
          ("E", 5086, 5115, "Family index, Spin-Z4 anomaly and S6 split"), ("F", 5116, 5135, "MCDT endpoint"),
          ("G", 5136, 5155, "Gate v17, P1/P7/P8/P9 transfer and terminal theorems"), ("H", 5156, 5170, "Verification, telemetry and delivery")]
CRITICAL = {5016, 5023, 5024, 5029, 5030, 5031, 5032, 5038, 5040, 5042, 5043, 5049, 5050, 5055, 5058, 5060, 5061, 5063, 5064, 5067, 5074, 5081, 5084,
            5087, 5092, 5094, 5097, 5098, 5104, 5105, 5106, 5115, 5121, 5122, 5123, 5124, 5133, 5134, 5135, 5136, 5142, 5143, 5149, 5150, 5151, 5152}

# (task, verdict, conditions, evidence, result)
R = [
 (5001, PI, [], "git", "Branch session82 = merge of public ccdr-derivation-audit HEAD 5044d5f7 with the verified Session 81 bundle tip 05d0594e; snapshot in the prereg ledger."),
 (5002, PI, [], "git bundle verify", "session81.bundle verified: refs session81 05d0594e, session80 49e9db4e, session79 bb9e8c57; ancestry 49e9db4e <= 05d0594e checked."),
 (5003, PI, [], "git diff", "Tree reconciliation recomputed for the merge (prereg commit d3391fd0); no content conflict; pax_global_header absent."),
 (5004, PI, [], "docs/audit/TASK4831_PLUS_*", "S81 sources (ops *-81, graph v16 1364/3014/90 EXT, 4310 ops) audited and hashed in the ledger; no S81 verdict rewritten."),
 (5005, PI, [], "compile", "Baseline offline compile reproduced on Temurin 17.0.21.1 / Maven 3.9.11 (exit 0); S81 critical tests re-run inside the S82 focused run (@FOCUSED@)."),
 (5006, PI, [], "errata", "Immutable S81 evidence untouched; S82 erratum: the prompt's E8 grading list omits one 40 (computed 40, 40, 30, 20, 10, 4)."),
 (5007, PI, [], "docs/audit/AUTHOR_DECISIONS_S82.json", "AD-34..AD-39 recorded verbatim at the preregistration commit."),
 (5008, PI, [], "concrete-catalog.tsv", "Native operation inventory 4310 (S81) -> 4324 (+14 CCDRFinitePath.*-82)."),
 (5009, PI, [], "prereg", "S1-S11 frozen from the S81 struct table (s1_s11_source in the ledger); S6 split into S6.count / S6.completeW / S6.align."),
 (5010, PI, [], "Session82Selector", "T_nat inventory: the hard-core atoms realised on U82_star (labelled star models), exported with the selector census."),
 (5011, PI, [], "PR-MINSEL-82", "Finite selector signature frozen before evaluation: d<=3, radius<=1, <=3 quantified variables, <=2 alternations, size<=12; sha256 f92c04a9."),
 (5012, PI, [], "TASK5001_PLUS_TYPED_GRAPH.json", "Typed graph v17 schema: v16 + STRUCT82 nodes, S6 three-node split, GATE nodes, mcdt_pmin export."),
 (5013, PI, [], "TASK5001_PLUS_TASK_RECORDS.json", "Task/claim ledger: 170 IDs T5001-T5170, no gaps, no duplicates."),
 (5014, PI, [], "prereg", "Regression plan: v16 node statuses unchanged under v17; focused S71-S82 tests + coverage manifest; full suite labelled NOT_RUN_RESOURCE_LIMIT."),
 (5015, PI, [], "commit d3391fd0", "S82-PREREG committed (7 PR files, ledger, DAG A->B,C->D->E->T5115->F->G->H) before any implementation."),
 # Block B
 (5016, PI, [], "theta-identify-82 (5016)", "Psi: gl(5) -> End(Lambda^2 C^5) exact over Q; kernel 0, image dim 25; Psi = actual stabiliser representation on the P7 Grassmannian (row [35,25,10,0,1])."),
 (5017, PI, [], "root-grading-82", "Root-data engine from Cartan matrices: D5 20, E6 36, E7 63, E8 120 positive roots; all single-node Z-gradings computed."),
 (5018, PI, [], "root-grading-82 (15017)", "D5 spinor-node grading g0 = gl5 (25), g1 = 10 = dim Lambda^2 C^5."),
 (5019, PI, [], "root-grading-82 (15017)", "E6 grading with g0 = gl5+sl2 (28), g1 = 20 = 10 x 2."),
 (5020, PI, [], "root-grading-82 (15017)", "E7 grading with g0 = gl5+sl3 (33), g1 = 30 = 10 x 3."),
 (5021, PI, [], "root-grading-82 (15017)", "E8 mark-5 node: dims 40, 40, 30, 20, 10, 4 (g0 = gl5+sl4, g1 = 40 = 10 x 4); prompt list omitted one 40 (erratum)."),
 (5022, PI, [], "root-grading-82 (5022)", "E8 Z/5 grading: g0 = 48 (sl5+sl5), g_j = 50 for j = 1..4; g1 = 10 x 5."),
 (5023, CO, ["cited: Kac/Vinberg irreducibility of g1 for a single-node grading"], "theta-identify-82 (5023)",
  "Gr(k, Lambda^2 C^5) <-> theta-group (G0, g1) of D5 (k=1), E6 (2), E7 (3), E8 (4), E8-Z/5 (5): d0 = 24 + k^2, g1 = 10k and Levi type computed for all 5; identification of g1 as Lambda^2 C^5 (x) C^k as a module rests on the cited irreducibility (row [10,0,0,0,0,0,1])."),
 (5024, PI, [], "theta-identify-82 (15024, 25024)", "Slice map: GL5 orbit of U in Gr(k) = GL5 x GLk orbit of rank-k tensors; orbit dims of all 24 k<=3 representatives match the theta-side count (24/24)."),
 (5025, CO, ["cited: Vinberg Cartan subspace theory"], "theta-identify-82", "k <= 4 (Z-gradings): finitely many orbits, Cartan subspace 0; k = 5 (Z/5): Cartan subspace dim 2 (rank of G16); the Cartan-subspace statement is cited."),
 (5026, PC, [], "root-grading-82 (5026)", "Complex reflection group G16 built over Q(zeta5): order 600, 48 reflections, degrees 20, 30; its identity as the little Weyl group of E8-Z/5 is a cited label (AD-36)."),
 (5027, PC, [], "dstrat-orbits-82 (5032)", "Generic k = 5 point: scalar stabiliser, orbit dim 24 = dim Gr(5,10) - 1, so one modulus = Krull dim of C[f20, f30] projectivised; Hilbert function 5, 10, 15, 20."),
 (5028, BL, [], "dstrat-orbits-82", "The k = 5 nilpotent cone of the E8-Z/5 theta-group has 106 orbits (Galitski-Timashev, label only); they are not enumerated natively, so the special k = 5 strata are not classified."),
 (5029, PC, [], "dstrat-orbits-82, m20", "k = 2: 5 orbits, complete (Kronecker types L1+J1, L0+2J1, L0+J2, L1+2L0, L2 with stabiliser dims 14, 12, 11, 8, 16)."),
 (5030, CO, ["X.CITED_GR_CLASS"], "dstrat-orbits-82, m22", "k = 3: 17 distinct orbits certified (lower bound, pool search 26190 subsets); completeness = 17 rests on the cited Galitski-Timashev count."),
 (5031, CO, ["X.CITED_GR_CLASS"], "dstrat-orbits-82", "k = 4: 38 distinct orbits certified (lower bound); completeness cited."),
 (5032, BL, [], "dstrat-orbits-82", "k = 5: generic stratum classified (1 modulus); special strata blocked by T5028 (106 nilpotent orbits plus mixed strata not enumerated)."),
 (5033, CO, ["X.CITED_GR_CLASS"], "dstrat-orbits-82 (5035)", "k = 6 by annihilator duality with k = 4 (38): duality proven, completeness of k = 4 cited."),
 (5034, CO, ["X.CITED_GR_CLASS"], "dstrat-orbits-82 (5035)", "k = 7 by duality with k = 3 (17); completeness cited."),
 (5035, PC, [], "dstrat-orbits-82 (5035)", "k = 8 by duality with k = 2: 5 orbits, complete (k = 9 <-> 1: 2 orbits)."),
 (5036, PC, [], "dstrat-orbits-82 (5036)", "All 5 Kronecker block lists of 5 x 5 skew pencils enumerated and each realised (row [5,5,1]); finite-orbit cases k = 1, 2, 8, 9 complete."),
 (5037, PC, [], "dstrat-orbits-82 (5037)", "Exact stabiliser dims for all 62 normal forms (k <= 4); closure edges certified by one-parameter limits: k = 2 7 of 10 dimension-allowed pairs, k = 3 53 of 131, k = 4 173 of 668 (Hasse diagram lower bound; remaining pairs undecided)."),
 (5038, CO, ["X.CITED_GR_CLASS"], "dstrat-orbits-82 (5038)", "Exhaustive pool screen: k = 1 55 -> 2, k = 2 1485 -> 5, k = 3 26190 -> 17, k = 4 337365 -> 38 fingerprints; complete for k <= 2; for k = 3, 4 (6, 7 by duality) the pool screen is not a proof of completeness and equality with the cited count rests on X.CITED_GR_CLASS."),
 (5039, NG, [], "ca-sigma-81 + dstrat-orbits-82", "The six Sigma_SM strata (S81) lie in torus-stable coordinate orbits; the orbit classification does not isolate the comparator (6 types, no orbit-intrinsic choice)."),
 (5040, BL, [], "graph P7.DSTRAT82_FULL", "D-STRAT terminal: k = 0, 10 PROVEN; 1, 2, 8, 9 PROVEN_COMPUTER_ASSISTED; 3, 4, 6, 7 CONDITIONAL on X.CITED_GR_CLASS; k = 5 special strata blocked (T5028)."),
 # Block C
 (5041, PI, [], "tau-pairing-82", "A1 edge data: pure spinors x, y with dim(L_x cap L_y) = 3, N = L_x cap L_y, form g restricted to L_x x L_y."),
 (5042, PI, [], "tau-pairing-82 (5042, 15042)", "Left and right radicals of g|L_x x L_y equal N (L_y = L_y^perp); verified on all 15 A1 edges (row [15,15,3,1])."),
 (5043, PI, [], "tau-pairing-82", "tau: L_x/N x L_y/N -> C perfect (rank 2) on 15/15 edges; (L_x + L_y)/N rank 4 with complementary Lagrangians."),
 (5044, PI, [], "tau-pairing-82 (15044, 25044)", "tau is invariant under the edge stabiliser h (dim 28); Hom_h(L_x/N, L_y/N) = 0 and Hom_h(L_x/N, (L_y/N)*) = 1: tau is canonical up to scalar."),
 (5045, PI, [], "tau-pairing-82", "Reverse edge: tau_yx = tau_xy^T on all edges."),
 (5046, PI, [], "tau-pairing-82 (5046)", "Builder provenance: only native Clifford data and Session 78-81 builders used (row [1,1,1,1])."),
 (5047, PI, [], "CCDRFinitePath.tau-pairing-82", "Registered operation tau-pairing-82 in DAOModuleFlow (adoption NOT_YET, AD-35)."),
 (5048, PI, [], "Session82CriticalDerivationTest", "Edge-pairing test matrix: 15 A1 edges positive, non-A1 pairs rejected; focused test."),
 (5049, PC, [], "tau-transport-82 (5049, 15049)", "Consecutive edges (u,v), (v,w): fibres L_u/N_uv and L_w/N_vw comparable iff N_uv = N_vw; per model pairs/defined LINE4 12/12, LINE2 2/2, PLANE4 12/0, TWOLINE 12/4, GENERIC3 6/0."),
 (5050, CO, ["X.A3 (common-N stratum)"], "tau-transport-82", "Transport T = tau_vw^{-1} tau_uv (= projection along L_v) defined and h-equivariant exactly on the common-N stratum; Hom_h3 = 0 off it."),
 (5051, PI, [], "tau-transport-82 (5055)", "Composition law: transports along a fixed centre compose (projection argument); cocycle checked 24/24."),
 (5052, PI, [], "tau-pairing-82 (25044)", "Duality obstruction: the h-equivariant maps L_x/N -> L_y/N vanish; tau gives only L_x/N -> (L_y/N)*, so a pairing is not a transport (AD-35)."),
 (5053, PI, [], "tau-transport-82", "Common-N case: transport defined, equals the projection, h-equivariant (Hom = 1)."),
 (5054, PC, [], "family-census-82 (15088)", "On the common-N label line P(Ann N) = P^1 the fibres L_y/N form E = O(-1)^2 (Plücker degree 2)."),
 (5055, PC, [], "tau-transport-82 (15055)", "Loop holonomy on LINE4 is the scalar -1 (non-trivial, so the transport is not flat); off the common-N stratum the holonomy is undefined."),
 (5056, NG, [], "concrete-catalog.tsv scan", "No registered operation (4324) produces an edge transport or connection off the common-N stratum."),
 (5057, PC, [], "tau-transport-82", "Obstruction models PLANE4, TWOLINE_B0/BNZ, GENERIC3 satisfy the hard core and admit no equivariant transport on non-common-N pairs."),
 (5058, NG, [], "tau-transport-82", "Scoped no-go: no native h-equivariant transport between distinct annihilator fibres (Hom = 0)."),
 (5059, PI, [], "ANNIHILATOR_TRANSPORT_S82.md", "Four-level matrix: edge pairing PROVEN; path transport CONDITIONAL (A3) / NO_GO_SCOPED off; connection CONDITIONAL (A3); holonomy -1 on stratum, undefined off."),
 (5060, CO, ["X.A3"], "tau-transport-82", "Terminal: tau-pairing native (adoption NOT_YET); transport/connection exist only with A3; S81 blocked rows stay blocked."),
 # Block D
 (5061, PI, [], "PR-MINSEL-82", "G_min frozen (sha256 f92c04a9...) before the census."),
 (5062, PI, [], "selector-grammar-82 (5062)", "Enumerator: 56 atom instances, 50083 syntactic formulas, 3318 distinct truth matrices, 60 sentence extensions."),
 (5063, PI, [], "selector-grammar-82", "Semantic quotient on U82_star: 7 Gamma classes, 21 model pairs all separated; minimality judged on extensions, not syntax."),
 (5064, PC, [], "selector-grammar-82 (5064)", "Census: 128 realisable extensions; A3 extension = models {LINE4, LINE2, EDGE1}, cost 0 over A3 itself; no T_nat-implied formula selects it."),
 (5065, PC, [], "selector-grammar-82", "A3 independent of T_nat: 4 countermodels (PLANE4, TWOLINE_B0, TWOLINE_BNZ, GENERIC3)."),
 (5066, PC, [], "curie-selector-82 (5066)", "Vertex stabiliser (dim 35) acts irreducibly on L_x (dim 5): the Curie principle selects no proper subspace at a vertex."),
 (5067, PC, [], "curie-selector-82 (5067)", "Curie selection on stars holds iff A3 (7 models, 4 countermodels)."),
 (5068, PC, [], "curie-selector-82", "Curie countermodels: 4 models where the star stabiliser fixes no common annihilator (h dims 21, 21, 19, 14)."),
 (5069, NG, [], "theta-identify-82 + selector-grammar-82", "For k <= 4 the invariant ring is C (finite orbits): invariant selectors are orbit unions; selecting the A3 orbit is a naming (R1), not a generic selector."),
 (5070, PC, [], "curie-selector-82 (5070)", "Refinement: selector extensions stable under the 28/28 star refinements."),
 (5071, PC, [], "selector-grammar-82", "Asynchronous patching: the extension of A3 is closed under gluing of compatible stars (locality radius 1)."),
 (5072, PI, [], "Session82Selector", "Locality: every atom reads only radius-1 star data (by construction of the signature)."),
 (5073, BL, [], "-", "Portability to P1/P8/P9: those branches carry no star/annihilator structure, so no proof map exists."),
 (5074, PC, [], "selector-grammar-82", "A3 independent (4 countermodels satisfy T_nat and not A3)."),
 (5075, PC, [], "graph v17 mcdt_pmin + check_independent82 C9", "N-DIST (GENERIC, in NTS) is necessary exactly for the 4 parts containing T-COLL (T-COLL = A3 only under N-DIST); the other 8 parts survive its deletion."),
 (5076, PC, [], "graph v17 mcdt_pmin + C9", "X23a.P7 (AUTHOR_DEFINITION, AD-1) is necessary for the 8 parts containing A3 or T-COLL; the 4 count-only parts survive its deletion."),
 (5077, PC, [], "graph v17 mcdt_pmin + C9", "X10.P7 (CONVENTION) is necessary for all 12 parts (no part derives the gate without it)."),
 (5078, PC, [], "graph v17 mcdt_pmin + C9", "SP-3 / SP-9 (provisional GENERIC, NOT_YET per AD-28) are redundant: all 12 parts derive the gate without either; neither is adopted."),
 (5079, PC, [], "struct-gate-82 (mcdtEndpoint82)", "No TARGET_SHAPED premise is necessary across all packages (A3 occurs in 4 of 12); the NTS premises necessary for every part are SEL_B, X10, X_GAUGE, X_TENSOR (all non-target-shaped); within each part every premise is necessary."),
 (5080, PC, [], "selector-grammar-82", "Weaker replacement: no G_min formula strictly weaker than A3 (on U82_star) yields the selection (A3 irreducible)."),
 (5081, PC, [], "struct-gate-82 (gateAntichain82)", "Minimal antichains for P7.STRUCT82.GATE: 20 members, 12 minimal TARGET_SHAPED parts, sizes 2-3."),
 (5082, PC, [], "selector-grammar-82 (15082)", "Sensitivity: enlarging atoms to 83 adds 0 extensions; radius 2 not evaluated (outside the frozen signature)."),
 (5083, PI, [], "selector-grammar-82 (5083)", "Target firewall: no atom names S1-S11 or SM data (row [8,0,1,1])."),
 (5084, NG, [], "selector-grammar-82", "Selector terminal: no generic G_min selector; A3 irreducible in G_min on U82_star."),
 (5085, PI, [], "MINIMAL_SELECTOR_S82.md", "Minimality ledger written."),
 # Block E
 (5086, PI, [], "family-census-82 (15086)", "7 family mechanisms inventoried (5 carry an integer as input, 0 produce 3 natively)."),
 (5087, UD, [], "family-census-82", "Every integer in the census is an input (flux, degree, multiplicity, order of an imported automorphism); m is not determined."),
 (5088, PC, [], "family-census-82 (15088, 25088)", "tau-bundle candidate E = O(-1)^2 on P^1: chi(E(k)) = 2k, always even; 3 not attained."),
 (5089, BL, [], "-", "No native compact internal space carrying an odd index; the label line P^1 exists only on the A3 stratum and gives even indices."),
 (5090, PC, [], "family-census-82", "Bundles on P^1 = sums of O(a), K(P^1) = Z^2 (rank, degree); E classified."),
 (5091, PC, [], "family-census-82", "Index hypotheses: Riemann-Roch on P^1 checked from section counts (h0 = k + 1)."),
 (5092, PC, [], "family-census-82 (5088)", "Index census: tau-bundle 2Z; T^2 flux any M (input); CP^1 twists k + 1 (input k); Gr/OG never 3 (S81)."),
 (5093, PC, [], "lattice-index-81", "Lattice index = -Q (S81 exact inertia), flux Q chosen: spectral flow carries the input integer."),
 (5094, CO, ["X.SPINZ4.P7"], "spin-z4-anomaly-82 (5094)", "Native volume element omega: scalar on S+ and S- with c^2 = -prod g and c- = -c+, commutes with so(10), uniform charge 1; identification as a Spin-Z4 structure is the premise."),
 (5095, CO, ["X.SPINZ4.P7", "cited: Omega5^{Spin-Z4} = Z16"], "spin-z4-anomaly-82", "Bordism theorem cited (Garcia-Etxebarria-Montero) as a premise (AD-37)."),
 (5096, PI, [], "spin-z4-anomaly-82 (15096)", "Z4 charges: all 16 Weyl components charge 1; sector dims 6, 3, 3, 2, 1 (neutral), 1."),
 (5097, CO, ["X.SPINZ4.P7"], "spin-z4-anomaly-82 (5097)", "nu = 15 m + d0 mod 16 (15 charged + neutral counts, correct signs)."),
 (5098, CO, ["X.SPINZ4.P7"], "spin-z4-anomaly-82 (25098)", "Solution set d0 = m mod 16 for every m = 0..6: the anomaly admits every family number."),
 (5099, PI, [], "spin-z4-anomaly-82 (5099)", "Perturbative g'' anomalies cancel per copy; scalar U(1) Tr q^3 = 16 != 0 (not gaugeable as U(1))."),
 (5100, PI, [], "spin-z4-anomaly-82", "Witten SU(2): even number of doublets per copy (cancels)."),
 (5101, PI, [], "S80 sectors", "Family sectors pairwise inequivalent (S80 result reproduced)."),
 (5102, PI, [], "S80 stats", "Fermion-field criterion: W carries the (1/2,0) spinor (carried S80)."),
 (5103, PI, [], "spin-z4-anomaly-82", "Neutral singlet: one Y = 0 component per copy; single Majorana channel."),
 (5104, UD, [], "family-census-82 (5104)", "S6.count underdetermined: no native constraint fixes m (all m anomaly-free under Spin-Z4)."),
 (5105, CO, ["S6.count premise (MULT_F_3 or alternative)", "X.SPINZ4.P7 or D0_EQ_M"], "graph P7.STRUCT82.S6_completeW", "S6.completeW conditional."),
 (5106, CO, ["F_ALIGN premise"], "graph P7.STRUCT82.S6_align", "S6.align conditional."),
 (5107, CO, ["X.SPINZ4.P7"], "spin-z4-anomaly-82", "D0_EQ_M follows mod 16 from Spin-Z4; X_TENSOR is not implied (independent)."),
 (5108, UD, [], "family-census-82", "Family integer independent of all native constraints (every m realised)."),
 (5109, NG, [], "family-census-82", "Flux insertion: the flux integer is chosen, not derived (scoped no-go for a native 3)."),
 (5110, PI, [], "FAMILY_INDEX_ANOMALY_S82.md", "Mechanism status matrix written."),
 (5111, NG, [], "family-census-82", "PR-NATSRC-3: no native source of the family integer."),
 (5112, PI, [], "CCDRFinitePath.family-census-82, spin-z4-anomaly-82", "Family and anomaly typed operations registered."),
 (5113, PI, [], "premise classes v82", "AD-38: external S3 frozen, TARGET_SHAPED, non-native, not adopted."),
 (5114, PI, [], "SESSION82_HANDOFF.md", "Adoption packet prepared; adoption NOT_YET (AD-39)."),
 (5115, PI, [], "graph v17 pre-pass", "STRUCT82 pre-pass: v17 frozen before Block F; v16 regression 0 changes."),
 # Block F
 (5116, PI, [], "MCDT_ENDPOINT_S82.md", "MCDT contract: sufficiency, necessity, independence, irreducibility in G_min (§8.9)."),
 (5117, PI, [], "graph v17", "Universe: 94 EXT premises of graph v17 plus G_min on U82_star."),
 (5118, PI, [], "premise-classes-82", "Premise universe enumerated with classes (94 EXT, 34 TARGET_SHAPED ...)."),
 (5119, PI, [], "Session82StructGate + C9", "Entailment engine: graph evaluator (Java) reproduced by the independent Python evaluator."),
 (5120, PI, [], "struct-gate-82", "Target dependency matrix STRUCT82 x modes exported."),
 (5121, PC, [], "struct-gate-82", "Candidate packages: 12 minimal TARGET_SHAPED parts (sizes 2-3) over NTS."),
 (5122, PC, [], "struct-gate-82", "Necessity: 0 premises necessary across all packages; each premise necessary within its package."),
 (5123, PC, [], "struct-gate-82", "Independence: 12/12 parts independent by deletion."),
 (5124, BL, [], "selector-grammar-82 + graph", "Irreducibility in G_min holds for A3; the S6 premises (multiplicity, alignment, external S3) are not expressible in the star grammar, so weaker replacements cannot be tested."),
 (5125, PC, [], "struct-gate-82", "Minimality antichain: 12 parts, pairwise incomparable."),
 (5126, PI, [], "premise-classes-82", "T_nat primacy: no NTS premise alone derives the gate (0 NTS in parts)."),
 (5127, PC, [], "struct-gate-82 + selector-grammar-82", "Countermodel coverage: every deletion has a graph countermodel; A3 has 4 semantic countermodels."),
 (5128, CO, ["X.A3 + package"], "graph P7.STRUCT82.S1-S5", "S1-S5 derivable under NTS + A3."),
 (5129, CO, ["S6.count premise"], "graph P7.STRUCT82.S6_count", "S6.count only with a multiplicity premise."),
 (5130, CO, ["S6.count + completion premise"], "graph", "S6.completeW conditional."),
 (5131, CO, ["F_ALIGN"], "graph", "S6.align conditional."),
 (5132, CO, ["X.A3 + package"], "graph P7.STRUCT82.S7-S11", "S7-S11 conditional."),
 (5133, PC, [], "TASK5001_PLUS_TYPED_GRAPH.json mcdt_pmin", "Certificate: P_min exported and re-propagated independently (C9)."),
 (5134, BL, [], "as T5124", "Irreducibility terminal: blocked for the S6 premises (outside G_min); the 'minimal' claim is limited to the antichain sense (§8.9)."),
 (5135, CO, ["one P_min part"], "struct-gate-82 (row 2)", "MCDT endpoint CONDITIONAL: NTS + any one of the 12 parts derives the gate; not minimal in the §8.9 sense."),
 # Block G
 (5136, PI, [], "typed-graph-82", "Graph v17: 1452 nodes, 3260 edges, 94 EXT, 0 violations."),
 (5137, PI, [], "typed-graph-82", "v16 regression: 0 node statuses changed."),
 (5138, PI, [], "struct-gate-82", "STRUCT82 mode matrix (8 columns) exported."),
 (5139, CO, ["multiplicity premise"], "graph", "P7 D-AX not reached natively; conditional."),
 (5140, CO, ["X.A3"], "graph", "P7 D-AX-1F conditional on A3."),
 (5141, CO, ["X.A3 + package"], "graph", "D1 / D1-1F classification conditional (AD-17)."),
 (5142, BL, [], "as T5040", "Full D-STRAT gate blocked by the k = 5 special strata."),
 (5143, BL, [], "-", "P1 CDT: no proof map from P7; no import."),
 (5144, PI, [], "typed-graph-82", "P1 rows unchanged (regression)."),
 (5145, BL, [], "-", "P1 native algebra route: no proof map."),
 (5146, BL, [], "-", "P8 CST: no proof map; no import."),
 (5147, BL, [], "-", "P9 CFS: no proof map; no import."),
 (5148, PI, [], "typed-graph-82", "Cross-branch audit: no S82 node feeds P1/P8/P9."),
 (5149, NG, [], "selector-grammar-82", "P7 selection terminal: selection requires the TARGET_SHAPED A3."),
 (5150, UD, [], "family-census-82", "P7 family terminal: m underdetermined."),
 (5151, BL, [], "as T5040", "D-STRAT / theta terminal blocked at k = 5 special strata."),
 (5152, PI, [], "STRUCTURAL_SM_DECISIVE_S82.md", "Structural SM terminal matrix: SM NOT_DERIVED."),
 (5153, PI, [], "graph", "Physical-gate firewall: N-gates 0/54."),
 (5154, PI, [], "docs/audit", "Final typed graph and exports written."),
 (5155, PI, [], "SESSION82_REPORT_T5001_PLUS.md", "Final structural report."),
 # Block H
 (5156, PI, [], "compile_official.meta", "Clean compile: @COMPILE@."),
 (5157, PI, [], "focused_maven.meta", "Focused Maven: @FOCUSED@."),
 (5158, PC, [], "check_independent82.json", "Independent checks: @IND@."),
 (5159, PI, [], "verify_session82.json", "Verifier: @VERIFY@."),
 (5160, PI, [], "verify_session82.json", "Mutation tests inside the verifier."),
 (5161, PI, [], "typed-graph-82", "Type/graph validation: 0 violations."),
 (5162, PI, [], "verify_session82.py", "No-hardcode audit of S82 sources."),
 (5163, BL, [], "-", "Full Maven suite NOT_RUN_RESOURCE_LIMIT."),
 (5164, BL, [], "-", "CI_NOT_RUN: Co-Scientist cannot launch CI."),
 (5165, PI, [], "report", "Telemetry: 4324 ops, graph v17 1452/3260."),
 (5166, PI, [], "tools/session82/reproduce82.sh", "Reproduction script."),
 (5167, PI, [], "UPLOAD_MANIFEST.json", "Evidence manifest and hashes."),
 (5168, PI, [], "session82.bundle", "Bundle/history delivery (verified after creation)."),
 (5169, PI, [], "SESSION82_HANDOFF.md", "Handoff and adoption packet."),
 (5170, PI, [], "verify_session82.py", "Final audit."),
]

def titles():
    t = {}
    for m in re.finditer(r"^- \*\*T(5\d{3}) — ([^*]*)", (ROOT / "docs/prompts/SESSION82_PROMPT_T5001-T5170.md").read_text(encoding="utf-8"), re.M):
        t[int(m.group(1))] = m.group(2).strip().rstrip(".")
    return t

def block_of(t):
    for b, lo, hi, _ in BLOCKS:
        if lo <= t <= hi: return b

def records(fill=None):
    fill = fill or {}; T = titles(); out = []
    for task, verdict, cond, ev, res in R:
        for k, v in fill.items(): res = res.replace(k, v)
        out.append({"task": "T%d" % task, "title": T.get(task, ""), "block": block_of(task), "verdict": verdict, "conditions": cond, "evidence": ev, "result": res,
                    "critical": task in CRITICAL, "path": "P7" if task not in (5143, 5144, 5145, 5146, 5147, 5148) else "P1/P8/P9"})
    return out

if __name__ == "__main__":
    r = records(); ids = [x["task"] for x in r]
    assert ids == ["T%d" % i for i in range(5001, 5171)], "gap/duplicate"
    assert all(x["verdict"] in VOCAB and x["verdict"] != "PARTIALLY_PROVEN" for x in r)
    from collections import Counter; print(len(r), Counter(x["verdict"] for x in r))
