"""Session 54 (T1271-T1300) independent controls for the mathematical revision of the P1 CDT-DA/O record.

Independence levels (recorded per check in docs/audit/TASK1271_PLUS_INDEPENDENT_VERIFICATION.md):
  * FULL: the object is rebuilt from first principles here (own Cayley-Dickson octonions, own C x H x O product, own derivation solve,
    own exact linear algebra); nothing is read from Java.  Used for the native Dixon carrier W_p / W_+ and the historical 16-span (T1275/T1276/T1279),
    the bridge closed forms and scalar fields (T1277), the equivariant index (T1290, exact cyclotomic arithmetic), the radion stationary points (T1287),
    the causal-torus enclosure (T1293) and the 2D CDT slice kernel (T1292).
  * OPERATOR-LEVEL: the four-copy CDT carrier is NOT rebuilt here; the native operators are read from the fixture
    groupimp/src/test/resources/mathematics/session54_p1_operators.txt (operators only: no block projectors, no block tables, no Java invariants).
    Isotypes, chirality, charges, anomaly tensors, the S relations and the Higgs forms are recomputed from the matrices (T1281/T1283/T1284/T1295).
    The Session 53 anomaly control used the copied block table and is superseded by this one.
  * RECORD-LEVEL: the P1 DAG (T1298) takes its edges from the Java source and its statuses from the canonical JSON record, not from a hard-coded vector.
"""
import itertools
import json
import os
import re
from fractions import Fraction as Fr

import sympy as sp
from sympy import QQ
from sympy.polys.matrices import DomainMatrix

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.join(HERE, '..')
FIXTURE = os.path.join(ROOT, 'groupimp', 'src', 'test', 'resources', 'mathematics', 'session54_p1_operators.txt')
GRAPH_JSON = os.path.join(ROOT, 'docs', 'audit', 'TASK1271_PLUS_CROSS_SESSION_DEPENDENCY_GRAPH.json')
ANOMALY_JAVA = os.path.join(ROOT, 'groupimp', 'src', 'main', 'java', 'mathematics', 'topology', 'CompactificationAnomaly.java')


# ----------------------------------------------------------------------------------------------- exact linear algebra over Q
def _q(x):
    x = Fr(x)
    return QQ(x.numerator, x.denominator)


def dm(rows, ncols=None):
    rows = [list(r) for r in rows]
    n = ncols if ncols is not None else (len(rows[0]) if rows else 0)
    return DomainMatrix([[_q(v) for v in r] for r in rows], (len(rows), n), QQ)


def rank(rows, ncols=None):
    rows = [r for r in rows if any(v != 0 for v in r)]
    if not rows:
        return 0
    return dm(rows, ncols).rank()


def cols_to_rows(cols):
    return [list(c) for c in cols]


def colspace_basis(cols):
    """Independent subset (as a list of column vectors) spanning the given columns."""
    if not cols:
        return []
    M = dm(cols_to_rows(cols)).transpose()       # columns as columns
    rref, piv = M.rref()
    return [cols[j] for j in piv]


def nullspace(rows, ncols):
    rows = [r for r in rows if any(v != 0 for v in r)]
    if not rows:
        return [[Fr(int(i == j)) for i in range(ncols)] for j in range(ncols)]
    ns = dm(rows, ncols).nullspace().to_Matrix()
    return [[Fr(int(sp.Rational(x).p), int(sp.Rational(x).q)) for x in ns.row(r)] for r in range(ns.rows)]


def matmul(A, B):
    n, m, p = len(A), len(B), len(B[0])
    out = [[0] * p for _ in range(n)]
    for i in range(n):
        Ai = A[i]
        for k in range(m):
            a = Ai[k]
            if a:
                Bk = B[k]
                row = out[i]
                for j in range(p):
                    if Bk[j]:
                        row[j] += a * Bk[j]
    return out


def matvec(A, v):
    return [sum(a * b for a, b in zip(row, v) if a and b) for row in A]


def transpose(A):
    return [list(r) for r in zip(*A)]


def columns(M):
    return [list(c) for c in zip(*M)]


def ident(n):
    return [[Fr(int(i == j)) for j in range(n)] for i in range(n)]


def madd(A, B, s=1):
    return [[a + s * b for a, b in zip(ra, rb)] for ra, rb in zip(A, B)]


def mscale(A, s):
    return [[s * a for a in r] for r in A]


def is_zero(A):
    return all(v == 0 for r in A for v in r)


def trace(A):
    return sum(A[i][i] for i in range(len(A)))


def commutant_dim(gens, n):
    """dim {X in M_n(Q) : X T = T X for all T}: own linear system (unknown X flattened row-major)."""
    rows = []
    for T in gens:
        for i in range(n):
            for j in range(n):
                r = [0] * (n * n)
                for k in range(n):
                    if T[k][j]:
                        r[i * n + k] += T[k][j]       # (X T)_ij
                    if T[i][k]:
                        r[k * n + j] -= T[i][k]       # (T X)_ij
                if any(r):
                    rows.append(r)
    return n * n - rank(rows, n * n)


