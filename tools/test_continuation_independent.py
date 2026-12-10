"""Independent Fraction oracles for exported actual Java/AlgebraFlow results, not a production math engine."""
import csv
from fractions import Fraction as F
import json
from math import factorial
from pathlib import Path
import unittest

ROOT = Path(__file__).resolve().parents[1]

def decoded(text):
    if text.startswith('M;'):
        _, rows, cols, values = text.split(';')
        flat = list(map(F, values.split(',')))
        assert len(flat) == int(rows)*int(cols)
        return [flat[i*int(cols):(i+1)*int(cols)] for i in range(int(rows))]
    if text.startswith('V;'):
        _, n, values = text.split(';')
        values = list(map(F, values.split(','))) if values else []
        assert len(values) == int(n)
        return values
    if text in ('true', 'false'):
        return text == 'true'
    return F(text)

def add(a,b): return [x+y for x,y in zip(a,b)]
def neg(a): return [-x for x in a]
def conjugate(a): return [a[0]] + neg(a[1:])
def cd(a,b):
    # Recursively use the defining Cayley-Dickson pair law, independently of all Java classes.
    if len(a)==1: return [a[0]*b[0]]
    half=len(a)//2
    x,y,u,v=a[:half],a[half:],b[:half],b[half:]
    return add(cd(x,u),neg(cd(conjugate(v),y))) + add(cd(v,x),cd(y,conjugate(u)))
def scalar(a): return [F(a)]+[F(0)]*7

def albert_matrix(v):
    x,y,z=v[3:11],v[11:19],v[19:27]
    return [[scalar(v[0]),x,y],[conjugate(x),scalar(v[1]),z],[conjugate(y),conjugate(z),scalar(v[2])]]
def albert_square(v):
    a=albert_matrix(v)
    b=[[[sum(cd(a[i][k],a[k][j])[r] for k in range(3)) for r in range(8)] for j in range(3)] for i in range(3)]
    return [b[i][i][0] for i in range(3)]+b[0][1]+b[0][2]+b[1][2]

class ContinuationIndependent(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.d={k:decoded(v) for k,v in json.loads((ROOT/'docs/audit/CONTINUATION_MATHEMATICS_PROBE.json').read_text())['results'].items()}
    def test_quantum_sl2_matrices_have_independent_closed_form_witnesses(self):
        d=self.d;v=F(3);q=v*v
        self.assertEqual(d['uq.R-matrix'],[[v,0,0,0],[0,1/v,(q-1/q)/v,0],[0,0,1/v,0],[0,0,0,v]])
        self.assertEqual(d['uq.Clebsch-matrix'],[[1,0,0,0],[0,1/q,0,-q],[0,1,0,1],[0,0,1,0]])
        self.assertEqual(d['uq.tensor-E'],[[0,1,q,0],[0,0,0,1/q],[0,0,0,1],[0,0,0,0]])
        self.assertEqual(d['uq.quantum-dimension'],q+1/q);self.assertEqual(d['uq.ribbon-twist'],v**3)
        for key in ('verify-R','verify-Clebsch','verify-ribbon-balancing','Yang-Baxter'):self.assertIs(d['uq.'+key],True)
    def test_actual_noncommutative_hopf_and_root_of_unity_polynomial(self):
        d=self.d
        self.assertEqual(d['h4.coproduct'],[[0,0,1,0],[0,0,0,0],[0,1,0,0],[0,0,0,0]])
        self.assertEqual(d['h4.universal-R'],[[F(1,2),F(1,2),0,0],[F(1,2),F(-1,2),0,0],[0,0,0,0],[0,0,0,0]])
        self.assertIs(d['h4.verify-hopf'],True);self.assertIs(d['h4.verify-quasitriangular'],True)
        # [4 choose 2]_q=1+q+2q^2+q^3+q^4, with no division by vanishing q-factorials.
        q=-1;self.assertEqual(d['h4.root-binomial'],1+q+2*q*q+q**3+q**4)
    def test_dual_number_mixed_complex_homology_dimensions(self):
        for n in range(4):self.assertEqual(self.d['dual.HH'+str(n)],2 if n==0 else 1);self.assertEqual(self.d['dual.HC'+str(n)],0 if n%2 else 2)
    def test_brst_invariant_filtered_cohomology_exhibits_boundary_class(self):
        for cutoff in (1,2,3):
            for ghost in (-1,0,1):self.assertEqual(self.d['brst.H%d.F%d'%(ghost,cutoff)],0 if ghost==-1 else 1)
        # H^1 here is the finite-filtration boundary class, not the unrestricted physical cohomology.
    def test_minimal_spinors_pin_reflection_and_quadratic_embedding(self):
        for n in (1,2,3):self.assertEqual(self.d['spinor.dim'+str(n)],2**n);self.assertIs(self.d['spinor.minimal'+str(n)],True)
        self.assertEqual(self.d['pin.reflection'],[[-1,0],[0,1]])
        a,b,radicand=F(1),F(2),5
        self.assertEqual(self.d['field.regular'],[[a,radicand*b],[b,a]]);self.assertEqual(self.d['field.norm'],a*a-radicand*b*b)
    def test_finite_k_fredholm_complex_and_spectral_numbers(self):
        d=self.d;self.assertEqual(d['K0.virtual-dimension'],-1*2+4*3);self.assertEqual(d['fredholm.index'],(3-1)-(2-1))
        # Product D^2=(2^2+3^2)I_4, so Tr exp(-t D^2)=4 exp(-13t).
        for n in range(6):self.assertEqual(d['spectral.heat'+str(n)],F(4*(-13)**n,factorial(n)))
        self.assertEqual(d['spectral.action'],4*13**2);self.assertEqual(d['complex.norm-squared'],1);self.assertIs(d['complex.positive'],False)
    def test_exceptional_jordan_norm_and_square_from_octonionic_coordinates(self):
        d=self.d;v=d['albert.input'];self.assertEqual(v[:3],[11,13,17]);x,y,z=v[3:11],v[11:19],v[19:27]
        norm=lambda a:sum(c*c for c in a)
        determinant=v[0]*v[1]*v[2]-v[0]*norm(z)-v[1]*norm(y)-v[2]*norm(x)+2*cd(cd(x,z),conjugate(y))[0]
        self.assertEqual(d['albert.determinant'],determinant);self.assertEqual(d['albert.square'],albert_square(v));self.assertEqual(d['albert.cubic-residual'],[0]*27)
    def test_multi_pair_deformation_vertex_normalization_and_runtime_snapshot(self):
        for n in range(4):self.assertEqual(self.d['moyal.second-pair-commutator'+str(n)],1 if n==1 else 0)
        self.assertEqual(self.d['vertex.creation-norm'],1*2);self.assertIs(self.d['vertex.creation-equals-input'],True)
        rows=list(csv.DictReader((ROOT/'groupimp/src/test/resources/mathematics/concrete-catalog.tsv').read_text().splitlines(),delimiter='\t'))
        self.assertEqual(self.d['snapshot.operations'],len(rows));self.assertEqual(self.d['snapshot.builders'],len({r['class'] for r in rows}))

if __name__=='__main__':unittest.main()
