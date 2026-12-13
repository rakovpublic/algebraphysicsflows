# Session 48 — mathematical results (T1091–T1120)

Input HEAD `f3a39da6b85419823bd24d383c2a4e437e517468` (parent `45648b8`), branch `ccdr-derivation-audit`, 2026-12-13.
**SM: NOT_DERIVED · P1–P6: OPEN · gates 0/36.** Every statement below is computed by a registered operation of `CCDRFinitePathAlgebra` through a
typed `DAOModuleFlow` flow, in exact rational / Q(√6) arithmetic unless a row is labelled **NUMERICAL**. Standard-Model data enter only as
comparison controls after a derivation. Notation as in Sessions 46–47: four-copy module M (real dim 32) on blocks
(q+, l+, q−σ, q−τ, l−σ, l−τ) with real ranks (12, 4, 6, 6, 2, 2); charge vectors y = (a, b, c1, c2, d1, d2); T3R = (0,0,1,−1,1,−1),
B−L = (1,−3,1,1,−3,−3); TT the 128-dim Two-Tier module, R_N = Comm(L_TT) = e+R_N ⊕ e−R_N; CFS with (a, b) = (1, 1/3), γ = 1/2, L(1) = 1024/81.

## §1 T1091 — covariance rank and the derived charge plane (PROVEN_AND_IMPLEMENTED)

`cdt-covariance-rank-certificate [face, α]`. Unknowns y ∈ Q⁶ and t ∈ Q^{dim F} (dim F = 8, the Session 46 fluctuation basis); one linear
equation per nonzero matrix entry of Σ y_b [J B_b, D0] − Σ t_k F_k = 0 (320 equations, 14 unknowns). Exact RREF: rank 11, nullity 3; projection to
y gives dim Cov = 3; intersecting with the derived anomaly rows (colour², weak², gravitational, from the block data read off the operators) gives
dim P = 2, RREF basis {(1,−3,0,2,−4,−2), (0,0,1,−1,1,−1)}, and the binary cubic anomaly form on P vanishes coefficientwise.

*Construction lemma.* U = diag(1, φ, Ψ_s, Ψ_t φ) conjugates J, colour, weak, D0, Γ and the triplet projector to the block-constant four-copy model of
one octonion algebra (checked exactly on all generators); the rank certificate is therefore independent of the face chosen among the four-copy
faces and of α (identical output at α = 83/4). Comparison after the derivation: P = span{T3R, B−L}.

## §2 T1092 — vacuum charges (PROVEN_AND_IMPLEMENTED, no-go: non-uniqueness)

`cdt-vacuum-charge-selection`. V = {Q = x e1 + Y(y) : y ∈ P, [Q, D0] = 0}: dim V = 2, V contains an element with x ≠ 0, V ∩ P is the vector-like
line (c1 = c2 = a, d1 = d2 = b). For each Majorana-compatible line ℓ of P (d1 = 0, d2 = 0, a = 0) there is κ with [e1 + κY(ℓ), D0] = 0:
κ = 1/3, −1/3, 1 (pairing types self/cross as in S47). Proof: [e1, D0] and [Y(y), D0] lie in a 2-dim space and the 2 × 2 system has a solution with
x = 1 exactly when y is not vector-like; all three Majorana lines are non-vector-like.

*Falsification F48-1.* Session 47 (T1063) excluded the a = 0 (T3R) line by the test |c1 − a| = 3, which fixes the normalisation of Y to the SM one.
With the normalisation free (it is not a datum of M) the T3R line has a neutral vacuum charge; the exclusion was a normalisation artefact.
The native swap S maps d1 = 0 ↔ d2 = 0 and fixes T3R; T3R is the unique S-invariant Majorana line. There are two S-orbits of
vacuum-compatible Majorana lines: the vacuum does not select a ray.

## §3 T1093 — Majorana naturality and the minimal real structure (PROVEN_AND_IMPLEMENTED, no-go)

