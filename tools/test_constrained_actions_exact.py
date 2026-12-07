"""Independent Fraction oracles for the December 7 finite claims, not an SM spectrum."""
from fractions import Fraction as F
import itertools
import unittest


def det(x):
    return x[0] * x[2] - x[1] ** 2


def pair(x, y):
    trace = x[0] * y[0] + 2 * x[1] * y[1] + x[2] * y[2]
    determinant = det(x) * det(y)
    delta = trace ** 2 - 4 * determinant
    return max(delta, F(0)) / 2, max(trace ** 2, 4 * determinant)


def values(z):
    atoms = [z[i:i + 4] for i in range(0, len(z), 4)]
    action = boundedness = F(0)
    for w, *x in atoms:
        for v, *y in atoms:
            lagrangian, b = pair(x, y)
            action += w * v * lagrangian
            boundedness += w * v * b
    return action, sum(a[0] for a in atoms), sum(w * (a + d) for w, a, b, d in atoms), boundedness


def derivative(z, direction, which, order):
    # Exact through degree six on a fixed branch; no Java production formulas used.
    h = F(1, 10000)
    coefficients = [-1, 9, -45, 0, 45, -9, 1] if order == 1 else [2, -27, 270, -490, 270, -27, 2]
    return sum(c * values([x + h * k * d for x, d in zip(z, direction)])[which]
               for k, c in zip(range(-3, 4), coefficients)) / (h ** order * (60 if order == 1 else 180))


class ConstrainedAndFieldExactTest(unittest.TestCase):
    def test_seven_point_stencil_is_exact_for_every_monomial_through_degree_six(self):
        for degree in range(7):
            a = sum(c * F(k) ** degree for k, c in zip(range(-3, 4), [-1, 9, -45, 0, 45, -9, 1])) / 60
            b = sum(c * F(k) ** degree for k, c in zip(range(-3, 4), [2, -27, 270, -490, 270, -27, 2])) / 180
            self.assertEqual(a, 1 if degree == 1 else 0)
            self.assertEqual(b, 2 if degree == 2 else 0)

    def test_one_atom_equality_multiplier_has_wrong_upper_bound_sign(self):
        z = list(map(F, [1, 2, 0, -1]))
        self.assertEqual(values(z), (F(9, 2), 1, 1, 25))
        # V and Trace fixed: da=-dd. dS/dB=1/10, so KKT kappa=-1/10.
        direction = list(map(F, [0, 1, 0, -1]))
        ds = derivative(z, direction, 0, 1)
        db = derivative(z, direction, 3, 1)
        self.assertEqual(-ds / db, F(-1, 10))
        smaller = list(map(F, [1, F(199, 100), 0, F(-99, 100)]))
        self.assertEqual(values(smaller)[1:3], values(z)[1:3])
        self.assertLess(values(smaller)[0], values(z)[0])
        self.assertLess(values(smaller)[3], values(z)[3])

    def test_weight_operator_cross_terms_and_both_spectral_branches(self):
        direction = list(map(F, [1, 1, 1, 0, -1, 0, 1, -1]))
        for x in ([3, 1, -1], [1, 2, -2]):
            z = [F(1, 3), F(2), F(0), F(-1), F(2, 3), *map(F, x)]
            self.assertEqual(derivative(z, direction, 1, 1), 0)
            self.assertEqual(derivative(z, direction, 2, 2), 4)
            for f in (0, 3):
                self.assertEqual(derivative(z, [2 * d for d in direction], f, 1), 2 * derivative(z, direction, f, 1))
                self.assertEqual(derivative(z, [2 * d for d in direction], f, 2), 4 * derivative(z, direction, f, 2))

    def test_all_small_scalar_lifts_have_only_zero_leibniz_solution(self):
        for entries in itertools.product((-1, 0, 1), repeat=4):
            k = [entries[:2], entries[2:]]
            residual = [int(s == t) * k[r][s] - k[r][s] * int(r == t) - int(r == s) * k[r][t]
                        for r, s, t in itertools.product(range(2), repeat=3)]
            self.assertEqual(not any(residual), not any(entries))
            product = [int(s == t) * k[r][s] - k[r][s] * k[r][t]
                       for r, s, t in itertools.product(range(2), repeat=3)]
            self.assertEqual(not any(product), all(all(x in (0, 1) for x in row) and sum(row) <= 1 for row in k))

    def test_linear_quotient_does_not_imply_product_quotient(self):
        # Sum F=(1,1), K=((2,1),(1,2)), barK=3: FK=barK F.
        self.assertEqual((2 + 1, 1 + 2), (3, 3))
        f = lambda x: x[0] + x[1]
        x, y = (1, 0), (0, 1)
        self.assertNotEqual(f((x[0] * y[0], x[1] * y[1])), f(x) * f(y))


if __name__ == '__main__':
    unittest.main()
