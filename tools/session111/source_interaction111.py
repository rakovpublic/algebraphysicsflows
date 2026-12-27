#!/usr/bin/env python3
"""Extended D gate: reconstruct native tensor and complete source-to-D pullback.
Consumes byte-authenticated accepted C3 factors; no old Schur/CAR/type census.
No JSON claim proves Java private parent identity.
"""
import argparse,json,hashlib,itertools,traceback
from pathlib import Path
from fractions import Fraction as F
import sympy as S
I=S.I
counts={'identities':0,'entries':0,'semantic':0,'private_parent_checks':0}
def ck(b,s):
 if not b:raise AssertionError(s)
 counts['semantic']+=1
def eq(a,b,s):
 ck(a.shape==b.shape,s+' shape');c=(a-b).applyfunc(S.expand);ck(not any(c),s);counts['identities']+=1;counts['entries']+=a.rows*a.cols
def cm(a):return S.SparseMatrix([[S.Rational(z[0])+I*S.Rational(z[1]) for z in r] for r in a])
def rm(a):return S.SparseMatrix([[S.Rational(z) for z in r] for r in a])
def frac(x):return F(int(S.numer(x)),int(S.denom(x)))
def realmat(a):
 out={}
 for (i,j),z in a.todok().items():
  for b,v in enumerate(S.expand_complex(z).as_real_imag()):
   if v:out[2*(a.cols*i+j)+b]=frac(v)
 return out
class Span:
 def __init__(self):self.p={}
 def rem(self,x):
  x=dict(x)
  for lead in sorted(self.p):
   f=x.get(lead,F(0))
   if not f:continue
   for j,v in self.p[lead].items():
    z=x.get(j,F(0))-f*v
    if z:x[j]=z
    elif j in x:del x[j]
  return x
 def add(self,x):
  r=self.rem(x)
  if not r:return False
  k=min(r);v=r[k];self.p[k]={j:z/v for j,z in r.items()};return True

def pack(ds):
 out={}
 for ab,a in enumerate(ds):
  for (i,j),v in a.todok().items():
   v=S.expand(v)  # canonical Gaussian-rational values, not structural expression equality
   if v:out[(i*32+j)*9+ab]=v
 return out
def realpack(ds):
 out={}
 for k,z in pack(ds).items():
  for b,v in enumerate(S.expand_complex(z).as_real_imag()):
   if v:out[2*k+b]=frac(v)
 return out
def unpack(c):
 out=[S.zeros(32) for _ in range(9)]
 for k,r,i in c:
  k=int(k);site=k//9;out[k%9][site//32,site%32]=S.Rational(r)+I*S.Rational(i)
 return [S.SparseMatrix(a) for a in out]
def lin(bs,x):return sum((a*x[i] for i,a in enumerate(bs)),S.zeros(bs[0].rows,bs[0].cols))
def ybasis():
 out=[]
 for a in range(3):
  for b in range(a,3):
   for z in [1,I]:
    Y=S.zeros(3);Y[a,b]=Y[b,a]=z;out.append(Y)
 return out
def yrank(A):return A.applyfunc(S.re).col_join(A.applyfunc(S.im)).rank()
def weak(ds):
 W=S.zeros(2,36)
 for t,(l,r) in enumerate([(0,8),(0,11),(6,14),(6,15)]):
  for a in range(3):
   for b in range(3):
    u,v=ds[3*a+b][l,r],ds[3*a+b][l+1,r];j=9*t+3*a+b
    W[0,j],W[1,j]=(u,v) if t%2==0 else (S.conjugate(v),-S.conjugate(u))
 return W
