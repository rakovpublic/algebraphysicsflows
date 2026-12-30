#!/usr/bin/env python3
"""Exact contravariant support transport on the actual finite labelled arrow category."""
import argparse,hashlib,itertools,json
from pathlib import Path
from independent124_c2 import ROOT,n,M,check,COUNTS,obj,rank,enumerate_arrows,arithmetic
from independent124_c1 import stack
from independent124_c4_support import restricted,site_constraints


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json'; g={r['source']['complex']:obj(r['source']) for r in json.loads(raw.read_bytes())['configurations']};a=enumerate_arrows(g);out=[];nat=0;comps=0
    for (i,j),ls in sorted(a.items()):
        f,t=g[i],g[j];q=t['points'][0].r;nv=len(t['points']);nu=len(f['points']);
        for ix in ls:
            check(len(set(ix))==nu,'actual catalogue arrows are injections on labelled sites')
            for mask in [0,*[1<<v for v in range(nv)],(1<<nv)-1]:
                pulled=sum(1<<k for k,v in enumerate(ix) if mask>>v&1); ranks=[]
                for field in ('affine','proj'):
                    B=restricted(t[field],mask,q,nv);C=stack([B.sub(k*q,q,0,B.c) for k in ix],B.c);
                    check(site_constraints(C,pulled,q,nu).iszero(),'label restriction creates no support outside the inverse image')
                    H=restricted(f[field],pulled,q,nu)
                    check(rank(n.cat(H,C))==H.c,'restricted velocities belong to the actual smaller affine or ray support space')
                    ranks.append(rank(C))
                out.append([i,j,list(ix),mask,pulled,ranks]);nat+=1
            for (j2,k), ms in a.items():
                if j2!=j:continue
                for jy in ms:
                    comp=tuple(jy[v] for v in ix);check(comp in a[i,k],'actual label composition retained')
                    for w in range(len(g[k]['points'])):
                        check([r for r,z in enumerate(comp) if z==w]==[r for r,z in enumerate(ix) if jy[z]==w],'address inverse image composes strictly')
                    comps+=1
    Path(args.receipt).write_text(json.dumps({'status':'PASS','affine_ray_arrow_cases':nat,'compositions':comps,'results':out,'counts':dict(COUNTS),
        'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},sort_keys=True,indent=2)+'\n')

if __name__=='__main__':main()
