#!/usr/bin/env python3
"""Controls over actual finite exports; not production program/bytecode mutants."""
from pathlib import Path
import copy,json,os,tempfile,unittest
from capture_b5_exports101 import E
from check_supplied_spectral101 import verify,sha,dump
RAW=Path(os.environ.get('S101_B8_OBSERVATIONS',str(E/'V2_B8_RAW')))
def rebind(d):
 c=d['certificate'];e=c['execution'];i=('SuppliedFiniteRealTriple-v1\n'+dump(c['inputs']))if c['transport_parent_payload']is None else('SuppliedFiniteRealTripleTransport-v1\n'+c['transport_parent_hash']+'\n'+dump(c['basis_W']));e['input_canonical']=i;e['input_hash']=sha(i);e['operation_id']=d['operation'];e['provenance']=d['provenance'];p=copy.deepcopy(d);p['certificate'].pop('execution');payload=dump(p);e['payload_sha256']=sha(payload);e['output_hash']=sha(d['operation']+'\n'+sha(i)+'\n'+e['region']+'\n'+d['provenance']+'\n'+payload)
class SuppliedSpectralControls(unittest.TestCase):
 def reject(self,name,change,anchor):
  with tempfile.TemporaryDirectory(prefix='s101-b8-control-')as tmp:
   d=json.loads((RAW/(name+'.json')).read_text());change(d);rebind(d);(Path(tmp)/'record.json').write_text(dump(d));r=verify(tmp);self.assertEqual(r['status'],'FAIL');self.assertTrue(any(c['id']=='record.'+anchor and not c['pass']for c in r['checks']),anchor)
   for key in('payload_hash','output_hash','input_hash','input_canonical'):self.assertTrue(next(c['pass']for c in r['checks']if c['id']=='record.'+key),key)
 def test_actual_sixteen_exports_recompute(self):
  r=verify(RAW);self.assertEqual(r['status'],'PASS_SCOPED_FINITE_DATA');self.assertEqual(r['observations'],16);self.assertTrue(any(v['independent_finite_relations_hold']for v in r['records']));self.assertTrue(any(not v['independent_finite_relations_hold']for v in r['records']));self.assertFalse(r['full_170_acceptance'])
 def test_failed_first_order_cannot_be_promoted_by_fresh_bindings(self):
  def change(d):d['certificate']['finite_relations_hold']=True;d['status']='SUPPLIED_FINITE_REAL_TRIPLE_VERIFIED'
  self.reject('first-order-negative',change,'computed_verdict')
 def test_adjoint_transport_is_not_antiunitary_transport(self):
  self.reject('phase-transport',lambda d:d['certificate']['inputs'].__setitem__('U',[[['1','0'],['0','0']],[['0','0'],['1','0']]]),'antiunitary_covariant')
 def test_erased_nonzero_first_order_residual_rejected(self):
  def change(d):d['certificate']['residuals']['first_order_0_0']={'matrix':[[['0','0']for _ in range(4)]for _ in range(4)],'zero':True}
  self.reject('first-order-negative',change,'first_order_0_0.matrix')
 def test_provenance_label_promotion_rejected_even_when_execution_hashes_rebound(self):self.reject('ko7',lambda d:d.__setitem__('provenance','NATIVE'),'provenance')
 def test_declared_grading_cannot_replace_actual_anticommutation(self):self.reject('ko6',lambda d:d['certificate']['inputs'].__setitem__('gamma',[[['1','0'],['0','0']],[['0','0'],['1','0']]]),'typed_domain.gamma_D')
 def test_omitted_adjoint_tests_do_not_form_complete_report(self):
  def change(d):d['certificate']['star_generator_count']=1
  self.reject('adjoint-negative',change,'star_count')
 def test_invented_parent_hash_rejected(self):self.reject('phase-transport',lambda d:d['certificate'].__setitem__('transport_parent_hash','0'*64),'parent_hash')
 def test_parent_is_semantically_recomputed_not_just_hashed(self):
  def change(d):
   c=d['certificate'];p=json.loads(c['transport_parent_payload']);p['certificate']['inputs']['D'][0][1]=['2','0'];rebind(p);c['transport_parent_payload']=dump(p);c['transport_parent_hash']=sha(c['transport_parent_payload'])
  self.reject('phase-transport',change,'parent.typed_domain.D_self_adjoint')
 def test_invalid_dimensions_fail_closed_before_dense_work(self):
  with tempfile.TemporaryDirectory(prefix='s101-b8-cap-')as tmp:
   d=json.loads((RAW/'ko7.json').read_text());d['certificate']['inputs']['dimension']=9;rebind(d);(Path(tmp)/'record.json').write_text(dump(d));self.assertRaises(ValueError,verify,tmp)
 def test_no_analytic_index_from_finite_relations(self):self.reject('ko7',lambda d:d['certificate'].__setitem__('analytic_index_claimed',True),'physical_firewall')
 def test_unrecognized_expected_answer_or_native_oracle_fields_rejected(self):self.reject('ko7',lambda d:d['certificate'].__setitem__('Java_expected_native_answer',True),'certificate_fields')
if __name__=='__main__':unittest.main(verbosity=2)
