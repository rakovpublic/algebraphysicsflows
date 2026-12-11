# Task056 — field-explicit module certificates and fold-selection counterexample

No complete Standard Model derivation is claimed. The following are exact finite-dimensional results with explicit inputs. No literature-wide novelty, independent human review, second-model review or proof-assistant certification is claimed. P4 below refers to supplied mathematical proofs; computation independently checks examples, not the universal proof.

## 056-A: distinguish real irreducibility from complexification

### Assumptions and definitions

Let V_Q=Q^n, n>0, and let g1,…,gr be a nonempty supplied list of rational n×n generator matrices. Their action need not initially be a Lie representation. Set A_R to the unital associative algebra they generate on V_R. Let G be rational symmetric positive definite and X*=G^(-1)X^tG. The executable sufficient hypothesis is

`g_i* in span_R{I,g1,…,gr}` for each i.

This is stronger than A_R*=A_R. It is checked exactly over Q using ranks; scalar extension preserves the ranks. No assumption of associativity is made about octonions: A_R is the associative algebra of **linear operators**, not the octonion product.

Let C_Q={X:[X,g_i]=0 for all i}, c=dim_Q C_Q, and h=dim_Q{X in C_Q:GX=X^tG}. These are kernels of rational linear equations. Their real/complex solution spaces are scalar extensions of the rational kernels. In particular the **real dimension** of C_R is c, and the **complex dimension** of the commutant on V_Q⊗C is also c, not 2c.

### Theorem A

Under the displayed adjoint-stability hypothesis:

1. V_R is irreducible iff h=1.
2. V_Q⊗C, with the complex-linearly extended original generators, is complex irreducible iff c=1.
3. Consequently a real-irreducible module with a 2D or4D real commutant is **not** irreducible after complexification. Task055's real certificates must not be upgraded to complexification certificates.

### Proof

Every invariant real subspace W is invariant under each g_i* because the adjoint is in the stated unital span. Therefore W^perp_G is invariant and the G-orthogonal projection onto W commutes with every generator. If W is proper and nonzero, its projector is a nonscalar self-adjoint member of C_R. Conversely a nonscalar self-adjoint member has at least two distinct real eigenvalues by the finite-dimensional spectral theorem; its proper eigenspaces are invariant under the generators. Thus absence of a proper W is equivalent to the self-adjoint commutant consisting only of R·I, i.e. h=1. This completes and recalls the real part of Task055; it is not counted as a new proof there.

On V_C the same G defines a positive Hermitian form and the complex-generated operator algebra is adjoint-stable. If the complex commutant is only C·I, an invariant subspace would again supply a nonscalar orthogonal projector, impossible. If the representation is complex irreducible, every commuting complex endomorphism has an eigenvalue λ; its kernel for X−λI is a nonzero invariant subspace and hence all of V_C, so X=λI. Rational linear equations commute with extension to C, giving commutant dimension c and proving2. Statement3 follows.

If adjoint stability fails, c=1 is **not** sufficient: generators E11,E12 on R² preserve span(e1), yet have scalar commutant. The implementation retains this counterexample and returns −1 (inconclusive), not1, for complexification.

### Implementation/output

Existing `DAOJointModuleDecomposition.complexificationCertificate(G)` returns one row:

`[adjoint-stable, c, h, real-irreducible-sufficient, complexification-irreducible]`.

The last entry is1 or0 under the checked hypothesis and−1 otherwise. An h>1 already witnesses real reducibility, but the operation deliberately does not extend its advertised iff complexification test beyond the checked adjoint-stable domain. Positive-metric failures raise native MathFailure, not a negative physics verdict.

**Status:** P4 conditional finite theorem, with P3 exact examples; physical module selection UNDERDETERMINED.

## 056-B: a chosen complex structure is a different construction

### Additional input

Supply J∈Mat_n(Q) satisfying

`J²=−I`, `J^t G J=G`, `[J,g_i]=0`.

