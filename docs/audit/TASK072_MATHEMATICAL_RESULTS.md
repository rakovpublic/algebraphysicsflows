# Tasks 072–077: proper bimodules, gauge kernels, CFS position variation and transfer obstructions

## Finding and scope

**The Standard Model is not derived.** This execution advances the selected-module bottleneck by classifying all complex-linear first-order operators on arbitrary supplied finite complex semisimple bimodules, rather than another full-simple regular control. It derives their canonical faithful gauge image, an exact Dirac-link restriction and a conditional lower bound on the algebra required for colourless weak-doublet links. Separately, it disproves full position minimality of the Task 071 fixed-support weight optimum and improves the CFS transition upper bound to approximately **1.5774902126335992**. Foundation lift ambiguities, spectral compression and a fixed-background shape equation are proved with explicit hypotheses.

The local asynchronous χ→1 dimensional-reduction postulate is retained. No oscillating-crystallisation substitution, observational analysis, cosmological fitting, physical prediction update or empirical SM claim is made. The six physical derivations remain incomplete. Shared internal identities are not counted as six independent derivations.

## 1. Repository reconciliation and provenance

- Actual input HEAD: **161e5ad16011d16ab40b9dffc04d67ebaa085b78**.
- Actual parent: **b2709edb3afbeab20546882c22726769e17db559**.
- `git ls-remote` confirmed the requested branch resolves to the input SHA. The parent-to-input diff includes the Task 066–071 production work, four tests, independent checker and audit artefacts. No old patch was applied.
- All **609** historical tested-source manifest entries match the current branch byte-for-byte. All eight changed production-source files match their recorded final SHA256. Four new Java test classes and the independent Python file are present. The seven historical operation names occur in the committed catalogue; the fresh native catalogue regression verifies actual registrations.
- Of **760** historical changed-file records, **11** refer to absent historical log files. These are missing, not mismatching production source. Their hashes cannot be validated from this checkout. Old XML and other historical evidence are retained. The fresh builds have new evidence, not invented reconstructions of old logs.
- Consequently the historical **1,424-test result identifies the same production/test/tool source**, but its old execution is not a fresh execution and the old missing logs cannot be recovered from hashes. The separately launched untouched clean baseline checks current execution reproducibility.
- Current status/ledger metadata is corrected to the actual input. Old Task 066 reports and evidence remain historical, without silently rewriting their then-current HEAD descriptions.
- Canonical upload hashes match: CCDR v7.10 `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`; Synthesis v3.9 `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`. Synthesis §21.5 explicitly leaves the finite-space choice unresolved. CCDR's detailed geometric functional places the Weyl term in the **volume**, not on the boundary; Task 077 respects that distinction.

### Toolchain

`java` and `mvn` were not on PATH. The existing provisioned executables were verified: Temurin **17.0.21.1+2**, Maven **3.9.11**. An initial Maven version query without JAVA_HOME failed; setting JAVA_HOME to the verified JDK fixed it. Compilation remains source/target 1.8; this is not a Java-8-runtime test. No manual javac, dependency installation, commit, push, merge, rebase, reset or history rewrite was used. Work occurs in an isolated clone, preserving other user trees.

## 2. Task 072 — all first-order operators on a supplied semisimple bimodule

### Definitions and assumptions

Let `A = ⊕_(i∈I) M_(n_i)(C)` and

`H = ⊕_(i,j) C^(n_i) ⊗ (C^(n_j))* ⊗ C^(m_ij)`.

Only nonzero multiplicities occur. Omit algebra factors acting nowhere; left faithfulness and right faithfulness are reported separately. `L(a)` acts on the first factor and the opposite action `R(b)` on the dual second factor. Equip H with its standard tensor-product Hermitian inner product. D is **complex-linear**. Anti-linear operators are not included in the dimension count. A rational matrix represents a rational-coefficient slice of this complex-linear space.

Denote by `E_L` and `E_R` the trace-preserving Hilbert–Schmidt conditional expectations on End(H) onto `L(A)'` and `R(A)'`. In supplied coordinates `(i,a,j,b,μ)`, for example,

`(E_L D)_[(i,a,j,b,μ),(k,c,l,d,ν)]`

is zero unless `i=k` and `a=c`; otherwise it equals

`(1/n_i) Σ_x D_[(i,x,j,b,μ),(i,x,l,d,ν)]`.

The analogous expression averages the right index, retaining an identity on the right irreducible factor. The descriptor is a five-column existing rational matrix; each represented rectangle must be complete. Duplicate, fractional, negative, incomplete and mismatched coordinates are rejected. No new carrier, matrix library, arithmetic or registry is introduced.

### Theorem 072.1 — classification and orthogonal projection

The following are equivalent:

1. `[[D,L(a)],R(b)]=0` for all a,b.
2. `D ∈ L(A)' + R(A)'`.
3. `ΠD = D`, where `Π = E_L + E_R − E_L E_R`.

The two expectations commute. Π is the orthogonal Hilbert–Schmidt projection onto the **entire** first-order space.

