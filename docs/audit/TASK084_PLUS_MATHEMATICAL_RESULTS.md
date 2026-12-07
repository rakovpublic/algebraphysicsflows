# Tasks084–090 — mathematical results and limits

**The Standard Model is not derived. All six physical paths remain open.** This batch extends the conditional internal spectral obstruction beyond minimal modules, computes actual represented one-forms, proves a new compact native-fibre CFS existence/nonselection result, and constructs concrete finite layer models and resolution-direction controls. Mathematical proofs and software grades are separate; a finite model is not its proposed continuum completion.

## A. Inputs, conventions and proof grading

The live remote `ccdr-derivation-audit` resolved to `f1a50a4f27a65bf49158bee02c7b92b7b38a53a1`, exactly the requested reference. The isolated checkout uses local branch `research/task084-plus`; this session creates no commit or push. All 619 entries of the previous Task078 tested-source manifest match committed input. Thus the Task078 report's then-uncommitted source is now incorporated by the owner; its historical HEAD/dirty-tree metadata must not be reapplied.

The repository canonical DOCX copies match the requested SHA256 values. DOCX XML inspection found no native Word tables or OfficeMath objects: equations and pipe tables are text. Both documents contain empty comments and separator-only footnote/endnote parts, not omitted scientific footnotes. Pandoc extracted all document text; the operative geometry, SM, nine-path and endpoint sections were read directly. This is a targeted scientific reconciliation, not a new independent validation of every empirical statement in their roughly 446,000 combined text characters. Those empirical assertions are neither inputs to the proofs below nor reverified here.

CCDR §3.6 and Synthesis's reproduced compactification functional have a **volume** Weyl term. Synthesis §21.5 explicitly leaves the finite algebra unselected; §21.9's physical fold/spin/endpoint identification remains a dependency, not an established map. Local asynchronous χ→1 is retained. The excluded oscillating-crystallisation swap is not investigated. Undefined extra-sector acronyms are not invented.

Grades: P2 exact finite calculation/control; P3 analytic theorem with restricted model assumptions; P4 general theorem under explicit hypotheses; P5 only a native operation with exact Java tests and independent algorithmic checks recorded in the verification summary. No P5 label by itself establishes a physical theory or novelty relative to all literature.

## B. Task084 — nonminimal spectral repair by canonical edges cannot work

### B1. Definitions

Supply `A=M_p(C)⊕M_q(C)⊕C⊕C`, p≥3, q≥2, canonical bifundamentals, and signed independent-Weyl net edge multiplicities

`(K01,K02,K03,K12,K13,K23)=(a,b,c,d,e,f)`.

K is antisymmetric; arbitrary vectorlike pairs, arbitrary multiplicities and balanced diagonal J-pairs are allowed. The opposite-J KO6-type double has minimal-projection intersection Q=K, as in Task079. Supply a canonical central potential z. Require a charged net colour–weak edge: `a≠0` and `z0−z1≠0`. These hypotheses are not native CCDR selection.

### B2. General rank obstruction (P4)

**Theorem084.1.** Cancellation of just `SU(p)^3`, `SU(p)^2U(1)`, `SU(q)^2U(1)` and the mixed gravitational U(1) anomaly forces `Pf(K)=0`, hence `rank Q=2`. This holds at every module size, not only at the previous 15-component minimum. Cubic U(1) cancellation and any extra SU(q)^3 or Witten condition can only restrict this family further; they cannot repair the rank.

**Proof.** Shift the common phase to z0=0 and write z=(0,t,u,v), t≠0. The first two equations are

`qa+b+c=0`, `−qat−bu−cv=0`.

If u=v, these imply u=t. The weak mixed equation then reads `−pat=0`, impossible. Therefore u≠v and

`b=qa(v−t)/(u−v)`, `c=qa(t−u)/(u−v)`.

The weak mixed equation is `d(t−u)+e(t−v)=pat`. In the gravitational anomaly, the colour terms cancel by the second equation. The remaining terms give

`q[d(t−u)+e(t−v)]+f(u−v)=0`, so `f=−pqat/(u−v)`.

Consequently

`(u−v)Pf(K)=(u−v)(af−be+cd)`

`=−qa[pat+(v−t)e+(u−t)d]=0`.

Since a≠0, a 2×2 minor is nonzero. An antisymmetric 4×4 matrix of zero Pfaffian then has rank exactly2. ∎

**Scope/minimum escape.** Adding generations, nonminimal canonical edges, vectorlike pairs or balanced diagonal partners inside these four supplied complex factors cannot satisfy the retained nondegeneracy axiom. At least one hypothesis must change: represented real/quaternionic form, factor set, representation/lift, anomaly cancellation by actually constructed inflow, opposite-J grading, or the spectral-duality requirement. This is a necessary change, not proof that any proposed change succeeds. It is not a no-go for all real spectral triples or all CCDR models.

### B3. Complete fixed-line extension family (P4, finite native controls)

For p=3,q=2 and z=(0,1,−2,4), every net graph satisfying the preceding linear anomalies has

`K=(a,−a,−a,a+e,e,a)` with arbitrary integers a,e.

