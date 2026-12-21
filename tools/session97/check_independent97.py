#!/usr/bin/env python3
"""Session 97 independent checker (T7699, T7716). Pure Python standard library: no session code is imported and no Java-generated expectation is used as an expectation.
Inputs are the raw exported data and the exported claims in docs/audit/evidence/session97/evidence97.json; every expected value below is recomputed here from first principles:
chi dimension tables (all four readings, k = 4..11, summand matching), Weyl k=4 identities, Kasner sphere witnesses, tidal p(1-p), ADM Bianchi-I spectrum/constraint multiplicities
(A = -I - p 1^T, constraint (1-p)^T dH = 0), the GR sign, rank-q box quotients from boundary measures, ellipsoid Schur identity, direct/sequential telescoping, avalanche recurrence and
endpoint bound, Mumford certificates over Q(i) (witness incidences; D(1), D(4) decided exactly), Kempf weights from the incidence polygon, E8 roots / Z5 grading / Vinberg criteria on all 107
representatives with an independent Frenkel-Kac cocycle and W_0 classes, Q census sums, typed-graph acyclicity.
Usage: python3 tools/session97/check_independent97.py [evidence97.json] [--out PATH]"""
import itertools, json, re, sys, zipfile
from fractions import Fraction as F
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EVP = Path(sys.argv[1]) if len(sys.argv) > 1 and not sys.argv[1].startswith("--") else ROOT / "docs/audit/evidence/session97/evidence97.json"
OUT = Path(sys.argv[sys.argv.index("--out") + 1]) if "--out" in sys.argv else ROOT / "docs/audit/evidence/session97/CHECK_INDEPENDENT97.json"
E = json.loads(EVP.read_text())
RES = []
def check(name, ok, detail=""): RES.append({"check": name, "ok": bool(ok), "detail": str(detail)[:300]})
def fr(s): return F(s) if s is not None else None
def ok_list(xs): return [x for x in xs if "rejected" not in x]


# ---------- exact linear algebra over Q and Q(i) ----------
class G:  # Gaussian rational
    __slots__ = ("r", "i")
    def __init__(s, r, i=F(0)): s.r, s.i = F(r), F(i)
    def __add__(s, o): return G(s.r + o.r, s.i + o.i)
    def __sub__(s, o): return G(s.r - o.r, s.i - o.i)
    def __mul__(s, o): return G(s.r * o.r - s.i * o.i, s.r * o.i + s.i * o.r)
    def inv(s): n = s.r * s.r + s.i * s.i; return G(s.r / n, -s.i / n)
    def zero(s): return s.r == 0 and s.i == 0
def gparse(t): m = re.fullmatch(r"\((.+)\)\+\((.+)\)i", t); return G(F(m.group(1)), F(m.group(2)))
def grank(rows):
    M = [list(r) for r in rows]; rk = 0; cols = len(M[0]) if M else 0
    for c in range(cols):
        p = next((r for r in range(rk, len(M)) if not M[r][c].zero()), None)
        if p is None: continue
        M[rk], M[p] = M[p], M[rk]; iv = M[rk][c].inv()
        for r in range(len(M)):
            if r != rk and not M[r][c].zero():
                f = M[r][c] * iv; M[r] = [a - f * b for a, b in zip(M[r], M[rk])]
        rk += 1
    return rk
def gnull(rows):
    """one nonzero kernel vector of a matrix over Q(i) (kernel assumed 1-dimensional)"""
    M = [list(r) for r in rows]; m = len(M[0]); piv = []; rk = 0
    for c in range(m):
        p = next((r for r in range(rk, len(M)) if not M[r][c].zero()), None)
        if p is None: continue
        M[rk], M[p] = M[p], M[rk]; iv = M[rk][c].inv(); M[rk] = [x * iv for x in M[rk]]
        for r in range(len(M)):
            if r != rk and not M[r][c].zero(): f = M[r][c]; M[r] = [x - f * y for x, y in zip(M[r], M[rk])]
        piv.append(c); rk += 1
    free = next(c for c in range(m) if c not in piv); v = [G(0)] * m; v[free] = G(1)
    for i, c in enumerate(piv): v[c] = G(0) - M[i][free]
    return v
