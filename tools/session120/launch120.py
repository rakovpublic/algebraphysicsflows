#!/usr/bin/env python3
"""One selected Maven + one independent invocation. No silent retry/old suite."""
import argparse,datetime,hashlib,json,os,pathlib,subprocess,sys,time,traceback
p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--epoch',required=True);a=p.parse_args();w=pathlib.Path(a.worktree).resolve();fpath=pathlib.Path(a.freeze).resolve();epoch=pathlib.Path(a.epoch);epoch.mkdir(parents=True,exist_ok=True)
if (epoch/'PAIR_RECEIPT.json').exists():raise RuntimeError('Refuse to overwrite/replay any existing S120 epoch')
f=json.loads(fpath.read_text());env=dict(os.environ);env['JAVA_HOME']='/tmp/ccdr-java-toolchain/jdk';env['PATH']=env['JAVA_HOME']+'/bin:'+env['PATH'];env['MAVEN_OPTS']='-Xmx1000m';build='/tmp/s120-K0-build';exports=epoch/'exports';exports.mkdir(exist_ok=True)
commands=[['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory='+build,'-Dtest=Session120SourceFermionActionTest','-Ds120.exports='+str(exports.resolve()),'-DargLine=-Xmx1800m','test'],[sys.executable,str(w/'tools/session120/independent120.py'),'--worktree',str(w),'--freeze',str(fpath),'--export',str((exports/'S120_ACTIONS.json').resolve()),'--receipt',str((epoch/'INDEPENDENT_RECEIPT.json').resolve())]]
r={'schema':'S120K0_ONE_NEW_FOCUSED_PAIR','started_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'pid':os.getpid(),'as_used_sha256':hashlib.sha256(fpath.read_bytes()).hexdigest(),'commands':commands,'launches':[],'predecessor_acceptance_called':False,'automatic_retry':False};clock=time.monotonic()
def save():(epoch/'PAIR_RECEIPT.json').write_text(json.dumps(r,indent=2)+'\n')
save()
try:
 if f['epoch']!='S120K0':raise RuntimeError('Wrong freeze epoch')
 for name,h in f['files'].items():
  if hashlib.sha256((w/name).read_bytes()).hexdigest()!=h:raise RuntimeError('Frozen input changed: '+name)
 for name,h in f['authority_files'].items():
  if hashlib.sha256(pathlib.Path(name).read_bytes()).hexdigest()!=h:raise RuntimeError('Frozen authority changed: '+name)
 if pathlib.Path(build).exists():raise RuntimeError('Build directory exists; no silent reuse or relaunch')
 r['precompile_freeze_check']='PASS';save()
 for i,(cmd,cwd,label) in enumerate(zip(commands,[w/'groupimp',pathlib.Path.cwd()],['JAVA','INDEPENDENT'])):
  if i and r['launches'][0]['returncode']!=0:r['independent_not_launched']='Java failure retained; require explicit affected-only repair decision';break
  launch={'label':label,'started_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'cwd':str(cwd),'command':cmd};r['launches'].append(launch);save()
  with (epoch/(label+'.log')).open('w') as log:
   child=subprocess.Popen(cmd,cwd=str(cwd),env=env,stdout=log,stderr=subprocess.STDOUT);launch['pid']=child.pid;save();launch['returncode']=child.wait()
  launch['ended_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();save()
 r['status']='PASS' if len(r['launches'])==2 and all(x['returncode']==0 for x in r['launches']) else 'FAIL'
except Exception as e:r['status']='ADMINISTRATIVE_FAILURE';r['error']=repr(e);traceback.print_exc()
r['elapsed_seconds']=time.monotonic()-clock;r['ended_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();save();(epoch/'DONE').write_text(r['status']+'\n');print(json.dumps(r,indent=2));raise SystemExit(0 if r['status']=='PASS' else 1)
