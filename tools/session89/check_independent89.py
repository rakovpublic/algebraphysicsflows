#!/usr/bin/env python3
"""Session 89 independent checker (T6352). Re-derives without the Java code what can be expressed independently:
I1 L2 Horn closure / antichains (Variants A, B, S88-pool compatibility) from the frozen PR-SEM89 rules; I2 proof objects; I3 L3 STRICT / SPLIT_ALL from clause kinds and
role provenance; I4 LOCAL cut charges in an independent combinatorial spinor model (S+ = even subsets of {1..5}, p_x = 1, p_y = e1^e2), endpoint cuts, reversal and
reversal-invariant cuts; I5 two-fold A1 edges and the fold reflection in the vector representation (numpy); I6 comparator v2.1 recomputed from the exported sector table and
PR-CMP89; I7 the PR-GATE-24 truth table recomputed from the SST-89 layer codes; I8 orientation-cover arithmetic; I9 flow digests identical across routes; I10 Lean
certificate arithmetic; I11 S+ Betti numbers; I12 ablation bookkeeping."""
import json, itertools, sys
from fractions import Fraction
from math import gcd
from functools import reduce
from pathlib import Path
import numpy as np

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session89"
PR = EV / "preregistration"
res = []


def check(name, ok, detail=""):
    res.append({"check": name, "pass": bool(ok), "detail": str(detail)})
    print(("PASS " if ok else "FAIL ") + name + (" — " + str(detail) if detail else ""))


def ops_rows(js, op, arg=""):
    return [[Fraction(x) for x in r] for r in js["ops"][op][arg]["rows"]]


def tagged(rows, tag):
    return [r[1:] for r in rows if r[0] == tag]


sem = json.loads((EV / "TASK6191_PLUS_SEMANTICS.json").read_text())
prsem = json.loads((PR / "PR-SEM89.json").read_text())
cmpj = json.loads((EV / "TASK6191_PLUS_COMPARATOR.json").read_text())
opsj = json.loads((EV / "TASK6191_PLUS_OPS_ROWS.json").read_text())
flow = json.loads((EV / "TASK6191_PLUS_FLOW_OUTPUTS.json").read_text())

# ---------------------------------------------------------------- I1 Horn closure from the preregistered rules
STEPS = prsem["steps"]
POOL = prsem["pool"]
S88_POOL = json.loads((ROOT / "docs/audit/evidence/session88/SEMANTICS_S88.json").read_text())["pool"]


def rules_of(variant):
    R = [(r[0], r[1], [p for p in r[2].split(",") if p], r[3]) for r in prsem["rules"]]
    if variant < 2:
        return R, POOL, STEPS
    out = []
    for rid, c, p, t in R:
        if c == "S2_orient":
            continue
        if rid == "R3.carrier.base":
            out.append(("R3.carrier", "S3", ["X_TENSOR"], "UNIVERSAL_DEFINITIONAL"))
        elif rid == "R7.hyper":
            out.append(("R7.hyper", "S7", ["S4"], "UNIVERSAL"))
        elif rid == "R1.cascade":
            out.append(("R1.cascade", "S1", ["X23a", "D_FOLD", "H_UNIQUE", "N_DIST"], "L1_ONLY"))
        else:
            out.append((rid, c, p, t))
    return out, S88_POOL, [s for s in STEPS if s != "S2_orient"]


def close(s, ADM):
    s = set(s)
    ch = True
    while ch:
        ch = False
        for p, c in ADM:
            if c not in s and set(p) <= s:
                s.add(c)
                ch = True
    return s


def antichain(variant):
    R, pool, steps = rules_of(variant)
    ADM = [(p, c) for _, c, p, t in R if t.startswith("UNIVERSAL")]
    base = {"X23a"} if variant != 1 else set()
    cand = [a for a in pool if not (variant != 1 and a == "X23a")]
    rel = [a for a in cand if any(a in p for p, _ in ADM)]
    ok = {}
    for k in range(len(rel) + 1):
        for comb in itertools.combinations(rel, k):
            ok[frozenset(comb)] = set(steps) <= close(set(comb) | base, ADM)
    mins = [s for s, v in ok.items() if v and all(not ok[s - {a}] for a in s)]
    return sorted([sorted(m) for m in mins], key=lambda l: (len(l), str(l))), ok[frozenset()]


for v, key in ((0, "A"), (1, "B"), (2, "S88_pool_compat")):
    ac, empty = antichain(v)
    java = sorted([sorted(x.split(",")) for x in sem["antichains"][key]], key=lambda l: (len(l), str(l)))
    check(f"I1 L2 antichain {key} (Horn closure from PR-SEM89)", ac == java and not empty, f"{len(ac)} sets, min card {min(map(len, ac))}, empty entails {empty}")

