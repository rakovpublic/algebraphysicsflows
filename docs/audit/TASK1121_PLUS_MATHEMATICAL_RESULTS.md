# Session 49 — mathematical results (T1121–T1150)

Input HEAD `bc9710035fbba668b6bd6373ae4c0f2f49fc3ba3` (parent `f3a39da`), branch `ccdr-derivation-audit`, 2026-12-13.
**SM: NOT_DERIVED · P1–P6: OPEN · gates 0/36.** Every statement below is computed by a registered operation of `CCDRFinitePathAlgebra`
through a typed `DAOModuleFlow` flow, in exact rational / Gaussian-integer arithmetic unless a row is labelled **NUMERICAL**. No top dimension,
vacuum, chirality, α, generation number or Standard-Model datum is an input; SM values appear only as comparison controls after a derivation.
Canonical sources audited: CCDR v7.10 (EN) and Synthesis v3.9 (EN) from the CCDR repository (HEAD `1f8f97f1`), the v1 P1 RVM fit scripts.
Notation from Sessions 46–48: four-copy module M (real dim 32) on blocks (q+, l+, q−σ, q−τ, l−σ, l−τ), face 5, α = 3/4; charge vectors
y = (a, b, c1, c2, d1, d2); rays 0/1/2 = d2 = 0 / d1 = 0 / T3R as in T1103; swap S; CFS (a, b) = (1, 1/3), bracket [0.9607581, 1.0346028].

**Spinor engine.** `SpinorCompactification` builds Cl(D) from Pauli tensor products; every gamma product is a monomial matrix with entries
i^p, so traces, squares and commutation signs are exact integers. A history from truncation D to the observed level b is a list of step codes:
0 periodic circle, 1 antiperiodic circle / holonomy ∉ Z (no zero mode), 2/3 fold with type-B lift ±γ_y, 4/5 fold with parent-frame type-A lift
±Π_{μ≠y} γ_μ (all D directions), 6/7 fold with effective-frame type-A lift ±Π_{μ<y} γ_μ (gammas of the effective theory; in the parent frame
the lift of reflecting y and every earlier fibre coordinate). Zero modes = joint +1 eigenspace of commuting lifts (and of the Weyl projector of a
chiral parent); the index is tr(Γ_b P_Z) = #L − #R in spinor components (one 4D Weyl spinor = 2).

## §0 T1121 — source audit and task frame (audit; no operation)

The thirty Session 49 tasks were mapped onto the canonical documents: v7.10 §1.1/§3.1 (χ_k trigger, cascade), §2 (RVM), §3.6–§3.7
(compactification principle, fold address, origin of chirality, OP19/OP20), §4.5/§9.3 (peak count), Synthesis v3.9 (six paths, SM gates).
Printed formulas were re-derived rather than copied; three printed statements fail exact checks (T1122, T1127, T1131). The verbatim
original Task 8/9 and CFS A–F statements remain unrecoverable (as in Sessions 46–48); reconstructed working definitions are kept.

## §1 T1122 — dimensional audit of the χ_k trigger and the Weyl count (PROVEN_AND_IMPLEMENTED)

`ccdr-canonical-dimension-audit [k]`. With [G_k] = L^{k−2} and the printed A_{(k−1)D} of a (k−1)-dimensional boundary (L^{k−1}),
S_max = A/(4G_k) has dimension L¹: the printed χ_k is not dimensionless. It is dimensionless only if the boundary measure is (k−2)-dimensional
(the boundary of a (k−1)-dim spatial region), and the spacetime integral ∫ d^{k−1}x dt adds a further time dimension. Weyl components
n(n+1)(n+2)(n−3)/12: n = 3 → 0, n = 4 → 10, n = 5 → 35. The printed "4D Weyl vanishes / 5D has 10 components" is false: the identical
vanishing is at 3D and 10 is the 4D count.

## §2 T1123 — the hierarchy as an inverse system without a top (PROVEN_AND_IMPLEMENTED)

