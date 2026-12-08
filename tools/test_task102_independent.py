"""Task102 independent controls: factor-subset parity of the supplied A6 intersection.

No Java file or formula is imported.  The rank-one-minimal-projection
intersection is rebuilt from the descriptor edge list with exact Fractions.
Each edge row carries epsilon/(n_i n_j), and the descriptor expands one copy
for every pair of basis labels, so the n_i n_j copies sum to the signed
adjacency entry epsilon.  The checks are finite linear algebra only; they do
not select a physical factor set.
"""
import unittest
from fractions import Fraction as F
from itertools import combinations

SIZES = [3, 2, 1, 1, 1, 1]  # factor dimensions; the n_i n_j copies cancel the weight
EDGES = [(0, 1), (2, 0), (3, 0), (1, 2), (2, 3), (2, 4), (3, 5)]
FACTORS = 6


def full_form():
    q = [[F(0) for _ in range(FACTORS)] for _ in range(FACTORS)]
    for i, j in EDGES:
        q[i][j] += F(1)
        q[j][i] -= F(1)
    return q


def principal(q, mask):
    ids = [i for i in range(FACTORS) if mask & (1 << i)]
    return [[q[i][j] for j in ids] for i in ids]


def rank(a):
    a = [row[:] for row in a]
    if not a:
        return 0
    n, m, r = len(a), len(a[0]), 0
    for c in range(m):
        p = next((i for i in range(r, n) if a[i][c] != 0), None)
        if p is None:
            continue
        a[r], a[p] = a[p], a[r]
        v = a[r][c]
        a[r] = [x / v for x in a[r]]
        for i in range(n):
            if i != r and a[i][c] != 0:
                f = a[i][c]
                a[i] = [x - f * y for x, y in zip(a[i], a[r])]
        r += 1
    return r


def det(a):
    n = len(a)
    if n == 0:
        return F(1)
    a = [row[:] for row in a]
    sign, value = 1, F(1)
    for c in range(n):
        p = next((i for i in range(c, n) if a[i][c] != 0), None)
        if p is None:
            return F(0)
        if p != c:
            a[c], a[p] = a[p], a[c]
            sign = -sign
        pivot = a[c][c]
        value *= pivot
        for i in range(c + 1, n):
            if a[i][c] != 0:
                f = a[i][c] / pivot
                a[i] = [x - f * y for x, y in zip(a[i], a[c])]
    return sign * value


def pfaffian(a):
    n = len(a)
    if n == 0:
        return F(1)
    if n == 2:
        return a[0][1]
    total = F(0)
    for j in range(1, n):
        keep = [i for i in range(1, n) if i != j]
        term = a[0][j] * pfaffian([[a[r][c] for c in keep] for r in keep])
        if j % 2 == 0:
            term = -term
        total += term
    return total


def masks(size):
    return [sum(1 << i for i in combo) for combo in combinations(range(FACTORS), size)]


class FactorSubsetParity(unittest.TestCase):
    def test_full_form_is_antisymmetric_with_determinant_one(self):
        self.assertEqual(SIZES, [3, 2, 1, 1, 1, 1])
        q = full_form()
        self.assertTrue(all(q[i][j] == -q[j][i] for i in range(FACTORS) for j in range(FACTORS)))
        self.assertEqual(rank(q), 6)
        self.assertEqual(det(q), F(1))
        self.assertEqual(pfaffian(q), F(-1))
        self.assertEqual(pfaffian(q) * pfaffian(q), F(1))

    def test_every_odd_subset_is_singular_and_every_rank_is_even(self):
        q = full_form()
        for size in range(1, FACTORS + 1):
            for mask in masks(size):
                a = principal(q, mask)
                r = rank(a)
                self.assertEqual(r % 2, 0)
                self.assertLessEqual(r, size)
                if size % 2 == 1:
                    self.assertLess(r, size)
                    self.assertEqual((size - r) % 2, 1)
                else:
                    p = pfaffian(a)
                    self.assertEqual(det(a), p * p)
                    self.assertEqual(r == size, p != 0)

    def test_exact_rank_table(self):
        q = full_form()
        expected = {
            1: {0: 6},
            2: {0: 8, 2: 7},
            3: {0: 3, 2: 17},
            4: {2: 9, 4: 6},
            5: {4: 6},
            6: {6: 1},
        }
        for size, table in expected.items():
            counts = {}
            for mask in masks(size):
                r = rank(principal(q, mask))
                counts[r] = counts.get(r, 0) + 1
            self.assertEqual(counts, table, f"size {size}")

    def test_nondegenerate_subsets_are_exactly_the_edges_six_quartets_and_full_set(self):
        q = full_form()
        regular = [mask for mask in range(1, 1 << FACTORS)
                   if rank(principal(q, mask)) == bin(mask).count("1")]
        self.assertEqual(regular, [3, 5, 6, 9, 12, 20, 23, 29, 40, 43, 45, 46, 60, 63])
        self.assertEqual([mask for mask in regular if bin(mask).count("1") == 2],
                         [3, 5, 6, 9, 12, 20, 40])

    def test_each_five_factor_form_has_rank_four_and_kernel_one(self):
        q = full_form()
        for omitted in range(FACTORS):
            a = principal(q, ((1 << FACTORS) - 1) ^ (1 << omitted))
            self.assertEqual(rank(a), 4)
            self.assertEqual(det(a), F(0))

    def test_four_factor_pfaffian_vanishes_in_exactly_nine_cases(self):
        q = full_form()
        singular, regular = 0, 0
        for mask in masks(4):
            p = pfaffian(principal(q, mask))
            if p == 0:
                singular += 1
                self.assertEqual(rank(principal(q, mask)), 2)
            else:
                regular += 1
                self.assertEqual(rank(principal(q, mask)), 4)
        self.assertEqual((singular, regular), (9, 6))

    def test_nondegeneracy_is_not_monotone_under_factor_addition(self):
        q = full_form()
        self.assertEqual(rank(principal(q, 3)), 2)   # {0,1}, an edge
        self.assertEqual(rank(principal(q, 39)), 2)  # {0,1,2,5}, singular quartet
        self.assertEqual(rank(principal(q, 17)), 0)  # {0,4}, a non-edge
        self.assertEqual(rank(principal(q, 29)), 4)  # {0,2,3,4}, a regular quartet


if __name__ == "__main__":
    unittest.main()
