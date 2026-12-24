#!/usr/bin/env python3
"""Execute seven existing export methods with real Maven and exact source/class binding."""
from pathlib import Path
import argparse,hashlib,json,os,shutil,subprocess,time,traceback,xml.etree.ElementTree as ET
from concurrent.futures import ThreadPoolExecutor
R=Path(__file__).resolve().parents[2];E=R/'docs/audit/evidence/session101'
def sha(p):return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def J(p):return json.loads(Path(p).read_text())
def put(p,x):p=Path(p);p.parent.mkdir(exist_ok=True,parents=True);t=p.with_suffix(p.suffix+'.pending');t.write_text(json.dumps(x,indent=2)+'\n');t.replace(p)
def git(*a):return subprocess.check_output(['git','-C',str(R),*a],text=True).strip()
def files():
 paths=git('ls-files','--','groupimp/pom.xml','groupimp/src').splitlines()
 with ThreadPoolExecutor(max_workers=6)as pool:return dict(pool.map(lambda p:(p,sha(R/p)),paths))
def classes():return {str(p.relative_to(R/'groupimp/target')):sha(p)for d in ['classes','test-classes']for p in(R/'groupimp/target'/d).rglob('*.class')}
def digest(x):return hashlib.sha256(json.dumps(x,sort_keys=True).encode()).hexdigest()
def main():
 p=argparse.ArgumentParser();p.add_argument('--output-dir',required=True,type=Path);a=p.parse_args();T=Path('/tmp/s101v2-b5-capture');T.mkdir(exist_ok=True);(T/'done').unlink(missing_ok=True);s={'status':'RUNNING','kind':'REAL_MAVEN_EXISTING_EXPORT_METHODS_SOURCE_AND_CLASS_BOUND','full_170_acceptance':False,'started_utc':time.strftime('%Y-%m-%dT%H:%M:%SZ',time.gmtime())}
 def save():put(E/'V2_B5_EXPORT_EXECUTION.json',s);put(a.output_dir/'B5_EXPORT_EXECUTION_V2.json',s)
 try:
  assert(R/'groupimp/target').is_symlink()and(R/'groupimp/target').resolve()==Path('/tmp/s101v2-isolated/build')
  old=J(E/'V2_B4_FOCUSED_INPUTS.json');before=files();assert before==old['files'],'Java/pom inputs changed; recompile and reverify before using old classes'
  c0=classes();assert c0 and digest(c0)==J(E/'V2_B4_REGRESSIONS.json')['compiled_before_sha256'],'Compiled class identity changed; do not reuse silently'
  s.update(source_commit=git('rev-parse','HEAD'),production_tree=git('rev-parse','HEAD:groupimp/src/main'),test_tree=git('rev-parse','HEAD:groupimp/src/test'),source_files_digest=digest(before),compiled_manifest_sha256=digest(c0))
  names=['session101-spectral-observations.jsonl','session101-algebraic-observations.jsonl','session101-reset-state-observations.jsonl','session101-queue-observations.jsonl','session101-history-observations.jsonl','session101-v2-polynomial-reset.jsonl','session101-b3-observations.json']
  # Clear only our generated scratch exports/reports, never user's source/evidence.
  for name in names:(R/'groupimp/target'/name).unlink(missing_ok=True)
  for path in(R/'groupimp/target/surefire-reports').glob('TEST-*.xml'):path.unlink()
  selector=','.join(['SpatialSpectralFlagTest#exportActualTypedOperationIdentitiesForIndependentAudit','AlgebraicSpectralFlagTest#exportActualAlgebraicOperationRecords','ResetStateTransportTest#exportActualResetAndConstraintOperations','LocalQueueEventTest#exportActualPolicyBoundaryAndProducerRecords+exportActualMultiEventCompositionTraces','PolynomialResetContractTest#exportActualPolynomialResetOperations','OccupancyFirewallClassificationTest#exportActualFrameAndOccupancyInputsForIndependentCheck'])
  command=['bash',str(R/'tools/session101/maven101.sh'),'-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-B','-Dstyle.color=never','-DargLine=-Xmx1g','-DforkCount=1','-DreuseForks=false','-Dtest='+selector,'surefire:test'];s['command']=command;save()
  with(T/'maven.log').open('w')as log:
   child=subprocess.Popen(command,cwd=R/'groupimp',stdout=log,stderr=subprocess.STDOUT,start_new_session=True,env=dict(os.environ,JAVA_HOME='/tmp/ccdr-java-toolchain/jdk',MAVEN_OPTS='-Xmx256m'));s['active_child_pid']=child.pid;save();s['exit_code']=child.wait()
  s.pop('active_child_pid',None);s['log_sha256']=sha(T/'maven.log');s['suites']=[]
  for path in(R/'groupimp/target/surefire-reports').glob('TEST-*.xml'):
   x=ET.parse(path).getroot();s['suites'].append({'class':x.get('name'),'methods':[c.get('name')for c in x.findall('testcase')],**{k:int(x.get(k,0))for k in ['tests','failures','errors','skipped']}})
  s['totals']={k:sum(x[k]for x in s['suites'])for k in ['tests','failures','errors','skipped']};assert s['exit_code']==0 and s['totals']=={'tests':7,'failures':0,'errors':0,'skipped':0},s['totals']
  assert files()==before and classes()==c0,'Source or compiled bytes changed during export execution'
  raw=E/'V2_B5_RAW';raw.mkdir(exist_ok=True);s['raw_exports']={}
  for name in names:
   src=R/'groupimp/target'/name;assert src.is_file();dst=raw/name;shutil.copyfile(src,dst);s['raw_exports'][str(dst.relative_to(R))]={'sha256':sha(dst),'producer_sha256':sha(src),'lines':len(src.read_text().splitlines()),'bytes':src.stat().st_size}
  s.update(status='PASS_SOURCE_BOUND_EXPORTS',source_inputs_unchanged=True,compiled_bytes_unchanged=True)
 except Exception:s.update(status='ERROR',error=traceback.format_exc());traceback.print_exc()
 finally:save();(T/'done').write_text(s['status']);print(s['status'],s.get('totals'),flush=True)
 return 0 if s['status']=='PASS_SOURCE_BOUND_EXPORTS'else 1
if __name__=='__main__':raise SystemExit(main())
