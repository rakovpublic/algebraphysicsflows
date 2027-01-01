#!/usr/bin/env python3
"""Independent exact rational counterexamples to Session 133 separate-trace claim."""
from fractions import Fraction as Q


def run():
    # Exact certified overlap parent: H=-2I, sign(H)=-I, a=1.
    for pairs in (1, 2, 4):
        gamma = [Q(1), Q(-1)] * pairs
        h = [Q(-2)] * len(gamma)
        eps = [Q(-1)] * len(gamma)
        assert all(e == z / abs(z) for e, z in zip(eps, h))
        d = [1 + g * e for g, e in zip(gamma, eps)]
        zero = [j for j, x in enumerate(d) if x == 0]
        nonzero = [j for j, x in enumerate(d) if x != 0]
        index = sum((g - e) / 2 for g, e in zip(gamma, eps))
        assert index == sum(gamma[j] for j in zero) == pairs
        assert sum(gamma) == 0
        assert sum(gamma[j] for j in nonzero) == -index
        assert sum(-eps[j] for j in nonzero) == index
        assert all(d[j] * (-eps[j]) == -gamma[j] * d[j] for j in range(len(d)))
        assert all(d[j] != 0 for j in nonzero)
    # Counterexample to the reported diagonal spectral lower bound.
    h2 = [[Q(5), Q(4)], [Q(4), Q(5)]]
    assert h2[0][0] == 5 and h2[1][1] == 5
    assert (h2[0][0] - h2[0][1]) == 1  # eigenvector (1,-1)
    # Counterexample to mistaking multistep graph range for component leakage.
    H = [[Q(0), Q(1), Q(0)], [Q(1), Q(0), Q(1)], [Q(0), Q(1), Q(0)]]
    assert H[0][2] == 0 and sum(H[0][k] * H[k][2] for k in range(3)) == 1
    chain = [[Q(2), Q(3), Q(0)], [Q(3), Q(2), Q(4)], [Q(0), Q(4), Q(2)]]
    square = [[sum(chain[i][k] * chain[k][j] for k in range(3))
               for j in range(3)] for i in range(3)]
    poly = [[(Q(11) if i == j else Q(0)) + 9 * chain[i][j] - square[i][j]
             for j in range(3)] for i in range(3)]
    poly = [[x / 25 for x in row] for row in poly]
    assert poly[0][2] == Q(-12, 25)
    assert [[sum(poly[i][k] * poly[k][j] for k in range(3))
             for j in range(3)] for i in range(3)] == [
                 [Q(1 if i == j else 0) for j in range(3)] for i in range(3)]
    assert all(z * s > 0 for z, s in zip((-3, 2, 7), (-1, 1, 1)))
    # Exact GW overlap with gamma=diag(1,-1), sign=[[0,1],[1,0]],
    # D=I+gamma sign; domain {0}, exterior {1}. Boundary defect = +1.
    gamma = [Q(1), Q(-1)]
    sign = [[Q(0), Q(1)], [Q(1), Q(0)]]
    d = [[Q(1 if i == j else 0) + gamma[i]*sign[i][j]
          for j in range(2)] for i in range(2)]
    assert d == [[Q(1), Q(1)], [Q(-1), Q(1)]]
    assert 2*d[0][0]*gamma[0] - d[0][0]*gamma[0]*d[0][0] == d[0][1]*gamma[1]*d[1][0] == 1
    print('PASS: exact traces at indices 1,2,4; gap/chain controls; quadratic sign; positive boundary defect')


if __name__ == '__main__':
    run()
