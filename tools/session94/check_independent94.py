#!/usr/bin/env python3
"""Session 94 independent checker (T7078, T7098, T7117, T7142, T7159, T7179, T7197). Recomputes Session 94 numbers along code paths that share nothing with the Java
operations (Python fractions / integers, sympy, own E8 root system, own representation counting, own type solver) and compares them with the Java rows in
docs/audit/evidence/session94/TASK7041_PLUS_OPS_ROWS.json. Writes TASK7041_PLUS_CHECK_INDEPENDENT.json; exit 1 on any mismatch.
Checks that are not independently recomputable here are listed under "not_rechecked" with the reason."""
import json, sys
from fractions import Fraction as F
from itertools import combinations, combinations_with_replacement, product
from math import comb, prod
from pathlib import Path
import sympy as sp

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session94"
DATA = json.loads((EV / "TASK7041_PLUS_OPS_ROWS.json").read_text())
OPS = DATA["ops"]


def rows(op, tag):
    return [r[1:] for r in OPS[op][""]["rows"] if r[0] == str(tag)]


def c(r, i):
    return F(r[i]) if i < len(r) else F(0)


RES = []


def check(task, name, got, expected):
    ok = got == expected; RES.append({"task": task, "check": name, "java": str(got), "independent": str(expected), "ok": ok}); return ok


# ---------------------------------------------------------------- E8 (T7181-T7184): own root system
def e8_roots():
    R = []
    for i, j in combinations(range(8), 2):
        for si, sj in product((1, -1), repeat=2):
            v = [0] * 8; v[i] = 2 * si; v[j] = 2 * sj; R.append(tuple(v))            # doubled coordinates
    for signs in product((1, -1), repeat=8):
        if signs.count(-1) % 2 == 0: R.append(tuple(signs))
    return R


def e8_checks():
    R = e8_roots(); assert len(R) == 240
    # Bourbaki simple roots (doubled): a1 = (1,-1,-1,-1,-1,-1,-1,1), a2 = 2(e1+e2), a3 = 2(e2-e1), a4 = 2(e3-e2), a5 = 2(e4-e3), a6 = 2(e5-e4), a7 = 2(e6-e5), a8 = 2(e7-e6)
    def e(i, s=2): v = [0] * 8; v[i] = s; return v
    def add(a, b): return [x + y for x, y in zip(a, b)]
    def neg(a): return [-x for x in a]
    S = [[1, -1, -1, -1, -1, -1, -1, 1], add(e(0), e(1)), add(e(1), neg(e(0))), add(e(2), neg(e(1))), add(e(3), neg(e(2))), add(e(4), neg(e(3))), add(e(5), neg(e(4))), add(e(6), neg(e(5)))]
    M = sp.Matrix(S).T
    grade = {}
    for r in R:
        coef = M.solve(sp.Matrix(r)); assert all(x.is_integer for x in coef)
        grade[r] = int(coef[4]) % 5                                                     # coefficient of alpha_5
    dims = [sum(1 for r in R if grade[r] == g) + (8 if g == 0 else 0) for g in range(5)]
    j = {int(r[0]): (int(r[1]), int(r[2])) for r in rows("e8-grading-94", 7181)}
    check("T7181", "grade dims", [j[g][0] for g in range(5)], dims)
    # g0 roots: 40 = 2 x 20 roots of A4 + A4 (orthogonal components)
    g0 = [r for r in R if grade[r] == 0]
    comp = []
    for r in g0:
        for C in comp:
            if any(sum(a * b for a, b in zip(r, s)) != 0 for s in C): C.append(r); break
        else: comp.append([r])
    merged = True
    while merged:
        merged = False
        for a, b in combinations(range(len(comp)), 2):
            if any(sum(x * y for x, y in zip(r, s)) != 0 for r in comp[a] for s in comp[b]): comp[a] += comp[b]; del comp[b]; merged = True; break
    check("T7181", "g0 = A4 + A4 (two orthogonal 20-root components)", sorted(len(C) for C in comp), [20, 20])
    # g1 x g1 -> g2: roots of grade 2 reached as alpha + beta (alpha, beta of grade 1)
    Rs = set(R); g1 = [r for r in R if grade[r] == 1]
    reached = {tuple(a + b for a, b in zip(x, y)) for x in g1 for y in g1 if tuple(a + b for a, b in zip(x, y)) in Rs}
    check("T7183", "image dim of g1 x g1 -> g2", int(rows("e8-grading-94", 7183)[0][0]), len(reached))
    check("T7182", "basis triples C(248, 3)", int(rows("e8-grading-94", 7182)[0][0]), comb(248, 3))
    check("T7184", "nullcone dim = dim g1 - dim Cartan subspace", int(rows("e8-grading-94", 7184)[0][0]), dims[1] - int(rows("e8-grading-94", 7183)[0][2]))


