#!/usr/bin/env python3
"""Session 81 independent checks (T4868, T4884, T4920, T4943, T4955, T4982, T4988). Pure Python + numpy / sympy / fractions; imports no Java verdict
and shares no code with the Java builders. Each check rebuilds its objects from textbook definitions:

 C1  Fock model of Cl(10) on Lambda(C^5) (Jordan-Wigner, gamma_j = a_j + a_j^+, gamma_{j+5} = i(a_j - a_j^+)): Clifford relations; for the 16 even
     occupation states x (weight spinors) dim L_x = 5 with L_x = {v in C^10 : gamma(v) x = 0}; for x = |0> + |1234> (B != 0) dim L_x = 1 (not pure).
 C2  pair theorem on weight pairs (|0>, |J>): dim(L_0 cap L_J) = 5 - |J| in {5, 3, 1}; on 12 random Spin(10)-conjugated pairs (numerical, exp of random
     bivectors): dim(L_x cap L_y) in {5, 3, 1} and dim >= 3 iff x + y is pure (dim L_{x+y} = 5) [the B(x, y) = 0 criterion, independent of the Java B].
 C3  CA-A3 on a line star (labels |0> + t |12>, t = 1, 2, -3, 1/2): all edge annihilators N = L_p cap L_x equal one 3-plane; plane star
     (labels |12>, |13>, |12> + |13>): N pairwise meet in 2, common 2-plane, union rank 4 (a pencil), so not constant.
 C4  D-STRAT remainder model: GL(5) acting on Lambda^2 C^5 (dim 10); generic k-subspace orbit dims (integer data, rank over GF(1000000007), a lower bound equal to the generic rank here) for k = 0..10 against dim Gr(k,10);
     for k = 5 the Hilbert function of the 5 quadrics u ^ u (in Lambda^4 C^5) restricted to a random U is 5, 10, 15, 20 (degree 5 curve).
 C5  lattice pilot (floating, independent links with exact exponentials, every plaquette exp(2 pi i M / L^2)): Wilson H_W(1) on the 4 x 4 torus,
     index -sig/2 = -M for M = -3..3 and smallest |eigenvalue| bounded away from 0 [NUMERICAL cross-check of the exact Java inertia].
 C6  Borel-Weil: chi(Gr(3,5), O(k)) by the hook-content formula for s_(k,k,k)(C^5) and chi(OG(5,10), O(k)) by the D5 Weyl dimension formula at k omega_5
     (k >= 0), polynomial continuation for k < 0; c1 = 5 and 8 from Serre symmetry; 3 never attained for k in -12..12.
 C7  triality: the D4 diagram automorphism tau (alpha1 -> alpha3 -> alpha4 -> alpha1, alpha2 fixed) as a 4 x 4 matrix: tau^3 = 1, fixed Cartan subspace
     of dim 2 (the g2 Cartan) < 4 = rank g''; weight multisets of 8v, 8s, 8c are permuted by tau.
 C8  sedenions and the Cl(10)-S3 construction (numpy, the published formulas of Gresnigt 2026): Cayley-Dickson L_i^2 = -1, 42 anticommutation failures
     among e1..e15, zero divisor; psi Clifford, psi^3 = id; sector ranks 32 / 96; Lambda, T, P invariant; [Q1, psi Q1] != 0; comparison with the
     printed Table 2 (T3, Q', Y) for the 32 first-sector states: printed Q1 sign gives no match, Q1 -> -Q1 matches all 32.
 C9  Kaehler-Dirac on periodic quad strips T x L (2,3), (3,4), (4,5): Betti numbers from boundary ranks, chi = 0 = index of d + d^* (even / odd forms).
 C10 R4 premise-class audit: classes recomputed from the written PR-TS-1 rule on the feature vectors exported in TASK4831_PLUS_TYPED_GRAPH.json; the 12
     Session 81 premises are TARGET_SHAPED; SP_3, SP_9, X_TENSOR_SECT provisional; no Session 81 EXT adopted.
 C11 STRUCT81 re-propagation (T4982): an own evaluator (EXT in enabled set; own claim PROVED/INPUT; all_of and one any_of alternative) recomputes
     derivability of every STRUCT81 node in the author / all / none modes and every exported P7 antichain member (sufficient and minimal).
 C12 Java certificate rows (OPS_ROWS_S81.json) agree with C1-C9 where they overlap.
Writes docs/audit/evidence/session81/check_independent81.json.
"""
import json, math, sys, time
from fractions import Fraction as Fr
from itertools import combinations
from pathlib import Path

