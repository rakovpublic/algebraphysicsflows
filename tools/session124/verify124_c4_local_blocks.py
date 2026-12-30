#!/usr/bin/env python3
"""Exact one-address real block comparator algebra from raw source labels."""
import argparse, hashlib, itertools,json
from pathlib import Path
from independent124_c2 import ROOT,M,Z,n,mm,col,eye,check,COUNTS,obj,build,real,pack,unpack,ker,rank,arithmetic
from independent124_c1 import left,stack
from independent124_c4_support import restricted,join


def vec(m):return M(m.r*m.c,1,[[x] for row in m.d for x in row])
def unvec(m,d):return M(d,d,[[m.d[i*d+j][0] for j in range(d)] for i in range(d)])


def blocks(g,b,v):
    q=g['points'][0].r;nv=len(g['points']);m=q*nv;D=2*b[3];RG=b[0];ng=RG.c
    def local(a):return stack([a.sub(v*q,q,0,a.c),a.sub(m+v*q,q,0,a.c)],a.c)
    def embed(a):
        f=M(2*m,a.c)
        f.d[v*q:(v+1)*q]=[row[:] for row in a.d[:q]]
        f.d[m+v*q:m+(v+1)*q]=[row[:] for row in a.d[q:]]
        return f
    E=local(RG);P=b[2](unpack(RG)); Pker=ker(P)
    F=local(real(restricted(g['affine'],1<<v,q,nv))); N=ker(F.T()).T()
    QF=b[2](unpack(embed(F)));extend=mm(QF,left(F)) if F.c and D else M(D,2*q)
    ij=[(i+r*q,i+c*q) for i in range(q) for r,c in itertools.product(range(2),repeat=2)]
    x=pack(g['points'][v]); normals=[];disps=[]
    for i,j in ij:
        K=M(2*q,2*q);K.d[i][j]=Z(1);ke=mm(K,E);disps.append(ke);normals.append(stack([mm(K,x),vec(mm(N,ke))],1))
    T=join([],2*q+N.r*ng)
    for a in normals:T=n.cat(T,a)
    U=ker(T); qr=[vec(mm(extend,mm(s,Pker))) for s in disps]; B=M(D*Pker.c,0)
    for z in qr:B=n.cat(B,z)
    W=ker(stack([T,B],len(ij)))
    def delta(h):return sum((s.scale(z[0]) for s,z in zip(disps,h.d)),M(2*q,ng))
    def evaluate(ps):return [delta(col(ps,i)) for i in range(ps.c)]
    us=evaluate(U);ws=evaluate(W);effects=join([vec(a) for a in us],2*q*ng)
    actq=join([mm(extend,w) for w in us],D);descq=join([mm(extend,w) for w in ws],D)
    Pleft=left(P.T()).T() if D else M(ng,0)
    actions=[mm(mm(extend,w),Pleft) for w in ws] if D else []
    alg=join([vec(a) for a in actions],D*D)
    for s in us:
        check(mm(b[1],embed(s)).iszero(),'complete admitted parameter basis sends generated jets into generated jets')
    for a,w in zip(actions,ws):check(mm(a,P)==mm(extend,w),'descended matrix acts through actual quotient on all jet columns')
    reduced=[unvec(col(alg,i),D) for i in range(alg.c)]
    for A,B in itertools.product(reduced,repeat=2):check(rank(n.cat(alg,vec(mm(A,B))))==alg.c,'descended displacement space is closed under multiplication')
    return {'admitted_parameters':U.c,'descended_parameters':W.c,'effective_affine':effects.c,'affine_local_quotient':rank(QF),
            'all_quotient_displacement':actq.c,'descended_displacement':descq.c,'quotient_action':alg.c},reduced,actq


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';out={}
    for r in json.loads(raw.read_bytes())['configurations']:
        s=r['source'];i=s['complex'];print('source',i,flush=True);g=obj(s);b=build(g);D=2*b[3];nv=len(g['points']); rows={};algs=[];imgs=[]
        for v in range(nv):
            z,a,u=blocks(g,b,v);rows[v]=z;algs.append(a);imgs.append(u);check(u.c<=z['affine_local_quotient'],'all admitted displacements land in the localized quotient')
        for x,y in itertools.combinations(algs,2):
            for a,c in itertools.product(x,y):check(mm(a,c).iszero() and mm(c,a).iszero(),'distinct addresses annihilate each other on the true descended displacement algebra')
        out[i]={'sites':rows,'joint_displacement':join(imgs,D).c,'joint_action':join([vec(a) for x in algs for a in x],D*D).c}
    Path(args.receipt).write_text(json.dumps({'status':'PASS','sources':out,'address_cases':sum(len(d['sites']) for d in out.values()),'counts':dict(COUNTS),
        'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},sort_keys=True,indent=2)+'\n')

if __name__=='__main__':main()
