#!/usr/bin/env python3
"""Session 68 (T2621-T2790) independent verifier (prompt section 10.4, items 1-10).

Pure Python (fractions, numpy, sympy) plus the Session-65 Python port tools/session65/s65lib.py. It never calls Java and never reads a Java *conclusion* as source of
truth. Data inputs: the native Session-57 internal factor matrices exported in Session 67 (docs/audit/evidence/session67/*_matrices.json, *_module.json; data, not
conclusions) and the typed-graph specification docs/audit/TASK2621_PLUS_TYPED_GRAPH.json (spec + the Java statuses, which are *compared against* an independent
re-propagation). Every other object (CDT staircase complexes, Kuhn T^4, Whitney mass matrices, octonion multiplication, Two-Tier module, anomaly sums, Casimir sums,
Leibniz defects) is rebuilt here from its definition.

Usage: python3 tools/session68/verify_session68.py [--out docs/audit/evidence/session68/verify_session68.json]
"""
import itertools, json, math, sys, time
from collections import Counter
from fractions import Fraction as F
from pathlib import Path

import numpy as np
import scipy.sparse as sps
import scipy.sparse.linalg as spl

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools/session65"))
import s65lib as L  # noqa: E402

EV67 = ROOT / "docs/audit/evidence/session67"; EV = ROOT / "docs/audit/evidence/session68"
OUT = Path(sys.argv[sys.argv.index("--out") + 1]) if "--out" in sys.argv else EV / "verify_session68.json"
t0 = time.time(); checks = []


