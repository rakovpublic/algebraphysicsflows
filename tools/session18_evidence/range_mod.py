"""Task211: range-r commutant/anticommutant of the native Kaehler-Dirac D on periodic strips.
Upper bound: nullity over GF(p) (>= nullity over Q, since rank_p <= rank_Q for integer matrices), two primes.
Lower bound: exact (Fraction) solutions inside the word span W_r = span{w, eps w : w word of length<=r in d, d^T}
plus (if supplied) automorphism operators. Equality certifies the exact Q-dimension."""
import numpy as np, sys, time
from fractions import Fraction as F
from collections import deque
P1,P2=2147483629,2147483587
def load(name):
    L=open(name).read().split('\n'); v,e,f=map(int,L[0].split())
    D=np.array([[int(x) for x in l.split()] for l in L[1:] if l.strip()],dtype=np.int64)
    return v,e,f,D
def support(D,r):
    n=len(D); adj=[np.nonzero(D[i])[0] for i in range(n)]; sup=[]
    for s in range(n):
        dist={s:0}; q=deque([s])
        while q:
            x=q.popleft()
            if dist[x]>=r: continue
            for z in adj[x]:
                if z not in dist: dist[z]=dist[x]+1; q.append(z)
        sup+= [(s,j) for j in sorted(dist)]
    return sup
def equations(D,sup,anti):
    n=len(D); ix={p:k for k,p in enumerate(sup)}; sgn=1 if anti else -1
    rows=[]
    for a in range(n):
        for b in range(n):
            row={}
            for c in np.nonzero(D[:,b])[0]:
                k=ix.get((a,c))
                if k is not None: row[k]=row.get(k,0)+int(D[c,b])
            for c in np.nonzero(D[a])[0]:
                k=ix.get((c,b))
                if k is not None: row[k]=row.get(k,0)+sgn*int(D[a,c])
            row={k:v for k,v in row.items() if v}
            if row: rows.append(row)
    return rows
def rank_mod(rows,ncols,p):
    M=np.zeros((len(rows),ncols),dtype=np.int64)
    for i,r in enumerate(rows):
        for k,v in r.items(): M[i,k]=v%p
    r=0; m=M.shape[0]
    for c in range(ncols):
        nz=np.nonzero(M[r:,c])[0]
        if len(nz)==0: continue
        piv=r+nz[0]
        if piv!=r: M[[r,piv]]=M[[piv,r]]
        inv=pow(int(M[r,c]),p-2,p); M[r]=(M[r]*inv)%p
        col=M[:,c].copy(); col[r]=0; idx=np.nonzero(col)[0]
        if len(idx): M[idx]=(M[idx]-np.outer(col[idx],M[r])%p)%p
        r+=1
        if r==m: break
    return r
def frac_rank(vecs):
    M=[[F(x) for x in v] for v in vecs]; r=0; ncols=len(M[0]) if M else 0
    for c in range(ncols):
        p=next((i for i in range(r,len(M)) if M[i][c]!=0),None)
        if p is None: continue
        M[r],M[p]=M[p],M[r]
        for i in range(r+1,len(M)):
            if M[i][c]!=0:
                f=M[i][c]/M[r][c]; M[i]=[x-f*y for x,y in zip(M[i],M[r])]
        r+=1
    return r
def word_span_solutions(D,v,e,f,r,anti):
    n=len(D); deg=[0]*v+[1]*e+[2]*f
    d=np.zeros_like(D)
    for i in range(n):
        for j in range(n):
            if deg[i]==deg[j]+1: d[i,j]=D[i,j]
    eps=np.diag([1 if x%2==0 else -1 for x in deg])
    words=[np.eye(n,dtype=object)]; layer=[np.eye(n,dtype=object)]
    do=d.astype(object); dto=d.T.astype(object)
    for L in range(r):
        nxt=[]
        for w in layer: nxt+= [do.dot(w), dto.dot(w)]
        words+=nxt; layer=nxt
    gens=[]
    for w in words: gens+=[w, eps.astype(object).dot(w)]
    # independent generators (exact) then solve sum c_k g_k (anti)commuting with D
    flat=[list(g.flatten()) for g in gens]
    # basis of span
    basis=[]; 
    for g,fl in zip(gens,flat):
        if frac_rank([b[1] for b in basis]+[fl])>len(basis): basis.append((g,fl))
    Do=D.astype(object); sg=1 if anti else -1
    cons=[list((g.dot(Do)+sg*Do.dot(g)).flatten()) for g,_ in basis]
    # solutions dimension = #basis - rank of constraint map
    return len(basis), len(basis)-frac_rank(cons)
if __name__=="__main__":
    name=sys.argv[1]; rs=[int(x) for x in sys.argv[2].split(',')]
    v,e,f,D=load(name)
    for r in rs:
        t=time.time(); sup=support(D,r)
        out=[name,'r=%d'%r,'n=%d'%len(D),'support=%d'%len(sup)]
        for anti in (True,False):
            rows=equations(D,sup,anti)
            nul=[len(sup)-rank_mod(rows,len(sup),p) for p in (P1,P2)]
            dw,low=word_span_solutions(D,v,e,f,r,anti)
            out.append(('anti' if anti else 'comm')+': nullity_mod_p=%s word-span solutions(exact)=%d dimW=%d certified=%s'%(nul,low,dw,nul[0]==nul[1]==low))
        out.append('%.0fs'%(time.time()-t)); print(' | '.join(out),flush=True)
