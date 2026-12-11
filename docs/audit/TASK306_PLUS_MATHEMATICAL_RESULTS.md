# Session 20 — Tasks 306–439: mathematical results

Input HEAD `a0f6a28bf5aa5066f4da9cbc4d3d8f8fa0219343` (Session 19 committed verbatim, see T306). Everything below is either a finite exact
statement, a restricted theorem with explicit hypotheses, a no-go, or an open item. **No path yields a derived Standard Model.**

Grades: P0 open · P1 numerical/heuristic · P2 exact finite computation · P3 restricted analytic theorem · P4 complete proof under stated
hypotheses · P5 native implementation + JUnit through the typed flows + independent control. P5 is not a physical derivation.
"Shared" = an algebra-blind finite identity reachable from both facades; it is never evidence for a DA/O- or Two-Tier-specific claim.

New native operations (all in `CCDRFinitePathAlgebra`, exposed through `DAOModuleFlow` and/or `TwoTierFlow`; tests
`Task306To439CampaignExactTest`, independent controls `tools/test_task306_plus_independent.py`):

| operation | owner method | facades | tasks |
|---|---|---|---|
| `cdt-simplicial-frame-overlap-certificate` | `FiniteAlgebraFieldAction.cdtSimplicialFrameOverlapCertificate` | DA/O + Two-Tier (shared spinor fibre) | 314–330, 343 |
| `octonion-selection-chirality-certificate` | `FiniteAlgebraFieldAction.octonionSelectionChiralityCertificate` | **DA/O only** | 345–364 |
| `cdt-overlap-admissibility-bound-certificate` | `FiniteAlgebraFieldAction.cdtOverlapAdmissibilityBoundCertificate` | both (shared) | 333–336 |
| `cst-sun-fibre-parity-wall-certificate` | `FiniteAlgebraFieldAction.cstSunFibreParityWallCertificate` | both (shared fibre algebra; P2/P5 use) | 369, 370, 389 |
| `cfs-split-spin-two-mirror-certificate` | `FiniteCausalFermionSystem.splitSpinTwoMirrorCertificate` | both (shared CFS identity; P3/P6 use) | 373–377, 393 |
| `two-tier-crossed-derivation-certificate` | `FiniteAlgebraFieldAction.twoTierCrossedDerivationCertificate` | **Two-Tier only** | 380–384 |
| `cfs-timelike-comparability-certificate` | `FiniteCausalFermionSystem.cfsTimelikeComparabilityCertificate` | both (foundation swap) | 403 |

---

## A. Task table (306–439)

