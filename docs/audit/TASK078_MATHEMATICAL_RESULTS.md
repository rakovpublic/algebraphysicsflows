# CCDR continuation: Tasks 078–083

## Executive finding

**The Standard Model has not been derived from CCDR.** This session develops a conditional minimal chiral-quiver result without starting from a fermion charge table, then identifies the spectral-duality obstruction of its minimal real double. Separately it proves existence of an action minimiser in the full measure domain of the specified finite-Hilbert-space, spin-dimension-one CFS problem. Neither result selects a native CCDR internal algebra, physical chirality, a coupled CFS vacuum or a continuum theory.

The local asynchronous trigger χ→1 is retained. Oscillating crystallisation, empirical likelihoods, observational fitting, commits and remote writes are excluded.

Final execution outcomes, source hashes and the exhaustive changed-file list are supplied separately in `VERIFICATION_SUMMARY.json`, `CHANGED_FILES.md` and the repository's `docs/audit/evidence/task078/`. These distinguish the untouched baseline, focused development runs, interrupted attempts and final frozen-source verification.

## 1. Actual input, canonical sources and historical reconciliation

Input branch: `ccdr-derivation-audit`. Actual input HEAD: `a38c4eccb8737fee926cfa35051178ffa622fa5d`, parent `161e5ad16011d16ab40b9dffc04d67ebaa085b78`. Commit timestamp: 2026-12-07T23:21:39+02:00. The supplied b2709ed checkpoint is an ancestor, not current HEAD. An isolated clean clone is used; no previous uncommitted patch is applied.

All **614** entries of the Task072 tested-source manifest match this committed input; none is missing. The parent-to-input commit includes the five Task072 native operations, their production owners/builders/facades, two Java suites, independent checks and evidence. Historical reports still describe their then-uncommitted work relative to 161e5ad. Their source is now committed by the repository owner in a38c4ecc; that metadata is historical, not a reason to reconstruct an old tree or claim the current work committed. The old 1,424 test count predates the live Task072 additions; the relevant historical final count is 1,444, subject to fresh reproduction.

Canonical inputs were read directly from their DOCX XML, not substituted with README summaries:

- `uploads/CCDR_v7_10_EN.docx`: SHA256 `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`.
- `uploads/Synthesis_v3_9_EN.docx`: SHA256 `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`.

The operative unresolved requirements include Synthesis §21.5's unselected finite algebra; §21.9's terminal direction, two endpoint domains, parity and quaternionic-action identification; CCDR §§3.6–3.7's constrained shape functional, occupancy/extent hypothesis OP19 and orientation OP20. The detailed geometric functional has a **volume** Weyl term. The orbital parity assignment remains an assumption until actual foundation transport and both endpoint conditions are constructed. A closed fibre and an orbifold interval are not interchangeable. The sign of monotone dimensional change does not alone define a spatial orientation.

The acronym DES is not assigned a new dark-sector meaning here. In the pinned Synthesis text its literal appearances concern survey data, not a defined extra dark-matter-channel algebra. An additional channel requires its exact authoritative definition; inventing one would violate the directive. Optional DCN(k>4), AQN and Dark-Cone remain separately scoped, not inserted to repair anomalies.

Temurin Java17.0.21.1+2 and Maven3.9.11 are executable in the existing `/tmp/ccdr-java-toolchain/` provisioned toolchain. They are not on the default PATH; Maven requires JAVA_HOME. Compilation remains source/target1.8. SymPy is absent; independent checks use Python's exact Fraction arithmetic instead of installing or replacing the Java engine.

## 2. Task078 — chiral anomalies of supplied complex semisimple bimodules

### 2.1 Definitions and explicit assumptions

Supply, rather than derive from CCDR,

`A = ⊕_i M_(n_i)(C)`, `H = ⊕_(i,j) C^(n_i) ⊗ (C^(n_j))* ⊗ C^(m_ij)`.

Choose an algebra-compatible grading Γ, diagonalised on each multiplicity space. Let `m^+_ij,m^-_ij` be its ± multiplicities, `g_ij=m^+_ij−m^-_ij`, and `k_ij=g_ij−g_ji` for i<j. The canonical lift is `X_ij ↦ u_i X_ij u_j†`. Its central infinitesimal potentials c act by `c_i−c_j`.

Here Γ is **supplied signed Weyl bookkeeping**, not a foundation-derived physical γ5. For physical anomaly interpretation the independent Weyl sector must be specified; spectral J partners cannot be silently recounted as independent same-handed particles.

The gravitational and cubic central anomaly polynomials, with one common normalisation omitted, are

`G(c)=Σ_(i<j) n_i n_j k_ij(c_i−c_j)`,

`P(c)=Σ_(i<j) n_i n_j k_ij(c_i−c_j)^3`.

For an SU(n_i), the cubic nonabelian anomaly (n_i≥3) is `Σ_j n_j(g_ij−g_ji)`. With fundamental Dynkin index1/2, twice its SU(n_i)^2–U(1) coefficient is

`M_i(c)=Σ_(j≠i) n_j(g_ij−g_ji)(c_i−c_j)`.

At n_i=2 the Witten parity is `Σ_(j≠i) n_j(m_ij+m_ji) mod2`, counting both chirality signs positively; signed multiplicities give the same parity. A diagonal H_ii has adjoint+singlet content, zero central charge and no cubic anomaly; its SU(2) index is even. Mixed anomalies involving one traceless generator from each of two different SU factors vanish by factorised traces. These formulas therefore cover the local gauge anomalies of these bifundamentals and the SU(2) doublet global parity, not arbitrary representations or arbitrary global quotients.

