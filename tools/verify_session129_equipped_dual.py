#!/usr/bin/env python3
"""Exact Gaussian-rational verifier for the supplied S115 equipped comparison."""
import argparse
import json
from fractions import Fraction as Q
from pathlib import Path
from verify_session128 import Z, O, I, add, conj, div, mul, neg, mt


def matrix(a):
    return tuple(tuple(tuple(Q(x) for x in z) for z in row) for row in a)


def eye(n):
    return tuple(tuple(O if i == j else Z for j in range(n)) for i in range(n))


def bar(a):
    return tuple(tuple(map(conj, row)) for row in a)


def mm(a, b):
    assert len(a[0]) == len(b)
    out = [[Z] * len(b[0]) for _ in a]
    for i, row in enumerate(a):
        for k, x in enumerate(row):
            if x != Z:
                for j, y in enumerate(b[k]):
                    if y != Z:
                        out[i][j] = add(out[i][j], mul(x, y))
    return tuple(map(tuple, out))


def inverse(a):
    n = len(a)
    rows = [list(x + y) for x, y in zip(a, eye(n))]
    for j in range(n):
        p = next((p for p in range(j, n) if rows[p][j] != Z), None)
        if p is None:
            raise ValueError('singular matrix')
        rows[j], rows[p] = rows[p], rows[j]
        rows[j] = [div(x, rows[j][j]) for x in rows[j]]
        for i in range(n):
            x = rows[i][j]
            if i != j and x != Z:
                rows[i] = [add(u, neg(mul(x, v))) for u, v in zip(rows[i], rows[j])]
    return tuple(tuple(r[n:]) for r in rows)


def solve_bridge(g, inc, j):
    # Solve the evaluation identity on the basis of the actual J-image.
    partner = mm(j, bar(inc))
    evaluate = mm(mm(mt(inc), bar(g)), inverse(j))
    f = mm(partner, inverse(mm(evaluate, partner)))
    assert mm(evaluate, f) == eye(len(inc[0]))
    return f, partner, evaluate


def controls():
    u = ((O, I), (Z, (Q(2), Q(0))))
    g = mm(mt(bar(u)), u)
    j = ((Z, O), (O, Z))
    f, unweighted, evaluate = solve_bridge(g, eye(2), j)
    assert mm(evaluate, unweighted) != eye(2)
    assert mm(evaluate, mm(unweighted, inverse(g))) != eye(2)
    assert mm(evaluate, f) == eye(2)
    try:
        solve_bridge(((O, Z), (Z, Z)), eye(2), j)
    except ValueError:
        return {'missing_weight': 'REJECTED', 'missing_transpose': 'REJECTED', 'singular_metric': 'REJECTED'}
    raise AssertionError('singular metric accepted')


def parity_controls():
    # Coordinate-change oracle: conjugate-linear J and metric both change.
    s = ((O, I), (O, O))
    si = inverse(s)
    unit = eye(2)
    g = mm(mt(bar(s)), s)
    gamma = ((O, Z), (Z, neg(O)))
    grade = mm(mm(si, gamma), s)
    even = ((I, Z), (Z, O))
    odd = ((Z, I), (O, Z))
    mixed = ((I, I), (O, O))
    passed = 0
    for eps, j0 in ((1, unit), (-1, ((Z, O), (O, Z)))):
        j = mm(mm(si, j0), bar(s))
        sign = O if eps == 1 else neg(O)
        assert mm(mm(j, bar(grade)), inverse(j)) == tuple(tuple(mul(sign, z) for z in r) for r in grade)
        for index, a in enumerate((even, odd, mixed)):
            l = mm(mm(si, a), s)
            adj = mm(mm(inverse(g), mt(bar(l))), g)
            r = mm(mm(j, bar(adj)), inverse(j))
            expected = (index == 0, index == 1)
            for action in (l, r):
                transformed = mm(mm(grade, action), grade)
                assert (transformed == action, transformed == tuple(tuple(neg(z) for z in row) for row in action)) == expected
            passed += 1
    return {'both_J_grading_signs_even_odd_mixed': passed}


def parity_transfer_controls():
    # One Witt pair witnesses the full H anti-isometry; the actual S114
    # creator rank is five and its mask model includes degrees 0, 2 and 4.
    h = ((neg(O), Z), (Z, O))
    q = ((Z, O), (O, Z))
    ih = tuple(tuple(mul(I, z) for z in r) for r in h)
    assert mm(mm(mt(h), q), h) == tuple(tuple(neg(z) for z in r) for r in q)
    assert mm(mm(mt(ih), q), ih) == q
    signs = set()
    for mask in range(1 << 5):
        k = mask.bit_count()
        if k % 2:
            continue
        h_sign = ih_sign = O
        for _ in range(k):
            h_sign, ih_sign = mul(h_sign, neg(O)), mul(ih_sign, I)
        assert h_sign == O
        signs.add(ih_sign)
    assert signs == {O, neg(O)}
    return {'direct_H_Clifford_substitution': 'REJECTED', 'iH_uniform_grade_after_vacuum_rescaling': 'REJECTED'}


def simultaneous_control():
    a = ((O, Z), (Z, Z))
    g, h = ((O, Z), (Z, neg(O))), ((neg(O), Z), (Z, O))
    swap = ((Z, O), (O, Z))
    assert mm(a, eye(2)) == mm(eye(2), a) and mm(h, swap) == mm(swap, g)
    joint = 0
    for k in range(4):
        p = tuple(tuple(O if 2*i+j == k else Z for j in range(2)) for i in range(2))
        satisfies_action = mm(a, p) == mm(p, a)
        satisfies_grade = mm(h, p) == mm(p, g)
        assert satisfies_action != satisfies_grade
        joint += int(satisfies_action and satisfies_grade)
    assert joint == 0
    return {'individual_isomorphisms_with_zero_joint_space': 'VERIFIED'}