**Proof.** Split D into blocks from H_kl to H_ij. Commuting with left and right central matrix-factor idempotents first shows that a block changing both i≠k and j≠l must vanish: its double commutator has the block itself, up to sign, as a component. If only the left character changes, the first-order equation forces the block to intertwine the common right full-matrix action; its right irreducible factor is the identity. If only the right character changes, the left factor is the identity. For a block with both characters unchanged, decompose its operator space as

`(C I_i ⊕ sl_(n_i)) ⊗ (C I_j ⊕ sl_(n_j)) ⊗ End(C^(m_ij))`.

The double-commutator equation removes exactly the `sl_(n_i)⊗sl_(n_j)` component. Indeed the common kernel of the commutator maps on each traceless matrix space is zero; choosing all matrix units detects each tensor component. The surviving terms have identity in the left or right factor, proving (1)⇔(2). The conditional expectations average independent commuting left/right unitary actions, so commute; their product projects onto the intersection of their ranges. For two commuting orthogonal projections their sum minus product is the orthogonal projection onto the sum of ranges. This proves all assertions. ∎

The argument works also for n_i=1 or m_ij>1 and for disconnected graphs. It does not turn the native octonion or Two-Tier product into an associative algebra: A and its module must first be supplied or independently selected as represented data.

### Corollary 072.2 — exact dimensions and commutants

Set `l_i=Σ_j n_j m_ij`, `r_j=Σ_i n_i m_ij`. Then

- `L(A)' ≅ ⊕_i M_(l_i)(C)`; dimension `d_L=Σ_i l_i²`.
- `R(A)' ≅ ⊕_j M_(r_j)(C)`; dimension `d_R=Σ_j r_j²`.
- Joint commutant `≅ ⊕_(i,j) M_(m_ij)(C)`; dimension `d_0=Σ_(i,j) m_ij²`.
- First-order dimension `d_FO=d_L+d_R−d_0`.
- The bicommutant of either represented full semisimple *-algebra is that represented algebra itself. Its dimension is the sum of n_i² over its active side.

**Proof.** Decompose H into isotypic components for each action and apply the matrix-unit commutant theorem. The intersection retains only multiplicity endomorphisms. The dimension formula follows from the sum/intersection formula. The same decomposition proves the finite double-commutant assertion. ∎

These are algebra and operator-space dimensions, not particle multiplicities. The selected complex semisimple algebra has zero associator, nucleus A and centre C^|I| by definition; these are not newly computed nuclei of the native nonassociative algebras. Its complex derivation Lie algebra is `⊕ sl_(n_i)(C)`, compact inner real form `⊕ su(n_i)`; *-automorphisms are factorwise PU(n_i), with permutations among isomorphic simple factors if those labels are not fixed. Gauge lifts below act on H and are not automatically automorphisms of the native product.

### Real structure, grading and Dirac compatibility

A canonical adjoint-exchange antiunitary J exists on this specified module precisely when `m_ij=m_ji`, after selecting antiunitary pairings of the multiplicity spaces. It sends H_ij to H_ji and can be chosen J²=1. Necessity follows by comparing opposite simple-module multiplicities; sufficiency follows by adjunction on the rectangular matrices and conjugation/exchange on paired multiplicity bases. This closure is what the gauge certificate checks; it does not classify every possible real structure or KO-sign.

Π preserves adjoints. Under this J, conjugation by J swaps E_L and E_R and thus preserves Π. For a supplied self-adjoint involution Γ in the joint commutant, conjugation by Γ commutes with the two expectations. Therefore successive commuting projections impose first order, self-adjointness, `JD=DJ` and `ΓD=-DΓ`, provided `JΓ=±ΓJ`. This is a constructive **conditional** existence/projection statement, not selection of J,Γ or a nonzero D. A zero odd subspace is possible, as Task 073 proves.

### Native implementation and verification

- Owner: `FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection/Certificate`.
- Existing builder: `CCDRFinitePathAlgebra`.
- Existing facades: `DAOModuleFlow`, `TwoTierFlow`.
- Native same-carrier binary dispatch: **ICustomResultOperation / performCustomResultOperation**, not a fabricated transfer or left-projection signature.
- `SemisimpleBimoduleFirstOrderExactTest` constructs the represented matrix units independently, checks every projected superoperator unit against every defining double commutator, computes the full equation-kernel dimension independently, and checks idempotence, Hilbert–Schmidt self-adjointness, regular-case reduction, multiplicity and invalid descriptors.
- Independent Python directly assembles all double-commutator equations. Example `(n_0,n_1)=(2,1)`, reverse edges: dim H=4, first-order dimension8. Adding H_11: dim H=5, first-order dimension17. Multiplicity-two reverse scalar edges: dim H=4, dimension8. The regular M2 case gives7.

**Grade:** P4 theorem; P5 for the exact finite instances and native projection identities tested. No universal finite regression is mistaken for the general proof.

## 3. Task 073 — canonical global gauge image and actual Dirac/scalar-link obstructions

### Theorem 073.1 — faithful canonical gauge image

Let G be the undirected graph with one active simple factor at each vertex and an edge for every nonzero m_ij (loops permitted). Let c be its number of connected components. The canonical lift acts by