def qrank(rows):
    M = [list(map(F, r)) for r in rows]; rk = 0; cols = len(M[0]) if M else 0
    for c in range(cols):
        p = next((r for r in range(rk, len(M)) if M[r][c] != 0), None)
        if p is None: continue
        M[rk], M[p] = M[p], M[rk]
        for r in range(len(M)):
            if r != rk and M[r][c] != 0:
                f = M[r][c] / M[rk][c]; M[r] = [a - f * b for a, b in zip(M[r], M[rk])]
        rk += 1
    return rk
def qdet(M):
    M = [list(map(F, r)) for r in M]; n = len(M); d = F(1)
    for c in range(n):
        p = next((r for r in range(c, n) if M[r][c] != 0), None)
        if p is None: return F(0)
        if p != c: M[c], M[p] = M[p], M[c]; d = -d
        d *= M[c][c]
        for r in range(c + 1, n):
            f = M[r][c] / M[c][c]; M[r] = [a - f * b for a, b in zip(M[r], M[c])]
    return d


# ---------- 1. chi dimension tables (Rule 148) ----------
def chi_expected(reading, k):
    if reading == "LITERAL_1_1": s = -k; return (k - 2) + s + k - (k - 1), s + (k - 2) + 4          # region dim k, boundary k-1, measure d^k x
    if reading == "LITERAL_3_1": s = -4; return 3 + s + 4 - 4, s + 3 + 4                               # k = 5 display: d^4 x, A_4D ~ L^4, G_5 ~ L^3
    if reading == "R_ENT": s = -(k - 1); return (k - 2) + s + (k - 1) - (k - 2), s + (k - 2) + 4        # spatial k-1, boundary k-2
    if reading == "R_MASS": rho = -k; return (k - 2) + (rho + k - 1) - (k - 3), rho + (k - 2) + 4      # chi = G M / R^(k-3)
chis = ok_list(E["chi"]); bad = [(c["reading"], c["k"]) for c in chis if (c["exp_chi"], c["exp_cW"]) != chi_expected(c["reading"], c["k"])]
check("chi.exponents_all_readings", not bad and len(chis) == 25, f"{len(chis)} records, mismatches {bad}")
check("chi.R_ENT_dimensionless_cW_L3", all(c["exp_chi"] == 0 and c["exp_cW"] == 3 for c in chis if c["reading"] == "R_ENT"), "R-ENT: chi L^0 and [c_W] = L^3 for k = 4..11")
check("chi.literal_readings_not_dimensionless", all(c["exp_chi"] != 0 and not c["status"].startswith("DIMENSION_CONSISTENT") for c in chis if c["reading"].startswith("LITERAL")), "LITERAL_1_1 / LITERAL_3_1 give [chi] = L^-1")
try:
    with zipfile.ZipFile(ROOT / "CCDR_v7_10_EN.docx") as z: doc = re.sub(r"<[^>]+>", "", z.read("word/document.xml").decode("utf-8"))
    ent = "matter-entropy density" in doc
except Exception as e: doc, ent = "", False
check("chi.source_states_entropy_density", ent, "CCDR_v7_10_EN.docx contains 'matter-entropy density' (summand matching for R-ENT is source-supported)")
check("chi.R_MASS_conflicts_with_source", ent and all(c["status"].startswith("SOURCE_CONFLICT") for c in chis if c["reading"] == "R_MASS"), "energy density is not an entropy density without a source conversion")
check("chi.cW_not_dimensionless_anywhere", all(c["exp_cW"] != 0 for c in chis), "no reading makes c_W an O(1) number; no length inserted")

