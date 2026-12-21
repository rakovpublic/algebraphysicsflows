#!/usr/bin/env python3
"""Session 99 independent checker (T8051). Pure Python (fractions, itertools, hashlib); no session imports and no Java-generated expectations: every expected value
below is recomputed here from definitions, from the preregistered closed forms in preregistration/PREDICTIONS_S99.json (committed at S99-PREREG, before the FLOW
commit), or is a classical literature fact named in the check. It reads docs/audit/evidence/session99/evidence99.json and writes CHECK_INDEPENDENT99.json.
Usage: python3 tools/session99/check_independent99.py"""
import hashlib, itertools, json, math, re, sys
from fractions import Fraction as F
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session99"
E = json.loads((EV / "evidence99.json").read_text(encoding="utf-8")); P = E["pipeline"]
CHECKS = []
def check(name, ok, detail=""):
    CHECKS.append({"check": name, "pass": bool(ok), "detail": str(detail)[:300]}); return ok
def fr(x): return F(str(x))
def op(name, inp=None):
    for o in E["ops"]:
        if o["op"] == name and (inp is None or o["input"] == inp): return o
    raise KeyError(name + " " + str(inp))
def alg(prefix):
    return next(a for a in E["algebra"] if a["chain"].startswith(prefix))

# ---------------------------------------------------------------- R1 hashes: SHA-256 of the canonical result JSON, upstream links, selector upstream hashes
for k, e in P.items():
    check(f"R1.hash[{k}]", hashlib.sha256(e["result_raw"].encode("utf-8")).hexdigest() == e["result_hash"], e["result_hash"][:16])
    check(f"R1.raw_parses[{k}]", json.loads(e["result_raw"]) == e["result"], k)
links = 0
for k, e in P.items():
    for u in filter(None, e["upstream"].split(",")):
        name, h = u.split("=", 1)
        if name in P: links += 1; check(f"R1.upstream[{k}<-{name}]", P[name]["result_hash"] == h, h[:16])
check("R1.upstream_links_present", links >= 15, links)
sel = P["a3-native-fold-q-selector"]["result"]["certificate"]
want = [P[x]["result_hash"] for x in ("fold-event-theorem", "fold-cascade-dynamics", "q-global-descent")]
check("R1.selector_upstream_hashes", sel["upstream_hashes"] == want, sel["upstream_hashes"])

# ---------------------------------------------------------------- R2 Kasner / box geometry (I1 = W1(4) on extents (1,2,3,5))
def kasner(p): return sum(p) == 1 and sum(x * x for x in p) == 1
def e_sym(a, k): return sum(F(1) * math.prod(c) for c in itertools.combinations(a, k))
def box_area(a): return 2 * e_sym(a, len(a) - 1)
w1 = [F(-1, 2), F(1, 2), F(1, 2), F(1, 2)]
check("R2.W1(4)_kasner", kasner(w1))
check("R2.box_area_I1", box_area([1, 2, 3, 5]) == 122, box_area([1, 2, 3, 5]))
chi_plus = F(122) / box_area([2, 3, 5])                              # content conserved, shortest axis (a_1 = 1) folded to the circle
rt = alg("kasner-scalar-system(I1) > retrigger")["result"]
check("R2.retrigger_chi_plus=122/A(2,3,5)", fr(P["fold-retrigger"]["result"]["certificate"]["chi_plus"]) == chi_plus == F(61, 31), chi_plus)
check("R2.retrigger_immediate", chi_plus >= 1 and rt["status"].startswith("RETRIGGER_IMMEDIATE"), rt["status"][:60])
casc = P["fold-cascade-dynamics"]["result"]["certificate"]
check("R2.cascade_chi_sequence", [fr(x) for x in casc["chi"]] == [F(1), chi_plus], casc["chi"])
fl = alg("kasner-scalar-system(I1) > flow")["result"]["status"]
exps = [F(x) for x in re.findall(r"a_\d ~ tau\^(-?\d+)", fl)]
check("R2.flow_exponents_2p", exps == [2 * x for x in w1], exps)   # a_i ~ t^{p_i}, t = tau^2

