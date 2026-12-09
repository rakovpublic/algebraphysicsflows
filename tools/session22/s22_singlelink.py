import numpy as np
sx=np.array([[0,1],[1,0]],dtype=complex); sy=np.array([[0,-1j],[1j,0]],dtype=complex); sz=np.array([[1,0],[0,-1]],dtype=complex)
I2=np.eye(2,dtype=complex)
def build(L,twist_site,twist_mu,phi):
    # site s=x*L+y, x horizontal (mu=0), y vertical (mu=1)
    V=L*L; n=2*V
    T=[np.zeros((V,V),dtype=complex) for _ in range(2)]
    for x in range(L):
        for y in range(L):
            s=x*L+y
            # mu=0: x+1
            t=((x+1)%L)*L+y
            u=1.0
            if (x,y)==twist_site and twist_mu==0: u=np.exp(1j*phi)
            T[0][t,s]=u
            # mu=1: y+1
            t=x*L+((y+1)%L)
            u=1.0
            if (x,y)==twist_site and twist_mu==1: u=np.exp(1j*phi)
            T[1][t,s]=u
    g=[sx,sy]
    DW=np.zeros((n,n),dtype=complex)
    for s in range(V):
        for a in range(2):
            DW[s*2+a,s*2+a]+=1.0
    for mu in range(2):
        Pp=(np.eye(2)+g[mu])/2; Pm=(np.eye(2)-g[mu])/2
        for s in range(V):
            for t in range(V):
                if abs(T[mu][t,s])>1e-14:
                    blk=Pp*T[mu][t,s]   # T maps s->t: D_W[t,s] += Pp * U
                    # careful ordering: (D_W)_{t b, s a} = Pp[b,a] U
                    DW[t*2:(t+1)*2, s*2:(s+1)*2]+=Pp*T[mu][t,s]
                    DW[s*2:(s+1)*2, t*2:(t+1)*2]+=Pm*np.conj(T[mu][t,s])
    # plaquettes
    epsi=0.0
    for x in range(L):
        for y in range(L):
            s=x*L+y; sx_=((x+1)%L)*L+y; sy_=x*L+((y+1)%L)
            # U0(s) U1(sx) U0(sy)^-1 U1(s)^-1
            u0s=T[0][sx_,s]; u1sx=T[1][x*L+y if False else ((x+1)%L)*L+((y+1)%L), sx_]
            # easier: use link functions
            def U(mu,x,y):
                if (x,y)==twist_site and mu==0: return np.exp(1j*phi)
                return 1.0
            up=U(0,x,y)*U(1,(x+1)%L,y)*np.conj(U(0,x,(y+1)%L))*np.conj(U(1,x,y))
            epsi=max(epsi,abs(1-up))
    H2=DW.conj().T@DW
    ev=np.linalg.eigvalsh(H2)
    return ev.min()-1, epsi
for L in [4,6,8]:
    best=(0,0,0)
    for mu in [0,1]:
        for phi in np.linspace(0.05,3.1,62):
            lm,eps=build(L,(L//2,L//2),mu,phi)
            if eps>1e-9:
                r=-lm/eps
                if r>best[0]: best=(r,phi,mu,lm,eps)
    print("L",L,"best ratio",best[0],"phi",best[1],"mu",best[2],"lam_min(P)",best[3],"eps",best[4])
# fine scan around best for L=8
L=8; best=(0,)
for mu in [0,1]:
    for phi in np.linspace(0.5,2.5,401):
        lm,eps=build(L,(L//2,L//2),mu,phi); r=-lm/eps
        if r>best[0]: best=(r,phi,mu,lm,eps)
print("L8 fine best",best)
