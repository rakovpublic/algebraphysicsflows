from foliated import *
from math import comb
def pachner_deltas(n):  # closed n-manifold slice (n=d-1): f_k(#k-vertex faces) delta of (a, n+2-a) move
    out=[]
    for a in range(1,n+2):
        b=n+2-a; v=[0]*(n+2)
        for p in range(a): v[p+b]-=comb(a,p)
        for p in range(b): v[a+p]+=comb(b,p)
        out.append(v[1:n+2])
    return out
for d in range(2,10):
    T,moves,inv,inv_u,coeff=analyse(d)
    n=d-1
    bd=[comb(d+1,k) for k in range(1,d+1)]       # f-vector of boundary of d-simplex (S^{d-1})
    chiS=1+(-1)**(d-1)
    ok=all(sum(c[k]*pd[k] for k in range(d))==0 for c in coeff for pd in pachner_deltas(n))
    vals=[sum(c[k]*bd[k] for k in range(d)) for c in coeff]
    rank=len(T)-len(inv)
    print(f"d={d} types={len(T)} rank={rank} floor(d^2/4)={d*d//4} inv={len(inv)} Pachner-annihilated={ok} chi(S)={chiS} Ind/T on dDelta:",[str(x) for x in vals])
    if d%2==1:
        # express c(m) = Ind/T / chi as functional of m: solve on basis -> list types with coefficients
        # functional phi(m)=sum_t sg_t m_t * w_t with w = product counts per unit chi
        T_,idx=T,{t:i for i,t in enumerate(T)}
        w=[]
        for t in T:
            if t[0]=='s': w.append(F(bd[t[1]-1]))
            else:
                k=t[1]+t[2]; w.append(F(bd[k-1] if k<=d else 0)+F(bd[k-2]))
        sg=[(-1)**dim(t) for t in T]
        # reduce functional modulo row space of moves: find representative with minimal support via checking inv basis
        print('   per-type weight (sign*count on dDelta)/chi:',{str(t):str(s*x/chiS) for t,s,x in zip(T,sg,w) if x})
