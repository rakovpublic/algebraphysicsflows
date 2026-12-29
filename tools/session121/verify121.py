#!/usr/bin/env python3
"""Reproducible focused Maven + independent verification; never javac.
Build/cache/evidence locations are caller supplied. Refuses an occupied epoch.
No original receipt is reused as a test result. Failure logs are retained.
"""
import argparse,datetime,hashlib,json,os,pathlib,subprocess,sys,time
p=argparse.ArgumentParser();p.add_argument('--evidence',required=True);p.add_argument('--build',required=True);p.add_argument('--maven',default='mvn');p.add_argument('--m2');p.add_argument('--tests',default='Session121ActionSymmetryTest');a=p.parse_args()
w=pathlib.Path(__file__).resolve().parents[2];e=pathlib.Path(a.evidence).resolve();build=pathlib.Path(a.build).resolve();e.mkdir(parents=True,exist_ok=True)
if (e/'receipt.json').exists():raise RuntimeError('Choose a new evidence epoch; do not overwrite a failed acceptance')
exports=e/'exports';exports.mkdir(exist_ok=True)
inputs=['groupimp/src/main/java/mathematics/jordan/Session121ActionSymmetry.java','groupimp/src/main/java/mathematics/jordan/Session121GradedAnomalies.java','groupimp/src/main/java/algebra/concrete/CCDRSession120Operations.java','groupimp/src/main/java/mathematics/jordan/Session107TypedGraph.java','groupimp/src/test/java/mathematics/jordan/Session121ActionSymmetryTest.java','groupimp/src/test/java/mathematics/jordan/Session113GraphAssertions.java','groupimp/pom.xml','tools/session121/independent121.py','tools/session121/verify121.py','tools/session120/independent120_c1.py']
hashes={f:hashlib.sha256((w/f).read_bytes()).hexdigest() for f in inputs}
export_properties=['s109.exports','s110.exports','s111.exports','s112.exports','s113.exports','s114.exports','s114c.exports','s115.exports','s115c.exports','s115d.exports','s116.exports','s116c.exports','s116e.exports','s117.exports','s117c1.exports','s118.exports','s118c1.exports','s119.exports','s119.c1.exports','s119.c2.exports','s120.exports','s120.c1.exports','s121.exports']
cmd=[a.maven,'-o']+(['-Dmaven.repo.local='+str(pathlib.Path(a.m2).resolve())] if a.m2 else [])+['-Ds101.build.directory='+str(build),'-Dtest='+a.tests]+['-D'+key+'='+str(exports) for key in export_properties]+['-DargLine=-Xmx1800m','test']
commands=[cmd,[sys.executable,str(w/'tools/session121/independent121.py'),'--export',str(exports/'S121_ACTION_SYMMETRIES.json'),'--receipt',str(e/'independent.json')]]
r={'status':'RUNNING','started_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'worktree':str(w),'head_at_launch':subprocess.check_output(['git','rev-parse','HEAD'],cwd=w,text=True).strip(),'inputs':hashes,'commands':commands,'runs':[]};clock=time.monotonic()
def save():(e/'receipt.json').write_text(json.dumps(r,indent=2)+'\n')
save()
try:
 for i,cmd in enumerate(commands):
  with (e/('maven.log' if i==0 else 'independent.log')).open('w') as log:rc=subprocess.call(cmd,cwd=w/'groupimp' if i==0 else w,stdout=log,stderr=subprocess.STDOUT)
  r['runs'].append({'command_index':i,'returncode':rc});save()
  if rc:break
 r['input_hashes_unchanged']=all(hashlib.sha256((w/f).read_bytes()).hexdigest()==h for f,h in hashes.items())
 r['status']='PASS' if len(r['runs'])==2 and all(x['returncode']==0 for x in r['runs']) and r['input_hashes_unchanged'] else 'FAIL'
except BaseException as ex:r['status']='ERROR';r['error']=repr(ex);raise
finally:
 r['elapsed_seconds']=time.monotonic()-clock;r['finished_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();save();(e/'DONE').write_text(r['status']+'\n')
print(json.dumps(r,indent=2));raise SystemExit(0 if r['status']=='PASS' else 1)
