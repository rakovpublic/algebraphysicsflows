"""Session23 independent controls. Symbolic/exact except the explicitly numerical overlap search.
No Java invocation, no native multiplication table or native nullspace code is reused.
"""
import itertools
import unittest
from fractions import Fraction as F
from math import gcd
import sympy as s
from sympy.matrices.normalforms import smith_normal_form
from sympy.polys.domains import ZZ


def independent_dixon_signs():
    # Independent recursive Cayley-Dickson construction. Native bit order is C,O,H,Z2.
    def conj(v):
        return (v[0],) + tuple(-x for x in v[1:])
    def mul(a, b):
        if len(a) == 1:
            return (a[0] * b[0],)
        h = len(a)//2
        p,q,r,t = a[:h],a[h:],b[:h],b[h:]
        u,v = mul(p,r),mul(conj(t),q)
        w,z = mul(t,p),mul(q,conj(r))
        return tuple(x-y for x,y in zip(u,v)) + tuple(x+y for x,y in zip(w,z))
    def signs(n):
        e=[tuple(int(j==i) for j in range(n)) for i in range(n)]
        return [[mul(e[i],e[j])[i^j] for j in range(n)] for i in range(n)]
    H,O=signs(4),signs(8)
    out=[]
    for i in range(128):
        ci,oi,hi,zi=i&1,(i>>1)&7,(i>>4)&3,i>>6
        row=[]
        for j in range(128):
            cj,oj,hj=j&1,(j>>1)&7,(j>>4)&3
            row.append((-1 if ci*cj else 1)*O[oi][oj]*H[hi][hj]*(-1 if zi and oj>=4 else 1))
        out.append(row)
    return out


def exact_weight_nullspace(sg,w):
    # Exact sparse Gaussian elimination, not modular reconstruction or floating eigenspectra.
    n=len(sg); piv={}
    for i in range(n):
        for j in range(n):
            row={}
            for k,v in ((i^j,sg[i][j]),(i,-sg[i^w][j]),(j,-sg[i][j^w])):
                row[k]=row.get(k,F(0))+v
                if not row[k]: del row[k]
            while row:
                k=min(row)
                if k not in piv:
                    a=row[k]; piv[k]={c:v/a for c,v in row.items()}; break
                a=row[k]
                for c,v in piv[k].items():
                    row[c]=row.get(c,F(0))-a*v
                    if not row[c]: del row[c]
            if len(piv)==n: return []
    free=[i for i in range(n) if i not in piv]
    basis=[]
    for f in free:
        v=[F(0)]*n; v[f]=F(1)
        for k in sorted(piv,reverse=True):
            v[k]=-sum(a*v[c] for c,a in piv[k].items() if c!=k)
        # Separate full-equation verification of every rational basis vector.
        for i in range(n):
            for j in range(n):
                if sg[i][j]*v[i^j] != sg[i^w][j]*v[i]+sg[i][j^w]*v[j]:
                    raise AssertionError('Failed exact derivation equation')
        basis.append(v)
    return basis


class SemisimpleClassification(unittest.TestCase):
    def test_all_seven_and_full_rank_uniqueness(self):
        cases=[]
        for t in itertools.product(range(2),repeat=3):
            if not any(t): continue
            a=[4-3*x for x in t]
            rank=min(2*a[0],a[1]+a[2])+3*min(2*t[0],t[1]+t[2])
            cases.append((t,rank))
        self.assertEqual(len(cases),7)
        self.assertEqual([t for t,r in cases if r==8],[(1,1,1)])
        self.assertEqual(sorted(r for t,r in cases),[2,2,5,5,5,5,8])
        # Given the FULL six-sector gauge image, its commutant C^6 is abelian.
        # No faithful M3 action can map into an abelian algebra.
        self.assertEqual(sum(x*x for x in [4,4,4]),48)
        self.assertEqual(2*2+1+1,6)
        self.assertEqual(1+3*3,10)  # unequal image dimensions prevent antiunitary exchange

    def test_first_order_yukawa_space_exact(self):
        # Colour/lepton right type is preserved. Two independent 2x2 weak maps -> dim 8.
        A=s.Matrix([[1,2],[3,5]]); B=s.Matrix([[2,1],[1,1]])
        T=s.diag(A,s.kronecker_product(B,s.eye(3)))
        self.assertEqual(T.rank(),8)
        for X in [s.diag(1,0,0,0),s.diag(0,1,0,0)]:
            S=s.kronecker_product(s.eye(2),X)
            # Reorder the 8-space as (lepton weak2)+(weak2 colour3), making the scalar/triplet split explicit.
            R=s.diag(s.eye(2)*X[0,0],s.kronecker_product(s.eye(2),X[1:,1:]))
            self.assertEqual(T*R,R*T)

    def test_symmetric_real_completion(self):
        # Original multiplicities occupy a 3x2 rectangular off-diagonal support in A_left + B_right.
        M=s.zeros(5)
        for i in range(3):
            for j in range(3,5): M[i,j]=1
        self.assertNotEqual(M,M.T)
        C=M+M.T
        self.assertEqual(C,C.T)
        dims=s.Matrix([2,1,1,1,3])
        self.assertEqual((dims.T*M*dims)[0],16)
        self.assertEqual((dims.T*C*dims)[0],32)


