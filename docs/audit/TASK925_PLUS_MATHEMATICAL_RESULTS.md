# Session 38 — exact results T925–T934

**SM `NOT_DERIVED`; P1–P6 `OPEN`; physical gates `0/36`.**

Input is the dynamically resolved `f71d2e89122a9eb00750d9d2cf1b52ce505733b2`, not an old patch. `PROVEN` below means the stated finite/algebraic theorem, not a physical gate. Supplied metrics and Dirac parameters remain supplied. No SM charges, masses, Yukawas or generations are introduced. For the NEW constructions, 'KO6' throughout means the prompt's explicit requested signs `J²=−1`, `JD=DJ`, `J Gamma=−Gamma J`; no physical KO-dimension is selected by this label. Historical J_C²=+1 sign tests are not assertions that J_C meets this requested new sign pattern.

## 1. Audit of T919–T924 and conventions

### 1.1 The represented algebra and two different complex carriers

Use the actual soldered product and native lifted derivations, as constructed in `FiniteAlgebraFieldAction.s36Carrier`. On the first real eight-space the two commuting derivation halves preserve the decomposition `1 + Lambda²_epsilon + V` of dimensions `1+3+4`. The generated unital real algebra is contained in `R + M3(R) + M4(R)`. Exact closure gives dimension26, equal to `1+9+16`, hence equality, not just an abstract dimension identification.

On the second real eight-space, the stabilizer su3_n fixes `span_R{1,n}` pointwise, preserves its orthogonal six-space and commutes with L_n. A generated element is scalar with the SAME scalar on the two fixed lines, and complex-linear on the six-space. Thus its unital closure is contained in `R + M3(C)`; dimension19 establishes equality. The commutant is `M2(R) + C`, dimension6. The first commutant is `R³`, dimension3. The Java certificate verifies these containments, exact closure dimensions and commutants; the independent Fraction control reconstructs the product and generators.

All generators are skew-transpose in the actual coordinate metric. Consequently their generated unital algebras are transpose-closed: transpose reverses a word and negates its generators. This is a native operator adjoint, not an invented involution on the nonassociative octonion product. A finite-dimensional real operator *-algebra in a positive Hilbert metric is semisimple (orthogonal complements of invariant subspaces are invariant; complete reducibility). Therefore:

```
A_R = (R + M3(R) + M4(R)) tensor_R (R + M3(C))
    = M1(R) + M3(C) + M3(R) + M9(C) + M4(R) + M12(C).
```

Its radical is0, centre `R³ + C³` (real dimension9), semisimple quotient itself. The involution is transpose on real factors and conjugate-transpose on complex factors.

**External complexification, used by the T919 Java operation.** `M_C = (E tensor_R E) tensor_R C` has complex dimension64. The faithful complexified algebra has nine factors, ordered as:

| i | n_i | literal left multiplicity r_i | inherited Gamma |
|---|---:|---:|---:|
|0|1|2|+|
|1|3|1|+|
|2|3|1|+|
|3|3|2|+|
|4|9|1|+|
|5|9|1|+|
|6|4|2|−|
|7|12|1|−|
|8|12|1|−|

`sum n_i²=494`, `sum n_i r_i=64`, `sum r_i²=18`. Complexification of the injective real matrix maps is injective; tensoring injective maps over a field stays injective. For finite-dimensional unital represented algebras, expand an operator in a tensor basis of End(E) to get `(B1 tensor 1)' = B1' tensor End(E)`; intersect with `(1 tensor B2)'` to obtain `A'=B1' tensor B2'`. Thus complex dimension494 versus18 is a valid order-zero obstruction on this external carrier. Anti-linear conjugation is a conjugate-linear vector-space bijection and preserves complex dimension; calling J linear was inaccurate.

**Native I-polarisation is different.** Regarding the original real64-space as complex via `I=1 tensor sL_n` gives complex dimension32. B2's complex linear span there is `C + M3(C)` of dimension10, not19; B1's is dimension26. The faithful represented complex span has dimension260 and commutant dimension6 (three first-slot factors times two second-slot factors). A real-algebra image under antiunitary conjugation has real dimension494 but must fit in a complex6-dimensional commutant (real dimension12), still impossible. One must NOT mix `494` with a complex dimension32 carrier while treating the algebra as faithful complex dimension494. The registered T919 contract remains unchanged and now explicitly names its external complexification.

