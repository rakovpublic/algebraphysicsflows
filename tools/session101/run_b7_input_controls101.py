#!/usr/bin/env python3
"""Persist only the ten targeted B7 verifier controls."""
from pathlib import Path
import hashlib,io,unittest
from capture_b5_exports101 import R,E,sha,put
from run_b5_python_controls101 import flatten
import test_b7_input_absence101 as tests

def main():
 base=R/'tools/session101';names=['check_independent101.py','check_fermionic_input_absence101.py','test_b7_input_absence101.py','run_b7_input_controls101.py','run_b5_python_controls101.py'];bound={str((base/n).relative_to(R)):sha(base/n)for n in names};raw={p.name:sha(p)for p in(E/'V2_B7_RAW').glob('*.json')};suite=unittest.defaultTestLoader.loadTestsFromModule(tests);ids=list(flatten(suite));log=io.StringIO();result=unittest.TextTestRunner(stream=log,verbosity=2).run(suite);text=log.getvalue();Path('/tmp/s101v2-b7-input-controls.log').write_text(text);unchanged=all(sha(R/n)==v for n,v in bound.items())and raw=={p.name:sha(p)for p in(E/'V2_B7_RAW').glob('*.json')};ok=result.wasSuccessful()and result.testsRun==len(ids)==10 and not result.skipped and unchanged;report={'profile':'TARGETED_REBOUND_OBSERVATION_FALSIFIERS_NOT_PRODUCTION_MUTANTS','tests':result.testsRun,'failures':len(result.failures),'errors':len(result.errors),'skipped':len(result.skipped),'passed':ok,'inputs_unchanged':unchanged,'source_sha256':bound,'raw_sha256':raw,'method_ids':ids,'log_sha256':hashlib.sha256(text.encode()).hexdigest(),'problems':[{'method':t.id(),'traceback':msg}for t,msg in result.failures+result.errors],'full_170_acceptance':False};put(E/'V2_B7_INPUT_CONTROL_TESTS.json',report);print('B7 input controls',result.testsRun,'PASS'if ok else'FAIL');return 0 if ok else 1
if __name__=='__main__':raise SystemExit(main())
