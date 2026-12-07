# Task057 — exact mathematical results and limitations

## Scope and grades

All algebraic calculations use Q (complex coefficients Q(i)), with real/complex extension stated explicitly. The Java implementation reuses native Rational, RationalMatrix, ComplexRationalMatrix, registered owners and flows. P4 below denotes a theorem with the supplied proof and hypotheses; P3 evidence is separate exact executable verification. None is P5. No physical Standard Model charge table is a premise. The χ→1 local asynchronous reduction premise is retained, not proved or replaced.

## 1. Actual occupation module: two equivalent triplets, not conjugate triplets

**Objects.** B is the actual 128×16 occupation basis from HistoricalIdealInvariance/DixonMinimalLeftIdeal; G=BᵀB=I/2. The eight selected octonionic stabilizer actions restricted to this basis are T₀,…,T₇. The pre-existing central complex action is J. Their exact entries are delivered in `algebraphysicsflows/docs/audit/evidence/task057/occupation-matrices.json`. Selection of this stabilizer, vacuum and J remains an input, not a spacetime derivation.

Direct identities establish J²=−I, JᵀGJ=G, [J,Tₐ]=0 and TₐᵀG+GTₐ=0. Let V be this rational space with J defining multiplication by i. Thus dim_C V=8, whereas its complexification as a real representation would have dimension16 over C: those are different operations.

### Exact projectors and irreducibility proof

Let P_S be the diagonal coordinate projector with ones precisely on S. Four primitive chosen-J invariant subspaces are:

| Component | Coordinate set S | Real rank | Complex rank |
|---|---|---:|---:|
| L₀ | {0,4} | 2 | 1 |
| L₁ | {1,7} | 2 | 1 |
| W₀ | {2,3,8,10,11,12} | 6 | 3 |
| W₁ | {5,6,9,13,14,15} | 6 | 3 |

Because these sets are a partition, P²=P, P_SP_R=0 for S≠R, and their sum is I. G is scalar, so they are G-orthogonal. The delivered matrices have zero entries between different sets, proving [P,J]=[P,Tₐ]=0. These are exact coordinate identities, not numerical clustering.

The Tₐ vanish on both L's. On W₀ choose complex basis (e₂,e₃,e₈), so (Je₂,Je₃,Je₈)=(−e₁₁,−e₁₀,e₁₂). Then

- T₀=i diag(−4,2,2),
- T₃=i diag(2,−4,2).

The three joint weights (−4,2),(2,−4),(2,2) are distinct. A complex intertwining endomorphism therefore is diagonal in this basis. The other six matrices have nonzero off-diagonal entries connecting every pair: e.g. T₁ connects1↔3, T₂ connects1↔2, and T₄ connects2↔3. Commutation forces the three diagonal entries to coincide. Thus the complex commutant on W₀ is scalar. Since all generators are skew-Hermitian, an invariant proper complex subspace would have invariant orthogonal complement, producing a non-scalar commuting orthogonal projector. This is impossible. W₀ is complex irreducible; the argument applies after extension to C, not only to rational invariant spaces.

An explicit map from copy0 to copy1 sends coordinates

`[0,2,3,4,8,10,11,12] -> [1,5,6,7,9,13,14,15]`.

Its restrictions intertwine all eight generators and J and are G-isometries onto the corresponding targets. Thus W₀≅W₁ and L₀≅L₁. In contrast, an antilinear intertwiner on W₀ would intertwine T₀ with its conjugate, whose eigenvalues are {4i,−2i,−2i}; these are disjoint from {−4i,2i,2i}. Every entry of such an intertwiner is zero. Neither W is equivalent to its conjugate under the chosen J.

**Conclusion (P4, independently checked P3):** V≅W⊗C² ⊕ C², with W a complex irreducible three-dimensional module, two *equivalent* copies, and two trivial complex lines. This is internal representation theory, not a list of particles.

### Complete intertwiner/commutant dimensions

For any ordered pair of triplet copies, complex-linear intertwiners have real dimension2; the same holds for any ordered pair of trivial lines. All linear cross-sector spaces vanish. Antilinear intertwiners have dimension2 for each ordered pair of trivial lines and vanish otherwise. Consequently:

- J-linear commutant: M₂(C)⊕M₂(C), real dimension16;
- J-linear Hermitian commutant: real dimension8;
- J-antilinear commutant: real dimension8 (trivial sector only);
- unrestricted real commutant: real dimension24.