**Proof.** On H_ij, the central action is scalar and its dimension is n_i n_j. A fundamental has cubic index+1, its conjugate−1, and both have quadratic index1/2. Multiplicity under the other factor is n_j. Summing signed traces gives the displayed equations. SU(2) antifundamentals are equivalent to fundamentals and opposite chiralities have equal parity mod2. Diagonal blocks are the conjugation representation and give the stated exceptions. ∎

### 2.2 Full-central anomaly no-go

**Theorem078.1.** If the cubic anomaly vanishes on the entire canonical central Lie algebra modulo its common component phases, then `k_ij=0` for every pair of distinct factors. Conversely this condition makes the full central cubic and gravitational anomalies vanish. Thus a fully gauged canonical centre cannot carry a net complex chiral bifundamental on any edge.

**Proof.** P is invariant under a common additive shift of c on each connected component, so vanishing on the quotient is equivalent to vanishing as a polynomial in all vertex potentials. The coefficient of `c_i² c_j` is exactly `−3 n_i n_j k_ij`: no other edge can contribute that monomial. Hence every k_ij is zero. The converse follows by substitution. ∎

Scope: this is a theorem about canonical bifundamentals of supplied full complex factors and the full centre. It does not exclude a selected proper central subspace, a quaternionic real form, noncanonical lifts, other representations or anomaly inflow. Self-conjugate diagonal matter is not prohibited. A zero cubic polynomial obtained by doubling a representation with **opposite Γ and conjugate charges** is not cancellation: `(+q)^3−(−q)^3=2q³`.

### 2.3 Three-factor obstruction, even after restricting to one central generator

**Theorem078.2.** Take `A=M3(C)⊕M2(C)⊕C` with canonical bifundamentals and full independent SU(3) and SU(2). Suppose a net chiral coloured weak bifundamental is present (`x=k_01≠0`). Cancellation of SU(3)^3, SU(3)^2U(1) and SU(2)^2U(1) forces `c_0=c_1=c_2`. No nontrivial central hypercharge then acts on this module.

**Proof.** Write `y=k_02`, `z=k_12`. SU(3)^3 gives `2x+y=0`. Its mixed coefficient is `2x(c_0−c_1)+y(c_0−c_2)=2x(c_2−c_1)`, so c_1=c_2. The weak mixed coefficient is `3x(c_0−c_1)+z(c_1−c_2)`, so c_0=c_1. Loops and multiplicity copies do not change these equations. ∎

Anomaly cancellation therefore strengthens Task073's conditional scalar-endpoint bound: **one** scalar character is insufficient for a charged net coloured weak bifundamental in this all-complex canonical class. At least two distinct scalar characters are needed, or a hypothesis must change. This is not a no-go for quaternionic SM constructions.

### 2.4 Conditional minimal four-factor quivers, derived without a supplied charge table

Now supply `A=M3(C)⊕M2(C)⊕C⊕C`. Restrict to canonical bifundamentals, require a nonzero net coloured weak bifundamental with nonzero central charge, cancel the preceding local/global anomalies and minimise the dimension of the independent Weyl module. Vectorlike pairs and diagonal loops cannot improve a minimum and may be removed for this minimisation. No generation count or native algebra-selection criterion is claimed.

**Theorem078.3.** The minimum is **15 complex Weyl components**. With labelled scalar vertices there are four signed edge graphs at the minimum, related by scalar interchange and the possible orientation of the colourless weak edge. All give the same gauge representation/charge ratios, up to conjugacy and normalisation. One representative has oriented edges

`0→1, 2→0, 3→0, 1→2, 2→3`,

one copy each. Anomaly constraints determine its nontrivial central line modulo common phase uniquely:

`(c_0,c_1,c_2,c_3) = λ(0,1,−2,4) + t(1,1,1,1)`.

This yields the ordered edge charges `λ(−1,−2,4,3,−6)` on dimensions `(6,3,3,2,1)`. Rescaling by−1/6 gives the familiar one-generation charge ratios (the two colour singlet endpoints can be interchanged). This is a **conditional reconstruction from a supplied algebra and minimality/anomaly hypotheses**, not CCDR selection of that algebra, module or chirality.

**Lower-bound proof.** A net coloured weak edge costs at least6. SU(3)^3 requires two oppositely oriented colour–scalar fundamental copies, costing at least6 more; another coloured weak edge cannot lower this cost. At dimensions≤15 the net coloured weak multiplicity is1. Witten parity requires an odd additional colourless weak doublet, costing at least2. Thus dimension≥14. If the two colour–scalar copies use the same character, Theorem078.2 makes the coloured weak charge zero, even if an unused scalar vertex is retained. Therefore they use different scalar vertices. At dimension14 there is exactly one colourless weak doublet. Put c_0=0 and set t=c_1≠0. The colour mixed equation gives `c_2+c_3=2t`; the weak mixed equation fixes its doublet charge to3t, hence the two scalar potentials are−2t and4t in an order fixed by that edge's orientation. The gravitational anomaly of these14 components is6t≠0. Neutral loops cannot cancel it. At least one further scalar component is required: dimension≥15.

**Attainment and classification.** A scalar–scalar edge has charge±6t; the unique cancelling orientation has charge−6t. The two scalar choices and the two weak-edge orientations give exactly four labelled graphs. The representative above gives

`G=6(−t)+3(−2t)+3(4t)+2(3t)+(−6t)=0`,

`P=6(−t)^3+3(−2t)^3+3(4t)^3+2(3t)^3+(−6t)^3=0`.

The colour cubic cancels as2−1−1=0; mixed equations were imposed; weak parity is3+1=0 mod2. The two independent mixed linear equations have a2-dimensional kernel consisting of common phase plus the stated line; gravity is then dependent and the cubic vanishes identically on that line. This proves uniqueness of the effective central direction. Exact signed-graph enumeration independently checks the lower bound and all four labelled minima. ∎

