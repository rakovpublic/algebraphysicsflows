#!/usr/bin/env python3
"""Session 72 (T3301-T3470) independent verifier (run once per section 0.11).

Pure Python/numpy/sympy; it never calls Java. Quantities are rebuilt from their definitions where this session could do so independently:
the A0 real structure from the Albert algebra (octonions by Cayley-Dickson), the colour D/T split by su(3) = stab(e1) in Der(O), triality /
Dimopoulos-Wilczek-type colour content, the Freudenthal quartic of the 56 (coefficient vector and invariance under the 54 infinitesimal
Krutelevich generators, exact rational evaluation at seeded points), the slab triangulation of S^3 x I (own prism triangulation, Z2 homology,
relative homology, Euler characteristic), the CFS Bargmann invariant, the spectral-action sign algebra and the single-field phase diagram.
The Java typed graph JSON is re-propagated by the independent Python status rules (tools/session71/graph71.py) and the Session 72 STRUCT
table recomputed. W-level invariants of the bi-Cayley pair (Block B frame coefficients, Bergman links) are NOT rebuilt here (they need the
complex hermitian triple of M_{1,2}(O_C)); the m = 8 lambda_max is NOT rebuilt (Python stackedTM(8) > 400 s) — the certificate arithmetic is.

Usage: python3 tools/session72/verify_session72.py [--out docs/audit/evidence/session72/verify_session72.json] [--tree STAGED|HEAD|<treeish>]
"""
import hashlib, itertools, json, re, subprocess, sys, time
from fractions import Fraction as F
from pathlib import Path

import numpy as np

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools/session71")); sys.path.insert(0, str(ROOT / "tools/session72"))
EV = ROOT / "docs/audit/evidence/session72"; EV71 = ROOT / "docs/audit/evidence/session71"; AUD = ROOT / "docs/audit"
OUT = Path(sys.argv[sys.argv.index("--out") + 1]) if "--out" in sys.argv else EV / "verify_session72.json"
TREE = sys.argv[sys.argv.index("--tree") + 1] if "--tree" in sys.argv else "STAGED"
t0 = time.time(); checks = []


def check(name, ok, detail=None):
    checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
def rank(M, tol=1e-8):
    M = np.asarray(M, dtype=float)
    if M.size == 0: return 0
    s = np.linalg.svd(M, compute_uv=False); return int((s > tol * max(1.0, s[0])).sum())
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})


# ============================================================================ 0. tree hygiene (T3302)
def s0():
    import check_tree
    tree = git("write-tree").stdout.strip() if TREE == "STAGED" else TREE
    rep = check_tree.check(ROOT, tree)
    hook = ROOT / "tools/hooks/pre-commit"; installed = ROOT / ".git/hooks/pre-commit"
    hook_ok = hook.exists() and "pax_global_header" in hook.read_text() and (hook.stat().st_mode & 0o111) != 0
    check("0 pax_global_header absent from the checked tree (%s) and the working tree, ignored; pre-commit hook present, executable and installed" % TREE,
          rep["ok"] and hook_ok and installed.exists(), {"tree": tree, "check_tree": rep, "hook_ok": hook_ok, "hook_installed": installed.exists()})
safe("0 tree hygiene", s0)

# ============================================================================ 1. evidence presence (T3303): FAIL, never crash
def s1():
    need71 = ["p1_stack_cache/manifest.tsv", "p1_stack_cache/profile.tsv", "post_verify_isolation_grep.txt", "compile_official.meta", "focused_maven.meta", "verify_session71.json"]
    need72 = ["compile_official.meta", "p1_stack_run.meta", "p1_stack_cache/manifest.tsv", "p1_stack_cache/profile.tsv", "focused_maven.meta", "typed_graph_export.meta",
              "preregistration/PR-SH-0.md", "preregistration/PR-P1-1.md", "preregistration/PR-DT-1.md"]
    miss = ["session71/" + f for f in need71 if not (EV71 / f).exists()] + ["session72/" + f for f in need72 if not (EV / f).exists()]
    check("1 evidence present: Session 71 restored set + Session 72 compile/stack/focused/graph metadata and pre-registration files", not miss, {"missing": miss})
safe("1 evidence presence", s1)