Then n is even, J*=−J, and V_R becomes a complex vector space V_J by defining i·v=Jv, of complex dimension n/2. A compatible Hermitian form, with first argument conjugate-linear, is

`H(v,w)=v^tGw − i v^tGJw`.

The conditions on J make this positive Hermitian. They do not determine J from geometry, chirality or the octonion product.

Let C_J={X∈C_R:[X,J]=0}. Let h_J be the real dimension of its G-self-adjoint part.

### Theorem B

Under the original adjoint-stability hypothesis, V_J is complex irreducible iff h_J=1.

### Proof

If W is a complex invariant subspace, it is a real invariant subspace stable under J. Its G-orthogonal complement is invariant under the original adjoints and under J because J*=−J. The G-orthogonal projector commutes with both the original generators and J, is self-adjoint, and is nonscalar unless W=0 or V. Conversely every nonscalar self-adjoint member of C_J has proper real eigenspaces; each is J-stable, hence a proper complex invariant subspace. Rational kernel dimensions compute these real solution-space dimensions exactly. This gives both implications.

`complexModuleCertificate([G;J])` solves the **joint** commutant equations, then the self-adjoint constraints. Output:

`[original-adjoint-stable, dim_R C_J, h_J, V_J-complex-irreducible]`.

Again−1 denotes failure of the sufficient adjoint-stability hypothesis, not failure of complex irreducibility. Invalid J/metric/shape is rejected.

### Constructive conjugate splitting of the complexification

On V_Q⊗C define

`P+=(I−iJ)/2`, `P−=(I+iJ)/2`.

From J²=−I:

- P±²=P±, P+P−=0, P++P−=I;
- JP+=iP+ and JP−=−iP−;
- both commute with every supplied generator;
- both are Hermitian for the extended G;
- complex conjugation exchanges them; their complex ranks are n/2.

The last assertion follows because the real J has complex eigenvalues±i, conjugation gives equal multiplicities, and the two eigenspaces sum to dimension n. The `complexEigenprojector([G;J])` operation returns the existing rational-matrix **realification**

`R(P+) = 1/2 [[I,J],[-J,I]]`, a2n×2n matrix of real rank n.

It explicitly checks idempotence and rank; the complementary projector is I−R(P+). Associative matrix composition here represents linear operators only; the native nonassociative algebra is not changed.

### Native octonionic application, beyond comparison matrices

The existing native eight-dimensional stabilizer computation fixes the **selected** imaginary unit l=e4 in O(Q). Its actual inner derivations restrict to W=span{e1,e2,e3,e5,e6,e7}, the norm-orthogonal complement of span{1,l}. The new operation constructs this six-dimensional real module by restriction of those actual octonionic derivations, not by inserting Gell-Mann matrices or a particle table. It computes J=L_l|W by native octonion multiplication. Alternativity gives l(lx)=(l²)x=−x, so J²=−I. Every stabilizing derivation D satisfies D(lx)=D(l)x+lD(x)=lD(x), hence [D,J]=0. Norm preservation supplies the positive Euclidean metric and skew adjoints.

The native exact kernels give c=2 and h=1, and after adjoining J give dim_R C_J=2 and h_J=1. Thus this **selected-unit complement** is complex irreducible of dimension3 as V_J, whereas its six-dimensional complexification splits into the two conjugate complex3D eigenspaces. The realified projectors have shape12×12 and rank6. This certifies the complex irreducibility/conjugate-splitting obligation for an actual existing octonionic module; it does not newly derive the stabilizer Lie algebra, already implemented in the baseline, or identify this triplet as physical quarks.

An independent Python check uses an oriented Fano-plane multiplication table, not Java's Cayley–Dickson product. It verifies two finite monomial transformations fix l and preserve all64 basis products. Finite-group Reynolds averaging on their W-action gives commutant dimension2 and symmetric part dimension1, agreeing with the native nullspace certificates. Adding J retains dimensions2/1. No octonionic multiplication is replaced by an associative representation in the proof or implementation.

