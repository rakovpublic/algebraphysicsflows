#!/usr/bin/env python3
"""Real Maven execution with atomic progress,source identities and explicit interruption recovery."""
from pathlib import Path
from concurrent.futures import ThreadPoolExecutor
import argparse,hashlib,json,os,re,signal,subprocess,time,traceback,xml.etree.ElementTree as ET
R=Path(__file__).resolve().parents[2];E=R/'docs/audit/evidence/session101'
def J(p):return json.loads(Path(p).read_text())
def put(p,x):
 p=Path(p);temporary=p.with_name('.'+p.name+'.pending');temporary.write_text(json.dumps(x,indent=2)+'\n');temporary.replace(p)
def sha(p):return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def git(*a):return subprocess.check_output(['git','-C',str(R),*a],text=True).strip()
def snapshot():
 paths=git('ls-files','--','groupimp/pom.xml','groupimp/src').splitlines()
 with ThreadPoolExecutor(max_workers=6)as pool:files=dict(pool.map(lambda p:(p,sha(R/p)),paths))
 return {'commit':git('rev-parse','HEAD'),'production_tree':git('rev-parse','HEAD:groupimp/src/main'),'test_tree':git('rev-parse','HEAD:groupimp/src/test'),'files':files}
def compiled():return {str(p.relative_to(R/'groupimp/target')):sha(p)for folder in ['classes','test-classes']for p in(R/'groupimp/target'/folder).rglob('*.class')}
def now():return time.strftime('%Y-%m-%dT%H:%M:%SZ',time.gmtime())
p=argparse.ArgumentParser();p.add_argument('--mode',choices=['baseline','focused','regressions'],required=True);p.add_argument('--output-dir',required=True,type=Path);p.add_argument('--budget',type=int,default=1200);p.add_argument('--resume-record',type=Path);p.add_argument('--online',action='store_true');p.add_argument('--fresh-regressions',action='store_true');a=p.parse_args();O=a.output_dir;O.mkdir(exist_ok=True,parents=True);T=Path('/tmp/s101v2-b4-'+a.mode);T.mkdir(exist_ok=True);(T/'done').unlink(missing_ok=True);name='V2_B4_'+a.mode.upper()+'.json';state={'profile':'ACTUAL_MAVEN_B4_'+a.mode.upper(),'status':'RUNNING','started_utc':now(),'full_170_acceptance':False,'batches':[],'Maven_heap':'256MiB'if a.mode=='regressions'else'512MiB','Surefire_heap':'1GiB','CI':'CI_NOT_RUN'}
def save():put(E/name,state);put(O/('B4_'+a.mode.upper()+'_V2.json'),state)
try:
 assert(R/'groupimp/target').is_symlink()and(R/'groupimp/target').resolve()==Path('/tmp/s101v2-isolated/build')
 (R/'groupimp/target').resolve().mkdir(parents=True,exist_ok=True)
 b=snapshot();put(E/('V2_B4_'+a.mode.upper()+'_INPUTS.json'),b);state['before']={k:v for k,v in b.items()if k!='files'}
 cmd=['bash',str(R/'tools/session101/maven101.sh'),'-o','-B','-Dstyle.color=never','-DargLine=-Xmx1g','-DforkCount=1','-DreuseForks=false']
 if a.mode=='baseline':selectors=['Session101ResidualBoundaryTest'];expected=12;goal='test';commands=[cmd+['-Dmaven.compiler.useIncrementalCompilation=false','-Dtest='+selectors[0],goal]]
 elif a.mode=='focused':
  old=J(E/'V2_B3_FULL_MAVEN.json');commands=[[x.replace('/tmp/s101v2-b3-full',str(T))for x in old['command']]];commands[0]=[x+',Session101ResidualBoundaryTest'if x.startswith('-Dtest=')else x for x in commands[0]];selectors=[next(x for x in commands[0]if x.startswith('-Dtest='))[7:]];expected=270;goal='test';(T/'observations').mkdir(exist_ok=True)
 else:
  prior=J(a.resume_record or(E/'V2_B3_REGRESSIONS.json'));state['batches']=[]if a.fresh_regressions else prior['batches'];assert all(x['status']=='PASS'for x in state['batches']);oldinputs=J(E/'V2_B3_ACCEPTED_INPUTS.json');assert b['production_tree']==oldinputs['production_tree'];assert all(b['files'].get(k)==v['sha256']for k,v in oldinputs['files'].items());extra=set(b['files'])-set(oldinputs['files']);assert extra=={'groupimp/src/test/java/mathematics/jordan/Session101ResidualBoundaryTest.java'}
  c0=compiled();original={k:v for k,v in c0.items()if not k.endswith('/Session101ResidualBoundaryTest.class')};h=hashlib.sha256(json.dumps(original,sort_keys=True).encode()).hexdigest();original_h=prior['compiled_manifest_sha256']if'compiled_manifest_sha256'in prior else prior['resumed_from']['old_compiled_manifest_sha256'];assert a.fresh_regressions or h==original_h,'old compiled inputs changed;do not silently reuse';state['fresh_regressions']=a.fresh_regressions;state['original_compiled_manifest_sha256']=original_h;state['reconstructed_old_class_manifest_sha256']=h
  state['resumed_from']={'path':str(a.resume_record or E/'V2_B3_REGRESSIONS.json'),'completed_batches':len(state['batches']),'old_input_files_byte_identical':True,'old_compiled_manifest_sha256':original_h,'additional_test_files':sorted(extra)};selectors=prior['selectors'];expected=116;goal='surefire:test';done={x['selector']for x in state['batches']};commands=[cmd+['-Dtest='+x,goal]for x in selectors if x not in done];state['fragmentation_scope']='S94 and S96 each9 source methods separately;completed prior current-source batches retained only after byte/source checks';state['compiled_before_sha256']=hashlib.sha256(json.dumps(c0,sort_keys=True).encode()).hexdigest()
 for command in commands:
  command.insert(2,'-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2')
  if a.online:
   while '-o'in command:command.remove('-o')
 state['dependency_resolution']='ONLINE_DECLARED_POM_ARTIFACTS'if a.online else'OFFLINE';state['Maven_local_repository']='/tmp/ccdr-java-toolchain/m2';state['selectors']=selectors;state['expected_methods']=expected;save();reports=R/'groupimp/target/surefire-reports'
 for n,command in enumerate(commands):
  selector=next(x[7:]for x in command if x.startswith('-Dtest='));print('START',selector,flush=True)
  for path in reports.glob('TEST-*.xml'):path.unlink()
  batch={'selector':selector,'command':command,'started_utc':now()};log=T/('maven-'+str(n)+'.log')
  with log.open('w')as out:
   child=subprocess.Popen(command,cwd=R/'groupimp',stdout=out,stderr=subprocess.STDOUT,start_new_session=True,env=dict(os.environ,JAVA_HOME='/tmp/ccdr-java-toolchain/jdk',MAVEN_OPTS='-Xmx256m'if a.mode=='regressions'else'-Xmx512m'));state['active_child_pid']=child.pid;save()
   try:batch['exit_code']=child.wait(timeout=a.budget)
   except subprocess.TimeoutExpired:os.killpg(child.pid,signal.SIGKILL);child.wait();batch.update(exit_code=child.returncode,timed_out=True)
  suites=[]
  for path in reports.glob('TEST-*.xml'):
   suite=ET.parse(path).getroot();item={k:suite.get(k)for k in ['name','tests','failures','errors','skipped','time']};item['methods']=[c.get('name')for c in suite.findall('testcase')];item['problems']=[{'method':c.get('name'),'type':v.tag,'message':v.get('message'),'text':(v.text or '')[-2400:]}for c in suite.findall('testcase')for v in list(c)if v.tag in ['failure','error']];suites.append(item)
  batch['suites']=suites;batch['totals']={k:sum(int(x[k]or 0)for x in suites)for k in ['tests','failures','errors','skipped']};batch['log_sha256']=sha(log);batch['status']='PASS'if batch['exit_code']==0 and batch['totals']['tests']>0 and not any(batch['totals'][k]for k in ['failures','errors','skipped'])else'FAIL_OR_INCOMPLETE';batch['finished_utc']=now();state['batches'].append(batch);state.pop('active_child_pid',None);save();print('END',selector,batch['status'],batch['totals'],flush=True)
  if batch['status']!='PASS':break
 after=snapshot();state['after']={k:v for k,v in after.items()if k!='files'};state['source_inputs_unchanged']=after['files']==b['files'];state['totals']={k:sum(x['totals'][k]for x in state['batches'])for k in ['tests','failures','errors','skipped']};state['actual_unique_methods']=len({(s['name'],m)for batch in state['batches']for s in batch['suites']for m in s['methods']});state['actual_unique_classes']=len({s['name']for batch in state['batches']for s in batch['suites']});state['status']='PASS_SCOPED'if state['actual_unique_methods']==expected and state['source_inputs_unchanged']and all(x['status']=='PASS'for x in state['batches'])else'FAIL_OR_INCOMPLETE'
 if a.mode=='regressions':state['compiled_bytes_unchanged']=c0==compiled();state['status']='PASS_SCOPED_ALL13_CLASSES'if state['status']=='PASS_SCOPED'and state['compiled_bytes_unchanged']and state['actual_unique_classes']==13 else'FAIL_OR_INCOMPLETE'
except Exception:state.update(status='ERROR',error=traceback.format_exc());traceback.print_exc()
finally:state['finished_utc']=now();save();(T/'done').write_text(state['status']);print('FINAL',state['status'],state.get('totals'),flush=True)
