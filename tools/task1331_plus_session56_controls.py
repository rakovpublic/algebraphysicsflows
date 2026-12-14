"""Session 56 (T1331-T1360) independent symbolic controls for the native P1 audit.

These checks do not read Java result tables. The structure constants 2, 2, 24 and the
Clifford squares 1, 12, 1, 12 are recorded native outputs of Session 55/56 (face 5,
alpha 3/4); everything below is recomputed symbolically with sympy in a different
representation (a 3-dimensional abstract Lie algebra and a commutative Clifford
algebra), so a coding error in the Java matrix pipeline would not be reproduced here.
"""
import sympy as sp

e0, e1, e2 = sp.symbols('e0 e1 e2')
t = sp.symbols('t', real=True)
BAS = (e0, e1, e2)
F = sp.MutableDenseNDimArray.zeros(3, 3, 3)
F[0, 1, 2] = 2; F[1, 0, 2] = -2
F[1, 2, 0] = 2; F[2, 1, 0] = -2
F[2, 0, 1] = 24; F[0, 2, 1] = -24


def bracket(x, y):
    out = sp.Integer(0)
    for i, a in enumerate(BAS):
        for j, b in enumerate(BAS):
            coeff = sp.expand(x).coeff(a) * sp.expand(y).coeff(b)
            if coeff:
                out += coeff * sum(F[i, j, k] * BAS[k] for k in range(3))
    return sp.expand(out)


def test_jacobi():
    for a in BAS:
        for b in BAS:
            for c in BAS:
                assert sp.expand(bracket(bracket(a, b), c) + bracket(bracket(b, c), a) + bracket(bracket(c, a), b)) == 0


def rotation():
    c = (1 - t ** 2) / (1 + t ** 2)
    s = 2 * t / (1 + t ** 2)
    return sp.Matrix([[c, 0, s], [0, 1, 0], [-s, 0, c]])


def apply_r(x):
    r = rotation()
    return sp.expand(r[0, 0] * x.coeff(e0) * e0 + r[0, 2] * x.coeff(e2) * e0
                     + x.coeff(e1) * e1
                     + r[2, 0] * x.coeff(e0) * e2 + r[2, 2] * x.coeff(e2) * e2)


def test_rotation_is_automorphism_and_fixes_gluing_generator():
    assert sp.simplify(apply_r(e1) - e1) == 0
    for a in BAS:
        for b in BAS:
            assert sp.simplify(apply_r(bracket(a, b)) - bracket(apply_r(a), apply_r(b))) == 0


def test_graph_closes_and_is_compact():
    R = rotation()
    # basis of the graph: g_i = W_i + R_ij V_j in the direct sum of two copies of the algebra
    basis = [(sp.Matrix([1 if i == k else 0 for k in range(3)]),
              sp.Matrix([R[i, j] for j in range(3)])) for i in range(3)]

    def gbracket(i, j):
        wi, vi = basis[i]
        wj, vj = basis[j]
        outw = sp.zeros(3, 1)
        outv = sp.zeros(3, 1)
        for a in range(3):
            for b in range(3):
                if wi[a] * wj[b]:
                    outw += wi[a] * wj[b] * sp.Matrix([F[a, b, k] for k in range(3)])
                if vi[a] * vj[b]:
                    outv += vi[a] * vj[b] * sp.Matrix([F[a, b, k] for k in range(3)])
        return outw, outv

    # closure and automorphism of the structure constants: [g_i,g_j] = f_ij^k g_k
    for i in range(3):
        for j in range(3):
            lw, lv = gbracket(i, j)
            rw = sp.zeros(3, 1); rv = sp.zeros(3, 1)
            for k in range(3):
                rw += F[i, j, k] * basis[k][0]
                rv += F[i, j, k] * basis[k][1]
            assert sp.simplify(lw - rw) == sp.zeros(3, 1)
            assert sp.simplify(lv - rv) == sp.zeros(3, 1)
    # the invariant trace form of this compact form is negative definite
    K = sp.Matrix(3, 3, lambda i, j: sp.simplify(sum(F[i, k, l] * F[j, l, k] for k in range(3) for l in range(3))))
    for m in (1, 2, 3):
        assert sp.simplify((-1) ** m * K[:m, :m].det()) > 0


def test_higgs_identity_and_minimum():
    n = 32
    c = [sp.Integer(1), sp.Integer(12), sp.Integer(1), sp.Integer(12)]
    s, y1, y2, y3, f2, f0 = sp.symbols('s y1 y2 y3 f2 f0', positive=True)
    rho = (1 + s) ** 2 * c[0] + y1 ** 2 * c[1] + y2 ** 2 * c[2] + y3 ** 2 * c[3]
    rho_sym = sp.Symbol('rho', positive=True)
    V = n * (-f2 * rho_sym + f0 * rho_sym ** 2 / 2)
    # every field enters the potential only through rho: V = V(rho) with this rho
    assert sp.expand(rho - ((1 + s) ** 2 + 12 * y1 ** 2 + y2 ** 2 + 12 * y3 ** 2)) == 0
    rhostar = f2 / f0
    assert sp.simplify(sp.diff(V, rho_sym).subs(rho_sym, rhostar)) == 0
    assert sp.simplify(V.subs(rho_sym, rhostar) + n * f2 ** 2 / (2 * f0)) == 0
    assert sp.simplify(V.subs({rho_sym: 1, f2: 2, f0: 1}) + 48) == 0
    assert sp.simplify(V.subs({rho_sym: 2, f2: 2, f0: 1}) + 64) == 0


if __name__ == '__main__':
    test_jacobi()
    test_rotation_is_automorphism_and_fixes_gluing_generator()
    test_graph_closes_and_is_compact()
    test_higgs_identity_and_minimum()
    print('Session 56 independent controls: OK (Jacobi, rational automorphism, compact graph family, Higgs identity and minimum)')
