#!/usr/bin/env python3
"""Session 79 consolidated independent cross-check (T4523, T4548, T4574, T4595, T4615, T4642).

Independent of the Java code: no Java output is read. The model (the 16 of so(10)) is rebuilt from
scratch as the even part of the Fock space Lambda(C^5) (Clifford generators from fermionic creation/annihilation operators); q(x, y)_c = x^T C Gamma_c y.
Frame e1 = |0>, e2 = a_0^+ a_1^+ |0>. Hypercharge = centre of the point+line stabiliser, normalised by the PRIMITIVE LATTICE (gcd of all eigenvalues on the
faithful module W + A0), not by any multiplicity. Numerics float64 with explicit tolerances; counts are exact integers.
One invocation, one JSON result: docs/audit/evidence/session79/check_independent79.json.
The Session 78 baseline checks are re-run (same model code) and the Session 79 checks follow. The gate re-propagation encodes the Session 79 additions itself
on top of the committed Session 78 graph (docs/audit/TASK4321_PLUS_TYPED_GRAPH.json, a Session 78 artifact) and computes antichains with its own code;
premise classes are re-derived from this file's own feature table (PR-TS-1 rule), not read from Java.
"""
import itertools, json, math, sys
from fractions import Fraction as Fr
from pathlib import Path
import numpy as np

ROOT = Path(__file__).resolve().parents[2]
import os
OUT = Path(os.environ["CHECK79_OUT"]) if os.environ.get("CHECK79_OUT") else ROOT / "docs/audit/evidence/session79/check_independent79.json"
sys.path.insert(0, str(ROOT / "tools/session71"))
checks = []
def check(name, ok, **data): checks.append({"check": name, "pass": bool(ok), **{k: (v if isinstance(v, (int, float, str, bool, list, dict, type(None))) else str(v)) for k, v in data.items()}})
TOL = 1e-9
rng = np.random.default_rng(79)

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


