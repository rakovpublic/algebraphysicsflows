#!/usr/bin/env python3
"""Independent exact Weyl-character check of the *chosen* Gr_C(2,5) twists.
No native admissible twisting bundle or physical family multiplicity is inferred.
"""
from fractions import Fraction as F

def positive_twist(k):
    assert k>=0
    value=F(1)
    for i in (1,2):
        for j in (3,4,5):value*=F(k+j-i,j-i)
    assert value.denominator==1
    return value.numerator

def shifted_weight_repeated(k):
    w=(k+4,k+3,2,1,0)
    return len(w)!=len(set(w))

def verify():
    values=[positive_twist(k) for k in range(4)]
    assert values==[1,10,50,175]
    assert all(shifted_weight_repeated(-k) for k in range(1,5))
    assert len(set(values))==4 and 3 not in values
    return values

if __name__=='__main__':print('PASS: exact conditional Gr_C(2,5) twist indices',verify(),'; no native family-three claim')
