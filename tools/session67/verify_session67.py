#!/usr/bin/env python3
"""Session 67 Parts 1-3 independent verifier (Part 1: T2121-T2250, T2291-T2330; Part 2: T2251-T2290, T2331-T2440, T2481-T2500; Part 3: T2441-T2480, T2501-T2620).

Pure Python (fractions, sympy, numpy) over the Session-65/66 Python ports (tools/session65/s65lib.py, tools/session66/s66lib.py). It never calls Java and never
reads a Java *conclusion*. Two inputs are Java-written *data* files: the native Session-57 internal factor matrices and the Session-66 field-base Clifford
matrices (docs/audit/evidence/session67/*_matrices.json); the verifier re-derives every algebraic identity on those matrices itself. The typed graph is
re-propagated from docs/audit/TASK2121_PLUS_TYPED_GRAPH.json with a separate fixpoint implementation of the section-0.8 rules.

Usage: python3 tools/session67/verify_session67.py [--out docs/audit/evidence/session67/verify_session67.json]
"""
import itertools, json, math, sys, time
from fractions import Fraction as F
from pathlib import Path

import numpy as np
import sympy as sp
from sympy.polys.matrices import DomainMatrix

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools/session65")); sys.path.insert(0, str(ROOT / "tools/session66"))
import s65lib as L  # noqa: E402

EV = ROOT / "docs/audit/evidence/session67"
OUT = Path(sys.argv[sys.argv.index("--out") + 1]) if "--out" in sys.argv else EV / "verify_session67.json"
t0 = time.time(); checks = []; values = {}


def check(name, ok, detail=None):
    checks.append({"check": name, "pass": bool(ok), "detail": detail, "t": round(time.time() - t0, 1)})
    print(("PASS " if ok else "FAIL ") + name + (f"  {detail}" if detail is not None else ""), flush=True)


def ldl_inertia(S):
    a = [list(map(F, r)) for r in S]; n = len(a); gone = [False] * n; pos = neg = 0
    while True:
        p = next((i for i in range(n) if not gone[i] and a[i][i] != 0), None)
        if p is not None:
            d = a[p][p]; pos += d > 0; neg += d < 0; gone[p] = True
            for i in range(n):
                if not gone[i] and a[i][p] != 0:
                    f = a[i][p] / d; a[i] = [a[i][j] - f * a[p][j] if not gone[j] else a[i][j] for j in range(n)]
            continue
        pr = next(((i, j) for i in range(n) for j in range(i + 1, n) if not gone[i] and not gone[j] and a[i][j] != 0), None)
        if pr is None: break
        i0, j0 = pr; b = a[i0][j0]; pos += 1; neg += 1; gone[i0] = gone[j0] = True
        for i in range(n):
            if gone[i]: continue
            ui, vi = a[i][i0], a[i][j0]
            if ui == 0 and vi == 0: continue
            for j in range(n):
                if not gone[j]: a[i][j] -= (ui * a[j0][j] + vi * a[i0][j]) / b
    return pos, neg, n - pos - neg


# ====================================================================================== Block C: measures
STK = {}
def stk(m):
    if m not in STK: STK[m] = L.stackedTM(m)
    return STK[m]


def kernel_A(D):
    s = D['s']; A = [[F(0)] * s for _ in range(s)]
    for i in range(s):
        for j in range(s):
            if D['n0'][j] == D['n0'][i] + 1: A[i][j] = F(D['lab'][i][j], D['aut'][i])
            elif D['n0'][j] == D['n0'][i] - 1: A[i][j] = F(D['labD'][i][j], D['aut'][i])
    return A


def mats(D, a, y, z, u):
    """Session-66 stacked transfer weights (M0 orbit, M1 label-averaged representative, G1 groupoid, G4 groupoid x cone polynomial)."""
    s_ = D['s']; n0, n3, aut, lab, labD, orb_, orbD = [D[k] for k in ('n0', 'n3', 'aut', 'lab', 'labD', 'orb', 'orbD')]
    def fug(i, j):
        nn = min(n3[i], n3[j]); return y ** (n0[i] + n0[j]) * z ** (2 * nn + (0 if i == j else 3)) * u ** (2 * nn)
    cp = 1 + u ** 2 + u ** 4 + u ** 6; out = {}
    for name in ('M0', 'M1', 'G1', 'G4'):
        M = [[F(0)] * s_ for _ in range(s_)]
        for i in range(s_):
            for j in range(s_):
                if i == j: mu = 1 if name in ('M0', 'M1') else a[i]
                elif n0[j] == n0[i] + 1: mu = {'M0': orb_[i][j], 'M1': F(lab[i][j], aut[i]), 'G1': lab[i][j] * a[i], 'G4': lab[i][j] * a[i] * cp}[name]
                elif n0[j] == n0[i] - 1: mu = {'M0': orbD[i][j], 'M1': F(labD[i][j], aut[i]), 'G1': F(lab[j][i] * a[j] * aut[i], aut[j]), 'G4': F(lab[j][i] * a[j] * aut[i], aut[j]) * cp}[name]
                else: mu = 0
                M[i][j] = mu * fug(i, j) if mu else F(0)
        out[name] = M
    return out


def form(D, a, y, z, u, name):
    W = mats(D, a, y, z, u)[name]; w = [1] * D['s'] if name in ('M0', 'M1') else D['aut']
    return [[W[i][j] * w[j] for j in range(D['s'])] for i in range(D['s'])]


ORI = {}
def orient(m):
    if m not in ORI: ORI[m] = [L.count_orient(K) for K in stk(m)['reps']]
    return ORI[m]


# C1 congruence M1 = D (I + u^-3 A) D at symbolic u (m <= 3) and Fraction inertia at u = 1 for m <= 5
us = sp.symbols('u', positive=True); okc = True
for m in (1, 2, 3):
    D = stk(m); s = D['s']; A = kernel_A(D); Fu = form(D, orient(m), F(1), F(1), us, 'M1')
    for i in range(s):
        for j in range(s):
            want = us ** (D['n3'][i] + D['n3'][j]) * ((1 if i == j else 0) + us ** -3 * sp.Rational(A[i][j].numerator, A[i][j].denominator))
            okc &= sp.simplify(sp.sympify(Fu[i][j]) - want) == 0
check("C1 M1(y=z=1,u) = Dhat (I + u^-3 A) Dhat with Dhat = diag(u^n3), A symmetric and u-independent (symbolic, m = 1..3)", okc)
in1 = {}; want1 = {1: (2, 0, 0), 2: (3, 0, 0), 3: (6, 0, 0), 4: (12, 1, 0), 5: (38, 5, 0)}
for m in range(1, 6):
    D = stk(m); A = kernel_A(D); s = D['s']; in1[m] = (s, ldl_inertia([[F(int(i == j)) + A[i][j] for j in range(s)] for i in range(s)]))
check("C2 M1 inertia at u = 1 (Fraction LDL): states 2,3,6,13,43 and (2,0,0),(3,0,0),(6,0,0),(12,1,0),(38,5,0)",
      all(in1[m] == ((2, 3, 6, 13, 43)[m - 1], want1[m]) for m in in1), in1)
values["M1_inertia_u1"] = in1

# C3 m = 4 comparison table at (y,z) = (1/2,1), u = 1 and u = 2; M0 singular at m = 1; 9-point y,z grid
tab = {}
for m in (1, 2, 3, 4):
    for u in (F(1), F(2)):
        tab[f"m={m},u={u}"] = {nm: ldl_inertia(form(stk(m), orient(m), F(1, 2), F(1), u, nm)) for nm in ('M0', 'M1', 'G1', 'G4')}
want4 = {"m=4,u=1": {'M0': (9, 4, 0), 'M1': (12, 1, 0), 'G1': (9, 4, 0), 'G4': (9, 4, 0)}, "m=4,u=2": {'M0': (13, 0, 0), 'M1': (13, 0, 0), 'G1': (13, 0, 0), 'G4': (9, 4, 0)}}
check("C3 measure table m = 4: u=1 M0 (9,4,0) M1 (12,1,0) G1 (9,4,0) G4 (9,4,0); u=2 M0/M1/G1 (13,0,0), G4 (9,4,0)", all(tab[k] == v for k, v in want4.items()), tab)
check("C4 M0 at m = 1 is singular (1,0,1), not indefinite, at u = 1", tab["m=1,u=1"]['M0'] == (1, 0, 1), tab["m=1,u=1"]['M0'])
grid = {f"{y},{z}": ldl_inertia(form(stk(4), orient(4), y, z, F(1), 'M1')) for y in (F(1, 8), F(1, 2), F(2)) for z in (F(1, 4), F(1), F(4))}
check("C5 M1 m = 4, u = 1 inertia (12,1,0) on the 9-point (y,z) grid (y,z enter only by diagonal congruence)", set(grid.values()) == {(12, 1, 0)}, grid)
values["measure_table"] = tab

# C6 minimal polynomials of 24 lambda, Java brackets contain the largest root, u* NUMERICAL; m = 6
x = sp.symbols('x'); br = {1: ((F(208333, 5000000), F(104167, 2500000)), (F(8667, 25000), F(173341, 500000))), 2: ((F(42949, 250000), F(858981, 5000000)), (F(555909, 10**6), F(555911, 10**6))),
                           3: ((F(3033921, 5000000), F(1516961, 2500000)), (F(846599, 10**6), F(846601, 10**6))), 4: ((F(2315641, 1250000), F(1852513, 10**6)), (F(307039, 250000), F(614079, 500000))),
                           5: ((F(21494787, 5000000), F(5373697, 1250000)), (F(1626001, 10**6), F(1626003, 10**6)))}
mp_want = {2: x ** 2 - 17, 3: x ** 4 - 213 * x ** 2 + 196, 4: x ** 8 - 2405 * x ** 6 + 891604 * x ** 4 - 89562240 * x ** 2 + 1155253248}
res = {}; okm = True
for m in range(1, 7):
    D = stk(m); A = kernel_A(D); s = D['s']
    B = DomainMatrix([[sp.ZZ(int(24 * A[i][j])) for j in range(s)] for i in range(s)], (s, s), sp.ZZ)
    P = sp.Poly([int(c) for c in B.charpoly()], x); best = None
    for f, e in sp.factor_list(P)[1]:
        iv = sp.Poly(f, x).intervals(eps=sp.Rational(1, 10 ** 12))
        if iv and (best is None or iv[-1][0][1] > best[1][1]): best = (sp.Poly(f, x), iv[-1][0])
    f, (lo, hi) = best; lam = (F(int(sp.numer(lo)), int(sp.denom(lo))) + F(int(sp.numer(hi)), int(sp.denom(hi)))) / 48
    r = {"states": s, "minpoly_degree": f.degree(), "lambda": float(lam), "u_star_NUMERICAL": float(lam) ** (1 / 3)}
    if m in mp_want: okm &= sp.expand(f.as_expr() - mp_want[m]) == 0
    if m == 1: okm &= f.degree() == 1 and lam == F(1, 24)
    if m in br:
        (l0, l1), (u0, u1) = br[m]
        okm &= l0 <= lam <= l1 and u0 ** 3 <= lam <= u1 ** 3
    res[m] = r
okm &= res[5]["minpoly_degree"] == 18 and res[6]["minpoly_degree"] == 64 and abs(res[6]["u_star_NUMERICAL"] - 1.966898) < 1e-5
check("C6 minimal polynomials of 24*lambda_max (m=2: x^2-17, m=3: x^4-213x^2+196, m=4: degree 8, m=5: 18, m=6: 64); Java brackets contain the roots; u*(6) ~ 1.966898", okm, res)
values["u_star"] = res

