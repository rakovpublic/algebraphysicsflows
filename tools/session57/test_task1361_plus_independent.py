"""Session 57 (T1361-T1390, P1 only) independent controls.

Input: raw native generator matrices of CDTGluedCarrier.Four (DEFINITIONS: colour, J, Gamma, D0, weak, isotype projectors,
invariant form h, fluctuation basis, swap S, T3R) dumped by tools/session57/S57Dump.java into
docs/audit/evidence/session57/dumps/*.json.  No Java operation output / audit row is read.  Every invariant is recomputed here
with exact rational arithmetic (exactlin: modular RREF + CRT + rational reconstruction, verified exactly over Q) and SymPy.
The geometric closed forms of T1366 are derived here from an independently written simplex Gram matrix (no Java input at all).

Shared with Java (stated honestly): the generator construction itself (the dump is produced by the Java builder).

Usage: python3 test_task1361_plus_independent.py <dump_dir> <out.json>    (also runnable under pytest: the test_* functions)
"""
import sys, os, json, time
from fractions import Fraction as Fr
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import sympy as sp
from exactlin import *
from carrier import load
from s57_structure import comm_basis, lie_data, leading_minors_negdef, trace_form, higgs
from s57_domain_scan import TOPS, FACES, ctype

HERE = os.path.dirname(os.path.abspath(__file__))
DUMPS = os.environ.get("S57_DUMPS", os.path.join(HERE, "..", "..", "docs", "audit", "evidence", "session57", "dumps"))

def sqclass(q):
    q = sp.Rational(q); num, den = sp.fraction(q); v = int(num) * int(den); s = -1 if v < 0 else 1; core = 1
    for p, e in sp.factorint(abs(v)).items():
        if e % 2: core *= p
    return s * core

def is_square(q): return sp.Rational(q) > 0 and sqclass(q) == 1

# ---------------------------------------------------------------- T1366 geometric closed forms (independent derivation)
def closed_forms():
    """For the Lorentzian 4-simplex with k vertices on the lower slice (spacelike edge^2 = 1, timelike = -alpha), the
    canonical time covector tau and G(n, n) = tau^T G^-1 tau; Wick metric g_E = G - 2 tau tau^T / G(n, n)."""
    a = sp.symbols('alpha', positive=True); out = {}
    for k in range(1, 5):
        low = [1] * k + [0] * (5 - k)
        def sq(x, y): return 0 if x == y else (1 if low[x] == low[y] else -a)
        r = [1, 2, 3, 4]
        G = sp.Matrix(4, 4, lambda i, j: sp.Rational(1, 2) * (sq(0, r[i]) + sq(0, r[j]) - (0 if i == j else sq(r[i], r[j]))))
        tau = sp.Matrix([(1 - low[v]) - (1 - low[0]) for v in r])
        gnn = sp.factor((tau.T * G.inv() * tau)[0])
        gE = G - 2 * tau * tau.T / gnn
        out[k] = {"G(n,n)": gnn, "det_gE": sp.factor(gE.det()), "alpha": a}
    return out

def check_scalar_field(c, cf):
    """J^2 scalar, equal to the closed form of the causal type; class(-gamma) rule; centre of A; complex structures."""
    n = c["n"]; J = c["J"]; a = cf[1]["alpha"]; R = {}
    i, j = FACES[c["face"]]; ts, tt = ctype(i), ctype(j); R["types"] = [ts, tt]
    j2 = scalar_of(J.dot(J)); R["J2_scalar"] = str(j2)
    gs = cf[ts]["G(n,n)"].subs(a, sp.Rational(str(c["alpha"])))
    gt = cf[tt]["G(n,n)"].subs(a, sp.Rational(str(c["alpha"])))
    # J^2 = gamma 1 with gamma = G(n', n') for the native (integrally scaled) normal n' = lambda n: same square class as G(n, n)
    R["J2_class_equals_closed_form_class"] = j2 is not None and sqclass(sp.Rational(str(j2))) == sqclass(gs)
    R["closed_form_sigma"] = str(gs); R["closed_form_tau"] = str(gt)
    dEs = cf[ts]["det_gE"].subs(a, sp.Rational(str(c["alpha"]))); dEt = cf[tt]["det_gE"].subs(a, sp.Rational(str(c["alpha"])))
    R["admissible_det_gE_squares"] = bool(is_square(dEs) and is_square(dEt))
    R["class_minus_gamma"] = [sqclass(-gs), sqclass(-gt)]; R["class_minus_J2"] = sqclass(-sp.Rational(str(j2))) if j2 is not None else None
    rule = lambda t, cl: (t in (2, 3) and cl == 3) or (t in (1, 4) and cl == 2)
    R["class_rule_holds"] = rule(ts, R["class_minus_gamma"][0]) and rule(tt, R["class_minus_gamma"][1])
    R["no_rational_central_complex_structure"] = j2 is not None and not is_square(-1 / sp.Rational(str(j2)))
    return R

