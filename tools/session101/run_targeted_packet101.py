#!/usr/bin/env python3
"""Packet-specific diagnostics inside an explicitly confirmed final verification gate only."""
from pathlib import Path
import argparse,fcntl,os,shutil,signal,subprocess,time,traceback,xml.etree.ElementTree as ET
from capture_b5_exports101 import R,E,J,put,files,classes,digest,git,sha

def main():
 p=argparse.ArgumentParser();p.add_argument('--packet',choices=['B8'],required=True);p.add_argument('--output-dir',required=True,type=Path);p.add_argument('--final-gate',action='store_true');a=p.parse_args()
 if not a.final_gate:p.error('TESTS_DEFERRED_TO_FINAL_GATE: compilation and targeted tests require explicit --final-gate')
 epoch=a.packet;prefix='V2_'+epoch+'_';T=Path('/tmp/s101v2-'+epoch.lower()+'-target');T.mkdir(exist_ok=True);(T/'done').unlink(missing_ok=True);attempts=E/(prefix+'TARGET_ATTEMPTS');attempts.mkdir(exist_ok=True);number=1+max([int(p.stem)for p in attempts.glob('*.json')]+[0]);A=T/('attempt-%04d'%number);A.mkdir(exist_ok=False);started=time.monotonic();s={'status':'RUNNING','evidence_epoch':epoch,'attempt':number,'full_suite_deferred_to_session_end':True,'full_170_acceptance':False,'native_positive_verifier_implemented':False,'controller_sha256':sha(__file__)};child=None;interrupted=[]
 def save():
  put(E/(prefix+'TARGET_EXECUTION.json'),s);put(attempts/('%04d.json'%number),s);put(a.output_dir/(epoch+'_TARGET_EXECUTION_V2.json'),s)
 def stop(signum,frame):
  interrupted.append(signum)
  if child is not None and child.poll()is None:os.killpg(child.pid,signal.SIGTERM)
 signal.signal(signal.SIGTERM,stop);signal.signal(signal.SIGINT,stop)
 try:
  lock=Path('/tmp/s101v2-targeted-packet.lock').open('w');fcntl.flock(lock,fcntl.LOCK_EX|fcntl.LOCK_NB)
  assert(R/'groupimp/target').is_symlink()and(R/'groupimp/target').resolve()==Path('/tmp/s101v2-isolated/build')
  before=files();old=J(E/'V2_B7_SOURCE_INPUTS.json')['files'];changed={k for k,v in old.items()if before.get(k)!=v};extra=set(before)-set(old);assert changed=={'groupimp/src/main/java/algebra/concrete/ComplexOperatorAlgebra.java','groupimp/src/test/java/mathematics/ContinuationNativeTestSupport.java','groupimp/src/test/resources/mathematics/concrete-catalog.tsv'}and extra=={'groupimp/src/main/java/mathematics/topology/FiniteSpectralTripleCertificate.java','groupimp/src/test/java/mathematics/jordan/SuppliedFiniteSpectralCertificateTest.java'},(changed,extra)
  s.update(source_commit=git('rev-parse','HEAD'),production_tree=git('rev-parse','HEAD:groupimp/src/main'),test_tree=git('rev-parse','HEAD:groupimp/src/test'),source_digest=digest(before));put(E/(prefix+'SOURCE_INPUTS.json'),{'files':before,'source_commit':s['source_commit'],'production_tree':s['production_tree'],'test_tree':s['test_tree']})
  raw=R/'groupimp/target/session101-b8-spectral';raw.mkdir(exist_ok=True)
  for path in list(raw.glob('*.json'))+list(raw.glob('*.tsv')):path.unlink()
  reports=R/'groupimp/target/surefire-reports'
  for path in reports.glob('TEST-*.xml'):path.unlink()
  selector='SuppliedFiniteSpectralCertificateTest,ContinuationComplexSpectralExactTest#allEvenKoSignsUseActualAntiunitaryConjugationAndValidateGradings+realStructureOrderZeroUsesTheOppositeStarAlgebraNotJustOriginalGenerators';cmd=['bash',str(R/'tools/session101/maven101.sh'),'-B','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-DargLine=-Xmx1g','-DforkCount=1','-DreuseForks=false','-Dtest='+selector,'test'];s['command']=cmd;save()
  with(A/'maven.log').open('w')as log:
   if interrupted:raise InterruptedError('User stopped before Maven')
   child=subprocess.Popen(cmd,cwd=R/'groupimp',stdout=log,stderr=subprocess.STDOUT,start_new_session=True,env=dict(os.environ,JAVA_HOME='/tmp/ccdr-java-toolchain/jdk',MAVEN_OPTS='-Xmx768m'));s['active_child_pid']=child.pid;save()
   try:s['exit_code']=child.wait(timeout=1800)
   except subprocess.TimeoutExpired:os.killpg(child.pid,signal.SIGKILL);child.wait();s.update(exit_code=child.returncode,resource_limit_reached=True)
  s.pop('active_child_pid',None);s['log_sha256']=sha(A/'maven.log');s['suites']=[]
  for path in reports.glob('TEST-*.xml'):
   x=ET.parse(path).getroot();s['suites'].append({'name':x.get('name'),'methods':[t.get('name')for t in x.findall('testcase')],**{k:int(x.get(k,0))for k in('tests','failures','errors','skipped')},'problems':[{'method':t.get('name'),'kind':v.tag,'message':v.get('message'),'text':(v.text or'')[-3000:]}for t in x.findall('testcase')for v in t if v.tag in('failure','error')]})
  s['totals']={k:sum(x[k]for x in s['suites'])for k in('tests','failures','errors','skipped')};save()
  if interrupted:raise InterruptedError('User deferred targeted execution')
  assert s['exit_code']==0 and s['totals']=={'tests':12,'failures':0,'errors':0,'skipped':0},s['totals'];assert before==files();compiled=classes();assert compiled;put(E/(prefix+'COMPILED_INPUTS.json'),{'compiled':compiled,'source_digest':digest(before)});s['compiled_sha256']=digest(compiled);s['raw_exports']={}
  for src in sorted(raw.iterdir()):
   if src.suffix not in('.json','.tsv'):continue
   dst=E/(prefix+'RAW')/src.name;dst.parent.mkdir(exist_ok=True);shutil.copyfile(src,dst);s['raw_exports'][str(dst.relative_to(R))]={'sha256':sha(dst),'bytes':dst.stat().st_size}
  assert len(s['raw_exports'])==17;assert sha(__file__)==s['controller_sha256'];s.update(source_inputs_unchanged=True,status='PASS_TWELVE_TARGETED_METHODS_NOT_FULL_SUITE')
 except InterruptedError as error:s.update(status='DEFERRED_AT_USER_REQUEST_UNFINISHED',error=str(error),interruption_signals=interrupted,mathematical_failure_inferred=False)
 except Exception:s.update(status='ERROR_OR_INCOMPLETE',error=traceback.format_exc());traceback.print_exc()
 finally:s['elapsed_seconds']=time.monotonic()-started;save();(T/'done').write_text(s['status']);print(s['status'],s.get('totals'),flush=True)
 return 0 if s['status']=='PASS_TWELVE_TARGETED_METHODS_NOT_FULL_SUITE'else 1
if __name__=='__main__':raise SystemExit(main())
