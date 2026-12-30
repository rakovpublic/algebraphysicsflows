#!/usr/bin/env python3
"""Reconstruct isolated quotient actions and solve form and intertwiner equations exactly."""
import argparse,hashlib,json
from pathlib import Path
from independent124_c2 import ROOT,M,n,mm,col,eye,norm,check,COUNTS,obj,rank,ker,enumerate_arrows,arithmetic,horizontal
from independent124_c1 import stack,image,left


def action(g):
    O=g['orbit'];B=image(n.cat(O,g['proj']));d=B.c-O.c
    R=left(B);U=B.sub(0,B.r,O.c,d);L=ker(n.equations(g['points']));out=[]
    for i in range(L.c):
        X=n.lin(n.SP,col(L,i));values=[mm(p.H(),mm(X,p)).d[0][0]/norm(p) for p in g['points']]
        Z=stack([mm(horizontal(p),mm(X-eye(16).scale(values[j]),U.sub(j*16,16,0,d))) for j,p in enumerate(g['points'])],d)
        C=mm(R,Z);check(mm(B,C)==Z,'preserves generated projective tangent')
        out.append(C.sub(O.c,d,0,d))
    return d,out


def dim(x,y,a,b,mode):
    cols=[]
    for i in range(b):
        for j in range(a):
            E=M(b,a);E.d[i][j]=eye(1).d[0][0]
            if mode=='separate':ms=[mm(E,g) for g in x]+[mm(h,E) for h in y]
            elif mode=='form':ms=[mm(g.H(),E)+mm(E,g) for g in x]
            else:ms=[mm(g,E)-mm(E,g) for g in x]
            cols.append([v for A in ms for row in A.d for v in row])
    return a*b-rank(M(len(cols[0]),len(cols),list(map(list,zip(*cols)))))


def main():
    parser=argparse.ArgumentParser();parser.add_argument('--receipt',required=True);args=parser.parse_args()
    arithmetic.enable_exact_zero_reuse()
    src=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json'
    g={r['source']['complex']:obj(r['source']) for r in json.loads(src.read_bytes())['configurations']}
    isolated=set(g)-{k for i,j in enumerate_arrows(g) if i!=j for k in (i,j)}
    active={i for i,z in g.items() if rank(n.cat(z['orbit'],z['proj']))!=z['orbit'].c}
    check(active=={4,10} and active<=isolated,'reconstruct both nonzero quotient objects and their isolation')
    a,X=action(g[4]);b,Y=action(g[10]);fwd=dim(X,Y,a,b,'separate');back=dim(Y,X,b,a,'separate')
    fixed=[a-rank(stack(X,a)),b-rank(stack(Y,b))]
    forms=[dim(X,X,a,a,'form'),dim(Y,Y,b,b,'form')]
    commutants=[dim(X,X,a,a,'commutant'),dim(Y,Y,b,b,'commutant')]
    check(fixed==[0,2] and forms==commutants==[1,8] and fwd==back==0,'exact invariant blocks and both vanishing cross maps')
    Path(args.receipt).write_text(json.dumps({'status':'PASS','objects':[4,10],'fixed':fixed,'commutants':commutants,'hermitian_real_dimensions':forms,
       'cross_intertwiners':[fwd,back],'checks':dict(COUNTS),'raw_sha256':hashlib.sha256(src.read_bytes()).hexdigest(),
       'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},sort_keys=True,indent=2)+'\n')


if __name__=='__main__':
    main()
