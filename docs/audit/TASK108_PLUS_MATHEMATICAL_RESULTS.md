# CCDR → SM campaign: Tasks108–113

## Scope and status

This is a bounded research checkpoint, not a derivation of the physical Standard Model. The local asynchronous **χ→1 mechanism remains a physical hypothesis**. No continuum theorem, Born rule, physical four-dimensionality, chiral SM generation, three generations, physical Higgs/Yukawa sector or low-energy effective action is claimed on any of the six paths. All six paths remain **OPEN**.

Sections 2–9 are the Tasks108–112 results from the interrupted previous session (workspace mount loss at ≈10:48 UTC). Their source was recovered intact, re-applied to a fresh clone of the unchanged live HEAD and **fully re-verified in this session** (§11). Section 10 is new in this session (Task113).

### New in this session (Task113)

- **P1, CDT foundation:** a native, validated periodic-slice CDT constructor (topology S¹×[0,T], the standard 2D CDT topology). Time is not made periodic, since that would create closed timelike loops.
- **P1, chirality (exact):** for any odd self-adjoint D with grading Γ, every symmetry commuting with D and Γ is vector-like on (ker D)^⊥. Chiral asymmetry can live **only on ker D**. On the actual native CDT Hodge–Dirac ⊗ O, ker D is fixed by cohomology: (b_even, b_odd) = (1,0) for disks and (1,1) for cylinders. **No one-chirality nonabelian (weak-type) colour-commuting symmetry exists on any implemented native CDT complex** with flat octonion links.
- **P1, locality (exact):** symmetries that act cell by cell and commute with D⊗I, colour and J form u(1)⊕u(1) on every connected complex. This carries the single-carrier weak obstruction over to the entire CDT complex. Nonabelian kernel symmetries are therefore necessarily **nonlocal** and are not gauge transformations.
- **P1, multiplicity candidates:** site-multiplicity u(m) symmetries of the native kinetic operator exist only where the triangulation has discrete symmetry. The asymmetric [3,3] and [2,3,2] disks have a simple spectrum, so their commuting algebra is abelian.
- **P2/P5, CST (independent):** order-complex homology. Any causal set with a global minimum or maximum has a contractible order complex. A crown gives (1,1), and a crown suspended by two incomparable maxima gives S² with b_even = 2. CST therefore admits orders with zero-mode doublet capacity, but causal intervals do not.
- **Task108, all ranks:** an exact first-order (KKT) certificate at the retained nine-frame, with strict complementarity. It gives the exact identity Q(M) = 4/9 + ⟨Z,M⟩ + Q(M−M₀) for every trace-one M. The first-order spin-frame deformation space is exactly 13-dimensional. Numerically, the second-order form is PSD with kernel exactly these 13 directions, and all 13 integrate to genuine Q=4/9 frames, so the frame is numerically a Morse–Bott local minimiser across **all ranks**. The global arbitrary-rank bound remains **open**.

## 1. Live source and toolchain reconciliation

| Item | Verified value |
|---|---|
| Branch | `ccdr-derivation-audit` |
| Live HEAD at session start (`git ls-remote`, 11:27 UTC) | `a4642d093af903b55ae975acf5c7db7ad3d61bab` (unchanged since previous session) |
| Parent / old checkpoint input | `447e285a9dbb9e91296d47f46fada13703e03c59` |
| Commit timestamp | `2026-12-08T11:38:47+02:00`, subject `upd` |
| Java executed | Temurin 17.0.21.1+2 at `/tmp/ccdr-java-toolchain/jdk` (not on PATH; `JAVA_HOME` must be set explicitly) |
| Maven executed | Apache Maven 3.9.11 at `/tmp/ccdr-java-toolchain/maven`, offline repository |
| Compiler source/target | Java 8; execution was **not** on JDK 8 |
| Previous-session work | 19 changed/untracked paths recovered from the interrupted workspace and re-applied to a fresh clone at the live HEAD; the remainder of the tree is identical to HEAD |

`NEXT_SESSION_CHECKPOINT_TASK103_PLUS.md` records its input HEAD `447e285a`. Its Tasks103–107 are committed in `a4642d0`; they are not re-applied. Tasks108–112 were never committed. No commit, push, reset or history rewrite was performed.

The canonical `CCDR_v7_10_EN.docx` and `Synthesis_v3_9_EN.docx` were read in full in the previous session (hashes `05dd5f35…bdb`, `b4362806…a6`). They were unchanged at this HEAD, and the Task113 work relies on no new claim taken from them.

### Effort accounting

Most of the new mathematics in this session concerns P1: the CDT foundation, chirality, locality and multiplicity results (§10.1–10.5). The remainder covers an independent CST/order-complex item (§10.6) and the mandatory Task108 problem (§10.7). **No per-path active-time timer was recorded, so no audited percentage (40% minimum / 45% target) is asserted.** Test and operation counts are not used as a proxy for effort.

## 2. P1: native internal spin transport, not yet spacetime spinors

Let `L_i=L_(e_i)` be actual left multiplication on O for the seven imaginary units. They satisfy

`L_i L_j + L_j L_i = -2 δ_ij I`.

For an invertible rational 8×8 candidate transport U, project `U L_i U^-1` onto `span{L_1,…,L_7}` using the exact Frobenius form. This produces a candidate vector map ρ(U). The native audit separately computes:

1. `||UᵀU-I||²`;
2. residual of `U L_i U^-1 = Σ_k ρ_ki L_k`;
3. `||ρᵀρ-I||²` and `det ρ`;
4. `||U1-1||²`;
5. all native product defects `U(e_i e_j)-(Ue_i)(Ue_j)`.

