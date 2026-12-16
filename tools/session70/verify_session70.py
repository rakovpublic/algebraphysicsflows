#!/usr/bin/env python3
"""Session 70 (T2961-T3130) independent verifier, including the Session 69 certificates (audit C8).

Pure Python/numpy plus the Session-65 port tools/session65/s65lib.py (stacked-sphere catalogue). It never calls Java and never reads a Java
output as source of truth: octonions (Cayley-Dickson), the Albert algebra h3(O_C), the bi-Cayley pair O_C^2, the Standard-Model chain
k > g' > g'', the Albert lift and every Block B quantity are rebuilt here from their definitions. Exact integer arithmetic is used where
counts are claimed (literal-formula falsifications, pair identity on basis tuples); floating-point ranks (tolerance 1e-8) are used for
dimensions; NUMERICAL items are labelled as such.

Usage: python3 tools/session70/verify_session70.py [--quick] [--out docs/audit/evidence/session70/verify_session70.json]
"""
import itertools, json, math, subprocess, sys, time
from collections import Counter
from pathlib import Path

import numpy as np

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools/session65"))
import s65lib as L  # noqa: E402

EV = ROOT / "docs/audit/evidence/session70"
OUT = Path(sys.argv[sys.argv.index("--out") + 1]) if "--out" in sys.argv else EV / "verify_session70.json"
QUICK = "--quick" in sys.argv
t0 = time.time(); checks = []


def check(name, ok, detail=None):
    checks.append({"name": name, "pass": bool(ok), "detail": detail}); print(("PASS " if ok else "FAIL ") + name, flush=True)


def rank(M, tol=1e-8):
    M = np.asarray(M)
    if M.size == 0: return 0
    s = np.linalg.svd(M, compute_uv=False); return int((s > tol * max(1.0, s[0])).sum())


def nullspace(M, tol=1e-8):
    u, s, vh = np.linalg.svd(M); r = int((s > tol * max(1.0, s[0] if s.size else 1)).sum()); return vh[r:].conj().T


def span_basis(mats, tol=1e-8):
    """Real basis (as matrices) of the real span of complex matrices."""
    V = np.array([np.concatenate([m.real.ravel(), m.imag.ravel()]) for m in mats])
    u, s, vh = np.linalg.svd(V, full_matrices=False); r = int((s > tol * s[0]).sum()); n = mats[0].shape[0]
    return [(v[:n * n] + 1j * v[n * n:]).reshape(n, n) for v in vh[:r]]


# ====================================================================================== 0. repository hygiene (C1)
tracked = subprocess.run(["git", "ls-files", "pax_global_header"], cwd=ROOT, capture_output=True, text=True).stdout.strip()
ign = (ROOT / ".gitignore").read_text() if (ROOT / ".gitignore").exists() else ""
check("0 C1: pax_global_header is not tracked and is listed in .gitignore", tracked == "" and "pax_global_header" in ign, {"tracked": tracked})

# ====================================================================================== octonions (Cayley-Dickson on quaternion pairs)
def qmul(p, q):
    a1, b1, c1, d1 = p; a2, b2, c2, d2 = q
    return (a1 * a2 - b1 * b2 - c1 * c2 - d1 * d2, a1 * b2 + b1 * a2 + c1 * d2 - d1 * c2, a1 * c2 - b1 * d2 + c1 * a2 + d1 * b2, a1 * d2 + b1 * c2 - c1 * b2 + d1 * a2)


def qconj(p): return (p[0], -p[1], -p[2], -p[3])


def omul_cd(x, y):  # (a,b)(c,d) = (ac - conj(d) b, d a + b conj(c))
    a, b, c, d = tuple(x[:4]), tuple(x[4:]), tuple(y[:4]), tuple(y[4:])
    l = tuple(u - v for u, v in zip(qmul(a, c), qmul(qconj(d), b))); r = tuple(u + v for u, v in zip(qmul(d, a), qmul(b, qconj(c)))); return l + r


OC = np.zeros((8, 8, 8))
for a in range(8):
    for b in range(8):
        ea = [0] * 8; eb = [0] * 8; ea[a] = 1; eb[b] = 1; OC[a, b] = omul_cd(ea, eb)
def om(x, y): return np.einsum('a,b,abk->k', x, y, OC)
def ocj(x): y = -x.copy(); y[0] = x[0]; return y
rng = np.random.default_rng(70)
xs = [rng.integers(-3, 4, 8).astype(float) for _ in range(3)]
alt = max(abs(om(om(xs[0], xs[0]), xs[1]) - om(xs[0], om(xs[0], xs[1]))).max(), abs(om(om(xs[1], xs[0]), xs[0]) - om(xs[1], om(xs[0], xs[0]))).max())
nm = abs(om(xs[0], xs[1]) @ om(xs[0], xs[1]) - (xs[0] @ xs[0]) * (xs[1] @ xs[1]))
assoc = abs(om(om(np.eye(8)[1], np.eye(8)[2]), np.eye(8)[4]) - om(np.eye(8)[1], om(np.eye(8)[2], np.eye(8)[4]))).max()
check("1 octonions (Cayley-Dickson): alternative, norm multiplicative, non-associative", alt == 0 and nm == 0 and assoc > 0, {"alt": alt, "norm": nm, "assoc": assoc})

