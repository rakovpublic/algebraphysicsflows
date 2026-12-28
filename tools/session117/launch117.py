#!/usr/bin/env python3
"""S117 adaptation of existing S116 F0 runner: immutable K0, sole grouped K1.
No old cohort/checker invocation, no suite, no CI/push. Build output under /tmp.
"""
import argparse,pathlib,json,hashlib,datetime,time,subprocess,os,shutil,xml.etree.ElementTree as ET
p=argparse.ArgumentParser();p.add_argument('--epoch',choices=['K0','K1'],required=True);p.add_argument('--freeze',required=True);p.add_argument('--independent-only',action='store_true');a=p.parse_args()
base=pathlib.Path('docs/audit/session117');out=base/a.epoch
if out.exists():raise SystemExit('Immutable epoch already allocated; no restart/overwrite')
if a.epoch=='K1':
 old=json.loads((base/'K0/PAIR_COMPLETE.json').read_text())
 if old['java_exit']==0 and old['independent_exit']==0:raise SystemExit('No repair of a passing pair')
 if not (base/'GROUPED_REPAIR_K1.md').exists():raise SystemExit('One grouped repair record required')
 if a.independent_only and old['java_exit']!=0:raise SystemExit('Cannot skip failed Java')
elif a.independent_only:raise SystemExit('K0 must run the selected Java slice')
out.mkdir(parents=True);export=out/'exports';build=pathlib.Path('/tmp/s117-'+a.epoch);log=pathlib.Path('/tmp/s117-maven-'+a.epoch+'.log')
def now():return datetime.datetime.now(datetime.timezone.utc).isoformat()
def put(n,x):(out/n).write_text(json.dumps(x,indent=2)+'\n')
env=os.environ.copy();env['JAVA_HOME']='/tmp/ccdr-java-toolchain/jdk';env['PATH']=env['JAVA_HOME']+'/bin:/tmp/ccdr-java-toolchain/maven/bin:'+env.get('PATH','');env['PYTHONDONTWRITEBYTECODE']='1'
freeze_sha=hashlib.sha256(pathlib.Path(a.freeze).read_bytes()).hexdigest()
if not a.independent_only:
 cmd=['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-B','--no-transfer-progress','-f','groupimp/pom.xml','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory='+str(build),'-DargLine=-Xmx1800m','-Dtest=Session117SourceSelectionTest','-Ds117.exports='+str(export.resolve()),'test']
 r={'epoch':a.epoch,'command':cmd,'cwd':str(pathlib.Path.cwd()),'start':now(),'status':'RUNNING','freeze_sha256':freeze_sha};put('JAVA_RECEIPT.json',r);start=time.time();print('MAVEN_STARTED '+now(),flush=True)
 with log.open('w') as f:code=subprocess.run(cmd,stdout=f,stderr=subprocess.STDOUT,env=env).returncode
 text=log.read_text(errors='replace');r.update(status='PASS' if code==0 else 'FAIL',exit_code=code,end=now(),elapsed_seconds=time.time()-start,summary=[s for s in text.splitlines() if any(x in s for x in ['Tests run:','BUILD SUCCESS','BUILD FAILURE','Compiling ','[ERROR]'])],selected_methods=[])
 for fp in (build/'surefire-reports').glob('TEST-*Session117SourceSelectionTest.xml'):
  root=ET.parse(fp).getroot();r['selected_methods']=[{'method':t.attrib['name'],'seconds':t.attrib.get('time'),'failure':t.find('failure') is not None,'error':t.find('error') is not None,'skipped':t.find('skipped') is not None} for t in root.findall('testcase')]
 put('JAVA_RECEIPT.json',r)
 if code:shutil.copyfile(log,out/'JAVA_FAILURE.log')
else:
 code=0;export=base/'K0/exports';put('JAVA_NOT_RERUN.json',{'scope':'unchanged Java passed K0, independent-only sole repair','original_receipt':'../K0/JAVA_RECEIPT.json'})
icmd=['python3','tools/session117/independent117.py','--worktree','.', '--export',str(export/'S117_MAPS.json'),'--freeze',a.freeze,'--receipt',str(out/'INDEPENDENT_RECEIPT.json')]
r={'epoch':a.epoch,'command':icmd,'cwd':str(pathlib.Path.cwd()),'start':now(),'status':'RUNNING','freeze_sha256':freeze_sha};put('INDEPENDENT_LAUNCH.json',r);start=time.time();print('INDEPENDENT_STARTED '+now(),flush=True)
ilog=pathlib.Path('/tmp/s117-independent-'+a.epoch+'.log')
with ilog.open('w') as f:ic=subprocess.run(icmd,stdout=f,stderr=subprocess.STDOUT,env=env).returncode
r.update(status='PASS' if ic==0 else 'FAIL',exit_code=ic,end=now(),elapsed_seconds=time.time()-start);put('INDEPENDENT_LAUNCH.json',r)
if ic:shutil.copyfile(ilog,out/'INDEPENDENT_FAILURE.log')
put('PAIR_COMPLETE.json',{'epoch':a.epoch,'java_exit':code,'independent_exit':ic,'end':now(),'independent_only_repair':a.independent_only});print(json.dumps({'epoch':a.epoch,'java_exit':code,'independent_exit':ic}),flush=True)
