import itertools
from functools import lru_cache
def pf(A):
    n=len(A)
    if n==0: return 1
    # expansion along first row
    s=0
    for j in range(1,n):
        if A[0][j]:
            idx=[k for k in range(1,n) if k!=j]
            sub=[[A[a][b] for b in idx] for a in idx]
            s+=(-1)**(j-1)*A[0][j]*pf(sub)
    return s
def mat(p):
    N=len(p); return [[ (1 if (i<j and p[i]<p[j]) else (-1 if (j<i and p[j]<p[i]) else 0)) for j in range(N)] for i in range(N)]
if __name__=="__main__":
   for N in (2,4,6):
      inv=[p for p in itertools.permutations(range(N)) if pf(mat(p))!=0]
      vals=set(pf(mat(p)) for p in itertools.permutations(range(N)))
      print(N,len(inv),vals)
      if N==4: print(inv)