### 1.2 Concrete witnesses, D_cl and scope

The clean baseline suite and its independent control reconstruct the noncommuting B1/B2 and cross-slot swap witnesses, as well as the following exact properties for both orientations/fold signs:

* `D_cl = sum L_vi tensor L_vi` is symmetric and Gamma-odd;
* `D_cl²(D_cl²−4)(D_cl²−16)=0`;
* rank40, kernel24, traces of powers2,4,6,8: `256,2560,34816,532480`;
* chiral block rank20, kernels12 and12, finite index0;
* `[D_cl,I] !=0`; the tested first-order witness has128 nonzero entries.

The swap real structure also fails grading transport. These are independent matrix witnesses; order-zero failure alone does not imply a particular first-order commutator must fail. There is no continuum operator or index here. T922 proves only that conjugation commutes with the real swap. T923's six trace coefficients factor through the block labels; it did not construct a CE complex. T924/T914 live on a different, nonassociative Dixon carrier and are not refuted by the DA/O obstruction.

## 2. T925 — classification and a stronger native no-go (P1)

### 2.1 Identical doubling fails; dimension6 is only necessary — PROVEN

For m identical copies of the external representation, the commutant is `direct_sum_i M_(m r_i)(C)`, dimension `18m²`. At m2 it is72, still less than494. The dimension inequality first permits m6. It does NOT construct an opposite action or J.

### 2.2 General finite bimodule classification — PROVEN

For `A_C=direct_sum_i M_(n_i)(C)`, every finite commuting left/right *-representation is, up to unitary bimodule equivalence,

`H = direct_sum_(i,j) C^(n_i) tensor C^(N_ij) tensor (C^(n_j))*`, with `N_ij` nonnegative integers.

The left multiplicity is `r'_i=sum_j N_ij n_j`; faithfulness is equivalent to every left row being occupied. Left commutant dimension is `sum_i (r'_i)²`, joint left/right commutant is `direct_sum_(i,j) M_(N_ij)(C)`. This follows by applying the matrix-unit decomposition successively on the left and right; no algebra restriction has been made.

A KO6 J exchanges `(i,j,+)` and `(j,i,−)` and can be chosen with J²=−1 by assigning opposite signs on each exchanged pair. Thus chiral multiplicities obey `N^-_ji=N^+_ij`; on a diagonal ungraded block total multiplicity must be even. This is an exact classification of the finite representation data, not a claim of their native selection. It gives effective integer equations for every proposed enlargement.

### 2.3 Inherited native grading: minimal repeated multiplicity12, but D=0 — PROVEN

Keep the ACTUAL grading `Gamma=alpha tensor1`. By the factor decomposition it is the represented **central involution z of A**, plus on vertices0–5 and minus on6–8. For KO6, J anticommutes with Gamma, so `J pi(z) J^-1=−Gamma`. First order with `a=b=z`, together with oddness, gives

```
[[D,Gamma],−Gamma] = [2D Gamma,−Gamma] = −4D = 0.
```

Characteristic zero forces **D=0**. This holds on ANY represented enlargement retaining `Gamma=pi(z)`, not only identical copies, and is independent of self-adjointness and J². It is scoped to this central-grading identity and the stated KO sign/first-order axioms. It is not a no-go for all finite spectral triples or for a different grading.

For repeated left multiplicity m with this inherited grading, all occupied bimodule edges must connect the plus and minus vertex sets. Thus `N=N^t`, N is bipartite, and `sum_j N_ij n_j=m r_i`. The plus equations have coefficients4 and12. In particular a plus row with r_i1 forces m divisible4. The dimension test excludes m<6. The only multiple4 between6 and11 is8. At m8 the four r_i1 plus rows of sizes3,3,9,9 cannot couple to a size12 minus factor; each must have N_i6=2. The size4 minus row would then need left multiplicity at least `2(3+3+9+9)=48`, exceeding its required `2m=16`. Hence m8 is impossible.

At m12 an exact witness is the symmetric matrix with only these upper-triangular entries:

```
N_0,6=6; N_3,6=6;
N_1,7=N_4,7=1;
N_2,8=N_5,8=1.
```