| Task | Subject | Status | Grade | Evidence |
|---|---|---|---|---|
| 306 | live HEAD/tree reconciliation | done | P2 | a0f6a28 = b57e61f + session19.patch byte-exact; 11 file hashes + aggregate hash match |
| 307 | reproduce test state | done | — | Maven 1636/208 pass (2272 s), Python/catalog/coverage: see verification summary |
| 308 | stale provenance | corrected | — | correction blocks appended (S19 report, checkpoint, source audit, status JSON) |
| 309–313 | S19 source audit (charge, sign, module) | done | — | `TASK306_PLUS_SOURCE_AUDIT.md` |
| 314 | native simplicial CDT carrier | implemented | P5 | closed time-periodic CDT torus, native strips |
| 315 | frames / metric / nondegeneracy | implemented + theorem | P4/P5 | per-triangle frames, Wick shapes α |
| 316 | minimal spin data | proved | P4 | frames + Z2 lift per edge (principal lift) + Z2 cocycle on dual cycles |
| 317 | spin structures vs graph-sign sectors | proved + certified | P4/P5 | dim H¹(T²;Z2)=2; single-edge flip = 2 defects (not spin) |
| 318 | discrete spin connection | implemented | P5 | exact Gaussian-rational spin lifts of unfolding rotations |
| 319 | Clifford action in local frames | implemented | P5 | γ¹,γ² per triangle, exact |
| 320 | simplicial Wilson–Dirac | implemented | P5 | Gauss-formula naive part + Wilson term |
| 321 | adjointness | proved | P4/P5 | H Hermitian, naive anti-Hermitian, Wilson PSD (exact inertia), w.r.t. the area-weighted inner product (an input) |
| 322 | frame / gauge covariance | proved | P5 | both separately exact |
| 323 | exact 2D examples | done | P5 | flat & curved carriers, both shapes |
| 324 | exact index relation | proved on examples | P2/P5 | Ind = −Q_exact in all genuine sectors |
| 325 | comparison with framed square torus | done | P3 | shared: Wilson structure, overlap, sign law; new: frames, spin lifts, curvature, Gauss form |
| 326 | T247 revisited | resolved by a different operator | P4 | Gauss-form spinor Dirac needs no cochain intertwiner |
| 327 | circumcentric Hodge obstruction | theorem | P4/P5 | nondegenerate ⇔ α≠1/2, positive ⇔ α>1/2 |
| 328 | spin sectors under refinement | certified | P2 | index law constant along vertex insertions in sectors 0/1 |
| 329 | non-flat internal gauge transports | U(1) only | P5 (U(1)); P0 nonabelian | — |
| 330 | simplicial vs framed index | matched | P2 | same sign law Ind = −Q on matched charges |
| 331 | closed-form sign(H) | theorem (criterion), not implemented | P4 | CRT criterion below |
| 332 | sharper residual bounds | not improved | P0 | S19 enclosure unchanged |
| 333 | index stability on admissible regions | proved (2D) | P4 | corollary of T335 |
| 334 | nontrivial admissibility constant | **ε < 1/7 (2D, r=1, m=1, any U(N))** | P4/P5 | T335 |
| 335 | plaquette-defect ⇒ gap | **proved** | P4/P5 | H² ≥ 1 − 7ε |
| 336 | boundary counterexamples | exact data | P2 | non-admissible fields with Ind = −Q and with ε far above 1/7; L=8, Q=1 rational flux not admissible as realised |
| 337 | larger 4D tori | not done | P0 | exact inertia cost |
| 338 | 4D nonabelian | not done | P0 | — |
| 339 | 4D charge/C beyond certified fields | open | P0 | — |
| 340–342 | locality (finite/uniform/continuum) | open | P0 | S19 finite bound unchanged; no uniform estimate |
| 343 | stability under moves | certified on a move sequence | P2 | Ind = −Q along 12→16-vertex insertions |
| 344 | refinement/spin/gap compatibility | partial | P3 | T335 is refinement-uniform in ε but ε itself depends on the field realisation |
| 345 | Cl(0,7) on 𝕆, volume element | re-derived | P5 | ω₇ = L_{e1}…L_{e7} = −1 (scalar): no chirality on 𝕆 |
| 346 | Cl(8) on 𝕆⊕𝕆 | re-derived | P5 | ω₈ = ε Γ with ε_L = −1, ε_R = +1 |
| 347 | uniqueness of doubling | partial | P4 | left vs right constructions are the two orientations; exchanged by conjugation |
| 348 | selection of J = L_{e7} | **no-go** | P4/P5 | 1344 signed-perm automorphisms act transitively on all 14 ±e_i |
| 349 | classification of J = L_u | done | P4/P5 | one orbit; J ↦ −J inside it |
| 350 | su(3) stabiliser | re-derived | P5 | dim Stab(e_i)=8 for all 7 axes |
| 351 | commutants | S19 unchanged | P5 | — |
| 352 | su(2) embedding census | **done** | P5 | 15 Γ-compatible; 7 Witten-safe; 2 chiral & Witten-safe |
| 353 | chiral weak embedding without L/R choice | **no-go + conditional selection** | P4/P5 | given "one chirality", Witten selects the SM pattern up to mirror |
| 354/355 | alternative DA/O lepton constructions / minimality | S19 minimality stands | P4 | no new construction |
| 356 | candidate matter content | conditional | P3 | from V, labels not used in derivation |
| 357 | most general native u(1) | **done** | P5 | span{B, L, ΓB, ΓL, T3_R}, dim 5 |
| 358 | anomaly equations | **solved** | P4/P5 | anomaly-free ∩ native span = span(Y_SM, B−L); cubic ≡ 0 |
| 359 | y_ν = 0 selector | **no-go** | P4/P5 | y_ν non-constant on the family ⇒ hypercharge not fixed |
| 360 | global kernel per branch | **done** | P5 | Z₆ only on special branches (table) |
| 361 | anomaly list | done for the family | P5 | linear + cubic + Witten |
| 362 | selection vs restriction | answered | P4 | restriction to a 2-parameter family; not selection |
| 363 | generations | no-go stands | P4 | no native structure fixes multiplicity |
| 364 | real structure / KO | **done** | P5 | all four even KO-dims on V⊕V̄; none on V |
| 365 | first-order condition | **no-go for the envelope** | P4 | order-zero impossible with the associative envelope; choice of subalgebra is an input |
| 366–368 | CST–DA/O module, T216.1′ extension | unchanged | P4 (S19) | — |
| 369 | SU(3) fibre parity walls | **proved (lifting)** | P4/P5 | T369 |
| 370 | SU(2)/SU(3)/real fibres | done | P4/P5 | SU(2) constant sign, SU(3) asymmetric |
| 371/372 | CST spinor/Dirac, chiral module | open | P0 | — |
| 373 | native n = 2 support | split subclass implemented | P5 | ℂ⁴ = ℂ²⊕ℂ² |
| 374 | Q_B vs Q_S for n = 2 | **Q_B = 2Q_S false; corrected identity** | P4/P5 | T374 |
| 375/376 | KKT, global minimisers n = 2 | open | P0 | — |
| 377 | orientation selection n = 2 | negative evidence | P2 | Q_S < 0 occurs in the split class (no universal sign) |
| 378/379 | CFS DA/O module / gauge content | open | P0 | — |
| 380–384 | Two-Tier carrier derivations | **T382** | P4/P5 | 𝕆-factor derivations of the crossed product = so(4); no su(3) |
| 385/386 | Two-Tier Dirac / chiral generation | open | P0 | — |
| 387–392 | CST–Two-Tier | fibre statement | P4 | ℍ factor (SU(2)) no walls; ℂ factor walls; Dixon CST module open |
| 393–399 | CFS–Two-Tier | partial | P4 | T374 applies to the n = 2 split measure; boundary coefficient still free (S18) |
| 400–405 | foundation swaps | see Part F | P0–P5 | new: CFS→CST no-go T403 |
| 406–421 | layer swaps | see Part G | P0–P4 | no new maps; statuses re-audited |
| 422–424 | swap graph / composability | done | — | `TASK306_PLUS_SUBSTITUTION_GRAPH.json` |
| 425–430 | optional branches | no algebraic interface derived | P0 | ν unchanged; oscillating crystallisation excluded |
| 431–439 | integration, gates, synthesis | done | — | matrices, proof graph; N1–N6: none PASS |

