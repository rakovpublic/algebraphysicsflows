#!/usr/bin/env python3
"""Exact support-localized jets from source charts and first-order equations, not Java outputs."""
import argparse, hashlib, itertools, json
from pathlib import Path
from independent124_c2 import ROOT,M,Z,n,mm,eye,ker,rank,check,COUNTS,obj,build,apply,horizontal,arithmetic
from independent124_c1 import image,stack


def site_constraints(B,mask,q,nv):
    rows=[B.sub(j*q,q,0,B.c) for j in range(nv) if not ((mask>>j)&1)]
    return stack(rows,B.c)


def restricted(B,mask,q,nv): return mm(B,ker(site_constraints(B,mask,q,nv)))


def join(xs,d):
    x=M(d,0)
    for y in xs:x=n.cat(x,y)
    return image(x)


def source_support(g,b):
    G=g['affine']; B=g['proj']; O=g['orbit'];nv=len(g['points']);q=g['points'][0].r;full=(1<<nv)-1
    # Compute rank in ambient coordinates modulo O, independently of quotient-frame choices.
    H=[lambda v,P=horizontal(p):mm(P,v) for p in g['points']]
    singles={};res={};sums={};label_rank=join(g['points'],q).c
    for mask in range(full+1):
        A=restricted(G,mask,q,nv); P=restricted(B,mask,q,nv); h=image(apply(H,A,q));
        rankq=(join([O,h],G.r).c-O.c) if b[3] else 0; pq=(join([O,P],G.r).c-O.c) if b[3] else 0
        total=h.c; strict=P.c
        freedom=label_rank-join([p for i,p in enumerate(g['points']) if not ((mask>>i)&1)],q).c
        check(A.c<=q*freedom,'factorization through the source label span bounds support-local generated jets')
        check(join([P,h],G.r).c==P.c,'affine support maps to the same ray support')
        check(0<=rankq<=pq<=b[3],'projective-local quotient encloses affine-local quotient')
        check(site_constraints(A,mask,q,nv).iszero(),'constructive lift has exact zeros off support')
        if mask and mask&(mask-1)==0:singles[mask]=A
        local=join([x for k,x in singles.items() if k&mask],G.r)
        check(join([A,local],G.r).c==A.c,'sum of single-site jets is subspace of jointly supported jets')
        qlocal=(join([O,apply(H,local,q)],G.r).c-O.c) if b[3] else 0
        res[mask]=[A.c,total,strict,rankq,pq,A.c-local.c,rankq-qlocal,freedom]
        sums[mask]=local.c
        if mask:
            for k in range(nv):
                if mask>>k&1:
                    x=res[mask^(1<<k)];check(all(x[j]<=res[mask][j] for j in range(5)),'local dimensions monotone under enlarging support')
    check(res[full][3]==b[3],'all-site support recovers actual quotient')
    for i,j in itertools.combinations(range(nv),2):
        a,c=1<<i,1<<j; check(res[a|c][0]>=res[a][0]+res[c][0],'disjoint singleton affine subspaces add directly')
    return {'site_count':nv,'label_rank':label_rank,'jet_dimension':G.c,'quotient_dimension':b[3],
            'minimum_nonzero_support':min((m.bit_count() for m,v in res.items() if v[3]),default=None),
            'minimum_full_support':min(m.bit_count() for m,v in res.items() if v[3]==b[3]),
            'single_site_affine_span':sums[full],'joint_affine_defect':res[full][5],'jet_quotient_not_generated_by_singletons':res[full][6],
            'rows':res}


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';out={}
    for row in json.loads(raw.read_bytes())['configurations']:
        s=row['source'];i=s['complex'];print('source',i,flush=True);g=obj(s);out[i]=source_support(g,build(g));
    Path(args.receipt).write_text(json.dumps({'status':'PASS','sources':out,'support_cases':sum(len(v['rows']) for v in out.values()),'counts':dict(COUNTS),
       'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest(),
       'columns':['affine_local','horizontalized_affine_local','projective_local','affine_local_quotient','projective_local_quotient','affine_joint_defect','quotient_joint_defect','label_freedom']},indent=2,sort_keys=True)+'\n')

if __name__=='__main__':main()