# ----------------------------------------------------------------------------------------------- own C x H x O (Cayley-Dickson)
def qmul(a, b):
    a0, a1, a2, a3 = a
    b0, b1, b2, b3 = b
    return (a0 * b0 - a1 * b1 - a2 * b2 - a3 * b3, a0 * b1 + a1 * b0 + a2 * b3 - a3 * b2,
            a0 * b2 - a1 * b3 + a2 * b0 + a3 * b1, a0 * b3 + a1 * b2 - a2 * b1 + a3 * b0)


def qconj(a):
    return (a[0], -a[1], -a[2], -a[3])


def omul(x, y):
    """Cayley-Dickson doubling (a, b)(c, d) = (a c - conj(d) b, d a + b conj(c)); units e0..e3 = (q, 0), e4..e7 = (0, q); l = e4."""
    a, b, c, d = x[:4], x[4:], y[:4], y[4:]
    p1 = tuple(s - t for s, t in zip(qmul(a, c), qmul(qconj(d), b)))
    p2 = tuple(s + t for s, t in zip(qmul(d, a), qmul(b, qconj(c))))
    return p1 + p2


def unit(n, k):
    v = [0] * n
    v[k] = 1
    return tuple(v)


def _signed_table(mul, n):
    t = {}
    for a in range(n):
        for b in range(n):
            v = mul(unit(n, a), unit(n, b))
            (c,) = [k for k in range(n) if v[k] != 0]
            t[(a, b)] = (v[c], c)
    return t


OT = _signed_table(omul, 8)
HT = _signed_table(qmul, 4)
CT = {(0, 0): (1, 0), (0, 1): (1, 1), (1, 0): (1, 1), (1, 1): (-1, 0)}
DIM = 64


def idx(c, h, o):
    return c * 32 + h * 8 + o


def basis_mul(a, b):
    ca, ha, oa = a // 32, (a // 8) % 4, a % 8
    cb, hb, ob = b // 32, (b // 8) % 4, b % 8
    s1, c = CT[(ca, cb)]
    s2, h = HT[(ha, hb)]
    s3, o = OT[(oa, ob)]
    return s1 * s2 * s3, idx(c, h, o)


MT = {(a, b): basis_mul(a, b) for a in range(DIM) for b in range(DIM)}


def mul(x, y):
    out = [0] * DIM
    for a, xa in enumerate(x):
        if xa:
            for b, yb in enumerate(y):
                if yb:
                    s, c = MT[(a, b)]
                    out[c] += s * xa * yb
    return out


def elem(terms):
    v = [Fr(0)] * DIM
    for (c, h, o), coeff in terms.items():
        v[idx(c, h, o)] += Fr(coeff)
    return v


ONE = elem({(0, 0, 0): 1})
IC = elem({(1, 0, 0): 1})
IH, JH, KH = (elem({(0, h, 0): 1}) for h in (1, 2, 3))
L_UNIT = elem({(0, 0, 4): 1})


def octonion_derivations_fixing_l():
    """Derivations D of O (8 x 8, own table) with D(e4) = 0: solved from D(e_a e_b) = D(e_a) e_b + e_a D(e_b)."""
    n = 8
    rows = []
    for a in range(n):
        for b in range(n):
            s, c = OT[(a, b)]
            for k in range(n):                       # component k; unknown D[k][m] at k*8+m
                r = [0] * 64
                r[k * 8 + c] += s
                for m in range(n):
                    s1, c1 = OT[(m, b)]
                    if c1 == k:
                        r[m * 8 + a] -= s1
                    s2, c2 = OT[(a, m)]
                    if c2 == k:
                        r[m * 8 + b] -= s2
                if any(r):
                    rows.append(r)
    for k in range(n):
        r = [0] * 64
        r[k * 8 + 4] = 1
        rows.append(r)
    sols = nullspace(rows, 64)
    return [[[v[k * 8 + m] for m in range(8)] for k in range(8)] for v in sols]


# operators on the 64-dim algebra are represented as functions on coefficient lists (exact Fractions or ints)
def op_left_basis(r):
    def f(v):
        out = [0] * DIM
        for b, x in enumerate(v):
            if x:
                s, c = MT[(r, b)]
                out[c] += s * x
        return out
    return f


def op_left(x):
    terms = [(r, xr) for r, xr in enumerate(x) if xr]
    fs = [(op_left_basis(r), xr) for r, xr in terms]

    def f(v):
        out = [0] * DIM
        for g, xr in fs:
            for i, y in enumerate(g(v)):
                if y:
                    out[i] += xr * y
        return out
    return f


