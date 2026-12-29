# Reproduce Session123

Run from the repository root at the delivered Session123 commit. The release
binding outside the ZIP identifies its exact commit/tree and ZIP SHA256.
No Java/Maven installation is included in the archive.

## Environment

Actual toolchain discovered outside PATH: Temurin Java 17.0.21.1+2 and Maven
3.9.11. Maven compiles this module with source/target 1.8; that is **not** a
Java 8 runtime test. Python uses the existing exact independent arithmetic.

```sh
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx768m
export PYTHONPYCACHEPREFIX=/tmp/s123-recheck-pycache
java -version
mvn -version

python3 tools/session123/verify123.py \
  --evidence /tmp/s123-recheck-focused \
  --build /tmp/s123-recheck-build \
  --m2 /tmp/ccdr-java-toolchain/m2 --timeout 2400
```

On another machine, supply an installed JDK/Maven on PATH and replace the local
Maven cache path. The existing runner deliberately invokes Maven offline, so its
dependencies must already be available. No manual javac substitutes for Maven.
Every evidence directory must be NEW; existing receipts are never overwritten.
A build directory may be reused only when recorded explicitly as incremental.

The default selector is
`Session123NativeCharacterTest,Session121ActionSymmetryTest`.
The wrapper is designed to record all actual Java-source/Python-verifier SHA256
values at launch and finish, with configurable `--hash-workers` (default 16) and
file-addition/removal detection. No complete wrapper PASS is claimed for this
execution: the original serial posthash and the later concurrent preflight were
cancelled for excessive remote-filesystem I/O. The accepted execution partition
below and complete Git/ZIP source binding replace those redundant rereads. It then calls the inherited Maven-only runner with all
required export properties, a separate build directory and `-Xmx1800m` for tests.
The independent replay consumes the NEW native exports and reconstructs source
objects rather than accepting their verdicts.

For a broader affected selector, reuse the build explicitly and keep separate
evidence:

```sh
python3 tools/session123/verify123.py \
  --evidence /tmp/s123-recheck-affected \
  --build /tmp/s123-recheck-build \
  --m2 /tmp/ccdr-java-toolchain/m2 \
  --tests 'Session115*Test,Session116*Test,Session117*Test,Session118*Test,Session119*Test,Session120*Test,Session121*Test,Session122*Test,Session123*Test,Session99CriticalDerivationTest,Session103IntrinsicSymmetryTest' \
  --skip-independent --timeout 2400

python3 tools/session121/independent121.py \
  --export /tmp/s123-recheck-affected/maven/exports/S121_ACTION_SYMMETRIES.json \
  --receipt /tmp/s123-recheck-affected/independent121.json
```

The fresh S123 independent replay can also be run separately:

```sh
python3 tools/session123/independent123.py \
 --export /tmp/s123-recheck-focused/maven/exports/S123_NATIVE_CHARACTERS.json \
 --receipt /tmp/s123-recheck-focused/independent123-replay.json
```

Its positive phase checks all original 16 native objects, complete maximal
isotropy, full elementary-Hom linear/cubic products, exact trace-kernel image,
common-character untwist and every finite center action on every elementary
coefficient. It enforces the exact coordinate-to-native kernel embedding while accepting a
consistently invertible rebasing of both matrices. Its 15 adversarial controls
corrupt traces, basis images, characters,
volume, global kernels and a native chart. JUnit separately checks malformed
inputs, noncommuting general matrix controls, nonunitary frames, typed execution,
private construction and defensive copies. These finite checks accompany the
universal proofs in DERIVATION.md; they do not replace those proofs.

## Actual accepted execution partition

- Initial focused epoch: Maven timed out after 1,200 seconds during test
  compilation, before executing any tests. All 1,196 production sources compiled.
- Focused incremental default Maven lifecycle: **13 tests PASS**, including seven
  new tests and six inherited action-symmetry tests; zero failures/errors/skips.
- Broader standard Maven `surefire:test` goal on that SAME completed compilation:
  **132 tests / 22 classes PASS**, zero failures/errors/skips. This was not a new
  compile or an unfiltered full-module run.
- Repaired standalone S123 exact gate: **16 original native configurations PASS,
  15 corruptions rejected, one consistently rebased positive certificate accepted**.
  The first gate failed a corruption test; the missing cross-field embedding
  equality was added without changing Java production or test sources.
- S121 exact replay: **8 symmetry / 3 anomaly cases PASS**, 243 matrix equalities,
  204,639 entries and 1,301 scalar assertions.
- Separate disconnected controls and their versioned recipe PASS. The compactness
  recipe checks 96 native basis vectors and 14 mixed directions across all 16
  configurations. Run the code blocks in DISCONNECTED_CONTROLS.md and
  CUBIC_POSITIVITY_CONTROL.md from the repository root.
- Complete committed source binding: **2,233 files PASS** (1,636 Java, 596 Python,
  one POM), equal to the original launch manifest except exactly two recorded
  verification-only repairs. All Java/POM bytes are identical. Run the versioned
  recipe in SOURCE_BINDING_RECIPE.md. This is NOT a completed workspace posthash.

VERIFICATION.json contains the exact original argv, environment, acceptance
receipts, raw counters, cancelled/failed epochs and source bindings. To replay
from committed mathematical exports without another Maven invocation:

```sh
python3 tools/session123/independent123.py \
 --export docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json \
 --receipt /tmp/s123-native-committed-replay.json
python3 tools/session121/independent121.py \
 --export docs/audit/session123/evidence/S121_ACTION_SYMMETRIES.json \
 --receipt /tmp/s123-s121-committed-replay.json
```

## Using the source ZIP

The source-only ZIP is a `git archive` selection, not a history bundle. It contains
the complete Maven module sources/resources, its POM, verification tools, S122 and
S123 audit records, and the S103 input fixtures required by the affected tests.
It intentionally omits generated build output and old bulk evidence.

The verification runners record a Git HEAD. If working only from the ZIP,
initialize a local snapshot repository after extraction (or apply the delivered
patch to the recorded public baseline). For a ZIP-only local snapshot:

```sh
git init
git config gc.auto 500
git add .
git -c user.name='Local reproduction' -c user.email='reproduction@localhost' \
 commit -m 'Initialize exact delivered source snapshot'
```

That local snapshot commit is NOT the delivered history commit; compare the ZIP
entry bytes with the external release binding before treating it as authenticated
source. The delivered patch preserves the public baseline-to-final differences;
it does not erase earlier session records.

## Scope and exclusions

Consult VERIFICATION.json for the commands ACTUALLY run in this execution, exact
counts, failures/repairs and receipt bindings. Examples above are reproducibility
commands, not claims that every example was executed. A successful selected suite
is not a full-module pass. CI, Lean and Java 8 runtime verification are separately
reported as not run unless an actual receipt says otherwise. The earlier S122
unfiltered-module timeout is historical evidence, not a current S123 full pass.

No finite trace computation selects physical chirality, a global gauge group,
field multiplicity, Higgs/Yukawa/neutrino data or a continuum operator. In
particular the common-character twist changes the representation and its global
kernel; it is not adopted as a physical source law.
