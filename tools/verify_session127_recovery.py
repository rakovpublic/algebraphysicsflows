#!/usr/bin/env python3
"""Exact declared moving-window control and original-ID crosswalk replay."""
from collections import Counter
from fractions import Fraction as Q
import hashlib
import json
from itertools import combinations_with_replacement
from math import prod
from pathlib import Path


ROOT = Path(__file__).resolve().parent.parent
SOURCE = ROOT / 'docs/audit/session120/SESSION120_TASK_LEDGER.json'
QUEUE = ROOT / 'docs/audit/session127/TASK_QUEUE_RUN.json'


def require(test, message):
    if not test:
        raise ValueError(message)


def moving_window(speed):
    # Fixed dx on [-1,1], s=1, j=sigma=0; V(t)=[-r(t),r(t)].
    r0, capacity, density = Q(1, 4), Q(1), Q(1)
    if speed <= 0:
        raise ValueError('this control requires strictly outward speed')
    hit = (capacity / (2 * density) - r0) / speed
    entropy = lambda t: 2 * density * (r0 + speed * t)
    require(hit > 0 and r0 + speed * hit < 1, 'window leaves the ambient domain')
    require(entropy(0) < capacity and entropy(hit / 2) < capacity and entropy(hit) == capacity,
            'threshold replay failed')
    boundary_rate = 2 * density * speed
    require((entropy(hit) - entropy(0)) / hit == boundary_rate, 'Reynolds boundary term mismatch')
    return dict(speed=str(speed), initial_entropy=str(entropy(0)), total_entropy='2',
                outward_boundary_rate=str(boundary_rate), first_hit=str(hit))


def box_argmin(extents, p, q):
    # Exhaustive original score vs derived endpoint formula, compared without radicals.
    inverse = [Q(1, length) for length in extents]
    ends = {min(inverse), max(inverse)}
    total = sum(inverse)
    full = []
    endpoint = {}
    for i, x in enumerate(inverse):
        residual = extents[:i] + extents[i + 1:]
        vol = prod(residual)
        area = 2 * sum(prod(residual[:k] + residual[k + 1:]) for k in range(len(residual)))
        full.append(Q(area ** q, vol ** p))
        if x in ends:
            endpoint[i] = x ** (q - p) * (total - x) ** q
    got = [i for i, value in enumerate(full) if value == min(full)]
    want = [i for i, value in endpoint.items() if value == min(endpoint.values())]
    require(got == want, 'endpoint-only reduction disagrees with exhaustive comparator')
    return got


def compare_boxes():
    checks = 0
    for n in range(2, 7):
        for extents in combinations_with_replacement(range(1, 9), n):
            for p, q in ((n - 2, n - 1), (n - 1, n), (0, 1), (1, 1)):
                box_argmin(extents, p, q)
                checks += 1
    witnesses = {}
    for extents, expected in [((1, 2, 4), ([0, 2], [0])), ((1, 2, 5), ([2], [0])),
                              ((1, 1, 1), ([0, 1, 2], [0, 1, 2]))]:
        answers = (box_argmin(extents, 1, 2), box_argmin(extents, 2, 3))
        require(answers == expected, 'tie, disagreement, or equal-box control failed')
        witnesses[str(extents)] = dict(scale_invariant=answers[0], literal=answers[1])
    return dict(scope='DECLARED positive orthogonal boxes', comparisons=checks, witnesses=witnesses)


def main():
    raw = SOURCE.read_bytes()
    digest = hashlib.sha256(raw).hexdigest()
    require(digest == 'e050603e7554f19aab4035a94126b3f26f2f0ff0ef30509e7c87ad3d4ef2e4e1',
            'original ledger hash mismatch')
    ids = json.loads(raw)['initial_obligations']
    original_queue = QUEUE.read_bytes()
    queue = json.loads(original_queue)['original_items']
    overlay = json.loads(QUEUE.with_name('RECOVERY_QUEUE_OVERLAY.json').read_bytes())
    require(hashlib.sha256(original_queue).hexdigest() == overlay['base_sha256'], 'base queue changed')
    require(len(queue) == overlay['original_rows'] and overlay['original_closed'] == 0, 'queue/closure mismatch')
    effective = {task: item['triage_status'] for task, item in queue.items()}
    for task, item in overlay['original_triage_delta'].items():
        require(queue[task]['source_pointer'] == item['source_pointer'] and effective[task] == 'NOT_YET_TRIAGED',
                'overlay must match and not replace existing original triage')
        effective[task] = item['triage_status']
    require(Counter(effective.values()) == overlay['effective_triage_counts'], 'overlay triage count mismatch')
    crosswalk = {}
    for task, index in [('T13540', 2000), ('T13541', 2001), ('T13542', 2002), ('T13552', 2012)]:
        expected = f'/initial_obligations/{index}'
        require(queue[task]['source_pointer'] == expected and ids[index]['id'] == task,
                'source pointer/ID mismatch')
        crosswalk[task] = expected
    cases = [moving_window(Q(1, 4)), moving_window(Q(1, 8))]
    require([case['first_hit'] for case in cases] == ['1', '2'], 'distinct hit control failed')
    try:
        moving_window(Q(0))
    except ValueError:
        stagnant_rejected = True
    else:
        raise ValueError('stagnant window should not have a positive-speed first-hit receipt')
    print(json.dumps(dict(scope='DECLARED moving window; not a CCDR or RVM solution', cases=cases,
                          stagnant_rejected=stagnant_rejected, box_comparison=compare_boxes(),
                          crosswalk=crosswalk, recovery_triage_counts=overlay['effective_triage_counts'],
                          original_closures=0), indent=2))


if __name__ == '__main__':
    main()
