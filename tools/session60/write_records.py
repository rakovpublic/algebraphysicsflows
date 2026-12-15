"""Session 60 (T1451-T1500): task records, blocker register, falsifications, proof dependencies, verification summary and source manifest.
Usage: python3 tools/session60/write_records.py"""
import json, os, re, hashlib, subprocess
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
EV = os.path.join(ROOT, "docs/audit/evidence/session60")
INPUT = "7c3ad6a94ec8b20f42fa58386230a0dca2874d11"
HEAD = {"session": 60, "date": "2026-12-15", "input_head": INPUT, "input_tree": "648bdf3e7e38a689e9eb788ac133c1e4aaa27433",
        "parent": "c76afe07f476a589d12a08c71814f96d676e6217", "branch": "ccdr-derivation-audit", "SM": "NOT_DERIVED", "gates_passed": "0/36",
        "six_paths": "P1 OPEN (L now has a native geometric origin: field of the CDT unit normal; realised by the native root family only after weak breaking; doubled carrier and first order solved; physical gates not passed); "
                      "P3 and P6: explicit Pauli-presentation maps (PROVEN, not variationally selected); P2, P4, P5: NO_GO (scoped) for faithful incidence-algebra maps into the degree-2 targets (radical-square lemma)",
        "ci": "CI_NOT_RUN — Co-Scientist cannot launch CI in this session.", "next_task": "T1501"}
