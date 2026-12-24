#!/usr/bin/env python3
"""Negative controls require an actual Java comparison corpus; no synthetic pass or skip."""
import argparse,copy,json,sys,unittest
from fractions import Fraction
from pathlib import Path
from check_p7_matrices101 import Field
from p7_family_equations101 import verify_family

CORPUS=None

class FamilyEquationControls(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        doc=json.loads(Path(CORPUS).read_text())
        candidate=next(c for c in doc['certificate']['candidates'] if c['name']=='INTERTWINER')
        rows=candidate['self_intertwiner_spaces']
        cls.row=next(r for r in rows if r['parameterized_ideal']['parameterized_invariance_ideal_generators'] or r['parameterized_ideal']['partial_polynomial_accumulators'])
        cls.K=Field(cls.row['field_generators_squared']);cls.basis=[cls.K.mat(b) for b in cls.row['basis']]
        cls.original=cls.row['parameterized_ideal'];cls.verify(cls.original)
    @classmethod
    def verify(cls,data):
        def check(ok,label):
            if not ok:raise AssertionError(label)
        return verify_family(cls.K,cls.basis,data,check)
    def data(self):return copy.deepcopy(self.original)
    def rejected(self,data):
        with self.assertRaises((AssertionError,KeyError,ValueError,TypeError)):self.verify(data)
    def test_plucker_coefficient_corruption(self):
        d=self.data();z=d['plucker_ideal_generators'][0][0][1][0];z[0]=str(Fraction(z[0])+1);self.rejected(d)
    def test_duplicate_monomial(self):
        d=self.data();d['plucker_ideal_generators'][0].append(copy.deepcopy(d['plucker_ideal_generators'][0][0]));self.rejected(d)
    def test_missing_nonzero_family_equation(self):
        d=self.data();field='parameterized_invariance_ideal_generators' if d['closed_equations_complete'] else 'partial_polynomial_accumulators';d[field].pop();self.rejected(d)
    def test_wrong_parameter_plucker_exponents(self):
        d=self.data();field='parameterized_invariance_ideal_generators' if d['closed_equations_complete'] else 'partial_polynomial_accumulators';e=d[field][0]['terms'][0][0];i=next(i for i in range(10) if e[i]);e[i]-=1;e[(i+1)%10]+=1;self.rejected(d)
    def test_claimed_decomposition(self):
        d=self.data();d['variety_decomposition_computed']=True;self.rejected(d)
    def test_unpreregistered_cap(self):
        d=self.data();d['term_cap']=4097;self.rejected(d)
    def test_wrong_frontier(self):
        d=self.data()
        if d['frontier'] is None:d['frontier']={'reason':'fabricated'}
        else:d['frontier']['column']+=1
        self.rejected(d)
    def test_wrong_variable_order(self):
        d=self.data();d['variables'][0],d['variables'][1]=d['variables'][1],d['variables'][0];self.rejected(d)

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('comparison_corpus');args=p.parse_args();CORPUS=args.comparison_corpus
    unittest.main(argv=[sys.argv[0]],verbosity=2)
