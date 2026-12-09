import numpy as np

def gammas():
    s1=np.array([[0,1],[1,0]],dtype=complex); s2=np.array([[0,-1j],[1j,0]],dtype=complex)
    I=np.eye(2,dtype=complex)
    return np.kron(s1,I),np.kron(s2,I)

def build(L, Ux, Uy):
    N=L*L
    Tx=np.zeros((N,N),dtype=complex); Ty=np.zeros((N,N),dtype=complex)
    for y in range(L):
        for x in range(L):
            i=y*L+x
            Tx[y*L+((x+1)%L),i]=Ux[y][x]
            Ty[((y+1)%L)*L+x,i]=Uy[y][x]
    g1,g2=gammas(); I4=np.eye(4,dtype=complex)
    def as_(T):
        a=np.eye(N,dtype=complex)-(T+T.conj().T)/2
        s=(T-T.conj().T)/(2j)
        return a,s
    a1,s1=as_(Tx); a2,s2=as_(Ty)
    A=np.kron(a1,I4)+np.kron(s1,1j*g1)+np.kron(a2,I4)+np.kron(s2,1j*g2)
    X=-np.eye(4*N,dtype=complex)+A
    return X

def spec(L,Ux,Uy):
    X=build(L,Ux,Uy); H2=X.conj().T@X
    return np.linalg.eigvalsh(H2)

def plaquettes(L,Ux,Uy):
    out=[]
    for y in range(L):
        for x in range(L):
            p=Ux[y][x]*Uy[y][(x+1)%L]*np.conj(Ux[(y+1)%L][x])*np.conj(Uy[y][x])
            out.append(p)
    return out

L=4
print("phi   eps_p     gap       ratio")
for phi in [0.02,0.05,0.1,0.2,0.4,0.6,0.8,1.0,1.5,2.0,2.5,3.0,np.pi]:
    Ux=[[1+0j]*L for _ in range(L)]
    for y in range(L): Ux[y][L-1]=np.exp(-1j*phi*L*y)
    Uy=[[np.exp(1j*phi*x) for x in range(L)] for y in range(L)]
    ev=spec(L,Ux,Uy); pl=plaquettes(L,Ux,Uy)
    eps=max(abs(1-p) for p in pl)
    gap=1-ev.min()
    print("%.3f %.5f %.6f %.4f  plaq phase spread %.2e"%(phi,eps,gap,gap/eps if eps else 0,max(abs(np.angle(p)-np.angle(pl[0])) for p in pl)))
# gauge invariance check
rng=np.random.default_rng(3)
phi=1.1
Ux=[[1+0j]*L for _ in range(L)]
for y in range(L): Ux[y][L-1]=np.exp(-1j*phi*L*y)
Uy=[[np.exp(1j*phi*x) for x in range(L)] for y in range(L)]
g=[np.exp(1j*rng.uniform(0,2*np.pi)) for _ in range(L*L)]
Uxg=[[Ux[y][x]*g[y*L+x]*np.conj(g[y*L+(x+1)%L]) for x in range(L)] for y in range(L)]
Uyg=[[Uy[y][x]*g[y*L+x]*np.conj(g[((y+1)%L)*L+x]) for x in range(L)] for y in range(L)]
print("gauge invariance max spectral diff:", abs(spec(L,Ux,Uy)-spec(L,Uxg,Uyg)).max())