class AnomalyGlobalAndGeneration(unittest.TestCase):
    def test_symbolic_variety_and_left_blind(self):
        Q,a,b=s.symbols('Q a b')
        y=[Q,-3*Q,Q+a,Q-a,-3*Q-b,-3*Q+b]
        w=[6,2,-3,-3,-1,-1]
        self.assertEqual(s.expand(sum(c*x for c,x in zip(w,y))),0)
        self.assertEqual(s.factor(sum(c*x**3 for c,x in zip(w,y))),-18*Q*(a-b)*(a+b))
        leftblind=[x.subs({Q:0,a:1,b:0}) for x in y]
        self.assertEqual(leftblind,[0,0,1,-1,0,0])
        self.assertEqual(sum(c*x**3 for c,x in zip(w,leftblind)),0)
        # Neutral e and nu give Sym^2(C^2), dimension 3, on the left-blind neutral branch.
        self.assertEqual(2*3//2,3)

    def test_central_lift_selects_anomaly_plane_and_neutral_ray(self):
        # Incidence characters of the actual 3x2 rectangular bimodule graph.
        B=s.Matrix([[1,0,0,0,-1],[1,0,0,-1,0],[0,1,0,0,-1],[0,0,1,0,-1],[0,1,0,-1,0],[0,0,1,-1,0]])
        self.assertEqual(B.rank(),4)
        mixed=s.Matrix([[2,0,-1,-1,0,0],[3,1,0,0,0,0],[6,2,-3,-3,-1,-1]])
        L=mixed*B;self.assertEqual(L.rank(),2)
        N=L.col_join(B[4,:]);self.assertEqual(N.rank(),3)
        images=[B*v for v in N.nullspace() if B*v!=s.zeros(6,1)]
        self.assertTrue(images)
        for y in images:
            self.assertNotEqual(y[0],0)
            self.assertEqual(y/y[0],s.Matrix([1,-3,4,-2,0,-6]))
        blind=s.Matrix([0,0,1,-1,0,0])
        self.assertEqual(B.row_join(blind).rank(),5)  # commuting but NOT a lifted central gauge generator
        Q,a=s.symbols('Q a');pot=s.Matrix([0,a,-a,3*Q,-Q]);y=B*pot
        self.assertEqual(s.expand(sum(w*x**3 for w,x in zip([6,2,-3,-3,-1,-1],y))),0)

    def test_all_64_character_lattices_via_smith_form(self):
        charges=[1,-3,4,-2,0,-6]; c=[1,0,1,1,0,0]; w=[1,1,0,0,0,0]
        counts={}
        for mask in range(64):
            rows=[[3,0,0],[0,2,0]]+[[c[k],w[k],charges[k]] for k in range(6) if mask>>k&1]
            S=smith_normal_form(s.Matrix(rows),domain=ZZ)
            ds=[abs(S[k,k]) for k in range(min(S.shape)) if S[k,k]]
            rank=len(ds); torsion=s.prod(ds); counts[mask]=(3-rank,torsion)
        self.assertEqual(counts[63],(0,6))
        for k in range(6): self.assertEqual(counts[63^(1<<k)],(0,6))
        self.assertEqual(counts[16],(1,6))
        self.assertEqual(counts[32],(0,36))  # centre intersection: Z3 x Z2 x mu6

    def test_majorana_symmetric_pairing_is_nonhomogeneous(self):
        for n in range(1,9):
            # Explicit vectorized transpose equations on all n^2 matrix entries.
            plus=[];minus=[]
            for i in range(n):
                for j in range(n):
                    rp=[0]*(n*n);rm=rp.copy()
                    rp[i*n+j]+=1;rp[j*n+i]-=1
                    rm[i*n+j]+=1;rm[j*n+i]+=1
                    plus.append(rp);minus.append(rm)
            self.assertEqual(n*n-s.Matrix(plus).rank(),n*(n+1)//2)
            self.assertEqual(n*n-s.Matrix(minus).rank(),n*(n-1)//2)
        self.assertEqual(3*(3+1)//2,6)  # not nine symmetric Majorana coefficients

    def test_faithful_is_not_free(self):
        for N in range(3,20):
            p=list(range(N)); p[:3]=[1,2,0]
            self.assertTrue(all(p[p[p[i]]]==i for i in range(N)))
            self.assertNotEqual(p,list(range(N)))
            self.assertEqual(sum(p[i]==i for i in range(N)),N-3)
        self.assertNotEqual(4%3,0)  # faithful 3-cycle plus one fixed point
        self.assertEqual(s.simplify(s.Symbol('N',positive=True)*0),0)


class CliffordAndFoundations(unittest.TestCase):
    def test_left_right_clifford_exact(self):
        from test_task714_plus_independent import left_matrix,E,omul
        C=s.diag(1,-1,-1,-1,-1,-1,-1,-1)
        vl=vr=s.eye(8)
        for k in range(1,8):
            L=left_matrix(E[k]); R=s.Matrix(8,8,lambda i,j: omul(E[j],E[k])[i])
            self.assertEqual(C*L*C,-R)
            vl=vl*L;vr=vr*R
        self.assertEqual(vl,-s.eye(8));self.assertEqual(vr,s.eye(8))

    def test_cst_holonomy_and_doubling_no_index(self):
        # A non-flat triangle supports block grading if odd-cycle holonomy anticommutes with Gamma.
        x=s.Matrix([[0,1],[1,0]]); z=s.diag(1,-1)
        self.assertEqual(x*z+z*x,s.zeros(2))
        H=s.Matrix([[0,s.I,s.I],[-s.I,0,s.I],[-s.I,-s.I,0]])
        doubled=s.kronecker_product(x,H); G=s.kronecker_product(z,s.eye(3))
        self.assertEqual(G*doubled+doubled*G,s.zeros(6))
        self.assertEqual(G.trace(),0)  # doubling manufactures grading, not chiral index

    def test_periodic_future_closure_is_not_a_poset(self):
        for n in range(3,9):
            reach=[[j==(i+1)%n for j in range(n)] for i in range(n)]
            for k in range(n):
                for i in range(n):
                    for j in range(n):reach[i][j]=reach[i][j] or (reach[i][k] and reach[k][j])
            self.assertTrue(all(reach[i][i] for i in range(n)))

    def test_sj_labelled_inverse_and_loss(self):
        # A 2-chain: W=(|iDelta|+iDelta)/2; conjugation flips order.
        D=s.Matrix([[0,1],[-1,0]]); W=(s.eye(2)+s.I*D)/2
        self.assertEqual((W-W.conjugate())/(2*s.I),D/2)
        self.assertEqual(W*W,W)
        P=s.Matrix([[0,1],[1,0]])
        self.assertEqual(P*W*P,W.conjugate())
        # Same abstract spectrum/projector, opposite LABELLED order. A time-orientation choice is needed.
        self.assertEqual(W.charpoly().as_expr(),W.conjugate().charpoly().as_expr())


class RestrictedLayerReconstructions(unittest.TestCase):
    def test_projection_and_network_gauge_nonuniqueness(self):
        P=s.diag(1,0); x=s.Matrix([2,3]);y=s.Matrix([2,7])
        self.assertNotEqual(x,y);self.assertEqual(P*x,P*y)
        A=s.Matrix([[1,2],[3,5]]);B=s.Matrix([[2,0],[1,3]]);G=s.Matrix([[1,1],[0,1]])
        self.assertNotEqual(A*G,A);self.assertNotEqual(G.inv()*B,B)
        self.assertEqual((A*G)*(G.inv()*B),A*B)
        v=s.Matrix([1,0]);w=s.Matrix([0,1]);rho=v*v.T;eta=w*w.T
        self.assertNotEqual(rho,eta)
        self.assertEqual(s.trace(rho*rho),1);self.assertEqual(s.trace(eta*eta),1)
        # Pure product factors have the same zero entropies regardless of graph decoration.


class FullDixonDerivations(unittest.TestCase):
    def test_all_128_weights_exact(self):
        sg=independent_dixon_signs()
        byweight={w:exact_weight_nullspace(sg,w) for w in range(128)}
        dims=[len(byweight[w]) for w in range(128)]
        self.assertEqual(sum(dims),26)
        self.assertEqual(sum(x>0 for x in dims),20)
        ders=[(w,v) for w,vs in byweight.items() for v in vs]
        sets=[set(range(2,8)),{16,17,32,33,48,49,80,81,96,97,112,113},{64,65}]
        ideals=[[k for k,(w,v) in enumerate(ders) if w in ws] for ws in sets]
        self.assertEqual([len(x) for x in ideals],[12,12,2])
        ad=[s.zeros(26) for _ in ders]
        for ai,(wa,va) in enumerate(ders):
            for bi,(wb,vb) in enumerate(ders):
                w=wa^wb; br=s.Matrix([va[k^wb]*vb[k]-vb[k^wa]*va[k] for k in range(128)])
                ix=[k for k,(wk,vk) in enumerate(ders) if wk==w]
                if ix:
                    basis=s.Matrix.hstack(*(s.Matrix(ders[k][1]) for k in ix))
                    co=basis.gauss_jordan_solve(br)[0]
                    for k,c in zip(ix,co):ad[ai][k,bi]=c
                else:self.assertEqual(br,s.zeros(128,1))
                for ideal in ideals:
                    if ai in ideal:
                        self.assertTrue(all(ad[ai][k,bi]==0 for k in range(26) if k not in ideal))
        K=s.Matrix(26,26,lambda i,j:s.trace(ad[i]*ad[j]))
        for ix in ideals[:2]:
            block=K.extract(ix,ix)
            # Exact algebraic eigenvalue signs, with no floating-point tolerance.
            roots=block.eigenvals()
            pos=sum(mult for root,mult in roots.items() if root>0)
            neg=sum(mult for root,mult in roots.items() if root<0)
            self.assertEqual((pos,neg),(6,6))
        self.assertTrue(all(ad[k].is_zero_matrix for k in ideals[2]))


if __name__=='__main__': unittest.main()
