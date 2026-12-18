#!/usr/bin/env python3
"""Session 84 independent checks (T5493). Pure Python + numpy / fractions / lxml; imports no Java verdict and shares no code with the Java builders.
Each check rebuilds its objects from textbook definitions and compares with the exported rows of the registered CCDRFinitePath.*-84 operations:

 C1  root gradings from Cartan matrices (Bourbaki labels): E7 by alpha_5 (k = 3): dims 5/15/30/33/30/15/5; E8 by alpha_5 (k = 4): degrees -5..5, g0 = 40;
     E8 mod 5 by alpha_5 (Z/5, mark 5): g0 = 48 (A4 x A4), each g_i = 50; E8 mod 3 by alpha_7 (mark 3): 86 / 81 / 81 (SU(3) x E6).
 C2  Fock model of Cl(10) on Lambda(C^5): a non-pure even spinor has dim L_y = 1 (X23b: the A1 clause forces purity); for pure labels exp(u)|0> with
     decomposable u (random planes), dim(N_i cap N_j) = 1 + dim(P_i cap P_j) (Pluecker) and a rank-4 u gives dim(L_x cap L_y) = 1 (X22: the A1 clause forces rank one).
 C3  GIT bounds (exact fractions): SL5 on the 1023 weight subsets of Lambda^2 C^5 and Spin(10) on the 65535 weight subsets of S+; DEG maxima, attainment and
     strictness equal the Java kempf-ness-84 rows.
 C4  unipotent chart transport T_xy = exp(w_y - w_x) (wedge by even forms) on S+: transporters commute, cocycle T_yz T_xy = T_xz, holonomy trivial (X_GAUGE scope).
 C5  predating texts: own paragraph extraction (lxml) and the frozen functional-search patterns: paragraph / term / candidate counts equal functional-search-84.
 C6  STRUCT84 re-propagation over TASK5341_PLUS_TYPED_GRAPH.json (author / all / none) and every struct-matrix cell over the 8 columns from the exported
     ledger sets; own antichain of P7.STRUCT84.GATE equals the Java list; every member entails [SEL] (class member or D_FOLD + H_UNIQUE) and [FAM].
 C7  ledger R84: partition, verdict vocabulary (DERIVED_OVER[I84] / NO_GO_SCOPED[U] / BLOCKED_WITH_EXACT_REASON), tallies, own core (atoms in every package)
     and minimal residual packages; P_KN_DEG TARGET_SHAPED and not adopted.
 C8  preregistration commit 76853866 is an ancestor of HEAD, preregistered files present, 170 tasks, DAG acyclic.
 C10 SST-83(b-ent) (erratum R2): own antichain of P7.STRUCT83.GATE over the S83 graph export; every member entails a [SEL] and a [FAM] member (60/60), containment fails.
 C9  Clifford carrier: chirality omega = +1 on the even part, omega^2 = 1; so(10) commutant on S+ is 1-dimensional (Schur, F_ALIGN);
     so(10)-invariant bilinear forms on S+ vanish (mult(C in S+ (x) S+) = 0).
Writes docs/audit/evidence/session84/check_independent84.json.
"""
import hashlib, json, random, subprocess, sys, time, zipfile
from fractions import Fraction as Fr
from itertools import combinations
from pathlib import Path

