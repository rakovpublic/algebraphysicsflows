# Session123 continuation 1 — native action, J and the inherited Fock module

## Status and precise scope

T15651–T15653 extend the existing structural derivation. These are conditional algebraic theorems on the actual generated source and supplied action equipment, not a full structural SM-selection theorem. No charges, SM multiplet tables, generation counts, target gauge group, new physical species or author adoption enter the construction. The original one-dimension asynchronous saturation rule and all original acceptance gates are unchanged.

The native source and action must have the **identical generated-source parent object**. An explicit invertible coefficient-to-native-spin map U is supplied; equal dimensions are insufficient. The coefficient map, local J, metrics, frames, Dirac coefficients, scalar kinetic form and scalar potential remain supplied equipment, not derived physical laws.

The real-completion minimality theorem below retains the **global native Spin center** (equivalently, the full native Spin representation). It is not a lower bound for an arbitrary restriction to the ray-stabilizer Lie algebra after forgetting that center.

## T15651: actual coefficient/action bridge and one law evaluator

Let S be the existing complex even Fock spinor module, W the actual native label span, and I the generated profile inclusion. Native A preserves every label ray, so A p_v = i lambda_v(A) p_v, with real lambda_v. Write B_A for its actual restriction to W. For C in Hom(W,S), the two existing actions are

- conjugation/Hom: C ↦ A C − C B_A;
- left only: C ↦ A C.

For supplied coefficient-to-spin U and site frame F_v, define the full source section

`f_v = F_v U^{-1} C p_v`.

This is an actual injective linear identification with the complete generated profile, with inverse supplied by the existing profile retraction and U. No quotient, component selection or dimension-only match is used. Direct substitution gives the site generators

`X_Hom,v(A) = F_v U^{-1} (A − i lambda_v(A) 1) U F_v^{-1}`,

`X_left,v(A) = F_v U^{-1} A U F_v^{-1}`.

The implementation checks and exports these full fields and the commuting coefficient/action squares. The independent verifier checks the square on the **whole elementary coefficient basis**, not just a sample C.

`Session121ActionLaws` extracts the original S121 nine-law evaluator. The unrestricted S121 solver and new native-restricted solver consume this same evaluator. The new parameter space is the direct sum of the entire native ray Lie algebra and **all real scalar endomorphisms**, of dimension `dim(g_ray) + m²`. Scalars are not forced inert.

The four action laws are the full odd-base and odd-affine variations, scalar kinetic variation and scalar potential variation. The five additional strict laws are base/affine operator equivariance, real structure, pairing and profile preservation. Raw Hessians retain the original unprojected expression `alpha (M† G D − (M† G D)^T)`, including nonlocal D and supplied local equipment. Full exact nullspaces determine the maximal action-only and strict joint kernels. Native projection is existential: a native direction may survive through nonzero scalar compensation. Whole commutators are checked for membership; no projected replacement is accepted.

The q=3, m=2 rotating positive control has a genuinely nonzero scalar compensation and compares the restricted kernel with the original unrestricted S121 result.

## T15652: stronger local-J theorem and exact joint-kernel identity

Suppose the strict real-structure law holds at every site:

`M_v conjugate(X_v) = X_v M_v`, with invertible M_v.

Thus X_v is similar to its complex conjugate and has real trace. Native compact Spin generators are traceless. For the Hom field, similarity by F_v U^{-1} gives

`tr(X_Hom,v) = −i dim(S) lambda_v(A)`.

Since lambda_v is real, the real-trace condition forces **lambda_v(A)=0 at every site**. This needs neither Gram connectivity nor a summed-trace cancellation argument. It does need the stated local invertible-J contract; no claim is made for an arbitrary nonlocal J that permutes sites.

Once all phases vanish, Hom and left fields are identical. Every other law and every scalar-compensation variable is therefore identical as well. Conversely, a left-compatible joint pair with all phases zero is Hom-compatible. Consequently, for arbitrary admitted supplied equipment and scalar polynomial,

`K_Hom = K_left ∩ ker(all native ray phases)`.

This is an equality of **full joint native-plus-scalar parameter spaces**, not just their dimensions or projected native images. The implementation computes both sides independently with the shared law evaluator and requires exact column-space equality.

Combining this result with the preceding Session123 point/trace-kernel theorem shows that the strict joint kernel's native projection has vanishing full Hom linear and cubic trace tensors. This is a composition of the universal algebraic results, not an additional executed trace sweep and not physical anomaly cancellation without the required gauging/chirality interpretation.

