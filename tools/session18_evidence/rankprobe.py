import sys; sys.argv=['x']
exec(open('foliated.py').read().split("def nullspace")[0])
from fractions import Fraction as F
def rank(rows,ncols):
    M=[[F(x) for x in r] for r in rows]; r=0
    for c in range(ncols):
        p=next((i for i in range(r,len(M)) if M[i][c]!=0),None)
        if p is None: continue
        M[r],M[p]=M[p],M[r]
        for i in range(r+1,len(M)):
            if M[i][c]!=0:
                f=M[i][c]/M[r][c]; M[i]=[x-f*y for x,y in zip(M[i],M[r])]
        r+=1
    return r
for d in range(2,15):
    T=types(d); ix={t:i for i,t in enumerate(T)}
    def rows(moves): return [[ (1 if dim(t)%2==0 else -1)*dl.get(t,0) for t in T] for _,dl in moves]
    cm=rows(cone_moves(d)); tm=rows(timelike_moves(d))
    rc,rt,ra=rank(cm,len(T)),rank(tm,len(T)),rank(cm+tm,len(T))
    print(d,len(T),len(cm),len(tm),'rank cone',rc,'rank TL',rt,'rank all',ra,'floor',d*d//4, 'cone+TL-all',rc+rt-ra,flush=True)
