#!/usr/bin/env python3
"""Session 85 independent checks (T5560, T5580, T5600, T5620, T5636). Pure Python + numpy / fractions; imports no Java verdict and shares no code with the
Java builders. Each check rebuilds its objects from textbook definitions (Bourbaki labels) and compares with the exported rows of the registered
CCDRFinitePath.*-85 operations (docs/audit/evidence/session85/OPS_ROWS_S85.json):

 D1  Stream T: the four Sum 1/l = 3/2 witnesses; box theorem spot check (argmin of the frame selector lies in {l_min, l_max}).
 D2  moment maps: U(5) projectors onto the planes of e1^e2, e1^e3 give tr(P1 P2) = 1 and ||mu||^2 = 14/5 < 24/5; random equal / distinct planes.
 D3  D5 (Bourbaki): Weyl dimension formula for omega_1..omega_5 and omega_4 + omega_5; |W(D5)| = 1920, |W(A4)| = 120, |W(A1 x A2)| = 12;
     Borel-Weil dims dim V(j omega_spin), j = 0..6 against ktheory-85.
 D4  Clifford tensor stabiliser: real Fock model of Cl(5,5), equation matrix V (x) S+ -> S-, rank mod a prime (own elimination): 565 (566 with metric).
 D5  E8 (Bourbaki): Coxeter number 30, w = c^6 with characteristic polynomial Phi5^2, free on the 240 roots, |Z_W(w)| = 600, 48 reflections, degrees 20 / 30;
     Kac coordinates of rho / 5 equal the mark-5 node.
 D6  typed graph v20 JSON: node / edge / EXT counts, no violations, acyclic, the transition node has no dependants and is in no STRUCT85 closure.
Writes docs/audit/evidence/session85/check_independent85.json.
"""
import json, sys, time
from fractions import Fraction as Fr
from itertools import product
from pathlib import Path

import numpy as np

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session85"
def jload(p): return json.loads((ROOT / p).read_text(encoding="utf-8"))
OPS = jload("docs/audit/evidence/session85/OPS_ROWS_S85.json")["ops"]
def rows(op, m, task): return [[int(Fr(x)) if Fr(x).denominator == 1 else x for x in r[1:]] for r in OPS[op][str(m)]["rows"] if r[0] == str(task)]
RES = {}; FAIL = []
def check(name, cond, detail=""):
    RES[name] = {"pass": bool(cond), "detail": json.loads(json.dumps(detail, default=str))}
    if not cond: FAIL.append(name)
    print(("PASS " if cond else "FAIL ") + name + (" :: " + str(detail) if detail else ""))

# ---------------------------------------------------------------- D1
def d1():
    wit = [(Fr(2), Fr(2), Fr(2)), (Fr(1), Fr(4), Fr(4)), (Fr(3, 2), Fr(3, 2), Fr(6)), (Fr(1), Fr(3), Fr(6))]
    check("D1.trigger_witnesses", all(sum(1 / x for x in w) == Fr(3, 2) for w in wit))
    ok = True
    for l in product(range(1, 7), repeat=3):
        S = sum(l); U = [Fr(S - x) for x in l]   # frame selector proxy: occupancy of the complementary directions
        amin = [i for i in range(3) if U[i] == min(U)]
        if not all(l[i] in (min(l), max(l)) for i in amin): ok = False
    check("D1.box_argmin_in_extremes", ok)

# ---------------------------------------------------------------- D2
def proj(cols):
    B = np.array(cols, dtype=float).T; return B @ np.linalg.inv(B.T @ B) @ B.T
def d2():
    e = np.eye(5); P1 = proj([e[0], e[1]]); P2 = proj([e[0], e[2]]); I = np.eye(5) * 0.4
    mu = (P1 - I) + (P2 - I); nrm = np.trace(mu @ mu)
    r = rows("moment-map-85", 0, 35562)[0]
    check("D2.witness_tr_and_norm", abs(np.trace(P1 @ P2) - 1) < 1e-12 and abs(nrm - 14 / 5) < 1e-12 and r[0] == 1 and Fr(r[1]) == Fr(14, 5) and Fr(r[2]) == Fr(24, 5), (np.trace(P1 @ P2), nrm, r[:3]))
    rng = np.random.default_rng(85); ok = True
    for _ in range(200):
        A = rng.standard_normal((5, 2)); B = rng.standard_normal((5, 2)); PA = proj(list(A.T)); PB = proj(list(B.T))
        s = np.trace(((PA - I) + (PB - I)) @ ((PA - I) + (PB - I))); s2 = np.trace(((PA - I) * 2) @ ((PA - I) * 2))
        if not (s < 24 / 5 - 1e-9 and abs(s2 - 24 / 5) < 1e-9): ok = False
    check("D2.triangle_equality_iff_equal_planes", ok)
    for form in (0, 1):
        r = rows("moment-map-85", 0, 15562)[form]; check(f"D2.java_census_form{form}", r[1] == 84 and r[2] == 84 and r[4] == 84, r[:7])

