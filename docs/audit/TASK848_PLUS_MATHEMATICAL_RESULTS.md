# Session 29 — T848 onward: mathematical results

> **Dated note (Session 30, 2026-12-10):** this Session 29 output is committed as `b7f906fc74cc8f5aee36ec754df45a9be3bbfe6f` (parent fa9ab29, placeholder identity); the "uncommitted patch" wording is historical and the verification was local, not CI. The S_sol axiom of 848.H is now DERIVED from native CDT data (Session 30, T861; `docs/audit/TASK861_PLUS_MATHEMATICAL_RESULTS.md`). 848.G concerns the canonical simplicial transition, which is a reflection; the S_sol bundle uses Regge transport (861.F).

**Input HEAD** `fa9ab29deb56befdaa261e142964fb0a15df3f40` (parent `f0cd6c05`), branch `ccdr-derivation-audit`, re-read live on 2026-12-09 and unchanged. **Output:** an uncommitted working-tree patch against fa9ab29. No commit and no push.
**The Standard Model is not derived. 0/36 N1–N6 gates PASS.** ν = 0.00508 ± 0.0012 is unchanged. CFS ≠ CFT. DA/O and Two-Tier stay separate, the Dixon product stays the actual nonassociative product, and the excluded oscillating-crystallisation swap stays excluded.

Mathematical status labels (PROVED, PROVED_UNDER_ASSUMPTIONS, EXACT_FINITE, NUMERICAL, CONJECTURE, OPEN, REFUTED, NO_GO) are kept separate from implementation labels (IMPLEMENTED, TESTED, INDEPENDENTLY_VERIFIED, NOT_IMPLEMENTED).

---

## 0. Provenance correction for Session 28 (dated 2026-12-09)

`SESSION28_REPORT_Tasks826_PLUS.md` and `TASK826_PLUS_MATHEMATICAL_RESULTS.md` describe Session 28 as an uncommitted working-tree patch against `f0cd6c0`. That is stale. Session 28's T790 repair, T789.5 exact lemma, T826–T847 source, the four operations, the Java tests, the Python controls and the reports are all committed in `fa9ab29deb56befdaa261e142964fb0a15df3f40`:

- parent `f0cd6c05`;
- author and committer `Your Name <you@example.com>` (a placeholder identity);
- unsigned;
- message `upd`;
- 35 files, +4801/−568.

The verification counts in the Session 28 report are its local working-tree run (1710 Maven tests, 221 suites, 370 Python tests, 2444 operations, 86 builders, 2937 concepts). They are not a GitHub Actions run on fa9ab29.

Session 29 re-ran the baseline on a pristine clone of fa9ab29 (see §12). Session 28 was not reapplied, and no T826–T847 operation was duplicated. Additive dated notes were placed in both Session 28 documents.

---

## 1. T848 — derive or refute A_hol : 𝒫 → Aut(O) = G₂

### 1.1 Definitions

- **𝒞_D = (K, 𝒫, ε, 𝒜)** is the T831 crystal object.
- **Two versions of the patch groupoid.**
  - 𝒫_slice has the slice-preserving simplicial isomorphisms of patches.
  - 𝒫_can has every simplicial isomorphism, including the canonical transition across each shared facet (the unique simplicial isomorphism fixing the facet).
- **Vertex groups.** A (4,1) simplex has vertex group S₄, acting on the base vertices with the apex fixed. A (3,2) simplex has S₃×S₂. Restricting to orientation-preserving maps gives A₄ and (S₃×S₂)⁺ ≅ S₃.
- **A_hol** is a functor ρ : 𝒫 → G₂ acting on the octonion fibre. Its holonomy along a closed path is ρ of the composite simplicial map.
- **Order-3 classes in G₂** (Lemma 848.0, standard, exact witnesses). There are exactly two nontrivial conjugacy classes, distinguished by the trace on O:
  - **C₂:** tr_O = −1, Fix_O = 2, centraliser SU(3)_u. g_u acts as ω on W = u^⊥ ∩ Im O.
  - **C₄:** tr_O = 2, Fix_O = 4, centraliser U(2), of dimension 4 with a 1-dimensional centre.

  In the operation, the trace is the class code.