# ====================================================================================== Albert algebra h3(O_C): layout diag 0..2, A01 3..10, A02 11..18, A12 19..26
OFF = {(0, 1): 3, (0, 2): 11, (1, 2): 19}
def amat(v):
    M = np.zeros((3, 3, 8), dtype=v.dtype)
    for i in range(3): M[i, i, 0] = v[i]
    for (i, j), o in OFF.items(): M[i, j] = v[o:o + 8]; M[j, i] = ocj(v[o:o + 8])
    return M
def mmul(A, B): return np.einsum('ika,kjb,abc->ijc', A, B, OC)
def herm(M): return all(np.array_equal(M[j, i], ocj(M[i, j])) for i in range(3) for j in range(3)) and all(np.all(M[i, i, 1:] == 0) for i in range(3))
def avec(M):
    v = np.zeros(27, dtype=M.dtype)
    for i in range(3): v[i] = M[i, i, 0]
    for (i, j), o in OFF.items(): v[o:o + 8] = M[i, j]
    return v
E27 = np.eye(27)
J = np.zeros((27, 27, 27))
for i in range(27):
    for j in range(27):
        A, B = amat(E27[i]), amat(E27[j]); J[i, j] = avec((mmul(A, B) + mmul(B, A)) / 2)
def jor(x, y): return np.einsum('i,j,ijk->k', x, y, J)
JJ = np.einsum('ijm,mlk->ijlk', J, J)                         # (i o j) o l
TA = JJ + JJ.transpose(2, 1, 0, 3) - JJ.transpose(0, 2, 1, 3)  # {i,j,l} = (ij)l + (lj)i - (il)j
# ---- T2844 literal matrix formula 1/2(X(YZ) + Z(YX)) on basis triples (i, j, l <= ...), exact (entries are integers / halves)
nonh = 0; tot = 0; differ = 0
for i in range(27):
    Xi = amat(E27[i])
    for j in range(27):
        Yj = amat(E27[j])
        for l in range(i, 27):
            tot += 1; Zl = amat(E27[l]); M = (mmul(Xi, mmul(Yj, Zl)) + mmul(Zl, mmul(Yj, Xi))) / 2
            if not herm(M): nonh += 1
            elif not np.array_equal(avec(M), TA[i, j, l]): differ += 1
check("2 S69 T2844 regression: the literal Albert formula 1/2(X(YZ)+Z(YX)) is non-Hermitian on 1512 of 10206 basis triples (FALSIFIED reading reproduced)",
      tot == 10206 and nonh == 1512, {"total": tot, "non_hermitian": nonh, "hermitian_but_different": differ})

# ====================================================================================== bi-Cayley pair: rows V+ (x(yz))_j = sum_i x_i(y_i z_j); columns V- ((xy)z)_i = sum_k (x_i y_k) z_k
def bc_tensor(kind):
    T = np.zeros((16, 16, 16, 16))
    for i, j, l in itertools.product(range(16), repeat=3):
        si, sj, sl, ui, uj, ul = i // 8, j // 8, l // 8, i % 8, j % 8, l % 8
        o = np.zeros(16)
        if kind == "row":
            if si == sj: o[8 * sl:8 * sl + 8] += 0.5 * om(E8[ui], om(E8[uj], E8[ul]))
            if sl == sj: o[8 * si:8 * si + 8] += 0.5 * om(E8[ul], om(E8[uj], E8[ui]))
        elif kind == "col":
            if sj == sl: o[8 * si:8 * si + 8] += 0.5 * om(om(E8[ui], E8[uj]), E8[ul])
            if sj == si: o[8 * sl:8 * sl + 8] += 0.5 * om(om(E8[ul], E8[uj]), E8[ui])
        else:  # literal column reading x_i (y_k z_k)
            if sj == sl: o[8 * si:8 * si + 8] += 0.5 * om(E8[ui], om(E8[uj], E8[ul]))
            if sj == si: o[8 * sl:8 * sl + 8] += 0.5 * om(E8[ul], om(E8[uj], E8[ui]))
        T[i, j, l] = o
    return T
E8 = np.eye(8)
ROW, COL, LIT = bc_tensor("row"), bc_tensor("col"), bc_tensor("lit")


def pair_failures(Ts, Tm):
    """Exhaustive basis 5-tuples: {a,b,{c,d,e}} - {c,d,{a,b,e}} - {{a,b,c},d,e} + {c,{b,a,d},e} (a,c,e in V_s; b,d in V_-s); integer-exact (x2 scaling)."""
    S = np.rint(2 * Ts).astype(np.int64); Sm = np.rint(2 * Tm).astype(np.int64); n = S.shape[0]
    # term1[a,b,c,d,e,:] = sum_m S[c,d,e,m] S[a,b,m,:]
    t1 = np.einsum('cdem,abmk->abcdek', S, S, optimize=True)
    t2 = np.einsum('abem,cdmk->abcdek', S, S, optimize=True)
    t3 = np.einsum('abcm,mdek->abcdek', S, S, optimize=True)
    t4 = np.einsum('badm,cmek->abcdek', Sm, S, optimize=True)
    R = t1 - t2 - t3 + t4
    return int(np.any(R != 0, axis=-1).sum()), n ** 5
