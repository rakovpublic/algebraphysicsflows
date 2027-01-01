#!/usr/bin/env python3
"""Exact proof controls for two declared continuations of one box fixture.

The source state lacks the flow/clock; neither comparator is a native law.
"""
from fractions import Fraction as Q
from itertools import product


def area(lengths):
    return 2 * sum(product_excluding(lengths, i) for i in range(len(lengths)))


def product_excluding(lengths, index):
    value = Q(1)
    for j, length in enumerate(lengths):
        if j != index:
            value *= length
    return value


def verify(lengths, axis, content=None):
    start = area(lengths)
    boundary = list(lengths)
    boundary[axis] = Q(0)
    end = area(boundary)
    assert start > end > 0
    if content is None:
        content = (start + end) / 2
    assert end < content < start and 0 < content / start < 1
    rate = (start - end) / lengths[axis]
    hit = (start - content) / rate
    assert 0 < hit < lengths[axis]
    # L(t)=L0 on the stationary continuation: chi never reaches 1.
    assert content / start != 1
    # L_axis(t)=L_axis(0)-t: first hit is unique since area is affine.
    at_hit = list(lengths)
    at_hit[axis] -= hit
    assert area(at_hit) == content
    for t in (Q(0), hit/2, hit):
        trial = list(lengths)
        trial[axis] -= t
        assert area(trial) == start - rate*t
        assert (content / area(trial) < 1) == (t < hit)
    return hit


if __name__ == '__main__':
    cases = 0
    for n in range(2, 6):
        for lengths in product((Q(1), Q(2), Q(3)), repeat=n):
            for axis in range(n):
                verify(lengths, axis)
                cases += 1
    assert verify((Q(1), Q(1), Q(2)), 0, Q(5)) == Q(5, 6)
    print('PASS:', cases, 'exact local box comparisons; canonical first-hit 5/6; native law not supplied')