### The global obstruction is different

The existing primitive native Spin volume Ω acts on S by a nonreal scalar `z = ±i`, established from the actual Clifford matrices. On the left representation it still acts by z, so an invertible antilinear J cannot commute with it:

`J Ω − Ω J = (conjugate(z) − z) J`.

The factor is nonzero. In the local matrix convention, each defect `M_v conjugate(Ω_v) − Ω_v M_v` has full spinor rank. On Hom(W,S), the simultaneous Ω actions on source and target cancel, and Ω acts trivially. A compatible infinitesimal kernel does not by itself remove this separate global obstruction.

## T15653: sharp auxiliary conjugate completion and actual full-Fock comparison

Let R denote the entire left module including its inherited global Ω action, with `dim_C R=N=dim(S) dim(W)` and Ω acting by z. In any larger complex representation containing R and admitting an invertible commuting antilinear J, J maps R injectively to the conjugate-z eigenspace of Ω. The two eigenspaces are disjoint, since z is nonreal. Hence any such extension has complex dimension at least 2N, and needs at least N additional dimensions. This remains valid without assuming a direct-sum decomposition in advance.

The bound is attained by the auxiliary module `R ⊕ conjugate(R)`, with action `diag(A, conjugate(A))` and either

`J_plus = [[0,1],[1,0]] K`, `J_minus = [[0,1],[-1,0]] K`.

Their squares are +1 and −1 respectively. The off-diagonal antisymmetric matrix also gives an invariant alternating form for the compact representation. These constructions are factored over the unchanged actual W multiplicity. They do **not** select a physical reality sign, chirality, generation count, pairing, Dirac operator, or anomaly-cancellation prescription.

### This is the existing full Fock module, not another 32-dimensional space

Use the already implemented native creation/annihilation matrices, with

`Gamma_j = wedge_j + contraction_j`,

`Gamma_(j+5) = i (wedge_j − contraction_j)`.

Their product `Q = Gamma_0 Gamma_1 Gamma_2 Gamma_3 Gamma_4` is real, exchanges parity and satisfies `Q conjugate(Q)=1`. Its anti-linear action commutes with every native Spin generator. Let E_even inject the actual ordered even Fock basis into the full bit/Fock basis, and set

`P = [E_even, Q E_even]`.

P is unitary. For **all 45** actual compact Spin generators,

`(Gamma_a Gamma_b) P = P diag(S_ab, conjugate(S_ab))`.

Moreover `Q conjugate(P) = P J_plus_matrix`. Thus the auxiliary minimal completion has an explicit unitary intertwiner to the already existing full Fock module, including the actual particle-hole involution. The independent verifier reconstructs these identities from its standalone bit Clifford arithmetic. This does not identify every earlier physically equipped 32-dimensional carrier by size; further supplied metrics/operators must still be compared as equipment. In particular, it is a completion of the **left representation**, not a constructed same-parent 32-component S120 action. Completing the Hom representation would also conjugate its right source action; simply inserting a common 32-dimensional coefficient carrier into the old profile is not that construction.

## Architecture and boundary

Both new operations use the same `CCDRSession120Operations.Structural` owner and the existing Algebra → MathTool → typed-flow route:

- `native-action-compatibility-s123-c1`;
- `native-auxiliary-real-completion-s123-c1`.

They reuse Qi, ExactLieAlgebra, native source geometry and the single S121 law evaluator. Python is only an independent verifier. The prior source-isotropy data are reused only after exact full-object equality and the previously independently verified export's SHA256 pin; the new verifier does not claim a fresh re-solve of that inherited geometry.

## What this does not close

The derivation still lacks native selection of the physically required source/equipment and the remaining original SM arrows. An explicit U is not a theorem that the coefficient carrier is natively the Spin carrier. A maximal compatible kernel for supplied D/J/G/potential is not a native derivation of those inputs. The Fock comparison is not selection of the observed physical chiral spectrum or family multiplicity. The unresolved author and P7 gates remain unchanged; neither a conditional SM theorem nor the present obstruction/completion results can be relabelled a full SM derivation.

Original accounting remains 4,096 obligations and 2,207 references: 192 partial, 3 scientific/original-unproved and 3,901 not executed; no newly closed full original physical requirement is claimed. P7 remains `UNREPAIRED 15:0 / DNT`; original AD150, native AD229 and completed-S-only admission remain intact. Next implementation pointer: T15654.