`cdt-majorana-naturality`. Exact identities e1² = −λ Π₊ (λ ≠ 0) and Γ = −1 − (2/λ) e1². Hence every map commuting with the weak algebra commutes
with Γ, so an ε'' = −1 real structure (KO 2, 6) cannot exist on M (S47 F47-12 confirmed). Isotypes (Γ+, doublet) 16, (Γ+, singlet) 0,
(Γ−, doublet) 0, (Γ−, singlet) 16; any ε'' = −1 extension has real dim ≥ 32 + 16 + 16 = 64, attained by the canonical doubling M ⊕ (M, −J),
unique up to the 20-dim flavour commutant. On the doubling the canonical JJ satisfies JJ² = 1, JJ J̃ = −J̃ JJ, JJ Γ̃ = −Γ̃ JJ and commutes with
colour; S̃ = S ⊕ S commutes with JJ, J̃, Γ̃, colour and normalises weak. Self-adjoint KO 6 Majorana operators commuting with Y: dim 2 on each
Majorana line, 0 on the vector-like line; S̃-invariant ones: only on T3R (dim 2). **KO 6 + S-naturality selects T3R, not the d1 = 0 orbit;** any
selection of d1 = 0 breaks S.

## §4 T1094 — curvature fold selector (PROVEN_AND_IMPLEMENTED, scoped no-go)

`cdt-curvature-fold-selector [kind, α]`. For a simplex s and v ∈ W = n^⊥, S_s(v) = Σ_k |(H_k − 1)v|²_{gE} over closed timelike-hinge loops at s.
C_s = Σ (H_k − 1)ᵀ gE (H_k − 1) is invariant under frame change, loop reversal ((H⁻¹ − 1)ᵀgE(H⁻¹ − 1) = (H − 1)ᵀgE(H − 1) for gE-isometries) and
relabelling; A_s = gE⁻¹C_s is gE-self-adjoint with A_s n = 0 and characteristic polynomial x p_W(x). Minimisers on the unit sphere = lowest
eigenspace (compactness). Kinds 0–3: 20/40/32/64 simplices, 150/300/240/480 loops, every simplex has C_s ≠ 0 with a simple lowest root (unique
line), none curvature-free. But on the 45/95/72/152 faces with C_s, C_t ≠ 0, the Wick transport T_E intertwines A_s and A_t on **0** faces; S_s is
even (lines only). Hence no global transported fold selector exists on these refinement kinds (F48-4); field degree 2 (Q(√6)).

## §5 T1095 — α dynamics (BLOCKED_WITH_EXACT_REASON)

`cdt-alpha-dynamics [α]`, α > 7/12. Euclidean simplices with spacelike squared length 1 and timelike α: 576 V₄₁² = −3/16 + α/2,
576 V₃₂² = −7/16 + 3α/4 (exact; positive slopes, so dV/dα > 0 and a cosmological term can balance any α), 16 A_time² = 4α − 1. Periodic
S³ × S¹ with three slices: (N41, N32, timelike, spacelike triangles) = (30, 30, 120, 30) base, (48, 48, 180, 48) refined.
**NUMERICAL** (1e-9 rounding of arccos): by Schläfli, dS/dα = 0 at κ4 = 0 iff Σ timelike deficits = 0 (all timelike triangles have equal area); the
deficit sum has no zero for α ∈ (7/12, 500) on either triangulation (F48-3). With κ4/κ2 ≈ 28.806 (base) α = 3/4 is stationary: α is a coupling
modulus traded for the cosmological ratio. Exact reason for BLOCKED: no native origin of κ4/κ2.

## §6 T1096 — local classification of face transports (PROVEN_AND_IMPLEMENTED)

`cdt-local-face-classification [α]`. Every face of an equilateral CDT triangulation is one of 13 local configurations (12 timelike, 1 spacelike);
all 13 satisfy the isometry + normal law and the inverse law; 9 have rational T_E; all radicals lie in Q(√6). Since the laws are local, they hold
on every triangulation (local theorem). 2-3 move on the refined spatial sphere: closed pseudomanifold; (tops, faces) = (36, 81) on 2 slices and
(72, 171) on 3 slices; all laws hold; 66 / 132 closed timelike hinges, all Wick holonomies gE-isometries fixing the base normal. The 3-2 inverse
returns (32, 72) with 60 hinges: holonomies change under the move, the transport laws are move-independent.

## §7 T1097 — uniform Dirac bound (BLOCKED_WITH_EXACT_REASON)