The cubic central anomaly is identically zero. Witten parity is `3a+(a+e)+e=4a+2e`, also zero mod2. Thus this is the complete signed-net local/global-SU(2)-anomaly family on that supplied line; full-centre anomalies still do not vanish in general. Its Pfaffian is identically0. An extra `2→3` edge changes f from a to a+1 and can restore rank4 only by violating the gravitational anomaly on this line. Independent checks cover165 integer pairs plus96 rational general-(p,q,z) necessary-condition cases. Charge-line selection, physical chirality and faithful quotient of an arbitrary enlarged module still require separate work.

The new generic anomaly pullback operation accepts an arbitrary supplied central-subspace matrix B and computes **all** mixed abelian coefficients, not merely each generator's pure cubic. Setting B by hand does not derive hypercharge.

### B4. A constructive six-factor escape: duality repaired, an extra U(1) remains

**Theorem084.2 (P4 supplied extension; independently exact-checked).** Retain the original five oriented edges and extend the **supplied** algebra to `M3(C)⊕M2(C)⊕C⊕C⊕C⊕C` by adding scalar edges2→4 and3→5. The independent Weyl module has17 components and its opposite-J double has34. Its6×6 intersection has determinant1, hence rank6. This is an explicit nonminimal spectral-intersection repair after changing the factor-set hypothesis, not a contradiction of084.1 or selection from CCDR.

**Proof of nondegeneracy/minimality in this extension class.** The new vertices4 and5 have only neighbours2 and3 respectively. Every perfect matching contributing to the Pfaffian must therefore contain(2,4),(3,5), leaving(0,1); all three entries have magnitude1. Thus Pf=±1 and detQ=1. Adding just one complex factor would give an odd5×5 antisymmetric Q and could not repair duality. Within extensions retaining the old edges and adding only new scalar vertices and nonempty scalar edges, two new one-component edges are the minimum possible cost, attained here. This is not a minimum over arbitrary real forms or representations. ∎

**Anomalies derive an extra central direction, not the SM alone.** Write the effective central potentials, modulo common phase, as

`z=(0,t,−2t,4t,−2t−x,4t+x)`.

The original five edge charges are unchanged; the new two charges are x and−x. Hence all mixed gravity/cubic abelian anomalies cancel as polynomials in the two independent variables(t,x); SU(3) cubic/mixed and Witten parity are unchanged. Conversely the original two nonabelian mixed constraints fix the first four potentials up to common phase and t; gravity imposes `z4+z5=z2+z3`. Cubic adds no further equation because the two new charges are opposite. Thus the complete anomaly-allowed effective central space in this supplied graph is **two-dimensional**, not the old hypercharge line alone. On its natural integer covering the original representation still has the Z6 kernel, and the new singlet charges±1 force the extra phase to identity in the kernel. The faithful image is `([SU3×SU2×U1_Y]/Z6)×U1_X`. Suppressing X by hand would be another unsupported restriction.

There is an additional spectral constraint: although the new independent fields have opposite X charges, a gauge-invariant mass between them would connect H24+ to the J partner H53− (or H35+ to H42−). These pairs share neither left nor right endpoint. The complete first-order classification therefore forbids those blocks under the retained full algebra action. Gauge-charge neutrality alone is insufficient to construct the bare mass. Scalar-induced breaking or changed representation/axioms would need new one-form and mass analysis. The supplied34-state double's complete odd first-order space has complex dimension84 by the earlier general multiplicity formula; it is not a selected physical D.

The independent Fraction checker `evidence/task084/check_six_factor_extension.py` verifies detQ=1, all mixed/cubic/gravity coefficients on a49-point two-parameter grid (with the preceding analytic polynomial proof), Witten parity, dimensions17/34/84 and the endpoint obstruction. No new Java regression or native selection is claimed for this post-freeze analytic candidate; the general operations already implemented are applicable but the delivered evidence grade here is P4/P2, not a new P5 result.

## C. Task085 — actual one-forms and the conditional Dirac/scalar sector

### C1. General finite algorithm (P4 linear-algebra correctness)

For the supplied full left representation L and any rational-slice operator D, the represented one-form space is

`Ω¹_D(A)=span_C{L(E^i_ab)[D,L(E^j_cd)]}`.

Matrix units span A; bilinearity proves this finite generating set spans exactly, with no first-order, J, oddness or self-adjointness condition silently added. Incremental exact row independence selects flattened generators; independent verification instead uses direct full-matrix Gauss–Jordan and a block-module decomposition. A zero space is encoded by one zero column because the existing matrix carrier has positive dimensions; its rank is0.

### C2. A nonzero self-adjoint real odd first-order control and its two doublets

Use the previous representative15-component graph and its opposite-J double. On its30-coordinate module, let `D_s` map H01↔H0s by the identity in colour and the chosen weak vector (1,0), add its adjoint, and add `J D_s J⁻¹`, for s=2,3. Here J exchanges the two bimodule labels and conjugates coefficients. These actual finite matrices are nonzero, self-adjoint, odd, J-real and first order. They are supplied spectral controls, not geometrically selected physical operators. A vacuum D need not commute with the entire gauge lift: fluctuations transform covariantly; requiring [D,U]=0 instead would impose an extra unbroken-vacuum restriction.

