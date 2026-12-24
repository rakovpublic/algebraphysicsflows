#!/usr/bin/env python3
"""S101 scoped artifact/source verifier, NOT a Java runtime or full-session acceptance verifier.
Exit 0 means the explicitly enumerated scope passed; full_acceptance remains false.
Recorded real Maven/PIT artifacts are checked; this verifier itself runs neither Java nor mutants.
Historical artifacts remain immutable inputs, not new test runs.
"""
import sys as _profile_sys
if __name__ == '__main__' and any(a == '--profile' or a.startswith('--profile=') for a in _profile_sys.argv[1:]):
    _args=_profile_sys.argv[1:]
    _selected=next((a.split('=',1)[1] for a in _args if a.startswith('--profile=')),None)
    if _selected is None and '--profile' in _args:_selected=_args[_args.index('--profile')+1]
    if _selected=='final-contracts':
        from verify_final_contract101 import main as _current_main
    else:
        from governance_verification101 import main as _current_main
    raise SystemExit(_current_main())

from pathlib import Path
import json,hashlib,re,sys,argparse,base64,xml.etree.ElementTree as ET
R=Path(__file__).resolve().parents[2];E=R/'docs/audit/evidence/session101';checks=[]
def sha(x):return hashlib.sha256(x).hexdigest()
def J(p):return json.loads(p.read_text())
def check(k,v,d=''):checks.append({'id':k,'pass':bool(v),'detail':str(d)})
pre=J(E/'PREFLIGHT_S101.json');a=pre['s100_inventory'];b=pre['public_inventory']
check('preflight.missing_recomputed',sorted(set(a)-set(b))==pre['missing_paths'])
check('preflight.extra_recomputed',sorted(set(b)-set(a))==pre['extra_paths'])
check('preflight.content_recomputed',sorted(p for p in a.keys()&b.keys() if a[p]['blob']!=b[p]['blob'])==pre['content_regressions'])
check('preflight.modes_recomputed',sorted(p for p in a.keys()&b.keys() if a[p]['mode']!=b[p]['mode'])==pre['mode_changes'])
check('preflight.same_Java_subtree',pre['public_groupimp']=='e21fc48b835d257fa826977eae2c585e74caf667')
for f in ['mathematics-coverage.json','pax_global_header']:check('hygiene.absent.'+f,not (R/f).exists())
for f in pre['missing_paths']:check('hygiene.restored.'+f,(R/f).is_file())
migration=J(E/'COVERAGE_MIGRATION_S101.json')
for f in pre['content_regressions']:
    data=(R/f).read_bytes()
    if f in migration['regenerated']:
        m=migration['regenerated'][f]
        check('hygiene.restored_then_regenerated.'+f,m['restored_prereg_blob']==a[f]['blob'] and m['current_sha256']==sha(data) and m['reason'] in ['RUNTIME_REGISTRY_REGENERATED_AFTER_41_PASS_MAVEN_TESTS','RUNTIME_REGISTRY_REGENERATED_AFTER_93_PASS_MAVEN_TESTS','RUNTIME_REGISTRY_REGENERATED_AFTER_103_PASS_MAVEN_TESTS','RUNTIME_REGISTRY_REGENERATED_AFTER_112_PASS_MAVEN_TESTS'])
    else:
        check('hygiene.restored_content.'+f,hashlib.sha1(b'blob '+str(len(data)).encode()+b'\0'+data).hexdigest()==a[f]['blob'])
