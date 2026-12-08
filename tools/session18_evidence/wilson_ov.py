import numpy as np, itertools
s1=np.array([[0,1],[1,0]],complex); s2=np.array([[0,-1j],[1j,0]]); s3=np.diag([1,-1]).astype(complex)
def gammas(d):
    if d==2: return [s1,s2], s3
    # 4D chiral basis
    I2=np.eye(2); g=[np.kron(s1,s) for s in (s1,s2,s3)]+[np.kron(s2,I2)]
    g5=g[0]@g[1]@g[2]@g[3]
    return g,g5
def const_flux(L,d,fluxes):
    """fluxes: dict plane(mu,nu)->integer Q; U[mu] array shape (L,)*d of complex phases"""
    U=[np.ones((L,)*d,complex) for _ in range(d)]
    for (mu,nu),Q in fluxes.items():
        X=np.indices((L,)*d)
        # A_nu = 2 pi Q x_mu/L^2 ; A_mu at x_mu=L-1 boundary = -2 pi Q x_nu / L
        U[nu]*=np.exp(2j*np.pi*Q*X[mu]/L**2)
        U[mu]*=np.where(X[mu]==L-1,np.exp(-2j*np.pi*Q*X[nu]/L),1)
    return U
def dirac(L,d,U,m,r=1.0,charge=1):
    g,g5=gammas(d); ns=g5.shape[0]; V=L**d; n=V*ns
    sites=list(itertools.product(range(L),repeat=d)); ix={s:i for i,s in enumerate(sites)}
    H=np.zeros((n,n),complex)
    E=np.eye(ns)
    for s in sites:
        i=ix[s]
        H[i*ns:(i+1)*ns,i*ns:(i+1)*ns]+=(d*r-m)*E
        for mu in range(d):
            t=list(s); t[mu]=(t[mu]+1)%L; j=ix[tuple(t)]
            u=U[mu][s]**charge
            # D_W = sum_mu 1/2[ (gamma_mu - r) U psi(x+mu) - (gamma_mu + r) U^* psi(x-mu)] + (d r - m)
            H[i*ns:(i+1)*ns,j*ns:(j+1)*ns]+=0.5*(g[mu]-r*E)*u
            H[j*ns:(j+1)*ns,i*ns:(i+1)*ns]+=-0.5*(g[mu]+r*E)*np.conj(u)
    G5=np.kron(np.eye(V),g5)
    return G5@H, G5
if __name__=="__main__":
    L=6
    for Q in range(-3,4):
        U=const_flux(L,2,{(0,1):Q}); Hh,G5=dirac(L,2,U,1.0)
        assert np.allclose(Hh,Hh.conj().T)
        ev=np.linalg.eigvalsh(Hh); sig=int(np.sum(ev>0)-np.sum(ev<0))
        Ub=[u.conj() for u in U]; evb=np.linalg.eigvalsh(dirac(L,2,Ub,1.0)[0]); sigb=int(np.sum(evb>0)-np.sum(evb<0))
        print('2D Q',Q,'index=-sig/2',-sig//2,'conj',-sigb//2,'gap',np.min(abs(ev)))
