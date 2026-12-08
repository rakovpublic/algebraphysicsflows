import numpy as np, sys
from torus_overlap import torus, complex_, orientation, field, ops
L,T=int(sys.argv[1]),int(sys.argv[2]); rough=float(sys.argv[3]) if len(sys.argv)>3 else 0.0
V,tris=torus(L,T); E,F=complex_(V,tris); o=orientation(tris); n=V+len(E)+len(F)
eps=np.diag([1]*V+[-1]*len(E)+[1]*len(F)).astype(complex); H=np.diag([1]*V+[-1]*len(E)+[-1]*len(F)).astype(complex)
Z=np.zeros((n,n)); I=np.eye(n); G=np.block([[Z,H],[H,Z]]); K=np.block([[I,Z],[Z,-I]]); Gp=1j*G@K
for Q in range(-3,4):
    th,hol=field(E,F,o,Q,rough,seed=3+Q); d,_=ops(V,E,F,th); dh=d.conj().T
    D=d+dh; Dt=eps@dh+d@eps; D2=np.block([[D,Z],[Z,Dt]]); WB=dh@d-d@dh; Lap=D@D
    out=[]
    for sname,S in (('S=W_B',WB),('S=Lap',Lap),('S=dd*',d@dh)):
        for Aname,A in (('A=0',Z),('A=W_B',WB)):
            W=np.block([[A,1j*S@H],[-1j*S@H,A]])
            if np.abs(Gp@W-W@Gp).max()>1e-9 or np.abs(W-W.conj().T).max()>1e-9: out.append(f"{sname},{Aname}: INVALID"); continue
            for m in (0.5,1.0,2.0):
                Hm=Gp@(1j*D2+W-m*np.eye(2*n)); ev=np.linalg.eigvalsh((Hm+Hm.conj().T)/2)
                out.append(f"{sname},{Aname},m={m}:{-0.5*(np.sum(ev>0)-np.sum(ev<0)):+.0f}(g{np.abs(ev).min():.2f})")
    print(f"Q={Q:+d}: "+"; ".join(out)); sys.stdout.flush()
