# S110 — polarization, pure-cone normal sequence and incidence deformation

**Scope.** Exact complex algebra in the existing five-mode Fock/compact Spin model; evaluated maps over Q(i), extended to C. This document does not identify an internal spinor configuration with a physical state, Dirac interaction, family module or spatial leaf. Computational controls evaluate the general formulas; they are not a replacement for the geometric arguments below. The first delivery excluded the graded Jordan/TKK extension. The continuation implements it in factored actual-parent form; its coefficient/centralizer proof and verification conditions are in CONTINUATION_PROOF.md. Native physical selection and induction remain excluded.

## 1. Actual tensor, pairing and uniqueness

Let U have the ordered five-mode basis used by Session84Base, V=U+U*, and q have matrix [[0,I],[I,0]]. Clifford c(v): S+→S− is creation plus contraction, with {c(v),c(w)}=q(v,w), not 2q. S+=Λeven U, S−=Λodd U before the Spin half-determinant convention. The **bilinear**, not Hermitian, pairing is B(x,y)=[rev(x)∧y]top∈det U. Reversal contributes (−1)^{k(k−1)/2}; the wedge contributes its ordinary inversion sign. Complementary masks give a signed permutation matrix, hence nondegeneracy. The implementation authenticates every entry against the existing Session89Local.s105Pair, not Session84Chevalley's root brackets.

Raw exterior-module B has determinant-line target. Under GL(U), both Spin chiral modules carry det(U)^(−1/2), so B becomes scalar in the corresponding Spin/half-determinant model. Raw β has target V⊗det U; in the declared native Spin model it has target V. The fixed ordered volume trivializes the raw line for the evaluated matrices. This is model provenance, not a derived global physical volume section or automatic Spin lift on an arbitrary atlas.

Define q(β(x,y),v)=B(x,c(v)y). q-duality swaps creation/contraction coordinates. These signs produce the ten actual symmetric matrices T_a. Their nonzero independent coordinate supports prove ten independent coefficients. Pairing invariance and

S_g^t T_a+T_a S_g=Σ_b (V_g)_{ab} T_b

are checked as tensor identities for all 45 actual bivector basis elements, with no sampled spinor arguments. By linearity they hold for the entire Lie algebra; exponentiation gives the connected Spin group law. The same computation proves symmetry, not merely diagonal equality on samples.

Uniqueness uses all five Cartan weights first. A spinor mask m has weight (1_m(i)−1/2)_i. A coefficient with unordered input masks m,n can survive only when their sum is one of ±e_i. Exactly 40 unordered symmetric slots survive. The complete equivariance equations on those 40 slots have nullity one; this is the full symmetric vector Hom channel after an exact Cartan elimination, not a 1360-variable solve. Bounds are 16/10/32 carriers≤64, 40 variables≤640 and 45×40=1800≤32768. A nonzero scalar normalization remains conventional, fixed by B and q here; uniqueness does not select a physical coupling.

## 2. Local scheme theorem on the entire nonzero pure cone

Write p=a+A+C with A∈Λ²U, C∈Λ⁴U. On a≠0, five components of β(p,p)=0 are the coefficients of 2aC−A∧A, up to fixed nonzero coordinate signs. Thus C=A∧A/(2a). The other five quadrics vanish modulo these five equations: substitution gives the degree-five contractions of A∧A∧A, which vanish in dimension five (equivalently the exterior-algebra contraction identity). Consequently the localized ideal of the ten quadrics is precisely the graph ideal of these five equations. Its coordinate ring is C[a,a^(−1),A_ij]. This is a **local scheme equality**, not merely equality of points, on this chart. There is no assertion here about possible embedded structure supported at the affine origin.

For p=a exp(A/a), the five vectors f−ι_f(A/a) annihilate p by the creation/contraction identity. They form a maximal q-isotropic annihilator. Conversely a spinor with a≠0 and five-dimensional annihilator obeys the same graph equations: the annihilator projects isomorphically to U*, and its annihilation equations force the displayed exponential. Hence the quadratic and annihilator definitions agree on this chart.

These charts cover the nonzero even pure cone. Any nonzero coefficient has an even mask I. The even product of the Clifford reflections c(e_i)+c(f_i), i∈I, is an invertible Spin transformation (up to its harmless scalar lift) carrying that coordinate to the vacuum coordinate. The tensor identities transport the equations and annihilator condition. Thus every nonzero quadratic point is in one of the above smooth charts, of complex dimension 11, and every nonzero pure point satisfies all ten quadrics. The origin remains excluded from the rank-five sequence; its quadratic Zariski tangent is all S+.