import numpy as np
import sympy
from scipy.linalg import expm

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session81"
t0 = time.time(); checks = []
def check(name, ok, detail=None): checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})
def jload(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))

# ---------------------------------------------------------------------------------------------- Fock model
n = 5; D = 2 ** n
def ann(j):
    A = np.zeros((D, D), complex)
    for s in range(D):
        if s >> j & 1: A[s ^ (1 << j), s] = (-1) ** bin(s & ((1 << j) - 1)).count("1")
    return A
a = [ann(j) for j in range(n)]; ad = [x.conj().T for x in a]
gam = [a[j] + ad[j] for j in range(n)] + [1j * (a[j] - ad[j]) for j in range(n)]
def ket(I): v = np.zeros(D, complex); v[sum(1 << i for i in I)] = 1; return v
def Lmat(x): return np.array([g @ x for g in gam]).T          # columns gamma_a x; L_x = kernel
def null(M, tol=1e-9):
    u, s, vh = np.linalg.svd(M); r = int((s > tol * max(1, s.max())).sum()); return vh[r:].conj().T
def dimL(x): return null(Lmat(x)).shape[1]
def cap(A, B):
    if A.shape[1] == 0 or B.shape[1] == 0: return 0
    return A.shape[1] + B.shape[1] - np.linalg.matrix_rank(np.hstack([A, B]), tol=1e-8)
EVEN = [I for k in (0, 2, 4) for I in combinations(range(n), k)]

def c1():
    cl = max(np.abs(gam[i] @ gam[j] + gam[j] @ gam[i] - 2 * (i == j) * np.eye(D)).max() for i in range(10) for j in range(10))
    dims = [dimL(ket(I)) for I in EVEN]; np_ = dimL(ket(()) + ket((0, 1, 2, 3)))
    check("C1 Fock Cl(10): Clifford defect %.1e; dim L_x = 5 for all 16 weight spinors; dim L_x = %d for |0> + |1234> (non-pure)" % (cl, np_), cl < 1e-12 and set(dims) == {5} and len(dims) == 16 and np_ == 1, {"dims": dims})
safe("C1", c1)

rng = np.random.default_rng(81)
def spin(scale=0.6):
    w = rng.normal(size=(10, 10)) * scale; w = w - w.T; X = sum(w[i, j] * gam[i] @ gam[j] for i in range(10) for j in range(i + 1, 10)) / 4; return expm(X)
def c2():
    L0 = null(Lmat(ket(()))); w = {len(J): cap(L0, null(Lmat(ket(J)))) for J in EVEN if J}
    stats = []; ok = w == {2: 3, 4: 1}
    for t in range(12):
        g = spin(); J = EVEN[1 + t % 15]; h = spin(0.3) if t % 3 == 0 else np.eye(D)
        x = g @ ket(()); y = g @ h @ ket(J) if t % 3 else g @ ket(J)
        d = cap(null(Lmat(x)), null(Lmat(y))); pure_sum = dimL(x + y) == 5
        stats.append((d, pure_sum)); ok = ok and d in (5, 3, 1) and ((d >= 3) == pure_sum) and dimL(x) == 5 and dimL(y) == 5
    check("C2 pair theorem: weight pairs dims %s; 12 random Spin(10) pairs dims %s, dim >= 3 iff x + y pure" % (w, sorted(set(stats))), ok, {"pairs": stats})
safe("C2", c2)

def c3():
    p = ket(()); Lp = null(Lmat(p)); q = ket((0, 1))
    Ns = [null(np.hstack([Lmat(p), -Lmat(p + t * q)]))[:10] for t in (1, 2, -3, 0.5)]
    def Nof(x): A = null(Lmat(x)); M = np.hstack([Lp, -A]); K = null(M); return Lp @ K[:Lp.shape[1]]
    line = [Nof(p + t * q) for t in (1, 2, -3, 0.5)]; same = all(np.linalg.matrix_rank(np.hstack([line[0], N]), tol=1e-8) == 3 for N in line) and all(N.shape[1] == 3 for N in line)
    pl = [Nof(ket((0, 1))), Nof(ket((0, 2))), Nof(ket((0, 1)) + ket((0, 2)))]
    pair = [cap(pl[i], pl[j]) for i, j in ((0, 1), (0, 2), (1, 2))]; union = np.linalg.matrix_rank(np.hstack(pl), tol=1e-8)
    common = 3 + 3 + 3 - union  # not used directly; compute intersection of all three
    c01 = pl[0] @ null(np.hstack([pl[0], -pl[1]]))[:3]; com = cap(c01, pl[2]) if c01.shape[1] else 0
    check("C3 CA-A3: line star N constant (dim 3, 4 labels); plane star pairwise %s, common %d, union rank %d (pencil, not constant)" % (pair, com, union), same and pair == [2, 2, 2] and com == 2 and union == 4, None)
