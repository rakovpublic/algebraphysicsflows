"""Reproducible numerical COUNTEREXAMPLE search, never an exact certificate.
Run with OPENBLAS_NUM_THREADS=1 OMP_NUM_THREADS=1 python3 tools/task108_moment_search.py --output <json>.
Native product is rebuilt by the independent Python Cayley-Dickson implementation.
"""
import argparse,json,time
from pathlib import Path
import numpy as np
from scipy.optimize import minimize
from test_task108_independent import T,NINE

def main():
 p=argparse.ArgumentParser();p.add_argument('--output',required=True);args=p.parse_args()
 theta=T[0];indices=np.flatnonzero(np.diag(theta)==1);other=np.flatnonzero(np.diag(theta)!=1)
 C=(T+T.transpose(0,2,1)).astype(float)
 assert not np.any(C[other][:,indices][:,:,indices])
 C=C[indices][:,indices][:,:,indices];d=len(indices)
 def energy(y,rank):
  Y=y.reshape(d,rank);s=np.sum(Y*Y);CY=C@Y;B=np.einsum('ar,kas->krs',Y,CY,optimize=True)
  q=np.sum(B*B)/s**2
  gradient=4*np.einsum('kas,krs->ar',CY,B,optimize=True)/s**2-4*q*Y/s
  return q,gradient.ravel()
 rng=np.random.default_rng(108112);z=rng.normal(size=d*10);f,g=energy(z,10);errors=[]
 for k in [0,31,117]:
  step=np.zeros_like(z);step[k]=1e-5;fd=(energy(z+step,10)[0]-energy(z-step,10)[0])/2e-5;errors.append(abs(fd-g[k]))
 results=[];start=time.monotonic()
 for rank in [10,16,32,64]:
  for seed in [108+rank,112+rank]:
   rng=np.random.default_rng(seed);Y=rng.normal(size=(d,rank))
   opt=minimize(lambda y:energy(y,rank),Y.ravel(),jac=True,method='L-BFGS-B',options={'maxiter':500,'ftol':1e-13,'gtol':1e-9})
   y=opt.x.reshape(d,rank);m=y@y.T/np.sum(y*y);eigen=np.linalg.eigvalsh(m)
   row={'initial_factor_rank':rank,'seed':seed,'energy':float(opt.fun),'iterations':int(opt.nit),'success':bool(opt.success),'message':str(opt.message),'moment_eigenvalues':eigen.tolist(),'numerical_rank_at_1e-7':int(sum(eigen>1e-7))}
   results.append(row);print(rank,seed,opt.fun,opt.nit,flush=True)
   report={'epistemic_status':'NUMERICAL COUNTEREXAMPLE SEARCH, NOT A PROOF','native_self_adjoint_dimension':d,'gradient_finite_difference_abs_errors':errors,'results':results,'best':min(x['energy'] for x in results),'counterexample_below_4_over_9_minus_1e_7':any(x['energy']<4/9-1e-7 for x in results),'wall_seconds':time.monotonic()-start}
   Path(args.output).write_text(json.dumps(report,indent=2)+'\n')
if __name__=='__main__':main()
