#!/usr/bin/env python3
"""Bind fresh B6 runtime exports and independently executing exact checkers."""
from pathlib import Path
import copy
from unified_verification101 import ROOT as R,put,sha,load,require,verify_bindings
E=R/'docs/audit/evidence/session101'
def main():
 execution=load(E/'V2_B6_QUEUE_EXECUTION.json');require(execution['status']=='EXECUTED_ACTUAL_BOUNDED_PIT_NOT_ALL_AREA_ACCEPTANCE','Need completed actual baseline/PIT');require(execution['baseline_totals']=={'tests':65,'failures':0,'errors':0,'skipped':0}and execution['same_exact_site_set_as_B5'],'Incomplete baseline/site comparison');focused=load(E/'V2_B6_FOCUSED.json');require(focused['status']=='PASS_SCOPED'and focused['actual_unique_methods']==282 and focused['compiled_bytes_unchanged']and focused['source_inputs_unchanged'],'Need actual fresh282-method execution');source=E/'V2_B6_SOURCE_INPUTS.json';current=load(source);old=load(E/'V2_B4_FOCUSED_INPUTS.json');require(all(current['files'].get(k)==v for k,v in old['files'].items()),'Old producer sources changed');require(set(current['files'])-set(old['files'])=={'groupimp/src/test/java/mathematics/jordan/QueueMutationBoundaryTest.java'},'Unexpected extra source set')
 manifest=copy.deepcopy(load(E/'V2_B5_UNIFIED_INPUTS.json'));manifest.update(source_record=str(source.relative_to(R)),source_record_sha256=sha(source),production_tree=current['production_tree'],test_tree=current['test_tree'],evidence_epoch='B6',input_hashes={});manifest['p7_reuse_scope']='No historical raw producer results substituted: all observation roles use exports from the actual fresh282-method B6 focused execution. Prior compiled bytes lost in the outage are NOT claimed preserved. The new65-method baseline rebuilt from source; all current checkers actually execute.'
 inputs=manifest['input_hashes']
 for group in(execution,focused):
  for relative,entry in group['raw_exports'].items():require(sha(R/relative)==entry['sha256'],'Fresh raw mismatch');inputs[relative]=entry['sha256']
 for spec in manifest['checkers']:
  spec['arguments']=[s.replace('V2_B5_RAW/','V2_B6_FRESH_RAW/').replace('V2_B4_CURRENT_RAW','V2_B6_FRESH_RAW').replace('V2_B6_FRESH_RAW/session101-b3-observations.json','V2_B6_FRESH_RAW/b3-observations.json')for s in spec['arguments']]
 for name in('V2_B6_QUEUE_EXECUTION.json','V2_B6_COMPILED_INPUTS.json','V2_B6_FOCUSED.json'):inputs[str((E/name).relative_to(R))]=sha(E/name)
 for name in manifest['checker_hashes']:manifest['checker_hashes'][name]=sha(R/name)
 manifest['checker_hashes']['tools/session101/build_b6_manifest101.py']=sha(Path(__file__))
 verify_bindings(R,manifest);put(E/'V2_B6_UNIFIED_INPUTS.json',manifest);print('B6 bound',len(manifest['checkers']),'profiles to fresh282 exports')
if __name__=='__main__':main()
