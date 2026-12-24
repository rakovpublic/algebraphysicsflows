#!/usr/bin/env python3
"""B3 artifact/source consistency, not a rerun or full semantic acceptance."""
from pathlib import Path
from concurrent.futures import ThreadPoolExecutor
import argparse,collections,csv,functools,hashlib,json,subprocess
R=Path(__file__).resolve().parents[2];E=R/'docs/audit/evidence/session101';checks=[]
def J(path):return json.loads(Path(path).read_text())
@functools.lru_cache(maxsize=None)
def sha(path):return hashlib.sha256(Path(path).read_bytes()).hexdigest()
def check(name,ok):checks.append({'id':name,'pass':bool(ok)})
def git(*args):return subprocess.check_output(['git','-C',str(R),*args],text=True).strip()
p=argparse.ArgumentParser();p.add_argument('--output',required=True);args=p.parse_args()
f=J(E/'V2_B3_FULL_MAVEN.json');s=J(E/'V2_B3_ACCEPTED_INPUTS.json')
check('Maven.single_actual258',f['status']=='PASS_SCOPED'and f['exit_code']==0 and f['totals']==dict(tests=258,failures=0,errors=0,skipped=0))
check('Maven.expected258',sum(f['expected_methods'].values())==258)
check('Maven.all_method_records',len({(x['name'],m)for x in f['suites']for m in x['methods']})==258)
check('Maven.actual_wrapper_and_test_goal',any(x.endswith('/session101_v2/tools/session101/maven101.sh')for x in f['command'])and f['command'][-1]=='test')
check('Maven.unchanged_inputs',f['source_inputs_unchanged']and not f['before']['differs_from_commit']and not f['after']['differs_from_commit'])
for key,path in [('production_tree','groupimp/src/main'),('test_tree','groupimp/src/test')]:check('source.current_'+key,git('rev-parse','HEAD:'+path)==f['after'][key]==s[key])
with ThreadPoolExecutor(max_workers=12)as pool:
 for name,ok in pool.map(lambda item:(item[0],sha(R/item[0])==item[1]['sha256']),s['files'].items()):check('source.sha256.'+name,ok)
manifest=J(E/'V2_B3_CURRENT_INDEPENDENT_MANIFEST.json');check('independent.nine_profiles',manifest['status']=='PASS_SCOPED'and len(manifest['runs'])==9)
count=0
for run in manifest['runs']:
 script=Path(run['command'][1]).name;v=run['result'];check('independent.checker_sha.'+script,sha(R/'tools/session101'/script)==run['checker_sha256']);check('independent.exit.'+script,run['exit_code']==0 and v.get('failures',0)==0);count+=v.get('checks',v.get('total',0))+v.get('new_checks',0)
check('independent.explicit_assertion_count',manifest['assertion_executions']==count)
for name,value in manifest['raw_observations_sha256'].items():check('raw.sha256.'+name,sha(E/'V2_B3_CURRENT_RAW'/name)==value)
for name in ['V2_B3_INDEPENDENT.json','V2_B3_SPECTRAL_INDEPENDENT.json','V2_B3_ALGEBRAIC_INDEPENDENT.json','V2_B3_POLYNOMIAL_INDEPENDENT.json','V2_B3_RESET_STATE_INDEPENDENT.json','V2_B3_SCOPED_MATH.json','V2_B3_SPECTRAL_BRIDGE_CONTROLS.json']:
 v=J(E/name);check('additional.pass.'+name,v.get('status','PASS').startswith('PASS')and not v.get('failures')and ('total'not in v or v['passed']==v['total']))
