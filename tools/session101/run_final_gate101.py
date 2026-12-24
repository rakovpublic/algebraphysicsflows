#!/usr/bin/env python3
"""Final-H execution only. Orchestrates existing Maven/checkers; contains no mathematical engine."""
import argparse,collections,fcntl,hashlib,json,os,re,resource,shutil,signal,subprocess,sys,time,traceback
import xml.etree.ElementTree as ET
from pathlib import Path
from unified_verification101 import run_checker
R=Path(__file__).resolve().parents[2]
E=R/'docs/audit/evidence/session101'
B=Path('/tmp/s101v2-isolated/build')
W=Path('/tmp/s101v2-final-gate')

def sha(p):return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def load(p):return json.loads(Path(p).read_text())
def put(p,v):
 p=Path(p);p.parent.mkdir(parents=True,exist_ok=True);t=p.with_suffix(p.suffix+'.pending');t.write_text(json.dumps(v,indent=2)+'\n');t.replace(p)
def git(*a):return subprocess.check_output(['git','-C',str(R),*a],text=True).strip()
def digest(v):return hashlib.sha256(json.dumps(v,sort_keys=True,separators=(',',':')).encode()).hexdigest()
def snapshot():
 paths=git('ls-files','--','groupimp/pom.xml','groupimp/src').splitlines()
 return {'commit':git('rev-parse','HEAD'),'production_tree':git('rev-parse','HEAD:groupimp/src/main'),'test_tree':git('rev-parse','HEAD:groupimp/src/test'),'files':{p:sha(R/p) for p in paths}}
def execution_source_drift(before,after,raw):
 """Only a regenerated catalog is non-executable;never waive a Java/pom/other input change."""
 changed={p for p in set(before)|set(after) if before.get(p)!=after.get(p)}
 if not changed:return {}
 catalog='groupimp/src/test/resources/mathematics/concrete-catalog.tsv'
 if changed!={catalog}:raise AssertionError('executable or non-catalog source changed: '+str(sorted(changed)))
 if (R/catalog).read_text(encoding='utf-8-sig')!=(Path(raw)/'catalog.tsv').read_text(encoding='utf-8-sig'):raise AssertionError('regenerated catalog differs from actual compiled registry export')
 return {catalog:{'executed_snapshot_sha256':before[catalog],'regenerated_sha256':after[catalog],'scope':'generated registry descriptor only;all Java,pom and other source bytes unchanged;whole test tree NOT claimed identical'}}
def selectors(scope):
 paths=sorted((R/'groupimp/src/test/java/mathematics/jordan').glob('*Test.java'))
 regression=lambda n:re.fullmatch(r'Session(?:8[89]|9[0-9]|100)CriticalDerivationTest',n) is not None
 selected=[]
 for p in paths:
  n=p.stem
  focused=n.startswith(('Session101','P7','Reset','Polynomial','Fermionic','Spectral')) or n in {'SST100StrongContractTest','QueueMutationBoundaryTest','OccupancyFirewallClassificationTest','NativeTransitionAndResetTest','LocalQueueEventTest','CrossStreamIntegrationTest','AlgebraicSpectralFlagTest','SpatialSpectralFlagTest','SuppliedFiniteSpectralCertificateTest','Session95IntertwinerStreamingTest'}
  if (scope=='focused' and focused) or (scope=='regressions' and regression(n)):selected.append('mathematics.jordan.'+n)
 if scope=='focused':
  contract=load(E/'V2_B6_GOVERNANCE_CONTRACT.json')
  for row in contract['coverage']:
   for branch in ('positive_contract_methods','negative_contract_methods'):
    for ref in row[branch]:
     cls=ref.split('#',1)[0]
     if not (R/('groupimp/src/test/java/'+cls.replace('.','/')+'.java')).is_file():raise AssertionError('runtime rule/lock method class missing: '+cls)
     if cls not in selected:selected.append(cls)
 if scope=='regressions' and len(selected)!=13:raise AssertionError('all established S88-S100 regression classes required')
 if not selected:raise AssertionError('no vacuous Maven selection')
 return selected