**Important negative control.** A search that does not require the coloured weak edge to have nonzero charge falsely accepts14-dimensional examples whose only free potential sits on an unused scalar vertex. Those charge directions act trivially on the proposed charged sector. They are preserved as a rejected approach, not promoted as solutions.

### 2.5 Global group of the conditional15-component representation

Use integer edge charges above and the covering SU(3)×SU(2)×U(1), with z∈U(1). A kernel element is central. The singlet forces z^6=1. The two anticolour edges then give `A=z^(−2)I3`; the weak edge gives `B=z^3 I2`, and the coloured weak edge imposes no further condition. Thus the kernel is exactly μ6 and the faithful image is

`[SU(3)×SU(2)×U(1)]/Z6`.

**Proof of no hidden noncentral kernel.** Action on every colour and weak fundamental matrix coefficient forces their unitary matrices to be scalar; the scalar equations just solved are necessary and sufficient. The graph representation itself, not a remembered quotient, fixes the six-element kernel. ∎

The integer charge scale is a convention on this covering, not a derived gauge coupling. No extra fractional/line sectors are selected by CCDR. Generation replication preserves anomalies and does not choose the number three.

## 3. Task079 — graded first-order classification and the new candidate's spectral obstruction

### 3.1 Complete odd first-order projection

Let E_L,E_R and Π=E_L+E_R−E_LE_R be Task072's exact expectations/projection. A grading Γ in the joint commutant commutes with both expectations. Therefore

`Π_odd(D) = (Π(D)−ΓΠ(D)Γ)/2`

is the orthogonal projection onto **all** odd first-order operators, not a selected Dirac operator. Define

`l_i^±=Σ_j n_j m_ij^±`, `r_j^±=Σ_i n_i m_ij^±`.

Their complex dimension is

`2[Σ_i l_i^+ l_i^- + Σ_j r_j^+ r_j^- − Σ_ij m_ij^+ m_ij^-]`.

**Proof.** The odd part of each commutant consists of maps between its± multiplicity spaces and the reverse maps, of dimension twice the product. The odd part of the joint commutant is their intersection. Apply the dimension-of-a-sum formula, since the two expectations commute with grading. Orthogonality and idempotence follow from commuting orthogonal projections. ∎

Self-adjointness is preserved by this projection. An adjoint-exchange J with JΓ=−ΓJ can be chosen exactly when `m_ij^+=m_ji^-`, including balanced± multiplicities on loops. The native certificate checks this multiplicity criterion, not a physical foundation reconstruction or every KO-sign.

### 3.2 Minimal-projection intersection form

For one rank-one minimal projection p_i in each complex matrix factor, the finite intersection matrix is

`Q_ij = Tr_H Γ L(p_i)R(p_j) = m_ij^+−m_ij^-`.

This is **not** the n_i n_j-weighted trace of the central identity projection. Under the preceding KO6-type real closure Q is antisymmetric. An odd number of such factors therefore forces detQ=0: `detQ=det(−Q)=−detQ`. With four factors the determinant is the square of the Pfaffian

`Pf(Q)=Q01 Q23−Q02 Q13+Q03 Q12`.

**Theorem079.1.** The canonical J double of each minimal15-component graph has dimension30 and intersection rank2, not4. Hence it fails finite Poincaré nondegeneracy in this supplied complex, KO6-type setting.

**Proof.** Put the chosen15-component oriented graph in Γ=+ and its reverse in Γ=−. For the representative, the six upper entries of Q are `(1,−1,−1,1,0,1)`. Its Pfaffian is1−1=0, while a2×2 minor has determinant1. Thus rank2. The other three minimal graphs have Pfaffian0 by the same calculation or labelled scalar exchange/orientation cases. Multiplying generations scales Q without repairing rank. Adding balanced neutral diagonal J pairs changes no Q entry. ∎

This preserves the useful anomaly-free representation as a conditional gauge candidate, while **rejecting its minimal all-complex real spectral double as a full nondegenerate finite spectral triple**. A real/quaternionic algebra, extra nonneutral edges, changed spectral axioms, nonminimal content or a justified generalised spectral framework lies outside this no-go. No candidate is called the completed SM.

**Corollary079.2 (full-centre versus nondegenerate complex KO6 data).** In the same canonical all-complex setting, opposite-J closure makes Q antisymmetric. Theorem078.1 applied to the entire graded module forces `Q_ij−Q_ji=0` off diagonal if its full central cubic anomaly vanishes. Hence Q=0, including its diagonal. A nonempty finite spectral model with these hypotheses cannot simultaneously have full-centre anomaly cancellation and a nondegenerate minimal-projection intersection. A restricted centre, real/quaternionic form, another lift or another spectral axiom is required. This is a scoped consequence, not a universal spectral-triple or CCDR no-go.

For the representative30-component double, the entire odd first-order space has complex dimension72. Nonzero colour-spectator links exist from H01 to H02 and H03. They carry weak-doublet central charges of opposite sign; their coefficients are independent in the full complex first-order space. Thus admitting quark-type links does not identify one scalar doublet with the conjugate of the other, select Yukawa matrices or derive a Higgs potential. A real-form/one-form selection argument remains necessary.

### 3.3 A concrete real/quaternionic restriction does not automatically repair the candidate

A mathematically explicit next probe is the real *-subalgebra of supplied A4 consisting of

`(A,B,z,bar z)`, with `A∈M3(C)` and `B=[[α,β],[−barβ,barα]]∈H⊂M2(C)`.

