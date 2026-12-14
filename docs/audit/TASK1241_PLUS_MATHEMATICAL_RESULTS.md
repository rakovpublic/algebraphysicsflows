# TASK1241+ mathematical results (Session 53, T1241–T1270)

Input HEAD `4473b800d2a82cd78dcc0e20baa5965f7b6d9b8a`. Session52 source IS on the remote: 4473b80 (parent 5128d81; placeholder author "Your Name", message "upd", unsigned). Its tree equals the Session52 local commit 61a2bdd plus a root pax_global_header (git-archive metadata), removed again in Session53. Session52 "committed locally / not pushed" is stale as current provenance (historical text kept, no history rewritten). GitHub reports 0 check runs for 4473b80: CI_NOT_RUN.

**SM NOT_DERIVED; P1 OPEN (minimum unresolved cut 6); P2–P6 OPEN; 0/36 gates.** All results are computed by registered `CCDRFinitePath.*` operations (companion class `CCDRFinitePathSession53Operations`), reached through typed flows in `DAOModuleFlow`, tested in `Task1241PlusSession53Test` (JUnit) with independent controls in `tools/test_task1241_plus_independent.py`. SM values appear only as comparisons on computed outputs, never as inputs.

## §1 T1241 — toolchain, provenance and baseline

*PROVEN_AND_IMPLEMENTED (verification record)*

Toolchain: OpenJDK 17.0.21.1 Temurin + Maven 3.9.11 at /tmp/ccdr-java-toolchain (JAVA_HOME explicit), Python 3.14.4. Baseline on 4473b80: Python 602 tests OK; Maven baseline runs were killed twice by sandbox restarts (second run reached 83 suites / 478 tests with 0 failures before the kill), so the Session52 record (2111 / 285) stands unverified in full this session; the pre-repair joint-commutant defect was reproduced directly on the 4473b80 classes (IndexOutOfBounds 172 / 76). Provenance: 4473b80 = Session52 commit 61a2bdd + root pax_global_header (removed again). No post-Session52 commits on ccdr-derivation-audit. Remote commit unsigned, placeholder author; GitHub check-runs total_count 0: CI_NOT_RUN.

Operations: none. Source: `TASK1241_PLUS_VERIFICATION_SUMMARY.json`. Test: `none`. Control: none. Supplied inputs: none. Next: none (closed).

## §2 T1242 — P1 DAG recomputation (start of session)

*PROVEN_AND_IMPLEMENTED (graph)*

The Session52 DAG (22 nodes / 38 edges, cut {bridge, product Dirac H, generations, slice N}) is extended by seven Session53 nodes (Dixon graded carrier W_+, both-isotype premise, radion stabilisation, fibre freezing, continuum limit, family index, OP11 data) and ten edges; every node status is recomputed from the Session53 operations (final numbers in T1270).

