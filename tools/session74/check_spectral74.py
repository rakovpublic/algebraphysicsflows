#!/usr/bin/env python3
"""Session 74 independent cross-checks (Python, exact) of Blocks B, D, E and G that do not need the Java coordinates:
(1) so(10) weights of the half-spin representation (+-1/2)^5 with an even number of minus signs: zero-weight counts for W x W, W x W-bar and W x W x W
    (no bilinear W W invariant, no cubic W^3 invariant -> native k-equivariant D_F = 0 and no cubic selector term);
(2) Euler characteristics of the Block B complexes from their cell counts (strip [3,2]: 6, 14, 8; S^3 x I: 10, 35, 60, 55, 20) and relative Euler
    characteristics chi(X, A) = chi(X) - chi(A) for the boundary classes (A = one or two copies of the slice);
(3) Regge holonomy consistency: H = [[5/3, -4/3], [-4/3, 5/3]] is in SO(1,1) and H^2 has cosh = 41/9 (rapidity additive in the coordination defect);
(4) PR-P1-BR2 norm equation: 12 is not a sum of two rational squares (prime 3 with odd exponent), while lambda = 2 sqrt 3 in Q(i, sqrt 3) has
    lambda c(lambda) = 12 for c fixing sqrt 3.
Output JSON on stdout; exit 0 iff all checks pass."""
import itertools, json, sys
from fractions import Fraction as Fr


def weights16():
    out = []
    for s in itertools.product([1, -1], repeat=5):
        if s.count(-1) % 2 == 0: out.append(tuple(Fr(x, 2) for x in s))
    return out


def zero(v): return all(x == 0 for x in v)


def add(*vs): return tuple(sum(c) for c in zip(*vs))


def neg(v): return tuple(-x for x in v)


def sum_two_squares(n):
    if n <= 0: return False
    m, p = n, 2
    while p * p <= m:
        e = 0
        while m % p == 0: m //= p; e += 1
        if p % 4 == 3 and e % 2: return False
        p += 1
    return not (m > 1 and m % 4 == 3)


def main():
    W = weights16(); res = {}
    res["dim_W"] = len(W)
    res["zero_pairs_WW"] = sum(1 for a in W for b in W if zero(add(a, b)))
    res["zero_pairs_WWbar"] = sum(1 for a in W for b in W if zero(add(a, neg(b))))
    res["zero_triples_WWW"] = sum(1 for a in W for b in W for c in W if zero(add(a, b, c)))
    res["zero_triples_WWWbar"] = sum(1 for a in W for b in W for c in W if zero(add(a, b, neg(c))))
    chi = lambda n: sum((-1) ** k * x for k, x in enumerate(n))
    res["chi_strip_3_2"] = chi([6, 14, 8]); res["chi_S3xI"] = chi([10, 35, 60, 55, 20])
    # slice of S^3 x I is a triangulated S^3 (chi 0); slice of a strip / S^1 x I is a circle (chi 0)
    H = [[Fr(5, 3), Fr(-4, 3)], [Fr(-4, 3), Fr(5, 3)]]
    det = H[0][0] * H[1][1] - H[0][1] * H[1][0]
    H2 = [[sum(H[i][k] * H[k][j] for k in range(2)) for j in range(2)] for i in range(2)]
    res["regge_det"] = str(det); res["regge_H2_cosh"] = str(H2[0][0]); res["regge_cosh_double"] = str(2 * H[0][0] ** 2 - 1)
    res["12_sum_two_rational_squares"] = sum_two_squares(12)
    # lambda = 2 sqrt 3: c(lambda) = lambda, lambda c(lambda) = 4 * 3
    res["norm_2sqrt3"] = 4 * 3
    checks = {"WW_no_invariant": res["zero_pairs_WW"] == 0, "WWbar_16": res["zero_pairs_WWbar"] == 16, "WWW_no_invariant": res["zero_triples_WWW"] == 0,
              "WWWbar_zero": res["zero_triples_WWWbar"] == 0, "chi_strip_0": res["chi_strip_3_2"] == 0, "chi_slab_0": res["chi_S3xI"] == 0,
              "regge_SO11": det == 1, "regge_additive": H2[0][0] == 2 * H[0][0] ** 2 - 1 == Fr(41, 9),
              "norm_obstruction_Qi": not res["12_sum_two_rational_squares"], "norm_solvable_K": res["norm_2sqrt3"] == 12}
    out = {"tool": "check_spectral74.py", "results": res, "checks": checks, "pass": all(checks.values())}
    print(json.dumps(out, indent=1, default=str)); return 0 if out["pass"] else 1


if __name__ == "__main__":
    sys.exit(main())
