#!/usr/bin/env python3
"""Independent real reset-relation reconstruction on actual chart-derived jet domains."""
import argparse, hashlib, itertools, json
from pathlib import Path
from independent124 import ROOT, M, Z, mm, eye, n, cols, col, proj, horizontal, norm, check, COUNTS
from independent124 import sparse_rank as rank, sparse_kernel as ker, arithmetic, enumerate_arrows
from independent124_c1 import obj, image, left, stack


def real(a):
    return M(a.r*2,a.c*2,[[Z(z.r) for z in row]+[Z(-z.i) for z in row] for row in a.d]+
             [[Z(z.i) for z in row]+[Z(z.r) for z in row] for row in a.d])


def pack(z):return M(2*z.r,z.c,[[Z(x.r) for x in row] for row in z.d]+[[Z(x.i) for x in row] for row in z.d])
def unpack(z):return M(z.r//2,z.c,[[Z(x.r,y.r) for x,y in zip(u,v)] for u,v in zip(z.d[:z.r//2],z.d[z.r//2:])])


def apply(actions,u,q):return stack([f(u.sub(i*q,q,0,u.c)) for i,f in enumerate(actions)],u.c)


def build(g):
    q=g['points'][0].r;m=q*len(g['points']);G=real(g['affine']);O=g['orbit']; F=image(n.cat(O,g['proj']));d=F.c-O.c
    H=[horizontal(p) for p in g['points']]; lift=left(F) if d else None
    def quotient(u):
        h=apply([lambda x,h=h:mm(h,x) for h in H],u,q)
        if not d:return M(0,u.c)
        c=mm(lift,h); check(mm(F,c)==h,'quotient has a generated projective representative')
        return pack(c.sub(O.c,d,0,u.c))
    return G,ker(G.T()).T(),quotient,d


def relation(f,t,fb,tb,actions):
    q=f['points'][0].r;G=fb[0];T=tb[1];F=unpack(G)
    for a,p,y in zip(actions,f['points'],t['points']):check(a(p)==y,'actual declared comparator base point square')
    Y=pack(apply(actions,F,q)); K=ker(mm(T,Y)); Xb=unpack(mm(G,K)); Yb=unpack(mm(Y,K));
    check(mm(T,mm(Y,K)).iszero(),'entire admitted comparator lift space transports exactly')
    A=fb[2](Xb); B=tb[2](Yb); rA,rB=rank(A),rank(B);joint=rank(stack([A,B],K.c))
    vertical=mm(B,ker(A));check(rank(vertical)==joint-rA,'exact vertical graph equals the indeterminacy space')
    return {'real_admissible_lifts':K.c,'real_all_affine_lifts':G.c,'real_source':2*fb[3],'real_target':2*tb[3],
            'real_domain':rA,'real_image':rB,'real_kernel':joint-rB,'real_indeterminacy':joint-rA,
            'real_cokernel':2*tb[3]-rB,'single_valued':joint==rA,'total_relation':rA==2*fb[3]},A,B


def radial_family(g,a):
    return [lambda u,D=proj(p)+horizontal(p).scale(Z(a)):mm(D,u) for p in g['points']]


def shear(g):
    q=g['points'][0].r;k=len(g['points']); O=g['orbit'];B=g['proj'];
    z=next(col(B,j) for j in range(B.c) if rank(n.cat(O,col(B,j)))>O.c)
    def velocity(x):return stack([mm(horizontal(p),mm(x,p)) for p in g['points']],1)
    # Each forbidden t is a root of a nonzero polynomial of degree <=44, so the scan terminates.
    for t in range(1,45*k+2):
        X=sum((s.scale(Z(t**i)) for i,s in enumerate(n.SP)),M(q,q));o=velocity(X)
        if all(not o.sub(v*q,q,0,1).iszero() for v in range(k)):break
    else:raise AssertionError('no generic orbit direction')
    out=[]; scale=[]
    for v in range(k):
        u=o.sub(v*q,q,0,1);w=z.sub(v*q,q,0,1);c=u.H().scale(Z(1)/norm(u));scale.append(mm(c,w).d[0][0]);out.append((w,c))
    a=next(Z(i) for i in range(1,k+2) if all(Z(1)+Z(i)*x for x in scale))
    maps=[lambda U,D=eye(q)+mm(w,c).scale(a):mm(D,U) for w,c in out]
    check(apply(maps,o,q)==o+z.scale(a),'invertible base-fixing shear sends an orbit direction to nonzero quotient')
    return maps


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json'; data=json.loads(raw.read_bytes()); objects={}; bases={}; res={}
    for x in data['configurations']:
        s=x['source'];ci=s['complex'];print('source',ci,flush=True);g=obj(s);b=build(g);objects[ci]=g;bases[ci]=b;res[ci]={}
        for a in [0,1,2,-1]:
            d,A,B=relation(g,g,b,b,radial_family(g,a));res[ci][str(a)]=d
            check(B==A.scale(Z(a)),'exact scalar quotient for every admissible radial-family lift')
            if a==1:
                check(d['real_domain']==d['real_source'] and d['real_admissible_lifts']==d['real_all_affine_lifts'],'identity is total on all affine lifts')
            if ci in (4,10):
                check(d['real_domain']==d['real_source'] and d['real_admissible_lifts']==d['real_all_affine_lifts'],'all actual independent-label lifts transport')
        # A genuinely real-linear comparator preserving the displayed points; no complex-linearity assumption in solver.
        actions=[lambda U,P=proj(p),H=horizontal(p):mm(P,U)+mm(H,mm(H,U)+mm(H,U).C()).scale(Z(1)/Z(2)) for p in g['points']]
        res[ci]['real_projection']=relation(g,g,b,b,actions)[0]
    for (i,j),ms in enumerate_arrows(objects).items():
        for m in ms:
            for a in (0,1,2,-1):
                fb=radial_family(objects[i],a);tb=radial_family(objects[j],a);q=objects[i]['points'][0].r
                check(all(fb[v](eye(q))==tb[w](eye(q)) for v,w in enumerate(m)),'raw label restriction commutes with radial-family comparator')
    res['shear']={}
    for j in (4,10):
        g=objects[j];b=bases[j];d,_,_=relation(g,g,b,b,shear(g));res['shear'][j]=d
        check(d['real_indeterminacy']>0 and not d['single_valued'],'base and radial preservation is not common-orbit quotient descent')
    bounded={}
    for j,k in ((4,9),(10,2)):
        g=objects[j];b=bases[j];p=g['points'][0];q=p.r
        def scale_coordinate(scale):
            D=eye(q);D.d[k][k]=scale
            return [lambda U:mm(D,U)]+[lambda U:U]*(len(g['points'])-1)
        f,A,B=relation(g,g,b,b,scale_coordinate(Z(2)));s,C,D=relation(g,g,b,b,scale_coordinate(Z(1)/Z(2)))
        check(f['real_all_affine_lifts']==f['real_admissible_lifts'] and s['real_all_affine_lifts']==s['real_admissible_lifts'], 'bounded invertible map and inverse preserve every actual admitted affine jet')
        check(f['real_indeterminacy']==2 and s['real_indeterminacy']==2, 'bounded two-real-coordinate blocks give actual multivalued quotients')
        check(f['total_relation'] and s['total_relation'],'each bounded relation is total but not a map')
        ad=ker(n.cat(B,-C));X=mm(A,ad.sub(0,A.c,0,ad.c));Y=mm(D,ad.sub(A.c,D.c,0,ad.c));
        multi=rank(stack([X,Y],ad.c))-rank(X)
        check(multi>0 and res[j]['1']['real_indeterminacy']==0,'relational composition strictly exceeds relation of inverse-composed reset')
        con,AC,BC=relation(g,g,b,b,[lambda u:u.C()]*len(g['points']))
        re,AR,BR=relation(g,g,b,b,[lambda u:(u+u.C()).scale(Z(1)/Z(2))]*len(g['points']))
        check(con['total_relation'] and con['single_valued'] and con['real_image']==con['real_source'] and AC!=BC,'bounded conjugation gives a different total descended map than identity')
        check(re['total_relation'] and re['single_valued'] and re['real_image']*2==re['real_source'],'bounded real projection has exact half real quotient rank')
        bounded[j]={'site':0,'spinor_coordinate':k,'scale2':f,'inverse':s,'composition_indeterminacy':multi,'conjugation':con,'real_projection':re}
    res['bounded_blocks']=bounded
    controls=[]
    try:relation(objects[10],objects[10],bases[10],bases[10],[lambda x:x.scale(Z(-1))]*len(objects[10]['points']))
    except AssertionError:controls.append('corrupted comparator base point square')
    else:raise AssertionError('base point control not rejected')
    out={'status':'PASS','comparator_cases':len(objects)*5+2+len(bounded)*4,'bounded_composition_cases':len(bounded),'counts':dict(COUNTS),'controls':controls,'results':res,
         'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()}
    # Normalize keys before deterministic sorting (source IDs and the shear family).
    out['results']={str(k):v for k,v in res.items()};Path(args.receipt).write_text(json.dumps(out,indent=2,sort_keys=True)+'\n')

if __name__=='__main__':main()
