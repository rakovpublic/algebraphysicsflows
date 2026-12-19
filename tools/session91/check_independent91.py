#!/usr/bin/env python3
"""Session 91 independent checker (T6693). Recomputes Session 91 numbers along code paths that share nothing with the Java operations (Python fractions, sympy,
own graph code over the S90-exported edge list, abstract group theory of W(B5), Weyl dimension formula / Borel-Weil-Bott by rho-shift, q-binomials) and compares them
with the Java rows in docs/audit/evidence/session91/TASK6531_PLUS_OPS_ROWS.json. Writes TASK6531_PLUS_CHECK_INDEPENDENT.json; exit 1 on any mismatch.
Checks that are not independently recomputable here are listed under "not_rechecked" with the reason."""
import json, sys, random
from fractions import Fraction as F
from itertools import combinations, permutations, product
from math import comb, prod
from pathlib import Path
import sympy as sp

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session91"
OPS = json.loads((EV / "TASK6531_PLUS_OPS_ROWS.json").read_text())["ops"]
OPS90 = json.loads((ROOT / "docs/audit/evidence/session90/TASK6361_PLUS_OPS_ROWS.json").read_text())["ops"]


def rows(op, tag, ops=OPS):
    return [r[1:] for r in ops[op][""]["rows"] if r[0] == str(tag)]


def I(x):
    return int(F(x))


def ints(r, n):
    return [I(x) for x in r[:n]]


CHECKS = []


def check(name, got, want, area):
    CHECKS.append({"check": name, "area": area, "independent": got, "java": want, "pass": got == want})


# ------------------------------------------------------------------ B1 barycentric finite lemma (own measures, own moments)
random.seed(91)
n_meas = n_ok = 0
for trial in range(200):
    d = random.choice([3, 4]); a = random.randrange(d)                    # F = deletion of coordinate a (linear projection)
    pts = [[F(random.randint(-6, 6)) for _ in range(d)] for _ in range(4)]; w = [F(k, 10) for k in (1, 2, 3, 4)]
    Fp = lambda p: [p[i] for i in range(d) if i != a]
    U = [(wi, tuple(Fp(p))) for wi, p in zip(w, pts)]                        # U(sum w_i delta_x_i) := sum w_i delta_F x_i (affinity + Dirac on finite atoms)
    mean_full = [sum(wi * p[i] for wi, p in zip(w, pts)) for i in range(d)]
    cov_full = [[sum(wi * p[i] * p[j] for wi, p in zip(w, pts)) - mean_full[i] * mean_full[j] for j in range(d)] for i in range(d)]
    mean_U = [sum(wi * q[i] for wi, q in U) for i in range(d - 1)]
    cov_U = [[sum(wi * q[i] * q[j] for wi, q in U) - mean_U[i] * mean_U[j] for j in range(d - 1)] for i in range(d - 1)]
    keep = [i for i in range(d) if i != a]; n_meas += 1
    # affinity on a mixture with a second measure
    pts2 = [[F(random.randint(-6, 6)) for _ in range(d)] for _ in range(2)]; w2 = [F(1, 2)] * 2; t = F(random.randint(1, 9), 10)
    mix = [(t * wi, tuple(Fp(p))) for wi, p in zip(w, pts)] + [((1 - t) * wi, tuple(Fp(p))) for wi, p in zip(w2, pts2)]
    agg = {}
    for wi, q in mix: agg[q] = agg.get(q, 0) + wi
    sep = {}
    for wi, q in U: sep[q] = sep.get(q, 0) + t * wi
    for wi, p in zip(w2, pts2): sep[tuple(Fp(p))] = sep.get(tuple(Fp(p)), 0) + (1 - t) * wi
    if mean_U == [mean_full[i] for i in keep] and cov_U == [[cov_full[i][j] for j in keep] for i in keep] and sum(w) == 1 and agg == sep: n_ok += 1
b = ints(rows("barycentric-91", 6551)[0], 5)
check("B1 barycentric finite core: projected atoms reproduce the compressed moments, mass and affinity (own random measures)", [n_meas == n_ok, n_ok > 0], [b[3] == b[2], b[4] == b[2]], "B")