src=R/'groupimp/src/main/java/mathematics/topology'
occ=(src/'OccupancySelectionTheory.java').read_text();bridge=(src/'S100SystemBridge.java').read_text();cas=(src/'CompactificationCascadeTheory.java').read_text();res=(src/'S100Results.java').read_text();event=(src/'EventResults.java').read_text()
for x in ['FRAME_AND_TENSOR_ABSENT','SOURCE_FRAME_DATA_ABSENT','OCCUPANCY_TENSOR_ABSENT']:check('source.absence_branch.'+x,x in occ and x in res)
check('source.frame_shape_guard','frame.length != g.length' in occ)
check('source.frame_unit_guard','if (!on) throw MathFailure.invalid' in occ)
check('source.equality_branch','attains ? " = lambda_min " : " > lambda_min "' in occ)
check('source.no_prestate_fallback','o[0] == null ? s :' not in bridge)
check('source.transport_absence_typed','RESET_TRANSPORT_NOT_DERIVED' in bridge and 'RESET_TRANSPORT_NOT_DERIVED' in event)
check('source.post_tangency_separate','post_fold_tangency_preserved' in bridge and '.put("transport_derived", false)' in bridge)
check('source.uniform_comparator_provenance','DerivationProvenance.EXTERNAL_COMPARATOR' in bridge and 'UNIFORM_BOX_COMPARATOR' in bridge)
check('source.bridge_tie_guard','if (tie) throw MathFailure.invalid' in bridge)
check('source.no_shortest_helper_calls','shortest(' not in bridge and 'shortest(' not in cas)
check('source.no_hidden_true_queue',not re.search(r'burst\([^;]*,\s*true\)',cas))
check('source.no_tie_first_choice','no branch selected"; break;' in cas)
check('source.history_rejects_missing_policy','throw MathFailure.invalid("QUEUE_SEMANTICS_ABSENT' in cas)
check('source.candidate_word_not_events','.put("events", Collections.emptyList()).put("q_burst", 0)' in cas)
check('source.no_field_content_equivalence_overclaim','HARD_CORE_INDISTINGUISHABLE' not in cas and 'FIELD_CONTENT_EQUAL' in cas and 'FIELD_CONTENT_EQUAL' in res)
check('source.no_timing_instruction','immediate iff f < phi' not in cas and 'SCALAR_THRESHOLD_TRICHOTOMY' in cas)
check('source.no_finality_claim','native_finality_derived", false' in cas)
pipe=(R/'groupimp/src/main/java/mathematics/jordan/Session100Pipeline.java').read_text()
check('source.pipeline_no_history_fabrication','s.add(e("cascade-history"' not in pipe)
# Lexical delimiter sanity is useful but is not Java syntax/type checking.
paths=[src/x for x in ['OccupancySelectionTheory.java','S100Results.java','S100SystemBridge.java','EventResults.java','CompactificationCascadeTheory.java']]+[R/'groupimp/src/main/java/mathematics/jordan/Session100Pipeline.java',R/'groupimp/src/test/java/mathematics/jordan/Session101SafeguardsTest.java',R/'groupimp/src/test/java/mathematics/jordan/Session100CriticalDerivationTest.java']
for p in paths:
    text=p.read_text();clean=re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|/\*.*?\*/|//[^\n]*','',text,flags=re.S);stack=[];ok=True
    for c in clean:
        if c in '({[':stack.append(c)
        elif c in ')}]':
            if not stack or stack.pop()!={')':'(',']':'[','}':'{'}[c]:ok=False;break
    check('lexical.delimiters.'+p.name,ok and not stack,'not compilation')
    check('lexical.no_trailing_whitespace.'+p.name,all(l==l.rstrip() for l in text.splitlines()))
quotes=J(E/'SOURCE_QUOTES_S101.json');ns={'w':'http://schemas.openxmlformats.org/wordprocessingml/2006/main','m':'http://schemas.openxmlformats.org/officeDocument/2006/math'}
for q in quotes['quotes']:
    raw=base64.b64decode(q['paragraph_xml_base64']);root=ET.fromstring(raw)
    t=''.join(e.text or '' for e in root.iter() if e.tag in ['{'+ns['w']+'}t','{'+ns['m']+'}t'])
    check(q['quote_id']+'.xml_sha256',sha(raw)==q['paragraph_xml_sha256'])
    check(q['quote_id']+'.text_sha256',t==q['exact_extracted_quote'] and sha(t.encode())==q['quote_utf8_sha256'])
