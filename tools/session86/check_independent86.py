#!/usr/bin/env python3
"""Session 86 independent checks (T5798, T5804, T5833). Pure Python + numpy / fractions; imports no Java verdict and shares no code with the Java builders.
Each check rebuilds its objects from the frozen registers / textbook definitions and compares with the exported rows of the registered operations
(docs/audit/evidence/session86/OPS_ROWS_S86.json) or with the typed graph v21 JSON:

 I1  grammar G86 (PR-CL86): syntactic re-enumeration (constructor table, depth <= 3, NF1-NF5), term count and SHA-256 of the id list vs grammar-86.
 I2  residue matrix: cell counts re-derived from the PR-CL86 residue rules and the per-sort census of I1 (19 x 257078 cells, coverage, no DERIVES).
 I3  closure matrix file: SHA-256 of the uncompressed CLOSURE_MATRIX_S86.tsv.gz equals the recorded hash; per-term dimensions are integers in range; S6.count cells
     re-derived from the dimension vectors (cell code F:... iff some star has dim != 3 for non-R sorts).
 I4  DEG: max over |I| = k of |chi_I|^2 / k^2 for the 10 weights of Lambda^2 C^5 (trace-free projection, standard form), k = 1..10, vs npu-deg-86.
 I5  E8: |Z_W(w)| = 600, 48 reflections, degrees 20 / 30 for w = c^6 (own integer root system) vs theta-normaliser-86.
 I6  D5 Weyl dimensions for the OG+(5,10) line bundles j * omega_spin (j = 0..6) vs bwb-native-86 (Borel-Weil values 1, 16, 126, 672, ...).
 I7  PMT: the gate formula of P7.STRUCT86.GATE re-evaluated on all 2^20 subsets with packed bitsets from the JSON node table (own claims, all_of / any_of,
     continuum requirements); entailing count, minimal sets and monotonicity vs pmt-entail-86 / pmt-minimal-86.
 I8  flow: Jacobi identity on the exported g'' structure constants; anomaly sums Tr Y, Tr Y^3 from the exported spectrum; the frozen flow hashes equal the
     S86-RESULTS commit; the comparator ran after it (git order) and its target table appears in no flow source file.
 I9  typed graph v21 JSON: node / edge / EXT counts, no violations, acyclic, STRUCT86 closures contain no N-gate and no transition node.
Writes docs/audit/evidence/session86/check_independent86.json.
"""
import gzip, hashlib, json, subprocess, sys, time
from fractions import Fraction as Fr
from itertools import combinations
from pathlib import Path

