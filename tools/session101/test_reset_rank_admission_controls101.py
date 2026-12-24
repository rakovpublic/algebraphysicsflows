"""Final-gate negative controls require actual Java observations;missing corpus is an error,not a skip."""
import copy,json,os,tempfile,unittest
from pathlib import Path
from check_reset_rank_admission101 import verify,java_json,sha

def rebind(row):
 e=row['certificate']['execution'];payload=copy.deepcopy(row);del payload['certificate']['execution'];p=java_json(payload);e['input_hash']=sha(e['input_canonical']);e['payload_sha256']=sha(p);e['output_hash']=sha(row['operation']+'\n'+e['input_hash']+'\n'+e['region']+'\n'+row['provenance']+'\n'+p)
def rebind_request(row):
 c=row['certificate'];c['execution']['input_canonical']='ResetRankRequest-v1\n'+c['quantity']+'\n'+c['evidence']+'\n'+str(c['claimed_value'])+'\n'+(c['parent_payload']if c['parent_payload']is not None else'PARENT_NOT_SUPPLIED');rebind(row)
class Controls(unittest.TestCase):
 @classmethod
 def setUpClass(cls):cls.original=json.loads(Path(os.environ.get('SESSION101_RANK_ADMISSION_RAW','groupimp/target/session101-rank-admission/cases.json')).read_text())
 def report(self,data):
  with tempfile.TemporaryDirectory(prefix='s101-rank-control-')as t:
   p=Path(t)/'cases.json';p.write_text(json.dumps(data));return verify(p)
 def test_actual_corpus(self):self.assertEqual('PASS_SCOPED_RANK_ADMISSION',self.report(self.original)['status'])
 def test_rehashed_source_prescription_cannot_be_admitted(self):
  d=copy.deepcopy(self.original);r=next(r for r in d['cases']if r['certificate']['quantity']=='SOURCE_HARD_CORE');r['certificate']['admitted']=True;r['status']='RANK_ROLE_ADMITTED';rebind(r);self.assertEqual('FAIL',self.report(d)['status'])
 def test_rehashed_native_promotion_cannot_use_comparator_rank(self):
  d=copy.deepcopy(self.original);r=next(r for r in d['cases']if r['certificate']['admitted']);r['certificate']['quantity']='NATIVE_SPATIAL_EVENT';r['certificate']['native_physical_rank_claim']=True;rebind_request(r);self.assertEqual('FAIL',self.report(d)['status'])
 def test_rehashed_wrong_parent_quantity_is_recomputed(self):
  d=copy.deepcopy(self.original);r=next(r for r in d['cases']if r['certificate']['quantity']=='SPATIAL_COMPARATOR_NULLITY'and r['certificate']['parent_payload']is not None and json.loads(r['certificate']['parent_payload'])['certificate']['map_kind']=='DECLARED_LINEAR_MAP');c=r['certificate'];p=json.loads(c['parent_payload']);p['certificate']['quantities']['q_event_comparator']=p['certificate']['quantities']['q_fullJac'];rebind(p);c['parent_payload']=java_json(p);c['parent_result_hash']=sha(c['parent_payload']);rebind_request(r);self.assertEqual('FAIL',self.report(d)['status'])
 def test_positive_only_corpus_does_not_satisfy_coverage(self):
  d=copy.deepcopy(self.original);d['cases']=[r for r in d['cases']if r['certificate']['admitted']];self.assertEqual('FAIL',self.report(d)['status'])
if __name__=='__main__':unittest.main()
