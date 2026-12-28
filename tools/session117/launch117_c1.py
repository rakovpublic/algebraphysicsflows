#!/usr/bin/env python3
"""Fresh continuation pair; existing runner convention, immutable L0/L1 only."""
import pathlib,os,sys,json,hashlib,datetime,time,subprocess,shutil,argparse,xml.etree.ElementTree as ET
p=argparse.ArgumentParser();p.add_argument('--epoch',choices=['L0','L1'],required=True);p.add_argument('--freeze',required=True);p.add_argument('--independent-only',action='store_true');a=p.parse_args();base=pathlib.Path('docs/audit/session117/continuation1');out=base/a.epoch
if out.exists():raise SystemExit('Immutable epoch exists; do not restart or overwrite')
if a.epoch=='L1':
 old=json.loads((base/'L0/PAIR_COMPLETE.json').read_text())
 if old['java_exit']==0 and old['independent_exit']==0:raise SystemExit('No repair of passing pair')
 if not (base/'GROUPED_REPAIR_L1.md').exists():raise SystemExit('One grouped repair record required')
 if a.independent_only and old['java_exit']!=0:raise SystemExit('Cannot skip failed Java')
elif a.independent_only:raise SystemExit('L0 must execute new Java slice')
out.mkdir();export=out/'exports';build=pathlib.Path('/tmp/s117c1-'+a.epoch);env=os.environ.copy();env['JAVA_HOME']='/tmp/ccdr-java-toolchain/jdk';env['PATH']=env['JAVA_HOME']+'/bin:/tmp/ccdr-java-toolchain/maven/bin:'+env.get('PATH','');env['PYTHONDONTWRITEBYTECODE']='1'
def now():return datetime.datetime.now(datetime.timezone.utc).isoformat()
def put(n,r):(out/n).write_text(json.dumps(r,indent=2)+'\n')
fh=hashlib.sha256(pathlib.Path(a.freeze).read_bytes()).hexdigest()
if not a.independent_only:
 cmd=['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-B','--no-transfer-progress','-f','groupimp/pom.xml','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory='+str(build),'-DargLine=-Xmx1800m','-Dtest=Session117FoldDescentTest','-Ds117c1.exports='+str(export.resolve()),'test'];log=pathlib.Path('/tmp/s117c1-maven-'+a.epoch+'.log');r={'command':cmd,'start':now(),'status':'RUNNING','freeze_sha256':fh};put('JAVA_RECEIPT.json',r);start=time.time();print('MAVEN_STARTED '+now(),flush=True)
 with log.open('w') as f:code=subprocess.run(cmd,stdout=f,stderr=subprocess.STDOUT,env=env).returncode
 text=log.read_text(errors='replace');r.update(end=now(),elapsed_seconds=time.time()-start,exit_code=code,status='PASS' if code==0 else 'FAIL',summary=[s for s in text.splitlines() if any(t in s for t in ['Tests run:','Compiling ','BUILD SUCCESS','BUILD FAILURE','[ERROR]'])],selected_methods=[])
 for fp in (build/'surefire-reports').glob('TEST-*Session117FoldDescentTest.xml'):
  r['selected_methods']=[{'method':t.attrib['name'],'seconds':t.attrib.get('time'),'failure':t.find('failure') is not None,'error':t.find('error') is not None,'skipped':t.find('skipped') is not None} for t in ET.parse(fp).getroot().findall('testcase')]
 put('JAVA_RECEIPT.json',r)
 if code:shutil.copyfile(log,out/'JAVA_FAILURE.log')
else:code=0;export=base/'L0/exports';put('JAVA_NOT_RERUN.json',{'source':'../L0/JAVA_RECEIPT.json','scope':'unchanged passed Java, sole verifier-only repair'})
cmd=['python3','tools/session117/independent117_c1.py','--worktree','.','--freeze',a.freeze,'--export',str(export/'S117_C1_MAPS.json'),'--receipt',str(out/'INDEPENDENT_RECEIPT.json')];r={'command':cmd,'start':now(),'status':'RUNNING','freeze_sha256':fh};put('INDEPENDENT_LAUNCH.json',r);start=time.time();print('INDEPENDENT_STARTED '+now(),flush=True);log=pathlib.Path('/tmp/s117c1-independent-'+a.epoch+'.log')
with log.open('w') as f:ic=subprocess.run(cmd,stdout=f,stderr=subprocess.STDOUT,env=env).returncode
r.update(end=now(),elapsed_seconds=time.time()-start,exit_code=ic,status='PASS' if ic==0 else 'FAIL');put('INDEPENDENT_LAUNCH.json',r)
if ic:shutil.copyfile(log,out/'INDEPENDENT_FAILURE.log')
put('PAIR_COMPLETE.json',{'epoch':a.epoch,'end':now(),'java_exit':code,'independent_exit':ic,'independent_only':a.independent_only});print(json.dumps({'epoch':a.epoch,'java_exit':code,'independent_exit':ic}),flush=True)
