"""Independent exact oracles for Task059: eighteen-point CFS mixture and the
Two-Tier binary derivation structure. Verification code only; no production
algebra or dispatch engine is reimplemented here."""
import unittest
from fractions import Fraction as F
from pathlib import Path
from test_task057_independent import basis_product, pauli, lag

def shell(q):
    return [(F(1,12),F(1,2),tuple(F(0) if k==z else (F(s,2) if k==(z+1)%3 else q*t) for k in range(3)))
            for z in range(3) for s in [-1,1] for t in [-1,1]]
def core():
    return [(F(1,6),F(1,2),tuple(F(sign,2) if k==axis else F(0) for k in range(3)))
            for axis in range(3) for sign in [-1,1]]
def mixture(q,eps):
    return [( (1-eps)*w, a, v) for w,a,v in core()] + [ (eps*w, a, v) for w,a,v in shell(q) ]
def curve(q):
    s=(F(1,4)+q*q)/6+F(2,3)*max((F(1,4)+q/2)**2-q**4,0)
    return s,2*s+4*q**4

class Independent059(unittest.TestCase):
    def test_eighteen_point_mixture_all_324_pairs_and_exact_cap(self):
        q=F(17,21);eps=F(14,15);atoms=mixture(q,eps)
        self.assertEqual(len(atoms),18)
        S=sum(w*z*lag(pauli(a,v),pauli(b,u)) for w,a,v in atoms for z,b,u in atoms)
        self.assertEqual(S,F(7081,42525))
        self.assertLess(S,F(1,6))
        # boundedness from the literal pair spectral weights is checked via depth:
        depth=sum(w*(sum(x*x for x in v)-a*a) for w,a,v in atoms)
        self.assertEqual(depth,eps*q*q)
        B=2*S+4*depth*depth
        self.assertEqual(B,F(1633738,893025))
        self.assertLess(B,F(1111063201,600000000))
        # all 324 pair actions are nonnegative and the cross action is exact
        self.assertTrue(all(lag(pauli(a,v),pauli(b,u))>=0 for w,a,v in atoms for z,b,u in atoms))
        cross=sum(w*z*lag(pauli(a,v),pauli(b,u)) for w,a,v in atoms[:6] for z,b,u in atoms[6:])
        self.assertEqual(cross,(1-eps)*eps*(1+q*q)/6)
        # weights and scaling
        self.assertEqual(sum(w for w,_,_ in atoms),1)
        self.assertEqual([w for w,_,_ in atoms[:6]],[F(1,90)]*6)
        self.assertEqual([w for w,_,_ in atoms[6:]],[F(7,90)]*12)
        V=3;T=2;s=F(T,V)
        scaled=[(V*w,s*a,(s*x,s*y,s*z)) for w,a,(x,y,z) in atoms]
        Ss=sum(w1*w2*lag(pauli(a1,v1),pauli(a2,v2)) for w1,a1,v1 in scaled for w2,a2,v2 in scaled)
        self.assertEqual(Ss,S*T**4/V**2)
    def test_mixture_closed_form_matches_literal_pairs(self):
        for q in [F(1,2),F(3,4),F(17,21),F(4,5),F(1)]:
            for eps in [F(0),F(1,3),F(14,15),F(1)]:
                atoms=mixture(q,eps)
                S=sum(w*z*lag(pauli(a,v),pauli(b,u)) for w,a,v in atoms for z,b,u in atoms)
                closed=(1-eps)**2/F(6)+2*eps*(1-eps)*(1+q*q)/6+eps**2*curve(q)[0]
                self.assertEqual(S,closed)
    def test_endpoints_recover_core_and_shell(self):
        q=F(4,5)
        Sc=sum(w*z*lag(pauli(a,v),pauli(b,u)) for w,a,v in mixture(q,F(0)) for z,b,u in mixture(q,F(0)))
        self.assertEqual(Sc,F(1,6))
        Ss=sum(w*z*lag(pauli(a,v),pauli(b,u)) for w,a,v in mixture(q,F(1)) for z,b,u in mixture(q,F(1)))
        self.assertEqual(Ss,curve(q)[0])

if __name__=='__main__':unittest.main()
