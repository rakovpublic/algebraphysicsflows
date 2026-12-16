#!/usr/bin/env python3
"""Session 71 (T3131-T3300) independent verifier (run once per section 0.10).

Pure Python/numpy plus tools/session65/s65lib.py (stacked-sphere catalogue). It never calls Java. Mathematical quantities are rebuilt from
their definitions (octonions by Cayley-Dickson, the Albert algebra, Freudenthal triple, posets, CDT strips, representation theory of the
Standard-Model group); the Java typed graph JSON is re-propagated by an independent Python implementation of the status rules. Exact
Fractions are used for the Freudenthal quartic and all certificate arithmetic; floating-point ranks (tolerance 1e-8) for Lie dimensions.

Usage: python3 tools/session71/verify_session71.py [--out docs/audit/evidence/session71/verify_session71.json]
"""
import hashlib, itertools, json, math, re, subprocess, sys, time
from fractions import Fraction as F
from pathlib import Path

import numpy as np

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools/session65"))
sys.path.insert(0, str(ROOT / "tools/session71"))
EV = ROOT / "docs/audit/evidence/session71"
OUT = Path(sys.argv[sys.argv.index("--out") + 1]) if "--out" in sys.argv else EV / "verify_session71.json"
t0 = time.time(); checks = []


def check(name, ok, detail=None):
    checks.append({"name": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)


def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)


def rank(M, tol=1e-8):
    M = np.asarray(M)
    if M.size == 0: return 0
    s = np.linalg.svd(M, compute_uv=False); return int((s > tol * max(1.0, s[0])).sum())


# ============================================================================ 0. baseline and repository hygiene (T3131-T3133, audit D1)
tracked = git("ls-files", "pax_global_header").stdout.strip()
ignored = git("check-ignore", "-q", "pax_global_header").returncode == 0
check("0a pax_global_header untracked, ignored and absent from the working tree", tracked == "" and ignored and not (ROOT / "pax_global_header").exists(),
      {"tracked": tracked, "ignored": ignored, "present": (ROOT / "pax_global_header").exists()})
anc = git("merge-base", "--is-ancestor", "b91db42c7ea09a280b7786157352488ff4e4e510", "HEAD").returncode == 0
s70 = json.loads((ROOT / "docs/audit/TASK2961_PLUS_TYPED_GRAPH.json").read_text())
check("0b baseline: Session 70 tip b91db42 is an ancestor of HEAD; S70 typed graph has 322 nodes", anc and len(s70["nodes"]) == 322, {"ancestor": anc, "s70_nodes": len(s70["nodes"])})

# ============================================================================ 1. comparator isolation (T3134, section 0.8)
CMP = "TASK3131_PLUS_SM_COMPARATOR"
files = [l for l in git("ls-files", "--cached", "--others", "--exclude-standard").stdout.split("\n") if re.search(r"\.(java|py|sh)$", l)]
readers = sorted(f for f in files if f not in ("tools/session71/verify_session71.py", "tools/session72/verify_session72.py") and CMP in (ROOT / f).read_text(errors="ignore"))
check("1 comparator isolation: only Session71StructGate.java names the SM comparator among *.java/*.py/*.sh (this verifier excepted, for this check only)",
      readers == ["groupimp/src/main/java/mathematics/topology/Session71StructGate.java"], {"readers": readers, "scanned": len(files)})

# ============================================================================ 2. u*(6), u*(7) certificates (T3143)
import s65lib as L  # noqa: E402
cert = {6: (174, F(18254909039, 2399022840), F(499796425, 65682216), F(1966897, 1000000), F(983449, 500000), F(10817939, 5000000)),
        7: (969, F(39669585, 3652672), F(31608241909, 2910404400), F(2214533, 1000000), F(1107267, 500000), F(12179937, 5000000))}
def kernelA(D):
    s = D['s']; A = np.zeros((s, s))
    for i in range(s):
        for j in range(s):
            if D['n0'][j] == D['n0'][i] + 1: A[i][j] = D['lab'][i][j] / D['aut'][i]
            elif D['n0'][j] == D['n0'][i] - 1: A[i][j] = D['labD'][i][j] / D['aut'][i]
    return A
