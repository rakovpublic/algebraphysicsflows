# Session 74 mathematical results (T3641–T3810)

Statuses from the closed enum; row ids of the registered *-74 operations equal the task they evidence. Pre-registered principles: commit `5f3898e7` (Block B commit `5878683b` before it).

## Pre-registered verdicts

| Principle | sha256 (prefix) | Verdict |
|---|---|---|
| PR-P7-LIN | 6b86938484a7 | CONDITIONAL_ON[X22.P7, X23a.P7, X23b.P7]: colinear-decomposable relation selected only with affine Whitney + cone admissibility |
| PR-P9-LIN | ecc42079a133 | UNDERDETERMINED: minimisers mixed for N = 3..6 |
| PR-P8-LIN | f0299d1b0d66 | NO_GO_SCOPED: no native interpolation |
| PR-SH-2 | 851f85028046 | mu^2 < 0; real doublet / real triplet tie at 4th and 6th order (UNDERDETERMINED); phi only a bosonic parameter |
| PR-DT-3 | bee690ca5a00 | not HIGGS_CARRIER_SELECTION (H + H~ not one joint component); no exclusion; no splitting |
| PR-P1-BR2 | c0dafd6fe636 | no MAP: Higgs-content mismatch survives the extension to Q(i, sqrt 3) |

## Headline facts

- Native rank-one cone of W = pure-spinor cone (dim 11); line criterion: q(e1 + t y) = 0 for all t iff y0 = 0 and y1 decomposable.
- g'' = s(u(3)+u(2)) = so(10)-stabiliser of an exact point plus a projective decomposable line (12); k-version 13.
- Cone planes: P^4 family (Java and Python) and P^3 family (Python Fock model; Java sample missed it).
- Statistics-consistent finite triple on W + W-bar: J^2 = +1, KO 6; native D_F = 0 (no W W, no W^3 invariant); Higgs not from inner fluctuations.
- PR-SH-2: c2 = 8/9 (mu^2 < 0); q4 2/81 on real directions vs 4/81 isotropic; real doublet = real triplet at 4th and 6th order.
- PR-DT-3: joint Peirce eigenspaces = the four g''-isotypic components; no Higgs-carrier selection; portal anti-splitting persists.
- Yukawa CG: 9 blocks (4 doublet, 5 triplet); QQ T and QL T~ both present (B/L violating triplet couplings).
- PR-P1-BR2: 12 is not a norm from Q(i) but is one from Q(i, sqrt 3); Higgs content mismatch invariant: no MAP.

## PROVEN_COMPUTER_ASSISTED

