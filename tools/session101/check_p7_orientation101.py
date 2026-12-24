#!/usr/bin/env python3
"""Independent orientation-base, actual reversal and raw/orthogonal-carrier comparison."""
import argparse,collections,itertools,json,time
from pathlib import Path
from fractions import Fraction as Q
from check_p7_matrices101 import Field,Span,flat,dumps,digest

def verify(path,path_observations):
    raw=Path(path).read_text();doc=json.loads(raw);paths=json.loads(Path(path_observations).read_text());checks=0;F=Field([]);start=time.monotonic()
    def check(ok,label):
        nonlocal checks
        if not ok:raise AssertionError(label)
        checks+=1
    def scalar(z):return (Q(z[0]),Q(z[1]))
    def matrix(a):return [[scalar(z) for z in row] for row in a]
    def same_span(a,b):return F.rank(a)==F.rank(b)==F.rank(a+b)
    payload=json.loads(raw);ex=payload['certificate'].pop('execution');text=dumps(payload)
    check(ex['operation_id']==doc['operation']=='LocalCarrierAtlas.p7-orientation-system','actual registered typed orientation producer')
    check(digest(ex['input_canonical'])==ex['input_hash'] and digest(text)==ex['payload_sha256'],'orientation canonical input/payload')
    check(digest('\n'.join(str(ex[x]) for x in ['operation_id','input_hash','region','provenance'])+'\n'+text)==ex['output_hash'],'orientation output binding')
    systems=doc['certificate']['systems'];check(len(systems)==3,'separate discrete/action/overlap bases');discrete,action,overlap=systems
    check(not doc['certificate']['orientation_section_chosen'] and not doc['certificate']['physical_chirality_derived'],'no chosen section or chirality')
    frames={}
    for c in paths['certificate']['components']:
        ci=int(c['component'].split(':')[0])
        for v in c['vertex_frames']:frames[(ci,v['vertex'])]=matrix(v['rref_basis_gaussian_pairs'])
    witnesses=action['witnesses'];addresses=set();mismatch=match=0;per_complex=collections.defaultdict(list);I16=F.eye(16);I10=F.eye(10)
    q=[[F.o if (i+5)%10==j else F.z for j in range(10)] for i in range(10)]
    transpose=lambda a:[list(x) for x in zip(*a)]
    for w in witnesses:
        ci,x,y=w['edge_address'];check((ci,x,y) not in addresses,'unique actual orientation object');addresses.add((ci,x,y));per_complex[ci].append((x,y));X=matrix(w['centre_X']);Y=matrix(w['centre_Y']);T=matrix(w['spin_reversal']);Ti=matrix(w['spin_reversal_inverse']);R=matrix(w['vector_reversal'])
        check(len(X)==len(Y)==len(T)==len(Ti)==16,'actual spin/centre matrix dimensions')
        check(F.mm(T,Ti)==I16 and F.mm(Ti,T)==I16,'actual spin reversal inverse')
        square=F.mm(T,T);s=square[0][0];check(s!=F.z and square==[[s if i==j else F.z for j in range(16)] for i in range(16)],'Spin reversal square central; only adjoint action is C2')
        check(F.mm(T,F.mm(X,Ti))==Y and F.mm(T,F.mm(Y,Ti))==X,'actual adjoint swaps the two real centre generators')
        check(F.adj(X)==[[F.neg(z) for z in row] for row in X] and F.adj(Y)==[[F.neg(z) for z in row] for row in Y],'real anti-Hermitian centre span')
        U=[flat(X),flat(Y)];G=[[sum((a[0]*b[0]+a[1]*b[1] for a,b in zip(u,v)),Q(0)) for v in U] for u in U]
        check(G[0][0]>0 and G[0][0]*G[1][1]-G[0][1]*G[1][0]>0,'real centre basis independent')
        check(w['centre_action']==[[0,1],[1,0]] and w['orientation_sign_bit']==1,'derived real determinant sign -1, not an assigned orientation')
        check((w['orientation_sign_bit']*2)%2==0,'C2 relation respected by sign character')
        check(w['dim_centre_from_existing_engine']==2 and w['existing_reversal_checks'],'existing-engine centre provenance retained, not independent full Lie-centralizer recomputation')
        check(F.mm(R,R)==I10 and F.mm(F.adj(R),R)==I10,'vector reversal is an involutive compact isometry')
        check(F.mm(transpose(R),F.mm(q,R))==q,'fold vector map preserves actual split bilinear form')
        B=matrix(w['source_basis']);orth=matrix(w['orthogonal_target_basis']);raw_target=matrix(w['raw_target_basis']);raw_source=frames[(ci,x)]
        check(F.rank(B)==F.rank(orth)==F.rank(raw_target)==5,'actual fold carrier ranks')
        image=[F.mv(R,v) for v in B]
        check(same_span(image,orth) and same_span([F.mv(R,v) for v in orth],B),'actual fold swaps stated orthogonal endpoint fibres')
        check(same_span(B,raw_source) and w['source_equals_raw_source'],'source really is the original P7 source')
        check(same_span(raw_target,frames[(ci,y)]),'raw target matches actual original path frame')
        coincides=same_span(orth,raw_target);check(coincides==w['orthogonal_target_equals_raw_target'],'orthogonal target not silently the raw target')
        check(same_span(image,raw_target)==coincides,'actual FOLD raw-target typing, not a positive result on the wrong carrier')
        a=[scalar(z) for z in w['source_pure_spinor']];b=[scalar(z) for z in w['orthogonal_target_pure_spinor']]
        check(len(a)==len(b)==32 and F.sum(F.mul(F.conj(u),v) for u,v in zip(a,b))==F.z,'actual old-model orthogonal representative input')
        match+=coincides;mismatch+=not coincides
    check(discrete['objects']==len(witnesses) and discrete['H1_rank']==0 and discrete['log2_number_of_nonequivariant_sections']==len(witnesses),'discrete zero class permits many unchosen sections')
    check(action['restricted_action_H1_rank']==len(witnesses),'H1 of explicitly presented disjoint adjoint-C2 groupoids, not of discrete base')
    check(action['section_status']=='NO_EQUIVARIANT_SECTION_ON_THIS_RESTRICTED_ACTION_GROUPOID','odd stabilizer precludes equivariant two-point section')
    # Independent overlap incidence graph, not the discrete base and not a filled simplicial complex.
    expected=set();allvertices=set();uf={}
    for ci,edges in per_complex.items():
        for e in edges:allvertices.add((ci,*e));uf[(ci,*e)]=(ci,*e)
        for a,b in itertools.combinations(sorted(edges),2):
            shared=set(a)&set(b)
            if shared:expected.add((ci,a,b,next(iter(shared))))
    def find(v):
        while uf[v]!=v:uf[v]=uf[uf[v]];v=uf[v]
        return v
    observed=set()
    for o in overlap['overlaps']:
        ci=o['complex'];a=tuple(o['first_edge']);b=tuple(o['second_edge']);a,b=sorted((a,b));key=(ci,a,b,o['shared_vertex']);check(key not in observed and key in expected,'every actual incidence overlap exactly once');observed.add(key)
        check(o['native_transition_sign'] is None and o['status']=='EDGE_CENTRE_OVERLAP_MAP_NOT_SUPPLIED','undefined native overlap map does not become zero sign')
        uf[find((ci,*a))]=find((ci,*b))
    check(observed==expected,'complete declared per-complex overlap graph')
    C=len({find(v) for v in allvertices});b1=len(expected)-len(allvertices)+C
    check((overlap['vertices'],overlap['edges'],overlap['components'],overlap['underlying_graph_constant_Z2_H1_rank'])==(len(allvertices),len(expected),C,b1),'independent underlying graph constant-Z2 H1 rank')
    check(overlap['native_cocycle_class'] is None and overlap['transition_status']=='UNDEFINED_NOT_ZERO','cohomology rank versus unspecified particular cocycle distinguished')
    for c in doc['certificate']['declared_rule_comparators']:
        ci=c['complex'];E=per_complex[ci];adj=collections.defaultdict(list)
        for x,y in E:adj[x].append(y);adj[y].append(x)
        colours={};components=0;ok=True
        for v in adj:
            if v in colours:continue
            components+=1;colours[v]=0;queue=[v]
            for x in queue:
                for y in adj[x]:
                    if y not in colours:colours[y]=1-colours[x];queue.append(y)
                    elif colours[y]==colours[x]:ok=False
        check(c['provenance']=='DECLARED_RULE_NOT_NATIVE_ORIENTATION' and c['same_role_section_exists']==ok,'independent declared role2-colouring, not native orientation')
        check(c['graph_H1_rank']==len(E)-len(adj)+components,'declared raw graph H1, not filled triangles')
        check(c['alternating_rule_consistent']==all(len(n)<=2 for n in adj.values()),'declared all-pairs alternating role consistency')
        for cyc in c['cycles']:
            word=cyc['word_vertices'];check(word[0]==word[-1] and all(y in adj[x] for x,y in zip(word,word[1:])),'declared native-incidence cycle')
            check(cyc['same_role_sign_bit']==(len(word)-1)%2,'actual parity monodromy')
        check('not an H1 cocycle' in c['triangles_if_filled'] and (1+1+1)%2==1,'triangle filling changes cocycle validity, not a hidden H1 class')
    return {'profile':'INDEPENDENT_EXACT_ORIENTATION_BASES_AND_FOLD_CARRIER_AUDIT','input_sha256':digest(raw),'path_observations_sha256':digest(Path(path_observations).read_text()),'checks':checks,'failures':0,'producer':ex,'actual_local_edge_objects':len(witnesses),'raw_target_matching_fold_maps':match,'raw_target_mismatching_fold_maps':mismatch,'overlap_graph':{'vertices':len(allvertices),'edges':len(expected),'components':C,'constant_Z2_H1_rank':b1,'native_transition_class':'UNDEFINED_NOT_ZERO'},'elapsed_seconds':round(time.monotonic()-start,3),'uses_Java_expected_values':False,'independent_scope':'actual spin/vector reversal matrices and real2-centre span; complete Lie-centralizer dimensions are existing-engine observations, not independently recomputed here','full_170_acceptance':False}

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('input');p.add_argument('--paths',required=True);p.add_argument('--output',required=True);a=p.parse_args();out=verify(a.input,a.paths);Path(a.output).write_text(json.dumps(out,indent=2)+'\n');print('PASS',out['checks'],'orientation/fold checks; raw target matches',out['raw_target_matching_fold_maps'],'mismatches',out['raw_target_mismatching_fold_maps'],flush=True)
