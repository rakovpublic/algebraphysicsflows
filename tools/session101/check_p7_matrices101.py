#!/usr/bin/env python3
"""Independent exact finite-model P7 verification; no Java imports or expected-value fixtures."""
import argparse, collections, hashlib, itertools, json, math, time
from fractions import Fraction as Q
from functools import lru_cache
from pathlib import Path

class Field:
    def __init__(self, rad):
        self.rad=tuple(map(int,rad)); self.n=1<<len(rad); self.N=2*self.n
        self.z=(Q(0),)*self.N; self.o=(Q(1),)+(Q(0),)*(self.N-1)
        gens=self.rad+(-1,)
        self.factors=tuple(math.prod(g for j,g in enumerate(gens) if mask>>j&1) for mask in range(self.N))
        self.mul=lru_cache(maxsize=65536)(self._mul); self.inv=lru_cache(maxsize=8192)(self._inv)
    def read(self,a):
        assert len(a)==self.n
        return tuple(Q(x[0]) for x in a)+tuple(Q(x[1]) for x in a)
    def add(self,a,b):return tuple(x+y for x,y in zip(a,b))
    def neg(self,a):return tuple(-x for x in a)
    def sub(self,a,b):return tuple(x-y for x,y in zip(a,b))
    def scale(self,a,s):return tuple(x*s for x in a)
    def _mul(self,a,b):
        if a==self.z or b==self.z:return self.z
        if a==self.o:return b
        if b==self.o:return a
        out=[Q(0)]*self.N
        for i,x in enumerate(a):
            if x:
                for j,y in enumerate(b):
                    if y:out[i^j]+=x*y*self.factors[i&j]
        return tuple(out)
    def _inv(self,a):
        assert a!=self.z,'zero divisor/inverse of zero'
        for bit in reversed(range(len(self.rad)+1)):
            if any(x for mask,x in enumerate(a) if mask>>bit&1):
                b=tuple(-x if mask>>bit&1 else x for mask,x in enumerate(a))
                return self.mul(b,self.inv(self.mul(a,b)))
        return (1/a[0],)+(Q(0),)*(self.N-1)
    def conj(self,a):return a[:self.n]+tuple(-x for x in a[self.n:])
    def mat(self,a):return [[self.read(x) for x in row] for row in a]
    def eye(self,n):return [[self.o if i==j else self.z for j in range(n)] for i in range(n)]
    def mm(self,a,b):
        c=[[self.z for _ in b[0]] for _ in a]
        for i,row in enumerate(a):
            for k,x in enumerate(row):
                if x!=self.z:
                    for j,y in enumerate(b[k]):
                        if y!=self.z:c[i][j]=self.add(c[i][j],self.mul(x,y))
        return c
    def adj(self,a):return [[self.conj(a[j][i]) for j in range(len(a))] for i in range(len(a[0]))]
    def ms(self,a,b):return [[self.sub(x,y) for x,y in zip(r,s)] for r,s in zip(a,b)]
    def ma(self,a,b):return [[self.add(x,y) for x,y in zip(r,s)] for r,s in zip(a,b)]
    def mv(self,a,v):return [self.sum(self.mul(x,y) for x,y in zip(row,v)) for row in a]
    def sum(self,xs):
        s=self.z
        for x in xs:s=self.add(s,x)
        return s
    def rref(self,rows,width=None):
        a=[list(row) for row in rows]; width=len(a[0]) if width is None and a else (width or 0); piv=[]; k=0
        for j in range(width):
            hit=next((i for i in range(k,len(a)) if a[i][j]!=self.z),None)
            if hit is None:continue
            a[k],a[hit]=a[hit],a[k]; s=self.inv(a[k][j]); a[k]=[self.mul(x,s) for x in a[k]]
            for i in range(len(a)):
                if i!=k and a[i][j]!=self.z:
                    s=a[i][j]; a[i]=[self.sub(x,self.mul(s,y)) for x,y in zip(a[i],a[k])]
            piv.append(j); k+=1
            if k==len(a):break
        return a,piv
    def rank(self,a,width=None):return len(self.rref(a,width)[1])
    def mi(self,a):
        n=len(a); rows,p=self.rref([r+s for r,s in zip(a,self.eye(n))],n)
        assert p==list(range(n));return [r[n:] for r in rows]

