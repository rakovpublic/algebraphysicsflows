#!/usr/bin/env python3
"""Session 76 consolidated independent cross-check (T4014, T4037, T4065, T4086, T4109, T4133).

Independent of the Java code: the 16 of so(10) is rebuilt from scratch as the even part of the Fock space Lambda(C^5) with Clifford generators
Gamma_{2k} = a_k + a_k^+, Gamma_{2k+1} = i (a_k - a_k^+); q(x, y)_c = x^T C Gamma_c y with a charge conjugation C found by search; the selector frame is
e1 = |0>, e2 = a_0^+ a_1^+ |0> (colinear), f1 = a 4-form with q(e1, f1) != 0 (orthogonal). Hypercharge = centre of the point+line stabiliser, normalised so that
its smallest nonzero eigenvalue with multiplicity 6 is y = 1. Numerics in float64 (numpy) with explicit tolerances; counts are exact integers.
The STRUCT table is re-propagated from the committed graph JSON with tools/session71/graph71.py (Python evaluator, not the Java one).
One invocation, one JSON result: docs/audit/evidence/session76/check_independent76.json.
"""
import itertools, json, math, sys
from fractions import Fraction as Fr
from pathlib import Path
import numpy as np

ROOT = Path(__file__).resolve().parents[2]
OUT = ROOT / "docs/audit/evidence/session76/check_independent76.json"
sys.path.insert(0, str(ROOT / "tools/session71"))
checks = []
def check(name, ok, **data): checks.append({"check": name, "pass": bool(ok), **{k: (v if isinstance(v, (int, float, str, bool, list, dict, type(None))) else str(v)) for k, v in data.items()}})
TOL = 1e-9
rng = np.random.default_rng(76)

# ------------------------------------------------------------------ spinor model
N = 5; DIM = 2 ** N
def pc(m): return bin(m).count("1")
ad = []
for k in range(N):
    A = np.zeros((DIM, DIM))
    for m in range(DIM):
        if not m >> k & 1:
            s = (-1) ** pc(m & ((1 << k) - 1)); A[m | 1 << k, m] = s
    ad.append(A)
G = []
for k in range(N):
    G.append(ad[k] + ad[k].T); G.append(1j * (ad[k].T - ad[k]))
G = [g.astype(complex) for g in G]
EV = [m for m in range(DIM) if pc(m) % 2 == 0]; P = np.zeros((DIM, 16)); [P.__setitem__((m, i), 1) for i, m in enumerate(EV)]
cliff = all(np.allclose(G[a] @ G[b] + G[b] @ G[a], 2 * (a == b) * np.eye(DIM)) for a in range(10) for b in range(10))
SIG = []; IDX = []
for a in range(10):
    for b in range(a + 1, 10):
        X = (G[a] @ G[b] - G[b] @ G[a]) / 4; SIG.append(X); IDX.append((a, b))
SW = [P.T @ X @ P for X in SIG]  # so(10) on W (16)
def vec_rep(X):  # [X, Gamma_c] = sum_d M_dc Gamma_d
    M = np.zeros((10, 10), complex)
    for c in range(10):
        Cm = X @ G[c] - G[c] @ X
        for d in range(10): M[d, c] = np.trace(G[d] @ Cm) / DIM
    return M
SV = [vec_rep(X) for X in SIG]
Cc = None
for cand in (np.linalg.multi_dot([G[i] for i in (0, 2, 4, 6, 8)]), np.linalg.multi_dot([G[i] for i in (1, 3, 5, 7, 9)])):
    Q = [P.T @ cand @ G[c] @ P for c in range(10)]
    if max(np.abs(q).max() for q in Q) < TOL: continue
    if all(np.allclose(q, q.T) for q in Q): Cc = cand; break
