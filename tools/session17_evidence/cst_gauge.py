"""Task182/185 and CDT->CST: exact/float evidence.
(a) Pf(A (x) S) = Pf(A)^m (-1)^{(N/2) m_-} |det S|^{N/2} for symmetric S (exact, Fractions, random 2-orders).
(b) SO(2)-gauged Pauli-Jordan A_U (real 2N x 2N skew): sign of Pf over random links (float, P1) - is the Z2 index gauge-field dependent?
(c) CDT->CST: transitive closure of the upward timelike edges of strips gives a poset; its Pauli-Jordan Pfaffian (exact)."""
import itertools, random, math
from fractions import Fraction as Fr
import numpy as np
def pf(A):
    A=[[Fr(x) for x in r] for r in A]; n=len(A); res=Fr(1)
    if n%2: return Fr(0)
    for k in range(0,n-1,2):
        p=max(range(k+1,n),key=lambda i: abs(A[k][i]))
        if A[k][p]==0: return Fr(0)
        if p!=k+1:
            A[k+1],A[p]=A[p],A[k+1]
            for r in A: r[k+1],r[p]=r[p],r[k+1]
            res=-res
        piv=A[k][k+1]; res*=piv
        for i in range(k+2,n):
            for j in range(k+2,n):
                A[i][j]+= (A[i][k]*A[k+1][j]-A[i][k+1]*A[k][j])/piv
    return res
def two_order(N,rng):
    p=list(range(N)); rng.shuffle(p)
    return [[(1 if (i<j and p[i]<p[j]) else -1 if (j<i and p[j]<p[i]) else 0) for j in range(N)] for i in range(N)]
rng=random.Random(5); ok=0
for _ in range(120):
    N=rng.choice([4,6]); A=two_order(N,rng); m=rng.choice([1,2,3])
    S=[[Fr(0)]*m for _ in range(m)]
    for i in range(m):
        for j in range(i,m): S[i][j]=S[j][i]=Fr(rng.randint(-3,3),rng.randint(1,2))
    S=[[S[i][j]+(4 if i==j else 0)*rng.choice([1,-1]) for j in range(m)] for i in range(m)]
    K=[[A[i//m][j//m]*S[i%m][j%m] for j in range(N*m)] for i in range(N*m)]
    detS=np.linalg.det(np.array(S,float)); mminus=int(sum(1 for x in np.linalg.eigvalsh(np.array(S,float)) if x<0))
    lhs=pf(K); rhs=pf(A)**m*(-1)**((N//2)*mminus)*Fr(abs(round(detS*8**m)),8**m)**(N//2)
    # exact: |det S| as a Fraction via Bareiss-free Fraction elimination
    M=[r[:] for r in S]; dS=Fr(1)
    for c in range(m):
        p=next((i for i in range(c,m) if M[i][c]!=0),None)
        if p is None: dS=Fr(0); break
        if p!=c: M[c],M[p]=M[p],M[c]; dS=-dS
        dS*=M[c][c]
        for i in range(c+1,m):
            f=M[i][c]/M[c][c]; M[i]=[a-f*b for a,b in zip(M[i],M[c])]
    good = lhs==(-1)**((N//2)*(m*(m-1)//2))*pf(A)**m*(-1)**((N//2)*mminus)*abs(dS)**(N//2)  # kron (i,a) ordering: shuffle sign
    if not good: print("mismatch",N,m,S,lhs,pf(A),dS,mminus)
    ok+=good
print("(a) Pf(A(x)S) law checked exactly (kron ordering, shuffle sign (-1)^{(N/2) m(m-1)/2}) on",ok,"/ 120 random cases")
# (b) SO(2) links on relations
nr=np.random.default_rng(3); stats={}
for N in (4,6,8):
    for t in range(200):
        p=list(range(N)); random.Random(t).shuffle(p)
        A=np.zeros((2*N,2*N))
        for i in range(N):
            for j in range(i+1,N):
                if p[i]<p[j]:
                    th=nr.uniform(0,2*np.pi); R=np.array([[np.cos(th),-np.sin(th)],[np.sin(th),np.cos(th)]])
                    A[2*i:2*i+2,2*j:2*j+2]=R; A[2*j:2*j+2,2*i:2*i+2]=-R.T
        P=float(pf([[round(x*10**6) for x in r] for r in A.tolist()]))/10**(6*N)
        A0=np.array(two_order_from:=[[0]]) if False else None
        key=(N,'neg' if P<-1e-9 else 'zero' if abs(P)<1e-9 else 'pos'); stats[key]=stats.get(key,0)+1
print("(b) sign of Pf(A_U) with random SO(2) links on random 2-orders:",sorted(stats.items()))
# (c) CDT strips -> induced causal set
def strip(L,periodic=True):
    lay=[];nx=0
    for s in L: lay.append(list(range(nx,nx+s))); nx+=s
    up=set()
    for t in range(len(L)-1):
        b,u=lay[t],lay[t+1]; m,n=len(b),len(u); i=j=0
        while i<m or j<n:
            if j==n or (i<m and (i+1)*n<=(j+1)*m): up.add((b[i%m],u[j%n])); up.add((b[(i+1)%m],u[j%n])); i+=1
            else: up.add((b[i%m],u[j%n])); up.add((b[i%m],u[(j+1)%n])); j+=1
    rel=set(up); ch=True
    while ch:
        ch=False
        for (a,b) in list(rel):
            for (c,d) in list(rel):
                if b==c and (a,d) not in rel: rel.add((a,d)); ch=True
    A=[[1 if (i,j) in rel else -1 if (j,i) in rel else 0 for j in range(nx)] for i in range(nx)]
    return nx,len(rel),pf(A)
for L in ([3,3,3],[3,4,3],[3,5,4],[2,3,2],[4,4],[3,3,3,3]):
    print("(c) CDT strip",L,"-> causal set: N, #relations, Pf(Pauli-Jordan) =",strip(L))
