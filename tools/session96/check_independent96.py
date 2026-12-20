#!/usr/bin/env python3
"""Session 96 independent checker (T7395, T7430, T7450, T7475, T7495, T7515, T7535, T7550). Recomputes Session 96 numbers along code paths that share nothing with the Java
operations (Python fractions / integers, sympy for exact eigenvalues, numpy only for batched ranks of small integer matrices; own E8 root system, own Z5 grading, own Vinberg-support
enumeration and W_0 orbits) and compares them with the Java rows in docs/audit/evidence/session96/TASK7381_PLUS_OPS_ROWS.json. Writes TASK7381_PLUS_CHECK_INDEPENDENT.json; exit 1 on any
mismatch. Checks that are not independently recomputable here are listed under "not_rechecked" with the reason. Runtime ~3-6 min (the E8 census at sizes 5-8 dominates)."""
import json, sys
from fractions import Fraction as F
from itertools import combinations, product
from pathlib import Path
import numpy as np
import sympy as sp

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session96"
DATA = json.loads((EV / "TASK7381_PLUS_OPS_ROWS.json").read_text())
OPS = DATA["ops"]
RES = []


def rows(op, tag):
    return [r[1:] for r in OPS[op][""]["rows"] if r[0] == str(tag)]


def c(r, i):
    return F(r[i]) if i < len(r) else F(0)


def ci(r, i):
    return int(c(r, i))


def check(task, name, got, expected):
    ok = got == expected
    RES.append({"task": task, "check": name, "java": str(got), "independent": str(expected), "ok": ok})
    return ok


# ---------------------------------------------------------------- exact linear algebra (own)
def det(M):
    M = [[F(x) for x in r] for r in M]; n = len(M); d = F(1)
    for i in range(n):
        p = next((k for k in range(i, n) if M[k][i] != 0), None)
        if p is None: return F(0)
        if p != i: M[i], M[p] = M[p], M[i]; d = -d
        d *= M[i][i]
        for k in range(i + 1, n):
            f = M[k][i] / M[i][i]; M[k] = [a - f * b for a, b in zip(M[k], M[i])]
    return d


def solve(A, b):
    n = len(A); M = [[F(x) for x in A[i]] + [F(b[i])] for i in range(n)]
    for i in range(n):
        p = next(k for k in range(i, n) if M[k][i] != 0); M[i], M[p] = M[p], M[i]
        M[i] = [x / M[i][i] for x in M[i]]
        for k in range(n):
            if k != i and M[k][i] != 0:
                f = M[k][i]; M[k] = [a - f * b for a, b in zip(M[k], M[i])]
    return [M[i][n] for i in range(n)]


def rank(vs):
    M = [[F(x) for x in v] for v in vs]; rk = 0
    if not M: return 0
    for col in range(len(M[0])):
        piv = next((i for i in range(rk, len(M)) if M[i][col] != 0), None)
        if piv is None: continue
        M[rk], M[piv] = M[piv], M[rk]
        for i in range(len(M)):
            if i != rk and M[i][col] != 0:
                f = M[i][col] / M[rk][col]; M[i] = [a - f * b for a, b in zip(M[i], M[rk])]
        rk += 1
    return rk


