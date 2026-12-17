#!/usr/bin/env python3
"""Session 80 independent checks (T4768, T4812, T4818). Pure Python + sympy/fractions; imports no Java verdict.

The half-spin module S+ of D5 is modelled by its weights (+-1/2)^5 with an even number of minus signs (= even subsets I of {0..4}); roots are
+-e_i +- e_j; the Weyl group W(D5) = permutations x even sign changes. Everything below is recomputed from these definitions:

 C1  pairing criterion: the vector-valued pairing of weight vectors w_I, w_J is non-zero iff w_I + w_J is a weight of the vector module iff |I ^ J| = 4;
     |N(p)| = 10, dim ker B(p, .) = 11 at every weight.
 C2  pure k-cliques (pairwise B = 0) for k = 1..5: counts and W(D5)-orbits; |W(D5)| = 1920.
 C3  torus-stable star spans p + J (J inside N(p)): Stab_W(p) = S5 acts on N(p) = edges of K5, so types = graphs on 5 vertices (34); pure types = edge sets
     pairwise sharing a vertex (6); type sizes sum to 1024.
 C4  star-rank theorem on torus-stable labels: max #distinct neighbours on a closed walk of length n in the compatibility graph T(5) is min(n, 10), so the
     max star rank is min(n + 1, 11), n = 3..12.
 C5  line stabiliser from roots: reductive part of Stab([e1], l) (Cartan + roots a with +-a preserving the flag) has 8 roots (so10 part 13, compact h = 14 with
     the scalar); S+ splits into sectors of dims [1, 1, 2, 3, 3, 6]; the abelian generator fixing e1 has charges (x6) {0, 6, 1, -4, 2, -3} by sector.
 C6  Sigma_SM over torus-stable types: (dim h, dim centre, dim [h,h]) of the compact stabiliser equals the line's for exactly 6 types (ranks 2, 4, 5, 7, 8, 10).
 C7  anomaly lattice over sector multiplicities: rank 4, kernel = span(singlet of charge 0, charged all equal); Witten parity even on the kernel.
 C8  invariant bilinears under g'' (stabiliser of the vector e1): sector pairs (l, m) with restricted weights of m = - restricted weights of l: only (singlet0, singlet0).
 C9  projectors (exact rationals): orthogonal fold P = sum P_i (idempotent, rank 3), P1 P2 P3 = 0, prod (I - P_i) = I - sum P_i; Gram projector for
     non-orthogonal directions (rank 2 with a dependent third vector); non-commuting counterexample to the residual product formula;
     simultaneous orthogonal collapse equals both sequential orders.
 C10 R4 premise-class audit: classes recomputed from the written PR-TS-1 rule (type flag; all G1..G6 -> GENERIC; else TARGET_SHAPED) on the feature vectors in
     docs/audit/TASK4661_PLUS_PREMISE_CLASSES.json, compared with the recorded classes; R2: the GENERIC Session 80 panel premises are non-selective on the
     recorded witnesses (no JOINTLY_TARGET_SHAPED conjunction).
 C11 typed graph v15 JSON: no dangling dependency, every EXT classified, the 12 Session 80 EXT nodes have adoption NONE, MULT_F_3 reaches family nodes only
     as an explicit alternative, Session 80 nodes never feed pre-80 nodes.
 C12 certificate rows (OPS_ROWS_S80.json) agree with C2-C9 where they overlap (counts, dims, charges, ranks).
Writes docs/audit/evidence/session80/check_independent80.json.
"""
import json, sys, time
from fractions import Fraction as Fr
from itertools import combinations, permutations, product
from pathlib import Path

import sympy

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session80"
t0 = time.time(); checks = []
def check(name, ok, detail=None): checks.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)
def safe(name, fn):
    try: fn()
    except Exception as e: check(name, False, {"exception": "%s: %s" % (type(e).__name__, e)})

SUBS = [frozenset(c) for k in (0, 2, 4) for c in combinations(range(5), k)]
def wt(I): return tuple(Fr(-1, 2) if i in I else Fr(1, 2) for i in range(5))
WT = {wt(I): I for I in SUBS}; WL = list(WT)
ROOTS = [tuple((si if k == i else sj if k == j else 0) for k in range(5)) for i, j in combinations(range(5), 2) for si in (1, -1) for sj in (1, -1)]
def add(w, a): return tuple(w[k] + a[k] for k in range(5))
def neg(w): return tuple(-x for x in w)
def ip(a, b): return sum(Fr(a[k]) * Fr(b[k]) for k in range(5))
VEC = {tuple((s if k == i else 0) for k in range(5)) for i in range(5) for s in (1, -1)}
def B(I, J): return add(wt(I), wt(J)) in VEC
def weyl():
    out = []
    for p in permutations(range(5)):
        for signs in product((1, -1), repeat=5):
            if signs.count(-1) % 2 == 0: out.append((p, signs))
    return out
