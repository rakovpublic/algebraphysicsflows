# Historical initial S106 constructive extension — exact scope

> This is the preserved proof/scope of the initial f61b17a9 delivery. Its statements about missing finite maps are historical, not the current continuation status. For the verified continuation use `COMPLETION_PROOF.md`, the current report/ledger and verification record.

Verification is external to this proof document. See VERIFICATION_S106.json. This implementation does **not** complete every requested finite extension. In particular the new parabolic representation has no implemented S89/S104 intertwiner; its K is not substituted into the supplied-family theorem.

## 1. One admitted parabolic and actual generators

ADMISSION.md predates evaluation. The D5 factor is motivated by comparison with the recovered Spin10, not the number three. The admitted complex E8 maximal-parabolic class and indecomposable-generator functor are external model inputs, not CCDR native induction (AD229 unchanged).

`Session106Parabolic.construct` consumes actual `ExceptionalLieData` with its S94 bracket parent. It calls neither a support census nor an FTS reconstruction. Root coordinates are S94's **doubled orthogonal** coordinates and q(r)=r[5]+r[6]+r[7]. Simple coefficients, Dynkin labels and Kac arrays are different objects. The old root engine's exact simple-coordinate inverse supplies the existing cocycle; it is not used as the grading coordinate array.

The existing subsystem Weyl routine transports the cocharacter vector (0,0,0,0,0,4,4,4) to the closed dominant chamber. Exported root-index reflection word and dominant vector certify q on **each** transported root. Dominant simple evaluations identify the deleted node. Removing each of the eight standard nodes and using the existing exact subsystem closure/type algorithms determines uniqueness among standard maximal parabolics with this Levi type. Classification of parabolics in a fixed complex semisimple group reduces conjugacy to standard parabolics; it is an external standard Lie-theoretic premise, not a universal classification of arbitrary embeddings or source objects.

The nilradical is calculated from negative root spaces. For each ordered pair, the **existing Chevalley bracket** is calculated and exported, including signs. Each nonzero column is a signed target basis vector. Thus support cardinality is an exact image rank certificate here, not a dimension-difference guess. Its actual span constructs the derived ideal; quotient basis is the complement of that calculated span. Antisymmetry, all unordered negative-root Jacobi triples, and all Levi-pair/negative-root Jacobi identities are checked by the producer at execution. Repeated arguments follow by antisymmetry in characteristic zero. The Levi acts on every negative grade by full calculated matrices, including all Cartan and all grade-zero root vectors.

The quotient's D5-highest subspace **defines K**, rather than receiving C^3. The A2-highest slice defines the spinor factor. Starting from the unique joint highest weight, D5 lowering words generate its basis. Applying those identical words to all K basis vectors constructs a signed evaluation E. The producer checks E is an invertible signed permutation and checks **every entry** of E^-1 X E=S(X) tensor I for every D5 root operator and I tensor F(X) for every A2 root operator. Their Cartans are brackets of these roots, so the same factorization follows for the whole factors. This is an actual module factorization, not merely a character identity. All lower grades remain exported; their complete distinct factor-weight sets identify the 30-dimensional vector/family channel and the opposite half-spin and final family channels.

For the prescribed display, the expected result to be confirmed at the gate is:

| grade | dimension | D5 x A2 representation (F convention fixed by degree -1) | U1_P character |
|---|---:|---|---:|
| -1 | 48 | S+16 tensor F3 | -1 |
| -2 | 30 | V10 tensor F3* | -2 |
| -3 | 16 | S-16 tensor 1 | -3 |
| -4 | 3 | 1 tensor F3 | -4 |

S+/S- here label opposite D5 complex half-spin weights in this display, **not** an implemented comparison to S89 or a Lorentz chirality. The grade-zero algebra is D5+A2+one central direction. The Levi central Lie generator acts by grade; its actual cocharacter integrality is checked on all roots. No compact physical gauging is selected by complex Lie data. Opposite roots negate grades and weights, exchanging the spinors and conjugating the family factors; the original real adjoint is vectorlike. An explicit new real-structure/physical-mirror functor is still finite unfinished work.

