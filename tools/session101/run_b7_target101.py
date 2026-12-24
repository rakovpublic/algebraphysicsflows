#!/usr/bin/env python3
"""Only six targeted new/compatibility methods; no broad suite or regressions."""
from pathlib import Path
import argparse,os,shutil,signal,subprocess,traceback,xml.etree.ElementTree as ET
from capture_b5_exports101 import R,E,files,classes,digest,git,sha,J,put

def main():
 p=argparse.ArgumentParser();p.add_argument('--output-dir',required=True,type=Path);a=p.parse_args();T=Path('/tmp/s101v2-b7-target');T.mkdir(exist_ok=True);(T/'done').unlink(missing_ok=True);s={'status':'RUNNING','evidence_epoch':'B7','full_suite_deferred_to_session_end':True,'full_170_acceptance':False,'positive_native_verifier_implemented':False}
 def save():put(E/'V2_B7_TARGET_EXECUTION.json',s);put(a.output_dir/'B7_TARGET_EXECUTION_V2.json',s)
 try:
  assert(R/'groupimp/target').is_symlink()and(R/'groupimp/target').resolve()==Path('/tmp/s101v2-isolated/build');before=files();old=J(E/'V2_B6_SOURCE_INPUTS.json')['files'];changed={k for k,v in old.items()if before.get(k)!=v};extra=set(before)-set(old);assert changed=={'groupimp/src/main/java/mathematics/topology/FermionicRealizationTheory.java'}and extra=={'groupimp/src/test/java/mathematics/jordan/FermionicMissingInputContractTest.java'},(changed,extra);s.update(source_commit=git('rev-parse','HEAD'),production_tree=git('rev-parse','HEAD:groupimp/src/main'),test_tree=git('rev-parse','HEAD:groupimp/src/test'),source_digest=digest(before));put(E/'V2_B7_SOURCE_INPUTS.json',{'files':before,'source_commit':s['source_commit'],'production_tree':s['production_tree'],'test_tree':s['test_tree']})
  raw=R/'groupimp/target/session101-b7-fermionic';raw.mkdir(exist_ok=True)
  for name in('jgd-input.json','native-route.json'):(raw/name).unlink(missing_ok=True)
  reports=R/'groupimp/target/surefire-reports'
  for path in reports.glob('TEST-*.xml'):path.unlink()
  selector='FermionicMissingInputContractTest,FermionicCircleDomainTest#JGammaDiracAndLocalFermionDescentDoNotInventInputs,Session100CriticalDerivationTest#fermionicRealizationAndChiral';cmd=['bash',str(R/'tools/session101/maven101.sh'),'-B','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-DargLine=-Xmx1g','-DforkCount=1','-DreuseForks=false','-Dtest='+selector,'test'];s['command']=cmd;save()
  with(T/'maven.log').open('w')as log:
   child=subprocess.Popen(cmd,cwd=R/'groupimp',stdout=log,stderr=subprocess.STDOUT,start_new_session=True,env=dict(os.environ,JAVA_HOME='/tmp/ccdr-java-toolchain/jdk',MAVEN_OPTS='-Xmx768m'));s['active_child_pid']=child.pid;save()
   try:s['exit_code']=child.wait(timeout=1800)
   except subprocess.TimeoutExpired:os.killpg(child.pid,signal.SIGKILL);child.wait();s.update(exit_code=child.returncode,resource_limit_reached=True)
  s.pop('active_child_pid',None);s['log_sha256']=sha(T/'maven.log');s['suites']=[]
  for path in reports.glob('TEST-*.xml'):
   x=ET.parse(path).getroot();s['suites'].append({'name':x.get('name'),'methods':[t.get('name')for t in x.findall('testcase')],**{k:int(x.get(k,0))for k in('tests','failures','errors','skipped')},'problems':[{'method':t.get('name'),'kind':v.tag,'message':v.get('message'),'text':(v.text or'')[-2000:]}for t in x.findall('testcase')for v in t if v.tag in('failure','error')]})
  s['totals']={k:sum(x[k]for x in s['suites'])for k in('tests','failures','errors','skipped')};save();assert s['exit_code']==0 and s['totals']=={'tests':6,'failures':0,'errors':0,'skipped':0};assert before==files();compiled=classes();assert compiled;s['compiled_sha256']=digest(compiled);put(E/'V2_B7_COMPILED_INPUTS.json',{'compiled':compiled,'source_digest':digest(before)});s['raw_exports']={}
  for src in sorted(raw.glob('*.json')):
   dst=E/'V2_B7_RAW'/src.name;dst.parent.mkdir(exist_ok=True);shutil.copyfile(src,dst);s['raw_exports'][str(dst.relative_to(R))]={'sha256':sha(dst),'bytes':dst.stat().st_size}
  assert len(s['raw_exports'])==2;s['source_inputs_unchanged']=True;s['status']='PASS_SIX_TARGETED_METHODS_NOT_FULL_SUITE'
 except Exception:s.update(status='ERROR_OR_INCOMPLETE',error=traceback.format_exc());traceback.print_exc()
 finally:save();(T/'done').write_text(s['status']);print(s['status'],s.get('totals'),flush=True)
 return 0 if s['status']=='PASS_SIX_TARGETED_METHODS_NOT_FULL_SUITE'else 1
if __name__=='__main__':raise SystemExit(main())
