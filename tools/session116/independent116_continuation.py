#!/usr/bin/env python3
"""One combined extension reconstruction; no producer verdicts or old test drivers.
Sparse exact Gaussian rational matrices. Previous accepted A5 embeddings are
matched immutable inputs only; their old Lie/branching census is NOT replayed.
"""
import argparse,json,pathlib,hashlib,time,traceback
from fractions import Fraction as F
from collections import defaultdict
Z=(F(0),F(0));ONE=(F(1),F(0));II=(F(0),F(1))
C={'matrix_identities':0,'matrix_entry_comparisons':0,'scalar_assertions':0,'semantic_binding_assertions':0,'independent_private_Java_claims':0}
def plus(a,b):return(a[0]+b[0],a[1]+b[1])
def minus(a):return(-a[0],-a[1])
def times(a,b):return(a[0]*b[0]-a[1]*b[1],a[0]*b[1]+a[1]*b[0])
def bar(a):return(a[0],-a[1])
def div(a,b):
 d=b[0]*b[0]+b[1]*b[1];z=times(a,bar(b));return(z[0]/d,z[1]/d)
def add(a,b):
 d=dict(a)
 for k,v in b.items():
  z=plus(d.get(k,Z),v)
  if z==Z:d.pop(k,None)
  else:d[k]=z
 return d
def neg(a):return{k:minus(v) for k,v in a.items()}
def sub(a,b):return add(a,neg(b))
def scale(a,z):return{k:w for k,v in a.items() if (w:=times(v,z))!=Z}
def conj(a):return{k:bar(v) for k,v in a.items()}
def transpose(a):return{(j,i):v for (i,j),v in a.items()}
def adj(a):return transpose(conj(a))
def mul(a,b):
 rows=defaultdict(list)
 for (i,j),v in b.items():rows[i].append((j,v))
 d={}
 for (i,k),v in a.items():
  for j,w in rows[k]:
   t=(i,j);z=plus(d.get(t,Z),times(v,w))
   if z==Z:d.pop(t,None)
   else:d[t]=z
 return d
def comm(a,b):return sub(mul(a,b),mul(b,a))
def eye(n):return{(i,i):ONE for i in range(n)}
def block(a,rr,cc):return{(i,j):a[r,c] for i,r in enumerate(rr) for j,c in enumerate(cc) if (r,c) in a}
def unpack(x):return{(int(i),int(j)):(F(r),F(s)) for i,j,r,s in x['entries']}
def eq(a,b,n,m,label):
 C['matrix_identities']+=1;C['matrix_entry_comparisons']+=n*m
 if a!=b:raise AssertionError(label+': '+str(list(set(a.items())^set(b.items()))[:3]))
def scalar(v,label):
 C['scalar_assertions']+=1
 if not v:raise AssertionError(label)
def sem(v,label):
 C['semantic_binding_assertions']+=1
 if not v:raise AssertionError(label)
def eliminate(a,n,m):
 rows=[[a.get((i,j),Z) for j in range(m)] for i in range(n)];piv=[];r=0
 for col in range(m):
  k=next((i for i in range(r,n) if rows[i][col]!=Z),None)
  if k is None:continue
  rows[r],rows[k]=rows[k],rows[r];q=rows[r][col];rows[r]=[div(v,q) for v in rows[r]]
  for i in range(n):
   if i!=r and rows[i][col]!=Z:
    q=rows[i][col];rows[i]=[plus(v,minus(times(q,w))) for v,w in zip(rows[i],rows[r])]
  piv.append(col);r+=1
  if r==n:break
 return rows,piv
def inverse(a,n):
 b=dict(a);b.update({(i,n+i):ONE for i in range(n)});r,p=eliminate(b,n,2*n)
 scalar(p[:n]==list(range(n)),'invertible new coordinate map')
 return{(i,j):r[i][n+j] for i in range(n) for j in range(n) if r[i][n+j]!=Z}
def determinant(a,n):
 r=[[a.get((i,j),Z) for j in range(n)] for i in range(n)];d=ONE
 for j in range(n):
  k=next((i for i in range(j,n) if r[i][j]!=Z),None)
  if k is None:return Z
  if k!=j:r[j],r[k]=r[k],r[j];d=minus(d)
  q=r[j][j];d=times(d,q)
  for i in range(j+1,n):
   if r[i][j]!=Z:
    x=div(r[i][j],q)
    for c in range(j+1,n):r[i][c]=plus(r[i][c],minus(times(x,r[j][c])))
    r[i][j]=Z
 return d
