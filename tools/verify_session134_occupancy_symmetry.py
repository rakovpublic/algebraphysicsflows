#!/usr/bin/env python3
"""Exact finite symmetry obstruction for a declared uniform occupancy tensor."""
from fractions import Fraction as Q
from itertools import permutations


def occupancy(lengths):
    volume = Q(1)
    for x in lengths:
        volume *= x
    norm = sum(x*x for x in lengths)
    return tuple(volume*x*x/norm for x in lengths)


def verify(lengths):
    values = occupancy(lengths)
    tied = tuple(i for i, v in enumerate(values) if v == min(values))
    assert len(tied) >= 2
    # Permutations on the entire tied orbit fix all extents and the entire
    # diagonal tensor but move each proposed selected axis somewhere else.
    for perm in permutations(tied):
        reordered = list(lengths)
        for j, i in enumerate(tied):
            reordered[i] = lengths[perm[j]]
        assert tuple(reordered) == lengths
        assert occupancy(reordered) == values
    for selected in tied:
        assert any(perm[tied.index(selected)] != selected for perm in permutations(tied))
    return tied


if __name__ == '__main__':
    for q in (2, 3, 4, 5):
        assert len(verify((Q(1),)*q + (Q(2),))) == q
    print('PASS: no uniform-tensor-only equivariant choice on S_q minimizer orbits q=2..5')
