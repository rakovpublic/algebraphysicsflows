"""Task173: colour-commuting su(2) on native octonionic modules (exact rational).
Modules: O (8), so(8)/g2 = 7+7 (14, the complement of the derivation algebra in Lambda^2 O), so(8) (28)."""
from fractions import Fraction as Fr
from octo import mul
from foliated import nullspace
def E(i,j,n):
    m=[[Fr(0)]*n for _ in range(n)]; m[i][j]=Fr(1); return m
def mm(A,B): n=len(A); return [[sum(A[i][t]*B[t][j] for t in range(len(B))) for j in range(len(B[0]))] for i in range(n)]
def sub(A,B): return [[a-b for a,b in zip(r,s)] for r,s in zip(A,B)]
def vec(A): return [x for r in A for x in r]
def basis8(i): return [Fr(int(k==i)) for k in range(8)]
# derivations: D linear 8x8 with D(e_i e_j)=D(e_i)e_j+e_i D(e_j)
unk=64; rows=[]
for i in range(8):
    for j in range(8):
        p=mul(basis8(i),basis8(j))
        for k in range(8):
            r=[Fr(0)]*unk
            # (D p)_k
            for l in range(8):
                if p[l]: r[k*8+l]+=p[l]
            # -(D e_i) e_j: sum_l D[l][i] (e_l e_j)_k
            for l in range(8):
                q=mul(basis8(l),basis8(j))[k]
                if q: r[l*8+i]-=q
                q=mul(basis8(i),basis8(l))[k]
                if q: r[l*8+j]-=q
            rows.append(r)
g2=[[[v[a*8+b] for b in range(8)] for a in range(8)] for v in nullspace(rows,unk)]
print("dim g2 =",len(g2))
# su3 = stabiliser of e7
cols=len(g2); eq=[[g2[a][i][7] for a in range(cols)] for i in range(8)]
su3=[]
for x in nullspace(eq,cols):
    m=[[sum(x[a]*g2[a][i][j] for a in range(cols)) for j in range(8)] for i in range(8)]; su3.append(m)
print("dim su3 =",len(su3))
so8=[sub(E(i,j,8),E(j,i,8)) for i in range(8) for j in range(i+1,8)]
def coords(X,B):  # solve X = sum c_b B_b
    n=len(B); rows=[[B[b][i][j] for b in range(n)]+[X[i][j]] for i in range(8) for j in range(8)]
    # least-squares exact: use elimination on augmented system
    from fractions import Fraction
    M=[r[:] for r in rows]; piv=[]; rr=0
    for c in range(n):
        p=next((k for k in range(rr,len(M)) if M[k][c]!=0),None)
        if p is None: continue
        M[rr],M[p]=M[p],M[rr]; pv=M[rr][c]; M[rr]=[v/pv for v in M[rr]]
        for k in range(len(M)):
            if k!=rr and M[k][c]!=0: f=M[k][c]; M[k]=[a-f*b for a,b in zip(M[k],M[rr])]
        piv.append(c); rr+=1
    for k in range(rr,len(M)): assert M[k][n]==0
    sol=[Fr(0)]*n
    for k,c in enumerate(piv): sol[c]=M[k][n]
    return sol
def trform(A,B): return -sum(A[i][j]*B[j][i] for i in range(8) for j in range(8))  # positive on so(8)
# complement of g2 in so(8) w.r.t. trace form
eqc=[[trform(g,s) for s in so8] for g in g2]
comp=[[[sum(x[s]*so8[s][i][j] for s in range(28)) for j in range(8)] for i in range(8)] for x in nullspace(eqc,28)]
print("dim so(8)/g2 complement =",len(comp))
def action(gen,B):  # matrix of ad(gen) on span B
    return [coords(sub(mm(gen,b),mm(b,gen)),B) for b in B]   # columns
def analyse(name,B,acts):
    n=len(B)
    mats=[[[c[i] for c in cols] for i in range(n)] for cols in acts]  # n x n
    # centraliser in gl(n)
    rows=[]
    for A in mats:
        for i in range(n):
            for j in range(n):
                r=[Fr(0)]*(n*n)
                for k in range(n):
                    r[i*n+k]+=A[k][j]; r[k*n+j]-=A[i][k]
                rows.append(r)
    C=[[[v[i*n+j] for j in range(n)] for i in range(n)] for v in nullspace(rows,n*n)]
    # compact part: skew w.r.t. Gram of trace form on B
    G=[[trform(a,b) for b in B] for a in B]
    # X compact iff X^T G + G X = 0 ; X = sum c_k C_k
    eqs=[]
    for i in range(n):
        for j in range(i,n):
            eqs.append([sum(Ck[k][i]*G[k][j]+G[i][k]*Ck[k][j] for k in range(n)) for Ck in C])
    K=[[[sum(x[c]*C[c][i][j] for c in range(len(C))) for j in range(n)] for i in range(n)] for x in nullspace(eqs,len(C))]
    br=[]
    for a in range(len(K)):
        for b in range(a+1,len(K)):
            br.append(vec(sub(mm(K[a],K[b]),mm(K[b],K[a]))))
    der=0
    if br:
        der=len(br[0])-len(nullspace(br,len(br[0]))) if False else None
        # rank of br rows
        M=[r[:] for r in br]; rk=0; ncol=len(M[0])
        for c in range(ncol):
            p=next((k for k in range(rk,len(M)) if M[k][c]!=0),None)
            if p is None: continue
            M[rk],M[p]=M[p],M[rk]; pv=M[rk][c]; M[rk]=[v/pv for v in M[rk]]
            for k in range(len(M)):
                if k!=rk and M[k][c]!=0: f=M[k][c]; M[k]=[a-f*b for a,b in zip(M[k],M[rk])]
            rk+=1
        der=rk
    inv=len(nullspace([r for A in mats for r in A],n))
    print(f"{name}: dim={n}, su3-invariants={inv}, End_su3 dim={len(C)}, compact commutant dim={len(K)}, derived compact dim={der}")
    return C,K
Bc=comp; acts=[action(g,Bc) for g in su3]; analyse("so(8)/g2 (=7+7)",Bc,acts)
acts=[action(g,so8) for g in su3]; analyse("so(8) (=Lambda^2 O)",so8,acts)