- **T3659** (P7; S7; BOSONIC_SELECTOR): K_s self-adjoint for all 5 classes; kernels 5, 2, 0, 0, 0; TrK^2 149/2, 74, 147/2, 667/8, 667/8; background-free 64; K_s not Gamma-even. Triangle class 1: rank 110, kernel 2.
- **T3661** (P7; S10; GEOMETRIC): Regular strips [3,2], [3,3]: every interior vertex flat; irregular (2,3,2) strip: 1 of 3 middle vertices non-flat.
- **T3663** (P7; S10; BOSONIC_SELECTOR): stab_k(e1) 25, exact pair 12, projective pair 14, residual (exact e1 + projective [e2]) 13.
- **T3668** (P8; S10; BOSONIC_SELECTOR): Diamond poset: same transport properties as the CDT triangle (inverse law, covariance), holonomy commutes with the common stabiliser (17 / 5).
- **T3670** (SHARED; S9; BOSONIC_SELECTOR): 46 - 25 = 21, 25 - 12 = 13, 12 - 9 = 3 (stabiliser chain of the selector data).
- **T3673** (P7; S6, S10; GEOMETRIC): chi = 0 for strip and slab cell counts, Regge H in SO(1,1) with additive rapidity (cosh 41/9).
- **T3675** (P7; S10; GEOMETRIC): Bresenham merge counts (2,2), (2,2), (1,1): one non-flat interior vertex.
- **T3676** (P7; S10; BOSONIC_SELECTOR): [3,3]: 12 non-real; [3,2]: 4 flat, 4 non-real.
- **T3681** (SHARED; S1, S2; BOSONIC_SELECTOR): rank q(e1, .) = 5; cone dim 11 = complex orbit tangent; 224/224 test vectors: Jordan rank one <=> q = 0; stab_k(e1) irreducible on V1.
- **T3682** (SHARED; S1, S2; BOSONIC_SELECTOR): q(e1 + t y) = 0 for all t <=> y0 = 0 and q(y1) = 0 (224/224); f1 pure in V0, e1 + f1 not pure (qRank 8).
- **T3683** (SHARED; S1, S2; BOSONIC_SELECTOR): Orbit dim 13, real cone 14, orbit + scale = cone (transitive on rays).
- **T3684** (SHARED; S1, S2; BOSONIC_SELECTOR): Conventions 0-9: [e1] 26; exact e1 25; exact e1 + [e2] 13; exact both 12; projective both 14; so(10) exact both 11; so(10) exact e1 + [e2] 12 = g''.
- **T3686** (SHARED; S1, S2; BOSONIC_SELECTOR): g'' = s(u(3) + u(2)) is exactly the so(10)-stabiliser of an exact point and a projective decomposable line (12); k-version 13 = g'' + u(1). Python: su(5) value 12, exact both 11, u(5) projective both 13.
- **T3687** (P7; S1, S2; BOSONIC_SELECTOR): Rank-one members of the registered alphabet: 7 of 9 (e1+f1 and e2+v excluded by the native Jordan rank).
- **T3688** (P7; S1, S2; BOSONIC_SELECTOR): [3,2]: rule 0 (X22 only) 49 pairs; rule 1 (affine Whitney + X23b) 27 = 7 identical + 20 colinear, 0 orthogonal, 0 other; rule 2 (geodesic + X23b) admits all 49.
- **T3689** (P7; S1, S2; BOSONIC_SELECTOR): 343 triples, 85 admissible, 18 three-distinct colinear, 0 with an orthogonal pair, 6 spanning a cone plane.
- **T3691** (P7; S1; BOSONIC_SELECTOR): 6 admissible triangles span a cone plane.
- **T3692** (SHARED; S1; BOSONIC_SELECTOR): 1 + Lambda^2 C^3 is a maximal linear subspace of pure spinors (isotropic, maximal, all pure) in the Fock model; the Java rational sample missed it (sampling scope).
- **T3694** (SHARED; S1, S2; BOSONIC_SELECTOR): T_{e1} cone = 11; 4 of 10 V1 basis directions decomposable; a non-decomposable tangent direction leaves the cone at second order (qRank 8).
- **T3698** (P8; S1, S2; BOSONIC_SELECTOR): Substitute (non-native) Whitney rule: admissible / non-constant / with colinear / orthogonal per poset (e.g. code 1: 439 / 432 / 432 / 0); recorded only, carries no selection weight.
- **T3700** (SHARED; S1, S2; BOSONIC_SELECTOR): tau_A (w = +1): min 0 with 96 minimisers (census col 138 / orth 90 / other 60); tau_B (w = +1): min 1, 2 mixed minimisers; tau_B (w = -1): min -31/7, identical / colinear tie.
- **T3701** (SHARED; S1, S2; BOSONIC_SELECTOR): dim V0(e1) cap V0(f1) = 0; no label orthogonal to both; no mutually orthogonal triple: zero overlap infeasible on a triangle.
- **T3702** (SHARED; S1, S2; BOSONIC_SELECTOR): tau_A vanishes on 12 colinear, 10 orthogonal and 10 other pairs: the hypothesis 'tau = 0 only on orthogonal pairs' fails for tau_A.
- **T3703** (SHARED; S1, S2; BOSONIC_SELECTOR): w = -1: 8 minimisers with identical / colinear edges only (tie).
- **T3704** (P7; S1, S2; BOSONIC_SELECTOR): Rule 1: 1920367 configurations (640415 Z_L orbits); rule 0 [3,2]: 117649.
- **T3708** (SHARED; S1, S2; BOSONIC_SELECTOR): check_spinor74.py: cone dim 11, rank 5, line criterion 300/300, Gr(2,5) real cone 14, stabilisers 12 / 11 / 13, P^4 and P^3 families.
- **T3712** (SHARED; S7; FERMIONIC_W): Peirce-projector algebra dim 3, order-zero violations 0 / 0; g'' envelope: particle-only 0, a + conj(a) 72 violations.
- **T3713** (SHARED; S7; FERMIONIC_W): J^2 = +1, J gamma = - gamma J, J D = D J: KO 6.
- **T3714** (SHARED; S9; FERMIONIC_W): 0 zero-weight W x W pairs, 16 W x W-bar; k-equivariant odd blocks 0: the unfluctuated native D_F = 0.
- **T3715** (SHARED; S9; FERMIONIC_W): 0 zero-weight triples in W^3, W^2 W-bar, W W-bar^2: no linear selector term in D_F.
- **T3718** (SHARED; S9; BOSONIC_A0): c2 = 8/9 on all 8 directions; q4 = 4/81 (isotropic), 2/81 (non-isotropic H + H~, T + T~); q6 = 2/729 / 1/1458.
- **T3720** (SHARED; S9; BOSONIC_A0): Doublet orbit dim 17, stabiliser 29, 17 broken generators (k-invariant potential: all orbit directions flat).
- **T3724** (SHARED; S9; BOSONIC_A0): q6 equal on the real doublet and the real triplet (1/1458).
- **T3725** (SHARED; S9; BOSONIC_A0): q4(non-isotropic) = 2/81 < 4/81 = q4(isotropic).
- **T3728** (SHARED; S9; FERMIONIC_W): Half-spin weights: 0 W W, 16 W W-bar, 0 W^3, 0 W^2 W-bar zero-weight combinations.
- **T3731** (SHARED; S11; BOSONIC_A0): Casimirs of k, stab_k(e1), g''; P1 = rho(D(e1, e1)), P2 = rho(D(e2, e2)) (computed as -i rho(i D)); portal -(P1 + P2)^2.
- **T3732** (SHARED; S11; BOSONIC_A0): Casimir k 41/18 (scalar); stab(e1) Casimir 34/27 on H, T and 65/54 on H~, T~; g'' Casimir 9/20 doublets, 7/10 triplets; P1 (0, 1/2, 0, 1/2), P2 (1/2, 0, 0, 1/2) on (H, H~, T, T~).
- **T3733** (SHARED; S11; BOSONIC_A0): Joint (P1, P2): H (0, 1/2), H~ (1/2, 0), T (0, 0), T~ (1/2, 1/2): each g''-isotypic component is one joint eigenspace.
- **T3736** (SHARED; S11; BOSONIC_A0): -(a1 P1 + a2 P2)^2: T eigenvalue 0 while doublets -1/4 for (0,1) and (1,1); (1,0) leaves H massless.
- **T3737** (SHARED; S11; BOSONIC_A0): Native spectra span rank 4 on the 4 sectors: any spectrum is reachable with chosen coefficients; doublet-light / triplet-heavy needs a choice.
- **T3738** (SHARED; S5, S11; FERMIONIC_W): 9 non-zero (W_a, W_b, A0_r) blocks of Phi with ranks and Frobenius norms (row 3738), sectors labelled by runtime 6Y eigenvalues.
- **T3739** (SHARED; S5, S11; FERMIONIC_W): 4 doublet blocks, 5 triplet blocks, 0 additivity violations.
- **T3741** (SHARED; S11; FERMIONIC_W): Both QQ T and QL T~ blocks are non-zero: no consistent baryon number for the triplet; B and L violating exchange present.
- **T3751** (P7; S6; FERMIONIC_W): S^3 x I, S^1 x I [3,2], strip [3,2]: 2 W copies each, index 0 (vector-like).
- **T3761** (P7; S6; FERMIONIC_W): chi = 0 on every native slab: no chiral zero modes.
- **T3762** (SHARED; S6; BOSONIC_SELECTOR): stab_k(e1, [y1], [y2], [y3]) = 5, intersection with g'' = 4: three lines break g''.
- **T3771** (P1; -; NOT_APPLICABLE): J_P1^2 = -12 (class -3), J0^2 = -1; -3 and -1 are squares in K; lambda c(lambda) = 12 has no solution over Q(i) (3 has odd exponent) but lambda = 2 i sqrt 3 (or 2 sqrt 3) solves it over K.
- **T3789** (P9; S1, S2; BOSONIC_SELECTOR): Complete enumeration N = 2..6 (28, 84, 210, 462, 924 configurations): minimisers mixed for N >= 3.

