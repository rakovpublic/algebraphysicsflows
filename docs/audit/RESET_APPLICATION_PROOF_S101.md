# Reset application and witnessed affine-module transport

## Exact hypotheses and construction

A valid ResetDifferentialCertificate supplies an immutable explicit map kind, its declared region and exact producer identity. The new operations consume this actual certificate, not just a rank or a metric projection. For DECLARED_LINEAR_MAP the matrix J denotes the entire declared coordinate-vector map y=Jx, not an approximation to an unknown nonlinear map. Its source does not identify the coordinates with all physical fields. Native reset remains false.

For the existing declared scalar square/absolute-value kinds, the pre-state must match the parent's recorded evaluation point. The actual maps are x^2 and |x|. Their values are computed directly. In particular at x=2, square returns4, not the derivative-times-state value8. At |x|=0 the map value0 exists while the differential does not; no Jacobian or rank is invented.

Absent map or pre-state returns RESET_TRANSPORT_NOT_DERIVED with no post-state. A pre-state is never reused as a missing post-state. Constraint dimensions are validated even when the point is absent.

## Affine constraint-module theorem

For the declared linear map J, let pre-constraint residual be Ax-b, post-constraint residual Cy-d, and let T be a supplied exact rational coefficient matrix. The operation checks both CJ=TA and Tb=d, with independently recorded generator and constant residuals. If both hold, then for every x:

C(Jx)-d = TAx-Tb = T(Ax-b).

Thus a pre-constraint-satisfying point maps to a post-constraint-satisfying point. This proves the implication globally in the declared vector model. It is not inferred from a fixture. A point outside the pre-constraint set does not invalidate the module identity, but no constraint satisfaction is claimed for that point merely from the identity.

The returned witness test is sufficient, not a complete ideal-membership solver, nor a derivation of T from source physics. The current constant-coefficient affine module does not implement general nonlinear ideal/module transport.

## Exact counterexamples and boundaries

1. J=I, A=(1,0), C=(0,1), b=d=0 and T=0: at x=(0,0) both point residuals vanish, but CJ-TA=(0,1) is nonzero. Point agreement does not prove the map transports the constraint module.
2. J=diag(2,3), A=C=(1,0), b=1, d=3 and T=2: generator commutation holds but Tb-d=-1. Both equations are necessary for this witnessed residual identity.
3. J=diag(0,1), A=C=(1,0), b=d=1 and T=1: x=(1,7) satisfies the pre-constraint; its actual post-state(0,7) violates the post-constraint. Pre-fold verification cannot substitute for post-fold verification.
4. For square at2, pre x=2 and post y=4 can satisfy separately supplied point constraints, but the current operation returns NONLINEAR_CONSTRAINT_TRANSPORT_NOT_DERIVED, not a global module proof.
5. The nonsmooth scalar absolute-value map has one-sided derivatives-1 and+1 at0, no classical derivative there and a zero-dimensional fibre over0. Square at0 has differential nullity1 but a zero-dimensional fibre, so constant-rank hypotheses matter. The previous differential/fibre implementation and regressions retain these distinctions; general stratified gluing/tangent-cone machinery is not implemented by this extension.

## Provenance and scope

The two new registered operations are NativeResetDifferential.apply-reset and NativeResetDifferential.constraint-transport in the existing algebra. Positive tests execute through MathTool typed flows. No second reset/rank engine or shadow registry was added. Parent/child operation IDs, run IDs, input/output hashes and canonical certificate payloads are exported from actual executions.

A declared coordinate-vector map does not prove separate metric, matter, Weyl, gauge or entropy/content transport. General multi-field reset semantics remain unimplemented, not a scientific no-go. No q_metric/full-Jacobian nullity is substituted for native event rank; a source-prescribed event count is not computed from these comparator maps. AD-214 remains in force.

Execution and independent evidence are RESET_STATE_EXECUTION_S101.json, RESET_STATE_OBSERVATIONS_S101.jsonl and RESET_STATE_INDEPENDENT_S101.json. The Python checker uses Fraction arithmetic to recompute map values, parent ranks/kernels, witnessed generator/constant/residual identities and actual parent/child hash bindings; Java expected values are not imported. General reasoning above, rather than the number of fixtures, establishes the conditional theorem.