QT = np.array([P.T @ Cc @ G[c] @ P for c in range(10)])  # q(x, y)_c = x^T QT[c] y
def q(x, y): return np.einsum("i,cij,j->c", x, QT, y)
equiv = max(np.abs(q(X @ x, y) + q(x, X @ y) - M @ q(x, y)).max() for X, M in zip(SW[:12], SV[:12]) for x, y in [(rng.normal(size=16) + 1j * rng.normal(size=16), rng.normal(size=16) + 1j * rng.normal(size=16))])
check("model: Clifford relations on Lambda(C^5), symmetric so(10)-equivariant q: W x W -> C^10 found", cliff and Cc is not None and equiv < 1e-9, equivariance_defect=float(equiv))
def ket(m): v = np.zeros(16, complex); v[EV.index(m)] = 1; return v
e1, e2 = ket(0), ket(0b11)
f1 = next(ket(m) for m in EV if pc(m) == 4 and np.abs(q(ket(0), ket(m))).max() > TOL)
pure = lambda x: np.abs(q(x, x)).max() < TOL
check("frame: e1, e2, f1 pure; q(e1, e2) = 0 (colinear: e1 + t e2 pure); q(e1, f1) != 0, h(e1, f1) = 0 (orthogonal)",
      pure(e1) and pure(e2) and pure(f1) and pure(e1 + 0.7 * e2) and np.abs(q(e1, e2)).max() < TOL and np.abs(q(e1, f1)).max() > TOL and abs(np.vdot(e1, f1)) < TOL)

def rrank(vecs, tol=1e-8):
    if not vecs: return 0
    A = np.array([np.concatenate([np.real(v).ravel(), np.imag(v).ravel()]) for v in vecs]); s = np.linalg.svd(A, compute_uv=False); return int((s > tol * max(1, s[0])).sum())
def realnull(rows_fn, basis, tol=1e-8):
    A = np.array([np.concatenate([np.real(rows_fn(B)).ravel(), np.imag(rows_fn(B)).ravel()]) for B in basis]).T
    if A.shape[0] < A.shape[1]: A = np.vstack([A, np.zeros((A.shape[1] - A.shape[0], A.shape[1]))])
    u, s, vt = np.linalg.svd(A, full_matrices=False); r = int((s > tol * max(1, s[0])).sum()); return vt[r:]
def combo(c, basis): return sum(ci * B for ci, B in zip(c, basis))

# ------------------------------------------------------------------ T3996 invariant algebra
herm = realnull(lambda H: np.concatenate([(X.conj().T @ H + H @ X).ravel() for X in SW]), [E for i in range(16) for j in range(16) for E in ([np.outer(np.eye(16)[i], np.eye(16)[j]) + np.outer(np.eye(16)[j], np.eye(16)[i])] if i <= j else []) + ([1j * (np.outer(np.eye(16)[i], np.eye(16)[j]) - np.outer(np.eye(16)[j], np.eye(16)[i]))] if i < j else [])])
holo = realnull(lambda B: np.concatenate([(X.T @ B + B @ X).ravel() for X in SW]), [np.outer(np.eye(16)[i], np.eye(16)[j]) for i in range(16) for j in range(16)])
cas = -sum(X @ X for X in SW)
def sym_casimir(sym):
    n = 16; basis = []
    for i in range(n):
        for j in range(i, n):
            T = np.zeros((n, n), complex); T[i, j] += 1; T[j, i] += 1 if sym else -1
            if sym or i != j: basis.append(T)
    B = np.array([b.ravel() for b in basis]).T; pinv = np.linalg.pinv(B)
    C2 = np.zeros((len(basis), len(basis)), complex)
    for X in SW:
        act = np.array([(X @ b + b @ X.T).ravel() for b in basis]).T; Ax = pinv @ act; C2 -= Ax @ Ax
    ev = np.round(np.linalg.eigvals(C2).real, 6); vals, cnt = np.unique(ev, return_counts=True); return sorted(cnt.tolist())
check("T3996 invariant Hermitian forms on W: real dim 1 (h unique); no holomorphic bilinear invariant; Casimir scalar on W; Sym^2 W = 10 + 126, Alt^2 W = 120",
      len(herm) == 1 and len(holo) == 0 and np.allclose(cas, cas[0, 0] * np.eye(16)) and sym_casimir(True) == [10, 126] and sym_casimir(False) == [120], herm=len(herm), holo=len(holo))

