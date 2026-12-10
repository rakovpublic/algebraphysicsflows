"""Session 30 independent controls (T861 S_sol derivation, T861.D Regge vs canonical transport, T862, T863 graded Dixon lifts,
T865 Clifford/quaternion sectors, T867 colour commutant and B-L ray, T870 index arithmetic).

Independent of the Java implementation: the soldered product is built here with SYMBOLIC constants (c1, c2, c3, lambda) and the
composition equations N(xy) = N(x)N(y) are SOLVED with sympy (Java only checks the solution); invariant-form and equivariant-product
spaces are computed with sympy nullspaces; the Dixon table and octonions are the Session 27 Python ones (own Cayley-Dickson code);
Clifford algebras are built from bitmask blades written here.  Exact arithmetic throughout.  Run: python3 tools/session30_controls.py
"""
import itertools, random, json
from fractions import Fraction as Fr
import sympy as sp
from sympy.combinatorics import Permutation
import session27_controls as s27
import session29_controls as s29


# ---------------------------------------------------------------- T861: soldered algebra R + Lambda^2_eps V + V with symbolic constants
def E(i, j):
    M = sp.zeros(4, 4); M[i, j] = 1; M[j, i] = -1; return M


def twoforms(eps):
    return [E(0, 1) + eps * E(2, 3), E(0, 2) - eps * E(1, 3), E(0, 3) + eps * E(1, 2)]


def build(c1, c2, c3, lam, eps=1):
    """Standard-bracket ansatz: A x A -> c1 [ , ]_so(3), A x V -> c2 Omega v, V x V -> c3 sum <v, Omega_a w> w_a; |w_a|^2 = lam."""
    Om = twoforms(eps)

    def cross(x, y):
        a, v = x[:3], sp.Matrix(x[3:]); b, w = y[:3], sp.Matrix(y[3:])
        outA = [0, 0, 0]; outV = sp.zeros(4, 1)
        for (i, j, k) in [(0, 1, 2), (1, 2, 0), (2, 0, 1)]:
            outA[k] += c1 * (a[i] * b[j] - a[j] * b[i])
        for i in range(3):
            outV += c2 * (a[i] * (Om[i] * w) - b[i] * (Om[i] * v))
            outA[i] += c3 * (v.T * Om[i] * w)[0]
        return list(outA) + list(outV)

    def dot(x, y):
        return lam * sum(x[i] * y[i] for i in range(3)) + sum(x[i] * y[i] for i in range(3, 7))

    def mul(X, Y):
        cr = cross(X[1:], Y[1:])
        return [X[0] * Y[0] - dot(X[1:], Y[1:])] + [X[0] * Y[1 + i] + Y[0] * X[1 + i] + cr[i] for i in range(7)]

    def N(X):
        return X[0] ** 2 + dot(X[1:], X[1:])
    return mul, N, Om


def t861_composition_solutions(eps=1, fixed_lambda=None):
    c1, c2, c3, lam = sp.symbols('c1 c2 c3 lam', real=True)
    L = lam if fixed_lambda is None else sp.Integer(fixed_lambda)
    xs = sp.symbols('x0:8'); ys = sp.symbols('y0:8')
    mul, N, _ = build(c1, c2, c3, L, eps)
    d = sp.expand(N(mul(list(xs), list(ys))) - N(list(xs)) * N(list(ys)))
    eqs = list(set(sp.Poly(d, *xs, *ys).coeffs()))
    return sp.solve(eqs, [c1, c2, c3], dict=True)


I8 = [[int(i == j) for i in range(8)] for j in range(8)]


def table(c1, c2, c3, eps=1):
    mul, _, Om = build(sp.Integer(c1), sp.Integer(c2), sp.Integer(c3), 1, eps)
    return [[mul(I8[a], I8[b]) for b in range(8)] for a in range(8)], Om


def mulT(T, x, y):
    out = [0] * 8
    for a in range(8):
        if x[a] == 0:
            continue
        for b in range(8):
            if y[b] == 0:
                continue
            for k in range(8):
                out[k] += x[a] * y[b] * T[a][b][k]
    return out


