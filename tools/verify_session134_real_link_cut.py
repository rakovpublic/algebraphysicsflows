#!/usr/bin/env python3
"""Exact compatible-real-structure cut for two supplied S122 link choices.
The focused Java test separately binds both to the registered actual source.
"""
from dataclasses import dataclass
from fractions import Fraction as F

@dataclass(frozen=True)
class Q:
    r:F
    i:F
    def __add__(self,o):return Q(self.r+o.r,self.i+o.i)
    def __radd__(self,o):return self if o==0 else self.__add__(o)
    def __neg__(self):return Q(-self.r,-self.i)
    def __sub__(self,o):return self+-o
    def __mul__(self,o):
        if isinstance(o,int):return Q(self.r*o,self.i*o)
        return Q(self.r*o.r-self.i*o.i,self.r*o.i+self.i*o.r)
    def __rmul__(self,o):return self*o
    def conjugate(self):return Q(self.r,-self.i)

z=Q(F(0),F(0));one=Q(F(1),F(0));minus=-one;imag=Q(F(0),F(1))
def diag(a,b):return ((a,z),(z,b))
def mul(a,b):return tuple(tuple(sum(a[i][k]*b[k][j] for k in range(2)) for j in range(2)) for i in range(2))
def dagger(a):return tuple(tuple(a[j][i].conjugate() for j in range(2)) for i in range(2))
def conjugate(a):return tuple(tuple(x.conjugate() for x in row) for row in a)
def sub(a,b):return tuple(tuple(a[i][j]-b[i][j] for j in range(2)) for i in range(2))

def verify():
    g=m=diag(one,one);gamma=diag(one,minus)
    u_real=diag(minus,one);u_complex=diag(imag,one)
    for u in (u_real,u_complex):
        assert mul(dagger(u),mul(g,u))==g
        assert mul(gamma,u)==mul(u,gamma)
        assert mul(dagger(m),mul(g,m))==conjugate(g)
    zero=diag(z,z)
    assert sub(mul(u_real,m),mul(m,conjugate(u_real)))==zero
    assert sub(mul(u_complex,m),mul(m,conjugate(u_complex)))==diag(2*imag,z)
    return 'same positive G, grading and real J; different compatible-link defect'

if __name__=='__main__':print('PASS:',verify())
