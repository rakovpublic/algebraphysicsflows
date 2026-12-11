# Session 19 — Tasks 242–305: mathematical results

Input: `ccdr-derivation-audit` @ `b57e61f86faaa5bd1d844f915c2f9c46e594f4ff` (tree `0f50791b…`, parent `420f1939`). All Session 19 changes are
**uncommitted** (no valid commit identity is configured; no history rewrite). Grades: P0 open · P1 numerical · P2 exact finite certificate ·
P3 restricted theorem · P4 proof under stated hypotheses · P5 native implementation + flow tests + independent control.
Status words: **proved**, **exactly implemented**, **independently verified**, **partially derived**, **blocked (proved obstruction)**, **open**.

## A. Task table (all 64 tasks)

| Task | Topic | Status | Grade | Result | Limitation |
|---|---|---|---|---|---|
| 242 | Provenance + source corrections | proved / exactly implemented | P5 | S18 patch committed verbatim in b57e61f; lift range N≤25 + guard; Var 9/20; T216.1(iv) false → T216.1′ | — |
| 243 | Exact topological charge | exactly implemented, indep. verified | P5 | exact carry winding on ℚ(i); Ind = −Q between two certified integers | finite list of fields |
| 244 | Exact link families | exactly implemented | P2/P5 | U(1), SU(2), SU(3), U(2), U(3) rational families; exact gauge transforms | U(N>3) not built |
| 245 | Full overlap operator | proved + certified | P4/P2 | Theorem T245.1 a-posteriori enclosure; exact GW identity for candidate; index from tr X | closed-form sign H not built |
| 246 | Exact 2D overlap certificate | exactly implemented, indep. verified | P5 | 8 separated rows; 14 exact configurations | not every rational field (T253) |
| 247 | Simplicial CDT overlap | proved obstruction | P4/P5 | cochain iso but no isometric KD intertwiner; DEC star singular | native overlap needs frame field |
| 248 | Spin structures | proved (standard) + certified | P4/P2 | H¹(ℤ₂) torsor; 4 sectors; refinement transport | Lorentzian frame lifts open |
| 249 | Clifford from DA/O | proved | P4 | Cl(0,7) on 𝕆 (no grading); Cl(8) on 𝕆² forces doubling | — |
| 250 | Exact 4D overlap | exactly implemented | P2/P5 | 3×3×2×2: Ind = −Q exact; 2⁴ exception | larger tori not run |
| 251 | 4D charge + C | proved + certified | P4/P2 | Q = Q₁₂Q₃₄, C-even | abelian product fields only |
| 252 | Non-abelian overlap | exactly implemented | P2/P5 | genuine U(2)/U(3) fields; Ind = −qQ for q ≤ 3 | SU(N) instantons not built |
| 253 | Admissibility | partially derived | P4/P2 | index locally constant off walls; exact counterexamples at defect 1, 2 | sharp ε open |
| 254 | Finite locality | proved + certified | P4/P2 | Chebyshev bound; certified entries; non-ultralocal | bound non-informative at L ≤ 5 |
| 255 | Refinement locality | open | P0 | — | uniform gap |
| 256 | KD taste | proved (zero index) | P4 | ε-index = rank·χ = 0 for all gauge fields | taste singlet open |
| 257 | Chiral/real structure | proved obstruction | P4 | V ≇ V̄ ⇒ J needs V ⊕ V̄ | KO sign table open |
| 258 | Grading classification | proved | P4 | continuous gradings ⇒ constant index; spectral grading jumps on walls | range-r spectral classes open |
| 259 | Fibre multiplicity (ℓ,h) | blocked (S18 no-go) | P4 | Cl(8) doubling forced but not (ℓ,h)-indexed | — |
| 260 | Module-valued move invariants | partially derived | P4 | ker M_d ⊗ V for trivial action | equivariant fibres open |
| 261 | Colour/weak centraliser | exactly implemented, indep. verified | P5 | End 16/compact 8/derived 6; su(3)-only 24/10 | — |
| 262 | Minimal lepton doublet | proved minimality; choice | P4 | 𝕆² minimal; chirality by hand | not derived |
| 263 | Hypercharge + global group | proved (conditional) | P4/P5 | Y_SM unique on span(Y,B−L) with y_ν=0; Z₆ | conditional on V |
| 264 | Anomalies | proved (conditional) | P4/P5 | tr γY³ = 18 y_Q ℓ₂ ℓ₃; cubic NA traces 0 | conditional on V |
| 265 | Generations | proved no-go | P4 | count free under all identities used | — |
| 266 | Internal Dirac/first order | partially derived | P4/P2 | D_φ odd, su(3)-commuting, covariant | first order needs associative A |
| 267 | Higgs module | proved (conditional) | P4/P2 | Hom_su3(V_L,V_R) = 2(1,2)₊½ ⊕ 2(1,2)₋½ | colour-octet alternatives exist |
| 268 | Yukawa maps | proved | P2/P4 | 0 bare; 2+2 Yukawa per generation | coefficients free |
| 269 | Symmetry breaking | proved | P4/P2 | stabiliser u(1), Q = T₃+Y | — |
| 270 | Finite spectral action | proved (finite) | P4 | tr D² = a|φ|², tr D⁴ = b|φ|⁴ invariant | continuum not claimed |
| 271 | P1 synthesis | synthesis | — | chain table; free parameters listed | N1–N6 incomplete |
| 272 | CDT–Two-Tier spinor | open | P0 | — | — |
| 273 | CDT–Two-Tier Dirac/gauge | open | P0 | — | — |
| 274 | CST–DA/O modules | partially derived | P4 | shared U(1) support theorem; automorphism covariance | SU(3) fibre open |
| 275 | CST–DA/O Pfaffian/grading | proved | P4/P1 | quaternionic & real fibres: no parity walls | SU(3) open |
| 276 | CST–Two-Tier Dixon module | open | P0 | — | — |
| 277 | CST–Two-Tier gauge/Pfaffian | proved (fibre classification) | P4 | real/quaternionic: constant sign; complex: T216.1′ | Dixon boundary excluded |
| 278 | CFS n = 2 | open | P0 | — | not implemented |
| 279 | CFS chirality selection | open | P3 (S18 n=1) | — | — |
| 280 | CFS–Two-Tier boundary functional | proved (free coefficient) | P4 | 1-dim invariant space; coefficient free | no native op this session |
| 281 | Additive boundary/bulk coupling | open | P0 | — | — |
| 282 | Compare six modules | partial | P2/P4 | P1 module data; fibre types | P3–P6 modules absent |
| 283 | Transfer contracts | partial | — | only shared identities transfer, labelled | — |
| 284 | CDT→CST | proved | P4 | closure map; order preserved | incidence lost |
| 285 | CST→CDT | proved no-go (canonicity) | P4 | height vs depth slicing | — |
| 286 | CST→CFS | restricted | P3 | SJ positive part | order lost |
| 287 | CFS→CST | open | P0 | — | transitivity |
| 288 | CDT→CFS | proved (finite) | P4 | Dirac sea; Ind = n/2 − rank P₊ | grading lost |
| 289 | CFS→CDT | proved no-go | P4 | incidence not recoverable | — |
| 290 | GFT→EPRL | open | P0 | — | — |
| 291 | EPRL→GFT | open | P0 | — | — |
| 292 | TGFT-RG→AS | partial | P3 | S17 melonic rule | non-melonic |
| 293 | AS→TGFT-RG | partial | P3 | tensor invariants only | — |
| 294 | TGFT→TN | open | P0 | — | — |
| 295 | TN→TGFT | open | P0 | — | — |
| 296 | TN→HaPPY | blocked | P4 (S18) | bounded-slice obstruction | — |
| 297 | HaPPY→TN | restricted | P3 | forgetful map | code data lost |
| 298 | EntGeom→CDT+TN | open | P0 | — | — |
| 299 | CDT+TN→EntGeom | open | P0 | — | no RT assumed |
| 300 | SSM→LGT/overlap | partially derived | P3 | 2D index sum vanishes by tr γY = 0 | 4D not certified |
| 301 | LGT→SSM | blocked | P4 | links do not determine A,H,J | — |
| 302 | Geometry→Compactification | open | P0 | c r^−k not algebraic | — |
| 303 | Endpoint→Geometry | open | P0 | — | — |
| 304 | Optional interfaces | open | P0 | ν unchanged | — |
| 305 | Optional reverse maps | open | P0 | oscillating-crystallisation excluded | — |

