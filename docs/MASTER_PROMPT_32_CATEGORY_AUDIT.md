# Master-prompt 32-category mathematics audit and completion campaign (Campaign 32)

Branch `ccdr-derivation-audit`, input HEAD `fe985c83d568f4103cacec755ff4433d41f360d1` (= `18e7359` + campaigns 31/31b). Implemented by Academia Co-scientist (model Opus 5.5), 2026-12-10. Nothing was committed or pushed.

**Overall label:** PARTIALLY_IMPLEMENTED / MACHINE_TESTED_WITHIN_DECLARED_SCOPE / HUMAN_UNREVIEWED / FORMALLY_UNVERIFIED.

This campaign adds general finite constructors where the earlier code had only examples. It does not claim that any field is complete, and it does no Standard Model derivation work. Every new capability is an ordinary `ConcreteAlgebra` builder registered in `ConcreteMathematics`, runs through `MathTool`/`AlgebraFlow`, and is listed in the generated catalog. There is no new engine, registry or dispatcher.

## 0. Inventory and architecture

| Quantity | Before (fe985c8) | After |
|---|---:|---:|
| Concrete algebra builders | 109 | **123** (+14; 12 in pass 1, 2 in pass 2) |
| Native catalog operations | 2871 | **3227** (+356; 283 in pass 1, 73 in pass 2) |
| Focused Campaign 32 test methods | 0 | **80** in 15 suites + 1 support fixture (57 in pass 1, 23 in pass 2) |

New builders, in registration order after `quantumSl2`:

| Builder field | Class / carrier | Ops | Element class | Main categories |
|---|---|---:|---|---|
| `superPolynomials` | `SuperPolynomialAlgebra` / `SuperPoly(Q)` | 26 | `structures/SuperPolynomial` | C1, C4, D3 |
| `semiFreeDGAs` | `SemiFreeDGAAlgebra` / `SemiFreeDGA(Q)` | 24 | `structures/SemiFreeDGA` | D1, D2, D3 |
| `lieSuperalgebras` | `LieSuperalgebraAlgebra` / `LieSuper(Q)` | 27 | `structures/LieSuperElement` | C2, D1 (CE) |
| `superRepresentations` | `SuperRepresentationAlgebra` / `SuperRep(Q)` | 20 | `structures/SuperRepresentation` | C3 |
| `dgaMorphisms` | `SemiFreeDGAMorphismAlgebra` / `DGAMap(Q)` | 8 | `structures/SemiFreeDGAMorphism` | D1, integration 3 |
| `finiteHopf` | `FiniteHopfAlgebra` / `FiniteHopf(Q)` | 33 | `structures/FiniteHopfElement` | B1, B2, B3 |
| `numberFields` | `NumberFieldAlgebra` / `NumberField(Q)` | 43 | `structures/NumberFieldElement`, `structures/NumberFieldArithmetic`, `numbers/PolynomialFactorization` | G4 |
| `fusionCategories` | `FusionCategoryAlgebra` / `Fusion(Qbar)` | 35 | `structures/FusionCategoryElement` | G9 |
| `ncAlgebras` | `NCQuotientAlgebra` / `NCAlgebra(Q)` | 18 | `structures/NCQuotientElement` | E1 |
| `poissonAlgebras` | `PoissonAlgebra` / `Poisson(Q)` | 17 | `structures/PoissonElement` | G1, G2 |
| `jordanAlgebras` | `JordanAlgebra` / `Jordan(Q)` | 24 | `structures/JordanElement` | G3 |
| `quadraticSpaces` | `QuadraticSpaceAlgebra` / `QuadraticSpace(Q)` | 30 | `structures/QuadraticSpaceElement`, `structures/OrthogonalGroupTools` | A1, A2 |
| `rootSystems` (pass 2) | `RootSystemAlgebra` / `RootSystem(A-G)` | 20 | `structures/RootSystem` | B4, C2 |
| `matrixAlgebras` (pass 2) | `MatrixAlgebraAlgebra` / `MatrixAlgebra(Q)` | 31 | `structures/MatrixAlgebraStructure`, `structures/MatrixAlgebraElement` | E1, F1, F3, F4 |

Shared foundations: `structures/ExactLinear` (exact rational rank, nullspace, span membership, coordinates, Kronecker products and basis extension, used by all twelve), `numbers/PolynomialFactorization` (Zassenhaus over Q), and a refactor of `numbers/PolynomialIrreducibility` that exposes the existing Kronecker search as `factor()` (signatures kept). Builder inputs and auxiliary constructors are in `algebra/concrete/Campaign32Inputs`.

Every element class validates its presentation exhaustively when it is built: (super-)Jacobi, coassociativity, the bialgebra and antipode axioms, the Jordan identity, pentagon/hexagon, Poisson Jacobi, d²=0, chain-map equations, and proved irreducibility of the field modulus. A presentation that fails is refused with `MathFailure.invalid`. Going over a bound gives `IMPLEMENTATION_FAILURE` with the exact limit, never a guessed answer.

## 1. Status vocabulary

IMPLEMENTED_GENERAL_WITHIN_DECLARED_SCOPE (an algorithm for every input of the declared kind up to the stated bound) · IMPLEMENTED_BOUNDED (a general algorithm, but with restrictive bounds or subcases) · PARTIALLY_IMPLEMENTED · EXAMPLE_ONLY · CATALOG_ONLY · MISSING · BROKEN_OR_UNVERIFIED · BLOCKED_WITH_EXACT_REASON. All "after" statuses are also MACHINE_TESTED_WITHIN_DECLARED_SCOPE, HUMAN_UNREVIEWED and FORMALLY_UNVERIFIED.

