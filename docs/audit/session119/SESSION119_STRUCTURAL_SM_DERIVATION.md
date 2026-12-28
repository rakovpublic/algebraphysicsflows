# Session 119 — source-domain stabilizers, operator leakage and same-object boundary

## 1. Scientific conclusion and assumptions

The authorized CCDR/synthesis working core is assumed, unchanged. No empirical, cosmological, numerical-vacuum, RG or quantum-completion gate is introduced. The following are new conditional **algebraic consequences of the actual S118C1 source-generated module**, not a derivation of its physical admission:

1. The complete pointwise scalar and matrix-valued operator stabilizers are determined by the connected components of the label-vector matroid, not by the graph's connected components, vertex count or desired family number.
2. Exact leakage distinguishes an operator restriction from a mere compression. It gives a necessary-and-sufficient off-shell finite-jet comparison when a source operator and its domain are actually specified.
3. Restricting scalar coefficients to that multiplier algebra gives an exact moment image, kernel and cokernel. A connected matroid gives at most one visible coefficient profile, but this condition neither removes colored internal channels nor proves a physical scalar species theorem.
4. The multiplier algebra pulls back naturally under the actual source arrows. Dual coefficient pushforward generally does not preserve it. On the actual four-to-seven-vertex line refinement, even the **visible moment line**, not just its raw representatives, fails to be preserved.
5. The intrinsic dual-span metric makes the actual family restrictions coisometries, with explicit adjoints and kernel projectors. This is not a physical kinetic identification. Moreover, the pointwise multiplier algebra need not be a *-algebra for that metric; its intrinsic-unitary phase subgroup can be strictly smaller.
6. Smooth moving-span reduction has a precise leakage and connection transformation law, if a smooth parameter base and derivative are equipped. It does not manufacture a physical connection from a finite source arrow.

**T10688: `UNRESOLVED_FAMILY_SELECTION`.** Neither eligible-three with selected common [B] nor eligibility-preserving underdetermination has been proved. Full **S**, complete **S[E]**, and the full physical **A_source** are not established. The new results have **S_alg** scope.

All implementation/runtime claims are separately recorded in `VERIFICATION_S119.json`; the proofs below do not derive universal statements from finite examples.

## 2. Unchanged source authority and the actual dependency cut

The exact manuscript authorities are:

- `uploads/Synthesis_v3_9_EN(3).docx`, SHA256 `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`.
- `uploads/CCDR_v7_10_EN(1).docx`, SHA256 `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`.

Synthesis §21.2.4 prints `Tr f(D_CDT/Lambda) + <J psi,D_CDT psi>` and describes construction of D_CDT through the programme. This supplies neither a specified off-shell source configuration map into the released spinor cochains nor an actual closed/operator-boundary domain or normal-profile admission equation. The released `Session116SourceClifford` is explicitly an equipped pointwise first-jet comparison; `Session117FoldDescent` is explicitly an equipped normal-mode theorem, not D_CDT. S118C1 constructs Hom(span labels,W), not physical smallest-module admission. These precise declarations cannot be converted into an admission theorem by renaming their outputs.

Synthesis §21.2.2 retains three BZ direction classes under AD236. A map from those directions into three complete, independent admitted fermion factors and all six sector identifications remains required. Section 21.2.3's amplitude narrative is not a linear scalar species domain with an invisible-kernel exclusion theorem. CCDR §3.7.3 / synthesis §21.9.3 retain the oriented-fold/right-action commitment; the accepted independent product fold does not identify or gauge that internal action. No contradiction with these commitments is claimed.

Effective AD224–237 remain unchanged. In particular AD230–232 do not adopt new update, spectral-flag or universal-transporter laws; AD233–235 permit independently justified mathematical corrections, not target-shaped physical premises; AD237 does not promote an auxiliary metric/tensor. AD238 is unused. The precise earlier EL114-v1 eligibility predicate remains bound to its original immutable record; no rank test or new predicate replaces it.

The unproved source implication is concrete:

`authorized source state/action data -> actual off-shell field space and operator/domain/constraints -> comparison with the released cochain/generated module -> sufficient pre-rank eligibility and physical objects/arrows`.

Without that implication, a theorem about the stabilizer of U is not a theorem that physical fields equal U. This is an unresolved implication, **not** an empty-eligibility argument or a fixed-law independence proof.

## 3. Accepted parents and conventions

Reuse the accepted C1 construction with identical actual source/polarization parent. Let P be the 16-by-n matrix of nonzero native spinor labels. Choose its source-determined pivot columns C, and the pivot-normalized profile inclusion I and coordinate picker R. Thus

`P=C I^T`, `R I=1_r`, `D=1_n-I R`, `F=im I`, `U=W tensor F`, `r=rank P`.

All transposes in moment/odd coefficients are complex-bilinear transposes. A dagger denotes the Hermitian adjoint. R is a coordinate retraction, not an orthogonal projection or physical quotient. C has full column rank and G=C†C is positive definite using the existing native Hermitian metric. No physical kinetic selection follows.

For an actual source arrow f:K->L, J is its cochain pullback matrix and T=R_K J I_L. The accepted identity is `J I_L=I_K T`. Exact label preservation makes S_K a subspace of S_L, so T is surjective. No rank-losing arrow is discarded.

The old image-of-restriction diagonal coefficient law is retained only at its original hypotheses. Its registrar wording is scoped accordingly; no historical proof bytes are rewritten.

## 4. Theorem DOM119: complete scalar multiplier algebra

Define

`A_P={a in C^n : D diag(a) I=0}`.

This is exactly the set of pointwise scalar operators preserving F, not an imposed physical algebra. The displayed equation is a linear equation in a. Its matrix is

`A[(v,j),w]=D[v,w] I[w,j]`.

It is unital: diag(1)I=I. It is closed under products because two operators preserving F have a product preserving F. It is therefore a finite unital subalgebra of C^n.

There is a more precise direct description. Let p_j denote the pivot vertex for profile coordinate j. Since R selects pivots,

`(D diag(a) I)[v,j] = I[v,j](a_v-a_p_j)`.

Consequently a_v=a_p_j whenever I[v,j] is nonzero. Let ~ be the equivalence relation generated by those incidences. Then

`A_P = {a : a is constant on each ~ class} = im E ~= C^c`,

where E consists of the characteristic functions of its c classes. This proves necessity, sufficiency, completeness and the primitive idempotents without imposing a desired partition.

The same partition is the connected-component partition of the vector matroid of the nonzero columns of P. Indeed, each nonpivot column gives its fundamental circuit in the pivot basis; the nonzero pivot coefficients connect exactly the members of that circuit. Fundamental circuits generate the matroid component equivalence. Coloops form singleton components. The native labels are nonzero, so no unsupported treatment of loops/zero labels is needed. At a zero-label extension the equations still define an algebra, but the matroid interpretation must explicitly include loops and the physical domain must not be inferred by continuity.

**Implemented canonical recovery.** Compute a complete kernel basis K of A. Vertices v,w are equivalent iff their evaluation rows K[v,:] and K[w,:] agree. Equality is independent of the chosen kernel basis. The proof above shows that all characteristic masks lie in the kernel and separate unequal classes, so this row comparison recovers exactly E; it cannot merge distinct classes accidentally. The first representative of each class defines R_E with R_E E=1. The multiplier-domain defect is D_E=1-E R_E.

This algebra depends on all label relations, not graph connectivity. It is not the algebra generated by the profiles, and it does not require the profiles themselves to form an algebra. In particular a connected graph can have several label-matroid components.

## 5. Theorem LOC119: maximal pointwise internal stabilizer

Let g_v be arbitrary endomorphisms of W, acting pointwise on W-valued sections. Then

`g U subset U <=> for every internal entry (a,b), (g_v[a,b])_v belongs to A_P`.

**Proof.** Apply g to a section with just one internal basis direction b and one arbitrary profile I x. Its a component must again lie in F; this is exactly the scalar multiplier condition for entry (a,b). Conversely, if every entry preserves F, their finite sums preserve W tensor F. No irreducibility or physical gauging premise is used in this step.

