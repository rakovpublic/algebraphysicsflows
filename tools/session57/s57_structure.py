"""Session 57 (T1364, T1365, T1367-T1370) independent structure computations on the native P1 carrier.

Input: the raw native generator matrices (colour, J, Gamma, D0, weak, isotype projectors, invariant form h, fluctuation
basis) of CDTGluedCarrier.Four as DEFINED by the construction (dumped by tools/session57/S57Dump.java).  No Java result
table (no audit-row value) is read.  Every invariant below is recomputed here by exact rational arithmetic.
"""
import sys
from fractions import Fraction as Fr
from exactlin import *

def comm_basis(gens, n, anti=(), H=None):
    E = []
    for g in gens: E += eq_commute(g, n, -1)
    for g in anti: E += eq_commute(g, n, +1)
    if H is not None: E += eq_skew(H, n)
    return [vec_to_mat(v, n) for v in nullspace(E, n * n)]

def lie_data(basis):
    """centre dim, derived dim, Killing-form (trace form) definiteness on the derived algebra."""
    d = len(basis)
    # centre: X = sum a_i b_i with [X, b_j] = 0
    brs = [[br(a, b) for b in basis] for a in basis]
    n2 = basis[0].size
    eqs = []
    for j in range(d):
        for k in range(n2):
            e = {i: brs[i][j].flat[k] for i in range(d) if brs[i][j].flat[k] != 0}
            if e: eqs.append(e)
    centre = len(nullspace(eqs, d)) if eqs else d
    derived = span_dim([brs[i][j] for i in range(d) for j in range(i + 1, d)])
    return centre, derived

def leading_minors_negdef(K):
    import sympy as sp
    M = sp.Matrix(K); m = M.shape[0]
    return all(((-1) ** k) * M[:k, :k].det() > 0 for k in range(1, m + 1))

def trace_form(basis):
    return [[ (a.dot(b)).trace() for b in basis] for a in basis]

def analyse(c, full=True):
    n = c["n"]; col = c["col"]; J = c["J"]; G = c["Gamma"]; D = c["D0"]; h = c["h"]; W = c["weak"]
    I = eye(n); out = {"face": c["face"], "alpha": str(c["alpha"])}
    out["J2"] = str(scalar_of(J.dot(J))) if scalar_of(J.dot(J)) is not None else None
    out["Gamma2_is_1"] = is_zero(G.dot(G) - I); out["D0_2"] = str(scalar_of(D.dot(D)))
    out["gamma_s"] = str(c["gamma_s"]); out["gamma_t"] = str(c["gamma_t"])
    cC = comm_basis(col, n); out["dim_Comm_C"] = len(cC)
    cCJ = comm_basis(col + [J], n); out["dim_Comm_CJ"] = len(cCJ)
    cCJG = comm_basis(col + [J, G], n); out["dim_Comm_CJG"] = len(cCJG)
    A = comm_basis(col + [J, G, D], n); out["dim_Comm_CJGD"] = len(A)
    k = comm_basis(col + [J, G, D], n, H=h); out["dim_k_skew"] = len(k)
    kc, kd = lie_data(k); out["k_centre"] = kc; out["k_derived"] = kd
    out["k_trace_form_negdef"] = leading_minors_negdef(trace_form(k))
    kG = comm_basis(col + [J, G], n, H=h); out["dim_skew_Comm_CJG"] = len(kG)
    gc, gd = lie_data(kG); out["skew_Comm_CJG_centre"] = gc; out["skew_Comm_CJG_derived"] = gd
    out["skew_Comm_CJG_negdef"] = leading_minors_negdef(trace_form(kG))
    # associative centre of A = Comm(C,J,Gamma,D0)
    Z = comm_basis(A, n); Zin = [z for z in Z]  # centraliser of A in M_n
    out["dim_centraliser_of_A"] = len(Z)
    # centre of A = A cap A'
    out["dim_centre_A"] = len(Z) + len(A) - span_dim(Z + A)
    # weak data
    out["weak_span"] = span_dim(W)
    out["weak_commutes_C_J_Gamma"] = all(is_zero(br(w, g)) for w in W for g in col + [J, G])
    out["weak_commutes_D0"] = all(is_zero(br(w, D)) for w in W)
    out["weak_squares"] = [str(scalar_of(w.dot(w) + c["piMinus_like"] * 0)) if False else None for w in W]
    return out, {"cC": cC, "A": A, "k": k, "kG": kG}

def higgs(c):
    """Self-adjoint fluctuation space F_sa = {X in span(fb) : h X = X^T h}; Clifford quadratic form q with X^2 = q(X) 1."""
    import sympy as sp
    n = c["n"]; fb = c["fb"]; h = c["h"]
    m = len(fb)
    # coefficients a with h (sum a_i F_i) - (sum a_i F_i)^T h = 0
    cols = [mat_to_vec(h.dot(F) - F.T.dot(h)) for F in fb]
    keys = set(); [keys.update(x) for x in cols]
    eqs = [{t: cols[t].get(k, 0) for t in range(m) if cols[t].get(k, 0) != 0} for k in keys]
    eqs = [e for e in eqs if e]
    sa = nullspace(eqs, m) if eqs else [{t: 1} for t in range(m)]
    Fsa = [sum((fb[t] * Fr(v.get(t, 0)) for t in range(m)), zeros(n)) for v in sa]
    I = eye(n); d = len(Fsa)
    Q = [[None] * d for _ in range(d)]; cliff = True
    for i in range(d):
        for j in range(d):
            s = scalar_of(Fsa[i].dot(Fsa[j]) + Fsa[j].dot(Fsa[i]))
            if s is None: cliff = False; Q[i][j] = None
            else: Q[i][j] = s / 2
    res = {"dim_span_fb": span_dim(fb), "dim_F_sa": d, "clifford": cliff, "D0_in_F_sa": coords(Fsa, c["D0"]) is not None}
    if cliff:
        M = sp.Matrix(d, d, lambda i, j: sp.Rational(Q[i][j].numerator, Q[i][j].denominator))
        L, Dg, perm = M.LDLdecomposition(hermitian=False), None, None
        Lm, Dm = M.LDLdecomposition(hermitian=False)
        diag = [Dm[i, i] for i in range(d)]
        res["q_diagonal_rational"] = [str(x) for x in diag]
        sqf = []
        for x in diag:
            num, den = sp.fraction(sp.nsimplify(x)); v = int(num) * int(den)
            sgn = -1 if v < 0 else 1; v = abs(v); f = sp.factorint(v); core = 1
            for p_, e in f.items():
                if e % 2: core *= p_
            sqf.append(sgn * core)
        res["q_square_classes"] = sqf
        res["q_positive_definite"] = all(x > 0 for x in diag)
        res["discriminant_class"] = int(sp.prod(sqf))
    return res
