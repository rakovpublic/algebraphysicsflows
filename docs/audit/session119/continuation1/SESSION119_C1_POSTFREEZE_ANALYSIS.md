# Session119 C1 — post-freeze line-valued action and coupling analysis

Written after frozen source commit `87445bea40a601645309116c9347e172208aea10`, while the affected pair was running. This is **analytical only**, outside the as-used input manifest and outside the finite acceptance counts. The frozen production/test/driver/proof bytes are not changed.

## 1. Exact line-valued Schur gluing

The frozen split-frame theorem has a useful genuinely global extension. Let light and complementary fields be sections of equipped bundles E_l and E_n, and let a complex-bilinear quadratic take values in an actual action line L. Choose local coordinates with field transition x_beta=g x_alpha, block g=diag(g_l,g_n), and action-line coordinate transition q_beta=tau q_alpha. Then its coefficient transforms as

`K_beta=tau g^(-T) K_alpha g^-1`.

If the complementary block H_n is actually nondegenerate, its inverse transforms as

`H_n,beta^-1=tau^-1 g_n H_n,alpha^-1 g_n^T`.

Consequently the exact effective coefficient and stationary lift transform by

`S_beta=tau g_l^(-T) S_alpha g_l^-1`,

`J_eff,beta=g J_eff,alpha g_l^-1`.

The two powers of tau in the off-diagonal blocks and the inverse power in H_n^-1 leave exactly one action-line weight. Thus the Schur action and stationary graph glue **without choosing a global trivialization of L**. The lift has no extra action-line factor because it cancels between H_n^-1 and C. Ordered cocycles give the same result on triple overlaps by direct substitution.

The Hermitian version uses dagger and an actual real/Hermitian density-line convention: for a real-valued Hermitian quadratic, tau must respect its real structure (positive real transitions for a positive density line). An arbitrary complex tau does not preserve K†=K. No unprovided reality/trivialization is hidden by applying the bilinear formula to a Hermitian action.

This extension needs the actual line, fields, splitting and transition data. It proves equipped gluing, not their physical source derivation.

## 2. The exact determinant-line consequence, not a new adoption

For complementary rank h in the bilinear case,

`det H_n,beta=tau^h det(g_n)^(-2) det H_n,alpha`.

Therefore a nowhere-degenerate H_n gives a nowhere-zero section of

`(det E_n*)^2 tensor L^h`.

Triviality of that determinant line is a necessary consequence of the assumed nondegenerate bilinear coefficient, not an independently adopted volume form. It is not, by itself, sufficient for a nondegenerate symmetric/alternating form or a physical mass term. An alternating coefficient also has its usual even-rank requirement on the **complete domain on which it is alternating**, not on an isolated family factor falsely identified with the full native fermion space.

For smooth finite bundles, pointwise invertibility makes the inverse smooth on the nondegenerate locus. It does not automatically give a bounded inverse between global Hilbert/Sobolev domains on a noncompact base, select a physical gap, or fix a normal boundary extension. Those are distinct operator-domain comparisons when a physical construction requires them.

## 3. A charged scalar pencil retains the correct global operator weights

Let the pencil parameter be a section t of an equipped line M, with coordinate transition t_beta=mu t_alpha. Write the local source coefficient as

`K(t)=K_0+t K_1`,

with complementary block H_n=H_n,0 independent of t. Then the coefficient transformations must be

`K_0,beta=tau g^(-*) K_0,alpha g^-1`,

`K_1,beta=tau mu^-1 g^(-*) K_1,alpha g^-1`.

Here star is the declared pairing dual, with the appropriate real convention in the Hermitian case. The exact effective coefficients derived in the frozen proof have weights

`S_j,beta=tau mu^-j g_l^(-*) S_j,alpha g_l^-1`, for j=0,1,2.

In particular `-B_1 H_n^-1 C_1` has line weight L tensor M^-2. Multiplication by t^2 supplies M^2, so the resulting higher interaction remains L-valued. A nontrivial scalar or determinant line does not license deleting this coefficient, replacing it by an unweighted constant, or calling it a globally defined scalar matrix.

