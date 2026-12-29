# Reproduce continuation 2

Run from the existing project root, or the extracted source archive root. Set JAVA_HOME/PATH for Java and Maven; use an external build and export directory. The accepted build uses Java17 and compiler target1.8, not a Java8-runtime validation. Its retained build/cache is explicit, not a clean-build claim. Full actual commands and source hashes are in the compact gate receipts.

```bash
BUILD=/tmp/s123-c2-reproduce-build
EXPORTS=/tmp/s123-c2-reproduce-exports
mkdir -p "$EXPORTS"
EXPORT_ARGS=()
for PROP in s109.exports s110.exports s111.exports s112.exports s113.exports \
 s114.exports s114c.exports s115.exports s115c.exports s115d.exports \
 s116.exports s116c.exports s116e.exports s117.exports s117c1.exports \
 s118.exports s118c1.exports s119.exports s119.c1.exports s119.c2.exports \
 s120.exports s120.c1.exports s121.exports s122.exports s123c1.exports s123c2.exports; do
 EXPORT_ARGS+=("-D$PROP=$EXPORTS")
done
mvn -f groupimp/pom.xml "${EXPORT_ARGS[@]}" \
 -Ds101.build.directory="$BUILD" -Dmaven.compiler.useIncrementalCompilation=false \
 '-Dtest=Session123CompletedSourceActionTest,Session123NativeActionCompatibilityTest,Session123NativeCharacterTest,Session121ActionSymmetryTest' \
 -Ds103.inputs="$PWD/docs/audit/session103/inputs" \
 -DargLine=-Xmx1800m test

PYTHONPYCACHEPREFIX=/tmp/s123-c2-reproduce-pycache \
python3 tools/session123/independent123_c2.py \
 --export "$EXPORTS/S123_COMPLETED_SOURCE_ACTIONS.json" \
 --receipt /tmp/s123-c2-reproduce-independent.json
```

The new independent verifier rebuilds actual original/native fields, conjugate profile, J/G/D/H, full nine-law kernels, the operator lift's six-law characterization, odd lift's action-kernel preservation, all leakages and global right-source defects. Exact streaming drops only zero coefficient rows; it uses the existing standalone Q(i) primitives, not the Java law evaluator. It also rejects corruptions and accepts a legitimate kernel rebasing. Native source geometry is reused after full-object and prior independent SHA256 equality, not silently re-solved.

For a fresh replay of inherited independent controls, use:

```bash
PYTHONPYCACHEPREFIX=/tmp/s123-c2-reproduce-pycache \
python3 tools/session123/independent123_c1.py \
 --export "$EXPORTS/S123_NATIVE_ACTIONS.json" \
 --receipt /tmp/s123-c2-reproduce-C1.json
PYTHONPYCACHEPREFIX=/tmp/s123-c2-reproduce-pycache \
python3 tools/session121/independent121.py \
 --export "$EXPORTS/S121_ACTION_SYMMETRIES.json" \
 --receipt /tmp/s123-c2-reproduce-S121.json
```

If the delivery reuses these earlier independent certificates by exact fresh-export SHA256 equality and unchanged verifier bytes, VERIFICATION.json explicitly says so. Such byte-identity rebinding is not labelled a fresh independent execution.

After the completed compilation lifecycle, the broader affected gate uses standard `surefire:test` on the same external build, with:

```text
Session115*Test,Session116*Test,Session117*Test,Session118*Test,Session119*Test,Session120*Test,Session121*Test,Session122*Test,Session123*Test,Session99CriticalDerivationTest,Session103IntrinsicSymmetryTest
```

Retain the same export and source-input properties. Focused/broader totals overlap, not a unique sum. No full module, CI, Lean or clean-build result is inferred.

The initial failed compile epoch is retained, including its missing-owner-import diagnostic; the corrected source and subsequent actual gate have separate commits/receipts. Source binding uses the complete immutable Git Java/Python/POM map, matched to the accepted Maven snapshot and executed verifier bytes. All inherited Python modules must match the preceding accepted binding.

The final external release binding identifies the exact delivery commit/tree. Its source ZIP is made by `git archive` and checked against every selected Git blob/mode and all bound source hashes; it excludes build/cache/compiled/JUnit-report directories. The patch is a binary Git diff from continuation1 delivery `2de90230b27904c1c13492c07076a8722dd33db4`, reverse-dry-run checked without applying it. Older external artifacts are not overwritten. No push or new remote-head observation is implied.