for s in quotes['sources']:check('source_bytes.'+s['filename'],sha((R/s['filename']).read_bytes())==s['sha256'])
rule=J(R/'docs/audit/RULEBOOK_S101.json');lock=J(R/'docs/audit/CORRECTION_LOCKS_S101.json');ad=J(R/'docs/audit/AUTHOR_DECISIONS_S101.json')
check('governance.rules_exact_ids',[x['id'] for x in rule['rules']]==['R'+str(i) for i in range(197,209)])
check('governance.locks_exact_ids',[x['id'] for x in lock['locks']]==['C'+str(i) for i in range(61,73)])
check('governance.AD_collisions_preserved',[x['id'] for x in ad['AD224_to_229'] if x['conflict']=='SUBJECT_ID_CONFLICT']==['AD-226','AD-227','AD-229'])
check('governance.no_fabricated_author_answer',all(x['author_answer']=='NOT_RECOVERED' for x in ad['AD224_to_229']))
math=J(E/'CHECK_INDEPENDENT101.json');check('math.scope_passed',math['passed']==math['total']);check('math.not_Java',not math['java_executed']);check('math.not_P7_matrix_run',not math['p7_actual_matrices_recomputed'])
ledger=J(E/'TASK_LEDGER_S101.json');rows=ledger['tasks'];check('ledger.contiguous_170',[x['task_id'] for x in rows]==['T'+str(i) for i in range(8231,8401)])
check('ledger.unique_assertions',len(set(x['assertion_id'] for x in rows))==170)
for x in rows:
    h=x['output_sha256'];obj={k:v for k,v in x.items() if k!='output_sha256'}
    check('ledger.hash.'+x['task_id'],sha(json.dumps(obj,sort_keys=True,ensure_ascii=False,separators=(',',':')).encode())==h)
check('ledger.no_full_completion_claim',ledger['complete_170_task_acceptance'] is False)
plan=J(R/'docs/audit/RELEASE_PLAN_S101.json');check('release.partial',plan['release_status']=='PARTIAL_IMPLEMENTATION_MAVEN_FOCUSED_VERIFIED')
mutations=J(E/'PRODUCTION_MUTATIONS_S101.json');round1=J(E/'PRODUCTION_MUTATION_ROUND1_S101.json')
check('release.mutations_not_fabricated',plan['production_mutations_run']==mutations['unique_executed']==87 and plan['required_production_mutants']==80 and mutations['assertion_killed']==83 and mutations['survived']==4 and mutations['no_coverage']==2)
check('mutations.real_production_not_input_cases',len(round1['mutants'])==round1['generated']==89 and sum(x['test_executed'] for x in round1['mutants'])==round1['executed']==84 and not round1['input_cases_count_as_mutants'] and round1['Maven_exit_code']==0)
round2=J(E/'PRODUCTION_MUTATION_ROUND2_S101.json')
check('mutations.all_area_gate_not_claimed',not mutations['T8390_full_acceptance'] and not round1['T8390_all_area_acceptance'] and not round2['T8390_all_area_acceptance'])
check('mutations.round2_actual_statuses',round2['Maven_exit_code']==0 and len(round2['mutants'])==89 and sum(x['test_executed'] for x in round2['mutants'])==87 and sum(x['status']=='KILLED' for x in round2['mutants'])==83 and sum(x['status']=='SURVIVED' for x in round2['mutants'])==4 and sum(x['status']=='NO_COVERAGE' for x in round2['mutants'])==2)
mutation_key=lambda x:(x['production_source_sha256'],x['mutatedClass'],x['mutatedMethod'],x['methodDescription'],x['mutator'],tuple(x['indexes']),tuple(x['blocks']))
check('mutations.retests_not_double_counted',len({mutation_key(x) for x in round1['mutants']}|{mutation_key(x) for x in round2['mutants']})==mutations['unique_generated']==89 and round2['same89_mutant_identities_as_round1'] is True)
check('mutations.statuses_reconciled',sum(x['status']=='KILLED' for x in round1['mutants'])==69 and sum(x['status']=='SURVIVED' for x in round1['mutants'])==15 and sum(x['status']=='NO_COVERAGE' for x in round1['mutants'])==5)
import subprocess
mutation_sources={}
for x in round1['mutants']:
 path=x['production_source']
 if path not in mutation_sources:mutation_sources[path]=sha(subprocess.check_output(['git','-C',str(R),'show',round1['source_commit']+':'+path]))
 check('mutation.source_bound.'+x['id'],path.startswith('groupimp/src/main/java/') and mutation_sources[path]==x['production_source_sha256'] and x['kind']=='ACTUAL_PRODUCTION_BYTECODE_MUTATION_NOT_INPUT_CASE' and x['test_executed']==(int(x['numberOfTestsRun'])>0))
