#!/usr/bin/env bash
# S103 owns its build directory and lock; does not touch active peer builds.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx512m
cd "$ROOT/groupimp"
exec python3 - "$ROOT" <<'PY'
import fcntl,os,sys
from pathlib import Path
root=Path(sys.argv[1]);p=Path('/tmp/ccdr-s103');p.mkdir(exist_ok=True)
f=(p/'maven.lock').open('a+');fcntl.flock(f.fileno(),fcntl.LOCK_EX|fcntl.LOCK_NB);os.set_inheritable(f.fileno(),True)
continuation=os.environ.get('S103_CONTINUATION')=='1'
selectors='Session103IntrinsicSymmetryTest,Session103ActualActionTest'+(',Session103CompletionTest' if continuation else '')
output=root/('docs/audit/session103/continuation/certificates' if continuation else 'docs/audit/session103/certificates')
args=['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-B','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory=/tmp/ccdr-s103/build','-DargLine=-Xmx1536m','-DforkCount=1','-DreuseForks=true','-Dtest='+selectors,'-Ds103.inputs='+str(root/'docs/audit/session103/inputs'),'-Ds103.output='+str(output),'test']
os.execv(args[0],args)
PY