Its row products with n are exactly `12r`. It has total dimension768 and chiral dimensions384+384. Pair the rectangular matrix modules by adjoint with an opposite sign on the return map: this is antiunitary, squares to−1 and reverses Gamma, with commuting opposite action. Therefore **m12 is the smallest identical-copy enlargement admitting order zero and KO6 with inherited Gamma**; the only admissible first-order odd D there (and on every such enlargement) is zero. The certificate validates all row equations and bipartite support. The minimality proof uses integer divisibility, not an optimizer or floating point.

### 2.4 A different faithful enlargement has a complete nonzero Dirac family — PROVEN_UNDER_ASSUMPTIONS

To distinguish obstruction from universal impossibility, choose the explicit, **additional** regular bimodule

`H_reg = L²(A_C,tr) + L²(A_C,tr)`, complex dimension988,

with left multiplication on both copies, `Gamma_reg(x,y)=(x,−y)` and `J(x,y)=(−y*,x*)`. Here Gamma_reg commutes with the representation but is NOT `pi(z)`. J²=−1, J Gamma_reg=−Gamma_reg J, and `J L_b J^-1=R_(b*)`, so order zero holds. The Hilbert–Schmidt metric is part of this chosen construction.

For each simple factor let X_i be any complex matrix. All odd self-adjoint first-order operators commuting with J are exactly

```
D_X = [[0,ad_X],[ad_X*,0]],  ad_X(Y)=XY−YX,
X_i in M_(n_i)(C) modulo C*1.
```

Proof: an odd self-adjoint D has off-diagonal T,T*. First order on one regular simple bimodule says `T=L_X+R_Y` (the existing regular-bimodule first-order decomposition). Between distinct diagonal bimodules `(i,i)` and `(j,j)`, i!=j, first order using central projectors forces T_ij0. The reality equation is `T=−C T* C`, where C is the ANTI-linear matrix adjoint; `C L_X* C=R_X` and `C R_Y* C=L_Y`. Thus `L_(X+Y)+R_(X+Y)=0`. Evaluating at1 gives X+Y0, hence T=ad_X. Conversely these operators satisfy every equation, and nested commutators vanish because `[ad_X,L_a]=L_[X,a]` commutes with right multiplications. ad_X0 exactly when X is central.

The linear solution space has complex dimension `sum(n_i²−1)=485`, real dimension970. The zero operator is a separate stratum. For pointwise representation-preserving unitary equivalence with fixed Gamma_reg,J, the unitary on each + regular module is R_u, while the − unitary is C R_u C; both must commute with the left action. Hence u is central and unitary. The action on X_i is multiplication by a phase square, so the exact moduli space is

`product_i (sl_(n_i)(C) / U(1))`.

The n1 factor is a point; the generic real dimension is970−8=962. This is not a quotient by algebra automorphisms; allowing automorphisms would change the equivalence problem. The native full algebra is unchanged; what changed is the carrier/grading. Its selection is NOT derived. X contains arbitrary parameters, no physical masses or Yukawas.

Implementation: `FiniteDiracSpectralAction.regularKO6Dirac`, input `n x 2n [Re X | Im X]`, n1..12, output the realification of D. Direct sums cover all nine native factors. Dense rational storage is explicitly bounded to n12. JUnit checks ALL real and imaginary matrix-unit pairs for n2, KO signs, self-adjointness, oddness and nonzero examples; the independent solver imposes all linear equations on arbitrary n2 complex T and finds exactly3 real plus3 imaginary parameters. The all-n proof is algebraic, not extrapolation from n2.

**T925 overall PARTIAL:** literal repeated/grading case classified at the stated scope; regular enlargement classified; no native choice of the altered grading or a nonzero D has been derived. Next: T925.D, native escape from the central-grading identity without silently restricting A.

## 3. T920 correction and T926 — native GF3 data (P1)

### 3.1 Fixed axis versus equivariant input-dependent axis — PROVEN / original stronger claim FALSIFIED

The fold stabilizer is SO3; its real3 representation on Lambda²_epsilon has commutant R and is orthogonal, hence irreducible (a proper invariant subspace would give a nonscalar commuting orthogonal projector). It has no fixed projective line.

