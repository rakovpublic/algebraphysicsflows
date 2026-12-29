# Session123 continuation 2 — completed source and equipped action

## Scope

T15654–T15656 construct an actual split source profile, local J, pairing, affine operators and maximal native/scalar compatibility through the **same S121 nine-law evaluator**. This goes beyond the preceding module-only comparison. Everything is core-relative finite algebra: the supplied source/equipment, coefficient identification and explicit lift/sign are not promoted to native physical selections. No SM charge table, desired gauge dimension, family number or new author adoption enters the production construction.

The original supplied action supplies its real scalar variables, kinetic form, polynomial potential and normalization alpha. There is no scalar doubling or restriction to inert scalars. All joint unknowns remain `g_ray ⊕ gl(m,R)`.

## T15654: conjugate the actual source profile

Write the original full field space as F, its generated coefficient/profile space as P, and its actual moving-frame split maps as `E:P→F`, `R:F→P`, with `R E=1`. The genuine conjugate completion has

`F_c = F ⊕ conjugate(F)`, `P_c = P ⊕ conjugate(P)`,

`E_c = diag(E,conjugate(E))`, `R_c = diag(R,conjugate(R))`.

Actual field indices are interleaved at each source site, while profile coordinates use sector order. The implementation and independent verifier perform that permutation explicitly. No equality of dimensions is used to replace E_c by a common old profile.

For epsilon=±1 let

`J_c = [[0,1],[epsilon,0]] K`, `J_P = [[0,1],[epsilon,0]] K`.

Then `J_c²=epsilon`, and the **entire** profile square is

`J_c,matrix conjugate(E_c) = E_c J_P,matrix`.

Together with `R_c E_c=1`, this supplies an actual anti-linear real/quaternionic structure on the completed generated profile. Arbitrary off-profile fields reject rather than being projected. Duplicating E instead of conjugating its second sector generally breaks the square; a complex, nonunitary moving-frame control exports a genuine nonzero defect.

The completed pairing is `G_c=diag(G,conjugate(G))`. It is Hermitian and J_c is an anti-isometry for either epsilon, including degenerate/indefinite G. This is transport of supplied equipment, not physical metric selection.

The generic transformed-equipment constructor in `Session121ActionLaws` validates all actual matrices and split maps. Its original `parents` retain the scalar-context/provenance donor; the new explicit coefficient carrier/profile are **not asserted equal** to the old S120 carrier. The original constructor and its scalar-law evaluation remain intact. No duplicate production law solver is introduced.

## T15655: two different lifts, with exact kernel theorems

Let D_a be every original base/affine operator coefficient and let `B_a=M† G D_a`, where M is the original represented anti-linear matrix. Original odd Hessians are `H_a=alpha(B_a−B_a^T)`.

### A. Operator-preserving lift

`D_c,a = diag(D_a,conjugate(D_a))`.

This transports the actual operators to the genuine completed source. Their profile leakage is computed exactly as

`D_c,a E_c − E_c R_c D_c,a E_c`.

No vanishing leakage is inferred from action pullback or symmetry. Canonical J_c commutes with D_c,a as an anti-linear map. The new odd Hessian is computed from the new actual J_c/G_c/D_c; **it need not preserve the original odd action**. Indeed its sector-diagonal Hessian blocks vanish, while the original ones need not.

For candidate field `X_c=diag(X,conjugate(X))`, the full strict joint kernel of this lift equals precisely the original six-law kernel:

1. scalar kinetic variation;
2. scalar potential variation;
3. base operator equivariance;
4. affine operator equivariance, with all scalar compensation;
5. supplied G pairing invariance;
6. original profile preservation by X.

**Proof.** Completed operator/pairing/profile equations are the original equations and their conjugates. The J law is automatic. Pairing and J compatibility imply `X_c^T J_c† G_c = −J_c† G_c X_c`; hence the variation of each raw bilinear is `J_c† G_c` times its operator-equivariance defect, including the complete scalar-affine compensation. The two odd-Hessian laws therefore add no further restriction. Conversely, each of the six equations occurs as an actual component of the strict completed laws. This proves equality of complete joint parameter spaces, not merely native images or dimensions, without assuming G invertible or alpha real. The independent verifier reconstructs and compares these kernels directly.

In particular the **old local J constraint is not inherited**. The previous zero-phase theorem applied to a different, undoubled local-J contract and cannot be imposed again on this genuine conjugate completion.

### B. Odd-action-preserving lift

Anti-isometry gives `M†G=conjugate(G) M^{-1}`. Put `T_a=M^{-1}D_a` and define

`D_c,a = [[0,conjugate(T_a)],[epsilon T_a,0]]`.

Then direct multiplication gives

`J_c† G_c D_c,a = diag(B_a,conjugate(B_a))`.

Thus the upper sector preserves the entire original odd action; the lower unnormalised bilinear is its conjugate. The actual normalized Hessian is

`H_c,a = diag(alpha(B_a−B_a^T), alpha conjugate(B_a−B_a^T))`.

For complex alpha the second block is **not** silently replaced by `conjugate(H_a)`. Both real and imaginary alpha are executed controls.