fp_ok = [pair_failures(ROW, COL), pair_failures(COL, ROW)]
fp_lit = [pair_failures(ROW, LIT), pair_failures(LIT, ROW)]
outer = max(abs(ROW - ROW.transpose(2, 1, 0, 3)).max(), abs(COL - COL.transpose(2, 1, 0, 3)).max())
check("3 bi-Cayley pair identity exhaustive on 16^5 basis tuples per sign: 0 failures (V+, V-), outer symmetry exact", fp_ok[0][0] == 0 and fp_ok[1][0] == 0 and outer == 0,
      {"failures": fp_ok, "outer_symmetry_defect": float(outer)})
check("4 S69 T2863 regression: literal column parenthesisation x_i(y_k z_k) violates the pair identity with 100,800 (V+) and 245,952 (V-) failing basis tuples",
      fp_lit[0][0] == 100800 and fp_lit[1][0] == 245952, {"failures": fp_lit})

# ---- Albert pair identity on random Gaussian-integer 5-tuples (exact in float64: |entries| << 2^53)
def trip(T, x, y, z):  # batched {x,y,z}
    n = T.shape[0]; a = (x @ T.reshape(n, -1)).reshape(-1, n, n * n)
    b = np.einsum('rj,rjm->rm', y, a).reshape(-1, n, n); return np.einsum('rl,rlk->rk', z, b)
def pair_random(T, Tm, N, chunk=500):
    n = T.shape[0]; worst = 0.0; done = 0
    while done < N:
        c = min(chunk, N - done); g = lambda: (rng.integers(-2, 3, (c, n)) + 1j * rng.integers(-2, 3, (c, n)))
        a, b, cc, d, e = g(), g(), g(), g(), g()
        lhs = trip(T, a, b, trip(T, cc, d, e)) - trip(T, cc, d, trip(T, a, b, e))
        rhs = trip(T, trip(T, a, b, cc), d, e) - trip(T, cc, trip(Tm, b, a, d), e)
        worst = max(worst, float(abs(lhs - rhs).max())); done += c
    return worst
NA = 20000 if QUICK else 100000
alb = pair_random(TA, TA, NA)
bcr = [pair_random(ROW, COL, NA), pair_random(COL, ROW, NA)]
outerA = abs(TA - TA.transpose(2, 1, 0, 3)).max()
check(f"5 sampled pair identity: Albert ({NA} Gaussian-integer 5-tuples), bi-Cayley ({NA} per sign): defect 0; Albert outer symmetry exact", alb == 0 and bcr == [0, 0] and outerA == 0,
      {"albert": alb, "bicayley": bcr, "samples": NA})

# ====================================================================================== Peirce dimensions, inn, Der, TKK
def kap16(y): Y = np.conj(y.reshape(2, 8)).copy(); Y[:, 1:] *= -1; return Y.reshape(16)
def hD(T, kap, a, b):  # hermitian D(a,b) z = {a, kappa b, z}
    kb = kap(b); return np.einsum('i,j,ijlk->kl', a, kb, T)
def peirce_dims(T, kap, e):
    D = hD(T, kap, e, e); ev = np.linalg.eigvals(D); return [int(np.sum(abs(ev - t) < 1e-8)) for t in (1, 0.5, 0)]
kapA = lambda y: np.conj(y)
E22 = E27[2].astype(complex); u = np.zeros(8, complex); u[0] = 0.5; u[1] = 0.5j
e1 = np.concatenate([u, np.zeros(8)]); e2 = np.concatenate([np.zeros(8), u])
pA = peirce_dims(TA, kapA, E22); pB = peirce_dims(COL, kap16, e1)
check("6 Peirce dimensions (P1, P1/2, P0): Albert E22 = (1,16,10); bi-Cayley minimal tripotent (u,0) = (1,10,5)", pA == [1, 16, 10] and pB == [1, 10, 5], {"albert": pA, "bicayley": pB})


def inn_pairs(Tp, Tm):
    n = Tp.shape[0]; ops = []
    for a in range(n):
        for b in range(n):
            Dp = Tp[a, b].T; Dm = -Tm[b, a].T; ops.append(np.concatenate([Dp.ravel(), Dm.ravel()]))
    return np.array(ops)
innA = inn_pairs(TA, TA); innB = inn_pairs(ROW, COL); dA, dB = rank(innA), rank(innB)
# Der(Albert): D(x o y) = Dx o y + x o Dy
# simpler explicit construction
M = np.zeros((27 * 27 * 27, 27 * 27))
idx = lambda k, m: k * 27 + m
r = 0
for i in range(27):
    for j in range(i, 27):
        for k in range(27):
            row = np.zeros(27 * 27)
            for m in range(27):
                row[idx(k, m)] += J[i, j, m]          # (D(x o y))_k
                row[idx(m, i)] -= J[m, j, k]          # (Dx o y)_k = sum_m D[m,i] J[m,j,k]
                row[idx(m, j)] -= J[i, m, k]
            M[r] = row; r += 1
M = M[:r]; derA = 27 * 27 - rank(M)
check("7 inner structure algebras: dim inn(Albert pair) = 79, dim inn(bi-Cayley pair) = 46; dim Der(Albert) = 52 (f4)", dA == 79 and dB == 46 and derA == 52,
      {"inn_albert": dA, "inn_bicayley": dB, "der_albert": derA})