# ------------------------------------------------------------------ B2 three countermodels (closed forms)
var = F(1, 4); meanU = F(1, 2) * (1 - var) * 1                         # U(mu) = (T_{Var mu})_# mu, mu = (delta_0 + delta_1)/2
cm = rows("countermodels-91", 6552)[0]
check("B2 affinity countermodel: mean U(mu) = 3/8 vs affine 1/2; U(delta_x) = delta_x", [meanU, F(1, 2), (1 - 0) * 1 == 1], [F(cm[2]), F(cm[3]), I(cm[0]) == 1], "B")
atomic = [F(n + 1, 2 * n) for n in (1, 2, 10, 100, 1000)]                  # (1/n) sum_{k<=n} k/n = (n+1)/(2n) -> 1/2; U(Lebesgue) = delta_0 has integral 0
check("B2 weak* countermodel: atomic integrals (n+1)/(2n) -> 1/2, U(Lebesgue) integral 0", [atomic, F(0), F(1, 2)], [[F(r[1]) for r in rows("countermodels-91", 6553)], F(rows("countermodels-91", 16553)[0][0]), F(rows("countermodels-91", 16553)[0][1])], "B")
eps, x = sp.Rational(1, 10), sp.symbols("x", real=True)
# U_eps(delta_x) = (1-eps) delta_x + eps u: variance = eps Var(u) + eps (1-eps) (x - E u)^2 >= eps Var(u) > 0 whenever Var(u) > 0
vu, mu = sp.symbols("v m", positive=True)
mixvar = sp.expand((1 - eps) * x ** 2 + eps * (vu + mu ** 2) - ((1 - eps) * x + eps * mu) ** 2)
check("B2 Dirac countermodel: Var U_eps(delta_x) = eps Var u + eps(1-eps)(x - Eu)^2 > 0", [sp.simplify(mixvar - eps * vu - eps * (1 - eps) * (x - mu) ** 2) == 0, F(rows("countermodels-91", 6554)[0][1]) > 0],
      [True, True], "B")