ud = {}; ok = True
for m, (s, Lb, Ub, p, q, u) in cert.items():
    A = kernelA(L.stackedTM(m)); lam = float(max(np.linalg.eigvalsh((A + A.T) / 2)))
    ok &= A.shape[0] == s and np.allclose(A, A.T) and (A >= 0).all()
    ok &= p ** 3 <= Lb and q ** 3 >= Ub and Lb <= Ub and u == F(11, 10) * q and u ** 3 > Ub
    ok &= float(Lb) - 1e-9 <= lam <= float(Ub) + 1e-9 and float(p) <= lam ** (1 / 3) <= float(q)
    ud[m] = {"size": A.shape[0], "lambda_numpy": lam, "L": float(Lb), "U": float(Ub), "ustar": lam ** (1 / 3)}
s70u = {6: 1.966898, 7: 2.214534}
ok &= all(float(cert[m][3]) <= s70u[m] + 1e-6 and s70u[m] - 1e-6 <= float(cert[m][4]) for m in (6, 7))
check("2 u*(6), u*(7): exact certificate arithmetic (p^3 <= L <= U <= q^3, u = 11/10 q, u^3 > U) and independent lambda_max(A_m) inside [L, U]; S70 numerical u* inside [p, q]", ok, ud)

# ============================================================================ 3. octonions, Der(O) = g2, stab(e1) = su(3) (T3173, T3276, T3283)
def qmul(p, q):
    a1, b1, c1, d1 = p; a2, b2, c2, d2 = q
    return (a1 * a2 - b1 * b2 - c1 * c2 - d1 * d2, a1 * b2 + b1 * a2 + c1 * d2 - d1 * c2, a1 * c2 - b1 * d2 + c1 * a2 + d1 * b2, a1 * d2 + b1 * c2 - c1 * b2 + d1 * a2)
def qconj(p): return (p[0], -p[1], -p[2], -p[3])
def omul_cd(x, y):
    a, b, c, d = tuple(x[:4]), tuple(x[4:]), tuple(y[:4]), tuple(y[4:])
    l = tuple(u - v for u, v in zip(qmul(a, c), qmul(qconj(d), b))); r = tuple(u + v for u, v in zip(qmul(d, a), qmul(b, qconj(c)))); return l + r
OC = np.zeros((8, 8, 8), dtype=int)
for a in range(8):
    for b in range(8):
        ea = [0] * 8; eb = [0] * 8; ea[a] = 1; eb[b] = 1; OC[a, b] = omul_cd(ea, eb)
rows = []
for a in range(8):
    for b in range(8):
        # D(e_a e_b) - D(e_a) e_b - e_a D(e_b) = 0, unknown D[k, l] (D e_l = sum_k D[k,l] e_k)
        for k in range(8):
            r = np.zeros((8, 8))
            for c in range(8): r[k, c] += OC[a, b, c]
            for l in range(8): r[l, a] -= OC[l, b, k]; r[l, b] -= OC[a, l, k]
            rows.append(r.ravel())
M = np.array(rows); der = 64 - rank(M)
stab = 64 - rank(np.vstack([M] + [np.eye(64)[[k * 8 + 1]] for k in range(8)]))
check("3 Der(O) = 14 (g2); stabiliser of the imaginary unit e1 = 8 (su(3)); orbit dimension 6 = dim S^6", der == 14 and stab == 8, {"der": der, "stab_e1": stab})

# ============================================================================ 4. Albert algebra: f4 = 52, stab(E00) = 36 (T3164, T3283)
OFF = {(0, 1): 3, (0, 2): 11, (1, 2): 19}
def ocj(x): y = -x.copy(); y[0] = x[0]; return y
def amat(v):
    Mx = np.zeros((3, 3, 8), dtype=v.dtype)
    for i in range(3): Mx[i, i, 0] = v[i]
    for (i, j), o in OFF.items(): Mx[i, j] = v[o:o + 8]; Mx[j, i] = ocj(v[o:o + 8])
    return Mx
def avec(Mx):
    v = np.zeros(27, dtype=Mx.dtype)
    for i in range(3): v[i] = Mx[i, i, 0]
    for (i, j), o in OFF.items(): v[o:o + 8] = Mx[i, j]
    return v
