#!/usr/bin/env python3
"""Verify the box marginal and a low-moment ambiguity by exact quadrature."""
import argparse
import json
from fractions import Fraction as Q
from pathlib import Path


def integrate_polynomial(f, a, b):
    # Closed five-point Newton–Cotes quadrature, exact through degree five.
    return (b - a) * sum(w * f(a + (b - a) * Q(i, 4))
                         for i, w in enumerate((7, 32, 12, 32, 7))) / 90


def check():
    cases = moments = cell_witnesses = pooling = 0
    for left in map(Q, (-3, 0, 2)):
        for length in (Q(1, 3), Q(1), Q(5, 2)):
            for density in (Q(1, 2), Q(3), Q(7, 5)):
                for epsilon in (Q(-2, 5), Q(1, 3), Q(3, 4)):
                    right = left + length
                    mid = (left + right) / 2
                    def profile(x):
                        y = (2 * x - left - right) / length
                        return density * (1 + epsilon * (5*y**3 - 3*y) / 2)
                    for k in range(3):
                        assert integrate_polynomial(lambda x: x**k * profile(x), left, right) == integrate_polynomial(lambda x: x**k * density, left, right)
                        moments += 1
                    for a, b, sign in ((left, mid, 1), (mid, right, -1)):
                        shift = integrate_polynomial(profile, a, b) - density * (b - a)
                        assert shift == sign * density * length * epsilon / 16 != 0
                        cell_witnesses += 1
                    for n in (1, 2, 3, 5):
                        total = Q(0)
                        for j in range(n):
                            a = left + length * Q(j, n)
                            b = left + length * Q(j + 1, n)
                            center = (a + b) / 2
                            total += integrate_polynomial(lambda x: density * (x - center)**2, a, b) + density * (b - a) * (center - mid)**2
                        assert total == integrate_polynomial(lambda x: density * (x - mid)**2, left, right)
                        pooling += 1
                    cases += 1
    return dict(snapshots=cases, raw_moment_equalities=moments, unequal_half_cell_masses=cell_witnesses,
                uniform_pooling_checks=pooling, arithmetic="Fraction; exact five-point Newton–Cotes quadrature",
                scope="declared static marginal; no source ancestry or rate")


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('output', type=Path)
    args = parser.parse_args()
    text = json.dumps(check(), indent=2) + '\n'
    args.output.write_text(text, encoding='utf-8')
    print(text, end='')