Thus the maximal pointwise preserving algebra is `product_(components) End(W)`. For a faithful represented pointwise group action, its represented matrices must be constant on each label component. This does not force an underlying group element to be constant when the representation has a kernel, nor does it say that the maximal stabilizer is the physically gauged group.

The implementation factors its data: local entries form an n-by-256 matrix; the constraint is A times that matrix. Its reduced coefficient at family (i,j), internal (a,b) is

`K[(i,j),(a,b)] = sum_v R[i,v] g_v[a,b] I[v,j]`.

No dense 16r-by-16r representation is needed; an abstract dimension exceeding 64 is not rejected. The action on coordinates is `Z'[a,i]=sum_(b,j) K[(i,j),(a,b)] Z[b,j]`. If leakage is nonzero the invariant-domain action rejects the request rather than silently projecting it.

## 6. Theorem LEAK119: restriction, compression and off-shell jets

For any raw scalar source operator B:C^n->C^n define

`K_B=R B I`, `L_B=D B I`.

The exact decomposition is `B I=I K_B+L_B`. Hence B preserves F iff L_B=0. If it preserves F, K_B is the unique intertwining restriction: multiply BI=IX by R to obtain X=RBI. A compression always exists, but is not an invariant restriction when L_B is nonzero.

For arbitrary B,C,

`K_(CB)-K_C K_B = R C D B I = R C L_B`.

This follows by inserting `1=IR+D`. Thus compression is not an algebra homomorphism on arbitrary raw operators. If B preserves F, the displayed product defect vanishes for every C; if both preserve F their restrictions compose. The implementation returns actual raw/reduced/leakage matrices and composes only on identical parents. The unweighted scalar graph Laplacian used as a diagnostic is built from the actual incidence edge list. Its counting adjoint is not the source's L-valued metric differential, a new physical Dirac operator, or a kinetic law.

**Constant-domain first-order corollary.** Suppose an actual differential operator is specified on sections over a smooth spacetime patch,

`D_src=sum_mu B^mu(x) partial_mu + C(x)`,

with a constant finite profile inclusion I. It maps every smooth off-shell F-valued field into F iff

`D B^mu I=0 for each mu`, and `D C I=0`.

At an interior point, arbitrary values and first derivatives of a smooth test field can be prescribed independently using a compactly supported bump times an affine polynomial. Therefore these conditions are necessary coefficient by coefficient, not merely on solutions of D_src psi=0. They are sufficient by direct substitution. The reduced operator has coefficients R B^mu I and R C I. An operator-domain equivalence additionally needs the specified Sobolev/boundary domains to be carried bijectively; a pointwise jet calculation cannot supply that statement.

For a moving inclusion I(x), the correct equations become

`D B^mu I=0`, `D(sum_mu B^mu partial_mu I + C I)=0`.

The reduced zeroth-order term includes `R sum_mu B^mu partial_mu I`; omitting it is not a valid operator comparison. These are useful exact reductions once the actual source operator is defined. No desired-kernel operator is introduced here.

## 7. Theorem MOMDOM119: coefficient image and invisible directions

Use the accepted moment map M with entries `M[(i,j),v]=I[v,i] I[v,j]`, i<=j. Under the mathematically derived multiplier-domain restriction ell=E b,

`Y=M E b`.

Let V=ME. Then the exact sequence is

`0 -> ker V -> C^c -> im V -> 0`.

A complete basis of ker V and of im V is computed; a left-nullspace matrix Q_V gives `im V=ker Q_V`. Here equality follows from complete finite-dimensional elimination and rank-nullity, unlike the unrelated assertion im M=ker(purity quadrics).

For connected label matroid c=1, V is the single column M1. If it is nonzero, the visible coefficient image is one-dimensional and the multiplier-to-coefficient map is injective. If M1=0, the whole one-dimensional multiplier domain is invisible. Nonzero complex labels alone do not rule that out: for abstract rank-one labels p,ip, pivot-normalized I=(1,i)^T, `I^T I=0`. This is an adverse complex-linear example, not a released physical countermodel or an authorized new source object.

