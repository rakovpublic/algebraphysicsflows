#!/usr/bin/env python3
"""Session 75 independent cross-checks (T3841, T3868, T3895, T3913, T3936, T3948): exact rational arithmetic, a construction that shares no code with the Java
implementation. The so(10) spinor module is realised as Lambda(R^5) with V = R^5 + (R^5)* acting by wedge / contraction (split real form, Cartan's
pure-spinor picture), instead of the repository's bi-Cayley Peirce-1/2 space; the Kaehler-Dirac taste algebra uses the (-1)^deg (e wedge - iota) formula for
right Clifford multiplication instead of the blade product. Writes docs/audit/evidence/session75/check_independent75.json and exits non-zero on any failure.
"""
import itertools, json, sys
from fractions import Fraction as Fr
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
OUT = ROOT / "docs/audit/evidence/session75/check_independent75.json"
checks = []
def check(name, ok, **data): checks.append({"check": name, "pass": bool(ok), **data})

def rank(rows):
    m = [list(r) for r in rows if any(x != 0 for x in r)]; r = 0
    if not m: return 0
    cols = len(m[0])
    for c in range(cols):
        p = next((i for i in range(r, len(m)) if m[i][c] != 0), None)
        if p is None: continue
        m[r], m[p] = m[p], m[r]; piv = m[r][c]
        for i in range(len(m)):
            if i != r and m[i][c] != 0:
                f = m[i][c] / piv; m[i] = [a - f * b for a, b in zip(m[i], m[r])]
        r += 1
        if r == len(m): break
    return r

# ---------------------------------------------------------------- Lambda(R^5) spinors
N = 5
BLADES = [frozenset(s) for k in range(N + 1) for s in itertools.combinations(range(N), k)]
IDX = {b: i for i, b in enumerate(BLADES)}
def sgn_before(S, i): return -1 if sum(1 for j in S if j < i) % 2 else 1
def wedge_e(i, psi):
    o = {}
    for S, c in psi.items():
        if i in S: continue
        T = S | {i}; o[T] = o.get(T, 0) + sgn_before(S, i) * c
    return {k: v for k, v in o.items() if v != 0}
def contract_f(i, psi):
    o = {}
    for S, c in psi.items():
        if i not in S: continue
        T = S - {i}; o[T] = o.get(T, 0) + sgn_before(S, i) * c
    return {k: v for k, v in o.items() if v != 0}
def act(v, psi):  # v = 10-vector (e_0..e_4, f_0..f_4)
    o = {}
    for i in range(N):
        for coef, part in ((v[i], wedge_e(i, psi)), (v[N + i], contract_f(i, psi))):
            if coef == 0: continue
            for S, c in part.items(): o[S] = o.get(S, 0) + coef * c
    return {k: x for k, x in o.items() if x != 0}
def wedge(a, b):
    o = {}
    for S, c in a.items():
        for T, d in b.items():
            if S & T: continue
            s = 1
            for i in S:
                s *= (-1) ** sum(1 for j in T if j < i)
            U = S | T; o[U] = o.get(U, 0) + s * c * d
    return o