def execute(command,cwd,log,timeout,record,save,env=None,allow_failure=False):
 record.update(command=[str(x) for x in command],cwd=str(cwd),started_utc=time.strftime('%Y-%m-%dT%H:%M:%SZ',time.gmtime()))
 start=time.monotonic();save()
 with Path(log).open('w') as stream:
  child=subprocess.Popen(command,cwd=cwd,stdout=stream,stderr=subprocess.STDOUT,start_new_session=True,env=env)
  record['owned_child_pid']=child.pid;save()
  try:record['exit_code']=child.wait(timeout=timeout)
  except subprocess.TimeoutExpired:
   os.killpg(child.pid,signal.SIGTERM)
   try:child.wait(timeout=20)
   except subprocess.TimeoutExpired:os.killpg(child.pid,signal.SIGKILL);child.wait()
   record.update(exit_code=child.returncode,resource_limit='explicit wall-time budget')
 record.pop('owned_child_pid',None);record.update(elapsed_seconds=round(time.monotonic()-start,3),log_sha256=sha(log),log=str(log));save()
 record['maxrss_kib_reported_by_getrusage_children']=resource.getrusage(resource.RUSAGE_CHILDREN).ru_maxrss
 if record['exit_code']!=0 and not allow_failure:raise RuntimeError('nonzero execution;see '+str(log))

def maven(a,state,save,work):
 before=snapshot();state['source']=before
 if not (R/'groupimp/target').is_symlink() or (R/'groupimp/target').resolve()!=B:raise AssertionError('own private target symlink required')
 chosen=a.selector.split(',') if a.selector else selectors(a.scope)
 state.update(scope=a.scope,selection_complete=a.selector is None,selectors=chosen)
 props={'p7.observations':'matrices.json','p7.path.observations':'paths.json','p7.orientation.observations':'orientation.json','p7.transporter.observations':'transporters.json','p7.q.observations':'q-equalisers.json','p7.family.observations':'frame-family.json','p7.qdescent.observations':'joint','p7.catalog.observations':'catalog.tsv','fermionic.observations':'fermionic','cross.stream.observations':'cross-stream.json','s101.b3.observations':'b3-observations.json','session101.current.output':'current-flow-raw','session101.intertwiner.output':'addressed-intertwiner-raw','session101.rankAdmission.output':'session101-rank-admission','p7.a3.observations':'a3-prerequisites.json','p7.carrier.observations':'intrinsic-carrier.json'}
 names=set(props.values())|{'session101-spectral-observations.jsonl','session101-algebraic-observations.jsonl','session101-reset-state-observations.jsonl','session101-queue-observations.jsonl','session101-history-observations.jsonl','session101-v2-polynomial-reset.jsonl','session101-b6-semantic-observations.jsonl','session101-b6-corrupted-state.json','session101-b7-fermionic','session101-b8-spectral','session101-b9-reset-records','session101-b11-polynomial-modules'}
 if a.scope=='focused' and a.selector is None:
  for name in names:
   path=B/name
   if path.is_dir():shutil.rmtree(path)
   elif path.exists():path.unlink()
 cmd=['bash',str(R/'tools/session101/maven101.sh'),'-B','-Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2','-Dstyle.color=never','-DargLine=-Xmx1024m','-Dtest='+','.join(chosen)]+['-D'+k+'='+str(B/v) for k,v in props.items()]+(['clean'] if a.clean else [])+['test']
 reports=B/'surefire-reports'
 for path in reports.glob('TEST-*.xml'):path.unlink()
 env=dict(os.environ,MAVEN_OPTS='-Xmx512m');execute(cmd,R/'groupimp',work/'maven.log',a.timeout,state,save,env,allow_failure=True)
 suites=[]
 for p in sorted((B/'surefire-reports').glob('TEST-*.xml')):
  x=ET.parse(p).getroot()
  if x.get('name') not in chosen:continue
  suites.append({'name':x.get('name'),**{k:int(x.get(k,0)) for k in ('tests','failures','errors','skipped')},'methods':[t.get('name') for t in x.findall('testcase')],'problems':[{'method':t.get('name'),'kind':v.tag,'message':v.get('message'),'text':(v.text or '')[-2500:]} for t in x.findall('testcase') for v in t if v.tag in ('failure','error')],'xml_sha256':sha(p)})
 state['suites']=suites;state['totals']={k:sum(s[k] for s in suites) for k in ('tests','failures','errors','skipped')}
 state['actual_unique_methods']=len({(s['name'],m) for s in suites for m in s['methods']})
 if state['exit_code']!=0 or {s['name'] for s in suites}!=set(chosen) or not state['totals']['tests'] or any(state['totals'][k] for k in ('failures','errors','skipped')):raise AssertionError('missing,failed,errored or skipped selected Maven tests')
 if snapshot()['files']!=before['files']:raise AssertionError('Java/pom source changed during Maven')
 compiled={str(p.relative_to(B)):sha(p) for folder in ('classes','test-classes') for p in (B/folder).rglob('*.class')}
 if not compiled:raise AssertionError('no compiled classes')
 state.update(source_inputs_unchanged=True,compiled_manifest_sha256=digest(compiled),compiled_classes=len(compiled))
 if a.scope=='focused' and a.selector is None:
  frozen=E/('V2_FINAL_RAW_'+before['production_tree'][:10]+'_'+before['test_tree'][:10]);frozen.mkdir(exist_ok=True);exports={}
  for name in sorted(names):
   src=B/name
   if not src.exists():raise AssertionError('required current Java export missing: '+name)
   leaves=[src] if src.is_file() else sorted(p for p in src.rglob('*') if p.is_file())
   if not leaves:raise AssertionError('empty actual export directory: '+name)
   for leaf in leaves:
    rel=leaf.relative_to(B);dst=frozen/rel;dst.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(leaf,dst);exports[str(rel)]={'sha256':sha(dst),'bytes':dst.stat().st_size}
  binding={'source_commit':before['commit'],'production_tree':before['production_tree'],'test_tree':before['test_tree'],'java_pom_digest':digest(before['files']),'directory':str(frozen.relative_to(R)),'files':exports,'raw_observations_not_expected_answers':True}
  put(E/'V2_FINAL_EXPORTS.json',binding);state['export_binding_sha256']=sha(E/'V2_FINAL_EXPORTS.json');state['frozen_exports']=binding['directory']