WEYL = weyl()
def act(g, w): p, s = g; return tuple(s[k] * w[p[k]] for k in range(5))

def c1():
    nz = sum(1 for I in SUBS for J in SUBS if B(I, J)); crit = all(B(I, J) == (len(I ^ J) == 4) for I in SUBS for J in SUBS)
    nb = {len([J for J in SUBS if J != I and not B(I, J)]) for I in SUBS}
    check("C1 pairing criterion B(w_I, w_J) != 0 iff |I ^ J| = 4 (80 ordered pairs); |N(p)| = 10 and dim ker B(p, .) = 11 at every weight", crit and nz == 80 and nb == {10}, {"nonzero_pairs": nz, "neighbour_counts": sorted(nb)})
safe("C1", c1)

def cliques(k):
    return [c for c in combinations(SUBS, k) if all(not B(a, b) for a, b in combinations(c, 2))]
def orbits(sets):
    seen, orb = set(), []
    key = lambda S: frozenset(S)
    for S in sets:
        ws = frozenset(wt(I) for I in S)
        if ws in seen: continue
        o = {frozenset(act(g, w) for w in ws) for g in WEYL}; seen |= o; orb.append(len(o))
    return orb
def c2():
    cnt, orb = [], []
    for k in range(1, 6):
        cs = cliques(k); cnt.append(len(cs)); orb.append(sorted(orbits(cs)))
    ok = len(WEYL) == 1920 and cnt == [16, 80, 160, 120, 16] and [len(o) for o in orb] == [1, 1, 1, 2, 1] and orb[3] == [40, 80]
    check("C2 pure k-cliques k = 1..5: %s, W(D5)-orbits %s (|W| = %d)" % (cnt, [len(o) for o in orb], len(WEYL)), ok, {"counts": cnt, "orbit_sizes": orb})
safe("C2", c2)

P0 = frozenset(); NB = [J for J in SUBS if J != P0 and not B(P0, J)]
def canon(edges):
    best = None
    for p in permutations(range(5)):
        e = tuple(sorted(tuple(sorted((p[a], p[b]))) for a, b in edges))
        if best is None or e < best: best = e
    return best
def c3b():
    edges_of = {J: tuple(sorted(J)) for J in NB}; assert all(len(e) == 2 for e in edges_of.values())
    types = {}
    for r in range(11):
        for Js in combinations(NB, r):
            c = canon([edges_of[J] for J in Js]); types[c] = types.get(c, 0) + 1
    pure = [c for c in types if all(len(set(a) & set(b)) == 1 for a, b in combinations(c, 2))]
    check("C3 torus-stable star spans: %d graph types on 5 vertices (sizes sum %d), %d pure (pairwise-intersecting edge sets)" % (len(types), sum(types.values()), len(pure)),
          len(types) == 34 and sum(types.values()) == 1024 and len(pure) == 6, {"pure_edge_counts": sorted(len(c) for c in pure)})
safe("C3", c3b)

def c4():
    adj = {J: [K for K in NB if K != J and not B(J, K)] for J in NB}  # compatibility graph on N(p)
    res = {}
    for n in range(3, 13):
        best = 0
        # DFS over closed walks of length n from each start, tracking distinct vertices (bounded: n <= 12, degree 6)
        def dfs(path, distinct):
            nonlocal best
            if len(path) == n:
                if path[0] in adj[path[-1]]: best = max(best, len(distinct))
                return
            if len(distinct) + (n - len(path)) <= best: return
            for K in adj[path[-1]]: dfs(path + [K], distinct | {K})
        dfs([NB[0]], {NB[0]}); res[n] = best + 1
    ok = all(res[n] == min(n + 1, 11) for n in res)
    check("C4 star-rank theorem on torus-stable labels: max star rank min(n + 1, 11) for n = 3..12 (compatibility graph T(5) of degree %d)" % len([K for K in NB if K != NB[0] and not B(NB[0], K)]), ok, {"max_rank": res})