# ---------------------------------------------------------------- representation counts (T7102-T7106)
def partitions(n, parts):
    out = []
    def rec(rem, i, cur):
        if rem == 0: out.append(tuple(cur)); return
        for k in range(i, len(parts)):
            if parts[k][0] <= rem: rec(rem - parts[k][0], k, cur + [parts[k]])
    rec(n, 0, []); return out


def two_plane_class(types):
    """types: list of (irrep dim, multiplicity) over distinct irreps. Invariant 2-planes: a 2-dim irrep line in its isotypic part (P^(m-1)), a 2-plane inside a
    1-dim isotypic part (Gr(2, m)), or a sum of lines from two distinct 1-dim isotypic parts (P^(m1-1) x P^(m2-1)). Returns unique / none / degenerate."""
    opts, posdim = 0, False
    for i, (d, m) in enumerate(types):
        if d == 2: opts += 1; posdim |= m >= 2
        if d == 1 and m >= 2: opts += 1; posdim |= m >= 3
        if d == 1:
            for d2, m2 in types[i + 1:]:
                if d2 == 1: opts += 1; posdim |= m >= 2 or m2 >= 2
    return "none" if opts == 0 else "unique" if opts == 1 and not posdim else "degenerate"


def unique_two_plane(mult):
    return two_plane_class([(d, m) for (d, _), m in mult.items()]) == "unique"


def rep_checks():
    # Spin(3) = SU(2) -> SU(5): partitions of 5 into irreps of dim 1..5
    su2 = [(d, d) for d in range(1, 6)]
    reps = partitions(5, su2)
    from collections import Counter
    faithful = [p for p in reps if any(d % 2 == 0 for d, _ in p)]
    uniq = [p for p in reps if unique_two_plane(Counter(p))]
    fu = [p for p in uniq if p in faithful]
    r = rows("spin-classes-94", 37102)[0]
    check("T7102", "Spin(3) -> SU(5): reps, faithful, unique 2-plane, faithful+unique", [int(c(r, i)) for i in range(4)], [len(reps), len(faithful), len(uniq), len(fu)])
    # Spin(4) = SU(2) x SU(2): irreps (a, b), dim ab <= 5
    irr = [(a * b, (a, b)) for a in range(1, 6) for b in range(1, 6) if a * b <= 5]
    irr.sort()
    reps4 = partitions(5, irr)
    def faithful4(p): return any(t[0] % 2 == 0 for _, t in p) and any(t[1] % 2 == 0 for _, t in p) and any((t[0] + t[1]) % 2 == 1 for _, t in p)
    f4 = [p for p in reps4 if faithful4(p)]; u4 = [p for p in reps4 if unique_two_plane(Counter(p))]
    r = rows("spin-classes-94", 57102)[0]
    check("T7102", "Spin(4) -> SU(5): reps, faithful, unique, faithful+unique", [int(c(r, i)) for i in range(4)], [len(reps4), len(f4), len(u4), len([p for p in u4 if p in f4])])
    check("T7102", "Spin(2) -> SU(5): weight-multiplicity patterns = partitions of 5", int(c(rows("spin-classes-94", 17102)[0], 0)), len(partitions(5, [(d, d) for d in range(1, 6)])))
    # real orthogonal 10-dim reps of SU(2): odd irreps real (dim d), even irreps quaternionic (real dim 2d)
    real3 = [(d, d) for d in (1, 3, 5, 7, 9)] + [(2 * d, -d) for d in (2, 4) if 2 * d <= 10]
    check("T7103", "Spin(3) real 10-dim orthogonal reps", int(c(rows("spin-classes-94", 27103)[0], 0)), len(partitions(10, sorted(real3))))
    real4 = []
    for a in range(1, 11):
        for b in range(a if False else 1, 11):
            d = a * b
            if (a + b) % 2 == 1: d *= 2                                                     # quaternionic x real -> doubled
            if d <= 10: real4.append((d, (a, b)))
    check("T7103", "Spin(4) real 10-dim orthogonal reps", int(c(rows("spin-classes-94", 47103)[0], 0)), len(partitions(10, sorted(real4))))
    # Spin(2) -> Spin(10): cocharacters |m_i| <= 2 modulo W(D5)
    orb = 0
    for ms in combinations_with_replacement(range(3), 5): orb += 1 if 0 in ms else 2
    check("T7103", "Spin(2) -> Spin(10): W(D5) classes in the box |m| <= 2", int(c(rows("spin-classes-94", 7103)[0], 0)), orb)
    check("T7106", "irreducible Cl(n,0) module real dims n = 2, 3, 4", sorted(int(c(r, 1)) for r in rows("carrier-94", 7106)), [2, 4, 8])