## 2. Category matrix A1–G9

Columns: **before → after** status · implementation (builders/classes) · representative native operations · tests and independent oracles · declared bounds · exact remaining gaps.

### A. Clifford, spin, Dirac

**A1 General Clifford algebras.** PARTIALLY_IMPLEMENTED → **IMPLEMENTED_BOUNDED**.
- *Implementation:* `QuadraticSpaceAlgebra` and `QuadraticSpaceElement`, plus the existing `RationalCliffordAlgebra`.
- *Ops:* `QuadraticSpace(Q).vector` (any symmetric Gram matrix, degenerate allowed), `diagonal-form`, `diagonalizing-basis`, `reflect`, `signature`, `discriminant`, `hasse-invariant`, `isometric`, `isotropic`, `clifford-image`.
- *Tests (`Campaign32QuadraticFormExactTest`):* isotropy of x²+y²−mz² and x²+y²+z²−mw² for m=1..60 against the two- and three-square theorems, computed independently by factoring m; Hilbert reciprocity ∏_v (a,b)_v=1 over all relevant places; ⟨1,1⟩≅⟨2,2⟩ and ⟨1,1⟩≇⟨3,3⟩ (only the Hasse invariant at 3 differs); the hyperbolic plane ≅⟨1,−1⟩; a degenerate Gram matrix; reflections are isometries and involutions; clifford-image(v)²=Q(v)·1 in the diagonal model.
- *Bounds:* rational forms, n≤12.
- *Pass 2:* `clifford-brauer-invariant` (local invariant at any place of Cl(q) for even rank, Cl₀(q) for odd rank, via Cl(⟨a,b⟩⊥q′)≅(a,b)⊗Cl(−ab·q′)), `clifford-split`, `clifford-minimal-module-dimension`. Test (`Campaign32PinSpinExactTest`): the real invariant of Cl_{p,q}, p,q≤5, follows Bott periodicity (split iff p−q≡0,1,2 mod 8 after Cl⁰_{p,q}≅Cl_{q,p−1}); ⟨−1,−1⟩ ramifies at 2 and ∞; ⟨3,5⟩ is not split.
- *Gaps:* Clifford algebras over rings and fields other than Q; forms over number fields; integral lattices and genus theory; the full Brauer–Wall (graded) class.

**A2 Spin/Pin.** PARTIALLY_IMPLEMENTED → **IMPLEMENTED_BOUNDED** (pass 2).
- *Implementation:* existing `RationalPinAlgebra` and `SplitSpinorAlgebra`.
- *New supporting capability:* reflections in arbitrary non-diagonal forms through `QuadraticSpace(Q).reflect`.
- *Pass 2 (`OrthogonalGroupTools`):* `is-isometry`, `reflection-factorization` (≤2n anisotropic reflections, product re-multiplied), `spinor-norm`, `isometry-versor`, `clifford-twisted-adjoint`, `in-clifford-group`, `clifford-norm`, `in-pin`, `in-spin` for arbitrary elements of Cl(Q,diag) (n≤8).
- *Tests:* 40 random isometries of five forms (incl. non-diagonal): length ≤2n, parity = det, spinor norm equals the product of Q(r) of the generating reflections modulo squares, versor twisted adjoint reproduces the isometry; 1+e₁e₂e₃e₄ and mixed-parity elements are not in the Clifford group; N(1+e₁e₂)=2 so it is not in Pin.
- *Gaps:* explicit minimal spinor ideals (needs a rational point search on the associated conic/quadric when the algebra is split); only the module dimension is returned.

**A3 Dirac/spin geometry.** EXAMPLE_ONLY → EXAMPLE_ONLY (unchanged).
- *Gaps:* manifold spin connections and Dirac operators. Reason: no smooth-manifold or differential-operator carrier exists in the repository, and adding one is a separate analytic project.

### B. Coalgebras, bialgebras, Hopf, quantum groups

**B1 Coalgebras.** EXAMPLE_ONLY → **IMPLEMENTED_GENERAL_WITHIN_DECLARED_SCOPE**.
- *Implementation:* `FiniteHopfAlgebra` and `FiniteHopfElement`.
- *Ops:* `FiniteHopf(Q).coalgebra` (arbitrary Δ, ε tensors with coassociativity and counit checks), `truncated-tensor-coalgebra`, `coproduct`, `counit`, `tensor`, `dual`, `generated-subcoalgebra`, `primitives`.
- *Tests (`Campaign32FiniteHopfExactTest`):* the truncated tensor coalgebra on 2 letters through length 3 has dimension 15 and Δ(x₀x₁) has the 3 deconcatenation terms; a non-coassociative Δ (the dual of a non-associative algebra) is refused; a wrong counit is refused.
- *Bounds:* dimension ≤16; work budget 5·10⁷.
- *Gaps:* infinite-dimensional coalgebras, comodules and cotensor products.

**B2 Bialgebras.** EXAMPLE_ONLY → **IMPLEMENTED_GENERAL_WITHIN_DECLARED_SCOPE**.
- *Ops:* `bialgebra`, `is-bialgebra`, `tensor`, `is-morphism` (convolution-algebra morphisms in A*⊗B), `identity-map`, `as-linear-map`.
- *Tests:* Q[C2] multiplication combined with the function-algebra coproduct is refused as not a bialgebra; in Hom(H4,H4) under convolution, id∗S = S∗id = η∘ε; id is a morphism, and S is not (it is an anti-morphism of the noncommutative H4).
- *Bounds and gaps:* as B1, plus no general morphism search (morphisms are checked, not enumerated).

