#!/usr/bin/env python3
"""One combined changed-math/semantic H invocation. Independent Fraction
arithmetic, no production verdicts imported. Sparse entry comparisons count
only explicit union support, with omitted-zero support checked by equality.
Not a new production solver or an old C3 census replay.
"""
from fractions import Fraction as F
from collections import defaultdict
from pathlib import Path
import json,sys,hashlib,traceback
counts=dict(equations=0,entry_comparisons=0,semantic_checks=0,actual_parent_checks=0)
Z=(F(0),F(0)); O=(F(1),F(0)); I=(F(0),F(1))
def za(x,y): return (x[0]+y[0],x[1]+y[1])
def zn(x): return (-x[0],-x[1])
def zm(x,y): return (x[0]*y[0]-x[1]*y[1],x[0]*y[1]+x[1]*y[0])
def zc(x): return (x[0],-x[1])
def zi(x):
 n=x[0]**2+x[1]**2
 return (x[0]/n,-x[1]/n)
def clean(a): return {k:v for k,v in a.items() if v!=Z}
def add(a,b,sign=1):
 c=dict(a)
 for k,v in b.items(): c[k]=za(c.get(k,Z),v if sign==1 else zn(v))
 return clean(c)
def scale(a,x): return clean({k:zm(v,x) for k,v in a.items()})
def mul(a,b):
 br=defaultdict(list)
 for (i,j),v in b.items(): br[i].append((j,v))
 c={}
 for (i,k),v in a.items():
  for j,w in br[k]: c[i,j]=za(c.get((i,j),Z),zm(v,w))
 return clean(c)
def bar(a): return {k:zc(v) for k,v in a.items()}
def adj(a): return {(j,i):zc(v) for (i,j),v in a.items()}
def comm(a,b): return add(mul(a,b),mul(b,a),-1)
def ident(n): return {(i,i):O for i in range(n)}
def inverse(a,n):
 rows=[{j:a.get((i,j),Z) for j in range(n)}|{n+i:O} for i in range(n)]
 for j in range(n):
  p=next(i for i in range(j,n) if rows[i].get(j,Z)!=Z);rows[j],rows[p]=rows[p],rows[j]
  r=rows[j];q=zi(r[j]);rows[j]=r={k:zm(v,q) for k,v in r.items() if v!=Z}
  for i in range(n):
   if i==j: continue
   q=rows[i].get(j,Z)
   if q!=Z:
    for k,v in r.items(): rows[i][k]=za(rows[i].get(k,Z),zn(zm(q,v)))
    rows[i]={k:v for k,v in rows[i].items() if v!=Z}
 return {(i,j):rows[i].get(n+j,Z) for i in range(n) for j in range(n) if rows[i].get(n+j,Z)!=Z}
def cm(a): return {(i,j):(F(z[0]),F(z[1])) for i,row in enumerate(a) for j,z in enumerate(row) if F(z[0]) or F(z[1])}
def rm(a): return {(i,j):(F(z),F(0)) for i,row in enumerate(a) for j,z in enumerate(row) if F(z)}
def real(a):
 out={}
 for (i,j),z in a.items():
  if z[0]:out[i*32+j]=z[0]
  if z[1]:out[1024+i*32+j]=z[1]
 return out
def vec(a): return {i:F(x) for i,x in enumerate(a) if F(x)}
def check(x,msg):
 counts['equations']+=1
 if not x: raise AssertionError(msg)
def same(a,b,msg):
 for k in a.keys()|b.keys():
  counts['entry_comparisons']+=1
  if a.get(k,Z)!=b.get(k,Z):raise AssertionError(f'{msg}: entry {k}')
 check(a.keys()==b.keys(),msg+' omitted-zero support')
def rreduce(rows):
 piv={}
 for row in rows:
  v={i:F(x) for i,x in row.items() if x}
  while v:
   p=min(v)
   if p not in piv:
    q=v[p];piv[p]={i:x/q for i,x in v.items()};break
   q=v[p]
   for i,x in piv[p].items():
    v[i]=v.get(i,F(0))-q*x
    if not v[i]:del v[i]
 return piv
def rr(row,piv):
 v=dict(row)
 while v:
  p=min(v)
  if p not in piv:return v
  q=v[p]
  for i,x in piv[p].items():
   v[i]=v.get(i,F(0))-q*x
   if not v[i]:del v[i]
 return v
