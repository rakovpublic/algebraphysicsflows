#!/usr/bin/env python3
"""Maven-only registered-flow gate and independent native reconstruction.
Every epoch is append-only. All source inputs are byte-bound at launch/finish.
No CI, Lean, Java8 runtime or full-module pass is implied by this selector.
"""
import argparse,datetime,hashlib,json,os,pathlib,subprocess,sys,time
from concurrent.futures import ThreadPoolExecutor
p=argparse.ArgumentParser();p.add_argument('--evidence',required=True);p.add_argument('--build',required=True);p.add_argument('--m2',required=True);p.add_argument('--tests',default='Session123NativeCharacterTest,Session121ActionSymmetryTest');p.add_argument('--skip-independent',action='store_true');p.add_argument('--timeout',type=int,default=1200);p.add_argument('--hash-workers',type=int,default=16);a=p.parse_args()
assert 1<=a.hash_workers<=32,'hash workers must be between 1 and 32'
w=pathlib.Path(__file__).resolve().parents[2];e=pathlib.Path(a.evidence).resolve();e.mkdir(parents=True,exist_ok=True);assert not (e/'receipt.json').exists(),'new evidence epoch required'
def source_files():return sorted(set([str(f.relative_to(w)) for f in (w/'groupimp/src').rglob('*.java')]+[str(f.relative_to(w)) for f in (w/'tools').rglob('*.py')]+['groupimp/pom.xml']))
files=source_files();launch_utc=datetime.datetime.now(datetime.timezone.utc).isoformat();clock=time.monotonic()
def file_hash(f):return hashlib.sha256((w/f).read_bytes()).hexdigest()
def hashes():
 with ThreadPoolExecutor(max_workers=a.hash_workers) as pool:return dict(zip(files,pool.map(file_hash,files)))
print('SOURCE_BYTE_PREFLIGHT',len(files),'files',a.hash_workers,'workers',flush=True)
h=hashes();preflight_seconds=time.monotonic()-clock;print('SOURCE_BYTE_PREFLIGHT_COMPLETE',preflight_seconds,flush=True);commands=[[sys.executable,str(w/'tools/session122/verify122.py'),'--evidence',str(e/'maven'),'--build',str(pathlib.Path(a.build).resolve()),'--m2',str(pathlib.Path(a.m2).resolve()),'--tests',a.tests,'--timeout',str(a.timeout),'--no-independent']]
if not a.skip_independent:commands.append([sys.executable,str(w/'tools/session123/independent123.py'),'--export',str(e/'maven/exports/S123_NATIVE_CHARACTERS.json'),'--receipt',str(e/'independent123.json')])
r={'status':'RUNNING','started_utc':launch_utc,'source_file_count':len(files),'hash_workers':a.hash_workers,'preflight_seconds':preflight_seconds,'head_at_launch':subprocess.check_output(['git','-C',str(w),'rev-parse','HEAD'],text=True).strip(),'source_sha256':h,'commands':commands,'runs':[],'scope':'Native finite representation mathematics; physical gauge/source/chirality not selected; full module/CI/Lean/Java8 runtime not claimed'}
def save():(e/'receipt.json').write_text(json.dumps(r,indent=2)+'\n')
save()
try:
 for i,c in enumerate(commands):
  log=e/(str(i)+'.log')
  with log.open('w') as f:rc=subprocess.run(c,stdout=f,stderr=subprocess.STDOUT,timeout=None if i==0 else 3600).returncode
  r['runs'].append({'index':i,'returncode':rc,'log_sha256':hashlib.sha256(log.read_bytes()).hexdigest()});save()
  if rc:break
 r['source_files_unchanged']=files==source_files();r['source_hashes_unchanged']=h==hashes();r['status']='PASS' if len(r['runs'])==len(commands) and all(z['returncode']==0 for z in r['runs']) and r['source_files_unchanged'] and r['source_hashes_unchanged'] else 'FAIL'
except BaseException as exc:r['status']='ERROR';r['error']=repr(exc);raise
finally:r['elapsed_seconds']=time.monotonic()-clock;r['finished_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();save();(e/'DONE').write_text(r['status']+'\n')
print(json.dumps({k:v for k,v in r.items() if k!='source_sha256'},indent=2));raise SystemExit(0 if r['status']=='PASS' else 1)