For orthogonal U with exact Clifford covariance and `det ρ=1`, this is the real spin representation of Spin(7). The two lifts U and −U give the same ρ. The product-compatible, unit-fixing subclass is G2; ordinary Spin(7) transport is not generally an octonion algebra automorphism.

**Exact witness.** `U=L_1 L_2` has induced vector map `diag(-1,-1,1,1,1,1,1)`. Its metric and Clifford residuals vanish, but its unit and native-product residuals do not. The existing `FiniteAlgebraConnection` accepts it as a vector-bundle link while correctly rejecting product compatibility. No replacement of the octonion product is used.

This supplies an **internal Euclidean seven-direction spin module** over the actual finite CDT cochain graph. It does not identify those directions with a 1+3-dimensional CDT tangent bundle, construct a Lorentzian Spin(1,3) lift, or derive a physical matter Dirac operator.

### 2.1 Lift signs are additional data

On a connected graph with β independent cycles, fixing trivial vector transport leaves `2^β` central-sign Wilson sectors up to site-sign gauge transformations. A spanning tree fixes the site signs; each remaining chord has an independent ±I holonomy, invariant under conjugation because it is central.

For the actual two-layer native CDT disks:

| Layers | Cochain-kernel graph β | Central-sign graph sectors | Simplicial b1 |
|---|---:|---:|---:|
| `[2,2]` | 6 | 64 | 0 |
| `[3,3]` | 12 | 4,096 | 0 |

Thus these are **not counts of spacetime spin structures**. The disk topology is unchanged, but the auxiliary cochain incidence graph has more cycles. A physical spin construction needs the appropriate cell, curvature and lift-consistency data. A foliation/time arrow does not choose the signs.

Flat I links have seven parallel imaginary directions. Putting −I on one chord leaves the vector transport trivial but kills every parallel spinor/imaginary section. Product compatibility also fails for −I, exactly as it should.

The induced two-layer CST link graph is a tree (`linkCount=vertexCount−1`), whereas the CDT cochain graph has the cycles above. The existing CDT→causal-order construction therefore cannot transfer this transport/holonomy mechanism to CST without additional data. This is information loss, not a six-path equivalence theorem.

### 2.2 Parallel complex directions and holonomy

For a supplied octonion connection impose, on every active directed edge,

`U_rs u_s = u_r`, with `Re u_r=0`.

All **eight** coordinate equations are retained for the seven imaginary unknowns at each site; scalar leakage is not dropped. Exact nullspace computation gives an orthogonal projector onto this section space. The operation is deliberately restricted to O and rejects the Dixon carrier.

On a connected graph with orthogonal product-compatible links, evaluation at a base site identifies parallel sections with the common fixed space of loop holonomies. A nonzero section has constant norm. After extending scalars to R, local unit sections form `S^(k−1)` when the fixed imaginary dimension is k. Existence of a real unit section does not automatically imply a rationally normalised unit section.

Native signed-product automorphisms used in the tests are:

- C: the order-three cycle `i→j→k`, `il→jl→kl`, fixing 1,l;
- A: `diag(1,1,-1,-1,1,1,-1,-1)`;
- F: the Cayley triple map `i→l, j→j, l→i`, with all other images obtained from actual products.

Installing these as chord holonomies, with identity spanning-tree links and inverse reverse links, gives exactly:

| Holonomies | Fixed imaginary dimension | Real unit sections |
|---|---:|---|
| none | 7 | S6 |
| C | 3 | S2 |
| C,A | 1 | the pair ±l |
| C,A,F | 0 | none |

The links are supplied, not dynamically selected. A one-dimensional fixed space selects only an **unoriented axis**. Inserting suitable holonomy is not a derivation of that holonomy from χ→1.

### 2.3 A conditional scalar Hessian, not a Higgs derivation

Consider the explicitly declared finite candidate energy

`E(u)=Σ_rs K_rs² ||U_rs u_s-u_r||²`, with each `||u_r||=1` and `Re u_r=0`.

For the C,A example, ±l are its only zero-energy unit sections. At either zero-energy solution the constrained second variation on `δu_r ⟂ l` is `2 A_tanᵀ A_tan`. The exact native differential restricted to these 6N tangent coordinates has full column rank. Hence the constrained Hessian is strictly positive: there is no massless unit-tangent mode.

This does **not** select a physical Higgs doublet. The tangent representation before link breaking is the real six-dimensional colour-triplet representation, and the pointwise commuting weak action is absent. The energy itself, its physical coefficient, the link dynamics and the coupling to the CCDR hypothesis have not been derived. No Yukawa matrix or physical mass is inferred from this positive Hessian.

## 3. P1: complex structures and the commuting weak obstruction

The following classification is over the real compact carrier, with exact rational witnesses for coordinate and mixed rational axes. It concerns complex structures arising as **native left/right multiplication by a unit imaginary octonion**, not every element of End_R(O) with square −I.

For any real unit imaginary u, G2 covariance transports the calculation from a standard unit to u, because G2 acts transitively on S6 and intertwines actual multiplication. The real classification is therefore not restricted to the seven coordinate axes.

| Ambient native action | Chosen complex action | Centraliser |
|---|---|---|
| spin(7), from `L_i L_j/2` | `R_u` | su(3) ⊕ u(1), dimension 9 |
| same spin(7) | `L_u` | su(4), dimension 15 |
| so(8), adding the seven `L_i` | `R_u` | u(4), dimension 16 |

The left case is the so(6) stabiliser of a unit vector in the vector representation. The full so(8) case is the standard compact centraliser of an orthogonal complex structure. Neither enlargement automatically supplies a weak action commuting with the native colour algebra.

For colour `c=[z_spin7(R_u),z_spin7(R_u)] ≅ su(3)`, the actual module is

