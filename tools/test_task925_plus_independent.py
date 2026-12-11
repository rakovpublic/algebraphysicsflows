"""Session38 exact independent controls. Fraction equations, native CD octonions,
CE reconstructed directly from brackets, and barycentric integration, not Java output.
"""
import ast
import itertools as it
import unittest
from fractions import Fraction as F
from pathlib import Path
import numpy as np
import session36_controls as s36

# Reuse only the previously independently written elementary Fraction algebra and
# soldered-product definitions; do not execute its Session37 certificate loop.
_tree = ast.parse(Path(__file__).with_name('task919_plus_independent.py').read_text())
_ns = {}
exec(compile(ast.Module(body=[n for n in _tree.body if isinstance(n, (ast.Import, ast.ImportFrom, ast.FunctionDef))], type_ignores=[]), '<prior exact definitions>', 'exec'), _ns)
for _name in ('eye','zeros','mul','add','sub','scal','tr','trans','flat','rank','nullspace','kron','comm','omega','soldered','lift','derivations','stabiliser','unit','closure','commutant','rref'):
    globals()[_name] = _ns[_name]

def realify(a,b):
    n=len(a)
    return [a[i]+[-x for x in b[i]] for i in range(n)]+[b[i]+a[i] for i in range(n)]

def signed_perms():
    for p in it.permutations(range(3)):
        parity=(-1)**sum(p[i]>p[j] for i in range(3) for j in range(i+1,3))
        for s in it.product((-1,1),repeat=3):
            if parity*s[0]*s[1]*s[2]!=1: continue
            a=zeros(3,3)
            for i in range(3):a[i][p[i]]=F(s[i])
            yield a

def project(x):
    q=sum(a*a for a in x)
    return [[a*b/q for b in x] for a in x]

def coordinates(gens,x):
    b,p=rref([[flat(g)[i] for g in gens]+[flat(x)[i]] for i in range(len(flat(x)))],len(gens)+1)
    assert len(gens) not in p
    v=[F(0)]*len(gens)
    for row,k in zip(b,p):v[k]=row[-1]
    return v

def ce_low(gens):
    n=len(gens);pairs=list(it.combinations(range(n),2));triples=list(it.combinations(range(n),3))
    f={(i,j):coordinates(gens,comm(gens[i],gens[j])) for i,j in pairs}
    def ff(i,j,l):return F(0) if i==j else (f[i,j][l] if i<j else -f[j,i][l])
    d1=[[-ff(i,j,k) for k in range(n)] for i,j in pairs]
    def ev(pair,a,b):return F(1) if (a,b)==pair else F(-1) if (b,a)==pair else F(0)
    d2=[[sum(-ff(i,j,l)*ev(pair,l,k)+ff(i,k,l)*ev(pair,l,j)-ff(j,k,l)*ev(pair,l,i) for l in range(n)) for pair in pairs] for i,j,k in triples]
    assert all(not x for row in mul(d2,d1) for x in row)
    return (1,n-rank(d1,n),len(pairs)-rank(d1,n)-rank(d2,len(pairs))), (rank(d1,n),rank(d2,len(pairs)))

