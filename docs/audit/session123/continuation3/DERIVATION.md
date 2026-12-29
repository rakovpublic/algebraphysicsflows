# Source-generated projector operators: T15657–T15659

## Contract and architecture

This continuation starts at `4262fd7afe29f5a7916aadc8c55cba15a333199f` in the same owned project. It consumes actual native source spinors, not a desired gauge algebra, charge table, family number or operator spectrum. Native source geometry remains the given mathematical input. A source-relative formula is not by itself a CCDR physical operator/adoption theorem.

The ambient algebra here is the existing **common diagonal compact Spin action across all source sites**. It is not an independent local Spin algebra at each vertex, an unrestricted local GL action, or a derived spacetime gauging.

Algebra → the SAME `CCDRSession120Operations.Structural` owner → MathTool → existing typed flow remains intact. The new class is `Session123SourceProjectorOperators`. Qi, ExactLieAlgebra and the single S121 evaluator/solver are reused. The existing restricted solver now exposes explicit nonduplicate law selections; there is no new production arithmetic or kernel engine.

## T15657: normalized source projectors, not an identity-only control

For each actual nonzero label `p_v` in the existing half-spin module S, form

`P_v = p_v p_v† / (p_v† p_v)`, `Q_w = 1 + Σ_v w_v P_v`, `w_v >= 0`.

Each P_v is Hermitian, rank one, idempotent and trace one. It is unchanged by any nonzero complex rescaling of p_v. For unitary U, `P(Up)=U P(p) U†`. Q_w is positive and invertible; the identity regularization and weights are explicit mathematical recipe choices, not selected physical dynamics. The default aggregate uses every labelled vertex with weight one, including repeated labels.

For a compact anti-Hermitian native generator A,

`[A,P_v]=0  iff  A p_v = i lambda_v p_v`.

One direction follows by invariance of the image line. Conversely the orthogonal complement of an invariant line is invariant for anti-Hermitian A, so its orthogonal projector commutes. The code solves the full real equations `[P_v,A]=0` inside **all 45 existing ambient Spin generators**, before comparing its kernel with the previous ray result. Thus a target ray algebra is not supplied as the candidate for this new solve.

The aggregate and the tuple are different equipment. Tuple isotropy is contained in aggregate isotropy; equality is computed, not presumed. The Hermitian Gram matrix `G_ab=tr(P_a P_b)` records the real span rank of the labelled projectors. Its rank is not a physical scalar or Higgs count.

The original native labels/pure-spinor geometry retain their previous independent SHA/full-object certificate. The new projector construction and ambient tuple/aggregate centralizers are freshly reconstructed and solved; this must not be described as a fresh derivation of all original native geometry.

## T15658: actual source-generated affine pencils and maximal ambient kernels

The operator coefficients in native spin coordinates are

`D_0 = Q_1 = 1 + Σ P_v`, `D_(v+1)=P_v`.

Unlike an arbitrary supplied D, these coefficients are constructed from the actual source labels. They act by the same left coefficient operator at every source site. If `f_v=F_v U^-1 C p_v`, applying coefficient d replaces C by dC, so every base/affine coefficient preserves the entire generated profile. No discarded off-profile equation is used.

The old coefficient identification U and inclusion frames F_v are explicit coordinate donors. With `B_v=F_v U^-1`, transport the native mathematical metric and real structure as

`G_v=(B_v^-1)† B_v^-1`, `M_v=B_v conjugate(B_v^-1)`,

and transport every operator by B_v. These replace, rather than secretly adopt, any supplied metric/J/D from the donor. The scalar count equals the number of labelled coefficient directions; all `n²` real scalar endomorphisms remain solver unknowns.

Two explicitly labelled comparison potentials are implemented with scalar K=1:

- RADIAL_QUARTIC: `(Σ phi_v²)²`;
- LABEL_QUARTIC: `Σ phi_v⁴`.

These are not claimed to be native physical potentials. In particular the local quartic is not selected because a desired gauge group is wanted: its consequence is separately proved and compared with the radial policy, and neither is adopted physically.

Use the actual OPERATOR completion from continuation2, with explicit J-square sign. In the canonical minus-sign frame, the completed base odd Hessian is

`H_0 = alpha [[0,-2 conjugate(Q_1)],[2 Q_1,0]]`.

For nonzero alpha it is nondegenerate, including its generated-profile pullback. The plus-sign Hermitian-operator completion can instead have zero odd Hessian; no nondegeneracy is inferred for that other sign.

The maximal completed strict joint kernel is the original six-law kernel (scalar kinetic/potential, base/affine operators, pairing, profile), by the continuation2 theorem. Here the original law evaluator is restricted to the **whole ambient Spin algebra plus every scalar generator**, not merely to the previously computed ray subalgebra. This supplies a full ambient answer even when scalar compensation enlarges its native image.

On the slice S=0, the affine equations are exactly `[P_v,A]=0`; the aggregate equation then adds nothing. The **entire fixed-scalar kernel**, not just an included set of generators, is therefore the recovered tuple/ray stabilizer.

For LABEL_QUARTIC, the independent monomials `phi_i³ phi_j` in its infinitesimal variation have coefficients `4 S_ij`. Every S_ij vanishes. Hence the complete ambient joint kernel is exactly the tuple stabilizer with S=0. This is a polynomial consequence of the explicit comparison potential, not omission of the scalar variables. For RADIAL_QUARTIC, scalar rotations are retained and actual affine equations decide whether they compensate additional ambient generators. No universal equality to the fixed-scalar answer is asserted.

