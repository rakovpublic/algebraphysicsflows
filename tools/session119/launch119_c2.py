#!/usr/bin/env python3
"""One distinct C2 affected pair. No automatic retry or predecessor acceptance."""
import argparse,datetime,hashlib,json,os,pathlib,subprocess,sys,time,traceback
p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--epoch',required=True);a=p.parse_args();w=pathlib.Path(a.worktree).resolve();epoch=pathlib.Path(a.epoch).resolve();epoch.mkdir(parents=True,exist_ok=True)
if (epoch/'PAIR_RECEIPT.json').exists():raise RuntimeError('Refuse to overwrite/replay an existing C2 epoch')
freeze=pathlib.Path(a.freeze).resolve();f=json.loads(freeze.read_text());env=dict(os.environ);env['JAVA_HOME']='/tmp/ccdr-java-toolchain/jdk';env['PATH']=env['JAVA_HOME']+'/bin:'+env['PATH'];env['MAVEN_OPTS']='-Xmx1000m';build='/tmp/s119-C2K0-build';exports=epoch/'exports';exports.mkdir(exist_ok=True)
commands=[['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory='+build,'-Dtest=Session119SourceFoldJetsTest','-Ds119.c2.exports='+str(exports),'-DargLine=-Xmx1800m','test'],[sys.executable,str(w/'tools/session119/independent119_c2.py'),'--worktree',str(w),'--freeze',str(freeze),'--export',str(exports/'S119_C2_JETS.json'),'--receipt',str(epoch/'INDEPENDENT_RECEIPT.json')]]
r={'schema':'S119C2K0_ONE_NEW_AFFECTED_PAIR','started_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'pid':os.getpid(),'as_used_sha256':hashlib.sha256(freeze.read_bytes()).hexdigest(),'commands':commands,'launches':[],'original_S119K0_rerun':False,'accepted_S119C1K0_rerun':False,'predecessor_acceptance_called':False,'automatic_retry':False};clock=time.monotonic()
def save():(epoch/'PAIR_RECEIPT.json').write_text(json.dumps(r,indent=2)+'\n')
save()
try:
 if f['epoch']!='S119C2K0':raise RuntimeError('Wrong distinct source epoch')
 for name,h in f['files'].items():
  if hashlib.sha256((w/name).read_bytes()).hexdigest()!=h:raise RuntimeError('Frozen input changed before production compilation: '+name)
 for group in ['authority_files','supplemental_read_inputs','toolchain_files']:
  for name,h in f.get(group,{}).items():
   if hashlib.sha256(pathlib.Path(name).read_bytes()).hexdigest()!=h:raise RuntimeError('Frozen external input changed: '+name)
 if pathlib.Path(build).exists():raise RuntimeError('C2 build directory already exists; no silent reuse or relaunch')
 r['precompile_freeze_check']='PASS';save()
 for i,(cmd,cwd,label) in enumerate(zip(commands,[w/'groupimp',pathlib.Path.cwd()],['JAVA','INDEPENDENT'])):
  if i==1 and r['launches'][0]['returncode']!=0:r['independent_not_launched']='New Java failed; preserve failure and require a separately justified frozen correction';break
  launch={'label':label,'started_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'cwd':str(cwd),'command':cmd};r['launches'].append(launch);save()
  with (epoch/(label+'.log')).open('w') as log:
   child=subprocess.Popen(cmd,cwd=str(cwd),env=env,stdout=log,stderr=subprocess.STDOUT);launch['pid']=child.pid;save();launch['returncode']=child.wait()
  launch['ended_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();save()
 r['status']='PASS' if len(r['launches'])==2 and all(x['returncode']==0 for x in r['launches']) else 'FAIL'
except Exception as e:r['status']='ADMINISTRATIVE_FAILURE';r['error']=repr(e);traceback.print_exc()
r['elapsed_seconds']=time.monotonic()-clock;r['ended_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();save();(epoch/'DONE').write_text(r['status']+'\n');print(json.dumps(r,indent=2));raise SystemExit(0 if r['status']=='PASS' else 1)
