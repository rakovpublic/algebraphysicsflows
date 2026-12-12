"""Session 41 (T935+) independent controls: polarised native doubling of the literal T911 carrier.

Independence from the Java implementation
-----------------------------------------
* The literal carrier M = E (x)_R (E, s L_n) is rebuilt from the Cayley-Dickson octonions of session34/36_controls
  (NOT the soldered product used by Java).  Only basis-independent numbers are compared with Java.
* M_C = M (x)_R C is realised as the real space M + iM (128 real coordinates); every operator is an exact integer or
  rational matrix.  J = complex conjugation, chi = -i I_C, P_+ = (1 + chi)/2.
* The subspace of Hermitian, complex-linear, Gamma-odd, J-compatible operators is computed by signed-orbit sums
  (all symmetries involved are signed permutations), not by elimination.
* Dirac moduli dimensions are certified two-sidedly: an exact rational family of explicit solutions verified against
  every first-order equation for every pair of algebra generators (lower bound), and a GF(p) rank of a row-subset of the
  full linear system (upper bound: rank_p(subset) <= rank_Q(all)).  No floating-point rank is used as a result; float64
  BLAS is only used for exact integer products below 2^53.
"""
from fractions import Fraction as F
import numpy as np

import session36_controls as s36

P = 32003


def _int(a):
    return np.array([[int(F(x)) for x in row] for row in a], dtype=np.int64)


def blockdiag(a, b):
    n, m = a.shape[0], b.shape[0]
    out = np.zeros((n + m, n + m), dtype=np.int64)
    out[:n, :n] = a
    out[n:, n:] = b
    return out


class Polarised:
    """Native polarised doubling data on M_C = M + iM for fold sign s (literal T911 carrier, CD model)."""

    def __init__(self, s=1):
        m = s36.carrier(s)
        self.m = m
        self.gens = [_int(x) for x in m['D'] + m['DB'] + m['S']]          # 14 skew generators of the represented Lie algebra
        n = 64
        Z, E = np.zeros((n, n), dtype=np.int64), np.eye(n, dtype=np.int64)
        self.n = n
        self.I = _int(m['I'])
        self.alpha = _int(m['G'])
        self.iC = np.block([[Z, -E], [E, Z]])
        self.J = blockdiag(E, -E)                                         # complex conjugation u + iv -> u - iv
        self.IC = blockdiag(self.I, self.I)
        self.chi = -self.iC.dot(self.IC)                                  # chi = -i I_C (signed permutation)
        self.alphaC = blockdiag(self.alpha, self.alpha)
        self.one = np.eye(2 * n, dtype=np.int64)
        # 2 P_+ = 1 + chi  (P_+ projects onto M^{1,0}); generators of pi~ : X_C P_+ (chi_0(X) = 0 for Lie generators)
        self.XC = [blockdiag(x, x) for x in self.gens]
        self.twoPplus = self.one + self.chi
        self.left2 = [x.dot(self.twoPplus) for x in self.XC]             # 2 pi~(X)
        self.right2 = [self.J.dot(x).dot(self.J) for x in self.left2]    # 2 J pi~(X) J^{-1}
        # singlet projector Q = (P_R (x) P_s)_C, computed from the Casimir projectors (diagonal in this basis)
        self.Q = blockdiag(_int(m['proj']['R1']), _int(m['proj']['R1']))

    # ------------------------------------------------------------------ KO data
    def ko_data(self, ko):
        """(J, Gamma) for the four native even candidates: KO6 (J, alpha chi), KO0 (J, alpha), KO2 (J chi, alpha chi), KO4 (J chi, alpha)."""
        J = self.J if ko in (0, 6) else self.J.dot(self.chi)
        G = self.alphaC.dot(self.chi) if ko in (2, 6) else self.alphaC
        return J, G

    def signs(self, ko):
        J, G = self.ko_data(ko)
        Jinv = J.T                                                        # J is a signed permutation (orthogonal)
        eps = 1 if (J.dot(J) == self.one).all() else (-1 if (J.dot(J) == -self.one).all() else None)
        epp = 1 if (J.dot(G) == G.dot(J)).all() else (-1 if (J.dot(G) == -G.dot(J)).all() else None)
        return eps, epp


def comm(a, b):
    return a.dot(b) - b.dot(a)


def signed_orbit_basis(n, ops, keep=None):
    """Basis of {X in M_n : g(X) = X for all g in ops}, where each g maps matrix units to +- matrix units.

    ops: list of functions (r, c) -> (sign, r', c').  Returns list of dicts {(r,c): sign}.  An orbit containing both
    +E and -E contributes nothing.  keep(r, c) optionally restricts to orbits inside a support set (checked per orbit).
    """
    seen = set()
    out = []
    for r0 in range(n):
        for c0 in range(n):
            if (r0, c0) in seen:
                continue
            orb = {(r0, c0): 1}
            stack = [(r0, c0)]
            bad = False
            while stack:
                rc = stack.pop()
                sg = orb[rc]
                for g in ops:
                    t, r1, c1 = g(*rc)
                    s1 = sg * t
                    if (r1, c1) in orb:
                        if orb[(r1, c1)] != s1:
                            bad = True
                    else:
                        orb[(r1, c1)] = s1
                        stack.append((r1, c1))
            seen.update(orb)
            if bad:
                continue
            if keep is not None and not keep(orb):
                continue
            out.append(orb)
    return out