### 1.2 Theorems

**Theorem 848.A (frame-free triviality; PROVED).** Let F be any rule that assigns to each crystal object a functor ρ : 𝒫 → Aut(O) and is natural under isomorphisms of crystal objects, including fibrewise octonion automorphisms. Then ρ ≡ 1.

*Proof.* A constant φ ∈ G₂, applied in every fibre, is an automorphism of 𝒞_D that is the identity on (K, 𝒫, ε). Naturality therefore gives ρ = φρφ⁻¹ for all φ ∈ G₂, so ρ(γ) ∈ Z(G₂) = 1.

*Exact check:* the commutant of Der O on Q⁸ is 2-dimensional (scalars on R·1 and on Im O). Of the four maps ±P₁ ± P_Im, only the identity is an automorphism.

*Contrast for the full fibres:*
- C-conjugation κ on C⊗H⊗O is an automorphism.
- The grading automorphism γ : a + bU ↦ a − bU is an automorphism of the actual Dixon algebra (exact sign check on the 128×128 table).
- κ, γ and κγ commute with the factor automorphisms, so natural Z₂-valued couplings ε ↦ κ^ε or γ^ε through the T833 orientation cocycle exist.
- They act trivially on O and reduce no gauge algebra.

**Theorem 848.B (noncompact local groups; PROVED, standard).** There is no nontrivial continuous homomorphism from SO⁺(3,1), SL(2,C) or SU(n,n) (n ≥ 1) into G₂.

*Proof.* A connected simple noncompact Lie group has no nontrivial finite-dimensional unitary (here orthogonal, G₂ ⊂ SO(7)) representation.

*Consequence:* Lorentzian boost and deficit data couple trivially. Only compact subgroups (the spatial SO(3) fixing the timelike normal, or a maximal compact subgroup of U(n,n) after a choice of splitting) can map nontrivially.

**Theorem 848.C (tensorial no-go; PROVED).** If ρ restricted to a local rotation group is the restriction of a continuous homomorphism SO(3) → G₂ (that is, any construction built functorially from tensors of the spatial tangent space), then a rotation by 2π/3 is never sent to C₂.

*Proof.* Write R⁷ = Im O = ⊕ spin j_k, with integer j_k and Σ(2j_k + 1) = 7. A rotation by 2π/3 fixes the weight vectors with m ≡ 0 (mod 3). So dim Fix_{Im O} = Σ_k (2⌊j_k/3⌋ + 1) ≥ the number of components. C₂ needs dim Fix_{Im O} = 1. That forces a single component with j = 3, whose fixed dimension is 3. Contradiction.

*Exact instance:* the slice rotations A₄ ⊂ SO(3)_diag, acting through the SO(4) ⊂ G₂ pair map (p, p) with p in the binary tetrahedral group, give:
- 3-cycle with Fix_O = 4, trace 2 (class C₄);
- centraliser of the 3-cycle 4 (u(2));
- centraliser of the A₄ image 0.

**Proposition 848.D (spinorial route; PROVED_UNDER_ASSUMPTIONS spin structure).** Among homomorphisms SU(2) → G₂, an order-3 element reaches C₂ only for the 4 ⊕ 3 type, namely Sp(1)_p : (a, b) ↦ (p a p̄, b p̄). Its centraliser is Sp(1)_q, of dimension 3.

The weight count is the 848.C argument with half-integer spins:
- spin ½ ⊕ spin 1 gives Fix = 0 + 1;
- every other decomposition gives Fix ≥ 3.

*Exact instance:* the binary tetrahedral group 2T through (p, 1):
- |image| = 24, and −1 acts nontrivially;
- order-3 element in C₂ with centraliser 8;
- centraliser of the whole image 3.

This route needs a spin lift of the frame transitions, which is T827 and still OPEN.

