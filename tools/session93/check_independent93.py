#!/usr/bin/env python3
"""Session 93 independent checker (T6903, T6923, T6944, T6968, T6988, T7013, T7034). Recomputes Session 93 numbers along code paths that share nothing with the Java
operations (Python fractions / integers, sympy, numpy, own enumerations of the frozen TS89 / TS92 box sets, own representation code) and compares them with the Java rows in
docs/audit/evidence/session93/TASK6871_PLUS_OPS_ROWS.json. Writes TASK6871_PLUS_CHECK_INDEPENDENT.json; exit 1 on any mismatch.
Checks that are not independently recomputable here are listed under "not_rechecked" with the reason."""
import json, sys
from fractions import Fraction as F
from itertools import combinations, combinations_with_replacement, permutations
from math import comb, prod
from pathlib import Path
import numpy as np
import sympy as sp

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session93"
DATA = json.loads((EV / "TASK6871_PLUS_OPS_ROWS.json").read_text())
OPS = DATA["ops"]
PRD = json.loads((EV / "preregistration/PR-DATA93.json").read_text())


def rows(op, tag):
    return [r[1:] for r in OPS[op][""]["rows"] if r[0] == str(tag)]


def I(x):
    return int(F(x))


def col(op, tag, c, pick=lambda r: True):
    """column c (1-based after the tag) of the rows of tag satisfying pick, as ints (missing trailing zeros = 0)."""
    out = []
    for r in rows(op, tag):
        if pick(r):
            out.append(I(r[c - 1]) if c - 1 < len(r) else 0)
    return out


CHECKS = []


def check(name, got, want, area):
    CHECKS.append({"check": name, "area": area, "independent": got, "java": want, "pass": got == want})


# ------------------------------------------------------------------ frozen box sets
GRID = PRD["S92_data"]["TS89"]["grid"]
BOX = {d: [list(c) for c in combinations_with_replacement(GRID if d <= 4 else range(1, 8), d)] for d in range(3, 7)}
check("D0 frozen box sets TS89 (d3, d4) and TS92 (d5, d6)", [len(BOX[d]) for d in range(3, 7)], [84, 210, 462, 924], "D")


def S(l):
    return sum(F(1, x) for x in l)


def rho(l, Fs, c):                 # direct rank-|F| ratio, own formula
    s = S(l)
    return s / (F(c) ** len(Fs) * (s - sum(F(1, l[f]) for f in Fs)))


def drop(l, idx):
    return [x for i, x in enumerate(l) if i not in idx]


# ------------------------------------------------------------------ Block B: telescoping, admissible realisations
tel_want = {(I(r[0]), I(r[1])): [I(r[2]), I(r[3])] for r in rows("telescoping-93", 6893)}
adm_want = {(I(r[0]), I(r[1])): [I(r[2]), I(r[4])] for r in rows("telescoping-93", 6894)}
tel_got, adm_got = {}, {}
for d in range(3, 7):
    for c in (1, 2):
        n = ok = 0
        nd = adm = 0
        for l in BOX[d]:
            for r in range(1, d):
                for Fs in combinations(range(d), r):
                    direct = rho(l, Fs, c)
                    orders = list(permutations(Fs)) if r <= 3 else [Fs, tuple(reversed(Fs))]
                    any_adm = False
                    for o in orders:
                        n += 1
                        p, chi, good, left = F(1), F(1), True, list(range(d))
                        for f in o:
                            if chi < 1:
                                good = False
                            cur = [l[i] for i in left]
                            st = rho(cur, [left.index(f)], c)
                            p *= st
                            chi *= st
                            left.remove(f)
                        ok += p == direct
                        any_adm |= good
                    if r >= 2:
                        nd += 1
                        adm += any_adm
        tel_got[(d, c)] = [n, ok]
        adm_got[(d, c)] = [nd, adm]