Operations: `p1-derivation-graph-53`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java`. Test: `Task1241PlusSession53Test.t1242t1270DerivationGraph`. Control: tools/test_task1241_plus_independent.py (exhaustive minimum vertex cut). Supplied inputs: face, alpha. Next: see T1270.

## §3 T1243 — native graded Dixon carrier

*PROVEN_AND_IMPLEMENTED (corrects Session52: A e is not a left ideal)*

A e (e = (1 + i_C l)/2) is 32-dimensional but NOT closed under left multiplication (one-step closure 56, two steps 64; 48 of the 64 basis left multiplications leave it): the Session52 'principal left ideal 32' is a span, not an ideal (F53-1). The native submodules are W_p = (C x H x O) p for primitive idempotents p of C x H (p = (1 + i_C i_H)/2): W_p is 32-dimensional and invariant under all 64 basis left multiplications, scalar field of dimension 2. The Witt grading G = L_{i_C l} (G^2 = 1) splits W_p = W_+ + W_- (16 + 16); W_+ is preserved by C x H, L_l and the colour derivations, the six octonion units orthogonal to {1, l} map W_+ to W_-. J = L_{i_C} has J^2 = -1 on W_+. The historical 16-span meets W_+ in 0 (F53-2). On W_+: 4 colour singlets, Comm(colour) 24, Comm(colour, J) 16 (= the CDT + sector and historical invariants 4/24/16); left H acts on both colour isotypes (ranks 4 and 12) commuting with colour and J: the both-isotype weak action is native on the Dixon side.

Operations: `native-graded-carrier`. Source: `groupimp/src/main/java/mathematics/numbers/DixonMinimalLeftIdeal.java`. Test: `Task1241PlusSession53Test.t1243NativeGradedCarrier`. Control: Session52 Cayley-Dickson control family (left-ideal ranks) + tools/test_task1241_plus_independent.py. Supplied inputs: none. Next: use W_+ as the Dixon side of the bridge (done in T1245).

## §4 T1244 — joint-commutant intersection repair

*PROVEN_AND_IMPLEMENTED (bug fix)*

The pre-Session53 DAOIntrinsicChargeSpace intersection read the stacked kernel vectors (length 172 / 76) as 256 matrix entries and throws IndexOutOfBoundsException (Index 172 out of bounds for length 172 for weak index 0 and 1, Index 76 for index 2) on 4473b80. Repaired by reconstructing X = B1 x = B2 y; cross-checked with the direct joint system [X, T_a] = [X, S_b] = 0: Comm(colour) 24, Comm(weak_0/1) 148, Comm(weak_2) 52, joint commutant 12 (index 0, 1) and 18 (index 2), both methods identical, basis-order independent, Grassmann identity satisfied. Regression tests: known intersecting, zero, multidimensional, basis order, B1 x = B2 y, 16 x 16.

Operations: `joint-commutant-intersection`. Source: `groupimp/src/main/java/mathematics/numbers/DAOIntrinsicChargeSpace.java`. Test: `Task1241PlusSession53Test.t1244JointCommutantIntersectionRepaired / t1244IntersectionRegression`. Control: tools/test_task1241_plus_independent.py (sympy kernel of [B1 | -B2] + Grassmann formula). Supplied inputs: weak index. Next: none (closed).

## §5 T1245 — bridge arithmetic over all alpha and causal types

*NO_GO (scoped: Q-linear colour/J-intertwining isometry, every alpha > 0, every causal type k = 1..4)*

Closed forms D_k(alpha) = (8 alpha + 3)/16 (k = 1, 4), (12 alpha + 7)/16 (k = 2, 3); gamma_1 = -2(8 alpha + 3), gamma_2 = -3(12 alpha + 7)/4, gamma_3 = -(12 alpha + 7)/3, gamma_4 = -(8 alpha + 3)/8, recomputed from the simplex at every input. D * (-gamma) has the alpha-independent square class 2 (k = 1, 4) or 3 (k = 2, 3), so D and -gamma are never simultaneously squares. In the split regime (D square: two rational simple ideals, rational chirality label) class(-gamma) is 2 or 3, never 1: no Q-rational J-bridge to the Dixon J^2 = -1 (computed: k = 1, alpha = 3/4: D = 9/16, gamma = -18; k = 2: D = 1, gamma = -12; k = 3: gamma = -16/3; k = 4: D = 9/16, gamma = -9/8).

Operations: `bridge-arithmetic-classification`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1241PlusSession53Test.t1245t1246BridgeArithmetic`. Control: tools/test_task1241_plus_independent.py (sympy closed forms from the Gram matrix; square class of -gamma/D constant). Supplied inputs: k, alpha. Next: a non-rational native scalar mechanism (B53-2).

## §6 T1246 — native scalar extension (route A)

*NO_GO (scoped: rational J-bridge and rational chirality are mutually exclusive); CONDITIONAL over Q(sqrt D)*

-gamma is a square exactly when 8 alpha + 3 in 2 Q^2 (k = 1, 4) or 12 alpha + 7 in 3 Q^2 (k = 2, 3); then D is not a square, there is a single rational simple ideal and the chirality label is exchanged by the Galois automorphism of the native centroid field Q(sqrt D) (witness k = 1, alpha = 5/8: D = 1/2, gamma = -16; k = 2, alpha = 1: D = 19/16, gamma = -57/4). The only native scalar extension is the centroid field Q(sqrt D), and it exists only where the chirality label is not rational.