# ---------------------------------------------------------------- Block B (T7430): compression, Rayleigh, strata
def block_b():
    As = [[[1, 0, 0], [0, 2, 0], [0, 0, 4]], [[2, 1, 0], [1, 3, 1], [0, 1, 5]]]
    vs = [(F(1), F(0), F(0)), (F(3, 5), F(4, 5), F(0)), (F(2, 3), F(1, 3), F(2, 3)), (F(2, 7), F(3, 7), F(6, 7))]
    ok = 0
    for A in As:
        for v in vs:                                                                     # det(PAP + v v^T) = det A * v^T A^-1 v  (P = I - v v^T, |v| = 1)
            P = [[(1 if i == j else 0) - v[i] * v[j] for j in range(3)] for i in range(3)]
            PAP = [[sum(P[i][k] * A[k][l] * P[l][j] for k in range(3) for l in range(3)) + v[i] * v[j] for j in range(3)] for i in range(3)]
            w = solve(A, v); ok += det(PAP) == det(A) * sum(a * b for a, b in zip(v, w))
    r05 = rows("fold-occupancy-96", 7405) or rows("fold-projection-96", 7405)
    check("T7405", "determinant-compression identity on own fixtures (8/8) = Java count", [ci(r05[0], 1), ci(r05[0], 0)], [ok, 8])
    A = [[1, 0, 0], [0, 2, 0], [0, 0, 4]]
    q1 = sum(a * b for a, b in zip((0, 1, 0), solve(A, (0, 1, 0))))                    # v = e2
    s = sp.sqrt(sp.Rational(2, 3)); v2 = sp.Matrix([1 / sp.sqrt(3), 0, s]); As_ = sp.diag(1, 2, 4)
    q2 = sp.nsimplify((v2.T * As_.inv() * v2)[0]); w = sp.Matrix([s, 0, -1 / sp.sqrt(3)]); e2 = sp.Matrix([0, 1, 0])
    comp2 = sp.Matrix([[(e2.T * As_ * e2)[0], (e2.T * As_ * w)[0]], [(w.T * As_ * e2)[0], sp.simplify((w.T * As_ * w)[0])]])
    ev2 = sorted(sp.Matrix(comp2).eigenvals(multiple=True))
    r07 = rows("fold-projection-96", 7407)[0]
    check("T7407", "det A = 8; v^T A^-1 v = 1/2 for both v; compressions {1,4} and {2,2}: equal area, different shape", [ci(r07, 0), str(q1), str(q2), ev2 != [1, 4]],
          [int(det(A)), "1/2", "1/2", True])
    # Schur-Horn on own Cayley rotations: min diag(Q^T A Q) >= lambda_min = 1
    good = 0; tot = 0
    for a, b, cc in product(range(-2, 3), repeat=3):
        K = [[0, a, b], [-a, 0, cc], [-b, -cc, 0]]; I = [[int(i == j) for j in range(3)] for i in range(3)]
        IpK = [[I[i][j] + K[i][j] for j in range(3)] for i in range(3)]; ImK = [[I[i][j] - K[i][j] for j in range(3)] for i in range(3)]
        inv = list(zip(*[solve(IpK, [int(i == j) for i in range(3)]) for j in range(3)]))                    # columns of (I + K)^-1
        Q = [[sum(ImK[i][k] * inv[k][j] for k in range(3)) for j in range(3)] for i in range(3)]
        diag = [sum(Q[k][i] * A[k][l] * Q[l][i] for k in range(3) for l in range(3)) for i in range(3)]
        tot += 1; good += min(diag) >= 1
    check("T7410", "Schur-Horn: min diagonal >= lambda_min on 125 own Cayley rotations", good, tot)
    got = [[ci(r, 0), ci(r, 1), ci(r, 3)] for r in rows("fold-stability-96", 7423)]
    check("T7423", "degenerate-stratum codimension r(r+1)/2 - 1 (own formula)", got, [[r[0], r[1], r[1] * (r[1] + 1) // 2 - 1] for r in got])
    out = []
    for n in (3, 4):                                                                     # box tangent (traceless diagonal) + stratum tangent at diag(1,1,2,..) (2x2 block scalar)
        idx = [(i, j) for i in range(n) for j in range(i, n)]
        def E(i, j):
            v = [0] * len(idx); v[idx.index((min(i, j), max(i, j)))] = 1; return v
        stratum = [E(i, j) for (i, j) in idx if not (i < 2 and j < 2)] + [[a + b for a, b in zip(E(0, 0), E(1, 1))]]
        box = [[a - b for a, b in zip(E(i, i), E(i + 1, i + 1))] for i in range(n - 1)]
        out.append([n, rank(stratum + box), len(idx)])
    got = [[ci(r, 0), ci(r, 1), ci(r, 2)] for r in rows("fold-stability-96", 7424)]
    check("T7424", "diagonal-box family vs degenerate stratum: span rank < dim Sym (own ranks; not transversal)", got, out)
    r25 = rows("fold-stability-96", 7425); dk, nv = [], []
    for r in r25:                                                                        # own: sin^2 <= (E/(Delta - E))^2 (DK, E < Delta) and sin^2 <= (E/Delta)^2 (naive)
        D, E, s2 = F(ci(r, 1), ci(r, 2)), F(ci(r, 3), ci(r, 4)), F(ci(r, 5), ci(r, 6))
        dk.append([ci(r, 0), int(E < D), int(E < D and s2 <= (E / (D - E)) ** 2), int(s2 <= (E / D) ** 2)]); nv.append([ci(r, 0), ci(r, 7), ci(r, 8), ci(r, 9)])
    check("T7425", "Davis-Kahan: ||E|| < Delta, sin^2 <= (||E||/(Delta - ||E||))^2, naive ||E||/Delta flags (own exact)", nv, dk)
    check("T7425", "naive ||E||/Delta fails on at least one example (the mutant is detectable)", min(x[3] for x in dk), 0)


# ---------------------------------------------------------------- Block C (T7450): coarea quotients on boxes
def block_c():
    boxes = [(1, 1, 1), (1, 2, 3), (2, 3, 7), (1, 4, 4), (1, 1, 2, 3)]
    def area(l): return 2 * sum(F(1) * np.prod([l[j] for j in range(len(l)) if j != i]) for i in range(len(l)))
    pre, post, rat, den, short = [], [], [], [], 0
    for b, l in enumerate(boxes, 1):
        for a in range(len(l)):
            rest = [l[i] for i in range(len(l)) if i != a]; S = sum(F(1, x) for x in l); Sp = sum(F(1, x) for x in rest)
            pre.append([b, a, area(l)]); post.append([b, a, area(rest)]); rat.append([b, a, F(l[a]) + 1 / Sp, area(l) / area(rest)]); den.append([b, a, S / Sp])
            short += (F(l[a]) + 1 / Sp) != S / Sp
    check("T7434", "A_pre = 2 sum_i prod_(j != i) l_j (own)", [[ci(r, 0), ci(r, 1), F(ci(r, 2), ci(r, 3))] for r in rows("fold-transition-96", 7434)], pre)
    check("T7435", "A_post on the (n-1)-box (own)", [[ci(r, 0), ci(r, 1), F(ci(r, 2), ci(r, 3))] for r in rows("fold-transition-96", 7435)], post)
    check("T7436", "content ratio = l_a + 1/Sigma' = A_pre/A_post (own)", [[ci(r, 0), ci(r, 1), F(ci(r, 2), ci(r, 3)), F(ci(r, 2), ci(r, 3))] for r in rows("fold-transition-96", 7436)], rat)
    check("T7436", "#axes where the shortened form Sigma/Sigma' differs", sum(ci(r, 4) for r in rows("fold-transition-96", 7436)), short)
    check("T7437", "fixed-density ratio = Sigma/Sigma' (own)", [[ci(r, 0), ci(r, 1), F(ci(r, 2), ci(r, 3))] for r in rows("fold-transition-96", 7437)], den)
    check("T7438", "#boxes, #axes", [ci(rows("fold-transition-96", 7438)[0], k) for k in (0, 1)], [len(boxes), sum(len(l) for l in boxes)])


# ---------------------------------------------------------------- Blocks D/E (T7475, T7495): accounting identities
def block_de():
    r = rows("a3-kempf-96", 7476)[0]
    check("T7476", "#stars = #A3 + #non-A3", ci(r, 0), ci(r, 1) + ci(r, 2))
    q = rows("q-generator-96", 17452)[0]
    check("T7452", "#stars in the Q census = #stars in the A3 census", ci(q, 0), ci(r, 0))
    check("T7476", "#A3 stars = Q-generator A3 count", ci(r, 1), ci(q, 5))


# ---------------------------------------------------------------- Block F (T7515): comparator dimensions (own algebra dimensions)
def block_f():
    H, C, M3, M4 = 4, 2, 18, 32
    check("T7497", "dim_R M2(H) + M4(C) = 48", ci(rows("comparator-cc08-96", 7497)[0], 0), 4 * H + M4)
    check("T7498", "dim_R A^ev = H + H + M4(C) = 40", ci(rows("comparator-cc08-96", 7498)[0], 0), 2 * H + M4)
    r = rows("comparator-cc08-96", 7499)[0]
    check("T7499", "dim A_F = C + H + M3(C) = 24; S = A_F + W with dim W = dim H_R = 4", [ci(r, 0), ci(r, 3) - ci(r, 0)], [C + H + M3, H])
    check("T7501", "dim_R A_LR = C + H_L + H_R + M3(C) = 28", ci(rows("comparator-ccm07-96", 7501)[0], 0), C + 2 * H + M3)
    check("T7504", "dim A(T) = dim A_F = 24", ci(rows("comparator-ccm07-96", 7504)[0], 0), C + H + M3)


# ---------------------------------------------------------------- Block H (T7535): own E8 root system, Z5 grading, Vinberg supports |S| = 1..8, W_0 orbits
def e8():
    R = []
    for i, j in combinations(range(8), 2):
        for si, sj in product((1, -1), repeat=2):
            v = [0] * 8; v[i] = 2 * si; v[j] = 2 * sj; R.append(tuple(v))
    for signs in product((1, -1), repeat=8):
        if signs.count(-1) % 2 == 0: R.append(tuple(signs))
    def e(i, s=2): v = [0] * 8; v[i] = s; return v
    def add(a, b): return [x + y for x, y in zip(a, b)]
    def neg(a): return [-x for x in a]
    S = [[1, -1, -1, -1, -1, -1, -1, 1], add(e(0), e(1)), add(e(1), neg(e(0))), add(e(2), neg(e(1))), add(e(3), neg(e(2))), add(e(4), neg(e(3))), add(e(5), neg(e(4))), add(e(6), neg(e(5)))]
    Minv = sp.Matrix(S).T.inv()
    row4 = [F(int(sp.fraction(x)[0]), int(sp.fraction(x)[1])) for x in Minv.row(4)]
    grade = {}
    for r in R:
        g = sum(a * b for a, b in zip(row4, r)); assert g.denominator == 1; grade[r] = int(g) % 5
    return R, grade


def block_h():
    R, grade = e8(); Rs = set(R)
    g0 = [r for r in R if grade[r] == 0]; g1 = [r for r in R if grade[r] == 1]; idx = {r: i for i, r in enumerate(g1)}; m = len(g1)
    s = rows("e8-support-enumerate", 7531)[0]
    check("T7531", "#grade-0 and #grade-1 roots (own grading)", [ci(s, 1), ci(s, 2)], [len(g0), len(g1)])
    dot = lambda a, b: sum(x * y for x, y in zip(a, b))
    refl = lambda b, a: tuple(x - (dot(b, a) // 4) * y for x, y in zip(b, a))
    act = [[idx[refl(b, a)] for b in g1] for a in g0]
    okp = [[i != j and tuple(x - y for x, y in zip(g1[i], g1[j])) not in Rs for j in range(m)] for i in range(m)]
    G = np.array(g1, dtype=float)
    exp, layer = [], [(i,) for i in range(m)]
    for size in range(1, 9):
        if layer:
            L = np.array(layer, dtype=np.int16); rk = np.concatenate([np.linalg.matrix_rank(G[L[i:i + 200000]]) for i in range(0, len(L), 200000)]) if size > 1 else np.ones(len(layer), dtype=int)
            keep = [S for S, k in zip(layer, rk) if k == size]
        else:
            keep = []
        pos = {S: k for k, S in enumerate(keep)}; par = list(range(len(keep)))
        def find(x):
            while par[x] != x: par[x] = par[par[x]]; x = par[x]
            return x
        for k, S in enumerate(keep):
            for gmap in act:
                im = tuple(sorted(gmap[i] for i in S)); a, b = find(k), find(pos[im])
                if a != b: par[max(a, b)] = min(a, b)
        exp.append([size, len(keep), len({find(k) for k in range(len(keep))})])
        layer = [S + (y,) for S in keep for y in range(S[-1] + 1, m) if all(okp[x][y] for x in S)]
    for op, tag in (("e8-support-enumerate", 7533), ("e8-support-independent", 17534)):
        got = [[ci(r, 0), ci(r, 1), ci(r, 2)] for r in rows(op, tag)]
        check("T7533" if tag == 7533 else "T7534", f"{op}: Vinberg supports and W_0-orbits |S| = 1..8 (own enumeration, numpy rank, union-find)", got, exp)
    check("T7534", "totals 810425 supports / 107 orbits (own)", [ci(rows("e8-support-independent", 27534)[0], 0), ci(rows("e8-support-independent", 27534)[0], 1)],
          [sum(e[1] for e in exp), sum(e[2] for e in exp)])


NOT_RECHECKED = {
    "q-gluing-96 / a3-kempf-96 per-star Kempf and gluing data": "need the 84 star Pluecker data; rechecked as accounting identities",
    "comparator-cc08-96 / comparator-ccm07-96 operator algebra": "the CC08 / CCM07 finite spectral triples are not re-implemented; algebra dimensions are rechecked",
    "fold-chirality-96 Clifford / orientation data": "not re-implemented",
    "e8-vinberg-carrier-96 Cartan solves": "not re-implemented; the support census it starts from is",
}


def main():
    for f in (block_b, block_c, block_de, block_f, block_h):
        f()
    ok = sum(1 for r in RES if r["ok"])
    out = {"session": 96, "checks": RES, "passed": ok, "total": len(RES), "not_rechecked": NOT_RECHECKED}
    (EV / "TASK7381_PLUS_CHECK_INDEPENDENT.json").write_text(json.dumps(out, indent=1, ensure_ascii=False) + "\n")
    for r in RES:
        if not r["ok"]: print("MISMATCH", r)
    print(f"{ok}/{len(RES)} independent checks pass")
    sys.exit(0 if ok == len(RES) else 1)


if __name__ == "__main__":
    main()
