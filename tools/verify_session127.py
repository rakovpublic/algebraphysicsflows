#!/usr/bin/env python3
"""Verify original-source pointers and an independent rational affine-leaf control.

Run at the repository root. The exact controls use evaluations of raw fixture
polynomials, not a Java flag or a copy of its matrix test.
"""
from collections import Counter
from fractions import Fraction as Q
from functools import lru_cache
from hashlib import sha256
import json
from pathlib import Path
import sys


@lru_cache(None)
def read(path):
    raw = Path(path).read_bytes()
    return sha256(raw).hexdigest(), json.loads(raw)


def pointer(obj, path):
    assert path.startswith('/')
    for key in path[1:].split('/'):
        key = key.replace('~1', '/').replace('~0', '~')
        obj = obj[int(key)] if isinstance(obj, list) else obj[key]
    return obj


def verify_queue(path):
    queue_hash, queue = read(path)
    s120 = queue['original_item_level_queue']
    source_hash, source = read(s120['source_path'])
    assert source_hash == s120['source_sha256'] == 'e050603e7554f19aab4035a94126b3f26f2f0ff0ef30509e7c87ad3d4ef2e4e1'
    rows = source['initial_obligations']
    assert [row['id'] for row in rows] == [f'T{i}' for i in range(11540, 15636)]
    assert set(queue['original_items']) == {row['id'] for row in rows}
    counts = Counter(row['status'] for row in rows)
    assert counts == source['status_counts'] == s120['source_status_counts']
    for i, row in enumerate(rows):
        index = queue['original_items'][row['id']]
        assert index['source_pointer'] == f'/initial_obligations/{i}'
        for k in ('target', 'program'):
            assert index[k] == row[k]
        assert index['clause'] == row['clause']['clause'] and index['source_status'] == row['status']
        assert queue['original_clause_contracts'][index['clause']] == row['clause']
        assert index['original_task_id'] == row['id']
        assert index['source_sha256'] == source_hash
        assert index['exact_residual'] == row['residual']
        assert index['linked_proofs'] == row['new_proof_references']
        assert index['closure_evidence'] is None
        assert not row['full_actual_source_obligation_discharged']
    triage = Counter(r['triage_status'] for r in queue['original_items'].values())
    assert triage == queue['triage_status_counts']
    refs = source['inherited_obligations']
    index = queue['inherited_reference_index']
    assert len(refs) == len(index) == 2207
    assert len({ref['id'] for ref in refs}) == len(refs)
    inherited_hashes = {}
    for i, (ref, idx) in enumerate(zip(refs, index)):
        p = ref['source']['path']
        digest, data = read(p)
        assert digest == ref['source']['sha256'] == s120['inherited_source_sha256'][p]
        assert pointer(data, ref['json_pointer'])['id'] == idx['id'] == ref['id']
        assert idx['pointer_to_inherited_record'] == f'/inherited_obligations/{i}'
        inherited_hashes[p] = digest
    historical = queue['historical_records']
    assert [int(row['continuation_id'][1:]) for row in historical] == list(range(15639, 15738))
    for row in historical:
        digest, data = read(row['source_path'])
        assert digest == row['source_sha256']
        record = row['source_record']
        records = data if isinstance(data, list) else [item for v in data.values() if isinstance(v, list) for item in v]
        assert record in records or record in data.values()
    return dict(queue_sha256=queue_hash, ledger_sha256=source_hash, original_count=len(rows),
                source_status_counts=counts, triage_status_counts=triage, inherited_matched=len(refs),
                inherited_sha256=inherited_hashes, historical_matched=len(historical),
                original_physical_closures=0)


