# Session118 continuation 1 — source-generated modules and their actual coefficient image

## 0. Result and boundary

This continuation constructs a **source-defined complete internal-spinor module**, rather than selecting a desired quotient or interpreting a source count as families. For the actual source-label matrix \(P_K=(p_v)\), its module is

\[
\boxed{U_K=\{A P_K:A\in\operatorname{End}(W)\}
\simeq\operatorname{Hom}(S_K,W)=W\otimes S_K^*,\qquad
S_K=\operatorname{span}\{p_v\}\subset W.} \tag{CYCLIC118}
\]

Here \(W=S^+\), dimension16, is the released native internal spinor, not a spacetime Weyl module. This is the smallest module containing the actual label section under the **released constant internal Spin action**. Its multiplicity is derived: \(r_K=\operatorname{rank}P_K\). No caller supplies a family space, rank3, scalar-copy law or common identification.

This produces a new positive algebraic three-copy example on the actual `CX-PLANE`, an actual refinement-invariant two-copy example on the line sources, a source-selected common factor on span-preserving arrows, and exact non-diagonal but constrained interaction coefficients. It also exposes a substantive scalar-copy issue: the unrestricted coefficient envelope has \(h_K\ge r_K\) visible copies of each allowed vector-coefficient representation, not automatically one weak doublet.

**These are new S_alg subtheorems.** Physical admission/minimality of this generated module, sufficient physical eligibility of its source configurations, native uniform rank3, physical gauging/operator identification, physical scalar-channel/copy/exclusivity laws and the full source-functional comparison are not proved. Full S, a new complete S[E], native AD229 induction and completed-S-only dependency elimination remain unproved. T10252 remains `UNRESOLVED_FAMILY_SELECTION`. The unchanged authorized working core is assumed; no empirical gate is introduced.

The previous Session118 delivery remains immutable at `dfbfc4a5b577bf18a0c27de9e2f0a6dc48c78519`. Its failed K0 and accepted L1 records are not replaced. Current finite controls, once run, belong to a separate continuation epoch and a separate verification overlay.

## 1. Actual primitives and the algebra-generation theorem

Fix an actual finite labelled source K from the released S109 parent. Its nonzero pure labels \(p_v\in W\) give \(P\in\operatorname{Mat}_{16\times n}(\mathbb Q(i))\). The native raw linear field carrier is \(C^0(K;W)\cong\operatorname{Mat}_{16\times n}\). A physical admissible state space is **not** identified with that raw carrier.

The released `Session109SourceMultiplicity.Spinor` supplies the actual45 skew-Hermitian generators, their native action and scalar Schur commutant. Those inherited results are inputs, not a new Lie/Clifford census. Let A be their unital associative matrix image. Over C it is *-closed and hence semisimple. The finite-dimensional *-algebra/Burnside structure theorem gives
\(A=\bigoplus_i\operatorname{End}(E_i)\otimes1_{m_i}\), with commutant \(\bigoplus_i1\otimes\operatorname{End}(\mathbb C^{m_i})\). Scalar commutant forces one summand and m=1. Therefore \(A=\operatorname{End}(W)\). This imports ordinary mathematics, not a new physical law. Since all defining matrices are Gaussian-rational, extension of scalars preserves their linear span rank; the Gaussian-rational image already has dimension256. No256-word or matrix-unit closure census is run.

The cyclic module of the actual seed P is consequently \(AP\). A field X lies in it exactly when every scalar row of X annihilates \(\ker P\). Indeed X=AP implies X annihilates kerP. Conversely X defines a well-defined linear map \(S_K\to W\) by \(Pz\mapsto Xz\), and every such map extends to W. Thus
\[
AP=\{X:X\ker P=0\}\simeq\operatorname{Hom}(S_K,W).
\]
This is an actual module quotient \(\operatorname{End}(W)/\{A:A|_{S_K}=0\}\), not an arbitrary matrix-injection prescription. Every invariant subspace containing P contains this cyclic module, and this module is invariant and contains P. Its minimality is therefore proved.

**Scope of minimality:** the smallest native-action module containing P exists mathematically. Nothing here says the physical fermion domain is the smallest such module. Nor does the argument replace the full internal action by the physical gauge algebra without checking the difference; §7 does exactly that comparison.

## 2. Concrete source-derived maps

