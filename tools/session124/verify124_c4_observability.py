#!/usr/bin/env python3
"""Exact observation ranks and the arbitrary one-address descent obstruction."""
import argparse,hashlib,json
from pathlib import Path
from independent124_c2 import ROOT,M,n,mm,col,check,COUNTS,obj,build,rank,ker,unpack,arithmetic
from independent124_c1 import stack,cols,at
from independent124_c4_support import restricted


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';out={};addresses=0;supports=0
    for row in json.loads(raw.read_bytes())['configurations']:
        s=row['source'];i=s['complex'];print('source',i,flush=True);g=obj(s);G=g['affine'];nv=len(g['points']);q=g['points'][0].r;full=(1<<nv)-1; D=g['proj'].c-g['orbit'].c
        for j,p in enumerate(g['points']):
            O=cols([mm(X,p) for X in n.SP],q);E=G.sub(j*q,q,0,G.c)
            check(rank(O)==rank(E)==q-rank(at(p))==11 and rank(n.cat(O,E))==11,'single-site affine orbit fills the full generated evaluation and pure tangent')
            addresses+=1
        if not D:continue
        b=build(g);K=mm(b[0],ker(b[2](unpack(b[0]))));K=unpack(K);rows={}
        for mask in range(full+1):
            def obs(B):return stack([B.sub(j*q,q,0,B.c) for j in range(nv) if mask>>j&1],B.c)
            d=rank(obs(G))-rank(obs(K)); U=restricted(G,full^mask,q,nv);L=restricted(G,mask,q,nv)
            d2=D-rank(unpack(b[2](U)));l=rank(unpack(b[2](L)));
            check(d==d2,'observer quotient equals Q modulo all complementary support images')
            if mask and mask&(mask-1)==0:check(d==0,'singleton addresses see no quotient class even when their output support is nonzero')
            rows[mask]=[d,l,min(d,l)];supports+=1
        out[i]={'rows':rows,'least_observable_support':min(m.bit_count() for m,d in rows.items() if d[0]),
                'least_possible_nonzero_local_action_support':min(m.bit_count() for m,d in rows.items() if d[2]),
                'least_full_observer':min(m.bit_count() for m,d in rows.items() if d[0]==D)}
    Path(args.receipt).write_text(json.dumps({'status':'PASS','address_orbit_rank_cases':addresses,'residual_support_cases':supports,'results':out,'counts':dict(COUNTS),
        'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},sort_keys=True,indent=2)+'\n')

if __name__=='__main__':main()