check('release.CI_NOT_RUN',plan['ci']=='CI_NOT_RUN')
maven=J(E/'MAVEN_CONTINUATION_S101.json')
check('maven.focused_actual_exit_zero',maven['exit_code']==0)
check('maven.focused_41_pass',maven['tests']==41 and maven['failures']==0 and maven['errors']==0)
check('maven.new_typed_slice_16_pass',maven['new_slice_tests']['tests']==16 and maven['new_slice_tests']['failures']==0 and maven['new_slice_tests']['errors']==0)
check('maven.input_cases_not_code_mutants',maven['input_domain_cases']==80 and maven['input_cases_are_production_code_mutants'] is False)
reg=J(E/'MAVEN_REGRESSION_S101.json')
check('maven.regressions_not_misreported_all_green',reg['total_chunks']==11 and reg['passing_chunks']==10 and reg['all_green'] is False)
check('maven.baseline_NPE_reproduced',reg['known_baseline_failure']['verified_same_error_type_and_first_frame'] is True)
check('maven.regression_errors_explicit',reg['aggregate_counts_including_expected_error_and_repeated_S100_methods']['errors']==1 and reg['aggregate_counts_including_expected_error_and_repeated_S100_methods']['failures']==0)
for p,h in J(E/'CONTINUATION_SOURCE_HASHES_S101.json')['files'].items():check('continuation.source_hash.'+p,sha((R/p).read_bytes())==h)
import csv
with (R/'groupimp/src/test/resources/mathematics/concrete-catalog.tsv').open() as f:catalog=list(csv.DictReader(f,delimiter='\t'))
expected={'NativeLocalDynamics.'+x for x in ['update-law-inspect','transition-apply','transition-compose','locality-check','well-posedness-check','constraint-action']}|{'NativeResetDifferential.'+x for x in ['differentiate','spatial-kernel','full-nullity','fibre-analysis','apply-reset','constraint-transport']}
expected|={'NativeLocalDynamics.spectral-flag','NativeLocalDynamics.spectral-restriction'}
actual={r['id'] for r in catalog if r['class'] in ['NativeLocalDynamicsAlgebra','NativeResetDifferentialAlgebra']}
check('registry.native_families_exact_fourteen',actual==expected)
check('registry.two_new_algebras',len({r['class'] for r in catalog if r['id'] in expected})==2)
cascade_expected={'CascadeHistory.'+x for x in ['content-transfer','queue-step','queue-boundary','event-history','policy-compose','burst-history','compose-event','history-normal-form','q-eff','burst-decomposition','capacity-ratio','timing-branch','endpoint-check','direct-vs-burst','compression-order']}
check('registry.existing_cascade_exact_fifteen',{r['id'] for r in catalog if r['class']=='CompactificationCascadeAlgebra'}==cascade_expected)
check('registry.scoped_three_families_twenty_nine',len(actual|cascade_expected)==29)
check('registry.no_duplicate_runtime_ids',len({r['id'] for r in catalog})==len(catalog))
wave=J(E/'WAVE_B_SPECTRAL_EXECUTION_S101.json');independentWave=J(E/'SPECTRAL_INDEPENDENT_CHECKS_S101.json');checkpoint=J(E/'CHECKPOINT_STATE_S101.json')
check('waveB.actual_Maven53',wave['tests']==53 and wave['errors']==0 and wave['failures']==0 and wave['exit_code']==0)
check('waveB.observations_independently_verified',independentWave['passed']==independentWave['total'] and independentWave['actual_Java_observations_verified']==10 and independentWave['uses_Java_expected_values'] is False)
historical=[json.loads(line) for line in (E/'SPECTRAL_OPERATION_OBSERVATIONS_S101.jsonl').read_text().splitlines() if line.strip()]
check('waveB.historical_frontier_preserved',any(x.get('label')=='algebraic_frontier' and x.get('status')=='ALGEBRAIC_EXTENSION_REQUIRED' for x in historical))
alg=J(E/'ALGEBRAIC_SPECTRAL_EXECUTION_S101.json');algCheck=J(E/'ALGEBRAIC_SPECTRAL_INDEPENDENT_S101.json');currentG7=J(E/'CURRENT_RATIONAL_G7_INDEPENDENT_S101.json')
check('algebraic.historical_actual_Maven64',alg['tests']==64 and alg['failures']==0 and alg['errors']==0 and alg['exit_code']==0)
check('algebraic.independent_actual_certificates',algCheck['passed']==algCheck['total'] and algCheck['actual_Java_observations_verified']==10 and algCheck['uses_Java_expected_values'] is False)
check('algebraic.current_rational_and_G7_certificates',currentG7['passed']==currentG7['total'] and currentG7['actual_Java_observations_verified']==9 and currentG7['uses_Java_expected_values'] is False)
check('algebraic.implementation_frontier_closed_not_native',all(next(x for x in rows if x['task_id']==t)['verdict']=='VERIFIED_CONDITIONAL_MATHEMATICS' for t in ['T8255','T8256']) and checkpoint.get('algebraic_frontier_status')=='IMPLEMENTED_VERIFIED_UNDER_BOUNDS' and checkpoint['full_170_acceptance'] is False and checkpoint['wave_partition']['native_physics_arrows_closed']==0)
reset=J(E/'RESET_STATE_EXECUTION_S101.json');resetCheck=J(E/'RESET_STATE_INDEPENDENT_S101.json')
check('reset.historical_actual_Maven76',reset['tests']==76 and reset['failures']==0 and reset['errors']==0 and reset['exit_code']==0)
check('reset.independent_actual_parent_and_child',resetCheck['passed']==resetCheck['total']==195 and resetCheck['actual_Java_observations_verified']==12 and resetCheck['parent_and_child_operation_references']==24 and resetCheck['uses_Java_expected_values'] is False)
for name,n,count in [('RESET_WAVE_ALGEBRAIC_INDEPENDENT_S101.json',247,10),('RESET_WAVE_RATIONAL_G7_INDEPENDENT_S101.json',248,9)]:
 data=J(E/name);check('reset.historical_current_source.'+name,data['passed']==data['total']==n and data['actual_Java_observations_verified']==count and data['uses_Java_expected_values'] is False)
