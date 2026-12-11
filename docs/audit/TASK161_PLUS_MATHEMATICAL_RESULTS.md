# Tasks 161–196 — Mathematical results, proofs and counterexamples (Session 17)

Input HEAD `f78de6d58624809145233a05e132f5e6800234b2` (branch `ccdr-derivation-audit`). Grades: P0 open, P1 numerical/heuristic,
P2 exact finite computation/enumeration, P3 restricted analytic result with explicit hypotheses, P4 complete proof, P5 native
implementation + JUnit + independent control. Finite statements are never promoted to continuum statements.
"Native op" = registered `CCDRFinitePath.*` operation reachable through `DAOModuleFlow`/`TwoTierFlow`.
"Control" = `tools/test_task161_plus_independent.py` (different algorithms). "Evidence" = `tools/session17_evidence/*.py` with logs.

---

## A. P1 CDT–DA/O (Tasks 164–178)

### T164.1 Trace theorem for finite indices (P4; P5 on strips)

**Statement.** Let V be finite-dimensional, D: V→V diagonalisable with real spectrum (e.g. self-adjoint), and G an involution
(G² = 1, not necessarily self-adjoint) with GD = −DG. Then ker D is G-invariant and

  Ind(D,G) := tr(G|ker D) = tr G.

**Proof.** V = ⊕_λ E_λ (eigenspaces of D). If Dv = λv then D(Gv) = −GDv = −λGv, so G(E_λ) ⊆ E_{−λ}; since G² = 1, G is an isomorphism
E_λ → E_{−λ}. For λ ≠ 0 the subspace E_λ ⊕ E_{−λ} is G-invariant and, in the adapted block decomposition, G is off-diagonal, so its trace
there is 0. Summing block traces, tr G = tr(G|E_0) + Σ_{λ>0} 0. ∎

**Consequences.**
- T123 (Session 16) is the special case G = Γ⋆ = [[0,H],[H,0]], whose trace is 0 because it is off-diagonal. Thus Ind(D₂,Γ⋆) = 0 holds for
  **every** finite complex, boundary condition, relative/absolute complex, holonomy (flat or not), inner products, local coefficient system and
  fibre — not only on the tested strip. The only hypothesis responsible for the vanishing is tr Γ⋆ = 0. (Necessary and sufficient: for any
  admissible D₂, Ind = 0 ⇔ tr Γ = 0.)
- **T164.3 (gauge blindness, P4).** For any grading G independent of the gauge field, every index Ind(D_U,G) is independent of U (and of D
  altogether). A gauge-sensitive finite index therefore requires a U-dependent grading (Ginsparg–Wilson/overlap type Γ̂(U) = Γ(1 − aD_ov(U))),
  i.e. Task 169's setting. This is the precise structural reason behind the Session 16 gauge-blind results.
- **T164.2 (P4).** If a unitary K commutes with D and anticommutes with G, then KGK⁻¹ = −G gives tr G = 0, so Ind = 0. For D₂ = D ⊕ D̃, K = 1 ⊕ (−1)
  anticommutes with Γ⋆ (native flag = 1).
- Doubled gradings (native op `cdt-doubled-grading-trace-certificate`, P5): ε ⊕ ε gives 2χ; ε ⊕ (−ε) gives 0; Γ⋆ gives 0.
  Disk [2,3,2] (χ = 1): rows [1,1,…], [0,0,…], [2,2,…], [0,0,…]. Periodic P(3,3,3) (χ = 0): all zero. dim ker D = 2, dim ker D₂ = 4 on P(3,3,3).

**Smallest modification evading the zero (P4).** Any grading with tr G ≠ 0, e.g. ε ⊕ ε (index 2χ, still gauge-blind) — or a U-dependent
grading. No U-independent modification can give a gauge-sensitive index.

### T165 Classification of gradings anticommuting with D (P4)

