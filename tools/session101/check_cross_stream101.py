#!/usr/bin/env python3
"""Independent current gate/Boolean/provenance/typed-edge reconciliation,not an SM proof.
Consumes actual raw producer payloads. No Java import or Java expected-value fixture.
Unexported historical non-certified prerequisite payloads are reported,not invented.
"""
from pathlib import Path
from fractions import Fraction
import argparse,json,hashlib,time,csv

ARROWS=[('fold-trigger-reached','FIRST_HIT['),('fold-selection-subspace','E_MIN_NATIVE'),('fold-metric-reset','RESET_MAP_NATIVE'),('cascade-capacity-ratio','CAPACITY_RATIO'),('cascade-burst','BURST_DERIVED'),('p7-descent','Q_DESCENT_UNIQUE'),('a3-selector-theorem','A3_SELECTED'),('p7-fermionic-realization','FERMIONIC_REALIZATION_DERIVED'),('e8-kac-scan','E8_SM_NATIVE_INDUCED'),('fold-kk-action-criterion','CRITERION_MET')]
OLD=['NATIVE','DERIVED','SOURCE_CONDITIONAL','CONDITIONAL','DECLARED','PREMISE_SUPPLIED','BY_CONSTRUCTION','FIXTURE','EXTERNAL_COMPARATOR','HARD_CORE','EXTERNAL_THEOREM']
NEW=['SOURCE_DERIVED','SOURCE_QUOTED','SOURCE_QUOTED_PARTIAL','TRIVIAL_WITNESS','READING','NUMERIC_WITNESS']
def sha(s):return hashlib.sha256(s.encode()).hexdigest()
def verify(a):
 start=time.monotonic();n=0
 def ck(ok,label):
  nonlocal n
  if not ok:raise AssertionError(label)
  n+=1
 p=Path(a.observations);x=json.loads(p.read_text());R=Path(__file__).resolve().parents[2];E=R/'docs/audit/evidence/session101';graph={z['id']:z for z in x['actual_typed_graph_nodes']};labels=x['provenance_vocabulary'];ck([z['label']for z in labels]==OLD+NEW,'all distinct append-only provenance labels')
 for i,z in enumerate(labels):
  ck(z['ordinal']==i and z['historical_strict']==(z['label']in['NATIVE','DERIVED']),'historical provenance semantics/order')
  ck(z['verified_context_strict']==(z['label']in['NATIVE','DERIVED','SOURCE_DERIVED'])and not z['missing_hypotheses_strict'],'source/context distinction,not proof from label')
 table=x['admission_controls'];ck(len(table)==len(labels)*3*4,'exhaustive provenance/mode/hypothesis/source-proof controls');seen=set()
 for z in table:
  pp,m,h,s=z['provenance'],z['mode'],z['hypotheses_verified'],z['source_proof_admitted'];key=(pp,m,h,s);ck(key not in seen,'unique admission control');seen.add(key)
  expected=h and(pp in['NATIVE','DERIVED']or(pp=='SOURCE_DERIVED'and s)or(m=='SPLIT_ALL'and pp=='SOURCE_CONDITIONAL'));ck(z['admitted']==expected,'independent admission truth table')
 controls=x['common_origin_controls'];ck(not controls['counterfactual_controls_are_physical_certificates'],'Boolean controls not physical certificates');rows=controls['all_boolean_assignments'];ck(len(rows)==1024 and {r[0]for r in rows}==set(range(1024)),'every10-bit assignment exactly once')
 for mask,result in rows:ck(result==int(all(mask&(1<<i)for i in range(5,10))),'complete five-intermediate common-origin predicate')
 old_endpoint_mask=(1<<5)|(1<<6)|(1<<8);ck(dict(rows)[old_endpoint_mask]==0,'old endpoints alone cannot imply common origin')
 missing_payloads=set();actual_modes={};source_derived_count=0;typed_edges=[]
 for item in x['actual_modes']:
  mode=item['mode'];s=json.loads(item['certificate_raw']);ck(mode not in actual_modes and s['mode']==mode,'separately exported modes');entries=item['entries'];D={e['operation']:e for e in entries};ck(len(entries)==len(D),'unique actual producers');ck(s['arrow_ops']==[r[0]for r in ARROWS]and len(s['arrows'])==10,'historical10-arrow denominator and order')
  stream=s['run_id'];traces=item['trace_observations'];T={t['operation']:t for t in traces};ck(len(T)==len(traces)and set(D)<=set(T),'all actual typed producer traces exported')
  seen_trace={}
  for t in traces:
   op=t['operation'];ck(t['run_id']==stream and sha(t['input_canonical'])==t['input_hash']and sha(t['raw_payload'])==t['output_hash'],'actual trace run,input and full-output bindings')
   ck(t['output_class'].rsplit('.',1)[-1].rsplit('$',1)[-1]==graph[op]['output'],'actual qualified trace output type')
   ck(t['upstream']==[p+'='+seen_trace[p]['output_hash']for p in graph[op]['prerequisites']],'actual preceding trace parents,not unexported placeholders')
   if op in D:ck(t['output_hash']==D[op]['result_hash']and t['raw_payload']==D[op]['raw_payload']and t['input_hash']==D[op]['input_hash'],'actual trace and certified entry coincide')
   else:ck(graph[op]['output']=='LocalCarrierAtlas'and set(json.loads(t['raw_payload']))=={'id','complexes','total_complexes','provenance'},'explicit non-certified atlas trace canonicalizer')
   seen_trace[op]=t
  binding=stream
  for e in entries:
   op=e['operation'];raw=e['raw_payload'];r=json.loads(raw);ck(e['run_id']==stream,'same actual pipeline run');ck(sha(raw)==e['result_hash'],'actual complete raw producer result hash');ck(e['status']==r['status']and e['provenance']==r['provenance'],'actual producer status/provenance binding');ck(sha(e['input_canonical'])==e['input_hash'],'actual input canonical hash')
   ck(all(v in['PASS','FAIL','NOT_APPLICABLE','NOT_CHECKED']for v in r['hypotheses'].values()),'explicit hypothesis-status vocabulary')
   ck([u.split('=',1)[0]for u in e['upstream']]==graph[op]['prerequisites'],'complete actual upstream-name list')
   for ref in e['upstream']:
    name,h=ref.split('=',1)
    if name in D:ck(h==D[name]['result_hash'],'actual exported upstream producer hash')
    else:ck(name in T and h==T[name]['output_hash'],'non-certified prerequisite has its actual raw typed trace payload')
   binding+='|'+op+':'+e['input_hash']+':'+e['result_hash']+':['+', '.join(e['upstream'])+']'
   source_derived_count+=int(r['provenance']=='SOURCE_DERIVED')
  for t in traces:binding+='|trace:'+t['operation']+':'+t['input_hash']+':'+t['output_hash']+':['+', '.join(t['upstream'])+']'
  ck(sha(binding)==s['inputs_hash'],'complete ordered pipeline entries and actual trace binding')
  closed=[]
  for i,(op,prefix)in enumerate(ARROWS):
   e=D[op];r=json.loads(e['raw_payload']);prov=r['provenance'];accepted=prov in['NATIVE','DERIVED']or(mode=='SPLIT_ALL'and prov=='SOURCE_CONDITIONAL')
   # Current SST100 has no independently admitted source-derived proof object. A new enum value alone is deliberately insufficient.
   value=accepted and all(v in['PASS','NOT_APPLICABLE']for v in r['hypotheses'].values())and r['status'].startswith(prefix)and prov not in['FIXTURE','EXTERNAL_COMPARATOR','EXTERNAL_THEOREM'];closed.append(int(value));ck(s['fixture_input'][i]==int(prov=='FIXTURE'),'actual fixture-source classification')
   ck(bool(s['closed'][i])==value,'independently recomputed actual arrow closure')
   if value and prov in['NATIVE','DERIVED']:ck(all(v in['PASS','NOT_APPLICABLE']for v in r['hypotheses'].values()),'actual positive strict arrow has no failed/unchecked hypothesis')
   typed_edges.append({'mode':mode,'producer':'CCDRFinitePath.'+op,'producer_result_hash':e['result_hash'],'consumer':'CCDRFinitePath.'+('sst100-arrow-certificate'if mode=='STRICT'else'sst100-split-all'if mode=='SPLIT_ALL'else'sst100-fixture-gate'),'consumer_input':'SST100Inputs','provenance':prov,'status':r['status'],'hypotheses':r['hypotheses'],'source_quotes':r['source_quotes'],'edge_kind':'ACTUAL_RESULT_ENTRY_IN_TYPED_AGGREGATE_NOT_A_CROSS_STREAM_PHYSICAL_BRIDGE'})
  ck(sum(closed)==s['closed_count'],'recount actual closures');ck(not all(closed)and not all(closed[i]for i in range(5,10)),'actual native SM/common-origin chain remains open');ck(s['common_origin'].startswith('COMMON_ORIGIN_NOT_DERIVED')and not s['terminal'].startswith('SM_DERIVED'),'actual terminal retained')
  ck(item['integrity_gate']==(mode!='FIXTURE'),'integrity gate is not a physical derivation gate')
  if mode!='FIXTURE':ck(all(e['provenance']!='FIXTURE'for e in entries),'non-fixture modes reject fixture-containing input aggregate')
  cap=json.loads(D['cascade-capacity-ratio']['raw_payload'])['certificate'];ck(Fraction(cap['capacity_ratio'])==1-Fraction(cap['phi']),'independent exact conditional capacity identity,not a native law/event')
  actual_modes[mode]={'closed':closed,'closed_count':sum(closed),'denominator':10,'terminal':s['terminal'],'common_origin':s['common_origin'],'integrity_gate':item['integrity_gate'],'run_id':stream,'input_hash':s['inputs_hash']}
 ck(set(actual_modes)=={'STRICT','SPLIT_ALL','FIXTURE'},'all3 actual modes present');ck(len({v['run_id']for v in actual_modes.values()})==3,'three distinct actual pipeline runs,not mode relabelling');ck(all(v['denominator']==10 for v in actual_modes.values()),'actual current numerators recomputed from raw hypotheses/provenance/status;historical denominator unchanged')
 for i,row in enumerate(x['historical_arrow_map']):
  ck(row['index']==i and row['producer_alias']==ARROWS[i][0]and row['closing_prefix']==ARROWS[i][1],'typed arrow contract independent of computed status');ck(row['graph_output']==graph[row['producer_alias']]['output']and row['consumer_input']=='SST100Inputs','actual producer type and consumer aggregate')
 dep=x['independence_controls'];P=json.loads(dep['P7_before']);P2=json.loads(dep['P7_after_compactification_controls']);A=json.loads(dep['compactification_before']);A2=json.loads(dep['compactification_after_P7_control']);B=json.loads(dep['different_compactification']);ck(P==P2 and A==A2 and A!=B,'actual interleaved P7/compactification mathematical payload independence controls');ck(not dep['actual_P7_inputs_contain_compactification_result']and not dep['actual_compactification_inputs_contain_P7_result'],'independent actual input types,not a fabricated bridge')
 p7={'p7-local-atlas','q-invariant-plane-variety','q-extension','q-fibre-product','q-descent-determined','p7-path-independence','p7-descent'};compact={'fold-occupancy-tensor-v2','fold-selection-subspace','fold-metric-reset','fold-product-region','cascade-capacity-ratio'}
 def closure(name,seen=None):
  seen=set()if seen is None else seen
  for q in graph[name]['prerequisites']:
   if q not in seen:seen.add(q);closure(q,seen)
  return seen
 for op in p7:ck(not(closure(op)&compact),'no compactification graph ancestor in core P7 lane')
 for op in compact:ck(not(closure(op)&p7),'no P7 graph ancestor in compactification lane')
 rejection=x['certificate_rejection_controls'];ck(all(rejection[k]for k in['mutated_closed_rejected','fixture_flag_rejected','thirteen_as_historical_rejected','forged_origin_rejected'])and not rejection['input_rejection_cases_are_production_mutants'],'actual certificate rejection controls,not source mutants');ck(x['pipeline_rejection_controls']['actual_rejected_controls']==6 and not x['pipeline_rejection_controls']['controls_are_production_mutants'],'actual pipeline negative controls separately recorded')
 hist=x['historical_terminal_reproductions'];S89={int(Fraction(r[0])):r for r in hist['S89_current_registered_reproduction']if Fraction(r[0])==6332};S90={int(Fraction(r[0])):r for r in hist['S90_current_registered_reproduction']if Fraction(r[0])in[6528,26528]};ck(S89[6332][16]==S90[6528][7]and S89[6332][17]==S90[6528][8],'actual reproduced S89/S90 terminal agreement');ck(Fraction(S90[26528][2])==Fraction(S90[26528][3])==0 and not hist['author_premises_adopted']and not hist['run_on_original_historical_trees'],'no adoption,promotion or historical-tree execution invented')
 refinement={'status':'NOT_EVALUATED_V2_PEER_FERMION_TERMINAL_NOT_IMPORTED','historical_denominator':10,'peer_refined_denominator':13,'is_production_gate':False}
 # v2 imports the actual historical integration lane,not the peer-only later fermion terminal.
 # Never borrow its2489 checks or represent unexecuted extra obligations as validated here.
 if a.fermion_terminal:
  ft=Path(a.fermion_terminal);native=json.loads(ft.read_text());f=native['certificate'];digest=hashlib.sha256(ft.read_bytes()).hexdigest();prior=json.loads((E/'REAL_KO_INDEX_EXECUTION_S101.json').read_text());prior_ind=json.loads((E/'REAL_KO_INDEX_INDEPENDENT_S101.json').read_text());ck(prior['observation_files_sha256'].get(ft.name)==digest==prior_ind['source_observation_sha256']['terminal']and prior_ind['new_checks']==2489 and prior_ind['failures']==0,'actual versioned parent terminal independently verified,not a supplied expected-value fixture');ck(f['terminal']=='BLOCKED'and not f['actual_physical_module_supplied']and not f['actual_spacetime_spin_action_supplied']and not f['actual_native_Dirac_domain_supplied']and not f['full_native_anomalies_executed'],'versioned actual fermion physical prerequisites remain absent')
  refinement={m:{'historical_10_closed':v['closed'],'additional_3_closed':[0,0,0],'total_closed':v['closed_count'],'denominator':13,'is_production_gate':False,'extra_obligations_evidence_sha256':digest}for m,v in actual_modes.items()}
  ck(all(v['denominator']==10 for v in actual_modes.values())and all(v['denominator']==13 and not v['is_production_gate']for v in refinement.values()),'separate13-obligation metadata does not rewrite historical10 gate')
 arch=x['architecture_scope'];ck(not arch['new_registrar_or_shadow_engine']and not arch['native_cross_stream_bridge_supplied'],'no newly invented production engine or native bridge')
 return {'profile':'INDEPENDENT_ACTUAL_CROSS_STREAM_GATE_AND_PROVENANCE_RECONCILIATION','new_checks':n,'failures':0,'source_observation_sha256':hashlib.sha256(p.read_bytes()).hexdigest(),'actual_modes':actual_modes,'provenance_labels':OLD+NEW,'admission_controls':len(table),'common_origin_control_assignments':1024,'actual_SOURCE_DERIVED_entries':source_derived_count,'SOURCE_DERIVED_label_alone_admitted_in_current_SST100':False,'actual_typed_result_consumer_edges':typed_edges,'historical_noncertified_prerequisite_payloads_not_exported':sorted(missing_payloads),'historical_graph_prerequisite_is_not_a_public_typed_argument_transfer':True,'historical_terminal_scope':'Current registered legacy producers re-executed;not original-tree Maven runs or a reproduction of every historical mathematical theorem.','separate_refined_audit_map':refinement,'known_global_orchestration_state':arch['known_global_orchestration_state'],'architecture_is_repository_wide_theorem':False,'new_production_mutants_executed_by_this_checker':0,'uses_Java_expected_values':False,'physical_native_arrows_closed':0,'full_170_acceptance':False,'peer_fermion_terminal_checked':bool(a.fermion_terminal),'elapsed_seconds':round(time.monotonic()-start,3)}

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--observations',required=True);p.add_argument('--fermion-terminal',help='Optional separately versioned peer terminal; omitted in the scoped v2 historical10-arrow run');p.add_argument('--output',required=True);a=p.parse_args();out=verify(a);Path(a.output).write_text(json.dumps(out,indent=2)+'\n');print('PASS',out['new_checks'],'independent cross-stream checks;actual mode counts',[(m,v['closed_count'],v['denominator'])for m,v in out['actual_modes'].items()],'physical arrows0')
