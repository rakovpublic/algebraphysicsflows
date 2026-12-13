# TASK1211+ mathematical results (Session 52, T1211–T1240)

Input HEAD `5128d81ca5f7a52a5a7c61d84416b19f63252b3f`. Session51 source IS on the remote: 5128d81 (parent 27d8d44; placeholder author "Your Name", message "upd", unsigned). Its tree equals the Session51 local commit 69f5b67 plus a root pax_global_header (the Session46 git-archive header, comment=087dd0b...), removed again in Session52. Session51 "committed locally / not pushed" is stale as current provenance (historical text kept, no history rewritten).

**SM NOT_DERIVED; P1 OPEN (minimum unresolved cut 4); P2–P6 OPEN; 0/36 gates.** Theme: P1 (CDT–DA/O) Standard Model convergence. All results are computed by registered `CCDRFinitePath.*` operations (companion class `CCDRFinitePathSession52Operations`), reached through typed flows in `DAOModuleFlow`, tested in `Task1211PlusSession52Test` (JUnit) with independent controls in `tools/test_task1211_plus_independent.py`. SM values (3/8, Z6, charges of the SM ray) appear only as comparisons on computed outputs, never as inputs.

## §1 T1211 — toolchain, provenance and baseline

*PROVEN_AND_IMPLEMENTED (verification record)*

Toolchain: OpenJDK 17.0.21.1 (Temurin) at /tmp/ccdr-java-toolchain/jdk, Maven 3.9.11 (JAVA_HOME set explicitly), Python 3.14.4, sympy 1.14.0. Baseline on 5128d81 (tree = Session51 commit 69f5b67 + pax header): Python 592 tests OK (2119 s); fresh Maven clean verify stopped at 101/284 suites (631 tests, 0 failures, 0 errors) to free CPU for the final run, the Session51 record on the identical tree being BUILD SUCCESS 2102 tests / 284 suites. Provenance: 5128d81 = Session51 commit 69f5b67 + root pax_global_header (removed again). Remote commit unsigned, placeholder author; no check runs or workflows: CI_NOT_RUN.

Operations: none. Source: `TASK1211_PLUS_VERIFICATION_SUMMARY.json`. Test: `none`. Control: none. Supplied inputs: none. Next: none (closed).

## §2 T1212 — P1 dependency graph

*PROVEN_AND_IMPLEMENTED (graph); P1 NOT complete*

Proof-dependency DAG from the native CDT carrier to the 4D effective action: 22 nodes, 38 edges, acyclic, longest chain 9. Node statuses recomputed from the Session52 operations at face 5, alpha 3/4: derived 5, conditional 11, supplied 0, falsified/no-go 3, blocked/open 3. Minimum unresolved vertex cut (unit capacity on unresolved non-sink nodes, max-flow) = 4: {CDT-DA/O bridge, product Dirac H, generations, physical slice size N}. 12 hidden SM inputs located in the historical Dixon dictionary (T1214).

Operations: `p1-derivation-graph`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java`. Test: `Task1211PlusSession52Test.t1224t1212t1239BrstGraphAction`. Control: tools/test_task1211_plus_independent.py (brute-force minimum vertex cut over subsets). Supplied inputs: face, alpha. Next: close one cut node (bridge field, H, generations or N).

## §3 T1213 — CDT-to-DA/O module bridge

*NO_GO over Q (scoped); CONDITIONAL over Q(sqrt(gamma))*

The four-copy CDT carrier M (32 real) is not isomorphic to the 16-dim Dixon ideal (dimensions); the comparison is with its coherent + sector M_+ (16 real). Both carry colour su(3) with 4 singlets + 12 triplet coordinates, colour commutant dimension 24, C(J) dimension 16, and every real invariant agrees. But J^2 = -12 on M_+ (causal type 2 carrier, gamma(3/4) = -12) versus J^2 = -1 on the Dixon ideal: square classes 3 vs 1, so no Q-linear colour- and J-intertwining isometry exists. Closed forms gamma_k(alpha) give square classes 2, 3, 3, 2 for causal types 1-4 whenever the Euclidean determinant is a square; never 1. Fix: extend scalars to Q(sqrt(gamma)) (CONDITIONAL).

Operations: `cdt-dao-module-bridge`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1211PlusSession52Test.t1213t1217BridgeAndWeak`. Control: tools/test_task1211_plus_independent.py (scalar squares from the matrix fixture; closed-form gamma_k on a 199-point alpha grid). Supplied inputs: face, alpha. Next: a native reason for the scalar field Q(sqrt 3).