def mmul(A, B): return np.einsum('ika,kjb,abc->ijc', A, B, OC)
E27 = np.eye(27); J = np.zeros((27, 27, 27))
for i in range(27):
    for j in range(27):
        A, B = amat(E27[i]), amat(E27[j]); J[i, j] = avec((mmul(A, B) + mmul(B, A)) / 2)
def jor(x, y): return np.einsum('i,j,ijk->k', x, y, J)
eqs = []
for i in range(27):
    for j in range(i, 27):
        # D(e_i o e_j) = D e_i o e_j + e_i o D e_j ; unknown D[k, l]
        r = np.zeros((27, 27 * 27))
        for k in range(27):
            row = np.zeros((27, 27))
            row[k, :] += J[i, j, :]
            row[:, i] -= J[:, j, k]; row[:, j] -= J[i, :, k]
            r[k] = row.ravel()
        eqs.append(r)
Mf = np.vstack(eqs); f4 = 729 - rank(Mf)
E00 = np.zeros(27); E00[0] = 1
stabE = 729 - rank(np.vstack([Mf, np.array([np.kron(np.eye(27)[k], E00) for k in range(27)])]))
check("4 Der(h3(O)) = 52 (f4); stabiliser of E00 = 36 (spin(9)); orbit dimension 16 = dim OP^2", f4 == 52 and stabE == 36, {"f4": f4, "stab_E00": stabE})

# ============================================================================ 5. Freudenthal triple: Krutelevich transformations preserve q (exact Fractions; T3202, T3221)
NZ = [(i, j, k, F(J[i, j, k]).limit_denominator(4)) for i in range(27) for j in range(27) for k in range(27) if J[i, j, k] != 0]
def jx(x, y):
    out = [F(0)] * 27
    for i, j, k, v in NZ:
        if x[i] and y[j]: out[k] += v * x[i] * y[j]
    return out
def add(*vs): return [sum(c) for c in zip(*vs)]
def sc(a, x): return [a * c for c in x]
def Tf(x, y): return sum(jx(x, y)[:3])
I3 = [F(1)] * 3 + [F(0)] * 24
def sharp(x):
    x2 = jx(x, x); t = sum(x[:3]); return add(x2, sc(-t, x), sc((t * t - sum(x2[:3])) / 2, I3))
def Nf(x): return Tf(sharp(x), x) / 3
def cross(x, y): return add(sharp(add(x, y)), sc(-1, sharp(x)), sc(-1, sharp(y)))
def qf(a, b, A, B): return (a * b - Tf(A, B)) ** 2 + 4 * a * Nf(A) + 4 * b * Nf(B) - 4 * Tf(sharp(A), sharp(B))
def phi(C, x):
    a, b, A, B = x; return (a + Tf(B, C) + Tf(A, sharp(C)) + b * Nf(C), b, add(A, sc(b, C)), add(B, cross(A, C), sc(b, sharp(C))))
def psi(D, x):
    a, b, A, B = x; return (a, b + Tf(A, D) + Tf(B, sharp(D)) + a * Nf(D), add(A, cross(B, D), sc(a, sharp(D))), add(B, sc(a, D)))
rng = np.random.default_rng(71)
def rint(n): return [F(int(v)) for v in rng.integers(-2, 3, n)]
defects = 0; nonzero = 0; trials = 6
for _ in range(trials):
    x = (F(int(rng.integers(-3, 4))), F(int(rng.integers(-3, 4))), rint(27), rint(27)); C = rint(27); D = rint(27); q0 = qf(*x)
    nonzero += q0 != 0; defects += (qf(*phi(C, x)) != q0) + (qf(*psi(D, x)) != q0)
Xs = rint(27); sh_ok = sharp(sharp(Xs)) == sc(Nf(Xs), Xs)
check("5 Freudenthal quartic q = (ab - T(A,B))^2 + 4aN(A) + 4bN(B) - 4T(A#,B#) (Java coefficients 1, 4, 4, -4) is exactly invariant under Krutelevich's phi_C and psi_D on h3(O) "
      "(6 random integer points, exact Fractions); x## = N(x) x", defects == 0 and nonzero > 0 and sh_ok, {"defects": defects, "nonzero_q": nonzero, "sharp_identity": sh_ok})