**B3 Hopf algebras.** EXAMPLE_ONLY → **IMPLEMENTED_GENERAL_WITHIN_DECLARED_SCOPE**.
- *Ops:* `with-antipode`, `is-hopf`, `antipode`, `antipode-order`, `left-integrals`, `semisimple` (Larson–Sweedler: ε(Λ)≠0), `is-hopf-ideal`, `quotient`, `generated-sub-hopf`, `quasitriangular` (checks a supplied R), `dual`.
- *Tests:* rebuilt from the existing native examples, H4 has antipode order 4, is not semisimple, has no primitives and has a 1-dimensional space of left integrals; Q[C4] has antipode order 2 and is semisimple. H4⊗H4 has dimension 16 and is non-semisimple. The dual of H4 has antipode order 4. Sub-Hopf algebras generated by g and x have dimensions 2 and 4. The quotient by span{x, gx} is a semisimple Hopf algebra of dimension 2. span{1−g} is not a Hopf ideal and its quotient is refused. A wrong antipode is refused. H4's universal R is quasitriangular and 1⊗1 is not; 1⊗1 is quasitriangular for Q[C3].
- *Bounds:* dimension ≤16.
- *Gaps:* solving for antipodes or R-matrices (only checked); classification; infinite-dimensional Hopf algebras.

**B4 Quantum groups.** PARTIALLY_IMPLEMENTED → PARTIALLY_IMPLEMENTED (extended in pass 2).
- *Existing support:* `QuantumSl2Algebra` and `TaftH4`. Any finite-dimensional quantum-group quotient (for example small quantum groups or Taft algebras supplied as tensors) can now be validated through `FiniteHopf(Q)`.
- *Pass 2 (`RootSystem`):* root systems A–G of rank ≤8, Weyl groups, Weyl dimensions, Freudenthal multiplicities, tensor products, and `quantum-borel`: U_v(n⁺) for every type as an `NCAlgebra(Q)` presentation by the quantum Serre relations at rational v.
- *Tests (`Campaign32RootSystemExactTest`):* |W| = (n+1)!, 2ⁿn!, 2ⁿ⁻¹n!, 51840, 2903040, 696729600, 1152, 12; positive-root counts; ∧ᵏ of sl(n+1) has dimension C(n+1,k); E₆ 27, E₇ 56, E₈ 248, F₄ 26, G₂ 7; Freudenthal totals equal Weyl dimensions; sl₂ Clebsch–Gordan, 8⊗8 of sl₃ and 7⊗7 of G₂; the Gröbner–Shirshov Hilbert series of U_v(n⁺) for A₂, B₂, A₃, G₂ at v=1, 2, 1/3 equals the Kostant partition series (PBW theorem).
- *Gaps:* the full U_q(g) (Cartan part and E–F relations as a Hopf algebra), Lusztig braid-group actions and root vectors, root-of-unity representation categories.

### C. Graded and super structures

**C1 Graded spaces.** EXAMPLE_ONLY → PARTIALLY_IMPLEMENTED.
- *Implementation:* generic (degree, weight, parity) signatures in `SuperPolynomial.Signature`, with Bernstein total parity = degree + parity mod 2, used by SemiFreeDGA, LieSuper CE and DGAMap. The graded pieces of a semi-free algebra are enumerated per (degree, weight) bigrade.
- *Gaps:* a stand-alone carrier for graded vector spaces with graded linear maps, and categories of graded modules.

**C2 Lie superalgebras.** EXAMPLE_ONLY → **IMPLEMENTED_GENERAL_WITHIN_DECLARED_SCOPE**.
- *Implementation:* `LieSuperalgebraAlgebra` and `LieSuperElement`.
- *Ops:* `from-structure` (any structure constants, with parity-homogeneity, super-skew-symmetry and super-Jacobi checked on all basis triples), `gl`, `from-supermatrix-pair` (generated subalgebra of gl(p|q)), `bracket`, `killing-form`, `center`, `derived-subalgebra`, `lower-central-dimensions`, `derived-series-dimensions`, `nilpotent`, `solvable`, `generated-ideal`, `generated-subalgebra`, `quotient-by-generated-ideal`, `chevalley-eilenberg(-exterior)`.
- *Tests (`Campaign32SuperLieCEExactTest`):* dim gl(2|1)=9 and dim osp(1|2)=5; osp(1|2) is not solvable and has a nondegenerate Killing form (rank 5); gl(1|1) has a 1-dimensional centre and 3-dimensional derived algebra, and is solvable but not nilpotent; its derived algebra sl(1|1) is nilpotent; gl(1|1)/centre has dimension 3 and a non-ideal quotient is refused. A perturbed osp(1|2) constant is refused by super-Jacobi, and an antisymmetric odd–odd bracket by super-skew-symmetry.
- *Bounds:* dimension ≤16.
- *Pass 2:* `RootSystem(A-G).chevalley-lie-algebra` realises A_n, C_n, D_n (dim ≤16) as generated subalgebras of gl(N) and returns them in `LieSuper(Q)`; tests check dimension, nondegenerate Killing form, zero centre and perfectness. B_n needs (2n+1)-square matrices, beyond the supermatrix bound (total dimension 4); exceptional types are refused.
- *Gaps:* Kac classification and Cartan data of basic classical Lie superalgebras, contragredient constructions, infinite-dimensional Cartan-type superalgebras.

