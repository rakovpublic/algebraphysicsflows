# S124c6 verification

Code tested independently at `00c6987b70b1221847f9d89587fdc832328354a7` (prior delivery `d047ab0de658b38144b05bd6706fab0918d0246f`). Python 3.14.4. Work from the existing clone. No Java verdicts were used in the independent checks.

## New exact checks

```sh
export PYTHONDONTWRITEBYTECODE=1
python3 tools/session124/verify124_c6_mixture.py --receipt /tmp/s124c6-mixture.json
python3 tools/session124/verify124_c6_isotropy.py --receipt /tmp/s124c6-isotropy.json
```

Both final runs passed. The first reconstructs W90 and 24 nearby inputs, tests the conditional variance crossing and general interior order defect; a preliminary check incorrectly assumed monotonicity, which the polynomial disproves. The final suite uses an exact sign bracket and endpoint signs, not the failed assumption. The second independently reconstructs the full catalogue's nonzero isolated quotient objects, their Lie actions, and the invariant block equations. Both receipts are under `evidence/`.

## Previous delivery regressions

Reran all five S124c5 exact commands from its verification report. For each fresh receipt, `cmp` against the corresponding committed `EXTENSION_EXACT.json`, `FINITE_RADIAL_EXACT.json`, `DIAGRAM_EXACT.json`, `FORK_EXACT.json`, and `STABILIZER_EXACT.json` returned zero. None of the c5 verifier inputs or source files needed correction for these exact checks. This does not establish c5 Java compilation or runtime correctness.

## Java and Maven full-suite status

`command -v java`, `command -v javac` and `command -v mvn` all returned 1; the version commands returned 127. No `JAVA_HOME`/`MAVEN_HOME` runtime, standard optional installation, or tracked Maven wrapper was found. The sandbox does not support adding Java/Maven to the system toolchain. No installation was performed. Both build descriptor blobs are unchanged from the previous delivery. The previous delivery records the same Java/Maven failure; no new Java test at that commit can be claimed.

Commands attempted at the c6 code commit:

```sh
mvn -f groupimp/pom.xml -Ds101.build.directory=/tmp/s124-c6-focused '-Dtest=LocalQueueEventTest,Session124ComparatorMixtureTest,Session124SourceExtensionsTest,Session90CriticalDerivationTest' -DargLine=-Xmx1800m test
mvn -f groupimp/pom.xml -Ds101.build.directory=/tmp/s124-c6-full -DargLine=-Xmx1800m clean test
mvn -f testjson/pom.xml clean test
```

All three commands exited **127** before Maven could start. **Zero Java tests executed; no Java failure beyond the missing toolchain was diagnosed, and no Java compilation or cross-language verification is claimed.** With a provisioned JDK and Maven, first run the equivalent commands on c5 and then on c6 to distinguish inherited failures from regressions. No CI or Lean run was performed.
