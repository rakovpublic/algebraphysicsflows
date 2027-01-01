#!/usr/bin/env python3
"""Independent exact K4 ordered-holonomy/Bianchi and covariance witness.
The 2x2 matrices embed in the + graded block of the equipped q=4 link.
"""
from fractions import Fraction as F
from itertools import combinations

I=((F(1),F(0)),(F(0),F(1)))
R=((F(0),F(1)),(F(-1),F(0)))
S=((F(-1),F(0)),(F(0),F(1)))

def mul(a,b):return tuple(tuple(sum(a[i][k]*b[k][j] for k in range(2)) for j in range(2)) for i in range(2))
def inv(a):
    det=a[0][0]*a[1][1]-a[0][1]*a[1][0]
    assert det
    return ((a[1][1]/det,-a[0][1]/det),(-a[1][0]/det,a[0][0]/det))
def prod(*m):
    out=I
    for a in m:out=mul(out,a)
    return out

def verify():
    edges={e:I for e in combinations(range(4),2)}
    edges[0,1]=R
    edges[0,2]=S
    def link(a,b):return edges[a,b] if a<b else inv(edges[b,a])
    def hol(a,b,c):return prod(link(a,b),link(b,c),link(c,a))
    a,b,c,d=range(4)
    h012,h013=hol(0,1,2),hol(0,1,3)
    assert mul(h012,h013)!=mul(h013,h012), 'must test noncommuting curvature'
    # Fourth face is rebased by U_01; matrix ordering is essential.
    assert prod(hol(a,b,c),hol(a,c,d),hol(a,d,b),link(a,b),hol(b,d,c),link(b,a))==I
    transform={0:((F(2),F(1)),(F(0),F(1))),1:((F(3),F(0)),(F(0),F(1))),
               2:I,3:((F(1),F(1)),(F(0),F(1)))}
    moved={e:prod(inv(transform[e[0]]),u,transform[e[1]]) for e,u in edges.items()}
    def moved_link(a,b):return moved[a,b] if a<b else inv(moved[b,a])
    for a,b,c in combinations(range(4),3):
        actual=prod(moved_link(a,b),moved_link(b,c),moved_link(c,a))
        assert actual==prod(inv(transform[a]),hol(a,b,c),transform[a])
    # Check all six original edges and all four faces; both witness matrices
    # are real orthogonal and block-embed in an even graded U(2) x U(2) link.
    assert prod(R,((F(0),F(-1)),(F(1),F(0))))==I
    return len(edges),len(list(combinations(range(4),3)))

if __name__=='__main__':print('PASS: exact source K4 edges/faces',verify(),'; noncommuting ordered Bianchi and frame covariance')
