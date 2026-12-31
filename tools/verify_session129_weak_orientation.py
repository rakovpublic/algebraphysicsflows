#!/usr/bin/env python3
"""Independent exact tests for supplied S115 weak actions and S112 orientations."""
import argparse
import json
from itertools import product
from pathlib import Path
from verify_session128 import Q, O, Z, add, conj, div, mul, neg
from verify_session129_equipped_dual import bar, eye, inverse, matrix, mm, mt


def sumq(xs):
    result = Z
    for x in xs:
        result = add(result, x)
    return result


def plus(x, y):
    return tuple(tuple(add(v, w) for v, w in zip(a, b, strict=True)) for a, b in zip(x, y, strict=True))


def scale(s, x):
    return tuple(tuple(mul(s, z) for z in row) for row in x)


def bracket(x, y):
    return plus(mm(x, y), scale(neg(O), mm(y, x)))


def coefficients(basis, target):
    def dot(a, b):
        return (sum(x[0]*y[0]+x[1]*y[1] for r,s in zip(a,b) for x,y in zip(r,s)), Q(0))
    gram = tuple(tuple(dot(a,b) for b in basis) for a in basis)
    col = tuple((dot(a,target),) for a in basis)
    return [c[0] for c in mm(inverse(gram),col)]


def linear(cs, xs):
    return tuple(tuple(sumq(mul(c, x[i][j]) for c,x in zip(cs,xs,strict=True))
                       for j in range(len(xs[0][0]))) for i in range(len(xs[0])))


def weak(rows):
    prior = None
    triples = transport = 0
    assert len(rows)==3
    for row in rows:
        w,l,r,g = ([matrix(x) for x in row[k]] for k in ('small','left','opposite','fixed'))
        a,b,j,p=(matrix(row[k]) for k in ('leftSupport','rightSupport','J','P'))
        jinv=inverse(j)
        real=lambda x:mm(mm(j,bar(x)),jinv)
        def zero(x):return not any(z!=Z for y in x for z in y)
        assert len(w)==len(l)==len(r)==len(g)>0
        assert mm(a,a)==a and mm(b,b)==b and zero(mm(a,b)) and zero(mm(b,a)) and real(a)==b
        for i,x in enumerate(l):
            y=r[i]
            assert not zero(x) and not zero(y) and mm(a,x)==x and mm(b,y)==y
            assert real(x)==scale(neg(O),y)
            assert g[i]==plus(x,real(x)) and real(g[i])==g[i]
            assert real(plus(x,y))!=plus(x,y)
            for k in range(len(w)):
                raw=bracket(w[i],w[k]);cs=coefficients(w,raw)
                assert linear(cs,w)==raw and all(c[1]==0 for c in cs)
                assert zero(mm(x,r[k])) and zero(mm(y,l[k]))
                assert bracket(x,l[k])==linear(cs,l)
                assert bracket(y,r[k])==scale(neg(O),linear(cs,r))
                assert bracket(g[i],g[k])==linear(cs,g)
                triples+=1
            if prior:
                l0,r0=prior
                assert mm(l[i],p)==mm(p,l0[i]) and mm(r[i],p)==mm(p,r0[i])
                transport+=1
        prior=(l,r)
    return dict(equipped_endpoints=len(rows), bracket_label_pairs=triples, ordered_transport_label_pairs=transport,
                wrong_J_fixed_sum_rejected=True)


def orientation(data):
    row=data['evidence']['orientation']; j,k,h,p=(matrix(row[n]) for n in ('plus','minus','metric','phase'))
    eps=matrix(data['quaternion_candidate']['epsilon']); assert mm(h,j)==eps
    assert k==scale(neg(O),j) and mm(j,bar(j))==mm(k,bar(k)) and j!=k
    assert mm(mm(mt(bar(p)),h),p)==h and mm(p,j)==mm(k,bar(p))
    assert sumq((mul(p[0][0],p[1][1]),neg(mul(p[0][1],p[1][0]))))==neg(O)
    def fixed(x,j):return mm(x,j)==mm(j,bar(x))
    controls=0
    for x in map(matrix,row['probes']):
        assert fixed(x,j)==fixed(x,k)==fixed(x,scale((Q(2),Q(1)),j))
        controls+=not fixed(x,j)
    assert controls>0
    for x in map(matrix,data['quaternion_candidate']['basis']):
        a=tuple(r[:2] for r in x[:2]);assert fixed(a,j) and fixed(a,k)
    # On the underlying real 4-plane with an adapted complex basis, the
    # identity fails although real coordinate conjugation has determinant +1.
    j4=tuple(tuple({(0,1):neg(O),(1,0):O,(2,3):neg(O),(3,2):O}.get((i,k),Z) for k in range(4)) for i in range(4))
    c4=tuple(tuple((O if i%2==0 else neg(O)) if i==k else Z for k in range(4)) for i in range(4))
    assert mm(c4,j4)==scale(neg(O),mm(j4,c4)) and j4!=scale(neg(O),j4)
    assert mul(mul(c4[0][0],c4[1][1]),mul(c4[2][2],c4[3][3]))==O
    return dict(rejected_noncommuting_probes=controls,both_sections_verified=True,determinant_minus_one_equivalence=True,
                real_four_plane_identity_rejected=True, declared_conjugation_orientation_preserving=True)