On the actual real line/plane label charts, a nonzero column I has a positive sum of real squares, so M1 is nonzero. This is a statement about those charts, not a physical scalar admission law or a conversion of transpose into adjoint.

For c>1, different component columns of V can also have linear relations; the full kernel is retained. More generally, if a genuinely sourced coefficient domain is im E_phys, the correct visible count is rank(M E_phys), and the invisible scalar directions are ker(M E_phys). No argument from a nonzero operator image alone removes those fields from a source action containing other kinetic or potential terms.

A family-only restriction acts identically on every internal native-vector channel carrying that profile. It cannot distinguish color from weak components. Even a proved one-dimensional family-profile image is not a proof of one physical complex weak doublet without actual internal-channel, reality, linear species-domain and exclusivity laws.

## 8. Theorem ARR119: natural multiplier pullback is not dual coefficient naturality

For an actual exact-labelled injective source arrow f:K->L, the accepted JF_L=F_K is surjective onto F_K. If a_L preserves F_L, then

`diag(J a_L) J I_L = J diag(a_L) I_L`.

The right side is in F_K. Surjectivity therefore proves J a_L belongs to A_K. The induced multiplier algebra map is

`U_f=R_EK J E_L`, with `E_K U_f=J E_L`.

This is an algebra pullback, including its unit and products. Composition follows from the actual underlying source-arrow composition and the displayed inclusion identity; no new path category or deleted arrow is needed.

The coefficient law has the opposite variance: ell_L=J^T ell_K. For multiplier coefficients it preserves the raw restricted domain exactly when

`D_EL J^T E_K=0`.

The implementation returns this defect, not an assumed covariance flag. Because J is an injective-vertex pullback, J^T is zero extension on coefficients. Zero extension is not a unital algebra pullback.

**Exact component criterion.** For this exact-labelled injective category, dual pushforward preserves the entire multiplier domain iff the vertex image is a union of complete target matroid components. Necessity follows by pushing the source unit: its support indicator must be constant on every target component. For sufficiency, restricting a representable matroid to a union of complete components preserves each such component and introduces no relation between distinct ones; therefore every source component mask extends to a target component mask. This is a mathematical criterion on these actual arrows, not a physical criterion selecting which arrows are allowed.

Raw-domain failure alone need not imply visible-domain failure, since a raw discrepancy can lie in ker M_L. The stronger and exact visible test is

`Q_VL M_L J^T E_K=0`, where `V_L=M_L E_L`.

This is necessary and sufficient for the pushed coefficient image to lie in the target restricted visible image. Both defects are returned separately.

### Actual rank-preserving line refinement: failure survives invisible quotients

For the coarse labels p(t)=1+t e12 at t=0,1,2,3, the pivot-normalized row is I_K(t)=(1-t,t). For the fine labels at t=0,1/2,...,3 it is I_L(t)=(1-2t,2t). Both matroids are connected, and

`T=[[1,0],[-1,2]]`.

The unit-profile coefficient matrices are

`Y_K(1)=[[6,-8],[-8,14]]`,

`Y_L(1)=[[56,-70],[-70,91]]`.

The actual dual push gives

`T^T Y_K(1) T=[[36,-44],[-44,56]]`.

This is not a scalar multiple of Y_L(1): comparing diagonal entries gives `36*91-56*56=140 != 0`. Thus the candidate one-profile restriction is not preserved **even after passage to the exact coefficient image**, although the fermion-family rank remains two and the family map is an isomorphism.

This rules out this proposed all-arrow coefficient restriction; it is neither a one-Higgs no-go nor a proof of physical underdetermination. It also shows why equal source spans, intrinsic isometry and a local constant multiplier do not by themselves solve scalar-source naturality.

## 9. Theorem MET119: intrinsic coisometry and its exact limits