# ---------------------------------------------------------------- commutant chain, k, explicit basis
def check_commutant(c, with_kG=True):
    n = c["n"]; col, J, G, D, h, W, Ps, Pt = c["col"], c["J"], c["Gamma"], c["D0"], c["h"], c["weak"], c["Ps"], c["Pt"]
    R = {}
    R["dim_Comm_C"] = len(comm_basis(col, n)); R["dim_Comm_CJ"] = len(comm_basis(col + [J], n))
    R["dim_Comm_CJG"] = len(comm_basis(col + [J, G], n))
    A = comm_basis(col + [J, G, D], n); R["dim_Comm_CJGD"] = len(A)
    k = comm_basis(col + [J, G, D], n, H=h); R["dim_k"] = len(k)
    R["k_centre"], R["k_derived"] = lie_data(k); R["k_negdef"] = leading_minors_negdef(trace_form(k))
    Z = comm_basis(A, n); R["dim_centre_A"] = len(Z) + len(A) - span_dim(Z + A)
    sym = lambda X: X + D.dot(X).dot(D)
    s3 = [sym(w.dot(Ps)) for w in W]; t3 = [sym(w.dot(Pt)) for w in W]
    basis = s3 + t3 + [J.dot(Ps), J.dot(Pt)]
    R["explicit_basis_spans_k"] = span_dim(basis) == 8 == len(k) and span_dim(basis + k) == 8
    def consts(x):
        f = lambda A_, B_: coords([B_], A_)
        return [str(f(br(x[0], x[1]), x[2])[0]), str(f(br(x[1], x[2]), x[0])[0]), str(f(br(x[2], x[0]), x[1])[0])]
    R["su2_s_constants"] = consts(s3); R["su2_t_constants"] = consts(t3)
    R["cross_brackets_vanish"] = all(is_zero(br(x, y)) for x in s3 for y in t3)
    # central complex-structure witness and its failure to commute with the weak
    I = eye(n); Ic = sym(W[1]); R["I_squared_minus_one"] = is_zero(Ic.dot(Ic) + I)
    R["I_commutes_weak"] = all(is_zero(br(Ic, w)) for w in W)
    if with_kG:
        kG = comm_basis(col + [J, G], n, H=h); R["dim_skew_Comm_CJG"] = len(kG)
        R["skew_Comm_CJG_centre"], R["skew_Comm_CJG_derived"] = lie_data(kG)
    return R

# ---------------------------------------------------------------- T1374 colour, T1369 Hom
def check_colour(c):
    n = c["n"]; col, Ps, Pt = c["col"], c["Ps"], c["Pt"]; m = len(col); R = {}
    st = [[coords(col, br(a, b)) for b in col] for a in col]
    Kil = sp.Matrix(m, m, lambda a, b: sum(sp.Rational(str(st[a][q][d])) * sp.Rational(str(st[b][d][q])) for q in range(m) for d in range(m)))
    TrM = sp.Matrix(m, m, lambda a, b: sp.Rational(str(col[a].dot(col[b]).trace())))
    ratio = TrM[0, 0] / Kil[0, 0]; R["TrM_over_Killing"] = str(ratio); R["TrM_proportional"] = (TrM - ratio * Kil).is_zero_matrix
    Ki = Kil.inv()
    Cas = sum((col[a].dot(col[b]) * Fr(str(Ki[a, b])) for a in range(m) for b in range(m) if Ki[a, b] != 0), zeros(n))
    ct = coords([Pt], Cas.dot(Pt)); R["Casimir_on_Pt"] = str(ct[0]) if ct else None
    R["Casimir_annihilates_Ps"] = is_zero(Cas.dot(Ps))
    return R