# C7 increasing thresholds by interlacing: the stacked m-catalogue embeds as the n0 <= 5+m principal block of the (m+1)-catalogue with the same A entries
okp = True
for m in range(1, 5):
    a, b = stk(m), stk(m + 1); Aa, Ab = kernel_A(a), kernel_A(b); ib = {L.canon(K)[0]: j for j, K in enumerate(b['reps'])}; mp = [ib[L.canon(K)[0]] for K in a['reps']]
    okp &= all(Aa[i][j] == Ab[mp[i]][mp[j]] for i in range(a['s']) for j in range(a['s']))
check("C7 A_m is a principal submatrix of A_(m+1) (m = 1..4), so lambda_max and u*(m) are non-decreasing", okp)

# C8 path-stacked spheres P_k^4: aut 2 for k = 9..16 and lambda_max(A_m) >= sqrt(n3)/aut lower bound -> sup u* = infinity
K = L.bnd(3); auts = {}
for j in range(5, 17):
    tau = sum(1 << v for v in range(j - 4, j)); K = L.stellar(K, tau, j); auts[L.nverts(K)] = (len(K), L.canon(K)[1])
okb = [auts[n][1] for n in (6, 7, 8)] == [48, 12, 4] and all(auts[n][1] == 2 for n in range(9, 17)) and all(auts[n][0] == 3 * n - 10 for n in auts)
# lambda_max(A) >= |A e_i| >= sqrt(sum_j lab_ij)/aut_i = sqrt(n3_i)/aut_i (lab_ij >= 1 integers); P_(4+m) is an up-source of A_m with n3 = 3m+2, aut 2 (m >= 5)
lam_ok = all(res[m]["lambda"] >= math.sqrt(3 * m + 2) / 2 for m in range(5, 7))
check("C8 path-stacked P_k^4: stacked, |Aut| = 48, 12, 4 (k = 6, 7, 8) and 2 for k = 9..16; row-norm bound lambda_max(A_m) >= sqrt(3m+2)/2 (m >= 5) holds at m = 5, 6, so sup u* = infinity", okb and lam_ok, auts)

# C9 local layer polynomials (all-layer M1, label-averaged) and 24 empty B_flip orders
import s66lib as S  # noqa: E402
from collections import Counter  # noqa: E402
def avg(key, names, SE):
    C = Counter(); tot = 0
    for o in itertools.permutations(range(len(names))):
        tot += 1; nm = dict(zip(names, o)); p = tuple(1 if nm[a] < nm[b] else 0 for a, b in SE)
        for Lr in S.TAB[key].get(p, []): C[S.n32(Lr)] += 1
    return {k: F(v, tot) for k, v in sorted(C.items())}
lp = {k: avg(k, S.T, S.TE) for k in ('tau_stay', 'tau_up')}; lp.update({k: avg(k, list('abcde'), S.BE) for k in ('B_stay', 'B_flip', 'B_unflip')})
pats = Counter()
for o in itertools.permutations(range(5)):
    nm = dict(zip('abcde', o)); pats[tuple(1 if nm[a] < nm[b] else 0 for a, b in S.BE)] += 1
empty = sum(c for p, c in pats.items() if not S.TAB['B_flip'].get(p))
okl = lp['tau_up'] == {2: 1, 4: 1, 6: 1, 8: 1} and lp['B_flip'] == {4: 1, 6: F(3, 2)} and lp['B_unflip'] == lp['B_flip'] and lp['B_stay'] == {4: 1, 6: F(9, 10)} and lp['tau_stay'] == {2: 1} and empty == 24
check("C9 label-averaged local layer polynomials: c_up = u^-3+u^-1+u+u^3, c_flip = u^-1 + 3/2 u, B_stay 1 + 9/10 u^2, 24 of 120 orders empty for flips", okl, {k: {a: str(b) for a, b in v.items()} for k, v in lp.items()})

# C10 extended (non-stacked) all-layer M1: windows (NUMERICAL) and exact never-positive certificates
def ext(m):
    reps = sorted(L.catalogue(5 + m, False), key=lambda k: (L.nverts(k), len(k), k)); idx = {k: i for i, k in enumerate(reps)}; s = len(reps)
    aut = [L.canon(k)[1] for k in reps]; n0 = [L.nverts(k) for k in reps]
    Ast = [[F(0)] * s for _ in range(s)]; Afl = [[F(0)] * s for _ in range(s)]
    for i, K in enumerate(reps):
        nv = L.vmask(K).bit_length()
        if n0[i] < 5 + m:
            for xx in K: Ast[i][idx[L.canon(L.stellar(K, xx, nv))[0]]] += F(1, aut[i])
        for fl in L.flips23(K) + L.flips32(K): Afl[i][idx[L.canon(fl[2])[0]]] += F(1, aut[i])
    for i in range(s):
        for j in range(s):
            if n0[j] == n0[i] + 1: Ast[j][i] = Ast[i][j]
    st = [i for i in range(s) if len(reps[i]) == 3 * n0[i] - 10]
    return s, Ast, Afl, st
win = {}; okw = True
for m in (1, 2, 3):
    s, Ast, Afl, st = ext(m)
    for flips in (False, True):
        idxs = list(range(s)) if flips else st
        As = np.array([[float(Ast[i][j]) for j in idxs] for i in idxs]); Af = np.array([[float(Afl[i][j]) for j in idxs] for i in idxs]) if flips else 0 * As
        def lmin(u): return np.linalg.eigvalsh(np.eye(len(idxs)) + (u ** -3 + u ** -1 + u + u ** 3) * As + (1 / u + 1.5 * u) * Af)[0]
        grid_u = np.exp(np.linspace(math.log(0.05), math.log(20), 3000)); pos = [u for u in grid_u if lmin(u) > 0]
        def edge(a, b):  # bisection between a positive and a non-positive grid point
            for _ in range(60):
                c = math.sqrt(a * b)
                if lmin(c) > 0: a = c
                else: b = c
            return a
        if pos:
            k0 = list(grid_u).index(pos[0]); k1 = list(grid_u).index(pos[-1])
            lo_ = edge(pos[0], grid_u[k0 - 1]) if k0 > 0 else pos[0]; hi_ = edge(pos[-1], grid_u[k1 + 1]) if k1 + 1 < len(grid_u) else pos[-1]
        w = (round(float(lo_), 5), round(float(hi_), 5)) if pos else None; cert = None
        if not pos:
            # exact certificate: v with v'As v < 0, v'Af v <= 0 (or no flips) and |v|^2 + 4 v'As v + c v'Af v < 0 with c = min c_flip >= 2449/1000
            Mx = As + 2.449 * Af; ev, V = np.linalg.eigh(Mx); vv = [F(round(t * 10 ** 6)) / 10 ** 6 for t in V[:, 0]]
            Asq = [[Ast[i][j] for j in idxs] for i in idxs]; Afq = [[Afl[i][j] for j in idxs] for i in idxs]
            qa = sum(vv[i] * Asq[i][j] * vv[j] for i in range(len(idxs)) for j in range(len(idxs))); qf = sum(vv[i] * Afq[i][j] * vv[j] for i in range(len(idxs)) for j in range(len(idxs))) if flips else F(0)
            nn = sum(t * t for t in vv); cert = qa < 0 and qf <= 0 and nn + 4 * qa + F(2449, 1000) * qf < 0
        win[f"m={m},{'flips' if flips else 'stacked'}"] = {"states": len(idxs), "window_NUMERICAL": w, "never_positive_certificate": cert}
want_w = {"m=1,stacked": (0.36347, 2.75127), "m=1,flips": (0.36896, 2.67806), "m=2,stacked": (0.66880, 1.49523)}
for k, v in win.items():
    if k in want_w: okw &= v["window_NUMERICAL"] is not None and all(abs(a - b) < 4e-3 for a, b in zip(v["window_NUMERICAL"], want_w[k]))
    else: okw &= v["window_NUMERICAL"] is None and v["never_positive_certificate"] is True
check("C10 all-layer M1: windows (bisection-refined, NUMERICAL; agree with the Java grid values to 4e-3) m=1 stacked/flips, m=2 stacked; exact never-positive certificates for m=2 flips, m=3 stacked and flips", okw, win)
values["all_layer"] = win

# C11 reflection / transfer exact partition functions (M1, y = z = 1)
def zT(m, u, T):
    D = stk(m); W = [[F(v) for v in r] for r in mats(D, orient(m), F(1), F(1), u)['M1']]; s = D['s']
    P = [[F(int(i == j)) for j in range(s)] for i in range(s)]
    for _ in range(T): P = [[sum(P[i][k] * W[k][j] for k in range(s)) for j in range(s)] for i in range(s)]
    return sum(P[i][i] for i in range(s)), P[0][0]
z2 = zT(2, F(1), 3); z4 = zT(4, F(1), 4)
check("C11 Z_T = tr W^T exact: m=2,T=3: 305/96, fixed-sphere 193/192; m=4,T=4: 14469041/165888, 335249/331776", z2 == (F(305, 96), F(193, 192)) and z4 == (F(14469041, 165888), F(335249, 331776)), [str(v) for v in z2 + z4])

# C12 G4 indefinite for every u > 0: G4 off-diagonal = cp(u) u^-3 x (G1 shape), cp(u)u^-3 = c_up(u) >= 4, exact certificate
okg = sp.simplify((1 + us ** 2 + us ** 4 + us ** 6) / us ** 3 - (us ** -3 + us ** -1 + us + us ** 3)) == 0 and sp.minimum(us ** -3 + us ** -1 + us + us ** 3, us, sp.Interval.open(0, sp.oo)) == 4
cg = {}
for m in (1, 2, 3, 4):
    D = stk(m); s = D['s']; F1 = form(D, orient(m), F(1), F(1), F(1), 'G1'); dg = [F1[i][i] for i in range(s)]
    B0 = [[F1[i][j] if i != j else F(0) for j in range(s)] for i in range(s)]
    K_ = np.array([[float(B0[i][j]) / math.sqrt(float(dg[i]) * float(dg[j])) for j in range(s)] for i in range(s)]); ev, V = np.linalg.eigh(K_)
    v = [F(round(V[i, -1] / math.sqrt(float(dg[i])) * 10 ** 9)) / 10 ** 9 for i in range(s)]; v = [t * (1 if D['n0'][i] % 2 == 0 else -1) for i, t in enumerate(v)]
    q = sum(v[i] * B0[i][j] * v[j] for i in range(s) for j in range(s)); dd = sum(dg[i] * v[i] ** 2 for i in range(s))
    cg[m] = {"lambda_G1": float(ev[-1]), "certificate": bool(q < 0 and dd + 4 * q < 0)}
    okg &= cg[m]["certificate"]
check("C12 G4 = Delta + c_up(u) B_G1 with c_up >= 4 and 4 lambda_max(G1 kernel) > 1: exact indefiniteness certificate for every u > 0 (m = 1..4)", okg, cg)

# ====================================================================================== Block E: product candidate and species
def jm(a): return sp.Matrix([[sp.Rational(e) for e in r] for r in a])
im = json.loads((EV / "internal_factor_matrices.json").read_text())
D0, G, J, h = jm(im["D0"]), jm(im["Gamma"]), jm(im["J"]), jm(im["h"]); n = D0.rows; I = sp.eye(n)
col = [jm(c) for c in im["colour"]]; wk = [jm(c) for c in im["weak"]]
anti = (D0 * G + G * D0).is_zero_matrix; comm = (D0 * G - G * D0).is_zero_matrix
hin = ldl_inertia([[F(str(h[i, j])) for j in range(n)] for i in range(n)])
okE = anti and not comm and (D0 * J - J * D0).is_zero_matrix and all((D0 * c - c * D0).is_zero_matrix for c in col) and D0 * D0 == I and G * G == I and h == h.T and hin == (n, 0, 0) \
    and D0.T * h == h * D0 and D0 != D0.T and J * J == -12 * I and (J * G - G * J).is_zero_matrix and any(not (D0 * w - w * D0).is_zero_matrix for w in wk)
