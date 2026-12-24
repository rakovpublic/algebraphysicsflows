#!/usr/bin/env python3
"""Independent missing-native-input logic and bookkeeping, not a positive native verifier."""
from pathlib import Path
import argparse,copy,hashlib,json,re
REQUIRED={
 'native_graded_CAR_Clifford_state_module':('FERMIONIC_STATE_MODULE_NOT_DERIVED',['actual_graded_state_carrier','CAR_or_Clifford_action']),
 'native_spacetime_Spin_action':('SPIN_ACTION_NOT_DERIVED',['actual_fermionic_carrier','native_spacetime_Spin_action']),
 'native_spinor_tensor_product':('SPINOR_TENSOR_PRODUCT_NOT_DERIVED',['actual_fermionic_carrier','native_spacetime_spinor_factor','verified_tensor_intertwiner']),
 'actual_chiral_module':('CHIRAL_MODULE_NOT_DERIVED',['actual_fermionic_carrier','verified_chiral_grading']),
 'Dirac_operator_connection_and_domain':('DIRAC_NOT_DERIVED',['actual_fermionic_carrier','spacetime_spin_action','compatible_connection','operator_domain']),
 'real_structure_J':('REAL_STRUCTURE_NOT_DERIVED',['certified_fermionic_carrier','actual_real_structure_action','KO_sign_data']),
 'grading_gamma':('GRADING_NOT_DERIVED',['certified_fermionic_carrier','actual_grading_action','compatible_D_and_J']),
 'first_order_and_KO_relations':('FIRST_ORDER_KO_NOT_DERIVED',['certified_fermionic_carrier','actual_D_J_gamma','algebra_and_opposite_actions']),
 'fermionic_local_module_descent':('FERMIONIC_DESCENT_NOT_DERIVED',['actual_local_fermionic_modules','verified_module_transports','compatible_overlap_cocycle']),
 'elliptic_index_with_analytic_domain':('NATIVE_INDEX_NOT_DERIVED',['actual_native_elliptic_operator','verified_analytic_domain','Fredholm_or_compactness_hypotheses']),
 'burst_direct_domain_intertwiner':('INDEX_TRANSPORT_NOT_DERIVED',['certified_action_and_spin_structure','compatible_sequential_and_direct_domains','exact_truncation_intertwiner']),
 'full_anomalies_on_actual_derived_modules':('NATIVE_MODULE_ANOMALIES_NOT_EVALUATED',['actual_derived_fermionic_modules','actual_gauge_representations','applicable_local_mixed_and_global_anomaly_data'])}