---

## B. P1 CDT–DA/O: native simplicial spinors and overlap (Tasks 314–344)

### B.1 Carrier, frames, spin data (T314–T319)
*Carrier.* Closed time-periodic CDT torus with layer sizes (n₀,…,n_{T−1}), each nᵢ ≥ 3, T ≥ 3. Consecutive layers are joined by
the native `FiniteCausalTriangulation.fromPeriodicLayers` strips plus one closing strip; the operation verifies that the cylinder strips coincide
with the native ones. V = Σnᵢ vertices, 2V triangles, Σ_v(6 − deg v) = 0 (Euler characteristic 0).

*Wick shapes (explicit input).* Every triangle is realised as an isosceles Euclidean triangle with integer sides: shape 0 = base 6, legs 5,
height 4 (α = l²/b² = 25/36, acute); shape 1 = base 8, legs 5, height 3 (α = 25/64, obtuse). Pythagorean data make all unfolding rotations
rational and their principal spin lifts Gaussian-rational. α is an explicitly chosen Wick-rotation parameter, not derived.

*Spin data (T316/T317, P4).* Spinors live on triangles (dual vertices) with one frame per flat triangle. For every interior edge the unfolding
rotation R_e ∈ SO(2) has exactly two lifts ±S_e ∈ Spin(2) = U(1). A choice of signs is a spin structure iff around every vertex the product
of lifts equals the continuous lift s^{deg−6}; the set of such choices is a torsor over H¹(T²; Z₂) ≅ Z₂² (two genuine classes beyond the base:
time-seam and space-seam twists, certified independent). A single-edge flip changes the vertex products at the two edge endpoints: it is a
graph-sign sector, **not** a spin structure (certified: 2 vertex defects).

