"""Session 62 (T1551-T1600): task records, blocker register, falsifications, proof dependencies, verification summary and source manifest.
Usage: python3 tools/session62/write_records.py"""
import json, os, re, hashlib, subprocess
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
EV = os.path.join(ROOT, "docs/audit/evidence/session62")
INPUT = "52979b8dc70f4d72fdfeec4b0a5fc761a9f9bcf0"
HEAD = {"session": 62, "date": "2026-12-15", "input_head": INPUT, "input_tree": "765009101a69819735a09198fc2dbf588ad526e9",
        "parent": "3a3e2aafb634fa3c3f8dfacea933cf8ba7b242db", "branch": "ccdr-derivation-audit", "SM": "NOT_DERIVED", "gates_passed": "0/36",
        "six_paths": "P1 OPEN (native trace form fixes g3 = g2 and sin^2 theta_W = 3/8 at the cut-off conditional on the Majorana ray; global group "
                      "(SU(3) x SU(2) x U(1))/Z6 from the native kernel; one-loop B-test with n_H <= 4 FALSIFIED against external data; Higgs spectral minima "
                      "degenerate (NO_GO); KO6 selected by the chiral Pfaffian form; families/flux value/Yukawas not derived); P3/P6: complex indefinite CFS "
                      "minimiser on S^2 is unitarily non-unique, so CFS minimisation cannot select a frame/orbit point/boundary map (NO_GO, scoped); "
                      "P2/P4/P5: order-level finite-window reduction proven (projective system of window algebras, finite type catalogue), target stage OPEN",
        "ci": "CI_NOT_RUN — Co-Scientist cannot launch CI in this session.", "next_task": "T1601"}