check("B1 telescoping: direct ratio = product of stage ratios in every order (d = 3..6, c = 1, 2)", {str(k): v for k, v in tel_got.items()}, {str(k): v for k, v in tel_want.items()}, "B")
check("B2 admissible realisations (intermediate chi >= 1 before each further stage), direct records r >= 2", {str(k): v for k, v in adm_got.items()}, {str(k): v for k, v in adm_want.items()}, "B")
check("B3 unit 4-cube direct rank-2 ratio (c = 1) = 2", str(rho([1, 1, 1, 1], [0, 1], 1)), rows("telescoping-93", 26893)[0][0], "B")
check("B4 premise-independence box counts d5 / d6 (TS92)", [len(BOX[5]), len(BOX[6])], [col("rank-premises-93", 6889, 3)[0], col("rank-premises-93", 6889, 3)[2]], "B")
check("B5 d = 4 endpoint cap: TS89 d4 boxes", len(BOX[4]), col("rank-premises-93", 6892, 2)[0], "B")
k4 = [[n, p, p * (n - p) * (n - 2 * p) * n] for n in range(2, 7) for p in range(1, n)]
k4g = []
for n, p, _ in k4:              # axial traceless diagonal: p entries (n - p), n - p entries -p
    A = np.diag([n - p] * p + [-p] * (n - p))
    k4g.append([n, p, int(round(np.trace(A @ A @ A)))])
check("B6 K4 axial branch tr A^3 = p(n-p)(n-2p)n (n = 2..6)", k4g, [[I(r[0]), I(r[1]), I(r[2])] for r in rows("rank-routes-93", 6899)], "B")

# ------------------------------------------------------------------ Block D: capacity
def area(l):
    V = prod(l)
    return 2 * sum(F(V, x) for x in l) if len(l) > 1 else F(2)


kk = []
for c in (1, 2):
    n = ok = 0
    for d in range(3, 7):
        for l in BOX[d]:
            for r in range(1, d):
                for Fs in combinations(range(d), r):
                    n += 1
                    ok += area(l) / (area(drop(l, Fs)) * F(c) ** r * prod(l[f] for f in Fs)) == rho(l, Fs, c)
    kk.append([c, ok, n])
check("D1 KK area ratio at G_(D-r) = G_D/(c^r prod l) equals S/(c^r(S - sum x))", kk, [[I(x) for x in r[:3]] for r in rows("capacity-triad-93", 6931)], "D")
ball = []
for c in (1, 2):
    for n in range(2, 7):
        om = lambda m: sp.pi ** sp.Rational(m, 2) / sp.gamma(sp.Rational(m, 2) + 1)
        v = sp.nsimplify(sp.simplify(n * om(n) / (2 * c * (n - 1) * om(n - 1))))
        e = 1 if (v / sp.pi).is_rational else (-1 if (v * sp.pi).is_rational else 0)
        q = sp.Rational(v / sp.pi ** e)
        sign = int(sp.sign(sp.N(v, 50) - 1)) if abs(sp.N(v, 50) - 1) > 1e-40 else 0
        ball.append([c, n, int(q.p), int(q.q), e, sign])
check("D2 ball rho_n = n omega_n / (2 c (n-1) omega_(n-1)) as q pi^e and sign(rho - 1)", ball, [[I(x) for x in (r + ["0"] * 6)[:6]] for r in rows("capacity-triad-93", 6932)], "D")
sub = [[c, d, len(BOX[d]), sum(rho(l, [l.index(min(l))], c) < 1 for l in BOX[d])] for c in (1, 2) for d in range(3, 7)]
check("D3 subthreshold first stages (least extent)", sub, [[I(x) for x in (r + ["0"] * 4)[:4]] for r in rows("capacity-triad-93", 16932)], "D")
pd = []
for c in (1, 2):
    for d in (4, 5):
        n = irr = crit = 0
        for l in BOX[d]:
            for a, b in combinations(range(d), 2):
                n += 1
                irr += not (rho(l, [a], c) >= 1 or rho(l, [b], c) >= 1)
                crit += c == 2 and 2 * F(1, l[a]) < S(l) and 2 * F(1, l[b]) < S(l)
        pd.append([c, d, n, irr, crit])
check("D4 Path D irreducible pairs = criterion 2 x_a < S and 2 x_b < S (c = 2)", pd, [[I(x) for x in [r[0], r[1]] + (r[3:] + ["0"] * 3)[:3]] for r in rows("capacity-triad-93", 6933)], "D")
def isop(x, y):
    return F((x + y) ** 2, x * y)