Differentiation gives d(β(p,p))_p(u)=2β(p,u). The local graph ideal therefore gives T_p P_hat=ker β_p, complex dimension11, for **every** nonzero pure point, not only the 81 catalog occurrences.

## 3. Exact normal sequence, Peirce and line conventions

At the vacuum p=1, the only contributions to B(1,c(v)u) come from creation acting on Λ⁴U. q-duality puts their image in U*, precisely L_1. The map Λ⁴U→U* is a signed isomorphism. Its kernel is Λ⁰U+Λ²U. Hence β_1 has rank5, image L_1 and kernel11. Covariance transports these statements to every nonzero pure p:

0→T_p P_hat→S+ --β(p,−)→ L_p→0.

The raw exterior version carries the determinant twist from §1. This sequence is evaluated at a vector p. Rescaling p by λ≠0 multiplies β_p by λ, preserves its kernel, image and annihilator, and inversely rescales a splitting. On the projective pure variety, the intrinsic quotient map is S+/(T_cone along ℓ)→Hom(ℓ,L_ℓ), not an implicit choice of generator of ℓ. Compact reality transports antilinearly with conjugation; B itself is not changed into a Hermitian form.

At the vacuum the existing Peirce projectors are Λ⁰,Λ²,Λ⁴, of ranks1,10,5. The native Peirce construction is compact-Spin covariant because it is built from L_p and its declared Hermitian orthogonal complement. Compact Spin is transitive on the projective pure locus, and nonzero complex rescaling leaves those projectors unchanged. Therefore T_cone=P2⊕P1 and ker-complement=P0 throughout the nonzero pure locus in the declared compact metric model. This statement uses the transported metric, not a fixed-metric GL symmetry. Production constructs and checks the actual maps, not just dimensions: β(P2+P1)=0, βP0=β, LQ=β, QN=I5, NQ=P0 and βN=L. N is a metric splitting; β and the quotient do not require that splitting.

Affine cone tangents include Cp (radial plus phase over R). Fixed-norm tangents require 2Re h(p,u)=0. A horizontal representative of the projective tangent requires h(p,u)=0 and removes both radial and phase directions; its complex dimension is10. None of these is a nonzero normal fluctuation. In particular every admissible pure tangent has β(p,u)=0.

## 4. A1 geometry and source incidence diagram

For the reference A1 pair (1,e12), c(v)e12 has no top-degree component, so β(1,e12)=0 exactly. The existing constructive compact-Spin transitivity theorem for orthogonalized A1 pairs, followed by the newly established tensor covariance, transports this identity to that admitted A1 class. Nonorthogonal representatives of the same pure pencil differ by span/basis changes and retain zero bilinear pencil coefficients. Proportional pairs vanish as well. This is only the vector channel, not a theorem that all interactions vanish. Nonedges are controls, not newly admitted interactions.

At every actual source vertex the normal image is checked against the *same actual* S109 L-valued fibre projector. Thus a factored variation u_v gives β(p_v,u_v)∈L_v, followed by the existing S109 incidence differential and adjoint. This is a legitimate normal-to-incidence diagram. Spinor labels themselves are not L-valued sections. No history arrow, physical D square or missing transport is filled by identity.

## 5. Determinantal tangent, action and quotient

For each actual edge choose the native frames A,B of its two annihilators and M=[A B]. Admission requires rank M=7, equivalently intersection dimension3, with the stated nonzero/nonproportional open conditions. At this rank, K=ker M and C=coker M both have dimension3. The smooth rank-seven matrix-stratum tangent is exactly C δM K=0. This follows from the Schur-complement chart around any invertible7×7 minor: the remaining3×3 block equals the product of the off-diagonal blocks and the inverse minor, so its differential is the displayed map.

A pure source variation u induces annihilator-frame variation by differentiating c(l)p=0:

c(δl)p=−c(l)u.

Solutions exist for pure-cone tangents, and differ by vectors of L_p, i.e. a Stiefel-frame gauge, not an additional physical fluctuation. Changing local frames adds M times block-diagonal frame derivatives; C M=0 kills them. Changing kernel/cokernel bases multiplies the residual by invertible factors. Hence CδMK=0 is intrinsic. Production imposes its nine coordinates **in addition to** the ten mixed-β derivatives. It does not assume their equivalence on an unproved larger stratum.

These are the exact linearized pullback equations of the stated purity/mixed-polarization/determinantal constraints. At the actual A1 configurations the mixed equation is a necessary consequence. Their kernel is a Zariski/first-order constraint tangent. A many-edge configuration may be singular even though each ambient matrix rank stratum is smooth. No claim is made that every kernel vector integrates, or that lower-rank intersection strata have the same tangent formula.

