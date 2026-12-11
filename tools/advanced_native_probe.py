"""Compile and run the exact native CCDR algebra compatibility probe after Maven compilation.

Usage: python3 tools/advanced_native_probe.py [--output evidence.json]
No external Python packages or alternate mathematical execution engine are used.
"""
import argparse
import json
import os
from pathlib import Path
import shutil
import subprocess
import tempfile

ROOT = Path(__file__).resolve().parents[1]


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--output', type=Path)
    args = parser.parse_args()
    home = Path(os.environ.get('JAVA_HOME', os.environ.get('CCDR_TOOLCHAIN_HOME', '/tmp/ccdr-java-toolchain') + '/jdk'))
    java = shutil.which('java') or str(home / 'bin/java')
    javac = shutil.which('javac') or str(home / 'bin/javac')
    classes = ROOT / 'groupimp/target/classes'
    api = Path.home() / '.m2/repository/org/apache/logging/log4j/log4j-api/2.17.1/log4j-api-2.17.1.jar'
    if not classes.is_dir():
        parser.error('Build groupimp with Maven first; target/classes is missing')
    with tempfile.TemporaryDirectory(prefix='advanced-native-probe-') as temporary:
        subprocess.run([javac, '-source', '8', '-target', '8', '-cp', str(classes), '-d', temporary, str(ROOT / 'tools/AdvancedCampaignProbe.java')], check=True)
        output = subprocess.check_output([java, '-Xmx512m', '-cp', os.pathsep.join([temporary, str(classes), str(api)]), 'AdvancedCampaignProbe'], text=True)
    values = {}
    for line in output.splitlines():
        key, value = line.split('\t')
        values[key] = True if value == 'true' else int(value) if value.lstrip('-').isdigit() else value
    data = {'input_head': '18e735991e10028f7c858bfcf29b573fa4daf831',
            'scope': 'Actual native O(Q) and embedded octonion factor in DixonZ2(Q); not a Lorentz or SM representation selection', 'results': values}
    result = json.dumps(data, indent=2) + '\n'
    if args.output:
        args.output.parent.mkdir(parents=True, exist_ok=True)
        args.output.write_text(result, encoding='utf-8')
    else:
        print(result, end='')
    return 0


if __name__ == '__main__':
    raise SystemExit(main())
