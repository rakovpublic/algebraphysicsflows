"""Session 58 (T1391-T1420, P1 only) independent controls.

Inputs: raw native generator dumps (definitions only; tools/session57/java/S57Dump.java format) committed under
docs/audit/evidence/session58/dumps/ for faces 5 (types 2|2), 4 (types 2|3) and 16 (types 1|1) at alpha = 3/4, and the
full 216-carrier Python scan JSON produced by tools/session58/s58_domain_scan.py.  No Java operation output is read.
Chevalley-Eilenberg Betti numbers are recomputed here from independently written structure constants.
"""
import os, sys, json, itertools, unittest
from fractions import Fraction as Fr

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, "session58"))
sys.path.insert(0, os.path.join(HERE, "session57"))
EVID = os.path.join(HERE, "..", "docs", "audit", "evidence", "session58")
DUMPS = os.path.join(EVID, "dumps")


def squarefree_class(q):
    """Square class of a positive rational q as the squarefree integer d with q = d * square."""
    q = Fr(q); n = q.numerator * q.denominator; d, p = 1, 2
    while p * p <= n:
        e = 0
        while n % p == 0: n //= p; e += 1
        if e % 2: d *= p
        p += 1
    return d * n


def rank_q(rows):
    rows = [list(map(Fr, r)) for r in rows]; r = 0; m = len(rows[0]) if rows else 0
    for c in range(m):
        p = next((i for i in range(r, len(rows)) if rows[i][c] != 0), None)
        if p is None: continue
        rows[r], rows[p] = rows[p], rows[r]
        for i in range(len(rows)):
            if i != r and rows[i][c] != 0:
                f = rows[i][c] / rows[r][c]; rows[i] = [a - f * b for a, b in zip(rows[i], rows[r])]
        r += 1
    return r


def ce_betti(f):
    """Betti numbers of the Chevalley-Eilenberg complex Lambda^k g* with d = transpose of the bracket, structure constants f[(i,j)] = {k: c}."""
    n = max(max(i, j) for i, j in f) + 1 if f else 0
    basis = {k: list(itertools.combinations(range(n), k)) for k in range(n + 1)}
    def d_matrix(k):  # d: Lambda^k -> Lambda^{k+1} on dual basis, d e^a = -1/2 sum c^a_{bc} e^b e^c
        idx = {s: t for t, s in enumerate(basis[k + 1])}; M = [[Fr(0)] * len(basis[k]) for _ in basis[k + 1]]
        for col, s in enumerate(basis[k]):
            for pos, a in enumerate(s):
                for (b, c), out in f.items():
                    coef = out.get(a, 0)
                    if not coef or b >= c: continue
                    rest = list(s[:pos]) + [b, c] + list(s[pos + 1:])
                    if len(set(rest)) < len(rest): continue
                    sign = (-1) ** pos * -1; perm = sorted(range(len(rest)), key=lambda t: rest[t])
                    inv = sum(1 for x in range(len(perm)) for y in range(x + 1, len(perm)) if perm[x] > perm[y])
                    M[idx[tuple(sorted(rest))]][col] += Fr(sign * (-1) ** inv) * coef
        return M
    ranks = [rank_q(d_matrix(k)) if basis[k] and basis[k + 1] else 0 for k in range(n)] + [0]
    return [len(basis[k]) - ranks[k] - (ranks[k - 1] if k else 0) for k in range(n + 1)]


def su2():
    return {(0, 1): {2: 1}, (1, 2): {0: 1}, (0, 2): {1: -1}}


class Task1391PlusIndependent(unittest.TestCase):
    def test_bridge_extension_square_classes(self):
        # L_sigma = Q(sqrt(-gamma_sigma)) is type dependent (no universal sqrt 3)
        self.assertEqual(squarefree_class(12), 3); self.assertEqual(squarefree_class(Fr(16, 3)), 3)
        self.assertEqual(squarefree_class(18), 2); self.assertEqual(squarefree_class(Fr(9, 8)), 2)

    def test_ce_betti_su2_and_kunneth(self):
        self.assertEqual(ce_betti(su2()), [1, 0, 0, 1])
        # su(2) + u(1): Poincare polynomial (1 + t^3)(1 + t)
        self.assertEqual(ce_betti({**su2(), (0, 3): {}}), [1, 1, 0, 1, 1])  # zero bracket with a fourth generator

    def test_rank_jump_and_ray_separation_on_dumps(self):
        from s58_domain_scan import one
        eq = one(os.path.join(DUMPS, "f5_a3_4.json")); mx = one(os.path.join(DUMPS, "f4_a3_4.json"))
        self.assertEqual(eq["types"], [2, 2]); self.assertTrue(eq["M_is_identity"]); self.assertEqual(eq["dim_k_skew"], 8)
        self.assertFalse(eq["rays_separated_by_M"]); self.assertTrue(eq["S_is_h_isometry"])
        self.assertEqual(mx["types"], [2, 3]); self.assertEqual(Fr(mx["rho"]), Fr(9, 4)); self.assertEqual(mx["dim_k_skew"], 4)
        self.assertTrue(mx["M_annihilated_by_(x-1)(x-rho)(x-1/rho)"]); self.assertTrue(mx["skew_iff_commutes_M"])
        self.assertTrue(mx["k_equals_span_of_skew_candidates"]); self.assertEqual(mx["weak_commuting_with_M"], [0])
        self.assertTrue(mx["rays_separated_by_M"]); self.assertEqual((Fr(mx["M_on_Ps_pi3"]), Fr(mx["M_on_Ps_pi4"])), (Fr(9, 4), Fr(1)))
        self.assertFalse(mx["S_is_h_isometry"]); self.assertFalse(mx["S_commutes_M"])

    def test_domain_scan_evidence(self):
        rows = json.load(open(os.path.join(EVID, "scan58_py.json")))
        self.assertEqual(len(rows), 216)
        for r in rows:
            mixed = r["types"][0] != r["types"][1]
            self.assertEqual(r["dim_k_skew"], 4 if mixed else 8)
            self.assertEqual(Fr(r["rho"]) != 1, mixed)
            self.assertTrue(r["M_annihilated_by_(x-1)(x-rho)(x-1/rho)"] and r["skew_iff_commutes_M"] and r["k_equals_span_of_skew_candidates"])
            self.assertEqual(r["rays_separated_by_M"], mixed); self.assertEqual(r["S_is_h_isometry"], not mixed)
            self.assertEqual([r["dim_Comm_C"], r["dim_Comm_CJ"], r["dim_Comm_CJG"], r["dim_Comm_CJGD"]], [96, 64, 32, 16])


if __name__ == "__main__":
    unittest.main()
