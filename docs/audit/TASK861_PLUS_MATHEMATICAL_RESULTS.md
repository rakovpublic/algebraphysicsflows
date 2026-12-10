# Session 30 — T861–T875 — Mathematical results

Input HEAD `b7f906fc74cc8f5aee36ec754df45a9be3bbfe6f` (branch `ccdr-derivation-audit`, parent `fa9ab29`, tree `068633f3`). Output: uncommitted working-tree patch against `b7f906f`. **The Standard Model is NOT derived. P1–P6 all OPEN. 0/36 gates.**

Status labels: mathematical {PROVED, PROVED_UNDER_ASSUMPTIONS, EXACT_FINITE, NUMERICAL, CONJECTURE, OPEN, REFUTED, NO_GO}; implementation {IMPLEMENTED, TESTED, INDEPENDENTLY_VERIFIED, PARTIAL, NOT_IMPLEMENTED}. They are kept separate throughout.

Conventions. V is a real 4-dimensional inner-product space with orientation `or` (sign ε=±1 relative to a chosen oriented orthonormal basis e₀…e₃). Λ²_εV is spanned by Ω₁=E₀₁+εE₂₃, Ω₂=E₀₂−εE₁₃, Ω₃=E₀₃+εE₁₂, where E_ij = e_i∧e_j acts as a skew endomorphism of V. Ω_a² = −1 and Ω₁Ω₂ = ±Ω₃. The repository's Dixon grading α is the parity −1 on octonion coordinates 4…7 (the Hℓ half). G₂ classes of order 3: C₂ (trace −2 on Im O, centre of SU(3)_u) and C₄ (trace 1).

Source: `FiniteAlgebraFieldAction` (the `s30*` helpers and two public operations), registered in `CCDRFinitePathAlgebra` as `CCDRFinitePath.soldered-octonion-structure-certificate` (DA/O, `DAOModuleFlow`) and `CCDRFinitePath.dixon-graded-lift-classification-certificate` (Two-Tier, `TwoTierFlow`). Test: `Task861PlusSession30Test` (4 tests). Independent controls: `tools/session30_controls.py` and `tools/test_task861_plus_independent.py` (9 tests). These controls solve the composition equations symbolically with sympy, rather than checking a supplied solution. They use their own Clifford blades, the Session 27 Python octonion and Dixon tables, and their own random pair sampling.

---

## T861 — The soldering S_sol is DERIVED from an oriented Euclidean 4-space plus a unit time normal

Session 29 introduced S_sol: Im O ≅ Λ²₊V ⊕ V as an axiom. Session 30 constructs the octonion algebra on R ⊕ Λ²_εV ⊕ V from (V, g, or) alone. It proves that this construction is unique and that every input is necessary.

### Definition 861.0 (soldered algebra)
E_ε(V) = R·1 ⊕ Λ²_εV ⊕ V, with norm N(a, ω, v) = a² + λ|ω|² + |v|². The product is determined by the following rules on imaginary elements:
- **Λ² × Λ²:** w_a w_b = Ω_bΩ_a, i.e. composition in reverse order. This is an SO(V)-equivariant tensor, and it makes R ⊕ Λ²_ε a quaternion algebra H_ε.
- **Λ² × V and V × Λ²:** w_a v = Ω_a v and v w_a = −Ω_a v.
- **V × V:** v w = −⟨v, w⟩·1 + c₃ Σ_a ⟨v, Ω_a w⟩ w_a.

In "standard bracket" form, the imaginary cross product is c₁[·,·]_{so(3)} on Λ², c₂Ωv on Λ² × V, and c₃Σ⟨v, Ω_a w⟩w_a on V × V.

### Theorem 861.A (construction) — PROVED
For either ε, E_ε(V) with (c₁, c₂, c₃) = (ε, 1, −1) and λ = 1 is a unital positive-definite composition algebra. It is therefore isomorphic to O, by Hurwitz, *after* the composition identity has been established. SO(V) acts on it by algebra automorphisms.

*Proof.*
- **Composition.** N(xy) − N(x)N(y) is a polynomial in the 16 coordinates of x and y. The controls expand it symbolically and find it identically zero (`t861_composition_solutions`). A polynomial identity checked symbolically is a proof.
- **Isomorphism to O.** Hurwitz gives an isomorphism. Java additionally exhibits an explicit signed-permutation isomorphism onto `RationalOctonion` and checks it on all 64 basis products (row 0, col 1).
- **Equivariance.** Each structure map is built only from g, from composition in End(V) and from the action of Λ² on V. All of these are SO(V)-equivariant. The induced action of every generator E_ij of so(V) is checked exactly to be a derivation (Java row 0 col 3; Python `soV_derivations`).
- **Alternativity** is checked as a control. ∎

### Theorem 861.B (uniqueness) — PROVED
Let A be a unital composition algebra structure on R ⊕ M ⊕ V such that:
- SO(V) acts by automorphisms;
- V is the vector representation;
- M is a 3-dimensional SO(V)-module.