# ---------------------------------------------------------------- hypercharges, anomalies, KO (T7122-T7138, T7156)
SECT = [(0, 0), (2, 0), (1, 1), (0, 2), (2, 2), (1, 3)]                                 # (nQ, nP) in Lambda^even (Q + P)


def Y(s): return F(s[0], 2) - F(s[1], 3)


def dimS(s): return comb(2, s[0]) * comb(3, s[1])


def spec_checks():
    ys = [Y(s) for s in SECT]
    check("T7122", "sector hypercharges", sorted(ys), sorted([F(0), F(1), F(1, 6), F(-2, 3), F(1, 3), F(-1, 2)]))
    check("T7122", "sector dims sum to 16", sum(dimS(s) for s in SECT), 16)
    tr1 = sum(dimS(s) * Y(s) for s in SECT); tr3 = sum(dimS(s) * Y(s) ** 3 for s in SECT)
    check("T7138", "Tr Y and Tr Y^3 on the 16", [tr1, tr3], [F(0), F(0)])
    # KO: J = swap o conj on W + Wbar; Gamma_pa = diag(1, -1) anticommutes with J; Gamma_Q = (-1)^nQ on both copies commutes (real signs)
    KO = {(1, 1): 0, (-1, -1): 2, (-1, 1): 4, (1, -1): 6}
    exp = {"pa": (KO[(1, -1)], KO[(-1, -1)]), "Q": (KO[(1, 1)], KO[(-1, 1)]), "paQ": (KO[(1, -1)], KO[(-1, -1)])}
    got = {}
    for r in rows("spectral-setup-94", 7124): got.setdefault(int(c(r, 0)), []).append(int(c(r, 3)))
    check("T7124", "KO dims per Gamma (J^2 = +1, -1)", sorted(tuple(v) for v in got.values()), sorted(exp.values()))


