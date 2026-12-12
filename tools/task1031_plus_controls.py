"""Session 46 (T1031-T1060) independent controls.

Independent re-computations (sympy / fractions / numpy, no Java code) of the exact numbers asserted by
Task1031PlusSession46Test.  Each control states what it consumes:
  * cdt_census           -- slab simplices, faces, causal types, rational heights h^2 and det gE square classes (from scratch);
  * four_copy_charges    -- anomaly polynomials and Majorana rays from the block real ranks (12, 4, 6, 6, 2, 2) reported by Java
                            (the ranks are an INPUT; the algebra of the charge problem is independent);
  * cfs_bracket          -- pair Lagrangian from 2x2 Pauli model with multiplicity 32, witness action, Legendre coefficients,
                            Delsarte-Yudin lower-bound verification by sympy real-root isolation, octahedron KKT failure;
  * two_tier_coupling    -- L_TT = L_+ + L_- + (s_+ - s_-)^2/128 from the 2x2 sector model;
  * eilenberg            -- degree-3 multilinear identity dimensions of H, O and C (x) H (x) O from Cayley-Dickson tables;
  * causal_sets          -- 2D-order census, self-dual classes, Pfaffian parity label.
The Two-Tier central chirality (T1044-T1046) has no independent Python model here; it is Java-only (labelled in the records).
"""
import itertools, json, sys
from fractions import Fraction as Fr
from pathlib import Path
import numpy as np
import sympy as sp

ROOT = Path(__file__).resolve().parents[1]
RES = ROOT / "groupimp/src/test/resources/mathematics"

# ----------------------------------------------------------------------------------------------- CDT slab
def sphere(n): return [tuple(v for v in range(n + 2) if v != s) for s in range(n + 2)]
def cdt(spatial, d, nv, slices):
    tops = []
    for l in range(slices - 1):
        for s in spatial:
            c = sorted(s)
            for i in range(d + 1):
                tops.append(tuple([c[a] + l * nv for a in range(i + 1)] + [c[a] + (l + 1) * nv for a in range(i, d + 1)]))
    return tops
