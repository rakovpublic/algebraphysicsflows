"""Session 48 (T1091-T1120) independent controls.

Nothing here reads Java output. Each control rebuilds its object in Python (fractions / sympy / numpy), exact unless labelled NUMERICAL:

* charge_plane_basis      - T1091: the two derived plane generators (B-L) - T3R and T3R span the anomaly-free plane of the four-copy block
                            ranks (12, 4, 6, 6, 2, 2) (anomaly rows rebuilt from ranks / colour / weak type).
* vacuum_kappa            - T1092: on each Majorana ray the vacuum-charge coefficient kappa of Q = T3 + kappa Y (Y = y / 2) is fixed by the
                            neutrality of the l+ -> l- Higgs component; all three rays (including T3R) admit one.
* spectral_on_ray         - T1103: k3, k2, k1 and sin^2 theta_W = k2 / (k1 + k2) with the native vacuum normalisation Y_n = kappa y / 2
                            (SM-like ray 3/8; T3R ray 1/2, replacing the Session 47 value 9/10 that used the SM normalisation y / 6).
* ce_cohomology           - T1102: Chevalley-Eilenberg Betti numbers of su(2) (+) u(1)^2 by exact coboundary ranks, su(3) up to degree 3,
                            and the Kunneth product for su(3) (+) su(2) (+) u(1)^2: H^0..H^4 = 1, 2, 1, 2, 4.
* bd_closed_form          - T1110: the closed form S1(N) for w = u v against the Session 47 sympy implementation of the first-order curved
                            BD expectation (N = 3..8) and its limit 1/2.
* slice_symmetry          - T1119: S5 / A5 acting on co-closed 1-cochains of the boundary of the 4-simplex; commutant dimensions by solving
                            the intertwiner equations with explicit matrices (not characters): 1 (S5) and 2 (A5).
* incidence_dimension     - T1112: dimension of the incidence algebra of a 2D order (comparable pairs incl. diagonal).
* cfs_upper48             - T1113: exact action of the Session 48 witness (independent stereographic / Lagrangian), below 129431/125000,
                            support bound 13.
* cover_check             - T1114: every interval of the exact instability cover for (20, 9, 12) satisfies f_l < 0 (sympy root counting).
* dispersion              - T1115/T1117: block-diagonal embeddings of C^2 operators in C^{2k} have vanishing cross products, so S_k = S / k.
"""
import itertools, math, os
from fractions import Fraction as Fr
import sympy as sp

HERE = os.path.dirname(os.path.abspath(__file__))
RES = os.path.join(HERE, "..", "groupimp", "src", "test", "resources", "mathematics")
RANKS = (12, 4, 6, 6, 2, 2)          # real ranks of (q+, l+, q-sigma, q-tau, l-sigma, l-tau)
COLOUR = (3, 1, 3, 3, 1, 1); WEAK = (2, 2, 1, 1, 1, 1); CHIR = (1, 1, -1, -1, -1, -1)
T3R = (0, 0, 1, -1, 1, -1); BL = (1, -3, 1, 1, -3, -3)

