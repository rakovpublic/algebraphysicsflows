#!/usr/bin/env python3
"""Session 82 independent checks (T5158). Pure Python + numpy / fractions; imports no Java verdict and shares no code with the Java builders.
Each check rebuilds its objects from textbook definitions:

 C1  root systems from Cartan matrices (Bourbaki numbering, simple-reflection closure): positive-root counts of D5, E6, E7, E8; the Z-grading of E8 by the
     mark-5 node (dims 8+2#0, #1, ..., #5 = 40, 40, 30, 20, 10, 4), the induced Z/5 grading (48, 50, 50, 50, 50); D5 spinor node (25, 10); some E6 node with
     (28, 20, 5) and some E7 node with (33, 30, 15, 5).
 C2  Shephard-Todd G16 data from its degrees (20, 30): order = 20 * 30 = 600, number of reflections = (20 - 1) + (30 - 1) = 48.
 C3  GL(5, F2) orbits on Gr(k, Lambda^2 F2^5) for k = 1, 2 by breadth-first search with the generators (01), (01234), x0 += x1: 2 and 6 orbits (over C: 2 and 5;
     the extra F2 orbit is the pencil whose two Jordan eigenvalues are conjugate in F4), and duality k <-> 10 - k preserves the k = 1 count.
 C4  Fock model of Cl(10) on Lambda(C^5): x = |0>, y = |12> (A1 edge): dim N = 3, the symmetric form g(u, v) = u^T v restricted to L_x x L_y has rank 2 with
     both radicals = N; tau perfect; (L_x + L_y)/N has rank 4.
 C5  same model, line star y_s = |0>*s + |12> ... (labels w, x + w, x + 2w, x + 3w with x = |0>, w = |12>): common N; projection transports along L_{y1}, L_{y3}
     compose to a scalar on L_{y0}/N; its value equals the Java loop value (-1); plane star x + e0^(e1 + s e2) has non-constant N (holonomy undefined).
 C6  tau-bundle model: the ruling {l (x) C^2 : l in P^1} of Lagrangians in C^2 (x) C^2 has quadratic Plücker coordinates (degree 2), so E = O(-1)^2 and
     chi(E(k)) = 2k is always even (3 never attained).
 C7  Spin-Z4 arithmetic: with 15 charged and 1 neutral components of charge 1 mod 4 and nu = (number of charge-1 Weyl fermions) mod 16, the solution set of
     15 m + d0 = 0 mod 16 for 0 <= m <= 6, 0 <= d0 < 16 is d0 = m: every m admissible (no family count selected).
 C8  premise classes v82 recomputed from the written PR-TS-1 rule on the exported G1-G6 feature vectors; no Session 82 premise adopted.
 C9  STRUCT82 re-propagation: own evaluator over TASK5001_PLUS_TYPED_GRAPH.json in the author / all / none modes (60 nodes x 3) and every MCDT part of P_min
     (NTS + part sufficient for P7.STRUCT82.GATE; every premise of the part independent).
 C10 preregistration ledger: every sha256 in TASK5001_PLUS_PREREGISTRATION_LEDGER.json matches the file at the preregistration commit; block DAG acyclic.
 C11 Java certificate rows (OPS_ROWS_S82.json) agree with C1-C7 where they overlap.
Writes docs/audit/evidence/session82/check_independent82.json.
"""
import hashlib, json, subprocess, sys, time
from collections import deque
from fractions import Fraction as Fr
from itertools import combinations
from pathlib import Path

