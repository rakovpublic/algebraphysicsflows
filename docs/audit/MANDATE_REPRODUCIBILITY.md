# Mandate increment: reproducibility and evidence

## Current reproduction — CFS-BOUNDARY-054, live input6c307832 (2026-12-07)

The preceding delivery's changed source is now committed in6c307832a44003bfbb541a4e81dfe8249f75f298. This session's untouched baseline is1232 tests, not1219. Source tools/java-env.sh successfully activates existing Temurin17.0.21.1+2 and Maven3.9.11; no installation is needed here. tools/bootstrap-java.sh remains the checksum-pinned recovery mechanism for a missing toolchain. Source/target Java8 remains unchanged; no actual JDK8 runtime test is claimed.

From the repository root, run the authoritative sequence in the retained guide below. New focused check:

```bash
source tools/java-env.sh
mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g \
  -Dtest=CFSBoundaryExactTest,CFSConstrainedExactTest,MandateFiniteDynamicsExactTest,FiniteAlgebraFieldActionExactTest test
python3 -m unittest discover -v -s tools -p 'test_cfs_boundary_exact.py'
```

New Java class has8 methods; the focused suite contains27 tests. Six independent new Fraction tests evaluate native spectral definitions with one-sided exact interpolation, commuting moment identities, the rational insertion/removal curve, cusp nonlinearity and a second-order constraint counterexample. Full source identities, exact commands, elapsed times, exit codes, baseline/final logs/XML and verification totals are packaged in the delivery evidence folder. The full Maven run uses a byte-identical /tmp source copy for performance; no manual javac replacement. See GEMMA_PROGRESS.md for final execution, not historical counts below.

## ACTIVE reproducibility guide — 2026-12-07

Current baseline **4e864c3e8f15de1bc2f0a521cb958c5e8153a214**, parent bb4985b8af0776ab3cce6222fe27faa2a4193e85. Older sections below describe historical deliveries. `GEMMA_PROGRESS.md` is the single active source/test checkpoint; `evidence/2026-12-07/` contains current logs, separate baseline/final XML and source hashes.

From the extracted project root, in bash on Linux x86_64:

```bash
bash tools/bootstrap-java.sh
source tools/java-env.sh
java -version
mvn -version
MAVEN_OPTS=-Xmx2g mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
python3 tools/sync_native_catalog.py --check
python3 tools/coverage.py --check
python3 -m unittest discover -s tools -p 'test_*.py'
python3 tools/generate_reference_fixtures.py --check
git diff --check  # in a Git checkout; ZIP intentionally omits .git
```

The bootstrap pins Temurin17.0.21.1+2 and Maven3.9.11 with embedded official SHA256/SHA512 digests; downloads require public HTTPS/network access. Runtime binaries are **not bundled** in the source ZIP. Set CCDR_TOOLCHAIN_HOME to choose a runtime location; default /tmp/ccdr-java-toolchain avoids this sandbox's noexec workspace. Existing verified executables are reused. The sandbox also records this setup through `cos-install manual` for restoration. Source/target1.8 remains unchanged; JDK8 runtime compatibility is not asserted.

Focused tests:

```bash
mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g \
 -Dtest=CFSConstrainedExactTest,FiniteAlgebraFieldActionExactTest,MandateFiniteDynamicsExactTest test
```

The full Two-Tier exact tests can take more than ten minutes. Source verification may use a byte-identical /tmp copy to avoid slow mounted-storage compilation; evidence includes a hash equality check against the deliverable production/test sources, POM and runtime manifest. Do not treat partially compiled or interrupted runs as successes. Baseline 1,219 tests were preserved separately before any report overwrite.

New source/test map:

| Production | Independent/native checks |
|---|---|
| Extended CFSCausalActionVariation | CFSConstrainedExactTest degree-six interpolation on both spectral branches; legacy MandateFiniteDynamicsExactTest retained |
| CFSConstraintAnalysis | Active/slack bounds, exact tangent/projector/descent, multiplier sign counterexample, Hessian polarization, invalid chart/dimensions and native queries |
| FiniteAlgebraFieldAction | Six route-specific sources, actual O/Dixon products/nonassociativity, complete unit residuals, 81 small scalar kernels, good/bad quotient descent, original MathTool/flows |
| Existing binary Two-Tier algorithms | New basis-inclusion/independence/equal-dimension cross-certificate in TwoTierAssociatorExactTest |
| TwoTierAssociatorOperatorAlgebra | New exact common-radical projector and checked gl_16(Q)-plus-ordinary Lie splitting; native operations and full radical-slot/operator-block/negative checks |

`tools/test_constrained_actions_exact.py` adds independent Fraction checks without replacing Java/Maven. Generated catalogs/coverage retain UNREVIEWED/UNVERIFIED human/formal status. Exact elementary proofs are in the two new derivation documents; neither tests nor metadata prove physical Standard Model selection.

---

## Historical guide retained below

## Provenance and safety

