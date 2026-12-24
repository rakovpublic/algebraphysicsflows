#!/usr/bin/env python3
"""Current source/artifact integrity only; not original all-rule semantic acceptance.
Checks observed execution records and exact inputs. Does not rerun Java,maths,PIT,
prove physical premises,authenticate records or establish FINAL/fresh-clone status.
"""
from pathlib import Path
import argparse,json,hashlib,subprocess,collections,csv,functools
from concurrent.futures import ThreadPoolExecutor
R=Path(__file__).resolve().parents[2];E=R/'docs/audit/evidence/session101';checks=[]
def J(p):return json.loads(Path(p).read_text())
@functools.lru_cache(maxsize=None)
def sha(p):return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def check(name,ok,detail=''):checks.append({'id':name,'pass':bool(ok),'detail':detail})
def git(*args):return subprocess.check_output(['git','-C',str(R),*args],text=True).strip()
p=argparse.ArgumentParser();p.add_argument('--output',required=True);a=p.parse_args()
f=J(E/'V2_RESET_MAP_EXECUTION_R1.json');b=J(E/'V2_MUTATION_PREDICATE_BASELINE.json');agg=J(E/'V2_RESET_LATEST_TEST_AGGREGATE.json');s=J(E/'V2_RESET_ACCEPTED_INPUTS.json')
check('Maven.actual228',f['status']=='PASS_SCOPED'and f['maven_exit_code']==0 and f['totals']==dict(tests=228,failures=0,errors=0,skipped=0))
check('Maven.actual70',b['status']=='PASS'and b['exit_code']==0 and b['actual_tests']==dict(tests=70,failures=0,errors=0,skipped=0))
check('Maven.correct_module',f['module_root'].endswith('session101_v2/groupimp'))
for name,run in [('228',f),('70',b)]:check('Maven.unchanged.'+name,run['source_inputs_unchanged']and not run['before']['differs_from_commit']and not run['after']['differs_from_commit'])
for tree,path in [('production_tree','groupimp/src/main'),('test_tree','groupimp/src/test')]:check('Maven.current_'+tree,git('rev-parse','HEAD:'+path)==b['after'][tree]==s[tree])
check('Maven.production_identical_between_runs',f['after']['production_tree']==b['after']['production_tree'])
replaced=sum(int(x['tests'])for x in f['suites']if x['name']in {z['name']for z in b['suites']})
check('Maven.explicit_unique_aggregate',replaced==58 and agg['latest_unique_methods']==f['totals']['tests']-replaced+b['actual_tests']['tests']==240 and agg['unaffected_reused_methods']==170 and agg['all_other_inputs_byte_identical']and not agg['single_240_method_run_executed'])
# Full original-cohort file equality,except the explicitly reexecuted classes.
oldcommit=f['after']['commit'];allowed=set(agg['changed_test_files_only']);oldblobs={}
for entry in subprocess.check_output(['git','-C',str(R),'ls-tree','-rz',oldcommit,'--','groupimp']).split(b'\0'):
 if entry:
  header,name=entry.split(b'\t',1);oldblobs[name.decode()]=header.decode().split()[2]
for name,value in s['files'].items():
 if name not in allowed:check('reuse.original_blob.'+name,oldblobs.get(name)==value['git_blob'])
def matches(item):
 name,value=item;return name,sha(R/name)==value['sha256']
with ThreadPoolExecutor(max_workers=12)as pool:
 for name,ok in pool.map(matches,s['files'].items()):check('source.current_sha256.'+name,ok)
manifest=J(E/'V2_RESET_CURRENT_INDEPENDENT_MANIFEST.json');check('independent.nine_actual_profiles',manifest['status']=='PASS_SCOPED'and len(manifest['runs'])==9)
for run in manifest['runs']:
 script=Path(run['command'][1]).name;check('checker.sha256.'+script,sha(R/'tools/session101'/script)==run['checker_sha256']);check('checker.pass.'+script,run['exit_code']==0 and run['result'].get('failures',0)==0)
for name,h in manifest['raw_observations_sha256'].items():check('raw.sha256.'+name,sha(E/'V2_RESET_CURRENT_RAW'/name)==h)
for name in ['V2_RESET_MAP_INDEPENDENT_CURRENT.json','V2_RESET_STATE_INDEPENDENT_CURRENT.json','V2_RESET_SCOPED_MATH_CURRENT.json']:
 v=J(E/name);check('D.independent.'+name,v.get('failures',0)==0 and (v.get('validation_pass',True) is True) and v.get('status','PASS').startswith('PASS'))