**Statement.** For self-adjoint D with spectrum symmetric (dim E_λ = dim E_{−λ}, necessary for any G to exist), the involutions with
{G,D} = 0 are exactly G = ⊕_{λ>0} [[0, X_λ⁻¹],[X_λ, 0]] ⊕ G₀ with X_λ: E_λ → E_{−λ} any isomorphism and G₀ any involution of ker D.
Their indices are tr G₀ ∈ {−k, −k+2, …, k}, k = dim ker D. **Proof:** from T164.1 and the block form. ∎

**Locality (P4).** A range-0 (cell-diagonal) grading g = diag(g_σ ⊗ g_f(σ)) with {g,D} = 0 must satisfy g_σ = −g_τ whenever D_{στ} ≠ 0; on a connected
incidence graph this forces g = ±ε ⊗ g_f with g_f a fibre involution commuting with the link transports (gauge covariance). Then Ind = χ·tr g_f
(refinement-stable, gauge-blind). Degree-dependent signs, orientation twists and spin twists that are range-0 reduce to this form; non-local
gradings (X_λ arbitrary) are spectrally defined, not local, and do not survive refinement in any controlled sense. Accepted: none beyond ±ε ⊗ g_f.

### T166 / T167 Foliated CDT move law in every dimension (P2 for d ≤ 9; P3 for the χ-law)

**Setup.** Face types of a foliated d-dimensional CDT: spatial s_k (k vertices in one slice, 1 ≤ k ≤ d) and mixed (i,j) (i ≥ 1 vertices on
the lower slice, j ≥ 1 on the upper, i + j ≤ d + 1). The foliation-preserving moves are **generated** (not tabulated):
(a) cone extensions of the (a, d+1−a) bistellar moves of the (d−1)-dimensional slice by one apex above and one below;
(b) timelike Pachner moves (a, d+2−a) inside one sandwich whose two vertex sets A, B both meet both slices.
Typed fibre multiplicities m_t are move-invariant iff Σ_t (−1)^{dim t} m_t Δ_t = 0 for every move.

**Results (exact rational).**

| d | types | moves | rank | ⌊d²/4⌋ | typed-invariant dim | untyped (by dimension) |
|---|---|---|---|---|---|---|
| 2 | 5 | 3 | 1 | 1 | 4 | 2 |
| 3 | 9 | 7 | 2 | 2 | 7 | 2 |
| 4 | 14 | 14 | 4 | 4 | **10** | 3 |
| 5 | 20 | 25 | 6 | 6 | 14 | 3 |
| 6 | 27 | 41 | 9 | 9 | 18 | 4 |
| 7 | 35 | 63 | 12 | 12 | 23 | 4 |
| 8 | 44 | 92 | 16 | 16 | 28 | – |
| 9 | 54 | – | 20 | 20 | 34 | – |

- Rank = ⌊d²/4⌋ for d = 2..9 (P2; native op for d ≤ 8, Python generator for d ≤ 9, independent control for d ≤ 6). Conjecture (P0): for all d.
- The 2D (4) and 3D (7) Session 16 values are reproduced by the generator, so the S16 hard-coded tables are now independently certified.
- **Periodic product index.** For the staircase product K × S¹_T with closed slice K, Ind/T = Σ_k c_k(m) f_k(K). Every invariant functional
  annihilates all slice bistellar f-deltas (flag = 1 for every d), so Ind/T is a PL invariant linear in f(K).
- **Even d (including 4D): Ind ≡ 0 on closed periodic slices** (P2 on ∂Δ^d for all 10 4D invariant vectors; P3 for all closed odd-dimensional
  slices because the functional is affine in χ(K) = 0, using that bistellar deltas span the linear Dehn–Sommerville directions). Odd d:
  nonzero, e.g. d=3 max |Ind/T| on ∂Δ³ = 6 (13 nonzero basis vectors at d=5, max 32; d=7: 23, max 420).
- **The 3D lead does not extend to 4D.** Ind is extensive (∝ T), so it is not refinement-stable; the coefficient c(m) is a free integer
  determined by the chosen fibre multiplicities.
