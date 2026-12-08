"""Session 19 (Tasks242-305) independent controls. Algorithms differ from the Java owners:
* topological charge: exact INTERVAL arithmetic for Arg (rational atan enclosures with argument reduction, Machin pi enclosure), so the
  integer charge is the unique integer in an interval (Java: exact half-plane/cross-product carry counting); own Pythagorean links;
* overlap index: realified real-symmetric kernel, Fraction LDL^T inertia (Session 18 helper; Java: Gaussian-rational complex congruence);
* 4D: gamma matrices built as Kronecker products sigma2 (x) sigma_k, sigma1 (x) 1; exact realified LDL^T on 2^4, float eigvalsh
  (labelled P1) on 3x3x2x2;
* sign(H): float eigen-decomposition (labelled P1): GW relation and decay of |sign H(x,y)|;
* gauged Pauli-Jordan support: Tutte's independent-set condition by brute force and Leibniz determinants (Java: double-cover matching
  and cycle-cover character expansion);
* cubical/simplicial: simplicial complex from vertex triples with the alternating boundary formula and the analytic Fourier spectrum of the
  cubical torus (Java: hand-written incidence matrices and exact nullities);
* DA/O module: commutants via Comm(A (x) 1_2) = Comm(A) (x) M_2(R) on the own Fano convention, anomaly identities from Dynkin indices,
  Hom dimensions by irreducible-constituent counting, Z-kernel by brute force over phases j/36.
Float arithmetic appears only where labelled."""
import unittest, itertools, random, math
from fractions import Fraction as Fr
import numpy as np
from test_task197_plus_independent import inertia_ldl, cm, cc, overlap_index, nullspace, MT

# ---------------- exact interval Arg ----------------
D=Fr(1,2**80)
def down(x): return Fr(math.floor(x/D))*D
def up(x): return Fr(math.ceil(x/D))*D
def atan_series(t,terms=40):   # |t| <= 1/2, alternating series enclosure
    s=Fr(0); p=t; lo=hi=None
    for k in range(terms):
        s+=(-1)**k*p/(2*k+1); p*=t*t
    err=abs(p)/(2*terms+1)
    return down(s-err),up(s+err)
def atan_iv(t):
    if t<0: lo,hi=atan_iv(-t); return -hi,-lo
    if t>1: lo,hi=atan_iv(1/t); return PI_LO/2-hi,PI_HI/2-lo
    if t<=Fr(1,2): return atan_series(t)
    a=atan_series(Fr(1,2)); b=atan_series((t-Fr(1,2))/(1+t/2)); return a[0]+b[0],a[1]+b[1]
def _pi():
    a=atan_series(Fr(1,5)); b=atan_series(Fr(1,239)); return 16*a[0]-4*b[1],16*a[1]-4*b[0]
PI_LO,PI_HI=_pi()
def arg_iv(z):
    x,y=z
    if x>0: return atan_iv(y/x)
    if x==0: return (PI_LO/2,PI_HI/2) if y>0 else (-PI_HI/2,-PI_LO/2)
    lo,hi=atan_iv(y/x)
    return (lo+PI_LO,hi+PI_HI) if y>=0 else (lo-PI_HI,hi-PI_LO)
def interval_winding(ps):
    lo=sum(arg_iv(p)[0] for p in ps); hi=sum(arg_iv(p)[1] for p in ps)
    ks=[k for k in range(-50,51) if max(2*k*PI_HI,2*k*PI_LO)>=lo and min(2*k*PI_HI,2*k*PI_LO)<=hi]
    assert len(ks)==1, "charge not isolated"
    return ks[0]

def pyth(theta,den=50):   # own Pythagorean unit point (input generation only; the charge is certified afterwards)
    th=math.remainder(theta,2*math.pi); flip=abs(th)>2*math.pi/3
    if flip: th-=math.copysign(math.pi,th)
    t=Fr(round(math.tan(th/2)*den),den); d=1+t*t; u=((1-t*t)/d,2*t/d)
    return (-u[0],-u[1]) if flip else u
def cpow(u,k):
    r=(Fr(1),Fr(0)); b=u if k>=0 else cc(u)
    for _ in range(abs(k)): r=cm(r,b)
    return r
