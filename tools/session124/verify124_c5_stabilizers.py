#!/usr/bin/env python3
"""Compute simultaneous raw-ray Spin stabilizers directly, not from representation labels."""
import argparse,hashlib,json
from pathlib import Path
from independent124_c2 import ROOT,M,n,Z,mm,col,eye,norm,check,COUNTS,obj,rank,ker,enumerate_arrows,arithmetic,horizontal
from independent124_c1 import stack,cols,image,left
from verify124_c5_diagram import Union


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';s={r['source']['complex']:r['source'] for r in json.loads(raw.read_bytes())['configurations']};
    g={i:{'points':[n.nativepoint(v)[1] for v in x['vertices']],'src':x} for i,x in s.items()};U=Union(g)
    for i,j in enumerate_arrows(g):U.join(i,j)
    component={}
    for i in g:component.setdefault(U.root(i),[]).append(i)
    out=[];N=len(n.SP); allpts=[p for i in g for p in g[i]['points']];allL=ker(n.equations(allpts));
    orbit=cols([stack([mm(horizontal(p),mm(X,p)) for p in allpts],1) for X in n.SP],16*len(allpts));
    check(allL.c==N-rank(orbit)==0,'one simultaneous native diagonal Spin raw-ray stabilizer has zero Lie algebra')
    for ids in sorted(component.values()):
        ps=[p for i in ids for p in g[i]['points']];L=ker(n.equations(ps));image_dim=0;qd=0
        for i in ids:
            if i not in (4,10):continue
            A=obj(s[i]);O=A['orbit'];B=image(n.cat(O,A['proj']));qd=B.c-O.c;Bs=B.sub(0,B.r,O.c,qd);ret=left(B);actions=[]
            for j in range(L.c):
                X=n.lin(n.SP,col(L,j));lam=[mm(p.H(),mm(X,p)).d[0][0]/norm(p) for p in A['points']];
                Y=stack([mm(horizontal(p),mm(X-eye(16).scale(lam[k]),Bs.sub(16*k,16,0,qd))) for k,p in enumerate(A['points'])],qd)
                c=mm(ret,Y);check(mm(B,c)==Y,'component raw-ray stabilizer acts on the actual generated projective jet');actions.append(c.sub(O.c,qd,0,qd))
            for x in actions:
                for y in actions:check(mm(x,y)==mm(y,x),'nonzero component image is abelian on its actual Q')
            image_dim=rank(M(qd*qd,len(actions),[[x.d[r][c] for x in actions] for r in range(qd) for c in range(qd)])) if actions else 0
            check(image_dim==1,'each isolated nonzero quotient has only a one-dimensional Lie image')
        out.append({'objects':ids,'ambient_ray_lie_dimension':L.c,'residual_dimension':qd,'residual_lie_image':image_dim})
    Path(args.receipt).write_text(json.dumps({'status':'PASS','components':out,'diagonal_lie_dimension':allL.c,'componentwise_lie_image':sum(x['residual_lie_image'] for x in out),
         'counts':dict(COUNTS),'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},sort_keys=True,indent=2)+'\n')

if __name__=='__main__':main()
