#!/usr/bin/env python3
"""Exact stabilizer obstruction after unique declared occupancy selection."""
from fractions import Fraction as Q
from itertools import product

def f(y):return 12*(y-Q(1,2))**2-1

def check(lengths,axis_a=0,axis_b=1):
    n=len(lengths)
    assert n>=2 and all(x>0 for x in lengths)
    eps=Q(1,4)
    # Minus profile: normalized strictly positive, var(a)=1/12-eps/15.
    moments=[x*x*(Q(1,12)-eps/Q(15) if i==axis_a else Q(1,12))
             for i,x in enumerate(lengths)]
    assert moments[axis_a]<min(moments[i] for i in range(n) if i!=axis_a)
    linear=[-1 if i in (axis_a,axis_b) else 1 for i in range(n)]
    determinant=1
    for sign in linear:determinant*=sign
    assert determinant==1 and linear[axis_a]==-1
    # Quadratic identity follows from any three distinct exact points;
    # additional points check the implemented finite representative.
    for y in (Q(0),Q(1,5),Q(1,4),Q(1,2),Q(3,4),Q(1)):
        assert f(1-y)==f(y) and 1-eps*f(y)>0
    for sample in product((Q(0),Q(1,4),Q(1,2),Q(3,4),Q(1)), repeat=n):
        x=[sample[i]*lengths[i] for i in range(n)]
        reflected=[lengths[i]-x[i] if linear[i]<0 else x[i] for i in range(n)]
        assert Q(1)-eps*f(reflected[axis_a]/lengths[axis_a])==Q(1)-eps*f(x[axis_a]/lengths[axis_a])
        assert all(0<=reflected[i]<=lengths[i] for i in range(n))
    return n

if __name__=='__main__':
    print('PASS oriented-box density double-reflection in dimensions:',
          [check(tuple([Q(1),Q(1)]+[Q(2+i) for i in range(n-2)])) for n in range(2,6)])