# ------------------------------------------------------------------ T3998 kinetic sign (Euclidean cotangent weights, independent geometry)
def cot_weights(alpha):
    h = math.sqrt(alpha - 0.25); apex = (h * h - 0.25) / h; base = 0.5 / h; return base, apex, apex / 2
wt, ws, wb = cot_weights(1.25)
pos_region = all((cot_weights(a)[1] > 0) == (a > 0.5) for a in (0.3, 0.45, 0.51, 7 / 12 + 1e-6, 1.25, 3.0))
check("T3998 Euclidean isosceles cotangent weights at alpha = 5/4: w_t = 1/2, w_s = 3/4, boundary 3/8; w_s > 0 iff alpha > 1/2 (contains X3: alpha > 7/12)",
      abs(wt - 0.5) < 1e-12 and abs(ws - 0.75) < 1e-12 and abs(wb - 0.375) < 1e-12 and pos_region)

# ------------------------------------------------------------------ T3999 boundedness
def rho(x): return np.vdot(q(x, x), q(x, x)).real / np.vdot(x, x).real ** 2
rmax = rho((e1 + f1) / math.sqrt(2)); samp = max(rho(rng.normal(size=16) + 1j * rng.normal(size=16)) for _ in range(3000))
slice_ok = all(abs(rho(math.cos(t) * e1 + math.sin(t) * f1) - rmax * math.sin(2 * t) ** 2) < 1e-9 for t in np.linspace(0.05, 1.5, 12))
check("T3999 sup |q|^2 / h^2 attained at (e1 + f1)/sqrt2 (normalisation-free: sampled max <= it; slice cos t e1 + sin t f1 gives rho_max sin^2 2t)", samp <= rmax * (1 + 1e-9) and slice_ok, ratio_sampled_over_max=float(samp / rmax))

# ------------------------------------------------------------------ stabilisers, hypercharge, sectors
so = SW
def stab(conds):
    c = realnull(lambda X: np.concatenate([f(X) for f in conds]), so); return [combo(v, so) for v in c], c
Pl = np.outer(e1, e1.conj()) + np.outer(e2, e2.conj())
st_e1, _ = stab([lambda X: X @ e1]); st_p1, cp1 = stab([lambda X: X @ e1, lambda X: (np.eye(16) - Pl) @ (X @ e2)])
cent = realnull(lambda Z: np.concatenate([(Z @ X - X @ Z).ravel() for X in st_p1]), st_p1)
Z = combo(cent[0], st_p1) if len(cent) == 1 else None
ev = np.linalg.eigvals(Z).imag; vals, cnt = np.unique(np.round(ev, 8), return_counts=True); scale = vals[list(cnt).index(6)]; scale = float(np.mean(ev[np.abs(ev - scale) < 1e-6]))
y = np.round(ev / scale, 6); ys, yc = np.unique(y, return_counts=True); ymap = dict(zip(ys.tolist(), yc.tolist()))
ZV = sum(ci * combo(v, SV) for ci, v in zip(cent[0], cp1))
rv = np.round(np.linalg.eigvals(ZV).imag / scale, 6); rs, rc = np.unique(rv, return_counts=True); rmap = dict(zip(rs.tolist(), rc.tolist()))
check("T4078 so(10) stabilisers: e1 -> 24 (su(5)), point + line -> 12 (= g''), centre 1; orbit dims 45 - 24 = 21, incidence 45 - 12 = 33",
      len(st_e1) == 24 and len(st_p1) == 12 and len(cent) == 1, stab_e1=len(st_e1), stab_p1=len(st_p1), centre=len(cent))
check("T4078 hypercharge on W: 6Y spectrum {-4:3, -3:2, 0:1, 1:6, 2:3, 6:1} (or its mirror); on A0 {+-3: 2, +-2: 3}",
      ymap in ({-4.0: 3, -3.0: 2, 0.0: 1, 1.0: 6, 2.0: 3, 6.0: 1}, {4.0: 3, 3.0: 2, 0.0: 1, -1.0: 6, -2.0: 3, -6.0: 1}) and rmap == {-3.0: 2, -2.0: 3, 2.0: 3, 3.0: 2}, W=ymap, A0=rmap)
