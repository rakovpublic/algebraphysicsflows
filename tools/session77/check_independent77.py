#!/usr/bin/env python3
"""Session 77 consolidated independent cross-check (T4185, T4206, T4226, T4249, T4274, T4290).

Independent of the Java code (no Java output is read except the committed typed-graph JSON for the STRUCT re-propagation): the 16 of so(10) is rebuilt from
scratch as the even part of the Fock space Lambda(C^5) (Clifford generators from fermionic creation/annihilation operators); q(x, y)_c = x^T C Gamma_c y.
Frame e1 = |0>, e2 = a_0^+ a_1^+ |0>. Hypercharge = centre of the point+line stabiliser, normalised by the PRIMITIVE LATTICE (gcd of all eigenvalues on the
faithful module W + A0), not by any multiplicity. Numerics float64 with explicit tolerances; counts are exact integers.
One invocation, one JSON result: docs/audit/evidence/session77/check_independent77.json.
"""
import itertools, json, math, sys
from fractions import Fraction as Fr
from pathlib import Path
import numpy as np

ROOT = Path(__file__).resolve().parents[2]
import os
OUT = Path(os.environ["CHECK77_OUT"]) if os.environ.get("CHECK77_OUT") else ROOT / "docs/audit/evidence/session77/check_independent77.json"
sys.path.insert(0, str(ROOT / "tools/session71"))
checks = []
def check(name, ok, **data): checks.append({"check": name, "pass": bool(ok), **{k: (v if isinstance(v, (int, float, str, bool, list, dict, type(None))) else str(v)) for k, v in data.items()}})
TOL = 1e-9
rng = np.random.default_rng(77)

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
# ------------------------------------------------------------------ T4167 / T4166 (Block A)
col = {(i, j): np.abs(q(W[i], W[j])).max() < TOL for i in range(16) for j in range(16) if i != j}
agree = all(col[(i, j)] == (capdim(L(W[i]), L(W[j])) == 3) == pure(W[i] + W[j]) for (i, j) in col)
orth = sum(1 for i in range(16) for j in range(i + 1, 16) if not col[(i, j)])
ncol = sum(1 for i in range(16) for j in range(i + 1, 16) if col[(i, j)])
caps = sorted(set(capdim(L(W[i]), L(W[j])) for (i, j) in col))
check("T4167 weight pairs: q(x, y) = 0 <=> dim(L_x cap L_y) = 3 <=> x + y pure (all 240 ordered pairs); non-collinear weight pairs have cap 1", agree and caps == [1, 3], collinear=ncol, noncollinear=orth, caps=caps)
check("T4246/T4173 collinear weight pairs 80 = 16 x 10 / 2, non-collinear 40; lines through e1 = 10 = chi(Gr(2,5))", ncol == 80 and orth == 40 and sum(col[(0, j)] for j in range(1, 16)) == 10)
tri = [(i, j, k) for i, j, k in itertools.combinations(range(16), 3)]
edge = [t for t in tri if col[(t[0], t[1])] and col[(t[0], t[2])] and col[(t[1], t[2])]]
def face_pure(t):
    for _ in range(4):
        w = rng.dirichlet(np.ones(3)); 
        if not pure(sum(wi * W[i] for wi, i in zip(w, t))): return False
    return True
fp = [t for t in tri if face_pure(t)]
check("T4166 Whitney polarisation on weight triangles: face-pure <=> all three edges pure (q(x,x) = sum_{i<j} 2 t_i t_j q(v_i, v_j)); counts equal", set(fp) == set(edge), all_edge=len(edge), face_pure=len(fp), triples=len(tri))
rk = []
for k in range(1, 6):
    pts = rng.dirichlet(np.ones(k + 1), size=40); mons = [(i, j) for i in range(k + 1) for j in range(i, k + 1)]
    rk.append(int(np.linalg.matrix_rank(np.array([[p[i] * p[j] for i, j in mons] for p in pts]))))
