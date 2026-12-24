#!/usr/bin/env python3
"""Final-gate-only rehashed mathematical falsifiers; actual Java/native matrix corpus required."""
import argparse,copy,json
from fractions import Fraction
from pathlib import Path
from check_p7_matrices101 import dumps,digest
from check_p7_intertwiner101 import verify_document


def rebind(doc):
    e=doc['certificate']['execution'];body=copy.deepcopy(doc);body['certificate'].pop('execution');payload=dumps(body);e['payload_sha256']=digest(payload);e['provenance']=doc['provenance'];e['input_hash']=digest(e['input_canonical']);e['output_hash']=digest('\n'.join(str(e[k]) for k in ['operation_id','input_hash','region','provenance'])+'\n'+payload)


def main():
    p=argparse.ArgumentParser();p.add_argument('folder');p.add_argument('matrices');a=p.parse_args();native=json.loads(Path(a.matrices).read_text());docs=[json.loads(f.read_text()) for f in sorted(Path(a.folder).glob('*.json'))]
    if not docs:raise AssertionError('actual Java corpus required;no skipped controls')
    for doc in docs:verify_document(doc,native)
    positive=next(d for d in docs if d['certificate']['matching']=='NATIVE_SELF' and d['certificate'].get('invertible_status')=='YES' and d['certificate'].get('nonzero_singular_over_K')=='YES' and d['certificate'].get('source_generators'))
    declared=next(d for d in docs if d['certificate']['matching']=='DECLARED_BIJECTION');missing=next(d for d in docs if d['certificate']['matching']=='NOT_SUPPLIED');rejected=[]
    def control(label,base,edit):
        d=copy.deepcopy(base);edit(d);rebind(d)
        try:verify_document(d,native)
        except (AssertionError,ValueError,KeyError,TypeError,IndexError):rejected.append(label);return
        raise AssertionError('SURVIVED: '+label)
    control('physical promotion',positive,lambda d:d['certificate'].__setitem__('physical_connection_derived',True))
    control('declared matching relabelled native',declared,lambda d:d.__setitem__('provenance','NATIVE'))
    control('source address changed',positive,lambda d:d['certificate']['source_address'].__setitem__(0,999))
    control('false kernel dimension',positive,lambda d:d['certificate'].__setitem__('hom_dimension',0))
    def zero_matrix(d,key):
        H=d['certificate'][key]
        for row in H:
            for scalar in row:
                for pair in scalar:pair[0]='0';pair[1]='0'
    control('invertible witness replaced by zero',positive,lambda d:zero_matrix(d,'invertible_witness'))
    control('singular witness replaced by invertible one',positive,lambda d:d['certificate'].__setitem__('nonzero_singular_witness',copy.deepcopy(d['certificate']['invertible_witness'])))
    def wrong_tuple(d):
        scalar=d['certificate']['source_generators'][0][0][0];scalar[0][0]=str(Fraction(scalar[0][0])+1)
    control('wrong actual native tuple',positive,wrong_tuple)
    def duplicate_basis(d):d['certificate']['hom_basis'][0]=copy.deepcopy(d['certificate']['hom_basis'][1])
    control('dependent alleged complete kernel',positive,duplicate_basis)
    def finite_probe_no_go(d):
        c=d['certificate'];c.update(invertible_status='NO',invertible_witness=None,invertible_determinant=None,invertibility_reason='FULL_CARTESIAN_GRID',grid_points_tested=0)
    control('finite probes mislabelled exhaustive',positive,finite_probe_no_go)
    control('missing identification called zero solution space',missing,lambda d:d['certificate'].__setitem__('hom_dimension',0))
    graph_doc=next(d for d in docs if d['certificate'].get('parameterized_plane_graph') and (d['certificate']['parameterized_plane_graph']['parameterized_graph_ideal_generators'] or d['certificate']['parameterized_plane_graph']['partial_polynomial_accumulators']))
    def graph(d):return d['certificate']['parameterized_plane_graph']
    control('graph p/q variable identification',graph_doc,lambda d:graph(d)['variables'].__setitem__(10,'p01'))
    control('target projective open omitted',graph_doc,lambda d:graph(d).__setitem__('open_conditions',['p != 0','det(sum_a t_a*C_a) != 0']))
    control('matrix parameters falsely projectivized',graph_doc,lambda d:graph(d).__setitem__('parameters_projectivized',True))
    control('relative graph called saturated',graph_doc,lambda d:graph(d).__setitem__('saturation_computed',True))
    control('relative graph called decomposed',graph_doc,lambda d:graph(d).__setitem__('variety_decomposition_computed',True))
    def wrong_graph_coefficient(d):
        g=graph(d);rows=g['parameterized_graph_ideal_generators'] or g['partial_polynomial_accumulators'];pair=rows[0]['terms'][0][1][0];q=Fraction(pair[0]);pair[0]=str(q+(2 if q==-1 else 1))
    control('rehashed mixed-minor graph coefficient altered',graph_doc,wrong_graph_coefficient)
    control('graph frontier completion count altered',graph_doc,lambda d:graph(d).__setitem__('parameter_pairs_completed',-1))
    print(json.dumps({'profile':'p7-addressed-intertwiner-controls','controls_rejected':rejected,'control_count':len(rejected),'scope':'mathematical/type/binding falsifiers;not a production-bytecode mutation count','full_170_acceptance':False},indent=2))


if __name__=='__main__':main()
