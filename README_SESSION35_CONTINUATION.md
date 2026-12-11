# Session35 continuation kit

**SM NOT DERIVED; T903 overall PARTIAL; next T911.** Read `SESSION35_REPORT_Tasks903_PLUS.md` and `docs/audit/TASK903_PLUS_MATHEMATICAL_RESULTS.md` first.

This kit preserves an additive continuation of the full authoritative branch. It is **not** a reduced repository replacement. `.git`, build outputs and bulky older audit evidence are omitted solely for download size; the complete prior history remains on GitHub.

## Apply without losing history or dirty work

1. Clone/fetch `https://github.com/rakovpublic/algebraphysicsflows.git`, authoritative branch `ccdr-derivation-audit`.
2. Confirm the recorded input SHA: `002f630f574dc16b0bb5f206ab4690facf7ebb93` (tree `13399208349f9e528aeef5114c1cfb93b3b8248b`). If the branch has advanced or your checkout is dirty, preserve it and create an isolated worktree at that input; do not reset or overwrite it.
3. In the exact-base clean worktree, run `git apply --check /path/to/session35.patch.txt`, then `git apply /path/to/session35.patch.txt`. Do not reapply Session34; it is already committed in the input.
4. The ZIP's `source-snapshot/` contains production/test/tool source for convenience, not a command to replace your full checkout. Prefer the patch.
5. No commit or push was made. Use your own authorized identity/workflow for any later additive commit; do not invent an author or rewrite history.

## Verification

Use the installed toolchain discovered on your machine, not an assumed permanent /tmp path. In this execution it was:

```bash
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'
python3 tools/sync_native_catalog.py --check
python3 tools/coverage.py --check
python3 tools/continuation_native_probe.py --check
git diff --check
```

Actual local results and interrupted development attempts are recorded in the verification summary/evidence; no CI pass is implied. The API lists a dynamic Dependabot workflow but no build/test run/check at the input tip.

## Main qualifications

* Fold/Clifford constructions provide native block algebras, including an abstract AF-type candidate, but do not select their physical represented role or an SM carrier.
* Larger tensor carriers permit commuting factor actions and defeat a universal carrier nonexistence theorem; they are not selected physical matter.
* The normalized smooth closed spin-h deformation operator is conditional, not a native CDT continuum/refinement construction; canonical J0 fails its Clifford-symbol reality axiom.
* Full formal anomaly families, including simultaneous phase gauging, remain nonunique. Three generations are not selected by the topology-variable index.
* Crystallographic split preservation is normalization, not pointwise centralization. Only the latter restricts the stated point groups to C1/Ci.

The proof report documents all hypotheses, new proofs, independent controls and unresolved selection obligations. Source/hash manifests and all22 directed swap records are included.