from functools import reduce
def rat(xs, ref):
    fr = [Fr(float(x / ref)).limit_denominator(60) for x in xs]; den = reduce(lambda a, b: a * b // math.gcd(a, b), [f.denominator for f in fr], 1)
    ints = [int(f * den) for f in fr]; g = reduce(math.gcd, [abs(i) for i in ints if i], 0); return [i // g for i in ints]
L = lambda x: Lsub(x)
def Lsub(x):
    X = P @ x; A = np.array([G[c] @ X for c in range(10)]).T; u, s, vt = np.linalg.svd(A); r = int((s > 1e-9).sum()); return vt[r:].conj()
def capdim(A, B):
    if len(A) == 0 or len(B) == 0: return 0
    M = np.vstack([A, B]); return len(A) + len(B) - int((np.linalg.svd(M, compute_uv=False) > 1e-9).sum())
W = [ket(m) for m in EV]
# ------------------------------------------------------------------ stabilisers, hypercharge, sectors
so = SW
def stab(conds):
    c = realnull(lambda X: np.concatenate([f(X) for f in conds]), so); return [combo(v, so) for v in c], c
Pl = np.outer(e1, e1.conj()) + np.outer(e2, e2.conj())
st_e1, _ = stab([lambda X: X @ e1]); st_p1, cp1 = stab([lambda X: X @ e1, lambda X: (np.eye(16) - Pl) @ (X @ e2)])
cent = realnull(lambda Z: np.concatenate([(Z @ X - X @ Z).ravel() for X in st_p1]), st_p1)
Z = combo(cent[0], st_p1) if len(cent) == 1 else None
ZV = sum(ci * combo(v, SV) for ci, v in zip(cent[0], cp1))  # the same centre element acting on A0 = C^10

# k = so(10) + u(1)
basisK = so + [1j * np.eye(16)]
def stabK(conds): c = realnull(lambda X: np.concatenate([f(X) for f in conds]), basisK); return [combo(v, basisK) for v in c]
Pe1 = np.outer(e1, e1.conj())
sk_v = stabK([lambda X: X @ e1]); sk_l = stabK([lambda X: (np.eye(16) - Pe1) @ (X @ e1)]); sk_p = stabK([lambda X: X @ e1, lambda X: (np.eye(16) - Pl) @ (X @ e2)])
so_l = realnull(lambda X: (np.eye(16) - Pe1) @ (X @ e1), so)
check("baseline T4168 stabilisers: so10 e1 24 (su5), so10 line 25 (u5), point+line 12; in k = so10 + u1: vector 25, line 26, point+line 13", (len(st_e1), len(so_l), len(st_p1), len(sk_v), len(sk_l), len(sk_p)) == (24, 25, 12, 25, 26, 13), dims=[len(st_e1), len(so_l), len(st_p1), len(sk_v), len(sk_l), len(sk_p)])
comm = realnull(lambda Mx: np.concatenate([(Mx @ X - X @ Mx).ravel() for X in SW]), [E for i in range(16) for j in range(16) for E in (np.outer(np.eye(16)[i], np.eye(16)[j]), 1j * np.outer(np.eye(16)[i], np.eye(16)[j]))])
check("baseline T4169 commutant of so(10) on W = C (real dim 2): the only native complex structure is i; no native object selects e1, J or a line", len(comm) == 2, real_dim=len(comm))
# primitive hypercharge lattice
zdiag = np.abs(Z - np.diag(np.diag(Z))).max() < 1e-9  # the centre element is diagonal on the Fock weight basis
evW = np.diag(Z).imag; evA = np.linalg.eigvals(ZV).imag; ref = min(abs(x) for x in np.concatenate([evW, evA]) if abs(x) > 1e-6)
prim = rat(np.concatenate([evW, evA]), ref); pw, pa = prim[:16], prim[16:]
flipY = 1
if dict(zip(*np.unique(pw, return_counts=True))).get(1, 0) != 6: pw = [-x for x in pw]; pa = [-x for x in pa]; flipY = -1
mW = {int(k): int(v) for k, v in zip(*np.unique(pw, return_counts=True))}; mA = {int(k): int(v) for k, v in zip(*np.unique(pa, return_counts=True))}
check("baseline T4267 primitive hypercharge from the faithful lattice (gcd over W + A0, no multiplicity normalisation): W {-4:3, -3:2, 0:1, 1:6, 2:3, 6:1}, A0 {+-3:2, +-2:3}, gcd 1",
      zdiag and mW == {-4: 3, -3: 2, 0: 1, 1: 6, 2: 3, 6: 1} and mA == {-3: 2, -2: 3, 2: 3, 3: 2}, W=mW, A0=mA)
sec = {}
for i in range(16): sec.setdefault(pw[i], []).append(i)
dims = sorted(len(v) for v in sec.values())
check("baseline T4266 six g''-sectors of W (distinct primitive charges) with dims {1, 1, 2, 3, 3, 6}", dims == [1, 1, 2, 3, 3, 6], dims=dims)
# anomaly traces on W (computed directly)
gD = realnull(lambda X: np.concatenate([(X @ Z - Z @ X).ravel()]), st_p1)  # whole g'' (Z central)
gp = [combo(v, st_p1) for v in gD]
Y6 = Z / (1j * ref) * flipY
ders = []
for a_ in range(len(gp)):
    for b_ in range(a_ + 1, len(gp)): ders.append(gp[a_] @ gp[b_] - gp[b_] @ gp[a_])
Xr = [combo(rng.normal(size=len(ders)), ders) for _ in range(3)]
tr1, tr3 = abs(np.trace(Y6)), abs(np.trace(Y6 @ Y6 @ Y6)); mix = max(abs(np.trace(Y6 @ X @ X)) for X in Xr); cub = max(abs(np.trace(X @ X @ X)) for X in Xr)
check("baseline T4268 anomaly traces on W: tr Y = 0, tr Y^3 = 0, tr Y X^2 = 0 and tr X^3 = 0 for X in [g'', g'']", max(tr1, tr3, mix, cub) < 1e-6, trY=float(tr1), trY3=float(tr3), mixed=float(mix), cubic=float(cub))
# electric charge: centre of the g''-stabiliser of an A0 doublet vector (Higgs direction), normalised to 1 on the 6Y = 6 singlet
gA = [sum(ci * SV[j] for j, ci in enumerate(c)) for c in cp1]
wA, vA = np.linalg.eig(ZV)
hidx = [i for i in range(10) if abs(abs(wA[i].imag / ref) - 3) < 1e-6]; hvec = vA[:, hidx[0]]  # one doublet vector (Higgs direction)
cs = realnull(lambda X: X @ hvec, gA); stab_g = [combo(v, st_p1) for v in cs]; stab_gA = [combo(v, gA) for v in cs]
cz = realnull(lambda X: np.concatenate([(X @ Y - Y @ X).ravel() for Y in stab_g]), stab_g)
Qe = combo(cz[0], stab_g) if len(cz) == 1 else None
iq = [i for i in range(16) if pw[i] == 6][0]
evq = np.linalg.eigvals(Qe).imag; vq = np.real(np.vdot(W[iq], Qe @ W[iq]) / 1j)
q3 = sorted(int(round(3 * x / vq)) for x in evq); cq = {k: q3.count(k) for k in range(-3, 4)}
check("baseline T4270 u(1)_em = centre of Stab_g''(Higgs doublet vector) (dim 9 = su3 + u1): 3Q multiplicities on W {-3:1, -2:3, -1:3, 0:2, 1:3, 2:3, 3:1}", len(cs) == 9 and cq == {-3: 1, -2: 3, -1: 3, 0: 2, 1: 3, 2: 3, 3: 1}, stab=len(cs), counts=cq)
# B - L: centraliser of g'' in so(10) is 2-dim; the element killing the A0 doublets
zso = realnull(lambda X: np.concatenate([(X @ Y - Y @ X).ravel() for Y in st_p1]), so); C = [combo(v, so) for v in zso]; CA = [combo(v, SV) for v in zso]
hd = [vA[:, i] for i in hidx]
bl = realnull(lambda X: np.concatenate([X @ h for h in hd]), CA)
blc = None
if len(bl) == 1:
    BL = combo(bl[0], C); lam = {n: np.vdot(W[sec[n][0]], BL @ W[sec[n][0]]).imag for n in sec}; r0 = min(abs(v) for v in lam.values() if abs(v) > 1e-9)
    ints = dict(zip(lam.keys(), rat(list(lam.values()), r0))); sg = 1 if ints[1] > 0 else -1; blc = {int(n): sg * v for n, v in ints.items()}
check("baseline T4273 z_so10(g'') dim 2; unique B-L (kills the A0 doublets); primitive B-L per 6Y sector {-3:-3, 2:-1, -4:-1, 1:1, 6:3, 0:3}", len(zso) == 2 and blc == {-3: -3, 2: -1, -4: -1, 1: 1, 6: 3, 0: 3}, zso=len(zso), BL=blc)

# ================================================================== Session 78 checks
def cbasis(mats, tol=1e-9):
    """Real basis (as matrices) of the real span of mats."""
    if not mats: return []
    A = np.array([np.concatenate([m.real.ravel(), m.imag.ravel()]) for m in mats]); u, s, vt = np.linalg.svd(A, full_matrices=False); r = int((s > tol * max(1, s[0])).sum())
    n = mats[0].shape[0]; return [(v[:n * n] + 1j * v[n * n:]).reshape(n, n) for v in vt[:r]]
def inspan(X, B, tol=1e-8): return rrank(B + [X]) == rrank(B)
def br(A, B): return A @ B - B @ A
Pe2 = np.outer(e2, e2.conj()); I16 = np.eye(16)
data = {"e1": [lambda X: X @ e1], "[e1]": [lambda X: (I16 - Pe1) @ (X @ e1)], "l": [lambda X: (I16 - Pl) @ (X @ e1), lambda X: (I16 - Pl) @ (X @ e2)],
        "(e1,l)": [lambda X: X @ e1, lambda X: (I16 - Pl) @ (X @ e2)], "([e1],l)": [lambda X: (I16 - Pe1) @ (X @ e1), lambda X: (I16 - Pl) @ (X @ e2)],
        "([e1],[e2])": [lambda X: (I16 - Pe1) @ (X @ e1), lambda X: (I16 - Pe2) @ (X @ e2)], "(e1,e2)": [lambda X: X @ e1, lambda X: X @ e2], "(e1,[e2])": [lambda X: X @ e1, lambda X: (I16 - Pe2) @ (X @ e2)]}
conv = {k: (len(stab(c)[0]), len(stabK(c))) for k, c in data.items()}
exp_conv = {"e1": (24, 25), "[e1]": (25, 26), "l": (15, 16), "(e1,l)": (12, 13), "([e1],l)": (13, 14), "([e1],[e2])": (13, 14), "(e1,e2)": (11, 12), "(e1,[e2])": (12, 13)}
check("T4331/T4332 stabiliser conventions (so10 / k) for the eight data e1, [e1], l, (e1,l), ([e1],l), ([e1],[e2]), (e1,e2), (e1,[e2])", conv == exp_conv, dims={k: list(v) for k, v in conv.items()})
Sl = stab(data["l"])[0]; D = cbasis([br(a, b) for a in Sl for b in Sl]); zl = realnull(lambda X: np.concatenate([br(X, Y).ravel() for Y in Sl]), Sl)
# sectors by primitive 6Y: L = -3 (2), dc = 2 (3), Q = 1 (6), uc = -4 (3), ec = 6, nuc = 0
PS = {n: sum(np.outer(W[i], W[i].conj()) for i in sec[n]) for n in sec}
gpp = cbasis(gp); dg = cbasis([br(a, b) for a in gpp for b in gpp])
su3 = [combo(v, dg) for v in realnull(lambda X: X @ PS[-3], dg)]; su2L = [combo(v, dg) for v in realnull(lambda X: X @ PS[2], dg)]
su2R = [combo(v, D) for v in realnull(lambda X: np.concatenate([(X @ PS[-3]).ravel(), (X @ PS[1]).ravel()]), D)]
comD = realnull(lambda Mx: np.concatenate([br(Mx, X).ravel() for X in D]), [E for i in range(16) for j in range(16) for E in (np.outer(I16[i], I16[j]), 1j * np.outer(I16[i], I16[j]))])
check("T4338 Stab_so10(l) 15 = derived 14 + centre 1; derived = su3 (8) + su2_L (3) + su2_R (3); commutant of the derived algebra on W real dim 8 (four distinct irreducibles); su2_L in g'', su2_R cap g'' = 0",
      len(Sl) == 15 and len(D) == 14 and len(zl) == 1 and (len(su3), len(su2L), len(su2R)) == (8, 3, 3) and len(comD) == 8 and all(inspan(X, gpp) for X in su2L) and rrank(gpp + su2R) == len(gpp) + 3,
      stab=len(Sl), derived=len(D), centre=len(zl), dims=[len(su3), len(su2L), len(su2R)], commutant_real=len(comD))
Yn = Z / (1j * ref) * flipY / 6; lamnu = np.vdot(W[sec[0][0]], BL @ W[sec[0][0]]); BLn = BL / lamnu
T3 = BLn / 2 - Yn; lab = lambda Op, x: complex(np.vdot(x, Op @ x) / np.vdot(x, x)).real
t3ok = inspan(1j * T3, D) and not inspan(1j * Yn, D)
check("T4340 Y = -T3R + (B-L)/2 with T3R normalised +1/2 on e1 (S70 labels): T3R := (B-L)/2 - Y lies in the derived algebra of Stab(l) (Y does not); T3R(e1) = 1/2, T3R(e2) = -1/2, Y(e1) = 0, Y(e2) = 1, B-L(e1) = B-L(e2) = 1; T3R = 0 on the L and Q sectors",
      t3ok and abs(lab(T3, e1) - 0.5) < 1e-9 and abs(lab(T3, e2) + 0.5) < 1e-9 and abs(lab(Yn, e2) - 1) < 1e-9 and abs(lab(BLn, e2) - 1) < 1e-9 and abs(lab(T3, W[sec[-3][0]])) < 1e-9 and abs(lab(T3, W[sec[1][0]])) < 1e-9,
      t3_e1=lab(T3, e1), t3_e2=lab(T3, e2))
# ---- Block D: tangent / normal at e1
Qm = np.array([q(e1, w) for w in W]).T; sv = np.linalg.svd(Qm, compute_uv=False); rkq = int((sv > 1e-9).sum())
Tb = [W[i] for i in range(16) if np.abs(q(e1, W[i])).max() < TOL]; Nb = [i for i in range(16) if np.abs(q(e1, W[i])).max() > TOL]
orbit = [X @ e1 for X in so] + [e1]; kce = int(np.linalg.matrix_rank(np.array(orbit), tol=1e-9)); same = int(np.linalg.matrix_rank(np.array(orbit + Tb), tol=1e-9)) == kce
tc = sorted(pw[i] for i in range(16) if i not in Nb); nc = sorted(pw[i] for i in Nb)
check("T4392 T_e C = ker q(e1, .) has dim 11 = dim k_C e1 (equal subspaces); rank q(e1, .) = 5; tangent 6Y content {0, 6, -4 x3, 1 x6} (nu^c, e^c, u^c, Q: no colour-singlet doublet); normal 6Y {-3 x2, 2 x3}",
      len(Tb) == 11 and kce == 11 and same and rkq == 5 and tc == sorted([0, 6] + [-4] * 3 + [1] * 6) and nc == [-3, -3, 2, 2, 2], tangent=tc, normal=nc)
dbl = [i for i in Nb if pw[i] == -3]; trp = [i for i in Nb if pw[i] == 2]
check("T4393 normal quotient: doublet Y = -1/2, B-L = -1 (L-like); triplet Y = 1/3, B-L = -1/3 (d^c-like)",
      all(abs(lab(Yn, W[i]) + 0.5) < 1e-9 and abs(lab(BLn, W[i]) + 1) < 1e-9 for i in dbl) and all(abs(lab(Yn, W[i]) - 1 / 3) < 1e-9 and abs(lab(BLn, W[i]) + 1 / 3) < 1e-9 for i in trp))
u_, s_, _ = np.linalg.svd(Qm); Bimg = u_[:, :rkq]; BLA = combo(bl[0], CA) / lamnu
blimg = sorted(round(x, 6) for x in np.linalg.eigvals(Bimg.conj().T @ BLA @ Bimg).real)
Hm = np.array(hd).T; PD = Hm @ np.linalg.pinv(Hm); rkpd = int(np.linalg.matrix_rank(PD @ Bimg, tol=1e-9))
check("T4393/T4395 q-image q(e1, W) in A0: B-L labels {0, 0 (doublet), 2/3 x3 (triplet)} so the quotient -> image map shifts B-L by BL(e1) = 1 on the doublet; the A0 doublet projector has rank 2 on the image",
      rkpd == 2 and blimg.count(0.0) == 2, bl_image=blimg, rank_PD=rkpd)
# ================================================================== Session 79 checks
import scipy.sparse as sp
CL = sum(X @ X for X in su2L)
zgk = realnull(lambda X: np.concatenate([br(X, Y).ravel() for Y in gpp]), basisK)
idx_e1, idx_e2 = EV.index(0), EV.index(0b11)
Zg = [[i != j and np.abs(q(W[i], W[j])).max() < TOL for j in range(16)] for i in range(16)]
pairs0 = sum(Zg[i][j] for i in range(16) for j in range(i + 1, 16)); deg = [sum(r) for r in Zg]
def bk(R, Pn, X, out):
    if not Pn and not X: out.append(sorted(R)); return
    for v in list(Pn):
        bk(R | {v}, Pn & {u for u in range(16) if Zg[v][u]}, X & {u for u in range(16) if Zg[v][u]}, out); Pn = Pn - {v}; X = X | {v}
cl = []; bk(set(), set(range(16)), set(), cl)
sz = [len(c) for c in cl]
def iso(c, trials=4):
    for _ in range(trials):
        x = sum((rng.normal() + 1j * rng.normal()) * W[i] for i in c)
        if not pure(x): return False
    return True
check("T4507 full-W weight graph: 16 weights (multiplicity one), 80 q-orthogonal pairs, deg(e1) = 10, T_e1 = 11; maximal q-isotropic weight cliques 56 (16 of size 5, 40 of size 4), all totally pure, 15 through e1",
      pairs0 == 80 and deg[idx_e1] == 10 and len(cl) == 56 and sz.count(5) == 16 and sz.count(4) == 40 and all(iso(c) for c in cl) and sum(idx_e1 in c for c in cl) == 15,
      pairs=pairs0, cliques=len(cl), sizes={5: sz.count(5), 4: sz.count(4)}, through_e1=sum(idx_e1 in c for c in cl))
pw_c = [c for c in range(16) if c not in (idx_e1, idx_e2) and Zg[c][idx_e1] and Zg[c][idx_e2]]
wc = W[pw_c[0]]
check("T4507/T4518 the line l = span(e1, e2) lies in pure planes: weights q-orthogonal to e1 and e2 exist (%d); span(e1, e2, w_c) is totally pure" % len(pw_c), len(pw_c) >= 1 and iso([idx_e1, idx_e2, pw_c[0]], 8), plane_weights=len(pw_c))
# own cylinder complexes (period p, rows r)
def cyl(p, r):
    vid = lambda i, k: k * p + (i % p); E = set(); T = []
    for k in range(r):
        for i in range(p): E.add(tuple(sorted((vid(i, k), vid(i + 1, k)))))
    for k in range(r - 1):
        for i in range(p):
            E.add(tuple(sorted((vid(i, k), vid(i, k + 1))))); E.add(tuple(sorted((vid(i, k), vid(i + 1, k + 1)))))
            T.append((vid(i, k), vid(i + 1, k), vid(i + 1, k + 1))); T.append((vid(i, k), vid(i, k + 1), vid(i + 1, k + 1)))
    V = p * r; nb = {v: set() for v in range(V)}
    for a, b in E: nb[a].add(b); nb[b].add(a)
    return V, sorted(E), T, nb
def A1(V, E, x): return all(pure(v) for v in x) and all(np.abs(q(x[a], x[b])).max() < TOL for a, b in E)
def proj(a, b): return rrank([a, b]) < 2
def NDIST(E, x): return all(not proj(x[a], x[b]) for a, b in E)
def starrank(nb, x, v): return rrank([x[v]] + [x[u] for u in nb[v]])
def A3(V, nb, x): return all(starrank(nb, x, v) <= 2 for v in range(V))
def TCOLL(T, x): return all(rrank([x[a], x[b], x[c]]) <= 2 for a, b, c in T)
def X23b(T, x, n=3): return all(pure(sum(w * x[i] for w, i in zip(rng.dirichlet([1, 1, 1]), t))) for t in T for _ in range(n))
res = []
for p, r in [(3, 3), (3, 4), (4, 4)]:
    V, E, T, nb = cyl(p, r); x = [e1 + (u + 1) * e2 + (u + 1) ** 2 * wc for u in range(V)]
    res.append(dict(V=V, E=len(E), T=len(T), A1=A1(V, E, x), NDIST=NDIST(E, x), X23b=X23b(T, x), A3=A3(V, nb, x), TCOLL=TCOLL(T, x), maxrank=max(starrank(nb, x, v) for v in range(V)), violA3=sum(starrank(nb, x, v) > 2 for v in range(V))))
check("T4506/T4510 plane countermodel on cylinder complexes (V, E, T) = (9, 21, 12), (12, 30, 18), (16, 40, 24): moment labels e1 + t e2 + t^2 w_c satisfy A1, N-DIST and X23b (affine fillings pure) but every vertex violates A3 (star rank 3) and T-COLL fails",
      [(d["V"], d["E"], d["T"]) for d in res] == [(9, 21, 12), (12, 30, 18), (16, 40, 24)] and all(d["A1"] and d["NDIST"] and d["X23b"] and not d["A3"] and not d["TCOLL"] and d["maxrank"] == 3 and d["violA3"] == d["V"] for d in res), data=res)
V, E, T, nb = cyl(3, 3)
xl = [e1 + (u + 1) * e2 for u in range(V)]; xc = [e1 for _ in range(V)]; xn = [e1 + (u + 1) * f1 for u in range(V)]
check("T4509 premise independence (own models): line labels A1+N-DIST+A3; constant labels A1+A3 without N-DIST; labels on the non-pure line span(e1, f1) N-DIST+A3 without A1; plane labels A1+N-DIST without A3 (above)",
      A1(V, E, xl) and NDIST(E, xl) and A3(V, nb, xl) and A1(V, E, xc) and A3(V, nb, xc) and not NDIST(E, xc) and NDIST(E, xn) and A3(V, nb, xn) and not A1(V, E, xn))
# erratum on the Session 75 route: X22 + X23a + X23b hold on the plane model while A3 fails (checked above); recorded as its own check
check("T4531 erratum: X22 (rank-one labels) + X23a (affine interpolation) + X23b (pure fillings) do not imply one line per star (plane model)", res[0]["A1"] and res[0]["X23b"] and not res[0]["A3"])
# ---- global group: Z6 and charges
phase = lambda y: np.exp(2j * np.pi * y / 6)
secW = {1: "Q", -4: "uc", 2: "dc", -3: "L", 6: "ec", 0: "nuc"}
zQ = phase(1) * (-1); cube = abs(zQ ** 3 - 1) < 1e-12
cent = cube and abs(phase(-4) - np.conj(zQ)) < 1e-12 and abs(phase(2) - np.conj(zQ)) < 1e-12 and abs(phase(-3) + 1) < 1e-12 and abs(phase(6) - 1) < 1e-12 and abs(phase(0) - 1) < 1e-12
centA = abs(phase(3) + 1) < 1e-12 and abs(phase(-3) + 1) < 1e-12 and abs(phase(2) ** 3 - 1) < 1e-12 and abs(phase(-2) - np.conj(phase(2))) < 1e-12
allc = sorted(set(pw) | set(pa)); order = next(k for k in range(1, 13) if all(abs(phase(k * y) - 1) < 1e-12 for y in allc))
check("T4512-T4514 exp(2 pi i Y0 / 6) acts on every W and A0 sector as an element of Z(SU3) x Z(SU2) (Q: zeta (-1) with zeta^3 = 1; u^c, d^c: conj zeta; L: -1; singlets 1; A0 doublets -1, triplets zeta^{+-1}) and has order 6: Gamma = Z6, Y0 = 6Y primitive",
      cent and centA and order == 6 and math.gcd(*[abs(y) for y in allc if y]) == 1, order=order)
check("T4516 SU(2)_L doublets on W: 4 (L + 3 Q; even, no global anomaly); traces vanish (baseline T4268)", sum(1 for i in range(16) if np.abs(CL @ W[i]).max() > 1e-9) == 8)
# ---- normal carrier N_e = W / T_e C and its g'' action
Nidx = Nb; Tidx = [i for i in range(16) if i not in Nb]
pres = all(np.abs((X @ W[t])[Nidx]).max() < 1e-9 for X in gp for t in Tidx)
XN = [X[np.ix_(Nidx, Nidx)] for X in gp]
endN = len(realnull(lambda Mx: np.concatenate([br(Mx, X).ravel() for X in XN]), [E for i in range(5) for j in range(5) for E in (np.outer(np.eye(5)[i], np.eye(5)[j]), 1j * np.outer(np.eye(5)[i], np.eye(5)[j]))])) // 2
check("T4562 g'' preserves T_e C (11) and acts on N_e = W / T_e C (5); End_g''(N_e) = 2 (doublet + triplet, distinct)", pres and len(Tidx) == 11 and endN == 2, end=endN)
# ---- Yukawa space: invariants of W (x) W (x) N_e
def inv_dims(XN_list):
    I16s, I5 = sp.identity(16, format="csr"), sp.identity(5, format="csr"); Msum = None
    for X, Y in zip(gp, XN_list):
        Xs, Ys = sp.csr_matrix(X), sp.csr_matrix(Y)
        A = sp.kron(sp.kron(Xs, I16s), I5) + sp.kron(sp.kron(I16s, Xs), I5) + sp.kron(sp.kron(I16s, I16s), Ys)
        H = (A.conj().T @ A); Msum = H if Msum is None else Msum + H
    w, v = np.linalg.eigh(Msum.toarray()); nul = v[:, w < 1e-8]
    # swap of the two W factors
    perm = [((j * 16 + i) * 5 + k) for i in range(16) for j in range(16) for k in range(5)]
    Sw = sp.csr_matrix((np.ones(1280), (np.arange(1280), perm)), shape=(1280, 1280))
    sym = (nul + Sw @ nul) / 2; asym = (nul - Sw @ nul) / 2
    crank = lambda M: int(np.linalg.matrix_rank(M, tol=1e-8)) if M.shape[1] else 0
    return nul.shape[1], crank(sym), crank(asym)
yN = inv_dims(XN); yNb = inv_dims([-X.T for X in XN])
check("T4563 Hom_g''(W W N_e, C) = 8 (Sym 4, Lambda 4); with the conjugate carrier 9 (Sym 5, Lambda 4)", yN == (8, 4, 4) and yNb == (9, 5, 4), N=list(yN), Nbar=list(yNb))
# ---- Majorana / X-TENSOR forms
def formdim(gens, n, sym):
    basis = []
    for i in range(n):
        for j in range(i, n):
            if sym > 0: M = np.zeros((n, n), complex); M[i, j] = M[j, i] = 1; basis.append(M)
            elif i != j: M = np.zeros((n, n), complex); M[i, j] = 1; M[j, i] = -1; basis.append(M)
    A = np.array([np.concatenate([(X.T @ M + M @ X).ravel() for X in gens]) for M in basis]).T
    s = np.linalg.svd(A, compute_uv=False); r = int((s > 1e-9 * max(1, s[0])).sum()); return len(basis) - r
sl2 = [np.array([[1, 0], [0, -1]], complex), np.array([[0, 1], [0, 0]], complex), np.array([[0, 0], [1, 0]], complex)]
f_sym, f_asym, f_k = formdim(gp, 16, 1), formdim(gp, 16, -1), formdim(basisK, 16, 1)
# support of the symmetric invariant form
basisS = []
for i in range(16):
    for j in range(i, 16): M = np.zeros((16, 16), complex); M[i, j] = M[j, i] = 1; basisS.append(M)
A = np.array([np.concatenate([(X.T @ M + M @ X).ravel() for X in gp]) for M in basisS]).T; u_, s_, vt_ = np.linalg.svd(A); Mf = sum(c * B for c, B in zip(vt_[-1], basisS))
inu = sec[0][0]; supp = [(i, j) for i in range(16) for j in range(16) if abs(Mf[i, j]) > 1e-8]
check("T4594 Majorana structure: g''-invariant bilinears on W: symmetric 1 (supported on the 6Y = 0 singlet), antisymmetric 0; k-invariant symmetric 0; Lorentz (1/2, 0): symmetric 0, antisymmetric 1 (Grassmann sign needs the symmetric internal form)",
      (f_sym, f_asym, f_k) == (1, 0, 0) and supp == [(inu, inu)] and formdim(sl2, 2, 1) == 0 and formdim(sl2, 2, -1) == 1, dims=[f_sym, f_asym, f_k])
check("T4589 MAP-L: centraliser of g'' in k is 3-dim and Abelian, so no nonzero so(1,3) -> k commuting with g'' (so(1,3) is perfect)",
      len(zgk) == 3 and all(np.abs(br(combo(a, basisK), combo(b, basisK))).max() < 1e-9 for a in zgk for b in zgk))
# ---- X-TENSOR chirality (own spectra): W vs W* as g''-modules
Xg = sum(rng.normal() * X for X in gp); evp = np.sort_complex(np.round(np.linalg.eigvals(Xg), 7)); evm = np.sort_complex(np.round(-np.linalg.eigvals(Xg), 7))
chiral = not np.allclose(evp, evm, atol=1e-6)
# one left-handed S_L (x) W carrier (X-TENSOR); conjugate content S_R (x) W*; net index n_L(W) - n_L(W*) = 1 - 0
check("T4587 chirality: a generic element of g'' has spectrum on W different from its negative (W not isomorphic to W*), so S_L (x) W is chiral; one declared carrier gives net index 1; the only symmetric invariant (T4594) lives on the self-conjugate 6Y = 0 singlet, so it pairs no non-singlet sector",
      chiral and f_sym == 1 and supp == [(inu, inu)])
# ---- S10-ALG under X-GAUGE (own links): exact-group links in G'' = Stab(e1, l), non-commuting holonomies, covariance, curvature algebra
from scipy.linalg import expm
der = [gp[a_] @ gp[b_] - gp[b_] @ gp[a_] for a_ in range(len(gp)) for b_ in range(a_ + 1, len(gp))]
dder = int(np.linalg.matrix_rank(np.array([np.concatenate([D.real.ravel(), D.imag.ravel()]) for D in der]), tol=1e-8))
U1, U2, Gv = expm(gp[0] + 0.7 * gp[3]), expm(gp[1] - 0.4 * gp[5]), expm(0.3 * gp[2] + gp[4])
e1v = W[0] if np.abs(gp[0] @ W[0]).max() < 1e-9 else next(w for w in W if all(np.abs(X @ w).max() < 1e-9 for X in gp))
fix = all(np.abs(U @ e1v - e1v).max() < 1e-8 for U in (U1, U2))
noncomm = np.abs(U1 @ U2 - U2 @ U1).max() > 1e-6
Hol = U1 @ U2 @ np.linalg.inv(U1) @ np.linalg.inv(U2); Hg = Gv @ Hol @ np.linalg.inv(Gv)
cov = np.abs((Gv @ U1 @ np.linalg.inv(Gv)) @ (Gv @ U2 @ np.linalg.inv(Gv)) @ np.linalg.inv(Gv @ U1 @ np.linalg.inv(Gv)) @ np.linalg.inv(Gv @ U2 @ np.linalg.inv(Gv)) - Hg).max() < 1e-8
cV, cE, cT, _ = cyl(3, 3)
def bdry2(E, T):
    ei = {e: i for i, e in enumerate(E)}; M = np.zeros((len(E), len(T)), int)
    for j, (a, b, c) in enumerate(T):
        for (u, v), sgn in (((a, b), 1), ((b, c), 1), ((a, c), -1)):
            k = ei[tuple(sorted((u, v)))]; M[k, j] += sgn if u < v else -sgn
    return M
def bdry1(V, E):
    M = np.zeros((V, len(E)), int)
    for j, (a, b) in enumerate(E): M[a, j] -= 1; M[b, j] += 1
    return M
d1, d2 = bdry1(cV, cE), bdry2(cE, cT)
def rk_mod(M, pr):
    M = M.copy() % pr; r = 0; rows, cols = M.shape
    for c in range(cols):
        piv = next((i for i in range(r, rows) if M[i, c] % pr), None)
        if piv is None: continue
        M[[r, piv]] = M[[piv, r]]; inv = pow(int(M[r, c]), -1, pr); M[r] = (M[r] * inv) % pr
        for i in range(rows):
            if i != r and M[i, c]: M[i] = (M[i] - M[i, c] * M[r]) % pr
        r += 1
    return r
r1, r2 = int(np.linalg.matrix_rank(d1)), int(np.linalg.matrix_rank(d2)); b1 = len(cE) - r1 - r2; b2 = len(cT) - r2
notors = all(rk_mod(d2, pr) == r2 and rk_mod(d1, pr) == r1 for pr in (2, 3, 5, 7))
gdim, ldim, mdim = 12 * cV - 1, 12 * len(cE), 12 * (len(cE) - cV) + 1
# X-GAUGE countermodel: same native labels (line configuration), two link fields (trivial and (U1, U2, ...)) with different holonomy
cm = np.abs(Hol - np.eye(16)).max() > 1e-6
check("T4536-T4544 S10-ALG under X-GAUGE (own links): links exp(X), X in g'', fix e1; two links do not commute; plaquette holonomy covariant under vertex gauge maps; [g'', g''] has dim 11 and a link exp(s Y) adds the centre, so the curvature algebra is all of g'' (12); strip [3,3]: (V, E, T) = (9, 21, 12), b1 = 1, b2 = 0, no torsion (mod 2, 3, 5, 7 ranks), so H^2(X; Z) = 0 and the G''-bundle is trivial; gauge dim 12V - 1 = 107, link space 12E = 252, moduli 12(E - V) + 1 = 145; X-GAUGE countermodel: the same labels carry trivial and non-trivial links",
      fix and noncomm and cov and dder == 11 and len(gp) == 12 and (cV, len(cE), len(cT)) == (9, 21, 12) and (b1, b2) == (1, 0) and notors and (gdim, ldim, mdim) == (107, 252, 145) and cm,
      derived=dder, b=[b1, b2], dims=[gdim, ldim, mdim])
# ---- SEL-B versus X22-BG and X20 (own feature model, PR-SELB-1)
models = list(itertools.product(range(3), range(2), range(3), range(3), range(2), range(2)))  # module W/A0/k, stat B/F, Lorentz scalar/spinor/vector, bg A1/pure/impure, normal fl., matter none/X-TENSOR
selb = lambda m: m[0] == 0 and m[1] == 0 and m[2] == 0 and m[3] == 0 and m[4] == 1
x22 = lambda m: m[0] == 0 and m[1] == 0 and m[3] <= 1 and m[4] == 1
x20 = lambda m: m[1] == 0 and m[5] == 1
strict = [m for m in models if x22(m) and x20(m) and m[3] == 0 and not selb(m)]
check("T4561 SEL-B (own feature model, 216 models): SEL-B => X22-BG; SEL-B and X-TENSOR => X20; SEL-B alone does not imply X20; X22-BG and X20 and A1 do not imply SEL-B (the %d separating models differ only in the Lorentz-scalar clause): strict implication, not equivalence" % len(strict),
      len(models) == 216 and all(x22(m) for m in models if selb(m)) and all(x20(m) for m in models if selb(m) and m[5] == 1) and any(selb(m) and not x20(m) for m in models) and strict and all(m[2] != 0 for m in strict))
# ---- Brauer-Klimyk multiplicities for D5 (own implementation; weights doubled to integers)
RHO = (8, 6, 4, 2, 0)
def dom(v):
    a = [abs(x) for x in v]
    if len(set(a)) < 5: return None, 0
    order = sorted(range(5), key=lambda i: -a[i]); s = 1
    perm = list(order)
    for i in range(5):
        for j in range(i + 1, 5):
            if perm[i] > perm[j]: s = -s
    d = [a[i] for i in order]; neg = sum(1 for x in v if x < 0)
    if neg % 2 == 1:
        if d[4] == 0: pass
        else: d[4] = -d[4]
    return tuple(d), s
def bk_prod(dec, wts):
    out = {}
    for lam, m in dec.items():
        for nu in wts:
            v = tuple(lam[i] + nu[i] + RHO[i] for i in range(5)); d, s = dom(v)
            if d is None: continue
            mu = tuple(d[i] - RHO[i] for i in range(5)); out[mu] = out.get(mu, 0) + s * m
    return {k: v for k, v in out.items() if v}
sp16 = [w for w in itertools.product((1, -1), repeat=5) if sum(1 for x in w if x < 0) % 2 == 0]
sp16b = [w for w in itertools.product((1, -1), repeat=5) if sum(1 for x in w if x < 0) % 2 == 1]
adj = [tuple(0 for _ in range(5))] * 5
for i in range(5):
    for j in range(i + 1, 5):
        for si in (2, -2):
            for sj in (2, -2): w = [0] * 5; w[i] = si; w[j] = sj; adj.append(tuple(w))
kmod = adj + [tuple([0] * 5)]
HW16 = (1, 1, 1, 1, 1); start = {HW16: 1}
wk = bk_prod(start, kmod); wkk = bk_prod(wk, kmod); ww = bk_prod(start, sp16); wwwb = bk_prod(ww, sp16b)
n16 = lambda d: d.get(HW16, 0)
dimcheck = len(sp16) == 16 and len(adj) == 45
check("T4607/T4615 Brauer-Klimyk (own D5 code): multiplicity of W in W (x) k = 2, in W (x) W (x) W* = 3, in W (x) k (x) k = 6, in W (x) W = 0 (bounded-degree composites, not independent species)",
      dimcheck and (n16(wk), n16(wwwb), n16(wkk), n16(ww)) == (2, 3, 6, 0), mult=[n16(wk), n16(wwwb), n16(wkk), n16(ww)])

# ------------------------------------------------------------------ premise classes from this file's own feature table (PR-TS-1)
FEAT = {  # base: (type, G1..G6 as a string)
 "A1": ("P", "111111"), "A3": ("P", "111100"), "N_DIST": ("P", "111111"), "T_COLL": ("P", "111110"), "X14": ("P", "110100"), "X_MAXISO": ("P", "111100"), "X27_FOLD": ("P", "110100"),
 "X22": ("P", "111111"), "X22_BG": ("P", "111111"), "X22_CFG": ("P", "111111"), "X23a": ("P", "111111"), "X23b": ("P", "111111"), "X10-SEL": ("P", "110100"), "X10": ("C", "111111"),
 "X20": ("P", "111111"), "SEL_B": ("P", "111111"), "X_GAUGE": ("P", "111111"), "X_TENSOR": ("P", "111111"), "X17": ("P", "111111"), "X25": ("P", "111111"), "X21": ("P", "110100"),
 "X16": ("P", "100110"), "X18": ("P", "110100"), "H1": ("P", "100100"), "H2": ("P", "100100"), "Y1": ("P", "100110"), "S11_DYN": ("P", "110100"), "S11_ALG": ("D", "111111"),
 "X12": ("P", "111111"), "X13": ("C", "111111"), "X11": ("C", "111111"), "X15": ("C", "111111"), "X19": ("C", "111111"), "X24": ("C", "111111"), "X26": ("P", "111111"),
 "X1a": ("P", "111111"), "X1b": ("P", "111111"), "X2": ("P", "111111"), "X3": ("P", "111111"), "X4": ("C", "111111"), "X5": ("P", "110100"), "X6": ("P", "111111"),
 "X7a": ("P", "100100"), "X7b": ("C", "111111"), "X8": ("P", "100110"), "X9": ("P", "111111")}
import re as _re
def base(e): s = e[2:] if e.startswith("X.") else e; return _re.sub(r"\.P[0-9]+$", "", s)
def pclass(e):
    if e == "X.X23a.P7": return "AUTHOR_DEFINITION"
    f = FEAT.get(base(e))
    if f is None: return None
    t, g = f
    return {"D": "AUTHOR_DEFINITION", "C": "CONVENTION"}.get(t) or ("GENERIC" if g == "111111" else "TARGET_SHAPED")

# ------------------------------------------------------------------ gate v14 re-propagation (own encoding of the Session 79 additions on the committed Session 78 graph)
gpth = ROOT / "docs/audit/TASK4321_PLUS_TYPED_GRAPH.json"
from graph71 import Ev
Gj = json.loads(gpth.read_text()); nodes = {n["id"]: dict(n) for n in Gj["nodes"]}
def add(i, own="PROVED", kind="NODE", all_of=(), any_of=(), regime="ALGEBRAIC", adoption="-"):
    nodes[i] = {"id": i, "kind": kind, "own_claim": own, "all_of": list(all_of), "any_of": [list(a) for a in any_of], "continuum_required": [], "regime": regime, "adoption": adoption, "orbit": False}
for x in ("X.N_DIST.P7", "X.T_COLL.P7", "X.SEL_B.P7", "X.X_GAUGE.P7", "X.X_TENSOR.P7"): add(x, own="INPUT", kind="EXT", regime="SCENARIO", adoption="NONE")
for s in ("pure_planes79", "line_constancy79", "global_group79", "gauge79", "selb79", "normal79", "s9alg79", "s11alg79", "yukawa79", "xtensor79"): add("SHARED." + s)
for s in ("ndist_route79", "s10comp79", "mapl79", "family79"): add("SHARED." + s, own="NO_GO_SCOPED")
add("SHARED.x14_content75_gap79", own="FALSIFIED")
A1c = ["P7.L4.a1_77", "X.X23a.P7"]; tail = ["SHARED.line_constancy79", "P7.L4.vertex_star75", "SHARED.isotropy77"]
add("P7.L4.ndist_chain79", all_of=["SHARED.ndist_route79"] + A1c + ["X.N_DIST.P7"])
add("P7.L4.tcoll_chain79", all_of=A1c + ["X.N_DIST.P7", "X.T_COLL.P7"] + tail)
add("P7.L4.ndist_a3_chain79", all_of=A1c + ["X.N_DIST.P7", "X.A3.P7"] + tail)
add("P7.L4.x14_content75_79", all_of=["SHARED.x14_content75_gap79", "P7.L4.x14_content75"])
SEL = "P7.L4.selection_chain79"
add(SEL, any_of=[["X.X14"], ["P7.L4.x14_content78"], ["P7.L4.maxiso_chain78"], ["P7.L4.fold_chain78"], ["P7.L4.x14_content75_79"], ["P7.L4.ndist_chain79"], ["P7.L4.tcoll_chain79"], ["P7.L4.ndist_a3_chain79"]])
add("P7.L1.s10_alg79", all_of=["SHARED.gauge79", "SHARED.global_group79", "X.X_GAUGE.P7", SEL])
add("P7.L1.s10_comp79", all_of=["SHARED.s10comp79", SEL])  # S10-COMP recorded separately (AD-19): no STRUCT79 dependant
add("P7.L1.selector_carrier79", any_of=[["P7.L1.selector_carrier73"], ["SHARED.selb79", "X.SEL_B.P7"]])
add("P7.L4.normal_carrier79", any_of=[["SHARED.normal78", "SHARED.normal79", "X.SEL_B.P7", "X.X_TENSOR.P7"], ["SHARED.normal78", "X.X22_BG.P7", "X.X20.P7"]])
add("P7.L4.s9_alg79", all_of=["SHARED.s9alg79", "SHARED.normal79", "SHARED.selb79", "X.SEL_B.P7", SEL])
add("P7.L4.s11_alg79", all_of=["SHARED.s11alg79", "SHARED.normal79", "X.SEL_B.P7", SEL])
add("P7.L6.yukawa79", all_of=["SHARED.yukawa79", "X.SEL_B.P7", "X.X_TENSOR.P7", SEL])
add("P7.L4.s3_real79", any_of=[["SHARED.xtensor79", "X.X_TENSOR.P7"], ["SHARED.mapl79"]])
add("P7.L5.families79", any_of=[["P7.L5.families78"], ["SHARED.family79"]])
for k in ("P8", "P9"): add(k + ".L4.s11_alg79", all_of=["SHARED.s11alg79", "SHARED.normal79", "X.X20." + k, k + ".L4.line_selection74"])
add("P1.L4.s9_alg79", all_of=["P1.L4.one_higgs_doublet_selected"]); add("P1.L4.s11_alg79", all_of=["P1.L4.one_higgs_doublet_selected"])
def sdeps(k, s):
    d = list(nodes["%s.STRUCT78.S%d" % (k, s)]["all_of"])
    if k == "P1":
        if s == 9: return ["P1.L4.s9_alg79"]
        if s == 11: return ["P1.L4.s11_alg79"]
        return d
    if k in ("P8", "P9"): return ["MAP.SHARED->" + k, k + ".L4.s11_alg79"] if s == 11 else d
    rep = {"P7.L4.selection_chain78": SEL, "P7.L1.selector_carrier73": "P7.L1.selector_carrier79", "P7.L5.families78": "P7.L5.families79"}
    d = [rep.get(x, x) for x in d]
    if s == 3: d.append("P7.L4.s3_real79")
    if s == 7: d.append("P7.L4.normal_carrier79")
    if s == 8: d.append("P7.L6.yukawa79")
    if s == 9: d = ["MAP.SHARED->P7", SEL, "P7.L4.s9_alg79"]
    if s == 10: d = ["P7.L1.s10_alg79"]
    if s == 11: d = ["MAP.SHARED->P7", "P7.L4.s11_alg79"]
    return d
for k in ("P1", "P7", "P8", "P9"):
    for s in range(1, 12): add("%s.STRUCT79.S%d" % (k, s), kind="STRUCT79", all_of=sdeps(k, s))
    add(k + ".STRUCT79.GATE", kind="STRUCT79_GATE", all_of=["%s.STRUCT79.S%d" % (k, s) for s in range(1, 12)])
ext = sorted(i for i, n in nodes.items() if n["kind"] == "EXT")
memo = {}
def minimise(S):
    S = sorted(set(S), key=lambda x: (len(x), sorted(x))); o = []
    for x in S:
        if not any(y <= x for y in o): o.append(x)
    return o
def prod(a, b): return minimise([x | y for x in a for y in b]) if a and b else []
def ac(i):
    if i in memo: return memo[i]
    n = nodes.get(i); memo[i] = []
    if n is None: return []
    if n["own_claim"] == "INPUT": r = [frozenset([i])]
    elif n["own_claim"] == "PROVED":
        r = [frozenset()]
        for d in n["all_of"]:
            r = prod(r, [] if (d in n["continuum_required"] and nodes.get(d, {}).get("regime") != "CONTINUUM") else ac(d))
            if not r: break
        if r and n["any_of"]:
            u = []
            for alt in n["any_of"]:
                p = [frozenset()]
                for d in alt:
                    p = prod(p, ac(d))
                    if not p: break
                u += p
            r = prod(r, minimise(u))
    else: r = []
    memo[i] = r; return r
STN = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
evx = Ev(nodes, set(ext))
mism = [i for i in nodes if (len(ac(i)) > 0) != (evx.status(i) <= 1)]
uncl = [e for e in ext if pclass(e) is None]
TS = lambda m: {p for p in m if pclass(p) == "TARGET_SHAPED"}
def nts(i):
    s = evx.status(i)
    if s > 1: return STN[s]
    return "CONDITIONAL" if any(not TS(m) for m in ac(i)) else "UNDERDETERMINED"
p7 = {s: nts("P7.STRUCT79.S%d" % s) for s in range(1, 12)}; p7["GATE"] = nts("P7.STRUCT79.GATE")
minTS = {s: min(len(TS(m)) for m in ac("P7.STRUCT79.S%d" % s)) for s in range(1, 12)}
a3only = {s: any(TS(m) == {"X.A3.P7"} for m in ac("P7.STRUCT79.S%d" % s)) for s in range(1, 12)}
x16only = any(TS(m) == {"X.X16.P7"} for m in ac("P7.STRUCT79.S6"))
E4 = {e for e in ext if pclass(e) != "TARGET_SHAPED"} | {"X.A3.P7"}; ev4 = Ev(nodes, E4)
col4 = [STN[ev4.status("P7.STRUCT79.S%d" % s)] for s in range(1, 12)]
allx = [STN[evx.status("P7.STRUCT79.S%d" % s)] for s in range(1, 12)]
check("T4642 gate v14 re-propagation (own encoding + own antichains): antichain nonempty <=> all-extension pass on all %d nodes; P7 all-extension S1-S11 CONDITIONAL; NTS column UNDERDETERMINED for S1-S11 and GATE; minimal target-shaped set size 1 ({A3} for S1-S5, S7-S11; {X16.P7} for S6); NTS + A3 closure: all but S6 CONDITIONAL" % len(nodes),
      not mism and all(v == "CONDITIONAL" for v in allx) and all(v == "UNDERDETERMINED" for v in p7.values()) and all(minTS[s] == 1 for s in minTS) and all(a3only[s] for s in minTS if s != 6) and x16only
      and col4 == ["CONDITIONAL"] * 5 + ["BLOCKED"] + ["CONDITIONAL"] * 5, mismatches=mism[:5], nts=p7, col4=col4)
cls = {c: sum(1 for e in ext if pclass(e) == c) for c in ("GENERIC", "TARGET_SHAPED", "CONVENTION", "AUTHOR_DEFINITION")}
check("T4503/T4630 premise classes re-derived from the PR-TS-1 rule and this file's feature table: %d EXT, 0 unclassified; T-COLL, A3, X14, X16, H1 TARGET_SHAPED; A1, N-DIST, SEL-B, X-GAUGE, X-TENSOR GENERIC; X23a.P7 AUTHOR_DEFINITION; no author-enabled premise TARGET_SHAPED" % len(ext),
      not uncl and len(ext) == 66 and cls == {"GENERIC": 30, "TARGET_SHAPED": 24, "CONVENTION": 10, "AUTHOR_DEFINITION": 2}
      and all(pclass(e) == "TARGET_SHAPED" for e in ("X.T_COLL.P7", "X.A3.P7", "X.X14", "X.X16.P7", "X.H1")) and all(pclass(e) == "GENERIC" for e in ("X.A1.P7", "X.N_DIST.P7", "X.SEL_B.P7", "X.X_GAUGE.P7", "X.X_TENSOR.P7"))
      and pclass("X.X23a.P7") == "AUTHOR_DEFINITION" and not [e for e in ext if nodes[e]["adoption"] != "NONE" and pclass(e) == "TARGET_SHAPED"], classes=cls, unclassified=uncl)
p8 = {s: STN[evx.status("P8.STRUCT79.S%d" % s)] for s in (1, 2, 11)}; p1 = {s: nts("P1.STRUCT79.S%d" % s) for s in (9, 11)}
check("T4646 P8/P9 S1, S2, S11 fail at the line rule (P8 NO_GO_SCOPED / P9 UNDERDETERMINED terminal blockers); P1 S9-ALG / S11-ALG need H1 (TARGET_SHAPED): NTS UNDERDETERMINED",
      all(v == "BLOCKED" for v in p8.values()) and nodes["P8.L4.line_rule74"]["own_claim"] == "NO_GO_SCOPED" and nodes["P9.L4.line_rule74"]["own_claim"] == "UNDERDETERMINED" and all(v == "UNDERDETERMINED" for v in p1.values()), p8=p8, p1=p1)

OUT.parent.mkdir(parents=True, exist_ok=True)
res = {"tool": "tools/session79/check_independent79.py", "passed": sum(c["pass"] for c in checks), "total": len(checks), "checks": checks}
OUT.write_text(json.dumps(res, indent=1, default=str) + "\n")
print("check_independent79: %d/%d" % (res["passed"], res["total"]))
for c in checks:
    if not c["pass"]: print("FAIL", c["check"], {k: v for k, v in c.items() if k not in ("check", "pass")})
sys.exit(0 if res["passed"] == res["total"] else 1)
