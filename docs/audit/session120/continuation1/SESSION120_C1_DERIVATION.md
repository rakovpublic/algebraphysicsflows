# Session120 continuation1 — singular fields, native full-action arrows, scalar action quotient

## Result and scope

This continuation adds **three production operation families and six mathematical rows, D96–D101**, in the existing AlgebraPhysicsFlows owner. It extends accepted partial commit `42ed070e97cf4977afff9efeb013f8cdd7ddff36`; it does not rewrite or replay S120K0. Runtime evidence belongs exclusively to the separate C1 verification overlay. The original 4,096 physical obligations are not declared discharged by these finite constructions.

The CCDR/synthesis core and effective AD224–237 remain assumed at their authorized scope. No AD238, physical adoption, manuscript amendment, chosen family count, physical Higgs profile, Wilson mass, sign prescription or new empirical gate is introduced. “Full” in the Java class names means **all label and coefficient indices of the specified finite action**, not the complete actual physical source or Standard Model. The nonempty equipped class from D89 remains the input class; it is not shown to exhaust authorized physical completions.

The new mathematics removes three downstream restrictions: invertibility is no longer required of the entire complementary odd Hessian; native cochain arrows can now be compared on the actual full finite coefficients rather than only scalar-profile forms; and scalar invisibility is calculated against every term of a specified affine-fermion/quadratic-scalar-kinetic/polynomial-potential action rather than a Yukawa map alone.

## Bounded source/geometry follow-up

Only relevant existing implementations were inspected after the prior bounded source recovery. `CDTSimplicialSlab` supplies an all-cochain Kähler–Dirac construction, not a demonstrated minimal ordinary spin-half carrier. The existing simplicial spin-overlap example is explicitly two-dimensional. `CDTSolderedCarrier` has a four-dimensional foliation/Wick construction, not an identification of the declared terminal five-to-four epoch with the actual physical source in this problem. None was relabelled as that physical carrier or as an operator whose kernel is chosen to give three families. The unchanged 44-passage C2 source audit was referenced, not re-extracted. No new named technical attachment was recovered in this follow-up. This is neither an absence theorem nor an eligibility-preserving independence result.

## Common finite data

Take the SAME native generated source as D89, with injective `I:C^r→C^n`, its given retraction, and actual coefficient space `C^q`, `q>0`. Site-local matrices `X_v`, `M_v`, `G_v`, normalization `alpha`, and arbitrary finite nonlocal `D_vw` obey the represented laws of D89. All these remain equipment unless physically identified. Let `X=diag X_v`, `M=diag M_v`, `G=diag G_v`,

`B=M† G D`, `H=alpha(B−B^T)`, `E=X(I⊗1_q)`.

Thus `H^T=−H` and the independent-odd-field action is `psi^T H psi/2`. Finite matrices have their whole finite coordinate domains. No unbounded-operator, boundary, Wick, quantum-integral or continuum conclusion is inferred.

## D96 — full odd singular stationary reduction

**Parents:** D89–D90 and the existing S119 variational counting complement; no physical heavy split.

Let `N` be the computed basis of `ker I†`; `P=X([I,N]⊗1_q)` is invertible. In these coordinates write

```
P^T H P = [ A  Bn ]
          [ C   En],       C=−Bn^T, En^T=−En.
```

The light dimension is `l=rq`; the normal dimension is `m=(n−r)q`. Put `rho=rank En`, `k=m−rho`. Choose the actual pivot-column set `p` of `En`. The principal matrix `En[p,p]` is invertible: since these columns are independent and span the column space, `En=En[:,p] Q`, while alternation makes the corresponding rows independent; `En[p,:]=En[p,p] Q` consequently has rank `rho`. In particular `rho` is even. Embed its inverse at those principal indices to form `F`; then

`F^T=−F`, `En F En=En`, `F En F=F`.

This is a computed principal partial inverse, **not** a Moore–Penrose inverse, a propagator, a physical gap, or permission to discard null fields. Let the full basis `Z` of `ker En` have `k` columns. Define

```
S = A − Bn F C,
Kret = [ S       Bn Z ] ,
       [ Z^T C    0   ]
L = P [ 1       0 ] .
      [ −F C    Z ]
```

All zero-dimensional blocks are included, with their shapes explicit. `Kret` has dimension `l+k`; every null-normal coordinate remains a field.

