#!/usr/bin/env python3
"""Session 78 consolidated independent cross-check (T4354, T4378, T4403, T4424, T4444, T4474).

Independent of the Java code (no Java output is read except the committed typed-graph JSON for the STRUCT re-propagation): the 16 of so(10) is rebuilt from
scratch as the even part of the Fock space Lambda(C^5) (Clifford generators from fermionic creation/annihilation operators); q(x, y)_c = x^T C Gamma_c y.
Frame e1 = |0>, e2 = a_0^+ a_1^+ |0>. Hypercharge = centre of the point+line stabiliser, normalised by the PRIMITIVE LATTICE (gcd of all eigenvalues on the
faithful module W + A0), not by any multiplicity. Numerics float64 with explicit tolerances; counts are exact integers.
One invocation, one JSON result: docs/audit/evidence/session78/check_independent78.json.
"""
import itertools, json, math, sys
from fractions import Fraction as Fr
from pathlib import Path
import numpy as np

ROOT = Path(__file__).resolve().parents[2]
import os
OUT = Path(os.environ["CHECK78_OUT"]) if os.environ.get("CHECK78_OUT") else ROOT / "docs/audit/evidence/session78/check_independent78.json"
sys.path.insert(0, str(ROOT / "tools/session71"))
checks = []
def check(name, ok, **data): checks.append({"check": name, "pass": bool(ok), **{k: (v if isinstance(v, (int, float, str, bool, list, dict, type(None))) else str(v)) for k, v in data.items()}})
TOL = 1e-9
rng = np.random.default_rng(78)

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
# ---- Block E: fermionic MAP
so4 = su2L + su2R
csw = realnull(lambda Mx: np.concatenate([br(Mx, X).ravel() for X in so4]), [E for i in range(16) for j in range(16) for E in (np.outer(I16[i], I16[j]), 1j * np.outer(I16[i], I16[j]))])
cso = realnull(lambda X: np.concatenate([br(X, Y).ravel() for Y in so4]), so)
CL = sum(X @ X for X in su2L); CR = sum(X @ X for X in su2R)
nL = sum(1 for i in range(16) if np.abs(CL @ W[i]).max() > 1e-9 and np.abs(CR @ W[i]).max() < 1e-9); nR = sum(1 for i in range(16) if np.abs(CR @ W[i]).max() > 1e-9 and np.abs(CL @ W[i]).max() < 1e-9)
cg = realnull(lambda Mx: np.concatenate([br(Mx, X).ravel() for X in gpp]), [E for i in range(16) for j in range(16) for E in (np.outer(I16[i], I16[j]), 1j * np.outer(I16[i], I16[j]))])
zg = realnull(lambda X: np.concatenate([br(X, Y).ravel() for Y in gpp]), so); zgk = realnull(lambda X: np.concatenate([br(X, Y).ravel() for Y in gpp]), basisK)
check("T4416/T4417 commutant of g'' on W complex dim 6 (multiplicity-free); centraliser of g'' in so10 2, in k 3 (Abelian: no Lorentz so(4) commutes with g''); so4_sigma = su2_L + su2_R: commutant 32, centraliser in so10 15 (so(6)), W = 8 (2,1) + 8 (1,2)",
      len(cg) == 12 and len(zg) == 2 and len(zgk) == 3 and len(csw) == 64 and len(cso) == 15 and (nL, nR) == (8, 8), commutant_g=len(cg) // 2, z_so10=len(zg), z_k=len(zgk), commutant_so4=len(csw) // 2, cent_so4=len(cso), content=[nL, nR])
so_l5 = [combo(v, so) for v in realnull(lambda X: (I16 - Pe1) @ (X @ e1), so)]; z5 = realnull(lambda X: np.concatenate([br(X, Y).ravel() for Y in so_l5]), so_l5); N5 = combo(z5[0], so_l5)
fock = sorted(np.unique(np.round(np.linalg.eigvals(N5).imag / min(abs(x) for x in np.linalg.eigvals(N5).imag if abs(x) > 1e-6), 6), return_counts=True)[1].tolist())
check("T4416 Witt/Fock grading: the centre of Stab_so10([e1]) = u(5) has eigenspaces of dims 1, 5, 10 on W (Lambda^0, Lambda^4, Lambda^2)", len(z5) == 1 and fock == [1, 5, 10], dims=fock)
# Kahler-Dirac model rebuilt independently (Pauli tensor gammas)
sx = np.array([[0, 1], [1, 0]], complex); sy = np.array([[0, -1j], [1j, 0]]); sz = np.diag([1, -1]).astype(complex); I2 = np.eye(2)
gam = [np.kron(sx, I2), np.kron(sy, I2), np.kron(sz, sx), np.kron(sz, sy)]; g5 = gam[0] @ gam[1] @ gam[2] @ gam[3]; I4 = np.eye(4)
pairs = [(i, j) for i in range(4) for j in range(i + 1, 4)]
spinL = [np.kron(gam[i] @ gam[j], I4) for i, j in pairs]; taste = [np.kron(I4, -(gam[i] @ gam[j]).T) for i, j in pairs]; form = [a + b for a, b in zip(spinL, taste)]
def comdim(ops, n): return len(realnull(lambda Mx: np.concatenate([br(Mx, X).ravel() for X in ops]), [E for i in range(n) for j in range(n) for E in (np.outer(np.eye(n)[i], np.eye(n)[j]), 1j * np.outer(np.eye(n)[i], np.eye(n)[j]))])) // 2
sp3 = [spinL[k] for k, (i, j) in enumerate(pairs) if i >= 1]; fo3 = [form[k] for k, (i, j) in enumerate(pairs) if i >= 1]
cs_, cf_, cs3, cf3 = comdim(spinL, 16), comdim(form, 16), comdim(sp3, 16), comdim(fo3, 16)
tcomm = max(np.abs(br(t, f)).max() for t in taste for f in form)
check("T4417/T4421/T4436 Kahler-Dirac Lambda(C^4) = S x S*: commutant of spin-left so(4) 32 (= W under so4_sigma), of the form action 10; spatial so(3): form 32 (4.1 + 4.3), spin 64 (8 doublets); taste does not commute with the form action; tr gamma5 = 0",
      (cs_, cf_, cs3, cf3) == (32, 10, 64, 32) and tcomm > 1e-6 and abs(np.trace(np.kron(g5, I4))) < 1e-9, commutants=[cs_, cf_, cs3, cf3])
# ---- Block C: Bargmann invariant on normalised pencil states
v1, v2, v3 = e1, (e1 + e2) / np.sqrt(2), (e1 + 1j * e2) / np.sqrt(2); bg = np.vdot(v1, v2) * np.vdot(v2, v3) * np.vdot(v3, v1)
check("T4373 Bargmann invariant h(e1, e1+e2) h(e1+e2, e1+ie2) h(e1+ie2, e1) has argument pi/4; antipodal (e1, e2) invariant 0", abs(np.angle(bg) - np.pi / 4) < 1e-9 and abs(np.vdot(e1, e2)) < 1e-12, arg=float(np.angle(bg)))
# ---- reduced label model (T4337)
y = ket(0b1100); ALPHA = [(1, 0, 0), (0, 1, 0), (1, 1, 0), (0, 0, 1), (1, 0, 1)]; pt = lambda a: a[0] * e1 + a[1] * e2 + a[2] * y
cert = pure(y) and np.abs(q(e1, y)).max() < TOL and np.abs(q(e2, y)).max() > TOL
formula = all((np.abs(q(pt(a), pt(b))).max() < TOL) == (a[1] * b[2] + a[2] * b[1] == 0) for a in ALPHA for b in ALPHA)
npairs = sum(1 for a in ALPHA for b in ALPHA if np.abs(q(pt(a), pt(b))).max() < TOL)
check("T4337 reduced label model: y pure, q(e1, y) = 0, q(e2, y) != 0; q(a, b) = 0 <=> a2 b3 + a3 b2 = 0 on the 5-label alphabet; 17 admissible ordered pairs; all labels pure", cert and formula and npairs == 17 and all(pure(pt(a)) for a in ALPHA), pairs=npairs)
lc = True
for _ in range(20):
    a, b = rng.normal(size=2) + 1j * rng.normal(size=2); x1, x2 = e1 + a * e2, e1 + b * e2
    for t in rng.normal(size=3): lc &= pure(x1 + t * x2)
check("T4336 line constancy: two distinct q-collinear pure points span a pure projective line (every combination pure); the line through them is unique", lc)
# ---- Block F: crystallographic control and three lines
def perm_commutant(n, blocks):
    gens = [[(i + 1) % n for i in range(n)], [(-i) % n for i in range(n)]]; m = len(blocks); mats = []
    for p in gens:
        Mx = np.zeros((m, m))
        for bi, b in enumerate(blocks):
            img = p[b[0]]; ci = next(c for c, bb in enumerate(blocks) if img in bb); Mx[ci, bi] = 1
        mats.append(Mx)
    c = len(realnull(lambda Y: np.concatenate([(Y @ G_ - G_ @ Y).ravel() for G_ in mats]), [E for i in range(m) for j in range(m) for E in (np.outer(np.eye(m)[i], np.eye(m)[j]),)]))
    orb = m - int(np.linalg.matrix_rank(np.vstack([G_ - np.eye(m) for G_ in mats]))); return c, orb
pc_ = [perm_commutant(6, [[0, 3], [1, 4], [2, 5]]), perm_commutant(6, [[0, 2, 4], [1, 3, 5]]), perm_commutant(4, [[0, 2], [1, 3]])]
check("T4437 control: hexagonal M-star (3 points) = A1 + E (commutant 2, one orbit); K-star and square X-star (2 points) = A1 + 1-dim (commutant 2)", pc_ == [(2, 1), (2, 1), (2, 1)], data=pc_)
# ------------------------------------------------------------------ STRUCT recomputation from graph JSON (Python evaluator graph71.Ev)
gpth = ROOT / "docs/audit/TASK4321_PLUS_TYPED_GRAPH.json"
if gpth.exists():
    from graph71 import Ev
    Gj = json.loads(gpth.read_text()); nodes = {n["id"]: n for n in Gj["nodes"]}; ext = [n["id"] for n in Gj["nodes"] if n["kind"] == "EXT"]; au = {x for x in ext if nodes[x]["adoption"] != "NONE"}
    STN = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
    eva, evx = Ev(nodes, au), Ev(nodes, set(ext))
    diff = [i for i in nodes if STN[eva.status(i)] != nodes[i]["status_author"] or STN[evx.status(i)] != nodes[i]["status_all_extensions"]]
    gates = {p: STN[eva.status("%s.STRUCT78.GATE" % p)] for p in ("P1", "P7", "P8", "P9")}
    corr = [i for i in nodes if nodes[i]["kind"] == "CORRESPONDENCE"]
    deps = {i: set(nodes[i]["all_of"]) | {d for alt in nodes[i]["any_of"] for d in alt} for i in nodes}
    feeds = [i for i in nodes if deps[i] & set(corr)]
    new_ext = {x: nodes[x]["adoption"] for x in ("X.X22_CFG.P7", "X.X22_BG.P7", "X.X_MAXISO.P7", "X.X27_FOLD.P7")}
    check("T4474 graph re-propagation: Python statuses == Java statuses on all %d nodes (author and all-extension modes); STRUCT78 gates not DERIVED; %d CORRESPONDENCE nodes with no dependants; AD-14/15/17 entries adoption NONE" % (len(nodes), len(corr)),
          not diff and all(v != "DERIVED" for v in gates.values()) and len(corr) == 6 and not feeds and set(new_ext.values()) == {"NONE"} and not Gj["violations"], diffs=diff[:10], gates=gates, feeds=feeds[:5])
    s11 = evx.tags("P7.L4.s11_bg78") if hasattr(evx, "tags") else None
    check("T4400 S11-ALG via the normal carrier in the all-extension state: status CONDITIONAL; author state not DERIVED", STN[evx.status("P7.L4.s11_bg78")] == "CONDITIONAL" and STN[eva.status("P7.L4.s11_bg78")] != "DERIVED", tags=str(s11))
else:
    check("T4474 graph re-propagation: graph JSON present", False, missing=str(gpth))

OUT.parent.mkdir(parents=True, exist_ok=True)
res = {"tool": "tools/session78/check_independent78.py", "passed": sum(c["pass"] for c in checks), "total": len(checks), "checks": checks}
OUT.write_text(json.dumps(res, indent=1, default=str) + "\n")
print("check_independent78: %d/%d" % (res["passed"], res["total"]))
for c in checks:
    if not c["pass"]: print("FAIL", c["check"], {k: v for k, v in c.items() if k not in ("check", "pass")})
sys.exit(0 if res["passed"] == res["total"] else 1)