`cdt-dirac-uniform-bound [α]`. On all 45 faces hop_q†hop_q = μ_q·1 exactly, 9 distinct μ_q, max μ = 28 (rational), all positive; D_q = hop + hop†
is N-self-adjoint and Γ-odd and depends on the side labelled σ. Schur: ‖D‖² ≤ (max faces per simplex)² · max μ = 25 · 28 = 700, uniformly over
every equilateral CDT triangulation at fixed α (§6). Edge lengths do not shrink under refinement, so spectra stay in [−√700, √700]: an unbounded
continuum Dirac operator needs a supplied rescaling (no native length scale).

## §8 T1098 — index obstruction on S³ × S¹ (PROVEN_AND_IMPLEMENTED, no-go)

`cdt-chiral-index-obstruction [which]`. Periodic CDT complexes (vertices/tops 15/60, 18/96, 18/108): Betti numbers 1, 1, 0, 1, 1; χ = 0; b2 = 0
so signature 0; Kähler–Dirac index = χ = 0 (weight independent); Â-index = −σ/8 = 0; any TM-twisted index (ch2 ∝ p1 = 3σ) = 0. Boundary counting
index 4(N3(a) − N3(b)) = −12, −16, −4 for the sphere pairs: not refinement invariant. A nonzero index needs a supplied bundle with c2 ≠ 0 (F48-6).

## §9 T1099 — generation multiplicity (PROVEN_AND_IMPLEMENTED, no-go)

`cdt-generation-multiplicity`. dim Comm(colour, weak, J, Γ) = 20, four isotypes, maximal multiplicity 2 (σ/τ copies, separated by the derived
charges), module multiplicity 1. For n copies the linear anomalies scale by n and the cubic by n, so they vanish on P for every n; Witten parity is
even per copy (4 doublets): no selection of n (F48-5). Tetrahedron census on all slab kinds: N31 = N22 = N13 (15/30/24/48; staircase identity: one
of each type per prism); time reversal swaps (3,1) ↔ (1,3), fixes (2,2): no native transitive Z3 on the three types.

## §10 T1100 — Higgs potential (PROVEN_AND_IMPLEMENTED)

`cdt-higgs-potential`. D_A = D0 + Σ t_k G_k on a real 4-dim scalar space; D_A² = q(t)·1 with q a positive-semidefinite rank-4 Gram form
(q = |Φ(t)|²/|Φ₀|², Φ the + ← − block), Tr D_A² = 32q, Tr D_A⁴ = 32q², ad(e_i)² = −λ_i and the ad e_i anticommute on the scalar space: a single
quaternionic doublet. Orbit of D0 under weak + P: dim 3; stabiliser dim 2 = the vacuum-charge plane V (§2); 3 Goldstone + 1 radial direction; q
attains 0. Every spectral potential is a function of q: V = 32(f4 q² − f2 q) (f2, f4 supplied).

## §11 T1101 — Yukawa moduli (PROVEN_AND_IMPLEMENTED, no-go: no hierarchy)

`cdt-yukawa-moduli [face, α, y1..y8]`. Γ-odd h-symmetric operators commuting with colour and J: dim 16; also commuting with the vacuum charge of
d1 = 0 or a = 0: dim 8. D(y) = D0R(y) + (D0R(y))†, R(y) = Σ (Re y_b + Im y_b J) B_b, spans the Q-commuting moduli (real dim 8), D(y)² = N(y_b) on each
− block and its partner, D_A(y)² = q|y_b|² blockwise; inner-fluctuation space of D(y) dim 8. N(y_b) = Re² + 12 Im² (J² = −12): for the test input
1, 16, 9, 300 (four distinct masses). The masses are free moduli; the spectral potential Σ n_b(f4 m_b⁴ − f2 m_b²) is separable with the same
minimiser for every block, so no hierarchy is selected (S47 F47-8 extended).

## §12 T1102 — gauge cohomology (PARTIALLY_PROVEN)

`cdt-bv-cohomology`. g_P = colour + weak + Y(P): dim 13, centre 2, derived algebra 11. Chevalley–Eilenberg cohomology from exact coboundary ranks:
H⁰..H⁴ = 1, 2, 1, 2, 4; equal to the invariant-cochain dimensions (reductive cross-check) and to the coefficients of (1+t)²(1+t³)²(1+t⁵).
Global symmetries G = h-skew part of Comm(colour, weak, J, Γ, D0): dim 2; G ∩ g_P dim 1; n_glob = 1; n_ab = 2; BBH antifield-dependent
candidates n_ab · n_glob = 2 (BBH theorem cited, hypotheses checked). The jet-space H^{1,4}(s|d) itself is not computed (B48-7).

