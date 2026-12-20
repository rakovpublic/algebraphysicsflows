#!/usr/bin/env python3
"""Session 95 independent checker (T7248, T7273, T7293, T7313, T7325, T7353, T7370). Recomputes Session 95 numbers along code paths that share nothing with the Java
operations (Python fractions / integers, sympy; numpy only for the finite-cutoff transfer comparator; own E8 root system, own weight counting, own type solver) and compares them with the Java rows in
docs/audit/evidence/session95/TASK7211_PLUS_OPS_ROWS.json. Writes TASK7211_PLUS_CHECK_INDEPENDENT.json; exit 1 on any mismatch.
Checks that are not independently recomputable here are listed under "not_rechecked" with the reason."""
import json, sys
from fractions import Fraction as F
from itertools import combinations, combinations_with_replacement, permutations, product
from math import comb, prod
from pathlib import Path
import numpy as np
import sympy as sp

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session95"
DATA = json.loads((EV / "TASK7211_PLUS_OPS_ROWS.json").read_text())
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


# ---------------------------------------------------------------- Block B (T7248): Wedderburn identities and the Rule 128 variety from (n_i, m_i)
def decode(code):
    """type code = sum over blocks of (10 n + m) * 100^position (Java typeCode); returns sorted (n, m) list."""
    out = []
    while code > 0:
        t = code % 100; out.append((t // 10, t % 10)); code //= 100
    return sorted(out)


def plane_class(types):
    """A-invariant 2-planes in L = sum C^{n_i} (x) C^{m_i}: choose W_i in C^{m_i} with sum n_i dim W_i = 2; component dim = sum d_i (m_i - d_i).
    Returns (#components, max dim, unique point)."""
    comps = []
    for d in product(*[range(m + 1) for _, m in types]):
        if sum(n * di for (n, _), di in zip(types, d)) == 2:
            comps.append(sum(di * (m - di) for (_, m), di in zip(types, d)))
    if not comps:
        return 0, -1, 0
    return len(comps), max(comps), int(len(comps) == 1 and comps[0] == 0)


def block_b():
    g = rows("groupoid-95", 7226); s = rows("groupoid-95", 17226)[0]
    check("T7248", "complex totals (vertices, edges, singular, triangles) = sum of per-complex rows", [ci(s, k) for k in (1, 2, 3, 4)], [sum(ci(r, k) for r in g) for k in (1, 2, 3, 4)])
    check("T7248", "#complexes", ci(s, 0), len(g))
    comps = rows("groupoid-95", 7227)
    check("T7248", "#components = sum over complexes", ci(rows("groupoid-95", 17230)[0], 0), sum(ci(r, 1) for r in comps))
    wd = {(ci(r, 0), ci(r, 1)): r for r in rows("wedderburn-95", 7235)}
    cm = {(ci(r, 0), ci(r, 1)): r for r in rows("wedderburn-95", 7232)}
    al = {(ci(r, 0), ci(r, 1)): r for r in rows("wedderburn-95", 7231)}
    hh = {(ci(r, 0), ci(r, 1)): r for r in rows("hhold-95", 7236)}
    okA = okC = okZ = okL = okH = 0
    for k, r in wd.items():
        T = decode(ci(r, 3))
        okL += sum(n * m for n, m in T) == 5
        okA += ci(al[k], 3) == sum(n * n for n, _ in T)
        okC += ci(cm[k], 2) == sum(m * m for _, m in T)
        okZ += ci(cm[k], 3) == len(T)
        okH += [ci(hh[k], 2), ci(hh[k], 3), ci(hh[k], 4)] == list(plane_class(T))
    n = len(wd)
    check("T7248", "certified types: sum n_i m_i = 5 (dim L)", okL, n)
    check("T7248", "dim A (products and adjoints) = sum n_i^2", okA, n)
    check("T7248", "dim commutant = sum m_i^2", okC, n)
    check("T7248", "dim centre = #blocks", okZ, n)
    check("T7248", "Rule 128 variety (#components, max dim, unique point) by own solver", okH, n)
    uni = sum(1 for k in wd if plane_class(decode(ci(wd[k], 3)))[2] == 1)
    fam = sum(1 for k in wd if plane_class(decode(ci(wd[k], 3)))[1] > 0)
    none = sum(1 for k in wd if plane_class(decode(ci(wd[k], 3)))[0] == 0)
    s36 = rows("hhold-95", 17236)[0]
    check("T7248", "H-HOL-D counts unique / family / none", [ci(s36, 2), ci(s36, 3), ci(s36, 4)], [uni, fam, none])
    d45 = rows("dirichlet-95", 7245)
    check("T7248", "Dirichlet zero set = variety points (#E = 0 equals #points)", sum(ci(r, 3) for r in d45), sum(ci(r, 2) for r in d45))
    d46 = rows("dirichlet-95", 17246)[0]
    check("T7248", "all-zero stars = one-line + multi-line", ci(d46, 1), ci(d46, 2) + ci(d46, 3))


# ---------------------------------------------------------------- Block C (T7273): Pluecker Groebner / Hilbert, characters, SL5 invariants, incidence pair count
X = sp.symbols("p01 p02 p03 p04 p12 p13 p14 p23 p24 p34")
P = {(a, b): X[i] for i, (a, b) in enumerate(combinations(range(5), 2))}


def plucker():
    return [P[a, b] * P[cc, d] - P[a, cc] * P[b, d] + P[a, d] * P[b, cc] for a, b, cc, d in combinations(range(5), 4)]


def hilbert_from_leading(lead, d):
    """number of degree-d monomials in 10 variables not divisible by any leading monomial."""
    cnt = 0
    for mono in combinations_with_replacement(range(10), d):
        e = [0] * 10
        for v in mono: e[v] += 1
        if not any(all(e[i] >= l[i] for i in range(10)) for l in lead): cnt += 1
    return cnt


def weights_S(d):
    """weight multiplicities of S^d(Lambda^2 C^5): multisets of the 10 weights e_a + e_b."""
    W = {}
    pw = [tuple(1 if t in (a, b) else 0 for t in range(5)) for a, b in combinations(range(5), 2)]
    for mono in combinations_with_replacement(range(10), d):
        w = tuple(sum(pw[i][t] for i in mono) for t in range(5)); W[w] = W.get(w, 0) + 1
    return W


def convolve(A, B):
    out = {}
    for a, x in A.items():
        for b, y in B.items():
            w = tuple(i + j for i, j in zip(a, b)); out[w] = out.get(w, 0) + x * y
    return out


def sign(p):
    s, seen = 1, [False] * len(p)
    for i in range(len(p)):
        if not seen[i]:
            j, L = i, 0
            while not seen[j]: seen[j] = True; j = p[j]; L += 1
            s *= (-1) ** (L - 1)
    return s


def mult_irrep(W, lam):
    rho = (4, 3, 2, 1, 0); lr = [l + r for l, r in zip(lam, rho)]
    return sum(sign(p) * W.get(tuple(lr[p[i]] - rho[i] for i in range(5)), 0) for p in permutations(range(5)))


def block_c():
    G = sp.groebner(plucker(), *X, order="grevlex")
    pl = rows("plucker-95", 7252)
    check("T7273", "grevlex reduced Groebner basis size (sympy)", ci(pl[0], 6), len(G.exprs))
    GL = sp.groebner(plucker(), *X, order="lex")
    check("T7273", "lex reduced basis size and max degree (sympy)", [ci(pl[1], 6), ci(pl[1], 7)], [len(GL.exprs), max(sp.Poly(g, *X).total_degree() for g in GL.exprs)])
    lead = [sp.Poly(sp.LM(g, *X, order="grevlex"), *X).monoms()[0] for g in G.exprs]
    hf = rows("plucker-95", 17253)
    ok = all(ci(r, 1) == hilbert_from_leading(lead, ci(r, 0)) == (ci(r, 0) + 1) * (ci(r, 0) + 2) ** 2 * (ci(r, 0) + 3) ** 2 * (ci(r, 0) + 4) // 144 for r in hf)
    check("T7273", "Hilbert function from own leading-monomial count = formula = Java", ok, True)
    h = rows("plucker-95", 7253)[0]
    t = sp.symbols("t"); num = sp.expand(sum(((d + 1) * (d + 2) ** 2 * (d + 3) ** 2 * (d + 4) // 144) * t ** d for d in range(12)) * (1 - t) ** 7)
    num = sp.Poly(sp.series(num, t, 0, 6).removeO(), t)
    check("T7273", "Hilbert numerator 1 + 3t + t^2, Krull dim 7, degree 5", [ci(h, 0), ci(h, 1), ci(h, 2), ci(h, 3), ci(h, 4)], [7, 5] + [int(num.coeff_monomial(t ** k)) for k in range(3)])
    WS = {d: weights_S(d) for d in range(1, 4)}
    okd = okt = 0; ch = rows("characters-95", 7257)
    for r in ch:
        d = [ci(r, k) for k in range(1, 5) if ci(r, k) > 0]
        okd += ci(r, 5) == prod(comb(9 + x, x) for x in d)
        if sum(d) * 2 % 5 == 0:
            W = WS[d[0]]
            for x in d[1:]: W = convolve(W, WS[x])
            cc = sum(d) * 2 // 5; okt += ci(r, 9) == mult_irrep(W, (cc,) * 5)
        else:
            okt += ci(r, 9) == 0
    check("T7273", "multidegree dims = prod binom(9 + d_i, d_i)", okd, len(ch))
    check("T7273", "SL5 invariant multiplicities by own Racah-Speiser weight counting", okt, len(ch))
    inc = rows("incidence-95", 17255)
    check("T7273", "label pairs over all stars = sum binom(#labels, 2)", ci(rows("incidence-95", 7255)[0], 0), sum(comb(ci(r, 1), 2) for r in inc))
    lam = (3, 3, -2, -2, -2)
    check("T7273", "|lambda|^2 of the A3 1-PS and sum zero", [ci(rows("nullcone-95", 27260)[0], 0), sum(lam)], [sum(x * x for x in lam), 0])
    nl = rows("nullcone-95", 7259); st = rows("nullcone-95", 7260)
    check("T7273", "#one-line stars = #A3 stars in the trace table", len(nl), sum(1 for r in rows("traces-95", 7263) if ci(r, 5) == 1))
    check("T7273", "Hesselink summary: one-line count", ci(rows("nullcone-95", 17260)[0], 1), sum(ci(r, 1) for r in st))


# ---------------------------------------------------------------- Block D (T7293): su(5), H-ISO stabiliser dimensions, Hom dims from SU(5) decompositions
OBJ = {0: {0: 1}, 1: {1: 1}, 2: {4: 1}, 3: {2: 1}, 4: {3: 1}, 5: {4: 1}, 6: {0: 1}, 7: {0: 1, 2: 1, 4: 1}, 8: {0: 2, 1: 1, 2: 1, 3: 1, 4: 1}}   # SU(5) irreps Lambda^k (Lambda^5 = Lambda^0, Lbar = Lambda^4)


def block_d():
    r79 = rows("tannaka-95", 7279)[0]
    check("T7293", "su(5): real dim 24, centre 0, rank 4", [ci(r79, 0), ci(r79, 2), ci(r79, 6)], [5 * 5 - 1, 0, 4])
    check("T7293", "Killing form negative definite on su(5) (n- = 24)", [ci(r79, 3), ci(r79, 4), ci(r79, 5)], [0, 24, 0])
    okh = 0; hm = rows("tannaka-95", 7278)
    for r in hm:
        a, b = OBJ[ci(r, 0)], OBJ[ci(r, 1)]; okh += ci(r, 3) == sum(m * b.get(k, 0) for k, m in a.items())
    check("T7293", "Hom dims (characters) = own SU(5) decomposition products", okh, len(hm))
    check("T7293", "End(L) = C", ci(rows("tannaka-95", 7281)[0], 0), 1)
    ok = 0
    for r in rows("hiso-95", 7284):
        n = ci(r, 0); ok += [ci(r, 3), ci(r, 5), ci(r, 7)] == [(5 - n) ** 2, n * (n - 1) // 2 + (5 - n) ** 2, n * n + (5 - n) ** 2]
    check("T7293", "H-ISO (b) stabiliser dims (5-n)^2, n(n-1)/2 + (5-n)^2, n^2 + (5-n)^2", ok, 3)
    ok = sum(ci(r, 2) == ci(r, 0) ** 2 + (5 - ci(r, 0)) ** 2 - 1 for r in rows("hiso-95", 7285))
    check("T7293", "H-ISO (c) splitting stabiliser dim n^2 + (5-n)^2 - 1", ok, 3)
    check("T7293", "P_Q benchmark S(U(2) x U(3)) = 4 + 9 - 1", ci(rows("hiso-95", 7289)[0], 1), 12)
    w = rows("hiso-95", 7287)[0]; om = F(ci(w, 1), ci(w, 2))
    check("T7293", "Kaehler-angle countermodel omega in (0, 1)", 0 < om < 1, True)


# ---------------------------------------------------------------- Block E (T7313): SM comparator arithmetic
def block_e():
    # one generation, left-handed Weyl fields: (SU3 dim, SU2 dim, Y)
    gen = [(3, 2, F(1, 6)), (3, 1, F(-2, 3)), (3, 1, F(1, 3)), (1, 2, F(-1, 2)), (1, 1, F(1)), (1, 1, F(0))]
    Y3 = sum(a * b * y ** 3 for a, b, y in gen); Y1 = sum(a * b * y for a, b, y in gen)
    YT = sum(a * y * F(1, 2) for a, b, y in gen if b == 2); YH = sum(b * y * F(1, 2) for a, b, y in gen if a == 3)
    a = rows("joint-95", 7305)[0]
    check("T7313", "anomaly sums Y^3, Y, Y T3^2, Y H3^2 vanish (own hypercharges); Java flag", [ci(a, 6)] + [str(x) for x in (Y3, Y1, YT, YH)], [1, "0", "0", "0", "0"])
    f = rows("fluct-95", 7302)[0]
    check("T7313", "one complex Higgs doublet: real dim 4 = Phi dim; conjugate pair counted once", [ci(f, 0), ci(f, 1), ci(rows("fluct-95", 7300)[0], 2)], [8, 2 * 2, 1])
    j = rows("joint-95", 7309)[0]
    check("T7313", "census analysed + blocked = total", ci(j, 1) + ci(j, 2), ci(j, 0))
    check("T7313", "field-content histogram covers every analysed branch", sum(ci(r, 1) for r in rows("joint-95", 17310)), ci(j, 1))
    t = rows("joint-95", 27310)[0]
    check("T7313", "colour-triplet split covers every analysed branch", ci(t, 0) + ci(t, 1), ci(j, 1))


# ---------------------------------------------------------------- Block F (T7325): Dirac index arithmetic, quiver Euler form
def block_f():
    d20 = {ci(r, 0): r for r in rows("dirac-95", 7320)}; d21 = {ci(r, 0): r for r in rows("dirac-95", 7321)}
    g = {ci(r, 0): r for r in rows("groupoid-95", 7226)}
    check("T7325", "Dirac chain dims: C^0 = 5|V|, C^1 = 5|E_ns| (|V| = groupoid vertices)", sum(ci(d20[k], 1) == ci(g[k], 1) for k in d20), len(d20))
    check("T7325", "index 5(|V| - |E_ns|) = dim C^0 - dim C^1", sum(ci(d21[k], 5) == 5 * (ci(d20[k], 1) - ci(d20[k], 2)) for k in d21), len(d21))
    comp = {ci(r, 0): ci(r, 1) for r in rows("groupoid-95", 7227)}
    check("T7325", "ker d <= 5 x #components (fixed space of each component)", sum(ci(d21[k], 1) <= 5 * comp[k] for k in d21), len(d21))
    q = rows("quiver-95", 7323)
    check("T7325", "Euler form 25 - 6k and Ext^1 = End - Euler on every star", sum(ci(r, 3) == 25 - 6 * ci(r, 1) and ci(r, 4) == ci(r, 2) - ci(r, 3) for r in q), len(q))
    check("T7325", "S-multiplicity 2 iff A3 (84/84)", sum((ci(r, 5) == 2) == (ci(r, 6) == 1) for r in q), len(q))


# ---------------------------------------------------------------- Block G (T7353): expansions, threshold, transfer gap, genericity, coarea
def a2_box(n):
    """exact truncated power series (Fractions): chi(t) = 1 / mean_i exp(-t p_i) for a zero-sum box profile p; returns [t^2] chi / sum p_i^2."""
    pt = [F(i + 1) for i in range(n - 1)]; pt.append(-sum(pt))
    m = [sum((-p) ** k for p in pt) / n / F(prod(range(1, k + 1))) for k in range(3)]       # mean exp(-tp) to order 2
    inv = [1 / m[0], F(0), F(0)]
    for k in (1, 2): inv[k] = -sum(m[j] * inv[k - j] for j in range(1, k + 1)) / m[0]
    return inv[2] / sum(p * p for p in pt)


def block_g():
    ex = {(ci(r, 0), ci(r, 1)): c(r, 4) for r in rows("homog-95", 7328)}
    check("T7353", "box a2 = -1/(2n) (own exact power-series inverse of mean e^{-t p})", [ex[0, n] for n in (3, 4, 5)], [a2_box(n) for n in (3, 4, 5)])
    check("T7353", "ellipsoid a2 = -(n+1)/(n(n+2)) (sphere moments E u_i^2 = 1/n, E u_i^2 u_j^2 = (1 + 2 delta)/(n(n+2)))", [ex[1, n] for n in (3, 4, 5)], [F(-(n + 1), n * (n + 2)) for n in (3, 4, 5)])
    hw = rows("homog-95", 7327)
    check("T7353", "homogeneity weight w = n - (n - 1) = 1 in both conventions", sorted({ci(r, 3) for r in hw}), [1])
    check("T7353", "dilation: no critical point", sum(ci(r, 2) for r in rows("homog-95", 17329)), 0)
    th = rows("postevent-95", 7339)
    eta = c(rows("postevent-95", 7345)[0], 0)
    check("T7353", "threshold f* = (1 - 1/rho)/eta with eta from the AD-124 residue row, and rho (1 - eta f*) = 1", sum(c(r, 1) == (1 - 1 / c(r, 0)) / eta and c(r, 0) * (1 - eta * c(r, 1)) == 1 for r in th), len(th))
    tr = rows("transfer-95", 7341)[0]; L, x = ci(tr, 0), c(tr, 1)
    T = np.array([[comb(l + lp - 1, l - 1) * float(x) ** (l + lp) for l in range(1, L + 1)] for lp in range(1, L + 1)])
    ev = sorted(np.linalg.eigvals(T).real, reverse=True)
    check("T7353", "transfer eigenvalues (numpy) inside the Sturm intervals; gap", [bool(c(tr, 4) <= ev[0] <= c(tr, 5)), bool(c(tr, 6) <= ev[1] <= c(tr, 7)), bool(ev[0] > ev[1])], [True, True, True])
    ge = rows("modes-95", 7337)
    def codim(n, r): return n * (n + 1) // 2 - (r * (n - r) + 1 + (n - r) * (n - r + 1) // 2)
    check("T7353", "genericity codim r(r+1)/2 - 1 (own dimension count)", sum(ci(r, 2) == codim(ci(r, 0), ci(r, 1)) == ci(r, 1) * (ci(r, 1) + 1) // 2 - 1 for r in ge), len(ge))
    ok = 0
    for r in rows("quotient-95", 7349):
        n = ci(r, 0); h = sp.Rational(n - 1, 2)
        surf = 2 * sp.pi ** h / sp.gamma(h)                                                    # area of S^{n-2}
        radial = sp.gamma(h) * sp.gamma(sp.Rational(3, 2)) / sp.gamma(h + sp.Rational(3, 2)) / 2   # int_0^1 r^{n-2} sqrt(1 - r^2) dr = B((n-1)/2, 3/2) / 2
        co = 2 * surf * radial
        om = sp.pi ** sp.Rational(n, 2) / sp.gamma(sp.Rational(n, 2) + 1)
        jv = sp.Rational(str(c(r, 1))) * sp.sqrt(sp.pi) ** ci(r, 2)
        ok += sp.gammasimp(co / om) == 1 and sp.gammasimp(jv / om) == 1
    check("T7353", "coarea int_B^{n-1} 2 sqrt(1 - |y|^2) = omega_n = Java (sympy)", ok, len(rows("quotient-95", 7349)))


# ---------------------------------------------------------------- Block H (T7361): E8 Vinberg supports, own root system and grading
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
    Minv = sp.Matrix(S).T.inv()                                                          # exact
    row4 = [F(int(sp.fraction(x)[0]), int(sp.fraction(x)[1])) for x in Minv.row(4)]
    grade = {}
    for r in R:
        g = sum(a * b for a, b in zip(row4, r)); assert g.denominator == 1; grade[r] = int(g) % 5
    return R, grade


def block_h():
    R, grade = e8(); Rs = set(R)
    g0 = [r for r in R if grade[r] == 0]; g1 = [r for r in R if grade[r] == 1]; idx = {r: i for i, r in enumerate(g1)}
    s = rows("e8-supports-95", 17361)[0]
    check("T7361", "#grade-0 and #grade-1 roots (own grading)", [ci(s, 0), ci(s, 1)], [len(g0), len(g1)])
    dot = lambda a, b: sum(x * y for x, y in zip(a, b))
    refl = lambda b, a: tuple(x - (dot(b, a) // 4) * y for x, y in zip(b, a))
    act = [[idx[refl(b, a)] for b in g1] for a in g0]
    m = len(g1)
    okp = [[i != j and tuple(x - y for x, y in zip(g1[i], g1[j])) not in Rs for j in range(m)] for i in range(m)]
    def rank(vs):                                                                           # exact Fraction elimination
        M = [[F(x) for x in v] for v in vs]; rk = 0
        for col in range(8):
            piv = next((i for i in range(rk, len(M)) if M[i][col] != 0), None)
            if piv is None: continue
            M[rk], M[piv] = M[piv], M[rk]
            for i in range(len(M)):
                if i != rk and M[i][col] != 0:
                    f = M[i][col] / M[rk][col]; M[i] = [a - f * b for a, b in zip(M[i], M[rk])]
            rk += 1
        return rk
    got, exp = [], []
    layer = [(i,) for i in range(m)]
    for size in range(1, 5):
        keep = [S for S in layer if rank([g1[i] for i in S]) == size]
        pos = {S: k for k, S in enumerate(keep)}; par = list(range(len(keep)))
        def find(x):
            while par[x] != x: par[x] = par[par[x]]; x = par[x]
            return x
        for k, S in enumerate(keep):
            for gmap in act:
                im = tuple(sorted(gmap[i] for i in S)); a, b = find(k), find(pos[im])
                if a != b: par[max(a, b)] = min(a, b)
        orbits = len({find(k) for k in range(len(keep))})
        exp.append([size, len(keep), orbits])
        if size < 4:
            layer = [S + (y,) for S in keep for y in range(S[-1] + 1, m) if all(okp[x][y] and okp[y][x] for x in S)]
    got = [[ci(r, 0), ci(r, 1), ci(r, 2)] for r in rows("e8-supports-95", 7361)]
    check("T7361", "Vinberg supports and W_0-orbits for |S| <= 4 (own enumeration, numpy rank, union-find)", got, exp)


NOT_RECHECKED = {
    "groupoid-95 / wedderburn-95 exact transports and matrix units": "need the 81 native fibres over the multiquadratic field; rechecked as invariants (type identities, own Rule 128 solver, totals)",
    "nullcone-95 1-PS weights per star": "need the star Pluecker data; rechecked as counts and the A3 1-PS norm",
    "fluct-95 Omega^1_D operator span": "the CC comparator operators are not re-implemented; the SM arithmetic (anomalies, doublet counting) is",
    "joint-95 per-branch analysis": "the 5464-branch census is not re-run; its accounting identities are rechecked",
    "orientation-95 Clifford relations": "Cl(10) on Lambda C^5 is not re-implemented",
}


def main():
    for f in (block_b, block_c, block_d, block_e, block_f, block_g, block_h):
        f()
    ok = sum(1 for r in RES if r["ok"])
    out = {"session": 95, "checks": RES, "passed": ok, "total": len(RES), "not_rechecked": NOT_RECHECKED}
    (EV / "TASK7211_PLUS_CHECK_INDEPENDENT.json").write_text(json.dumps(out, indent=1, ensure_ascii=False) + "\n")
    for r in RES:
        if not r["ok"]: print("MISMATCH", r)
    print(f"{ok}/{len(RES)} independent checks pass")
    sys.exit(0 if ok == len(RES) else 1)


if __name__ == "__main__":
    main()