## §4 T1214 — Dixon input-origin audit

*PROVEN_AND_IMPLEMENTED (audit; FALSIFIES the historical dictionary as derived input)*

Line by line: O e (8), (C x O) e (8), the principal left ideal of the even Dixon block (32) and A e (64) are native; the historical 16-span is i_C-closed (Q(i)-rank 8) but is NOT a left ideal. All 8 J-pairs join different supplied hypercharges; the supplied Y and T3 do not commute with J; 4 colour labels of the dictionary contradict the derived colour action. Left H acts on both isotypes of the 32-dim principal ideal; the 16-span is not H-invariant. Hence Y, T3 and the colour labels were inputs, not consequences (12 hidden SM inputs).

Operations: `dixon-input-origin-audit`. Source: `groupimp/src/main/java/mathematics/numbers/DixonMinimalLeftIdeal.java`. Test: `Task1211PlusSession52Test.t1214DixonInputOriginAudit`. Control: tools/test_task1211_plus_independent.py (own Cayley-Dickson Dixon algebra: left-ideal ranks 8 / 8 / 32). Supplied inputs: quaternion unit q. Next: none (closed).

## §5 T1215 — colour representation

*PROVEN_AND_IMPLEMENTED*

The octonion derivations fixing the complex unit l give su(3) (dimension 8, re-derived). On the 16-dim ideal: 4 singlets and 12 = 3 + 3bar coordinates of one J-type; independent derivation of the colour generators reproduces the historical span. Casimir 2/3 on the ideal vs 4/3 on O: the ratio 2 is the inverse trace-form ratio (a normalisation), not a different representation; no 4/3 insertion is needed.

Operations: `colour-representation-certificate`. Source: `groupimp/src/main/java/mathematics/numbers/RestrictedColorStabilizer.java`. Test: `Task1211PlusSession52Test.t1215t1216ColourAndCommutant`. Control: tools/test_task1211_plus_independent.py (derivations of O fixing e_l: 8; control fixing 1: 14 = g2). Supplied inputs: none. Next: none (closed).

## §6 T1216 — independent colour commutant

*PROVEN_AND_IMPLEMENTED*

Colour commutant C of the ideal recomputed by a separate sparse system: dim C = 24, compact part k = C cap so(G) of dimension 10, associative centre 3 with 2 primitive central idempotents (ranks 4 singlet, 12 triplet), Lie centre of k = 1 (J on the triplets), [k, k] = 9 = three su(2) ideals (agrees with the historical model 24/10/1/9). Comm(colour, J) = 16, k_J = 8. su(2)_a (singlet support, not J-commuting, contains J_s), su(2)_b (singlet support, J-commuting), su(2)_c (triplet support, J-commuting): no ideal acts on both isotypes; the J-commuting compact part is su(2)_s + su(2)_t + u(1)^2 and Hom(su(2)_s, su(2)_t) has a single inner class. The supplied weak swap and the supplied Y are NOT in Comm(colour).

Operations: `independent-colour-commutant`. Source: `groupimp/src/main/java/mathematics/numbers/DAOCommutantDerivation.java`. Test: `Task1211PlusSession52Test.t1215t1216ColourAndCommutant`. Control: tools/test_task1211_plus_independent.py (commutant dimensions 24 / 16 / 4 and singlet count 4 from the fixture by Fraction elimination). Supplied inputs: none. Next: none (closed).

## §7 T1217 — weak-factor selection

*CONDITIONAL (carrier); NO_GO (Dixon ideal-based)*