But `f(x)=R x` on S² is nonconstant and equivariant. In projector coordinates `P(x)=xx^t/(x^t x)`, `P(gx)=gP(x)g^t`. No fixed vector of the source sphere was supplied by the geometric tuple. The sphere is SO3/SO2; equivariant maps to RP² correspond exactly to SO2-fixed projective points. Only the polar axis is fixed: rotation in the transverse plane fixes no real line. Therefore projectivisation is the unique SO3-equivariant map in this precise domain/codomain problem, and it is not constant. This argument requires no regularity assumption on the map.

### 3.2 Native candidate audit — PROVEN scoped obstruction, broader selector OPEN

* Metric, orientation and one normal/fold vector have full SO3 isotropy. Causal time orientation or foliation labels do not break transverse rotations in a homogeneous slice. The soldered product and its covariant derivations are invariant under the same stabilizer; applying natural tensor operations to them cannot create a non-fixed projective point.
* A supplied transverse vector, unoriented line, second fold direction, or a distinguished simple eigenline of an additional symmetric transverse tensor reduces isotropy to a subgroup fixing a projective point. A line alone, not a signed vector, suffices. Its continuous stabilizer is O2 intersect SO3; an oriented vector leaves SO2. No such tensor with a distinguished eigenvalue has been derived here.
* A preferred edge or vertex in an unlabeled triangulation is not automatic. A regular spatial tetrahedral star has rotational A4 isotropy, whose standard3 representation has scalar commutant; hence it selects no axis. Equivariant barycentric subdivision retains these automorphisms, so refinement cannot repair this example. Thus there is no everywhere-defined natural selector on any proposed category containing these symmetric objects with those automorphisms. This is not a proof against a selector on an explicitly restricted asymmetric subcategory, nor against an additionally derived field that breaks symmetry.
* A labeled/rooted edge changes the input category. Even if a line can be chosen on a generic asymmetric triangulation, continuity at symmetric limits and compatibility with refinement remain independent requirements. Eigenvalue crossings prevent a continuous extension of a single preferred eigendirection at an isotropic tensor.
* Reflection exchanges Lambda²+ and Lambda²− and transports the construction when the input line is transported; x and−x give the same projector. Undecorated CST loses the required metric/orientation data; CFS mirror invariance alone supplies no transverse input. These alternatives do not inherit a selector by naming it.

Exact crystallographic controls (~the limited structural bridge): the24 proper signed-permutation rotations (octahedral group) have scalar commutant and no invariant axis. The subgroup fixing an input coordinate line has order8 and commutant dimension2. Two perpendicular quarter-turns already exclude a common invariant real line. Thus crystal symmetry can test a selector, not invent one; an axial crystal assumption is additional anisotropic data. Improper symmetries exchange the orientation sectors as in T917, without particle or gauge identification. No new branch swap is introduced.

Implementation: existing T920 operation retains its numerical contract; comments and dependent reports corrected. `gf3-projective-line` provides the actual nonconstant equivariant counterexample; exact JUnit/Python controls check rotations, sign reversal, idempotence and nonconstancy. No native GF3 selection is claimed.

## 4. T927 — exact native low CE cohomology, not local BV descent

### 4.1 Actual Lie algebra and coefficient module — PROVEN

The native weak and colour generators are the derivation halves on slot1 and su3_n on slot2; they commute between factors. Their brackets are reconstructed from the actual8x8 rational matrices, not imported SM generators. The central projectors P_k span a COMMUTATIVE algebra C6 in the complex N-commutant on the native I-polarised carrier. Its algebra derivation algebra is0: for each idempotent e, `D(e)=D(e²)=2eD(e)`, and the components at e and its complement both vanish. Linearity then kills every derivation. This does not prohibit a linear coefficient-module action.

For the actual adjoint action on block observables, all native gauge generators commute with P_k, so the C6 coefficient module is TRIVIAL. It is not the fermionic representation. With a supplied nonzero admissible central charge Y, the GF1 gauge Lie algebra is `su2_d + su3_n + RY` (dimension12), and GF1+ adds su2_dbar (dimension15). Before choosing any single central charge, the maximal commuting skew centre is u1^6; with both halves included its dimension is20. These are algebraic possibilities already present in the repository, not the derived SM gauge group. If Y0, the central factor is absent; that boundary is not the one-U1 certificate mode.