All sixteen ordered block pairs are checked natively, including zero spaces. The generic native splitter is deliberately partial: under its positive-metric adjoint-stability/chosen-J hypotheses it searches rational Hermitian eigenspaces. If irrational splitting is required and the rational search cannot exhaust, it throws MathFailure rather than certifying irreducibility. It is not a complete rational representation decomposition algorithm.

## 2. Compact multiplicities, product obstruction, and conditional anomalies

### Kinematic compact algebra

The G-skew part of the J-linear commutant is u(2)⊕u(2), after real extension. Given equivalent orthogonal projectors P,Q and an isometric intertwiner t:P V→Q V extended by zero, define

X=(t−tᵀ)/2, Y=J(t+tᵀ)/2, Z=J(P−Q)/2.

Using tᵀt=P, ttᵀ=Q, t²=0, [t,J]=0 gives [X,Y]=Z, [Y,Z]=X, [Z,X]=Y, with X²=Y²=Z²=−(P+Q)/4. They are G-skew, commute with J and all Tₐ. This constructs compact su(2) on either multiplicity sector, not a physical weak group.

A colour-commuting complex-linear SU(2) action on the triplet multiplicity C² is either the irreducible doublet or two trivial lines: compactness gives complete reducibility, and SU(2) has no nontrivial complex one-dimensional representation. It cannot contain both a triplet doublet and triplet singlet within that same two-dimensional multiplicity space. This obstruction is scoped to this module, this J, and commuting linear actions; it is not a theorem excluding extensions or a different spacetime assignment.

### Native product is not closed

For each pair of the actual basis vectors, compute the native even C⊗H⊗O product p=(Beᵢ)(Beⱼ), with the existing binary parenthesisation, and residual

`r = p − B (BᵀB)⁻¹ Bᵀ p`.

Exactly96 of256 pairs have r≠0; the first in row-major order is (2,3). The registered operation returns all squared residual norms, not a projected replacement product. An independent Python Fano/quaternion/complex tensor multiplication reproduces96 without calling the Java multiplication. Therefore this occupation span is a module construction, not an algebra closed under that binary product. In particular it is not a left ideal for *all* ambient native left multiplications: A·V⊂V would imply V·V⊂V, contradicting these residuals. The historical “ideal” name must be understood in its specified operator/Fock construction, not silently promoted to a native nonassociative binary ideal. Invariance under the supplied colour/operator action is proved; invariance under every native left multiplication is not. A matrix action on it alone cannot establish automorphism covariance of a nonexistent restricted product. An ambient extension preserving the actual product must be separately supplied and tested.

Any unital ambient product automorphism fixing the chosen central i_C and e₄ fixes ρ=(1+i_C e₄)/2. The native compact colour/J commutant fixing this vacuum has dimension5 (u(2) on the triplet multiplicity plus u(1) on the orthogonal trivial line, up to conjugacy). The full su(2) acting irreducibly on the two trivial lines moves ρ and hence is incompatible with those explicit ambient-fixing assumptions. Fixing ρ is necessary, not sufficient, for product covariance. Product compatibility of the remaining triplet multiplicity actions is **not established**.

### A nonzero cubic invariant invisible to the real trace

For a J-linear A,

`Tr_C A = (Tr_R A − i Tr_R(JA))/2`.

The actual matrices give Tr_R T₀³=0, but Tr_R(JT₀³)=−192. Thus Tr_C T₀³=96i, and Tr_C(T₀{T₀,T₀})=192i≠0. Equivalently each triplet contributes (−4i)³+2(2i)³=48i. The conjugate would contribute −48i; the second actual copy instead contributes +48i.

**Conditional obstruction (P4/P3):** if all components were assigned the same left-Weyl spacetime chirality, this nonzero cubic forbids colour anomaly cancellation. A vanishing real trace would incorrectly miss it. No spacetime chirality is derived, so this is not a claim that an already derived physical spectrum is anomalous.

