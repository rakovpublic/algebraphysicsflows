#!/usr/bin/env python3
"""Independently check the supplied S131 relative-pair export over Q(i)."""
from hashlib import sha256
from itertools import permutations
import json
from pathlib import Path
import sys
from verify_session129_equipped_dual import eye, matrix, mm
from verify_session128 import Z, O, add, mt, mul, neg


def det(a):
    total = Z
    for p in permutations(range(len(a))):
        sign = sum(i > j for k, i in enumerate(p) for j in p[k+1:]) % 2
        v = neg(O) if sign else O
        for k, j in enumerate(p):
            v = mul(v, a[k][j])
        total = add(total, v)
    return total


def verify(raw):
    data = json.loads(raw)
    keys = ('ab', 'bc', 'ac')
    for key in ('spin', 'creator', 'adapted', 'determinant'):
        ab, bc, ac = (matrix(data[x][key]) for x in keys)
        assert mm(bc, ab) == ac, key
    for branch in keys:
        d = data[branch]
        assert matrix(d['determinant'])[0][0] == det(matrix(d['creator']))
        assert len(d['sectors']) == len(d['duals'])
        for s, c in zip(d['sectors'], d['duals']):
            assert mm(mt(matrix(s)), matrix(c)) == eye(len(s))
    for key in ('sectors', 'duals'):
        for ab, bc, ac in zip(*(data[x][key] for x in keys), strict=True):
            assert mm(matrix(bc), matrix(ab)) == matrix(ac), key
    d = data['ac']
    spin = matrix(d['spin'])
    assert spin == tuple(tuple(neg(x) for x in row) for row in eye(len(spin)))
    for key in ('creator', 'adapted', 'determinant'):
        assert matrix(d[key]) == eye(len(d[key])), key
    return {'sha256': sha256(raw).hexdigest(), 'branches': list(keys),
            'sectors_checked_per_branch': len(d['sectors']), 'ambient_central_sign': -1,
            'adapted_spin_and_determinant_identity': True, 'exact_relative_composition_and_evaluation': 'PASS'}


if __name__ == '__main__':
    print(json.dumps(verify(Path(sys.argv[1]).read_bytes()), indent=2))
