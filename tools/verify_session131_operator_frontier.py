#!/usr/bin/env python3
"""Exact checks on historical S122 exports and a declared even-only comparison built from them."""
from collections import Counter
from fractions import Fraction as Q
from hashlib import sha256
from pathlib import Path
import json
from verify_session128 import Z, O, add, div, mul, neg, mt
from verify_session129_equipped_dual import bar, eye, inverse, mm


def matrix(sparse):
    a = [[Z] * sparse['columns'] for _ in range(sparse['rows'])]
    seen = set()
    for i, j, re, im in sparse['entries']:
        assert 0 <= i < len(a) and 0 <= j < len(a[i]) and (i, j) not in seen
        seen.add((i, j)); a[i][j] = (Q(re), Q(im))
    return tuple(map(tuple, a))


def plus(a, b):
    return tuple(tuple(add(x, y) for x, y in zip(u, v, strict=True)) for u, v in zip(a, b, strict=True))


def scale(a, x):
    return tuple(tuple(mul(x, y) for y in u) for u in a)


def minus(a, b):
    return plus(a, scale(b, neg(O)))


def adj(a):
    return mt(bar(a))


def trace(a):
    t = Z
    for i in range(len(a)):
        t = add(t, a[i][i])
    return t


def iszero(a):
    return all(x == Z for u in a for x in u)


def blockdiag(xs):
    n = sum(map(len, xs))
    a = [[Z] * n for _ in range(n)]
    i = 0
    for x in xs:
        for j, row in enumerate(x):
            a[i+j][i:i+len(x)] = row
        i += len(x)
    return tuple(map(tuple, a))


def rref(a):
    rows = list(map(list, a))
    n = len(rows[0]); pivots = []
    for j in range(n):
        k = len(pivots)
        p = next((i for i in range(k, len(rows)) if rows[i][j] != Z), None)
        if p is None:
            continue
        rows[k], rows[p] = rows[p], rows[k]
        rows[k] = [div(x, rows[k][j]) for x in rows[k]]
        for i, row in enumerate(rows):
            if i != k and row[j] != Z:
                rows[i] = [add(x, neg(mul(row[j], y))) for x, y in zip(row, rows[k])]
        pivots.append(j)
    return tuple(map(tuple, rows)), pivots


def kernel(a):
    rows, pivots = rref(a); n = len(a[0]); bs = []
    for j in range(n):
        if j in pivots:
            continue
        x = [Z] * n; x[j] = O
        for i, k in enumerate(pivots):
            x[k] = neg(rows[i][j])
        bs.append(tuple(x))
    return bs


def projector(t, g):
    bs = kernel(t); n = len(t)
    if not bs:
        return tuple((Z,) * n for _ in range(n)), 0
    b = mt(tuple(bs)); bg = mm(adj(b), g)
    return mm(b, mm(inverse(mm(bg, b)), bg)), len(bs)


def positive(a):
    assert a == adj(a)
    m = list(map(list, a))
    for k in range(len(a)):
        s = m[k][k]
        assert s[1] == 0 and s[0] > 0
        for i in range(k+1, len(a)):
            f = div(m[i][k], s)
            for j in range(k+1, len(a)):
                m[i][j] = add(m[i][j], neg(mul(f, m[k][j])))


def read(path):
    raw = Path(path).read_bytes()
    return json.loads(raw), sha256(raw).hexdigest()


def wilson_visibility(row):
    g, k, l, d = (matrix(row[x]) for x in ('G', 'Q', 'L', 'D_W'))
    j = blockdiag([matrix(x) for x in row['local_M']]); ji = inverse(j); gi = inverse(g)
    even = scale(l, (Q(row['r']), Q(0)))
    assert plus(k, even) == d
    left = mm(adj(j), g); s = (Q(row['real_square']), Q(0))

    def tau(x):
        return scale(mm(j, mm(bar(mm(gi, mm(adj(x), g))), ji)), s)

    for x in (d, k, even):
        assert tau(tau(x)) == x
        assert mm(left, tau(x)) == mt(mm(left, x))
    return {'label': row['label'], 'even_nonzero_and_invisible': not iszero(even) and tau(even) == even,
            'odd_nonzero_and_fully_visible': not iszero(k) and tau(k) == scale(k, neg(O))}


def overlap_cut(row):
    g, gamma, gammahat, d = (matrix(row[x]) for x in ('G', 'gamma', 'modified_gamma', 'D'))
    a = Q(row['spacing']); idn = eye(len(d))
    t = minus(idn, scale(d, (a/2, Q(0))))
    p, dim = projector(t, g)
    r = minus(inverse(plus(t, p)), p)
    assert mm(t, gammahat) == mm(gamma, t)
    assert mm(t, r) == mm(r, t) == minus(idn, p)
    assert mm(r, gamma) == mm(gammahat, r)
    assert iszero(mm(plus(gamma, gammahat), p))
    assert trace(minus(gammahat, gamma)) == mul((Q(-2), Q(0)), trace(mm(gamma, p)))
    return {'label': row['label'], 'cutoff_rank': dim}


def positive_comparison(row):
    # Declared mathematical comparator: reuse actual G, Gamma, L; set kinetic to zero.
    g, gamma, w = (matrix(row[x]) for x in ('G', 'gamma', 'L'))
    idn = eye(len(w)); p, dim = projector(w, g)
    inv = minus(inverse(plus(w, p)), p)
    upper = 1/trace(inv)[0]; mass = upper/2
    h = mm(gamma, minus(w, scale(idn, (mass,Q(0)))))
    eps = mm(gamma, minus(idn, scale(p,(Q(2),Q(0)))))
    assert mm(eps,eps) == idn and mm(eps,h) == mm(h,eps)
    positive(mm(g,mm(h,eps)))
    d = plus(idn,mm(gamma,eps))
    assert len(kernel(d)) == dim < len(w)
    return {'source': row['label'], 'declared_zero_kinetic': True, 'mass': str(mass),
            'zero_W_kernel': len(w), 'positive_W_kernel': dim}


def main():
    conn_path = 'docs/audit/session122/continuation1/evidence/S122_CONNECTIONS.json'
    over_path = 'docs/audit/session122/evidence/S122_OVERLAPS.json'
    conn, hc = read(conn_path); over, ho = read(over_path)
    vis = [wilson_visibility(row) for row in conn['connections']]
    cuts = [overlap_cut(row) for row in over['overlaps'] + conn['overlaps']]
    comp = positive_comparison(next(row for row in conn['connections'] if row['label']=='flat_noncommuting'))
    print(json.dumps({'sources': {conn_path:hc,over_path:ho},'wilson_transpose':vis,'overlap_cutoff':cuts,
                      'cutoff_ranks':dict(Counter(x['cutoff_rank'] for x in cuts)), 'comparison':comp},indent=2))


if __name__ == '__main__':
    main()