def family_checks():
    # kernel module of the reduced components: sector multiplicities (1, 1, 0, 0, 0, 2) in SECT order (0, 1, 1/6, -2/3, 1/3, -1/2)
    for r in rows("family-94", 7153):
        mult = [int(c(r, i)) for i in range(2, 8)]
        check("T7153", f"sector multiplicities component {r[0]}", mult, [1, 1, 0, 0, 0, 2])
        tr1 = sum(m * Y(s) for m, s in zip(mult, SECT)); tr3 = sum(m * Y(s) ** 3 for m, s in zip(mult, SECT))
        r6 = [x for x in rows("family-94", 7156) if x[0] == r[0]][0]
        check("T7156", f"Tr Y, Tr Y^3 on ker d (component {r[0]})", [F(r6[2]) / F(r6[3]) if F(r6[3]) else F(r6[2]), F(r6[4]) / F(r6[5])], [tr1, tr3])
    tot_cyc = 0
    for r in rows("family-94", 7151):
        V, E, cyc, kd, ck, idx = int(c(r, 2)), int(c(r, 3)), int(c(r, 4)), int(c(r, 5)), int(c(r, 6)), int(c(r, 7))
        tot_cyc += cyc
        if not (cyc == E - V + 1 and idx == 16 * (V - E) and ck == 16 * E - (16 * V - kd)):
            check("T7151", f"rank-nullity / Euler on component {r[0]}", (V, E, cyc, kd, ck, idx), "consistent")
    check("T7151", "fundamental cycles sum (E - V + 1 per component)", tot_cyc, 63)


# ---------------------------------------------------------------- holonomy type solutions (T7064, T7066): own solver
def types(n, A, C, Z):
    out = []
    def rec(rem, a, cc, z, start, cur):
        if z == 0:
            if rem == 0 and a == 0 and cc == 0: out.append(list(cur))
            return
        for d in range(start[0], n + 1):
            for m in range(1, n + 1):
                if (d, m) < start or d * m > rem or d * d > a or m * m > cc: continue
                rec(rem - d * m, a - d * d, cc - m * m, z - 1, (d, m), cur + [(d, m)])
    rec(n, A, C, Z, (1, 1), []); return out


def hol_checks():
    uq = dg = nn = 0
    for r in rows("holonomy-94", 7064):
        A, Cm, Z = int(c(r, 6)), int(c(r, 7)), int(c(r, 8))
        sol = types(5, A, Cm, Z)
        if len(sol) != 1: check("T7064", f"type solutions unique, component {r[0]}.{r[1]}", len(sol), 1)
        k = two_plane_class(sol[0]) if sol else "?"
        uq += k == "unique"; nn += k == "none"; dg += k == "degenerate"
    s = rows("holonomy-94", 17064)[0]
    check("T7066", "H-HOL counts (unique, degenerate, none)", [int(c(s, 2)), int(c(s, 3)), int(c(s, 4))], [uq, dg, nn])