`X_ij ↦ u_i X_ij u_j†`.

Its full kernel is exactly one common scalar U(1) per connected component. Thus its faithful compact image is

`(Π_i U(n_i)) / U(1)^c`,

and its Lie-algebra dimension is `Σ_i n_i² − c`.

**Proof.** On each occupied rectangular matrix space, `u_i X = X u_j` for every X. Matrix units force u_i and u_j to be scalar, with the same scalar. For a loop, commuting with every square matrix forces its vertex unitary scalar too. Connectivity propagates equality; arbitrary common componentwise phases act trivially. There is no further noncentral or disconnected kernel. ∎

The native gauge certificate reports active factors, algebra/central-potential dimensions, component kernel, faithful gauge-image dimension, reverse-copy closure and left/right faithfulness. It does not solve charge normalisation for an unselected physical module.

### Theorem 073.1a — minimal faithful real-bimodule selection, conditional on the algebra

In this subsection 'faithful' means faithful for each individual left/right A action, **not** a faithful representation of the full enveloping algebra A⊗A^op (which would require every simple pair).

For A=M_n(C)⊕M_m(C), n≠m, the minimum complex dimension of a faithful bimodule admitting the adjoint-exchange J above is **2nm**. Up to bimodule isomorphism its unique minimum is the single reverse pair H_nm⊕H_mn.

**Proof.** Write the symmetric multiplicity matrix as [[x,z],[z,y]], with x,y,z nonnegative integers. Dimension is n²x+m²y+2nmz. If z≥1, the lower bound2nm is attained only by z=1,x=y=0. If z=0, faithfulness requires x,y≥1 and dimension≥n²+m²>2nm. ∎

This is actual module selection by an explicit mathematical criterion **after A has been supplied**; it does not select A from CCDR. For n=m the uniqueness statement fails because the two loops also attain the bound.

Minimality alone becomes nonunique already for A=M3⊕M2⊕C. Its minimum faithful J-closed bimodule dimension is10, attained by exactly two simple multiplicity graphs: (i) colour–scalar reverse pair plus the weak regular loop, (ii) colour–scalar and weak–scalar reverse pairs. Their gauge-image dimensions are respectively12 and13. Neither contains a coloured weak doublet.

**Proof.** Positive costs allow every minimizing nonzero multiplicity to be1. A colour loop costs9 and requires at least4 more to cover weak/scalar vertices; a colour–weak reverse pair costs12 and needs at least a scalar loop1. Any minimizer below13 must therefore use the colour–scalar pair, cost6. Covering the weak vertex costs at least4, attained either by its regular loop or its scalar reverse pair. The two resulting graphs have respectively two and one connected components, giving gauge dimensions14−2 and14−1. ∎

Thus even this natural minimality principle does not generally select the gauge group, much less the SM spectrum. Extra requirements must be proved rather than hidden in the word 'minimal'. These inverse-module minimum results are derived and independently enumerated, not a new native integer-optimisation operation.

### A proper-subalgebra alternative with the target Lie algebra is possible, but insufficient

Choose, conditionally, A=M3(C)⊕M2(C). Its minimum faithful J-closed H is then H_32⊕H_23 by the preceding theorem. The canonical image is

`(U(3)×U(2))/U(1)_diag ≅ (SU(3)×SU(2)×U(1))/Z6`.

**Proof of the stated global form.** Map `(A,B,z)` to the class of `(z A,B)`. Given arbitrary `(u,v)`, choose a scalar λ making λv determinant one and choose z with determinant `(λu)/z` equal one; this proves surjectivity. A kernel element has `zA=λI3`, `B=λI2`, so λ²=1 and z³=λ. Hence z⁶=1, and the six-element kernel is generated by `(ωI3,−I2,e^(iπ/3))`. ∎

On H_32 the U(1) charge in this explicit covering is +1; on H_23 it is −1. This is a legitimate chosen period and charge lattice for **this** representation, not derived physical hypercharge. This module contains a bifundamental and its conjugate, no required colour/weak singlet spectrum. Counting J-related spectral antiparticles as independent same-handed Weyl fields would be an invalid physical anomaly argument.

It is not excluded by the full-envelope result: a unital complex *-embedding in M64(C) exists whenever `3k+2l=64`, k,l positive. There are **ten** such multiplicity choices (k=2,4,…,20), before additional module/Dirac choices. These are explicit block-diagonal algebra embeddings, not fixed-product automorphisms of the native Two-Tier algebra and not a native selection theorem. They demonstrate why the full defining-module failure does not justify abandoning proper subalgebras, and why envelope size does not uniquely select one.

### Theorem 073.2 — no odd mass on the two reverse-edge minimal module

Give H_32 and H_23 opposite scalar grading signs. Every odd D is off-diagonal between these two summands. Every such block changes both its left and right simple-factor characters, so first order forces it to zero by Theorem 072.1. Thus **D=0 is the only odd first-order operator**, regardless of self-adjointness or the chosen adjoint J.