def masks(n,k):return[x for x in range(1<<n) if x.bit_count()==k]
def compound(a,n,k):
 ms=masks(n,k);d={}
 for i,x in enumerate(ms):
  rr=[t for t in range(n) if x>>t&1]
  for j,y in enumerate(ms):
   cc=[t for t in range(n) if y>>t&1];v=determinant(block(a,rr,cc),k)
   if v!=Z:d[i,j]=v
 return d
EV=masks(5,0)+masks(5,2)+masks(5,4)
# Actual Session84 order is ascending bit masks, not degree-sorted.
EV=[x for x in range(32) if x.bit_count()%2==0];OD=[x for x in range(32) if x.bit_count()%2]
def exterior_lie(a,n=5):
 d={}
 for m in range(1<<n):
  for j in range(n):
   if not(m>>j&1):continue
   rem=m^(1<<j)
   for i in range(n):
    if rem>>i&1:continue
    v=a.get((i,j),Z)
    if ((m&((1<<j)-1)).bit_count()+(rem&((1<<i)-1)).bit_count())%2:v=minus(v)
    if v!=Z:d=add(d,{(rem|(1<<i),m):v})
 return d
def exterior_group(a,n=5):
 d={}
 for k in range(n+1):
  ms=masks(n,k);v=compound(a,n,k)
  for (i,j),z in v.items():d[ms[i],ms[j]]=z
 return d
def linear(mats,c):
 a={}
 for k,m in enumerate(mats):a=add(a,scale(m,c.get((k,0),Z)))
 return a
def complete(e,o):
 a={}
 for (i,j),v in e.items():a[i,EV[j]]=v
 for (i,j),v in o.items():a[i,OD[j]]=v
 return a
def retract(e,o):
 a={}
 for (i,j),v in e.items():a[EV[i],j]=v
 for (i,j),v in o.items():a[OD[i],j]=v
 return a
def kernel_certificate(a,n,m,k,cols,label):
 eq(mul(a,k),{},n,cols,label+' kernel equation');r,p=eliminate(a,n,m);scalar(cols==m-len(p),label+' exact nullity');_,q=eliminate(k,m,cols);scalar(len(q)==cols,label+' full independent kernel basis')
def constraints(defects):
 rows=[]
 for i in range(32):
  for j in range(32):
   if i.bit_count()%2!=j.bit_count()%2:
    scalar(all(d.get((i,j),Z)==Z for d in defects),'grading-even new coefficient defects');continue
   for part in [0,1]:
    row=[(d.get((i,j),Z)[part],F(0)) for d in defects]
    if any(z!=Z for z in row):rows.append(row)
 return{(i,j):v for i,row in enumerate(rows) for j,v in enumerate(row) if v!=Z},len(rows)
