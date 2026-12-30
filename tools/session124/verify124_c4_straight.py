#!/usr/bin/env python3
"""Exact supported straight-line probes, with exact minors via rational rank interpolation."""
import argparse,hashlib,itertools,json
from pathlib import Path
from independent124_c2 import ROOT,M,Z,mm,col,check,COUNTS,obj,rank,arithmetic
from independent124_c1 import at,annihilation,stack
from independent124_c4_support import restricted


def classify(g,v,u):
    ps=g['points'];p=ps[v];q=p.r;bd=mm(at(u),u)
    check(mm(at(p),u).iszero(),'actual source-local linearized purity')
    if not bd.iszero():return 'pure_quadratic',None,None
    for e in g['src']['edges']:
        if v not in e:continue
        w=ps[e[0] if e[1]==v else e[1]];A=annihilation(p);B=annihilation(u);W=annihilation(w)
        check(mm(at(w),u).iszero() and rank(stack([A,W],10))==7,'actual mixed polarization and rank-seven base')
        # Different exact nodes from the production checker; nine determine every possible 8-minor.
        for t in (0,-1,1,-2,2,-3,3,-4,4):
            d=rank(stack([A+B.scale(Z(t)),W],10))
            if d>7:return 'edge_rank',list(e),t
        for t in (Z(8),Z(1)/Z(3),Z(1,1)):
            check(rank(stack([A+B.scale(t),W],10))<=7,'additional real and complex nodes confirm zero minor polynomials')
    return 'straight',None,None


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';out={};totals={}
    for r in json.loads(raw.read_bytes())['configurations']:
        s=r['source'];i=s['complex'];print('source',i,flush=True);g=obj(s);q=g['points'][0].r;nv=len(g['points']); sites={}
        for v in range(nv):
            F=restricted(g['affine'],1<<v,q,nv);F=F.sub(v*q,q,0,F.c)
            variants=[([a],col(F,a)) for a in range(F.c)]
            if i in (4,10):variants += [([a,b],col(F,a)+col(F,b)) for a,b in itertools.combinations(range(F.c),2)]
            cases=[]
            for coeff,u in variants:
                result,e,t=classify(g,v,u);totals[result]=totals.get(result,0)+1
                cases.append({'basis_columns':coeff,'direction':[[str(v[0].r),str(v[0].i)] for v in u.d],'result':result,'edge':e,'parameter':t})
            sites[v]=cases
        out[i]=sites
    check(totals.get('pure_quadratic',0)>0 and totals.get('straight',0)>0,'nonlinear pure obstruction and positive straight witnesses both occur')
    Path(args.receipt).write_text(json.dumps({'status':'PASS','cases':sum(totals.values()),'outcomes':totals,'sources':out,'counts':dict(COUNTS),
      'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},sort_keys=True,indent=2)+'\n')

if __name__=='__main__':main()