No ideal of the Dixon colour commutant acts on both isotypes: an ideal-based weak selection is impossible. On the CDT carrier the weak factor is the diagonal of su(2)_s + su(2)_t in k_J, unique up to inner conjugation once 'one factor acting on both isotypes' is supplied (by the P1 gluing); it is not an ideal.

Operations: `weak-factor-selection`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1211PlusSession52Test.t1213t1217BridgeAndWeak`. Control: tools/test_task1211_plus_independent.py (C(J, weak) dimension 4 on the CDT + sector). Supplied inputs: face, alpha. Next: derive the both-isotype requirement natively.

## §8 T1218 — charge plane and rays

*PROVEN_AND_IMPLEMENTED (plane); ray NOT selected*

The J-, colour- and weak-commuting u(1) directions form the plane P = span(T3R, B-L). Integer charges and global kernel per ray: (3,1) -> [1,-3,4,-2,0,-6], kernel 6; (1,0) -> 1; (0,1) -> 3; (-3,1) -> 6; (1,1) -> 2; (2,-5) -> 1. Flavour centraliser dimension 20.

Operations: `p1-charge-ray-certificate`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1211PlusSession52Test.t1218t1223ChargeRays`. Control: tools/test_task1211_plus_independent.py (direct block charges and kernel enumeration). Supplied inputs: face, alpha, p, q. Next: a native ray selector.

## §8 T1219 — anomalies on P

*PROVEN_AND_IMPLEMENTED (scoped NO_GO for anomaly selection)*

All local anomalies (SU(3)^2 U(1), SU(2)^2 U(1), grav U(1), U(1)^3) vanish for every ray: the binary cubic on P is identically zero. Four weak doublets: Witten parity even. Anomaly cancellation therefore does not select the hypercharge ray.

Operations: `p1-charge-ray-certificate`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1211PlusSession52Test.t1218t1223ChargeRays`. Control: tools/test_task1211_plus_independent.py (sympy: cubic identically 0; 80 integer rays). Supplied inputs: p, q. Next: none (closed).

## §9 T1220 — product Dirac hypothesis H

*PROVEN_AND_IMPLEMENTED (H iff constant radion and zero flux; sign not fixed)*

One-dimensional KK reduction on R^2 x S^1: D^2 = D_M^2 + D_F^2 + cross term with cross term = eps k Jc sum_mu gamma_mu gamma_3 d_mu m and a flux term; the Pythagorean product hypothesis H holds iff dm = 0 (constant radion) and F = 0. gamma_3 = gamma_1 gamma_2 Jc; the sign eps is the total-space orientation and is NOT fixed by H.

Operations: `product-dirac-kk-derivation`. Source: `groupimp/src/main/java/mathematics/topology/SpinorCompactification.java`. Test: `Task1211PlusSession52Test.t1220t1221t1238ProductDiracAndIndex`. Control: tools/test_task1211_plus_independent.py (sympy operator identity with generic m, A1, A2). Supplied inputs: k, eps, jets of m, A1, A2. Next: native constant radion (B52-4) and orientation (B52-3).

## §10 T1221 — orientation index tower

*PROVEN_AND_IMPLEMENTED*

For the graded product tower of fold chains the chiral index is prod_j s_j, refinement invariant, with one independent orientation bit per step; |index| = 1, never 3. Examples: (2;2,2;1,-1) index -1; (3;1,2,1;1,1,-1) dims 22 x 23.

Operations: `fold-orientation-index-tower`. Source: `groupimp/src/main/java/mathematics/topology/SpinorCompactification.java`. Test: `Task1211PlusSession52Test.t1220t1221t1238ProductDiracAndIndex`. Control: tools/test_task1211_plus_independent.py (independent block order; refinement N -> N+1). Supplied inputs: k, N_j, s_j. Next: native orientation datum (OP20).

## §8 T1222 — global gauge group

*PROVEN_AND_IMPLEMENTED*

The kernel of (colour centre x weak centre x U(1)_y) acting on the carrier is Z6 exactly for p = +-3q (the SM-like rays) and smaller for the others tested ((1,0): 1, (0,1): 3, (1,1): 2, (2,-5): 1); Z6 is a comparison, not a native selector.

Operations: `p1-charge-ray-certificate`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1211PlusSession52Test.t1218t1223ChargeRays`. Control: tools/test_task1211_plus_independent.py (kernel enumeration). Supplied inputs: p, q. Next: none (closed).