# ============================================================================ 2. comparator isolation + no hardcoded witnesses (T3303, T3454)
CMP = "TASK3131_PLUS_SM_COMPARATOR"
def s2():
    files = [l for l in git("ls-files", "--cached", "--others", "--exclude-standard").stdout.split("\n") if re.search(r"\.(java|py|sh)$", l)]
    exempt = ("tools/session71/verify_session71.py", "tools/session72/verify_session72.py")
    readers = sorted(f for f in files if f not in exempt and (ROOT / f).exists() and CMP in (ROOT / f).read_text(errors="ignore"))
    lit = ["su3:8,su2:3,u1:1", "1:0,1:6,2:-3", "TrY=0,TrY3=0", "(1,2)_1/2:1", "su3+u1em:9", "QHu^c"]
    s72 = [f for f in files if re.search(r"Session72\w*\.java$", f) and "/test/" not in f]
    hard = sorted({(f, x) for f in s72 for x in lit if x in (ROOT / f).read_text(errors="ignore")})
    check("2 comparator isolation: only Session71StructGate.java names the comparator (verifiers exempt); no Session 72 main source contains a comparator witness literal "
          "(witnesses are computed natively; '6Y:primitive' is the agreed format label)",
          readers == ["groupimp/src/main/java/mathematics/topology/Session71StructGate.java"] and not hard, {"readers": readers, "hardcoded": hard, "scanned": len(files)})
safe("2 comparator isolation", s2)

# ============================================================================ 3. pre-registration ledger (T3307)
def s3():
    led = json.loads((AUD / "TASK3301_PLUS_PREREGISTRATION_LEDGER.json").read_text())
    ok = []
    for e in led["entries"]:
        f = ROOT / e["file"]; ok.append((e["id"], f.exists() and hashlib.sha256(f.read_bytes()).hexdigest() == e["sha256"]))
    ids = {e["id"] for e in led["entries"]}
    check("3 pre-registration: every ledger entry's SHA-256 matches its principle file; PR-SH-0, PR-P1-1, PR-DT-1 registered", all(v for _, v in ok) and {"PR-SH-0", "PR-P1-1", "PR-DT-1"} <= ids, {"entries": ok})
safe("3 pre-registration", s3)

# ============================================================================ octonions and the Albert algebra (independent construction)
def qmul(p, q):
    a1, b1, c1, d1 = p; a2, b2, c2, d2 = q
    return (a1 * a2 - b1 * b2 - c1 * c2 - d1 * d2, a1 * b2 + b1 * a2 + c1 * d2 - d1 * c2, a1 * c2 - b1 * d2 + c1 * a2 + d1 * b2, a1 * d2 + b1 * c2 - c1 * b2 + d1 * a2)
def qconj(p): return (p[0], -p[1], -p[2], -p[3])
def omul_cd(x, y):
    a, b, c, d = tuple(x[:4]), tuple(x[4:]), tuple(y[:4]), tuple(y[4:])
    l = tuple(u - v for u, v in zip(qmul(a, c), qmul(qconj(d), b))); r = tuple(u + v for u, v in zip(qmul(d, a), qmul(b, qconj(c)))); return l + r
OC = np.zeros((8, 8, 8), dtype=int)
for _a in range(8):
    for _b in range(8):
        _ea = [0] * 8; _eb = [0] * 8; _ea[_a] = 1; _eb[_b] = 1; OC[_a, _b] = omul_cd(_ea, _eb)
OFF = {(0, 1): 3, (0, 2): 11, (1, 2): 19}
def ocj(x): y = -x.copy(); y[0] = x[0]; return y
def amat(v):
    Mx = np.zeros((3, 3, 8))
    for i in range(3): Mx[i, i, 0] = v[i]
    for (i, j), o in OFF.items(): Mx[i, j] = v[o:o + 8]; Mx[j, i] = ocj(v[o:o + 8])
    return Mx
def avec(Mx):
    v = np.zeros(27)
    for i in range(3): v[i] = Mx[i, i, 0]
    for (i, j), o in OFF.items(): v[o:o + 8] = Mx[i, j]
    return v
def mmul(A, B): return np.einsum('ika,kjb,abc->ijc', A, B, OC)
E27 = np.eye(27); J = np.zeros((27, 27, 27))
for _i in range(27):
    for _j in range(27):
        _A, _B = amat(E27[_i]), amat(E27[_j]); J[_i, _j] = avec((mmul(_A, _B) + mmul(_B, _A)) / 2)