An actual family Cartan with cubic trace magnitude 6 is obtained from commutators of the calculated 3x3 family root matrices. Its quotient trace is multiplied by the calculated spinor dimension. Fundamental-normalized family cubic anomaly consequently has magnitude 16 if the expected dimensions pass. A standalone gauged chiral SU3_F is not anomaly free; a global SU3_F instead carries this anomaly constraint. Broken/global/gauged roles are explicit external choices, not silently erased. U1_P is uniform -1 on Q, not hypercharge. Gauging it has nonzero cubic/gravitational traces -48 on the quotient. No anomaly-free extra gauge completion is produced.

SU3_C is a subgroup of the D5/Spin10 factor and is **not** A2/SU3_F. The existing hypercharge U1_Y is **not** U1_P. Without the S89/S104 intertwiner there are no newly exported SM-sector charges/embeddings from Q. The old raw-adjoint/triality/Z5/support failures stand: the new mathematical map is abelianization, not relabelling their outputs.

The bracket on two grade -1 inputs is nonzero and alternating on full internal/family arguments. The vector channel is symmetric in spinor arguments and alternating in family arguments. A left-Weyl Lorentz scalar uses a symmetric full internal/family tensor, so this ordinary bracket is **not** a physical Yukawa. No superalgebra is introduced. The grade -2 module is not the lone accepted doublet scalar; keeping it as an independent physical field would introduce a 10x3 complex representation, with extra family content and separate reality/physical assumptions.

## 2. Induced supplied-family maps and actual evaluations

For each sector, existing full-rank evaluations E identify R tensor K with its actual supplied ambient. The new request retains actual source/target common-family objects, every ambient arrow A and normalized simple arrow r. Supported domain: the same actual simple action family and exact coefficient field; simple arrows must intertwine that same tuple. This does **not** implement general heterogeneous A1/division/field joins.

Compute B=E_t^-1 A E_s and C=(r^-1 tensor I)B. Extract k from the first simple diagonal block, then check the entire B=r tensor k equation. Invertibility, Schur End(R)=C, and equality of k across **all six** sectors, including neutral, are checked. A disagreement is rejected, not repaired by a basis change. Because r is actual supplied data, the induced k is unique. If r is itself only specified projectively there remains a C* torsor: rescaling r by lambda rescales k by lambda^-1. This code does not select a projective normalization. Identity/composition follow by cancelling E and actual simple maps; explicit supplied finite cell paths multiply calculated k with actual endpoint identity checks. Nontrivial monodromy is retained unless a cell is declared.

The coefficient basis operation constructs actual matrices for General, Symmetric and Alternating forms, with dimensions n²,n(n+1)/2,n(n-1)/2. Existing small gauge Hom bases are consumed, not recensused. Same-sector gauge tensors are projected to flip eigenspaces; their actual family basis has the same exchange parity. Distinct sectors use arbitrary matrices. `Result.evaluate` undoes E on **ambient vectors**, contracts actual gauge/family/scalar entries, and returns an exact field value. The neutral Majorana evaluator similarly uses the computed gauge-trivial sector and arbitrary symmetric family matrix; no rank-one mass restriction is imposed. The accepted controls use supplied K of dimension TWO, deliberately separate from the parabolic K of dimension THREE.

The evaluated-global-coupling production operation retains actual source/target coupling and transport parents, applies actual ambient A to both matter arguments and k^-T Y k^-1 to coefficients, and compares actual trilinear values on the supported same-scalar/same-simple-frame domain. No arbitrary scalar-arrow or dual/conjugate-family variant is silently accepted; those extensions remain finite work. Free SM coefficients need not be SU3_F invariant. In particular F3 tensor F3 has no singlet, so family-unbroken Majorana coefficients for this fundamental are not arbitrary; a spurion/broken-family or enlarged-scalar hypothesis is necessary. This is not yet a full extra-family-gauge interaction construction.

## 3. Calculated colour-fixed scalar functor

`Session106Scalar` starts with actual full W+W* scalar and colour generators. The invariant metric on the compact colour algebra is **G_ab=-Tr_W(X_a X_b)**; it is calculated and checked rational positive definite. There is no assumed orthonormal basis. Its Casimir is C=-sum_ab (G^-1)_ab rho(X_a)rho(X_b). Compute c=Tr(C²)/Tr(C), and verify C²=cC. Both the zero and nonzero eigenspaces must occur, so the minimal polynomial is exactly x(x-c). Construct P0=I-C/c, and check idempotence.