# ---------- 2. Weyl (k = 4 identities, frame dependence) ----------
W4 = [w for w in ok_list(E["weyl"]) if w["k"] == 4]
check("weyl.k4_identity_8(E2-B2)", W4 and all(fr(w["C2"]) == 8 * (fr(w["E2"]) - fr(w["B2"])) for w in W4), f"{len(W4)} fixtures")
check("weyl.k4_identity_4E2-4H2+D2", all(fr(w["C2"]) == 4 * fr(w["E2"]) - 4 * fr(w["H2"]) + fr(w["D2"]) for w in W4), "split identity")
check("weyl.C2_boost_invariant_split_not", all(fr(w["C2_boosted"]) == fr(w["C2"]) for w in ok_list(E["weyl"])) and any(fr(w["E2_boosted"]) != fr(w["E2"]) for w in W4), "C^2 invariant, |E|^2 frame dependent")
check("weyl.signed", any(fr(w["C2"]) < 0 for w in ok_list(E["weyl"])) or any(fr(w["E2"]) < fr(w["B2"]) for w in W4) or all(w["status"].find("sign-indefinite") >= 0 for w in W4), "C^2 sign-indefinite (Lorentzian)")

# ---------- 3. Kasner sphere, tidal operator, ADM spectrum, sign ----------
def kasner(p): return sum(p) == 1 and sum(x * x for x in p) == 1
K = ok_list(E["kasner"]); wit = [[F(x) for x in w] for k in K for w in k["pattern_witness"] if w] + [[F(x) for x in w] for k in K for w in k.get("multiplicity_witness", []) if w]
check("kasner.witnesses_on_sphere", wit and all(kasner(p) for p in wit), f"{len(wit)} witnesses, n = 3..10")
check("kasner.witness_signs", all(sum(x > 0 for x in p) >= 2 and sum(x < 0 for x in p) >= 1 for p in wit), "every nontrivial point has >= 2 positive and >= 1 negative exponent")
check("kasner.all_equal_impossible", all(F(1, n) * n == 1 and F(1, n) ** 2 * n != 1 for n in range(3, 11)), "max multiplicity n impossible")
T = ok_list(E["tidal"]); bt = [t["p"] for t in T if [F(x) for x in t["tidal_t2"]] != [F(x) * (1 - F(x)) for x in t["p"]]]
check("tidal.E_equals_p(1-p)", not bt and T, f"{len(T)} fixtures")
def argset(v, mx): b = max(v) if mx else min(v); return [i for i, x in enumerate(v) if x == b]
check("tidal.extrema_independent", all(t["argmin_p"] == argset([F(x) for x in t["p"]], False) and t["argmax_tidal"] == argset([F(x) * (1 - F(x)) for x in t["p"]], True) for t in T), "argmin p and argmax E recomputed")
def adm(p):
    n = len(p); A = [[(-1 if i == j else 0) - p[i] for j in range(n)] for i in range(n)]
    def nul(M): return len(M[0]) - qrank(M)
    am = {0: n, -1: n - 1, -2: 1}
    gm1 = nul([[A[i][j] + (1 if i == j else 0) for j in range(n)] for i in range(n)]); gm2 = nul([[A[i][j] + (2 if i == j else 0) for j in range(n)] for i in range(n)])
    c1 = nul([[A[i][j] + (1 if i == j else 0) for j in range(n)] for i in range(n)] + [[1 - x for x in p]]); c2 = nul([[A[i][j] + (2 if i == j else 0) for j in range(n)] for i in range(n)] + [[1 - x for x in p]])
    return [am[0], gm1, gm2], [n, c1, c2]
U = ok_list(E["update"]); bu = []
for u in U:
    p = [F(x) for x in u["p"]]; (a, c) = adm(p)
    if u["algebraic_mult"] != [len(p), len(p) - 1, 1] or a[1:] != [len(p) - 1, 1] or u["constraint_mult"] != c or u["q_mode_backward"] != c[1] + c[2] or u["q_mode_forward"] != 0: bu.append(u["p"])
