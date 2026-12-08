# Tasks 197–241 — mathematical results (Session 18)

Input: `ccdr-derivation-audit` @ `420f1939f7266b68e659792dd1e22cb531b5556b` (parent `f78de6d`), clean tree.
Session 18 changes are an **uncommitted** delta (HEAD's only available identity is the placeholder `Your Name <you@example.com>`, which
the mandate forbids). Grades: P0 open · P1 numerical · P2 exact finite · P3 restricted analytic · P4 proof under stated hypotheses ·
P5 native op + focused JUnit + independent control. A P5 grade covers only the exact finite statement the operation computes.

Native operations added (all `CCDRFinitePath.*`, owner `CCDRFinitePathAlgebra`, Vec(Q) → Mat(Q)):

| op | owner method | DAOModuleFlow | TwoTierFlow | path status |
|---|---|---|---|---|
| `cdt-wilson-overlap-index-certificate` [L,Q,q,mode,seed] | `FiniteAlgebraFieldAction.cdtWilsonOverlapIndexCertificate` | yes | yes | shared spinor-fibre statement; algebra-blind |
| `wilson-ordering-average-certificate` [variant] | `FiniteAlgebraFieldAction.wilsonOrderingAverageCertificate` | yes | yes | shared combinatorics |
| `cdt-foliated-move-rank-theorem` [d] | `FiniteAlgebraFieldAction.cdtFoliatedMoveRankTheorem` | yes | yes | shared combinatorics |
| `octonion-colour-su2-representation-certificate` [1] | `FiniteAlgebraFieldAction.octonionColourSu2RepresentationCertificate` | yes | **no** | DA/O-native |
| `cst-two-order-pfaffian-modular-census` [N] | `FiniteCausalSet.pauliJordanModularCensus` | yes | yes | shared linear algebra |
| `cst-u1-gauged-pauli-jordan-certificate` [seed,steps,perm…] | `FiniteCausalSet.u1GaugedPauliJordanCertificate` | yes | yes | shared linear algebra |

Focused JUnit: `Task197To241CampaignExactTest` (9 tests). Independent controls: `tools/test_task197_plus_independent.py` (9 tests).
"Shared" means the same finite identity is reachable from both facades; it is **not** evidence of a DA/O- or Two-Tier-specific derivation.

---

## Part 0 — corrections

**C1 (Task 218, CFS sign; source fixed).** Definition (unchanged): `Q_S = 2S(ρ)+2S(ρ̄)−4S(½ρ+½ρ̄)`. If ρ minimises S over a convex
admissible class that contains the mirror mixture and S(ρ)=S(ρ̄), then `S(mix) ≥ S(ρ)` and `Q_S = 4(S(ρ)−S(mix)) ≤ 0`; strict energetic
chirality ⇔ `Q_S < 0`; `Q_S = 0` is the degenerate case. Javadoc of `FiniteCausalFermionSystem.hermitianMirrorEnergyGap()` corrected
(it still said `Q_S ≥ 0 / Q_S > 0`). Repository search: the only remaining stale statement is the historical row in
`SESSION16_REPORT_Tasks123-160.md` line 44, which already carries the erratum at line 112; `TASK161_PLUS_SOURCE_AUDIT.md` row flags it.

**C2 (new, Task 218/219 — Session 17 claim falsified).** `TASK161_PLUS_MATHEMATICAL_RESULTS.md` says "the mixture is admissible because
the boundedness kernel is PSD". **False for the native functional.** Theorem C2 (P4, n = 1, C² Hermitian support with det x, det y ≤ 0):
for every pair, `B(x,y) − B(x,ȳ) = 2[L(x,y) − L(x,ȳ)]`. Proof: det(xy) = det x det y ≥ 0. If xy has real spectrum,
`L = Σλ² − ½(Σ|λ|)² = ½tr² − 2det` and `B = (Σ|λ|)² = tr²`; if the spectrum is a complex-conjugate pair, `L = 0`, `B = 4det`.
In all four real/complex combinations the B-difference is twice the L-difference, and det(xy) = det(xȳ). Summing with the weights gives
**`Q_B = 2Q_S` exactly**, so `B(mix) = B − Q_S/2`. Consequences: (i) the mixture *increases* the boundedness functional exactly in the
chiral case Q_S < 0, so with an **active** boundedness constraint the minimiser argument does not apply there (chirality is not excluded,
nor established); (ii) for the κ-action S + κB (multiplier form, no constraint) `Q = (1+2κ)Q_S` and the C1 lemma holds unchanged.
Evidence: exact survey (seed 18) 400 measures → Q_S<0: 5, >0: 347, =0: 48, and Q_B = 2Q_S in all; 4 000-measure survey: every Q_S<0 case
has Q_B = 2Q_S. JUnit `task218…` (300 exact measures, identity + mixture identity + minimiser inequalities + equality case);
independent control `CfsIdentityControl` (pairwise identity from exact trace/det case split, 500 pairs). Grade **P4/P5**.

