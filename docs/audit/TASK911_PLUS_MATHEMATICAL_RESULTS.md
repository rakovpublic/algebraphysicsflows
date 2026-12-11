# Session 36 — T911–T918 mathematical results

Input HEAD: `ba4b9b778b6b9a7660bc2fe94466804cd9213256` (tree `4f0fdf97…`, parent `002f630`). Session 35 is **committed** in this HEAD (`002f630` + Session 35 patch, 56 files). Session 35 was not reapplied. Output: additive, uncommitted working-tree changes; no commit or push.

**The Standard Model is NOT_DERIVED. P1–P6 are OPEN. Physical gates: 0/36.** Nothing below promotes a gate. Every result is labelled with the session vocabulary: PROVEN, PROVEN_UNDER_ASSUMPTIONS, EXACT_FINITE, MACHINE_TESTED, INDEPENDENTLY_CHECKED, CONJECTURED, PARTIAL, OPEN. Several labels can apply at once.

Conventions are those of T861/S_sol. `E_ε = R ⊕ Λ²_εV ⊕ V` uses the soldered product μ_ε with c₃ = −1, from an oriented Euclidean `(V,g,or)`. The fold vector is the unit `n = e₄ ∈ V`. α = +1 on `H_ε = R ⊕ Λ²_ε` and −1 on V. "Native set" N means {d, d̄, su3_n, Γ, I} (definitions are in T911.1).

Java owner: `FiniteAlgebraFieldAction`. Registered operations: `CCDRFinitePath.{separate-slot-carrier, separate-slot-anomaly, discrete-self-dual-complex, dixon-fold-idempotent, orientation-torsor-carrier}-certificate`. Typed flows: `DAOModuleFlow` for the DA/O operations and `TwoTierFlow` for the Dixon operation. The independent controls are `tools/session36_controls.py`. They use a Cayley–Dickson octonion model, their own topology code and their own crossed product, and are exercised by `tools/test_task911_plus_independent.py`.

---

## T911 — Matter-carrier selection and the gauge-forgetting principle

### T911.0 Candidate audit (A–F) against the comparison criteria

| Cand. | Native origin | Commuting chiral weak + colour actions on the *same* carrier | Chirality | Real structures | Verdict |
|---|---|---|---|---|---|
| A `E_ε` (8 real) | native (T861) | **No.** Marked tensor naturality (T903) and the fold stabilizer (T910) give a joint commutant R; no weak doublet is selected | α | J₀ (wrong KO symbol sign, T904) | not a matter carrier with both actions |
| B `B_d = R ⊕ H` | native operator envelope | no colour action | none intrinsic | quaternionic on H | operator algebra, not matter |
| C `Cl⁺ = H ⊕ H` | native Clifford image | no colour action | the two blocks are swapped by orientation | quaternionic | operator algebra |
| D `C ⊕ M₃(C)` on `V_C` | fold-selected | colour only; T910 says no weak-commuting complex structure | none | complex | no weak action |
| E `H ⊕ C ⊕ M₃(C)` | abstract direct sum only | no native represented action (T903) | — | — | not native as a representation |
| F `E ⊗ E` (64 real) | functorial (T903) | **Yes**, on separate slots | α ⊗ 1 | KO-0 and KO-6 sign patterns (T911.4) | analysed below |
| G further candidates | Clifford modules, tensor powers `E^{⊗k}`, fold projections | no candidate beyond F carries both commuting actions natively with fewer than 64 real dimensions (T911.5) | — | — | — |

### T911.1 Separate-slot carrier — definition (extension Axiom SS)

**Axiom SS (separate-slot soldering; this is an EXTENSION of CCDR, not a derivation).** The matter carrier is `M^{(n)}_s = E_ε ⊗_R (E_ε, s·L_n)`. Slot 1 retains `(V,g,or)` only. Slot 2 retains `(V,g,or,n)` and the complex structure `s·L_n` (s = ±1). This forgets the diagonal identification of the two slots (T903 marked naturality). That loss is exactly why an independent colour action becomes possible.

