# Task055 active dependency ledger and reproducibility

## Provenance and safety

Remote branch `ccdr-derivation-audit` was resolved and freshly cloned at11544d1be9db1e5daaa65172e943c13a106f6aba, parent6c307832a44003bfbb541a4e81dfe8249f75f298. Initial Git status was clean. HEAD itself commits the task054 production/test increment; the old checkpoint names its input6c307832, not the latest mathematical source. All work is in an isolated output-folder clone, not the user's prior working tree. No commit, push, merge, reset or branch deletion. The archive is a source snapshot with local uncommitted changes, not a release commit.

Java and Maven were installed outside PATH. `tools/java-env.sh` activates Temurin17.0.21.1+2 and Maven3.9.11 from `/tmp/ccdr-java-toolchain`. No installation was necessary. Java8 bytecode is targeted; no actual JDK8 runtime test is claimed. A byte-identical `/tmp/ccdr-task055` execution copy avoids mounted-storage overhead. Its production/test/resource/POM/tool/coverage hashes are compared with the delivered files in the final evidence summary.

## Active task ledger

| ID | Scope / precise question | Dependencies | Result and location | Implementation/tests | Next obligation |
|---|---|---|---|---|---|
|055-A|All six, independently: can a base connection exist despite the internal-derivation no-go?|Actual K and actual route algebra, B=Q^N|PROVED admissible graph right connection, covariance and iff product-link criterion; GRAPH_CONNECTIONS_AND_SELECTION_055.md|FiniteAlgebraConnection, existing CCDRFinitePathAlgebra; FiniteAlgebraConnectionExactTest|Derive physical K/module/links and metric, rather than treat GL covariance as physical gauge selection|
|055-B|CFS spacetime: noncommuting constrained minimum beyond the excluded commuting ansatz|Native real n=1 functional, positive rank<=1 support|PROVED exact S_min=3T^4/(16V^2), B=2S, rational attainment, SOS gaps; RANK_ONE_MINIMUM_AND_EL_055.md|Existing FiniteCausalFermionSystem; CFSRankOneMinimumExactTest, Fraction suite|Full indefinite/complex critical-cone/global-minimum certificate|
|055-C|CFS spacetime: support insertion beyond fixed support|Normalized real attaining measure|PROVED full-real-support supporting EL inequality; same proof|Native mixed Lagrangians and potential query; grid/mixture tests|Do not infer second-order sufficiency from first variation|
|055-D|DA/O supplied modules: sufficient irreducibility with complex/quaternionic commutants|Positive rational metric and exact adjoint-stability hypotheses|PROVED self-adjoint commutant criterion; POSITIVE_METRIC_MODULE_CERTIFICATE_055.md|Existing DAOJointModuleDecomposition/registration; DAOPositiveMetricIrreducibilityExactTest|General rational decomposition and spacetime-derived/chiral/multiplicity selection|
|055-E|CFS complex domain: does the real four-projector minimum survive complex insertions?|Actual rational-complex Pauli rank-one projectors|OBSTRUCTED: explicit feasible descent S(e)=3/16-e/8+3e^2/16; complex rank-one bound1/6 attained at e=1/3; same CFS proof|Independent Fraction/Pauli fixture only; Java real-symmetric domain deliberately not widened implicitly|Do not promote real stationarity to H=C^2 stationarity|
|055-F|CFS complex domain: continue past the complex counterexample|Six rational-complex Pauli projectors|PROVED full-Hermitian supporting EL inequality ell=((tr x-1)^2-det x)/6>=0; same CFS proof|Independent Fraction grid; not claimed as native Java complex-CFS integration|Full complex second-order stability/minimization and native complex-measure integration|
|NEXT-CDT|Primary: derive physical CDT matter/refinement dynamics|055-A is only kinematic|UNRESOLVED, no3+1 continuum/spinor identification|Existing strip/cochain machinery retained and regressed|A justified physical ensemble/refinement and selected spin/matter coupling|
|NEXT-CST|Order-to-Lorentzian matter propagation|Native incidence and055-A order graph|UNRESOLVED|No CDT dynamics imported|Order/metric/manifold approximation and convergence theorem|
|NEXT-TT|Physically admissible enlarged Two-Tier operator action|Preserved26D ordinary obstruction,282D ternary splitting,055-A compatibility|UNRESOLVED; generic GL links do not solve it|No DA/O generators copied|A selection principle beyond ordinary product derivations, with metric/chiral/global compatibility|