**C3 (Task 181 / 214, N = 10 exactness).** S17's N = 10 count came from float64 determinants. Now certified twice by exact methods:
(a) native `cst-two-order-pfaffian-modular-census`: skew elimination mod p = 2 147 483 629 with Hadamard lift (|Pf|² ≤ (N−1)^{N/2} < (p/2)²,
so the residue determines Pf exactly); (b) independent: vectorised int64 fraction-free Bareiss determinant over all 10! orders (exactness
asserted at each division). Both give 604 800 = C₅(5!)² invertible orders. Grade P2 (exact finite) — the general formula remains P0 (T213).

**C4 (scope controls audited).** Native generated move op d ≤ 8 (S17) — now `cdt-foliated-move-rank-theorem` d ≤ 16 plus a proof (T207);
explicit vertex-set control now d ≤ 9 (T208). Range r = 4 now certified (T211). Octonionic su(2) is a colour-commuting action on the
coloured part only; vector-like; no lepton doublet (unchanged). Two-Tier matrix-level transfer ≠ multiplicative Dixon transfer (unchanged).
S17 verification was local, not remote CI (unchanged; the same holds for Session 18).

---

## Part A — P1 CDT–DA/O (Tasks 197–212)

### T197 — gauge-dependent gradings (P4)
Setting: finite Hermitian space V, connected set 𝒜 of gauge fields (e.g. U(1)^links or SU(N)^links, both connected), D_U Hermitian,
G: 𝒜 → End V with G(U)² = 1, G(U)* = G(U), {G(U), D_U} = 0. **Theorem 197.1.** Ind_G(U) := tr(G(U)|ker D_U) = tr G(U) (nonzero
eigenspaces of D_U are paired λ ↔ −λ by G, so they contribute zero), and tr G(U) ∈ ℤ. If G is continuous on 𝒜, Ind_G is constant on 𝒜.
Hence every cell-local or bounded-range grading that depends continuously on U — including gauge-covariant ones G(U^g) = ΩG(U)Ω* — is
gauge-blind. **Classification.** (a) cell-local / bounded range, continuous: constant index (blind). (b) spectrally defined G = f(D_U):
commutes with D_U, so it anticommutes only on ker D_U — no solution with nonzero index unless G is chosen discontinuously on spectral
walls. (c) Ginsparg–Wilson pair (γ5, Γ̂(U) = γ5(1 − D_ov(U))): the two gradings differ, `γ5 D_ov + D_ov Γ̂ = 0`, so Theorem 197.1 does not
apply; Ind = −½ tr(Γ̂) = −½ sig H(U), H = γ5(D_W − m). Γ̂ = −sign H(U) is an involution, Hermitian, gauge covariant and continuous **only on
the admissible set {H(U) invertible}**, whose connected components are the topological sectors. **Exactly which assumption must change:**
continuity of the grading on the whole connected field space. Gauge sensitivity of the index requires a grading that is discontinuous on
walls {det H(U) = 0} (spectral walls), i.e. a non-polynomial spectral construction. (d) nonlocal G: allowed, but refinement-compatible
only if exponentially local (T201). Refinement-compatible solutions: (c) on admissible fields (HJL-type bound, T201).