The native operators are:

* `d = span{lift(Ω^{−ε}_a)} ⊗ 1`: the weak half, the derivations of μ_ε that annihilate `H_ε`.
* `d̄ = span{lift(Ω^{ε}_a)} ⊗ 1`: the opposite half. These are derivations acting by the adjoint action on Λ²_ε and by Ω^ε on V.
* `su3_n ⊗`: on slot 2, `1 ⊗ Der(E_ε)_n`.
* `Γ = α ⊗ 1`.
* `I = 1 ⊗ sL_n`.

### T911.2 Theorem (structure of M) — PROVEN + EXACT_FINITE + MACHINE_TESTED + INDEPENDENTLY_CHECKED

1. d and d̄ are derivations of μ_ε, `[d, d̄] = 0`, d fixes `H_ε` pointwise, and `dim su3_n = 8`. `L_n² = −1` and `[L_n, su3_n] = 0`. Among the basis left multiplications, only L₁ and L_n commute with su3_n (Java counts 2; the Python control gives {0, 4} in its own basis).
2. Commutant dimensions on E: `End(d) = 20` (skew part 9), `End(su3_n) = 6`, `End(su3_n, L_n) = 4`, `End(d, d̄, α) = 3` (skew part 0).
3. On M, by `(A ⊗ B)' = A' ⊗ B'` for unital subalgebras `A ⊂ End V`, `B ⊂ End W`: `End(d ⊗ 1, 1 ⊗ su3) = 120`, its I-complex part is 80, and the full native commutant is 12. *Proof of the lemma:* write `X ∈ End(V⊗W) = Σ X_k ⊗ f_k` with `f_k` a basis of End W. Commuting with `A ⊗ 1` forces every `X_k ∈ A'`. Then commuting with `1 ⊗ B` forces `Σ X_k ⊗ [f_k, b] = 0` with the `X_k` independent, so the `f_k` combination lies in B′. ∎
4. M is I-complex of complex dimension 32. It splits into six N-isotypic, multiplicity-free blocks. The projectors are derived from Casimirs: slot 1 uses `P_V = C_w/3` and `P_Λ = C_{d̄}(1 − P_V)/8`; slot 2 uses `P_K = C_s/c₃`.

   | block | R1 | L1 | V1 | R3 | L3 | V3 |
   |---|---|---|---|---|---|---|
   | dim_C | 1 | 3 | 4 | 3 | 9 | 12 |
   | Γ | + | + | − | + | + | − |
   | C_w | 0 | 0 | 3 | 0 | 0 | 3 |
   | C_{d̄} | 0 | 8 | 3 | 0 | 8 | 3 |
   | C_{su3} (trace form) | 0 | 0 | 0 | 4/3 | 4/3 | 4/3 |

   The su(3) Casimir value 4/3 comes from the invariant trace form `B_ab = −tr(s_a s_b)` on the 8-dimensional slot. It is computed, not supplied. The Python control uses Killing normalisation and obtains 4/9. The ratio is constant, so every anomaly null space is the same.
5. The weak doublets are **exactly** the Γ-odd blocks. Real dimensions: weak-fixed 32, Γ = +1 also 32.
6. **Representation content.** As a chirally graded `su(2)_d ⊕ su(3)_n` representation, `M ≅ 2 × [(2,1)_L + (2,3)_L + 2(1,1)_R + 2(1,3)_R]`. That is two copies of the 16-dimensional one-generation content including ν_R. *Proof:* read off the table; V carries the d-doublet and `H_ε` the d-singlets. **But** under d̄ the right singlets split as **1 + 3** (R and Λ²_ε), not 2 + 2. So M is not Pati–Salam, and there is no d̄-equivariant factorisation `M ≅ F ⊗ SM16`. The two "copies" are not separated by any N-natural projector, because the multiplicity spaces are d̄-irreducible of dimensions 1 and 3.

### T911.3 Theorem (subcarrier classification and selection under SS) — PROVEN + EXACT_FINITE + INDEPENDENTLY_CHECKED

