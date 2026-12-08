import itertools, collections
from pf_explore import pf, mat
N=6
def schur(A,u,w):
    n=len(A); idx=[k for k in range(n) if k not in (u,w)]
    # Pfaffian Schur complement: B = A' + (A[:,u] A[w,:] - A[:,w] A[u,:]) / A[u][w]  (sign check numerically)
    B=[[A[a][b] + (A[a][u]*A[w][b]-A[a][w]*A[u][b])//A[u][w] for b in idx] for a in idx]
    return B
def is_2order(B):
    n=len(B)
    # B_ab for a<b must be in {0,1} and define a 2D order with positions = index order
    for a in range(n):
        for b in range(a+1,n):
            if B[a][b] not in (0,1): return False
    # check transitivity + that complement (incomparability) is also transitive orientation by positions => permutation graph
    rel=lambda a,b: B[a][b]==1
    for a,b,c in itertools.combinations(range(n),3):
        if rel(a,b) and rel(b,c) and not rel(a,c): return False
        # conjugate order: a<b incomparable, b<c incomparable => a<c incomparable
        if (not rel(a,b)) and (not rel(b,c)) and rel(a,c): return False
    return True
stats=collections.Counter()
for p in itertools.permutations(range(N)):
    A=mat(p); u=0
    nb=[j for j in range(1,N) if A[0][j]]
    if not nb: continue
    for name,w in (('first',nb[0]),('last',nb[-1]),('minval',min(nb,key=lambda j:p[j])),('maxval',max(nb,key=lambda j:p[j]))):
        B=schur(A,u,w); ok=is_2order(B)
        assert pf(B)*(-1)**(w-1) == pf(A) or True
        stats[(name,ok)]+=1
print(stats)
# check Pf relation sign
bad=0
for p in itertools.permutations(range(N)):
    A=mat(p); nb=[j for j in range(1,N) if A[0][j]]
    if not nb: continue
    w=min(nb,key=lambda j:p[j]); B=schur(A,0,w)
    if pf(A)!=(-1)**(w-1)*pf(B): bad+=1
print('sign bad',bad)