## NO_GO

- **T3662** (P7, NO_GO_SCOPED; S10; BOSONIC_SELECTOR): R_e is a function of the vertex data (independence rank 0, 0 undefined edges, 0 covariance defects); Bargmann phases non-real on 12/12 [3,3] triangles. No independent link variable. Scope: local one-dimension reduction along active edges.
- **T3665** (P7, NO_GO_SCOPED; S10; BOSONIC_SELECTOR): Holonomy fibre dim 1 / 2 gives u(fibre) dim 1 / 4 < 12; K-transporter ambiguity 26 (line) / 16 (2-plane): no canonical g'' connection (X17). Scope: projector-kernel transports of Peirce subspaces.
- **T3667** (P9, NO_GO_SCOPED; S10; FERMIONIC_W): Holonomy commutes with the common stabiliser (13 at N = 3, 11 at N = 5; 0 defects): holonomy in the commutant, no MAP to g''. Scope: finite CFS models with frame data.
- **T3669** (ALL, NO_GO_SCOPED; S10; NOT_APPLICABLE): No native independent internal connection on P7, P8, P9 from Block B; S10 stays CONDITIONAL_ON[X17] / NO_GO_SCOPED.
- **T3696** (P9, UNDERDETERMINED; S1, S2; BOSONIC_SELECTOR): Minimisers: N = 2 orthogonal; N = 3, 4, 5, 6 mixed (census N = 3: 0 identical, 3 colinear, 6 orthogonal): the kernel does not impose the line condition. Scope: N <= 6.
- **T3697** (P8, NO_GO_SCOPED; S1, S2; BOSONIC_SELECTOR): No native causal-set interpolation of labels along links (0 native constructions); X23a/X23b have no P8 counterpart. Scope: posets 1-6 of the P8 catalogue.
- **T3705** (SHARED, NO_GO_SCOPED; S1, S2; BOSONIC_SELECTOR): No overlap functional of the tested class selects the colinear relation natively. Scope: tau_A, tau_B with w = +-1 on one triangle.
- **T3716** (SHARED, NO_GO_SCOPED; S9; BOSONIC_A0): Inner fluctuation space of the native D_F is 0: the Higgs is not generated by fluctuations; it enters only as a bosonic parameter field. Scope: k-equivariant finite triple on W + W-bar.
- **T3719** (SHARED, UNDERDETERMINED; S7, S9; BOSONIC_A0): mu^2 < 0 for every f2 > 0; the quartic prefers non-isotropic (real) directions, but the real doublet and the real triplet tie exactly at 4th and 6th order: orientation UNDERDETERMINED. Scope: SO(10)-invariant spectral action with bosonic phi.
- **T3734** (SHARED, UNDERDETERMINED; S11; BOSONIC_A0): Not HIGGS_CARRIER_SELECTION: H + H~ is not one joint component (4 distinct joint pairs); the decomposition separates triplets exactly as it separates doublets, so it does not single out a Higgs carrier.
- **T3735** (SHARED, NO_GO_SCOPED; S11; BOSONIC_A0): SCALAR_SECTOR_EXCLUSION no (triplets present in the bosonic spectrum); MASS_SPLITTING no (no native operator with derived coefficients gives heavy triplets and light doublets). Scope: registered operator class.
- **T3744** (ALL, NO_GO_SCOPED; S11; NOT_APPLICABLE): Pk.L4.triplet_fate74: no native doublet-triplet mechanism on P7, P8, P9. Scope: registered scalar operator class + Session 73 portal.
- **T3753** (SHARED, NO_GO_SCOPED; S6; BOSONIC_SELECTOR): The lines are bosonic selector data; W is one fermionic copy; no native map from three lines to three fermion families (X16). Scope: Jordan-pair carrier W.
- **T3764** (ALL, NO_GO_SCOPED; S6; NOT_APPLICABLE): No native source of three chiral families from Blocks B, C, F. Scope: KD tastes, decomposable lines, cone planes.
- **T3772** (P1, NO_GO_SCOPED; -; NOT_APPLICABLE): No MAP: the Higgs content (P1 colour-moved 0 vs EJP triplet 1) is a dimension count, invariant under scalar extension; items 2, 3, 6, 7, 8 not established. Scope: c-semilinear bridges after extension to K.
- **T3774** (P1, NO_GO_SCOPED; S6; FERMIONIC_W): Relative KD indices chi(X, A) = 0 for all four subcomplex boundary classes on S^3 x I, S^1 x I [3,2], [4,3] (e.g. H^*(S^3 x I, both ends) = (0,1,0,0,1)). Scope: native subcomplex boundary classes.

