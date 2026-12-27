#!/usr/bin/env python3
"""Final-only independent target arithmetic + semantic driver.
No Java call, verdict-string proof, old Schur/990 bracket/deformation replay,
or private object-identity claim. Exact rational and Gaussian-rational arithmetic.
"""
import argparse,json,hashlib,traceback
from pathlib import Path
from fractions import Fraction as F
from itertools import combinations,product
from collections import deque,Counter
A=argparse.ArgumentParser();A.add_argument('--export',required=True);A.add_argument('--source',required=True);A.add_argument('--freeze',required=True);A.add_argument('--receipt',required=True);A.add_argument('--native-export');a=A.parse_args()
counts={'equation_checks':0,'entry_comparisons':0,'semantic_checks':0,'private_parent_checks':0}
def ck(v,why,kind='equation_checks'):
 counts[kind]+=1
 if not v: raise AssertionError(why)
def rank(rows,n):
 piv={}
 for row in rows:
  v={i:F(x) for i,x in enumerate(row) if x}
  while v:
   k=min(v)
   if k not in piv:
    s=v[k];piv[k]={j:x/s for j,x in v.items()};break
   s=v[k]
   for j,x in piv[k].items():
    t=v.get(j,F(0))-s*x
    if t:v[j]=t
    elif j in v:del v[j]
 return len(piv)
def realmat(v):
 for row in v:
  for x in row: ck(F(x[1])==0,'split target basis must actually be rational','entry_comparisons')
 return [[F(x[0]) for x in row] for row in v]