## §13 T1103 — spectral-action coefficients (CONDITIONAL)

`cdt-spectral-action-coefficients [face, α, ray]`. The normalisation is native: Q = e1 + κY (§2) and T3 = e1/2 in eigenvalue units give
Y_n = κy/2. With complex block dimensions d_b: k3 = Σ_triplets d_b/6, k2 = Σ_doublets d_b/4, k1 = Σ d_b Y_n(b)², sin²θ_W = k2/(k1 + k2).
SM-like rays: k3 = k2 = 2, k1 = 10/3, sin²θ_W = 3/8, (5/3)k2/k1 = 1. T3R ray (κ = 1): k1 = 2, sin²θ_W = 1/2; the Session 47 control value 9/10
used y/6 (F48-2). Ratios are preserved by the doubling; the a4 F² coefficient f0/(24π²) assumes product geometry M4 × F (CONDITIONAL).

## §14 T1104 — integrated matter certificate (CONDITIONAL)

`cdt-matter-integration [face, α, ray]`. Rows 0–5: block table; row 6 (d1 = 0): anomalies vanish, Witten even, kernel Z6, vacuum charge exists, KO 6
Majorana dim 2, scalar dim 4, Q-commuting Yukawa dim 8, comparison control: one SM generation + ν_R (1). Same for a = 0 except kernel order 1 and
the comparison 0. Open premises: 4 (ray choice / S-breaking, KO 6 doubling, spectral functional, product geometry). Weak singlets = Γ-odd sector;
every block has a D0 partner.

## §15 T1105 — native bimodules (PROVEN_AND_IMPLEMENTED)

`cdt-native-bimodule [face, α, X]`. A = H_w ⊕ X, X ∈ {R, C_R, H_R}; B = {b ∈ Comm(A, colour, J) : [[D0, a], b] = 0 ∀a} (order zero automatic,
first order imposed). dim Comm 20/12/8, dim B = 4 (commutative subalgebra, centre 4), Comm(A, B, colour, J) 20/12/8 with centres 8/12/8; B is
vector-like in every variant. Weak-singlet sector C₋: dims 16/8/4, centres 4/8/4, 2/4/2 irreducible singlet isotypes of multiplicity 2/1/1, one
(resp. two) per quark/lepton B-isotype, distinguished by the X-character only for X = C_R; 4/6/4 bimodule isotypes in M. No variant is chiral.

## §16 T1106 — Two-Tier operator colour (CONDITIONAL)

`two-tier-operator-colour [u]`. The z-compatible lift D ⊕ D of the 8 colour operators commutes with all of R_N (so lies in Comm(R_N)), its Lie
closure has dim 8 with 8 negative Killing eigenvalues (compact su(3)), and it commutes with z, J and W. Only a 4-dim span consists of TT
derivations: an operator symmetry, not an automorphism. The other native lift C(D) fails z-compatibility. Triplet isotype rank 96 (48 on e+TT,
48 on e−TT); dim Comm(D⊕D, W, z, J) = 240; generators traceless; centre 0. CONDITIONAL on admitting operator symmetries.

## §17 T1107 — Two-Tier central charges (PROVEN_AND_IMPLEMENTED, no-go)

`two-tier-charge-family [u, box]`. Central charges Y = Σ y_b J P_b on six blocks of real ranks (24, 24, 16, 24, 24, 16): linear anomaly rank 3,
kernel 3, cubic not identically zero on the kernel. Exhaustive integer search |t_i| ≤ 2: 15 primitive anomaly-free rays (7 chiral); |t_i| ≤ 3: 35
(19 chiral). Examples (7,−3,−6,7,−3,−6) (vector-like) and (4,−2,−3,4,−2,−3). No unique hypercharge (F48-8).

## §18 T1108 — split idempotent (PROVEN_AND_IMPLEMENTED; choice CONDITIONAL)

`two-tier-split-idempotent [u]`. Elements of R_N commute with L_TT and are determined by their value on the unit; in these faithful coordinates
an integer search finds I ∈ e+R_N, I² = −e+, [I, J] = 0, I ∉ span{e+, Je+}. p = (e+ − JI)/2 is idempotent (p² = p since (JI)² = J²I² … = e+ with
[I, J] = 0), rank 32 on TT, commutes with L_TT, colour and weak; p R_N p = Q(i) (dim 2), so e+R_N ≅ M₂(Q(i)) is split (closes the S47 T1077 gap;
F48-13); the same on e−. Block ranks of p: (12, 12, 8, 0, 0, 0). Some element of e+R_N does not commute with p: the choice is not native.

