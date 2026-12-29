# Reproduce Session123 continuation 1

Run from the existing project root or the extracted source archive root. Java/Maven and the Python standard library are required. The delivered archive contains source, compact audit evidence and necessary historical inputs, not the toolchain, Maven cache, compiled classes or JUnit report directories.

## Focused default Maven lifecycle

Set `JAVA_HOME` and put its `bin` and Maven on PATH. Use a writable external build directory and export directory. The original gate used a retained `/tmp/s123-build` from the preceding accepted build and Maven offline cache; this reuse is explicit, not a clean-build claim. A fresh environment may omit `-o` and supply its own established Maven dependencies.

```bash
BUILD=/tmp/s123-reproduce-build
EXPORTS=/tmp/s123-reproduce-exports
mkdir -p "$EXPORTS"
EXPORT_ARGS=()
for PROP in s109.exports s110.exports s111.exports s112.exports s113.exports \
  s114.exports s114c.exports s115.exports s115c.exports s115d.exports \
  s116.exports s116c.exports s116e.exports s117.exports s117c1.exports \
  s118.exports s118c1.exports s119.exports s119.c1.exports s119.c2.exports \
  s120.exports s120.c1.exports s121.exports s122.exports s123c1.exports; do
  EXPORT_ARGS+=("-D$PROP=$EXPORTS")
done
mvn -f groupimp/pom.xml "${EXPORT_ARGS[@]}" \
  -Ds101.build.directory="$BUILD" \
  -Dmaven.compiler.useIncrementalCompilation=false \
  '-Dtest=Session123NativeActionCompatibilityTest,Session123NativeCharacterTest,Session121ActionSymmetryTest' \
  -Ds103.inputs="$PWD/docs/audit/session103/inputs" \
  -Ds123c1.exports="$EXPORTS" -Ds121.exports="$EXPORTS" \
  -Ds122.exports="$EXPORTS" \
  -DargLine=-Xmx1800m test
```

The original invocation's full export properties, versions, immutable source map, elapsed time and actual XML totals are retained in the verification evidence. The inherited native-character test may write its own export at the inherited default path if its historical property is not set; the new independent check consumes only the explicit new export and the SHA-pinned committed historical geometry export.

## Independent exact reconstruction

```bash
PYTHONPYCACHEPREFIX=/tmp/s123-reproduce-pycache \
python3 tools/session123/independent123_c1.py \
  --export "$EXPORTS/S123_NATIVE_ACTIONS.json" \
  --receipt /tmp/s123-reproduce-independent.json

PYTHONPYCACHEPREFIX=/tmp/s123-reproduce-pycache \
python3 tools/session121/independent121.py \
  --export "$EXPORTS/S121_ACTION_SYMMETRIES.json" \
  --receipt /tmp/s123-reproduce-S121.json
```

The native geometry is compared in full against the previously independently certified export, after checking its original accepted SHA256. The new laws, complete native-plus-scalar kernels, full coefficient intertwining and all45-generator Fock comparisons are reconstructed. This does not claim a fresh native-isotropy re-solve. Corruption controls hold the reconstructed input context fixed and mutate the claimed output; a legitimate restricted-kernel rebasing is also accepted.

## Broader affected regression

After completing the default compilation lifecycle, the broader gate uses the same external build and standard Surefire, with the selector

```text
Session115*Test,Session116*Test,Session117*Test,Session118*Test,Session119*Test,Session120*Test,Session121*Test,Session122*Test,Session123*Test,Session99CriticalDerivationTest,Session103IntrinsicSymmetryTest
```

Use `surefire:test` instead of `test` only when reusing that completed compilation. Focused and broader totals overlap and must not be added as a unique test count. No full-module, CI, Lean, Java-8-runtime or physical/full-SM verification is claimed.

## Binding and packaging

`evidence/GIT_SOURCE_BINDING.json` binds every Java/Python/POM source in the final source snapshot. All Java/POM hashes must equal the completed focused Maven source map; all inherited Python files must equal the preceding accepted source binding; the new verifier's final bytes are pinned by its actual execution record. Documentation/evidence commits must not change those bound sources.

The external release binding names the final delivery commit/tree and all output digests. The source ZIP is produced by `git archive` from that commit, checked entry-by-entry against Git blob IDs and normalized regular/executable/symlink modes. The binary patch is a Git diff from the preceding Session123 delivery and is reverse-dry-run checked against the finished worktree. No push is performed.
