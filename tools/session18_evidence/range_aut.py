"""Task211: automorphism-enlarged exact lower bound. Signed cell permutations P with P D P^T = D (induced by vertex-graph
automorphisms) are global symmetries; span{w, eps w, P w, eps P w} restricted to the range-r support gives an exact lower bound
that includes automorphism-induced directions. If it equals the certified nullity, every extra direction is automorphism-induced."""
import numpy as np, sys, itertools
from fractions import Fraction as F
from range_mod import load, support, frac_rank
def automorphisms(D,v,e,f):
    n=len(D); adj=[[j for j in range(v) if any(D[k][i]!=0 and D[k][j]!=0 for k in range(v,v+e))] for i in range(v)]
    edges={}; 
    for k in range(v,v+e): vs=tuple(sorted(i for i in range(v) if D[k][i]!=0)); edges[vs]=k
    faces={}
    for k in range(v+e,n):
        es=[j for j in range(v,v+e) if D[k][j]!=0]; vs=tuple(sorted(set(i for j in es for i in range(v) if D[j][i]!=0))); faces[vs]=k
    auts=[]
    def bt(m,used):
        if len(m)==v:
            P=np.zeros((n,n),dtype=np.int64)
            for i in range(v): P[m[i],i]=1
            for vs,k in edges.items():
                t=tuple(sorted(m[i] for i in vs)); 
                if t not in edges: return
                P[edges[t],k]=1
            for vs,k in faces.items():
                t=tuple(sorted(m[i] for i in vs))
                if t not in faces: return
                P[faces[t],k]=1
            # fix signs: edges then faces so that P D P^T = D on the coboundary blocks
            for k in list(range(v,v+e))+list(range(v+e,n)):
                tk=int(np.nonzero(P[:,k])[0][0]); src=[i for i in range(n) if D[k][i]!=0 and (i<v if k<v+e else v<=i<v+e)]
                i=src[0]; ti=int(np.nonzero(P[:,i])[0][0]); s=int(D[tk][ti])*int(P[ti,i])*int(D[k][i])
                P[tk,k]=s
            if np.array_equal(P.dot(D).dot(P.T),D): auts.append(P)
            return
        i=len(m)
        for j in range(v):
            if j in used: continue
            if len(adj[i])!=len(adj[j]): continue
            if all((m[a] in adj[j])==(a in adj[i]) for a in range(i)):
                bt(m+[j],used|{j})
    bt([],frozenset()); return auts
if __name__=="__main__":
    name=sys.argv[1]; r=int(sys.argv[2]); v,e,f,D=load(name); n=len(D)
    auts=automorphisms(D,v,e,f); print(name,'automorphisms',len(auts),flush=True)
    deg=[0]*v+[1]*e+[2]*f; d=np.zeros_like(D)
    for i in range(n):
        for j in range(n):
            if deg[i]==deg[j]+1: d[i,j]=D[i,j]
    eps=np.diag([1 if x%2==0 else -1 for x in deg]).astype(object)
    words=[np.eye(n,dtype=object)]; layer=[np.eye(n,dtype=object)]; do=d.astype(object); dto=d.T.astype(object)
    for L in range(r):
        nxt=[]; 
        for w in layer: nxt+=[do.dot(w),dto.dot(w)]
        words+=nxt; layer=nxt
    sup=set(support(D,r)); outside=[(a,b) for a in range(n) for b in range(n) if (a,b) not in sup]
    for anti in (True,False):
        gens=[]
        for P in auts:
            Po=P.astype(object)
            for w in words: gens+=[Po.dot(w),eps.dot(Po).dot(w)]
        basis=[]
        for g in gens:
            fl=list(g.flatten())
            if frac_rank([b[1] for b in basis]+[fl])>len(basis): basis.append((g,fl))
        Do=D.astype(object); sg=1 if anti else -1
        cons=[list((g.dot(Do)+sg*Do.dot(g)).flatten())+[g[a][b] for a,b in outside] for g,_ in basis]
        print(name,'r=%d'%r,'anti' if anti else 'comm','dim span=%d'%len(basis),'exact solutions in aut-enlarged span with range-r support=%d'%(len(basis)-frac_rank(cons)),flush=True)