On the same representation:

- D=0 gives `dim_C Ω¹=0`;
- D=D2 gives `dim_C Ω¹=4`;
- D=D2+D3 gives `dim_C Ω¹=8`.

**Proof of the latter dimensions.** Only the J-mirrored left-changing links contribute to [D,L(b)]; the original colour-spectator maps commute with L. Central projections isolate ordered endpoints 1↔2 and1↔3. A nonzero 2×1 block generates all of M_(2,1) under M2 left multiplication; its reverse generates M_(1,2). Each unordered endpoint pair therefore contributes2+2=4 complex directions. The two distinct scalar central projections give disjoint supports, hence direct sum and dimension8. Colour is an identity spectator, not a factor of3 in the space dimension. This agrees with the native full30-coordinate calculation. ∎

Self-adjoint one-forms have real dimension4 per endpoint pair. On the anomaly-selected charge line the two weak-doublet charges are opposite, but J relates each link to its own mirror; J does not interchange scalar vertices2 and3. Thus these data permit **two independent complex doublets**, not a derived single Higgs. A proper real form or a derived relation identifying their conjugates would be additional input. The rank2 duality obstruction survives, and no potential, Yukawa values or generation count is selected.

### C3. C3 flavour/seesaw obstruction (P4 under stated representation)

Let C be the3-cycle permutation matrix on a supplied three-generation space. A complex symmetric Majorana matrix commuting with C is `M=aI+b(C+C²)`. Its singlet eigenvalue is a+2b and its two-dimensional complementary eigenvalue is a−b. More generally a Dirac circulant is `D=cI+dC+eC²`; the Fourier basis diagonalises all such matrices. For invertible symmetric circulant heavy M, the exact zero-momentum Schur complement

`M_eff=−D M⁻¹ Dᵀ`

is symmetric circulant, hence retains the double degeneracy. Two normal circulant charged-fermion matrices are simultaneously diagonalizable, so their left mixing is trivial up to phases/permutations (or ambiguous inside degeneracies), not a selected observed mixing matrix. An unbroken C3 permutation symmetry alone cannot provide three generic Majorana masses and generic mixing. Symmetry breaking, inequivalent actions or extra structures are needed.

The new native Schur operation is exact block elimination, **not** a proof that its eigenvalues equal the light poles. The latter approximation needs a heavy gap and small mixing, followed by controlled kinetic normalisation. Singular or nonsymmetric heavy blocks are rejected.

## D. Task086 — coupled native-fibre CFS existence, nonselection and spin ranges

### D1. A new coupled full-measure theorem (P3)

Let F be the Task081 fixed-C²,n=1 Hermitian cone, with fixed positive volume V, trace T and finite marginal boundedness cap B≤C. Let K be a nonempty compact subset of a finite-dimensional real native algebra, equipped with its actual continuous bilinear product and a fixed positive coordinate norm. Set

`W(a,b)=||ab−ba||²≥0`, `J(ρ)=S(π_F*ρ)+η∫W(a,b)dρ(x,a)dρ(y,b)`, η≥0.

**Theorem086.1.** On all positive Borel measures on F×K satisfying the preceding marginal constraints, every nonempty feasible class has a global J-minimiser. Moreover `min J=min S`, and for **every** a0∈K the product measure `ρ_base⊗δ_a0` built from a base minimiser is a coupled minimiser. Consequently this explicit nonnegative commutator coupling does not select a unique internal point, represented algebra, module or SM vacuum.

**Proof.** The inherited bound `B≥[∫||u||²dρ]²` gives tightness in F; compact K gives tightness in the product. Fixed mass and uniform trace tails preserve volume/trace under weak convergence. The marginal B kernel and S kernel are continuous and nonnegative; W is continuous and bounded on K×K. Product measures converge weakly, so B and S are lower semicontinuous and the W integral is continuous. The direct method gives attainment. Since J≥S≥minS, and W(a0,a0)=0 for **any bilinear product**, each displayed product measure attains equality. No alternativity or associative matrix replacement is used. ∎

This is genuinely a new coupled-action existence result, but not a uniquely selected coupled vacuum. If K is a closed unit sphere in O_R or the real extension of the actual128-coordinate Dixon/Z2 carrier, the hypotheses hold. K compactness, the coupling, η and coordinate metric are supplied. Only orthogonal product automorphisms are automatic symmetries of this norm; general algebra automorphisms are not asserted to be orthogonal. The native finite potential operation evaluates actual octonion and Dixon/Z2 multiplication separately on each of the six foundation fields. Rational points suffice for exact controls; the analytic theorem uses their finite-dimensional real extensions.

### D2. Measure-derived spin ranges, not chirality

For each actual2×2 Hermitian support operator x=aI+v·σ with detx≤0, its Euclidean support/range projector is

- P=I if detx<0 (rank2);
- P=x/trx if detx=0 and x≠0 (rank1);
- P=0 if x=0.

