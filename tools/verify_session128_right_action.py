#!/usr/bin/env python3
"""Exact T15750 controls; no native event, marking, or equipped parent is inferred."""
import json
from fractions import Fraction as Q
from pathlib import Path

from verify_session128 import I, O, Z, add, conj, inv, mm, mt, neg


def block_diag(a, b):
    return tuple(r+(Z,Z) for r in a) + tuple((Z,Z)+r for r in b)


def bar(a):
    return tuple(tuple(conj(z) for z in r) for r in a)


def prod4(a, b):
    # Four by four product as a sum of two 2x2 products, over Q(i).
    def block(m, i, j):
        return tuple(r[j:j+2] for r in m[i:i+2])
    def cell(i,j):
        x=mm(block(a,i,0),block(b,0,j))
        y=mm(block(a,i,2),block(b,2,j))
        return tuple(tuple(add(x[r][c],y[r][c]) for c in range(2)) for r in range(2))
    return tuple(l+r for i in (0,2) for l,r in zip(cell(i,0),cell(i,2)))


def controls():
    src = (
        ((I, O), (Z, O)),
        ((O, Z), (I, I)),
        (((Q(1, 2), Q(2, 3)), O), (Z, I)),
    )
    p = ((O, I), (O, O))
    q = ((I, Z), (O, O))
    ident = ((O,Z), (Z,O))
    f = mt(inv(p))
    assert mt(inv(f)) == p
    intertwiners = swap_checks = wrong_map = wrong_block = 0
    for a in src:
        b = mm(mm(p,a),inv(p))
        assert mm(b,p) == mm(p,a)
        assert mm(mt(b),f) == mm(f,mt(a))
        wrong_map += mm(mt(b),p) != mm(p,mt(a))
        wrong_block += mm(mt(a),f) != mm(f,mt(a))
        m=block_diag(a,b)
        for eps in (O,neg(O)):
            j=((Z,Z,O,Z), (Z,Z,Z,O), (eps,Z,Z,Z), (Z,eps,Z,Z))
            ji=((Z,Z,eps,Z), (Z,Z,Z,eps), (O,Z,Z,Z), (Z,O,Z,Z))
            adjoint=mt(bar(m))
            assert prod4(j,ji)==block_diag(ident,ident)
            assert prod4(prod4(j,bar(adjoint)),ji)==block_diag(mt(b),mt(a))
            swap_checks += 1
        assert mt(inv(mm(q,p))) == mm(mt(inv(q)),f)
        intertwiners += 1
    a,b=src[:2]
    assert mt(mm(a,b)) == mm(mt(b),mt(a)) != mm(mt(a),mt(b))
    assert wrong_map > 0 and wrong_block > 0
    zero = ((Z,Z), (Z,Z))
    matrix_factor = ((Z,O), (Z,Z))
    assert mm(zero,p) == zero != mm(p,matrix_factor)
    central_src, central_tgt = ((I,Z), (Z,I)), ((neg(I),Z), (Z,neg(I)))
    assert mm(central_tgt,p) != mm(p,central_src)
    return dict(dual_intertwining_and_composition=intertwiners, paired_sector_and_KO_sign=swap_checks,
                wrong_primal_intertwiner_rejected=wrong_map, wrong_sector_rejected=wrong_block,
                wrong_order_rejected=1, killed_factor_mutation=1, opposite_central_character_mutation=1)


if __name__ == '__main__':
    base=Path(__file__).resolve().parents[1]
    ledger=json.loads((base/'docs/audit/session120/SESSION120_TASK_LEDGER.json').read_bytes())
    row=ledger['initial_obligations'][2004]
    assert (row['id'],row['clause']['clause'],row['full_actual_source_obligation_discharged']) == ('T13544','I',False)
    print(json.dumps(dict(source_pointer='/initial_obligations/2004',id=row['id'],
                          scope='supplied conditional endpoint map only; no native closure',
                          controls=controls()),indent=2,sort_keys=True))
