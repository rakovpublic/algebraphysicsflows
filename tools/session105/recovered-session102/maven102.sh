#!/usr/bin/env bash
# S102-owned provisioned-path-aware entry point. Never writes v2 peer build/lock.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
if [[ -n "${JAVA_HOME:-}" && -x "$JAVA_HOME/bin/java" ]]; then export PATH="$JAVA_HOME/bin:$PATH"
elif [[ -x /tmp/ccdr-java-toolchain/jdk/bin/java ]]; then export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk; export PATH="$JAVA_HOME/bin:$PATH"
elif ! command -v java >/dev/null 2>&1; then echo 'Java unavailable' >&2; exit 127; fi
if command -v mvn >/dev/null 2>&1; then MAVEN="$(command -v mvn)"
elif [[ -x /tmp/ccdr-java-toolchain/maven/bin/mvn ]]; then MAVEN=/tmp/ccdr-java-toolchain/maven/bin/mvn
else echo 'Maven unavailable' >&2; exit 127; fi
cd "$ROOT/groupimp"
export MAVEN_OPTS="-Xmx512m"
exec python3 - "$MAVEN" "$@" <<'PY'
import fcntl,os,sys
from pathlib import Path
p=Path('/tmp/ccdr-s102');p.mkdir(parents=True,exist_ok=True)
lock=(p/'maven102.lock').open('a+')
fcntl.flock(lock.fileno(),fcntl.LOCK_EX|fcntl.LOCK_NB);os.set_inheritable(lock.fileno(),True)
args=sys.argv[2:]
for a in args:
    if a.startswith(('-Ds101.build.directory=','-Dmaven.repo.local=','-DargLine=','--file','-f')):raise SystemExit('S102 runner owns build,heap,POM and repository parameters')
os.execv(sys.argv[1],[sys.argv[1]]+args+['-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory=/tmp/ccdr-s102/build','-DargLine=-Xmx1024m','-DforkCount=1','-DreuseForks=true'])
PY
