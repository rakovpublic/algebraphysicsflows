#!/usr/bin/env python3
"""Literal binding/row-hash and metadata falsifiers; never production bytecode mutants."""
import copy,unittest
from unittest.mock import patch
import governance_verification101 as g
class Hashes(unittest.TestCase):
 def test_key_order(self):self.assertEqual(g.canonical_hash({'x':1,'y':2}),g.canonical_hash({'y':2,'x':1}))
 def test_self_digest_excluded(self):self.assertEqual(g.canonical_hash({'x':1}),g.canonical_hash({'x':1,'record_sha256':'anything'}))
 def test_producer_hash_not_excluded(self):self.assertNotEqual(g.canonical_hash({'output_sha256':'a'}),g.canonical_hash({'output_sha256':'b'}))
 def test_work_state_bound(self):self.assertNotEqual(g.canonical_hash({'work_state':'VERIFIED'}),g.canonical_hash({'work_state':'IN_PROGRESS'}))
 def test_provenance_bound(self):self.assertNotEqual(g.canonical_hash({'provenance':'NATIVE'}),g.canonical_hash({'provenance':'DECLARED'}))
 def test_boolean_not_string(self):self.assertNotEqual(g.canonical_hash({'pass':False}),g.canonical_hash({'pass':'false'}))
 def test_unicode_exact(self):self.assertNotEqual(g.canonical_hash({'x':'γ'}),g.canonical_hash({'x':'gamma'}))
 def test_literal_rule(self):self.assertEqual(g.literal_requirements('| Rule 197 — Name | exact `law`. |\n')[0],{'R197':'exact `law`.'})
 def test_literal_lock(self):self.assertEqual(g.literal_requirements('| C61 | exact refusal. |\n')[1],{'C61':'exact refusal.'})
 def test_other_lock_not_imported(self):self.assertEqual(g.literal_requirements('| C60 | legacy. |\n')[1],{})
 def test_actual_prompt_count(self):
  p=g.ROOT/'docs/prompts/SESSION101_PROMPT_T8231-T8400_SOL61.md';a,b=g.literal_requirements(p.read_text());self.assertEqual(list(a)+list(b),g.ORDER)
class RuntimeBindingFalsifiers(unittest.TestCase):
 def execute(self,suffix,change,check):
  original=g.load
  def changed(path):
   obj=original(path)
   if str(path).endswith(suffix):obj=copy.deepcopy(obj);change(obj)
   return obj
  with patch.object(g,'load',side_effect=changed):result=g.verify(g.ROOT)
  self.assertEqual(result['status'],'FAIL');self.assertTrue(any(x['id']==check and not x['pass']for x in result['checks']));self.assertFalse(result['full_170_acceptance'])
 def test_positive(self):
  result=g.verify(g.ROOT);self.assertEqual(result['status'],'PASS_SCOPED_BINDINGS');self.assertEqual(result['literal_rules'],12);self.assertEqual(result['literal_locks'],12);self.assertFalse(result['full_original_semantic_gate'])
 def test_literal_definition_tamper(self):self.execute('RULEBOOK_S101.json',lambda d:d['rules'][0].__setitem__('requirement','fixture is native'),'literal.R197')
 def test_unexecuted_method(self):self.execute('V2_B5_GOVERNANCE_CONTRACT.json',lambda d:d['coverage'][0].__setitem__('negative_contract_methods',['mathematics.jordan.NativeTransitionAndResetTest#notExecuted']),'R197.negative_contract_methods.notExecuted')
 def test_native_fixture_promotion(self):self.execute('V2_B5_GOVERNANCE_CONTRACT.json',lambda d:d.__setitem__('native_positive_physical_inputs_supplied',True),'runtime.no_native_fixture_adopted')
 def test_semantic_inflation(self):self.execute('V2_B5_GOVERNANCE_CONTRACT.json',lambda d:d.__setitem__('all_repository_rule_semantics_proved',True),'runtime.no_full_semantic_inflation')
 def test_task_record_tamper(self):self.execute('TASK_LEDGER_S101.json',lambda d:d['tasks'][0].__setitem__('verdict','SM_DERIVED'),'ledger.record_digest.T8231')
 def test_completion_inflation(self):self.execute('TASK_LEDGER_S101.json',lambda d:d.__setitem__('full_170_acceptance',True),'ledger.no_completion_inflation')
if __name__=='__main__':unittest.main(verbosity=2)