def flux(L,Q,q=1):
    w=pyth(2*math.pi*Q/(L*L)); links=[[None]*(L*L) for _ in range(2)]
    for x in range(L):
        for y in range(L):
            s=x*L+y; links[0][s]=cpow(w,-L*y*q) if x==L-1 else (Fr(1),Fr(0)); links[1][s]=cpow(w,x*q)
    return links
def plaquettes(L,links):
    out=[]
    for x in range(L):
        for y in range(L):
            s=x*L+y; sx=((x+1)%L)*L+y; sy=x*L+(y+1)%L
            out.append(cm(cm(links[0][s],links[1][sx]),cm(cc(links[0][sy]),cc(links[1][s]))))
    return out

class ExactChargeControl(unittest.TestCase):
    def test_interval_pi(self):
        self.assertTrue(PI_LO<Fr(355,113)<PI_HI+Fr(1,10**6)); self.assertTrue(PI_HI-PI_LO<Fr(1,10**20))
    def test_index_equals_minus_certified_charge_on_admissible_fields(self):
        for L,Q,q in [(2,1,1),(3,1,1),(3,-1,1),(3,1,2),(4,2,1)]:
            links=flux(L,Q,q); W=interval_winding(plaquettes(L,links))
            self.assertEqual(W,Q*q)
            if L<=3:
                ind,z=overlap_index(L,links); self.assertEqual((ind,z),(-Q*q,0))
    def test_branch_cut_counterexample(self):
        # charge-2 representation on the 2x2 torus: every plaquette is exactly -1, principal winding 2, index 0
        links=flux(2,1,2); ps=plaquettes(2,links)
        self.assertTrue(all(p==(Fr(-1),Fr(0)) for p in ps))
        self.assertEqual(interval_winding(ps),2); self.assertEqual(overlap_index(2,links)[0],0)

# ---------------- float sign(H) control (P1) ----------------
def kernel_complex(L,links,m=1.0):
    V=L*L; n=2*V; H=np.zeros((n,n),complex); g5=[1,-1]; g=[np.array([[0,1],[1,0]],complex),np.array([[0,-1j],[1j,0]])]
    for x in range(L):
        for y in range(L):
            s=x*L+y
            for a in range(2): H[2*s+a,2*s+a]+=(2-m)*g5[a]
            for mu in range(2):
                t=((x+1)%L)*L+y if mu==0 else x*L+(y+1)%L; u=complex(float(links[mu][s][0]),float(links[mu][s][1]))
                for a in range(2):
                    for b in range(2):
                        e=1 if a==b else 0
                        H[2*s+a,2*t+b]+=(g[mu][a,b]-e)/2*g5[a]*u; H[2*t+a,2*s+b]+=-(g[mu][a,b]+e)/2*g5[a]*np.conj(u)
    return H
