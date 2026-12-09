import numpy as np
sx=np.array([[0,1],[1,0]],dtype=complex); sy=np.array([[0,-1j],[1j,0]],dtype=complex)
def spec(L,phi):
    N=L*L
    Tx=np.zeros((N,N),dtype=complex); Ty=np.zeros((N,N),dtype=complex)
    for y in range(L):
        for x in range(L):
            i=y*L+x
            ux=np.exp(-1j*phi*L*y) if x==L-1 else 1.0
            Tx[y*L+((x+1)%L),i]=ux
            Ty[((y+1)%L)*L+x,i]=np.exp(1j*phi*x)
    a1=np.eye(N)-(Tx+Tx.conj().T)/2; s1=(Tx-Tx.conj().T)/(2j)
    a2=np.eye(N)-(Ty+Ty.conj().T)/2; s2=(Ty-Ty.conj().T)/(2j)
    g1=np.kron(sx,np.eye(N)); g2=np.kron(sy,np.eye(N))
    # X = -1 + sum (a_mu kron I + i s_mu kron gamma_mu) acting on (spinor, site): use kron(gamma, site)
    X=-np.eye(2*N,dtype=complex)+np.kron(np.eye(2),a1)+1j*np.kron(g1[:2,:2],s1)+np.kron(np.eye(2),a2)+1j*np.kron(g2[:2,:2],s2)
    ev=np.linalg.eigvalsh(X.conj().T@X)
    return ev.min()
for L in [4,6,8]:
    best=(0,0)
    for phi in np.linspace(0.01,3.13,313):
        eps=abs(1-np.exp(1j*phi)); lm=spec(L,phi); r=(1-lm)/eps
        if r>best[0]: best=(r,phi)
    print("L",L,"max ratio %.6f at phi %.4f"%best)
# print table L=6
print("phi ratio L6")
for phi in [0.05,0.1,0.2,0.3,0.4,0.5,0.6,0.8,1.0,1.2,1.4,1.6,1.8,2.0,2.2,2.5,2.8,3.0,3.1]:
    eps=abs(1-np.exp(1j*phi)); lm=spec(6,phi); print("%.3f %.5f"%(phi,(1-lm)/eps))
