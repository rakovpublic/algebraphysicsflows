#!/usr/bin/env python3
"""Session 100 independent checker (T8221). Pure Python (fractions, itertools, hashlib, math); no session imports and no Java-generated expectations: every expected
value below is recomputed here from the definitions of prompt sections 3.2-3.14, from the preregistered closed forms in preregistration/PREDICTIONS_S100.json and
SF1_CD1_WITNESSES_S100.json (committed at S100-PREREG, before the FLOW commit), or is a classical fact named in the check (E8 root system built here from its Cartan
matrix). It reads docs/audit/evidence/session100/evidence100.json and writes CHECK_INDEPENDENT100.json.
Check families: R1 hashes / upstream links, OT1-OT4, SF1, CD1-CD4, NR1, first hit, P7 descent, A3, E8 Kac, KA1, fermionic (Cl(3,1) lemma), spin lifts, history laws, SST-100.
Usage: python3 tools/session100/check_independent100.py"""
import hashlib, itertools, json, math, re, sys
from fractions import Fraction as F
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session100"
E = json.loads((EV / "evidence100.json").read_text(encoding="utf-8")); P = E["pipeline"]
PRE = json.loads((EV / "preregistration/PREDICTIONS_S100.json").read_text(encoding="utf-8"))
CHECKS = []
def check(name, ok, detail=""):
    CHECKS.append({"check": name, "pass": bool(ok), "detail": str(detail)[:300]}); return ok
def fr(x): return F(str(x))
def cert(k): return P[k]["result"]["certificate"]
def st(k): return P[k]["result"]["status"]
def op(name, inp=None):
    for o in E["ops"]:
        if o["op"] == name and (inp is None or o["input"] == inp): return o
    raise KeyError(name + " " + str(inp))
def alg(prefix): return next(a for a in E["algebra"] if a["op"].startswith(prefix))

# ---------------------------------------------------------------- R1 hashes and same-run upstream links
for k, e in P.items():
    check(f"R1.hash[{k}]", hashlib.sha256(e["result_raw"].encode("utf-8")).hexdigest() == e["result_hash"], e["result_hash"][:16])
    check(f"R1.raw_parses[{k}]", json.loads(e["result_raw"]) == e["result"], k)
links = 0
for k, e in P.items():
    for u in filter(None, e["upstream"].split(",")):
        name, h = u.split("=", 1)
        if name in P: links += 1; check(f"R1.upstream[{k}<-{name}]", P[name]["result_hash"] == h, h[:16])
check("R1.upstream_links_present", links >= 15, links)

# ---------------------------------------------------------------- OT1 / OT4: uniform box occupancy U = V diag(L^2) / sum L^2, trace = V (P1, P4)
def vol(L): return math.prod(F(x) for x in L)
def esym(a, k): return sum(math.prod(F(x) for x in c) for c in itertools.combinations(a, k))
def area(L): return 2 * esym(L, len(L) - 1)
def uniform_U(L): V, s = vol(L), sum(F(x) ** 2 for x in L); return [V * F(x) ** 2 / s for x in L]
def mat(c): return [[fr(x) for x in row] for row in c]
for name, L, res in (("I3 box (1,2,3,5)", [1, 2, 3, 5], cert("fold-occupancy-tensor-v2")), ("cube (1,1,1,3)", [1, 1, 1, 3], op("fold-occupancy-tensor-v2")["result"]["certificate"])):
    U = mat(res["U"]); d = uniform_U(L)
    check(f"OT1.U_diag[{name}]", [U[i][i] for i in range(len(L))] == d, d)
    check(f"OT1.U_offdiag_zero[{name}]", all(U[i][j] == 0 for i in range(len(L)) for j in range(len(L)) if i != j))
    check(f"OT1.symmetric[{name}]", all(U[i][j] == U[j][i] for i in range(len(L)) for j in range(len(L))))
    check(f"OT1.trace=S_total=V[{name}]", sum(U[i][i] for i in range(len(L))) == vol(L) == fr(res["S_total"]), vol(L))
    check(f"OT4.argmin_U=argmin_L[{name}]", [i for i, x in enumerate(d) if x == min(d)] == [i for i, x in enumerate(L) if x == min(L)])