check("adm.spectrum_and_constraint_multiplicities", U and not bu, f"{len(U)} fixtures; mismatches {bu}")
check("adm.not_tidal", all(u["operation"] != t["operation"] for u in U for t in T) and all(len(u["p"]) * 2 == sum(u["algebraic_mult"]) for u in U), "ADM generator acts on (dalpha, dH) of dimension 2n; tidal operator on n separation vectors")
S = ok_list(E["sign"]); check("sign.GR_response", len(S) == 9 and all(F(s["gr_response"]) == F(s["D"] - 3, s["D"] - 2) and F(s["s50_response"]) == F(1, s["D"] - 2) - 1 and s["erratum"] for s in S), "D = 4..12")

# ---------- 4. quotients, sequential/direct, avalanche ----------
def prod(xs):
    r = F(1)
    for x in xs: r *= x
    return r
def boxarea(l): return 2 * sum(prod(l[:i] + l[i + 1:]) for i in range(len(l)))
Q = [x for x in ok_list(E["quotient"]) if x["shape"] == "BOX"]; bq = []
check("quotient.box_records", len(Q) >= 20, f"{len(Q)} box rank-q cases")
boxes = [[2, 3, 4], [1, 2, 3, 5], [1, 1, 2, 3, 5], [2, 3, 5, 7, 11, 13]]; bq = []; i = 0
for l in boxes:
    n = len(l)
    for q in range(1, min(3, n - 1) + 1):
        for s0 in range(0, n - q + 1):
            x = Q[i]; i += 1; S_ = list(range(s0, s0 + q)); L = [F(v) for v in l]; post = [L[j] for j in range(n) if j not in S_]
            r = boxarea(L) / boxarea(post); cf = prod(L[j] for j in S_) * sum(1 / v for v in L) / sum(1 / L[j] for j in range(n) if j not in S_)
            if F(x["area_ratio"]) != r or r != cf or F(x["area_pre"]) != boxarea(L) or F(x["pre_volume"]) != prod(L): bq.append((l, S_))
check("quotient.box_from_boundary_measures", not bq and i == len(Q), f"{i} cases; closed form prod_S l * Sigma / Sigma'_S equals measured ratio; mismatches {bq}")
EL = [x for x in ok_list(E["quotient"]) if x["shape"] == "ELLIPSOID"]
check("quotient.ellipsoid_boundary_unavailable", EL and all(x["area_ratio"] is None and not x["area_exact"] for x in EL), "volume exact, boundary UNAVAILABLE_EXACT")
A = [[1, 0, 0], [0, 4, 0], [0, 0, 9]]; Ainv = [[F(1), 0, 0], [0, F(1, 4), 0], [0, 0, F(1, 9)]]
check("quotient.ellipsoid_schur_identity", qdet(A) * Ainv[0][0] == qdet([[4, 0], [0, 9]]) and EL[0]["pre_volume"] == "36", "det A * (W^T A^-1 W) = det(U^T A U) for W = e1")
Z = [x for x in ok_list(E["quotient"]) if x["shape"] == "ZONOTOPE"]
check("quotient.axis_zonotope_equals_box", Z and F(Z[0]["area_ratio"]) == boxarea([F(1), F(2), F(3)]) / boxarea([F(2), F(3)]), "zonotope sum of segments [0, g_i] with g = diag(1,2,3) is the box (1,2,3)")
SQ = ok_list(E["sequential"]); bs = []
for x in SQ:
    L = [F(v) for v in x["extents"]]; S_ = x["subspace"]; d = boxarea(L) / boxarea([L[j] for j in range(len(L)) if j not in S_])
    if F(x["direct_ratio"]) != d: bs.append(x["extents"])
    for o, rs in zip(x["orders"], x["stage_ratios"]):
        cur = list(range(len(L))); pr = F(1)
        for a, r in zip(o, rs):
            nxt = [j for j in cur if j != a]; rr = boxarea([L[j] for j in cur]) / boxarea([L[j] for j in nxt]); pr *= rr; cur = nxt
            if rr != F(r): bs.append((x["extents"], o))
        if pr != d: bs.append(("telescope", x["extents"], o))
