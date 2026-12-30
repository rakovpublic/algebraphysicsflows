#!/usr/bin/env python3
"""Reconstruct affine edge equations and the two different projective profile domains from raw charts."""
import argparse, hashlib, itertools, json
from pathlib import Path
from independent124 import (ROOT,n,M,Z,mm,eye,inv,col,cols,rows,dec,horizontal,norm,flatten,
                            echelon,tensor_rows,sparse_kernel as ker,sparse_rank as rank,check,COUNTS)
from independent124 import arithmetic, enumerate_arrows

def image(x):
    # First independent columns: exact pivot columns obtained as the nonfree coordinates.
    return cols([col(x,i) for i in sorted(echelon(x))],x.r)

def same(a,b):
    return a.r==b.r and rank(a)==rank(b)==rank(n.cat(a,b))

def stack(xs,c):return rows([r for a in xs for r in a.d],c)

def left(x):return mm(inv(mm(x.H(),x)),x.H())

ODD=[m for m in range(32) if m not in n.EVEN]
G=[M(16,16,[[g.d[m][j] for j in n.EVEN] for m in ODD]) for g in n.W+n.A]
def sign(m):
    reverse=m.bit_count()*(m.bit_count()-1)//2
    wedge=sum(((31^m)&((1<<i)-1)).bit_count() for i in range(5) if m>>i&1)
    return (-1)**(reverse+wedge)
PAIR=M(16,16,[[Z(sign(m)) if (m^j)==31 else Z() for j in ODD] for m in n.EVEN])
BETA=[mm(PAIR,G[(i+5)%len(G)]) for i in range(len(G))]

def at(p):return rows([mm(p.T(),b).d[0] for b in BETA],p.r)

def annihilation(p):return cols([mm(g,p) for g in G],len(ODD))

def local(p):
    H=horizontal(p); B=at(p); T=ker(B); Y=annihilation(p); L=ker(Y)
    check(mm(B,p).iszero() and L.c*2==len(G),'pure nonzero point and maximal annihilator')
    YL=image(Y); lt=left(YL); sels=sorted(echelon(Y))
    def d(u):
        R=mm(annihilation(u),L); c=mm(lt,R); v=M(Y.c,L.c)
        for j,k in enumerate(sels):v.d[k]=[-x for x in c.d[j]]
        check((mm(Y,v)+R).iszero(),'exact differentiated Clifford annihilation')
        return v
    data=[d(col(T,j)) for j in range(T.c)]; return B,T,left(T),L,data,H