The common source action a_p(z)=(S_z p_v)_v preserves purity and annihilator incidence by covariance. Its image lies in the constraint kernel, checked against every actual edge equation. The quotient H=ker d/im a_p uses the existing sparse rational engine, restricting scalars Q(i)/Q. Local frames are16×11 and edge maps19×22; no dense16|V| representation or new solver is built. Exact representatives and reconstructions are returned. Q dimensions are twice the corresponding complex dimensions; no physical reality/chirality structure on H is thereby inferred.

Only g_p={z:S_zp_v=0 for all v} acts on the tangent at this fixed **vector** configuration. Its action preserves constraints and action image: S_z a_p(y)=a_p([z,y]) for z∈g_p. Hence it descends to H. This is not the larger projective-line stabilizer, the full moving Spin group, a Lorentz action or a family gauge action. A representation Hom/family count across those different categories is undefined, not zero.

For an actual accepted label-preserving simplicial source map, restriction commutes with the local constraints and with the common source action, hence descends to the quotient when source/target actual configuration parents agree. The specialized restrict method consumes the existing S109 Restriction parent; it neither constructs the pending E0 category nor fills history maps. The first gate excluded new arrow controls. The continuation adds an actual parent-bound supplied-arrow operation, local tangent-coordinate squares, kernel/action-image checks and quotient images, with identity/composition and the accepted0-to6 label map controls. It does not enumerate or duplicate the pending E0 category.

## 6. Physical and mechanism boundary

The missing scalar arrow is a source-justified real, metric/star/J/Gamma/KO/first-order/action-compatible morphism from a physically identified source normal/admissible/history object into the *whole* D_n domain with common family parents. Neither β nor the incidence diagnostic supplies it. W-minors, active nonzero support and complementary/neutral treatment cannot be pulled back through an undefined map. Pure tangents and A1-edge vector channels instead give zero here; nonedge selection or normal5→Higgs/family/spatial5 is not allowed. The old retained exotic and conditional v6 scopes survive unchanged.

Likewise H is an independently defined internal deformation object, not three equivalent physically eligible chiral families. No canonical B, source-to-external common K comparison, GLOBAL_SPURION revision or family connection is supplied.

A supplied internal velocity is admissible only if it satisfies all these equations and its declared cone/unit/horizontal slice. This constrains, but does not select, evolution. For a genuinely supplied reset R, a derivative descends only after actual endpoint admission, tangent preservation and dR(im a_p)⊂im a_Rp. Those are separate obligations; absent reset/source-state/spatial maps are not zero or identity. S110 implements no native reset producer. Its continuation adds a deliberately limited supplied-linear-comparator quotient derivative, on an explicitly declared product of existing registered bounded reset blocks covering each internal real32 carrier. The existing reset input ceiling12 is unchanged. Exact pre/post points, all tangent constraints, action-image descent and fixed-norm orthogonality are checked; no physical spatial identification is inferred.

The finite product of unit-pure loci is closed in a finite product of unit spheres (quadratic equations plus fixed norm), hence compact. Exact-rank/nonproportional strata are relatively open inside suitable closed determinantal sets and need not be closed or compact. A local tangent rank proves neither properness nor compact spatial fibres, timing or nonaccumulation. q_source=1 remains operational serialization only.

The original fixed-pi AD150 theorem still gives12n≤rank_C P≤24n<32n for the stated entire antiunitary/order-zero J class. New internal quotients do not change that pi or prove an independently sourced replacement module. No entangled-J search or stage swap is performed. Conditional v6 remains valid without conjoining the inconsistent full AD150 demand on this lift.

## 7. Explicit unfinished finite work

The actual bi-Cayley pair, its distinct +/- tensors, inner derivations, TKK bracket and grading element already exist in ExceptionalJordanPairs/JordanPairStructure/ExceptionalLieCertificates and Session69Certificates. Their old identities/types are not new S110 results. Those items were the first delivery's defined finite backlog. The continuation now constructs the actual pair↔Clifford intertwiner, trace-dual opposite grade, measured central normalization, S106 evaluation and opposite invariant/Killing comparison, complete same/opposite/inner-relation residuals and full factored centralizer. The universal parameter and no-canonical-completion arguments are in CONTINUATION_PROOF.md and are contingent on its stated complete unit tensor controls, not on five sampled coefficient points alone. AD229 and conventional Lorentz/Weyl/chiral admission remain separate even if that finite work succeeds later.