def independent(a,state,save,work):
 before=snapshot();state['source']=before;binding=load(E/'V2_FINAL_EXPORTS.json');raw=R/binding['directory'];state['export_binding_sha256']=sha(E/'V2_FINAL_EXPORTS.json')
 focused=load(E/'V2_FINAL_MAVEN_FOCUSED.json')
 if binding['java_pom_digest']!=digest(focused['source']['files']):raise AssertionError('raw epoch differs from its actual focused-source snapshot')
 state['generated_resource_drift']=execution_source_drift(focused['source']['files'],before['files'],raw)
 raw_hashes={p:v['sha256'] for p,v in binding['files'].items()}
 if any(sha(raw/p)!=h for p,h in raw_hashes.items()):raise AssertionError('frozen actual raw observation changed')
 template=load(E/'V2_B6_UNIFIED_INPUTS.json')['checkers'];specs=[]
 for old in template:
  spec=dict(old);args=[]
  for x in old['arguments']:
   if x=='{output}' or x.startswith('--'):args.append(x)
   elif x.endswith('V2_B6_FRESH_RAW'):args.append(str(raw))
   else:args.append(str(raw/Path(x).name))
  spec['arguments']=args;specs.append(spec)
 extras=[('fermionic-input-absence','--observations','session101-b7-fermionic'),('supplied-finite-spectral','--observations','session101-b8-spectral'),('reset-component-records','--observations','session101-b9-reset-records'),('polynomial-constraint-modules','--observations','session101-b11-polynomial-modules'),('reset-rank-admission','--observations','session101-rank-admission/cases.json'),('current-flow-structure','--input','current-flow-raw'),('p7-addressed-intertwiners','--input','addressed-intertwiner-raw')]
 for name,flag,path in extras:specs.append({'id':name,'script':'tools/session101/check_independent101.py','arguments':['--profile',name,flag,str(raw/path)]+(['--matrices',str(raw/'matrices.json')] if name=='p7-addressed-intertwiners' else [])+['--output','{output}']})
 state['required_profiles']=[s['id'] for s in specs];state['runs']=[];state['checker_sha256']={str(p.relative_to(R)):sha(p) for p in (R/'tools/session101').glob('*.py')};save()
 for spec in specs:
  print('CHECK',spec['id'],flush=True);entry=run_checker(R,spec,work,a.timeout);state['runs'].append(entry);save()
 if snapshot()['files']!=before['files']:raise AssertionError('Java/pom source changed during independent checks')
 if any(sha(raw/p)!=h for p,h in raw_hashes.items()):raise AssertionError('actual raw observations changed during independent verification')
 state.update(completed_profiles=len(specs),assertion_executions_reported=sum(x['assertion_executions_reported'] for x in state['runs']),source_inputs_unchanged=True,uses_Java_expected_values=False)

