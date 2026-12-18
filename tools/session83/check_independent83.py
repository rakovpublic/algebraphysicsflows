#!/usr/bin/env python3
"""Session 83 independent checks (T5200, T5229, T5249, T5274, T5294, T5322, T5328). Pure Python + numpy / fractions / lxml; imports no Java verdict
and shares no code with the Java builders. Each check rebuilds its objects from textbook definitions:

 C1  root systems D5, E6, E7, E8 from Cartan matrices (simple-reflection closure): root counts 40, 72, 126, 240; |W| from the textbook degrees; |W / W0| with
     W0 = S5 x Sk equals 16, 216, 4032, 241920 (Java: W-orbit of the grading element).
 C2  Fock model of Cl(10) on Lambda(C^5) (gamma_i = a_i + a_i^dag, i (a_i - a_i^dag)): single fold M(n) x of a pure spinor x has dim(L_x cap L_{n x}) = 4 for
     random non-isotropic n; two folds y = n m x (random m, n) have dim(L_x cap L_y) = 3 iff span(m, n) meets L_x trivially, and then N = L_x cap span(m, n)^perp;
     a different pair spanning the same plane gives the same N (A3 on a fold-plane star); pairs from two different planes give different N.
 C3  Ufam rebuilt (m 0..19, mbar 0..2, d0_total 0..35, four flags): 34560 models, 20 T-models, one endpoint model; MULT_F_3 = endpoint on T; the 15 weaker
     candidates are not sufficient; Spin-Z4: nu16 = 15 (m - mbar) + d0 = 0 gives d0 = m (mod 16) for all 48 box solutions, every m admissible; D0_EQ_M and
     mbar = 0 entail nu16 = 0 (SPINZ4 not independent).
 C4  tau ladder in the Fock model: on the line y(t) = |0> + t |12>, the loop transport L0 -> L2 along L1 then L2 -> L0 along L3 is a scalar on L0/N equal to
     the cross-ratio of (t0, t1, t2, t3) for 12 quadruples (incl. infinity); (inf, 1, 2, 3) gives -1, the Session 82 value (harmonic special case).
 C5  predating texts: own paragraph extraction (lxml, w:p / w:t) of CCDR_v7_10_EN.docx and Synthesis_v3_9_EN.docx; fold / A0 keyword paragraphs and
     co-occurrence counts agree with the Java dictionary-search-83 rows; git blob hashes recorded.
 C6  STRUCT83 re-propagation: own evaluator over TASK5171_PLUS_TYPED_GRAPH.json in the author / all / none modes for every STRUCT83 node, and every gate-matrix
     cell (10 columns) recomputed from the exported ledger sets; own antichain (minimal premise sets) of P7.STRUCT83.GATE: 60 members, [SEL] containment 52,
     [FAM] containment 15.
 C7  ledger partition: [SEL], [FAM], Lambda_gen disjoint, union = Lambda_all, every Lambda_gen member has exactly one verdict; Session 83 premises not adopted.
 C8  preregistration: every file named in TASK5171_PLUS_PREREGISTRATION_LEDGER.json exists at the preregistration commit, which is an ancestor of HEAD; DAG acyclic.
 C9  census freeze: sha48 of the census table (Java deepToString format rebuilt here) equals the exported hash; entries equal to 3 are exactly #0 and #3.
Writes docs/audit/evidence/session83/check_independent83.json.
"""
import hashlib, json, random, subprocess, sys, time, zipfile
from fractions import Fraction as Fr
from itertools import combinations
from pathlib import Path

