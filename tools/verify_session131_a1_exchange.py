#!/usr/bin/env python3
"""Replay supplied actual A1 ray exchanges over Gaussian rationals, with Lie covariance."""
import argparse
import hashlib
import itertools
import json
from fractions import Fraction as Q
from pathlib import Path
from verify_session128 import Z, O, add, mul, neg, mt
from verify_session129_equipped_dual import bar, eye, matrix, mm


def qz(x):
    return tuple(map(Q, x))


def scale(a, z):
    return tuple(tuple(mul(x, z) for x in row) for row in a)


def linear_combination(coefficients, matrices):
    n = len(matrices[0]); out = [[Z] * n for _ in range(n)]
    for z, a in zip(coefficients, matrices, strict=True):
        if z == Z:
            continue
        for i, row in enumerate(a):
            for j, x in enumerate(row):
                if x != Z:
                    out[i][j] = add(out[i][j], mul(z, x))
    return tuple(map(tuple, out))


def check_exchange(record, x, y, q, pairs, basis):
    v, s = matrix(record['vector']), matrix(record['spin'])
    n = (Q(record['norm_squared']), Q(0))
    assert n[0] > 0
    assert mm(v, v) == eye(10) and mm(mt(v), mm(q, v)) == q
    assert mm(mt(bar(s)), s) == scale(eye(16), n)
    square = mm(s, s)
    sign = 1 if square == scale(eye(16), n) else -1
    assert square == scale(eye(16), mul(n, (Q(sign), Q(0))))
    assert sign == record['normalized_square']
    f, b = qz(record['forward']), qz(record['backward'])
    assert f != Z and b != Z and mm(s, x) == scale(y, f) and mm(s, y) == scale(x, b)
    assert mul(f, b) == square[0][0]
    # Compare S C_ij and C_{Ve_i,Ve_j} S directly; no use of Java's scalar square in this check.
    for (i, j), c in zip(pairs, basis, strict=True):
        coefficients = [add(mul(v[a][i], v[b][j]), neg(mul(v[b][i], v[a][j]))) for a, b in pairs]
        assert mm(s, c) == mm(linear_combination(coefficients, basis), s)
    return v, sign


def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('data', type=Path)
    args = p.parse_args()
    raw = args.data.read_bytes()
    d = json.loads(raw); q = matrix(d['Q']); basis = tuple(map(matrix, d['bivectors_i_lt_j']))
    pairs = list(itertools.combinations(range(10), 2)); results = []
    assert len(basis) == len(pairs) == 45
    for row in d['edges']:
        x = tuple((qz(z),) for z in row['source']); y = tuple((qz(z),) for z in row['target'])
        assert mm(mt(bar(x)), y) == ((Z,),)
        old, s0 = check_exchange(row['old'], x, y, q, pairs, basis)
        new, s1 = check_exchange(row['changed'], x, y, q, pairs, basis)
        assert old != new and (s0, s1) == (-1, 1)
        results.append({'address': row['address'], 'old_square': s0, 'changed_square': s1,
                        'distinct_vector_maps': True, 'bivector_covariance_squares': 2*len(pairs)})
    assert len({tuple(x['address']) for x in results}) == len(results) == 4
    assert len({tuple(x['address'][:3]) for x in results}) == 2
    print(json.dumps({'input': args.data.name, 'sha256': hashlib.sha256(raw).hexdigest(), 'results': results,
                      'total_covariance_squares': sum(x['bivector_covariance_squares'] for x in results),
                      'scope': 'Actual exported S89 supplied comparisons; not native edge or orientation selection.'}, indent=2))


if __name__ == '__main__':
    main()