`O_R ≅ R²_trivial ⊕ (C³)_R`,

or, after imposing J=R_u,

`O_J ≅ C ⊕ C³`.

Consequently

`End_R,c(O) ≅ M2(R) ⊕ C`, real dimension **6**,

whereas

`End_c,J(O) ≅ C ⊕ C`, real dimension **4**.

The compact skew commutant, even inside the whole so(8) with J fixed, is `u(1)⊕u(1)`, dimension two and abelian. A Lie homomorphism from the simple algebra su(2) into an abelian algebra is zero. This proves the single-carrier, colour-commuting, J-compatible weak obstruction for these native alternatives.

A test originally exposed an incorrect expectation that the unrestricted real commutant had dimension four. The implementation and proof were corrected to distinguish six real dimensions from four J-linear ones; the failed test log is retained. This distinction matters for admissible operator domains.

Multiplicity, endpoint, non-pointwise and genuinely coupled geometric actions are **not excluded**. For repeated complex modules the commutant becomes matrix-valued; such multiplicities and their physical grading must still be selected. Earlier multiplicity obstructions are retained rather than relabelled as new results. Mixing site/end-point summands also need not preserve the pointwise octonion product.

Conditionally, the single-carrier colour/charge image with complex branching `3_1⊕1_-3` has a Z3 kernel in `SU(3)×U(1)`, not a new weak factor. It is not the SM gauge representation.

## 4. Independent foundation work on P2–P6

### P2 — CST + DA/O

The native order operator is `D=L−Lᵀ`, with L the cover relation; it is not a borrowed CDT foliation or a retarded triangular Dirac operator. The diamond order has a genuine cover-graph cycle, two diagonal site gradings, and seven flat parallel imaginary octonion sections. A native order-three chord holonomy leaves exactly three imaginary directions. The order itself supplies neither that holonomy nor a preferred complex direction.

This uses CST order/link data directly. The CDT-to-order comparison in §2.1 is a separate information-loss result, not a replacement foundation.

### P3 — CFS + DA/O: exact information lost by the scalar Hessian

Take the actual n=1 CFS support on C² consisting of rank-one projectors onto

`ψ0=(1,0)`, `ψ1=(3/5,4/5)`, `ψ2=(3/5,4i/5)`,

with weights 1/3. These are rational-Hermitian admissible support operators, determinant zero, trace one and volume one. No minimiser status is assumed. Replacing ψ2 by its complex conjugate leaves every pair Lagrangian, causal action, boundedness functional, trace constraint and scalar weight Hessian unchanged. However,

`tr(P0 P1 P2) = 81/625 + (144/625)i`,

and the imaginary part changes sign under conjugation.

The new native ordered triple-trace table records this exact simultaneous-unitary invariant. It demonstrates that the existing scalar-Hessian O-field lift has discarded information available in the actual CFS operators. It is not a spacetime chirality, Berry-connection prescription or chosen octonion complex axis. The two supports need not be distinguished if antiunitary equivalence is deliberately included; the result is specifically failure to retain the complex oriented triple invariant.

### P4 — CDT + Two-Tier

On the tested actual disks the cochain Hodge-Dirac has `(b0,b1,b2)=(1,0,0)`, one cochain zero mode and Euler index one. Its scalar tensor lift to the Dixon carrier has algebraic kernel dimension and cochain-parity index **128**. This is a rank/Künneth calculation on the supplied finite module, not 128 generations or a physical Weyl index. The native Clifford calculations do not change this geometric operator into a chiral matter Dirac operator.

### P5 — CST + Two-Tier

A diagonal site grading with eigenvalues ±1 anticommutes with `L−Lᵀ` exactly when the undirected cover graph is bipartite. The order with cover chains `0<1<4` and `0<2<3<4` has a five-cycle cover graph, hence **no such grading**. A finite causal order need not possess a CDT-like rank parity.

For native chains, `nullity(L−Lᵀ)` is one for odd size and zero for even size, as follows from the tridiagonal recurrence. Disjoint unions supply arbitrary such geometric multiplicities. Tensoring with the Dixon carrier multiplies these algebraic zero modes by 128; it does not select three. More general non-diagonal spinor gradings are not ruled out.

### P6 — CFS + Two-Tier

For the three-projector support above, the actual fixed-support weight Hessian H has full rank three and trace three. Its current native Dixon tensor lift has trace **384**.

If an invertible Γ satisfied `{Γ,D}=0`, similarity would give `tr D=tr(-D)=0`. Therefore this H⊗I cannot be an odd Dirac operator for **any invertible grading**, even one mixing support and internal coordinates. This is stronger than rejecting only diagonal site parity, but scoped to the weight-Hessian operator, not all CFS Dirac constructions. Actual CFS spin spaces, admissible support variations and continuum-limit operators remain distinct, unresolved objects.

The conjugate-support triple-trace witness also proves that a selector depending only on this scalar Hessian cannot recover its lost oriented operator information. Neither this fact nor the shared fibre theorems count as a CFS physical-vacuum derivation.

## 5. Task108: scalar SOS and rank reduction

Let Y have rows y_a in the actual real native carrier, and put

`N=Σ_a ||y_a||² > 0`, `M=YᵀY/N`, `tr M=1`.

Define

`Q(M)=N^-2 Σ_ab ||y_a y_b+y_b y_a||²`,

`τ(M)=N^-1 Σ_a τ(y_a²)`, with `τ(x)=<1,x>`.

Every real PSD trace-one M is realised by a finite unit-sphere measure. Explicitly put weight `||y_a||²/N` at `y_a/||y_a||` and omit zero rows. Antipodal doubling makes it centred without changing M, Q or the involution penalty. Thus the following statements do not require non-centred measures or arbitrary nonunit physical atoms.