### 4.2 The complex and exact H0,H1,H2 — PROVEN

For a Lie algebra g and trivial U=C6,

`C^p=Hom(Lambda^p g,U)`,

`(d phi)(x0,...,xp)=sum_(i<j) (−1)^(i+j) phi([xi,xj],x0,...omit i,j...)`.

This gives `dc^k=−1/2 f^k_ij c^i c^j`; Jacobi proves d²0. Java derives the structure constants by solving for each matrix commutator in the native basis, then uses `LieSuperElement.Structure.chevalleyEilenberg()` and its existing `SemiFreeDGA`. It does NOT create a parallel CE engine. The unrelated supermatrix representation-size4 bound is avoided by giving exact native structure constants to the existing size16 Lie algebra presentation.

On each simple factor, degrees0–3 are complete exterior pieces, not filtration truncations: all generators have degree1 and weight1, so weight=degree contains the ENTIRE CE degree. The size600 piece bound is respected (su3 has at most56 degree3 monomials). Exact ranks: su2 d1rank3,d2rank0; su3 d1rank8,d2rank20. Both have H0=1,H1=H2=0; d2d1=0. The independently reconstructed bracket CE matrices agree. For the direct sum use the exact tensor-product complex and Kunneth over a field, not a truncated dimension20 presentation.

Writing z for the central dimension gives `H^p(g,U)=U tensor Lambda^p z*` for p0,1,2. Explicit representatives are `P_k`, `P_k c^a`, `P_k c^a wedge c^b` (a<b); no nonzero such representative is a coboundary. Low-degree coboundaries are the spans of `P_k d c^i` and `P_k d(c^i wedge c^j)` in the semisimple directions; exact factor ranks and Kunneth identify their full ranks. For trivial coefficients d0rank0, d1rank6 dim(g_ss), d2rank`6 choose(dim g,2)−6 dim(g_ss)−6 choose(z,2)`.

| case | dim g | z | H0 | H1 | H2 | rank d1 | rank d2 |
|---|---:|---:|---:|---:|---:|---:|---:|
|GF1 nonzero Y|12|1|6|6|0|66|330|
|GF1+ nonzero Y|15|1|6|6|0|84|546|
|maximal centre, both halves|20|6|6|36|90|84|966|

The projection g->z and inclusion of central cochains provide the low-degree cohomology isomorphism; kernel consists of exact classes in degrees1,2. These are CE maps, not spacetime anomaly descent maps. There is no inferred identification between these H1/H2 groups and a four-dimensional chiral anomaly.

### 4.3 Integral kernel and anomaly limitations — PROVEN finite kernel / local-global anomaly OPEN

For the two GF1+ primitive rays, reconstruct the charge vectors using the existing exact anomaly-locus solver. Use the ACTUAL centre characters: the weak and dbar centres act nontrivially on the V blocks (Casimir3), trivially on R and Lambda blocks; SU3 centre acts on the triplet blocks. The character-lattice presentation has four columns (Z2,Z2,Z3,U1), the rows `2e1,2e2,3e3`, and the six block character rows `[w_k,b_k,c_k,y_k]`. Exact Smith normal form is `diag(1,1,1,6)` for both rays. Thus its finite character quotient, and dual representation kernel, is cyclic Z6. This is an integral computation, not a conclusion from real CE cohomology. The independent test derives Casimir character data and rays rather than supplying physical charges. Y* remains NOT SM hypercharge.

This establishes persistence of the REPRESENTATION KERNEL only. It does not compute a torsion global anomaly, a determinant-line obstruction, or group cohomology of the physical gauge group. The anomaly trace polynomial still factors through the six block traces; central CE coefficients are block OBSERVABLES, not fermions. Four-dimensional `H^(1,4)(s|d)`, ghost/form descent representatives, and local/global anomaly cancellation are NOT constructed here. Existing JetBicomplex is dimension<=3 and cannot certify four-dimensional descent. Its Chern–Simons example is not reused as such a certificate. CanonicalBRST and PolynomialBV bounds likewise are not silently bypassed. **T927 overall PARTIAL**, despite exact low CE and lattice results.

## 5. T928 — actual Dixon Theta module and strict-fold obstruction (P4)

