# S104 finite constructive statements and limits

Continuation note: `CONTINUATION_THEOREMS.md` adds an explicit choice-dependent A1/division intertwiner, consumes all39 Spin lifts for new weak squares, and completes the branching/Fock/orbit/source-boundary integration. The initial-epoch statements below remain scoped to their original receipts; current verification is bound separately.

These statements concern the supplied mathematical objects. None identifies an internal compact representation with a spacetime Weyl spectrum. The original CCDR working axioms remain assumptions, including AD-226's operational sequential event and q_source=1. Their independent non-entailment is not a contradiction. No new physical premise is adopted here.

## 1. Recovered oriented A1 edge (reused theorem, new consuming export)

The recovered implementation is `Session89Local`, using `Session88Clifford`, `Session86Gauge`, `Session84Base`, and `BiCayleyStandardModelChain.ofModel`. Registered historical IDs include `CCDRFinitePath.b89-base`, `levi-centre-89`, `central-cut-89`, `edge-orient-89`, `edge-reverse-89`, `local-sm-89`, and `fold-transport-89`. The original report is `SESSION89_REPORT_T6191_PLUS.md`, especially §§4–7. Its task range is T6191 onward; the primary local claims are T6206–T6218/T6222 and the later root calculation T6331. The source manifest binds exact committed blobs and SHA-256 values; no historical receipt is a new S104 check.

B89_scoped consists of X10, X22[I86], X23b[I86], X23a[AD-76 definition, Variant A], X_TENSOR_alg[derived over I88, AD-90], and HC_P7[AD-54 formal premise]. It is not an unconditional claim that every physical fold supplies these objects. The S88 labels supply actual pure-spinor representatives. The second is orthogonalized against the first in their pencil. Their maximal isotropic five-spaces intersect in dimension three. An orientation chooses which endpoint defines the trace cut.

On the fixed even-subset Clifford spinor space S+ of dimension16, compact so(10) consists of the first45 skew-Hermitian Clifford bivectors; the historical `kS()` also appends iId. The local Levi computation uses the first45; the model chain separately removes scalar trace. Solving preservation of the two spinor rays gives the edge Levi; imposing the endpoint half-Peirce trace gives its oriented central cut. The existing code computes actual matrices, exact joint projectors, root vectors and Cartan data. It does NOT obtain its generators from `StandardModelGaugeModule`.

The endpoint central functionals coincide in three independently specified constructions (Peirce trace, trace/Killing orthogonality, and pure-spinor functional), but reverse with the edge. The original positive theorem is retained: `LOCAL_SM_DERIVED_OVER[B89_scoped+oriented-edge]`. Its same-generator local module and primitive charges can be exported without changing the historical tabular operations. The new producer recomputes one explicitly addressed native edge and retains its orientation, actual source/target spinors, action, sectors, root certificates and charge operator. It does not use `edges()`'s expensive all258-edge action cache.

The original `local-sm-89` operation emits ideal/root and highest-weight rows, not an analytic chirality theorem. `edge-reverse-89` separately emits gravitational/cubic charge sums. Internal S+ parity and oriented assignments must not be renamed spacetime chirality. Historical claims of all perturbative/global anomalies require their separate action/spectrum assumptions; S104's new trace checks must be read in their recorded scope.

## 2. Reconciliation with S103

The local A1 carrier is S+ for an oriented edge in the imported Clifford context. S103's complete finite path-image module has dimension140 with image M26⊕M104⊕M2; its root algebra and its equipped rank-four quadratic block are other objects. Equality of a root type is not a carrier map. No common-parent functor or intertwiner identifying the complete S103 object with the A1 module has been constructed here. Neither result negates the other. No component, including15:0, is removed or changed.

## 3. Covariant law family (new, explicitly declared End(M) model)

For the full matrix algebra End(M) acting tautologically on M, every invertible module frame g induces alpha(a)=g a g^-1 and satisfies g rho(a) g^-1=rho(alpha(a)). Differentiation gives [X,rho(a)]=rho([X,a]); centralization is only the case D=0.

For an invertible supplied module link T, let phi(a)=T a T^-1. With independently supplied source and target frames, T'=g_t T g_s^-1 and phi'=alpha_t phi alpha_s^-1. Direct substitution proves T' rho_s(alpha_s a)=rho_t(alpha_t phi(a)) T'. A discrete difference T x_s-x_t transforms by g_t. Products compose with the middle frames cancelling; inverses transform with source and target exchanged. A loop transforms as g_v H g_v^-1, not as Id.

