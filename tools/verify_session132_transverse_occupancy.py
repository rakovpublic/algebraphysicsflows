#!/usr/bin/env python3
"""Exact counterexample: all coordinate marginals do not determine the tensor."""
import argparse
import json
from fractions import Fraction as Q
from itertools import product
from pathlib import Path


def verify():
    # Tensor product Simpson rule on [0,1]^2, exact for these integrands.
    nodes = tuple(zip((Q(0), Q(1, 2), Q(1)), (Q(1, 6), Q(2, 3), Q(1, 6))))
    rows = []
    for amplitude in map(Q, ('-3/4', '-1/2', '-1/4', '0', '1/4', '1/2', '3/4')):
        def rho(x, y):
            return 1 + amplitude * (2*x-1) * (2*y-1)
        assert 1 - abs(amplitude) > 0
        for t, _ in nodes:
            assert sum(w * rho(t, x) for x, w in nodes) == 1
            assert sum(w * rho(x, t) for x, w in nodes) == 1
        # Exact linear marginal at each axis; two distinct samples suffice.
        def integrate(f):
            return sum(w*v*rho(x,y)*f(x,y) for (x,w),(y,v) in product(nodes,repeat=2))
        a = integrate(lambda x,y: (x-Q(1,2))**2)
        b = integrate(lambda x,y: (x-Q(1,2))*(y-Q(1,2)))
        d = integrate(lambda x,y: (y-Q(1,2))**2)
        assert a == d == Q(1,12) and b == amplitude/36
        # The two fixed diagonal directions have variances a+b and a-b.
        plus = integrate(lambda x,y: (x+y-1)**2/2)
        minus = integrate(lambda x,y: (x-y)**2/2)
        assert (plus,minus) == (a+b,a-b)
        assert (plus > minus) - (plus < minus) == (amplitude > 0) - (amplitude < 0)
        rows.append(dict(amplitude=str(amplitude), mixed_moment=str(b), minimum='tie' if not amplitude else ('anti-diagonal' if amplitude>0 else 'diagonal')))
    return dict(arithmetic='exact Fraction Simpson quadrature; degree at most three per variable', cases=rows,
                scope='declared globally pooled centered tensor only; not a native occupancy selector')


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('output', type=Path)
    args = parser.parse_args()
    text=json.dumps(verify(),indent=2)+'\n'
    args.output.write_text(text,encoding='utf-8')
    print(text,end='')