**Theorem 848.E (Z₃-centre lemma; PROVED).** For any group Γ and homomorphism ρ : Γ → G₂ with ρ(c) = g_u ∈ C₂, the following are equivalent:
- c_{g₂}(ρ(Γ)) = su(3)_u;
- ρ(Γ) = ⟨g_u⟩ ≅ Z₃;
- ρ factors through a surjection Γ ↠ Z₃ that sends c to a generator.

*Proof.* The centraliser of ρ(Γ) contains su(3)_u if and only if ρ(Γ) ⊂ C_{G₂}(SU(3)_u). Take x in that centraliser:
- x preserves Fix(SU(3)_u) = span(1, u);
- on W it commutes with the irreducible complex-type SU(3)-action, so x|_W = a + bL_u;
- being an automorphism that commutes with SU(3)_u, x is a power of g_u.

Hence C_{G₂}(SU(3)_u) = Z(SU(3)_u) = ⟨g_u⟩.

**Lemma 848.E′ (inversion breaks su(3) to so(3); PROVED).** If τ ∈ G₂ satisfies τ g_u τ⁻¹ = g_u⁻¹, then:
- τu = −u;
- Ad τ acts on su(3)_u as an antilinear (outer) automorphism;
- dim c(g_u) ∩ c(τ) ≤ 3, with equality and a non-abelian so(3) when τ² = 1.

*Proof.*
- τ Fix(g_u) = Fix(g_u⁻¹) = span(1, u), so τu = ±u.
- By naturality, g_{τu} = τ g_u τ⁻¹ = g_u⁻¹ = g_{−u} ≠ g_u, so τu = −u.
- Then τ L_u = −L_u τ on W, so τ|_W is antilinear.
- For τ² = 1 it is a real structure, and the commuting part of su(3) is so(3).

*Exact (3,2)-patch instance:* τ = (n, n) with n = j − k satisfies τ² = 1, τgτ = g⁻¹ and τu′ = −u′. The image ⟨g, τ⟩ ≅ S₃ has centraliser of dimension 3, which is non-abelian and lies inside stab(u).

**Corollary 848.F (the local CDT groups and the Synthesis §21.2.1 S₅ chain; PROVED, NO_GO).** Take Γ ∈ {S₅, A₅, S₄, (S₃×S₂)⁺, 2O}. In every case a 3-cycle is conjugate to its inverse inside Γ, and |Γ^ab| ∈ {1, 2} (exact table in `tools/session29_controls.py`). So any ρ : Γ → G₂ with a C₂ 3-cycle has residual centraliser of dimension at most 3.

In particular, the Synthesis chain "CDT simplex → S₅ → representation theory → C⊗H⊗O" cannot produce su(3) as a holonomy centraliser.

For Γ ∈ {A₄, 2T} (the orientation-preserving apex group and its spin lift):
- Γ^ab = Z₃;
- su(3)_u survives exactly for the abelianisation coupling A₄ ↠ Z₃ ≅ ⟨g_u^{±1}⟩;
- exact: |image| 3, centraliser 8, equal to stab(u) as subspaces, for both orientations s = ±1.

Under functoriality over face extensions, a 3-cycle shared by a (4,1) simplex and a (3,2) simplex is inverted inside the (3,2) simplex by the even element (ab)(de). By 848.E′ the residual algebra is then at most so(3).

**Theorem 848.G (canonical monodromy; PROVED, with EXACT_FINITE instances).** Let K be a finite combinatorial d-manifold or pseudomanifold with connected dual graph, σ₀ a top simplex, and M ≤ Sym(V(σ₀)) the group of holonomies of canonical transitions along closed dual paths.

1. *Hinges.* Around an interior (d−2)-face h with coordination n_h, the holonomy fixes the vertices of h. It is the transposition of the two complementary vertices if n_h is odd and the identity if n_h is even. So hinge holonomies have order at most 2, and **no hinge (defect) holonomy has order 3**.
   - *Proof:* track the ordered complementary pair (v₁, v₂). After k steps it is (v_{k+2}, v_{k+1}) for odd k and (v_{k+1}, v_{k+2}) for even k, and n_h steps close the cycle.
