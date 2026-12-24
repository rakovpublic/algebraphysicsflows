#!/usr/bin/env python3
"""Independent current-route structure, exact payload binding and actual-parent reconciliation.
This does not replace the mathematical producer checkers or the physical gate.
"""
import argparse,json,os,uuid
from pathlib import Path
from check_p7_matrices101 import digest,dumps

T='mathematics.topology.'
S=T+'S100Results$'
V='mathematics.linear.RationalVector'
NODES={
 'LAW':('NativeLocalDynamics.update-law-inspect',T+'UpdateLaw',T+'TransitionState',[]),
 'TRANSITION':('NativeLocalDynamics.transition-apply',T+'LocalTransitionRequest',T+'TransitionState',[]),
 'FRAME':('NativeLocalDynamics.source-frame-selection',T+'SourceFrameSelectionRequest',S+'SourceFrameSelectionResult',[]),
 'FLAG':('NativeLocalDynamics.spectral-flag',T+'SpectralFlagRequest',T+'SpectralFlag',[]),
 'RESTRICTION':('NativeLocalDynamics.spectral-restriction',T+'SpectralRestrictionRequest',T+'SpectralRestrictionCertificate',[]),
 'DIFFERENTIAL':('NativeResetDifferential.differentiate',T+'ResetDifferentialInput',T+'ResetDifferentialCertificate',[]),
 'RESET':('NativeResetDifferential.apply-reset',T+'ResetStateRequest',T+'ResetStateCertificate',['DIFFERENTIAL','TRANSITION']),
 'RANKS':('NativeResetDifferential.rank-record',T+'ResetDifferentialCertificate',T+'ResetRankRecord',['DIFFERENTIAL']),
 'FIELDS':('NativeResetDifferential.field-transfer-audit',T+'ResetStateCertificate',T+'ResetFieldTransferCertificate',['RESET']),
 'CONTENT':('CascadeHistory.content-transfer',T+'ContentTransferRequest',T+'ContentTransferCertificate',[]),
 'CASCADE':('CascadeHistory.queue-step',T+'CascadeStepRequest',T+'CascadeState',['TRANSITION','RESET','CONTENT']),
 'ATLAS':('LocalCarrierAtlas.p7-atlas',V,T+'LocalCarrierAtlas',[]),
 'MATRICES':('LocalCarrierAtlas.p7-matrix-presentation',T+'LocalCarrierAtlas',S+'InvariantPlaneVariety',['ATLAS']),
 'PATHS':('LocalCarrierAtlas.p7-path-presentation',T+'LocalCarrierAtlas',S+'PathIndependenceResult',['ATLAS']),
 'TRANSPORTERS':('LocalCarrierAtlas.p7-transporter-comparison',T+'LocalCarrierAtlas',T+'TransporterComparisonResult',['ATLAS']),
 'ORIENTATION':('LocalCarrierAtlas.p7-orientation-system',T+'LocalCarrierAtlas',T+'OrientationLocalSystem',['ATLAS']),
 'INTRINSIC':('LocalCarrierAtlas.p7-intrinsic-carrier',T+'LocalCarrierAtlas',T+'IntrinsicCarrierResult',['ATLAS']),
 'Q':('LocalCarrierAtlas.p7-q-descent-presentation',T+'LocalCarrierAtlas',S+'QExtensionResult',['ATLAS']),
 'A3':('LocalCarrierAtlas.p7-a3-consume-descent',T+'P7AuditInputs$Descent',S+'A3SelectorTheoremResult',['ATLAS','Q']),
 'REFERENCE':('CCDRFinitePath.p7-fermionic-realization',V,S+'FermionicRealizationResult',[]),
 'FERMION':('LocalCarrierAtlas.p7-fermionic-consume-a3',T+'P7AuditInputs$Fermion',S+'FermionicRealizationResult',['A3','REFERENCE'])}
P7=list(NODES)[11:]