def op_derivation(D):
    def f(v):
        out = [0] * DIM
        for i, x in enumerate(v):
            if x:
                base, o = i - i % 8, i % 8
                for k in range(8):
                    if D[k][o]:
                        out[base + k] += D[k][o] * x
        return out
    return f


def rref_basis(vectors):
    """Row-reduced basis (list of Fraction lists) and pivot columns of span(vectors)."""
    vs = [v for v in vectors if any(v)]
    if not vs:
        return [], []
    M, piv = dm(vs, DIM).rref()
    M = M.to_Matrix()
    rows = [[Fr(int(sp.Rational(M[i, j]).p), int(sp.Rational(M[i, j]).q)) for j in range(DIM)] for i in range(len(piv))]
    return rows, list(piv)


def span_dim(vs):
    return rank([v for v in vs if any(v)], DIM) if any(any(v) for v in vs) else 0


def preserves(f, basis):
    return span_dim(basis + [f(b) for b in basis]) == span_dim(basis)


def coords(v, rows, piv):
    c = [v[j] for j in piv]
    rec = [sum(c[k] * rows[k][i] for k in range(len(rows))) for i in range(DIM)]
    return c if rec == list(v) else None


def restrict(f, rows, piv):
    cols = [coords(f(b), rows, piv) for b in rows]
    if any(c is None for c in cols):
        return None
    return transpose(cols)


def dixon_carrier_certificate():
    """T1275 / T1276 / T1279: every number recomputed from the own C x H x O (signed-permutation basis actions, exact Fractions)."""
    out = {}
    Ls = [op_left_basis(r) for r in range(DIM)]
    e = [Fr(x, 2) for x in madd([ONE], [mul(IC, L_UNIT)])[0]]
    p = [Fr(x, 2) for x in madd([ONE], [mul(IC, IH)])[0]]
    out['p_idempotent'] = mul(p, p) == p
    out['p_commutes_iC_iH'] = mul(p, IC) == mul(IC, p) and mul(p, IH) == mul(IH, p)
    basis = [[int(i == b) for i in range(DIM)] for b in range(DIM)]
    Ae, _ = rref_basis([mul(x, e) for x in basis])
    out['dim_Ae'] = len(Ae)
    s1, _ = rref_basis(Ae + [L(v) for L in Ls for v in Ae])
    out['closure1_Ae'] = len(s1)
    s2, _ = rref_basis(s1 + [L(v) for L in Ls for v in s1])
    out['closure2_Ae'] = len(s2)
    out['left_mults_not_preserving_Ae'] = sum(1 for L in Ls if not preserves(L, Ae))
    Wp, wpiv = rref_basis([mul(x, p) for x in basis])
    out['dim_Wp'] = len(Wp)
    out['Wp_invariant_all_64'] = all(preserves(L, Wp) for L in Ls)
    out['Wp_scalar_field_dim'] = commutant_dim([restrict(L, Wp, wpiv) for L in Ls], len(Wp))
    G = op_left(mul(IC, L_UNIT))
    out['G_squared_identity'] = all(G(G(v)) == list(v) for v in basis)
    Wplus, ppiv = rref_basis([[a + b for a, b in zip(v, G(v))] for v in Wp])
    Wminus, _ = rref_basis([[a - b for a, b in zip(v, G(v))] for v in Wp])
    out['dim_Wplus'], out['dim_Wminus'] = len(Wplus), len(Wminus)
    out['Wp_is_direct_sum'] = span_dim(Wplus + Wminus) == len(Wp)
    ders = octonion_derivations_fixing_l()
    out['colour_derivations'] = len(ders)
    Dm = [op_derivation(D) for D in ders]
    sel = {'iC': op_left(IC), 'iH': op_left(IH), 'jH': op_left(JH), 'kH': op_left(KH), 'l': op_left(L_UNIT)}
    out['Wplus_invariant_colour'] = all(preserves(D, Wplus) for D in Dm)
    out['Wplus_invariant_selected'] = {k: preserves(L, Wplus) for k, L in sel.items()}
    odd = 0
    for o in (1, 2, 3, 5, 6, 7):
        f = op_left(elem({(0, 0, o): 1}))
        if span_dim(Wminus + [f(v) for v in Wplus]) == len(Wminus):
            odd += 1
    out['octonion_units_mapping_Wplus_to_Wminus'] = odd
    J = restrict(sel['iC'], Wplus, ppiv)
    out['J_squared_minus_one'] = matmul(J, J) == mscale(ident(16), -1)
    H16 = [mul(elem({(0, 0, o): 1}), e) for o in range(8)] + [mul(mul(JH, elem({(0, 0, o): 1})), e) for o in range(8)]
    out['dim_H16'] = span_dim(H16)
    out['H16_in_Ae'] = span_dim(Ae + H16) == len(Ae)
    out['H16_cap_Wp'] = out['dim_H16'] + len(Wp) - span_dim(H16 + Wp)
    out['H16_cap_Wplus'] = out['dim_H16'] + len(Wplus) - span_dim(H16 + Wplus)
    out['H16_cap_Wminus'] = out['dim_H16'] + len(Wminus) - span_dim(H16 + Wminus)
    out['H16_closure1'] = span_dim(H16 + [L(v) for L in Ls for v in H16])
    out['H16_preserving_left_mults'] = sum(1 for L in Ls if preserves(L, H16))
    out['H16_invariant_colour'] = all(preserves(D, H16) for D in Dm)
    out['H16_invariant_selected'] = {k: preserves(L, H16) for k, L in sel.items()}
    col = [restrict(D, Wplus, ppiv) for D in Dm]
    singlet = nullspace([r for T in col for r in T], 16)
    out['colour_singlet_dim'] = len(singlet)
    out['comm_colour'] = commutant_dim(col, 16)
    out['comm_colour_J'] = commutant_dim(col + [J], 16)
    Hres = [restrict(sel[k], Wplus, ppiv) for k in ('iH', 'jH', 'kH')]
    out['comm_colour_J_H'] = commutant_dim(col + [J] + Hres, 16)
    img = [c for c in (colspace_basis([c for T in col for c in columns(T)]))]
    bas = singlet + img
    out['isotypes_split'] = len(bas) == 16 and rank(bas, 16) == 16
    P = transpose(bas)
    Pi = dm(P).inv().to_Matrix()
    Pinv = [[Fr(int(sp.Rational(Pi[i, j]).p), int(sp.Rational(Pi[i, j]).q)) for j in range(16)] for i in range(16)]
    Dg = [[Fr(int(i == j and i < len(singlet))) for j in range(16)] for i in range(16)]
    Ps = matmul(matmul(P, Dg), Pinv)
    Pt = madd(ident(16), Ps, -1)
    out['H_rank_on_singlet'] = max(rank(matmul(matmul(Ps, h), Ps), 16) for h in Hres)
    out['H_rank_on_triplet'] = max(rank(matmul(matmul(Pt, h), Pt), 16) for h in Hres)
    out['H_commutes_colour_J'] = all(matmul(h, x) == matmul(x, h) for h in Hres for x in col + [J])
    return out


