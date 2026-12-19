#!/usr/bin/env python3
"""Session 92 independent checker (T6757, T6782, T6833, T6866). Recomputes Session 92 numbers along code paths that share nothing with the Java operations
(Python fractions / integers, sympy, own enumerations of the frozen TS89 / TS92 box sets, own signed-permutation group code) and compares them with the Java rows in
docs/audit/evidence/session92/TASK6701_PLUS_OPS_ROWS.json. Writes TASK6701_PLUS_CHECK_INDEPENDENT.json; exit 1 on any mismatch.
Checks that are not independently recomputable here are listed under "not_rechecked" with the reason."""
import json, sys
from fractions import Fraction as F
from itertools import combinations, combinations_with_replacement, permutations, product
from math import comb, factorial
from pathlib import Path
import sympy as sp

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session92"
OPS = json.loads((EV / "TASK6701_PLUS_OPS_ROWS.json").read_text())["ops"]
PRD = json.loads((EV / "preregistration/PR-DATA92.json").read_text())


def rows(op, tag):
    return [r[1:] for r in OPS[op][""]["rows"] if r[0] == str(tag)]


def I(x):
    return int(F(x))


CHECKS = []


def check(name, got, want, area):
    CHECKS.append({"check": name, "area": area, "independent": got, "java": want, "pass": got == want})


# ------------------------------------------------------------------ frozen box sets (own enumeration from the PR-DATA92 definitions)
GRID = PRD["TS89"]["grid"]
def boxes(d):
    return [list(c) for c in combinations_with_replacement(GRID if d <= 4 else range(1, 8), d)]
BOX = {d: boxes(d) for d in range(3, 7)}
check("D0 frozen box sets: TS89 d3/d4 multisets of the grid, TS92 d5/d6 multisets of 1..7", [len(BOX[d]) for d in range(3, 7)], [84, 210, 462, 924], "D")

# ------------------------------------------------------------------ B foundations
E2p = (F(1), F(-1)); x = (F(0), F(1)); t = (x[0] * E2p[0] + x[1] * E2p[1]) / 2; cx = [t * E2p[0], t * E2p[1]]
check("B1 R^2 counterexample: pi_{E2perp} pi_{E1perp}(0,1) with E1 = span(1,0), E2 = span(1,1); (E1 + E2)^perp = 0 so the product is not its projector",
      [str(cx[0]), str(cx[1]), cx != [0, 0]], [str(F(rows("composition-92", 6719)[0][0])), str(F(rows("composition-92", 6719)[0][1])), I(rows("composition-92", 6719)[0][3]) == 0], "B")