For the radial comparison, let `W(phi)=Σ phi_v P_v` and `k=n-rank(Gram)`. The pure-scalar kernel is exactly `so(ker W)`, of dimension `k(k-1)/2`: kinetic invariance makes S skew, while the affine equations with A=0 say WS=0. Thus Im S lies in ker W, and skewness forces S to vanish on its orthogonal complement. Conversely every such skew endomorphism satisfies all six laws. Repeated/dependent labels can therefore create uncoupled scalar rotations in this explicit policy; these are not charged Higgs directions or a reason to freeze scalar unknowns.

The scalar coordinates in the exact-ray local-quartic model transform trivially under this recovered algebra: they are **not a derived Higgs doublet**, even if a finite example happens to have four real coordinates. No field-count-to-representation inference is allowed.

### Independent faithful coefficient reduction

All native ambient left generators and every d_a are transported repeated coefficient blocks. Every such generator preserves the generated profile. Transforming each site by B_v (and its conjugate in the completion) makes the metric/J/operators identical at all sites. Therefore each nine-law constraint is equivalent to its constraint on one full coefficient block plus all n scalar variables. Repeating/conjugating blocks adds no new null condition; it does not delete a field component or scalar generator.

The independent program checks the actual full field/profile J/G/D/H and leakage, reconstructs the entire ambient completed **nine-law** coefficient system directly, and compares its maximum kernel with the Java six-law result. For each exported law it compares complete parameter kernels under this reduction, not byte identity of redundant coordinate-specific equation rows. This is not permission to replace an arbitrary nonlocal/source-dependent operator by a coefficient block; the verified repeated-block hypotheses are essential.

## T15659: actual native arrows and the nonnaturality of unweighted sums

For an actual label-preserving native cochain arrow `f:V_from→V_to`, let `L_vw=1` when f(v)=w and let `c_w=|f^-1(w)|`. Then

`P_from,v=P_to,f(v)`, `Q_from,1 = Q_to,c`.

The **weighted** moment square is exact. Its target weights depend on the particular arrow: this is a push-forward identity, not a single selected equipage that turns the default unweighted catalog into a natural physical action. The naive default aggregate has retained defect

`Q_from,1 - Q_to,1 = Σ_w (c_w-1) P_to,w`.

It need not vanish, even on an injective native arrow. Missing vertices matter just as repeated vertices do. No weights are silently adjusted to force a physical naturality claim.

Scalar coefficients push forward by `L^T`; their identity-kinetic defect on the source coefficients is `1-L L^T`. An injective label map is isometric for that push, but this does not cure the unweighted base-operator defect.

The implementation constructs actual canonical-coordinate, minus-sign completed field and split-profile pullbacks: `T=L⊗1`, `P=R_from T E_to`. It verifies `E_from P=T E_to` and the anti-linear J square. It exports both full-field and profile-restricted unweighted operator defects, and verifies that the count-weighted target operator intertwines on the entire fields. These are geometry arrows in the stated canonical completion, **not arbitrary equipped-pencil arrows** with unrelated frames/signs/potentials and not new P7 physical arrows.

## Exact storage repair after the first runtime epoch

M0 compiled the implementation and executed all 148 affected tests: zero assertion failures and three errors. The two projector-pencil tests exhausted the same 1800m test heap while `Restricted` retained dense full-field coefficient rectangles containing separately allocated exact zeros; the rejection test then hit a secondary null reference because its pencil fixture had not completed. The geometry/covariance and native-arrow tests and the 142 existing tests completed. These failures remain in the audit; they are not successful gates.

The repair changes only retained storage inside the SAME `Session121ActionLaws.Restricted` assembler. For every identical original law, flat row index and parameter column, a coefficient is stored iff nonzero. A TreeMap restores ascending original flat-row order. An omitted row is precisely a row the original `trim` would remove after all columns. Defaults in a retained row are the same exact zero. Therefore every trimmed equation matrix is identical; no field component, scalar variable, nonzero coefficient or law is dropped. The original `laws.defects`, Qi arithmetic, trim/join/kernel and bracket validation are unchanged. The rerun uses identical test assertions and the same heap, not a relaxed gate or an alternative solver.

## Independent bounded-run repair

The first independent run E0 completed the 16 fresh projector geometries and the first pencil, then reached the second pencil before its 1200s watchdog expired. It has no accepted final receipt. E1 is a fresh run. Its verifier-only performance change reuses the EXISTING standalone monic/proportional real-row deduplicator before the UNCHANGED legacy exact Gaussian kernel. All nine completed law defects and all scalar unknowns are still constructed independently. Zero rows impose nothing; multiplying a real equation by its nonzero leading coefficient inverse and retaining one copy of repeated monic rows preserves every null condition. Complex-row matrices retain the unchanged path. The canonical RREF is unchanged by this equivalent row presentation. Five direct legacy-kernel examples (dependent rows, empty/all-zero constraints, full rank, complex fallback) accompany the eight inherited exact-zero primitive checks. No Java production or test code changes in this repair.

## Boundary

Recovering the raw-source ray stabilizer is not identification with the earlier marked Standard Model embedding: the existing native edge comparisons retain their nonzero marked/raw defects and distinct central moments. Equal dimensions cannot replace that missing representation/embedding comparison.

The asynchronous one-dimension saturation core, 4096 original obligations/2207 references, P7 `UNREPAIRED 15:0 / DNT`, original AD150, native AD229 and completed-S-only gate remain unchanged. Source-relative projector formulas still do not select a physical source, Dirac/kinetic law, J sign, potential, chirality, family count, interactions or a spacetime gauging. No new author adoption or full original physical closure is claimed. Full structural SM remains open. Next unused task after this allocation: **T15660**.

Actual final receipts, failures if any and source/artifact hashes belong to VERIFICATION.json and the external release binding, not to predictions in this proof.