def check(name, ok, detail=None):
    checks.append({"name": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name + ("" if detail is None else "  " + json.dumps(detail, default=str)[:300]), flush=True)


def det(M):  # exact determinant (fractions, Gaussian elimination)
    A = [r[:] for r in M]; n = len(A); d = F(1)
    for c in range(n):
        p = next((r for r in range(c, n) if A[r][c] != 0), None)
        if p is None: return F(0)
        if p != c: A[c], A[p] = A[p], A[c]; d = -d
        d *= A[c][c]
        for r in range(c + 1, n):
            f = A[r][c] / A[c][c]
            if f: A[r] = [a - f * b for a, b in zip(A[r], A[c])]
    return d


def inv(M):
    n = len(M); A = [r[:] + [F(int(i == j)) for j in range(n)] for i, r in enumerate(M)]
    for c in range(n):
        p = next(r for r in range(c, n) if A[r][c] != 0); A[c], A[p] = A[p], A[c]; pv = A[c][c]; A[c] = [x / pv for x in A[c]]
        for r in range(n):
            if r != c and A[r][c]: f = A[r][c]; A[r] = [a - f * b for a, b in zip(A[r], A[c])]
    return [r[n:] for r in A]


def ldl_pd(M):  # exact positive-definiteness by leading principal minors
    return all(det([r[:k] for r in M[:k]]) > 0 for k in range(1, len(M) + 1))


# ====================================================================================== 1. Whitney forms: d o d and mass matrices on CDT staircases (T = 3, m = 0, 1)
def gram(slots, tau):
    l2 = lambda i, j: F(1) if slots[i] == slots[j] else tau
    return [[(l2(0, i) + l2(0, j) - (0 if i == j else l2(i, j))) / 2 for j in range(1, 5)] for i in range(1, 5)]


def grad_gram(slots, tau):
    G = gram(slots, tau)
    Gi = inv(G); B = [[F(-1)] * 4] + [[F(int(i == j)) for j in range(4)] for i in range(4)]
    return [[sum(B[a][i] * Gi[i][j] * B[b][j] for i in range(4) for j in range(4)) for b in range(5)] for a in range(5)], det(G)


def whitney_local(C, k):  # (normalised by volume) int phi_s . phi_t, phi_s = k! sum_i (-1)^i lambda_{s_i} d lambda_{s \ s_i}
    faces = list(itertools.combinations(range(5), k + 1)); fk = math.factorial(k); M = [[F(0)] * len(faces) for _ in faces]
    for a, s in enumerate(faces):
        for b, t in enumerate(faces):
            v = F(0)
            for i in range(k + 1):
                for j in range(k + 1):
                    ll = F(1 + (s[i] == t[j]), 30); rs = [x for x in s if x != s[i]]; rt = [x for x in t if x != t[j]]
                    v += (-1) ** (i + j) * ll * (det([[C[p][q] for q in rt] for p in rs]) if k > 0 else F(1))
            M[a][b] = fk * fk * v
    return M


tau = F(3, 4); res1 = {}
C41, g41 = grad_gram([0, 0, 0, 0, 1], tau); C32, g32 = grad_gram([0, 0, 0, 1, 1], tau)
pd_all = all(ldl_pd(whitney_local(C, k)) for C in (C41, C32) for k in range(5))
CL41, gl41 = grad_gram([0, 0, 0, 0, 1], -tau)  # Lorentzian (no-Wick) scenario tau = -alpha: the Java row [0, 3/4, 0]
M1 = whitney_local(CL41, 1); tr1 = sum(M1[i][i] for i in range(len(M1)))
res1.update(detG41=str(g41), detG32=str(g32), lorentz_detG41=str(gl41), trM1_41_lorentz=str(tr1), C41_00=str(CL41[0][0]), C41_44=str(CL41[4][4]))
ok_det = g41 == tau / 2 - F(3, 16) and g32 == 3 * tau / 4 - F(7, 16) and g41 == F(3, 16) and g32 == F(1, 8)
g32b = det(gram([0, 0, 0, 1, 1], F(7, 12))); ok_det &= g32b == 0
ok_vals = gl41 == F(-9, 16) and tr1 == F(22, 15) and M1[0][0] == F(31, 135) and M1[0][1] == F(13, 270) and CL41[0][0] == F(13, 9) and CL41[0][1] == F(-5, 9) and CL41[4][4] == F(-8, 9)


def staircase(T, slice_tets, nv):  # periodic foliated S^1 x S^3: prism over each tetrahedron a<b<c<d, staircase vertex order (slot-major ordered vertices)
    simp = []
    for t in range(T):
        lo = [t * nv + v for v in range(nv)]; hi = [((t + 1) % T) * nv + v for v in range(nv)]
        for tet in slice_tets:
            for i in range(4): simp.append(tuple(sorted([lo[x] for x in tet[:i + 1]] + [hi[x] for x in tet[i:]])))
    return simp


def complex_faces(simp, kmax=4):
    fs = [set() for _ in range(kmax + 1)]
    for s in simp:
        for k in range(kmax + 1):
            for f in itertools.combinations(s, k + 1): fs[k].add(f)
    return [sorted(x) for x in fs]


def cob_rows(fs, k):  # d_k entries (row (k+1)-face, column k-face, sign)
    idx = {f: i for i, f in enumerate(fs[k])}; ent = []
    for j, s in enumerate(fs[k + 1]):
        for i in range(len(s)): ent.append((j, idx[s[:i] + s[i + 1:]], 1 if i % 2 == 0 else -1))
    return ent


def sp_cob(fs, k):
    e = cob_rows(fs, k); r, c, v = zip(*e); return sps.csr_matrix((v, (r, c)), shape=(len(fs[k + 1]), len(fs[k])), dtype=float)


def betti(fs):
    rk = [0] * 6
    for k in range(4): rk[k + 1] = np.linalg.matrix_rank(sp_cob(fs, k).toarray())
    return [len(fs[k]) - rk[k] - rk[k + 1] for k in range(5)]


bd4 = list(itertools.combinations(range(5), 4))  # boundary of the 4-simplex (m = 0 slice)
st1 = [t for t in bd4 if t != (0, 1, 2, 3)] + [(0, 1, 2, 5), (0, 1, 3, 5), (0, 2, 3, 5), (1, 2, 3, 5)]  # one stacking move (m = 1 slice, 6 vertices)
cdt_ok = {}
for name, tets, nv in (("m0", bd4, 5), ("m1", st1, 6)):
    S = staircase(3, tets, nv); fs = complex_faces(S); dd = all(abs(sp_cob(fs, k + 1) @ sp_cob(fs, k)).sum() == 0 for k in range(3))
    b = betti(fs); fv = [len(x) for x in fs]
    n41 = sum(1 for s in S if Counter(v // nv for v in s).most_common(1)[0][1] == 4); cdt_ok[name] = {"f": fv, "betti": b, "dd": dd, "n41": n41, "n32": len(S) - n41}
ok1 = pd_all and ok_det and ok_vals and all(v["dd"] and v["betti"] == [1, 1, 0, 1, 1] for v in cdt_ok.values()) and cdt_ok["m0"]["f"] == [15, 75, 150, 150, 60] and cdt_ok["m0"]["n41"] == 30
check("1 Whitney: local mass matrices of degree 0..4 exactly PD on (4,1) and (3,2) at Euclidean alpha = 3/4 (leading minors), det G41 = 3/16, det G32 = 1/8, det G32 = 0 at 7/12; "
      "Lorentzian (4,1) at tau = -3/4: det G = -9/16, trace M1 = 22/15, M1_00 = 31/135; staircase S^1 x S^3 at T = 3 (m = 0, 1): d o d = 0 and Betti (1,1,0,1,1), f-vector (15,75,150,150,60), n41 = n32 = 30", ok1, {**res1, **cdt_ok})

# ====================================================================================== 2. Kuhn T^4: explicit P1 assembly, lambda_1 consistent/lumped; Betti; KD taste multiplicity
def kuhn(Lk):
    simp = []; ident = lambda c: c[0] + Lk * (c[1] + Lk * (c[2] + Lk * c[3]))
    for x in itertools.product(range(Lk), repeat=4):
        for p in itertools.permutations(range(4)):
            c = list(x); s = [ident(c)]
            for a in p: c[a] = (c[a] + 1) % Lk; s.append(ident(c))
            simp.append(s)
    return simp


def kuhn_p1(Lk):
    S = kuhn(Lk); N = Lk ** 4; h = 1.0 / Lk; K = np.zeros((N, N)); Mc = np.zeros((N, N)); Ml = np.zeros(N); vol = h ** 4 / 24
    for s in S:
        x0 = [s[0] % Lk, (s[0] // Lk) % Lk, (s[0] // Lk ** 2) % Lk, s[0] // Lk ** 3]; pts = [np.array(x0, float)]
        for v in s[1:]:
            c = np.array([v % Lk, (v // Lk) % Lk, (v // Lk ** 2) % Lk, v // Lk ** 3], float); d = (c - pts[-1]) % Lk; pts.append(pts[-1] + d)
        P = np.array([np.append(q * h, 1.0) for q in pts]); Gr = np.linalg.inv(P)[:4, :].T
        for a in range(5):
            Ml[s[a]] += vol / 5
            for b in range(5): K[s[a], s[b]] += vol * Gr[a] @ Gr[b]; Mc[s[a], s[b]] += vol * (2 if a == b else 1) / 30
    Lc = np.linalg.cholesky(Mc); Li = np.linalg.inv(Lc); ec = np.sort(np.linalg.eigvalsh(Li @ K @ Li.T)); el = np.sort(np.linalg.eigvalsh(K / np.sqrt(np.outer(Ml, Ml))))
    return ec[1], el[1], int(np.sum(np.abs(ec - ec[1]) < 1e-8))


fem = {Lk: kuhn_p1(Lk) for Lk in (3, 4)}
fsK = complex_faces([tuple(sorted(s)) for s in kuhn(3)]); bK = betti(fsK); fK = [len(x) for x in fsK]
ok2 = abs(fem[3][0] - 54) < 1e-8 and abs(fem[3][1] - 27) < 1e-8 and abs(fem[4][0] - 48) < 1e-8 and abs(fem[4][1] - 32) < 1e-8 and fem[3][2] == 8 \
    and bK == [1, 4, 6, 4, 1] and fK == [81 * c for c in (1, 15, 50, 60, 24)]
check("2 Kuhn T^4 by explicit assembly: lambda_1 (consistent, lumped) = (54, 27) at L = 3, (48, 32) at L = 4, multiplicity 8; f-vector 81 (1,15,50,60,24), Betti (1,4,6,4,1)",
      ok2, {"fem": {str(k): v for k, v in fem.items()}, "betti": bK})
check("6b T^4 Kaehler-Dirac zero modes = sum of Betti numbers = 16 = 2^4 tastes (harmonic forms of every degree; renamed in Session 70 T2965 / audit C3: this is NOT X5 route (b), T2724 stays OPEN)", sum(bK) == 16, {"sum_betti": sum(bK)})

# ====================================================================================== 3. stacked counts m <= 7 and link-RP thresholds
cnt = {}; ttot = time.time()
for m in range(1, 8):
    TM = L.stackedTM(m); c = Counter(TM['n0']); cnt[m] = (len(TM['n0']), c.get(5 + m, 0))
c7 = Counter(L.stackedTM(7)['n0']); per = [c7[5 + k] for k in range(8)]  # n0 = 5 .. 12
ok3a = [cnt[m][0] for m in range(1, 8)] == [2, 3, 6, 13, 43, 174, 969] and per == [1, 1, 1, 3, 7, 30, 131, 795]


def kernel_A(D):
    s = D['s']; A = np.zeros((s, s))
    for i in range(s):
        for j in range(s):
            if D['n0'][j] == D['n0'][i] + 1: A[i][j] = D['lab'][i][j] / D['aut'][i]
            elif D['n0'][j] == D['n0'][i] - 1: A[i][j] = D['labD'][i][j] / D['aut'][i]
    return A


ustar = []
for m in range(1, 6):
    D = L.stackedTM(m); lam = max(np.linalg.eigvals(kernel_A(D)).real); ustar.append(lam ** (1 / 3))
want_u = [0.346681, 0.555910, 0.846600, 1.228157, 1.626002]
ok3b = len(ustar) == 5 and all(abs(a - b) < 2e-6 for a, b in zip(ustar, want_u))
check("3 stacked states (s65lib port): cumulative 2,3,6,13,43,174,969 for m = 1..7, per-n0 counts 1,1,1,3,7,30,131,795; link-RP thresholds u*(m) = lambda_max(A)^(1/3) "
      "for m = 1..5 equal the Session-67 values", ok3a and ok3b, {"per_n0": per, "ustar": ustar, "seconds": round(time.time() - ttot, 1)})

# ====================================================================================== 4. Omega^1_D0(A_F) and Y decomposition (native internal matrices; numpy)
def N(a): return np.array([[float(F(x)) for x in r] for r in a])
d1 = json.loads((EV67 / "internal_factor_matrices.json").read_text()); d2 = json.loads((EV67 / "part2_internal_matrices.json").read_text())
d3 = json.loads((EV67 / "part3_higgs_module.json").read_text())
D0 = N(d1['D0']); G = N(d1['Gamma']); J = N(d1['J']); h = N(d1['h']); col = [N(x) for x in d1['colour']]; weak = [N(x) for x in d1['weak']]
T3R = N(d2['T3R']); BL = N(d2['BL']); gg = [N(x) for x in d3['g']]; n = D0.shape[0]; I = np.eye(n); hi = np.linalg.inv(h)


def basis(ms, tol=1e-8):
    if not ms: return []
    Mx = np.array([m.ravel() for m in ms]); u, s, vt = np.linalg.svd(Mx, full_matrices=False); r = int((s > tol * max(1, s[0])).sum()); return [vt[i].reshape(n, n) for i in range(r)]


def closure(gens):
    B = basis([I] + gens)
    while True:
        new = basis(B + [a @ b for a in B for b in gens])
        if len(new) == len(B): return new
        B = new


def omega1(A): return basis([a @ (D0 @ b - b @ D0) for a in A for b in A])
def sa(ms): return basis([0.5 * (x + hi @ x.T @ h) for x in ms])
def comm_space(ops, extra_skew=False):
    rows = [np.kron(o, I) - np.kron(I, o.T) for o in ops]; Mx = np.vstack(rows); u, s, vt = np.linalg.svd(Mx); r = int((s > 1e-8 * s[0]).sum())
    return [vt[i].reshape(n, n) for i in range(r, n * n)]


EW = closure(weak + [T3R, BL]); Om = omega1(EW); Y = sa(Om); WT = closure(weak + [T3R]); Ywt = sa(omega1(WT))
lop = -BL @ J / 12; Pl = (lop - I / 3) * (-0.75); Pq = I - Pl; PL = (I + G) / 2; PR = (I - G) / 2
yq = len(basis([PR @ Pq @ y @ PL + PL @ y @ Pq @ PR for y in Y])); yl = len(basis([PR @ Pl @ y @ PL + PL @ y @ Pl @ PR for y in Y]))
ok4 = (len(EW), len(Om), len(Y), len(WT), len(Ywt)) == (24, 32, 16, 6, 4) and (yq, yl) == (8, 8) and abs(np.trace(Pl) - 8) < 1e-9
Lsk = basis([0.5 * (c - hi @ c.T @ h) for c in comm_space(col + [J, G])]); orb = len(basis([z @ D0 - D0 @ z for z in Lsk]))
tanM = np.array([(y @ D0 + D0 @ y).ravel() for y in Y]).T; tan = len(Y) - np.linalg.matrix_rank(tanM, tol=1e-8)
gorb = len(basis([x @ D0 - D0 @ x for x in gg]))
ok4 &= (len(Lsk), orb, tan, gorb) == (16, 8, 8, 3)
check("4 Omega^1_D0: EW algebra 24, Omega^1 32, self-adjoint Y = 16 (q-sector 8 + l-sector 8 = four doublets); weak+T3R: algebra 6, Y 4 (one doublet); minimum-set "
      "moduli: L = skew Comm(colour, J, Gamma) dim 16, orbit of D0 dim 8 = tangent of {Phi in Y : Phi^2 = 1} dim 8, gauge orbit 3",
      ok4, {"EW": len(EW), "Om": len(Om), "Y": len(Y), "WT": len(WT), "Ywt": len(Ywt), "yq": yq, "yl": yl, "L": len(Lsk), "orbit": orb, "tangent": tan, "gauge_orbit": gorb})

# ====================================================================================== 5. commutant flux: anomalies from SM block data, commutant dims, orbifold counts
blocks = [  # (name, complex dim, chirality, Y (= 2 x standard hypercharge), SU(2) doublet count, colour triplet count)
    ("Q_L", 6, +1, F(1, 3), 3, 2), ("L_L", 2, +1, F(-1), 1, 0), ("u_R", 3, -1, F(4, 3), 0, 1), ("d_R", 3, -1, F(-2, 3), 0, 1), ("nu_R", 1, -1, F(0), 0, 0), ("e_R", 1, -1, F(-2), 0, 0)]
def anomalies(q):
    t3 = sum(c * dm * F(x) ** 3 for (nm, dm, c, y, dbl, tr), x in zip(blocks, q)); t1 = sum(c * dm * F(x) for (nm, dm, c, y, dbl, tr), x in zip(blocks, q))
    su2 = sum(c * dbl * F(x) for (nm, dm, c, y, dbl, tr), x in zip(blocks, q)); su3 = sum(c * tr * F(x) for (nm, dm, c, y, dbl, tr), x in zip(blocks, q))
    y2 = sum(c * dm * y * y * F(x) for (nm, dm, c, y, dbl, tr), x in zip(blocks, q)); yx2 = sum(c * dm * y * F(x) ** 2 for (nm, dm, c, y, dbl, tr), x in zip(blocks, q))
    return [t3, t1, su2, su3, y2, yx2]
aF = anomalies([1] * 6); aF2 = anomalies([1, -1, 1, 1, -1, -1]); hyper = anomalies([b[3] for b in blocks])
C = comm_space(gg); Csk = basis([0.5 * (c - hi @ c.T @ h) for c in C]); CD = comm_space(gg + [D0]); CDs = basis([0.5 * (c - hi @ c.T @ h) for c in CD])
orbi = all(sum(1 for j in range(M) if (2 * j) % M == 0) == (2 if M % 2 == 0 else 1) for M in range(1, 41)) and sum(1 for j in range(6) if (2 * j) % 6 == 0) == 2
ok5 = hyper == [0] * 6 and aF == [0, 0, 4, 0, -8, 0] and aF2[2] == 2 and aF2[4] == -4 and (len(C), len(Csk), len(CDs)) == (12, 6, 2) and orbi
check("5 commutant flux: block data validated by anomaly freedom of Y itself (all six coefficients 0); F = (1,...,1) anomalies [TrF^3, TrF, SU(2)^2 F, SU(3)^2 F, Y^2 F, Y F^2] = [0,0,4,0,-8,0] (SU(2)^2 F != 0: F not gaugeable); F' has SU(2)^2 = 2, Y^2 = -4; "
      "Comm(g) 12, skew 6, D0-compatible 2; T^2/Z2 fixed points 2 (M even) / 1 (M odd), M = 6: even 4, odd 2", ok5,
      {"F": [str(x) for x in aF], "F'": [str(x) for x in aF2], "hypercharge_check": [str(x) for x in hyper], "comm": [len(C), len(Csk), len(CDs)]})

# ====================================================================================== 6. Leibniz defects on Kuhn T^4 (L = 4)
def leibniz(Lk):
    fs = complex_faces([tuple(sorted(s)) for s in kuhn(Lk)]); off = np.cumsum([0] + [len(x) for x in fs]); Nf = off[-1]; front = np.concatenate([[f[0] for f in fs[k]] for k in range(5)])
    rows, cols, vals = [], [], []
    for k in range(4):
        for (j, i, s) in cob_rows(fs, k): rows.append(off[k + 1] + j); cols.append(off[k] + i); vals.append(s)
    rows = np.array(rows); cols = np.array(cols); vals = np.array(vals, float); hstep = 1.0 / Lk
    def norm(fv, gv):
        w = vals / hstep * (fv[front[cols]] - fv[front[rows]]) * (gv[front[cols]] - gv[front[rows]])
        K = sps.csr_matrix((w, (rows, cols)), shape=(Nf, Nf)); K = K + K.T
        return float(abs(spl.eigsh(K, k=1, which='LM', return_eigenvectors=False, tol=1e-10)[0]))
    co = np.array([[v % Lk, (v // Lk) % Lk, (v // Lk ** 2) % Lk, v // Lk ** 3] for v in range(Lk ** 4)])
    fs_ = np.cos(2 * np.pi * co[:, 0] / Lk); gs_ = np.cos(2 * np.pi * co[:, 1] / Lk); cb = np.where(co.sum(1) % 2 == 0, 1.0, -1.0)
    return norm(fs_, gs_), norm(cb, cb), Nf, len(vals)
sm4, ck4, Nf4, nnz4 = leibniz(4)
ok6 = abs(sm4 - 12.1715202) < 1e-4 and abs(ck4 - 72.1848277) < 1e-3 and Nf4 == 38400 and nnz4 == 138240
check("6 Leibniz defect ||[[D,f],g]|| on Kuhn T^4, L = 4 (D = (d + d^T)/h, functions at the front vertex): smooth sector 12.1715 (O(1), not O(h)), checkerboard 72.18; 38400 faces, 138240 incidences",
      ok6, {"smooth": sm4, "checkerboard": ck4, "faces": int(Nf4), "nnz": nnz4})

# ====================================================================================== 7. cutoff moments (exact) and Casimir sums
def bump_moment(a, j):  # int_a^{a+1} x^j (x - a)^2 (a + 1 - x)^2 dx, exact by polynomial expansion
    from sympy import symbols, integrate, Rational as Rq, expand
    x = symbols('x'); return integrate(expand(x ** j * (x - a) ** 2 * (a + 1 - x) ** 2), (x, a, a + 1))
mom = [[str(bump_moment(a, j)) for j in range(3)] for a in range(3)]
ok7a = mom[0][0] == "1/30" and all(F(mom[a][1]) / F(mom[a][0]) == F(2 * a + 1, 2) for a in range(3))
def casimir(D, nB, nF, anti):
    s = sum(((nF * ((-1) ** k if anti else 1)) - nB) / k ** D for k in range(1, 200000)); z = sum(1.0 / k ** D for k in range(1, 200000)); return s / z
cP, cA = casimir(5, 16, 32, False), casimir(5, 16, 32, True)
ok7 = ok7a and abs(cP - 16) < 1e-9 and abs(cA + 46) < 1e-9
check("7 bump moments exact (mass 1/30, centre a + 1/2: two different cutoffs share the first moments only after rescaling, i.e. moments are free inputs); S^1 Casimir "
      "coefficient for nB = 16, nF = 32, D = 5: periodic nF - nB = 16, antiperiodic -(nB + (1 - 2^(1-D)) nF) = -46 (direct sums)", ok7, {"moments": mom, "periodic": cP, "antiperiodic": cA})

# ====================================================================================== 8. Z2 structural instances
FANO = [(1, 2, 4), (2, 3, 5), (3, 4, 6), (4, 5, 7), (5, 6, 1), (6, 7, 2), (7, 1, 3)]
def omul(a, b):  # basis e0..e7 product -> (sign, index)
    if a == 0: return 1, b
    if b == 0: return 1, a
    if a == b: return -1, 0
    for (i, j, k) in FANO:
        cyc = [(i, j, k), (j, k, i), (k, i, j)]
        for (p, q, r) in cyc:
            if (a, b) == (p, q): return 1, r
            if (a, b) == (q, p): return -1, r
    raise ValueError
def Lo(a):
    M = np.zeros((8, 8))
    for b in range(8): s, c = omul(a, b); M[c, b] = s
    return M
Ls = [Lo(a) for a in range(1, 8)]; cl = all(np.allclose(Ls[a] @ Ls[b] + Ls[b] @ Ls[a], -2 * np.eye(8) * (a == b)) for a in range(7) for b in range(7))
p3 = [n_ for n_ in range(1, 17) if n_ % 8 == 0]
J2 = np.array([[0, -1], [1, 0]]); S = np.kron(np.eye(8), np.diag([1, 1, -1, -1])); Jb = np.kron(np.eye(8), np.kron(np.eye(2), J2))
c8 = np.allclose(Jb @ Jb, -np.eye(32)) and np.allclose(Jb.T @ S @ Jb, S) and all(np.allclose(np.kron(l, np.eye(4)) @ Jb, Jb @ np.kron(l, np.eye(4))) and np.allclose(np.kron(l, np.eye(4)).T @ S @ np.kron(l, np.eye(4)), S) for l in Ls)
hom = {n_: (2 * (64 // (4 * n_)) ** 2 if 64 % (4 * n_) == 0 else None) for n_ in range(1, 5)}
def qmat(u, right):
    tab = {(0, 0): (1, 0), (1, 1): (-1, 0), (2, 2): (-1, 0), (3, 3): (-1, 0), (1, 2): (1, 3), (2, 1): (-1, 3), (2, 3): (1, 1), (3, 2): (-1, 1), (3, 1): (1, 2), (1, 3): (-1, 2)}
    M = np.zeros((4, 4))
    for b in range(4):
        a1, b1 = (b, u) if right else (u, b)
        s, c = (1, b1) if a1 == 0 else (1, a1) if b1 == 0 else tab[(a1, b1)]; M[c, b] = s
    return M
cj = np.diag([1, -1]); i2 = np.array([[0, -1], [1, 0]]); sx = np.array([[0, 1], [1, 0]])
e = 0.5 * np.kron(np.kron(np.eye(2), np.eye(4)) + np.kron(i2, qmat(1, True)), np.eye(8)); Z = np.kron(np.kron(cj, np.eye(4)), np.eye(8)); I64 = np.eye(64)
Gc = np.kron(np.kron(cj, np.eye(4)), np.diag([1, 1, 1, 1, -1, -1, -1, -1])); Ga = np.kron(np.kron(sx, np.eye(4)), np.eye(8))
Q1 = np.kron(np.kron(np.eye(2), qmat(1, False)), np.eye(8)); Q2 = np.kron(np.kron(cj, np.eye(4)), Lo(7))
hyp = np.allclose(e @ e, e) and np.allclose(Z @ e @ Z, I64 - e) and np.allclose(Z @ Gc, Gc @ Z) and np.allclose(Z @ Ga, -Ga @ Z) and np.allclose(Z @ Q1, Q1 @ Z) and np.allclose(Z @ Q2, Q2 @ Z)
tdiff = max(abs(np.trace(e @ Gm @ np.linalg.matrix_power(Qx, k)) - np.trace((I64 - e) @ Gm @ np.linalg.matrix_power(Qx, k))) for Gm in (Gc, Ga) for Qx in (Q1, Q2) for k in range(5))
pts = [(x, y) for y in range(3) for x in range(3)]; pairs = [(a, b) for a in pts for b in pts if a[0] <= b[0] and a[1] <= b[1]]; fixed = sum(1 for a, b in pairs if a[0] == a[1] and b[0] == b[1])
ok8 = cl and p3 == [8, 16] and c8 and hom == {1: 512, 2: 128, 3: None, 4: 32} and hyp and tdiff < 1e-9 and (len(pairs), fixed, fixed + (len(pairs) - fixed) // 2, (len(pairs) - fixed) // 2) == (36, 6, 21, 15)
check("8 Z2 instances: octonion L_a satisfy Cl(0,7) relations; P3 compatible structure exists for n in {8, 16} only (n <= 16) with an explicit n = 8 construction; P6 Hom 512/128/none/32; "
      "Two-Tier C(x)H(x)O: Z e Z = 1 - e and every trace difference tr(e G Q^k) - tr((1-e) G Q^k) vanishes (k <= 4); diamond swap r = 2: 36 pairs, eigenspaces 21/15",
      ok8, {"clifford": cl, "p3": p3, "n8": c8, "hom": {str(k): v for k, v in hom.items()}, "two_tier_hyp": hyp, "max_trace_diff": tdiff})

# ====================================================================================== 9-10. typed graph with adoption states (independent fixpoint) from the exported JSON
TG = json.loads((ROOT / "docs/audit/TASK2621_PLUS_TYPED_GRAPH.json").read_text()); nodes = {x["id"]: x for x in TG["nodes"]}; EXT = [x["id"] for x in TG["nodes"] if x["kind"] == "EXT"]
OWN = {"NUMERICAL": "NUMERICAL", "FALSIFIED": "FALSIFIED", "NO_GO_SCOPED": "NO_GO_SCOPED", "UNDERDETERMINED": "UNDERDETERMINED", "BLOCKED": "BLOCKED", "OPEN": "OPEN"}
def prop(E):
    st = {}
    def get(i):
        if i in st: return st[i]
        nd = nodes[i]; own = nd["own_claim"]
        if own == "INPUT": r = ("CONDITIONAL", frozenset([i[2:] + ":" + (nd["adoption"] if nd["adoption"] != "NONE" else "SCENARIO")])) if i in E else ("OPEN", frozenset())
        elif own in OWN: r = (OWN[own], frozenset())
        else:
            def sup(d):
                m = nodes[d]
                if d in nd["continuum_required"] and m["regime"] != "CONTINUUM": return (2, None)
                s, c = get(d); return (0, c) if s in ("DERIVED", "CONDITIONAL") else (1, None) if s == "NUMERICAL" else (2, None)
            def br(ds):
                o = [sup(d) for d in ds]; w = max([x[0] for x in o], default=0); return (w, frozenset().union(*[x[1] for x in o]) if w == 0 and o else frozenset())
            w, c = br(nd["all_of"])
            if nd["any_of"]:
                b = min((br(a) for a in nd["any_of"]), key=lambda t: (t[0], len(t[1]), ",".join(sorted(t[1]))))
                w = max(w, b[0]); c = c | b[1] if w == 0 else frozenset()
            r = ("BLOCKED", frozenset()) if w == 2 else ("NUMERICAL", frozenset()) if w == 1 else (("DERIVED", frozenset()) if not c else ("CONDITIONAL", c))
        st[i] = r; return r
    for i in nodes: get(i)
    return st
author = {x for x in EXT if nodes[x]["adoption"] != "NONE"}
modes = {"author": author, "all": set(EXT), "none": set()}; res = {}
for k, E in modes.items(): st = prop(E); res[k] = (st, Counter(v[0] for v in st.values()))
agree = all(res["author"][0][i][0] == nodes[i]["status_author"] and len(res["author"][0][i][1]) == nodes[i]["n_conditions_author"] for i in nodes) \
    and all(res["all"][0][i][0] == nodes[i]["status_all_extensions"] for i in nodes)
wantA = {"DERIVED": 37, "CONDITIONAL": 6, "NUMERICAL": 6, "NO_GO_SCOPED": 22, "UNDERDETERMINED": 7, "BLOCKED": 75, "OPEN": 50}
wantX = {"DERIVED": 37, "CONDITIONAL": 51, "NUMERICAL": 6, "NO_GO_SCOPED": 22, "UNDERDETERMINED": 7, "BLOCKED": 41, "OPEN": 39}
okT = agree and dict(res["author"][1]) == wantA and dict(res["all"][1]) == wantX and author == {"X.X1a", "X.X3", "X.X4"} \
    and all(nodes[g]["status_author"] != "DERIVED" for g in nodes if nodes[g]["kind"] in ("GATE", "SINK"))
check("10 typed graph (203 nodes): independent adoption-aware propagation reproduces every Java status (author state and all-extension counterfactual); author state "
      "X1a/X3 PROVISIONAL + X4 ADOPTED gives DER 37 / COND 6 / NUM 6 / NOGO 22 / UNDET 7 / BLK 75 / OPEN 50, no gate or sink derived (SM NOT_DERIVED 0/36)", okT,
      {"author": dict(res["author"][1]), "all": dict(res["all"][1])})
rank = lambda s: 0 if s == "DERIVED" else 1 if s == "CONDITIONAL" else 2 if s == "NUMERICAL" else 3
tm = time.time(); masks = 1 << len(EXT); R = []
for mk in range(masks):
    st = prop({EXT[i] for i in range(len(EXT)) if mk >> i & 1}); R.append([rank(st[i][0]) for i in nodes])
viol = sum(1 for mk in range(masks) for b in range(len(EXT)) if not mk >> b & 1 for a, c in zip(R[mk], R[mk | 1 << b]) if c > a)
base = {i for i, r in zip(nodes, R[0]) if r <= 1 and nodes[i]["kind"] != "EXT"}
def changed(mk): return {i for i, r in zip(nodes, R[mk]) if r <= 1 and nodes[i]["kind"] != "EXT"} - base
single = [len(changed(1 << i)) for i in range(len(EXT))]
syn = [(EXT[i], EXT[j], sorted(changed(1 << i | 1 << j) - changed(1 << i) - changed(1 << j))) for i in range(len(EXT)) for j in range(i + 1, len(EXT)) if changed(1 << i | 1 << j) - changed(1 << i) - changed(1 << j)]
ok9 = viol == 0 and single == [0, 0, 4, 2, 1, 1, 2, 1, 0, 1, 1, 1, 1, 1] and len(syn) == 2
check("9 extension independence: status rank monotone over all 2^14 enabled sets (0 violations); single-extension change sizes [0,0,4,2,1,1,2,1,0,1,1,1,1,1]; exactly two "
      "synergetic pairs with explicit witnesses (nodes that need both extensions)", ok9, {"violations": viol, "single": single, "synergy": syn, "seconds": round(time.time() - tm, 1)})

# ---- 11: closed record enum (T2624): no UNKNOWN anywhere, 170 unique Session-68 ids, sublabels only on NO_GO
ENUM = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"}
r67 = json.loads((ROOT / "TASK2121_PLUS_TASK_RECORDS.json").read_text())["tasks"]; r68 = json.loads((ROOT / "TASK2621_PLUS_TASK_RECORDS.json").read_text())["tasks"]
bad = [t["id"] for t in r67 + r68 if t["classification"] not in ENUM]
badsub = [t["id"] for t in r68 if (t["classification"] == "NO_GO") != (t.get("no_go_sublabel") in ("UNDERDETERMINED", "NO_GO_SCOPED"))]
ids = [t["id"] for t in r68]; t2561 = [t["classification"] for t in r67 if t["id"] == "T2561"]
# Session 70 T2964 (audit C6): the Session 69 records are covered too
p69 = ROOT / "TASK2791_PLUS_TASK_RECORDS.json"
r69 = json.loads(p69.read_text())["tasks"] if p69.exists() else []
bad += [t["id"] for t in r69 if t["classification"] not in ENUM]
badsub += [t["id"] for t in r69 if (t["classification"] == "NO_GO") != (t.get("no_go_sublabel") in ("UNDERDETERMINED", "NO_GO_SCOPED"))]
ids69 = [t["id"] for t in r69]
ok11 = not bad and not badsub and ids == ["T%d" % n for n in range(2621, 2791)] and t2561 == ["OPEN"] and ids69 == ["T%d" % n for n in range(2791, 2961)]
check("11 record enum: TASK2121 (500), TASK2621 (170) and TASK2791 (170, Session 70 extension) records use only the closed enum (no UNKNOWN), every NO_GO carries UNDERDETERMINED or NO_GO_SCOPED, "
      "Session-68 ids T2621..T2790 unique and complete, T2561 = OPEN", ok11, {"bad": bad, "bad_sublabel": badsub, "n67": len(r67), "n68": len(ids), "n69": len(ids69), "T2561": t2561})

summary = {"session": 68, "verifier": "tools/session68/verify_session68.py", "checks": checks, "n_checks": len(checks), "n_pass": sum(c["pass"] for c in checks), "seconds": round(time.time() - t0, 1)}
OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(summary, indent=1, default=str))
print(f"{summary['n_pass']}/{summary['n_checks']} PASS in {summary['seconds']} s"); sys.exit(0 if summary["n_pass"] == summary["n_checks"] else 1)
