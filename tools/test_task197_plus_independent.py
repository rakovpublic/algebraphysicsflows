"""Session 18 (Tasks197-241) independent controls. Algorithms differ from the Java owners:
* overlap index: REALIFIED real-symmetric 4L^2 x 4L^2 kernel in a spin-major basis, own Pythagorean-point gauge fields
  (denominator 10, not the Java 16), exact Fraction LDL^T inertia (Java: Gaussian-rational complex congruence);
* Wilson multiplicities: mu_f counted as #{simplices of dim>=2 whose three lowest vertices are f} (Java: link enumeration);
* foliated move rank d=7,8,9: the Session 17 explicit vertex-set generator (combinatorial subsets), exact Fraction rank;
* CST Pfaffian: perfect-matching expansion (N<=8) and a vectorised int64 Bareiss determinant over ALL 10! orders (Java: modular Pfaffian);
* U(1) Pfaffian: perfect-matching Pfaffian of the realified matrix vs Fraction Leibniz determinant of iK_U;
* CFS: eigenvalue formulas for 2x2 products (exact trace/determinant case split) instead of the Java spectral routines;
* octonion su(2): own Fano convention (lines 124,235,346,457,561,672,713), exact Fraction nullspaces, Casimir eigenvalues.
Float arithmetic appears only where labelled (none of the asserted exact counts rely on it)."""
import unittest, itertools, random, math
from fractions import Fraction as Fr
from math import comb, factorial
import numpy as np
from test_task161_plus_independent import typed_moves, types, dimt, rank

# ---------------- exact helpers ----------------
def inertia_ldl(S):
    """Sylvester inertia of a real symmetric Fraction matrix by symmetric elimination (diagonal pivot; zero diagonal repaired by
    adding a row/column with a nonzero coupling)."""
    A=[r[:] for r in S]; n=len(A); alive=list(range(n)); pos=neg=0
    while alive:
        p=next((i for i in alive if A[i][i]!=0),None)
        if p is None:
            pair=next(((i,j) for i in alive for j in alive if i!=j and A[i][j]!=0),None)
            if pair is None: break
            i,j=pair
            for k in range(n): A[i][k]+=A[j][k]
            for k in range(n): A[k][i]+=A[k][j]
            p=i
        piv=A[p][p]; pos+=piv>0; neg+=piv<0; alive.remove(p)
        col={i:A[i][p] for i in alive if A[i][p]!=0}
        for i,ci in col.items():
            f=ci/piv
            for k,ck in col.items(): A[i][k]-=f*ck
    return pos,neg,n-pos-neg

def unit_point(theta,den=10):
    th=math.remainder(theta,2*math.pi)
    if abs(abs(th)-math.pi)<1e-12: return (Fr(-1),Fr(0))
    flip=abs(th)>2*math.pi/3
    if flip: th-=math.copysign(math.pi,th)
    t=Fr(round(math.tan(th/2)*den),den); d=1+t*t; u=((1-t*t)/d,2*t/d)
    return (-u[0],-u[1]) if flip else u
def cm(a,b): return (a[0]*b[0]-a[1]*b[1],a[0]*b[1]+a[1]*b[0])
def cc(a): return (a[0],-a[1])

