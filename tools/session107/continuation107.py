#!/usr/bin/env python3
"""Single fresh continuation gate. No production imports or old theorem replay.
Uses only the earlier independent Fraction arithmetic helpers, never its main.
"""
import json,sys,hashlib,itertools,math
from pathlib import Path
from fractions import Fraction as F
from independent107 import (Z,O,I,add,sub,neg,mul,conj,cm,zero,eye,trans,bar,plus,scale,prod,comm,rank,realflat,invert_qi,sparse,spadd,spmul,spadj,sj)
COUNTS={'equations':0,'entry_comparisons':0,'semantic':0}
def ck(v,label,kind='equations'):
 COUNTS[kind]+=1
 if not v:raise AssertionError(label)
def eq(a,b,label):
 ck(len(a)==len(b) and all(len(x)==len(y) for x,y in zip(a,b)),label+' shape')
 for ar,br in zip(a,b):
  for x,y in zip(ar,br):ck(x==y,label,'entry_comparisons')
def crank(A):
 if not A or not A[0]:return 0
 rows=[]
 for r in A:rows.extend([[x[0] for x in r]+[-x[1] for x in r],[x[1] for x in r]+[x[0] for x in r]])
 return rank(rows)//2
def rr(a):return [[F(x) for x in r] for r in a]
def ma(a,b):
 c=dict(a)
 for r,z in b.items():
  c[r]=add(c.get(r,Z),z)
  if c[r]==Z:del c[r]
 return c