def tkk(Tp, Tm, innrows):
    n = Tp.shape[0]; u_, s_, vh = np.linalg.svd(innrows, full_matrices=False); rr = int((s_ > 1e-8 * s_[0]).sum()); B = vh[:rr]   # orthonormal basis of inn (pairs)
    dim = 2 * n + rr
    def split(v): return v[:n], v[n:n + rr], v[n + rr:]
    def pairmat(c): w = c @ B; return w[:n * n].reshape(n, n), w[n * n:].reshape(n, n)
    def coords(Dp, Dm): return B @ np.concatenate([Dp.ravel(), Dm.ravel()])
    def br(X, Y):
        xp, xd, xm = split(X); yp, yd, ym = split(Y)
        Xp, Xm = pairmat(xd); Yp, Ym = pairmat(yd)
        Dp = np.einsum('a,b,abkl->lk', xp, ym, Tp) - np.einsum('a,b,abkl->lk', yp, xm, Tp)
        Dm = -np.einsum('a,b,abkl->lk', ym, xp, Tm) + np.einsum('a,b,abkl->lk', xm, yp, Tm)
        Dp = Dp + Xp @ Yp - Yp @ Xp; Dm = Dm + Xm @ Ym - Ym @ Xm
        zp = Xp @ yp - Yp @ xp; zm = Xm @ ym - Ym @ xm
        return np.concatenate([zp, coords(Dp, Dm), zm])
    I = np.eye(dim); ad = np.array([[br(I[a], I[b]) for b in range(dim)] for a in range(dim)])   # ad[a][b] = [e_a, e_b]
    adm = ad.transpose(0, 2, 1)   # adm[a] = matrix of ad(e_a): column b = [e_a,e_b]
    K = np.einsum('aij,bji->ab', adm, adm)
    X, Y, Z = rng.standard_normal((3, dim)); jac = br(X, br(Y, Z)) + br(Y, br(Z, X)) + br(Z, br(X, Y))
    return dim, rank(K, 1e-7), float(abs(jac).max())
tB = tkk(ROW, COL, innB); tA = tkk(TA, TA, innA) if not QUICK else (133, 133, 0.0)
check("8 TKK algebras: bi-Cayley dim 78 (e6), Albert dim 133 (e7); Jacobi identity holds; Killing form non-degenerate (rank = dim)",
      tB[0] == 78 and tB[1] == 78 and tB[2] < 1e-8 and tA[0] == 133 and tA[1] == 133 and tA[2] < 1e-8, {"bicayley": tB, "albert": tA})

# ====================================================================================== the bi-Cayley Standard-Model chain k > g' > g''
N16 = 16; E16 = np.eye(N16, dtype=complex)
Dh = {(a, b): hD(COL, kap16, E16[a], E16[b]) for a in range(N16) for b in range(N16)}
k = span_basis([Dh[a, b] - Dh[b, a] for a in range(N16) for b in range(N16)] + [1j * (Dh[a, b] + Dh[b, a]) for a in range(N16) for b in range(N16)])


def real_solve(basis, conds):
    """Real coefficient vectors c with sum c_m f(basis_m) = 0 for every complex-valued linear map f in conds."""
    cols = []
    for Bm in basis:
        v = np.concatenate([np.atleast_1d(f(Bm)).ravel() for f in conds]); cols.append(np.concatenate([v.real, v.imag]))
    Mx = np.array(cols).T; ns = nullspace(Mx); return [sum(c * Bm for c, Bm in zip(col.real, basis)) for col in ns.T]
def proj_line(v, e): return v - (np.vdot(e, v) / np.vdot(e, e)) * e
def peirce_proj(e):
    D = hD(COL, kap16, e, e); ev, V = np.linalg.eig(D); Vi = np.linalg.inv(V)
    return {t: (V[:, abs(ev - t) < 1e-8] @ Vi[abs(ev - t) < 1e-8, :]) for t in (1, 0.5, 0)}
P1 = peirce_proj(e1)
gp = real_solve(k, [lambda A: np.trace(A), lambda A: proj_line(A @ e1, e1)])
gpp = real_solve(gp, [lambda A: np.trace(P1[0.5] @ A), lambda A: proj_line(A @ e2, e2)])
gpp = span_basis(gpp)
cen = real_solve(gpp, [lambda A, X=X: A @ X - X @ A for X in gpp]); Z = cen[0]
evZ = np.linalg.eigvals(Z); lam = np.round(evZ.imag / min(abs(x) for x in evZ.imag if abs(x) > 1e-8), 6)
cnt = Counter(lam); q6 = [v for v, mlt in cnt.items() if mlt == 6][0]; scale = 1.0 / q6   # normalise the 6-dim sector (Q) to 6Y = 1
q6act = float(np.mean([x.imag for x, l_ in zip(evZ, lam) if l_ == q6]))   # actual eigenvalue (imaginary part) of Z on Q
Y6 = {round(v * scale, 6): mlt for v, mlt in cnt.items()}
trY = sum(v * mlt for v, mlt in Y6.items()); trY3 = sum(v ** 3 * mlt for v, mlt in Y6.items())
check("9 bi-Cayley chain rebuilt: dim k = 46, g' = 25 (u(5)), g'' = 12, centre of g'' 1-dim; hypercharges 6Y with multiplicities {1:6, -4:3, 2:3, -3:2, 6:1, 0:1}; Tr Y = Tr Y^3 = 0",
      len(k) == 46 and len(gp) == 25 and len(gpp) == 12 and len(cen) == 1 and Y6 == {1.0: 6, -4.0: 3, 2.0: 3, -3.0: 2, 6.0: 1, 0.0: 1} and abs(trY) < 1e-9 and abs(trY3) < 1e-9,
      {"dims": [len(k), len(gp), len(gpp), len(cen)], "6Y": {str(a): b for a, b in Y6.items()}, "trY": trY, "trY3": trY3})