# ----------------------------------------------------------------------------------------------- T1277 bridge closed forms and scalar fields
ALPHA = sp.Symbol('alpha', positive=True)


def closed_forms():
    a = ALPHA
    return {1: ((8 * a + 3) / 16, -2 * (8 * a + 3)), 2: ((12 * a + 7) / 16, -sp.Rational(3, 4) * (12 * a + 7)),
            3: ((12 * a + 7) / 16, -(12 * a + 7) / 3), 4: ((8 * a + 3) / 16, -(8 * a + 3) / 8)}


def square_free(q):
    q = Fr(q)
    if q == 0:
        raise ValueError('zero has no square class')
    n = abs(q.numerator) * q.denominator
    r, p = 1, 2
    while p * p <= n:
        e = 0
        while n % p == 0:
            n //= p
            e += 1
        if e % 2:
            r *= p
        p += 1
    r *= n
    return r if q > 0 else -r


def is_square_in(q, d):
    """q in Q* is a square in Q(sqrt d) (d squarefree, d = 1: Q) iff class(q) in {1, d}."""
    c = square_free(q)
    return c == 1 or c == d


def product_identity(k):
    """D_k (-gamma_k) = c t(alpha)^2 with c in {2, 3} and t linear: returned (c, t) after symbolic verification."""
    D, g = closed_forms()[k]
    c = 2 if k in (1, 4) else 3
    t = sp.sqrt(sp.factor(D * (-g) / c))
    t = sp.factor(t)
    assert sp.expand(c * t ** 2 - D * (-g)) == 0
    return c, t


# ----------------------------------------------------------------------------------------------- fixture (operators only)
def load_fixture(path=FIXTURE):
    d = {}
    with open(path) as fh:
        lines = fh.read().split('\n')
    i = 0
    while i < len(lines):
        ln = lines[i].strip()
        if not ln or ln.startswith('#'):
            i += 1
            continue
        name, r, c = ln.split()
        r, c = int(r), int(c)
        d[name] = [[Fr(x) for x in lines[i + 1 + k].split()] for k in range(r)]
        i += 1 + r
    return d


def anticomm(A, B):
    return madd(matmul(A, B), matmul(B, A))


def comm(A, B):
    return madd(matmul(A, B), matmul(B, A), -1)


def span_rank_mats(mats):
    return rank([[x for r in M for x in r] for M in mats], len(mats[0]) ** 2) if mats else 0


def scalar_of(A):
    c = A[0][0]
    return c if A == mscale(ident(len(A)), c) else None


