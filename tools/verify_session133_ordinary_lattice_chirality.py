#!/usr/bin/env python3
"""Independent exact rational verification of ordinary vs. lattice chirality on certified overlap instances.
Checks exact zero-mode agreement, Ginsparg-Wilson intertwining, modified off-diagonal action,
ordinary chiral leakage, modified scalar intertwiner, and the global index trace identity.
"""
from fractions import Fraction as Q
import json
from pathlib import Path
import sys

from verify_session128 import Z, O, add, div, mul, neg, mt
from verify_session129_equipped_dual import bar, eye, mm


def matrix(sparse):
    a = [[Z] * sparse['columns'] for _ in range(sparse['rows'])]
    seen = set()
    for i, j, re, im in sparse['entries']:
        assert 0 <= i < len(a) and 0 <= j < len(a[i]) and (i, j) not in seen
        seen.add((i, j))
        a[i][j] = (Q(re), Q(im))
    return tuple(map(tuple, a))


def plus(a, b):
    return tuple(tuple(add(x, y) for x, y in zip(u, v, strict=True)) for u, v in zip(a, b, strict=True))


def scale(a, x):
    return tuple(tuple(mul(x, y) for y in u) for u in a)


def minus(a, b):
    return plus(a, scale(b, neg(O)))


def iszero(a):
    return all(x == Z for u in a for x in u)


def trace(a):
    t = Z
    for i in range(len(a)):
        t = add(t, a[i][i])
    return t


def rref(a):
    rows = list(map(list, a))
    n = len(rows[0])
    pivots = []
    for j in range(n):
        k = len(pivots)
        p = next((i for i in range(k, len(rows)) if rows[i][j] != Z), None)
        if p is None:
            continue
        rows[k], rows[p] = rows[p], rows[k]
        rows[k] = [div(x, rows[k][j]) for x in rows[k]]
        for i, row in enumerate(rows):
            if i != k and row[j] != Z:
                rows[i] = [add(x, neg(mul(row[j], y))) for x, y in zip(row, rows[k])]
        pivots.append(j)
    return tuple(map(tuple, rows)), pivots


def kernel(a):
    rows, pivots = rref(a)
    n = len(a[0])
    bs = []
    for j in range(n):
        if j in pivots:
            continue
        x = [Z] * n
        x[j] = O
        for i, k in enumerate(pivots):
            x[k] = neg(rows[i][j])
        bs.append(tuple(x))
    return bs


def verify_chirality_instance(row):
    g = matrix(row['gamma'])
    ghat = matrix(row['modified_gamma'])
    d = matrix(row['D'])
    G = matrix(row['G'])
    a = (Q(row['spacing']), Q(0))
    n = len(g)
    idn = eye(n)
    half = (Q(1, 2), Q(0))

    # 1. Involutions
    assert mm(g, g) == idn, "gamma^2 == I"
    assert mm(ghat, ghat) == idn, "gammahat^2 == I"

    # 2. Intertwining: D ghat + g D == 0
    d_ghat = mm(d, ghat)
    g_d = mm(g, d)
    assert plus(d_ghat, g_d) == tuple((Z,) * n for _ in range(n)), "D ghat + g D == 0"

    # 3. Projectors
    P_L = scale(minus(idn, g), half)
    P_R = scale(plus(idn, g), half)
    hatP_L = scale(minus(idn, ghat), half)
    hatP_R = scale(plus(idn, ghat), half)

    # 4. Modified chiral action is strictly off-diagonal
    pl_d_hatpl = mm(P_L, mm(d, hatP_L))
    pr_d_hatpr = mm(P_R, mm(d, hatP_R))
    assert iszero(pl_d_hatpl), "P_L D hatP_L == 0"
    assert iszero(pr_d_hatpr), "P_R D hatP_R == 0"

    pr_d_hatpl = mm(P_R, mm(d, hatP_L))
    pl_d_hatpr = mm(P_L, mm(d, hatP_R))
    assert plus(pr_d_hatpl, pl_d_hatpr) == d, "D == P_R D hatP_L + P_L D hatP_R"

    # 5. Ordinary chiral leakage
    pl_d_pl = mm(P_L, mm(d, P_L))
    pr_d_pr = mm(P_R, mm(d, P_R))
    ord_leak = plus(pl_d_pl, pr_d_pr)
    coeff = mul(a, half)
    expected_leak = scale(mm(g, mm(d, mm(g, d))), coeff)
    assert ord_leak == expected_leak, "P_L D P_L + P_R D P_R == (a/2) g D g D"

    # 6. Zero modes
    ker_d = kernel(d)
    for v in ker_d:
        col = tuple((x,) for x in v)
        gv = mm(g, col)
        ghatv = mm(ghat, col)
        assert gv == ghatv, "gamma v == gammahat v on ker(D)"

    # 7. Modified scalar mass intertwiner: g (I - (a/2) D) == (I - (a/2) D) ghat
    m_mod = minus(idn, scale(d, coeff))
    assert mm(g, m_mod) == mm(m_mod, ghat), "g M_mod == M_mod ghat"

    # 8. Index trace identity: Tr(ghat + g) == 2 * index
    tr_sum = trace(plus(ghat, g))
    idx = Q(row['index'])
    expected_tr = (Q(2) * idx, Q(0))
    assert tr_sum == expected_tr, f"Tr(ghat + g) == 2 index: {tr_sum} vs {expected_tr}"

    return {
        "label": row.get("label", "unnamed"),
        "dimension": n,
        "zero_modes": len(ker_d),
        "index": str(idx),
        "zero_mode_agreement": True,
        "modified_off_diagonal": True,
        "ordinary_leakage_verified": True,
        "ordinary_leakage_is_zero": iszero(ord_leak),
        "modified_scalar_intertwiner": True,
        "index_trace_holds": True
    }


def main():
    repo_root = Path(__file__).resolve().parent.parent
    over_path = repo_root / 'docs/audit/session122/evidence/S122_OVERLAPS.json'
    conn_path = repo_root / 'docs/audit/session122/continuation1/evidence/S122_CONNECTIONS.json'

    with open(over_path) as f:
        over = json.load(f)
    with open(conn_path) as f:
        conn = json.load(f)

    results = []
    for row in over.get('overlaps', []) + conn.get('overlaps', []):
        r = verify_chirality_instance(row)
        results.append(r)

    print(json.dumps({
        "status": "PASS",
        "verified_instances": len(results),
        "instances": results
    }, indent=2))


if __name__ == '__main__':
    main()