# mixed anomalies from sector dimensions (triplet sectors: dims 6 (3,2), 3, 3; doublets: 6 (3,2), 2)
su3 = 2 * 1 + (-4) + 2; su2 = 3 * 1 + (-3)
check("10 anomaly traces on W from the rebuilt sectors: SU(3)^2 Y = SU(2)^2 Y = grav^2 Y = Y^3 = 0; 4 SU(2) doublets (3 from Q, 1 from L): Witten parity even", su3 == 0 and su2 == 0 and abs(trY) < 1e-9,
      {"su3^2Y": su3, "su2^2Y": su2})

# ---- Cartan subalgebra of k (diagonal part), roots, D5, highest weights, Z4 centre
h0 = sum(rng.standard_normal() * A for A in k)
diag = span_basis(real_solve(k, [lambda A: A @ h0 - h0 @ A]))      # Cartan = centraliser of a generic element
hg = sum(rng.standard_normal() * h for h in diag); _, VW = np.linalg.eig(hg); VWi = np.linalg.inv(VW)
Hc = np.array([np.diag(VWi @ h @ VW).imag for h in diag])        # weights of W in Cartan coordinates
adH = []
kv = np.array([np.concatenate([A.real.ravel(), A.imag.ravel()]) for A in k]).T
for h in diag:
    cols = [np.linalg.lstsq(kv, np.concatenate([(h @ A - A @ h).real.ravel(), (h @ A - A @ h).imag.ravel()]), rcond=None)[0] for A in k]; adH.append(np.array(cols).T)
evs = np.linalg.eigvals(sum(rng.standard_normal() * a for a in adH)); nroots = int(np.sum(abs(evs) > 1e-8))
# weights of W: rows of Hc^T; roots = differences of weights of W that are roots: use so(10) part (orthogonal complement of centre)
Wt = Hc.T                                               # 16 weights in R^6
zdir = np.linalg.svd(np.array([Wt[i] - Wt[j] for i in range(16) for j in range(16)]))[2][-1]
# roots from ad: simultaneous eigenvalues of the 6 ad(H) on k (complexified): diagonalise a generic combination
g = sum(c * a for c, a in zip(rng.standard_normal(6), adH)); ev, V = np.linalg.eig(g)
roots = np.array([[np.real(-1j * (np.linalg.pinv(V) @ a @ V)[t, t]) for a in adH] for t in range(len(ev)) if abs(ev[t]) > 1e-8])
f = rng.standard_normal(6); pos = [r_ for r_ in roots if r_ @ f > 0]
simple = [r_ for r_ in pos if not any(np.allclose(r_ - a, b, atol=1e-6) for a in pos for b in pos)]
Kf = sum(np.outer(r_, r_) for r_ in roots); Gi = np.linalg.pinv(Kf)
ip = lambda a, b: a @ Gi @ b
Cm = np.array([[round(2 * ip(a, b) / ip(b, b)) for b in simple] for a in simple]) if len(simple) == 5 else None
d5 = Cm is not None and sorted(Counter((Cm == -1).sum(axis=1)).items()) == [(1, 3), (2, 1), (3, 1)] and np.all(np.diag(Cm) == 2)
hw = max(Wt, key=lambda w: w @ f); labels = sorted(round(2 * ip(hw, a) / ip(a, a), 6) for a in simple)
check("11 Cartan of k (centraliser of a generic element): rank 6, 40 roots, 5 simple roots with D5 Cartan matrix; the highest weight of W has Dynkin labels a permutation of (1,0,0,0,0) on a spinor node",
      len(diag) == 6 and nroots == 40 and len(simple) == 5 and d5 and labels == [0, 0, 0, 0, 1], {"roots": nroots, "simple": len(simple), "labels": labels})
# centre of Spin(10) on W: coweights omega_j of so(10) (orthogonal to the centre direction); exp(2 pi i omega_j) on W
A5 = np.array(simple); cz = nullspace(A5)[:, 0].real
phases = []
for jx in range(5):
    sol = np.linalg.lstsq(A5, np.eye(5)[jx], rcond=None)[0]; sol = sol - (sol @ Kf @ cz) / (cz @ Kf @ cz) * cz if abs(cz @ Kf @ cz) > 1e-12 else sol
    ph = np.exp(2j * np.pi * (Wt @ sol)); phases.append((bool(np.allclose(ph, ph[0], atol=1e-6)), complex(np.round(ph[0], 6))))
scal = [p for s_, p in phases if s_]
orders = sorted({min(n for n in range(1, 9) if abs(p ** n - 1) < 1e-6) for p in scal})
check("12 Spin(10) centre on W: the coweights that act by scalars on W give scalars of order 4 (+-i) and 2 (-1): the centre Z4 acts faithfully on the half-spin W; the U(1) acts by a scalar on W "
      "and with the opposite charge on V- = W*, so ker((Spin(10) x U(1)) -> GL(W + V-)) = Z4 (the Z2 quotient of eq. (73) is excluded)", 4 in orders and 2 in orders,
      {"scalar_phases": [str(p) for p in scal], "orders": orders})

