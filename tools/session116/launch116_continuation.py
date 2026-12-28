#!/usr/bin/env python3
"""Fresh extended-mandate D0 pair; at most sole grouped D1 repair.
No original C0/C1 rewrite, implicit retry, predecessor cohort, CI or push.
"""
import argparse,pathlib,json,hashlib,datetime,time,subprocess,os,shutil
p=argparse.ArgumentParser();p.add_argument('--epoch',choices=['D0','D1'],required=True);p.add_argument('--freeze',required=True);a=p.parse_args()
out=pathlib.Path('docs/audit/session116/continuation')/a.epoch;out.mkdir(parents=True,exist_ok=True);export=out/'exports';log=pathlib.Path('/tmp/s116-extension-maven-'+a.epoch+'.log')
def now():return datetime.datetime.now(datetime.timezone.utc).isoformat()
def put(n,x):(out/n).write_text(json.dumps(x,indent=2)+'\n')
env=os.environ.copy();env['JAVA_HOME']='/tmp/ccdr-java-toolchain/jdk';env['PATH']=env['JAVA_HOME']+'/bin:/tmp/ccdr-java-toolchain/maven/bin:'+env.get('PATH','')
cmd=['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-B','--no-transfer-progress','-f','groupimp/pom.xml','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory=/tmp/s116-extension-maven-'+a.epoch,'-DargLine=-Xmx1800m','-Dtest=Session116ContinuationTest','-Ds116c.exports='+str(export.resolve()),'test']
r={'epoch':a.epoch,'command':cmd,'cwd':str(pathlib.Path.cwd()),'start':now(),'status':'RUNNING','freeze_sha256':hashlib.sha256(pathlib.Path(a.freeze).read_bytes()).hexdigest()};put('JAVA_RECEIPT.json',r);start=time.time()
with log.open('w') as f:code=subprocess.run(cmd,stdout=f,stderr=subprocess.STDOUT,env=env).returncode
text=log.read_text(errors='replace');r.update(status='PASS' if code==0 else 'FAIL',exit_code=code,end=now(),elapsed_seconds=time.time()-start,summary=[s for s in text.splitlines() if any(x in s for x in ['Tests run:','BUILD SUCCESS','BUILD FAILURE','Compiling ','[ERROR]'])]);put('JAVA_RECEIPT.json',r)
if code:shutil.copyfile(log,out/'JAVA_FAILURE.log')
icmd=['python3','tools/session116/independent116_continuation.py','--export',str(export/'S116_CONTINUATION_MAPS.json'),'--freeze',a.freeze,'--out',str(out/'INDEPENDENT_RECEIPT.json')];r={'epoch':a.epoch,'command':icmd,'start':now(),'status':'RUNNING'};put('INDEPENDENT_LAUNCH.json',r);start=time.time()
with pathlib.Path('/tmp/s116-extension-independent-'+a.epoch+'.log').open('w') as f:ic=subprocess.run(icmd,stdout=f,stderr=subprocess.STDOUT).returncode
r.update(status='PASS' if ic==0 else 'FAIL',exit_code=ic,end=now(),elapsed_seconds=time.time()-start);put('INDEPENDENT_LAUNCH.json',r);put('PAIR_COMPLETE.json',{'epoch':a.epoch,'java_exit':code,'independent_exit':ic,'end':now()});print(json.dumps({'epoch':a.epoch,'java_exit':code,'independent_exit':ic}),flush=True)