def equipment_converse_control():
    p = (((Q(2), Q(0)), Z), (Z, O))
    ls = ((O, O), (Z, Z))
    rs = mt(ls)
    rt = mm(mm(p, rs), inverse(p))
    lt = mt(rt)
    assert mm(rt, p) == mm(p, rs)
    assert mm(lt, p) != mm(p, ls)
    assert mm(mt(p), p) != eye(2)
    return {'right_square_without_equip_isometry': 'LEFT_SQUARE_REJECTED'}


def holonomy_controls():
    # A triangle whose tree transport is nontrivial; test the remaining edge
    # in root rather than endpoint coordinates.
    t = ((O, O), (Z, O))
    u = ((O, Z), (I, O))
    a = ((O, Z), (Z, Z))
    outcomes = []
    for c in (((O, Z), (Z, neg(O))), ((Z, O), (O, Z))):
        p = mm(mm(u, c), inverse(t))
        recovered = mm(mm(inverse(u), p), t)
        assert recovered == c and c != eye(2)
        target = mm(mm(u, a), inverse(u))
        source = mm(mm(t, a), inverse(t))
        assert (mm(recovered, a) == mm(a, recovered)) == (mm(target, p) == mm(p, source))
        outcomes.append(mm(target, p) == mm(p, source))
    assert outcomes == [True, False]
    scalar = ((I, Z), (Z, I))
    assert mm(eye(2), bar(scalar)) != mm(scalar, eye(2))
    return {'nontrivial_centralizer_loop': 'ACCEPTED', 'label_switching_loop': 'REJECTED',
            'omitted_field_loop': 'REJECTED'}


def actual(rows):
    action_count = constant_count = 0
    last = None
    old_left = old_right = None
    for row in rows:
        g, inc, j, f, old, p, m = (matrix(row[k]) for k in ('G', 'I', 'J', 'F', 'oldF', 'P', 'M'))
        derived, _, _ = solve_bridge(g, inc, j)
        assert f == derived
        if last is not None:
            assert last == old
        assert mm(f, mt(inverse(m))) == mm(p, old)
        assert len(row['A']) == len(row['R']) > 0
        left, right = [matrix(a) for a in row['A']], [matrix(r) for r in row['R']]
        for a, r in zip(left, right):
            assert mm(r, f) == mm(f, mt(a))
            action_count += 1
        for actions in (left, right):
            assert any(any(z != Z for i, rr in enumerate(a) for j, z in enumerate(rr) if i != j)
                       or len({a[i][i] for i in range(len(a))}) > 1 for a in actions)
        if old_left is not None:
            for a, a0, r, r0 in zip(left, old_left, right, old_right, strict=True):
                assert mm(a, m) == mm(m, a0) and mm(r, p) == mm(p, r0)
                constant_count += 1
        last, old_left, old_right = f, left, right
    assert len(rows) == 2
    return {'supplied_S115_endpoint_bridges': len(rows), 'equipped_action_squares': action_count,
            'constant_label_pairs_on_shared_frame': constant_count}


def actual_fields(fixture):
    checked = 0
    changed_sign = False
    for row in fixture['arrows']:
        s, t = row['source'], row['target']
        p, m = (matrix(row['maps'][k]) for k in ('EQUIPPED', 'ADAPTED_EVEN'))
        gs, gt, js, jt = (matrix(q[k]) for q, k in ((s, 'G'), (t, 'G'), (s, 'J'), (t, 'J')))
        source_primes, target_primes = s['generators'], t['generators']
        images = tuple(matrix(x)[0] for x in row['embedding_images'])
        assert all(z == conj(z) for image in images for z in image)
        assert images[0] == eye(1 << len(target_primes))[0]
        for j, prime in enumerate(source_primes):
            image = images[1 << j]
            squares = [Z]*len(image)
            for k, x in enumerate(image):
                for l, y in enumerate(image):
                    d = Q(1)
                    for bit, q in enumerate(target_primes):
                        if k & l & (1 << bit):
                            d *= Q(q)
                    squares[k ^ l] = add(squares[k ^ l], mul(mul(x, y), (d, Q(0))))
            assert squares == [(Q(prime), Q(0))] + [Z]*(len(image)-1)
            changed_sign |= any(z[0] < 0 for z in image)
        assert mm(mm(mt(bar(p)), gt), p) == gs
        assert mm(p, js) == mm(jt, bar(p))
        i_s, i_t = matrix(s['R']), matrix(t['R'])
        assert mm(p, i_s) == mm(i_t, m)
        f_s, _, _ = solve_bridge(gs, i_s, js)
        f_t, _, _ = solve_bridge(gt, i_t, jt)
        # The field maps fix Q(i), so all these coefficient matrices are fixed entrywise.
        assert mm(p, f_s) == mm(f_t, mt(inverse(m)))
        checked += 1
    assert checked and changed_sign
    return {'historical_S115_field_arrows': checked, 'nontrivial_signed_root_embedding': True}


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('endpoint_export', nargs='?', type=Path)
    parser.add_argument('--field-fixture', type=Path)
    args = parser.parse_args()
    print(json.dumps({'mutation_controls': controls(), 'parity_controls': parity_controls(),
                      'parity_transfer_controls': parity_transfer_controls(), 'simultaneous_control': simultaneous_control(),
                      'holonomy_controls': holonomy_controls(), 'equipment_converse_control': equipment_converse_control(),
                      'actual': actual(json.loads(args.endpoint_export.read_text())) if args.endpoint_export else 'NOT_RUN',
                      'actual_fields': actual_fields(json.loads(args.field_fixture.read_text()))
                      if args.field_fixture else 'NOT_RUN'}, indent=2))