The family metric on S* in the chosen coordinates is `H=G^(-T)` with G=C†C. An actual source arrow identifies S_K isometrically with a subspace of S_L using the native metric; the induced dual restriction T:S_L*->S_K* is a coisometry. In coordinates its metric adjoint is

`Tstar = H_L^-1 T† H_K`,

and `T Tstar=1_K`. Consequently

`Pker=1_L-Tstar T`

is idempotent, H_L-self-adjoint, and has image ker T. It is the intrinsic orthogonal projector onto the discarded dual directions. When ranks agree, Tstar is T^-1 and T is an isometry. This extends the accepted analytical corollary to explicit adjoints and kernel projectors; the corollary itself is not reclassified as having been part of the old 347 finite identities.

A proof avoiding coordinate assumptions is to decompose S_L orthogonally as S_K plus its orthogonal complement. In dual orthonormal coordinates restriction is [1 0], its adjoint is the inclusion, and the formulas follow. Conjugating into the actual C/R coordinates gives precisely the H formulas above. This proof covers every actual exact-labelled arrow, not just the selected finite examples.

Counting-profile metric I†I and bilinear I^TI are different. I†I changes when more labels are sampled; I^TI may even be degenerate over C. Neither is promoted to physical kinetics. H is intrinsic to the native source span, but the physical source kinetic pullback is still an unproved identification.

### Intrinsic-unitary multipliers can be fewer than counting-unitary multipliers

The component masks act diagonally on pivot coordinates: K(a)_jj=a_(component(p_j)). The counting metric I†I is block diagonal for the matroid partition, since profiles of distinct components have disjoint vertex supports. Thus all independent component phases are counting-unitary.

For the intrinsic metric, a phase tuple u preserves H iff `conj(u_c) u_d H_ij=H_ij` whenever i is in component c and j in d. Positivity of each diagonal block forces |u_c|=1; a nonzero cross-block entry forces u_c=u_d. Hence independent phases are indexed by the connected components of the graph of nonzero H cross-blocks. Equivalently the real phase generators h satisfy

`H_ij(h_(component(p_j))-h_(component(p_i)))=0`.

The implementation derives exactly these equations. Their complex kernel is the complexification of the real equality-constraint space, so its complex dimension equals the number of independent real U(1) phases. This is not an inference from an arbitrary complex kernel of general real equations.

The actual TWO source (catalogue 2) illustrates the distinction analytically. Its labels are 1, 1+e12, 1+e34, 1+2e12. The vector 1+e34 is a coloop, separate from the component generated by the other three. Nevertheless its native inner product with 1 is nonzero. The direct sum of the two label-component spans is not orthogonal, so their independent phases do not preserve the intrinsic metric; only their common phase does. Thus the pointwise stabilizer algebra is not automatically a native *-algebra or physical gauge algebra.

## 10. Moving source spans: derivative leakage, gauge law and curvature

This section is analytical, not a registered new smooth source category. Suppose a smooth constant-rank source family and a smooth full-column-rank inclusion I(x) into an equipped trivial Hermitian bundle are actually given. Let R(x) be a left inverse and D=1-IR. For a field s=I f,

`d s = I(d f + R dI f) + D dI f`.

The final term is the normal leakage. It vanishes for every f exactly when the trivial derivative preserves the subbundle; one cannot omit it by calling R dI a connection. The compressed expression A=R dI transforms under a frame change I'=I b, R'=b^-1 R as

`A'=b^-1 A b+b^-1 db`.

This proves an induced connection law **after** a derivative, smooth base and splitting are equipped. A finite family restriction T, a coisometry or a Frame alone supplies none of these data.

For the orthogonal choice R=(I†I)^-1 I†, P=IR is the orthogonal projection. Its induced curvature is

`F_A=dR (1-P) wedge dI`.

Indeed d(RI)=0 implies dR I=-R dI=-A; expanding dA+A wedge A gives dR wedge dI+R dI wedge R dI, equal to the displayed formula. A constant ambient Hermitian metric makes this induced connection metric-compatible, but generally curved. Trivial composition of finite fixed-span transition maps is therefore not a physical flatness theorem. Rank jumps require strata and do not define one vector bundle across the jump.