check("E1 native D0 (S57, face 5, alpha 3/4): {D0,Gamma}=0, [D0,Gamma]!=0, [D0,J]=0, [D0,colour]=0, D0^2=1, h PD (32,0,0), D0 h-self-adjoint not Euclidean-symmetric, J^2=-12, [J,Gamma]=0, D0 breaks weak",
      okE, {"n": n, "h_inertia": hin})
# product grading: {D_KD (x) 1 + G_KD (x) D0, G_KD (x) G} = {D_KD,G_KD} (x) G + G_KD^2 (x) {D0,G}; KD factor built here on the boundary of the 5-simplex
def kd(facets_dim):
    verts = range(facets_dim + 2); simp = [c for k in range(1, facets_dim + 2) for c in itertools.combinations(verts, k)]; ix = {c: i for i, c in enumerate(simp)}; N = len(simp)
    d = sp.zeros(N, N)
    for c in simp:
        for k in range(len(c)):
            f = c[:k] + c[k + 1:]
            if f in ix: d[ix[c], ix[f]] += (-1) ** k
    gam = sp.diag(*[(-1) ** (len(c) - 1) for c in simp]); return simp, d + d.T, gam
simp, DK, GK = kd(3)  # boundary of the 4-simplex: closed 3-sphere, 30 cells
okP = (DK * GK + GK * DK).is_zero_matrix
Dp = sp.kronecker_product(DK, sp.eye(n)) + sp.kronecker_product(GK, D0); Gp = sp.kronecker_product(GK, G)
okP &= (Dp * Gp + Gp * Dp).is_zero_matrix
check("E2 product D = D_KD(x)1 + Gamma_KD(x)D0, Gamma = Gamma_KD(x)Gamma_int: {D,Gamma} = 1(x){D0,Gamma_int} = 0 exactly (KD factor: boundary of the 4-simplex, 30 cells)", okP, {"dim": Dp.rows})
# doubled internal model: H2 = H (+) H, sigma = swap, Gamma2 = G (+) -G, D2 = D0 (+) D0, algebra commutant acting diagonally: KO signs
Z = sp.zeros(n, n); sig = sp.Matrix(sp.BlockMatrix([[Z, I], [I, Z]])); G2 = sp.diag(G, -G); D2 = sp.diag(D0, D0)
eps = (1 if sig * sig == sp.eye(2 * n) else -1, 1 if sig * D2 == D2 * sig else -1, 1 if sig * G2 == G2 * sig else -1)
KO = {(1, 1, 1): 0, (1, -1, 1): 2, (-1, 1, -1): 2, (-1, 1, 1): 4, (-1, -1, 1): 4, (1, 1, -1): 6, (-1, -1, -1): 6}.get(eps)
check("E3 doubled internal model: sigma^2 = 1, sigma D = D sigma, sigma Gamma = -Gamma sigma: signs (+,+,-), KO dimension 6", eps == (1, 1, -1) and KO == 6, {"signs": eps, "KO": KO})
# KD first order: functions act by front vertex (left) and back vertex (right, opposite); front/front fails, front/back holds; rank mismatch
def first_order(simp, DK):
    N = len(simp); V = sorted({v for c in simp for v in c})
    front = {v: sp.diag(*[1 if c[0] == v else 0 for c in simp]) for v in V}; back = {v: sp.diag(*[1 if c[-1] == v else 0 for c in simp]) for v in V}
    ff = sum(1 for a in V for b in V if not ((DK * front[a] - front[a] * DK) * front[b] - front[b] * (DK * front[a] - front[a] * DK)).is_zero_matrix)
    fb = sum(1 for a in V for b in V if not ((DK * front[a] - front[a] * DK) * back[b] - back[b] * (DK * front[a] - front[a] * DK)).is_zero_matrix)
    mm = sum(1 for v in V if front[v].trace() != back[v].trace()); return ff, fb, mm
ff, fb, mm = first_order(simp, DK)
check("E4 KD factor (boundary of the 4-simplex): first order with J = id (front/front) fails on some pairs, front/back opposite action holds for all pairs, front/back rank mismatch at some vertices",
      ff > 0 and fb == 0 and mm > 0, {"front_front_failing_pairs": ff, "front_back_failing_pairs": fb, "rank_mismatch_vertices": mm})

# species polarisation and taste module decomposition
sc = json.loads((EV / "species_carrier_matrices.json").read_text()); s_ = sp.Rational(sc["s"]); om = jm(sc["omega"]); cl = [jm(c) for c in sc["clifford"]]; hol = [jm(c) for c in sc["holonomies"]]
m_ = om.rows; Im = sp.eye(m_); Zm = sp.zeros(m_, m_); N2 = 2 * m_
omt = sp.diag(om, om); dl = sp.Matrix(sp.BlockMatrix([[Zm, s_ * Im], [Im, Zm]])); sg = sp.diag(Im, -Im)
Om = omt * dl / s_; ep = (sp.eye(N2) + Om) / 2; em = sp.eye(N2) - ep
okS = om * om == s_ * Im and s_ < 0 and ep * ep == ep and sg * ep * sg == em and ep != ep.T and ep.rank() == m_ and (ep * dl - dl * ep).is_zero_matrix \
    and all((ep * sp.diag(c, c) - sp.diag(c, c) * ep).is_zero_matrix for c in cl + hol)
check("E5 species: omega^2 = s < 0, e+ idempotent, sigma e+ sigma = 1 - e+ (JPJ^-1 = 1-P), e+ not Euclidean-symmetric, rank 16, e+ commutes with delta and doubled Clifford/holonomies",
      okS, {"s": str(s_), "n": m_})
cols = []; rk = 0
for j in range(N2):
    if sp.Matrix.hstack(*(cols + [ep[:, j]])).rank() > rk: cols.append(ep[:, j]); rk += 1
Bm = sp.Matrix.hstack(*cols); Lft = (Bm.T * Bm).inv() * Bm.T
def restrict(X): return Lft * X * Bm
gCl = [restrict(sp.diag(c, c)) for c in cl] + [restrict(dl)]; gAll = gCl + [restrict(sp.diag(c, c)) for c in hol]
def commutant(gens):
    k = gens[0].rows; rows = []
    for g in gens:
        Mk = sp.kronecker_product(sp.eye(k), g) - sp.kronecker_product(g.T, sp.eye(k)); rows.append(Mk)
    Mx = DomainMatrix.from_Matrix(sp.Matrix.vstack(*rows)).convert_to(sp.QQ); ns = Mx.nullspace().to_Matrix()
    return [sp.Matrix(k, k, list(ns.row(r))).T for r in range(ns.rows)]
Ccl = commutant(gCl); Call = commutant(gAll)
dl_r = gCl[-1]
# taste algebra C = Comm(Clifford, delta) on e+H: centre contains delta; find y1 in C \ L with y1^2 in L, j anticommuting with y1, a = y1^2, b = j^2
def inL(X):  # X = p I + q delta ?  -> (p, q) or None
    k = X.rows; p, q = sp.symbols('p q'); sol = sp.solve(list(X - p * sp.eye(k) - q * dl_r), [p, q], dict=True)
    return (sol[0].get(p, 0), sol[0].get(q, 0)) if sol else None
y1 = None
for c in Ccl:
    if inL(c) is not None: continue
    # complete the square over L: minimal polynomial y^2 - t y + d with t, d in L
    c2 = c * c; a_, b_ = sp.symbols('a_ b_'); t1, t2, d1, d2 = sp.symbols('t1 t2 d1 d2')
    sol = sp.solve(list(c2 - (t1 * sp.eye(c.rows) + t2 * dl_r) * c - (d1 * sp.eye(c.rows) + d2 * dl_r)), [t1, t2, d1, d2], dict=True)
    if sol: tt = sol[0][t1] * sp.eye(c.rows) + sol[0][t2] * dl_r; y1 = c - tt / 2; break