### T198 / T200 / T202 — exact overlap construction and index (2D: P5; 4D: P1)
Carrier: L×L periodic square torus (closed, oriented). It is the cubical carrier, equivalently a triangulated torus **with a coordinate
frame** — the frame and the C² Clifford fibre are added structure beyond the native simplicial cochain complex. γ1 = σ1, γ2 = σ2,
γ5 = −iγ1γ2 = σ3 (the Clifford volume form: orientation-odd). Wilson–Dirac D_W with r = 1, H = γ5(D_W − m), m = 1. The overlap operator
D_ov = 1 + γ5 sign H is defined; the op never forms sign H numerically — Ind(D_ov) = −½ sig H is computed by **exact Gaussian-rational
Hermitian congruence** (`exactHermitianInertia`). Links: exact rational points of U(1) (inverse stereographic projection, denominator 16)
approximating the constant-curvature field of charge Q; U(2): diag(u,1) followed by a rational SU(2) gauge rotation (non-diagonal links).
Results (all exact):
- U(1), L = 4: Q = −2…2 → Ind = −Q, n₀(H) = 0 (H invertible, i.e. admissible); L = 6, Q = 2 → −2; L = 3 U(2) → −1; L = 4 U(2) → −1.
- charge-2 representation (u ↦ u²) on Q = 1: Ind = −2 (= −measured charge of the represented field).
- Gauge covariance **exactly**: H(U^g) = Ω H(U) Ω* entry by entry, Ω = ⊕_x 1_spin ⊗ g(x); hence identical index.
- C-odd: Ind(Ū) = −Ind(U). Orientation-odd: reflection x ↦ −x flips both Q and Ind.
- Doubler window m = 3: Ind = +Q (spectral flow through the two m = 2 doublers adds 2Q) — the index depends on the admissibility window.
Classification (T200): a topological index (equals −Q_measured, gauge invariant, changes only when H acquires a zero mode).
Native op: `cdt-wilson-overlap-index-certificate`; JUnit `task198…`, `task200…`. Independent control (`OverlapIndexControl`): realified
real-symmetric matrix in spin-major ordering, own rational points (denominator 10), Fraction LDLᵀ inertia; checks Ind = −Q for Q = −1,0,1,2,
C-conjugation, a random rational gauge transform, the doubler window. Runtimes: L = 4 U(1) < 1 s; L = 6 7 s; U(2) L = 4 3 s.
4D (P1, float64 with Weyl margin): L = 4, n = 1024, constant fluxes (q12,q34): Ind = −Q for Q = q12·q34 ∈ {0, ±1, 2, 4}; **C-even**
(Ind(Ū) = Ind(U)), gap of H 0.27–1.0 ≫ float error (‖H‖ ≈ 7) so the signature is exact given the computed spectrum.
`tools/session18_evidence/wilson4d.py`, output `outputs/wilson4d_out.txt`.

### T199 — orientation-odd local terms (P4 classification of the listed candidates)
- Clifford volume form γ5 = −iγ1γ2 (2D) / γ1γ2γ3γ4 (4D): orientation-odd, gauge-invariant, non-real in 2D. Under C: 2D index C-odd,
  matching the C-odd 2D charge; 4D index C-even, matching the C-even instanton number. **So the S17 C-even overlap no-go (real W) obstructs
  2D only; it is not an obstruction in 4D.** Works (T198).
- Primal-cochain Hodge star: a degree-reversing involution on C^•(K) needs f_k = f_{d−k}; on a closed triangulated surface
  f₂ = 2(f₀ − χ), so f₂ = f₀ only when f₀ = 2χ (e.g. ∂Δ³); a torus has f₂ = 2f₀. **No-go** on primal cochains (P4); on primal ⊕ dual it is the
  S17 doubled grading, whose index vanishes (T164.2).
- Curvature / oriented incidence: local gauge-covariant densities such as Im tr U_p are orientation-odd and C-odd and may be added to W as a
  mass term m(x); any such term depends continuously on U, so by T197.1 it cannot by itself produce a gauge-dependent index; it only moves
  the walls.
- Imaginary/antiunitary-breaking: iε squares to −1 (not a grading); ε·(real) gradings are C-even (S17).
- Refinement: γ5 is ultralocal and refinement-invariant; the overlap operator is exponentially local on admissible fields (T201).

