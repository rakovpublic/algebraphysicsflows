"""T1365 parameter-domain scan: recompute the Session56/57 structure on every dumped admissible (face, alpha)."""
import sys, json, glob, os, itertools
from multiprocessing import Pool
sys.path.insert(0, os.path.dirname(__file__))
from exactlin import *
from carrier import load
from s57_structure import analyse, higgs, comm_basis

def slab():
    sphere = [tuple(v for v in range(5) if v != s) for s in range(5)]
    tops = []
    for s in sphere:
        cs = sorted(s)
        for i in range(4):
            tops.append(tuple([cs[a] for a in range(i + 1)] + [cs[a] + 5 for a in range(i, 4)]))
    faces = [(i, j) for i, j in itertools.combinations(range(len(tops)), 2) if len(set(tops[i]) & set(tops[j])) == 4]
    return tops, faces

TOPS, FACES = slab()
def ctype(i): return sum(1 for v in TOPS[i] if v < 5)

def one(path):
    c = load(path); n = c["n"]
    o, b = analyse(c)
    o.update(higgs(c))
    i, j = FACES[c["face"]]; o["types"] = [ctype(i), ctype(j)]
    J, D, W, Ps, Pt = c["J"], c["D0"], c["weak"], c["Ps"], c["Pt"]
    sym = lambda X: X + D.dot(X).dot(D)
    cand = [sym(w.dot(P)) for P in (Ps, Pt) for w in W] + [J.dot(Ps), J.dot(Pt)]
    o["k_equals_explicit_basis"] = span_dim(cand) == 8 and span_dim(cand + b["k"]) == len(b["k"]) == 8
    # family orbit at t = 1/2 (exact): Ad(1 + tK) W_i = g_{-t},i
    t = Fr(1, 2); K = sym(W[1].dot(Pt)); PK = -(K.dot(K)); I = eye(n)
    U = I + t * K; Ui = (I - t * K).dot(I - PK + PK * (1 / (1 + t * t)))
    cs, sn = (1 - t * t) / (1 + t * t), -2 * t / (1 + t * t)
    Rm = [[cs, 0, sn], [0, 1, 0], [-sn, 0, cs]]
    Ws = [w.dot(Ps) for w in W]; Wt = [w.dot(Pt) for w in W]
    o["family_orbit_identity_t_half"] = all(is_zero(U.dot(W[a]).dot(Ui) - (Ws[a] + sum((Wt[q] * Fr(Rm[a][q]) for q in range(3)), zeros(n)))) for a in range(3))
    o["K_in_k"] = all(is_zero(K.dot(g) - g.dot(K)) for g in c["col"] + [J, c["Gamma"], D]) and is_zero(K.T.dot(c["h"]) + c["h"].dot(K))
    return o

if __name__ == "__main__":
    files = sys.argv[2:]; out = sys.argv[1]
    with Pool(int(os.environ.get("WORKERS", "5"))) as p:
        res = p.map(one, files)
    json.dump(res, open(out, "w"), indent=1, default=str)
    print("done", len(res))