*Theorem (rotation holonomy, P4/P5).* Around a vertex of degree d the rotation holonomy is s_a^{2(d−6)} and the spin holonomy is s_a^{d−6}
(genuine sectors), at every vertex of every tested carrier.

### B.2 Operator and adjointness (T320–T322)
H = γ₅(D_naive + D_W − m), D_naive = (1/2A) Σ_e γ·(l_e n_e) S_e U_e (discrete Gauss formula), D_W = (r/2) Σ_e (1 − S_e U_e),
m = 1/2, r = 1, U(1) links from a tree-flow flux construction. With the area-weighted inner product (equal areas here; an input):
H is Hermitian, D_naive anti-Hermitian, D_W positive semidefinite (exact inertia), local-frame covariance and gauge covariance hold
exactly and separately.

### B.3 Exact index (T323/T324/T328/T330/T343)
Q_exact = exact winding of the counterclockwise vertex holonomies of the rational field. **Result (P2/P5):** Ind := −sig(H)/2 = −Q_exact in every genuine
spin sector on the flat carriers [3,3,3], [3,3,3,3], [4,4,4] and the curved carriers [3,4,3,4], [3,5,3,5], [3,4,5,4], both Wick shapes,
Q ∈ {−3,…,3}. Move sequence [3,3,3,3] → [3,4,3,3] → [4,4,3,3] → [4,4,4,3] → [4,4,4,4] (Q = 2, sectors 0 and 1): Ind = 2 = −Q_exact
throughout. Non-genuine sector (single-edge flip): the law fails (e.g. [3,3,3,3], Q_exact = −1, Ind = 0). Charge conjugation: Q(Ū) = −Q,
Ind(Ū) = −Ind. Same sign law as the framed square torus (T330). These are finite certificates, not a theorem for all CDT triangulations.

### B.4 T247 and the Hodge star (T326/T327)
*T326 (P4).* The S19 obstruction T247 concerns a cochain-level (Kähler–Dirac) intertwiner between cubical and simplicial carriers. The
Gauss-form spinor operator above never uses the circumcentric cochain Hodge star or a cochain intertwiner, so T247 does not obstruct it; T247
remains true as stated.

*T327 (P4/P5).* Isosceles Wick shape, base b, legs l, height h, circumradius R = l²/(2h), α = l²/b². The circumcentric dual length of a
spatial (base) edge is 2(h − R) = (l² − b²/2)/h, so its sign is the sign of α − 1/2. Exact values from the certificate: shape 0: spatial 7/4,
timelike 15/4; shape 1: spatial −7/3, timelike 20/3. **Theorem:** the circumcentric star is nondegenerate iff α ≠ 1/2 and positive iff
α > 1/2 (the circumcentre lies on the inner side of the base iff the base angles exceed 45°, i.e. the apex angle is acute). The obtuse shape is nondegenerate but indefinite; the Gauss-form operator still has the index law there.

### B.5 Admissibility (T333–T336)
**Theorem T335 (P4; exact certificate P5).** On the L×L periodic square lattice (L ≥ 2), Wilson kernel with r = 1, m = 1, any U(N) link field,
X = D_W − 1 = 1 − W₁ − W₂ with W_μ = P⁻_μT_μ + P⁺_μT_μ* (P^± = (1 ± γ_μ)/2, T_μ the covariant shift). Then W_μ is unitary and
H² = X*X = 1 + {a₁, a₂} + iγ₂[a₁, s₂] + iγ₁[a₂, s₁] + γ₁γ₂[s₁, s₂], with a_μ = 1 − (T_μ + T_μ*)/2 = N_μ*N_μ/2 (N_μ = 1 − T_μ) and
s_μ = (T_μ − T_μ*)/(2i).