## §19 T1109 — non-central Two-Tier chirality (PROVEN_AND_IMPLEMENTED, no-go)

`two-tier-noncentral-dirac [u]`. γ = J(I₊ + I₋) is an involution in R_N, commutes with L_TT, non-central; γ-odd part of R_N has dim 8. Every γ-odd
D ∈ R_N commutes with all L_x, hence [D, L_x] = 0 and the inner fluctuations Σ a[D, b] vanish: no gauge or Higgs field (F48-9). Colour, weak and L
generators commute with γ; tr γ = 0.

## §20 T1110 — curved BD asymptotics (PARTIALLY_PROVEN)

`cst-bd-asymptotics [N, a, b]`. Exact ensemble sums of the first-order curved Benincasa–Dowker expectation S1(N; u^a v^b) (Session 47 T1079),
N ≤ 60. Closed forms (rational-function fit on 70 exact values, then verified exactly for every N ≤ 60, and against the independent S47 sympy
integration for N = 3..6):
S1(N; uv) = S1(N; u²v) = (N² + 6N + 1)/(2(N+1)²) − 2H_N/(N+1);
S1(N; u³v) = (N⁵ + 20N⁴ + 95N³ + 178N² + 126N + 12)/(2(N+1)²(N+2)²(N+3)) − 3H_N/(N+1);
S1(N; u²v²) = (9N⁵ + 169N⁴ + 965N³ + 2183N² + 1738N + 120)/(18(N+1)²(N+2)²(N+3)) − 4(2N+7)H_N/(3(N+1)(N+2)).
Hence S1 → 1/2 = (1/2)∫∫ ∂_u∂_v w for these monomials (deviation −55991/152460, −13684885/54318264 at N = 10, 20; decreasing), S1 = 0 when
ab = 0, S0 = 1. The general-N identity is not proved symbolically (finite verification) → PARTIALLY_PROVEN.

## §21 T1111 — density-derived boost connection (PROVEN_AND_IMPLEMENTED, scoped)

`cst-boost-connection [T, (a,b,c)×T]`. Ω² = 1 + εw, σ = εw/2 + O(ε²), ω = ∂_uσ du − ∂_vσ dv, F = dω = −ε∂_u∂_v w du∧dv. Exact polynomial checks:
∫F = counter-clockwise ∮ω (Stokes) = −d2 with d2 = ∫∫∂_u∂_v w; separable w = f(u) + g(v) has F = 0 (null reparametrisation gauge); lim S1 = d2/2
= −(1/2)∫F/ε. The connection is a functional of the density, not of the order alone (consistent with F47-14).

## §22 T1112 — interval compression into TT (PROVEN_AND_IMPLEMENTED, no-go)

`cst-interval-compression [perm]`. The closure B of C × H × H' generators in TT is associative (all basis triples), dim 32, centre 2, trace form
nondegenerate: B ≅ M₄(C); TT itself is not associative. Any algebra map Inc(C) → B sends the radical to nilpotents of M₄(C), whose 4-fold products
vanish; so e_xy ∈ ker whenever [x, y] contains a 5-element chain. 8-chain: dim Inc 36, height 8, 10 forced kernel pairs, image ≤ 26, no faithful
map; the explicit diagonal-character map has kernel 32 (F48-10).

## §23 T1113 — improved CFS upper witness (PROVEN_AND_IMPLEMENTED; witness search NUMERICAL)

`cfs-improved-upper-witness [a, b, N, (s, t, w, flip)×N]`. The 60-point witness `session48_cfs_upper_witness.txt` (rational stereographic
parameters with denominators ≤ 4000, weights in 10⁻⁶ Z summing to 1) was found by L-BFGS basin hopping from the Session 47 witness
(**NUMERICAL** search); its action is computed exactly: S = 1.03460272597… < 129431/125000 = 1.0354479 (margin 8.45·10⁻⁴; F48-12). k_min =
⌈L(1)/S⌉ = 13 (unchanged), 351 interacting pairs, KKT residual max|φ(x_i) − S| = 0.031 (not stationary). **CFS-A bracket [0.9607581, 1.0346028].**

