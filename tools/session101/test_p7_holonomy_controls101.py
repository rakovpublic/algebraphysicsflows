#!/usr/bin/env python3
"""Final-gate-only component falsifiers,not bytecode mutants or a new native physics claim."""
import argparse,copy,json
from pathlib import Path
from check_p7_matrices101 import Field,verify,verify_holonomy_base_actions


def main():
    p=argparse.ArgumentParser();p.add_argument('matrices');a=p.parse_args();verify(a.matrices);doc=json.loads(Path(a.matrices).read_text());component=next(c for c in doc['certificate']['components'] if c.get('cycle_holonomies'));F=Field(component['field_generators_squared']);H=[F.mat(h) for h in component['cycle_holonomies']];key=doc['certificate']['execution']['input_hash'];rejected=[]
    def check(ok,label):
        if not ok:raise AssertionError(label)
    verify_holonomy_base_actions(F,component,H,key,check)
    for label,value in [('plane_existence_derived',True),('emptiness_inferred_from_nonidentity',True),('tautological_fibre_triviality_derived',True),('global_trivialization_derived',True),('matrix_rank',4),('base_variety_action','MOVES_COMMON_INV2_BASE'),('invariance_equations_cycle_index',-1),('is_identity_matrix',not component['holonomy_base_actions'][0]['is_identity_matrix'])]:
        changed=copy.deepcopy(component);changed['holonomy_base_actions'][0][label]=value
        try:verify_holonomy_base_actions(F,changed,H,key,check)
        except (AssertionError,ValueError,KeyError,TypeError,IndexError):rejected.append(label);continue
        raise AssertionError('SURVIVED: '+label)
    print(json.dumps({'profile':'p7-holonomy-base-action-controls','controls_rejected':rejected,'control_count':len(rejected),'scope':'actual component mathematical metadata,independent of envelope digest rejection;not a bytecode mutation count','full_170_acceptance':False},indent=2))


if __name__=='__main__':main()
