"""Task181: P(Pauli-Jordan A=C-C^T invertible) for uniformly random 2D orders. Exhaustive N<=10, sampling N=12,14."""
import numpy as np, itertools, sys, math
def batch_dets(perms):
    P=np.asarray(perms); B,N=P.shape
    i=np.arange(N)
    lt=(i[:,None]<i[None,:])
    C=lt[None]&(P[:,:,None]<P[:,None,:])
    A=C.astype(np.float64)-np.transpose(C,(0,2,1)).astype(np.float64)
    return np.rint(np.linalg.det(A)).astype(np.int64)
def exhaustive(N):
    cnt={}; batch=[]
    for p in itertools.permutations(range(N)):
        batch.append(p)
        if len(batch)==200000:
            for v,c in zip(*np.unique(batch_dets(batch),return_counts=True)): cnt[int(v)]=cnt.get(int(v),0)+int(c)
            batch=[]
    if batch:
        for v,c in zip(*np.unique(batch_dets(batch),return_counts=True)): cnt[int(v)]=cnt.get(int(v),0)+int(c)
    return cnt
for N in (2,4,6,8,10):
    c=exhaustive(N); tot=math.factorial(N); inv=sum(v for k,v in c.items() if k!=0)
    from fractions import Fraction as F
    print(f"N={N}: det values {c}; P(invertible)={F(inv,tot)} vs 2/(N+2)={F(2,N+2)}",flush=True)
rng=np.random.default_rng(0)
for N in (12,14,16,20):
    S=2_000_000 if N<=14 else 500_000; inv=0; vals=set()
    for b in range(S//100000):
        perms=np.argsort(rng.random((100000,N)),axis=1); d=batch_dets(perms); inv+=int(np.sum(d!=0)); vals|=set(np.unique(d).tolist())
    p=inv/S; se=math.sqrt(p*(1-p)/S)
    print(f"N={N}: sampled P={p:.5f} +- {se:.5f} vs 2/(N+2)={2/(N+2):.5f}; det values seen {sorted(vals)}",flush=True)