*Proof.* The identity is direct expansion (γ_μ² = 1, γ₂γ₁ = −γ₁γ₂). Every commutator [T₁^{±}, T₂^{±}] is, row by row, (U(p) − 1)
times a unitary, so ‖·‖ = ε := max_p ‖1 − U(p)‖. Hence ‖[a₁,s₂]‖, ‖[a₂,s₁]‖, ‖[s₁,s₂]‖ ≤ ε. For the anticommutator,
N₁*N₁N₂*N₂ = (N₂N₁)*(N₂N₁) + N₁*[N₁, N₂*N₂] with ‖[N₁, N₂*N₂]‖ ≤ 4ε and ‖N₁‖ ≤ 2; the second term is the adjoint of the first, so
{a₁,a₂} ≥ −(1/4)·16ε = −4ε. Therefore **H² ≥ 1 − 7ε**. ∎

*Corollaries.* ε < 1/7 ⇒ spectral gap ≥ √(1−7ε); the overlap index is constant on every connected set of such fields (T333). Sharp at
ε = 0 (free field: min H² = 1, certified). For U(1) fields ε < 1/7 ⇔ all plaquette angles |θ| < 2 arcsin(1/14) ≈ 0.143.
*Exact certificates.* The identity is verified entrywise on every tested field (U(1), U(2)). Admissible: [3, Q=0, U(2), den 120] ε ≈ 0.068,
gap ≥ 23/32 certified; [4, Q=0, U(2), den 200] ε ≈ 0.047, gap ≥ 13/16. Not admissible: [4, Q=1, U(1)] (Ind = −1 = −Q holds but the theorem
is silent), [3, Q=0, U(2), den 40], [3, Q=1, U(2), den 12]. **Counterexample to a naive reading (T336):** L = 8, Q = 1: the realised
rational flux field has ε ≈ 0.379 (corner plaquette error of the rational approximation of e^{2πi/64}), so the requested flux is *not*
realised admissibly even though the ideal uniform field would have ε ≈ 0.098. Scope: framed square torus, 2D; 4D and simplicial analogues open.

### B.6 Sign function (T331/T332)
*T331 criterion (P4, not implemented).* For Hermitian H with rational (Gaussian-rational) entries and no zero eigenvalue, let m(x) be its minimal
polynomial over ℚ. Then sign(H) has entries in ℚ(i) iff m = m₊m₋ with m₊ (all roots > 0) and m₋ (all roots < 0) both in ℚ[x]: in that case
P₊ = p(H) with p ≡ 1 mod m₊, p ≡ 0 mod m₋ (CRT, p ∈ ℚ[x]) and sign(H) = 2P₊ − 1; conversely, if sign(H) is rational then so is
P₊, and the minimal polynomial of H restricted to the rational invariant subspace ran P₊ is m₊ ∈ ℚ[x]. For generic gauge fields m is irreducible of large degree, so
no rational closed form exists; the S19 rational approximation with an exact a-posteriori distance bound remains the correct tool. T332: no
improvement made (P0).

### B.7 Not done in P1 (honest)
337/338/339 (larger 4D, nonabelian 4D index, 4D charge beyond certified fields), 340–342 (locality), nonabelian simplicial transports (329),
simplicial admissibility constant. Reason: exact inertia cost (≥ 288-dimensional Gaussian-rational matrices) and no proof idea beyond
T335 in this session.

---

## C. P1 CDT–DA/O: module, chirality, hypercharge, KO (Tasks 345–365) — DA/O only

All rows are computed from the native `RationalOctonion` product (`octonion-selection-chirality-certificate`).

**T345.** L_{e_i} (i = 1..7) satisfy the Cl(0,7) relations; ω₇ = L_{e1}⋯L_{e7} = −1 (a scalar): 𝕆 alone carries no chirality grading.

**T346/T347.** γ_L(a) = [[0, L_a],[L_ā, 0]] on 𝕆⊕𝕆 satisfies Cl(8,0); γ_L(e₀)⋯γ_L(e₇) = −Γ. With right multiplications the same
construction gives +Γ, and swapping the summands flips the sign. Octonion conjugation C (det −1) satisfies C L_a C = R_ā. **Theorem (P4/P5):**
the chirality operator of the doubled module is fixed only after choosing left or right multiplication (equivalently an orientation of ℝ⁸);
the two choices are exchanged by the canonical anti-automorphism. Nothing in the native product prefers one.