# ============================================================================ 6. anomaly traces, primitivity and Z6 from the derived charges (T3173, T3197)
sect = ["L", "d^c", "u^c", "Q", "e^c", "nu^c"]; y6 = [3, -2, 4, -1, -6, 0]; dims = [2, 3, 3, 6, 1, 1]
col = {"L": "1", "d^c": "3", "u^c": "3", "Q": "3b", "e^c": "1", "nu^c": "1"}; weak = {"L": 2, "d^c": 1, "u^c": 1, "Q": 2, "e^c": 1, "nu^c": 1}
trY = sum(d * y for d, y in zip(dims, y6)); trY3 = sum(d * y ** 3 for d, y in zip(dims, y6))
su3Y = sum((weak[s]) * y for s, y in zip(sect, y6) if col[s] != "1"); su2Y = sum((3 if col[s] != "1" else 1) * y for s, y in zip(sect, y6) if weak[s] == 2)
su3c = sum(weak[s] * (1 if col[s] == "3" else -1) for s in sect if col[s] != "1"); witten = sum((3 if col[s] != "1" else 1) for s in sect if weak[s] == 2)
tri = {"1": 0, "3": 1, "3b": 2}
z6 = all((F(y, 6) + F(weak[s] - 1, 2) + F(tri[col[s]], 3)).denominator == 1 for s, y in zip(sect, y6))
check("6 anomalies from 6Y = (3,-2,4,-1,-6,0), dims (2,3,3,6,1,1): Tr Y = Tr Y^3 = SU(3)^2 Y = SU(2)^2 Y = SU(3)^3 = 0, Witten doublets even, charges primitive, Z6 relation holds",
      trY == 0 and trY3 == 0 and su3Y == 0 and su2Y == 0 and su3c == 0 and witten % 2 == 0 and math.gcd(*y6) == 1 and z6,
      {"TrY": trY, "TrY3": trY3, "SU3^2Y": su3Y, "SU2^2Y": su2Y, "SU3^3": su3c, "doublets": witten, "Z6": z6})

# ============================================================================ 7. Yukawa invariants by representation theory (T3189-T3193, T3197)
W = {s: (col[s], weak[s], y) for s, y in zip(sect, y6)}
A0 = {"H": ("1", 2, 3), "H~": ("1", 2, -3), "T": ("3", 1, -2), "Tbar": ("3b", 1, 2)}
def c3(a, b, c):
    t = sorted([a, b, c]); return 1 if t in (["1", "1", "1"], ["1", "3", "3b"], ["3", "3", "3"], ["3b", "3b", "3b"]) else 0
def w3(a, b, c): return 1 if sorted([a, b, c]) in ([1, 1, 1], [1, 2, 2]) else 0
inv = []
for i, a in enumerate(sect):
    for b in sect[i:]:
        for h, (ch, wh, yh) in A0.items():
            (ca, wa, ya), (cb, wb, yb) = W[a], W[b]
            if ya + yb + yh != 0: continue
            if a != b: n = c3(ca, cb, ch) * w3(wa, wb, wh)
            else:
                cs = 1 if (ca == "1" and ch == "1") else 0; cA = 1 if (ca == "3" and ch == "3") or (ca == "3b" and ch == "3b") else 0
                ws = 1 if (wa == 1 and wh == 1) else 0; wA = 1 if (wa == 2 and wh == 1) else 0
                n = cs * ws + cA * wA
            inv += [(a, b, h)] * n
bl = dict(zip(sect, [3, 1, 1, -1, -3, -3])); blA = {"H": 0, "H~": 0, "T": -2, "Tbar": 2}
bl_ok = all(bl[a] + bl[b] + blA[h] == 0 for a, b, h in inv)
nd = sum(1 for a, b, h in inv if h in ("H", "H~")); qqt = any({a, b} == {"Q"} and h.startswith("T") for a, b, h in inv); qlt = any({a, b} == {"Q", "L"} and h.startswith("T") for a, b, h in inv)
check("7 g''-invariant symmetric trilinears W x W x A0 counted by SU(3)xSU(2)xU(1) representation theory: 9 (4 doublet-type, 5 triplet-type), each conserving B-L with T, Tbar carrying -/+2; "
      "QQ-triplet and QL-triplet both allowed (B violated, B-L conserved)", len(inv) == 9 and nd == 4 and bl_ok and qqt and qlt, {"invariants": inv})