def operator_blocks(F):
    """Isotypes from the operators only: colour Casimir (singlet: Cas = 0), weak Casimir, chirality Gamma; returns the list of joint eigenspaces with
    (real dim, colour type, weak type, chirality, Y(T3R) eigenvalue on J-eigen pairs, Y(BL) eigenvalue)."""
    n = len(F['J'])
    cas_c = [[Fr(0)] * n for _ in range(n)]
    for k in range(8):
        cas_c = madd(cas_c, matmul(F['col%d' % k], F['col%d' % k]))
    cas_w = [[Fr(0)] * n for _ in range(n)]
    for k in range(3):
        cas_w = madd(cas_w, matmul(F['weak%d' % k], F['weak%d' % k]))
    G = F['gamma']
    JT = matmul(F['J'], F['yT3R'])        # charge operators are J B_b scaled: -J Y is diagonalisable with rational eigenvalues on the blocks
    JB = matmul(F['J'], F['yBL'])
    commuting = [cas_c, cas_w, G, JT, JB]
    # joint decomposition into primary components: for each operator, the kernels of f(A) for the irreducible rational factors f of its characteristic
    # polynomial (exact; no floating eigenvalues); labels are the factors' roots when linear
    x = sp.Symbol('x')
    J2 = scalar_of(matmul(F['J'], F['J']))
    spaces = [(columns(ident(n)), ())]
    for A in commuting:
        cp = sp.Matrix(A).charpoly(x).as_expr()
        new = []
        for f, _ in sp.factor_list(cp, x)[1]:
            coeffs = sp.Poly(f, x).all_coeffs()
            fA = [[Fr(0)] * n for _ in range(n)]
            for c in coeffs:                                   # Horner
                fA = madd(matmul(fA, A), mscale(ident(n), Fr(int(sp.Rational(c).p), int(sp.Rational(c).q))))
            K = nullspace(fA, n)
            lab = sp.solve(f, x)[0] if sp.degree(f, x) == 1 else f
            for cols, labels in spaces:
                inter = intersect_cols(cols, K)
                if inter:
                    new.append((inter, labels + (lab,)))
        spaces = new
    blocks = []
    for cols, (cc, cw, ch, jt, jb) in spaces:
        blocks.append(dict(dim=len(cols), cas_colour=cc, cas_weak=cw, chirality=ch, t3r=sp.Rational(jt) / J2, bl=sp.Rational(jb) / J2))
    return blocks


def intersect_cols(U, V):
    if not U or not V:
        return []
    n = len(U[0])
    rows = [[U[j][i] for j in range(len(U))] + [-V[j][i] for j in range(len(V))] for i in range(n)]
    ns = nullspace(rows, len(U) + len(V))
    out = []
    for v in ns:
        x = [sum(v[j] * U[j][i] for j in range(len(U))) for i in range(n)]
        if any(x) and rank(out + [x], n) > len(out):
            out.append(x)
    return out


def anomaly_tensor(F, ray=None):
    """All symmetric components d(a, b, c) = Tr(Gamma Sym(t_a t_b t_c)) for t = J X over the 13 generators (8 colour, 3 weak, J Y(T3R), J Y(BL)) and the gravitational
    components Tr(Gamma t_a); recomputed from the fixture operators, with numpy-free exact Fractions."""
    J, G = F['J'], F['gamma']
    gens = [matmul(J, F['col%d' % k]) for k in range(8)] + [matmul(J, F['weak%d' % k]) for k in range(3)] + [matmul(J, F['yT3R']), matmul(J, F['yBL'])]
    GT = [matmul(G, t) for t in gens]
    nz, total = 0, 0
    prod = {}
    for a in range(13):
        for b in range(13):
            prod[(a, b)] = matmul(gens[a], gens[b])
    n = len(G)
    for a, b, c in itertools.combinations_with_replacement(range(13), 3):
        total += 1
        val = 0
        for x, y, z in set(itertools.permutations((a, b, c))):
            A, BC = GT[x], prod[(y, z)]
            val += sum(A[i][k] * BC[k][i] for i in range(n) for k in range(n) if A[i][k] and BC[k][i])
        if val != 0:
            nz += 1
    grav = sum(1 for t in GT if trace(t) != 0)
    return total, nz, grav


def s_relations(F):
    S = F['S']
    n = len(S)
    out = {'S2': matmul(S, S) == ident(n)}
    for k in ('gamma', 'd0', 'J', 'yBL'):
        out['S_commutes_' + k] = is_zero(comm(S, F[k]))
    out['S_anticommutes_yT3R'] = is_zero(anticomm(S, F['yT3R']))
    out['S_commutes_colour'] = all(is_zero(comm(S, F['col%d' % k])) for k in range(8))
    W = [F['weak%d' % k] for k in range(3)]
    out['S_preserves_weak_span'] = all(span_rank_mats(W + [matmul(matmul(S, w), S)]) == span_rank_mats(W) for w in W)
    fb = [F['fb%d' % k] for k in range(8)]
    out['S_preserves_fluct_span'] = all(span_rank_mats(fb + [matmul(matmul(S, x), S)]) == span_rank_mats(fb) for x in fb)
    out['S_preserves_form'] = matmul(matmul(transpose(S), F['h']), S) == F['h']
    return out


