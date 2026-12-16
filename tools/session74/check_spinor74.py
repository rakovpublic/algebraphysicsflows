#!/usr/bin/env python3
"""Session 74 independent cross-check (Python, exact Fractions / Gaussian rationals) of Block C in the Fock model W = Lambda^even C^5 (16 dims):
pure-spinor equations, cone dimension 11 at the vacuum, the line criterion, decomposable 2-forms (Gr(2,5) cone), the stabiliser dimensions of
point + line data under su(5) / u(5) conventions, and BOTH families of maximal linear subspaces of the cone through the vacuum (P^4 type
1 + e_a ^ C^5 and P^3 type 1 + Lambda^2 C^3). Independent of the Java coordinates (different model); compares invariant numbers only.
No Standard-Model table is used. Output: JSON on stdout, exit 0 iff all checks pass."""
import itertools, json, random, sys
from fractions import Fraction as Fr

N = 5
PAIRS = list(itertools.combinations(range(N), 2))      # 10 basis 2-forms
QUADS = list(itertools.combinations(range(N), 4))      # 5 basis 4-forms


def perm_sign(seq):
    s, a = 1, list(seq)
    for i in range(len(a)):
        for j in range(i + 1, len(a)):
            if a[i] > a[j]: s = -s
    return s


def wedge22(a, b):
    """(2-form a) ^ (2-form b) -> 4-form coefficients over QUADS."""
    out = [Fr(0)] * 5
    for (i, j), x in a.items():
        for (k, l), y in b.items():
            idx = (i, j, k, l)
            if len(set(idx)) < 4: continue
            q = tuple(sorted(idx)); out[QUADS.index(q)] += perm_sign(idx) * x * y
    return out


def q(psi):
    """Pure-spinor quadric of psi = (s, B (2-form dict), F (4-form list)): 10 components
    (s F - B ^ B / 2 on the 5 four-form slots, and B contracted with the dual vector of F on the 5 vector slots)."""
    s, B, F = psi
    bb = wedge22(B, B)
    first = [s * F[m] - bb[m] / 2 for m in range(5)]
    # dual vector of F: f^i = coefficient of the 4-form missing i (with sign)
    fvec = [Fr(0)] * 5
    for m, quad in enumerate(QUADS):
        miss = [x for x in range(N) if x not in quad][0]; fvec[miss] = perm_sign(tuple(quad) + (miss,)) * F[m]
    second = [Fr(0)] * 5
    for (i, j), x in B.items():
        second[i] += x * fvec[j]; second[j] -= x * fvec[i]
    return first + second


def is_pure(psi): return all(c == 0 for c in q(psi))


def rand_frac(r): return Fr(r.randint(-3, 3), r.randint(1, 2))


def jac_rank_at(psi):
    """Rank of dq at psi (numerical differentiation is avoided: q is quadratic, so dq(psi)(h) = q(psi + h) - q(psi) - q(h))."""
    rows = []
    for k in range(16):
        h = basis(k); qa = q(add(psi, h)); qp = q(psi); qh = q(h)
        rows.append([qa[i] - qp[i] - qh[i] for i in range(10)])
    return rank(rows)


def basis(k):
    s = Fr(1) if k == 0 else Fr(0); B = {}; F = [Fr(0)] * 5
    if 1 <= k <= 10: B[PAIRS[k - 1]] = Fr(1)
    if k >= 11: F[k - 11] = Fr(1)
    return (s, B, F)


def add(a, b, t=Fr(1)):
    B = dict(a[1])
    for k, v in b[1].items(): B[k] = B.get(k, Fr(0)) + t * v
    return (a[0] + t * b[0], B, [a[2][i] + t * b[2][i] for i in range(5)])


def rank(rows):
    m = [list(r) for r in rows]; rk = 0; cols = len(m[0]) if m else 0
    for c in range(cols):
        p = next((i for i in range(rk, len(m)) if m[i][c] != 0), None)
        if p is None: continue
        m[rk], m[p] = m[p], m[rk]
        for i in range(len(m)):
            if i != rk and m[i][c] != 0:
                f = m[i][c] / m[rk][c]; m[i] = [m[i][j] - f * m[rk][j] for j in range(cols)]
        rk += 1
    return rk


# ---------------------------------------------------------------- Lie algebra u(5) acting on Lambda^2 C^5 (real dimension counts)
def cmul(a, b): return (a[0] * b[0] - a[1] * b[1], a[0] * b[1] + a[1] * b[0])


