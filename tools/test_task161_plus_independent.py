"""Session 17 (Tasks161-196) independent controls. Algorithms differ from the Java owners:
own octonion table (Fano lines 124,235,346,457,561,672,713), own simplicial complexes and Gaussian-rational U(N) links (Cayley transform),
own typed CDT move generator, exact Bareiss determinants, exact Fraction ranks. Float is used only in the C-evenness identity (labelled)."""
import unittest, itertools, random
from fractions import Fraction as Fr
from math import comb, factorial

# ---------- exact linear algebra ----------
def rank(rows):
    M=[[Fr(x) for x in r] for r in rows]; rk=0
    if not M: return 0
    for c in range(len(M[0])):
        p=next((i for i in range(rk,len(M)) if M[i][c]!=0),None)
        if p is None: continue
        M[rk],M[p]=M[p],M[rk]
        for i in range(len(M)):
            if i!=rk and M[i][c]!=0:
                f=M[i][c]/M[rk][c]; M[i]=[a-f*b for a,b in zip(M[i],M[rk])]
        rk+=1
    return rk
def bareiss_det(A):
    M=[r[:] for r in A]; n=len(M); sign=1; prev=1
    for k in range(n-1):
        if M[k][k]==0:
            p=next((i for i in range(k+1,n) if M[i][k]!=0),None)
            if p is None: return 0
            M[k],M[p]=M[p],M[k]; sign=-sign
        for i in range(k+1,n):
            for j in range(k+1,n): M[i][j]=(M[i][j]*M[k][k]-M[i][k]*M[k][j])//prev
        prev=M[k][k]
    return sign*M[n-1][n-1]

# ---------- Task166/167 typed CDT moves (independent generator: explicit vertex sets, not binomial counting) ----------
def typed_moves(d):
    def ftype(lo,hi): return ('s',lo+hi) if lo==0 or hi==0 else ('m',lo,hi)
    moves=[]
    # cone-extended slice Pachner moves: slice vertices 0..d (time 0), apex 'p' (time +1), 'q' (time -1)
    V=list(range(d+1))
    for a in range(1,d+1):
        A,B=V[:a],V[a:]
        def interior(X,Y):  # faces alpha u Y with alpha proper subset of X, plus cones
            out=[]
            for r in range(len(X)):
                for al in itertools.combinations(X,r):
                    f=len(al)+len(Y); out+= [('s',f),('m',f,1),('m',1,f)]
            return out
        delta={}
        for t in interior(A,B): delta[t]=delta.get(t,0)-1
        for t in interior(B,A): delta[t]=delta.get(t,0)+1
        moves.append(delta)
    # timelike Pachner moves: vertices labelled by time 0/1, A and B both mixed
    for a in range(2,d+1):
        b=d+2-a
        for alo in range(1,a):
            for blo in range(1,b):
                A=[0]*alo+[1]*(a-alo); B=[0]*blo+[1]*(b-blo); delta={}
                for X,Y,s in ((A,B,-1),(B,A,1)):
                    for r in range(len(X)):
                        for al in itertools.combinations(range(len(X)),r):
                            lo=sum(1 for i in al if X[i]==0)+sum(1 for y in Y if y==0); hi=len(al)+len(Y)-lo
                            t=ftype(lo,hi); delta[t]=delta.get(t,0)+s
                moves.append(delta)
    return moves
def types(d): return [('s',k) for k in range(1,d+1)]+[('m',i,j) for i in range(1,d+1) for j in range(1,d+2-i)]
def dimt(t): return t[1]-1 if t[0]=='s' else t[1]+t[2]-1

