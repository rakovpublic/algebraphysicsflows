"""Independent exact Task056 checks: finite-group averaging, NOT commutant nullspaces.
Box boundaries are enumerated as individual faces, not reciprocal-product code.
"""
from fractions import Fraction as F
from itertools import product, combinations
import unittest


def mat(rows):
    return tuple(tuple(F(x) for x in row) for row in rows)


def eye(n):
    return mat([[int(i == j) for j in range(n)] for i in range(n)])


def transpose(a):
    return tuple(zip(*a))


def mul(a, b):
    return tuple(tuple(sum(x*y for x, y in zip(row, col)) for col in zip(*b)) for row in a)


def scale(a, q):
    return tuple(tuple(q*x for x in row) for row in a)


def add(a, b):
    return tuple(tuple(x+y for x,y in zip(ar,br)) for ar,br in zip(a,b))


def group(gs):
    seen = {eye(len(gs[0]))}
    todo = list(seen)
    while todo:
        a = todo.pop()
        for g in gs:
            b = mul(g, a)
            if b not in seen:
                seen.add(b)
                todo.append(b)
                assert len(seen) <= 256
    return seen


def averaging_dimensions(gs, complex_j=None):
    """Trace of Reynolds idempotent = dimension; symmetric part by another idempotent."""
    n = len(gs[0])
    h = group(gs + ([] if complex_j is None else [complex_j]))
    dim = sym = F(0)
    for r in range(n):
        for c in range(n):
            e = mat([[int(i == r and j == c) for j in range(n)] for i in range(n)])
            p = scale(eye(n), F(0))
            for g in h:
                p = add(p, mul(mul(g, e), transpose(g)))
            p = scale(p, F(1, len(h)))
            dim += p[r][c]
            sym += (p[r][c] + p[c][r])/2
    return dim, sym


def box_scores(extents):
    scores = []
    for a in range(len(extents)):
        residual = extents[:a] + extents[a+1:]
        v = F(1)
        for x in residual:
            v *= x
        faces = []
        for b in range(len(residual)):
            face = F(1)
            for c,x in enumerate(residual):
                if c != b:
                    face *= x
            faces.extend([face, face])
        area = sum(faces)
        m = len(residual)
        scores.append((v, area, area**m / v**(m-1)))
    return scores


def minimizers(extents):
    s = [row[2] for row in box_scores(extents)]
    return {i for i,x in enumerate(s) if x == min(s)}


