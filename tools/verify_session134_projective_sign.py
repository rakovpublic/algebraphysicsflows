#!/usr/bin/env python3
"""Independent exact projective-versus-signed representative check.
The Java S132 test separately ties this algebra to an actual registered A1 flag.
"""
from fractions import Fraction as F

def proj(v):
    norm=sum(x*x for x in v)
    assert norm>0
    return tuple(tuple(v[i]*v[j]/norm for j in range(len(v))) for i in range(len(v)))

def verify():
    p=(F(1),F(2));q=(F(2),F(-1));opposite=tuple(-x for x in p)
    assert p!=opposite
    assert proj(p)==proj(opposite)
    assert sum(x*y for x,y in zip(p,q))==0
    assert (opposite,q)!=(p,q)
    # a=-1, b=1, c=0 is an allowed projective-ray change, but does
    # not preserve a first-vector marking or both-vector marking.
    a,b,c=F(-1),F(1),F(0)
    assert c==0 and a!=0 and b!=0
    assert not (a==1 and c==0)
    assert not (a==b==1 and c==0)
    return proj(p),a,b,c

if __name__=='__main__':print('PASS exact signed/projective distinction',verify())