def jor(x, y): return np.einsum('i,j,ijk->k', x, y, J)
def trip(x, y, z): return jor(jor(x, y), z) + jor(jor(y, z), x) - jor(jor(x, z), y)
def der_rows():
    rows = []
    for a in range(8):
        for b in range(8):
            for k in range(8):
                r = np.zeros((8, 8))
                for c in range(8): r[k, c] += OC[a, b, c]
                for l in range(8): r[l, a] -= OC[l, b, k]; r[l, b] -= OC[a, l, k]
                rows.append(r.ravel())
    return np.array(rows)
def nullspace(M, tol=1e-9):
    u, s, vt = np.linalg.svd(M); r = int((s > tol * max(1.0, s[0])).sum()); return vt[r:]

# ============================================================================ 4. A0 real structure and colour D/T split (T3358, T3346-T3347, T3362)
def s4():
    A0 = [0, 1] + list(range(3, 11)); E22 = np.zeros(27); E22[2] = 1
    peirce0 = [k for k in range(27) if np.allclose(jor(E22, E27[k]), 0)]
    T = lambda x: x[0] + x[1] + x[2]
    B = np.array([[T(E27[i]) * T(E27[j]) - T(jor(E27[i], E27[j])) for j in A0] for i in A0])
    ev = np.linalg.eigvalsh(B); inB = (int((ev > 1e-9).sum()), int((ev < -1e-9).sum()))
    u = np.zeros(10); u[0] = u[1] = 1; Buu = u @ B @ u
    Ru = np.eye(10) - 2 * np.outer(u, B @ u) / Buu
    emb = lambda c: sum(c[k] * E27[A0[k]] for k in range(10)); proj = lambda x: np.array([x[A0[k]] for k in range(10)])
    def aut(Mx):
        bad = 0
        for i in range(10):
            for j in range(10):
                lhs = Mx @ proj(jor(E27[A0[i]], E27[A0[j]])); rhs = proj(jor(emb(Mx[:, i]), emb(Mx[:, j]))); bad += not np.allclose(lhs, rhs)
        return bad
    trip_bad = 0
    for i, j, k in itertools.product(range(10), repeat=3):
        if (i * 7 + j * 3 + k) % 5: continue  # every fifth basis triple (200 triples)
        lhs = Ru @ proj(trip(E27[A0[i]], E27[A0[j]], E27[A0[k]])); rhs = proj(trip(emb(Ru[:, i]), emb(Ru[:, j]), emb(Ru[:, k]))); trip_bad += not np.allclose(lhs, rhs)
    # Fix(J0) = u-perp (real) + i u: complex-bilinear B restricted there is -B on i u
    perp = nullspace((B @ u)[None, :]); Bf = np.zeros((10, 10)); Bf[:9, :9] = perp @ B @ perp.T; Bf[9, 9] = -Buu
    evf = np.linalg.eigvalsh(Bf); inF = (int((evf > 1e-9).sum()), int((evf < -1e-9).sum()))
    # colour: su(3) = stab(e1) in Der(O) acting on the octonion entry x01 of A0; Casimir sum D^T D
    M = der_rows(); Ns = nullspace(np.vstack([M] + [np.eye(64)[[k * 8 + 1]] for k in range(8)]))
    Cas = np.zeros((10, 10))
    for d in Ns:
        D = d.reshape(8, 8); DA = np.zeros((10, 10)); DA[2:, 2:] = D; Cas += DA.T @ DA
    evc = np.linalg.eigvalsh(Cas); ker = int((np.abs(evc) < 1e-9).sum())
    ok = (peirce0 == A0 and inB == (1, 9) and np.allclose(Ru @ Ru, np.eye(10)) and np.allclose(Ru @ u, -u) and aut(-Ru) == 0 and aut(Ru) > 0 and trip_bad == 0
          and inF == (0, 10) and len(Ns) == 8 and ker == 4 and int((evc > 1e-9).sum()) == 6)
    check("4 A0 = Peirce-0(E22) (10 real); B inertia (1,9); r_u reflection with r_u u = -u; -r_u is a Jordan automorphism, r_u is not; r_u preserves the Jordan triple; "
          "Fix(J0) = u-perp + i u is B-definite (0,10) (one complex doublet + one complex triplet); su(3) = stab(e1) (8) Casimir on A0: kernel 4 (doublet directions), rank 6 (triplets)",
          ok, {"A0": peirce0, "inertia_B": inB, "aut(-r_u)_defects": aut(-Ru), "aut(r_u)_defects": aut(Ru), "triple_defects": trip_bad, "inertia_FixJ0": inF, "su3_dim": len(Ns), "casimir_kernel": ker})
safe("4 A0 real structure", s4)

