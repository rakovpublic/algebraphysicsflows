from fractions import Fraction as F
import itertools, numpy as np

# Cayley-Dickson octonions, basis e0=1
def mul(a,b):
    # a,b tuples of 8 Fractions; recursive CD: (x,y)(u,v) = (xu - conj(v)y, vx + y conj(u))
    def conj(z):
        return (z[0],) + tuple(-t for t in z[1:])
    def add(z,w): return tuple(p+q for p,q in zip(z,w))
    def sub(z,w): return tuple(p-q for p,q in zip(z,w))
    n=len(a)
    if n==1: return (a[0]*b[0],)
    h=n//2
    x,y=a[:h],a[h:]; u,v=b[:h],b[h:]
    return add(mul(x,u), tuple(-t for t in mul(conj(v),y))) + add(mul(v,x), mul(y,conj(u)))

e=[tuple(F(int(i==k)) for i in range(8)) for k in range(8)]
# check division algebra
bad=0
for i in range(8):
    for j in range(8):
        p=mul(e[i],e[j])
        if sum(1 for t in p if t!=0)!=1: bad+=1
print("basis product signed-basis failures:",bad)

# left multiplication matrices L_i on imaginary units
L=[]
for i in range(1,8):
    M=[[mul(e[i],e[j])[k] for j in range(8)] for k in range(8)]
    L.append(np.array([[float(x) for x in row] for row in M]))
# Clifford Cl(0,7): L_i L_j + L_j L_i = -2 delta_ij ?
err=max(abs(L[i]@L[j]+L[j]@L[i]+(2 if i==j else 0)*np.eye(8)).max() for i in range(7) for j in range(7))
print("Cl(0,7) anticommutator max err:",err)
# also check the product of all seven = +- I ?
P=np.eye(8)
for i in range(7): P=P@L[i]
print("prod L1..L7 proportional to I:", np.allclose(P, P[0,0]*np.eye(8)), P[0,0])
# su(3) stabiliser of e7: derivations d with d(e7)=0 -> dim 8? actually su(3) in so(7)
# so(7) acts on Im O = R^7; stabiliser of e7 is so(6)=su(4) not su(3). The su(3) is inside g2.
# g2 = derivations of O; compute Der(O) exactly by linear algebra
import sympy as sp
# Der: 64x64 matrix D with D(ab)=D(a)b+aD(b)
rows=[]
for i in range(8):
    for j in range(8):
        # basis product e_i e_j = sum_k c_k e_k
        p=mul(e[i],e[j])
        for k in range(8):
            r=[F(0)]*(8*8)
            # D(e_i e_j) = sum_l p_l D(e_l) -> coefficient of e_k: sum_l p_l D[l][k]
            for l in range(8):
                if p[l]!=0: r[l*8+k]+=p[l]
            # - D(e_i) e_j : sum_m D[i][m] e_m e_j = sum_m D[i][m] sum_k c^k_{mj} e_k
            for m in range(8):
                q=mul(e[m],e[j])
                r[i*8+m]-=q[k]
            # - e_i D(e_j)
            for m in range(8):
                q=mul(e[i],e[m])
                r[j*8+m]-=q[k]
            if any(t!=0 for t in r): rows.append(r)
M=sp.Matrix([[sp.Rational(int(t.numerator),int(t.denominator)) for t in r] for r in rows])
ns=M.nullspace()
print("dim Der(O) =",len(ns))
# su(3)_{e7} inside g2: d(e7)=0
rows2=[list(r) for r in rows]
for a in range(8):
    r=[F(0)]*64; r[a*8+7]=F(1); rows2.append([sp.Rational(int(t.numerator),int(t.denominator)) for t in r])
print("dim stabiliser of e7 in Der(O) =",sp.Matrix(rows2).nullspace().__len__())
# dimension of the centraliser of the left action L(O) in End(O): {X : X L_u = L_u X}
# L_u span is all left mults; centraliser = right multiplications R(O) => dim 8