class SignFunctionFloatControl(unittest.TestCase):
    def test_gw_relation_trace_and_decay(self):   # P1 (float), separate from the exact Java certificate
        L=5; H=kernel_complex(L,flux(L,1)); self.assertTrue(np.allclose(H,H.conj().T))
        w,V=np.linalg.eigh(H); S=V@np.diag(np.sign(w))@V.conj().T; G5=np.diag([1,-1]*(L*L)); Dov=np.eye(2*L*L)+G5@S
        self.assertTrue(np.allclose(G5@Dov+Dov@G5,Dov@G5@Dov,atol=1e-10))
        self.assertEqual(round(-np.trace(S).real/2),-1)
        def blk(d): return max(np.linalg.norm(S[2*s:2*s+2,2*t:2*t+2],2) for s in range(L*L) for t in range(L*L)
                               if min(abs(s//L-t//L),L-abs(s//L-t//L))+min(abs(s%L-t%L),L-abs(s%L-t%L))==d)
        b=[blk(d) for d in range(5)]; self.assertTrue(b[4]<b[2]<b[0]); self.assertTrue(b[4]>1e-6)   # decays but is not ultralocal

# ---------------- 4D control ----------------
s1=np.array([[0,1],[1,0]],complex); s2=np.array([[0,-1j],[1j,0]]); s3=np.array([[1,0],[0,-1]],complex); I2=np.eye(2)
GAM=[np.kron(s2,s1),np.kron(s2,s2),np.kron(s2,s3),np.kron(s1,I2)]
G5=GAM[0]@GAM[1]@GAM[2]@GAM[3]
def flux_rect(Lx,Ly,Q):
    w=pyth(2*math.pi*Q/(Lx*Ly)); f=[[None]*(Lx*Ly) for _ in range(2)]
    for x in range(Lx):
        for y in range(Ly):
            s=x*Ly+y; f[0][s]=cpow(w,-Lx*y) if x==Lx-1 else (Fr(1),Fr(0)); f[1][s]=cpow(w,x)
    return f
def kernel4(dims,Q12,Q34,exact):
    fa=flux_rect(dims[0],dims[1],Q12); fb=flux_rect(dims[2],dims[3],Q34)
    sites=list(itertools.product(*[range(L) for L in dims])); idx={x:i for i,x in enumerate(sites)}; n=4*len(sites)
    H=[[(Fr(0),Fr(0)) for _ in range(n)] for _ in range(n)] if exact else np.zeros((n,n),complex)
    G5i=[int(G5[a,a].real) for a in range(4)]
    def add(i,j,z):
        if exact: H[i][j]=(H[i][j][0]+z[0],H[i][j][1]+z[1])
        else: H[i,j]+=complex(float(z[0]),float(z[1]))
    for x in sites:
        s=idx[x]
        for a in range(4): add(4*s+a,4*s+a,(Fr(3*G5i[a]),Fr(0)))      # (d - m) gamma5, d=4, m=1
        links=[fa[0][x[0]*dims[1]+x[1]],fa[1][x[0]*dims[1]+x[1]],fb[0][x[2]*dims[3]+x[3]],fb[1][x[2]*dims[3]+x[3]]]
        for mu in range(4):
            y=list(x); y[mu]=(y[mu]+1)%dims[mu]; t=idx[tuple(y)]; u=links[mu]
            for a in range(4):
                for b in range(4):
                    gr=Fr(round(GAM[mu][a,b].real)); gi=Fr(round(GAM[mu][a,b].imag)); e=Fr(int(a==b))
                    fw=((gr-e)*Fr(G5i[a],2),gi*Fr(G5i[a],2)); bw=((gr+e)*Fr(-G5i[a],2),gi*Fr(-G5i[a],2))
                    if fw!=(0,0): add(4*s+a,4*t+b,cm(fw,u))
                    if bw!=(0,0): add(4*t+a,4*s+b,cm(bw,cc(u)))
    return H
class FourDimensionalControl(unittest.TestCase):
    def test_gamma5_convention(self): self.assertTrue(np.allclose(G5,np.diag([1,1,-1,-1])))
    def test_exact_2222_index_zero(self):
        H=kernel4((2,2,2,2),1,1,True); n=len(H)
        R=[[Fr(0)]*(2*n) for _ in range(2*n)]
        for i in range(n):
            for j in range(n):
                re,im=H[i][j]; R[i][j]=re; R[i][n+j]=-im; R[n+i][j]=im; R[n+i][n+j]=re
        p,q,z=inertia_ldl(R); self.assertEqual((-(p-q)//4,z//2),(0,0))
    def test_float_3322_index_minus_charge(self):   # P1
        for Q12,Q34 in [(1,1),(1,-1)]:
            H=kernel4((3,3,2,2),Q12,Q34,False); w=np.linalg.eigvalsh(H); self.assertTrue(min(abs(w))>1e-3)
            self.assertEqual(-(int((w>0).sum())-int((w<0).sum()))//2,-Q12*Q34)

# ---------------- gauged Pauli-Jordan support ----------------
def graph(p):
    n=len(p); return [[i!=j and ((i<j and p[i]<p[j]) or (j<i and p[j]<p[i])) for j in range(n)] for i in range(n)]
def tutte_2matching(adj):
    n=len(adj)
    for r in range(1,n+1):
        for A in itertools.combinations(range(n),r):
            if any(adj[a][b] for a in A for b in A): continue
            N={w for a in A for w in range(n) if adj[a][w]}
            if len(N)<len(A): return False
    return True
def det_iK(p,adj,u):
    n=len(p); M=[[(Fr(0),Fr(0))]*n for _ in range(n)]
    for i in range(n):
        for j in range(i+1,n):
            if adj[i][j]: x=u[(i,j)]; M[i][j]=(-x[1],x[0]); M[j][i]=(-x[1],-x[0])
    tot=(Fr(0),Fr(0))
    for perm in itertools.permutations(range(n)):
        if any(not adj[i][perm[i]] for i in range(n)): continue
        sg=1
        for i in range(n):
            for j in range(i+1,n):
                if perm[i]>perm[j]: sg=-sg
        t=(Fr(sg),Fr(0))
        for i in range(n): t=cm(t,M[i][perm[i]])
        tot=(tot[0]+t[0],tot[1]+t[1])
    return tot
def bipartite(adj):
    n=len(adj); col=[-1]*n
    for s in range(n):
        if col[s]>=0: continue
        col[s]=0; st=[s]
        while st:
            v=st.pop()
            for w in range(n):
                if adj[v][w]:
                    if col[w]<0: col[w]=1-col[v]; st.append(w)
                    elif col[w]==col[v]: return False
    return True
class GaugedPauliJordanSupportControl(unittest.TestCase):
    def test_counterexample_3012(self):
        p=(3,0,1,2); adj=graph(p); rng=random.Random(1)
        self.assertFalse(tutte_2matching(adj))
        for _ in range(5):
            u={(i,j):pyth(rng.uniform(-3,3)) for i in range(4) for j in range(i+1,4)}
            self.assertEqual(det_iK(p,adj,u),(0,0))
    def test_support_odd_sign_change_and_bipartite_sign(self):
        rng=random.Random(7)
        for n in range(3,6):
            for p in itertools.permutations(range(n)):
                adj=graph(p); tut=tutte_2matching(adj); vals=[]
                for _ in range(24):
                    u={(i,j):pyth(rng.uniform(-3,3),17) for i in range(n) for j in range(i+1,n)}
                    d=det_iK(p,adj,u); self.assertEqual(d[1],0); vals.append(d[0])
                if not tut: self.assertTrue(all(v==0 for v in vals))
                else: self.assertTrue(any(v!=0 for v in vals))
                if n%2==1 and len(set(vals))>1: self.assertTrue(any(v>0 for v in vals) and any(v<0 for v in vals))
                if n%2==0 and bipartite(adj): self.assertTrue(all(v*(-1)**(n//2)>=0 for v in vals))

# ---------------- cubical / simplicial ----------------
def frank(rows):
    M=[r[:] for r in rows]; r=0; ncol=len(M[0]) if M else 0
    for c in range(ncol):
        p=next((i for i in range(r,len(M)) if M[i][c]!=0),None)
        if p is None: continue
        M[r],M[p]=M[p],M[r]
        for i in range(r+1,len(M)):
            if M[i][c]!=0:
                f=M[i][c]/M[r][c]; M[i]=[a-f*b for a,b in zip(M[i],M[r])]
        r+=1
    return r
class CubicalSimplicialControl(unittest.TestCase):
    def test_simplicial_multiplicity_below_cubical_fourier(self):
        L=3; V=L*L; vid=lambda x,y:(x%L)*L+(y%L); tris=[]
        for x in range(L):
            for y in range(L):
                tris.append((vid(x,y),vid(x+1,y),vid(x+1,y+1))); tris.append((vid(x,y),vid(x+1,y+1),vid(x,y+1)))
        edges=sorted({tuple(sorted(e)) for t in tris for e in itertools.combinations(t,2)}); eix={e:i for i,e in enumerate(edges)}
        self.assertEqual(len(edges),3*V)
        d0=[[Fr(0)]*V for _ in edges]
        for (a,b),i in eix.items(): d0[i][a]-=1; d0[i][b]+=1
        d1=[[Fr(0)]*len(edges) for _ in tris]
        for k,(a,b,c) in enumerate(tris):
            for (u,v),sg in [((b,c),1),((a,c),-1),((a,b),1)]:
                e=tuple(sorted((u,v))); d1[k][eix[e]]+=sg if u<v else -sg
        for k in range(len(tris)):
            for j in range(V): self.assertEqual(sum(d1[k][i]*d0[i][j] for i in range(len(edges))),0)
        r0=frank(d0); r1=frank(d1); self.assertEqual((V-r0,len(edges)-r0-r1,len(tris)-r1),(1,2,1))
        n=V+len(edges)+len(tris); Dm=[[Fr(0)]*n for _ in range(n)]
        for i in range(len(edges)):
            for j in range(V): Dm[V+i][j]=d0[i][j]; Dm[j][V+i]=d0[i][j]
        for k in range(len(tris)):
            for i in range(len(edges)): Dm[V+len(edges)+k][V+i]=d1[k][i]; Dm[V+i][V+len(edges)+k]=d1[k][i]
        D2=[[sum(Dm[i][t]*Dm[t][j] for t in range(n)) for j in range(n)] for i in range(n)]
        mu=3; simp=n-frank([[D2[i][j]-(mu if i==j else 0) for j in range(n)] for i in range(n)])
        lam=[4*math.sin(math.pi*j/L)**2+4*math.sin(math.pi*k/L)**2 for j in range(L) for k in range(L)]
        cub=4*sum(1 for x in lam if abs(x-mu)<1e-9)       # Fourier: D_cub^2 = Delta0 + Delta1 + Delta2, Delta1 = 2 Delta0 on the flat torus
        self.assertEqual(cub,16); self.assertLess(simp,cub)

# ---------------- DA/O chiral module ----------------
def omul(i,j):
    s,k=MT[(i,j)]; return s,k
def Lop(a):
    M=[[Fr(0)]*8 for _ in range(8)]
    for j in range(8): s,k=omul(a,j); M[k][j]+=s
    return M
def commutant_dim(targets,n,skew=False):
    rows=[]
    for T in targets:
        for i in range(n):
            for j in range(n):
                row=[Fr(0)]*(n*n)
                for k in range(n):
                    row[i*n+k]+=T[k][j]; row[k*n+j]-=T[i][k]
                rows.append(row)
    if skew:
        for i in range(n):
            for j in range(i,n):
                row=[Fr(0)]*(n*n); row[i*n+j]+=1; row[j*n+i]+=1; rows.append(row)
    return n*n-frank(rows)
class OctonionChiralModuleControl(unittest.TestCase):
    def test_commutants_via_tensor_identity(self):
        rows=[]
        for i in range(8):
            for j in range(8):
                s,k=MT[(i,j)]
                for out in range(8):
                    row=[Fr(0)]*64; row[8*out+k]+=s
                    for m in range(8):
                        s2,k2=MT[(m,j)]
                        if k2==out: row[8*m+i]-=s2
                        s3,k3=MT[(i,m)]
                        if k3==out: row[8*m+j]-=s3
                    rows.append(row)
        g2=[[v[8*i:8*i+8] for i in range(8)] for v in nullspace(rows,64)]
        su3=[[[sum(c*g2[a][i][j] for a,c in enumerate(v)) for j in range(8)] for i in range(8)] for v in nullspace([[g2[a][i][7] for a in range(14)] for i in range(8)],14)]
        J=Lop(7); self.assertEqual(len(su3),8)
        endO,skO=commutant_dim(su3+[J],8),commutant_dim(su3+[J],8,True); symO=endO-skO
        endO3,skO3=commutant_dim(su3,8),commutant_dim(su3,8,True); symO3=endO3-skO3
        # Comm(A (x) 1_2) = Comm(A) (x) M_2(R); skew part = skew (x) sym2 + sym (x) antisym2
        self.assertEqual((4*endO,3*skO+symO),(16,8)); self.assertEqual((4*endO3,3*skO3+symO3),(24,10))
    def test_anomaly_variety_selection_and_global_quotient(self):
        # sectors Q,L,u,d,nu,e : (colour dim, su2 dim, chirality)
        S=[(3,2,1),(1,2,1),(3,1,-1),(3,1,-1),(1,1,-1),(1,1,-1)]
        def lin(present):
            a33=[Fr(c*d2,2) if col==3 else Fr(0) for col,d2,c in S]; a22=[Fr(c*col,2) if d2==2 else Fr(0) for col,d2,c in S]; ag=[Fr(c*col*d2) for col,d2,c in S]
            idx=[i for i in range(6) if present[i]]
            return [[r[i] for i in idx] for r in (a33,a22,ag)],idx
        def cubic(y,present): return sum(c*col*d2*y[i]**3 for i,(col,d2,c) in enumerate(S) if present[i])
        for present,expect_dim in [((1,1,1,1,1,1),3),((1,1,1,1,0,1),2)]:
            M,idx=lin(present); ns=nullspace(M,len(idx)); self.assertEqual(len(ns),expect_dim)
            rng=random.Random(3)
            for _ in range(8):
                t=[Fr(rng.randint(-9,9),rng.randint(1,5)) for _ in ns]; y=[Fr(0)]*6
                for b,v in enumerate(ns):
                    for jj,i in enumerate(idx): y[i]+=t[b]*v[jj]
                fq,fd,fe=y[0],y[3],y[5]
                prod=fq*(fe-fd+4*fq)*(fe+fd+2*fq) if present[4] else fq*(4*fq-fd)*(2*fq+fd)
                self.assertEqual(cubic(y,present),18*prod)
        ySM=[Fr(1,6),Fr(-1,2),Fr(2,3),Fr(-1,3),Fr(0),Fr(-1)]
        # Z-kernel by brute force over phases j/36 (finer than needed)
        cnt=0
        for k in range(3):
            for l in range(2):
                for j in range(36):
                    ph=[Fr(k*(col==3),3)+Fr(l*(d2==2),2)+Fr(j,36)*6*ySM[i] for i,(col,d2,c) in enumerate(S) if i!=4]
                    if all(p.denominator==1 for p in ph): cnt+=1
        self.assertEqual(cnt,6)
    def test_hom_dimensions_by_constituent_counting(self):
        ySM={'Q':Fr(1,6),'L':Fr(-1,2),'u':Fr(2,3),'d':Fr(-1,3),'nu':Fr(0),'e':Fr(-1)}
        Lirr=[(3,2,ySM['Q']),(1,2,ySM['L'])]; Rirr=[(3,1,ySM[k]) for k in ('u','d')]+[(1,1,ySM[k]) for k in ('nu','e')]
        def hom(A,B): return sum(1 for a in A for b in B if a==b)
        self.assertEqual(hom(Lirr,Rirr),0)
        def tensor(A,phi):
            out=[]
            for c,d,y in A:
                if phi[1]==2: out+= [(c,1,y+phi[2]),(c,3,y+phi[2])] if d==2 else [(c,2,y+phi[2])]
                else: out.append((c,d,y+phi[2]))
            return out
        self.assertEqual(hom(tensor(Lirr,(1,2,Fr(1,2))),Rirr),2); self.assertEqual(hom(tensor(Lirr,(1,2,Fr(-1,2))),Rirr),2)
        self.assertEqual(hom(tensor(Lirr,(1,2,Fr(1,2))),[r for r in Rirr if r!=(1,1,0)]),1)
        scan=[Fr(x) for x in (-1,Fr(-1,2),Fr(-1,3),Fr(-1,6),0,Fr(1,6),Fr(1,3),Fr(1,2),Fr(2,3),1)]
        self.assertEqual(sum(1 for d in (1,2) for y in scan if hom(tensor(Lirr,(1,d,y)),Rirr)>0),2)
        Q=sorted({t3+y for c,d,y in Lirr for t3 in (Fr(1,2),Fr(-1,2))}|{y for c,d,y in Rirr}); self.assertEqual(Q,[-1,Fr(-1,3),0,Fr(2,3)])

class PfaffianLiftBound(unittest.TestCase):
    def test_bound(self):
        p=2147483629
        ok=[N for N in range(2,40,2) if 16*(N-1)**N<p**4]; self.assertEqual(max(ok),24)

if __name__=="__main__": unittest.main()
