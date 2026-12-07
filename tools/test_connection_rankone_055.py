"""Independent Fraction certificates, not a replacement for native Maven tests."""
from fractions import Fraction as F
import itertools
import unittest


def mul(x, y):
    return tuple(tuple(sum(x[i][k] * y[k][j] for k in range(2)) for j in range(2)) for i in range(2))


def tr(x):
    return x[0][0] + x[1][1]


def det(x):
    return x[0][0] * x[1][1] - x[0][1] * x[1][0]


def lag(x, y):
    z = mul(x, y)
    return max(tr(z) ** 2 - 4 * det(z), F(0)) / 2


def scale(x, t):
    return tuple(tuple(t * a for a in row) for row in x)


def projector(p, q):
    norm = F(p * p + q * q)
    return ((F(p * p) / norm, F(p * q) / norm), (F(p * q) / norm, F(q * q) / norm))


P = [projector(1, 0), projector(0, 1), projector(1, 1), projector(1, -1)]


class ConnectionRankOne055(unittest.TestCase):
    def test_four_projectors_attain_restricted_bound(self):
        for v, t in itertools.product([F(1), F(2, 3), F(7)], [F(0), F(1), F(3, 2)]):
            xs = [scale(p, t / v) for p in P]
            s = sum(v * v / 16 * lag(x, y) for x in xs for y in xs)
            self.assertEqual(s, 3 * t ** 4 / (16 * v ** 2))
        self.assertNotEqual(mul(P[0], P[2]), mul(P[2], P[0]))

    def test_variable_trace_moment_gap_identity(self):
        directions = [projector(p, q) for p, q in [(1, 0), (0, 1), (1, 2), (2, -1), (2, 3)]]
        for seed in range(12):
            ws = [F(1 + (seed + k) % 4, 11) for k in range(5)]
            xs = [scale(p, F((2 * seed + k) % 5, 3)) for k, p in enumerate(directions)]
            ts = [tr(x) for x in xs]
            vs = [(x[0][0] - x[1][1], 2 * x[0][1]) for x in xs]
            v, t = sum(ws), sum(w * a for w, a in zip(ws, ts))
            mass = sum(w * a * a for w, a in zip(ws, ts))
            mean = [sum(w * a * b[j] for w, a, b in zip(ws, ts, vs)) for j in range(2)]
            moment = [[sum(w * a[i] * a[j] for w, a in zip(ws, vs)) for j in range(2)] for i in range(2)]
            gaps = [F(3, 16) * (mass ** 2 - t ** 4 / v ** 2), sum(a * a for a in mean) / 4,
                    sum((moment[i][j] - (mass / 2 if i == j else 0)) ** 2 for i in range(2) for j in range(2)) / 8]
            action = sum(ws[i] * ws[j] * lag(xs[i], xs[j]) for i in range(5) for j in range(5))
            self.assertEqual(action - F(3, 16) * t ** 4 / v ** 2, sum(gaps))
            self.assertTrue(all(g >= 0 for g in gaps))

    def test_full_real_admissible_insertion_EL_identity(self):
        checked = 0
        for a, b, c in itertools.product(range(-4, 5), repeat=3):
            x = ((F(a), F(b)), (F(b), F(c)))
            if det(x) > 0:
                continue
            u = sum(lag(x, p) for p in P) / 4
            ell = u - F(3, 8) * tr(x) + F(3, 16)
            self.assertEqual(ell, F(3, 16) * (tr(x) - 1) ** 2 - det(x) / 4)
            self.assertGreaterEqual(ell, 0)
            checked += 1
        self.assertGreater(checked, 500)

    def test_complex_domain_is_genuinely_different(self):
        # Complex Pauli six-projector Bloch vectors: dot=0 for different axes.
        ns = [tuple(s if k == j else 0 for k in range(3)) for j in range(3) for s in [-1, 1]]
        action = sum(F(1 + sum(a * b for a, b in zip(x, y))) ** 2 / (8 * 36) for x in ns for y in ns)
        self.assertEqual(action, F(1, 6))
        self.assertLess(action, F(3, 16))
        # Actual complex rank-one support insertion, not an extrapolation of the
        # real-symmetric production class. Put +/-y projectors into the real x/z frame.
        real_frame = [tuple(s if k == j else 0 for k in range(3)) for j in [0, 2] for s in [-1, 1]]
        imaginary_pair = [(0, -1, 0), (0, 1, 0)]
        support = real_frame + imaginary_pair
        for e in [F(0), F(1, 100), F(1, 10), F(1, 3), F(1)]:
            weights = [(1 - e) / 4] * 4 + [e / 2] * 2
            direct = sum(weights[i] * weights[j] * F(1 + sum(a * b for a, b in zip(x, y))) ** 2 / 8
                         for i, x in enumerate(support) for j, y in enumerate(support))
            self.assertEqual(direct, F(3, 16) - e / 8 + F(3, 16) * e * e)
            if 0 < e < F(2, 3):
                self.assertLess(direct, F(3, 16))
            if e == F(1, 3):
                self.assertEqual(direct, F(1, 6))
        # Six-projector measure's supporting EL inequality for general rational
        # Hermitian 2x2 x=(t I+v.sigma)/2, not only real-symmetric insertions.
        for t, vx, vy, vz in itertools.product(range(-2, 3), repeat=4):
            vec = (vx, vy, vz)
            determinant = F(t * t - sum(v * v for v in vec), 4)
            if determinant > 0:
                continue
            u = sum(F(t + sum(a * b for a, b in zip(vec, direction))) ** 2 / 8 for direction in ns) / 6
            self.assertEqual(u, (F(t * t) - determinant) / 6)
            ell = u - F(t, 3) + F(1, 6)
            self.assertEqual(ell, (F((t - 1) ** 2) - determinant) / 6)
            self.assertGreaterEqual(ell, 0)

    def test_scalar_connection_leibniz_and_frame_covariance(self):
        for k, u, x, y, b0, b1, g0, g1 in itertools.product([F(-1), F(2)], repeat=8):
            nabla = lambda a, b: k * (u * b - a)
            self.assertEqual(nabla(x * b0, y * b1), nabla(x, y) * b1 + x * k * (b1 - b0))
            up = g0 * u / g1
            self.assertEqual(k * (up * g1 * y - g0 * x), g0 * nabla(x, y))

    def test_first_variation_is_not_automatically_full_quadratic_positivity(self):
        # The proof retains the signed quadratic term instead of discarding it.
        nu = ((F(2), F(0)), (F(0), F(-1)))
        base = sum(lag(x, y) for x in P for y in P) / 16
        cross = sum(lag(nu, p) for p in P) / 4
        for e in [F(1, 100), F(1, 10), F(1, 2)]:
            xs, ws = P + [nu], [(1 - e) / 4] * 4 + [e]
            direct = sum(ws[i] * ws[j] * lag(xs[i], xs[j]) for i in range(5) for j in range(5))
            self.assertEqual(direct, (1 - e) ** 2 * base + 2 * e * (1 - e) * cross + e ** 2 * lag(nu, nu))
        self.assertGreaterEqual(2 * (cross - base), 0)


if __name__ == '__main__':
    unittest.main()