It is a proper **real** *-subalgebra isomorphic to `M3(C)⊕H⊕C`, not a complex subalgebra or a global antilinear real form of A4. Its multiplication and adjoint close by the displayed quaternion matrix representation. This construction is a conditional represented embedding, not native CCDR selection or an identification of the octonion product with matrices.

On its unitary Lie algebra put central potentials `(c0,c1,c2,c3)=(a,0,b,−b)`. For the representative minimal graph, the weak mixed anomaly is `3a−b`, gravity is zero and the cubic central anomaly is `6b²(b−3a)`. Thus anomaly cancellation selects b=3a, recovering the earlier line within this real restriction.

**Theorem079.3 (a failed unimodular repair).** Imposing determinant one on the full left representation of the minimal30-component real double instead gives infinitesimally `12a+2b=0`. Together with `3a−b=0` it forces a=b=0. Thus this proposed real/quaternionic restriction **plus full-left unimodularity** removes the desired continuous hypercharge instead of selecting it.

**Proof.** The left multiplicities of the30-component double are `(4,4,6,4)`. The left determinant character is `(det A)^4(det B)^4 z^6(bar z)^4=(det A)^4 z²`, since detB=1. Its central differential is12a+2b. The anomaly condition gives b=3a, leaving18a=0. The determinant condition may leave disconnected finite remnants; the theorem concerns its continuous Lie algebra and does not equate those remnants with a continuous U(1). ∎

The conclusion holds for all four labelled minimum graphs under the corresponding restriction: changing the weak-edge orientation gives b=±3a, whereas its scalar endpoint fixes the full-left determinant differential12a±2b. The residual coefficient is6a or18a, never identically zero. The full **gauge-lift** determinant remains automatic under J doubling and is a different character; it cannot be substituted for this full-left determinant. In contrast to the all-complex full-unitary case, this real restriction has no continuous common kernel phase with which to absorb the left character.

This is useful negative progress: restricting to the familiar real algebra by hand is neither its derivation nor a guaranteed spectral repair. The minimal-projection rank obstruction and independent allowed scalar maps still require separate treatment. A different module, lift, chiral determinant convention, real structure, nonminimal spectral completion or justified weakened axiom remains outside this no-go. The formulas are analytically proved and independently exact-checked in `evidence/task078/real-restriction-unimodularity.json`; no new native real-form-selection operation is claimed. An implementation should reuse the existing quaternion/complex matrix embeddings, the078 coefficient operation and determinant-character arithmetic, not another carrier or registry.

## 4. Task080 — foundation/chiral projection must preserve anomalies, not only spectra

**Theorem080.1 (anomaly trace splitting).** Let V be a finite-dimensional isometry intertwining a compact gauge representation and grading, with P=VV†. Then P commutes with the gauge generators and Γ. For any polynomial anomaly trace, e.g.

`Tr_H Γ T_a{T_b,T_c}`,

it equals the same trace on the encoded module plus the trace on `(1−P)H`. Consequently an anomaly-free parent produces an anomaly-free encoded module **if and only if** the discarded complement has zero corresponding anomaly. Isometry, gauge covariance, first order and even exact D-invariant spectral compression do not alone imply this.

**Proof.** All operators in the trace are block-diagonal under P⊕(1−P); the trace is additive, and V identifies the P block with the encoded representation. ∎

**Exact counterexample.** Take Γ=I, U(1) generator diag(1,−1), D=0, V=(1,0)^T. The parent cubic and gravitational traces vanish; the encoded traces both equal1. All isometry, gauge/grade intertwining and zero-leakage spectral identities hold exactly. This does not prohibit anomaly inflow or topological boundary terms; those must be constructed rather than silently assumed absent.

### Independent foundation obligations

- **CDT–DA/O and CDT–Two-Tier:** start with the actual causal triangulation and its spin/frame refinement. A cochain-to-spinor map must supply Γ and transport, then its endpoint projection must satisfy the anomaly-complement criterion. A cochain parity is not already Weyl chirality.
- **CST–DA/O and CST–Two-Tier:** the Hasse/order-complex distinction remains. The order-derived spinor/domain construction and causal transport must be built independently; no CDT time foliation is imported. An order-theoretic boundary inclusion does not establish anomaly preservation.
- **CFS–DA/O and CFS–Two-Tier:** a measure-derived spin connection, regularisation and physical chiral projector remain missing. Existence in Task081 below does not supply Γ or a gauge module, and so does not bypass the anomaly test.

### 4.1 Three separate finite foundation candidates and their exact limitations

**CDT.** The actual native open strip from layers(2,2) has triangle sets{0,1,2} and{1,2,3}. Choose increasing oriented edges(01,02,12,13,23). Its coboundary d0 is the5×4 edge incidence; d1 has rows `(1,−1,1,0,0)` and `(0,0,1,−1,1)`. Then d1d0=0, rank d0=3 and rank d1=2. On degree0⊕1⊕2 cochains, D=d+d† is11-dimensional and anticommutes with degree parity; its kernel is1-dimensional, the constant0-cochain, with even-minus-odd index4−5+2=1. **Proof:** D² is the cochain Laplacian, and `⟨ψ,D²ψ⟩=||dψ||²+||d†ψ||²`; ranks give Betti numbers(1,0,0). This index is an Euler/cochain result, not a Lorentzian Weyl index or physical spin transport. Tensoring an unselected internal module merely repeats its content; it does not choose it. The same CDT calculation couples separately to a supplied DA/O or Two-Tier fibre without identifying their native actions.