def u5_basis(traceless):
    """Real basis of u(5) (anti-hermitian) or su(5)."""
    bs = []
    for i in range(N):
        for j in range(i + 1, N):
            M = [[(Fr(0), Fr(0))] * N for _ in range(N)]; M[i][j] = (Fr(1), Fr(0)); M[j][i] = (Fr(-1), Fr(0)); bs.append(M)
            M = [[(Fr(0), Fr(0))] * N for _ in range(N)]; M[i][j] = (Fr(0), Fr(1)); M[j][i] = (Fr(0), Fr(1)); bs.append(M)
    diag = []
    for i in range(N):
        M = [[(Fr(0), Fr(0))] * N for _ in range(N)]; M[i][i] = (Fr(0), Fr(1)); diag.append(M)
    if traceless:
        for i in range(N - 1):
            M = [[(Fr(0), Fr(0))] * N for _ in range(N)]; M[i][i] = (Fr(0), Fr(1)); M[i + 1][i + 1] = (Fr(0), Fr(-1)); bs.append(M)
    else:
        bs += diag
    return bs


def act_2form(M, B):
    """Derivation action on a 2-form B (dict (i,j)->complex): (X B)_{ij} = sum_a X_ia B_aj + X_ja B_ia."""
    full = {}
    def get(i, j):
        if i == j: return (Fr(0), Fr(0))
        if i < j: return B.get((i, j), (Fr(0), Fr(0)))
        x = B.get((j, i), (Fr(0), Fr(0))); return (-x[0], -x[1])
    for (i, j) in PAIRS:
        s = (Fr(0), Fr(0))
        for a in range(N):
            t1 = cmul(M[i][a], get(a, j)); t2 = cmul(M[j][a], get(i, a)); s = (s[0] + t1[0] + t2[0], s[1] + t1[1] + t2[1])
        full[(i, j)] = s
    return full


def realify2(B): return [x for p in PAIRS for x in B.get(p, (Fr(0), Fr(0)))]


def stab_dim(basis_list, conds):
    """Real dimension of {X = sum c_k b_k : every linear condition in conds vanishes}; conds(b) returns a list of real numbers linear in b."""
    rows = [conds(b) for b in basis_list]
    # dimension of the kernel of c -> sum c_k rows_k = len(basis) - rank
    return len(basis_list) - rank(rows)


def line_cond(w):
    """X w in C w (complex line): components of X w orthogonal (over R) to {w, i w}, plus nothing else."""
    def f(M):
        xw = realify2(act_2form(M, w)); a = realify2(w); b = realify2({k: (-v[1], v[0]) for k, v in w.items()})
        # project out span{a, b}: return xw - proj (as real vector); exact Gram-Schmidt with Fractions
        def dot(u, v): return sum(x * y for x, y in zip(u, v))
        aa, bb, ab = dot(a, a), dot(b, b), dot(a, b)
        det = aa * bb - ab * ab; ca = (dot(xw, a) * bb - dot(xw, b) * ab) / det; cb = (dot(xw, b) * aa - dot(xw, a) * ab) / det
        return [xw[i] - ca * a[i] - cb * b[i] for i in range(len(xw))]
    return f


def exact_cond(w): return lambda M: realify2(act_2form(M, w))


