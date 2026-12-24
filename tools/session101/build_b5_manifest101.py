#!/usr/bin/env python3
"""Bind current same-source raw identity observations and exact checker versions."""
from pathlib import Path
import hashlib,json
from unified_verification101 import ROOT as R,REQUIRED,SCRIPTS,put,sha,load,require
E=R/'docs/audit/evidence/session101';prefix='tools/session101/'
def main():
 capture=load(E/'V2_B5_EXPORT_EXECUTION.json');old=load(E/'V2_B4_CURRENT_INDEPENDENT.json');require(capture['status']=='PASS_SOURCE_BOUND_EXPORTS'and capture['totals']['tests']==7,'Need seven successful fresh export methods');require(old['status']=='PASS_SCOPED','Need old source-bound P7 packet')
 for key in['production_tree','test_tree']:require(capture[key]==old['source'][key],'P7 replay source tree differs')
 inputs={str((E/'V2_B5_EXPORT_EXECUTION.json').relative_to(R)):sha(E/'V2_B5_EXPORT_EXECUTION.json'),str((E/'V2_B4_CURRENT_INDEPENDENT.json').relative_to(R)):sha(E/'V2_B4_CURRENT_INDEPENDENT.json')}
 for relative,entry in capture['raw_exports'].items():require(sha(R/relative)==entry['sha256'],'Fresh raw export mismatch');inputs[relative]=entry['sha256']
 for relative,entry in old['raw_manifest'].items():
  path=E/'V2_B4_CURRENT_RAW'/relative;require(sha(path)==entry['sha256'],'Versioned B4 raw export mismatch');inputs[str(path.relative_to(R))]=entry['sha256']
 raw='docs/audit/evidence/session101/V2_B5_RAW/'
 specs=[]
 def add(id,script,args):specs.append({'id':id,'script':prefix+script,'arguments':args+['--output','{output}']})
 add('foundations','check_independent101.py',[])
 add('frame_occupancy','check_b3_firewall101.py',[raw+'session101-b3-observations.json'])
 add('spectral','check_spectral_wave101.py',['--observations',raw+'session101-spectral-observations.jsonl','--algebraic-observations',raw+'session101-algebraic-observations.jsonl'])
 add('algebraic_spectral','check_algebraic_spectral101.py',['--observations',raw+'session101-algebraic-observations.jsonl'])
 for id,script,name in [('reset_state','check_reset_state101.py','session101-reset-state-observations.jsonl'),('polynomial_identity','check_polynomial_reset101.py','session101-v2-polynomial-reset.jsonl'),('queue','check_queue_event101.py','session101-queue-observations.jsonl'),('history','check_history_domain101.py','session101-history-observations.jsonl')]:add(id,script,['--observations',raw+name])
 old_by_name={Path(run['command'][1]).name:run for run in old['runs']};require(len(old_by_name)==9,'Nine distinct established P7/fermion/cross-stream checkers required')
 for id in REQUIRED[8:]:
  run=old_by_name[SCRIPTS[id]];command=run['command'];script=Path(command[1]);script=script if script.is_absolute()else Path.cwd()/script;require(sha(script)==run['checker_sha256'],'Old P7 checker source changed');relative=str(script.resolve().relative_to(R));args=command[2:];index=args.index('--output');args=args[:index]+args[index+2:];normalized=[]
  for arg in args:
   path=Path(arg)
   if path.is_absolute():arg=str(path.resolve().relative_to(R))
   elif str(R)in arg:arg=arg.replace(str(R)+'/','')
   elif arg.startswith(str(R.relative_to(Path.cwd()))+'/'):arg=arg[len(str(R.relative_to(Path.cwd())))+1:]
   normalized.append(arg)
  specs.append({'id':id,'script':relative,'arguments':normalized+['--output','{output}']})
 hashes={str(path.relative_to(R)):sha(path)for path in(R/'tools/session101').glob('check_*.py')}
 for name in['unified_verification101.py','build_b5_manifest101.py']:hashes[prefix+name]=sha(R/prefix/name)
 source=E/'V2_B4_FOCUSED_INPUTS.json';manifest={'profile':'S101_B5_UNIFIED_EXISTING_EXACT_CHECKERS','source_record':str(source.relative_to(R)),'source_record_sha256':sha(source),'production_tree':capture['production_tree'],'test_tree':capture['test_tree'],'input_hashes':inputs,'checker_hashes':hashes,'checkers':specs,'p7_reuse_scope':'Exact production/test trees and raw byte hashes bound to the completed B4 cohort; checkers are actually reexecuted, not old PASS flags.','native_physical_arrows_newly_closed':0,'full_170_acceptance':False};put(E/'V2_B5_UNIFIED_INPUTS.json',manifest);print('BOUND',len(specs),'profiles',len(inputs),'inputs',len(hashes),'checker/tool versions')
if __name__=='__main__':main()