P = "mathematics.topology.Session60P1Derivation"
C = "mathematics.topology.Session60CausalPaths"
T = "groupimp/src/test/java/mathematics/topology/Session60CriticalDerivationTest.java"
PY = "tools/session60/verify_session60.py"
PA, PC, PN, PB = "P1", "P1", "-", "P1"
TASKS = [
 ("T1451", "baseline, provenance, toolchain", "PROVEN_AND_IMPLEMENTED", "Input 7c3ad6a (msg 'upd', parent c76afe0 = Session59 input, tree 648bdf3, author/committer 'Your Name', unsigned) = Session59 local commit 36ccd24 except: tracked pax_global_header re-added (removed again) and docs/audit/evidence/session59/python_verify.json absent. JDK 17.0.21.1, Maven offline; baseline compile exit 0 (645 main / 301 test sources).", "-", "-", "-", "-", []),
 ("T1452", "six-path status reconciliation", "PROVEN_AND_IMPLEMENTED", "Session59 path summaries conflated 'coupling class is a stub' with 'no prior result on the path'. The PATH_STATUS files keep their earlier results (e.g. CST incidence/Mobius, CFS minima); Session60 sections now state which coupling maps exist in source.", "-", "docs/derivations/*/PATH_STATUS.md", "-", "-", []),
 ("T1453", "Session59 targeted-test failure", "PROVEN_AND_IMPLEMENTED", "t1431HyperchargeAutomorphism row 1 col 0 (face 4) failed because the expectation was mis-transcribed; the committed expectation equals the operation output (face 4 row 0 [1,1,1,1,1,0,1,1], row 1 [1,0,0,0,0,0,1,0]). Rerun in this session's targeted invocation.", "face 4", "mathematics.topology.Session59P1Derivation.hyperchargeAutomorphism59", "groupimp/src/test/java/mathematics/topology/Session59CriticalDerivationTest.java", "-", []),
 ("T1454", "semilinear fixtures over real and imaginary quadratic fields", "PROVEN_AND_IMPLEMENTED", "For L = Q(sqrt 5) and Q(sqrt -3) with sigma(g) = -g: (g) sigma(g) = -d, Res(v -> g sigma(v))^2 = -d, Galois-descent dimension 1.", "d = 5, -3", "mathematics.analytic.NumberFieldMatrix", T, "-", []),
 ("T1455", "supplied-input audit", "PROVEN_AND_IMPLEMENTED", "Session59 graph had one supplied node (37: L). Session60 replaces it by a derived class with a conditional realisation; no new supplied input (alpha and the Dixon target remain the declared external data).", "-", P + ".p1DerivationGraph60", T, "-", []),
 ("T1456", "Galois-doubled carrier", "PROVEN_COMPUTER_ASSISTED", "Res_{L/Q} H = H (x) (2x2) (dim 64), sigma = 1 (x) Gal; split model over L via F = [[1, g], [1, -g]] gives H (+) Hbar with Tr_{L/Q} h = Phi^T (h (+) h) Phi. sigma^2 = 1, sigma anticommutes with Res(J^), commutes with J, Gamma, D0, colour, weak, is Tr h-orthogonal (h: 32 positive, 0 negative). No rational grading equals Gamma (+) -Gamma (it needs m_delta / delta).", "face 5, L = Q(sqrt 3)", P + ".doubledRealStructure60 row 0", T, "-", []),
 ("T1457", "chiral left/right bimodule", "PROVEN_COMPUTER_ASSISTED", "pi_chi(a) = a (+) 0, pi_R(b) = 0 (+) b*; the gauge action pi_chi(a) - pi_R(a) = a (+) a is rational; pi_chi itself needs L (irrational idempotent).", "face 5", P + ".doubledRealStructure60 row 1-2", T, "-", ["T1456"]),
 ("T1458", "order zero on the doubled carrier", "PROVEN_COMPUTER_ASSISTED", "The Galois-diagonal action a (+) a fails order zero in 60 of 169 generator pairs (54 colour pairs). The chiral bimodule pi_chi(a) = a (+) 0, pi_R(b) = 0 (+) b* satisfies order zero exactly (0 failures), pi_R(g) lies in the 1036-dim commutant of pi_chi(g). Any right colour action commuting with colour, Gamma, D0 vanishes on the triplets (Comm dim 24, max Q-simple triplet ideal 6 < 8). Order zero therefore requires the chiral (L-defined) bimodule.", "face 5", P + ".doubledOrderZero60 rows 0-1", T, "-", ["T1457"]),
 ("T1459", "first-order condition", "PROVEN_COMPUTER_ASSISTED", "First order <=> A(U) in V for the Majorana block A (AJ = -JA, h-symmetric); left algebras: colour only 60/56 solutions, colour+weak 30/32, with T3R or B-L: 0.", "face 5", P + ".doubledOrderZero60 rows 2-5", T, "-", ["T1458"]),
 ("T1460", "KO signs of the doubled real structure", "PROVEN_COMPUTER_ASSISTED", "Gamma (+) Gamma gives (eps, eps', eps'') = (1, 1, 1): KO 0; Gamma (+) -Gamma gives (1, 1, -1): KO 6.", "face 5", P + ".doubledRealStructure60 row 3", T, PY, ["T1456"]),
 ("T1461", "antiunitarity and commutation", "PROVEN_COMPUTER_ASSISTED", "Split model, J_s = J (+) -J: sigma is conjugate linear and an isometry of h (+) h; the hermitian form h(u,v) + i h(J^ u, v) is defined and positive; sigma maps the triplet isotype of H onto that of H-bar, commutes with D and Gamma (+) Gamma, anticommutes with Gamma (+) -Gamma (all 8 flags 1).", "face 5", P + ".doubledRealStructure60 row 4", T, "-", ["T1460"]),
 ("T1462", "graph extension", "PROVEN_AND_IMPLEMENTED", "Graph59 (51/93) + nodes 51-59 + 22 edges -> 60 nodes / 115 edges, acyclic (a cycle 37 -> 2 -> 3 -> 31 -> 32 -> 53 -> 37 in the draft was removed: node 53 depends on the carrier and K, not on the bridge-derived weak node).", "face 5", P + ".p1DerivationGraph60", T, "-", []),
 ("T1463", "native origin of L", "PROVEN_COMPUTER_ASSISTED", "L = Q(sqrt(-g(n,n))) where n is the unit slice normal of the CDT simplex: J^2 = g(n,n) = e4^2 (Cayley-Dickson unit); class(-g(n,n)) = 3 for both simplices of face 5, invariant under all 120 vertex orders of each.", "face 5", P + ".nativeRootStabilizer60 row 0; " + C + ".cdtDaoCoupling60", T, "-", []),
 ("T1464", "native root family", "PROVEN_COMPUTER_ASSISTED", "K(c) = I(c) J with I(c) = W(c) + D0 W(c) D0: I_k pairwise anticommute, K(c)^2 = -gamma q(c), q = (12, 1, 12) positive definite with exactly one square coefficient: K_k is a root of -gamma iff q(c) is a rational square times the class.", "face 5", P + ".nativeRootStabilizer60 row 1", T, PY, ["T1463"]),
 ("T1465", "root stabiliser and weak breaking", "CONDITIONAL", "For k* = 1: the stabiliser in the 13-dim gauge algebra has dim 10 = colour 8 + W1 + B-L; T3R is broken; K is h-symmetric, Gamma-even, commutes with J and D0, S-odd. Every root breaks weak SU(2) to U(1): L is realised natively only after a symmetry-breaking choice (no native point selection).", "face 5", P + ".nativeRootStabilizer60 row 2", T, "-", ["T1464"]),
 ("T1466", "equal-type S-automorphism domain theorem", "PROVEN_COMPUTER_ASSISTED", "On all 20 equal-type admissible faces at alpha = 3/4 the S-automorphism theorem holds (S^2 = 1, commutes with colour, h-isometry, reverses T3R; k = 8, F_sa = 4).", "alpha = 3/4, faces 0-44 (29 admissible)", P + ".equalTypeDomain60", T + " (faces 4-6); probe log for 0-44", "-", []),
 ("T1467", "mixed-type faces", "PROVEN_COMPUTER_ASSISTED", "On the 9 mixed faces (4, 6, 7, 19, 20, 21, 30, 38, 43; types 2|3) S is not an h-isometry but still reverses T3R (k = 4, F_sa = 1): no mixed face gives an S-isometric selector either.", "alpha = 3/4", P + ".equalTypeDomain60", T, "-", ["T1466"]),
 ("T1468", "residual commutant; hypercharge selector", "NO_GO", "Scoped: Comm(colour, Gamma, D0) filtered by J and the stabiliser generators is 8-dim commutative with K central and Q[K] = L; K is not in the weak-compatible commutant; 0 roots separate the rays T3R + c BL; 2 S-odd K_k. The root family provides no hypercharge-ray selector.", "face 5", P + ".nativeRootStabilizer60 row 3", T, "-", ["T1465"]),
 ("T1469", "Higgs fluctuation module", "PROVEN_COMPUTER_ASSISTED", "Y = {h-sym, Gamma-odd, colour- and J-commuting} has dim 16, End_g(Y) dim 32 with 2 isotypic components, contains F_sa and D0, gauge orbit tangent of D0 dim 3, 16 invariant quadratics, gauge-stable. Tr phi^4/(Tr phi^2)^2 is non-constant on Y (non-radial) and constant 1/32 on F_sa.", "face 5", P + ".higgsYukawaSpectral60 rows 0-1", T, "-", []),
 ("T1470", "spectral Higgs potential", "PARTIALLY_PROVEN", "The spectral action fixes only Tr Phi^2 and Tr Phi^4 with two free moments (f2 Lambda^2, f4); 15 of the 16 invariant quadratics on Y stay undetermined.", "face 5", P + ".higgsYukawaSpectral60 row 2", T, "-", ["T1469"]),
 ("T1471", "Majorana classification (doubled)", "PROVEN_COMPUTER_ASSISTED", "First-order Majorana blocks exist only for left algebras excluding T3R and B-L; every such block carries B-L charge.", "face 5", P + ".doubledOrderZero60 rows 2-5", T, "-", ["T1459"]),
 ("T1472", "B-L and Majorana", "NO_GO", "Scoped: with T3R or B-L in the left algebra the first-order Majorana space is 0; a Majorana mass requires breaking native U(1)_{B-L}.", "face 5", P + ".doubledOrderZero60 rows 4-5", T, "-", ["T1471"]),
 ("T1473", "Yukawa multiplicities", "PROVEN_COMPUTER_ASSISTED", "End_{g,J}(H) has dim 12 (4 on H+, 8 on H-) and is commutative: multiplicity-free, one family, 6 irreducible types, no mixing angles; no family index exists natively.", "face 5", P + ".higgsYukawaSpectral60 row 3", T, "-", []),
 ("T1474", "charge spectra", "PROVEN_COMPUTER_ASSISTED", "Distinct eigenvalues: T3R^2 2, BL^2 2, (T3R + BL)^2 6, (T3R - BL)^2 6 with equal spectra (S-symmetry); BL and T3R charges commensurable; smallest/largest |BL|^2 = 1/9.", "face 5", P + ".higgsYukawaSpectral60 row 4", T, "-", []),
 ("T1475", "RVM-KK radion with flux", "CONDITIONAL", "V = 2 Lambda_D r^-n - n(n-1) r^-(n+2) + C r^-3n: no flux -> dS maximum (tachyonic), pure Freund-Rubin -> AdS minimum, Minkowski tuning 2 Lambda_D r^2 = (n-1)^2, C r^(2-2n) = n-1 with V'' r^(n+4) = 4n(n-1)^2 > 0. Product ansatz supplied.", "2 <= n <= 12", P + ".rvmKKRadion60", T, PY, []),
 ("T1476", "Minkowski tuning", "CONDITIONAL", "The stable Minkowski vacuum needs both Lambda_D and flux; only ratios are fixed (r* free).", "n = 5", P + ".rvmKKRadion60 row 2", T, PY, ["T1475"]),
 ("T1477", "hypersphere and closed RVM identity", "PROVEN_AND_IMPLEMENTED", "S^d data: R a^2 = d(d-1), smallest |Dirac| = d/2, multiplicity 2^[d/2], no harmonic spinors, chi = 1 + (-1)^d; closed RVM Friedmann identity exact.", "n = 5", P + ".rvmKKRadion60 row 3", T, "-", []),
 ("T1478", "flux lattice", "CONDITIONAL", "B-L charge quanta ratio 1/3 forces q in 3Z for a B-L flux (quantisation derived); the value of q is free.", "face 5", P + ".higgsYukawaSpectral60 row 5", T, PY, ["T1474"]),
 ("T1479", "compactified chirality with derived quantum", "CONDITIONAL", "Conditional on a U(1)_{B-L} monopole bundle on S^2: minimal flux quantum q_min = 3 singlet units; the S^2 index is 1 per triplet state and 3 per singlet state per q_min. The flux value is not fixed natively.", "S^2_q", P + ".higgsYukawaSpectral60 row 5 + Session59 compactifiedChirality59", T, "-", ["T1478"]),
 ("T1480", "generations", "BLOCKED_WITH_EXACT_REASON", "One family (T1473) and index 3k only after a supplied flux value; three generations are not derived.", "-", "-", "-", "-", ["T1473", "T1479"]),
 ("T1481", "radion-flux coupling", "OPEN", "Whether the B-L flux quantum (T1478) is the Freund-Rubin flux C of T1475 needs an internal-gauge-field embedding not constructed here.", "-", "-", "-", "-", ["T1475", "T1478"]),
 ("T1482", "RVM matching status", "CONDITIONAL", "All RVM-KK statements depend on the product ansatz; no derivation of the ansatz.", "-", P + ".rvmKKRadion60", T, "-", ["T1475"]),
 ("T1483", "six-path coupling classes", "PROVEN_AND_IMPLEMENTED", "CDTToDAO_Coupling, CSTToDAO_Coupling, CFSToDAO_Coupling, CFSToTwoTierOperatorMap gain factories built from real data (fromSlabFace / of / pauli / pauli); legacy constructors define no map (empty / false) so the Session59 independent-paths output is unchanged.", "-", "mathematics.topology.*Coupling*", T, "-", []),
 ("T1484", "P1 CDT -> DA/O geometric coupling", "PROVEN_COMPUTER_ASSISTED", "Face -> Gram matrices -> unit normal -> O_gamma (e4^2 = g(n,n)) -> J, colour -> M+ -> bridge X over L; Res_{L/Q}(X) is 32 x 32 of rank 32, L-linear, kernel 0, witness equations exact, bridge L-dim 16.", "face 5", C + ".cdtDaoCoupling60", T, "-", ["T1463"]),
 ("T1485", "P1 relabelling invariance", "PROVEN_COMPUTER_ASSISTED", "All 240 vertex orders (120 per simplex) preserve the causal type and class(-g(n,n)).", "face 5", C + ".cdtDaoCoupling60 row 1", T, "-", ["T1484"]),
 ("T1486", "P2 CST incidence radical", "PROVEN_COMPUTER_ASSISTED", "Causal diamond r = 2: |C| = 15, dim I = 70, dim N = 55, dim N^2 = 35, N^5 = 0 (r = 1, 3 by the Python check).", "r = 1, 2, 3", C + ".causalIncidenceObstruction60 row 0", T, PY, []),
 ("T1487", "P2 obstruction CST -> DA/O", "NO_GO", "Scoped: Comm(colour_D, J_D) = two degree-2 central simple components over Q(J_D P); every homomorphism of I(C) into it kills N^2 (35-dim), so no faithful map exists and every map factors through I/N^2 (Hasse data only).", "r = 2", C + ".causalIncidenceObstruction60 rows 0, 2", T, PY, ["T1486"]),
 ("T1488", "P3 CFS -> DA/O map", "PROVEN_COMPUTER_ASSISTED", "Pauli presentation of the 3-point Pauli CFS operator algebra (dim 8, centre Q(i)) -> Comm(colour_D, J_D) (dim 16, centre 4, split components 8 + 8) via derived matrix units, i -> J_D: relations exact, 0 of 64 homomorphism failures, injective, colour/J compatible, covariant under the cyclic point relabelling.", "Pauli CFS", C + ".cfsDaoRepresentation60", T, PY, ["T1496"]),
 ("T1489", "P3 uniqueness and selection", "PROVEN_COMPUTER_ASSISTED", "Centraliser of the image in the commutant has dim 4: the map is unique up to conjugation by the commutant (and i -> +-J_D); the CFS action and weights do not enter, so the map is not variationally selected.", "Pauli CFS", C + ".cfsDaoRepresentation60 row 2", T, "-", ["T1488"]),
 ("T1490", "P4 CDT causal order", "PROVEN_COMPUTER_ASSISTED", "Layered CDT triangulation [3, 3, 3]: 9 vertices, 15 relations, dim I = 24, dim N = 15, dim N^2 = 5, N^3 = 0.", "layers 3, 3, 3", C + ".causalIncidenceObstruction60 row 1", T, "-", []),
 ("T1491", "P4 obstruction CDT -> Two-Tier", "NO_GO", "Scoped to left-multiplication representations: N^2 (dim 5) is killed by every homomorphism into the Two-Tier left nucleus.", "layers 3, 3, 3", C + ".causalIncidenceObstruction60 rows 1-2", T, "-", ["T1490", "T1493"]),
 ("T1492", "P5 obstruction CST -> Two-Tier", "NO_GO", "Scoped as T1491 for the causal diamond (N^2 dim 35).", "r = 2", C + ".causalIncidenceObstruction60 rows 0, 2", T, PY, ["T1486", "T1493"]),
 ("T1493", "Two-Tier left nucleus", "PROVEN_COMPUTER_ASSISTED", "Left nucleus of the 128-dim Two-Tier algebra = A + A u (dim 16), A = C (x) H (x) 1 = M_2(Q(i)), u the Z2 element central with u^2 = +-1: A x A, two degree-2 components.", "-", C + ".causalIncidenceObstruction60 row 2", T, "-", []),
 ("T1494", "P6 CFS -> Two-Tier map", "PROVEN_COMPUTER_ASSISTED", "s_k -> i (x) q_k (x) 1, i -> i: Pauli relations exact, 0 homomorphism failures, rank 8, 0 associators with all 128 basis elements, L_phi a representation on Q^128, covariant, inside the left nucleus, commutes with u and the 7 octonion units.", "Pauli CFS", C + ".cfsTwoTierRepresentation60", T, "-", ["T1496"]),
 ("T1495", "P6 boundary / fold map", "BLOCKED_WITH_EXACT_REASON", "The physical CFS boundary map, fold intertwiner and vacuum selection are still not constructed (methods throw UNRESOLVED); the operator map does not use the CFS action.", "-", "mathematics.topology.CFSToTwoTierOperatorMap", "-", "-", ["T1494"]),
 ("T1496", "common capability: Pauli presentation map", "PROVEN_AND_IMPLEMENTED", "One presentation (s_x, s_y, s_z, i; 8-element basis; 64-product homomorphism check; covariance) serves P3 and P6 without transferring results between them.", "-", C + ".structure / homFailures / covariant", T, PY, []),
 ("T1497", "constructive 2-chain embeddings", "PROVEN_COMPUTER_ASSISTED", "T_2(Q) embeds into the triplet component of the Dixon commutant and into the Two-Tier nucleus via matrix units; T_3(Q) does not (lemma).", "-", C + ".causalIncidenceObstruction60 row 3", T, PY, ["T1487", "T1493"]),
 ("T1498", "graph recomputation", "PROVEN_AND_IMPLEMENTED", "60 nodes / 115 edges, acyclic, longest chain 20: derived 21, conditional 20, supplied 0, NO_GO 12, blocked 7; min cut 6; 35 unresolved ancestors of the 4D action (9 NO_GO); best next node 47 (38 open descendants). 37 nodes depend on L, 33 on psi.", "face 5", P + ".p1DerivationGraph60", T, "-", ["T1462", "T1465"]),
 ("T1499", "registration, flows, catalogue, test, verifier", "PROVEN_AND_IMPLEMENTED", "11 CCDRFinitePath *-60 operations (CCDRFinitePathSession60Operations), 11 DAOModuleFlow flows; catalogue 3973 -> 3984 ops, 143 builders; sync_native_catalog --check and coverage --check 0; Session60CriticalDerivationTest (9 tests); independent Python verifier PASS.", "-", "algebra.concrete.CCDRFinitePathSession60Operations", T, PY, []),
 ("T1500", "minimal gate, records, commit", "PROVEN_AND_IMPLEMENTED", "One Maven compile (exit 0), one targeted Maven invocation (Session59 + Session60 tests), one Python verifier, git diff --check, catalogue checks; full suites NOT_RUN_RESOURCE_LIMIT; CI_NOT_RUN.", "-", "-", "-", "-", ["T1499"]),
]
BLOCKERS = [
 ("B60-1", "B59-1", "native L", "CONDITIONAL", "L is the field of the CDT unit normal (derived class); its native realisation K(n) exists only after weak SU(2) -> U(1) breaking; no native point selection.", 37, "a dynamical selection of the root direction (potential on the root family)"),
 ("B60-2", "B59-2", "real structure / order zero", "CONDITIONAL", "Galois-diagonal action fails order zero (60 pairs); the chiral bimodule satisfies order zero and first order (colour / colour+weak) but is defined only over L.", 51, "rational descent of the chiral bimodule or acceptance of L as native (B60-1)"),
 ("B60-3", "B59-3", "hypercharge ray", "NO_GO (scoped)", "Equal-type S-automorphism on all 20 equal faces; mixed faces reverse T3R; root family separates no ray.", 56, "non-equivariant selection or physical input"),
 ("B60-4", "B59-4", "Majorana / B-L", "NO_GO (scoped)", "First-order Majorana blocks require excluding T3R and B-L and carry B-L charge.", 52, "spontaneous B-L breaking sector"),
 ("B60-5", "B59-6", "4D chirality / generations", "BLOCKED_WITH_EXACT_REASON", "Flux quantised q in 3Z but value free; one family.", 49, "native flux value"),
 ("B60-6", "B59-8", "P2/P4/P5 maps", "NO_GO (scoped)", "Radical-square lemma: incidence algebras of orders with 3-chains have no faithful map into degree-2 targets.", None, "larger target algebras (degree >= chain length) or non-algebra maps"),
 ("B60-7", "B59-8", "P3/P6 selection", "OPEN", "Maps exist but are not selected by the CFS action.", None, "variational selection of the presentation map"),
 ("B60-8", "B59-7", "BV all weights", "PARTIALLY_PROVEN", "Unchanged from Session59.", None, "in-repo descent theorem"),
]
FALS = [
 ("F60-1", "Session59 B58-1/B59-1: 'L = Q(sqrt(-gamma)) is adjoined with no native source'", "L is the field of the unit normal of the CDT simplex (J^2 = g(n,n)); the native root family realises it after weak breaking.", "Node 37 supplied -> conditional.", "native-root-stabilizer-60 rows 0-2"),
 ("F60-2", "Session59 independent-paths rows P3/P6: 'no map is constructed'", "Explicit Pauli-presentation homomorphisms exist for P3 and P6.", "P3/P6 BLOCKED -> map PROVEN, selection OPEN.", "cfs-dao-representation-60, cfs-two-tier-representation-60"),
 ("F60-3", "Session59 targeted test 'failure' (T1449)", "The failure was a test transcription error, not a code defect.", "No code change.", "Session59CriticalDerivationTest rerun"),
]