The native trace form is a symmetric involution matrix Θ, and

`τ(xy+yx)=2 xᵀ Θ y`.

On the self-adjoint locus Θ=I. Splitting the output into its unit and nonunit coordinates gives the exact SOS identity

`Q(M) = 4 tr(M²) + R(M)`, `R(M)≥0`.

For rank r, `tr(M²)≥1/r`, so

`Q(M)≥4/r`.

Consequences:

1. Every self-adjoint moment with **r≤9** satisfies `Q≥4/9`.
2. The native nine-frame attains equality: `M=P_V/9`, Q=4/9 and R=0.
3. Since the Dixon self-adjoint space has real dimension 64, unrestricted self-adjoint moments satisfy the certified lower bound **1/16**.
4. Any counterexample to the conjectured unrestricted 4/9 bound must have rank at least ten.

For equality at 4/9 within r≤9, rank is nine, the moment is isotropic on its support and every anticommutator has only scalar output. Polarisation gives a nine-dimensional element spin factor on that support. A genuine regular Clifford representation is a further property, verified for the supplied native witness, not inferred for every nonassociative element span.

No convexity or symmetry-averaging argument is used. The known nonconvexity and earlier withdrawn claims are preserved.

### Higher-rank counterexample search

A reproducible supplementary L-BFGS search uses the independently reconstructed native product, PSD factors of initial ranks 10,16,32,64, two deterministic seeds each, and analytic gradients checked against finite differences. Its output is **numerical evidence only**. Exact results above do not depend on its outcome. Any value below the conjectured bound would require a separate exact reconstruction/certificate before being called a counterexample.

**Outcome (`evidence/task108/self-adjoint-counterexample-search.json`):** across the 8 starts, 7 converged to 0.4444444444 (numerical rank 9), and one (initial rank 10, seed 122) converged to 0.5714285714 ≈ 4/7 (numerical rank 10). No value below 4/9 was found. The best value was 0.44444444444446.

## 6. Task109: exact penalised optimum for rank≤9

### 6.1 Universal trace/rank inequality

For arbitrary, not necessarily self-adjoint rows, set `B=Y Θ Yᵀ/N`. The scalar part of the anticommutator energy is `4 tr(B²)`, and `tr B=τ(M)`. Since B is real symmetric and has rank at most r,

`Q(M) ≥ 4 tr(B²) ≥ 4 τ(M)²/r`.

The second step is ordinary Cauchy–Schwarz on the nonzero real eigenvalues; B need **not** be PSD. The native involution identity gives

`D(M)=mean ||x-x*||² = 2(1-τ(M))`, `-1≤τ(M)≤1`.

Hence for every moment of rank at most nine and λ≥0,

`Q+λD ≥ (4/9) τ² + 2λ(1-τ)`.

### 6.2 A native family attaining this bound

Let a_1,…,a_9 be the retained native nine self-adjoint involutions, in flattened coordinates

`[3,5,7,9,121,105,26,28,30]`.

Use the **actual associative nucleus**, not an associative replacement for Dixon:

`h=i_C q_1`, `h²=1`, `g=1+s h`, `g^-1=(1-s h)/(1-s²)`, `s≠±1`.

The nucleus lies in C⊗H and is fixed by the crossed-product twist. Its elements associate with every native Dixon element. Therefore `φ_s(x)=(g x)g^-1` is an algebra automorphism of the full actual nonassociative crossed product. It need not preserve the declared involution or coordinate metric.

Set `v_i=φ_s(a_i)`. Seven v_i remain unchanged; two acquire the hyperbolic coefficients

`c=(1+s²)/(1-s²)`, `d=2s/(1-s²)`, `c²-d²=1`.

All native anticommutators remain

`v_i v_j+v_j v_i=2δ_ij 1`.

Their total coordinate norm is

`N(s)=9+4d²`.

The trace-normalised moment `M_s=Σ_i v_i v_iᵀ/N(s)` therefore has

`τ=9/N`, `Q=36/N²=4τ²/9`, `D=2(1-τ)`.

Every τ in (0,1] occurs for a real parameter. Rational s gives an exact **rational PSD moment** and rational weights `||v_i||²/N`; the normalised support directions can be algebraic rather than rational. For general λ the required parameter is algebraic. This does **not** establish the requested all-rational unit-support measure for every rational λ.

At τ=0, an existing rational unit square-zero element supplies Q=0, D=2. For example the native nucleus element with flat coordinates `[16,17,32,33]=(1/2,1/2,1/2,-1/2)` has these properties.

### 6.3 Exact scoped phase law

Completing the square proves the global optimum over **all native moments of rank≤9**:

`m_≤9(λ) = 2λ - (9/4)λ²` for `0≤λ≤4/9`,

`m_≤9(λ) = 4/9` for `λ≥4/9`.

For `0<λ<4/9`, `τ*=9λ/4`; at and above the transition, `τ*=1`. The transition is C1 with a discontinuity in the second derivative of this restricted minimum. Positive-λ equality requires rank nine and saturation of both scalar-trace and nonunit-output inequalities. The supplied family realises this; uniqueness up to a complete automorphism-orbit classification is not proved.

For the **unrestricted-rank** problem this is an exact upper bound, not a proved minimum. It does not revive either the refuted `min(2λ,4/9)` formula or the withdrawn complexified-V9 construction: nucleus conjugation generally leaves that old ansatz.

A supplementary unrestricted lower bound follows from the trace-form inertia (64,64): B has at most 64 positive and 64 negative eigenvalues, so `Q≥τ²/16`. Minimising gives `m(λ)≥2λ−16λ²` for `0≤λ≤1/16`, and `m(λ)≥1/16` above it. These weaker lower bounds do not close the gap to the upper family.