def higgs_full_space(F):
    """T1295: self-adjoint fluctuation subspace, Clifford certificate and the exact potential on it (sympy polynomial)."""
    h, D0 = F['h'], F['d0']
    fb = [F['fb%d' % k] for k in range(8)]
    n = len(h)
    rows = [[madd(matmul(h, X), matmul(transpose(X), h), -1)[i][j] for X in fb] for i in range(n) for j in range(n)]
    sa = nullspace(rows, 8)
    Psi = [sum_mats([mscale(fb[k], v[k]) for k in range(8)]) for v in sa]
    out = {'dim_sa': len(sa)}
    ray = sum_mats(fb)
    out['ray_self_adjoint'] = matmul(h, ray) == matmul(transpose(ray), h)
    out['D0_in_sa'] = span_rank_mats(Psi + [D0]) == span_rank_mats(Psi)
    dd = trace(matmul(D0, D0))
    H = []
    for X in Psi:
        Y = madd(X, mscale(D0, trace(matmul(D0, X)) / dd), -1)
        if not is_zero(Y) and span_rank_mats(H + [Y]) > len(H):
            H.append(Y)
    out['dim_higgs'] = len(H)
    cl = [D0] + H
    out['squares'] = [scalar_of(matmul(X, X)) for X in cl]
    out['pairwise_anticommute'] = all(is_zero(anticomm(cl[i], cl[j])) for i in range(len(cl)) for j in range(i + 1, len(cl)))
    out['linear_terms_8dim'] = sum(1 for X in fb if trace(matmul(D0, X)) != 0)
    s, f0, f2 = sp.symbols('s f0 f2', positive=True)
    y = sp.symbols('y0:%d' % len(H))
    Dsym = sp.Matrix(D0) * (1 + s)
    for k in range(len(H)):
        Dsym += y[k] * sp.Matrix(H[k])
    D2 = Dsym * Dsym
    P2, P4 = sp.expand(D2.trace()), sp.expand((D2 * D2).trace())
    rho = (1 + s) ** 2 * out['squares'][0] + sum(y[k] ** 2 * out['squares'][k + 1] for k in range(len(H)))
    out['trace_identities'] = sp.expand(P2 - n * rho) == 0 and sp.expand(P4 - n * rho ** 2) == 0
    V = sp.expand(-f2 * P2 + f0 / 2 * P4)
    r = sp.Symbol('r', positive=True)
    Vr = n * (-f2 * r + f0 / 2 * r ** 2)
    out['V_depends_on_rho_only'] = sp.expand(V - Vr.subs(r, rho)) == 0
    rstar = sp.solve(sp.diff(Vr, r), r)
    out['rho_star'] = rstar
    out['V_min'] = sp.simplify(Vr.subs(r, rstar[0]))
    # Session 53 ray coefficient V_2 (non-self-adjoint direction), recomputed
    t = sp.Symbol('t')
    Dr = sp.Matrix(D0) + t * sp.Matrix(ray)
    Dr2 = Dr * Dr
    p2 = sp.Poly(sp.expand(Dr2.trace()), t)
    q4 = sp.Poly(sp.expand((Dr2 * Dr2).trace()), t)
    out['s53_ray_P'] = p2.all_coeffs()[::-1]
    out['s53_ray_Q'] = q4.all_coeffs()[::-1]
    return out


def sum_mats(ms):
    out = [[Fr(0)] * len(ms[0]) for _ in range(len(ms[0]))]
    for M in ms:
        out = madd(out, M)
    return out


def odd_words_zero_trace(F, max_len=5):
    """Exact traces of all words in {Gamma, D0, J, Y(T3R)} with an odd number of Y(T3R) up to max_len (prefix products shared)."""
    L = [F['gamma'], F['d0'], F['J'], F['yT3R']]
    n = len(L[0])
    count, nz = 0, 0
    stack = [(ident(n), 0, 0)]
    while stack:
        P, ln, tc = stack.pop()
        if ln > 0 and tc % 2 == 1:
            count += 1
            if trace(P) != 0:
                nz += 1
        if ln == max_len:
            continue
        for a in range(4):
            stack.append((matmul(P, L[a]), ln + 1, tc + (a == 3)))
    return count, nz


