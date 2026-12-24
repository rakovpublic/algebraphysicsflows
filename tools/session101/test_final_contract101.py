#!/usr/bin/env python3
"""Final-H metadata contracts and four actual release-verifier source mutants.
Input counterexamples alone are not counted as mutants. Syntax/import errors never count as kills.
"""
import argparse,hashlib,io,json,tempfile,types,unittest
from pathlib import Path
import verify_final_contract101 as production
import run_final_gate101 as gate
from unittest.mock import patch
TARGET=production

class FinalContracts(unittest.TestCase):
 def test_hash_binding_positive(self):
  with tempfile.TemporaryDirectory(prefix='s101-final-hash-') as tmp:
   p=Path(tmp)/'receipt';p.write_bytes(b'finite functional correctness fixture');self.assertIsNone(TARGET.require_hash(p,hashlib.sha256(p.read_bytes()).hexdigest()))
   catalog='groupimp/src/test/resources/mathematics/concrete-catalog.tsv';root=Path(tmp);current=root/catalog;current.parent.mkdir(parents=True);current.write_text('actual compiled registry descriptor\n');raw=root/'raw';raw.mkdir();(raw/'catalog.tsv').write_text(current.read_text());before={catalog:'old-generated-hash','groupimp/src/main/java/Example.java':'same-java'};after={catalog:'new-generated-hash','groupimp/src/main/java/Example.java':'same-java'}
   with patch.object(gate,'R',root):
    self.assertEqual({catalog},set(TARGET.execution_source_drift(before,after,raw)))
    with self.assertRaises(AssertionError):TARGET.execution_source_drift(before,dict(after,**{'groupimp/src/main/java/Example.java':'changed-java'}),raw)
    (raw/'catalog.tsv').write_text('different registry\n')
    with self.assertRaises(AssertionError):TARGET.execution_source_drift(before,after,raw)
 def test_hash_mismatch_rejected(self):
  with tempfile.TemporaryDirectory(prefix='s101-final-hash-') as tmp:
   p=Path(tmp)/'receipt';p.write_bytes(b'finite functional correctness fixture')
   with self.assertRaises(ValueError):TARGET.require_hash(p,'0'*64)
 def test_exact_task_ids_positive(self):self.assertIsNone(TARGET.require_task_ids([{'task_id':'T'+str(i)} for i in range(8231,8401)]))
 def test_missing_task_rejected(self):
  with self.assertRaises(ValueError):TARGET.require_task_ids([{'task_id':'T'+str(i)} for i in range(8231,8400)])
 def test_historical_denominator_positive(self):self.assertIsNone(TARGET.require_ten(10))
 def test_changed_denominator_rejected(self):
  with self.assertRaises(ValueError):TARGET.require_ten(13)
 def test_cited_refs_positive(self):self.assertIsNone(TARGET.require_cited_refs({'refs/tags/S100-FINAL':'a'*40},{'refs/tags/S100-FINAL':'a'*40}))
 def test_changed_cited_ref_rejected(self):
  with self.assertRaises(ValueError):TARGET.require_cited_refs({'refs/tags/S100-FINAL':'b'*40},{'refs/tags/S100-FINAL':'a'*40})

def main(argv=None):
 global TARGET
 p=argparse.ArgumentParser();p.add_argument('--mutations-output',required=True,type=Path);p.add_argument('--final-gate',action='store_true');a=p.parse_args(argv)
 if not a.final_gate:p.error('TESTS_DEFERRED_TO_FINAL_GATE')
 stream=io.StringIO();baseline=unittest.TextTestRunner(stream=stream).run(unittest.defaultTestLoader.loadTestsFromTestCase(FinalContracts));source=Path(production.__file__).read_text();cases=[('hash_binding'," if not isinstance(expected,str) or not re.fullmatch('[0-9a-f]{64}',expected) or sha(path)!=expected:",'test_hash_mismatch_rejected'),('task_contiguity'," if [r.get('task_id') for r in rows]!=['T'+str(i) for i in range(8231,8401)]:",'test_missing_task_rejected'),('historical_denominator'," if type(denominator) is not int or denominator!=10:",'test_changed_denominator_rejected'),('cited_bundle_ref'," if any(actual.get(k)!=v for k,v in cited.items()):",'test_changed_cited_ref_rejected')];mutants=[]
 if baseline.wasSuccessful():
  for name,old,test in cases:
   if source.count(old)!=1:raise AssertionError('unique production guard mutation site required: '+name)
   changed=source.replace(old,' if False:',1);module=types.ModuleType('s101_release_mutant_'+name);module.__file__=production.__file__;exec(compile(changed,production.__file__,'exec'),module.__dict__);TARGET=module;result=unittest.TextTestRunner(stream=stream).run(unittest.TestSuite([FinalContracts(test)]));mutants.append({'id':name,'kind':'ACTUAL_PRODUCTION_RELEASE_VERIFIER_SOURCE_MUTATION','production_source_sha256':hashlib.sha256(source.encode()).hexdigest(),'mutated_source_sha256':hashlib.sha256(changed.encode()).hexdigest(),'tests_run':result.testsRun,'assertion_failures':len(result.failures),'errors':len(result.errors),'status':'KILLED' if result.testsRun==1 and len(result.failures)==1 and not result.errors else 'SURVIVED_OR_INVALID','killing_test':test})
 TARGET=production;report={'profile':'FINAL_RELEASE_CONTRACTS_AND_ACTUAL_SOURCE_MUTATIONS','baseline_tests':baseline.testsRun,'baseline_passed':baseline.wasSuccessful(),'mutants':mutants,'assertion_killed':sum(x['status']=='KILLED' for x in mutants),'input_cases_count_as_mutants':False,'syntax_or_import_errors_count_as_kills':False};a.mutations_output.parent.mkdir(parents=True,exist_ok=True);a.mutations_output.write_text(json.dumps(report,indent=2)+'\n');print(json.dumps(report,indent=2));return 0 if report['baseline_passed'] and report['assertion_killed']==4 else 1
if __name__=='__main__':raise SystemExit(main())