## 7. Task110: a selector tested and rejected

For a supplied Clifford frame and `J(u)=R_u`, define the candidate

`F(V,u)=Σ_i<j ||[L_ai L_aj/2,R_u]||_F²`.

It is an explicitly declared algebraic compatibility functional, not a coefficient or action derived from CCDR. Computing its complete quadratic form over every embedded octonion unit-imaginary direction gives:

- O standard seven-frame: `F=72 ||u||²`, constant on S6;
- supplied Dixon nine-frame: `F=1792 ||u||² +128 u_4²`.

Thus its Dixon minima form S5 with u4=0. The e4 axis is a maximum within this sphere, not a minimum. Maximising a stabiliser dimension instead is a different, unmotivated objective; it is not licensed by this calculation.

This searches the entire native right-octonion complex sphere for this frame, but not all complex structures in End_R(R128) or all Clifford systems. The P1 transport potential can reduce degeneracy only through supplied links. A physically selected pair `(V,J)` and a coupling to χ→1 remain open.

## 8. Task111: obstruction and a distinct constructive alternative

### 8.1 No extension of the old full odd system

The old Cl(9,0) left representation has volume `ω=±I`. Any endomorphism X anticommuting with all nine generators obeys

`Xω=(-1)^9 ωX=-ωX`.

Since ω is a nonzero scalar, X=0. Thus no tenth invertible operator of **either square sign** extends those same nine on this carrier. The analogous statement holds for the native octonion Cl(0,7) representation.

This is stronger than a search over extra multiplication elements, but it is explicitly **not** a no-go theorem for different Clifford embeddings on R128.

### 8.2 Native Cl(10,0) and Cl(11,0) on the same carrier

Let γ_i be the old nine left operators. In the native right nucleus take

`A_j=R_(i_C q_j)`, j=1,2,3.

Each A_j is a self-adjoint involution, the A_j pairwise anticommute, and every A_j commutes with all γ_i. These follow directly from nucleus associativity and the actual complex/quaternion product.

Keep γ_1,…,γ_8 and **replace** the ninth direction by

`γ_9 A_1`, `γ_9 A_2`, and optionally `γ_9 A_3`.

The resulting ten or eleven self-adjoint operators satisfy the full positive-signature Clifford relations exactly on the existing 128-real-dimensional Dixon carrier. They are compositions of actual native left/right actions, not conventional Pauli matrices and not a change of the carrier product. The old ninth generator is not retained, so §8.1 is not contradicted.

For the retained ordering:

- `volume_10²=-I`;
- `volume_11=J_C=R_(i_C)`;
- `Γ=J_C volume_10=-γ_11` is a self-adjoint involution, anticommutes with all ten operators and has two 64-real-dimensional eigenspaces.

With respect to J_C these are 32-complex-dimensional chiral spaces: two copies of a complex 16-dimensional Spin(10) half-spin module, not three physical generations.

Crucially, with the **previously supplied** `J=R_e4`, both `||[Γ,J]||²` and `||{Γ,J}||²` equal 256. The new internal grading neither commutes nor anticommutes with that J. A consistent physical choice of complex structure, grading, geometry and Dirac operator is still missing.

### 8.3 Exact brackets refute a dimension-based gauge identification

The native profiles compare the exact Lie brackets, centre and Killing ideals, not just dimensions:

| Candidate | Centraliser of old R_e4 | Centre | Derived part |
|---|---|---:|---|
| new spin(10) | su(2)³ ⊕ u(1) | 1 | su(2)³ |
| new spin(11) | su(2)⁴ ⊕ u(1) | 1 | su(2)⁴ |
| new spin(11), also commuting with Γ | su(2)³ ⊕ u(1) | 1 | su(2)³ |

The native Lie brackets give centre dimension one and compact semisimple derived dimensions 9,12,9. Compact Lie classification in these dimensions gives A1³,A1⁴,A1³, respectively. There is no A2 ideal and no embedded colour su(3): any homomorphism from simple su(3) to each su(2) factor is zero. A preliminary expectation of colour plus two U(1)'s, suggested by dimension alone, failed the exact test and was withdrawn; that failed log is retained.

No central U(1) is suppressed. These are useful different native constructions and precise colour/grading obstructions, not an SM spectrum. Different complex structures for the new frames remain unclassified.

## 9. Task112: exact global group for the original supplied pair

This section returns to the **original** nine-frame and J=R_e4, not the new frames of §8.2.

The exact centre Y of its twelve-dimensional Lie centraliser reconstructs, up to an overall sign, as

`Y=B_0,6+B_1,7+B_2,8`, `B_ab=γ_a γ_b/2`.

In the actual so(9) vector representation, `Y²` has eigenvalue −1 on six dimensions and 0 on three. Therefore Y rotates three equal orthogonal planes. Its vector centraliser is `u(3)⊕so(3)`, dimension twelve. Since the J-centraliser is contained in the Y-centraliser and has the same dimension, their Lie algebras coincide.

The Spin(9) inverse image H of `U(3)×SO(3)` is connected: a generator loop in U(3) lifts to the nontrivial central sign, so the preimage does not split into two disconnected covers. Using `Spin(6)=SU(4)` and `Spin(3)=SU(2)`, the spinor branching is the real form of `(4,2)`, with

`4 → 3_1 ⊕ 1_-3`.

Here the integer U(1) generator is `2Y`; the sign/conjugate convention is fixed only up to the natural overall orientation choice. No SM hypercharge normalisation is imposed.

### 9.1 Kernel and absence of a hidden disconnected extension

A central element `(ω^a,(-1)^b,e^{iθ})` acts trivially precisely if