# ---------------------------------------------------------------- R3 DeWitt metric I - 11^T: inertia (n-1, 1, 0) (P-DEWITT)
def inertia(M):
    M = [list(map(F, r)) for r in M]; n = len(M); pos = neg = 0; idx = list(range(n))
    while idx:   # symmetric Gaussian elimination (Sylvester)
        i = next((i for i in idx if M[i][i] != 0), None)
        if i is None:
            pair = next(((i, j) for i in idx for j in idx if i != j and M[i][j] != 0), None)
            if pair is None: break
            i, j = pair
            for k in range(n): M[i][k] += M[j][k]
            for k in range(n): M[k][i] += M[k][j]
            continue
        d = M[i][i]; pos += d > 0; neg += d < 0; idx.remove(i)
        for a in idx:
            f = M[a][i] / d
            for b in range(n): M[a][b] -= f * M[i][b]
        for a in idx: M[a][i] = M[i][a] = F(0)
    return pos, neg, len(M) - pos - neg
for n in (4, 10):
    G = [[(1 if i == j else 0) - 1 for j in range(n)] for i in range(n)]
    s = inertia(G); o = op("fold-kinetic-metric", f"[{n}, 0]")["result"]["status"]
    check(f"R3.dewitt_signature[n={n}]", s == (n - 1, 1, 0) and f"signature ({n - 1},1,0)" in o, (s, o[:40]))
km = alg("kasner-scalar-system(I1) > kinetic-metric")["result"]["status"]
check("R3.algebra_kinetic_metric_n4", "(3,1,0)" in km, km[:50])

# ---------------------------------------------------------------- R4 BKL bounce (P-BKL), billiard witness (P-BILLIARD), KK landing (P-LANDING)
p = [F(-1, 3), F(2, 3), F(2, 3)]; d = 1 + 2 * p[0]
pp = [-p[0] / d, (p[1] + 2 * p[0]) / d, (p[2] + 2 * p[0]) / d]
b = op("fold-gr-comparator", "[1, -1/3, 2/3, 2/3]")["result"]
check("R4.bkl_formula", kasner(pp) and [fr(x) for x in b["certificate"]["p_prime"]] == pp if "p_prime" in b["certificate"] else kasner(pp) and "p' = [1, 0, 0]" in b["status"], pp)
check("R4.bkl_u_map", sorted(pp) == [0, 0, 1])                       # u = 1 -> u - 1 = 0: Kasner (0, 0, 1)
wit = [F(-5421, 14545)] * 2 + [F(-4776, 14545)] + [F(4309, 14545)] * 7
walls = [1 + wit[a] - wit[b_] - wit[c] for a in range(10) for b_ in range(10) for c in range(10) if len({a, b_, c}) == 3 and b_ < c]
bi = op("fold-gr-comparator", "[2, 10, -5421/14545, -5421/14545, -4776/14545, 4309/14545, 4309/14545, 4309/14545, 4309/14545, 4309/14545, 4309/14545, 4309/14545]")["result"]
check("R4.billiard_witness_kasner", kasner(wit))
check("R4.billiard_min_wall", min(walls) == F(506, 14545) and fr(bi["certificate"]["min_wall"]) == F(506, 14545) and len(walls) == bi["certificate"]["walls_checked"], (min(walls), len(walls)))
check("R4.billiard_firewall", bi["certificate"]["explains_N_le_11"] is False and bi["certificate"]["closes_native_arrow"] is False)
kl = op("fold-gr-comparator", "[4, 5, -1/2, 1/2, 1/2, 1/2, 0]")
check("R4.kk_landing_equivalence", "equivalence_holds=true" in kl["result"]["status"] and all(x > -w1[0] / (5 - 3) for x in w1[1:]), kl["result"]["status"][:80])

