"""Verification oracles only. Fraction equations, not a production algebra engine.
The action fixture is exported from native matrices, not native centralizers.
"""
import json
import unittest
from fractions import Fraction as F
from pathlib import Path
from itertools import product
from test_task057_independent import basis_product, oct_basis, pauli, lag, mm
from test_task059_independent import mixture, shell
ROOT=Path(__file__).resolve().parents[1]

class Echelon:
    def __init__(self,n):self.n=n;self.p={}
    def add(self,row):
        row={k:F(v) for k,v in row.items() if v}
        while row:
            p=min(row);z=row[p]
            if p not in self.p:
                self.p[p]={k:v/z for k,v in row.items()};return True
            for k,v in self.p[p].items():
                row[k]=row.get(k,F(0))-z*v
                if not row[k]:row.pop(k,None)
        return False
    def kernel(self):
        out=[]
        for free in range(self.n):
            if free in self.p:continue
            v={free:F(1)}
            for p,row in sorted(self.p.items(),reverse=True):
                a=-sum(c*v.get(k,0) for k,c in row.items() if k!=p)
                if a:v[p]=a
            out.append(v)
        return out

def mul(a,b,n):
    out={}
    for (r,k),x in a.items():
        for c in range(n):
            y=b.get((k,c),0)
            if y:out[r,c]=out.get((r,c),F(0))+x*y
    return {k:v for k,v in out.items() if v}
def flat(a,n):return {r*n+c:v for (r,c),v in a.items()}
def mat(v,n):return {divmod(k,n):x for k,x in v.items()}
def centralizer(gs,n):
    e=Echelon(n*n)
    for g in gs:
        for r in range(n):
            for c in range(n):
                row={}
                for k in range(n):
                    row[k*n+c]=row.get(k*n+c,F(0))+g.get((r,k),0)
                    row[r*n+k]=row.get(r*n+k,F(0))-g.get((k,c),0)
                e.add(row)
    return [mat(v,n)for v in e.kernel()]
def closure(gs,n):
    e=Echelon(n*n);basis=[]
    for g in gs:
        if e.add(flat(g,n)):basis.append(g)
    i=0
    while i<len(basis):
        a=basis[i];i+=1
        for g in gs:
            # Only right-word growth: independent of native pairwise both-order closure.
            p=mul(a,g,n)
            if e.add(flat(p,n)):basis.append(p)
    return basis

def atoms_functionals(atoms):
    s=sum(w*z*lag(pauli(a,v),pauli(b,u)) for w,a,v in atoms for z,b,u in atoms)
    depth=sum(w*(sum(x*x for x in v)-a*a)for w,a,v in atoms)
    return s,2*s+4*depth*depth

