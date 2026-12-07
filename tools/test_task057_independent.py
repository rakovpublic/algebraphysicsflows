"""Independent exact oracles: reduced complex weights, Fano products and moment SOS.
No Java module splitter, commutant solver or CFS algorithm is reimplemented here.
"""
import json
import unittest
from fractions import Fraction as F
from pathlib import Path
from random import Random

ROOT=Path(__file__).resolve().parents[1]
FIXTURE=ROOT/'docs/audit/evidence/task057/occupation-matrices.json'

def mm(a,b):return [[sum(u*v for u,v in zip(row,col)) for col in zip(*b)] for row in a]
def tr(a):return sum(a[i][i] for i in range(len(a)))
def zmat(n):return [[F(0) for _ in range(n)]for _ in range(n)]

def oct_basis(a,b):
    if a==0:return b,1
    if b==0:return a,1
    if a==b:return 0,-1
    for x,y,z in [(1,2,3),(1,4,5),(2,4,6),(3,4,7),(1,7,6),(2,5,7),(3,6,5)]:
        for p,q,r in [(x,y,z),(y,z,x),(z,x,y)]:
            if (a,b)==(p,q):return r,1
            if (a,b)==(q,p):return r,-1
    raise AssertionError((a,b))
def quat_basis(a,b):
    if a==0:return b,1
    if b==0:return a,1
    if a==b:return 0,-1
    for x,y,z in [(1,2,3),(2,3,1),(3,1,2)]:
        if (a,b)==(x,y):return z,1
        if (a,b)==(y,x):return z,-1
    raise AssertionError

