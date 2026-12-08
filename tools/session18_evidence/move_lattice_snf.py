"""Task209 (type level, P2): Smith normal form of the generated foliated move matrix (explicit vertex-set generator).
All invariant factors = 1  <=>  the integer span of the moves equals (rational row space) intersect Z^types, i.e. every integral
type-vector change compatible with the invariants is reachable by integer combinations of moves (a NECESSARY condition for
ergodicity, not ergodicity of configurations)."""
import sys; sys.path.insert(0,'..'); sys.path.insert(0,'.')
from test_task161_plus_independent import typed_moves, types, dimt
def snf_factors(M):
    A=[r[:] for r in M]; m=len(A); n=len(A[0]); out=[]; t=0
    while t<min(m,n):
        nz=[(abs(A[i][j]),i,j) for i in range(t,m) for j in range(t,n) if A[i][j]!=0]
        if not nz: break
        _,i,j=min(nz); A[t],A[i]=A[i],A[t]
        for r in A: r[t],r[j]=r[j],r[t]
        while True:
            done=True
            for i in range(t+1,m):
                q=A[i][t]//A[t][t]
                if q: A[i]=[a-q*b for a,b in zip(A[i],A[t])]
                if A[i][t]!=0: done=False
            for j in range(t+1,n):
                q=A[t][j]//A[t][t]
                if q:
                    for r in A: r[j]-=q*r[t]
                if A[t][j]!=0: done=False
            if done:
                bad=[(i,j) for i in range(t+1,m) for j in range(t+1,n) if A[i][j]%A[t][t]!=0]
                if not bad: break
                i,j=bad[0]; A[t]=[a+b for a,b in zip(A[t],A[i])]; continue
            nz=[(abs(A[i][j]),i,j) for i in range(t,m) for j in range(t,n) if A[i][j]!=0 and (i==t or j==t)]
            _,i,j=min(nz); A[t],A[i]=A[i],A[t]
            for r in A: r[t],r[j]=r[j],r[t]
        out.append(abs(A[t][t])); t+=1
    return out
for d in range(2,10):
    T=types(d); rows=[[(-1)**dimt(t)*mv.get(t,0) for t in T] for mv in typed_moves(d)]
    f=snf_factors(rows); print('d=%d rank=%d invariant factors !=1: %s'%(d,len(f),[x for x in f if x!=1]),flush=True)