# ============================================================================ 8. P7 selector orbits on CDT strips (T3162, T3256, T3262)
def strip(sl, ln):
    v = lambda t, x: t * ln + (x % ln); E = []
    for t in range(sl):
        for x in range(ln):
            E.append((v(t, x), v(t, x + 1)))
            if t + 1 < sl: E += [(v(t, x), v(t + 1, x)), (v(t, x), v(t + 1, x + 1))]
    return sl * ln, E
def graph_aut(n, E):
    S = {frozenset(e) for e in E if e[0] != e[1]}
    return [p for p in itertools.permutations(range(n)) if all(frozenset((p[a], p[b])) in S for a, b in (tuple(e) for e in S))]
def orbits(mins, perms):
    seen = set(); k = 0; ms = set(mins)
    for m in mins:
        if m in seen: continue
        k += 1; stack = [m]
        while stack:
            z = stack.pop()
            if z in seen: continue
            seen.add(z)
            for p in perms:
                for s in itertools.permutations(range(3)):
                    w = [0] * len(z)
                    for i in range(len(z)): w[p[i]] = s[z[i]]
                    w = tuple(w)
                    if w in ms and w not in seen: stack.append(w)
    return k
def selector(sl, ln, beta):
    n, E = strip(sl, ln); best = None; mins = []
    for asg in itertools.product(range(3), repeat=n):
        e = sum(1 for a, b in E if asg[a] == asg[b]) * (1 if beta > 0 else -1)
        if best is None or e < best: best, mins = e, [asg]
        elif e == best: mins.append(asg)
    aut = graph_aut(n, E); return n, len(E), len(aut), best, len(mins), orbits(mins, aut), orbits(mins, [tuple(range(n))])
s1, s2, s3 = selector(3, 2, -1), selector(3, 2, 1), selector(3, 3, 1)
check("8 P7 selector brute force: [3,2] beta=-1 -> 3 minimisers, 1 orbit; beta=+1 -> min 2, 108 minimisers, 3 orbits under S3 x Aut (18 under S3), |Aut| = 16; [3,3] beta=+1 -> 6 minimisers, 1 orbit",
      s1 == (6, 14, 16, -14, 3, 1, 1) and s2 == (6, 14, 16, 2, 108, 3, 18) and s3[3:6] == (0, 6, 1), {"32m": s1, "32p": s2, "33p": s3})

# ============================================================================ 9. P8 BD orbits (T3163, T3269, T3273)
def chain(n): return {(i, j) for i in range(n) for j in range(i + 1, n)}
posets = {"chain4": (4, chain(4)), "diamond": (4, {(0, 1), (0, 2), (1, 3), (2, 3), (0, 3)}), "antichain3": (3, set()), "chain5": (5, chain(5)), "2+2": (4, {(0, 2), (1, 3)})}
want = {"chain4": (F(-1), 6, 1), "diamond": (F(-1, 2), 12, 2), "antichain3": (F(0), 27, 3), "chain5": (F(-2), 6, 1), "2+2": (F(0), 36, 5)}
got = {}
for name, (n, R) in posets.items():
    links = {(x, y) for (x, y) in R if not any((x, z) in R and (z, y) in R for z in range(n))}
    aut = [p for p in itertools.permutations(range(n)) if {(p[x], p[y]) for x, y in R} == R]
    best = None; mins = []
    for asg in itertools.product(range(3), repeat=n):
        e = F(sum(1 for x, y in links if asg[x] == asg[y])) - F(1, 2) * sum(1 for x, y in R - links if asg[x] == asg[y])
        if best is None or e < best: best, mins = e, [asg]
        elif e == best: mins.append(asg)
    got[name] = (best, len(mins), orbits(mins, aut))
check("9 P8 BD minimiser orbits under S3 x Aut(poset): chain4 6/1, diamond 12/2 (min -1/2), antichain3 27/3, chain5 6/1, 2+2 36/5", got == want, {k: [str(v[0]), v[1], v[2]] for k, v in got.items()})

