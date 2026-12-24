#!/usr/bin/env python3
"""Final-gate-only structural falsifiers; requires actual Java current-flow exports."""
import argparse,copy,json
from pathlib import Path
from check_current_flow101 import verify_document
from check_p7_matrices101 import digest,dumps


def run(folder):
    assert dumps({'s':'line\nnext\\n'})=='{"s":"line\\u000anext\\\\n"}', 'TypedJson newline and literal backslash+n remain distinct'
    assert json.loads(dumps({'s':''.join(chr(i) for i in range(32))}))=={'s':''.join(chr(i) for i in range(32))}, 'all control characters round-trip without changing native canonical bytes'
    docs=[json.loads(p.read_text()) for p in sorted(Path(folder).glob('*.json'))]
    if not docs:
        raise AssertionError('actual Java current-flow corpus required;no skipped controls')
    for doc in docs:
        verify_document(doc)
    compact=next((d for d in docs if d['branch']=='COMPACTIFICATION'),None)
    p7=next((d for d in docs if d['branch']=='P7'),None)
    if compact is None or p7 is None:
        raise AssertionError('both independent actual branch observations required')
    rejected=[]
    def control(name,original,edit):
        doc=copy.deepcopy(original);edit(doc)
        try:
            verify_document(doc)
        except (AssertionError,ValueError,KeyError,TypeError,IndexError):
            rejected.append(name)
            return
        raise AssertionError('SURVIVED: '+name)
    control('qualified class spoof',compact,lambda d:d['entries'][0].__setitem__('output_class','spoof.TransitionState'))
    control('changed historical denominator',compact,lambda d:d.__setitem__('historical_gate_denominator',13))
    control('changed historical producer list',compact,lambda d:d['historical_required_producers'].pop())
    control('diagnostic promoted to physical gate',p7,lambda d:d.__setitem__('native_physical_gate_evaluated',True))
    control('partial graph promoted to full graph',p7,lambda d:d.__setitem__('full_current_graph_claimed',True))
    control('mode relabel without its operation',compact,lambda d:d.__setitem__('mode','SPLIT_ALL' if d['mode']=='STRICT' else 'STRICT'))
    control('producer invocation removed',compact,lambda d:d['entries'].pop())
    control('cross-stream parent',p7,lambda d:next(e for e in d['entries'] if e['node']=='A3')['consumed_parents'].append('TRANSITION='+compact['entries'][1]['output_hash']))
    def wrong_parent(d):
        e=next(e for e in d['entries'] if e['node']=='A3');x=json.loads(e['input_canonical'].split('\n',1)[1]);x['q_payload']=next(e for e in d['entries'] if e['node']=='MATRICES')['output_canonical'];e['input_canonical']='P7DescentInput-v1\n'+dumps(x);e['input_hash']=digest(e['input_canonical'])
    control('rehashed A3 input uses another typed payload',p7,wrong_parent)
    def wrong_raw_input(d):
        e=next(e for e in d['entries'] if e['node']=='RESET');e['input_canonical']=e['input_canonical'].replace(';pre=',';pre=UNCONSUMED_PRESTATE:',1);e['input_hash']=digest(e['input_canonical'])
    control('rehashed reset argument not consumed',compact,wrong_raw_input)
    control('source absence relabelled common origin',p7,lambda d:d['current_common_origin_audit'].__setitem__('verdict','COMMON_ORIGIN_DERIVED_ON_CURRENT_CERTIFIED_CHAINS'))
    control('valid lineage promoted to native fermion',p7,lambda d:d['current_common_origin_audit']['chains'][2].__setitem__('native_closed',True))
    control('current audit shortens historical denominator',p7,lambda d:d['current_common_origin_audit'].__setitem__('historical_gate_denominator',3))
    control('current audit bound to another invocation',p7,lambda d:d['current_common_origin_audit'].__setitem__('trace_hash','0'*64))
    def omitted_consumer(d):
        inv=d['registered_arrow_inventory'];groups=inv['catalogue']['consumer_groups'];next(v for v in groups.values() if v).pop();inv['definition_hash']=digest(dumps(inv['catalogue']))
    control('rehashed actual registry consumer omitted',p7,omitted_consumer)
    both=next((d for d in docs if d['branch']=='BOTH'),None)
    if both is None:raise AssertionError('actual BOTH observation required for no-bridge falsifier')
    control('independent atlas input promoted to post-fold bridge',both,lambda d:d['current_common_origin_audit']['chains'][0].__setitem__('typed_lineage_valid',True))
    return {'profile':'current-flow-structure-controls','controls_rejected':rejected,'control_count':len(rejected),'scope':'route/type/binding falsifiers,not mathematical producer acceptance','full_170_acceptance':False}


if __name__=='__main__':
    parser=argparse.ArgumentParser();parser.add_argument('folder');args=parser.parse_args();print(json.dumps(run(args.folder),indent=2))