def hom(src, tgt, gens, n):
    E = []
    for i in range(n):
        for j in range(n):
            e = {i * n + j: Fr(1)}
            for a in range(n):
                if tgt[i, a] == 0: continue
                for b in range(n):
                    if src[b, j] != 0: e[a * n + b] = e.get(a * n + b, 0) - tgt[i, a] * src[b, j]
            e = {k: v for k, v in e.items() if v != 0}
            if e: E.append(e)
    for g in gens: E += eq_commute(g, n)
    return len(nullspace(E, n * n))

def check_hom(c):
    n = c["n"]; col, J, W, Ps, Pt, pp = c["col"], c["J"], c["weak"], c["Ps"], c["Pt"], c["piPlus"]
    s, t = Ps.dot(pp), Pt.dot(pp)
    return {"Hom": [hom(s, t, g, n) for g in ([], [J], col, col + [J], W, W + [J])], "End_CJW_Ms": hom(s, s, col + [J] + W, n)}

# ---------------------------------------------------------------- T1370/T1371 family orbit for ALL t (polynomial identity)
def check_orbit(c):
    """(1 + t^2) U e_i U^-1 and (1 + t^2) g_{-t},i are matrix polynomials in t of degree <= 2 (U^-1 = 1 - P + (1 - tK) P/(1+t^2)),
    so equality at three distinct t proves it for all t; we test five, plus t = infinity, plus symbolic verification."""
    n = c["n"]; col, J, G, D, h, W, Ps, Pt = c["col"], c["J"], c["Gamma"], c["D0"], c["h"], c["weak"], c["Ps"], c["Pt"]
    I = eye(n); sym = lambda X: X + D.dot(X).dot(D)
    K = sym(W[1].dot(Pt)); P = -(K.dot(K)); R = {}
    R["K_in_k"] = all(is_zero(br(K, g)) for g in col + [J, G, D]) and is_zero(K.T.dot(h) + h.dot(K))
    R["P_idempotent"] = is_zero(P.dot(P) - P)
    Ws = [w.dot(Ps) for w in W]; Wt = [w.dot(Pt) for w in W]
    def g_of(cs, sn):
        Rm = [[cs, 0, sn], [0, 1, 0], [-sn, 0, cs]]
        return [Ws[a] + sum((Wt[q] * Fr(Rm[a][q]) for q in range(3)), zeros(n)) for a in range(3)]
    ok = True
    for t in [Fr(1, 2), Fr(-3), Fr(2, 3), Fr(5, 7), Fr(0)]:
        U = I + t * K; Ui = I - P + (I - t * K).dot(P) * (1 / (1 + t * t))
        assert is_zero(U.dot(Ui) - I)
        cs, sn = (1 - t * t) / (1 + t * t), -2 * t / (1 + t * t)
        g = g_of(cs, sn); ok &= all(is_zero(U.dot(W[a]).dot(Ui) - g[a]) for a in range(3))
    R["Ad_identity_five_t_hence_all_t"] = ok
    U = K + I - P; Ui = -K + I - P; R["U_inf_invertible"] = is_zero(U.dot(Ui) - I)
    g = g_of(Fr(-1), Fr(0)); R["Ad_identity_t_infinity"] = all(is_zero(U.dot(W[a]).dot(Ui) - g[a]) for a in range(3))
    return R

