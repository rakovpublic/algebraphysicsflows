# Reproduce S122

Run from the repository root. Production execution is through the existing owner
`localCarrierDescent.session115.session116.session117.session118.session119.session120`,
its registered operations, MathTool and `Session105TypedGraph.transfer`.
The seven new JUnit methods use that path; direct calls in rejection controls
exercise the same implementation, not another engine.

## Toolchain actually used

- Temurin **17.0.21.1+2**, Maven **3.9.11**, Python 3.
- Retained local tools: `/tmp/ccdr-java-toolchain/jdk`, `/tmp/ccdr-java-toolchain/maven`.
- Offline Maven repository: `/tmp/ccdr-java-toolchain/m2`.
- `MAVEN_OPTS=-Xmx768m`; test JVM `-Xmx1800m`.
- Java source/target 1.8 is **not** Java 8 runtime verification.
- No standalone javac, CI or Lean execution is claimed. Javac in Maven logs is the Maven compiler plugin, not a replacement compiler invocation.

The cache/toolchain paths are environment-specific and are NOT bundled in the
source ZIP. On another machine provide an equivalent toolchain and populated
Maven dependency cache. The tracked verifier intentionally uses Maven offline.

## Unchanged S121 baseline, before dependent source changes

The accepted run used the tracked S121 verifier, the separate baseline build
`/tmp/s122-baseline-build`, evidence `/tmp/s122-baseline-R2`, the offline cache and
`-Dtest=Session121ActionSymmetryTest`. Its Maven log explicitly records recompiling
all 1,192 main and 436 test sources; six tests passed. Earlier interrupted launches
had used that baseline build path, so no empty-directory or `clean`-goal claim is
made for the accepted R2 invocation. The existing independent S121
reconstruction passed 243 matrix equalities / 204,639 entries / 1,301 assertions.
The baseline finished at 2026-12-29 01:33:40 UTC, before S122 source installation.
See the exact command, source bindings, return codes and logs in `VERIFICATION.json`.
Earlier launcher-interrupted epochs are not accepted baselines.

## New focused and affected tests

```sh
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx768m
export PYTHONPYCACHEPREFIX=/tmp/s122-pycache

python3 tools/session122/verify122.py \
  --m2 /tmp/ccdr-java-toolchain/m2 \
  --build /tmp/s122-check-build --evidence /tmp/s122-check-focused

python3 tools/session122/verify122.py \
  --m2 /tmp/ccdr-java-toolchain/m2 \
  --build /tmp/s122-check-build --evidence /tmp/s122-check-owner \
  --tests 'Session115*Test,Session116*Test,Session117*Test,Session118*Test,Session119*Test,Session120*Test,Session121*Test,Session122*Test,Session99CriticalDerivationTest,Session103IntrinsicSymmetryTest'

python3 tools/session122/adversarial122.py \
  --export /tmp/s122-check-owner/exports/S122_OVERLAPS.json \
  --receipt /tmp/s122-check-adversarial.json
```

Use a NEW evidence directory for every epoch; the verifier refuses to overwrite a
receipt. Existing build caches may be reused explicitly; those runs are NOT
reported as fresh clean builds. The actual post-baseline runs reused the accepted
baseline build, incrementally compiling every changed/new source through Maven.
They bind source hashes at launch and finish. Reports from old runs in a shared
build are excluded by update time from the current test counts.

The S99 repair reads the actual runtime class resource rather than assuming
`target/classes`; every original constant-pool assertion is retained. The S103
fixture directory is supplied explicitly. All 24 inherited/new export properties
are set by the verifier. The exact graph inventory is extended, never weakened to
a subset check.

For the unfiltered module attempt:

```sh
python3 tools/session122/verify122.py \
  --m2 /tmp/ccdr-java-toolchain/m2 \
  --build /tmp/s122-check-build --evidence /tmp/s122-check-module \
  --tests ALL --timeout 1800 --no-independent
```

A timeout is a partial run, not a full-module pass. A completed run with failures
is a module failure even when affected tests pass. `VERIFICATION.json` records the
actual distinct outcome, completed class/test counts and diagnostics. The actual
unfiltered run timed out at 1,800 seconds: 434 completed tests in 46 classes, zero
assertion failures, one historical `Session80CriticalDerivationTest` heap error.
An additional filtered, read-only-classpath Maven `surefire:test` run was stopped
once its coverage duplicated the unfiltered run; it had 406 completed tests and
the same one heap error. Neither is a full-module pass. The same S80 class then
passed all nine tests in a fresh isolated Maven fork at the SAME `-Xmx1800m` limit,
without changing any production code or assertion. That does not retroactively
make the cumulative module run pass.

```sh
python3 tools/session122/verify122.py \
  --m2 /tmp/ccdr-java-toolchain/m2 \
  --build /tmp/s122-check-build --evidence /tmp/s122-check-s80-isolated \
  --tests Session80CriticalDerivationTest --timeout 480 --no-independent
```

For long runs, launch the command as a background process with redirected stdin
and logs, return from the launcher immediately, then wait for its `DONE` file.
Do not run concurrent Maven jobs against the same build directory. The final
release leaves no verification job running.

## Exact independent replay

`independent122.py` reconstructs H from actual D_W/gamma/mass, evaluates the
polynomial itself, checks weighted Hermiticity and sign positivity using exact
LDL, then reconstructs D, both grading identities, actual kernel/index, raw
M-dagger-G-D, the odd Hessian and auxiliary spectral object. It imports only Q(i)
arithmetic from the independent Python S120 continuation, not Java-calculated
matrices as mathematical premises. Exported outputs are equality targets.

```sh
python3 tools/session122/independent122.py \
  --export /tmp/s122-check-owner/exports/S122_OVERLAPS.json \
  --receipt /tmp/s122-check-independent.json
```

Fresh S120, S120 continuation and S121 regressions additionally use their tracked
independent scripts on the **new owner-run exports**, not their historical
receipts. S120 scripts require a source freeze. The actual fresh replay manifest
binds 19 current implementation/test/verifier files and six unchanged authority
files (25 binding checks per script). A separate comprehensive fresh manifest
binds all 1,693 original/new source-verifier-input paths and the same six authority
files; its source hashes are checked against the committed Git blobs. Thus the
runtime mathematical replay need not reopen 1,693 irrelevant source files twice.
The legacy continuation parser requires `epoch=S120C1K0`; both manifests explicitly
identify themselves as fresh S122 bindings, NOT historical full S120 gate
acceptance. Their complete values and exact commands are in the verification
evidence. Recreate current hashes rather than substituting historical receipts.

## Release binding

The requested source ZIP is made by `git archive --format=zip` from the final
owned commit, with prefix `algebraphysicsflows/`. Every non-directory entry is
checked against that commit's `git ls-tree -rz`: exact path set, Git blob hash of
all uncompressed bytes and file modes. The ZIP SHA256, commit/tree IDs, byte size
and verification totals are in the external release report/verification JSON.
The final commit cannot contain its own ZIP hash; that release binding is
intentionally external rather than circular.

All results are finite/source-conditional. Neither replay, a finite index, a
small stabilizer nor a successful export identifies the actual physical CCDR
source or completes the Standard Model derivation.
