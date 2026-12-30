# Reproduce S124c1

Run at the project root (or extracted source ZIP root), with directory paths for build/output outside the project:

```bash
PYTHONDONTWRITEBYTECODE=1 python3 -u tools/session124/independent124_c1.py \
  --receipt /tmp/s124c1-e1.json
PYTHONDONTWRITEBYTECODE=1 python3 tools/session124/verify124_c1_circles.py \
  --e1 /tmp/s124c1-e1.json --receipt /tmp/s124c1-circles.json

# Requires a JDK and Maven. Not a test result in this delivery.
mvn -f groupimp/pom.xml -Ds101.build.directory=/tmp/s124-c1-build \
  '-Dtest=Session124ConfigurationJetsTest' -DargLine=-Xmx1800m test
```

The patch baseline is the prior local delivery commit `5bc691d2c9d36be6788b05bbe946f37146206739`. At that commit, run `git apply --check --binary /path/to/Session124_continuation1_changes.patch`. The standalone archive does not require applying either patch. Source ZIP assembly uses `git archive --format=zip FINAL_LOCAL_COMMIT -- <ordered manifest paths>` (Git tree order). The separate source binding supplies the exact archived path set, Git modes/blob IDs, and per-file SHA-256; historical build/cache/JUnit artifacts remain excluded as in the prior release.
