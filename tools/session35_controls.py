"""Session35 exact independent controls. Java uses the native soldered table and RationalClifford;
this uses Session34's independently constructed Cayley-Dickson table, Fraction elimination,
and a crossed product built from its defining relations. No Java outputs are read.
New form-symbol check uses exterior pairs/Hodge signs, not the Java Omega array.
Analytic, naturality and global selection proofs are in TASK903_PLUS_MATHEMATICAL_RESULTS.md.
"""
from fractions import Fraction as F
from itertools import combinations, product
from functools import lru_cache
from math import gcd
import numpy as np
import session34_controls as c


def span(ms):
    out=[]; rank=0
    for m in ms:
        test=out+[m]; r=c.span_dim(test)
        if r>rank: out=test;rank=r
    return out


@lru_cache(None)
def category():
    I=np.eye(8,dtype=object); al=c.ALPHA
    pv=(I-al)*F(1,2); ph=I-pv
    lv=[c.left(c.OT,i) for i in range(4,8)]
    blades=[]
    for mask in range(16):
        a=I.copy()
        for i in range(4):
            if mask>>i&1:a=a.dot(lv[i])
        blades.append(a)
    even=[x for i,x in enumerate(blades) if i.bit_count()%2==0]
    half=span([pv.dot(lv[i]).dot(lv[j]) for i,j in combinations(range(4),2)])
    env=span([I]+half+[x.dot(y) for x in half for y in half])
    cm=c.commutant(half,8);bc=c.commutant(cm,8)
    j=np.diag([1]+[-1]*7).astype(object)
    return {'full':c.span_dim(blades),'even':c.span_dim(even),'even_center':len(c.commutant_within(even,even)),
            'half':len(half),'envelope':len(env),'envelope_center':len(c.commutant_within(env,env)),
            'commutant':len(cm),'bicommutant':len(bc),'skew_commutant':c.skew_dim(cm),
            'projectors_in_envelope':c.span_dim(env+[pv,ph])==len(env),
            'J_commutes':all((j.dot(x)==x.dot(j)).all() for x in half),
            'J_neither_Clifford_sign':all(not (j.dot(x).dot(j)==x).all() and not (j.dot(x).dot(j)==-x).all() for x in lv),
            'projector_not_product_map':not np.array_equal(pv.dot(np.array(c.omul(c.E8[4],c.E8[4]),dtype=object)),np.array(c.omul(c.E8[4],c.E8[4]),dtype=object)),
            'full_commutant':len(c.commutant(lv,8))}


def form_symbol(eps,xi,normalized=True):
    """(-div,-2P_eps d), rows expressed in the unnormalized SD/ASD basis.
    Hodge signs computed by permutation parity; uses no octonion table or Java Omega array.
    """
    pairs=list(combinations(range(4),2)); reps=[(0,1),(0,2),(0,3)]
    a=np.zeros((4,4),dtype=object); a[0,:]=[-F(x) for x in xi]
    for row,pair in enumerate(reps,1):
        rest=tuple(i for i in range(4) if i not in pair)
        perm=pair+rest;sgn=(-1)**sum(perm[i]>perm[j] for i in range(4) for j in range(i+1,4))
        for (i,j),k in [(pair,1),(rest,eps*sgn)]:
            a[row,j]-=k*F(xi[i]);a[row,i]+=k*F(xi[j])
        if not normalized:a[row,:]=[x/2 for x in a[row,:]]
    return a


