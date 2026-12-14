"""Session 58 T1403/T1404 independent domain scan.

Input: raw native generator dumps of the four-copy carrier (tools/session57/java/S57Dump.java; definitions only, no Java result table).
For every admissible (face, alpha) this recomputes with exact rational arithmetic (fractions):
  * the nested commutant chain Comm(C) > Comm(C,J) > Comm(C,J,Gamma) > Comm(C,J,Gamma,D0), the h-skew part k, centre and derived dimension of k;
  * the rank-jump cause: M = h^-1 D0^T h D0, rho = gamma_s / gamma_t, (M - 1)(M - rho)(M - 1/rho) = 0, M = 1 iff rho = 1, the weak generators commuting
    with M, the explicit candidates sym(e_i P), J P being h-skew iff they commute with M, and k = span of the h-skew candidates.
Usage: WORKERS=4 python3 s58_domain_scan.py out.json dump1.json dump2.json ...
"""
import sys, os, json
from fractions import Fraction as Fr
from multiprocessing import Pool
HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, "..", "session57"))
from exactlin import *
from carrier import load
from s57_structure import analyse
from s57_domain_scan import FACES, ctype

def inverse(A):
    n = A.shape[0]; M = [[Fr(A[i, j]) for j in range(n)] + [Fr(int(i == j)) for j in range(n)] for i in range(n)]
    for c in range(n):
        p = next(r for r in range(c, n) if M[r][c] != 0); M[c], M[p] = M[p], M[c]
        iv = 1 / M[c][c]; M[c] = [x * iv for x in M[c]]
        for r in range(n):
            if r != c and M[r][c] != 0:
                f = M[r][c]; M[r] = [a - f * b for a, b in zip(M[r], M[c])]
    out = zeros(n)
    for i in range(n):
        for j in range(n): out[i, j] = M[i][n + j]
    return out

def commutes(a, b): return is_zero(a.dot(b) - b.dot(a))

def one(path):
    c = load(path); n = c["n"]
    o, b = analyse(c)
    i, j = FACES[c["face"]]; o["types"] = [ctype(i), ctype(j)]
    J, D, W, Ps, Pt, h = c["J"], c["D0"], c["weak"], c["Ps"], c["Pt"], c["h"]
    I = eye(n); rho = Fr(c["gamma_s"]) / Fr(c["gamma_t"]); o["rho"] = str(rho)
    M = inverse(h).dot(D.T).dot(h).dot(D)
    o["M_is_identity"] = is_zero(M - I)
    o["M_annihilated_by_(x-1)(x-rho)(x-1/rho)"] = is_zero((M - I).dot(M - I * rho).dot(M - I * (1 / rho)))
    o["M_commutes_C_J_Gamma"] = all(commutes(M, g) for g in c["col"] + [J, c["Gamma"]])
    o["weak_commuting_with_M"] = [k for k in range(3) if commutes(W[k], M)]
    sym = lambda X: X + D.dot(X).dot(D)
    cand = [sym(w.dot(P)) for P in (Ps, Pt) for w in W] + [J.dot(Ps), J.dot(Pt)]
    skew = [X for X in cand if is_zero(X.T.dot(h) + h.dot(X))]
    o["skew_iff_commutes_M"] = all(is_zero(X.T.dot(h) + h.dot(X)) == commutes(X, M) for X in cand)
    k = b["k"]; o["k_equals_span_of_skew_candidates"] = span_dim(skew) == len(k) and span_dim(skew + k) == len(k)
    o["rank_jump_iff_rho_ne_1"] = (len(k) == 8) == (rho == 1)
    # ray separation: M on the two right-neutral singlet blocks Ps pi_3, Ps pi_4; S as an isometry of h
    def scal(B):
        MB = M.dot(B)
        for v in [Fr(1), rho, 1 / rho]:
            if is_zero(MB - B * v): return v
        return None
    m3, m4 = scal(Ps.dot(c["pi3"])), scal(Ps.dot(c["pi4"])); o["M_on_Ps_pi3"] = str(m3); o["M_on_Ps_pi4"] = str(m4)
    o["rays_separated_by_M"] = m3 != m4
    S = c["S"]; o["S_is_h_isometry"] = is_zero(S.T.dot(h).dot(S) - h); o["S_commutes_M"] = commutes(S, M)
    return o

if __name__ == "__main__":
    out = sys.argv[1]; files = sys.argv[2:]
    with Pool(int(os.environ.get("WORKERS", "4"))) as p:
        res = p.map(one, files, chunksize=1)
    json.dump(res, open(out, "w"), indent=1, default=str)
    bad = [r for r in res if not (r["M_annihilated_by_(x-1)(x-rho)(x-1/rho)"] and r["skew_iff_commutes_M"] and r["k_equals_span_of_skew_candidates"] and r["rank_jump_iff_rho_ne_1"] and r["M_is_identity"] == (Fr(r["rho"]) == 1))]
    print("done", len(res), "violations", len(bad))