The N-commutant of M is `C⁶` (diagonal on the blocks), so the N-natural complex subcarriers are exactly the 63 nonempty unions of blocks. Call a U(1) generator Y an *admissible charge* if it satisfies all of the following:

* it is Hermitian;
* it commutes with N (GF1: d̄ stays global; GF1+: d̄ is also gauged);
* it is *closed*, meaning its charges are commensurable so that the U(1) is periodic;
* it is free of the su3² Y, su2_d² Y (and, for GF1+, d̄² Y), gravitational and Y³ anomalies, with the cubic su(3) anomaly cancelled on the subcarrier.

Then **under both GF1 and GF1+, M itself is the unique N-natural subcarrier carrying a nonzero admissible charge.**

*Proof.* Every proper union of blocks with cancelled cubic su(3) anomaly has a linear solution space of dimension at most 2. Its restricted cubic is one of: `c·x³` with c ≠ 0 (zero ray only); an irreducible binary cubic `2x³ − 9x² + 12x + 40`, `−6x³ + 27x² − 36x + 8` or `x³ + 3`, each with no rational root by the rational-root theorem, so it has no closed ray; or identically positive-dimensional with no solution. All 63 unions were enumerated exhaustively in Python (`subcarrier_scan`), and the root checks are exact. ∎

### T911.4 Theorem (real structures on M_C: non-uniqueness) — PROVEN + EXACT_FINITE

On `M_C = M ⊗_R C`, let J be complex conjugation and `χ = −i·I_C`. Then:

* `(J, Γ)` satisfies `J² = 1` and `JΓ = ΓJ`. These are the KO-0 sign patterns.
* `Γ' = Γχ` satisfies `Γ'² = 1` and `JΓ' = −Γ'J`. These are the KO-6 sign patterns.

Γ′ and χ commute with all complexified gauge generators. **Both structures are native, and the choice between them is an additional axiom.** No first-order Dirac operator `D_F` has been constructed on M, so the first-order condition is OPEN.

### T911.5 Minimality and the 15 selection principles

* **Minimal faithful module, minimal chiral module, initial or terminal object, Morita invariance, K-theoretic minimality.** None of these selects a carrier on its own. The native operator algebras (B, C, D) are Morita-equivalent to their simple summands, and these have no colour action. Any carrier with commuting native weak and colour actions must contain both a slot that carries d and a slot that carries su3_n, which is the marked no-go on a single slot (T903). So **among tensor-generated native carriers, 64 real dimensions (two slots) is minimal** (PROVEN under the restriction to tensor products of E).
* **Gauge-forgetting functor.** `F_GF: (E, E) ↦ E ⊗ E` forgets the diagonal. It has no equivariant inverse. Suppose `π : M → E` were a surjective map intertwining d ⊗ 1 and 1 ⊗ su3_n with the native actions of d and su3_n on a single E. Then `[ρ(d), ρ(su3)]π = π[d ⊗ 1, 1 ⊗ su3] = 0`, which forces d and su3_n to commute on E. They do not: 21 of the 24 basis brackets are nonzero (Python control). So **no canonical inverse or retraction onto the diagonal data exists** (PROVEN).
* **Refinement naturality.** M depends only on `(V,g,or,n)` at a point, so it is preserved by any refinement that preserves this data. **Orientation covariance:** see T915.
* **Variational, spectral-action and connection-compatibility principles.** These are not computed: OPEN. They would need `D_F`.

### T911 verdict

* **(B) Non-uniqueness:** the native CCDR data (V, g, or, n, μ_ε) do not select among A–F. Candidates A–E fail to carry commuting chiral weak and colour actions, while F needs the extension Axiom SS.
* **(C) Classification:** under Axiom SS together with N-naturality and an admissible charge, the carrier is unique, `M^{(n)}`, up to the torsor (ε via T915, s via the mirror, n via SO(4)).
* **The minimal additional axiom is SS.** **Status: T911 PROVEN_UNDER_ASSUMPTIONS (extension SS); physical matter selection is NOT derived.**

---