Use the committed nonassociative product

`(a+bU)(c+dU)=(ac+b alpha(d))+(ad+b alpha(c))U`.

All128² basis-pair products in the Java certificate are computed from `RationalDixonZ2`, not from operator composition. The independent control uses the prior independent Cayley–Dickson multiplication and reconstructs the crossed product.

Complex coefficient conjugation kappa and alpha are commuting automorphisms; alpha acts on the octonion factor and commutes with the crossing action. Therefore `Theta=kappa alpha` is an **antilinear multiplicative involution**, not an anti-map. Exhaustive exact basis checks confirm multiplicativity and refute anti-multiplicativity. Theta(e)=e, so Theta(p)=p and `Theta L_p=L_p Theta`; Theta²1. The underlying real fold dimension is64 (complex32).

Define the regular action as actual multiplication `a acting on v = av`; its module associator is `(a,b,v)=(ab)v−a(bv)`. There is no requirement that this vanish for a general nonassociative regular module. The fold is NOT a full W-submodule even in this regular category: take the transverse octonion unit x=e1, n=e4. Their left operators anticommute, x²=−1 and `P L_x P=0`. L_x sends the plus fold to the minus fold, so it does not restrict to the fold. If one instead forces the compressed strict associative action `rho(x)=P L_x P`, then rho(x)²0 while rho(x²)=−P. Thus compression is not an algebra representation. There is also a direct ACTUAL-product witness, evaluated through the Maven-compiled RationalDixonZ2 owner: for p=p_plus, x=e1,y=e2, `(p x)^2=0` whereas `p(x²)=−p`; and `(p x)(p y)=(e3+i_C e7)/2` is nonzero, lies in the opposite fold, and not in Im(L_p). Hence the fold image is not a subalgebra, independently of the operator-compression argument. The native evaluation output is retained as `native-fold-additional.log` in the evidence archive. This is an explicit category-scoped obstruction, not a no-go for every possible nonassociative module.

The embedded even nucleus `B=C tensor H tensor1` DOES act associatively and preserve the fold: its associators vanish factorwise and L_B commutes with P. Theta(a v)=Theta(a)Theta(v) provides an explicit semilinear real structure on this B-module. JUnit tests nucleus quaternion generators and the complete W automorphism identity; the proof extends to B by C-linearity/antilinearity. This realizes a Theta-real fold module in the RESTRICTED NUCLEAR category, not a module for all W and not a new associative multiplication on W.

Inherited alpha exchanges the complementary folds, hence cannot restrict as the original grading. Theta itself has J²+1, not KO6. Neither a grading replacement nor a full native first-order Dirac on the fold is derived. Full su3_n commutes with L_p on the coefficient algebra, but su3_n intersect Comm(alpha_O) remains so3; the nucleus-module result does not restore colour. **T928 PARTIAL:** real nuclear module constructed, full regular/strict-compression route refuted, native KO6 finite Dirac OPEN.

## 6. T929 — local metric Whitney operator, not continuum convergence (P1/P2)

For a supplied positive Euclidean edge Gram matrix G of a four-simplex, use barycentric coordinates lambda0..lambda4 and Whitney forms

`w_[i0...ik]=k! sum_r (−1)^r lambda_ir d lambda_i0 wedge ... omit r ... wedge d lambda_ik`.

The gradients of lambda1..4 are the coordinate covectors and d lambda0 is their negative sum. Their pairings use G inverse; wedge pairings are determinants. Exact simplex integration gives the normalized mass

`M_k[I,J]/Vol = (k!)² sum_(r,s) (−1)^(r+s) (1+delta_(i_r,j_s))/30 * det(<d lambda_I\r,d lambda_J\s>_(G^-1))`.

The k0 empty determinant is1. This is rational for rational positive G; positivity is proved because Whitney interpolation integrates to the identity on k-faces, so a nonzero cochain gives a nonzero form with strictly positive squared norm. The code checks Sylvester positivity of G and rejects Lorentzian metrics. This avoids silently using an indefinite spacetime metric as a positive Hilbert product. JUnit verifies exact masses, positivity for all degrees0..4 on the reference simplex, and scaling G->4G. The top-form normalized entry is576; zero-form entries are1/15 diagonal and1/30 off-diagonal.