check('reset.scoped_historical_wave_not_native',reset['full_acceptance'] is False and reset['native_physical_arrows_closed']==0 and reset['nonlinear_module_transport']=='SOFTWARE_NOT_IMPLEMENTED_NOT_A_NO_GO')
queue=J(E/'QUEUE_EVENT_EXECUTION_S101.json');queueCheck=J(E/'QUEUE_EVENT_INDEPENDENT_S101.json')
check('queue.current_actual_Maven93',queue['tests']==93 and queue['failures']==0 and queue['errors']==0 and queue['exit_code']==0 and queue['java_source_tree']==subprocess.check_output(['git','-C',str(R),'rev-parse',queue['source_commit']+':groupimp/src/main/java'],text=True).strip())
check('queue.independent_actual_certificates',queueCheck['passed']==queueCheck['total']==1487 and queueCheck['uses_Java_expected_values'] is False)
for filename,n in [('QUEUE_WAVE_RESET_INDEPENDENT_S101.json',195),('QUEUE_WAVE_ALGEBRAIC_INDEPENDENT_S101.json',247),('QUEUE_WAVE_RATIONAL_G7_INDEPENDENT_S101.json',248)]:
 data=J(E/filename);check('queue.fresh_current_source.'+filename,data['passed']==data['total']==n and data['uses_Java_expected_values'] is False)
check('queue.historical_scoped_wave_not_native',not queue['full_acceptance'] and queue['native_physical_arrows_closed']==0 and not queue['fairness_or_physical_queue_closure_proved'])
check('queue.current_checks_and_refs',queue['current_independent_total']==2177 and queue['unique_actual_operation_references']==186)
check('queue.no_global_source_nonexistence',J(E/'QUEUE_SOURCE_CALLSITE_AUDIT_S101.json')['transfer_search']['status']=='NO_TOTAL_TRANSFER_LAW_RECOVERED_IN_REVIEWED_SOURCE_SCOPE_NOT_GLOBAL_NONEXISTENCE')
history=J(E/'HISTORY_DOMAIN_EXECUTION_S101.json');historyCheck=J(E/'HISTORY_WORD_INDEPENDENT_S101.json')
check('history.current_actual_Maven103',history['tests']==103 and history['failures']==0 and history['errors']==0 and history['exit_code']==0 and history['java_source_tree']==subprocess.check_output(['git','-C',str(R),'rev-parse',history['source_commit']+':groupimp/src/main/java'],text=True).strip())
check('history.exact_independent_words',historyCheck['passed']==historyCheck['total']==380 and historyCheck['constituent_exact_checks']==2751 and historyCheck['actual_composition_attempts']==15 and historyCheck['uses_Java_expected_values'] is False)
for filename,n in [('HISTORY_WAVE_QUEUE_INDEPENDENT_S101.json',1487),('HISTORY_WAVE_RESET_INDEPENDENT_S101.json',195),('HISTORY_WAVE_ALGEBRAIC_INDEPENDENT_S101.json',247),('HISTORY_WAVE_RATIONAL_G7_INDEPENDENT_S101.json',248)]:
 data=J(E/filename);check('history.fresh_current_source.'+filename,data['passed']==data['total']==n and data['uses_Java_expected_values'] is False)