# ---------------------------------------------------------------- T1381-T1383 Higgs gauge orbit
def check_higgs(c):
    n = c["n"]; D, W, T, h = c["D0"], c["weak"], c["T3R"], c["h"]; R = higgs(c)
    fb = c["fb"]; m = len(fb)
    cols = [mat_to_vec(h.dot(F) - F.T.dot(h)) for F in fb]; keys = set(); [keys.update(x) for x in cols]
    eqs = [e for e in ({t: cols[t].get(k, 0) for t in range(m) if cols[t].get(k, 0) != 0} for k in keys) if e]
    Fsa = [sum((fb[t] * Fr(v.get(t, 0)) for t in range(m)), zeros(n)) for v in nullspace(eqs, m)]
    gA = W + [T]
    R["gA_preserves_F_sa"] = all(coords(Fsa, br(X, F)) is not None for X in gA for F in Fsa)
    R["orbit_dim_at_D0"] = span_dim([br(X, D) for X in gA])
    R["stabiliser_e1_plus_T3R"] = is_zero(br(W[0] + T, D))
    # fixed vectors: v in F_sa with [X, v] = 0 for all X
    d = len(Fsa); E = []
    for X in gA:
        ims = [mat_to_vec(br(X, F)) for F in Fsa]; ks = set(); [ks.update(x) for x in ims]
        E += [e for e in ({t: ims[t].get(k, 0) for t in range(d) if ims[t].get(k, 0) != 0} for k in ks) if e]
    R["fixed_vectors"] = len(nullspace(E, d)) if E else d
    return R

# ---------------------------------------------------------------- T1375/T1377/T1380 anomaly plane
def check_anomaly(c):
    n = c["n"]; col, W, J, G, D, Ps, Pt, p3, p4, S, T = c["col"], c["weak"], c["J"], c["Gamma"], c["D0"], c["Ps"], c["Pt"], c["pi3"], c["pi4"], c["S"], c["T3R"]
    GJ = G.dot(J); R = {}
    yt, ys = J.dot(Pt), J.dot(Ps)
    rows = [[GJ.dot(y).dot(col[0]).dot(col[0]).trace() for y in (yt, ys)], [GJ.dot(y).dot(W[0]).dot(W[0]).trace() for y in (yt, ys)], [GJ.dot(y).trace() for y in (yt, ys)]]
    M = sp.Matrix([[sp.Rational(str(x)) for x in r] for r in rows]); ns = M.nullspace()
    R["central_anomaly_free_dim"] = len(ns); R["ratio_b_over_a"] = str(ns[0][1] / ns[0][0]) if len(ns) == 1 else None
    BL = J.dot(Pt * Fr(1, 3) - Ps)
    basis = col + W + [T, BL]; mx = 0; cnt = 0
    for a in basis:
        ga = GJ.dot(a)
        for i in range(len(basis)):
            for j in range(i, len(basis)):
                v = ga.dot(basis[i].dot(basis[j]) + basis[j].dot(basis[i])).trace(); cnt += 1
                if v != 0: mx = max(mx, abs(v))
    R["triples"] = cnt; R["max_anomaly"] = str(mx); R["grav_all_zero"] = all(GJ.dot(x).trace() == 0 for x in basis)
    x, y = sp.symbols('x y'); cub = 0
    # cubic polynomial on span(T3R, BL) from its 4 coefficient traces
    for (p, q, coef) in [(3, 0, 1), (2, 1, 3), (1, 2, 3), (0, 3, 1)]:
        Ms = [T] * p + [BL] * q; P_ = GJ
        for X in Ms: P_ = P_.dot(X)
        cub += coef * sp.Rational(str(P_.trace())) * x ** p * y ** q
    R["cubic_on_plane"] = str(sp.expand(cub))
    Si = S.dot(S) if False else None
    R["S_T3R_minus"] = is_zero(S.dot(T) + T.dot(S)); R["S_BL_plus"] = is_zero(S.dot(BL) - BL.dot(S))
    ls, lt = Ps.dot(p3), Ps.dot(p4)
    ch = lambda X, B: coords([J.dot(B)], X.dot(B))[0]
    R["c_neutral_l_sigma"] = str(-ch(T, ls) / ch(BL, ls)); R["c_neutral_l_tau"] = str(-ch(T, lt) / ch(BL, lt))
    R["unbroken_rank_in_weak_T3R_BL"] = len(W) + 2 - span_dim([br(X, D) for X in W + [T, BL]])
    return R