Write \(r=\operatorname{rank}P\). RREF gives a unique row-space basis B, with pivot vertex addresses \(j_1,\ldots,j_r\). Define
\[
I=B^T\in\operatorname{Mat}_{n\times r},\quad
R_{sv}=\delta_{v,j_s},\quad D=1-IR,\quad C=PR^T.
\]
Then
\[
RI=1_r,\quad D^2=D,\quad\ker D=\operatorname{im}I=F_K,\quad
P=CI^T,\quad F_K=\operatorname{im}(P^T)=S_K^*\text{ evaluated on the labels}.
\]
If N has columns a basis of kerP, then \(N^TI=0\), \(\dim F_K=r\), and \(\operatorname{rank}D=n-r\). The code returns P,I,R,D,N,C, not just these dimensions.

For factor coordinates \(Z\in\operatorname{Mat}_{16\times r}\), the evaluation and complete inverse are
\[
\operatorname{ev}(Z)=ZI^T,\qquad
\operatorname{ev}^{-1}(X)=XR^T\quad\text{when }XD^T=0.
\]
Set \(L=(C^\dagger C)^{-1}C^\dagger\). Since C has full column rank, LC=1. The derived algebra representative \(A_Z=ZL\) obeys \(A_ZP=ZI^T\), demonstrating reachability of **every** claimed factor coordinate. L is an auxiliary splitting of a known finite-dimensional map. It is not declared a physical metric, kinetic operator, natural lift or new source law.

All results and coefficient/arrow/marked-sector objects have private constructors. Requests bind identical actual source and polarization parents. The single new public operation is `source-generated-family-s118-c1`, on the existing S115→116→117→118 owner. No second owner, registry, arithmetic, normal, Clifford, Dirac, Frame or bundle/path engine is introduced.

## 3. Actual source arrows, refinements and common factor

For an existing label-preserving source arrow f:K→L, let \(J_f=f^*\) denote its actual cochain matrix, shape n_K×n_L. Exact label preservation gives
\[
P_K=P_LJ_f^T,\quad S_K\subseteq S_L.
\]
The induced family map is the actual restriction of linear functionals:
\[
T_f=R_KJ_fI_L:F_L\longrightarrow F_K,\qquad
J_fI_L=I_KT_f.
\]
It is surjective: any functional on the subspace S_K extends to S_L. Consequently \(r_K\le r_L\), its kernel has dimension r_L−r_K, and factor fields pull back by \(Z_L\mapsto Z_LT_f^T\). The evaluation/source square commutes exactly.

For composable arrows, \(T_{gf}=T_fT_g\), with the existing source-arrow composition. No independent path engine is used. If ranks agree, \(S_K=S_L\) as **actual subspaces of the same native W**, and T is an isomorphism. Thus each connected span-preserving part of this exact-labelled source category has a source-selected common factor \(S^*\), with identity abstract restriction; all loop transports there are identity. An externally chosen B is unnecessary **for this module at this scope**.

This gives a geometric reason for refinement invariance: adding labels already in the old linear span does not change the generated module. Actual `CX-LINE4`→`CX-LINE4-REF`, vertex addresses `[0,2,4,6]`, changes n=4 to7 while leaving r=2. In the source-derived pivot bases its nontrivial family matrix is
\[
T=\begin{pmatrix}1&0\\-1&2\end{pmatrix}.
\]

This is not a physical eligibility selector. The actual `CX86-TRI`→`CX-TWOLINE` arrow, addresses `[0,1,3]`, has r_K=2 and r_L=3: its family map has a genuine one-dimensional kernel. Rank3 alone is therefore not preserved by all actual source restrictions. Restricting the category to span-preserving arrows is a valid algebraic comparison, **not** a proof that physical source arrows may be discarded to enforce three.

## 4. Connected NPU source components give r=2, not3

Use the inherited NPU propagation theorem only at its stated hypotheses. On a connected component with an A1 edge and NPU at every vertex, there is one isotropic3-space N contained in every annihilator L_v. Hence \(c(N)p_v=0\) for every label.