def obj(src):
    points=[n.nativepoint(v)[1] for v in src['vertices']]; q=points[0].r;k=len(points);labels=cols(points,q)
    check(labels==dec(src['labels']),'raw chart labels')
    W=image(labels); A=mm(left(W),labels); r=W.c
    LK=[local(p) for p in points]; null=M(1,q); eqs=[]; hor=[]
    for i,(B,T,U,L,d,H) in enumerate(LK):
        for row in B.d:
            blocks=[null.d[0]]*k;blocks[i]=row;eqs.append([a for b in blocks for a in b])
        blocks=[null.d[0]]*k;blocks[i]=points[i].H().d[0];hor.append([a for b in blocks for a in b])
    for x,y in src['edges']:
        b,T,u,L,d,H=LK[x]; bb,TT,uu,LL,dd,HH=LK[y]; D=n.cat(L,LL); C=ker(D.T()).T(); K=ker(D)
        check(mm(b,points[y]).iszero() and rank(D)==7,'actual edge mixed zero and rank seven')
        def side(d,T,L,LL,beta,U,right):
            ds=[flatten(mm(C,mm(n.cat(M(L.r,L.c),v) if right else n.cat(v,M(LL.r,LL.c)),K))) for v in d]
            return mm(stack([mm(beta,T),cols(ds,C.r*K.c)],T.c),U)
        X=side(d,T,L,LL,bb,u,False); Y=side(dd,TT,L,LL,b,uu,True)
        for a,b in zip(X.d,Y.d):
            blocks=[null.d[0]]*k;blocks[x]=a;blocks[y]=b;eqs.append([z for w in blocks for z in w])
    E=rows(eqs,k*q); F=rows(hor,k*q)
    # Site-major evaluation U_v=C A_v, with C flattened spin-major.
    J=rows([row for i in range(k) for row in tensor_rows(eye(q),col(A,i).T())],q*r)
    def horiz(v):
        return stack([mm(H,v.sub(i*q,q,0,v.c)) for i,(*_,H) in enumerate(LK)],v.c)
    affine=mm(J,ker(mm(E,J))); fixed=affine.c; strict=mm(J,ker(mm(stack([E,F],q*k),J)))
    projected=image(horiz(affine)); full=image(horiz(ker(E))); radial=fixed-projected.c
    check(mm(E,projected).iszero() and mm(F,projected).iszero() and mm(F,strict).iszero(),'radial quotient lands in actual horizontal incidence tangent')
    check(rank(n.cat(projected,strict))==projected.c,'strict horizontal subspace lies in projectivized generated profile')
    check(full.c==q*k-rank(E)-k,'all unrestricted label radials in affine incidence kernel')
    orbit=cols([flatten(mm(g,labels).T()) for g in n.SP],q*k)
    check(mm(E,orbit).iszero(),'all complexified Spin orbit velocities satisfy actual affine edge equations')
    project_orbit=image(horiz(orbit)); check(rank(n.cat(projected,project_orbit))==projected.c,'common Spin orbit belongs to pre-quotient generated profile')
    # Pointwise radial gauge is separately killed, not confused with the diagonal orbit.
    rad=cols([flatten(cols([p if i==j else M(q,1) for i,p in enumerate(points)],q).T()) for j in range(k)],q*k)
    check(mm(E,rad).iszero() and horiz(rad).iszero(),'label radials satisfy all actual affine incidence equations and quotient to zero')
    stab=ker(n.equations(points)); ys=[n.lin(n.SP,col(stab,j)) for j in range(stab.c)]
    o=project_orbit.c; FQ=image(n.cat(project_orbit,projected)); dim=FQ.c-o
    C=FQ.sub(0,FQ.r,o,dim); inverse=left(FQ) if dim else None; matrices=[]
    for x in ys:
        eigen=[mm(p.H(),mm(x,p)).d[0][0]/norm(p) for p in points]
        check(len(set(eigen))==1,'common compact ray character')
        y=x-eye(q).scale(eigen[0]);
        for B in [projected,strict,project_orbit]:
            acted=stack([mm(y,B.sub(i*q,q,0,B.c)) for i in range(k)],B.c)
            check(rank(n.cat(B,acted))==B.c,'projectivized domain, strict domain and orbit are invariant')
        if dim:
            action=stack([mm(y,C.sub(i*q,q,0,dim)) for i in range(k)],dim)
            c=mm(inverse,action);check(mm(FQ,c)==action,'full exact quotient action reconstruction')
            matrices.append(c.sub(o,dim,0,dim))
    # Export the actual small quotient matrices in the derived pivot-complement chart.
    fixed_dim=dim-rank(stack(matrices,dim)) if dim else 0
    image_dim=rank(cols([flatten(x) for x in matrices],dim*dim)) if dim else 0
    for i,j in itertools.combinations(range(len(matrices)),2):
        z=n.bracket(col(stab,i),col(stab,j)); c=mm(left(stab),z); check(mm(stab,c)==z,'actual stabilizer bracket in computed basis')
        check(mm(matrices[i],matrices[j])-mm(matrices[j],matrices[i])==n.lin(matrices,c),'exact induced quotient bracket')
    def encoded(x):return [[[str(z.r),str(z.i)] for z in row] for row in x.d]
    # Export small rational witness statistics rather than producer flags.
    d={'affine_rank':rank(E),'full_projective':full.c,'generated_affine':fixed,'generated_radial':radial,
       'projectivized_generated':projected.c,'strict_horizontal_generated':strict.c,
       'lost_by_horizontal_first':projected.c-strict.c,'common_spin_orbit':project_orbit.c,
       'non_orbit_first_order_quotient':projected.c-project_orbit.c,
       'orbit_directions_lost_by_horizontal_first':rank(n.cat(project_orbit,strict))-strict.c,
       'quotient_isotropy_fixed_dimension':fixed_dim,'quotient_isotropy_image_dimension':image_dim,
       'quotient_isotropy_matrices':[encoded(x) for x in matrices],
       'ambient_stabilizer_basis_for_quotient_matrices':encoded(stab) if dim else []}
    return dict(src=src,points=points,full=full,affine=affine,proj=projected,strict=strict,orbit=project_orbit,summary=d,eqs=E,hor=F)