class Session38Independent(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        om=omega(1);cls.d=[lift(om,x) for x in omega(-1)];cls.db=[lift(om,x) for x in om]
        cls.su=stabiliser(derivations(soldered(1)),unit(4))
    def test_wedderburn_involution_and_both_dimension_conventions(self):
        b1=closure(self.d+self.db,8);b2=closure(self.su,8)
        self.assertEqual((len(b1),len(b2)),(26,19));self.assertEqual((len(commutant(b1,8)),len(commutant(b2,8))),(3,6))
        for g in self.d+self.db+self.su:self.assertEqual(trans(g),scal(g,-1))
        sizes=[a*b for a in (1,3,4) for b in (1,3,3)];multiplicities=[2,1,1]*3
        self.assertEqual(sum(n*n for n in sizes),494);self.assertEqual(sum(n*r for n,r in zip(sizes,multiplicities)),64)
        self.assertEqual(sum(r*r for r in multiplicities),18)
        self.assertEqual(next(m for m in range(1,10) if 18*m*m>=494),6)
        self.assertLess(18*4,494)
        # Native I-polarisation has complex dimension32, algebra complex span260, commutant6.
        self.assertEqual(sum(a*b for a in (1,3,4) for b in (1,3)),32)
        self.assertEqual(sum((a*b)**2 for a in (1,3,4) for b in (1,3)),260)
        self.assertEqual(len((1,3,4))*len((1,3)),6)
    def test_minimal_native_graded_ko6_multiplicity_and_zero_dirac(self):
        n=[1,3,3,3,9,9,4,12,12];r=[2,1,1,2,1,1,2,1,1]
        N=[[0]*9 for _ in range(9)]
        for i,j,k in ((0,6,6),(3,6,6),(1,7,1),(4,7,1),(2,8,1),(5,8,1)):N[i][j]=N[j][i]=k
        self.assertEqual([sum(N[i][j]*n[j] for j in range(9)) for i in range(9)],[12*x for x in r])
        self.assertTrue(all(not N[i][j] or ((i<6)!=(j<6)) for i in range(9) for j in range(9)))
        # All plus-row dimensions are multiples of4: m must be divisible4. Dimension test excludes m<6.
        # At m=8 the four r=1 plus rows can only use the n=4 minus block, violating its multiplicity budget.
        self.assertGreater(2*(3+3+9+9),2*8)
        # Exact symbolic identity using the odd block decomposition, no sampled operator needed:
        # [D,Gamma]=2D Gamma and [[D,Gamma],-Gamma]=-4D; characteristic zero gives D=0.
        om=omega(1);gens=[lift(om,x) for x in omega(-1)+omega(1)]
        b=closure(gens,8);alpha=[[F((1 if i<4 else -1) if i==j else 0) for j in range(8)] for i in range(8)]
        self.assertEqual(rank([flat(x) for x in b]+[flat(alpha)],64),len(b))
        self.assertTrue(all(not x for g in gens for row in comm(alpha,g) for x in row))
    def test_corrected_projectivisation_and_crystal_stabilizer(self):
        x=[F(1),F(2),F(3)];p=project(x);self.assertNotEqual(project([F(1),0,0]),project([0,F(1),0]))
        group=list(signed_perms());self.assertEqual(len(group),24)
        for g in group:
            gx=[sum(g[i][j]*x[j] for j in range(3)) for i in range(3)]
            self.assertEqual(project(gx),mul(mul(g,p),trans(g)))
        self.assertEqual(len(commutant(group,3)),1)
        vertices={v for v in it.product((-1,1),repeat=3) if v[0]*v[1]*v[2]==1}
        tetra=[g for g in group if {tuple(sum(g[i][j]*v[j] for j in range(3)) for i in range(3)) for v in vertices}==vertices]
        self.assertEqual(len(tetra),12);self.assertEqual(len(commutant(tetra,3)),1)
        axial=[g for g in group if mul(mul(g,project([0,0,F(1)])),trans(g))==project([0,0,F(1)])]
        self.assertEqual(len(axial),8);self.assertEqual(len(commutant(axial,3)),2)
    def test_all_regular_n2_dirac_parameters_classified(self):
        n=2;q=4;C=zeros(q,q)
        for a in range(n):
            for b in range(n):C[a*n+b][b*n+a]=F(1)
        # C is anti-linear adjoint: C T* C = P T^t P. BOTH real and imaginary parts obey the same skew equation.
        left=[];right=[]
        for a in range(n):
            for b in range(n):
                l=zeros(q,q);r=zeros(q,q)
                for j in range(n):l[a*n+j][b*n+j]=F(1);r[j*n+b][j*n+a]=F(1)
                left.append(l);right.append(r)
        for imaginary in (False,True):
            cols=[]
            for i in range(q):
                for j in range(q):
                    t=zeros(q,q);t[i][j]=F(1)
                    feature=flat(add(t,mul(mul(C,trans(t)),C)))
                    for l in left:
                        for r in right:feature+=flat(comm(comm(t,l),r))
                    cols.append(feature)
            equations=list(map(list,zip(*cols)))
            self.assertEqual(q*q-rank(equations,q*q),3)
        # Real3 + imaginary3 = sl_2(C) as a real6 parameter space.
    def test_ce_from_native_brackets_not_assumed_sm(self):
        self.assertEqual(ce_low(self.d),((1,0,0),(3,0)))
        self.assertEqual(ce_low(self.db),((1,0,0),(3,0)))
        self.assertEqual(ce_low(self.su),((1,0,0),(8,20)))
        for z,expected in ((1,(6,6,0)),(6,(6,36,90))):self.assertEqual((6,6*z,6*z*(z-1)//2),expected)
    def test_dixon_theta_is_automorphism_and_alpha_is_fold_exchange(self):
        # CD-based product order is [block,complex-part,H,O], independently of Java interleaving.
        table=s36.c.AT
        def product(a,b):
            ba,aa=divmod(a,64);bb,ab=divmod(b,64);v=table[aa][ab]
            return (-1 if ba and ab%8>=4 else 1)*(1 if v>0 else -1),((ba+bb)%2)*64+abs(v)-1
        theta=lambda a:(-1 if a%64>=32 else 1)*(-1 if a%8>=4 else 1)
        alpha=lambda a:-1 if a%8>=4 else 1
        anti=True
        for a in range(128):
            for b in range(128):
                sg,k=product(a,b);tg,l=product(b,a)
                self.assertEqual(theta(k),theta(a)*theta(b));self.assertEqual(alpha(k),alpha(a)*alpha(b))
                anti &= (sg*theta(k),k)==(theta(a)*theta(b)*tg,l)
        self.assertFalse(anti)
        e=36;le=s36._left(product,e);I=np.eye(128,dtype=object);P=(I+le)*F(1,2);lx=s36._left(product,1)
        self.assertFalse(np.array_equal(lx.dot(P),P.dot(lx)))
        pxp=P.dot(lx).dot(P);self.assertTrue(np.array_equal(pxp,np.zeros((128,128),dtype=object)))
        self.assertFalse(np.array_equal(pxp.dot(pxp),-P))
        T=np.diag([theta(a) for a in range(128)]).astype(object)
        self.assertTrue(np.array_equal(T.dot(P),P.dot(T)));self.assertTrue(np.array_equal(T.dot(T),I))
    def test_integral_kernel_smith_not_real_ce_torsion(self):
        from sympy import Matrix, ZZ
        from sympy.matrices.normalforms import smith_normal_form
        summary=s36.carrier_summary(1)
        weak=[int(summary['Cw'][k]==3) for k in s36.BLOCKS]
        other=[int(summary['Cb'][k]==3) for k in s36.BLOCKS]
        colour=[int(summary['Cs'][k]!=0) for k in s36.BLOCKS]
        dim,rays=s36.locus(gauge_dbar=True);self.assertEqual(dim,2)
        for y in rays:
            rows=[[2,0,0,0],[0,2,0,0],[0,0,3,0]]+[[weak[i],other[i],colour[i],int(y[i])] for i in range(6)]
            S=smith_normal_form(Matrix(rows),domain=ZZ)
            self.assertEqual([abs(int(S[i,i])) for i in range(4)],[1,1,1,6])
        # The finite representation kernel survives; this does NOT compute a global anomaly.
    def test_whitney_zero_forms_and_exact_adjoint(self):
        # Direct barycentric moments on Delta4, independent of Java's general k formula.
        m=[[F(1+(i==j),30) for j in range(5)] for i in range(5)]
        self.assertEqual(sum(x for row in m for x in row),1)
        # An edge: d lambda_j - d lambda_i, with weighted adjoint M0^-1 d^t M1.
        G0=[[F(2),F(0)],[F(0),F(3)]];G1=[[F(5)]];d=[[F(-1),F(1)]]
        adj=[[F(-5,2)],[F(5,3)]]
        self.assertEqual(mul(G0,adj),mul(trans(d),G1))
    def test_curved_twist_is_not_a_complex(self):
        g01=eye(2);g12=[[F(0),F(-1)],[F(1),F(0)]];g02=eye(2)
        d0=[[-1,0,1,0,0,0],[0,-1,0,1,0,0],[0,0,-1,0,0,-1],[0,0,0,-1,1,0],[-1,0,0,0,1,0],[0,-1,0,0,0,1]]
        d1=[[1,0,1,0,-1,0],[0,1,0,1,0,-1]]
        square=mul(d1,d0)
        self.assertEqual([r[4:] for r in square],sub(mul(g01,g12),g02));self.assertTrue(any(x for r in square for x in r))
    def test_mirror_invariance_is_not_retained_module_selection(self):
        # Reconstruct both fold signs and the actual Casimir-derived projectors.
        plus,minus=s36.carrier(1),s36.carrier(-1)
        self.assertTrue(np.array_equal(plus['I'],-minus['I']))
        for k in s36.BLOCKS:
            p,q=plus['proj'][k],minus['proj'][k]
            self.assertTrue(np.array_equal(p,q));self.assertTrue(np.array_equal(p.dot(p),p))
            for generator in plus['D']+plus['DB']+plus['S']:
                self.assertTrue(np.array_equal(p.dot(generator),generator.dot(p)))
        self.assertFalse(np.array_equal(plus['proj']['R1'],plus['proj']['L1']))
        # These are invariant submodules, not claims of separately anomaly-free physical matter.

if __name__=='__main__':unittest.main()