The choice l, its geometric source, whether any vacuum selects W, and its coupling to weak, Lorentz/chiral and hypercharge sectors remain unresolved. J→−J exchanges the conjugate eigenmodules. No generation multiplicity is obtained.

### Exact examples and boundaries

| Supplied real module | c | h | real irreducible | complexification | Chosen commuting J module |
|---|---:|---:|---|---|---|
| One planar rotation J |2|1|yes|reducible, eigenvalues±i|one complex line, irreducible|
| Symmetric E11 and E12+E21 on R² |1|1|yes|irreducible|no commuting real J can exist|
| Left quaternion i,j on H_R |4|1|yes|reducible|right quaternion i makes complex dimension2 irreducible|
| Two identical planar-rotation blocks |8|4|no|reducible|two identical complex lines, reducible|
| E11,E12 |1|1|not certified, actually reducible|−1 inconclusive|not used|

Non-Euclidean positive metric G=diag(1,4), J=[[0,−2],[1/2,0]] is tested exactly; singular/nonpositive metrics, invalid J², nonorthogonal J and noncommuting J are rejected.

This resolves a **certificate problem on supplied modules**, not the physical selection problem. In particular:

- complexification doubles the complex dimension relative to choosing J on V_R;
- P± are internal complex-eigenvalue projectors, **not Lorentz/Weyl chirality projectors**;
- J and−J are equally compatible with the unoriented input constraints; conjugate splitting does not select a handedness;
- no spacetime-to-module map, Standard Model charges, generations or anomaly-free spectrum follows;
- these operations belong to the DA/O supplied-module owner. They do not solve any Two-Tier admissibility/gauge problem.

**Status:** P4 conditional finite theorem, P3 independent exact examples. Physical chirality NOT DERIVED.

## 056-C: positive self-extent alone does not select the advertised fold axis

### Claim tested

Synthesis §21.9.2 imports companion CCDR §3.7.2, whose bridge asserts

`ell_a = ell0(1+cg U_a/U0), cg>0 ⇒ argmin U_a = argmin I_(k−1)(fold a)`.

OP19 is phrased as proving positive cg so that the equivalence becomes a theorem. We test whether **positive cg alone** is sufficient. We do not assume boxes solve the Einstein equations or represent a physical CDT ensemble.

### Explicit finite geometry

Take a spatial box B=∏[0,ell_b] with n≥3 positive rational extents. Define “fold a” for this test as the coordinate quotient onto the remaining m=n−1 spatial directions. The residual box has

`V_a=∏_(b≠a) ell_b`,

`A_a=2 V_a Σ_(b≠a) 1/ell_b`.

The dimensionless normalized isoperimetric ratio is I_a=A_a/V_a^((m−1)/m). To compare exactly without irrational roots, compute

`Q_a=I_a^m=A_a^m/V_a^(m−1)=2^m V_a(Σ_(b≠a)1/ell_b)^m`.

As m is fixed and every quantity is positive, minimizing Q is equivalent to minimizing I. Raw A/V is different and is not substituted for I. Uniformly scaling all ell by t>0 multiplies V by t^m and A by t^(m−1), leaving Q unchanged.

### Counterexample matching four spatial directions of a4+1D bulk

Let ell0=cg=U0=1 and U=(1,2,3,100), so **exactly** ell=(2,3,4,101), strictly increasing and with cg>0. No sign or approximation ambiguity occurs.

| Deleted axis a (zero based) | U_a | V_a | A_a | Q_a=I_a³ |
|---|---:|---:|---:|---:|
|0|1|1212|1438|371694959/183618|
|1|2|808|1228|28934443/10201|
|2|3|606|1022|266865662/91809|
|3|100|24|52|2197/9|

The unique occupancy minimum is axis0; the unique normalized geometric minimum is axis3. Every comparison is an exact positive rational inequality. For example Q0≈2024.28 while Q3≈244.11. Thus positive self-extent is **not sufficient** for the stated abstract geometric implication.

