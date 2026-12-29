# Reproduce continuation3

Use the original project root or the extracted source ZIP root. Put build/export/cache files outside the source tree. Actual accepted toolchain, commands, source hashes and any failed epochs are recorded in VERIFICATION.json/evidence; this recipe is not an unexecuted clean-build/CI claim.

```bash
BUILD=/tmp/s123-c3-reproduce-build
EXPORTS=/tmp/s123-c3-reproduce-exports
mkdir -p "$EXPORTS"
ARGS=()
for PROP in s109.exports s110.exports s111.exports s112.exports s113.exports \
 s114.exports s114c.exports s115.exports s115c.exports s115d.exports \
 s116.exports s116c.exports s116e.exports s117.exports s117c1.exports \
 s118.exports s118c1.exports s119.exports s119.c1.exports s119.c2.exports \
 s120.exports s120.c1.exports s121.exports s122.exports \
 s123c1.exports s123c2.exports s123c3.exports; do
 ARGS+=("-D$PROP=$EXPORTS")
done
mvn -f groupimp/pom.xml "${ARGS[@]}" \
 -Ds101.build.directory="$BUILD" -Dmaven.compiler.useIncrementalCompilation=false \
 '-Dtest=Session115*Test,Session116*Test,Session117*Test,Session118*Test,Session119*Test,Session120*Test,Session121*Test,Session122*Test,Session123*Test,Session99CriticalDerivationTest,Session103IntrinsicSymmetryTest' \
 -Ds103.inputs="$PWD/docs/audit/session103/inputs" -DargLine=-Xmx1800m test
PYTHONPYCACHEPREFIX=/tmp/s123-c3-reproduce-pycache \
 python3 tools/session123/independent123_c3.py \
 --export "$EXPORTS/S123_SOURCE_PROJECTOR_OPERATORS.json" \
 --receipt /tmp/s123-c3-reproduce-independent.json
```

The new independent program reuses only the existing standalone exact arithmetic, BIT Clifford construction and polynomial parsing. It freshly solves full ambient projector centralizers. It validates source/potential/equipment matrices and every affine coefficient in the full fields; it independently solves all nine completed laws on the faithful coefficient representation with all scalar coordinates retained. Exported law comparisons are full parameter-kernel comparisons under the verified repeated-block/profile reduction, not claims of byte-identical redundant equation rows. DERIVATION.md states the hypotheses of that reduction.

The first bounded independent E0 run exceeded its 1200s watchdog after reaching the second pencil; it remains unaccepted and preserved. The fresh E1 verifier reuses the EXISTING standalone monic/proportional real-row normalizer before the UNCHANGED legacy Gaussian kernel. It still constructs all nine law systems and every scalar parameter. Five direct legacy-kernel equivalence controls include empty, zero, dependent, full-rank and unchanged complex-row cases. This is exact constraint redundancy removal, not a theorem replacing the fresh nine-law solve or a new arithmetic/selection engine.

The original native geometry is full-object/SHA pinned to its earlier independent certificate, not freshly re-derived. Exact-zero shortcuts reuse frozen immutable Z zeros and eight original-primitive crosschecks. Z arithmetic and elimination remain unchanged. Mutations must reject changed constructions, lost ambient directions or hidden genuine arrow defects; legitimate kernel basis changes must still pass.

The actual gate may reuse a retained external Maven build and offline repository; its receipt says so. A default Maven test lifecycle is distinct from standalone Surefire and manual javac. Do not add overlapping earlier/fresh totals. Current inherited exports may be rebound to earlier certificates only by exact byte equality with unchanged verifier source, explicitly labelled as inherited validation rather than fresh execution.

Source binding uses the preceding complete Git source map plus immutable Git blob changes, checking the complete current path set. Unchanged blobs retain their earlier SHA256, while each changed/new source blob is freshly hashed. This avoids repeatedly rereading every historical file while preserving exact source identity. A final clean-worktree check and complete Git archive/blob/mode/source-map checks bind the delivery.

The final source ZIP is produced by `git archive`; the binary patch starts at continuation2 delivery `4262fd7afe29f5a7916aadc8c55cba15a333199f`. Reverse patch dry-run is checked without applying it. Compiled/build/cache/JUnit-report directories and unrelated peer worktrees are excluded. No push or fresh remote-head observation is implied.