**CST.** Independently take the four-element diamond order0<1,0<2,1<3,2<3, including0<3 by transitivity. Its actual order-zeta matrix is upper triangular with rows `(1,1,1,1),(0,1,0,1),(0,0,1,1),(0,0,0,1)`. A proposed symmetrised incidence candidate `D=(ζ−I)+(ζ−I)ᵀ` is not odd under rank parityΓ=diag(1,−1,−1,1): the03 and30 entries of ΓD+DΓ are2, with squared Frobenius defect8. **Proof:** the transitive relation connects two even-rank vertices and all cover relations connect opposite parities. Removing only that transitive relation produces the Hasse-only symmetric candidate with zero grade defect, but changes the construction. Neither is a derived physical CST Dirac operator; importing CDT parity would not cure this distinction. The independent order obstruction applies to either unchanged native fibre.

**CFS.** Fix V=1,T=1/2 and capC=5/4. For0<t≤1 take `ρ_t=(1/2)δ_(tσ1)+(1/2)δ_diag(1,0)`. Literal pair kernels give `S=1/8`, `B=t⁴+1/4≤5/4`, with the trace fixed. The first atom has rank2 for every t>0 but tends to0, whose spin space has rank0. Thus its range projector isI for every t>0 and0 at the limit: it is discontinuous even along a feasible weakly convergent family. Task081 existence therefore does not automatically yield a constant-rank spin bundle or convergent physical spin transport. This is independent of DA/O versus Two-Tier because no internal coupling has been inserted. It does not assert that this family is a minimizing sequence; it refutes continuity from the stated feasibility hypotheses alone.

All three finite constructions and residuals are independently exact-checked in `evidence/task078/foundation-candidate-obstructions.json`. They are P4 finite statements/obstructions using the actual retained finite foundation structures, not P5 claims of newly implemented physical spinor transport. A future implementation should use the existing cochain/order/Pauli owners and typed flows, preserve these negative controls, and supply actual Clifford/frame/domain data.

The theorem constrains TN/HaPPY, GFT/spin-foam boundary truncation, lattice chiral projection, seesaw decoupling and foundation reconstruction whenever the stated finite intertwiners exist. It establishes none of those named physical maps by itself.

## 5. Task081 — full-measure CFS coercivity and existence in fixed H=C², n=1

### 5.1 Domain, not a fixed-support ansatz

Let `F={x=aI+v·σ : a∈R,v∈R³, |v|²≥a²}` including x=0. Let ρ range over **all positive Borel measures** on this closed cone, not only rational atoms or a fixed cardinality. Fix `ρ(F)=V>0`, `∫tr x dρ=T`, and the standard boundedness constraint `B(ρ)≤C<∞`. Assume this feasible class is nonempty. No equality constraint on determinant depth or other second moments is added.

Set u=(a,v)∈R⁴, `d(u)=|v|²−a²≥0`, `z=u·u′` and

`L(u,u′)=2 max(0,z²−d d′)`, `K(u,u′)=4 max(z²,d d′)`.

These are precisely the existing spin-dimension-one action/boundedness kernels; `B=2S+4(∫d dρ)²` when the integrals are finite.

### 5.2 Coercivity theorem

**Theorem081.1.** For every such positive measure of finite B, define `M=∫u uᵀ dρ`. Then

`B ≥ 4 Tr(M²) ≥ [Tr M]² = [∫(a²+|v|²)dρ]²`.

In particular `∫||u||² dρ≤√C` on the feasible class. Uniform tails obey

`ρ(||u||>R)≤√C/R²`,

`∫_(||u||>R) |tr x| dρ≤2√C/R`.

**Proof.** The pair kernel K is at least4(u·u′)² pointwise. On a bounded support truncation, integration gives `B≥4Σ_ab M_ab²=4Tr M²`. The positive semidefinite4×4 matrix M satisfies `(Tr M)²≤4Tr M²` by the eigenvalue Cauchy inequality. Applying these bounds to increasing truncations first proves the second moments finite by monotone convergence, so the same calculation holds for the full measure. Markov's inequality gives the first tail. On ||u||>R, `|tr x|=2|a|≤2||u||≤2||u||²/R`, giving the second. ∎

This coercivity estimate is consistent with, but serves a different purpose from, the inherited sharp trace-dependent B lower bound and the7/12 transition lower bound. It supplies tightness and first-moment continuity, not a sharper transition value.

### 5.3 Full-domain minimiser existence

**Theorem081.2.** In this fixed-H=C², n=1 model, every nonempty feasible class with the preceding standard volume, trace and finite-cap constraints contains a global action minimiser among all positive Borel measures.

**Proof.** Choose a minimizing sequence. Its massV is fixed and Theorem081.1 gives uniform tightness. Prokhorov's theorem gives a weakly convergent subsequence of the normalized probability measures, hence of ρ. The limit has massV and remains supported on the closed cone F. The trace constraint survives weak convergence because the preceding uniform tail estimate permits uniformly approximating its unbounded linear integrand by bounded continuous cutoffs. Weak convergence of fixed-mass finite measures implies weak convergence of their product measures. The kernels K,L are continuous and nonnegative; their integral functionals are lower semicontinuous by Portmanteau (equivalently, bounded continuous truncation and monotone convergence). Thus the limit still has B≤C and its action does not exceed the minimizing liminf. It is feasible and minimizes S. ∎

Feasibility and a finite infimum are nonvacuous: the inherited rank-one construction has `B_min=T⁴/(3V²)`, so for C≥B_min it supplies a feasible finite-action measure. For C<B_min no feasible measure exists by the inherited sharp bound. At C=0,T=0 the zero-operator measure is the control. The existence theorem does not locate a minimiser, prove uniqueness, finite support, support cardinality, noncommutativity, SM matter, internal-algebra selection or any continuum/physical vacuum. It does **not** prove existence for a fixed-depth equality domain, infinite-dimensional H, another spin dimension, or a coupled DA/O/Two-Tier action.