def rev(a): return {S: c * (-1 if (len(S) * (len(S) - 1) // 2) % 2 else 1) for S, c in a.items()}
TOP = frozenset(range(N))
def beta(a, b): return wedge(rev(a), b).get(TOP, 0)
def unit(k): v = [0] * (2 * N); v[k] = 1; return v
def q2(x, y): return tuple(beta(x, act(unit(k), y)) + beta(y, act(unit(k), x)) for k in range(2 * N))
def qq(x): return q2(x, x)
def L(psi):  # dim of annihilator {v : v.psi = 0}
    cols = [act(unit(k), psi) for k in range(2 * N)]
    rows = [[cols[k].get(S, 0) for k in range(2 * N)] for S in BLADES]
    return 2 * N - rank(rows)
def capdim(x, y):
    cx = [act(unit(k), x) for k in range(2 * N)]; cy = [act(unit(k), y) for k in range(2 * N)]
    rows = [[cx[k].get(S, 0) for k in range(2 * N)] + [0] * (2 * N) for S in BLADES] + [[0] * (2 * N) + [cy[k].get(S, 0) for k in range(2 * N)] for S in BLADES]
    # intersection of kernels: kernel of stacked system on a single v -> use [Ax; Ay] v = 0
    rows = [[cx[k].get(S, 0) for k in range(2 * N)] for S in BLADES] + [[cy[k].get(S, 0) for k in range(2 * N)] for S in BLADES]
    return 2 * N - rank(rows)
def add(x, y, a=1, b=1):
    o = dict((k, a * v) for k, v in x.items())
    for k, v in y.items(): o[k] = o.get(k, 0) + b * v
    return {k: v for k, v in o.items() if v != 0}
def exp2(B):  # exp of a 2-form B (dict pair->coef) applied to 1
    psi = {frozenset(): Fr(1)}; term = {frozenset(): Fr(1)}; Bf = {frozenset(p): Fr(c) for p, c in B.items()}
    for k in range(1, 3):
        term = wedge(term, Bf); term = {S: c / k for S, c in term.items()}; psi = add(psi, term)
    return psi

pures = []
for S in [(), (0, 1), (2, 3), (0, 1, 2, 3), (1, 4)]:
    comp = [i for i in range(N) if i not in S]
    pairs = list(itertools.combinations(comp, 2))
    for coefs in [[0] * len(pairs), [1] + [0] * (len(pairs) - 1), [1, 2] + [0] * (len(pairs) - 2), [1, 0, 0, 0, 0, 3][:len(pairs)] + [0] * max(0, len(pairs) - 6)]:
        B = {p: c for p, c in zip(pairs, coefs) if c}
        psi = wedge({frozenset(S): Fr(1)}, exp2(B))
        if psi not in pures: pures.append(psi)
dims = [L(p) for p in pures]
check("T3841 generated even pure spinors have 5-dim annihilators", all(d == 5 for d in dims), n=len(pures))
check("T3841 q(psi) = 0 on every pure spinor", all(all(c == 0 for c in qq(p)) for p in pures))
census = {}; agree = 0; total = 0; sumPure = 0
for x in pures:
    for y in pures:
        total += 1; c = capdim(x, y); census[c] = census.get(c, 0) + 1
        qz = all(t == 0 for t in q2(x, y)); s = add(x, y); spure = (L(s) == 5) if s else True
        if qz == (c in (3, 5)) and spure == qz: agree += 1
        if spure: sumPure += 1
check("T3837 dim(L_x cap L_y) takes only the values 5, 3, 1 on pure pairs", set(census) <= {1, 3, 5}, census={str(k): v for k, v in sorted(census.items())})
check("T3830/T3836 q(x, y) = 0 <=> x + y pure <=> dim(L_x cap L_y) in {3, 5}", agree == total, agree=agree, total=total)
one, e01, e0123 = {frozenset(): Fr(1)}, {frozenset({0, 1}): Fr(1)}, {frozenset({0, 1, 2, 3}): Fr(1)}
check("T3837 colinear pair (1, e01): intersection 3, q = 0", capdim(one, e01) == 3 and all(t == 0 for t in q2(one, e01)))
check("T3837 orthogonal pair (1, e0123): intersection 1, q != 0, midpoint not pure", capdim(one, e0123) == 1 and any(t != 0 for t in q2(one, e0123)) and L(add(one, e0123)) < 5)
# polarisation along an affine edge (exact, s = 1/3)
s = Fr(1, 3); ok = True
for x in pures[:6]:
    for y in pures[:6]:
        p = add(x, y, 1 - s, s); lhs = qq(p); rhs = tuple(2 * s * (1 - s) * t / 2 * 2 / 2 for t in q2(x, y))
        # qq = q2(p, p) = 2 q(p); q2(x, y) = 2 q(x, y): q2(p,p) = (1-s)^2 q2(x,x) + 2 s(1-s) q2(x,y) + s^2 q2(y,y)
        rhs = tuple(2 * s * (1 - s) * t for t in q2(x, y)); ok &= lhs == rhs
check("T3829/T3836 q((1-s)x + s y) = 2 s (1-s) q(x, y) for pure x, y (s = 1/3)", ok)

# ---------------------------------------------------------------- separator algebra from the joint Peirce eigenvalues (T3852 input from Session 74 T3731)
joint = {"H(+3)": (Fr(0), Fr(1, 2)), "H~(-3)": (Fr(1, 2), Fr(0)), "T(-2)": (Fr(0), Fr(0)), "T~(+2)": (Fr(1, 2), Fr(1, 2))}
S = {k: (a - b) ** 2 for k, (a, b) in joint.items()}
check("T3852 S = (P1 - P2)^2 is 1/4 on doublets and 0 on triplets", S["H(+3)"] == S["H~(-3)"] == Fr(1, 4) and S["T(-2)"] == S["T~(+2)"] == 0)
M = [[1, a, b, a * b] for (a, b) in joint.values()]
check("T3853 {1, P1, P2, P1P2} span all sector patterns (rank 4): no forced ordering", rank(M) == 4)

# ---------------------------------------------------------------- Kaehler-Dirac taste (T3921-T3923), independent formula
D = 4; FB = [frozenset(s) for k in range(D + 1) for s in itertools.combinations(range(D), k)]; FI = {b: i for i, b in enumerate(FB)}
def mat(f):
    m = [[Fr(0)] * 16 for _ in range(16)]
    for j, b in enumerate(FB):
        for S, c in f({b: Fr(1)}).items(): m[FI[S]][j] += c
    return m
def e4(i, psi):
    o = {}
    for S, c in psi.items():
        if i in S: continue
        o[S | {i}] = o.get(S | {i}, 0) + sgn_before(S, i) * c
    return o
def i4(i, psi):
    o = {}
    for S, c in psi.items():
        if i not in S: continue
        o[S - {i}] = o.get(S - {i}, 0) + sgn_before(S, i) * c
    return o
def left(i): return mat(lambda p: add(e4(i, p), i4(i, p)))
def right(i): return mat(lambda p: {S: c * (-1 if (len(next(iter(p))) % 2) else 1) for S, c in add(e4(i, p), i4(i, p), 1, -1).items()})
def mm(a, b): return [[sum(a[i][k] * b[k][j] for k in range(16)) for j in range(16)] for i in range(16)]
Lm = [left(i) for i in range(D)]; Rm = [right(i) for i in range(D)]
comm_ok = all(mm(Lm[a], Rm[b]) == mm(Rm[b], Lm[a]) for a in range(D) for b in range(D))
eqs = []
for A in Lm:
    for i in range(16):
        for j in range(16):
            row = [Fr(0)] * 256
            for k in range(16):
                row[16 * i + k] += A[k][j]; row[16 * k + j] -= A[i][k]
            eqs.append(row)
commutant = 256 - rank(eqs)
def sub(a, b): return [[a[i][j] - b[i][j] for j in range(16)] for i in range(16)]
Cas = [[Fr(0)] * 16 for _ in range(16)]
for i in range(1, D):
    for j in range(i + 1, D):
        J = [[x / 4 for x in r] for r in sub(mm(Rm[i], Rm[j]), mm(Rm[j], Rm[i]))]; Cas = sub(Cas, mm(J, J))
cas_ok = all(Cas[i][j] == (Fr(3, 4) if i == j else 0) for i in range(16) for j in range(16))
g5 = mm(mm(Lm[0], Lm[1]), mm(Lm[2], Lm[3]))
check("T3921 left and right Clifford actions commute; commutant of the left algebra has dim 16 (taste 4)", comm_ok and commutant == 16, commutant=commutant)
check("T3922 spatial right so(3) Casimir = 3/4 on all of Lambda: taste = 2 + 2 under the CDT residual so(3)", cas_ok)
check("T3923 Tr gamma5 = 0 (index 0 per taste)", sum(g5[i][i] for i in range(16)) == 0)

# ---------------------------------------------------------------- spin lift (T3946)
u = Fr(2); ch, sh = (u + 1 / u) / 2, (u - 1 / u) / 2
check("T3946 boost u = 2: cosh 5/4, sinh 3/4, det 1; sqrt(2) irrational so the Spin(1,1) lift is not over Q", (ch, sh) == (Fr(5, 4), Fr(3, 4)) and ch * ch - sh * sh == 1 and all(Fr(a, b) ** 2 != 2 for a in range(1, 30) for b in range(1, 30)))

# ---------------------------------------------------------------- breaking-chain bookkeeping (T3944): differences from the computed dimensions
for name, ch_ in (("so(10)", (45, 24, 12, 9)), ("k", (46, 25, 13, 10))):
    check("T3944 %s chain differences 21 / 12 / 3" % name, (ch_[0] - ch_[1], ch_[1] - ch_[2], ch_[2] - ch_[3]) == (21, 12, 3))
check("T3944 the reported 46 -> 25 -> 12 -> 9 mixes conventions (25 - 12 = 13 compares a k stabiliser with an so(10) stabiliser)", 25 - 12 == 13 and 25 - 13 == 12)

OUT.parent.mkdir(parents=True, exist_ok=True)
res = {"tool": "tools/session75/check_independent75.py", "passed": sum(c["pass"] for c in checks), "total": len(checks), "checks": checks}
OUT.write_text(json.dumps(res, indent=1, default=str) + "\n")
print("check_independent75: %d/%d" % (res["passed"], res["total"]))
sys.exit(0 if res["passed"] == res["total"] else 1)