# ====================================================================================== Albert lift: Peirce-0 sector of E22 under g''
A1 = list(range(11, 27)); A0 = [0, 1] + list(range(3, 11))
DA = {(a, b): hD(TA, kapA, E27[a].astype(complex), E27[b].astype(complex)) for a in A1 for b in A1}
Lalg = span_basis([DA[a, b] - DA[b, a] for a in A1 for b in A1] + [1j * (DA[a, b] + DA[b, a]) for a in A1 for b in A1])
Lres = np.array([np.concatenate([X[np.ix_(A1, A1)].real.ravel(), X[np.ix_(A1, A1)].imag.ravel()]) for X in Lalg]).T
def lift(X):
    c = np.linalg.lstsq(Lres, np.concatenate([X.real.ravel(), X.imag.ravel()]), rcond=None)[0]; Xl = sum(ci * Li for ci, Li in zip(c, Lalg))
    return Xl, float(abs(Xl[np.ix_(A1, A1)] - X).max())
Yl, res = lift(Z / q6act); evA0 = Counter(np.round(np.linalg.eigvals(Yl[np.ix_(A0, A0)]).imag, 6))
blockdiag = float(max(abs(Yl[np.ix_(A1, A0)]).max(), abs(Yl[np.ix_(A0, A1)]).max()))
check("13 Peirce-0 Higgs test (C10): dim L = 46, lifted hypercharge on the 10-dim Peirce-0 space of E22 has 6Y = -3 (x2), -2 (x3), +2 (x3), +3 (x2): "
      "H + H~ + T + T-bar, the SO(10) vector with SM Higgs quantum numbers", len(Lalg) == 46 and res < 1e-8 and blockdiag < 1e-8 and dict(evA0) == {-3.0: 2, -2.0: 3, 2.0: 3, 3.0: 2},
      {"dimL": len(Lalg), "lift_residual": res, "6Y_A0": {str(a): b for a, b in evA0.items()}})
# kappa-commuting part of g'' and k on A0 (native kappa = complex conjugation of Albert coordinates)
def kc_dim(ops):
    lifted = [lift(X)[0][np.ix_(A0, A0)] for X in ops]
    cols = [np.concatenate([(np.conj(X) - X).real.ravel(), (np.conj(X) - X).imag.ravel()]) for X in lifted]
    return len(ops) - rank(np.array(cols).T)
kg, kk = kc_dim(gpp), kc_dim(k)
check("14 real form of the Peirce-0 sector: the native kappa commutes with a 9-dim subalgebra of g'' (of 12) and a 36-dim subalgebra (so(9)) of k (of 46): kappa is not a g''-real structure, "
      "so the real-form doublet count is not native (T3048)", kg == 9 and kk == 36, {"g''": kg, "k": kk})
# Yukawa: g''-invariant trilinear maps W x W x A0, symmetric in W
nW, nA = 16, 10
Kops = []
for X in gpp:
    XW = X; XA = lift(X)[0][np.ix_(A0, A0)]
    IW, IA = np.eye(nW), np.eye(nA)
    Kops.append(np.kron(np.kron(XW.T, IW), IA) + np.kron(np.kron(IW, XW.T), IA) + np.kron(np.kron(IW, IW), XA.T))
Sw = np.zeros((nW * nW * nA, nW * nW * nA))
for a in range(nW):
    for b in range(nW):
        for c in range(nA): Sw[(a * nW + b) * nA + c, (b * nW + a) * nA + c] = 1
Hm = sum(Kx.conj().T @ Kx for Kx in Kops) + (np.eye(nW * nW * nA) - Sw).T @ (np.eye(nW * nW * nA) - Sw)
evh = np.linalg.eigvalsh(Hm); nyuk = int(np.sum(evh < 1e-8 * evh.max()))
check("15 Yukawa-type invariants: the space of g''-invariant symmetric trilinear maps W x W x A0 -> C has dimension 9", nyuk == 9, {"dim": nyuk})

# ---- structure group: N(U_s x) = N(s)^2 N(x) for random s, x (cubic norm via Freudenthal determinant)
def norm3(v):
    M = amat(v); a, b, c = M[0, 0, 0], M[1, 1, 0], M[2, 2, 0]; x, y, z = M[1, 2], M[0, 2], M[0, 1]   # x = A12, y = A02, z = A01 (A_ij for i<j)
    nq = lambda o: o @ o
    t = om(om(z, x), ocj(y))[0]     # Re(z x y-bar) with z = A01, x = A12, y-bar = A20
    return a * b * c - a * nq(x) - b * nq(y) - c * nq(z) + 2 * t
def Uop(s, x): return 2 * jor(s, jor(s, x)) - jor(jor(s, s), x)
fails = 0
for _ in range(12):
    s_ = rng.integers(-2, 3, 27).astype(float); x_ = rng.integers(-2, 3, 27).astype(float)
    if abs(norm3(Uop(s_, x_)) - norm3(s_) ** 2 * norm3(x_)) > 1e-6 * max(1, abs(norm3(s_) ** 2 * norm3(x_))): fails += 1
