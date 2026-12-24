#!/usr/bin/env python3
"""Falsify the independent queue parser with altered claims; not production PIT mutants."""
from pathlib import Path
import copy,json,subprocess,sys,tempfile,unittest
R=Path(__file__).resolve().parents[2];RAW=R/'docs/audit/evidence/session101/V2_B5_RAW/session101-queue-observations.jsonl'
class QueueClaims(unittest.TestCase):
 @classmethod
 def setUpClass(cls):cls.rows=[json.loads(x)for x in RAW.read_text().splitlines()]
 def execute(self,change=None,expected=None):
  rows=copy.deepcopy(self.rows)
  if change:change(rows[0])
  with tempfile.TemporaryDirectory(prefix='s101-queue-control-')as d:
   d=Path(d);p=d/'raw.jsonl';out=d/'out.json';p.write_text(''.join(json.dumps(x,separators=(',',':'))+'\n'for x in rows));c=subprocess.run([sys.executable,'-B',str(R/'tools/session101/check_queue_event101.py'),'--observations',str(p),'--output',str(out)],capture_output=True,text=True,timeout=30)
   if not change:self.assertEqual(c.returncode,0,c.stdout+c.stderr);self.assertEqual(json.loads(out.read_text())['total'],1516)
   else:
    self.assertNotEqual(c.returncode,0)
    if expected:self.assertTrue(out.is_file(),c.stderr);self.assertTrue(any(x['id'].endswith(expected)and not x['pass']for x in json.loads(out.read_text())['checks']),expected)
 def test_baseline(self):self.execute()
 def test_full_nullity(self):self.execute(lambda o:o.__setitem__('full_nullity',99),'.actual_full_spatial_ranks')
 def test_spatial_nullity(self):self.execute(lambda o:o.__setitem__('spatial_nullity',99),'.actual_full_spatial_ranks')
 def test_recomputed_module_flag(self):self.execute(lambda o:o.__setitem__('module_verified',False),'.affine_parent_not_trusted_boolean')
 def test_spatial_constant_rank_header(self):
  self.execute(lambda o:o['differential'].__setitem__('payload_canonical',o['differential']['payload_canonical'].replace('spatialConstantRank=true','spatialConstantRank=false')),'.linear_differential_schema')
 def test_old_payload_schema(self):self.execute(lambda o:o['differential'].__setitem__('payload_canonical',o['differential']['payload_canonical'].replace('spatialConstantRank=true\n','')))
 def test_parent_run_id(self):self.execute(lambda o:o['reset'].__setitem__('input_canonical','other-run;'+o['reset']['input_canonical']),'.reset_parent_binding')
 def test_kernel_basis(self):
  def change(o):
   p=o['differential']['payload_canonical'].splitlines();p[5]='[[0, 0]]';o['differential']['payload_canonical']='\n'.join(p)
  self.execute(change,'.full_kernel')
 def test_reset_verified_field(self):self.execute(lambda o:o['reset'].__setitem__('payload_canonical',o['reset']['payload_canonical'].replace(';verified=true',';verified=false')),'.affine_parent_not_trusted_boolean')
 def test_native_promotion(self):self.execute(lambda o:o.__setitem__('native_state',True),'.no_native_or_fairness_promotion')
if __name__=='__main__':unittest.main(verbosity=2)