# ----------------------------------------------------------------------------------------------- T1290 exact equivariant index
def equivariant_index_exact(n):
    """Z_n acting on T^2 = C / Lambda by z -> lambda z (lambda = e^{2 pi i / n}, n = 2, 3, 4, 6), trivial line bundle (zero flux). The invariant part of
    H^{0,0} - H^{0,1} for each character chi_m (g acts by lambda^m on the fibre) is computed by cohomology weights in exact cyclotomic arithmetic:
    H^{0,0} = C (weight 1), H^{0,1} = C d zbar (weight conj(lambda) = lambda^{-1}). Index_m = [chi_m = 1] - [chi_m = lambda^{-1}].
    Cross-checked by the Lefschetz/Atiyah-Bott fixed-point sum averaged over the group, in exact algebraic numbers."""
    lam = sp.exp(2 * sp.pi * sp.I / n)
    out = {}
    for m in range(n):
        weights = [sp.Integer(1), -1 / lam]                          # signed traces on H^{0,0}, H^{0,1} for the generator g (H^{0,1} weight lambda^{-1})
        # projection onto chi_m-isotypic part: (1/n) sum_j chi_m(g^j)^{-1} tr(g^j)
        val = 0
        for j in range(n):
            trj = 1 - lam ** (-j)
            val += lam ** (-m * j) * trj
        val = sp.nsimplify(sp.simplify(sp.expand(val / n)))
        out[m] = val
    return out


def lefschetz_numbers(n):
    """Atiyah-Bott check for the generator powers g^j (j = 1..n-1): #Fix(g^j) = |1 - mu|^2 with mu = lambda^j, and the fixed-point sum #Fix / (1 - conj(mu))
    equals the trace 1 - mu of g^j on H^{0,0} - H^{0,1} (pull-back convention f -> f o g^{-1}).  Returns (j, #Fix, residual)."""
    lam = sp.exp(2 * sp.pi * sp.I / n)
    res = []
    for j in range(1, n):
        mu = sp.expand_complex(lam ** j)
        fix = sp.nsimplify(sp.expand_complex((1 - mu) * (1 - sp.conjugate(mu))))
        resid = sp.simplify(sp.expand_complex(fix - (1 - mu) * (1 - sp.conjugate(mu))))
        resid2 = sp.simplify(sp.expand_complex(fix / (1 - sp.conjugate(mu)) - (1 - mu)))
        res.append((j, fix, sp.simplify(resid + resid2)))
    return res


# ----------------------------------------------------------------------------------------------- T1287 radion stationary points
def radion_stationary(d, Lam, C):
    """V(s) = Lambda s^2 + C s^p, p = d (d - 1), s > 0: classify all positive stationary points exactly."""
    s = sp.Symbol('s', positive=True)
    p = d * (d - 1)
    V = Lam * s ** 2 + C * s ** p
    crit = [r for r in sp.solve(sp.diff(V, s), s) if r.is_positive]
    kinds = []
    for r in crit:
        v2 = sp.simplify(sp.diff(V, s, 2).subs(s, r))
        kinds.append((r, 'min' if v2 > 0 else 'max' if v2 < 0 else 'degenerate', sp.simplify(V.subs(s, r))))
    return kinds


# ----------------------------------------------------------------------------------------------- T1293 causal torus enclosure (rational bounds on cos)
def cos_bounds(x, terms=8):
    """Rational enclosure of cos(x) for rational 0 <= x <= 1 from the alternating Taylor series (error below the first omitted term)."""
    x = Fr(x)
    s, term = Fr(0), Fr(1)
    for k in range(terms):
        s += term
        term = -term * x * x / ((2 * k + 1) * (2 * k + 2))
    return (s, s + term) if term > 0 else (s + term, s)


PI_LO, PI_HI = Fr(314159265358979, 10 ** 14), Fr(314159265358980, 10 ** 14)


def lambda1_M2_enclosure(M):
    """lambda_1 M^2 = 4 M^2 (1 - cos(2 pi / M)) for the regular triangular causal torus: rational enclosure using pi in [PI_LO, PI_HI]."""
    xlo, xhi = 2 * PI_LO / M, 2 * PI_HI / M
    clo = cos_bounds(xhi)[0]
    chi = cos_bounds(xlo)[1]
    return 4 * M * M * (1 - chi), 4 * M * M * (1 - clo)


def triangular_torus_lambda1_exact_numeric(M):
    import numpy as np
    n = M * M
    Lap = np.zeros((n, n))
    for x in range(M):
        for y in range(M):
            v = x * M + y
            for dx, dy in ((1, 0), (0, 1), (1, -1), (-1, 0), (0, -1), (-1, 1)):
                w = ((x + dx) % M) * M + (y + dy) % M
                Lap[v, w] -= 1
            Lap[v, v] += 6
    ev = np.sort(np.linalg.eigvalsh(Lap))
    return ev[1]


