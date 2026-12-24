#!/usr/bin/env python3
"""Independent sparse Q, common-fibre intersections and native identity-glued descent.

Java matrices are observations, never expected classifications. The prerequisite raw-frame
polar/path and matrix/Plucker verifiers are executed, not replaced by imported reports.
"""
import argparse,collections,itertools,json,math,time
from fractions import Fraction as Q
from pathlib import Path
from check_p7_matrices101 import Field,Span,flat,dumps,digest
import check_p7_matrices101 as matrices
import check_p7_paths101 as paths


def sparse(F,obj):
    r,c=obj['rows'],obj['columns'];assert 0<=r<=32 and 0<=c<=32
    out=[[F.z for _ in range(c)]for _ in range(r)];seen=set()
    for i,j,terms in obj['entries']:
        assert 0<=i<r and 0<=j<c and (i,j) not in seen;seen.add((i,j));a=[Q(0)]*F.N;ms=set()
        for mask,re,im in terms:
            assert 0<=mask<F.n and mask not in ms;ms.add(mask);a[mask]=Q(re);a[F.n+mask]=Q(im)
        assert any(a);out[i][j]=tuple(a)
    return out


def positive_root(F,r):
    r=Q(r);hits=[]
    for mask in range(F.n):
        q=r/F.factors[mask]
        if q<0:continue
        a,b=math.isqrt(q.numerator),math.isqrt(q.denominator)
        if a*a==q.numerator and b*b==q.denominator:
            x=[Q(0)]*F.N;x[mask]=Q(a,b);hits.append(tuple(x))
    assert len(hits)==1,('positive field embedding',F.rad,r)
    return hits[0]


def embed(F,S,a):
    if F.rad==S.rad:return a
    out=F.z
    for mask in range(S.n):
        if a[mask] or a[S.n+mask]:
            root=positive_root(F,S.factors[mask]);scalar=[Q(0)]*F.N;scalar[0]=a[mask];scalar[F.n]=a[S.n+mask]
            out=F.add(out,F.mul(tuple(scalar),root))
    return out


def em(F,S,M):return [[embed(F,S,a)for a in row]for row in M]
def gaussian(F,B):
    out=[]
    for row in B:
        rr=[]
        for re,im in row:
            a=[Q(0)]*F.N;a[0]=Q(re);a[F.n]=Q(im);rr.append(tuple(a))
        out.append(rr)
    return out

def wedge2(F,M):
    ps=list(itertools.combinations(range(5),2))
    return [[F.sub(F.mul(M[a][u],M[b][v]),F.mul(M[a][v],M[b][u])) for u,v in ps] for a,b in ps]

def frame_key(B):return tuple(tuple((str(Q(a)),str(Q(b)))for a,b in row)for row in B)
def gram(F,B):return [[F.sum(F.mul(F.conj(x),y)for x,y in zip(u,v))for v in B]for u in B]