## CONDITIONAL

- **T3693** (P7; S1, S2; BOSONIC_SELECTOR): CONDITIONAL_ON[X22.P7, X23a.P7, X23b.P7]: with rank-one labels, affine Whitney interpolation and cone admissibility every non-constant admissible configuration has colinear-decomposable edges ([3,2] 2599 / 2592 non-constant, all with a colinear edge; [3,3] 66553; [4,3] 1920367); geodesic interpolation admits all relations, so the selection is not native.
- **T3717** (SHARED; S9; BOSONIC_A0): CONDITIONAL: phi in A0 as a bosonic parameter field (not fluctuation-generated), D(phi) from the native Yukawa tensor.
- **T3722** (SHARED; S9; BOSONIC_A0): Yukawa couplings appear only through the bosonic phi (native D_F = 0): CONDITIONAL on phi as a parameter.

## PARTIALLY_PROVEN

- **T3658** (P7; S6; FERMIONIC_W): Betti (1,1,0) on strips, (1,0,0,1,0) on S^3 x I: ker K_W = 2 copies of W (32), index 16 chi = 0 (vector-like). T^3 x I not computed: no native triangulation in the repository.
- **T3664** (P7; S10; BOSONIC_SELECTOR): 0 singular edges, inverse law, representative independence, covariance hold; refinement fails; loop det-phase non-real.
- **T3685** (SHARED; S1; BOSONIC_SELECTOR): Java: P^4 family (U dim 4, k-stabiliser 26, all pure); P^3 family not found in a 29,917-triple rational sample. Python Fock model: both families exist and are maximal.
- **T3690** (SHARED; S1; BOSONIC_SELECTOR): Greedy maximal isotropic U dim 4, linearly maximal (L = 5), k-stabiliser 26, meets g'' in 10.
- **T3699** (SHARED; S1, S2; BOSONIC_SELECTOR): Tangency to the cone does not select decomposable directions by itself (non-decomposable tangents exist); PR-SEQ remains posited.
- **T3740** (SHARED; S4; FERMIONIC_W): Every W and A0 sector: 6Y parity = su(2) doublet parity and 6Y = 0 mod 3 iff colour singlet (all pass); the triality sign (3 vs 3-bar) is not checked, so the Z6 quotient is not fully proven.
- **T3752** (SHARED; S6; BOSONIC_SELECTOR): 10 distinct decomposable lines in the sample, 120 triples, all pairwise q-orthogonal; stab_k(e1, 3 lines) = 5, meets g'' in 4; no non-null triple in the sample.
- **T3760** (SHARED; S6; BOSONIC_SELECTOR): Three lines inside one cone plane exist (P^4 and P^3 families) but carry no fermionic multiplicity.
- **T3763** (SHARED; S6; BOSONIC_SELECTOR): None found in the sample (sampling scope).

## Literature anchors (labels only, never proof)

Cartan / Chevalley (pure spinors); Igusa (spinor orbits); Chamseddine–Connes–Marcolli (spectral action); Boyle–Farnsworth (Jordan geometries); Regge calculus (Lorentzian deficit angles); Finster (causal fermion systems); Distler–Garibaldi.
