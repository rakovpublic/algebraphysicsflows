#!/usr/bin/env python3
"""Reexecute bounded production bytecode profiles;never substitute input controls for mutants."""
from pathlib import Path
import argparse,collections,hashlib,json,os,signal,subprocess,time,traceback,xml.etree.ElementTree as ET
R=Path(__file__).resolve().parents[2];E=R/'docs/audit/evidence/session101'
def J(p):return json.loads(Path(p).read_text())
def sha(p):return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def put(p,x):p=Path(p);t=p.with_name('.'+p.name+'.pending');t.write_text(json.dumps(x,indent=2)+'\n');t.replace(p)
def now():return time.strftime('%Y-%m-%dT%H:%M:%SZ',time.gmtime())
def inputs():return {p:sha(R/p)for p in subprocess.check_output(['git','-C',str(R),'ls-files','--','groupimp/src','groupimp/pom.xml'],text=True).splitlines()}
p=argparse.ArgumentParser();p.add_argument('--output-dir',type=Path,required=True);p.add_argument('--resume',action='store_true');a=p.parse_args();O=a.output_dir;T=Path('/tmp/s101v2-b4-mutations');T.mkdir(exist_ok=True);(T/'done').unlink(missing_ok=True);path=E/'V2_B4_CURRENT_MUTATIONS.json'
state=J(path)if a.resume and path.exists()else{'profile':'B4_BOUNDED_PRODUCTION_BYTECODE_PROFILES','profiles':[],'full_170_acceptance':False,'all_area_acceptance':False,'T8390_all_area_acceptance':False,'started_utc':now()};state['status']='RUNNING'
def save():put(path,state);put(O/'B4_CURRENT_MUTATIONS_V2.json',state)
try:
 baseline=J(E/'V2_B4_FOCUSED.json');assert baseline['status']=='PASS_SCOPED'and baseline['totals']==dict(tests=270,failures=0,errors=0,skipped=0)
 before=inputs();expected=J(E/'V2_B4_FOCUSED_INPUTS.json');assert before==expected['files'];assert not a.resume or all(state['source'][k]==baseline['after'][k]for k in ['production_tree','test_tree']),'cannot resume mutations across changed source/test trees';state['source']=baseline['after'];state['baseline']='V2_B4_FOCUSED.json';save()
 for label,script,folder in [('former_residual_method_families','mutations_residuals_v2.sh','pit-reports-v2-residuals'),('transport_reset','mutations_transport_v2.sh','pit-reports-v2-bounded'),('b3_firewall','mutations_b3_v2.sh','pit-reports-v2-b3'),('q_fermion','mutations_qfermion_v2.sh','pit-reports-v2-qfermion')]:
  if any(x['label']==label and x['status']=='PROFILE_EXECUTION_COMPLETE'and x['script_sha256']==sha(R/'tools/session101'/script)for x in state['profiles']):continue
  xml=R/'groupimp/target'/folder/'mutations.xml';xml.unlink(missing_ok=True);log=T/(label+'.log');x={'label':label,'command':['bash',str(R/'tools/session101'/script)],'script_sha256':sha(R/'tools/session101'/script),'extra_tests':'mathematics.jordan.Session101ResidualBoundaryTest','Maven_heap':'512MiB','worker_heap':'1GiB','repository_cache':'/tmp/ccdr-java-toolchain/m2','budget_seconds':1800,'started_utc':now()};print('START',label,flush=True)
  with log.open('w')as out:
   child=subprocess.Popen(x['command'],cwd=R/'groupimp',stdout=out,stderr=subprocess.STDOUT,start_new_session=True,env=dict(os.environ,JAVA_HOME='/tmp/ccdr-java-toolchain/jdk',MAVEN_OPTS='-Xmx512m -Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2',S101_EXTRA_MUTATION_TESTS=x['extra_tests'],S101_MAVEN_OFFLINE=''));state['active_child_pid']=child.pid;save()
   try:x['maven_exit_code']=child.wait(timeout=1800)
   except subprocess.TimeoutExpired:os.killpg(child.pid,signal.SIGKILL);child.wait();x.update(maven_exit_code=child.returncode,budget_exhausted=True)
  x['log_sha256']=sha(log);mutants=[]
  if xml.exists():
   x['xml_sha256']=sha(xml)
   for element in ET.parse(xml).getroot().findall('mutation'):
    v=dict(element.attrib);v.update({k:element.findtext(k)for k in ['sourceFile','mutatedClass','mutatedMethod','methodDescription','lineNumber','mutator','killingTest','description']});v['indexes']=[int(n.text)for n in element.findall('indexes/index')];v['blocks']=[int(n.text)for n in element.findall('blocks/block')];source='groupimp/src/main/java/'+v['mutatedClass'].split('$')[0].replace('.','/')+'.java';v['production_source']=source;v['production_source_sha256']=sha(R/source);key={k:v[k]for k in ['production_source_sha256','mutatedClass','mutatedMethod','methodDescription','mutator','indexes','blocks']};v['mutation_id']=hashlib.sha256(json.dumps(key,sort_keys=True).encode()).hexdigest();v['completed_tests']=int(v.get('numberOfTestsRun')or 0);v['test_executed']=v['completed_tests']>0;v['kind']='ACTUAL_PRODUCTION_BYTECODE_MUTATION';mutants.append(v)
  x.update(mutants=mutants,generated=len(mutants),statuses=dict(collections.Counter(v['status']for v in mutants)),source_inputs_unchanged=before==inputs(),finished_utc=now());x['status']='PROFILE_EXECUTION_COMPLETE'if x['maven_exit_code']==0 and mutants and x['source_inputs_unchanged']else'FAIL_OR_INCOMPLETE';state['profiles']=[p for p in state['profiles']if p['label']!=label]+[x];state.pop('active_child_pid',None);save();print('END',label,x['status'],x['statuses'],flush=True)
  if x['status']!='PROFILE_EXECUTION_COMPLETE':break
 unique={}
 for profile in state['profiles']:
  for v in profile['mutants']:
   item=unique.setdefault(v['mutation_id'],dict(v,observed_statuses=[],observed_profiles=[]));item['observed_statuses']=sorted(set(item['observed_statuses']+[v['status']]));item['observed_profiles'].append(profile['label']);item['test_executed']=item['test_executed']or v['test_executed'];item['status']=item['observed_statuses'][0]if len(item['observed_statuses'])==1 else'MIXED_CONTEXT_STATUSES'
 state.update(unique_sites=list(unique.values()),unique_generated=len(unique),unique_completed_tests=sum(v['test_executed']for v in unique.values()),statuses=dict(collections.Counter(v['status']for v in unique.values())))
 old=J(E/'V2_B3_CURRENT_MUTATIONS.json');previous={v['mutation_id']:v for v in old['unique_sites']};state['site_set_exactly_previous255']=set(unique)==set(previous);state['previous_nonkill_transitions']=[{'mutation_id':key,'class':v['mutatedClass'],'method':v['mutatedMethod'],'previous_status':v['status'],'current_status':unique.get(key,{}).get('status','NOT_GENERATED'),'killing_test':unique.get(key,{}).get('killingTest')}for key,v in previous.items()if v['status']!='KILLED'];state['status']='BOUNDED_PROFILES_EXECUTED_WITH_EXPLICIT_RESIDUALS'if len(state['profiles'])==4 and all(x['status']=='PROFILE_EXECUTION_COMPLETE'for x in state['profiles'])else'PARTIAL_MUTATION_EXECUTION';state['source_inputs_unchanged']=before==inputs()
except Exception:state.update(status='ERROR',error=traceback.format_exc());traceback.print_exc()
finally:state['finished_utc']=now();save();(T/'done').write_text(state['status']);print('FINAL',state['status'],state.get('statuses'),flush=True)