def overlap_index(L,links,m=Fr(1)):
    """-sig(H)/2, H=gamma5(D_W-m), realified, spin-major ordering (spin a, site s, Re/Im)."""
    V=L*L; n=2*V; H=[[(Fr(0),Fr(0)) for _ in range(n)] for _ in range(n)]
    g5=[1,-1]; g=[[[ (0,0),(1,0)],[(1,0),(0,0)]],[[(0,0),(0,-1)],[(0,1),(0,0)]]]
    idx=lambda a,s: a*V+s
    def add(i,j,z): H[i][j]=(H[i][j][0]+z[0],H[i][j][1]+z[1])
    for x in range(L):
        for y in range(L):
            s=x*L+y
            for a in range(2): add(idx(a,s),idx(a,s),(Fr((2-m)*g5[a]),Fr(0)))
            for mu in range(2):
                t=((x+1)%L)*L+y if mu==0 else x*L+(y+1)%L; u=links[mu][s]; ud=cc(u)
                for a in range(2):
                    for b in range(2):
                        gm=(Fr(g[mu][a][b][0]),Fr(g[mu][a][b][1])); e=Fr(1 if a==b else 0)
                        fw=((gm[0]-e)*Fr(g5[a],2),gm[1]*Fr(g5[a],2)); bw=((gm[0]+e)*Fr(-g5[a],2),gm[1]*Fr(-g5[a],2))
                        add(idx(a,s),idx(b,t),cm(fw,u)); add(idx(a,t),idx(b,s),cm(bw,ud))
    R=[[Fr(0)]*(2*n) for _ in range(2*n)]
    for i in range(n):
        for j in range(n):
            re,im=H[i][j]; R[i][j]=re; R[i][n+j]=-im; R[n+i][j]=im; R[n+i][n+j]=re
    for i in range(2*n):
        for j in range(2*n): assert R[i][j]==R[j][i]
    p,q,z=inertia_ldl(R); return -(p-q)//4, z//2

def charge_field(L,Q):
    links=[[None]*(L*L) for _ in range(2)]
    for x in range(L):
        for y in range(L):
            s=x*L+y
            links[0][s]=unit_point(-2*math.pi*Q*y/L if x==L-1 else 0.0)
            links[1][s]=unit_point(2*math.pi*Q*x/(L*L))
    return links
def measured_charge(L,links):  # float measurement of the field's charge (labelled float; only rounded to an integer)
    tot=0.0
    for x in range(L):
        for y in range(L):
            s=x*L+y; sx=((x+1)%L)*L+y; sy=x*L+(y+1)%L
            p=cm(cm(links[0][s],links[1][sx]),cm(cc(links[0][sy]),cc(links[1][s])))
            tot+=math.atan2(float(p[1]),float(p[0]))
    return round(tot/(2*math.pi))

class OverlapIndexControl(unittest.TestCase):
    def test_index_is_minus_charge_conjugation_odd_and_gauge_invariant(self):
        L=4; rng=random.Random(197)
        for Q in (-1,0,1,2):
            links=charge_field(L,Q); q=measured_charge(L,links); self.assertEqual(q,Q)
            ind,n0=overlap_index(L,links); self.assertEqual((ind,n0),(-Q,0))
            conj=[[cc(u) for u in row] for row in links]; self.assertEqual(overlap_index(L,conj)[0],Q)
            if Q==1:
                gs=[unit_point(rng.uniform(-2,2)) for _ in range(L*L)]
                gl=[[None]*(L*L) for _ in range(2)]
                for x in range(L):
                    for y in range(L):
                        s=x*L+y; sx=((x+1)%L)*L+y; sy=x*L+(y+1)%L
                        gl[0][s]=cm(cm(gs[s],links[0][s]),cc(gs[sx])); gl[1][s]=cm(cm(gs[s],links[1][s]),cc(gs[sy]))
                self.assertEqual(overlap_index(L,gl)[0],-1)
                # doubler window m=3: the index jumps by +2Q (two doublers cross)
                self.assertEqual(overlap_index(L,links,Fr(3))[0],1)

# ---------------- Wilson multiplicities over orderings ----------------
def closed_simplices(facets):
    S=set()
    for f in facets:
        for k in range(3,len(f)+1): S.update(itertools.combinations(sorted(f),k))
    return S
def mu_by_lowest_triangle(simps,order):
    pos={v:i for i,v in enumerate(order)}; mu={}
    for s in simps:
        low=tuple(sorted(sorted(s,key=lambda v:pos[v])[:3])); mu[low]=mu.get(low,0)+1
    return mu