n3 = e3 = p3 = m3 = 0
for l in BOX[3]:
    a, b, c = sorted(l)
    n3 += 1
    lab = list(l)
    U = [F(lab[i] ** 2, 12) for i in range(3)]
    ip = [isop(*[lab[j] for j in range(3) if j != i]) for i in range(3)]
    eq = {i for i in range(3) if U[i] == min(U)} == {i for i in range(3) if ip[i] == min(ip)}
    pr = b * b > a * c or a == b == c
    e3 += eq; p3 += pr; m3 += eq == pr
check("D5 OP19 d = 3, r = 1 theorem: equal iff b^2 > ac or a = b = c", [n3, e3, p3, m3], [I(x) for x in rows("op19-93", 16940)[0][:4]], "D")
t6 = rows("tensor-93", 6936)
check("D6 signed tensor controls: [[3/2,-1/2],[-1/2,3/2]] PD; diag(1, -2) not PSD (own eigenvalues)",
      [int(min(np.linalg.eigvalsh(np.array([[1.5, -0.5], [-0.5, 1.5]]))) > 0), int(min(np.linalg.eigvalsh(np.diag([1., -2.]))) >= 0)], [I(t6[0][4]), I(t6[1][4])], "D")

# ------------------------------------------------------------------ Block F: Hom no-go (own representation code)
def gens_so(n):
    g = []
    for i, j in combinations(range(n), 2):
        X = np.zeros((n, n)); X[i, j] = 1; X[j, i] = -1; g.append(X)
    return g


def gens_gl(n):
    g = []
    for i in range(n):
        for j in range(n):
            X = np.zeros((n, n)); X[i, j] = 1; g.append(X)
    return g


def basis2(n, kind):   # kind 'S' or 'L': list of (i, j)
    return [(i, j) for i in range(n) for j in range(i, n)] if kind == "S" else list(combinations(range(n), 2))


def ind2(X, kind):     # induced action of X on Sym^2 / Lambda^2 in the basis e_i e_j (sym) / e_i ^ e_j
    n = X.shape[0]; B = basis2(n, kind); pos = {b: k for k, b in enumerate(B)}
    M = np.zeros((len(B), len(B)))
    for k, (i, j) in enumerate(B):
        for a in range(n):     # X e_i = sum_a X[a, i] e_a
            for (p, q, coef) in ((a, j, X[a, i]), (i, a, X[a, j])):
                if coef == 0 or (kind == "L" and p == q):
                    continue
                s = 1
                if p > q:
                    p, q = q, p; s = -1 if kind == "L" else 1
                M[pos[(p, q)], k] += s * coef
    return M


def hom_dim(src_gens, tgt_gens):
    """dim of maps T: V -> W with T a = 0-commuting for the direct-sum Lie algebra (g1 acting on V only, g2 on W only)."""
    dv, dw = src_gens[0].shape[0], tgt_gens[0].shape[0]
    eqs = [np.kron(np.eye(dw), A.T) for A in src_gens] + [np.kron(B, np.eye(dv)) for B in tgt_gens]   # vec(T) row-major: T A = 0 and B T = 0
    Mx = np.vstack(eqs)
    return dv * dw - np.linalg.matrix_rank(Mx, tol=1e-9)


def endrep(B):         # gl5 on End C^5: [B, .]
    n = B.shape[0]
    return np.kron(B, np.eye(n)) - np.kron(np.eye(n), B.T)


hom = []
for n in (2, 3, 4):
    so = gens_so(n); gl = gens_gl(5)
    lin = hom_dim(so, gl)
    l2 = hom_dim([ind2(X, "L") for X in so], [ind2(X, "L") for X in gl])
    s2 = hom_dim([ind2(X, "S") for X in so], [ind2(X, "S") for X in gl])
    se = hom_dim([ind2(X, "S") for X in so], [endrep(X) for X in gl])
    hom.append([n, lin, l2, s2, se])
jl = {I(r[0]): (I(r[1]) if len(r) > 1 else 0) for r in rows("carrier-93", 6977)}
jb = {}
for r in rows("carrier-93", 6978):
    jb[(I(r[0]), I(r[1]))] = I(r[2]) if len(r) > 2 else 0
check("F1 Hom_(so(n) + gl(5)) dims: linear, Lambda^2 -> Lambda^2, Sym^2 -> Sym^2, Sym^2 -> End (n = 2..4)", hom,
      [[n, jl[n], jb[(n, 1)], jb[(n, 2)], jb[(n, 3)]] for n in (2, 3, 4)], "F")