No spacetime manifold, smooth family, ambient derivative or physical connection has been added to the authorized core by this analytical calculation.

## 11. Fermionic variation, boundary data and scalar species

For odd finite coordinates psi and an even coefficient matrix A, only A^-=(A-A^T)/2 contributes to `S_f=1/2 psi^T A psi`. Writing the variation with delta psi to the left gives

`delta S_f = delta psi^T A^- psi`.

This follows directly from psi_i delta psi_j=-delta psi_j psi_i. For differential operators the transpose is the formal transpose including integration by parts and the actual boundary pairing, not simply a pointwise transpose. A source action must specify a pairing/density, operator and boundary domain before its formal variation can be identified with a physical Euler-Lagrange equation.

Even when that equation is known, its solution space is on-shell; it does not by itself define which off-shell species were admitted. A vanishing mass or Yukawa coefficient does not erase the corresponding field. Likewise the bosonic trace has no odd field degree and cannot produce this fermionic bilinear by expanding a bosonic heat coefficient. A finite spectral trace and an asymptotic local heat theorem remain distinct.

The accepted charge-tensor exchange theorem is reused only in its symmetric-internal-beta/alternating-Lorentz channel. No zero same-chirality Dirac scalar overlap is used to annihilate that surviving odd channel. No new odd-field convention, Lorentzian Majorana-Weyl shortcut or signature change is introduced.

## 12. Same-object assembly and independent original questions

| Required implication | Current exact outcome |
|---|---|
| Authorized source -> physical off-shell carrier/operator/domain | Unproved; action schematic is not the admission/domain map |
| Physical carrier -> admitted U or another sourced subquotient | Unproved; maximal stabilizer of the candidate U is now exact |
| Sufficient pre-rank eligibility and physical nonemptiness | Unproved; no empty-category or catalogue-address substitute |
| Uniform physical rank three and selected common [B] on every required arrow/sector | Unproved; actual rank-loss arrow retained |
| Physically gauged compact group, marking and coupled right-action fold | Existing represented/algebraic comparisons reused, source identification unproved |
| Same-object ordinary Weyl/J/reality/metric/kinetic/domain/mirror theorem | Conditional equipped components exist; physical source-domain comparison unproved |
| One independent complex weak doublet | Unproved; multiplier-domain candidate has exact image/kernel and fails actual refinement naturality even visibly |
| Actual Yukawa/neutral/gauge-kinetic/potential source image | Unproved; constrained moment image is not generic SM parameter freedom or full A_source |
| Required simultaneous source/global bundles/lines/connections/domains/action coverage | Unproved; finite coisometry and supplied gluing do not supply physical global data |

The strongest new completed statements are DOM119, LOC119, LEAK119, MOMDOM119, ARR119 and MET119, with the stated analytical moving-span and odd-variation reductions. These are **S_alg**, not a complete equipped physical S[E]. The implication from an actual supplied physical source law satisfying these comparison conditions remains conditional. No physical input flag is used to turn it into a theorem.

Separate original outcomes:

- **Original full P7:** remains `UNREPAIRED15:0/DNT`; the original source/PARENT/output descent and required coverage have not been repaired by these candidate-module maps.
- **Original fixed-(A,J) AD150:** the accepted `12n <= rank_C(L+R-LR) <=24n <32n` for n>0, including its allowed entangled-J class, remains unchanged. No new D, stage or A/J swap repairs it.
- **Native AD229 induction:** unproved. Exceptional nonuse is not native induction or equipment elimination.
- **Completed-S-only equipment elimination:** not established, since S is not established. Reused or unused equipment has not thereby been discharged.

## 13. Useful accelerators and what was not done

The accepted generated module, moment maps, intrinsic-metric corollary and actual arrow category were reused rather than rebuilt as a physical selector. Off-shell jets gave exact necessary-and-sufficient leakage conditions without an on-shell PDE gate. Factored local matrices avoided dense tensor caps. The exact moment image/cokernel distinguished raw-domain from visible-domain failure. Correct dual variance produced the actual refinement obstruction. The intrinsic metric removed a counting-metric objection while exposing a separate *-compatibility issue. A single existing owner and normal typed transfer route serve the entire theorem family.

