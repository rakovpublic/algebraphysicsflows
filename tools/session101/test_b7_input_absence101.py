#!/usr/bin/env python3
"""Rebound observation controls are not production bytecode mutations."""
from pathlib import Path
import json,os,shutil,tempfile,unittest
from capture_b5_exports101 import E
from check_fermionic_input_absence101 import verify,h,dumps
class InputAbsenceControls(unittest.TestCase):
 def execute(self,filename=None,change=None,anchor=None):
  with tempfile.TemporaryDirectory(prefix='s101-b7-absence-control-')as tmp:
   folder=Path(tmp)/'raw';shutil.copytree(Path(os.environ.get('S101_B7_OBSERVATIONS',str(E/'V2_B7_RAW'))),folder)
   if filename:
    p=folder/filename;doc=json.loads(p.read_text());change(doc);e=doc['certificate']['execution'];payload=dict(doc);payload['certificate']={k:v for k,v in doc['certificate'].items()if k!='execution'};payload=dumps(payload);e['payload_sha256']=h(payload);e['input_hash']=h(e['input_canonical']);e['output_hash']=h(doc['operation']+'\n'+e['input_hash']+'\n'+e['region']+'\n'+e['provenance']+'\n'+payload);p.write_text(dumps(doc))
   result=verify(folder)
   if filename:
    self.assertEqual(result['status'],'FAIL');self.assertTrue(any(c['id']==anchor and not c['pass']for c in result['checks']));prefix='jgd'if filename=='jgd-input.json'else'native'
    for suffix in('.payload_commitment','.output_commitment'):self.assertTrue(next(c['pass']for c in result['checks']if c['id']==prefix+suffix))
   else:self.assertEqual(result['status'],'PASS_SCOPED_INPUT_ABSENCE');self.assertFalse(result['positive_native_verifier_implemented']);self.assertFalse(result['full_170_acceptance'])
 def test_actual_current_route(self):self.execute()
 def test_dirac_native_terminal_rejected(self):self.execute('jgd-input.json',lambda d:d['certificate']['dirac_input_audit'].__setitem__('terminal','DIRAC_NATIVE'),'jgd.dirac.terminal')
 def test_missing_domain_erasure_rejected(self):self.execute('jgd-input.json',lambda d:d['certificate']['dirac_input_audit']['missing_inputs'].remove('operator_domain'),'jgd.dirac.missing_inputs')
 def test_gauge_table_is_not_native_carrier(self):self.execute('jgd-input.json',lambda d:d['certificate']['dirac_input_audit']['supplied_native_inputs'].__setitem__('actual_fermionic_carrier','gauge table dimension32'),'jgd.dirac.all_missing')
 def test_positive_native_verifier_flag_not_invented(self):self.execute('jgd-input.json',lambda d:d['certificate']['dirac_input_audit'].__setitem__('positive_native_verifier_implemented',True),'jgd.dirac.verifier_not_fabricated')
 def test_missing_extension_record_rejected(self):self.execute('native-route.json',lambda d:d['certificate']['native_extension_input_audits'].pop('grading_gamma'),'native.twelve_extensions')
 def test_gamma_prerequisites_cannot_disappear(self):self.execute('native-route.json',lambda d:d['certificate']['native_extension_input_audits']['grading_gamma'].__setitem__('missing_inputs',[]),'native.grading_gamma.missing_inputs')
 def test_top_level_native_claim_rejected(self):self.execute('native-route.json',lambda d:d.__setitem__('status','FERMIONIC_NATIVE'),'native.status')
 def test_parent_selection_lie_rejected_even_with_rebound_parent_hash(self):
  def change(d):
   c=d['certificate'];a=json.loads(c['native_a3_parent_payload']);a['certificate']['selected_native']=True;c['native_a3_parent_payload']=dumps(a);c['native_a3_parent_hash']=h(c['native_a3_parent_payload']);c['execution']['input_canonical']='NativeFermionicAudit-v1\n'+c['native_a3_parent_hash']+'\n'+c['conditional_fermion_parent_hash']
  self.execute('native-route.json',change,'native.parent_route_absent')
 def test_native_chirality_not_filled_from_labels(self):
  self.execute('native-route.json',lambda d:d['certificate'].__setitem__('chirality_claimed_native',True),'native.no_fixture_promotion')
  for name in ['gauge_representation','fermionic_state_carrier','lorentz_compatibility','chirality','real_structure_grading_dirac']:
   self.execute('native-route.json',lambda d:next(row for row in d['certificate']['components']if row['component']==name).__setitem__('status','NATIVE'),'native.component.'+name+'.status')
if __name__=='__main__':unittest.main(verbosity=2)