2. *Generation.* M is generated by the conjugates of hinge holonomies together with the images of generators of π₁(K), because π₁ of the dual 2-complex is π₁(K) for a combinatorial manifold. If π₁(K) = 1:
   - M is generated by transpositions, so it is a Young subgroup;
   - M^ab is an elementary abelian 2-group, so M has no Z₃ quotient;
   - by 848.E, no 𝒫_can-functorial coupling yields su(3)_u.
3. *Topological condition.* A coupling preserving su(3)_u kills the normal closure of the hinge holonomies, because transpositions map to the trivial element of Z₃. It therefore defines a nonzero class in Hom(π₁K, Z₃) = H¹(K; Z₃). **A necessary condition is H¹(K; Z₃) ≠ 0.**
4. *Balanced and periodic triangulations.*
   - M = 1 if and only if K has a proper (d+1)-colouring.
   - For the Kuhn/Freudenthal triangulation of the cubic torus (Z/L)^d, M = ⟨cyclic shift by L mod (d+1)⟩ ≤ Z_{d+1}.
   - *Proof:* colour c(x) = Σx_i mod (d+1) on the universal cover; canonical transitions preserve colours, and a translation by λ shifts colours by Σλ_i.
   - For d = 4, Z₅ has no Z₃ quotient, so su(3)_u is impossible for the whole 4-dimensional Kuhn family.
   - For d = 2 (the 1+1 geometry), Z₃ occurs exactly when 3 ∤ L.

*Exact instances* (`simplicial-canonical-monodromy-certificate`):

| complex | \|M\| | M^ab | hinge rule | notes |
|---|---|---|---|---|
| ∂Δ³ | 6 = S₃ | 2 | odd hinges 4 | χ 2 |
| ∂Δ⁴ | 24 | 2 | odd hinges 10 | χ 0 |
| ∂Δ⁵ (S⁴) | 120 | 2 | odd hinges 20 | χ 2 |
| octahedron | 1 | 1 | — | 3-colourable |
| ∂(5-cross-polytope) | 1 | 1 | — | balanced |
| Möbius 7-vertex torus | 3 | 3 | — | — |
| Kuhn T² L=3 | 1 | 1 | — | — |
| Kuhn T² L=4 | 3 | 3 | — | — |
| Kuhn T³ L=3 | 4 | 4 | — | — |
| Kuhn T⁴ L=3 | 5 | 5 | — | 1944 simplices, no element of order 3, χ 0 |

Every interior hinge satisfies the hinge rule.

**Theorem 848.H (fold-address soldering; PROVED_UNDER_ASSUMPTIONS S_sol).** Let V be the oriented Euclidean 4-dimensional spatial tangent space of the pre-fold (4+1)-dimensional bulk. CCDR v7.10 §3.7 supplies the fold address (n, ε): a fold co-vector n ∈ V and an orientation ε.

*Axiom S_sol (soldering):* Im O ≅ Λ²₊V ⊕ V, SO(V)-equivariantly, with SO(V) acting through a subgroup of G₂.

Then:
1. *Uniqueness.* S_sol is unique up to two positive scales and the choice Λ²₊ versus Λ²₋, which is an orientation of V.
   - so(4) = A₁ ⊕ Ã₁ embeds in g₂ uniquely up to conjugacy (Dynkin).
   - Im O = (3,1) ⊕ (2,2) as an SO(4)-module.
   - By Schur the commutant of SO(4) on O has dimension 3. Exact: 3.
2. *Selection.* The fold co-vector n is an imaginary octonion. Its stabiliser is SU(3)_n (exact: dim stab_{Der O}(e₄) = 8). The orientation ε fixes the complex structure ±L_n (exact: L_n = −L_{−n} ≠ L_{−n}). This recovers the T836 conclusion — su(3) with its sign fixed by orientation — **without a holonomy-coupling axiom and without any Z₃**.
3. *Residual spatial rotations.* The rotations about n, SO(3)_n = {(p, p)}, lie inside SU(3)_n as its real form. The part of su(3)_n commuting with them is 0 (exact for the A₄ slice group).
4. *Two meanings of "residual algebra".* If it means the stabiliser of parallel reduction data, the answer is su(3)_n. If it means the commutant of the soldered holonomy, the answer is 0 for any holonomy containing the slice rotations. These two must not be conflated.

