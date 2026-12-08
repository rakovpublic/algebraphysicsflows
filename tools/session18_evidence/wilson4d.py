import numpy as np, time
from wilson_ov import *
L=4
for (a,b) in [(0,0),(1,1),(1,-1),(2,1),(1,0),(2,2)]:
    t=time.time()
    U=const_flux(L,4,{(0,1):a,(2,3):b}); H,G5=dirac(L,4,U,1.0)
    ev=np.linalg.eigvalsh(H); sig=int(np.sum(ev>0)-np.sum(ev<0))
    Ub=[u.conj() for u in U]; evb=np.linalg.eigvalsh(dirac(L,4,Ub,1.0)[0]); sigb=int(np.sum(evb>0)-np.sum(evb<0))
    nrm=np.linalg.norm(H,2)
    print('4D fluxes',a,b,'Q=',a*b,'index',-sig//2,'C-conj index',-sigb//2,'gap',round(min(abs(ev)),4),'||H||',round(nrm,3),'n',H.shape[0],round(time.time()-t,1),'s',flush=True)