Operations: `bridge-arithmetic-classification`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1241PlusSession53Test.t1245t1246BridgeArithmetic`. Control: tools/test_task1241_plus_independent.py. Supplied inputs: k, alpha. Next: none within Q; an extension would have to be supplied.

## §7 T1247 — diagonal weak graph

*PROVEN_AND_IMPLEMENTED*

Delta = {X + phi_0(X)} in su(2)_s + su(2)_t is closed, Jacobi, compact (Killing negative definite), h-skew, commutes with colour and J, acts on both isotypes; Casimir 3/8 on both isotypes, Comm(Delta) 64, Comm(Delta, J) 32, 4 complex doublets; every other graph is inner-conjugate (Skolem-Noether; witness u = 1 + e_2, U = P_s + u P_t). Delta is neither ideal.

Operations: `diagonal-weak-graph`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1241PlusSession53Test.t1247t1248DiagonalWeakGraphAndCovariance`. Control: structure constants re-derived in the JUnit flow. Supplied inputs: face, alpha. Next: none (closed).

## §8 T1248 — native covariance and the both-isotype premise

*CONDITIONAL (allowed, not selected; premise sharpened)*

All 14 native colour-commuting operators (D0, Psi, Psi^-1, S, J, Gamma, fluctuations) are block diagonal in the isotypes (Schur): covariance allows the whole 6-dimensional su(2)_s + su(2)_t. The 6 transported octonion multiplications mix the isotypes but do not commute with J; the O-linear maps on M_+ form a 4-dimensional M_2(Q) whose h-skew part is 1-dimensional (the antisymmetrised gluing generator e_2), contains no compact su(2), lies in the diagonal and acts on both isotypes. Hence the both-isotype premise is equivalent to 'the weak algebra contains the native O-linear gluing generator', which CDT dynamics does not derive. Face 3 rejected (transport needs Q(sqrt 6)).

Operations: `native-weak-covariance`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1241PlusSession53Test.t1247t1248DiagonalWeakGraphAndCovariance`. Control: JUnit flow + Schur ranks. Supplied inputs: face, alpha. Next: derive the gluing-generator premise (B53-3).

## §9 T1249 — chiral spectrum of the four-copy carrier

*PROVEN_AND_IMPLEMENTED*

Blocks (rank, colour, weak, chirality, complex dim, y on (3,1)): q+ (12, 3, 2, +, 6, 1), l+ (4, 1, 2, +, 2, -3), q-sigma (6, 3, 1, -, 3, 4), q-tau (6, 3, 1, -, 3, -2), l-sigma (2, 1, 1, -, 1, 0), l-tau (2, 1, 1, -, 1, -6): one SM-like family (comparison only). 4 weak doublets (Witten parity even); flavour commutant 20; Gamma commutes with the gauge action.

Operations: `p1-chiral-spectrum-tensors`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1241PlusSession53Test.t1249t1250t1251SpectrumRayOrientation`. Control: tools/test_task1241_plus_independent.py (anomaly sums and Dynkin sums from the block table). Supplied inputs: face, alpha, ray label (p, q). Next: none (closed).

## §10 T1250 — hypercharge-ray selector

*NO_GO (scoped: S-invariant native selectors); BLOCKED on an S-odd (OP20) datum*

The swap S commutes with colour, J, Gamma, D0, preserves weak, fluctuations and the form, and acts on the plane as (p, q) -> (-p, q). Five native selectors (anomalies, per-chirality traces, Majorana neutrality, Higgs charge |p|, kernel order) are S-invariant; none singles out one ray with p q != 0 (Majorana rays (3, 1), (-3, 1) exchanged by S, kernel orders 6, 6).