# ============================================================================ 10. typed graph: independent re-propagation of the Java JSON (T3136, T3286-T3289)
G = json.loads((ROOT / "docs/audit/TASK3131_PLUS_TYPED_GRAPH.json").read_text()); nodes = {n["id"]: n for n in G["nodes"]}
STATUS = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
class Ev:
    def __init__(s, E): s.E = E; s.st = {}; s.cd = {}
    def status(s, i):
        if i in s.st: return s.st[i]
        n = nodes[i]; o = n["own_claim"]; c = set()
        if o == "INPUT":
            if i in s.E: v = 1; c.add(i[2:] + ":" + ("SCENARIO" if n["adoption"] == "NONE" else n["adoption"]))
            else: v = 7
        elif o == "PROVED":
            k, rc = s.req(n)
            v = 6 if k == 2 else 2 if k == 1 else 0 if not rc else 1
            if v == 1: c |= rc
        else: v = {"NUMERICAL": 2, "FALSIFIED": 3, "NO_GO_SCOPED": 4, "UNDERDETERMINED": 5, "BLOCKED": 6, "OPEN": 7}[o]
        s.st[i] = v; s.cd[i] = c; return v
    def dep(s, n, d):
        m = nodes.get(d)
        if m is None or (d in n["continuum_required"] and m["regime"] != "CONTINUUM"): return 2, set()
        v = s.status(d); return (0, set()) if v == 0 else (0, set(s.cd[d])) if v == 1 else (1, set()) if v == 2 else (2, set())
    def conj(s, n, ds):
        k = 0; c = set()
        for d in ds: kk, cc = s.dep(n, d); k = max(k, kk); c |= cc
        return (k, c if k == 0 else set())
    def best(s, n):
        bk, bc, bi = 3, None, -1
        for i, alt in enumerate(n["any_of"]):
            k, a = s.conj(n, alt)
            if bc is None or k < bk or (k == bk and (len(a) < len(bc) or (len(a) == len(bc) and ",".join(sorted(a)) < ",".join(sorted(bc))))): bk, bc, bi = k, a, i
        return bi
    def req(s, n):
        k, c = s.conj(n, n["all_of"])
        if n["any_of"]:
            k2, c2 = s.conj(n, n["any_of"][s.best(n)]); k = max(k, k2); c = c | c2
            if k: c = set()
        return k, c
    def cone(s, i):
        out = []; todo = [i]
        while todo:
            x = todo.pop()
            if x in out: continue
            out.append(x)
            if s.status(x) > 1: continue
            n = nodes[x]; ds = list(n["all_of"]) + (list(n["any_of"][s.best(n)]) if n["any_of"] else []); todo += ds
        return out
    def blockers(s, i, seen=None):
        seen = set() if seen is None else seen
        if i in seen: return set()
        seen.add(i); n = nodes[i]
        if s.status(i) <= 1: return set()
        if n["own_claim"] != "PROVED": return {i}
        out = set()
        for d in n["all_of"]: out |= s.blockers(d, seen)
        if n["any_of"]:
            b = None
            for alt in n["any_of"]:
                o = set()
                for d in alt: o |= s.blockers(d, set(seen))
                if b is None or len(o) < len(b): b = o
            out |= b
        for c in n["continuum_required"]:
            if nodes[c]["regime"] != "CONTINUUM": out.add(c)
        return out
ext = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]
modes = {"author": {x for x in ext if nodes[x]["adoption"] != "NONE"}, "all_extensions": set(ext), "no_extension": set()}
evs = {k: Ev(E) for k, E in modes.items()}; mism = []
for i, n in nodes.items():
    for k, key in (("author", "status_author"), ("all_extensions", "status_all_extensions"), ("no_extension", "status_no_extension")):
        if STATUS[evs[k].status(i)] != n[key]: mism.append((i, k))
    if sorted(evs["author"].cd[i]) != sorted(n["conditions_author"]) or sorted(evs["all_extensions"].cd[i]) != sorted(n["conditions_all_extensions"]): mism.append((i, "tags"))
edges = sum(len(n["all_of"]) + sum(len(a) for a in n["any_of"]) + len(n["continuum_required"]) for n in G["nodes"])
check("10a typed graph re-propagated in Python (author / all extensions / none, statuses and condition tags): 0 mismatches over 493 nodes", not mism and len(nodes) == 493,
      {"mismatches": mism[:20], "nodes": len(nodes), "edges_counted": edges, "edges_reported": G["n_edges"]})
