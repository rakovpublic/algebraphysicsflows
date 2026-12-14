"""Session 57 exact linear algebra for independent controls (no Java code, no Java result tables).

Nullspaces are computed by modular RREF over two 31-bit primes, lifted by CRT + rational reconstruction,
and then VERIFIED EXACTLY over Q (every basis vector satisfies every equation; independence by exact rank).
Upper bound on the nullity: rank mod p <= rank over Q, so nullity_Q <= nullity_p; the verified rational
basis gives nullity_Q >= its size.  Equality of the two is an exact certificate of dim.
"""
from fractions import Fraction as Fr
from math import gcd
import numpy as np

P1, P2 = 2147483629, 2147483587

def lcm(a, b): return a // gcd(a, b) * b

def mat(sparse, n):
    M = np.empty((n, n), dtype=object); M[:, :] = Fr(0)
    for i, j, v in sparse: M[i, j] = Fr(v)
    return M

def eye(n):
    M = np.empty((n, n), dtype=object); M[:, :] = Fr(0)
    for i in range(n): M[i, i] = Fr(1)
    return M

def zeros(n, m=None):
    M = np.empty((n, m or n), dtype=object); M[:, :] = Fr(0); return M

def is_zero(M): return all(x == 0 for x in M.flat)

def scalar_of(M):
    n = M.shape[0]; c = M[0, 0]
    return c if is_zero(M - c * eye(n)) else None

def rref_mod(rows, ncols, p):
    """rows: list of dict col->int (already reduced mod p). Returns (pivots, reduced rows dict) with full RREF."""
    piv = {}  # col -> row dict
    order = []
    for r in rows:
        r = {k: v % p for k, v in r.items() if v % p}
        # reduce by existing pivots
        changed = True
        while r:
            # find smallest col that is a pivot
            ks = [k for k in r if k in piv]
            if not ks: break
            for k in ks:
                if k not in r: continue
                f = r[k]; pr = piv[k]
                for c, v in pr.items():
                    nv = (r.get(c, 0) - f * v) % p
                    if nv: r[c] = nv
                    else: r.pop(c, None)
        if not r: continue
        c0 = min(r); inv = pow(r[c0], p - 2, p)
        r = {k: v * inv % p for k, v in r.items()}
        # eliminate c0 from other pivot rows
        for k, pr in piv.items():
            if c0 in pr:
                f = pr[c0]
                for c, v in r.items():
                    nv = (pr.get(c, 0) - f * v) % p
                    if nv: pr[c] = nv
                    else: pr.pop(c, None)
        piv[c0] = r; order.append(c0)
    return piv

def nullspace_mod(piv, ncols, p):
    free = [c for c in range(ncols) if c not in piv]
    basis = []
    for f in free:
        v = {f: 1}
        for c, r in piv.items():
            if f in r: v[c] = (-r[f]) % p
        basis.append(v)
    return free, basis