- **Uniform fibres give 0 (P4).** If m_t = m for all types, Ind = m·χ(K × S¹) = 0. A nonzero 3D index needs type-dependent fibres
  (m_v ≠ m_et); neither DA/O nor Two-Tier supplies such a type dependence natively.
- General (non-product) foliated configurations: the S16 law Ind = (m_v − m_et)Tχ(Σ) holds for every triangulation connected to the product
  by the generated moves — the ergodicity hypothesis is P3, unproved.
- Native op: `cdt-foliated-move-law-general` (d=4 row: [4,14,14,4,10,4],[1,1,1,0,0,0]). P5.

### T168 Range-r chirality on automorphism-free strips (P2/P5)

| strip | Aut (time-preserving) | r=1 | r=2 | r=3 | extra directions |
|---|---|---|---|---|---|
| [3,5,4] | 1 | 3/3 | 5/5 | 7/7 | 0 |
| P(3,3,3) | 6 (+6 time-reversing) | 3/3 | 5/5 | 12/12 | 5 + 5 |
| [3,4,3] | 1 (+1 reversing) | – | – | 7/7 | 0 |
| [4,4,4] | 8 | – | – | interrupted (outage) | – |

On the automorphism-free control the commutant/anticommutant grows by exactly 2 per range step (the native word span) with no extra
directions; on P(3,3,3) the extra directions equal |Aut_tp| − 1 = 5. **Conclusion (P2):** the Session 16 extra range-3 directions are lattice
automorphisms, not a chirality mechanism. Refinement families beyond these strips: P0.

### T169 Overlap index is charge-conjugation even (P4); torus extension (P1)

**Statement.** Let ε be a real grading, J complex conjugation in the real cell basis, D_U = d_U + d_U*, with conj(d_U) = d_{Ū}, and let W(U) be
Hermitian, built from d_U, d_U* with real coefficients and commuting with ε (W = f(D_U²), signed Hodge W = d*d − dd*, any degree-preserving
real polynomial). For H(U) = ε(iD_U + W(U) − m): H(Ū) = ε·conj(H(U))·ε, so spec H(Ū) = spec H(U), and every spectral index (signature, η,
number of negative modes) satisfies Ind(Ū) = Ind(U).

**Proof.** conj(H(U)) = ε(−iD_Ū + W(Ū) − m). Then ε conj(H(U)) ε = (−iD_Ū + W(Ū) − m)ε = ε(iD_Ū + W(Ū) − m) using εD = −Dε, εW = Wε. A Hermitian
matrix and its complex conjugate have the same spectrum. ∎

**Corollary.** Such an index cannot equal kQ for a C-odd topological charge Q (Q(Ū) = −Q(U)) unless k = 0. This holds for all W candidates in
the requested list that are real and degree-preserving (signed Hodge, curvature functions of D², doubled primal–dual with real mixing).
Evasion requires an orientation-odd (J-breaking) ingredient: an imaginary orientation term, a Hodge-star/volume-form term, or a non-real grading.

**Torus evidence (P1; periodic time is a minimal extension, not native).** On 5×5 and 6×6 tori with flux Q = −3..3: W_A = f(D²) gives 0;
W_B (signed Hodge) gives even-in-Q, non-topological indices with gaps ~1e-3; Γ⋆ and Γ' = iΓ⋆K give 0 (T164.2); primal–dual mixing
W = [[A, iSH],[−iSH, A]] stays even in Q because J∘K survives. On the cylinder the flux is not quantised, so no topological sectors exist.
**No-go (P4 within the stated class):** gauge covariance + reality + degree preservation ⇒ no index tracking a C-odd charge. Minimal extension:
closed oriented carrier + orientation-odd Wilson term (P0 whether it is local and refinement-stable).

### T170.1 Fourth-moment Wilson identity on general simplicial complexes (P4 structure; P2 exact checks; P5 native)

