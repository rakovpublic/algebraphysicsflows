"""Independent fixed-degree coefficient audit,not an ideal solver or Java-value oracle."""
import itertools


def verify_family(K,basis,data,check,graph=False):
    d=len(basis);offset=20 if graph else 10;nv=offset+d;pairs=list(itertools.combinations(range(5),2));row_pairs=list(itertools.combinations(range(10),2))
    check(data['parameter_count']==d and data['ambient_dimension']==5,'actual family parameter/carrier dimensions')
    prefixes=['p','q'] if graph else ['p'];check(data['variables']==[prefix+('%d%d'%ij) for prefix in prefixes for ij in pairs]+['t%d'%a for a in range(d)],'actual independent variable order')
    check(data['coefficient_field_degree_over_Q']==K.N and data['scalar_bit_cap']==4096,'actual field and bit cap')
    cap=data['term_cap'];check(type(cap) is int and 1<=cap<=4096,'preregistered lowered active-term cap')
    check(data['saturation_computed'] is False and data['variety_decomposition_computed'] is False,'expanded equations are not saturation/decomposition')
    check(data['relative_equations_only'] is True and data['native_base_ideals_required' if graph else 'native_base_ideal_required'] is True,'relative equations require independently checked native base ideals')
    check(data['native_base_ideal_source']==('Conjoin both addressed native source/target cycle-invariance ideals in the displayed common field' if graph else 'LocalCarrierAtlas.p7-matrix-presentation,matching component and actual cycle matrices;conjoin its cycle-invariance generators'),'explicit base-ideal dependency')
    check(data['open_conditions']==(['p != 0','q != 0','det(sum_a t_a*C_a) != 0'] if graph else ['p != 0 (union of ten projective charts)','det(sum_a t_a*C_a) != 0; determinant/saturation NOT expanded here']),'projective/unit open conditions remain explicit')
    if graph:
        check(data['parameters_projectivized'] is False,'matrix parameters are affine,not identified up to scalar')
        check(data['variable_convention']=='independent p then q in lexicographic Lambda^2 pairs,then affine t_a multiplying displayed hom_basis;no p=q identification','relative graph is not fixed-plane incidence')
        check(data['equation']=='((Lambda^2(sum_a t_a*C_a))p)_i*q_j-((Lambda^2(sum_a t_a*C_a))p)_j*q_i','bihomogeneous projective graph convention')
    def big(x):return any(q.numerator.bit_length()>4096 or q.denominator.bit_length()>4096 for q in x)
    if graph:
        f=data['factored_generators'];check(f['encoding']=='MINOR2_PROJECTIVE_GRAPH_V1' and f['matrix_dimension']==5 and f['parameter_count']==d and f['expanded_coefficients_required'] is False,'complete straight-line generator encoding separate from expansion')
        check(f['graph_row_pairs']==[list(p) for p in row_pairs] and f['definition']=='X_ij=sum displayed coefficients*t_a; W_(ij,uv)=X_iu*X_jv-X_iv*X_ju; graph_(k,l)=sum_v W_kv*p_v*q_l-W_lv*p_v*q_k','all 45 actual minor graph generators have fixed operator semantics')
        expected_entries=[];stopped=None
        if d>25 or K.N>128:stopped={'reason':'fixed-native factored profile limit','row':0,'column':0,'parameter':0}
        else:
            for i in range(5):
                for j in range(5):
                    terms=[]
                    for a,A in enumerate(basis):
                        if big(A[i][j]):stopped={'reason':'exact scalar numerator/denominator bit cap 4096','row':i,'column':j,'parameter':a};break
                        if A[i][j]!=K.z:terms.append((a,A[i][j]))
                    if stopped:break
                    if terms:expected_entries.append((i,j,terms))
                if stopped:break
        observed=[]
        for i,j,terms in f['affine_matrix_entries']:observed.append((i,j,[(a,K.read(z)) for a,z in terms]))
        check(observed==expected_entries and f['complete']==(stopped is None) and f['frontier']==stopped,'every factored affine entry bound to complete actual Hom basis or exact input frontier')
    def decode(terms):
        p={}
        for e,raw in terms:
            check(len(e)==nv and all(type(x) is int and x>=0 for x in e),'exact nonnegative exponent vector')
            check(len(raw)==K.n and all(len(z)==2 and all(isinstance(v,str) for v in z) for z in raw),'exact coefficient strings in actual field')
            z=K.read(raw);e=tuple(e);check(z!=K.z and e not in p,'nonzero unique canonical terms');p[e]=z
        return p
    expected_plucker=[];index={ij:i for i,ij in enumerate(pairs)}
    for off in ([0,10] if graph else [0]):
        for a,b,c,e in itertools.combinations(range(5),4):
            p={}
            for left,right,sign in [((a,b),(c,e),1),((a,c),(b,e),-1),((a,e),(b,c),1)]:
                ex=[0]*nv;ex[off+index[left]]+=1;ex[off+index[right]]+=1;p[tuple(ex)]=K.scale(K.o,sign)
            expected_plucker.append(p)
    actual_plucker=[decode(p) for p in data['plucker_ideal_generators']]
    check(actual_plucker==expected_plucker,'independently constructed source/target Plucker quadrics')
    # Direct entrywise minor coefficients,not Java's polarized exterior-matrix routine.
    def exterior(A,B,diagonal):
        out=[]
        for r,s in pairs:
            row=[]
            for u,v in pairs:
                z=K.sub(K.mul(A[r][u],B[s][v]),K.mul(A[r][v],B[s][u]))
                if not diagonal:z=K.add(z,K.sub(K.mul(B[r][u],A[s][v]),K.mul(B[r][v],A[s][u])))
                row.append(z)
            out.append(row)
        return out
    acc=[{} for _ in row_pairs];active=0;completed=0;failure=None
    def stop(reason,stage,a=0,b=0,row=-1,column=-1,side=-1):return {'reason':reason,'stage':stage,'next_parameter_pair':[a,b],'row_index':row,'column':column,'coefficient_side':side}
    bit_reason='exact scalar numerator/denominator bit cap 4096'
    if K.N>(128 if graph else 64):failure=stop('coefficient-field degree exceeds common-field cap 128' if graph else 'coefficient-field degree exceeds native cap 64','INPUT_BASIS')
    elif d>25:failure=stop('intertwiner basis exceeds dim Hom(K^5,K^5)=25' if graph else 'self-intertwiner basis exceeds dim End(K^5)=25','INPUT_BASIS')
    elif any(big(x) for A in basis for row in A for x in row):failure=stop(bit_reason,'INPUT_BASIS')
    diagonals=[]
    if failure is None:
        for A in basis:
            W=exterior(A,A,True)
            if any(big(x) for row in W for x in row):failure=stop(bit_reason,'DIAGONAL_EXTERIOR_SQUARE');break
            diagonals.append(W)
    accumulation_stage='GRAPH_ACCUMULATION' if graph else 'INVARIANCE_ACCUMULATION'
    if failure is None:
        for a in range(d):
            for b in range(a,d):
                if a!=b and any(big(K.add(x,y)) for ar,br in zip(basis[a],basis[b]) for x,y in zip(ar,br)):
                    failure=stop(bit_reason,'POLARIZED_EXTERIOR_SQUARE',a,b);break
                W=diagonals[a] if a==b else exterior(basis[a],basis[b],False)
                for ri,(i,j) in enumerate(row_pairs):
                    for v in range(10):
                        for side,(u,w,z) in enumerate(((v,j,W[i][v]),(v,i,K.neg(W[j][v])))):
                            if side==0 and (big(W[i][v]) or big(W[j][v])):
                                failure=stop(bit_reason,accumulation_stage,a,b,ri,v,side);break
                            if z==K.z:continue
                            ex=[0]*nv;ex[u]+=1;ex[(10 if graph else 0)+w]+=1;ex[offset+a]+=1;ex[offset+b]+=1;ex=tuple(ex)
                            old=acc[ri].get(ex);new=z if old is None else K.add(old,z)
                            if big(new):failure=stop(bit_reason,accumulation_stage,a,b,ri,v,side);break
                            if new==K.z:
                                if old is not None:del acc[ri][ex];active-=1
                            else:
                                if old is None and active>=cap:
                                    failure=stop('active invariance term cap reached before next coefficient insertion',accumulation_stage,a,b,ri,v,side);break
                                acc[ri][ex]=new
                                if old is None:active+=1
                        if failure is not None:break
                    if failure is not None:break
                if failure is not None:break
                completed+=1
            if failure is not None:break
    complete=failure is None
    check(data['closed_equations_complete'] is complete,'completeness independently replayed')
    check(data['status']==(('EXACT_GRAPH_COEFFICIENTS_EXPANDED_NOT_SOLVED' if graph else 'EXACT_COEFFICIENTS_EXPANDED_NOT_SOLVED') if complete else 'RESOURCE_LIMIT_NOT_OBSTRUCTION'),'resource frontier is not obstruction or solved variety')
    check(data['frontier']==failure and data['parameter_pairs_completed']==completed,'exact first frontier and completed parameter pairs')
    check(data['active_graph_terms' if graph else 'active_invariance_terms']==active,'exact active partial/final term count')
    generators='parameterized_graph_ideal_generators' if graph else 'parameterized_invariance_ideal_generators'
    field=generators if complete else 'partial_polynomial_accumulators'
    other='partial_polynomial_accumulators' if complete else generators
    check(data[other]==[],'partial accumulators never presented as completed generators')
    actual={}
    for row in data[field]:
        ij=tuple(row['row_pair']);check(ij in row_pairs and ij not in actual,'unique valid row pair');p=decode(row['terms']);check(bool(p),'omit zero polynomials');actual[ij]=p
    expected={ij:p for ij,p in zip(row_pairs,acc) if p}
    check(actual==expected,'all parameter/Plucker coefficients independently reconstructed,including exact partial prefix')
    return {'complete':complete,'active_terms':active,'parameter_pairs_completed':completed,'frontier':failure,'saturation_computed':False,'decomposition_computed':False}