def main():
    r = random.Random(74); res = {}
    vac = basis(0)
    res["cone_dim_at_vacuum"] = 16 - jac_rank_at(vac)                                       # expect 11 (pure-spinor cone)
    res["rank_q_vac_dot"] = jac_rank_at(vac)                                                  # expect 5
    # line criterion: q(1 + t y) = 0 for all t  <=>  y_F = 0 and y_B decomposable (B ^ B = 0)
    agree = tested = 0
    for _ in range(300):
        s = Fr(0); B = {}; F = [Fr(0)] * 5
        kind = r.randint(0, 3)
        if kind == 0:           # decomposable 2-form
            u = [rand_frac(r) for _ in range(N)]; v = [rand_frac(r) for _ in range(N)]
            for (i, j) in PAIRS: B[(i, j)] = u[i] * v[j] - u[j] * v[i]
        elif kind == 1:         # generic 2-form
            for p in PAIRS: B[p] = rand_frac(r)
        elif kind == 2:         # decomposable + 4-form part
            u = [rand_frac(r) for _ in range(N)]; v = [rand_frac(r) for _ in range(N)]
            for (i, j) in PAIRS: B[(i, j)] = u[i] * v[j] - u[j] * v[i]
            F[r.randrange(5)] = Fr(1)
        else:
            s = rand_frac(r)
        y = (s, B, F)
        line = all(is_pure(add(vac, y, Fr(t))) for t in (1, 2, 3))
        crit = all(x == 0 for x in F) and all(x == 0 for x in wedge22(B, B))
        tested += 1; agree += (line == crit)
    res["line_criterion"] = [tested, agree]
    # Gr(2,5): decomposable 2-forms; tangent dimension of the cone {B : B ^ B = 0} at e0 ^ e1 (complex) = 7 -> real 14, projective 6
    e01 = {(0, 1): Fr(1)}; rows = []
    for k in range(10):
        h = {PAIRS[k]: Fr(1)}; d = wedge22(e01, h); d2 = wedge22(h, e01); rows.append([d[m] + d2[m] for m in range(5)])
    res["gr25_cone_complex_dim"] = 10 - rank(rows); res["gr25_real_cone"] = 2 * res["gr25_cone_complex_dim"]
    # stabilisers (vacuum = exact point e1 is fixed by su(5) exactly, u(5) projectively)
    su5, u5 = u5_basis(True), u5_basis(False)
    w = {(0, 1): (Fr(1), Fr(0))}
    res["su5_dim"] = len(su5); res["u5_dim"] = len(u5)
    res["su5_exact_point_projective_line"] = stab_dim(su5, line_cond(w))      # expect 12 = s(u(2) + u(3))
    res["su5_exact_point_exact_line"] = stab_dim(su5, exact_cond(w))          # expect 11 = su(2) + su(3)
    res["u5_projective_point_projective_line"] = stab_dim(u5, line_cond(w))   # expect 13
    # families of maximal linear subspaces of the cone through the vacuum: U subset Lambda^2 with u ^ u' = 0 for all u, u' in U
    fam4 = [{(0, j): Fr(1)} for j in range(1, N)]                             # e0 ^ C^5: dim 4 -> span(1, U) = P^4
    fam3 = [{p: Fr(1)} for p in itertools.combinations(range(3), 2)]          # Lambda^2 C^3: dim 3 -> span(1, U) = P^3
    def isotropic(U): return all(all(x == 0 for x in wedge22(a, b)) for a in U for b in U)
    def maximal(U):
        # no basis 2-form or pair-sum outside span(U) can be added (checks the full linear condition: kernel of B -> (B ^ u)_u)
        rows = []
        for k in range(10):
            h = {PAIRS[k]: Fr(1)}; rows.append([x for u in U for x in wedge22(h, u)])
        return 10 - rank(rows) == len(U)
    def all_pure(U):
        for _ in range(40):
            B = {}
            for u in U:
                c = rand_frac(r)
                for k, v in u.items(): B[k] = B.get(k, Fr(0)) + c * v
            if not is_pure(add(vac, (Fr(0), B, [Fr(0)] * 5))): return False
        return True
    res["family_P4"] = {"dim_U": len(fam4), "isotropic": isotropic(fam4), "maximal": maximal(fam4), "all_pure": all_pure(fam4)}
    res["family_P3"] = {"dim_U": len(fam3), "isotropic": isotropic(fam3), "maximal": maximal(fam3), "all_pure": all_pure(fam3)}
    checks = {
        "cone_dim_11": res["cone_dim_at_vacuum"] == 11, "rank_5": res["rank_q_vac_dot"] == 5, "line_criterion": agree == tested,
        "gr25_real_cone_14": res["gr25_real_cone"] == 14, "su5_point_line_12": res["su5_exact_point_projective_line"] == 12,
        "su5_exact_both_11": res["su5_exact_point_exact_line"] == 11, "u5_projective_both_13": res["u5_projective_point_projective_line"] == 13,
        "P4_family": res["family_P4"]["isotropic"] and res["family_P4"]["maximal"] and res["family_P4"]["all_pure"],
        "P3_family_exists": res["family_P3"]["isotropic"] and res["family_P3"]["maximal"] and res["family_P3"]["all_pure"]}
    out = {"tool": "check_spinor74.py", "results": res, "checks": checks, "pass": all(checks.values())}
    print(json.dumps(out, indent=1, default=str)); return 0 if out["pass"] else 1


if __name__ == "__main__":
    sys.exit(main())
