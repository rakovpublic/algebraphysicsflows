#!/usr/bin/env python3
"""One NEW continuation affected pair; no automatic retry or old cohort."""
import argparse,datetime,hashlib,json,os,pathlib,subprocess,sys,time,traceback
p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--epoch',required=True);a=p.parse_args();w=pathlib.Path(a.worktree).resolve();epoch=pathlib.Path(a.epoch).resolve();epoch.mkdir(parents=True,exist_ok=True)
if (epoch/'PAIR_RECEIPT.json').exists():raise RuntimeError('Refuse to overwrite or rerun an existing continuation epoch')
freeze=pathlib.Path(a.freeze).resolve();env=dict(os.environ);env['JAVA_HOME']='/tmp/ccdr-java-toolchain/jdk';env['PATH']=env['JAVA_HOME']+'/bin:'+env['PATH'];env['MAVEN_OPTS']='-Xmx1000m';build='/tmp/s119-C1K0-build';exports=epoch/'exports';exports.mkdir(exist_ok=True)
commands=[['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory='+build,'-Dtest=Session119VariationalDescentTest','-Ds119.c1.exports='+str(exports),'-DargLine=-Xmx1800m','test'],[sys.executable,str(w/'tools/session119/independent119_c1.py'),'--worktree',str(w),'--freeze',str(freeze),'--export',str(exports/'S119_C1_ACTIONS.json'),'--receipt',str(epoch/'INDEPENDENT_RECEIPT.json')]]
receipt={'schema':'S119C1K0_ONE_AFFECTED_CONTINUATION_PAIR','started_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'pid':os.getpid(),'as_used_sha256':hashlib.sha256(freeze.read_bytes()).hexdigest(),'commands':commands,'launches':[],'original_S119K0_rerun':False,'no_predecessor_run_or_main':True,'automatic_retry':False};clock=time.monotonic()
def save():(epoch/'PAIR_RECEIPT.json').write_text(json.dumps(receipt,indent=2)+'\n')
save()
try:
 for i,(cmd,cwd,label) in enumerate(zip(commands,[w/'groupimp',pathlib.Path.cwd()],['JAVA','INDEPENDENT'])):
  if i==1 and receipt['launches'][0]['returncode']!=0:receipt['independent_not_launched']='Java failed; no valid export; preserve failure before any authorized grouped correction';break
  launch={'label':label,'started_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'cwd':str(cwd),'command':cmd};receipt['launches'].append(launch);save()
  with (epoch/(label+'.log')).open('w') as log:
   child=subprocess.Popen(cmd,cwd=str(cwd),env=env,stdout=log,stderr=subprocess.STDOUT);launch['pid']=child.pid;save();launch['returncode']=child.wait()
  launch['ended_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();save()
 receipt['status']='PASS' if len(receipt['launches'])==2 and all(x['returncode']==0 for x in receipt['launches']) else 'FAIL'
except Exception as e:receipt['status']='ADMINISTRATIVE_FAILURE';receipt['error']=repr(e);traceback.print_exc()
receipt['ended_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();receipt['elapsed_seconds']=time.monotonic()-clock;save();(epoch/'DONE').write_text(receipt['status']+'\n');print(json.dumps(receipt,indent=2));sys.exit(0 if receipt['status']=='PASS' else 1)
