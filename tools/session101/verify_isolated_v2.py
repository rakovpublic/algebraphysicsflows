#!/usr/bin/env python3
"""Verify isolated v2 evidence/bytes. NOT the full 170-task semantic/release gate.
Re-runs no Java or exact mathematics: those executions have separate bound records.
Works in the committed tree and the scoped source ZIP; historical results are not new runs.
"""
from pathlib import Path
import argparse, collections, hashlib, json, subprocess
R=Path(__file__).resolve().parents[2]
E=R/'docs/audit/evidence/session101'
def load(name):return json.loads((E/name).read_text())
def digest(b):return hashlib.sha256(b).hexdigest()
checks=[]
def check(name,ok):checks.append((name,bool(ok)))
def verify():
    m=load('V2_SOURCE_MANIFEST.json')
    for name,item in m['files'].items():
        p=R/name
        check('tested_source_bytes.'+name,p.is_file() and digest(p.read_bytes())==item['sha256'])
    ledger=load('TASK_LEDGER_S101.json');rows=ledger['tasks']
    check('ledger.exact170',[r['task_id'] for r in rows]==['T'+str(i) for i in range(8231,8401)])
    check('ledger.unique_assertions',len({r['assertion_id'] for r in rows})==170)
    check('ledger.no_completion',ledger['complete_170_task_acceptance'] is False)
    for row in rows:
        data={k:v for k,v in row.items() if k!='output_sha256'}
        check('ledger.bound.'+row['task_id'],row['output_sha256']==digest(json.dumps(data,sort_keys=True,ensure_ascii=False,separators=(',',':')).encode()))
    a=load('V2_MAVEN_EXECUTION.json')
    check('Maven.exit_zero',a['maven_exit_code']==0)
    check('Maven.fresh140',a['totals']=={'tests':140,'failures':0,'errors':0,'skipped':0})
    check('Maven.unchanged_actual_inputs',a['source_inputs_unchanged'] and not a['before']['differs_from_commit'] and not a['after']['differs_from_commit'])
    check('Maven.manifest_binding',m['aggregate_sha256']==a['before']['aggregate_sha256'])
    check('Maven.isolated_branch',a['branch']=='session101_v2' and '/.worktrees/session101_v2/groupimp' in a['cwd'])
    check('Maven.not_manual_javac',a['command'][0]=='bash' and a['command'][1].endswith('/tools/session101/maven101.sh') and a['command'][-1]=='test')
    check('Maven.not_full_acceptance',not a['full_170_acceptance'] and a['CI']=='CI_NOT_RUN')
    if (R/'.git').exists():
        for key,path in [('production_tree','groupimp/src/main'),('test_tree','groupimp/src/test')]:
            tree=subprocess.check_output(['git','-C',str(R),'rev-parse','HEAD:'+path],text=True).strip()
            check('Git.current_tested_'+key,tree==a['before'][key])
    prompts={'SESSION101_PROMPT_T8231-T8400_SOL61.md':a['prompt_sha256'],'SESSION101_SOL61_EXECUTION_PROTOCOL.md':a['protocol_sha256']}
    for name,h in prompts.items():check('prompt.exact_bytes.'+name,digest((R/'docs/prompts'/name).read_bytes())==h)
    total=0
    raw_files={'MATRICES':'V2_P7_MATRIX_OBSERVATIONS.json','PATH':'V2_P7_PATH_OBSERVATIONS.json','ORIENTATION':'V2_P7_ORIENTATION_OBSERVATIONS.json','TRANSPORTERS':'V2_P7_TRANSPORTER_OBSERVATIONS.json'}
    for kind,raw in raw_files.items():
        d=load('V2_P7_'+kind+'_INDEPENDENT.json');total+=d['checks']
        check('independent.raw_binding.'+kind,d['input_sha256']==digest((E/raw).read_bytes()))
        check('independent.no_failures.'+kind,d['failures']==0 and d['checks']>0)
        check('independent.not_expected_value_oracle.'+kind,not d.get('uses_Java_expected_values',False))
        check('independent.no_full_acceptance.'+kind,not d['full_170_acceptance'])
    check('independent.exact17173',total==17173)
    comparison=load(raw_files['TRANSPORTERS'])['certificate']
    check('no_winner_or_physical_promotion',all(comparison[k] is False for k in ['winner_selected','fallback_used','native_physical_connection_derived']))
    fold=next(c for c in comparison['candidates'] if c['name']=='FOLD')['rows']
    check('fold.all129_addresses',len(fold)==129 and len({tuple(r['edge_address']) for r in fold})==129)
    check('fold.only_two_raw_targets',sum(r['raw_target_matches'] for r in fold)==2)
    check('fold.conjugacy_positive_evidence',all(r.get('algebra_conjugacy') is True and r.get('root_coordinate_action') for r in fold if r['raw_target_matches']))
    pit=load('V2_PRODUCTION_MUTATIONS.json');mutants=pit['mutants'];statuses=collections.Counter(x['status'] for x in mutants)
    check('PIT.actual_retry_exit_zero',pit['Maven_exit_code']==0 and pit['baseline_passed_on_retry'])
    check('PIT.first_failure_preserved',pit['first_attempt']['Maven_exit_code']==1 and pit['first_attempt']['executed']==0)
    check('PIT.generated103',len(mutants)==pit['generated']==103)
    check('PIT.executed99_not_uncovered',sum(int(x['numberOfTestsRun'])>0 for x in mutants)==pit['executed']==99 and pit['executed']>=80)
    check('PIT.statuses',dict(statuses)==pit['statuses']=={'KILLED':95,'SURVIVED':4,'NO_COVERAGE':4})
    identity=lambda x:(x['mutatedClass'],x['mutatedMethod'],x['methodDescription'],x['mutator'],tuple(x['indexes']),tuple(x['blocks']))
    check('PIT.unique_identities',len({identity(x) for x in mutants})==103)
    check('PIT.production_tree',pit['production_tree']==a['before']['production_tree'])
    check('PIT.limits_honest',not pit['input_cases_are_production_mutants'] and not pit['T8390_all_area_acceptance'])
    for x in mutants:check('PIT.source_bound.'+x['id'],digest((R/x['production_source']).read_bytes())==x['production_source_sha256'])
    catalog=(R/'groupimp/src/test/resources/mathematics/concrete-catalog.tsv').read_text().splitlines()
    ids=[line.split('\t')[0] for line in catalog[1:]]
    check('catalog.actual5052',len(ids)==5052 and len(set(ids))==5052)
    for name in ['p7-transporter-comparison','p7-path-presentation','p7-orientation-system']:check('catalog.registered.'+name,'LocalCarrierAtlas.'+name in ids)
    c=load('CHECKPOINT_STATE_S101.json')
    check('checkpoint.isolated',c['v2_recovery']['branch']=='session101_v2')
    check('checkpoint.not_release_ready',c['v2_recovery']['release_ready'] is False and c['v2_recovery']['session_complete'] is False)
    check('checkpoint.no_unfinished_background_jobs',c['v2_recovery']['active_jobs']==[])
    failed=[name for name,ok in checks if not ok]
    return {'profile':'SCOPED_ISOLATED_V2_ARTIFACT_AND_PROVENANCE_VERIFIER_NOT_FULL_170_ACCEPTANCE','passed':len(checks)-len(failed),'total':len(checks),'validation_pass':not failed,'failed_checks':failed,'production_tree':a['before']['production_tree'],'test_tree':a['before']['test_tree'],'independent_checks':total,'session_complete':False,'release_ready':False,'native_physical_common_origin_closed':False,'CI':'CI_NOT_RUN','scope_limit':'Does not implement/revalidate uncompleted source-law, arbitrary candidate-family ideals, Q/A3/family/fermion, all-rule/all-area mutation, full historical regression or bundle/public fresh-clone release gates.'}
if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('--output',required=True);args=p.parse_args();out=verify();Path(args.output).write_text(json.dumps(out,indent=2)+'\n');print(('PASS' if out['validation_pass'] else 'FAIL'),out['passed'],'/',out['total'],'scoped artifact checks; full170 acceptance false');raise SystemExit(0 if out['validation_pass'] else 1)