### 5.4 Why fixed-depth equality needs another proof

For n≥2, `ρ_n=(1−1/n²)δ_0+(1/n²)δ_(nσ1)` has volume1, trace0, depth integral1, S=0 and B=4. It converges weakly to δ0, whose depth integral is0. Thus finite boundedness controls the second moment but does not make a **second-moment equality** weakly closed. Adding that equality to Theorem081.2 without a uniform-integrability argument would be wrong.

Native finite certificates compute M, its squared trace, the two nonnegative coercivity residuals and actual B using existing CFS operators and rational arithmetic. Python checks use literal Pauli pair kernels. These verify the finite identities, while the full measure existence proof is analytic P3/P4, not a finite regression masquerading as a continuum theorem. The inherited transition interval remains `[7/12,1.5774902126335992]`; no new numerical optimum is claimed.

## 6. Task082 — layer maps, RG and scalar selection

Task080 supplies an additional mandatory invariant for every finite layer map. Combining it with Task076 gives a precise conditional transfer contract:

1. `V†V=I` and left/opposite action intertwining preserve order zero/one after compression.
2. Real/grade intertwiners preserve the supplied J,Γ relations.
3. `(1−VV†)DV=0` is necessary and sufficient to eliminate spectral-square leakage for self-adjoint D.
4. The discarded complement must have vanishing anomaly tensors, or an explicit compensating inflow/effective term must be retained.
5. None of1–4 selects a gauge algebra or a module.

These conditions compose when nested reducing intertwiners and anomaly-free discarded sectors are supplied: the total discarded representation is the orthogonal direct sum of the two discarded sectors and its anomaly trace is their sum. This proves a genuine finite multistage compatibility theorem, not a physical CDT→GFT→EPRL→TGFT/AS equivalence.

### 6.1 Trace normalisation and one-loop matter contributions, conditionally derived

Use the charge line derived in078 and choose the comparison normalisation `Y=−q/6`. Traces on the independent15-component Weyl module give

`Tr Y² = 6/36 + 3/9 + 3(4/9) + 2/4 + 1 = 10/3`,

`Tr T_2²=(3+1)/2=2`, `Tr T_3²=(2+1+1)/2=2`,

where each fundamental generator has trace square1/2. Thus the trace ratio is `T_Y:T_2:T_3=5/3:1:1`; spectral J doubling multiplies all three by2 and does not change it. **If** a common spectral kinetic coefficient with the stated generator convention is independently established, it implies `g_3²=g_2²=(5/3)g_Y²` at that unspecified matching scale. No low-energy measured value or scale follows.

For N identical generations and h independently supplied complex colourless weak doublets of |Y|=1/2, the usual four-dimensional perturbative one-loop formula, in `β(g)=b g³/(16π²)`, yields

`b_Y=20N/9+h/6`, `b_2=−22/3+4N/3+h/6`, `b_3=−11+4N/3`.

**Derivation.** Each left-handed Weyl fermion contributes `(2/3)T(R)` and each complex scalar `(1/3)T(R)`, while gauge bosons contribute `−(11/3)C_2(G)`. Insert the just-computed traces; a weak doublet has T_2=1/2 and hypercharge trace2(1/2)²=1/2. This gives the equations. For the supplied comparison N=3,h=1 they are `(41/6,−19/6,−7)`; keeping the two all-complex permitted doublets independent instead gives `(7,−3,−7)`. These different consistent coefficients demonstrate why the unproved scalar identification matters. Neither N=3 nor h=1 is derived, no beta function for an actual TGFT/AS model is asserted, and no measured coupling is fitted.

Matching these conditional traces to physical couplings still requires a selected spectral action, its matching scale, thresholds and running. The anomaly line alone does not supply those data. A beta-function equivalence needs regulators, Hessians, observable maps and the actual coordinate/time relation, not just a common anomaly polynomial.

The two permitted opposite-charge weak-doublet Dirac links in Task079 are independent in the all-complex first-order space. A quaternionic constraint or selected finite one-form calculus could identify conjugates; no such native selection is proved here. Thus the conditional gauge reconstruction does not derive the Higgs doublet, potential, vacuum, Yukawa values or fermion spectrum.

## 7. Task083 — exact consistency results for resolution directions

### 7.1 Reality/overlap alone does not solve strong CP

For supplied self-adjoint chiral `D(m)=[[0,m],[m*,0]]`, its even spectral traces depend only on |m|². The Gaussian-rational choices m=3+4i and m=5 have identical D²=25I and all even spectral traces but different determinant phases of the physical mass parameter. Therefore reality of the bosonic spectral action does not determine that phase. More generally the coefficient θ of an allowed topological `tr F∧F` term is independent of the multiplication, order-one or Ginsparg–Wilson relation. These relations alone cannot force `θbar=θ+arg det(M_u M_d)=0`.

This is an underdetermination/counterexample theorem, not a claim that the two-state control is QCD. An actual CP/PQ symmetry, massless sector with controlled anomaly, determinant-measure condition or dynamical relaxation would change the hypotheses. None is selected from CCDR here.

### 7.2 Positive pairwise collapse rates are not enough for complete positivity

Supply finitely many commuting mass-density alternatives ρ_i and a positive semidefinite Green matrix K. With a chosen normalisation, let

`Γ_ij=(ρ_i−ρ_j)ᵀK(ρ_i−ρ_j)/(2ℏ)`.

Then for real coefficients x_i with Σ_i x_i=0,

`Σ_ij x_i Γ_ij x_j=−||Σ_i x_i K^(1/2)ρ_i||²/ℏ≤0`.

