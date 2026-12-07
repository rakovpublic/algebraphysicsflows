"""Independent Fraction/combinatorial checks for the mandate increment.

Run with python3 -m unittest discover -s tools -p 'test_*.py'.
These are independent finite checks, not Java execution or a physical SM proof.
"""
from fractions import Fraction as F
from itertools import combinations
from math import comb
import unittest


def product(a, b):
    return [[sum(a[i][k] * b[k][j] for k in range(2))
             for j in range(2)] for i in range(2)]


def determinant(a):
    return a[0][0] * a[1][1] - a[0][1] * a[1][0]


def spectral_data(a, b):
    p = product(a, b)
    t = p[0][0] + p[1][1]
    d = determinant(p)
    delta = t*t - 4*d
    second_moment = 2*d if delta < 0 else t*t - 2*d
    squared_sum = 4*d if delta < 0 else (t*t if d >= 0 else delta)
    lagrangian = max(delta, F(0))/2 if d >= 0 else t*t/2
    return second_moment, squared_sum, lagrangian


class MandateIndependentExactTests(unittest.TestCase):
    def test_rooted_word_counts(self):
        for lower in range(1, 7):
            for upper in range(1, 7):
                words = set(combinations(range(1, lower+upper), lower-1))
                self.assertEqual(len(words), comb(lower+upper-1, lower-1))

    def test_two_state_blocking_obstruction_for_positive_rational_fugacities(self):
        for g in [F(1, 10), F(1, 4), F(1, 2), F(3, 4)]:
            t = [[g**2, g**3], [2*g**3, 3*g**4]]
            b = product(t, t)
            residual = 2*b[0][0]*b[1][1] - 3*b[0][1]*b[1][0]
            self.assertEqual(residual, -2*g**10*(1+5*g**2+9*g**4))
            self.assertLess(residual, 0)

    def test_strip_tail_bounds(self):
        for g in [F(0), F(1, 4), F(1, 2)]:
            cutoff = 8
            def t(l, m):
                return comb(l+m-1, l-1) * g**(l+m)
            for l in range(1, 5):
                total = (g/(1-g))**l-g**l
                row_tail = total-sum(t(l, m) for m in range(1, cutoff+1))
                self.assertGreaterEqual(row_tail, sum(t(l, m) for m in range(cutoff+1, 80)))
                for n in range(1, 5):
                    m = cutoff+1
                    ratio = g*g*F((l+m)*(m+n), m*(m+1))
                    self.assertLess(ratio, 1)
                    bound = t(l, m)*t(m, n)/(1-ratio)
                    tail = sum(t(l, k)*t(k, n) for k in range(m, 80))
                    self.assertGreaterEqual(bound, tail)
                    self.assertEqual(F(1,l)*t(l,n), F(1,n)*t(n,l))

    def test_cfs_spectral_definitions_and_corrected_boundedness(self):
        operators = [((F(2), F(0)), (F(0), F(-1))),
                     ((F(1), F(0)), (F(0), F(-1))),
                     ((F(1), F(1,10)), (F(1,10), F(-1))),
                     ((F(0), F(1)), (F(1), F(0))),
                     ((F(3), F(0)), (F(0), F(-1)))]
        old = corrected = action = F(0)
        for a in operators:
            for b in operators:
                moment, squared_sum, lagrangian = spectral_data(a, b)
                self.assertEqual(lagrangian, moment-squared_sum/2)
                old += moment/25
                corrected += squared_sum/25
                action += lagrangian/25
        self.assertEqual(old, F(1354601,125000))
        self.assertEqual(corrected, F(998101,62500))
        self.assertEqual(action, F(713,250))
        self.assertNotEqual(old, corrected)

    def test_single_operator_directional_derivatives_from_polynomial_coefficients(self):
        # x(t)=diag(2+t,-1), S(t)=((2+t)^2-1)^2/2.
        def action(t):
            a = ((2+t,F(0)),(F(0),F(-1)))
            return spectral_data(a,a)[2]
        h=F(1,100)
        first=(action(-2*h)-8*action(-h)+8*action(h)-action(2*h))/(12*h)
        second=(-action(2*h)+16*action(h)-30*action(0)+16*action(-h)-action(-2*h))/(12*h*h)
        self.assertEqual(first, F(12))
        self.assertEqual(second, F(22))

    def test_diamond_mobius_by_interval_recursion(self):
        order = {(0,0),(1,1),(2,2),(3,3),(0,1),(0,2),(0,3),(1,3),(2,3)}
        mu = {}
        for x in range(4):
            for y in range(x,4):
                mu[x,y] = (F(1) if x == y else
                           -sum(mu[x,k] for k in range(x,y) if (k,y) in order)
                           if (x,y) in order else F(0))
        self.assertEqual(mu[0,3], F(1))
        for x in range(4):
            for y in range(4):
                convolution = sum(mu.get((x,k), F(0)) for k in range(4) if (k,y) in order)
                self.assertEqual(convolution, F(x == y))


if __name__ == '__main__':
    unittest.main()