This realises the source's assertion that "the identity of the folded direction" determines "residual C⊗H⊗O automorphism content". **S_sol is an added axiom; it is not in the source.**

### 1.3 T848.5 — outcome

| formulation | result | status |
|---|---|---|
| A_hol from (K, 𝒫, ε, 𝒜) by any natural (frame-free) construction | ρ ≡ 1 | **NO_GO** (848.A) |
| Lorentzian / CFS U(n,n) local groups | trivial | **NO_GO** (848.B) |
| tensorial (bosonic) frame transport into G₂ | 3-cycles land in C₄, never C₂; slice-group centraliser 0 | **NO_GO** for su(3)_u (848.C) |
| spinorial (spin lift) | C₂ reachable; faithful 2T leaves sp(1) | PROVED_UNDER_ASSUMPTIONS (spin structure), not su(3) (848.D) |
| S₅, A₅, S₄, (S₃×S₂)⁺ vertex groups; Synthesis S₅ chain | residual ≤ so(3) | **NO_GO** (848.F) |
| A₄ / 2T abelianisation | su(3)_u, sign from orientation | PROVED_UNDER_ASSUMPTIONS: orientation-restricted 𝒫, no (3,2) face-extension of the 3-cycle, C₂ embedding chosen (one of 3 classes of Hom(Z₃, G₂)/G₂) |
| canonical monodromy (𝒫_can) | hinges order ≤ 2; π₁ = 1 ⇒ impossible; necessary H¹(K;Z₃) ≠ 0; 4D Kuhn family impossible | **NO_GO** (simply connected / 4D cubic Kuhn) and PROVED condition (848.G) |
| fold-address soldering | su(3)_n with orientation, no Z₃ | **PROVED_UNDER_ASSUMPTIONS** (S_sol) (848.H) |

**Answer to the final directive.** Native CCDR crystallographic geometry does **not** induce a nontrivial 𝒫 → G₂ by itself: A_hol is not derivable (NO_GO).

The minimum missing assumption is one of the following:
- **(a)** S_sol, the soldering of Im O to Λ²₊V ⊕ V. It is unique up to scales and orientation, and it makes the fold address select su(3)_n.
- **(b)** A flat Z₃ datum ζ ∈ H¹(K; Z₃) \ {0} embedded in the C₂ class, with hinge holonomies trivialised. Under canonical monodromy this is impossible for simply connected K and for the 4D Kuhn family.

Route (a) is strictly weaker in content: it needs no Z₃ and no choice among Hom(Z₃, G₂) classes. It is the recommended replacement for A_hol.

---

## 2. T849 — fibre-sensitive compactification functional

**Theorem 849.A (GL-invariance forces constancy; PROVED).** Every continuous GL(n)-invariant function f on the space of n-dimensional algebra structures μ is constant.
- *Proof:* μ_λ = λ⁻¹μ lies in the orbit of μ and tends to 0, so f(μ) = f(0).

The same holds on unital structures: φ_t = 1 ⊕ t·Id on a complement of the unit gives a family μ_t ≅ μ tending to the trivial extension R ⊕ N with N² = 0, so f(μ) = f(R ⊕ N).
- *Exact:* A(O_t) = A(O)/t⁴, for example 21/256 at t = 2. O_t is unital with the same unit.

**Proposition 849.B (metric functionals; EXACT_FINITE).** In orthonormal monomial bases:

| fibre | associator density A | commutator density C |
|---|---|---|
| H | 0 | 3/2 |
| O | 21/16 | 21/8 |
| C⊗H⊗O | 21/16 | 69/32 |
| Dixon (128-dim realified) | 21/16 | 63/32 |

- **The associator density cannot separate O, C⊗H⊗O and Dixon.**
- +C selects Dixon among the three nonassociative fibres, and −C selects O. The selection flips with the sign of λ.