This is a no-go only for this two-edge module, this grading and the canonical full-factor actions. It is not a no-go for more edges, multiplicity gradings, another lift, another represented algebra or any CCDR foundation. Repeated multiplicity within a fixed edge with nontrivial multiplicity grading changes the hypotheses.

### Theorem 073.3 — scalar links and a conditional three-factor lower bound

A first-order block between H_ij and H_il has the form identity on their common left factor, tensor an arbitrary right/multiplicity map. Under the canonical lift its scalar parameters transform as `bar(n_j)⊗n_l` with central charge `c_l−c_j`. A block between H_ij and H_kj similarly transforms as `n_i⊗bar(n_k)` with charge `c_i−c_k`. Distinct copies of one oriented edge still cannot acquire different canonical central charges.

**Proof.** The commutant classification in Task 072 gives the identity spectator factor. Conjugating the block by `u_i⊗bar(u_j)` and the inverse source action cancels the common spectator and leaves exactly the stated two endpoint representations. ∎

If one additionally demands (a) full independent colour M3 and weak M2 factors, (b) a coloured weak doublet and coloured weak singlet sharing that same colour endpoint, (c) a colourless weak-doublet scalar link, and (d) no external multiplicity gauge action or subgroup restriction, then their other endpoints must have sizes2 and1. Therefore a **third scalar character** is necessary and the complex represented algebra dimension is at least `9+4+1=14`. A chosen M3⊕M2⊕C graph attains this conditional algebra bound and produces the stated scalar representation.

This is not selection of C⊕H⊕M3(C): the quaternionic real form, graph multiplicities, chirality, hypercharge direction, anomaly cancellation, lepton sector and actual D remain unselected. A larger simple algebra restricted to a subgroup or a justified multiplicity action lies outside the theorem. In particular this statement does not prohibit an SM construction with different hypotheses.

### Theorem 073.4 — adding a scalar endpoint leaves an extra U(1), and full J-doubled lift unimodularity is automatic

For a connected complex A=M3⊕M2⊕C graph, the full canonical image has dimension14−1=13, with Lie algebra `su(3)⊕su(2)⊕u(1)²`, not the SM Lie algebra. More generally,

`det_H U(u) = Π_i (det u_i)^(κ_i)`,

`κ_i=Σ_j n_j(m_ij−m_ji)`.

Thus reverse-copy closure `m_ij=m_ji` makes **the determinant-one condition on the full canonical gauge lift identically automatic**. It cannot remove the extra U(1). This condition is `det_H U(u)=1`, and must not be confused with a determinant condition on the left algebra representation `det_H L(u)=1`.

**Proof.** On H_ij, the tensor determinant formula gives `(det u_i)^(n_j m_ij) (det u_j)^(−n_i m_ij)`. Multiplying over edges gives the stated κ_i. Symmetric multiplicities cancel every exponent. The gauge dimension is Theorem073.1. ∎

A determinant condition on an independently selected chiral/particle lift can be nontrivial, but selecting that sector is an additional assumption. The next theorem separately handles full left-representation unimodularity. A quaternionic real form, restricted lift or justified central extension changes the hypotheses. These are precise bottlenecks, not universal no-go statements against the SM or either native algebra. The determinant formula is derived and independently checked; no new native determinant-selection operation or physical hypercharge selection is claimed.

### Theorem 073.5 — one full left-determinant condition does not reduce the canonical image either

In the full complex semisimple setting above, let `χ(u)=det_H L(u)` and U be the canonical bifundamental gauge lift. Then

`U(ker χ)=U(Π_i U(n_i))`.

**Proof.** The common diagonal scalar `(λI_(n_i))_i` lies in ker U and acts as λI_H on the left representation. Therefore its χ-character is λ^N, N=dim_C H>0, which maps U(1) onto U(1). For any u choose λ^N=χ(u)^−1. Then λu has left determinant1 but exactly the same gauge image. The opposite inclusion is immediate. ∎

Thus left unimodularity is not 'automatic' as a condition on representatives, but its single full-H determinant condition can be absorbed entirely into a canonical-kernel phase. It removes no continuous physical gauge-image direction in this specified all-complex full-unitary construction. A character that genuinely constrains the quotient must be trivial on its kernel; otherwise its kernel subgroup can still project onto the whole image as here. Extra independent constraints or real-form restrictions can change the conclusion and require proof.

An exact finite control uses the connected M3⊕M2⊕C scalar-star module of dimension10. Its left multiplicities are(1,1,5). Central angles(1/7,2/11,−1/13), in units of2π, have full left determinant angle408/1001. The common shift−204/5005 sets that determinant angle to zero while leaving every edge charge unchanged. `left-unimodularity-certificate.json` and its independent checker verify the rational identities. Neither theorem claims that the quaternionic SM finite algebra has the same full complex central kernel; it does not.

**Verification/grade:** P4 general gauge/link/global-group proofs; P5 finite gauge dimension, reverse closure and first-order obstructions exercised natively, with independent Fraction central-kernel and matrix-equation controls. No native general Lie-group classifier is claimed.

## 4. Task 074 — CFS angular variations, a new nonminimum certificate and improved cap

### Definitions