`ω^a (-1)^b e^{iθ}=1`, `(-1)^b e^{-3iθ}=1`.

The second equation forces `θ=πk/3`, b=k mod2; the first forces a=k mod3. The kernel is exactly the six powers of

`(ω,-1,e^{iπ/3})`.

The real Spin(9) spinor representation is faithful, and the actual carrier is eight copies of it, so there is no further kernel. Thus

`H ≅ (SU(3)×SU(2)×U(1))/Z6`.

Lie algebra information alone would not rule out an additional disconnected centraliser component. Here it is excluded by an exact native witness. Any element commuting with J normalises the one-dimensional Lie centre, hence sends Y to ±Y. The + case is H. A representative of the − coset is `w=γ_0γ_1γ_2γ_3`; exact products give

`w²=I`, `{w,Y}=0`, `{w,J}=0`.

Every element of that coset is h w with h∈H and therefore anticommutes with J rather than commuting with it. Hence the full compact centraliser in Spin(9), not merely its identity component, is H.

### 9.2 Actual charge signs, chirality and anomalies

The symmetric native matrix JY has the exact spectrum

`−3/2:16`, `+3/2:16`, `−1/2:48`, `+1/2:48` in real dimensions.

Together with the spin branching and the old exact weak-Casimir result, this gives, relative to J, four copies of a vector-like pair of complex eight-dimensional modules:

`4[(3,2)_1 ⊕ (1,2)_-3 ⊕ (bar3,2)_-1 ⊕ (1,2)_3]`.

The real dimension is 128 and the J-complex dimension 64. All weak sectors remain doublets; the required right-handed weak singlets are absent. Perturbative anomaly coefficients cancel by conjugate pairing, and there are 32 complex weak doublets, even for the SU(2) global anomaly test. This is **vector-like cancellation**, not the chiral SM anomaly mechanism. No chirality/Dirac dynamics selecting a physical generation is supplied.

This Z6 theorem is conditional on the retained pair `(V9,R_e4)` and on taking its faithful native compact representation. It is not a theorem that CCDR selects this pair, this U(1) coupling, or this physical gauge group.

## 10. Task113 (this session)

### 10.1 P1 foundation: periodic-slice CDT

`FiniteCausalTriangulation.fromPeriodicLayers(int[])` builds S¹×[0,T]. Each layer is a spatial cycle with ≥3 vertices. Adjacent cycles are joined by a monotone periodic strip of `n_t+n_{t+1}` triangles. Every triangle still satisfies the existing CDT causal-type validation (two vertices in one layer, one in the adjacent layer). The constructor additionally checks that no triangle is repeated, that every edge lies in at most two triangles, and that each layer's spatial edges form a single cycle.

Verified (Java and an independent Python construction): χ=0, boundary edges = n_0+n_T, (b0,b1,b2)=(1,1,0). Time-periodic (toroidal) CDT is deliberately **not** offered, because a closed timelike loop contradicts the causal order that the CST bridge derives from the triangulation.

### 10.2 Exact lemma: chirality of commuting symmetries lives on ker D

Let H=H₊⊕H₋ be finite-dimensional, Γ=±1 on H±, and D self-adjoint with DΓ=−ΓD. Let X commute with D and Γ. For λ>0, let E±_λ be the λ-eigenspaces of D² in H±. Then D: E₊_λ → E₋_λ is an isomorphism (D²=λ on E₊_λ), and DX=XD. Hence X|E₋_λ = D X|E₊_λ D^{-1}.

Consequently every Lie-algebra representation by operators commuting with D and Γ is **equivalent on E₊_λ and E₋_λ, i.e. vector-like on (ker D)^⊥**. Any chiral asymmetry lives only on K±=ker D∩H±. An su(2) that acts nontrivially on one chirality only therefore needs dim(K₊∩isotypic) ≥2 (or the same for K₋).

This is the finite form of the familiar statement that chiral charges forbid mass terms. The new content is that, on native CCDR data, the relevant kernel is **computed** rather than chosen.

### 10.3 Native CDT values (flat octonion fibre)

Take the actual field-action kernel (the cochain Hodge–Dirac `d+dᵀ` on all cells) tensored with I₈ on O(Q). Γ is cochain-degree parity, J=R_u, and colour is [z_spin7(R_u),z_spin7(R_u)] ≅ su(3). The kernel is H^ev⊗O ⊕ H^odd⊗O. The certificate `octonionChiralKernelCertificate` gives:

| Complex | V,E,F | (b0,b1,b2) | (b_ev,b_odd) | dim_Q comm{D,Γ} | kernel part | massive (vector-like) part | one-chirality su(2) |
|---|---|---|---|---:|---:|---:|---|
| disk [2,2] | 4,5,2 | (1,0,0) | (1,0) | 14 | 1 | 13 | impossible |
| disk [3,3] | 6,9,4 | (1,0,0) | (1,0) | 10 | 1 | 9 | impossible |
| cylinder [3,3] | 6,12,6 | (1,1,0) | (1,1) | 37 | 2 | 35 | impossible |
| cylinder [3,4] | 7,14,7 | (1,1,0) | (1,1) | 21 | 2 | 19 | impossible |

In every case the massive pairing identity `x^E·χ(AᵀA) = x^{V+F}·χ(AAᵀ)` holds exactly, with A=D₋₊. The fibre commutant End_{colour,J}(O) is C⊕C (real dimension 4). The **maximal** colour/J/D/Γ symmetry on the kernel is u(b_ev)²⊕u(b_odd)². This is abelian here, because b_ev, b_odd ≤ 1. The Python control recomputes the commutant dimensions from an independent multiplicity formula, b_ev²+b_odd²+Σ_{μ>0} m(μ)², and matches Java's exact nullspace values. The result is unchanged for a mixed rational axis u=(3e₁+4e₄)/5.

