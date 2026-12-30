#!/usr/bin/env python3
"""Rebuild strict two-step paths directly from raw affine equations, not Java verdicts."""
import argparse, hashlib, itertools, json
from pathlib import Path
from independent124_c2 import ROOT, M, Z, mm, eye, n, check, COUNTS, rank, ker, stack, pack, unpack, apply, obj, build, radial_family, arithmetic


def same(a,b):return rank(a)==rank(b)==rank(n.cat(a,b))


def step(g,b,actions):
    q=g['points'][0].r;G,N,P,_=b
    for f,p in zip(actions,g['points']):check(f(p)==p,'exact base on each registered-shape fixture or named stress probe')
    land=lambda v:pack(apply(actions,unpack(v),q))
    Y=land(G);K=ker(mm(N,Y));U,V=mm(G,K),mm(Y,K)
    return Y,U,V,P(unpack(U)),P(unpack(V)),land


def serial(b,a,c):
    G,N,P,_=b;AY,U,V,A,B,_=a;_,S,T,C,D,second=c
    Q=ker(n.cat(B,-C));W=ker(n.cat(V,-S));E=stack([n.cat(A,M(A.r,S.c)),n.cat(M(D.r,U.c),D)],U.c+S.c)
    relaxed=mm(E,Q);strict=mm(E,W);gap=mm(n.cat(V,-S),Q);invisible=mm(gap,ker(relaxed));
    # Integrate along the actual middle affine image, without first constructing either pair relation.
    YY=second(AY); K=ker(stack([mm(N,AY),mm(N,YY)],G.c));before=mm(G,K);after=mm(YY,K)
    direct=stack([P(unpack(before)),P(unpack(after))],K.c)
    check(same(strict,direct),'strict endpoints equal direct sequential admission plus chain rule')
    check(W.c==K.c,'strict coefficient pullback is isomorphic to directly admitted input lifts')
    check(rank(n.cat(relaxed,strict))==rank(relaxed),'strict endpoint graph is contained in relaxed graph')
    defect=rank(relaxed)-rank(strict)
    check(defect==rank(gap)-rank(invisible),'endpoint obstruction quotient exactly equals visible middle gap dimension')
    check(Q.c-W.c==rank(gap),'strict matching is the kernel of the middle gap on relaxed lifts')
    return {'relaxed_parameters':Q.c,'strict_parameters':W.c,'relaxed_graph':rank(relaxed),'strict_graph':rank(strict),
            'middle_gap':rank(gap),'invisible_gap':rank(invisible),'defect':defect}


def blocks(g,k):
    q=g['points'][0].r; m=len(g['points']);ident=[lambda u:u]*m
    def scale(z):
        D=eye(q);D.d[k][k]=z
        return [lambda u:mm(D,u)]+ident[1:]
    return {'id':ident,'double':scale(Z(2)),'half':scale(Z(1)/Z(2)),
            'bar':[lambda u:u.C()]*m,'real':[lambda u:(u+u.C()).scale(Z(1)/Z(2))]*m}


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json'; allrows={};bounded={};controls=[]
    for row in json.loads(raw.read_bytes())['configurations']:
        s=row['source'];i=s['complex'];print('source',i,flush=True);g=obj(s);b=build(g)
        identity=step(g,b,[lambda u:u]*len(g['points'])); small=step(g,b,radial_family(g,0)); allrows[str(i)]={}
        for x,y,an,cn in [(identity,identity,'id','id'),(small,identity,'radial0','id'),(identity,small,'id','radial0')]:
            d=serial(b,x,y);allrows[str(i)][an+'>'+cn]=d
            check(d['defect']==0,'radial projection stress probe and identity have no endpoint-visible gap')
        if i not in (4,10):continue
        fixtures={k:step(g,b,v) for k,v in blocks(g,9 if i==4 else 2).items()};z={}
        for (a,A),(c,C) in itertools.product(fixtures.items(),repeat=2):
            d=serial(b,A,C);z[a+'>'+c]=d
            check(d['invisible_gap']>0,'actual middle lift mismatch can occur without changing either endpoint')
        for key in ('double>half','half>double'):
            d=z[key];check(d['strict_graph']==2*b[3] and d['defect']==2,'inverse bounded pairs give exactly two spurious real endpoint dimensions')
        check(z['id>id']['middle_gap']>0 and z['id>id']['defect']==0,'middle difference by itself is not an endpoint obstruction')
        try:
            step(g,b,[lambda u:u.scale(Z(-1))]*len(g['points']))
        except AssertionError:controls.append(i)
        else:raise AssertionError('wrong base accepted')
        bounded[str(i)]=z
    out={'status':'PASS','sources':len(allrows),'bounded_block_paths':sum(map(len,bounded.values())),
         'identity_or_radial_stress_paths':sum(map(len,allrows.values())),'rejected_bad_base_sources':controls,'counts':dict(COUNTS),
         'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest(),
         'bounded':bounded,'identity_radial_stress':allrows}
    Path(args.receipt).write_text(json.dumps(out,indent=2,sort_keys=True)+'\n')

if __name__=='__main__':main()