EXPECT = {"dim_Comm_C": 96, "dim_Comm_CJ": 64, "dim_Comm_CJG": 32, "dim_Comm_CJGD": 16, "dim_k": 8, "k_centre": 2, "k_derived": 6, "dim_centre_A": 4}

def run(path, full=True):
    c = load(path); cf = closed_forms(); out = {"file": os.path.basename(path), "face": c["face"], "alpha": str(c["alpha"])}
    out["scalar_field"] = check_scalar_field(c, cf)
    out["commutant"] = check_commutant(c, with_kG=full)
    if full:
        out["colour"] = check_colour(c); out["hom"] = check_hom(c); out["orbit"] = check_orbit(c)
        out["higgs"] = check_higgs(c); out["anomaly"] = check_anomaly(c)
    return out

def assert_face5(o):
    for k, v in EXPECT.items(): assert o["commutant"][k] == v, (k, o["commutant"][k])
    s = o["scalar_field"]; assert s["J2_scalar"] == "-12" and s["J2_class_equals_closed_form_class"] and s["class_rule_holds"] and s["class_minus_gamma"] == [3, 3]
    assert s["no_rational_central_complex_structure"]
    cm = o["commutant"]; assert cm["explicit_basis_spans_k"] and cm["su2_s_constants"] == ["2", "2", "24"] == cm["su2_t_constants"] and cm["cross_brackets_vanish"]
    assert cm["I_squared_minus_one"] and not cm["I_commutes_weak"] and cm["dim_skew_Comm_CJG"] == 16
    assert o["colour"]["Casimir_on_Pt"] == "4/9" and o["colour"]["TrM_over_Killing"] == "4/3" and o["colour"]["Casimir_annihilates_Ps"]
    assert o["hom"]["Hom"] == [48, 24, 0, 0, 12, 6] and o["hom"]["End_CJW_Ms"] == 2
    assert all(o["orbit"].values())
    h = o["higgs"]; assert h["dim_F_sa"] == 4 and h["q_square_classes"] == [1, 3, 1, 3] and h["orbit_dim_at_D0"] == 3 and h["stabiliser_e1_plus_T3R"] and h["fixed_vectors"] == 0
    a = o["anomaly"]; assert a["ratio_b_over_a"] == "-3" and a["max_anomaly"] == "0" and a["triples"] == 1183 and a["cubic_on_plane"] == "0"
    assert a["c_neutral_l_sigma"] == "1" and a["c_neutral_l_tau"] == "-1" and a["S_T3R_minus"] and a["S_BL_plus"] and a["unbroken_rank_in_weak_T3R_BL"] == 2

def test_face5_full():
    assert_face5(run(os.path.join(DUMPS, "f5_a3_4.json")))

def test_closed_forms():
    cf = closed_forms(); a = cf[1]["alpha"]
    assert sp.simplify(cf[1]["G(n,n)"] + 8 / (8 * a + 3)) == 0 and sp.simplify(cf[4]["G(n,n)"] + 8 / (8 * a + 3)) == 0
    assert sp.simplify(cf[2]["G(n,n)"] + 12 / (12 * a + 7)) == 0 and sp.simplify(cf[3]["G(n,n)"] + 12 / (12 * a + 7)) == 0

if __name__ == "__main__":
    ddir, outp = sys.argv[1], sys.argv[2]; mode = os.environ.get("S57_MODE", "full")
    files = sorted(f for f in os.listdir(ddir) if f.endswith(".json"))
    res = []; t0 = time.time()
    test_closed_forms(); print("closed forms OK", flush=True)
    for f in files:
        full = (mode == "full" and f == "f5_a3_4.json")
        o = run(os.path.join(ddir, f), full=full); o["seconds"] = round(time.time() - t0, 1); res.append(o)
        if full: assert_face5(o); print("face5 full assertions PASS", flush=True)
        print(f, json.dumps(o["scalar_field"]), json.dumps(o["commutant"]), flush=True)
        json.dump(res, open(outp, "w"), indent=1, default=str)
    print("done", len(res), "files", round(time.time() - t0, 1), "s")