For the diagonal kinematic su(2) doubleting both multiplicities, its commuting compact abelian algebra is u(1)⊕u(1). Write its Hermitian charge values as free q_t and q_s; no Standard Model values are inserted. Exact traces give colour²-charge coefficient −48q_t and weak²-charge coefficient −(3q_t+q_s)/2. Setting both to zero forces q_t=q_s=0. Mixed gravitational and cubic abelian coefficients are 6q_t+2q_s and6q_t³+2q_s³. The pure colour cubic above remains nonzero for every charge choice. These are conditional consequences of the derived internal module plus an *assumed* uniform Weyl assignment. Opposite spacetime chiralities or added conjugate sectors change the calculation and are not selected here. The diagonal action has four weak doublets counting colour, so its conditional Witten parity is even; acting only on triplets would have three and odd parity. Neither supplies a physical anomaly-free SM spectrum.

## 3. Full rational-Hermitian CFS: moment theorem and global boundedness minimum

**Domain.** Spin dimension n=1, Hilbert space C², finite positive measure Σwᵢδ_{xᵢ}, total volume V>0 and trace T. Each x=aI+v·σ is Hermitian, a∈R, v∈R³, det x=a²−|v|²≤0, i.e. at most one positive and one negative eigenvalue. Java uses rational a,v,w; the proof applies to positive measures with finite required moments. Zero weights are harmless. No statement is made about arbitrary Hilbert dimension or the physical CFS continuum vacuum.

Set

A=∫a², R=∫|v|², D=R−A=∫(−det x)≥0,
m=∫av, M=∫vvᵀ, Q=M−(R/3)I.

For x=aI+vσ, y=bI+uσ, tr(xy)=2(ab+v·u) and det(xy)=(a²−|v|²)(b²−|u|²)≥0. With n=1 the causal Lagrangian is

`L(x,y)=2 max((ab+v·u)²−det x det y,0)`.

This follows by separating real-eigenvalue and complex-conjugate-eigenvalue cases. Define clipping correction c(x,y)=L−2[(ab+v·u)²−det x det y]≥0 and C=∫∫c≥0. Expanding and using Tr M²=||Q||²+R²/3 gives the exact identity

`S = 4|m|² + 2||Q||² + (8/3)A² + (4/3)D(A−D) + C`.  (1)

Cauchy–Schwarz gives A≥T²/(4V), since T=2∫a. Therefore, if0≤D≤A,

`S − T⁴/(6V²) = [(8/3)A²−T⁴/(6V²)] +4|m|²+2||Q||²+(4/3)D(A−D)+C ≥0`.  (2)

This is a nonnegative gap decomposition. It does not discard the negative-discriminant/clipping sector. Outside D≤A, the action certificate deliberately reports inconclusive.

### Local full-support action minimum

The six Pauli rank-one projectors with equal weights V/6, x=(T/V)(I±σₖ)/2, attain D=0, m=0, Q=0 and constant a=T/(2V); hence S=T⁴/(6V²). Here T≠0 implies A₀=T²/(4V)>0. A neighborhood with |A−A₀|<A₀/3 and D<A₀/3 lies within D<A. Thus (2) proves a local minimum against arbitrary Hermitian/indefinite support changes in a topology controlling these second moments and retaining V,T. This is **not** a claim of local minimality in the weak topology without moment control, nor a general global action bound.

For V=T=1, the fixed-support weight Hessian Hᵢⱼ=2L(xᵢ,xⱼ) has spectrum2 (multiplicity1),1 (multiplicity3),1/2 (multiplicity2). It is positive definite. Fixed-support weight stability, full support insertion stability and global minimality are distinct claims.

### Unrestricted boundedness theorem

Let B=∫∫(|λ₁^{xy}|+|λ₂^{xy}|)². Pairwise,

`(|λ₁|+|λ₂|)² = 2L(x,y)+4 det x det y`.

For real equal-sign eigenvalues this is the elementary square identity; for conjugate eigenvalues L=0 and both sides are4 det(xy). Consequently, with no depth cap,

`B = 2S+4D²`

`  = 8|m|²+4||Q||²+(16/3)A²+(8/3)AD+(4/3)D²+2C`

`  ≥ T⁴/(3V²)`.  (3)

Every term in the gap is nonnegative throughout the full admissible Hermitian domain. The six-projector measure attains equality. If T≠0, equality implies D=0, constant a by Cauchy–Schwarz equality, m=0 and Q=0. Positive-weight support then has det x=0, constant trace, zero mean spatial moment and isotropic second moment. Conversely these conditions attain equality. For T=0 equality forces x=0 almost everywhere. For negative T the sign-reversed projector measure attains the same bounds.

**New global constrained conclusion (P4, P3 literal Gaussian-rational pair-product checks):**