# ---------------------------------------------------------------- I2 proof objects
bad = 0
rid = {r[0]: r for r in prsem["rules"]}
for p in sem["proofs"]:
    have = set(p["pstar"]) | ({"X23a"} if p["variant"] == "A" else set())
    for concl, r in p["steps"]:
        R = rid.get(r)
        prem = [x for x in R[2].split(",") if x] if R else None
        if R is None or R[1] != concl or not R[3].startswith("UNIVERSAL") or not set(prem) <= have:
            bad += 1
        have.add(concl)
    if not set(STEPS) <= have:
        bad += 1
check("I2 every L2 proof object re-checked against the frozen PR-SEM89 rules", bad == 0, f"{len(sem['proofs'])} proofs, {bad} bad")

# ---------------------------------------------------------------- I3 L3 policies from clause kinds and provenance
kinds = {a[0]: a[2].split(",") for a in prsem["atoms"]}
prov = {o[0]: o[2] for o in prsem["atom_objects"]}
okS = okP = True
for p in sem["proofs"]:
    P = set(p["pstar"]) | ({"X23a"} if p["variant"] == "A" else set())
    strict_undef = any(("LORENTZ" in kinds[a] or "FIELD_CONTENT" in kinds[a]) and prov[a] != "TRIVIAL_WITNESS" for a in P)
    blocked = any(prov[a] == "BLOCKED" for a in P)
    exp_s = "GRAPH_ONLY" if strict_undef else "CONDITIONAL"
    exp_p = "GRAPH_ONLY" if blocked else "CONDITIONAL"
    okS &= p["l3_STRICT"]["verdict"] == exp_s
    okP &= p["l3_SPLIT_ALL"]["verdict"] == exp_p
check("I3 L3 STRICT verdicts from clause kinds (LORENTZ / FIELD_CONTENT undefined in M89)", okS)
check("I3 L3 SPLIT_ALL verdicts (only BLOCKED provenance fails)", okP)

# ---------------------------------------------------------------- I4 LOCAL cut charges in an independent combinatorial model
S_even = [frozenset(c) for k in (0, 2, 4) for c in itertools.combinations(range(1, 6), k)]
assert len(S_even) == 16
Ty = {1, 2}


def dx(S):
    return len(S)


def dy(S):
    return len(S & {3, 4, 5}) + len(Ty - S)