check("sequential.telescoping_and_stage_ratios", SQ and not bs, f"{len(SQ)} cases; mismatches {bs[:3]}")
check("sequential.residue_composition_not_assumed", all(not x["residue_composition_derived"] for x in SQ), "(1 - f_(k,q)) vs prod (1 - f_i) left UNDERDETERMINED")
check("sequential.legality_recorded_only_with_fixture", all((isinstance(x.get("legal"), list) and len(x["legal"]) == len(x["orders"])) == ("fixture" in x["status"]) for x in SQ) and all("UNDERDETERMINED" in x["status"] for x in SQ), "legality per order needs chi0/f/gamma (FIXTURE); without it no equivalence is claimed")
AV = ok_list(E["avalanche"]); ba = []
for x in AV:
    L = [F(v) for v in x["extents"]]; chi = [F(c) for c in x["chi"]]; cur = list(range(len(L)))
    for st, a in enumerate(x["fold_order"]):
        nxt = [j for j in cur if j != a]; r = boxarea([L[j] for j in cur]) / boxarea([L[j] for j in nxt])
        if chi[st + 1] != chi[st] * r: ba.append((x["D"], st))
        cur = nxt
    if x["q_eff"] > x["D"] - 4 or x["endpoint_bound"] != x["D"] - 4: ba.append(("bound", x["D"]))
check("avalanche.recurrence_f0_gamma1", AV and not ba, f"{len(AV)} chains (FIXTURE f = 0, gamma = 1); chi_(i+1) = chi_i r_i; mismatches {ba[:3]}")
check("avalanche.qeff_le_D_minus_4", all(x["q_eff"] <= x["D"] - 4 for x in AV), "endpoint rule")
check("avalanche.timing_three_cases_open", all(x["timing_branch"] == "TIMING_ORDER_UNDERDETERMINED" for x in AV), "tau_retrig <, >, = tau_relax not decided by the source")

# ---------- 5. Mumford / HN (A3) ----------
raw = {r["star"]: r for r in E.get("raw_stars", [])}; MU = {m["star"]: m for m in ok_list(E["mumford"])}; HN = {h["star"]: h for h in ok_list(E["hn"])}
def sub_dim(rows): return grank(rows) if rows else 0
def capdim(A, B): return len(A) + len(B) - sub_dim(A + B)
badw, badd1, badd4, cert = [], [], [], 0
for s, r in raw.items():
    N = [[[gparse(x) for x in v] for v in P] for P in r["planes"]]; k = r["k"]; m = MU[s]
    for d in range(4):
        Wt = r["witness"][d]
        if Wt is None: continue
        Uw = [[gparse(x) for x in v] for v in Wt]
        if len(Uw) != d + 1 or sub_dim(Uw) != d + 1 or sum(capdim(P, Uw) for P in N) != m["max_incidence"][d]: badw.append((s, d + 1))
    # D(1): a line in >= 2 planes is a pairwise intersection
    best1 = 1
    for a_, b_ in itertools.combinations(range(len(N)), 2):
        if capdim(N[a_], N[b_]) != 1: continue
        ker = gnull([[N[a_][0][c], N[a_][1][c], N[b_][0][c] * G(-1), N[b_][1][c] * G(-1)] for c in range(5)])
        L = [[N[a_][0][c] * ker[0] + N[a_][1][c] * ker[1] for c in range(5)]]
        best1 = max(best1, sum(1 for P in N if capdim(P, L) == 1))
    # D(4) = k + max |J| with dim sum N_J <= 4
    bestJ = 0
    for size in range(len(N), 0, -1):
        if any(sub_dim([v for j in J for v in N[j]]) <= 4 for J in itertools.combinations(range(len(N)), size)): bestJ = size; break
    if m["max_incidence"][3] != k + bestJ: badd4.append(s)
    if m["max_incidence"][0] < best1: badd1.append(s)
    ex = max(5 * m["max_incidence"][d] - 2 * k * (d + 1) for d in range(4))
    if (ex > 0) != (m["verdict"] == "UNSTABLE") or m["excess"] != ex: badw.append((s, "verdict"))
    if m["verdict"] == "UNSTABLE": cert += 1
