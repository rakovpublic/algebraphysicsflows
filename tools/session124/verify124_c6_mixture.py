#!/usr/bin/env python3
"""Rebuild S90 comparator moments from raw lattice coordinates using boundary integrals."""
import argparse
from fractions import Fraction as F
from itertools import combinations
import hashlib
import json
from pathlib import Path
import re

ROOT = Path(__file__).resolve().parents[2]
SOURCE = ROOT / 'groupimp/src/main/java/mathematics/jordan/Session90Update.java'


def wedge(p,q):
    return p[0]*q[1]-p[1]*q[0]


def hull(points):
    p=sorted(set(points))
    def chain(pts):
        h=[]
        for z in pts:
            while len(h)>1 and wedge(tuple(b-a for a,b in zip(h[-2],h[-1])),tuple(b-a for a,b in zip(h[-2],z)))<=0:
                h.pop()
            h.append(z)
        return h[:-1]
    return chain(p)+chain(reversed(p))


def shadow_stats(v,removed):
    axes=[i for i in range(3) if i!=removed]
    p=hull([tuple(x[i] for i in axes) for x in v]); edges=list(zip(p,p[1:]+p[:1]))
    area2=sum(wedge(a,b) for a,b in edges)
    assert area2>0
    m={i:F(sum(wedge(a,b)*(a[k]+b[k]) for a,b in edges),3*area2) for k,i in enumerate(axes)}
    v={i:F(sum(wedge(a,b)*(a[k]**2+a[k]*b[k]+b[k]**2) for a,b in edges),6*area2)-m[i]**2 for k,i in enumerate(axes)}
    return m,v


def argmin(v):
    k=min(v,key=v.get)
    assert list(v.values()).count(v[k])==1
    return k


def certify(v):
    mean={i:F(sum(x[i] for x in v),4) for i in range(3)}
    var={i:sum((x[i]-mean[i])**2 for x in v)/20 for i in range(3)}
    first=argmin(var); m,s=shadow_stats(v,first);a,b=sorted(m)
    u0=argmin({i:var[i] for i in m});u1=argmin(s)
    k=(mean[a]-m[a])**2-(mean[b]-m[b])**2
    c0=var[a]-var[b];c1=s[a]-s[b]-c0+k;c2=-k
    order={}
    for c in range(3):
        x,y=(c+1)%3,(c+2)%3
        mx,_=shadow_stats(v,x);my,_=shadow_stats(v,y)
        order[c]=mx[c]-my[c]
        lo,hi=min(p[c] for p in v),max(p[c] for p in v)
        for t in (F(0),F(1,7),F(1,2),F(6,7),F(1)):
            def twice(mshadow):
                return (1-t)**2*mean[c]+t*(1-t)*mshadow+t*F(lo+hi,2)
            assert twice(mx[c])-twice(my[c])==t*(1-t)*order[c]
    for t in (F(0),F(1,3),F(1,2),F(1)):
        def mixture(i):
            return (1-t)*(var[i]+mean[i]**2)+t*(s[i]+m[i]**2)-((1-t)*mean[i]+t*m[i])**2
        assert mixture(a)-mixture(b)==c0+t*(c1+t*c2)
    return {'axes':[first,u0,u1], 'variance_gap':[str(x) for x in (c0,c1,c2)],
            'strict_monotone':c1>0 and c1+2*c2>0 or c1<0 and c1+2*c2<0,
            'order_mean_gap':{i:str(v) for i,v in order.items()},
            'every_interior_mixture_noncommuting':any(order.values())}


def main():
    p=argparse.ArgumentParser(); p.add_argument('--receipt',required=True);args=p.parse_args()
    data=SOURCE.read_bytes(); inner=re.search(rb'long\[\]\[\] W90 = \{(.*?)\};',data).group(1)
    points=[list(map(int,re.findall(rb'-?\d+', row))) for row in re.findall(rb'\{([^}]+)\}',inner)]
    assert len(points)==4 and all(len(row)==3 for row in points)
    witness=certify(points)
    assert witness['axes'][1]!=witness['axes'][2]
    a,b,c=map(F,witness['variance_gap']);gap=lambda t:a+t*(b+t*c)
    lo,hi=F(83,100),F(85,100)
    assert gap(0)>0 and gap(lo)>0 and gap(hi)<0 and gap(1)<0
    witness['unique_interior_switch_bracket']=[str(lo),str(hi)]
    assert witness['every_interior_mixture_noncommuting']
    perturb=[]
    for i in range(4):
        for j in range(3):
            for direction in (-1,1):
                v=[p[:] for p in points];v[i][j]+=direction
                w=certify(v);w['perturbation']=[i,j,direction];perturb.append(w)
    assert all(x['every_interior_mixture_noncommuting'] for x in perturb)
    result={'status':'PASS','candidate_adopted':False,'reference_sha256':hashlib.sha256(data).hexdigest(),
            'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest(),
            'vertices':points,'witness':witness,'perturbations':perturb,
            'strict_disagreements':sum(x['axes'][1]!=x['axes'][2] for x in perturb)}
    Path(args.receipt).write_text(json.dumps(result,indent=2,sort_keys=True)+'\n')


if __name__=='__main__':
    main()
