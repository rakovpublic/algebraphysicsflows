#!/usr/bin/env python3
"""Build the whole finite compatible diagram independently by merging actual labelled occurrences."""
import argparse,hashlib,json
from pathlib import Path
from independent124_c2 import ROOT,M,Z,n,mm,col,check,COUNTS,obj,rank,ker,enumerate_arrows,arithmetic,horizontal
from independent124_c1 import stack,cols,image,pull


class Union:
    def __init__(self,a):self.parent={i:i for i in a}
    def root(self,i):
        j=i
        while self.parent[j]!=j:j=self.parent[j]
        while self.parent[i]!=i:i,self.parent[i]=self.parent[i],j
        return j
    def join(self,i,j):self.parent[self.root(j)]=self.root(i)


def component(obs,ars,ids):
    q=16;U=Union((i,v) for i in ids for v in range(len(obs[i]['points'])));
    for i,j,m in ars:
        if i in ids:
            for v,w in enumerate(m):U.join((i,v),(j,w))
    members={}; address={}; pts=[]
    for i in ids:
        address[i]=[]
        for v,p in enumerate(obs[i]['points']):
            r=U.root((i,v));
            if r not in members:members[r]=len(pts);pts.append(p)
            a=members[r];check(p==pts[a],'connected label occurrences have identical actual base spinors');address[i].append(a)
    h=[horizontal(p) for p in pts];nq=len(pts)*q;
    def horizontalize(B):return stack([mm(H,B.sub(j*q,q,0,B.c)) for j,H in enumerate(h)],B.c)
    def sections(mode):
        eq=[]
        for i in ids:
            B=obs[i][mode]; k=ker(B.T()).T()
            for r in k.d:
                out=[Z(0)]*nq
                for j,a in enumerate(address[i]):
                    for x in range(q):out[a*q+x]+=r[j*q+x]
                eq.append(out)
        return ker(M(len(eq),nq,eq))
    basis={k:sections(k) for k in ('affine','proj','strict','orbit')};hG=horizontalize(basis['affine']);
    check(rank(n.cat(basis['proj'],hG))==basis['proj'].c,'global horizontalization preserves gluing and actual projected domains')
    rankh=rank(hG); diag=cols([col(stack([mm(x,p) for p in pts],1),0) for x in n.SP],nq);
    S=horizontalize(diag);check(rank(n.cat(basis['orbit'],S))==basis['orbit'].c,'one diagonal Spin orbit lies in the coherent objectwise orbit')
    d={k:B.c for k,B in basis.items()};Q=sum(obs[i]['proj'].c-obs[i]['orbit'].c for i in ids)
    check(all(i==j or (obs[i]['proj'].c==obs[i]['orbit'].c and obs[j]['proj'].c==obs[j]['orbit'].c) for i,j,_ in ars if i in ids),'nonidentity arrows do not touch nonzero quotient objects')
    check(d['proj']-d['orbit']==Q,'quotient of coherent projective sections by coherent orbits equals coherent quotient on this diagram')
    marginals={};
    for i in ids:
        row={}
        for k,B in basis.items():
            rk=rank(pull(B,address[i],q));normals=[]
            for v,w,m in ars:
                if v==i:normals.append(ker(pull(obs[w][k],m,q).T()).T())
            loc=q*len(address[i])-rank(stack([ker(obs[i][k].T()).T()]+normals,q*len(address[i])));
            check(rk<=loc,'global marginals are compatible with every immediate arrow');row[k]=[rk,loc,loc-rk]
        marginals[i]=row
    return {'objects':ids,'merged_labels':len(pts),'dimensions':d,'compatible_quotient':Q,'horiz_rank':rankh,'radial_kernel':d['affine']-rankh,'projective_lifting_obstruction':d['proj']-rankh,
            'diagonal_orbit_component':rank(S),'coherent_orbit_excess':d['orbit']-rank(S),'marginals':marginals},S,diag


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';obs={r['source']['complex']:obj(r['source']) for r in json.loads(raw.read_bytes())['configurations']};ars=[(i,j,m) for (i,j),ls in enumerate_arrows(obs).items() for m in ls]; U=Union(obs)
    for i,j,_ in ars:U.join(i,j)
    ids={}
    for i in obs:ids.setdefault(U.root(i),[]).append(i)
    comps=[];Mats=[]
    for js in sorted(ids.values()):
        print('component',js,flush=True);r,S,_=component(obs,ars,js);comps.append(r);Mats.append(S)
    dd={k:sum(c['dimensions'][k] for c in comps) for k in comps[0]['dimensions']}; diag=rank(stack(Mats,len(n.SP)));dQ=sum(c['compatible_quotient'] for c in comps);
    out={'status':'PASS','components':comps,'total':{'objects':len(obs),'arrows':len(ars),'components':len(comps),'domains':dd,'stable_quotient':dQ,'one_diagonal_orbit':diag,
         'diagonal_only_reduction':dd['proj']-diag,'coherent_orbit_excess':dd['orbit']-diag,'radial_kernel':sum(c['radial_kernel'] for c in comps),'projective_lifting_obstruction':sum(c['projective_lifting_obstruction'] for c in comps)},
         'counts':dict(COUNTS),'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()}
    Path(args.receipt).write_text(json.dumps(out,indent=2,sort_keys=True)+'\n')

if __name__=='__main__':main()
