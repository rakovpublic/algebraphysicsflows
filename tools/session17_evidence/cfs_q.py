"""Task183: sign of the mirror gap Q=S(mu-mubar) for the CFS Lagrangian (spin dim n=1, f=2 and n=2, f=4); float survey (P1)."""
import numpy as np, sys
rng=np.random.default_rng(0)
def lag(x,y,n):
    lam=np.linalg.eigvals(x@y); a=np.abs(lam)
    return np.sum(a**2)-np.sum(a)**2/(2*n)
def point(f,n):
    # Hermitian f x f of rank <= 2n with n positive, n negative eigenvalues
    Z=rng.normal(size=(f,2*n))+1j*rng.normal(size=(f,2*n)); s=np.diag([1]*n+[-1]*n)
    return Z@s@Z.conj().T
def Q(xs,ws,n):
    xb=[x.conj() for x in xs]; q=0
    for i,(x,wi) in enumerate(zip(xs,ws)):
        for j,(y,wj) in enumerate(zip(xs,ws)):
            q+=wi*wj*(lag(x,y,n)-lag(x,xb[j],n)-lag(xb[i],y,n)+lag(xb[i],xb[j],n))
    return q
for f,n in ((2,1),(3,1),(4,2)):
    neg=0; tot=400; mn=1e9
    for t in range(tot):
        k=rng.integers(2,6); xs=[point(f,n) for _ in range(k)]; ws=rng.random(k); ws/=ws.sum()
        q=Q(xs,ws,n); mn=min(mn,q); neg+= q< -1e-9
    print(f"f={f}, n={n}: fraction of random measures with Q<0: {neg}/{tot}; min Q={mn:.4g}",flush=True)