**Theorem 849.C (local-to-global underdetermination; PROVED).** Suppose the fibre bundle is locally trivial with typical fibre X. Then any local fibre term contributes N_cells·f(X), or χ(K)·f(X) for refinement-invariant alternating combinations. Selection is then the comparison of a freely chosen O(n)-invariant f across candidate fibres. By 849.A no canonical f exists, and by 849.B sign and weight choices change the winner.

So **χ_fibre is not derivable from the CCDR structure: NO_GO.** The T835 fibre-blindness stays.

**Proposition 849.D (PROVED_UNDER_ASSUMPTIONS S_sol).** Under S_sol, the 8-dimensional space R ⊕ Λ²₊V ⊕ V carries a positive-definite composition algebra structure compatible with SO(4) ⊂ G₂. By Hurwitz it is O, unique up to isomorphism. S_sol therefore selects the octonion factor's dimension and type. It selects neither the C⊗H factors nor the Dixon Z₂ doubling.

---

## 3. T850 — local algebra bundle from native data (PROVED_UNDER_ASSUMPTIONS S_sol)

- **Fibres:** O_x = R ⊕ Λ²₊T_xΣ ⊕ T_xΣ, where Σ is the pre-fold 4-dimensional spatial slice.
- **Transition maps:** frame transitions in SO(4) ⊂ G₂.
- **Product compatibility:** automatic, because the transitions are automorphisms.
- **Associator:** nonzero, with constant density 21/16.
- **Automorphism bundle:** G₂(Σ).

**Global SU(3)_n reduction.** This needs a nowhere-zero fold field n ∈ Γ(TΣ). For closed orientable Σ that requires e(TΣ) = 0, i.e. χ(Σ) = 0 by Poincaré–Hopf. An *oriented* u additionally needs the T833 cocycle in H¹(K; Z₂) to be trivial; otherwise one gets only the stabiliser of the line, SU(3) ⋊ Z₂.

- **Commutant of the soldered holonomy:** 0 for generic holonomy.
- **Global sections:** the parallel sections of the reduction data.
- **C⊗H factors:** not produced; they stay inputs.
- **Dixon:** not produced.
- **Refinement behaviour of the simplicial soldering:** OPEN.

---

## 4. T851 — geometry-induced complex and quaternionic structures

**PROVED_UNDER_ASSUMPTIONS (S_sol, or a C₂ holonomy).**
- **Complex structure.** u = εn/|n| gives the complex structure L_u on W. It is parallel wherever n is parallel. Exact: J′ = L_{u′}P_W satisfies J′² = −3P_W and [J′, g_u] = 0.
- **No parallel quaternionic structure (PROVED).** There is no antilinear X on W commuting with g_u (exact dimension 0). The linear commutant is gl(3, C), of dimension 18. The SU(3)_n commutant on W is C, so no quaternionic structure anticommuting with L_n is SU(3)_n-invariant.

This is consistent with T778: the global W_Q stays REFUTED, and no change of grading is made.

Under S_sol the T778 grading Γ = ω_R ⊗ L_u acquires a native u = εn.

The real structure J stays as in T778.

---

## 5. T852 — DA/O versus Two-Tier on the same geometry

| property | DA/O | Two-Tier |
|---|---|---|
| frame-free coupling | trivial, since Z(G₂) = 1 | central Z₂ couplings ε ↦ γ, ε ↦ κ (exact automorphisms); bundle twist, no reduction |
| S_sol selection | su(3)_n | the octonion factor gets su(3)_n, but under an α-compatible soldering α = (1,−1) = −1_V is central in SO(4) and **n is α-odd** (exact) |
| colour lift | n/a | α-odd ⇒ T837 obstruction forced (no block-diagonal Dixon lift; colour vector-like) |
| associator density | 21/16 | 21/16 (indistinguishable) |
| first order / real structure | T778–T783 unchanged | T789 / T789.5 unchanged (s, A_sm conditional) |

**Geometrically selected (under S_sol):**
- the octonion factor;
- u up to sign;
- α as the spatial point reflection −1_V.

**Imposed by the chosen algebra:**
- the C⊗H factors;
- the Dixon Z₂ doubling;
- the KO data.

---

## 6. T853–T856