The production family actually calculates these transformations and retains actual module-space parents and tensor roles. A missing link stays absent. A separately supplied singular linear link transforms as a linear map but has no induced conjugation isomorphism. This does not establish that the physical source supplies such singular overlap maps. The End(M) product and supplied positive h (default I) are explicit model data, not inferred P7 structure. The continuation adds real/complex/grading structures, with their correct linear or antilinear variance and fixed/field roles.

P'=gPg^-1, beta'=g^-T beta g^-1, h'=g^-dagger h g^-1. A declared fixed beta or projector imposes the corresponding stabilizer equation; it cannot be silently changed into a field. A freely transforming beta restores covariance of laws but not invariance of a nondegenerate vacuum. No Yang–Mills dynamics, action principle or gauge-force identification follows from this kinematic theorem.

## 4. Fixed-form Route A is closed on its equipped carrier

For any nondegenerate symmetric beta on a complex four-space, its complex infinitesimal isometries have dimension6. The real compact intersection with su4 therefore cannot contain su3 (dimension8). If X^T beta+beta X=lambda beta, contraction with beta^-1 gives 2tr X=4lambda, so the su4 form-line stabilizer has lambda=0 as well.

For h=beta=I4, the intersection is real so4. A Hermitian line projector reduces it to dimensions3,2,1 for a real, isotropic and generic complex line respectively. Write z=x+iy after phase rotation with x perpendicular to y; rho=|z^Tz|/(z†z). At rho=1 only one real direction is fixed, at rho=0 a simultaneous phase rotation remains, and in the generic case both real directions are fixed separately. Production computes the kernel [X,P]=0 inside the six actual skew matrices. This is a scoped obstruction, not an obstruction on S+, O or H. No further arbitrary-projector search is warranted.

## 5. Actual-u colour module (new consuming family, classical algebra reused)

For every supplied nonzero imaginary rational octonion u, production forms the independent inner-derivation span from D_ab=[L_a,L_b]+[L_a,R_b]+[R_a,R_b] using the existing multiplication table, then solves D(u)=0. The input is not ignored. The legacy e4-only operation is unchanged and explicitly documented.

Let n=||u||². On the imaginary complement to u, alternativity gives L_u²=-n Id. Skewness of imaginary left multiplication preserves the complement. After explicitly imposing orthogonality to span{1,u}, its +i sqrt(n) eigenspace over the recorded exact field Q(i,sqrt(n)) is a complex three-space. Without those constraints L_u also rotates the plane span{1,u} and has an extra complex singlet; this was the real first-gate defect, preserved in EPOCH1_FAILED.json and corrected, not hidden. Restricting the actual derivations through the computed eigenspace embedding gives its fundamental action and induced Hermitian Gram. The negative eigenspace is the conjugate, not three additional states after already using the chosen complex structure. At u=0 the stabilizer is G2 and the complex-structure reduction is undefined.

The compact real G2 orbit of fixed positive norm is a sphere: a unit imaginary element extends to an orthonormal Cayley frame; multiplication-preserving identifications of such frames give transitivity. The stabilizer action is faithful on the six-real complement, preserves its complex structure and Hermitian form, and its traceless compact image fills su3. The simply connected compact stabilizer is SU3, not PSU3: its centre acts nontrivially on this fundamental. Distinct positive norms are distinct compact-real orbits. Rational coordinates do not imply transitivity by rational automorphisms, nor rational normalization when n is not a square. The implementation explicitly supports bounded rational axes and records the needed extension.

For every actual automorphism G, D -> G D G^-1 carries the stabilizer of u to that of Gu, and G L_u=L_Gu G intertwines complex structures. This proves the covariant family and its overlap law for *supplied actual automorphisms*. A bundle reduction further requires an actual section u_v and actual transition maps G_ts with u_t=G_ts u_s. Such complete physical overlap data are not produced here. An invariant scalar cannot equivariantly select a nonzero vector, since that would be a G2-fixed imaginary vector. A new nonzero orbit section is therefore an explicit candidate premise, not an adopted fold map.

## 6. Quaternion module and actual S103 half-spin map (new compatibility)

Production derives L_i,L_j,L_k and R_r from quaternion multiplication. L_a L_b=L_ab, R_a R_b=R_ba and [L_a,R_b]=0. Unit left multiplications form a faithful Sp1 module. The algebra component is the inner automorphism a -> q a q^-1, and L_q L_a L_q^-1=L_(q a q^-1). Thus (Ad_q,L_q) is an actual algebra/module pair. q=-1 acts trivially on H as an algebra but as -Id on the module. Aut(H)=SO3 and Sp1=SU2 are not the same action.

A supplied nonzero imaginary right axis r supplies R_r/sqrt(||r||²), and its +i eigenspace is the complex doublet. Without it, complexifying the real four-space gives doubled multiplicity. No right-axis or weak factor is physically selected.