The canonical spatial/spacetime index conventions are inconsistent, as recorded in the architecture audit. The insufficiency is not dependent on choosing the four-spatial-direction interpretation: for **five spatial extents** ell=(2,3,4,5,101), again ell=1+U with positive cg, the normalized residual4D scores also have unique minimum at the largest axis. In particular deleting the shortest gives Q=533944956348001/13909063500, while deleting the largest gives Q=35153041/6750. This is the same explicitly defined spatial quotient model, not a claim to resolve the canonical dimension convention.

### Sharp theorem for three spatial extents

For0<a≤b≤c with residual rectangles,

`I²(x,y)=4(x/y+y/x+2)`.

On r≥1, f(r)=r+1/r is increasing. Deleting the middle extent leaves aspect ratio c/a, at least as large as c/b and b/a, so it cannot be a strict optimum. For distinct a<b<c compare the two endpoints:

- delete shortest a iff ac<b²;
- delete longest c iff ac>b²;
- both endpoint deletions tie iff ac=b².

Proof: compare c/b and b/a using monotonicity of f. Equal-extent degeneracies are retained explicitly by the implementation; the cube has all axes tied. The entire exact integer grid1≤a<b<c≤13 independently checks this criterion. This is an analytical classification in this model, not a numerical guess.

### What this falsifies and does not falsify

**FALSIFIED:** “cg>0 by itself proves shortest/least-occupied-axis minimizes the normalized residual isoperimetric ratio,” over the explicitly defined box coordinate-quotient class. The claim needs additional geometric/dynamical hypotheses beyond the positive correlation. The gap is strict, so small smooth approximations of the boxes retain it by continuity of volume and area; corners alone do not explain it away.

**NOT FALSIFIED by this example:** χ→1, existence of CCDR dimensional reduction, all self-gravitating solutions, a specific constrained variational flow, or observed weak chirality. If the intended fold includes a shape-relaxation process or excludes these geometries by a field equation/constraint, that exclusion/process must be stated and solved. If every quotient is unconstrainedly relaxed to a sphere, normalized ratios tie and do not by themselves uniquely select the shortest axis either.

**UNDERDETERMINED:** the terminal largest-radius conclusion P-A31, to the extent that it relies only on this bridge. Even a pointwise shortest-axis rule would not order an evolving cascade without persistence/order-preservation assumptions for occupancies and extents. OP20 orientation and the spin/gauge mapping remain additional obligations.

**Status:** P4 finite counterexample and three-extent theorem, P3 exact independent verification. Geometric implication is FALSIFIED in the specified model; full physical fold selection remains CONDITIONAL/UNRESOLVED. The hard core is unchanged.

## Independent checks and native integration

Java computes exact nullspaces/ranks for A/B using existing RationalMatrix. Independent Python instead uses finite-group **Reynolds averaging** for planar rotations, dihedral symmetries and quaternion groups: the trace of the conjugation-average idempotent gives the commutant dimension; adding the commuting J group and the symmetric-part projector gives the Hermitian dimensions. This does not repeat Java's linear-system algorithm. Exact projector identities are independently checked with Fraction arithmetic.

For C, Python enumerates every boundary face and multiplies its side lengths; it does not reuse Java's reciprocal-sum formula. It checks all exact scores, scaling, relabelling, ties and the full three-extent grid. Java independently tests invalid domains and all ten new registered operations through the original typed flows, including DAOModuleFlow facade methods. Final verification counts/logs are recorded separately, never inferred from this proof document.

Production source changes: existing DAOJointModuleDecomposition, RationalOctonionDerivations, DAOModuleDecompositionAlgebra, DAOModuleFlow, CCDRFinitePathAlgebra; one new concrete supporting geometric object CCDRBoxFoldGeometry. No new algebra owner, arithmetic/matrix library, registry, dispatch engine or flow framework. No native octonionic or Dixon product is replaced.