def cells():
    c = {}
    for S in S_even:
        c.setdefault((dx(S) // 2, dy(S) // 2), []).append(S)
    return c


C = cells()


def charges(a, b):
    """charge of cell = a X_x + b X_y with X = degree - 5/2, scaled to coprime integers; returns {cell: (dim, q)}."""
    raw = {k: a * (Fraction(2 * k[0]) - Fraction(5, 2)) + b * (Fraction(2 * k[1]) - Fraction(5, 2)) for k in C}
    den = reduce(lambda x, y: x * y // gcd(x, y), [q.denominator for q in raw.values()], 1)
    ints = {k: int(q * den) for k, q in raw.items()}
    g = reduce(gcd, [abs(x) for x in ints.values() if x != 0], 0) or 1
    return {k: (len(C[k]), ints[k] // g) for k in C}


def norm_multiset(ch):
    m = sorted((d, q) for d, q in ch.values())
    neg = sorted((d, -q) for d, q in ch.values())
    return min(m, neg)


cmp_rows = ops_rows(cmpj, "comparator-v21")
java_sec = {o: [r for r in tagged(cmp_rows, 16331) if r[0] == o] for o in (0, 1)}
java_ms = norm_multiset({i: (int(r[3]), int(r[6])) for i, r in enumerate(java_sec[0])})
cx = charges(1, -5)
cy = charges(5, -1)
check("I4 joint cells of (X_x, X_y) on S+: dims {1,1,6,3,3,2}", sorted(len(v) for v in C.values()) == [1, 1, 2, 3, 3, 6], {k: len(v) for k, v in sorted(C.items())})
check("I4 endpoint cut [1:-5] reproduces the Java (dim, 6y) multiset", norm_multiset(cx) == java_ms, norm_multiset(cx))
check("I4 endpoint cut [5:-1] gives the same multiset (orientation reversal)", norm_multiset(cy) == java_ms)
diff = sum(1 for k in C if cx[k][1] != cy[k][1] and cx[k][1] != -cy[k][1])
check("I4 the two endpoint cuts assign different charges to the same physical cells (hidden Z2)", diff >= 2, f"{diff} cells differ")
d11 = len({q for _, q in charges(1, 1).values()})
d1m = len({q for _, q in charges(1, -1).values()})
check("I4 reversal-invariant cuts [1:1] / [1:-1] give 4 / 3 distinct charges (non-SM)", (d11, d1m) == (4, 3), (d11, d1m))
an = [sum(d * q for d, q in ch.values()) for ch in (cx, cy)] + [sum(d * q ** 3 for d, q in ch.values()) for ch in (cx, cy)]
check("I4 anomaly sums sum d y and sum d y^3 vanish for both endpoint cuts", all(x == 0 for x in an), an)

# ---------------------------------------------------------------- I5 two-fold A1 edges in the vector representation
rng = np.random.default_rng(89)
J0 = np.zeros((10, 10))
for i in range(5):
    J0[i, i + 5] = -1
    J0[i + 5, i] = 1
Lx = np.hstack([np.eye(10)[:, :5] - 1j * J0 @ np.eye(10)[:, :5]])


def refl(m):
    m = m.reshape(-1, 1)
    return np.eye(10) - 2 * (m @ m.T) / float((m.T @ m)[0, 0])


def dim_cap(A, B):
    return A.shape[1] + B.shape[1] - np.linalg.matrix_rank(np.hstack([A, B]), tol=1e-9)


good = 0
n_try = 40
for _ in range(n_try):
    m = rng.integers(-5, 6, 10).astype(float)
    n = rng.integers(-5, 6, 10).astype(float)
    n = n - (n @ m) / (m @ m) * m
    tau = refl(m) @ refl(n)
    Ly = tau @ Lx
    Pi = np.vstack([m, n])
    perp = np.linalg.svd(Pi)[2][2:].T
    N = dim_cap(Lx, perp.astype(complex))
    iso = np.allclose(Ly.T @ Ly, 0, atol=1e-8)
    if dim_cap(Lx, Ly) == 3 and N == 3 and iso:
        good += 1
check("I5 generic orthogonal fold pairs give A1 edges (dim L_x cap L_y = 3 = dim L_x cap Pi^perp), L_y isotropic", good == n_try, f"{good}/{n_try}")
m = np.arange(1, 11, dtype=float)
n = np.array([1, -1, 0, 0, 0, 0, 0, 0, 0, 0], float)
n = n - (n @ m) / (m @ m) * m
t1 = refl(m) @ refl(n)
c, s = 3 / 5, 4 / 5
t2 = refl(c * m / np.linalg.norm(m) + s * n / np.linalg.norm(n)) @ refl(-s * m / np.linalg.norm(m) + c * n / np.linalg.norm(n))
t3 = refl(m) @ refl(n + 0.5 * m)
check("I5 fold transport depends only on the plane for orthogonal pairs, and changes for a non-orthogonal pair", np.allclose(t1, t2) and not np.allclose(t1, t3))
check("I5 fold transport = -1 on Pi, +1 on Pi^perp (involution)", np.allclose(t1 @ t1, np.eye(10)) and np.isclose(np.trace(t1), 6))

# ---------------------------------------------------------------- I6 comparator v2.1 from the exported sector table
tgt = sorted(map(tuple, json.loads((PR / "PR-CMP89.json").read_text())["target"]["SM16_colour_weak_6Y"]))
ok = True
for o in (0, 1):
    got = sorted((int(r[4]), int(r[5]), int(r[6])) for r in java_sec[o])
    ok &= got == tgt
    s1 = sum(int(r[3]) * int(r[6]) for r in java_sec[o])
    s3 = sum(int(r[3]) * int(r[6]) ** 3 for r in java_sec[o])
    c2 = sum(int(r[5]) * int(r[6]) for r in java_sec[o] if r[4] > 1)
    w2 = sum(int(r[4]) * int(r[6]) for r in java_sec[o] if r[5] > 1)
    ok &= (s1, s3, c2, w2) == (0, 0, 0, 0)
check("I6 SM16 multiset and anomalies (grav, Y^3, SU3^2 Y, SU2^2 Y) for both orientations", ok)
q = [r for r in java_sec[0] if r[4] == 3 and r[5] == 2][0]
dual = all((r[7], r[8]) == (q[8], q[7]) for r in java_sec[0] if r[4] == 3 and r[5] == 1)
check("I6 colour weights of (3,2) and (3,1) sectors are exchanged by the A2 diagram automorphism", dual)
phys0 = {(int(r[1]), int(r[2])): int(r[6]) for r in java_sec[0]}
phys1 = {(int(r[2]), int(r[1])): int(r[6]) for r in java_sec[1]}
nd = sum(1 for k in phys0 if phys0[k] != phys1.get(k))
check("I6 endpoint assignments differ on physical cells (orientation torsor)", nd == 4, f"{nd} cells")

# ---------------------------------------------------------------- I7 truth table
A, B, Cc, D = "SM_STRUCT_DERIVED_OVER[I89]", "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "SM_STRUCT_OBSTRUCTED"


def choose(layers, rl, empty, l1, l2, l3, l4, og, ce, qs):
    if any(s == 3 for s in layers) and not rl:
        return D
    if all(s == 0 for s in layers) and empty and og and ce:
        return A
    if all(s <= 1 for s in layers) and l1 and l2 and l3 and l4:
        return B if qs else "SM_STRUCT_CONDITIONAL[P*; L1..L4]"
    return Cc


tr = ops_rows(cmpj, "terminal-rule-89")
codes = {A: 0, B: 1, "SM_STRUCT_CONDITIONAL[P*; L1..L4]": 1, Cc: 2, D: 3}
ok = all(codes[choose([int(x) for x in r[1:6]], *[bool(x) for x in r[6:15]])] == int(r[15]) for r in tagged(tr, 6334))
check("I7 synthetic truth-table cases recomputed (all four terminals reachable)", ok and {int(r[15]) for r in tagged(tr, 6334)} == {0, 1, 2, 3})
sst = tagged(ops_rows(cmpj, "sst89-certificate"), 6332)[0]
loc, cas, selS, selP, fld, fam = [int(x) for x in sst[:6]]
l2, l4, og, ce, qs = [bool(x) for x in sst[10:15]]
tS = choose([loc, cas, selS, fld, fam], False, False, True, l2, selS <= 1, l4, og, ce, qs)
tP = choose([loc, cas, selP, fld, fam], False, False, True, l2, selP <= 1, l4, og, ce, qs)
check("I7 terminal STRICT recomputed from layer codes", tS == cmpj["terminal_STRICT"], tS)
check("I7 alternative SPLIT_ALL recomputed from layer codes", tP == cmpj["alternative_SPLIT_ALL"], tP)

# ---------------------------------------------------------------- I8 orientation cover arithmetic
oc = tagged(ops_rows(opsj, "orientation-cover-89"), 6281)[0]
E, OE, _, nat, LG, H1, comp = [int(x) for x in oc]
check("I8 cover: 2 oriented edges per edge; H^1 rank of the line graph = adjacencies - edges + components", OE == 2 * E and H1 == LG - E + comp and nat == 0, f"{LG}-{E}+{comp}={H1}")

# ---------------------------------------------------------------- I9 flow digests
shas = {tuple(r["sha256"]) for r in flow["runs"]}
routes = {r["route"] for r in flow["runs"]}
check("I9 per-output digests identical across all 12 primary runs and both routes", len(shas) == 1 and routes == {"selector", "cascade"}, routes)

# ---------------------------------------------------------------- I10 Lean certificate arithmetic
lean = (ROOT / "formal/session89/LocalSM89.lean").read_text()
ok = True
import re
for o in (0, 1):
    lst = re.search(rf"def charges{o} : List \(Int × Int\) := \[(.*)\]", lean).group(1)
    pairs = [tuple(map(int, p)) for p in re.findall(r"\((-?\d+), (-?\d+)\)", lst)]
    ok &= sum(d * y for d, y in pairs) == 0 and sum(d * y ** 3 for d, y in pairs) == 0 and sum(d for d, _ in pairs) == 16
check("I10 LocalSM89.lean charge lists: dims sum to 16, anomaly theorems true", ok)
hk = (ROOT / "formal/session89/HornKernel89.lean").read_text()
check("I10 HornKernel89.lean has one theorem per L2-minimal set (A and B)", hk.count("\ntheorem pstar_") == len(sem["antichains"]["A"]) + len(sem["antichains"]["B"]))

# ---------------------------------------------------------------- I11 S+ Betti numbers (regression)
fl = ops_rows(opsj, "fam-label-89")
betti = [int(r[1]) for r in tagged(fl, 16322)]
check("I11 S+ dot-orbit Betti numbers palindromic, sum 16", betti == betti[::-1] and sum(betti) == 16, betti)

# ---------------------------------------------------------------- I12 ablation bookkeeping
ab = tagged(ops_rows(opsj, "ablation-89"), 6276)
cnt = [sum(1 for r in ab if int(r[3]) == k) for k in range(4)]
check("I12 ablation cells: every (run, removed atom, output) has one verdict; CHANGED > 0 (non-circular)", len(ab) == sum(cnt) and cnt[1] > 0, f"{len(ab)} cells, UNCHANGED/CHANGED/UNDEFINED/STATUS = {cnt}")

n_pass = sum(r["pass"] for r in res)
(EV / "TASK6191_PLUS_CHECK_INDEPENDENT.json").write_text(json.dumps({"session": 89, "checks": res, "passed": n_pass, "total": len(res)}, indent=1) + "\n")
print(f"check_independent89: {n_pass}/{len(res)} PASS")
sys.exit(0 if n_pass == len(res) else 1)
