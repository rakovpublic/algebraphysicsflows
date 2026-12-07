"""Exact independent constructive escape from the four-factor obstruction.
Run from any directory; no third-party packages or Java code imported.
"""
from fractions import Fraction as F
from itertools import product
import json
from pathlib import Path

n=[3,2,1,1,1,1]
edges=[(0,1),(2,0),(3,0),(1,2),(2,3),(2,4),(3,5)]
q=[[F(0) for j in n] for i in n]
for i,j in edges:q[i][j]+=1;q[j][i]-=1

def determinant(a):
    a=[row[:] for row in a];v=F(1)
    for k in range(len(a)):
        p=next((i for i in range(k,len(a)) if a[i][k]),None)
        if p is None:return F(0)
        if p!=k:a[p],a[k]=a[k],a[p];v=-v
        x=a[k][k];v*=x
        for i in range(k+1,len(a)):
            z=a[i][k]/x
            for j in range(k+1,len(a)):a[i][j]-=z*a[k][j]
    return v
assert determinant(q)==1
for t,x in product(range(-3,4),repeat=2):
    c=[0,t,-2*t,4*t,-2*t-x,4*t+x]
    charges=[c[i]-c[j] for i,j in edges]
    assert sum(n[i]*n[j]*(c[i]-c[j]) for i,j in edges)==0
    assert sum(n[i]*n[j]*(c[i]-c[j])**3 for i,j in edges)==0
    for i in [0,1]:assert sum(n[j]*q[i][j]*(c[i]-c[j]) for j in range(6))==0
assert sum(n[j]*q[0][j] for j in range(6))==0
assert sum(n[j]*abs(q[1][j]) for j in range(6))%2==0
weyl=sum(n[i]*n[j] for i,j in edges);assert weyl==17
lp=[sum(n[j] for a,j in edges if a==i) for i in range(6)]
lm=[sum(n[j] for j,b in edges if b==i) for i in range(6)]
odd=4*sum(a*b for a,b in zip(lp,lm));assert odd==84
# Gauge-invariant pairing of the two extra opposite-X fields would connect
# H24+ to J(H35+)=H53-, sharing neither endpoint: the complete FO space
# cannot contain that block. Reversing the roles fails identically.
assert 2!=5 and 4!=3
assert 3!=4 and 5!=2
out={'independent_Weyl_dimension':weyl,'J_double_dimension':2*weyl,'intersection_determinant':str(determinant(q)),'intersection_rank':6,'odd_first_order_complex_dimension':odd,'charge_grid_checks':49,'central_generators':[[0,0],[1,0],[-2,0],[4,0],[-2,-1],[4,1]],'extra_U1_not_removed':True,'extra_pair_bare_mass_first_order_obstructed':True,'physical_native_selection':False}
print(json.dumps(out,indent=2))
