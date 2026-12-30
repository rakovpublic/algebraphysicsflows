#!/usr/bin/env python3
"""Integrate declared product windows from endpoints over Q, not Java verdicts."""
from fractions import Fraction as Q
from hashlib import sha256
import itertools
import json
from pathlib import Path


def moments(bounds):
    rows = [[(Q(b)**(k+1)-Q(a)**(k+1))/(k+1) for k in range(3)]
            for a,b in bounds]
    if any(q[0] <= 0 for q in rows):
        raise ValueError('zero or reversed Lebesgue interval')
    volume = Q(1)
    for r in rows:
        volume *= r[0]
    mean = [r[1]/r[0] for r in rows]
    cov = [[(rows[i][2]/rows[i][0] if i==j else mean[i]*mean[j]) - mean[i]*mean[j]
            for j in range(len(rows))] for i in range(len(rows))]
    trace = sum(cov[i][i] for i in range(len(rows)))
    assert trace > 0
    scores = [volume*cov[i][i]/trace for i in range(len(rows))]
    assert sum(scores)==volume
    return volume, mean, trace, scores, [i for i,r in enumerate(scores) if r==min(scores)]


def main():
    cases = []
    for widths, c in [((2,4,6), Q(4)), ((2,4,6,8), Q(5)), ((1,2,4), Q(5,2))]:
        base = moments([(c-Q(w,2), c+Q(w,2)) for w in widths])
        observed = set()
        for ordering in itertools.permutations(widths):
            bounds = [(c-Q(w,2), c+Q(w,2)) for w in ordering]
            obs = moments(bounds)
            assert obs[:3] == base[:3]
            assert obs[3] == [base[3][widths.index(w)] for w in ordering]
            assert obs[4] == [ordering.index(min(widths))]
            observed.update(obs[4])
        assert observed == set(range(len(widths)))
        cases.append(dict(widths=widths, centre=str(c), mass=str(base[0]), raw_trace=str(base[2]),
                          scores=list(map(str,base[3])), minimizers_over_permutations=sorted(observed)))
    assert moments([(0,2),(0,2),(0,2)])[4] == [0,1,2]
    shifted = moments([(4,6),(2,6),(1,7)])
    assert shifted[1] != [Q(4)]*3 and shifted[3] == list(map(Q,cases[0]['scores']))
    try:
        moments([(4,4),(2,6),(1,7)])
    except ValueError:
        pass
    else:
        raise AssertionError('zero volume accepted')
    paths = ['docs/audit/evidence/session99/preregistration/SOURCE_QUOTES_S99.json',
             'groupimp/src/main/java/mathematics/topology/OccupancySelectionTheory.java',
             'groupimp/src/test/java/mathematics/jordan/OccupancyFirewallClassificationTest.java']
    print(json.dumps(dict(scope='declared uniform windows; not a native selection or an admissibility result',
                          cases=cases, permutations_checked=36,
                          controls=['isotropic tie','wrong centre with unchanged central scores','zero-volume rejected'],
                          inputs={p:sha256(Path(p).read_bytes()).hexdigest() for p in paths},
                          checker_sha256=sha256(Path(__file__).read_bytes()).hexdigest()),sort_keys=True,indent=2))


if __name__ == '__main__':
    main()