gates = [i for i, n in nodes.items() if n["kind"] == "GATE"]
def gc(k): return [sum(1 for g in gates if evs[k].status(g) == v) for v in (0, 1)] + [sum(1 for g in gates if evs[k].status(g) > 1)]
check("10b 54 N-gates: author 0/0/54, all extensions 0/18/36 (derived/conditional/fail)", len(gates) == 54 and gc("author") == [0, 0, 54] and gc("all_extensions") == [0, 18, 36],
      {"author": gc("author"), "all": gc("all_extensions")})
# STRUCT codes recomputed
CODE = ["NATIVE", "ORBIT_INVARIANT", "CONDITIONAL_ON", "NO_GO", "OPEN"]; smism = []
for state, k in (("author", "author"), ("all_extensions", "all_extensions")):
    for path, row in G["struct_table"]["states"][state].items():
        for s_, comp in row["components"].items():
            i = path + ".STRUCT." + s_; ev = evs[k]; st = ev.status(i); orb = any(nodes[x]["orbit"] for x in ev.cone(i))
            if st == 0: code = 1 if orb else 0; lab = CODE[code]
            elif st == 1: code = 2; lab = "CONDITIONAL_ON[" + ", ".join(sorted(ev.cd[i])) + "]"
            else:
                labels = sorted({nodes[b]["own_claim"] for b in ev.blockers(i)} & {"NO_GO_SCOPED", "UNDERDETERMINED", "FALSIFIED"})
                code = 3 if labels else 4; lab = "NO_GO[" + "|".join(labels) + "]" if labels else "OPEN"
            if code != comp["code"] or lab != comp["status"]: smism.append((state, i, lab, comp["status"]))
outs = {st: {p: r["outcome"] for p, r in G["struct_table"]["states"][st].items()} for st in ("author", "all_extensions")}
check("10c STRUCT component codes recomputed independently (both states, nine paths): 0 mismatches; every path BLOCKED in both states", not smism and all(v == "BLOCKED" for d in outs.values() for v in d.values()),
      {"mismatches": smism[:10], "outcomes": outs})
# S70 parity and monotone isolation of tags
s70m = []
for n in s70["nodes"]:
    m = nodes.get(n["id"])
    if m is None: s70m.append((n["id"], "missing")); continue
    for f in ("status_author", "status_all_extensions", "own_claim", "path", "regime", "kind", "adoption"):
        if n[f] != m[f]: s70m.append((n["id"], f))
    if sorted(n["all_of"]) != sorted(m["all_of"]) or sorted(map(sorted, n["any_of"])) != sorted(map(sorted, m["any_of"])): s70m.append((n["id"], "deps"))
leak = [i for i, n in nodes.items() if ".STRUCT." in i and any(t.split(":")[0] in ("X1a", "X3", "X4") for t in n["conditions_all_extensions"])]
michel_feed = [i for i, n in nodes.items() if ".STRUCT." in i and any(nodes[d]["michel"] for d in n["all_of"] + [x for a in n["any_of"] for x in a])]
check("10d S70 parity (322 nodes: statuses, own claim, path, regime, kind, adoption, deps identical); no X1a/X3/X4 tag on any STRUCT node; no Michel node feeds STRUCT",
      not s70m and not leak and not michel_feed, {"s70_mismatch": s70m[:10], "leak": leak, "michel_feed": michel_feed})

# ============================================================================ 11. adoption states, register, records, catalogue, P1 cache (T3138, T3290, T3293, T3297)
adopt = {i[2:]: nodes[i]["adoption"] for i in ext}; res = {i[2:]: nodes[i]["resolution"] for i in ext}
need = ["X14", "X15", "X16.P1", "X16.P7", "X16.P8", "X16.P9", "X17"]
ad_ok = adopt["X1a"] == "PROVISIONAL" and adopt["X3"] == "PROVISIONAL" and adopt["X4"] == "ADOPTED" and all(v == "NONE" for k, v in adopt.items() if k not in ("X1a", "X3", "X4")) \
    and all(k in adopt for k in need) and res["X11"] == "NATIVE_RESOLUTION" and res["X15"] == "NATIVE_RESOLUTION" and set(adopt.values()) <= {"NONE", "PROVISIONAL", "ADOPTED"}