class Span:
    def __init__(self,F):self.F=F;self.rows=[];self.piv=[]
    def reduced(self,v):
        F=self.F; v=list(v)
        for row,p in zip(self.rows,self.piv):
            if v[p]!=F.z:
                s=v[p];v=[F.sub(a,F.mul(s,b)) for a,b in zip(v,row)]
        return v
    def add(self,v):
        F=self.F;v=self.reduced(v); p=next((j for j,x in enumerate(v) if x!=F.z),None)
        if p is None:return False
        s=F.inv(v[p]);self.rows.append([F.mul(x,s) for x in v]);self.piv.append(p);return True
    def has(self,v):return all(x==self.F.z for x in self.reduced(v))
    def __len__(self):return len(self.rows)

def flat(a):return [x for row in a for x in row]
def dumps(a):
    """Match TypedJson's ordered JSON,including its long control-character escapes.
    A literal backslash+n is not a newline. No floating native certificate values exist.
    """
    if a is None:return 'null'
    if type(a) is bool:return 'true' if a else 'false'
    if type(a) is int:return str(a)
    if isinstance(a,str):return '"'+''.join(('\\'+c) if c in ('"','\\') else ('\\u%04x'%ord(c)) if ord(c)<32 else c for c in a)+'"'
    if isinstance(a,(list,tuple)):return '['+','.join(dumps(x) for x in a)+']'
    if isinstance(a,dict):return '{'+','.join(dumps(k)+':'+dumps(v) for k,v in a.items())+'}'
    raise TypeError('unsupported native JSON primitive: '+type(a).__name__)
def digest(s):return hashlib.sha256(s.encode()).hexdigest()

PRODUCERS=('LocalCarrierAtlas.p7-matrix-presentation','LocalCarrierAtlas.p7-glued-matrix-presentation','LocalCarrierAtlas.p7-shared-matrix-presentation')

def verify_holonomy_base_actions(F,c,H,input_hash,check):
    I=F.eye(5);check(len(c['holonomy_base_actions'])==len(H),'every actual cycle receives a scoped base-action certificate')
    for hi,h in enumerate(H):
        action=c['holonomy_base_actions'][hi];rank=F.rank(h)
        check(action['assertion_id']=='T8340.'+input_hash+'.'+c['component']+'.'+str(hi),'input/component/cycle-bound holonomy assertion')
        check(action['cycle_index']==hi==action['invariance_equations_cycle_index'] and action['matrix_rank']==rank==5,'actual automorphism and same cycle ideal index')
        check(action['is_identity_matrix']==(h==I) and action['is_automorphism'] is True,'identity is recomputed,not inferred from a label')
        check(action['base_variety_action']=='IDENTITY_ON_COMMON_INV2_BASE' and action['proof']=='INVERTIBLE_COMMON_INVARIANCE_IMPLIES_SAME_GRASSMANN_POINT','invertible common-invariance proof applies to whole projective Inv2 base,not just samples')
        check(all(action[k] is False for k in ['plane_existence_derived','emptiness_inferred_from_nonidentity','tautological_fibre_triviality_derived','global_trivialization_derived']),'no empty/existence/vector-bundle/trivialization promotion')


