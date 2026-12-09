import numpy as np, itertools, math

def gammas():
    s1=np.array([[0,1],[1,0]],dtype=complex); s2=np.array([[0,-1j],[1j,0]],dtype=complex); s3=np.array([[1,0],[0,-1]],dtype=complex)
    I=np.eye(2,dtype=complex)
    g1=np.kron(s1,I); g2=np.kron(s2,I)
    return g1,g2

def build(L, Ux, Uy):
    # Ux[y][x], Uy[y][x] phases (complex); periodic
    N=L*L
    Tx=np.zeros((N,N),dtype=complex); Ty=np.zeros((N,N),dtype=complex)
    for y in range(L):
        for x in range(L):
            i=y*L+x
            Tx[y*L+((x+1)%L),i]=Ux[y][x]
            Ty[((y+1)%L)*L+x,i]=Uy[y][x]
    g1,g2=gammas(); I4=np.eye(4,dtype=complex)
    # X = -1 + sum_mu (a_mu + i s_mu gamma_mu), a=1-(T+T*)/2, s=(T-T*)/2i
    def as_(T):
        a=np.eye(N,dtype=complex)-(T+T.conj().T)/2
        s=(T-T.conj().T)/(2j)
        return a,s
    a1,s1=as_(Tx); a2,s2=as_(Ty)
    X=-np.eye(4*N,dtype=complex)+np.kron(a1,I4)+np.kron(s1,1j*g1)+np.kron(a2,I4)+np.kron(s2,1j*g2)
    return X

def ratio(L,Ux,Uy):
    X=build(L,Ux,Uy); H2=X.conj().T@X
    mn=np.linalg.eigvalsh(H2).min()
    eps=0.0
    for y in range(L):
        for x in range(L):
            for U in (Ux[y][x],Uy[y][x]): eps=max(eps,abs(1-U))
    return 1-mn, eps, mn

rng=np.random.default_rng(7)
best=(0,None)
# random links on 2x2 and 3x3
for L in (2,3,4):
    for t in range(3000):
        Ux=[[np.exp(1j*rng.uniform(0,2*np.pi)) for x in range(L)] for y in range(L)]
        Uy=[[np.exp(1j*rng.uniform(0,2*np.pi)) for x in range(L)] for y in range(L)]
        gap,eps,mn=ratio(L,Ux,Uy)
        if eps>1e-9 and gap/eps>best[0]:
            best=(gap/eps,(L,t,gap,eps,mn))
print("best (1-min H^2)/eps over random U(1) links:",best)
# flux family: Ux=1, Uy=e^{i phi x}, L=4
L=4
for phi in np.linspace(0.1,np.pi,12):
    Ux=[[1+0j]*L for _ in range(L)]; Uy=[[np.exp(1j*phi*x) for x in range(L)] for y in range(L)]
    gap,eps,mn=ratio(L,Ux,Uy)
    print("phi %.3f eps %.4f gap %.6f ratio %.4f"%(phi,eps,gap,gap/eps if eps else 0))