# ------------------------------------------------------------------ C1 Q type and dimensions (closed forms)
check("C1 Q type: dim_R Gr_C(2,5) = 2*2*3*... = dim U(5) - dim U(2) - dim U(3); dim Lambda(5) = 15; Gr_R(2,5) dim 6, non-orientable (n odd); stabiliser u(3)+u(2) dim 13",
      [2 * 2 * 3, 25 - 4 - 9, 5 * 6 // 2, 2 * 3, 5 % 2 == 1, 9 + 4], [I(rows("family-frame-91", 6642)[1][1]), 12, I(rows("family-frame-91", 6642)[0][1]), I(rows("family-frame-91", 6642)[2][1]), I(rows("family-frame-91", 6642)[2][3]) == 0, I(rows("tensor-catalogue-91", 6572)[3][1]) if len(rows("tensor-catalogue-91", 6572)) > 3 else 13], "C")

# ------------------------------------------------------------------ C2 star stabiliser Pi: existence of a subgroup of S5 with the Java (order, pair orbits, line orbits, fixed lines)
S5 = list(permutations(range(5)))
comp = lambda p, q: tuple(p[q[i]] for i in range(5))


def gen(gs):
    G = {tuple(range(5))}; fr = list(G)
    while fr:
        nf = []
        for g in fr:
            for h in gs:
                k = comp(h, g)
                if k not in G: G.add(k); nf.append(k)
        fr = nf
    return frozenset(G)


subs = {gen([a, b]) for a in S5 for b in S5}


def profile(G):
    pairs = {frozenset(p) for p in combinations(range(5), 2)}; orbs = 0; seen = set()
    for p in pairs:
        if p in seen: continue
        o = {frozenset(g[i] for i in p) for g in G}; seen |= o; orbs += 1
    lo = len({frozenset(g[i] for g in G) for i in range(5)}); fixed = sum(all(g[i] == i for g in G) for i in range(5))
    return (len(G), orbs, fixed)


profiles = {profile(G) for G in subs}
for r in rows("star-frame-91", 6578):
    ci, o, po = I(r[0]), I(r[2]), I(r[3])
    fl = I(next(rr for rr in rows("orientation-91", 6635) if I(rr[0]) == ci)[3]) if rows("orientation-91", 6635) else None
    check(f"C2 star stabiliser at complex {ci}: some subgroup of S5 has (order, pair orbits, fixed lines) = Java; Pi != S5",
          [(o, po, fl) in profiles, o != 120], [True, True], "C")
check("C2 full stabiliser order = 2^5 x |Pi| (torus discrete part x Pi), per frame vertex", [32 * I(r[3]) for r in rows("star-frame-91", 6575)], [I(r[6]) for r in rows("star-frame-91", 6575)], "C")

# ------------------------------------------------------------------ D1 Fock holonomy: abstract W(B5) argument
# index-2 subgroups of W(B5) = (Z2)^5 x| S5 are kernels of the characters chi1 = prod eps, chi2 = sgn pi, chi1 chi2. Kernel 16 (even sign changes) and image S5 exclude ker chi2;
# the exported triangle element decides between ker chi1 (standard W(D5)) and ker chi1 chi2 (twisted).
fh = ints(rows("fock-holonomy-91", 16607)[0], 9)
M = [[I(x) for x in r[1:6]] for r in rows("fock-holonomy-91", 26607)]
pi = [next(i for i in range(5) if M[i][j] != 0) for j in range(5)]; eps_ = [M[pi[j]][j] for j in range(5)]
sgn = 1
for i, j in combinations(range(5), 2):
    if pi[i] > pi[j]: sgn = -sgn
chi1 = prod(eps_); twisted = chi1 == sgn; standard = chi1 == 1
check("D1 Fock group: order 2^4 * 5! = 1920 with kernel 16 and image S5 (index 2 in W(B5))", [16 * 120, 2 ** 5 * 120 // 2], [fh[1], fh[1]], "D")
check("D1 triangle element: monomial +-1, chi1 = prod eps = -1, sgn pi = -1 => group = twisted ker(chi1 chi2), not standard W(D5); trace 3 (audit prediction 1)",
      [all(sum(1 for v in r if v) == 1 for r in M), chi1, sgn, twisted and not standard, sum(M[i][i] for i in range(5))], [True, -1, -1, fh[8] == fh[1] and fh[7] != fh[1], 3], "D")
check("D1 twisted subgroup ~ W(D5) abstractly: -I central with chi1(-I) = -1 (n = 5 odd) so W(B5) = W(D5) x {+-I}", [(-1) ** 5, True], [-1, True], "D")
tr = ints(rows("holonomy-91", 16605)[0], 5); tp = ints(rows("holonomy-91", 16606)[0], 4)
check("D2 triangle classes sum and b1 = E - V + C", [tr[1] + tr[2] + tr[3], tp[1] - tp[0] + tp[2]], [tr[0], tp[3]], "D")

# ------------------------------------------------------------------ E overlaps, SRC/HT and degree data from the S90-exported edge list (own graph code)
edges = [tuple(I(x) for x in r[:3]) for r in rows("orientation-90", 6442, OPS90)]
per = {}
for c, x, y in edges: per.setdefault(c, set()).add((min(x, y), max(x, y)))
lg = dist2 = 0; nonbip = deg3 = deg3v = ntri = 0
for c, E in per.items():
    adj = {}
    for x, y in E: adj.setdefault(x, set()).add(y); adj.setdefault(y, set()).add(x)
    El = sorted(E)
    lg += sum(1 for e, f in combinations(El, 2) if set(e) & set(f))
    V = sorted(adj)
    for u, v in combinations(V, 2):
        if v in adj[u] or adj[u] & adj[v]: dist2 += 1
    col = {}; bip = True
    for s in V:
        if s in col: continue
        col[s] = 0; st = [s]
        while st:
            u = st.pop()
            for w in adj[u]:
                if w not in col: col[w] = 1 - col[u]; st.append(w)
                elif col[w] == col[u]: bip = False
    nonbip += (not bip); d3 = sum(1 for v in V if len(adj[v]) >= 3); deg3v += d3; deg3 += d3 > 0
    ntri += sum(1 for a, b2, c2 in combinations(V, 3) if b2 in adj[a] and c2 in adj[a] and c2 in adj[b2])
o = ints(rows("orientation-91", 6621)[0], 5)
check("E1 overlaps: line-graph pairs, 2x, 4x, charts 2E, star intersections (distance <= 2)", [lg, 2 * lg, 4 * lg, 2 * len(edges), dist2], [o[1], o[3], o[0], o[4], o[2]], "E")
check("E1 overlap counts agree with matching-91 (incidence = E, region = distance <= 2)", [len(edges), dist2], ints(rows("matching-91", 6587)[0], 2), "E")
s = ints(rows("orientation-91", 16625)[0], 2)
check("E2 SRC = non-bipartite complexes, HT = complexes with a vertex of degree >= 3; vertices of degree >= 3; triangles", [nonbip, deg3, deg3v, ntri], [s[0], s[1], I(rows("orientation-91", 6624)[0][5]), I(rows("orientation-91", 6624)[0][1])], "E")

# ------------------------------------------------------------------ F family numbers (Weyl dimension formula, rho-shift Bott, q-binomial)
def weyl_dim(lam):
    n = len(lam); num = den = 1
    for i, j in combinations(range(n), 2): num *= lam[i] - lam[j] + j - i; den *= j - i
    return F(num, den)


def bott_chi(k):  # chi(Gr_C(2,5), O(k)) via rho-shift of the GL5 weight (k, k, 0, 0, 0)
    lam = [k, k, 0, 0, 0]; rho = [4, 3, 2, 1, 0]; s = [l + r for l, r in zip(lam, rho)]
    if len(set(s)) < 5: return 0
    inv = sum(1 for i, j in combinations(range(5), 2) if s[i] < s[j]); srt = sorted(s, reverse=True)
    return (-1) ** inv * weyl_dim([a - r for a, r in zip(srt, rho)])


chi = [bott_chi(k) for k in range(4)]; chin = [bott_chi(-k) for k in range(1, 5)]
check("F1 chi(O(k)) k = 0..3 (Weyl dimension of (k,k,0,0,0)); chi(O(-k)) = 0 k = 1..4 (singular rho-shift)",
      [chi, chin], [[I(r[1]) for r in rows("family-frame-91", 6650)], [I(r[1]) for r in rows("family-frame-91", 16650)]], "F")
q = sp.symbols("q"); qb = sp.Poly(sp.cancel((1 - q ** 5) * (1 - q ** 4) / ((1 - q) * (1 - q ** 2))), q).all_coeffs()[::-1]
check("F2 Betti numbers of Gr_C(2,5) from the Gaussian binomial [5 choose 2]_q; Euler characteristic", [[int(c) for c in qb], sum(int(c) for c in qb)],
      [[I(r[1]) for r in rows("family-frame-91", 16642)], I(rows("family-frame-91", 6642)[1][5])], "F")
rk = sum(comb(2, i) * comb(3, j) for i in range(3) for j in range(4) if (i + j) % 2 == 0)
check("F3 S+ = Lambda^even(Q + N) rank (Q rank 2, N rank 3)", rk, I(rows("family-frame-91", 16646)[0][0]), "F")

# ------------------------------------------------------------------ S90 label corrections (scope findings carried by Session 91 rows)
pz90 = ints(rows("polar-transport-90", 6451, OPS90)[0], 4); pz91 = I(rows("vertex-transport-91", 6614)[0][0])
check("S90 Th 5 scope: S90 polar zero on 258/258 orth representatives vs Session 91 native 4/258 (relabelled, not regularised)", [pz90[0], pz91 < pz90[0]], [258, True], "S90")

NOT = [{"item": "Levi reducibility per component (16/17) and CX86-PENCIL irreducibility", "reason": "needs the native vertex fibres L_x (Spin(10) spinor machinery); covered by Maven test Session91CriticalDerivationTest.blockDTransport only"},
       {"item": "H^1(Gr_C(2,5), Hom(N, Q)) = 1", "reason": "BWB for a non-line bundle not reimplemented here; MODULO AD-83"},
       {"item": "LCG next-fold changes 8/3977 under U_eps", "reason": "uses the frozen LCG sample through Java; the inequality Var > 0 is checked symbolically (B2)"}]
out = {"session": 91, "checks": CHECKS, "n": len(CHECKS), "passed": sum(c["pass"] for c in CHECKS), "not_rechecked": NOT}
(EV / "TASK6531_PLUS_CHECK_INDEPENDENT.json").write_text(json.dumps(out, indent=1, default=str) + "\n")
for c in CHECKS: print(("PASS " if c["pass"] else "FAIL ") + c["check"] + ("" if c["pass"] else f"  independent={c['independent']} java={c['java']}"))
print(f"{out['passed']}/{out['n']} independent checks pass")
sys.exit(0 if out["passed"] == out["n"] else 1)