# ============================================================================ 5. triality / DVT colour content (T3373-T3374, T3390)
def s5():
    M = der_rows(); D14 = nullspace(M); S8 = nullspace(np.vstack([M] + [np.eye(64)[[k * 8 + 1]] for k in range(8)]))
    anti = all(np.allclose(d.reshape(8, 8), -d.reshape(8, 8).T) for d in D14)
    inv = 8 - rank(np.vstack([d.reshape(8, 8) for d in S8]))
    # (D, D, D) is a local triality triple: D(xy) = D(x)y + xD(y) for all basis pairs
    bad = 0
    for d in D14:
        D = d.reshape(8, 8)
        for a, b in itertools.product(range(8), repeat=2):
            bad += not np.allclose(D @ OC[a, b], np.einsum('c,ck->k', D[:, a], OC[:, b, :]) + np.einsum('c,ck->k', D[:, b], OC[a, :, :]))
    ok = len(D14) == 14 and len(S8) == 8 and anti and inv == 2 and bad == 0
    check("5 Der(O) = 14, antisymmetric (orthogonal action: 8v real, vector-like); stab(e1) = 8 with a 2-dim invariant subspace (8 = 1+1+3+3bar under su(3)); (D,D,D) local triality triples",
          ok, {"der": len(D14), "stab_e1": len(S8), "antisymmetric": anti, "su3_invariants_on_O": inv, "triality_defects": bad})
safe("5 triality", s5)

# ============================================================================ 6. Freudenthal quartic of the 56 (T3366, T3385, T3390)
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
def sharp(x): x2 = jx(x, x); t = sum(x[:3]); return add(x2, sc(-t, x), sc((t * t - sum(x2[:3])) / 2, I3))
def Nf(x): return Tf(sharp(x), x) / 3
def cross(x, y): return add(sharp(add(x, y)), sc(-1, sharp(x)), sc(-1, sharp(y)))
def monos(x):
    a, b, A, B = x; return [(a * b - Tf(A, B)) ** 2, a * Nf(A), b * Nf(B), Tf(sharp(A), sharp(B))]
def s6():
    rng = np.random.default_rng(72); ri = lambda n: [F(int(v)) for v in rng.integers(-2, 3, n)]
    def gen(kind, c, x):
        a, b, A, B = x; e = [F(0)] * 27; e[c] = F(1)
        if kind == "phi": return (Tf(B, e), F(0), sc(b, e), cross(A, e))
        return (F(0), Tf(A, e), cross(B, e), sc(a, e))
    rows = []; q_def = 0; npts = 2
    for _ in range(npts):
        x = (F(int(rng.integers(-3, 4))), F(int(rng.integers(-3, 4))), ri(27), ri(27))
        for kind in ("phi", "psi"):
            for c in range(27):
                y = gen(kind, c, x); f = {}
                for t in (1, -1, 2, -2):
                    xt = (x[0] + t * y[0], x[1] + t * y[1], add(x[2], sc(t, y[2])), add(x[3], sc(t, y[3]))); f[t] = monos(xt)
                d1 = [(8 * (f[1][k] - f[-1][k]) - (f[2][k] - f[-2][k])) / 12 for k in range(4)]; rows.append(d1)
                q_def += (d1[0] + 4 * d1[1] + 4 * d1[2] - 4 * d1[3]) != 0
    # exact nullspace of the rows (Fractions)
    Mx = [r[:] for r in rows]; piv = []; rr = 0
    for col in range(4):
        p = next((i for i in range(rr, len(Mx)) if Mx[i][col] != 0), None)
        if p is None: continue
        Mx[rr], Mx[p] = Mx[p], Mx[rr]; Mx[rr] = [v / Mx[rr][col] for v in Mx[rr]]
        for i in range(len(Mx)):
            if i != rr and Mx[i][col] != 0: Mx[i] = [a - Mx[i][col] * b for a, b in zip(Mx[i], Mx[rr])]
        piv.append(col); rr += 1
    free = [c for c in range(4) if c not in piv]
    ns = None
    if len(free) == 1:
        v = [F(0)] * 4; v[free[0]] = F(1)
        for i, c in enumerate(piv): v[c] = -Mx[i][free[0]]
        ns = [x / v[0] for x in v] if v[0] != 0 else v
    ok = ns == [1, 4, 4, -4] and q_def == 0
    check("6 Freudenthal quartic: among (ab - T(A,B))^2, aN(A), bN(B), T(A#,B#) the combination annihilated by all 54 infinitesimal generators phi'(C), psi'(D) is unique, (1, 4, 4, -4) "
          "(exact rational evaluation at %d seeded points; the symbolic identity itself is the Java operation)" % npts, ok, {"nullspace": [str(v) for v in ns] if ns else None, "rows": len(rows), "defects": q_def})
