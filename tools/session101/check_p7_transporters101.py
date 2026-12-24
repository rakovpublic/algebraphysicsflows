#!/usr/bin/env python3
"""Independent exact five-candidate audit; raw/orthogonal and linear/antilinear/form types stay distinct."""
import argparse,itertools,json,time
from pathlib import Path
from fractions import Fraction as Q
from check_p7_matrices101 import Field,Span,flat,dumps,digest
from p7_family_equations101 import verify_family
from p7_unit_incidence101 import verify_graph,verify_unit_incidence,verify_relative_graph_geometry

def verify(file,paths_file,orientation_file,matrices_file):
    raw=Path(file).read_text();d=json.loads(raw);p=json.loads(Path(paths_file).read_text());o=json.loads(Path(orientation_file).read_text());m=json.loads(Path(matrices_file).read_text());start=time.monotonic();checks=0;F=Field([]);ii=(Q(0),Q(1))
    def check(ok,label):
        nonlocal checks
        if not ok:raise AssertionError(label)
        checks+=1
    def scalar(z):return (Q(z[0]),Q(z[1]))
    def gauss(a):return [[scalar(z) for z in row] for row in a]
    def tr(a):return [list(x) for x in zip(*a)]
    def same(a,b):return F.rank(a)==F.rank(b)==F.rank(a+b)
    def sig(v):return [F.conj(v[(i+5)%10]) for i in range(10)]
    def herm(u,v):return F.sum(F.mul(F.conj(a),b) for a,b in zip(u,v))
    def q(u,v):return F.sum(F.add(F.mul(u[i],v[i+5]),F.mul(u[i+5],v[i])) for i in range(5))
    payload=json.loads(raw);ex=payload['certificate'].pop('execution');text=dumps(payload)
    check(ex['operation_id']==d['operation']=='LocalCarrierAtlas.p7-transporter-comparison','actual registered comparison producer')
    check(digest(ex['input_canonical'])==ex['input_hash'] and digest(text)==ex['payload_sha256'],'canonical comparison identity')
    check(digest('\n'.join(str(ex[x]) for x in ['operation_id','input_hash','region','provenance'])+'\n'+text)==ex['output_hash'],'output binding')
    check(all(not d['certificate'][k] for k in ['winner_selected','fallback_used','native_physical_connection_derived']),'no winner/fallback/physical promotion')
    C={c['name']:c for c in d['certificate']['candidates']};check(set(C)=={'FOLD','POLAR','SIGMA','PAIRING','INTERTWINER'},'five candidate kinds')
    frames={};frame_rows={};component_of={};path_edges={};matrix_components={c['component']:c for c in m['certificate']['components']};orientation={tuple(w['edge_address']):w for w in o['certificate']['systems'][1]['witnesses']}
    for c in p['certificate']['components']:
        ci=int(c['component'].split(':')[0]);K=Field(c['field_generators_squared'])
        for v in c['vertex_frames']:
            key=(ci,v['vertex']);frames[key]=gauss(v['rref_basis_gaussian_pairs']);frame_rows[key]=v;component_of[key]=c['component']
        for e in c['oriented_edge_pairs']:path_edges[(ci,*e['edge'])]=(K,K.mat(e['forward']),e['lambda'])
    singular={(e['complex'],*e['edge']) for e in p['certificate']['singular_edges']}
    addresses=set(orientation);matches=0;graphs=d['certificate']['invariant_plane_graphs'];used_graphs=set();fixed_graphs=[];split_checked=set()
    def graph_for(row,K,root):
        key=row['invariant_plane_graph_id'];check(isinstance(key,str) and key in graphs,'actual graph reference exists');used_graphs.add(key);verify_graph(K,root,graphs[key],check)
    for row in C['FOLD']['rows']:
        key=tuple(row['edge_address']);w=orientation[key];ci,x,y=key;R=gauss(row['vector_map']);check(R==gauss(w['vector_reversal']),'same actual captured fold, not substitute')
        image=[F.mv(R,v) for v in frames[(ci,x)]];ok=same(image,frames[(ci,y)])
        check(ok==row['raw_target_matches'],'actual fold raw target preservation')
        check(row['orientation_on_stated_orthogonal_edge_centre_bit']==1 and row['orientation_on_raw_edge_centre_bit']==(1 if ok else None),'orientation only on stated actual fibre');matches+=ok
        if ok:
            source=component_of[(ci,x)];target=component_of[(ci,y)];sc=matrix_components[source];tc=matrix_components[target];K=Field(sc['field_generators_squared'])
            def lift(z):return (z[0],)+(Q(0),)*(K.n-1)+(z[1],)+(Q(0),)*(K.n-1)
            ambient=K.mm([[lift(z) for z in rr] for rr in R],tr([[lift(z) for z in rr] for rr in frames[(ci,x)]]));piv=[next(i for i,z in enumerate(rr) if z!=F.z) for rr in frames[(ci,y)]];M=[ambient[i] for i in piv]
            root=K.mm(K.mi(K.mat(frame_rows[(ci,y)]['from_root'])),K.mm(M,K.mat(frame_rows[(ci,x)]['from_root'])));inverse=K.mi(root)
            check(source==row['source_component'] and target==row['target_component'] and root==K.mat(row['root_coordinate_action']),'fold rooted on actual captured paths, not assumed trivial holonomy');graph_for(row,K,root)
            A=Span(K)
            for b in tc['kato_algebra_basis']:A.add(flat(K.mat(b)))
            normalizes=sc['dimA']==tc['dimA'] and all(A.has(flat(K.mm(root,K.mm(K.mat(b),inverse)))) for b in sc['kato_algebra_basis'])
            check(normalizes==row['algebra_conjugacy'] and normalizes and row['variety_preservation']=='ALL_INV2_PRESERVED_BY_EXACT_ALGEBRA_CONJUGACY','eligible fold preserves all actual Inv2 components by exact algebra conjugacy, not sample assertion')
            fixed_graphs.append((source,target,K,root,row['graph_geometry']))
        else:check(row['variety_preservation']=='NOT_A_MAP_BETWEEN_REQUESTED_RAW_FIBRES' and row.get('invariant_plane_graph_id') is None,'wrong carrier is not a variety-preservation theorem or graph')
    for row in C['POLAR']['rows']:
        key=tuple(row['edge_address'])
        if key in singular:check(row['matrix'] is None and row['status']=='POLAR_UNDEFINED_SINGULAR_NO_FALLBACK' and row['invariant_plane_graph_id'] is None,'singular polar no fallback or graph')
        else:
            K,M,lam=path_edges[key];check(K.mat(row['matrix'])==M and Q(str(row['lambda']))==Q(str(lam)),'same actual raw-frame polar component independently checked by path verifier')
            ci,x,y=key;check(component_of[(ci,x)]==component_of[(ci,y)]==row['component'],'polar graph actual component address');root=K.mm(K.mi(K.mat(frame_rows[(ci,y)]['from_root'])),K.mm(M,K.mat(frame_rows[(ci,x)]['from_root'])));check(root==K.mat(row['root_coordinate_action']),'polar graph actual rooted map');graph_for(row,K,root)
            fixed_graphs.append((row['component'],row['component'],K,root,row['graph_geometry']))
    check(used_graphs==set(graphs),'no missing or unaddressed graph catalogue entries')
    for name in ['FOLD','POLAR','SIGMA','PAIRING']:
        keys=[tuple(r['edge_address']) for r in C[name]['rows']];check(len(keys)==len(set(keys)) and set(keys)==addresses,'complete per-edge '+name+' scope')
    S=gauss(C['SIGMA']['ambient_antilinear_matrix']);I=F.eye(10);check(S==[[F.o if (i+5)%10==j else F.z for j in range(10)] for i in range(10)],'specified sigma antlinear matrix, no hidden sign convention')
    check(F.mm(S,[[F.conj(z) for z in row] for row in S])==I,'global antilinear sigma square identity')
    sigma_target_matches=0
    for row in C['SIGMA']['rows']:
        X=gauss(row['source_Q_basis']);Y=gauss(row['requested_target_Q_basis']);images=[sig(u) for u in X]
        check(images==gauss(row['sigma_images']) and len(X)==len(Y)==2 and F.rank(X)==F.rank(Y)==2,'actual sigma planes')
        inv=all(sig(v)==u for u,v in zip(X,images));anti=all(sig([F.mul(ii,z) for z in u])==[F.mul(F.neg(ii),z) for z in v] for u,v in zip(X,images));linear=all(sig([F.mul(ii,z) for z in u])==[F.mul(ii,z) for z in v] for u,v in zip(X,images))
        au=all(herm(a,b)==F.conj(herm(u,v)) for a,u in zip(images,X) for b,v in zip(images,X));ok=same(images,Y)
        check(inv==row['sigma_squared_identity'] and anti==row['antilinear'] and linear==row['complex_linear'] and au==row['antiunitary'],'independent antiunitary/involution/complex-linearity tests')
        check(ok==row['requested_target_matches'] and row['edge_centre_orientation_character'] is None,'sigma target typing does not invent edge-centre sign');sigma_target_matches+=ok
    pairings={tuple(r['edge_address']):r for r in C['PAIRING']['rows']};J=[[F.z,F.o],[F.neg(F.o),F.z]];phase=(Q(3,5),Q(4,5));A=[[phase,F.z],[F.z,F.o]];Ai=F.mi(A)
    for row in C['INTERTWINER']['area_representatives']:
        key=tuple(row['edge_address']);pr=pairings[key];ci,x,y=key;X=gauss(pr['source_Q_basis']);Y=gauss(pr['target_Q_basis']);B=[[q(u,v) for v in Y] for u in X]
        check(B==gauss(pr['bilinear_pairing_matrix']),'actual q pairing, not transport matrix')
        determinant=F.sub(F.mul(B[0][0],B[1][1]),F.mul(B[0][1],B[1][0]));check((determinant!=F.z)==pr['nondegenerate'] and determinant!=F.z,'nondegenerate duality')
        check(gauss(row['source_area_representative'])==J and gauss(row['phase_basis_change'])==A,'declared area and phase data')
        T=F.mm(F.mi(B),J);check(T==gauss(row['map_Q_matrix']),'actual area-dependent representative from native B')
        changed_X=tr(F.mm(tr(X),A));Bnew=[[q(u,v) for v in Y] for u in changed_X]
        check(Bnew==F.mm(tr(A),B),'pairing naturality from actual independently changed basis')
        changed=F.mm(F.mm(F.mi(Bnew),J),Ai);expected=[[F.mul(F.inv(phase),z) for z in v] for v in T]
        check(changed==expected==gauss(row['phase_changed_map_in_old_Q_coordinates']) and changed!=T,'actual phase dependence is not a native choice')
        check(row['phase_covariance_checked'] and not row['same_map_after_basis_area_reset'],'reported phase verdict agrees')
        P=gauss(row['full_L_representative']);R=gauss(row['reverse_full_L_representative']);rawX=frames[(ci,x)];rawY=frames[(ci,y)]
        image=[F.mv(P,v) for v in rawX];check(same(image,rawY),'declared representative is actually typed on raw L fibres')
        check(all(F.mv(R,F.mv(P,v))==v for v in rawX) and all(F.mv(P,F.mv(R,v))==v for v in rawY),'actual reverse on full stated raw fibres')
        qimages=tr(F.mm(tr(Y),T));check(all(F.mv(P,u)==v for u,v in zip(X,qimages)),'full representative restricts to displayed Q map')
    native_spaces=[]
    for row in C['INTERTWINER']['self_intertwiner_spaces']:
        c=matrix_components[row['component']];K=Field(row['field_generators_squared']);check(row['field_generators_squared']==c['field_generators_squared'],'same native component field')
        H=[K.mat(h) for h in c['cycle_holonomies']];basis=[K.mat(b) for b in row['basis']];dimension=row['dimension'];N=5
        check([K.mat(h) for h in row['native_base_cycle_matrices']]==H,'relative family equations bound to actual native base cycles')
        # Independent coefficient construction by applying the operator to every elementary matrix.
        columns=[]
        for i in range(N):
            for j in range(N):
                E=[[K.z]*N for _ in range(N)];E[i][j]=K.o;columns.append([v for h in H for v in flat(K.ms(K.mm(E,h),K.mm(h,E)))])
        rank=K.rank(tr(columns)) if H else 0;actual_dimension=N*N-rank
        check(dimension==len(basis)==actual_dimension and K.rank([flat(b) for b in basis])==dimension,'fresh independent full intertwiner equation rank and basis completeness')
        for X in basis:check(all(K.mm(X,h)==K.mm(h,X) for h in H),'actual self-intertwiner equations')
        I=K.mat(row['identity_invertible_witness']);check(I==K.eye(5) and K.rank(I)==5,'invertible locus actually nonempty')
        check(row['zero_map_is_solution'] and row['unique_up_to_scalar']==(dimension==1),'zero/scalar/moduli branches distinguished')
        Z=row['nonzero_singular_witness']
        if Z is not None:
            Z=K.mat(Z);r=K.rank(Z);check(r==row['nonzero_singular_rank'] and 0<r<5 and all(K.mm(Z,h)==K.mm(h,Z) for h in H),'nonzero singular stratum actually witnessed')
        check(row['same_as_certified_commutant_dimension'] and dimension==c['dim_commutant'],'native self-intertwiner and independently checked Wedderburn commutant agree')
        check('SATURATION_AND_DECOMPOSITION_NOT_COMPUTED' in row['parameterized_ideal_status'],'expanded equations are not a solved or saturated variety')
        family=verify_family(K,basis,row['parameterized_ideal'],check)
        relative_graph=verify_family(K,basis,row['parameterized_plane_graph'],check,graph=True)
        geometry=verify_unit_incidence(K,c,H,actual_dimension,row['unit_incidence_geometry'],check);split_checked.add(row['component'])
        verify_relative_graph_geometry(K,c,H,actual_dimension,row['relative_graph_geometry'],check)
        native_spaces.append({'component':row['component'],'dimension':dimension,'nonzero_singular_rank':row['nonzero_singular_rank'],'classification':row['classification'],'family_equations':family,'relative_plane_graph':relative_graph,'unit_incidence_geometry':geometry})
    check(split_checked==set(matrix_components) and len(native_spaces)==len(matrix_components),'complete native source splitting and relative-graph component inventory')
    for source,target,K,X,geo in fixed_graphs:
        check(source in split_checked and target in split_checked,'fixed graph theorem uses independently proved source and target splittings')
        source_basis=[K.mat(a) for a in matrix_components[source]['kato_algebra_basis']];target_span=Span(K)
        for a in matrix_components[target]['kato_algebra_basis']:target_span.add(flat(K.mat(a)))
        Xi=K.mi(X);check(len(source_basis)==len(target_span) and all(target_span.has(flat(K.mm(X,K.mm(a,Xi)))) for a in source_basis),'every actual eligible fixed map preserves the entire source invariant-plane scheme by algebra conjugacy,not sample points alone')
        verify_relative_graph_geometry(K,matrix_components[source],[K.mat(h) for h in matrix_components[source]['cycle_holonomies']],0,geo,check,expected_map=X,target_cycles=[K.mat(h) for h in matrix_components[target]['cycle_holonomies']])
    # Independent declared representation controls, not substituted for native data.
    def homdim(src,tgt,n):
        columns=[]
        for i in range(n):
            for j in range(n):
                E=[[F.z]*n for _ in range(n)];E[i][j]=F.o;columns.append([v for a,b in zip(src,tgt) for v in flat(F.ms(F.mm(E,a),F.mm(b,E)))])
        return n*n-F.rank(tr(columns))
    I=F.eye(2);twoI=[[F.scale(z,2) for z in v] for v in I];U=[v[:] for v in I];V=[v[:] for v in I];U[0][1]=F.o;V[1][0]=F.o
    check(homdim([I],[twoI],2)==0,'declared zero solution space control');check(homdim([I],[I],2)==4,'declared moduli control');check(homdim([U,V],[U,V],2)==1,'declared scalar-line irreducible control')
    return {'profile':'INDEPENDENT_EXACT_FIVE_TYPED_TRANSPORTER_CANDIDATES','input_sha256':digest(raw),'paths_sha256':digest(Path(paths_file).read_text()),'orientation_sha256':digest(Path(orientation_file).read_text()),'matrices_sha256':digest(Path(matrices_file).read_text()),'producer':ex,'checks':checks,'failures':0,'edge_count':len(addresses),'fold_raw_target_matches':matches,'fold_raw_target_mismatches':len(addresses)-matches,'sigma_requested_Q_target_matches':sigma_target_matches,'polar_defined':len(path_edges),'polar_singular_undefined':len(singular),'native_self_intertwiner_spaces':native_spaces,'family_ideal_gap':'actual self-family coefficients independently reconstructed or exact cap prefix replayed;split semisimple unit/projective incidence classified by proved bundle theorem;full affine closure,saturation basis and native cross-fibre matching unresolved','elapsed_seconds':round(time.monotonic()-start,3),'uses_Java_expected_values':False,'full_170_acceptance':False}

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('input');p.add_argument('--paths',required=True);p.add_argument('--orientation',required=True);p.add_argument('--matrices',required=True);p.add_argument('--output',required=True);a=p.parse_args();out=verify(a.input,a.paths,a.orientation,a.matrices);Path(a.output).write_text(json.dumps(out,indent=2)+'\n');print('PASS',out['checks'],'candidate checks; five separately typed candidates; no winner',flush=True)
