#!/usr/bin/env python3
"""One distinct NEW C1 Maven/independent pair, no automatic retry or K0 replay."""
import argparse,datetime,hashlib,json,os,pathlib,subprocess,sys,time,traceback
p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--epoch',required=True);args=p.parse_args();w=pathlib.Path(args.worktree).resolve();fp=pathlib.Path(args.freeze).resolve();epoch=pathlib.Path(args.epoch).resolve();epoch.mkdir(parents=True,exist_ok=True)
if (epoch/'PAIR_RECEIPT.json').exists():raise RuntimeError('Refuse any replay/overwrite of the C1 epoch')
f=json.loads(fp.read_text());build=pathlib.Path('/tmp/s120-C1K0-build');exports=epoch/'exports';exports.mkdir(exist_ok=True);env=dict(os.environ);env['JAVA_HOME']='/tmp/ccdr-java-toolchain/jdk';env['PATH']=env['JAVA_HOME']+'/bin:'+env['PATH'];env['MAVEN_OPTS']='-Xmx1000m'
commands=[['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory='+str(build),'-Dtest=Session120ContinuationTest','-Ds120.c1.exports='+str(exports),'-DargLine=-Xmx1800m','test'],[sys.executable,str(w/'tools/session120/independent120_c1.py'),'--worktree',str(w),'--freeze',str(fp),'--export',str(exports/'S120_C1_ACTIONS.json'),'--receipt',str(epoch/'INDEPENDENT_RECEIPT.json')]]
r={'schema':'S120C1K0_ONE_NEW_FOCUSED_PAIR','started_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'pid':os.getpid(),'as_used_sha256':hashlib.sha256(fp.read_bytes()).hexdigest(),'commands':commands,'launches':[],'predecessor_acceptance_called':False,'automatic_retry':False};clock=time.monotonic()
def save():(epoch/'PAIR_RECEIPT.json').write_text(json.dumps(r,indent=2)+'\n')
save()
try:
 if f['epoch']!='S120C1K0':raise RuntimeError('Wrong continuation freeze epoch')
 for name,h in f['files'].items():
  if hashlib.sha256((w/name).read_bytes()).hexdigest()!=h:raise RuntimeError('Frozen input changed: '+name)
 for name,h in f['authority_files'].items():
  if hashlib.sha256(pathlib.Path(name).read_bytes()).hexdigest()!=h:raise RuntimeError('Authority input changed: '+name)
 for name,h in f['preserved_K0_records'].items():
  if hashlib.sha256((w/name).read_bytes()).hexdigest()!=h:raise RuntimeError('Immutable K0 record changed: '+name)
 if build.exists():raise RuntimeError('Build directory exists; do not silently reuse or relaunch')
 r['precompile_freeze_check']='PASS';save()
 for index,(command,cwd,label) in enumerate(zip(commands,[w/'groupimp',pathlib.Path.cwd()],['JAVA','INDEPENDENT'])):
  if index and r['launches'][0]['returncode']!=0:r['independent_not_launched']='Java failure retained; no automatic retry';break
  launch={'label':label,'started_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'cwd':str(cwd),'command':command};r['launches'].append(launch);save()
  with (epoch/(label+'.log')).open('w') as log:
   child=subprocess.Popen(command,cwd=str(cwd),env=env,stdout=log,stderr=subprocess.STDOUT);launch['pid']=child.pid;save();launch['returncode']=child.wait()
  launch['ended_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();save()
 r['status']='PASS' if len(r['launches'])==2 and all(x['returncode']==0 for x in r['launches']) else 'FAIL'
except Exception as exc:r['status']='ADMINISTRATIVE_FAILURE';r['error']=repr(exc);traceback.print_exc()
r['elapsed_seconds']=time.monotonic()-clock;r['ended_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();save();(epoch/'DONE').write_text(r['status']+'\n');print(json.dumps(r,indent=2));raise SystemExit(0 if r['status']=='PASS' else 1)
