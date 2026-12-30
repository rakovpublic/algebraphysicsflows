#!/usr/bin/env python3
"""Independent exact rank certificates using minors, without tangent bases or Java outputs."""
import argparse
import hashlib
import itertools
import json
from pathlib import Path
import subprocess


def determinant(rows):
    if not rows:
        return 1
    return sum((-1) ** i * x * determinant([row[:i] + row[i+1:] for row in rows[1:]])
               for i, x in enumerate(rows[0]) if x)


def rank(rows):
    if not rows:
        return 0
    for size in range(min(len(rows), len(rows[0])), 0, -1):
        for ii in itertools.combinations(range(len(rows)), size):
            for jj in itertools.combinations(range(len(rows[0])), size):
                if determinant([[rows[i][j] for j in jj] for i in ii]):
                    return size
    return 0


def product(a, b):
    return [[sum(x*y for x, y in zip(row, col)) for col in zip(*b)] for row in a]


def column(x):
    return [[v] for v in x]


def transport(a, b, j, u, v, w, t):
    # Affine module identity and actual endpoint; positive maps may have a nonzero translation.
    return (product(b, j) == product(w, a)
            and product(b, column(t)) == [[d[0]-c[0]] for c, d in zip(product(w, column(u)), column(v))])


def ranks(a, b, j, c, r):
    n, m, f = len(j[0]), len(j), len(r[0])
    reach = rank(a+j)-rank(a)
    cj = product(c, j)
    joint = [row+[0]*f for row in a] + [left+right for left, right in zip(cj, r)]
    # Projection onto the x coordinates of the joint kernel gives the admitted source tangents.
    obstruction_rank = rank(joint) - rank(a) - rank(r)
    return [n-rank(a), m-rank(b), reach, n-rank(a)-reach, m-rank(b)-reach,
            reach*(len(r)-rank(r)), obstruction_rank]


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--receipt', required=True, type=Path)
    args = parser.parse_args()
    deletion = [[1,0,0],[0,1,0]]
    coarse = [[0,1],[0,0]]
    labels = [[0],[1]]  # Synthetic codimension-one label map, not model data.
    cases = [
        ('ZERO_MODULE_DELETION', [[0,0,0]], [[0,0]], deletion, [[1]], [0], [0], [0,0], [3,2,2,1,0,2,1]),
        ('SYNTHETIC_CONTROL_RETAINED', [[0,1,0]], [[0,0]], deletion, [[0]], [1], [0], [0,0], [2,2,1,1,1,1,0]),
        ('SYNTHETIC_CONTROL_BASIS_CHANGE', [[0,-3,0]], [[0,0]], deletion, [[0]], [-3], [0], [0,0], [2,2,1,1,1,1,0]),
        ('SYNTHETIC_CONTROL_DELETED', [[0,0,1]], [[0,0]], deletion, [[0]], [2], [0], [0,0], [2,2,2,0,0,2,1]),
        ('SYNTHETIC_CONTROL_TRANSLATED_AFFINE', [[0,1,0]], [[0,1]], [[2,0,1],[0,1,0]], [[1]], [2], [5], [7,3], [2,1,1,1,0,1,0]),
        ('SYNTHETIC_CONTROL_ZERO_IMAGE', [[1,0,0],[0,1,0]], [[0,0]], deletion, [[0,0]], [0,1], [0], [0,0], [1,2,0,1,2,0,0]),
        ('SYNTHETIC_CONTROL_PINNED', [[1,0],[0,1]], [[1,0],[0,1]], [[1,0],[0,1]], [[1,0],[0,1]], [0,1], [0,1], [0,0], [0,0,0,0,0,0,0]),
    ]
    results = {}
    for name,a,b,j,w,u,v,t,expected in cases:
        assert transport(a,b,j,u,v,w,t), name
        actual = ranks(a,b,j,coarse,labels)
        assert actual == expected, (name, actual, expected)
        results[name] = actual
    _,a,b,j,w,u,v,t,_ = cases[4]
    assert not transport(a,b,j,u,v,[[0]],t), 'wrong generator multiplier was accepted'
    assert not transport(a,b,j,u,v,w,[7,4]), 'wrong affine offset was accepted'
    assert ranks(cases[1][1],cases[1][2],deletion,[[1,0],[0,0]],labels)[-1] == 1, 'reachable bad derivative did not obstruct'
    # Special deletion formula from solving the deleted coordinate, checked against
    # stacked independent minors across all small signed single-row constraints.
    deletion_census = 0
    for axis in range(3):
        kept = [i for i in range(3) if i != axis]
        j = [[int(i == k) for i in range(3)] for k in kept]
        for row in itertools.product((-1, 0, 1), repeat=3):
            a = [list(row)]
            witnesses = [([[0,0]], [[0]])]
            if row[axis] == 0 and any(row):
                witnesses.append(([[row[i] for i in kept]], [[1]]))
            for b,w in witnesses:
                assert transport(a,b,j,[0],[0],w,[0,0])
                reach = rank(a+j) - rank(a)
                assert 2 - rank(b) - reach == rank(a) - rank(b) - int(row[axis] != 0)
                deletion_census += 1
    sha = hashlib.sha256(Path(__file__).read_bytes()).hexdigest()
    args.receipt.write_text(json.dumps({'epoch':subprocess.check_output(['git','rev-parse','HEAD'],text=True).strip(),
        'checker_sha256':sha,'scope':'exact affine transport and obstruction ranks from explicit fixtures, not a native model',
        'vector_fields':['pre_dim','post_dim','reach_rank','reset_nullity','reset_cokernel','obstruction_capacity','obstruction_rank'],
        'case_count':len(cases),'deletion_rank_census_count':deletion_census,'results':results,
        'controls_rejected':['bad multiplier','bad affine offset','reachable nonliftable derivative']},indent=2)+'\n')


if __name__ == '__main__':
    main()