check("11a adoption states: X1a/X3 PROVISIONAL, X4 ADOPTED, all others NONE (X14, X15, X16.P1/P7/P8/P9, X17 present); X11/X15 resolution NATIVE_RESOLUTION kept outside adoption", ad_ok,
      {"adoption": adopt, "resolution": {k: v for k, v in res.items() if v != "-"}})
import records71  # noqa: E402
recs = records71.records(); rec_ok = records71.check(recs)
tr = ROOT / "TASK3131_PLUS_TASK_RECORDS.json"
if tr.exists():
    fr = json.loads(tr.read_text()); fr = fr["records"] if isinstance(fr, dict) else fr; rec_ok = rec_ok and records71.check(fr) and len(fr) == 170
check("11b task records: T3131-T3300 exactly once, closed status enum, NO_GO sub-labels, path and STRUCT tags", rec_ok, {"n": len(recs)})
cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")
ops = [l.split("\t")[0] for l in cat[1:] if l.strip() and not l.startswith("#")]
new = ["CCDRFinitePath." + x for x in ["mtwo-certificate-71", "orbit-checker-71", "selector-orbits-71", "bd-orbits-71", "vertex-connection-71", "cfs-isotropy-71", "typed-graph-71", "struct-gate-71", "extension-register-71"]] + \
      ["ExceptionalJordanPair(Q(i)).ejp-%s-71" % x for x in ["stabiliser-chain", "albert-isotropy", "real-structure", "higgs-sector", "yukawa-inventory", "native-potential", "fts-e7"]]
src = (ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession71Operations.java").read_text() + (ROOT / "groupimp/src/main/java/algebra/concrete/ExceptionalJordanPairAlgebra.java").read_text()
flows = (ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java").read_text()
cat_ok = len(ops) >= 4147 and len(set(ops)) == len(ops) and all(o in ops for o in new) and all('"%s"' % o.split(".", 1)[1] in src for o in new) and all('"%s"' % o in flows for o in new)
check("11c catalogue: >= 4147 unique operations incl. the 16 Session 71 operations, each registered and exposed as a DAOModuleFlow transfer", cat_ok, {"ops": len(ops)})
cache = EV / "p1_stack_cache"
try:  # Session 72 (T3303): missing evidence is a FAIL, not a crash
    man = [l.split("\t") for l in (cache / "manifest.tsv").read_text().split("\n") if l and not l.startswith("#")]
    hok = []
    for op, inp, h in man:
        key = op + "__" + re.sub(r"[\[\] ]", "", inp).replace("/", "_").replace(",", "_"); f = cache / (key + ".tsv")
        hok.append(f.exists() and hashlib.sha256(f.read_bytes()).hexdigest() == h)
    prof = [l.split("\t") for l in (cache / "profile.tsv").read_text().split("\n") if l and not l.startswith("#")]
    check("11d P1 stack cache: every manifest entry's SHA-256 matches its cached file (6 entries; combinedCarrier63 recorded as FAILED input arity in the profile)",
          len(man) == 6 and all(hok) and sum(1 for p in prof if p[-1] == "OK") == 6 and any(p[0] == "combinedCarrier63" and p[-1].startswith("FAILED") for p in prof), {"entries": len(man), "hash_ok": hok})
except (FileNotFoundError, ValueError) as e:
    check("11d P1 stack cache: every manifest entry's SHA-256 matches its cached file (6 entries; combinedCarrier63 recorded as FAILED input arity in the profile)",
          False, {"missing_or_malformed_evidence": str(e)})

# ============================================================================ summary
n_pass = sum(c["pass"] for c in checks)
summary = {"session": 71, "verifier": "tools/session71/verify_session71.py", "checks": checks, "passed": n_pass, "total": len(checks), "seconds": round(time.time() - t0, 1),
           "never_calls_java": True}
OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(summary, indent=1, default=str) + "\n")
print("SUMMARY %d/%d PASS in %.1f s" % (n_pass, len(checks), time.time() - t0))
sys.exit(0 if n_pass == len(checks) else 1)