safe("6 Freudenthal quartic", s6)

# ============================================================================ 7. slab spin topology (T3416, T3426, T3436)
def s7():
    tets = list(itertools.combinations(range(5), 4)); top = set()
    for t in tets:
        for k in range(4): top.add(tuple([(v, 0) for v in t[:k + 1]] + [(v, 1) for v in t[k:]]))
    faces = [set() for _ in range(5)]
    for s in top:
        for r in range(1, 6):
            for f in itertools.combinations(s, r): faces[r - 1].add(f)
    fv = [len(f) for f in faces]
    def betti(F_, keep):
        idx = [{f: i for i, f in enumerate(sorted(x for x in F_[d] if keep(x)))} for d in range(5)]
        rk = [0] * 6
        for d in range(1, 5):
            if not idx[d] or not idx[d - 1]: continue
            Mb = np.zeros((len(idx[d - 1]), len(idx[d])), dtype=np.uint8)
            for f, j in idx[d].items():
                for r in range(d + 1):
                    g = f[:r] + f[r + 1:]
                    if g in idx[d - 1]: Mb[idx[d - 1][g], j] = 1
            rk[d] = rank2(Mb)
        return [len(idx[d]) - rk[d] - rk[d + 1] for d in range(5)]
    def rank2(Mb):
        Mb = Mb.copy(); r = 0
        for c in range(Mb.shape[1]):
            p = next((i for i in range(r, Mb.shape[0]) if Mb[i, c]), None)
            if p is None: continue
            Mb[[r, p]] = Mb[[p, r]]
            for i in range(Mb.shape[0]):
                if i != r and Mb[i, c]: Mb[i] ^= Mb[r]
            r += 1
        return r
    b = betti(faces, lambda f: True); rel = betti(faces, lambda f: len({v[1] for v in f}) == 2)
    chi = sum((-1) ** d * fv[d] for d in range(5))
    ok = fv == [10, 35, 60, 55, 20] and b == [1, 0, 0, 1, 0] and rel == [0, 1, 0, 0, 1] and chi == 0
    check("7 S^3 x I slab (own prism triangulation of bd(Delta^4) x I): f-vector (10,35,60,55,20), Z2 Betti (1,0,0,1,0), relative (0,1,0,0,1), chi = 0: "
          "H^1 = H^2 = 0 so the spin lift exists and is unique; any flat-bundle Kaehler-Dirac index (rank x chi) vanishes", ok, {"f": fv, "betti": b, "relative": rel, "chi": chi})
safe("7 slab topology", s7)

# ============================================================================ 8. CFS Bargmann invariant (T3402-T3403, T3412)
def s8():
    import sympy as sp
    I = sp.I; S = sp.diag(1, 1, -1, -1)
    raw = [[[1, 0, 0, 1], [0, 1, 2, 0], [1, 1, 0, 0], [0, 0, 1, -1]], [[2, 1, 1, 0], [0, 0, 1, 1], [1, -1, 0, 1], [1, 0, 0, 0]], [[0, 1, 1, 1], [1, 0, -1, 0], [0, 0, 2, 1], [1, 1, 0, 1]]]
    Psi = [sp.Matrix([[r[0] + I * r[1], r[2] + I * r[3]] for r in raw[x]]) for x in range(3)]
    P = lambda Ps, x, y: Ps[x] * Ps[y].H * S
    kr = [[[0, 1, 2, 0], [1, 0, 0, 1]], [[1, 0, 1, 1], [0, 2, 1, 0]], [[2, 1, 0, 0], [1, 1, 0, 2]]]
    U = []
    for x in range(3):
        A = sp.zeros(4, 4); z = lambda q: q[0] + I * q[1]; w = lambda q: q[2] + I * q[3]
        A[0, 1] = z(kr[x][0]); A[1, 0] = -sp.conjugate(A[0, 1]); A[2, 3] = w(kr[x][0]); A[3, 2] = -sp.conjugate(A[2, 3])
        A[0, 2] = z(kr[x][1]); A[2, 0] = -sp.conjugate(A[0, 2]); A[1, 3] = w(kr[x][1]); A[3, 1] = -sp.conjugate(A[1, 3]); A[0, 0] = I
        K = S * A; U.append(sp.simplify((sp.eye(4) - K).inv() * (sp.eye(4) + K)))
    unitary = all(sp.simplify(S * U[x].H * S * U[x] - sp.eye(4)) == sp.zeros(4, 4) for x in range(3))
    Psi2 = [U[x] * Psi[x] for x in range(3)]
    b3 = sp.expand((P(Psi, 0, 1) * P(Psi, 1, 2) * P(Psi, 2, 0)).trace()); b3g = sp.simplify((P(Psi2, 0, 1) * P(Psi2, 1, 2) * P(Psi2, 2, 0)).trace())
    ok = unitary and b3 == -13 - 33 * I and sp.simplify(b3g - b3) == 0
    check("8 CFS: local S-unitaries U_x (Cayley transforms) preserve the Bargmann invariant tr P(x,y)P(y,z)P(z,x) = -13 - 33i (non-real: kernel transport is not pure gauge)",
          ok, {"unitary": unitary, "B3": str(b3), "B3_gauged": str(b3g)})