def nullspace(piv,n):
 out=[]
 for free in range(n):
  if free in piv:continue
  x={free:F(1)}
  for p in sorted(piv,reverse=True):
   z=-sum((v*x.get(i,F(0)) for i,v in piv[p].items() if i!=p),F(0))
   if z:x[p]=z
  out.append(x)
 return out
def dot(row,c):return sum((x*c.get(i,F(0)) for i,x in row.items()),F(0))
def combine(mats,c):
 a={}
 for k,v in c.items():a=add(a,scale(mats[k],(v,F(0))))
 return a
def read_basis(path):
 parts=defaultdict(list);blocks=[];cur=None
 for line in path.read_text().splitlines():
  s=line.split('\t')
  if s[0]=='M':cur={};parts[s[1]].append(cur)
  elif s[0]=='B':blocks.append(list(map(int,s[1:])))
  elif len(s)==4:cur[int(s[0]),int(s[1])]=(F(s[2]),F(s[3]))
 return parts,blocks
def sparse(a):return {int(k):{int(i):F(v) for i,v in vs} for k,vs in a}
def phi(x,gi,g,j,ji):
 h=add(x,mul(gi,mul(adj(x),g)))
 return add(h,mul(j,mul(bar(h),ji)))
def source_labels(pi,D,gi,g,j,ji):
 for a in range(24):
  for b in range(24):yield a*24+b,phi(mul(pi[a],comm(D,pi[b])),gi,g,j,ji)
def label_rank(rows):
 trans=defaultdict(dict)
 for row,cs in rows.items():
  label,entry=divmod(row,2048)
  for k,v in cs.items():trans[k*2048+entry][label]=v
 return len(rreduce(trans.values()))
def hom_dimension(field_actions,source_actions,charge):
 n=max([i for a in field_actions for i,j in a]+[-1])+1
 d=max([i for a in source_actions for i,j in a]+[0])+1
 width=n*d;equations=[]
 for g,(A,B) in enumerate(zip(field_actions,source_actions+[scale(ident(d),(F(0),F(charge)))])):
  for i in range(n):
   for j in range(d):
    c={}
    for k in range(n):
     z=A.get((i,k),Z)
     if z!=Z:c[k*d+j]=za(c.get(k*d+j,Z),z)
    for k in range(d):
     z=B.get((k,j),Z)
     if z!=Z:c[i*d+k]=za(c.get(i*d+k,Z),zn(z))
    re={};im={}
    for k,(a,b) in c.items():
     if a: re[k]=a;im[width+k]=a
     if b: re[width+k]=-b;im[k]=b
    equations.extend([re,im])
 return (2*width-len(rreduce(equations)))//2