def derivations(T):
    unk = sp.symbols('d0:64'); D = sp.Matrix(8, 8, unk); eqs = []
    for a in range(8):
        for b in range(8):
            lhs = D * sp.Matrix(T[a][b]); r1 = mulT(T, list(D[:, a]), I8[b]); r2 = mulT(T, I8[a], list(D[:, b]))
            eqs += [lhs[k] - r1[k] - r2[k] for k in range(8)]
    A = sp.Matrix([[sp.diff(e, u) for u in unk] for e in eqs])
    return [sp.Matrix(8, 8, list(v)) for v in A.nullspace()]


def so4_lift(X, Om):
    M = sp.zeros(8, 8); M[4:8, 4:8] = X
    for i in range(3):
        C = X * Om[i] - Om[i] * X
        for j in range(3):
            M[1 + j, 1 + i] = sp.Rational((C.T * Om[j]).trace(), 4)
    return M


def t861_structure(eps=1):
    T, Om = table(eps, 1, -1, eps)
    D = derivations(T)
    gens = [so4_lift(E(i, j), Om) for i, j in itertools.combinations(range(4), 2)]
    isder = lambda M: all(M * sp.Matrix(T[a][b]) == sp.Matrix(mulT(T, list(M[:, a]), I8[b])) + sp.Matrix(mulT(T, I8[a], list(M[:, b])))
                          for a in range(8) for b in range(8))
    alt = all(mulT(T, mulT(T, I8[a], I8[a]), I8[b]) == mulT(T, I8[a], mulT(T, I8[a], I8[b])) for a in range(8) for b in range(8))
    # invariant 3-forms
    idx = list(itertools.combinations(range(7), 3)); ph = sp.symbols('p0:35')

    def phv(i, j, k):
        if len({i, j, k}) < 3:
            return 0
        s = sorted([i, j, k]); return Permutation([s.index(x) for x in (i, j, k)]).signature() * ph[idx.index(tuple(s))]
    eqs = []
    for g in gens:
        G = g[1:, 1:]
        for (i, j, k) in idx:
            eqs.append(sum(G[l, i] * phv(l, j, k) + G[l, j] * phv(i, l, k) + G[l, k] * phv(i, j, l) for l in range(7)))
    inv3 = len(sp.Matrix([[sp.diff(e, p) for p in ph] for e in eqs]).nullspace())
    cs = sp.symbols('q0:147'); pairs = list(itertools.combinations(range(7), 2))

    def pr(i, j, k):
        if i == j:
            return 0
        return cs[pairs.index((min(i, j), max(i, j))) * 7 + k] * (1 if i < j else -1)
    eqs = []
    for g in gens:
        G = g[1:, 1:]
        for (i, j) in pairs:
            for k in range(7):
                eqs.append(sum(G[k, l] * pr(i, j, l) for l in range(7)) - sum(G[l, i] * pr(l, j, k) + G[l, j] * pr(i, l, k) for l in range(7)))
    eqp = len(sp.Matrix([[sp.diff(e, p) for p in cs] for e in eqs]).nullspace())
    n = sp.Matrix([0, 0, 0, 0, 1, 1, 1, 0])
    k = sp.symbols('k0:14'); Dg = sum((k[i] * D[i] for i in range(len(D))), sp.zeros(8, 8))
    stab = len(sp.Matrix(list(Dg * n)).jacobian(k).nullspace())
    return {"alternative": alt, "dimDer": len(D), "soV_derivations": all(isder(g) for g in gens),
            "inv3": inv3, "equivariant_products": eqp, "stab_n": stab}


def t861_flip_fails(eps=1):
    xs = sp.symbols('x0:8'); ys = sp.symbols('y0:8')
    mul, N, _ = build(sp.Integer(eps), sp.Integer(1), sp.Integer(1), 1, eps)
    return sp.expand(N(mul(list(xs), list(ys))) - N(list(xs)) * N(list(ys))) != 0