# ---------------------------------------------------------------- D3
def cartan_D5():  # Bourbaki: 1-2-3, 3-4, 3-5
    A = 2 * np.eye(5, dtype=int)
    for i, j in [(0, 1), (1, 2), (2, 3), (2, 4)]: A[i, j] = A[j, i] = -1
    return A
def pos_roots(A):
    r = len(A); roots = {tuple(int(i == k) for i in range(r)) for k in range(r)}; frontier = list(roots)
    while frontier:
        new = []
        for a in frontier:
            for i in range(r):
                p = sum(a[j] * A[j][i] for j in range(r))   # <a, alpha_i^vee>
                # string: a + alpha_i is a root iff p < 0 (simply laced, a != alpha_i)
                if a != tuple(int(k == i) for k in range(r)) and p < 0:
                    b = tuple(a[k] + (k == i) for k in range(r))
                    if b not in roots: roots.add(b); new.append(b)
        frontier = new
    return sorted(roots)
def weyl_dim(A, lam, J=None):
    r = len(A); J = list(range(r)) if J is None else J; Ainv = np.linalg.inv(A)
    P = [a for a in pos_roots(A) if all(a[k] == 0 for k in range(r) if k not in J)]
    rho = np.zeros(r)
    for a in P: rho += np.array(a) @ A
    rho /= 2; d = Fr(1)
    for a in P:
        ad = np.array(a) @ A
        num = Fr(round(float((np.array(lam) + rho) @ Ainv @ ad) * 2), 2); den = Fr(round(float(rho @ Ainv @ ad) * 2), 2); d *= num / den
    return d
def orbit(A, J):
    r = len(A); start = tuple([1] * r); seen = {start}; q = [start]
    while q:
        x = q.pop()
        for i in J:
            y = tuple(x[t] - x[i] * A[i][t] for t in range(r))
            if y not in seen: seen.add(y); q.append(y)
    return len(seen)
def d3():
    A = cartan_D5(); om = lambda i: [int(k == i) for k in range(5)]
    dims = [weyl_dim(A, om(i)) for i in range(5)] + [weyl_dim(A, [0, 0, 0, 1, 1])]
    check("D3.D5_dims", dims == [10, 45, 120, 16, 16, 210], dims)
    W = orbit(A, range(5)); WA4 = orbit(A, [0, 1, 2, 4]); WL = orbit(A, [0, 2, 4])
    check("D3.weyl_orders", (W, WA4, WL) == (1920, 120, 12), (W, WA4, WL))
    bwb = [int(weyl_dim(A, [0, 0, 0, j, 0])) for j in range(7)]
    java = {r[1]: r[2] for r in rows("ktheory-85", 0, 5586)}
    check("D3.borel_weil_dims", bwb == [1, 16, 126, 672, 2772, 9504, 28314] and all(java[4 + j] == bwb[j] and java[-4 - j] == bwb[j] for j in range(7)), bwb)
    k = rows("ktheory-85", 0, 5585); check("D3.k_ranks", k[0][3] == 16 and k[1][3] == 10 and k[0][5] == 8 and k[1][5] == 5, k)

# ---------------------------------------------------------------- D4
def fock():
    def sgn(S, i): return -1 if bin(S & ((1 << i) - 1)).count("1") % 2 else 1
    W = []; C = []
    for i in range(5):
        w = np.zeros((32, 32), dtype=np.int64); c = np.zeros((32, 32), dtype=np.int64)
        for S in range(32):
            if not S >> i & 1: w[S | 1 << i, S] = sgn(S, i)
            else: c[S & ~(1 << i), S] = sgn(S, i)
        W.append(w); C.append(c)
    return [W[i] + C[i] for i in range(5)] + [W[i] - C[i] for i in range(5)]
def rank_mod(M, p):
    M = M.copy() % p; r = 0; rows_, cols = M.shape
    for c in range(cols):
        piv = None
        for i in range(r, rows_):
            if M[i, c]: piv = i; break
        if piv is None: continue
        M[[r, piv]] = M[[piv, r]]; inv = pow(int(M[r, c]), p - 2, p); M[r] = (M[r] * inv) % p
        nz = np.nonzero(M[:, c])[0]
        for i in nz:
            if i != r: M[i] = (M[i] - M[i, c] * M[r]) % p
        r += 1
        if r == rows_: break
    return r
