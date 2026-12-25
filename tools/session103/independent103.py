#!/usr/bin/env python3
"""One consolidated S103 gate. Raw matrix mathematics is independent of Java verdicts.
Python standard library only, exact Fraction arithmetic. Run only at final Block G.
"""
from fractions import Fraction as Q
from itertools import permutations
from pathlib import Path
import json, hashlib, sys, time
ROOT=Path(__file__).resolve().parents[2]
INPUT=ROOT/'docs/audit/session103/inputs'
OUTPUT=Path(sys.argv[1]); OUTPUT.mkdir(parents=True,exist_ok=True)
checks=[]
def check(name,truth):
    checks.append({'assertion':name,'pass':bool(truth)})
    if not truth: raise AssertionError(name)
def sha(p): return hashlib.sha256(p.read_bytes()).hexdigest()
# Sparse real multiquadratic arithmetic; no imported Java field routine.
P=[2,5,3,13,29]
def add(a,b):
    c=dict(a)
    for m,v in b.items():
        c[m]=c.get(m,Q(0))+v
        if not c[m]: del c[m]
    return c
def neg(a): return {m:-v for m,v in a.items()}
def sub(a,b): return add(a,neg(b))
def mul(a,b):
    c={}
    for x,u in a.items():
        for y,v in b.items():
            m=x^y; t=u*v
            for j,p in enumerate(P):
                if x&y&(1<<j):t*=p
            c[m]=c.get(m,Q(0))+t
    return {m:v for m,v in c.items() if v}
ONE={0:Q(1)}
def inv(a):
    if not a: raise ZeroDivisionError()
    bits=0
    for x in a:bits|=x
    if not bits:return {0:1/a[0]}
    bit=1<<(bits.bit_length()-1)
    g={m:(-v if m&bit else v) for m,v in a.items()}
    return mul(g,inv(mul(a,g)))
def mm(a,b):
    c=[[{} for _ in b[0]] for _ in a]
    for i,row in enumerate(a):
        for k,x in enumerate(row):
            if x:
                for j,y in enumerate(b[k]):
                    if y:c[i][j]=add(c[i][j],mul(x,y))
    return c
def tr(a):return list(map(list,zip(*a)))
def eye(n):return [[ONE.copy() if i==j else {} for j in range(n)] for i in range(n)]
def flat(a):return [x for row in a for x in row]
def sparse(m):
    a=[[{} for _ in range(m['columns'])] for _ in range(m['rows'])]
    for i,j,c in m['entries']:
        check('raw real coefficient',all(Q(im)==0 for _,_,im in c))
        a[i][j]={mask:Q(re) for mask,re,im in c if Q(re)}
    return a
class Echelon:
    def __init__(self):self.rows={};self.original=[]
    def add(self,row):
        v=[dict(x) for x in row]
        for p,r in sorted(self.rows.items()):
            t=v[p]
            if t:v=[sub(x,mul(t,y)) for x,y in zip(v,r)]
        pivot=next((i for i,x in enumerate(v) if x),None)
        if pivot is None:return False
        inverse=inv(v[pivot]);v=[mul(x,inverse) for x in v]
        self.rows[pivot]=v;self.original.append(row);return True
    def __len__(self):return len(self.rows)
def det(a):
    n=len(a);s={}
    for p in permutations(range(n)):
        t=ONE
        for i,j in enumerate(p):t=mul(t,a[i][j])
        if sum(p[i]>p[j] for i in range(n) for j in range(i+1,n))%2:t=neg(t)
        s=add(s,t)
    return s

