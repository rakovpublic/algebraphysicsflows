# Task061–065 evidence and reproduction

The committed input is `79f31967b187ffe96a9854b90536dad156c14886` on `rakovpublic/algebraphysicsflows`, branch `ccdr-derivation-audit`. Delivered additions are **uncommitted**. No repository remote/history write was made. `verification-summary.json` distinguishes the actual clean baseline, final modified build, focused run, Python run, failed development attempts and historical evidence. GitHub Actions has no run for this HEAD.

## Reproduce from the text patch

1. Obtain an untouched checkout of the exact input HEAD (not an arbitrary later branch snapshot).
2. Run `git apply --check /path/to/Task061-065-changes.patch.txt`, then `git apply /path/to/Task061-065-changes.patch.txt`. The patch includes new source, tests, reports and evidence without requiring staging or commits.
3. Use Java17 and Maven3.9.11 or an equivalently compatible provisioned toolchain; compilation target is Java8, but Java8 runtime was not tested. The session used `JAVA_HOME=/tmp/ccdr-java-toolchain/jdk` and Maven under `/tmp/ccdr-java-toolchain/maven/bin`; those scratch paths are not portable installations. Existing `tools/bootstrap-java.sh` / `tools/java-env.sh` describe the repository's supported bootstrap route.
4. From repository root execute:

```sh
mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
python3 -m unittest discover -s tools -p 'test_*.py'
python3 tools/generate_reference_fixtures.py --check
python3 tools/sync_native_catalog.py --check
python3 tools/coverage.py --check
python3 docs/audit/evidence/task061/check_continuation.py
git diff --check
```

The independent additions use Python's standard library. Maven resolves dependencies from the existing POM. Toolchain binaries and Maven caches are not bundled. The delivered JAR is an ordinary compiled library JAR, **not a dependency-bundled executable application**; source/architecture/tests are the authoritative implementation.

## Evidence map

- `source-reconciliation.json`: all601 historical tested-manifest entries match committed input.
- `baseline-source-reconciliation.json`: independent untouched-baseline source/blob and historical hash comparison.
- `tested-source-manifest.json`, `source-post-verification.json`: exact604-file final POM/src/resources/tools snapshot and post-build equality.
- `baseline.log`, `baseline-surefire/`: actual clean untouched-input Maven run.
- `maven-clean-verify.log`, `final-surefire/`: actual final modified clean Maven run.
- `focused3.log`, `focused-surefire/`: successful33-test development regression. Earlier failed logs are retained separately.
- `python.log`: completed87-test independent run.
- `consistency-checks.json` and corresponding logs: fixtures104, catalog2093/83, coverage2583/112/9, continuation checks and whitespace.
- `canonical-sources.json`: actual current theory master, canonical document paths and SHA256 hashes.
- `spectral-envelope-obstruction.json`: general proof's exact small-n independent controls.
- `cfs-ten-family.json`: rational polynomial/depth coefficients, root isolation/monotonicity checks and approximate limiting cap.
- `envelope-cubic-invariant.json`: complex cubic trace16 on the supplied eight-triplet module, with conditional physical limitation.
- `conditional-global-kernel.json`: full centre-kernel formula for the assumed integer-charge representation family,244 exact phase enumerations and156 primitive anomaly-free controls; no selected physical quotient.
- `conditional-yukawa-majorana.json`: supplied Dirac Yukawa invariance leaves n free; an independently required single-N bare mass forces n=0.49 exact controls, no physical scalar/Yukawa derivation.
- `changed-files.json`: complete changed/new source-delivery file inventory.

The package omits `.git`, build directories/caches and toolchain/dependency binaries. Historical evidence elsewhere in the source archive is preserved and remains historical. The archive and patch do not mean any changes were pushed to GitHub. A finite cap witness or supplied module is not a global CFS vacuum or a Standard Model derivation.
