#!/usr/bin/env python3
"""Authored final-gate falsifiers;requires actual B9 Java exports,never synthetic positive oracles."""
import argparse,copy,json,os,tempfile,unittest
from pathlib import Path
from check_reset_component_records101 import verify
class ResetRecordControls(unittest.TestCase):
 @classmethod
 def setUpClass(cls):
  raw=os.environ.get('S101_B9_OBSERVATIONS')
  if not raw:raise RuntimeError('Actual final-gate B9 Java observations required in S101_B9_OBSERVATIONS')
  cls.folder=Path(raw)
 def test_actual_exports_baseline(self):self.assertEqual('PASS_SCOPED_RESET_RECORDS',verify(self.folder)['status'])
 def bad(self,name,mutate):
  d=json.loads((self.folder/(name+'.json')).read_text());mutate(d['certificate'])
  with tempfile.TemporaryDirectory(prefix='s101-b9-control-')as t:
   (Path(t)/'mutant.json').write_text(json.dumps(d));self.assertEqual('FAIL',verify(t)['status'])
 def test_geometry_cannot_prove_matter(self):self.bad('field-matter-changed',lambda c:c['fields']['MATTER'].__setitem__('global_coordinate_identity',True))
 def test_point_equality_cannot_prove_identity(self):self.bad('field-point-coincidence',lambda c:c['fields']['MATTER']['rows'][0].__setitem__('global_coordinate_identity',True))
 def test_geometry_only_does_not_supply_other_fields(self):self.bad('field-geometry-only',lambda c:c.__setitem__('all_five_named_fields_supplied',True))
 def test_missing_post_state_stays_missing(self):self.bad('field-no-post',lambda c:c.__setitem__('post_state_available',True))
 def test_native_q_cannot_be_filled_from_source_q(self):self.bad('rank-block',lambda c:c['quantities'].__setitem__('q_event_native',1))
 def test_full_nullity_is_not_spatial_nullity(self):self.bad('rank-block',lambda c:c['quantities'].__setitem__('q_event_comparator',1))
 def test_nonsmooth_point_has_no_forced_derivative(self):self.bad('rank-absolute-interface',lambda c:c.__setitem__('jacobian',[['0']]))
 def test_critical_square_fibre_is_not_nullity(self):self.bad('rank-square-interface',lambda c:c['quantities'].__setitem__('q_fibre',1))
 def test_native_absence_cannot_be_zero_rank(self):self.bad('rank-absent',lambda c:c['quantities'].__setitem__('q_fullJac',0))
 def test_polynomial_jacobian_recomputed(self):self.bad('rank-polynomial',lambda c:c['jacobian'][0].__setitem__(0,'0'))
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--final-gate',action='store_true');a=p.parse_args()
 if not a.final_gate:p.error('TESTS_DEFERRED_TO_FINAL_GATE')
 unittest.main(argv=['test_reset_component_controls101'])