# ---------------------------------------------------------------- chi_k shape expansion (T7162-T7165): sympy, own sphere moments
def chi_checks():
    t = sp.symbols("t")
    for k in (3, 4, 5):
        s = [(k - 1) * t] + [-t] * (k - 1)
        box = 2 * k / (2 * sum(sp.exp(-x) for x in s))                                  # chi/chi0 = A0 / A at fixed volume, uniform content
        ser = sp.series(box, t, 0, 5).removeO()
        r = [x for x in rows("chi-shape-94", 7164) if x[0] == "0" and x[1] == str(k)][0]
        check("T7164", f"box cubic coefficient k = {k}", F(r[2]) / F(r[3]), F(str(sp.nsimplify(ser.coeff(t, 3)))))
        h = [x for x in rows("chi-shape-94", 7162) if x[0] == str(k)][0]
        # |s|^2 on the axial branch = t^2 (k-1) k
        check("T7162", f"box Hessian h k = {k}", F(h[3]) / F(h[4]), F(str(sp.nsimplify(ser.coeff(t, 2)))) / ((k - 1) * k))
        # ellipsoid: A/A0 = E_u[ sqrt(sum u_i^2 exp(-2 s_i)) ] with exact sphere moments
        u = sp.symbols(f"u0:{k}")
        eps = sum(u[i] ** 2 * (sp.exp(-2 * s[i]) - 1) for i in range(k))
        f = sp.expand(sp.series(sp.sqrt(1 + sp.Symbol("e")), sp.Symbol("e"), 0, 4).removeO().subs(sp.Symbol("e"), sp.series(eps, t, 0, 4).removeO()))
        f = sp.expand(sp.series(f, t, 0, 4).removeO())
        def mom(expo):
            ms = [e // 2 for e in expo]
            if any(e % 2 for e in expo): return sp.Integer(0)
            num = prod(sp.factorial2(2 * m - 1) if m > 0 else 1 for m in ms); M = sum(ms)
            return sp.Rational(num, prod(k + 2 * j for j in range(M)))
        poly = sp.Poly(f, *u)
        E = sum(coef * mom(mon) for mon, coef in zip(poly.monoms(), poly.coeffs()))
        chi = sp.series(1 / E, t, 0, 4).removeO()
        r = [x for x in rows("chi-shape-94", 7164) if x[0] == "1" and x[1] == str(k)][0]
        check("T7164", f"ellipsoid cubic coefficient k = {k}", F(r[2]) / F(r[3]), F(str(sp.nsimplify(sp.expand(chi).coeff(t, 3)))))
        h = [x for x in rows("chi-shape-94", 7163) if x[0] == str(k)][0]
        check("T7163", f"ellipsoid Hessian h k = {k}", F(h[3]) / F(h[4]), F(str(sp.nsimplify(sp.expand(chi).coeff(t, 2)))) / ((k - 1) * k))


# ---------------------------------------------------------------- transition (T7171, T7175, T7176)
def trans_checks():
    tot = 0
    for k in (3, 4, 5):
        boxes = list(product(range(1, 5), repeat=k))
        for r in range(1, k):
            strict = sum(1 for l in boxes if sum(F(1, x) for x in l) / sum(F(1, x) for x in l[r:]) > 1); tot += strict
        agree = deg = dis = 0; ties = {}
        for l in boxes:
            U = [x * x for x in l]; I = [2 * sum(F(1, l[b]) for b in range(k) if b != a) for a in range(k)]
            au = [a for a in range(k) if U[a] == min(U)]; ai = [a for a in range(k) if I[a] == min(I)]
            if len(au) == 1 and len(ai) == 1: agree += au == ai; dis += au != ai
            elif len(au) > 1 and len(ai) > 1: deg += 1
            else: dis += 1
            ties[len(au)] = ties.get(len(au), 0) + 1
        r = [x for x in rows("transition-94", 7175) if x[0] == str(k)][0]
        check("T7175", f"OP19 k = {k} (boxes, agree, degenerate, disagree)", [int(c(r, i)) for i in range(1, 5)], [len(boxes), agree, deg, dis])
        jt = {int(x[1]): int(x[2]) for x in rows("transition-94", 7176) if x[0] == str(k)}
        check("T7176", f"tie distribution k = {k}", jt, ties)
    check("T7171", "strict re-trigger cases", sum(int(c(r, 3)) for r in rows("transition-94", 7171)), tot)


# ---------------------------------------------------------------- first-order census recomputation (T7142, Rule 108): own representation model
# W sectors as abstract tensor factors: 0 Lambda0 (1), 1 Lambda2Q (1), 2 Q (x) P (2 x 3), 3 Lambda2P = conj(P) (3), 4 Lambda2Q (x) Lambda2P (3), 5 Q (x) Lambda3P (2)
import numpy as np
SDIM = [1, 1, 6, 3, 3, 2]
ADM = [(0, 1), (0, 1), (0, 1, 2, 3), (0, 1, 4), (0, 1, 4), (0, 1, 2)]
SECTORS_NQ = [0, 2, 1, 0, 2, 1]


def gens24():
    g = [("C", 1), ("C", 1j)]
    for h in (np.eye(2), np.diag([1j, -1j]), np.array([[0, -1], [1, 0]]), np.array([[0, 1j], [1j, 0]])): g.append(("H", np.array(h, dtype=complex)))
    for a in range(3):
        for b in range(3):
            for z in (1, 1j):
                E = np.zeros((3, 3), dtype=complex); E[a, b] = z; g.append(("M", E))
    return g


G24 = gens24()


def actW(code, s, g):
    f, x = g; d = SDIM[s]; Z = np.zeros((d, d), dtype=complex)
    if code in (0, 1): return Z if f != "C" else (x if code == 0 else np.conj(x)) * np.eye(d)
    if code == 2:
        if f != "H": return Z
        return np.kron(x, np.eye(3)) if s == 2 else x
    if code == 3: return Z if f != "M" else np.kron(np.eye(2), x)
    if code == 4: return Z if f != "M" else np.conj(x)
    raise ValueError


def actWb(code, s, g, bar):
    f, x = g; d = SDIM[s]
    if bar == 0: return np.conj(actW(code, s, g))
    if f != "C": return np.zeros((d, d), dtype=complex)
    return (x if bar == 1 else np.conj(x)) * np.eye(d)


def rho(S, codes, bar, g): s = S % 6; return actW(codes[s], s, g) if S < 6 else actWb(codes[s], s, g, bar)
def sigma(S, codes, bar, g): s = S % 6; return actWb(codes[s], s, g, bar).T if S < 6 else actW(codes[s], s, g).T
def gsign(gam, S): pa = 1 if S < 6 else -1; q = (-1) ** SECTORS_NQ[S % 6]; return pa if gam == 0 else q if gam == 1 else pa * q


P1 = 1000033                                                                             # prime = 1 mod 4 (sqrt(-1) exists mod p)


def sqrtm1(p):
    for a in range(2, 500):
        x = pow(a, (p - 1) // 4, p)
        if x * x % p == p - 1: return x


def rank_modp(M, p):
    iu = sqrtm1(p); A = [[(int(round(z.real)) + int(round(z.imag)) * iu) % p for z in row] for row in M]; r = 0; n = len(A[0]) if A else 0
    for col in range(n):
        piv = next((i for i in range(r, len(A)) if A[i][col]), None)
        if piv is None: continue
        A[r], A[piv] = A[piv], A[r]; inv = pow(A[r][col], p - 2, p); A[r] = [x * inv % p for x in A[r]]
        for i in range(len(A)):
            if i != r and A[i][col]: f = A[i][col]; A[i] = [(x - f * y) % p for x, y in zip(A[i], A[r])]
        r += 1
        if r == n: break
    return r


BLK = {}


def block_kernel(S, T, cs, ct, bar):
    key = (S, T, cs, ct, bar)
    if key in BLK: return BLK[key]
    codes = {S % 6: cs, T % 6: ct}
    ds, dt = SDIM[S % 6], SDIM[T % 6]; n = ds * dt; rows_ = []
    for g in G24:
        rT, rS = rho(T, codes, bar, g), rho(S, codes, bar, g)
        for h in G24:
            sT, sS = sigma(T, codes, bar, h), sigma(S, codes, bar, h)
            # X -> (X rT - rS X) sT - sS (X rT - rS X) for X = D_ST (ds x dt), row-major vec(A X B) = kron(A, B^T) vec(X)
            rows_.append(np.kron(np.eye(ds), (rT @ sT).T) - np.kron(rS, sT.T) - np.kron(sS, rT.T) + np.kron(sS @ rS, np.eye(dt)))
    M = np.vstack(rows_); M = M[np.abs(M).sum(axis=1) > 0]
    rk = int(np.linalg.matrix_rank(M)) if len(M) else 0
    if len(M):
        U = np.unique(np.round(M, 9), axis=0)
        assert rank_modp(U.tolist(), P1) == rk, ("rank disagreement", key)
    BLK[key] = n - rk; return n - rk


def order0(codes, bar):
    cd = dict(enumerate(codes))
    for S in range(12):
        for g in G24:
            R = rho(S, cd, bar, g)
            for h in G24:
                Sg = sigma(S, cd, bar, h)
                if np.abs(R @ Sg - Sg @ R).max() > 1e-12: return False
    return True


# ---------------------------------------------------------------- T7132 invariance algebra recomputation (own model, float SVD with tolerance; exploration-grade cross-check)
def ugen13():
    u = [("C", 1j)]
    for h in G24[3:6]: u.append(h)
    for a in range(3):
        for b in range(a + 1, 3):
            E = np.zeros((3, 3), dtype=complex); E[a, b], E[b, a] = 1, -1; u.append(("M", E))
            E = np.zeros((3, 3), dtype=complex); E[a, b], E[b, a] = 1j, 1j; u.append(("M", E))
    for a in range(3):
        E = np.zeros((3, 3), dtype=complex); E[a, a] = 1j; u.append(("M", E))
    return u


U13 = ugen13()
NULL, INVR = {}, {}


def block_null(S, T, cs, ct, bar):
    key = (S, T, cs, ct, bar)
    if key in NULL: return NULL[key]
    codes = {S % 6: cs, T % 6: ct}; ds, dt = SDIM[S % 6], SDIM[T % 6]; rows_ = []
    for g in G24:
        rT, rS = rho(T, codes, bar, g), rho(S, codes, bar, g)
        for h in G24:
            sT, sS = sigma(T, codes, bar, h), sigma(S, codes, bar, h)
            rows_.append(np.kron(np.eye(ds), (rT @ sT).T) - np.kron(rS, sT.T) - np.kron(sS, rT.T) + np.kron(sS @ rS, np.eye(dt)))
    M = np.vstack(rows_); _, s, vh = np.linalg.svd(M, full_matrices=False); rk = int((s > 1e-9).sum())
    NULL[key] = [vh[i].conj().reshape(ds, dt) for i in range(rk, ds * dt)]; return NULL[key]


def xi13(S, codes, bar, u):
    P = S + 6 if S < 6 else S - 6
    return rho(S, codes, bar, u) + np.conj(rho(P, codes, bar, u))


def inv_rows(S, T, cs, ct, bar):
    key = (S, T, cs, ct, bar)
    if key in INVR: return INVR[key]
    K = block_null(S, T, cs, ct, bar); codes = {S % 6: cs, T % 6: ct, (S + 6) % 12 % 6: cs, (T + 6) % 12 % 6: ct}
    if not K: INVR[key] = np.zeros((0, 13)); return INVR[key]
    xs = [xi13(S, codes, bar, u) for u in U13]; xt = [xi13(T, codes, bar, u) for u in U13]
    cols = [np.concatenate([np.concatenate([(xs[u] @ X - X @ xt[u]).ravel() for X in K]).real, np.concatenate([(xs[u] @ X - X @ xt[u]).ravel() for X in K]).imag]) for u in range(13)]
    A = np.array(cols).T; _, s, vh = np.linalg.svd(A, full_matrices=False); rk = int((s > 1e-9).sum())
    INVR[key] = vh[:rk]; return INVR[key]


def invariance_py(codes, bar, gam):
    R = [inv_rows(S, T, codes[S % 6], codes[T % 6], bar) for S in range(12) for T in range(12) if gsign(gam, S) == -gsign(gam, T)]
    R = np.vstack([r for r in R if len(r)]) if any(len(r) for r in R) else np.zeros((0, 13))
    rk = int((np.linalg.svd(R, compute_uv=False) > 1e-9).sum()) if len(R) else 0
    su2 = len(R) == 0 or np.abs(R[:, 1:4]).max() < 1e-9
    su3 = len(R) == 0 or (np.abs(R[:, 4:10]).max() < 1e-9 and np.abs(R[:, 10] - R[:, 11]).max() < 1e-9 and np.abs(R[:, 11] - R[:, 12]).max() < 1e-9)
    return 13 - rk, int(su2), int(su3)


def census_checks():
    from itertools import product as P
    allcodes = list(P(*ADM)); o0 = 0; ob = [0, 0, 0]; nz = 0; mn = 10 ** 9; mx = 0; n = 0; inv = []
    for codes in allcodes:
        for bar in range(3):
            ok = order0(codes, bar)
            for gam in range(3):
                kers = None
                for eps in (1, -1):
                    n += 1
                    if not ok: continue
                    if kers is None:
                        kers = sum(block_kernel(S, T, codes[S % 6], codes[T % 6], bar) for S in range(12) for T in range(12) if gsign(gam, S) == -gsign(gam, T))
                        iv = invariance_py(codes, bar, gam) if kers > 0 else None
                    o0 += 1; ob[bar] += 1; nz += kers > 0; mn = min(mn, kers); mx = max(mx, kers)
                    if iv: inv.append(iv)
    r = rows("spectral-census-94", 7127)[0]
    check("T7127", "branches, order-zero, by antiparticle option (CONJ, LAM, LAMBAR)", [int(c(r, i)) for i in range(5)], [n, o0] + ob)
    r = rows("spectral-census-94", 7129)[0]
    check("T7142", "first-order kernel: #order-zero, #nonzero, min, max (complex dim; numpy rank = rank mod p)", [int(c(r, i)) for i in range(4)], [o0, nz, mn, mx])
    if rows("spectral-census-94", 7132):
        r = rows("spectral-census-94", 7132)[0]; d = [x[0] for x in inv]
        check("T7132", "invariance algebra in u(A_F) over the kernel != 0 branches: #, min, max, #su2_H, #su3, #both (own model, SVD)", [int(c(r, i)) for i in range(6)],
              [len(inv), min(d), max(d), sum(x[1] for x in inv), sum(x[2] for x in inv), sum(1 for x in inv if x[1] and x[2])])
        check("T7132", "invariance dimension distribution", {int(c(x, 0)): int(c(x, 1)) for x in rows("spectral-census-94", 17132)}, {k: d.count(k) for k in sorted(set(d))})


# ---------------------------------------------------------------- A3 bookkeeping (T7084-T7088)
def a3_checks():
    r = rows("a3-cert-94", 7084)[0]
    check("T7084", "multi-line = 71 = 84 - 13; unstable = S93 destabilised + AD-142 unstable", [int(c(r, 0)), int(c(r, 5))], [84 - 13, int(c(r, 1)) + int(c(r, 3))])
    ex = [(int(c(x, 0)), int(c(x, 1))) for x in rows("a3-cert-94", 7085)]
    check("T7085", "one-line excess 6k, k = 1..9", ex, [(k, 6 * k) for k in range(1, 10)])
    check("T7087", "stabiliser dim of a one-line star: dim u(2) + dim u(3) = 4 + 9", int(c(rows("a3-stab-94", 7087)[0], 2)), 4 + 9)


NOT_RECHECKED = {
    "kato-94 / holonomy-94 exact transports": "needs the 81 native fibres over the multiquadratic field; recomputed only as invariants (type solver, Euler / rank-nullity, H-HOL counts)",
    "spectral-census-94 D_F real dimensions": "the Hermitian / J / Gamma-odd real D_F spaces and the Higgs / leptoquark block counts are not re-derived; the complex first-order kernels are (census_checks)",
    "carrier-94 Kahler-angle witness": "requires the native real structure; dimension formula n(n-1)/2 checked in the report only",
    "e8-grading-94 Jacobi over all triples": "the Frenkel-Kac cocycle bracket is not re-implemented; the triple count and root-level grading / image are rechecked",
}


def main():
    e8_checks(); rep_checks(); spec_checks(); family_checks(); hol_checks(); chi_checks(); trans_checks(); a3_checks(); census_checks()
    ok = sum(1 for r in RES if r["ok"])
    out = {"session": 94, "checks": RES, "passed": ok, "total": len(RES), "not_rechecked": NOT_RECHECKED}
    (EV / "TASK7041_PLUS_CHECK_INDEPENDENT.json").write_text(json.dumps(out, indent=1, ensure_ascii=False) + "\n")
    for r in RES:
        if not r["ok"]: print("MISMATCH", r)
    print(f"{ok}/{len(RES)} independent checks pass")
    sys.exit(0 if ok == len(RES) else 1)


if __name__ == "__main__":
    main()