**Corollary (2D CDT, flat links).** CDT forbids spatial topology change, so a 2D CDT on Σ×I with k_c circle and k_i interval spatial components has (b_ev,b_odd)=(k_c+k_i, k_c). A one-chirality nonabelian colour-commuting zero-mode symmetry therefore needs **at least two disconnected spatial universes**.

*Conditional remark, not implemented:* for Σ³×I, cohomology gives (b_ev,b_odd)=(b0+b2, b1+b3)(Σ). For a closed orientable connected Σ³ this is (1+b1, 1+b1). Zero-mode doublet capacity then requires b1(Σ)≥1. For example, S¹×S² gives exactly (2,2), so the zero-mode content is a u(2) doublet in one chirality and two states in the other. This is topological counting only. It concerns nonlocal zero modes (§10.4), not gauge fields, and is not an SM-generation claim.

### 10.4 Locality obstruction

A cell-local symmetry ⊕_c T_c with T_c∈End_{colour,J}(O) commutes with D⊗I iff D_{cc'}(T_{c'}−T_c)=0 for every incidence. On a connected complex T is therefore constant. Its compact part is u(1)⊕u(1), and all brackets vanish (computed exactly; one connected component in all tested cases). The proved **single-carrier colour/weak obstruction of Task108 §3 thus extends to the whole native CDT complex with flat links**. The nonabelian symmetries of §10.3 (when b≥2) are nonlocal combinations of harmonic forms and cannot be gauge transformations without further data. Non-flat (holonomy) links, enlarged fibres and non-pointwise couplings are not excluded.

### 10.5 Site-multiplicity candidates are triangulation-symmetry artefacts

`kineticMultiplicityCertificate` gives exact data for the native kinetic operator K=d+dᵀ: the number of distinct eigenvalues is the degree of the squarefree part of the characteristic polynomial, and dim_Q comm(K)=Σm². A colour-commuting u(m) on O^N exists exactly on eigenvalues of multiplicity m≥2.

| Complex | N | distinct eigenvalues | dim comm(K) | nonabelian | max rational multiplicity |
|---|---:|---:|---:|---|---:|
| disk [2,2] | 11 | 5 | 27 | yes | 3 |
| disk [3,3] | 19 | 19 | 19 | no | 1 |
| disk [2,3,2] | 25 | 25 | 25 | no | 1 |
| cylinder [3,3] | 24 | 11 | 74 | yes | 5 |
| cylinder [3,4] | 28 | 21 | 42 | yes | 2 |

Degeneracy appears only for symmetric triangulations: the small [2,2] disk and cylinders with rotation/reflection symmetry. It disappears for asymmetric disks, so it is not a refinement-stable property. The resulting u(m) are global (nonlocal) and do not respect Γ. **They are not a weak sector.**

### 10.6 P2/P5: order-complex homology of causal sets (independent of CDT)

`FiniteCausalSet.orderComplexBettiNumbers()` computes rational homology of the order complex, whose k-simplices are (k+1)-element chains. It imports no foliation or cell structure.

| Order | Betti numbers |
|---|---|
| causal diamond, radius 2 | (1,0,0,0,0) |
| product grid 2×3 | (1,0,0,0) |
| 3-crown (bipartite 6-cycle) | (1,1) |
| two disjoint 2-chains | (2,0) |
| crown + two incomparable common maxima | (1,0,1) ≅ S² |
| the same + one global maximum | (1,0,0,0) |

**Exact remark:** an order with a global minimum or maximum has a cone as its order complex, hence a contractible one. Causal intervals and any causal set with a first element therefore have (b_ev,b_odd)=(1,0) and no zero-mode doublet capacity. Non-cone orders can have b_ev=2. Whether physically relevant (for example, sprinkled) causal sets have such order complexes, and which Dirac operator CST should use, are open. The order-complex Hodge–Dirac is not identified with a CST matter operator. Tensoring with the Dixon carrier (P5) multiplies multiplicities by 128 and selects nothing.

### 10.7 Task108: exact KKT at the nine-frame for every rank

Let C_k be the symmetric 64×64 matrices of the k-th self-adjoint coordinate of the native anticommutator. Then Q(M)=Σ_k tr(C_k M C_k M), M₀=P_V/9 and G=∇Q(M₀)=2Σ_k C_k M₀ C_k. The exact certificate `dixonNineFrameKktCertificate` (also recomputed independently in Python with integers and Fractions) shows:

- Q(M₀)=4/9.
- Z := G − 2Q(M₀)I is **diagonal** in the native self-adjoint basis, with spectrum {0⁹, (16/9)³⁰, (32/9)¹⁸, (48/9)⁶, (64/9)¹}.
- ZM₀=0 and ker Z = V.

This is exact KKT with **strict complementarity** for min Q over PSD trace-one moments of **any rank**. Because Q is quadratic, for every trace-one M (PSD or not)

`Q(M) = 4/9 + ⟨Z,M⟩ + Q(M−M₀)`, with ⟨Z,M⟩ ≥ (16/9)·tr(P_{V⊥}M) for PSD M.

So any counterexample must make Q(M−M₀) more negative than −⟨Z,M⟩. The indefinite form Q on traceless symmetric matrices has negative directions (numerical minimum −32 on the critical cone), so this does not prove the bound globally.

**First-order deformations (exact).** Linear maps A: V→V⊥ that keep all anticommutators scalar to first order form a space of dimension exactly **13** (out of 9·55=495).