- **T853 (common carrier): OPEN.**
  - Under S_sol, su(3)_n acts on the T778 carrier through the O factor.
  - su(2) from the H factor is not touched by S_sol: Λ²₊ ≅ Im H is the octonion's own quaternion subalgebra, not the separate H factor.
  - No new common-carrier representation is established beyond T778–T783.
- **T854 (charges): partial.**
  - Z(SU(3)_n) = Z₃ gives a native triality grading O = span(1,u) ⊕ W, with W carrying triality 1 (PROVED_UNDER_ASSUMPTIONS S_sol).
  - There is no u(1), because su(3)_n has trivial centre; T841 stands.
  - The charge lattice beyond triality, the anomalies and the hypercharge are OPEN.
- **T855 (Higgs/Yukawa).**
  - Hom_{SU(3)_n}(1, W) = 0 and End_{SU(3)_n}(W) = C, so singlet–triplet intertwiners vanish (PROVED at the octonion-factor scope).
  - Y_C and the Majorana term stay inputs.
- **T856 (generations): NO_GO** for multiplicity 3 from these mechanisms.
  - Canonical monodromy gives the cyclic colour shifts Z_{d+1}; the "3" for d = 2 is a holonomy order, not a multiplicity, and it is Z₅ in 4D.
  - The fold index is ±1 (T840).
  - The Q-dependent index remains T827 OPEN.

---

## 7. Six paths

- **P1 (CDT + DA/O):**
  - T848 A–H;
  - T849 NO_GO and 849.D;
  - T850/T851 under S_sol;
  - T827 spin-frame gluing still OPEN: canonical monodromy gives vertex-permutation gluing only.
  - **Status OPEN.** Recommended axiom: S_sol in place of A_hol.
- **P2 (CST + DA/O):**
  - A finite causal set whose order automorphisms fixing x are trivial has trivial vertex groups, so every 𝒫-functorial ρ is trivial (PROVED). CST also has no canonical simplicial transitions, so a CST A_hol is pure extra data (NO_GO for a native one).
  - S_sol transfers only with the T826 decoration 𝔇_x plus a Euclidean spatial 4-frame and a fold co-vector (PROVED_UNDER_ASSUMPTIONS).
  - **Status OPEN.**
- **P3 (CFS + DA/O):**
  - 848.B: SU(n,n) → G₂ is trivial, so natural maps go only through a maximal compact subgroup S(U(n)×U(n)) after choosing a fundamental symmetry (extra data).
  - Minimiser existence stays separate from structure.
  - CFS splitting is OPEN.
  - **Status OPEN.**
- **P4 (CDT + Two-Tier):**
  - The central couplings γ and κ are natural.
  - Under an α-compatible S_sol, α = −1_V and n is α-odd, so the T837 obstruction is forced.
  - s and A_sm are OPEN, and the product stays nonassociative.
  - **Status OPEN**, with a sharpened obstruction.
- **P5 (CST + Two-Tier):** P2 combined with P4. The decoration is needed, and the α-odd obstruction transfers whenever an α-compatible soldering is supplied. **OPEN.**
- **P6 (CFS + Two-Tier):** P3 combined with P4. No native spacelike selector; a fundamental symmetry is needed. **OPEN.**

---

## 8. Directed swaps — the T848 column

The baselines T795–T816 are unchanged. Each line adds what T848 shows about transporting the coupling data:
- **S_sol data:** the Euclidean spatial 4-frame and the fold address (n, ε).
- **Z₃ class:** ζ ∈ H¹(K; Z₃).

**Foundation swaps.**
- **T795 CDT→CST (forgetful map).** Not full. It forgets canonical transitions, so 848.G monodromy data is lost. ζ survives only if the order complex keeps π₁.
- **T796 CST→CDT.** Unrestricted NO_GO. The fold address is not recoverable.
- **T797 CST→CFS.** On isomorphisms, conditional. A fundamental symmetry is needed for any compact coupling (848.B).
- **T798 CFS→CST.** NO_GO.
- **T799 CDT→CFS.** Conditional. S_sol data must be encoded in the fibre-based measure; that encoding is OPEN.
- **T800 CFS→CDT.** NO_GO.