`compactification-hierarchy-truncation [b, J]`. Levels j = 0..J above b: spinor dimension 2^{⌊(b+j)/2⌋}; Myrheim–Meyer relation density
f(d) = ⟨R⟩/n² = Γ(d+1)Γ(d/2)/(4Γ(3d/2)) exact (f(4) = 1/20, f(5) = 64/3003, f(6) = 1/112, f(7) = 512/138567, f(8) = 1/660; half the
ordering fraction ⟨R⟩/C(n,2)), strictly decreasing, so the causal dimension of each level is determined; one (b+j)-dim Dirac spinor gives
2^{⌊(b+j)/2⌋−⌊b/2⌋} b-dim Dirac copies through j periodic circles (1, 1, 2, 2, 4 for b = 4); spectral dimension b + j for t ≪ R² and b for
t ≫ R². Every truncation J embeds in J + 1 and no level supplies an upper bound on j: the hierarchy is an inverse system with no derived top.
The observed dimension is independent of j; the inherited internal multiplicity is not.

## §3 T1124 — a single one-dimensional transition (PROVEN_AND_IMPLEMENTED)

`one-dimensional-transition [d, fibre, spin]`. D(D+1)/2 = d(d+1)/2 + d + 1 (metric, KK vector, radion) and for physical modes
D(D−3)/2 = d(d−3)/2 + (d−2) + 1, for all d. The fold Z₂ is odd on g_{μy}: it projects the KK vector and keeps g_{μν}, g_{yy}. Spinor zero
modes: periodic circle keeps the whole parent spinor (4 of 4 at D = 5), antiperiodic circle none, fold (lift +γ_y) half. A spacelike compact
fibre preserves the causal order of the base.

## §4 T1125 — composition of two transitions (PROVEN_AND_IMPLEMENTED)

`transition-composition [d, code1, code2]`. KK bookkeeping (d+2)(d+3)/2 = d(d+1)/2 + d·#vectors + #scalars for T², circle × fold and
fold × fold. Over all 36 code pairs (codes 0–5) at d = 4: 17 pairs admissible in both orders, 0 admissible in only one order, and for every
admissible pair the zero-mode dimension and the index are order independent (d = 3: 9 admissible). Composition of parent-frame transitions is
commutative wherever it is defined; two type-B folds never compose (anticommuting lifts).

## §5 T1126 — asynchronous cascade (PROVEN_AND_IMPLEMENTED, scoped)