No second registry/arithmetic/Clifford/Dirac/normal solver, exceptional census, anomaly replay, chosen rank-three projector, three supplied seeds, source-independent linking tensor, one-Higgs adoption, invented author answer or manuscript amendment was made. No new empirical prerequisite was added. Accepted predecessor constructors can retain their inherited internal consistency checks; those are disclosed runtime dependencies, not newly counted theorems.

The 1,024 initial clauses and 1,172 inherited obligations remain preserved in the exact-reference ledger. A theorem discharges only the explicitly scoped algebraic subclaims it entails. Administrative preservation, implemented maps, runtime acceptance and the unproved original physical implications are not pooled.

## 14. Admission directions: an exact sufficient comparison, not a minimality adoption

A source-generated module is minimal among linear invariant spaces containing its seed. This universal property gives a containment in the opposite direction from a physical exclusion theorem. If an actual physical off-shell linear domain V_phys contains a source-specified odd comparison of the seed and is closed under the justified constant full matrix algebra, then U is contained in V_phys. It does **not** follow that V_phys is contained in U. The seed itself is currently an even background label; no odd physical comparison is silently supplied.

A precise sufficient comparison would consist of two independently sourced statements:

1. A source field map admitting the entire generated orbit into V_phys (for example, the just-described odd-seed comparison and closure).
2. Every admitted physical section obeys the actual source-label relations: writing X for its 16-by-n coordinate matrix, `X N=0`, where the columns of N span ker P.

The second condition implies every row of X is in the row space of P, equivalently in the transpose of F; hence V_phys is contained in U. The two conditions together give V_phys=U and the existing evaluation/inverse. Neither condition selects rank three, and neither is currently derived from the source action schematic. This is a useful exact comparison cut, not a request to adopt either statement as a new physical law.

If source constraints really commute with every internal matrix unit, their kernels are W tensor a family space by the existing Morita/matrix-unit argument. This can reduce a genuine source equation; it does not establish that the physical source algebra is the full matrix algebra. If instead only marked GSM stability is justified, six independent sector multiplicity spaces and actual linking tensors remain necessary. The maximal pointwise stabilizer found here is a property of a specified U, not evidence that any physical source law has that algebra.

For completeness, the full raw scalar idealizer `{B:BF subset F}` fits the exact split sequence

`0 -> {B:B I=0} -> {B:D B I=0} -> End(F) -> 0`,

where the final map is B->RBI and an algebra section is k->I k R (not a unital section into End(C^n) unless F is all of C^n). In an adapted decomposition C^n=F plus ker R, the idealizer consists of upper-block-triangular matrices. Its dimension is `n^2-r(n-r)`, and the annihilator kernel has dimension `n(n-r)`. This makes explicit how many raw extensions share a reduced operator. None is selected as D_CDT by the reduced matrix alone.

## 15. Rescaling weights: scalar multipliers are not automatically coefficient sections

This section tests covariance under a hypothetical independently rescaled-label extension; those rescalings are **not registered native arrows** in the released exact-label category.

Let P'=P Lambda with Lambda=diag(lambda_v), all lambda_v nonzero, and let Lambda_p contain the pivot scalings. Then

`C'=C Lambda_p`, `I'=Lambda I Lambda_p^-1`, `R'=R`.

The multiplier algebra is unchanged because diagonal multipliers commute with Lambda. In particular its component masks and its unit remain unchanged. But preserving the bilinear source contraction under the corresponding field scaling requires coefficient weights

`ell'=Lambda^-2 ell`,

and gives `Y'=Lambda_p^-T Y Lambda_p^-1`. Thus a canonical multiplier unit is not a canonical scalar coefficient section of the required quadratic dual weight.