safe("8 CFS invariants", s8)

# ============================================================================ 9-10. spectral-action signs and phase diagram (T3325-T3326, T3318, T3332)
def s9():
    rows = []
    for f0, f2, Lam2, a, e, b in [(1, 1, F(1, 4), 1, 1, 1), (1, 1, 1, 1, 1, 1), (1, 2, 1, 1, 3, 1), (2, 1, F(1, 2), 3, 1, 2)]:
        mu2 = e * f0 - 2 * a * f2 * Lam2; lam = F(b * f0, 2); rows.append((mu2, lam))
    signs = {(m > 0) - (m < 0) for m, _ in rows}; lam_pos = all(l > 0 for _, l in rows)
    # boundary Lambda^2 = e f0 / (2 a f2): sign of mu^2 flips across it for every positive (f0, f2, a, e)
    flip = all((e * f0 - 2 * a * f2 * (F(e * f0, 2 * a * f2) * (1 + d))) * d < 0 for f0, f2, a, e in [(1, 1, 1, 1), (3, 2, 5, 7)] for d in (F(1, 10), F(-1, 10)))
    check("9 spectral action (PR-P1-1): lambda = b f0 / 2 > 0 natively; mu^2 = e f0 - 2 a f2 Lambda^2 takes both signs, flipping at Lambda^2 = e f0 / (2 a f2): UNDERDETERMINED",
          lam_pos and signs == {-1, 1} and flip, {"rows": [[str(m), str(l)] for m, l in rows], "flip": flip})
safe("9 spectral signs", s9)
def s10():
    R1, R2 = F(1, 6), F(1, 12)
    def phase(a, b, c):
        l1, l2 = b + c * R1, b + c * R2; lmin = min(l1, l2); bounded = lmin > 0
        if not bounded: return (0, 1 if l1 < l2 else 2, F(0), lmin)
        if a >= 0: return (1, -1, F(0), lmin)
        cls = 0 if l1 == l2 else (1 if l1 < l2 else 2); return (1, cls, -F(a * a) / (4 * lmin), lmin)
    exp = {(-1, 1, 3): (1, 2, F(-1, 5), F(5, 4)), (-1, 1, -3): (1, 1, F(-1, 2), F(1, 2)), (-1, 1, 0): (1, 0, F(-1, 4), F(1)), (1, 1, 3): (1, -1, F(0), F(5, 4)), (-1, 1, -12): (0, 1, F(0), F(-1))}
    got = {k: phase(*k) for k in exp}
    bound_rule = all((phase(-1, 1, c)[0] == 1) == (c > -6) for c in range(-20, 21))
    check("10 single-field phase diagram on the frame (r(e1) = 1/6, r(e1+f) = 1/12): bounded iff c > -6b (b > 0); rank-1 minimum for c < 0, rank-2 for c > 0, degenerate at c = 0; "
          "witness rows reproduced (the frame ratios themselves are Java-computed, not rebuilt here)", got == exp and bound_rule, {"rows": {str(k): [str(x) for x in v] for k, v in got.items()}})
safe("10 phase diagram", s10)