def main(export,basis_path,root):
 data=json.loads(export.read_text());parts,blocks=read_basis(basis_path)
 check(hashlib.sha256(basis_path.read_bytes()).hexdigest()=='874b86717a904408b9e4ca5adaeecbca079a78755a94bce45c03d433b868a50c','accepted C3 basis byte binding')
 pi=parts['pi'];ds=parts['D_basis'];g=parts['metric'][0];j=parts['J'][0];gi=inverse(g,32);ji=inverse(j,32)
 actual=sparse(data['tuple_rows']);expected=defaultdict(dict);envelope=[]
 for k,D in enumerate(ds):
  for label,A in source_labels(pi,D,gi,g,j,ji):
   v=real(A);envelope.append(v)
   for entry,z in v.items():expected[label*2048+entry][k]=z
 same({(r,k):(v,F(0)) for r,cs in expected.items() for k,v in cs.items()},{(r,k):(v,F(0)) for r,cs in actual.items() for k,v in cs.items()},'complete fixed-labelled G on every accepted D basis vector')
 gp=rreduce(expected.values());kernel=[vec(x) for x in data['kernel']];kp=rreduce(kernel)
 check(len(kp)==len(kernel)==32-len(gp),'entire-map exact invisible nullity')
 for k in kernel:check(all(dot(r,k)==0 for r in expected.values()),'entire tuple annihilates kernel vector')
 check(len(rreduce(envelope))==data['envelope_dimension'],'universal physical-envelope rank')
 lb=label_rank(expected);check(lb==data['label_operator_upper_bound'],'constant labelled-operator rank upper certificate')
 check(min(lb,len(rreduce(envelope)))==data['upper_bound'],'structured evaluation upper bound')
 Q=rm(data['quotient']);S=rm(data['section']);qdim=len(data['quotient'])
 same(mul(Q,S),ident(qdim),'quotient/section identity')
 for row in expected.values():
  pr={i:sum((row.get(k,F(0))*S.get((k,i),Z)[0] for k in range(32)),F(0)) for i in range(qdim)}
  check(all(sum((pr[i]*Q.get((i,k),Z)[0] for i in range(qdim)),F(0))==row.get(k,F(0)) for k in range(32)),'G=G section quotient')
 L=add(add(pi[6],pi[14]),pi[22]);R=mul(j,mul(bar(mul(gi,mul(adj(L),g))),ji));P=add(add(L,R),mul(L,R),-1)
 same(L,cm(data['P_left']),'actual left colour central projection');same(R,cm(data['P_right']),'actual right colour central projection');same(P,cm(data['P_union']),'union formula')
 for A in [L,R,P]:same(mul(A,A),A,'colour idempotent');same(mul(gi,mul(adj(A),g)),A,'metric self-adjoint colour support')
 same(comm(L,R),{},'central supports commute')
 constraints=defaultdict(dict)
 for k,D in enumerate(ds):
  for entry,v in real(comm(D,P)).items():constraints[entry][k]=v
 same({(r,k):(v,F(0)) for r,cs in constraints.items() for k,v in cs.items()},{(r,k):(v,F(0)) for r,cs in sparse(data['colour_equations']).items() for k,v in cs.items()},'input-side support equations')
 cp=rreduce(constraints.values());inc=[vec(x) for x in data['colour_inclusion']]
 check(len(rreduce(inc))==len(inc)==32-len(cp),'complete support inclusion dimension')
 for c in inc:check(all(dot(row,c)==0 for row in constraints.values()),'support inclusion equations')
 restricted=defaultdict(dict);restricted_fields=[]
 for row,cs in expected.items():
  for k,c in enumerate(inc):
   v=dot(cs,c)
   if v:restricted[row][k]=v
 for c in inc:
  D=combine(ds,c)
  restricted_fields.extend(real(A) for label,A in source_labels(pi,D,gi,g,j,ji))
 global LAST_RESTRICTED_FIELD_SPACE
 LAST_RESTRICTED_FIELD_SPACE=rreduce(restricted_fields)
 check(min(label_rank(restricted),len(LAST_RESTRICTED_FIELD_SPACE))==data['colour_upper_bound'],'restricted every-point upper bound')
 cross=[cs for row,cs in expected.items() if P.get(((row%1024)//32,(row%1024)//32),Z)!=P.get((row%32,row%32),Z)]
 xp=rreduce(cross);equiv=all(not rr(cs,xp) for cs in constraints.values()) and all(not rr(cs,cp) for cs in cross)
 check(equiv==data['colour_cross_field_equivalent'],'colour rule iff cross-union fields vanish, exact row-space test')
 separate=all(not comm(combine(ds,c),A) for c in inc for A in [L,R]);check(separate==data['separate_conservation_on_solved_domain'],'separate conservation tested only on solved D domain')
 family=sum(b[4] for b in blocks if P.get((sum([6,2,3,3,1,1][:b[0]%6])+(16 if b[0]>=6 else 0),)*2,Z)==P.get((sum([6,2,3,3,1,1][:b[1]%6])+(16 if b[1]>=6 else 0),)*2,Z))
 check(family==data['colour_family_dimension'],'factored K3 support dimension from accepted orbit coefficients')
 gauges=[cm(a) for a in data['gauge']]
 sources=[('singlet',14,1),('weak_doublet',6,2),('colour_antitriplet',24,3),('colour_triplet',8,3),('colour_weak_doublet',0,6),('conjugate_colour_weak_doublet',16,6)]
 sample_dims={}
 for name,s in data['samples'].items():
  c=vec(s['coordinates']);D=combine(ds,c);same(D,cm(s['D']),name+' actual D reconstruction')
  physical=[real(A) for label,A in source_labels(pi,D,gi,g,j,ji)];pp=rreduce(physical);fs=[cm(a) for a in s['fields']];fp=rreduce(real(a) for a in fs)
  check(len(pp)==len(fp)==len(fs)==s['dimension'],name+' physical span rank')
  check(all(not rr(a,fp) for a in physical),name+' labelled tuple in exported physical span')
  forms=[mul(a,comm(D,b)) for a in pi for b in pi];op=rreduce(real(a) for a in forms);of=[cm(a) for a in s['one_forms']]
  check(len(op)==len(rreduce(real(a) for a in of))==len(of)==s['one_form_dimension'],name+' actual one-form rank')
  check(all(not rr(real(a),op) for a in of),name+' one-form membership')
  if s['dimension']:
   actions=[rm(a) for a in s['gauge']]
   for X,A in zip(gauges,actions):
    for k,f in enumerate(fs):same(comm(X,f),combine(fs,{i:A.get((i,k),Z)[0] for i in range(len(fs))}),name+' actual physical gauge square')
   total=0
   for label,off,d in sources:
    bs=[{(i,j):X.get((off+i,off+j),Z) for i in range(d) for j in range(d) if X.get((off+i,off+j),Z)!=Z} for X in gauges[:-1]]
    for charge,multiplicity in s['charges'].get(label,{}).items():
     h=hom_dimension(actions,bs,int(charge));check(h==multiplicity,name+' independent charged Hom '+label+':'+charge);total+=h*d
   check(total==len(fs),name+' complete charged irreducible dimension')
  sample_dims[name]=len(fs)
 check(sample_dims['zero']==0 and sample_dims['invisible']==0 and bool(cm(data['samples']['invisible']['D'])),'nonzero D is not nonzero scalar')
 check(sample_dims['full22']==22 and sample_dims['misaligned']>4 and sample_dims['singlet']==2,'retained exotic/misalignment/singlet controls')
 for a,b in zip(data['domain_gauge'],data['quotient_gauge']):same(mul(Q,rm(a)),mul(rm(b),Q),'actual quotient gauge intertwiner')
 t=data['transport'];T=cm(t['frame']);Ti=inverse(T,32);tg=mul(adj(T),mul(g,T));tj=mul(Ti,mul(j,bar(T)));td=mul(Ti,mul(cm(data['samples']['colour_general']['D']),T))
 for A,key in [(tg,'metric'),(tj,'J'),(td,'D'),(mul(Ti,mul(P,T)),'P')]:same(A,cm(t[key]),'actual transported '+key)
 npi=[mul(Ti,mul(a,T)) for a in pi];ngi=inverse(tg,32);nji=inverse(tj,32);c=vec(data['samples']['colour_general']['coordinates']);D=combine(ds,c)
 old=dict(source_labels(pi,D,gi,g,j,ji))
 for label,A in source_labels(npi,td,ngi,tg,tj,nji):same(A,mul(Ti,mul(old[label],T)),'label-preserving transported square')
 # Semantics, registrar order and scoped claim checks (not Java identity checks).
 reg=(root/'groupimp/src/main/java/algebra/concrete/CCDRSession107Operations.java').read_text();graph=(root/'groupimp/src/main/java/mathematics/jordan/Session107TypedGraph.java').read_text();con=(root/'groupimp/src/main/java/algebra/concrete/ConcreteMathematics.java').read_text();owner=(root/'groupimp/src/main/java/algebra/concrete/EquivariantLocalCarrierDescentAlgebra.java').read_text()
 for token in ['labelled-physical-generating-map-post-c3','colour-union-support-post-c3','physical-field-sample-post-c3','support-locus-frame-post-c3']:
  assert token in reg and token in graph;counts['semantic_checks']+=1
 assert con.index('tannakianReconstruction=new')<con.index('localCarrierDescent=new')<con.index('exceptionalLieRepresentation=new')<con.index('CCDRSession106Operations.register')<con.index('CCDRSession107Operations.register');counts['semantic_checks']+=1
 assert 'session105=CCDRSession105Operations.register(this,m)' in owner;counts['semantic_checks']+=1
 assert not data['native_T3'] and not data['AD150_joint'] and not data['v6_implemented'] and not data['removed_inherited_premises'];counts['semantic_checks']+=1
 return dict(status='PASS',counts=counts,input_sha256=hashlib.sha256(export.read_bytes()).hexdigest(),dimensions=dict(domain=32,kernel=len(kernel),visible=qdim,full_upper=data['upper_bound'],label_operator_upper=lb,envelope=data['envelope_dimension'],colour_domain=len(inc),colour_family=family,colour_upper=data['colour_upper_bound'],samples=sample_dims),scope='Changed labelled map/support/quotient/physical images/characters/frame equations and registration semantics only; Java actual-parent controls separate. No C3 block-kernel, historical equation, anomaly or geometry census replay.')
if __name__=='__main__':
 export,basis,root,receipt=map(Path,sys.argv[1:5])
 try:result=main(export,basis,root)
 except Exception as ex:result=dict(status='FAILED',counts=counts,error=str(ex),traceback=traceback.format_exc());print(result['traceback'])
 receipt.parent.mkdir(parents=True,exist_ok=True);receipt.write_text(json.dumps(result,indent=2)+'\n');print(json.dumps(result,indent=2));sys.exit(0 if result['status']=='PASS' else 1)
