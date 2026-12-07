# Continuation checkpoint — Task091

## Pinned state and safety

- Verified input/live branch: `https://github.com/rakovpublic/algebraphysicsflows`, `ccdr-derivation-audit`, HEAD `f1a50a4f27a65bf49158bee02c7b92b7b38a53a1`.
- Local dedicated branch: `research/task084-plus`; changes deliberately **uncommitted**. This session made no commit or push and did not modify the owner's older checkouts. Final actual `git status --porcelain`, changed-file inventory and final remote recheck are evidence, not assumed clean state.
- Before continuing, resolve the live remote again. The owner may incorporate this patch. Compare source hashes rather than reapplying an old patch blindly. Historical Task078 a38c metadata is not current; all619 old manifest entries matched this input.
- Canonical repository DOCX hashes: CCDR `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`, Synthesis `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`.
- Retain local asynchronous χ→1. The explicitly excluded branch remains excluded. No empirical fitting, invented dark acronym, historical falsified lift restoration, history rewrite or remote write.

## Read first

1. TASK084_PLUS_MATHEMATICAL_RESULTS.md — complete assumptions, proofs and controls, including **post-freeze analytic six-factor extension084.2**.
2. TASK084_PLUS_PATHS_LAYERS_AND_GAPS.md — full six-path and six-by-layer matrix, all nine directions.
3. TASK084_PLUS_PROOF_DEPENDENCIES.json and TASK084_PLUS_SOURCE_AUDIT.md.
4. TASK084_PLUS_VERIFICATION_SUMMARY.json and evidence/task084/tested-source-manifest.json — completed actual counts/statuses, not projected counts.
5. Current actual seven production edits, two new JUnit suites, independent tools/test_task084_independent.py and separate evidence/task084/check_six_factor_extension.py.

## Reuse, do not rediscover

-084.1: canonical supplied Mp+Mq+C+C, p≥3,q≥2, charged net p-q edge and the specified four anomaly constraints force PfQ=0/rank2 for **all multiplicities**. Extra canonical edges/generations/vectorlike pairs cannot repair the retained four-factor KO6-type duality. This is scoped, not universal across real forms/lifts/foundations.
-084 fixed-line family: `(a,−a,−a,a+e,e,a)` on(0,1,−2,4); cubic and Witten cancel, Q singular.
-084.2 constructive escape: extend to six factors by scalar edges2→4,3→5. Independent Weyl17, J-double34, detQ1, oddFO84. Effective anomaly-free centre is2D with potentials `(0,t,−2t,4t,−2t−x,4t+x)`: an extra U1_X survives. A charge-allowed sterile pair mass connects H24+↔H53− or H35+↔H42−, shares neither endpoint and is first-order forbidden. This analytic/Fraction result was added after the Java source freeze; do not call it a new Java/P5 regression or native selector.
-085: actual Ω¹ matrix-unit operation;30-state control D0/D2/D2+D3 gives ranks0/4/8. J mirrors each doublet separately, not a single conjugate identification. Exact zero-momentum Schur and unbrokenC3 symmetric-Majorana degeneracy; no selected masses/mixing/generations.
-086: full-measure CFS×compact nativeK minimiser exists for nonnegative commutator coupling, but every constant internal point over a base minimiser attains it. No algebra/module/vacuum selection. Actual spin range projectors are not physical chirality; old rank-loss discontinuity retained.
-087: explicit finite Z2 rank3 real-singlet GFT, projected quartic FRG saddle(-1/3,2/81), stability6,-2; nonzero sextic means not a full-flow fixed point. Euclidean gamma1/3 simplicity edge and exact Z2 amplitude blocking are not full EPRL/Bahr–Steinhaus/AS equivalence.
-088: actual local six-leg perfect tensor; finite exact per-factor erasure correction forbids nontrivial connected onsite logical continuous gauge covariance. All nine directions and adjacent sectors have explicit scoped calculations in the report; no full HaPPY graph, physical collapse, dark/QCD vacuum or continuum bootstrap derived.
-089: exact fixed-volume round-sphere normal Hessian `R^-4(q−m)[σR²+α(2q+3(m−2))]`, correct constant Weyl volume term. Translation zero modes, positive higher modes, no fold-axis/orientation selection; anisotropic/spin boundary problem remains.