bridge=J(E/'V2_B3_SPECTRAL_INDEPENDENT.json');check('spectral.actual_verified_bridge',bridge['algebraic_certificate_verification']['passed']==bridge['algebraic_certificate_verification']['total']==247)
b=J(E/'V2_B3_INDEPENDENT.json');check('B3.actual19_independent245',b['assertions']==len(b['checks'])==245 and b['actual_cases']==19 and b['input_sha256']==sha(E/'V2_B3_OBSERVATIONS.json'))
check('B3.checker_current',b['checker_sha256']==sha(R/'tools/session101/check_b3_firewall101.py'))
source=J(E/'V2_B3_SOURCE_CLASSIFICATION.json')
for item in source['sources']:check('source_document.sha256.'+item['path'],sha(R/item['path'])==item['sha256'])
r=J(E/'V2_B3_REGRESSIONS.json');check('regression.current_all13',r['status']=='PASS_SCOPED_ALL13_CLASSES'and r['actual_unique_classes']==13 and r['actual_unique_methods']==116 and r['totals']==dict(tests=116,failures=0,errors=0,skipped=0))
check('regression.current_source_and_compiled',r['source_inputs_unchanged']and r['compiled_bytes_unchanged']and r['before']['production_tree']==f['after']['production_tree']and r['before']['test_tree']==f['after']['test_tree'])
m=J(E/'V2_B3_CURRENT_MUTATIONS.json');unique={}
for profile in m['profiles']:
 check('PIT.profile_terminal.'+profile['label'],profile['status']=='PROFILE_EXECUTION_COMPLETE'and profile['source_inputs_unchanged'])
 for item in profile['mutants']:
  unique.setdefault(item['mutation_id'],[]).append(item);check('PIT.source.'+item['mutation_id'],sha(R/item['production_source'])==item['production_source_sha256']);check('PIT.test_execution.'+item['mutation_id'],item['test_executed']==(int(item['numberOfTestsRun'])>0))
check('PIT.unique_site_count',m['unique_generated']==len(unique)>=80)
check('PIT.explicit_context_aggregation',len(m['unique_sites'])==len(unique)and m['statuses']==dict(collections.Counter(x['status']for x in m['unique_sites'])))
check('PIT.source_current',m['source']['production_tree']==f['after']['production_tree']and m['source']['test_tree']==f['after']['test_tree'])
check('PIT.no_false_all_area_acceptance',m['T8390_all_area_acceptance']is False and m['all_area_acceptance']is False)
ledger=J(E/'TASK_LEDGER_S101.json');rows=ledger['tasks'];check('ledger.exact170',[x['task_id']for x in rows]==['T'+str(i)for i in range(8231,8401)])
check('ledger.unique_assertions',len({x['assertion_id']for x in rows})==170)
for row in rows:
 value={k:v for k,v in row.items()if k!='output_sha256'};check('ledger.hash.'+row['task_id'],hashlib.sha256(json.dumps(value,sort_keys=True,ensure_ascii=False,separators=(',',':')).encode()).hexdigest()==row['output_sha256'])
check('ledger.work_counts',dict(collections.Counter(x['work_state']for x in rows))==ledger['current_work_state_counts'])
check('ledger.no_false_completion',not ledger['full_170_acceptance']and not ledger['session_complete']and not ledger['release_ready']and not ledger['next_session_pointer_T8401_advanced'])
for task in ['T8299','T8313','T8327','T8337','T8338','T8371','T8389','T8390','T8393','T8394','T8400']:check('ledger.remaining.'+task,next(x for x in rows if x['task_id']==task)['work_state']!='VERIFIED')
raw=E/'V2_B3_CURRENT_RAW';catalog=list(csv.DictReader((raw/'catalog.tsv').open(),delimiter='\t'));check('catalog.actual5066',len(catalog)==len({x['id']for x in catalog})==5066)
check('catalog.same_resource',sha(raw/'catalog.tsv')==sha(R/'groupimp/src/test/resources/mathematics/concrete-catalog.tsv'))
check('hygiene.no_tracked_pax_monolith',not git('ls-files','--','mathematics-coverage.json','pax_global_header'))
out={'profile':'B3_CURRENT_SOURCE_ARTIFACT_CONSISTENCY_NOT_FULL_SEMANTIC_ACCEPTANCE','total':len(checks),'passed':sum(x['pass']for x in checks),'validation_pass':all(x['pass']for x in checks),'checks':checks,'full_acceptance':False,'reruns_Maven_maths_or_PIT':False,'verifier_sha256':sha(Path(__file__)),'native_physical_arrows_newly_closed':0};Path(args.output).write_text(json.dumps(out,indent=2)+'\n');print('B3 artifact integrity',out['passed'],'/',out['total']);raise SystemExit(0 if out['validation_pass']else 1)