# ---------------------------------------------------------------- T861.D: canonical simplicial transition versus Regge transport
def t861D_canonical_vs_regge():
    """Equilateral 4-simplex sigma = conv(e_0..e_4) in {sum x = 1} of Q^5; neighbour across F = conv(e_1..e_4) is conv(v', e_1..e_4), v' the
    reflection of e_0 in aff(F). The canonical simplicial map (fixing F, e_0 -> v') has linear part = the reflection: det -1 on the direction
    space; the Regge (unfolding) transport is the identity in the common flat chart: det +1."""
    e = [[Fr(int(i == j)) for j in range(5)] for i in range(5)]
    c = [sum(e[k][j] for k in range(1, 5)) / 4 for j in range(5)]
    vp = [2 * c[j] - e[0][j] for j in range(5)]
    dirs = [[e[k][j] - e[1][j] for j in range(5)] for k in (0, 2, 3, 4)]          # basis of the direction space (in sigma)
    img = [[vp[j] - e[1][j] for j in range(5)]] + dirs[1:]                         # images under the affine map fixing e_1..e_4
    # coordinates of img in the basis dirs: solve exactly
    B = sp.Matrix(dirs).T; Im = sp.Matrix(img).T
    X = (B.T * B).inv() * B.T * Im
    equilateral = all(sum((vp[j] - e[k][j]) ** 2 for j in range(5)) == 2 for k in range(1, 5))
    return {"det_canonical": int(X.det()), "det_regge": 1, "neighbour_equilateral": equilateral, "v_prime": [str(x) for x in vp]}


# ---------------------------------------------------------------- T862 / T867 on the Session 27 octonions (independent basis)
def t862_t867():
    D = s29.der()
    u = [Fr(0)] * 8; u[4] = Fr(1)                                                  # u = l (alpha-odd, V-type direction)
    stab = s29.centraliser(D, []) if False else None
    # stabiliser of u inside Der
    rows = []
    for i in range(8):
        rows.append([sum(Dm[i][k] * u[k] for k in range(8)) for Dm in D])
    ns = s27.nullspace(rows, len(D))
    St = [s29.comb(D, c) for c in ns]
    Lu = [[s29.omul(u, I8f(c))[r] for c in range(8)] for r in range(8)]
    P1 = [[Fr(int(r == c and r in (0, 4))) for c in range(8)] for r in range(8)]
    PW = [[Fr(int(r == c)) - P1[r][c] for c in range(8)] for r in range(8)]
    J1 = s27.matmul(Lu, P1); J2 = s27.matmul(Lu, PW)
    tr = lambda M: sum(M[i][i] for i in range(8))
    t1, t2 = tr(s27.matmul(Lu, J1)), tr(s27.matmul(Lu, J2))
    comm_all = s27.commutant_dim(St, 8)
    comm_L = s27.commutant_dim(St + [Lu], 8)
    return {"dim_stab": len(St), "commutant_End_O": comm_all, "commutant_with_Lu": comm_L, "trLJ1": int(t1), "trLJ2": int(t2),
            "unimodular_singlet_charge_for_triplet_1": int(-t2 / t1), "majorana_singlet_charge": int(-2 * t2 / t1)}


def I8f(c):
    return [Fr(int(i == c)) for i in range(8)]


# ---------------------------------------------------------------- T863: graded Dixon lifts (Session 27 Dixon table)
def g_order3(uidx):
    u = [Fr(0)] * 8
    for i in uidx:
        u[i] = Fr(1)
    n2 = sum(x * x for x in u)
    cols = []
    for c in range(8):
        e = I8f(c); dot = sum(e[i] * u[i] for i in range(1, 8))
        line = [(e[0] if i == 0 else 0) + u[i] * dot / n2 for i in range(8)]
        w = [e[i] - line[i] for i in range(8)]
        lw = s29.omul(u, w)
        cols.append([line[i] - w[i] / 2 + lw[i] / 2 for i in range(8)])
    return [[cols[c][i] for c in range(8)] for i in range(8)]


