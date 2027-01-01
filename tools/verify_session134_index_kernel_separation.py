#!/usr/bin/env python3
"""Independent Fraction check: same traceless grading and index, kernels differ."""
from fractions import Fraction as F

def certified_sign(x):
    # The existing exact rational polynomial sign witness at the spectrum +/-2.
    return F(19,30)*x-F(1,30)*x*x*x

def verify(n):
    assert n>0 and n%2==0
    gamma=[1 if i%2==0 else -1 for i in range(n)]
    assert sum(gamma)==0
    results=[]
    for sign in (-1,+1):
        h=[sign*2*g for g in gamma]
        eps=[certified_sign(F(x)) for x in h]
        assert all(e*e==1 for e in eps)
        a=F(3,2)
        d=[(1+g*e)/a for g,e in zip(gamma,eps)]
        zero=[g for g,x in zip(gamma,d) if x==0]
        results.append((sum(zero),len(zero),zero.count(+1),zero.count(-1)))
    assert results[0] == (0,n,n//2,n//2)
    assert results[1] == (0,0,0,0)
    return results

if __name__=='__main__':
    for n in (2,4,8,12):print('PASS',n,verify(n))
