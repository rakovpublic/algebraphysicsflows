from fractions import Fraction as F
import itertools, cmath
S=[("Q",3,2,1),("u",-3,1,-4),("d",-3,1,2),("L",1,2,-3),("e",1,1,6),("nu",1,1,0)]
def tri(c): return 1 if c==3 else (-1 if c==-3 else 0)
def weak(w): return 1 if w==2 else 0
# element (k,s,q): phase exp(2pi i [k*t/3 + s*weak/2 + q*(6Y)/6])
def ph(k,s,q,n):
    c,w,y=[(cc,ww,yy) for (nn,cc,ww,yy) in S if nn==n][0]
    return cmath.exp(2j*cmath.pi*(k*tri(c)/3 + s*weak(w)/2 + q*y/6))
ker=[(k,s,q) for k in range(3) for s in range(2) for q in range(6) if all(abs(ph(k,s,q,n)-1)<1e-9 for n in [x[0] for x in S])]
print("kernel:",ker)
# if empty, try q in range(12) (Y'=6Y but U(1) period 12?)
ker2=[(k,s,q) for k in range(3) for s in range(2) for q in range(12) if all(abs(ph(k,s,q,n)-1)<1e-9 for n in [x[0] for x in S])]
print("kernel q<12:",ker2)
# all elements that act as a scalar (not necessarily 1) on every sector
for k in range(3):
  for s in range(2):
    for q in range(6):
      vals=[ph(k,s,q,n) for n in [x[0] for x in S]]
      if len(set(round(v.real,9) for v in vals))==1 and len(set(round(v.imag,9) for v in vals))==1:
        print("scalar action",(k,s,q),vals[0])