def controls(a,state,save,work):
 state['source']=snapshot()
 binding=load(E/'V2_FINAL_EXPORTS.json');raw=R/binding['directory']
 focused=load(E/'V2_FINAL_MAVEN_FOCUSED.json')
 if binding['java_pom_digest']!=digest(focused['source']['files']):raise AssertionError('controls require their actual focused raw epoch')
 state['generated_resource_drift']=execution_source_drift(focused['source']['files'],state['source']['files'],raw)
 commands=[['test_p7_family_controls101.py',str(B/'transporters.json')],['test_p7_geometry_controls101.py',str(B/'transporters.json'),str(B/'matrices.json')],['test_p7_intertwiner_controls101.py',str(B/'addressed-intertwiner-raw'),str(B/'matrices.json')],['test_p7_holonomy_controls101.py',str(B/'matrices.json')],['test_current_flow_controls101.py',str(B/'current-flow-raw')],['test_polynomial_module_controls101.py','--final-gate'],['test_reset_component_controls101.py','--final-gate'],['test_reset_rank_admission_controls101.py'],['test_b8_spectral_controls101.py'],['test_b7_input_absence101.py'],['test_maven_launcher101.py'],['test_final_contract101.py','--final-gate','--mutations-output',str(work/'release-mutations.json')]]
 state['runs']=[]
 for i,c in enumerate(commands):
  c=[x.replace(str(B),str(raw)) for x in c];row={'script':c[0],'script_sha256':sha(R/'tools/session101'/c[0])};state['runs'].append(row);env=dict(os.environ,SESSION101_RANK_ADMISSION_RAW=str(raw/'session101-rank-admission/cases.json'),S101_B7_OBSERVATIONS=str(raw/'session101-b7-fermionic'),S101_B8_OBSERVATIONS=str(raw/'session101-b8-spectral'),S101_B9_OBSERVATIONS=str(raw/'session101-b9-reset-records'),S101_B11_OBSERVATIONS=str(raw/'session101-b11-polynomial-modules'));execute([sys.executable,'-B',str(R/'tools/session101'/c[0])]+c[1:],R,work/(str(i)+'.log'),a.timeout,row,save,env)
 state.update(input_controls_are_production_mutants=False,completed_scripts=len(commands),release_verifier_source_mutations=load(work/'release-mutations.json'))
 if snapshot()['files']!=state['source']['files']:raise AssertionError('controls changed Java/pom source')