**T348/T349 (no-go, P4/P5).** The signed-permutation automorphisms of the native 𝕆 form a group of order 1344 (independent control: triple
extension on Cayley–Dickson octonions) acting transitively on the 14 units ±e_i, including e₇ ↦ −e₇. Every axis stabiliser in g₂ is
8-dimensional (su(3)). Hence no Aut(𝕆)-invariant functional selects e₇, or the sign of J = L_{e7} (J ↦ −J exchanges 3 and 3̄).
**The choice of J is an input**, not derived.

**T352/T353 (census, P5).** In the Γ-even commutant of su(3)+J on V = 𝕆²_L ⊕ 𝕆²_R there are 15 nontrivial su(2) embeddings labelled by
(colour_L, singlet_L, colour_R, singlet_R) ∈ {0,1}⁴; all are representations commuting with su(3), J and Γ. Weyl-doublet number
N = 3c_L + s_L + 3c_R + s_R; the global SU(2) anomaly requires N even: 7 embeddings. Acting on one chirality only: 6. **Both: exactly 2 —
(1,1,0,0) (N = 4, the SM pattern) and its mirror (0,0,1,1).** Conditional theorem: *if* the weak action is required to be chiral,
anomaly freedom selects the SM pattern up to the L/R orientation; the chirality requirement itself and the orientation are inputs (T346).