@lru_cache(None)
def corners():
    # Own crossed product, block-major A coordinates (not Java's interleaved convention).
    T=c.AT; N=64
    def mul(x,y):
        bx,ax=divmod(x,N);by,ay=divmod(y,N);v=T[ax][ay]
        sign=(-1 if bx and ay%8>=4 else 1)*(1 if v>0 else -1)
        return sign,((bx+by)%2)*N+abs(v)-1
    ix=[a for a in range(N) if a%8<4]
    t=[[0]*32 for _ in range(32)]
    model=True
    for ai,a in enumerate(ix):
        for bi,b in enumerate(ix):
            s,k=mul(a,b);t[ai][bi]=s*(ix.index(k)+1)
            d={}
            for x,y in product((a,a+N),(b,b+N)):
                sg,kk=mul(x,y);d[kk]=d.get(kk,0)+sg
            model &= d=={k:2*s,k+N:2*s}
    def assoc(a,b,d):
        v=t[a][b];w=t[b][d]
        l=t[abs(v)-1][d]*(1 if v>0 else -1)
        r=t[a][abs(w)-1]*(1 if w>0 else -1)
        return l==r
    associative=all(assoc(a,b,d) for a,b,d in product(range(32),repeat=3))
    # P_st=(I+s L_U)(I+t R_U)/4: exact orbit matrices.
    L=np.zeros((128,128),dtype=object);R=L.copy();I=np.eye(128,dtype=object)
    for a in range(128):
        sg,k=mul(64,a);L[k,a]=sg
        sg,k=mul(a,64);R[k,a]=sg
    ps=[(I+s*L).dot(I+t*R)*F(1,4) for s,t in product((1,-1),repeat=2)]
    orth=all((x.dot(y)==(x if i==j else 0*x)).all() for i,x in enumerate(ps) for j,y in enumerate(ps))
    def assoc_full(a,b,d):
        sg,k=mul(a,b);sg2,l=mul(k,d);tg,m=mul(b,d);tg2,o=mul(a,m)
        return (sg*sg2,l)==(tg*tg2,o)
    nuclear=all(assoc_full(*triple) for a,b in product(range(128),repeat=2) for triple in ((64,a,b),(a,64,b),(a,b,64)))
    # H acts freely: square of its imaginary unit is -I, computed on corner model.
    li=c.left(t,ix.index(8))
    return {'dimensions':[c.tr(p) for p in ps],'orthogonal':orth,'model_product':model,'associative':associative,
            'corner_weak_unit_square':(li.dot(li)==-np.eye(32,dtype=object)).all(),'U_noncentral':not (L==R).all(),'U_nuclear_all_slots':nuclear}


def anomalies(plus,minus):
    # Spectrum-only split lepton blocks; universal equations derived in the report.
    x1,x2,a,b=map(F,plus);y1,y2,d,e=map(F,minus)
    return (x1+x2+3*(a+b)-y1-y2-3*(d+e),a+b-d-e,
            x1**3+x2**3+3*(a**3+b**3)-y1**3-y2**3-3*(d**3+e**3))


def anomaly_chart(s,t,m,p,q):
    s,t,m,p,q=map(F,(s,t,m,p,q))
    if not s*m:raise ValueError('Generic chart requires s*m != 0')
    n=-3*t*p*q/(s*m)
    u,v,r,w=(n+m)/2,(n-m)/2,(p+q)/2,(q-p)/2
    return ((s+u)/2,(s-u)/2,(t+r)/2,(t-r)/2),((s+v)/2,(s-v)/2,(t+w)/2,(t-w)/2)


def full_hermitian_residual(s,t,u,v,r,w,A,B,C,D):
    # trace cubes without choosing potentially irrational eigenvalues
    dp=u*u+4*(A*A+B*B);dm=v*v+4*(C*C+D*D)
    return s*(dp-dm)+3*t*(r*r-w*w)


def det3(rows):
    (a,b,c0),(d,e,f),(g,h,i)=rows
    return a*(e*i-f*h)-b*(d*i-f*g)+c0*(d*h-e*g)


def central_kernel_invariants(plus,minus):
    """Integer charges, all sectors weak doublets; Smith determinant divisors.
    Continuous all-zero U1 case returned separately. No guessed finite phase grid.
    """
    charges=list(plus)+list(minus)
    if any(int(x)!=x for x in charges):raise ValueError('Integer lattice required')
    if not any(charges):return {'continuous':True}
    rows=[(3,0,0),(0,2,0)]
    rows += [(tau,1,int(q)) for sec in (plus,minus) for tau,q in zip((0,0,1,2),sec)]
    d1=0;d2=0;d3=0
    for r in rows:
        for x in r:d1=gcd(d1,x)
    for a,b in combinations(rows,2):
        for i,j in combinations(range(3),2):d2=gcd(d2,a[i]*b[j]-a[j]*b[i])
    for rs in combinations(rows,3):d3=gcd(d3,det3(rs))
    return {'continuous':False,'order':abs(d3),'smith':[d1,d2//d1,abs(d3)//d2]}


def fold_index(k,eps=1):
    # M_k=#(2k)CP2 #(k+1)(S1xS3), k>=0. k=0 is S1xS3.
    if k<0 or eps not in (-1,1):raise ValueError('Invalid connected-sum family')
    b0,b1,b2p,b2m=1,k+1,2*k,0
    chi=2*b0-2*b1+b2p+b2m;sigma=b2p-b2m
    return chi,sigma,b1-b0-(b2p if eps==1 else b2m)


if __name__=='__main__':
    print('category',category());print('Dixon corners',corners())
    print('B-L kernel',central_kernel_invariants((-3,3,1,-1),(-3,3,1,-1)))
    print('chiral example',anomalies((7,0,7,0),(9,-2,6,1)),central_kernel_invariants((7,0,7,0),(9,-2,6,1)))
    print('fold indices',[fold_index(k) for k in range(5)])
