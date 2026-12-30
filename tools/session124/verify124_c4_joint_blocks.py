#!/usr/bin/env python3
"""Check whether separately affine-admissible disjoint local block steps cancel descent defects."""
import argparse,hashlib,itertools,json
from fractions import Fraction
from pathlib import Path
from independent124_c2 import ROOT,M,Z,n,mm,col,check,COUNTS,obj,build,real,pack,unpack,ker,rank,arithmetic
from independent124_c1 import left,stack
from independent124_c4_support import restricted,join
from verify124_c4_local_blocks import vec
from verify124_c2_unitaries import power


def variations(g,b,v):
    R=b[0]; m=R.r//2; q=g['points'][0].r;nv=len(g['points']);base=pack(g['points'][v]);d=2*b[3]
    def cut(A):return stack([A.sub(v*q,q,0,A.c),A.sub(m+v*q,q,0,A.c)],A.c)
    F=real(restricted(g['affine'],1<<v,q,nv));site=cut(F); normal=ker(site.T()).T();P=b[2](unpack(F));
    U=mm(P,left(site)) if site.c else M(d,2*q);E=cut(R);Cs=[];Ds=[]
    for j in range(q):
        for a,c in itertools.product(range(2),repeat=2):
            K=M(2*q,2*q);K.d[a*q+j][c*q+j]=Z(1);Y=mm(K,E);Cs.append(stack([mm(K,base),vec(mm(normal,Y))],1));Ds.append(mm(U,Y));
    C=M(Cs[0].r,0)
    for s in Cs:C=n.cat(C,s)
    K=ker(C);W=[]
    for j in range(K.c):W.append(sum((D.scale(K.d[k][j]) for k,D in enumerate(Ds)),M(d,R.c)))
    return K.c,W


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';out={}
    cir=ROOT/'docs/audit/session124/continuation1/evidence/SPIN_CIRCLES.json';cert=json.loads(cir.read_bytes())['circles']
    for r in json.loads(raw.read_bytes())['configurations']:
        s=r['source'];i=s['complex'];
        if i not in (4,10):continue
        print('source',i,flush=True);g=obj(s);b=build(g);Q=b[2](unpack(b[0])); H=ker(Q); V=left(Q.T()).T();sizes=[];ops=[]
        for v in range(len(g['points'])):
            c,W=variations(g,b,v);sizes.append(c);ops.append(W)
        def cat(xs,rows):
            out=M(rows,0)
            for x in xs:out=n.cat(out,x)
            return out
        ds=Q.r*H.c;ts=Q.r*Q.r
        probes=[cat([vec(mm(A,H)) for A in W],ds) for W in ops]; effects=[cat([vec(mm(A,V)) for A in W],ts) for W in ops]
        rows={}
        for mask in range(1,1<<len(sizes)):
            E=cat([x for j,x in enumerate(probes) if mask>>j&1],ds);T=cat([x for j,x in enumerate(effects) if mask>>j&1],ts)
            d=rank(E);action=rank(stack([E,T],E.c))-d
            if mask.bit_count()==1 or mask==(1<<len(sizes))-1:
                C=ker(E);check(C.c==E.c-d and rank(mm(T,C))==action,'joint quotient action determined by the exact stacked rank difference')
            if mask.bit_count()==1:check(action==0,'every individual address has trivial descended action')
            rows[mask]={'all_parameters':E.c,'jointly_descended_parameters':E.c-d,'quotient_action':action}
        for mask,val in rows.items():
            check(val['jointly_descended_parameters']==sum(rows[1<<j]['jointly_descended_parameters'] for j in range(len(sizes)) if mask>>j&1),'no cross-address cancellation in the admitted kernel on this catalogue')
        # Boundary case: the previous common frame unitary descends globally, but its literal
        # entries do not split into separately admissible one-address steps at this fixed object.
        q=g['points'][0].r; W=M(q,q)
        for a,c,x in cert[str(i)]['ambient_coefficients']:W=W+n.SP[n.PAIRS.index((a,c))].scale(Z(Fraction(x)))
        weights=[int(W.d[j][j].i) for j in range(q)];lam,={weights[j] for p in g['points'] for j in range(q) if p.d[j][0]}
        U=M(q,q);u=Z(Fraction(3,5),Fraction(4,5))
        for j,w in enumerate(weights):U.d[j][j]=power(u,w-lam)
        G=g['affine'];nv=len(g['points']); blocks=[G.sub(j*q,q,0,G.c) for j in range(nv)];
        global_image=stack([mm(U,g0) for g0 in blocks],G.c);check(rank(n.cat(G,global_image))==G.c,'actual common circle unitary preserves whole generated affine domain')
        check(b[2](global_image)!=b[2](G),'actual common circle unitary acts nontrivially on the residual quotient')
        bad=[]
        for v in range(nv):
            a=blocks[:];a[v]=mm(U,a[v])
            if rank(n.cat(G,stack(a,G.c)))!=G.c:bad.append(v)
        check(bool(bad),'literal one-site factors of the common unitary are not all individually admitted')
        out[i]={'sites':sizes,'rows':rows,'least_nontrivial_sites':min((k.bit_count() for k,v in rows.items() if v['quotient_action']),default=None),'global_unitary_nonadmitted_local_factors':bad}
    Path(args.receipt).write_text(json.dumps({'status':'PASS','combinations':sum(len(v['rows']) for v in out.values()),'results':out,'counts':dict(COUNTS),
        'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},sort_keys=True,indent=2)+'\n')

if __name__=='__main__':main()
