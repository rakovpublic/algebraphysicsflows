# Reproduce Session124

Run from the repository or extracted source archive root. The independent gate uses committed raw native charts and Python standard-library exact arithmetic; it does not need Java.

```bash
PYTHONDONTWRITEBYTECODE=1 python3 -u tools/session124/independent124.py \
  --receipt /tmp/independent124.json
```

With a working JDK and Maven, run the new typed Java integration/export test, then ask the verifier to compare every exported tangent fibre and profile kernel to its independent reconstruction:

```bash
java -version
mvn -version
mvn -f groupimp/pom.xml -Ds101.build.directory=/tmp/s124-build \
  -Ds124.exports=/tmp/s124-exports '-Dtest=Session124SourceTangentTest' \
  -DargLine=-Xmx1800m test
PYTHONDONTWRITEBYTECODE=1 python3 -u tools/session124/independent124.py \
  --java-export /tmp/s124-exports/S124_TANGENTS.json \
  --receipt /tmp/independent124-java-compared.json
```

For inherited regression scope use the property setup in `../session123/continuation3/REPRODUCE.md` and add `-Ds124.exports=/tmp/s124-exports` plus `Session124*Test` to its test selection. The focused Maven command and broader check are **not** recorded as passing here. New Java tests were not compiled in this sandbox; the comparison option in the Python verifier was not executed in the absence of a fresh export. No manual `javac` or Java 8 runtime check was attempted.

The release patch applies to public commit `45fe8123bea423135417cd716b530eda8fa17b6e`, not to the unavailable private continuation3 delivery object. In a Git checkout of that public baseline, use `git apply --check --binary /path/to/Session124_changes.patch` before applying. The release binding outside the archive records archive/patch/report hashes and the final clean Git tree; the separate binding lists SHA256, mode and Git blob for every archived file. Historical build artifacts and caches are excluded from the ZIP; the public project history itself was not rewritten.