Thus Γ has conditional negative type. A Gaussian integral representation of `exp(−t||r_i−r_j||²)` shows its entrywise exponential is positive semidefinite for every t≥0; with unit diagonal the associated Schur dephasing channel is completely positive and trace preserving. This is a controlled finite DP-compatible construction after densities, kernel and ℏ are supplied, not a derivation of those inputs, Born weights, stochastic trajectories or coherence volume.

**Counterexample.** The symmetric rate matrix with Γ12=Γ23=1, Γ13=9 and zero diagonal has all nonnegative pairwise rates, but x=(1,−2,1) gives xᵀΓx=10>0. At t=−log(9/10), its Schur multiplier has adjacent entries p=9/10 and endpoint entry q=p⁹; its determinant is exactly `−142473443116999121/10^18`. The map is not completely positive. Hence assigning τ=ℏ/E_G pairwise without a consistent common positive kernel may fail quantum consistency.

No native DP dynamics is claimed. A minimal future implementation should use the existing rational/complex matrix and quantum-channel owner, validate the common PSD density kernel, and test the Choi/Schur criterion; it must not introduce a second stochastic or carrier framework. The theorem and counterexample are independently exact-verified, gradeP4, notP5 for a new native collapse model.

### 7.3 Nine-direction accounting

All nine directions, precise equations, layer substitutions, combinations and six separate paths are recorded in `SIX_PATHS_AND_LAYERS.md`. The new anomaly and scalar-link constraints bear directly on flavour/seesaw, chiral regulators and boundary coarse-graining. The DP kernel result advances directions5 and9 conditionally. Timing, Sorkin/Hartle–Hawking/unimodular selection, actual Bahr–Steinhaus amplitudes, bootstrap continuum and a physical simulator remain unconstructed; they are not marked solved because this report gives their contracts.

## 8. Proof grades, implementation scope and honest progress

- Task078: P4 general anomaly/no-go/minimality/global-group proofs; P5 applies only to native exact coefficient algorithms and the finite cases independently checked. The algebra, full-factor group and Weyl interpretation remain supplied.
- Task079: P4 graded first-order/intersection proofs; P5 native finite projections, dimension/intersection certificates and exact counterexamples. No real-form or physical Dirac choice.
- Task080: P4 trace-splitting and finite counterexample, using existing matrix operations; no new physical boundary map.
- Task081: P4 coercivity and P3 analytic direct-method existence under the stated standard constraints; P5 finite native coercivity certificates. Existence is not vacuum identification or SM derivation.
- Task082: P4 finite composition/compatibility contract, not actual quantum-gravity equivalence.
- Task083: P4 exact underdetermination/CP conditions/counterexamples; independent Fraction verification, no claimed new native physical collapse or QCD model.

Native architecture is preserved: existing owners → `CCDRFinitePathAlgebra` registration → `ConcreteMathematics/MathTool` → existing typed DA/O and Two-Tier facades. The six paths are research branches, not six replacement operation engines. No new carrier, registry, rational/matrix library or builder hierarchy is introduced. The historical occupation-module weak/hypercharge/Dirac failures remain falsified; none of their labels or supplied charge tables is reused as a derivation.

Decisive unresolved dependencies: select an admissible represented algebra/real form and matter module from actual native invariants; derive CDT, CST and CFS transport/domains/physical Γ independently; resolve the minimal candidate's duality/scalar restrictions or change its justified hypotheses; identify an SM-compatible coupled CFS minimiser; derive scalar/Yukawa and continuum dynamics. No percentage of SM completion is estimated from software counts.

## 9. Completed verification

| Check | Completed outcome |
|---|---|
| Untouched live-HEAD clean Maven verify |1444 tests /182 suites,0 failures/errors/skips; BUILD SUCCESS19:26; completed2026-12-07T21:48:04Z |
| Final frozen-source clean Maven verify |**1472 tests /185 suites,0 failures/errors/skips, exit0**; BUILD SUCCESS20:30; completed2026-12-07T22:17:14Z |
| Expanded focused native suites |28 tests,0 failures/errors/skips |
| Final independent Python discovery |**132 tests, exit0**,120.053 seconds, including18 new tests |
| Extra independent evidence checks | All four minimal graphs, trace/RG and real-restriction obstruction; separate CDT/CST/CFS candidate controls PASS |
| Reference fixtures |104 verified |
| Native catalogue / coverage |2110 operations/83 builders;2600 concepts/112 domains/9 extensions; all checks PASS |
| Historical continuation checks |244 global-kernel controls and180 left-unimodularity controls PASS |
| Source identity |**619 frozen source/tool hashes, zero postverification mismatches** |
| Java runtime / target |Temurin17.0.21.1+2; Maven3.9.11; all compiled production classes major52 (Java8 target), no JDK8-runtime claim |
| Final remote check |Still a38c4eccb8737fee926cfa35051178ffa622fa5d; local changes uncommitted, no push |

The baseline's complete Maven success log and182 XML files are preserved, but its shell exit status was not separately captured. The final full run and final Python discovery both have explicitly captured exit0. The first failed focused test and deliberately interrupted full attempt are retained and excluded from successful verification counts. No native production/test/tool source changed after the final freeze. Detailed commands, logs/XML, manifest and limitations are in `VERIFICATION_SUMMARY.json` and the repository evidence directory. Archive/patch reconstruction verification is recorded separately in `DELIVERY_INTEGRITY.json`.

## 10. Exact native API, source changes and reproducibility

### Production source

All paths below are relative to the repository root.