Use the existing full-Hermitian spin-dimension-one support `x_i=a_i I+v_i·σ`, weights w_i≥0 and depths `d_i=|v_i|²−a_i²≥0`. Put

`Q_ij=(a_i a_j+v_i·v_j)²−d_i d_j`,

`S=Σ_ij 2 w_i w_j max(0,Q_ij)`, `D=Σ_i w_i d_i`, `B=2S+4D²`.

Rotate one v_i in the p,q plane by the rational Cayley parameter t:

`v_p(t)=((1−t²)v_p−2t v_q)/(1+t²)`,

`v_q(t)=(2t v_p+(1−t²)v_q)/(1+t²)`.

All weights, a_i, radii and determinant depths stay exactly fixed. Therefore volume, trace and D stay fixed and `B(t)−B(0)=2[S(t)−S(0)]`. Positivity and operator inertia constraints are preserved for all real t. This is an actual admissible support-position variation, not a supplied physical spin transport.

### Theorem 074.1 — exact right angular derivative, including clipping boundaries

For direction sign s=±1, at t=0+ let `z_ij=a_i a_j+v_i·v_j` and

`q'_ij=4s z_ij (v_ip v_jq−v_iq v_jp)` for j≠i.

Then

`S'(0+)=4 w_i Σ_(j≠i) w_j C(Q_ij,q'_ij)`,

where C(Q,q)=q for Q>0, 0 for Q<0, and max(0,q) for Q=0. Also `B'=2S'`.

**Proof.** Differentiating the rational rotation gives `(v'_p,v'_q)=2s(−v_q,v_p)`; the depths are constant. Hence differentiating Q gives q'. Each changed unordered pair occurs twice in the ordered action sum, yielding the factor4. A pair's right derivative through max(0,Q) is exactly C. The self-pair depends only on a_i and |v_i| and is unchanged. The B identity then proves its derivative formula. A negative right derivative gives a strict admissible decrease for every sufficiently small positive parameter. ∎

A literal clipping-boundary regression uses `(a,v)=(0,(1,0,0))` and `(1,(1,1,0))`, equal weights1/2. Rotation of the first vector in the0,1 plane has right action derivative4 in one direction,0 in the other. Smooth differentiation through a zero discriminant would give a false result in the clipped direction.

### The corrected Task 071 optimum is not a full position minimum

Take e=39107/50000 and the exact inherited affine weight optimum `w(e)=b0+e b1`. This is **not** the old equal-weight witness. Rotate atom0 in the0,2 plane with t=1/1,000,000. The exact certificate gives

`S'(0+) = −376400929484045113646127261722069470017281871315588634273866319081 / 11761937972316059462728546468381456787786718767556544120000000000000 < 0`.

Literal exact full pair sums also show the specified finite step decreases S by approximately `1.3784070221×10^−9` and B by twice this. The finite step can cross clipping boundaries, so its decrease is certified by the full rational pair sum, **not** by extrapolating the derivative. The negative derivative separately proves local nonminimality. All exact weights, initial/final actions, rational changes and rotation data are in `evidence/task072/sphere-position-descent.json`, with a native TSV regression fixture.

The extension is stronger than a single parameter example: `angular-family-descent.json` gives the exact quadratic angular derivative in e. Its maximum on the entire inherited positive-weight interval e∈[391/500,783/1000] is strictly negative (approximately−0.03199016). Endpoint/vertex rational checks certify this maximum. Thus **every** fixed-support weight optimum in that stated interval fails full-position stationarity, including the old transition crossing. No nonnegative multiplier η for the boundedness cap can repair the descent: the derivative of S+ηB along it is (1+2η)S'<0, while all equality moments stay fixed.

This does not contradict Task071's global **fixed-support weight** theorem. It proves that allowing support positions changes its conclusion. It applies to both CFS paths only because the scalar base action has no internal-algebra argument; it does not solve either coupled CFS matter vacuum.

### Theorem 074.2 — improved transition upper bound

Keep this rotated support fixed and retain the inherited affine weights as a trial family. Re-evaluate all100 rational kernels. Its action is again an exactly certified quadratic `S_rot(e)=A0+A1 e+A2 e²`, with positive weights on the same e interval. The lower root `S_rot(e*)=1/6` is isolated by rational endpoints with width below10^−40. The derivative is strictly negative near that root. Therefore approaching from above gives S<1/6 and

`C_transition ≤ 1/3+4[d_cube+(d_shell−d_cube)e*]²`

`≈ 1.5774902126335992`.

The certificate's upper endpoint is strictly below the old certificate's **lower** cap endpoint, proving genuine improvement without decimal rounding. The lower transition bound **7/12 is unchanged**. This is a trial-family upper bound, not a global transition solution, stationary support, global minimum or physical vacuum. We did not reoptimise weights on the rotated support or infer optimality of t.

**Native implementation:** `FiniteCausalFermionSystem.hermitianSphereRotate/hermitianSphereRotationJets`, existing CFS builder and both facades. Rotation uses existing custom-member binary dispatch; jets use the existing unary cross-carrier transfer. **Verification:** six new JUnit tests, independent Fraction pair sums/derivative/root brackets and exact moment checks. **Grade:** P4 general variation/upper-bound proof; P5 finite native nonminimum witness and exact rotation/jet cases; P4 independently certified cap polynomial (no native root optimiser claimed).