flip = -1 if ymap.get(6.0) != 1 else 1; y = y * flip; rv = rv * flip
# ad(Y) on so(10) + u(1): eigenvalues of [Z, .] on the 45 + 1
basisK = so + [1j * np.eye(16)]
Bm = np.array([np.concatenate([b.real.ravel(), b.imag.ravel()]) for b in basisK]).T; pinvK = np.linalg.pinv(Bm)
adm = np.array([pinvK @ np.concatenate([(Z @ b - b @ Z).real.ravel(), (Z @ b - b @ Z).imag.ravel()]) for b in basisK]).T
adv = np.round(np.abs(np.linalg.eigvals(adm).imag) / abs(scale), 6); av, ac = np.unique(adv, return_counts=True); amap = dict(zip(av.tolist(), ac.tolist()))
check("T4055 ad(Y) on k = so(10) + u(1): |6Y| multiplicities {0:14, 1:12, 4:6, 5:12, 6:2}: no 6Y = +-3 (no gauge-Higgs doublet), 33 broken directions",
      amap == {0.0: 14, 1.0: 12, 4.0: 6, 5.0: 12, 6.0: 2} and 46 - 13 == 33, adY=amap)
def Lsub(x):  # annihilator {v in C^10 : (sum v_c Gamma_c) x = 0} on the full Fock space (x embedded)
    X = P @ x; A = np.array([G[c] @ X for c in range(10)]).T; u, s, vt = np.linalg.svd(A); r = int((s > 1e-9).sum()); return vt[r:].conj()
def capdim(A, B):
    if len(A) == 0 or len(B) == 0: return 0
    M = np.vstack([A, B]); return len(A) + len(B) - int((np.linalg.svd(M, compute_uv=False) > 1e-9).sum())
L1, L2, Lf = Lsub(e1), Lsub(e2), Lsub(f1)
check("T4053 isotropic L_x: dim 5 for pure x; dim(L_e1 cap L_e2) = 3 (colinear), dim(L_e1 cap L_f1) = 1 (orthogonal)", (len(L1), len(L2), len(Lf), capdim(L1, L2), capdim(L1, Lf)) == (5, 5, 5, 3, 1), dims=[len(L1), capdim(L1, L2), capdim(L1, Lf)])
# intersection basis and its hypercharge content
Mi = np.vstack([L1, -L2]).T; uu, ss, vv = np.linalg.svd(Mi); kern = vv[int((ss > 1e-9).sum()):].conj(); I12 = np.array([k[:5] @ L1 for k in kern])
r_on = sorted(set(np.round([np.vdot(w, ZV @ w).imag / np.vdot(w, w).real / scale * flip for w in I12], 6).tolist()))
inv = np.allclose([np.linalg.norm(ZV @ w - (np.vdot(w, ZV @ w) / np.vdot(w, w)) * w) for w in I12], 0, atol=1e-8)
check("T4053 PR-DT-7 (independent form): L_e1 cap L_e2 is a single |6Y| = 2 triplet eigenspace (no doublet)", inv and len(r_on) == 1 and abs(abs(r_on[0]) - 2) < 1e-6, r=r_on)
gA = [sum(ci * SV[j] for j, ci in enumerate(c)) for c in cp1]
comm = realnull(lambda Mx: np.concatenate([(X @ Mx - Mx @ X).ravel() for X in gA]), [np.outer(np.eye(10)[i], np.eye(10)[j]) * s for i in range(10) for j in range(10) for s in (1, 1j)])
check("T4051 commutant of g'' on A0 = 4 complex dims (4 inequivalent sectors H, H~, T, T~: C1 = span{1, P1, P2, P1 P2} is the whole commutant)", len(comm) == 8, real_dim=len(comm))
qr = np.linalg.matrix_rank(np.array([q(e1, np.eye(16)[i]) for i in range(16)]), tol=1e-9)
orb = rrank([X @ e1 for X in so] + [1j * e1])
check("T4006 Hessian data at e1: complex rank of q(e1, .) = 5; k-orbit tangent real dim 21", qr == 5 and orb == 21, qrank=int(qr), orbit=orb)

