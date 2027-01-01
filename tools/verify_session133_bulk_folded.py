#!/usr/bin/env python3
"""Exact rational check of a supplied-parent reflection-coordinate equivalence.
Scoped evidence only for /initial_obligations/492..495; no native CCDR fold,
physical branch isolation, or complete original obligation is established.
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


def m_add(a, b):
    return tuple(tuple(add(a[i][j], b[i][j]) for j in range(len(a[0]))) for i in range(len(a)))


def m_sub(a, b):
    return tuple(tuple(add(a[i][j], neg(b[i][j])) for j in range(len(a[0]))) for i in range(len(a)))


def m_scale(a, c):
    c_q = (Q(c), Q(0)) if not isinstance(c, tuple) else c
    return tuple(tuple(mul(a[i][j], c_q) for j in range(len(a[0]))) for i in range(len(a)))


def m_adj(a):
    return tuple(tuple((a[j][i][0], -a[j][i][1]) for j in range(len(a))) for i in range(len(a[0])))


def verify_folded_instance(row):
    d = matrix(row['D'])
    g = matrix(row['gamma'])
    n = len(d)
    idn = eye(n)
    labels = row.get('n', 4)
    q = row.get('q', 2)
    a_sp = Q(row.get('spacing', row.get('a', '1')))
    assert labels % 2 == 0, "even labels required"
    folded_v = labels // 2

    # Construct folding unitary U
    u = [[Z] * n for _ in range(n)]
    for v in range(folded_v):
        left_bulk = v
        right_bulk = labels - 1 - v
        for r in range(q):
            u[left_bulk * q + r][(2 * v) * q + r] = O
            u[right_bulk * q + r][(2 * v + 1) * q + r] = O
    u = tuple(map(tuple, u))
    u_dag = m_adj(u)

    # Unitary check
    assert mm(u_dag, u) == idn, "U must be unitary"

    # Folded operators
    d_folded = mm(mm(u_dag, d), u)
    g_folded = mm(mm(u_dag, g), u)

    # 1. Unitary reconstruction
    assert mm(mm(u, d_folded), u_dag) == d, "Unitary reconstruction must match"

    # 2. Folded Ginsparg-Wilson: {D_folded, G_folded} == a * D_folded * G_folded * D_folded
    d_g = mm(d_folded, g_folded)
    g_d = mm(g_folded, d_folded)
    anticomm = m_add(d_g, g_d)
    gw_rhs = m_scale(mm(d_g, d_folded), a_sp)
    assert anticomm == gw_rhs, f"Folded GW must match: diff={m_sub(anticomm, gw_rhs)}"

    # 3. Trace preservation
    tr_bulk = (Q(0), Q(0))
    tr_folded = (Q(0), Q(0))
    for i in range(n):
        tr_bulk = add(tr_bulk, d[i][i])
        tr_folded = add(tr_folded, d_folded[i][i])
    assert tr_bulk == tr_folded, "Trace must be invariant"

    return {
        "label": row.get("label", "instance"),
        "dimension": n,
        "labels": labels,
        "folded_vertices": folded_v,
        "unitary_equivalence_holds": True,
        "folded_gw_holds": True,
        "trace_preserved": True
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
        r = verify_folded_instance(row)
        results.append(r)

    print(json.dumps({
        "status": "PASS",
        "verified_instances": len(results),
        "instances": results
    }, indent=2))


if __name__ == '__main__':
    main()