**Proof.** Solving the normal Euler equation `C x+En y=0` is possible iff `Z^T C x=0`, because for an alternating matrix its image is the annihilator of its kernel. On this compatibility locus every solution is `y=−F C x+Z eta`. The remaining Euler equation is `S x+Bn Z eta=0`. Direct multiplication using the displayed partial-inverse identities gives `L^T H L=Kret`. The lower saddle equation is essential: solving `S x=0` alone generally misses constraints and multiplier fields.

Hence `L` restricts to a bijection `ker Kret→ker H`. Its inverse is computed from `P^{-1}psi=(x,y)` by retaining `x` and taking the unique coordinates of `y+F C x` in `Z`. This inverse is accepted only on the actual full stationary kernel; the production API rejects arbitrary fields and nonstationary retained coordinates.

For a stronger rank proof let `U` select the normal principal indices `p`. The columns `[L, P(0,U)^T]` form an invertible full change of variables: `Z` and `U` span the normal space since their intersection is zero by invertibility of the principal block. Its full congruence is `Kret⊕En[p,p]`. Mixed blocks vanish by `F En U=U`. Thus

`rank H = rho + rank Kret`, `dim ker H = dim ker Kret`.

If `k=0` this is ordinary alternating Schur reduction. If `En=0`, every normal field is retained. If also `Bn=0`, these fields decouple from this quadratic action but are not removed from the off-shell source configuration space. The implementation and controls cover these cases, an empty normal domain, and an empty stationary kernel.

## D97 — null-normal coordinate covariance and invariant stationary meaning

**Parents:** D96 and D90; equipment remains explicit.

For the SAME partial inverse, replacing `Z` by `ZW`, `W∈GL(k,C)`, replaces `Kret` by `diag(1,W)^T Kret diag(1,W)` and `L` by `L diag(1,W)`. This follows from the displayed blocks, so basis coordinates of retained multipliers have no physical meaning. Arbitrary invertible site-coordinate changes transform `H` and the entire profile inclusion together as in D90. Their full stationary kernels are carried isomorphically by the actual field-coordinate map. Composing either D96 kernel isomorphism with this full map gives the comparison of retained stationary presentations, even if the principal partial inverse chosen in the new presentation is different.

The assertion here is a canonical comparison **on full stationary kernels**. It does not assert that arbitrary singular eliminations produce canonically equal off-shell saddle actions, that the counting complement is physical, or that spacetime-dependent elimination has no derivative/connection terms. At a parameter-dependent rank jump, retain all original fields; a rank-constant local matrix construction is not a global smooth splitting theorem. In particular no Grassmann functional integral or determinant/Pfaffian factor is claimed by this classical stationary reduction.

## D98 — full coefficient extension of an existing native source arrow

**Parents:** native S109 restriction, S118 generated arrow, S119 domain arrow, D89–D90.

Let an ACTUAL accepted native arrow have coarse endpoint `c`, fine endpoint `f`, raw cochain pullback `j:C^{n_f}→C^{n_c}`, and generated-family map `t:C^{r_f}→C^{r_c}`, satisfying `j I_f=I_c t`. On a **declared unchanged coefficient factor**, the tensor functor defines `j⊗1_q`. This identity factor is the definition of that mathematical functor, not an identity substituted for a missing physical spin/gauge/P7 arrow. In actual local inclusion frames put

`a=X_c(j⊗1_q)X_f^{-1}`, `T=t⊗1_q`.

Then `a E_f=E_c T` by cancellation of `X_f` and the native inclusion identity. For composable arrows the exact full maps compose in the order `a_13=a_12 a_23`, and likewise for `T`. The implementation constructs the underlying existing native composite rather than accepting a supplied comparison matrix. It requires the EXACT SAME full-action middle result, not equal dimensions or merely equal source parents. It computes no physical Spin lift from coefficient dimension.

Under site-coordinate changes `U_c,U_f`, `a'=U_c^{-1}a U_f`, while `T` is unchanged because the inclusions are transported too. This is coordinate covariance, not physical equivalence of unrelated source completions. Global geometric spin/twist/link data and the sixth physical packet remain unprovided.

## D99 — separate D/J/pairing defects and odd-action descent

**Parents:** D98 and D89.

Define actual matrices

```
OD = a D_f − D_c a,
JD = M_c conjugate(a) − a M_f,
GD = G_f − a† G_c a,
DB = B_f − a^T B_c a,
DH = H_f − a^T H_c a.
```

The exact decomposition is

`DB = M_f† GD D_f + M_f† a† G_c OD − JD† G_c D_c a`.