def sections(data):
    def det(u):return add(mul(u[0][0],u[1][1]),neg(mul(u[0][1],u[1][0])))
    previous=None
    assert len(data)==2
    for row in data:
        u,a,b=(matrix(row[key]) for key in ('U','before','after'))
        s,t=matrix(row['sections'])[0]
        assert det(u)!=Z and div(s,conj(det(u)))==t
        assert mm(b,bar(u))==mm(u,a)
        assert mm(scale(neg(O),b),bar(u))!=mm(u,a)
        if previous:
            v,s0,t0,first,mid=previous
            assert t0==s and mid==a
            uv=mm(u,v)
            assert t==div(s0,conj(det(uv))) and mm(b,bar(uv))==mm(uv,first)
        previous=u,s,t,a,b
    return dict(actual_preceding_E_arrows=2, ordered_composite=True, wrong_target_sign_rejected=True)


def selection_margin():
    categories={'strict':0,'tie':0,'reversal':0}
    for gaps in product((Q(1,2),Q(1),Q(2)),repeat=2):
        occupancy=(Q(0),*gaps)
        for bounds in product((Q(0),Q(1,2),Q(1)),repeat=3):
            lowest_margin=min(g-bounds[0]-bounds[j] for j,g in enumerate(gaps,1))
            sets=[]
            for signed in product((-1,1),repeat=3):
                lengths=[3+u+sign*e for u,sign,e in zip(occupancy,signed,bounds)]
                values=[sum(2/ell for j,ell in enumerate(lengths) if j!=i) for i in range(3)]
                sets.append(tuple(i for i,v in enumerate(values) if v==min(values)))
            assert all(a==(0,) for a in sets)==(lowest_margin>0)
            categories['strict' if lowest_margin>0 else 'tie' if lowest_margin==0 else 'reversal']+=1
    assert all(categories.values())
    l=(Q(1),Q(2),Q(5)); plain=[]; normalized=[]
    for i in range(3):
        x,y=(q for j,q in enumerate(l) if j!=i)
        area,volume=2*(x+y),x*y
        plain.append(area/volume); normalized.append(area**2/volume)
    assert plain.index(min(plain))==0 and normalized.index(min(normalized))==2
    return dict(categories,exact_positive_trend_not_sufficient_for_normalized_score=True)


def markings(row):
    s1,s2=(matrix(row[k]) for k in ('S1','S2'))
    assert mm(s2,s1)!=mm(s1,s2)
    all_marks=[matrix(a) for a in row['marks']]; assert len(all_marks)==3
    reversed_order_rejections=0
    for triplet in all_marks:
        p,q,r=(mt((v,)) for v in triplet)
        assert mm(s1,p)==q and mm(s2,q)==r and mm(mm(s2,s1),p)==r
        reversed_order_rejections+=mm(mm(s1,s2),p)!=r
    for first,raw,orth in zip(*all_marks,strict=True):
        coefficient=div(sumq(mul(conj(x),y) for x,y in zip(first,raw,strict=True)),sumq(mul(conj(x),x) for x in first))
        assert tuple(add(y,neg(mul(coefficient,x))) for x,y in zip(first,raw,strict=True))==orth
    return {'mark_representatives':len(all_marks),'ordered_spin_steps':2,'wrong_order_on_mark_rejections':reversed_order_rejections}


def marking_loop():
    edges=(O,O,neg(O)); gauges=(O,(Q(0),Q(1)),neg(O))
    relative=[mul(a,div(gauges[i],gauges[(i+1)%len(gauges)])) for i,a in enumerate(edges)]
    assert mul(relative[0],mul(relative[1],relative[2]))==neg(O)
    p=((O,),(Z,)); q=((O,),(O,)); hol=scale(neg(O),eye(2))
    assert mm(hol,p)==scale(neg(O),p) and mm(hol,q)==scale(neg(O),q)
    assert mm(hol,p)!=p and mm(hol,q)!=q
    return {'projective_loop_admits_marks_but_not_vectors':True,'linear_vertex_phase_cannot_remove_loop_sign':True}


def terminal_fibre():
    # The pairs are declared histories (selected axis, terminal sign).
    axis_only={(0,1),(0,-1)}
    sign_only={(0,1),(1,1)}
    assert {(axis,-sign) for axis,sign in axis_only}==axis_only
    assert len({axis for axis,sign in axis_only})==1 and len({sign for axis,sign in axis_only})==2
    assert len({axis for axis,sign in sign_only})==2 and len({sign for axis,sign in sign_only})==1
    return {'unique_axis_does_not_force_sign':True,'unique_sign_does_not_force_axis':True}


if __name__=='__main__':
    ap=argparse.ArgumentParser();ap.add_argument('--weak',type=Path);ap.add_argument('--orientation',type=Path);ap.add_argument('--sections',type=Path);ap.add_argument('--markings',type=Path);args=ap.parse_args()
    result={key:fn(json.loads(path.read_text())) for key,path,fn in [('weak',args.weak,weak),('orientation',args.orientation,orientation),('sections',args.sections,sections),('markings',args.markings,markings)] if path}
    result['declared_selection_margin']=selection_margin()
    result['declared_terminal_fibre']=terminal_fibre()
    result['declared_marking_loop']=marking_loop()
    print(json.dumps(result,indent=2))