- If the boundedness constraint is B≤C_b with C_b<T⁴/(3V²), the feasible set is empty.
- At C_b=T⁴/(3V²), all feasible measures are equality cases of (3); they have S=T⁴/(6V²). This is a full-Hermitian-domain constrained global action minimum at the *sharp boundedness threshold*.
- More strongly, the same global action value holds for every **T⁴/(3V²)≤C_b≤7T⁴/(12V²)**. Indeed, if D>A, the positive B-decomposition gives B>(28/3)A²≥7T⁴/(12V²), a contradiction. Every feasible measure in this interval therefore has D≤A, so (2) applies globally; the rank-one design remains feasible and attains the bound.
- Above7T⁴/(12V²), the general optimum remains unresolved. It is **not** universally the rank-one value: the rational twelve-point support below strictly beats it at a sufficiently loose bound.

### Exact rational indefinite counterexample to the unrestricted rank-one action bound

Normalize V=T=1. Use twelve points xᵢ=(1/2)I+vᵢ·σ, each of weight1/12, where v runs over the three cyclic permutations of `(0, ±1/2, ±13/16)`, with independent signs. Every entry of every operator is in Q(i), and r²=|vᵢ|²=233/256>1/4, so each point has one positive and one negative eigenvalue and remains inside the actual n=1 admissible domain.

For distinct vectors the largest dot product is105/256=r²−1/2, and the smallest is−r². Therefore `−(r²−1/4) ≤ 1/4+vᵢ·vⱼ ≤ r²−1/4`, which gives L(xᵢ,xⱼ)=0 for all i≠j. On the diagonal L=8(1/4)r²=233/128. Consequently

`S=233/1536 < 1/6`, with exact gap `−23/1536`,

`D=169/256`, and `B=2S+4D²=100595/49152`.

All twelve points have trace1, so the trace and volume constraints are exact; this is not a trace-relaxation or negative-weight artefact. Native registered construction/action/B operations and every144 pair Lagrangians are checked, independently reproduced by literal Gaussian-rational multiplication. Scaling x by T/V and weights by V gives the analogous counterexample for nonzero T and arbitrary V>0. Thus a universal full-Hermitian action bound T⁴/(6V²) is **FALSIFIED** when the boundedness cap admits this support. This does not determine the true global minimum or the exact transition bound between the proven interval and this example.

The native certificate supplies V,T,A,D,S,B,B_min, five nonnegative B-gaps and both exact residuals, including the identity B−2S−4D²=0. Random indefinite support is also checked through independent literal2×2 Q(i) pair products, rather than repeating the Java moment algorithm. Old real rank-one bounds remain valid in their old domain; the old real candidate is not restored as a full-complex minimizer.

## 4. Two-Tier compact radical symmetries are not product symmetries

Use the actual 128D rational algebra A=(Q(i)⊗H(Q)⊗O(Q))⋊C₂ with `(a+bu)(c+du)=(ac+bα(d))+(ad+bα(c))u`, and the actual associator F(x,y,z)=(xy)z−x(yz), with parentheses fixed. The preserved Task054/056 support result is A=N⊕W, common associator radical N of dimension16, image W of dimension112, F vanishing whenever any slot lies in N, and no associator output in N. The new calculation uses this result, not a repetition of the Der26 or ternary282 classification.

Let X be any endomorphism supported N→N and zero on W. Then X F=0, and F(Xx,y,z)=F(x,Xy,z)=F(x,y,Xz)=0. Hence X satisfies the ternary derivation equation. Restrict further to Xᵀ=−X and [X,J]=0 for the actual central adjacent-coordinate J. N has eight complex axes; thus these operators form u(8), real dimension64 after real extension. Imposing the crossed even/odd grading splits N into two complex four-spaces, yielding u(4)⊕u(4), dimension32. This is a compact subalgebra of the *ternary* symmetry space, with Euclidean coordinate metric explicitly chosen. Neither that metric nor this compact subgroup is physically selected.

The code constructs phase rotations and the two standard skew/Hermitian off-diagonal directions on each allowed complex axis pair. These matrices are linearly independent by disjoint diagonal/pair support and exhaust all skew-Hermitian matrix entries; commutators preserve the same defining equations, proving Lie closure and compactness after real extension.

For binary admissibility the registered witness evaluates, on every native basis pair until failure,

