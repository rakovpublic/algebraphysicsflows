#!/usr/bin/env python3
"""Actual B6 Maven baseline/PIT with source,class and exact mutation-site accounting."""
from pathlib import Path
import argparse,collections,json,os,shutil,signal,subprocess,time,traceback,xml.etree.ElementTree as ET
from capture_b5_exports101 import R,E,files,classes,digest,git,sha,J,put
NEW='groupimp/src/test/java/mathematics/jordan/QueueMutationBoundaryTest.java'
def main():
 p=argparse.ArgumentParser();p.add_argument('--output-dir',required=True,type=Path);a=p.parse_args();T=Path('/tmp/s101v2-b6-queue');T.mkdir(exist_ok=True);(T/'done').unlink(missing_ok=True);s={'status':'RUNNING','full_170_acceptance':False,'all_area_mutation_acceptance':False,'runs':[]}
 def save():put(E/'V2_B6_QUEUE_EXECUTION.json',s);put(a.output_dir/'B6_QUEUE_EXECUTION_V2.json',s)
 def execute(kind,cmd,budget):
  log=T/(kind.lower()+'.log');run={'kind':kind,'command':cmd};s['runs'].append(run);save();print('START',kind,flush=True)
  with log.open('w')as stream:
   child=subprocess.Popen(cmd,cwd=R/'groupimp',stdout=stream,stderr=subprocess.STDOUT,start_new_session=True,env=dict(os.environ,JAVA_HOME='/tmp/ccdr-java-toolchain/jdk',MAVEN_OPTS='-Xmx768m'));s['active_child_pid']=child.pid;save()
   try:run['exit_code']=child.wait(timeout=budget)
   except subprocess.TimeoutExpired:os.killpg(child.pid,signal.SIGKILL);child.wait();run.update(exit_code=child.returncode,resource_limit_reached=True)
  s.pop('active_child_pid',None);run['log_sha256']=sha(log);save();print('END',kind,run['exit_code'],flush=True);assert run['exit_code']==0,run
 try:
  before=files();old=J(E/'V2_B4_FOCUSED_INPUTS.json')['files'];assert {k:v for k,v in before.items()if k!=NEW}==old and NEW in before,'Only preregistered new test source allowed';assert(R/'groupimp/target').is_symlink()and(R/'groupimp/target').resolve()==Path('/tmp/s101v2-isolated/build');(R/'groupimp/target').resolve().mkdir(parents=True,exist_ok=True);c0=classes();s['prior_compiled_manifest_present']=bool(c0);s.update(source_commit=git('rev-parse','HEAD'),production_tree=git('rev-parse','HEAD:groupimp/src/main'),test_tree=git('rev-parse','HEAD:groupimp/src/test'),source_digest=digest(before),compiled_before_sha256=digest(c0));put(E/'V2_B6_SOURCE_INPUTS.json',{'files':before,'production_tree':s['production_tree'],'test_tree':s['test_tree'],'source_commit':s['source_commit']})
  raw_names=['session101-queue-observations.jsonl','session101-history-observations.jsonl','session101-b6-semantic-observations.jsonl','session101-b6-corrupted-state.json'];reports=R/'groupimp/target/surefire-reports'
  for path in reports.glob('TEST-*.xml'):path.unlink()
  for name in raw_names:(R/'groupimp/target'/name).unlink(missing_ok=True)
  selector='QueueMutationBoundaryTest,LocalQueueEventTest,NativeTransitionAndResetTest,Session101SafeguardsTest';cmd=['bash',str(R/'tools/session101/maven101.sh'),'-B','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-DargLine=-Xmx1g','-DforkCount=1','-DreuseForks=false','-Dtest='+selector,'test'];execute('BASELINE',cmd,1800);s['suites']=[]
  for path in reports.glob('TEST-*.xml'):
   x=ET.parse(path).getroot();s['suites'].append({'class':x.get('name'),'methods':[t.get('name')for t in x.findall('testcase')],**{k:int(x.get(k,0))for k in['tests','failures','errors','skipped']}})
  s['baseline_totals']={k:sum(x[k]for x in s['suites'])for k in['tests','failures','errors','skipped']};assert s['baseline_totals']=={'tests':65,'failures':0,'errors':0,'skipped':0},s['baseline_totals'];assert before==files();c1=classes();s['old_compiled_files_unchanged']=bool(c0)and all(c1.get(k)==v for k,v in c0.items());s['new_compiled_files']=sorted(set(c1)-set(c0));s['compiled_baseline_sha256']=digest(c1);put(E/'V2_B6_COMPILED_INPUTS.json',{'compiled':c1,'old_compiled_files_unchanged':s['old_compiled_files_unchanged'],'prior_manifest_sha256':digest(c0)});s['raw_exports']={}
  for name in raw_names:
   src=R/'groupimp/target'/name;dest=E/'V2_B6_RAW'/name;dest.parent.mkdir(exist_ok=True);shutil.copyfile(src,dest);s['raw_exports'][str(dest.relative_to(R))]={'sha256':sha(dest),'bytes':dest.stat().st_size,'lines':len(dest.read_text().splitlines())}
  save();xml=R/'groupimp/target/pit-reports-b6-queue/mutations.xml';xml.unlink(missing_ok=True);execute('PIT',['bash',str(R/'tools/session101/mutations_queue_b6_v2.sh')],2700);s['mutants']=[]
  for node in ET.parse(xml).getroot().findall('mutation'):
   name=node.findtext('mutatedClass');source='groupimp/src/main/java/'+name.split('$')[0].replace('.','/')+'.java';entry={k:node.findtext(k)for k in['mutatedClass','mutatedMethod','methodDescription','lineNumber','mutator','killingTest']};entry.update(status=node.get('status'),tests_run=int(node.get('numberOfTestsRun',0)),indexes=[x.text for x in node.findall('indexes/index')],blocks=[x.text for x in node.findall('blocks/block')],production_source_sha256=sha(R/source),production_source=source);entry['site_id']=digest({k:entry[k]for k in['production_source_sha256','mutatedClass','mutatedMethod','methodDescription','mutator','indexes','blocks']});s['mutants'].append(entry)
  previous={m['site_id']:m for m in J(E/'V2_B5_QUEUE_MUTATIONS.json')['mutants']};current={m['site_id']:m for m in s['mutants']};s['counts']=dict(collections.Counter(m['status']for m in s['mutants']));s['generated']=len(s['mutants']);s['same_exact_site_set_as_B5']=set(previous)==set(current);s['prior_nonkill_transitions']=[{'site_id':k,'class':v['mutatedClass'],'method':v['mutatedMethod'],'before':v['status'],'after':current[k]['status']if k in current else'MISSING'}for k,v in previous.items()if v['status']!='KILLED'];s['source_and_compiled_bytes_unchanged_after_baseline']=before==files()and c1==classes();s['all_kills_executed_tests']=all(m['tests_run']>0 for m in s['mutants']if m['status']=='KILLED');s['xml_sha256']=sha(xml);assert s['generated']==len(current)>0 and s['source_and_compiled_bytes_unchanged_after_baseline'];s['status']='EXECUTED_ACTUAL_BOUNDED_PIT_NOT_ALL_AREA_ACCEPTANCE'
 except Exception:s.update(status='ERROR_OR_INCOMPLETE',error=traceback.format_exc());traceback.print_exc()
 finally:save();(T/'done').write_text(s['status']);print('FINAL',s['status'],s.get('counts'),flush=True)
 return 0 if s['status']=='EXECUTED_ACTUAL_BOUNDED_PIT_NOT_ALL_AREA_ACCEPTANCE'else 1
if __name__=='__main__':raise SystemExit(main())
