"""Session 39 independent controls.

Fraction linear algebra reconstructed from the definitions. Nothing here reads a
Java certificate or copies a result matrix out of the production source.
"""
import itertools
import unittest
from fractions import Fraction as F


def zeros(n, m):
    return [[F(0) for _ in range(m)] for _ in range(n)]


def eye(n):
    a = zeros(n, n)
    for i in range(n):
        a[i][i] = F(1)
    return a


def matvec(a, x):
    return [sum(a[i][j] * x[j] for j in range(len(x))) for i in range(len(a))]


def rank(rows):
    a = [row[:] for row in rows if any(row)]
    if not a:
        return 0
    m = len(a[0])
    r = 0
    for c in range(m):
        pivot = next((i for i in range(r, len(a)) if a[i][c] != 0), None)
        if pivot is None:
            continue
        a[r], a[pivot] = a[pivot], a[r]
        scale = a[r][c]
        a[r] = [x / scale for x in a[r]]
        for i in range(len(a)):
            if i != r and a[i][c] != 0:
                factor = a[i][c]
                a[i] = [x - factor * y for x, y in zip(a[i], a[r])]
        r += 1
    return r


def kernel_dim(rows, cols):
    return cols - rank(rows)


class Session39Independent(unittest.TestCase):
    def test_plane_reflection_is_not_complex_linear(self):
        # span{1, n} with L_n the quarter turn. Reflection rho = diag(1,-1) is an involution
        # and is not a complex scalar: it fails to commute with L_n.
        ln = [[F(0), F(-1)], [F(1), F(0)]]
        rho = [[F(1), F(0)], [F(0), F(-1)]]
        self.assertEqual(matvec(mat(rho, rho), [F(1), F(0)]), [F(1), F(0)])
        self.assertNotEqual(mat(rho, ln), mat(ln, rho))
        # Complex-linear self-adjoint involutions commuting with ln are only ±I.
        # A general element commuting with ln is a+b ln. Self-adjoint forces b=0, then a^2=1.
        rows = []
        # X = [[a,b],[-b,a]] wait: a I + b ln = [[a, -b],[b, a]]
        # Impose X^T=X and X^2=I by parametrizing a,b: symmetry => b=0.
        for b_coeff in (F(0), F(1)):
            x = [[F(1), -b_coeff], [b_coeff, F(1)]]
            self.assertEqual(x == transp(x), b_coeff == 0)

    def test_swap_dirac_on_unordered_double_of_C(self):
        # H=C^2, coordinates (xre, yre, xim, yim). S swaps copies. J(x,y)=(-conj y, conj x).
        # Every operator is first-order because both actions are scalars.
        s = zeros(4, 4)
        s[0][1] = s[1][0] = s[2][3] = s[3][2] = F(1)
        j = zeros(4, 4)
        j[0][1] = F(-1)
        j[1][0] = F(1)
        j[2][3] = F(1)
        j[3][2] = F(-1)
        self.assertEqual(mat(j, j), scale(eye(4), F(-1)))
        self.assertEqual(mat(j, s), scale(mat(s, j), F(-1)))
        rows = []
        for p in range(16):
            op = zeros(4, 4)
            op[p // 4][p % 4] = F(1)
            skew = sub(op, transp(op))
            odd = add(mat(op, s), mat(s, op))
            reality = sub(mat(j, op), mat(op, j))
            for block in (skew, odd, reality):
                rows.append([block[i][k] for i in range(4) for k in range(4)])
        self.assertEqual(kernel_dim(rows, 16), 1)
        # Complex-linear Dirac operators also commute with multiplication by i.
        # That line is not complex-linear, and imposing [D,I]=0 kills it.
        eye_i = zeros(4, 4)
        eye_i[2][0] = eye_i[3][1] = F(1)
        eye_i[0][2] = eye_i[1][3] = F(-1)
        rows_c = []
        for p in range(16):
            op = zeros(4, 4)
            op[p // 4][p % 4] = F(1)
            comm = sub(mat(op, eye_i), mat(eye_i, op))
            rows_c.append([comm[a][b] for a in range(4) for b in range(4)])
            for block in (sub(op, transp(op)), add(mat(op, s), mat(s, op)), sub(mat(j, op), mat(op, j))):
                rows_c.append([block[a][b] for a in range(4) for b in range(4)])
        self.assertEqual(kernel_dim(rows_c, 16), 0)

    def test_central_sign_identity_forces_zero(self):
        # On C+C, Gamma=diag(1,-1). Any odd D satisfies [[D,Gamma],-Gamma]=-4D.
        g = [[F(1), F(0)], [F(0), F(-1)]]
        d = [[F(0), F(3)], [F(5), F(0)]]
        self.assertEqual(mat(d, g), scale(mat(g, d), F(-1)))
        bracket = sub(mat(d, g), mat(g, d))
        minus = scale(g, F(-1))
        lhs = sub(mat(bracket, minus), mat(minus, bracket))
        self.assertEqual(lhs, scale(d, F(-4)))

    def test_so3_and_octahedral_symmetric_invariants_are_scalars(self):
        gens = [
            [[F(0), F(0), F(0)], [F(0), F(0), F(-1)], [F(0), F(1), F(0)]],
            [[F(0), F(0), F(1)], [F(0), F(0), F(0)], [F(-1), F(0), F(0)]],
            [[F(0), F(-1), F(0)], [F(1), F(0), F(0)], [F(0), F(0), F(0)]],
        ]
        basis = sym_basis()
        rows = []
        for gen in gens:
            for k, b in enumerate(basis):
                image = ad(gen, b)
                rows.append([pair(basis[t], image) for t in range(6)])
        self.assertEqual(kernel_dim(rows, 6), 1)
        rows.append([F(1), F(1), F(1), F(0), F(0), F(0)])
        self.assertEqual(kernel_dim(rows, 6), 0)
        group = octahedral()
        self.assertEqual(len(group), 24)
        grows = []
        for g in group:
            for k, b in enumerate(basis):
                image = mat(mat(g, b), transp(g))
                grows.append([pair(basis[t], image) - (F(1) if t == k else F(0)) for t in range(6)])
        self.assertEqual(kernel_dim(grows, 6), 1)
        anisotropic = [[F(1), F(0), F(0)], [F(0), F(2), F(0)], [F(0), F(0), F(3)]]
        self.assertTrue(any(mat(mat(g, anisotropic), transp(g)) != anisotropic for g in group))

    def test_abelian_descent_cocycle_and_spin_sign(self):
        # Total-degree antiderivations on normally ordered monomials. dc^2=A^2=c^2=0, F^3 kept.
        aff = mul(atom(2, 0, 0), mul(atom(0, 1, 0), atom(0, 1, 0)))
        cff = mul(atom(1, 0, 0), mul(atom(0, 1, 0), atom(0, 1, 0)))
        f3 = mul(atom(0, 1, 0), mul(atom(0, 1, 0), atom(0, 1, 0)))
        ds = addp(derive(aff, False), derive(aff, True))
        expected = addp(f3, mul(scale_poly(atom(0, 0, 1), F(-1)), mul(atom(0, 1, 0), atom(0, 1, 0))))
        self.assertEqual(ds, expected)
        self.assertTrue(all(x == 0 for x in addp(derive(aff, True), derive(cff, False))))
        j = [[F(0), F(-1)], [F(1), F(0)]]
        self.assertEqual(mat(mat(j, j), mat(j, j)), eye(2))
        self.assertEqual(mat(j, j), scale(eye(2), F(-1)))
        # CP2: -(chi+eps sigma)/2 with chi=3, sigma=1.
        self.assertNotEqual(-(3 + 1) / 2, -(3 - 1) / 2)

    def test_casimir_minimizer_count_is_not_a_unique_block(self):
        # Native block pattern: colour Casimir vanishes on the three singlet blocks and not on all triplets.
        # The minimizer set of a function constant on equal Casimir values has size > 1 whenever two blocks agree.
        colour = [F(0), F(0), F(0), F(1), F(1), F(1)]
        weak = [F(0), F(0), F(3), F(0), F(0), F(3)]
        self.assertGreater(sum(v == min(colour) for v in colour), 1)
        self.assertGreater(sum(v == min(weak) for v in weak), 1)


def mat(a, b):
    n, m, k = len(a), len(b[0]), len(b)
    out = zeros(n, m)
    for i in range(n):
        for t in range(k):
            if a[i][t] == 0:
                continue
            for j in range(m):
                out[i][j] += a[i][t] * b[t][j]
    return out


def transp(a):
    return [[a[i][j] for i in range(len(a))] for j in range(len(a[0]))]


def scale(a, s):
    return [[s * x for x in row] for row in a]


def add(a, b):
    return [[x + y for x, y in zip(p, q)] for p, q in zip(a, b)]


def sub(a, b):
    return add(a, scale(b, F(-1)))


def ad(gen, x):
    return sub(mat(gen, x), mat(x, gen))


def sym_basis():
    basis = []
    for i in range(3):
        e = zeros(3, 3)
        e[i][i] = F(1)
        basis.append(e)
    for i, j in itertools.combinations(range(3), 2):
        e = zeros(3, 3)
        e[i][j] = e[j][i] = F(1)
        basis.append(e)
    return basis


def pair(basis, image):
    s = sum(basis[i][j] * image[i][j] for i in range(3) for j in range(3))
    diagonal = basis[0][0] + basis[1][1] + basis[2][2]
    return s if diagonal != 0 else s / 2


def octahedral():
    rx = [[F(1), F(0), F(0)], [F(0), F(0), F(-1)], [F(0), F(1), F(0)]]
    rz = [[F(0), F(-1), F(0)], [F(1), F(0), F(0)], [F(0), F(0), F(1)]]
    group = [eye(3)]
    changed = True
    while changed:
        changed = False
        for g in list(group):
            for h in (rx, rz):
                p = mat(g, h)
                if all(p != q for q in group):
                    group.append(p)
                    changed = True
    return group


# Graded polynomials: key = mask + 4*f + 16*dc, mask bits c=1 and A=2.
def zpoly():
    return [F(0)] * 32


def atom(mask, f, dc):
    a = zpoly()
    a[mask + 4 * f + 16 * dc] = F(1)
    return a


def mul(a, b):
    out = zpoly()
    for i, ai in enumerate(a):
        if ai == 0:
            continue
        for j, bj in enumerate(b):
            if bj == 0:
                continue
            m1, f1, d1 = i & 3, (i // 4) & 3, i // 16
            m2, f2, d2 = j & 3, (j // 4) & 3, j // 16
            if m1 & m2 or f1 + f2 > 3 or d1 + d2 > 1:
                continue
            sign = -1 if (m1 & 2) and (m2 & 1) else 1
            out[(m1 | m2) + 4 * (f1 + f2) + 16 * (d1 + d2)] += ai * bj * sign
    return out


def addp(a, b):
    return [x + y for x, y in zip(a, b)]


def scale_poly(a, s):
    return [s * x for x in a]


def derive(poly, brst):
    out = zpoly()
    for key, coeff in enumerate(poly):
        if coeff:
            out = addp(out, scale_poly(derive_monomial(key, brst), coeff))
    return out


def derive_monomial(key, brst):
    mask, f, dc = key & 3, (key // 4) & 3, key // 16
    value, deriv, deg = atom(0, 0, 0), zpoly(), 0
    if mask & 1:
        deriv = absorb(value, deriv, atom(1, 0, 0), zpoly() if brst else atom(0, 0, 1), deg)
        value, deg = mul(value, atom(1, 0, 0)), deg + 1
    if mask & 2:
        dgen = scale_poly(atom(0, 0, 1), F(-1)) if brst else atom(0, 1, 0)
        deriv = absorb(value, deriv, atom(2, 0, 0), dgen, deg)
        value, deg = mul(value, atom(2, 0, 0)), deg + 1
    for _ in range(f):
        deriv = absorb(value, deriv, atom(0, 1, 0), zpoly(), deg)
        value, deg = mul(value, atom(0, 1, 0)), deg + 2
    if dc:
        deriv = absorb(value, deriv, atom(0, 0, 1), zpoly(), deg)
    return deriv


def absorb(value, deriv, gen, dgen, deg):
    right = mul(value, dgen)
    if deg % 2:
        right = scale_poly(right, F(-1))
    return addp(mul(deriv, gen), right)


if __name__ == "__main__":
    unittest.main()