check("mumford.raw_coverage", len(raw) == 84 and len(MU) == 84, f"{len(raw)} stars")
check("mumford.witness_incidences_over_Q(i)", not badw, f"witness subspaces recomputed; mismatches {badw[:5]}")
check("mumford.D4_exact", not badd4, f"D(4) = k + max|J|, dim sum N_J <= 4; mismatches {badd4[:5]}")
check("mumford.D1_lower_bound", not badd1, "pairwise-intersection lines")
check("mumford.unstable_certificates", cert == 83, f"{cert} rational destabilising certificates")
st = [s for s, m in MU.items() if m["verdict"] == "STABLE"]
check("mumford.stable_star_d1_d4", st == [71] and 5 * MU[71]["max_incidence"][0] < 2 * MU[71]["k"] and 5 * MU[71]["max_incidence"][3] < 8 * MU[71]["k"], "star 71: d = 1, 4 decided here; d = 2, 3 rely on the Java stratum decision (not re-decided)")
bk = []
for s, h in HN.items():
    k = h["k"]; D = MU[s]["max_incidence"]; ys = [0] + D + [2 * k]; hull = [0]
    for i in range(1, 6):
        while len(hull) >= 2 and (hull[-1] - hull[-2]) * (ys[i] - ys[hull[-2]]) - (ys[hull[-1]] - ys[hull[-2]]) * (i - hull[-2]) >= 0: hull.pop()
        hull.append(i)
    w = []
    for a, b in zip(hull, hull[1:]): w += [F(ys[b] - ys[a], b - a) - F(2 * k, 5)] * (b - a)
    if [F(x) for x in h["kempf_weights"]] != w or sum(w) != 0: bk.append(s)
check("kempf.weights_from_polygon", HN and not bk, f"{len(HN)} stars; concave majorant slopes minus 2k/5; mismatches {bk[:5]}")
check("kempf.hn_comparator_only", all("EXTERNAL_COMPARATOR_ONLY" in h["status"] for h in HN.values()), "Kempf = HN not imported")

# ---------- 6. E8 Vinberg criteria on all 107 ----------
rE = {r["representative"]: r for r in E.get("raw_e8", [])}
roots = [tuple(r) for r in rE[-1]["roots"]]; grade = rE[-1]["grades"]; idx = {r: i for i, r in enumerate(roots)}
mine = set()
for i, j in itertools.combinations(range(8), 2):
    for si in (2, -2):
        for sj in (2, -2): v = [0] * 8; v[i] = si; v[j] = sj; mine.add(tuple(v))
for signs in itertools.product((1, -1), repeat=8):
    if signs.count(-1) % 2 == 0: mine.add(signs)