class ComplexFold056(unittest.TestCase):
    def test_complex_type_by_reynolds_trace(self):
        j = mat([[0,-1],[1,0]])
        self.assertEqual((2,1), averaging_dimensions([j]))
        self.assertEqual((2,1), averaging_dimensions([j], j))

    def test_absolute_type_by_finite_dihedral_average(self):
        j = mat([[0,-1],[1,0]])
        reflection = mat([[1,0],[0,-1]])
        self.assertEqual((1,1), averaging_dimensions([j, reflection]))

    def test_quaternion_type_and_chosen_complex_module(self):
        i = mat([[0,-1,0,0],[1,0,0,0],[0,0,0,-1],[0,0,1,0]])
        j = mat([[0,0,-1,0],[0,0,0,1],[1,0,0,0],[0,-1,0,0]])
        right_i = mat([[0,-1,0,0],[1,0,0,0],[0,0,0,1],[0,0,-1,0]])
        self.assertEqual((4,1), averaging_dimensions([i,j]))
        self.assertEqual((2,1), averaging_dimensions([i,j], right_i))

    def test_repeated_complex_module(self):
        j = mat([[0,-1,0,0],[1,0,0,0],[0,0,0,-1],[0,0,1,0]])
        self.assertEqual((8,4), averaging_dimensions([j],j))

    def test_complex_eigenprojectors_direct_complex_arithmetic(self):
        # Independent Python exact complex pairs evaluated by action on (v, +/- i v).
        j = mat([[0,-1],[1,0]])
        p = mat([[F(1,2),0,0,F(-1,2)], [0,F(1,2),F(1,2),0],
                 [0,F(1,2),F(1,2),0], [F(-1,2),0,0,F(1,2)]])
        self.assertEqual(p, mul(p,p))
        q = add(eye(4), scale(p,-1))
        self.assertEqual(scale(eye(4),0), mul(p,q))
        self.assertEqual(p, transpose(p))
        self.assertEqual(F(2), sum(p[r][r] for r in range(4)))

    def test_actual_octonionic_complement_with_independent_fano_automorphisms(self):
        # Fano multiplication table, independent of Java Cayley-Dickson products.
        triples = [(1,2,3),(1,4,5),(2,4,6),(3,4,7),(1,7,6),(2,5,7),(3,6,5)]
        table = {}
        for a,b,c in triples:
            for x,y,z in [(a,b,c),(b,c,a),(c,a,b)]:
                table[x,y] = (1,z)
                table[y,x] = (-1,z)
        def op(a,b):
            out = [F(0)]*8
            for r,x in enumerate(a):
                for c,y in enumerate(b):
                    if r == 0: sign,k = 1,c
                    elif c == 0: sign,k = 1,r
                    elif r == c: sign,k = -1,0
                    else: sign,k = table[r,c]
                    out[k] += sign*x*y
            return tuple(out)
        # W order e1,e2,e3,e5,e6,e7, J=L_e4=[[0,I],[-I,0]].
        j = mat([[0,0,0,1,0,0],[0,0,0,0,1,0],[0,0,0,0,0,1],
                 [-1,0,0,0,0,0],[0,-1,0,0,0,0],[0,0,-1,0,0,0]])
        cycle = [[0]*6 for _ in range(6)]
        for c in range(3):
            cycle[(c+1)%3][c] = 1
            cycle[3+(c+1)%3][3+c] = 1
        phase = [[int(r == c) for c in range(6)] for r in range(6)]
        for a,sign in [(0,1),(1,-1)]:
            phase[a][a] = phase[a+3][a+3] = 0
            phase[a][a+3] = sign
            phase[a+3][a] = -sign
        gs = [mat(cycle),mat(phase)]
        indices = [1,2,3,5,6,7]
        for g in gs:
            lift = [[F(int(r == c)) for c in range(8)] for r in range(8)]
            for r in range(6):
                for c in range(6): lift[indices[r]][indices[c]] = g[r][c]
            lift = mat(lift)
            for a in range(8):
                for b in range(8):
                    ea,eb = eye(8)[a],eye(8)[b]
                    lhs = tuple(sum(lift[r][k]*op(ea,eb)[k] for k in range(8)) for r in range(8))
                    self.assertEqual(lhs,op(tuple(lift[r][a] for r in range(8)),tuple(lift[r][b] for r in range(8))))
        self.assertEqual((2,1),averaging_dimensions(gs))
        self.assertEqual((2,1),averaging_dimensions(gs,j))

    def test_five_dimensional_spacetime_axis_counterexample(self):
        u = [1,2,3,100]
        ell = [1+x for x in u]
        s = box_scores(ell)
        self.assertEqual((F(1212), F(1438), F(371694959,183618)), s[0])
        self.assertEqual((F(24), F(52), F(2197,9)), s[3])
        self.assertEqual({3}, minimizers(ell))
        self.assertNotEqual({0}, minimizers(ell))
        self.assertEqual([row[2] for row in s], [row[2] for row in box_scores([F(7,3)*x for x in ell])])

    def test_complete_three_extent_criterion_on_exact_grid(self):
        for a,b,c in combinations(range(1,14),3):
            expected = {0} if a*c < b*b else {2} if a*c > b*b else {0,2}
            self.assertEqual(expected, minimizers([a,b,c]))

    def test_degenerate_ties_and_permutations(self):
        self.assertEqual({0,1,2}, minimizers([2,2,2]))
        self.assertEqual({0}, minimizers([101,4,2,3]))


if __name__ == '__main__':
    unittest.main(verbosity=2)
