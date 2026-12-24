#!/usr/bin/env bash
# Isolated v2 Maven entry point. Authoring this launcher does NOT execute acceptance.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
if [[ -n "${JAVA_HOME:-}" && -x "$JAVA_HOME/bin/java" ]]; then
  export PATH="$JAVA_HOME/bin:$PATH"
elif [[ -x /tmp/ccdr-java-toolchain/jdk/bin/java ]]; then
  export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
  export PATH="$JAVA_HOME/bin:$PATH"
elif command -v java >/dev/null 2>&1; then
  unset JAVA_HOME
else
  echo 'No executable Java found in JAVA_HOME, recorded provisioned path, or PATH.' >&2; exit 127
fi
if command -v mvn >/dev/null 2>&1; then
  MAVEN="$(command -v mvn)"
elif [[ -x /tmp/ccdr-java-toolchain/maven/bin/mvn ]]; then
  MAVEN=/tmp/ccdr-java-toolchain/maven/bin/mvn
else
  echo 'No executable Maven found in PATH or recorded provisioned path.' >&2; exit 127
fi
cd "$ROOT/groupimp"
# The Python process only validates launch arguments and holds our own advisory lock
# across exec. It never searches for, kills or changes a peer process/worktree.
exec python3 - "$MAVEN" "$@" <<'PY'
import fcntl,os,re,sys
from pathlib import Path

PRIVATE=Path('/tmp/s101v2-isolated')
BUILD=PRIVATE/'build'
LIMIT=1024**3
maven,args=sys.argv[1],sys.argv[2:]

def heap_values(text):
    out=[]
    for token in re.findall(r'-(?:Xmx|XX:MaxHeapSize=)([^\s,;\"\']*)',text):
        match=re.fullmatch(r'([0-9]+)([kKmMgG]?)',token)
        if not match:
            raise ValueError('unrecognized explicit maximum heap: '+token)
        value=int(match.group(1))*({'':1,'k':1024,'m':1024**2,'g':1024**3}[match.group(2).lower()])
        if value<=0 or value>LIMIT:
            raise ValueError('each explicit maximum heap must be positive and <=1GiB: '+token)
        out.append(value)
    return out

try:
    for name in ('MAVEN_OPTS','JAVA_TOOL_OPTIONS','JDK_JAVA_OPTIONS','_JAVA_OPTIONS'):
        heap_values(os.environ.get(name,''))
    for arg in args:
        heap_values(arg)
        if arg in ('-ff','-fae','-fn'):
            continue
        if arg=='-f' or arg.startswith('-f') or arg=='--file' or arg.startswith('--file='):
            raise ValueError('alternate POMs are not accepted;run the actual groupimp module POM')
        if arg.startswith('-Ds101.build.directory=') and arg.split('=',1)[1]!=str(BUILD):
            raise ValueError('v2 build directory is fixed at '+str(BUILD))
    opts=os.environ.get('MAVEN_OPTS','')
    # Last explicit root-VM heap wins over any earlier .mvn/jvm.config value.
    root_heap=min(heap_values(opts) or [512*1024**2])
    os.environ['MAVEN_OPTS']=opts+' -Xmx'+str(root_heap)
    argline=next((a.split('=',1)[1] for a in reversed(args) if a.startswith('-DargLine=')),'')
    if not heap_values(argline):
        argline+=' -Xmx1024m'
    args += ['-Ds101.build.directory='+str(BUILD),'-DargLine='+argline,'-DforkCount=1','-DreuseForks=false','-Dthreads=1']
    PRIVATE.mkdir(parents=True,exist_ok=True)
    lock=(PRIVATE/'maven.lock').open('a+')
    try:
        fcntl.flock(lock.fileno(),fcntl.LOCK_EX|fcntl.LOCK_NB)
    except BlockingIOError:
        raise ValueError('another own v2 Maven invocation holds the private lock;no process was stopped')
    os.set_inheritable(lock.fileno(),True)
    os.execv(maven,[maven]+args)
except (ValueError,OSError) as error:
    print('S101v2 launch rejected: '+str(error),file=sys.stderr)
    raise SystemExit(2)
PY
