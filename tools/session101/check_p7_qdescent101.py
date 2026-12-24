#!/usr/bin/env python3
"""Exact audit of native vertices, all overlap addresses and actual union/joint graphs.

Reuses the independent Fraction/multiquadratic matrix and raw-polar checkers;
never imports Java expected values or treats a reported dimension as a proof.
"""
import argparse,collections,hashlib,itertools,json,time
from pathlib import Path
from fractions import Fraction as Q
from check_p7_matrices101 import Field,Span,verify as verify_matrices,dumps,digest
from check_p7_paths101 import verify as verify_paths

def basis_key(b):return tuple(tuple((str(Q(a)),str(Q(z))) for a,z in row) for row in b)
def verify(folder,native_matrices,native_paths):
    start=time.monotonic();D=Path(folder);checks=0
    def check(ok,label):
        nonlocal checks
        if not ok:raise AssertionError(label)
        checks+=1
    def load(p):
        p=Path(p);check(p.stat().st_size<=16*1024*1024,'16MiB observation cap');return json.loads(p.read_text())
    def certificate(name):return load(D/(name+'.json'))['certificate']
    native=verify_matrices(native_matrices);np=verify_paths(native_paths,native_matrices)
    native_doc=load(native_paths);nm=load(native_matrices)
    native_by={c['component']:c for c in nm['certificate']['components']};native_class={c['component']:c['status'] for c in native['components']}
    class_code={'OBSTRUCTED_EMPTY':0,'DETERMINED':1,'MODULI':2}
    frames={};components={};occ=collections.defaultdict(list);base_edges=[]
    for c in native_doc['certificate']['components']:
        ci,ki=map(int,c['component'].split(':'));components[(ci,ki)]=c
        for v in c['vertex_frames']:
            addr=(ci,ki,v['vertex']);key=basis_key(v['rref_basis_gaussian_pairs']);check(addr not in frames,'unique actual native vertex address');frames[addr]=(key,v);occ[key].append(addr)
        byvertex={v['vertex']:basis_key(v['rref_basis_gaussian_pairs']) for v in c['vertex_frames']}
        for e in c['oriented_edge_pairs']:base_edges.append((ci,frozenset(byvertex[v] for v in e['edge']),False))
    by_cv={(a[0],a[2]):b[0] for a,b in frames.items()}
    for e in native_doc['certificate']['singular_edges']:base_edges.append((e['complex'],frozenset(by_cv[(e['complex'],v)] for v in e['edge']),True))
    shared={k:v for k,v in occ.items() if len({a[0] for a in v})>1}
    fp=certificate('fibre-products');fibre_by_hash={};all_fibres=set()
    for row in fp['rows']:
        key=basis_key(row['raw_fibre_basis_gaussian_pairs']);check(key in shared and key not in all_fibres,'one row for an actual shared raw fibre');all_fibres.add(key)
        h=digest(row['raw_fibre_key']);check(h==row['fibre_sha256'] and h not in fibre_by_hash,'source raw-fibre identity hash')
        addresses={tuple(a) for a in row['source_occurrence_addresses']};check(addresses==set(shared[key]),'every exact shared-fibre occurrence, no invented/omitted address')
        check(set(row['complexes'])=={a[0] for a in addresses} and row['occurrences']==len(addresses),'shared-fibre complex/occurrence counts')
        fibre_by_hash[h]=(key,row)
    check(all_fibres==set(shared) and len(all_fibres)==fp['shared_fibres'],'complete shared-fibre inventory')
    ext=certificate('extensions');actual=set();nonroot=determined=0;plane_at={};unique_comparisons=[]
    for row in ext['rows']:
        label=row['component'];ci,ki=map(int,label.split(':'));source=components[(ci,ki)];F=Field(row['field_generators_squared']);expected=native_class[label]
        check(row['field_generators_squared']==source['field_generators_squared'],'extension field is its actual native component field')
        point=row.get('root_plane_basis');B=None
        if point is not None:
            check(expected=='DETERMINED','no moduli/empty point selection');B=[[F.read(x) for x in v] for v in point];check(len(B)==2 and F.rank(B)==2,'unique-plane exported basis has rank2');S=Span(F)
            for b in B:S.add(b)
            for H in native_by[label]['cycle_holonomies']:
                for b in B:check(S.has(F.mv(F.mat(H),b)),'unique root point solves all independently verified holonomy equations')
        for v in row['vertex_extensions']:
            a=tuple(v['source_address']);check(a not in actual and a in frames,'one explicit extension per actual native vertex');actual.add(a)
            check(a[:2]==(ci,ki) and v['vertex']==a[2],'component/vertex address consistency');native_v=frames[a][1];T=F.mat(v['root_to_vertex'])
            check(T==F.mat(native_v['from_root']) and v['parent']==native_v['parent'],'extension uses the actual independently reconstructed native word')
            check(v['is_root']==(a[2]==source['root']),'actual root versus non-root');nonroot+=not v['is_root'];determined+=expected=='DETERMINED'
            check(v['status'].startswith({'DETERMINED':'DETERMINED','MODULI':'MODULI','OBSTRUCTED_EMPTY':'OBSTRUCTED'}[expected]),'extension status follows exact native variety, not type totals')
            if B is not None:
                image=[F.mv(T,b) for b in B];check([[F.read(x) for x in b] for b in v['plane_basis_at_vertex']]==image,'every explicit unique plane is transported exactly');plane_at[a]=(F,image)
            else:check('plane_basis_at_vertex' not in v,'unselected family/absent point never default-filled')
    check(actual==set(frames) and len(actual)==ext['vertices_on_components']==ext['vertices_total'],'every actual vertex on the complete native atlas addressed')
    check(nonroot==ext['non_root_extensions'] and determined==ext['vertices_determined'],'exact extension totals independently recounted')
    ov=certificate('overlaps');expected_pairs={frozenset((a,b)):key for key,addresses in shared.items() for a,b in itertools.combinations(addresses,2) if a[0]!=b[0]};seen=set();reasons=collections.Counter()
    for row in ov['candidate_rows']:
        a,b=tuple(row['left']),tuple(row['right']);pair=frozenset((a,b));check(pair in expected_pairs and pair not in seen,'every overlap pair is an actual unique pair of raw-equal fibres');seen.add(pair)
        key=expected_pairs[pair];check(fibre_by_hash[row['fibre_sha256']][0]==key,'overlap belongs to its actual shared raw fibre')
        ca=class_code[native_class[f'{a[0]}:{a[1]}']];cb=class_code[native_class[f'{b[0]}:{b[1]}']];lo,hi=sorted((ca,cb));reason='BOTH_UNIQUE' if lo==hi==1 else 'ONE_EMPTY_INV2' if lo==0 else 'UNIQUE_AND_MODULI' if lo==1 else 'BOTH_MODULI'
        check((ca,cb)==(row['left_certified_class'],row['right_certified_class']) and row['reason']==reason,'individual overlap reason from independently certified local varieties');reasons[reason]+=1
        if reason=='BOTH_UNIQUE':
            FA,BA=plane_at[a];FB,BB=plane_at[b];check(FA.rad==FB.rad,'unique-overlap comparison in the actual same native field');S=Span(FA)
            for v in BA:S.add(v)
            for v in BB:S.add(v)
            unique_comparisons.append({'left':a,'right':b,'intersection_dimension':4-len(S),'same_plane':len(S)==2})
            check(len(S) in (2,3,4),'exact ambient unique-plane comparison, no default equality')
    check(seen==set(expected_pairs) and len(seen)==ov['pairs'],'complete overlap recount, no default/duplicate/missing rows');check(dict(reasons)==ov['rows'],'reason totals independently recomputed')
    joint=[];aggregate=native['checks']+np['checks']
    for prefix,hash_value in [('glued',None)]+[(f'shared-{i:02d}',r['fibre_sha256']) for i,r in enumerate(fp['rows'],1)]:
        mp=D/(prefix+'-matrices.json');pp=D/(prefix+'-paths.json');md=load(mp);pd=load(pp)
        mr=verify_matrices(mp,'LocalCarrierAtlas.p7-'+('glued' if hash_value is None else 'shared')+'-matrix-presentation');pr=verify_paths(pp,mp,'LocalCarrierAtlas.p7-'+('glued' if hash_value is None else 'shared')+'-path-presentation');aggregate+=mr['checks']+pr['checks']
        cxs={a[0] for a in frames} if hash_value is None else set(fibre_by_hash[hash_value][1]['complexes'])
        expected_vertices={key for a,(key,v) in frames.items() if a[0] in cxs};expected_edges={e for ci,e,s in base_edges if ci in cxs};expected_singular={e for ci,e,s in base_edges if ci in cxs and s};actual_vertices={};actual_edges=set();actual_singular=set()
        for c in pd['certificate']['components']:
            for v in c['vertex_frames']:
                key=basis_key(v['rref_basis_gaussian_pairs']);check(v['vertex'] not in actual_vertices,'joint graph vertex index unique across components');actual_vertices[v['vertex']]=key
            for e in c['oriented_edge_pairs']:actual_edges.add(frozenset(actual_vertices[v] for v in e['edge']))
        for e in pd['certificate']['singular_edges']:
            edge=frozenset(actual_vertices[v] for v in e['edge']);actual_edges.add(edge);actual_singular.add(edge)
        check(set(actual_vertices.values())==expected_vertices and len(actual_vertices)==len(expected_vertices),'joint graph is precisely the union of actual source fibres')
        check(actual_edges==expected_edges and actual_singular==expected_singular,'joint graph is precisely the union of actual native edges, with actual singular edges excluded')
        if hash_value is not None:
            check(actual_vertices[0]==fibre_by_hash[hash_value][0],'joint graph rooted at the queried actual shared fibre');root_component=next(c for c in pd['certificate']['components'] if c['root']==0);root_status=next(c['status'] for c in mr['components'] if c['component']==root_component['component'])
            value=fibre_by_hash[hash_value][1]['fibre_product'];check(value=={'OBSTRUCTED_EMPTY':'EMPTY','DETERMINED':'UNIQUE'}.get(root_status,value) and (root_status!='MODULI' or value.startswith('MODULI')),'legacy glued-subatlas constraint is the exact joint root Inv2, not automatically a single-fibre equaliser')
        joint.append({'query':md['certificate']['query'],'matrix':mr,'path':pr,'vertices':len(actual_vertices),'edges':len(actual_edges)})
    gd=certificate('descent');global_status=[c['status'] for c in joint[0]['matrix']['components']];exists=not any(s=='OBSTRUCTED_EMPTY' for s in global_status)
    check(gd['existence']==exists,'global existence from independently certified actual glued graph');check(gd['section_uniqueness']=='NOT_ASSERTED' and gd['local_choice_made'] is False and gd['cech_h1_used_without_cover'] is False,'object/section/cohomology firewalls')
    a3=certificate('a3');check(a3['geometric_to_carrier_map']=='ABSENT' and not a3['invariant_used_as_selector'],'spatial spectral object not promoted through an absent typed bridge')
    for row in a3['candidates']:
        first=next((k for k in ('equivariance','existence','uniqueness','compatibility') if row[k] is not True),'NONE');check(first==row['first_failing_condition'] and first!='NONE','A3 necessary-condition rejection and first failure')
        if row['candidate']=='global Q descent output':check(row['existence']==exists,'A3 global-Q prerequisite reconciles independently derived descent result')
    return {'status':'PASS_SCOPED','profile':'EXACT_NATIVE_VERTEX_OVERLAP_JOINT_GRAPH_DESCENT_AND_A3_NECESSARY_CONDITIONS','checks':checks+aggregate,'reconciliation_checks':checks,'native_matrix_checks':native['checks'],'native_path_checks':np['checks'],'vertices':len(frames),'non_root_extensions':nonroot,'overlap_candidates':len(seen),'overlap_reasons':dict(reasons),'shared_fibres':len(shared),'unique_overlap_comparisons':unique_comparisons,'legacy_fibre_product_semantics':'GLUED_SUBATLAS_CONSTRAINT_NOT_IDENTIFIED_WITH_SINGLE_FIBRE_EQUALISER','joint_presentations':joint,'global_existence':exists,'A3_scope':'Necessary-condition rejection on actual candidate inputs; not a positive arbitrary-group equivariance/selector theorem','uses_Java_expected_values':False,'full_170_acceptance':False,'elapsed_seconds':round(time.monotonic()-start,3),'inputs':{p.name:hashlib.sha256(p.read_bytes()).hexdigest() for p in sorted(D.glob('*.json'))}}

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('observations');p.add_argument('--native-matrices',required=True);p.add_argument('--native-paths',required=True);p.add_argument('--output',required=True);a=p.parse_args();r=verify(a.observations,a.native_matrices,a.native_paths);Path(a.output).write_text(json.dumps(r,indent=2)+'\n');print('PASS',r['checks'],'checks;',r['overlap_candidates'],'overlaps;',r['shared_fibres'],'shared fibres',flush=True)
