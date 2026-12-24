#!/usr/bin/env python3
"""Final-gate-only negative controls using actual module-producer observations."""
import argparse,json,os,tempfile,unittest
from pathlib import Path
from check_polynomial_constraint_modules101 import verify
class PolynomialModuleControls(unittest.TestCase):
 @classmethod
 def setUpClass(cls):
  value=os.environ.get('S101_B11_OBSERVATIONS')
  if not value:raise RuntimeError('Actual final-gate Java module exports required in S101_B11_OBSERVATIONS')
  cls.folder=Path(value)
 def test_actual_export_baseline(self):self.assertEqual('PASS_SCOPED_POLYNOMIAL_MODULES',verify(self.folder)['status'])
 def bad(self,name,mutate):
  d=json.loads((self.folder/(name+'.json')).read_text());mutate(d)
  with tempfile.TemporaryDirectory(prefix='s101-b11-control-')as folder:
   (Path(folder)/'mutant.json').write_text(json.dumps(d));self.assertEqual('FAIL',verify(folder)['status'])
 def test_point_only_is_not_generator_identity(self):self.bad('module-point-only',lambda d:d.__setitem__('global_module_verified',True))
 def test_off_constraint_point_is_not_preserved_event(self):self.bad('module-off-constraint',lambda d:d.__setitem__('event_constraint_preserved',True))
 def test_no_post_state_blocks_transport(self):self.bad('module-no-post',lambda d:d.__setitem__('global_module_verified',True))
 def test_no_native_map_cannot_be_a_positive_event(self):self.bad('module-no-map',lambda d:d.__setitem__('event_constraint_preserved',True))
 def test_missing_generators_cannot_close_module(self):self.bad('module-no-generators',lambda d:d.__setitem__('global_module_verified',True))
 def test_multiplier_derivative_term_cannot_be_dropped(self):self.bad('module-off-constraint',lambda d:d['differential_modulo_ideal_residuals'].__setitem__(0,[{'powers':[1],'coefficient':'1'},{'powers':[0],'coefficient':'-1'}]))
 def test_point_multiplier_recomputed(self):self.bad('module-nonconstant',lambda d:d['T_at_point'][0].__setitem__(0,'1'))
 def test_supplied_module_does_not_become_native(self):self.bad('module-nonconstant',lambda d:d.__setitem__('native_reset',True))
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--final-gate',action='store_true');a=p.parse_args()
 if not a.final_gate:p.error('TESTS_DEFERRED_TO_FINAL_GATE')
 unittest.main(argv=['test_polynomial_module_controls101'])