off=[0,6,8,11,14,15,16,22,24,27,30,31];dim=[6,2,3,3,1,1]*2
def sector(i):return next(s for s in range(12) if off[s]<=i<off[s]+dim[s])
def orbit(s,t):return min(12*s+t,12*t+s,12*((s+6)%12)+(t+6)%12,12*((t+6)%12)+(s+6)%12)
def no_comp(ds):
 ok={orbit(*st) for st in [(0,2),(0,3),(1,4),(1,5),(4,10)]}
 return all(orbit(sector(k//9//32),sector(k//9%32)) in ok for k in pack(ds))

def run(a):
 root=Path(a.source);d=json.loads(Path(a.export).read_text());freeze=json.loads(Path(a.freeze).read_text())
 for n,h in freeze['files'].items():ck(hashlib.sha256((root/n).read_bytes()).hexdigest()==h,'frozen '+n)
 path=root/'groupimp/src/test/resources/session108';basisbytes=(path/'C3_FROZEN_BASIS_POST_C3.tsv').read_bytes();factorbytes=(path/'C3_ORBIT_FACTORS_POST_C3.tsv').read_bytes();ck(hashlib.sha256(basisbytes).hexdigest()=='874b86717a904408b9e4ca5adaeecbca079a78755a94bce45c03d433b868a50c','accepted full C3 bytes');ck(hashlib.sha256(factorbytes).hexdigest()=='83497066ca3a7708b19b3c6ea67c5f1057312e8416d3378149a1c6de52a2e176','accepted full family factors')
 parts={};cur=None
 for l in basisbytes.decode().splitlines():
  s=l.split('\t')
  if s[0]=='M':cur=S.zeros(int(s[3]),int(s[4]));parts.setdefault(s[1],[]).append(cur)
  elif len(s)==4 and s[0].isdigit():cur[int(s[0]),int(s[1])]=S.Rational(s[2])+I*S.Rational(s[3])
 G,J,Gamma=[cm(d[n]) for n in ['metric','J','Gamma']];eq(G,parts['metric'][0],'actual frozen metric');eq(J,parts['J'][0],'actual frozen J');eq(Gamma,parts['Gamma'][0],'actual frozen Gamma');Gi=G.inv();bar=lambda x:J*x.conjugate()*J;adj=lambda x:Gi*x.conjugate().T*G
 ev=[x for x in range(32) if x.bit_count()%2==0];od=[x for x in range(32) if x.bit_count()%2];B=S.zeros(16)
 for i,x in enumerate(ev):
  for j,y in enumerate(od):
   if not x&y and x|y==31:
    w=sum((y&((1<<k)-1)).bit_count() for k in range(5) if x>>k&1);B[i,j]=(-1)**((x.bit_count()*(x.bit_count()-1)//2+w)%2)
 def op(k,x):
  i=k%5;sgn=(-1)**((x&((1<<i)-1)).bit_count())
  if k<5:return None if x>>i&1 else (x|1<<i,sgn)
  return (x^(1<<i),sgn) if x>>i&1 else None
 beta=[]
 for a0 in range(10):
  C=S.zeros(16)
  for j,x in enumerate(ev):
   z=op((a0+5)%10,x)
   if z:C[od.index(z[0]),j]=z[1]
  beta.append(B*C);eq(beta[-1],cm(d['polarization'][a0]),'actual native beta '+str(a0));eq(beta[-1],beta[-1].T,'symmetric beta')
 C=cm(d['fock_map']);ck(C.rank()==16,'actual full native chiral bookkeeping rank');eq(C*Gamma,-C,'same physical Gamma bookkeeping, no physical chirality inference')
 As=[];Ds=[]
 for r in range(10):
  m=r//2;z=1 if r%2==0 else I;P=z*beta[m+5]+S.conjugate(z)*beta[m];A=Gi*J*C.T*P*C;D=A+bar(A);As.append(A);Ds.append(D);eq(A,cm(d['raw_amplitudes'][r]),'raw amplitude');eq(D,cm(d['raw_basis'][r]),'raw D');eq(D,adj(D),'selfadjoint');eq(D,bar(D),'real');eq(D*Gamma,-Gamma*D,'odd')
 span=Span()
 for b in parts['D_basis']:ck(span.add(realmat(S.SparseMatrix(b))),'accepted independent C3 basis')
 rem=[span.rem(realmat(S.SparseMatrix(x))) for x in Ds];keys=sorted(set().union(*(x.keys() for x in rem)));R=S.Matrix([[S.Rational(x.get(k,F(0))) for x in rem] for k in keys]);eq(R,rm(d['residual']),'ENTIRE first-order quotient residual');H=rm(d['admission']);ck(R.rank()==6 and H.shape==(10,4) and H.rank()==4,'maximal derived source plane');eq(R*H,S.zeros(R.rows,4),'all and only first-order source vectors')
 pairs=list(itertools.combinations(range(10),2));rows=[]
 for i in range(R.rows):
  for j in range(4):rows.append([2*(R[i,p]*H[q,j]-R[i,q]*H[p,j]) for p,q in pairs])
 E=S.Matrix(rows);Z=rm(d['stabilizer']);ck(E.rank()==24 and Z.shape==(45,21) and Z.rank()==21,'complete native stabilizer, not SM12');eq(E*Z,S.zeros(E.rows,21),'stabilizer kernel');g,j=d['breaking'];p,q=pairs[g];v=S.zeros(10,1);v[p]=2*H[q,j];v[q]=-2*H[p,j];ck(any(R*v),'actual native symmetry-breaking witness')
 for g,(X,V) in enumerate(zip(d['physical_gauge'],d['vector_gauge'])):
  X,V=cm(X),rm(V)
  for j,D in enumerate(Ds):eq(X*D-D*X,lin(Ds,V[:,j]),'full raw gauge covariance')
  eq(R*V*H,S.zeros(R.rows,4),'source admission gauge covariance')
 # Reconstruct282 from authenticated K seeds, including all complementary orbits.
 seeds=[];ends=[];cur=None
 for l in factorbytes.decode().splitlines():
  t=l.split('\t')
  if t[0]=='K':cur=S.zeros(int(t[4]),int(t[5]));seeds.append(cur);ends.append((int(t[1]),int(t[2])))
  elif t[0]=='E':cur[int(t[1]),int(t[2])]=S.Rational(t[3])+I*S.Rational(t[4])
 fspan=Span();fcols=[]
 def project(B,Y):
  BA,BB,BBA=adj(B),bar(B),bar(adj(B));return [B*Y[a,b]+BA*S.conjugate(Y[b,a])+BB*S.conjugate(Y[a,b])+BBA*Y[b,a] for a in range(3) for b in range(3)]
 for seed,(s,t) in zip(seeds,ends):
  bb=S.zeros(32)
  for i in range(seed.rows):
   for j in range(seed.cols):bb[off[s]+i,off[t]+j]=seed[i,j]
  for a0 in range(3):
   for b0 in range(3):
    for z in [1,I]:
     y=S.zeros(3);y[a0,b0]=z;ds=project(bb,y)
     if fspan.add(realpack(ds)):fcols.append(ds)
 ck(len(fcols)==282,'whole282 independently expanded');ck(len(d['family_basis'])==282,'export282')
 for a0,b0 in zip(fcols,d['family_basis']):ck(pack(a0)==pack(unpack(b0)),'actual C3 family basis entry identity')
 raw=lambda A,Y:[A*Y[a,b]+bar(A)*S.conjugate(Y[a,b]) for a in range(3) for b in range(3)]
 hm,ym=cm(d['h_map']),cm(d['coefficient_map']);ck(yrank(hm)==4 and yrank(ym)==12,'injective real source and family factors')
 for r in range(4):
  A=lin(As,H[:,r])
  for t,Y in enumerate(ybasis()):
   ds=raw(A,Y);ck(not fspan.rem(realpack(ds)),'universal complete-domain membership');ck(no_comp(ds),'universal complementary zero without projection');eq(weak(ds),hm[:,r]*ym[:,t].T,'universal bilinear common weak-line factorization')
 for c in d['cases']:
  x=S.Matrix([S.Rational(z) for z in c['x']]);Y=cm(c['Y']);ds=raw(lin(As,x),Y);ck(pack(ds)==pack(unpack(c['raw'])),'actual full source point');ad=not any(R*x);ck(ad==c['admitted'],'actual source admission');inside=not fspan.rem(realpack(ds));ck(inside==c['full_admitted'],'whole-domain rather than selected-block membership')
  if inside:
   coords=[S.Rational(z) for z in c['coordinates']];out=[S.zeros(32) for _ in range(9)]
   for k,z in enumerate(coords):
    if z:
     for j in range(9):out[j]+=z*fcols[k][j]
   ck(pack(out)==pack(ds),'entire282 reconstruction');eq(weak(ds),cm(c['W']),'complete weak extraction');ck((weak(ds).rank()==1 and no_comp(ds))==c['active'],'actual active predicate')
  else:ck(c['coordinates'] is None and c['W'] is None,'no silent projection on rejected source')
 for n in ['native_full_SM_derived','source_gauge_lift_derived','AD150_repaired']:ck(d[n] is False,'no promotion '+n)
 ck(d['fixed_lift_assumed'] and d['family_rank_three_supplied'] and d['nodes']==65,'actual equipped scope / same graph')
 return {'status':'PASS','counts':counts,'admitted_source_dimension':4,'native_stabilizer_dimension':21,'full_D_dimension':282,'universal_source_family_basis_pairs':48,'cases':len(d['cases']),'scope':'actual native polarization channel on supplied frozen lift; maximal first-order source plane and universal one-doublet pullback, NOT full native structural SM','export_sha256':hashlib.sha256(Path(a.export).read_bytes()).hexdigest()}
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--source',required=True);p.add_argument('--export',required=True);p.add_argument('--freeze',required=True);p.add_argument('--receipt',required=True);a=p.parse_args()
 try:r=run(a)
 except Exception as ex:r={'status':'FAILED','error':str(ex),'traceback':traceback.format_exc(),'counts':counts}
 Path(a.receipt).write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2));raise SystemExit(0 if r['status']=='PASS' else 1)