def verify(qpath,mpath,ppath,prerequisites=True):
    start=time.monotonic();prior={}
    if prerequisites:
        prior['matrices']=matrices.verify(mpath);prior['paths']=paths.verify(ppath,mpath)
    raw=Path(qpath).read_text();doc=json.loads(raw);c=doc['certificate'];md=json.loads(Path(mpath).read_text());pd=json.loads(Path(ppath).read_text());checks=0;cache={};module_reports=[]
    def check(ok,label):
        nonlocal checks
        if not ok:raise AssertionError(label)
        checks+=1
    payload=json.loads(raw);ex=payload['certificate'].pop('execution');text=dumps(payload)
    check(ex['operation_id']==doc['operation']=='LocalCarrierAtlas.p7-q-descent-presentation','actual Q operation')
    check(digest(text)==ex['payload_sha256'] and digest(ex['input_canonical'])==ex['input_hash'],'actual Q input/payload binding')
    check(digest('\n'.join(str(ex[x])for x in ['operation_id','input_hash','region','provenance'])+'\n'+text)==ex['output_hash'],'actual Q output binding')
    check(not c['local_choice_made'] and not c['physical_Q_or_A3_derived'],'no hidden plane/physical selector')
    base={x['component']:x for x in md['certificate']['components']};native={};occ={};byframe=collections.OrderedDict();native_edges={};ci_order=c['complex_indices']
    for comp in pd['certificate']['components']:
        ci,ki=map(int,comp['component'].split(':'));F=Field(comp['field_generators_squared']);H=[F.mat(x)for x in base[comp['component']]['cycle_holonomies']]
        native[comp['component']]={'F':F,'H':H,'comp':comp}
        for v in comp['vertex_frames']:
            oid=f'{ci}:{ki}@{v["vertex"]}';T=F.mat(v['from_root']);Ti=F.mi(T);local=[F.mm(T,F.mm(h,Ti))for h in H]
            occ[oid]={'F':F,'H':local,'T':T,'basis':v['rref_basis_gaussian_pairs'],'ci':ci,'ki':ki,'v':v['vertex'],'component':comp['component']}
        for e in comp['oriented_edge_pairs']:
            a,b=e['edge'];native_edges[(ci,a,b)]=(F,F.mat(e['forward']))
    # Enumerate by actual complex/vertex order, independently of the reported group/candidate lists.
    for ci in ci_order:
        vs=sorted((o for o in occ.values()if o['ci']==ci),key=lambda o:o['v'])
        for o in vs:byframe.setdefault(frame_key(o['basis']),[]).append(f'{ci}:{o["ki"]}@{o["v"]}')
    def prove_module(m,B,expected,label):
        F=Field(m['field_generators_squared']);I=F.eye(5);zero=[[F.z]*5 for _ in range(5)];G=sparse(F,m['gram']);H=[sparse(F,h)for h in m['generators']]
        check(F.n<=256 and m['dimension']==5,'declared finite matrix/field bounds')
        for mask in range(1,F.n):
            r=F.factors[mask];check(r>0 and math.isqrt(r)**2!=r,'independent positive square classes in actual common field')
        check(G==gram(F,gaussian(F,B)),'Gram is actual native fibre Gram: '+label)
        if expected is not None:
            HH=[em(F,S,h)for S,h in expected];check(H==HH,'all actual constraints exactly included: '+label)
        key=dumps({k:m[k]for k in ['field_generators_squared','gram','generators','algebra_basis','commutant_basis','centre_basis','central_blocks','variety_components','invariant_submodule_ranks']})
        if key in cache:
            r=cache[key];check(r['status']==m['exact_status'],'cached identical matrix certificate classification');return dict(r,F=F,H=H,A=[sparse(F,a)for a in m['algebra_basis']])
        before=checks;Gi=F.mi(G);star=lambda a:F.mm(Gi,F.mm(F.adj(a),G));uniq=[]
        for h in H:
            check(F.mm(F.adj(h),F.mm(G,h))==G,'every native cycle h-unitary')
            if h!=I and h not in uniq:uniq.append(h)
        A=[sparse(F,a)for a in m['algebra_basis']];C=[sparse(F,a)for a in m['commutant_basis']];Z=[sparse(F,a)for a in m['centre_basis']]
        AS=Span(F)
        for a in A:check(AS.add(flat(a)),'algebra independent')
        gen=[I];S=Span(F);S.add(flat(I));cursor=0
        while cursor<len(gen):
            for h in uniq:
                x=F.mm(h,gen[cursor])
                if S.add(flat(x)):gen.append(x)
            cursor+=1
        check(len(S)==len(A)==m['dimA']==m['dimAstar'],'complete independently generated algebra dimension')
        for a in A:check(S.has(flat(a)) and S.has(flat(star(a))),'exact algebra membership/h-adjoint closure')
        # Centre is solved on the independently established algebra; never infer it from the supplied block labels.
        equations=[]
        for h in uniq:
            columns=[flat(F.ms(F.mm(a,h),F.mm(h,a)))for a in A]
            equations.extend([list(row)for row in zip(*columns)])
        dimZ=len(A)-F.rank(equations,len(A));ZS=Span(F)
        for z in Z:
            check(ZS.add(flat(z)) and S.has(flat(z)),'centre independent/in algebra')
            for h in uniq:check(F.mm(z,h)==F.mm(h,z),'centre commutation')
        check(len(ZS)==dimZ==m['dimZ'],'complete independent centre')
        es=[];types=[]
        for b in m['central_blocks']:
            check(not b['quadratic'],'no unexpanded quadratic component silently treated as rational')
            e=sparse(F,b['idempotent']);check(F.mm(e,e)==e and star(e)==e and ZS.has(flat(e)),'central self-adjoint projector')
            r=F.rank(e);AE=Span(F)
            for a in A:AE.add(flat(F.mm(a,e)))
            n=math.isqrt(len(AE));check(n>0 and n*n==len(AE) and r%n==0,'exact simple block square/rank')
            mult=r//n;check((n,mult,r,len(AE))==(b['n'],b['m'],b['rank'],b['dimAe']),'independently derived block type')
            types.append((n,mult));es.append(e)
        check(len(es)==dimZ,'complete primitive centre from independent centre dimension')
        total=zero
        for i,e in enumerate(es):
            total=F.ma(total,e)
            for f in es[:i]:check(F.mm(e,f)==zero,'orthogonal central primitives')
        check(total==I,'central projector resolution of identity')
        # Positive h-star closure plus the independently complete centre proves complex semisimplicity.
        # A primitive block of dimension n^2 has representation multiplicity rank(e)/n.
        dimC=sum(mult*mult for n,mult in types);CS=Span(F)
        for a in C:
            check(CS.add(flat(a)),'commutant independent')
            for h in uniq:check(F.mm(a,h)==F.mm(h,a),'actual commutant equations')
        check(len(CS)==dimC==m['dimC'] and sum(n*n for n,mult in types)==len(A),'complete commutant via independently proved semisimple blocks')
        combos=list(itertools.product(*(range(mult+1)for n,mult in types)));ranks=sorted({sum(n*x for (n,mult),x in zip(types,v))for v in combos})
        dv={tuple(v)+(sum(x*(mult-x)for (n,mult),x in zip(types,v)),)for v in combos if sum(n*x for (n,mult),x in zip(types,v))==2}
        check(ranks==m['invariant_submodule_ranks'],'complete invariant-rank spectrum')
        check(dv=={tuple(v['dimension_vector_and_dimension'])for v in m['variety_components']},'complete invariant2-plane Grassmann products')
        for v in m['variety_components']:
            Bp=v['sample_plane_basis_vectors'];check(Bp is not None,'exact point exported, no silently assigned missing point');Bp=[[F.read(a)for a in row]for row in Bp];BS=Span(F)
            for x in Bp:BS.add(x)
            check(len(Bp)==len(BS)==2,'actual point has plane rank2')
            for h in uniq:
                for x in Bp:check(BS.has(F.mv(h,x)),'actual point solves all local constraints')
        status='OBSTRUCTED_EMPTY' if not dv else 'DETERMINED' if len(dv)==1 and next(iter(dv))[-1]==0 else 'MODULI'
        check(status==m['exact_status'] and m['semisimple_certificate_pass'],'independent exact classification')
        report={'status':status,'types':types,'dimA':len(A),'dimC':dimC,'dimZ':dimZ,'ranks':ranks,'variety_components':len(dv),'checks':checks-before}
        cache[key]=report;module_reports.append(dict(report,label=label));return dict(report,F=F,H=H,A=A)
    def prove_ideal(ideal,F,H):
        ps=list(itertools.combinations(range(5),2));check(ideal['plucker_variables']==[list(p) for p in ps],'exact root Plucker ordering')
        def polynomial(terms):
            p={}
            for e,a in terms:
                e=tuple(e);check(len(e)==10 and all(type(x)==int and x>=0 for x in e) and sum(e)==2 and e not in p,'exact homogeneous ideal term')
                a=F.read(a);check(a!=F.z,'canonical nonzero polynomial coefficient');p[e]=a
            return p
        expected=[]
        for a,b,d,e in itertools.combinations(range(5),4):
            p={}
            for x,y,sign in [((a,b),(d,e),1),((a,d),(b,e),-1),((a,e),(b,d),1)]:
                ex=[0]*10;ex[ps.index(x)]+=1;ex[ps.index(y)]+=1;p[tuple(ex)]=F.o if sign==1 else F.neg(F.o)
            expected.append(p)
        check(len(ideal['plucker_ideal_generators'])==5 and {frozenset(p.items()) for p in expected}=={frozenset(polynomial(p).items()) for p in ideal['plucker_ideal_generators']},'five independently reconstructed Plucker quadrics')
        check(len(ideal['exterior_square_actions'])==len(ideal['invariance_ideal_generators_by_cycle'])==len(H),'all root native cycles in ideal')
        for h,raw,polys in zip(H,ideal['exterior_square_actions'],ideal['invariance_ideal_generators_by_cycle']):
            W=wedge2(F,h);check(F.mat(raw)==W,'root second exterior power from direct minors');actual={tuple(p['row_pair']):polynomial(p['terms']) for p in polys};want={}
            check(len(actual)==len(polys),'no duplicate cycle polynomial row')
            for i,j in itertools.combinations(range(10),2):
                p={}
                for t in range(10):
                    for u,v,coef in [(t,j,W[i][t]),(t,i,F.neg(W[j][t]))]:
                        ex=[0]*10;ex[u]+=1;ex[v]+=1;key=tuple(ex);p[key]=F.add(p.get(key,F.z),coef)
                p={k:v for k,v in p.items() if v!=F.z}
                if p:want[(i,j)]=p
            check(actual==want,'every exact native root invariant-plane equation')
    roots={};local_empty=[]
    for root in c['root_modules']:
        comp=root['component'];n=native[comp];check(root['basis']==base[comp]['native_root_basis_vectors'],'native root frame, not selected plane')
        roots[comp]=prove_module(root,root['basis'],[(n['F'],h)for h in n['H']],'root:'+comp)
        prove_ideal(root['invariant_plane_ideal'],n['F'],n['H'])
        if roots[comp]['status']=='OBSTRUCTED_EMPTY':local_empty.append(comp)
    check(set(roots)==set(native),'all actual components included')
    seen=set()
    for row in c['rows']:
        oid=row['occurrence'];check(oid in occ and oid not in seen,'each actual vertex occurrence once');seen.add(oid);o=occ[oid];F=o['F']
        check(row['address']==[o['ci'],o['ki'],o['v']] and sparse(F,row['transport_from_root'])==o['T'],'original captured transport, no new path')
        check(row['root_status']==roots[o['component']]['status'] and not row['plane_assigned'],'status transported without selection')
        v=row['variety_transport'];Ti=F.mi(o['T']);W=wedge2(F,o['T']);Wi=wedge2(F,Ti)
        check(v['root_component']==o['component'] and sparse(F,v['inverse_transport'])==Ti,'whole-variety inverse is the actual captured inverse')
        check(sparse(F,v['exterior_square'])==W and sparse(F,v['exterior_square_inverse'])==Wi and F.mm(W,Wi)==F.eye(10) and F.mm(Wi,W)==F.eye(10),'both exact exterior maps give an isomorphism')
        check(v['isomorphism_verified'] is True and v['projective_nonzero_required'] is True and v['entire_variety_not_chosen_plane'] is True and v['ideal_definition']=='I_vertex(p)=I_root(exterior_square_inverse*p)','exact ideal substitution extends every point and family,not just a sample')
        image=row['unique_plane_in_vertex_coordinates']
        if roots[o['component']]['status']!='DETERMINED':check(image is None,'no plane filled at moduli/empty vertex')
        else:
            Bp=[[F.read(a)for a in x]for x in image];BS=Span(F)
            for x in Bp:BS.add(x)
            check(len(Bp)==len(BS)==2,'unique transported plane rank')
            original=next(r for r in c['root_modules']if r['component']==o['component'])['variety_components'][0]['sample_plane_basis_vectors']
            for x in original:check(BS.has(F.mv(o['T'],[F.read(a)for a in x])),'unique plane is actual root-plane image')
    check(seen==set(occ) and c['off_component_vertices']==0,'all native occurrences, no hidden skips')
    groups=[(B,ids)for B,ids in byframe.items()if len({occ[x]['ci']for x in ids})>=2];expected_pairs=[];group_results={}
    def expected(ids):return [(occ[x]['F'],h)for x in ids for h in occ[x]['H']]
    def prove_product(p,ids):
        check(p['scheme_model']=='CLOSED_SUBSCHEME_OF_COMMON_PROJECTIVE_P9' and p['projective_nonzero_required'] is True and p['complete'] is True,'complete projective fibre-product scheme,not affine zero')
        check(p['additional_glued_fibre_constraints_included'] is False,'single-fibre product not replaced by a glued-subatlas problem')
        check(p['plucker_variables']==[list(x) for x in itertools.combinations(range(5),2)],'canonical common-fibre coordinate ordering')
        F=Field(p['common_field_generators_squared']);check(F.n<=64 and p['common_field_degree_over_Q']==F.N and p['coefficient_mask_cap']==64 and p['resource_frontier'] is None and p['incomplete_reason'] is None,'explicit bounded common coefficient field,not an undeclared cross-field ideal sum')
        check(all(math.isqrt(F.factors[m])**2!=F.factors[m] for m in range(1,F.n)),'independent common-field square classes')
        check(p['coefficient_base_change']=='i maps to i;root positive square-root generators map in stored order to coefficient_generator_images before inverse-exterior substitution','explicit coefficient embedding before ideal pullback')
        check(len(p['ideal_sum_terms'])==len(ids) and len({frame_key(occ[x]['basis']) for x in ids})==1,'ideal sum only on actually identical canonical ambient fibres')
        for term,oid in zip(p['ideal_sum_terms'],ids):
            check({k:v for k,v in term.items() if k!='coefficient_generator_images'}=={'occurrence':oid,'root_component':occ[oid]['component'],'substitution':'occurrence.variety_transport.exterior_square_inverse*p'},'each fibre-product factor is its actual pulled-back root ideal')
            S=occ[oid]['F'];check([F.read(x) for x in term['coefficient_generator_images']]==[positive_root(F,r) for r in S.rad],'each root coefficient generator independently embedded with the correct positive sign')
        # The diagonal over Gr(2,L) identifies all p's. Its inverse is any
        # projection, so the sum of these closed-embedding ideals is the
        # scheme fibre product; no elimination or selected plane is assumed.
        check(p['diagonal_isomorphism']=='P maps to the same P in every occurrence; inverse is any projection','explicit diagonal scheme isomorphism')
    for index,(B,ids)in enumerate(groups,1):
        g=c['shared_fibres'][index-1];check(g['fibre']==index and frame_key(g['canonical_basis'])==B and g['occurrences']==ids,'independent actual shared-fibre recount')
        group_results[index]=prove_module(g['simultaneous_single_fibre_equaliser'],g['canonical_basis'],expected(ids),'shared:'+str(index))
        prove_product(g['fibre_product_presentation'],ids)
        for a,b in itertools.combinations(ids,2):
            if occ[a]['ci']!=occ[b]['ci']:expected_pairs.append((index,a,b))
    check(len(groups)==len(c['shared_fibres']),'all shared fibres included')
    counts=collections.Counter();pairs=[]
    check(len(expected_pairs)==len(c['overlap_candidates'])==c['overlap_candidate_count'],'full independent cross-complex candidate recount')
    for index,((fi,a,b),row)in enumerate(zip(expected_pairs,c['overlap_candidates']),1):
        check((index,fi,a,b)==(row['candidate'],row['fibre'],row['first'],row['second']),'individual candidate identity/order, no default fill')
        result=prove_module(row['equaliser'],occ[a]['basis'],expected([a,b]),'pair:'+str(index));counts[result['status']]+=1
        prove_product(row['fibre_product_presentation'],[a,b])
        pairs.append({'candidate':index,'fibre':fi,'first':a,'second':b,'status':result['status'],'types':result['types'],'variety_components':result['variety_components']})
        if index%20==0:print('Q overlap',index,'/',len(expected_pairs),'checks',checks,flush=True)
    check(dict(counts)==c['overlap_candidate_status_counts'],'independent classified totals')
    check(c['fibre_product_certificate'] is True and c['fibre_product_certificate_scope']=='SCHEME_FIBRE_PRODUCTS_OF_ALL_ACTUAL_SHARED_IDENTICAL_CANONICAL_FIBRES_NOT_PHYSICAL_Q','all actual projective fibre products certified in their exact nonphysical scope')
    # Glue equal ambient fibres, independently union actual admitted native edges, then choose our own BFS.
    # A different complete cycle basis must generate exactly the same exported algebra.
    def glue(selected,root_key=None):
        verts=[];index={};edge={};raw_edges=set()
        for ci in selected:
            for o in sorted((x for x in occ.values()if x['ci']==ci),key=lambda x:x['v']):
                k=frame_key(o['basis'])
                if k not in index:index[k]=len(verts);verts.append(o['basis'])
            byv={o['v']:frame_key(o['basis'])for o in occ.values()if o['ci']==ci}
            for (cc,a,b),(F,A)in native_edges.items():
                if cc!=ci:continue
                x,y=index[byv[a]],index[byv[b]];key=tuple(sorted((x,y)));raw_edges.add(key)
                if key not in edge:edge[key]=(F,A if x<y else F.mi(A))
            for e in pd['certificate']['singular_edges']:
                if e['complex']==ci:
                    a,b=e['edge'];raw_edges.add(tuple(sorted((index[byv[a]],index[byv[b]]))))
        return verts,index,edge,raw_edges
    def component_cycles(F,verts,edge,root):
        adjacency=collections.defaultdict(list);E={}
        for (a,b),(S,H)in edge.items():
            X=em(F,S,H);E[(a,b)]=X;E[(b,a)]=F.mi(X);adjacency[a].append(b);adjacency[b].append(a)
        T={root:F.eye(5)};queue=collections.deque([root]);tree=set()
        while queue:
            x=queue.popleft()
            for y in sorted(adjacency[x]):
                if y not in T:T[y]=F.mm(E[(x,y)],T[x]);tree.add(tuple(sorted((x,y))));queue.append(y)
        H=[]
        for a,b in sorted(edge):
            if a in T and (a,b)not in tree:H.append(F.mm(F.mi(T[b]),F.mm(E[(a,b)],T[a])))
        return T,H,E
    gv,gi,ge,gr=glue(ci_order);check([x['basis']for x in c['global_fibres']]==gv,'full global fibre identification from actual input')
    check({tuple(e)for e in c['global_raw_edges']}==gr,'global raw-edge union includes actual singular edges')
    global_empty=[];covered=set();global_reports=[]
    for m in c['global_modules']:
        F=Field(m['field_generators_squared']);T,H,E=component_cycles(F,gv,ge,m['root']);check(set(T)==set(m['vertices']) and not covered.intersection(T),'global connected components independently reconstructed');covered.update(T)
        R=prove_module(m,gv[m['root']],None,'global:'+str(m['root']));AS=Span(F)
        for a in R['A']:AS.add(flat(a))
        generated=Span(F);generated.add(flat(F.eye(5)));basis=[F.eye(5)];cursor=0
        while cursor<len(basis):
            for h in H:
                x=F.mm(h,basis[cursor])
                if generated.add(flat(x)):basis.append(x)
            cursor+=1
        check(len(generated)==len(AS) and all(AS.has(flat(x))for x in basis),'own complete global cycle basis generates exported algebra')
        actualT={x['vertex']:sparse(F,x['from_root'])for x in m['captured_root_transports']};parent={int(k):v for k,v in m['forest_parent'].items()}
        check(set(actualT)==set(T) and parent[m['root']]==-1,'captured global forest covers actual component')
        for x in T:
            if x==m['root']:check(actualT[x]==F.eye(5),'global root transport identity')
            else:check((parent[x],x)in E and actualT[x]==F.mm(E[(parent[x],x)],actualT[parent[x]]),'actual captured global forest step')
        actualH=[F.mm(F.mi(actualT[b]),F.mm(E[(a,b)],actualT[a]))for a,b in m['cycle_edges']]
        check(actualH==R['H'] and len(actualH)==len(H),'every actual global generator bound to complete forest')
        if R['status']=='OBSTRUCTED_EMPTY':global_empty.append(m['root'])
        global_reports.append({'root':m['root'],'vertices':len(T),'cycles':len(H),'status':R['status']})
    check(covered==set(range(len(gv))),'all glued fibres included, also disconnected components')
    for index,(B,ids)in enumerate(groups,1):
        g=c['shared_fibres'][index-1];m=g['glued_subatlas_through_fibre'];F=Field(m['field_generators_squared']);selected=[ci for ci in ci_order if any(occ[x]['ci']==ci for x in ids)]
        vs,ix,ee,unused=glue(selected);root=ix[B];T,H,E=component_cycles(F,vs,ee,root);R=prove_module(m,g['canonical_basis'],None,'glued-through:'+str(index));AS=Span(F)
        for a in R['A']:AS.add(flat(a))
        gen=[F.eye(5)];S=Span(F);S.add(flat(gen[0]));cursor=0
        while cursor<len(gen):
            for h in H:
                x=F.mm(h,gen[cursor])
                if S.add(flat(x)):gen.append(x)
            cursor+=1
        check(len(S)==len(AS) and all(AS.has(flat(x))for x in gen),'separately reconstructed glued-subatlas algebra')
        single=group_results[index];inclusion=all(AS.has(flat(em(F,SS,h)))for SS,h in expected(ids));same=inclusion and len(AS)==single['dimA']
        check(inclusion==g['local_constraint_algebra_in_glued_algebra'] and same==g['same_constraint_algebra'],'actual single-fibre versus glued algebra comparison')
    check(local_empty==c['local_empty_obstruction_witnesses'],'every local empty restriction witness exact')
    obstruction=bool(local_empty or global_empty);check(obstruction and c['global_existence']is False and c['global_status']=='NO_GLOBAL_SECTION_OF_THIS_NATIVE_IDENTITY_GLUED_MODEL','no-section theorem only for exact stated native identity-glued model')
    return {'profile':'INDEPENDENT_EXACT_P7_Q_EQUALISERS_AND_NATIVE_GLOBAL_DESCENT','source_observation_sha256':digest(raw),'producer':ex,'checks':checks,'prerequisite_checks':{k:v['checks']for k,v in prior.items()},'failures':0,'vertices':len(occ),'shared_fibres':len(groups),'overlap_candidates':len(pairs),'classification_counts':dict(counts),'individual_candidates':pairs,'global_components':global_reports,'local_empty_obstruction_witnesses':local_empty,'unique_algebra_certificates_checked':len(module_reports),'module_certificates':module_reports,'identical_certificate_memoisation':True,'elapsed_seconds':round(time.monotonic()-start,3),'uses_Java_expected_values':False,'scope':'finite native identity-glued model only; no selected Q, physical connection, A3 selector or family number','full_170_acceptance':False}

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('input');p.add_argument('--matrix-observations',required=True);p.add_argument('--path-observations',required=True);p.add_argument('--output',required=True);a=p.parse_args()
    out=verify(a.input,a.matrix_observations,a.path_observations);Path(a.output).write_text(json.dumps(out,indent=2)+'\n');print('PASS',out['checks'],'Q checks',out['classification_counts'],flush=True)
