#!/usr/bin/env python3
"""Run the single final selected pair (or sole explicitly named repair).
No predecessor tests, CI, push, hidden retries or kill/restart logic.
"""
import os,sys,json,subprocess,time,datetime,pathlib,shutil,hashlib,argparse
p=argparse.ArgumentParser();p.add_argument('--epoch',choices=['C0','C1'],required=True);p.add_argument('--freeze',required=True);a=p.parse_args()
epoch=a.epoch;out=pathlib.Path('docs/audit/session116')/epoch;out.mkdir(exist_ok=True,parents=True)
export=out/'exports';build='/tmp/s116-maven-'+epoch;log=pathlib.Path('/tmp/s116-maven-'+epoch+'.log')
env=os.environ.copy();env['JAVA_HOME']='/tmp/ccdr-java-toolchain/jdk';env['PATH']=env['JAVA_HOME']+'/bin:/tmp/ccdr-java-toolchain/maven/bin:'+env.get('PATH','')
cmd=['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-B','--no-transfer-progress','-f','groupimp/pom.xml','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory='+build,'-DargLine=-Xmx1800m','-Dtest=Session116AdjointTest','-Ds116.exports='+str(export.resolve()),'test']
def now():return datetime.datetime.now(datetime.timezone.utc).isoformat()
java={'epoch':epoch,'kind':'selected Java','command':cmd,'cwd':str(pathlib.Path.cwd()),'start':now(),'freeze_sha256':hashlib.sha256(pathlib.Path(a.freeze).read_bytes()).hexdigest(),'status':'RUNNING','no_predecessor_test_cohorts':True}
(out/'JAVA_RECEIPT.json').write_text(json.dumps(java,indent=2)+'\n');start=time.time()
with log.open('w') as f:r=subprocess.run(cmd,env=env,stdout=f,stderr=subprocess.STDOUT)
text=log.read_text(errors='replace');java.update(status='PASS' if r.returncode==0 else 'FAIL',exit_code=r.returncode,end=now(),elapsed_seconds=time.time()-start,summary=[s for s in text.splitlines() if any(x in s for x in ['Tests run:','BUILD SUCCESS','BUILD FAILURE','Compiling ','Total time:','[ERROR]'])])
if r.returncode:java['failure_excerpt']=text.splitlines()[-120:];shutil.copyfile(log,out/'JAVA_FAILURE.log')
(out/'JAVA_RECEIPT.json').write_text(json.dumps(java,indent=2)+'\n')
icmd=['python3','tools/session116/independent116.py','--export',str(export/'S116_MAPS.json'),'--freeze',a.freeze,'--out',str(out/'INDEPENDENT_RECEIPT.json')]
launch={'epoch':epoch,'kind':'combined independent','command':icmd,'start':now(),'status':'RUNNING'};(out/'INDEPENDENT_LAUNCH.json').write_text(json.dumps(launch,indent=2)+'\n');st=time.time()
with pathlib.Path('/tmp/s116-independent-'+epoch+'.log').open('w') as f:ir=subprocess.run(icmd,stdout=f,stderr=subprocess.STDOUT)
launch.update(status='PASS' if ir.returncode==0 else 'FAIL',exit_code=ir.returncode,end=now(),elapsed_seconds=time.time()-st);(out/'INDEPENDENT_LAUNCH.json').write_text(json.dumps(launch,indent=2)+'\n')
(out/'PAIR_COMPLETE.json').write_text(json.dumps({'epoch':epoch,'Java_exit':r.returncode,'independent_exit':ir.returncode,'end':now()},indent=2)+'\n')
print(json.dumps({'epoch':epoch,'Java_exit':r.returncode,'independent_exit':ir.returncode}),flush=True)
