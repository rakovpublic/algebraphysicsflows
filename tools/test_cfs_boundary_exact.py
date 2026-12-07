"""Independent Fraction/native-definition checks for CFS boundary task 054.
No Java jet formulas, floating point, or Standard Model input tables are used.
"""
from fractions import Fraction as F
from itertools import product
import unittest


def det(x):
    a, b, d = x
    return a*d-b*b


def trace_product(x, y):
    a, b, d = x
    e, f, g = y
    return a*e+2*b*f+d*g


def functionals(xs, ws):
    s = b = F(0)
    for i, j in product(range(len(xs)), repeat=2):
        q = trace_product(xs[i], xs[j])**2
        four_det = 4*det(xs[i])*det(xs[j])
        s += ws[i]*ws[j]*max(q-four_det, 0)/2
        b += ws[i]*ws[j]*max(q, four_det)
    return s, b, sum(ws), sum(w*(x[0]+x[2]) for w, x in zip(ws, xs))


def shift(xs, ws, us, dw, t):
    return functionals([tuple(a+t*c for a, c in zip(x, u)) for x, u in zip(xs, us)],
                       [w+t*v for w, v in zip(ws, dw)])


def interpolate_at_zero(xs, ws, us, dw, which):
    # Recover the entire right polynomial from seven one-sided definition values.
    nodes = [F(k, 100000) for k in range(1, 8)]
    out = [F(0)]*7
    for i, t in enumerate(nodes):
        p = [F(1)]
        denom = F(1)
        for j, v in enumerate(nodes):
            if i == j:
                continue
            nxt = [F(0)]*(len(p)+1)
            for k, a in enumerate(p):
                nxt[k] -= v*a
                nxt[k+1] += a
            p = nxt
            denom *= t-v
        value = shift(xs, ws, us, dw, t)[which]/denom
        out = [a+value*c for a, c in zip(out, p)]
    return out


P = [(F(1), F(0), F(0)), (F(0), F(0), F(1)),
     (F(9, 25), F(12, 25), F(16, 25)),
     (F(16, 25), F(-12, 25), F(9, 25))]


class CFSBoundaryIndependentTest(unittest.TestCase):
    def test_feasible_support_insertion_and_complete_removal(self):
        for e in [F(0), F(1, 100), F(1, 3), F(1, 2), F(1)]:
            s, b, volume, trace = functionals(P, [(1-e)/2]*2+[e/2]*2)
            self.assertEqual(s, F(1, 4)-F(144, 625)*e*(1-e))
            self.assertEqual(b, 2*s)
            self.assertLessEqual(b, F(1, 2))
            self.assertEqual((volume, trace), (1, 1))

    def test_one_sided_degree_six_interpolation_includes_zero_weight_pairs(self):
        ws = [F(1, 2), F(1, 2), F(0), F(0)]
        us = [(F(0),)*3]*4
        dw = [F(-1, 2)]*2+[F(1, 2)]*2
        for which, expected in [(0, [F(1, 4), F(-144, 625), F(144, 625)]),
                                (1, [F(1, 2), F(-288, 625), F(288, 625)])]:
            coeff = interpolate_at_zero(P, ws, us, dw, which)
            self.assertEqual(coeff, expected+[F(0)]*4)

    def test_commuting_moment_identity_and_sharp_bounds(self):
        diagonal = [(F(a), F(0), F(d)) for a, d in product(range(-2, 3), repeat=2) if a*d <= 0]
        for x, y in product(diagonal, repeat=2):
            ws = [F(1, 3), F(2, 3)]
            s, b, volume, trace = functionals([x, y], ws)
            a = sum(w*z[0]**2 for w, z in zip(ws, [x, y]))
            d = sum(w*z[2]**2 for w, z in zip(ws, [x, y]))
            e = sum(w*abs(z[0]*z[2]) for w, z in zip(ws, [x, y]))
            self.assertEqual(s, (a*a+d*d-2*e*e)/2)
            self.assertEqual(b, a*a+d*d+2*e*e)
            self.assertGreaterEqual(s, trace**4/(4*volume**2))
            self.assertGreaterEqual(b, trace**4/(2*volume**2))

    def test_nonzero_trace_competitor_scales_and_zero_trace_exception(self):
        for h in [F(-2), F(3, 2)]:
            xs = [tuple(h*a for a in p) for p in P]
            s, b, volume, trace = functionals(xs, [F(3, 4)]*4)
            scale = trace**4/volume**2
            self.assertEqual(s, F(481, 2500)*scale)
            self.assertEqual(b, F(481, 1250)*scale)
            self.assertLess(s, scale/4)
            self.assertLess(b, scale/2)
        self.assertEqual(functionals([(F(0),)*3], [F(1)])[:2], (0, 0))

    def test_discriminant_cusp_has_nonadditive_directional_derivatives(self):
        xs = [(F(1), F(0), F(-1)), (F(2), F(1), F(0))]
        self.assertEqual(trace_product(*xs)**2-4*det(xs[0])*det(xs[1]), 0)
        derivatives = []
        for sign in [-1, 1]:
            us = [(F(0),)*3, (F(sign), F(0), F(0))]
            derivatives.append(interpolate_at_zero(xs, [F(1, 2)]*2, us, [F(0)]*2, 0)[1])
        self.assertEqual(sum(derivatives), 1)  # impossible for a linear differential

    def test_zero_first_boundedness_derivative_is_not_feasibility(self):
        xs, ws = [(F(1), F(0), F(-1))], [F(1)]
        coeff = interpolate_at_zero(xs, ws, [(F(0), F(1), F(0))], [F(0)], 1)
        self.assertEqual(coeff, [F(4), F(0), F(8), F(0), F(4), F(0), F(0)])
        self.assertGreater(shift(xs, ws, [(F(0), F(1), F(0))], [F(0)], F(1, 100))[1], 4)


if __name__ == '__main__':
    unittest.main(verbosity=2)
