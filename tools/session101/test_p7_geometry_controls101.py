#!/usr/bin/env python3
"""Final-gate-only corpus-required coefficient/scope controls for the fixed native P7 geometry."""
import argparse,copy,json
from pathlib import Path
from fractions import Fraction as Q
from check_p7_matrices101 import Field
from p7_unit_incidence101 import verify_graph,verify_unit_incidence,verify_relative_graph_geometry
from p7_family_equations101 import verify_family


def require(ok,label):
    if not ok:
        raise AssertionError(label)


def run(comparison,matrices):
    doc=json.loads(Path(comparison).read_text())['certificate']
    raw={c['component']:c for c in json.loads(Path(matrices).read_text())['certificate']['components']}
    graphs=doc['invariant_plane_graphs']
    require(bool(graphs),'actual graph corpus required')
    candidates={c['name']:c for c in doc['candidates']}
    spaces=candidates['INTERTWINER']['self_intertwiner_spaces']
    require(bool(spaces),'actual self-family corpus required')
    tested=[]
    graph=next(iter(graphs.values()));K=Field(graph['field_generators_squared']);native=K.mat(graph['linear_map'])
    verify_graph(K,native,graph,require)
    def rejects(name,thunk):
        try:
            thunk()
        except (AssertionError,ValueError,KeyError,IndexError,TypeError):
            tested.append(name)
            return
        raise AssertionError('SURVIVED: '+name)
    def graph_change(name,edit):
        g=copy.deepcopy(graph);edit(g);rejects(name,lambda:verify_graph(K,native,g,require))
    def coefficient(g):
        co=g['graph_ideal_generators'][0][0][1];co[0][0]=str(-Q(co[0][0]))
    graph_change('graph coefficient sign',coefficient)
    graph_change('source substituted for target',lambda g:g['graph_ideal_generators'][0][0][0].__setitem__(slice(0,21),[1]+[0]*20))
    graph_change('scale open omitted',lambda g:g['open_conditions'].pop())
    graph_change('target Plucker relations omitted',lambda g:g['plucker_ideal_generators'].pop())
    graph_change('native base equations silently omitted',lambda g:g.__setitem__('native_base_ideals_required',False))
    graph_change('wrong coordinate convention',lambda g:g['variables'].__setitem__(10,'p01'))
    nonempty=0;base_controls_done=False
    for row in spaces:
        c=raw[row['component']];K=Field(row['field_generators_squared']);H=[K.mat(h) for h in c['cycle_holonomies']];D=row['dimension'];g=row['unit_incidence_geometry']
        verify_unit_incidence(K,c,H,D,g,require)
        relative=row['relative_graph_geometry'];verify_relative_graph_geometry(K,c,H,D,relative,require)
        def relative_change(name,edit):
            changed=copy.deepcopy(relative);edit(changed);rejects(name,lambda:verify_relative_graph_geometry(K,c,H,D,changed,require))
        def geometry_change(name,edit):
            changed=copy.deepcopy(g);edit(changed);rejects(name,lambda:verify_unit_incidence(K,c,H,D,changed,require))
        if not base_controls_done:
            geometry_change('wrong commutant dimension',lambda x:x.__setitem__('commutant_dimension',D+1))
            geometry_change('wrong native block type',lambda x:x['native_block_types'][0].__setitem__(0,x['native_block_types'][0][0]+1))
            geometry_change('false affine closure classification',lambda x:x.__setitem__('full_affine_singular_locus_classified',True))
            geometry_change('false expanded saturation certificate',lambda x:x.__setitem__('expanded_saturation_basis_computed',True))
            geometry_change('false physical selector',lambda x:x.__setitem__('native_physical_selector_derived',True))
            relative_change('graph confused with fixed-plane stabilizer',lambda x:x.__setitem__('scheme','FIXED_PLANE_STABILIZER_INCIDENCE'))
            relative_change('nonunit promoted to global Grassmann map',lambda x:x.__setitem__('nonunit_maps_are_global_grassmann_transporters',True))
            relative_change('false graph connection',lambda x:x.__setitem__('native_physical_connection_derived',True))
            basis=[K.mat(b) for b in row['basis']];family=row['parameterized_plane_graph']
            verify_family(K,basis,family,require,graph=True)
            def factored_change(name,edit):
                changed=copy.deepcopy(family);edit(changed['factored_generators']);rejects(name,lambda:verify_family(K,basis,changed,require,graph=True))
            factored_change('missing factored graph generator',lambda x:x['graph_row_pairs'].pop())
            factored_change('missing factored affine entry',lambda x:x['affine_matrix_entries'].pop())
            factored_change('altered straight-line polynomial semantics',lambda x:x.__setitem__('definition','p equals q'))
            factored_change('false factored resource frontier',lambda x:x.__setitem__('frontier',{'reason':'invented'}))
            base_controls_done=True
        if g['components'] and not nonempty:
            relative_change('wrong relative product dimension',lambda x:x['components'][0].__setitem__('graph_dimension',x['components'][0]['graph_dimension']+1))
            relative_change('missing relative graph component',lambda x:x['components'].pop())
            relative_change('false relative graph target plane',lambda x:x['components'][0]['target_plane_basis'].__setitem__(0,copy.deepcopy(x['components'][0]['target_plane_basis'][1])))
            geometry_change('wrong parabolic fibre dimension',lambda x:x['components'][0].__setitem__('parabolic_fibre_dimension',x['components'][0]['parabolic_fibre_dimension']+1))
            geometry_change('missing rank-vector component',lambda x:x['components'].pop())
            geometry_change('duplicate rank-vector component',lambda x:x['components'].append(copy.deepcopy(x['components'][0])))
            geometry_change('rank-one sample',lambda x:x['components'][0]['plane_basis'].__setitem__(0,copy.deepcopy(x['components'][0]['plane_basis'][1])))
            geometry_change('nonunit sample witness',lambda x:x['components'][0]['unit_witness'][0][0][0].__setitem__(0,'0'))
            nonempty+=1
    require(nonempty==1,'a real nonempty native incidence required;no skipped sample controls')
    return {'authored_control_scope':'native fixed-map coefficients and split semisimple unit incidence','controls_rejected':tested,'control_count':len(tested),'full_170_acceptance':False}


if __name__=='__main__':
    parser=argparse.ArgumentParser();parser.add_argument('comparison');parser.add_argument('matrices');args=parser.parse_args();print(json.dumps(run(args.comparison,args.matrices),indent=2))