By native orthogonal geometry, choose coordinates N=span(f_3,f_4,f_5). The three contraction equations on \(\Lambda^{\mathrm{even}}\mathbb C^5\) leave precisely
\[
\{w:c(N)w=0\}=\operatorname{span}\{1,e_{12}\},\quad\dim=2.
\]
An actual A1 edge has nonproportional labels, so their span already has dimension2. Therefore \(S_K\) has dimension exactly2 on this component. The new cyclic internal-spinor module has **two** complete algebraic factors. This does not promote NPU to a new physical premise, assert physical fermions equal this module, or prove an SM no-go.

For three or more distinct projective labels on this pencil, their quadratic moments span \(\operatorname{Sym}^2\mathbb C^2\), dimension3: a nonzero homogeneous binary quadratic cannot vanish on three distinct projective points. Thus the same source gives **r=2 linear-family dimension and h=3 quadratic-coefficient dimension**. Those two numbers must not be interchanged. Disconnected components with different N need not share a common two-dimensional source span; isolated vertices are not silently assigned an A1 edge.

## 5. Exact interaction image, not an algebra-closure requirement

Let \(\beta: \operatorname{Sym}^2W\to V_{10}\) be the released native polarization, matrices \(\beta_a\), in its fixed native Spin/ordered-volume trivialization. For a source coefficient envelope \(\ell=(\ell_{v,a})\), restricting the actual pointwise tensor to U gives
\[
\boxed{Y_a=I^T\operatorname{diag}(\ell_{:,a})I.} \tag{MOMENT118}
\]
This is usually non-diagonal. It is not an arbitrary fitted symmetric family matrix.

Index symmetric pairs by i≤j. The code returns the exact quadratic moment matrix
\[
M_{(i,j),v}=I_{vi}I_{vj},\quad h=\operatorname{rank}M,
\]
its kernel, image basis and all symmetric output coordinates. The internal-family coefficient map is id_{V*}⊗M. Its image dimension is10h and its kernel dimension10(n−h). The native β dual map is injective, so these dimensions also describe the full odd coefficient image when the retained charge form is nonzero. On an empty folded zero sector the odd operator image is instead0, as the actual maps retain explicitly. There is no generic-Sym² replacement. Since I at the pivot vertices has rows e_s, the image contains the r independent diagonal squares. Therefore
\[
r\le h\le\min(n,r(r+1)/2).
\]

There are additional necessary source-purity relations. Put \(H_a=C^T\beta_aC\), and form Q with diagonal entries H_a,ii and off-diagonal entries2H_a,ij. Then
\[
QM=0
\]
because each actual source label is pure: \(\beta(p_v,p_v)=0\). These relations need not describe the whole image. The implementation returns the actual imM, not merely kerQ.

### Actual rank3 example and correlated off-diagonal coefficients

`CX-PLANE` has labels \(1,1+e_{12},1+e_{13},1+e_{12}+e_{13}\). They span3, without a supplied K3. Its pivot-coordinate inclusion is
\[
I=\begin{pmatrix}1&0&0\\0&1&0\\0&0&1\\-1&1&1\end{pmatrix}.
\]
For each vector coordinate, writing its four raw weights as a,b,c,d,
\[
Y=\begin{pmatrix}a+d&-d&-d\\-d&b+d&d\\-d&d&c+d\end{pmatrix}.
\]
Thus h=4 and \(Y_{01}=Y_{02}=-Y_{12}\). All source-span spinors here are pure, so Q=0, yet the coefficient image is only four-dimensional inside six-dimensional Sym²C³. Purity constraints alone would therefore overestimate it. `CX-TWOLINE` also has r=3 but has a different source-span purity relation; equal rank is not a physical equivalence theorem.

The folded odd coefficient block for family pair s,t is
\[
A_{st}=C_\epsilon\otimes\sum_a(Y_a)_{st}\beta_a.
\]
The actual restricted Lorentz charge form C_epsilon is antisymmetric, β_a and Y_a symmetric, so \(A_{st}^T=-A_{ts}\). The full field is factored as spin2⊗internal16⊗familyr. No dense32r matrix is constructed. A nonzero off-diagonal32×32 block is compared directly with the raw source sum; this is an exterior² coefficient map, not evaluation of a commuting field against itself.

For an actual source arrow, dual coefficients push by \(\ell_L=J_f^T\ell_K\). The exact comparison is
\[
Y_L=T_f^TY_KT_f.
\]
This is duality of existing finite maps, not an assumed physical integration measure or functional.

### What this says about scalar copies