## T913 — Real structure, gauge commutant and anomaly selection on M

### T913.1 Exact anomaly system — PROVEN + EXACT_FINITE + INDEPENDENTLY_CHECKED

Write the block charges as `y = (a₀, a₃, c, b₀, b₃, q)` for (R1, L1, V1, R3, L3, V3). The coefficients are Γ-weighted complex traces of the actual operators; Java and Python agree. The conditions are:

* su3² Y: `4q − b₀ − 3b₃ = 0`
* su2_d² Y: `c = −3q`
* grav Y: `a₀ + 3a₃ = −12q`
* Y³: `a₀³ + 3a₃³ + 3b₀³ + 9b₃³ + 96q³ = 0`
* d̄² Y (GF1+ only): `24a₃ + 72b₃ = 0`

The pure non-abelian cubic anomalies vanish: su(3)³ because the Γ-weighted triplet count is 1 + 3 − 4 = 0, and su(2) has none. The Witten parity is even for both d and d̄: there are 8 Γ-odd doublets each.

### T913.2 Theorem (GF1 locus is a rational nodal cubic) — PROVEN + EXACT_FINITE

After the linear equations, in the chart (q, a₃, b₃) the cubic is

`−12(2a³ + 27a²q + 108aq² + 6b³ − 27b²q + 36bq² + 120q³)`.

It is irreducible over Q, with a split node at B−L, `(q, a, b) = (1, −3, 1)`, and tangents `l = ±m`. Projection from the node gives the complete rational parametrisation

`(q, a₃, b₃) = (2(l³ + 3m³), −3(5l³ − 3lm² + 6m³), 2l³ − 9l²m + 15m³)`.

The full charges are `(−12q − 3a, a, −3q, 4q − 3b, b, q)`. The branch at q = 0 has no rational point (it would need ∛3). So the GF1 locus is the node plus the image of P¹(Q): **an infinite one-parameter family of inequivalent closed charges.** Real points with irrational ratios exist, so **charge quantisation is not forced under GF1.**

### T913.3 Theorem (GF1+ selects exactly two rays) — PROVEN + EXACT_FINITE + INDEPENDENTLY_CHECKED

With d̄ gauged, `a₃ = −3b₃` and the cubic factors as `−288(5q − 2b₃)(q − b₃)²`. The anomaly-free set is exactly the two rational rays:

* **B−L** = `(3, 3, 3, −1, −1, −1)` up to sign, i.e. leptonic −1 and quark-like 1/3;
* **Y\*** = `(21, −15, −6, −7, 5, 2)`.

The factorisation is over Q, so **quantisation of the charge ratios follows from anomaly cancellation in GF1+** (no integrality axiom needed). The global kernel of `SU(2)_d × SU(2)_{d̄} × SU(3) × U(1)` on M, for either primitive ray, is **Z₆**, cyclic. This was found by exhaustive exact search (Python `central_kernel`). Neither ray is SM hypercharge.

### T913.4 Theorem (SM hypercharge is not a d̄-commuting charge on M) — PROVEN

Any d̄-commuting Y is scalar on each block. On the right-handed colour triplets (R3 ∪ L3, Γ = +1), the eigenvalue multiplicities are therefore (3, 9), or (12) if the two values are equal. Two SM generations need `u_R` and `d_R` charges `2/3 ≠ −1/3`, each with multiplicity 6. So no GF1/GF1+ charge reproduces SM × 2. The lepton singlets give the same conclusion: (1, 3) against (2, 2).

The SM × 2 assignment `Y_SM = (B−L)/2 + diag(½, ½, −½, −½)` on H_ε rows, i.e. using an axis e₁ in Λ²_ε, is anomaly-free and commutes with d, su3, Γ and I, but **not** with d̄. Its six-fold eigencharges per block are R1 {0}, L1 {−6, 0}, V1 {−3}, R3 {4}, L3 {−2, 4}, V3 {1}. It therefore lives only in GF2 (d̄ forgotten) or GF3 (d̄ broken to u(1) by an axis). That axis is exactly the T910-unselected choice.