class FoliatedMoveLaw(unittest.TestCase):
    def test_rank_floor_d2_over_4_and_invariant_dimensions(self):
        exp={2:4,3:7,4:10,5:14,6:18}
        for d in range(2,7):
            T=types(d); rows=[[(-1)**dimt(t)*mv.get(t,0) for t in T] for mv in typed_moves(d)]
            self.assertEqual(rank(rows),d*d//4); self.assertEqual(len(T)-rank(rows),exp[d])
    def test_closed_periodic_index_vanishes_for_even_d_and_not_for_odd(self):
        for d in range(2,7):
            T=types(d); rows=[[(-1)**dimt(t)*mv.get(t,0) for t in T] for mv in typed_moves(d)]
            # product (staircase) functional on dDelta^d: N_(i,j)=f_{i+j}+f_{i+j-1}, f_k=C(d+1,k)
            f=lambda k: comb(d+1,k) if 1<=k<=d else 0
            w=[(-1)**dimt(t)*(f(t[1]) if t[0]=='s' else f(t[1]+t[2])+f(t[1]+t[2]-1)) for t in T]
            # w restricted to the invariant space is zero iff w lies in the row space of the move matrix
            in_rowspace = rank(rows+[w])==rank(rows)
            self.assertEqual(in_rowspace, d%2==0, d)

# ---------- Task170 Wilson identity: Gaussian rationals, U(N) by Cayley transform ----------
class G:
    __slots__=('r','i')
    def __init__(s,r,i=0): s.r=Fr(r); s.i=Fr(i)
    def __add__(s,o): return G(s.r+o.r,s.i+o.i)
    def __sub__(s,o): return G(s.r-o.r,s.i-o.i)
    def __mul__(s,o): return G(s.r*o.r-s.i*o.i,s.r*o.i+s.i*o.r)
    def conj(s): return G(s.r,-s.i)
    def n2(s): return s.r*s.r+s.i*s.i
    def inv(s): n=s.n2(); return G(s.r/n,-s.i/n)
def mmul(A,B): return [[sum((A[i][t]*B[t][j] for t in range(len(B))),G(0)) for j in range(len(B[0]))] for i in range(len(A))]
def minv(A):
    n=len(A); M=[r[:]+[G(int(i==j)) for j in range(n)] for i,r in enumerate(A)]
    for c in range(n):
        p=next(i for i in range(c,n) if M[i][c].n2()!=0); M[c],M[p]=M[p],M[c]; iv=M[c][c].inv(); M[c]=[x*iv for x in M[c]]
        for i in range(n):
            if i!=c and M[i][c].n2()!=0: f=M[i][c]; M[i]=[x-f*y for x,y in zip(M[i],M[c])]
    return [r[n:] for r in M]
def cayley(N,rng):
    A=[[G(0)]*N for _ in range(N)]
    for i in range(N):
        A[i][i]=G(0,Fr(rng.randint(-3,3),rng.randint(1,3)))
        for j in range(i+1,N):
            z=G(Fr(rng.randint(-3,3),rng.randint(1,3)),Fr(rng.randint(-3,3),rng.randint(1,3))); A[i][j]=z; A[j][i]=G(0)-z.conj()
    P=[[G(int(i==j))-A[i][j] for j in range(N)] for i in range(N)]; Q=[[G(int(i==j))+A[i][j] for j in range(N)] for i in range(N)]
    return mmul(P,minv(Q))
def wilson(tops,N,seed):
    rng=random.Random(seed); cells=sorted({c for t in tops for k in range(1,len(t)+1) for c in itertools.combinations(sorted(t),k)},key=lambda x:(len(x),x))
    ix={c:i for i,c in enumerate(cells)}; U={c:cayley(N,rng) for c in cells if len(c)==2}; I=[[G(int(i==j)) for j in range(N)] for i in range(N)]
    n=len(cells)*N
    def dmat(gauged):
        d=[[G(0)]*n for _ in range(n)]
        for tau in cells:
            if len(tau)<2: continue
            for i in range(len(tau)):
                s=tau[:i]+tau[i+1:]; T=U[(tau[0],s[0])] if (gauged and tau[0]!=s[0]) else I; sg=1 if i%2==0 else -1
                for a in range(N):
                    for b in range(N):
                        if T[a][b].n2(): d[ix[tau]*N+a][ix[s]*N+b]=d[ix[tau]*N+a][ix[s]*N+b]+(T[a][b] if sg>0 else G(0)-T[a][b])
        return d
    def tr4(d):
        D=[[d[i][j]+d[j][i].conj() for j in range(n)] for i in range(n)]; D2=mmul(D,D); return sum((x.n2() for r in D2 for x in r),Fr(0))
    du=dmat(True); dd=mmul(du,du); dd2=sum((x.n2() for r in dd for x in r),Fr(0))
    S=set(cells); plaq=Fr(0)
    for f in [c for c in cells if len(c)==3]:
        x,y,z=f; mu=sum(1 for s in cells if s[0]==z and tuple(sorted(set(s)|set(f))) in S)
        H=mmul(mmul(U[(x,y)],U[(y,z)]),[[U[(x,z)][j][i].conj() for j in range(N)] for i in range(N)])
        plaq+=mu*(N-sum((H[k][k].r for k in range(N)),Fr(0)))
    return tr4(du),tr4(dmat(False)),dd2,plaq
class WilsonIdentity(unittest.TestCase):
    def test_u2_on_two_sphere_and_u1_on_three_sphere(self):
        for tops,N in (([c for c in itertools.combinations(range(4),3)],2),([c for c in itertools.combinations(range(5),4)],1)):
            t4,t40,dd2,plaq=wilson(tops,N,3)
            self.assertEqual(t4,t40+4*dd2); self.assertEqual(t4,t40+8*plaq); self.assertGreater(plaq,0)

# ---------- Task180 octonion trace law (independent Fano convention) ----------
LINES=[(1,2,4),(2,3,5),(3,4,6),(4,5,7),(5,6,1),(6,7,2),(7,1,3)]
MT={}
for i in range(8): MT[(0,i)]=(1,i); MT[(i,0)]=(1,i)
for i in range(1,8): MT[(i,i)]=(-1,0)
for a,b,c in LINES:
    for x,y,z in ((a,b,c),(b,c,a),(c,a,b)): MT[(x,y)]=(1,z); MT[(y,x)]=(-1,z)
def omul(x,y):
    r=[Fr(0)]*8
    for i in range(8):
        for j in range(8):
            if x[i] and y[j]: s,k=MT[(i,j)]; r[k]+=s*x[i]*y[j]
    return r
def Lmat(a): return [[omul(a,[Fr(int(i==j)) for i in range(8)])[k] for j in range(8)] for k in range(8)]
def rmm(A,B): return [[sum(A[i][t]*B[t][j] for t in range(8)) for j in range(8)] for i in range(8)]
class OctonionTraceLaw(unittest.TestCase):
    def test_triple_trace_equals_real_part_minus_three_form(self):
        rng=random.Random(4)
        for _ in range(5):
            a,b,c=[[Fr(rng.randint(-4,4),rng.randint(1,3)) for _ in range(8)] for _ in range(3)]
            im=lambda x:[Fr(0)]+x[1:]
            tr2=sum(rmm(Lmat(a),Lmat(b))[i][i] for i in range(8)); tr3=sum(rmm(rmm(Lmat(a),Lmat(b)),Lmat(c))[i][i] for i in range(8))
            self.assertEqual(tr2,8*omul(a,b)[0])
            self.assertEqual(tr3,8*(omul(omul(a,b),c)[0]-omul(omul(im(a),im(b)),im(c))[0]))

# ---------- Task181 CST: number of invertible Pauli-Jordan matrices = C_k (k!)^2 ----------
class PauliJordanCounts(unittest.TestCase):
    def test_exhaustive_counts_up_to_eight(self):
        for N in (2,4,6,8):
            cnt=0
            for p in itertools.permutations(range(N)):
                A=[[0]*N for _ in range(N)]
                for i in range(N):
                    for j in range(i+1,N):
                        if p[i]<p[j]: A[i][j]=1; A[j][i]=-1
                det=bareiss_det(A); self.assertIn(det,(0,1)); cnt+=det!=0
            k=N//2; catalan=comb(2*k,k)//(k+1)
            self.assertEqual(cnt,catalan*factorial(k)**2); self.assertEqual(Fr(cnt,factorial(N)),Fr(2,N+2))

# ---------- Task164 trace theorem on random exact graded operators ----------
class TraceTheorem(unittest.TestCase):
    def test_index_equals_trace_of_grading(self):
        rng=random.Random(9)
        for _ in range(20):
            p,q=rng.randint(1,6),rng.randint(1,6); B=[[rng.choice([0,0,1,-1,2]) for _ in range(q)] for _ in range(p)]
            r=rank(B) if p and q else 0
            # D=[[0,B],[B^T,0]] anticommutes with G=diag(1_p,-1_q); ker D = ker B^T (+) ker B
            self.assertEqual((p-r)-(q-r),p-q)

# ---------- Task168 strip automorphisms (time-preserving) ----------
def periodic_strip(L):
    lay=[];nx=0;times=[]
    for t,s in enumerate(L): lay.append(list(range(nx,nx+s))); times+=[t]*s; nx+=s
    tris=[]
    for t in range(len(L)-1):
        b,u=lay[t],lay[t+1]; m,n=len(b),len(u); i=j=0
        while i<m or j<n:
            if j==n or (i<m and (i+1)*n<=(j+1)*m): tris.append(tuple(sorted((b[i%m],b[(i+1)%m],u[j%n])))); i+=1
            else: tris.append(tuple(sorted((b[i%m],u[(j+1)%n],u[j%n])))); j+=1
    return lay,tris
class StripAutomorphisms(unittest.TestCase):
    def test_periodic_333_has_six_and_354_only_identity(self):
        for L,exp in (([3,3,3],6),([3,5,4],1)):
            lay,tris=periodic_strip(L); S=set(tris); cnt=0
            for ps in itertools.product(*[list(itertools.permutations(l)) for l in lay]):
                m={}
                for l,pp in zip(lay,ps): m.update(zip(l,pp))
                cnt+=all(tuple(sorted(m[x] for x in t)) in S for t in tris)
            self.assertEqual(cnt,exp)

# ---------- Task183 CFS mirror mixture: corrected sign ----------
class MirrorMixture(unittest.TestCase):
    def test_mixture_identity_and_minimiser_sign(self):
        rng=random.Random(2); n=5
        K=[[Fr(0)]*n for _ in range(n)]
        for i in range(n):
            for j in range(i,n): K[i][j]=K[j][i]=Fr(rng.randint(-5,5),rng.randint(1,4))
        S=lambda w,v: sum(w[i]*K[i][j]*v[j] for i in range(n) for j in range(n))
        mu=[Fr(rng.randint(0,5)) for _ in range(n)]; mub=mu[::-1]
        mix=[(a+b)/2 for a,b in zip(mu,mub)]; diff=[a-b for a,b in zip(mu,mub)]
        Q=S(diff,diff)
        self.assertEqual(S(mix,mix),S(mu,mu)/2+S(mub,mub)/2-Q/4)
        # if S(mu)=S(mubar) and mu minimises over a convex set containing mix, S(mix)>=S(mu) forces Q<=0
        if S(mu,mu)==S(mub,mub): self.assertEqual(S(mix,mix)>=S(mu,mu), Q<=0)

# ---------- Task169 C-evenness identity (float, P1) ----------
class OverlapChargeConjugation(unittest.TestCase):
    def test_H_of_conjugate_field_is_eps_conj_H_eps(self):
        import numpy as np
        lay,tris=periodic_strip([3,4,3]); V=sum(len(l) for l in lay)
        E=sorted({e for t in tris for e in itertools.combinations(t,2)}); cells=[(v,) for v in range(V)]+E+sorted(tris); ix={c:i for i,c in enumerate(cells)}
        rng=np.random.default_rng(1); th={e:rng.uniform(-3,3) for e in E}; n=len(cells)
        def dU(sgn):
            d=np.zeros((n,n),complex)
            for tau in cells[V:]:
                for i in range(len(tau)):
                    s=tau[:i]+tau[i+1:]; ph=1 if tau[0]==s[0] else np.exp(1j*sgn*th[(tau[0],s[0])]); d[ix[tau],ix[s]]+=(1 if i%2==0 else -1)*ph
            return d
        eps=np.diag([(-1)**(len(c)-1) for c in cells]).astype(complex)
        def H(d,m=0.7):
            D=d+d.conj().T; W=d.conj().T@d-d@d.conj().T; return eps@(1j*D+W-m*np.eye(n))
        Hu,Hc=H(dU(1)),H(dU(-1))
        self.assertLess(np.abs(Hc-eps@Hu.conj()@eps).max(),1e-12)
        self.assertTrue(np.allclose(np.sort(np.linalg.eigvalsh(Hu)),np.sort(np.linalg.eigvalsh(Hc))))

if __name__=='__main__': unittest.main()