**C3 Super representations.** EXAMPLE_ONLY → **IMPLEMENTED_BOUNDED**.
- *Implementation:* `SuperRepresentationAlgebra` and `SuperRepresentation`.
- *Ops:* `from-tensor` (each generator is checked to be a representation on all pairs), `adjoint`, `defining-gl`, `trivial`, `tensor` (Koszul signs), `direct-sum`, `dual` (supertranspose sign), `even-intertwiners`, `odd-intertwiners` (super-Schur commutant), `generated-submodule`, `quotient-by-generated-submodule`, `weights`, `superdimension`, `envelope-dimension`, `absolutely-irreducible` (Burnside: envelope = End(V)), `proper-submodule-witness`.
- *Tests (`Campaign32SuperRepresentationExactTest`):* Sergeev duality for V⊗V with V the defining module of gl(1|1) and gl(2|1): the even commutant has dimension 2, there is no odd commutant, sdim = (m−n)², and the super-swap lies in the commutant. The evaluation V⊗V*→1 is unique up to scale and End(V)=Q. The defining gl(1|1) module is absolutely irreducible; the adjoint is not, it has a checked submodule witness, and its quotient by the generated submodule has dimension 3. Weights of the gl(2|1) module, a tensor round trip, and refusal of a scaled action and of an inhomogeneous grading.
- *Bounds:* dimension ≤16; irreducibility is absolute irreducibility over Q (Burnside), not a decomposition into irreducibles.
- *Gaps:* complete decomposition into indecomposables; characters and Kac modules; typical/atypical classification.

**C4 Supergeometry.** PARTIALLY_IMPLEMENTED → PARTIALLY_IMPLEMENTED (extended).
- *New:* `SuperPoly(Q)` gives left/right graded derivatives, `berezin-integral`, `body`, `linear-superchart-pullback` and `berezinian` (Ber = det(A−BD⁻¹C)/det D) on super-coordinate charts.
- *Tests (`Campaign32BVKoszulTateExactTest`):* the Berezinian of an explicit (2|2) change is 2/(−2); the Berezin integral of the pullback equals det(odd block) times the pulled-back integral; a parity-mixing linear change is refused.
- *Gaps:* non-linear supermanifold transition functions, gluing, and global supergeometric invariants. Reason: there is no sheaf or atlas carrier.

### D. DGA, BRST, BV, gauge consistency

**D1 DGAs.** PARTIALLY_IMPLEMENTED → **IMPLEMENTED_BOUNDED**.
- *Implementation:* `SemiFreeDGAAlgebra`, `SemiFreeDGA`, `SemiFreeDGAMorphismAlgebra`.
- *Ops:* arbitrary generator degrees and parities; `differential`, `leibniz-defect`, `tensor`, `cohomology-dimension`, `cohomology-basis`, `primitive`, `is-cocycle`, `is-coboundary`, `to-exterior` (bridge to `ExteriorDGA(Q)`), and morphisms `apply`, `compose`, `identity`, `induced-rank`, `quasi-isomorphism-on-pieces`.
- *Tests:* d²=0 and degree/parity/weight homogeneity are checked when a presentation is built (an unsigned CE differential is refused, §3); the Leibniz defect vanishes on generator products; CE(gl(1|1))⊗CE(gl(1|1)) has H¹ of dimension 2 (Künneth); a non-chain map is refused; the identity is a quasi-isomorphism on pieces and is idempotent under composition.
- *Bounds:* ≤24 generators; (degree, weight) pieces of dimension ≤600; quasi-isomorphism only on the requested pieces.
- *Gaps:* non-semi-free DGAs (quotients by ideals), minimal models and Sullivan theory, homotopy transfer, and A∞ structures on cohomology.