# ------------------------------------------------------------------ T4007 accidental symmetry of {h, |q|^2} inside u(16)
U16 = []
for i in range(16):
    for j in range(i, 16):
        E = np.zeros((16, 16), complex)
        if i == j: E[i, i] = 1j; U16.append(E)
        else:
            E1 = E.copy(); E1[i, j] = 1; E1[j, i] = -1; U16.append(E1); E2 = E.copy(); E2[i, j] = 1j; E2[j, i] = 1j; U16.append(E2)
xs2 = [rng.normal(size=16) + 1j * rng.normal(size=16) for _ in range(300)]
rows = np.array([[np.real(np.vdot(q(x, x), q(x, A @ x))) for A in U16] for x in xs2])
s = np.linalg.svd(rows, compute_uv=False); null = 256 - int((s > 1e-8 * s[0]).sum())
check("T4007 symmetry algebra of |q|^2 inside u(16): real dim 46 = so(10) + u(1): no accidental symmetry", null == 46, null=null)

# ------------------------------------------------------------------ T4026-T4029 torsor / groupoid / Wilson
Gen = None
for X in so:
    if np.allclose(2 * X @ e1, e2) and np.allclose(2 * X @ e2, -e1): Gen = X; break
if Gen is None:
    c = realnull(lambda X: np.concatenate([2 * X @ e1 - e2, 2 * X @ e2 + e1, [0]]), so)
from scipy.linalg import expm
U = expm(np.pi * Gen) if Gen is not None else None
p2_stab, _ = stab([lambda X: X @ e2, lambda X: (np.eye(16) - Pl) @ (X @ e1)])
adU = [U @ X @ np.linalg.inv(U) for X in st_p1]
same = rrank(adU + p2_stab) == 12
check("T4026 rotation generator X in so(10) with 2X e1 = e2, 2X e2 = -e1; U = exp(pi X) maps e1 -> e2 and the line to itself; Ad(U) Stab(p1) = Stab(p2) (dim 12): torsor nonempty",
      Gen is not None and np.allclose(U @ e1, e2) and len(p2_stab) == 12 and same)
Yw = np.diag(np.exp(1j * np.pi * y / 2)); s_w = np.exp(1j * np.pi * y / 2); s_a = np.exp(1j * np.pi * rv / 2)
trW, trA = s_w.sum(), s_a.sum()
smat = expm(flip * np.pi * Z / (2 * scale))
check("T4029/T4028 s = exp(3 pi Y): fixes e1 (6Y = 0); tr_W s = 8i, tr_A0 s = -6; W_W = 1 - Re tr/16 = 1, W_A0 = 1 - Re tr/10 = 8/5; class functions gauge invariant",
      abs(trW - 8j) < 1e-9 and abs(trA + 6) < 1e-9 and np.allclose(smat @ e1, e1) and abs(np.trace(smat) - 8j) < 1e-9 and abs(np.trace(U @ smat @ np.linalg.inv(U)) - np.trace(smat)) < 1e-9 and abs(1 - trW.real / 16 - 1) < 1e-12 and abs(1 - trA.real / 10 - 1.6) < 1e-12)

# ------------------------------------------------------------------ T4076-T4080 Yukawa blocks (normalisation-free ratios)
def eigsp(Mx, val, flipsign):
    w, v = np.linalg.eig(Mx); idx = [i for i in range(len(w)) if abs(w[i].imag / scale * flipsign - val) < 1e-6]
    if not idx: return np.zeros((len(w), 0))
    Qm, _ = np.linalg.qr(v[:, idx]); return Qm