If, additionally, the full raw coefficient envelope were physically admitted, every allowed vector-coefficient representation H would have visible image \(H\otimes\operatorname{im}M\): h copies of H. In particular the plane's r=3 fermion-module example has h=4, **not one**, visible weak-doublet coefficient copies in that unrestricted envelope. In general h≥r. A one-doublet physical law must restrict its actual source coefficient domain to a suitable profile line and address any invisible kernel; the generated matter module does not do that.

Moreover the moment map acts on the family factor, not the native V10 factor. A family-only constraint cannot remove colored coefficient channels while preserving a weak channel with the same admitted profile. A genuine source internal-channel/marking law is still required. These are exact statements about the envelope and its hypothetical full admission, not a claim that the physical scalar field content has now been found or excluded.

## 6. Multiplication, labels and phase covariance

A nonzero product defect does **not** invalidate tensor restriction. Explicitly the code returns
\[
D\big((Iu)\cdot(Iv)\big),\qquad D1.
\]
There is no requirement that a fermion multiplicity space be a pointwise algebra. The actual bilinear tensor can land in V10⊗Cⁿ and be paired with source coefficients as above. No unnecessary multiplicative-closure gate is imposed.

Nevertheless, if one demands that an algebra contain all these source-generated profiles, it generally restores raw multiplicity. Distinct nonzero exact labels make F separate vertices and have no common zero. Choose a linear functional whose values h_v on the labels are nonzero and pairwise distinct; the excluded functionals are finitely many proper hyperplanes. The profiles h,h²,…,hⁿ form an invertible Vandermonde system. Thus the **nonunital** algebra generated by F is already all Cⁿ. This is a proved consequence, not an imposed physical algebra law.

