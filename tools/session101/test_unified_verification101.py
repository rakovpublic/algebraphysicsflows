#!/usr/bin/env python3
"""Adversarial orchestrator controls, NOT production mutants or new mathematical proofs."""
from pathlib import Path
from tempfile import TemporaryDirectory
import copy,json,subprocess,unittest
from unittest.mock import patch
import unified_verification101 as u
class Counts(unittest.TestCase):
 def reject(self,x):
  with self.assertRaises(u.VerificationError):u.report_count(x)
 def test_list_positive(self):self.assertEqual(u.report_count({'total':1,'passed':1,'checks':[{'pass':True}]}),1)
 def test_numeric_positive(self):self.assertEqual(u.report_count({'checks':7,'failures':0}),7)
 def test_new_checks_positive(self):self.assertEqual(u.report_count({'new_checks':7,'failures':0}),7)
 def test_assertions_positive(self):self.assertEqual(u.report_count({'assertions':7,'failures':0}),7)
 def test_exact_legacy_qdescent_schema(self):self.assertEqual(u.report_count({'checks':7,'status':'PASS_SCOPED','profile':'EXACT_NATIVE_VERTEX_OVERLAP_JOINT_GRAPH_DESCENT_AND_A3_NECESSARY_CONDITIONS'}),7)
 def test_unknown_status_only_schema(self):self.reject({'checks':7,'status':'PASS_SCOPED','profile':'UNRECOGNIZED'})
 def test_failure(self):self.reject({'checks':7,'failures':1})
 def test_missing_failure_counter(self):self.reject({'checks':7})
 def test_zero(self):self.reject({'checks':0,'failures':0})
 def test_negative(self):self.reject({'checks':-1,'failures':0})
 def test_boolean_count(self):self.reject({'checks':True,'failures':0})
 def test_inflated_list(self):self.reject({'total':2,'passed':2,'checks':[{'pass':True}]})
 def test_partial(self):self.reject({'total':2,'passed':1})
 def test_false_assertion(self):self.reject({'total':1,'passed':1,'checks':[{'pass':False}]})
 def test_nonboolean_assertion(self):self.reject({'total':1,'passed':1,'checks':[{'pass':1}]})
 def test_expected_oracle(self):self.reject({'checks':7,'failures':0,'uses_Java_expected_values':True})
 def test_full170_inflation(self):self.reject({'checks':7,'failures':0,'full_170_acceptance':True})
 def test_bad_status(self):self.reject({'checks':7,'failures':0,'status':'RUNNING'})
 def test_missing_schema(self):self.reject({'status':'PASS'})
 def test_nonobject(self):self.reject([])