Operations: `hypercharge-ray-selector`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1241PlusSession53Test.t1249t1250t1251SpectrumRayOrientation`. Control: JUnit flow. Supplied inputs: face, alpha. Next: an S-odd native invariant (B53-4).

## §11 T1251 — orientation invariants for OP20

*BLOCKED_WITH_EXACT_REASON (no native S-odd invariant found)*

eta(theta) = 1 - 2 theta is orientation-odd, but the native spin structures (theta = 0, 1/2) give eta = 0; Tr D0 = 0, D0^2 = 1, eta(D0) = 0, index(D0) = 0; all 155 S-odd traces of words of length <= 4 in {Gamma, D0, J, Y(T3R)} vanish. OP20 stays unresolved: a non-native holonomy theta would be supplied.

Operations: `orientation-eta-invariant`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1241PlusSession53Test.t1249t1250t1251SpectrumRayOrientation`. Control: tools/test_task1241_plus_independent.py (Hurwitz eta). Supplied inputs: theta, face, alpha. Next: longer words / non-trivial fibre holonomy (B53-4).

## §12 T1252 — recursive KK Dirac operator (two steps, twisted torus)

*PROVEN_AND_IMPLEMENTED*

Exact symbolic identities for D -> D-1 -> D-2 with radions m_1, m_2, KK vectors A, B, twist C: D^2 = D_{M,a}^2 + D_F^2 + X with a = k_1 A + k_2 (B - C A), kappa_1 = k_1 - C k_2, D_F^2 = -(kappa_1^2 m_1^2 + k_2^2 m_2^2), X = J sum gamma_mu (eps_1 kappa_1 gamma_3 d m_1 + eps_2 k_2 gamma_4 d m_2); {Gamma, D} = 0 for arbitrary fields; volume element = eps_1 eps_2 Gamma.

Operations: `recursive-kk-dirac`. Source: `groupimp/src/main/java/mathematics/topology/SpinorCompactification.java`. Test: `Task1241PlusSession53Test.t1252t1253RecursiveKKDirac`. Control: Session52 sympy KK control family. Supplied inputs: k1, k2, eps1, eps2, C, fields. Next: none (closed).

## §13 T1253 — status of hypothesis H

*PROVEN_AND_IMPLEMENTED (H replaced by the generalized identity); H itself CONDITIONAL*

H holds iff kappa_1 d m_1 = 0, k_2 d m_2 = 0 and F(a) = 0; the twist generates flux (kappa_1 = 0 example: F_12 constant 1, H fails). The chiral grading survives without H, so the DAG node 'product Dirac H' is closed by the generalized identity and the dynamical content moves to radion stabilisation (T1254).

Operations: `recursive-kk-dirac`. Source: `groupimp/src/main/java/mathematics/topology/SpinorCompactification.java`. Test: `Task1241PlusSession53Test.t1252t1253RecursiveKKDirac`. Control: JUnit flow. Supplied inputs: none. Next: radion stabilisation (B53-5).

## §14 T1254 — radion potential classification

*NO_GO (scoped: one-loop native content, Lambda >= 0)*

V(s) = Lambda s^2 + C s^p, p = d(d-1); native N_B = 45, N_F = 64 (d = 4): C_per/kappa = 19, C_anti/kappa = -105. A minimum exists iff Lambda < 0 and C > 0 and is always AdS; with Lambda >= 0 (the RVM sign) none exists for either spin structure; antiperiodic + Lambda > 0 gives a maximum (s*^10 = 1/630). Lambda = -1 periodic: minimum at s*^10 = 1/114.

Operations: `radion-potential-classification`. Source: `groupimp/src/main/java/mathematics/topology/FibreDiracSpectrum.java`. Test: `Task1241PlusSession53Test.t1254t1255RadionAndFreezing`. Control: certified root bracketing in the op. Supplied inputs: face, alpha, d, Lambda, kappa. Next: a stabiliser beyond one loop or a supplied Lambda < 0 (B53-5).

## §15 T1255 — fibre freezing

*NO_GO (scoped: traceless native Casimir stress)*

With rho_C, p_base = -rho_C, p_fibre = (n+1) rho_C a static fibre needs Lambda* = -n(n+1) rho_C / 2 and H^2 = kappa (Lambda* + rho_C)/(n(n-1)/2): rho_C > 0 (the stable radion sign) gives H^2 < 0; rho_C < 0 gives a real de Sitter base but the radion maximum. No static fibre with stable radion and real de Sitter base.