P = "mathematics.topology.Session62Derivation"
T = "groupimp/src/test/java/mathematics/topology/Session62CriticalDerivationTest.java"
PY = "tools/session62/verify_session62.py"
F5 = "face 5, alpha = 3/4"
TASKS = [
 ("T1551", "baseline, provenance, toolchain", "PROVEN_AND_IMPLEMENTED",
  "Input 52979b8 (msg 'upd', parent 3a3e2aa = Session61 input, tree 7650091, unsigned). Content equals the Session61 delivery (local commit bacb1fa) except a re-added tracked pax_global_header (removed again). JDK Temurin 17.0.21.1, Maven 3.9.11 offline; T1551 is the next task.",
  "-", "git rev-parse/ls-tree; mvn -o compile", "compile.log", "-", []),
 ("T1552", "Session61 claim audit", "PROVEN_COMPUTER_ASSISTED",
  "All Session61 statements used here are recomputed through Session61 operations (p1-derivation-graph-61 inside p1-derivation-graph-62: 68 nodes, 134 edges, acyclic, statuses unchanged). Strengthened: the Session61 U(1)_em root obstruction (sampled roots) now holds for every c: ker(c -> [Q_em, K(c)]) = Q e_0 exactly.",
  F5, P + ".rootEmClosure62 row 0; .p1DerivationGraph62", T + "#t1555RootEmClosure", "-", ["T1551"]),
 ("T1553", "Session62 dependency graph", "PROVEN_COMPUTER_ASSISTED",
  "Graph61 + 14 nodes (68-81), 165 edges, acyclic (a draft edge sigma -> 'native B-L breaking' closed the cycle 42 -> 52 -> 70 -> 71 -> 42 and was re-routed to node 7). Status changes: 7 (real structure) and 11 (global group), 18 (couplings) blocked -> conditional; node 12 already derived.",
  F5, P + ".p1DerivationGraph62", T + "#t1600Graph", "-", ["T1552"]),
 ("T1554", "one-loop root modulus", "CONDITIONAL",
  "For equal q the fermion spectrum of D0 + K(c) is tau-independent while the vector Casimir is -Tr G^-1 M = 48 q (3 - tau): d Str M^2 / d tau = -3 x 48 q = -2304 (q = 16). With a cut-off one-loop potential dV/dm_3^2 >= (3/64 pi^2) 2 Lambda^2 (1 - 1/e) > 0 for m_3 <= Lambda, so tau runs to 1 (root K(e_0), commuting with Q_em, realising Q). Conditional on the one-loop cut-off scheme; scalar loops are not computed.",
  F5, P + ".rootModulusLoop62", T + "#t1554RootModulusLoop", PY + " (cw bound 1 - 1/e)", ["T1552"]),
 ("T1555", "root class and central realisation of L", "NO_GO",
  "Scoped NO_GO: no root K(c) both realises L and preserves U(1)_em (kernel Q e_0, K_0^2 = 144 a square). Positive part (PROVEN_COMPUTER_ASSISTED): J itself, J^2 = -12, realises L = Q(sqrt 3) = field of the unit normal, commutes with all of g, D0, Gamma, Q_em and is h-skew, and is not in g (span 14).",
  F5, P + ".rootEmClosure62 rows 0-2", T + "#t1555RootEmClosure", "-", ["T1552"]),
 ("T1556", "rational complex structures for partial algebras", "PROVEN_COMPUTER_ASSISTED",
  "Code 1 (colour): I_1 = W_1 + D0 W_1 D0 is rational, I_1^2 = -1, commutes with colour, J, D0, Gamma, B-L, is h-skew; it fails weak and T3R. Codes 2, 3: P = P_t P_d is central in C_k (dims 30, 18), P C_k P = Q P + Q JP with (JP)^2 = -12 P, a copy of Q(sqrt -3) which contains no square root of -1: no rational complex structure.",
  F5, P + ".rationalComplexPartial62", T + "#t1556RationalComplexPartial", "-", ["T1555"]),
 ("T1557", "Majorana criterion from covariance and reality", "CONDITIONAL",
  "Every admissible first-order KO6 block is J-antilinear; a Y_+-commuting block satisfies A Y_+ = Y_+ A = 0, so the kernel criterion is equivalent to the existence of a gauge-covariant, real, first-order Majorana block. Existence is not implied (D0 (+) D0 passes the Session61 axioms): reduced to one named axiom A_M (D_F mixes H and its conjugate).",
  F5, P + ".majoranaOrderParameter62 row 1", T + "#t1557MajoranaOrderParameter", "-", ["T1556"]),
 ("T1558", "native B-L order parameter", "CONDITIONAL",
  "The two Y-neutral Majorana blocks span a space closed under ad(B-L) with ad(B-L)^2 = -48 = 4 x (singlet B-L^2): a complex colour and weak singlet sigma of B-L charge 2. Quartic Tr((A^+A)^2) = 288 > 0, potential depends on |sigma|^2 only. Conditional on A_M.",
  F5, P + ".majoranaOrderParameter62 rows 0, 2", T + "#t1557MajoranaOrderParameter", "-", ["T1557"]),
 ("T1559", "KO6 from the chiral Pfaffian form", "PROVEN_COMPUTER_ASSISTED",
  "On the doubled carrier restricted to H_2^+, KO6: B_1 symmetric of rank 32 (non-degenerate); KO0: identically zero. With the 4D spin factor (KO 4) the total form omega (x) B_1 is antisymmetric of rank 64: the fermionic Pfaffian exists only for KO6. Conditional on the Pfaffian action principle.",
  F5, P + ".koPfaffian62", T + "#t1559KoPfaffian", "-", ["T1557"]),
 ("T1560", "spectral Higgs quadratic form", "CONDITIONAL",
  "On the fluctuation space Y (dim 16, D0 in Y) the spectral action gives V = a Tr Phi^2 + b Tr Phi^4: Tr(Phi_i Phi_j) is positive definite (rank 16, index 16); the other invariant quadratic Tr(D0 Phi D0 Phi) is independent (span 2) but has coefficient 0 in the spectral action. Conditional on the spectral action principle.",
  F5, P + ".higgsSpectralVacuum62 row 0", T + "#t1560HiggsSpectralVacuum", "-", ["T1559"]),
 ("T1561", "degenerate masses at every spectral minimum", "NO_GO",
  "N Tr Phi^4 >= (Tr Phi^2)^2 with equality iff Phi^2 scalar; D0^2 = 1 attains it, so for a < 0 every minimum has Phi^2 scalar: all fermion masses degenerate. Strengthens Session61 (single vacuum) to every spectral minimum. Higgs: y_H^2 = 1/4 uniform, 8 neutral directions, 4 real doublet units.",
  F5, P + ".higgsSpectralVacuum62 rows 1-2", T + "#t1560HiggsSpectralVacuum", "-", ["T1560"]),
 ("T1562", "flux / radion vacuum", "NO_GO",
  "Scoped: for V(y) = y^(-n/2)(A - B/y + C/y^2) a Minkowski vacuum requires AC/B^2 = 1/4 at y = 2C/B for every n = 1..10 (one-parameter tuning); minima exist only in the window AC/B^2 <= (n+2)^2/(4n(n+4)). The flux value is not selected without tuning.",
  "n = 1..10", P + ".fluxDimension62", T + "#t1562FluxDimension", PY + " (flux)", ["T1554"]),
 ("T1563", "family-universal abelian flux", "NO_GO",
  "Scoped: universal |charge| directions exist in the native Cartan (W_0 +- T3R, B-L + 4/3 X8, all squaring to -12) but none lies in span(T3R, B-L); their centralisers in g have dim 11 and 9, so each breaks SU(2) or SU(3). J is universal but not a gauge generator and Tr(Gamma W_0^2) = -192 makes U(1)_J anomalous.",
  F5, P + ".familyFlux62", T + "#t1563FamilyFlux", "-", ["T1555"]),
 ("T1564", "finite-window reduction (P2/P4/P5)", "PARTIALLY_PROVEN",
  "Restriction I(C) -> I(W) to convex windows is a surjective algebra map; the product over windows of size <= k has kernel F_k (an ideal), F_2 = N^2 on all six sources; windows of size <= k fall into finitely many types (3 at k = 2, 19-23 at k = 4) independent of C, replacing the disproved single fixed target. Order recovered from covers. The P4/P5 Two-Tier target stage is OPEN.",
  "chain4, diamonds 1-3, CDT [2,2,2], [3,3,3]; k = 2, 4", P + ".windowReduction62", T + "#t1564WindowReduction", PY + " (windows)", ["T1553"]),
 ("T1565", "CFS selection of the P3 orbit point", "NO_GO",
  "Scoped: L is invariant under every unitary conjugation (checked on 768 rational triples), so any minimiser is mapped to minimisers by U(2); the minimiser cannot select a frame, a complex structure or a P3 orbit point. Missing datum: a non-invariant boundary state or frame.",
  "S^2, tau in {3/2, 2, 5/4}", P + ".cfsSphereMinimizer62 rows 0, 2", T + "#t1571CfsSphereMinimizer", PY + " (cfs)", ["T1571"]),
 ("T1566", "CFS-derived P6 boundary map", "NO_GO",
  "Scoped: as T1565, rotated octahedra attain the same minimum 8/3; the minimiser is not unique and cannot define a P6 intertwiner. Missing datum: a non-invariant boundary state.",
  "S^2, tau^2 = 2", P + ".cfsSphereMinimizer62 row 2", T + "#t1571CfsSphereMinimizer", PY + " (cfs)", ["T1565"]),
 ("T1567", "alpha admissibility conic", "PROVEN_COMPUTER_ASSISTED",
  "Both type blocks admissible iff (s, t) = (sqrt(8 alpha + 3), sqrt(12 alpha + 7)) is a rational point of 2 t^2 - 3 s^2 = 5; the native Gram determinants match the closed forms at alpha = 3/4, 1, 83/4, 327/100 (29 admissible faces at the admissible values, 0 at alpha = 1).",
  "alpha in {3/4, 1, 83/4, 327/100}", P + ".alphaDomain62 rows 1-4", T + "#t1567AlphaDomain", PY + " (alpha)", ["T1552"]),
 ("T1568", "alpha by stationarity", "NO_GO",
  "Scoped: D_{1,4} and D_{2,3} increase strictly in alpha (slopes 1/2, 3/4), so the uniform-alpha action has no interior stationary point for lambda != 0: alpha is a bare CDT coupling.",
  "alpha > 0", P + ".alphaDomain62 row 5", T + "#t1567AlphaDomain", "-", ["T1567"]),
 ("T1569", "alpha = 3/4", "CONDITIONAL",
  "3/4 is the unique admissible alpha of minimal height (4) and the only one with height <= 30 (<= 400: 3 points); the admissible set is infinite (83/4, 327/100, 47/2116 from the parametrisation through (3, 4)). Selecting 3/4 needs a minimal-height (simplicity) principle.",
  "height <= 30 (Java), <= 400 (Python)", P + ".alphaDomain62 row 0", T + "#t1567AlphaDomain", PY + " (alpha)", ["T1567"]),
 ("T1570", "CFS model domain f = 2, spin dimension 1", "PROVEN_COMPUTER_ASSISTED",
  "F_tau = {1 + tau v.sigma}; the closed chain of the actual complex 2x2 matrices has Tr = 2(1 + tau^2 c), det = (1 - tau^2)^2 and L(c) = 2 tau^2 (1 + c)(2 - tau^2 (1 - c))_+ (768/768 Java and 867/867 Python matches; 264 spacelike).",
  "tau in {3/2, 2, 5/4}", P + ".cfsSphereMinimizer62 row 0", T + "#t1571CfsSphereMinimizer", PY + " (cfs)", ["T1552"]),
 ("T1571", "LP certificate at tau^2 = 2", "PROVEN_COMPUTER_ASSISTED",
  "P(c) = 8c(1 + c) = 8/3 + 8 P_1 + 16/3 P_2 <= L(c) on [-1, 1] with non-negative Legendre coefficients, so S[mu] >= 8/3 for every probability measure; the octahedron attains 8/3 (global minimiser). Existence of minimisers in the variable-spectrum class is by compactness (Finster 2010, cited).",
  "tau^2 = 2", P + ".cfsSphereMinimizer62 row 1", T + "#t1571CfsSphereMinimizer", PY + " (cfs, Gegenbauer positivity)", ["T1570"]),
 ("T1572", "competitors and Euler-Lagrange", "PROVEN_COMPUTER_ASSISTED",
  "Uniform 10/3, tetrahedron 4, cube 10/3, Dirac 16, antipodal pair 8, rotated octahedron 8/3; EL: ell(x) - 8/3 >= 0 on 16 rational test points with equality exactly on the 4 support points sampled; first and second moments of the octahedron are isotropic.",
  "tau^2 = 2", P + ".cfsSphereMinimizer62 rows 2-3", T + "#t1571CfsSphereMinimizer", PY + " (cfs)", ["T1571"]),
 ("T1573", "tau-independence of the certificate", "NO_GO",
  "Scoped: at tau^2 = 3 the certificate shape 4 tau^2 c (1 + c) exceeds L on (1/3, 1) and S_oct = 4; the octahedral certificate does not extend to all tau, so no tau-uniform minimiser statement is obtained.",
  "tau^2 = 3", P + ".cfsSphereMinimizer62 row 4", T + "#t1571CfsSphereMinimizer", PY + " (cfs)", ["T1571"]),
 ("T1574", "BV weight grading", "PROVEN_COMPUTER_ASSISTED",
  "The BV differential preserves the weight grading because the master action is weight-homogeneous; at fixed (ghost number, weight) the space of local functionals is finite-dimensional (finitely many generators of positive weight; jets raise weight), so a jet bound equal to the weight is complete in each sector. Counts 2, 4, 7, 11, 16, 23 for weights 1..6 (example generator weights 1, 1, 2, 3).",
  "-", "text proof", "-", PY + " (bv)", ["T1552"]),
 ("T1575", "local BRST cohomology", "PARTIALLY_PROVEN",
  "Given T1574, local BRST cohomology of Yang-Mills type theories in each finite sector is computed by the Barnich-Brandt-Henneaux theorem (cited, not re-implemented): anomalies are the descent of Tr(C (dA)^2)-type classes, i.e. the traces of T1582.",
  "-", "citation", "-", "-", ["T1574"]),
 ("T1576", "chirality as 4D chirality", "CONDITIONAL",
  "Anomaly traces use Tr_R(Gamma J ...) as the real form of Tr_C(Gamma T^3); this is the 4D anomaly only if Gamma is the 4D chirality of the product carrier (product ansatz, not native).",
  F5, P + ".globalGroup62 rows 2-3", T + "#t1582GlobalGroup", "-", ["T1559"]),
 ("T1577", "native gauge normalisation", "CONDITIONAL",
  "Tr_H / Killing is uniform on colour (4/3) and weak (2): Dynkin multiplicities l_3 = l_2 = 4; with the spectral action 1/g_i^2 proportional to -Tr_H T_i^2, g_3 = g_2 at the cut-off. Conditional on the spectral action and on the ray.",
  F5, P + ".gaugeNormalization62 row 0", T + "#t1577GaugeNormalization", "-", ["T1560"]),
 ("T1578", "weak angle at the cut-off", "CONDITIONAL",
  "Q_em = W_0 + Y_+, W_0^2 = 48 T_3^2: sin^2 theta_W = Tr W_0^2 / Tr Q_em^2 = 192/512 = 3/8; g_Y^2 / g_2^2 = 3/5; sum_C y^2 = 10/3, sum_C t_3^2 = 2 per family. Conditional on the ray (Majorana criterion).",
  F5, P + ".gaugeNormalization62 row 1", T + "#t1577GaugeNormalization", PY + " (sin2)", ["T1577"]),
 ("T1579", "Higgs hypercharge", "CONDITIONAL",
  "(ad Y_+)^2 on Y is the scalar -12 = -48 y_H^2: y_H^2 = 1/4 for every direction of Y (no inserted Higgs charge). Conditional on the ray.",
  F5, P + ".higgsSpectralVacuum62 row 2", T + "#t1560HiggsSpectralVacuum", "-", ["T1578"]),
 ("T1580", "family cancellation in beta differences", "PROVEN_COMPUTER_ASSISTED",
  "Per-family fermion contributions b_3 = b_2 = b_1 (GUT 3/5) = 4/3: N_g cancels from every difference b_i - b_j (same identity as the trace-form equality). Conditional on the ray.",
  F5, P + ".gaugeNormalization62 row 2", T + "#t1577GaugeNormalization", PY + " (btest)", ["T1578"]),
 ("T1581", "one-loop B-test", "FALSIFIED",
  "Prediction (native, no data): B(n_H) = 115/218, 5/9, 125/214, 65/106 for n_H = 1..4 complex doublets. External comparison after the prediction (PDG-type inputs alpha_em^-1(MZ) = 127.95, sin^2 = 0.23122, alpha_s = 0.118): B_exp = 0.717; matching needs n_H ~ 7.4. FALSIFIED for: one loop, desert, single-scale equality g_3 = g_2, n_H <= 4.",
  F5, P + ".gaugeNormalization62 rows 3-6", T + "#t1577GaugeNormalization", PY + " (btest + separated external block)", ["T1580", "T1579"]),
 ("T1582", "native global group", "PROVEN_COMPUTER_ASSISTED",
  "Exact centre elements (Z_c = exp(2 pi X8/(3 sqrt 3)) rational, Z_c^3 = 1; 1 - 2 P_d; exp(2 pi theta Y_phys)): the kernel of SU(3) x SU(2) x U(1)_Y -> GL(H) is Z6 generated by (1, 1, 1); U(1)_Y has period 6. Global group (SU(3) x SU(2) x U(1))/Z6, conditional on the ray.",
  F5, P + ".globalGroup62 row 0", T + "#t1582GlobalGroup", "-", ["T1578"]),
 ("T1583", "charge lattice", "PROVEN_COMPUTER_ASSISTED",
  "Q_phys^2 on colour triplets takes only 1/9 (12 dims) and 4/9 (12 dims); on singlets only 1 (4) and 0 (4): fractional charges occur exactly on triplets, consistent with the Z6 quotient. Conditional on the ray.",
  F5, P + ".globalGroup62 row 1", T + "#t1582GlobalGroup", "-", ["T1582"]),
 ("T1584", "B-L flux quantisation", "CONDITIONAL",
  "Kernel of SU(3) x U(1)_{B-L} is Z3, so in (SU(3) x U(1)_{B-L})/Z3 the minimal B-L flux is 1 (in singlet units) when paired with a Z3 colour 't Hooft flux; this refines Session61's pure-U(1) q_min = 3. Conditional on a B-L monopole background (b_2 >= 1).",
  F5, P + ".globalGroup62 row 0 col 4", T + "#t1582GlobalGroup", "-", ["T1582"]),
 ("T1585", "topology of the gauge group", "CONDITIONAL",
  "pi_1 = Z (one u(1) factor), pi_3 = Z^2 (two simple factors); 4 complex weak doublets (even): Witten SU(2) anomaly absent; all local anomaly traces vanish, all B-L traces vanish. Instanton effects / theta terms OPEN.",
  F5, P + ".globalGroup62 rows 0, 2, 3", T + "#t1582GlobalGroup", "-", ["T1582", "T1576"]),
 ("T1586", "Yukawa hierarchy", "BLOCKED_WITH_EXACT_REASON",
  "Every spectral minimum has degenerate masses (T1561); a hierarchy needs a non-spectral term or several families. Missing datum: a native non-spectral potential term.",
  "-", "-", "-", "-", ["T1561"]),
 ("T1587", "CKM / PMNS mixing", "BLOCKED_WITH_EXACT_REASON",
  "The carrier contains one family (T1597); mixing needs >= 2 families. Missing datum: a native family multiplicity.",
  "-", "-", "-", "-", ["T1597"]),
 ("T1588", "number of generations", "BLOCKED_WITH_EXACT_REASON",
  "No family-universal flux preserves colour + weak (T1563); index-based family counts need a universal direction or a non-abelian flux. Missing datum: internal geometry with a universal index.",
  "-", "-", "-", "-", ["T1563"]),
 ("T1589", "Higgs quartic and mass", "OPEN",
  "The spectral quartic b = f_0/(8 pi^2) and the quadratic a depend on cut-off moments f_0, f_2 not fixed natively; with degenerate minima (T1561) no Higgs/top ratio is predicted.",
  "-", "-", "-", "-", ["T1560"]),
 ("T1590", "vacuum energy", "OPEN",
  "Minkowski needs the tuning AC/B^2 = 1/4 (T1562); no native mechanism fixes A (bulk vacuum energy).",
  "-", "-", "-", "-", ["T1562"]),
 ("T1591", "continuum limit of the window system", "OPEN",
  "The window algebras form a projective system (T1564); its limit and the map to the Two-Tier target are not constructed.",
  "-", "-", "-", "-", ["T1564"]),
 ("T1592", "flux value in general dimension", "NO_GO",
  "Scoped: as T1562 for every n = 1..10 (Minkowski tuning n-independent; window (n+2)^2/(4n(n+4)) shrinks to 9/35 at n = 10 and excludes the sample AC/B^2 = 0.26 for n >= 9).",
  "n = 1..10", P + ".fluxDimension62", T + "#t1562FluxDimension", PY + " (flux)", ["T1562"]),
 ("T1593", "internal dimension", "CONDITIONAL",
  "Chirality from an index needs n even; a B-L monopole needs b_2 >= 1; among spheres only S^2 (b_2 computed by simplicial homology for n <= 6). Parent dimension 6 only within the sphere-product class (product ansatz, not native); parent dimension stays unknown.",
  "spheres n = 1..10", P + ".fluxDimension62", T + "#t1562FluxDimension", "-", ["T1592", "T1584"]),
 ("T1594", "P6 boundary state", "BLOCKED_WITH_EXACT_REASON",
  "T1566: unitary invariance of the CFS action; missing datum: a non-invariant boundary state or frame.",
  "-", "-", "-", "-", ["T1566"]),
 ("T1595", "P3 orbit point", "BLOCKED_WITH_EXACT_REASON",
  "T1565: same reason as T1594; missing datum: a non-invariant boundary state.",
  "-", "-", "-", "-", ["T1565"]),
 ("T1596", "strong CP / theta", "OPEN",
  "pi_3 = Z^2 allows two theta angles; their values are not fixed natively and instantons are not computed.",
  "-", "-", "-", "-", ["T1585"]),
 ("T1597", "one-family content", "CONDITIONAL",
  "Charges of one family with Q_phys^2 in {1/9, 4/9} on triplets and {0, 1} on singlets, y_H^2 = 1/4, no mirror states (all weak doublets of one chirality: Tr Gamma W_0^2 = -192 = -12 x 16). Conditional on the ray and on Gamma as 4D chirality.",
  F5, P + ".globalGroup62 rows 1-2", T + "#t1582GlobalGroup", "-", ["T1583", "T1576"]),
 ("T1598", "neutrino sector", "CONDITIONAL",
  "sigma (T1558) gives a seesaw structure, but its vev and the Dirac block are free moments: no neutrino mass prediction. Conditional on A_M.",
  F5, P + ".majoranaOrderParameter62", T + "#t1557MajoranaOrderParameter", "-", ["T1558"]),
 ("T1599", "colour centre and class(L)", "PARTIALLY_PROVEN",
  "Z_c is a rational matrix on the class-3 face computed (class(L) = 3, types 2 and 3); the rotation numbers 1/3, 2/3 make it rational only through sqrt 3 in the colour normalisation. Class-2 faces are not computed: a scoped obstruction to using Z3 rationality to select L.",
  F5, P + ".globalGroup62 row 0 cols 3, 5", T + "#t1582GlobalGroup", "-", ["T1582"]),
 ("T1600", "report, status, commit", "PROVEN_AND_IMPLEMENTED",
  "Records, report, status files, catalogue (3993 -> 4007 operations, 143 builders), one targeted Maven test, Python verifier, local commit.",
  "-", "tools/session62/*", T, PY, ["T1553"]),
]
QUESTIONS = [
 ("Q01", "one-loop root modulus", "CONDITIONAL", "tau -> 1 at one loop (cut-off), T1554"),
 ("Q02", "em closure / central L", "NO_GO", "root class scoped NO_GO for all c; J realises L centrally (T1555)"),
 ("Q03", "rational complex structures (codes 1-3)", "PROVEN_COMPUTER_ASSISTED", "code 1 exists; codes 2, 3 obstructed (T1556)"),
 ("Q04", "Majorana criterion", "CONDITIONAL", "reduced to axiom A_M (T1557)"),
 ("Q05", "B-L order parameter", "CONDITIONAL", "sigma singlet of charge 2 (T1558)"),
 ("Q06", "KO6 vs KO0", "PROVEN_COMPUTER_ASSISTED", "KO6 via the Pfaffian form, conditional on the Pfaffian action (T1559)"),
 ("Q07", "spectral Higgs sector", "CONDITIONAL", "single quadratic invariant (T1560)"),
 ("Q08", "Higgs vacuum / masses", "NO_GO", "degenerate masses at every minimum (T1561)"),
 ("Q09", "flux / dimension", "NO_GO", "scoped: one-parameter tuning in every n (T1562, T1592); S^2 conditional (T1593)"),
 ("Q10", "family flux", "NO_GO", "scoped (T1563)"),
 ("Q11", "finite-window reduction", "PARTIALLY_PROVEN", "order level proven, target stage open (T1564)"),
 ("Q12", "CFS P3 selection", "NO_GO", "scoped unitary invariance (T1565)"),
 ("Q13", "CFS P6 boundary map", "NO_GO", "scoped (T1566)"),
 ("Q14", "gauge normalisation", "CONDITIONAL", "g3 = g2, sin^2 = 3/8 (T1577-T1579)"),
 ("Q15", "one-loop B-test", "FALSIFIED", "n_H <= 4, desert, one loop (T1581)"),
 ("Q16", "global group", "PROVEN_COMPUTER_ASSISTED", "Z6 kernel, conditional on the ray (T1582)"),
 ("Q17", "charge lattice / B-L flux", "CONDITIONAL", "T1583, T1584"),
 ("Q18", "anomalies / topology", "CONDITIONAL", "traces vanish; Witten OK; instantons open (T1585)"),
 ("Q19", "alpha", "CONDITIONAL", "conic, infinite admissible set, 3/4 minimal height; bare coupling (T1567-T1569)"),
 ("Q20", "CFS domain", "PROVEN_COMPUTER_ASSISTED", "T1570"),
 ("Q21", "CFS minimiser", "PROVEN_COMPUTER_ASSISTED", "LP certificate, octahedron (T1571)"),
 ("Q22", "CFS competitors / EL", "PROVEN_COMPUTER_ASSISTED", "T1572"),
 ("Q23", "CFS tau dependence", "NO_GO", "scoped (T1573)"),
]
BLOCKERS = [
 ("B62-1", "B61-3", "Majorana existence", "CONDITIONAL", "Equivalent to a gauge-covariant real Majorana block; existence = axiom A_M, not implied.", 70, "derive A_M from P1 data or adopt it as an axiom"),
 ("B62-2", "B61-1", "root modulus", "CONDITIONAL", "One loop drives tau -> 1 (realises Q); L is carried centrally by J.", 79, "two-loop / scalar contributions"),
 ("B62-3", "-", "spectral mass degeneracy", "NO_GO", "Every spectral minimum has Phi^2 scalar.", 74, "non-spectral term or family structure"),
 ("B62-4", "-", "one-loop unification", "FALSIFIED", "B(n_H <= 4) <= 0.613 vs 0.717.", 76, "threshold / intermediate scale / more doublets (not native)"),
 ("B62-5", "B61-5", "families", "BLOCKED_WITH_EXACT_REASON", "No universal direction preserves colour + weak.", 78, "internal geometry with universal index"),
 ("B62-6", "B61-4", "CFS selection P3/P6", "BLOCKED_WITH_EXACT_REASON", "Unitary invariance of the CFS action.", 21, "non-invariant boundary state"),
 ("B62-7", "B61-6", "P2/P4/P5 reduction", "OPEN", "Order-level window reduction proven; target stage open.", 21, "map window types to Two-Tier targets"),
 ("B62-8", "-", "alpha", "CONDITIONAL", "Infinite admissible set; 3/4 minimal height.", 80, "simplicity principle or dynamics"),
 ("B62-9", "B61-7", "flux value", "NO_GO", "Minkowski tuning in every dimension.", 81, "native A"),
]
FALS = [
 ("F62-1", "one-loop gauge unification with the native normalisation and n_H <= 4", "B(n_H) = 115/218 ... 65/106 < B_exp = 0.717 (external data, compared after the prediction).", "Node 76: prediction fixed natively; falsified in this scope.", "gauge-normalization-62 rows 3-6; verify_session62.py btest_external_comparison"),
 ("F62-2", "Session62 draft graph edge sigma -> native B-L breaking (node 42)", "Closed the cycle 42 -> 52 -> 70 -> 71 -> 42.", "Edge re-routed to node 7 (real structure).", "scratch_graph62_draft.log row 0 col 2 = 0"),
 ("F62-3", "Session61 B-L flux minimum q_min = 3 as a global statement", "In (SU(3) x U(1)_{B-L})/Z3 the minimal B-L flux is 1 with a Z3 colour 't Hooft flux.", "T1584 refines Session61 T1536.", "global-group-62 row 0 col 4"),
]