`X(eᵢeⱼ) − (Xeᵢ)eⱼ − eᵢ(Xeⱼ)`.

All32 graded basis candidates have explicit nonzero native residuals. This excludes each supplied basis candidate, **not automatically every linear combination**. The previous preserved theorem that an ordinary derivation vanishing on W is zero, together with support on N, can exclude the entire intersection under exactly that earlier theorem's hypotheses. No new classification is claimed. A zero operator passes an exhaustive check. No binary-product gauge group, associative faithful embedding, spacetime coupling or dynamics follows from these compact ternary actions.

## 5. Relaxation does not repair the axis selector

Let a residual m-box have positive lengths ℓⱼ, xⱼ=logℓⱼ, mean x̄, zⱼ=xⱼ−x̄ and Σzⱼ=0. Consider actual volume-preserving isotropization xⱼ(s)=x̄+s zⱼ,0≤s≤1, with s decreasing toward0. Its normalized boundary ratio is

`I(s)=A_boundary/V^((m−1)/m)=2 Σ exp(−s zⱼ)`.

I′(s)=−2Σzⱼexp(−szⱼ)≥0, since a zero-mean variable has nonpositive covariance with a decreasing function; equivalently sum the pairwise inequalities `(zᵢ−zⱼ)(exp(−szᵢ)−exp(−szⱼ))≤0`. Thus I decreases under relaxation, strictly unless all lengths are equal, and tends to2m. Its root-free score tends to(2m)^m independently of the removed axis and independently of the retained volume.

**P4/P3 scoped negative result:** fully independent isotropic residual-box relaxation ties every axis. It erases a selector rather than proving unique least occupancy. This does not repeat Task056's original unrelaxed counterexample, does not prohibit field-equation-dependent constrained relaxation, and supplies no physical fold or chirality theorem.

## 6. Further exact bridge tests, not completed physical frameworks

1. **Two endpoint parities (P4/P3).** A constant zero mode of chirality c=±1 on a folded interval must satisfy η₀c=η₁c=1. Equal endpoint signs retain one chirality; opposite signs retain no constant zero mode. Orientation at one endpoint alone is insufficient. Moreover a factorized projector P_spin⊗I_internal commutes with I_spin⊗ρ(g) for every internal g; it cannot by itself select SU(2)_L rather than a different internal factor. Internal gauge boundary data or a nonfactorized spinor/module map are additional hypotheses.
2. **HaPPY necessary dimension condition (P4/P3).** V†V=I_bulk implies rank V=dim H_bulk≤dim H_boundary. Area-law language alone neither enforces this nor constructs a code, its entropy dictionary or subregion reconstruction. The explicit2×3 test fails isometry. No physical CDT→HaPPY map is thereby implemented.
3. **Spectral underdetermination (P4/P3).** The same D=σₓ on C² has D²=I and heat trace2e^(−t) for both represented algebras CI and diagonal C⊕C. For CI, [D,A]=0 and represented one-forms vanish; for diagonal A, [D,diag(1,0)]≠0. Thus spectrum alone does not select the represented algebra or inner fluctuations. For any fixed finite-dimensional self-adjoint D, the heat trace is analytic at0 and t²Tr e^(−tD²)→0: a4D continuum heat coefficient needs an additional scaling/refinement theorem. The existing128D audit's inaccurate Seeley-DeWitt comments were corrected; its legacy method returns the same unweighted moments for compatibility and is deprecated, not silently redefined.
4. **Nugget toy energy limitation (P4/P3 example, not QCD).** For x=A^(1/3)>0, E/A=m+σ/x+C/x²+κx² with σ,C,κ>0 has f″=2σ/x³+6C/x⁴+2κ>0 and a unique stationary minimum, determined by2κx⁴−σx−2C=0. Nevertheless E/A>m everywhere, so stationary radius/size does not derive binding against free constituents. The repulsive κA^(5/3) also eventually favors fission into equal halves because its positive superlinear excess dominates the negative surface/curvature difference. Negative bulk binding, conservation constraints and actual sector dynamics are missing.

The global CFS interval and twelve-point counterexample strengthen the earlier sharp-bound result without changing the native carrier or introducing an engine. These finite exact tests limit proposed bridges. They do not establish GFT amplitudes, EPRL asymptotics, AS fixed points, Lorentzian continua, cosmological parameter values or any P5 Standard Model conclusion.