def main():
 data=json.loads(Path(a.export).read_text());S=data['simple'];R=[tuple(x) for x in data['roots']];C=data['root_coefficients'];cart=data['cartan'];idx={x:i for i,x in enumerate(R)}
 generated=[]
 for i,j in combinations(range(8),2):
  for si,sj in product((2,-2),repeat=2):
   x=[0]*8;x[i]=si;x[j]=sj;generated.append(tuple(x))
 for m in range(256):
  if m.bit_count()%2==0:generated.append(tuple(-1 if (m>>i)&1 else 1 for i in range(8)))
 ck(R==generated,'ordered roots independently generated, not inferred from dimensions')
 def dot(x,y):return sum(u*v for u,v in zip(x,y))//4
 def neg(r):return idx[tuple(-x for x in R[r])]
 for i in range(8):
  for j in range(8):ck(cart[i][j]==dot(S[i],S[j]),'Cartan from Euclidean lattice')
 for r in range(240):
  for i in range(8):ck(sum(C[r][j]*S[j][i] for j in range(8))==R[r][i],'root coefficients reconstructed','entry_comparisons')
 def eps(u,v):return -1 if sum(u[i]*v[j]*(cart[i][j] if i<j else 1 if i==j else 0) for i in range(8) for j in range(8))%2 else 1
 def br(x,y):
  if x<8 and y<8:return {}
  if y<8:return {i:-v for i,v in br(y,x).items()}
  if x<8:
   w=dot(S[x],R[y-8]);return {y:w} if w else {}
  u,v=x-8,y-8;z=tuple(R[u][i]+R[v][i] for i in range(8));e=eps(C[u],C[v])
  if not any(z):return {i:e*c for i,c in enumerate(C[u]) if c}
  return {idx[z]+8:e} if z in idx else {}
 grades=[sum(r[5:]) for r in R];ck(grades==data['grades'],'integer cocharacter, not mod-five')
 B=[]
 for x in range(248):
  for y in range(x+1,248):
   for z,c in br(x,y).items():
    B.append([x,y,z,c]);ck((0 if x<8 else grades[x-8])+(0 if y<8 else grades[y-8])==(0 if z<8 else grades[z-8]),'all integer bracket supports')
 ck(sorted(B)==sorted(data['brackets']),'complete independently evaluated target sparse bracket table')
 d,a2=data['d5_simple'],data['a2_simple'];D=data['d5_roots'];A2=data['a2_roots'];allSimple=d+a2
 def ws(r,ss):return tuple(dot(R[r],R[h]) for h in ss)
 def highest(r,ss):return all(not br(h+8,r+8) for h in ss)
 def lower(seed,ss,allowed):
  found={seed:[]};todo=deque([seed])
  while todo:
   r=todo.popleft()
   for h in ss:
    for g in br(neg(h)+8,r+8):
     if g>=8 and g-8 in allowed and g-8 not in found:
      found[g-8]=found[r]+[neg(h)];todo.append(g-8)
  return found
 parts={p['grade']:p for p in data['pieces']}
 for q in range(-4,5):
  p=parts[q];roots=[r for r in range(240) if grades[r]==q];ck(roots==p['roots'],'complete grade root support');ck(p['dimension']==len(roots)+(8 if q==0 else 0),'grade dimension')
  for ss,key in [(d,'d5_highest'),(a2,'a2_highest'),(allSimple,'joint_highest')]:ck(p[key]==[r for r in roots if highest(r,ss)],'highest-weight kernels from actual raising operators')
  ck(p['joint_weights']==[list(ws(r,allSimple)) for r in p['joint_highest']],'joint Dynkin labels')
  if q:
   ck(len(p['joint_highest'])==1,'one joint highest vector')
   ck(set(lower(p['joint_highest'][0],allSimple,set(roots)))==set(roots),'cyclic module exhaustion, not dimension matching')
  ck({neg(r) for r in roots}==set(parts[-q]['roots']),'opposite-grade root duality')
 def rootspan(ss):
  base=[R[h] for h in ss];rk=rank(base,8)
  return [r for r in range(240) if rank(base+[R[r]],8)==rk]
 ck(rootspan(d)==D,'actual D5 root span');ck(rootspan(a2)==A2,'actual A2 root span')
 ck(set(D)|set(A2)==set(parts[0]['roots']) and not set(D)&set(A2),'complete semisimple grade-zero root factors')
 center=realmat(data['center'])[0]
 weights=[[dot(S[j],R[r]) for j in range(8)] for r in allSimple]
 ck(8-rank(weights,8)==data['centralizer_dimensions'][0]==1,'center computed by commuting equations')
 for r in range(240):ck(sum(center[i]*dot(S[i],R[r]) for i in range(8))==grades[r],'actual grading normalization')
 central=[r for r in range(240) if all(dot(R[r],R[h])==0 for h in d)]
 ck(central==data['centralizer_roots'],'full D5 centralizer root support')
 for r in central:
  for h in D:ck(not br(r+8,h+8),'full D5 commutation, not zero-weight guess')
 DW=[[dot(S[i],R[h]) for i in range(8)] for h in d];nullity=8-rank(DW,8)
 ck(len(central)+nullity==data['centralizer_dimensions'][2]==15,'full centralizer dimension')
 ck(sum(grades[r]==0 for r in central)+nullity==data['centralizer_dimensions'][1]==9,'grade-zero centralizer dimension')
 cb=realmat(data['centralizer_cartan']);cols=list(zip(*cb));ck(len(cols)==nullity and rank(cols,8)==nullity,'complete independent centralizer Cartan basis')
 for v in cols:
  for w in DW:ck(sum(x*y for x,y in zip(v,w))==0,'Cartan centralizer kernel')
 ac=[r for r in range(240) if all(dot(R[r],R[h])==0 for h in a2)]
 ck(ac==data['a2_commuting_roots'],'A2 centralizer root support')
 ck(set(ac)==set(D+parts[3]['roots']+parts[-3]['roots']),'external degree-three subalgebra equals A2 centralizer')
 ck(len(ac)+8-rank([[dot(S[j],R[h]) for j in range(8)] for h in a2],8)==78,'actual external inclusion has dimension78')
 for r in A2:
  for h in ac:ck(not br(r+8,h+8),'A2 acts trivially on whole external subalgebra')
 # Hom completeness: a D5-highest vector determines an intertwiner on its
 # cyclic module; all candidates with matching weight are explicitly tested.
 hom_summary=[]
 for h in data['homs']:
  ref,q=h['reference_grade'],h['grade'];seed=parts[ref]['joint_highest'][0];source=h['source_roots'];target=h['target_roots'];hs=[r for r in parts[q]['d5_highest'] if ws(r,d)==ws(seed,d)]
  ck(source==list(lower(seed,d,set(parts[ref]['roots']))),'actual reference D5 subspace');ck(hs==h['highest_roots'],'complete matching highest-weight coefficient space');ck(len(h['basis'])==len(hs),'all independent Hom coefficients retained')
  for k,raw in enumerate(h['basis']):
   M=realmat(raw);ck(len(M)==len(target) and all(len(row)==len(source) for row in M),'bounded Hom matrix shape')
   ck([M[target.index(r)][0] for r in hs]==[F(j==k) for j in range(len(hs))],'coefficient extraction/reconstruction chart')
   spos={r:j for j,r in enumerate(source)};tpos={r:i for i,r in enumerate(target)}
   for g in [r+8 for r in D]:
    lhs={};rhs={}
    for i,row in enumerate(M):
     for j,v in enumerate(row):
      if v:
       for z,c in br(g,target[i]+8).items():lhs[(tpos[z-8],j)]=lhs.get((tpos[z-8],j),F(0))+c*v
    for j,r in enumerate(source):
     for z,c in br(g,r+8).items():
      for i in range(len(target)):
       v=M[i][spos[z-8]]
       if v:rhs[(i,j)]=rhs.get((i,j),F(0))+c*v
    ck({k:v for k,v in lhs.items() if v}=={k:v for k,v in rhs.items() if v},'all D5 root-action intertwining coefficients')
  hom_summary.append({'reference_grade':ref,'grade':q,'dimension':len(hs)})
 # Bilinear form, NOT conjugate transpose. Invariance under the WHOLE Levi.
 def pair(x,y):
  if x<8 and y<8:return cart[x][y]
  if x>=8 and y>=8 and neg(x-8)==y-8:return eps(C[x-8],C[y-8])
  return 0
 levi=list(range(8))+[r+8 for r in parts[0]['roots']]
 for q in range(1,5):
  for x in parts[q]['roots']:
   ck(pair(x+8,neg(x)+8)!=0,'opposite-grade nondegenerate pairing')
   for y in parts[-q]['roots']:
    for g in levi:
     ck(sum(c*pair(z,y+8) for z,c in br(g,x+8).items())+sum(c*pair(x+8,z) for z,c in br(g,y+8).items())==0,'complete Levi invariance of opposite-grade bilinear pairing')
 # Degree-three opposite outputs include all Cartan coordinates. No A2 part
 # can be discarded: each complete vector must lie in D5 Cartan + measured Z.
 cartan_basis=[C[r] for r in d]+[center];image=[]
 for x in parts[3]['roots']:
  for y in parts[-3]['roots']:
   b=br(x+8,y+8);v=[F(b.get(j,0)) for j in range(8)];ck(rank(cartan_basis+[v],8)==6,'no hidden A2 Cartan output');ck(all(z<8 or z-8 in D for z in b),'no A2 root output');image.append([b.get(g,0) for g in levi])
 ck(rank(image,len(levi))==data['degree_three_opposite_rank']==46,'full opposite bracket image rank')
 ck(data['degree_three_centralizer_dimension']==6+8-rank(DW+[[dot(S[i],R[parts[3]['roots'][0]]) for i in range(8)]],8)==8,'complete centralizer of external78')
 # Gaussian-rational sparse arithmetic independent of Java.
 ZERO=(F(0),F(0));ONE=(F(1),F(0))
 def add(x,y):return (x[0]+y[0],x[1]+y[1])
 def mul(x,y):return (x[0]*y[0]-x[1]*y[1],x[0]*y[1]+x[1]*y[0])
 def clean(v):return {k:x for k,x in v.items() if x!=ZERO}
 def sc(v,t):return clean({k:mul(x,t) for k,x in v.items()})
 def bb(v,w):
  out={}
  for x,s in v.items():
   for y,t in w.items():
    for z,c in br(x,y).items():out[z]=add(out.get(z,ZERO),mul(mul(s,t),(F(c),F(0))))
  return clean(out)
 def ex(root,t,v):
  result=dict(v);term=dict(v)
  for k in range(1,5):
   term=sc(bb({root+8:ONE},term),(t[0]/k,t[1]/k))
   if not term:return clean(result)
   for z,c in term.items():result[z]=add(result.get(z,ZERO),c)
  raise AssertionError('unexpected root-string length')
 def sparse(v):return {int(k):(F(r),F(i)) for k,r,i in v}
 for w in data['mixing']:
  root=w['root'];tup=tuple(map(F,w['parameter']));P=list(map(sparse,w['plus']));N=list(map(sparse,w['minus']));H=sparse(w['grading']);origH={i:(v/3,F(0)) for i,v in enumerate(center) if v}
  ck(grades[root]==-4 and root in central,'legal full-D5-centralizer root, not grading-preserving')
  ck(H==ex(root,tup,origH),'actual source-grading image is transformed, not preset Z/3')
  for i in range(16):
   ck(P[i]==ex(root,tup,{parts[3]['roots'][i]+8:ONE}),'actual integrated positive map');ck(N[i]==ex(root,tup,{parts[-3]['roots'][i]+8:ONE}),'actual integrated negative map');ck(bb(H,P[i])==P[i],'plus grading eigenvalue');ck(bb(H,N[i])==sc(N[i],(-F(1),F(0))),'minus grading eigenvalue');ck(ex(root,(-tup[0],-tup[1]),P[i])=={parts[3]['roots'][i]+8:ONE},'integrated inverse and injectivity')
   for j in range(16):
    original={z:(F(c),F(0)) for z,c in br(parts[3]['roots'][i]+8,parts[-3]['roots'][j]+8).items()};ck(bb(P[i],N[j])==ex(root,tup,original),'all mixed opposite brackets')
    if i<j:ck(not bb(P[i],P[j]) and not bb(N[i],N[j]),'all same-grade mixed brackets, no dropped grade-two output')
 # No mathematical or software source claims are inferred from target closure.
 for key in ['native_pair_bridge_consumed','native_pair_extension_solved','native_induction','physical_family_three']:ck(data[key] is False,'forbidden promotion '+key,'semantic_checks')
 source=Path(a.source);freeze=json.loads(Path(a.freeze).read_text())
 for name,h in freeze['files'].items():ck(hashlib.sha256((source/name).read_bytes()).hexdigest()==h,'frozen byte identity '+name,'semantic_checks')
 prod=(source/'groupimp/src/main/java/mathematics/jordan/Session111TargetGrades.java').read_text();reg=(source/'groupimp/src/main/java/algebra/concrete/ConcreteMathematics.java').read_text()
 ck('Session110JordanBridge.' not in prod and 'Session110Graded.' not in prod,'no shadowed or unaccepted native producer dependency','semantic_checks')
 ck(reg.index('CCDRSession110Operations.structural(this)')<reg.index('CCDRSession111Operations.structural(this)')<reg.index('values.addAll(fields)'),'existing-owner registration order','semantic_checks')
 ck('CCDRSession111Operations.events' not in reg,'no gratuitous event hook','semantic_checks')
 return {'hom_dimensions':hom_summary,'dimensions':[parts[q]['dimension'] for q in range(-4,5)],'bracket_entries':len(B),'scope':'TARGET_ONLY; source-pair closure/orbits blocked, not tested','counts':counts,'private_object_identity_evidence':'Java only; no JSON inference'}
try:
 result=main()
 if a.native_export:
  from native111 import verify
  result['native_continuation']=verify(a.native_export,json.loads(Path(a.export).read_text()),ck)
  result['scope']='COMPLETE_STATED_FIELD_VALUED_FIXED_D5_EXTERNAL_EXTENSION_AND_CONNECTED_ROOT_GROUP_CLASSIFICATION; NOT_NATIVE_E8_INDUCTION_OR_PHYSICAL_SM_CLOSURE'
 receipt={'status':'PASS',**result};code=0
except Exception as e:
 receipt={'status':'FAILED','counts':counts,'error':str(e),'traceback':traceback.format_exc()};code=1
Path(a.receipt).parent.mkdir(parents=True,exist_ok=True);Path(a.receipt).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps(receipt,indent=2));raise SystemExit(code)