`asynchronous-cascade-confluence [rule, n, levels, events]`, exhaustive over firing orders on a cycle of regions with the wall condition
|l_i − l_j| ≤ 1. Local trigger (rule 0, a region's saturation events depend only on itself): 4 regions at level 5 with events (1, 2, 1, 2) reach
21 states and a unique terminal state — confluent. Neighbour quench (rule 1, a firing removes the neighbours' pending events): 7 states,
2 terminal states — order dependent. Asynchronous cascades give a firing-order-independent outcome exactly when triggers are local.

## §6 T1127 — canonical RVM equations (PROVEN_AND_IMPLEMENTED; printed form FALSIFIED)

`rvm-canonical-equations [w, ν, c0, α̂]`. Mass dimensions of the printed v7.10 §2.1 terms C₀ + ν m²H²/M_pl² + αH⁴/H_I²: 4, 2, 2 —
inconsistent (F49-1). Consistent Solà form ρ_Λ = 3(c0 + νH² + α̂H⁴) (8πG = 1). With x = H² and F(x) = (1−ν)x − c0 − α̂x²: ρ_m = 3F(x),
Ḣ = −(3/2)(1+w)F(H²). For α̂ = 0 the exact solution is E² = 1 − Ω̃ + Ω̃(1+z)^{3(1+w)(1−ν)}, Ω̃ = Ω_m/(1−ν). The v1 P1 fit ansatz
E² = Ω_m(1+z)³ + Ω_Λ + νΩ_m((1+z)³ − 1) is identically ΛCDM with Ω_m → Ω_m(1+ν): ν is degenerate with Ω_m there (F49-2). Per Ω_m,
dE²/dz|₀ = 3 (exact) vs 3(1+ν) (v1); d²E²/dz²|₀ = 591/100 vs 6.06 at ν = 1/100.

## §7 T1128 — vacuum branches (PROVEN_AND_IMPLEMENTED)

`rvm-vacuum-branches`. Fixed points of ẋ = −3(1+w)√x F(x): Δ = (1−ν)² − 4α̂c0; for Δ > 0 two de Sitter points, the lower root an attractor
(late de Sitter) and the upper root a repeller (early unstable de Sitter / runaway); e.g. ν = 0, c0 = 3/16, α̂ = 1: roots 1/4, 3/4, Δ = 1/4.
α̂ = 0: unique attractor x* = c0/(1−ν). The asymptotic state depends on the initial data only through the side of x₊.

## §8 T1129 — α and the RVM (PROVEN_AND_IMPLEMENTED, no-go; F(α) NUMERICAL)

`rvm-alpha-ratio`. Regge–Λ stationarity gives κ4/κ2 = F(α) (Session 48 T1095, NUMERICAL): F(5/8, 3/4, 1, 3/2, 2, 3) = 20.79, 28.81, 33.22,
35.98, 37.05, 37.97, monotone. Since κ4/κ2 = Λa² needs the lattice length a, the RVM Λ(H) fixes a(α) = √(F(α)/Λ), not α; α does not
enter the RVM equations. α is a coupling-dependent shape parameter, not an RVM output.

## §9 T1130 — RVM and the compactification step (BLOCKED_WITH_EXACT_REASON)

`rvm-compactification-coupling [d]`. Einstein-frame KK ansatz: a² = 1/(2(d−1)(d−2)) (d = 4: 1/12), b = −(d−2)a; the vacuum term gives a radion
potential ∝ e^{2aφ}, monotone: no stationary radius from the RVM. At frozen radius, ν_d/ν_D = n_D/n_d = d/(d−2) per step (Friedmann
normalisation), telescoping along any chain; c0 and ν relative to 1/G are unchanged by the volume factor. Exact reason: no canonical RVM term
solves the radion equation, and no native RVM–radion coupling exists.

## §10 T1131 — peak-count audit (PROVEN_AND_IMPLEMENTED; printed values FALSIFIED)

`dimension-count-audit [N, ρ]`. E_N = Σ_{k=5}^{N} ρ^{k−5} = (1 − ρ^{N−4})/(1−ρ) < 1/(1−ρ). For N = 11: ρ = 3/10 → 1428259/1000000 (printed
1.4 ✓), ρ = 1/2 → 127/64 ≈ 1.98 (printed 3.0 ✗), ρ = 7/10 → 3058819/1000000 ≈ 3.06 (printed 5.0 ✗) (F49-3). E_N is bounded uniformly in N:
the peak count measures the depth of the observable residue history, not the parent dimension. No maximum dimension is proven.

## §11 T1132 — compact one-dimensional fibres (PROVEN_AND_IMPLEMENTED)

`fibre-classification [N]`. Simplicial circles (b = (1,1), χ = 0, 2 spin structures, 1 flat U(1) holonomy modulus) and intervals (b = (1,0),
χ = 1), independent of the subdivision n ≤ N; one metric modulus (the length). The fold of a 2m-gon by its vertex reflection has exactly
two fixed vertices and quotient the interval with m edges; the fold always produces two boundary points; 2 × 2 chiral boundary choices and
two spin lifts (±).

## §12 T1133 — Clifford reduction in every dimension (PROVEN_AND_IMPLEMENTED)

`clifford-dimensional-reduction [D]` (D ≤ 20). Exact anticommutators; ω central for odd D (two irreps, exchanged by γ_D → −γ_D = fibre
orientation reversal; their ω = ±i^k is the volume-form sign), ω anticommuting for even D (Weyl halves). Even D → D−1: each Weyl half is an
irreducible Cl(D−1) module. Odd D → D−1: γ_D = i^k ω_{D−1}, so the compact direction's gamma is the effective chirality, and S_D restricted
to Cl(D−1) is vector-like. Two steps double the multiplicity and preserve the parity of D.

## §13 T1134 — fibre Dirac index (PROVEN_AND_IMPLEMENTED)

`fibre-dirac-index`. Index of the vertex–edge coboundary d (L = vertices, R = edges): closed interval +1, open interval −1, mixed 0;
circle 0 for either spin structure and any holonomy; equal to #vertices − #edges and identical for every refinement n' ≤ n; discrete zero modes
equal the continuum ones (spectra 0,1,2,… / ½,3/2,… / 0,2,4,… / 1,3,… in units π/L). A circle fibre never creates net chirality. The fibre index
counts chirality of the effective content; the T1098 indices on S³ × S¹ are different (4D) invariants.

## §14 T1135 — chirality inheritance (PROVEN_AND_IMPLEMENTED)

`chirality-inheritance [D, irrep, weyl, orientation, k, codes]`. Examples (b = 4): D = 5 Dirac, one fold: zero modes 2, index ±2 (one 4D Weyl
spinor); D = 5 circle: 4, index 0; D = 6 two type-B folds: anticommuting, no zero mode; D = 6 type-A + type-B: index 2; a Weyl parent cannot be
folded (every single-coordinate lift anticommutes with ω_D); D = 6 Dirac circle then parent-frame fold: 4 zero modes, index 0 (the two 5D irreps
contribute opposite chiralities); D = 7 circle, circle, effective-frame fold: index 4.

## §15 T1136 — fold orientation (PROVEN_AND_IMPLEMENTED; OP20 preserved)

`fold-orientation-derivation [odd D]`. Over all 16 sign assignments (ε lift, o_y fibre orientation, o_t time arrow, o_s spatial orientation):
index = c0·ε·o_y·o_t·o_s with c0 = −2 at D = 5 (|index| 2; D = 7: 4); no proper subset of the four signs determines it; the existing
`CCDRChiralFold` sign ε5·arrow agrees when o_y = o_s = +1; the joint flip (ε, o_y) leaves the index invariant (the coordinate orientation alone is
gauge). The native incidence signs of [0,1] are (−1, +1); outward-normal bag projections at both ends give 0 zero modes (vector-like). The
incidence signs are derived; the lift sign is not. v7.10 §3.7 "handedness = sign(ε5 · arrow)" holds only with o_y and o_s fixed; OP20 stays OPEN.

## §16 T1137 — non-local fold transport (PROVEN_AND_IMPLEMENTED, scoped no-go)

`fold-nonlocal-transport [α]`. Slab kinds 0–3: 40/80/60/120 closed hinges, 9/18/14/28 simplices with ≥ 2 hinge loops, 6/12/11/22 simplices with
two holonomies sharing no ±1 eigenline of W; no flat projective (nor vector) fold section on any kind (45/95/72/152 faces). All 13 local face
configurations satisfy the isometry + normal and inverse laws; 2-3 and 3-2 moves preserve them. hop†hop is scalar on every face (9 distinct μ):
no fold-dependent second-order spectral coupling. Any native non-local functional whose zero set is the transport-compatible fold fields needs a
flat projective section (T1066), which does not exist: every such functional is frustrated. Scoped no-go for a global or locally consistent
transported fold field.

## §17 T1138 — can the RVM break S? (PROVEN_AND_IMPLEMENTED, no-go)

`rvm-s-breaking-test [face, α]`. S² = 1, [S, D0] = 0, S commutes with Γ and J; tr D0² = tr D0⁴ = 32; S maps ray 0 ↔ ray 1 and fixes T3R;
k1 = 10/3, 10/3, 2. Every RVM-relevant scalar is equal on the S-orbit and c0, ν, α̂ are module-independent: the canonical RVM has no order
parameter for S and cannot select the SM-like ray (B48-1 stands).

## §18 T1139 — RVM and the Higgs potential (PROVEN_AND_IMPLEMENTED; coefficients CONDITIONAL)

`rvm-higgs-coupling [f0, f2, f4, N, λ2]`. With V(q) = N(f0 − f2 q/λ2 + f4 q²/λ2²) (Session 48 shape, supplied f's): q* = f2λ2/(2f4) unchanged by
ρ_Λ(H) (q-independent); a running cutoff rescales q*, not its orbit or charge; the electroweak vacuum shifts only c0 (by N(f0 − f2²/(4f4))/3);
ν untouched. The RVM and the scalar sector are separable.

## §19 T1140 — compactification-induced matter (CONDITIONAL)

`compactification-chiral-matter [face, α, option, ε]`. Option 1 (lift γ_y ⊗ Γ_F): 4D chiralities per block (1, 1, −1, −1, −1, −1), pure colour
anomaly 0, Witten parity even, covariant charge space 3 → anomaly-free P' of dim 2 = Session 48 P, cubic vanishes, D0 even under the lift so
zero-mode Yukawas survive. Option 0 (fibre-only lift): pure colour anomaly 4 ≠ 0 — excluded. The result is CONDITIONAL: Γ_F is supplied by the
finite module, not derived by the compactification; gauge actions on zero modes are inherited from the parent module, not new derivations.

## §20 T1141 — chirality sweep over all histories (PROVEN_AND_IMPLEMENTED; physical reading CONDITIONAL on the lift frame)

`compactification-chirality-sweep [Dmax ≤ 9]`: all 45 768 histories to b = 4 from D = 5..9 (Dirac and, for even D, both Weyl parents).

| D | strict histories | with zero modes | non-zero index | max |index| | extended histories | non-zero | max |
|---|---|---|---|---|---|---|---|
| 5 | 6 | 5 | 4 | 2 | 8 | 6 | 2 |
| 6 | 108 | 19 | 8 | 2 | 192 | 30 | 4 |
| 7 | 216 | 13 | 0 | 0 | 512 | 34 | 4 |
| 8 | 3888 | 67 | 0 | 0 | 12288 | 190 | 8 |
| 9 | 7776 | 21 | 0 | 0 | 32768 | 162 | 8 |

**Theorem (parent-frame lifts).** With single-coordinate parent-frame lifts (codes 0–5) a non-zero 4D index occurs only for a Dirac parent with
D ∈ {5, 6} and every compact direction folded. Proof: the index needs Π(lifts) ∝ Γ₄ ∝ ω_D Π_{y>4} γ_y; each fold contributes γ_y or γ_yω_D, so
every compact direction must be folded with an odd number of type-A lifts; two type-B (or two type-A) lifts anticommute, so at most two folds
commute, hence D − 4 ≤ 2; a Weyl projector anticommutes with every single-coordinate lift; any circle leaves a direction unfolded.
With effective-frame type-A lifts (codes 6/7: reflection combined with an internal sign on the multiplicity inherited from earlier steps,
a T^k/Z₂-type action) chirality exists at every D ≤ 9 (e.g. D = 7: circle, circle, fold → index 4). In all histories |index| ∈ {2, 4, 8} (powers of
2, never 3), circles alone never give an index, and every non-zero index ends with a fold. Chirality inheritance from a deeper hierarchy is
therefore CONDITIONAL on an internal lift datum that the one-dimensional geometry does not fix (cf. Γ_F in T1140); the v7.10 §3.7 statement
holds for a 5D irreducible parent.

## §21 T1142 — Yukawa overlaps on the fibre (PROVEN_AND_IMPLEMENTED, no-go for flat profiles)

`fibre-yukawa-overlaps`. Native flat zero modes give the universal overlap O² = 1/(n+1) for every species: the effective Yukawa matrix is the
parent one times a common factor (moduli unchanged; Session 48 F47-8/T1101 stands). Supplied kink profiles (r ≠ 1, a Z₂-odd bulk mass) give a
non-separable pattern with ratio 16585265315609/30505766281 ≈ 543.7 at n = 10: hierarchies need a supplied bulk mass.

## §22 T1143 — continuum scale (PARTIALLY_PROVEN; base scale CONDITIONAL)

`fibre-continuum-dirac-scale [n]`. At fixed fibre length L = 1 with spacing 1/n: σ_k = 2n sin(πk/(2(n+1))), tr dᵀd = 2n exact; certified
σ₁/π ∈ [78150790775/78935480814, 100/101] at n = 100, |σ₁/π − 1| ≤ 2/n, σ_max ≥ 26048163175/130256569 ≈ 199.97 (unbounded): the fibre has a
native continuum limit with scale L (a modulus not fixed by the RVM, T1130). The CDT base remains BLOCKED (‖D‖²a² ≤ 700, Session 48) unless the
CDT 4-volume is identified with the RVM Hubble volume, a = H⁻¹N^{−1/4} (CONDITIONAL).

## §23 T1144 — heat kernel of the folded fibre (PROVEN_AND_IMPLEMENTED; CONDITIONAL on product geometry)

`fibre-heat-kernel-coefficients [face, α, ray, u]`, u = √(4πt)/(2L). Θ_N − Θ_D = 1 exactly (McKean–Singer for the fold). With the option-1
lift, k_i(u) = k_i^bulk + u k_i^chiral: ray 0 bulk (k3, k2, k1) = (2, 2, 10/3), chiral (0, 2, −2), sin²θ_W = 3/8 at u = 0 → 33/80 at u = 1/10;
T3R ray 1/2 → 11/20. The Session 48 finite ratio is the u → 0 limit; at finite L/√t the boundary term shifts it.

## §24 T1145 — anomaly inflow (PARTIALLY_PROVEN)

`compactification-anomaly-inflow`. g_P (dim 13): 9 invariant symmetric cubic tensors (1 + 4 + 2 + 2), all generators J-linear; option-1
anomaly tensor tr(ΓJT_a{T_b,T_c}) and mixed gravitational entries all zero; option 0: 91 non-zero entries. Each fixed point carries ½ of the
zero-mode anomaly; local cancellation ⇔ global; no bulk Chern–Simons inflow needed for option 1. The antifield-dependent jet-space H^{1,4}(s|d)
is still not computed natively (BBH count 2) — BLOCKED.

## §25 T1146 — P4 compactification parity (BLOCKED_WITH_EXACT_REASON)

`two-tier-compactification-parity`. B = closure of C × H × H' in TT: dim 32, centre span{1, i} with i² = −1 (B ≅ M₄(C)), only idempotents 0, 1:
no central Z₂ grading, and a non-central grading has no inner fluctuations (T1109). No B-native parity for a fold lift exists.

## §26 T1147 — general-N closed form of the curved BD expectation (PROVEN_AND_IMPLEMENTED; closes B48-10)

`cst-bd-symbolic-closed-form [a, b, Nmax]`. Proof (Javadoc of `IndependentPathsSession49`): the summand is a rational function of j with poles
of order ≤ 2 at −1..−P (the would-be pole at 0 cancels), partial fractions determined exactly and verified on more points than the degree;
alternating binomial sums Σ(−1)^l C(m,l)/(x+l) = m!(x−1)!/(x+m)! and the squared analogue with harmonic numbers give S₁(N) in closed form for
every N ≥ 4. Since Σc_k = Σc_k(k+1) = 0, lim S₁ = β_{2,2} whenever β_{1,2} = 0: limit ½ for ab > 0, 0 for ab = 0 (w separable). Matches the
ensemble sum for N = 4..Nmax and every Session 48 tabulated form; S₁(30; uv) = 340991286612143/1119127534925400.

## §27 T1148 — CFS γ-tail (PARTIALLY_PROVEN)

`cfs-gamma-tail-cover [K]`. Four certified intervals (l = 54, 73, 99, 135) on which f_l < 0 extend the Session 48 cover from 0.99 to 0.999 (grid +
Lipschitz margin, exact). The windows sit at z = l²ε ∈ [16, 30], inside the negative window z ≈ (13.1, 35) of the Mehler–Heine limit; a uniform
error bound for γ → 1 is still missing (OPEN). The CFS-A bracket is unchanged.

## §28 T1149 — P5 radical quotient (PROVEN_AND_IMPLEMENTED)

`cst-radical-quotient [perm]`. Inc/R⁴ keeps all links, so the order is recoverable from it. 9-chain: dim Inc 45, dim Inc/R⁴ 30, 7/12 of the
relations retained (15 lost, longest chain ≥ 5); 2D order (3,0,4,1,5,2,7,6): dim 29, every relation retained. Both quotients have dim ≤ 32, so
dimension alone does not forbid a map to M₄(C); faithfulness on the whole order still fails by T1112. Every ≤ 4-element
interval embeds in T₄ ⊂ M₄(C), and corners give a presheaf of local patch algebras: a non-faithful local coupling exists and retains every link.

## §29 T1150 — carrier constraint from the hierarchy (BLOCKED_WITH_EXACT_REASON)

`cfs-hierarchy-carrier-constraint [S, T, b, J]`. Multiplicities k_j = 2^{⌊(b+j)/2⌋−⌊b/2⌋} are unbounded in j, so S/k_j, 2S/k_j, T/k_j → 0; trace and
volume constraints are unchanged and do not block the dispersion. A native carrier constraint would need a fixed total multiplicity (a finite
top), which the hierarchy does not supply (T1123). P3 and P6 stay BLOCKED (B48-13 refined).

## Summary — six paths and SM gates (part of the T1121 audit)

Six paths OPEN (TASK1121_PLUS_SIX_PATH_MATRIX.json); SM NOT_DERIVED, 0/36 gates.