## 5. Task 075 — foundation-dependent sign-lift data cannot be inferred from a graph label

### Conditional sign-lift theorem

Suppose orthogonal transport on the edges of a connected finite graph has already been supplied and admits lifts to a chosen Spin cover. Each edge lift differs by a central ± sign. Vertex ± gauge transformations act by coboundaries. Without2-cell constraints, the inequivalent sign choices form `H¹(graph;Z2)` and number `2^(E−V+1)`. With specified consistent flat face constraints, the choices, if nonempty, instead form a torsor for `H¹(complex;Z2)`.

**Proof.** Choose a spanning tree. Vertex signs fix all tree-edge signs, leaving one independent sign per non-tree edge. Face constraints impose exactly the mod2 cellular coboundary equations; quotienting vertex changes is precisely first cohomology. If a compatible lift exists, ratios of two such lifts are sign cocycles, proving the torsor assertion. ∎

This does **not** reconstruct a metric, tetrad, orthogonal transport, Lorentzian spinor module, Spin-lift existence, a Dirac operator or its endpoint domain. Even zero first cohomology selects at most a gauge class of signs **relative to those supplied structures**.

Separate finite checks:

- **CDT:** the native open2×2 strip consists of triangles(0,1,2),(1,2,3). Its1-skeleton has two independent sign cycles, but imposing both triangular face constraints gives b1=0. This follows from the actual open-strip construction, not an assumed periodic cylinder.
- **CST:** the four-element diamond Hasse graph has b1=1. Its full order complex includes the long relation0<3 and the two3-chains, producing b1=0. A Hasse connection and an order-complex connection are different constructions; no CDT foliation is imported.
- **CFS:** a three-point pair graph has b1=1, whereas an additional filled triangle would give b1=0. Pair data alone has not specified that filling or a physical spin connection. This example is a contract/ambiguity demonstration, not a selected CFS minimiser or asserted reconstruction.

All ranks are independently calculated over F2, not with rational rank (which would miss characteristic-two issues). The statements apply equally to each algebra fibre after specifying it, without identifying the foundation geometries. **Grade:** P4 conditional theorem; exact independent finite checks. Existing chain/homology architecture suffices; no new standalone spin engine or physical transport operation is introduced.

## 6. Task 076 — what layer maps really preserve

### 076.1 Isometric encoding, first order and spectral leakage

Let V:H_b→H_f be an isometry, P=VV†, and let V intertwine both represented left and opposite *-algebra actions. Their ranges then reduce P. For `D_b=V†D_fV`,

`[[D_b,L_b(a)],R_b(b)] = V† [[D_f,L_f(a)],R_f(b)] V`.

Thus exact first order descends. Self-adjointness descends; real/graded compatibility descends if V also intertwines the specified J and Γ. These are additional maps, not consequences of gauge covariance alone.

**Proof.** The intertwining relations and their adjoints move each algebra action through V and V† in the four double-commutator terms. The cross terms match because P commutes with both *-algebra actions. The self-adjoint/real/graded assertions follow by taking adjoints or using the additional intertwiners. ∎

Even so, an isometry and gauge covariance do **not** preserve spectral action or products involving D. For self-adjoint D,

`V†D²V − (V†DV)² = V†D(1−P)DV ≥ 0`.

Equality holds exactly when D preserves im V, since the right side is `[(1−P)DV]†[(1−P)DV]`. A literal2×2 example is D=[[0,1],[1,0]], V=(1,0)^T: compressed D=0 but compressed D²=1. Gauge covariance is satisfied for the scalar gauge representation, so covariance alone cannot remove this counterexample. A nontrivial rational isometry V=(3/5,4/5)^T also satisfies the exact leakage identity.

This supplies a genuine missing-invariant criterion for TN/HaPPY/other encodings and spectral/effective-action substitutions. It constructs neither a HaPPY code nor GFT/EPRL boundary amplitudes. **Grade:** P4 theorem, independent exact matrix counterexamples; derived using existing matrix operations, no new native encoding implementation claimed.

### 076.2 Local RG map versus global equivalence

For β1(x)=−x and β2(y)=−y+y², `Φ(x)=x/(1+x)` obeys

`β2(Φ(x))=Φ'(x)β1(x)`

on a domain avoiding x=−1. It gives a local equivalence near0 with identical linear exponent−1. But β1 has one real fixed point and β2 has two, so no global diffeomorphic trajectory conjugacy of the whole real line exists. A diffeomorphism with nonvanishing scale derivative must map fixed points bijectively, proving the obstruction. This is an exact test case for TGFT-RG/AS/Bahr–Steinhaus claims, not evidence that those physical flows have these beta functions. Observable-product preservation and regulator data are still separate obligations. **Grade:** P4 conditional obstruction, exact rational controls.

### 076.3 Probability bounds without independence

For M integer cells with event marginals p_i, union bounds give

`max(0,1−Σ_i p_i) ≤ P_none ≤ 1−max_i p_i`.