check('history.current_total_and_refs',history['current_independent_total']==5308 and history['unique_actual_operation_references']==354)
check('history.scoped_wave_not_native',not history['full_acceptance'] and not checkpoint['full_170_acceptance'] and checkpoint.get('wave_partition',{}).get('native_physics_arrows_closed')==0 and not history['native_queue_fairness_or_physical_closure'])
check('history.no_full_physical_intertwiner_or_finality',history['direct_sequential_physical_intertwiner']=='NOT_IMPLEMENTED_NOT_PROVED' and history['scalar_endpoint_is_permanent_finality'] is False and all(next(x for x in rows if x['task_id']==t)['verdict'].startswith('PARTIAL') for t in ['T8288','T8289']))
p7=J(E/'P7_MATRIX_EXECUTION_S101.json'); p7check=J(E/'P7_MATRIX_INDEPENDENT_S101.json'); p7obs=J(E/'P7_MATRIX_OBSERVATIONS_S101.json')
check('P7.actual_Maven112',p7['tests']==112 and p7['failures']==p7['errors']==0 and p7['exit_code']==0 and p7['P7_new_tests']['tests']==9)
check('P7.current_Java_tree',p7['java_source_tree']==J(E/'CONTINUATION_SOURCE_HASHES_S101.json')['java_source_tree_verified'])
check('P7.actual_export_bound',sha((E/'P7_MATRIX_OBSERVATIONS_S101.json').read_bytes())==p7['observations_sha256']==p7check['input_sha256'])
check('P7.independent7809',p7check['checks']==7809 and p7check['failures']==0 and len(p7check['components'])==17)
check('P7.actual_classifications',p7check['classification_counts']=={'MODULI':14,'DETERMINED':2,'OBSTRUCTED_EMPTY':1})
check('P7.actual_new_registration',len([r for r in catalog if r['id']=='LocalCarrierAtlas.p7-matrix-presentation' and r['class']=='EquivariantLocalCarrierDescentAlgebra'])==1)
check('P7.actual_producer',p7obs['certificate']['execution']==p7['actual_exported_registered_execution']==p7check['producer'])
check('P7.scope_not_native_physics',p7['native_physical_arrows_closed']==0 and not p7['full_acceptance'] and not p7obs['certificate']['local_choice_made'])
check('P7.wave_ids_and_partial_candidate_gate',checkpoint.get('wave_task_ids')==['T'+str(i) for i in range(8321,8331)] and next(x for x in rows if x['task_id']=='T8327')['verdict'].startswith('PARTIAL'))
check('P7.fresh_total13117',p7['current_independent_total']==13117)
for stem,n in [('QUEUE',1487),('RESET',195),('ALGEBRAIC',247),('RATIONAL_G7',248),('HISTORY',380)]:
 result=J(E/('P7_WAVE_'+stem+'_INDEPENDENT_S101.json'));check('P7.fresh_regression.'+stem,result['passed']==result['total']==n)
for path,digest in migration['complete_generated_snapshot_sha256'].items():check('coverage.complete_snapshot.'+path,sha((R/path).read_bytes())==digest)
parser=argparse.ArgumentParser();parser.add_argument('--output');args=parser.parse_args();out={'profile':'S101_SCOPED_STATIC_ARTIFACTS_NOT_FULL_ACCEPTANCE','total':len(checks),'passed':sum(c['pass'] for c in checks),'checks':checks,'full_acceptance':False,'verifier_executes_java':False,'java_tests_recorded':p7['tests'],'historical_focused_profiles':[41,53,64,76,93,103],'production_mutants_tested':mutations['unique_executed'],'production_mutants_required':80,'all_rule_positive_negative_runtime_tests':False}
p=Path(args.output) if args.output else E/'VERIFY_SESSION101.json';p.parent.mkdir(parents=True,exist_ok=True);p.write_text(json.dumps(out,indent=2)+'\n');print(f"verify_session101: {out['passed']}/{out['total']} scoped artifact/source checks; full_acceptance=false")
for c in checks:
    if not c['pass']:print('FAIL',c)
sys.exit(0 if out['passed']==out['total'] else 1)
