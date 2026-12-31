#!/usr/bin/env python3
"""T15751: exact exterior duality on archived S115 arrows and declared controls."""
import argparse
from fractions import Fraction as Q
import hashlib
import itertools as it
import json
from pathlib import Path
from functools import reduce

from verify_session128 import Z, O, I, add, neg, mul, div, mt, conj


def matrix(raw):
    return tuple(tuple((Q(r), Q(i)) for r, i in row) for row in raw)


def matmul(a, b):
    return tuple(tuple(reduce(add, (mul(x, y) for x, y in zip(row, col)), Z)
                       for col in mt(b)) for row in a)


def scale(a, x):
    return tuple(tuple(mul(y, x) for y in row) for row in a)


def ident(n):
    return tuple(tuple(O if i == j else Z for j in range(n)) for i in range(n))


def parity(seq):
    return sum(y < x for i, x in enumerate(seq) for y in seq[i+1:]) % 2


def det(mat):
    n = len(mat)
    return reduce(add, (mul(neg(O) if parity(p) else O,
                            reduce(mul, (mat[i][p[i]] for i in range(n)), O))
                       for p in it.permutations(range(n))), Z)


def basis(a, b):
    combos = [x+y for x in it.combinations(range(2), a) for y in it.combinations(range(2,5), b)]
    return sorted(combos, key=lambda t: sum(1 << i for i in t))


def exterior(mat, indices):
    return tuple(tuple(det(tuple(tuple(mat[i][j] for j in t) for i in s)) for t in indices) for s in indices)


def covector(mat, a, b, forward):
    xs, ys = basis(a,b), basis(2-a,3-b)
    # Direct action via antisymmetrization, not inverse or Java certificate flags.
    h = tuple(tuple(Z if set(x) & set(y) else neg(O) if parity(x+y) else O for y in ys) for x in xs)
    c = exterior(mat, ys)
    d = det(mat)
    assert d != Z
    dual = scale(matmul(h,matmul(c,mt(h))), div(O,d))
    assert exterior(mat, xs) == forward and matmul(mt(forward),dual) == ident(len(xs))
    return dual, h, c


def replay(raw):
    data = json.loads(raw)
    duals = []
    degrees = [tuple(b['degrees']) for b in data['arrows'][0]['source']['branches']]
    for arrow in data['arrows']:
        assert degrees == [tuple(b['degrees']) for b in arrow['source']['branches']]
        t = matrix(arrow['creator_coordinates'])
        out = []
        for (a,b), fwd, inv in zip(degrees,arrow['sectors'],arrow['inverse_sectors'],strict=True):
            d,_,_ = covector(t,a,b,matrix(fwd))
            assert d == mt(matrix(inv))
            out.append(d)
        duals.append(out)
    composite = matrix(data['composite_creator'])
    for k,((a,b),fwd) in enumerate(zip(degrees,data['composite_sectors'],strict=True)):
        d,_,_ = covector(composite,a,b,matrix(fwd))
        assert d == matmul(duals[1][k],duals[0][k])
    return dict(arrow_sectors=sum(map(len,duals)),composite_sectors=len(degrees))


def mutations():
    u=[list(r) for r in ident(5)]; v=[list(r) for r in ident(5)]
    u[0][0]=(Q(3,2),Q(1,7)); u[0][1]=I; u[2][3]=O
    v[1][0]=O; v[3][4]=I; v[4][4]=(Q(2),Q(0))
    u,v=tuple(map(tuple,u)),tuple(map(tuple,v))
    signs=order=twist=untwisted_base=0
    eta=lambda m:tuple(tuple(conj(z) for z in row) for row in m)
    for a,b in it.product(range(3),range(4)):
        if (a+b)%2: continue
        xs=basis(a,b)
        d,h,c=covector(u,a,b,exterior(u,xs))
        e,_,_=covector(v,a,b,exterior(v,xs))
        w=matmul(v,u)
        f,_,_=covector(w,a,b,exterior(w,xs))
        assert f==matmul(e,d)
        order+=f!=matmul(d,e)
        twist+=d!=matmul(h,matmul(c,mt(h)))
        # Demonstrative nontrivial field automorphism. Does not assert that the
        # existing S115 field embedding sends i to -i.
        uv=matmul(v,eta(u))
        semilinear,_,_=covector(uv,a,b,exterior(uv,xs))
        assert semilinear==matmul(e,eta(d))
        untwisted_base+=semilinear!=matmul(e,d)
        unsigned=tuple(tuple(O if x!=Z else Z for x in row) for row in h)
        signs+=d!=scale(matmul(unsigned,matmul(c,mt(unsigned))),div(O,det(u)))
    assert min(signs,order,twist,untwisted_base)>0
    return dict(wrong_complement_sign_detected=signs, reversed_order_detected=order,
                missing_determinant_inverse_detected=twist, omitted_field_embedding_detected=untwisted_base)


if __name__=='__main__':
    root=Path(__file__).resolve().parents[1]
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('fixture',nargs='?',default='docs/audit/session115/C0/S115_MAPS.json')
    args=parser.parse_args(); fixture=Path(args.fixture)
    if not fixture.is_absolute() and not fixture.is_file(): fixture=root/fixture
    raw=fixture.read_bytes()
    orig=json.loads((root/'docs/audit/session120/SESSION120_TASK_LEDGER.json').read_bytes())['initial_obligations']
    assert [(orig[i]['id'],orig[i]['clause']['clause']) for i in (2005,2006)]==[('T13545','II'),('T13546','III')]
    print(json.dumps(dict(fixture_sha256=hashlib.sha256(raw).hexdigest(), replay=replay(raw), mutations=mutations(),
                          scope='equipped S115 export and declared controls; not the native physical right-action map'),indent=2,sort_keys=True))