# ---------------------------------------------------------------- R5 cascade D = 5..11: N_events = q_eff = D - 4, endpoint d = 4
for D in range(5, 12):
    c = op("fold-cascade-dynamics", f"D={D}")["result"]["certificate"]
    check(f"R5.cascade[D={D}]", int(c["N_events"]) == int(c["q_eff"]) == D - 4 and c["stop_reason"] == "ENDPOINT[d = 4]", (c["N_events"], c["q_eff"], c["stop_reason"]))

# ---------------------------------------------------------------- R6 E8 root system: brute-force counts, grading dimension, literature non-conjugate pairs
roots = []
for i, j in itertools.combinations(range(8), 2):
    for si in (1, -1):
        for sj in (1, -1):
            v = [0] * 8; v[i] = 2 * si; v[j] = 2 * sj; roots.append(tuple(v))   # doubled coordinates
for signs in itertools.product((1, -1), repeat=8):
    if signs.count(-1) % 2 == 0: roots.append(signs)
ip = lambda a, b: sum(x * y for x, y in zip(a, b)) // 4                    # inner product in units where (r, r) = 2
check("R6.e8_root_count", len(roots) == 240 and all(ip(r, r) == 2 for r in roots))
pos = [r for r in roots if r > tuple(-x for x in r)]
a1 = len(pos); two_a1 = sum(1 for a, b_ in itertools.combinations(pos, 2) if ip(a, b_) == 0)
a2 = sum(1 for a, b_ in itertools.combinations(roots, 2) if ip(a, b_) == -1) // 6
ic = P["e8-subsystem-parametrisation"]["result"]["certificate"]["independent_counts"]
check("R6.counts_A1_2A1_A2", (a1, two_a1, a2) == (120, 3780, 1120) and (ic["A1"], ic["2A1"], ic["A2"]) == (a1, two_a1, a2), (a1, two_a1, a2))
ec = P["e8-subsystem-parametrisation"]["result"]["certificate"]
check("R6.classes_minus_types_equals_pairs", int(ec["classes"]) - int(ec["types"]) == len(ec["same_type_non_conjugate"]), (ec["classes"], ec["types"]))
check("R6.non_conjugate_pairs_literature", sorted(x.split(" ")[0] for x in ec["same_type_non_conjugate"]) == sorted(["A7", "A5+A1", "2A3", "A3+2A1", "4A1"]), ec["same_type_non_conjugate"])  # Dynkin 1952 / Oshima 2006
check("R6.rows_equal_classes", len(ec["rows"]) == int(ec["classes"]) and ec["stop"].startswith("EXHAUSTED"))
gc = P["e8-graded-chirality"]["result"]["certificate"]
g0 = 8 + 2 * 20                                                          # 2A4: rank 8, 2 x 20 roots
check("R6.grading_dimension", g0 + sum(int(x["dimension"]) for x in gc["pieces"]) == 248 and len(gc["pieces"]) == 4 and gc["g0_type"] == "2A4", g0)
check("R6.dual_pairs", all(int(x["dual_piece"]) == (5 - int(x["grade"])) % 5 for x in gc["pieces"]))
check("R6.no_sm_insertion", ec["hard_coded_sm"] is False and P["e8-sm-chain"]["result"]["certificate"]["hypercharge_inserted"] is False)

# ---------------------------------------------------------------- R7 Q descent bookkeeping
qc = P["q-cocycle"]["result"]["certificate"]
check("R7.overlap_partition", int(qc["certified"]) + int(qc["failing"]) + int(qc["local_data_absent"]) == int(qc["overlap_pairs"]) == 277)
check("R7.local_absent_components", int(qc["components"]) - int(qc["components_with_Q"]) == 15 and "15 of 17" in P["q-global-descent"]["result"]["status"])
check("R7.no_global_descent", qc["global_descent"] is False and P["q-global-descent"]["result"]["status"].startswith("GLOBAL_Q_DESCENT_OBSTRUCTED"))