Operations: `fibre-freezing-condition`. Source: `groupimp/src/main/java/mathematics/topology/RunningVacuumDynamics.java`. Test: `Task1241PlusSession53Test.t1254t1255RadionAndFreezing`. Control: tools/test_task1241_plus_independent.py (symbolic Einstein tensor for n = 2, 3, 4). Supplied inputs: n, kappa, Lambda, rho_C. Next: none at one loop.

## §16 T1256 — flux availability at a single step

*OPEN (scoped NO_GO for one step)*

b_2(S^1) = 0: a single D -> D-1 step has no flux to stabilise the radion; b_2(T^2) = 1 only after two steps (T1252 shows the twist generates flux there), so flux stabilisation needs a two-step analysis with a quantised flux (which would be supplied).

Operations: `radion-potential-classification`. Source: `groupimp/src/main/java/mathematics/topology/FibreDiracSpectrum.java`. Test: `Task1241PlusSession53Test.t1254t1255RadionAndFreezing`. Control: none. Supplied inputs: none. Next: two-step flux potential.

## §17 T1257 — cascade entropy release

*PROVEN_AND_IMPLEMENTED (scoped mode-count model)*

r_j = 1/(2 floor(Lambda L_j) + 1); the final ratio is the order-independent product but the number of executed steps depends on the order (chi = 3, L = (1/2, 1, 2): product 1/15, steps 1..3 over the 6 orders; chi = 10, L = (1, 3, 1/2): 1/21, 2..3); Lambda L < 1 releases nothing (re-trigger). No confluence: the stopping dimension is not determined (F53-9).

Operations: `cascade-entropy-release`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationHierarchy.java`. Test: `Task1241PlusSession53Test.t1257t1258t1259CascadeHolonomyIndex`. Control: tools/test_task1241_plus_independent.py (permutation brute force). Supplied inputs: chi, Lambda, L_j. Next: a confluent stopping rule (B53-10).

## §18 T1258 — centroid order-three holonomy

*PROVEN_AND_IMPLEMENTED; NO_GO for families from it*

At face 5, alpha 3/4: J^2 = -12, class(-gamma) = 3, Q(sqrt -3) has 6 roots of unity; Omega = (-1 + J/2)/2 has Omega^3 = 1, commutes with colour, weak, J, Gamma, D0 and the fluctuations, minimal polynomial x^2 + x + 1, no rational eigenvector: it acts as the scalar omega on the Q(J)-module and cannot split or permute families. Roots of unity per type at alpha = 3/4: 2, 6, 6, 2.

Operations: `centroid-unit-holonomy`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1241PlusSession53Test.t1257t1258t1259CascadeHolonomyIndex`. Control: tools/test_task1241_plus_independent.py (companion-matrix check). Supplied inputs: face, alpha. Next: none.

## §19 T1259 — equivariant family index

*NO_GO (scoped: zero-flux Z_n holonomy on T^2, n = 2, 3, 4, 6)*

Invariant Dolbeault index for every character computed by cohomology weights and by Atiyah-Bott in exact Q(i, sqrt 3) arithmetic: values 1 (trivial character), -1 (chi = lambda^-1), 0 otherwise; max |index| = 1; det(1 - g) = 4, 3, 2, 1 fixed points (not an index). A flux M gives index M: three families would equal a supplied flux.

Operations: `equivariant-family-index`. Source: `groupimp/src/main/java/mathematics/crystallography/IntegralLatticeGroups.java`. Test: `Task1241PlusSession53Test.t1257t1258t1259CascadeHolonomyIndex`. Control: tools/test_task1241_plus_independent.py (complex-character Atiyah-Bott). Supplied inputs: n, m, M. Next: a native flux quantum (B53-6).

## §20 T1260 — Yukawa structure

*PROVEN_AND_IMPLEMENTED (scoped: one family, degenerate)*

Derived n_f = 1 (max |index|); D0^2 = 1 gives one singular value in each of the 4 Yukawa blocks; no hierarchy without species-dependent zero modes.

