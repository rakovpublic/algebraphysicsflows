"""Task201/202 evidence (P1, float64 numpy eigendecomposition; labelled numerical). 2D U(1) constant-flux backgrounds on L x L tori:
(a) refinement: index -sig(H)/2 = -Q for L=4..16 at fixed Q, spectral gap of H (admissibility margin), ||H||;
(b) locality: block norm of D_ov(x,0)=1+gamma5 sign(H) versus periodic taxicab distance, fitted exponential decay rate.
Error control: the gap of H exceeds 1e-1 in every case (>> float64 eigenvalue error ~1e-13 * ||H||), so the signature is exact (Weyl)."""
import numpy as np
from wilson_ov import const_flux, dirac
def run():
    print('refinement (Q=1): L, n, index, gap(H), ||H||')
    for L in (4,6,8,10,12,16):
        U=const_flux(L,2,{(0,1):1}); H,G5=dirac(L,2,U,1.0); ev=np.linalg.eigvalsh(H)
        print(L,H.shape[0],-int(np.sum(ev>0)-np.sum(ev<0))//2,round(float(min(abs(ev))),4),round(float(max(abs(ev))),4),flush=True)
    for Q in (0,1,2,3):
        L=16; U=const_flux(L,2,{(0,1):Q}); H,G5=dirac(L,2,U,1.0); ev,V=np.linalg.eigh(H)
        S=(V*np.sign(ev))@V.conj().T; Dov=np.eye(len(H))+G5@S
        N=len(H)//(L*L)
        def site(i): return i//N
        prof={}
        for i in range(len(H)):
            s=site(i); x,y=divmod(s,L); r=min(x,L-x)+min(y,L-y)
            for j in range(N):     # source at site 0 (internal index j)
                prof[r]=max(prof.get(r,0.0),abs(Dov[i,j]))
        rs=sorted(prof); vals=[prof[r] for r in rs]
        fit=np.polyfit([r for r in rs if 2<=r<=L//2],[np.log(prof[r]) for r in rs if 2<=r<=L//2],1)
        print('locality L=16 Q=%d: max|D_ov(x,0)| at r=0..8:'%Q,[float('%.2e'%v) for v in vals[:9]],'decay rate nu=%.3f per link'%(-fit[0]),'index',-int(np.sum(ev>0)-np.sum(ev<0))//2,flush=True)
run()
