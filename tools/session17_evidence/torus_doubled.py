"""Task169/165: doubled primal-dual KD on the torus; real grading Gamma_* vs complex grading Gamma'=i Gamma_* K.
Overlap index Ind=-1/2 sig(Gamma(i D2 + W - m)) versus flux sector Q. Float eigenvalues with gap (P1)."""
import numpy as np, sys
from torus_overlap import torus, complex_, orientation, field, ops
def run(L,T,ms=(0.5,1.0,1.5,2.0),rough=0.0):
    V,tris=torus(L,T); E,F=complex_(V,tris); o=orientation(tris); n=V+len(E)+len(F)
    eps=np.diag([1]*V+[-1]*len(E)+[1]*len(F)).astype(complex); H=np.diag([1]*V+[-1]*len(E)+[-1]*len(F)).astype(complex)
    Z=np.zeros((n,n)); I=np.eye(n)
    G=np.block([[Z,H],[H,Z]]); K=np.block([[I,Z],[Z,-I]]); Gp=1j*G@K
    assert np.allclose(Gp@Gp,np.eye(2*n)) and np.allclose(Gp,Gp.conj().T)
    print(f"torus {L}x{T}: n={n}, doubled 2n={2*n}")
    for Q in range(-3,4):
        th,hol=field(E,F,o,Q,rough,seed=11+Q); d,_=ops(V,E,F,th); dh=d.conj().T
        D=d+dh; Dt=eps@dh+d@eps; D2=np.block([[D,Z],[Z,Dt]])
        WB=dh@d-d@dh; W=np.block([[WB,Z],[Z,WB]]); WA=D2@D2
        res=[]
        for gname,g in (('Gamma*',G),("Gamma'",Gp)):
            a=np.abs(g@D2+D2@g).max()
            for wname,w in (('W_B+W_B',W),('D2^2',WA)):
                c=np.abs(g@w-w@g).max()
                for m in ms:
                    Hm=g@(1j*D2+w-m*np.eye(2*n)); ev=np.linalg.eigvalsh((Hm+Hm.conj().T)/2)
                    herr=np.abs(Hm-Hm.conj().T).max()
                    res.append(f"{gname}/{wname}/m={m}: {-0.5*(np.sum(ev>0)-np.sum(ev<0)):+.0f} (gap {np.abs(ev).min():.2f}{' NONHERM' if herr>1e-9 else ''})")
            res.append(f"[{gname} anticomm err {a:.1e}]")
        print(f"Q={Q:+d}: "+"; ".join(res)); sys.stdout.flush()
if __name__=='__main__':
    run(int(sys.argv[1]),int(sys.argv[2]),rough=float(sys.argv[3]) if len(sys.argv)>3 else 0.0)
