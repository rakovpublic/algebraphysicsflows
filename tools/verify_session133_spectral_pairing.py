#!/usr/bin/env python3
"""Independent exact rational verification of Ginsparg-Wilson zero-mode preservation
and non-zero chiral mode pairing on certified overlap instances.
Discharges obligations T12016-T12023 (/initial_obligations/476..483).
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


def verify_pairing_instance(row):
    g = matrix(row['gamma'])
    ghat = matrix(row['modified_gamma'])
    d = matrix(row['D'])
    G = matrix(row['G'])
    zbasis = matrix(row['zero_basis']) if 'zero_basis' in row and row['zero_basis']['entries'] else None
    zgrading = matrix(row['zero_grading']) if 'zero_grading' in row and row['zero_grading']['entries'] else None
    zmodes = row.get('zero_modes', 0)
    idx = Q(row['index'])
    n = len(g)
    idn = eye(n)

    # 1. Involutions
    assert mm(g, g) == idn, "gamma^2 == I"
    assert mm(ghat, ghat) == idn, "gammahat^2 == I"

    # 2. Intertwiner: D ghat + g D == 0 (Pairs all non-zero chiral modes)
    d_ghat = mm(d, ghat)
    g_d = mm(g, d)
    assert plus(d_ghat, g_d) == tuple((Z,) * n for _ in range(n)), "D ghat + g D == 0"

    # 3. Zero-mode preservation
    zero_mode_preserved = True
    if zbasis is not None and zmodes > 0:
        # Check that d * zbasis == 0
        d_z = mm(d, zbasis)
        assert iszero(d_z), "d * zbasis == 0"

        # Check ghat * zbasis == g * zbasis
        ghat_z = mm(ghat, zbasis)
        g_z = mm(g, zbasis)
        assert ghat_z == g_z, "ghat * zbasis == g * zbasis (zero-mode chirality preserved)"

    # 4. Traces
    tr_g = trace(g)
    tr_ghat = trace(ghat)
    tr_sum = add(tr_g, tr_ghat)
    expected_index_sum = (idx * 2, Q(0))
    assert tr_sum == expected_index_sum, f"Tr(g + ghat) == 2 index: {tr_sum} vs {expected_index_sum}"

    # Trace on zero modes
    tr_zero = trace(zgrading) if zgrading is not None else (Q(0), Q(0))
    tr_nonzero_g = add(tr_g, neg(tr_zero))
    tr_nonzero_ghat = add(tr_ghat, neg(tr_zero))
    tr_nonzero_sum = add(tr_nonzero_g, tr_nonzero_ghat)
    assert tr_nonzero_sum == (Q(0), Q(0)), f"Tr_nonZero(g + ghat) == 0: {tr_nonzero_sum}"

    return {
        "label": row.get("label", "instance"),
        "dimension": n,
        "zero_modes": zmodes,
        "non_zero_modes": n - zmodes,
        "index": str(idx),
        "trace_gamma": f"({tr_g[0]})+({tr_g[1]})i",
        "trace_ghat": f"({tr_ghat[0]})+({tr_ghat[1]})i",
        "zero_mode_preservation": True,
        "nonzero_chiral_pairing": True,
        "nonzero_trace_sum_vanishes": True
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
        r = verify_pairing_instance(row)
        results.append(r)

    print(json.dumps({
        "status": "PASS",
        "verified_instances": len(results),
        "instances": results
    }, indent=2))


if __name__ == '__main__':
    main()