def ratrec(a, m):
    """rational reconstruction of a mod m."""
    a %= m
    if a == 0: return Fr(0)
    r0, r1, s0, s1 = m, a, 0, 1
    bound = int((m // 2) ** 0.5)
    while r1 > bound:
        q = r0 // r1; r0, r1 = r1, r0 - q * r1; s0, s1 = s1, s0 - q * s1
    if s1 == 0 or abs(s1) > bound: raise ValueError("ratrec failed")
    return Fr(r1, s1) if s1 > 0 else Fr(-r1, -s1)

def integer_rows(eqs):
    out = []
    for e in eqs:
        d = 1
        for v in e.values(): d = lcm(d, Fr(v).denominator)
        out.append({k: int(Fr(v) * d) for k, v in e.items() if v != 0})
    return out

PRIMES = [2147483629, 2147483587, 2147483579, 2147483563, 2147483549, 2147483543, 2147483497, 2147483489,
          2147483477, 2147483423, 2147483399, 2147483353, 2147483323, 2147483269, 2147483249, 2147483237]

def nullspace(eqs, ncols):
    """Exact rational nullspace basis of the linear equations eqs (list of dict col->Fraction).
    Modular RREF over an increasing set of primes (same pivot set required), CRT, rational reconstruction;
    more primes are added until reconstruction succeeds; the result is then verified EXACTLY over Q."""
    rows = integer_rows(eqs)
    free0 = None; mods = []; vecs = []
    for k, p in enumerate(PRIMES):
        pv = rref_mod(rows, ncols, p); fr, bs = nullspace_mod(pv, ncols, p)
        if free0 is None: free0 = fr
        elif fr != free0: continue          # unlucky prime: skip it
        mods.append(p); vecs.append(bs)
        if len(mods) < 2: continue
        m = 1
        for q_ in mods: m *= q_
        try:
            basis = []
            for i in range(len(free0)):
                v = {}
                cols = set()
                for b in vecs: cols |= set(b[i])
                for c in cols:
                    z, mm = 0, 1
                    for q_, b in zip(mods, vecs):
                        x = b[i].get(c, 0)
                        z = z + mm * (((x - z) * pow(mm, -1, q_)) % q_); mm *= q_
                    q = ratrec(z % m, m)
                    if q: v[c] = q
                basis.append(v)
        except ValueError:
            continue
        ok = all(sum(Fr(cf) * v.get(kk, 0) for kk, cf in e.items()) == 0 for v in basis for e in eqs)
        if ok: return basis
    raise ValueError("nullspace: reconstruction failed with all primes")

def rank_exact(vectors, ncols):
    """exact rank of rational vectors (dicts) by Fraction elimination."""
    piv = {}
    rk = 0
    for v in vectors:
        r = {k: Fr(x) for k, x in v.items() if x != 0}
        for c in sorted(piv):
            if c in r:
                f = r[c]
                for k, x in piv[c].items():
                    nv = r.get(k, 0) - f * x
                    if nv: r[k] = nv
                    else: r.pop(k, None)
        if r:
            c0 = min(r); inv = 1 / r[c0]; piv[c0] = {k: x * inv for k, x in r.items()}; rk += 1
    return rk

# ---------------------------------------------------------------- operator equations on X (n x n), unknown index i*n+j
def eq_commute(G, n, sign=-1):
    """X G + sign * G X = 0 (sign=-1 commute, +1 anticommute)."""
    eqs = []
    nzG = [(k, j, G[k, j]) for k in range(n) for j in range(n) if G[k, j] != 0]
    byrow = {}; bycol = {}
    for k, j, v in nzG: byrow.setdefault(k, []).append((j, v)); bycol.setdefault(j, []).append((k, v))
    for i in range(n):
        for j in range(n):
            e = {}
            for k, v in bycol.get(j, []):  # (X G)_{ij} = sum_k X_ik G_kj
                e[i * n + k] = e.get(i * n + k, 0) + v
            for k, v in byrow.get(i, []):  # (G X)_{ij} = sum_k G_ik X_kj
                e[k * n + j] = e.get(k * n + j, 0) + sign * v
            e = {a: b for a, b in e.items() if b != 0}
            if e: eqs.append(e)
    return eqs

def eq_skew(H, n):
    """X^T H + H X = 0."""
    eqs = []
    for i in range(n):
        for j in range(n):
            e = {}
            for k in range(n):
                if H[k, j] != 0: e[k * n + i] = e.get(k * n + i, 0) + H[k, j]   # (X^T H)_ij = sum_k X_ki H_kj
                if H[i, k] != 0: e[k * n + j] = e.get(k * n + j, 0) + H[i, k]   # (H X)_ij
            e = {a: b for a, b in e.items() if b != 0}
            if e: eqs.append(e)
    return eqs

def vec_to_mat(v, n):
    M = zeros(n)
    for k, x in v.items(): M[k // n, k % n] = Fr(x)
    return M

def mat_to_vec(M):
    n, m = M.shape
    return {i * m + j: M[i, j] for i in range(n) for j in range(m) if M[i, j] != 0}

def span_dim(mats):
    if not mats: return 0
    return rank_exact([mat_to_vec(M) for M in mats], mats[0].size)

def solve_exact(cols, rhs):
    """exact Fraction solve of sum_t x_t cols[t] = rhs (dict vectors); None if inconsistent; free vars set to 0."""
    keys = set(rhs); [keys.update(c) for c in cols]
    rows = [[Fr(c.get(k, 0)) for c in cols] + [Fr(rhs.get(k, 0))] for k in keys]
    m = len(cols); piv = []; r = 0
    for col in range(m):
        p = next((i for i in range(r, len(rows)) if rows[i][col] != 0), None)
        if p is None: continue
        rows[r], rows[p] = rows[p], rows[r]; inv = 1 / rows[r][col]; rows[r] = [x * inv for x in rows[r]]
        for i in range(len(rows)):
            if i != r and rows[i][col] != 0:
                f = rows[i][col]; rows[i] = [a - f * b for a, b in zip(rows[i], rows[r])]
        piv.append(col); r += 1
    if any(row[m] != 0 for row in rows[r:]): return None
    x = [Fr(0)] * m
    for i, col in enumerate(piv): x[col] = rows[i][m]
    return x

def coords(mats, X):
    """coordinates of X in the span of independent mats (exact), or None."""
    return solve_exact([mat_to_vec(M) for M in mats], mat_to_vec(X))

def br(A, B): return A.dot(B) - B.dot(A)
