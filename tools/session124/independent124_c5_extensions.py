#!/usr/bin/env python3
"""Exact lift/obstruction spaces for source-changing arrows, reconstructed from charts."""
import argparse,hashlib,itertools,json
from pathlib import Path
from independent124_c2 import ROOT,M,n,mm,col,eye,check,COUNTS,obj,rank,ker,enumerate_arrows,arithmetic
from independent124_c1 import stack,image,left,pull,tensor_rows,rows,echelon


def frames(g):
    q=g['points'][0].r;nv=len(g['points']);P=M(q,0)
    for p in g['points']:P=n.cat(P,p)
    W=image(P);A=mm(left(W),P); L=rows([r for j in range(nv) for r in tensor_rows(eye(q),col(A,j).T())],q*W.c)
    E=g['eqs']; C=E.sub(0,10*nv,0,E.c);mixed=[C];
    for h in range(len(g['src']['edges'])):mixed.append(E.sub(10*nv+19*h,10,0,E.c))
    C2=stack(mixed,E.c)
    return L,[M(0,E.c),C,C2,E,stack([E,g['hor']],E.c)]


def obstruction(target, fine, equations, J, q):
    # Lift target using the unrestricted profile, then test residual modulo the equations of invisible new-site lifts.
    if equations.r==0:return 0,0
    K=ker(fine);X=mm(equations,mm(J,K)); U=ker(X.T()).T();
    js=sorted(echelon(fine));d=len(js);B=image(fine);C=M(fine.c,d)
    for i,j in enumerate(js):C.d[j][i]=eye(d).d[i][i]
    section=mm(C,mm(left(B),target));check(mm(fine,section)==target,'actual unrestricted generated extension covers coarser profile')
    E=mm(mm(U,equations),mm(J,section));return rank(E),rank(X)


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();arithmetic.enable_exact_zero_reuse()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';G={r['source']['complex']:obj(r['source']) for r in json.loads(raw.read_bytes())['configurations']};A=enumerate_arrows(G);F={i:frames(g) for i,g in G.items()};q=next(iter(G.values()))['points'][0].r
    out=[];caps={}
    for (i,j),ms in sorted(A.items()):
        print(i,j,flush=True)
        for m in ms:
            f,g=G[i],G[j];J,eqs=F[j];rawres=pull(J,m,q); ranks=[]
            for name in ['affine','proj','strict','full','orbit']:
                V=pull(g[name],m,q);r=rank(V);check(rank(n.cat(f[name],V))==f[name].c,'actual restriction image lies in correct coarse jet domain');
                ranks.append([g[name].c,r,g[name].c-r,f[name].c-r])
            rawfree=J.c-rank(rawres);check(rawfree==J.c-F[i][0].c,'relative raw freedom only from source label-span growth')
            defects=[];freed=[]
            T=f['affine']
            for H in eqs[:4]:
                k=ker(mm(H,J));Z=mm(rawres,k);loss=T.c-(rank(Z)+T.c-rank(n.cat(Z,T)));fr=k.c-rank(Z)
                if i!=j:
                    obs,az=obstruction(T,rawres,H,J,q);check(loss==obs,'image extension loss equals explicit relative residual obstruction');check(rawfree-az==fr,'relative profile freedom lost precisely to new equations');
                defects.append(loss);freed.append(fr)
            check(defects==sorted(defects) and freed==sorted(freed,reverse=True),'successive constraints restrict domain and free lifts monotonically')
            check(defects[-1]==ranks[0][3] and freed[-1]==ranks[0][2],'independent raw obstruction calculation gives affine restriction kernel and cokernel')
            omitted=set(range(len(g['points'])))-set(m); zero=M(len(g['points'])*q,T.c)
            for h,v in enumerate(m):zero.d[v*q:(v+1)*q]=T.d[h*q:(h+1)*q]
            zdef=rank(n.cat(g['affine'],zero))-g['affine'].c
            out.append({'source':i,'target':j,'vertices':m,'ranks':ranks,'raw_freedom':rawfree,'obstruction_filtration':defects,'relative_kernel_filtration':freed,'zero_fill_defect':zdef,'omitted':sorted(omitted)})
            caps[(i,j,tuple(m))]=[pull(g['affine'],m,q),g['affine'],f['affine']]
    seq=[]
    for (i,j,a),(j0,k,b) in itertools.product(caps,caps):
        if j!=j0:continue
        c=tuple(b[v] for v in a);check((i,k,c) in caps,'actual label composition retains parent chart');
        B,S,T=caps[i,j,a];C,U,V=caps[j,k,b];D,_,_=caps[i,k,c];r,s,t=rank(B),rank(C),rank(D)
        check(pull(C,a,q)==D,'actual affine restriction composition')
        middle_ker=ker(B); Gc=mm(left(S),C); intersection=rank(Gc)+middle_ker.c-rank(n.cat(Gc,middle_ker));
        # B is a restriction basis of the middle object on the coarse rows; its kernel is in S coordinates.
        lost=middle_ker.c-intersection;additional=r-t
        check(lost>=0 and additional>=0,'rank monotonicity of sequential liftability')
        check(additional==(S.c-s)-lost,'cokernel image quotient by middle-kernel equals the new coarse obstruction')
        seq.append([i,j,k,r,s,t,additional]);
    Path(args.receipt).write_text(json.dumps({'status':'PASS','domains':['affine','projective','strict','full','orbit'],'stages':['raw_profile','pure','mixed','rank_seven'],'arrow_cases':len(out),'composition_cases':len(seq),'arrows':out,'compositions':seq,'counts':dict(COUNTS),'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},sort_keys=True,indent=2)+'\n')

if __name__=='__main__':main()