**The SM hypercharge requires a native-unselected breaking `d̄ → u(1)`, and this is the minimal additional axiom (GF3).** The family `xT + y(B−L)` with `T = ½I·d̄₁` is anomaly-free for all x, y but is not SM, so the axis choice is not fixed by anomalies either.

### T913.5 Full commutant and gauge group

The complex N-commutant is C⁶ and its skew part is u(1)⁶. The anomaly-free subgroup is the curve (GF1) or the two rays (GF1+). The gauge algebra is `su(2)_d ⊕ su(3) ⊕ [su(2)_{d̄}] ⊕ u(1)_Y`, with u(1)_Y as above. The real-structure condition: J commutes with every block projector, so every rational Y is J-compatible, and the KO choice (T911.4) does not constrain Y. **BRST/BV/CE descent:** not used. The perturbative traces above are the descent coefficients of `tr F³` and `tr R² F`. A BV construction from native inputs is OPEN.

---

## T912 — Discrete self-dual deformation complex (CDT data)

### T912.1 Construction and index theorem — PROVEN (all closed oriented combinatorial 4-manifolds) + EXACT_FINITE + INDEPENDENTLY_CHECKED

Let K be a closed, connected, oriented combinatorial 4-manifold with rational simplicial cochains `Cᵏ` and coboundaries δ_k. We use the standard inner products and the Alexander–Whitney cup product with fundamental class [K]. Let `H²_ε ⊂ H²(K; Q)` be a maximal ε-definite subspace for the intersection form `Q(h, g) = ⟨h ∪ g, [K]⟩`. Q is nondegenerate by Poincaré duality, and dim `H²_ε = b₂^ε` is independent of choices by Sylvester's law. Define

`B_ε = (δ₀ᵀ, δ₁) : C¹ → C⁰ ⊕ (im δ₁ ⊕ H²_ε)`.

This is the discrete analogue of the smooth isometry `Ω²_ε ≅ dΩ¹ ⊕ H²_ε`, which is `√2·P_ε` on exact forms. So B_ε is the analogue of the normalised `d* ⊕ √2 P_ε d`.

**Theorem.** `ker B_ε = Harm¹` (dimension b₁) and `coker B_ε = (C⁰/im δ₀ᵀ) ⊕ H²_ε`. Hence

**index B_ε = b₁ − b₀ − b₂^ε = −(χ + εσ)/2.**

*Proof.* The combinatorial Hodge decomposition gives `C¹ = im δ₀ ⊕ Harm¹ ⊕ im δ₁ᵀ`. Here δ₀ᵀ vanishes on im δ₁ᵀ (since δ₁δ₀ = 0), and δ₁ vanishes on im δ₀. So `im B = im δ₀ᵀ ⊕ im δ₁`. Then `χ = 2 − 2b₁ + b₂` by Poincaré duality (`b₃ = b₁`, `b₄ = b₀`), and `b₂ + εσ = 2b₂^ε`. ∎

The domain C¹ and the codomain have **different** dimensions: f₁ versus f₀ + rank δ₁ + b₂^ε. The index is a rectangular index whose topological content enters through the codomain summand H²_ε. This is not an equal-dimension square matrix (see the safeguard in §6.6 of the prompt).

Exact checks (Java and Python, both ε, both orientations):

| complex | f-vector | χ | σ (anchor +) | index ε=+ / ε=− |
|---|---|---|---|---|
| ∂Δ⁵ = S⁴ | 6, 15, 20, 15, 6 | 2 | 0 | −1 / −1 |
| Kühnel CP²₉ | 9, 36, 84, 90, 36 | 3 | ±1 (orientation anchor) | −2 / −1 (anchor +), reversed −1 / −2 |
| staircase S²×S² | 16, 84, 216, 240, 96 | 4 | 0 | −2 / −2 |
| CP²₉ # CP²₉, gluing a | 13, 62, 158, 175, 70 | 4 | 0 (= CP² # \overline{CP²}) | −2 / −2 |
| CP²₉ # CP²₉, gluing b | 13, 62, 158, 175, 70 | 4 | 2 (= CP² # CP²) | −3 / −1 |