### T201 — locality / refinement (P4 bound; P1 data; P3 for uniformity)
**Lemma 201.1 (P4).** Let H be Hermitian with nearest-neighbour range 1, spectrum in [−M,−g] ∪ [g,M]. For every ρ < ρ₀ = (M+g)/(M−g)
there is C = C(ρ,g,M) with ‖sign H (x,y)‖ ≤ C ρ^{−⌊(d(x,y)−1)/2⌋}. Proof: sign H = H (H²)^{−1/2}; t^{−1/2} is analytic in the Bernstein
ellipse of [g², M²] with parameter ρ₀, so the degree-k Chebyshev approximant p_k has sup-error ≤ C ρ^{−k}; H p_k(H²) has range 2k+1.
Data (2D, Q = 1): gap g = 0.799, 0.912, 0.951, 0.968, 0.978, 0.988 for L = 4, 6, 8, 10, 12, 16 (M ≈ 3), index −1 throughout; at L = 16 the
measured decay is ≈ 0.966 per link for Q = 0…3, consistent with the bound ρ₀^{1/2} ⇒ ≥ 0.34 per link. **Uniformity in L** needs a gap
bound uniform under refinement; for smooth (admissible) fields this is the Hernández–Jansen–Lüscher theorem (external, cited, P3 here).
A continuum locality theorem is not claimed.

### T203 / T204 — ordering averages of the Wilson multiplicity (P4 formulas, P5 enumeration)
μ_f (S17) = #{τ ∈ lk f ∪ {∅}: every vertex of τ lies above max f} = #{simplices σ ⊇ f of dim ≥ 2 whose three lowest vertices are f}.
**Theorem 203.1.** Under the uniform vertex ordering: `E μ_f = Σ_{τ ∈ lk f ∪ ∅} 1/C(|τ|+3, 3)`, `E μ_f² = Σ_{τ,τ'} 1/C(|τ∪τ'|+3, 3)`; and
`Σ_f μ_f = Σ_{k≥2} f_k(K)` for **every** ordering. Corollaries (closed d-manifolds, lk f a (d−3)-sphere):
d = 2: μ ≡ 1. d = 3: lk f = S⁰ ⇒ E μ_f = 3/2, Var μ_f = 9/20 for **every** face of every closed 3-manifold (isotropic in mean; nonzero
covariances (3D closed: Var μ_f = 9/20 exactly — the source comment "Var = 1/4…" was stale and is corrected in Session 19), e.g. ∂Δ⁴: −1/4…1/20; cross-polytope: −13/112…19/60). d = 4: lk f = n_f-gon ⇒ **E μ_f = 1 + 7n_f/20**
(n_f = 3: 41/20, Var 939/400; n_f = 4: 12/5, Var 622/175).
**Theorem 204.1 (isotropisation / obstruction).** Ensemble: uniform random vertex ordering on a fixed complex. d ≤ 3: the ordering-averaged
identity is `E[tr D_U⁴ − tr D⁴] = 8 c_d Σ_f (N − Re tr hol_f)` with c₂ = 1, c₃ = 3/2 — an isotropic (unweighted) Wilson action in mean,
exactly, on every complex; single orderings fluctuate with Var 9/20 per face (d = 3). d = 4: the mean weight is 1 + 7n_f/20, isotropic iff
n_f is constant. **Obstruction under refinement:** for an equilateral 4D simplicial geometry the dihedral angle at a triangle is
θ = arccos(1/4), 2π/θ ≈ 4.77 ∉ ℤ, so a flat refinement cannot have constant n_f; the averaged weight is then
1 + (7/20)(2π − δ_f)/θ, i.e. the isotropic part plus a coupling to the Regge deficit δ_f — the ordering average does **not** isotropise
the 4D action; it couples the gauge action to curvature. Triangulation averaging is a different ensemble with no native measure (P0).
Native op `wilson-ordering-average-certificate` (6 carriers; enumerates all V! orderings and checks the formulas, second moments, the total
invariant and the dimension law). Independent control: lowest-triangle counting (different algorithm), ∂Δ⁴ and a subdivided ∂Δ⁵.

