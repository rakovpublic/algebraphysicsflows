#!/usr/bin/env python3
"""Rerun unchanged established identity checkers on freshly exported focused-cohort data."""
from pathlib import Path
import argparse,hashlib,json,shutil,subprocess,time,traceback
R=Path(__file__).resolve().parents[2];E=R/'docs/audit/evidence/session101'
def J(p):return json.loads(Path(p).read_text())
def sha(p):return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def put(p,x):p=Path(p);t=p.with_name('.'+p.name+'.pending');t.write_text(json.dumps(x,indent=2)+'\n');t.replace(p)
p=argparse.ArgumentParser();p.add_argument('--output-dir',required=True,type=Path);a=p.parse_args();T=Path('/tmp/s101v2-b4-focused');Path('/tmp/s101v2-b4-independent.done').unlink(missing_ok=True);RAW=E/'V2_B4_CURRENT_RAW';RAW.mkdir(exist_ok=True);state={'status':'RUNNING','profile':'UNCHANGED_ESTABLISHED_CHECKERS_ON_FRESH270_COHORT_EXPORTS','source_execution':'V2_B4_FOCUSED.json','runs':[],'full_170_acceptance':False}
def save():put(E/'V2_B4_CURRENT_INDEPENDENT.json',state);put(a.output_dir/'B4_CURRENT_INDEPENDENT_V2.json',state)
try:
 focused=J(E/'V2_B4_FOCUSED.json');assert focused['status']=='PASS_SCOPED'and focused['actual_unique_methods']==270;state['source']=focused['after'];manifest={}
 for old in(E/'V2_B3_CURRENT_RAW').rglob('*'):
  if not old.is_file():continue
  rel=old.relative_to(E/'V2_B3_CURRENT_RAW');source=T/('observations'if rel.parts[0]=='joint'else rel.parts[0]);source=source.joinpath(*rel.parts[1:]);assert source.is_file(),str(source);dest=RAW/rel;dest.parent.mkdir(exist_ok=True,parents=True);shutil.copyfile(source,dest);manifest[str(rel)]={'sha256':sha(dest),'producer_export_sha256':sha(source),'source':str(source)}
 state['raw_manifest']=manifest;save();old=J(E/'V2_B3_CURRENT_INDEPENDENT_MANIFEST.json')
 for previous in old['runs']:
  command=[x.replace('V2_B3_','V2_B4_')for x in previous['command']];checker=Path(command[1]);assert sha(checker)==previous['checker_sha256'];log=Path('/tmp/s101v2-b4-'+checker.stem+'.log');print('START',checker.name,flush=True)
  with log.open('w')as out:result=subprocess.run(command,stdout=out,stderr=subprocess.STDOUT,timeout=600)
  output=Path(command[command.index('--output')+1]);run={'command':command,'checker_sha256':sha(checker),'exit_code':result.returncode,'result':J(output)if output.exists()else{},'log_sha256':sha(log)};state['runs'].append(run);save();print('END',checker.name,result.returncode,flush=True)
  if result.returncode:break
 state['assertion_executions']=sum(x['result'].get('checks',x['result'].get('new_checks',0))for x in state['runs']);state['failure_count']=sum(x['result'].get('failures',0)for x in state['runs']);state['raw_inputs_unchanged']=all(sha(RAW/k)==v['sha256']for k,v in manifest.items());state['status']='PASS_SCOPED'if len(state['runs'])==9 and all(x['exit_code']==0 for x in state['runs'])and state['failure_count']==0 and state['raw_inputs_unchanged']else'FAIL_OR_INCOMPLETE'
except Exception:state.update(status='ERROR',error=traceback.format_exc());traceback.print_exc()
finally:save();Path('/tmp/s101v2-b4-independent.done').write_text(state['status']);print('FINAL',state['status'],state.get('assertion_executions'),flush=True)
