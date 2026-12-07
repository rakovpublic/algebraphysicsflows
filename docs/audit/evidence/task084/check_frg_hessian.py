"""Independent beta/Jacobian derivation from radial/transverse Hessian resolvents.
Unlike Java's closed expressions, this expands inverse power series with dual
coefficients and then extracts the quadratic/quartic projections.
"""
from fractions import Fraction as F
import json

def plus(x,y):return (x[0]+y[0],x[1]+y[1])
def times(x,y):return (x[0]*y[0],x[0]*y[1]+x[1]*y[0])
def scale(x,a):return (x[0]*a,x[1]*a)
def inv(x):return (1/x[0],-x[1]/x[0]**2)
def beta(mu,g):
    # z=r^2; Hessian eigenvalue denominators A+g z and A+3g z.
    a=plus((F(1),F(0)),mu);out=[(F(0),F(0))]*4
    for multiplicity,factor in [(3,1),(1,3)]:
        coefficients=[inv(a)]
        for k in range(1,4):coefficients.append(scale(times(times(coefficients[-1],scale(g,factor)),inv(a)),-1))
        out=[plus(x,scale(y,multiplicity)) for x,y in zip(out,coefficients)]
    return plus(scale(out[1],2),scale(mu,-2)),plus(scale(out[2],4),scale(g,-4)),out[3]

mu,g=F(-1,3),F(2,81)
base=beta((mu,0),(g,0));assert base[0][0]==base[1][0]==0
columns=[]
for dmu,dg in [(1,0),(0,1)]:
    x=beta((mu,F(dmu)),(g,F(dg)));columns.append([x[0][1],x[1][1]])
jac=list(map(list,zip(*columns)));assert jac==[[0,-27],[F(-4,9),4]]
assert base[2][0]!=0
print(json.dumps({'method':'Radial/transverse Hessian inverse-series recursion with dual coefficients','fixed_point':[str(mu),str(g)],'projected_beta':[str(base[0][0]),str(base[1][0])],'jacobian':[[str(v) for v in row] for row in jac],'generated_r6_flow_coefficient':str(base[2][0]),'full_quartic_flow_invariant':False},indent=2))