Then M ≅ Λ²₊V or Λ²₋V. Moreover A ≅ E_ε(V) by an SO(V)-equivariant isomorphism, which is unique up to the equivariant −1 on M and the scale λ.

*Proof.*
1. **The module M.** The real irreducible representations of SO(4) have dimensions (a+1)(b+1) with a ≡ b (mod 2). So a 3-dimensional M is 3R, Λ²₊ or Λ²₋.
   - **Excluding 3R.** If M were trivial, so(V) would be a 6-dimensional subalgebra of Der(O) fixing three independent imaginary units pointwise. These units generate a quaternion subalgebra (or all of O), and the automorphisms of O fixing a quaternion subalgebra pointwise form SU(2), of dimension 3 < 6.
2. **The products.** For imaginary x, composition forces x² = −N(x). So the product is fixed by its antisymmetric part, the cross product Im × Im → Im.
3. **Equivariant cross products.** The space of SO(V)-equivariant antisymmetric bilinear maps on Λ²_ε ⊕ V has dimension exactly 3 (sympy nullspace over 147 unknowns: `equivariant_products = 3`; Java row 0 col 5). It is spanned by the three standard tensors with constants c₁, c₂, c₃.
4. **Solving the composition equations.** sympy solves N(xy) = N(x)N(y) over the coefficients of all monomials, and finds exactly (c₁, c₂, c₃) = ±(ε√λ, √λ, −1/√λ). For λ = 1 this is {(ε, 1, −1), (−ε, −1, 1)}, for both ε (`t861_solutions_eps±1`).
5. **The two solutions are isomorphic.** The map (a, ω, v) ↦ (a, −ω, v) is SO(V)-equivariant and flips all three constants. ∎

*Control.* The "wrong-sign" product (ε, 1, +1) fails composition (`t861_flip_fails`; Java row 0 col 7).

### Theorem 861.C (orientation is necessary) — PROVED
The normaliser of so(V) in Der(E_ε) is so(V) (dimension 6; Java row 0 col 6). At group level, N_{G₂}(SO(4)) = SO(4). Hence no action of O(V) by automorphisms extends the SO(V) action, and an orientation reversal maps E_ε to E_{−ε}.

*Proof.* Under SO(4), Im O = Λ²_ε ⊕ V ≅ (3,1) ⊕ (2,2).
1. **Outer automorphisms.** An element of the normaliser acts on so(4) = su(2) ⊕ su(2) by an automorphism. The outer automorphism exchanges the factors and would carry (3,1) to (1,3), which does not occur in Im O. So the action is inner.
2. **The centraliser.** The normaliser is therefore SO(4)·C, with C = C_{G₂}(SO(4)). By Schur, C acts by ±1 on each of the two real-type irreducible summands.
   - The element (+1, −1) is σ_V, which already lies in the image of SO(4) (as −1_V).
   - The elements (−1, ±1) are not automorphisms: the product Λ² × Λ² → Λ² would change sign.
3. **Orientation reversal.** A reflection r ∈ O(V) \ SO(V) maps Λ²₊ to Λ²₋. ∎

The invariant 3-forms make the same point. The space of SO(V)-invariant 3-forms on Λ²_ε ⊕ V has dimension 2 (Java row 0 col 4; Python `inv3 = 2`). So the G₂ 3-form φ is *not* determined by SO(V)-invariance alone. It is fixed by the composition requirement of 861.B, up to the normalisations λ and the sign.

### Theorem 861.D (time normal is necessary; no spin structure needed) — PROVED
1. **The bulk group cannot act.** SO(4,1) and Spin(4,1) are noncompact simple, so every homomorphism into compact G₂ is trivial (848.B). The bulk Lorentz group therefore cannot act on the octonion fibre. A reduction to the stabiliser SO(4) of a unit timelike normal is required. In CDT the foliation supplies this normal natively.
2. **Spin(4) gives nothing new.** Any homomorphism Spin(4) = SU(2) × SU(2) → G₂ with 6-dimensional image either:
   - factors through SO(4), which is the vector route and gives E_ε; or
   - kills one factor, giving the spinorial sp(1) cases of 848.D, which leave no su(3) stabiliser structure.

   So the spinor route either reproduces E_ε or nothing. E_ε is associated to the *oriented orthonormal frame bundle*, so no spin structure is needed for S_sol. A spin structure enters only in T870, through the Dirac operator.
3. **No conflict with earlier results.** This does not conflict with T827, because spin-frame gluing is only used for the index, and the SO(V) frame bundle is its quotient. It does not conflict with T778, because J and Γ act on the full carrier and S_sol only fixes the O factor.

### Theorem 861.E (S_sol as a P1 derivation) — PROVED_UNDER_ASSUMPTIONS (assumptions are native in CDT)
**Inputs (native in CDT):** a CDT spatial slice Σ (a simplicial 4-manifold made of equilateral Euclidean simplices), its foliation normal and an orientation of Σ.

**Output:** a bundle E_ε → Σ of octonion algebras with a reduction of structure group to SO(4) ⊂ G₂. On imaginary parts, Im E_ε = Λ²_εTΣ ⊕ TΣ. **This is S_sol, derived.**

