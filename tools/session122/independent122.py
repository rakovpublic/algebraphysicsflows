#!/usr/bin/env python3
"""Independent Q(i) reconstruction from Wilson/gamma/G/M inputs.
Reuses only independent Python arithmetic, NOT Java outputs as premises.
Sign positivity is independently checked by exact Hermitian LDL pivots;
all overlap, index, Grassmann and spectral-square coefficients are rebuilt.
"""
import argparse,collections,datetime,hashlib,json,pathlib,sys
from fractions import Fraction as F
sys.path.insert(0,str(pathlib.Path(__file__).resolve().parents[1]/'session120'))
from independent120_c1 import M,Z,eye,dec,rank,kernel,rref,inv
counts=collections.Counter()
def check(ok,label):
 counts['assertions']+=1
 if not ok:raise AssertionError(label)
def eq(a,b,label):
 counts['matrix_equalities']+=1;counts['matrix_entries']+=a.r*a.c
 check(a==b,label)
def tr(a):return sum((a.d[i][i] for i in range(a.r)),Z())
def positive(a):
 eq(a,a.H(),'independent Hermitian positivity domain');b=a.copy()
 for k in range(b.r):
  check(b.d[k][k].i==0 and b.d[k][k].r>0,'independent strictly positive LDL pivot')
  for i in range(k+1,b.r):
   for j in range(k+1,b.r):b.d[i][j]=b.d[i][j]-b.d[i][k]*b.d[k][j]/b.d[k][k]
def poly(h,cs):
 p=M(h.r,h.c)
 for c in reversed(cs):p=p@h+eye(h.r).scale(Z(c))
 return p

def blockdiag(a,b):
 c=M(a.r+b.r,a.c+b.c);c.put(0,0,a);c.put(a.r,a.c,b);return c

def reconstruct(x):
 n=x['n']*x['q'];id=eye(n);g,G,dw,j=map(lambda k:dec(x[k]),['gamma','G','D_W','M']);a=F(x['spacing']);mass=F(x['mass']);check(a>0,'positive actual spacing');positive(G)
 eq(g@g,id,'grading involution');eq(g.H()@G,G@g,'weighted self-adjoint grading')
 h=g@(dw-id.scale(Z(mass)));eq(h,dec(x['H']),'Wilson kernel from actual input, not exported H as premise');eq(h.H()@G,G@h,'weighted Hermitian H')
 eps=poly(h,list(map(F,x['polynomial'])));eq(eps@eps,id,'independent polynomial exact involution');eq(eps.H()@G,G@eps,'weighted Hermitian sign');eq(eps@h,h@eps,'sign commutator');positive(G@h@eps);eq(eps,dec(x['epsilon']),'uniquely certified sign')
 d=(id+g@eps).scale(Z(1/a));eq(d,dec(x['D']),'overlap operator from actual source input');modified=eps.scale(Z(-1));eq(modified,dec(x['modified_gamma']),'derived modified grading');eq(modified@modified,id,'modified involution')
 eq(g@d+d@g,(d@g@d).scale(Z(a)),'GW');eq(d@modified+g@d,M(n,n),'opposite domain/codomain chirality intertwining')
 sharp=inv(G)@d.H()@G;eq(sharp,g@d@g,'gamma-Hermiticity');square=sharp@d;eq(square,d@sharp,'normality');eq(square,dec(x['spectral_square']),'positive spectral square')
 doubled=M(2*n,2*n);doubled.put(0,n,sharp);doubled.put(n,0,d);gm=M(2*n,2*n);gm.put(0,0,G);gm.put(n,n,G);eq(doubled,dec(x['spectral_double']),'auxiliary self-adjoint spectral construction');eq(gm,dec(x['doubled_metric']),'auxiliary doubled metric');eq(doubled.H()@gm,gm@doubled,'actual weighted self-adjoint spectral probe');eq(doubled@doubled,blockdiag(square,square),'spectral square theorem');check(tr(doubled)==Z() and tr(doubled@doubled)==Z(2)*tr(square),'odd/even doubled spectral moments')
 B=j.H()@G@d;eq(B,dec(x['raw_B']),'raw coefficient M dagger G D');H=(B-B.T()).scale(Z(F(x['alpha'])));eq(H,dec(x['odd_hessian']),'actual full Grassmann Hessian')
 zero=kernel(d);check(zero.c==x['zero_modes'],'independent kernel dimension, not species count');exported=dec(x['zero_basis']);eq(d@exported,M(n,zero.c),'exported zero basis lies in actual kernel');check(exported.c==zero.c and rank(exported)==zero.c,'complete independent kernel basis');eq(g@exported,exported@dec(x['zero_grading']),'actual kernel chirality representation')
 idx=tr(g-eps)/Z(2);check(idx.i==0 and idx.r.denominator==1,'integer index');check(idx==Z(F(x['index'])),'independent index');check(idx==tr(dec(x['zero_grading'])),'kernel index equality')
 # Recompute trace on an INDEPENDENT kernel basis instead of trusting the export.
 actual=M(zero.c,zero.c)
 for c in range(zero.c):
  rhs=g@M(n,1,[[zero.d[i][c]] for i in range(n)]);aug=M(n,zero.c+1);aug.put(0,0,zero);aug.put(0,zero.c,rhs);rr,piv=rref(aug);check(piv==list(range(zero.c)),'gamma invariance of independent kernel')
  for i in range(zero.c):actual.d[i][c]=rr.d[i][zero.c]
 check(tr(actual)==idx,'independent kernel trace proves index')
 f=poly(square,[F(2),F(-1),F(3,7)]);check(tr(f)==Z(F(x['spectral_polynomial'])),'reconstructed spectral-square polynomial trace')
 return {'label':x['label'],'dimension':n,'index':str(idx.r),'zero_modes':zero.c,'nonselfadjoint_operator':d!=sharp}

def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();path=pathlib.Path(a.export);data=json.loads(path.read_text());results=[reconstruct(x) for x in data['overlaps']]
 # The two certificate polynomials differ, but BOTH independently certified unique signs agree.
 by={x['label']:x for x in data['overlaps']}
 eq(dec(by['nonlocal_two_absolute_eigenvalues']['D']),dec(by['different_valid_certificate_same_operator']['D']),'certificate independence')
 check(by['index_control_0']['index']!=by['index_control_2']['index'],'finite equipped index variability; NOT CCDR underdetermination')
 r={'status':'PASS','scope':'Specified equipped finite source certificates only; no physical source/family/chirality/gauge/global adoption','export_sha256':hashlib.sha256(path.read_bytes()).hexdigest(),'counts':dict(counts),'cases':results,'utc':datetime.datetime.now(datetime.timezone.utc).isoformat()};pathlib.Path(a.receipt).write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2))
if __name__=='__main__':main()