Using S103's existing gammaFour103 matrices, each actual real skew matrix X=L_i on H lifts by X -> sum_(a<b) X_ab gamma_a gamma_b/2. This fixes a common Lie-generator identification *before* solving Hom. Restricting to both chirality eigenspaces and solving the existing coefficient-aware actual-action Hom equations produces a nonzero invertible intertwiner with one half, and no Hom to the opposite trivial restriction. Orientation exchanges the labels. This initial Lie-module calculation is not itself a new verification of the39 loop lifts, not the vector representation (2,2), and not Lorentz Spin(1,3). The continuation separately consumes all39 actual supplied lifts for new quaternion/moving-axis/half-spin squares.

## 7. Conditional common action and exterior family

A new, explicitly declared product model puts the produced colour and quaternion fundamentals in a direct sum. Block-zero extension proves commutation and identifies the exact generator tuple; no unrelated generators are aligned by index. Compactness, tracelessness and full special-unitary image are checked with each actual induced Hermitian form. This is a genuine common action in the candidate model. The initial epoch did not provide an intertwiner. The continuation constructs an explicit choice-dependent Fock/metric intertwiner to the recovered A1 cut, including a computed real Lie-basis identification; it still supplies no canonical source-selected map or functor to the complete S103 finite carrier.

Applying the existing coefficient-aware exterior derivative on increasing subsets gives grades0,2,4 and total dimension16. The invariant (p,q) subspaces are obtained by counting actual colour and weak basis indices, then restricting through their actual embeddings. Their dimensions and weights arise from this construction, not a stored particle table. Up to ordering, the six weights are c, c+2a, c+a+b, c+2b, c+3a+b, c+2a+2b with multiplicities1,3,6,1,2,3. The representation labels follow from the actual exterior actions; complexification/conjugation are not extra copies.

For formal all-left-Weyl traces, independent subset enumeration and actual generator traces give L=2c+3a+2b, mixed colour and weak coefficients L (fundamental index1/2), gravitational trace8L and cubic

`L*(8c²+8(3a+2b)c+36a²+24ab+20b²)`.

The pure colour cubic tensor vanishes and there are four weak doublets counting colour multiplicity. These are internal/formal anomaly statements, not a derived chiral spacetime spectrum.

The free vacuum yields the saturated integral lattice a=2s, b=t, c=-3s-t, rank2. Production computes the kernel of the actual trace equations using the existing integral Smith engine and checks all cubic polarizations on it. Extra circles are retained. Ordinary exterior instead has its canonical uncharged unit vector c=0; its complete two-character parent is constructed first, then the primitive anomaly-free character is computed from the lattice, with colour-negative display convention. This derives (-2,3), not a caller-provided hypercharge vector. Charge scale, electric normalization and coupling are not derived.

For r central circles, all p,q blocks contribute character relations in Z/dim(W3) + Z/dim(W2) + Z^r. Smith invariants of the quotient give the Pontryagin dual of the full central kernel, including any continuous circles. The ordinary primitive branch gives Z6. It is not transferred to another cover.

For Spin/half-determinant implementation, c_j=-(dim(W3)a_j+dim(W2)b_j)/2 and the actual cover is `{(g3,g2,z,lambda): lambda²=product z_j^(3a_j+2b_j)}`, acting by lambda^-1 Lambda_even. Its connectedness depends on the determinant-character parity; when the determinant character is even the pullback may split. Production retains lambda as an extra character with its defining relation when computing the kernel. All a,b are formally anomaly free on this branch. Preserving a ray does not fix c, and Clifford covariance does not fix implementer phase.

## 8. Ablations and physical boundary

Removing the nonzero octonion axis restores the G2 boundary and destroys the reduced complex fundamental; removing the right complex structure leaves doubled complexification. Removing the declared common product/direct sum removes this common-action theorem; it does not refute either separate module. Allowing a charged vacuum changes the anomaly-free lattice rank from1 to2. Switching to the half-determinant cover changes the periods/kernel problem. Keeping beta fixed on the same S103 four-space excludes unbroken colour there, but does not touch the separate octonion model.

No source-selected post-fold map into the A1 oriented-edge datum, octonion orbit section or quaternion right structure has been supplied by the new construction. No full physical geometry-to-matter functor, Lorentz structure, Dirac/domain/index problem or family count is asserted. The historical native-arrow denominator remains10, with zero new native physical arrows. These boundaries do not erase the positive local and conditional finite results. The task ledger distinguishes missing finite software from missing physical premises; it does not call every boundary a completed negative theorem.