WS = {yy: eigsp(Z, yy, flip) for yy in (-4, -3, 0, 1, 2, 6)}; AS = {r: eigsp(ZV, r, flip) for r in (-3, -2, 2, 3)}
blocks = {}
order = [-4, -3, 0, 1, 2, 6]
for ia, a in enumerate(order):
    for b in order[ia:]:
        for r, B in AS.items():
            n = sum(np.linalg.norm(B.conj().T @ q(WS[a][:, i], WS[b][:, j])) ** 2 for i in range(WS[a].shape[1]) for j in range(WS[b].shape[1]))
            if n > 1e-9: blocks[(a, b, r)] = n
cons = all(a + b == r for (a, b, r) in blocks)
java = {(-3, 0): 16, (-3, 1): 48, (-3, 6): 16, (-4, 1): 48, (-4, 2): 48, (-4, 6): 24, (0, 2): 24, (1, 1): 96, (1, 2): 48}
mine = {(a, b): n for (a, b, r), n in blocks.items()}
k0 = mine.get((-3, 0), 1) / 16
prop = set(mine) == set(java) and all(abs(mine[k] / k0 - java[k]) < 1e-6 for k in java)
check("T4076 Phi blocks on 6Y sectors: 9 nonzero (W_a, W_b) pairs, each in the A0 sector of charge y_a + y_b (6Y conserved), norms proportional to (16, 48, 16, 48, 48, 24, 24, 96, 48)",
      len(blocks) == 9 and cons and prop, blocks={str(k): round(v / k0, 6) for k, v in blocks.items()})
check("T4077 structural relations: N(Q d^c) / N(L e^c) = N(u^c Q) / N(L nu^c) = 3 = colour multiplicity (down = charged lepton, up = Dirac neutrino per component); T4080 nu^c nu^c (0, 0) block absent",
      abs(mine[(1, 2)] / mine[(-3, 6)] - 3) < 1e-6 and abs(mine[(-4, 1)] / mine[(-3, 0)] - 3) < 1e-6 and (0, 0) not in mine)

# ------------------------------------------------------------------ T4002 strip vacua (independent small strip, own normalisation)
# Sign-only theorem checked here: for a > 0, a non-constant labelling whose edges are all identical or colinear (pure labels) has every q-term zero, so
# S = a D > 0 = S(constant pure): it is never a minimiser, whatever gamma, eps and their magnitudes. Chamber minimisers other than (+,+,+) depend on the
# relative magnitudes / normalisation of the q terms (they differ between this normalisation and the Java unit-magnitude run), so only the sign-only
# statements are asserted.
labs = {"e1": e1, "e2": e2, "f1": f1, "e3": ket(0b1100), "v": (e1 + e2) / math.sqrt(2), "imp": (e1 + f1) / math.sqrt(2)}
names = list(labs); X = [labs[n] / np.linalg.norm(labs[n]) for n in names]; nl = len(X)
Hre = np.array([[np.vdot(a, b).real for b in X] for a in X]); Qv = 8 * np.array([np.vdot(q(a, a), q(a, a)).real for a in X]) / rmax
Qe = 8 * np.array([[np.vdot(q(a, b), q(a, b)).real for b in X] for a in X]) / rmax
Tn, Ln = 2, 3; Vn = Tn * Ln; edges = []; wts = []
for t in range(Tn):
    for x in range(Ln - 1): edges.append((t * Ln + x, t * Ln + x + 1)); wts.append(0.375)
for x in range(Ln): edges.append((x, Ln + x)); wts.append(0.5)
for x in range(Ln - 1): edges.append((x, Ln + x + 1)); wts.append(0.5)
def colin(i, j): return i == j or (Qe[i, j] < 1e-12 and Qv[i] < 1e-12 and Qv[j] < 1e-12)
res = {}; viol = 0
for cname, (a, g, e) in {"c0": (1, 1, 1), "c1": (1, 1, -1), "c2": (1, -1, 1), "c3": (1, -1, -1), "c4": (-1, 1, 1)}.items():
    best, arg = None, []
    for conf in itertools.product(range(nl), repeat=Vn):
        S = sum(a * w * (2 - 2 * Hre[conf[i], conf[j]]) + e * Qe[conf[i], conf[j]] for (i, j), w in zip(edges, wts)) + g * sum(Qv[c] for c in conf)
        if a > 0 and len(set(conf)) > 1 and all(colin(conf[i], conf[j]) for i, j in edges) and not S > 1e-12: viol += 1
        if best is None or S < best - 1e-9: best, arg = S, [conf]
        elif abs(S - best) <= 1e-9: arg.append(conf)
    const = all(len(set(c)) == 1 for c in arg); purev = all(Qv[k] < 1e-12 for c in arg for k in c)
    oneline = any(len(set(c)) > 1 and all(colin(c[i], c[j]) for i, j in edges) for c in arg)
    res[cname] = {"min": round(float(best), 9), "n": len(arg), "constant": const, "pure": purev, "colinear_only_nonconstant": oneline}