Native operations added (all in existing owners, registered in `CCDRFinitePathAlgebra`, exposed through typed flows):

| op | owner method | flows | test | independent control |
|---|---|---|---|---|
| `cdt-overlap-exact-charge-certificate` | `FiniteAlgebraFieldAction.cdtOverlapExactChargeCertificate` | DA/O + Two-Tier (shared) | `task243…`, `task246…`, `task252…` | `ExactChargeControl` (interval Arg) |
| `cdt-overlap-sign-enclosure-certificate` | `…cdtOverlapSignEnclosureCertificate` | both (shared) | `task245…` | `SignFunctionFloatControl` (P1) |
| `cdt-overlap-4d-exact-index-certificate` | `…cdtOverlap4dExactIndexCertificate` | both (shared) | `task250…` (2) | `FourDimensionalControl` |
| `cubical-simplicial-kahler-dirac-certificate` | `…cubicalSimplicialKahlerDiracCertificate` | both (shared) | `task247…` | `CubicalSimplicialControl` |
| `octonion-chiral-module-certificate` | `…octonionChiralModuleCertificate` | **DA/O only** | `task261…`, `task263…` | `OctonionChiralModuleControl` |
| `cst-gauged-pauli-jordan-support-theorem` | `FiniteCausalSet.gaugedPauliJordanSupportTheorem` | both (shared) | `task242GaugedPauliJordan…` | `GaugedPauliJordanSupportControl` |

