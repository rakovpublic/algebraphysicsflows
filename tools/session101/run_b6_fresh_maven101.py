#!/usr/bin/env python3
"""Fresh full focused and required regression executions; no historical pass reuse."""
from pathlib import Path
import argparse,json,os,shutil,signal,subprocess,traceback,xml.etree.ElementTree as ET
from capture_b5_exports101 import R,E,files,classes,digest,sha,J,put

def main():
 p=argparse.ArgumentParser();p.add_argument('--output-dir',required=True,type=Path);p.add_argument('--final-phase',action='store_true',help='Explicitly confirm implementation is finished before a broad B6 sweep');a=p.parse_args()
 if not a.final_phase:p.error('Full tests/regression are deferred to session end; explicit --final-phase required. This recipe is B6 source-bound, not a B7 acceptance recipe.')
 T=Path('/tmp/s101v2-b6-fresh');T.mkdir(exist_ok=True);(T/'observations').mkdir(exist_ok=True);(T/'done').unlink(missing_ok=True)
 for path in T.rglob('*'):
  if path.is_file()and path.suffix in('.json','.jsonl','.tsv'):path.unlink()
 s={'status':'RUNNING','evidence_epoch':'B6','full_170_acceptance':False,'historical_pass_flags_reused':False,'groups':{}}
 def save():put(E/'V2_B6_FRESH_MAVEN.json',s);put(a.output_dir/'B6_FRESH_MAVEN_V2.json',s)
 try:
  assert J(E/'V2_B6_QUEUE_EXECUTION.json')['status']=='EXECUTED_ACTUAL_BOUNDED_PIT_NOT_ALL_AREA_ACCEPTANCE','Finish own queue/PIT before another Maven';before=files();assert before==J(E/'V2_B6_SOURCE_INPUTS.json')['files'];assert(R/'groupimp/target').resolve()==Path('/tmp/s101v2-isolated/build');c0=classes();assert c0,'Need actually compiled current baseline';s['compiled_before_sha256']=digest(c0);s['source_record']='docs/audit/evidence/session101/V2_B6_SOURCE_INPUTS.json'
  old=J(E/'V2_B4_FOCUSED.json');focused=[v.replace('/tmp/s101v2-b4-focused',str(T))for v in old['batches'][0]['command']];focused=[v+',QueueMutationBoundaryTest'if v.startswith('-Dtest=')else v for v in focused];groups=[('focused',[focused],282,None)]
  base=['bash',str(R/'tools/session101/maven101.sh'),'-B','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-DargLine=-Xmx1g','-DforkCount=1','-DreuseForks=false'];selectors=J(E/'V2_B4_REGRESSIONS.json')['selectors'];groups.append(('regressions',[base+['-Dtest='+x,'surefire:test']for x in selectors],116,13))
  for name,commands,expected,expected_classes in groups:
   target_names=['session101-spectral-observations.jsonl','session101-algebraic-observations.jsonl','session101-reset-state-observations.jsonl','session101-queue-observations.jsonl','session101-history-observations.jsonl','session101-v2-polynomial-reset.jsonl']
   if name=='focused':
    for raw_name in target_names:(R/'groupimp/target'/raw_name).unlink(missing_ok=True)
   group={'status':'RUNNING','batches':[],'expected_methods':expected};s['groups'][name]=group;save()
   for n,cmd in enumerate(commands):
    reports=R/'groupimp/target/surefire-reports'
    for path in reports.glob('TEST-*.xml'):path.unlink()
    b={'command':cmd,'selector':next(x[7:]for x in cmd if x.startswith('-Dtest='))};group['batches'].append(b);log=T/(name+'-'+str(n)+'.log');print('START',name,n,b['selector'],flush=True)
    with log.open('w')as out:
     child=subprocess.Popen(cmd,cwd=R/'groupimp',stdout=out,stderr=subprocess.STDOUT,start_new_session=True,env=dict(os.environ,JAVA_HOME='/tmp/ccdr-java-toolchain/jdk',MAVEN_OPTS='-Xmx512m'));s['active_child_pid']=child.pid;save()
     try:b['exit_code']=child.wait(timeout=1800 if name=='focused'else 1200)
     except subprocess.TimeoutExpired:os.killpg(child.pid,signal.SIGKILL);child.wait();b.update(exit_code=child.returncode,resource_limit_reached=True)
    s.pop('active_child_pid',None);b['log_sha256']=sha(log);b['suites']=[]
    for path in reports.glob('TEST-*.xml'):
     x=ET.parse(path).getroot();b['suites'].append({'name':x.get('name'),'methods':[t.get('name')for t in x.findall('testcase')],**{k:int(x.get(k,0))for k in['tests','failures','errors','skipped']},'problems':[{'method':t.get('name'),'kind':v.tag,'message':v.get('message'),'text':(v.text or'')[-2000:]}for t in x.findall('testcase')for v in t if v.tag in('failure','error')]})
    b['totals']={k:sum(x[k]for x in b['suites'])for k in['tests','failures','errors','skipped']};b['status']='PASS'if b['exit_code']==0 and b['totals']['tests']>0 and not any(b['totals'][k]for k in('failures','errors','skipped'))else'FAIL_OR_INCOMPLETE';save();print('END',name,n,b['status'],b['totals'],flush=True);assert b['status']=='PASS',b
   group['totals']={k:sum(b['totals'][k]for b in group['batches'])for k in['tests','failures','errors','skipped']};group['actual_unique_methods']=len({(x['name'],m)for b in group['batches']for x in b['suites']for m in x['methods']});group['actual_unique_classes']=len({x['name']for b in group['batches']for x in b['suites']});assert group['actual_unique_methods']==expected and group['totals']['tests']==expected;assert expected_classes is None or group['actual_unique_classes']==expected_classes;group['source_inputs_unchanged']=before==files();group['compiled_bytes_unchanged']=c0==classes();assert group['source_inputs_unchanged']and group['compiled_bytes_unchanged'];group['status']='PASS_SCOPED'
   if name=='focused':
    group['raw_exports']={}
    def preserve(src,relative):
     dst=E/'V2_B6_FRESH_RAW'/relative;dst.parent.mkdir(exist_ok=True,parents=True);shutil.copyfile(src,dst);group['raw_exports'][str(dst.relative_to(R))]={'sha256':sha(dst),'bytes':dst.stat().st_size}
    for src in sorted(T.rglob('*')):
     if src.is_file()and src.suffix in('.json','.tsv','.jsonl'):
      rel=src.relative_to(T);rel=Path('joint')/Path(*rel.parts[1:])if rel.parts[0]=='observations'else rel;preserve(src,rel)
    for raw_name in target_names:preserve(R/'groupimp/target'/raw_name,Path(raw_name))
   put(E/('V2_B6_'+name.upper()+'.json'),group);save()
  s['status']='PASS_FRESH_282_FOCUSED_116_REGRESSION';s['compiled_after_sha256']=digest(classes())
 except Exception:s.update(status='ERROR_OR_INCOMPLETE',error=traceback.format_exc());traceback.print_exc()
 finally:save();(T/'done').write_text(s['status']);print('FINAL',s['status'],flush=True)
 return 0 if s['status']=='PASS_FRESH_282_FOCUSED_116_REGRESSION'else 1
if __name__=='__main__':raise SystemExit(main())