## §8 T1223 — Majorana admissibility

*PROVEN_AND_IMPLEMENTED*

Neutral Majorana self-pairing of the lepton singlet is possible only for p = +-3q (the two rays exchanged by S); the real structure alone does not select the sign.

Operations: `p1-charge-ray-certificate`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1211PlusSession52Test.t1218t1223ChargeRays`. Control: none (exact charge zero test). Supplied inputs: p, q. Next: native S-odd datum.

## §11 T1224 — BRST data

*PARTIALLY_PROVEN*

g = su(3) + su(2) + u(1)_y: dim 12, centre 1, derived 11, 2 simple ideals; s^2 = 0 on ghosts and matter (Jacobi, representation) verified; chiral action; dim Sym^3(g)^g = 4; Betti numbers [1,1,0,2,2,1,2]; symmetrised chiral anomaly tensor 0, mixed gravitational 0; rigid symmetry algebra dimension 4; Abelian Session51 control survives. Non-Abelian antifield-dependent jet classes beyond the rigid sector are OPEN.

Operations: `p1-brst-cohomology`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java`. Test: `Task1211PlusSession52Test.t1224t1212t1239BrstGraphAction`. Control: tools/test_task1211_plus_independent.py (Poincare polynomial). Supplied inputs: face, alpha, p, q. Next: non-Abelian antifield jet cohomology (B52-7).

## §12 T1225 — Higgs from D0

*CONDITIONAL (Higgs doublet derived; ray unselected)*

D0 connects 4 (left, right) block pairs, each a colour-equal weak doublet -> singlet: one Higgs doublet with charge |Delta| = |p| for every ray; 8 inner fluctuations, Gamma-odd, colour- and J-commuting. Hypercharge normalisation kappa = 1/(2|Delta|) from the requirement that an unbroken Q annihilates a Higgs component.

Operations: `p1-higgs-yukawa-gauge`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1211PlusSession52Test.t1225t1230HiggsYukawaGauge`. Control: tools/test_task1211_plus_independent.py (charges |Delta| on every pair). Supplied inputs: face, alpha, p, q. Next: native ray selector.

## §12 T1226 — Higgs vacuum

*CONDITIONAL*

Spectral potential -a|H|^2 + b|H|^4 with a, b > 0 has a minimum on a sphere (moments f0, f2 supplied); unbroken generators after breaking: colour + one u(1) (9) for Delta != 0; (0,1) gives Delta = 0 and 12 unbroken: the vacuum does not constrain (p, q) beyond Delta != 0.

Operations: `p1-higgs-yukawa-gauge`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1211PlusSession52Test.t1225t1230HiggsYukawaGauge`. Control: none. Supplied inputs: f0, f2. Next: native spectral moments.

## §13 T1227 — flag holonomy and generations

*NO_GO (scoped: r <= 4, |entries| <= 1)*

Flag-preserving (upper-triangular) integral holonomies: r = 3, B = 1: 216 matrices, 48 of finite order, all involutions, none of order 3, 40 non-diagonal; r = 4, B = 1: 11664 / 464 / 464. A flag-compatible Z3 (and thus a net 3 from holonomy) is impossible; the order-3 permutation needs a non-flag holonomy.

Operations: `flag-holonomy-exponent`. Source: `groupimp/src/main/java/mathematics/crystallography/IntegralLatticeGroups.java`. Test: `Task1211PlusSession52Test.t1227t1235t1236HolonomyFibreTrigger`. Control: tools/test_task1211_plus_independent.py (brute-force census; charpoly of the 3-cycle). Supplied inputs: r, B. Next: non-flag holonomy or native Z3 (B52-5).

## §12 T1228 — Yukawa / flavour

*PROVEN_AND_IMPLEMENTED (scoped: one generation, degenerate)*