These statements follow from spectral decomposition; for rank1 the nonzero eigenvalue is trx. The native operation emits weight, rank and Pauli coefficients of P and is tested against independent matrix products. Its spin product on Sx=ranP is `⟪u,v⟫_x=−⟨u,xv⟩`, not automatically a positive inner product or physical chiral grading. In a uniformly rank2 domain detx≤−δ<0, the support projectors are allI and continuous, but this supplies **no nontrivial Weyl projector**. Without a rank/gap restriction, the previous rank-loss discontinuity remains. The coupled existence theorem does not remove it.

### D3. Separate foundation implications

CDT: the new potential is evaluated on its own cochain-cardinality field and actual native fibre; no cochain parity is relabelled γ5. CST: the same operation is evaluated on its independent order-element field; no CDT foliation is imported. CFS: it is evaluated on actual support-atom fields, and D1–D2 concern actual measures/ranges. For each foundation the DA/O8-coordinate and Two-Tier128-coordinate products are separate executions, not an algebra substitution. Physical spin/frame transport, endpoint domains and continuum maps remain open independently on all six paths.

## E. Task087 — concrete GFT, projected RG, simplicity and blocking models

### E1. Finite GFT with all data specified (P2/P4 finite model)

Take compact finite group G=Z2 with normalized Haar average, rank r=3, a **real gauge-singlet internal field**, and `φ(g+h)=φ(g)` under simultaneous diagonal translation. The closure projector is

`P_(g,g')=[δ_(g,g')+δ_(g+111,g')]/2` on R8.

It is orthogonal, idempotent and rank4. There are four two-point orbits. If x_o=φ_o/2, Haar norm `(1/8)Σ_g φ_g²=Σ_o x_o²`. Set kinetic operator m²I on the retained four-mode space and action

`S(x)=m² x²/2+λ(x²)²/4`, λ>0 (or λ=0,m²>0 for a normalisable Gaussian).

The double-trace quartic norm invariant is a valid, nonlocal tensor invariant; it is not a simplicial EPRL vertex interaction. The finite-dimensional Lebesgue measure dx and Boltzmann weight exp(−S) define a normalisable integral in the stated stable domain. Closure and the quartic are invariant under the selected trivial internal representation; no native matter representation is smuggled in. For m²<0, the classical minima form S3 with radius sqrt(−m²/λ); no orientation is selected. This is a concrete finite group-field model, not quantum-gravity continuum or a selected CCDR condensate.

### E2. Actual regulator/Hessian and projected beta functions

Use the **real bosonic** effective-average-action equation with R_k=k²I4 and t=logk. In the local-potential quartic truncation `U_k(r)=m²r²/2+λr⁴/4`, the Hessian eigenvalues are m²+λr² (multiplicity N−1) and m²+3λr² (multiplicity1), N=4. Hence

`∂t U=k²[(N−1)/(A+λr²)+1/(A+3λr²)]`, A=k²+m².

Taylor coefficient matching gives

`∂t m²=−2(N+2)k²λ/A²`, `∂t λ=4(N+8)k²λ²/A³`.

With μ=m²/k² and g=λ/k⁴:

`βμ=−2μ−12g/(1+μ)²`, `βg=−4g+48g²/(1+μ)³`.

In the regular stable domain μ>−1,g≥0, the fixed points are Gaussian(0,0), stability diag(−2,−4), and `(μ*,g*)=(−1/3,2/81)`, stability

`[[0,−27],[−4/9,4]]`, eigenvalues6,−2 (critical exponents convention θ=−eig gives−6,2).

**Important truncation failure.** The r6 coefficient of the flow is `−(N+26)k²λ³/A⁴`, nonzero at the interacting point. The quartic ansatz is not an invariant exact flow submanifold. These are exact beta functions of the specified projection, **not** an exact fixed point of the full finite integral and not an AS result. Native Java exposes the concrete closure projector and the two beta functions/Jacobian, with pole/domain rejection and exact rational tests.

### E3. TGFT-RG↔AS necessary obstruction (P4)

For a C1 invertible coordinate map h and positive constant scale rate ds/dt=c at a fixed point, vector fields obey `β₂(h(g))=Dh β₁/c` and their linearizations obey `B₂=Dh B₁ Dh⁻¹/c`. Eigenvalue ratios and stable/unstable dimensions are therefore invariant (up to positive time rescaling). The interacting finite model above has one stable and one unstable direction. It cannot be positively time-conjugate to a two-coupling all-attractive fixed point. Matching two numerical exponents would still not supply Hessian/regulator/observable/domain maps to an actual AS truncation. No such physical map is claimed.

### E4. A nontrivial Euclidean simplicity injection and its edge amplitude

Choose **Euclidean** Spin(4)=SU(2)+×SU(2)− and γ=1/3. The admissible j=3/2 label gives `(j+,j−)=(1,1/2)`. In unnormalised symmetric-tensor bases e_k of Sym^n(C²), with Gram diag(1/binomial(n,k)), define

`Y e0=e0⊗e0`,

`Y e1=(e0⊗e1+2e1⊗e0)/3`,

`Y e2=(2e1⊗e1+e2⊗e0)/3`,

`Y e3=e2⊗e1`.

