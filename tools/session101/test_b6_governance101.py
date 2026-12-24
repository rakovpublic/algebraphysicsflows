#!/usr/bin/env python3
"""Run the established 18 governance controls explicitly against B6 bindings."""
from unittest.mock import patch
import unittest
import test_governance_verification101 as legacy
import governance_verification101 as g
Hashes=legacy.Hashes
class CurrentRuntimeBindingFalsifiers(legacy.RuntimeBindingFalsifiers):
 def setUp(self):
  original=g.verify
  changer=patch.object(g,'verify',side_effect=lambda root:original(root,'B6'));changer.start();self.addCleanup(changer.stop)
 def execute(self,suffix,change,check):return super().execute(suffix.replace('V2_B5_','V2_B6_'),change,check)
if __name__=='__main__':unittest.main(verbosity=2)