safe("C3", c3)

# ---------------------------------------------------------------------------------------------- D-STRAT remainder
PAIRS = list(combinations(range(5), 2))
def l2(X):  # action of gl5 matrix X on Lambda^2 (basis e_i ^ e_j, i < j)
    M = sympy.zeros(10, 10)
    for c, (i, j) in enumerate(PAIRS):
        for k in range(5):
            for (u, v, s) in ((k, j, X[k, i]), (i, k, X[k, j])):
                if s == 0 or u == v: continue
                r, sg = (PAIRS.index((u, v)), 1) if u < v else (PAIRS.index((v, u)), -1); M[r, c] += sg * s
    return M
PR = 1000000007
def rank_p(rows):  # rank over GF(p) of an integer matrix (list of rows); a lower bound for the rational rank, equal for these generic instances
    M = [[int(x) % PR for x in r] for r in rows]; rk = 0; ncol = len(M[0]) if M else 0
    for c in range(ncol):
        piv = next((i for i in range(rk, len(M)) if M[i][c]), None)
        if piv is None: continue
        M[rk], M[piv] = M[piv], M[rk]; inv = pow(M[rk][c], PR - 2, PR)
        for i in range(len(M)):
            if i != rk and M[i][c]:
                f = M[i][c] * inv % PR; M[i] = [(x - f * y) % PR for x, y in zip(M[i], M[rk])]
        rk += 1
    return rk
def c4():
    import random; random.seed(81); E = [sympy.Matrix(5, 5, lambda a_, b_: 1 if (a_, b_) == (i, j) else 0) for i in range(5) for j in range(5)]; A = [l2(e) for e in E]
    dims = []
    for k in range(11):
        if k in (0, 10): dims.append(0); continue
        S = sympy.Matrix(10, k, lambda i, j: random.randint(-3, 3))
        vecs = [list(X * S) for X in A] + [list(S * sympy.Matrix(k, k, lambda u, v: 1 if (u, v) == (a_, b_) else 0)) for a_ in range(k) for b_ in range(k)]
        dims.append(rank_p(vecs) - k * k)
    exp = [0, 9, 16, 21, 24, 24, 24, 21, 16, 9, 0]; gr = [k * (10 - k) for k in range(11)]
    # Hilbert function of the 5 quadrics u ^ u on a random U (k = 5)
    t = sympy.symbols("t0:5"); U = [[random.randint(-3, 3) for _ in range(10)] for _ in range(5)]
    u = [sum(t[i] * U[i][c] for i in range(5)) for c in range(10)]; w = {PAIRS[c]: u[c] for c in range(10)}
    def wedge(i, j, k, l):  # coefficient of e_i^e_j^e_k^e_l in u^u (sum over pair splittings)
        idx = (i, j, k, l); s = 0
        for (p1, p2), (p3, p4), sg in (((0, 1), (2, 3), 1), ((0, 2), (1, 3), -1), ((0, 3), (1, 2), 1)):
            s += sg * w[(idx[p1], idx[p2])] * w[(idx[p3], idx[p4])]
        return sympy.expand(2 * s)
    quads = [wedge(*c) for c in combinations(range(5), 4)]
    hil = []
    for d in range(1, 5):
        mons = sorted(sympy.itermonomials(t, d, d), key=str)
        if d == 1: hil.append(len(mons)); continue
        gens = [sympy.Poly(qd * m, *t) for qd in quads for m in (sympy.itermonomials(t, d - 2, d - 2) if d > 2 else [1])]
        idx = {m: i for i, m in enumerate(mons)}; Mx = sympy.zeros(len(gens), len(mons))
        for r, gp in enumerate(gens):
            for mon, cf in gp.terms(): Mx[r, idx[sympy.Mul(*[t[i] ** e for i, e in enumerate(mon)])]] = cf
        hil.append(len(mons) - rank_p(Mx.tolist()))
    check("C4 GL(5) on Lambda^2 C^5: generic orbit dims %s (Gr dims %s, modulus only at k = 5); k = 5 Hilbert function %s" % (dims, gr, hil), dims == exp and hil == [5, 10, 15, 20], {"dims": dims, "hilbert": hil})
safe("C4", c4)

