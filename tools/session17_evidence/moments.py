"""Task171: gauge-invariant content of tr D_U^{2k}, k=2..5, on native 2D strips with generic U(1) links (Laurent polynomials in link variables).
Strip built independently (periodic cylinder, monotone periodic lattice path as in fromPeriodicLayers)."""
from collections import defaultdict
from fractions import Fraction as Fr
import sys, itertools
def periodic_strip(L):
    times=[];lay=[];nx=0
    for t,s in enumerate(L): lay.append(list(range(nx,nx+s))); times+= [t]*s; nx+=s
    tris=[]
    for t in range(len(L)-1):
        b,u=lay[t],lay[t+1]; m,n=len(b),len(u); i=j=0
        while i<m or j<n:
            adv = j==n or (i<m and (i+1)*n<=(j+1)*m)
            if adv: tris.append((b[i%m],b[(i+1)%m],u[j%n])); i+=1
            else: tris.append((b[i%m],u[(j+1)%n],u[j%n])); j+=1
    return times,[tuple(sorted(x)) for x in tris]
def build(L):
    times,tris=periodic_strip(L); V=len(times)
    E=sorted({(a,b) for t in tris for a,b in itertools.combinations(t,2)})
    cells=[(v,) for v in range(V)]+E+tris; ix={c:i for i,c in enumerate(cells)}
    eix={e:k for k,e in enumerate(E)}
    # d_U entries as monomials: dict row->{col: {expvec(tuple sparse): coeff}}
    d=defaultdict(dict)
    def mono(e,s): return {((eix[e],1),):s} if e is not None else {():s}
    for tau in cells[V:]:
        for i in range(len(tau)):
            s=tau[:i]+tau[i+1:]; sg=1 if i%2==0 else -1
            e=None if tau[0]==s[0] else (tau[0],s[0])
            d[ix[tau]][ix[s]]=mono(e,sg)
    return cells,E,tris,d
def pmul(p,q):
    r=defaultdict(int)
    for a,x in p.items():
        for b,y in q.items():
            m=defaultdict(int)
            for k,v in a: m[k]+=v
            for k,v in b: m[k]+=v
            key=tuple(sorted((k,v) for k,v in m.items() if v))
            r[key]+=x*y
    return {k:v for k,v in r.items() if v}
def padd(p,q):
    r=defaultdict(int,p)
    for k,v in q.items(): r[k]+=v
    return {k:v for k,v in r.items() if v}
def pconj(p): return {tuple((k,-v) for k,v in a):x for a,x in p.items()}
def matD(d,n):
    D=defaultdict(dict)
    for i,row in d.items():
        for j,p in row.items():
            D[i][j]=padd(D[i].get(j,{}),p); D[j][i]=padd(D[j].get(i,{}),pconj(p))
    return D
def mm(A,B,n):
    C=defaultdict(dict)
    for i,row in A.items():
        acc=defaultdict(dict)
        for k,p in row.items():
            for j,q in B.get(k,{}).items():
                acc[j]=padd(acc[j],pmul(p,q))
        for j,p in acc.items():
            if p: C[i][j]=p
    return C
def trace(A):
    t={}
    for i,row in A.items():
        if i in row: t=padd(t,row[i])
    return t
if __name__=='__main__':
    L=[int(x) for x in sys.argv[1].split(',')]; K=int(sys.argv[2])
    cells,E,tris,d=build(L); n=len(cells)
    eix={e:k for k,e in enumerate(E)}
    D=matD(d,n); P=D; out={}
    D2=mm(D,D,n); P=D2
    for k in range(2,K+1):
        P=mm(P,D2,n); t=trace(P)
        # classify monomials by face-decomposition of the cycle: boundary of faces
        # face boundary vector in native holonomy orientation hol_f = U_xy U_yz conj(U_xz)
        fb=[{eix[(x,y)]:1,eix[(y,z)]:1,eix[(x,z)]:-1} for (x,y,z) in tris]
        const=t.get((),0); classes=defaultdict(int)
        import numpy as np
        A=np.zeros((len(E),len(tris)))
        for j,f in enumerate(fb):
            for e,v in f.items(): A[e,j]=v
        for mon,c in t.items():
            if mon==():continue
            b=np.zeros(len(E))
            for e,v in mon: b[e]=v
            x,res,rk,_=np.linalg.lstsq(A,b,rcond=None)
            xr=np.round(x).astype(int)
            if np.abs(A@xr-b).max()>1e-9: classes[('NONCONTRACTIBLE/homology', )]+=c; continue
            nz=sorted(abs(v) for v in xr if v)
            classes[(len(nz),tuple(nz))]+=c
        print(f"strip {L} tr D_U^{2*k}: constant={const}; gauge-dependent monomial classes (#faces, |winding multiset|) -> summed coefficient:")
        for key in sorted(classes,key=str): print("    ",key,classes[key])
        sys.stdout.flush()