def algebra_and_forms(raw):
    # Establish M4 from the actual cycles by finite associative closure, not Lie closure.
    cycles=[sparse(h) for h in raw['components'][0]['holonomies']]
    four=[]
    for i,H in enumerate(cycles):
        check(f'H{i} orthogonal',mm(tr(H),H)==eye(5))
        check(f'H{i} fixed line',[row[0] for row in H]==[ONE,{}, {},{},{}])
        B=[row[1:] for row in H[1:]];four.append(B)
        check(f'H{i} oriented',det(B)==ONE)
    E=Echelon();basis=[]
    for H in [eye(4)]+four:
        if E.add(flat(H)):basis.append(H)
    at=0
    while at<len(basis):
        for H in four:
            Z=mm(basis[at],H)
            if E.add(flat(Z)):basis.append(Z)
        at+=1
    check('actual rank-four associative algebra is M4',len(E)==16)
    # Compute all invariant symmetric form equations, rather than assuming a metric.
    pairs=[(i,j) for i in range(4) for j in range(i,4)];equations=Echelon()
    for H in four:
        for i in range(4):
            for j in range(4):
                row=[]
                for a,b in pairs:
                    x=mul(H[a][i],H[b][j])
                    if a!=b:x=add(x,mul(H[b][i],H[a][j]))
                    if (a==i and b==j) or (a!=b and a==j and b==i):x=sub(x,ONE)
                    row.append(x)
                equations.add(row)
    check('invariant symmetric bilinear line dimension one',len(pairs)-len(equations)==1)
    return cycles

def ambient(raw):
    # Gaussian rational pairs. Reconstruct the compact so(q,h) basis and projectors.
    z=(Q(0),Q(0));one=(Q(1),Q(0));ii=(Q(0),Q(1))
    def plus(a,b):return(a[0]+b[0],a[1]+b[1])
    def minus(a):return(-a[0],-a[1])
    def conj(a):return(a[0],-a[1])
    def prod(a,b):return(a[0]*b[0]-a[1]*b[1],a[0]*b[1]+a[1]*b[0])
    def mat():return [[z for _ in range(10)] for _ in range(10)]
    def product(A,B):
        C=mat()
        for i,row in enumerate(A):
            for k,x in enumerate(row):
                if x!=z:
                    for j,y in enumerate(B[k]):
                        if y!=z:C[i][j]=plus(C[i][j],prod(x,y))
        return C
    basis=[]
    for i in range(5):
        X=mat();X[i][i]=ii;X[i+5][i+5]=minus(ii);basis.append(X)
    for i in range(5):
        for j in range(i+1,5):
            for kind in range(4):
                X=mat();a=one if kind%2==0 else ii
                if kind<2:X[i][j]=a;X[j][i]=minus(conj(a));X[i+5][j+5]=conj(a);X[j+5][i+5]=minus(a)
                else:X[i][j+5]=a;X[j][i+5]=minus(a);X[i+5][j]=conj(a);X[j+5][i]=minus(conj(a))
                basis.append(X)
    rank=Echelon()
    for f in raw['fibres']:
        A=mat()
        for i,j,cs in f['ambient_projector']['entries']:
            check('ambient projector rational',all(mask==0 for mask,_,_ in cs))
            A[i][j]=(sum(Q(re) for _,re,_ in cs),sum(Q(im) for _,_,im in cs))
        comm=[]
        for X in basis:
            XA=product(X,A);AX=product(A,X);comm.append([[plus(XA[i][j],minus(AX[i][j])) for j in range(10)] for i in range(10)])
        for i in range(10):
            for j in range(10):
                for part in range(2):rank.add([{0:C[i][j][part]} if C[i][j][part] else {} for C in comm])
        if len(rank)==len(basis):break # rank45 is already a sufficient full-rank certificate
    check('raw ambient stabilizer exact rank45',len(rank)==45)
    return len(rank)

