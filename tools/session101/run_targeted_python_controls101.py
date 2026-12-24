#!/usr/bin/env python3
"""Persist a small packet-specific Python control run, not a broad sweep."""
from pathlib import Path
import argparse,hashlib,importlib,io,time,unittest
from capture_b5_exports101 import R,E,sha,put
from run_b5_python_controls101 import flatten

def main():
 p=argparse.ArgumentParser();p.add_argument('--packet',choices=['B8'],required=True);p.add_argument('--final-gate',action='store_true');a=p.parse_args()
 if not a.final_gate:p.error('TESTS_DEFERRED_TO_FINAL_GATE: checker/control execution requires explicit --final-gate')
 names=['check_independent101.py','check_supplied_spectral101.py','test_b8_spectral_controls101.py','run_targeted_python_controls101.py','run_b5_python_controls101.py'];base=R/'tools/session101';bound={str((base/n).relative_to(R)):sha(base/n)for n in names};raw={p.name:sha(p)for p in(E/'V2_B8_RAW').iterdir()};suite=unittest.defaultTestLoader.loadTestsFromModule(importlib.import_module('test_b8_spectral_controls101'));ids=list(flatten(suite));log=io.StringIO();start=time.monotonic();result=unittest.TextTestRunner(stream=log,verbosity=2).run(suite);elapsed=time.monotonic()-start;text=log.getvalue();Path('/tmp/s101v2-b8-python-controls.log').write_text(text);unchanged=all(sha(R/n)==v for n,v in bound.items())and raw=={p.name:sha(p)for p in(E/'V2_B8_RAW').iterdir()};ok=result.wasSuccessful()and result.testsRun==len(ids)==12 and not result.skipped and unchanged;report={'profile':'TARGETED_FINITE_SPECTRAL_REBOUND_OBSERVATION_CONTROLS_NOT_PRODUCTION_MUTANTS','tests':result.testsRun,'failures':len(result.failures),'errors':len(result.errors),'skipped':len(result.skipped),'passed':ok,'elapsed_seconds':elapsed,'inputs_unchanged':unchanged,'source_sha256':bound,'raw_sha256':raw,'method_ids':ids,'log_sha256':hashlib.sha256(text.encode()).hexdigest(),'problems':[{'method':t.id(),'traceback':msg}for t,msg in result.failures+result.errors],'full_170_acceptance':False};put(E/'V2_B8_CONTROL_TESTS.json',report);print('B8 controls',result.testsRun,'PASS'if ok else'FAIL');return 0 if ok else 1
if __name__=='__main__':raise SystemExit(main())
