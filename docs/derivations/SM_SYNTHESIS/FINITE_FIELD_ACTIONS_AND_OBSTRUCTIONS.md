# Six finite tensor actions and a precise product-derivation obstruction

## Verdict and scope

PROVED: each specified finite geometric operator has an explicit faithful **linear tensor representation** on fields valued in its route's actual algebra. PROVED: no nonzero scalar site-mixing operator in this representation is an ordinary derivation of the pointwise field algebra. This is a scoped obstruction, not a no-go theorem for connections, differential calculi, nonlocal products, continuum limits or the six entire research paths. Physical spacetime-to-chiral-matter actions remain UNRESOLVED.

The software implementation is `mathematics.topology.FiniteAlgebraFieldAction`, registered through the existing `CCDRFinitePathAlgebra`. Results use the original rational matrix/vector types and native octonion/Dixon products. No second registry, execution engine, number system or replacement tensor product is introduced.

## 1. Exact source and target

For a finite index space Q^N and the selected unital rational algebra A, let V=A^N=Q^N tensor_Q A, represented by N-by-d rational matrices. The product is pointwise: (fg)_r=f_r g_r, using A's original multiplication with all parentheses retained. Define

`rho_A : M_N(Q) -> End_Q(V)`, `rho_A(K)f=Kf`.

For every K,H,f, rho_A(KH)f=rho_A(K)rho_A(H)f, rho_A(I)=I, and the map is Q-linear. If rho_A(K)=0, apply it to the field equal to the unit 1_A at site s and zero elsewhere: its r component is K_rs 1_A. Since 1_A is nonzero, K=0. Thus the representation's kernel is zero. Its image is exactly the operators whose (r,s) block is K_rs I_d; image dimension is N^2. For one fixed K, ker rho_A(K)=ker K tensor A and image rho_A(K)=image K tensor A, by scalar row reduction. Neither multiplication in End(V) nor scalar matrix composition is being identified with multiplication in A.

For any W invariant under K in Q^N, W tensor A is invariant. Every fieldwise linear grading or conjugation commutes with rho_A(K); this is a kinematic compatibility, not physical chirality or selection of a complex structure. In Two-Tier, the existing central Q(i) action also commutes with the scalar kernel. In DA/O no preferred imaginary unit is selected by K.

The declared coordinate inner product gives rho_A(K)^T+rho_A(K)=0 iff K^T+K=0. A physical metric is not inferred. A different specified base metric G changes the equation to K^T G+G K=0. Compactness or an internal gauge group does not follow merely from a skew base operator.

## 2. The six constructions, separately instantiated

| Path | Source of K, not borrowed from another spacetime | Target A and finite index space | What is not established |
|---|---|---|---|
| CDT–DA/O | Actual triangulation boundaries d1,d2 and their cochain Hodge-Dirac d+d^T | A=O(Q); N=total retained vertices, edges and faces | Cochain index is not a spinor index; no physical CDT ensemble or octonionic Weyl coupling selected |
| CST–DA/O | Cover-link matrix L of the supplied causal order, K=L-L^T | A=O(Q); N=order cardinality | Order-link observable is not a continuum spin Dirac operator or selected matter dynamics |
| CFS–DA/O | Supplied atomic operator measure; K_ij=L(x_i,x_j)+L(x_j,x_i), its actual fixed-support weight Hessian | A=O(Q); N=number of labelled atoms | Hessian is not a minimizing universal measure or derived octonionic physical action |
| CDT–Two-Tier | Independently construct the CDT cochain Hodge-Dirac from that path's triangulation | A=actual 128D RationalDixonZ2; same cochain indexing convention | No identification of the twisted bulk with the boundary, and no chiral boundary representation |
| CST–Two-Tier | Independently construct the order's skew link operator | A=actual RationalDixonZ2; N=order cardinality | No order-derived quotient of twisted bulk or physical boundary action |
| CFS–Two-Tier | Independently evaluate the CFS fixed-support weight Hessian from that path's measure/operators | A=actual RationalDixonZ2; N=labelled atom count | No minimizing CFS measure, physical operator descent or selected chiral spectrum |

The definition rho_A is a shared mathematical primitive. Shared functorial tensoring is **not six independent physical derivations**, and these simple kinematic lifts do not close Milestone D in its physical sense. The input geometric kernels are specified existing finite constructions; none is claimed to be canonically chosen by the full physical foundations. The construction does make domain/codomain, action, kernel, image, invariants and descent exact rather than replacing them with scalar signatures.

In particular a field on CDT's **cochain** indices is not silently called a field on vertices. These index choices must be revisited for a physical construction.

## 3. Complete scalar-lift Leibniz obstruction

Let e_s be the unit of A in component s and zero in every other component. These are mutually orthogonal central idempotents even when A is nonassociative. The coefficient of 1_A at component r in the Leibniz residual is

`R[r;s,t] = delta_st K_rs - K_rs delta_rt - delta_rs K_rt`.

If rho_A(K) is an ordinary derivation, all R vanish. Setting s=t and r different from s gives K_rs=0. Setting r=s=t gives -K_rr=0. Hence K=0. Conversely K=0 is a derivation. This proof requires only a nonzero unit and characteristic not two; it does not require associativity, a gauge ansatz or an irreducibility assumption. `leibnizUnitResiduals()` calculates every coefficient, not just a selected example.

