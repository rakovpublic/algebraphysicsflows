#!/usr/bin/env python3
"""Block H only. Independent exact changed-equation/entry/semantic verifier.
No production imports, no historical cohorts, no numerical sampling acceptance.
"""
import json,sys,hashlib,math
from pathlib import Path
from fractions import Fraction as F
COUNTS={'equations':0,'entries':0,'semantic':0,'arithmetic':0}
def check(b,scope='equations',label=''):
    COUNTS[scope]+=1
    if not b: raise AssertionError(label)
Z=(F(0),F(0)); O=(F(1),F(0)); I=(F(0),F(1))
def add(a,b): return (a[0]+b[0],a[1]+b[1])
def neg(a): return (-a[0],-a[1])
def sub(a,b): return add(a,neg(b))
def mul(a,b): return (a[0]*b[0]-a[1]*b[1],a[0]*b[1]+a[1]*b[0])
def conj(a): return (a[0],-a[1])
def cm(a): return [[(F(z[0]),F(z[1])) for z in row] for row in a]
def zero(r,c): return [[Z for _ in range(c)] for _ in range(r)]
def eye(n): return [[O if i==j else Z for j in range(n)] for i in range(n)]
def trans(a): return list(map(list,zip(*a)))
def bar(a): return [[conj(z) for z in row] for row in a]
def plus(a,b): return [[add(x,y) for x,y in zip(ar,br)] for ar,br in zip(a,b)]
def scale(a,z): return [[mul(x,z) for x in row] for row in a]
def prod(a,b):
    out=zero(len(a),len(b[0]))
    for i,row in enumerate(a):
        for k,x in enumerate(row):
            if x!=Z:
                for j,y in enumerate(b[k]):
                    if y!=Z: out[i][j]=add(out[i][j],mul(x,y))
    return out
def comm(a,b): return plus(prod(a,b),scale(prod(b,a),(-1,0)))
def realflat(a): return [x[0] for row in a for x in row]+[x[1] for row in a for x in row]
def rref(a):
    a=[list(map(F,row)) for row in a];r=0;piv=[]
    for c in range(len(a[0])):
        p=next((i for i in range(r,len(a)) if a[i][c]),None)
        if p is None: continue
        a[r],a[p]=a[p],a[r];v=a[r][c]
        a[r]=[x/v for x in a[r]]
        for i in range(len(a)):
            if i!=r and a[i][c]:
                v=a[i][c];a[i]=[x-v*y for x,y in zip(a[i],a[r])]
        piv.append(c);r+=1
        if r==len(a):break
    return a,piv
def rank(a): return len(rref(a)[1])
def det_int(a):
    a=[[int(x) for x in row] for row in a];sign=1;prev=1;n=len(a)
    for k in range(n-1):
        p=next((i for i in range(k,n) if a[i][k]),None)
        if p is None:return 0
        if p!=k:a[k],a[p]=a[p],a[k];sign=-sign
        pivot=a[k][k]
        for i in range(k+1,n):
            for j in range(k+1,n):
                val=a[i][j]*pivot-a[i][k]*a[k][j]
                check(val%prev==0,'arithmetic','Bareiss exact division')
                a[i][j]=val//prev
            a[i][k]=0
        prev=pivot
    return sign*a[-1][-1] if n else 1
def ah(n):
    out=[]
    for i in range(n):
        a=zero(n,n);a[i][i]=I;out.append(a)
    for i in range(n):
        for j in range(i+1,n):
            a=zero(n,n);a[i][j]=O;a[j][i]=(-1,0);out.append(a)
            a=zero(n,n);a[i][j]=I;a[j][i]=I;out.append(a)
    return out
def laws(ys,M):
    cols=[]
    for f,n in enumerate((3,3,6,6,1)):
        for x in ah(n):
            xs=[zero(k,k) for k in (3,3,6,6)];h=0
            if f<4:xs[f]=x
            else:h=1
            col=[]
            for t,Y in enumerate(ys):
                B=zero(3,6)
                for i in range(3):
                    for j in range(3):B[i][(t%2)*3+j]=Y[i][j]
                d=plus(prod(trans(xs[0 if t<2 else 1]),B),prod(B,xs[2 if t<2 else 3]))
                col+=realflat(plus(d,scale(B,(0,h if t%2==0 else -h))))
            if M is not None:
                B=zero(6,6)
                for i in range(3):
                    for j in range(3):B[i][j]=M[i][j]
                col+=realflat(plus(prod(trans(xs[3]),B),prod(B,xs[3])))
            cols.append(col)
    return trans(cols)