class WilsonOrderingControl(unittest.TestCase):
    def check(self,facets,expect_mean,expect_var=None):
        simps=closed_simplices(facets); tris=sorted(s for s in simps if len(s)==3); V=sorted({v for f in facets for v in f})
        tot=len(simps); S1={t:0 for t in tris}; S2={t:0 for t in tris}; n=0
        for order in itertools.permutations(V):
            mu=mu_by_lowest_triangle(simps,order); self.assertEqual(sum(mu.values()),tot)
            for t in tris: m=mu.get(t,0); S1[t]+=m; S2[t]+=m*m
            n+=1
        for t in tris:
            cov=sum(1 for f in facets if set(t)<=set(f)); E=Fr(S1[t],n)
            self.assertEqual(E,expect_mean(cov))
            if expect_var: self.assertEqual(Fr(S2[t],n)-E*E,expect_var(cov))
    def test_three_sphere_isotropic_mean_and_variance(self):
        self.check(list(itertools.combinations(range(5),4)),lambda c:Fr(3,2),lambda c:Fr(9,20))
    def test_four_sphere_mean_depends_on_coordination(self):
        fac=[f for f in itertools.combinations(range(6),5) if f!=(0,1,2,3,4)]+[tuple(sorted(set(c)|{6})) for c in itertools.combinations(range(5),4)]
        self.check(fac,lambda c:1+Fr(7*c,20))