For real joint Lie coordinates (including real scalar generators), the two completed odd variations vanish exactly when the original one does. If alpha=0 both are zero; otherwise conjugation preserves the null condition. Scalar equations are unchanged. Consequently

`K_action(completed odd lift) = K_action(original)`

for **both** native Hom and left representations, with all scalar compensation retained. The Java construction and independent reconstruction compare full column spaces.

This is not generally equality of strict kernels: the new actual off-diagonal operator coefficients have their own intertwining equations, and neither old operator compatibility nor old-J compatibility may be imported as a substitute. Where G is nondegenerate, pairing turns the new operator defects into unskewed B_a-invariance defects; preserving only the skew Hessian may be weaker. Leakage is still computed, and a nonzero-leakage example is retained rather than falsely admitted as an invariant operator domain.

## T15656: conjugated right source, global center, and non-vacuous native symmetry

For the original labelled-ray generator A, write `A p_v=i lambda_v p_v`. In native spin coordinates the correct completed Hom action is

`diag(A−i lambda_v, conjugate(A)+i lambda_v)`.

Through the preceding explicit full-Fock intertwiner this is the full Spin action minus `i lambda_v` times **chirality**, not minus `i lambda_v` times the full identity. The second right source action has been conjugated too. Frames and the supplied coefficient-to-spin identification are transported on both sides.

The naive common-right-source action instead subtracts the same phase on both sectors. It has a genuine J defect whenever the phase is nonzero. Globally the primitive Spin volume acts by a nonreal scalar z on S and W. The correct completed Hom center action is the identity on both sectors, while the naive full-Fock/common-right construction has actions `1` and `conjugate(z)/z=−1`. Its commutator with the actual anti-linear J_c has **full completed-field rank**. The implementation exports all three center actions and the exact defect; no group identification is guessed from dimensions.

### An actual full-native-ray construction, not a zero-action trick

Take the mathematical supplied-equipment comparison with identity coefficient-to-spin identification and inclusion frames, G=1, original D_0=1, vanishing affine fermion coefficients, epsilon=−1 and the operator-preserving lift. Then

`H_c,0 = −2 alpha J_c,matrix`.

For nonzero alpha it is nondegenerate. Every native ray generator acts by an anti-Hermitian X, and its conjugate pair commutes with J_c and preserves the actual completed profile. D_0 is the identity and preserves the domain. Therefore **every native ray direction** survives the completed strict kernel (with scalar generator zero), for any admitted source; Gram connectivity is unnecessary. With one scalar, K=1 and V=phi², its scalar-only symmetry is zero, so the joint kernel is exactly the full native ray algebra. A second control uses epsilon=+1 and original D_0=i1, again with a nondegenerate completed Hessian and complex moving frames.

This is a constructive conditional existence theorem. It does **not** choose a source with a desired Lie algebra, derive D=1 or i1, select a reality sign, produce physical interactions, or prove that this is the native physical action. Tests compare the kernel to the source's computed ray dimension, never to an SM dimension constant. The original undoubled strict kernel is also retained for comparison.

### Why native operator selection is still a mathematical obligation

The present finite-equipment premises alone do not force the full ray algebra. Keep the same source, G=1, epsilon=−1, zero affine couplings and the same completed profile. In place of D_0=1, take the same positive diagonal coefficient matrix with pairwise distinct entries at every site. It still preserves the generated profile, the completed odd Hessian is still nondegenerate, and all split/J/pairing conditions hold. Its native strict kernel is now the intersection of the native ray algebra with the diagonal coefficient matrices, hence abelian. For a nonabelian native ray algebra this is a proper subalgebra. Thus even domain closure and nondegeneracy do not supply operator selection. This is a universal comparison proof, not an additional executed catalog case, and it does not deny further constraints from the full CCDR working axioms.

## Architecture, evidence and remaining boundary

`native-completed-source-action-s123-c2` is registered in the same `CCDRSession120Operations.Structural` owner, uses the existing Algebra → MathTool → typed-flow route, and enlarges the required graph inventory. Qi, ExactLieAlgebra, the native representation and the **single** S121 law evaluator are reused. Python only independently verifies; exact sparse row assembly drops only zero rows and introduces no production solver.

Four executed cases passed both the final Java and independent exact gates: operator/epsilon−/identity; operator/epsilon+/complex frames; odd-action/epsilon+/real alpha; odd-action/epsilon−/imaginary alpha. Final actual receipts, failures if any, counts and byte binding are recorded in VERIFICATION.json, not inferred from this proof. The finite catalog's native geometry is reused only by complete-object equality plus its prior independently verified SHA256 pin; no new isotropy re-solve is claimed.

The core asynchronous one-dimension saturation assumption, 4,096 original obligations/2,207 references, P7 `UNREPAIRED 15:0 / DNT`, original AD150, native AD229 and completed-S-only gates are unchanged. No new complete original physical closure is claimed. Native source/equipment, physical interaction/chirality/family selection and the remaining original arrows still prevent a full structural SM conclusion. Next unused task after this allocation: **T15657**.