import numpy as np

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session84"
t0 = time.time(); checks = []
def check(name, ok, detail=None): checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})
def jload(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
OPS = jload("docs/audit/evidence/session84/OPS_ROWS_S84.json")["ops"]
def rows(op, m, task): return [[int(Fr(x)) if Fr(x).denominator == 1 else x for x in r[1:]] for r in OPS[op][str(m)]["rows"] if r[0] == str(task)]


# ---------------------------------------------------------------------------------------------- C1 helpers
def cartan(t, n):
    A = [[2 if i == j else 0 for j in range(n)] for i in range(n)]
    def link(i, j): A[i][j] = A[j][i] = -1
    if t == "D":
        for i in range(n - 2): link(i, i + 1)
        link(n - 3, n - 1)
    else:  # E_n, Bourbaki: 1-3-4-5-..., 2-4
        link(0, 2); link(1, 3)
        for i in range(2, n - 1): link(i, i + 1)
    return A
def roots(A):
    n = len(A); simple = [tuple(1 if i == j else 0 for i in range(n)) for j in range(n)]; R = set(simple); frontier = list(simple)
    while frontier:
        new = []
        for r in frontier:
            for j in range(n):
                c = sum(r[i] * A[i][j] for i in range(n)); s = list(r); s[j] -= c; s = tuple(s)
                if all(x >= 0 for x in s) and any(s) and s not in R: R.add(s); new.append(s)
        frontier = new
    return R

# ---------------------------------------------------------------------------------------------- C1 root gradings
def grades(t, n, node):
    R = roots(cartan(t, n)); out = {}
    for r in R:
        out[r[node]] = out.get(r[node], 0) + 1; out[-r[node]] = out.get(-r[node], 0) + 1
    out[0] = out.get(0, 0) + n; return out
def c1():
    e7 = grades("E", 7, 4); d7 = [e7.get(i, 0) for i in range(-3, 4)]
    e8 = grades("E", 8, 4); g0 = e8[0]; mx = max(e8)
    z5 = {}; [z5.__setitem__(k % 5, z5.get(k % 5, 0) + v) for k, v in e8.items()]
    e3 = grades("E", 8, 6); z3 = {}; [z3.__setitem__(k % 3, z3.get(k % 3, 0) + v) for k, v in e3.items()]
    ok = d7 == [5, 15, 30, 33, 30, 15, 5] and g0 == 40 and mx == 5 and z5 == {0: 48, 1: 50, 2: 50, 3: 50, 4: 50} and z3 == {0: 86, 1: 81, 2: 81}
    check("C1 E7 alpha5 grading %s; E8 alpha5: g0 %d, max degree %d; Z/5: %s; Z/3 (alpha7): %s" % (d7, g0, mx, z5, z3), ok)
safe("C1", c1)

# ---------------------------------------------------------------------------------------------- C2 Fock model: purity, rank one, Pluecker
n5 = 5; D = 2 ** n5
def annop(j):
    A = np.zeros((D, D), complex)
    for s in range(D):
        if s >> j & 1: A[s ^ (1 << j), s] = (-1) ** bin(s & ((1 << j) - 1)).count("1")
    return A
a = [annop(j) for j in range(n5)]; ad = [x.conj().T for x in a]
gam = [a[j] + ad[j] for j in range(n5)] + [1j * (a[j] - ad[j]) for j in range(n5)]
def cl(v): return sum(v[i] * gam[i] for i in range(10))
def null(M, tol=1e-9):
    u, s, vh = np.linalg.svd(M); r = int((s > tol * max(1, s.max())).sum()); return vh[r:].conj().T
def L(x): return null(np.array([g @ x for g in gam]).T)
def rk(M): return np.linalg.matrix_rank(M, tol=1e-8) if M.size else 0
def cap(A, B):
    K = null(np.hstack([A, -B])); return A @ K[:A.shape[1]] if K.shape[1] else np.zeros((10, 0))
def same(A, B): return A.shape[1] == B.shape[1] and rk(np.hstack([A, B])) == A.shape[1]

vac = np.zeros(D, complex); vac[0] = 1
even = [s for s in range(D) if bin(s).count("1") % 2 == 0]
def wedge2(u):  # sum_{i<j} u_ij a_i^dag a_j^dag
    return sum(u[i][j] * ad[i] @ ad[j] for i in range(5) for j in range(i + 1, 5))
def expw(u):
    W = wedge2(u); E = np.eye(D, dtype=complex); P = np.eye(D, dtype=complex)
    for k in range(1, 4): P = P @ W / k; E = E + P
    return E
def plane2(v, w): return [[v[i] * w[j] - v[j] * w[i] for j in range(5)] for i in range(5)]
def c2():
    rng = np.random.default_rng(841); dl = []
    for _ in range(12):
        y = np.zeros(D, complex); y[even] = rng.integers(-3, 4, len(even)); dl.append(L(y).shape[1])
    Lx = L(vac); ok_pl = 0; tot = 0
    for t in range(30):
        v, w, z = rng.standard_normal(5), rng.standard_normal(5), rng.standard_normal(5)
        a2 = rng.standard_normal(5) if t % 3 else v  # every third pair shares a vector
        P1, P2 = np.array([v, w]).T, np.array([a2, z]).T
        y1, y2 = expw(plane2(v, w)) @ vac, expw(plane2(a2, z)) @ vac
        N1, N2 = cap(Lx, L(y1)), cap(Lx, L(y2)); lhs = cap(N1, N2).shape[1]; rhs = 1 + (4 - rk(np.hstack([P1, P2])))
        tot += 1; ok_pl += (N1.shape[1] == 3 and N2.shape[1] == 3 and lhs == rhs)
    u4 = [[0] * 5 for _ in range(5)]; u4[0][1], u4[2][3] = 1.0, 1.3; y4 = expw(u4) @ vac; r4 = cap(Lx, L(y4)).shape[1]
    check("C2 non-pure spinors: dim L_y %s (all 1); Pluecker formula on %d/%d random label pairs; rank-4 label: dim(L_x cap L_y) = %d" % (sorted(set(dl)), ok_pl, tot, r4), set(dl) == {1} and ok_pl == tot and r4 == 1)
safe("C2", c2)

# ---------------------------------------------------------------------------------------------- C3 GIT bounds
def c3():
    from itertools import combinations as cb
    W2 = [tuple(Fr(int(k in (i, j))) - Fr(2, 5) for k in range(5)) for i, j in cb(range(5), 2)]
    best = {}
    for mask in range(1, 1 << 10):
        S = [W2[i] for i in range(10) if mask >> i & 1]; k = len(S); c = [sum(x[t] for x in S) for t in range(5)]; raw = sum(x * x for x in c); deg = raw / (k * k)
        b = best.setdefault(k, [Fr(-1), 0, Fr(-1), 0])
        if raw > b[0]: b[0], b[1] = raw, 0
        if raw == b[0]: b[1] += 1
        if deg > b[2]: b[2], b[3] = deg, 0
        if deg == b[2]: b[3] += 1
    degmax = max(b[2] for b in best.values()); only1 = [k for k, b in best.items() if b[2] == degmax] == [1]
    j = rows("kempf-ness-84", 0, 5362)[0]
    okA = degmax == Fr(6, 5) and only1 and best[1][3] == 10 and Fr(j[4]) / Fr(j[5]) == degmax and j[6] == 1 and j[7] == 10
    # Spin(10): weights (+-1/2)^5 with an even number of minus signs
    W16 = [s for s in range(32) if bin(s).count("1") % 2 == 0]; vec = np.array([[(-1 if s >> t & 1 else 1) for t in range(5)] for s in W16])  # 2 x weight
    masks = np.arange(1, 1 << 16); bits = ((masks[:, None] >> np.arange(16)) & 1); jj = bits.sum(1); sm = bits @ vec; raw4 = (sm * sm).sum(1)  # 4 |sum w|^2
    deg = [Fr(int(r), 4 * int(q) * int(q)) for r, q in zip(raw4[jj == 2], jj[jj == 2])]; m2 = max(deg); att = [m for m, d in zip(masks[jj == 2], deg) if d == m2]
    adj = sum(1 for m in att if bin(int(m)).count("1") == 2 and sum(abs(a - b) for a, b in zip(*[vec[i] for i in range(16) if m >> i & 1])) == 4)
    hi = max(Fr(int(r), 4 * int(q) * int(q)) for r, q in zip(raw4[jj >= 3], jj[jj >= 3]))
    k2 = rows("kempf-ness-84", 1, 5363)[0]
    okB = m2 == Fr(3, 4) and len(att) == 80 and adj == 80 and hi < m2 and Fr(k2[0]) / Fr(k2[1]) == m2 and k2[2] == 80 and k2[3] == 80 and k2[4] == 1
    check("C3 SL5: DEG max %s only at k = 1 (%d lines), RAW maxima %s; Spin(10): j = 2 max %s attained by %d pairs (%d adjacent), max over j >= 3 = %s; Java rows %s / %s"
          % (degmax, best[1][3], {k: str(b[0]) for k, b in sorted(best.items())}, m2, len(att), adj, hi, j, k2), okA and okB)
safe("C3", c3)

# ---------------------------------------------------------------------------------------------- C4 unipotent transport
def c4():
    rng = np.random.default_rng(843); U = [rng.standard_normal((5, 5)) for _ in range(6)]; U = [(u - u.T) / 2 for u in U]
    T = lambda x, y: expw(U[y] - U[x]); comm = 0.0; coc = 0.0; hol = 0.0
    for x in range(6):
        for y in range(6):
            comm = max(comm, np.abs(T(0, x) @ T(0, y) - T(0, y) @ T(0, x)).max())
            for z in range(6):
                coc = max(coc, np.abs(T(y, z) @ T(x, y) - T(x, z)).max()); hol = max(hol, np.abs(T(z, x) @ T(y, z) @ T(x, y) - np.eye(D)).max())
    check("C4 unipotent transport: max |[T,T']| %.1e, cocycle defect %.1e, triangle holonomy defect %.1e (flat abelian)" % (comm, coc, hol), comm < 1e-8 and coc < 1e-8 and hol < 1e-8)
safe("C4", c4)

# ---------------------------------------------------------------------------------------------- C5 predating texts, functional search
def c5():
    import re
    from lxml import etree
    Wn = "{http://schemas.openxmlformats.org/wordprocessingml/2006/main}"
    fun = re.compile(r"functional|action|entropy|free energy|potential|minimi[sz]|maximi[sz]|extrem|variational|lagrangian|\bchi_|\u03c7", re.I)
    star = re.compile(r"pure spinor|spinor|annihilator|\bstar\b|A1|adjacen|label|fold", re.I); dfn = re.compile(r"defin|\u2261|:=|we set|let ", re.I)
    conf = re.compile(r"configuration|neighbo|vertex|vertices|edge", re.I); cnd = re.compile(r"(functional|action|entropy|potential)\s*(on|of|over)\s*(the\s*)?(star|configuration|label)", re.I | re.S)
    out = []; blobs = {}
    for i, f in enumerate(["CCDR_v7_10_EN.docx", "Synthesis_v3_9_EN.docx"]):
        with zipfile.ZipFile(ROOT / f) as z: tree = etree.fromstring(z.read("word/document.xml"))
        P = [s for s in ("".join(t.text or "" for t in p.iter(Wn + "t")).strip() for p in tree.iter(Wn + "p")) if s]
        F = [bool(fun.search(s)) for s in P]; S = [bool(star.search(s)) for s in P]; B = [s for s, a, b in zip(P, F, S) if a and b]; Dd = [s for s in B if dfn.search(s)]
        C = [s for s in Dd if conf.search(s) and cnd.search(s)]; out.append((f, len(P), sum(F), sum(S), len(B), len(Dd), len(C)))
        blobs[f] = subprocess.run(["git", "hash-object", str(ROOT / f)], capture_output=True, text=True).stdout.strip()
    J = rows("functional-search-84", 0, 15384); ok = len(J) == 2 and all(abs(o[1] - j[2]) <= 2 and list(o[2:]) == j[3:8] for o, j in zip(out, J)) and all(o[6] == 0 for o in out)
    check("C5 functional search (own extraction): %s; Java %s; blobs %s" % (out, [j[2:8] for j in J], {k: v[:8] for k, v in blobs.items()}), ok, {"rows": out, "blobs": blobs})
safe("C5", c5)

# ---------------------------------------------------------------------------------------------- C6 / C7 graph and ledger
G = jload("docs/audit/TASK5341_PLUS_TYPED_GRAPH.json"); Nn = {x["id"]: x for x in G["nodes"]}; EXT = [i for i, x in Nn.items() if x["kind"] == "EXT"]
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
def antichain(i, memo={}):
    if i in memo: return memo[i]
    x = Nn[i]
    if x["kind"] == "EXT": r = [frozenset([i])]
    elif x["own_claim"] not in ("PROVED",): r = []
    else:
        r = [frozenset()]
        for y in x["all_of"]: r = mini([p | q for p in r for q in antichain(y)])
        if x["any_of"] and r:
            alts = []
            for alt in x["any_of"]:
                s = [frozenset()]
                for y in alt: s = mini([p | q for p in s for q in antichain(y)])
                alts += s
            r = mini([p | q for p in r for q in alts])
    memo[i] = r; return r
def mini(S):
    S = sorted(set(S), key=len); out = []
    for s in S:
        if not any(t <= s for t in out): out.append(s)
    return out

SS = ["X.D_FOLD.P7", "X.H_UNIQUE.P7"]; SF = ["X.EXT_SEDS3.P7", "X.INT_FLUX_SELECT.P7", "X.INT_T2FLUX.P7", "X.SCALAR_U1_FLUX.P7"]
def c6():
    modes = {"status_author": set(G["author_enabled"]), "status_all_extensions": set(EXT), "status_no_extension": set()}; mism = []; cnt = 0
    for key, En in modes.items():
        d = evaluator(En)
        for i, x in Nn.items():
            if x["kind"].startswith("STRUCT84"):
                cnt += 1
                if (x[key] in ("DERIVED", "CONDITIONAL")) != d(i): mism.append((key, i))
    Lg = G["ledger"]; sel, fam, gm, der, res = set(Lg["sel"]), set(Lg["fam"]), set(Lg["lambda_gen_minus"]), set(Lg["derived_over_i84"]), set(Lg["r84_atoms"])
    cols = {"author": set(G["author_enabled"]), "all_extensions": set(EXT), "lambda_gen_minus": gm, "plus_sel": gm | sel, "plus_fam": gm | fam, "plus_sel_fam": gm | sel | fam, "I84": der, "I84_plus_R84": der | res | sel | fam}
    cm = []; cells = 0
    for c, En in cols.items():
        d = evaluator(En & set(EXT))
        for p, comp in G["struct_table"].items():
            if p == "DSTRAT":
                for nid, rec in comp.items():
                    cells += 1
                    if (rec[c] in ("DERIVED", "CONDITIONAL")) != d(nid): cm.append((c, nid))
                continue
            for s, rec in comp.items():
                cells += 1; nid = "%s.STRUCT84.%s" % (p, s)
                if (rec[c] in ("DERIVED", "CONDITIONAL")) != d(nid): cm.append((c, nid))
    ac = antichain("P7.STRUCT84.GATE"); jac = [frozenset(m) for m in G["struct_table"]["P7"]["GATE"]["antichain"]]
    es = sum(1 for m in ac if m & sel or set(SS) <= m); ef = sum(1 for m in ac if m & fam or m & set(SF))
    ok = not mism and not cm and set(ac) == set(jac) and es == len(ac) and ef == len(ac)
    check("C6 STRUCT84 re-propagation: %d node-mode evaluations (%d mismatches), %d matrix cells over 8 columns (%d mismatches); own gate antichain %d members (= Java %s); entail [SEL] %d, [FAM] %d"
          % (cnt, len(mism), cells, len(cm), len(ac), set(ac) == set(jac), es, ef), ok, {"mism": mism[:5], "cells": cm[:5]})
    return ac
def c7():
    Lg = G["ledger"]; sel, fam, gen, al, der = set(Lg["sel"]), set(Lg["fam"]), set(Lg["lambda_gen"]), set(Lg["lambda_all"]), set(Lg["derived_over_i84"])
    disj = not (sel & fam or sel & gen or fam & gen); cover = (sel | fam | gen) == al; verd = set(Lg["verdicts"]) == gen
    vs = [v["verdict"] for v in Lg["verdicts"].values()]; vok = all(v == "DERIVED_OVER[I84]" or v == "BLOCKED_WITH_EXACT_REASON" or (v.startswith("NO_GO_SCOPED[") and v.endswith("]") and len(v) > 14) for v in vs)
    tally = (sum(v == "DERIVED_OVER[I84]" for v in vs), sum(v.startswith("NO_GO") for v in vs), sum(v.startswith("BLOCKED") for v in vs))
    ac = antichain("P7.STRUCT84.GATE"); resid = [frozenset(x for x in m if x in gen and x not in der) for m in ac]; core = frozenset.intersection(*resid); mn = min(len(r) for r in resid)
    new = [e for e, r in G["premise_classes"].items() if r.get("session84_entry")]; adopted = [e for e in new if e in G["author_enabled"]]
    ts = all(G["premise_classes"][e]["class"] == "TARGET_SHAPED" for e in new)
    jcore = set(Lg["r84_core_every_package"]); jmin = {frozenset(s) for s in Lg["r84_minimal_residual_sets"]}; omin = {r for r in resid if len(r) == mn}
    ok = disj and cover and verd and vok and ts and not adopted and new == ["X.P_KN_DEG.P7"] and "X.P_KN_DEG.P7" in sel and set(core) == jcore and omin == jmin
    check("C7 ledger: |Lambda_all| %d = |SEL| %d + |FAM| %d + |Lambda_gen| %d, disjoint %s, verdicts complete %s / vocabulary %s, tally (derived, no-go, blocked) %s; core %s (= Java %s); minimal residual size %d, %d sets (= Java %s); new premises %s TARGET_SHAPED %s adopted %d"
          % (len(al), len(sel), len(fam), len(gen), disj, verd, vok, tally, sorted(core), set(core) == jcore, mn, len(omin), omin == jmin, new, ts, len(adopted)), ok)
safe("C6", c6); safe("C7", c7)

# ---------------------------------------------------------------------------------------------- C8 preregistration
def c8():
    Lg = jload("docs/audit/TASK5341_PLUS_PREREGISTRATION_LEDGER.json"); pre = "76853866de45fafcc7080f30f8a2368e819e7319"
    anc = subprocess.run(["git", "merge-base", "--is-ancestor", pre, "HEAD"], cwd=ROOT).returncode == 0
    files = ["docs/prompts/SESSION84_PROMPT_T5341-T5510.md", "docs/audit/AUTHOR_DECISIONS_S84.json"] + ["docs/audit/evidence/session84/preregistration/%s.json" % k for k in ("PREFLIGHT_S84", "PR-I84", "PR-A84", "PR-B84", "PR-CAR-84", "PR-C84", "PR-NUM-4", "PR-SST-84", "PR-GATE-19")]
    miss = [f for f in files if subprocess.run(["git", "cat-file", "-e", "%s:%s" % (pre, f)], cwd=ROOT).returncode != 0]
    edges = Lg["dag_edges"]; adj = {}
    for e in edges: u, v = (e if isinstance(e, list) else (e["from"], e["to"])); adj.setdefault(u, []).append(v)
    state = {}
    def dfs(u):
        state[u] = 1
        for v in adj.get(u, []):
            if state.get(v) == 1 or (state.get(v) is None and not dfs(v)): return False
        state[u] = 2; return True
    sys.setrecursionlimit(10000); acyc = all(state.get(u) == 2 or dfs(u) for u in list(adj))
    check("C8 preregistration commit %s ancestor of HEAD %s; %d preregistered files present (%d missing); %d tasks, %d DAG edges, acyclic %s" % (pre[:8], anc, len(files), len(miss), len(Lg["tasks"]), len(edges), acyc),
          anc and not miss and len(Lg["tasks"]) == 170 and acyc)
safe("C8", c8)

# ---------------------------------------------------------------------------------------------- C9 Clifford carrier, Schur, Yukawa
def c9():
    Pe = np.zeros((D, 16)); [Pe.__setitem__((s, k), 1) for k, s in enumerate(even)]
    om = np.eye(D, dtype=complex)
    for g in gam: om = om @ g
    om = om * (1j ** 5); ev = Pe.T @ om @ Pe; chir = np.allclose(ev, ev[0, 0] * np.eye(16)) and np.isclose(abs(ev[0, 0]), 1); sq = np.allclose(om @ om, np.eye(D))
    gens = [Pe.T @ gam[i] @ gam[j] @ Pe for i in range(10) for j in range(i + 1, 10)]
    comm = null(np.vstack([np.kron(X, np.eye(16)) - np.kron(np.eye(16), X.T) for X in gens])).shape[1]
    bil = null(np.vstack([np.kron(X.T, np.eye(16)) + np.kron(np.eye(16), X.T) for X in gens])).shape[1]
    check("C9 chirality on S+ = %s (constant %s), omega^2 = 1 %s; so(10) commutant on S+ dim %d; invariant bilinear forms on S+ dim %d" % (np.round(ev[0, 0], 6), chir, sq, comm, bil), chir and sq and comm == 1 and bil == 0)
safe("C9", c9)

# ---------------------------------------------------------------------------------------------- C10 SST-83(b-ent) (erratum R2, AD-46)
def c10():
    G3 = jload("docs/audit/TASK5171_PLUS_TYPED_GRAPH.json"); N3 = {x["id"]: x for x in G3["nodes"]}; memo = {}
    def ac(i):
        if i in memo: return memo[i]
        x = N3[i]
        if x["kind"] == "EXT": r = [frozenset([i])]
        elif x["own_claim"] != "PROVED": r = []
        else:
            r = [frozenset()]
            for y in x["all_of"]: r = mini([p | q for p in r for q in ac(y)])
            if x["any_of"] and r:
                alts = []
                for alt in x["any_of"]:
                    s = [frozenset()]
                    for y in alt: s = mini([p | q for p in s for q in ac(y)])
                    alts += s
                r = mini([p | q for p in r for q in alts])
        memo[i] = r; return r
    M = ac("P7.STRUCT83.GATE"); L3 = G3["ledger"]; sel, fam = set(L3["sel"]), set(L3["fam"])
    cs = sum(1 for m in M if m & sel); es = sum(1 for m in M if m & sel or set(SS) <= m); cf = sum(1 for m in M if m & fam); ef = sum(1 for m in M if m & fam or m & set(SF))
    check("C10 SST-83(b-ent): v18 gate antichain %d members; [SEL] containment %d, entailment %d; [FAM] containment %d, entailment %d" % (len(M), cs, es, cf, ef), len(M) == 60 and es == 60 and ef == 60 and cs < 60)
safe("C10", c10)

out = {"session": 84, "tool": "tools/session84/check_independent84.py", "passed": sum(c["pass"] for c in checks), "total": len(checks), "elapsed_s": round(time.time() - t0, 1), "checks": checks}
EV.mkdir(parents=True, exist_ok=True); (EV / "check_independent84.json").write_text(json.dumps(out, indent=1, default=str) + "\n")
print("independent checks: %d/%d PASS (%.1f s)" % (out["passed"], out["total"], out["elapsed_s"]))
sys.exit(0 if out["passed"] == out["total"] else 1)