# ---------------------------------------------------------------- R8 SST-99 bookkeeping, gates, repairs, pointer
S = E["sst"]
check("R8.sst_counts", (S["STRICT"]["closed"], S["SPLIT_ALL"]["closed"], S["FIXTURE"]["closed"]) == (0, 1, 0))
check("R8.ten_arrows", all(len(S[m]["arrows"]) == 10 for m in S))
check("R8.strict_comparator_rejected", any(a["status"].startswith("COMPARATOR_REJECTED_IN_STRICT") for a in S["STRICT"]["arrows"]))
check("R8.split_closed_is_kk", [a["op"] for a in S["SPLIT_ALL"]["arrows"] if a["closed"]] == ["fold-kk-reduce"])
check("R8.inputs_hash", all(S[m]["inputs_hash_ok"] and S[m]["valid"] for m in S))
check("R8.gates", E["gate"] is True and E["fixture_gate"] is False)
check("R8.avalanche_hash_preserved", E["repairs"]["E28_avalanche_sha256"] == "b9518643686e3e941bca2d0ccce87d59f87ef455b278a0d54983ae42f9aa652d")
check("R8.E23_adm", "kasner-circle-adm" in E["repairs"]["E23_adm"]["status"])
check("R8.pointer", E["pointer"] == {"next_task": "T8061", "next_ad": "AD-212", "ad97": "NOT YET", "ad85": "pending"})
ti = op("fold-torus-gauge-index", "[6, 2]")["result"]["status"]; to = op("fold-torus-gauge-index", "[11, 7]")["result"]["status"]
check("R8.torus_index", "INDEX_ZERO" in ti and "q <= D - 4: true" in ti and "ODD_DIMENSIONAL_CHIRAL_INDEX_NOT_DEFINED" in to)

# ---------------------------------------------------------------- R9 H1 for n = 3..10 (P-H1) and G2 ties (P-G2)
def rank(M):
    M = [list(map(F, r)) for r in M]; r = 0
    for c in range(len(M[0]) if M else 0):
        piv = next((i for i in range(r, len(M)) if M[i][c] != 0), None)
        if piv is None: continue
        M[r], M[piv] = M[piv], M[r]
        for i in range(len(M)):
            if i != r and M[i][c] != 0: f = M[i][c] / M[r][c]; M[i] = [a - f * b for a, b in zip(M[i], M[r])]
        r += 1
    return r
for n in range(3, 11):
    w = [F(2 - n, n)] + [F(2, n)] * (n - 1)
    sphere = n - rank([[1] * n, w])                                      # neutral moves: 1^T c = p^T c = 0
    c = op("fold-gauge-reduced-spectrum", f"W1({n})")["result"]["certificate"]
    check(f"R9.H1[n={n}]", kasner(w) and int(c["sphere_moves"]) == sphere == n - 2 and int(c["time_translation"]) == 1 and int(c["rescalings"]) == n
          and int(c["physical_growing_forward"]) == 0 and int(c["physical_growing_backward"]) == 0, (sphere, c["sphere_moves"]))
for inp, m in (("[5, 0, 0, 0, 1]", 3), ("[7, 0, 0, 0, 0, 0, 1]", 5)):
    c = op("fold-tie-orbit", inp)["result"]["certificate"]
    check(f"R9.G2_ties[{inp}]", int(c["ties_checked"]) == m * (m - 1) // 2 == int(c["ties_isometric"]) and int(c["ties_failing"]) == 0 and c["selection_rule"] in (False, "False"), c["ties_checked"])

ok = all(c["pass"] for c in CHECKS)
(EV / "CHECK_INDEPENDENT99.json").write_text(json.dumps({"session": 99, "checker": "tools/session99/check_independent99.py", "checks": len(CHECKS), "passed": sum(c["pass"] for c in CHECKS), "all_pass": ok, "results": CHECKS}, indent=1) + "\n")
for c in CHECKS:
    if not c["pass"]: print("FAIL", c["check"], c["detail"])
print(f"check_independent99: {sum(c['pass'] for c in CHECKS)}/{len(CHECKS)} pass")
sys.exit(0 if ok else 1)
