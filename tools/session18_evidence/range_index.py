"""Task211: index functional of range-r anticommuting operators. For X with XD=-DX, X preserves ker D and
I(X)=tr(X|ker D). Computes I on the exact solution space and on its word-span part (exact Fractions)."""
import sys, numpy as np
from fractions import Fraction as F
from range_mod import load, support, equations, P1, frac_rank
from range_exact import rref_null, ratrec
def nullspace(M):
    M=[[F(x) for x in r] for r in M]; m=len(M); n=len(M[0]); piv=[]; r=0
    for c in range(n):
        p=next((i for i in range(r,m) if M[i][c]!=0),None)
        if p is None: continue
        M[r],M[p]=M[p],M[r]; pv=M[r][c]; M[r]=[x/pv for x in M[r]]
        for i in range(m):
            if i!=r and M[i][c]!=0: f=M[i][c]; M[i]=[a-f*b for a,b in zip(M[i],M[r])]
        piv.append(c); r+=1
    out=[]
    for fc in [c for c in range(n) if c not in piv]:
        v=[F(0)]*n; v[fc]=F(1)
        for i,pc in enumerate(piv): v[pc]=-M[i][fc]
        out.append(v)
    return out
name=sys.argv[1]; r=int(sys.argv[2]); v,e,f,D=load(name); n=len(D); sup=support(D,r)
K=nullspace(D.tolist()); k=len(K)
# dual functionals: solve K^T K
G=[[sum(a*b for a,b in zip(K[i],K[j])) for j in range(k)] for i in range(k)]
def restrict(X):  # matrix of X on ker D in basis K: coefficients c with X K_j = sum c_ij K_i
    out=[]
    for j in range(k):
        y=[sum(X[a][b]*K[j][b] for b in range(n)) for a in range(n)]
        rhs=[sum(K[i][a]*y[a] for a in range(n)) for i in range(k)]
        # solve G c = rhs (k<=4)
        import copy; A=[G[i][:]+[rhs[i]] for i in range(k)]
        for c in range(k):
            p=next(i for i in range(c,k) if A[i][c]!=0); A[c],A[p]=A[p],A[c]
            for i in range(k):
                if i!=c and A[i][c]!=0: f2=A[i][c]/A[c][c]; A[i]=[a-f2*b for a,b in zip(A[i],A[c])]
        out.append([A[i][k]/A[i][i] for i in range(k)])
    return out
rows=equations(D,sup,True); basis=rref_null(rows,len(sup),P1); traces=[]
for b in basis:
    x=[ratrec(int(c),P1) for c in b]; X=[[F(0)]*n for _ in range(n)]
    for kk,(a,bb) in enumerate(sup): X[a][bb]=x[kk]
    R=restrict(X); traces.append(sum(R[i][i] for i in range(k)))
deg=[0]*v+[1]*e+[2]*f; eps=[[F(1 if deg[i]%2==0 else -1) if i==j else F(0) for j in range(n)] for i in range(n)]
R=restrict(eps)
print(name,'r=%d'%r,'dim ker D=%d'%k,'tr(eps|ker)=%s'%sum(R[i][i] for i in range(k)),'trace functional on anticommutant: nonzero on %d of %d basis vectors; values=%s'%(sum(1 for t in traces if t!=0),len(traces),sorted(set(str(t) for t in traces))),flush=True)
