#!/usr/bin/env python3
"""Exact sparse-polynomial and native label check of the scalar endpoint ambiguity."""
import argparse, hashlib, json
from fractions import Fraction as F
from pathlib import Path
from independent124_c2 import ROOT, Z, check, COUNTS, n, enumerate_arrows, mm, rank
from independent124_c1 import annihilation, at, stack


def add(p,q):
    s=p.copy()
    for k,v in q.items():s[k]=s.get(k,F(0))+v
    return {k:v for k,v in s.items() if v}


def mul(p,q):
    r={}
    for i,v in p.items():
        for j,w in q.items():
            k=tuple(a+b for a,b in zip(i,j));r[k]=r.get(k,F(0))+v*w
    return {k:v for k,v in r.items() if v}


def value(p,x):
    s=F(0)
    for i,c in p.items():
        for a,j in zip(x,i):c*=a**j
        s+=c
    return s


def gradient(p,x):
    return [value({tuple(a-(k==j) for k,a in enumerate(i)):c*i[j] for i,c in p.items() if i[j]},x) for j in range(len(x))]


def calibration(base,anchors,cov):
    d=len(base);z=(0,)*d
    def lin(v,x):
        return add({tuple(int(i==j) for i in range(d)):v[j] for j in range(d)},{z:-sum(a*b for a,b in zip(v,x))})
    p=lin(cov,base)
    for a in anchors:
        j=next(k for k in range(d) if a[k]!=base[k]);v=[F(int(k==j),base[j]-a[j]) for k in range(d)];l=lin(v,a);p=mul(p,mul(l,l))
    return add(add({z:F(1)},p),mul(p,p)),p


def main():
    parser=argparse.ArgumentParser();parser.add_argument('--receipt',required=True);args=parser.parse_args()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json'
    g={r['source']['complex']:{'points':[n.nativepoint(v)[1] for v in r['source']['vertices']],'src':r['source']} for r in json.loads(raw.read_bytes())['configurations'] if r['source']['complex'] in (3,5,8)}
    arrows=enumerate_arrows(g);base=(F(1,2),F(1,2));anchors=((F(1,3),F(1,2)),(F(1,2),F(1,4)));t=(F(3,5),F(2,5));out=[]
    for cov in ((F(0),F(0)),(F(1),F(0)),(F(0),F(1)),(F(2),F(-3))):
        lam,p=calibration(base,anchors,cov)
        check(value(lam,base)==1 and gradient(lam,base)==list(cov),'prescribed post derivative at calibrated value')
        for x in anchors:check(value(lam,x)==1 and gradient(lam,x)==[0,0],'all other calibration points retain value and zero derivative')
        # Independent polynomial identity over Q: 4 lambda - 3 = (2p+1)^2.
        z=(0,0);one={z:F(1)};twice=add({k:2*v for k,v in p.items()},one)
        check(add({k:4*v for k,v in lam.items()},{z:F(-3)})==mul(twice,twice),'global positivity as an exact sum of squares')
        s=value(lam,t)
        for fine in (5,8):
            addresses,=arrows[3,fine];a=g[3]['points'];b=g[fine]['points'];B=[v.scale(Z(s)) for v in b]
            check(all(B[k]==p0.scale(Z(s)) for k,p0 in zip(addresses,a)),'linear retained-label restriction commutes with finite common scaling')
            check(all(mm(at(x),x).iszero() for x in B),'finite output labels stay pure')
            for i,j in g[fine]['src']['edges']:
                check(mm(at(B[i]),B[j]).iszero() and rank(stack([annihilation(B[i]),annihilation(B[j])],10))==7,'mixed polarization and rank seven retained exactly')
        out.append({'covector':list(map(str,cov)),'scale_at_probe':str(s),'monomials':len(lam)})
    no_removed=all(value(calibration(base,anchors,(F(2),F(-3)))[0],tuple(x for j,x in enumerate((t[0],t[1],z)) if j!=2))==value(calibration(base,anchors,(F(2),F(-3)))[0],t) for z in (F(-3),F(0),F(7)))
    check(no_removed,'before calibration is pullback along comparator deletion, independent of dropped coordinate')
    Path(args.receipt).write_text(json.dumps({'status':'PASS','native_marking_adopted':False,'examples':out,'counts':dict(COUNTS),'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},indent=2,sort_keys=True)+'\n')
if __name__=='__main__':main()
