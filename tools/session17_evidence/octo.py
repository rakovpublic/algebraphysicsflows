"""Task180/173: exact octonion checks (Fano convention (1,2,4),(2,3,5),(3,4,6),(4,5,7),(5,6,1),(6,7,2),(7,1,3))."""
from fractions import Fraction as Fr
import random
LINES=[(1,2,4),(2,3,5),(3,4,6),(4,5,7),(5,6,1),(6,7,2),(7,1,3)]
M={}
for i in range(8): M[(0,i)]=(1,i); M[(i,0)]=(1,i)
for i in range(1,8): M[(i,i)]=(-1,0)
for a,b,c in LINES:
    for x,y,z in ((a,b,c),(b,c,a),(c,a,b)): M[(x,y)]=(1,z); M[(y,x)]=(-1,z)
def mul(x,y):
    r=[Fr(0)]*8
    for i in range(8):
        if x[i]==0: continue
        for j in range(8):
            if y[j]==0: continue
            s,k=M[(i,j)]; r[k]+=s*x[i]*y[j]
    return r
def L(a): return [[mul(a,[Fr(int(i==j)) for i in range(8)])[k] for j in range(8)] for k in range(8)]
def mm(A,B): return [[sum(A[i][t]*B[t][j] for t in range(8)) for j in range(8)] for i in range(8)]
def tr(A): return sum(A[i][i] for i in range(8))
rng=random.Random(1)
def rnd(): return [Fr(rng.randint(-4,4),rng.randint(1,3)) for _ in range(8)]
if __name__=='__main__':
    a,b=rnd(),rnd(); assert mul(a,mul(a,b))==mul(mul(a,a),b)
    print("Task180: tr(L_a L_b) - 8 Re(ab); tr(L_a L_b L_c) - 8 Re((ab)c); compare with Re(a'(b'c')) of imaginary parts")
    for t in range(6):
        a,b,c=rnd(),rnd(),rnd()
        d2=tr(mm(L(a),L(b)))-8*mul(a,b)[0]
        d3=tr(mm(mm(L(a),L(b)),L(c)))-8*mul(mul(a,b),c)[0]
        ai,bi,ci=[Fr(0)]+a[1:],[Fr(0)]+b[1:],[Fr(0)]+c[1:]
        r=mul(mul(ai,bi),ci)[0]
        print(f"  d2={d2}  d3={d3}  Re(a'b'c')={r}  d3/Re={d3/r if r else 'n/a'}")