**T357–T362 (P4/P5).** The most general u(1) in the native commutant compatible with the decomposition is
span{B, L, ΓB, ΓL, T3_R} (dim 5), with B = (1/3)·colour, L = singlet, T3_R the Cartan of the right su(2). Exactly Y_SM = T3_R + (B−L)/2.
Linear anomalies (grav, su(3)²u(1), su(2)²u(1); traces with native Casimirs) cut the span to **span(Y_SM, B−L)**; the cubic anomaly vanishes
identically on it (checked on a unisolvent grid; independent control: representation-dimension traces). y_ν is non-constant on this
plane: **no native condition fixes hypercharge**; y_ν = 0 is an imposed selector (S19's conditional result stands as conditional).

*Global kernel (T360).* For Y_t = Y_SM + t(B−L), the order of the kernel of SU(3)×SU(2)×U(1) on the module:

| t | 0 | 1/2 | −1/2 | 1 | −1 | 1/3 | −1/3 | 3/2 | −3/2 | 1/6 |
|---|---|---|---|---|---|---|---|---|---|---|
| \|ker\| | 6 | 3 | 1 | 2 | 6 | 6 | 6 | 3 | 3 | 3 |

Z₆ is therefore not a consequence of anomaly cancellation; it holds on special branches only (brute-force control agrees).

**T364 (KO, P5).** On V alone no antiunitary commutes with Y_SM (charge multiset not symmetric). On H = V ⊕ V̄ the four sign pairs
(ε, ε'') with ε' = +1 are all realisable (J² = ε, Jγ = ε''γJ), J commutes with every gauge generator (su(3), su(2)_L, Y_SM) and JD = DJ for
D ⊕ D̄. So all even KO-dimensions 0, 2, 4, 6 are available: **KO-dimension is not determined** by the DA/O data.

**T365 (P4).** The associative envelope of {L_a} on 𝕆 is End_ℝ(𝕆) ≅ M₈(ℝ) with commutant ℝ. An order-zero condition [a, Jb*J⁻¹] = 0 with
A = the envelope forces JAJ⁻¹ ⊂ ℝ, impossible. A first-order framework therefore requires choosing a proper associative subalgebra (e.g.
ℂ ⊕ ℍ ⊕ M₃(ℂ)-type): that choice is an additional input. No first-order condition is derived.

**T363.** Unchanged no-go: the native g₂/su(3)/J/Cl(8) data commute with any multiplicity space; generation number is free.

**P1 dependency summary.** Blocked chain: J selection (T348 no-go) → chirality orientation (T346) → chiral weak embedding (T353 conditional) →
hypercharge (T359 free) → first order (T365 input) → continuum (open). See `TASK306_PLUS_PROOF_DEPENDENCIES.json`.

---

## D. P2/P3 (CST–DA/O, CFS–DA/O)

**T369 (P4; certificate P5).** iK_U on the comparability graph of a 2D order with SU(N) links. Let D₁(u) = det(iK_u), u ∈ U(1)^E.
(a) On the maximal torus diag(u, u, ū²) ⊂ SU(3): det(iK) = D₁(u)² D₁(ū²) (block-diagonal, exact). Since u ↦ ū² is onto U(1)^E and D₁ is a
nonzero trigonometric polynomial wherever it is not identically zero, every sign that D₁ takes is taken by the SU(3) determinant: **every U(1)
parity wall lifts to an SU(3) wall.** Combined with T216.1′(d): if #PM(G) = 0 and D₁ is nonconstant, SU(3) walls are forced.
(b) SU(2) torus diag(u, ū): det = (−1)ⁿ D₁(u)² — constant sign, consistent with the quaternionic pairing J = (1⊗ε)K (exact).
(c) SU(3): tr((iK)³) ≠ 0 on generic links: no spectral pairing; the spectral asymmetry η = n₊ − n₋ takes several values on the tested orders
(exact inertia). The converse ("SU(3) walls only where U(1) walls exist") is open (P1: consistent on a float census of 40 orders).
*P2 consequence:* the colour fibre, unlike the weak SU(2) fibre, supports causal-set parity walls and a nontrivial spectral asymmetry.

**T374 (P4; certificate P5).** Split n = 2 CFS: x = x₁ ⊕ x₂ on ℂ⁴, blocks Hermitian with det ≤ 0 (admissible n = 2 operators; a strict
subclass). Closed chains are block-diagonal. With L = Σa_k − (1/2n)(ΣS_k)², B = (ΣS_k)², C = 2Σ_{j<k}S_jS_k:
**ΔB = (2n/(2n−1))(ΔL + ΔC)** for every pair and its mirror. *Proof:* blockwise n = 1 identity Δa_k = ΔS_k² (T218/C2), then eliminate
ΣΔS_k². Consequently Q_B = (4/3)(Q_S + Q_C) at n = 2; **Q_B = 2Q_S fails** (exact counterexamples: e.g. 382 of 418 rational pairs violate
ΔB = 2ΔL; Q_B/Q_S takes different values on different measures). L_{n=2} ≠ L₁ + L₂ (cross term). Measures with Q_S < 0 exist in the split
class, so no universal orientation preference (T377 negative). Independent control: full 4×4 eigenvalues. KKT/global minima (375/376),
non-split n = 2 support, and a CFS-derived DA/O module (378/379) remain open.

---

## E. P4–P6 (Two-Tier)

**T382 (P4; certificate P5; Two-Tier only).** Native carrier RationalDixonZ2 = (ℚ(i)⊗ℍ⊗𝕆) ⋊ Z₂ with
(a + bu)(c + du) = (ac + bα(d)) + (ad + bα(c))u, α the 𝕆-grading automorphism. Ansatz D(a + bu) = d₀(a) + d₁(b)u with d₀, d₁ ∈ End(𝕆)
acting on the 𝕆 factor (128 unknowns). Exact solution of all derivation equations on the 16×16 real basis pairs:
**the ansatz derivations are exactly {d ⊕ d : d ∈ g₂, dα = αd} = Cent_{g₂}(α) ≅ so(4), dim 6** (independent float control: rank 122 of the
equation system). su(3)_{e7} ∩ Der = 3-dimensional, su(3)_{e1} ∩ Der = 4-dimensional: **no su(3) acts by derivations of this type** on the
actual crossed product (the ordinary-derivation colour obstruction now on the Z₂ crossed product). The ℍ-factor inner derivations ad_h ⊗ 1
(dim 3) are exact derivations of the full 128-dimensional product; α̂ is multiplicative. All are additive, so they pass the additive fold;
nothing multiplicative is transported. Enlarged actions (non-derivation, e.g. the S16–S18 supplied envelopes) are unchanged and remain
supplied, not derived.

**P5 (CST–Two-Tier).** By T369(b)/T275 the associative ℍ factor (SU(2) links) gives constant-sign det(iK): no walls; the ℂ factor gives
U(1) walls (T216.1′). The Dixon boundary causal-set module (390–392) remains open.

**P6 (CFS–Two-Tier).** T374 is a CFS identity (algebra-blind) and applies to n = 2 split measures on any fibre; the S18 invariant conjugation-odd
boundary functional has a one-dimensional free coefficient — no CFS functional fixes it (393/395 unchanged). P6 is not P3: no DA/O claim
transferred.

---

## F. Foundation swaps (Tasks 400–405)

| edge | status | grade | content |
|---|---|---|---|
| CDT→CST (400) | map exists | P4 | transitive closure of future timelike edges; loses spatial incidence, spin structure (the 2 spin classes of T317 are invisible) |
| CST→CDT (401) | non-canonical | P4 | S19 counterexample stands; extra data = slicing + triangulation |
| CST→CFS (402) | SJ | P3 | unchanged; order recoverable from iΔ but not from its positive part |
| **CFS→CST (403)** | **no relation-preserving map** | **P4/P5** | T403: native n = 1 CFS with timelike graph = induced C₅ (operators (a,b,d) = (−1,−1,1),(1,1,1),(−2,1,0),(1,−1,−1),(1,−2,3)); C₅ is not a comparability graph (Gallai), so no time orientation gives a causal order; every orientation's transitive closure adds ≥ 1 relation (exhaustive, 32 orientations) |
| CDT→CFS (404) | finite map | P4 | Dirac sea of the overlap H; Ind = n/2 − rank P₊; now also on native simplicial carriers |
| CFS→CDT (405) | no-go | P4 | S19 relabelling argument stands |

## G. Layer swaps (Tasks 406–424)
No new layer-level map was derived this session. Re-audited statuses (details in `TASK306_PLUS_SUBSTITUTION_GRAPH.json`): GFT↔EPRL open (both
directions); TGFT-RG→AS partial (restricted melonic rule (a,b) ↦ a+b−4 only), AS→TGFT-RG partial (non-tensorial operators lost, P3);
TGFT-RG↔TN open; TN→HaPPY blocked (S18 bounded-slice obstruction, P4), HaPPY→TN forgetful map only (P3: code space, perfect-tensor and
recovery data lost); EG↔CDT+TN open (no RT input used); **SSM→LGT/overlap strengthened**: the T335 bound and the native simplicial index make the
2D module-to-link construction admissibility-controlled for ε < 1/7 (square torus), still 2D only; LGT→SSM blocked (links do not determine
A, H, J — reinforced by T348/T364: even with the module fixed, J and KO-dimension are not determined); geometry↔compactification and
endpoint↔geometry open (no derivation of the c r^{−k} term). Composability (423): every new result is labelled with the paths it applies to;
no GFT/EPRL statement is extended to CST/CFS, no DA/O statement to Two-Tier. Commuting diagrams (424): CDT→CFS→(SJ-type) versus CDT→CST→CFS do
**not** commute in general — the first retains the index (T404), the second loses spin data (T400); no commuting pair of layer swaps was found.

## H. Optional branches (425–430)
No algebraic interface to RVM, AQN, PQ/QCD, DCN or Dark-Cone was derived; ν = 0.00508 ± 0.0012 unchanged; the oscillating-crystallisation
swap is excluded and does not appear as an active route.

## I. Gates and synthesis (431–439)
N1–N6 (definitions unchanged): **no gate passes on any path.** The strongest P1 status: N1 (finite CDT carrier with native simplicial spinors)
is closest — still missing a continuum/uniform statement; N2/N4 conditional on the chosen J, orientation and module; N5 existence of Yukawa
maps only (coefficients free); N6 anomaly-free family derived, limiting action open. **Critical blocker:** there is no native selection
mechanism for J/orientation/chirality (T346, T348) — every downstream SM structure inherits this choice; second blocker: no associative
first-order structure (T365). Two-Tier: no su(3) by derivations on the crossed product (T382). CFS: no n = 2 selection (T374/T377).
