import numpy as np
sx=np.array([[0,1],[1,0]],dtype=complex); sy=np.array([[0,-1j],[1j,0]],dtype=complex)
def eval_cfg(L,Ux,Uy):
    N=L*L
    Tx=np.zeros((N,N),dtype=complex); Ty=np.zeros((N,N),dtype=complex)
    for y in range(L):
        for x in range(L):
            i=y*L+x
            Tx[y*L+((x+1)%L),i]=Ux[y][x]
            Ty[((y+1)%L)*L+x,i]=Uy[y][x]
    a1=np.eye(N)-(Tx+Tx.conj().T)/2; s1=(Tx-Tx.conj().T)/(2j)
    a2=np.eye(N)-(Ty+Ty.conj().T)/2; s2=(Ty-Ty.conj().T)/(2j)
    P=np.kron(np.eye(2),(a1@a2+a2@a1))
    P+=np.kron(sx@sy,(s1@s2-s2@s1))
    P+=1j*np.kron(sx,(a2@s1-s1@a2))
    P+=1j*np.kron(sy,(a1@s2-s2@a1))
    ev=np.linalg.eigvalsh(P).min()
    eps=0
    for y in range(L):
        for x in range(L):
            p=Ux[y][x]*Uy[y][(x+1)%L]*np.conj(Ux[(y+1)%L][x])*np.conj(Uy[y][x])
            eps=max(eps,abs(1-p))
    return ev,eps
rng=np.random.default_rng(7)
worst=(0,)
for L in [2,3,4,5]:
    for scale in [0.05,0.1,0.2,0.3,0.5,0.8,1.2,2.0]:
        for trial in range(200):
            Ux=[[np.exp(1j*scale*rng.normal()) for x in range(L)] for y in range(L)]
            Uy=[[np.exp(1j*scale*rng.normal()) for x in range(L)] for y in range(L)]
            ev,eps=eval_cfg(L,Ux,Uy)
            if eps>1e-12:
                r=-ev/eps
                if r>worst[0]: worst=(r,L,scale,ev,eps)
                if ev+eps < -1e-9:
                    print("COUNTEREXAMPLE",L,scale,ev,eps,ev+eps); raise SystemExit
print("no counterexample; worst ratio",worst)
# targeted: random smooth potentials with one unit flux
for L in [4,6,8]:
    for trial in range(100):
        phi=2*np.pi/L**2
        # random gauge transform of the uniform config
        Ux=[[1+0j]*L for _ in range(L)]; Uy=[[1+0j]*L for _ in range(L)]
        for y in range(L): Ux[y][L-1]=np.exp(-1j*phi*L*y)
        for y in range(L):
            for x in range(L): Uy[y][x]=np.exp(1j*phi*x)
        g=[np.exp(1j*rng.uniform(0,2*np.pi)) for _ in range(L*L)]
        Uxg=[[Ux[y][x]*g[y*L+x]*np.conj(g[y*L+(x+1)%L]) for x in range(L)] for y in range(L)]
        Uyg=[[Uy[y][x]*g[y*L+x]*np.conj(g[((y+1)%L)*L+x]) for x in range(L)] for y in range(L)]
        ev,eps=eval_cfg(L,Uxg,Uyg)
        r=-ev/eps
        if r>worst[0]: worst=(r,L,phi,ev,eps)
print("worst incl flux",worst)