# ---------------- foliated move rank, explicit vertex sets, d=7..9 ----------------
class FoliatedRankHighD(unittest.TestCase):
    def test_rank_floor_d2_over_4_for_d7_to_9(self):
        for d in (7,8,9):
            T=types(d); rows=[[(-1)**dimt(t)*mv.get(t,0) for t in T] for mv in typed_moves(d)]
            self.assertEqual(len(rows),d+comb(d+1,3)); self.assertEqual(rank(rows),d*d//4)

# ---------------- CST Pfaffians ----------------
def pf_matching(A):
    n=len(A)
    if n==0: return 1
    tot=0
    for j in range(1,n):
        if A[0][j]==0: continue
        rest=[k for k in range(1,n) if k!=j]
        tot+=(-1)**(j-1)*A[0][j]*pf_matching([[A[a][b] for b in rest] for a in rest])
    return tot
def pj(p):
    N=len(p); A=[[0]*N for _ in range(N)]
    for i in range(N):
        for j in range(i+1,N):
            if p[i]<p[j]: A[i][j]=1; A[j][i]=-1
    return A
class PfaffianCensusControl(unittest.TestCase):
    def test_matching_expansion_census_and_twin_lemma(self):
        exp={2:(1,0,1),4:(7,1,16),6:(135,45,540),8:(5292,2772,32256)}
        for N,(a,b,c) in exp.items():
            cnt={1:0,-1:0,0:0}
            for p in itertools.permutations(range(N)):
                pf=pf_matching(pj(p)); cnt[pf]+=1
                for i in range(N-1):
                    if p[i+1]==p[i]-1: self.assertEqual(pf,0)
                    if p[i+1]==p[i]+1:
                        r=[x-2 if x>p[i+1] else x for k,x in enumerate(p) if k not in (i,i+1)]
                        self.assertEqual(pf,pf_matching(pj(r)))
            self.assertEqual((cnt[1],cnt[-1],cnt[0]),(a,b,c))
            k=N//2; self.assertEqual(cnt[1]+cnt[-1],comb(2*k,k)//(k+1)*factorial(k)**2); self.assertEqual((cnt[1]-cnt[-1])*2**k,factorial(N))
    def test_all_ten_point_orders_by_vectorised_integer_bareiss(self):
        N=10; perms=np.array(list(itertools.permutations(range(N))),dtype=np.int8); inv=0
        for start in range(0,len(perms),200000):
            P=perms[start:start+200000].astype(np.int64); B=len(P)
            M=np.zeros((B,N,N),dtype=np.int64)
            for i in range(N):
                for j in range(i+1,N):
                    lt=(P[:,i]<P[:,j]).astype(np.int64); M[:,i,j]=lt; M[:,j,i]=-lt
            sign=np.ones(B,dtype=np.int64); prev=np.ones(B,dtype=np.int64); dead=np.zeros(B,dtype=bool)
            for k in range(N-1):
                piv=M[:,k,k]==0
                if piv.any():
                    for b in np.nonzero(piv&~dead)[0]:
                        r=next((i for i in range(k+1,N) if M[b,i,k]!=0),None)
                        if r is None: dead[b]=True
                        else: M[b,[k,r]]=M[b,[r,k]]; sign[b]=-sign[b]
                pk=M[:,k,k].copy(); pk[dead]=1
                sub=M[:,k+1:,k+1:]*pk[:,None,None]-M[:,k+1:,k][:,:,None]*M[:,k,k+1:][:,None,:]
                assert np.all(sub%prev[:,None,None]==0)
                M[:,k+1:,k+1:]=sub//prev[:,None,None]; prev=pk
            det=np.where(dead,0,sign*M[:,N-1,N-1]); self.assertTrue(set(np.unique(det).tolist())<= {0,1}); inv+=int((det!=0).sum())
        self.assertEqual(inv,42*factorial(5)**2)   # C_5 (5!)^2 = 604800, exact integer arithmetic

# ---------------- U(1)-gauged Pauli-Jordan ----------------
def det_leibniz(M):
    n=len(M); tot=(Fr(0),Fr(0))
    for p in itertools.permutations(range(n)):
        sgn=1
        for i in range(n):
            for j in range(i+1,n):
                if p[i]>p[j]: sgn=-sgn
        z=(Fr(sgn),Fr(0))
        for i in range(n): z=cm(z,M[i][p[i]])
        tot=(tot[0]+z[0],tot[1]+z[1])
    return tot
class GaugedPfaffianControl(unittest.TestCase):
    def test_pf_of_realification_equals_det_iK(self):
        rng=random.Random(215)
        for perm in ((0,1,2,3),(0,2,1,3),(1,3,0,2),(0,1,2),(2,0,1,3)):
            N=len(perm); u={}
            for i in range(N):
                for j in range(i+1,N):
                    if perm[i]<perm[j]:
                        a,b=rng.randint(1,6),rng.randint(-6,6); u[(i,j)]=(Fr(a*a-b*b,a*a+b*b),Fr(2*a*b,a*a+b*b))
            K=[[(Fr(0),Fr(0))]*N for _ in range(N)]; A=[[Fr(0)]*(2*N) for _ in range(2*N)]
            for (i,j),z in u.items():
                K[i][j]=z; K[j][i]=(-z[0],z[1])
                A[2*i][2*j]=z[0]; A[2*i][2*j+1]=-z[1]; A[2*i+1][2*j]=z[1]; A[2*i+1][2*j+1]=z[0]
                A[2*j][2*i]=-z[0]; A[2*j][2*i+1]=-z[1]; A[2*j+1][2*i]=z[1]; A[2*j+1][2*i+1]=-z[0]
            iK=[[cm((Fr(0),Fr(1)),K[i][j]) for j in range(N)] for i in range(N)]
            d=det_leibniz(iK); self.assertEqual(d[1],0); self.assertEqual(pf_matching(A),d[0])

# ---------------- CFS: exact pairwise identity B(x,y)-B(x,ybar) = 2[L(x,y)-L(x,ybar)] (n=1) ----------------
def LB(x,y):
    """x,y as 2x2 Gaussian-rational Hermitian; spectrum of xy from trace/determinant (exact case split)."""
    p=[[cm(x[i][0],y[0][j]) for j in range(2)] for i in range(2)]
    p=[[(p[i][j][0]+cm(x[i][1],y[1][j])[0],p[i][j][1]+cm(x[i][1],y[1][j])[1]) for j in range(2)] for i in range(2)]
    tr=p[0][0][0]+p[1][1][0]; det=cm(p[0][0],p[1][1])[0]-cm(p[0][1],p[1][0])[0]
    if tr*tr-4*det>=0: return tr*tr/2-2*det, tr*tr   # real eigenvalues of equal sign (det>=0)
    return Fr(0), 4*det                               # complex-conjugate pair: L=0, (|l1|+|l2|)^2 = 4|det|
class CfsIdentityControl(unittest.TestCase):
    def test_boundedness_difference_is_twice_lagrangian_difference(self):
        rng=random.Random(218)
        def herm():
            while True:
                a,vx,vy,vz=[Fr(rng.randint(-4,4),rng.randint(1,3)) for _ in range(4)]
                if a*a<=vx*vx+vy*vy+vz*vz: return [[(a+vz,Fr(0)),(vx,-vy)],[(vx,vy),(a-vz,Fr(0))]]
        for _ in range(500):
            x,y=herm(),herm(); yb=[[cc(y[i][j]) for j in range(2)] for i in range(2)]
            (l1,b1),(l2,b2)=LB(x,y),LB(x,yb); self.assertEqual(b1-b2,2*(l1-l2))

# ---------------- octonion su(2): own Fano convention, exact ----------------
LINES=[(1,2,4),(2,3,5),(3,4,6),(4,5,7),(5,6,1),(6,7,2),(7,1,3)]
MT={}
for i in range(8): MT[(0,i)]=(1,i); MT[(i,0)]=(1,i)
for i in range(1,8): MT[(i,i)]=(-1,0)
for a,b,c in LINES:
    for x,y,z in ((a,b,c),(b,c,a),(c,a,b)): MT[(x,y)]=(1,z); MT[(y,x)]=(-1,z)
def nullspace(rows,n):
    M=[[Fr(x) for x in r] for r in rows]; piv=[]; r=0
    for c in range(n):
        p=next((i for i in range(r,len(M)) if M[i][c]!=0),None)
        if p is None: continue
        M[r],M[p]=M[p],M[r]; pv=M[r][c]; M[r]=[x/pv for x in M[r]]
        for i in range(len(M)):
            if i!=r and M[i][c]!=0: f=M[i][c]; M[i]=[a-f*b for a,b in zip(M[i],M[r])]
        piv.append(c); r+=1
    out=[]
    for fc in (c for c in range(n) if c not in piv):
        v=[Fr(0)]*n; v[fc]=Fr(1)
        for i,pc in enumerate(piv): v[pc]=-M[i][fc]
        out.append(v)
    return out
def mat(v,n): return [v[i*n:(i+1)*n] for i in range(n)]
def mm(A,B): n=len(A); return [[sum(A[i][k]*B[k][j] for k in range(n)) for j in range(n)] for i in range(n)]
def br(A,B): X=mm(A,B); Y=mm(B,A); return [[X[i][j]-Y[i][j] for j in range(len(A))] for i in range(len(A))]
def flat(A): return [x for r in A for x in r]
class OctonionSu2Control(unittest.TestCase):
    def test_su2_casimir_doublets_and_su3_triplets_on_so8_minus_g2(self):
        # derivations D(e_i e_j) = D(e_i) e_j + e_i D(e_j); unknown D[k][l] at index 8k+l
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
        g2=[mat(v,8) for v in nullspace(rows,64)]; self.assertEqual(len(g2),14)
        su3=[[[sum(c*g2[a][i][j] for a,c in enumerate(v)) for j in range(8)] for i in range(8)] for v in nullspace([[g2[a][i][7] for a in range(14)] for i in range(8)],14)]
        self.assertEqual(len(su3),8)
        so8=[]
        for i in range(8):
            for j in range(i+1,8):
                E=[[Fr(0)]*8 for _ in range(8)]; E[i][j]=Fr(1); E[j][i]=Fr(-1); so8.append(E)
        Nb=[[[sum(c*so8[a][i][j] for a,c in enumerate(v)) for j in range(8)] for i in range(8)] for v in nullspace([[sum(g[i][j]*s[i][j] for i in range(8) for j in range(8)) for s in so8] for g in g2],28)]
        self.assertEqual(len(Nb),14)
        # su(3) action on N by commutators, as 14x14 matrices in the basis Nb (least squares via Gram, exact)
        G=[[sum(x*y for x,y in zip(flat(a),flat(b))) for b in Nb] for a in Nb]
        def coords(X):
            rhs=[sum(x*y for x,y in zip(flat(a),flat(X))) for a in Nb]
            A=[G[i][:]+[rhs[i]] for i in range(14)]
            for c in range(14):
                p=next(i for i in range(c,14) if A[i][c]!=0); A[c],A[p]=A[p],A[c]; pv=A[c][c]; A[c]=[x/pv for x in A[c]]
                for i in range(14):
                    if i!=c and A[i][c]!=0: f=A[i][c]; A[i]=[a-f*b for a,b in zip(A[i],A[c])]
            return [A[i][14] for i in range(14)]
        acts=[[list(col) for col in zip(*[coords(br(s,b)) for b in Nb])] for s in su3]
        # commutant of su(3) in gl(14), then its compact (G-antisymmetric) part
        crow=[]
        for A in acts:
            for i in range(14):
                for j in range(14):
                    r=[Fr(0)]*196
                    for k in range(14): r[14*i+k]+=A[k][j]; r[14*k+j]-=A[i][k]
                    crow.append(r)
        cent=[mat(v,14) for v in nullspace(crow,196)]
        GA=lambda X: [[sum(X[k][i]*G[k][j] for k in range(14))+sum(G[i][k]*X[k][j] for k in range(14)) for j in range(14)] for i in range(14)]
        comp=[[[sum(c*cent[a][i][j] for a,c in enumerate(v)) for j in range(14)] for i in range(14)] for v in nullspace([list(col) for col in zip(*[flat(GA(X)) for X in cent])],len(cent))]
        self.assertEqual(len(comp),5)
        der=[]
        for a,b in itertools.combinations(comp,2):
            X=br(a,b)
            if rank([flat(Y) for Y in der]+[flat(X)])>len(der): der.append(X)
        self.assertEqual(len(der),3)
        def solve(basis,X):
            Gm=[[sum(x*y for x,y in zip(flat(a),flat(b))) for b in basis] for a in basis]; k=len(basis)
            A=[Gm[i][:]+[sum(x*y for x,y in zip(flat(basis[i]),flat(X)))] for i in range(k)]
            for c in range(k):
                p=next(i for i in range(c,k) if A[i][c]!=0); A[c],A[p]=A[p],A[c]; pv=A[c][c]; A[c]=[x/pv for x in A[c]]
                for i in range(k):
                    if i!=c and A[i][c]!=0: f=A[i][c]; A[i]=[a-f*b for a,b in zip(A[i],A[c])]
            return [A[i][k] for i in range(k)]
        def casimir(basis):
            k=len(basis); f=[[solve(basis,br(basis[a],basis[b])) for b in range(k)] for a in range(k)]
            kap=[[sum(f[a][c][e]*f[b][e][c] for c in range(k) for e in range(k)) for b in range(k)] for a in range(k)]
            # inverse Killing form
            A=[kap[i][:]+[Fr(int(i==j)) for j in range(k)] for i in range(k)]
            for c in range(k):
                p=next(i for i in range(c,k) if A[i][c]!=0); A[c],A[p]=A[p],A[c]; pv=A[c][c]; A[c]=[x/pv for x in A[c]]
                for i in range(k):
                    if i!=c and A[i][c]!=0: fct=A[i][c]; A[i]=[a-fct*b for a,b in zip(A[i],A[c])]
            ki=[r[k:] for r in A]; return kap,ki,f
        # su(2): Killing form negative definite (compact), Killing-normalised Casimir = 3/8 on the twelve coloured states
        kap,ki,_=casimir(der)
        self.assertTrue(all(kap[i][i]<0 for i in range(3)) and kap[0][0]*kap[1][1]>kap[0][1]**2)
        C=[[sum(ki[a][b]*mm(der[a],der[b])[i][j] for a in range(3) for b in range(3)) for j in range(14)] for i in range(14)]
        self.assertEqual(mm(C,C),[[Fr(3,8)*x for x in r] for r in C]); self.assertEqual(rank(C),12)
        # su(3) acting on N: Killing form of su(3) itself (as derivations of O), Casimir = 4/9 on the same twelve states
        _,ki3,_=casimir(su3)
        C3=[[sum(ki3[a][b]*mm(acts[a],acts[b])[i][j] for a in range(8) for b in range(8)) for j in range(14)] for i in range(14)]
        self.assertEqual(mm(C3,C3),[[Fr(4,9)*x for x in r] for r in C3]); self.assertEqual(rank(C3),12)
        self.assertEqual(rank(nullspace(C,14)+nullspace(C3,14)),2)

if __name__=="__main__": unittest.main()