safe("C4", c4)

def reductive(span, mark):
    """Roots a with +-a preserving the span (weights) and moving the mark only by not being a weight."""
    def pres(a):
        for w in span:
            t = add(w, a)
            if t in WT and t not in span: return False
        t = add(mark, a)
        return t not in WT
    return [a for a in ROOTS if pres(a) and pres(neg(a))]
def comps(roots):
    par = {w: w for w in WL}
    def f(x):
        while par[x] != x: x = par[x]
        return x
    for w in WL:
        for a in roots:
            t = add(w, a)
            if t in WT: par[f(w)] = f(t)
    out = {}
    for w in WL: out.setdefault(f(w), []).append(w)
    return list(out.values())
p = wt(P0); q = wt(frozenset({0, 1})); LINE = {p, q}
RED = reductive(LINE, p); SECS = comps(RED)
def hyper():
    M = sympy.Matrix([list(a) for a in RED] + [[sympy.Rational(x.numerator, x.denominator) for x in p]]); ns = M.nullspace(); assert len(ns) == 1
    H = [sympy.Rational(x) for x in ns[0]]
    return H
H = hyper()
def chg(w, Hv): return sum(Hv[k] * sympy.Rational(w[k].numerator, w[k].denominator) for k in range(5))
def c5():
    dims = sorted(len(c) for c in SECS); ch = {}
    for c in SECS:
        vals = {chg(w, H) for w in c}; assert len(vals) == 1; ch[len(c), list(vals)[0]] = True
    # normalise so that the 6-dim sector has charge 1
    six = [list({chg(w, H) for w in c})[0] for c in SECS if len(c) == 6][0]
    norm = sorted((len(c), int(list({chg(w, H) for w in c})[0] / six)) for c in SECS)
    ok = len(RED) == 8 and dims == [1, 1, 2, 3, 3, 6] and norm == [(1, 0), (1, 6), (2, -3), (3, -4), (3, 2), (6, 1)]
    check("C5 line stabiliser from roots: %d reductive roots (so10 part %d, compact h %d with the scalar); sectors %s; charges of the e1-fixing abelian generator (x6, 6-dim sector = 1): %s"
          % (len(RED), 5 + len(RED), 6 + len(RED), dims, norm), ok, {"sectors_dim_charge": norm})
safe("C5", c5)

def package(span, mark):
    R = reductive(span, mark); rk = sympy.Matrix([list(a) for a in R]).rank() if R else 0
    return (5 + len(R) + 1, 5 - rk + 1, len(R) + rk)
def c6():
    line_pkg = package(LINE, p); hits = []
    types = {}
    for r in range(11):
        for Js in combinations(NB, r):
            c = canon([tuple(sorted(J)) for J in Js])
            if c not in types: types[c] = Js
    for c, Js in types.items():
        span = {p} | {wt(J) for J in Js}
        if package(span, p) == line_pkg: hits.append(len(span))
    ok = line_pkg == (14, 3, 11) and sorted(hits) == [2, 4, 5, 7, 8, 10]
    check("C6 Sigma_SM over the 34 torus-stable types: package (dim h, centre, [h,h]) = line's %s for %d types of ranks %s (multiple)" % (line_pkg, len(hits), sorted(hits)), ok, {"ranks": sorted(hits)})
safe("C6", c6)