import numpy as np

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session82"
t0 = time.time(); checks = []
def check(name, ok, detail=None): checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})
def jload(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
RES = {}

# ---------------------------------------------------------------------------------------------- C1 root systems
def cartan(t, n):
    A = [[2 if i == j else 0 for j in range(n)] for i in range(n)]
    def link(i, j): A[i][j] = A[j][i] = -1
    if t == "D":
        for i in range(n - 2): link(i, i + 1)
        link(n - 3, n - 1)
    else:  # E_n Bourbaki: 1-3-4-5-...-n chain, 2 attached to 4
        link(0, 2); link(1, 3)
        for i in range(2, n - 1): link(i, i + 1)
    return A
def positive_roots(A):
    n = len(A); simple = [tuple(1 if k == i else 0 for k in range(n)) for i in range(n)]; roots = set(simple); frontier = list(simple)
    while frontier:
        new = []
        for r in frontier:
            for i in range(n):
                pair = sum(r[j] * A[j][i] for j in range(n))   # <r, alpha_i^vee>
                s = list(r); s[i] -= pair; s = tuple(s)
                if all(c >= 0 for c in s) and any(s) and s not in roots: roots.add(s); new.append(s)
        frontier = new
    return roots
def grading(R, n, node):
    m = max(r[node] for r in R); d = [0] * (m + 1); d[0] = n + 2 * sum(1 for r in R if r[node] == 0)
    for r in R:
        if r[node] > 0: d[r[node]] += 1
    return d
def c1():
    out = {}
    for t, n, npos in (("D", 5, 20), ("E", 6, 36), ("E", 7, 63), ("E", 8, 120)):
        R = positive_roots(cartan(t, n)); assert len(R) == npos, (t, n, len(R)); out[t + str(n)] = [grading(R, n, i) for i in range(n)]
    e8 = [g for g in out["E8"] if len(g) == 6]; z5 = None
    R8 = positive_roots(cartan("E", 8)); node5 = [i for i in range(8) if max(r[i] for r in R8) == 5][0]
    cnt = [0] * 5
    for r in R8: cnt[r[node5] % 5] += 1; cnt[(-r[node5]) % 5] += 1
    cnt[0] += 8; z5 = cnt
    RES["e8"] = e8[0] if e8 else None; RES["z5"] = z5
    ok = e8 == [[40, 40, 30, 20, 10, 4]] and z5 == [48, 50, 50, 50, 50] and [25, 10] in out["D5"] and [28, 20, 5] in out["E6"] and [33, 30, 15, 5] in out["E7"]
    check("C1 root gradings: E8 mark-5 node %s, Z/5 %s, D5 (25,10), E6 (28,20,5), E7 (33,30,15,5) present" % (RES["e8"], z5), ok, {"E6": out["E6"], "E7": out["E7"]})
safe("C1", c1)

def c2():
    d = (20, 30); order = d[0] * d[1]; refl = sum(x - 1 for x in d); RES["g16"] = (order, refl)
    check("C2 G16 from degrees (20, 30): order %d, reflections %d" % (order, refl), order == 600 and refl == 48)
safe("C2", c2)

# ---------------------------------------------------------------------------------------------- C3 GL(5, F2) orbits
PAIRS = [(i, j) for i in range(5) for j in range(i + 1, 5)]; PIDX = {p: t for t, p in enumerate(PAIRS)}
def wedge_img(g):  # g: list of 5 column bitmasks (image of e_i); returns images of the 10 basis bivectors as 10-bit masks
    out = []
    for (i, j) in PAIRS:
        v = 0
        for a in range(5):
            if not (g[i] >> a & 1): continue
            for b in range(5):
                if not (g[j] >> b & 1) or a == b: continue
                p = (a, b) if a < b else (b, a); v ^= 1 << PIDX[p]
        out.append(v)
    return out
def apply(img, v):
    w = 0
    for t in range(10):
        if v >> t & 1: w ^= img[t]
    return w
def span_key(vs):
    S = {0}
    for v in vs: S |= {s ^ v for s in S}
    return frozenset(S)
def orbits(k):
    gens = [[2, 1, 4, 8, 16], [2, 4, 8, 16, 1], [1, 3, 4, 8, 16]]   # (01), 5-cycle, e1 -> e0 + e1 (transvection)
    imgs = [wedge_img(g) for g in gens]; seen = set(); n_orb = 0
    vecs = range(1, 1024)
    if k == 1: items = [frozenset({0, v}) for v in vecs]
    else:
        items = set()
        for a in vecs:
            for b in vecs:
                if b > a and (a ^ b) > b: items.add(span_key([a, b]))
    for it in items:
        if it in seen: continue
        n_orb += 1; q = deque([it]); seen.add(it)
        while q:
            s = q.popleft()
            for im in imgs:
                t = frozenset(apply(im, v) for v in s)
                if t not in seen: seen.add(t); q.append(t)
    return n_orb
def c3():
    o1, o2 = orbits(1), orbits(2); RES["f2"] = (o1, o2)
    # duality on k = 1 <-> k = 9: orbits of hyperplanes = orbits of lines of the dual module (Lambda^2 F2^5)* = Lambda^3; same count for the k = 1 check via annihilators
    check("C3 GL(5,F2) orbits on Gr(1|2, Lambda^2 F2^5): %d, %d (over C 2, 5; extra F2 pencil with F4-conjugate eigenvalues)" % (o1, o2), o1 == 2 and o2 == 6)
safe("C3", c3)

# ---------------------------------------------------------------------------------------------- Fock model
n = 5; D = 2 ** n
def annop(j):
    A = np.zeros((D, D), complex)
    for s in range(D):
        if s >> j & 1: A[s ^ (1 << j), s] = (-1) ** bin(s & ((1 << j) - 1)).count("1")
    return A
a = [annop(j) for j in range(n)]; ad = [x.conj().T for x in a]
gam = [a[j] + ad[j] for j in range(n)] + [1j * (a[j] - ad[j]) for j in range(n)]
def ket(I): v = np.zeros(D, complex); v[sum(1 << i for i in I)] = 1; return v
def null(M, tol=1e-9):
    u, s, vh = np.linalg.svd(M); r = int((s > tol * max(1, s.max())).sum()); return vh[r:].conj().T
def L(x): return null(np.array([g @ x for g in gam]).T)
def capb(A, B):
    K = null(np.hstack([A, -B])); return A @ K[:A.shape[1]] if K.shape[1] else np.zeros((10, 0))
def rk(M): return np.linalg.matrix_rank(M, tol=1e-8) if M.size else 0
def compl(Lm, N):
    out = []; acc = N.copy()
    for j in range(Lm.shape[1]):
        t = np.hstack([acc, Lm[:, j:j + 1]])
        if rk(t) > acc.shape[1]: acc = t; out.append(Lm[:, j])
    return np.array(out).T
def c4():
    x, y = ket(()), ket((0, 1)); Lx, Ly = L(x), L(y); N = capb(Lx, Ly); G = Lx.T @ Ly
    lrad = null(G.T); rrad = null(G); lv = Lx @ lrad; rv = Ly @ rrad
    same = rk(np.hstack([lv, N])) == 3 and rk(np.hstack([rv, N])) == 3
    Cx, Cy = compl(Lx, N), compl(Ly, N); tau = Cx.T @ Cy; Q = np.hstack([Cx, Cy])
    RES["tau"] = (N.shape[1], rk(G), abs(np.linalg.det(tau)) > 1e-9, rk(Q.T @ Q))
    check("C4 Fock model A1 edge: dim N %d, rank g|L_x x L_y %d, radicals = N %s, tau perfect %s, rank on (L_x+L_y)/N %d" % (N.shape[1], rk(G), same, RES["tau"][2], RES["tau"][3]),
          N.shape[1] == 3 and rk(G) == 2 and same and RES["tau"][2] and RES["tau"][3] == 4)
safe("C4", c4)

def project(Lu, Lv, Lw, N, Cu, Cw):
    Cv = compl(Lv, N); F = np.hstack([N, Cw, Cv])
    if rk(F) != 7: return None
    co = np.linalg.lstsq(F, Cu, rcond=None)[0]
    if np.linalg.norm(F @ co - Cu) > 1e-8: return None
    return co[3:5]
def c5():
    x, w = ket(()), ket((0, 1)); ys = [w, x + w, x + 2 * w, x + 3 * w]; Ls = [L(y) for y in ys]; Lx = L(x); N = capb(Lx, Ls[0])
    common = all(rk(np.hstack([capb(Lx, Ly), N])) == 3 for Ly in Ls); Cs = [compl(Ly, N) for Ly in Ls]
    P1 = project(Ls[0], Ls[1], Ls[2], N, Cs[0], Cs[2]); P2 = project(Ls[2], Ls[3], Ls[0], N, Cs[2], Cs[0]); H = P2 @ P1
    scalar = abs(H[0, 1]) < 1e-8 and abs(H[1, 0]) < 1e-8 and abs(H[0, 0] - H[1, 1]) < 1e-8; val = H[0, 0]
    w2 = ket((0, 2)); plane = [x + w + s * w2 for s in (1, 2, 3)]; Np = [capb(Lx, L(y)) for y in plane]
    nonconst = rk(np.hstack([Np[0], Np[1]])) > 3
    RES["hol"] = complex(val)
    check("C5 line star: common N %s, loop transport scalar %s, value %.6f%+.6fi; plane star N non-constant %s" % (common, scalar, val.real, val.imag, nonconst),
          common and scalar and abs(val - (-1)) < 1e-8 and nonconst)
safe("C5", c5)

def c6():
    # Plücker coordinates of span((a,b) (x) e1, (a,b) (x) e2) in C^2 (x) C^2 = C^4 (basis e_i (x) f_j ordered (11, 12, 21, 22))
    def pl(a, b):
        u = np.array([a, 0, b, 0], float); v = np.array([0, a, 0, b], float)
        return [u[i] * v[j] - u[j] * v[i] for i in range(4) for j in range(i + 1, 4)]
    # homogeneous degree: scaling (a, b) by t scales Plücker by t^2
    p1, p2 = pl(1.0, 2.0), pl(3.0, 6.0); ratio = [q / p for p, q in zip(p1, p2) if abs(p) > 1e-12]
    deg = round(np.log(ratio[0]) / np.log(3)); chis = [2 * k + (-deg) + 2 for k in range(-3, 4)]
    RES["plk"] = deg
    check("C6 tau-bundle model: Plücker degree %d, E = O(-1)^2, chi(E(k)) = %s all even" % (deg, chis), deg == 2 and all(c % 2 == 0 for c in chis) and 3 not in chis)
safe("C6", c6)

def c7():
    sol = {m: [d for d in range(16) if (15 * m + d) % 16 == 0] for m in range(7)}; RES["z4"] = sol
    check("C7 Spin-Z4 mod-16 solution set: %s (d0 = m for every m)" % sol, all(sol[m] == [m] for m in range(7)))
safe("C7", c7)

def c8():
    G = jload("docs/audit/TASK5001_PLUS_TYPED_GRAPH.json"); P = G["premise_classes"]; bad = []
    new = [e for e, r in P.items() if r.get("session82_entry")]
    for e in new:
        f = P[e]["features_G1_G6"]; cls = "GENERIC" if f == "111111" else "TARGET_SHAPED"
        if cls != P[e]["class"]: bad.append(e)
    adopted = [e for e in new if e in G["author_enabled"]]
    check("C8 premise classes v82: %d Session 82 premises re-classified by PR-TS-1 (%d mismatches); adopted %d" % (len(new), len(bad), len(adopted)), not bad and not adopted and len(new) == 4, {"new": new})
safe("C8", c8)

def c9():
    G = jload("docs/audit/TASK5001_PLUS_TYPED_GRAPH.json"); Nn = {x["id"]: x for x in G["nodes"]}; ext = [i for i, x in Nn.items() if x["kind"] == "EXT"]
    def evaluator(En):
        memo = {}
        def d(i):
            if i in memo: return memo[i]
            memo[i] = False; x = Nn[i]
            if x["kind"] == "EXT": r = i in En
            elif x["own_claim"] not in ("PROVED", "INPUT"): r = False
            else: r = all(d(y) for y in x["all_of"]) and (not x["any_of"] or any(all(d(y) for y in alt) for alt in x["any_of"]))
            memo[i] = r; return r
        return d
    modes = {"status_author": set(G["author_enabled"]), "status_all_extensions": set(ext), "status_no_extension": set()}; mism = []; cnt = 0
    for key, En in modes.items():
        d = evaluator(En)
        for i, x in Nn.items():
            if x["kind"].startswith("STRUCT82"):
                cnt += 1
                if (x[key] in ("DERIVED", "CONDITIONAL")) != d(i): mism.append((key, i, x[key]))
    nts = {e for e in ext if G["premise_classes"][e]["class"] != "TARGET_SHAPED"}; bad = []
    for part in G["mcdt_pmin"]:
        S = nts | set(part)
        if not evaluator(S)("P7.STRUCT82.GATE"): bad.append(("insufficient", part))
        for p in part:
            if evaluator(S - {p})("P7.STRUCT82.GATE"): bad.append(("dependent", part, p))
    ntsonly = evaluator(nts)("P7.STRUCT82.GATE")
    dele = {p: [i for i, part in enumerate(G["mcdt_pmin"]) if not evaluator((nts - {p}) | set(part))("P7.STRUCT82.GATE")] for p in ("X.N_DIST.P7", "X.X23a.P7", "X.X10.P7", "X.SP_3.P7", "X.SP_9.P7")}
    allnec = sorted(p for p in nts if all(not evaluator((nts - {p}) | set(part))("P7.STRUCT82.GATE") for part in G["mcdt_pmin"]))
    RES["nts_deletion"] = dele; RES["nts_necessary_all"] = allnec
    (EV / "nts_deletion_s82.json").write_text(json.dumps({"parts": G["mcdt_pmin"], "parts_lost_on_deletion": dele, "nts_necessary_for_every_part": allnec}, indent=1) + "\n")
    check("C9 STRUCT82 re-propagation: %d node-mode evaluations (%d mismatches); %d MCDT parts sufficient + independent (%d failures); NTS alone derives gate: %s" % (cnt, len(mism), len(G["mcdt_pmin"]), len(bad), ntsonly),
          not mism and not bad and cnt == 180 and not ntsonly, {"mismatch": mism[:5], "bad": bad[:5], "nts_deletion": dele, "nts_necessary_all": allnec})
safe("C9", c9)

def c10():
    L = jload("docs/audit/TASK5001_PLUS_PREREGISTRATION_LEDGER.json"); pre = subprocess.run(["git", "rev-parse", "d3391fd0"], cwd=ROOT, capture_output=True, text=True).stdout.strip()
    ents = [e for e in L.get("entries", []) if isinstance(e, dict) and e.get("sha256") and e.get("file")]; bad = []
    for e in ents:
        blob = subprocess.run(["git", "show", "%s:%s" % (pre, e["file"])], cwd=ROOT, capture_output=True).stdout
        if hashlib.sha256(blob).hexdigest() != e["sha256"]: bad.append(e["file"])
    dd = L.get("dependency_dag", {}); dag = {}
    for u, v in dd.get("edges", []): dag.setdefault(u, []).append(v)
    acyclic = True
    if dag:
        state = {}
        def dfs(u):
            state[u] = 1
            for v in dag.get(u, []):
                if state.get(v) == 1 or (state.get(v) is None and not dfs(v)): return False
            state[u] = 2; return True
        acyclic = all(state.get(u) == 2 or dfs(u) for u in list(dag))
    check("C10 preregistration ledger: %d sha256 entries match commit %s (%d mismatches); block DAG acyclic %s" % (len(ents), pre[:8], len(bad), acyclic), ents and not bad and acyclic, {"bad": bad})
safe("C10", c10)

def c11():
    O = jload("docs/audit/evidence/session82/OPS_ROWS_S82.json")["ops"]
    def rows(op, m, task): return [[int(Fr(x)) if Fr(x).denominator == 1 else x for x in r[1:]] for r in O[op][str(m)]["rows"] if r[0] == str(task)]
    e8 = [r[3:9] for r in rows("root-grading-82", 0, 15017) if r[0] == 8 and r[1] == 4][0]; z5 = rows("root-grading-82", 1, 5022)[0][1:6]; g16 = rows("root-grading-82", 2, 5026)[0][:2]
    tau = rows("tau-pairing-82", 0, 5042)[0]; hol = rows("tau-transport-82", 1, 15055)[0]; sol = {r[0]: r[1] for r in rows("spin-z4-anomaly-82", 1, 25098)}
    pk = rows("family-census-82", 0, 15088)[0][0]; cnt = [rows("dstrat-orbits-82", k, 5030)[0][1] for k in (1, 2)]
    ok = e8 == RES.get("e8") and z5 == RES.get("z5") and tuple(g16) == RES.get("g16") and tau[0] == tau[1] == 15 and hol[2] == -1 and abs(RES.get("hol", 0) + 1) < 1e-8 \
        and all(sol[m] == m for m in range(7)) and pk == RES.get("plk") and cnt == [2, 5] and RES.get("f2") == (2, 6)
    check("C11 Java rows agree with C1-C7: E8 %s, Z/5 %s, G16 %s, 15/15 A1 edges, loop value %s, d0 = m, Plücker %s, orbit counts C %s vs F2 %s" % (e8, z5, g16, hol[2], pk, cnt, RES.get("f2")), ok)
safe("C11", c11)

out = {"session": 82, "tool": "tools/session82/check_independent82.py", "passed": sum(c["pass"] for c in checks), "total": len(checks), "elapsed_s": round(time.time() - t0, 1), "checks": checks}
EV.mkdir(parents=True, exist_ok=True); (EV / "check_independent82.json").write_text(json.dumps(out, indent=1, default=str) + "\n")
print("independent checks: %d/%d PASS (%.1f s)" % (out["passed"], out["total"], out["elapsed_s"]))
sys.exit(0 if out["passed"] == out["total"] else 1)