**Remaining choices:**
- the orientation ε, which is an input; Σ must be orientable (T864);
- the norm scale λ.

**What is no longer an axiom:**
- the identification of Im O with Λ²₊V ⊕ V (it is forced by 861.B);
- the octonion product (forced by 861.A and 861.B);
- the G₂ 3-form.

**Fold address.** The CCDR §3.7 fold address (n, ε) is a unit vector n ∈ V, the fold normal within the slice. The fold then selects u = εn/|n| ∈ V ⊂ Im E_ε, and its stabiliser is SU(3)_n (T862).

### Theorem 861.F (simplicial S_sol; canonical versus Regge transport) — PROVED + EXACT_FINITE
On each 4-simplex σ of a slice, take V_σ to be the tangent space of the flat simplex. Its metric comes from the edge lengths and its orientation from the simplicial orientation. Set E_σ = E_ε(V_σ).

1. **Regge transport induces algebra isomorphisms.** Across a shared tetrahedron F, the Regge (unfolding) transport T_{σσ'} : V_σ → V_σ' is an orientation-preserving isometry, with det +1. By 861.A it induces an algebra isomorphism E_σ → E_σ'. This is functorial, so the bundle is a Regge-holonomy G₂-bundle with holonomy in SO(4) ⊂ G₂.
2. **The canonical transition reverses orientation.** The canonical simplicial transition across F fixes the vertices of F and sends the opposite vertex to the opposite vertex. Its linear part is the reflection in aff(F), with det −1. Exact control: the equilateral 4-simplex conv(e₀…e₄) in Q⁵ has its neighbour across F at v′ = (−1, ½, ½, ½, ½), and det = −1 (`t861D`).
3. **Consequence.** The canonical transition maps E_ε to E_{−ε} and is *not* an S_sol transport. The Session 29 no-go 848.G, which concerns canonical-transition monodromy, therefore does not apply to the S_sol bundle with Regge transport. They are different, natively defined transports.
4. **Hinge holonomy.** The Regge holonomy around a hinge triangle is a rotation by the deficit angle δ in the normal 2-plane P. It acts on V with eigenvalues e^{±iδ}, 1, 1, and on Λ²₊ as a rotation by δ about the self-dual part of P.
   - Its trace on Im O is (1 + 2cos δ) + (2 + 2cos δ) = 3 + 4cos δ.
   - The colour-centre class C₂ needs trace −2, i.e. cos δ = −5/4, which is impossible. So **Regge holonomy is never of class C₂.**
   - For δ = 2π/3 the class is C₄ (trace 1).

   Hence the Z₃ colour-centre holonomy of A_hol is not produced by geometry, consistent with 848.
5. **Refinement.** Under Pachner moves and subdivision, the bundle *class* is that of the oriented PL tangent bundle and is invariant (PL = DIFF in dimension 4 for the relevant classes). The *connection* (the deficit angles) is not invariant. The construction is natural with respect to orientation-preserving simplicial isometries and is not natural with respect to reflections (861.C).

### Theorem 861.G (fibre construction resolves the T835/T849 fibre-selection question for the O factor) — PROVED
Let F(A) = "A admits an SO(V)-equivariant identification with a unital composition structure on an SO(V)-module R ⊕ M ⊕ V′ built from (V, g, or)". Then:

| Algebra | F(A) | Reason |
|---|---|---|
| O | true | 861.A/B |
| H | true, via R ⊕ Λ²_ε (V′ = 0) | sub-case of 861.A/B |
| C⊗H⊗O | false | has zero divisors, so it is not a composition algebra |
| Dixon algebra (C⊗H⊗O) ⋊ Z₂ | false | not a composition algebra |

F is defined on the native data. It is invariant under SO(V) and under isomorphism, and it involves no arbitrary sign or coefficient. Scaling λ does not degenerate it, since all λ > 0 give isomorphic algebras.

**Verdict.** The O factor and its quaternion subalgebra H_ε = R ⊕ Λ²_ε are *constructed*, not selected. The C and the separate H factor of C⊗H⊗O are not produced by F; see T865. This is a fibre-sensitive mechanism, unlike the fibre-blind χ (T835/T849, still NO_GO for χ-type functionals).

---

## T862 — SU(3)_n, its global form and u ↦ −u — PROVED

Take a unit u ∈ V ⊂ Im E_ε (Java uses n = e₀+e₁+e₂ ∈ V, rescaled; Python uses u = ℓ).

1. **The stabiliser is su(3).** stab_{Der}(u) has dimension 8 and is perfect ([s, s] = s), with negative-definite Killing form. A compact simple Lie algebra of dimension 8 acting faithfully on the 6-dimensional W = (span(1, u))^⊥ is su(3). (Java row 1 cols 0–2; Python `dim_stab = 8`.)
2. **The complex structure.** W is a complex 3-dimensional space under J = L_u|_W, and stab acts as the standard 3, with W ⊗ C = 3 ⊕ 3̄. The stab-commutant in End_R(W) is C = span(1, J), of dimension 2 (Java row 1 col 5).
3. **Global group: SU(3), not PSU(3).**
   - Stab_{G₂}(u) is connected. G₂ is connected and simply connected, and G₂/Stab(u) = S⁶ is simply connected, so the long exact homotopy sequence gives π₀(Stab) = 0.
   - Being connected with Lie algebra su(3), Stab acts faithfully on W ≅ C³ inside U(3) and equals SU(3).
   - The order-3 central element g, with g = 1 on span(1, u) and (g² + g + 1)P_W = 0, g ≠ 1, is checked exactly: it commutes with stab and acts as ωI on W (Java row 1 cols 3–4). The Z₃ centre therefore acts faithfully on W, which rules out PSU(3).
4. **u ↦ −u.** The π-rotation τ ∈ SO(V) with τu = −u (a rotation by π in a 2-plane containing u) is an automorphism of E_ε that normalises stab and is J-antilinear (τJτ⁻¹ = −J on W; Java row 1 cols 6–7). It exchanges 3 ↔ 3̄. So N_{G₂}(SU(3)_u) = SU(3) ⋊ Z₂, and the oriented fold address (n, ε) determines the *complex* structure, while the unoriented line [n] determines only SU(3) ⋊ Z₂.

Triality: the 3 ⊕ 3̄ ⊕ 1 ⊕ 1 decomposition of O ⊗ C has the centre Z₃ acting by (ω, ω̄, 1, 1). There is no Z₃ acting on generations; this is the colour-centre triality only.

---

## T863 — P4: all graded lifts to the actual Dixon product (Two-Tier ONLY)

The product is the actual RationalDixonZ2 product: (a + bU)(c + dU) = (ac + bα(d)) + (ad + bα(c))U, with A = C⊗H⊗O. It is nonassociative and is *not* replaced by any associative surrogate.

### Theorem 863.A (form of graded derivation lifts) — PROVED
Let X be a derivation of the Dixon algebra preserving A and AU, with X|_A = 1⊗1⊗M for an arbitrary real 8×8 matrix M acting on the octonion index. Then:
1. X(bU) = (Mb + bz)U for a unique z ∈ A;
2. [M, α](c) = [z, α(c)] for all c ∈ A.

*Proof.*
1. Since aU = a(1U), we get X(aU) = X(a)(1U) + aX(1U). Writing X(1U) = zU gives (1).
2. Apply X to (1U)c = α(c)U and expand both sides with the Dixon product. This gives Mα(c) + α(c)z = zα(c) + α(Mc), which is (2). ∎

### Theorem 863.B (classification) — PROVED (complete exact linear classification at the stated scope)
The solutions (M, z) of all 16384 basis-pair derivation equations on the actual Dixon table form a 6-dimensional space, with z = 0 and M ranging exactly over so(4)_α. Here so(4)_α is the derivations of O commuting with α (the stabiliser of the quaternion subalgebra H ⊂ O as a set).

*Method.* The equations are linear in the 128 unknowns (64 for M, 64 for z). The rows are selected by a mod-p rank test, and the exact rational nullspace of the selected rows is computed. Every nullspace vector is then **verified on all 16384 basis pairs** (Java row 1 col 2; Python `verified_all_pairs`). Independence mod p implies independence over Q, so the nullspace is exact and complete. Further checks:
- every liftable M is an octonion derivation (col 4) and commutes with α (col 3);
- the z-rank is 0 (col 1);
- the space has dimension 6 (col 0).

### Corollary 863.C (colour cannot be realised by graded Dixon derivations) — PROVED

| u′ type | Example | dim(su(3)_{u′} ∩ liftable) | Liftable part |
|---|---|---|---|
| α-even | (1,1,1,0,0,0,0) | 4 | u(2) |
| α-odd | (0,0,0,1,1,1,0) | 3 | so(3) |
| mixed | (1,0,0,1,0,0,1) | 1 | — |

(Java row 1 col 6; Python independent.) **So no full su(3)_{u′} is ever realised by graded Dixon derivations, for any u′.**

### Theorem 863.D (group lifts) — EXACT_FINITE (for the tested order-3 elements); the necessity part PROVED
Consider a graded lift Φ(a) = 1⊗1⊗g, Φ(bU) = (φ′(b))U of the order-3 colour-centre element g of SU(3)_{u′}.
- **Necessity (PROVED).** The lift forces φ′(b) = g(b)w with w = φ′(1). The relation (1U)c = α(c)U then gives g(α(c))w = wα(g(c)).
- **α-even u′ (EXACT_FINITE).** Exactly a 2-dimensional w-space solves all 8192 mixed (even × odd) basis-pair equations, and it lies in the centre C. w = 1 gives a full Dixon automorphism, checked on all 16384 pairs.
- **α-odd and mixed u′ (EXACT_FINITE).** No w ≠ 0 exists.

(Java row 0; Python `t863_even` / `t863_odd`, with a different random pair sample.)

### Theorem 863.E (the P1 geometry forces the obstruction for every graded lift) — PROVED_UNDER_ASSUMPTIONS (assumption: the Two-Tier grading α is geometric, i.e. commutes with the S_sol SO(V) action)
1. **SO(V) = SO(4)_α.** A natural SO(V)-transition on the Dixon fibre must be a graded automorphism. Its O-part then commutes with α (863.B), so so(V) ⊂ so(4)_α. Both are 6-dimensional, hence so(V) = so(4)_α = C_{Der O}(α). With S29's α = σ_V = −1_V, the α-odd half Hℓ is V.
2. **The fold address is α-odd.** n ∈ V is α-odd for **every** graded lift, not only the previously tested block-diagonal lift. This upgrades T837/T852 from a statement about the tested lift to all graded derivation lifts.
3. **Consequence.** By 863.C, colour su(3)_n is realised only as so(3)_n.
4. **Not closed.** A module-level colour action, i.e. a Dixon bimodule action not through algebra derivations or automorphisms, is **OPEN**. This is the remaining P4 escape route, and it needs a classification of Dixon bimodules beyond the regular one (cf. Tasks 066–077 for scoped bimodule results).

---

## T864 — global octonion bundle and SU(3) reduction

### Theorem 864.A — PROVED
Let K be a closed combinatorial (PL) 4-manifold used as a CDT slice.
1. **Existence of S_sol.** A global E_ε(TK) exists iff K is orientable (w₁ = 0). The choices of S_sol correspond to the choices of orientation.
2. **Global SU(3)_n reduction.** This is the choice of a unit section n of TK (oriented fold address), and it exists iff χ(K) = 0. This is Hopf's theorem for the smoothing; in dimension 4 PL = DIFF, so the PL tangent bundle and the smooth one agree.
3. **Line fields.** An unoriented line field [n] also requires χ = 0 (Markus). Its oriented lift exists iff w₁(L) = 0. Otherwise the global structure group is SU(3) ⋊ Z₂ (T862.4), the colour complex structure is defined only up to conjugation, and 3 ↔ 3̄ is twisted.
4. **Characteristic class.** With a fold, TK = L ⊕ L^⊥ with L trivial. The colour bundle W = L^⊥ ⊕ Λ²_ε ≅ L^⊥ ⊗ C (ι_n identifies Λ²_ε with L^⊥) has c₂(W) = −p₁(L^⊥) = −p₁(K) = −3σ(K).
5. **Scope.** On pseudomanifolds (singular links) V is not defined at singular points, and S_sol breaks there. These points are fold defects. On S⁴-type slices (χ = 2) any fold field has defects of total index 2.

The topological classes are Pachner-invariant. The connection is not (861.F.5).

---

## T865 — native C and the second quaternion factor (DA/O)

### Theorem 865.A — PROVED
Λ²_{−ε}V, with the same reversed-composition product, is a quaternion algebra H_{−ε} commuting with H_ε (both acting on V). Moreover {1, Ω⁺_a, Ω⁻_b, Ω⁺_aΩ⁻_b} span End(V), which is 16-dimensional (Python `span_End_V = 16`). So End(V) ≅ H₊ ⊗ H₋^{op}.

H₋ is **not** realised by octonion multiplication: the span of the left multiplications L_x of E_ε restricted to V meets H₋ in 0 (Java row 2 cols 0–3).

### Theorem 865.B — PROVED
Cl⁰(V) = H₊ ⊕ H₋. The volume element ω₄ satisfies ω₄² = +1 and is central in Cl⁰(V), and P_± = (1 ± ω₄)/2 project onto the self-dual and anti-self-dual halves (Python `t865`). So ω₄ is a **native chirality grading** on Cl⁰(V).

### Proposition 865.C (native C) — PROVED (algebra); the identification is convention-dependent
For the bulk V ⊕ R·t with signature (+,+,+,+,−) and the convention v² = +g(v, v), the volume element ω₅ of Cl(4,1) is central with ω₅² = −1. So Z(Cl(4,1)) ≅ C is a native complex unit. With the opposite convention v² = −g the result is ω₅² = +1 and Z = R ⊕ R.

**Conclusion.** The native candidate carrier is C ⊗ H₋ ⊗ E_ε(V). It is built from three different native objects: the bulk volume element, Λ²₋ and the soldered octonions. Identifying it with the DA/O carrier C⊗H⊗O, where H is the *separate* H factor, is **PROVED_UNDER_ASSUMPTIONS**. The algebra isomorphisms exist, but their identification with the DA/O tensor factors and the module structure is an assumption.

**Do not confuse the two quaternion algebras.** The internal H_ε = R ⊕ Λ²_ε ⊂ O is *not* the separate H factor. The separate factor is H₋ (865.A).

**Unchanged from earlier sessions:** J (T778, full-carrier result), Γ = ω_R ⊗ L_u, the order-zero and first-order conditions (the T789.5 lemma) and the colour-singlet axiom T780. Their re-derivation on C ⊗ H₋ ⊗ E_ε is OPEN. The candidate ω_R = ω₄ is new (865.B). The full-carrier Java gap of T789.5 is unchanged (NOT_IMPLEMENTED).

---

## T866 — weak su(2): obstruction on O and the missing structure

### Theorem 866.A — PROVED
The commutant of colour su(3)_n in End_R(O) is gl(2,R) ⊕ C, of dimension 6:
- gl(2,R) acts on the trivial isotypic part span(1, n);
- C acts on W.

Its derived Lie algebra is sl(2,R), which is noncompact. Adding L_n gives a commutant of dimension 4, whose skew (compact) part is 2-dimensional and abelian (Java row 2 cols 4–7 and row 3 cols 0–1; Python `commutant 6/4`). **So no compact su(2) on O commutes with colour.** Also, the so₋ ⊂ so(V) derivations have centraliser 0 with stab(n): the geometric so₋ does not commute with colour. A weak su(2) must therefore act on a factor other than O, such as H₋ of T865.

### Lemma 866.B (vector-likeness) — PROVED
Suppose a unital simple algebra B (for example H₋) acts on a carrier and commutes with a grading Γ. Then each nonzero Γ-eigenspace is a faithful B-module. Hence su(2) ⊂ B acts nontrivially on both chiralities, and the representation is vector-like.

A chiral weak action, with left doublets and right singlets, therefore requires the represented algebra to contain the chiral projector. It must have the form B ⊕ C (as in A_F = C ⊕ H ⊕ M₃(C)), not B alone.

**Minimal missing structure:** a native reason for the action of H₋ to be restricted to P₊ (ω₄-chirality, or a Γ built from ω₄). OPEN.

---

## T867 — hypercharge and global group

### Theorem 867.A — PROVED
On O, the compact colour-commuting u(1)s are spanned by J₁ = L_uP₁ (span(1, u)) and J₂ = L_uP_W.

The unimodular combination (total complex trace 0) has charges (singlet, triplet) = (−3, 1). This is the B − L ray (lepton −1, quark 1/3, up to normalisation); see Java row 3 (traces −6, −18 for n′ = e₀+e₁+e₂, ratio −3) and Python (−2, −6).

A Majorana singlet bilinear has charge −6 and is forbidden unless this u(1) is broken.

### Status
- Physical hypercharge needs the weak T₃^R part, which requires T866. **OPEN.**
- Z₆ quotient: not re-derived (S21 scoped result unchanged).
- Anomaly cancellation for the B − L ray holds on a full SM generation with ν_R. This is a known algebraic fact, not re-derived here.

---

## T868 — chirality on the native carrier — OPEN (sharpened)

**On O alone:** every colour-commuting grading lies in gl(2,R) ⊕ C. Γ = L_u-type gradings are complex structures, not involutions. A grading involution commuting with colour acts as ±1 on W as a whole. So **O alone is vector-like for colour**: 3 and 3̄ have the same "chirality".

**On C ⊗ H₋ ⊗ O:** chirality must come from ω₄ or ω₅ (865.B/C).

**Missing:** exact matrices on the 128-dimensional carrier (NOT_IMPLEMENTED; the RationalMatrixSpectral dimension limit is unchanged).

## T869 — Higgs / Yukawa / Majorana — no new derivation
- T867 adds a Majorana prohibition under unbroken B − L.
- Y_C, the rank of the Higgs fluctuation and the uniqueness of the scalar sector remain as in S28/S29: supplied or OPEN.

---

## T870 — index: three generations NOT produced — PROVED

Let Σ be a closed spin 4-manifold with S_sol.
1. **Full fibre.** ind(D ⊗ (E_ε ⊗ C)) = ∫ch(E_C)Â = 8(−σ/8) + p₁(TΣ) + p₁(Λ²₊). Using p₁(Λ²₊) = p₁ + 2e (Hitchin), this is **5σ + 2χ**.
2. **With a global fold (χ = 0).**
   - The colour triplet W (c₁ = 0, c₂ = −3σ) has ind = 3(−σ/8) + 3σ = **21σ/8**.
   - The singlet line has ind = **−σ/8**.
3. **Never 3.** Rokhlin gives σ ∈ 16Z. So the triplet index lies in 42Z and the singlet index in 2Z: **never ±3**.
4. **Example.** K3 # 12(S¹ × S³) has σ = −16 and χ = 0, so the triplet index is −42 and the singlet index is 2. The same manifold without the fold, i.e. K3, gives 5σ + 2χ = −32.

(Python `t870`, `test_t870_index_never_three`.)

Neither the oriented-fold index ±1 (S28), the canonical monodromy Z_{d+1} nor the soldered index gives multiplicity 3. The **precise missing input** is a native rank-3 generation bundle, or a Z₃-equivariant index with a free Z₃ action. Neither is present. Defect contributions (fold defects, χ ≠ 0) give 2χ in the full fibre, which is even. **NO_GO** for three generations from the soldered Dirac index, at the scope of closed spin slices.

---

## Six paths

| Path | Status | New in Session 30 | Supplied assumptions | Next |
|---|---|---|---|---|
| **P1 CDT+DA/O** | OPEN (largest progress) | S_sol DERIVED (861.A–E); simplicial version with Regge transport (861.F); SU(3) global (862); bundle/reduction iff χ=0 (864); native H₋, ω₄, C (865); weak obstruction on O (866.A) + chirality lemma (866.B); B−L ray (867); index NO_GO for 3 (870) | orientation, time normal (native in CDT); fold field (χ=0); C/H₋ identification; chiral projector; Y_C; generations | chiral weak action on C⊗H₋⊗E_ε |
| **P2 CST+DA/O** | OPEN | S_sol needs (g, or, normal) on a 4-dim spatial slice. Causal sets have a time orientation (normal) but no native Euclidean slice metric or slice orientation. Orientation reversal of a sprinkling is an order isomorphism, so **ε is not order-theoretic** (PROVED). | T826 decoration incl. slice frame | continuum-limit S_sol via the Myrheim–Meyer/Benincasa–Dowker reconstruction (OPEN) |
| **P3 CFS+DA/O** | OPEN | A spin space of signature (2,2) with fundamental symmetry: S(U(2)×U(2)) ⊃ Spin(4) and V = real form of S₊⊗S₋, so S_sol follows from 861.B (PROVED_UNDER_ASSUMPTIONS: signature (2,2) and fundamental symmetry supplied). The time normal is the fundamental symmetry. | fundamental symmetry; signature | derive the fundamental symmetry from minimisers |
| **P4 CDT+Two-Tier** | OPEN | 863.A–E: all graded derivation lifts = so(4)_α; colour never fully liftable; P1 geometry forces α-odd for every graded lift | α geometric | module-level colour (bimodules) |
| **P5 CST+Two-Tier** | OPEN | 863 is algebraic and transfers to any foundation that supplies S_sol; CST does not supply ε (P2), so both the obstruction and the missing data transfer | as P2 + P4 | — |
| **P6 CFS+Two-Tier** | OPEN | the P3 route to S_sol does not change the Dixon product, so the 863 obstruction applies under the same α-geometric assumption | as P3 + P4 | — |

## Directed swaps (S_sol transport column)

Foundation layer (six directions):

| Task | Map | Session 30 result |
|---|---|---|
| T795 CDT→CST | forgetful to the vertex causal order | Not full. The time normal survives; the slice metric does not. **ε is lost**: a slice reflection is an order isomorphism (PROVED). |
| T796 CST→CDT | unrestricted NO_GO | No S_sol produced (no slice); graded reconstruction OPEN |
| T797 CST→CFS | conditional, on isomorphisms | S_sol needs a (2,2) fundamental symmetry, not present in CST data |
| T798 CFS→CST | NO_GO | S_sol data in CFS (if any) are not order data |
| T799 CDT→CFS | conditional fibre measure | E_ε(TΣ) defines a CFS spin space of signature (2,2) per point (S⁺⊗S⁻ ≅ V⊗C) — PROVED_UNDER_ASSUMPTIONS; composition with P3 is consistent |
| T800 CFS→CDT | NO_GO | unchanged |

Construction layer (sixteen directions):

| Task | Map | Session 30 result |
|---|---|---|
| T801 GFT→EPRL | Euclidean EPRL bivectors B = B₊ + B₋ ∈ Λ²₊ ⊕ Λ²₋ with simplicity normal N ∈ V | Semiclassical boundary data carry (Λ²₊, V) = the S_sol fibre locally. CONDITIONAL (Euclidean, large-j). Lorentzian SL(2,C): none (848.B). |
| T802 EPRL→GFT | spin labels (j₊, j₋) | Forgets n and the orientation within the SO(V) orbit: **fold address not transported** (labels are SO(V)-invariant) |
| T803 TGFT-RG→AS | coarse-graining | S_sol survives only as SO(4) symmetry of the theory space; fold address forgotten |
| T804 AS→TGFT-RG | — | An AS continuum metric with a foliation gives S_sol by 861.E (conditional on the foliation); the inverse map is non-unique |
| T805 TGFT-RG→TN | — | Balanced coloured complexes: canonical monodromy trivial (848.G carried); the **Regge** S_sol connection is extra geometric data |
| T806 TN→TGFT-RG | — | Forgets geometry; S_sol not recovered |
| T807 TN→HaPPY | — | HaPPY is 2D hyperbolic; there is no 4-dim V, so S_sol transports only as a logical label (not derived) |
| T808 HaPPY→TN | — | Forgets the code subspace |
| T809 EntGeom→CDT+TN | — | Entropies are reflection-invariant on reflection-symmetric states, so **ε is not recoverable from one slice** (scoped PROVED); time orientation across slices OPEN |
| T810 CDT+TN→EntGeom | — | Loses ε |
| T811 SSM→LGT/Overlap | — | **New:** the S_sol bundle with Regge transport gives *derived* link variables in SO(4) ⊂ G₂ (861.F). Colour field strength is restricted to so(4) ∩ su(3)_n = so(3)_n. Full SU(3) link freedom remains supplied. |
| T812 LGT/Overlap→SSM | — | G₂ field remains free data beyond SO(4) |
| T813 Geometry→Compactification | — | **NO_GO (new scope):** the S_sol fibre is a tangent-type algebra bundle, not an internal space, so compactification cannot produce it |
| T814 Compactification→Geometry | — | NO_GO unique reconstruction (unchanged) |
| T815 Endpoint→Geometry | — | Finite spectral triple supplies D_F; S_sol supplies the algebra bundle only |
| T816 Geometry→Endpoint | — | S_sol does not produce a finite Dirac D_F; endpoint data supplied |

Excluded: the oscillating-crystallisation swap (not investigated).

**Composition.**
- (foundation swap) ∘ (construction swap) commutes on S_sol data only when both maps preserve (g, or, normal).
- It **fails** whenever T795, T802, T809 or T810 is involved, because these forget ε and the inverse choice of ε is not determined.
- T799 ∘ T801 (Euclidean EPRL → CFS) commutes under the assumptions of both: both carry (Λ²₊, V).
- T811 ∘ T795 is undefined: CST has no Regge transport.

## Crystallography (T871–T875; under 8% effort)

| Task | Result | Classification |
|---|---|---|
| T871 | No groupoid or aperiodic refinement was performed this session | OPEN |
| T872 | A point group P ⊂ SO(3) ⊂ SO(V) (fixing the fold axis) cannot produce a continuous group, but its colour centraliser is exactly dim(R³)^P + dim(Sym²₀R³)^P (proved: W ≅ R³⊗C as SO(3)_n-module, su(3) = so(3) ⊕ Sym²₀). Values: 1: 8; 2: 4; 222, 4, 3, 6: 2; 422, 32, 622: 1; 23, 432: 0. **The fold orientation ε is preserved iff the class is proper (Sohncke)**; improper elements reverse n and cut the centraliser to at most so(3) (−1: 3; mmm: 0). | directly used (P1 fold-orientation selection), conditionally |
| T873 | Regge/disclination holonomy is never C₂ (861.F.4), so defects do not supply protected Z₃ colour-centre holonomy; δ = 2π/3 disclinations give C₄ | finite diagnostic + NO_GO |
| T874 | Bridge implemented in the soldered operation (row 4), checked on all 20 orthonormal-basis classes and, by character formula, on all 32 | reusable tool, TESTED |
| T875 | Audit of the above | — |

## DA/O versus Two-Tier on the same CDT substrate

| Item | DA/O (P1) | Two-Tier (P4) | Source |
|---|---|---|---|
| fibre | E_ε(V) ≅ O derived; C, H₋ native candidates | (C⊗H⊗O) ⋊ Z₂, nonassociative Dixon product | 861, 865; RationalDixonZ2 |
| automorphisms/derivations | Der = g₂ (14); SO(V) = SO(4) ⊂ G₂ maximal-rank normaliser | graded derivations on O-index = so(4)_α (6) | 861.C, 863.B |
| colour | SU(3)_n global, 3 ⊕ 3̄ | only so(3)_n (α-odd) via graded lifts | 862, 863.C/E |
| weak | no compact su(2) on O; needs H₋ + projector | not reached | 866 |
| u(1) | B−L ray (−3, 1) | not reached | 867 |
| chirality | O vector-like; ω₄ candidate | — | 865.B, 868 |
| Higgs/Yukawa/Majorana | Majorana forbidden under B−L; rest OPEN | OPEN | 867, 869 |
| generations | index ∈ 42Z/2Z, never 3 | — | 870 |
| obstructions | chiral projector; generations | α-odd colour (all graded lifts) | — |

## Dependency graph (summary; full graph in TASK861_PLUS_PROOF_DEPENDENCIES.json)
- **Native inputs:** CDT slice (simplicial 4-manifold), foliation normal, orientation, fold field.
- **Native ⇒ 861.A/B ⇒ S_sol (derived)** ⇒ 862 SU(3)_n ⇒ 867 B−L.
- 861.F ⇒ T811 link variables; 864 ⇒ global existence ⇔ (w₁ = 0, χ = 0).
- 865 ⇒ H₋, ω₄, ω₅ ⇒ (assumption: identification with DA/O C, H) ⇒ 866.B ⇒ missing chiral projector (OPEN).
- 863 (algebraic) + α-geometric (assumption) ⇒ P4 colour NO_GO for graded lifts; module-level OPEN.
- 870 ⇒ NO_GO for 3 generations from the soldered index.

## Honest progress estimate (mathematical; not from operation counts)
These are judgements of the fraction of required SM algebraic structures established from CCDR inputs at full scope. Conditional results count half; no-go results count 0 toward the SM derivation.

| Area | Estimate |
|---|---|
| P1 | about 25% (O fibre, colour SU(3) with global form, complex structure, B−L ray derived; weak, chirality, hypercharge, Higgs, generations missing) |
| P4 | about 8% (colour blocked for graded lifts) |
| P2 | 5% |
| P3 | 10% |
| P5 | 3% |
| P6 | 5% |
| foundation swaps | about 35% characterised (mostly no-go/forgetful) |
| construction swaps | about 30% characterised |
| common algebraic derivation | about 20% |

- **Software:** 2 new operations, IMPLEMENTED + TESTED + INDEPENDENTLY_VERIFIED.
- **SM gates:** 0/36.
