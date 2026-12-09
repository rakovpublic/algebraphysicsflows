from fractions import Fraction as F
import itertools, numpy as np
from sympy import Matrix, Rational, nsimplify

# ---------- 1. SM one-generation content as A = M3 + M2 + C module ----------
# sectors: name, colour rep (1,3,3b), weak rep (1,2), hypercharge (x6 integer)
sectors=[("Q",3,2,1),("u",3,-1,1,-4),("d",3,-1,1,2),("L",1,2,-3),("e",1,1,6),("nu",1,1,0)]
# simpler explicit list of (name, colour dim, weak dim, 6Y)
S=[("Q",3,2,1),("u",3,1,-4),("d",3,1,2),("L",1,2,-3),("e",1,1,6),("nu",1,1,0)]
# colour: 3 = fundamental, 3b = conjugate (label -3), 1 = singlet
def cdim(c): return 3 if abs(c)==3 else 1
# complex dims
dims=[cdim(c)*w for (_,c,w,y) in S]
print("sector dims",dims,"total",sum(dims))
# charges on the 16 basis, with colour multiplicity
charges=[]
for (n,c,w,y) in S:
    for k in range(cdim(c)):
        for a in range(w):
            charges.append((n,k,a,F(y,6)))
print("charge multiset:", sorted(set((q[0],q[3]) for q in charges)))
# anomaly coefficients: sum y, sum y^3, sum y * (su2 index), sum y * (su3 index)
# su2 quadratic index: 1/2 for doublet, 0 for singlet ; su3 index: 1/2 for 3/3b, 0 for singlet
def su2idx(w): return F(1,2) if w==2 else F(0)
def su3idx(c): return F(1,2) if abs(c)==3 else F(0)
A1=sum(F(y,6) for (_,c,w,y) in S for _ in range(cdim(c)*w))
A3=sum(F(y,6)**3 for (_,c,w,y) in S for _ in range(cdim(c)*w))
A2=sum(F(y,6)*su2idx(w) for (_,c,w,y) in S for _ in range(cdim(c)*w))
A3c=sum(F(y,6)*su3idx(c) for (_,c,w,y) in S for _ in range(cdim(c)*w))
print("anomalies (grav, U1^3, U1-SU2^2, U1-SU3^2):",A1,A3,A2,A3c)

# ---------- 2. general (Q,a,b) family and the three planes ----------
# charges: Q=Q, L=-3Q, u=Q+a, d=Q-a, nu=-3Q+b, e=-3Q-b  (per sector, color mult 3 for Q,u,d)
def y6(Q,a,b,n):
    return {"Q":Q,"L":-3*Q,"u":Q+a,"d":Q-a,"nu":-3*Q+b,"e":-3*Q-b}[n]
def anomalies(Q,a,b):
    s1=s3=s2=s3c=F(0)
    for (n,c,w,y) in S:
        yy=y6(Q,a,b,n); m=cdim(c)*w
        s1+=m*yy; s3+=m*yy**3; s2+=cdim(c)*yy*su2idx(w); s3c+=w*yy*su3idx(c)
    return s1,s3,s2,s3c
import sympy as sp
Q,a,b=sp.symbols('Q a b')
expr=0
for (n,c,w,y) in S:
    yy=sp.Integer(3) if False else None
yy=lambda n: {"Q":Q,"L":-3*Q,"u":Q+a,"d":Q-a,"nu":-3*Q+b,"e":-3*Q-b}[n]
cub=sum(3*yy(n)**3 for (n,c,w,y) in S if abs(c)==3)+sum(yy(n)**3 for (n,c,w,y) in S if abs(c)==1)
lin=sum(3*yy(n) for (n,c,w,y) in S if abs(c)==3)+sum(yy(n) for (n,c,w,y) in S if abs(c)==1)
print("linear:",sp.factor(lin)); print("cubic:",sp.factor(cub))
# solve anomaly variety: lin=0, cub=0
sol=sp.solve([lin,cub],[Q,a,b],dict=True)
print("solutions:",sol)

# ---------- 3. Z6 kernel of the global form ----------
# element (omega^k, s in {0,1} center of SU2, theta=2pi q/6) acting on (triality t, doublet?, 6Y)
import cmath
def acts(k,s,q,n):
    c,w,y=[(cc,ww,yy) for (nn,cc,ww,yy) in S if nn==n][0]
    t={"Q":1,"u":-1,"d":-1,"L":0,"e":0,"nu":0}[n]
    ph=cmath.exp(2j*cmath.pi*(k/3 + s/2 + q*y/6/6*6/6))
    # careful: U(1) element of order 6 in Y'=6Y normalization: exp(2pi i q * Y'/6) = exp(2pi i q*6Y/6)= exp(2pi i q Y)
    ph=cmath.exp(2j*cmath.pi*(k/3 + s/2 + q*y/6))
    return ph
# find all (k,s,q) in Z3 x Z2 x Z6 acting trivially on all sectors
ker=[]
for k in range(3):
    for s in range(2):
        for q in range(6):
            if all(abs(acts(k,s,q,n)-1)<1e-9 for n in ["Q","u","d","L","e","nu"]): ker.append((k,s,q))
print("kernel elements (k,s,q):",ker)
print("order of the kernel:",len(ker))
# generator check
print("acts of (1,1,1):",[round(acts(1,1,1,n).real,6) for n in ["Q","u","d","L","e","nu"]])
