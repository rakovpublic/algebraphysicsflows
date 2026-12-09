"""T728 numerical counterexample search; never a universal proof. Run explicitly, not on import."""
import json
import numpy as np
from scipy.optimize import differential_evolution

SX=np.array([[0,1],[1,0]],complex)
SY=np.array([[0,-1j],[1j,0]],complex)
SZ=np.diag([1.,-1.])

def evaluate(L,params,colour):
    V=L*L
    if colour==1:
        U=np.exp(1j*np.asarray(params).reshape(2,V))[:,:,None,None]
    else:
        t=np.asarray(params).reshape(2,V,3)
        # Rational stereographic SU2 chart; exact counterparts can be reconstructed if a witness appears.
        r=np.sum(t*t,axis=2); U=((1-r)/(1+r))[:,:,None,None]*np.eye(2)
        U=U.astype(complex)
        for k,sig in enumerate([SX,SY,SZ]): U+=((2j*t[:,:,k])/(1+r))[:,:,None,None]*sig
    T=[]
    def step(i,mu):
        x,y=i%L,i//L
        return y*L+(x+1)%L if mu==0 else ((y+1)%L)*L+x
    for mu in range(2):
        M=np.zeros((V*colour,V*colour),complex)
        for i in range(V):
            j=step(i,mu);M[i*colour:(i+1)*colour,j*colour:(j+1)*colour]=U[mu,i]
        T.append(M)
    I=np.eye(V*colour)
    a=[I-(t+t.conj().T)/2 for t in T]
    z=[(t-t.conj().T)/(2j) for t in T]
    X=-np.eye(2*V*colour,dtype=complex)
    for mu,sig in enumerate([SX,SY]): X+=np.kron(a[mu],np.eye(2))+1j*np.kron(z[mu],sig)
    ev=np.linalg.eigvalsh(X.conj().T@X)[0]
    eps=0.
    for i in range(V):
        P=U[0,i]@U[1,step(i,0)]@U[0,step(i,1)].conj().T@U[1,i].conj().T
        eps=max(eps,float(np.linalg.norm(np.eye(colour)-P,2)))
    return (1-ev)/eps if eps>1e-10 else 0.,float(ev),eps

def run():
    rng=np.random.default_rng(719);best={'ratio':-1};count=0
    for L in [2,3,4]:
        for colour in [1,2]:
            for scale in [.005,.03,.1,.3,1.]:
                for trial in range(70):
                    p=scale*rng.normal(size=2*L*L*(1 if colour==1 else 3))
                    r,e,eps=evaluate(L,p,colour);count+=1
                    if r>best['ratio']:best=dict(ratio=r,lambda_min=e,eps=eps,L=L,colour=colour,params=p.tolist())
    optim=[]
    for colour in [1,2]:
        L=2;n=2*L*L*(1 if colour==1 else 3)
        res=differential_evolution(lambda p:-evaluate(L,p,colour)[0],[(-.4,.4)]*n,seed=719+colour,popsize=5,maxiter=120,polish=False,workers=1)
        r,e,eps=evaluate(L,res.x,colour);optim.append(dict(colour=colour,ratio=r,lambda_min=e,eps=eps,nfev=res.nfev))
        if r>best['ratio']:best=dict(ratio=r,lambda_min=e,eps=eps,L=L,colour=colour,params=res.x.tolist())
    return dict(status='NUMERICAL',random_configurations=count,seed=719,best=best,optimisations=optim,counterexample_found=bool(best['ratio']>1+1e-8),scope='2D periodic hypercubic L=2,3,4; no simplicial or refinement theorem')
if __name__=='__main__':print(json.dumps(run(),indent=2))