import numpy as np

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session83"
t0 = time.time(); checks = []
def check(name, ok, detail=None): checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})
def jload(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
OPS = jload("docs/audit/evidence/session83/OPS_ROWS_S83.json")["ops"]
def rows(op, m, task): return [[int(Fr(x)) if Fr(x).denominator == 1 else x for x in r[1:]] for r in OPS[op][str(m)]["rows"] if r[0] == str(task)]

# ---------------------------------------------------------------------------------------------- C1 root systems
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
def c1():
    deg = {("D", 5): [2, 4, 5, 6, 8], ("E", 6): [2, 5, 6, 8, 9, 12], ("E", 7): [2, 6, 8, 10, 12, 14, 18], ("E", 8): [2, 8, 12, 14, 18, 20, 24, 30]}
    cnt, cos = [], []
    for k, key in enumerate([("D", 5), ("E", 6), ("E", 7), ("E", 8)], start=1):
        cnt.append(2 * len(roots(cartan(*key)))); W = 1
        for d in deg[key]: W *= d
        f = 1
        for i in range(2, k + 1): f *= i
        cos.append(W // (120 * f))
    java = [rows("theta-character-83", 0, 15281)[k][1] for k in range(4)]; jc = [r[1] for r in rows("theta-character-83", 1, 15284)]
    check("C1 root counts %s (Java %s); |W/W0| %s (Java %s)" % (cnt, java, cos, jc), cnt == [40, 72, 126, 240] == java and cos == [16, 216, 4032, 241920] == jc)
safe("C1", c1)

# ---------------------------------------------------------------------------------------------- C2 Fock model folds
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
def c2():
    rng = np.random.default_rng(83); x = np.zeros(D, complex); x[0] = 1; Lx = L(x); bad = []
    for _ in range(6):
        nvec = rng.integers(-3, 4, 10).astype(complex)
        if abs(nvec @ nvec) < 1e-9: continue
        if cap(Lx, L(cl(nvec) @ x)).shape[1] != 4: bad.append("single")
    agree = 0; tests = 0
    for trial in range(12):
        m = rng.integers(-3, 4, 10).astype(complex); nn = rng.integers(-3, 4, 10).astype(complex)
        if trial % 3 == 0: nn = (Lx @ rng.integers(-2, 3, Lx.shape[1])) + 2 * m  # the plane span(m, nn) contains a vector of L_x
        if abs(m @ m) < 1e-9 or abs(nn @ nn) < 1e-9: continue
        y = cl(m) @ (cl(nn) @ x); N = cap(Lx, L(y)); P = np.stack([m, nn], 1); meets = rk(np.hstack([Lx, P])) < Lx.shape[1] + 2
        tests += 1
        if (N.shape[1] == 3) == (not meets): agree += 1
        if not meets:
            perp = null(P.T); Npred = cap(Lx, perp)
            if not same(N, Npred): bad.append("N != L cap Pi^perp")
            m2, n2 = m + 2 * nn, 3 * m - nn
            if abs(m2 @ m2) > 1e-9 and abs(n2 @ n2) > 1e-9:
                N2 = cap(Lx, L(cl(m2) @ (cl(n2) @ x)))
                if not same(N, N2): bad.append("same plane, different N")
            m3 = rng.integers(-3, 4, 10).astype(complex); y3 = cl(m3) @ (cl(nn) @ x); N3 = cap(Lx, L(y3))
            if N3.shape[1] == 3 and same(N, N3): bad.append("different planes, same N")
    check("C2 Fock folds: single fold dim 4; two folds A1 iff Pi cap L = 0 (%d/%d), N = L cap Pi^perp, same plane -> same N, new plane -> new N; defects %s" % (agree, tests, bad[:3]),
          not bad and agree == tests and tests >= 6)
safe("C2", c2)

# ---------------------------------------------------------------------------------------------- C3 Ufam
def c3():
    U = [(m, mb, d, c, ch, al, ca) for m in range(20) for mb in range(3) for d in range(36) for c in (0, 1) for ch in (0, 1) for al in (0, 1) for ca in (0, 1)]
    nu = lambda u: (15 * (u[0] - u[1]) + u[2]) % 16
    T = lambda u: u[6] and u[5] and nu(u) == 0 and u[2] == u[0] and u[3] and u[4] and u[1] == 0
    ep = lambda u: u[0] == 3 and u[3] and u[4] and u[6]
    Tm = [u for u in U if T(u)]; eq = all((u[0] == 3) == bool(ep(u)) for u in Tm)
    def isprime(k): return k > 1 and all(k % d for d in range(2, int(k ** 0.5) + 1))
    cands = [lambda u: u[0] % 2 == 1, lambda u: u[0] >= 3, lambda u: u[0] <= 3, lambda u: isprime(u[0]), lambda u: u[0] % 16 == 3, lambda u: nu(u) == 0, lambda u: u[1] % 2 == 0,
             lambda u: u[1] == 0 and u[3], lambda u: u[3], lambda u: u[4], lambda u: u[5], lambda u: u[6], lambda u: u[0] % 2 == 1 and u[0] <= 3, lambda u: u[0] >= 3 and isprime(u[0]) and u[0] <= 16,
             lambda u: u[0] != 0 and u[0] % 16 == 3]
    weak_suff = [i for i, c in enumerate(cands) if all(c(u) for u in Tm if u[0] == 3) and all(ep(u) for u in Tm if c(u))]
    box = [(m, d) for m in range(20) for d in range(36) if (15 * m + d) % 16 == 0]; cong = all((d - m) % 16 == 0 for m, d in box); adm = len({m for m, d in box if d == m})
    ent = all(nu(u) == 0 for u in U if u[2] == u[0] and u[1] == 0)
    java = rows("gfam-grammar-83", 0, 5258)[0]; jw = rows("gfam-grammar-83", 1, 5261)[0]; jz = rows("gfam-grammar-83", 2, 5264)[0]
    ok = len(U) == 34560 == java[0] and len(Tm) == 20 == java[1] and sum(1 for u in Tm if ep(u)) == 1 and eq and not weak_suff and jw[:2] == [15, 0] and len(box) == 48 == jz[0] and cong and adm == 20 and ent
    check("C3 Ufam: %d models, %d T-models, MULT_F_3 = endpoint on T %s, weaker-and-sufficient %s, Spin-Z4 box %d congruence %s admissible m %d, SPINZ4 entailed %s" % (len(U), len(Tm), eq, weak_suff, len(box), cong, adm, ent), ok)
safe("C3", c3)

# ---------------------------------------------------------------------------------------------- C4 chart scalars
def compl(Lm, N):
    out = []; acc = N.copy()
    for j in range(Lm.shape[1]):
        t = np.hstack([acc, Lm[:, j:j + 1]])
        if rk(t) > acc.shape[1]: acc = t; out.append(Lm[:, j])
    return np.array(out).T
def project(Lv, N, Cu, Cw):
    Cv = compl(Lv, N); F = np.hstack([N, Cw, Cv])
    if rk(F) != 7: return None
    co = np.linalg.lstsq(F, Cu, rcond=None)[0]
    if np.linalg.norm(F @ co - Cu) > 1e-8: return None
    return co[3:5]
def c4():
    x = np.zeros(D, complex); x[0] = 1; w = np.zeros(D, complex); w[3] = 1   # |0> and |12>: an A1 edge, line y(t) = x + t w, y(inf) = w
    def pt(t): return w if t is None else x + t * w
    def P(t): return (Fr(1), Fr(0)) if t is None else (Fr(t), Fr(1))
    def det(a, b): return a[0] * b[1] - a[1] * b[0]
    def cr(q): p = [P(t) for t in q]; return det(p[0], p[1]) * det(p[2], p[3]) / (det(p[2], p[1]) * det(p[0], p[3]))
    rnd = random.Random(5200); Q = [(None, 1, 2, 3), (0, 1, 2, 3), (None, 0, 1, -1)] + [tuple(rnd.sample(range(-9, 10), 4)) for _ in range(9)]
    bad = []; vals = []
    for q in Q:
        Ls = [L(pt(t)) for t in q]; N = cap(Ls[0], Ls[1]); Cs = [compl(Ly, N) for Ly in Ls]
        P1 = project(Ls[1], N, Cs[0], Cs[2]); P2 = project(Ls[3], N, Cs[2], Cs[0]); H = P2 @ P1
        scalar = abs(H[0, 1]) < 1e-8 and abs(H[1, 0]) < 1e-8 and abs(H[0, 0] - H[1, 1]) < 1e-8; c = cr(q); vals.append((q, round(H[0, 0].real, 9), str(c)))
        if not scalar or abs(H[0, 0] - float(c)) > 1e-8: bad.append(q)
    java = rows("sigma-summand-83", 2, 5200)[0]
    check("C4 Fock-model loop transport L0 -> L2 (along L1) -> L0 (along L3) on %d line quadruples equals the cross-ratio (%d failures); (inf, 1, 2, 3) gives %s; Java rows %s"
          % (len(Q), len(bad), vals[0][1], java[:3]), not bad and abs(vals[0][1] + 1) < 1e-9 and java[0] == java[1], {"values": vals})
safe("C4", c4)

# ---------------------------------------------------------------------------------------------- C5 predating texts
def c5():
    import re
    from lxml import etree
    W = "{http://schemas.openxmlformats.org/wordprocessingml/2006/main}"
    FOLD = re.compile(r"fold address|fold co-?vector|reduction co-?vector|n_k|n_5|fold", re.I); A0 = re.compile(r"A_?0\b|A\u2080|Cl\(10\)|Clifford|spinor|Spin\(10\)|SO\(10\)", re.I)
    out = []; blobs = {}
    for i, f in enumerate(["CCDR_v7_10_EN.docx", "Synthesis_v3_9_EN.docx"]):
        with zipfile.ZipFile(ROOT / f) as z: tree = etree.fromstring(z.read("word/document.xml"))
        P = [s for s in ("".join(t.text or "" for t in p.iter(W + "t")).strip() for p in tree.iter(W + "p")) if s]
        fo = sum(1 for s in P if FOLD.search(s)); a0 = sum(1 for s in P if A0.search(s)); both = sum(1 for s in P if FOLD.search(s) and A0.search(s))
        j = rows("dictionary-search-83", 0, 15208)[i]; out.append((f, len(P), fo, a0, both, j[2:6]))
        blobs[f] = subprocess.run(["git", "hash-object", str(ROOT / f)], capture_output=True, text=True).stdout.strip()
    ok = all(abs(o[1] - o[5][0]) <= 2 and o[2] == o[5][1] and o[3] == o[5][2] and o[4] == o[5][3] for o in out)
    check("C5 predating texts (own extraction): %s; blobs %s" % ([o[:5] for o in out], {k: v[:8] for k, v in blobs.items()}), ok, {"rows": out, "blobs": blobs})
safe("C5", c5)

# ---------------------------------------------------------------------------------------------- C6 / C7 graph and ledger
G = jload("docs/audit/TASK5171_PLUS_TYPED_GRAPH.json"); Nn = {x["id"]: x for x in G["nodes"]}; EXT = [i for i, x in Nn.items() if x["kind"] == "EXT"]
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
def c6():
    modes = {"status_author": set(G["author_enabled"]), "status_all_extensions": set(EXT), "status_no_extension": set()}; mism = []; cnt = 0
    for key, En in modes.items():
        d = evaluator(En)
        for i, x in Nn.items():
            if x["kind"].startswith("STRUCT83"):
                cnt += 1
                if (x[key] in ("DERIVED", "CONDITIONAL")) != d(i): mism.append((key, i))
    Lg = G["ledger"]; sel, fam, gen, gm = set(Lg["sel"]), set(Lg["fam"]), set(Lg["lambda_gen"]), set(Lg["lambda_gen_minus"])
    SS = ["X.D_FOLD.P7", "X.H_UNIQUE.P7"]
    cols = {"lambda_gen": gen, "lambda_gen_sel": gen | sel, "lambda_gen_sel_fam": gen | sel | fam, "lambda_gen_minus_dfold_hunique_fam": gm | set(SS) | fam, "lambda_gen_minus": gm,
            "lambda_gen_minus_sel_fam": gm | sel | fam, "lambda_gen_minus_sel": gm | sel, "lambda_gen_minus_fam": gm | fam, "author": set(G["author_enabled"]), "all_extensions": set(EXT)}
    cm = []; cells = 0
    for c, En in cols.items():
        d = evaluator(En)
        for p, comp in G["struct_table"].items():
            if p == "DSTRAT":
                for nid, rec in comp.items():
                    cells += 1
                    if (rec[c] in ("DERIVED", "CONDITIONAL")) != d(nid): cm.append((c, nid))
                continue
            for s, rec in comp.items():
                cells += 1; nid = "%s.STRUCT83.%s" % (p, s)
                if (rec[c] in ("DERIVED", "CONDITIONAL")) != d(nid): cm.append((c, nid))
    ac = antichain("P7.STRUCT83.GATE"); cs = sum(1 for m in ac if m & sel); cf = sum(1 for m in ac if m & fam)
    jac = [frozenset(m) for m in G["struct_table"]["P7"]["GATE"]["antichain"]]
    ok = not mism and not cm and len(ac) == 60 and set(ac) == set(jac) and cs == 52 and cf == 15
    check("C6 STRUCT83 re-propagation: %d node-mode evaluations (%d mismatches), %d matrix cells over 10 columns (%d mismatches); own gate antichain %d members (= Java %s), [SEL] containment %d, [FAM] %d"
          % (cnt, len(mism), cells, len(cm), len(ac), set(ac) == set(jac), cs, cf), ok, {"mism": mism[:5], "cells": cm[:5]})
safe("C6", c6)
def c7():
    Lg = G["ledger"]; sel, fam, gen, al = set(Lg["sel"]), set(Lg["fam"]), set(Lg["lambda_gen"]), set(Lg["lambda_all"])
    disj = not (sel & fam or sel & gen or fam & gen); cover = (sel | fam | gen) == al; verd = set(Lg["verdicts"]) == gen
    allowed = {"DERIVED_FROM_HC", "INDEPENDENT[U83]", "INDEPENDENT[Ufam]", "ELIMINABLE", "BLOCKED_WITH_EXACT_REASON"}; vok = all(v["verdict"] in allowed for v in Lg["verdicts"].values())
    new = [e for e, r in G["premise_classes"].items() if r.get("session83_entry")]; adopted = [e for e in new if e in G["author_enabled"]]
    ts = all(G["premise_classes"][e]["class"] == "TARGET_SHAPED" for e in new)
    check("C7 ledger: |Lambda_all| %d = |SEL| %d + |FAM| %d + |Lambda_gen| %d, disjoint %s, verdicts complete %s and in vocabulary %s; Session 83 premises %s TARGET_SHAPED %s, adopted %d"
          % (len(al), len(sel), len(fam), len(gen), disj, verd, vok, new, ts, len(adopted)), disj and cover and verd and vok and ts and not adopted and len(new) == 2)
safe("C7", c7)

# ---------------------------------------------------------------------------------------------- C8 preregistration
def c8():
    Lg = jload("docs/audit/TASK5171_PLUS_PREREGISTRATION_LEDGER.json"); pre = "11774ac34bf45e78fecab8519358aca9789c2345"
    anc = subprocess.run(["git", "merge-base", "--is-ancestor", pre, "HEAD"], cwd=ROOT).returncode == 0
    files = ["docs/prompts/SESSION83_PROMPT_T5171-T5340.md", "docs/audit/AUTHOR_DECISIONS_S83.json"] + ["docs/audit/evidence/session83/preregistration/%s.json" % k for k in ("PREFLIGHT_S83", "PR-CHR-83", "PR-U83", "PR-GFAM-83", "PR-LEDGER-83", "PR-NUM-3", "PR-SST-83", "PR-GATE-18")]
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

# ---------------------------------------------------------------------------------------------- C9 census freeze
def c9():
    R = rows("family-census-83", 0, 15264); tab = [[r[1], r[2], r[3], r[4]] for r in R]
    s = "[" + ", ".join("[" + ", ".join(str(x) for x in t) + "]" for t in tab) + "]"; h = int(hashlib.sha256(s.encode()).hexdigest()[:12], 16)
    jh = rows("family-census-83", 0, 5264)[0][1]; eq3 = [i for i, t in enumerate(tab) if t[0] == 3]; car = [r for r in rows("family-census-83", 1, 15265) if r[2] == 1]
    check("C9 census freeze: sha48 %d (Java %d); entries equal to 3: %s; carriers %d" % (h, jh, eq3, len(car)), h == jh and eq3 == [0, 3] and not car)
safe("C9", c9)

out = {"session": 83, "tool": "tools/session83/check_independent83.py", "passed": sum(c["pass"] for c in checks), "total": len(checks), "elapsed_s": round(time.time() - t0, 1), "checks": checks}
EV.mkdir(parents=True, exist_ok=True); (EV / "check_independent83.json").write_text(json.dumps(out, indent=1, default=str) + "\n")
print("independent checks: %d/%d PASS (%.1f s)" % (out["passed"], out["total"], out["elapsed_s"]))
sys.exit(0 if out["passed"] == out["total"] else 1)