The rational6×4 Y satisfies `Y*G_target Y=G_source` and intertwines the diagonal sl2 generators `E e_k=k e_(k−1)`, `F e_k=(n−k)e_(k+1)`, `H e_k=(n−2k)e_k`. Thus it is an isometric highest-spin simplicity injection. The edge gluing kernel `P=Y G_source⁻¹ YᵀG_target` has P²=P and rank4, with amplitude `<Yv,Yw>=<v,w>`. It does **not** commute with an independent left SU(2)+ raising action: simplicity is diagonal-covariant, not a full Spin(4) representation equivalence. Independent Fraction checks verify every matrix identity.

This supplies an actual finite simplicity/edge calculation. It is **not** a full EPRL vertex, face measure or Lorentzian SL(2,C) amplitude; no γ–χ–ν relation or matter coupling is derived. Those missing inputs block a six-path EPRL substitution. Calling this a completed EPRL implementation would be false.

### E5. Explicit alternative spin-foam/gauge blocking, not a Bahr–Steinhaus gravity result

For normalized Haar convolution on Z2, take a positive class face weight `w(g)=1+u(−1)^g`, |u|≤1. Gluing two plaquettes gives Fourier coefficients `(1,u)→(1,u²)` exactly, since

`(f*g)(h)=(1/2)Σ_x f(x)g(h−x)`.

On the two-state boundary the actual kernel is `K_u=(1/2)[[1+u,1−u],[1−u,1+u]]`; `K_u K_v=K_(uv)` and K1=I. At u=1/2 the blocked values are `(5/4,3/4)`, u'=1/4. Repeated blocking gives u^(2^n), fixed points0 and1 in[0,1], with local derivatives0 and2. The boundary constant and character modes are exactly retained. Haar-normalization factors cannot be dropped without changing the amplitude.

This is a concrete amplitude push-forward in a finite Z2 gauge/spin-foam alternative and a test bed for the requested blocking layer. It is not the Bahr–Steinhaus gravitational EPRL flow. Its chosen real trivial matter sector has vanishing continuous anomaly tensors. Attaching the conditional15-state module is not automatic: a discarded charged complement still needs the Task080 anomaly test, even if K or Y gluing is exact.

## F. Task088 — tensor codes, all nine directions and adjacent sectors

### F1. Actual six-leg perfect tensor and continuous-covariance obstruction

Take the five-qubit [[5,1,3]] stabilizer code with XZZXI, IXZZX, XIXZZ, ZXIXZ. Purify its logical qubit using a sixth leg. The six stabilizers are I⊗the four displayed checks, plus XXXXXX and ZZZZZZ. They commute and are independent over F2; all63 nonidentity products have weight≥4. Therefore the unique stabilizer state has every ≤3-leg reduced density exactly maximally mixed: it is a six-leg perfect tensor. This is an actual local building tensor used by five-qubit-code holographic constructions. It is **not** a built hyperbolic HaPPY tiling, graph distance or area law.

**Theorem088.1 (exact finite continuous-covariance obstruction).** Let an exact finite-dimensional code correct erasure of each individual boundary factor. If a connected Lie-group action on physical factors is onsite and exactly covariant with an encoded action, its encoded infinitesimal generators are scalar. It cannot encode a nontrivial continuous SU(3), SU(2) or charged multi-weight U(1) representation in that way.

**Proof.** Knill–Laflamme for each erased factor gives `V† T_i V=c_i I` for every local generator. Exact covariance differentiated at the identity gives `T_logical=V†(Σ_i T_i)V=(Σ_i c_i)I`. Its traceless part vanishes. ∎

In particular, a single perfect-code isometry cannot simply carry the proposed nontrivial SM gauge action transversally while retaining exact single-erasure correction. Approximate correction, nonlocal gauge action, infinite-dimensional legs or constrained observable-algebra codes change the hypotheses and remain possible, not implemented repairs. A code's erasure syndrome complement is not automatically the same as the anomaly-complement representation; both must be specified.

### F2. Direction1 — swampland/species and timing (conditional P3)

Assume a D-dimensional Planck scale M, a p-power tower count `N(Λ)=(Λ/m)^p`, m=m0 exp(−αΔφ/M), α,p>0, and the conjectural species cutoff `Λ_sp=M/N(Λ_sp)^(1/(D−2))`. Solving, not identifying by analogy,

`Λ_sp^(D−2+p)=M^(D−2)m^p`.

For fixed supplied H, EFT validity H<Λ_sp implies

`αp Δφ/M < (D−2)log M+p log m0−(D−2+p)log H`.

For D4,p1 this is `Λ_sp³=M²m`. This is a field-range restriction conditional on the conjectures, not an established theorem of quantum gravity. A slow-roll canonical scalar model with a supplied lower speed `|dφ/dN|≥cM` then yields `N<Δφ_max/(cM)`; the speed bound does not follow from a distance conjecture alone. CDT refinement, CST counting and CFS measure dynamics supply no such canonical field/time map here. Thus a physical cascade duration remains unselected, with the extra assumptions now explicit.

### F3. Direction2 — flavour and seesaw

