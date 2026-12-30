#!/usr/bin/env python3
"""Exact arbitrary-length serial controls using one simultaneous chart-derived system."""
import argparse, hashlib, json
from pathlib import Path
from independent124_c3 import ROOT, M, n, mm, check, COUNTS, rank, ker, stack, unpack, obj, build, step, blocks, same


def simultaneous(path):
    lengths=[s[1].c for s in path]; total=sum(lengths); constraints=[]; off=0
    for a,b in zip(path,path[1:]):
        V,S=a[2],b[1]; constraints.append(n.cat(n.cat(M(V.r,off),n.cat(V,-S)),M(V.r,total-off-V.c-S.c)));off+=V.c
    A,D=path[0][3],path[-1][4]; A=n.cat(A,M(A.r,total-A.c));D=n.cat(M(D.r,total-D.c),D)
    K=ker(stack(constraints,total));return K.c,mm(stack([A,D],total),K)


def direct(b,path):
    G,N,P,_=b; images=[G];dims=[]
    for s in path:
        images.append(s[-1](images[-1]));K=ker(stack([mm(N,y) for y in images[1:]],G.c));dims.append(K.c)
    endpoints=stack([P(unpack(mm(G,K))),P(unpack(mm(images[-1],K)))],K.c);return dims,endpoints


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';data={r['source']['complex']:r['source'] for r in json.loads(raw.read_bytes())['configurations']};out={}
    tests=[('double','half','real'),('real','double','half'),('bar','bar','id'),('double','half','bar','bar'),('real','real','real'),('double','half','double','half','real')]
    for i in (4,10):
        g=obj(data[i]);b=build(g);acts={k:step(g,b,v) for k,v in blocks(g,9 if i==4 else 2).items()};rows={}
        for labels in tests:
            path=[acts[s] for s in labels];d,E=simultaneous(path);pref,F=direct(b,path)
            check(d==pref[-1] and same(E,F),'all intermediate affine matches equal direct chart admission on the initial lift')
            check(all(a>=b for a,b in zip(pref,pref[1:])),'serial prefix lift dimensions are nonincreasing')
            reduced='real' if 'real' in labels else 'id';A,B=acts[reduced][3:5]
            check(same(F,stack([A,B],A.c)),'actual inverse pairs, conjugation pairs and idempotents reduce without spurious endpoints')
            rows['>'.join(labels)]={'prefix_lifts':pref,'graph_rank':rank(E)}
        out[str(i)]=rows
    Path(args.receipt).write_text(json.dumps({'status':'PASS','paths':sum(map(len,out.values())),'counts':dict(COUNTS),'sources':out,'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},sort_keys=True,indent=2)+'\n')

if __name__=='__main__':main()
