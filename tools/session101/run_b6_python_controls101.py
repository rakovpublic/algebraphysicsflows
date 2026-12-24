#!/usr/bin/env python3
"""Fresh B6 verifier controls; never overwrite historical B5 evidence."""
from pathlib import Path
import argparse,hashlib,importlib.util,io,unittest
from unified_verification101 import ROOT as R,put,sha
from run_b5_python_controls101 import flatten
GROUPS={'orchestrator':('test_unified_verification101.py',['unified_verification101.py']),'queue':('test_queue_checker101.py',['check_queue_event101.py']),'inventory':('test_b6_inventory101.py',['verify_b6_semantic_inventory101.py','check_queue_event101.py','check_history_domain101.py']),'governance':('test_b6_governance101.py',['test_governance_verification101.py','governance_verification101.py','verify_session101.py'])}
def main():
 p=argparse.ArgumentParser();p.add_argument('--group',choices=list(GROUPS),action='append',required=True);a=p.parse_args();all_ok=True
 for group in a.group:
  filename,deps=GROUPS[group];base=R/'tools/session101';spec=importlib.util.spec_from_file_location('b6_'+group+'_controls',base/filename);module=importlib.util.module_from_spec(spec);spec.loader.exec_module(module);suite=unittest.defaultTestLoader.loadTestsFromModule(module);ids=list(flatten(suite));bound={str((base/n).relative_to(R)):sha(base/n)for n in[filename]+deps+['run_b6_python_controls101.py','run_b5_python_controls101.py']};log=io.StringIO();result=unittest.TextTestRunner(stream=log,verbosity=2).run(suite);text=log.getvalue();Path('/tmp/s101v2-b6-'+group+'-controls.log').write_text(text);unchanged=all(sha(R/n)==h for n,h in bound.items());ok=result.wasSuccessful()and unchanged and not result.skipped and result.testsRun==len(ids)>0;d={'profile':'VERIFIER_FALSIFICATION_CONTROLS_NOT_PRODUCTION_MUTANTS','evidence_epoch':'B6','group':group,'tests':result.testsRun,'failures':len(result.failures),'errors':len(result.errors),'skipped':len(result.skipped),'passed':ok,'source_inputs_unchanged':unchanged,'method_ids':ids,'source_sha256':bound,'log_sha256':hashlib.sha256(text.encode()).hexdigest(),'problems':[{'method':t.id(),'traceback':msg}for t,msg in result.failures+result.errors],'full_170_acceptance':False};put(R/'docs/audit/evidence/session101'/('V2_B6_'+group.upper()+'_TESTS.json'),d);print(group,result.testsRun,'PASS'if ok else'FAIL',flush=True);all_ok=all_ok and ok
 return 0 if all_ok else 1
if __name__=='__main__':raise SystemExit(main())