def t863_twisted_lifts(uidx, sample=300, seed=5):
    T, B, idx = s27.T, s27.BASIS, s27.idx
    g = g_order3(uidx)

    def G(x):
        b, q, o, p = B[x]; return {idx(b, q, o2, p): g[o2][o] for o2 in range(8) if g[o2][o] != 0}

    def phiU(x):
        b, q, o, p = B[x]; out = {}
        for i, c in G(idx(0, q, o, p)).items():
            for k in range(64):
                s, t = T[i][k]; bb, qq, oo, pp = B[t]; tg = idx(1, qq, oo, pp)
                d = out.setdefault(tg, {}); d[k] = d.get(k, 0) + s * c
        return out

    def eqrows(x, y):
        s, c = T[x][y]
        lhs = {k: {u: s * v for u, v in lf.items()} for k, lf in phiU(c).items()}
        rhs = {}
        if x < 64:
            A_, B_, first_lin = G(x), phiU(y), False
        else:
            A_, B_, first_lin = phiU(x), G(y), True
        for i, ci in A_.items():
            for j, cj in B_.items():
                ss, k = T[i][j]; d = rhs.setdefault(k, {})
                lf, cc = (ci, cj) if first_lin else (cj, ci)
                for u, v in lf.items():
                    d[u] = d.get(u, 0) + ss * cc * v
        out = []
        for k in set(lhs) | set(rhs):
            r = [0] * 64
            for u, v in lhs.get(k, {}).items():
                r[u] += v
            for u, v in rhs.get(k, {}).items():
                r[u] -= v
            if any(r):
                out.append(r)
        return out
    allp = [(x, y) for x in range(64) for y in range(64, 128)] + [(x, y) for x in range(64, 128) for y in range(64)]
    random.seed(seed); sub = random.sample(allp, sample)
    ns = s27.nullspace([r for p in sub for r in eqrows(*p)], 64)
    ok = all(sum(a * b for a, b in zip(r, v)) == 0 for p in allp for r in eqrows(*p) for v in ns)
    alpha = [1, 1, 1, 1, -1, -1, -1, -1]
    comm = all(g[i][j] * alpha[j] == alpha[i] * g[i][j] for i in range(8) for j in range(8))
    support = sorted({i for v in ns for i, x in enumerate(v) if x != 0})
    return {"commutes_with_alpha": comm, "dim_w": len(ns), "verified_all_pairs": ok, "support": support}


def t863_derivation_lifts(sample=700, seed=1):
    T, B, idx = s27.T, s27.BASIS, s27.idx

    def act(x):
        b, q, o, p = B[x]; out = {}
        for o2 in range(8):
            out.setdefault(idx(b, q, o2, p), {})[('M', o2, o)] = 1
        if b == 1:
            a = idx(0, q, o, p)
            for k in range(64):
                s, c = T[a][k]; b2, q2, o2, p2 = B[c]; tgt = idx(1, q2, o2, p2)
                out.setdefault(tgt, {}); out[tgt][('z', k)] = out[tgt].get(('z', k), 0) + s
        return out
    ACT = [act(x) for x in range(128)]

    def mf(fv, y, left):
        out = {}
        for i, lf in fv.items():
            s, c = (T[i][y] if left else T[y][i]); d = out.setdefault(c, {})
            for u, v in lf.items():
                d[u] = d.get(u, 0) + s * v
        return out
    unk = [('M', a, b) for a in range(8) for b in range(8)] + [('z', k) for k in range(64)]
    U = {u: i for i, u in enumerate(unk)}

    def eqs(x, y):
        s, c = T[x][y]
        rows = {}
        for part, sg in (({k: {u: s * v for u, v in lf.items()} for k, lf in ACT[c].items()}, 1), (mf(ACT[x], y, True), -1), (mf(ACT[y], x, False), -1)):
            for k, lf in part.items():
                d = rows.setdefault(k, {})
                for u, v in lf.items():
                    d[u] = d.get(u, 0) + sg * v
        return [r for r in rows.values() if any(r.values())]

    def vec(r):
        v = [0] * len(unk)
        for u, c in r.items():
            v[U[u]] += c
        return v
    random.seed(seed)
    pairs = [(x, y) for x in range(128) for y in range(128)]
    ns = s27.nullspace([vec(r) for p in random.sample(pairs, sample) for r in eqs(*p)], len(unk))
    ok = all(sum(c * v[U[u]] for u, c in r.items()) == 0 for p in pairs for r in eqs(*p) for v in ns)
    Ms = [[[v[a * 8 + b] for b in range(8)] for a in range(8)] for v in ns]
    alpha = [1, 1, 1, 1, -1, -1, -1, -1]
    comm = all(M[i][j] * alpha[j] == alpha[i] * M[i][j] for M in Ms for i in range(8) for j in range(8))
    zr = s27.rank([v[64:] for v in ns], 64) if ns else 0
    mr = s27.rank([v[:64] for v in ns], 64) if ns else 0
    return {"dim": len(ns), "M_rank": mr, "z_rank": zr, "verified_all_pairs": ok, "M_commute_alpha": comm}


