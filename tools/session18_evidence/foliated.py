"""Task166/167: typed CDT foliated move laws in general d (exact, Fractions)."""
from fractions import Fraction as F
from itertools import product
from math import comb
import sys

def types(d):
    T=[('s',k) for k in range(1,d+1)]            # spatial faces with k vertices (dim k-1), k<=d (slice dim d-1)
    T+=[('m',i,j) for i in range(1,d+1) for j in range(1,d+1) if i+j<=d+1]
    return T
def dim(t): return t[1]-1 if t[0]=='s' else t[1]+t[2]-1
def norm(lo,hi):
    if hi==0: return ('s',lo)
    if lo==0: return ('s',hi)
    return ('m',lo,hi)
def sub_counts(lo,hi,proper=True):
    for p in range(lo+1):
        for q in range(hi+1):
            if proper and (p,q)==(lo,hi): continue
            yield p,q,comb(lo,p)*comb(hi,q)
def timelike_moves(d):
    out=[]
    n=d+2
    for a in range(2,n-1):
        b=n-a
        for alo in range(1,a):
            for blo in range(1,b):
                A=(alo,a-alo);B=(blo,b-blo)
                delta={}
                for p,q,c in sub_counts(*A):
                    t=norm(p+B[0],q+B[1]); delta[t]=delta.get(t,0)-c
                for p,q,c in sub_counts(*B):
                    t=norm(A[0]+p,A[1]+q); delta[t]=delta.get(t,0)+c
                out.append((('TL',a,b,A,B),delta))
    return out
def cone_moves(d):
    out=[]; n=d+1
    for a in range(1,n):
        b=n-a; delta={}
        for sgn,(X,Y) in ((-1,(a,b)),(1,(b,a))):   # before: interior alpha U B (alpha<A); after: A U beta
            for p in range(X):                      # proper subsets of X-set
                c=comb(X,p); k=p+Y
                for t in (('s',k),('m',k,1),('m',1,k)):
                    delta[t]=delta.get(t,0)+sgn*c
        out.append((('CONE',2*a,2*b),delta))
    return out
def nullspace(rows,ncols):
    M=[[F(x) for x in r] for r in rows]; piv=[];r=0
    for c in range(ncols):
        p=next((i for i in range(r,len(M)) if M[i][c]!=0),None)
        if p is None: continue
        M[r],M[p]=M[p],M[r]; pv=M[r][c]; M[r]=[x/pv for x in M[r]]
        for i in range(len(M)):
            if i!=r and M[i][c]!=0:
                f=M[i][c]; M[i]=[x-f*y for x,y in zip(M[i],M[r])]
        piv.append(c); r+=1
        if r==len(M): break
    free=[c for c in range(ncols) if c not in piv]; basis=[]
    for fc in free:
        v=[F(0)]*ncols; v[fc]=F(1)
        for i,pc in enumerate(piv): v[pc]=-M[i][fc]
        basis.append(v)
    return basis
def analyse(d,verbose=True):
    T=types(d); idx={t:i for i,t in enumerate(T)}
    moves=cone_moves(d)+timelike_moves(d)
    sg=[(-1)**dim(t) for t in T]
    rows=[[sg[idx[t]]*mv.get(t,0) for t in T] for _,mv in moves]
    for _,mv in moves:
        for t in mv: assert t in idx,(t,d)
    inv=nullspace(rows,len(T))
    # untyped Pachner invariance: fibre depends only on dimension: m_t=w[dim t]
    rows_u=[]
    for r in rows:
        rr=[F(0)]*(d+1)
        for t,x in zip(T,r): rr[dim(t)]+=x
        rows_u.append(rr)
    inv_u=nullspace(rows_u,d+1)
    # product index coefficients: Ind/T = sum_k c_k f_k(K), f_k = #slice faces with k vertices
    coeff=[]
    for v in inv:
        c=[F(0)]*(d+2)
        for t,i in idx.items():
            if t[0]=='s': c[t[1]]+=sg[i]*v[i]
            else:
                k=t[1]+t[2]; c[k]+=sg[i]*v[i]
                c[k-1]+=sg[i]*v[i]
        coeff.append(c[1:d+1])
    return T,moves,inv,inv_u,coeff
if __name__=='__main__':
    for d in range(2,8):
        T,moves,inv,inv_u,coeff=analyse(d)
        print(f"d={d}: types={len(T)} moves={len(moves)} typed-invariant dim={len(inv)}, untyped(Pachner-by-dim restricted to CDT moves) dim={len(inv_u)}")
        for c in coeff: print('   Ind/T coeffs on f_1..f_d:',[str(x) for x in c])