def run(args):
 root=pathlib.Path('.');freeze=json.loads(pathlib.Path(args.freeze).read_text())
 for p,s in freeze['files'].items():sem(hashlib.sha256((root/p).read_bytes()).hexdigest()==s,'as-used '+p)
 for f in freeze['authority_files']:sem(hashlib.sha256(pathlib.Path(f['path']).read_bytes()).hexdigest()==f['sha256'],'unchanged authority')
 ledger=json.loads(pathlib.Path('docs/audit/session116/continuation/SESSION116_TASK_LEDGER_CONTINUATION.json').read_text());sem([r['id'] for r in ledger['appended_assertions']]==['T'+str(i) for i in range(9962,9986)],'24 new contiguous obligations');sem(ledger['new_native_inputs']==[],'no adopted selector');sem(ledger['family_decision']=='UNRESOLVED_FAMILY_SELECTION','physical theorem not promoted')
 x=json.loads(pathlib.Path(args.export).read_text());get=lambda k:unpack(x[k]);S=get('chart');Si=get('chart_inverse');U=get('normalizer');Ui=inverse(U,5)
 base={};slots=[0,1,0,1,2,2];sign=[1,1,-1,-1,-1,1]
 for j in range(6):base[slots[j],j]=ONE;base[3+slots[j],j]=(F(0),F(sign[j]))
 ext=eye(6)
 for i in range(5):
  for j in range(5):
   ext.pop((i,j),None)
   if (i,j) in U:ext[i,j]=U[i,j]
 eq(S,mul(base,ext),6,6,'actual transported Cayley chart');eq(mul(Si,S),eye(6),6,6,'Cayley inverse')
 H={}
 for i in range(3):H[i,3+i]=II;H[3+i,i]=minus(II)
 eq(mul(adj(S),mul(H,S)),get('signature'),6,6,'actual source Hermitian signature chart')
 W=get('compact_witt');Wi=inverse(W,10);rootC=get('root_creator');targetC=get('target_creator');V=get('vector_total')
 eq(mul(W,mul(V,mul(Wi,mul(rootC,U)))),targetC,10,5,'actual creator normalizer, no new rotor')
 T={(0,0):ONE,(31,31):determinant(S,6)}
 for d in [2,4]:
  ms=masks(6,d)
  for (i,j),z in compound(S,6,d).items():T[ms[i]&31,ms[j]&31]=z
 eq(T,get('exterior'),32,32,'Lambda2/Lambda4 and determinant-line map');eq(mul(get('exterior_inverse'),T),eye(32),32,32,'actual exterior inverse')
 R=get('source_R');basis=[unpack(v) for v in x['source_basis32']]
 for j,b in enumerate(basis):eq(conj(b),linear(basis,{(i,0):z for (i,c),z in R.items() if c==j}),56,56,'source conjugation lower-level56 certificate')
 eq(mul(R,conj(R)),eye(32),32,32,'source real square');scalar(all(i.bit_count()%2!=j.bit_count()%2 for i,j in R),'source real parity exchange')
 previous=json.loads(pathlib.Path(freeze['previous_A5_export']).read_text());old={k:unpack(v) for k,v in previous['a5'].items()}
 def rho(a):
  out={}
  for (i,j),v in a.items():
   if i==j and i==5:continue
   out=add(out,scale(old[f'{i},h' if i==j else f'{i},{j}'],v))
  return out
 for raw,rawg in zip(x['creator_generators'],x['source_generators']):
  a=unpack(raw);sg=unpack(rawg);a6=dict(a);eq(sg,rho(mul(S,mul(a6,Si))),56,56,'same-parent source-real compact generator');eq(conj(sg),sg,56,56,'actual source-realness');act=exterior_lie(a)
  eq(mul(R,conj(act)),mul(act,R),32,32,'real gauge/source conjugation square')
  for j,b in enumerate(basis):eq(comm(sg,b),linear(basis,{(i,0):v for (i,c),v in act.items() if c==j}),56,56,'new real-chart Fock action, complete32 basis')
 bad={(0,2):ONE,(2,0):minus(ONE)};bad=mul(Ui,mul(bad,U));badsource=rho(mul(S,mul(bad,Si)));scalar(conj(badsource)!=badsource,'compact SU5 off-block source-real obstruction')
 obs=x['observations'];wa=unpack(obs['group_weak']);cb=unpack(obs['group_colour']);z=tuple(F(v) for v in obs['group_phase']);std=eye(6)
 for i in range(2):
  for j in range(2):
   std.pop((i,j),None)
   v=times(wa.get((i,j),Z),times(z,times(z,z)))
   if v!=Z:std[i,j]=v
 for i in range(3):
  for j in range(3):
   std.pop((i+2,j+2),None);v=times(cb.get((i,j),Z),times(bar(z),bar(z)))
   if v!=Z:std[i+2,j+2]=v
 sourceGroup=mul(base,mul(std,inverse(base,6)));eq(sourceGroup,unpack(obs['source_group']),6,6,'actual parameterized GSM group')
 actual6=mul(Si,mul(sourceGroup,S));actual5=block(actual6,list(range(5)),list(range(5)));extgroup=exterior_group(actual5);gv=unpack(obs['group_vector'])
 eq(unpack(obs['source_group_input']),linear(basis,gv),56,56,'actual group input');eq(unpack(obs['source_group_output']),linear(basis,mul(extgroup,gv)),56,56,'actual source adjoint group output')
 bridges=[]
 for key in ['bridge1','bridge2']:
  b=x[key];m=lambda n:unpack(b[n]);r=m('R');rr=m('Rp');mm=m('M');mp=m('Mp');p=m('P');rs=m('source_R');q=block(rs,OD,EV);br=complete(r,mul(rr,inverse(q,16)));bri=retract(mm,mul(q,mp));bf=complete(r,mul(rr,inverse(p,16)));bfi=retract(mm,mul(p,mp))
  for name,expected in [('source',br),('source_inverse',bri),('fock',bf),('fock_inverse',bfi)]:eq(m(name),expected,32,32,'actual equipped '+name)
  eq(mul(br,rs),mul(m('J'),conj(br)),32,32,'unique source-real completion');eq(mul(bri,br),eye(32),32,32,'source completion inverse');eq(mul(bfi,bf),eye(32),32,32,'conjugate-Fock completion inverse');bridges.append((br,bri,bf,bfi,rs,m('metric'),m('J')))
 b,bi,bf,bfi,rs,metric,J=bridges[0];bt,bti,_,_,rt,_,_=bridges[1];arrow=mul(bti,mul(get('incoming_physical'),b));eq(arrow,get('arrow'),32,32,'actual preceding-tail arrow square');eq(mul(rt,conj(arrow)),mul(arrow,rs),32,32,'actual source-real supplied-arrow naturality')
 K=mul(adj(b),mul(metric,b));eq(K,get('K'),32,32,'actual pulled-back kinetic metric');eq(mul(adj(R),mul(K,R)),conj(K),32,32,'source-metric antiunitarity')
 for a in x['creator_generators']:
  A=exterior_lie(unpack(a));eq(add(mul(adj(A),K),mul(K,A)),{},32,32,'same-object compact gauge kinetic invariance')
 C10=get('C10');C4=get('C4');product=sub(mul(R,conj(C10)),eye(32));ie=get('intersection_even');io=get('intersection_odd')
 for key,idx,ker in [('even',EV,ie),('odd',OD,io)]:kernel_certificate(block(product,idx,idx),16,16,ker,x['intersection_'+key]['columns'],'simultaneous source/D7 '+key)
 amps=[unpack(a) for a in x['amplitudes']];sourceops=[];fockops=[]
 for a in amps:
  ar=mul(J,mul(conj(a),inverse(J,32)))
  for D in [add(a,ar),scale(sub(a,ar),II)]:sourceops.append(mul(bi,mul(D,b)));fockops.append(mul(bfi,mul(D,bf)))
 for prefix,ops in [('source',sourceops),('fock',fockops)]:
  defects=[]
  for expected,raw in zip(ops,x['operator_'+prefix]):
   eq(unpack(raw),expected,32,32,'actual full32 operator '+prefix);defects.append(sub(mul(R,conj(expected)),mul(expected,R)))
  A,n=constraints(defects);eq(A,get('constraints_'+prefix),n,20,'exact real coefficient equation extraction');kernel_certificate(A,n,20,get('kernel_'+prefix),x['kernel_'+prefix]['columns'],prefix+' real20 reality pullback')
 scalar(x['kernel_source']['columns']==20,'J-real envelope acquires no source-reality constraint under intertwining completion')
 he=unpack(obs['spin_even']);ho=unpack(obs['spin_odd']);Roe=block(R,EV,OD);Roe2=block(R,OD,EV);cLR=block(C4,[0,1],[2,3]);cRL=block(C4,[2,3],[0,1]);ce=mul(Roe,mul(conj(ho),transpose(cLR)));co=mul(Roe2,mul(conj(he),transpose(cRL)));eq(ce,unpack(obs['source_charge_even']),16,2,'factored source charge even');eq(co,unpack(obs['source_charge_odd']),16,2,'factored source charge odd')
 gam=[unpack(a) for a in x['gamma4']]
 for mu,gamma in enumerate(gam):
  alpha=mul(gam[0],gamma);ke=block(K,EV,EV);ko=block(K,OD,OD);je=mul(adj(he),mul(ke,he));jo=mul(adj(ho),mul(ko,ho));z=Z
  for a in range(2):
   for b0 in range(2):z=plus(z,plus(times(je.get((a,b0),Z),alpha.get((a,b0),Z)),times(jo.get((a,b0),Z),alpha.get((2+a,2+b0),Z))))
  scalar(z==tuple(F(v) for v in obs['currents'][mu]),'factored actual4D current')
 return {'status':'PASS','counts':C,'derived_dimensions':{'source_real_family_carrier':96,'simultaneous_even_complex':x['intersection_even']['columns'],'simultaneous_odd_complex':x['intersection_odd']['columns'],'simultaneous_total_half_real':2*(x['intersection_even']['columns']+x['intersection_odd']['columns']),'source_completion_real_coefficients':x['kernel_source']['columns'],'fock_completion_real_coefficients':x['kernel_fock']['columns']},'scope':'new real gauge/source32/equipped/arrow/current/reality/operator equations only; old A5 used as matched immutable input','not_proved':['physical eligibility/U/t/commonB','source-selected Cartan or compact SU5','native physical Weyl/statistics/mirrors/scalar exclusivity or allP7','private Java identity/discovery']}
def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--freeze',required=True);p.add_argument('--out',required=True);a=p.parse_args();start=time.time()
 try:r=run(a)
 except Exception as e:r={'status':'FAIL','error':str(e),'traceback':traceback.format_exc(),'counts':C}
 r.update(elapsed_seconds=time.time()-start,freeze_sha256=hashlib.sha256(pathlib.Path(a.freeze).read_bytes()).hexdigest());out=pathlib.Path(a.out);out.parent.mkdir(parents=True,exist_ok=True);out.write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2));raise SystemExit(0 if r['status']=='PASS' else 1)
if __name__=='__main__':main()