- `groupimp/src/main/java/mathematics/numbers/FiniteDiracSpectralAction.java`: validates six-column `[i,a,j,b,mu,epsilon]` descriptors using the pre-existing complete-rectangle validator; computes anomaly coefficients, minimal-projection intersections, complete odd first-order projections and their dimension/J-closure/rank certificate. New methods are `semisimpleChiralAnomalyCoefficients`, `semisimpleChiralIntersection`, `semisimpleGradedFirstOrderProjection`, `semisimpleGradedFirstOrderCertificate`. No arithmetic or matrix implementation was duplicated.
- `groupimp/src/main/java/mathematics/numbers/FiniteCausalFermionSystem.java`: adds `hermitianCoercivityCertificate` on the existing full rational-Hermitian carrier. It returns `[V,T,TrM,B,4Tr(M²),B−4Tr(M²),4Tr(M²)−(TrM)²]` with both residuals checked nonnegative.
- `groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java`: five additive registrations, with exact operation IDs in the current status and manifest. Four are supplied-matrix operations; the fifth transfers the existing CFS measure to its moment certificate. No new builder/registry/carrier is introduced.
- `groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java` and `TwoTierFlow.java`: expose all five operations. Matrix-unary operations dispatch via the existing one-operand interface; the binary projection via existing custom-result operation; CFS-to-matrix via existing algebra transfer. Both facades are tested, not merely declared.

`semisimpleChiralAnomalyCoefficients` returns rows `[kind,i,j,k,value]`. Kind0 is the coefficient of c_i in the mixed-gravitational trace; kind1 is the **expanded cubic polynomial coefficient**, including permutation factors1,3,6, with i≤j≤k; kind2 is the SU(n_i)^2–c_j coefficient in fundamental2T=1 convention; kind3 is SU(n_i)^3 in fundamental cubic index1; kind4 is SU(2) mod2 parity. Unused labels are−1. Factor labels are returned explicitly; intersection rows/columns use their ascending order. The coefficient table is a mathematical checker, not an assumption that every potential is gauged. The full spectral double can obscure Witten parity by doubling it, so physical anomaly interpretation requires a declared independent Weyl sector; native tests use the15-component sector for the physical comparison.

### Exact tests and independent checks

- `groupimp/src/test/java/mathematics/numbers/SemisimpleChiralAnomalyExactTest.java`: **17 tests**. Literal coordinate charge traces; full-central polynomial coefficients; diagonal adjoints; opposite-J doubling; native signed-quiver enumeration; charge-nullspace derivation; global-kernel congruences; rank2 intersections for all four minima; complete small odd-projection image and double-commutator equations; two independent real/odd colour-spectator links; all four internal operations through both typed facades; malformed grading/descriptor/operator rejection.
- `groupimp/src/test/java/mathematics/numbers/CFSCoercivityExactTest.java`: **6 tests**. Independent literal Pauli pair kernels, positive/negative-trace rank-one controls, zero support, weak-depth loss sequence, exact scaling and both typed facades.
- `groupimp/src/test/java/mathematics/numbers/ChiralBoundaryConsistencyExactTest.java`: **5 tests**. Anomalous reducing spectral code, trace splitting, phase-isospectral Hermitian masses, exact nonCP Schur determinant and common-kernel conditional negativity. These use existing exact matrix carriers; they do not claim newly constructed physical framework maps.
- `tools/test_task078_independent.py`: **18 new Fraction tests**, independent of Java. Sparse edge-polynomial expansion and direct exact elimination differ from the native coordinate-trace implementation; literal CFS Pauli pair sums differ from its spectral-weight path. Existing114 Python tests are retained.
- `docs/audit/evidence/task078/check_trace_rg.py`: extra independent exact checks of all four minimal graphs, charge squares, Pfaffians, conditional beta coefficients and the failed real/quaternionic full-left-unimodularity repair. This is not counted in the132 unittest total.

The native runtime catalogue, synchroniser and coverage files are regenerated, not hand-edited into implementation status: **2110 operations /83 builders**, **2600 scoped concepts /112 domain descriptors /9 extension proposals**. These counts measure software inventory only, never SM completion.

### Development failures preserved

The first focused22-test run failed one **new** test because the inherited rank-one convenience factory accepts T≥0. Production coercivity was not changed to hide that failure; the negative-trace test now constructs a positive-trace admissible support and negates its operator coordinates, retains the T=−2 assertion and verifies the literal pair identity. The expanded28-test focused run passed. A preliminary full attempt without explicit shell-exit recording was interrupted and restarted with the identical frozen source and explicit exit-status capture. Only the completed final clean run counts as final verification. The inherited Log4j fallback and Java8 bootstrap-classpath warnings remain visible in the logs.

### Reproduction

From an extracted repository, activate the existing `tools/java-env.sh` after checking its configured provisioned path, then run:

```bash
mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
python3 -m unittest discover -s tools -p 'test_*.py'
python3 tools/generate_reference_fixtures.py --check
python3 tools/sync_native_catalog.py --check
python3 tools/coverage.py --check
python3 docs/audit/evidence/task061/check_continuation.py
python3 docs/audit/evidence/task072/check_left_unimodularity.py
python3 docs/audit/evidence/task078/check_trace_rg.py
git diff --check
```

Maven, not manual javac, compiles and tests the project. This sandbox used the exact provisioned JDK/Maven shown in the verification summary. External dependencies may require network access in a fresh environment. No local LLM, proof assistant, SymPy installation, GitHub Actions run or remote publication is claimed.

The delivered ZIP is a full local source snapshot including canonical inputs, new and inherited source, reports and verification evidence; it omits `.git`, build caches and downloaded toolchains. The separate patch applies to the pinned input HEAD and the separate Markdown/JSON files provide access without ZIP. No changes were committed or pushed. The final local Git status and every changed/new file are recorded in `CHANGED_FILES.md`.

