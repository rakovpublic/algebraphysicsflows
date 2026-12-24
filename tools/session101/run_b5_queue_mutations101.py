#!/usr/bin/env python3
"""Baseline then actual bounded queue PIT, preserving real outcomes/source identities."""
from pathlib import Path
import argparse,collections,hashlib,json,os,signal,subprocess,time,traceback,xml.etree.ElementTree as ET
from capture_b5_exports101 import R,E,files,classes,digest,git,sha,J,put
TARGETS=['mathematics.topology.'+n for n in['EventQueuePolicy','CascadeStepRequest','CascadeState','CascadeHistory']]
def main():
 p=argparse.ArgumentParser();p.add_argument('--output-dir',required=True,type=Path);a=p.parse_args();T=Path('/tmp/s101v2-b5-queue-pit');T.mkdir(exist_ok=True);s={'status':'RUNNING','profile':'ACTUAL_BOUNDED_QUEUE_POLICY_STATE_HISTORY_PIT','full_170_acceptance':False,'all_area_mutation_acceptance':False,'runs':[]}
 def save():put(E/'V2_B5_QUEUE_MUTATIONS.json',s);put(a.output_dir/'B5_QUEUE_MUTATIONS_V2.json',s)
 try:
  before=files();assert before==J(E/'V2_B4_FOCUSED_INPUTS.json')['files'];c0=classes();assert digest(c0)==J(E/'V2_B4_REGRESSIONS.json')['compiled_before_sha256'];s.update(source_commit=git('rev-parse','HEAD'),production_tree=git('rev-parse','HEAD:groupimp/src/main'),test_tree=git('rev-parse','HEAD:groupimp/src/test'),source_manifest_sha256=digest(before),compiled_manifest_sha256=digest(c0),recipe_sha256=sha(R/'tools/session101/mutations_queue_b5_v2.sh'));tests=['LocalQueueEventTest','NativeTransitionAndResetTest','Session101SafeguardsTest'];old=J(E/'V2_B4_FOCUSED.json');expected=sum(int(x['tests'])for batch in old['batches']for x in batch['suites']if x['name'].split('.')[-1]in tests);s['baseline_expected_methods']=expected
  reports=R/'groupimp/target/surefire-reports'
  for path in reports.glob('TEST-*.xml'):path.unlink()
  xml=R/'groupimp/target/pit-reports-b5-queue/mutations.xml';xml.unlink(missing_ok=True)
  commands=[['bash',str(R/'tools/session101/maven101.sh'),'-B','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-DargLine=-Xmx1g','-DforkCount=1','-DreuseForks=false','-Dtest='+','.join(tests),'surefire:test'],['bash',str(R/'tools/session101/mutations_queue_b5_v2.sh')]]
  for n,cmd in enumerate(commands):
   log=T/('baseline.log'if n==0 else'pit.log');run={'kind':'BASELINE'if n==0 else'ACTUAL_PIT','command':cmd};print('START',run['kind'],flush=True)
   with log.open('w')as out:
    child=subprocess.Popen(cmd,cwd=R/'groupimp',stdout=out,stderr=subprocess.STDOUT,start_new_session=True,env=dict(os.environ,JAVA_HOME='/tmp/ccdr-java-toolchain/jdk',MAVEN_OPTS='-Xmx256m'));s['active_child_pid']=child.pid;save()
    try:run['exit_code']=child.wait(timeout=2700)
    except subprocess.TimeoutExpired:os.killpg(child.pid,signal.SIGKILL);child.wait();run.update(exit_code=child.returncode,resource_limit_reached=True)
   s.pop('active_child_pid',None);run['log_sha256']=sha(log);s['runs'].append(run);save();assert run['exit_code']==0,run
   if n==0:
    suites=[ET.parse(p).getroot()for p in reports.glob('TEST-*.xml')];totals={k:sum(int(x.get(k,0))for x in suites)for k in['tests','failures','errors','skipped']};s['baseline']={'totals':totals,'actual_methods':{x.get('name'):[c.get('name')for c in x.findall('testcase')]for x in suites}};assert totals=={'tests':expected,'failures':0,'errors':0,'skipped':0},totals;save()
   print('END',run['kind'],run['exit_code'],flush=True)
  s['mutants']=[]
  for node in ET.parse(xml).getroot().findall('mutation'):
   name=node.findtext('mutatedClass');source='groupimp/src/main/java/'+name.split('$')[0].replace('.','/')+'.java';assert name in TARGETS
   entry={k:node.findtext(k)for k in['mutatedClass','mutatedMethod','methodDescription','lineNumber','mutator','killingTest']};entry.update(status=node.get('status'),detected=node.get('detected'),tests_run=int(node.get('numberOfTestsRun',0)),indexes=[x.text for x in node.findall('indexes/index')],blocks=[x.text for x in node.findall('blocks/block')],production_source=source,production_source_sha256=sha(R/source),kind='ACTUAL_PRODUCTION_BYTECODE_MUTANT_NOT_INPUT_CASE');identity={k:entry[k]for k in['production_source_sha256','mutatedClass','mutatedMethod','methodDescription','mutator','indexes','blocks']};entry['site_id']=digest(identity);s['mutants'].append(entry)
  s['counts']=dict(collections.Counter(x['status']for x in s['mutants']));s['unique_generated_sites']=len({x['site_id']for x in s['mutants']});s['generated']=len(s['mutants']);s['xml_sha256']=sha(xml);s['source_and_class_bytes_unchanged']=before==files()and c0==classes();s['all_kills_executed_tests']=all(x['tests_run']>0 for x in s['mutants']if x['status']=='KILLED');assert s['generated']>0 and s['unique_generated_sites']==s['generated']and s['source_and_class_bytes_unchanged'];s['status']='EXECUTED_ACTUAL_BOUNDED_PIT_NOT_ALL_AREA_ACCEPTANCE'
 except Exception:s.update(status='ERROR_OR_INCOMPLETE',error=traceback.format_exc());traceback.print_exc()
 finally:save();(T/'done').write_text(s['status']);print('FINAL',s['status'],s.get('counts'),flush=True)
 return 0 if s['status']=='EXECUTED_ACTUAL_BOUNDED_PIT_NOT_ALL_AREA_ACCEPTANCE'else 1
if __name__=='__main__':raise SystemExit(main())
