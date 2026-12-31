#!/usr/bin/env python3
"""Exact independent weighted-window check using dual-number antiderivatives."""
import argparse
import json
from fractions import Fraction as F
from pathlib import Path
from random import Random


def add(a, b):
    return a[0] + b[0], a[1] + b[1]


def mult(a, b):
    return a[0] * b[0], a[0] * b[1] + a[1] * b[0]


def eval_dual(poly, x):
    result = (F(0), F(0))
    for item in reversed(poly):
        result = add(mult(result, x), item)
    return result


def product(a, b):
    result = [(F(0), F(0))] * (len(a) + len(b) - 1)
    for i, x in enumerate(a):
        for j, y in enumerate(b):
            result[i + j] = add(result[i + j], mult(x, y))
    return result


def moment_dual(rho, weight, left, right, k):
    integrand = [(F(0), F(0))] * k + product(rho, weight)
    primitive = [(F(0), F(0))] + [(x / i, dx / i) for i, (x, dx) in enumerate(integrand, 1)]
    a, da = eval_dual(primitive, left)
    b, db = eval_dual(primitive, right)
    return b - a, db - da


def change_clock(poly, rate):
    return [(x, rate * dx) for x, dx in poly]


def verify():
    rng = Random(15857)
    cases = moments = adverse = centered = 0
    for _ in range(96):
        # Coefficient values are positive on the sampled nonnegative interval.
        rho = [(F(rng.randint(1, 5)), F(rng.randint(-3, 3), 2)) for _ in range(3)]
        w = [(F(rng.randint(1, 4)), F(rng.randint(1, 3), 2)) for _ in range(3)]
        left = (F(rng.randint(0, 3), 4), F(rng.randint(-3, 3), 3))
        right = (left[0] + F(rng.randint(1, 5), 3), F(rng.randint(-3, 3), 3))
        rate = F(rng.choice([1, 2, 3, 4, 5]), 6)
        l_scaled = left[0], rate * left[1]
        r_scaled = right[0], rate * right[1]
        base = [moment_dual(rho, w, left, right, k) for k in range(3)]
        full = [moment_dual(change_clock(rho, rate), change_clock(w, rate), l_scaled, r_scaled, k) for k in range(3)]
        broken = [moment_dual(change_clock(rho, rate), w, l_scaled, r_scaled, k) for k in range(3)]
        rho_static = [(x, F(0)) for x, _ in rho]
        for k in range(3):
            mass, slope = base[k]
            assert full[k] == (mass, rate * slope)
            missing = moment_dual(rho_static, w, (left[0], F(0)), (right[0], F(0)), k)[1]
            assert broken[k][1] - full[k][1] == (1 - rate) * missing != 0
            moments += 1
            adverse += 1
        # Quotient law via multiplication of dual numbers, not finite differences.
        def normalize(data):
            m, dm = data[0]
            inv = 1 / m, -dm / (m * m)
            mean, second = mult(data[1], inv), mult(data[2], inv)
            square = mult(mean, mean)
            return mean, (second[0] - square[0], second[1] - square[1])
        assert normalize(full) == tuple((x, rate * dx) for x, dx in normalize(base))
        centered += 1
        cases += 1
    return dict(cases=cases, moment_squares=moments, unscaled_measure_controls=adverse,
                centered_squares=centered, arithmetic="exact Fraction dual numbers",
                scope="declared snapshot and measure/clock covariance only")


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("output", type=Path)
    args = parser.parse_args()
    text = json.dumps(verify(), indent=2) + "\n"
    args.output.write_text(text, encoding="utf-8")
    print(text, end="")


if __name__ == "__main__":
    main()