**Statement.** Let K be a finite simplicial complex with ordered vertices, ρ a unitary representation of dimension N, links U_{xy} ∈ ρ(G), and the
lowest-vertex transport (d_U φ)(τ) = Σ_i (−1)^i U_{min τ, min(τ−v_i)} φ(τ − v_i). Then tr D_U² = tr D² and

  tr D_U⁴ = tr D⁴ + 4‖d_U²‖² = tr D⁴ + 8 Σ_f μ_f (N − Re tr hol_f),  hol_{xyz} = U_{xy}U_{yz}U_{xz}*,

with μ_f = #{σ ∈ K : min σ = max f, σ ∪ f ∈ K}.

**Proof of the first equality.** D_U² = Δ_U + d_U² + (d_U*)², the three pieces shift degree by 0, +2, −2, hence are Frobenius-orthogonal:
tr D_U⁴ = ‖Δ_U‖² + 2‖d_U²‖². Expanding Δ_U = d*d + dd*: ‖Δ_U‖² = ‖d*d‖² + ‖dd*‖² + 2 tr(d*d dd*) and tr(d* d d d*) = ‖d²‖². Off-diagonal
blocks of d*d (resp. dd*) between distinct k-simplices are single products of unitaries, because two distinct k-simplices have at most one common
(k+1)-coface (their union) and at most one common (k−1)-face (their intersection); diagonal blocks are gauge-independent multiples of 1.
So ‖d*d‖², ‖dd*‖² are gauge-independent, and with d₀² = 0 the identity follows. ∎
The second equality (μ_f count) is the codimension-2 path count; it is verified exactly (Gaussian rationals) on ∂Δ⁴, a 7-vertex torus, a random
3-complex and a cone 3-ball with U(1), U(2) (Cayley-transform links) and U(2)⊗U(2), and natively on ∂Δ³, ∂Δ⁴, ∂Δ⁵ (P2/P5).

**Coefficient.** "8" is universal **per (face, multiplicity) pair**: μ_f = 1 for every face iff d = 2; on ∂Δ⁴ μ ∈ {1,2,3}; on ∂Δ⁵ max μ = 7.
Relation to the standard action S_W = β Σ_p (1 − Re tr U_p/N): the CCDR fourth moment is S = 8N Σ_f μ_f (1 − Re tr hol_f/N), an
**anisotropic, vertex-order-dependent** Wilson action in d ≥ 3; it is the standard one only in 2D. Matter representation enters through
ρ (character χ_ρ). Boundary plaquettes count with their (smaller) μ_f.

### T171 Higher moments (P2, U(1), exact symbolic)

| moment | [5,5,5] constant | gauge content |
|---|---|---|
| tr D⁴ | 1440 | −8 Re hol per face |
| tr D⁶ | 9500 | single plaquette 120(1 − Re hol) per face; two-plaquette terms (+120 total; +72 on [3,3,3]) |
| tr D⁸ | 69464 | hol² (+160), three-plaquette (−32), two-plaquette (2368) |
| tr D¹⁰ | 543160 | noncontractible spatial Wilson loops (−60) once 2k ≥ 2L |

On [3,3,3] noncontractible loops already appear in tr D⁶ (−36). **Conclusion:** the moment hierarchy mixes plaquette, multi-plaquette and
winding loops with growing coefficients; on small slices topology enters at low order.

### T172 Continuum Yang–Mills from CCDR (P3 analysis; P0 for a proof)

For the spectral action Σ_k f_{2k} Λ^{−2k} tr D_U^{2k}: (i) the moment series is not a controlled expansion (coefficients grow, T171);
a controlled limit needs the heat-kernel regime (large lattice time t ~ (aΛ)^{-2}) where all loops contribute; (ii) in d = 4 the F² term is
marginal with coefficient f₄(aΛ)^{−4}·c, so a finite continuum coupling needs aΛ fixed — the lattice spacing is the cutoff; (iii) the
μ_f anisotropy must be averaged by a statistical ensemble of orderings/triangulations (isotropy tuning). In 2D Σ_f F_f² ~ a² ∫F².
**Obstruction:** no refinement sequence of native CDT data is known that removes the μ anisotropy and keeps the moment expansion convergent.
Yang–Mills is **not** derived in the continuum.