ledger=J(E/'TASK_LEDGER_S101.json');rows=ledger['tasks'];check('ledger.exact170',[x['task_id']for x in rows]==['T'+str(i)for i in range(8231,8401)]);check('ledger.unique_assertions',len({x['assertion_id']for x in rows})==170)
for row in rows:
 payload={k:v for k,v in row.items()if k!='output_sha256'};check('ledger.hash.'+row['task_id'],hashlib.sha256(json.dumps(payload,sort_keys=True,ensure_ascii=False,separators=(',',':')).encode()).hexdigest()==row['output_sha256'])
check('ledger.work_counts',dict(collections.Counter(x['work_state']for x in rows))==ledger['current_work_state_counts'])
check('ledger.no_false_completion',not ledger['full_170_acceptance']and not ledger['session_complete']and not ledger['next_session_pointer_T8401_advanced'])
for task in ['T8265','T8267','T8299','T8313','T8327','T8337','T8338','T8371','T8387','T8389','T8390','T8393','T8394','T8400']:check('ledger.remaining_explicit.'+task,next(x for x in rows if x['task_id']==task)['work_state']!='VERIFIED')
raw=E/'V2_RESET_CURRENT_RAW'
for file in raw.rglob('*.json'):check('raw.shard_cap.'+str(file.relative_to(raw)),file.stat().st_size<=16*1024*1024)
cat=list(csv.DictReader((raw/'catalog.tsv').open(),delimiter='\t'));check('catalog.actual_unique5065',len(cat)==len({x['id']for x in cat})==5065);check('catalog.same_runtime_resource',sha(raw/'catalog.tsv')==sha(R/'groupimp/src/test/resources/mathematics/concrete-catalog.tsv'))
check('hygiene.no_tracked_monolith_pax',not git('ls-files','--','mathematics-coverage.json','pax_global_header'))
for filename in ['V2_RESET_CURRENT_MUTATIONS.json','V2_RESET_MUTATION_REPAIRS.json','V2_RESET_MUTATION_RESTORED.json']:
 mut=J(E/filename);check('PIT.not_all_area.'+filename,mut['T8390_all_area_acceptance']is False)
 unique={}
 for profile in mut['profiles']:
  for m in profile['mutants']:
   unique[m['mutation_id']]=m;check('PIT.source.'+filename+'.'+m['mutation_id'],sha(R/m['production_source'])==m['production_source_sha256']);check('PIT.executed.'+filename+'.'+m['mutation_id'],m['test_executed']==(int(m['numberOfTestsRun'])>0))
 check('PIT.generated.'+filename,mut['unique_generated']==len(unique));check('PIT.completed_tests.'+filename,mut['unique_completed_tests']==sum(m['test_executed']for m in unique.values()));check('PIT.statuses.'+filename,mut['statuses']==dict(collections.Counter(m['status']for m in unique.values())))
latest=J(E/'V2_RESET_MUTATION_RESTORED.json');check('PIT.latest_exact_test_tree',latest['source']['test_tree']==b['after']['test_tree']);check('PIT.latest_all_profiles_terminal',len(latest['profiles'])==2 and all(x['status']=='PROFILE_EXECUTION_COMPLETE'for x in latest['profiles']))
out=dict(profile='CURRENT_V2_INTEGRITY_ONLY_NOT_FULL_SEMANTIC_ACCEPTANCE',total=len(checks),passed=sum(x['pass']for x in checks),validation_pass=all(x['pass']for x in checks),checks=checks,full_acceptance=False,reruns_maths_Maven_or_PIT=False,native_physical_arrows_newly_closed=0,verifier_sha256=sha(Path(__file__)),accepted_source_manifest_sha256=sha(E/'V2_RESET_ACCEPTED_INPUTS.json'),current_ledger_sha256=sha(E/'TASK_LEDGER_S101.json'),known_contract_gaps=['source-native law/full reset/intended physical spatial leaf','occupancy-saturation type firewall/source-case classification','generic P7 candidate-family ideals/intertwiners/naturality','full positive physical fermionic module predicates','unified all-rule/lock/typed-graph semantic acceptance','current full requested regressions and FINAL/bundle/public fresh-clone fixpoint'])
Path(a.output).write_text(json.dumps(out,indent=2)+'\n');print('artifact integrity',out['passed'],'/',out['total'],'full_acceptance=false');raise SystemExit(0 if out['validation_pass']else 1)