### T205 / T206 — heat kernel and continuum Yang–Mills (P3 / obstruction)
On a finite complex Tr f(D_U²/Λ²) is entire in 1/Λ² (bounded spectrum) — convergence of the moment series is automatic and says nothing
about a heat-kernel regime. A controlled small-t expansion needs a → 0 with Λa → 0 and smooth fields; tr D_U^{2k} contains Wilson loops of
length ≤ 2k at the same order when Λa ~ 1, so no finite truncation is controlled there (P3). T206: with the T204 weights the averaged 4D
plaquette action converges, on bounded-geometry refinements, at best to ∫C^{μνρσ}F_{μν}F_{ρσ} with a tensor set by the local
weight–orientation distribution; isotropy requires that correlation to vanish, which the n_f/deficit coupling prevents. Exact obstruction:
**nonuniform coordination (ordering-averaged weights ∝ local curvature)**; plus the missing measure over triangulations. No continuum
Yang–Mills claim.

### T207 / T208 — all-dimensional foliated move rank (P4 proof, P5 to d = 16, independent to d = 9)
Types: d spatial s_k, plus d(d+1)/2 mixed (i,j); moves: d cone-extended slice Pachner moves + C(d+1,3) timelike Pachner moves.
**Theorem 207.1.** rank M_d = ⌊d/2⌋ + ⌊(d−1)²/4⌋ = ⌊d²/4⌋; invariant dimension d + d(d+1)/2 − ⌊d²/4⌋.
Proof. (i) Cone rows: their spatial part is the slice Pachner delta of the (a, d+1−a) move, whose f-polynomial is
P_a(t) = t^b(1+t)^a − t^a(1+t)^b (b = d+1−a); P_a = −P_b, and for a < b the lowest term is −t^a, so {P_a : a < b} are independent: rank
⌊d/2⌋. (ii) Only cone rows have spatial components, so row spaces intersect trivially. (iii) Timelike rows are F_{A,B} − F_{B,A} with
F_{A,B} = x^{a₁}y^{a₂}(1+x)^{b₁}(1+y)^{b₂}; they all lie in W = xy(1+x)(1+y)·P_{d−2} and equal f − (−1)^d σf for the involution
σ: (x,y) ↦ (−1−x, −1−y); in s = x+½, t = y+½, σ acts by (−1)^{deg}, so the span is the (−(−1)^d)-eigenspace of σ on W, of dimension
⌊(d−1)²/4⌋ (generators of every needed degree are realised). Native op recomputes the generated rows and the σ-image independently and checks
equal spans; certified d = 2…16 (d = 16: 696 moves, rank 64, 6.4 s). Independent: S17 explicit vertex-set generator extended to d = 7, 8, 9
with exact Fraction rank (`FoliatedRankHighD`); the closed form is never used in the control.

### T209 — ergodicity (type level P2; configuration level P0)
Smith normal form of the generated move matrix (explicit vertex-set generator) has all invariant factors 1 for d = 2…9
(`tools/session18_evidence/move_lattice_snf.py`): the integer span equals the lattice points of the rational row space, a necessary
condition. Configuration-level ergodicity on a precise class (fixed spatial topology, closed/periodic time, these moves) is **not proved** and
is not used as an assumption anywhere in this session.

### T210 — natural fibre multiplicities (P3 obstruction)
The native Clifford fibre gives multiplicity 2^{⌊d/2⌋} uniformly on every cell, and the DA/O algebra acts fibrewise with dimension
independent of the simplex type (lo,hi). Uniform fibres give index 0 (S17 T179). The only type-dependent native data are the time
orientations (lo,hi), and no native map from (lo,hi) to modules exists in the code base; any type-dependent assignment is a choice.
Gauge covariance does not constrain multiplicities; Pachner invariance forces them into the invariant subspace of T207. Status: no natural
assignment found; obstruction is the absence of a canonical type→module functor (P3), not a theorem excluding all structures.