In every case `δ² = 0` and Q is symmetric. The Euler characteristic agrees with the existing `FiniteSimplicialComplex`.

### T912.2 Refinement invariance — PROVEN + EXACT_FINITE

A bistellar 1→5 move changes the f-vector by (1, 5, 10, 10, 4). It leaves the PL type unchanged, and the subdivision chain map preserves the cup product and the orientation of every untouched facet, including the orientation anchor. So `b_k`, σ and index B_ε are refinement invariants. This was checked exactly for 0–2 successive moves on all five complexes, in both orientations and both ε (Java); Python checked one move.

### T912.3 No-go (orientation-blind discretisation) — PROVEN by counterexample

No index formula that depends only on the unoriented complex, for example on the f-vector or on any count of simplices, can equal −(χ + εσ)/2 at fixed ε. CP²₉ and its orientation reversal have identical complexes but indices −2 and −1. **Orientation is a necessary native input** (consistent with T906).

### T912.4 Analysis, continuum and twisted carrier

* `B*B = δ₀δ₀ᵀ + δ₁ᵀδ₁`, the combinatorial Hodge Laplacian on C¹, is symmetric and finite. Self-adjointness and Fredholmness are trivial in finite dimensions; only the index above carries content.
* **Continuum convergence is PROVEN_UNDER_ASSUMPTIONS.** It relies on Dodziuk (Amer. J. Math. 98 (1976) 79–104) and Dodziuk–Patodi (J. Indian Math. Soc. 40 (1976) 1–52): with Whitney-form inner products on a sequence of standard subdivisions of bounded fullness, the combinatorial Laplacians and Hodge decompositions converge to the smooth ones. Our certificate uses the standard (not Whitney) inner product. This does not affect kernel, cokernel or index, but does affect spectra. A native CDT metric and inner product is **not derived**.
* **No spin or spin^h structure is required.** The operator acts on forms. The Λ²_ε-twisted carrier Dirac operator (the T904 carrier twist) needs three additional inputs: (i) a discrete metric or inner product, (ii) an SO(4) (or spin^h) edge connection giving transition data for the carrier E, and (iii) the orientation. Classification of these required inputs is DONE; their construction is OPEN.
* **Reality.** B_ε is a real rational matrix, so complex conjugation commutes with it. The Session 35 J₀ principal-symbol obstruction concerns the carrier Clifford module and is **not** removed by T912.
* **Generations.** The index takes the values −1, −2, −3, … depending on topology, and CP² # CP² gives −3 at ε = +. A three-generation reading is **compatible only and unsupported**. Nothing selects that topology.

**T912 status:** discrete construction and index PROVEN. Refinement invariance PROVEN. Continuum PROVEN_UNDER_ASSUMPTIONS (cited). Twisted carrier OPEN, with its additional inputs classified.

---

## T914 — P4 (CDT–Two-Tier): Dixon fold idempotent on the actual product — PROVEN + EXACT_FINITE + INDEPENDENTLY_CHECKED

Let `e = i_C ⊗ 1 ⊗ n ∈ A = C ⊗ H ⊗ O`, with W the actual nonassociative `(C⊗H⊗O) ⋊ Z₂` from `s27ProductTable`, and set `p = (1 + s·e)/2`.