**Proof.** Taking the adjoint of `JD` gives `a^T M_c†=M_f†a†+JD†`; substitute this and `D_c a=a D_f−OD` into `a^T B_c a` and collect terms. This uses neither invertibility nor isometry of `a`.

If the normalizations are different, write `alpha_f,alpha_c`. Then

`DH = alpha_f(DB−DB^T) + (alpha_f−alpha_c) a^T(B_c−B_c^T)a`.

Thus simultaneous `OD=JD=GD=0` suffices for `DH=0` **at equal normalization**, not without that hypothesis. Conversely odd action equality alone need not imply any individual defect vanishes; symmetric raw-coefficient differences may also be invisible to the odd action. The controls explicitly retain a nonzero pairing defect with zero full odd-action defect, and a zero raw-coefficient defect with nonzero normalized odd-action defect.

The reduced defect is exactly `E_f^T DH E_f = Hred_f−T^T Hred_c T`. Consequently a native family map/coisometry is not action descent. A nondegenerate fine reduced Hessian cannot equal `T^T Hred_c T` when `rank T<dim fine`: its rank would be at most `rank T`. The NEW rank-losing control realizes this on actual native endpoints, without claiming a countermodel to unspecified physical eligibility or deleting that arrow.

For composition, with `a=a_12`, `b=a_23`,

```
OD13 = a OD23 + OD12 b,
JD13 = JD12 conjugate(b) + a JD23,
GD13 = GD23 + b† GD12 b,
DB13 = DB23 + b^T DB12 b,
DH13 = DH23 + b^T DH12 b.
```

The reduced version uses the corresponding `T`. Expansion proves each equation; none requires a compatibility verdict. Under site-coordinate changes the defects transform with their actual tensor variance; in particular `OD'=U_c^{-1} OD U_f`, `JD'=U_c^{-1} JD conjugate(U_f)`, `GD'=U_f† GD U_f`, `DH'=U_f^T DH U_f`. No repair of all full P7 arrows follows from this defined native tensor-cochain subdiagram.

## D100 — maximal arbitrary-local scalar radical of a specified complete finite action

**Parents:** D89 and D93; actual source completeness is NOT assumed from the model's name.

Specify `m>0` real scalar coordinates `h_j`, the full affine fermion Hessian `H(h)=H0+sum h_j Hj` on ALL finite label/coefficient rows, a real symmetric scalar kinetic coefficient `K`, and a rational polynomial `V(h)`. These are actual input coefficients, not invisible/kernel success flags. All `Hj` must come from the SAME source, coefficient factor, represented `J/G/X`, real-square convention and normalization; the implementation checks these actual parents and matrices. Positivity of `K` is not needed or adopted.

The specified classical action is the independent-odd-field term `psi^T H(h)psi/2`, the scalar derivative bilinear with coefficient `K`, and `V`. All scalar values and first jets are independent. No additional omitted physical fields, higher derivatives, gauge/link terms, boundary functional or integration-by-parts law is silently included. Existing polynomial bounds (`m≤32` and the existing degree/term/work bounds) are representation limits, not physical assumptions.

A real direction `v` is invisible under arbitrary LOCAL changes `h(x)→h(x)+v f(x)` for every independent `f` iff

`sum_j v_j Hj=0`, `K v=0`, `sum_j v_j partial_j V=0` identically as a polynomial.

**Proof.** Universal odd coefficients force the first equation. Arbitrary independent scalar first jets force `Kv=0` from the kinetic cross term; this is stronger than invariance under a constant global shift, whose derivative would vanish. The potential's first derivative along `v` must be the zero polynomial; in characteristic zero it is equivalent to constancy on every entire affine fibre. Conversely these three conditions annihilate every kinetic cross/square term, the complete affine fermion change, and the full polynomial potential change for arbitrary local `f`.

Form a real coefficient matrix `A` by stacking the real AND imaginary upper-triangle coefficients of all full `Hj`, the rows of `K`, and every monomial coefficient of all `partial_j V`, grouped on their common monomial support. Then `N=ker_R A` is exactly the **maximal** invisible subspace. Real rational RREF gives its full basis; a complex kernel of an un-realified Yukawa matrix would be wrong for real scalar coordinates. The controls include `H` and `iH` as independent real scalar directions, Yukawa-invisible but kinetic-visible and potential-visible fields, and a profile-invisible but FULL-fermion-visible normal coupling.

## D101 — actual scalar quotient action and residual field authority