### T211 — range r = 4 exact (anti)commutants (P2)
Method: mod-p nullity (two primes, upper bound) + exact lower bounds: (a) word span W_r = span{w, εw}; (b) **rational reconstruction of the
full mod-p reduced-echelon nullspace and exact integer verification of every vector** (`range_exact.py`). Certified exact dimensions (anti =
comm in every case):

| strip | n | |Aut| (signed cell automorphisms) | r = 4 dim | word span | extra | kernel-trace functional on anticommutant |
|---|---|---|---|---|---|---|
| [3,5,4] | 58 | 1 | 9 | 9 | 0 | identically 0 |
| [3,4,5] | 56 | 2 | 9 | 9 | 0 | — |
| [4,5,4] | 62 | 2 | 9 | 9 | 0 | — |
| [3,4,3] | 48 | 2 | 10 | 9 | 1 | nonzero (values ±30/11, −90/11) |
| [4,4,4] | 56 | 16 | 18 | 9 | 9 | nonzero (±4, ±8) |
| P(3,3,3) | 42 | 12 | 30 | 9 | 21 | — |

The extra directions are not simultaneous commutant/anticommutant zero-mode operators (dim{X: DX = XD = 0} = 0 on [3,4,3]) and are not in
span{P·w, εP·w} restricted to the range-4 support (`range_aut.py`). They occur only on strips with nontrivial automorphisms (but not on every
such strip); the automorphism-free control [3,5,4] has **no** extra direction and the kernel-trace (index) functional vanishes on its whole
r = 4 anticommutant. Interpretation (P1, not proved): extras are symmetry-induced (Lefschetz-type: tr(εP) = 2 for the nontrivial
automorphism), not a generic local chirality mechanism. Caveat: on these small periodic strips range 4 covers most of the complex, so
"local" is weak here.

### T212 — 4D chiral mechanism (P3 no-go + minimal added structure, P1 4D realisation)
No-go (P3): on the native cochain carrier any continuous local grading has gauge-blind index (T197.1); the native ε corresponds to the
taste-non-singlet γ5 ⊗ ξ5 of the Kähler–Dirac decomposition, whose overlap index is Q · tr ξ5 = 0; the primal Hodge-star route fails
(T199); the closed periodic foliated index vanishes in 4D (S17). **Minimal added structure:** a spin structure/frame with Clifford fibre and
the orientation-odd volume-form grading (taste singlet) plus the GW/overlap construction on admissible fields. With it, 4D index = −Q
(P1, T198). Not recycled from the 3D type-dependent index.

---

## Part B — CST (Tasks 213–217)

### T213 — Catalan formula (general proof P0; partial theorems P4; data P2 to N = 12)
A = C − Cᵀ for the 2D order of p. Lemma 213.1 (odd N, P4): A is skew of odd size ⇒ det A = 0 (with the code's definition: Pf := 0).
**Twin lemma 213.2 (P4).** If p_{i+1} = p_i − 1 (incomparable twins) rows i, i+1 of A coincide ⇒ Pf = 0. If p_{i+1} = p_i + 1 (comparable
twins), row_i − row_{i+1} = e_{i+1}ᵀ, so after the unimodular congruence Pf(A) = Pf(A with i, i+1 deleted) **exactly (sign +1)**. Further
facts: Pf ≡ #perfect matchings (mod 2); det A = det(I + Φ)-type Coxeter link (S17 note). Certified census (exact): N = 2…12,
Pf ∈ {0, ±1}; #invertible = C_k(k!)²; Σ Pf = N!/2^k; N = 10: {+1: 359 100, −1: 245 700, 0: 3 024 000}; N = 12 (standalone exact runner
`PfCensus.java`, 136 s): {+1: 37 956 600, −1: 30 472 200, 0: 410 572 800}, invertible 68 428 800 = C₆(6!)², P = 1/7 = 2/(N+2). The twin
lemma reduces the census to twin-free permutations but a bijective/structural proof for all N is **not** obtained.

### T214 — certified N = 10 (P2): see C3. Report label: "exact certified finite enumeration", not a theorem for all N.