1. `e² = 1`, and `L_e² = 1` because L_e acts factorwise and `L_n² = −1` by alternativity of O. Therefore L_p is idempotent, with rank 64 on W and 32 on A, and L_p preserves A.
2. **e is not nuclear.** Java: some associator with e is nonzero. Python: 6144 nonassociative basis pairs in its own model. So `x ↦ px` is not an algebra homomorphism, and **the fold projection is a module-level, not algebra-level, operation.**
3. The automorphism α (sign −1 on the imaginary O-units e₄…e₇) satisfies `α L_e α = −L_e`. **The chiral grading swaps p and p̄**, so no Γ-graded submodule is an L_p-image.
4. The antilinear involution `Θ = conj_C ∘ α` satisfies `Θ² = 1`, `Θ L_{i_C} Θ = −L_{i_C}` and `Θ L_e Θ = L_e`. **Θ is a native Dixon-side real structure preserving the fold idempotent.**
5. The left units of H_ext commute with L_e, so the H-freeness of T878/T891 persists on L_p(W).
6. The octonion derivations fixing n, su3_n (dimension 8), commute with L_p on A. The su3_n-fixed subspace of L_p(A) has real dimension 8, giving a complex `1 ⊕ 3` split (lepton/quark-like). However, `su3_n ∩ Comm(α_O) = so(3)` (dimension 3): **the chirality grading breaks colour to so(3)** on the Dixon side, consistent with T879.P4/T901.

---

## T915 — P2/P5 (CST): orientation torsor of the carrier — PROVEN + EXACT_FINITE + INDEPENDENTLY_CHECKED

The reflection `R = diag(1, 1, 1, −1)` fixes n. It induces `Φ = 1 ⊕ Λ²(R) ⊕ R`, an algebra **isomorphism** `μ_ε → μ_{−ε}`; the identity map is not an isomorphism. Φ carries d, d̄, su3_n, L_n and α to their (−ε) counterparts. Consequently the block tables and anomaly coefficient rows of `M_ε` and `M_{−ε}` are equal.

**Consequences for CST.** The carrier isomorphism class and the whole T913 analysis transfer through an orientation-forgetting map (the orientation is a Z₂-torsor acting by Φ). **The discrete index does not transfer** (T912.3). This sharpens T906: the order-only obstruction concerns the index and chirality labels, not the carrier.

## T916 — P3/P6 (CFS): mirror as fold conjugation — PROVEN + EXACT_FINITE

The CFS mirror `s → −s` is complex conjugation of slot 2 (3 ↔ 3̄). On the doubled carrier it equals J. The anomaly coefficient rows are invariant (Java and Python), so the GF1 and GF1+ loci are mirror-invariant. The mirror does **not** select KO-0 versus KO-6, since both are J-compatible. On the Two-Tier side (P6), Θ of T914 plays the mirror's role and preserves p. Mirror-based retained-module **selection** remains PARTIAL, and the T907 distinction is preserved.

## T917 — Crystallographic bridge (≤10%) — PROVEN (scoped)

In the T909 embedding `R ⊕ det R`, improper point-group elements (det = −1) act on the carrier as the T915 torsor `M_ε → M_{−ε}`. On the slice cohomology they act by σ ↦ −σ, so they exchange `index B_+` and `index B_−`. Only proper subgroups preserve both the ε label and the discrete index. This is consistent with the T909 correction: preservation of the chiral subspace is not the same as pointwise centralisation, and only C1/Ci centralise pointwise. No particle, colour, hypercharge or generation inference is made.

## T918 — Session 35 reassessment

All of T903–T910 are preserved. T903's "broad tensor-carrier nonexistence false" is refined: F is the unique candidate with commuting native actions, and only under Axiom SS. T904's smooth index is matched by the discrete T912.1 for the untwisted complex. T905's formal locus is superseded **for M only** (old record retained). T910 is used essentially in T913.4: the axis needed for GF3 is unselected.

---

## Next frontier (Session 37)

1. **T919:** construct a finite `D_F` on M and test the first-order condition for KO-0 versus KO-6. Depends on T911.4.
2. **T920:** derive or refute a native principle selecting GF3, i.e. an axis in Λ²_ε, from refinement or CDT foliation data. Depends on T913.4 and T910.
3. **T921:** discrete twisted carrier: an SO(4) edge connection and twisted coboundaries on the T912 complexes, with an index theorem. Depends on T912.4.
4. **T922:** a native Whitney or CDT inner product and spectral convergence. Depends on T912.4.
5. **T923:** a BV/CE construction of the GF1+ anomaly descent from native inputs. Depends on T913.3.
6. **T924:** Dixon Θ-real modules and a Two-Tier analogue of M. Depends on T914.