### T173 Canonical colour-commuting su(2) on so(8) ⊖ g₂ (P4/P5)

Colour su(3) = Stab_{g₂}(e₇) inside Der(O) acting on canonical modules with no supplied multiplicity (native op
`octonion-colour-commutant-module-certificate`):

| module | dim | su(3)-singlets | End_su(3) | compact commutant | derived |
|---|---|---|---|---|---|
| O | 8 | 2 | 6 | 2 | 0 |
| N = so(8) ⊖ g₂ ≅ 7 ⊕ 7 | 14 | 2 | 12 (= M₂(R) + M₂(C)) | 5 (= so(2) + u(2)) | **3 = su(2)** |
| so(8) = 7 ⊕ 7 ⊕ 14 | 28 | 2 | 23 | 10 | 8 (= su(3)) |

**T173.1.** N carries a canonical su(2) commuting with colour, acting as a doublet on the coloured part (two colour triplets, complex (3,2))
and trivially on the two colour singlets.

**T173.2 (no-go for lepton doublets, P4).** For any real G₂-module V = 1^a ⊕ 7^b ⊕ 14^c ⊕ 27^e the su(3)-singlet subspace has dimension
a + b + e (14|su(3) = 8 + 3 + 3̄ has no singlet; 27 has one). The compact su(3)-commutant preserves it and acts through a compact subalgebra of
so(a+b+e). A weak doublet of colour singlets needs su(2) acting without trivial summand on it, i.e. a + b + e ≥ 3 (and ≥ 4 for a pseudo-real
doublet). All canonical octonionic modules (O, ImO, Λ²O, so(8) ⊖ g₂, Der O) have a + b + e ≤ 2, so their compact commutant acts on singlets through
so(2) — abelian — and the derived su(2) acts trivially. A lepton doublet therefore requires external multiplicity (≥ 4 copies). ∎
The module N is vector-like: no native grading separates doublets from singlets in an SM pattern (right-handed quarks are absent; see T175).

### T174 Z₆ quotient and hypercharge (P4)

On N the kernel of SU(3) × SU(2) × U(1)_q → GL(N) contains Z₆ = ⟨(ω, −1, z₀)⟩ for **every** q, because the only charged multiplet is a single
(3,2)_q and z₀^q = −ω̄ is always solvable. The Z₆ identification is therefore automatic and carries no information; q is a free parameter.
The SM Z₆ is nontrivial only because all SM multiplets must be compatible simultaneously, and N lacks leptons and quark singlets. **Not derived.**

### T175 Colour–weak compatibility (P3)

su(3) and the T173 su(2) commute on N by construction; the module is real (real structure J = id), faithful for (SU(3)×SU(2))/Z₆-type actions.
A grading commuting with both can only be ±1 on the isotypic pieces {coloured, singlets}; declaring the coloured doublets "left" makes the
colour singlets "right", which is the wrong pattern (SM right-handed fields include coloured singlets u_R, d_R). The previous finite Dirac
operator (Tasks 113/119) does not commute with this su(2): the internal symmetry is not a gauge symmetry of the tested D.

### T176 Generations (P3/P4)

From T166/167: Ind = c(m)·T·χ(Σ) (3D, ergodicity assumed) — c(m) is free; even d closed: 0; uniform fibres: 0; extensive in T.
Spin structures and holonomy sectors cannot change any fixed-grading index (T164.3). **Verdict: a generation number is free (odd d with
type-dependent fibres) or impossible (even d, uniform fibres); it is never forced.**

### T177 Anomalies, Higgs, Yukawa (P4 upstream obstruction)

No chiral representation is derived (T173.2, T175, T176). The only derived candidate (N) is vector-like, so all its gauge anomalies vanish
trivially — this is not the SM cancellation. Higgs representation, potential, Yukawas, masses, mixing and neutrinos are not derived; none
is inserted.