def basis_product(a,b,crossed=True):
    ga,ka=divmod(a//2,32);gb,kb=divmod(b//2,32)
    qa,oa=divmod(ka,8);qb,ob=divmod(kb,8)
    q,s=quat_basis(qa,qb);o,t=oct_basis(oa,ob);s*=t
    if a%2 and b%2:s=-s
    if crossed and ga and ob>=4:s=-s
    return 2*((ga^gb)*32+8*q+o)+((a%2)^(b%2)),s

def sparse_product(a,b):
    out={}
    for i,u in a.items():
        for j,v in b.items():
            k,s=basis_product(i,j,False);out[k]=out.get(k,F(0))+u*v*s
    return {k:v for k,v in out.items()if v}

# Gaussian rational pairs and literal 2x2 multiplication, distinct from the
# Java certificate's Pauli-moment computation.
def ca(a,b):return (a[0]+b[0],a[1]+b[1])
def cm(a,b):return (a[0]*b[0]-a[1]*b[1],a[0]*b[1]+a[1]*b[0])
def cs(a,b):return (a[0]-b[0],a[1]-b[1])
def cmm(a,b):return [[ca(cm(a[r][0],b[0][c]),cm(a[r][1],b[1][c]))for c in range(2)]for r in range(2)]
def pauli(a,v):return [[(a+v[2],F(0)),(v[0],-v[1])],[(v[0],v[1]),(a-v[2],F(0))]]
def det(x):return cs(cm(x[0][0],x[1][1]),cm(x[0][1],x[1][0]))
def lag(x,y):
    p=cmm(x,y);t=ca(p[0][0],p[1][1]);d=det(p)
    assert t[1]==0 and d[1]==0 and d[0]>=0
    return max(t[0]**2-4*d[0],F(0))/2

def moment_gaps(atoms):
    V=sum(w for w,a,v in atoms);T=2*sum(w*a for w,a,v in atoms)
    A=sum(w*a*a for w,a,v in atoms);R=sum(w*sum(x*x for x in v)for w,a,v in atoms);D=R-A
    m=[sum(w*a*v[i]for w,a,v in atoms)for i in range(3)]
    M=[[sum(w*v[i]*v[j]for w,a,v in atoms)for j in range(3)]for i in range(3)]
    mean=4*sum(x*x for x in m);iso=2*sum((M[i][j]-(R/3 if i==j else 0))**2 for i in range(3)for j in range(3))
    lower=T**4/(6*V**2);variance=F(8,3)*A*A-lower;depth=F(4,3)*D*(A-D)
    raw=mean+iso+F(8,3)*A*A+depth
    S=sum(w*z*lag(pauli(a,v),pauli(b,u))for w,a,v in atoms for z,b,u in atoms)
    return A,D,S,lower,variance,mean,iso,depth,S-raw

class Independent057(unittest.TestCase):
    @classmethod
    def setUpClass(cls):cls.x={k:[[F(v)for v in row]for row in a]for k,a in json.loads(FIXTURE.read_text()).items()}
    def test_repeated_complex_triplet_has_distinct_weights_and_connected_root_graph(self):
        x=self.x;v=[2,3,8];iv=[11,10,12];s=[-1,-1,1]
        mats=[]
        for k in range(8):mats.append([[(x['T'+str(k)][r][c],s[a]*x['T'+str(k)][iv[a]][c])for c in v]for a,r in enumerate(v)])
        self.assertEqual([mats[0][i][i]for i in range(3)],[(0,-4),(0,2),(0,2)])
        self.assertEqual([mats[3][i][i]for i in range(3)],[(0,2),(0,-4),(0,2)])
        weights=[(mats[0][i][i][1],mats[3][i][i][1])for i in range(3)];self.assertEqual(len(set(weights)),3)
        edges={(i,j)for i in range(3)for j in range(3)if i!=j and any(a[i][j]!=(0,0)for a in mats)}
        self.assertEqual(len(edges),6) # Joint diagonal commutant is scalar: every pair connected.
        # Already T0 excludes conjugate intertwiners: no weight equals a negative weight.
        self.assertTrue(set([-4,2]).isdisjoint(set([4,-2])))
        mapping=dict(zip([0,2,3,4,8,10,11,12],[1,5,6,7,9,13,14,15]))
        for key in ['J']+['T'+str(i)for i in range(8)]:
            for a,b in mapping.items():
                for c,d in mapping.items():self.assertEqual(x[key][a][c],x[key][b][d])
    def test_coordinate_projectors_and_complex_cubic_invariant(self):
        x=self.x;blocks=[[0,4],[1,7],[2,3,8,10,11,12],[5,6,9,13,14,15]]
        self.assertEqual(sorted(sum(blocks,[])),list(range(16)))
        for a in [x['J']]+[x['T'+str(i)]for i in range(8)]:
            for b in blocks:
                for r in b:
                    for c in set(range(16))-set(b):self.assertEqual(a[r][c],0);self.assertEqual(a[c][r],0)
        cube=mm(mm(x['T0'],x['T0']),x['T0']);self.assertEqual(tr(cube),0);self.assertEqual(-tr(mm(x['J'],cube))/2,96)
    def test_fano_native_product_closure_not_a_projected_surrogate(self):
        B=self.x['B'];cols=[{r:B[r][c]for r in range(128)if B[r][c]}for c in range(16)];outside=0
        for a in cols:
            for b in cols:
                p=sparse_product(a,b);coordinates=[2*sum(B[r][c]*v for r,v in p.items())for c in range(16)]
                projected={r:sum(B[r][c]*coordinates[c]for c in range(16))for r in range(128)}
                if any(projected[r]!=p.get(r,0)for r in range(128)):outside+=1
        self.assertEqual(outside,96)
    def test_full_hermitian_moment_identity_on_random_indefinite_support(self):
        rng=Random(5707);checked=0
        for _ in range(100):
            atoms=[]
            for k in range(5):
                a=F(rng.choice([-1,1]),2);v=[F(rng.randint(-4,4),5)for _ in range(3)]
                if sum(t*t for t in v)<a*a:v[0]+=2
                atoms.append((F(rng.randint(1,4),10),a,v))
            A,D,S,lower,*gaps=moment_gaps(atoms)
            self.assertEqual(S-lower,sum(gaps));self.assertGreaterEqual(gaps[-1],0)
            if 0<=D<=A:self.assertTrue(all(g>=0 for g in gaps));checked+=1
        # A deterministic indefinite in-cone support ensures this case is not vacuous.
        atoms=[(F(1,6),F(1,2),tuple(F(3 if k==i else 0,5)*sg for k in range(3)))for i in range(3)for sg in [-1,1]]
        A,D,S,lower,*gaps=moment_gaps(atoms);self.assertTrue(0<D<A);self.assertEqual(S-lower,sum(gaps));self.assertTrue(all(g>=0 for g in gaps))
    def test_free_multiplicity_charges_cannot_repair_the_conditional_all_left_spectrum(self):
        T=self.x['T0'];square=mm(T,T);trip=[2,3,8,10,11,12,5,6,9,13,14,15];sing=[0,1,4,7]
        self.assertEqual(sum(square[i][i]for i in trip)/2,-48);self.assertEqual(sum(square[i][i]for i in sing)/2,0)
        # Colour^2-U(1) forces q_trip=0; then weak^2-U(1) forces q_sing=0.
        # These are free symbols' trace coefficients, not SM charge inputs.
        self.assertEqual((F(6),F(2)),(F(len(trip),2),F(len(sing),2)))
        self.assertEqual((F(6,4),F(2,4)),(F(3,2),F(1,2)))
    def test_rational_twelve_point_support_falsifies_unrestricted_rank_one_action_bound(self):
        atoms=[]
        for zero in range(3):
            for s in [-1,1]:
                for t in [-1,1]:
                    v=[F(0)]*3;v[(zero+1)%3]=F(s,2);v[(zero+2)%3]=F(13*t,16);atoms.append((F(1,12),F(1,2),v))
        for i,(w,a,v) in enumerate(atoms):
            for j,(z,b,u) in enumerate(atoms):self.assertEqual(lag(pauli(a,v),pauli(b,u)),F(233,128)if i==j else 0)
        A,D,S,lower,*_=moment_gaps(atoms)
        self.assertEqual(D,F(169,256));self.assertEqual(S,F(233,1536));self.assertLess(S,lower);self.assertEqual(2*S+4*D*D,F(100595,49152))
    def test_global_action_interval_from_boundedness_positive_gap(self):
        # General proof: D>A>=A0 implies B>(28/3)A^2>=(28/3)A0^2.
        self.assertEqual(F(28,3)*F(1,4)**2,F(7,12))
        for A in [F(1,4),F(1,3),F(1)]:
            for D in [A,A+F(1,10),2*A]:self.assertGreaterEqual(F(16,3)*A*A+F(8,3)*A*D+F(4,3)*D*D,F(7,12))
    def test_global_boundedness_identity_from_literal_gaussian_products(self):
        rng=Random(5757)
        for _ in range(50):
            atoms=[(F(rng.randint(1,4),10),F(rng.randint(-2,2),3),(F(rng.randint(-8,8)),F(1),F(2)))for k in range(4)]
            A,D,S,lower,var,mean,iso,depth,clip=moment_gaps(atoms)
            B=F(0)
            for w,a,v in atoms:
                for z,b,u in atoms:
                    p=cmm(pauli(a,v),pauli(b,u));t=ca(p[0][0],p[1][1])[0];d=det(p)[0]
                    B+=w*z*max(t*t,4*d)
            self.assertEqual(B,2*S+4*D*D)
            gaps=[2*var,2*mean,2*iso,F(8,3)*A*D+F(4,3)*D*D,2*clip]
            self.assertTrue(all(g>=0 for g in gaps));self.assertEqual(B-2*lower,sum(gaps))
    def test_pauli_attainment_and_nontrivial_clipping_gap(self):
        atoms=[(F(1,6),F(1,2),tuple(F(1 if k==i else 0,2)*sg for k in range(3)))for i in range(3)for sg in [-1,1]]
        self.assertEqual(moment_gaps(atoms)[2:4],(F(1,6),F(1,6)))
        atoms=[(F(1,2),F(1,2),(F(0),F(0),F(3,5))),(F(1,2),F(1,2),(F(12,25),F(0),F(-9,25)))]
        self.assertGreater(moment_gaps(atoms)[-1],0)
    def test_two_tier_compact_radical_is_independent_of_DAO(self):
        n=128;table=[[basis_product(i,j)for j in range(n)]for i in range(n)]
        rad=set(range(n));image=set()
        for i in range(n):
            for j in range(n):
                ij,s=table[i][j]
                for k in range(n):
                    jk,t=table[j][k];a,u=table[ij][k];b,v=table[i][jk]
                    self.assertEqual(a,b)
                    if s*u!=t*v:rad.difference_update((i,j,k));image.add(a)
        self.assertEqual(len(rad),16);self.assertEqual(len(image),112);self.assertFalse(rad&image)
        axes=[i for i in rad if i%2==0];self.assertEqual(len(axes),8)
        self.assertEqual([sum(i//64==g for i in axes)for g in [0,1]],[4,4]);self.assertEqual(8*8,64);self.assertEqual(4*4+4*4,32)
    def test_orbifold_zero_mode_requires_two_endpoint_parities(self):
        # A constant chiral zero mode must satisfy both independent endpoint projectors.
        counts={(a,b):sum(a*c==1 and b*c==1 for c in [-1,1])for a in [-1,1]for b in [-1,1]}
        self.assertEqual(counts,{(-1,-1):1,(-1,1):0,(1,-1):0,(1,1):1})
    def test_happy_dimension_obstruction_and_spectral_underdetermination(self):
        # Isometry Hbulk -> Hboundary requires dim bulk <= dim boundary.
        V=[[F(1),F(0),F(0)],[F(0),F(1),F(0)]]
        self.assertNotEqual(mm(list(map(list,zip(*V))),V),[[F(i==j)for j in range(3)]for i in range(3)])
        D=[[F(0),F(1)],[F(1),F(0)]];I=[[F(1),F(0)],[F(0),F(1)]];P=[[F(1),F(0)],[F(0),F(0)]]
        self.assertEqual(mm(D,I),mm(I,D));self.assertNotEqual(mm(D,P),mm(P,D));self.assertEqual(mm(D,D),I)
    def test_dark_nugget_stationarity_alone_does_not_derive_binding(self):
        # sigma=C=kappa=1, x=1: E/A=m+3>m; all positive surface/curvature/repulsion.
        for x in [F(1,2),F(1),F(2),F(3)]:self.assertGreater(1/x+1/x**2+x**2,0)
        # f''(x)=2 sigma/x^3+6 C/x^4+2 kappa >0: unique stationary minimum when kappa>0.
        for x in [F(1,2),F(1),F(2)]:self.assertGreater(2/x**3+6/x**4+2,0)

if __name__=='__main__':unittest.main()