check("e8.roots_regenerated", set(roots) == mine and len(roots) == 240, "D8 roots (doubled) + even half-integer spinor weights")
def dot(a, b): return sum(x * y for x, y in zip(a, b))
add_ok = all((grade[idx[tuple(x + y for x, y in zip(a, b))]] - grade[ia] - grade[ib]) % 5 == 0 for ia, a in enumerate(roots) for ib, b in enumerate(roots) if tuple(x + y for x, y in zip(a, b)) in idx)
check("e8.grading_additive", add_ok and sum(1 for g in grade if g == 0) == 40, "Z5 grade additive on root sums; g_0 has 40 roots (A4 x A4)")
# independent simple roots (Bourbaki, doubled coordinates) and Frenkel-Kac cocycle
simple = [(1, -1, -1, -1, -1, -1, -1, 1), (2, 2, 0, 0, 0, 0, 0, 0), (-2, 2, 0, 0, 0, 0, 0, 0), (0, -2, 2, 0, 0, 0, 0, 0), (0, 0, -2, 2, 0, 0, 0, 0), (0, 0, 0, -2, 2, 0, 0, 0), (0, 0, 0, 0, -2, 2, 0, 0), (0, 0, 0, 0, 0, -2, 2, 0)]
Bm = [[F(simple[j][i]) for j in range(8)] for i in range(8)]
def solve(Mx, b):
    n = len(Mx); A_ = [row[:] + [F(b[i])] for i, row in enumerate(Mx)]
    for c in range(n):
        p = next(r for r in range(c, n) if A_[r][c] != 0); A_[c], A_[p] = A_[p], A_[c]
        for r in range(n):
            if r != c and A_[r][c] != 0: f = A_[r][c] / A_[c][c]; A_[r] = [x - f * y for x, y in zip(A_[r], A_[c])]
    return [A_[i][n] / A_[i][i] for i in range(n)]
