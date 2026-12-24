#!/usr/bin/env python3
"""Execute/persist real Python control suites, not production mutants or theorem counts."""
from pathlib import Path
import argparse,hashlib,importlib.util,io,json,unittest
from unified_verification101 import ROOT as R,put,sha
GROUPS={'orchestrator':('test_unified_verification101.py','V2_B5_ORCHESTRATOR_TESTS.json',['unified_verification101.py']),'queue':('test_queue_checker101.py','V2_B5_QUEUE_TESTS.json',['check_queue_event101.py']),'governance':('test_governance_verification101.py','V2_B5_GOVERNANCE_TESTS.json',['governance_verification101.py','refresh_b5_governance101.py','verify_session101.py'])}
def flatten(s):
 for t in s:
  if isinstance(t,unittest.TestSuite):yield from flatten(t)
  else:yield t.id()
def main():
 p=argparse.ArgumentParser();p.add_argument('--group',choices=list(GROUPS),action='append',required=True);a=p.parse_args();all_ok=True
 for group in a.group:
  filename,output,dependencies=GROUPS[group];base=R/'tools/session101';source=base/filename;spec=importlib.util.spec_from_file_location('b5_'+group+'_controls',source);module=importlib.util.module_from_spec(spec);spec.loader.exec_module(module);suite=unittest.defaultTestLoader.loadTestsFromModule(module);ids=list(flatten(suite));bound={str((base/n).relative_to(R)):sha(base/n)for n in[filename]+dependencies};log=io.StringIO();result=unittest.TextTestRunner(stream=log,verbosity=2).run(suite);text=log.getvalue();Path('/tmp/s101v2-b5-'+group+'-controls-final.log').write_text(text);unchanged=all(sha(R/n)==h for n,h in bound.items());ok=result.wasSuccessful()and unchanged;d={'profile':'VERIFIER_FALSIFICATION_CONTROLS_NOT_PRODUCTION_MUTANTS','group':group,'tests':result.testsRun,'failures':len(result.failures),'errors':len(result.errors),'skipped':len(result.skipped),'passed':ok,'source_inputs_unchanged':unchanged,'method_ids':ids,'source_sha256':bound,'log_sha256':hashlib.sha256(text.encode()).hexdigest(),'problems':[{'method':t.id(),'traceback':msg}for t,msg in result.failures+result.errors],'full_170_acceptance':False};put(R/'docs/audit/evidence/session101'/output,d);print(group,result.testsRun,'PASS'if ok else'FAIL',flush=True);all_ok=all_ok and ok
 return 0 if all_ok else 1
if __name__=='__main__':raise SystemExit(main())
