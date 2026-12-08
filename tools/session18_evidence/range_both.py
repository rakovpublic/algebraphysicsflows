"""Task211: dimension of range-r operators X with D X = X D = 0 (simultaneously commuting and anticommuting: zero-mode operators),
exactly certified (mod-p nullity upper bound + rational reconstruction with exact verification)."""
import sys, numpy as np
from range_mod import load, support, equations, P1, frac_rank
from range_exact import rref_null, ratrec, verify
name=sys.argv[1]; r=int(sys.argv[2]); v,e,f,D=load(name); sup=support(D,r)
rows=equations(D,sup,True)+equations(D,sup,False); basis=rref_null(rows,len(sup),P1)
ok=all(verify(rows,[ratrec(int(c),P1) for c in b]) for b in basis)
k=len(D)-frac_rank([list(map(int,row)) for row in D])
print(name,'r=%d'%r,'dim{X: DX=XD=0, range r}=%d exact=%s'%(len(basis),ok),'dim ker D=%d'%k,flush=True)