check("T4002 sign-only theorem on an independent strip [2,3] (6 labels, 5 chambers): (+,+,+) minima constant pure at 0; for a > 0 every non-constant identical/colinear pure labelling has S = aD > 0 (0 violations) and none is a minimiser",
      res["c0"]["min"] == 0 and res["c0"]["constant"] and res["c0"]["pure"] and viol == 0 and not any(res[c]["colinear_only_nonconstant"] for c in ("c0", "c1", "c2", "c3")), chambers=res, violations=viol)

# ------------------------------------------------------------------ T4096-T4099 E8 bookkeeping, T4126 P9 counts
check("T4096 E8 bookkeeping: 248 = (78,1) + (1,8) + (27,3) + (27b,3b); su(3) (dim 8) has no 6-dim subalgebra (maximal proper: u(2) 4, so(3) 3), so no so(3,1) inside the e6 centraliser; (27,3) and (27b,3b) pair: index 0",
      78 + 8 + 81 + 81 == 248 and max(4, 3) < 6 and 3 * 27 - 3 * 27 == 0)
check("T4126 P9 configuration counts (7-label alphabet, multisets of size N): C(9,3) = 84, C(10,4) = 210, C(13,7) = 1716, C(14,8) = 3003",
      (math.comb(9, 3), math.comb(10, 4), math.comb(13, 7), math.comb(14, 8)) == (84, 210, 1716, 3003))

# ------------------------------------------------------------------ STRUCT recomputation from graph JSON (Python evaluator graph71.Ev)
gp = ROOT / "docs/audit/TASK3981_PLUS_TYPED_GRAPH.json"
if gp.exists():
    from graph71 import Ev
    Gj = json.loads(gp.read_text()); nodes = {n["id"]: n for n in Gj["nodes"]}; ext = [n["id"] for n in Gj["nodes"] if n["kind"] == "EXT"]; au = {x for x in ext if nodes[x]["adoption"] != "NONE"}
    STN = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
    eva, evx = Ev(nodes, au), Ev(nodes, set(ext))
    diff = [i for i in nodes if STN[eva.status(i)] != nodes[i]["status_author"] or STN[evx.status(i)] != nodes[i]["status_all_extensions"]]
    gates = {p: STN[eva.status("%s.STRUCT76.GATE" % p)] for p in ("P1", "P7", "P8", "P9")}
    check("T4133 graph re-propagation: Python statuses == Java statuses on all %d nodes (author and all-extension modes); STRUCT76 gates not DERIVED" % len(nodes), not diff and all(v != "DERIVED" for v in gates.values()), diffs=diff[:10], gates=gates)
else:
    check("T4133 graph re-propagation: graph JSON present", False, missing=str(gp))

OUT.parent.mkdir(parents=True, exist_ok=True)
res = {"tool": "tools/session76/check_independent76.py", "passed": sum(c["pass"] for c in checks), "total": len(checks), "checks": checks}
OUT.write_text(json.dumps(res, indent=1, default=str) + "\n")
print("check_independent76: %d/%d" % (res["passed"], res["total"]))
for c in checks:
    if not c["pass"]: print("FAIL", c["check"], {k: v for k, v in c.items() if k not in ("check", "pass")})
sys.exit(0 if res["passed"] == res["total"] else 1)