**Second order (numerical, float64; `evidence/task113/nine-frame-second-order.json`).** On the 539-dimensional critical cone, the Hessian including the PSD-cone curvature (σ) term has minimum ≈ −4·10⁻¹⁴, kernel dimension 13 and smallest positive eigenvalue 4. Its kernel equals the first-order deformation space. The isometric derivation algebra of the self-adjoint anticommutator structure is 13-dimensional, but its orbit through M₀ is only 7-dimensional. Nevertheless, Levenberg–Marquardt integration along **each** of the 13 directions (ε=10⁻¹,10⁻²) reaches genuine Clifford nine-frames (residual ≤6·10⁻¹⁶, |Q−4/9| ≤1.2·10⁻¹⁶).

**Status.** Numerically, the nine-frame lies on a (≥13-dimensional) Morse–Bott manifold of minimisers that is locally optimal across all ranks. An exact local theorem still needs an exact parametrisation of that manifold. The **global arbitrary-rank** 4/9 conjecture remains open. The earlier numerical search found no value below 4/9 (seven of eight starts converged to 4/9 and one to the local value 4/7).

### 10.8 What Task113 does not do

It does not supply holonomy dynamics, non-flat colour transport in the chiral-kernel certificate, a Lorentzian spinor bundle, a physical choice of Γ or J, a CFS (P3/P6) advance, three generations, Higgs/Yukawa structure or any continuum statement.

## 11. Native implementation and final verification

New native code extends existing owners only. There are no new algebra builders.

| Owner | Addition |
|---|---|
| `FiniteCausalTriangulation` | `fromPeriodicLayers(int[])` |
| `FiniteAlgebraFieldAction` | `octonionChiralKernelCertificate`, `kineticMultiplicityCertificate`, `dixonNineFrameKktCertificate` |
| `FiniteCausalSet` | `orderComplexBettiNumbers()` |
| `CCDRFinitePathAlgebra` (registry) | `octonion-cdt-chiral-kernel-certificate`, `field-kinetic-multiplicity-certificate`, `dixon-nine-frame-kkt-certificate`, `cst-order-complex-betti` |
| `DAOModuleFlow` / `TwoTierFlow` (facades) | `octonionCdtChiralKernelCertificate` / `dixonNineFrameKktCertificate` |

Tasks108–112 source (carried from the previous session) adds to `FiniteAlgebraConnection`, `FiniteCausalFermionSystem` and `FiniteAlgebraFieldAction`, with four Task108–112 test classes. The runtime manifest `concrete-catalog.tsv` (2151 operations / 83 builders) was regenerated from `ConcreteAlgebrasExample.catalogManifest`. `sync_native_catalog.py --check` and `coverage.py --check` (2641 concepts) pass.

| Check (this session, at the final tree) | Result |
|---|---|
| Carried Tasks108–112 tree before Task113 edits: `mvn clean verify` | 1584 tests, 201 suites, 0 failures/errors/skips, BUILD SUCCESS |
| **Final** `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify` | **1590 tests, 202 suites, 0 failures, 0 errors, 0 skipped, BUILD SUCCESS**, 1200 s wall, JAR built |
| Task113 Java class | 6/6 (225.7 s; the KKT and multiplicity certificates dominate) |
| **Final** Python `unittest discover -s tools -p 'test_*.py'` | **232 tests OK** (226 carried + 6 Task113), 147 s |
| Task113 second-order evidence script | numerical, 275 s, JSON in `evidence/task113/` |

Evidence is in `docs/audit/evidence/task113/`: the final Maven log, the final Python log, the carried pre-Task113 logs, surefire XML for all Task100–113 classes, `nine-frame-second-order.json` and `tested-source-manifest.json` (SHA-256 of every changed or new path). The Task108 numerical search is in `docs/audit/evidence/task108/`.

## 12. Reproduction and deliverables

```
git clone -b ccdr-derivation-audit https://github.com/rakovpublic/algebraphysicsflows && cd algebraphysicsflows
git checkout a4642d093af903b55ae975acf5c7db7ad3d61bab
git apply CCDR_TASK108_113_SOURCE.patch.txt
export JAVA_HOME=<JDK 17>; mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'
```

The patch contains every source, test, tool and documentation change. The bulky logs and surefire XML are left out of the patch; they are in the ZIP. The patch was applied to a fresh clone of `a4642d09`, and every resulting file hash matched the tested tree. The work is not committed or pushed.

## 13. Six-path status and open problems

| Path | New this campaign | Status |
|---|---|---|
| P1 CDT+DA/O | transport, holonomy, axis Hessian, colour commutants, single-carrier weak obstruction; Task113 chiral-kernel lemma, native kernel parities, locality and multiplicity obstructions | OPEN: no chiral weak sector; flat-link pointwise route obstructed |
| P2 CST+DA/O | finite transport sign/cycle data; order-complex homology (cone ⇒ contractible) | OPEN |
| P3 CFS+DA/O | triple-trace loss by the scalar Hessian (Task108); **not advanced in Task113** | OPEN |
| P4 CDT+Two-Tier | index 128 per sector; Dixon KKT certificate (algebra side) | OPEN |
| P5 CST+Two-Tier | five-cycle has no grading; order-complex ⊗ Dixon selects nothing | OPEN |
| P6 CFS+Two-Tier | H⊗I trace 384, no invertible odd grading; **not advanced in Task113** | OPEN |

Open problems, in priority order:

1. Non-flat colour transport in the chiral-kernel certificate (Task114).
2. Enlarged fibres with a derived grading (Task115).
3. An exact nine-frame manifold and a global Q≥4/9 bound (Task116).
4. Sprinkled-causal-set order complexes and the CST Dirac operator (Task117).
5. An oriented CFS triple-trace chirality datum (Task118).

Physical selection of J and Γ, three generations, Higgs/Yukawa structure, the spectral action, the continuum limit and the status of χ→1 remain open on every path.