For an actual multiplet rather than a line, the same computation places quadratic coefficients in the appropriate symmetric tensor of the scalar dual bundle. For a complex Hermitian scalar interaction, the real components or t/bar(t) types must be retained explicitly; the one-parameter Hermitian control in the finite pair does not identify the physical complex weak doublet with one real scalar.

Thus the new source-image calculation is compatible with global line bookkeeping and does not manufacture a missing source coupling/line section. This is a positive tensor-weight consequence, not a new species or gauge selection rule.

## 4. Source-arrow action descent also requires an actual line comparison

The radical criterion in the frozen proof compares Q_L with T* Q_K T. Globally this equation is meaningful only after an actual comparison of the corresponding action/density lines has been supplied. With that comparison, the local condition that both arguments annihilate ker T is invariant under compatible field and line changes, and uniqueness of the descended coefficient makes the local descended forms glue.

Without a line comparison there is no well-typed global defect to set to zero. A local epsilon, a choice of matrix coordinates or an intrinsic family coisometry does not supply that comparison. Rank-changing source morphisms are still not interchangeable with invertible atlas transitions.

## 5. Further universal source-frame consequence after the finite pair

This part was developed after S119C1K0 passed and is likewise analytical only. It extends the generated-profile comparison beyond literal equal-label coordinate arrows, without asserting that every physical P7 morphism has been represented.

Let P_K and P_L be any finite nonzero-label matrices in the native internal space W, let J be an actual vertex pullback, let g be an invertible internal comparison, and let sigma be identity or complex conjugation. Assume the **actual matrix equation**

`P_K=g sigma(P_L) J^T`.

An arbitrary GL(W) matrix is not thereby declared a physical Spin/gauge map. Additional Clifford, polarization, real/line, graph and metric equations remain required whenever that geometric category is claimed.

Since left multiplication by g preserves all column relations, the coordinate-profile spaces obey

`J sigma(F_L) subset F_K`, with `F_A=row(P_A)^T`.

Using the source-determined inclusions and retractions, define

`T=R_K J sigma(I_L)`.

Then `I_K T=J sigma(I_L)`. If X_L=Z_L I_L^T is an actual generated field, its coupled pullback is

`X_K=g sigma(X_L) J^T=(g sigma(Z_L) T^T) I_K^T`.

Thus the SAME generated module has the exact internal/family comparison, not a supplied external B matrix. In particular, at the same source vertex set, a common invertible internal frame changes P but not its relation/profile subspace F. With source-determined pivot coordinates its I is unchanged. A common internal frame does not secretly introduce a new independent family gauge action.

The family map is surjective: the induced map span(P_K)->sigma(span(P_L)) obtained by removing g is injective, and the evaluation-dual map is surjective. Therefore `rank P_K <= rank P_L`; equal-rank arrows are family isomorphisms, but an actual rank-losing arrow does not become invertible by an internal frame or a semilinear change.

For two composable comparisons the exact laws are

`g_12=g_1 sigma_1(g_2)`, `T_12=T_1 sigma_1(T_2)`, `J_12=J_1 J_2`.

The family identity follows by inserting `I_L R_L` on the already-proved image of `J_2 sigma_2(I_M)`. This is a universal composition proof on the class specified by the actual label equation, not a finite-catalogue inference. It retains the ordered middle-parent and semilinear variance rather than treating an antilinear map as linear.

An intrinsic metric comparison additionally needs the actual transported internal Hermitian form. If P is changed by nonunitary g while that form is incorrectly held fixed, its Gram matrix generally changes. If the form is transported by `h'=g^(-dagger) h g^-1`, then the corresponding Gram comparison is preserved. No physical kinetic identification follows merely from the coordinate relation.

This gives a complete algebraic transfer on the declared linear/semilinear label-comparison class. It does not prove that physical source admission equals the generated module, that physical eligible objects all have rank three, that every original P7/Frame arrow satisfies the needed full geometric equations, or that a constant external family trivialization exists. Those are the missing source/global implications, not assumptions removed by this proof.

All of these conclusions preserve the full-SM residual: physical source admission/operator/domain/eligibility, uniform rank-three/common B, scalar exclusivity and full same-object global source action are not established. They neither prove fixed-law independence nor justify target-shaped equipment elimination.