def c7():
    grp = []
    for a in RED:
        hit = [g for g in grp if any(ip(a, b) != 0 for b in g)]
        new = [a] + [x for g in hit for x in g]; grp = [g for g in grp if g not in hit] + [new]
    s3 = [g for g in grp if len(g) == 6][0]; s2 = [g for g in grp if len(g) == 2][0]
    H3 = [sympy.Rational(s3[0][k], 7) + s3[2][k] for k in range(5)]; H2 = [sympy.Rational(x) for x in s2[0]]
    fs = [lambda w: chg(w, H), lambda w: chg(w, H) ** 3, lambda w: chg(w, H3) ** 2 * chg(w, H), lambda w: chg(w, H2) ** 2 * chg(w, H), lambda w: chg(w, H3) ** 3]
    A = sympy.Matrix([[sum(f(w) for w in c) for c in SECS] for f in fs]); ker = A.nullspace()
    charged = [i for i, c in enumerate(SECS) if any(chg(w, H) != 0 for w in c)]; free = [i for i in range(len(SECS)) if i not in charged]
    ok_k = len(ker) == 2 and len(free) == 1 and len(SECS[free[0]]) == 1
    span_ok = sympy.Matrix.hstack(*ker).rank() == 2 and all(any(v[i] != 0 for v in ker) for i in range(len(SECS)))
    target = [sympy.Matrix([1 if i in charged else 0 for i in range(len(SECS))]), sympy.Matrix([1 if i == free[0] else 0 for i in range(len(SECS))])]
    same = sympy.Matrix.hstack(*(ker + target)).rank() == 2
    doublets = sum(len(c) // 2 for c in SECS if any(add(w, s2[0]) in set(c) for w in c))  # su(2) doublets per copy: dim / 2 on sectors where the su(2) root acts
    witten_even = doublets % 2 == 0
    check("C7 anomaly lattice over d_lambda: rank %d, kernel = span(charged all equal, charge-0 singlet) (%s); su(2) doublets per copy %d (Witten parity even)" % (A.rank(), same, doublets),
          A.rank() == 4 and ok_k and span_ok and same and witten_even, {"rank": A.rank(), "doublets": doublets})
safe("C7", c7)

def c8():
    G2 = [sympy.Rational(x.numerator, x.denominator) for x in p]
    def restr(w):  # project out the e1 direction (Cartan of g'' = orthogonal complement of p)
        lam = chg(w, G2) / chg(p, G2); return tuple(sympy.Rational(w[k].numerator, w[k].denominator) - lam * G2[k] for k in range(5))
    R = [sorted(restr(w) for w in c) for c in SECS]; pairs = []
    for i in range(len(SECS)):
        for j in range(i, len(SECS)):
            if sorted(tuple(-x for x in r) for r in R[i]) == R[j]: pairs.append((i, j))
    ok = len(pairs) == 1 and pairs[0][0] == pairs[0][1] and len(SECS[pairs[0][0]]) == 1 and chg(SECS[pairs[0][0]][0], H) == 0
    check("C8 invariant bilinears under g'': only the charge-0 singlet self-pairing (pairs %s); W not self-dual" % pairs, ok, {"pairs": pairs})
safe("C8", c8)

def c9():
    M = sympy.Matrix; I4 = sympy.eye(4)
    def P(v): v = M(v); return v * v.T / (v.T * v)[0]
    u = [[1, 1, 0, 0], [1, -1, 0, 0], [0, 0, 1, 1]]; Ps = [P(x) for x in u]; S = Ps[0] + Ps[1] + Ps[2]
    a = S * S == S and S.rank() == 3 and Ps[0] * Ps[1] * Ps[2] == sympy.zeros(4) and (I4 - Ps[0]) * (I4 - Ps[1]) * (I4 - Ps[2]) == I4 - S
    v1, v2 = M([1, 0, 0, 0]), M([1, 1, 0, 0]); A = M.hstack(v1, v2); G = A * (A.T * A).inv() * A.T; v3 = v1 + v2
    b = G * G == G and G.rank() == 2 and M.hstack(v1, v2, v3).T * M.hstack(v1, v2, v3) is not None and (M.hstack(v1, v2, v3).T * M.hstack(v1, v2, v3)).rank() == 2 and G * v3 == v3 and (P(v1) + P(v2)) ** 2 != P(v1) + P(v2)
    Q1, Q2 = P(v1), P(v2); R = (I4 - Q1) * (I4 - Q2)
    c = Q1 * Q2 != Q2 * Q1 and R * R != R
    rho = sympy.diag(Fr(1, 4), Fr(1, 4), Fr(1, 4), Fr(1, 4)); A1, A2 = I4 - Ps[0], I4 - Ps[1]; sim = I4 - Ps[0] - Ps[1]
    d = A1 * A2 * rho * A2 * A1 == A2 * A1 * rho * A1 * A2 == sim * rho * sim
    check("C9 projectors: orthogonal fold sum idempotent rank 3, P1P2P3 = 0, residual product = I - sum; Gram projector rank 2 with a dependent vector; non-commuting counterexample; simultaneous = sequential (orthogonal)",
          a and b and c and d, {"orthogonal": a, "gram": b, "noncommuting": c, "simultaneous": d})
safe("C9", c9)

def jload(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
def c10():
    PC = jload("docs/audit/TASK4661_PLUS_PREMISE_CLASSES.json"); bad = []; gen80 = []
    for e, r in PC["premises"].items():
        t = r.get("type", "PREMISE"); f = r["features_G1_G6"]
        exp = "AUTHOR_DEFINITION" if t == "AUTHOR_DEFINITION" else "CONVENTION" if t == "CONVENTION" else ("GENERIC" if f == "111111" else "TARGET_SHAPED")
        if exp != r["class"]: bad.append((e, exp, r["class"]))
        if r.get("session80_entry") and r["class"] == "GENERIC": gen80.append(e)
    sel = PC.get("selectivity", {}); jts = [e for e in gen80 if sel.get(e, {}).get("selects_line")]
    check("C10 R4 class audit: %d premises recomputed from the written rule, %d mismatches; R2: Session 80 GENERIC premises %s non-selective on the witnesses (no JOINTLY_TARGET_SHAPED)" % (len(PC["premises"]), len(bad), gen80),
          not bad and len(PC["premises"]) >= 78 and not jts, {"mismatch": bad, "selective_generic": jts})
safe("C10", c10)

def c11():
    G = jload("docs/audit/TASK4661_PLUS_TYPED_GRAPH.json"); N = {n["id"]: n for n in G["nodes"]}
    dang = [(i, d) for i, n in N.items() for d in n["all_of"] + [x for a in n["any_of"] for x in a] if d not in N]
    ext = [i for i, n in N.items() if n["kind"] == "EXT"]; uncl = [e for e in ext if not G["premise_classes"].get(e, {}).get("class")]
    new = [i for i in ext if N[i]["session"] == 80]; adopted = [i for i in new if N[i]["adoption"] != "NONE"]
    implicit = [i for i, n in N.items() if n["session"] == 80 and i.startswith("P7.L5.families") and not any("X.MULT_F_3.P7" in a for a in n["any_of"])]
    back = [(i, d) for i, n in N.items() if n["session"] < 80 for d in n["all_of"] + [x for a in n["any_of"] for x in a] if d in N and N[d]["session"] == 80]
    check("C11 typed graph v15: %d nodes, no dangling ids, %d EXT all classified, %d Session 80 EXT with adoption NONE, MULT_F_3 explicit, no back-edges into pre-80 nodes" % (len(N), len(ext), len(new)),
          not dang and not uncl and len(new) == 12 and not adopted and not implicit and not back and not G["violations"], {"dangling": dang[:5], "unclassified": uncl, "adopted": adopted, "implicit": implicit, "back": back[:5]})
safe("C11", c11)

def c12():
    O = jload("docs/audit/evidence/session80/OPS_ROWS_S80.json")["ops"]
    def rows(op, m, task): return [[Fr(x) for x in r[1:]] for r in O[op][str(m)]["rows"] if r[0] == str(task)]
    k = rows("dstrat-orbits-80", 0, 4681); ts = rows("dstrat-orbits-80", 2, 4677)[0]; sg = rows("sigma-sm-80", 0, 4698)[0]; fam = rows("family-schema-80", 0, 14707)
    am = rows("family-schema-80", 1, 4744)[0]; mb = rows("mass-bilinear-80", 0, 4735)[0]; pc = rows("projector-collapse-80", 0, 4777)[0]
    ok = [r[1] for r in k] == [16, 80, 160, 120, 16] and [r[2] for r in k] == [1, 1, 1, 2, 1] and ts[3] == 34 and ts[4] == 6 and sg[4] == 6 \
         and sorted(int(r[1]) for r in fam) == [1, 1, 2, 3, 3, 6] and sorted(int(r[4]) for r in fam) == [-4, -3, 0, 1, 2, 6] and am[0] == 4 and am[1] == 2 and mb[0] == 1 and pc[3] == 3
    check("C12 Java certificate rows agree with the independent recomputation (clique counts, 34/6 types, 6 Sigma_SM types, sectors and 6Y, anomaly rank 4 / kernel 2, one mass channel, fold rank 3)", ok, None)
safe("C12", c12)

out = {"session": 80, "tool": "tools/session80/check_independent80.py", "passed": sum(c["pass"] for c in checks), "total": len(checks), "elapsed_s": round(time.time() - t0, 1), "checks": checks}
EV.mkdir(parents=True, exist_ok=True); (EV / "check_independent80.json").write_text(json.dumps(out, indent=1, default=str) + "\n")
print("independent checks: %d/%d PASS (%.1f s)" % (out["passed"], out["total"], out["elapsed_s"]))
sys.exit(0 if out["passed"] == out["total"] else 1)