# ------------------------------------------------------------------ Block G: sectors, Yukawa, anomalies, algebra, Weyl dims, E8, KO
SU3 = {0: (1, 1), 1: (3, 3), 2: (-3, 3), 3: (1, 1)}       # number of colour indices -> (signed label, dim)
SU2 = {0: 1, 1: 2, 2: 1}
sect = {}
for k in range(0, 6, 2):
    for s in combinations(range(5), k):
        kc = sum(1 for i in s if i < 3); kw = k - kc
        Y = F(-kc, 3) + F(kw, 2)
        key = (SU3[kc][0], SU2[kw], Y)
        sect[key] = sect.get(key, 0) + 1
jsect = sorted([(I(r[1]), I(r[2]), F(I(r[3]), I(r[4]))) , I(r[5])] for r in rows("spectral-93", 6999))
check("G1 Lambda^even C^5 sectors (colour, SU2 dim, Y) and dimensions", sorted([[k, v] for k, v in sect.items()]), jsect, "G")
check("G2 H_F dimension = 2 dim W", 2 * sum(sect.values()), I(rows("spectral-93", 16999)[0][1]), "G")
secl = sorted(sect.items())
check("G3 A_F dim = sum dim^2 over pairwise distinct sectors; components", [sum(v * v for k, v in secl), len(secl), len(set(k for k, _ in secl))], [I(x) for x in rows("spectral-93", 7001)[0][:3]], "G")
jsecs = [(I(r[1]), I(r[2]), F(I(r[3]), I(r[4]))) for r in rows("spectral-93", 6999)]
dbl = []
pairs = 0
for i in range(6):
    for j in range(i, 6):
        pairs += 1
        (ci, wi, yi), (cj, wj, yj) = jsecs[i], jsecs[j]
        singlet = (ci == 1 and cj == 1) or ci * cj == -9
        if singlet and ((wi == 2) != (wj == 2)) and abs(yi + yj) == F(1, 2):
            dbl.append([i, j, 1 if yi + yj > 0 else -1])
check("G4 Yukawa: sector pairs and doublet couplings", [pairs, len(dbl), dbl], [I(rows("spectral-93", 7005)[0][0]), I(rows("spectral-93", 7005)[0][1]), [[I(x) for x in (r + ["0"] * 3)[:3]] for r in rows("spectral-93", 17005)]], "G")
an = [sum(v * Y ** 3 for (c, w, Y), v in secl), sum(v * Y for (c, w, Y), v in secl),
      sum(F(1, 2) * w * Y for (c, w, Y), v in secl if abs(c) == 3), sum(F(1, 2) * abs(c) * Y for (c, w, Y), v in secl if w == 2)]
check("G5 per-generation anomalies Y^3, grav-Y, SU3^2 Y, SU2^2 Y", [str(x) for x in an], [str(F(I(r[1]) if len(r) > 1 else 0, I(r[2]) if len(r) > 2 else 1)) for r in rows("family-93", 7011)], "G")
def weyl_rect(k, n=5):     # Schur functor S_(k,k) C^n by hook-content
    lam = [k, k]
    num = den = 1
    for i, row in enumerate(lam):
        for j in range(row):
            num *= n + j - i
            arm = row - j - 1; leg = sum(1 for r2 in lam[i + 1:] if r2 > j)
            den *= arm + leg + 1
    return num // den
check("G6 chi(Gr(2,5), O(k)) = dim S_(k,k) C^5 (hook-content), k = 0..3", [weyl_rect(k) for k in range(4)], [I(r[1]) for r in rows("family-93", 7009)], "G")
deg = [2, 8, 12, 14, 18, 20, 24, 30]
d5 = [d for d in deg if d % 5 == 0]
check("H1 E8 degrees divisible by 5 and their product", [len(deg), len(d5), prod(d5)], [I(x) for x in rows("strat-93", 7017)[0][:3]], "H")
check("H2 E8 = sl5 + sl5 + 4 x (5 x 10): 48 + 4 x 50 = 248", [2 * 24, 5 * comb(5, 2), 48 + 4 * 50], [I(x) for x in rows("strat-93", 7020)[0][:3]], "H")
KO = {0: (1, 1, 1), 2: (-1, 1, -1), 4: (-1, 1, 1), 6: (1, 1, -1)}
check("G7 KO-dimension from (J^2 = +1, JD = DJ, J Gamma = -Gamma J)", [n for n, s in KO.items() if s == (1, 1, -1)], [I(rows("spectral-93", 7000)[0][2])], "G")

