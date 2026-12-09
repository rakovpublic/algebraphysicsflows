import numpy as np
# 16-dim module: indices as in Java (L: 0..7, R: 8..15)
N=16
sec=[1,1,0,0,0,0,0,0, 4,5,2,3,2,3,2,3]  # chiralSector per index
def rep_colour_gen(kind,i,j):
    # 8x8 colour action: left octonion? We don't need exact; use su(3) fundamental on Q (indices 2..7) and anti on u,d (10..15)
    R=np.zeros((N,N),dtype=complex)
    if kind=='Q':
        # Q indices 2..7: colour k=1..3, weak al=0,1 -> index 2k+al? idx=2..7, k=idx//2, al=idx%2
        idxs=[2,3,4,5,6,7]
    elif kind=='u': idxs=[10,12,14]
    elif kind=='d': idxs=[11,13,15]
    else: return R
    # use fundamental 3x3 E_ij on colour, identity on weak
    for a in range(3):
        for b in range(3):
            if a==i and b==j:
                for al in range(2 if kind=='Q' else 1):
                    if kind=='Q':
                        R[idxs[2*a+al] if False else 2+2*a+al, 2+2*b+al]=1
                    else:
                        pass
    return R
# simpler: build su3 fundamental on Q (weak doublet), anti-fundamental on u,d
def E(n,i,j):
    M=np.zeros((n,n),dtype=complex); M[i,j]=1; return M
def su3_on_Q(M):
    R=np.zeros((N,N),dtype=complex)
    for a in range(3):
        for b in range(3):
            for al in range(2):
                R[2+2*a+al,2+2*b+al]=M[a,b]
    return R
def su3_on_u(M):
    R=np.zeros((N,N),dtype=complex)
    for a in range(3):
        for b in range(3):
            R[10+2*a,10+2*b]=np.conj(M[b,a])
    return R
def su3_on_d(M):
    R=np.zeros((N,N),dtype=complex)
    for a in range(3):
        for b in range(3):
            R[11+2*a,11+2*b]=np.conj(M[b,a])
    return R
def weak_on_Q(W):
    R=np.zeros((N,N),dtype=complex)
    for a in range(3):
        for al in range(2):
            for be in range(2):
                R[2+2*a+al,2+2*a+be]=W[al,be]
    return R
def weak_on_L(W):
    R=np.zeros((N,N),dtype=complex)
    for al in range(2):
        for be in range(2):
            R[al,be]=W[al,be]
    return R
y=[0,0,1/6,1/6,1/6,1/6,1/6,1/6, 0,-1, 2/3,2/3,2/3,-1/3,-1/3,-1/3]
# wait indices: Q=2..7 (6), L=0,1, u=10,12,14, d=11,13,15, nu=8, e=9
y=[0,0]+[1/6]*6+[0]+[-1]+[2/3,0,2/3,0,2/3,0]  # wrong: d indices have -1/3, interleaved
y=np.zeros(N)
for i in range(N):
    s=sec[i]
    y[i]={0:1/6,1:-1/2,2:2/3,3:-1/3,4:0,5:-1}[s]
def hyp():
    return np.diag(y)
def gens():
    G=[]
    for i in range(3):
        for j in range(3):
            G.append(su3_on_Q(E(3,i,j))); G.append(1j*su3_on_Q(E(3,i,j)))
            G.append(su3_on_u(E(3,i,j))); G.append(1j*su3_on_u(E(3,i,j)))
            G.append(su3_on_d(E(3,i,j))); G.append(1j*su3_on_d(E(3,i,j)))
    pa=[np.array([[0,1],[1,0]]),np.array([[0,-1j],[1j,0]]),np.array([[1,0],[0,-1]])]
    for W in pa:
        G.append(weak_on_Q(W)); G.append(weak_on_L(W))
        G.append(1j*weak_on_Q(W)); G.append(1j*weak_on_L(W))
    G.append(hyp()); G.append(1j*hyp())
    return G
G=gens()
def nullity_complex(eqs,nu):
    rows=[]
    for A in eqs:
        Ar=np.vstack([np.hstack([A.real,-A.imag]),np.hstack([A.imag,A.real])])
        rows.append(Ar)
    A=np.vstack(rows)
    u,s,vh=np.linalg.svd(A)
    return (2*nu-int((s>1e-8).sum()))//2
# commutant
eqs=[np.kron(np.eye(N),g)-np.kron(g.T,np.eye(N)) for g in G]
print("commutant dim",nullity_complex(eqs,N*N))
# invariant forms g^T B = B g^dag
eqs=[np.kron(np.eye(N),g.T)-np.kron(np.conj(g),np.eye(N)) for g in G]
print("invariant bilinear dim",nullity_complex(eqs,N*N))
# per-sector invariant forms
for s in range(6):
    idx=[i for i in range(N) if sec[i]==s]
    if not idx: continue
    d=len(idx)
    eqs=[]
    for g in G:
        gs=g[np.ix_(idx,idx)]
        eqs.append(np.kron(np.eye(d),gs.T)-np.kron(np.conj(gs),np.eye(d)))
    print("sector",s,"dim",d,"inv forms",nullity_complex(eqs,d*d))
# diagonal order zero failure
cnt=0
for a in G:
    for b in G:
        if np.abs(a@b.T-b.T@a).max()>1e-9: cnt+=1
print("failing pairs",cnt,"of",len(G)**2)