def verify_leaf():
    # R(x,y)=(x²+y,x²−y), pre y=0, post u−v=0. The exact residual
    # is affine along any line, so the intercept and one nonzero sample suffice;
    # the post cancellation is verified on a determining grid for degree <=2.
    def reset(x, y):
        return x*x+y, x*x-y

    ts = (Q(0), Q(1, 3), Q(-2, 5))
    cases = {}
    for name, anchor, dy, expected in (
        ('contained', Q(0), Q(0), (True, True)),
        ('transverse', Q(0), Q(1), (False, False)),
        ('translated', Q(3), Q(0), (False, False)),
    ):
        ys = [anchor + dy*t for t in ts]
        us_vs = [reset(Q(2)+t, y) for t,y in zip(ts, ys)]
        result = (all(y == 0 for y in ys), all(u == v for u,v in us_vs))
        assert result == expected
        cases[name] = dict(pre=list(map(str, ys)), post=[str(u-v) for u,v in us_vs])
    failures = Counter()
    for x in ts:
        for y in ts:
            u,v = reset(x,y)
            assert u-v == 2*y
            failures['wrong_multiplier'] += (u-v != y)
            failures['wrong_post_constant'] += (u-v-1 != 2*y)
    assert dict(failures) == {'wrong_multiplier': 6, 'wrong_post_constant': 9}
    return dict(scope='declared polynomial control, no native event or physical leaf',
                samples=list(map(str, ts)), line_cases=cases, identity_grid_points=9,
                corruption_mismatches=failures)


def verify_orbifold():
    # Period 1; the grid includes both fixed points for every displayed centre.
    points = tuple(Q(i, 24) for i in range(24))
    half = Q(1, 2)
    fixed_point_cases = {}
    for centre in (Q(0), Q(1, 8), Q(5, 24)):
        reflect = lambda y: (2*centre-y) % 1
        translate = lambda y: (y+half) % 1
        fixed = {y for y in points if reflect(y) == y}
        assert fixed == {centre, (centre+half) % 1}
        assert all(translate(reflect(y)) == reflect(translate(y)) for y in points)
        assert all(translate(y) != y and translate(y) in fixed for y in fixed)
        # An arbitrary translation (here 1/8) does not commute with this reflection.
        shift = Q(1, 8)
        assert all((reflect(y)+shift) % 1 != reflect((y+shift) % 1) for y in points)
        fixed_point_cases[str(centre)] = sorted(map(str, fixed))
    return dict(scope='conditional circle reflection, no physical origin assumed',
                rational_grid_size=len(points), fixed_points=fixed_point_cases,
                noncommuting_translation_control='1/8')


def verify_entropy_window():
    # On [0,1], s(x,t)=1+t*(a+b*x), fixed dx, j=0 and sigma=a+b*x.
    # Integrate analytically with Fraction, independently of Java's row-space check.
    def rate(a, b, lo, hi):
        return a*(hi-lo) + b*(hi**2-lo**2)/2

    half = Q(1, 2)
    initial = half
    cases = []
    for a, b in [(1, -1), (0, 1)]:
        whole = rate(a, b, Q(0), Q(1))
        left = rate(a, b, Q(0), half)
        right = rate(a, b, half, Q(1))
        assert whole == half == left + right
        # Affine production is nonnegative on the entire unit interval.
        assert min(a, a+b) >= 0
        hit = (1-initial)/left
        assert initial + left*hit == 1
        assert initial + left*hit/2 < 1
        cases.append(dict(total_rate=str(whole), left_rate=str(left), right_rate=str(right), left_first_hit=str(hit)))
    assert [r['left_rate'] for r in cases] == ['3/8', '1/8']
    assert [r['left_first_hit'] for r in cases] == ['4/3', '4']
    return dict(scope='declared fixed measure, zero flux, constant capacity; not a CCDR countermodel', cases=cases)


if __name__ == '__main__':
    path, code_tree = sys.argv[1:]
    receipt = dict(checker_sha256=sha256(Path(__file__).read_bytes()).hexdigest(),
                   code_tree=code_tree, exit_code=0,
                   command=['python3', 'tools/verify_session127.py', path, code_tree],
                   queue=verify_queue(path), declared_leaf=verify_leaf(),
                   orbifold=verify_orbifold(), entropy_window=verify_entropy_window())
    print(json.dumps(receipt, sort_keys=True, indent=2))
