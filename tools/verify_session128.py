#!/usr/bin/env python3
"""Independent exact controls for the scoped S128 marking and clock audit.

The finite fixtures do not stand in for the symbolic proofs or for native CCDR inputs.
"""
import hashlib
import itertools
import json
from fractions import Fraction as Q
from pathlib import Path

Z, O, I = (Q(0), Q(0)), (Q(1), Q(0)), (Q(0), Q(1))


def add(a, b):
    return a[0] + b[0], a[1] + b[1]


def neg(a):
    return -a[0], -a[1]


def mul(a, b):
    return a[0]*b[0] - a[1]*b[1], a[0]*b[1] + a[1]*b[0]


def conj(a):
    return a[0], -a[1]


def div(a, b):
    d = b[0]**2 + b[1]**2
    return mul(a, (b[0]/d, -b[1]/d))


def plus(x, y):
    return tuple(add(a, b) for a, b in zip(x, y))


def scale(a, x):
    return tuple(mul(a, b) for b in x)


def dot(x, y):
    return add(mul(x[0], y[0]), mul(x[1], y[1]))


def wedge(x, y):
    return add(mul(x[0], y[1]), neg(mul(x[1], y[0])))


def orth(p, q):
    h = tuple(map(conj, p))
    return plus(q, scale(neg(div(dot(h, q), dot(h, p))), p))


def mt(a):
    return tuple(zip(*a))


def mm(a, b):
    return tuple(tuple(dot(r, c) for c in mt(b)) for r in a)


def inv(a):
    d = wedge(*a)
    return ((div(a[1][1], d), div(neg(a[0][1]), d)),
            (div(neg(a[1][0]), d), div(a[0][0], d)))


def marking():
    units = (O, I, neg(O), (Q(2, 3), Q(-4, 7)))
    shifts = (Z, *units)
    # A nonorthogonal pair and a pair with non-real coordinates.
    pairs = (((O, Z), (I, O)), (((Q(3, 2), Q(1, 3)), I), (O, Z)))
    total = changed = raw_mutation = signed = 0
    for (p, q), a, b, c in itertools.product(pairs, units, units, shifts):
        pp, qq = scale(a, p), plus(scale(b, q), scale(c, p))
        u, uu = orth(p, q), orth(pp, qq)
        assert wedge(p, q) != Z
        assert wedge(pp, qq) == mul(mul(a, b), wedge(p, q))
        assert uu == scale(b, u)
        assert wedge(p, pp) == wedge(u, uu) == Z
        assert (wedge(q, qq) == Z) == (c == Z)
        assert (q == qq) == (b == O and c == Z)
        assert (p == pp) == (a == O)
        assert pp != (Z, Z) and uu != (Z, Z)
        changed += c != Z
        raw_mutation += wedge(q, qq) != Z and wedge(u, uu) == Z
        signed += b == neg(O) and uu != u and wedge(u, uu) == Z
        total += 1
    p, q = pairs[0]
    assert wedge(p, scale(Z, q)) == Z  # b=0 destroys the independent pencil
    assert wedge(scale(Z, p), q) == Z  # a=0 destroys the first ray
    assert changed == raw_mutation and signed > 0
    return dict(cases=total, changed_raw_second_line=changed,
                raw_for_orthogonal_mutation_rejected=raw_mutation,
                sign_sensitive_vector_controls=signed, degenerate_cases=2)


def dual():
    a = ((I, O), (Z, O))
    b = ((O, Z), (I, I))
    u = ((O, I), (O, O))
    v = ((O, Z), (I, O))
    x, f = ((O,), (I,)), ((I, O),)
    assert mm(a, b) != mm(b, a)
    assert mm(mm(f, a), b) == mm(f, mm(a, b))
    assert mm(mm(f, a), b) != mm(mm(f, b), a)
    ui = inv(u)
    xp, fp = mm(u, x), mm(f, ui)
    bp = mm(mm(u, b), ui)
    assert mm(fp, xp) == mm(f, x)
    assert mm(mm(fp, bp), xp) == mm(mm(f, b), x)
    assert mm(mm(f, u), xp) != mm(f, x)  # wrong variance
    assert mm(f, inv(mm(v, u))) == mm(mm(f, ui), inv(v))
    return dict(paired_actions=2, composition=1, variance_mutation=1, order_mutation=1)


def clocks():
    # Same oriented event curve, two positive affine re-clockings and one
    # nonlinear one t=tau+tau^2 on tau>=0.  chi(t)=1/4+t/8 hits at t=6.
    chi = lambda t: Q(1, 4) + t/8
    tau = Q(2)
    t = tau + tau*tau
    assert t == 6 and chi(t) == 1
    assert chi(Q(1) + Q(1)**2) < 1
    assert Q(1, 8)*(1 + 2*tau) == Q(5, 8)
    assert Q(1, 8)*(1 + 2*tau) != Q(1, 8)  # missing lapse mutation
    hits = [Q(6)/s for s in (Q(1, 3), Q(3, 2))]
    assert hits == [Q(18), Q(4)] and all(chi(s*h) == 1 for s, h in zip((Q(1, 3), Q(3, 2)), hits))
    return dict(original_hit='6', affine_hit_coordinates=list(map(str, hits)),
                nonlinear_hit_coordinate=str(tau), omitted_lapse_mutation=1)


def queue():
    root = Path(__file__).resolve().parents[1]
    overlay = json.loads((root/'docs/audit/session128/TASK_QUEUE_RUN.json').read_bytes())
    for key in ('source_ledger', 'base_queue', 'recovery_overlay'):
        assert hashlib.sha256((root/overlay[key]).read_bytes()).hexdigest() == overlay[key+'_sha256']
    original = json.loads((root/overlay['source_ledger']).read_bytes())['initial_obligations']
    inherited = json.loads((root/overlay['recovery_overlay']).read_bytes())
    row, = overlay['new_delta']
    assert row['source_pointer'] == '/initial_obligations/2002'
    assert row['id'] == original[2002]['id'] == 'T13542'
    assert row['original_row'] == original[2002] and row['original_row']['clause']['clause'] == 'III'
    assert inherited['original_triage_delta'][row['id']]['source_pointer'] == row['source_pointer']
    assert overlay['new_original_rows_individually_classified'] == 0
    assert overlay['remaining_original_rows_untriaged'] == inherited['effective_triage_counts']['NOT_YET_TRIAGED']
    assert overlay['total_original_rows_individually_classified'] == len(original) - overlay['remaining_original_rows_untriaged']
    assert len(original) == overlay['original_rows'] == 4096
    assert overlay['original_closed'] == inherited['original_closed'] == 0
    return dict(pointer=row['source_pointer'], id=row['id'], original_closed=0,
                original_remaining_untriaged=overlay['remaining_original_rows_untriaged'])


if __name__ == '__main__':
    print(json.dumps(dict(checker_sha256=hashlib.sha256(Path(__file__).read_bytes()).hexdigest(),
                          scope='declared exact controls; no native CCDR solution or source-marking bridge',
                          marking=marking(), dual=dual(), clocks=clocks(), queue=queue()), indent=2, sort_keys=True))
