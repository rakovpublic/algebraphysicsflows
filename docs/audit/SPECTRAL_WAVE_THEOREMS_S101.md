# Spectral wave T8254–T8262: claims, proofs and implementation frontier

> Historical implementation boundary: the rational-split limitations below describe source6857a1c5. The algebraic implementation frontier is superseded by SPECTRAL_ALGEBRAIC_PROOF_S101.md and the actual64-test/247+248-check follow-up records. The covariance/restriction proofs and no-native-adoption boundaries remain in force.

## Evidence boundary

The original prompt §§0.3, 0.6, 3.3–3.5 and tasks T8254–T8262 prescribe the mathematical questions, not additional source axioms. Existing Q101 quote pack and AUTHOR_DECISIONS_S101.json remain the source/AD records; AD-93 is not adopted by this implementation. All new matrix inputs are explicit declarations/comparators. None of the following supplies a native CCDR update law, full reset, admissible source frame or P7 carrier bridge.

Production: NativeLocalDynamics.spectral-flag and NativeLocalDynamics.spectral-restriction, registered in the existing algebra and executed via ConcreteMathematics → MathTool → public typed flow. Reuses RationalMatrix's characteristic polynomial, rational-root, eigenspace and exact inverse machinery. No second eigensolver.

## T8254, T8258: metric covariance and canonical projector

Hypotheses: finite-dimensional real spatial vector space; positive-definite symmetric g; symmetric covariant U; M=g^-1 U. Then g(Mx,y)=g(x,My). By the finite-dimensional spectral theorem, V is the g-orthogonal direct sum of real eigenspaces. For a set I consisting of whole eigenspaces let B contain any basis of their direct sum. Its Gram matrix G=B^T g B is positive definite, hence invertible. Set P=B G^-1 B^T g (P=0 for the empty space).

Direct multiplication gives P²=P, P^Tg=gP, im(P)=im(B), and ker(P)=im(B) perpendicular_g. This characterizes P uniquely. Replacing B by BC for invertible C leaves the formula unchanged. Because each selected eigenspace is M-invariant and its orthogonal complement is invariant by self-adjointness, PM=MP.

Under any invertible rational coordinate change S, g'=S^TgS, U'=S^TUS, M'=S^-1MS and B'=S^-1B, so P'=S^-1PS. An orthonormal frame change is the special case preserving g. For a supplied finite admissible frame, transform the frame vectors as S^-1e as well: its Rayleigh values and minimum-axis count are unchanged. This does not identify that finite minimum with the continuous spectral minimum or invent an admissible source frame.

Java verifies idempotence, g-self-adjointness, commutation and exact rank of every returned canonical projector. The independent Python checker computes Lagrange polynomial projectors instead of the Java Gram construction, across exact rational coordinate shears.

## T8255–T8257: exact spectra, gap and tie boundary

For rational g,U, M is rational and self-adjoint with respect to g. Existing exact characteristic/rational-root/eigenspace methods are reused. A rational root's geometric dimension is checked against its algebraic multiplicity. Only if all multiplicities sum to dim(V) is the rational spectrum declared exhaustive. This is a sufficient exact certificate, not a numerical diagonalization.

If lambda_k < lambda_(k+1), the first k eigenvectors comprise whole eigenspaces; the preceding unique projector gives the canonical flag. k=0 and k=n are the zero/whole spaces when the currently implemented spectrum branch is certified. If k splits an eigenspace E of dimension d and r dimensions must be chosen within E, return the full E projector, the lower spectral prefix, and the ambiguity dimension r(d-r). No rank-k projector is returned. Every r-plane in E is invariant under M, but the orthogonal stabilizer of M acts nontrivially on these planes. Thus no such plane is canonical from M alone. The r(d-r) count follows from the graph charts Hom(R^r,R^(d-r)) of the real Grassmannian, not from eigenvalue numerology.

**Outstanding implementation:** rational eigenvalues do not exhaust e.g. [[0,1],[1,1]], whose characteristic polynomial is x²-x-1. Current code returns ALGEBRAIC_EXTENSION_REQUIRED, with the exact polynomial, and withholds minimum eigenvalue/q_sel/projector rather than pretending no real eigenvectors exist. A general exact real-algebraic field/isolating-interval implementation is still needed. This is a documented non-implementation frontier, not RESOURCE_LIMIT, not NO_GO, and not full T8255/T8256 completion. No floating-point fallback is used.

Signed U is permitted; its minimum need not mean least physical occupancy. The operation never normalizes by trace. In particular zero trace and zero U are not silently epsilon-regularized.

## T8259–T8261: conditional G7 restriction theorem

Hypotheses: M self-adjoint for positive g; a nonzero eigenline L=span(v), Mv=lambda v; next spatial space exactly L perpendicular_g; next metric/tensor are the corresponding restrictions; no unrepresented fresh content/tensor update. Normalizing v is unnecessary for the eigenline theorem.

For w perpendicular_g v, g(Mw,v)=g(w,Mv)=lambda g(w,v)=0, so L perpendicular_g is invariant. Choose an orthonormal eigenbasis with v/||v|| as one vector within its eigenspace. On the complement M therefore has the original multiset of eigenvalues with one occurrence of lambda removed. Repeated eigenvalues remain repeated as appropriate; a tied eigenline is not itself canonically selected. This proves restricted-spectrum preservation under exactly the stated hypotheses.

In a rational complement basis C, g'=C^TgC, U'=C^TUC and M'=(g')^-1U'. The implementation checks the exact eigenline residual and MC=CM'. It returns CONDITIONAL_ON_AD93 only when these algebraic conditions pass, never a source-native theorem. This supplies no physical reset or evolution generator.

Without the eigenline hypothesis, let M=diag(1,3), v=(1,1), C=(1,-1). The compressed eigenvalue is (C^TMC)/(C^TC)=2, neither 1 nor 3, and MC != CM'. The code returns SELECTED_LINE_NOT_EIGENLINE, not an eigenvalue-deletion claim.

## T8262: restriction is not re-evaluation

Even when v=e1 for M=diag(1,3), the compression on e2 is 3. A freshly declared post-tensor 9 is consistent as independent input but is not that restriction. Code compares the supplied post-tensor with C^TUC and returns POST_TENSOR_NOT_RESTRICTION on mismatch. For the fixed complement coordinates, equality to the compressed operator requires g_plus=C^TgC and U_plus=C^TUC. More generally, a supplied identification T from the complement to the post-space must intertwine the actual operators, M_plus T=T M_restricted (and preserve the declared metric when an isometry is claimed). These are additional exact equations, not consequences of deleting an axis. Actual content/tensor transport or such an intertwiner is needed; no source law is inferred from equality in one fixture.

## Executable evidence

Initial Maven source d74ecb7f24125d4f33c1369beff52be19e281e55: 35/35 tests. Export-enhanced source 6857a1c5f544e04183f882ebd8b8670c4a085f68: SpatialSpectralFlagTest12/12, NativeTransitionAndResetTest16/16, Session101SafeguardsTest8/8, Session100CriticalDerivationTest17/17, total53/53, no failures/errors/skips. The independent fraction checker passes255/255 and verifies10 exported actual operation/run/hash records; it does not import Java-produced expected values. See WAVE_B_SPECTRAL_EXECUTION_S101.json for tree, command, toolchain and log digest. Examples test the implementation; the general implications above are the mathematical proofs, not conclusions drawn from the example count.