**D2 BRST.** PARTIALLY_IMPLEMENTED → PARTIALLY_IMPLEMENTED (extended).
- *New:* `SemiFreeDGA(Q).koszul-tate` and `koszul-tate-irreducible`, which build Koszul–Tate resolutions of polynomial constraint ideals, adding ghosts-for-ghosts for reducible relations.
- *Tests:* for the regular sequence (a,b), H₀ is Q in weight 0 and vanishes in weights 1..3, and H₋₁=0. For the redundant pair (a,a), H₋₁ has a nontrivial class P₁−P₂. Adding the supplied reducibility syzygy (1,−1) kills H₋₁ and H₋₂ in weights 1..3. A syzygy of the wrong shape is refused.
- *Pass 2:* `kill-cohomology` (Tate's process on any semi-free DGA, certified) and `koszul-tate-automatic` (detects reducibility automatically up to 4 stages in weights ≤12). Tests: (a,a) acquires exactly one ghost-for-ghost; for the non-regular ideal (a²,ab) the Koszul syzygy appears in weight 3, H₋₁=H₋₂=0 through weight 5, and H₀ has Hilbert function 1,2,1,1,1,1 = dim Q[a,b]/(a²,ab).
- *Gaps:* infinite towers (only bounded stages/weights); full BFV.

**D3 BV.** PARTIALLY_IMPLEMENTED → PARTIALLY_IMPLEMENTED (extended).
- *New:* odd `antibracket`, `bv-laplacian`, `classical-master-equation`, `quantum-master-defect`, `canonical-transform` (exp(ad_Ψ) for nilpotent odd Ψ), `gauge-fix` (φ* = ∂Ψ/∂φ), and `SemiFreeDGA(Q).from-master-action` (the BV differential {S,−}).
- *Tests:* Δ²=0 and the BV Leibniz rule Δ(fg)=Δf·g ± f·Δg ± (f,g) on samples; Δ(S²)=2SΔS+(S,S); the quantum master defect convention; the canonical transform by Ψ=x*x² preserves the CME and changes S; an even Ψ is refused; gauge fixing S=x*c with Ψ=xc gives 0; the BV differential from S=x*c squares to zero; an action failing the CME is refused.
- *Gaps:* regularised Δ in field theory; BV cohomology at all degrees beyond bounded pieces; anomalies.

**D4 Gauge consistency.** PARTIALLY_IMPLEMENTED → PARTIALLY_IMPLEMENTED (extended through D1–D3: generic CE, Koszul–Tate and master-equation checks).
- *Gaps:* anomaly descent and Wess–Zumino consistency. Reason: these need equivariant de Rham/BRST bicomplexes on field spaces, which are absent.

### E. Noncommutative algebra and geometry

**E1 NC algebras.** PARTIALLY_IMPLEMENTED → **IMPLEMENTED_BOUNDED**.
- *Implementation:* `NCQuotientAlgebra` and `NCQuotientElement`.
- *Ops:* `free-generator`, `quotient` (deglex Gröbner–Shirshov completion), normal forms through `add`/`multiply`/`power`/`commutator`, `groebner-basis-size`, `hilbert-function`, `finite-dimension`, `to-finite-associative` (bridge to `FiniteAssociative(Q)`).
- *Tests (`Campaign32NCRewritingExactTest`):* the Weyl algebra has Hilbert function n+1 and [y,x]=1; U(sl2) has Hilbert function binom(n+2,2) (PBW) and a central Casimir. Q[S3] by Coxeter relations has dimension 6, centre dimension 3 (conjugacy classes) and (st)³=1; Q[Q8] has dimension 8 and centre dimension 5. A presentation of the upper-triangular 2×2 matrices has dimension 3, and an inconsistent presentation collapses to 0. The braid relation does not complete within bounds, so element operations are refused with IMPLEMENTATION_FAILURE. The exterior algebra runs through native flow.
- *Bounds:* ≤6 generators, word length ≤14, basis ≤160, ≤20000 compositions.
- *Gaps:* termination is undecidable in general, so completion is bounded by design; no Anick resolutions; no NC Gröbner bases for modules.

**E2 NC differential calculus.** PARTIALLY_IMPLEMENTED → PARTIALLY_IMPLEMENTED (unchanged).
- *Gaps:* quotient first-order calculi (Woronowicz) and bimodule connections.

**E3 Spectral triples.** IMPLEMENTED_BOUNDED → IMPLEMENTED_BOUNDED (unchanged).
- *Gaps:* infinite-dimensional analytic domains.

**E4 Spectral geometry.** PARTIALLY_IMPLEMENTED → PARTIALLY_IMPLEMENTED (unchanged).
- *Gaps:* continuum heat asymptotics and metric optimisation. Reason: they need analytic and real-algebraic optimisation, which is out of the exact-finite scope.

### F. Operator algebras

**F1–F4.** PARTIALLY_IMPLEMENTED → PARTIALLY_IMPLEMENTED (extended in pass 2 by `MatrixAlgebra(Q)`).
- *F1 spectra:* characteristic polynomials factored over Q, primary projections as certified polynomials in A, Jordan partitions per irreducible factor, Jordan–Chevalley S+N by exact Newton iteration, diagonalisability over Q̄.
- *F3 finite-dimensional operator algebras:* radical, centre, commutant, bicommutant, *-closure, factor test, central idempotents and Wedderburn blocks [dim, centre degree, m·s].
- *F4 states:* Born probabilities of symmetric observables in rational density matrices (PSD checked by all principal minors), expectations, variances, and the Robertson–Schrödinger gap.
- *Tests (`Campaign32MatrixAlgebraSpectralExactTest`):* Q[C_n], n≤8: the centre degrees of the blocks are φ(d), d|n. Q[S₃]: blocks 1,1,4 (character table). The quaternions are a division factor [4,1,2]. Upper-triangular algebras: radical n(n−1)/2, one central idempotent, bicommutant ≠ A. A random conjugate of a known 10×10 Jordan form gives back its partitions and semisimple part exactly. Variances and gaps of random rational states are ≥0, and a non-PSD state is refused.
- *Gaps (blocked):* norm completions and infinite-dimensional C*/von Neumann algebras (non-finite objects); time evolution exp(−iHt) (transcendental entries); eigenvectors over number fields are not exposed, only the projections.

### G. Further algebraic structures

**G1 Poisson.** PARTIALLY_IMPLEMENTED → **IMPLEMENTED_BOUNDED**.
- *Implementation:* `PoissonAlgebra` and `PoissonElement`.
- *Ops:* `Poisson(Q).element` (any polynomial bivector with a symbolic Jacobi check), `lie-poisson`, `bracket`, `hamiltonian-field`, `is-casimir`, `casimirs` (bounded degree), `poisson-h1-slice`.
- *Tests (`Campaign32PoissonDeformationExactTest`):* the Lie–Poisson structure of so(3) has k+1 Casimirs in degree ≤2k (invariant theory Q[r²]); the degree-2 H¹ slice of so(3) is 0; the zero structure on Q² has degree-1 slice of dimension 6; a quadratic structure has only constant Casimirs up to degree 3; a Jacobi-violating tensor is refused.
- *Bounds:* ≤8 variables, polynomial-space degree ≤6.
- *Gaps:* symplectic leaves; Poisson cohomology beyond bounded slices; singular Poisson geometry.

**G2 Deformation quantisation.** PARTIALLY_IMPLEMENTED → **IMPLEMENTED_BOUNDED**.
- *Ops:* `moyal` (constant π, exact), `star-order-2` (Kontsevich graphs through ħ², including the 1/3 wheel-type term), `associative-to-order-2-on-degree`.
- *Tests:* the Kontsevich order-2 associator vanishes for so(3) and for a quadratic π on all degree-≤2 monomial pairs against two test elements; the naive formula without the 1/3 term (implemented separately in the test) is not associative; for constant π, [x,p]⋆=2ħ, x²⋆p² matches a hand expansion, and Moyal equals Kontsevich through ħ² on all degree-≤3 monomial pairs.
- *Gaps:* orders ≥3 (weights of higher Kontsevich graphs are not rational in general); the equivalence classes of star products.

**G3 Jordan algebras.** EXAMPLE_ONLY → **IMPLEMENTED_GENERAL_WITHIN_DECLARED_SCOPE**.
- *Implementation:* `JordanAlgebra` and `JordanElement`, plus the existing Albert algebra.
- *Ops:* `from-structure` (linearised Jordan identity checked on all basis quadruples), `special-from-associative`, `spin-factor`, `symmetric-matrices`, `quadratic-representation`, `power`, `minimal-polynomial`, `is-idempotent`, `peirce-dimensions`, `trace-form`, `is-semisimple`, `trace-radical-dimension`, `derivation-dimension`.
- *Tests (`Campaign32JordanExactTest`):* for m=1..4, H_m(Q) has dimension m(m+1)/2, is semisimple and has derivation dimension m(m−1)/2 = dim so(m). In H_3, Peirce dimensions are [3,2,1] for E₁₁, the minimal polynomial of diag(1,2,3) is (x−1)(x−2)(x−3), and U_x y = xyx is checked against matrix products and against the triple product. The spin factor of signature (2,1) is semisimple with derivation dimension 3 and v²=B(v,v)·1; a degenerate spin factor has a 2-dimensional trace radical. M_2(Q)^+ has dimension 4, is semisimple and has derivation dimension 3; Q[x]/x³ as a Jordan algebra is not semisimple. A non-Jordan table and a non-commutative table are refused.
- *Bounds:* dimension ≤16.
- *Gaps:* structure group; classification of simple Jordan algebras; Jordan modules.

**G4 Galois theory.** EXAMPLE_ONLY → **IMPLEMENTED_BOUNDED**.
- *Implementation:* `NumberFieldAlgebra`, `NumberFieldElement`, `PolynomialFactorization`.
- *Ops:* number-field arithmetic, `norm`, `trace`, `minimal-polynomial`, `factor-over-Q` (Zassenhaus), `factor-degrees-over-field` (Trager), `roots-in`, `embeddings`, `automorphisms`, `is-normal`, `compositum`, `extend`, `splitting-roots`, `splitting-degree`, `galois-group-order`, `galois-group-is-abelian`, `discriminant`.
- *Tests (`Campaign32GaloisExactTest`):* Zassenhaus agrees with the independent Kronecker factoriser on more than 50 random products; xⁿ−1 for n=6,12,15,24,30 splits into degrees φ(d), d|n; repeated factors are handled; x^n+x+1 is divisible by x²+x+1 iff n≡2 mod 3. Cubic discriminants match −4p³−27q² on a 9×9 grid. Resolvent groups C3, S3, V4, C4, D4 and A4 agree with independently computed splitting-field degrees 3, 6, 4, 4, 8 and 12, with all roots distinct and checked. x⁴+x+1 is identified as S4 by resolvents; its degree-24 splitting field was computed in a scratch run (6.6 s) but is not asserted in the suite. Aut Q(ζ5) is cyclic of order 4 and Aut Q(∛2) is trivial. In the compositum Q(√2,√3) of degree 4, (√2√3)²=6. Q(√2) embeds twice into Q(ζ8) and Q(√3) does not. An extension by a reducible polynomial is refused.
- *Bounds:* modulus degree ≤24; factorisation over Q to degree ≤40 with ≤2²⁰ recombination subsets; over K, deg·[K:Q] ≤24; resolvent group identification for degree ≤4, and |Gal| = splitting degree beyond that.
- *Pass 2 (`NumberFieldArithmetic`):* `integral-basis` (Round-2-style p-maximal enlargement inside the trace-dual kernel mod p, integer HNF), `field-discriminant`, `equation-order-index`, `is-algebraic-integer`; `galois-permutations` (the Galois group as permutations of the splitting roots, degree ≤7, splitting degree ≤24, count certified = [L:Q]), `galois-is-solvable`, `galois-is-cyclic`, `galois-orbit-lengths`.
- *Tests (`Campaign32IntegralBasisGaloisExactTest`):* d_K of Q(√d) is d or 4d for every squarefree |d|≤30, with equation-order index 2 or 4 for x²−4d; ζ₃, ζ₅, ζ₇ give −3, 125, −16807; ∛2 gives −108, 2^{1/4} gives −2048; Dedekind's cubic gives −503 with index 2. Permutation-group orders agree with the independent resolvent classifier; x⁴−2 is D₄; x⁵+x−1 has orbits {2,3} and order 12; a cyclic quintic is C₅. x⁵−2 (F₂₀) is refused at the factorisation bound.
- *Gaps:* splitting fields beyond degree 24 (e.g. F₂₀, S₅) are refused, and S₄ quartics (degree 24) take minutes; class field theory.

**G5 K/KK.** **G6 Cyclic homology.** **G7 A∞/L∞.** **G8 Vertex algebras.** Unchanged: PARTIALLY_IMPLEMENTED, PARTIALLY_IMPLEMENTED, PARTIALLY_IMPLEMENTED and EXAMPLE_ONLY.
- *Remaining gaps:* K1 and exact sequences (G5); negative/periodic theories (G6); general ∞-morphisms (G7); general VOAs (G8). See §6 for which of these are blocked and which are feasible but not attempted.

**G9 Fusion and braided categories.** PARTIALLY_IMPLEMENTED → **IMPLEMENTED_BOUNDED**.
- *Implementation:* `FusionCategoryAlgebra` and `FusionCategoryElement`.
- *Ops:* `fusion-ring` (associativity and duality checked), `with-F` and `with-R` over any number field, `pentagon-equations-checked`, `hexagon-equations-checked`, `gauge-transform`, `quantum-dimension`, `global-dimension`, `twist`, `s-matrix-determinant`, `is-modular`, `verlinde-holds`, and the families `fibonacci`, `ising`, `pointed`, `pointed-braided` and `tambara-yamagami`.
- *Tests (`Campaign32FusionCategoryExactTest`):* Fibonacci has φ²=φ+1 and θ_τ=ζ5²; Ising has θ_σ=ζ16 and θ_ψ=−1, with the Grothendieck rings τ²=1+τ and σ²=1+ψ; both are modular and satisfy Verlinde (pentagon equation counts 50 and 136). A corrupted F is refused by the pentagon check and a corrupted R by the hexagon check, and a non-associative fusion ring is refused. A non-trivial gauge changes F but preserves D², twists, pentagon count and Verlinde. Pointed Vec_{Z_n}^ω for n≤5 and all ω has D²=n; the bicharacter braiding is modular iff n is odd. Tambara–Yamagami for n=2..5 and both signs has D²=2n and d_m²=n, over Q(ζ_n,√n) of degree 4 for n=3 and n=5.
- *Bounds:* multiplicity-free, rank ≤8.
- *Gaps:* solving pentagon equations (data must be supplied); fusion with multiplicity; Drinfeld centres; classification.

## 3. Generic Lie-superalgebra → Chevalley–Eilenberg DGA constructor

- *Construction.* For a validated Lie superalgebra g with basis e_i of parity p_i and constants [e_i,e_j]=f^k_ij e_k, the CE algebra is the free graded-commutative algebra on ghosts c^i of degree 1 and parity p_i. Its total parity is 1+p_i, so even elements give Grassmann ghosts and odd elements give commuting ghosts. The differential is d c^k = −½ Σ (−1)^{p_i(p_j+1)} f^k_ij c^i c^j, extended as a degree-1 odd derivation.
- *Checks.* The constructor checks d²=0 on every generator symbolically, and does not rely on super-Jacobi having been checked first. Cohomology is computed in (degree, weight) pieces.
- *Oracles (`Campaign32SuperLieCEExactTest`).* These are known cohomology dimensions, computed independently of the constructor:
  - sl2: 1, 0, 0, 1 (Whitehead, Λ(x₃));
  - abelian (1|0): 1, 1, 0;
  - abelian (0|1): 1, 1, 1, 1, 1 (polynomial ghost);
  - osp(1|2): 1, 0, 0, 1, 0 (the cohomology of sl2, Fuks);
  - gl(1|1): 1, 1, 0;
  - gl(2|1): H¹ = 1.

  A scratch run also gave gl(1|1) degrees 0..4 = 1, 1, 0, 0, 0 and gl(2|1) = 1, 1, 0, 1, 1; these are not asserted. Replacing the signed formula by the unsigned one is refused by the d² check on odd generators. The even CE of sl2 bridges to the existing `ExteriorDGA(Q)` with three degree-2 images, while osp(1|2) is refused there because it has commuting ghosts.
- *Functoriality.* A Lie superalgebra morphism φ: h→g induces CE(g)→CE(h) (`SemiFreeDGAMorphism.chevalleyEilenberg`, exposed as `DGAMap(Q).ce-subalgebra-map` / `ce-quotient-map`). It is checked to be a chain map and built only after φ is checked to be a Lie morphism; a non-morphism (2·id on gl(1|1)) is refused. The inclusion sl(1|1)⊂gl(1|1) gives a map with the expected target, and `induced-rank` gives cohomology ranks.

## 4. The 17 requested integrations

| # | Integration | Status after Campaign 32 |
|---|---|---|
| 1 | Clifford ↔ spin reps | SCOPED, extended (pass 2): Clifford-group/Pin/Spin recognition, versors of arbitrary isometries, Brauer splitting and simple-module dimension |
| 2 | Clifford ↔ Lie reps | SCOPED, extended (pass 2): root systems, Weyl characters and Chevalley realisations of classical Lie algebras in `LieSuper(Q)` |
| 3 | Lie superalgebra ↔ DGA | **PARTIAL → SCOPED/IMPLEMENTED_BOUNDED**: generic super-CE constructor + CE functoriality via DGAMap |
| 4 | Hopf ↔ representation category | SCOPED, extended: generic finite Hopf algebras with checked tensor/dual |
| 5 | Hopf ↔ braided | SCOPED, extended: quasitriangular check for any finite Hopf algebra with supplied R |
| 6 | Quantum groups ↔ R/YB | SCOPED, extended (pass 2): U_v(n⁺) of every Cartan type as quantum-Serre `NCAlgebra(Q)` presentations with PBW-certified Hilbert series |
| 7 | BRST ↔ DGA | SCOPED, extended: Koszul–Tate resolutions as semi-free DGAs; pass 2: automatic reducibility detection by Tate killing |
| 8 | BV ↔ odd Poisson | SCOPED, extended: BV differential from master action, canonical transformations, gauge fixing |
| 9 | NC algebra ↔ calculus | SCOPED, extended: Gröbner–Shirshov quotients → FiniteAssociative → UniversalOmega |
| 10 | Spectral triple ↔ operator | SCOPED (unchanged) |
| 11 | Poisson ↔ deformation | SCOPED, extended: general polynomial Poisson + Kontsevich order 2 |
| 12 | Galois ↔ exact reps | SCOPED, extended: arbitrary number fields, regular matrices, automorphism groups |
| 13 | K ↔ projections | SCOPED (unchanged) |
| 14 | Cyclic ↔ NC forms | SCOPED (unchanged) |
| 15 | A/L∞ ↔ gauge | SCOPED (unchanged) |
| 16 | Vertex ↔ graded | SCOPED (unchanged) |
| 17 | Fusion ↔ braided | SCOPED, extended: general multiplicity-free F/R verification, modular data, Verlinde |

Also new: A1 ↔ Clifford via `QuadraticSpace(Q).clifford-image`, with a certified isometry to the diagonal model.

## 5. Native flow evidence

`Campaign32NativeFlowExactTest` asserts that exactly the 14 Campaign 32 builders are registered and that they carry at least 130 operations. `Campaign32NativeTestSupport` runs **every** new operation through `AlgebraFlow`, including auxiliary input carriers, together with the existing `AdvancedNativeTestSupport` registration sweep. Cross-builder chains are also covered: LieSuper → CE SemiFreeDGA → cohomology; NCAlgebra → FiniteAssociative; QuadraticSpace → Clifford; FiniteHopf from FiniteGroupHopf and Sweedler.

## 6. Pass 2: what remains, blocked vs. not attempted

Pass 2 (the request “implement all that has no blockers”) added `OrthogonalGroupTools`, `NumberFieldArithmetic`, `RootSystem`, `MatrixAlgebraStructure`, Tate killing in `SemiFreeDGA`, and the two builders above. What remains falls into two groups.

> **Update (Campaign 33, input `249fec3`):** every row of the table below now has a scoped implementation with a carrier, native operations and independent oracles. See [ANALYTIC_MATHEMATICS_CAMPAIGN_33_REPORT.md](ANALYTIC_MATHEMATICS_CAMPAIGN_33_REPORT.md) for the status matrix and what remains out of scope in each. The table is kept as the Campaign 32 record, with the Galois row corrected.

**BLOCKED_WITH_EXACT_REASON** at the end of Campaign 32 (as then assessed):

| Item | Exact reason |
|---|---|
| A3 manifold spin connections and Dirac operators | No smooth-manifold, bundle or differential-operator carrier exists; Dirac operators on manifolds are unbounded operators on infinite-dimensional spaces. |
| C4 global supergeometry (gluing, sheaves) | No sheaf or atlas carrier. |
| D4 anomaly descent / Wess–Zumino | Needs equivariant BRST–de Rham bicomplexes on field spaces (infinite-dimensional jet spaces). |
| E3/E4 infinite analytic domains, heat asymptotics, metric optimisation | Analytic limits and transcendental or real-algebraic optimisation; outside exact finite arithmetic. |
| F2 norm completions, infinite-dimensional C*/von Neumann algebras | Not finite objects; no exact representation. |
| F4 time evolution exp(−iHt) | Entries are transcendental in general (e^{iλt}); there is no exact carrier. |
| G2 Kontsevich star products at order ≥3 | Higher graph weights are not known to be rational (some involve multiple zeta values); there is no exact data source. |
| G5 analytic K₁/KK beyond finite blocks | For finite semisimple algebras K₁ is the units modulo commutators (not analytic K₁); KK of non-finite C*-algebras needs analytic Fredholm theory. |
| G8 general vertex operator algebras | Infinite-dimensional graded objects with infinitely many modes; only truncations are representable. |
| NC Gröbner completion in general | Termination is undecidable; it is bounded by design. |
| Galois groups such as x⁵−2 (F20) — **corrected** | The original entry said "splitting degree >24", which was wrong: x⁵−2 has splitting degree 20. The real cause was the factorisation bound deg(p)·[K:Q] ≤ 24 in `NumberFieldElement.factorOver`, which fails at the last splitting step (3·20 = 60). This is a resource bound, not a conceptual one. Campaign 33 builds the F20 splitting field directly and identifies quintic groups by resolvents (`QuinticGalois(Q)`). |

**Feasible but NOT_ATTEMPTED** (no blocker known; left for a later campaign and stated so that no one assumes they exist): solving pentagon/hexagon equations (needs a commutative Gröbner engine); fusion categories with multiplicity; Kac classification and Cartan data of basic classical Lie superalgebras; Woronowicz quotient first-order calculi and bimodule connections (E2); L∞/A∞ ∞-morphisms and homotopy transfer/Massey products (D1, G7); negative and periodic cyclic homology HC⁻/HP (G6); explicit minimal spinor ideals; matrix realisations of B_n (needs a larger supermatrix bound) and exceptional Lie algebras; the full U_q(g) Hopf algebra with Lusztig braid-group actions; Drinfeld centres; eigenvectors over number fields.

## 7. Verification

The commands are listed in `docs/ADVANCED_MATHEMATICS.md` §5. The results for this campaign are recorded in the delivered verification JSON and the final report.

## 8. Non-claims

No category is complete. Bounds are part of the semantics. Passing tests do not prove the laws. No human review or formal verification has been done. No physical or Standard Model conclusion follows from these additions.