**Parents:** D100.

Let `Q:R^m→R^t` be the nonzero rows of the real RREF of `A`, `t=rank A`, and let `S:R^t→R^m` select the actual pivot columns so `QS=1`, `ker Q=N`. Define

`H'_a=sum_j S_ja Hj`, `K'=S^T K S`, `V'(u)=V(Su)`.

Then `H(h)=H0+sum_a (Qh)_a H'_a`, `K=Q^T K' Q`, and `V=V'∘Q` as exact polynomial identities. Indeed `h−SQh∈N`, and each term is invariant under the complete local `N` directions by D100. The quotient action is unique, not dependent on the representative section: changing `S` by an `N`-valued map changes none of these quotient coefficients. An invertible change of quotient coordinates merely transports this same quotient action with the corresponding variance. When `t=0`, the existing polynomial type cannot represent zero variables; the result exposes a point quotient by `Optional.empty` and the separately computed constant potential, not a fabricated one-variable field.

This is maximal field-direction invisibility **for the exact specified model**, not for an unspecified physical action. Invisible directions remain original independent off-shell source fields unless a source-authorized gauge/quotient law makes the quotient physical. Nonlinear redefinitions, scalar-dependent fermion frames, sourced reality/gauge/exclusivity, higher derivatives, line-valued potentials, actual spacetime boundaries and all source terms beyond this specified model need their own transfer. No one-Higgs, scalar-species deletion, complete `A_source`, or full physical `S[E]` is proved by `t`, including when `t` happens to be small.

## Architecture, controls and honest residual

The three NEW keys are `full-singular-fermion-descent-s120-c1`, `full-source-action-arrow-s120-c1`, `full-scalar-action-radical-s120-c1`. They are appended to `CCDRSession120Operations.Structural` on the SAME `localCarrierDescent` owner before the existing snapshot/single registration loop. The graph preserves all 116 prior keys and adds three. Typed transfer uses the existing `Session105TypedGraph`/MathTool/AlgebraFlow route. Dense block assembly is source-specific; solving/inverses remain existing `Qi`/`Session107Effective`, polynomials remain the existing calculus classes. No new engine, dispatcher, registry, `Frame`, target selector, or physical success flag is introduced.

A NEW selected test class constructs parents afresh on one `ConcreteMathematics`, without calling predecessor test/fixture/acceptance methods. Six singular fixtures, seven native-arrow records including composition, and seven scalar fixtures are written for an independent exact reconstruction with explicit zero-dimensional shapes. Java alone checks private construction, strict object identity, discovery/transfer and defensive data. The independent driver reconstructs actual finite coefficients and polynomial identities; it consumes native `I` and native cochain maps as input, not as independently recovered physical geometry. Runtime outcome is in the later C1 overlay, not inferred from this pre-freeze proof.

The six physical packets remain unresolved: actual bulk/output carrier and spin representation; represented overlap/geometric parameters; complete off-shell physical fields/constraints; physical `J/G/dual/normalization`; actual global spin/twist/line/boundary/operator domain; authorized physical-source→P7 comparison. The code inspected in this continuation does not supply their missing identification. Hence `T12819=UNRESOLVED_ACTUAL_SIX_PACKET`, `T13331=UNRESOLVED_FAMILY_SELECTION`, `T14995=FULL_S_UNPROVED`. There is no new complete `S`, complete `S[E]`, `SP1`, `C`, `A_source`, physical nonempty sufficient eligibility, uniform physical rank three/common `[B]`, or physical one-Higgs theorem. `A_allowed` remains distinct from the source coefficient image.

### Four original conclusions retained separately

1. Original full P7: **UNREPAIRED 15:0/DNT**. No rank-losing arrow was deleted or silently replaced.
2. Original fixed-`(A,J)` AD150, `n>0`: **`12n≤rank_C(L+R−LR)≤24n<32n`**, with its original entangled-`J` scope.
3. Native AD229 induction: **UNPROVED**; no imported exceptional identification is adopted.
4. Completed-`S`-only equipment elimination: **UNPROVED**. Every new finite coefficient, pairing, real structure, frame and normalization remains equipment at its printed scope.

The continuation appends only actual tasks `T15636–T15638`; next-unused `T15639` is an allocation pointer, not a completion pointer. The requested sustained 6–10-hour/full-source mandate is NOT claimed satisfied by a short finite delivery or by combining historical intervals. Exact elapsed time and remaining scope are disclosed in the final handoff.
