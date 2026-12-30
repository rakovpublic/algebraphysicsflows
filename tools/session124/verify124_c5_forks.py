#!/usr/bin/env python3
"""Exact coarse radial mismatch for every nontrivial pair of actual source refinements."""
import argparse,hashlib,itertools,json
from pathlib import Path
from independent124_c2 import ROOT,M,Z,n,mm,col,check,COUNTS,obj,rank,ker,enumerate_arrows,arithmetic,horizontal
from independent124_c1 import stack,cols,image,left,pull


def horiz(g,V):return stack([mm(horizontal(p),V.sub(16*i,16,0,V.c)) for i,p in enumerate(g['points'])],V.c)
def fill(g,vals):return stack([p.scale(Z(t)) for p,t in zip(g['points'],vals)],1)


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';gs={r['source']['complex']:obj(r['source']) for r in json.loads(raw.read_bytes())['configurations']};a=enumerate_arrows(gs);rad={i:mm(g['affine'],ker(horiz(g,g['affine']))) for i,g in gs.items()};out=[];witness=[]
    for i,g in gs.items():
        children=[(j,m) for (k,j),ls in a.items() if k==i and j!=i for m in ls]
        for (j,m),(k,n0) in itertools.combinations(children,2):
            B=pull(gs[j]['affine'],m,16);C=pull(gs[k]['affine'],n0,16); A=n.cat(B,-C);D=n.cat(pull(rad[j],m,16),pull(rad[k],n0,16));P=horiz(g,A);
            # Eliminate both ray-coordinate matching equations directly in the fine affine coefficient spaces.
            U=ker(P);G=mm(A,U);gap=rank(G); adjust=rank(D);r1=rad[j].c;r2=rad[k].c;
            check(rank(n.cat(D,G))==gap,'fine radial adjustments are contained in possible mismatches')
            d=gap-adjust;aff=A.c-rank(A); ray=U.c-r1-r2;
            check(d==ray-aff+(r1+r2-adjust),'obstruction equals difference of coherent ray and horizontalized coherent affine dimensions')
            out.append({'coarse':i,'first':j,'second':k,'projective_pairs':ray,'affine_pairs':aff,'gap':gap,'radial_adjustment':adjust,'obstruction':d});
            if (i,j,k)==(3,5,8):
                x=fill(g,[1,0,0,1]);check(rank(n.cat(B,x))==rank(B) and rank(n.cat(D,x))>rank(D),'actual first-branch derivative lifts but its coarse radial gap cannot be removed by either fine branch');
                piv=[];V=M(B.r,0)
                for h in range(B.c):
                    T=n.cat(V,col(B,h))
                    if rank(T)>V.c:V=T;piv.append(h)
                c=mm(left(V),x);coef=M(B.c,1)
                for h,s in enumerate(piv):coef.d[s][0]=c.d[h][0]
                f5=mm(gs[5]['affine'],coef); h5=horiz(gs[5],f5);check(not h5.iszero() and pull(h5,m,16).iszero(),'coarse-zero compatible ray fork has nonzero first refined ray velocity and zero other branch')
                check(d==1,'explicit radial gap spans the entire actual fork obstruction')
                witness={'coarse_radial_coefficients':[1,0,0,1],'fine5_ray':[[str(z[0].r),str(z[0].i)] for z in h5.d],
                         'fine8_ray_is_zero':True,'adjustment_complements':[[1,1,0,0],[0,0,1,1]]}
                z=cols([fill(g,b) for b in witness['adjustment_complements']],64)
                check(rank(n.cat(z,D))==rank(z)==rank(D)==2,'actual radial correction subspace has two explicit generators')
    check(bool(witness),'actual branching obstruction witnessed')
    Path(args.receipt).write_text(json.dumps({'status':'PASS','fork_cases':len(out),'sources':out,'witness':witness,'counts':dict(COUNTS),
      'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},sort_keys=True,indent=2)+'\n')

if __name__=='__main__':main()