D0^2 is scalar (Tr D0^2 = 32 = Tr D0^4): one Yukawa singular value, quark = lepton, up = down; generation multiplicity N = 1 on every block; Jarlskog 0; no CP phase.

Operations: `p1-higgs-yukawa-gauge`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1211PlusSession52Test.t1225t1230HiggsYukawaGauge`. Control: none. Supplied inputs: face, alpha. Next: species-dependent native data (B52-6).

## §12 T1229 — CP and mixing

*PROVEN_AND_IMPLEMENTED (scoped NO_GO for CP violation at N = 1)*

With N = 1 the number of physical CP phases (N-1)(N-2)/2 is 0 and the Jarlskog invariant vanishes identically.

Operations: `p1-higgs-yukawa-gauge`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1211PlusSession52Test.t1225t1230HiggsYukawaGauge`. Control: none (closed form). Supplied inputs: none. Next: three generations first.

## §12 T1230 — gauge couplings

*CONDITIONAL (ray dependent)*

At the cutoff g3 = g2; sin^2 theta = Tr T3^2/Tr Q^2 = 1/(2 + 6 (q/p)^2): 3/8 for (3,1) (comparison only), 1/2 for (1,0), 1/8 for (1,1). One-loop b3 = -29/3, b2 = -35/6, b_Y = 43/18 (native content: one generation, one doublet). No measured coupling used.

Operations: `p1-higgs-yukawa-gauge`. Source: `groupimp/src/main/java/mathematics/topology/CDTChiralCompletion.java`. Test: `Task1211PlusSession52Test.t1225t1230HiggsYukawaGauge`. Control: tools/test_task1211_plus_independent.py (closed form and b coefficients). Supplied inputs: p, q. Next: native ray selector.

## §14 T1231 — slice spectral scaling

*NUMERICAL*

Uniform 1-4 refinement of the boundary of the 4-simplex: lambda1 N0^(2/3) = 14.62, 17.67, 28.53, 50.12 for N3 = 5, 20, 80, 320 (N0 = 5, 10, 30, 110), max degree 4, 8, 20, 56; Regge radius 0.437, 0.689, 1.69, 5.71 vs volume radius 0.31, 0.49, 0.78, 1.24: no continuum scaling under this refinement; physical N BLOCKED.

Operations: `slice-spectral-scaling`. Source: `groupimp/src/main/java/mathematics/topology/RunningVacuumDynamics.java`. Test: `Task1211PlusSession52Test.t1231t1234t1237RvmSliceCasimir`. Control: none. Supplied inputs: levels. Next: native slice size N (B52-8).

## §2 T1232 — gate recomputation

*PROVEN_AND_IMPLEMENTED*

The 36-gate statuses are recomputed through the DAG of T1212; no gate passes natively: 0/36.

Operations: `p1-derivation-graph`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java`. Test: `Task1211PlusSession52Test.t1224t1212t1239BrstGraphAction`. Control: none. Supplied inputs: none. Next: none.

## §15 T1233 — OP11 refit

*BLOCKED_WITH_EXACT_REASON*

The OP11 data vector, covariance and the v14 resolver (git 4c23fdd) are still absent from the repository (searched: no data/, no covariance file, no resolver); the Session51 GLS interface (op11-refit-interface) is unchanged.

Operations: none. Source: `groupimp/src/main/java/mathematics/topology/RunningVacuumDynamics.java`. Test: `none`. Control: none. Supplied inputs: none. Next: supply OP11 data, covariance and resolver (B52-1).

## §16 T1234 — evolving-fibre RVM

*PROVEN_AND_IMPLEMENTED*

Bianchi-I in D = n + 2 with evolving fibre: the Bianchi identity of the field equations is exact. A frozen fibre requires p_f = (n p - rho)/(n - 1); pure vacuum would need -(n+1)/(n-1) rho, so the vacuum cannot freeze the fibre; dust needs negative p_f.

Operations: `evolving-fibre-dynamics`. Source: `groupimp/src/main/java/mathematics/topology/RunningVacuumDynamics.java`. Test: `Task1211PlusSession52Test.t1231t1234t1237RvmSliceCasimir`. Control: tools/test_task1211_plus_independent.py (sympy Bianchi identity N = 2, 3, 4; frozen-fibre relation). Supplied inputs: n, kappa, H, H_f, jets, rho, p, Lambda. Next: native fibre stabiliser (B52-4).

## §17 T1235 — native fibre algebra flags

*PROVEN_AND_IMPLEMENTED*

The fibre-compatible symmetry algebra of the P1 carrier: dimension 13, [g, g] = 11 perfect, not solvable, centre 2; ideals of dimension 8 and 3; the torus part admits 3! = 6 one-at-a-time orders.

Operations: `p1-fibre-algebra-flags`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationHierarchy.java`. Test: `Task1211PlusSession52Test.t1227t1235t1236HolonomyFibreTrigger`. Control: none. Supplied inputs: face, alpha, k. Next: none (closed).

