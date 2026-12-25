#!/usr/bin/env bash
# Final focused S104 gate only; no clean/full-suite/history ladder.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx512m
cd "$ROOT/groupimp"
exec python3 - "$ROOT" <<'PY'
import fcntl,os,sys
from pathlib import Path
root=Path(sys.argv[1]);p=Path('/tmp/ccdr-s104');p.mkdir(exist_ok=True)
lock=(p/'maven.lock').open('a+');fcntl.flock(lock.fileno(),fcntl.LOCK_EX|fcntl.LOCK_NB);os.set_inheritable(lock.fileno(),True)
args=['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-B','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory=/tmp/ccdr-s104/build','-DargLine=-Xmx1536m','-DforkCount=1','-DreuseForks=true','-Dtest=Session104ContinuationTest,Session104ConstructiveTest,Session103ActualActionTest','-Ds104.output='+str(root/'docs/audit/session104/certificates/continuation'),'test']
os.execv(args[0],args)
PY