### T178 P1 synthesis: finite gauge–fermion action (P3)

The most complete native finite action is
S = tr f(D_U²/Λ²) + ⟨ψ, D_U ψ⟩, ψ ∈ C•(K) ⊗ N, with links in SU(3) × SU(2) acting on N.
Derived (finite level): geometry (CDT complex), fermion kinetic term (Kähler–Dirac, taste-degenerate), gauge kinetic term (T170, anisotropic
Wilson), internal symmetry su(3) ⊕ su(2) ⊕ so(2) commutant (T173). Not derived: chirality, hypercharge value, scalar sector, interactions,
continuum.
**T178.1 (conditional output, P3/P4).** With fibre exactly N, χ_N(g,h) = 2 + 2 Re(χ₃(g)χ₂(h)); for hol = exp(A₃⊗1 + 1⊗A₂),
14 − Re χ_N = 2‖A₃‖² + 3‖A₂‖² + O(A⁴) (‖A‖² = −tr A²). Hence the bare plaquette couplings satisfy **1/g₃² : 1/g₂² = 2 : 3** at the lattice
scale (Dynkin indices of (3,2)). This is an output of the construction, not an input; it is not a physical prediction because N lacks leptons
and chirality, and RG running is not derived.

---

## B. Other paths (Tasks 179–186)

**T179 (P4 Two-Tier, P4).** T164.1 uses only the linear graded structure, so on the Two-Tier carrier Ind(D₂,Γ⋆) = 0 and Ind(D,ε⊗g) = χ·tr g.
The foliated law depends only on graded fibre dimensions m_t; the Dixon associator and the twisted bulk product do not enter. The native
Two-Tier carrier is uniform across cell types, so the 3D foliated index is 0 (T166, uniform fibres). The nonzero 3D law does not survive
without a non-native type-dependent fibre assignment. DA/O modules and complex structures are not transferred.

