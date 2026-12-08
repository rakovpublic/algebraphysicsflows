"""Task169 (minimal extension: periodic time = torus, OUTSIDE the native causal carrier).
Kaehler-Dirac on a triangulated torus with U(1) flux-Q backgrounds; overlap-type index Ind=-1/2 sig H, H=eps(iD_U+W-m).
W_A=D_U^2 (function of D_U), W_B=d*d-dd* (signed Hodge), W_C=d*d. Float eigenvalues with gap check (P1)."""
import numpy as np, itertools, sys
def torus(L,T):
    V=L*T; vid=lambda t,i:(t%T)*L+(i%L)
    tris=[]
    for t in range(T):
        for i in range(L):
            a,b,c,dd=vid(t,i),vid(t,i+1),vid(t+1,i),vid(t+1,i+1)
            tris.append((a,b,c)); tris.append((b,dd,c))
    return V,[tuple(t) for t in tris]
def complex_(V,tris):
    E=sorted({tuple(sorted(e)) for t in tris for e in itertools.combinations(t,2)})
    F=[tuple(sorted(t)) for t in tris]; return E,F
def orientation(tris):
    # tris given with consistent geometric orientation (a,b,c),(b,d,c): orientation of sorted face relative to it
    o=[]
    for t in tris:
        s=sorted(t); perm=[s.index(x) for x in t]
        inv=sum(1 for i in range(3) for j in range(i+1,3) if perm[i]>perm[j]); o.append(1 if inv%2==0 else -1)
    return o
def field(E,F,o,Q,rough=0.0,seed=0):
    eix={e:k for k,e in enumerate(E)}; A=np.zeros((len(F),len(E)))
    for j,(x,y,z) in enumerate(F): A[j,eix[(x,y)]]+=1; A[j,eix[(y,z)]]+=1; A[j,eix[(x,z)]]-=1
    tgt=np.array([o[j]*2*np.pi*Q/len(F) for j in range(len(F))]); tgt[0]-=2*np.pi*o[0]*Q
    th,*_=np.linalg.lstsq(A,tgt,rcond=None)
    assert np.abs(A@th-tgt).max()<1e-8
    if rough: th=th+np.random.default_rng(seed).normal(0,rough,len(th))
    hol=np.angle(np.exp(1j*(A@th)))*np.array(o)
    return th,hol
def ops(V,E,F,th):
    cells=[(v,) for v in range(V)]+E+F; ix={c:i for i,c in enumerate(cells)}; n=len(cells)
    eix={e:k for k,e in enumerate(E)}
    d=np.zeros((n,n),complex)
    for tau in cells[V:]:
        for i in range(len(tau)):
            s=tau[:i]+tau[i+1:]; sg=1 if i%2==0 else -1
            ph=1 if tau[0]==s[0] else np.exp(1j*th[eix[(tau[0],s[0])]])
            d[ix[tau],ix[s]]+=sg*ph
    eps=np.diag([1]*V+[-1]*len(E)+[1]*len(F)).astype(complex)
    return d,eps
def index(d,eps,W,m):
    D=d+d.conj().T; H=eps@(1j*D+W-m*np.eye(len(D)))
    assert np.abs(H-H.conj().T).max()<1e-9
    ev=np.linalg.eigvalsh(H); gap=np.abs(ev).min()
    return -0.5*(np.sum(ev>0)-np.sum(ev<0)),gap
if __name__=='__main__':
    L,T=int(sys.argv[1]),int(sys.argv[2]); V,tris=torus(L,T); E,F=complex_(V,tris); o=orientation(tris)
    print(f"torus {L}x{T}: V={V} E={len(E)} F={len(F)} chi={V-len(E)+len(F)}")
    for rough in (0.0,0.3):
     for Q in range(-3,4):
        th,hol=field(E,F,o,Q,rough,seed=Q+7)
        d,eps=ops(V,E,F,th); D=d+d.conj().T; dh=d.conj().T
        Ws={'A=D^2':D@D,'B=d*d-dd*':dh@d-d@dh,'C=d*d':dh@d}
        row=[]
        for name,W in Ws.items():
            for m in (0.5,1.0,2.0,3.0):
                ind,g=index(d,eps,W,m); row.append(f"{name}|m={m}:{ind:+.0f}(gap {g:.2f})")
        print(f"rough={rough} Q={Q:+d} flux/face={2*np.pi*Q/len(F):.3f} max|hol|={np.abs(hol).max():.3f}"); print('   '+'; '.join(row))
        sys.stdout.flush()