"Shared" = a finite linear identity on a spinor/U(1) fibre that does not use either internal algebra; it is **not** a separate derivation on each route.

---

## PART I — P1 CDT–DA/O (Tasks 242–271)

### T242 — provenance reconciliation and source corrections — **proved / exactly implemented (P5)**
* **Provenance.** `git apply session18.patch` on `420f1939` gives tree `0f50791b4111fc7ea25eb505cfff9cd2d7247409` = tree of `b57e61f`. The patch was committed
  verbatim; nothing in it is uncommitted; it was **not** re-applied. Session 18 report, checkpoint and source audit now carry a correction
  block. Commit metadata: placeholder author, unsigned, unprotected branch; no remote CI exists for `b57e61f` or `420f1939`.
* **Baseline reproduced** on unmodified `b57e61f`: Maven 1 624 tests / 207 suites / 0 failures, errors, skips (2 444 s).
* **Pfaffian lift (2.5).** Hadamard: |Pf A| = |det A|^{1/2} ≤ (N−1)^{N/4}. With p = 2147483629, p/2 = 1 073 741 814.5:
  N = 24 → 23⁶ = 148 035 889 < p/2; N = 26 → 25^{6.5} = 1 220 703 125 > p/2. Certified range **N ≤ 25** (odd N trivial). The stale "N ≤ 40" is
  replaced, `PF_MAX_N = 25` guards `modularTwoOrderPfaffian` (now public) at run time; tested (N = 24 accepted, N = 26 rejected).
* **Wilson variance (2.6).** 3D closed: lk f = S⁰ = {a,b}; E μ = 1 + ¼ + ¼ = 3/2; E μ² = 1 + 6·¼ + 2·(1/10) = 27/10, Var = **9/20**. Comment fixed;
  test asserts min = max Var = 9/20 on ∂Δ⁴.
* **Parity-cycle theorem (2.4).** Session 18 T216.1(iv) is false; corrected theorem T216.1′ below; (3,0,1,2) is a regression test.
* **Overlap charge status (2.1/2.2).** The Session 18 op still displays a floating-point charge; the exact replacement is T243/T246 and the
  certified sign representation is T245. Session 18 is not described as an exact charge proof.