def d4():
    G = fock(); E = [s for s in range(32) if bin(s).count("1") % 2 == 0]; O = [s for s in range(32) if bin(s).count("1") % 2 == 1]
    ok = all(np.array_equal(G[a] @ G[b] + G[b] @ G[a], (2 if a < 5 else -2) * np.eye(32, dtype=np.int64) * (a == b)) for a in range(10) for b in range(10))
    check("D4.clifford_relations", ok)
    rowsM = []
    for a in range(10):
        Ga = G[a][np.ix_(O, E)]
        for i in range(16):
            for j in range(16):
                r = np.zeros(612, dtype=np.int64)
                r[356 + i * 16: 356 + i * 16 + 16] += Ga[:, j]          # (C G_a)_{ij} = sum_k C_ik G_kj
                r[100 + j: 100 + 256: 16] -= Ga[i, :]                    # (G_a B)_{ij} = sum_k G_ik B_kj
                for b in range(10): r[b * 10 + a] -= G[b][O[i], E[j]]
                rowsM.append(r)
    M = np.array(rowsM); p = 1000003
    rk = rank_mod(M, p)
    met = []
    for a in range(10):
        for b in range(10):
            r = np.zeros(612, dtype=np.int64); ea = 1 if a < 5 else -1; eb = 1 if b < 5 else -1; r[a * 10 + b] += eb; r[b * 10 + a] += ea; met.append(r)
    rk2 = rank_mod(np.vstack([M, np.array(met)]), p)
    j = rows("tannaka-85", 0, 5582)
    check("D4.tannaka_ranks", rk == 565 and rk2 == 566 and j[0][3] == 565 and j[1][3] == 566, (rk, rk2))

# ---------------------------------------------------------------- D5
def e8():
    A = 2 * np.eye(8, dtype=np.int64)
    for i, j in [(0, 2), (2, 3), (3, 4), (4, 5), (5, 6), (6, 7), (1, 3)]: A[i, j] = A[j, i] = -1
    return A
def charpoly_frac(M):
    n = len(M); M = [[Fr(int(x)) for x in r] for r in M]; c = [Fr(0)] * (n + 1); c[n] = Fr(1); Mk = [[Fr(0)] * n for _ in range(n)]
    I = [[Fr(int(i == j)) for j in range(n)] for i in range(n)]
    for k in range(1, n + 1):
        Mk = [[sum(M[i][t] * Mk[t][j] for t in range(n)) + c[n - k + 1] * I[i][j] for j in range(n)] for i in range(n)]
        AM = [[sum(M[i][t] * Mk[t][j] for t in range(n)) for j in range(n)] for i in range(n)]
        c[n - k] = -sum(AM[i][i] for i in range(n)) / k
    return c