On an actual consistently metricized simplicial complex, assemble the UNnormalized local masses with each simplex's own positive volume and oriented incidence. Global M_k is positive definite. Then `delta_k^dagger=M_k^-1 delta_k^t M_(k+1)`; `D=delta+delta^dagger` is odd and self-adjoint in M, with whole finite-dimensional domain. Exact adjointness follows by multiplication, not by replacing the mass matrix by identity. The independent control checks a nonuniform weighted example.

The Java operation implements the local normalized mass for arbitrary rational positive4x4 G and degrees0..4. It does NOT assemble a native4D CDT metric or discard varying volume factors in a purported global operator. The repository's finite CDT triangulation class does not by itself provide the required4D shape-regular metric sequence. Native Wick data, consistent gluing, uniform fullness, approximation maps and uniform analytic estimates remain absent. No resolvent/heat/spectral convergence topology is claimed; invoking a named theorem without satisfying its hypotheses would not fix this. **T929 PARTIAL.**

## 7. T930 — curved twisted coboundary correction (P1)

Let T_ij map the fibre at j to that at i. On one oriented triangle define `(d_A v)_ij=T_ij v_j−v_i`, and `(d_A w)_012=T_01 w_12−w_02+w_01`. Direct expansion gives

`(d_A² v)_012=(T_01 T_12−T_02)v_2`.

The independent exact control uses SO2 links, one quarter-turn, with nonzero curvature. Therefore this is NOT a cochain complex unless triangle flatness holds (and compatible face transport is used throughout). This is a structural proof and counterexample, not a claim to have derived native connection data.

For a flat local system one can form cohomology with the corresponding local-system assumptions; for curved supplied unitary links one can still form the finite odd self-adjoint block operator d_A+d_A^dagger using positive masses. Its square includes curvature components between degrees separated by2. It has a finite graded Fredholm index equal to the parity dimension difference, not automatically the T912 self-dual deformation index. SO4, spin or spin^h edge lifts require their own existence and lift-class data. Existing `FiniteAlgebraConnection` supplies link/triangle-curvature operations; no second connection engine is added. **T930 PARTIAL, new native twist NOT_IMPLEMENTED.**

## 8. T931 — orientation transport and the real index limitation (P2)

For the stated closed oriented combinatorial4-manifold, the finite rectangular index is `b1−b0−b2^epsilon=−(chi+epsilon sigma)/2`. Under orientation reversal sigma changes sign and the two epsilon values EXCHANGE:

`I_epsilon(−or)=I_−epsilon(or)`, not generally `−I_epsilon(or)`.

For CP2 the pair is (−2,−1), reversed to (−1,−2). Its difference changes sign; the index itself need not. The finite D_cl index remains0. Crystallographic improper elements implement this sector torsor only when an actual oriented geometric action is available. This corrects any shorthand 'index sign reversal'.

To identify with a smooth index needs an identified closed oriented smooth/PL-compatible4-manifold and the corresponding elliptic self-dual deformation operator (plus domain/bundle data when twisted). Spectral convergence additionally needs T929 geometry; finite index equality alone is not spectral convergence. Necessity/sufficiency for all causal discretizations is NOT proved.

A decorated order object may carry `(order,or,g,n,K,identification)` and morphisms preserving those data. Forgetting K and decorations is functorial; a refinement map can be transported only if it is supplied and preserves the decorations. The orientation-forgetting functor has no canonical inverse over an orientation-reversing automorphism: naturality would require a fixed point in a two-element orientation torsor. CP2 distinguishes the index values at fixed epsilon. This is a precise obstruction to undecorated transfer, not a construction of a native CST metric/normal. **T931 PARTIAL.**

## 9. T932 — Dixon-side reflection candidate (P5)

Independently of DA/O, alpha on the ACTUAL W product is a complex-linear algebra automorphism. It commutes with Theta, squares to1 and sends e->−e, hence p<->pbar. For the nuclear B=C tensor H action it fixes B pointwise and gives an explicit linear B-module isomorphism between the two fold images, with inverse itself. It preserves the nonassociative product and transports its associators because it is an automorphism. These are exact algebraic fold-exchange statements, not merely matrix similarities.

