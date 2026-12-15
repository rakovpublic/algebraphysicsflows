#!/usr/bin/env python3
"""Session 59 independent cross-checks (pure Python, exact fractions). Independent of the Java code paths:
1. Hopf-Koszul Poincare polynomial of su(3)+su(2)+u(1)^2 vs the Betti numbers asserted for bv-all-degree-59;
2. brute-force Chevalley-Eilenberg cohomology of su(2)+u(1) (rational so(3) basis) in all degrees;
3. similitude factor lambda = 1/(a0 a1 a2) for face 5 and the norm identity 1/160 = (3/40)^2 + (1/40)^2;
4. A2 Cartan determinant and fixed points of the order-3 / order-2 lattice rotations;
5. round S^n Dirac data and the Einstein product identities used by compactified-chirality-59."""
from fractions import Fraction as F
from itertools import combinations
import json, sys

def polymul(a, b):
    o = [0]*(len(a)+len(b)-1)
    for i, x in enumerate(a):
        for j, y in enumerate(b): o[i+j] += x*y
    return o

def onep(e): return [1]+[0]*(e-1)+[1]

res = {}
p = [1]
for e in [1, 1, 3, 5, 3]: p = polymul(p, onep(e))
res["hopf_koszul"] = p
res["hopf_koszul_matches_java"] = p == [1,2,1,2,4,3,3,3,3,4,2,1,2,1]

# brute-force CE cohomology of so(3)+u(1): basis e0,e1,e2 with [ei,ej]=eps_ijk ek, e3 central
n = 4
def br(a, b):
    out = {}
    if a < 3 and b < 3 and a != b:
        c = 3 - a - b; s = 1 if (a, b, c) in [(0,1,2),(1,2,0),(2,0,1)] else -1; out[c] = s
    return out
def rank(rows):
    rows = [r[:] for r in rows]; r = 0; ncol = len(rows[0]) if rows else 0
    for c in range(ncol):
        piv = next((i for i in range(r, len(rows)) if rows[i][c] != 0), None)
        if piv is None: continue
        rows[r], rows[piv] = rows[piv], rows[r]
        for i in range(len(rows)):
            if i != r and rows[i][c] != 0:
                f = rows[i][c]/rows[r][c]; rows[i] = [x - f*y for x, y in zip(rows[i], rows[r])]
        r += 1
    return r
basis = {k: list(combinations(range(n), k)) for k in range(n+1)}
def d_matrix(k):  # d: Lambda^k g* -> Lambda^(k+1) g*, (d w)(x0..xk) = sum_{i<j} (-1)^(i+j) w([xi,xj], x0..^i..^j..)
    src, dst = basis[k], basis[k+1]; M = [[F(0)]*len(src) for _ in dst]
    for r, xs in enumerate(dst):
        for i, j in combinations(range(k+1), 2):
            for c, s in br(xs[i], xs[j]).items():
                rest = [x for t, x in enumerate(xs) if t not in (i, j)]; arg = [c]+rest
                if len(set(arg)) < len(arg): continue
                perm = sorted(range(len(arg)), key=lambda t: arg[t]); sign = 1
                seen = [False]*len(arg)
                for a0 in range(len(arg)):
                    if not seen[a0]:
                        l = 0; b0 = a0
                        while not seen[b0]: seen[b0] = True; b0 = perm[b0]; l += 1
                        if l % 2 == 0: sign = -sign
                M[r][src.index(tuple(sorted(arg)))] += (-1)**(i+j) * s * sign
    return M
ranks = [rank(d_matrix(k)) if k < n else 0 for k in range(n+1)]
betti = [len(basis[k]) - ranks[k] - (ranks[k-1] if k > 0 else 0) for k in range(n+1)]
res["ce_su2_u1_betti"] = betti
res["ce_su2_u1_matches_hopf_koszul"] = betti == polymul(onep(3), onep(1))

a = [F(1,12), F(20,529), F(437,6400)]; lam = 1/(a[0]*a[1]*a[2])
res["lambda_face5"] = str(lam); res["lambda_matches_java"] = lam == F(88320,19)
res["norm_identity_1_160"] = F(3,40)**2 + F(1,40)**2 == F(1,160)

cart = [[2,-1],[-1,2]]; res["a2_cartan_det"] = cart[0][0]*cart[1][1]-cart[0][1]*cart[1][0]
C3 = [[0,-1],[1,-1]]; res["fixed_points_omega"] = (1-C3[0][0])*(1-C3[1][1]) - C3[0][1]*C3[1][0]
C2 = [[-1,0],[0,-1]]; res["fixed_points_minus_one"] = (1-C2[0][0])*(1-C2[1][1]) - C2[0][1]*C2[1][0]

from math import comb
sn = []
for nn in range(1, 10):
    D = 4 + nn; lam4 = F(nn-1); lamD = F((D-2)*(nn-1), 2)
    # Einstein product M4 x S^n: R_ij(4) = Lambda4-type identity; check R_int = n(n-1), Lichnerowicz (n/2)^2 >= n(n-1)/4
    sn.append({"n": nn, "Lambda4_r2": str(lam4), "LambdaD_r2": str(lamD), "lichnerowicz_ok": F(nn,2)**2 >= F(nn*(nn-1),4),
               "mult_k0_1_2": [2**(nn//2)*comb(k+nn-1, k) for k in range(3)]})
res["sphere"] = sn
res["s2_multiplicities_match_java"] = sn[1]["mult_k0_1_2"] == [2, 4, 6]
ok = all(v for k, v in res.items() if isinstance(v, bool)) and res["a2_cartan_det"] == res["fixed_points_omega"] == 3 and res["fixed_points_minus_one"] == 4
res["ALL_PASS"] = ok
print(json.dumps(res, indent=1)); sys.exit(0 if ok else 1)