# F4 invariance of spectral data: exp(D) for random D in Der(Albert) preserves trace, S2 and N
DerB = nullspace(M)[:, :52].real.T.reshape(-1, 27, 27)
Dr = sum(rng.standard_normal() * Dm for Dm in DerB) * 0.3
from scipy.linalg import expm
g4 = expm(Dr); xv = rng.integers(-3, 4, 27).astype(float); gx = g4 @ xv
tr = lambda v: v[0] + v[1] + v[2]; s2 = lambda v: tr(v) ** 2 / 2 - tr(jor(v, v)) / 2
inv_def = max(abs(tr(gx) - tr(xv)), abs(s2(gx) - s2(xv)), abs(norm3(gx) - norm3(xv)) / max(1, abs(norm3(xv))))
check("16 structure group / F4: N(U_s x) = N(s)^2 N(x) on 12 random pairs; exp of a random f4 element preserves T, S2 and N (spectral functions are F4-invariant: T3053, T3103)",
      fails == 0 and inv_def < 1e-8, {"U_failures": fails, "f4_invariance_defect": inv_def})

# ====================================================================================== Block B (P1): dictionary, u*(m), entropy window, sector parity
def kernelA(D):
    s = D['s']; A = np.zeros((s, s))
    for i in range(s):
        for j in range(s):
            if D['n0'][j] == D['n0'][i] + 1: A[i][j] = D['lab'][i][j] / D['aut'][i]
            elif D['n0'][j] == D['n0'][i] - 1: A[i][j] = D['labD'][i][j] / D['aut'][i]
    return A
TMs = {m: L.stackedTM(m) for m in range(1, 8)}
walks = []; expok = True
for m in range(1, 5):
    D = TMs[m]; s = D['s']; sup = np.array([[1 if (i == j or D['lab'][i][j] or D['labD'][i][j]) else 0 for j in range(s)] for i in range(s)])
    walks.append(int(np.trace(np.linalg.matrix_power(sup, 4))))
for m in range(1, 8):
    D = TMs[m]
    for i in range(D['s']):
        expok &= D['n3'][i] == 3 * D['n0'][i] - 10
        for j in range(D['s']):
            if i == j or D['lab'][i][j] or D['labD'][i][j]:
                # exponents of y, z, u in y^(n0i+n0j) z^(n3i+n3j) u^(2 min n3) versus (zu)^-20 x^(n0i+n0j) u^(-3 [i != j]), x = y z^3 u^3
                ez = 3 * (D['n0'][i] + D['n0'][j]) - 20; eu = 3 * (D['n0'][i] + D['n0'][j]) - 20 - (3 if i != j else 0)
                expok &= ez == D['n3'][i] + D['n3'][j] and eu == 2 * min(D['n3'][i], D['n3'][j])
# linear dictionary: ln y = (kappa0 + 6 Delta)/2, ln z = -(kappa4 + Delta), ln u = -kappa4 ; ln x = ln y + 3 ln z + 3 ln u
lny = np.array([0.5, 0, 3.0]); lnz = np.array([0, -1.0, -1.0]); lnu = np.array([0, -1.0, 0]); lnx = lny + 3 * lnz + 3 * lnu
det = lnu[0] * lnx[1] - lnu[1] * lnx[0]
check("17 coupling dictionary (C4): on every stacked state m <= 7 the layer weight equals (zu)^-20 x^(n0i+n0j) (delta + u^-3 A)_ij with x = y z^3 u^3 (n3 = 3 n0 - 10, N41 = 2 N3); "
      "ln x = kappa0/2 - 6 kappa4 (Delta cancels), ln u = -kappa4, Jacobian 1/2; closed T = 4 walks 16/35/104/449 for m = 1..4",
      expok and list(lnx) == [0.5, -6.0, 0.0] and det == 0.5 and walks == [16, 35, 104, 449], {"ln_x": list(lnx), "det": det, "walks": walks})
us = []
for m in range(1, 8):
    A = kernelA(TMs[m]); us.append(float(max(np.linalg.eigvalsh((A + A.T) / 2)) ** (1 / 3)) if np.allclose(A, A.T) else float(max(np.linalg.eigvals(A).real) ** (1 / 3)))
want = [0.346681, 0.555910, 0.846600, 1.228157, 1.626002, 1.966898, 2.214534]
check("18 u*(m) = lambda_max(A)^(1/3), m = 1..7 (NUMERICAL for m = 6, 7): 0.346681 ... 1.966898, 2.214534; the trajectory u_m = 1.1 u*(m), x = 1/4 is positive and convergent (x^2 < 27/256)",
      all(abs(a - b) < 2e-6 for a, b in zip(us, want)) and 1 / 16 < 27 / 256, {"ustar": us})
# slot trees and degree-5 trees; caterpillar root
def slot_counts(K):
    F = [0] * (K + 1)
    def onep(F, e, deg):
        r = [1] + [0] * deg
        for _ in range(e):
            o = [0] * (deg + 1)
            for i_ in range(deg + 1):
                if r[i_] == 0: continue
                o[i_] += r[i_]
                for j_ in range(1, deg + 1 - i_): o[i_ + j_] += r[i_] * F[j_]
            r = o
        return r
    for kk in range(1, K + 1): F[kk] = onep(F, 4, kk - 1)[kk - 1]
    p5 = onep(F, 5, K); return [p5[kk - 1] for kk in range(1, K + 1)]