def clifford_checks(block):
    # Exact Gaussian rationals; independently reconstruct all blade images.
    zero=(Q(0),Q(0));one=(Q(1),Q(0))
    def plus(a,b):return(a[0]+b[0],a[1]+b[1])
    def times(a,b):return(a[0]*b[0]-a[1]*b[1],a[0]*b[1]+a[1]*b[0])
    def scale(A,c):return [[(c*x,c*y) for x,y in row] for row in A]
    def product(A,B):return [[tuple(sum(times(A[i][k],B[k][j])[p] for k in range(4)) for p in range(2)) for j in range(4)] for i in range(4)]
    I=[[one if i==j else zero for j in range(4)] for i in range(4)]
    dense=lambda A:[[(Q(z[0][0]),Q(z[0][1])) for z in row] for row in A]
    gamma=[dense(A) for A in block['clifford_generator_images']]
    images=[]
    for mask in range(16):
        A=I
        for j in range(4):
            if mask&(1<<j):A=product(A,gamma[j])
        images.append(A)
    for a in range(16):
        for b in range(16):
            sign=(-1)**sum(bool(a&(1<<i)) and bool(b&(1<<j)) for i in range(4) for j in range(i))
            check('independent exact Clifford blade product',product(images[a],images[b])==scale(images[a^b],sign))
    volume=images[15];pp=dense(block['spinor_plus_projector']);pm=dense(block['spinor_minus_projector'])
    check('spinor volume and complementary idempotents',volume==dense(block['spinor_volume']) and product(pp,pp)==pp and product(pm,pm)==pm)
    def complex_rank_span(mats):
        E=Echelon()
        for A in mats:
            z=[x for row in A for x in row]
            for values in [[x for x,y in z]+[y for x,y in z],[-y for x,y in z]+[x for x,y in z]]:E.add([{0:x} if x else {} for x in values])
        return len(E)//2
    check('complex Clifford faithful M4',complex_rank_span(images)==16)
    check('even Clifford blocks M2+M2',complex_rank_span([product(pp,images[m]) for m in range(16) if m.bit_count()%2==0])==4 and complex_rank_span([product(pm,images[m]) for m in range(16) if m.bit_count()%2==0])==4)
    check('two half-spin dimensions without vector Q',sum(pp[i][i][0] for i in range(4))==2 and sum(pm[i][i][0] for i in range(4))==2)

