#!/usr/bin/env python3
"""Reconstruct the linear square with an actual chart arrow and any one-axis deletion."""
import argparse,hashlib,json
from pathlib import Path
from independent124_c2 import ROOT,M,Z,n,mm,col,check,COUNTS,obj,rank,ker,enumerate_arrows,arithmetic
from independent124_c1 import left,pull


def equations(R,size,removed):
    c,f=R.r,R.c;out=M(size*c,size*f+(size-1)*c);v=0
    for j in range(size):
        for i in range(c):
            for k in range(f):out.d[j*c+i][j*f+k]=R.d[i][k]
            if j!=removed:out.d[j*c+i][size*f+v*c+i]=Z(-1)
        v+=int(j!=removed)
    return out


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';keys={3,5,8,12,13}
    g={r['source']['complex']:obj(r['source']) for r in json.loads(raw.read_bytes())['configurations'] if r['source']['complex'] in keys};maps=enumerate_arrows(g);cases=[]
    for i,j in ((3,5),(3,8),(12,13)):
        labels,=maps[i,j]
        for mode in ('affine','proj','strict'):
            A,B=g[i][mode],g[j][mode];T=pull(B,labels,16);R=mm(left(A),T);r=rank(R)
            check(mm(A,R)==T,'actual incidence restriction has the declared domain')
            for size in (2,3):
                for removed in range(size):
                    E=equations(R,size,removed);K=ker(E);off=size*R.c;post=K.sub(off,(size-1)*R.r,0,K.c)
                    free=K.c-rank(post);coker=post.r-rank(post)
                    check(free==size*(R.c-r) and coker==(size-1)*(R.r-r),'independent projection of joint kernel matches conditional square dimensions')
                    check(rank(E)==(size-1)*R.r+r,'one dropped coordinate enforces exactly the fine-to-coarse kernel constraint')
                    cases.append([i,j,mode,size,removed,free,coker])
    check([u[-2:] for u in cases if u[:5]==[3,8,'affine',3,2]]==[[18,2]],'actual 3→8 affine scope gives 18 free parameters and two independent obstructions')
    Path(args.receipt).write_text(json.dumps({'status':'PASS','cases':cases,'counts':dict(COUNTS),'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},indent=2,sort_keys=True)+'\n')
if __name__=='__main__':main()