A separately stacked system of every colour generator gives its simultaneous kernel, compared with im(P0) by dimensions and actual maps. Reality compatibility P0 J=J conjugate(P0), full surviving-gauge commutation, exact embedding, induced reduced action, and restricted antilinear involution square are calculated. This derives all coefficients and ranks from matrices, not a target projector. On the ordinary model the expected c is 8/3 for this trace normalization and fixed real dimension 4. The complexification has dimension 4 (H+H*), corresponding to **one complex weak doublet**, not two independent scalar fields.

The 84 existing gauge tensor spaces are restricted by the actual scalar pieces' colour-fixed equations. The 42 doublet-piece spaces include all zeros; expected nonzero channels are four. Full-vector triplet channels, including corrected **DNT**, remain available in the unreduced model. Selecting this canonical fixed-point functor as the *physical scalar carrier* is X_scalar, not implied by an unbroken-colour vacuum. No new A,H,J,Gamma,D or non-isomorphic S95 spectral domain was recovered, and the 5464-branch no-survivor result is not replayed or evaded by a comparator.

The new alternating singlet-form producer projects the complete actual Hom to the dual by (B-B^T)/2 and retains an independent basis using the existing exact field row engine. It does not promote an alternating pairing to a Majorana mass or neutral vector.

## 4. Finite geometry and global coefficient laws

The new pair-frame operation accepts any supported rational O(4) isometry, not just signed permutations. It transforms both actual normals, flips epsilon on reflections, derives both duality action matrices from the existing Omega endomorphisms, and checks the projection/right-action squares. The actual soldered-to-octonion comparisons compose to the octonion fold-axis square. Embedded/opposite/external quaternion objects remain different; an independent same-fibre pair does not provide a sequential reset event. Pair-order changes reverse both bivectors; an unoriented pair retains a sign torsor, not a preferred unit. General exact algebraic-field joins, geometric-plane->A1 and actual supplied Regge/history comparison remain unimplemented, not mathematical no-go results.

The coefficient-edge operation takes independent transition k, arbitrary connection link T, endpoint frames and arbitrary coefficient Y. It calculates T'=g_t T g_s^-1, k'=g_t k g_s^-1, determinant character det(k), and the coefficient section law; it checks the actual covariance squares. It does **not** demand Y be parallel or T flat/invertible. A full determinant/vacuum line bundle, heterogeneous cover, orientation local system, defect descent, real/chiral completion and curvature-loop producer remain unfinished. The old finite Weyl skeleton and its supplied lift relations are reused, not replayed or promoted to full topology.

A separate Spin base remains sufficient for a conditional Weyl field theory. Existing SM gauge symmetry cannot compensate the Spin sign on a trivial neutral singlet. Even for 15 states, U,D have identical colour-centre character and charges differing by 6, forcing z^6=1 when both are -1, whereas E requires z^6=-1. A separate family SU3 centre has odd order 3 and cannot supply a scalar -1 on its fundamental. No new Spin^G/B-L/extra-U1 premise is imported. These representation obstructions do not prove every possible extended theory fails.

## 5. Compatible theorem and architecture

`Session106Global.Theorem` is v2, retaining the actual old v1 theorem, its actual full scalar parent, the computed reduced functor and actual supplied-family evaluator. All identities must agree. It yields a **conditional reduced-scalar and evaluated supplied-family tensor extension**. It does not assert that the parabolic quotient has been connected to those parents. Old v1 16/10 constraints are untouched; optional 15-state removal is not selected. T1 remains positive under the full B89_scoped+supplied-A1 and S104 equipped-category premises. T2 and T3 remain NOT_CLOSED.

Nine operation families are registered into the existing localCarrierDescent owner via exactly:

`CCDRSession106Operations.register(localCarrierDescent, exceptionalLieRepresentation, this);`

This occurs immediately after the existing E8 owner initialization in ConcreteMathematics. The registrar checks actual existing owner identities and one-time attachment. The existing S105 constructor registration and Tannakian-before-local order remain unchanged. `Session106TypedGraph` orchestrates only normal unary/flat registered transfers using the S105 adapter and owner-qualified aliases. No second algebra, solver, shadow registry, recursive initializer or desired family count input is introduced. Focused tests exercise public operations and actual parent rejections; independent exports cannot replace Java identity controls.