The C3 symmetric-circulant Majorana/Schur theorem C3 above supplies a concrete obstruction: exact unbroken permutation C3 preserves a twofold Majorana degeneracy rather than a generic three-mass spectrum. Native Schur elimination and independent singlet/doublet-projector calculations agree. No measured mixing matrix is inserted, and no generation count follows from naming three high-symmetry directions.

### F4. Direction3 — CC/counting/endpoints

For a supplied Poisson process of density ρ on volume V, define `Λ_V=C[N(V)−ρV]/V`. Then

`EΛ=0`, `VarΛ=C²ρ/V`,

`Cov(Λ_V,Λ_W)=C²ρ Vol(V∩W)/(VW)`.

These follow by independent increments; the fluctuation scale does not select a positive mean cosmological constant or independent nested-patch noise. This is directly a CST counting model; CDT needs an ensemble volume/count map and CFS an independently defined measure-count stochastic law. The simple Hartle–Hawking-inspired candidate density exp(A/Λ), A>0, on Λ>0 is not normalisable at0 under dΛ: substituting u=A/Λ gives a divergent ∫exp(u)/u²du. The opposite sign avoids that endpoint divergence but not the large-Λ normalization without an additional measure/cutoff. A gravitational path-integral contour/action is still missing. Unimodular Λ remains an integration constant until a state/boundary law is supplied. These are separate, not equivalent endpoint prescriptions.

### F5. Direction4 — strong CP with the heavy threshold retained

For a symmetric block mass matrix `M_full=[[0,D],[Dᵀ,M_R]]`, invertible M_R, block Gaussian elimination gives

`det M_full=det M_R det(−D M_R⁻¹ Dᵀ)`.

Therefore the determinant phase removed with heavy fields must be retained in θ matching. Discarding it is not a strong-CP solution. Real masses can have negative determinant, so even exact CP permits θbar=π as well as0 absent further vacuum/sign information. A sufficient **conditional** protection is θ=0 with positive real full determinant and exact protection of those properties under dynamics/thresholds; no such native symmetry is selected.

A separate actual PQ comparison sector consists of left Weyl colour3 and bar3, both PQ charge1, with scalar S of PQ charge−2 and Yukawa Sψψc. Its SU(3)^3 anomaly cancels, while its PQ–SU(3)^2 coefficient is1 in T(fund)=1/2 convention. If an axion exists and QCD topological susceptibility χ_top>0 generates `χ_top[1−cos(θbar+A a/f)]`, and no explicit PQ breaking competes, its minima set the effective angle0 mod2π. These are substantial added field/dynamical inputs, not derived from spectral reality or GW and not an unnamed anomaly-fixing dark sector. The previous equal-D²/different-phase negative control remains.

### F6. Directions5 and9 — a common density kernel, coarse averaging and coherence scale

For supplied real density vectors f_i, PSD Green matrix G and c>0, set `K_ij=f_iᵀG f_j` and `γ_ij=c(K_ii+K_jj−2K_ij)`. For any real z with Σz_i=0,

`Σz_iγ_ijz_j=−2c||Σz_i G^(1/2)f_i||²≤0`.

This is conditional negative type and exp(−tγ) is PSD for t≥0; the Schur dephasing semigroup is CP, trace preserving and composes by adding times. An explicit construction is averaging diagonal unitaries driven by a common Gaussian vector, whose characteristic function produces these squared-distance rates. If densities are coarsened by row-stochastic W, the averaged Gram kernel is `K'=WKWᵀ≥0`, again giving CP rates. In general these are **not** WγWᵀ because the diagonal self-energy terms also change. Projection onto a subspace and stochastic density averaging are different operations. Previous arbitrary-positive-rate/nonCP counterexamples are preserved.

For two normalized Gaussian mass densities of variance σ² and equal mass m, displaced by d, use the Newton kernel and `E_G=(G_N/2)∫δρ(x)δρ(y)/|x−y| dxdy`. Fourier positivity gives a common positive kernel. Direct Gaussian integration yields

`E_G(d)=G_N m²[1/(sqrt(π)σ)−erf(d/(2σ))/d]`, E_G(0)=0.

As d→0, `E_G=G_N m²d²/(12sqrt(π)σ³)+O(d⁴)`; as d→∞ it tends to `G_Nm²/(sqrt(π)σ)`. The units are energy, and E_G/ℏ is a rate. It is strictly increasing for d>0. A coherence criterion tE_G(d)/ℏ=1 has a unique finite solution only when `tG_Nm²/(sqrt(π)ℏσ)>1`; equality reaches the threshold only at infinite separation. If defined, `V_coh=4πd_coh³/3` depends on m,σ,t and the chosen kernel, not only on a formal substitution τ=ℏ/E_G. For small d the criterion gives `d_coh²≈12sqrt(π)ℏσ³/(tG_Nm²)`.

The finite common-kernel CP theorem justifies dephasing, not a unique stochastic collapse unraveling, Born rule or population-transfer law. Even Poisson monitoring probability1−exp(−tE_G/ℏ) would be an additional event-model choice, not the diagonal probabilities of this dephasing channel. CCDR's `(r_k/L_k)^(k−4)` occupancy probabilities need a separate spatial sampling/event law; they cannot be equated with off-diagonal decay or multiplied over correlated volumes without proof. The Gaussian limit checks are explicitly double-precision numerical controls, unlike the rational finite Gram checks.

