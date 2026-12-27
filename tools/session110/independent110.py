#!/usr/bin/env python3
"""One fail-closed final combined mathematical/semantic invocation; no historical mains."""
import argparse,json,hashlib,traceback
from pathlib import Path
from fractions import Fraction as F
import sympy as S
P=argparse.ArgumentParser();P.add_argument('--export',required=True);P.add_argument('--source',required=True);P.add_argument('--receipt',required=True);P.add_argument('--continuation-export');args=P.parse_args()
counts=dict(equations=0,entry_comparisons=0,semantic_checks=0,actual_parent_checks=0)
receipt=dict(status='FAILED',counts=counts,scope=('S110 combined original and continuation arithmetic/semantics; no native physical closure' if args.continuation_export else 'S110 original tensor/normal/determinantal constraints/action quotient only; no graded extension, reset, E0 or physical closure'),failures=[])
def need(b,msg,kind='equations'):
 counts[kind]+=1
 if not b:raise AssertionError(msg)
def eq(a,b,msg):
 need(a.shape==b.shape,msg+' shape')
 counts['entry_comparisons']+=a.rows*a.cols
 need(a==b,msg)
def mat(x):return S.SparseMatrix([[S.Rational(a)+S.I*S.Rational(b) for a,b in r] for r in x])
def sparse(x):return [{int(j):F(q) for j,q in r if F(q)} for r in x]
def pivots(rows):
 out={}
 for r in rows:
  r=dict(r)
  while r:
   j=min(r);v=r[j]
   if j not in out:out[j]={k:q/v for k,q in r.items()};break
   for k,q in out[j].items():
    n=r.get(k,F(0))-v*q
    if n:r[k]=n
    else:r.pop(k,None)
 return out
def annihilates(rows,vs):
 for v in vs:
  for r in rows:need(sum((q*v.get(j,F(0)) for j,q in r.items()),F(0))==0,'sparse equation on actual exported vector')
def realrows(a):
 out=[]
 for r in range(a.rows):
  re={};im={}
  for c in range(a.cols):
   x,y=S.expand(a[r,c]).as_real_imag()
   if x:re[2*c]=F(x);im[2*c+1]=F(x)
   if y:re[2*c+1]=-F(y);im[2*c]=F(y)
  out.extend([re,im])
 return out
def realvec(a):
 v={}
 for j,q in enumerate(a):
  x,y=S.expand(q).as_real_imag()
  if x:v[2*j]=F(x)
  if y:v[2*j+1]=F(y)
 return v
def timesi(v):return {j^1:(q if j%2==0 else -q) for j,q in v.items()}
def coord(T,v):
 _,ps=T.T.rref();ps=list(ps);return T[ps,:].inv()*v[ps,:]
