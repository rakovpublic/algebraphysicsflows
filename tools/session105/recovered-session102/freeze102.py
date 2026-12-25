#!/usr/bin/env python3
"""Pre-execution byte manifest only; never executes a control or compiles code.
The initial FREEZE.json is preserved. Output reports/receipts are not execution
inputs: editing final evidence cannot invalidate the tested source-input manifest.
"""
import hashlib,json,subprocess
from pathlib import Path
root=Path(__file__).resolve().parents[2];paths={'tools/session101/check_p7_matrices101.py'}
names=subprocess.check_output(['git','diff','--name-only','b544a636','--','groupimp/src'],cwd=root,text=True).splitlines()
for name in names:
    if (root/name).is_file():paths.add(name)
for pattern in ['groupimp/src/main/java/mathematics/topology/*Certificate.java','groupimp/src/main/java/mathematics/topology/TriggerCascadeAdmission.java','groupimp/src/test/java/mathematics/jordan/Session102*Test.java','tools/session102/*']:
    for p in root.glob(pattern):
        if p.is_file() and p.suffix!='.pyc':paths.add(str(p.relative_to(root)))
for name in ['SOURCE_PACK.json','AUTHOR_DECISIONS_SOURCE_S102.md','AUTHOR_DECISIONS_S102.json','IMPLEMENTATION_CONTRACT.json','CONTINUATION_CONTRACT.json','MATHEMATICS.md']:
    paths.add('docs/audit/session102/'+name)
record={'session':102,'epoch':'continuation','base_commit':'4b299287e31b3ef46b5f71dbc524c7a1257f0a61','branch':'session102','state':'COMMITTED_UNVERIFIED_UNTIL_FINAL_GATES','files_sha256':{p:hashlib.sha256((root/p).read_bytes()).hexdigest() for p in sorted(paths)},'ci':'CI_NOT_RUN','no_tests_executed_by_freeze':True,'historical_freeze_preserved':'docs/audit/session102/FREEZE.json','output_reports_are_not_execution_inputs':True}
p=root/'docs/audit/session102/FREEZE_CONTINUATION.json';p.write_text(json.dumps(record,indent=2)+'\n');print('Frozen',len(paths),'source/test/input paths;no control execution')