**T180 (P4 Two-Tier Wilson).** tr(L_aL_b) = 8 Re(ab), tr(L_aL_bL_c) = 8[Re((ab)c) − Re((a'b')c')] (native op
`octonion-left-multiplication-trace-law`; control with a different Fano convention). The correction is the G₂ 3-form, so an "octonionic
plaquette" Re((ab)c) is **not** the trace of the matrix holonomy. T170 transfers to the Dixon boundary only as a statement about SO(8)
(or SO(128)) matrix transports, and to the associative bulk as an ordinary matrix statement. The boundary fold is additive, not
multiplicative, so no holonomy is transported across it.

**T181 (P2 CST–DA/O).** For random 2-orders (uniform permutations), exhaustive N ≤ 10: invertible counts 1, 8, 180, 8064, 604800 = C_k (k!)²,
k = N/2, det ∈ {0,1}, hence P(invertible) = C_k(k!)²/(2k)! = 1/(k+1) = **2/(N+2)** exactly for N ≤ 10 (P2). Sampling N = 12, 14, 16, 20
is consistent (P1; largest deviation 2.1σ at N = 16: 0.11206 ± 0.00045 vs 1/9 — worth resampling). Odd N: P = 0 (P4). Pf = Σ over perfect matchings of the comparability graph of (−1)^{crossings}. General proof: P0
(equivalent to a bijective count of invertible permutations by C_k (k!)²).

**T182 (P2 CST gauge).** With U(1) ≅ SO(2) links on relations, the real 2N × 2N operator A_U satisfies **Pf(A_U) = det(iK_U)** (K_U the complex
skew-Hermitian Pauli–Jordan operator; float check 240 cases, max rel. deviation 1e-15; standard realification identity, P3). The Z₂ index
becomes sign det(iK_U) = (−1)^{n₋(iK_U)}: gauge-invariant and gauge-sensitive, and nonzero even for odd N — so U(1) links evade the even-fibre
trivialisation, but the result is a spectral-flow parity (η mod 2) that changes across a codimension-1 wall in link space; it is not
topological (P1/P3). Causal support and covariance are immediate; refinement and large-N: P0.
**Correction to Session 16:** Pf(A ⊗ I_m) = Pf(A)^m holds in block ordering; in Kronecker (i,a) ordering
Pf(A ⊗ S) = (−1)^{(N/2)·m(m−1)/2} Pf(A)^m (−1)^{(N/2)m₋} |det S|^{N/2} for symmetric invertible S (exact, 120/120 random cases; proof by Sylvester
congruence, P4). The trivialisation conclusion is unchanged.

**T183 (P4 CFS erratum + P1).** From S(½(μ+μ̄)) = ½S(μ) + ½S(μ̄) − ¼Q, Q = S(μ − μ̄): if μ minimises S over a convex class containing the mixture
and S(μ) = S(μ̄), then S(mix) ≥ S(μ) forces **Q ≤ 0**, and strict energetic chirality (mixture strictly worse) holds iff **Q < 0**. Session 16's
"Q ≥ 0 / Q > 0" has the wrong sign. The mixture is admissible because the boundedness kernel tr(x²y²) is PSD. **[Session 18 erratum: false for the native functional. For n = 1, Q_B = 2Q_S exactly (TASK197_PLUS_MATHEMATICAL_RESULTS.md, C2), so the mixture increases the boundedness functional exactly when Q_S < 0; the lemma holds for the κ-action or an inactive constraint. Also: the C-even overlap no-go of T169 obstructs 2D only — the 4D instanton number is C-even (T199).]** Float survey (fraction with Q < 0):
n=1,f=2: 9/400; n=1,f=3: 16/400; n=2,f=4: 0/400. Global higher-rank minimisers: P0.

**T184 (P4 selector no-go).** The CFS action is invariant under the antiunitary conjugation; minimisers come in mirror pairs. A selector
needs a conjugation-odd term — the same structural requirement as T169. None is native.

**T185 (P4 P5 CST–Two-Tier).** By the T182 tensor law, any real symmetric fibre form S on an even-dimensional fibre gives a Pfaffian sign independent
of the causal set up to the constant factor; all native Dixon/bulk fibres are even-dimensional, so trivialisation is unavoidable with real
fibre forms. Only a complex (U(1)) link structure changes this, giving the non-topological parity of T182.

**T186 (P3 P6).** The Dixon norm is conjugation-invariant, so a boundary term built from it preserves the mirror symmetry; the T183 lemma
persists with S replaced by S + S_∂. The fold is additive, so no multiplicative boundary action exists. Strict chirality conditions: Q_total < 0;
no native mechanism makes it negative.

---

## C. Foundation substitutions (6 directions)

| direction | map | status |
|---|---|---|
| CDT → CST | transitive closure of upward timelike edges (acyclic) → poset | exists, not injective; loses cochain parity. Strips: P(3,3,3) → N=9, 21 relations, Pf = 0; [3,4,3] → Pf = −1; [3,5,4] → Pf = 1 (P2) |
| CST → CDT | needs a foliation by antichains + filling | no canonical map (P3); generic orders are not manifold-like |
| CDT → CFS | regularised Dirac sea: negative spectral subspace of D gives F(x) = ψ(x)ψ(x)* | constructive (P3); loses ε and the Z index |
| CFS → CDT | spectral causal relation (spectrum of xy) | partial: to a causal graph only (P3) |
| CST → CFS | Sorkin–Johnston positive part of iΔ gives F(x) | canonical (P3) |
| CFS → CST | causal relation + transitive closure when acyclic | partial (P3) |

Indices do not transfer: CDT has a Z index fixed by tr G (T164), CST a Z₂ Pfaffian (trivial for real even fibres, a non-topological parity
for U(1) fibres), CFS no grading (mirror energy gap only).

## D. Layer substitutions (Tasks 187–191) and nine directions (Tasks 192–196) — restricted results

- **T187 GFT ↔ EPRL (P3).** GFT perturbative amplitudes are spin-foam amplitudes; EPRL is a choice of GFT interaction kernel (Y-map simplicity).
  EPRL → GFT is an embedding at the level of perturbative amplitudes; GFT → EPRL is a projection (non-perturbative condensate sector has no
  EPRL counterpart): partial equivalence, not identity. The matter-labelled edge identity extends to complete amplitudes only for factorised
  vertex kernels A_v = A_v^grav ⊗ A_v^matter; coupled fermion vertices do not factor (P0 whether a native factorisation exists).
- **T188 TGFT-RG (P3).** One-loop two-vertex contraction of valences a, b generates valence a + b − 4, so a polynomial truncation is closed only
  if max valence ≤ 4. Sextic generates octic, octic generates 12-valent, etc. Whether the generated operators are irrelevant depends on
  power counting (just-renormalisable rank-4 φ⁶ melonic models have them irrelevant); the CCDR group/rank power counting is not specified,
  so the existence of a stable trajectory is P0.
- **T189 TN/HaPPY (P3).** A HaPPY code needs (i) exponential layer growth N_{t+1}/N_t → q > 1 (hyperbolic tiling) and (ii) perfect tensors
  (AME states) with the right leg number and bond dimension. Native strips with bounded slice sizes are flat cylinders, violating (i); a CDT
  analogue requires a growing-slice ensemble, which is not native. Tree networks are not codes.
- **T190 Geometry (P3).** E(r) = σA(r) − P V(r) with A ∝ r^{d−1}, V ∝ r^d has a single critical radius r* = (d−1)σ/(dP)·const, a maximum:
  below it configurations evaporate, above it they grow without bound (eternal attractor). Stable compactification needs an extra term
  growing faster than V at small r or a confining term at large r (curvature/Casimir/spinor energy); none is derived.
- **T191 RVM/AQN/DCN (P0/P3).** Interfaces are phenomenological; ν = 0.00508 ± 0.0012 (OP11_RESOLVED_JOINT) unchanged. Not logically required by
  the SM derivation; not forced in.
- **T192 (P4).** γ = √(G^{ij}∂_iV∂_jV)/V is coordinate-invariant; |∂_iV|/V is not. For V = V₀ρ^{−n}, G_ρρ = k/ρ²: γ = n/√k.
- **T193 (P4).** Seesaw [[0,m],[m,M]]: λ± = (M ± √(M²+4m²))/2, light λ₋ = −m²/M + m⁴/M³ − …, |λ₋ + m²/M| ≤ m⁴/M³; matrix case
  λ_light = −m M⁻¹ mᵀ + O(‖m‖⁴‖M⁻¹‖³) when ‖m‖‖M⁻¹‖ < 1/2. No derived fermion operator to connect (T177).
- **T194 (P4 standard).** N(V₁) | N(V₂) = n ~ Binomial(n, V₁/V₂); N(V_t) − ρV_t is a martingale; Bernstein concentration. No new CCDR consequence derived.
- **T195 (P3).** θ̄ = θ − arg det(M_u M_d). The spectral action of a real D contains no θ-term; with real native mass operators arg det ∈ {0, π}.
  θ̄ = 0 is not protected beyond this reality assumption; it remains an input.
- **T196 (P3).** Gleason: noncontextual additive probability on a Hilbert space of dim ≥ 3 gives Born weights; CCDR supplies neither the
  noncontextuality nor the χ → 1 mechanism. The probability measure must be supplied.

## E. Proof-dependency summary

T164.1 → {T123, T164.2, T164.3, T165, T176, T179}; T164.3 → T169 setting; T169 → T184 (same J-symmetry obstruction); T170 → {T171, T172, T178, T180};
T173 → {T174, T175, T177, T178.1}; T166/167 → {T176, T179}; T181 → T182 → T185; T183 → T186. Machine-readable: `TASK161_PLUS_PROOF_DEPENDENCIES.json`.