# ============================================================================ 11. P1 stack (T3305-T3306)
def s11():
    cache = EV / "p1_stack_cache"; prof = [l.split("\t") for l in (cache / "profile.tsv").read_text().split("\n") if l and not l.startswith("#")]
    man = [l.split("\t") for l in (cache / "manifest.tsv").read_text().split("\n") if l and not l.startswith("#")]
    hok = []
    for op, inp, h in man:
        key = op + "__" + re.sub(r"[\[\] ]", "", inp).replace("/", "_").replace(",", "_"); f = cache / (key + ".tsv")
        hok.append(f.exists() and hashlib.sha256(f.read_bytes()).hexdigest() == h)
    st = {(p[0], p[1]): p[7] for p in prof}; rep = {(p[0], p[1]): p[8] for p in prof}
    s71ok = all(rep.get(k) == "REPRODUCED" for k in [("spinTransport63", "[3/4]"), ("speciesPolarisation67", "[3/4]"), ("productTriple67", "[5, 3/4, 3, 1]"),
                                                      ("majoranaProduct67", "[5, 3/4, 1]"), ("localGauge68", "[1, 4]"), ("familyCommutant68", "[5, 3/4, 0]")])
    def rowvals(op, inp, task):
        key = op + "__" + re.sub(r"[\[\] ]", "", inp).replace("/", "_").replace(",", "_"); out = []
        for l in (cache / (key + ".tsv")).read_text().split("\n"):
            c = l.replace(",", " ").split()
            if c and c[0] == str(task): out.append([F(x) for x in c[1:]])
        return out
    # m = 8 certificate arithmetic: p^3 <= L <= U <= q^3, u = 11/10 q, u^3 > U
    c8 = rowvals("mtwoCertificate72", "[8, 11/10]", 3306)
    m8 = False; det = {}
    if len(c8) >= 3:
        s, Lb, Ub, p, q = c8[0][1], c8[1][0], c8[1][1], c8[1][2], c8[1][3]; u = c8[2][0]
        m8 = s == 6121 and p ** 3 <= Lb <= Ub <= q ** 3 and u == F(11, 10) * q and u ** 3 > Ub; det = {"s": str(s), "L": str(Lb), "U": str(Ub), "p": str(p), "q": str(q), "u": str(u)}
    c6 = rowvals("mtwoCertificate71", "[6, 11/10]", 3143); c7 = rowvals("mtwoCertificate71", "[7, 11/10]", 3143)
    ok = all(hok) and all(v == "OK" for v in st.values()) and s71ok and m8 and len(c6) > 0 and len(c7) > 0
    check("11 P1 stack: all entries OK, cache hashes match the (op, input)-keyed manifest; the six Session 71 entries REPRODUCED; m = 8 certificate arithmetic exact "
          "(independent lambda_max(A_8) NOT_RUN_RESOURCE_LIMIT in Python)", ok, {"status": {"%s %s" % k: v for k, v in st.items()}, "hash_ok": hok, "m8": det})
safe("11 P1 stack", s11)

# ============================================================================ 12-13. typed graph re-propagation, STRUCT table, mutation tests (T3454-T3459)
def struct_eval(G, nodes, E, wit_of, cmp):
    from graph71 import Ev
    ev = Ev(nodes, set(E)); out = {}
    for p in ["P1", "P2", "P3", "P4", "P5", "P6", "P7", "P8", "P9"]:
        tier = "STRUCT72" if p in ("P1", "P7", "P8", "P9") else "STRUCT"; comps = {}; blocking = []; allg = True; onlyc = True
        for s in range(1, 12):
            i = "%s.%s.S%d" % (p, tier, s); st = ev.status(i); orb = any(nodes[x]["orbit"] for x in ev.cone(i))
            if st == 0: code = 1 if orb else 0
            elif st == 1: code = 2
            else:
                labels = {nodes[b]["own_claim"] for b in ev.blockers(i)} & {"NO_GO_SCOPED", "UNDERDETERMINED", "FALSIFIED"}; code = 3 if labels else 4
            w = wit_of(p, s); cw = cmp.get("S%d" % s)
            cc = 0 if w in (None, "-") else 3 if cw is None else 1 if cw == w else 2
            good = code <= 1 and cc in (0, 1)
            if not good: allg = False; blocking.append("S%d" % s)
            if code >= 3 or cc >= 2: onlyc = False
            comps["S%d" % s] = (code, cc)
        out[p] = {"outcome": "STRUCTURAL_SM_DERIVED" if allg else "STRUCTURAL_SM_CONDITIONAL" if onlyc else "BLOCKED", "blocking": blocking, "comps": comps}
    return out
def comparator_witnesses():  # the only place the verifier reads the comparator (final evaluator)
    return json.loads((AUD / (CMP + ".json")).read_text())["struct_witnesses"]