# ---------------------------------------------------------------------------------------------- lattice pilot (floating)
def c5():
    L = 4; res = []; gaps = []
    for M in range(-3, 4):
        z = np.exp(2j * np.pi * M / L ** 2); U1 = np.ones((L, L), complex); U2 = np.ones((L, L), complex); P = np.full((L, L), z)
        for x in range(L):
            for y in range(L - 1): U1[x, y + 1] = U1[x, y] * np.conj(P[x, y])
        for x in range(L - 1): y = L - 1; U2[x + 1, y] = P[x, y] * np.conj(U1[x, y]) * U2[x, y]
        plaq = [U1[x, y] * U2[(x + 1) % L, y] * np.conj(U1[x, (y + 1) % L]) * np.conj(U2[x, y]) for x in range(L) for y in range(L)]
        Q = round(sum(np.angle(p) for p in plaq) / (2 * np.pi))
        N = 2 * L * L; Dm = np.zeros((N, N), complex); g = [np.array([[0, 1], [1, 0]], complex), np.array([[0, -1j], [1j, 0]])]
        idx = lambda x, y, s: 2 * ((y % L) * L + (x % L)) + s
        for x in range(L):
            for y in range(L):
                for s in range(2): Dm[idx(x, y, s), idx(x, y, s)] += 2 - 1
                for mu, (U, dx, dy) in enumerate(((U1, 1, 0), (U2, 0, 1))):
                    for s in range(2):
                        for tt in range(2):
                            cf = g[mu][s, tt] / 2 - (0.5 if s == tt else 0); cb = -g[mu][s, tt] / 2 - (0.5 if s == tt else 0)
                            Dm[idx(x, y, s), idx(x + dx, y + dy, tt)] += cf * U[x, y]; Dm[idx(x, y, s), idx(x - dx, y - dy, tt)] += cb * np.conj(U[(x - dx) % L, (y - dy) % L])
        H = np.diag([1 if r % 2 == 0 else -1 for r in range(N)]) @ Dm; ev = np.linalg.eigvalsh((H + H.conj().T) / 2)
        res.append((M, Q, -int(np.sign(ev).sum()) // 2)); gaps.append(float(np.abs(ev).min()))
    ok = all(Q == M and ind == -Q for M, Q, ind in res) and min(gaps) > 1e-3
    check("C5 lattice pilot L = 4 (floating, admissible field): (M, Q, index) %s, min |eig H_W(1)| = %.3f" % (res, min(gaps)), ok, {"res": res, "gaps": gaps})
safe("C5", c5)

# ---------------------------------------------------------------------------------------------- Borel-Weil
def c6():
    def schur_dim(lam, N):  # hook-content formula
        d = Fr(1)
        for i, li in enumerate(lam):
            for j in range(li):
                arm = li - j - 1; leg = sum(1 for k in range(i + 1, len(lam)) if lam[k] > j); d *= Fr(N + j - i, arm + leg + 1)
        return d
    k_ = sympy.symbols("k")
    pos5 = [(i, j, s) for i in range(5) for j in range(i + 1, 5) for s in (1, -1)]
    rho = [4, 3, 2, 1, 0]
    def d5(lam): return sympy.prod([((lam[i] + rho[i]) + s * (lam[j] + rho[j])) / sympy.Integer(rho[i] + s * rho[j]) for i, j, s in pos5])
    chiG = sympy.interpolate([(k, schur_dim([k, k, k], 5)) for k in range(0, 8)], k_)
    chiO = sympy.expand(d5([k_ / 2] * 5))
    g = [int(chiG.subs(k_, k)) for k in range(-3, 4)]; o = [int(chiO.subs(k_, k)) for k in range(0, 4)]
    def serre(P, dim): return next(c for c in range(1, 21) if all(P.subs(k_, -c - k) == (-1) ** dim * P.subs(k_, k) for k in range(5)))
    cG, cO = serre(chiG, 6), serre(chiO, 10); three = [k for k in range(-12, 13) if chiG.subs(k_, k) == 3 or chiO.subs(k_, k) == 3]
    check("C6 Borel-Weil: chi(Gr(3,5), O(k)) k = -3..3 %s; chi(OG(5,10), O(k)) k = 0..3 %s; c1 = %d, %d; 3 attained at %s" % (g, o, cG, cO, three),
          g == [0, 0, 0, 1, 10, 50, 175] and o == [1, 16, 126, 672] and cG == 5 and cO == 8 and not three, None)
safe("C6", c6)

def c7():
    al = np.array([[1, -1, 0, 0], [0, 1, -1, 0], [0, 0, 1, -1], [0, 0, 1, 1]], float).T   # columns alpha1..alpha4
    img = al[:, [2, 1, 3, 0]]; tau = img @ np.linalg.inv(al)
    fixed = 4 - np.linalg.matrix_rank(tau - np.eye(4)); cube = np.allclose(np.linalg.matrix_power(tau, 3), np.eye(4))
    V = [s * np.eye(4)[i] for i in range(4) for s in (1, -1)]; half = [np.array(s) / 2 for s in np.array(np.meshgrid(*[[1, -1]] * 4)).T.reshape(-1, 4)]
    S = [h for h in half if (h < 0).sum() % 2 == 0]; C = [h for h in half if (h < 0).sum() % 2 == 1]
    def multiset(ws): return sorted(tuple(np.round(w, 6)) for w in ws)
    sets = [multiset(V), multiset(S), multiset(C)]; im = [multiset([tau @ w for w in X]) for X in (V, S, C)]
    perm = all(any(im[i] == sets[j] for j in range(3)) for i in range(3)) and im[0] != sets[0]
    check("C7 triality: tau^3 = 1 %s, fixed Cartan dim %d (< rank g'' = 4), tau permutes {8v, 8s, 8c} weight sets %s" % (cube, fixed, perm), cube and fixed == 2 and perm, None)
safe("C7", c7)

# ---------------------------------------------------------------------------------------------- sedenions and Cl(10)-S3 (published formulas, numpy)
def c8():
    def cd(nn):
        if nn == 0: return {(0, 0): (1, 0)}
        prev = cd(nn - 1); h = 2 ** (nn - 1); T = {}; cs = lambda i: 1 if i == 0 else -1
        for i in range(2 * h):
            for j in range(2 * h):
                if i < h and j < h: T[(i, j)] = prev[(i, j)]
                elif i < h: s, k = prev[(j - h, i)]; T[(i, j)] = (s, k + h)
                elif j < h: s, k = prev[(i - h, j)]; T[(i, j)] = (s * cs(j), k + h)
                else: s, k = prev[(j - h, i - h)]; T[(i, j)] = (-s * cs(j - h), k)
        return T
    T = cd(4); I16 = np.eye(16)
    def Lm(i):
        M = np.zeros((16, 16))
        for j in range(16): s, k = T[(i, j)]; M[k, j] = s
        return M
    Ls = [Lm(i) for i in range(16)]
    sq = all(np.allclose(Ls[i] @ Ls[i], -I16) for i in range(1, 16)); fails = sum(1 for i in range(1, 16) for j in range(i + 1, 16) if not np.allclose(Ls[i] @ Ls[j] + Ls[j] @ Ls[i], 0))
    def mul(x, y):
        o = np.zeros(16)
        for i in range(16):
            for j in range(16):
                if x[i] and y[j]: s, k = T[(i, j)]; o[k] += s * x[i] * y[j]
        return o
    x = np.zeros(16); x[3] = 1; x[10] = 1; y = np.zeros(16); y[6] = 1; y[15] = -1; zd = np.allclose(mul(x, y), 0)
    s0 = np.eye(2); s1 = np.array([[0, 1], [1, 0]], complex); s2 = np.array([[0, -1j], [1j, 0]]); s3 = np.diag([1., -1]).astype(complex)
    def k(*m):
        o = np.eye(1)
        for z in m: o = np.kron(o, z)
        return o
    e = {1: 1j * k(s1, s1, s1, s1), 2: 1j * k(s1, s1, s3, s0), 3: -1j * k(s1, s1, s1, s3), 4: -1j * k(s1, s3, s0, s0), 5: -1j * k(s1, s1, s1, s2), 6: -1j * k(s1, s2, s0, s0), 7: 1j * k(s1, s1, s2, s0), 8: 1j * k(s2, s0, s0, s0)}
    def m(s):
        o = I16
        for ch in s: o = o @ e[int(ch)]
        return o
    Bm = {1: -m('2345') + m('2367') + m('4567'), 2: m('1346') + m('1357') + m('4567'), 3: m('1256') - m('1247') + m('4567'), 4: m('1256') + m('1357') + m('2367'), 5: -m('1247') + m('1346') + m('2367'), 6: -m('1247') + m('1357') - m('2345'), 7: m('1256') + m('1346') - m('2345')}
    g = {i: 0.5 * e[i] @ e[8] @ (Bm[i] - I16) for i in range(1, 8)}; r3 = np.sqrt(3)
    psi = {i: 0.25 * e[i] + r3 / 4 * g[i] - r3 / 4 * e[i] @ e[8] - 0.75 * g[i] @ e[8] for i in range(1, 8)}; psi[8] = e[8]
    cl = all(np.allclose(psi[i] @ psi[j] + psi[j] @ psi[i], -2 * I16 * (i == j)) for i in range(1, 9) for j in range(1, 9))
    mons = [c for r in range(9) for c in combinations(range(1, 9), r)]
    def mon(c, gen):
        o = I16
        for i in c: o = o @ gen[i]
        return o
    Em = [mon(c, e) for c in mons]; Pm = [mon(c, psi) for c in mons]; Einv = [np.linalg.inv(M) for M in Em]
    def Psi(X):
        out = np.zeros((16, 16), complex)
        for Mi, P in zip(Einv, Pm):
            cf = np.trace(Mi @ X) / 16
            if abs(cf) > 1e-12: out += cf * P
        return out
    cube = all(np.allclose(Psi(Psi(psi[i])), e[i]) for i in range(1, 9))
    w8 = m('12345678'); E32 = np.eye(32); io = lambda X: np.kron(np.eye(2), X)
    def Psi10(X):
        out = np.zeros((32, 32), complex)
        for p in range(2):
            for q in range(2): out[16 * p:16 * p + 16, 16 * q:16 * q + 16] = Psi(X[16 * p:16 * p + 16, 16 * q:16 * q + 16])
        return out
    E = {i: io(e[i]) for i in range(1, 9)}; E[9] = -1j * np.kron(s1, w8); E[10] = 1j * np.kron(s2, w8)
    a_ = {j: 0.5 * (-e[j] + 1j * e[j + 4]) for j in range(1, 5)}; ad_ = {j: 0.5 * (e[j] + 1j * e[j + 4]) for j in range(1, 5)}
    A = {j: io(a_[j]) for j in range(1, 5)}; Ad = {j: io(ad_[j]) for j in range(1, 5)}; A[5] = 0.5 * (-E[9] + 1j * E[10]); Ad[5] = 0.5 * (E[9] + 1j * E[10])
    f = np.zeros((32, 32)); f[0, 0] = 1
    V = [Ad[1] @ Ad[2] @ Ad[3] @ Ad[4] @ f] + [Ad[i] @ Ad[4] @ f for i in (1, 2, 3)] + [Ad[i] @ Ad[j] @ f for i, j in ((1, 2), (1, 3), (2, 3))] + [Ad[4] @ Ad[5] @ f]
    S1 = V + [x @ A[5] for x in V] + [x @ A[4] for x in V] + [x @ A[4] @ A[5] for x in V]; S2 = [Psi10(x) for x in S1]; S3 = [Psi10(x) for x in S2]
    r1 = np.linalg.matrix_rank(np.array([x.flatten() for x in S1])); rall = np.linalg.matrix_rank(np.array([x.flatten() for x in S1 + S2 + S3]))
    Lam = {1: -Ad[2] @ A[1] - Ad[1] @ A[2], 3: Ad[2] @ A[2] - Ad[1] @ A[1], 8: -1 / r3 * (Ad[1] @ A[1] + Ad[2] @ A[2] - 2 * Ad[3] @ A[3])}
    W8 = io(w8); P = np.zeros((32, 32))
    for i in (0, 13, 16, 29): P[i, i] = 1
    T3 = 0.5j * E[9] @ E[10] @ P; T1 = 0.5j * E[9] @ W8 @ P
    inv = all(np.allclose(Psi10(X), X) for X in list(Lam.values()) + [T1, T3, P])
    nn = lambda j: Ad[j] @ A[j]; Q1 = (nn(1) + nn(2) + nn(3) - 3 * nn(4)) / 3; ncomm = not np.allclose(Q1 @ Psi10(Q1) - Psi10(Q1) @ Q1, 0)
    def ev(G, X):
        C = G @ X - X @ G; c = np.vdot(X.flatten(), C.flatten()) / np.vdot(X.flatten(), X.flatten()); return round(c.real, 6) if np.allclose(C, c * X) else None
    # printed Table 2 of Gresnigt 2026 (first generation) as multisets per block: S1 blocks V (f+++++ group), V a5 (f++++- group), V a4 (f+++-+ group), V a4 a5 (f+++-- group)
    T2 = {0: [(.5, 1, 1)] + [(.5, 2 / 3, 1 / 3)] * 3 + [(.5, 1 / 3, -1 / 3)] * 3 + [(.5, 0, -1)],
          8: [(-.5, 0, 1)] + [(-.5, -1 / 3, 1 / 3)] * 3 + [(-.5, -2 / 3, -1 / 3)] * 3 + [(-.5, -1, -1)],
          24: [(0, 1, 2)] + [(0, 2 / 3, 4 / 3)] * 3 + [(0, 1 / 3, 2 / 3)] * 3 + [(0, 0, 0)],
          16: [(0, 0, 0)] + [(0, -1 / 3, -2 / 3)] * 3 + [(0, -2 / 3, -4 / 3)] * 3 + [(0, -1, -2)]}
    def match(sign):
        q1 = sign * Q1; Q = (q1 + Psi10(q1) + Psi10(Psi10(q1))) / 3; Qp = Q + (2 * P - E32) @ Ad[5] @ A[5]; Y = 2 * (Qp - T3); hit = 0
        for b, want in T2.items():   # multiset comparison per block (the paper labels states by Fock words; the block is fixed, the order inside is not)
            got = [(ev(T3, x), ev(Qp, x), ev(Y, x)) for x in S1[b:b + 8]]
            if any(None in g_ for g_ in got): continue
            rest = [tuple(np.round(w_, 6)) for w_ in want]
            for g_ in got:
                key = tuple(np.round(g_, 6))
                if key in rest: rest.remove(key); hit += 1
        return hit
    mp, mm = match(1), match(-1)
    ok = sq and fails == 42 and zd and cl and cube and r1 == 32 and rall == 96 and inv and ncomm and mp < 32 and mm == 32
    check("C8 sedenion / Cl(10)-S3 (numpy): L_i^2 = -1 %s, anticommutation failures %d, zero divisor %s, psi Clifford %s, psi^3 = id %s, ranks %d / %d, Lambda/T/P invariant %s, [Q1, psi Q1] != 0 %s; Table 2 matches: printed Q1 %d/32, Q1 -> -Q1 %d/32"
          % (sq, fails, zd, cl, cube, r1, rall, inv, ncomm, mp, mm), ok, {"match_printed": mp, "match_flipped": mm})
safe("C8", c8)

def c9():
    out = []
    for T_, L_ in ((2, 3), (3, 4), (4, 5)):
        V = [(t, l) for t in range(T_) for l in range(L_)]; vi = {v: i for i, v in enumerate(V)}
        Ed = [((t, l), ((t + 1) % T_, l)) for t, l in V] + [((t, l), (t, (l + 1) % L_)) for t, l in V]; ei = {e_: i for i, e_ in enumerate(Ed)}
        F = [(t, l) for t, l in V]
        d0 = np.zeros((len(Ed), len(V)))
        for i, (u, v) in enumerate(Ed): d0[i, vi[u]] -= 1; d0[i, vi[v]] += 1
        d1 = np.zeros((len(F), len(Ed)))
        for i, (t, l) in enumerate(F):
            t1, l1 = (t + 1) % T_, (l + 1) % L_
            d1[i, ei[((t, l), (t1, l))]] += 1; d1[i, ei[((t1, l), (t1, l1))]] += 1; d1[i, ei[((t, l1), (t1, l1))]] -= 1; d1[i, ei[((t, l), (t, l1))]] -= 1
        r0, r1 = np.linalg.matrix_rank(d0), np.linalg.matrix_rank(d1); b = (len(V) - r0, len(Ed) - r0 - r1, len(F) - r1)
        chi = len(V) - len(Ed) + len(F); out.append((T_, L_, len(V), len(Ed), len(F), b, chi, np.allclose(d1 @ d0, 0)))
    check("C9 Kaehler-Dirac on periodic strips: (T, L, n0, n1, n2, Betti, chi, d^2 = 0) %s" % out, all(o[6] == 0 and o[5][0] - o[5][1] + o[5][2] == 0 and o[7] for o in out), None)
safe("C9", c9)

def c10():
    G = jload("docs/audit/TASK4831_PLUS_TYPED_GRAPH.json"); PCL = G["premise_classes"]; N = {x["id"]: x for x in G["nodes"]}; bad = []; new = []
    for e_, r in PCL.items():
        f = r["features_G1_G6"]; cls = r["class"]
        exp = cls if cls in ("CONVENTION", "AUTHOR_DEFINITION") else ("GENERIC" if f == "111111" else "TARGET_SHAPED")
        if exp != cls: bad.append((e_, exp, cls))
        if r["session81_entry"]: new.append((e_, cls, N[e_]["adoption"]))
    prov = sorted(e_ for e_, r in PCL.items() if r["provisional_class"])
    ok = not bad and len(new) == 12 and all(c == "TARGET_SHAPED" and a == "NONE" for _, c, a in new) and {"X.SP_3.P7", "X.SP_9.P7", "X.X_TENSOR_SECT.P7"} <= set(prov)
    check("C10 R4 class audit: %d premises recomputed, %d mismatches; %d Session 81 premises all TARGET_SHAPED with adoption NONE; provisional %s" % (len(PCL), len(bad), len(new), prov), ok, {"mismatch": bad})
safe("C10", c10)

def c11():
    G = jload("docs/audit/TASK4831_PLUS_TYPED_GRAPH.json"); N = {x["id"]: x for x in G["nodes"]}; ext = [i for i, x in N.items() if x["kind"] == "EXT"]
    def evaluator(En):
        memo = {}
        def d(i):
            if i in memo: return memo[i]
            memo[i] = False; x = N[i]
            if x["kind"] == "EXT": r = i in En
            elif x["own_claim"] not in ("PROVED", "INPUT"): r = False
            else: r = all(d(y) for y in x["all_of"]) and (not x["any_of"] or any(all(d(y) for y in alt) for alt in x["any_of"]))
            memo[i] = r; return r
        return d
    modes = {"status_author": set(G["author_enabled"]), "status_all_extensions": set(ext), "status_no_extension": set()}
    mism = []; cnt = 0
    for key, En in modes.items():
        d = evaluator(En)
        for i, x in N.items():
            if x["kind"].startswith("STRUCT81"):
                cnt += 1; java = x[key] in ("DERIVED", "CONDITIONAL")
                if java != d(i): mism.append((key, i, x[key]))
    ST = G["struct_table"]["P7"]; acm = 0; acbad = []
    for comp, rec in ST.items():
        nid = "P7.STRUCT81." + comp
        for mem in rec["antichain"]:
            S = set(mem["premises"]); acm += 1
            if not evaluator(S)(nid): acbad.append((comp, "insufficient", sorted(S)))
            for p in S:
                if evaluator(S - {p})(nid): acbad.append((comp, "non-minimal", p))
    check("C11 STRUCT81 re-propagation: %d node-mode evaluations, %d mismatches with Java; %d P7 antichain members sufficient and minimal (%d failures)" % (cnt, len(mism), acm, len(acbad)),
          not mism and not acbad and cnt == 3 * 60, {"mismatch": mism[:10], "antichain": acbad[:10]})
safe("C11", c11)

def c12():
    O = jload("docs/audit/evidence/session81/OPS_ROWS_S81.json")["ops"]
    def rows(op, m, task): return [r[1:] for r in O[op][str(m)]["rows"] if r[0] == str(task)]
    pair = rows("annihilator-81", 1, 14847); orb = sorted((int(r[0]), int(r[2])) for r in pair)
    gen = [int(r[1]) for r in rows("dstrat-remainder-81", 1, 24876)]; hil = rows("dstrat-remainder-81", 2, 4877)[0][1:5]
    lat = [(int(r[1]), int(r[7])) for r in rows("lattice-index-81", 4, 14902)]
    gr = [int(r[2]) for r in rows("family-index-81", 2, 14912) if r[0] == "1"]; og = [int(r[2]) for r in rows("family-index-81", 2, 14912) if r[0] == "2"]
    sed = rows("sedenion-s3-81", 2, 24932)[0]; scr = rows("family-screens-81", 0, 4937)[0]; w = rows("sedenion-s3-81", 4, 44933)
    ok = orb == [(1, 5), (5, 1), (10, 3)] and gen == [0, 9, 16, 21, 24, 24, 24, 21, 16, 9, 0] and hil == ["5", "10", "15", "20"] and all(i == -m for m, i in lat) \
        and gr == [0, 0, 0, 1, 10, 50, 175] and og[3:] == [1, 16, 126, 672] and sed[3] == "32" and sed[4] == "96" and scr[1] == "4" and scr[3] == "2" \
        and all(r[5] == ("1" if r[1] == "-1" else "0") for r in w)
    check("C12 Java rows agree with C1-C9: pair orbits %s, generic orbit dims, Hilbert %s, lattice index = -M, Gr/OG chi, sector ranks 32/96, g'' rank 4 / common Cartan 2, Table-2 match only with flipped sign" % (orb, hil), ok, None)
safe("C12", c12)

out = {"session": 81, "tool": "tools/session81/check_independent81.py", "passed": sum(c["pass"] for c in checks), "total": len(checks), "elapsed_s": round(time.time() - t0, 1), "checks": checks}
EV.mkdir(parents=True, exist_ok=True); (EV / "check_independent81.json").write_text(json.dumps(out, indent=1, default=str) + "\n")
print("independent checks: %d/%d PASS (%.1f s)" % (out["passed"], out["total"], out["elapsed_s"]))
sys.exit(0 if out["passed"] == out["total"] else 1)