def maven_targeted(log):
    if not os.path.exists(log): return {"log": None, "build": "NOT_RUN"}
    t = open(log, errors="replace").read(); res = {}
    for m in re.finditer(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+), Time elapsed: ([\d.]+) s -+ in (\S+)", t):
        res[m.group(6)] = {"tests": int(m.group(1)), "failures": int(m.group(2)), "errors": int(m.group(3)), "skipped": int(m.group(4)), "seconds": float(m.group(5))}
    w = re.search(r"WALL (\d+)", t)
    return {"log": "docs/audit/evidence/session62/logs/targeted.log", "command": "mvn -o -B -f groupimp/pom.xml -Dtest=Session62CriticalDerivationTest -Dsurefire.failIfNoSpecifiedTests=false -DfailIfNoTests=false test",
            "classes": res, "build": "SUCCESS" if "BUILD SUCCESS" in t else "FAILURE", "wall_seconds": int(w.group(1)) if w else None}


def main():
    ok = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"}
    rec = dict(HEAD); rec["theme"] = "Dependency closure, central L, Majorana axiom, KO6, Higgs vacuum, native gauge normalisation and B-test, global group, alpha domain, CFS sphere minimiser, finite windows"
    rec["catalogue"] = "3993 -> 4007 operations, 143 builders"
    rec["tasks"] = [dict(id=t, title=ti, classification=s, statement=st, scalar_field_and_domain=dom, implementation=impl, tests=te, independent_verification=iv, premises=dep,
                         limitation_next=("scoped: see statement" if s in ("NO_GO", "CONDITIONAL", "PARTIALLY_PROVEN", "FALSIFIED", "OPEN", "BLOCKED_WITH_EXACT_REASON") else "none"))
                    for t, ti, s, st, dom, impl, te, iv, dep in TASKS]
    assert len(rec["tasks"]) == 50 and [t["id"] for t in rec["tasks"]] == ["T%d" % i for i in range(1551, 1601)]
    assert all(t["classification"] in ok for t in rec["tasks"])
    rec["questions"] = [dict(id=i, title=t, status=st, basis=b) for i, t, st, b in QUESTIONS]
    assert len(rec["questions"]) == 23 and all(q["status"] in ok for q in rec["questions"])
    rec["status_counts"] = {s: sum(1 for t in rec["tasks"] if t["classification"] == s) for s in sorted(ok) if any(t["classification"] == s for t in rec["tasks"])}
    json.dump(rec, open(os.path.join(ROOT, "TASK1551_PLUS_TASK_RECORDS.json"), "w"), indent=1, ensure_ascii=False)
    b = dict(HEAD); b["blockers"] = [dict(id=i, previous=p, title=ti, status=s, exact_reason=r, graph_node=n, next=nx) for i, p, ti, s, r, n, nx in BLOCKERS]
    json.dump(b, open(os.path.join(ROOT, "TASK1551_PLUS_BLOCKER_REGISTER.json"), "w"), indent=1, ensure_ascii=False)
    f = dict(HEAD); f["falsifications"] = [dict(id=i, target=t, finding=fi, consequence=c, evidence=e) for i, t, fi, c, e in FALS]
    json.dump(f, open(os.path.join(ROOT, "TASK1551_PLUS_FALSIFICATIONS.json"), "w"), indent=1, ensure_ascii=False)
    dep = dict(HEAD); dep["edges"] = [[d, t] for t, *_r, ds in TASKS for d in ds]
    json.dump(dep, open(os.path.join(ROOT, "docs/audit/TASK1551_PLUS_PROOF_DEPENDENCIES.json"), "w"), indent=1, ensure_ascii=False)
    py = json.load(open(os.path.join(EV, "python_verify.json")))
    summ = dict(HEAD)
    summ.update(toolchain={"java": "Temurin 17.0.21.1", "maven": "3.9.11 offline", "heap": "-Xmx3g, one JVM at a time"},
                maven_compile={"command": "mvn -o -B -f groupimp/pom.xml -DskipTests compile", "exit_code": 0, "log": "docs/audit/evidence/session62/logs/compile.log"},
                maven_targeted=maven_targeted(os.path.join(EV, "logs/targeted.log")),
                python={"script": PY, "status": py["status"], "output": "docs/audit/evidence/session62/python_verify.json"},
                probes={"scratch_run_all_ops": "docs/audit/evidence/session62/logs/scratch_run62.log", "graph62_draft": "docs/audit/evidence/session62/logs/scratch_graph62_draft.log (cycle; F62-2)",
                        "graph62": "docs/audit/evidence/session62/logs/scratch_graph62.log"},
                not_run={"maven_full_suite": "NOT_RUN_RESOURCE_LIMIT", "python_repo_suite": "NOT_RUN_RESOURCE_LIMIT", "session61_regression": "NOT_RUN_RESOURCE_LIMIT (Session61 sources unmodified; graph61 recomputed inside graph62)",
                         "CI": "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."},
                fixture_checks={"sync_native_catalog --check": 0, "coverage.py --check": 0, "git diff --check": 0},
                catalogue={"operations": 4007, "builders": 143, "before": "3993 / 143"})
    json.dump(summ, open(os.path.join(ROOT, "docs/audit/TASK1551_PLUS_VERIFICATION_SUMMARY.json"), "w"), indent=1, ensure_ascii=False)
    files = subprocess.check_output(["git", "-C", ROOT, "ls-files", "-mo", "--exclude-standard"], text=True).split()
    man = {"input_head": INPUT, "files": {x: hashlib.sha256(open(os.path.join(ROOT, x), "rb").read()).hexdigest() for x in sorted(set(files))
                                          if os.path.isfile(os.path.join(ROOT, x)) and not x.endswith("TASK1551_PLUS_SOURCE_MANIFEST.json")}}
    json.dump(man, open(os.path.join(ROOT, "docs/audit/TASK1551_PLUS_SOURCE_MANIFEST.json"), "w"), indent=1)
    print(rec["status_counts"], len(man["files"]), summ["maven_targeted"])


if __name__ == "__main__":
    main()
