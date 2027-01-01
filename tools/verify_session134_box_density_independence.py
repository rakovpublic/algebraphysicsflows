#!/usr/bin/env python3
"""Exact equal-content, opposite-occupancy density completions on one box."""
from fractions import Fraction as Q
from itertools import product


def verify(lengths, eps):
    assert lengths[0] == lengths[1] > 0
    assert all(x > lengths[0] for x in lengths[2:])
    assert 0 < eps < Q(1,2)
    # y=x/L-1/2 uniform on [-1/2,1/2]: E y²=1/12, E y⁴=1/80.
    ey2, ey4 = Q(1,12), Q(1,80)
    ef = 12*ey2 - 1
    ey2f = 12*ey4 - ey2
    assert ef == 0 and ey2f == Q(1,15)
    # f=12y²-1 ranges from -1 to 2, so both 1+/-eps*f >0.
    assert 1-eps > 0 and 1-2*eps > 0
    variances_plus = [x*x*ey2 for x in lengths]
    variances_minus = variances_plus[:]
    variances_plus[0] += lengths[0]**2*eps*ey2f
    variances_minus[0] -= lengths[0]**2*eps*ey2f
    assert variances_plus.index(min(variances_plus)) == 1
    assert variances_minus.index(min(variances_minus)) == 0
    # E(1+/-eps*f)=1, so same total content and same scalar chi=c/A.
    assert 1+eps*ef == 1-eps*ef == 1
    return variances_plus[0], variances_minus[0]


if __name__ == '__main__':
    cases = 0
    for n in range(2,6):
        for small in (Q(1),Q(2),Q(3)):
            for bigger in product((small+1,small+2),repeat=n-2):
                for eps in (Q(1,10),Q(1,4),Q(1,3)):
                    verify((small,small)+bigger,eps)
                    cases += 1
    assert verify((Q(1),Q(1),Q(2)),Q(1,4)) == (Q(1,10),Q(1,15))
    print('PASS:',cases,'exact positive-density same-source comparisons; canonical variances 1/10 vs 1/15')
