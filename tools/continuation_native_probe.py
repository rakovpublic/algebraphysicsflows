"""Export/check continuation results from actual AlgebraFlow execution (stdlib + existing Java toolchain only)."""
import argparse
import json
import os
from pathlib import Path
import shutil
import subprocess
import tempfile

ROOT = Path(__file__).resolve().parents[1]
FIXTURE = ROOT / 'docs/audit/CONTINUATION_MATHEMATICS_PROBE.json'

def execute():
    home = Path(os.environ.get('JAVA_HOME', os.environ.get('CCDR_TOOLCHAIN_HOME', '/tmp/ccdr-java-toolchain') + '/jdk'))
    java, javac = shutil.which('java') or str(home / 'bin/java'), shutil.which('javac') or str(home / 'bin/javac')
    classes = ROOT / 'groupimp/target/classes'
    api = Path.home() / '.m2/repository/org/apache/logging/log4j/log4j-api/2.17.1/log4j-api-2.17.1.jar'
    if not classes.is_dir():
        raise RuntimeError('Compile groupimp with Maven first; target/classes is missing')
    with tempfile.TemporaryDirectory(prefix='continuation-native-probe-') as temporary:
        subprocess.run([javac, '-source', '8', '-target', '8', '-cp', str(classes), '-d', temporary, str(ROOT / 'tools/ContinuationMathematicsProbe.java')], check=True)
        output = subprocess.check_output([java, '-Xmx512m', '-cp', os.pathsep.join([temporary, str(classes), str(api)]), 'ContinuationMathematicsProbe'], text=True)
    values = {}
    for line in output.splitlines():
        key, value = line.split('\t')
        if key in values:
            raise AssertionError('Duplicate native output ' + key)
        values[key] = value
    return {'input_head': '18e735991e10028f7c858bfcf29b573fa4daf831',
            'scope': 'Exact bounded native mathematical continuation; scalar/matrix outputs for independent Fraction checks. No Standard Model derivation, continuum claim or unrestricted completion.',
            'results': values}

def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--output', type=Path)
    parser.add_argument('--check', action='store_true')
    args = parser.parse_args()
    data = execute()
    if args.check:
        if data != json.loads((args.output or FIXTURE).read_text()):
            raise AssertionError('Checked native continuation output is stale')
        print('Native continuation probe matches %d exact outputs.' % len(data['results']))
    elif args.output:
        args.output.parent.mkdir(parents=True, exist_ok=True)
        args.output.write_text(json.dumps(data, indent=2) + '\n')
    else:
        print(json.dumps(data, indent=2))
    return 0

if __name__ == '__main__':
    raise SystemExit(main())