No derived gauge/global group, chiral spectrum, hypercharge, generations, Higgs, anomalies or continuum physical acceptance criterion is completed. The finite kinematic connection closes an admissibility question, not the selection dependency. Proofs were adversarially self-reviewed and falsified against boundary examples; no independent human, second-model or proof-assistant review is claimed.

## Native traceability and domains

New registrations (14 total, no existing identifier removed):

- `CCDRFinitePath.field-flat-connection`: FiniteAlgebraFieldAction -> FiniteAlgebraConnection.
- `CCDRFinitePath.connection-incidence`: connection -> Mat(Q), N^2 by N, zero-padded inactive rows.
- `CCDRFinitePath.connection-matrix`: connection -> Mat(Q), N^2*d by N*d, row-major coordinates.
- `CCDRFinitePath.connection-links`: connection -> Mat(Q), N^2 stacked d-by-d blocks.
- `CCDRFinitePath.connection-product-compatible`: connection -> Boolean, exact native-product automorphism checks on active links.
- `CCDRFinitePath.connection-apply`: connection x Mat_(N,d)(Q) -> Mat_(N^2,d)(Q).
- `CCDRFinitePath.connection-with-links`: connection x stacked link table -> connection; active blocks invertible, inactive blocks identity.
- `CCDRFinitePath.connection-gauge-transform`: connection x N stacked invertible d-by-d site frames -> connection.
- `CCDRFinitePath.connection-coordinate-energy`: connection x field -> Q>=0, declared coordinate metric only.
- `CCDRFinitePath.connection-triangle-curvature`: connection x Vec(Q) of three integral site labels -> Mat_(d,d)(Q); all three directed edges must exist. Absent triangles are errors, not zero curvature.
- `CCDRFinitePath.cfs-rank-one-minimum`: Vec(Q) [V,T] -> existing finite CFS measure; V>0,T>=0.
- `CCDRFinitePath.cfs-rank-one-moments`: finite CFS measure -> Mat_(1,9)(Q); positive-weight support must be real PSD rank<=1.
- `CCDRFinitePath.cfs-rank-one-supporting-potential`: normalized attaining real measure x admissible real-symmetric2x2 operator -> Mat_(1,3)(Q).
- `DAOJointModule.positive-metric-irreducibility-certificate`: supplied module x symmetric positive definite rational Gram matrix -> Mat_(1,3)(Q), zero last entry inconclusive.

All native partial mathematical-domain failures use the framework's MathFailure, except the finite CFS factory's established IllegalArgumentException validation contract, which is retained for invalid operator supports. Internal certificate residual failure throws IllegalStateException rather than reporting success. Products remain parenthesized native O(Q)/Dixon products. The scalar B-module is not represented as an associative module for nonassociative A.

## Reproduce

From the extracted repository root:

```bash
source tools/java-env.sh
mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
python3 tools/sync_native_catalog.py --check
python3 tools/coverage.py --check
python3 -m unittest discover -v -s tools -p 'test_*.py'
python3 tools/generate_reference_fixtures.py --check
git diff --check   # when using the Git checkout + patch
```

If tools are missing, use the existing checksum-pinned `bash tools/bootstrap-java.sh` before sourcing. The ZIP does not contain downloaded JDK/Maven executables or dependency caches. Network is needed only for missing toolchain/dependencies. All compilation uses Maven, not ad hoc javac. Runtime catalog regeneration uses the Maven-compiled `mathematics.examples.ConcreteAlgebrasExample --catalog` with Maven's dependency classpath; it is not another compiler/build system.

To apply the standalone patch to a clean checkout already at the exact base11544d1:

```bash
git status --short   # should be clean; preserve any existing work first
git rev-parse HEAD  # must be11544d1be9db1e5daaa65172e943c13a106f6aba
git apply --check ../task055.patch
git apply ../task055.patch
```

The patch includes new source/tests/proofs and tracked metadata/document updates, but not bulky execution evidence or generated binaries. The ZIP includes the patch, evidence, full source and built JAR. The separately supplied JAR and Markdown report are accessible without opening the ZIP. Prior historical records inside the repository remain unchanged except for explicit newer checkpoint headers; they are not current verification evidence.