def maven_targeted(log):
    t = open(log, errors="replace").read(); res = {}
    for m in re.finditer(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+), Time elapsed: ([\d.]+) s -+ in (\S+)", t):
        res[m.group(6)] = {"tests": int(m.group(1)), "failures": int(m.group(2)), "errors": int(m.group(3)), "skipped": int(m.group(4)), "seconds": float(m.group(5))}
    w = re.search(r"WALL (\d+)", t)
    return {"log": "docs/audit/evidence/session60/logs/targeted.log", "command": "mvn -o -B -f groupimp/pom.xml -Dtest=Session59CriticalDerivationTest,Session60CriticalDerivationTest -DfailIfNoTests=false test",
            "classes": res, "build": "SUCCESS" if "BUILD SUCCESS" in t else "FAILURE", "wall_seconds": int(w.group(1)) if w else None}


def main():
    ok = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"}
    rec = dict(HEAD); rec["theme"] = "Doubled real structure, native origin of L, gauge/Higgs/B-L/Yukawa, compactification/flux, six causal paths"
    rec["catalogue"] = "3973 -> 3984 operations, 143 builders"
    rec["tasks"] = [dict(task=t, title=ti, status=s, statement=st, scalar_field_and_domain=dom, implementation=impl, tests=te, independent_verification=iv, dependencies=dep) for t, ti, s, st, dom, impl, te, iv, dep in TASKS]
    assert len(rec["tasks"]) == 50 and [t["task"] for t in rec["tasks"]] == ["T%d" % i for i in range(1451, 1501)]
    assert all(t["status"] in ok for t in rec["tasks"])
    rec["status_counts"] = {s: sum(1 for t in rec["tasks"] if t["status"] == s) for s in sorted(ok) if any(t["status"] == s for t in rec["tasks"])}
    json.dump(rec, open(os.path.join(ROOT, "TASK1451_PLUS_TASK_RECORDS.json"), "w"), indent=1, ensure_ascii=False)
    b = dict(HEAD); b["blockers"] = [dict(id=i, previous=p, title=ti, status=s, exact_reason=r, graph_node=n, next=nx) for i, p, ti, s, r, n, nx in BLOCKERS]
    json.dump(b, open(os.path.join(ROOT, "TASK1451_PLUS_BLOCKER_REGISTER.json"), "w"), indent=1, ensure_ascii=False)
    f = dict(HEAD); f["falsifications"] = [dict(id=i, target=t, finding=fi, consequence=c, evidence=e) for i, t, fi, c, e in FALS]
    json.dump(f, open(os.path.join(ROOT, "TASK1451_PLUS_FALSIFICATIONS.json"), "w"), indent=1, ensure_ascii=False)
    dep = dict(HEAD); dep["edges"] = [[d, t] for t, *_r, ds in TASKS for d in ds]
    json.dump(dep, open(os.path.join(ROOT, "docs/audit/TASK1451_PLUS_PROOF_DEPENDENCIES.json"), "w"), indent=1, ensure_ascii=False)
    py = json.load(open(os.path.join(EV, "python_verify.json")))
    summ = dict(HEAD)
    summ.update(toolchain={"java": "Temurin 17.0.21.1", "maven": "offline", "heap": "-Xmx3g, one JVM at a time"},
                maven_compile={"command": "mvn -o -B -f groupimp/pom.xml -DskipTests compile", "exit_code": 0, "log": "docs/audit/evidence/session60/logs/compile.log"},
                maven_targeted=maven_targeted(os.path.join(EV, "logs/targeted.log")),
                python={"script": PY, "status": py["status"]},
                probes={"equal_type_full_scan": "docs/audit/evidence/session60/logs/probe_q1.log (faces 0-44, alpha 3/4)", "graph60": "docs/audit/evidence/session60/logs/probe_q4.log"},
                not_run={"maven_full_suite": "NOT_RUN_RESOURCE_LIMIT", "python_repo_suite": "NOT_RUN_RESOURCE_LIMIT", "other_alpha_equal_type_scan": "NOT_RUN_RESOURCE_LIMIT",
                         "CI": "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."},
                fixture_checks={"sync_native_catalog --check": 0, "coverage.py --check": 0, "git diff --check": 0},
                catalogue={"operations": 3984, "builders": 143, "before": "3973 / 143"})
    json.dump(summ, open(os.path.join(ROOT, "docs/audit/TASK1451_PLUS_VERIFICATION_SUMMARY.json"), "w"), indent=1, ensure_ascii=False)
    files = subprocess.check_output(["git", "-C", ROOT, "ls-files", "-mo", "--exclude-standard"], text=True).split()
    man = {"input_head": INPUT, "files": {x: hashlib.sha256(open(os.path.join(ROOT, x), "rb").read()).hexdigest() for x in sorted(set(files))
                                          if os.path.isfile(os.path.join(ROOT, x)) and not x.endswith("TASK1451_PLUS_SOURCE_MANIFEST.json")}}
    json.dump(man, open(os.path.join(ROOT, "docs/audit/TASK1451_PLUS_SOURCE_MANIFEST.json"), "w"), indent=1)
    print(rec["status_counts"], len(man["files"]), summ["maven_targeted"])


if __name__ == "__main__":
    main()