The largest subspace of A_P preserved by **all independent** Lambda^-2 consists exactly of the singleton-component masks. Indeed any nonzero constant value on a component containing distinct vertices can be made nonconstant by rescaling just one of them. Singleton masks are preserved. On a connected multi-vertex line or plane this common invariant subspace is zero. This is a scoped obstruction to a proposed projective/ray-covariant multiplier-coefficient law, not a statement that the current physical source category is projective or that physical Higgs fields are absent.

A Hermitian normalization does not repair the complex-bilinear weight: `1/||lambda p||^2=|lambda|^-2/||p||^2`, whereas the coefficient needs lambda^-2. A phase lambda=e^(i theta) leaves the norm unchanged and contributes e^(-2i theta) to the required bilinear coefficient. A compensating line/density or actual source phase law must therefore be proved or explicitly retained; no new metric or family symmetry is adopted here.

## 16. Invisible scalar kernels: complete action-descent criterion

Let E_phys be an actually admitted scalar species space and B:E_phys->O its Yukawa/operator coefficient map. Knowing that im B is one weak doublet only proves a visible-copy statement. Let K=ker B. To replace E_phys by E_phys/K physically, the **entire** specified source functional must descend, not only B.

For a differentiable functional on a connected linear configuration space, descent along E_phys->E_phys/K is equivalent to invariance `S(e+k)=S(e)` for every e,k, equivalently to vanishing of every directional derivative along K. Necessity follows by differentiating a constant fibre; sufficiency follows by integrating the derivative along the line e+t k. Boundary/operator-domain preservation must also hold in a field-theoretic application.

For a polynomial action the criterion is exact coefficientwise: after polarization, every multilinear action coefficient must vanish whenever any one of its arguments lies in K. For a quadratic kinetic/potential form this means K is in its radical; for a quartic coefficient it must annihilate K in every slot. A nonzero positive kinetic form on K prevents this quotient even if every Yukawa coefficient vanishes there. Integrating out a massive scalar is a different effective construction with its own hypotheses; setting its coupling or field to zero is not representative-independent quotient descent.

Consequently the present restricted moment kernel is retained, and no physical species are deleted. This supplies an exact test for a future actual source scalar action, but it does not repair original P7 parent/output descent or provide the missing physical scalar law.

## 17. Natural visible profiles as ambient tensors

There is a useful analytical source-arrow formulation beyond raw representatives. Interpret a symmetric family matrix Y_K as the ambient tensor

`q_K=C_K Y_K C_K^T in Sym^2 W`.

Since C_K=C_L A_f for the actual inclusion of source spans and T_f=A_f^T, the coefficient congruence law `Y_L=T_f^T Y_K T_f` is equivalent to `q_L=q_K`. The map Y->CYC^T is injective: applying the existing left inverse L on both sides recovers Y. This equivalence therefore loses no coefficient information.

For each source object let Q_K be the actual ambient image `span{p_v p_v^T}`; for the multiplier restriction replace it by `span{sum_(v in component c) p_v p_v^T}`. Over a connected comparison diagram, a strictly coherent nonzero visible coefficient is exactly a nonzero ambient tensor in the intersection of these Q_K. A coherent projective one-profile line requires a selected line in the same intersection, with its scalar transition law retained. If the intersection is nonzero, that is existence, not uniqueness or source selection; a distinguished tensor or a source law is still needed.

The proof is direct: every arrow identifies the two ambient tensors; connectedness propagates equality along the underlying diagram. Conversely a tensor in every image has unique coordinate representatives at each object and these satisfy every arrow congruence. This covers actual relation squares without inventing a free category or treating dimension agreement as naturality.

For the actual coarse/fine multiplier lines of §8 the intersection is zero, since their nonzero generators are not proportional in their common source span. This independently explains the visible-domain defect. For the unrestricted source envelopes the same conclusion does **not** follow: both contain individual source-label squares, so failure of the multiplier subdomain is not failure of every possible natural coefficient construction. Selecting a shared label or profile, choosing a distinguished base object, or supplying an extra metric/reality law would change the equipment; none is adopted as a physical Higgs selection here.