def verify_document(doc):
    count=0
    def check(ok,label):
        nonlocal count
        if not ok:
            raise AssertionError(label)
        count+=1
    check(doc['schema']=='SST101CurrentFlow-v1' and doc['trace_valid'] is True,'current valid trace schema,not legacy physical gate')
    mode,branch=doc['mode'],doc['branch'];check(mode in ('STRICT','SPLIT_ALL','FIXTURE') and branch in ('P7','COMPACTIFICATION','BOTH'),'closed mode and branch')
    check(doc['operation']=='CCDRFinitePath.sst101-current-'+mode.lower().replace('_','-'),'actual mode operation')
    uuid.UUID(doc['run_id'])
    request=json.loads(doc['input_canonical']);check(digest(doc['input_canonical'])==doc['input_hash'] and request['schema']=='SST101CurrentRequest-v1' and request['branch']==branch and request['fixture']==(mode=='FIXTURE'),'root complete input binding and fixture separation')
    check(doc['native_physical_gate_evaluated'] is False and doc['historical_gate_recomputed'] is False and doc['historical_gate_denominator']==10 and doc['full_current_graph_claimed'] is False,'diagnostic route not a changed or positive physical gate')
    check(doc['historical_required_producers']==['fold-trigger-reached','fold-selection-subspace','fold-metric-reset','cascade-capacity-ratio','cascade-burst','p7-descent','a3-selector-theorem','p7-fermionic-realization','e8-kac-scan','fold-kk-action-criterion'],'actual historical producer list preserved,not a new denominator')
    expected=[]
    if branch!='P7':
        c=json.loads(request['compactification']);expected=['LAW','TRANSITION']+[k for k,f in [('FRAME','frame'),('FLAG','spectral'),('RESTRICTION','restriction')] if c[f] is not None]+['DIFFERENTIAL','RESET','RANKS','FIELDS','CONTENT','CASCADE']
    else:
        check(request['compactification'] is None,'P7 has no compactification input')
    if branch!='COMPACTIFICATION':
        check(request['atlas_query'] is not None,'explicit atlas query')
        expected+=P7
    else:
        check(request['atlas_query'] is None,'compactification has no P7 input')
    check([e['node'] for e in doc['entries']]==expected,'complete selected route order,not all current arrows')
    seen={};parsed={}
    for e in doc['entries']:
        name=e['node'];op,ic,oc,parents=NODES[name];producer='p7-fermionic-realization' if name=='REFERENCE' else op
        check(e['run_id']==doc['run_id'] and (e['operation'],e['producer'],e['input_class'],e['output_class'])==(op,producer,ic,oc),'exact owner,address and qualified types')
        check(digest(e['input_canonical'])==e['input_hash'] and digest(e['output_canonical'])==e['output_hash'],'full current input/output hashes')
        check(e['consumed_parents']==[p+'='+seen[p]['output_hash'] for p in parents],'actual preceding complete-content parent hashes')
        check(all((name in P7)==(p in P7) for p in parents),'no uncertified cross-stream data edge')
        output=json.loads(e['output_canonical']);parsed[name]=output
        if name=='CASCADE':
            output=json.loads(output['state'])
        if 'certificate' in output:
            ex=output['certificate']['execution'];payload=json.loads(dumps(output));del payload['certificate']['execution'];text=dumps(payload)
            check(output['operation']==ex['operation_id']==producer and ex['run_id'].startswith(producer+':'),'actual certified producer binding')
            check(digest(ex['input_canonical'])==ex['input_hash'] and digest(text)==ex['payload_sha256'],'certificate canonical input and pre-execution payload')
            check(digest(producer+'\n'+ex['input_hash']+'\n'+ex['region']+'\n'+ex['provenance']+'\n'+text)==ex['output_hash'],'certificate exact output identity')
        elif name!='ATLAS':
            check(output['operation']==producer and digest(output['input_canonical'])==output['input_hash'],'raw actual producer and canonical input')
            check(digest(producer+'\n'+output['input_hash']+'\n'+output['region']+'\n'+output['provenance']+'\n'+output['payload'])==output['output_hash'],'raw exact output identity')
            if name!='LAW':
                check(output['input_canonical']==e['input_canonical'],'actual raw producer consumed recorded argument')
        if name in ('MATRICES','PATHS','TRANSPORTERS','ORIENTATION','INTRINSIC','Q'):
            check(e['input_canonical']==seen['ATLAS']['output_canonical'],'actual atlas consumed,not hidden reconstruction')
            a=parsed['ATLAS'];length=lambda s:len(s.encode('utf-16-le'))//2;canonical='LocalCarrierAtlas-v1\n'+str(length(a['id']))+':'+a['id']+'\n'+str(length(a['provenance']))+':'+a['provenance']+'\n'+str(a['total'])+'\n'+'['+', '.join(str(x) for x in a['complexes'])+']';check(output['certificate']['execution']['input_canonical']==canonical,'actual atlas bound inside native certificate')
        if name=='FRAME':
            check(output['certificate']['execution']['input_canonical']==e['input_canonical'],'source-frame argument bound without recomputation')
        if name in ('TRANSITION','DIFFERENTIAL','CONTENT'):
            field={'TRANSITION':'transition','DIFFERENTIAL':'reset','CONTENT':'transfer'}[name];check(e['input_canonical']==c[field],'root raw input actually used')
        if name=='TRANSITION':
            check(e['input_canonical'].split('\n',1)[0]==digest(seen['LAW']['input_canonical']),'law inspection and transition share actual law input,not a data-result edge')
        if name in ('RANKS','FIELDS'):
            parent='DIFFERENTIAL' if name=='RANKS' else 'RESET';check(e['input_canonical']==seen[parent]['output_canonical'],'actual raw reset parent consumed')
        if name=='RESET':
            p=parsed['DIFFERENTIAL'];prefix=p['run_id']+';operation='+p['operation']+';hash='+p['output_hash']+';pre='
            check(e['input_canonical'].startswith(prefix),'reset uses actual produced differential invocation')
            post=parsed['TRANSITION']['payload'].split('\n')[1]
            check(e['input_canonical'].startswith(prefix+post+';constraints='),'reset uses actual transition post-state,never absent pre-state fallback')
        if name=='A3':
            a=json.loads(e['input_canonical'].split('\n',1)[1]);check(a['q_payload']==seen['Q']['output_canonical'] and output['certificate']['q_parent_payload']==seen['Q']['output_canonical'] and output['certificate']['q_parent_hash']==digest(seen['Q']['output_canonical']),'actual Q consumed and retained by A3')
        if name=='FERMION':
            a=json.loads(e['input_canonical'].split('\n',1)[1]);check(a['a3_payload']==seen['A3']['output_canonical'] and a['reference_payload']==seen['REFERENCE']['output_canonical'],'actual A3/reference inputs consumed')
            check(output['certificate']['native_a3_parent_payload']==a['a3_payload'] and output['certificate']['conditional_fermion_parent_payload']==a['reference_payload'],'actual fermion parent payloads retained')
        seen[name]=e
    inventory=doc['registered_arrow_inventory'];catalogue=inventory['catalogue'];check(doc['registered_arrow_inventory_complete'] is True and digest(dumps(catalogue))==inventory['definition_hash'],'complete actual-owner catalogue binding')
    owners={};definitions={};groups={}
    for owner in catalogue['owners']:
        contract=json.loads(owner['contract']);check(digest(owner['contract'])==owner['hash'] and len(contract['compiled_owner_sha256'])==64 and contract['class'] not in owners,'unique compiled owner contract and documentation binding');owners[contract['class']]=(owner['hash'],owner['registered_operations'])
    check(set(owners)=={'algebra.concrete.'+x for x in ['NativeLocalDynamicsAlgebra','NativeResetDifferentialAlgebra','CompactificationCascadeAlgebra','EquivariantLocalCarrierDescentAlgebra','CCDRFinitePathAlgebra']},'all actual compactification/P7/integration owners,not a replacement registry')
    owner_counts={k:0 for k in owners}
    for raw in catalogue['arrows']:
        a=json.loads(raw['definition_canonical']);check(digest(raw['definition_canonical'])==raw['definition_hash'] and a['id'] not in definitions and a['owner'] in owners and a['owner_contract_hash']==owners[a['owner']][0],'actual unique typed producer definition hash');definitions[a['id']]=a;owner_counts[a['owner']]+=1
        check(a['provenance']=='REGISTRATION_CONTRACT_NOT_A_NATIVE_SCIENTIFIC_CERTIFICATE' and a['hypotheses']=='actual registered carrier predicates;not evaluated without typed input','registration does not certify hypotheses or provenance')
        for cls in {a['input_class'],a['second_input_class']}-{None}:groups.setdefault(cls,[]).append(a['id'])
    check(all(owner_counts[k]==owners[k][1] for k in owners) and {k:sorted(v) for k,v in groups.items()}==catalogue['consumer_groups'],'complete producer/possible-consumer catalogue without quadratic duplicated edges')
    check(catalogue['native_physical_admission_implied'] is False,'compatible carrier types are not a native bridge')
    for e in doc['entries']:
        a=definitions[e['operation']];check((a['input_class'],a['output_class'])==(e['input_class'],e['output_class']),'actual traced arrow belongs to the real typed registry inventory')
    origin=doc['current_common_origin_audit'];trace=doc['run_id']+'\n'+mode+'\n'+doc['input_canonical']+'\n'+inventory['definition_hash']
    for e in doc['entries']:trace+='\n'+e['operation']+'='+e['input_hash']+':'+e['output_hash']
    check(origin['schema']=='S101CurrentCommonOrigin-v1' and origin['trace_hash']==digest(trace) and origin['mode']==mode,'current necessity audit bound to actual complete trace and mode')
    check(origin['historical_gate_denominator']==10 and origin['historical_gate_recomputed'] is False and origin['expanded_13_obligation_map_claimed'] is False,'three separate chain audits do not redefine the ten-arrow denominator')
    def bindings(names):return [n+'='+seen[n]['operation']+':'+seen[n]['output_hash'] for n in names if n in seen]
    qa='Q' in parsed and 'A3' in parsed;fp='FERMION' in parsed and 'A3' in parsed;both=qa and 'RESET' in parsed
    q=parsed['Q']['certificate'] if qa else {};a3=parsed['A3']['certificate'] if qa else {};f=parsed['FERMION']['certificate'] if fp else {}
    def admitted(p,m):return p['provenance'] in ({'NATIVE','DERIVED','SOURCE_CONDITIONAL'} if m=='SPLIT_ALL' else {'NATIVE','DERIVED'}) and all(x in ('PASS','NOT_APPLICABLE') for x in p['hypotheses'].values())
    qa_proof=qa and a3['selected_native'] is True and q['global_existence'] is True and all(a3.get(k) is not None for k in ('target_group','target_action','selector_map'))
    qa_mode=qa_proof and mode!='FIXTURE' and all(admitted(parsed[n],mode) for n in ('Q','A3'));qa_native=qa_mode and all(admitted(parsed[n],'STRICT') for n in ('Q','A3'))
    names=['actual_chiral_module','Dirac_operator_connection_and_domain','first_order_and_KO_relations','elliptic_index_with_analytic_domain','full_anomalies_on_actual_derived_modules','native_induced_E8_objects']
    f_proof=fp and a3['selected_native'] is True and all(f.get(k) is not None for k in ('actual_native_constructor_module','actual_native_spacetime_factor','actual_native_operator_domain')) and all(f['independent_extensions'].get(k)=='CERTIFIED_NATIVE' for k in names)
    f_mode=f_proof and mode!='FIXTURE' and all(admitted(parsed[n],mode) for n in ('A3','FERMION'));f_native=f_mode and all(admitted(parsed[n],'STRICT') for n in ('A3','FERMION'))
    expected_origin=[('fold->Q',both,False,False,False,'BOTH_BRANCHES_NOT_REQUESTED' if not both else 'CURRENT_Q_PRODUCER_CONSUMES_ATLAS_NOT_CERTIFIED_POST_FOLD_TO_P7_BRIDGE',bindings(['RESET','ATLAS','Q'])),('Q->A3',qa,qa,qa_mode,qa_native,'P7_BRANCH_NOT_REQUESTED' if not qa else 'A3_PREREQUISITE_FAILED:'+a3['first_failing_condition'] if not qa_proof else 'CHECKED_CURRENT_PARENTS',bindings(['Q','A3'])),('finite/fermion/E8/index',fp,fp,f_mode,f_native,'P7_BRANCH_NOT_REQUESTED' if not fp else 'ACTUAL_NATIVE_MODULE_SPIN_DIRAC_E8_INDEX_OR_ANOMALY_CERTIFICATE_MISSING' if not f_proof else 'CHECKED_CURRENT_PARENTS',bindings(['A3','REFERENCE','FERMION']))]
    check(len(origin['chains'])==3,'all three current chains tested separately')
    for row,(name,requested,lineage,allowed,native,reason,refs) in zip(origin['chains'],expected_origin):check(row=={'chain':name,'requested':requested,'typed_lineage_valid':lineage,'admitted_in_mode':bool(allowed),'native_closed':bool(native),'reason':reason,'actual_producer_bindings':refs},'current chain recomputed from actual typed parents,not a success oracle')
    check(origin['verdict']=='COMMON_ORIGIN_NOT_DERIVED','the actual atlas-only Q input cannot certify a post-fold native bridge')
    return {'checks':count,'failures':0,'mode':mode,'branch':branch,'run_id':doc['run_id'],'registered_arrows':len(definitions),'common_origin':origin['verdict'],'scope':'independent structure,registration and actual-parent necessity audit;domain mathematics requires separate exact checkers','full_170_acceptance':False}


def main(argv=None):
    parser=argparse.ArgumentParser();parser.add_argument('--input',default=os.environ.get('SESSION101_CURRENT_FLOW_RAW'));parser.add_argument('--output',required=True);args=parser.parse_args(argv)
    if not args.input:
        parser.error('actual Java current-flow export required;set SESSION101_CURRENT_FLOW_RAW or --input')
    path=Path(args.input);files=sorted(path.glob('*.json')) if path.is_dir() else [path]
    if not files:
        raise AssertionError('no actual current-flow observations;no vacuous pass')
    reports=[]
    for file in files:
        raw=file.read_text();report=verify_document(json.loads(raw));report['input_sha256']=digest(raw);reports.append(report)
    out={'profile':'current-flow-structure','observations':reports,'checks':sum(r['checks'] for r in reports),'failures':0,'full_170_acceptance':False};Path(args.output).write_text(json.dumps(out,indent=2)+'\n');return 0


if __name__=='__main__':
    raise SystemExit(main())
