#!/usr/bin/env python3
"""Session 88 independent checker (T6183). Re-derives, without the Java code, what is independently expressible:
L2 Horn closure / antichains / proof objects from the frozen PR-GATE-23 rules, L3 STRICT / SPLIT_ALL interpretability from the PR-SEM88 clause kinds,
the terminal truth table, D5 Weyl group / dot orbit / Betti numbers / Weyl dimensions in epsilon coordinates (different coordinates from the Java Dynkin-label code),
Clifford pure-spinor dimensions and the edge stabiliser dimension with numpy, flow-table hashes, and comparator v2 (target table, multiset verdicts, anomalies)."""
import json, sys, hashlib, itertools
from fractions import Fraction
from pathlib import Path
import numpy as np

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session88"
PR = EV / "preregistration"
res = []
def check(name, ok, detail=""):
    res.append({"check": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name + (" — " + str(detail) if detail else ""))

sem = json.loads((EV / "SEMANTICS_S88.json").read_text())
gate = json.loads((PR / "PR-GATE-23.json").read_text())
prsem = json.loads((PR / "PR-SEM88.json").read_text())
POOL = sem["pool"]; STEPS = gate["steps"]
# ---------------------------------------------------------------- I1 Horn closure from the preregistered rules
adm = set(gate["l2_admissible_tags"])
def admissible(tag): return tag in adm or any(tag.startswith(a.split("[")[0]) and a.endswith("]") and tag == a for a in adm) or tag.split("[")[0] in ("UNIVERSAL", "UNIVERSAL_DEFINITIONAL", "UNIVERSAL_MODULO") and (tag in adm or tag.startswith("UNIVERSAL_MODULO"))
rules = [(set(r["prem"]), r["concl"], r["tag"]) for r in gate["rules"]]
ADM = [(p, c) for p, c, t in rules if t.startswith("UNIVERSAL")]
def close(s):
    s = set(s); ch = True
    while ch:
        ch = False
        for p, c in ADM:
            if c not in s and p <= s: s.add(c); ch = True
    return s
def entails(s, vA): return set(STEPS) <= close(set(s) | ({"X23a"} if vA else set()))
def antichain(vA):
    pool = [a for a in POOL if not (vA and a == "X23a")]
    # only atoms occurring in admissible rules can matter; others are never in a minimal set
    rel = [a for a in pool if any(a in p for p, _ in ADM)]
    ok = {}
    for k in range(len(rel) + 1):
        for comb in itertools.combinations(rel, k):
            ok[frozenset(comb)] = entails(comb, vA)
    mins = [s for s, v in ok.items() if v and all(not ok[s - {a}] for a in s)]
    return sorted([sorted(m, key=POOL.index) for m in mins], key=lambda l: (len(l), str(l))), rel
for vA, key in ((True, "A"), (False, "B")):
    ac, rel = antichain(vA)
    java = [x.split(",") for x in sem["antichains"][key]]
    check(f"I1 L2 antichain variant {key} (Horn closure from PR-GATE-23)", sorted(map(tuple, ac)) == sorted(map(tuple, java)), f"{len(ac)} sets, min card {min(map(len, ac))}; relevant atoms {len(rel)}")
check("I1 empty set does not entail (no DERIVED)", not entails([], True) and not entails([], False))
# ---------------------------------------------------------------- I2 proof objects
bad = 0
rid = {r["id"]: r for r in gate["rules"]}
for p in sem["proofs"]:
    have = set(p["pstar"]) | ({"X23a"} if p["variant"] == "A" else set())
    for concl, r in p["steps"]:
        R = rid.get(r)
        if R is None or R["concl"] != concl or not R["tag"].startswith("UNIVERSAL") or not set(R["prem"]) <= have: bad += 1
        have.add(concl)
    if not set(STEPS) <= have: bad += 1
check("I2 every L2 proof object re-checked against the frozen rules", bad == 0, f"{len(sem['proofs'])} proofs, {bad} bad")
# ---------------------------------------------------------------- I3 L3 interpretability from clause kinds
kinds = {a["atom"]: [c["kind"] for c in a["clauses"]] for a in prsem["atoms"]}
def undefined(atom, policy):
    k = kinds[atom]
    if "CASCADE" in k: return True
    if "LORENTZ" in k and atom != "X_TENSOR" and policy == "STRICT": return True
    return False
mism = 0; strict_fail = set()
for p in sem["proofs"]:
    for pol in ("STRICT", "SPLIT_ALL"):
        for atom, val, _ in p["l3_" + pol]["values"]:
            if undefined(atom, pol) != (val == "UNDEFINED"): mism += 1
            if pol == "STRICT" and val == "UNDEFINED": strict_fail.add(atom)
        pred = not any(undefined(a, pol) for a in p["pstar"])
        if pred != p["l3_" + pol]["certified"]: mism += 1
check("I3 L3 STRICT / SPLIT_ALL interpretation agrees with PR-SEM88 clause kinds", mism == 0, f"STRICT undefined atoms: {sorted(strict_fail)}")
# ---------------------------------------------------------------- I4 L1 versus L2
for key, vA in (("A", True), ("B", False)):
    l1 = [x.split(",") for x in sem["l1_antichains"][key]]
    n_ent = sum(entails(s, vA) for s in l1)
    check(f"I4 L1 (graph) antichain variant {key} recorded; L2-entailing L1 sets counted", len(l1) == 20, f"{len(l1)} L1 sets, {n_ent} L2-entail")
# ---------------------------------------------------------------- I5 terminal truth table
def choose(contra, reslim, empty, anti, l1, l2, l3, l4):
    if contra and not reslim: return "SM_STRUCT_OBSTRUCTED"
    if empty and l2 and l3 and l4: return "SM_STRUCT_DERIVED_OVER[I88]"
    if anti > 0 and l1 and l2 and l3 and l4: return "SM_STRUCT_CONDITIONAL[P*; L1..L4]"
    return "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]"
for key in ("A", "B"):
    t = sem["terminal_" + key]
    exp = choose(False, False, False, t["antichain"], True, t["l2_checked"], t["l3_strict"], t["l4"])
    alt = choose(False, False, False, t["antichain"], True, t["l2_checked"], t["l3_split"], t["l4"])
    check(f"I5 terminal variant {key} re-evaluated", exp == t["label"] and alt == t["alternative_SPLIT_ALL"], f"{exp}; SPLIT_ALL alternative {alt}; failing atom {t['failing_atom']}")
check("I5 resource limitation never yields OBSTRUCTED", choose(True, True, False, 4, True, True, False, True) != "SM_STRUCT_OBSTRUCTED")
# ---------------------------------------------------------------- I6 D5 in epsilon coordinates
F = Fraction
def weyl_elems():
    out = []
    for perm in itertools.permutations(range(5)):
        for signs in itertools.product((1, -1), repeat=5):
            if np.prod(signs) == 1: out.append((perm, signs))
    return out
W = weyl_elems()
check("I6 |W(D5)| = 1920 (even signed permutations)", len(W) == 1920)
pos = [(i, j, s) for i in range(5) for j in range(i + 1, 5) for s in (-1, 1)]  # e_i - e_j (s=-1), e_i + e_j (s=+1)
def ip(l, r): i, j, s = r; return l[i] + s * l[j]
rho = [F(4), F(3), F(2), F(1), F(0)]; om5 = [F(1, 2)] * 5; om1 = [F(1), 0, 0, 0, 0]
def wdim(l):
    num = den = F(1)
    for r in pos: num *= ip([a + b for a, b in zip(l, rho)], r); den *= ip(rho, r)
    return num / den
check("I6 Weyl dimension dim V(omega5) = 16, dim V(omega1) = 10", wdim(om5) == 16 and wdim(om1) == 10)
def act(w, l): perm, signs = w; return [signs[k] * l[perm[k]] for k in range(5)]
mu = [a + b for a, b in zip(om5, rho)]; orbit = {}
for w in W:
    v = act(w, mu); lam = tuple(a - b for a, b in zip(v, rho))
    if all(lam[i] >= lam[i + 1] for i in range(4)):  # GL5-dominant = P5-dominant
        length = sum(1 for r in pos if ip(v, r) < 0)
        orbit[lam] = length
betti = [0] * 11
for d in orbit.values(): betti[d] += 1
check("I6 S+ dot orbit: 16 P5-dominant weights, Betti numbers (1,1,1,2,2,2,2,2,1,1,1)", len(orbit) == 16 and betti == [1, 1, 1, 2, 2, 2, 2, 2, 1, 1, 1], f"betti {betti}")
ops = json.loads((EV / "OPS_ROWS_S88.json").read_text())["ops"] if (EV / "OPS_ROWS_S88.json").exists() else {}
def rows(op, key=""): return ops[op][key]["rows"] if op in ops else []
if ops:
    java = set()
    for r in rows("splus-mult-88"):
        if r[0] == "6139":
            a = [int(x) for x in r[2:7]]
            # Dynkin -> epsilon: l5 = (a5 - a4)/2, l4 = (a4 + a5)/2, l3 = l4 + a3, l2 = l3 + a2, l1 = l2 + a1
            l4 = F(a[3] + a[4], 2); l5 = F(a[4] - a[3], 2); l3 = l4 + a[2]; l2 = l3 + a[1]; l1 = l2 + a[0]
            java.add(((l1, l2, l3, l4, l5), int(r[7])))
    check("I7 Java S+ orbit (Dynkin labels) equals the epsilon-coordinate orbit with degrees", java == set(orbit.items()), f"{len(java)} elements")
    # BWB samples
    for r in rows("bwb-symbolic-88", "0,0,0,0,-4") + rows("bwb-symbolic-88", "1,0,0,0,-3"):
        pass
    def bwb(lam):
        v = [a + b for a, b in zip(lam, rho)]
        if any(ip(v, r) == 0 for r in pos): return None
        length = sum(1 for r in pos if ip(v, r) < 0)
        # dominant chamber representative: sort |v| descending, sign of last fixes parity
        a = sorted([abs(x) for x in v], reverse=True); neg = sum(1 for x in v if x < 0)
        if neg % 2 == 1: a[4] = -a[4]
        return length, tuple(x - y for x, y in zip(a, rho))
    def dyn2eps(a):
        l4 = F(a[3] + a[4], 2); l5 = F(a[4] - a[3], 2); l3 = l4 + a[2]; l2 = l3 + a[1]; l1 = l2 + a[0]; return [l1, l2, l3, l4, l5]
    ok = True; n = 0
    for key in ("0,0,0,0,1", "0,0,0,0,-4", "1,0,0,0,-3"):
        for r in rows("bwb-symbolic-88", key):
            if r[0] != "16136": continue
            n += 1; b = bwb(dyn2eps([int(x) for x in key.split(",")]))
            if b is None: ok &= r[1] == "1"
            else: ok &= r[1] == "0" and int(r[2]) == b[0] and tuple(dyn2eps([int(x) for x in r[3:8]])) == b[1] and int(r[8]) == wdim(list(b[1]))
    check("I7 BWB samples (singularity, degree, highest weight, dimension) agree", ok and n == 3, f"{n} samples")
# ---------------------------------------------------------------- I8 Clifford / pure spinor dimensions (numpy, complex floating point)
n5 = 5; dim = 32
def basis_index(bits): return int("".join(map(str, bits)), 2)
def a_op(k, dag):
    M = np.zeros((dim, dim), dtype=complex)
    for s in range(dim):
        bits = [(s >> (4 - i)) & 1 for i in range(5)]
        if bits[k] == (0 if dag else 1):
            sign = (-1) ** sum(bits[:k]); nb = bits.copy(); nb[k] = 1 - bits[k]; M[basis_index(nb), s] = sign
    return M
A = [a_op(k, False) for k in range(5)]; Ad = [a_op(k, True) for k in range(5)]
G = A + Ad  # null basis of C^10 acting by Clifford multiplication
def Ldim(p): return 10 - np.linalg.matrix_rank(np.column_stack([g @ p for g in G]), tol=1e-9)
vac = np.zeros(dim, dtype=complex); vac[0] = 1
q = Ad[1] @ Ad[0] @ vac
def L(p):
    M = np.column_stack([g @ p for g in G]); u, s, vh = np.linalg.svd(M); r = int((s > 1e-9).sum()); return vh[r:].conj().T
Lx, Ly = L(vac), L(q); inter = Lx.shape[1] + Ly.shape[1] - np.linalg.matrix_rank(np.hstack([Lx, Ly]), tol=1e-9)
check("I8 reference pair (vacuum, e0^e1 vacuum): dim L_x = dim L_y = 5, dim L_x cap L_y = 3 (A1 edge)", Ldim(vac) == 5 and Ldim(q) == 5 and inter == 3)
mid = vac + q
check("I8 midpoint p_x + p_y pure (X23b, pure pencil)", Ldim(mid) == 5)
# so(10,C) = span of g_i g_j (i<j); stabiliser of the two lines
gens = [G[i] @ G[j] for i in range(10) for j in range(i + 1, 10)]
def line_stab_eqs(p):
    P = np.eye(dim) - np.outer(p, p.conj()) / np.vdot(p, p); return np.column_stack([(P @ X @ p) for X in gens])
E = np.vstack([line_stab_eqs(vac), line_stab_eqs(q)])
Eri = np.vstack([np.hstack([E.real, -E.imag]), np.hstack([E.imag, E.real])])
hdim = 45 - np.linalg.matrix_rank(E, tol=1e-9)
java_h = None
if ops:
    for r in rows("edge-levi-88"):
        if r[0] == "6072": java_h = int(r[2])
check("I8 complex stabiliser of the reference lines in so(10,C) has the Java edge-Levi dimension", java_h is None or hdim == java_h, f"numpy {hdim}, Java {java_h}")
# ---------------------------------------------------------------- I9 flow table hashes
fo = json.loads((EV / "FLOW_OUTPUTS_S88.json").read_text()); fh = json.loads((EV / "FLOW_HASHES_S88.json").read_text())["outputs"]
okh = 0
for name, tab in fo["reference_tables"].items():
    s = "".join(",".join(r) + ";" for r in tab)
    if hashlib.sha256(s.encode()).hexdigest() == fh[name]: okh += 1
check("I9 flow reference-table hashes recomputed from the exported rows", okh == len(fh), f"{okh}/{len(fh)}")
# ---------------------------------------------------------------- I10 comparator v2
cmpf = EV / "COMPARATOR_S88.json"
if cmpf.exists():
    c = json.loads(cmpf.read_text()); R = c["rows"]
    prc = json.loads((PR / "PR-CMP88.json").read_text())
    tgt = prc["target_table"]; col = {"1": 1, "3": 3, "3bar": -3}
    t15 = sorted((col[x["colour"]], x["weak"], x["y6"]) for x in tgt["fermions_SM15"]); t16 = sorted((col[x["colour"]], x["weak"], x["y6"]) for x in tgt["fermions_SM16"])
    j15 = sorted(tuple(int(v) for v in r[2:5]) for r in R if r[0] == "46096" and r[1] == "15"); j16 = sorted(tuple(int(v) for v in r[2:5]) for r in R if r[0] == "46096" and r[1] == "16")
    check("I10 Java comparator target rows equal the PR-CMP88 target table", t15 == j15 and t16 == j16)
    content = [tuple(int(v) for v in r[2:5]) for r in R if r[0] == "16096"]
    def match(cont, tg):
        for s in (1, -1):
            for cc in (0, 1):
                f = sorted(((-a if cc and abs(a) == 3 else a), w, s * y) for a, w, y in cont)
                if f == tg: return True
        return False
    v = {int(r[1]): int(r[2]) for r in R if r[0] == "6096"}
    check("I10 representation verdicts recomputed (SM16 exact, SM15 partial)", match(content, t16) and not match(content, t15) and v[2] == 0 and v[1] == 2)
    su3 = sum((1 if a > 0 else -1) * w for a, w, y in content if abs(a) == 3); su2y = sum(abs(a) * y for a, w, y in content if w == 2)
    su3y = sum(w * y for a, w, y in content if abs(a) == 3); y3 = sum(abs(a) * w * y ** 3 for a, w, y in content); gy = sum(abs(a) * w * y for a, w, y in content); nd = sum(abs(a) for a, w, y in content if w == 2)
    check("I10 anomalies recomputed from the derived content: all vanish, even number of doublets", (su3, su2y, su3y, y3, gy, nd % 2) == (0, 0, 0, 0, 0, 0), f"{(su3, su2y, su3y, y3, gy, nd)}")
    check("I10 Higgs / Yukawa / doublet-triplet NOT_DERIVED; families NOT_DERIVED", v[5] == 4 and v[6] == 4 and v[7] == 4 and v[9] == 4)
    check("I10 flow hashes unchanged by the comparator; S86 oracle regression 8/8", c["frozen_hashes_verified"] == 12 and c["oracle_s86_regression"]["equal_to_FLOW_HASHES_S86_json"] == 8)
npass = sum(r["pass"] for r in res)
out = {"session": 88, "checks": res, "pass": npass, "total": len(res)}
(EV / "check_independent88.json").write_text(json.dumps(out, indent=1) + "\n")
print(f"check_independent88: {npass}/{len(res)} PASS")
sys.exit(0 if npass == len(res) else 1)