- Repository: https://github.com/rakovpublic/algebraphysicsflows
- Branch inspected by `git ls-remote`, then fresh single-branch clone: `ccdr-derivation-audit`.
- Baseline HEAD: `bb4985b8af0776ab3cce6222fe27faa2a4193e85`.
- Initial state: clean tracked/untracked status in the fresh clone. No existing user checkout was modified. Other historical scratch implementations are not represented as this baseline.
- No commit, push, reset, deletion of user work or remote update was performed.
- The delivered ZIP contains a complete source snapshot plus uncommitted local changes, not a claim of a new upstream commit. Its evidence directory records the final changed-file inventory and source hashes. Git administrative files, build scratch/cache and IDE state are excluded.

## Toolchain correction

The initial availability check looked only at PATH and incorrectly reported Java/Maven absent. The user's correction prompted checking the previous ledger's actual executable paths. They were present and used successfully:

- `/tmp/ccdr-java-toolchain/jdk/bin/java`: Eclipse Temurin 17.0.21.1+2.
- `/tmp/ccdr-java-toolchain/maven/bin/mvn`: Apache Maven 3.9.11.

No download, package installation or manual javac replacement was needed. Maven remains authoritative. The POM retains Java source/target 1.8. These runs test JDK17 runtime compatibility, not actual JDK8 runtime compatibility. Existing logging API/core mismatch and compiler warnings are retained, not hidden.

## Reproduce on another machine

From the extracted project root (JDK and Maven installed):

```sh
export JAVA_HOME=/path/to/jdk
export PATH="$JAVA_HOME/bin:/path/to/apache-maven/bin:$PATH"
mvn -version
MAVEN_OPTS=-Xmx2g mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
python3 tools/sync_native_catalog.py --check
python3 tools/coverage.py --check
python3 tools/generate_reference_fixtures.py --check
python3 -m unittest discover -s tools -p 'test_*.py'
```

The full exact Two-Tier tests are resource-intensive and can take more than ten minutes; do not replace them with fixed dimensions or prematurely declare a hung solver. A focused check while developing this increment is:

```sh
mvn -B -f groupimp/pom.xml \
  -Dtest=MandateFiniteDynamicsExactTest,FiniteCausalFermionSystemTest \
  -DargLine=-Xmx2g test
```

The manifest included here was regenerated by executing the Maven-compiled `mathematics.examples.ConcreteAlgebrasExample --catalog` with the actual runtime Log4j dependencies on the classpath. That executable emits a catalog; it is not a substitute build system. `ConcreteAlgebrasTest.runtimeRegistrationsMatchTheCoverageManifest` checks the resource against runtime registrations. Metadata synchronization and coverage generation were run only after that regeneration.

## What to inspect first

1. `docs/derivations/SM_SYNTHESIS/COMPLETE_STANDARD_MODEL_MATHEMATICAL_DERIVATION.md`: explicit NOT COMPLETE verdict, proofs, six-path comparison and missing implications.
2. `docs/derivations/{CDT,CST,CFS}_{DAO,TWOTIER}/PATH_STATUS.md`: independent route status and next dependencies.
3. `docs/derivations/CDT_DAO/ROOTED_STRIP_TRANSFER.md`: declared ensemble, counting proof, exact blocking obstruction and rigorous cutoff bounds.
4. `docs/derivations/CST_DAO/INCIDENCE_INVERSION.md`: order-native inversion proof.
5. `docs/derivations/CFS_DAO/FINITE_OPERATOR_VARIATIONS.md`: boundedness correction, exact formulas and operator-variation assumptions.
6. `docs/audit/MATHEMATICAL_VERIFICATION_LEDGER.md` and `IMPLEMENTATION_BACKLOG.md`: proof scope, counterexamples, unresolved work.

## Source-to-test mapping

| Production source under groupimp/src/main/java | Mathematical operation | Test |
|---|---|---|
| `mathematics/topology/CDTStripTransfer.java` | Word count, transfer, weighted symmetry, blocking, tails and necessary-family residual | `MandateFiniteDynamicsExactTest` plus independent Python Fraction/count oracles |
| `mathematics/topology/CSTIncidenceCalculus.java` | Order zeta and two-sided Mobius inverse | Same Java test; independent interval-recursion oracle |
| `mathematics/numbers/FiniteCausalFermionSystem.java` | Correct square of spectral weight and boundedness sum; old spectral moment retained | `FiniteCausalFermionSystemTest`, new defining-identity and counterexample tests |
| `mathematics/topology/CFSCausalActionVariation.java` | First/second local operator-direction derivatives of actual n=1 action | New noncommuting-support exact polynomial stencil, scaling and negative tests |
| `algebra/concrete/CCDRFinitePathAlgebra.java` | Ten new native transfers using original carriers/registration/MathTool/flow | Every new operation exercised through actual typed flows; item path also checked |

`tools/test_mandate_exact.py` supplies six additional independent exact Python tests. The other existing Python metadata tests remain intact. They do not replace Java execution or establish physical interpretations.

## Evidence bundle

`docs/audit/evidence/mandate/` in the final ZIP contains the actual compilation/focused/full Maven logs, independent Python output, metadata check output, final Git status/diff summary, source SHA-256 manifest, machine-readable verification summary and all final Surefire XML reports. The final execution totals are recorded in `GEMMA_PROGRESS.md` after the full run completes. Prior ledger totals are clearly historical and must not be attributed to this run.

Scientific status: passing tests certify the exercised implementation and finite identities, not a physical Standard Model, general continuum theorem, exhaustive obstruction classification or independent formal/human mathematical review.