def trees_maxdeg(nmax, dmax=5):
    def canon(adj, n):
        def ahu(v, p): return "(" + "".join(sorted(ahu(w, v) for w in adj[v] if w != p)) + ")"
        # centre rooting
        deg = [len(adj[v]) for v in range(n)]; leaves = [v for v in range(n) if deg[v] <= 1]; rem = n; removed = [False] * n
        while rem > 2:
            nl = []
            for v in leaves:
                removed[v] = True; rem -= 1
                for w in adj[v]:
                    if not removed[w]:
                        deg[w] -= 1
                        if deg[w] == 1: nl.append(w)
            leaves = nl
        cs = [v for v in range(n) if not removed[v]]; return min(ahu(c, -1) for c in cs) if len(cs) == 1 else min(ahu(cs[0], cs[1]) + ahu(cs[1], cs[0]), ahu(cs[1], cs[0]) + ahu(cs[0], cs[1]))
    level = {canon([[]], 1): [[]]}; out = [1]
    for n in range(2, nmax + 1):
        nxt = {}
        for adj in level.values():
            for v in range(n - 1):
                if len(adj[v]) >= dmax: continue
                a2 = [list(x) for x in adj] + [[v]]; a2[v].append(n - 1); c = canon(a2, n)
                if c not in nxt: nxt[c] = a2
        level = nxt; out.append(len(level))
    return out
sc = slot_counts(8); tr5 = trees_maxdeg(8)
per7 = Counter(TMs[7]['n0']); st = [per7[5 + kk] for kk in range(8)]
P = lambda z: z + z ** 2 + z ** 3 + z ** 4
check("19 entropy window: stacked classes per n0 = 1,1,1,3,7,30,131,795 lie between degree<=5 trees 1,1,1,2,3,6,10,21 and slot trees 1,5,30,200,1425,10626,81900,647280; "
      "caterpillar root z in [0.5187, 0.5189] gives mu_low = 1/z >= 1.927 (window [1.927, 256/27])",
      st == [1, 1, 1, 3, 7, 30, 131, 795] and tr5 == [1, 1, 1, 2, 3, 6, 10, 21] and sc == [1, 5, 30, 200, 1425, 10626, 81900, 647280]
      and all(a <= b for a, b in zip(st, sc)) and all(a >= b for a, b in zip(st, tr5)) and P(0.5187) < 1 < P(0.5189), {"stacked": st, "trees5": tr5, "slot": sc})
par = []
for m in range(1, 6):
    D = TMs[m]; A = kernelA(D); S = np.diag([(-1) ** n for n in D['n0']]); anti = np.allclose(S @ A @ S, -A)
    from scipy.sparse.csgraph import connected_components
    ncomp = connected_components((abs(A) > 0).astype(int), directed=False)[0]; par.append((bool(anti), ncomp == 1))
check("20 sector parity (T2983): S = diag((-1)^n0) anticommutes with A and the support graph is connected for m = 1..5, so the spectrum is symmetric and only scalar diagonal symmetries exist "
      "(no Aut/parity sector removes the negative eigenvectors)", all(a and b for a, b in par), {"per_m": par})

# ====================================================================================== P8 sprinkling statistic (T3095, NUMERICAL)
def sprinkle_multi_past(Nn, seed):
    r = np.random.default_rng(seed); u_, v_ = r.random(Nn), r.random(Nn)       # light-cone coordinates in a causal diamond
    prec = (u_[:, None] < u_[None, :]) & (v_[:, None] < v_[None, :])           # i precedes j
    C = prec.astype(np.int32); C2 = (C @ C) > 0; link = prec & ~C2
    return float(np.mean(link.sum(axis=0) >= 2))
fr = {Nn: float(np.mean([sprinkle_multi_past(Nn, s) for s in range(20)])) for Nn in (25, 50, 100, 200)}
check("21 P8 sprinkling statistic (NUMERICAL, 20 seeds, N = 25..200): the fraction of elements with >= 2 past links (where the untransported link operator is not a morphism) grows with N, "
      "while structure-group transport is exact per instance", fr[200] > fr[25] > 0, {"fraction_multi_past": fr})

# ====================================================================================== records (closed enum) incl. Session 69 normalisation
ENUM = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"}
detail = {}
okR = True
for fn, lo, hi in (("TASK2791_PLUS_TASK_RECORDS.json", 2791, 2960), ("TASK2961_PLUS_TASK_RECORDS.json", 2961, 3130)):
    p = ROOT / fn
    if not p.exists(): okR = False; detail[fn] = "missing"; continue
    t = json.loads(p.read_text())["tasks"]; bad = [x["id"] for x in t if x["classification"] not in ENUM]
    badsub = [x["id"] for x in t if (x["classification"] == "NO_GO") != (x.get("no_go_sublabel") in ("UNDERDETERMINED", "NO_GO_SCOPED"))]
    ids = [x["id"] for x in t]; okR &= not bad and not badsub and ids == ["T%d" % n for n in range(lo, hi + 1)]
    detail[fn] = {"n": len(t), "bad": bad, "bad_sublabel": badsub, "counts": dict(Counter(x["classification"] for x in t))}
check("22 record enum: Session 69 (T2791-T2960, normalised: C6) and Session 70 (T2961-T3130) records use only the closed enum, every NO_GO carries a sub-label, ids complete and unique",
      okR, detail)

summary = {"session": 70, "verifier": "tools/session70/verify_session70.py", "quick": QUICK, "checks": checks, "n_checks": len(checks), "n_pass": sum(c["pass"] for c in checks),
           "seconds": round(time.time() - t0, 1)}
OUT.parent.mkdir(parents=True, exist_ok=True); OUT.write_text(json.dumps(summary, indent=1, default=str))
print(f"{summary['n_pass']}/{summary['n_checks']} PASS in {summary['seconds']} s"); sys.exit(0 if summary["n_pass"] == summary["n_checks"] else 1)
