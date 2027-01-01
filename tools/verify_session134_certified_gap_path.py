#!/usr/bin/env python3
"""Independent Fraction Neumann certificate for nonconstant overlap path."""
from fractions import Fraction as F
from verify_session134_source_bianchi import I,mul,prod,inv

def sub(a,b):return tuple(tuple(a[i][j]-b[i][j] for j in range(2)) for i in range(2))
def add(a,b):return tuple(tuple(a[i][j]+b[i][j] for j in range(2)) for i in range(2))
def scale(a,c):return tuple(tuple(c*a[i][j] for j in range(2)) for i in range(2))
def trans(a):return tuple(tuple(a[j][i] for j in range(2)) for i in range(2))
def norm(a):return max(sum(abs(x) for x in row) for row in a)
def poly(a):return sub(scale(a,F(19,30)),scale(prod(a,a,a),F(1,30)))

def verify():
    g=((F(1),F(0)),(F(0),F(-1)))
    h0=scale(g,F(2))
    u=((F(99,101),F(20,101)),(F(-20,101),F(99,101)))
    assert prod(trans(u),u)==I
    h1=prod(u,h0,trans(u))
    assert h1!=h0 and h1[0][1]!=0
    e0,e1=poly(h0),poly(h1)
    assert prod(e0,e0)==prod(e1,e1)==I
    assert prod(h0,e0)==scale(I,F(2))
    assert prod(h1,e1)==scale(I,F(2))
    delta=norm(prod(inv(h0),sub(h1,h0)))
    assert 0<delta<1
    uniform=(1-delta)/norm(inv(h0))
    assert uniform>0
    assert (e0[0][0]+e0[1][1])==(e1[0][0]+e1[1][1])==0
    for t in (F(0),F(1,8),F(1,3),F(1,2),F(3,4),F(1)):
        ht=add(h0,scale(sub(h1,h0),t))
        determinant=ht[0][0]*ht[1][1]-ht[0][1]*ht[1][0]
        assert determinant<0
    # Equal-index endpoints with reversed kernel signs do NOT pass bound.
    assert norm(prod(inv(h0),sub(scale(h0,F(-1)),h0)))==2
    return delta,uniform

if __name__=='__main__':print('PASS exact nonconstant same-source path, delta and uniform gap:',verify())
