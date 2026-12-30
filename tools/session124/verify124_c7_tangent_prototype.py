#!/usr/bin/env python3
"""Independent prototype for the constraint-tangent square, not a native reset solver."""
import argparse
import hashlib
import json
from pathlib import Path

from independent124_c1 import left, pull
from independent124_c2 import ROOT, M, Z, mm, check, COUNTS, obj, rank, ker, enumerate_arrows, arithmetic


def matrix(rows):
    return M(len(rows), len(rows[0]), [[Z(x) for x in row] for row in rows])


def square(a, b, t, j, r):
    # These are supplied affine defining functions, with zero constants in centered coordinates.
    check(mm(b, j) == mm(t, a), 'explicit reset transport of declared affine generators')
    km, kp = ker(a), ker(b)
    image = mm(j, km)
    jt = mm(left(kp), image)
    check(mm(kp, jt) == image, 'actual image expressed in post-tangent coordinates')
    deleted = a.sub(0, a.r, 2, 1)
    check(kp.c - rank(jt) == rank(a) - rank(b) - rank(deleted), 'one-axis tangent image codimension')
    check(km.c - rank(jt) == 1 - rank(deleted), 'one-axis tangent kernel dimension')

    fine_size, coarse_size = km.c * r.c, kp.c * r.r
    eq = M(km.c * r.r, fine_size + coarse_size)
    for h in range(km.c):
        for i in range(r.r):
            row = eq.d[h * r.r + i]
            for k in range(r.c):
                row[h * r.c + k] = r.d[i][k]
            for c in range(kp.c):
                row[fine_size + c * r.r + i] = -jt.d[c][h]
    solutions = ker(eq)
    post = solutions.sub(fine_size, coarse_size, 0, solutions.c)
    allowed = rank(post)
    obstruction = ker(r.T()).T()
    for x in range(post.c):
        c = M(r.r, kp.c, [[post.d[k * r.r + i][x] for k in range(kp.c)] for i in range(r.r)])
        check(mm(obstruction, mm(c, jt)).iszero(), 'all projected solutions satisfy the restricted quotient equation')
    free = solutions.c - allowed
    codim = coarse_size - allowed
    check(free == km.c * (r.c - rank(r)), 'vertical solution dimension')
    check(codim == rank(jt) * obstruction.r, 'obstruction sees only reachable coarse tangents')
    return {'pre_tangent': km.c, 'post_tangent': kp.c, 'reachable': rank(jt),
            'relative_freedom': free, 'coarse_obstruction_codim': codim}


def main():
    p = argparse.ArgumentParser()
    p.add_argument('--receipt', required=True)
    args = p.parse_args()
    arithmetic.enable_exact_zero_reuse()
    raw = ROOT / 'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json'
    sources = {o['source']['complex']: obj(o['source']) for o in json.loads(raw.read_bytes())['configurations']
               if o['source']['complex'] in {3, 5, 8}}
    maps = enumerate_arrows(sources)
    j = matrix([[1, 0, 0], [0, 1, 0]])
    # Only the zero row case matches the current queue fixture's constraint matrices.
    # All nonzero rows below are declared synthetic tests, not native source constraints.
    cases = [
        ('recorded_zero_rows', [[0, 0, 0]], [[0, 0]], [[1]], 2),
        ('synthetic_retained_fixed', [[0, 1, 0]], [[0, 0]], [[0]], 1),
        ('synthetic_deleted_fixed', [[0, 0, 1]], [[0, 0]], [[0]], 2),
        ('synthetic_mixed', [[0, 1, 1]], [[0, 0]], [[0]], 2),
        ('synthetic_zero_tangent_image', [[1, 0, 0], [0, 1, 0]], [[1, 0]], [[1, 0]], 0),
        ('synthetic_nontrivial_post', [[1, 1, 0], [0, 1, 1]], [[1, 1]], [[1, 0]], 1),
    ]
    results = []
    for target in (5, 8):
        labels, = maps[3, target]
        for mode in ('affine', 'proj'):
            fine, coarse = sources[3][mode], sources[target][mode]
            transported = pull(coarse, labels, 16)
            r = mm(left(fine), transported)
            check(mm(fine, r) == transported, 'exact label chart restriction')
            for name, a, b, coeff, reach in cases:
                result = square(matrix(a), matrix(b), matrix(coeff), j, r)
                check(result['reachable'] == reach, 'declared constraint case distinguishes retained image ranks')
                check(result['coarse_obstruction_codim'] == (reach if mode == 'affine' else 0),
                      'affine obstruction drops with tangent reach; projected obstruction is zero')
                results.append({'branch': [3, target], 'domain': mode, 'constraints': name, **result})
    receipt = {'status': 'PASS', 'scope': 'conditional exact prototype; no native constraint producer or Java registration',
               'cases': results, 'counts': dict(COUNTS), 'raw_sha256': hashlib.sha256(raw.read_bytes()).hexdigest(),
               'verifier_sha256': hashlib.sha256(Path(__file__).read_bytes()).hexdigest()}
    Path(args.receipt).write_text(json.dumps(receipt, sort_keys=True, indent=2) + '\n')


if __name__ == '__main__':
    main()
