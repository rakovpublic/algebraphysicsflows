"""Task170 independent exact check: tr D_U^4 = tr D^4 + 4||d_U^2||^2 = tr D^4 + 8 sum_f mu_f (dim rho - Re chi_rho(hol_f))
on arbitrary simplicial complexes (any dim), non-abelian U(N) links in Gaussian rationals (Cayley transform), native lowest-vertex base convention."""
from fractions import Fraction as Fr
from itertools import combinations
import random
class G:  # Gaussian rational
    __slots__=('r','i')
    def __init__(s,r,i=0): s.r=Fr(r); s.i=Fr(i)
    def __add__(s,o): return G(s.r+o.r,s.i+o.i)
    def __sub__(s,o): return G(s.r-o.r,s.i-o.i)
    def __mul__(s,o): return G(s.r*o.r-s.i*o.i,s.r*o.i+s.i*o.r)
    def __neg__(s): return G(-s.r,-s.i)
    def conj(s): return G(s.r,-s.i)
    def inv(s): n=s.r*s.r+s.i*s.i; return G(s.r/n,-s.i/n)
    def n2(s): return s.r*s.r+s.i*s.i
Z=G(0);O=G(1)
def mmul(A,B):
    n,k,m=len(A),len(B),len(B[0]); return [[sum((A[i][t]*B[t][j] for t in range(k)),G(0)) for j in range(m)] for i in range(n)]
def madj(A): return [[A[j][i].conj() for j in range(len(A))] for i in range(len(A[0]))]
def minv(A):
    n=len(A); M=[row[:]+[O if i==j else Z for j in range(n)] for i,row in enumerate(A)]
    for c in range(n):
        p=next(i for i in range(c,n) if M[i][c].n2()!=0); M[c],M[p]=M[p],M[c]; iv=M[c][c].inv(); M[c]=[x*iv for x in M[c]]
        for i in range(n):
            if i!=c and M[i][c].n2()!=0: f=M[i][c]; M[i]=[x-f*y for x,y in zip(M[i],M[c])]
    return [r[n:] for r in M]
def cayley(N,rng):
    A=[[Z]*N for _ in range(N)]
    for i in range(N):
        A[i][i]=G(0,Fr(rng.randint(-3,3),rng.randint(1,3)))
        for j in range(i+1,N):
            z=G(Fr(rng.randint(-3,3),rng.randint(1,3)),Fr(rng.randint(-3,3),rng.randint(1,3))); A[i][j]=z; A[j][i]=-z.conj()
    I=[[O if i==j else Z for j in range(N)] for i in range(N)]
    P=[[I[i][j]-A[i][j] for j in range(N)] for i in range(N)]; Q=[[I[i][j]+A[i][j] for j in range(N)] for i in range(N)]
    return mmul(P,minv(Q))
def kron(A,B):
    return [[A[i][j]*B[k][l] for j in range(len(A)) for l in range(len(B))] for i in range(len(A)) for k in range(len(B))]
def faces_of(tops):
    S=set()
    for t in tops:
        t=tuple(sorted(t))
        for k in range(1,len(t)+1):
            for c in combinations(t,k): S.add(c)
    return sorted(S,key=lambda x:(len(x),x))
def run(tops,N,rep='fund',seed=0):
    rng=random.Random(seed); cells=faces_of(tops); ix={c:i for i,c in enumerate(cells)}
    edges=[c for c in cells if len(c)==2]
    U={}
    for e in edges:
        u=cayley(N,rng); U[e]=kron(u,u) if rep=='tensor' else u
    R=len(next(iter(U.values()))) if U else N
    I=[[O if i==j else Z for j in range(R)] for i in range(R)]
    def T(x,y):   # transport from base y to base x (x<=y)
        return I if x==y else U[(x,y)]
    n=len(cells)*R
    d=[[Z]*n for _ in range(n)]
    for tau in cells:
        if len(tau)<2: continue
        for i,v in enumerate(tau):
            s=tau[:i]+tau[i+1:]; tr=T(tau[0],s[0]); sg=1 if i%2==0 else -1
            for a in range(R):
                for b in range(R):
                    if tr[a][b].n2()!=0: d[ix[tau]*R+a][ix[s]*R+b]=d[ix[tau]*R+a][ix[s]*R+b]+(tr[a][b] if sg>0 else -tr[a][b])
    def tr4(dm):
        D=[[dm[i][j]+dm[j][i].conj() for j in range(n)] for i in range(n)]
        D2=mmul(D,D); return sum((D2[i][j].n2() for i in range(n) for j in range(n)),Fr(0)), D
    dd=mmul(d,d); dd2=sum((x.n2() for r in dd for x in r),Fr(0))
    t4,_=tr4(d)
    d0=[[Z]*n for _ in range(n)]
    for tau in cells:
        if len(tau)<2: continue
        for i,v in enumerate(tau):
            s=tau[:i]+tau[i+1:]
            for a in range(R): d0[ix[tau]*R+a][ix[s]*R+a]=G(1 if i%2==0 else -1)
    t40,_=tr4(d0)
    cellset=set(cells); plaq=Fr(0); mus={}
    for f in [c for c in cells if len(c)==3]:
        x,y,z=f
        mu=sum(1 for s in cells if s[0]==z and tuple(sorted(set(s)|set(f))) in cellset)
        H=mmul(mmul(U[(x,y)],U[(y,z)]),madj(U[(x,z)])); reTr=sum((H[k][k].r for k in range(R)),Fr(0))
        plaq+=mu*(R-reTr); mus[f]=mu
    return dict(cells=len(cells),R=R,tr4=t4,tr40=t40,fourdd=4*dd2,law1=(t4==t40+4*dd2),law2=(t4==t40+8*plaq),mu_values=sorted(set(mus.values())),plaq=plaq)
if __name__=='__main__':
    import sys
    tests={
     'S3=bd Delta4':[c for c in combinations(range(5),4)],
     'torus7':[(0,1,3),(1,2,4),(2,0,5),(0,3,4)][:0]+[(i%7,(i+1)%7,(i+3)%7) for i in range(7)]+[(i%7,(i+2)%7,(i+3)%7) for i in range(7)],
     'random3complex':None,
     'cone-3ball':[(0,1,2,3),(0,1,2,4),(0,2,3,4),(1,2,3,5)],
    }
    rng=random.Random(5); pool=list(combinations(range(7),4)); tests['random3complex']=rng.sample(pool,6)
    for name,tops in tests.items():
        for N,rep in ((1,'fund'),(2,'fund'),(2,'tensor')):
            if rep=='tensor' and name!='cone-3ball': continue
            r=run(tops,N,rep,seed=hash(name)%1000)
            print(name,f"U({N}) {rep}",{k:(str(v) if isinstance(v,Fr) else v) for k,v in r.items()},flush=True)