**Construction swaps.** In every case below the coupling data is extra decoration.
- **T801 GFT→EPRL and T802 EPRL→GFT.** SU(2) or Spin(4) labels. Spin(4) labels could carry S_sol through SO(4) ⊂ G₂, but that is not shown.
- **T803/T804 TGFT-RG↔AS.** Partial; no coupling data.
- **T805/T806 TGFT-RG↔TN.**
  - Edge colouring in TN (D-edge-coloured graphs) is the dual of a balanced colouring.
  - By 848.G(4), canonical monodromy of balanced complexes is trivial, so properly coloured TN/TGFT complexes carry no monodromy coupling (PROVED for colourable complexes).
- **T807/T808 TN↔HaPPY.** No coupling data.
- **T809/T810 entanglement geometry↔CDT+TN.** Single-slice data cannot recover the fold co-vector orientation, by the same argument as the time-direction loss.
- **T811/T812 SSM↔LGT/overlap.** The c = 5 bound is unchanged. A G₂ lattice gauge field is free data in the flat-connection formulation (no derivation).
- **T813 geometry→compactification.** The minimisation principle stays open. T849 shows no canonical fibre term.
- **T814 compactification→geometry.** NO_GO.
- **T815/T816 endpoint↔geometry.** Unchanged.

**Composition with χ→1.** χ is fibre-blind (T835/T849), so every swap commutes with the reduction on the fibre (Proposition G.1 carried). S_sol is compatible with the terminal fold by construction.

---

## 9. Crystallography (T857–T860; standalone budget)

- **T858: three-fold census (EXACT_FINITE, existing PointGroup library, `Session29CrystallographyAuditTest`).** Among the 32 crystal classes, a coupling with a C₂ three-fold and centraliser su(3)_u exists exactly for {3, −3, 6, −6, 6/m, 23, m−3}. These are the classes where 3 divides |G^ab|, equivalently where no element conjugates a 3-fold rotation to its inverse. This is 848.E/E′ applied to point groups.
- **T857: aperiodic order.** Balanced triangulations have trivial canonical monodromy whether or not they are periodic (848.G(4), PROVED). For non-balanced aperiodic tilings, monodromy through pattern-groupoid holonomy is OPEN. No global Bravais lattice is imposed.
- **T859: index support.** Canonical monodromy supplies frame gluing at the level of vertex permutations, not spin frames. ω_L stays OPEN.
- **T860: contribution classification.**
  - Directly used: PointGroup / CrystalClasses (T858 census); Kuhn-type periodic triangulations (848.G).
  - Reusable method: derived-subgroup / abelianisation computation.
  - Conditional analogy: crystal colour groups versus colour-shift monodromy.
  - Irrelevant here: phonons, diffraction.

---

## 10. Assumptions still required

**Removed** as a necessary axiom: A_hol. It is replaced by:
- **S_sol** (preferred); or
- **ζ ∈ H¹(K; Z₃)** with the C₂ embedding.

**Still required:**
- the C⊗H factors and the Dixon Z₂;
- s and A_sm;
- the CST decoration 𝔇_x;
- the integer lift for Q;
- the slice cyclic order;
- Y_C and a nonzero Majorana term;
- the colour-singlet axiom (T780);
- the spin structure (for 848.D and T827).

## 11. N-gates

All 36 original N1–N6 gate definitions are preserved verbatim in earlier documents. **0/36 PASS.** No gate condition changed.

## 12. Verification (details in `TASK848_PLUS_VERIFICATION_SUMMARY.json`)

- **Baseline:** `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify` on a pristine fa9ab29 clone.
- **Final:** the same command on this tree.
- **Python, catalog, coverage and diff checks:** `OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'`, `sync_native_catalog --check`, `coverage --check` and `git diff --check`.
- **Independent controls:** `tools/session29_controls.py` recomputes every T848/T849/T851 value with its own tables, builds g_u as a quaternion pair, and walks the dual graph with its own code.

A passing test certifies only the finite instances; the general statements are the proofs above.