### F7. Direction6 — actual coarse graining

E4–E5 supply an explicit simplicity edge projector and a normalized Z2 amplitude push-forward with composition and running u→u². These calculations are substantive finite branch progress, not a derived Bahr–Steinhaus EPRL/TGFT bulk flow or ν_bulk. The anomaly-complement test remains mandatory; the actual finite examples use gauge-singlet real matter and do not truncate a supplied chiral spectrum.

### F8. Direction7 — bootstrap and infrared universality

For integer Δ>0, the generalized-free/disconnected expression `G(u,v)=1+u^Δ+(u/v)^Δ` obeys `v^ΔG(u,v)=u^ΔG(v,u)` exactly. Crossing as an algebraic equation therefore does not select Δ or a CDT universality class. A physical bootstrap also needs reflection positivity/unitarity, dimensions, OPE spectrum, spin and stress-tensor assumptions; this polynomial check is not a proof that arbitrary guessed data define a local CFT.

For a finite positive graph Laplacian L, `Z(t)=Tr exp(−tL)` is a finite analytic exponential sum. Its effective `d_s(t)=−2t dlogZ/dt` tends to0 both at t→0 and, when there are zero modes, t→∞. Thus no fixed finite graph has an exact nonzero continuum power-law heat trace at all scales. A joint size/refinement/time scaling limit is indispensable. CDT ensemble IR scaling, CST order-to-field scaling and CFS infinite-H limits must be proved separately. This is a precise finite-size obstruction, not a rejection of possible intermediate scaling windows.

### F9. Direction8 — a fully specified two-site quantum analogue

On two qubits use `H=J(X1X2+Y1Y2)/2+g(Z1−Z2)/2`, J≠0, and the conserved one-excitation subspace {|01>,|10>}. There H=[[g,J],[J,−g]], H²=(g²+J²)I, energies±sqrt(g²+J²), and

`P_(01→10)(t)=J²/(J²+g²) sin²(sqrt(J²+g²)t/ℏ)`.

Large detuning suppresses transport with measurable maximum probability J²/(J²+g²). Controls are exchange J and local detuning g, observables site populations and oscillation contrast. Preparation/readout are finite-system assumptions. The gap never closes for J≠0; g/J=1 is not a singular χ-trigger. This is a small-N dimensional-accessibility analogue, not a continuum reduction theorem, foundation reconstruction, selected native gauge module or calibration of χ. It provides an exact finite Hamiltonian and a negative control against overinterpreting finite crossover as a phase transition.

### F10. RVM, AQN/DCN, Dark-Cone and endpoints

**RVM.** In supplied flat FLRW with reduced Planck M, p_v=−ρ_v, matter p=wρ_m, constant ν and `ρ_v=C0(t)+3νM²H²`, Friedmann and Raychaudhuri imply

`dotρ_m+3H(1+w)ρ_m=−dotρ_v`,

`dotρ_m+3H(1−ν)(1+w)ρ_m=−dotC0`.

For constant C0, `ρ_m∝a^(−3(1−ν)(1+w))`. Omitting pressure loses the radiation case. An externally varying C0 still needs a reservoir/source law for a closed bulk-plus-slice model. These equations preserve the local χ→1 trigger but do not derive its event timing.

**AQN/optional DCN stability control.** Supply conserved Q, positive surface tension and positive Fermi/confinement coefficient. In d≥2 spatial dimensions take `E(R)=a Q^((d+1)/d)/R+bσ R^(d−1)+cΔρ R^d`, a,b,c>0. For Δρ≥0, σ>0, R²E' is a strictly increasing function from negative to positive, so there is exactly one global positive-radius minimum. If Δρ<0, E→−∞ at large R, so no global radius stability follows; possible local metastability needs separate barrier analysis. This does not derive colour/PQ charges, confinement, Q asymmetry, σ or nugget abundance, and an optional k>4 species cannot be inserted merely to cancel visible anomalies.

**Dark-Cone.** Explicit flat metrics `g_i=diag(−1,c_i^(−2),c_i^(−2),c_i^(−2))`, c_i>0, have common timelike dt. Two real scalar fields with these principal cones and a local time-independent nonnegative λφ²χ² potential have a conserved common Hamiltonian and bounded-below interaction energy. Their characteristics differ when c1≠c2; a common time is not a metric/causal equivalence. Choosing c_dark>c_visible would violate visible-cone no-superluminal signalling once an observable coupling is allowed. Thus this example is only compatible with the retained no-FTL requirement after a specified causal-cone/signal interpretation, not by calling the sectors interchangeable.

**Endpoint alternatives.** Compare supplied scalar dynamics `dot H=−aH²` and `dot h=−bh`, a,b>0. Solutions approach0 polynomially and exponentially respectively. A time-preserving C1 conjugacy near0 with nonzero derivative is impossible because the linearized eigenvalues0 and−b differ. A local singular map `h=C exp(−b/(aH))` relates positive trajectories but has zero derivative at0 and maps an unbounded H interval into a bounded h interval. Local orbit correspondence is not global smooth dynamical equivalence. Neither model by itself selects CCDR evaporation or the positive de Sitter attractor; an actual reservoir and endpoint domains are still needed.

