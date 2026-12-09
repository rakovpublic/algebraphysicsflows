from math import gcd
from fractions import Fraction as F
SEC_COL=[1,0,1,1,0,0]; SEC_DBL=[1,1,0,0,0,0]
y=[F(1,6),F(-1,2),F(2,3),F(-1,3),F(0),F(-1)]
def order(present):
    D=1
    for s in range(6):
        if present[s]: D=D//gcd(D,y[s].denominator)*y[s].denominator
    yi=[y[s]*D for s in range(6)]
    g=0
    for s in range(6):
        if present[s]: g=gcd(g,abs(int(yi[s])))
    if g==0: g=1
    cnt=0
    for k in range(3):
        for l in range(2):
            for j in range(6):
                ok=True
                for s in range(6):
                    if present[s]:
                        ph=F(k*SEC_COL[s],3)+F(l*SEC_DBL[s],2)+F(j*int(yi[s])//g,6)
                        if ph.denominator!=1: ok=False
                if ok: cnt+=1
    return cnt
allp=[True]*6
print("all",order(allp))
for s,name in enumerate(["Q","L","u","d","nu","e"]):
    p=allp.copy(); p[s]=False; print("without",name,order(p))
p=[True,True,False,False,False,False]; print("only Q,L",order(p))
p=[False,False,False,False,True,False]; print("only nu",order(p))
p=[False,False,False,False,False,True]; print("only e",order(p))