No map from a CST orientation torsor to this chosen Dixon involution has been derived. Therefore calling alpha THE geometric orientation reversal would add an unproved identification. Nor can the DA/O rectangular index be assigned to the different Dixon module without an actual operator/complex. A compatible KO6 graded Dirac remains absent. **T932 PARTIAL:** algebraic fold exchange PROVEN, native geometric reflection/index transfer OPEN.

## 10. T933 — CFS mirror and retained blocks (P3)

Using the actual Casimir projectors of both fold signs, the independent control verifies `I_minus=−I_plus`, all six P_k equal, idempotent and commuting with native generators. Thus all2^6 sums of block projectors are mirror-preserved as module projectors, including several unequal nonzero projectors. This is not a claim that each sum is separately anomaly-free. Under SS the previous full-carrier admissibility statement remains unchanged.

A symmetry fixing multiple candidates does not select one: mirror invariance cannot distinguish these projectors, or select KO6 over the previously compatible KO0 sign pattern. Mirror preservation of the charge locus likewise does not choose a ray. This is a scoped no-selection theorem for rules whose sole extra criterion is mirror invariance. A CFS variational invariant, minimizer or refined transport may carry more data; none is derived here. **T933 PARTIAL; genuinely CFS-native selection OPEN.**

## 11. T934 — Theta-mirror equivalence at a specified module scope (P6)

On the actual nuclear fold module from T928, `v->Theta(v)` is an ANTIlinear isometry preserving Im(P), with `Theta(av)=Theta(a)Theta(v)` and square1. Therefore it is the explicit intertwiner to its Theta-twisted conjugate B-module; equivalently it is linear when the target is assigned its conjugate complex structure and twisted B action. Because B is nuclear, associator compatibility is exact, not an associative replacement for W. The composition of the two mirror functors on this module is the identity. This establishes equivalence for this particular retained module category.

It is not an equivalence of ALL hypothetical modules over the fold image (which is not an algebra), does not supply an opposite W-action, does not restrict alpha as a grading, and does not give KO6 or a finite Dirac/index. Full W regular action already fails fold stability. **T934 PARTIAL:** specified nuclear-module mirror equivalence PROVEN, general retained W-module/Dirac problem OPEN.

## 12. Source, tests and the six paths

The six new operations use existing owners only:

1. `CCDRFinitePath.native-spectral-bimodule-certificate` -> `FiniteAlgebraFieldAction`, typed `DAOModuleFlow.nativeSpectralBimoduleCertificate`.
2. `CCDRFinitePath.regular-ko6-dirac` -> existing `FiniteDiracSpectralAction`, typed DAOModuleFlow.
3. `CCDRFinitePath.gf3-projective-line` -> existing FiniteAlgebraFieldAction, typed DAOModuleFlow.
4. `CCDRFinitePath.six-block-ce-certificate` -> existing FiniteAlgebraFieldAction, delegating to existing LieSuperElement/SemiFreeDGA, typed DAOModuleFlow.
5. `CCDRFinitePath.dixon-theta-fold-module-certificate` -> existing FiniteAlgebraFieldAction and actual product table, typed TwoTierFlow.
6. `CCDRFinitePath.whitney-normalized-mass` -> existing SimplicialCochain, typed DAOModuleFlow.

They are registered in the actual concrete CCDR builder and executed through MathTool/AlgebraFlow. The new JUnit class contains10 substantive tests; the independent Python class contains10 tests reconstructing definitions (not reading certificate rows). The source manifest identifies the exact tested bytes. P1 receives the main algebra/classification/selector effort; P2 orientation/connection/index, P3 mirror projectors, P4 Dixon nuclear module, P5 independent Dixon alpha, and P6 explicit nuclear Theta equivalence all receive distinct results. None closes a physical path.

Next exact entry point: **T925.D** in `FiniteAlgebraFieldAction.s36Carrier` / `nativeSpectralBimoduleCertificate` and `FiniteDiracSpectralAction.regularKO6Dirac`, with `Task925PlusSession38Test` and `tools/test_task925_plus_independent.py`. Determine whether native input can select a grading commuting with A but not equal to its central involution, or prove that every permitted native enlargement retains the identity. Repeating copies with the old grading cannot give nonzero D, even after order zero becomes possible at m12.