# ---------------------------------------------------------------- T865: Clifford algebras from bitmask blades
def blade_mul(a, b, sig):
    """Product of basis blades a, b (bitmasks) with e_i^2 = sig[i]; returns (sign, blade)."""
    s = 1; x = a
    for i in range(len(sig)):
        if b >> i & 1:
            # move e_i past the generators of x with index > i
            higher = bin(x >> (i + 1)).count('1')
            if higher % 2:
                s = -s
            if x >> i & 1:
                s *= sig[i]; x &= ~(1 << i)
            else:
                x |= 1 << i
    return s, x


def t865_clifford():
    out = {}
    for name, sig in (("Cl(4,1) v^2=+g, g=(+,+,+,+,-)", [1, 1, 1, 1, -1]), ("Cl(1,4) v^2=-g", [-1, -1, -1, -1, 1])):
        n = len(sig); w = (1 << n) - 1
        s, x = blade_mul(w, w, sig)
        central = all(blade_mul(w, e, sig)[0] == blade_mul(e, w, sig)[0] for e in range(1 << n))
        out[name] = {"omega_squared": s, "omega_central": central}
    sig = [1, 1, 1, 1]; w4 = 15
    s4, _ = blade_mul(w4, w4, sig)
    even = [b for b in range(16) if bin(b).count('1') % 2 == 0]
    central_even = all(blade_mul(w4, e, sig)[0] == blade_mul(e, w4, sig)[0] for e in even)
    # omega e12 = +- e34 decides which half P+- e12 lies in (self-dual vs anti-self-dual for e_1234)
    sgn, bl = blade_mul(w4, 0b0011, sig)
    out["Cl0(4,0)"] = {"omega4_squared": s4, "omega4_central_in_even": central_even, "omega*e12": [sgn, bin(bl)]}
    # quaternion relations on Lambda^2_+ and Lambda^2_- as endomorphisms of V, mutual commutation, End(V) = H+ (x) H-
    out["H+H-"] = {}
    for eps in (1, -1):
        Om = twoforms(eps)
        out["H+H-"][eps] = {"squares_minus_one": all(O * O == -sp.eye(4) for O in Om),
                            "closed": all(any(Om[a] * Om[b] == s * Om[c] for c in range(3) for s in (1, -1)) for a in range(3) for b in range(3) if a != b)}
    P, M = twoforms(1), twoforms(-1)
    out["H+H-"]["commute"] = all(p * m == m * p for p in P for m in M)
    span = [sp.eye(4)] + P + M + [p * m for p in P for m in M]
    out["H+H-"]["span_End_V"] = sp.Matrix([list(x) for x in span]).rank()
    return out


# ---------------------------------------------------------------- T870: index arithmetic (Atiyah-Singer + Hitchin p1(L2+) = p1 + 2e)
def t870_index(sigma, chi):
    """Twisted Dirac indices on a closed spin 4-manifold: O_sol = R + L2+ + T: 5 sigma + 2 chi; with a global fold (chi = 0) the colour
    triplet E (W = E as real bundle, c2(E) = -p1 = -3 sigma) has index 21 sigma / 8 and the singlet C_u has -sigma/8."""
    p1 = 3 * sigma
    idx_O = Fr(5, 3) * p1 + 2 * chi
    trip = Fr(-(-p1)) - Fr(3 * p1, 24) if chi == 0 else None
    sing = Fr(-p1, 24) if chi == 0 else None
    return {"sigma": sigma, "chi": chi, "index_O": idx_O, "index_triplet": trip, "index_singlet": sing}


def run():
    out = {}
    out["t861_solutions_eps+1"] = [{str(k): str(v) for k, v in d.items()} for d in t861_composition_solutions(1, 1)]
    out["t861_solutions_eps-1"] = [{str(k): str(v) for k, v in d.items()} for d in t861_composition_solutions(-1, 1)]
    out["t861_structure"] = t861_structure(1)
    out["t861_flip_fails"] = t861_flip_fails(1)
    out["t861D"] = t861D_canonical_vs_regge()
    out["t862_t867"] = t862_t867()
    out["t863_even"] = t863_twisted_lifts([1, 2, 3])
    out["t863_odd"] = t863_twisted_lifts([4, 5, 6])
    out["t863_derivations"] = t863_derivation_lifts()
    out["t865"] = t865_clifford()
    out["t870"] = [t870_index(s, c) for s, c in ((0, 0), (-16, 24), (-16, 0), (0, 2), (32, 0))]
    return out


if __name__ == "__main__":
    print(json.dumps(run(), indent=1, default=str))