Operations: `p1-flavour-structure`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1241PlusSession53Test.t1260t1261Flavour`. Control: JUnit flow. Supplied inputs: face, alpha. Next: species-dependent zero modes.

## §21 T1261 — CP violation and mixing

*NO_GO (scoped: n_f = 1)*

n_f = 1: 0 mixing angles, 0 CP phases, Jarlskog 0 exactly.

Operations: `p1-flavour-structure`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1241PlusSession53Test.t1260t1261Flavour`. Control: closed form. Supplied inputs: face, alpha. Next: requires generations (B53-6).

## §22 T1262 — 2D CDT slice ensemble

*NUMERICAL; BLOCKED_WITH_EXACT_REASON (native N)*

Marked-loop transfer kernel K(a, b) = sqrt(ab) g^(a+b) C(a+b, a)/(a+b), g = 1/2 - delta: <l> = 2.0656, 4.0316, 8.0157 at delta = 1/16, 1/64, 1/256 (L = 600); <l> sqrt(delta) -> 0.501; local exponents 0.482, 0.496 -> 1/2. The slice size is a continuum-limit variable set by the distance from criticality, not a native integer (F53-10).

Operations: `cdt2d-slice-ensemble`. Source: `groupimp/src/main/java/mathematics/topology/RunningVacuumDynamics.java`. Test: `Task1241PlusSession53Test.t1262Cdt2dSliceEnsemble`. Control: tools/test_task1241_plus_independent.py (numpy eigh of the same kernel). Supplied inputs: delta, L. Next: a renormalisation condition fixing N (B53-7).

## §23 T1263 — causal torus continuum test

*PROVEN_COMPUTER_ASSISTED (regular torus) + NUMERICAL (random causal words)*

Regular causal torus = triangular lattice: exact spectrum, lambda_1 = 4(1 - cos(2 pi/M)), certified rational enclosure of lambda_1 M^2 (N = 8: [74.89, 74.98], -> 8 pi^2), level ratio 2.707 (N = 8), 2.866 (N = 12) -> 3, Betti (1, 2, 1) exactly over Q. Random causal words (3 seeds): lambda_1 N^2 ~ 41.3 (N = 8), 41.5 (N = 12): a different constant, i.e. the continuum constant depends on the ensemble.

Operations: `causal-torus-continuum`. Source: `groupimp/src/main/java/mathematics/topology/RunningVacuumDynamics.java`. Test: `Task1241PlusSession53Test.t1263t1264CausalTorusContinuum`. Control: tools/test_task1241_plus_independent.py (numpy Laplacian, sympy ranks). Supplied inputs: N, T, seeds. Next: ensemble average with CDT weights (B53-7).

## §24 T1264 — Kahler-Dirac index on the torus

*NO_GO (scoped: continuum torus carries no chiral index)*

chi = V - E + F = 0 exactly, so the Hodge-Dirac index even -> odd is 0: chirality cannot come from the continuum limit of the 2D torus.

Operations: `causal-torus-continuum`. Source: `groupimp/src/main/java/mathematics/topology/RunningVacuumDynamics.java`. Test: `Task1241PlusSession53Test.t1263t1264CausalTorusContinuum`. Control: tools/test_task1241_plus_independent.py. Supplied inputs: none. Next: none.

## §25 T1265 — OP11 data and resolver v14 (git 4c23fdd)

*BLOCKED_WITH_EXACT_REASON*

Commit 4c23fdd is absent from all 270 commits reachable from the 6 heads and 19 pull refs of rakovpublic/algebraphysicsflows (fetched 2026-12-13); the GitHub commits API returns HTTP 422 for 4c23fdd; no file in 4473b80 contains the OP11 data vector, covariance or the v14 resolver (only status text).

Operations: none. Source: `git history`. Test: `none`. Control: git rev-list --all. Supplied inputs: none. Next: obtain the OP11 inputs (B53-1).

## §26 T1266 — non-Abelian BV antifield data

*PARTIALLY_PROVEN*