def verify_law(e,expected):
    ys=[cm(y) for y in e['Y']];M=None if e['M'] is None else cm(e['M']);A=laws(ys,M);B=[[F(x) for x in row] for row in e['equations']]
    for row,other in zip(A,B):
        for a,b in zip(row,other):check(a==b,'entries','law realification')
    check(len(A)==len(B) and len(A[0])==91,label='91 real variables')
    check(rank(A)==expected,label='independent exact rank')
    rows=e['minor_rows'];cols=e['minor_columns'];check(len(rows)==len(cols)==expected,label='minor size')
    square=[[A[i][j] for j in cols] for i in rows]
    if square:
        check(all(x.denominator==1 for row in square for x in row),label='integer witness minor')
        check(F(det_int(square))==F(e['determinant'])!=0,label='exact integer determinant certificate')
    for k in e['kernel']:
        v=list(map(F,k))
        check(all(sum(a*b for a,b in zip(row,v))==0 for row in A),label='full kernel vector')
    check(len(e['kernel'])==91-expected,label='kernel basis dimension')
    return A

def invert_qi(a):
    # Independent rational realification solves the inverse column equations.
    n=len(a);R=[]
    for row in a:R.append([z[0] for z in row]+[-z[1] for z in row])
    for row in a:R.append([z[1] for z in row]+[z[0] for z in row])
    inv=zero(n,n)
    for j in range(n):
        aug=[row+[F(i==j)] for i,row in enumerate(R)];rr,p=rref(aug);check(len(p)==2*n,label='invertible heavy matrix')
        for i in range(n):inv[i][j]=(rr[i][-1],rr[n+i][-1])
    return inv

def orbit_equations(ys,M,kappa,sector,scalar):
    factors=6 if sector=='TYPE_I' else 5;cols=[]
    for f in range(factors+int(scalar)):
        for b in ah(3 if f<factors else 1):
            x=[zero(3,3) for _ in range(6)];h=0
            if f<factors:x[f]=b
            else:h=1
            col=[]
            for t,Y in enumerate(ys):
                if t==2 and sector!='TYPE_I':continue
                left=(0,0,3,3)[t];right=(1,2,5,4)[t]
                col+=realflat(plus(plus(prod(trans(x[left]),Y),prod(Y,x[right])),scale(Y,(0,h if t%2==0 else -h))))
            if sector!='CHARGED_ONLY':
                B=M if sector=='TYPE_I' else kappa;X=x[5 if sector=='TYPE_I' else 3]
                col+=realflat(plus(prod(trans(X),B),prod(B,X)))
            cols.append(col)
    return trans(cols)

def sparse(a): return {(i,j):z for i,row in enumerate(a) for j,z in enumerate(row) if z!=Z}
def spadd(a,b):
    c=dict(a)
    for ij,z in b.items():
        c[ij]=add(c.get(ij,Z),z)
        if c[ij]==Z:del c[ij]
    return c
def spmul(a,b):
    c={};byrow={}
    for (i,j),z in b.items():byrow.setdefault(i,[]).append((j,z))
    for (i,k),z in a.items():
        for j,w in byrow.get(k,[]):c[i,j]=add(c.get((i,j),Z),mul(z,w))
    return {ij:z for ij,z in c.items() if z!=Z}
def spcomm(a,b):return spadd(spmul(a,b),{ij:neg(z) for ij,z in spmul(b,a).items()})
def spadj(a):return {(j,i):conj(z) for (i,j),z in a.items()}
def sj(a):return {((i+16)%32,(j+16)%32):conj(z) for (i,j),z in a.items()}
def opcoords(a):
    off=(0,0,6,6);right=(8,11,14,15);out=[];reconstructed={}
    for t in range(4):
        for direction in range(2):
            for w in range(2):
                ij=(off[t]+w,right[t]) if direction==0 else (right[t],off[t]+w)
                z=a.get(ij,Z);out+=list(z)
                if z!=Z:
                    for c in range(3 if t<2 else 1):
                        ij=(off[t]+2*c+w,right[t]+c) if direction==0 else (right[t]+c,off[t]+2*c+w)
                        reconstructed[ij]=z
    check(a==reconstructed,label='factor support, no hidden fields')
    return out

def mqadd(a,b):
    c=dict(a)
    for r,z in b.items():
        c[r]=c.get(r,F(0))+z
        if not c[r]:del c[r]
    return c
def mqmul(a,b):
    c={}
    for r,z in a.items():
        for s,w in b.items():
            g=math.gcd(r,s);t=r*s//(g*g);c[t]=c.get(t,F(0))+z*w*g
    return {r:z for r,z in c.items() if z}
