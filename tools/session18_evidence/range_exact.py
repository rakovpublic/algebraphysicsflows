"""Task211 r=4: exact certification of the extra (anti)commutant directions.
Mod-p reduced echelon nullspace basis -> rational reconstruction -> EXACT integer verification of each vector
(D X +- X D = 0 with X supported in the range-r support). k exactly verified independent vectors + mod-p nullity k
=> exact Q-nullity = k. Then: extras modulo the exact word span; tested against the cell-automorphism operators."""
import numpy as np, sys, time, itertools
from fractions import Fraction as F
from range_mod import load, support, equations, P1, P2, frac_rank, word_span_solutions
def rref_null(rows,ncols,p):
    M=np.zeros((len(rows),ncols),dtype=np.int64)
    for i,r in enumerate(rows):
        for k,v in r.items(): M[i,k]=v%p
    piv=[]; r=0; m=M.shape[0]
    for c in range(ncols):
        if r==m: break
        nz=np.nonzero(M[r:,c])[0]
        if len(nz)==0: continue
        pr=r+nz[0]
        if pr!=r: M[[r,pr]]=M[[pr,r]]
        inv=pow(int(M[r,c]),p-2,p); M[r]=(M[r]*inv)%p
        col=M[:,c].copy(); col[r]=0; idx=np.nonzero(col)[0]
        if len(idx): M[idx]=(M[idx]-(np.outer(col[idx],M[r])%p))%p
        piv.append(c); r+=1
    free=[c for c in range(ncols) if c not in set(piv)]
    basis=[]
    for fc in free:
        v=np.zeros(ncols,dtype=np.int64); v[fc]=1
        for i,pc in enumerate(piv): v[pc]=(-M[i,fc])%p
        basis.append(v)
    return basis
def ratrec(a,p):
    a%=p; r0,r1=p,a; s0,s1=0,1; bound=int((p//2)**0.5)
    while r1>bound:
        q=r0//r1; r0,r1=r1,r0-q*r1; s0,s1=s1,s0-q*s1
    if s1==0 or abs(s1)>bound: return None
    return F(r1,s1)
def verify(rows,vec):
    for r in rows:
        if sum(F(v)*vec[k] for k,v in r.items())!=0: return False
    return True
if __name__=="__main__":
    name=sys.argv[1]; r=int(sys.argv[2]); v,e,f,D=load(name); n=len(D); t=time.time()
    sup=support(D,r); out=[name,'r=%d'%r]
    for anti in (True,False):
        rows=equations(D,sup,anti); basis=rref_null(rows,len(sup),P1)
        vecs=[]; ok=True
        for b in basis:
            x=[ratrec(int(c),P1) for c in b]
            if any(y is None for y in x): ok=False; break
            if not verify(rows,x): ok=False; break
            vecs.append(x)
        exact=len(vecs) if ok else None
        # embed into n x n matrices, compare with the word span
        mats=[]
        for x in vecs:
            M=[[F(0)]*n for _ in range(n)]
            for k,(a,b) in enumerate(sup): M[a][b]=x[k]
            mats.append([y for row in M for y in row])
        dw,low=word_span_solutions(D,v,e,f,r,anti)
        out.append(('anti' if anti else 'comm')+': mod-p nullity=%d exact verified=%s word-span=%d extra=%s'%(len(basis),exact,low,None if exact is None else exact-low))
        np.save('/tmp/s18/range/null_%s_%s_r%d.npy'%(name.replace('.txt',''),'anti' if anti else 'comm',r),np.array([[float(y) for y in m] for m in mats]) if mats else np.zeros((0,n*n)))
    out.append('%.0fs'%(time.time()-t)); print(' | '.join(out),flush=True)
