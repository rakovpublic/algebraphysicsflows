"""Session35 independent exact finite controls; not proofs of unbounded selection/analysis claims."""
import unittest
from fractions import Fraction as F
from itertools import product
import numpy as np
import session35_controls as s

class Session35(unittest.TestCase):
    def test_native_envelope(self):
        r=s.category()
        for k,v in {'full':16,'even':8,'even_center':2,'half':3,'envelope':5,'envelope_center':2,'commutant':20,'bicommutant':5,'skew_commutant':9,'full_commutant':4}.items():self.assertEqual(r[k],v,k)
        self.assertTrue(r['projectors_in_envelope']);self.assertTrue(r['J_commutes']);self.assertTrue(r['projector_not_product_map'])
    def test_real_structure_symbol_obstruction(self):
        self.assertTrue(s.category()['J_neither_Clifford_sign'])
    def test_form_symbol_normalization(self):
        for eps in (-1,1):
            for xi in [(1,0,0,0),(0,1,0,0),(1,2,-3,4),(F(1,2),F(-2,3),F(3,5),0)]:
                b=s.form_symbol(eps,xi);raw=s.form_symbol(eps,xi,False);q=sum(F(x)**2 for x in xi);I=np.eye(4,dtype=object)
                self.assertTrue((b.T.dot(b)==q*I).all());self.assertFalse((raw.T.dot(raw)==q*I).all())
    def test_dixon_corners(self):
        r=s.corners();self.assertEqual(r['dimensions'],[32]*4)
        for k in ('orthogonal','model_product','associative','corner_weak_unit_square','U_noncentral','U_nuclear_all_slots'):self.assertTrue(r[k],k)
    def test_anomaly_generic_chart(self):
        for s0,t,m,p,q in product((-2,1,3),(-1,0,2),(-2,1),(-1,0,1),(-1,0,2)):
            plus,minus=s.anomaly_chart(s0,t,m,p,q);self.assertEqual(s.anomalies(plus,minus),(0,0,0))
    def test_anomaly_boundaries_and_counterexample(self):
        for plus,minus in [((1,-1,2,-2),(3,-3,4,-4)),((1,0,1,0),(F(9,7),F(-2,7),F(6,7),F(1,7)))]:
            self.assertEqual(s.anomalies(plus,minus),(0,0,0))
        with self.assertRaises(ValueError):s.anomaly_chart(0,1,1,1,1)
        self.assertNotEqual(s.anomalies((1,0,1,0),(0,0,1,0)),(0,0,0))
    def test_full_hermitian_chart(self):
        for vals in product((-1,1),repeat=8):
            st,t,m,l,k,h,j,p=map(F,vals);q=F(2)
            n=-(4*st*(l*k+h*j)+3*t*p*q)/(st*m)
            u,v=(m+n)/2,(n-m)/2;A,C=(k+l)/2,(k-l)/2;B,D=(j+h)/2,(j-h)/2;r,w=(p+q)/2,(q-p)/2
            self.assertEqual(s.full_hermitian_residual(st,t,u,v,r,w,A,B,C,D),0)
    def test_charge_lattice_kernels(self):
        for plus,minus,order in [((-3,3,1,-1),(-3,3,1,-1),6),((1,1,1,1),(1,1,1,1),2),((7,0,7,0),(9,-2,6,1),1)]:
            self.assertEqual(s.central_kernel_invariants(plus,minus)['order'],order)
        self.assertTrue(s.central_kernel_invariants((0,0,0,0),(0,0,0,0))['continuous'])
        with self.assertRaises(ValueError):s.central_kernel_invariants((F(1,2),0,0,0),(0,0,0,0))
    def test_fold_topology_family(self):
        self.assertEqual([s.fold_index(k) for k in range(5)],[(0,2*k,-k) for k in range(5)])
        for k in range(5):self.assertEqual(s.fold_index(k,-1),(0,2*k,k))
        with self.assertRaises(ValueError):s.fold_index(-1)
    def test_improper_rotation_normalizes_not_commutes(self):
        # Geometric conjugation on Lambda^2_- is adjoint SO3, not the identity.
        R=np.diag([-1,-1,1,1]);C=s.c
        # In the CD basis, every automorphism preserving H normalizes the pointwise-H stabilizer.
        # Exhibit a quaternion conjugation: a nonidentity SO3 rotation acts nontrivially on its generators.
        qrot=np.diag([1,1,-1,-1]);li=C.left(C.QT,2)
        self.assertFalse((qrot.dot(li)==li.dot(qrot)).all())
        self.assertTrue((qrot.dot(li).dot(qrot.T)==-li).all())

if __name__=='__main__':unittest.main()
