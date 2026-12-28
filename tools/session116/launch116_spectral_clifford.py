#!/usr/bin/env python3
"""One new extended-mandate E0 pair, at most one grouped E1 repair.
No previous epoch replacement, predecessor tests, CI, push or implicit retry.
"""
import argparse,pathlib,json,hashlib,datetime,time,subprocess,os,shutil
p=argparse.ArgumentParser();p.add_argument('--epoch',choices=['E0','E1'],required=True);p.add_argument('--freeze',required=True);a=p.parse_args();base=pathlib.Path('docs/audit/session116/continuation2');out=base/a.epoch
if (out/'JAVA_RECEIPT.json').exists():raise SystemExit('Immutable epoch already started; no retry')
if a.epoch=='E1':
 old=json.loads((base/'E0/PAIR_COMPLETE.json').read_text())
 if old['java_exit']==0 and old['independent_exit']==0:raise SystemExit('No repair of a passing epoch')
 if not (base/'GROUPED_REPAIR_E1.md').exists():raise SystemExit('Grouped repair record required')
out.mkdir(parents=True,exist_ok=True);export=out/'exports';log=pathlib.Path('/tmp/s116-spectral-maven-'+a.epoch+'.log')
def now():return datetime.datetime.now(datetime.timezone.utc).isoformat()
def put(n,x):(out/n).write_text(json.dumps(x,indent=2)+'\n')
env=os.environ.copy();env['JAVA_HOME']='/tmp/ccdr-java-toolchain/jdk';env['PATH']=env['JAVA_HOME']+'/bin:/tmp/ccdr-java-toolchain/maven/bin:'+env.get('PATH','');env['PYTHONDONTWRITEBYTECODE']='1'
cmd=['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-B','--no-transfer-progress','-f','groupimp/pom.xml','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory=/tmp/s116-spectral-'+a.epoch,'-DargLine=-Xmx1800m','-Dtest=Session116SpectralCliffordTest','-Ds116e.exports='+str(export.resolve()),'test']
r={'epoch':a.epoch,'command':cmd,'cwd':str(pathlib.Path.cwd()),'start':now(),'status':'RUNNING','freeze_sha256':hashlib.sha256(pathlib.Path(a.freeze).read_bytes()).hexdigest()};put('JAVA_RECEIPT.json',r);start=time.time()
with log.open('w') as f:code=subprocess.run(cmd,stdout=f,stderr=subprocess.STDOUT,env=env).returncode
text=log.read_text(errors='replace');r.update(status='PASS' if code==0 else 'FAIL',exit_code=code,end=now(),elapsed_seconds=time.time()-start,summary=[s for s in text.splitlines() if any(x in s for x in ['Tests run:','BUILD SUCCESS','BUILD FAILURE','Compiling ','[ERROR]'])]);put('JAVA_RECEIPT.json',r)
if code:shutil.copyfile(log,out/'JAVA_FAILURE.log')
icmd=['python3','tools/session116/independent116_spectral_clifford.py','--export',str(export/'S116_SPECTRAL_CLIFFORD_MAPS.json'),'--freeze',a.freeze,'--out',str(out/'INDEPENDENT_RECEIPT.json')];r={'epoch':a.epoch,'command':icmd,'start':now(),'status':'RUNNING'};put('INDEPENDENT_LAUNCH.json',r);start=time.time()
with pathlib.Path('/tmp/s116-spectral-independent-'+a.epoch+'.log').open('w') as f:ic=subprocess.run(icmd,stdout=f,stderr=subprocess.STDOUT,env=env).returncode
r.update(status='PASS' if ic==0 else 'FAIL',exit_code=ic,end=now(),elapsed_seconds=time.time()-start);put('INDEPENDENT_LAUNCH.json',r);put('PAIR_COMPLETE.json',{'epoch':a.epoch,'java_exit':code,'independent_exit':ic,'end':now()});print(json.dumps({'epoch':a.epoch,'java_exit':code,'independent_exit':ic}),flush=True)