### T215 / T216 — exact U(1)-gauged Pfaffian identity and parity walls (P2/P5 + P4)
Links u_ij = (1−t²+2it)/(1+t²) exact. Realification in the interleaved (i,a) basis, block [[Re u, −Im u],[Im u, Re u]].
Exact checks: Pf(A_U) = det(iK_U) (real) for every tested order/seed; gauge invariance det(G iK_U G*) = det(iK_U) exactly; sign det = (−1)^{n₋}
(exact inertia). **Theorem 216.1 (P4).** (i) sign det(iK_U) = (−1)^{n₋(iK_U)}; (ii) it is gauge invariant; (iii) if the comparability graph is
a forest all links gauge away and det(iK_U) = det(iK) for every U; (iv) otherwise det(iK_U) is a non-constant real-analytic function on the
connected link torus and changes sign across the real hypersurface {det = 0} (codimension 1, an eigenvalue crossing zero) — e.g. the
6-chain (10 independent cycles) changes sign 3 times along a rational path.
**[Session 19 erratum: (iv) is FALSE as stated.** p = (3,0,1,2) has a triangle plus an isolated vertex and det(iK_U) ≡ 0; bipartite
comparability graphs (e.g. p = (1,0,3,2)) give a nonconstant det that never changes sign. Corrected theorem T216.1′ (support ⇔ perfect
2-matching; nonconstant ⇔ a perfect 2-matching with a cycle of length ≥ 3; sign change forced when additionally #PM(G) = 0): see
`TASK242_PLUS_MATHEMATICAL_RESULTS.md`, op `cst-gauged-pauli-jordan-support-theorem`.**] Hence a spectral-flow parity, **not** a topological index.
Odd N: trivial links force det = 0, U(1) links need not (e.g. p = 0 2 1 3 4). Independent: perfect-matching Pfaffian vs Leibniz determinant
in Fractions (`GaugedPfaffianControl`).

### T217 — large-N (P1/P0)
Exact: P(invertible) = 2/(N+2) for N ≤ 12 ⇒ if the formula holds for all N, Pf(A) = 0 with probability → 1 for uniform 2D orders.
U(1) parity statistics at large N: not run this session (design: uniform 2D orders by random permutation, Haar links via rational Cayley
points, Wilson-score intervals). Open.

---

## Part C — CFS (Tasks 218–222)
T218: C1 + C2 (P4/P5). T219: native support is n = 1 only; at n = 1 the identity Q_B = 2Q_S holds exactly; Q_S < 0 configurations exist in
exact rational surveys (not shown to be minimisers or stationary). n = 2, f = 4: no native implementation; open (P0).
T220 (P0): higher-rank/C⁴ global minimisers not attempted beyond the identity above. T221 (P3): any conj-odd selector must be inserted:
the S17 selector no-go stands; the C2 identity shows that the boundedness constraint itself acts as a conj-odd selector only through
**activeness** (it penalises the mixture exactly when Q_S < 0), not through a new term. T222 (P4 classification): additive (linear)
boundary functionals ℓ on the Dixon carrier C⊗H⊗O invariant under G₂ (on O) and the inner SU(2) (on H): the invariant space is
C ⊗ Re H ⊗ Re O (2-dim); exactly one direction, Im_C ⊗ Re_H ⊗ Re_O, is odd under complex conjugation. So a mirror-odd additive boundary
term exists and is unique up to scale, but its coefficient is a free parameter (θ-like) — not derived. It is additive: no product is
transported across the fold. Not implemented as an operation (no derivation of the coefficient).

---

## Part D — modules and matter (Tasks 223–228)
T223 (P0): Task 139 nine-frame higher-order certificate not completed this session; existing Tasks 108/116 machinery not duplicated.
**T224 (P4/P5, DA/O only).** On N = so(8) ⊖ g₂ (dim 14): explicit exact bases for su(3) = Stab_{g₂}(e₇) (8), its compact commutant (5),
the derived su(2) (3, explicit commutator basis, structure constants closed), centre (2). Killing form of su(2) negative definite (compact).
Killing-normalised Casimirs: C_{su2}(C_{su2} − 3/8) = 0, rank 12 (doublets); C_{su3}(C_{su3} − 4/9) = 0, rank 12 (triplets/antitriplets);
ker C_{su2} = ker C_{su3} (two singlets, the su(2) invariants); tr C_{su2} = 9/2. The centre restricted to the coloured part is 1-dim and
squares to a negative multiple of the coloured projector (a complex structure) ⇒ coloured part ≅ complex (3,2); one central u(1) on the
singlets. Hypercharge: 2 free parameters. Not checked: compatibility with a Dirac operator / real structure / grading (none is defined on
N). Independent control: own Fano convention, exact Fraction nullspaces, both Casimirs (`OctonionSu2Control`).
T225 (P3/P4 counting): DA/O: N contains no colour-singlet doublet (S17 P4). The smallest extension supplying one is an external C² (or H)
multiplicity, not determined by CCDR. Two-Tier: the Dixon carrier C⊗H⊗O contains (1,2) ⊕ (3,2) under su(3) × su(2)_L by counting, but it
lives on the nonassociative boundary; transporting the action into the bulk would need a multiplicative fold (forbidden). Compatibility with
real structure, first order, anomalies: not evaluated.
T226 (P3): complete-matter Z₆ cannot be evaluated: there is no complete chiral matter representation. Remaining free parameters: the two
central u(1) charges (DA/O); Two-Tier hypercharge generator not fixed natively.
T227: anomalies not evaluable (no chiral spectrum). The vector-like module's trivial cancellation is not evidence.
T228 (P0): no derived fermion operator; seesaw/Yukawa not connected.

---

## Part E — layer substitutions (Tasks 229–236)
T229 (P3): CDT→CST (transitive closure of vertex order) ∘ CST→CFS (Sorkin–Johnston positive part, Hilbert space ℂ^{#vertices}) and the
direct CDT→CFS (regularised Dirac sea on the cochain/spinor carrier) live on Hilbert spaces of different dimensions; they agree at most after
projection to the vertex causal relation. Lost along the composite: cochain parity, spin fibre, orientation, cell measure. No reverse map is
invertible. T230 (P0/P3): amplitude-level GFT↔EPRL maps not constructed; S17 factorisation condition stands. **T231 (P4, under the S17
contraction assumptions):** with the two-vertex rule (a,b) ↦ a+b−4, a truncation with maximal valence v is closed iff 2v − 4 ≤ v, i.e.
v ≤ 4: only the quartic truncation closes; every sextic truncation generates octic terms (6+6−4 = 8), and the generated hierarchy is
unbounded. T232 (P4): bounded native slices have bounded boundary leg number, so no exponential layer growth ⇒ not a HaPPY code; a
growing-slice ensemble is required and not constructed. T233 (P0). **T234 (P4, toy family):** E(r) = c r^{−k} + σ A r^{n−1} − P V r^n
(c,σ,P > 0): E → +∞ as r → 0, so a local minimum (metastable compactification) exists iff E′ has two positive zeros; the larger is a barrier,
beyond it runaway expansion. The sign of the Casimir-type term c is an input (not derived natively); with c ≤ 0 there is no minimum (S17).
T235 (P3): the Wilson identity gives the k = 2 moment's gauge term with anisotropic weights; identification with the SSM a₄ ∫F² term needs
the heat-kernel regime of T205 (open). T236: optional branches kept separate; ν = 0.00508 ± 0.0012 (OP11_RESOLVED_JOINT) unchanged; the
oscillating-crystallisation swap was not performed.

## Part F — cross-domain (Tasks 237–241)
T237 (P0): no native field-space metric derived. T238 (P3): real finite mass matrices fix arg det ∈ {0, π}; the native spectral action is
real and contains no θ-term; the overlap index (T198) is the natural θ-coupled functional (e^{iθ Ind}), but θ is not fixed natively ⇒ the
small θ̄ remains an input. T239 (P0): Gleason's assumptions (dim ≥ 3, noncontextual frame functions) are not supplied by χ → 1.
T240 (P0): small-N ladder Hamiltonian not constructed this session. T241 (P3): any coherence-volume law V ∝ (ħ/mc)^3 inherits the mass
prescription; different prescriptions give different scalings — no prescription-independent law found; the needed extra input is a physical
selection of m.

## SM gates
No N1–N6 gate is satisfied on any of the six paths. The Standard Model is **not** derived.