try:
 raw=Path(args.export).read_bytes();d=json.loads(raw);receipt['export_sha256']=hashlib.sha256(raw).hexdigest()
 even=[m for m in range(32) if m.bit_count()%2==0];odd=[m for m in range(32) if m.bit_count()%2]
 def invsign(a,b):return (-1)**sum((b&((1<<i)-1)).bit_count() for i in range(5) if a>>i&1)
 B=S.SparseMatrix(16,16,lambda i,j:(-1)**(even[i].bit_count()*(even[i].bit_count()-1)//2)*invsign(even[i],odd[j]) if even[i]^odd[j]==31 else 0)
 eq(mat(d['pairing']),B,'independently derived reversal/wedge pairing');need(B.rank()==16,'pairing nondegenerate')
 gamma=[]
 for a in range(10):
  g=S.MutableSparseMatrix(32,32,{})
  for m in range(32):
   i=a%5;sg=(-1)**((m&((1<<i)-1)).bit_count())
   if a<5 and not(m>>i&1):g[m|1<<i,m]=sg
   if a>=5 and m>>i&1:g[m^(1<<i),m]=sg
  gamma.append(g)
 beta=[B*gamma[(a+5)%10][odd,even] for a in range(10)]
 for a in range(10):eq(mat(d['coefficients'][a]),beta[a],'q-dual coefficient');eq(beta[a],beta[a].T,'symmetric channel')
 spin=[];vec=[]
 for a in range(10):
  for b in range(a+1,10):
   Z=gamma[a]*gamma[b]-gamma[b]*gamma[a];sp=Z[even,even];V=S.zeros(10)
   for k in range(10):
    C=Z*gamma[k]-gamma[k]*Z
    for j in range(10):
     (rr,cc),v=next(iter(gamma[j].todok().items()));V[j,k]=C[rr,cc]/v
   spin.append(sp);vec.append(V)
 for g in range(45):
  eq(mat(d['spin'][g]),spin[g],'actual bivector spin action');eq(mat(d['vector'][g]),vec[g],'actual induced vector action')
  for a in range(10):eq(spin[g].T*beta[a]+beta[a]*spin[g],sum((vec[g][a,b]*beta[b] for b in range(10)),S.zeros(16)),'new tensor equivariance, no old990 brackets')
 slots=[(a,i,j) for a in range(10) for i,m in enumerate(even) for j,n in enumerate(even) if j>=i and all(((m>>k&1)+(n>>k&1)-1)==((1 if a<5 else -1) if k==a%5 else 0) for k in range(5))]
 need(len(slots)==d['reduced_variables']==40,'complete Cartan elimination bound');rows=[]
 for g in range(45):
  sp,V=spin[g],vec[g]
  for a in range(10):
   for i in range(16):
    for j in range(i,16):
     r={}
     for k,(b,x,y) in enumerate(slots):
      z=0
      if b==a:
       if y==j:z+=sp[x,i]
       if x!=y and x==j:z+=sp[y,i]
       if x==i:z+=sp[y,j]
       if x!=y and y==i:z+=sp[x,j]
      if x==i and y==j:z-=V[a,b]
      if z:r[k]=F(z)
     if r:rows.append(r)
 need(len(pivots(rows))==39 and d['uniqueness']==1,'full reduced Hom nullity1')
 # General vacuum-chart polynomial identity, not only catalog diagonals.
 aa=S.symbols('a0:10');p=S.zeros(16,1);p[0]=1;A={};k=0
 for i in range(5):
  for j in range(i+1,5):A[(1<<i)|(1<<j)]=aa[k];p[even.index((1<<i)|(1<<j))]=aa[k];k+=1
 for m,x in A.items():
  for n,y in A.items():
   if not m&n:p[even.index(m|n)]+=invsign(m,n)*x*y/2
 for T in beta:need(S.expand((p.T*T*p)[0])==0,'general exponential pure-chart quadratic')
 totalV=totalE=totalN=0;profiles=[]
 for profile in d['profiles']:
  ns=profile['vertices'];N=len(ns);totalV+=N;vars=22*N;Ts=[];ps=[];Ls=[];dLs=[];coords=[]
  for n in ns:
   p=mat(n['p']).T;T=mat(n['T']);L=mat(n['L']);bp=S.Matrix.vstack(*[(p.T*x) for x in beta]);Q=mat(n['Q']);lift=mat(n['lift']);P0=mat(n['P0']);P1=mat(n['P1']);P2=mat(n['P2'])
   eq(mat(n['beta']),bp,'actual point tensor evaluation');need(bp.rank()==5 and T.rank()==11,'exact nonzero normal rank/kernel dimension');eq(bp*p,S.zeros(10,1),'pure diagonal');eq(bp*T,S.zeros(10,11),'cone tangent kernel');eq(L*Q,bp,'actual L image comparison');eq(Q*lift,S.eye(5),'normal quotient right inverse');eq(lift*Q,P0,'Peirce splitting');eq(P2+P1+P0,S.eye(16),'Peirce reconstruction');eq(bp*(P2+P1),S.zeros(10,16),'Peirce tangent equality')
   # Source-induced variation, independently solved from Clifford annihilation.
   Ap=S.Matrix.hstack(*[(g[odd,even]*p) for g in gamma]);eq(Ap*L,S.zeros(16,5),'actual annihilator frame');need(Ap.rank()==5,'pure annihilator rank')
   _,cols=Ap.rref();cols=list(cols);ApC=Ap[:,cols];_,rr=ApC.T.rref();rr=list(rr);left=ApC[rr,:].inv();vari=[]
   for j in range(11):
    u=T[:,j];R=S.Matrix.hstack(*[sum((L[a,k]*(gamma[a][odd,even]*u) for a in range(10)),S.zeros(16,1)) for k in range(5)])
    small=-left*R[rr,:];dl=S.zeros(10,5)
    for k,a in enumerate(cols):dl[a,:]=small[k,:]
    eq(Ap*dl+R,S.zeros(16,5),'differentiated source annihilator');vari.append(dl)
   _,rr=T.T.rref();rr=list(rr);coords.append((rr,T[rr,:].inv()));dLs.append(vari);Ts.append(T);ps.append(p);Ls.append(L)
  pairs=set();constraintRows=[]
  for e in profile['edges']:
   x,y=e['x'],e['y'];pairs.add(tuple(sorted((x,y))));totalE+=1;M=Ls[x].row_join(Ls[y]);K=mat(e['K']);C=mat(e['C']);eq(mat(e['M']),M,'actual edge concatenation');need(M.rank()==7 and K.rank()==3 and C.rank()==3,'rank-seven kernel/cokernel stratum');eq(M*K,S.zeros(10,3),'edge kernel');eq(C*M,S.zeros(3,10),'edge cokernel');sides=[]
   for side,v,other in [(0,x,y),(1,y,x)]:
    D=S.zeros(19,11)
    for j in range(11):
     u=Ts[v][:,j];bl=S.Matrix([(u.T*b*ps[other])[0] for b in beta]);dm=dLs[v][j].row_join(S.zeros(10,5)) if side==0 else S.zeros(10,5).row_join(dLs[v][j]);det=C*dm*K
     D[:10,j]=bl;D[10:,j]=S.Matrix(list(det))
    eq(mat(e['left' if side==0 else 'right']),D,'independently recomputed mixed and determinantal derivative');sides.append(D)
   for r in range(19):
    row=S.zeros(1,11*N);row[:,11*x:11*x+11]=sides[0][r,:];row[:,11*y:11*y+11]=sides[1][r,:];constraintRows.extend(realrows(row))
  for x in range(N):
   for y in range(x+1,N):
    zero=all((ps[x].T*b*ps[y])[0]==0 for b in beta)
    if (x,y) in pairs:need(zero,'actual A1 mixed zero')
    else:need(not zero,'actual nonedge control');totalN+=1
  exported=sparse(profile['constraints']);need(exported==constraintRows,'all source-induced sparse equations, not verdicts')
  tang=sparse(profile['tangents']);action=sparse(profile['actions']);quot=sparse(profile['quotients']);stab=sparse(profile['stabilizer']);cr=len(pivots(exported));ar=len(pivots(action));need(cr%2==0 and ar%2==0,'restriction of scalars complex ranks');ranks=[cr//2,11*N-cr//2,ar//2,45-ar//2,11*N-cr//2-ar//2];need(profile['ranks']==ranks,'deformation/stabilizer/quotient dimensions');need(len(tang)==vars-cr and len(pivots(tang))==len(tang),'complete independent tangent basis');annihilates(exported,tang);annihilates(exported,action);annihilates(exported,quot)
  expected=[]
  for sp in spin:
   values=[]
   for v in range(N):rr,inv=coords[v];values.extend(list(inv*(sp*ps[v])[rr,:]))
   a=realvec(values);expected.extend([a,timesi(a)])
  need(action==expected,'actual common infinitesimal source action');need(len(quot)==vars-cr-ar and len(pivots(action+quot))==vars-cr,'quotient independent reconstruction');need(len(stab)==90-ar and len(pivots(stab))==len(stab),'complete fixed-vector stabilizer')
  actionRows=[]
  for j in range(vars):actionRows.append({k:a[j] for k,a in enumerate(action) if j in a})
  annihilates(actionRows,stab);profiles.append(dict(complex=profile['complex'],vertices=N,ranks=ranks))
 need((totalV,totalE,totalN)==(81,129,53),'complete actual catalog coverage')
 source=Path(args.source);cm=(source/'groupimp/src/main/java/algebra/concrete/ConcreteMathematics.java').read_text();graph=(source/'groupimp/src/main/java/mathematics/jordan/Session107TypedGraph.java').read_text();reg=(source/'groupimp/src/main/java/algebra/concrete/CCDRSession110Operations.java').read_text();vel=(source/'groupimp/src/main/java/mathematics/jordan/Session110Velocity.java').read_text()
 need(cm.index('CCDRSession109Operations.structural(this)')<cm.index('CCDRSession110Operations.structural(this)')<cm.index('constrainedEvolutionEvents=new'),'structural ordering','semantic_checks')
 need(cm.index('compactificationCascades=new')<cm.index('CCDRSession110Operations.events(this)')<cm.index('values.addAll(fields)'),'late event ordering before immutable snapshot','semantic_checks')
 need(cm.count('CCDRSession110Operations.events(this)')==1 and 'resetOwner.unary("admissible-velocity-s110"' in reg,'same-owner single registration','semantic_checks')
 need(d['nodes']==(59 if args.continuation_export else 53) and all(k in graph for k in ['polarization-s110','normal-s110','normal-bundle-s110','deformation-s110','velocity-s110']),'current graph extension','semantic_checks')
 for key in ['physical_D_map_defined','family_three_derived','native_reset_derived']:need(d[key] is False,'explicit unclaimed '+key,'semantic_checks')
 need(d['graded_extension_implemented']==bool(args.continuation_export),'graded implementation flag matches requested combined coverage','semantic_checks')
 need('NO_SELECTED_EVOLUTION_RESET_SPATIAL_MAP_OR_COMPACTIFICATION' in vel,'velocity not native evolution','semantic_checks')
 if args.continuation_export:
  from continuation110 import verify
  receipt['continuation']=verify(args.continuation_export,d,need,eq,mat,sparse,pivots,gamma,spin)
 receipt.update(status='PASS',profiles=profiles,catalog=dict(vertices=totalV,edges=totalE,nonedges=totalN),independent_actual_parent_scope='0: object identities/public path are tested privately in Java, not inferred from JSON',unrun=(['E0 category','physical D map','native physical reset','full historical suites'] if args.continuation_export else ['E0 category','new restriction arrow controls','graded pair/TKK extension','physical D map','native reset derivative','full historical suites']))
 if args.continuation_export:receipt['scope']='S110 combined original and continuation exact tensor/normal/deformation/native-pair/graded/centralizer/restriction/declared-internal-reset arithmetic and semantics; no native physical closure'
except Exception as ex:
 receipt['failures'].append(str(ex));receipt['traceback']=traceback.format_exc()
Path(args.receipt).parent.mkdir(parents=True,exist_ok=True);Path(args.receipt).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps(receipt,indent=2));raise SystemExit(0 if receipt['status']=='PASS' else 1)