def mutations(a,state,save,work):
 state['source']=snapshot();state['campaign_isolation']='eight sequential own Maven/JVM profiles;all original test classes retained;disjoint production class targets';state['prior_monolithic_attempt']='39 baseline failures before mutation;no mutants counted;isolated SpectralFlag diagnostic passed;cause not asserted without exception evidence';campaign=work/'pit'
 execute(['bash',str(R/'tools/session101/mutations101.sh')],R/'groupimp',work/'mutations.log',a.timeout,state,save,dict(os.environ,MAVEN_OPTS='-Xmx512m -Dmaven.repo.local=/tmp/ccdr-java-toolchain/m2',S101_PIT_CAMPAIGN_DIR=str(campaign)))
 saved=E/'V2_FINAL_PIT_XML';saved.mkdir(exist_ok=True);state['profile_reports']=[]
 for profile in ('spectral','queue','reset','p7','fermion','legacy','current','gate'):
  target=saved/(profile+'.xml');shutil.copyfile(campaign/profile/'mutations.xml',target);state['profile_reports'].append({'profile':profile,'path':str(target.relative_to(R)),'sha256':sha(target)})
 p=saved/'mutations.xml';shutil.copyfile(campaign/'mutations.xml',p);state['xml_path']=str(p.relative_to(R));state['xml_sha256']=sha(p);rows=[]
 for e in ET.parse(p).getroot().findall('mutation'):
  row=dict(e.attrib);row.update({k:e.findtext(k) for k in ('mutatedClass','mutatedMethod','methodDescription','mutator','killingTest','description')});row['indexes']=[int(x.text) for x in e.findall('indexes/index')];row['blocks']=[int(x.text) for x in e.findall('blocks/block')];source='groupimp/src/main/java/'+row['mutatedClass'].split('$')[0].replace('.','/')+'.java';row['production_source_sha256']=sha(R/source);row['mutation_id']=digest({k:row[k] for k in ('production_source_sha256','mutatedClass','mutatedMethod','methodDescription','mutator','indexes','blocks')});rows.append(row)
 if len({x['mutation_id'] for x in rows})!=len(rows):raise AssertionError('duplicate production mutant identities')
 state.update(mutants=rows,statuses=dict(collections.Counter(x['status'] for x in rows)),unique_generated=len(rows),executed=sum(int(x.get('numberOfTestsRun') or 0)>0 for x in rows),pit_killed=sum(x['status']=='KILLED' for x in rows),assertion_kill_subclassification='NOT_INFERRED_FROM_PIT_STATUS',input_cases_count_as_mutants=False)
 if snapshot()['files']!=state['source']['files']:raise AssertionError('mutations changed source')
 if state['executed']<80:raise AssertionError('fewer than80 actually executed unique production mutants')
 state['source_inputs_unchanged']=True

def main(argv=None):
 p=argparse.ArgumentParser();p.add_argument('--phase',choices=['maven','independent','controls','mutations'],required=True);p.add_argument('--scope',choices=['focused','regressions'],default='focused');p.add_argument('--selector');p.add_argument('--clean',action='store_true');p.add_argument('--timeout',type=int,default=3600);p.add_argument('--final-gate',action='store_true');a=p.parse_args(argv)
 if not a.final_gate:p.error('all execution is deferred until explicit final H;--final-gate required')
 W.mkdir(parents=True,exist_ok=True);lock=(W/'controller.lock').open('a+');fcntl.flock(lock,fcntl.LOCK_EX|fcntl.LOCK_NB)
 if subprocess.run(['git','-C',str(R),'diff','--quiet','HEAD','--','groupimp/pom.xml','groupimp/src']).returncode:raise AssertionError('commit Java/pom implementation before final execution')
 label=a.phase+('-'+a.scope if a.phase=='maven' else '');existing=list(W.glob(label+'-attempt-*'));work=W/(label+'-attempt-'+str(len(existing)+1));work.mkdir();record=E/('V2_FINAL_'+label.upper().replace('-','_')+'.json');state={'schema':'Session101FinalGate-v1','phase':a.phase,'status':'RUNNING','controller_sha256':sha(__file__),'full_170_acceptance':False,'CI':'CI_NOT_RUN','work':str(work)}
 def save():put(record,state)
 save()
 try:globals()[a.phase](a,state,save,work);state['status']='PASS_SCOPED_CURRENT_SOURCE'
 except Exception as error:state.update(status='FAIL_OR_INCOMPLETE',error_type=type(error).__name__,error=str(error),traceback=traceback.format_exc());traceback.print_exc()
 finally:save();put(work/'receipt.json',state);(work/'done').write_text(state['status']);print(state['status'],flush=True)
 return 0 if state['status']=='PASS_SCOPED_CURRENT_SOURCE' else 1
if __name__=='__main__':raise SystemExit(main())
