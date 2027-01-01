# SESSION 134 verification record

## T15867

- `mvn -B -f groupimp/pom.xml -Dtest=Session133GinspargWilsonSpectralPairingTest test`: **BUILD SUCCESS**, 4 tests, 0 failures/errors/skips (finished 2026-12-31 21:43:53 UTC).
- `python3 tools/verify_session134_trace_correction.py`: **PASS** exact rational indices 1, 2, 4 and independent locality/spectral-bound counterexamples.
- Production scope: supplied finite certified overlap parent; trace identity, not physical chiral gauge measure.
## T15868

- `mvn -B -f groupimp/pom.xml -Dtest=Session133OverlapLocalityBoundTest test`: **BUILD SUCCESS**, 3 tests, 0 failures/errors/skips (finished 2026-12-31 21:54:59 UTC).
- `python3 tools/verify_session134_trace_correction.py`: **PASS** exact rational quadratic sign polynomial on chain with eigenvalues -3, 2, 7; `P(H)_{0,2}=-12/25`, `P(H)^2=I`. Distinct remote component checked by Java fixture.
- The code checks distances and every D block, but has not established continuum translation invariance or absence of doubled physical species.

## T15871

- `mvn -B -f groupimp/pom.xml -Dtest=Session133ParameterChamberIndexInvarianceTest test`: **BUILD SUCCESS**, 3 tests, 0 failures/errors/skips (finished 2026-12-31 22:04:57 UTC).
- Pointwise exact `1/||H^-1||_infinity` spectral bound tested on `[[2,1],[1,2]]`, where true gap 1 versus `min diag(H²)=5`; Python rational verifier independently checks the counterexample.
- No parameter-family/connected-chamber parent exists in this registered operation; no index jump or physical phase transition certified.

## T15869

- `mvn -B -f groupimp/pom.xml -Dtest=Session133BoundaryOverlapModificationTest test`: **BUILD SUCCESS**, 3 tests, 0 failures/errors/skips (finished 2026-12-31 22:13:44 UTC).
- `python3 tools/verify_session134_trace_correction.py`: **PASS** exact rational positive boundary defect witness, in addition to preceding controls.
- Off-partition grading is explicitly rejected; no physical domain wall or protected edge state constructed. Defensive-copy follow-up: `Session133BoundaryOverlapModificationTest` focused Maven rerun **BUILD SUCCESS**, 3 tests, 0 failures/errors/skips (2026-12-31 23:10:19 UTC); external mask/output mutations cannot alter request/result arrays.

## T15866

- `mvn -B -f groupimp/pom.xml -Dtest=Session102AdmissionTest,Session133OccupancyTransverseSplittingTest test`: **BUILD SUCCESS**, 24 tests, 0 failures/errors/skips (finished 2026-12-31 22:23:17 UTC).
- `python3 tools/verify_session133_transverse_splitting.py`: **PASS**, 50 exact rational perturbation controls. This does not independently verify native admission provenance; the focused Java typed-flow test checks actual same-state receipt identity and mismatched tensor rejection.
- Native kernel/tie-break remain **NOT_DERIVED**.

## T15870

- `mvn -B -f groupimp/pom.xml -Dtest=Session133BulkFoldedOverlapComparisonTest test`: **BUILD SUCCESS**, 2 tests, 0 failures/errors/skips (finished 2026-12-31 22:31:17 UTC).
- `python3 tools/verify_session133_bulk_folded.py`: **PASS**, 12 finite exact-rational coordinate-relabelling controls. The verifier header now explicitly refuses a native fold/physical branch claim.

## OP19 occupancy-only symmetry obstruction

- `mvn -B -f groupimp/pom.xml -Dtest=Session133OccupancyTransverseSplittingTest test`: **BUILD SUCCESS**, 3 tests, 0 failures/errors/skips (finished 2026-12-31 22:40:18 UTC).
- `python3 tools/verify_session134_occupancy_symmetry.py`: **PASS**, permutation orbits of all tied minima for q=2..5, exact Fraction inputs.
- Scope is strictly the declared uniform-moment tensor with no additional asymmetric state datum; no full CCDR-native tie-breaking no-go inferred.

## Native-source cut — same box, incompatible first-hit outcomes

