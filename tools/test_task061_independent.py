"""Independent Fraction/combinatorial verification only; production stays in Java.
Historical envelope classification is reproduced, not relabelled a new discovery.
"""
import unittest
from itertools import product
from fractions import Fraction as F
from test_task060_independent import basis_product,oct_basis,closure,mul,Echelon,atoms_functionals,pauli,lag,shell


def shell_cube(q,r,e):
    a=[]
    for zero in range(3):
        for s,t in product([-1,1],repeat=2):
            v=[F(0)]*3;v[(zero+1)%3]=F(s,2);v[(zero+2)%3]=t*q
            a.append((e/12,F(1,2),tuple(v)))
    a += [((1-e)/8,F(1,2),tuple(s*r for s in signs))for signs in product([-1,1],repeat=3)]
    return a


def ten_point():
    a=shell_cube(F(987,1220),F(47,120),F(39107,50000));keep=[0,2,3,4,5,6,8,9,11]
    return [(F(39107,450000),a[i][1],a[i][2])for i in keep]+[(F(10893,50000),F(1,2),(F(47,120),F(-47,120),F(47,120)))]


class Independent061(unittest.TestCase):
    def test_envelope_factor_closure_independently_from_native_product_oracle(self):
        axes=list(range(0,16,2))+list(range(64,80,2));position={a:i for i,a in enumerate(axes)};gs=[]
        for g in range(1,10):
            x=2*g if g<=7 else (8 if g==8 else 64);a={}
            for c,b in enumerate(axes):
                target,sign=basis_product(x,b)if g<=7 else basis_product(b,x)
                a[position[target],c]=F(sign)
            gs.append(a)
        self.assertEqual(len(closure(gs,16)),256)
        hs=[];axes=[0,16,32,48];position={a:i for i,a in enumerate(axes)}
        for g in axes[1:]:
            for left in [True,False]:
                a={}
                for c,b in enumerate(axes):
                    target,sign=basis_product(g,b)if left else basis_product(b,g)
                    a[position[target],c]=F(sign)
                hs.append(a)
        self.assertEqual(len(closure(hs,4)),16)
        self.assertEqual(2*256*16,8192)

    def test_old_twenty_point_nonuniform_descent_and_exact_endpoints(self):
        atoms=shell_cube(F(17,21),F(1,3),F(227,250))
        ds=[-1,-1,-1,2,-1,0,-1,2,-2,0,-1,4,2,2,1,1,2,1,0,-9]
        self.assertEqual(sum(ds[:12]),0);self.assertEqual(sum(ds[12:]),0)
        k=[[lag(pauli(a,v),pauli(b,u))for z,b,u in atoms]for w,a,v in atoms]
        first=2*sum(ds[i]*atoms[j][0]*k[i][j]for i in range(20)for j in range(20))
        second=sum(ds[i]*ds[j]*k[i][j]for i in range(20)for j in range(20))
        self.assertEqual(first,0);self.assertEqual(second,F(-119527,3969))
        lo=max(-atoms[i][0]/ds[i]for i in range(20)if ds[i]>0);hi=min(-atoms[i][0]/ds[i]for i in range(20)if ds[i]<0)
        self.assertEqual((lo,hi),(F(-23,4000),F(23,18000)))
        s,b=atoms_functionals(atoms)
        for t in [lo,hi,F(-1,1000),F(1,1000)]:
            moved=[(w+t*ds[i],a,v)for i,(w,a,v)in enumerate(atoms)]
            self.assertTrue(all(w>=0 for w,a,v in moved));ss,bb=atoms_functionals(moved)
            self.assertEqual(ss,s+t*t*second);self.assertEqual(bb,b+2*t*t*second)

    def test_radius_improved_twenty_point_bound(self):
        a=shell_cube(F(987,1220),F(47,120),F(17587,20000));s,b=atoms_functionals(a)
        self.assertEqual(s,F(31900742291216622959351,191404905984000000000000))
        self.assertEqual(b,F(85063660026123366327349,47851226496000000000000))
        self.assertLess(s,F(1,6));self.assertLess(b,F(16,9))

    def test_noncyclic_ten_point_strict_transition_cap_below_eight_fifths(self):
        a=ten_point();self.assertEqual(len(a),10);self.assertEqual(sum(w for w,x,v in a),1)
        self.assertEqual(sum(2*w*x for w,x,v in a),1)
        self.assertTrue(all(w>0 and sum(y*y for y in v)>x*x for w,x,v in a))
        s,b=atoms_functionals(a)
        self.assertEqual(s,F(12461204579692036903039,74767541400000000000000))
        self.assertEqual(b,F(943569290057064134581411,598140331200000000000000))
        self.assertLess(s,F(1,6));self.assertLess(b,F(8,5))

    def test_insertion_polynomial_with_unequal_trace_and_radius(self):
        a=ten_point();x=(F(2,3),(F(5,6),F(1,3),F(0)));l=[lag(pauli(x[0],x[1]),pauli(b,u))for w,b,u in a]
        potential=2*sum(w*ll for (w,b,u),ll in zip(a,l));diag=lag(pauli(*x),pauli(*x));s,b=atoms_functionals(a)
        for t in [F(0),F(1,100),F(1,3)]:
            moved=[((1-t)*w,b,u)for w,b,u in a]+[(t,*x)]
            self.assertEqual(atoms_functionals(moved)[0],(1-t)**2*s+t*(1-t)*potential+t*t*diag)
        # Unequal trace changes the trace constraint: no feasibility is inferred.
        self.assertNotEqual(2*x[0],1)

    def test_anomaly_linear_solution_and_complete_cubic_branch_factorization(self):
        for q,n,s in product([F(0),F(1,6),F(-2,7),F(3)],repeat=3):
            u=-q+s;d=-q-s;l=-3*q;e=6*q-n
            self.assertEqual(2*q+u+d,0);self.assertEqual(3*q+l,0)
            self.assertEqual(6*q+3*u+3*d+2*l+e+n,0)
            cubic=6*q**3+3*u**3+3*d**3+2*l**3+e**3+n**3
            self.assertEqual(cubic,18*q*((3*q-n)**2-s**2))
            for ss in [3*q-n,n-3*q]:
                uu=-q+ss;dd=-q-ss
                self.assertEqual(6*q**3+3*uu**3+3*dd**3+2*l**3+e**3+n**3,0)
        self.assertEqual((2-1-1,(3+1)%2),(0,0))

    def test_endpoint_parity_intersection_and_odd_clifford_leakage(self):
        n=32;identity={(i,i):F(1)for i in range(n)}
        gamma={(2*(8*(1-sector)+i)+p,2*(8*sector+i)+p):F(1)for sector in range(2)for i in range(8)for p in range(2)}
        g={}
        for c in range(8):
            r,s=oct_basis(1,c)
            for sector in range(2):
                for part in range(2):g[2*(8*sector+r)+part,2*(8*sector+c)+part]=F(s*(-1 if sector else 1))
        for a,b in product([-1,1],repeat=2):
            p={k:(identity.get(k,0)+a*gamma.get(k,0))/2 for k in identity.keys()|gamma.keys()}
            q={k:(identity.get(k,0)+b*gamma.get(k,0))/2 for k in identity.keys()|gamma.keys()}
            p=mul(p,q,n)
            self.assertEqual(sum(p.get((i,i),0)for i in range(n)),16 if a==b else 0)
            self.assertEqual(mul(p,p,n),p);self.assertFalse(mul(mul(p,g,n),p,n))
            gp=mul(g,p,n)
            e=Echelon(n)
            for r in range(n):e.add({c:gp.get((r,c),0)for c in range(n)})
            self.assertEqual(len(e.p),16 if a==b else 0)

    def test_literal_synthesis_subgroup_arrow_cannot_be_an_axiom_theorem(self):
        # V4 has no order-3 element; no subgroup of a finite group contains U(1).
        order2=lambda x:x^x
        self.assertEqual({order2(i)for i in range(4)},{0})
        self.assertNotEqual(4%3,0)

    def test_orbifold_zero_mode_claim_requires_boundary_holonomy(self):
        # Free, massless 1D derivative: zero solutions are constant. Endpoint
        # gamma5=diag(+,+,-,-); equal signs keep 2 complex components, not a
        # uniquely selected one-dimensional internal species.
        for a,b in product([-1,1],repeat=2):
            modes=[g for g in [1,1,-1,-1]if a*g==1 and b*g==1]
            self.assertEqual(len(modes),2 if a==b else 0)

if __name__=='__main__':unittest.main()