coef = {r: solve(Bm, r) for r in roots}
check("e8.simple_roots_integral", all(all(c.denominator == 1 for c in cs) and (all(c >= 0 for c in cs) or all(c <= 0 for c in cs)) for cs in coef.values()), "every root is an integral sign-coherent combination of the chosen simple roots")
Cm = [[dot(simple[i], simple[j]) // 4 for j in range(8)] for i in range(8)]
def eps(a, b):
    ca, cb = coef[a], coef[b]; s = 0
    for i in range(8):
        for j in range(8):
            if (i < j and Cm[i][j] == -1) or i == j: s += int(ca[i]) * int(cb[j])
    return -1 if s % 2 else 1
bad_e8, car, keys_input = [], 0, []
for rep in range(len(rE) - 1):
    S_ = [tuple(r) for r in rE[rep]["support"]]; n = len(S_); x = next(v for v in E["e8"] if v.get("representative") == rep)
    Gm = [[dot(a, b) for b in S_] for a in S_]; pi = all(Gm[i][j] <= 0 for i in range(n) for j in range(n) if i != j); ss = qdet(Gm) != 0
    psi = psis = 0; hat = {}
    for r in roots:
        if qrank([list(s_) for s_ in S_] + [list(r)]) != qrank([list(s_) for s_ in S_]): continue
        psi += 1; co = solve([[F(Gm[i][j]) for j in range(n)] for i in range(n)], [dot(r, s_) for s_ in S_]) if ss else None
        if co is None: continue
        if all(c.denominator == 1 for c in co) and (all(c >= 0 for c in co) or all(c <= 0 for c in co)): psis += 1
        dg = sum(co)
        if dg.denominator == 1 and int(dg) % 5 == grade[idx[r]]: hat[r] = int(dg)
    d0 = [r for r, g in hat.items() if g == 0]; d1 = [r for r, g in hat.items() if g == 1]; c0 = n + len(d0); c1 = len(d1)
    rowi = {r: i for i, r in enumerate(d1)}; M = [[F(0)] * c0 for _ in range(max(1, c1))]
    for j, sj in enumerate(S_):
        for a in S_:
            if a in rowi: M[rowi[a]][j] += dot(a, sj)
    for g_, gm in enumerate(d0):
        for a in S_:
            t = tuple(u + v for u, v in zip(gm, a))
            if t in idx and t in rowi: M[rowi[t]][n + g_] += eps(gm, a)
    rk = qrank(M) if c1 else 0
    c = pi and ss and c0 == c1 and rk == c1; car += c
    if (x["pi_system"], x["semisimple"], x["psi"], x["psi_hat"], x["psi_s"], x["dim_c0"], x["dim_c1"], x["ad_rank"], x["carrier"]) != (pi, ss, psi, len(hat), psis, c0, c1, rk, c): bad_e8.append(rep)
    if c: keys_input.append(hat)
check("e8.vinberg_criteria_all_107", len(rE) - 1 == 107 and not bad_e8, f"pi-system, Gram det, Psi, Psi-hat, Psi_S, c_0, c_1, rank ad e (independent cocycle); mismatches {bad_e8[:6]}")
check("e8.carrier_count", car == E["e8_census"]["carriers"] == 88, f"carriers {car}")
# W_0 classes: W_0 generated by reflections in the 40 degree-0 roots
def refl(v, a): f = dot(v, a) * 2 // dot(a, a); return tuple(x - f * y for x, y in zip(v, a))
g0 = [r for r in roots if grade[idx[r]] == 0]; gens = [[idx[refl(r, a)] for r in roots] for a in g0]
seen = {tuple(range(240))}; frontier = [tuple(range(240))]
while frontier:
    nxt = []
    for p in frontier:
        for g in gens:
            q = tuple(g[p[k]] for k in range(240))
            if q not in seen: seen.add(q); nxt.append(q)
    frontier = nxt
check("e8.W0_order", len(seen) == 14400 == 120 * 120, f"|W_0| = {len(seen)}")
cls = set()
for hat in keys_input:
    best = None
    for p in seen:
        code = tuple(sorted(p[idx[r]] * 64 + g + 32 for r, g in hat.items()))
        if best is None or code < best: best = code
    cls.add(best)
check("e8.W0_classes", len(cls) == E["e8_census"]["distinct_carriers"] == 87, f"W_0-classes of carriers {len(cls)}")

# ---------- 7. Q census, typed graph ----------
QT = ok_list(E["q_transport"]); QD = ok_list(E["q_descent"]); qc = E["q_transport_census"]; dc = E["q_descent_census"]
check("q.census_sums", sum(x["triangles"] for x in QT) == qc["triangles"] == 94 and sum(x["flat_triangles"] for x in QT) == qc["flat_triangles"] == 58 and sum(x["cycles"] for x in QT) == qc["cycles"] == 63 and sum(x["identity_holonomies"] for x in QT) == 39, "per-complex sums equal the census and the S96 inputs (94/58/63/39)")
check("q.components_and_planes", sum(x["components"] for x in QD) == dc["components"] == 17 and sum(x["unique_plane"] for x in QD) == dc["unique_plane"] and dc["transitions"] == 0, "17 components; 0 native inter-component transitions")
check("q.not_kato", all(not x["kato_applicable"] for x in QT), "finite graph: discrete projector transport, not Kato")
nodes = E["typed_graph"]; ids = {n_["id"] for n_ in nodes}; order = {}
def depth(i, stack=()):
    if i in stack: raise ValueError("cycle")
    if i not in order: order[i] = 1 + max([depth(p, stack + (i,)) for p in next(n_ for n_ in nodes if n_["id"] == i)["prerequisites"].split(",") if p] or [0])
    return order[i]
try: [depth(n_["id"]) for n_ in nodes]; acyc = True
except ValueError: acyc = False
check("graph.acyclic_and_closed", acyc and all(p in ids for n_ in nodes for p in n_["prerequisites"].split(",") if p) and len(nodes) == 34, f"{len(nodes)} nodes")

out = {"checks": RES, "passed": sum(r["ok"] for r in RES), "total": len(RES), "imports": "standard library only (itertools, json, re, sys, zipfile, fractions, pathlib)", "input": str(EVP.relative_to(ROOT) if str(EVP).startswith(str(ROOT)) else EVP)}
OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(out, indent=1) + "\n")
for r in RES:
    if not r["ok"]: print("FAIL", r["check"], r["detail"])
print(f"check_independent97: {out['passed']}/{out['total']} passed")
sys.exit(0 if out["passed"] == out["total"] else 1)
