#!/usr/bin/env python3
"""Black-box semantic-inventory controls, not production PIT mutants."""
from pathlib import Path
import json,shutil,subprocess,sys,tempfile,unittest
from capture_b5_exports101 import R,E
class InventoryControls(unittest.TestCase):
 def execute(self,filename=None,change=None,anchor=None):
  with tempfile.TemporaryDirectory(prefix='s101-b6-inventory-control-')as tmp:
   folder=Path(tmp)/'raw';shutil.copytree(E/'V2_B6_RAW',folder)
   if filename:
    p=folder/filename
    if filename.endswith('.jsonl'):
     x=[json.loads(s)for s in p.read_text().splitlines()if s.strip()];change(x);p.write_text(''.join(json.dumps(s,separators=(',',':'))+'\n'for s in x))
    else:
     x=json.loads(p.read_text());change(x);p.write_text(json.dumps(x))
   out=Path(tmp)/'result.json';done=subprocess.run([sys.executable,'-B',str(R/'tools/session101/verify_b6_semantic_inventory101.py'),'--raw-dir',str(folder),'--output',str(out)],capture_output=True,text=True,timeout=180)
   if filename:
    self.assertNotEqual(done.returncode,0,done.stdout+done.stderr)
    if anchor:
     self.assertTrue(out.exists(),done.stderr);self.assertTrue(any(not c['pass']and c['id']==anchor for c in json.loads(out.read_text())['checks']))
   else:
    self.assertEqual(done.returncode,0,done.stdout+done.stderr);self.assertEqual(len(json.loads(out.read_text())['entries']),9)
 def test_complete_inventory(self):self.execute()
 def test_missing_semantic_case(self):self.execute('session101-b6-semantic-observations.jsonl',lambda x:x.pop())
 def test_actual_corruption_cannot_be_called_valid(self):self.execute('session101-b6-corrupted-state.json',lambda x:x.__setitem__('actual_is_valid',True),'old_state_used_as_post.actual_java_rejected')
 def test_wrong_replacement_is_not_requested_mutant(self):self.execute('session101-b6-corrupted-state.json',lambda x:x.__setitem__('replacement','other'),'old_state_used_as_post.actual_java_rejected')
 def test_mixed_policy_rejection_cannot_disappear(self):self.execute('session101-history-observations.jsonl',lambda rows:next(x for x in rows if x['label']=='mixed-policy').__setitem__('error',None),'mixed_policy.actual_java_rejected')
 def test_shortest_axis_alternative_cannot_be_enabled(self):self.execute('session101-b6-semantic-observations.jsonl',lambda rows:next(x for x in rows if x['label']=='shortest-axis-substituted').__setitem__('enabled',True),'shortest_axis_substitution.actual_alternative_rejected')
 def test_duplicate_labels_do_not_supply_missing_cases(self):self.execute('session101-b6-semantic-observations.jsonl',lambda rows:rows.append(rows[0]),'unique_queue_labels')
 def test_missing_policy_is_not_positive_event(self):self.execute('session101-queue-observations.jsonl',lambda rows:next(x for x in rows if x['label']=='missing-policy').__setitem__('enabled',True),'run1.all_checks_pass')
if __name__=='__main__':unittest.main(verbosity=2)