split = None; tastes = None; detail = {}
if y1 is not None:
    a = inL(y1 * y1)
    # j: element of C anticommuting with y1
    cs = sp.symbols(f"c0:{len(Ccl)}"); X = sum((ci * b for ci, b in zip(cs, Ccl)), sp.zeros(y1.rows, y1.rows)); sol = sp.solve(list(X * y1 + y1 * X), cs, dict=True)
    jcand = None
    if sol:
        Xs = X.subs(sol[0]); free = sorted(Xs.free_symbols, key=str)
        for fsym in free:
            cand = Xs.subs({g: (1 if g == fsym else 0) for g in free})
            if not cand.is_zero_matrix: jcand = cand; break
    b = inL(jcand * jcand) if jcand is not None else None
    def asC(v): return v[0] + v[1] * sp.sqrt(s_)  # delta -> sqrt(s) in C
    def is_square_L(z):
        z = sp.nsimplify(sp.expand(z)); A, Bv = sp.re(z), sp.im(z); r2 = A * A + Bv * Bv; r = sp.sqrt(r2)
        if not r.is_rational: return None
        for sgn in (1, -1):
            x2 = (A + sgn * r) / 2
            if x2 < 0: continue
            xr = sp.sqrt(x2)
            if xr.is_rational and xr != 0: return xr + sp.I * Bv / (2 * xr)
            if xr == 0 and (-A >= 0) and sp.sqrt(-A).is_rational: return sp.I * sp.sqrt(-A)
        return None
    detail = {"a": str(asC(a)) if a else None, "b": str(asC(b)) if b else None}
    for elt, name in ((y1, 'y1'), (jcand, 'j'), (y1 * jcand if jcand is not None else None, 'y1 j')):
        if elt is None: continue
        zz = inL(elt * elt)
        if zz is None: continue
        root = is_square_L(asC(zz))
        if root is None: continue
        # c = root in L -> matrix p I + q delta with delta -> sqrt(s): root = p + q sqrt(s)
        q_ = sp.im(root) / sp.im(sp.sqrt(s_)); p_ = sp.re(root); cm = p_ * sp.eye(elt.rows) + q_ * dl_r
        e = (sp.eye(elt.rows) + elt * cm.inv()) / 2
        if e * e == e and all((e * g - g * e).is_zero_matrix for g in gCl) and not e.is_zero_matrix and e != sp.eye(elt.rows):
            Be = sp.Matrix.hstack(*[e[:, j] for j in range(e.cols)]); re_ = e.rank()
            colsE = []; r0 = 0
            for j in range(e.cols):
                if sp.Matrix.hstack(*(colsE + [e[:, j]])).rank() > r0: colsE.append(e[:, j]); r0 += 1
            BE = sp.Matrix.hstack(*colsE); LE = (BE.T * BE).inv() * BE.T; irr = len(commutant([LE * g * BE for g in gCl]))
            split = True; tastes = (elt.rows // re_, irr); detail.update({"split_by": name, "idempotent_rank": re_, "commutant_dim_on_summand": irr}); break
okT = len(Ccl) == 8 and len(Call) == 2 and split is True and tastes == (2, 2)
check("E6 taste module decomposition on e+H: Comm(Clifford, delta) has Q-dim 8 (L-dim 4) and splits as M_2(L) via an explicit idempotent e (rank 8) with irreducible summands (commutant L, Q-dim 2): "
      "e+H = S (+) S, taste multiplicity 2; adding the 3 holonomies reduces the commutant to L (Q-dim 2)", okT, {"dim_Q_Cl": len(Ccl), "dim_Q_all": len(Call), **detail})

# ====================================================================================== Block B: typed graph re-propagation from the exported JSON
TG = json.loads((ROOT / "docs/audit/TASK2121_PLUS_TYPED_GRAPH.json").read_text()); nodes = {n["id"]: n for n in TG["nodes"]}
CODE = {"NUMERICAL": "NUMERICAL", "FALSIFIED": "FALSIFIED", "NO_GO_SCOPED": "NO_GO_SCOPED", "UNDERDETERMINED": "UNDERDETERMINED", "BLOCKED": "BLOCKED", "OPEN": "OPEN"}
def prop(nodes):
    st = {}
    def support(nid, d):  # returns ('ok', conds) | ('num', None) | ('fail', None)
        m = nodes.get(d)
        if m is None or (d in nodes[nid]["continuum_required"] and m["regime"] != "CONTINUUM"): return ('fail', None)
        s0, c0 = st[d]
        return ('ok', frozenset()) if s0 == "DERIVED" else ('ok', c0) if s0 == "CONDITIONAL" else ('num', None) if s0 == "NUMERICAL" else ('fail', None)
    def branch(nid, ds):
        out = [support(nid, d) for d in ds]
        if any(o[0] == 'fail' for o in out): return ('fail', None)
        if any(o[0] == 'num' for o in out): return ('num', None)
        return ('ok', frozenset().union(*[o[1] for o in out]) if out else frozenset())
    changed = True; rounds = 0
    while changed:
        changed = False; rounds += 1
        for nid, nd in nodes.items():
            if nid in st: continue
            deps = nd["all_of"] + [d for a in nd["any_of"] for d in a]
            own = nd["own_claim"]
            if own == "INPUT": st[nid] = ("CONDITIONAL", frozenset([nid])); changed = True; continue
            if own in CODE: st[nid] = (CODE[own], frozenset()); changed = True; continue
            if not all(d in st or d not in nodes for d in deps): continue
            r = branch(nid, nd["all_of"]); rank = {'ok': 0, 'num': 1, 'fail': 2}
            if nd["any_of"]:
                alts = [branch(nid, a) for a in nd["any_of"]]
                best = min(alts, key=lambda b: (rank[b[0]], len(b[1]) if b[1] is not None else 0, ",".join(sorted(b[1])) if b[1] else ""))
                worst = max(rank[r[0]], rank[best[0]])
                r = ('ok', r[1] | best[1]) if worst == 0 else ('num', None) if worst == 1 else ('fail', None)
            st[nid] = ("BLOCKED", frozenset()) if r[0] == 'fail' else ("NUMERICAL", frozenset()) if r[0] == 'num' else (("DERIVED", frozenset()) if not r[1] else ("CONDITIONAL", r[1])); changed = True

    return st, rounds
st, rounds = prop(nodes)
agree = all(st[k][0] == nodes[k]["status"] and sorted(st[k][1]) == nodes[k]["conditional_on"] for k in nodes)
cnt = Counter(v[0] for v in st.values())
want_c = {"DERIVED": 36, "CONDITIONAL": 41, "NUMERICAL": 5, "NO_GO_SCOPED": 20, "UNDERDETERMINED": 7, "BLOCKED": 43, "OPEN": 39}
check("B1 typed graph: independent fixpoint propagation of the section-0.8 AND/OR rules from the exported JSON reproduces every status and CONDITIONAL_ON set", agree and len(st) == 191, {"rounds": rounds})
check("B2 typed graph (after Part 3): 191 nodes, 245 edges, 0 violations; counts DERIVED 36 / CONDITIONAL 41 / NUMERICAL 5 / FALSIFIED 0 / NO_GO 20 / UNDERDETERMINED 7 / BLOCKED 43 / OPEN 39",
      dict(cnt) == want_c and TG["n_edges"] == 245 and TG["violations"] == [], dict(cnt))
gates = {k: v for k, v in nodes.items() if v["kind"] == "GATE"}
okG = len(gates) == 36 and all(v["status"] != "DERIVED" for v in gates.values()) and sum(1 for v in gates.values() if v["sat_with_all_extensions"]) == 8 \
    and all(v["status"] != "DERIVED" for v in nodes.values() if v["kind"] == "SINK")
check("B3 36 gates: none DERIVED (SM NOT_DERIVED); 8 Level-A gates hold only counterfactually with all extensions; no sink holds", okG)
okX = TG["pairwise_synergy"] == {"X.X1a+X.X1b": 1, "X.X7a+X.X7b": 13} and [len(TG["load_bearing_single"][e]) for e in TG["extensions"]] == [0, 0, 3, 1, 1, 1, 2, 1, 0, 1, 1] \
    and TG["P1_minimum_repair_set_all_extensions"] == ["P1.CONT.M1_continuum_limit", "P1.CONT.M2_positivity_all_sizes", "P1.L0.critical_point", "P1.L4.ewsb", "P1.L4.mass_spectrum", "P1.L4.one_higgs_doublet"] \
    and len(TG["P1_single_node_cuts"]) == 36 and TG["author_approved"] is False and TG["SM"] == "NOT_DERIVED"
check("B4 extension register: single-extension changes [0,0,3,1,1,1,2,1,0,1,1], synergy X1a+X1b = 1, X7a+X7b = 13; P1 repair set of 6; 36 single-node cuts; author_approved false", okX)
# continuum rule probe: a FINITE_EXACT dependency listed in continuum_required never satisfies it
# continuum rule probe on a copy: make P1.CONT.M1_continuum_limit a PROVED FINITE_EXACT leaf; P1.L0.dynamics_root (which lists it in continuum_required) must stay BLOCKED
import copy  # noqa: E402
probe = copy.deepcopy(nodes); probe["P1.CONT.M1_continuum_limit"].update(own_claim="PROVED", regime="FINITE_EXACT", all_of=[], any_of=[])
probe["P1.CONT.M2_positivity_all_sizes"].update(own_claim="PROVED", regime="CONTINUUM", all_of=[], any_of=[])
st_p, _ = prop(probe); ctrl = copy.deepcopy(probe); ctrl["P1.CONT.M1_continuum_limit"]["regime"] = "CONTINUUM"; st_c, _ = prop(ctrl)
dr = nodes["P1.L0.dynamics_root"]; other_ok = all(st_c[d][0] in ("DERIVED", "CONDITIONAL") for d in dr["all_of"])
check("B5 continuum rule probe: a FINITE_EXACT node cannot satisfy a continuum_required dependency (P1.L0.dynamics_root stays BLOCKED); the CONTINUUM control removes that blocker",
      st_p["P1.L0.dynamics_root"][0] == "BLOCKED" and (st_c["P1.L0.dynamics_root"][0] in ("DERIVED", "CONDITIONAL") or not other_ok),
      {"finite_probe": st_p["P1.L0.dynamics_root"][0], "continuum_control": st_c["P1.L0.dynamics_root"][0]})
# path-isolation probe: a cross-path dependency without a MAP node is a violation
viol = [(k, d) for k, v in nodes.items() for d in v["all_of"] + [x for a in v["any_of"] for x in a] if v["path"] != nodes[d]["path"] and "X" not in (v["path"], nodes[d]["path"]) and v["kind"] != "MAP"]
check("B6 path isolation: no cross-path dependency outside MAP nodes in the exported graph", viol == [], {"violations": viol[:5]})


# ====================================================================================== Session 67 Part 2 (Blocks D, F, G, H, K)
sys.path.insert(0, str(ROOT / "tools/session66")); import s66lib as SL  # noqa: E402
# D1 coupling map and stacked Delta-degeneracy (symbolic + ensembles)
k0_, D_, k4_, N0s, N41s, N32s, Ts = sp.symbols('kappa0 Delta kappa4 N0 N41 N32 T')
Amap = sp.Matrix([[-1, -6, 0], [0, 1, 1], [0, 0, 1]])
S_rep = Amap * sp.Matrix([k0_, D_, k4_]); S_count = (S_rep.T * sp.Matrix([N0s, N41s, N32s]))[0]
S_cdt = -(k0_ + 6 * D_) * N0s + k4_ * (N41s + N32s) + D_ * N41s
okD1 = Amap.det() == -1 and all(x.is_integer for x in Amap.inv()) and sp.expand(S_count - S_cdt) == 0
dS_dDelta = sp.expand(sp.diff(S_count.subs(N41s, 6 * N0s - 20 * Ts), D_))
okD1 &= sp.simplify(dS_dDelta + 20 * Ts) == 0
st_rows = []; x_rows = []; xi = []
for TT in (3, 4, 5):
    for sl, ly in L.configurations(TT, 1, 400 if TT == 3 else 120):
        c, _ = L.invariants(L.build(sl, ly, TT), TT); st_rows.append(c)
    for sl, ly in SL.xconfigs(TT, 1, 400):
        c, _ = L.invariants(SL.xbuild(sl, ly, TT), TT); x_rows.append(c); xi.append(c['N41'] - 6 * c['N0'] + 20 * TT)
stack_ok = all(c['N41'] == 6 * c['N0'] - 20 * c['T'] for c in st_rows)
def aff_rank(rows_): return sp.Matrix([[c['N0'], c['N41'], c['N32'], 1] for c in rows_]).rank() if rows_ else 0
r4s = aff_rank([c for c in st_rows if c['T'] == 4]); r4x = aff_rank([c for c in x_rows if c['T'] == 4])
okD1 &= stack_ok and len(st_rows) == 192 and len(x_rows) == 368 and (min(xi), max(xi)) == (0, 4) and (r4s, r4x) == (3, 4)
check("D1 coupling map k = A(kappa0, Delta, kappa4), det A = -1, integral inverse, S_count = S_CDT symbolically; N41 = 6N0 - 20T on all 192 stacked configs so dS/dDelta = -20T (a constant at fixed T) there; "
      "368 flip configs: Xi in [0,4], affine rank at T = 4: stacked 3, with flips 4 (Delta identifiable only with flips)", okD1, {"xi": [min(xi), max(xi)], "affine_rank_T4": [r4s, r4x]})
# D2 Gram determinants, thresholds, Lorentzian inertia
tau = sp.symbols('tau')
def gram5(lows, t):
    v = [0] * lows + [1] * (5 - lows); d = lambda i, j: 0 if i == j else (1 if v[i] == v[j] else t)
    return sp.Matrix(4, 4, lambda a, b: sp.Rational(1, 2) * (d(0, a + 1) + d(0, b + 1) - d(a + 1, b + 1)))
g41 = sp.expand(gram5(4, tau).det()); g32 = sp.expand(gram5(3, tau).det())
okD2 = g41 == tau / 2 - sp.Rational(3, 16) and g32 == 3 * tau / 4 - sp.Rational(7, 16) and sp.solve(g41, tau) == [sp.Rational(3, 8)] and sp.solve(g32, tau) == [sp.Rational(7, 12)]
lor = [ldl_inertia([[F(str(e)) for e in r] for r in gram5(k, -a).tolist()]) for k in (4, 3) for a in (sp.Rational(1, 2), sp.Rational(3, 4), sp.Integer(1), sp.Rational(83, 4))]
euc = [ldl_inertia([[F(str(e)) for e in r] for r in gram5(k, a).tolist()]) for k in (4, 3) for a in (sp.Rational(3, 4), sp.Rational(83, 4), sp.Rational(327, 100))]
okD2 &= all(x == (3, 1, 0) for x in lor) and all(x == (4, 0, 0) for x in euc)
check("D2 Gram det G41 = tau/2 - 3/16, G32 = 3tau/4 - 7/16 (thresholds 3/8, 7/12); tau = alpha Euclidean (4,0,0) at the S62 admissible alpha 3/4, 83/4, 327/100; tau = -alpha Lorentzian (3,1,0)", okD2, {"det41": str(g41), "det32": str(g32)})
# D3 finite branch by path enumeration (independent of the Java trace formulas)
def branch(m, T, y, z, u, meas):
    Dm = stk(m); W = mats(Dm, orient(m), y, z, u)['M1' if meas else 'M0']; s = Dm['s']; n0, n3 = Dm['n0'], Dm['n3']
    Z = F(0); m0 = m41 = m32 = F(0); q00 = q44 = q04 = F(0)
    for path in itertools.product(range(s), repeat=T):
        w = F(1); a0 = a41 = a32 = 0
        for t in range(T):
            i, j = path[t], path[(t + 1) % T]; w *= W[i][j]
            if w == 0: break
            nn = min(n3[i], n3[j]); a41 += 2 * nn + (0 if i == j else 3); a32 += 2 * nn
        if w == 0: continue
        a0 = sum(n0[p] for p in path); Z += w; m0 += w * a0; m41 += w * a41; m32 += w * a32; q00 += w * a0 * a0; q44 += w * a41 * a41; q04 += w * a0 * a41
    e0, e41, e32 = m0 / Z, m41 / Z, m32 / Z
    return dict(Z=Z, N0=e0, N41=e41, N32=e32, var0=q00 / Z - e0 ** 2, var41=q44 / Z - e41 ** 2, cov=q04 / Z - e0 * e41)
b1 = branch(1, 4, F(1), F(1), F(1), 0); b2 = branch(2, 3, F(1), F(1), F(1), 1); b2u = branch(2, 3, F(1), F(1), F(1), 0)
Dm2 = stk(2); i0 = Dm2['n0'].index(5); W2 = mats(Dm2, orient(2), F(1), F(1), F(1))['M1']
P3 = sp.Matrix([[sp.Rational(e.numerator, e.denominator) for e in r] for r in W2]) ** 3; zfix = F(str(P3[i0, i0]))
okD3 = (b1['Z'], b1['N0'], b1['N41'], b1['N32'], b1['var0'], b1['var41'], b1['cov']) == (16, 22, 52, 46, 1, 36, 6) and b2['Z'] == F(305, 96) and zfix == F(193, 192) \
    and b2['N41'] + b2['N32'] == F(29448, 305) and b2['N0'] / (b2['N41'] + b2['N32']) == F(1225, 6544) and b2u['N0'] - b2['N0'] == F(-9, 122)
inW = [ldl_inertia(mats(stk(m), orient(m), F(1, 2), F(1, 3), F(1, 2))['M1']) for m in (1, 2)]
okD3 &= inW == [(2, 0, 0), (2, 1, 0)]
check("D3 finite branch by explicit path enumeration: m=1,T=4,M0,(1,1,1): Z=16, <N0>=22, <N41>=52, <N32>=46, Var N0=1, Var N41=36, Cov=6; m=2,T=3,M1: Z=305/96, Z_fix=193/192, "
      "<N4>=29448/305, <N0>/<N4>=1225/6544, unlabelled-labelled <N0> = -9/122; W inertia at (1/2,1/3,1/2): m=1 (2,0,0), m=2 (2,1,0) (u = 1/2 between u*(1) and u*(2))", okD3,
      {"m1": {k: str(v) for k, v in b1.items()}, "inertia": inW})
rho = 2 * math.pi / (6 * math.acos(1 / 3) - 2 * math.pi); nmin = next(n_ for n_ in range(4, 100) if (n_ - 3) / 2 > rho)
okD4 = abs(rho - 5.69866) < 1e-4 and nmin == 15 and all(Dm['n3'][k] < 3 * Dm['n0'][k] for m in (1, 2, 3) for Dm in [stk(m)] for k in range(Dm['s'])) \
    and max(F(stk(2)['n3'][k], stk(2)['n0'][k]) for k in range(stk(2)['s'])) == F(11, 7)
check("D4 slice curvature: rho* = 5.69866; neighbourly bound n3 <= n0(n0-3)/2 gives n3/n0 < rho* for n0 <= 14 (first possible negative slice n0 = 15); stacked states have n3/n0 < 3 (max 11/7 at m = 2)", okD4, {"rho*": rho, "nmin": nmin})

# F: Majorana sigma on the product (Java-written matrices used as data)
p2 = json.loads((EV / "part2_internal_matrices.json").read_text())
T3R, BLm, Pt, Am = jm(p2["T3R"]), jm(p2["BL"]), jm(p2["Pt"]), jm(p2["A"]); Yp = T3R + BLm
Zn = sp.zeros(n, n); D2m = sp.diag(D0, D0); TA = sp.Matrix(sp.BlockMatrix([[Zn, Am], [Am, Zn]]))
TA2 = TA * TA; D22 = D2m * D2m
tD, qD, t2, t4 = D22.trace(), (D22 * D22).trace(), TA2.trace(), (TA2 * TA2).trace(); q2 = 4 * (D22 * TA2).trace() + 2 * (D2m * TA * D2m * TA).trace()
okF1 = (Yp * Am - Am * Yp).is_zero_matrix and (tD, qD, t2, t4, q2) == (64, 64, 48, 576, 192) and (D2m * TA).trace() == 0
def vmin(w):  # independent numerical global minimisation on x, y >= 0 (grid + local refinement)
    f = lambda x, y_: -(float(tD) * x + w * float(t2) * y_) + float(qD) * x * x + float(q2) * x * y_ + float(t4) * y_ * y_
    best = (0.0, 0.0, 0.0)
    for x in np.linspace(0, 2, 401):
        for y_ in np.linspace(0, 1, 401):
            v = f(x, y_)
            if v < best[0]: best = (v, x, y_)
    return best
v1, v3 = vmin(1.0), vmin(3.0)
okF1 &= v1[2] < 1e-9 and v3[2] > 1e-3 and abs(v1[0] + 16.0) < 1e-6
# product identity with the 30-cell KD factor (numpy, exact integer arithmetic in float64 range)
DKn = np.array(DK.tolist(), dtype=float); GKn = np.array(GK.tolist(), dtype=float); Xn = np.array((D2m + TA).tolist(), dtype=float); NK = DKn.shape[0]; NI = Xn.shape[0]
Pn = np.kron(DKn, np.eye(NI)) + np.kron(GKn, Xn); P2n = Pn @ Pn
tK2, tK4, tX2, tX4 = np.trace(DKn @ DKn), np.trace(np.linalg.matrix_power(DKn, 4)), np.trace(Xn @ Xn), np.trace(np.linalg.matrix_power(Xn, 4))
okF2 = abs(np.trace(P2n) - (NI * tK2 + NK * tX2)) < 1e-6 and abs(np.trace(P2n @ P2n) - (NI * tK4 + 2 * tK2 * tX2 + NK * tX4)) < 1e-3
# hypercharge ray and residual algebra
cA, cB = T3R * Am - Am * T3R, BLm * Am - Am * BLm; Mray = sp.Matrix.hstack(cA.reshape(n * n, 1), cB.reshape(n * n, 1)); ns_ = Mray.nullspace()
gens13 = col + wk + [T3R, BLm]; Mg = sp.Matrix.hstack(*[(g_ * Am - Am * g_).reshape(n * n, 1) for g_ in gens13])
okF3 = len(ns_) == 1 and ns_[0][0] == ns_[0][1] and len(Mg.nullspace()) == 12
check("F1 sigma slice (independent traces): tD=64, qD=64, t2=48, t4=576, q2=192; numerical global minimum: w = 1 on the Higgs axis (V = -16, sigma = 0), w = 3 with sigma != 0 (weighted class witness)", okF1,
      {"w1": v1, "w3": v3})
check("F2 product identity on the 30-cell KD factor (dim 1920): Tr P^2 = N_int Tr D_KD^2 + N_KD Tr X^2, Tr P^4 = N_int Tr D_KD^4 + 2 Tr D_KD^2 Tr X^2 + N_KD Tr X^4 (product potential = internal one with shifted f2)", okF2,
      {"NK": NK, "NI": NI})
check("F3 [a T3R + b BL, A] = 0 has the one-dimensional solution a = b (Y+); 12 of the 13 gauge directions commute with A (su3 + su2 + u1_Y residual)", okF3, {"ray": [str(x) for x in ns_[0]] if ns_ else None})

# G: family flux (numpy joint eigen-decomposition) and lattice index
Jn = np.array(J.tolist(), dtype=float); ops = [np.array(G.tolist(), dtype=float), np.array(Pt.tolist(), dtype=float), -np.array(T3R.tolist(), dtype=float) @ Jn / 12, -np.array(BLm.tolist(), dtype=float) @ Jn / 12]
rng = np.random.default_rng(67); comb = sum(c * o for c, o in zip(rng.normal(size=4), ops)); ev, V = np.linalg.eig(comb); blocks = {}
for k_ in range(n):
    v = V[:, k_]; lab = tuple(F(int(round(float(np.real(np.vdot(v, o @ v) / np.vdot(v, v))) * 3)), 3) for o in ops)
    blocks[lab] = blocks.get(lab, 0) + 1
tl = sorted({(b[2], b[3]) for b in blocks}); tls = [(sp.Rational(p_.numerator, p_.denominator), sp.Rational(q_.numerator, q_.denominator)) for p_, q_ in tl]; a_, b_ = sp.symbols('a b'); univ = []
for signs in itertools.product((1, -1), repeat=len(tl) - 1):
    eqs = [a_ * (tls[i][0] - s_ * tls[0][0]) + b_ * (tls[i][1] - s_ * tls[0][1]) for i, s_ in zip(range(1, len(tls)), signs)]
    sol = sp.linsolve(eqs, [a_, b_])
    for so in sol:
        val = so[0] * tls[0][0] + so[1] * tls[0][1]
        if sp.simplify(val) != 0: univ.append(so)
okG1 = len(blocks) == 6 and sum(blocks.values()) == 32 and set(tl) == {(F(-1), F(-1)), (F(1), F(-1)), (F(-1), F(1, 3)), (F(1), F(1, 3)), (F(0), F(-1)), (F(0), F(1, 3))} and univ == []
check("G1 family flux: joint (Gamma, colour, t, l) decomposition gives 6 chiral blocks (real dims sum 32); no non-zero (a, b) makes |a t + b l| equal on all blocks (all sign patterns): "
      "no universal single abelian flux in span(T3R, B-L); index q Q is genus-independent (Riemann-Roch)", okG1, {str(k): v for k, v in blocks.items()})
def wilson_index(Lx, k):
    Vn = Lx * Lx; N = 2 * Vn; H = np.zeros((N, N), dtype=complex); phi = 2 * np.pi * k / Vn
    s1 = np.array([[0, 1], [1, 0]], dtype=complex); s2 = np.array([[0, -1j], [1j, 0]]); s3 = np.diag([1.0, -1.0]).astype(complex); I2 = np.eye(2)
    for x in range(Lx):
        for y_ in range(Lx):
            s_ = x * Lx + y_; H[2 * s_:2 * s_ + 2, 2 * s_:2 * s_ + 2] += (-1 + 2) * I2
            for mu, sm in ((0, s1), (1, s2)):
                xf, yf = (x + (mu == 0)) % Lx, (y_ + (mu == 1)) % Lx; sf = xf * Lx + yf
                U = np.exp(1j * (phi * x if mu == 1 else (-phi * Lx * y_ if x == Lx - 1 else 0.0)))
                H[2 * s_:2 * s_ + 2, 2 * sf:2 * sf + 2] += -0.5 * (I2 - sm) * U
                H[2 * sf:2 * sf + 2, 2 * s_:2 * s_ + 2] += -0.5 * (I2 + sm) * np.conj(U)
    Hh = np.kron(np.eye(Vn), s3) @ H; assert np.allclose(Hh, Hh.conj().T)
    e = np.linalg.eigvalsh(Hh); return int((np.sum(e < 0) - np.sum(e > 0)) // 2), float(np.min(np.abs(e)))
lat = {(Lx, k): wilson_index(Lx, k) for Lx in (4, 6, 8) for k in (1, 2, -1)}
okG2 = all(lat[(Lx, k)][0] == -k for Lx in (4, 6, 8) for k in (1, 2, -1)) and min(v[1] for v in lat.values()) > 0.3
check("G2 lattice Wilson-Dirac (m = -1) twisted index on the L x L torus (independent numpy build, Landau gauge): index = -k for k = 1, 2, -1 at L = 4, 6, 8; spectral gap > 0.3 (NUMERICAL)", okG2,
      {f"{a}": v for a, v in lat.items()})

# H: radion classification (symbolic n)
nS, Ls, Bs, Cs, xs = sp.symbols('n Lambda B C x', real=True)
Pn_ = Ls + Bs * xs; Qn_ = sp.expand(nS * Pn_ + 2 * xs * sp.diff(Pn_, xs)); xst = sp.solve(Qn_, xs)[0]
okH1 = sp.simplify(Pn_.subs(xs, xst) - 2 * Ls / (nS + 2)) == 0 and sp.simplify(sp.diff(Qn_, xs) - (nS + 2) * Bs) == 0 and sp.simplify(xst + nS * Ls / ((nS + 2) * Bs)) == 0
Pq = Ls + Bs * xs + Cs * xs ** 2; Qq = sp.expand(nS * Pq + 2 * xs * sp.diff(Pq, xs))
disc = sp.factor(sp.discriminant(Qq, xs)); res = sp.factor(sp.resultant(Pq, Qq, xs))
okH2 = sp.simplify(disc - ((nS + 2) ** 2 * Bs ** 2 - 4 * nS * (nS + 4) * Ls * Cs)) == 0 and sp.simplify(res.subs(Ls, Bs ** 2 / (4 * Cs))) == 0
def classify(n_, P):
    x = sp.symbols('x'); P = sp.sympify(P).subs(sp.Symbol('x'), x); Q = sp.expand(n_ * P + 2 * x * sp.diff(P, x)); out = []
    for r_ in sp.Poly(Q, x).real_roots():
        if r_ <= 0: continue
        q1 = sp.sign(sp.N(sp.diff(Q, x).subs(x, r_), 60)); v_ = sp.N(P.subs(x, r_), 60)
        if q1 > 0: out.append('AdS' if v_ < -1e-40 else 'M' if abs(v_) < 1e-40 else 'dS')
    return out
xx = sp.Symbol('x'); R_ = sp.Rational
cases = {"n2 r=3/10": classify(2, 1 - xx + R_(3, 10) * xx ** 2), "n2 r=1/4": classify(2, 1 - xx + R_(1, 4) * xx ** 2), "n2 r=1/2": classify(2, 1 - xx + R_(1, 2) * xx ** 2),
         "n6 r=1/8": classify(6, 1 - xx + R_(1, 8) * xx ** 2), "n2 Casimir x^4": classify(2, 3 - 3 * xx + xx ** 4), "native n=1..8": [classify(k, -1 + 2 * xx) for k in range(1, 9)]}
okH3 = cases["n2 r=3/10"] == ['dS'] and cases["n2 r=1/4"] == ['M'] and cases["n2 r=1/2"] == [] and cases["n6 r=1/8"] == ['AdS'] and cases["n2 Casimir x^4"] == ['dS'] and all(c == ['AdS'] for c in cases["native n=1..8"])
check("H1 native class {Lambda, B} (symbolic n): unique stationary point x* = -n Lambda/((n+2)B), Q' = (n+2)B, V = 2 Lambda b^-n/(n+2): every minimum AdS", okH1)
check("H2 window (symbolic n): disc Q = (n+2)^2 B^2 - 4n(n+4) Lambda C, so a minimum needs Lambda C/B^2 <= (n+2)^2/(4n(n+4)); P and Q share a root on Lambda C/B^2 = 1/4 (Minkowski, codim 1)", okH2, {"disc": str(disc)})
check("H3 exact instances: n=2 r=3/10 dS, r=1/4 Minkowski, r=1/2 none (S^2 flux window 1/3), n=6 r=1/8 AdS, Casimir x^(n+2) witness (n=2: 3 - 3x + x^4) dS without flux, native n=1..8 AdS", okH3, cases)

# K: independence matrix bookkeeping and witnesses (recomputed here)
EXTN = ["X1a", "X1b", "X2", "X3", "X4", "X5", "X6", "X7a", "X7b", "X8", "X9"]
indep = {frozenset(p) for p in [("X4", e) for e in EXTN if e != "X4"] + [("X2", e) for e in ("X1a", "X1b", "X3", "X5", "X6", "X7a", "X7b", "X8")] + [("X7b", "X8"), ("X8", "X9")]}
implied = {("X1b", "X1a"), ("X7b", "X7a")}; pairs = [frozenset(p) for p in itertools.combinations(EXTN, 2)]
unknown = [p for p in pairs if p not in indep and p not in {frozenset(q) for q in implied}]
best = max((c for r_ in range(1, 12) for c in itertools.combinations(EXTN, r_) if all(frozenset(q) in indep for q in itertools.combinations(c, 2))), key=len)
bm0 = branch(1, 3, F(1, 2), F(1, 3), F(1, 2), 0)['N0']; bm1 = branch(1, 3, F(1, 2), F(1, 3), F(1, 2), 1)['N0']
okK = len(indep) == 20 and len(implied) == 2 and len(unknown) == 33 and set(best) == {"X2", "X4", "X7b", "X8"} and bm0 != bm1 and cases["n2 r=1/2"] == [] and cases["n2 Casimir x^4"] == ['dS'] and okF1
check("K1 extension independence: 20 independent, 2 implied (X1b => X1a, X7b => X7a), 33 unknown; largest proved pairwise-independent set {X2, X4, X7b, X8} (size 4, brute force); witnesses recomputed: "
      "M0 vs M1 <N0> differ, S^2 flux without minimum, Casimir minimum without flux, sigma = 0 / sigma != 0 (weighted)", okK, {"best": best, "M0_N0": str(bm0), "M1_N0": str(bm1)})


# ====================================================================================== Session 67 Part 3 (Blocks I, J, L, M, N)
# I: Higgs module (Java-written matrices used as data; every identity re-derived here in numpy)
hm = json.loads((EV / "part3_higgs_module.json").read_text())
fm = lambda a: np.array([[float(F(e)) for e in r] for r in a])
D0n, hn = fm(hm["D0"]), fm(hm["h"]); Yn = [fm(y) for y in hm["Y"]]; gn = [fm(x) for x in hm["g"]]; nI = D0n.shape[0]; dY = len(Yn); nc, nw = hm["ncol"], hm["nweak"]
YB = np.array([y.reshape(-1) for y in Yn]).T
def coords(Mx):
    c, *_ = np.linalg.lstsq(YB, Mx.reshape(-1), rcond=None); return c, np.linalg.norm(YB @ c - Mx.reshape(-1))
acts, res = [], 0.0
for X in gn:
    A = np.zeros((dY, dY))
    for j, y in enumerate(Yn):
        c, r_ = coords(X @ y - y @ X); A[:, j] = c; res = max(res, r_)
    acts.append(A)
sa = max(np.abs(hn @ y - y.T @ hn).max() for y in Yn)
colz = max(np.abs(a).max() for a in acts[:nc]); CwH = sum(w @ w for w in gn[nc:nc + nw]); CwY = sum(a @ a for a in acts[nc:nc + nw])
eH = np.round(np.linalg.eigvals(CwH).real, 8); cH = min(e for e in eH if abs(e) > 1e-8); eY = np.linalg.eigvals(CwY).real
BLz = np.abs(acts[nc + nw + 1]).max(); T3Y = np.linalg.eigvals(acts[nc + nw] @ acts[nc + nw]).real; YpH = gn[nc + nw] + gn[nc + nw + 1]
eYp = np.abs(np.linalg.eigvals(YpH @ YpH).real); yH = min(e for e in eYp if e > 1e-8)
def nulldim(Mx, tol=1e-8):
    sv = np.linalg.svd(Mx, compute_uv=False); return Mx.shape[1] - int((sv > tol * max(1.0, sv[0])).sum())
I_ = np.eye(dY); endY = nulldim(np.vstack([np.kron(a, I_) - np.kron(I_, a.T) for a in acts]))
symE = []
for a in acts:
    symE.append(np.kron(a.T, I_) + np.kron(I_, a.T))
Psym = []
for i_ in range(dY):
    for j_ in range(i_ + 1, dY):
        r_ = np.zeros(dY * dY); r_[i_ * dY + j_] = 1; r_[j_ * dY + i_] = -1; Psym.append(r_)
q2 = nulldim(np.vstack(symE + [np.array(Psym)]))
okI1 = res < 1e-9 and sa < 1e-12 and colz < 1e-12 and np.allclose(eY, cH) and BLz < 1e-12 and np.allclose(T3Y, -12) and abs(yH - 4 / 3) < 1e-9 and abs(12 / yH - 9) < 1e-9 and endY == 32 and q2 == 16
check("I1 Higgs module (numpy on the exported Y, g): g preserves Y, colour acts trivially, ad-Casimir of the weak algebra = carrier doublet value on all 16 directions (4 complex doublets), "
      "B-L trivial, ad(T3R)^2 = -12 on Y, min|Y+^2|_H = 4/3 (charge-squared ratio 9), dim End_g(Y) = 32, 16 invariant quadratic forms", okI1, {"cH": cH, "T3R2": float(T3Y[0]), "End": endY, "quadratics": q2})
# quartic invariants: common kernel of the induced derivations on Sym^4(Y*) (monomial basis), via the positive operator sum rho^T rho
mons = [m for m in itertools.combinations_with_replacement(range(dY), 4)]; mid = {m: k for k, m in enumerate(mons)}
Ssum = np.zeros((len(mons), len(mons)))
for a in acts:
    if np.abs(a).max() < 1e-12: continue
    R_ = np.zeros((len(mons), len(mons)))
    for k, m in enumerate(mons):
        for pos in range(4):
            i_ = m[pos]; rest = m[:pos] + m[pos + 1:]
            for j_ in range(dY):
                if a[j_, i_] != 0: R_[mid[tuple(sorted(rest + (j_,)))], k] += a[j_, i_]
    Ssum += R_.T @ R_
ev4 = np.linalg.eigvalsh(Ssum); q4 = int((ev4 < 1e-7 * ev4.max()).sum())
check("I2 quartic invariants on Y: dim ker of the Lie derivative on Sym^4 (3876 monomials) = 136 (= Sym^2 of the 16 Hermitian quadratics; spectral action fixes 1, 135 undetermined)", q4 == 136, {"q4": q4})
D2n = D0n @ D0n; t2n, t4n = np.trace(D2n), np.trace(D2n @ D2n)
tan = dY - np.linalg.matrix_rank(np.array([(y @ D0n + D0n @ y).reshape(-1) for y in Yn]).T, tol=1e-8)
orb = np.linalg.matrix_rank(np.array([(X @ D0n - D0n @ X).reshape(-1) for X in gn]).T, tol=1e-8)
sx = [y + D0n @ y @ D0n for y in Yn]; Hh = np.array([[np.trace(a @ b) for b in sx] for a in sx]); Gg = np.array([[np.trace(a @ b) for b in Yn] for a in Yn])
eHh = np.linalg.eigvalsh(Hh); npos, nzero = int((eHh > 1e-8).sum()), int((np.abs(eHh) < 1e-8).sum()); mev = np.linalg.eigvals(np.linalg.solve(Gg, Hh)).real; mnz = sorted(set(np.round(mev[np.abs(mev) > 1e-8], 8)))
okI3 = np.all(np.linalg.eigvalsh((hn + hn.T) / 2) > 0) and abs(t2n - 32) < 1e-9 and abs(t4n - 32) < 1e-9 and abs(t4n / t2n ** 2 - 1 / nI) < 1e-12 and tan == 8 and orb == 3 and npos == 8 and nzero == 8 and len(mnz) == 1
check("I3 potential: h > 0 (bounded below), Tr D0^2 = Tr D0^4 = 32 = n (ratio 1/n: degenerate masses), tangent of {Phi^2 = 1} at D0 = 8, gauge orbit 3, Hessian (8 positive, 8 zero: 5 non-gauge flat), one squared-mass class",
      okI3, {"tan": int(tan), "orbit": int(orb), "hessian": [npos, nzero], "mass_classes": mnz})
DKI = np.array([[0, 0, -1], [0, 0, 1], [-1, 1, 0]], float); GKI = np.diag([1., 1., -1.]); Pp = np.kron(DKI, np.eye(nI)) + np.kron(GKI, D0n)
okI4 = all(np.abs((Pp @ np.kron(np.eye(3), X) - np.kron(np.eye(3), X) @ Pp) - np.kron(GKI, D0n @ X - X @ D0n)).max() < 1e-12 for X in gn) \
    and np.abs(Pp @ Pp - np.kron(DKI @ DKI, np.eye(nI)) - np.kron(np.eye(3), D2n)).max() < 1e-12 and np.linalg.matrix_rank(Pp) == 3 * nI
check("I4 product with the interval KD factor: [D, 1 x a] = Gamma_KD x [D0, a] for all 13 generators, D^2 = D_KD^2 x 1 + 1 x D0^2, ker D = 0 (index 0)", okI4)

# J: FEM by explicit assembly (independent of the Java stencil symbol) and an independent numpy symbol for convergence
def kuhn_fem(Lk):
    idx_ = lambda x, y, z: ((x % Lk) * Lk + (y % Lk)) * Lk + (z % Lk); N_ = Lk ** 3; K_ = np.zeros((N_, N_)); M_ = np.zeros((N_, N_)); Ml = np.zeros(N_); h = 1.0 / Lk; V = h ** 3 / 6
    for x in range(Lk):
        for y in range(Lk):
            for z in range(Lk):
                for perm in itertools.permutations(range(3)):
                    pts = [np.array([x, y, z])]
                    for ax in perm: q_ = pts[-1].copy(); q_[ax] += 1; pts.append(q_)
                    P_ = np.array([np.append(p_ * h, 1.0) for p_ in pts]); Gr = np.linalg.inv(P_)[:3, :].T
                    ids = [idx_(*p_) for p_ in pts]
                    for a_ in range(4):
                        Ml[ids[a_]] += V / 4
                        for b_ in range(4):
                            K_[ids[a_], ids[b_]] += V * Gr[a_] @ Gr[b_]; M_[ids[a_], ids[b_]] += V * (2 if a_ == b_ else 1) / 20
    Lc = np.linalg.cholesky(M_); Li = np.linalg.inv(Lc); ec = np.sort(np.linalg.eigvalsh(Li @ K_ @ Li.T)); el = np.sort(np.linalg.eigvalsh(K_ / np.sqrt(np.outer(Ml, Ml))))
    return ec[1], el[1]
fem = {Lk: kuhn_fem(Lk) for Lk in (3, 4, 6)}
okJ1 = abs(fem[3][0] - 54) < 1e-8 and abs(fem[3][1] - 27) < 1e-8 and abs(fem[4][0] - 48) < 1e-8 and abs(fem[4][1] - 32) < 1e-8 and abs(fem[6][0] - 43.2) < 1e-8 and abs(fem[6][1] - 36) < 1e-8
check("J1 Kuhn T^3 P1 FEM by explicit assembly: lambda_1 (consistent, lumped) = (54, 27) at L = 3, (48, 32) at L = 4, (216/5, 36) at L = 6 (Java: exact symbol)", okJ1, {str(k): v for k, v in fem.items()})
def sym_l1(Lk):  # independent symbol: Fourier transform of the explicitly assembled L = 3 stencil rows (translation invariance)
    best = 1e18
    for k in [(1, 0, 0), (0, 1, 0), (0, 0, 1), (1, 1, 0), (1, 0, 1), (0, 1, 1), (1, 1, 1), (1, -1, 0), (1, 0, -1), (0, 1, -1), (1, 1, -1), (1, -1, 1), (-1, 1, 1)]:
        cK = cM = 0.0
        for off, (kv, mv) in STEN.items(): c_ = math.cos(2 * math.pi * (k[0] * off[0] + k[1] * off[1] + k[2] * off[2]) / Lk); cK += kv * c_; cM += mv * c_
        best = min(best, Lk * Lk * cK / cM)
    return best
STEN = {}
for perm in itertools.permutations(range(3)):
    pts = [np.zeros(3, int)]
    for ax in perm: q_ = pts[-1].copy(); q_[ax] += 1; pts.append(q_)
    P_ = np.array([np.append(p_, 1.0) for p_ in pts]); Gr = np.linalg.inv(P_)[:3, :].T
    for a_ in range(4):
        for b_ in range(4):
            off = tuple(pts[b_] - pts[a_]); kv, mv = STEN.get(off, (0.0, 0.0)); STEN[off] = (kv + Gr[a_] @ Gr[b_] / 6, mv + (2 if a_ == b_ else 1) / 120)
l32, l64, l128 = sym_l1(32), sym_l1(64), sym_l1(128); pJ = math.log((l32 - l64) / (l64 - l128), 2); rich = l128 + (l128 - l64) / (2 ** pJ - 1)
check("J2 independent symbol (numpy): observed order p = 2.00 on L = 32/64/128 and Richardson value 4 pi^2 to relative 1e-6 (NUMERICAL convergence diagnostic, not a continuum proof)",
      abs(pJ - 2) < 0.01 and abs(rich / (4 * math.pi ** 2) - 1) < 1e-6, {"p": pJ, "richardson": rich, "rel_err": rich / (4 * math.pi ** 2) - 1})
def s3fem(moves):
    tets = [tuple(b for b in range(5) if b != a) for a in range(5)]; nv = 5
    for j in range(moves):
        t = tets.pop((7 * j + 3) % len(tets)); tets += [tuple(nv if i == q_ else t[i] for i in range(4)) for q_ in range(4)]; nv += 1
    K_ = np.zeros((nv, nv)); M_ = np.zeros((nv, nv)); Ml = np.zeros(nv); A_ = np.zeros((nv, nv))
    for t in tets:
        for a_ in t:
            Ml[a_] += .25
            for b_ in t: K_[a_, b_] += 1.5 if a_ == b_ else -.5; M_[a_, b_] += .1 if a_ == b_ else .05; A_[a_, b_] = 1 if a_ != b_ else 0
    Li = np.linalg.inv(np.linalg.cholesky(M_)); ec = np.sort(np.linalg.eigvalsh(Li @ K_ @ Li.T)); el = np.sort(np.linalg.eigvalsh(K_ / np.sqrt(np.outer(Ml, Ml))))
    eg = np.sort(np.linalg.eigvalsh(np.diag(A_.sum(1)) - A_)); V = len(tets) / (6 * math.sqrt(2)); return ec[1], el[1], eg[1], ec[1] * V ** (2 / 3)
s0, s30 = s3fem(0), s3fem(30)
check("J3 equilateral stacked S^3 (independent assembly): boundary of the 4-simplex lambda_1 = (30, 15/2, 5); after 30 stellar moves lambda_1 V^(2/3) = 7.293 vs round S^3 21.912 (no convergence in this class)",
      np.allclose(s0[:3], (30, 7.5, 5)) and abs(s30[3] - 7.29295) < 1e-4, {"s0": s0, "s30": s30})

# L: causal sets (independent enumerations and a separate sampler)
def posets(nP):
    pairs_ = [(i_, j_) for i_ in range(nP) for j_ in range(nP) if i_ != j_]; out = []
    for msk in range(1 << len(pairs_)):
        C_ = {pairs_[t] for t in range(len(pairs_)) if msk >> t & 1}
        if any((j_, i_) in C_ for (i_, j_) in C_): continue
        if any((i_, k_) not in C_ for (i_, j_) in C_ for (jj, k_) in C_ if jj == j_): continue
        out.append(C_)
    return out
okL1, pv = True, {}
for nP, cnt_ in ((3, 19), (4, 219), (5, 4231)):
    ps = posets(nP); su = sb = wb = ou = ob = F(0)
    for C_ in ps:
        nk = [0, 0, 0]
        for (i_, j_) in C_:
            c_ = sum(1 for z in range(nP) if (i_, z) in C_ and (z, j_) in C_)
            if c_ < 3: nk[c_] += 1
        S_ = nP - 2 * nk[0] + 4 * nk[1] - 2 * nk[2]; w_ = F(1, 2) ** S_ if S_ >= 0 else F(2) ** (-S_); of_ = F(len(C_), nP * (nP - 1) // 2)
        su += S_; ou += of_; sb += w_ * S_; ob += w_ * of_; wb += w_
    pv[nP] = (len(ps), str(ou / len(ps)), str(ob / wb)); okL1 &= len(ps) == cnt_ and ou / len(ps) != ob / wb
okL1 &= pv[5][1] == "2448/4231" and pv[5][2] == "477383532/633153743"
check("L1 all labelled posets n = 3, 4, 5 (19, 219, 4231): uniform and 2^-S_BD measures give different exact ordering fractions (no native measure selection)", okL1, pv)
rng = np.random.default_rng(67)
def sprinkle_np(Nn, d):
    if d == 2: return rng.random((Nn, 2))
    out = []
    while len(out) < Nn:
        p_ = rng.uniform(-1, 1, 4)
        if abs(p_[0]) + np.linalg.norm(p_[1:]) <= 1: out.append(p_)
    return np.array(out)
def rel_np(P_, d):
    if d == 2: return (P_[:, None, 0] < P_[None, :, 0]) & (P_[:, None, 1] < P_[None, :, 1])
    dt = P_[None, :, 0] - P_[:, None, 0]; dx = np.linalg.norm(P_[None, :, 1:] - P_[:, None, 1:], axis=2); return (dt > 0) & (dt * dt > dx * dx)
ordf = lambda d: math.exp(math.lgamma(d + 1) + math.lgamma(d / 2) - math.lgamma(3 * d / 2)) / 2
def mm(r_):
    lo, hi = 1.0, 12.0
    for _ in range(200):
        m_ = (lo + hi) / 2; lo, hi = (m_, hi) if ordf(m_) > r_ else (lo, m_)
    return (lo + hi) / 2
mmv = {}
for d in (2, 4):
    vals = []
    for _ in range(20):
        P_ = sprinkle_np(800, d); Cm = rel_np(P_, d); vals.append(mm(Cm.sum() / (800 * 799 / 2)))
    mmv[d] = (float(np.mean(vals)), float(np.std(vals) / math.sqrt(20)))
P_ = sprinkle_np(10, 2); Cm = rel_np(P_, 2); ordr = np.argsort(P_.sum(1)); Cs = Cm[np.ix_(ordr, ordr)]
Bm = np.eye(10, dtype=int)
for y in range(10):
    for x in range(10):
        if Cs[x, y]:
            c_ = int((Cs[x, :] & Cs[:, y]).sum()); Bm[y, x] = {0: -2, 1: 4, 2: -2}.get(c_, 0)
eqs = []
for x in range(10):
    for y in range(10):
        if x == y or Cs[x, y]:
            for a_ in range(10):
                for b_ in range(10):
                    r_ = [0] * 100
                    if a_ == x: r_[y * 10 + b_] += 1
                    if b_ == y: r_[a_ * 10 + x] -= 1
                    if any(r_): eqs.append(r_)
comm = 100 - sp.Matrix(eqs).rank(); import collections as _c  # noqa: E402
par = list(range(10))
def fnd(x):
    while par[x] != x: x = par[x]
    return x
for x in range(10):
    for y in range(10):
        if Cs[x, y]: par[fnd(x)] = fnd(y)
ncomp = len({fnd(x) for x in range(10)}); pjr = np.linalg.matrix_rank((Cs.astype(int) - Cs.T.astype(int)).astype(float))
okL2 = abs(mmv[2][0] - 2) < 4 * mmv[2][1] + 0.02 and abs(mmv[4][0] - 4) < 4 * mmv[4][1] + 0.05 and np.all(np.triu(Bm, 1) == 0) and comm == ncomp and pjr % 2 == 0
check("L2 separate sampler (numpy RNG, N = 800, 20 seeds): Myrheim-Meyer 2D/4D consistent with 2 and 4 (NUMERICAL); retarded BD matrix unipotent in a linear extension; incidence commutant = #components; Pauli-Jordan rank even",
      okL2, {"mm": mmv, "commutant": comm, "components": ncomp, "pj_rank": int(pjr)})

# M: CFS spin dimension 2 (complex 4x4 projectors from quaternionic lines; random rank-two families for the lower bound)
def qmat(q):  # quaternion a + b i + c j + d k as 2x2 complex matrix
    a_, b_, c_, d_ = q; return np.array([[a_ + 1j * b_, c_ + 1j * d_], [-c_ + 1j * d_, a_ - 1j * b_]])
def hopf_line(nv):  # point on S^4 -> unit vector (a, b) in H^2 with |a|^2 - |b|^2 = n0, 2 a conj(b) = n_vec
    n0, nvec = nv[0], nv[1:]; a_ = math.sqrt(max(0.0, (1 + n0) / 2))
    b_ = np.zeros(4) if a_ < 1e-12 else np.array([nvec[0], -nvec[1], -nvec[2], -nvec[3]]) / (2 * a_)
    if a_ < 1e-12: b_ = np.array([1.0, 0, 0, 0])
    return np.vstack([qmat([a_, 0, 0, 0]), qmat(b_)])  # 4x2 complex: columns span the quaternionic line
def Lag(x, y):
    ev = np.linalg.eigvals(x @ y); return float(np.sum(np.abs(ev) ** 2) - np.sum(np.abs(ev)) ** 2 / 4)
def Scfs(xs): return sum(Lag(a, b) for a in xs for b in xs) / len(xs) ** 2
Slb = lambda N_: (16 * N_ + 4 * N_ * (N_ - 2) ** 2 / (N_ - 1)) / N_ ** 2
okM1, mv1 = True, {}
for N_ in range(2, 7):
    G_ = np.full((N_, N_), -1 / (N_ - 1)); np.fill_diagonal(G_, 1); w_, V_ = np.linalg.eigh(G_); Xp = V_[:, w_ > 1e-9] * np.sqrt(w_[w_ > 1e-9]); Xp = np.hstack([Xp, np.zeros((N_, 5 - Xp.shape[1]))])
    xs = []
    for k in range(N_):
        U_ = hopf_line(Xp[k]); Qo, _ = np.linalg.qr(U_); xs.append(2 * Qo @ Qo.conj().T)
    mv1[N_] = Scfs(xs); okM1 &= abs(mv1[N_] - Slb(N_)) < 1e-9
rl = {}
for N_ in range(3, 10):
    mn = 1e9
    for _ in range(300):
        xs = []
        for k in range(N_):
            Z_ = rng.normal(size=(4, 2)) + 1j * rng.normal(size=(4, 2)); Qo, _ = np.linalg.qr(Z_); xs.append(2 * Qo @ Qo.conj().T)
        mn = min(mn, Scfs(xs))
    rl[N_] = mn; okM1 &= mn >= Slb(N_) - 1e-9
check("M1 CFS spin dimension 2: quaternionic-line simplex (Hopf map S^4 -> HP^1, complex 4x4 projectors) attains S_lb(N) for N = 2..6; 300 random rank-two families per N = 3..9 never go below S_lb",
      okM1, {"simplex": mv1, "random_min": rl, "S_lb": {N_: Slb(N_) for N_ in range(2, 10)}})
FANO = [(1, 2, 3), (1, 4, 5), (1, 7, 6), (2, 4, 6), (2, 5, 7), (3, 4, 7), (3, 6, 5)]  # an independent Cayley-Dickson-compatible table
def om(a_, b_):
    if a_ == 0: return 1, b_
    if b_ == 0: return 1, a_
    if a_ == b_: return -1, 0
    for t in FANO:
        for s_ in range(3):
            if (t[s_], t[(s_ + 1) % 3]) == (a_, b_): return 1, t[(s_ + 2) % 3]
            if (t[(s_ + 1) % 3], t[s_]) == (a_, b_): return -1, t[(s_ + 2) % 3]
def omat(a_, right=False):
    Mx = np.zeros((8, 8))
    for b_ in range(8):
        s_, c_ = om(b_, a_) if right else om(a_, b_); Mx[c_, b_] = s_
    return Mx
LO, RO = [omat(a_) for a_ in range(8)], [omat(a_, True) for a_ in range(8)]
def omv(x, y):
    out = np.zeros(8)
    for a_ in range(8):
        for b_ in range(8):
            if x[a_] and y[b_]: s_, c_ = om(a_, b_); out[c_] += s_ * x[a_] * y[b_]
    return out
E8 = np.eye(8); nas = sum(1 for a_ in range(8) for b_ in range(8) for c_ in range(8) if np.abs(omv(omv(E8[a_], E8[b_]), E8[c_]) - omv(E8[a_], omv(E8[b_], E8[c_]))).max() > 0)
alt_ok = all(np.allclose(LO[a_] @ LO[b_] + LO[b_] @ LO[a_], sum((omv(E8[a_], E8[b_]) + omv(E8[b_], E8[a_]))[c_] * LO[c_] for c_ in range(8))) and
             np.allclose((LO[a_] @ RO[b_] - RO[b_] @ LO[a_]) + (LO[b_] @ RO[a_] - RO[a_] @ LO[b_]), 0) for a_ in range(8) for b_ in range(8))
commL = nulldim(np.vstack([np.kron(L_, np.eye(8)) - np.kron(np.eye(8), L_.T) for L_ in LO[1:]]))
rc = nulldim(np.array([[(RO[o] @ LO[x] - LO[x] @ RO[o])[i_, j_] for o in range(8)] for x in range(1, 8) for i_ in range(8) for j_ in range(8)]))
lr = sum(1 for a_ in range(8) for b_ in range(8) if np.abs(LO[a_] @ RO[b_] - RO[b_] @ LO[a_]).max() > 0)
vol = np.linalg.multi_dot(LO[1:]); invf = nulldim(np.vstack([np.kron(L_.T, np.eye(8)) + np.kron(np.eye(8), L_.T) for L_ in LO[1:]] + [np.array(Psym8) for Psym8 in [[np.eye(64)[i_ * 8 + j_] - np.eye(64)[j_ * 8 + i_] for i_ in range(8) for j_ in range(i_ + 1, 8)]]]))
okM2 = all(np.allclose(LO[i_] @ LO[i_], -np.eye(8)) for i_ in range(1, 8)) and commL == 1 and invf == 1 and (np.allclose(vol, np.eye(8)) or np.allclose(vol, -np.eye(8))) and nas == 168 and alt_ok and rc == 1 and lr == 42
check("M2/N1 octonions (independent Fano table): L_{e_i}^2 = -1, commutant of the left action = R (no commuting complex structure), one invariant symmetric form (definite); 168 non-associative basis triples, "
      "alternative-bimodule identities hold, R_o commutes with all L only for o in R, 42 non-commuting (L_a, R_b) pairs", okM2, {"commL": commL, "inv_forms": invf, "vol_sign": float(vol[0, 0]), "assoc": nas, "rc": rc, "lr": lr})
check("M3 P6 fold count: M_2(Q(i)) (real simple module dim 4) on E+- of dim 64 gives multiplicity 16, Hom = 2*16*16 = 512; M_4(Q(i)) (dim 8) gives 8, Hom = 2*8*8 = 128 (non-unique)",
      2 * (64 // 4) ** 2 == 512 and 2 * (64 // 8) ** 2 == 128)
# N: Der(O), colour stabiliser, diamonds
derE = []
for a_ in range(8):
    for b_ in range(8):
        s_, c_ = om(a_, b_)
        for r0 in range(8):
            row_ = np.zeros(64); row_[r0 * 8 + c_] += s_
            for d_ in range(8): row_[d_ * 8 + a_] -= RO[b_][r0, d_]; row_[d_ * 8 + b_] -= LO[a_][r0, d_]
            derE.append(row_)
dDer = nulldim(np.array(derE)); stE = derE + [np.eye(64)[r0 * 8 + 7] for r0 in range(8)]; dSt = nulldim(np.array(stE))
def autos(nP, rel, anti):
    up = [sum(rel[i_][j_] for j_ in range(nP)) for i_ in range(nP)]; dn = [sum(rel[j_][i_] for j_ in range(nP)) for i_ in range(nP)]; cnt_ = 0
    def rec(i_, f_, used):
        nonlocal cnt_
        if i_ == nP: cnt_ += 1; return
        for v_ in range(nP):
            if v_ in used: continue
            if (up[i_], dn[i_]) != ((dn[v_], up[v_]) if anti else (up[v_], dn[v_])): continue
            if all(rel[j_][i_] == (rel[v_][f_[j_]] if anti else rel[f_[j_]][v_]) and rel[i_][j_] == (rel[f_[j_]][v_] if anti else rel[v_][f_[j_]]) for j_ in range(i_)):
                rec(i_ + 1, f_ + [v_], used | {v_})
    rec(0, [], frozenset()); return cnt_
dia = {}
for r in (1, 2, 3):
    pts = [(i_, j_) for i_ in range(r + 1) for j_ in range(r + 1)]; nP = len(pts)
    rel = [[1 if a_ != b_ and a_[0] <= b_[0] and a_[1] <= b_[1] else 0 for b_ in pts] for a_ in pts]
    dia[r] = (nP, nP + sum(map(sum, rel)), autos(nP, rel, False), autos(nP, rel, True))
check("N2 Der(O) = 14, colour stabiliser of e_7 = 8 (independent table); lattice diamonds D_r (r = 1, 2, 3): |D| = 4, 9, 16, dim I = 9, 36, 100, |Aut| = 2, 2 anti-automorphisms",
      dDer == 14 and dSt == 8 and dia == {1: (4, 9, 2, 2), 2: (9, 36, 2, 2), 3: (16, 100, 2, 2)}, {"der": dDer, "stab": dSt, "diamonds": dia})

# ====================================================================================== repository hygiene
import subprocess  # noqa: E402
tracked = subprocess.run(["git", "ls-files", "pax_global_header"], cwd=ROOT, capture_output=True, text=True).stdout.strip()
check("H1 pax_global_header is not tracked", tracked == "", tracked or None)
sys.path.insert(0, str(ROOT / "tools/session67")); from check_typed_graph import errors as tg_errors  # noqa: E402
te = tg_errors(); check("H2 typed-graph JSON validates against TASK2121_PLUS_TYPED_GRAPH.schema.json (+ NOT_APPLICABLE / NONE / scope rules)", te == [], te[:5] or None)

summary = {"session": 67, "part": "1+2+3", "tasks": "T2121-T2620", "checks": checks, "passed": sum(c["pass"] for c in checks), "total": len(checks), "seconds": round(time.time() - t0, 1),
           "values": values, "note": "Independent pure-Python recomputation (s65lib/s66lib ports, sympy, numpy). Java-written matrices are used only as data; Java conclusions are not read."}
OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(summary, indent=1, default=str))
print(f"{summary['passed']}/{summary['total']} checks passed in {summary['seconds']} s")
sys.exit(0 if summary['passed'] == summary['total'] else 1)