## G. Task089 — stationary shape and complete round-sphere normal Hessian

### G1. Precise restricted geometric problem

Let Ω⊂R^(m+1), m≥2, be smooth and closed. In the canonical functional set the tidal/residue terms to zero, fix the ambient metric and set the Weyl **volume** density W=W0 constant. Study

`F=σ Area−p Vol+α∫_(∂Ω)|A|²dA`, `p=λ−α_W W0`, σ>0, α≥0.

Here H=trA is outward-positive on a sphere. General normal first variation is

`δF[f]=∫[σH−p+α(−2ΔH+H|A|²−2trA³)] f dA`.

It follows from δdA=Hf dA, δVol=∫f, δA=−Hess f−fA² and Codazzi/divergence integration by parts. This matches and uses the earlier first variation rather than presenting it as new.

### G2. New full normal-mode second variation (P4 in the restricted problem)

**Theorem089.1.** A round sphere of radius R is stationary when

`p=mσ/R+αm(m−2)/R³`.

For any spherical harmonic of degree ℓ with `q=ℓ(ℓ+m−1)`, the full constrained normal Hessian eigenvalue, with respect to its L²(dA) norm, is

`λ_ℓ=R^(−4)(q−m)[σR²+α(2q+3(m−2))]`.

**Derivation.** At the sphere δH=−Δf−mf/R², δ|A|²=−2Δf/R−2mf/R³ and δtrA³=3δH/R². Since H is constant, δ(ΔH)=ΔδH. The linearized bending Euler–Lagrange operator is

`2Δ²+(6−m)Δ/R²−3m(m−2)/R⁴`.

Adding σδH and substituting Δ=−q/R² gives

`R⁻⁴{σR²(q−m)+α[2q²+(m−6)q−3m(m−2)]}`.

The bracket polynomial factors as `(q−m)[2q+3(m−2)]`. Since the first variation vanishes, this linearization is the second variation; no additional area-density term remains. ∎

Volume preservation removes ℓ0. ℓ1 has zero eigenvalues (translations). All ℓ≥2 are strictly positive for the stated parameters, so the sphere is strictly stable modulo translations under small volume-preserving normal variations. This is a local stability result, not a uniqueness theorem for the full arbitrary-curvature/flux/topology problem. In particular orientation/fold directions remain rotationally degenerate. Neither occupancy/self-extent correlation nor boundary spinor conditions occurs in this restricted functional. Negative α produces high-ℓ instability; an ℓ cutoff would be a new regulator assumption.

For nonconstant fixed W and no bending, the volume Weyl contribution to the first variation is α_W Wf and to the normal-speed-flow second variation is `α_W(∂nW+HW)f²`. It is not the shape derivative of a boundary ∫W term. Tidal anisotropy, varying metric/W, native matter stress, compactification interfaces and actual spinor/endpoint boundary conditions require new coupled variations and are not solved by the round-sphere calculation. Existing box and occupancy counterexamples remain controls; no unique fold axis or sign is inferred.

## H. Standard Model status and continuation

- Native represented internal A and physical H: **OPEN**, not selected by commutator coupling or finite GFT.
- Gauge/quotient/hypercharge: earlier supplied-A4 conditional result retained; no native simultaneous physical action newly derived.
- Chirality/physical Dirac: three separate foundation spin/endpoint/continuum maps **OPEN**. Nonzero conditional finite D and one-forms are explicit, but their spectral intersection is now obstructed at every canonical four-factor module size under B2.
- Local/global anomalies: generic supplied-subspace calculations implemented; anomaly preservation through discarded sectors still mandatory.
- Higgs: actual conditional Ω dimensions4/8 distinguish one versus two independent endpoint doublets; a unique physical Higgs/potential is **OPEN**.
- Yukawa/masses/generations: exact Schur and C3-degeneracy constraints, not selected physical parameters or three generations.
- Spectral action/RG/continuum: finite projected group-field betas are not native physical spectral/AS dynamics; six independent physical continuum limits remain **OPEN**.

The highest-value next problem is no longer 'add more canonical edges to repair the four-complex-factor intersection': Theorem084.1 closes that route under its stated hypotheses. The explicit six-factor escape084.2 repairs Q but leaves an anomaly-allowed U1_X and a first-order obstruction to its apparently charge-allowed sterile mass. Task091 should determine whether an actual native invariant selects such a larger factor set and then removes/breaks the extra direction consistently, or test a justified different real form/representation/lift or modified spectral axiom, computing anomalies, Q, actual Ω¹ and mass blocks together. In parallel, select CFS internal dynamics that genuinely lift the constant-fibre degeneracy, construct independent foundation spin domains, and extend actual layer models beyond singlet finite controls.

Execution results, source links/method names, failures, frozen hashes and delivery integrity are recorded in the companion source audit, verification summary, path/layer matrix and next-session checkpoint. No unperformed test or remote action is asserted by this report.