def mn(a):return {r:neg(z) for r,z in a.items()}
def mm(a,b):
 c={}
 for r,z in a.items():
  for s,w in b.items():
   g=math.gcd(r,s);t=(r//g)*(s//g);c=ma(c,{t:mul(mul(z,w),(F(g),F(0)))})
 return c
def mc(a):return {r:conj(z) for r,z in a.items()}
def mo(z):return {} if z==Z else {1:z}
def me(z,rs):
 a={}
 for mask,pair in enumerate(z):
  v=mo((F(pair[0]),F(pair[1])))
  for j,r in enumerate(rs):
   if mask>>j&1:v=mm(v,{int(r):O})
  a=ma(a,v)
 return a
def mf(a,rs):return [[me(z,rs) for z in r] for r in a]
def mq(a):return [[mo(z) for z in r] for r in a]
def mid(n):return mq(eye(n))
def mp(a,b):
 c=[[{} for j in range(len(b[0]))] for i in range(len(a))]
 for i,r in enumerate(a):
  for k,z in enumerate(r):
   if z:
    for j,w in enumerate(b[k]):
     if w:c[i][j]=ma(c[i][j],mm(z,w))
 return c
def mb(a):return [[mc(z) for z in r] for r in a]
def adj(a):return trans(mb(a))
def block(A,s,ds,off):return [r[off[s]:off[s]+ds[s]] for r in A[off[s]:off[s]+ds[s]]]
def fo_complete(d):
 P=list(map(cm,d['pi']));G=cm(d['metric']);Gi=invert_qi(G);J=cm(d['J']);R=[prod(J,prod(bar(prod(Gi,prod(trans(bar(a)),G))),J)) for a in P]
 ds=[6,2,3,3,1,1]*2;off=[0,6,8,11,14,15,16,22,24,27,30,31]
 one=[];three=0;covered=set();gamma=cm(d['Gamma'])
 for b in d['blocks']:
  s,t=b['s'],b['t'];m,n=ds[s],ds[t];sp,tp=(s+6)%12,(t+6)%12;key=min(s*12+t,t*12+s,sp*12+tp,tp*12+sp);covered.add(key)
  ps=[block(a,s,ds,off) for a in P];pt=[block(a,t,ds,off) for a in P];rs=[block(a,s,ds,off) for a in R];rt=[block(a,t,ds,off) for a in R];rows=set()
  for a in range(len(P)):
   for c in range(len(R)):
    pr=prod(pt[a],rt[c]);rp=prod(rs[c],ps[a])
    for i in range(m):
     for j in range(n):
      row=[]
      for u in range(m):
       for v in range(n):
        z=sub(neg(mul(ps[a][i][u],rt[c][v][j])),mul(rs[c][i][u],pt[a][v][j]))
        if i==u:z=add(z,pr[v][j])
        if v==j:z=add(z,rp[i][u])
        row.append(z)
      if any(z!=Z for z in row):rows.add(tuple(row))
  rows=list(rows);K=list(map(cm,b['kernel']));ck(len(K)==m*n-crank(rows),'complete block first-order nullity')
  flat=[[z for r in k for z in r] for k in K];ck(crank(flat)==len(K),'independent block kernel')
  for x in flat:
   for r in rows:
    z=Z
    for a,c in zip(r,x):z=add(z,mul(a,c))
    ck(z==Z,'full block FO equation')
  if sp!=t:ck(b['three']==18*len(K),'general M3 coefficient dimension')
  else:ck(b['three']%6==0,'symmetric/alternating family coefficient dimension')
  three+=b['three']
 expected=set()
 for s in range(12):
  for t in range(s+1,12):
   if gamma[off[s]][off[s]]!=gamma[off[t]][off[t]]:expected.add(min(s*12+t,t*12+s,((s+6)%12)*12+(t+6)%12,((t+6)%12)*12+(s+6)%12))
 ck(expected==covered,'every odd star/J orbit represented');ck(three==d['family_dimension'],'total factored K3 dimension')
 basis=list(map(cm,d['D_basis']));ck(rank([realflat(x) for x in basis])==len(basis),'independent complete real D basis')
 for D in basis:
  eq(prod(Gi,prod(trans(bar(D)),G)),D,'D metric star');eq(prod(J,prod(bar(D),J)),D,'D reality');eq(plus(prod(D,gamma),prod(gamma,D)),zero(32,32),'D odd')
 # Reconstruct unimodular lift, not a copied hypercharge table.
 piM=zero(32,32)
 for i in range(3):piM=plus(piM,P[7+8*i])
 traces=[sum((a[i][i][1] for i in range(32)),F(0)) for a in (P[1],piM)];ck(rr(d['central_trace'])==[traces],'actual central trace equation')
 a,b=d['central_lift'];ck(traces[0]*a+traces[1]*b==0 and math.gcd(a,b)==1,'primitive central lift')
 Y=plus(scale(plus(P[1],prod(J,prod(bar(P[1]),J))),(a,0)),scale(plus(piM,prod(J,prod(bar(piM),J))),(b,0)))
 ck([Y[off[s]][off[s]][1] for s in [0,8,9,1,11,10]]==list(map(F,d['field_weights'])),'actual field charges')
def geometry(d):
 for e in d['adapters']:
  rs=list(map(F,e['radicands']));B=mf(e['source_frame'],rs);C=mf(e['target_frame'],rs);O4=mf(e['orthogonal'],rs);S=mf(e['spin'],rs);W=mf(e['weyl'],rs)
  gs=mq([[(F(z),F(0)) for z in r] for r in e['source_gram']]);gt=mq([[(F(z),F(0)) for z in r] for r in e['target_gram']]);T=[[{} for j in range(4)] for i in range(4)]
  for k,x in enumerate(e['regge']):T[k//4][k%4]={int(r):(F(z),F(0)) for r,z in x.items() if F(z)}
  eq(mp(adj(B),mp(gs,B)),mid(4),'actual source Wick chart');eq(mp(adj(C),mp(gt,C)),mid(4),'actual target Wick chart');eq(mp(T,B),mp(C,O4),'unreplaced original Regge map');eq(mp(adj(O4),O4),mid(4),'actual orthogonal map');eq(mp(adj(S),S),mid(4),'unitary Spin lift');eq(mp(adj(W),W),mid(2),'Weyl lift');eq(W,[[S[i][j] for j in [0,3]] for i in [0,3]],'actual chiral projection')
 ck(len(d['adapters'])==9,'all and only eligible original facets')
def main():
 path=Path(sys.argv[1]);d=json.loads(path.read_text());base=json.loads(path.with_name('S107_EXPORTS.json').read_text());root=Path(__file__).resolve().parents[2]
 fo_complete(d);geometry(d);eq(prod(trans(cm(d['transport_evaluation'])),prod(cm(d['opposite_pairing']),cm(d['opposite_evaluation']))),eye(48),'actual opposite cross-pairing evaluation')
 C=rr(d['su5_cartan']);ck(len(C)==16 and len(C[0])==4,'actual one+ten+bar-five weights')
 for a,b,c in itertools.product(range(4),repeat=3):ck(sum(r[a]*r[b]*r[c] for r in C)==0,'SU5 cubic polarization')
 ck(rr(d['ahss'])==[[F(1)]],'onto Spin AHSS differential')
 # Splitting principle mod2: Sq2 c2 = c1*c2+c3; c1=0 in SU5.
 def togg(s,m):
  m=tuple(sorted(m))
  if m in s:s.remove(m)
  else:s.add(m)
 lhs=set();rhs=set()
 for i,j in itertools.combinations(range(5),2):togg(lhs,[i,i,j]);togg(lhs,[i,j,j])
 for i in range(5):
  for j,k in itertools.combinations(range(5),2):togg(rhs,[i,j,k])
 for t in itertools.combinations(range(5),3):togg(rhs,t)
 ck(lhs==rhs,'independent Steenrod splitting-principle polynomial')
 rs=list(map(F,d['radicands']));loc=d['normalized_locals'];fs=[mf(v['fundamental'],rs) for v in loc];old=mf(d['old_arrow'],rs);new=mf(d['normalized_arrow'],rs);eq(mp(fs[1],new),mp(old,fs[0]),'actual whole-diagram fundamental square')
 for v in loc:
  J=mf(v['reality'],rs);eq(mp(J,mb(J)),mid(10),'normalized conjugate scalar reality')
 for c in d['kinetic_charts']:
  E=mf(c['frame'],list(map(F,c['radicands'])));G=mq(cm(c['metric']));eq(mp(adj(E),mp(G,E)),mid(len(G)),'actual positive kinetic chart')
 # New metric-normalized D equations in the semilinear nonunitary section.
 D=mf(d['normalized_operator_D'],rs);G=mf(d['normalized_operator_metric'],rs);J=mf(d['normalized_operator_J'],rs);eq(mp(adj(D),G),mp(G,D),'normalized D metric adjoint');eq(mp(J,mb(D)),mp(D,J),'normalized D real structure')
 for s in d['splits']:
  M=cm(s['M']);Y=cm(base['active']['Y'][2])
  n=s['rank'];expected=zero(3,3)
  for i in range(3):
   for j in range(3):
    for k in range(n):expected[i][j]=add(expected[i][j],mul(mul(Y[i][k],Y[j][k]),(F(1,k+1),F(0))))
  eq(cm(s['kappa']),expected,'supported Schur ranks0..3');ck(len(s['light_Y'][0])==3-n,'retained light coefficients')
 for X,weights in zip(map(cm,d['electric']),d['EM_weights']):
  ck(sum(weights)==sum(X[i][i][1] for i in range(len(X))),'actual EM trace');ck(sum(w*w for w in weights)==-sum(prod(X,X)[i][i][0] for i in range(len(X))),'actual EM quadratic trace')
 trial=[1,2,2,0,0,0];kernel=[]
 for c,k in itertools.product(range(3),repeat=2):
  if all((trial[i]*c+w*k)%3==0 for i,ws in enumerate(d['EM_weights']) for w in ws):kernel.append([c,k,3])
 ck(kernel==d['EM_kernel'],'complete integrated electromagnetic Z3 kernel')
 ck(rank(rr(d['effective_fixed_system']))==62,'standalone effective fixed-law rank');ck(rank(rr(d['framed_system']))==89,'mixed-frame fixed-law rank');ck(len(d['broader_parabolics'])==256,'all standard Levi subsets')
 ck(d['broader_parabolics'][0][1:3]==[8,120] and d['broader_parabolics'][255][1:3]==[0,0],'Borel and full-Levi counterdomains')
 concrete=(root/'groupimp/src/main/java/algebra/concrete/ConcreteMathematics.java').read_text();registrar=(root/'groupimp/src/main/java/algebra/concrete/CCDRSession107Operations.java').read_text();owner=(root/'groupimp/src/main/java/algebra/concrete/EquivariantLocalCarrierDescentAlgebra.java').read_text()
 ck(registrar.count('o.unary(')==d['nodes']==17,'all production registrations','semantic');ck(concrete.count('CCDRSession107Operations.register(')==1,'single registrar','semantic');ck(owner.count('CCDRSession105Operations.register(')==1,'original constructor registration','semantic');ck(concrete.index('CCDRSession106Operations.register(')<concrete.index('CCDRSession107Operations.register('),'unchanged registration order','semantic');ck(not d['native_T3'] and not d['AD150'],'native and joint obstruction retained','semantic')
 receipt={'status':'PASS','counts':COUNTS,'input_sha256':hashlib.sha256(path.read_bytes()).hexdigest(),'scope':'new continuation equations, matrix entries, complete bounded FO kernels and source semantics only; no historical theorem replay'};Path(sys.argv[2]).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps(receipt))
if __name__=='__main__':
 try:main()
 except Exception as e:
  receipt={'status':'FAILED','counts':COUNTS,'exception':repr(e)}
  if len(sys.argv)>2:Path(sys.argv[2]).write_text(json.dumps(receipt,indent=2)+'\n')
  print(json.dumps(receipt));raise
