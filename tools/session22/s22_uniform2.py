import numpy as np
sx=np.array([[0,1],[1,0]],dtype=complex); sy=np.array([[0,-1j],[1j,0]],dtype=complex)
def config(L,phi):
    Ux=[[1+0j]*L for _ in range(L)]; Uy=[[0+0j]*L for _ in range(L)]
    for y in range(L):
        for x in range(L):
            Ux[y][x]=np.exp(-1j*phi*L*y) if x==L-1 else 1+0j
            Uy[y][x]=np.exp(1j*phi*x)
    return Ux,Uy
def spec(L,phi):
    Ux,Uy=config(L,phi); N=L*L
    Tx=np.zeros((N,N),dtype=complex); Ty=np.zeros((N,N),dtype=complex)
    for y in range(L):
        for x in range(L):
            i=y*L+x
            Tx[y*L+((x+1)%L),i]=Ux[y][x]
            Ty[((y+1)%L)*L+x,i]=Uy[y][x]
    a1=np.eye(N)-(Tx+Tx.conj().T)/2; s1=(Tx-Tx.conj().T)/(2j)
    a2=np.eye(N)-(Ty+Ty.conj().T)/2; s2=(Ty-Ty.conj().T)/(2j)
    X=-np.eye(2*N,dtype=complex)+np.kron(np.eye(2),a1)+1j*np.kron(sx,s1)+np.kron(np.eye(2),a2)+1j*np.kron(sy,s2)
    ev=np.linalg.eigvalsh(X.conj().T@X)
    # plaquettes
    eps=0
    for y in range(L):
        for x in range(L):
            p=Ux[y][x]*Uy[y][(x+1)%L]*np.conj(Ux[(y+1)%L][x])*np.conj(Uy[y][x])
            eps=max(eps,abs(1-p))
    return ev.min(),eps
for L in [4,6,8]:
    best=(0,0,0,0)
    for phi in np.linspace(0.005,3.14,400):
        lm,eps=spec(L,phi); r=(1-lm)/eps
        if r>best[0]: best=(r,phi,lm,eps)
    print("L",L,"max ratio %.5f at phi %.4f lam %.5f eps %.5f"%best)
print("table L6")
for phi in [0.1,0.2,0.3,0.4,0.5,0.6,0.8,1.0,1.2,1.4,1.6,1.8,2.0,2.5,3.0]:
    lm,eps=spec(6,phi); print("%.3f eps %.5f lam %.5f ratio %.5f"%(phi,eps,lm,(1-lm)/eps))