## §24 T1114 — exact instability cover (PARTIALLY_PROVEN)

`cfs-instability-cover [den, gmaxNum, lmax]`. f_l(γ) = ((2l+1)/2)∫_γ¹(1+c)(c−γ)P_l(c)dc. Greedy cover of (−1, γ_max] by rational intervals with
one degree each, every interval certified by Sturm sequences (factors (1+γ) removed at −1). (100, 99, 40): 8 intervals, l = 3, 4, 6, 9, 14, 21, 26,
36, reaching 0.99. So the uniform measure is never a local minimiser for γ ∈ (−1, 0.99] (S47: tested values only). The tail (0.99, 1) needs
l → ∞.

## §25 T1115 — carrier-sequence dispersion (BLOCKED_WITH_EXACT_REASON)

`cfs-dispersion-sequence [..., k]`. On C^{2k} = (C²)^k operators supported on different summands satisfy xy = 0, so L = 0 between them;
μ_k = (1/k)Σ_r ι_r(μ) has S_k = S/k exactly (block sum; cross products checked on embedded real 4k × 4k matrices; same-summand traces unchanged;
trace constraint preserved; T_k/T_1 = 1/k on the first six points). inf S on C^{2k} ≤ m(2)/k → 0: without a native constraint fixing k the carrier
sequence degenerates (F48-7).

## §26 T1116 — P6 minimiser classification (PARTIALLY_PROVEN)

`cfs-p6-minimiser-classification`. Through S_TT = S₊ + S₋ + C (S47, C ≥ 0, C = 0 iff c⁺_ij = c⁻_ij on every interacting pair): the diagonal
coupling (u, u) and every rotated coupling (u, Ru) give C = 0, S_TT = 2S; the cyclic non-isometric coupling has C > 0. Componentwise rotation is
admissible only when no new interacting pair appears: on the S47/S48 witnesses (227/351 interacting pairs, 2 components, largest 56/55 points)
rotating the largest component alone creates new pairs. Dimension bound 3 × #components = 6 for the minimiser family through μ. Relative to the
unknown P3 minimiser.

## §27 T1117 — P6 dispersion (BLOCKED_WITH_EXACT_REASON)

`cfs-p6-dispersion`. S_TT,k = 2S/k (k Two-Tier summands, cross-summand L = 0 in both sectors); Dirac value 2L(1) = 2048/81; k_min = 13 on one
summand; inf → 0 along the TT carrier sequence.

## §28 T1118 — six-path audit (all paths OPEN)

See `TASK1091_PLUS_SIX_PATH_MATRIX.json`. P1 gains the vacuum/KO6/Higgs/Yukawa/cohomology structure but ray choice (S-breaking), fold datum,
continuum scale, generations and hierarchy are blocked; P2 asymptotics in closed form; P3/P6 bracket narrowed, carrier sequence degenerates; P4
colour only as an operator symmetry, charges non-unique, no fluctuations; P5 compression no-go.

## §29 T1119 — crystallographic slice symmetry (PROVEN_AND_IMPLEMENTED, scoped)

`crystallographic-slice-symmetry [which]` (branch substitution: crystallographic point groups on CDT spatial slices). Exact characters
χ_V = χ_{C¹} − χ_{C⁰} + 1 on co-closed 1-cochains V = ker d0ᵀ. ∂Δ⁴: Aut = S5 (120), dim V = 6, ⟨χ,χ⟩_{S5} = 1 (irreducible), ⟨χ,χ⟩_{A5} = 2 with
⟨χ,1⟩ = 0; since the A5 irreducible dimensions are 1, 3, 3, 4, 5 and the S5 irreducible restricts multiplicity-free, V = 3 ⊕ 3' (the two
icosahedral triplets). 1-4 refinement: |Aut| = 48, dim V = 9, ⟨χ,χ⟩ = 3 / 5; 2-3 move: |Aut| = 72, dim V = 10, ⟨χ,χ⟩ = 3 / 4. The icosahedral
"three" does not survive refinement (F48-11): a triangulation-dependent triplet, not a generation number.

## §30 T1120 — final 36-gate audit

0/36 gates passed; SM NOT_DERIVED; P1–P6 OPEN. Next: T1121 (native S-breaking / ray selection; non-separable Yukawa functional; native length
scale; CFS-A lower bound; jet-space H^{1,4}).