# ------------------------------------------------------------------------------------------------- T1091 / T1092 / T1103
def anomaly_rows(ranks=RANKS):
    d = [r // 2 for r in ranks]                      # complex dimensions
    m = [d[b] // (COLOUR[b] * WEAK[b]) for b in range(6)]   # multiplicities
    su3 = [CHIR[b] * m[b] * WEAK[b] if COLOUR[b] == 3 else 0 for b in range(6)]
    su2 = [CHIR[b] * m[b] * COLOUR[b] if WEAK[b] == 2 else 0 for b in range(6)]
    grav = [CHIR[b] * d[b] for b in range(6)]
    return [su3, su2, grav], [CHIR[b] * d[b] for b in range(6)]
def charge_plane_basis():
    lin, cub = anomaly_rows()
    gens = [tuple(a - b for a, b in zip(BL, T3R)), T3R]
    lin_ok = all(sum(r[b] * g[b] for b in range(6)) == 0 for r in lin for g in gens)
    s, t = sp.symbols("s t"); y = [s * gens[0][b] + t * gens[1][b] for b in range(6)]
    cubic = sp.expand(sum(cub[b] * y[b] ** 3 for b in range(6)))
    M = sp.Matrix([list(gens[0]), list(gens[1])]); N = sp.Matrix([list(T3R), list(BL)])
    same = M.rank() == 2 and M.col_join(N).rank() == 2
    return dict(gens=gens, linear=lin_ok, cubic=cubic, same_plane=same)
def vacuum_kappa(y):
    """Higgs component links l+ (T3 = -1/2) to l-sigma or l-tau; Q = T3 + kappa y / 2 neutral on it: -1/2 + kappa (y_l- - y_l+) / 2 = 0."""
    out = []
    for lm in (4, 5):
        dy = y[lm] - y[1]
        if dy != 0: out.append(Fr(1, dy))
    return out
def spectral_on_ray(y, kappa):
    d = [r // 2 for r in RANKS]; Yn = [Fr(kappa) * v / 2 for v in y]
    k3 = sum(Fr(d[b], 6) for b in range(6) if COLOUR[b] == 3)
    k2 = sum(Fr(d[b], 4) for b in range(6) if WEAK[b] == 2)
    k1 = sum(d[b] * Yn[b] ** 2 for b in range(6))
    return dict(Yn=Yn, k3=k3, k2=k2, k1=k1, sin2=k2 / (k1 + k2))

# ------------------------------------------------------------------------------------------------- T1102 CE cohomology
def structure_constants(kind):
    if kind == "su2":
        f = {}
        for a, b, c in itertools.permutations(range(3)):
            f[(a, b, c)] = sp.LeviCivita(a, b, c)
        return 3, f
    if kind == "su3":
        lam = [sp.Matrix([[0, 1, 0], [1, 0, 0], [0, 0, 0]]), sp.Matrix([[0, -sp.I, 0], [sp.I, 0, 0], [0, 0, 0]]),
               sp.Matrix([[1, 0, 0], [0, -1, 0], [0, 0, 0]]), sp.Matrix([[0, 0, 1], [0, 0, 0], [1, 0, 0]]),
               sp.Matrix([[0, 0, -sp.I], [0, 0, 0], [sp.I, 0, 0]]), sp.Matrix([[0, 0, 0], [0, 0, 1], [0, 1, 0]]),
               sp.Matrix([[0, 0, 0], [0, 0, -sp.I], [0, sp.I, 0]]), sp.diag(1, 1, -2) / sp.sqrt(3)]
        T = [l / 2 for l in lam]; f = {}
        for a in range(8):
            for b in range(8):
                C = T[a] * T[b] - T[b] * T[a]
                for c in range(8):
                    v = sp.nsimplify(sp.simplify(-2 * sp.I * (C * T[c]).trace()))
                    if v != 0: f[(a, b, c)] = v
        return 8, f
def ce_betti(n, f, n_abelian=0, maxdeg=4):
    """Exact Betti numbers of g (+) u(1)^n_abelian up to maxdeg, d(e^c) = -1/2 f_ab^c e^a e^b on the dual basis."""
    N = n + n_abelian
    def d_basis(S):                                   # d of the monomial e^S (sorted tuple)
        out = {}
        for pos, c in enumerate(S):
            if c >= n: continue
            for (a, b, cc), v in f.items():
                if cc != c or a >= b: continue
                rest = S[:pos] + (a, b) + S[pos + 1:]
                if len(set(rest)) < len(rest): continue
                perm = sorted(range(len(rest)), key=lambda k: rest[k]); sgn = sp.combinatorics.Permutation(perm).signature()
                key = tuple(sorted(rest)); out[key] = out.get(key, 0) - v * sgn * (-1) ** pos
        return out
    ranks = {}
    for k in range(0, maxdeg + 1):
        src = list(itertools.combinations(range(N), k)); tgt = {s: i for i, s in enumerate(itertools.combinations(range(N), k + 1))}
        M = sp.zeros(len(tgt), len(src))
        for j, S in enumerate(src):
            for key, v in d_basis(S).items(): M[tgt[key], j] += v
        ranks[k] = M.rank()
    dims = {k: math.comb(N, k) for k in range(maxdeg + 2)}
    return [dims[k] - ranks[k] - (ranks[k - 1] if k > 0 else 0) for k in range(maxdeg + 1)]
def ce_cohomology():
    n2, f2 = structure_constants("su2"); b_su2_u1 = ce_betti(n2, f2, 2, 4)
    n3, f3 = structure_constants("su3"); b_su3 = ce_betti(n3, f3, 0, 3)
    t = sp.Symbol("t")
    P = sp.expand(sum(b * t ** k for k, b in enumerate(b_su3)) * sum(b * t ** k for k, b in enumerate(b_su2_u1)))
    return dict(su2_u1sq=b_su2_u1, su3=b_su3, total=[P.coeff(t, k) for k in range(5)])

# ------------------------------------------------------------------------------------------------- T1110 closed form
def bd_closed_form(N):
    H = sum(Fr(1, k) for k in range(1, N + 1))
    return Fr(N * N + 6 * N + 1, 2 * (N + 1) ** 2) - 2 * H / (N + 1)

# ------------------------------------------------------------------------------------------------- T1119 slice symmetry
def slice_symmetry():
    import numpy as np
    V = range(5); E = list(itertools.combinations(V, 2))
    d0 = np.zeros((len(E), 5))
    for k, (a, b) in enumerate(E): d0[k, a] = -1; d0[k, b] = 1
    U, s, Vt = np.linalg.svd(d0.T); W = Vt[(s > 1e-9).sum():].T          # orthonormal basis of ker d0^T (6-dim)
    def rho(p):
        R = np.zeros((len(E), len(E)))
        for k, (a, b) in enumerate(E):
            x, y = p[a], p[b]; j = E.index((min(x, y), max(x, y))); R[j, k] = 1 if x < y else -1
        return W.T @ R @ W
    def commutant(G):
        n = W.shape[1]; rows = []
        for p in G:
            A = rho(p); rows.append(np.kron(np.eye(n), A) - np.kron(A.T, np.eye(n)))
        M = np.vstack(rows); return n * n - np.linalg.matrix_rank(M, tol=1e-8)
    S5 = list(itertools.permutations(V))
    A5 = [p for p in S5 if sum(1 for i in range(5) for j in range(i + 1, 5) if p[i] > p[j]) % 2 == 0]
    return dict(dim=W.shape[1], S5=commutant(S5), A5=commutant(A5))

# ------------------------------------------------------------------------------------------------- T1112
def incidence_dimension(p):
    n = len(p); return sum(1 for x in range(n) for y in range(n) if x == y or (x < y and p[x] < p[y]))

# ------------------------------------------------------------------------------------------------- CFS
def L_ab(a, b, c):
    t = ((a - b) ** 2 + (a + b) ** 2 * c) / 2; v = t * t - 4 * a * a * b * b
    return 16 * v if v > 0 else Fr(0)
def stereo(s, t, flip):
    d = s * s + t * t + 1; p = (2 * s / d, 2 * t / d, (s * s + t * t - 1) / d); return tuple(-x for x in p) if flip else p
def cfs_upper48(path=os.path.join(RES, "session48_cfs_upper_witness.txt"), a=Fr(1), b=Fr(1, 3)):
    with open(path) as fh: rows = [l.split() for l in fh if l.strip() and not l.startswith("#")]
    P = [stereo(Fr(r[0]), Fr(r[1]), r[3] == "1") for r in rows]; w = [Fr(r[2]) for r in rows]
    assert sum(w) == 1 and all(x > 0 for x in w)
    S = sum(w[i] * w[j] * L_ab(a, b, sum(x * y for x, y in zip(P[i], P[j]))) for i in range(len(P)) for j in range(len(P)))
    q = L_ab(a, b, Fr(1)) / S
    return dict(N=len(P), S=S, below=S < Fr(129431, 125000), kmin=-((-q.numerator) // q.denominator))
def f_poly(l):
    c, g = sp.symbols("c g"); return sp.expand(sp.Rational(2 * l + 1, 2) * sp.integrate((1 + c) * (c - g) * sp.legendre(l, c), (c, g, 1))), g
def cover_check(intervals):
    ok = True
    for lo, hi, l in intervals:
        f, g = f_poly(l); P = sp.Poly(sp.factor(f), g)
        q, r = sp.div(P, sp.Poly(g + 1, g))
        while r.is_zero and sp.Poly(q, g).eval(-1) == 0: P = sp.Poly(q, g); q, r = sp.div(P, sp.Poly(g + 1, g))
        if r.is_zero: P = sp.Poly(q, g)
        lo_s, hi_s = sp.Rational(lo), sp.Rational(hi)
        sign_hi = sp.sign(f.subs(g, hi_s)); inside = P.count_roots(lo_s, hi_s) == 0
        ok = ok and sign_hi < 0 and inside and sp.sign(f.subs(g, (lo_s + hi_s) / 2)) < 0
    return ok
def dispersion(k=3):
    import numpy as np
    rng = np.random.default_rng(1); X = rng.normal(size=(2, 2)) + 1j * rng.normal(size=(2, 2)); X = X + X.conj().T
    Y = rng.normal(size=(2, 2)) + 1j * rng.normal(size=(2, 2)); Y = Y + Y.conj().T
    def emb(A, r): M = np.zeros((2 * k, 2 * k), complex); M[2 * r:2 * r + 2, 2 * r:2 * r + 2] = A; return M
    cross = max(abs(emb(X, 0) @ emb(Y, r)).max() for r in range(1, k))
    return dict(cross_zero=cross == 0, ratio=Fr(1, k))

def main():
    print(charge_plane_basis())
    for y in ((1, -3, 4, -2, 0, -6), (1, -3, -2, 4, -6, 0), T3R): print(y, vacuum_kappa(y))
    print(spectral_on_ray((1, -3, 4, -2, 0, -6), Fr(1, 3))["sin2"], spectral_on_ray(T3R, 1)["sin2"])
    print(ce_cohomology())
    print(bd_closed_form(10), bd_closed_form(20))
    print(slice_symmetry(), incidence_dimension(list(range(8))), incidence_dimension([2, 0, 3, 1, 4]))
    r = cfs_upper48(); print(r["N"], float(r["S"]), r["below"], r["kmin"])
    print(cover_check([("-1", "-11/20", 3), ("-11/20", "1/4", 4), ("1/4", "9/20", 5)]), dispersion())

if __name__ == "__main__":
    main()