def slab():
    t = cdt(sphere(3), 3, 5, 2); return t, {v: v // 5 for v in range(10)}
def faces(tops):
    return [(i, j, tuple(sorted(set(tops[i]) & set(tops[j])))) for i, j in itertools.combinations(range(len(tops)), 2) if len(set(tops[i]) & set(tops[j])) == 4]
def sqd(lo, x, y, al): return 0 if x == y else (1 if lo[x] == lo[y] else -al)
def gram(lo, verts, al):
    o, r = verts[0], verts[1:]
    return sp.Matrix(4, 4, lambda i, j: sp.Rational(1, 2) * (sqd(lo, o, r[i], al) + sqd(lo, o, r[j], al) - sqd(lo, r[i], r[j], al)))
def euclidean_gram(lo, verts, al):
    G = gram(lo, verts, al); pos = {verts[0]: sp.zeros(4, 1)}
    for i, v in enumerate(verts[1:]):
        e = sp.zeros(4, 1); e[i] = 1; pos[v] = e
    W = [pos[y] - pos[x] for x, y in itertools.combinations(verts, 2) if lo[x] == lo[y]]
    n = (sp.Matrix.hstack(*W).T * G).nullspace()[0]
    gn = G * n; gnn = (n.T * G * n)[0]
    return G - 2 * gn * gn.T / gnn
def squarefree_class(q):
    q = sp.Rational(q); p = sp.factorint(abs(q.p) * abs(q.q)); c = 1
    for k, e in p.items():
        if e % 2: c *= k
    return c
def cdt_census(alpha=sp.Rational(3, 4)):
    tops, time = slab(); fs = faces(tops)
    typ = lambda s: sum(time[v] == 0 for v in s)
    same = mirror = change = 0; irr_h = 0
    for i, j, F in fs:
        a, b = typ(tops[i]), typ(tops[j])
        if a == b: same += 1
        elif a + b == 5: mirror += 1
        else: change += 1
        s, t = tops[i], tops[j]; x = [v for v in s if v not in F][0]; y = [v for v in t if v not in F][0]
        lo = {v: 1 if time[v] == 0 else 0 for v in set(s) | set(t)}
        Gs, Gt = gram(lo, [F[0], x] + list(F[1:]), alpha), gram(lo, [F[0], y] + list(F[1:]), alpha)
        Gf = Gs[1:, 1:]
        c2 = lambda G: G[0, 0] - (G[1:, 0].T * Gf.inv() * G[1:, 0])[0]
        h2 = sp.nsimplify(c2(Gs) / c2(Gt))
        if not sp.sqrt(h2).is_rational: irr_h += 1
    dets = {}
    for s in tops:
        k = typ(s)
        if k in dets: continue
        lo = {v: 1 if time[v] == 0 else 0 for v in s}
        dets[k] = sp.nsimplify(euclidean_gram(lo, sorted(s), alpha).det())
    return dict(tops=len(tops), faces=len(fs), same=same, mirror=mirror, change=change, irrational_h=irr_h,
                det_gE={k: str(v) for k, v in sorted(dets.items())}, det_class={k: squarefree_class(v) for k, v in sorted(dets.items())})

# ----------------------------------------------------------------------------------------------- four-copy charges
def four_copy_charges(ranks=(12, 4, 6, 6, 2, 2)):
    cd, wd, ch = (3, 1, 3, 3, 1, 1), (2, 2, 1, 1, 1, 1), (1, 1, -1, -1, -1, -1)
    d = [sp.Rational(r, 2) for r in ranks]; y = sp.symbols("a b c1 c2 d1 d2")
    lin = [sum(ch[k] * d[k] * y[k] / 6 for k in range(6) if cd[k] == 3), sum(ch[k] * d[k] * y[k] / 4 for k in range(6) if wd[k] == 2),
           sum(ch[k] * d[k] * y[k] for k in range(6))]
    cub = sum(ch[k] * d[k] * y[k] ** 3 for k in range(6))
    sol = sp.solve(lin + [y[4]], [y[1], y[3], y[5], y[4]], dict=True)[0]
    c = sp.factor(cub.subs(sol))
    rays = []
    for r in sp.solve(c.subs(y[0], 1), y[2]):
        v = [sp.Rational(1), sol[y[1]].subs({y[0]: 1, y[2]: r}), r, sol[y[3]].subs({y[0]: 1, y[2]: r}), 0, sol[y[5]].subs({y[0]: 1, y[2]: r})]
        rays.append([str(sp.nsimplify(x)) for x in v])
    kernel_cubic = sp.factor(cub.subs(sp.solve(lin, [y[1], y[3], y[5]], dict=True)[0]))
    return dict(majorana_cubic=str(c), rays=sorted(rays), kernel_cubic=str(kernel_cubic))

# ----------------------------------------------------------------------------------------------- CFS
def L_closed(a, b, c):
    t = ((a - b) ** 2 + (a + b) ** 2 * c) / 2; v = t * t - 4 * a * a * b * b
    return 16 * v if v > 0 else 0 * v
def L_pauli(a, b, u, v):
    sx = np.array([[0, 1], [1, 0]], complex); sy = np.array([[0, -1j], [1j, 0]]); sz = np.diag([1, -1]).astype(complex)
    P = lambda w: (np.eye(2) - (w[0] * sx + w[1] * sy + w[2] * sz)) / 2
    F = lambda w: a * P(w) - b * P(-np.asarray(w))
    lam = np.linalg.eigvals(F(u) @ F(v)); m = 32
    return m * np.sum(np.abs(lam) ** 2) - (m * np.sum(np.abs(lam))) ** 2 / 64
def stereo(s, t, flip):
    d = s * s + t * t + 1; p = (2 * s / d, 2 * t / d, (s * s + t * t - 1) / d)
    return tuple(-x for x in p) if flip else p
def read_witness():
    pts, ws = [], []
    for line in (RES / "session46_cfs_upper_witness.txt").read_text().splitlines():
        if line.startswith("#") or not line.strip(): continue
        s, t, w, f = line.split(); pts.append(stereo(Fr(s), Fr(t), f == "1")); ws.append(Fr(w))
    g = [Fr(x) for x in (RES / "session46_cfs_lp_witness.txt").read_text().splitlines()[1].split()]
    return pts, ws, g
def cfs_bracket(a=Fr(1), b=Fr(1, 3)):
    pts, ws, g = read_witness(); n = len(pts)
    dot = lambda x, y: sum(p * q for p, q in zip(x, y))
    S = sum(ws[i] * ws[j] * L_closed(a, b, dot(pts[i], pts[j])) for i in range(n) for j in range(n))
    c = sp.Symbol("c"); A, B = sp.Rational(a), sp.Rational(b)
    cstar = (-A ** 2 + 6 * A * B - B ** 2) / (A + B) ** 2
    Lp = 16 * ((((A - B) ** 2 + (A + B) ** 2 * c) / 2) ** 2 - 4 * A ** 2 * B ** 2)
    fl = [sp.Rational(2 * l + 1, 2) * sp.integrate(Lp * sp.legendre(l, c), (c, cstar, 1)) for l in range(8)]
    gp = sum(sp.Rational(g[l].numerator, g[l].denominator) * sp.legendre(l, c) for l in range(len(g)))
    def positive_on(p, lo, hi):
        P = sp.Poly(sp.expand(p), c)
        if P.eval(lo) <= 0 or P.eval(hi) <= 0: return False
        return P.count_roots(lo, hi) == 0
    below = positive_on(-gp, -1, cstar) and positive_on(Lp - gp, cstar, 1)
    octa = [(1, 0, 0), (-1, 0, 0), (0, 1, 0), (0, -1, 0), (0, 0, 1), (0, 0, -1)]
    Soct = sum(L_closed(a, b, Fr(dot(x, y))) for x in octa for y in octa) / 36
    phi = sum(L_closed(a, b, dot((Fr(2, 3), Fr(2, 3), Fr(1, 3)), y)) for y in octa) / 6
    rng = np.random.default_rng(3); pauli_err = 0.0
    for _ in range(20):
        u = rng.normal(size=3); u /= np.linalg.norm(u); v = rng.normal(size=3); v /= np.linalg.norm(v)
        pauli_err = max(pauli_err, abs(L_pauli(1.0, 1 / 3, u, v) - float(L_closed(Fr(1), Fr(1, 3), Fr(float(u @ v))))))
    return dict(S=str(S), S_float=float(S), cstar=str(cstar), g0=str(g[0]), lower_ok=bool(below), g_nonneg=all(x >= 0 for x in g[1:]),
                legendre=[str(x) for x in fl], S_oct=str(Soct), phi_oct=str(phi), pauli_model_max_error=pauli_err)

def two_tier_coupling(a=1.0, b=0.0):
    sx = np.array([[0, 1], [1, 0]], complex); sy = np.array([[0, -1j], [1j, 0]]); sz = np.diag([1, -1]).astype(complex)
    P = lambda w: (np.eye(2) - (w[0] * sx + w[1] * sy + w[2] * sz)) / 2
    F = lambda w: a * P(w) - b * P(-np.asarray(w, float))
    octa = [np.array(x, float) for x in [(1, 0, 0), (-1, 0, 0), (0, 1, 0), (0, -1, 0), (0, 0, 1), (0, 0, -1)]]
    def action(plus, minus):
        S = 0.0
        for i in range(6):
            for j in range(6):
                lp = np.linalg.eigvals(F(plus[i]) @ F(plus[j])); lm = np.linalg.eigvals(F(minus[i]) @ F(minus[j]))
                lam = np.concatenate([lp, lm]); S += (32 * np.sum(np.abs(lam) ** 2) - (32 * np.sum(np.abs(lam))) ** 2 / 128) / 36
        return S
    cyc = [octa[k] for k in (2, 3, 4, 5, 0, 1)]; sh = [octa[k] for k in (0, 2, 1, 3, 4, 5)]
    return dict(correlated=action(octa, cyc), shuffled=action(octa, sh))

# ----------------------------------------------------------------------------------------------- Eilenberg
def cayley_dickson(n):
    """Structure constants of the 2^n-dimensional Cayley-Dickson algebra (R, C, H, O) with (a,b)(c,d) = (ac - d* b, da + b c*)."""
    if n == 0: return np.ones((1, 1, 1))
    m = cayley_dickson(n - 1); k = m.shape[0]; conj = np.diag([1] + [-1] * (k - 1)).astype(float)
    T = np.zeros((2 * k, 2 * k, 2 * k))
    def mul(x, y): return np.einsum("i,j,ijk->k", x, y, m)
    for i in range(2 * k):
        for j in range(2 * k):
            x = np.zeros(2 * k); y = np.zeros(2 * k); x[i] = 1; y[j] = 1
            a, b, c, d = x[:k], x[k:], y[:k], y[k:]
            T[i, j, :k] = mul(a, c) - mul(conj @ d, b); T[i, j, k:] = mul(d, a) + mul(b, conj @ c)
    return T
def tensor(A, B):
    n, m = A.shape[0], B.shape[0]; return np.einsum("ijk,abc->iajbkc", A, B).reshape(n * m, n * m, n * m)
def identity_dim(T, sample=None):
    """12 - rank of the evaluation map; with sample = k, k random basis triples (rank 12 found on a sample proves dimension 0)."""
    n = T.shape[0]; rows = []
    perms = list(itertools.permutations(range(3)))
    triples = list(itertools.product(range(n), repeat=3)) if sample is None else [tuple(t) for t in np.random.default_rng(7).integers(0, n, size=(sample, 3))]
    for x, y, z in triples:
        e = np.eye(n); t = (x, y, z); cols = []
        for br in (0, 1):
            for p in perms:
                u, v, w = e[t[p[0]]], e[t[p[1]]], e[t[p[2]]]
                if br == 0: r = np.einsum("i,j,ijk->k", np.einsum("i,j,ijk->k", u, v, T), w, T)
                else: r = np.einsum("i,j,ijk->k", u, np.einsum("i,j,ijk->k", v, w, T), T)
                cols.append(r)
        rows.append(np.array(cols).T)
    M = np.vstack(rows); return 12 - np.linalg.matrix_rank(M)
def eilenberg():
    H = cayley_dickson(2); O = cayley_dickson(3); C = cayley_dickson(1)
    return dict(H=int(identity_dim(H)), O=int(identity_dim(O)), T=int(identity_dim(tensor(tensor(C, H), O), sample=400)))

# ----------------------------------------------------------------------------------------------- causal sets
def order(p): n = len(p); return [[i < j and p[i] < p[j] for j in range(n)] for i in range(n)]
def canonical(c):
    n = len(c); best = None
    for s in itertools.permutations(range(n)):
        code = tuple(c[s[i]][s[j]] for i in range(n) for j in range(n))
        if best is None or code < best: best = code
    return best
def census(nmax=5):
    out = []
    for n in range(1, nmax + 1):
        cls = {}
        for p in itertools.permutations(range(n)): cls.setdefault(canonical(order(p)), order(p))
        selfdual = sum(1 for k, c in cls.items() if canonical([list(r) for r in zip(*c)]) == k)
        out.append((n, len(cls), selfdual))
    return out
def pfaffian_label(p):
    n = len(p); c = order(p)
    def pf_with_labels(c, lab):
        A = sp.zeros(n, n)
        for x in range(n):
            for y in range(n): A[lab[x], lab[y]] = int(c[x][y]) - int(c[y][x])
        def pf(idx):
            if not idx: return 1
            i0 = idx[0]; s = 0
            for k in range(1, len(idx)):
                if A[i0, idx[k]] != 0: s += (-1) ** (k + 1) * A[i0, idx[k]] * pf([t for t in idx[1:] if t != idx[k]])
            return s
        return pf(list(range(n)))
    lab = lambda u, v: {e: k for k, e in enumerate(sorted(range(n), key=lambda e: (u[e] - v[e], u[e])))}
    q = [0] * n
    for i in range(n): q[p[i]] = i
    return pf_with_labels(c, lab(list(range(n)), p)), pf_with_labels(order(q), lab(list(range(n)), q))

def main():
    out = dict(cdt=cdt_census(), four_copy=four_copy_charges(), cfs=cfs_bracket(), two_tier=two_tier_coupling(),
               two_tier_separated=two_tier_coupling(1.0, 1 / 3), eilenberg=eilenberg(), census=census(6 if "--full" in sys.argv else 5),
               pfaffian=[int(x) for x in pfaffian_label([2, 0, 4, 1, 5, 3])])
    print(json.dumps(out, indent=1, default=str))

if __name__ == "__main__":
    main()