The construction uses actual labelled vectors, not an unnoticed projective normalization. Under independent nonzero label rescalings \(P'=P\operatorname{diag}(\lambda_v)\), the abstract span S is unchanged, while F and raw evaluated fields transform by diag(lambda). A ray-intrinsic statement is Hom(S,W) evaluated in Hom(Cp_v,W); choosing p_v trivializes those lines. A paired bilinear density transforms with lambda_v², so its dual coefficients transform with lambda_v^{-2}. This covariance is not a derivation of a physical line, reality/J, measure or coefficient-admission law, nor a new registered category of unprovided arrows.

Likewise the auxiliary counting Hermitian form I†I is positive but is not automatically preserved by refinement. The family isomorphism of §3 is not claimed to be a physical kinetic isometry. Complex bilinear I^TI in the odd coefficient law must not be conflated with I†I.

## 7. Do not confuse Spin-generated and GSM-generated seed modules

The restriction of the Spin-generated module U to the existing marked GSM algebra has all six factors
\[
U|_{G_{SM}}=\bigoplus_b W_b\otimes F_K.
\]
This supplies the same actual source-derived F in every sector, including neutral ν. Evaluations and existing branch projections commute because they act on different tensor factors.

But the **smallest marked-GSM module generated by the original single seed P** is different. Let \(p_b:W\to W_b\) be the released branch projection. The accepted six inequivalent irreducible branches make the marked associative action image \(\bigoplus_b\operatorname{End}(W_b)\). Therefore its cyclic seed module is
\[
\boxed{U^{G}_{K,\mathrm{seed}}=\bigoplus_b W_b\otimes\operatorname{row}(p_bP),\quad
r_b=\operatorname{rank}(p_bP)\le\dim W_b.} \tag{MARKED-CYCLIC118}
\]
The implementation returns each actual projected seed, row-space inclusion/retraction/constraint and evaluation/inverse. Empty branches remain genuine zero domains; they are not dropped.

In particular ν and e^c are one-dimensional irreps, so one marked-GSM cyclic seed can generate at most one copy of each. It cannot generate three complete families. This rejects a specific **single-seed/GSM-cyclic** interpretation, not a physical theory with additional native generators or a different actual operator algebra. For m independent seeds the same argument gives \(r_b\le m\dim W_b\); three singlet copies require at least three generators under this algebra. No such extra generators are invented.

Consequently the actual operator algebra relevant to physical admission matters. The complete full-Spin cyclic construction cannot be substituted for a proof of the physically acting/gauged algebra, and a stabilizer does not automatically supply physical gauging.

## 8. Ready fold, global-group and anomaly consequences

The new maps compose with the **existing** supplied product-fold zero inclusion/extraction, at identical source and polarization parents. On its periodic normal-zero sector this gives spin2⊗W⊗F_K; on its antiperiodic zero sector it gives0, not an artificial replacement family space. All six marked branches reconstruct the same source field. This is a new composition with a new U, not a reproof of the predecessor normal/Fourier census. It retains the supplied ordinarySpin/product-fold/domain hypotheses and does not identify that operator with the physical CDT operator.

At the representation level, for nonzero F, the kernel of a group action on W⊗F equals its kernel on W: \((g-1)\otimes1_F=0\) forces g=1 on W. Thus multiplicity does not change the inherited marked-representation central kernel/global quotient. Traces of represented products multiply by r. In particular any already proved one-family local anomaly trace vanishing remains zero for this representation; the usual SU2 doublet parity remains even (4r). These tensor consequences select no r, and are not a new global physical anomaly/action theorem without the matched physical-field/bundle hypotheses.

Neither representation faithfulness nor anomaly cancellation supplies the missing physical module, rank3 eligibility, one-Higgs law, source functional, kinetic isometry or same-object source→ordinarySpin comparison.

## 9. Integration, controls and preservation

Producer: `Session118GeneratedSource.java`. Existing registrar: `CCDRSession118Operations.Structural`, one new real operation. Existing typed graph and exact named inventory gain the same key; the inventory has112 names. These are integration facts, not a count-based mathematical theorem.

One new focused class, `Session118GeneratedSourceTest`, uses one shared ConcreteMathematics and the bare S115 parent fixture. It does not call predecessor @Test methods or driver run/main functions. Native parent constructors retain their inherited checks; those are disclosed and not marketed as newly proved equations. Six actual sources are used only for new equations: catalogue addresses0,6,1,8,12,2. No whole catalogue, E7, old branching, Lie, Clifford or Fourier acceptance cohort is scheduled.

`tools/session118/independent118_c1.py` imports lower-level exact arithmetic and the defining native wedge-form function only. It reconstructs source labels from exterior exponentials and gamma1gamma2, then independently row-reduces and compares generated maps, actual arrow/dual squares, moments/purity relations, marked cyclic seeds, and the new folded off-diagonal block. A separate canonical48×16 contraction calculation verifies the common-N3 spinor lemma. All compared square matrices have order≤32; no candidate representation above64 or32768-scalar-equation construction is introduced. Universal proofs in this document are not inferred from finite counts.

The gate budget for this continuation is one final focused Maven invocation plus one combined independent invocation, with at most one grouped affected repair. Construction is static and uncompiled before that freeze. Exact source/resource/control hashes, authority files, commands, raw logs/exports and failures are retained in the continuation directory. No predecessor cohort/full suite/CI/push is authorized by this continuation. The runtime overlay records what actually happens; frozen mathematical premises are not rewritten after a test.

The original320 initial obligations,843 inherited assertions,127 inherited provenance rows and six original Session118 additions remain bound by exact unchanged record hashes. Nine genuinely new tasks begin at the actual next-unused T10496. Provenance additions distinguish imported mathematics, actual maps and unresolved physical identifications. No AD238, new author answer, adoption or manuscript edit occurs.

## 10. Exact remaining source-closure obligation

The new source-defined cyclic U is now available as a concrete candidate, so further work need not ask the caller to supply an arbitrary U or t. What is **still missing** is an actual authorized implication from the source physical states/action/operator domain to this U (or another proved admitted module), sufficient physical eligibility/nonemptiness, and a source reason that all required physical objects/arrows carry uniform rank3/common factor.

The complete physical scalar/coefficient source law, actual weak versus colored/exotic admission, single-copy and invisible-kernel treatment, gauging, physical Weyl/J/mirror/metric/domain/kinetic comparison, required global bundle/connection/line/measure/functional coverage and full A_source remain open at their prior distinctions. S_alg is not S; an equipped product-fold theorem is not complete S[E]; inherited SP1/C/A_allowed are not silently strengthened.

Original full P7 remains `UNREPAIRED15:0/DNT`. Original fixed-(A,J) AD150 and its properness bound remain unchanged. Native AD229 and completed-S-only equipment elimination remain unproved. Neither a failed candidate nor these new cyclic-rank bounds proves physical independence, empty physical eligibility, or exhaustion of the research program.