For equal p these reduce to `max(0,1−Mp)≤P_none≤1−p`. Perfect correlation at p=1/2 attains the upper bound for every M≥2, while two complementary events attain the lower bound. Neither equals `(1−p)^M`. The lower inequality is the union bound; the upper follows because no events implies not event i for every i. These algebraic statements need no Poisson model and do not justify a noninteger count. Quantum projectors require a specified state and measurement algebra; probabilities and a Born rule do not follow from coherence volume. **Grade:** P4 theorem, exact finite controls. No cosmological probability law is derived.

## 7. Task 077 — an explicit conditional shape equation, with the correct bulk Weyl term

### Assumptions

Let Ω⊂R^k have a smooth closed orientable boundary Σ, outward unit normal n, second fundamental form A_ab with H=div_Σ n, and prescribed smooth ambient scalar fields W,ρ and symmetric tensor T. The ambient metric and fields are **held fixed**. Use

`F = σ Area(Σ) − λ Vol(Ω) + α_W ∫_Ω W + α_K ∫_Σ |A|² + α_T ∫_Σ T(n,n) + α_R ∫_Σ ρ`.

This is a controlled fixed-background problem. In the canonical full functional W is a curvature quantity; varying the metric or making W depend on the shape adds terms not computed here. A nonzero W in a flat control is a prescribed scalar stand-in, not a nonzero Euclidean Weyl tensor.

### Theorem 077.1 — normal Euler–Lagrange density

For normal variation δX=f n and fixed topology,

`δF = ∫_Σ f E dA`,

where, with `P=I−n⊗n` and `q=P T n`,

`E = σH−λ + α_W W`

`  + α_K[−2Δ_Σ H −2 tr(A³)+H|A|²]`

`  + α_T[(∂_n T)(n,n)+H T(n,n)+2 div_Σ q]`

`  + α_R[∂_n ρ+Hρ]`.

Stationarity under arbitrary normal variations is E=0. Under an externally fixed volume, λ is its Lagrange multiplier.

**Proof.** The standard variations with this outward-positive convention are δdA=Hf dA, δVol=∫f, δn=−∇_Σf, and `δ|A|²=−2A^ab∇_a∇_b f−2 f tr(A³)`. Integrating the Hessian term twice on the closed surface and using the Euclidean Codazzi identity gives `−2Δ_Σ H`; the area variation supplies H|A|². The volume transport theorem gives δ∫_Ω W=∫_Σ Wf, **not** `(∂_nW+HW)f`, which would belong to a boundary integral. For the tidal term, differentiation gives `(∂_nT)(n,n)f−2q·∇_Σf+H T(n,n)f`; integrating the gradient term once gives +2div_Σq. The residue term is the boundary scalar transport formula. Adding terms proves the result. ∎

For a sphere of dimension m=k−1 and radius R, the curvature contribution is `m(m−2)/R³`. It vanishes for m=2 but not in general dimension. Independent rational sphere-scaling derivatives confirm this for m=1,…,6 and several radii. Replacing the general expression by the2-surface Willmore expression in arbitrary dimension would be wrong.

**Limits/counterexamples:** E=0 is only stationarity, not δ²F>0 or a fold-axis selection rule. Constant isotropic coefficients make all rotated spheres equivalent; hence no preferred oriented axis follows. Ambient metric variation, non-Euclidean curvature terms, corners, free boundaries, occupancy fields, χ-dependent coefficients, spinor boundary conditions and physical parity matching remain open. No full variational solver or native new field carrier is claimed. **Grade:** P4 conditional derivation with complete first-variation proof; finite independent exact spherical controls, not P5 for the full functional.

## 8. New native operations, source changes and failed approaches

Five additive registrations in the existing CCDRFinitePath owner:

1. `semisimple-bimodule-gauge-certificate` — same-carrier unary.
2. `semisimple-bimodule-first-order-projection` — same-input-carrier binary custom result.
3. `semisimple-bimodule-first-order-certificate` — same-input-carrier binary custom result.
4. `cfs-hermitian-sphere-rotate` — binary custom member, measure×vector→measure.
5. `cfs-hermitian-sphere-rotation-jets` — unary measure→matrix transfer.

Changed production files:

- `groupimp/src/main/java/mathematics/numbers/FiniteDiracSpectralAction.java`
- `groupimp/src/main/java/mathematics/numbers/FiniteCausalFermionSystem.java`
- `groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java`
- `groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java`
- `groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java`

Added native tests: `SemisimpleBimoduleFirstOrderExactTest` (**14**) and `CFSSpherePositionExactTest` (**6**). Added exact native fixture `groupimp/src/test/resources/mathematics/task072-optimal-support.tsv`. Added independent checker `tools/test_task072_independent.py` (**14** tests). Catalogue resource and synchroniser, generated coverage/catalogue documents, current pointers/status/ledger, reports/graphs and evidence are also updated; the byte-hashed changed-file list is exhaustive.

No second carrier system, generic graph/cluster framework, operation engine, rational arithmetic or matrix library was added. The native algorithms operate through Algebra→ConcreteAlgebra→MathTool→typed flows.