## §18 T1236 — area-law entropy release

*BLOCKED_WITH_EXACT_REASON (stopping dimension)*

With S = A/(4G) and A, G both scaling as 1/L per step, S is KK invariant (7/8 in the example) and dS = 0 at every step: the cascade does not stop. A stopping dimension needs non-native matter entropy.

Operations: `area-law-entropy-release`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationHierarchy.java`. Test: `Task1211PlusSession52Test.t1227t1235t1236HolonomyFibreTrigger`. Control: tools/test_task1211_plus_independent.py (KK invariance). Supplied inputs: D, G, A, L, rho, V, k. Next: native matter entropy (B52-9).

## §19 T1237 — native Casimir radion

*NO_GO (native content)*

Derived content in D = 5: N_B = 45, N_F = 64. Periodic Casimir energy is positive (no critical point); antiperiodic gives a single maximum; no minimum for Lambda, T, W >= 0.

Operations: `native-casimir-radion`. Source: `groupimp/src/main/java/mathematics/topology/FibreDiracSpectrum.java`. Test: `Task1211PlusSession52Test.t1231t1234t1237RvmSliceCasimir`. Control: tools/test_task1211_plus_independent.py (degree-of-freedom count). Supplied inputs: face, alpha, d, Lambda, T, W. Next: a native negative classical term (B52-4).

## §10 T1238 — finite-depth inheritance

*PROVEN_AND_IMPLEMENTED*

The index of a finite tower is inherited multiplicatively and is refinement invariant; finite depth cannot produce |index| = 3 from fold chains.

Operations: `fold-orientation-index-tower`. Source: `groupimp/src/main/java/mathematics/topology/SpinorCompactification.java`. Test: `Task1211PlusSession52Test.t1220t1221t1238ProductDiracAndIndex`. Control: tools/test_task1211_plus_independent.py (tower index). Supplied inputs: none. Next: none (closed).

## §20 T1239 — 4D effective action

*CONDITIONAL (consistent; not the SM)*

Assembled action at a supplied ray: Bianchi OK, local anomalies 0, Witten even, 4 gauge-invariant Yukawa terms, g3 = g2 at the cutoff, KK gap 1/L > 0; 9 supplied/conditional parameters remain (f0, f2, f4, ray, cutoff, c0, nu, L, OP20 sign); not the SM (one generation, degenerate Yukawas); sin^2 theta = 3/8 only as a comparison at (3,1).

Operations: `p1-effective-action`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java`. Test: `Task1211PlusSession52Test.t1224t1212t1239BrstGraphAction`. Control: none. Supplied inputs: face, alpha, p, q, n, H, dH, L. Next: close the DAG cut.

## §2 T1240 — status and six paths

*PROVEN_AND_IMPLEMENTED (status record)*

SM NOT_DERIVED; P1 OPEN with derived components (colour, commutant, charge plane, anomalies, Higgs doublet, BRST data) and conditional ones (bridge, weak, hypercharge ray, couplings); P2-P6 OPEN (no Session52 work).

Operations: `p1-derivation-graph`. Source: `groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java`. Test: `Task1211PlusSession52Test.t1224t1212t1239BrstGraphAction`. Control: none. Supplied inputs: none. Next: T1241.