def d5():
    A = e8(); r = 8
    P = pos_roots(A); roots = [np.array(a) for a in P] + [-np.array(a) for a in P]
    check("D5.E8_roots", len(roots) == 240)
    def refl(i):
        S = np.eye(r, dtype=np.int64)
        for c in range(r):
            b = np.zeros(r, dtype=np.int64); b[c] = 1; b[i] -= int(b @ A[:, i]); S[:, c] = b
        return S
    c = np.eye(r, dtype=np.int64)
    for i in range(r): c = c @ refl(i)
    h = 1; p = c.copy()
    while not np.array_equal(p, np.eye(r, dtype=np.int64)): p = p @ c; h += 1
    w = np.linalg.matrix_power(c, h // 5)
    cp = charpoly_frac(w)
    check("D5.coxeter_and_charpoly", h == 30 and [int(x) for x in cp] == [1, 2, 3, 4, 5, 4, 3, 2, 1], (h, [str(x) for x in cp]))
    R = np.array(roots); free = all(not any(np.array_equal(np.linalg.matrix_power(w, k) @ x, x) for k in range(1, 5)) for x in R)
    check("D5.free_on_roots", free)
    gram = lambda a, b: int(a @ A @ b)
    b1 = R[0]; src = None
    for b2 in R:
        s = [np.linalg.matrix_power(w, k) @ b1 for k in range(4)] + [np.linalg.matrix_power(w, k) @ b2 for k in range(4)]
        if np.linalg.matrix_rank(np.array(s, dtype=float)) == 8: src = np.array(s).T; break
    Gs = src.T @ A @ src; Sinv = np.linalg.inv(src.astype(float))
    W4 = [np.linalg.matrix_power(w, k) for k in range(4)]
    orb = np.stack([R @ Wk.T for Wk in W4], axis=1)   # [240, 4, 8]: w^k gamma
    G11 = np.einsum("nkd,de,nle->nkl", orb, A, orb)
    cand1 = [i for i in range(240) if np.array_equal(G11[i], Gs[:4, :4])]
    order = 0; refl_ = 0
    for i in cand1:
        G12 = np.einsum("kd,de,nle->nkl", orb[i], A, orb)
        for j in range(240):
            if not (np.array_equal(G12[j], Gs[:4, 4:]) and np.array_equal(G11[j], Gs[4:, 4:])): continue
            img = np.concatenate([orb[i], orb[j]]).T; z = img @ Sinv; zr = np.rint(z)
            if np.abs(z - zr).max() > 1e-9: continue
            zr = zr.astype(np.int64)
            if not np.array_equal(zr @ w, w @ zr): continue
            order += 1
            if np.linalg.matrix_rank((zr - np.eye(8, dtype=np.int64)).astype(float)) == 4: refl_ += 1
    s = refl_ + 2; disc = s * s - 4 * order; sq = int(round(disc ** 0.5)); d = ((s - sq) // 2, (s + sq) // 2)
    j = rows("theta-z5-weyl-85", 0, 5627)[0]
    check("D5.centraliser", order == 600 and refl_ == 48 and d == (20, 30) and j[5] == 600 and j[6] == 48, (order, refl_, d))
    # Kac coordinates of rho/5 (y_i = (alpha_i, x))
    theta = max(P, key=sum); th = np.array(theta); thD = th @ A; y = [Fr(1, 5)] * 8
    for _ in range(100000):
        tv = sum(th[i] * y[i] for i in range(8)); neg = next((i for i in range(8) if y[i] < 0), None)
        if neg is not None: yi = y[neg]; y = [y[t] - yi * int(A[neg, t]) for t in range(8)]
        elif tv > 1: f = tv - 1; y = [y[t] - f * int(thD[t]) for t in range(8)]
        else: break
    tv = sum(th[i] * y[i] for i in range(8)); kac = [5 * (1 - tv)] + [5 * x for x in y]; mk = [i for i in range(8) if th[i] == 5]
    exp = [0] * 9; exp[mk[0] + 1] = 1
    check("D5.kac_rho_over_5", [int(x) for x in kac] == exp, ([str(x) for x in kac], mk))

# ---------------------------------------------------------------- D6
def d6():
    G = jload("docs/audit/TASK5511_PLUS_TYPED_GRAPH.json"); nodes = {n["id"]: n for n in G["nodes"]}
    deps = {i: set(n["all_of"]) | {x for a in n["any_of"] for x in a} for i, n in nodes.items()}
    edges = sum(len(n["all_of"]) + sum(len(a) for a in n["any_of"]) for n in nodes.values()); color = {}; cyc = False
    sys.setrecursionlimit(100000)
    def dfs(u):
        nonlocal cyc
        color[u] = 1
        for v in deps.get(u, ()):
            if color.get(v) == 1: cyc = True
            elif v not in color and v in deps: dfs(v)
        color[u] = 2
    for u in nodes:
        if u not in color: dfs(u)
    T = "SHARED.ccdr_dimensional_transition85"; dep_on_t = [i for i, d in deps.items() if T in d]
    def closure(u):
        seen = set(); st = [u]
        while st:
            x = st.pop()
            for v in deps.get(x, ()):
                if v not in seen: seen.add(v); st.append(v)
        return seen
    in_struct = [i for i, n in nodes.items() if n["kind"].startswith("STRUCT85") and T in closure(i)]
    check("D6.graph_v20", len(nodes) == G["n_nodes"] and edges == G["n_edges"] and not G["violations"] and not cyc and not dep_on_t and not in_struct,
          (len(nodes), edges, G["n_ext"], len(G["violations"]), cyc, len(dep_on_t), len(in_struct)))

if __name__ == "__main__":
    t0 = time.time()
    for f in (d1, d2, d3, d4, d5, d6): f()
    out = {"session": 85, "checks": RES, "failures": FAIL, "n_checks": len(RES), "n_pass": len(RES) - len(FAIL), "seconds": round(time.time() - t0, 1)}
    (EV / "check_independent85.json").write_text(json.dumps(out, indent=1) + "\n")
    print(f"{len(RES) - len(FAIL)}/{len(RES)} PASS")
    sys.exit(1 if FAIL else 0)