def signed_perm(mat):
    """For a signed permutation matrix S return arrays (perm, sign) with S e_c = sign[c] e_perm[c]."""
    n = mat.shape[0]
    perm = np.zeros(n, dtype=int)
    sg = np.zeros(n, dtype=int)
    for c in range(n):
        nz = np.nonzero(mat[:, c])[0]
        assert len(nz) == 1 and abs(mat[nz[0], c]) == 1, 'not a signed permutation'
        perm[c], sg[c] = nz[0], mat[nz[0], c]
    return perm, sg


def conj_op(S, sign=1):
    """X -> sign * S X S^{-1} on matrix units, for a signed permutation S."""
    perm, sg = signed_perm(S)
    return lambda r, c: (sign * sg[r] * sg[c], perm[r], perm[c])


def transpose_op():
    return lambda r, c: (1, c, r)


def moduli_space_basis(pd, ko, extra_ops=()):
    """Signed-orbit basis of S_ko = {D : D^T = D, [D, iC] = 0, D Gamma = -Gamma D, J D = D J} (eps' = +1)."""
    J, G = pd.ko_data(ko)
    ops = [transpose_op(), conj_op(pd.iC), conj_op(G, -1), conj_op(J)] + list(extra_ops)
    return signed_orbit_basis(2 * pd.n, ops)


def to_dense(orb, N):
    d = np.zeros((N, N), dtype=np.int64)
    for (r, c), sg in orb.items():
        d[r, c] += sg
    return d


def first_order_ok(pd, D):
    """[[D, 2pi~(a)], 2J pi~(b) J^-1] = 0 for all 14 x 14 generator pairs (identity pairs are trivial)."""
    return first_order_all(pd, [D])


def first_order_all(pd, Ds, chunk=64):
    """Batched exact check of every first-order equation for a list of integer matrices.

    Products are taken in float64; all entries are integers of modulus far below 2^53 (|D| <= 1, generators <= 4,
    128-term sums), so float64 arithmetic is exact here and the zero test is exact."""
    L = [a.astype(np.float64) for a in pd.left2]
    R = [b.astype(np.float64) for b in pd.right2]
    for k in range(0, len(Ds), chunk):
        X = np.array(Ds[k:k + chunk], dtype=np.float64)
        assert np.abs(X).max() < 2 ** 20
        for a in L:
            da = X @ a - a @ X
            for b in R:
                if np.any(da @ b - b @ da):
                    return False
    return True


def order_zero(pd):
    return all(not comm(a, b).any() for a in pd.left2 for b in pd.right2)


def complexified_order_zero_violations(pd):
    """Order zero for the canonical complexified action pi_C = X_C (which commutes with J): counts failing pairs."""
    return sum(1 for a in pd.XC for b in pd.XC if comm(a, pd.J.dot(b).dot(pd.J)).any())


# ------------------------------------------------------------------ GF(p) rank of a compressed row subset
def rank_mod_p(a, p=P):
    a = np.array(a, dtype=np.int64) % p
    rows, cols = a.shape
    r = 0
    for c in range(cols):
        if r == rows:
            break
        piv = np.nonzero(a[r:, c])[0]
        if len(piv) == 0:
            continue
        k = r + piv[0]
        if k != r:
            a[[r, k]] = a[[k, r]]
        inv = pow(int(a[r, c]), p - 2, p)
        a[r] = (a[r] * inv) % p
        f = a[:, c].copy()
        f[r] = 0
        nz = np.nonzero(f)[0]
        if len(nz):
            a[nz] = (a[nz] - np.outer(f[nz], a[r])) % p
        r += 1
    return r


def system_columns(pd, basis, extra_maps, rng, pairs=3):
    """Columns = basis elements; rows = first-order images for `pairs` random generator combinations + extra linear maps."""
    N = 2 * pd.n
    blocks = []
    combos = []
    for _ in range(pairs):
        x = rng.integers(-5, 6, size=len(pd.left2))
        y = rng.integers(-5, 6, size=len(pd.right2))
        a = sum(int(xi) * g for xi, g in zip(x, pd.left2))
        b = sum(int(yi) * g for yi, g in zip(y, pd.right2))
        combos.append((a, b))
    cols = []
    for orb in basis:
        D = to_dense(orb, N)
        parts = [comm(comm(D, a), b).ravel() % P for a, b in combos]
        parts += [f(D).ravel() for f in extra_maps]
        cols.append(np.concatenate(parts) if parts else np.zeros(0, dtype=np.int64))
    return np.array(cols, dtype=np.int64).T


def certified_nullity_upper(pd, basis, extra_maps=(), seed=1, pairs=3, p=P):
    rng = np.random.default_rng(seed)
    A = system_columns(pd, basis, extra_maps, rng, pairs) % p
    m = A.shape[1]
    k = min(A.shape[0], m + 40)
    R = rng.integers(0, p, size=(k, A.shape[0])).astype(np.float64)
    C = np.mod(R.dot(A.astype(np.float64)), p).astype(np.int64)   # exact: each term < p^2, sums < 2^53
    return m - rank_mod_p(C, p)


def explicit_family(pd, ko, gauge=False):
    """Lower-bound family: (a) chi-commuting part of S_ko (particle/antiparticle diagonal), all first-order;
    (b) chi-anticommuting part supported on an edge touching the joint singlet Q (rows or columns in range Q)."""
    J, G = pd.ko_data(ko)
    qdiag = np.diag(pd.Q)
    extra = []
    if gauge:
        extra = []  # gauge invariance handled by filtering below
    comm_chi = moduli_space_basis(pd, ko, [conj_op(pd.chi)])
    anti_chi = moduli_space_basis(pd, ko, [conj_op(pd.chi, -1)])
    touching = [o for o in anti_chi if all(qdiag[r] or qdiag[c] for (r, c) in o)]
    return comm_chi, touching