# selection: q_sel = multiplicity of the least diagonal value (U diagonal in the box frame, g = I)
for inp, L in (("[4, 0, 1, 1, 1, 3, 0]", [1, 1, 1, 3]), ("[3, 0, 1, 1, 2, 0]", [1, 1, 2]), ("[5, 0, 2, 2, 3, 3, 7, 0]", [2, 2, 3, 3, 7])):
    s = op("fold-selection-subspace", inp)["result"]["certificate"]; d = uniform_U(L)
    check(f"OT2.q_sel[{L}]", s["q_sel"] == d.count(min(d)) and fr(s["lambda_min"]) == min(d), (s["q_sel"], s["lambda_min"]))
s = cert("fold-selection-subspace"); check("OT2.q_sel[I3]", s["q_sel"] == 1 and fr(s["lambda_min"]) == F(10, 13), s["lambda_min"])
# OT2 Rayleigh example (P2): U = R diag(1,3) R^T, R = [[3/5,-4/5],[4/5,3/5]]: the frame-axis minimum exceeds lambda_min = 1
R = [[F(3, 5), F(-4, 5)], [F(4, 5), F(3, 5)]]; D = [F(1), F(3)]
U2 = [[sum(R[i][k] * D[k] * R[j][k] for k in range(2)) for j in range(2)] for i in range(2)]
check("OT2.rayleigh_non_eigenframe", min(U2[0][0], U2[1][1]) > 1 and U2[0][0] + U2[1][1] == 4, (U2[0][0], U2[1][1]))
# OT3 codimension by parameter count: dim{mult >= q} = q(n-q) + 1 + (n-q)(n-q+1)/2
rows = cert("fold-selection-codimension")["rows"]
for r in rows:
    n, q = r["n"], r["q"]; dim = q * (n - q) + 1 + (n - q) * (n - q + 1) // 2; amb = n * (n + 1) // 2
    check(f"OT3.codim[n={n},q={q}]", r["codim"] == amb - dim == q * (q + 1) // 2 - 1 and r["diag_codim"] == q - 1, (r["codim"], amb - dim))
check("OT3.rows_cover_n2..6", sorted({r["n"] for r in rows}) == [2, 3, 4, 5, 6], len(rows))
check("OT3.genericity_not_transferred", cert("fold-selection-codimension")["genericity_transfer"].startswith("GENERICITY_NOT_TRANSFERRED"))

# ---------------------------------------------------------------- SF1: isoperimetric I(fold a) = A(L')/V(L')^e under e = (n'-1)/n' and e = (k-2)/(k-1), k = n + 1 (P5)
def iso_argmin(L, e):
    vals = []
    for a in range(len(L)):
        Lr = L[:a] + L[a + 1:]; vals.append(float(area(Lr)) / float(vol(Lr)) ** float(e))
    m = min(vals); return [i for i, x in enumerate(vals) if abs(x - m) < 1e-12]
def iso_exact_argmin(L, e):   # exact: compare A^s V^-r via integers
    r_, s_ = e.numerator, e.denominator; keys = []
    for a in range(len(L)):
        Lr = L[:a] + L[a + 1:]; keys.append((area(Lr) ** s_, vol(Lr) ** r_))
    best = []
    for a, (A, V) in enumerate(keys):
        if not best: best = [a]; continue
        A0, V0 = keys[best[0]]; c = A * V0 - A0 * V
        if c < 0: best = [a]
        elif c == 0: best.append(a)
    return best
def rules(L):
    n = len(L); d = uniform_U(L); occ = [i for i, x in enumerate(d) if x == min(d)]
    phi = [2 * vol(L) / (F(L[a]) * area(L)) for a in range(n)]; cap = [i for i, x in enumerate(phi) if x == max(phi)]
    return occ, cap, iso_exact_argmin(L, F(n - 2, n - 1)), iso_exact_argmin(L, F(n - 1, n))
occ, cap, iS, iL = rules([1, 1, 1, 3]); sf = op("fold-selection-rules", "[0, 4, 0, 1, 1, 1, 3, 0]")["result"]
check("SF1.witness_(1,1,1,3)_distinct", occ == [0, 1, 2] and iS == [3] and iL == [3] and sf["status"].startswith("SELECTION_RULES_DISTINCT"), (occ, iS, iL))
check("SF1.float_cross_check", iso_argmin([1, 1, 1, 3], F(2, 3)) == iS and iso_argmin([1, 1, 1, 3], F(3, 4)) == iL)
check("SF1.capacity=occupancy_on_uniform_boxes", cap == occ and sf["certificate"]["argmax_capacity"] == occ)
check("SF1.prereg_witness", "(1,1,1,3)" in json.dumps(PRE) and "SELECTION_RULES_DISTINCT" in json.dumps(PRE))
for n, M in ((3, 3), (4, 4)):
    dS = dL = dC = tot = 0
    for L in itertools.combinations_with_replacement(range(1, M + 1), n):
        occ, cap, iS, iL = rules(list(L)); tot += 1; dS += iS != occ; dL += iL != occ; dC += cap != occ
    c = op("fold-selection-rules", f"[1, {n}, {M}]")["result"]["certificate"]
    check(f"SF1.grid[n={n},L<={M}]", (c["boxes"], c["disagree_iso_scale_invariant"], c["disagree_iso_literal"], c["disagree_capacity"]) == (tot, dS, dL, dC), (tot, dS, dL, dC))
occ, cap, iS, iL = rules([1, 2, 3, 5]); check("SF1.I3_box_agree", occ == cap == iS == iL == [0] and cert("fold-selection-rules")["all_rules_agree"])

# ---------------------------------------------------------------- CD1 product-region identity and capacity ratio (P6)
for n in range(2, 11):
    L = [F(i + 2, i + 1) * (i + 1) for i in range(n)]
    for a in range(n):
        Lr = L[:a] + L[a + 1:]; ok = area(L) == L[a] * (area(Lr) if len(Lr) > 1 else 2) + 2 * vol(Lr) if len(Lr) > 1 else True
        if not ok: break
    check(f"CD1.product_identity[n={n}]", ok)
pr = cert("fold-product-region")
check("CD1.A_pre=122=62+2*30", fr(pr["A_pre"]) == area([1, 2, 3, 5]) == 122 and fr(pr["A_residual_boundary"]) == area([2, 3, 5]) == 62 and fr(pr["V_residual"]) == 30)
phi = 2 * vol([2, 3, 5]) / area([1, 2, 3, 5]); cr = cert("cascade-capacity-ratio")
check("CD1.phi=30/61", fr(pr["phi"]) == phi == F(30, 61) and fr(cr["phi"]) == phi)
check("CD1.capacity_ratio=1-phi=31/61", fr(cr["capacity_ratio"]) == 1 - phi == F(31, 61))
check("CD1.chi+_f0=61/31(S99 E31)", 1 / (1 - phi) == F(61, 31) == F(122, 62) and "61/31" in op("cascade-capacity-ratio", "[4, 1, 2, 3, 5, 0, 1]")["result"]["status"])
check("CD1.f_symbolic_in_production", cr["f_numeric_production"] is False and "SYMBOLIC" in cr["f"])
c3 = op("cascade-capacity-ratio", "[4, 1, 2, 3, 5, 3, 0]")["result"]["certificate"]
check("CD1.axis3_phi=6/61", fr(c3["phi"]) == 2 * vol([1, 2, 3]) / area([1, 2, 3, 5]) == F(6, 61))
tb = cert("cascade-timing-branch")
check("CD2.trichotomy", [b["condition"] for b in tb["branches"]] == ["f < phi", "f = phi", "f > phi"] and tb["branches"][1]["verdict"].startswith("UNDERDETERMINED"))
# CD3 burst: successive shortest-axis folds of (1,2,3,5,7,11,13) to the endpoint 4; phi_i = 2 V'_i / A_i
Lb = [1, 2, 3, 5, 7, 11, 13]; ev = op("cascade-burst", "[7, 1, 2, 3, 5, 7, 11, 13, 4, 1]")["result"]["certificate"]["events"]; cur = list(Lb); phis = []
while len(cur) + 1 > 4 + 0 and len(cur) > 3:
    a = cur.index(min(cur)); rest = cur[:a] + cur[a + 1:]; phis.append(2 * vol(rest) / area(cur)); cur = rest
check("CD3.burst_events=4", len(ev) == 4 == len(phis), len(ev))
check("CD3.burst_phis", [fr(e["phi"]) for e in ev] == phis, [str(x) for x in phis])
check("CD3.events_rank_one_with_hashes", all(e["q_metric"] == 1 and len(e["reset_hash"]) == 64 and len(e["capacity_hash"]) == 64 for e in ev))
check("CD3.queue_absent_not_established", st("cascade-burst").startswith("BURST_NOT_ESTABLISHED"))
check("CD3.tie_typed", op("cascade-burst", "[4, 1, 1, 2, 3, 3, 1]")["result"]["status"].startswith("BURST_CONDITIONAL_TIE"))
en = cert("cascade-endpoint"); last = [5, 7, 11, 13]
check("CD4.phi_5->4=1001/2556", fr(en["phi_terminal"]) == 2 * vol([7, 11, 13]) / area(last) == F(1001, 2556), en["phi_terminal"])
check("CD4.no_physical_identification", en["physical_identification"] is False and st("cascade-endpoint").startswith("BURST_ENDPOINT_TENSION"))
for inp, q in (("[10, 6]", 6), ("[5, 1]", 1), ("[11, 7]", 7)):
    c = (cert("cascade-direct-vs-burst") if inp == "[10, 6]" else op("cascade-direct-vs-burst", inp)["result"]["certificate"])
    check(f"CD3.direct_vs_burst[q={q}]", c["direct"] == c["burst"] == {"metric": 1, "vectors": q, "scalars": q * (q + 1) // 2}, c["direct"])
# compression C47: post-fold occupancy = (sum L^2 / sum L'^2) * restriction for a content-preserving uniform box
for inp, a, ratio in (("[4, 0, 1, 2, 3, 5, 0, 0]", 0, F(39, 38)), ("[4, 0, 1, 2, 3, 5, 0, 3]", 3, F(39, 14))):
    s = sum(F(x) ** 2 for x in [1, 2, 3, 5]); sr = s - F([1, 2, 3, 5][a]) ** 2
    row = next(x for x in E["algebra"] if x["op"] == "CascadeHistory.compression-order" and x["input"] == inp)
    check(f"CD3.compression[axis {a}]", s / sr == ratio and str(ratio) in row["result"]["status"], s / sr)
h = alg("CascadeHistory laws")
check("CD3.history_laws", h["associative"] and h["identity"] and h["q_eff_additive"] and h["reuse_rejected"] and h["events"] == 4 and h["bursts"] == 1, h)

# ---------------------------------------------------------------- NR1 metric projection (P10)
for inp, comp, q in (("[4, 0, 1, 1, 1, 3, 0, 0]", "SINGLE", 1), ("[4, 0, 1, 1, 1, 3, 0, 1]", "PROJECTOR", 3)):
    c = op("fold-metric-reset", inp)["result"]["certificate"]
    check(f"NR1.{comp}_q_metric={q}", c["completion"] == comp and c["q_metric"] == q and c["kernel_dimension"] == q and c["q_event_native"].startswith("NOT_COMPUTABLE"), c["q_metric"])
c = cert("fold-metric-reset"); hm = mat(c["h"]); nk = [fr(x) for x in c["n_k"]]
check("NR1.h=g-nn^T(I3,SINGLE)", all(hm[i][j] == (1 if i == j else 0) - nk[i] * nk[j] for i in range(4) for j in range(4)))
hc = op("fold-hard-core-test", "[4, 0, 1, 1, 1, 3, 0]")["result"]
check("NR1.projector_tension_q_sel3", "PROJECTOR tension" in hc["status"] and hc["certificate"]["q_source"] == 1)
check("HC.q_source=1_HARD_CORE", cert("fold-hard-core-test")["q_source"] == 1 and P["fold-hard-core-test"]["result"]["provenance"] == "HARD_CORE")

# ---------------------------------------------------------------- first hit (P11): I1 content 61, chi(u) = (60 u^3 + 62 u) / 61 on the contracting branch, root of 60u^3 + 62u - 61
fx = E["fixture_only"]["fold-first-hit"]["result"]
lo, hi = [F(x) for x in re.findall(r"\((\d+/\d+), (\d+/\d+)\]", fx["status"])[0]]
g = lambda u: 60 * u ** 3 + 62 * u - 61
check("FH.root_bracket", g(lo) < 0 <= g(hi) and hi - lo < F(1, 10 ** 9), (float(lo), float(hi)))
check("FH.forward_not_reached_fixture", "forward TRIGGER_NOT_REACHED" in fx["status"] and fx["provenance"] == "FIXTURE")
check("FH.I3_vector_field_absent", st("fold-trigger-reached").startswith("VECTOR_FIELD_ABSENT"))

# ---------------------------------------------------------------- P7 local-carrier descent (P12)
comps = cert("q-invariant-plane-variety")["components"]; stat = [c["status"].split("[")[0] for c in comps]
check("P7.components=17", len(comps) == 17, len(comps))
check("P7.2_determined_14_moduli_1_obstructed", (stat.count("DETERMINED"), stat.count("MODULI"), stat.count("OBSTRUCTED")) == (2, 14, 1), stat)
check("P7.moduli_dims_10x6_4x2", sorted(c["inv2_dim"] for c in comps if c["status"].startswith("MODULI")) == [2] * 4 + [6] * 10)
check("P7.cycle_rank_E-V+1", all(c["fundamental_cycles"] == c["nonsingular_edges"] - c["vertices"] + 1 for c in comps))
pi = cert("p7-path-independence")["components"]
check("P7.path_independence_10_of_17", sum(c["all_planes_path_independent"] for c in pi) == 10 == sum(c["non_identity_holonomies"] == 0 for c in pi))
de = cert("p7-descent")
check("P7.glued_V28_E67", de["glued_vertices"] == 28 and de["glued_edges"] == 67)
check("P7.glued_cycle_rank", all(c["fundamental_cycles"] == c["nonsingular_edges"] - c["vertices"] + 1 for c in de["glued_components"]) and sum(c["vertices"] for c in de["glued_components"]) == 28)
check("P7.descent_obstructed_with_witness", de["existence"] is False and de["witness"]["status"].startswith("OBSTRUCTED") and not de["cech_h1_used_without_cover"] and not de["local_choice_made"])
fp = cert("q-fibre-product")["rows"]; kinds = [r.get("fibre_status", r.get("status", "")).split("[")[0] for r in fp]
check("P7.13_shared_fibres", len(fp) == 13, len(fp))
check("P7.fibre_product_6_1_6", re.search(r"6 empty, 1 unique, 6 moduli", st("q-fibre-product")) is not None)
ov = alg("LocalCarrierAtlas.p7-atlas > overlap-compare")["result"]; cnt = dict(re.findall(r"(\w+)=(\d+)", ov["status"]))
check("P7.overlap_recount_277", sum(map(int, cnt.values())) == 277 == ov["certificate"]["pairs"], cnt)
pw = alg("LocalCarrierAtlas.p7-atlas > obstruction-witness")["result"]["certificate"]
check("P7.pairwise_C(16,2)=120", pw["pairs"] == math.comb(16, 2) == 120 and len(pw["obstructed_pairs"]) == 19, (pw["pairs"], len(pw["obstructed_pairs"])))
co = alg("LocalCarrierAtlas.p7-atlas > cocycle")["result"]["certificate"]
check("P7.cocycle_16_of_39", co["fundamental_cycles"] == 39 and co["non_identity_cycle_holonomies"] == 16)
check("P7.q_extension_8_of_81", st("q-extension").startswith("Q_EXTENSION[8 of 81"))
check("P7.without_cx15_obstructed", op("p7-descent", "[15, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14]")["result"]["status"].startswith("Q_DESCENT_OBSTRUCTED"))

# ---------------------------------------------------------------- A3 selector theorem (P13)
cs = cert("a3-selector-theorem")["candidates"]
check("A3.5_candidates_none_all_four", len(cs) == 5 and not any(all(c[k] for k in ("equivariance", "existence", "uniqueness", "compatibility")) for c in cs))
check("A3.every_candidate_target_shaped", all(c["verdict"].startswith("A3_TARGET_SHAPED") for c in cs) and st("a3-selector-theorem").startswith("A3_NOT_SELECTED"))
check("A3.descent_evidence_hash=run_descent", next(c for c in cs if c["candidate"].startswith("global Q descent"))["evidence_hash"] == P["p7-descent"]["result_hash"])
check("A3.invariant_distinction_only", "INVARIANT_DISTINCTION_ONLY" in cs[0]["verdict"])

# ---------------------------------------------------------------- E8 Kac gradings (P14): root system from the Bourbaki Cartan matrix
EDG = [(1, 3), (3, 4), (4, 5), (5, 6), (6, 7), (7, 8), (2, 4)]
A = [[2 if i == j else 0 for j in range(8)] for i in range(8)]
for i, j in EDG: A[i - 1][j - 1] = A[j - 1][i - 1] = -1
def positive_roots():
    roots = {tuple(1 if k == i else 0 for k in range(8)) for i in range(8)}; layer = set(roots)
    while layer:
        new = set()
        for b in layer:
            for i in range(8):
                pair = sum(b[j] * A[j][i] for j in range(8)); q = 0; c = list(b)
                while True:
                    c[i] -= 1
                    if tuple(c) in roots: q += 1
                    else: break
                if q - pair > 0:
                    nb = list(b); nb[i] += 1; nb = tuple(nb)
                    if nb not in roots: new.add(nb)
        roots |= new; layer = new
    return sorted(roots)
POS = positive_roots(); MARKS = [2, 3, 4, 6, 5, 4, 3, 2]
check("E8.240_roots", len(POS) == 120, len(POS))
check("E8.highest_root_marks", max(POS, key=sum) == tuple(MARKS), max(POS, key=sum))
check("E8.prompt_marks_multiset", sorted([1] + MARKS) == sorted([1, 2, 3, 4, 5, 6, 4, 2, 3]))
def kac(m):
    out = []
    def rec(i, rem, s):
        if i == 8: out.append([rem] + s); return
        for k in range(rem // MARKS[i] + 1): rec(i + 1, rem - k * MARKS[i], s + [k])
    rec(0, m, []); return out
def grades(s, m):
    gs = [sum(s[i + 1] * r[i] for i in range(8)) for r in POS]; return [x % m for x in gs] + [(-x) % m for x in gs]
raw = {m: kac(m) for m in range(2, 17)}; per = cert("e8-kac-scan")["per_order"]
check("E8.raw_per_order", [len(raw[m]) for m in range(2, 17)] == [3, 5, 10, 15, 27, 39, 63, 90, 135, 187, 270, 364, 505, 670, 902] == [r["kac_coordinates"] for r in per])
check("E8.raw_total_3285", sum(len(v) for v in raw.values()) == 3285 == cert("e8-kac-scan")["raw"])
prim = {m: [s for s in raw[m] if math.gcd(*s) == 1] for m in raw}
check("E8.primitive_3080", sum(len(v) for v in prim.values()) == 3080 == cert("e8-kac-scan")["primitive"] and [len(prim[m]) for m in range(2, 17)] == [r["primitive"] for r in per])
empty = {m: sum(1 for s in prim[m] if 1 not in grades(s, m)) for m in prim}
check("E8.g1_empty_per_order", [empty[m] for m in range(2, 17)] == [r["g1_empty"] for r in per], [empty[m] for m in range(2, 17)])
check("E8.g1_empty_163", sum(empty.values()) == 163 == cert("e8-kac-scan")["g1_empty"], sum(empty.values()))
def dims(s):
    m = s[0] + sum(MARKS[i] * s[i + 1] for i in range(8)); g = grades(s, m); return 8 + g.count(0), g.count(1)
for s, name, want in (([0, 1, 0, 0, 0, 0, 0, 0, 0], "D8", (120, 128)), ([0, 0, 0, 0, 0, 0, 0, 0, 1], "A1+E7", (136, 112)), ([1, 0, 0, 0, 0, 0, 0, 0, 1], "E7+u1", (134, 57)), ([0, 0, 0, 0, 0, 1, 0, 0, 0], "A4+A4", (48, 50))):
    check(f"E8.dims[{name}]", dims(s) == want, dims(s))
check("E8.dim_sum_248", all(8 + len(grades(s, m)) == 248 for m in (2, 5, 16) for s in prim[m][:5]))
ec = cert("e8-graded-constituents"); check("E8.A4+A4_record", (ec["dim_g0"], ec["dim_g1"]) == (48, 50) and ec["sum_constituent_dims"] == 50)
check("E8.no_native_induced", cert("e8-kac-scan")["native_induced"] == 0 and cert("e8-kac-scan")["label"] == "SCAN" and not cert("e8-kac-scan")["cap_hit"])
check("E8.cap_hit_iff_incomplete", op("e8-kac-scan", "[2, 16, 100]")["result"]["status"].startswith("SEARCH_INCOMPLETE"))
check("E8.multiplicity_not_family", cert("e8-kac-scan")["multiplicity_read_as_family_number"] is False)
an = cert("e8-graded-anomaly"); check("E8.A4+A4_anomalous", an["factor_cubic_zero"] is False and st("e8-graded-anomaly").startswith("ANOMALOUS_SCAN"))

# ---------------------------------------------------------------- KA1, fermionic realisation (Cl(3,1) lemma rebuilt here), spin lifts (P15)
ka = cert("fold-kk-action-criterion")
check("KA1.2_of_6_source_quoted", len(ka["criteria"]) == 6 and sum(c["status"] == "SOURCE_QUOTED" for c in ka["criteria"]) == 2 == ka["met"])
check("KA1.adoption_not_yet", ka["adoption"] == "NOT YET" and ka["adoption_changed"] is False and st("fold-kk-action-criterion").startswith("CRITERION_PARTIAL"))
def mm(X, Y): return [[sum(X[i][k] * Y[k][j] for k in range(len(Y))) for j in range(len(Y[0]))] for i in range(len(X))]
def kron(X, Y): return [[X[i // len(Y)][j // len(Y)] * Y[i % len(Y)][j % len(Y)] for j in range(len(X) * len(Y))] for i in range(len(X) * len(Y))]
I2 = [[1, 0], [0, 1]]; s1 = [[0, 1], [1, 0]]; s3 = [[1, 0], [0, -1]]; e = [[0, 1], [-1, 0]]   # real Majorana-type basis of Cl(3,1)
G = [kron(s1, I2), kron(s3, I2), kron(e, e), kron(e, s1)]; eta = [1, 1, 1, -1]
anti = all(all(mm(G[a], G[b])[i][j] + mm(G[b], G[a])[i][j] == (2 * eta[a] if a == b and i == j else 0) for i in range(4) for j in range(4)) for a in range(4) for b in range(4))
w = mm(mm(G[0], G[1]), mm(G[2], G[3])); w2 = mm(w, w)
check("FR.Cl(3,1)_real_4x4", anti, "{g_a, g_b} = 2 eta_ab")
check("FR.volume_square_-1", all(w2[i][j] == (-1 if i == j else 0) for i in range(4) for j in range(4)))
fr_ = cert("p7-fermionic-realization")
check("FR.five_components", [c["component"] for c in fr_["components"]] == ["gauge_representation", "fermionic_state_carrier", "lorentz_compatibility", "chirality", "real_structure_grading_dirac"])
check("FR.lemma_matches", fr_["product_lemma"]["clifford_relations"] is True and fr_["product_lemma"]["volume_element_square"] == "-1")
check("FR.not_derived", st("p7-fermionic-realization").startswith("FERMIONIC_REALIZATION_NOT_DERIVED") and not fr_["gauge_rep_certifies_fermions"] and not fr_["dimension_match_certifies_carrier"])
for q, res in ((1, cert("fold-fibre-spin-lift")), (3, op("fold-fibre-spin-lift", "[3]")["result"]["certificate"]), (6, op("fold-fibre-spin-lift", "[6]")["result"]["certificate"])):
    check(f"SP.spin_structures_2^{q}", res["record"]["spin_structures"] == 2 ** q)
check("SP.burst_index_T6_0_T1_undefined", st("fold-burst-index").startswith("BURST_INDEX[T^6: 0") and "UNDEFINED" in op("fold-burst-index", "[1]")["result"]["status"])

# ---------------------------------------------------------------- SST-100 (P16)
S = E["sst"]
check("SST.STRICT_0/10", S["STRICT"]["closed"] == 0 and S["STRICT"]["status"].startswith("SST100_STRICT[0/10"))
check("SST.SPLIT_ALL_1/10_capacity", S["SPLIT_ALL"]["closed"] == 1 and [a["op"] for a in S["SPLIT_ALL"]["arrows"] if a["closed"]] == ["cascade-capacity-ratio"])
check("SST.FIXTURE_0/10_no_verdict", S["FIXTURE"]["closed"] == 0 and S["FIXTURE"]["terminal"].startswith("FIXTURE_ONLY"))
check("SST.gate_true_fixture_gate_false", E["gate"] is True and E["fixture_gate"] is False)
check("SST.inputs_hash_ok", all(S[k]["inputs_hash_ok"] and S[k]["valid"] for k in S))
check("SST.strict_no_fixture_input", not any(a["fixture_input"] for a in S["STRICT"]["arrows"]))
check("SST.pointer", E["pointer"] == {"next_task": "T8231", "next_ad": "AD-224", "ad97": "NOT YET", "ad85": "pending"})
check("AD205.hash", E["repairs"]["AD205_avalanche_sha256"] == "b9518643686e3e941bca2d0ccce87d59f87ef455b278a0d54983ae42f9aa652d")

npass = sum(c["pass"] for c in CHECKS)
out = {"session": 100, "checker": "tools/session100/check_independent100.py", "imports": "stdlib only (fractions, itertools, hashlib, math, re, json)", "checks": len(CHECKS), "pass": npass,
       "fail": [c["check"] for c in CHECKS if not c["pass"]], "rows": CHECKS}
(EV / "CHECK_INDEPENDENT100.json").write_text(json.dumps(out, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
print(f"check_independent100: {npass}/{len(CHECKS)} pass")
for c in CHECKS:
    if not c["pass"]: print("FAIL", c["check"], c["detail"])
sys.exit(0 if npass == len(CHECKS) else 1)