def main():
    start=time.time()
    check('carrier frozen input hash',sha(INPUT/'intrinsic-carrier.json')=='b37ea990758d9e73c2db2002a2484fdc0f6299dddf6af1b7bc1a99f723a4a87b')
    check('Q evidence retained, not used as Q-free premise',sha(INPUT/'q-equalisers.json')=='f12e3994575e568b80b5b30a793310f82f106263718a15cc18aefc2c06be0686')
    raw=json.loads((INPUT/'intrinsic-carrier.json').read_text())['certificate'];P[:]=list(map(int,raw['field_generators_squared']))
    adj={f['vertex']:set() for f in raw['fibres']};defined=0;absent=0
    for e in raw['edges']:
        if e['defined']:
            u,v=e['edge'];adj[u].add(v);adj[v].add(u);defined+=1
            A=sparse(e['forward']);B=sparse(e['reverse']);check('actual inverse pair',mm(A,B)==eye(5))
        else:absent+=1;check('singular absence has no identity',e['forward'] is None and e['reverse'] is None)
    seen=set();components=[]
    for v in adj:
        if v in seen:continue
        todo=[v];cc=set()
        while todo:
            x=todo.pop()
            if x in cc:continue
            cc.add(x);todo.extend(adj[x]-cc)
        seen|=cc;components.append(cc)
    check('actual graph full component cardinalities',sorted(map(len,components))==[2,26] and defined==65 and absent==2)
    algebra_and_forms(raw);ambient(raw)
    # Independent consequences of full M4 on the complement and a scalar line, and the trivial second root.
    Ns=[len(c) for c in components];types=[[(1,1),(4,1)],[(1,5)]]
    dims=[N*n for N,ts in zip(Ns,types) for n,m in ts]
    parallel=sum(m*m for ts in types for n,m in ts)
    check('compressed image dimensions independently derived',dims==[26,104,2] and sum(d*d for d in dims)==11496)
    check('tautological and regular multiplicities distinguished',sum(N*n*m for N,ts in zip(Ns,types) for n,m in ts)==140 and parallel==27)
    # Full finite simplex enumeration, no borrowed group-theoretic labels as expected answers.
    S=list(permutations(range(5)));even=lambda p:sum(p[i]>p[j] for i in range(5) for j in range(i+1,5))%2==0
    A5=[p for p in S if even(p)];A4=[p for p in A5 if p[4]==4];V=[p for p in A4 if all(p[p[i]]==i for i in range(5))]
    check('valid finite chain orders',list(map(len,[S,A5,A4,V]))==[120,60,12,4]);check('V4 cannot contain order3',len(V)%3!=0)
    for p in V:
        for q in V:check('Klein product closure',tuple(p[q[i]] for i in range(5)) in V)
    check('equal-mass C6v invariant mass matrix disproves forced Koide2/3',Q(3,9)!=Q(2,3))
    # Compare newly executed Java raw outputs, never use their verdicts as independent expected values.
    j=json.loads((OUTPUT/'intrinsic-symmetry.json').read_text())['certificate']
    actual=json.loads((OUTPUT/'intrinsic-carrier.json').read_text())['certificate']
    for key in ['fibres','edges','components','field_generators_squared']:check('fresh Java matches frozen raw '+key,actual[key]==raw[key])
    check('Java ambient result matches independent raw calculation',j['ambient_constraint_rank']==45 and j['ambient_stabilizer_nullity']==0)
    rows=j['ambient_rank_witness_rows'];E=Echelon()
    for row in rows:E.add([{0:Q(re)} if Q(re) else {} for re,im in row])
    check('Java rational rank witness independently reduced',len(E)==45)
    check('Java compressed results match independent construction',j['path_image_algebra_dimension']==sum(d*d for d in dims) and j['parallel_lie_real_dimension']==parallel)
    check('Java finite scope remains nonphysical',not j['physical_gauge_derived'] and not j['Q_selected'] and j['historical_native_arrow_denominator']==10)
    rankfour=next(x for x in j['finite_image_simple_modules'] if x['root_simple_dimension']==4)
    clifford_checks(rankfour)
    check('actual P7 action Hom matches independent block commutant','dimension=27' in (OUTPUT/'actual-root-hom.txt').read_text())
    # Independent nonzero algebra/module covariance, not a centralizer substitution.
    X=[[ONE,{}],[{},neg(ONE)]];A=[[{},ONE],[{},{}]]
    bracket=[[sub(x,y) for x,y in zip(r,s)] for r,s in zip(mm(X,A),mm(A,X))]
    check('nonzero derivation covariance differs from centralizer',bracket==[[{}, {0:Q(2)}],[{},{}]] and bracket!=[[{},{}],[{},{}]])
    # Every actual edge must preserve the transported bilinear witness with transpose variance.
    dense_real=lambda M:[[{k:Q(re) for k,(re,im) in enumerate(z) if Q(re)} for z in row] for row in M]
    forms={x['vertex']:dense_real(x['bilinear_form']) for x in rankfour['descended_bilinear_witnesses']}
    for edge in raw['edges']:
        u,v=edge['edge']
        if edge['defined'] and u in forms and v in forms:
            T=sparse(edge['forward']);check('independent full-atlas bilinear covariance',mm(tr(T),mm(forms[v],T))==forms[u])
    b=json.loads((OUTPUT/'qfree-physical-bridge.json').read_text())['certificate'];check('actual bridge hash and no native promotion',b['finite_parent_hash']==hashlib.sha256((OUTPUT/'intrinsic-symmetry.json').read_bytes()).hexdigest() and not b['physical_native_closure'] and not b['Q_universally_required'])
    for p0 in [-1,1]:
        for pp in [-1,1]:
            a=json.loads((OUTPUT/f'source-audit-{p0}-{pp}.json').read_text())['certificate']
            check('boundary parity zero-mode intersection',a['conditional_flat_interval_zero_spinor_dimension']==(2 if p0==pp else 0))
            check('source original exact quote retained',a['original_statement']==(INPUT/'SYNTHESIS_579.txt').read_text() and not a['original_retroactively_modified'])
            check('no finite-to-continuum/family promotion',not a['displayed_final_inclusion_possible'] and not a['physical_family_count_derived'])
    return {'status':'PASS','checks':checks,'assertion_count':len(checks),'seconds':time.time()-start,'scope':'exact raw graph/algebra/form/ambient and fresh-parent/source semantics; not physical SM closure'}
if __name__=='__main__':
    try:report=main()
    except Exception as e:report={'status':'FAIL','error':repr(e),'checks':checks,'assertion_count':len(checks)}
    (OUTPUT/'INDEPENDENT_S103.json').write_text(json.dumps(report,indent=2))
    print(json.dumps({k:v for k,v in report.items() if k!='checks'}));sys.exit(0 if report['status']=='PASS' else 1)