More generally **every ordinary derivation** D of the full pointwise algebra preserves each site summand. Indeed D(e_s)=D(e_s^2)=D(e_s)e_s+e_s D(e_s)=2e_s D(e_s). Looking componentwise first forces D(e_s)=0. For a in site s, a=e_s a gives D(a)=e_s D(a), so it remains in that site. Its restriction is an ordinary derivation of A. Conversely any family of sitewise ordinary derivations defines one. Therefore

`Der_Q(A^N) = direct_sum_(s=1)^N Der_Q(A)`.

This general theorem explains exactly why geometric mixing cannot simply be renamed an internal ordinary derivation. It does not exclude a connection with its own differentiated base algebra or a representation on a separately selected matter module.

## 4. Associator preservation is a separate question

A linear tensor lift is not automatically a ternary associator derivation either. Both actual algebras contain i,j,l with nonzero associator a=[i,j,l]. Put all three fields at site s. At r different from s, the ternary derivation residual is K_rs a; at r=s it is -2K_ss a. Over Q this forces all coefficients of K to vanish. Conversely zero satisfies the condition. This uses a **nonzero associator witness**, not site units (whose associator is zero). The proof applies to scalar lifts only and does not identify the full 282-dimensional Two-Tier ternary space with the 26-dimensional binary space.

Native-product tests retain the nonzero octonionic associator on both actual target algebras. No associative approximation is substituted for the Dixon product, grading or twist.

## 5. Multiplicativity, units and permutations

The multiplicativity residual on e_s,e_t is

`M[r;s,t] = delta_st K_rs - K_rs K_rt`.

Over Q, M=0 iff every entry is 0 or 1 and every row has at most one 1. Necessity follows from s=t (idempotent coefficients) and s different from t (orthogonal coefficients). Sufficiency: a nonzero output row selects exactly one input field, which preserves its native product; a zero row is a zero multiplicative map. This proof also applies to a nonassociative A.

The unit is preserved iff every row sums to one, separately tested. A multiplicative unital invertible scalar lift must therefore be a permutation. If it also preserves the supplied geometric structure, it is a genuine finite relabelling symmetry, not automatically an internal colour/weak/hypercharge symmetry. A nonzero infinitesimal site mixer cannot be obtained by differentiating this finite discrete permutation group.

These are obstructions to naive identification of geometric matrices with algebra automorphisms, not obstructions to all physically meaningful geometric actions.

## 6. Quotient and intertwiner theorem

For a supplied rational map F:Q^N->Q^M, the induced field map is F tensor id_A. The lifted K descends iff

`F K ker(F)=0`.

Proof: tensoring finite vector spaces over a field is exact, so ker(F tensor id_A)=ker F tensor A. Testing on a fixed nonzero algebra basis vector proves necessity; linearity proves sufficiency. Existing `RationalOperatorDescent` checks the scalar kernel condition and constructs barK with

`barK F = F K`.

Tensoring gives the actual field intertwiner. If F is onto, barK is unique; otherwise the implemented pseudoinverse chooses an extension on the ambient codomain, unique only on image F. The implementation never calls this quotient multiplicative merely because the linear equations pass. Averaging maps generally fail the pointwise product equations.

## 7. Consequences of the existing Two-Tier Lie calculation

The source already has a structural analysis in `TwoTierGaugeEmbeddingAnalysis`, `TwoTierDerivedIdealStructure` and their exact tests: the 26D ordinary derivation algebra splits into a 2D centre and four commuting 6D rational ideals. Older audit prose incorrectly called all binary Lie-factor work missing. The current increment adds a direct independent-solver cross-certificate in `TwoTierAssociatorExactTest`: every generator of the presentation-based basis lies in the separately solved full binary kernel, the generators are independent, and dimensions agree. Thus the existing decomposition applies to that exact binary space. This binary cross-certificate alone does **not** classify the 282D ternary algebra. Continued work separately resolves its finite structure as gl_16(Q) direct-sum this ordinary algebra; the radical/image/restriction proof and native certificates are in `TWOTIER_TERNARY_LIE_SPLITTING.md`.

Conditional on those exact finite certificates, no real su(3) embeds in the real scalar extension of this ordinary derivation algebra: every projection of a homomorphism su(3)->Z or into a 6D ideal is zero, since su(3) is perfect/simple of dimension 8. Every component vanishes. Hence none of the three Two-Tier paths can derive SM colour **by identifying its internal gauge algebra with a subalgebra of these ordinary derivations alone**. Enlarging to another operator space is a materially different assumption and requires a representation, compact form and selection theorem; it is not a contradiction of this obstruction. The centre is not automatically a compact globally integrated U(1).

## 8. Verification and next dependencies

`FiniteAlgebraFieldActionExactTest` exercises all six constructions, original MathTool items and typed flows, actual native pointwise products, faithful composition examples, nonassociativity, all site-unit residuals, all 81 two-by-two scalar matrices with entries {-1,0,1}, invalid shapes, and both successful and rejected quotient descents. Theorems above have explicit elementary proofs; testing is independent executable evidence, not their logical substitute.

Remaining: a justified nontrivial physical module/action beyond these kinematic tensor lifts; CDT dynamics/refinement/continuum; CST differential structure/continuum; CFS constrained minimizing measure including nonsmooth/support changes; DA/O multiplicity/complex chiral selection; Two-Tier admissible compact/global physical operator selection beyond the newly proved ternary Lie splitting. The finite gl_16-plus-ordinary splitting is no longer an absent calculation. All SM spectrum, chirality, charge, Higgs and interaction acceptance criteria remain NOT COMPLETE.