Plane (two abelian factors): dim g 13, centre 2 (= H^{-2,n}), [g, g] 11, 2 simple ideals, Jacobi and representation exact, Sym^3(g)^g 9; rigid algebra R of dim 4, R cap g 1, 3 nontrivial global symmetries, 6 antifield-dependent ghost-number-one candidates C^A j_Delta; all antifield-independent candidate coefficients zero (T1267). Ray (3, 1): dim g 12, centre 1, R 4, R cap g 0, 4 candidates. Abelian jet control (n = 2, w = 2, g = 1) agrees. Non-Abelian jet isomorphisms are cited (BBH), not recomputed.

Operations: `p1-bv-antifield-nonabelian`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java`. Test: `Task1241PlusSession53Test.t1266BVAntifieldNonAbelian`. Control: Session51 BV engine (control row). Supplied inputs: face, alpha, p, q. Next: jet-level non-Abelian computation (B53-8).

## §27 T1267 — local anomaly tensors

*PROVEN_AND_IMPLEMENTED*

All 455 symmetric components d(a, b, c) on 13 generators (colour, weak, T3R, BL) and all gravitational components vanish exactly; abelian legs enter linearly, so every ray of the plane is anomaly free.

Operations: `p1-chiral-spectrum-tensors`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1241PlusSession53Test.t1249t1250t1251SpectrumRayOrientation`. Control: tools/test_task1241_plus_independent.py (anomaly sums from the block table). Supplied inputs: face, alpha. Next: none (closed).

## §28 T1268 — Higgs spectral potential

*CONDITIONAL (moments supplied)*

Along Phi = sum of the 8 fluctuation basis elements (Gamma-odd, colour- and J-commuting, weak-covariant): Tr(D0 + t Phi)^2 = 32 + 768 t^2, Tr(D0 + t Phi)^4 = 32 + 1536 t^2 + 15232 t^4 (bounded below), linear terms 0 (D0 critical). V_2 = -768 f_2 + 768 f_0: symmetry breaking along the ray iff f_2 > f_0 - a ratio of spectral moments that is not native.

Operations: `p1-higgs-spectral-potential`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java`. Test: `Task1241PlusSession53Test.t1268t1269HiggsAndCouplings`. Control: exact interpolation (JUnit). Supplied inputs: face, alpha, f2, f0. Next: native moment ratio (B53-9).

## §29 T1269 — gauge kinetic terms and one-loop running

*PROVEN_AND_IMPLEMENTED (exact one-family coefficients); abelian part ray dependent*

su(3), su(2) read from dimensions; Weyl index sums I_3 = I_2 = 2, so g_3 = g_2 at the cutoff; b_3 = -29/3, b_2 = -35/6 (one family + one Higgs doublet; SM three-family -7, -19/6 not reproduced); I_Y = 8 p^2 + 48 q^2, b_Y = 6 p^2 + 32 q^2 on the unselected ray; 9 supplied/conditional parameters remain.

Operations: `p1-gauge-coupling-flow`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java`. Test: `Task1241PlusSession53Test.t1268t1269HiggsAndCouplings`. Control: tools/test_task1241_plus_independent.py (Dynkin sums from the block table). Supplied inputs: face, alpha. Next: ray + generations.

## §30 T1270 — P1 dependency graph (final)

*PROVEN_AND_IMPLEMENTED (graph); P1 NOT complete*

29 nodes, 48 edges, acyclic, longest chain 10; derived 7, conditional 11, supplied 0, no-go 6, blocked/open 5. 'Product Dirac H' is now derived (generalized identity, T1253) and 'DA/O carrier' derived via W_+ (T1243); the bridge is NO_GO over Q (T1245). Minimum unresolved vertex cut 6: {u(1) ray, BRST/BV, Higgs, generations, slice size N, RVM/KK matching}; closing H moved the cut onto its downstream nodes (Higgs, BV, RVM matching). 4D action node not closed; 0/36 gates.

Operations: `p1-derivation-graph-53`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java`. Test: `Task1241PlusSession53Test.t1242t1270DerivationGraph`. Control: tools/test_task1241_plus_independent.py (exhaustive subset search, cut {6, 13, 14, 16, 19, 20}). Supplied inputs: face, alpha. Next: close one cut node.