def s12():
    G = json.loads((AUD / "TASK3301_PLUS_TYPED_GRAPH.json").read_text()); nodes = {n["id"]: n for n in G["nodes"]}
    ext = [n["id"] for n in G["nodes"] if n["kind"] == "EXT"]; au = {x for x in ext if nodes[x]["adoption"] != "NONE"}
    from graph71 import Ev
    STN = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
    eva, evx = Ev(nodes, au), Ev(nodes, set(ext))
    diff = [i for i in nodes if STN[eva.status(i)] != nodes[i]["status_author"] or STN[evx.status(i)] != nodes[i]["status_all_extensions"]]
    ST = G["struct_table"]["states"]
    wit = lambda st: (lambda p, s: ST[st][p]["components"]["S%d" % s]["witness"])
    cmp = comparator_witnesses()
    mism = []
    for state, E in (("author", au), ("all_extensions", set(ext))):
        r = struct_eval(G, nodes, E, wit(state), cmp)
        for p, v in r.items():
            j = ST[state][p]
            if v["outcome"] != j["outcome"] or v["blocking"] != j["blocking"] or any(v["comps"]["S%d" % s] != (j["components"]["S%d" % s]["code"], j["components"]["S%d" % s]["comparator"]) for s in range(1, 12)):
                mism.append((state, p))
    adopt = {x[2:]: nodes[x]["adoption"] for x in ext if x[2:].startswith(("X18", "X19"))}
    x19 = [nodes[x]["resolution"] for x in ext if x[2:] == "X19"]
    author = {p: ST["author"][p]["outcome"] for p in ST["author"]}
    ok = (G["n_nodes"] == 589 and not G["violations"] and not diff and not mism and all(v == "NONE" for v in adopt.values()) and x19 == ["NATIVE_RESOLUTION"]
          and all(author[p] == "BLOCKED" for p in author))
    check("12 typed graph v7 (589 nodes, 0 violations): independent re-propagation reproduces every node status (author + all extensions); recomputed STRUCT table "
          "(codes, comparator codes, blocking, outcomes) equals the Java table for all nine paths; X18.* NONE, X19 NONE + NATIVE_RESOLUTION; all nine paths BLOCKED (author)",
          ok, {"status_diffs": diff[:10], "struct_mismatch": mism, "adoption": adopt, "author": author})
    # 13. mutation self-tests on the gate semantics
    r_t = struct_eval(G, nodes, set(ext), lambda p, s: "su3:8,su2:2,u1:1" if s == 1 and p == "P7" else wit("all_extensions")(p, s), cmp)
    r_e = struct_eval(G, nodes, set(ext), wit("all_extensions"), {})
    m_ok = r_t["P7"]["comps"]["S1"][1] == 2 and "S1" in r_t["P7"]["blocking"] and r_t["P7"]["outcome"] == "BLOCKED" and \
           all(v["outcome"] != "STRUCTURAL_SM_DERIVED" for v in r_e.values()) and all(r_e["P7"]["comps"]["S%d" % s][1] == 3 for s in (1, 2, 3, 4, 5, 7, 9))
    check("13 gate mutation tests: a tampered S1 witness on P7 gives comparator code 2 and blocks S1; an empty comparator gives code 3 on every witnessed component and no path is DERIVED",
          m_ok, {"tampered_P7": r_t["P7"]["comps"]["S1"], "empty_cmp_P7": [r_e["P7"]["comps"]["S%d" % s][1] for s in range(1, 12)]})
safe("12 typed graph / 13 mutation", s12)

# ============================================================================ 14. task records (T3456-T3458)
def s14():
    import records72
    recs = json.loads((ROOT / "TASK3301_PLUS_TASK_RECORDS.json").read_text())["records"]
    ok = records72.check(recs)
    from collections import Counter
    check("14 task records: T3301..T3470 exactly once, closed status enum, NO_GO sub-labels, path and STRUCT tags", ok, dict(Counter(r["status"] for r in recs)))
safe("14 task records", s14)

n_pass = sum(c["pass"] for c in checks)
summary = {"session": 72, "verifier": "tools/session72/verify_session72.py", "tree": TREE, "checks": checks, "passed": n_pass, "total": len(checks), "seconds": round(time.time() - t0, 1),
           "never_calls_java": True}
OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(summary, indent=1, default=str) + "\n")
print("SUMMARY %d/%d PASS in %.1f s" % (n_pass, len(checks), time.time() - t0))
sys.exit(0 if n_pass == len(checks) else 1)