A defensive coordinate-index bound and overflow regression were added after reviewing malformed descriptors; the first full extension attempt was interrupted and a fresh clean verify started on the corrected frozen source. The interrupted attempt is not counted as verification.

Development failures are retained as evidence: the first expanded focused compile failed because the two facades lacked a RationalVector import; the imports were added and the focused build passed. The first isolated Maven version query lacked JAVA_HOME and was corrected. A draft use of a private matrix-copy method was corrected before verification. No test was removed or weakened. The rejected mathematical approaches are treating the minimal two-factor gauge image as the SM, expecting reverse-edge opposite grading to admit a mass, treating a fixed-support CFS weight minimum as position stationary, and treating an isometry as a spectral-action equivalence.

## 9. Six paths, every layer and nine resolution directions

See `TASK072_PATHS_LAYERS_AND_GAPS.md` for the independently tracked six paths and complete substitution/direction matrices. In particular:

- DA/O has no newly selected proper algebra; the native octonion product and earlier stabilizer/module results remain unchanged. The new semisimple theorem is available only after a justified associative represented algebra/module is supplied.
- Two-Tier remains the native nonassociative128-rational-dimensional crossed product. Proper represented subalgebras of its multiplication envelope are now investigated constructively rather than abandoned, but none is selected as physical.
- CDT, CST and CFS transport reconstructions are separately open; Task075 demonstrates why choosing a graph or a filling changes lift data.
- Only the two CFS scalar base functionals share the native position-descent/cap result directly. No physical vacuum, coupled matter action or continuum transfer follows.
- Nine directions are individually reported; no unconstructed amplitude, RG, code, dark sector, stochastic law or continuum object is marked compatible merely from equations.

## 10. Dependency chain and next independent work

`native products → [OPEN selection of proper represented A,H,J,Γ] → first-order classification → allowed Dirac edges/scalar reps → [OPEN selected chiral gauge spectrum/Y/anomalies]`.

`CFS pair kernel → inherited exact weight family → radius-preserving positions → strict nonminimum witness → improved cap trial family`, not a vacuum.

`CDT cochains / CST order complex / CFS pair data → [OPEN metric + actual connection + face/domain choice] → sign-lift classification → [OPEN physical spinor/γ5 intertwiner]`.

Highest-value continuation tasks:

1. Select a proper represented *-algebra/module from actual native invariants, not from the required SM labels; test real forms and multiplicity symmetries against the new classification.
2. Build actual scalar/Yukawa edges and test their simultaneous gauge/chirality/anomaly content, with antiparticle bookkeeping explicit.
3. Derive each foundation's metric/orthogonal transport, face relations, Spin lift, Dirac domain and endpoint data independently.
4. Continue full-variable and off-support CFS KKT from the rotated support; optimise weights/positions only with exact follow-up certificates, and seek stronger lower bounds.
5. Supply actual layer kernels and encoding/RG maps; test leakage, observable products and regulator/domain dependence, not only matched dimensions or exponents.
6. Complete the coupled, nonflat shape problem and spinor boundary conditions before asserting a geometric axis or chirality selection.

## 11. Completed verification

Exact execution counts, timings, exit statuses, current remote identity and manifest stability are recorded in `evidence/task072/verification-summary.json`. Historical source identity, focused attempts, untouched baseline and final clean execution are separate. Read the completed summary rather than inferring a full-build success from the successful focused run.

Required commands:

```
mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
python3 -m unittest discover -s tools -p 'test_*.py'
python3 tools/generate_reference_fixtures.py --check
python3 tools/sync_native_catalog.py --check
python3 tools/coverage.py --check
python3 docs/audit/evidence/task061/check_continuation.py
git diff --check
```

The all-tests Maven command executes inherited diagnostic classes, including historical supplied-physical-data controls. Their presence in the regression log is not new empirical validation; no telescope or collider data were acquired or analysed here.

### Actual completed outcomes

| Verification | Actual result |
|---|---|
| Untouched input clean Maven verify | **1424 tests /180 suites**,0 failures/errors/skips;24:15 min; finished2026-12-07T21:01:33Z |
| Final corrected-source clean Maven verify | **1444 tests /182 suites**,0 failures/errors/skips;20:39 min; finished2026-12-07T21:13:14Z |
| Independent Python discovery | **114 tests**, all passed;138.781 seconds on the final frozen tools source |
| Additional left-unimodularity checker | PASS, literal certificate plus180 rational phase controls |
| Independent reference fixtures |104 verified |
| Native catalogue / coverage |2105 operations/83 builders;2595 concepts/112 domains/9 extensions; both checks passed |
| Historical continuation checker |PASS, including244 global-kernel congruence controls |
| git diff --check |PASS |
| Frozen source stability |597 Java/POM/resource files and16 tools files, **zero mismatches** after verification |

Starting and ending committed HEAD and final remote branch HEAD are all **161e5ad16011d16ab40b9dffc04d67ebaa085b78**. New work remains uncommitted. No source changed after the final verification. Subsequent edits are audit prose/status/evidence packaging only.
