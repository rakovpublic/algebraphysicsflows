"""Task104 floating-point EVIDENCE (not proof). Rebuilds the Dixon-Z2 structure
tensor from the Java-independent Cayley-Dickson code in test_task100_independent.py,
then (a) minimises the centred anticommutator energy over density matrices on the
self-adjoint locus, (b) minimises E + lambda*mean||x-x*||^2 over the full unit sphere.
Usage: python3 tools/task104_numeric_evidence.py [--quick]"""
import sys, os, importlib.util, numpy as np
from scipy.optimize import minimize
HERE=os.path.dirname(os.path.abspath(__file__))
spec=importlib.util.spec_from_file_location('t103',os.path.join(HERE,'test_task103_independent.py')); m=importlib.util.module_from_spec(spec); spec.loader.exec_module(m)
T=m.tensor().astype(float); S=m.star_matrix().astype(float); n=128
A=T+T.transpose(0,2,1); Th=(T[0]+T[0].T)/2
w,V=np.linalg.eigh((np.eye(n)+S)/2); P=V[:,w>0.5]
def energy(Cten,dim,r,lam,Theta):
    def f(y):
        Y=y.reshape(dim,r); s=np.sum(Y*Y); CY=np.matmul(Cten,Y); B=np.einsum('ar,kas->krs',Y,CY)
        q=np.sum(B*B)/s**2; val=q; g=4*np.einsum('kas,krs->ar',CY,B)/s**2-4*q*Y/s
        if lam:
            tq=np.sum(Y*(Theta@Y))/s; val+=2*lam*(1-tq); g-=2*lam*((2*Theta@Y)/s-2*tq*Y/s)
        return val,g.ravel()
    return f
rng=np.random.default_rng(20261208); quick='--quick' in sys.argv
Cp=np.einsum('kij,ia,jb->kab',A,P,P)
print('# (a) self-adjoint locus, conjecture m_+ = 4/9 =',4/9)
for r in ([1,2,9,64] if quick else [1,2,4,8,9,16,64]):
    vals=[minimize(energy(Cp,64,r,0,None),rng.normal(size=64*r),jac=True,method='L-BFGS-B',options={'maxiter':3000,'gtol':1e-12,'ftol':1e-15}).fun for _ in range(2 if quick else 3)]
    print('rank %2d  min %.10f  runs %s'%(r,min(vals),np.round(vals,8)),flush=True)
print('# (b) penalised full sphere, observed curve 2l-9l^2/4 (l<=4/9), 4/9 after')
for lam in ([0.1,0.3,0.5] if quick else [0.05,0.1,0.2,2/9,0.25,0.3,0.5,1.0]):
    vals=[minimize(energy(A,128,r,lam,Th),rng.normal(size=128*r),jac=True,method='L-BFGS-B',options={'maxiter':3000,'gtol':1e-11,'ftol':1e-14}).fun for r in [2,9,16,32] for _ in range(1 if quick else 2)]
    pred=2*lam-9*lam*lam/4 if lam<=4/9 else 4/9
    print('lambda %.6f  min %.9f  curve %.9f  min(2l,4/9) %.9f'%(lam,min(vals),pred,min(2*lam,4/9)),flush=True)
