#!/usr/bin/env python3
"""Exact independent check of projector sign loss and quotient orientations."""
from fractions import Fraction as Q
from hashlib import sha256
from itertools import permutations
import json
from math import prod
from pathlib import Path


def det(columns):
    n = len(columns)
    return sum((-1)**sum(p[i] > p[j] for i in range(n) for j in range(i+1,n)) *
               prod(columns[i][p[i]] for i in range(n)) for p in permutations(range(n)))


def scale(v, c):
    return tuple(c*x for x in v)


def add(a, b):
    return tuple(x+y for x,y in zip(a,b))


def projected_metric(diag, n):
    cov = tuple(a*b for a,b in zip(diag,n))
    norm = sum(a*b for a,b in zip(cov,n))
    return tuple(tuple((diag[i] if i==j else 0)-Q(cov[i]*cov[j],norm)
                       for j in range(len(n))) for i in range(len(n)))


def orientation(h, normal, lifts, ambient=1):
    if ambient not in (-1,1) or any(sum(a*b for a,b in zip(row,normal)) for row in h):
        raise ValueError('not a signed kernel input')
    d = det((normal,)+tuple(lifts))
    if not d:
        raise ValueError('quotient lifts fail to span')
    return ambient * (1 if d>0 else -1)


def main():
    rows = []
    for g, n in [((1,7),(2,1)), ((2,3,5),(2,-1,3)), ((2,3,5,7),(1,2,0,-3))]:
        size = len(n)
        lifts = tuple(tuple(int(r==j) for r in range(size)) for j in range(1,size))
        h = projected_metric(g,n)
        sign = orientation(h,n,lifts)
        for c in (Q(2,3),Q(-1),Q(-7,11)):
            m = scale(n,c)
            assert h == projected_metric(g,m)
            assert orientation(h,m,lifts) == sign*(1 if c>0 else -1)
        altered = tuple(add(v, scale(n,Q(i+2,3))) for i,v in enumerate(lifts))
        assert orientation(h,n,altered) == sign
        assert orientation(h,n,lifts,-1) == -sign
        # Reflection of a single quotient representative's orientation and bad inputs.
        assert orientation(h,n,(scale(lifts[0],-1),)+lifts[1:]) == -sign
        controls = [(lifts[0],lifts,1),(scale(n,0),lifts,1),(n,(n,)+lifts[1:],1),(n,lifts,0)]
        for bad,frame,s in controls:
            try:
                orientation(h,bad,frame,s)
            except ValueError:
                pass
            else:
                raise AssertionError('malformed sign input accepted')
        rows.append(dict(metric_diagonal=g, normal=n, sign=sign, controls=len(controls)))
    inputs=['docs/audit/evidence/session99/preregistration/SOURCE_QUOTES_S99.json',
            'groupimp/src/main/java/mathematics/topology/S100Results.java',
            'groupimp/src/test/java/mathematics/jordan/Session100CriticalDerivationTest.java']
    print(json.dumps(dict(scope='declared rank-one quotient orientation only',cases=rows,
                          corruption_controls=sum(r['controls'] for r in rows),
                          inputs_sha256={p:sha256(Path(p).read_bytes()).hexdigest() for p in inputs},
                          checker_sha256=sha256(Path(__file__).read_bytes()).hexdigest()),indent=2,sort_keys=True))


if __name__ == '__main__':
    main()
