#!/usr/bin/env python3
"""Exact independent checks of exported supplied transport and declared local-clock controls."""
import argparse
from fractions import Fraction as F
from hashlib import sha256
import json
from itertools import product
from math import comb
from pathlib import Path

from verify_session128 import O, Z, neg
from verify_session129_equipped_dual import bar, eye, matrix, mm, mt
from verify_session129_weak_orientation import scale


def transport(path):
    d = json.loads(path.read_text())
    full, spin, equipped, a, b, c, moving = (matrix(d[key]) for key in (
        'stepFullSpin', 'centralRelativeSpin', 'centralRelativeEquipped', 'markA', 'markB', 'markC', 'movingSpin'))
    vector = tuple(tuple((F(z), F(0)) for z in row) for row in d['centralRelativeVector'])
    assert mm(full, full) == scale(neg(O), eye(len(full)))
    assert spin == scale(neg(O), eye(len(spin))) and equipped == scale(neg(O), eye(len(equipped)))
    assert vector == eye(len(vector))
    assert c == scale(neg(O), a) and c != a
    assert all(any(z != Z for z in row) for row in a)
    assert mm(spin, mt(a)) == mt(c) and mm(moving, mt(a)) == mt(b)
    return {'checked_nonzero_marks': len(a), 'same_vector_transport': True,
            'same_ray_transport': True, 'same_representative_transport': False,
            'full_spin_square_minus_identity': True, 'equipped_sign_minus_identity': True}


def evaluate(coefficients, x):
    acc = F(0)
    for c in reversed(coefficients):
        acc = acc*x + c
    return acc


def diff(coefficients):
    return [i*c for i, c in enumerate(coefficients) if i]


def clock_control(k):
    # ∫u^k(1-u)^k du, derived coefficientwise; positivity in the open interval follows from its factored derivative.
    q = [F(0)]*(k+1) + [F((-1)**j*comb(k,j), k+j+1) for j in range(k+1)]
    q = [c / evaluate(q, F(1)) for c in q]
    assert evaluate(q, F(0)) == 0 and evaluate(q, F(1)) == 1
    p = q
    for _ in range(k):
        p = diff(p)
        assert evaluate(p, F(0)) == evaluate(p, F(1)) == 0
    h, d, a, b, end = F(1, 4), F(1, 5), F(2, 5), F(3, 5), F(1)

    def chi(t, s):
        if t <= d:
            return h
        if t >= s:
            return F(1)
        return h + (1-h)*evaluate(q, (t-d)/(s-d))

    assert chi(F(0), a) == chi(F(0), b) == h and chi(end, a) == chi(end, b) == 1
    assert chi(a,a) == chi(b,b) == 1 and h < chi(a,b) < 1
    return {'smoothness': k, 'different_first_hits_by_strict_monotonicity': [str(a), str(b)],
            'later_history_at_earlier_hit': str(chi(a,b))}


def order_clock_control():
    covers = {(0,1), (1,4), (0,2), (2,3), (3,4)}
    order = set(covers)
    while (more := {(a,d) for a,b in order for c,d in order if b == c} - order):
        order |= more
    assert {(a,b) for a,b in order if not any((a,k) in order and (k,b) in order for k in range(5))} == covers

    def paths(a):
        return [(4,)] if a == 4 else [(a,)+p for x,y in covers if x == a for p in paths(y)]

    lengths = sorted(len(p)-1 for p in paths(0))
    assert lengths == [2, 3]
    return {'convex_cover_count': len(covers), 'saturated_chain_lengths': lengths,
            'forced_cover_duration': str(F(0, lengths[1]-lengths[0]))}


def asynchronous_control():
    def terminal_counts(adj, load, cap, inhibition):
        pending, visited, terminal = [tuple(0 for _ in adj)], set(), set()
        while pending:
            u = pending.pop()
            if u in visited:
                continue
            visited.add(u)
            enabled = []
            for v, nbr in enumerate(adj):
                degree = len(nbr)
                local = load[v] - degree*u[v] + sum(u[w] for w in nbr)
                threshold = (degree + u[v] if inhibition is None else degree + inhibition*sum(u[w] for w in nbr))
                if u[v] < cap and local >= threshold:
                    enabled.append(u[:v]+(u[v]+1,)+u[v+1:])
            if enabled:
                pending.extend(enabled)
            else:
                terminal.add(u)
        return terminal

    edge = [(1,), (0,)]
    for beta in (F(17, 16), F(2), F(3)):
        assert terminal_counts(edge, (1,1), 1, beta) == {(1,0), (0,1)}
    line = [(1,), (0,2), (1,)]
    count = 0
    for load in product(range(4), repeat=3):
        for beta in (None, F(0), F(1,2), F(1)):
            assert len(terminal_counts(line, load, 2, beta)) == 1
            count += 1
    return {'declared_small_graph_confluent_cases': count, 'declared_nonconfluent_beta_cases': 3}


def signed_gradings():
    result = []
    directory = Path('docs/audit/session113')
    for label in ('C0', 'H1'):
        path = directory / label / 'S113_CERTIFICATES.json'
        raw = path.read_bytes()
        d = json.loads(raw)
        sizes = {}
        for key, grading in [('J', 'Gamma'), ('B', 'gamma5')]:
            j, g = matrix(d[key]), matrix(d[grading])
            assert mm(j, bar(j)) == eye(len(j))
            assert mm(j, bar(g)) == scale(neg(O), mm(g, j))
            sizes[key] = len(j)
        result.append({'source': str(path), 'sha256': sha256(raw).hexdigest(), 'carrier_dimensions': sizes,
                       'both_real_structures_flip_own_grading': True})
    return result


if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--transport', type=Path)
    opts = p.parse_args()
    result = {'declared_clock_controls': [clock_control(k) for k in (1, 2, 5, 8)],
              'order_only_clock_control': order_clock_control(),
              'asynchronous_rule_controls': asynchronous_control(),
              'inherited_signed_grading_checks': signed_gradings()}
    if opts.transport is not None:
        result['supplied_transport'] = transport(opts.transport)
    print(json.dumps(result, indent=2))