def mqmat(a):return [[{1:F(z)} if F(z) else {} for z in row] for row in a]
def mqprod(a,b):
    c=[[{} for _ in b[0]] for _ in a]
    for i,row in enumerate(a):
        for k,z in enumerate(row):
            for j,w in enumerate(b[k]):c[i][j]=mqadd(c[i][j],mqmul(z,w))
    return c

def main():
    path=Path(sys.argv[1]);data=json.loads(path.read_text());root=Path(__file__).resolve().parents[2]
    for key,r in [('dirac',88),('active',89),('rank1',89),('rank2',89),('rank3',89),('enhanced',72),('zero',0)]:verify_law(data[key],r)
    W=[[F(x) for x in row] for row in data['weights']];check(W==[[1,0,0],[-1,0,-1],[-1,0,1],[0,1,0],[0,-1,1],[0,-1,-1],[0,0,1]],label='derived phase weights')
    dims=(6,3,3,2,1,1);check(all(sum(dims[b]*W[b][j] for b in range(6))==0 for j in range(3)),label='gravity')
    for i in range(3):
        for j in range(3):
            for k in range(3):
                x=sum(dims[b]*W[b][i]*W[b][j]*W[b][k] for b in range(6));expected=-6 if sorted((i,j,k))==[0,2,2] else -2 if sorted((i,j,k))==[1,2,2] else 0
                check(x==expected,label='all cubic polarizations')
    prim=data['primitive'];check(prim==[1,-4,2,-3,6,0,3],label='primitive anomaly-free line');check(math.gcd(*prim)==1,label='integral primitive period')
    kernels=[];cd=(1,2,2,0,0,0);wd=(1,0,2,1,2,0)
    for c in range(3):
        for w in range(2):
            for z in range(6):
                if all((F(cd[b]*c,3)+F(wd[b]*w,2)+F(prim[b]*z,6)).denominator==1 for b in range(6)) and (F(w,2)+F(prim[6]*z,6)).denominator==1:kernels.append((c,w,z))
    check(len(kernels)==data['kernel_order']==6,label='global common kernel');check(data['witten_doublets']==3*(3+1)==12,label='Witten doublets');check('NOT_COMPUTED' in data['global_scope'],'semantic','do not promote quotient torsion')
    ys=[cm(y) for y in data['active']['Y']];M=cm(data['active']['M']);kap=prod(ys[2],prod(invert_qi(M),trans(ys[2])));check(kap==cm(data['kappa']),label='Schur complement')
    for e in data['orbits']+[data['orbit_with_scalar']]:
        A=orbit_equations(ys,M,kap,e['sector'],e['scalar_phase']);exported=[[F(x) for x in row] for row in e['equations']]
        check(A==exported,label='independent flavour chart equations');rk=rank(A);check(e['group']-rk==e['stabilizer'],label='flavour stabilizer');check(e['coefficients']-rk==e['quotient'],label='quotient dimension');check(e['group']!=91,'semantic','ambient/chart distinction')
    pi=[sparse(cm(x)) for x in data['pi']];D=sparse(cm(data['D']));Gamma=sparse(cm(data['Gamma']));metric=sparse(cm(data['metric']));check(all(i==j and z[1]==0 and z[0]>0 for (i,j),z in metric.items()),label='exported positive diagonal Gram sample');metric_inverse={(i,j):(1/z[0],F(0)) for (i,j),z in metric.items()}
    def adjoint(a):return spmul(metric_inverse,spmul(spadj(a),metric))
    right=[sj(adjoint(a)) for a in pi];check(sj(D)==D,label='JD=DJ');check(adjoint(D)==D,label='actual-metric self-adjoint D')
    for a in pi:
        check(not spcomm(a,Gamma),label='grading')
        for b in right:check(not spcomm(a,b),label='order zero')
    raw=[]
    for a in pi:
        c=spcomm(D,a)
        for b in right:check(not spcomm(c,b),label='first order')
        for b in pi:
            x=spmul(b,c)
            if x:raw.append(x)
    coords=[opcoords(a) for a in raw];rr,piv=rref(trans(coords));check(len(piv)==data['operator_omega_dimension']==8,label='Omega dimension')
    herm=[]
    for p in piv:
        a=spadd(raw[p],adjoint(raw[p]));herm.append(a)
    hcoords=[opcoords(a) for a in herm];check(rank(trans(hcoords))==data['operator_physical_dimension']==4,label='Hermitian J-real one doublet')
    for x in data['physical']:
        a=sparse(cm(x));check(sj(a)==a,label='physical J-reality');check(adjoint(a)==a,label='physical Hermitian')
    S=[[F(x) for x in row] for row in data['simple']];aug=[row+[F(i==j) for j in range(8)] for i,row in enumerate(trans(S))];inv=rref(aug)[0];inv=[row[8:] for row in inv];roots=data['roots'];depth=[max(sum(inv[i][j]*r[j] for j in range(8)) for r in roots) for i in range(8)]
    check(depth==[F(e[1]) for e in data['deletions']],label='all highest-root node depths');check(depth[5]==4,label='not contact')
    adjacency=[[j for j in range(8) if i!=j and sum(S[i][k]*S[j][k] for k in range(8))<0] for i in range(8)]
    def component_type(comp,deleted):
        neighbours={i:[j for j in adjacency[i] if j in comp] for i in comp};forks=[i for i in comp if len(neighbours[i])==3]
        if not forks:return 'A'+str(len(comp))
        check(len(forks)==1,label='finite Dynkin fork');f=forks[0];arms=[]
        for a in neighbours[f]:
            n=1;prev=f;cur=a
            while len(neighbours[cur])==2:
                nxt=next(j for j in neighbours[cur] if j!=prev);prev,cur=cur,nxt;n+=1
            arms.append(n)
        return ('D' if sorted(arms)[:2]==[1,1] else 'E')+str(len(comp))
    matches=[]
    for deleted in range(8):
        todo=set(range(8))-{deleted};types=[]
        while todo:
            stack=[todo.pop()];comp=[]
            while stack:
                i=stack.pop();comp.append(i)
                for j in adjacency[i]:
                    if j in todo:todo.remove(j);stack.append(j)
            types.append(component_type(comp,deleted))
        check(sorted(types)==sorted(data['deletions'][deleted][2]),label='intrinsic deleted-node Levi')
        if 'D5' in types:matches.append(deleted+1)
    check(matches==[6],label='bounded intrinsic admission')
    eligible=0
    for e in data['geometry']:
        terms=e['regge'];T=[[{int(r):F(z) for r,z in terms[4*i+j].items()} for j in range(4)] for i in range(4)]
        Gs=mqmat(e['source_gram']);Gt=mqmat(e['target_gram']);Es=mqmat(e['source_wick']);Et=mqmat(e['target_wick']);check(mqprod(trans(T),mqprod(Gt,T))==Gs,label='actual Regge isometry')
        wick=mqprod(trans(T),mqprod(Et,T))==Es;u=mqprod(T,mqmat([[z] for z in e['source_normal']]));n=mqmat([[z] for z in e['target_normal']]);normal=all(mqmul(u[i][0],n[j][0])==mqmul(u[j][0],n[i][0]) for i in range(4) for j in range(4));check(normal==wick==e['normal']==e['wick'],label='Wick iff normal line');eligible+=normal
    check(eligible==data['geometry_eligible'],label='no surrogate comparison count')
    concrete=(root/'groupimp/src/main/java/algebra/concrete/ConcreteMathematics.java').read_text();owner=(root/'groupimp/src/main/java/algebra/concrete/EquivariantLocalCarrierDescentAlgebra.java').read_text();registrar=(root/'groupimp/src/main/java/algebra/concrete/CCDRSession107Operations.java').read_text()
    check(concrete.count('CCDRSession106Operations.register(')==1,'semantic','S106 exactly once');check(owner.count('CCDRSession105Operations.register(')==1,'semantic','S105 constructor once');check(concrete.count('CCDRSession107Operations.register(')==1,'semantic','S107 once');check(concrete.index('exceptionalLieRepresentation=new')<concrete.index('CCDRSession106Operations.register(')<concrete.index('CCDRSession107Operations.register('),'semantic','registration order');check(registrar.count('o.unary(')==data['registrar_nodes']==8,'semantic','normal registrations');check(not data['T3'] and not data['AD150_joint'],'semantic','scope')
    receipt={'status':'PASS','counts':COUNTS,'input_sha256':hashlib.sha256(path.read_bytes()).hexdigest(),'scope':'changed finite equations/entries/semantics only; actual-object and public-flow acceptance is Java','geometry_eligible':eligible}
    Path(sys.argv[2]).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps(receipt))
if __name__=='__main__':
    try:main()
    except Exception as exc:
        receipt={'status':'FAILED','counts':COUNTS,'exception':repr(exc)}
        if len(sys.argv)>2:Path(sys.argv[2]).write_text(json.dumps(receipt,indent=2)+'\n')
        print(json.dumps(receipt));raise