def pull(B,m,q):return stack([B.sub(j*q,q,0,B.c) for j in m],B.c)

def main():
    ap=argparse.ArgumentParser();ap.add_argument('--receipt',required=True);args=ap.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json'
    catalog={z['source']['complex']:z['source'] for z in json.loads(raw.read_text())['configurations']};obs={}
    for i in catalog:
        print('source',i,flush=True);obs[i]=obj(catalog[i]);print(obs[i]['summary'],flush=True)
    arrows=[]; q=len(n.EVEN)
    for (i,j), maps in enumerate_arrows(obs).items():
        for m in maps:
            f,t=obs[i],obs[j];r={}
            for k in ['full','affine','proj','strict','orbit']:
                p=pull(t[k],m,q);r[k]=rank(p);check(rank(n.cat(f[k],p))==f[k].c,'actual arrow preserves each native profile and orbit domain')
            projected=pull(t['proj'],m,q);a=rank(n.cat(projected,f['orbit']))-f['orbit'].c
            r['quotient']={'rank':a,'kernel':t['proj'].c-t['orbit'].c-a,'cokernel':f['proj'].c-f['orbit'].c-a}
            arrows.append(dict(source=i,target=j,vertices=m,ranks=r))
    for a,b in itertools.product(arrows,arrows):
        if a['target']!=b['source']:continue
        m=tuple(b['vertices'][i] for i in a['vertices']);B=obs[b['target']]['proj'];
        check(pull(pull(B,b['vertices'],q),a['vertices'],q)==pull(B,m,q),'projectivized profile composition')
    # A corrupted differential or a strict/projectivized conflation must be detected.
    controls=[]
    def reject(name,test):
        if test:raise AssertionError('accepted '+name)
        controls.append(name)
    check(any(o['summary']['lost_by_horizontal_first'] for o in obs.values()),'actual strict versus projectivized inequivalence')
    z=next(o for o in obs.values() if o['summary']['lost_by_horizontal_first']);reject('replace quotient-first by horizontal-first',same(z['strict'],z['proj']))
    A=z['proj'];corrupt=M(A.r,A.c,A.d)
    for i in range(q):corrupt.d[i][0]+=z['points'][0].d[i][0]
    reject('radial leakage after horizontalization',mm(z['hor'],corrupt).iszero())
    non=next(e for e in arrows if e['source']!=e['target']);m=list(non['vertices']);m[0]=m[1]
    reject('bad parent label pullback',[obs[non['target']]['points'][j] for j in m]==obs[non['source']]['points'])
    report={'status':'PASS','counts':dict(COUNTS),'corruptions_rejected':controls,'sources':{i:x['summary'] for i,x in obs.items()},'arrows':arrows,
            'source_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()}
    Path(args.receipt).write_text(json.dumps(report,indent=2,sort_keys=True)+'\n')

if __name__=='__main__':main()