import numpy as np

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session86"
def jload(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
OPS = jload("docs/audit/evidence/session86/OPS_ROWS_S86.json")["ops"]
def rows(op, m, task): return [[int(Fr(x)) if Fr(x).denominator == 1 else Fr(x) for x in r[1:]] for r in OPS[op][str(m)]["rows"] if r[0] == str(task)]
RES = {}; FAIL = []
def check(name, cond, detail=""):
    RES[name] = {"pass": bool(cond), "detail": json.loads(json.dumps(detail, default=str))}
    if not cond: FAIL.append(name)
    print(("PASS " if cond else "FAIL ") + name + (" :: " + str(detail)[:300] if detail else ""))

# ---------------------------------------------------------------- I1 grammar
CL = jload("docs/audit/evidence/session86/preregistration/PR-CL86.json")
UN = [("ann", "V", "D"), ("annD", "D", "V"), ("w2", "V", "L2"), ("w3", "V", "L3"), ("s2", "V", "S2"), ("s3", "V", "S3"), ("supp", "L2", "V"), ("core", "L2", "V"),
      ("stabV", "V", "G"), ("stabL", "L2", "G"), ("cent", "G", "G"), ("norm", "G", "G"), ("der", "G", "G"), ("fix", "G", "V"), ("img", "G", "V"), ("inv2", "G", "L2"),
      ("titsS", "A", "A"), ("titsC", "A", "A"), ("avec", "A", "V"), ("aproj", "A", "V"), ("adual", "A", "D")]
COMM = ["V", "D", "L2", "G", "A"]; ORD = [("tensor", "T"), ("dsum", "P"), ("quot", "Q")]
SEEDS = [("SUMP", "V"), ("CAPP", "V"), ("TOP", "V"), ("W", "L2"), ("GL", "G"), ("LX", "A")]; NB = 189
def grammar():
    assert [c[0] for c in CL["constructors"][:21]] == [u[0] for u in UN], "constructor table differs from PR-CL86"
    ids = [s for s, _ in SEEDS]; sort = [t for _, t in SEEDS]; depth = [0] * len(ids); pos = set(ids)
    for d in (1, 2, 3):
        prev = len(ids); nw = []
        for x in range(prev):
            for name, src, dst in UN:
                if src != sort[x]: continue
                if name == "annD" and ids[x].startswith("ann("): continue
                if name == "ann" and ids[x].startswith("annD("): continue
                nw.append((f"{name}({ids[x]})", dst, depth[x] + 1))
        for so in COMM:
            L = sorted([x for x in range(prev) if sort[x] == so], key=lambda x: ids[x])
            for i in range(len(L)):
                for j in range(i + 1, len(L)):
                    x, y = L[i], L[j]
                    if max(depth[x], depth[y]) != d - 1: continue
                    nw.append((f"sum({ids[x]},{ids[y]})", so, d)); nw.append((f"cap({ids[x]},{ids[y]})", so, d))
        LV = [x for x in range(prev) if sort[x] == "V"]
        for x in LV:
            for y in LV:
                if max(depth[x], depth[y]) != d - 1: continue
                for c, (nm, so) in enumerate(ORD):
                    if c == 2 and x == y: continue
                    nw.append((f"{nm}({ids[x]},{ids[y]})", so, d))
        for i_, so, dd in nw:
            if dd == d and i_ not in pos: pos.add(i_); ids.append(i_); sort.append(so); depth.append(d)
        if d == 1:
            for b in range(NB): ids.append(f"idx[{b}]"); sort.append("R"); depth.append(1); pos.add(f"idx[{b}]")
    return ids, sort, depth
def sha48(s): h = hashlib.sha256(s.encode()).digest(); return int.from_bytes(h[:6], "big")
def i1():
    ids, sort, depth = grammar(); j = rows("grammar-86", 0, 15796)[0]
    hx = hashlib.sha256("\n".join(ids).encode()).hexdigest()  # grammar-86 reports sha48 of the hex SHA-256 of the newline-joined id list
    check("I1.grammar_count_and_hash", len(ids) == j[0] == 257078 and sha48(hx) == j[1], (len(ids), sha48(hx), j[:2]))
    return ids, sort, depth

# ---------------------------------------------------------------- I2 residue matrix (rules)
def i2(sort):
    n = len(sort); nR = sum(1 for s in sort if s == "R"); r = rows("residue-matrix-86", 0, 5798); summ = rows("residue-matrix-86", 0, 15798)[0]
    # columns: residue, FAILS, NA, DERIVES, ... ; residues 0..4 predicates FAILS everywhere; 6, 7 R-sort FAILS, rest NA; 8..18 NA
    ok = len(r) == 19 and all(x[3] == 0 for x in r) and all(x[1] + x[2] == n for x in r)
    ok &= all(r[k][1] == n for k in range(5)) and all(r[k][1] == nR and r[k][2] == n - nR for k in (6, 7)) and all(r[k][2] == n for k in range(8, 19))
    check("I2.residue_rules_and_coverage", ok and summ[0] == 19 and summ[1] == n and summ[2] == 19 * n, {"n": n, "R": nR, "s6count_fails": r[5][1]})

# ---------------------------------------------------------------- I3 closure matrix file
def i3(sort):
    p = EV / "CLOSURE_MATRIX_S86.tsv.gz"; rec = (EV / "CLOSURE_MATRIX_S86.sha256").read_text().split()[0]; h = hashlib.sha256(); n = 0; bad = 0; s6 = 0
    with gzip.open(p, "rt", encoding="utf-8") as f:
        head = f.readline(); h.update(head.encode()); cols = head.rstrip("\n").split("\t"); k6 = cols.index("S6.count")
        for line in f:
            h.update(line.encode()); c = line.rstrip("\n").split("\t"); dims = [int(x) for x in c[4].split(",")]; n += 1
            if c[2] != sort[int(c[0])]: bad += 1
            if c[2] != "R":
                fails = any(x != 3 for x in dims)
                if fails != c[k6].startswith("F:"): bad += 1
            if c[k6].startswith("F:"): s6 += 1
    check("I3.closure_file_hash_and_s6count", h.hexdigest() == rec and n == len(sort) and bad == 0 and s6 == rows("residue-matrix-86", 0, 5798)[5][1], (n, bad, s6))

# ---------------------------------------------------------------- I4 DEG
def i4():
    pairs = list(combinations(range(5), 2)); W = []
    for (i, j) in pairs:
        v = [Fr(-2, 5)] * 5; v[i] += 1; v[j] += 1; W.append(v)
    best = {}
    for k in range(1, 11):
        m = Fr(0)
        for I in combinations(range(10), k):
            s = [sum(W[t][c] for t in I) for c in range(5)]; m = max(m, sum(x * x for x in s) / (k * k))
        best[k] = m
    j = {r[0]: r[2] for r in rows("npu-deg-86", 0, 5698)}
    check("I4.deg_maxima", all(best[k] == j[k] for k in range(1, 11)) and best[1] == Fr(6, 5) and all(best[k] < Fr(6, 5) for k in range(2, 11)), {k: str(v) for k, v in best.items()})

# ---------------------------------------------------------------- I5 E8 normaliser (own root system)
def pos_roots(A):
    n = len(A); simple = [tuple(int(i == j) for j in range(n)) for i in range(n)]; roots = set(simple); frontier = list(simple)
    while frontier:
        nxt = []
        for r in frontier:
            for i in range(n):
                p = sum(r[j] * A[j][i] for j in range(n)); q = 0; s = list(r)
                while True:
                    s[i] -= 1
                    if tuple(s) in roots: q += 1
                    else: break
                if q - p > 0:
                    t = list(r); t[i] += 1; t = tuple(t)
                    if t not in roots: roots.add(t); nxt.append(t)
        frontier = nxt
    return sorted(roots)
def i5():
    A = 2 * np.eye(8, dtype=np.int64)
    for i, j in [(0, 2), (2, 3), (3, 4), (4, 5), (5, 6), (6, 7), (1, 3)]: A[i, j] = A[j, i] = -1
    P = pos_roots(A.tolist()); R = np.array([np.array(a) for a in P] + [-np.array(a) for a in P])
    def refl(i):
        S = np.eye(8, dtype=np.int64)
        for c in range(8):
            b = np.zeros(8, dtype=np.int64); b[c] = 1; b[i] -= int(b @ A[:, i]); S[:, c] = b
        return S
    c = np.eye(8, dtype=np.int64)
    for i in range(8): c = c @ refl(i)
    w = np.linalg.matrix_power(c, 6)
    b1 = R[0]; src = None
    for b2 in R:
        s = [np.linalg.matrix_power(w, k) @ b1 for k in range(4)] + [np.linalg.matrix_power(w, k) @ b2 for k in range(4)]
        if np.linalg.matrix_rank(np.array(s, dtype=float)) == 8: src = np.array(s).T; break
    Gs = src.T @ A @ src; Sinv = np.linalg.inv(src.astype(float)); W4 = [np.linalg.matrix_power(w, k) for k in range(4)]
    orb = np.stack([R @ Wk.T for Wk in W4], axis=1); G11 = np.einsum("nkd,de,nle->nkl", orb, A, orb)
    order = 0; refl_ = 0
    for i in [i for i in range(len(R)) if np.array_equal(G11[i], Gs[:4, :4])]:
        G12 = np.einsum("kd,de,nle->nkl", orb[i], A, orb)
        for j in range(len(R)):
            if not (np.array_equal(G12[j], Gs[:4, 4:]) and np.array_equal(G11[j], Gs[4:, 4:])): continue
            z = np.concatenate([orb[i], orb[j]]).T @ Sinv; zr = np.rint(z)
            if np.abs(z - zr).max() > 1e-9: continue
            zr = zr.astype(np.int64)
            if not np.array_equal(zr @ w, w @ zr): continue
            order += 1
            if np.linalg.matrix_rank((zr - np.eye(8, dtype=np.int64)).astype(float)) == 4: refl_ += 1
    s = refl_ + 2; disc = s * s - 4 * order; sq = int(round(disc ** 0.5)); d = ((s - sq) // 2, (s + sq) // 2); j = rows("theta-normaliser-86", 0, 5771)[0]
    check("I5.normaliser_600", len(R) == 240 and order == 600 == j[0] and refl_ == 48 == j[5] and d == (20, 30) == (j[6], j[7]), (order, refl_, d))

# ---------------------------------------------------------------- I6 D5 Weyl dimensions of j * omega_spin
def i6():
    A = [[2, -1, 0, 0, 0], [-1, 2, -1, 0, 0], [0, -1, 2, -1, -1], [0, 0, -1, 2, 0], [0, 0, -1, 0, 2]]; P = pos_roots(A)
    def dim(lam):  # simply laced: prod (lam + rho, a) / (rho, a), (omega_i, a) = coefficient of a_i
        num = Fr(1)
        for a in P: num *= Fr(sum((lam[i] + 1) * a[i] for i in range(5)), sum(a))
        return num
    dims = [int(dim([0, 0, 0, 0, j])) for j in range(7)]
    bw = [r for r in rows("bwb-native-86", 0, 5722)]
    have = {}
    for r in bw:  # [index, twist flags (2), 2 lambda in the epsilon basis (5), BWB dim, Atiyah-Bott dim, ...]
        if r[1] == 0 and r[2] == 0 and r[3] == r[4] == r[5] == r[6] == r[7] and r[3] >= 0: have[r[3]] = r[8]
    ok = dims[:5] == [1, 16, 126, 672, 2772] and all(have.get(j, dims[j]) == dims[j] for j in range(7))
    check("I6.borel_weil_dims", ok, {"weyl": dims, "export": have})

# ---------------------------------------------------------------- I7 PMT by packed bitsets
def i7(G):
    POOL = jload("docs/audit/evidence/session86/preregistration/PR-PMT86.json")["pool_U_PM86"]; N = 1 << len(POOL); idx = np.arange(N, dtype=np.int64)
    by = {n["id"]: n for n in G["nodes"]}; memo = {}
    pk = lambda a: np.packbits(a); TRUE = pk(np.ones(N, dtype=bool)); FALSE = pk(np.zeros(N, dtype=bool))
    def ext(x):
        b = x[2:-3] if x.endswith(".P7") else None
        if b in POOL: return pk((idx >> POOL.index(b)) & 1 == 1)
        if b in ("X10", "X22", "X23b"): return TRUE
        if b in ("D0_EQ_M", "F_ALIGN", "SPINZ4"): return pk((idx >> POOL.index("ISO_CARRIER")) & 1 == 1)
        return FALSE
    sys.setrecursionlimit(100000)
    def val(x):
        if x in memo: return memo[x]
        n = by[x]; o = n["own_claim"]
        if o == "INPUT": v = ext(x)
        elif o != "PROVED": v = FALSE
        else:
            def ok(d):
                if d in n.get("cont", []) and by[d].get("regime") != "CONTINUUM": return FALSE
                return val(d)
            v = TRUE.copy()
            for d in n["all_of"]: v &= ok(d)
            if n["any_of"]:
                a = FALSE.copy()
                for alt in n["any_of"]:
                    t = TRUE.copy()
                    for d in alt: t &= ok(d)
                    a |= t
                v &= a
        memo[x] = v; return v
    ent = np.unpackbits(val("P7.STRUCT86.GATE"))[:N].astype(bool); count = int(ent.sum())
    mono = 0; minimal = []
    for b in range(len(POOL)):
        sub = ent & ((idx >> b) & 1 == 0); sup = ent[idx[sub] | (1 << b)]; mono += int((~sup).sum())
    isMin = ent.copy()
    for b in range(len(POOL)):
        has = (idx >> b) & 1 == 1; isMin[has] &= ~ent[idx[has] & ~(1 << b)]
    minimal = sorted(int(m) for m in idx[isMin])
    jrows = [[int(x) for x in r] for r in OPS["pmt-minimal-86"]["0"]["rows"]]; jm = sorted(r[2] for r in jrows); je = [int(x) for x in OPS["pmt-entail-86"]["0"]["rows"][0]]
    check("I7.pmt_exhaustive_bitset", count == je[1] and mono == 0 and minimal == jm and bool(ent[N - 1]) and not bool(ent[0]) and min(bin(m).count("1") for m in minimal) == je[6],
          {"entailing": count, "minimal": len(minimal), "min_card": min(bin(m).count("1") for m in minimal)})
    always = [POOL[b] for b in range(len(POOL)) if all((m >> b) & 1 for m in minimal)]; never = [POOL[b] for b in range(len(POOL)) if not any((m >> b) & 1 for m in minimal)]
    RES["I7.atoms"] = {"in_every_minimal_set": always, "in_no_minimal_set": never, "minimal_sets": [[POOL[b] for b in range(len(POOL)) if (m >> b) & 1] for m in minimal]}

# ---------------------------------------------------------------- I8 flow
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout
def i8():
    F = jload("docs/audit/evidence/session86/FLOW_OUTPUTS_S86.json")["outputs"]
    def tab(name, tag): return [[Fr(x) for x in r[1:]] for r in F[name]["rows"] if r[0] == str(tag)]
    g = tab("gpp_structure_constants", 35806); dim = int(tab("gpp_structure_constants", 5806)[0][0]); f = np.zeros((dim, dim, dim), dtype=object); f[:] = Fr(0)
    for a, b, k, c, *_ in g: f[int(a), int(b), int(k)] = c; f[int(b), int(a), int(k)] = -c
    bad = 0
    for a in range(dim):
        for b in range(a + 1, dim):
            for c in range(b + 1, dim):
                for m in range(dim):
                    if sum(f[a, b, k] * f[k, c, m] + f[b, c, k] * f[k, a, m] + f[c, a, k] * f[k, b, m] for k in range(dim)) != 0: bad += 1
    check("I8.jacobi", bad == 0 and dim == 12, (dim, bad))
    sp = tab("hypercharge_generator_and_spectrum_on_W", 15807); trY = sum(r[3] * r[4] for r in sp); trY3 = sum(r[3] * r[4] ** 3 for r in sp)
    an = tab("anomaly_sums", 5813)[0]
    check("I8.anomaly_from_spectrum", trY == an[0] and trY3 == an[1] and sum(r[3] for r in sp) == 16, (str(trY), str(trY3)))
    committed = json.loads(git("show", "S86-RESULTS:docs/audit/evidence/session86/FLOW_HASHES_S86.json"))["outputs"]
    check("I8.flow_hashes_frozen_at_S86_RESULTS", all(F[k]["sha256"] == committed[k] for k in committed) and len(committed) == 8)
    in_results = git("ls-tree", "-r", "--name-only", "S86-RESULTS", "docs/audit/evidence/session86/")
    src = "".join((ROOT / p).read_text() for p in ["groupimp/src/main/java/mathematics/jordan/Session86Flow.java"])
    check("I8.comparator_after_results_and_isolated", "COMPARATOR_S86.json" not in in_results and "TARGET" not in src and "Session86Comparator" not in src and "SM-1GEN" not in src)

# ---------------------------------------------------------------- I9 graph JSON
def i9(G):
    nodes = G["nodes"]; by = {n["id"]: n for n in nodes}; edges = sum(len(n["all_of"]) + sum(len(a) for a in n["any_of"]) for n in nodes)
    col = {}
    def cyc(x):
        if col.get(x) == 1: return True
        if col.get(x) == 2: return False
        col[x] = 1; n = by[x]
        for d in n["all_of"] + [d for a in n["any_of"] for d in a]:
            if d in by and cyc(d): return True
        col[x] = 2; return False
    sys.setrecursionlimit(100000); has_cycle = any(cyc(n["id"]) for n in nodes)
    def clo(x):
        out, todo = set(), [x]
        while todo:
            y = todo.pop()
            if y in out or y not in by: continue
            out.add(y); n = by[y]; todo += n["all_of"] + [d for a in n["any_of"] for d in a]
        return out
    bad = sum(1 for n in nodes if n["kind"].startswith("STRUCT86") for y in clo(n["id"]) if y.startswith("N") or y == "CCDR_DIMENSIONAL_TRANSITION")
    check("I9.graph_v21", len(nodes) == G["n_nodes"] == 1804 and edges == G["n_edges"] and not G["violations"] and not has_cycle and bad == 0, (len(nodes), edges, has_cycle, bad))

if __name__ == "__main__":
    t0 = time.time(); ids, sort, depth = i1(); i2(sort); i3(sort); i4(); i5(); i6()
    G = jload("docs/audit/TASK5681_PLUS_TYPED_GRAPH.json"); i7(G); i8(); i9(G)
    out = {"session": 86, "checks": RES, "n_checks": len([k for k in RES if "pass" in RES[k]]), "n_fail": len(FAIL), "failed": FAIL, "seconds": round(time.time() - t0, 1)}
    (EV / "check_independent86.json").write_text(json.dumps(out, indent=1) + "\n"); print(f"{out['n_checks'] - len(FAIL)}/{out['n_checks']} PASS")
    sys.exit(1 if FAIL else 0)