def h(s):return hashlib.sha256(s.encode()).hexdigest()
def dumps(x):return json.dumps(x,ensure_ascii=False,separators=(',',':'))
def verify(folder):
 folder=Path(folder);checks=[]
 def ck(k,v):checks.append({'id':k,'pass':bool(v)})
 def load(name):
  p=folder/name
  if p.stat().st_size>16*1024*1024:raise ValueError('Observation shard cap')
  return json.loads(p.read_text())
 def binding(label,doc,region):
  e=doc['certificate']['execution'];payload=copy.deepcopy(doc);payload['certificate'].pop('execution');payload=dumps(payload);op=doc['operation'];ck(label+'.operation',e['operation_id']==op);ck(label+'.run',re.fullmatch(re.escape(op)+r':[1-9][0-9]*',e['run_id'])is not None);ck(label+'.region',e['region']==region);ck(label+'.provenance',doc['provenance']==e['provenance']=='NATIVE');ck(label+'.input_commitment',h(e['input_canonical'])==e['input_hash']);ck(label+'.payload_commitment',h(payload)==e['payload_sha256']);ck(label+'.output_commitment',h(op+'\n'+h(e['input_canonical'])+'\n'+region+'\nNATIVE\n'+payload)==e['output_hash'])
 def audit(label,row,terminal,names):
  ck(label+'.schema',row.get('schema')=='NativeFermionicInputAbsence-v1');ck(label+'.fields',set(row)=={'schema','terminal','required_inputs','missing_inputs','supplied_native_inputs','positive_native_construction','positive_native_verifier_implemented'});ck(label+'.terminal',row.get('terminal')==terminal);ck(label+'.required_inputs',row.get('required_inputs')==names);ck(label+'.missing_inputs',row.get('missing_inputs')==names);provided=row.get('supplied_native_inputs',{});ck(label+'.supplied_domain',set(provided)==set(names));ck(label+'.all_missing',all(v is None for v in provided.values()));ck(label+'.not_positive',row.get('positive_native_construction')is False);ck(label+'.verifier_not_fabricated',row.get('positive_native_verifier_implemented')is False)
 j=load('jgd-input.json');jc=j['certificate'];binding('jgd',j,'native-A3-constructor-input-absence');ck('jgd.legacy_status_preserved',j['status'].startswith('NOT_APPLICABLE[J / gamma / D constructor input absent'));ck('jgd.explicit_terminal',jc.get('dirac_terminal')=='DIRAC_NOT_DERIVED');ck('jgd.actual_input_absent',jc['record']['available']is False and jc['record']['reason']=='A3_FINITE_MAP_NOT_DERIVED (S99/S100)');ck('jgd.no_native_chirality',jc['chirality_claimed_native']is False);audit('jgd.dirac',jc['dirac_input_audit'],*REQUIRED['Dirac_operator_connection_and_domain'])
 n=load('native-route.json');nc=n['certificate'];a3=json.loads(nc['native_a3_parent_payload']);ac=a3['certificate'];q=json.loads(ac['q_parent_payload']);qc=q['certificate'];region=a3['certificate']['execution']['region'];binding('native',n,region);ck('native.status',n['status'].startswith('FERMIONIC_BLOCKED_NATIVE_CONSTRUCTOR_INPUTS'));ck('native.terminal',nc['native_fermionic_terminal']=='BLOCKED');ck('native.dirac_terminal',nc.get('dirac_terminal')=='DIRAC_NOT_DERIVED');ck('native.parent_commitment',h(nc['native_a3_parent_payload'])==nc['native_a3_parent_hash']);ck('native.q_parent_commitment',h(ac['q_parent_payload'])==ac['q_parent_hash']);ck('native.parent_route_absent',ac['selected_native']is False and qc['global_existence']is False);ck('native.input_binding',nc['execution']['input_canonical']=='NativeFermionicAudit-v1\n'+nc['native_a3_parent_hash']+'\n'+nc['conditional_fermion_parent_hash']);ck('native.reference_parent_commitment',h(nc['conditional_fermion_parent_payload'])==nc['conditional_fermion_parent_hash']);ck('native.actual_inputs_null',all(k in nc and nc[k]is None for k in('actual_native_constructor_module','actual_native_spacetime_factor','actual_native_operator_domain')));ck('native.five_rows',len(nc['components'])==5 and len({r['component']for r in nc['components']})==5);ck('native.no_fixture_promotion',all(nc[k]is False for k in('gauge_rep_certifies_fermions','dimension_match_certifies_carrier','chirality_claimed_native')));rows=nc['native_extension_input_audits'];ck('native.twelve_extensions',set(rows)==set(REQUIRED)==set(nc['independent_extensions']));ck('native.legacy_extensions_blocked',all(v=='BLOCKED_NATIVE_CONSTRUCTOR_INPUT_NOT_PRODUCED'for v in nc['independent_extensions'].values()))
 component_status={'gauge_representation':'CONDITIONAL','fermionic_state_carrier':'BOSONIC_DIMENSION_MATCH_ONLY','lorentz_compatibility':'LORENTZ_BLOCKED','chirality':'NOT_DERIVED','real_structure_grading_dirac':'NOT_APPLICABLE'};components={row['component']:row for row in nc['components']};ck('native.exact_component_set',set(components)==set(component_status))
 for name,status in component_status.items():
  row=components.get(name,{});ck('native.component.'+name+'.status',row.get('status')==status);ck('native.component.'+name+'.evidence',isinstance(row.get('evidence'),str)and bool(row['evidence'].strip()))
 for key,(terminal,names)in REQUIRED.items():audit('native.'+key,rows.get(key,{}),terminal,names)
 return {'profile':'INDEPENDENT_NATIVE_FERMIONIC_INPUT_ABSENCE_CONTRACTS','status':'PASS_SCOPED_INPUT_ABSENCE'if all(c['pass']for c in checks)else'FAIL','checks':checks,'total':len(checks),'passed':sum(c['pass']for c in checks),'uses_Java_expected_values':False,'positive_native_verifier_implemented':False,'native_physical_arrows_newly_closed':0,'full_170_acceptance':False,'scope':'Actual blocked constructor route and legacy-compatible explicit Dirac diagnostic only; not a native construction or a universal nonexistence theorem.','input_hashes':{p.name:hashlib.sha256(p.read_bytes()).hexdigest()for p in sorted(folder.glob('*.json'))}}
def main(argv=None):
 p=argparse.ArgumentParser();p.add_argument('--observations',required=True,type=Path);p.add_argument('--output',required=True,type=Path);a=p.parse_args(argv)
 try:r=verify(a.observations)
 except Exception as error:r={'status':'ERROR','error_type':type(error).__name__,'error':str(error),'full_170_acceptance':False}
 a.output.parent.mkdir(parents=True,exist_ok=True);a.output.write_text(json.dumps(r,indent=2)+'\n');print(r['status'],r.get('passed'),r.get('total'));return 0 if r['status']=='PASS_SCOPED_INPUT_ABSENCE'else 1
if __name__=='__main__':raise SystemExit(main())