- `mvn -B -f groupimp/pom.xml -Dtest=Session102AdmissionTest test`: **BUILD SUCCESS**, 23 tests, 0 failures/errors/skips (finished 2026-12-31 22:49:35 UTC).
- `python3 tools/verify_session134_source_box_hit_independence.py`: **PASS**, 1,638 exact box/axis comparisons in dimensions 2–5 and canonical `(1,1,2), c=5, t*=5/6`.
- Existing `SourceMechanismCertificate` parent and `NativeLocalDynamicsAlgebra` registered operation/typed graph used; `nativeLawDerived=false` by construction. This is a scoped independence proof, not a native event. An added explicit-empty-constraints hypothesis was rechecked with the same focused Maven class: **BUILD SUCCESS**, 23 tests, 0 failures/errors/skips (finished 2026-12-31 23:01:37 UTC).

## Native measure/occupancy source cut

- `mvn -B -f groupimp/pom.xml -Dtest=Session102AdmissionTest test`: **BUILD SUCCESS**, 24 tests, 0 failures/errors/skips (finished 2026-12-31 23:20:18 UTC).
- `python3 tools/verify_session134_box_density_independence.py`: **PASS**, 135 exact positive-density controls, dimensions 2–5, opposite minima with fixed total content; canonical variances 1/10 vs 1/15.
- All profiles are explicitly declared completions of a same-source scalar fixture; no native measure or density producer is claimed.

## Unique occupancy axis, unresolved signed orientation

- `mvn -B -f groupimp/pom.xml -Dtest=Session102AdmissionTest test`: **BUILD SUCCESS**, 26 tests, no failures/errors/skips (2027-01-01 00:08:32 UTC).
- `python3 tools/verify_session134_unique_axis_sign_obstruction.py`: **PASS**, exact fractions in spatial dimensions 2, 3, 4, 5, including strict unique minus-profile moment minimum, positivity, box and density invariance under determinant-+1 double reflection, and signed-axis reversal.
- No native asymmetric selector, physical oriented endpoint, or chirality derived.

## Exact index-versus-complete-kernel separation

- `mvn -B -f groupimp/pom.xml -Dtest=Session134IndexKernelSeparationTest test`: **BUILD SUCCESS**, 1 test, no failures/errors/skips (2026-12-31 23:59:17 UTC).
- `python3 tools/verify_session134_index_kernel_separation.py`: **PASS** at even dimensions 2, 4, 8, 12; exact rational sign polynomial and chiral zero-mode counts. Actual Java test keeps **literal identical source and grading**, both certified overlap operations, equal index 0, different full kernels (dimension n vs 0), plus equal-kernel rejection.
- Original `/initial_obligations/500..503` now has scoped conditional evidence, not physical multiplet closure.

## Actual source-graph equipped curvature and ordered Bianchi

- `mvn -B -f groupimp/pom.xml -Dtest=Session134EquippedConnectionCurvatureTest test`: **BUILD SUCCESS**, four tests, no failures/errors/skips (2026-12-31 23:50:13 UTC). This follows two failed development runs (missing import, missing focused fixture initializer), both corrected; neither failed run was a complete-suite run.
- `python3 tools/verify_session134_source_bianchi.py`: **PASS**, six source K4 edges, four faces, noncommuting exact matrices, correctly rebased tetrahedral Bianchi and face-gauge covariance using rational arithmetic. The positive-graded 2×2 matrices embed in the Java q=4 supplied metric/grading-compatible links.
- Tests check one nontrivial original-graph tetrahedron, flat and disconnected negative controls, defensive copies, and actual nonunitary all-equipment frame transport. **Scope:** supplied connection, not physical gauge adoption.
- Queue audit: `/initial_obligations/500..503` refer to multiplet kernel, contrary to the Session 133 continuation pointer; scoped curvature rows are `/initial_obligations/2844..2847`; the separate index/kernel comparison scopes `/500..503`.

## Joint first-hit and initial occupancy cut

- `mvn -B -f groupimp/pom.xml -Dtest=Session102AdmissionTest test`: **BUILD SUCCESS**, 25 tests, 0 failures/errors/skips (finished 2026-12-31 23:28:59 UTC).
- `python3 tools/verify_session134_joint_source_cut.py`: **PASS**, exact four cross-completions, positive density and time-varying normalization; fake equal-value but different object parent rejected in focused Java test.
- Neither actual native source law nor native density produced. Four-way independence concerns **initial occupancy**, not occupancy frozen at the hit.

- Full Maven test suite: **NOT RUN**; scheduled only at original session deadline 2027-01-01 13:28:38 UTC.
- Repository CI: **CI_NOT_RUN**.