check("T4166 converse: quadratic forms on a k-simplex are determined by barycentric values; rank (k+1)(k+2)/2 for k = 1..5", rk == [(k + 1) * (k + 2) // 2 for k in range(1, 6)], ranks=rk)
# ------------------------------------------------------------------ T4171 hard core (outcome ii)
two = [(j, k) for j in range(1, 16) for k in range(j + 1, 16) if col[(0, j)] and col[(0, k)] and col[(j, k)] and rrank([W[0], W[j], W[k]]) == 3]
check("T4171 admissible cone-plane triangles at e1 with two different lines through e1 exist (pairwise collinear weight triples): one line per star is not forced (A3 not native)", len(two) > 0, count=len(two))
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
check("T4168 stabilisers: so10 e1 24 (su5), so10 line 25 (u5), point+line 12; in k = so10 + u1: vector 25, line 26, point+line 13", (len(st_e1), len(so_l), len(st_p1), len(sk_v), len(sk_l), len(sk_p)) == (24, 25, 12, 25, 26, 13), dims=[len(st_e1), len(so_l), len(st_p1), len(sk_v), len(sk_l), len(sk_p)])
comm = realnull(lambda Mx: np.concatenate([(Mx @ X - X @ Mx).ravel() for X in SW]), [E for i in range(16) for j in range(16) for E in (np.outer(np.eye(16)[i], np.eye(16)[j]), 1j * np.outer(np.eye(16)[i], np.eye(16)[j]))])
check("T4169 commutant of so(10) on W = C (real dim 2): the only native complex structure is i; no native object selects e1, J or a line", len(comm) == 2, real_dim=len(comm))
# primitive hypercharge lattice
zdiag = np.abs(Z - np.diag(np.diag(Z))).max() < 1e-9  # the centre element is diagonal on the Fock weight basis
evW = np.diag(Z).imag; evA = np.linalg.eigvals(ZV).imag; ref = min(abs(x) for x in np.concatenate([evW, evA]) if abs(x) > 1e-6)
prim = rat(np.concatenate([evW, evA]), ref); pw, pa = prim[:16], prim[16:]
flipY = 1
if dict(zip(*np.unique(pw, return_counts=True))).get(1, 0) != 6: pw = [-x for x in pw]; pa = [-x for x in pa]; flipY = -1
mW = {int(k): int(v) for k, v in zip(*np.unique(pw, return_counts=True))}; mA = {int(k): int(v) for k, v in zip(*np.unique(pa, return_counts=True))}
check("T4267 primitive hypercharge from the faithful lattice (gcd over W + A0, no multiplicity normalisation): W {-4:3, -3:2, 0:1, 1:6, 2:3, 6:1}, A0 {+-3:2, +-2:3}, gcd 1",
      zdiag and mW == {-4: 3, -3: 2, 0: 1, 1: 6, 2: 3, 6: 1} and mA == {-3: 2, -2: 3, 2: 3, 3: 2}, W=mW, A0=mA)
sec = {}
for i in range(16): sec.setdefault(pw[i], []).append(i)
dims = sorted(len(v) for v in sec.values())
check("T4266 six g''-sectors of W (distinct primitive charges) with dims {1, 1, 2, 3, 3, 6}", dims == [1, 1, 2, 3, 3, 6], dims=dims)
# anomaly traces on W (computed directly)
gD = realnull(lambda X: np.concatenate([(X @ Z - Z @ X).ravel()]), st_p1)  # whole g'' (Z central)
gp = [combo(v, st_p1) for v in gD]
Y6 = Z / (1j * ref) * flipY
ders = []
for a_ in range(len(gp)):
    for b_ in range(a_ + 1, len(gp)): ders.append(gp[a_] @ gp[b_] - gp[b_] @ gp[a_])
Xr = [combo(rng.normal(size=len(ders)), ders) for _ in range(3)]
tr1, tr3 = abs(np.trace(Y6)), abs(np.trace(Y6 @ Y6 @ Y6)); mix = max(abs(np.trace(Y6 @ X @ X)) for X in Xr); cub = max(abs(np.trace(X @ X @ X)) for X in Xr)
check("T4268 anomaly traces on W: tr Y = 0, tr Y^3 = 0, tr Y X^2 = 0 and tr X^3 = 0 for X in [g'', g'']", max(tr1, tr3, mix, cub) < 1e-6, trY=float(tr1), trY3=float(tr3), mixed=float(mix), cubic=float(cub))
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
check("T4270 u(1)_em = centre of Stab_g''(Higgs doublet vector) (dim 9 = su3 + u1): 3Q multiplicities on W {-3:1, -2:3, -1:3, 0:2, 1:3, 2:3, 3:1}", len(cs) == 9 and cq == {-3: 1, -2: 3, -1: 3, 0: 2, 1: 3, 2: 3, 3: 1}, stab=len(cs), counts=cq)
# B - L: centraliser of g'' in so(10) is 2-dim; the element killing the A0 doublets
zso = realnull(lambda X: np.concatenate([(X @ Y - Y @ X).ravel() for Y in st_p1]), so); C = [combo(v, so) for v in zso]; CA = [combo(v, SV) for v in zso]
hd = [vA[:, i] for i in hidx]
bl = realnull(lambda X: np.concatenate([X @ h for h in hd]), CA)
blc = None
if len(bl) == 1:
    BL = combo(bl[0], C); lam = {n: np.vdot(W[sec[n][0]], BL @ W[sec[n][0]]).imag for n in sec}; r0 = min(abs(v) for v in lam.values() if abs(v) > 1e-9)
    ints = dict(zip(lam.keys(), rat(list(lam.values()), r0))); sg = 1 if ints[1] > 0 else -1; blc = {int(n): sg * v for n, v in ints.items()}
check("T4273 z_so10(g'') dim 2; unique B-L (kills the A0 doublets); primitive B-L per 6Y sector {-3:-3, 2:-1, -4:-1, 1:1, 6:3, 0:3}", len(zso) == 2 and blc == {-3: -3, 2: -1, -4: -1, 1: 1, 6: 3, 0: 3}, zso=len(zso), BL=blc)
# S11-ALG separation
Hm = np.array(hd).T; PD = Hm @ np.linalg.pinv(Hm)
comm_g = max(np.abs(PD @ X - X @ PD).max() for X in gA); comm_so = max(np.abs(PD @ SVi - SVi @ PD).max() for SVi in SV)
check("T4222 S11-ALG: the projector onto the A0 doublet pair (|6Y| = 3) commutes with g'' and not with so(10) (native g''-equivariant separation, not so10-native)", len(hd) == 4 and comm_g < 1e-8 and comm_so > 1e-3, g=float(comm_g), so10=float(comm_so))
# T4221 composite carrier q(e1, W) and N = L_e1 cap L_e2
img = [q(e1, w) for w in W]; Ui = np.array(img).T; u_, s_, _ = np.linalg.svd(Ui); r_ = int((s_ > 1e-9).sum()); Bimg = u_[:, :r_]
chA = sorted(int(round(x)) * flipY for x in (np.linalg.eigvals(Bimg.conj().T @ ZV @ Bimg).imag / ref))  # image is Z-invariant (e1 has charge 0)
invimg = np.linalg.norm(ZV @ Bimg - Bimg @ (Bimg.conj().T @ ZV @ Bimg)) < 1e-8
check("T4221 composite q(e1, W) in A0: complex dim 5, g''-invariant, 6Y content {-3, -3, 2, 2, 2} (one doublet H with one triplet; needs an independent W-valued field)", invimg and r_ == 5 and chA in ([-3, -3, 2, 2, 2], [-2, -2, -2, 3, 3]), dim=r_, charges=chA)
# T4196 composite connection algebra
hk = sk_p; KB = basisK
Mk = np.array([np.concatenate([b.real.ravel(), b.imag.ravel()]) for b in KB]).T; pK = np.linalg.pinv(Mk)
def kc(X): return pK @ np.concatenate([X.real.ravel(), X.imag.ravel()])
Hc = np.array([kc(X) for X in hk]); gram = np.array([[np.trace(a @ b).real for b in KB] for a in KB])
Ahm = Hc @ gram; u_, s_, vt_ = np.linalg.svd(Ahm); rr = int((s_ > 1e-9).sum()); mB = vt_[rr:]; mm = [combo(v, KB) for v in mB]
br = max(np.linalg.norm(mB @ gram @ kc(a @ b - b @ a)) for a in mm[:8] for b in mm[:8])
check("T4196 k = h + m with dim m = 33 (trace-orthogonal); [m, m] not inside h: (k, h) not a symmetric pair", len(hk) == 13 and len(mm) == 33 and br > 1e-6, m=len(mm), mm_m_part=float(br))
hb = [kc(X) for X in hk]
def adh(X, Y): return kc(X @ Y - Y @ X)
Hm_ = np.array(hb).T; mM = mB.T  # columns
pinvH = np.linalg.pinv(Hm_); pinvM = np.linalg.pinv(mM)
nm, nh = len(mm), len(hk); rows_ = []
for H in hk:
    adM = np.array([pinvM @ adh(H, Mx) for Mx in mm]).T; adH = np.array([pinvH @ adh(H, Hx) for Hx in hk]).T
    # phi (nh x nm): phi adM - adH phi = 0
    rows_.append(np.kron(np.eye(nh), adM.T) - np.kron(adH, np.eye(nm)))
Aeq = np.vstack(rows_); sv = np.linalg.svd(Aeq, compute_uv=False); homd = int((sv < 1e-8 * sv[0]).sum()) + max(0, nh * nm - len(sv))
check("T4196 Hom_h(m, h) = 2: the reductive complement is not unique (affine family of h-equivariant shifts)", homd == 2, hom=homd)
# T4246 index data: rank k 6, rank h 5 -> chi(K/H) = 0
def rankc(B): Xg = combo(rng.normal(size=len(B)), B); return len(realnull(lambda Y: Xg @ Y - Y @ Xg, B))
check("T4246 rank k = 6 > rank h = 5: chi(K/H) = 0; OG(5,10) has 16 torus-fixed points (the 16 weights, one copy of W)", rankc(KB) == 6 and rankc(hk) == 5, rank_k=rankc(KB), rank_h=rankc(hk))
check("T4255 e1 and e2 lie in distinct one-dimensional g'' sectors (6Y = 0 and 6), so l^* is two g''-irreducibles: no same-line multiplicity", sorted([pw[EV.index(0)], pw[EV.index(0b11)]]) in ([0, 6], [-6, 0]) and len(sec[pw[EV.index(0)]]) == 1 and len(sec[pw[EV.index(0b11)]]) == 1, charges=[pw[EV.index(0)], pw[EV.index(0b11)]])
# ------------------------------------------------------------------ STRUCT recomputation from graph JSON (Python evaluator graph71.Ev)
gpth = ROOT / "docs/audit/TASK4151_PLUS_TYPED_GRAPH.json"
if gpth.exists():
    from graph71 import Ev
    Gj = json.loads(gpth.read_text()); nodes = {n["id"]: n for n in Gj["nodes"]}; ext = [n["id"] for n in Gj["nodes"] if n["kind"] == "EXT"]; au = {x for x in ext if nodes[x]["adoption"] != "NONE"}
    STN = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
    eva, evx = Ev(nodes, au), Ev(nodes, set(ext))
    diff = [i for i in nodes if STN[eva.status(i)] != nodes[i]["status_author"] or STN[evx.status(i)] != nodes[i]["status_all_extensions"]]
    gates = {p: STN[eva.status("%s.STRUCT77.GATE" % p)] for p in ("P1", "P7", "P8", "P9")}
    check("T4290 graph re-propagation: Python statuses == Java statuses on all %d nodes (author and all-extension modes); STRUCT77 gates not DERIVED" % len(nodes), not diff and all(v != "DERIVED" for v in gates.values()), diffs=diff[:10], gates=gates)
else:
    check("T4290 graph re-propagation: graph JSON present", False, missing=str(gpth))

OUT.parent.mkdir(parents=True, exist_ok=True)
res = {"tool": "tools/session77/check_independent77.py", "passed": sum(c["pass"] for c in checks), "total": len(checks), "checks": checks}
OUT.write_text(json.dumps(res, indent=1, default=str) + "\n")
print("check_independent77: %d/%d" % (res["passed"], res["total"]))
for c in checks:
    if not c["pass"]: print("FAIL", c["check"], {k: v for k, v in c.items() if k not in ("check", "pass")})
sys.exit(0 if res["passed"] == res["total"] else 1)