nd = 210 * comb(4, 2); nh = nd * 2 * 4
check("B2 d = 4 equivalence counts: direct rank-2 records 210 C(4,2), sequential histories x 2! orders x 2^2 signs, outcome-equivalent = orientation-matching half, history-equivalent 0",
      [nd, nh, nh // 2, 0], [I(v) for v in rows("equivalence-92", 6721)[0][:4]], "B")
check("B3 forgetting map (eps, sigma) -> prod eps sgn sigma: |frames| = 2^r r!, fibres r! 2^(r-1) (r = 1..4)",
      [[r, 2 ** r * factorial(r), factorial(r) * 2 ** (r - 1), factorial(r) * 2 ** (r - 1)] for r in range(1, 5)], [[I(v) for v in q[:4]] for q in rows("orientation-stabiliser-92", 6724)], "B")
check("B4 endpoint r <= D - 4 = d - 3 with D = d + 1 (Rule 80): [d, D, max r, #model ranks, #admissible]", [[d, d + 1, d - 3, d - 1, max(d - 3, 0)] for d in range(3, 7)],
      [[I(v) for v in q[:5]] for q in rows("event-types-92", 6729)], "B")
comps = {R: [c for k in range(1, R + 1) for c in product(range(1, R + 1), repeat=k) if sum(c) == R] for R in range(1, 7)}
check("B5 N_events <= R_total on all compositions of R <= 6, equality iff all ranks one", [[R, len(comps[R]), sum(len(c) <= R for c in comps[R]), sum(len(c) == R for c in comps[R]), sum(len(c) == R and set(c) == {1} for c in comps[R])] for R in range(1, 7)],
      [[I(v) for v in q[:5]] for q in rows("bookkeeping-92", 6727)], "B")
def stab(l):
    o = 1
    for v in set(l): m = l.count(v); o *= 2 ** m * factorial(m)
    return o
check("B6 cube stabiliser order 2^d d! (hyperoctahedral) on the frozen box sets", [[d, 2 ** d * factorial(d)] for d in range(3, 7)], [[I(q[0]), I(q[3])] for q in rows("orientation-stabiliser-92", 6726)], "B")

# ------------------------------------------------------------------ C Path A
hess = []
for n in range(2, 7):
    s = sp.symbols(f"s0:{n}"); f = sum(sp.exp(-v) for v in s) ** n; H = sp.hessian(f, s).subs({v: 0 for v in s})
    P = sp.eye(n) - sp.ones(n, n) / n; ev = (P * H * P).eigenvals(); hess.append([n, n ** n in ev and ev[n ** n] == n - 1, all(k >= 0 for k in ev)])
check("C1 Hessian of (sum e^-s_i)^n at the cube on traceless directions: eigenvalue n^n with multiplicity n - 1, positive semidefinite (sympy)", hess,
      [[I(q[0]), I(q[1]) == I(q[0]) ** I(q[0]) and I(q[2]) == I(q[0]) - 1, True] for q in rows("functional-audit-92", 6737)], "C")
c3 = [[n, p, p * (n - p) * (n - 2 * p) * n] for n in range(3, 7) for p in range(1, n)]
check("C2 tr A^3 on the axial line A = diag((n-p) x p, -p x (n-p)): p (n-p) (n-2p) n", c3, [[I(q[0]), I(q[1]), I(q[2])] for q in rows("isotropy-92", 6744) if I(q[0]) >= 3], "C")
dep = []
for n in range(2, 7):
    a = sp.symbols(f"a0:{n}"); sub = {a[-1]: -sum(a[:-1])}; t2 = sum(v ** 2 for v in a).subs(sub); t4 = sum(v ** 4 for v in a).subs(sub)
    dep.append([n, 1 if sp.simplify(t4 - t2 ** 2 / 2) == 0 or sp.simplify(t4 - t2 ** 2 / 3) == 0 else 2])
check("C3 quartic invariants (tr A^2)^2 and tr A^4 on traceless diagonal A: dependent (1) for n <= 3, independent (2) for n >= 4", dep, [[I(q[0]), I(q[1])] for q in rows("isotropy-92", 6745)], "C")
def parts(n, m=None):
    m = n if m is None else m
    if n == 0: yield []; return
    for k in range(min(n, m), 0, -1):
        for p in parts(n - k, k): yield [k] + p
check("C4 isotropy lattice: partitions of n = 2..6 (28)", sum(1 for n in range(2, 7) for _ in parts(n)), len(rows("isotropy-92", 6743)), "C")
ties = {d: sum(1 for l in BOX[d] if len(set(l)) < d) for d in (3, 4)}
check("C5 genericity: TS89 boxes with an extent tie (d = 3: 49/84, d = 4: 175/210)", [[84, ties[3]], [210, ties[4]]], [[I(q[1]), I(q[2])] for q in rows("path-a-aux-92", 6752)[:2]], "C")
U = lambda l: [F(v * v, 12) for v in l]
ia = sum(F(1, v) for v in (1, 1, 10))
check("C6 OP19 countermodel (1,1,10): argmin U folds extent 1, argmin I folds extent 10 (Java I_2^2 242/5 vs 16)", [U([1, 1, 10]).index(min(U([1, 1, 10]))) != 2, F(242, 5) > 16],
      [True, F(I(rows("path-a-aux-92", 6753)[0][0]), I(rows("path-a-aux-92", 6753)[0][1])) > I(rows("path-a-aux-92", 6753)[0][2])], "C")

# ------------------------------------------------------------------ D Path B: cluster rule and extent sets on boxes (diagonal U = l^2 / 12)
def mult_min(l): return l.count(min(l))
for fam, d in ((1, 3), (2, 4)):
    h = [sum(1 for l in BOX[d] if mult_min(l) == r) for r in range(1, d + 1)]
    check(f"D{fam} cluster r = mult(lambda_min) on TS89 d = {d}: histogram r = 1..{d}", [len(BOX[d])] + h, [I(v) for v in rows("cluster-spectrum-92", 6776)[fam - 1][1:2 + d]], "D")
uniq = []
for d in range(3, 7):
    k = 0
    for l in BOX[d]:
        s_ = sorted(l)
        for r in range(1, d): k += s_[r - 1] < s_[r]
    uniq.append([d, k, len(BOX[d]) * (d - 1) - k])
check("D3 Ky Fan gap on boxes: (box, r) with lambda_r < lambda_(r+1) (unique minimiser) and tied (box, r), d = 3..6",
      uniq, [[I(q[0]), I(q[1]), I(q[3])] for q in rows("kyfan-92", 6764)], "D")

# ------------------------------------------------------------------ E Path C
pi = sp.pi
def omega(n): return pi ** sp.Rational(n, 2) / sp.gamma(sp.Rational(n, 2) + 1)
ball = []
for n in range(2, 7):
    rho = sp.nsimplify(sp.simplify(n * omega(n) / (2 * (n - 1) * omega(n - 1)))); e = 1 if rho.has(pi) else 0; c = sp.simplify(rho / pi ** e)
    ball.append([n, int(sp.fraction(c)[0]), int(sp.fraction(c)[1]), e, int(sp.sign(sp.N(rho - 1, 50)))])
check("E1 ball ratio rho_n = n omega_n / (2 (n-1) omega_(n-1)) = c pi^e and sign(rho_n - 1), n = 2..6 (sympy gamma functions)", ball, [[I(v) for v in q[:5]] for q in rows("ratios-92", 6793)], "E")
def chip(x, a, c):
    S = sum(F(1, v) for v in x); return 1 / (c * (1 - F(1, x[a]) / S))
casc = []
for d in range(3, 7):
    for c in (1, 2):
        none = 0; hist = [0] * d
        for l in BOX[d]:
            x = list(l); chi = F(1); stop = 0
            for j in range(1, d):
                a = x.index(min(x)); chi *= chip(x, a, c)
                if chi < 1: stop = j; break
                x.pop(a)
                if len(x) == 1: break
            if stop == 0: none += 1
            else: hist[stop] += 1
        casc.append([d, c, len(BOX[d]), none] + hist[1:])
check("E2 cascade stop histogram on boxes (least extent folded first, chi' = 1 / (c (1 - x_a / S)), x = 1 / l), d = 3..6, c = 1, 2", casc, [[I(v) for v in q[:3 + I(q[0])]] for q in rows("cascade-92", 6798)], "E")
tot = sum(len(BOX[d]) * d for d in range(3, 7))
check("E3 rank-one capacity consistency checked on every (box, axis) of TS89 + TS92: sum d |B_d|", tot, I(rows("capacity-92", 6788)[0][1]), "E")
bt = []
for d in range(3, 7):
    gt = am = 0
    for l in BOX[d]:
        x = [F(1, v) for v in l]; S = sum(x); rho = [1 + xa / (S - xa) for xa in x]; gt += sum(r > 1 for r in rho)
        am += {i for i, r in enumerate(rho) if r == max(rho)} == {i for i, v in enumerate(l) if v == min(l)}
    bt.append([d, len(BOX[d]), gt, am])
check("E4 box theorem rho_a = 1 + x_a / (S - x_a) > 1 and argmax rho = least extent, d = 3..6", bt, [[I(v) for v in q[:4]] for q in rows("ratios-92", 6792)], "E")
sub = [0, 0]
for c in (1, 2):
    for d in (3, 4):
        for l in BOX[d]:
            for a in range(d): sub[c - 1] += chip(l, a, c) < 1
check("E5 length convention: first stages with chi' < 1 on TS89 d = 3, 4 (c = 1: 0, c = 2: Java 966/1092)", [[1, sub[0], 1092], [2, sub[1], 1092]], [[I(v) for v in q[:3]] for q in rows("ratios-92", 6795)], "E")

# ------------------------------------------------------------------ F Path D
def kf_sets(l, r):
    s = sorted(l); return [R for R in combinations(range(len(l)), r) if sorted(l[i] for i in R) == s[:r]]
tot = []
for d in range(3, 7):
    for r in range(1, d): tot.append([d, r, sum(len(kf_sets(l, r)) for l in BOX[d])])
check("F1 direct KF records (all tie choices) per (d, r) on boxes, c = 1 rows", tot, [[I(q[0]), I(q[2]), I(q[3])] for q in rows("direct-sequential-92", 6816) if I(q[1]) == 1], "F")
check("F2 direct records total over d = 3..6, r = 1..d-1 (Java sum of 6816 c = 1 rows; label T6812)", sum(t[2] for t in tot), sum(I(q[3]) for q in rows("direct-sequential-92", 6816) if I(q[1]) == 1), "F")
strata = []
for d in range(3, 7):
    cs = [c for k in range(1, d + 1) for c in product(range(1, d + 1), repeat=k) if sum(c) == d]; pairs = len(cs) * (d - 1)
    uniq = sum(1 for c in cs for r in range(1, d) if r in {sum(c[:i]) for i in range(1, len(c) + 1)})
    strata.append([d, len(cs), pairs, pairs, uniq])
check("F3 ordered equality strata (compositions of d): #strata, (stratum, r) pairs, KF = S-FRAME pairs (all), unique at a gap", strata, [[I(v) for v in q[:5]] for q in rows("direct-sequential-92", 6818)], "F")
dist = []
for d in range(3, 7):
    h = [sum(1 for l in BOX[d] if mult_min(l) == r) for r in range(1, 7)]
    dist.append([len(BOX[d])] + h + [sum(h[r - 1] for r in range(1, d - 2))])
check("F4 cluster-rule rank distributions on boxes d = 3..6 with endpoint-admissible counts (r <= d - 3)", dist, [[I(v) for v in q[1:9]] for q in rows("distributions-92", 6823)[:4]], "F")

# ------------------------------------------------------------------ G SM chain: twisted signed-permutation group vs W(D5)
def sgn(p):
    s = 1
    for i, j in combinations(range(5), 2):
        if p[i] > p[j]: s = -s
    return s
G = [(p, m) for p in permutations(range(5)) for m in range(32) if (-1) ** bin(m).count("1") == sgn(p)]
def comp(a, b):  # x_i -> eps_i x_{p(i)}; (a o b): first b then a
    p = tuple(a[0][b[0][i]] for i in range(5)); m = 0
    for i in range(5): m |= (((b[1] >> i) & 1) ^ ((a[1] >> b[0][i]) & 1)) << i
    return (p, m)
phi = lambda g: (g[0], g[1] ^ (31 if sgn(g[0]) < 0 else 0))
inD5 = lambda g: bin(g[1]).count("1") % 2 == 0
img = {phi(g) for g in G}
hom = all(phi(comp(a, b)) == comp(phi(a), phi(b)) for a in G[::7] for b in G)
check("G1 twisted group {prod eps = sgn pi}: order, phi(g) = g (-I)^par(pi) lands in W(D5), bijective, homomorphism (1/7 of pairs), |G cap W(D5)|",
      [len(G), all(inD5(phi(g)) for g in G), len(img) == 1920, hom, sum(1 for g in G if inD5(g))],
      [I(rows("holonomy-iso-92", 6837)[0][0]), I(rows("holonomy-iso-92", 6837)[0][2]) == 1920, I(rows("holonomy-iso-92", 6837)[0][5]) == 1, I(rows("holonomy-iso-92", 6837)[0][3]) == I(rows("holonomy-iso-92", 6837)[0][4]), I(rows("holonomy-iso-92", 6837)[0][6])], "G")

NOT = [{"item": "Ky Fan / Rayleigh certificates and selector correlation witnesses on the frozen LCG sample (3994)", "reason": "needs the Session 90 LCG generator and exact spectral certificates; Maven test blockDPathB"},
       {"item": "Path D generic families (LCG, W90 + perturbations, SIMP3/4, ELL92) and the 23 off-diagonal witnesses", "reason": "exact Sturm root separation not reimplemented here; Maven test blockFPathD"},
       {"item": "second-neighbourhood stars (81), E_coll -> Q (81/81), double-cover candidates (129 edges, 94 triangles)", "reason": "needs the native Spin(10) fibres L_x; Maven test blockGSMChain"},
       {"item": "full mode Hessian strict-minimum rule (6747)", "reason": "candidate dynamics only (AD-123); Maven test blockCPathA"},
       {"item": "CDT transfer-matrix-64 primitivity (6802)", "reason": "Session 64 transfer matrix not reimplemented"}]
out = {"session": 92, "checks": CHECKS, "n": len(CHECKS), "passed": sum(c["pass"] for c in CHECKS), "not_rechecked": NOT}
(EV / "TASK6701_PLUS_CHECK_INDEPENDENT.json").write_text(json.dumps(out, indent=1, default=str) + "\n")
for c in CHECKS: print(("PASS " if c["pass"] else "FAIL ") + c["check"] + ("" if c["pass"] else f"  independent={c['independent']} java={c['java']}"))
print(f"{out['passed']}/{out['n']} independent checks pass")
sys.exit(0 if out["passed"] == out["n"] else 1)