def verify(path,expected_operation=PRODUCERS[0]):
    raw=Path(path).read_text(); doc=json.loads(raw); checks=0; components=[]; start=time.monotonic()
    def check(ok,label):
        nonlocal checks
        if not ok:raise AssertionError(label)
        checks+=1
    payload=json.loads(raw); execution=payload['certificate'].pop('execution'); text=dumps(payload)
    check(digest(text)==execution['payload_sha256'],'actual payload serialization')
    check(digest(execution['input_canonical'])==execution['input_hash'],'actual typed atlas input')
    check(expected_operation in PRODUCERS and execution['operation_id']==doc['operation']==expected_operation,'actual registered producer')
    query=doc['certificate'].get('query')
    if expected_operation==PRODUCERS[0]:check(query is None,'original component query unchanged')
    else:
        check(query=='GLUED' if expected_operation==PRODUCERS[1] else isinstance(query,str) and query.startswith('SHARED:') and len(query)==71 and all(x in '0123456789abcdef' for x in query[7:]),'explicit joint graph query')
        check(execution['input_canonical'].endswith('\nquery='+str(len(query))+':'+query),'joint query bound into actual typed input')
    check(digest('\n'.join(str(execution[x]) for x in ['operation_id','input_hash','region','provenance'])+'\n'+text)==execution['output_hash'],'actual output binding')
    check(doc['certificate']['local_choice_made'] is False,'no chosen native plane')
    for c in doc['certificate']['components']:
        before=checks; F=Field(c['field_generators_squared']); d=5; I=F.eye(d); zero=[[F.z]*d for _ in range(d)]
        check(F.n==c['coefficient_masks'] and F.N<=(64 if expected_operation==PRODUCERS[0] else 128),'coefficient masks and original field-degree caps')
        check(c.get('field_degree_over_Q',F.N)==F.N,'actual field degree')
        for mask in range(1,F.n):
            v=math.prod(p for j,p in enumerate(F.rad) if mask>>j&1)
            check(v>0 and math.isqrt(v)**2!=v,'independent real square classes')
        check(c['cycle_count_check'] and len(c['cycle_edges'])==c['fundamental_cycles']==c['nonsingular_edges']-c['vertices']+1,'graph cycle count')
        check(len(c['vertex_indices'])==c['vertices'] and len(set(c['vertex_indices']))==c['vertices'],'actual vertices')
        for edge in c['cycle_edges']:check(len(edge)==2 and all(v in c['vertex_indices'] for v in edge),'cycle edge in component')
        G=F.mat(c['gram']);Gi=F.mat(c['gram_inverse']); H=[F.mat(x) for x in c['cycle_holonomies']]
        root=[[tuple([Q(z[0])]+[Q(0)]*(F.n-1)+[Q(z[1])]+[Q(0)]*(F.n-1)) for z in v] for v in c['native_root_basis_vectors']]
        check(len(root)==5 and all(len(v)==10 for v in root) and F.rank(root)==5,'native root basis rank')
        expected_gram=[[F.sum(F.mul(F.conj(x),y) for x,y in zip(u,v)) for v in root] for u in root]
        check(expected_gram==G,'native rref Hermitian Gram convention')
        pivots=[next(j for j,x in enumerate(v) if x!=F.z) for v in root]
        check(pivots==c['root_pivots'] and pivots==sorted(pivots),'actual root pivot convention')
        check(all(root[i][p]==(F.o if i==j else F.z) for i in range(5) for j,p in enumerate(pivots)),'root basis actually reduced at pivots')
        check(F.mm(G,Gi)==I and F.adj(G)==G,'Gram inverse and Hermitian form')
        def star(x):return F.mm(Gi,F.mm(F.adj(x),G))
        for h in H:check(F.mm(star(h),h)==I,'cycle h-unitarity')
        verify_holonomy_base_actions(F,c,H,execution['input_hash'],check)
        generated=[I]; S=Span(F);S.add(flat(I)); cursor=0
        while cursor<len(generated):
            for h in H:
                x=F.mm(h,generated[cursor])
                if S.add(flat(x)):generated.append(x)
            cursor+=1
        A=[F.mat(x) for x in c['star_algebra_basis']]; C=[F.mat(x) for x in c['commutant_basis']];Z=[F.mat(x) for x in c['centre_basis']]
        for label,observed in [('kato_algebra_basis',c['kato_algebra_basis']),('star_algebra_basis',c['star_algebra_basis'])]:
            B=[F.mat(x) for x in observed];Bspan=Span(F)
            for x in B:check(Bspan.add(flat(x)),label+' independent');check(S.has(flat(x)),label+' in actual generated algebra')
            check(len(Bspan)==len(S),label+' complete')
        check(len(S)==c['dimA']==c['dimAstar'],'ordinary/star algebra dimensions')
        for a in A:
            check(S.has(flat(star(a))),'h-adjoint closure')
            for b in A:check(S.has(flat(F.mm(a,b))),'multiplicative closure')
        equations=[]
        for h in H:
            for i in range(d):
                for j in range(d):
                    v=[F.z]*(d*d)
                    for k in range(d):
                        v[i*d+k]=F.add(v[i*d+k],h[k][j]);v[k*d+j]=F.sub(v[k*d+j],h[i][k])
                    equations.append(v)
        independent_dimC=d*d-F.rank(equations,d*d); CS=Span(F)
        for x in C:
            check(CS.add(flat(x)),'commutant independence')
            for h in H:check(F.mm(x,h)==F.mm(h,x),'commutant equations')
        check(len(CS)==independent_dimC==c['dim_commutant'],'complete independently solved commutant')
        # Restrict all commutation equations to the independently generated algebra.
        restricted=[[F.sum(F.mul(co,a) for co,a in zip(row,flat(x))) for x in A] for row in equations]
        independent_dimZ=len(A)-F.rank(restricted,len(A)); ZS=Span(F)
        for z in Z:
            check(ZS.add(flat(z)) and S.has(flat(z)) and CS.has(flat(z)),'centre membership/independence')
        check(len(ZS)==independent_dimZ==c['dim_centre'],'independently solved centre dimension')
        es=[]; types=[]
        for b in c['central_blocks']:
            e=F.mat(b['e0']);e1=F.mat(b['e1']);n=b['n'];m=b['m'];types.append((n,m));es.append(e)
            check(not b['quadratic'] and e1==zero,'actual split-field block, not silently discarded quadratic')
            check(F.mm(e,e)==e and star(e)==e and ZS.has(flat(e)),'central self-adjoint idempotent')
            check(F.rank(e)==b['rank']==n*m,'central idempotent exact rank')
            Ae=Span(F)
            for a in A:Ae.add(flat(F.mm(a,e)))
            check(len(Ae)==b['dim_Ae']==n*n,'block algebra dimension')
            check(n==1 or m==1,'profile supports absolute split certification')
            # n=1: one-dimensional unital algebra on rank-m block. m=1: rank n and n^2 algebra = full End.
        check(len(es)==independent_dimZ,'primitive central block count')
        total=zero
        for i,e in enumerate(es):
            total=F.ma(total,e)
            for j in range(i):check(F.mm(e,es[j])==zero,'orthogonal central blocks')
        check(total==I,'central idempotents resolve identity')
        check(sum(n*n for n,m in types)==len(A) and sum(m*m for n,m in types)==len(C) and sum(n*m for n,m in types)==d,'semisimple representation identities')
        combos=list(itertools.product(*(range(m+1) for n,m in types)))
        ranks=sorted({sum(n*r for (n,m),r in zip(types,v)) for v in combos})
        check(ranks==c['invariant_submodule_ranks'],'invariant submodule rank set')
        expected_dv={tuple(v)+(sum(r*(m-r) for (n,m),r in zip(types,v)),) for v in combos if sum(n*r for (n,m),r in zip(types,v))==2}
        observed_dv={tuple(v['dimension_vector_and_dimension']) for v in c['variety_components']}
        check(expected_dv==observed_dv,'complete Grassmann-product irreducible component list/dimensions')
        pairs=list(itertools.combinations(range(5),2));check([list(x) for x in pairs]==c['plucker_variables'],'Plucker variable convention')
        def poly(terms):
            out={}
            for exp,coeff in terms:
                key=tuple(exp);value=F.read(coeff);check(sum(exp)==2 and len(exp)==10,'homogeneous quadratic term')
                out[key]=F.add(out.get(key,F.z),value)
            return {k:v for k,v in out.items() if v!=F.z}
        pl=[poly(p) for p in c['plucker_ideal_generators']]; expected_pl=[]
        for a,b,cc,dd in itertools.combinations(range(5),4):
            p={}
            for (u,v),(w,x),sign in [((a,b),(cc,dd),1),((a,cc),(b,dd),-1),((a,dd),(b,cc),1)]:
                e=[0]*10;e[pairs.index((u,v))]+=1;e[pairs.index((w,x))]+=1;p[tuple(e)]=F.scale(F.o,sign)
            expected_pl.append(p)
        check({tuple(sorted(x.items())) for x in pl}=={tuple(sorted(x.items())) for x in expected_pl},'five explicit Plucker quadrics')
        allpolys=list(pl)
        check(len(H)==len(c['exterior_square_actions'])==len(c['invariance_ideal_generators_by_cycle']),'all actual cycle actions accounted')
        for h,wa,exported in zip(H,c['exterior_square_actions'],c['invariance_ideal_generators_by_cycle']):
            W=F.mat(wa)
            expectedW=[[F.sub(F.mul(h[i][a],h[j][b]),F.mul(h[i][b],h[j][a])) for a,b in pairs] for i,j in pairs]
            check(W==expectedW,'actual exterior-square action minors')
            obs={tuple(p['row_pair']):poly(p['terms']) for p in exported}; expected={}
            for i,j in itertools.combinations(range(10),2):
                p={}
                for t in range(10):
                    for a,b,co in [(t,j,W[i][t]),(t,i,F.neg(W[j][t]))]:
                        ex=[0]*10;ex[a]+=1;ex[b]+=1;ex=tuple(ex);p[ex]=F.add(p.get(ex,F.z),co)
                p={e:co for e,co in p.items() if co!=F.z}
                if p:expected[(i,j)]=p
            check(obs==expected,'every explicit projective line-invariance generator')
            allpolys.extend(obs.values())
        for v in c['variety_components']:
            check(v['point_status']=='EXACT_FIELD_POINT','exact field point exported for each actual variety component')
            B=[[F.read(x) for x in row] for row in v['sample_plane_basis_vectors']]
            check(len(B)==2 and F.rank(B)==2,'sample plane rank')
            BS=Span(F)
            for b in B:BS.add(b)
            for h in H:
                for b in B:check(BS.has(F.mv(h,b)),'sample actual holonomy invariance')
            p=[F.sub(F.mul(B[0][i],B[1][j]),F.mul(B[0][j],B[1][i])) for i,j in pairs]
            check(any(x!=F.z for x in p),'nonzero projective point')
            jac=[]
            for pol in allpolys:
                value=F.z;row=[F.z]*10
                for ex,co in pol.items():
                    active=[j for j,e in enumerate(ex) for _ in range(e)];a,b=active
                    value=F.add(value,F.mul(co,F.mul(p[a],p[b])))
                    row[a]=F.add(row[a],F.mul(co,p[b]));row[b]=F.add(row[b],F.mul(co,p[a]))
                check(value==F.z,'point satisfies exported ideal')
                if any(x!=F.z for x in row):jac.append(row)
            tangent=9-F.rank(jac,10)
            check(tangent==v['dimension_vector_and_dimension'][-1]==v['sample_tangent_dimension'],'independent projective Jacobian tangent dimension')
        status='OBSTRUCTED_EMPTY' if not expected_dv else 'DETERMINED' if len(expected_dv)==1 and next(iter(expected_dv))[-1]==0 else 'MODULI'
        check(c['exact_status']==status,'independent exact component classification')
        if sorted(types)==[(1,1),(4,1)]:check(ranks==[0,1,4,5] and not expected_dv,'split rank obstruction only under actual hypotheses')
        components.append({'component':c['component'],'complex_id':c['complex_id'],'field_generators_squared':list(F.rad),'dimA':len(S),'dimC':independent_dimC,'dimZ':independent_dimZ,'types':types,'ranks':ranks,'variety_dimension_vectors':sorted(expected_dv),'status':status,'checks':checks-before})
        print(c['component'],status,checks-before,'checks',flush=True)
    check(len({x['component'] for x in components})==len(components),'unique actual component IDs')
    return {'profile':'INDEPENDENT_EXACT_P7_MATRICES_AND_PROJECTIVE_VARIETIES','input_sha256':digest(raw),'producer':execution,'checks':checks,'failures':0,'components':components,'classification_counts':dict(collections.Counter(c['status'] for c in components)),'elapsed_seconds':round(time.monotonic()-start,3),'scope':'existing finite P7 model; no native physical/A3/fermionic bridge; no candidate transporters beyond recovered native holonomies','full_170_acceptance':False}

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('input');p.add_argument('--output',required=True);p.add_argument('--producer',choices=PRODUCERS,default=PRODUCERS[0]);a=p.parse_args()
    result=verify(a.input,a.producer);Path(a.output).write_text(json.dumps(result,indent=2)+'\n');print('PASS',result['checks'],'exact checks',result['classification_counts'],flush=True)