class Independent060(unittest.TestCase):
    def test_native_action_fixture_full_closure_centralizers_and_fixed_kernel(self):
        path=ROOT/'docs/audit/evidence/task060/compact-actions.json'
        raw=json.loads(path.read_text())
        gs=[{(r,c):F(v)for r,row in enumerate(a)for c,v in enumerate(row)if F(v)}for a in raw]
        a=closure(gs,16);c=centralizer(gs,16);cc=centralizer(c,16)
        self.assertEqual((len(a),len(c),len(cc)),(18,24,19))
        # Check full generated-algebra centralizer, not only original generators.
        self.assertEqual(len(centralizer(a,16)),24)
        for x in a:
            for y in c:self.assertEqual(mul(x,y,16),mul(y,x,16))
        fixed=Echelon(16)
        for g in gs:
            for r in range(16):fixed.add({c:g.get((r,c),0)for c in range(16)})
        self.assertEqual(len(fixed.kernel()),4)
        self.assertEqual(len(closure(gs+[{(k,k):F(1)for k in range(16)}],16)),19)
    def test_nonuniform_eighteen_point_descent_all_pairs(self):
        atoms=mixture(F(17,21),F(14,15));d=[1,1,1,2,3,-8,-1,2,-1,2,-1,-1,1,1,0,0,0,-2]
        self.assertEqual(sum(d[:6]),0);self.assertEqual(sum(d[6:]),0)
        k=[[lag(pauli(a,v),pauli(b,u))for z,b,u in atoms]for w,a,v in atoms]
        first=2*sum(d[i]*atoms[j][0]*k[i][j]for i in range(18)for j in range(18))
        second=sum(d[i]*d[j]*k[i][j]for i in range(18)for j in range(18))
        self.assertEqual(first,0);self.assertEqual(second,F(-33853,1764))
        s,b=atoms_functionals(atoms)
        for t in [F(1,1000),F(-1,1000),F(1,720)]:
            moved=[(w+t*d[i],a,v)for i,(w,a,v)in enumerate(atoms)]
            self.assertTrue(all(w>=0 for w,a,v in moved))
            ss,bb=atoms_functionals(moved)
            self.assertEqual(ss,s+second*t*t);self.assertEqual(bb,b+2*second*t*t)
    def test_twenty_point_unequal_radii_witness(self):
        e=F(1851,2000)
        atoms=[(e*w,a,v)for w,a,v in shell(F(17,21))]
        atoms += [((1-e)/8,F(1,2),tuple(F(s,3)for s in signs))for signs in product([-1,1],repeat=3)]
        s,b=atoms_functionals(atoms)
        self.assertEqual(s,F(3468082669,21168000000));self.assertEqual(b,F(1897461978989,1037232000000))
        self.assertLess(s,F(7081,42525));self.assertLess(b,F(1633738,893025))
        self.assertEqual(len(atoms),20);self.assertEqual(sum(w for w,a,v in atoms),1)
        # Stronger cap witness from the same unrestricted native measure carrier.
        e=F(227,250)
        improved=[(e*w,a,v)for w,a,v in shell(F(17,21))]
        improved += [((1-e)/8,F(1,2),tuple(F(s,3)for s in signs))for signs in product([-1,1],repeat=3)]
        s,b=atoms_functionals(improved)
        self.assertEqual(s,F(82671739,496125000));self.assertEqual(b,F(86849579693,48620250000))
        self.assertLess(s,F(1,6));self.assertLess(b,F(9,5))
        # Orbit energies give an exact polynomial, not a numerical interpolation.
        self.assertEqual(s,F(5,27)+F(3697,31752)*e-F(2393,15876)*e*e)
    def test_independent_nucleus_compact_and_spectral_constraints(self):
        n=128;s=[[basis_product(a,b)[1]for b in range(n)]for a in range(n)]
        axes=[a for a in range(n)if all(s[a][x]*s[a^x][y]==s[x][y]*s[a][x^y]for x in range(n)for y in range(n))]
        compact=[a for a in axes if all(s[a][a^c]==-s[a][c]for c in range(n))]
        self.assertEqual(axes,[0,1,16,17,32,33,48,49,64,65,80,81,96,97,112,113])
        self.assertEqual(len(compact),8)
        def target(kind,c):
            if kind==0:return c^1,(-1 if c%2 else 1)
            if kind==1:return c,(1 if (c//2)%8<4 else -1)
            if kind==2:return c^64^8,1
            return c^8,(-1 if c%2 else 1)
        joint=Echelon(8);dims=[]
        for kind in range(4):
            image,sign=zip(*(target(kind,c)for c in range(n)));source=[0]*n;rs=[0]*n
            for c,r in enumerate(image):source[r]=c;rs[r]=sign[c]
            e=Echelon(8)
            for r in range(n):
                for c in range(n):
                    row={k:(s[a][image[c]]*sign[c]if r==a^image[c]else 0)-(rs[r]*s[a][c]if source[r]==a^c else 0)for k,a in enumerate(compact)}
                    e.add(row);joint.add(row)
            dims.append(8-len(e.p))
        self.assertEqual(dims+[8-len(joint.p)],[8,8,4,4,3])
    def test_opposite_volume_double_and_complex_structure_from_fano_table(self):
        gs=[]
        for i in range(1,8):
            a={}
            for b in range(8):
                r,s=oct_basis(i,b)
                for sector in range(2):
                    for part in range(2):a[2*(8*sector+r)+part,2*(8*sector+b)+part]=F(s*(-1 if sector else 1))
            gs.append(a)
        identity={(i,i):F(1)for i in range(32)}
        gamma={(2*(8*(1-sector)+i)+p,2*(8*sector+i)+p):F(1)for sector in range(2)for i in range(8)for p in range(2)}
        j={(2*i+1,2*i):F(1)for i in range(16)};j.update({(2*i,2*i+1):F(-1)for i in range(16)})
        self.assertEqual(mul(gamma,gamma,32),identity)
        self.assertEqual(mul(j,j,32),{k:-v for k,v in identity.items()})
        self.assertEqual(mul(gamma,j,32),mul(j,gamma,32))
        for g in gs:
            self.assertEqual(mul(j,g,32),mul(g,j,32))
            self.assertEqual(mul(gamma,g,32),{k:-v for k,v in mul(g,gamma,32).items()})
    def test_conditional_spectral_trace_and_anomalies(self):
        # Independent complex arithmetic on H=C^2 tensor C^2; rational h=2+3i.
        h=complex(2,3);hc=h.conjugate()
        left=[[0j]*4 for _ in range(4)];right=[[0j]*4 for _ in range(4)]
        for r in range(2):left[2*r+1][2*r]=h;left[2*r][2*r+1]=hc
        for l in range(2):right[2+l][l]=hc;right[l][2+l]=h
        d=[[left[r][c]+right[r][c]for c in range(4)]for r in range(4)]
        square=mm(d,d);fourth=mm(square,square)
        self.assertEqual(2*sum(square[i][i]for i in range(4)),16*13)
        self.assertEqual(2*sum(fourth[i][i]for i in range(4)),64*13**2)
        # Exact integer chiral U(1) charges of this toy bimodule, not SM matter.
        charges=[0,1,-1,0]
        self.assertEqual(sum(charges),0);self.assertEqual(sum(q**3 for q in charges),0)
    def test_anisotropic_box_sharp_bound(self):
        for ell,gamma in [([2,4,6],[1,2,3]),([1,4,12],[1,2,3]),([2,3,4,5],[1,2,3,4])]:
            v=F(1);prod=F(1)
            for a,g in zip(ell,gamma):v*=a;prod*=g
            area=2*v*sum(F(g,a)for a,g in zip(ell,gamma));n=len(ell)
            gap=area**n/v**(n-1)-(2*n)**n*prod
            self.assertGreaterEqual(gap,0)
            self.assertEqual(gap==0,len(set(F(g,a)for a,g in zip(ell,gamma)))==1)

if __name__=='__main__':unittest.main()