## Toolchain and reproducibility

Temurin17.0.21.1+2 and Maven3.9.11 are executable at `/tmp/ccdr-java-toolchain/jdk/bin/java` and `/tmp/ccdr-java-toolchain/maven/bin/mvn`; check these **before** declaring Java/Maven absent from PATH. Source tools/java-env.sh or set JAVA_HOME and prepend both bin paths. Java8 bytecode target retained; actual runtime testing is JDK17, not JDK8.

Established Maven command: `mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify`.

Untouched baseline1472/185 exit0 was reproduced before source edits. Focused new22 Java tests and22 new independent Python tests pass; complete independent discovery154 tests and104 fixtures pass. Final full clean build:1494 tests/187 suites,0 failures/errors/skips,exit0,1029.315s;568 production classes major52. The unchanged623-entry source comparison and exact process evidence are recorded in the completed verification summary. Native2117/83 catalogue and2607/112/9 coverage checks pass. The scratch execution source was a fresh clone at the same HEAD with overlays, verified byte-identical before execution; use a fresh corresponding tree rather than a stale /tmp copy next time.

Independent commands:

- `python3 -m unittest discover -s tools -p 'test_*.py' -v`
- `python3 tools/generate_reference_fixtures.py --check`
- `python3 tools/sync_native_catalog.py --check`
- `python3 tools/coverage.py --check`
- `python3 docs/audit/evidence/task084/check_six_factor_extension.py`
- Retained061/072/078 extra exact checkers indexed by evidence/task084/independent-checks.json.

Catalogue generation must include the actual Maven runtime classpath; target/classes alone lacks Log4j API. `mathematics.examples.ConcreteAlgebrasExample --catalog` emits the TSV; regenerate the existing sync/coverage files afterward, then freeze again if any tested source/resource changes. A timed-out compile or interrupted copy is not a passed test.

## Highest-value Task091 batch

1. **Native selection and an admissible spectral escape.** Either derive a native-invariant reason for a real form/noncanonical lift/different factor set, or examine the six-factor comparison's actual one-forms and U1_X-breaking potential. Do not simply suppress the anomaly-free extra U1 by decree. Check simultaneous anomalies, Q, J, physical/chiral interpretation and allowed mass blocks together.
2. For a six-factor implementation add genuine native JUnit regressions through both registered facades, including its17/34 dimensions, all mixed U1² coefficients, detQ1, FO mass obstruction and actual scalar-space decomposition. Existing generic algorithms apply, but those new candidate-specific Java regressions were not performed in this run.
3. Independently construct CDT, CST and CFS physical spin/frame transport, both endpoint domains and anomaly-preserving chiral maps. Actual cochains/order incidence/measure ranges remain insufficient.
4. Seek coupled CFS dynamics lifting constant-fibre degeneracy; prove new coercivity/tightness/lsc as necessary and locate actual minimisers. Do not call base existence or a finite trial optimum a physical vacuum.
5. Attach selected nontrivial native matter to concrete finite GFT/simplicity/blocking models, derive full vertices and enlarged regulator truncations, check generated interactions and discarded anomalies. Do not extrapolate a singlet4-mode saddle to quantum gravity.
6. Derive native stress/anisotropy/spin-boundary coupling for shape/fold selection, and actual continuum scaling if using bootstrap or quantum simulators.

All six physical SM derivations, native A/H selection, physical chirality, unique Higgs/Yukawas/generation count and continuum limits remain OPEN. The accessible patch and source ZIP preserve exact implementations, failures and historical negative controls.