# ------------------------------------------------------------------ Block H: gate truth table, layers, diagram, stars
V = {int(v["task"][1:]): v for v in DATA["verdicts"]}
code = lambda c: 0 if c == 0 else 1 if c == 1 else 2
WEAK = {0, 5, 6, 7}
def worst(src):
    return max(code(V[s]["class"]) if s in V else 2 for s in src)
def capped(src):
    w = worst(src)
    return 1 if w == 0 and all(s in V and V[s]["provenance"] in WEAK for s in src) else w
def label(cs):
    w = max(cs)
    return 3 if w == 3 else w
LS = [lay["sources"] for lay in DATA["layers"]]
strict = [capped(s) for s in LS]
check("H3 STRICT layer codes recomputed from verdict classes and Rule 47", strict, [lay["strict"] for lay in DATA["layers"]], "H")
LBL = ["SM_STRUCT_DERIVED_OVER[I93]", "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "SM_STRUCT_OBSTRUCTED"]
check("H4 STRICT label from the truth table", LBL[label(strict)], DATA["label_strict"], "H")
tt = [([0] * 9, 0), ([0, 1] + [0] * 7, 1), ([0, 0, 0, 2] + [0] * 5, 2), ([0] * 8 + [3], 3), ([1] * 9, 1), ([2, 1, 1, 2, 2, 2, 2, 2, 2], 2), ([1] * 8 + [2], 2)]
check("H5 gate v28 synthetic truth table (7 cases)", [label(c) for c, _ in tt], [I(r[2]) for r in rows("gate-93", 7027)], "H")
ARROW_SRC = [[6905], [6905, 6925], [6925, 6937], [6937, 6922], [6922, 6897], [6970], [6970, 6979], [6979, 6986], [6986, 6998], [6998, 7006], [7006, 7012]]
check("H6 diagram arrow classes = worst class over source verdicts", [worst(s) for s in ARROW_SRC], [a["code"] for a in DATA["arrows"]], "H")
check("H7 star verdicts in OPS_ROWS (Java part)", sum(1 for v in DATA["verdicts"] if v["star"]), 122, "H")
check("H8 no UNRESOLVED labels", sum(1 for v in DATA["verdicts"] if v["label"].startswith("UNRESOLVED")), 0, "H")

NOT = [{"area": "C", "what": "collar derivative / overlap / curved-error rows (6907-6920)", "reason": "rational-geometry sample sets are defined inside the Java operation; covered by the focused test and Lean affine-pushforward certificate"},
       {"area": "E", "what": "A3 star catalogue (84 stars, 13 one-line / 71 multi-line), Hilbert-Mumford excess, closed-orbit and gluing rows", "reason": "star data and SL5 weights are generated by the Session 77-83 Java fixtures; no independent star enumerator in Python"},
       {"area": "F", "what": "OG+(5,10) carrier and orientation holonomy rows (6971-6986)", "reason": "complex isotropic-subspace fixtures live in Java (Session 86 cover); only the Hom no-go is recomputed"},
       {"area": "G", "what": "bundle transport / holonomy (6991-6997) and D_F / fluctuation ranks (7002-7003)", "reason": "same Java fixtures; D_F = 0 cross-checked against S74"}]
out = {"session": 93, "checks": CHECKS, "n": len(CHECKS), "passed": sum(c["pass"] for c in CHECKS), "not_rechecked": NOT}
(EV / "TASK6871_PLUS_CHECK_INDEPENDENT.json").write_text(json.dumps(out, indent=1, default=str) + "\n")
for c in CHECKS:
    print(("PASS " if c["pass"] else "FAIL ") + c["check"] + ("" if c["pass"] else f"  got={c['independent']} java={c['java']}"))
print(f"{out['passed']}/{out['n']} independent checks pass")
sys.exit(0 if out["passed"] == out["n"] else 1)
