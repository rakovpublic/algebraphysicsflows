#!/usr/bin/env python3
"""One persistent focused continuation pair. Frozen before execution.
No automatic retry, production mutation, predecessor cohort or full suite.
"""
import pathlib,subprocess,os,json,datetime,time,hashlib,traceback,xml.etree.ElementTree as ET
w=pathlib.Path(__file__).resolve().parents[5];out=pathlib.Path(__file__).resolve().parent;d=out.parent;freeze=d/'AS_USED_S118_C1_K1.json';now=lambda:datetime.datetime.now(datetime.timezone.utc).isoformat();write=lambda p,x:p.write_text(json.dumps(x,indent=2)+'\n');h=lambda p:hashlib.sha256(p.read_bytes()).hexdigest()
with (out/'LAUNCH_GUARD').open('x') as f:f.write(now()+'\n')
env=os.environ.copy();env['JAVA_HOME']='/tmp/ccdr-java-toolchain/jdk';env['PATH']=env['JAVA_HOME']+'/bin:'+env['PATH'];env['MAVEN_OPTS']='-Xmx1000m';env['PYTHONDONTWRITEBYTECODE']='1';export=out/'exports';export.mkdir(exist_ok=True)
head=subprocess.check_output(['git','-c','maintenance.auto=false','-c','gc.auto=0','-C',str(w),'rev-parse','HEAD'],text=True).strip();tree=subprocess.check_output(['git','-C',str(w),'rev-parse','HEAD^{tree}'],text=True).strip();base={'epoch':'S118_C1_K1','freeze_commit':head,'freeze_tree':tree,'freeze_sha256':h(freeze),'environment':{k:env[k] for k in ['JAVA_HOME','MAVEN_OPTS','PYTHONDONTWRITEBYTECODE']}};start=time.monotonic();gate={**base,'start_utc':now()}
try:
 cmd=['/tmp/ccdr-java-toolchain/maven/bin/mvn','-o','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Ds101.build.directory=/tmp/s118-C1-K1','-Dtest=Session118GeneratedSourceTest','-Ds118c1.exports='+str(export),'-DargLine=-Xmx1800m','test'];launch={**base,'cwd':str(w/'groupimp'),'command':cmd,'start_utc':now(),'scope':'New three-method shared-owner C1 class only; inherited parent constructor checks disclosed separately. Compilation of other source files is not their test execution.'};write(out/'JAVA_LAUNCH.json',launch);t=time.monotonic()
 with (out/'JAVA.log').open('wb') as log:p=subprocess.run(cmd,cwd=w/'groupimp',env=env,stdout=log,stderr=subprocess.STDOUT)
 java={**launch,'exit_code':p.returncode,'end_utc':now(),'elapsed_seconds':time.monotonic()-t};report=pathlib.Path('/tmp/s118-C1-K1/surefire-reports/TEST-mathematics.jordan.Session118GeneratedSourceTest.xml')
 if report.exists():
  root=ET.parse(report).getroot();java['new_JUnit_results']={k:root.attrib.get(k) for k in ['tests','failures','errors','skipped','time']}
 write(out/'JAVA_RECEIPT.json',java)
 cmd=['python3',str(w/'tools/session118/independent118_c1.py'),'--worktree',str(w),'--freeze',str(freeze),'--export',str(export/'S118_C1_MAPS.json'),'--receipt',str(out/'INDEPENDENT_RECEIPT.json')];launch={**base,'cwd':str(w),'command':cmd,'start_utc':now(),'scope':'One combined new-equation reconstruction; arithmetic and native-form definitions imported, no predecessor run/main.'};write(out/'INDEPENDENT_LAUNCH.json',launch);t=time.monotonic()
 with (out/'INDEPENDENT.log').open('wb') as log:p=subprocess.run(cmd,cwd=w,env=env,stdout=log,stderr=subprocess.STDOUT)
 independent={**launch,'exit_code':p.returncode,'end_utc':now(),'elapsed_seconds':time.monotonic()-t};write(out/'INDEPENDENT_PROCESS_RECEIPT.json',independent);gate.update({'Java_exit':java['exit_code'],'independent_exit':independent['exit_code'],'status':'PASS' if java['exit_code']==0 and independent['exit_code']==0 else 'FAIL'})
except BaseException:gate.update({'status':'LAUNCHER_FAILURE','exception':traceback.format_exc()})
gate.update({'end_utc':now(),'elapsed_seconds':time.monotonic()-start,'automatic_retries':0});write(out/'GATE_RECEIPT.json',gate);print(json.dumps(gate,indent=2),flush=True)