**Theorem T216.1′ (P4; P5 via op + Tutte brute-force control).** Let G be the comparability graph of a 2D order on N points, K_U the U(1)-gauged
Pauli–Jordan matrix. Expanding det(iK_U) over cycle covers of G: 2-cycles contribute −1 (link-free), oriented cycles of length ≥ 3 contribute
nontrivial characters of U(1)^E; distinct vertex-disjoint oriented long-cycle families give distinct characters, and all completions of a family C by
perfect matchings of G − V(C) carry the same sign. Hence (a) det ≢ 0 ⇔ G has a perfect 2-matching ⇔ |N(A)| ≥ |A| for all independent A;
(b) |coefficient of χ_C| = #PM(G − V(C)); (c) det non-constant ⇔ some perfect 2-matching has a cycle of length ≥ 3; (d) non-constant and
#PM(G) = 0 (automatic for odd N) ⇒ the torus mean vanishes ⇒ both signs occur (forced spectral wall); (e) bipartite G ⇒ det = (−1)^{N/2}|det X|²,
never changes sign. Excluded/open: even N, non-bipartite, #PM(G) > 0 — both behaviours occur.
Exact census (all permutations, 40 exact samples each): N=3: 5 zero / 1 forced; N=4: 12 zero, 7 constant, 1 bipartite non-constant (no change),
open class 1 change / 3 none; N=5: 80 zero, 40 forced (40/40 change); N=6: 310 zero, 97 constant, 1 forced (changes), 14 bipartite (none),
open 128 change / 170 none observed; N=7: 2 567 zero, 2 473 forced (all change). All internal flags (expansion = Gaussian elimination
determinant, coefficient moduli = #PM, support ⇔ 2-matching) hold in every case.

### T243 — exact rational topological charge — **proved + exactly implemented (P5)**
Exact principal-argument arithmetic on ℚ(i): half-plane test + sign of Im(āb) gives `compareArg`; `argCarry(p,u) ∈ {−1,0,1}` is the exact
c with Arg p + Arg u = Arg(pu) + 2πc; `exactWinding` sums the carries of a product that is a positive real. **Lemma T243.1 (P4).** For a closed
2D torus Π_x P_x = 1 for abelian (or det-) plaquettes, so Σ_x Arg P_x ∈ 2πℤ and the carry sum is exactly the geometric charge
Q = (1/2π)Σ Arg det P_x. Links are built without floating point: π ≈ 355/113, tan Taylor polynomial, stereographic rounding — the quality of the
approximation is irrelevant because the charge of the field actually used is certified afterwards. The relation **Ind = −Q** is then an exact
equality between two certified integers. Independent control: rational interval enclosures of Arg (Machin π, reduced atan series) isolate the
same integer.

### T244 — exact gauge-link families — **exactly implemented (P2/P5)**
U(1): stereographic points (1−t²+2it)/(1+t²). SU(2): Cayley/rational quaternion `rationalSu2`. SU(3): `rationalSu3` = product of three embedded
rational SU(2) blocks (exactly unitary, det 1). U(N) (N = 2, 3): diag(u,1,…)·V with V ∈ SU(N) rational, so det P carries the U(1) flux exactly.
Gauge transformations: exact rational elements of U(1)/SU(2)/SU(3); covariance H(U^g) = Ω H(U) Ω* verified entrywise. Transition functions:
the corner-plaquette construction w^{1−L²} is an explicit transition function on the torus; spin/boundary Z₂ twists in T248.

### T245 — full overlap operator — **proved (P4) + exactly certified (P2/P5 shared)**
**Theorem T245.1 (P4).** H Hermitian with spec H ∩ (−δ,δ) = ∅, X Hermitian, R = X² − 1, K = [X,H], C = (XH+HX)/2 > 0, η = ‖K‖_F/(2δ). Then
‖X − sign H‖₂ ≤ ε := ‖R‖_F + η² + η. (Proof in the Javadoc: Sylvester equation for the off-diagonal block, positivity of the diagonal blocks from
C > 0, |x−1| ≤ |x²−1| for x > 0.) Consequences: sign H exists, is Hermitian, sign H² = 1, D_ov = 1 + γ₅ sign H satisfies GW exactly; for the
dyadic candidate D_X the identity γ₅D_X + D_Xγ₅ − D_Xγ₅D_X = −γ₅(X² − 1) is verified **exactly**; |tr X − sig H| ≤ nε < 1 recovers the index;
gauge covariance follows from H(U^g) = ΩHΩ*. Floating-point Newton is used only to propose X. Certified L = 3 (n = 18): δ = 1/2, ε ≈ 2.6·10⁻⁸,
tr X = sig H = 2, Ind = −1, C > 0 exact. Full exact sign matrix in closed form (algebraic numbers) is **not** constructed; the certified
enclosure is the representation.

### T246 — exact 2D overlap certificate — **exactly implemented + independently verified (P5)**
Separated rows: (1) exact kernel index; (2) exact certified charge; (3) equality; (4) gauge covariance; (5) C: Q(Ū) = −Q, Ind(Ū) = −Ind;
(6) reflection x → −x: both odd; (7) doubler windows Ind(m=3) = +Q, Ind(m=5) = 0; (8) gap certificate and plaquette defect.
Covered set (exact): U(1) q = 1: (L,Q) = (2,1), (3,±1), (4,2), (4,−3), (6,4), (4,0); q = 2: (3,1)→Q=2, (5,2)→Q=4; q = 3: (4,1)→Q=3; U(2):
(3,1), (4,−2); U(3): (3,1). All give Ind = −Q, n₀ = 0, all laws. The statement is an exact finite certificate for this list, not for every
rational configuration (see T253).

### T247 — cubical vs simplicial carrier — **proved obstruction (P4) + exact certificate (P5 shared)**
Cutting each square along a diagonal gives a simplicial torus; the pull-back S^T (forget diagonals; sum the two triangles) is an exact cochain map
inducing H^k isomorphisms (Betti 1,2,1). **Lemma T247.1 (P4).** An isometric intertwiner V D_cub = D_simp V of the Kähler–Dirac operators forces
mult_{D²_cub}(μ) ≤ mult_{D²_simp}(μ). Exact defects: L=2, μ=4: 8 > 6; L=3, μ=3: 16 > 8; L=4, μ=6: 16 > 2. **No isometric intertwiner exists.**
**Lemma T247.2 (P4).** With the circumcentric Hodge star the diagonals have dual length 0: the weighted vertex Laplacian equals the cubical one
exactly but *₁ is singular, so the DEC Kähler–Dirac operator d + *⁻¹d^T* is undefined. The cubical operator is a degenerate limit, not a restriction
of the simplicial one. Hence the overlap construction stays labelled **framed square torus**, not native CDT. What is needed: a simplicial
Wilson–Dirac operator with a frame (vielbein) field on the triangulation — extra structure (T248). Native arbitrary-CDT overlap: **open**.

### T248 — spin structures — **proved (P4, standard) + finite sector certificate (P2)**
Oriented closed d-manifold with w₂ = 0: spin structures form an H¹(M;ℤ₂)-torsor; finitely, ℤ₂ 1-cocycles η modulo coboundaries twisting frame
transition functions. Torus: 4 sectors (periodic/antiperiodic in x,y) — implemented as sign flips of the boundary links; for every admissible
certificate the index is identical in all four sectors and the Z₂ twists leave the exact charge unchanged (row 3). Not canonical (torsor, no base
point). Refinement: subdivision is a chain-homotopy equivalence, so H¹(·;ℤ₂) and the spin torsor transport canonically (T247 cochain map).
Lorentzian/foliated CDT frame lifts: open (needs the frame field of T247).

### T249 — Clifford structure from DA/O — **proved (P4)**
(i) For a ∈ Im 𝕆, L_a² = −|a|² and L_aL_b + L_bL_a = L_{ab+ba} = −2⟨a,b⟩ (linearised left alternative law): Cl(0,7) → End_ℝ(𝕆), image M₈(ℝ).
L_aL_b ≠ L_{ab} in general (associator), so products of Clifford generators are not octonion multiplications; the associative algebra used is the
image M₈(ℝ). (ii) The Cl(0,7) volume element acts as ±1 on the irreducible 𝕆: **no chirality grading on 𝕆 alone.** (iii) γ(a) = [[0, L_a],[L_ā, 0]]
on 𝕆 ⊕ 𝕆 gives Cl(8,0) with grading Γ = diag(1,−1) (Spin(8), S₊ ⊕ S₋): **a chirality grading forces the doubling 𝕆 → 𝕆²** (P4).
(iv) J = L_{e7}: J² = −1, [J, su(3)] = 0 (exact). Right multiplications give a second commuting-up-to-associator copy; no further restriction used.

### T250 / T251 — exact 4D overlap — **exactly implemented (P2/P5 shared) + proved lemma (P4)**
Chiral basis, γ₅ = γ₁γ₂γ₃γ₄ = diag(1,1,−1,−1). Abelian product fields with flux Q₁₂ in the (0,1) planes and Q₃₄ in the (2,3) planes, all
mixed plaquettes exactly 1. **Lemma T251.1 (P4):** Q = Q₁₂Q₃₄ and Q(Ū) = Q(U) (C-even in 4D vs C-odd in 2D). Exact results: 3×3×2×2,
(Q₁₂,Q₃₄) = (1,1): Ind = −1; (1,−1): +1; (−1,−1): −1; 2×2×3×3, (1,1): −1; certified gap ≥ 1/16; Ind(Ū) = Ind(U); gauge invariant. **Exact
finite-size exception:** 2⁴ with Q = 1 has Ind = 0 (n₀ = 0). The Session 18 float 4D evidence is now superseded by exact certificates on the
listed tori; larger tori not run.

### T252 — non-abelian overlap — **exactly implemented (P2/P5)**
Genuine U(2)/U(3) fields diag(u,1,…)·V(x) with independent rational SU(N) V on every link (not gauge-rotated U(1)): exact unitarity, covariance
under random exact SU(N) transformations, C and reflection laws, four spin sectors, Ind = −Q with Q certified from det P. Representation
dependence: charge-q U(1) representations give Ind = −qQ (q = 1,2,3). Relation to the internal module: see T300.

### T253 — admissibility — **partially derived (P4 mechanism + P2 exact counterexamples)**
Mechanism (P4): Ind(U) = −½ sig H(U) is locally constant on {det H ≠ 0}; it can change only on walls where an eigenvalue of H crosses 0. Hence on
any connected set of fields with a uniform certified gap, the index is constant; discontinuity is confined to non-admissible walls. Exact
counterexamples: (i) L = 2, charge-2 representation: every plaquette is exactly −1 (on the branch cut, defect 2): principal winding 2, Ind = 0,
C law fails; (ii) L = 2 U(3) (defect 1): Q = 1, Ind = 0. Every certified example with max(1 − Re det P) ≤ 0.63 satisfies Ind = −Q. A sharp
admissibility constant ε with a proof that {defect < ε} implies a gap: **open** (Lüscher-type bound not re-derived).

### T254 — finite locality — **proved (P4) + certified (P2)**
Chebyshev approximation of x^{−1/2} on [δ², Λ²] with Bernstein ellipse ρ < ρ₀ = (Λ+δ)/(Λ−δ): ‖sign H(x,y)‖ ≤ Λ·2M_ρ/(ρ−1)·ρ^{−⌊(d−2)/2⌋}
for range-1 H (d = graph distance). With certified δ = 1/2 and Gershgorin Λ ≈ 5.82 at L = 3: ρ₀ ≈ 1.188, ρ = 1.094, C₀ ≈ 2.9·10⁵: the a-priori bound
is **non-informative at L ≤ 5**; the certified entries do decay, and an exact lower bound shows sign H is not ultralocal (‖sign H(x,y)‖ ≥ 0.17 at
d = 2). Sharper constants (optimised ρ, Λ from exact ‖H‖) remain open.

### T255 — refinement-compatible locality — **open (P0)**
Uniform gap under a specified refinement family is not established; external HJL-type theorems are not applied because their hypotheses are not
verified for any CCDR sequence. Distinction recorded: finite locality (T254, proved) ≠ uniform locality ≠ operator convergence ≠ continuum.

### T256 — Kähler–Dirac taste — **proved (P4) for the zero-index part; taste singlet open**
Index of the Kähler–Dirac operator with the form-degree grading ε = (−1)^p (= γ₅ ⊗ ξ₅) is Σ(−1)^p dim H^p(M;E) = rank(E)·χ(M) for every flat or
twisted coefficient system (alternating sum of cochain dimensions is independent of the differential) ⇒ 0 on the torus for every gauge field:
cannot detect Q. A taste-singlet γ₅ ⊗ 1 requires p ↔ d−p (Hodge/dual-complex) maps, not available on the primal cochain complex; on the framed
lattice it is supplied by the overlap on the spinor fibre (T246). No renaming of taste multiplicity as chirality is made.

### T257 — chiral projector and real structure — **proved obstruction (P4)**
2D: C is index-odd, 4D: C-even (exact). DA/O module V = 𝕆²_L ⊕ 𝕆²_R with Y_SM: V ≇ V̄ (multiset of (colour, Y) differs: (3,1/6) vs (3̄,−1/6)),
so no antiunitary J: V → V commuting with the gauge action exists; a real structure requires V ⊕ V̄ (particle/antiparticle doubling). The
compatible J on V ⊕ V̄ and its KO-dimension sign table: open (P0).

### T258 — grading classification — **proved (P4)**
Any grading G(U) continuous on a connected field set gives a constant index (Session 18 A). Gauge-dependent index ⇔ spectral grading: the
overlap grading γ̂₅ = γ₅ sign H is defined exactly off the walls {det H = 0} and jumps there (T253). Cell-diagonal, orientation-, spin-structure-
and automorphism-induced gradings are field-independent ⇒ constant index; range-r gradings continuous in U ⇒ constant. Classification of the
range-r spectral gradings beyond sign H: open.

### T259 — natural fibre multiplicity (ℓ,h) ↦ V_{ℓ,h} — **blocked (Session 18 no-go stands); new forced multiplicity**
No new functorial assignment. New forced multiplicity (P4, T249): a Cl(8) chirality grading on the octonionic carrier forces 𝕆², independent of
simplex time type. The (ℓ,h)-indexed assignment remains without a native canonical map.

### T260 — move invariants with module fibres — **partially derived (P4 trivial part)**
For a fibre V with trivial move action, invariants are ker M_d ⊗ V (P4); any DA/O decomposition of V passes through unchanged and is not
selected by the moves. Nontrivial move-equivariant fibres and a 4D module-valued index: open.

### T261 — colour/weak centraliser — **exactly implemented (P5)**
From native 𝕆: g₂ (14) → su(3) = Stab(e7) (8) → J = L_{e7}. Exact commutants: on 𝕆² of su(3)+J: End 16, compact 8 = u(2)_colour ⊕ u(2)_singlet,
derived 6 = su(2) ⊕ su(2); of su(3) alone: End 24, compact 10. Complex structure on the coloured subspace from J; invariant decomposition
𝕆 = ℂ(singlet, span{e0,e7}) ⊕ ℂ³. Casimir/trace forms computed from the exact basis (G_ab = Re tr T_aT_b, C₃ = Σ G^{ab}T_aT_b), not hard-coded.
Independent: Comm(A⊗1₂) = Comm(A)⊗M₂(ℝ) on an own Fano convention.

### T262 — minimal lepton-doublet extension — **proved minimality (P4); extension is a choice**
T173.2: a colour-singlet su(2) doublet needs ≥ 4 real su(3)-singlets; 𝕆² has exactly 4, and the commutant u(2)⊕u(2) contains a unique-up-to-conjugacy
diagonal su(2) acting as a doublet on both sectors. 𝕆² is the minimal extension; its R² multiplicity is the same one present in so(8)⊖g₂ = L_{Im𝕆} + R_{Im𝕆}
(promoting Im 𝕆 to 𝕆 adds exactly the real units). It is **not derived** from CCDR; the chiral choice (su(2) on 𝕆²_L only) is put in by hand.

### T263 / T264 — hypercharge, global quotient, anomalies — **proved (P4) + exactly implemented (P5), conditional on V**
General u(1) commuting with su(3)+su(2): Y = (y_Q,y_L,y_u,y_d,y_ν,y_e). Linear identities tr(γC₃Y) = tr(γC₂Y) = tr(γY) = 0 leave a 3-plane
(2-plane without ν_R) on which **tr(γY³) = 18 y_Q (y_e − y_d + 4y_Q)(y_e + y_d + 2y_Q)** [without ν_R: 18 y_Q(4y_Q − y_d)(2y_Q + y_d)], certified on
a unisolvent set. SU(3)³ and SU(2)³ traces vanish exactly; 4 Weyl doublets (Witten parity even). Anomaly-free variety: {y_Q = 0} ∪ span(Y_SM, B−L)
∪ (e↔ν relabelling). Selection: Y_SM is the unique (up to scale) point of span(Y_SM,B−L) with y_ν = 0; without ν_R it is unique up to scale and u↔d.
The free parameters are therefore: the branch (3 components), the scale, and (with ν_R) the B−L admixture unless y_ν = 0 is imposed.
Global quotient on the complete module: kernel of Z₃×Z₂×U(1)_Y → GL(V) has order **6** (Z₆) for Y_SM; order 3 for B−L. The two Session 18 u(1)
parameters are fixed only after imposing the anomaly identities plus y_ν = 0 — not by module compatibility alone.

### T265 — generations — **proved no-go for these constraints (P4)**
All computed identities (anomalies, Z₆, Hom dimensions) are additive in copies: V^{⊕g} satisfies them for every g; Yukawa spaces scale as g×g.
The native DA/O structures used (g₂, su(3), J, Cl(8)) impose no constraint on g. Generation number: **free** here.

### T266 — internal Dirac operator — **partially derived (P4/P2)**
D_φ = [[0, M(φ)*],[M(φ), 0]] on V_L ⊕ V_R with M(φ) built from the Yukawa intertwiners: odd for γ, commutes with su(3) exactly, gauge-covariant
(M(gφ) = ρ_R(g)M(φ)ρ_L(g)⁻¹). A first-order condition requires an associative finite algebra A with a bimodule; the DA/O carrier is nonassociative,
so [[D,a],Jb°J⁻¹] = 0 is not formulable without choosing an associative subalgebra: open.

### T267 — Higgs module — **proved (P4/P2), conditional on V**
Hom_{su(3)}(V_L, V_R) decomposes under su(2)⊕u(1) as 2·(1,2)_{+1/2} ⊕ 2·(1,2)_{−1/2}: the scalar is the colour-commuting L→R block (an intertwiner
space, inner-fluctuation type), not an extra input. Exact scan (colour singlet, su(2) singlet/doublet, Y ∈ {0, ±1/6, ±1/3, ±1/2, 2/3, ±1}): only
(1,2)_{±1/2} admit nonzero intertwiners. Colour non-singlet scalars (e.g. (8,2)_{1/2}) also admit intertwiners — the doublet is the minimal one.

### T268 — Yukawa maps — **proved (P2/P4)**
dim Hom_g(V_L,V_R) = 0 (no bare mass); dim Hom_g(V_L⊗(1,2)_{1/2}, V_R) = 2 (u, ν), dim Hom_g(V_L⊗(1,2)_{−1/2}, V_R) = 2 (d, e); without ν_R: 1 and 2.
For g generations: 4g² complex parameters, none forced, none fixed. ν_R Majorana bilinear is gauge-allowed (not part of the L→R map).

### T269 — stabiliser — **proved (P4/P2)**
Stab_{su(2)⊕u(1)}(φ₀) is one-dimensional, Q = T₃ + Y; charges on V: {−1, −1/3, 0, 2/3} (exact). SU(2)×U(1) acts transitively on spheres of
(1,2)_{1/2}, so every nonzero vev gives a conjugate stabiliser: derived given V and Φ; the breaking pattern is not chosen.

### T270 — finite spectral action — **proved (P4) finite; continuum not claimed**
tr D_φ² = 2 tr M*M = a|φ|², tr D_φ⁴ = 2 tr (M*M)² = b|φ|⁴ (invariant polynomials on a transitive sphere). Exact invariance under a rational
SU(2)×U(1) element is checked. tr f(D_φ²) on the finite part yields a quartic potential with coefficients f₂a, f₄b; gauge kinetic terms need the
continuum heat-kernel expansion of the product geometry — not derived. The Session 17 simplicial Wilson trace identity is not yet composed with this
finite part (open).

### T271 — P1 derivation chain — **synthesis (status table)**
| link | status |
|---|---|
| CDT carrier → spinor fibre | framed square torus only; native simplicial overlap blocked by T247 (needs frame data) |
| spin structure | H¹(ℤ₂) torsor, 4 sectors certified (choice, not canonical) |
| DA/O representation | 𝕆 → su(3), J: derived; 𝕆² doubling: forced by Cl(8) grading (T249) and by the lepton doublet (T262) |
| graded Dirac | overlap D_ov certified (T245) on the spinor fibre; internal D_φ (T266) |
| gauge algebra | su(3) derived; su(2) = diagonal factor of the commutant (choice of chirality by hand); u(1)_Y fixed by anomalies + y_ν = 0 |
| matter module | V = 𝕆²_L ⊕ 𝕆²_R — minimal, chosen; generations free |
| Higgs/Yukawa | derived as intertwiner spaces given V |
Free: chirality assignment, ν_R presence, anomaly branch, generation number, all Yukawa coefficients, spectral-function moments.

---

## PART II — other paths (Tasks 272–283)

* **T272 / T273 CDT–Two-Tier — open (P0).** No new native construction. Restriction preserved: the 128-coordinate Dixon boundary stays
  nonassociative; nothing is transported multiplicatively across the additive fold. The shared CDT ops of Part I act on the spinor fibre only.
* **T274 CST–DA/O — partially derived.** U(1) support/sign theorem T216.1′ (shared). Order automorphisms permute G and preserve all statements.
* **T275 CST–DA/O / T277 CST–Two-Tier fibre classification — proved (P4), P1 checked.** If an antiunitary J satisfies J(iK_U)J⁻¹ = −iK_U — true for
  SU(2)-fundamental (quaternionic, εU*ε⁻¹ = U) links and for real (O(1)) links — the spectrum is symmetric and det(iK_U) = (−1)^{dim/2}∏_{λ>0}λ²: **no
  parity walls**. Complex U(1) fibres: walls exactly as in T216.1′. SU(3)-fundamental: no such J, open. Float census N ≤ 5 (all orders, 30 samples):
  no sign change for SU(2) and real fibres (P1). Consequence for Two-Tier: the associative bulk factor ℍ (unit quaternion links) carries no CST
  parity walls; only the ℂ factor can.
* **T276 CST–Two-Tier Dixon causal-set module — open (P0).**
* **T278 CFS–DA/O n = 2 — open (P0).** Q_B = 2Q_S is not assumed beyond n = 1.
* **T279 — open;** n = 1 mirror degeneracy statement of Session 18 preserved (stationary ≠ local ≠ global ≠ selector).
* **T280 CFS–Two-Tier — proved (P4), not newly implemented.** The space of conjugation-odd invariant additive functionals is one-dimensional
  (Session 18); every constraint available (invariance, oddness, additivity) is homogeneous, so the coefficient is a **free one-dimensional
  parameter**; no value is invented.
* **T281 — open;** only additive couplings are admissible.
* **T282 / T283 — partial.** P1: V (complex dim 16, centre of the commutant u(1)², commutant u(2)⊕u(2), complex type); P2: U(1)/SU(2) fibres on
  causal sets (complex vs quaternionic, T277); P3–P6: no complete module. Transfers: only the shared finite identities (overlap, support theorem,
  KD obstruction) transfer, each labelled shared; no path receives another path's result through a facade.

## PART III — foundation swaps (Tasks 284–289)
| edge | map | grade | preserved | lost / extra structure |
|---|---|---|---|---|
| CDT→CST (T284) | transitive closure of future-directed timelike edges (`FiniteCausalTriangulation.causalSet()`) | P4 | order, slices as antichains | spatial incidence, orientation, spinors; not injective |
| CST→CDT (T285) | needs slicing + triangulation choices | P4 no-go for canonicity | — | example a<b<c, d ∥ all: height slicing {a,d},{b},{c} ≠ depth slicing {a},{b},{c,d} |
| CST→CFS (T286) | SJ: positive part of iΔ, local correlation operators | P3 | iΔ itself encodes the order (Δ_xy = ±1 on relations) | positive-part truncation loses the order; eigenprojectors algebraic, not rational |
| CFS→CST (T287) | CFS causal relation | P0 | — | transitivity not established; no native certificate |
| CDT→CFS (T288) | Dirac sea = negative spectral projector of the overlap H (certified via T245) | P4 finite | **index**: Ind = n/2 − rank P₊ | cochain grading, taste structure |
| CFS→CDT (T289) | — | P4 no-go | — | a finite weighted operator set is invariant under relabellings that change incidence; incidence/foliation not recoverable without extra data |

## PART IV — layer swaps (Tasks 290–305)
Status (details in `TASK242_PLUS_SUBSTITUTION_GRAPH.json`): T290/T291 GFT↔EPRL open (S17 factorisation condition retained); T292/T293
TGFT-RG↔AS partial (S17 rule (a,b) ↦ a+b−4 under its stated melonic assumptions; reverse loses non-tensor-invariant operators, P3);
T294/T295 TGFT↔TN open; T296/T297 TN↔HaPPY blocked by the Session 18 bounded-slice obstruction (P4) — no HaPPY code claimed; T298/T299 open;
**T300 SSM→LGT/overlap partially derived (P3, 2D only):** the finite DA/O/SSM module V couples to U(1)×U(2)×U(3)-valued links, for which the
exact overlap ops now exist; in the 2D framed toy with a pure hypercharge background and integer charges q = 6y the per-component law Ind = −qQ
(exact for q ≤ 3, T252) gives Ind_V = −6Q Σ γ·dim·y = 0 by the gravitational identity tr(γY) = 0. In 4D the abelian charge scales as q², so
the analogous sum is Σ γ·dim·y² = −2 ≠ 0 per generation; this 4D statement is not natively certified (P0). T301 LGT→SSM blocked without algebra/representation/real-structure data (P4: a link field
alone does not determine A, H, J); T302/T303 compactification: no algebraic source of the c r^{−k} term found (open); T304/T305 optional branches:
no algebraic interface derived; ν = 0.00508 ± 0.0012 unchanged. Oscillating-crystallisation swap: excluded, not performed.

## Standard Model gates
N1–N6: **none satisfied on any of P1–P6.** P1 has the most structure (N2/N4/N5 partially, conditional on the chosen module V), but no gate is complete.