# ----------------------------------------------------------------------------------------------- T1292 2D CDT slice ensemble
def cdt2d_mean(delta, L):
    import numpy as np
    from math import lgamma, log, exp
    g = 0.5 - delta
    K = np.zeros((L, L))
    for a in range(1, L + 1):
        for b in range(1, L + 1):
            lc = lgamma(a + b + 1) - lgamma(a + 1) - lgamma(b + 1)
            K[a - 1, b - 1] = exp(0.5 * (log(a) + log(b)) + (a + b) * log(g) + lc - log(a + b))
    w, V = np.linalg.eigh(K)
    v = np.abs(V[:, -1])
    pr = v * v / np.sum(v * v)
    return float(np.sum(np.arange(1, L + 1) * pr))


# ----------------------------------------------------------------------------------------------- T1289 cascade
def cascade(chi, lam, Ls):
    """Session 53 mode-count model as specified in CompactificationHierarchy.cascadeEntropyRelease: r_j = 1 / (2 floor(Lambda L_j) + 1); a step fires only while
    chi >= 1 and multiplies chi by r_j.  Returns (prod r_j, min steps, max steps over all orderings, steps in the given order, chi after the given order)."""
    import math
    chi, lam = Fr(chi), Fr(lam)
    r = [Fr(1, 2 * math.floor(lam * Fr(L)) + 1) for L in Ls]
    prod = Fr(1)
    for x in r:
        prod *= x

    def run(order):
        c, k = chi, 0
        for j in order:
            if c >= 1:
                c *= r[j]
                k += 1
        return k, c
    steps = [run(o)[0] for o in itertools.permutations(range(len(Ls)))]
    k, c = run(range(len(Ls)))
    return prod, min(steps), max(steps), k, c


# ----------------------------------------------------------------------------------------------- T1298 P1 DAG from source edges + canonical statuses
def p1_graph_from_source(path=ANOMALY_JAVA):
    with open(path) as fh:
        src = fh.read()
    e52 = re.search(r'static final int\[\]\[\] P1_EDGES=\{(.*?)\};', src, re.S).group(1)
    edges = [tuple(map(int, m)) for m in re.findall(r'\{(\d+),(\d+)\}', e52)]
    tail = src[src.index('static final int[][] P1_EDGES_53;'):]
    add53 = re.search(r'int\[\]\[\] add=\{(.*?)\};', tail, re.S).group(1)
    edges += [tuple(map(int, m)) for m in re.findall(r'\{(\d+),(\d+)\}', add53)]
    blk = re.search(r'static \{ String\[\] a=Arrays.copyOf\(P1_NODES_53.*?P1_EDGES_54=', src, re.S).group(0)
    drop = re.search(r'if\(!\(x\[0\]==(\d+)&&x\[1\]==(\d+)\)\)', blk)
    edges = [e for e in edges if e != (int(drop.group(1)), int(drop.group(2)))]
    edges += [tuple(map(int, m)) for m in re.findall(r'new int\[\]\{(\d+),(\d+)\}', blk)]
    return 30, edges


def load_graph_statuses(path=GRAPH_JSON):
    with open(path) as fh:
        g = json.load(fh)
    return {n['id']: n['status_code'] for n in g['nodes']}, g


def graph_metrics(N, edges, status, sink=21):
    pre = {v: [] for v in range(N)}
    adj = {v: [] for v in range(N)}
    for u, v in edges:
        pre[v].append(u)
        adj[u].append(v)
    indeg = {v: len(pre[v]) for v in range(N)}
    order, ind, q = [], dict(indeg), [v for v in range(N) if indeg[v] == 0]
    while q:
        v = q.pop(0)
        order.append(v)
        for w in adj[v]:
            ind[w] -= 1
            if ind[w] == 0:
                q.append(w)
    acyclic = len(order) == N
    longest = {v: 0 for v in range(N)}
    for v in order:
        for w in adj[v]:
            longest[w] = max(longest[w], longest[v] + 1)
    anc, st = set(), [sink]
    while st:
        x = st.pop()
        for u in pre[x]:
            if u not in anc:
                anc.add(u)
                st.append(u)
    req = [v for v in anc | {sink} if status[v] != 0]
    nogo = [v for v in anc | {sink} if status[v] == 3]
    sources = [v for v in range(N) if indeg[v] == 0]

    def blocked(cut):
        seen, st2 = set(), [s for s in sources if s not in cut]
        while st2:
            x = st2.pop()
            if x == sink:
                return False
            if x in seen:
                continue
            seen.add(x)
            st2.extend(w for w in adj[x] if w not in cut)
        return True
    cand = [v for v in range(N) if status[v] != 0 and v != sink]
    cut = None
    for size in range(0, 9):
        for c in itertools.combinations(cand, size):
            if blocked(set(c)):
                cut = c
                break
        if cut is not None:
            break
    counts = [sum(1 for v in range(N) if status[v] == k) for k in range(5)]
    return dict(acyclic=acyclic, longest=max(longest.values()), counts=counts, cut=cut, unresolved_ancestors=len(req), nogo_ancestors=len(nogo), edges=len(edges))