class Bindings(unittest.TestCase):
 def setUp(self):
  self.temp=TemporaryDirectory(prefix='s101-orchestrator-controls-');self.addCleanup(self.temp.cleanup);self.root=Path(self.temp.name);self.file('groupimp/src/main/X.java','class X {}');self.file('source.json',json.dumps({'production_tree':'main','test_tree':'test','files':{'groupimp/src/main/X.java':u.sha(self.root/'groupimp/src/main/X.java')}}))
  inputs={}
  for n in range(7):path='raw/'+str(n)+'.json';self.file(path,'{}');inputs[path]=u.sha(self.root/path)
  codes={}
  for name in u.SCRIPTS.values():path='tools/session101/'+name;self.file(path,'# identity verifier fixture\n');codes[path]=u.sha(self.root/path)
  self.m={'profile':'S101_B5_UNIFIED_EXISTING_EXACT_CHECKERS','production_tree':'main','test_tree':'test','source_record':'source.json','source_record_sha256':u.sha(self.root/'source.json'),'input_hashes':inputs,'checker_hashes':codes,'checkers':[{'id':id,'script':'tools/session101/'+u.SCRIPTS[id],'arguments':['--output','{output}']}for id in u.REQUIRED]}
 def file(self,p,text):p=self.root/p;p.parent.mkdir(parents=True,exist_ok=True);p.write_text(text)
 def reject(self):
  with self.assertRaises((u.VerificationError,FileNotFoundError)):u.verify_bindings(self.root,self.m)
 def test_positive(self):self.assertEqual(u.verify_bindings(self.root,self.m)['production_tree'],'main')
 def test_missing_checker(self):self.m['checkers'].pop();self.reject()
 def test_duplicate_checker(self):self.m['checkers'][1]=self.m['checkers'][0];self.reject()
 def test_wrong_script_role(self):self.m['checkers'][0]['script']=self.m['checkers'][1]['script'];self.reject()
 def test_stale_raw(self):self.file('raw/0.json','changed');self.reject()
 def test_stale_code(self):self.file('tools/session101/check_independent101.py','changed');self.reject()
 def test_stale_java(self):self.file('groupimp/src/main/X.java','changed');self.reject()
 def test_missing_raw(self):(self.root/'raw/0.json').unlink();self.reject()
 def test_stale_source_record(self):self.file('source.json','{}');self.reject()
 def test_tree_mismatch(self):self.m['test_tree']='other';self.reject()
 def test_unbound_file_argument(self):self.file('new.json','{}');self.m['checkers'][0]['arguments']=['new.json','--output','{output}'];self.reject()
 def test_unbound_directory_member(self):self.file('raw/extra.json','{}');self.m['checkers'][0]['arguments']=['raw','--output','{output}'];self.reject()
 def test_external_absolute_argument(self):self.m['checkers'][0]['arguments']=['/tmp/other.json','--output','{output}'];self.reject()
 def test_escape_argument(self):self.m['checkers'][0]['arguments']=['../other.json','--output','{output}'];self.reject()
 def test_missing_output(self):self.m['checkers'][0]['arguments']=[];self.reject()
 def test_empty_bindings(self):self.m['input_hashes']={};self.reject()
 def test_path_escape(self):
  with self.assertRaises(u.VerificationError):u.scoped_path(self.root,'../outside')
 def test_worker_nonzero(self):
  with patch.object(u.subprocess,'run',return_value=subprocess.CompletedProcess([],3)),self.assertRaises(u.VerificationError):u.run_checker(self.root,self.m['checkers'][0],self.root,1)
 def test_worker_missing_report(self):
  with patch.object(u.subprocess,'run',return_value=subprocess.CompletedProcess([],0)),self.assertRaises(u.VerificationError):u.run_checker(self.root,self.m['checkers'][0],self.root,1)
 def test_worker_false_report(self):
  def execute(*a,**k):self.file('foundations.json',json.dumps({'checks':4,'failures':1}));return subprocess.CompletedProcess([],0)
  with patch.object(u.subprocess,'run',side_effect=execute),self.assertRaises(u.VerificationError):u.run_checker(self.root,self.m['checkers'][0],self.root,1)
 def test_worker_failed_report_is_preserved(self):
  def execute(*a,**k):self.file('foundations.json',json.dumps({'checks':4,'failures':1}));return subprocess.CompletedProcess([],1)
  with patch.object(u.subprocess,'run',side_effect=execute),self.assertRaises(u.CheckerFailure)as caught:u.run_checker(self.root,self.m['checkers'][0],self.root,1)
  self.assertEqual(caught.exception.evidence['report']['failures'],1)
  self.assertIn('report_sha256',caught.exception.evidence)
 def test_worker_timeout(self):
  with patch.object(u.subprocess,'run',side_effect=subprocess.TimeoutExpired('test',1)),self.assertRaises(u.CheckerFailure)as caught:u.run_checker(self.root,self.m['checkers'][0],self.root,1)
  self.assertEqual(caught.exception.evidence['error_type'],'TimeoutExpired')
 def test_failed_run_persists_false_acceptance(self):
  self.file('manifest.json',json.dumps(self.m));self.file('raw/0.json','changed');x=u.run(self.root,self.root/'manifest.json',self.root/'result.json');self.assertEqual(x['status'],'FAIL_OR_INCOMPLETE');self.assertFalse(x['full_170_acceptance']);self.assertEqual(x['runs'],[])
if __name__=='__main__':unittest.main(verbosity=2)
