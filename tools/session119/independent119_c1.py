#!/usr/bin/env python3
"""NEW S119C1 variational/elimination/functional-descent equations only.
Imports accepted arithmetic/label definitions; no predecessor run/main/test.
Universal statements are proved analytically, not inferred from these examples.
"""
import argparse,datetime,hashlib,json,pathlib,sys,time,traceback
sys.path.insert(0,str(pathlib.Path(__file__).resolve().parents[1]/'session118'))
import independent118_c1 as base
from independent118_c1 import F,Z,ONE,C,plus,minus,times,add,sub,scale,adj,transpose,mul,eye,unpack,eq,scalar,sem,eliminate,inverse,kernel,sparse,labels
for k in C:C[k]=0
PARENTS={'matrix_identities':0,'matrix_entry_comparisons':0}
def rank(a,n,m):return len(eliminate(a,n,m)[1])
def dual(a,k):return adj(a) if k=='HERMITIAN' else transpose(a)
def compare(a,x,n,m,label,parent=False):
 scalar(x['rows']==n and x['columns']==m,label+' shape')
 before={k:C[k] for k in PARENTS};eq(a,unpack(x),n,m,label)
 if parent:
  for k in PARENTS:PARENTS[k]+=C[k]-before[k]
def join(a,b,offset):return add(a,{(i,offset+j):z for (i,j),z in b.items()})
def graph(P,n):
 edges=[]
 for v in range(n):
  for u in range(v+1,n):
   a={}
   for i in range(5):
    for j in range(i+1,5):
     row=base.EV.index((1<<i)|(1<<j));z=plus(P.get((row,v),Z),minus(P.get((row,u),Z)))
     if z!=Z:a[i,j]=z;a[j,i]=minus(z)
   if rank(a,5,5)==2:edges.append((v,u))
 L={}
 for u,v in edges:L=add(L,{(u,u):ONE,(v,v):ONE,(u,v):minus(ONE),(v,u):minus(ONE)})
 return L

def run(a):
 w=pathlib.Path(a.worktree);freeze=json.loads(pathlib.Path(a.freeze).read_text())
 for p,h in freeze['files'].items():sem(hashlib.sha256((w/p).read_bytes()).hexdigest()==h,'actual frozen input '+p)
 for p,h in freeze['authority_files'].items():sem(hashlib.sha256(pathlib.Path(p).read_bytes()).hexdigest()==h,'unchanged authority '+p)
 records=json.loads((w/'docs/audit/session119/continuation1/SESSION119_C1_RECORDS.json').read_text())
 sem(records['baseline']=='03140da44711a505d66ba621935eade298a8482a','accepted starting commit')
 for p,h in records['preserved_record_sha256'].items():sem(hashlib.sha256((w/p).read_bytes()).hexdigest()==h,'preserved old exact record '+p)
 sem([t['id'] for t in records['appended_tasks']]==['T'+str(i) for i in range(11529,11537)],'eight genuine continuation obligations')
 sem(records['next_unused']=='T11537','actual next unused')
 sem(records['scientific_status']['T10688']=='UNRESOLVED_FAMILY_SELECTION' and not records['scientific_status']['full_S'],'no promoted physical conclusion')
 x=json.loads(pathlib.Path(a.export).read_text());scalar(len(x['cases'])==5,'five new equation parents, not historical cohort')
 def validate(v):
  if isinstance(v,dict):
   if all(k in v for k in ['rows','columns','entries']):
    nr,nc=v['rows'],v['columns'];sem(nr>=0 and nc>=0,'nonnegative explicitly declared shape');seen=set()
    for cell in v['entries']:
     sem(len(cell)==4 and 0<=cell[0]<nr and 0<=cell[1]<nc,'entry inside actual declared shape');sem(tuple(cell[:2]) not in seen,'unique serialized coordinate');seen.add(tuple(cell[:2]))
   else:
    for y in v.values():validate(y)
  elif isinstance(v,list):
   for y in v:validate(y)
 validate(x);computed=[]
 for case,ci in zip(x['cases'],[0,6,1,12,2]):
  P,n=labels(ci);rr,piv=eliminate(P,16,n);r=len(piv);h=n-r;I=transpose(sparse(rr[:r]));N=kernel(adj(I),r,n);split=join(I,N,r);inv=inverse(split,n);gram=mul(adj(I),I);ret=mul(inverse(gram,r),adj(I));S=mul(P,transpose({(j,v):ONE for j,v in enumerate(piv)}));H=transpose(inverse(mul(adj(S),S),r));L=graph(P,n)
  scalar(case['catalogue']==ci and case['n']==n and case['r']==r,'native exterior-label dimensions')
  compare(I,case['I'],n,r,'accepted profile parent reconstructed',True)
  for key,b,nr,nc in [('N',N,n,h),('split',split,n,n),('inverse_split',inv,n,n),('gram',gram,r,r),('counting_retraction',ret,r,n)]:compare(b,case[key],nr,nc,'new variational '+key)
  eq(mul(inv,split),eye(n),n,n,'complete source split inverse');eq(mul(adj(I),N),{},r,h,'counting-orthogonal source complement')
  scalar(len(case['actions'])==4,'one actual graph plus three distinct pairing controls');model_actions={}
  for action in case['actions']:
   k=action['kind'];K=unpack(action['raw']);scalar(k in ['HERMITIAN','SYMMETRIC','ALTERNATING'],'explicit pairing kind')
   if action['label']=='actual_graph_energy':eq(K,L,n,n,'actual incidence energy reconstructed from native exterior labels')
   eq(dual(K,k),scale(K,minus(ONE)) if k=='ALTERNATING' else K,n,n,'actual source quadratic convention')
   A=mul(dual(I,k),mul(K,I));B=mul(dual(I,k),mul(K,N));Cc=mul(dual(N,k),mul(K,I));E=mul(dual(N,k),mul(K,N));ak=kernel(A,r,r);akdim=r-rank(A,r,r);defect=mul(Cc,ak)
   for key,b,nr,nc in [('light',A,r,r),('LC',B,r,h),('CL',Cc,h,r),('normal',E,h,h),('stationary_defect',defect,h,akdim),('counting_compression',mul(ret,mul(K,I)),r,r)]:compare(b,action[key],nr,nc,'new action '+key)
   eq(mul(gram,mul(ret,mul(K,I))),mul(adj(I),mul(K,I)),r,r,'action versus counting operator compression')
   block=add(add(A,{(i,r+j):z for (i,j),z in B.items()}),add({(r+i,j):z for (i,j),z in Cc.items()},{(r+i,r+j):z for (i,j),z in E.items()}))
   eq(mul(dual(split,k),mul(K,split)),block,n,n,'all four action blocks on identical source')
   eligible=h==0 or rank(E,h,h)==h;scalar(action['eliminable']==eligible,'invertibility proved, not adopted')
   if eligible:
    Ei=inverse(E,h) if h else {};ec=mul(Ei,Cc);correction=mul(B,ec);eff=sub(A,correction);lift=sub(I,mul(N,ec));kl=kernel(eff,r,r);klr=r-rank(eff,r,r);ks=mul(lift,kl)
    for key,b,nr,nc in [('inverse_normal',Ei,h,h),('correction',correction,r,r),('lift',lift,n,r),('effective',eff,r,r),('light_kernel',kl,r,klr),('full_kernel',ks,n,klr)]:compare(b,action[key],nr,nc,'new full stationary elimination '+key)
    eq(mul(dual(N,k),mul(K,lift)),{},h,r,'eliminated complementary Euler equation');eq(mul(dual(lift,k),mul(K,lift)),eff,r,r,'whole quadratic action on eliminated graph');eq(mul(K,ks),{},n,klr,'actual full stationary source kernel');scalar(rank(K,n,n)==h+rank(eff,r,r),'complete stationary kernel dimension, not just inclusion');scalar(rank(ks,n,klr)==klr,'stationary lift injective')
    pp=action['pencil'];K1=unpack(pp['interaction']);A1=mul(dual(I,k),mul(K1,I));B1=mul(dual(I,k),mul(K1,N));C1=mul(dual(N,k),mul(K1,I));E1=mul(dual(N,k),mul(K1,N));eq(E1,{},h,h,'actual interaction leaves complementary block constant');eq(dual(K1,k),scale(K1,minus(ONE)) if k=='ALTERNATING' else K1,n,n,'interaction pairing convention')
    s1=sub(A1,add(mul(B1,mul(Ei,Cc)),mul(B,mul(Ei,C1))));s2=scale(mul(B1,mul(Ei,C1)),minus(ONE));z=(F(pp['parameter'][0]),F(pp['parameter'][1]));value=add(eff,add(scale(s1,z),scale(s2,times(z,z))));source_at=add(K,scale(K1,z));direct=sub(mul(dual(I,k),mul(source_at,I)),mul(mul(dual(I,k),mul(source_at,N)),mul(Ei,mul(dual(N,k),mul(source_at,I)))))
    for key,b,nr,nc in [('constant',eff,r,r),('linear',s1,r,r),('quadratic',s2,r,r),('at',value,r,r),('source_at',source_at,n,n),('direct_at',direct,r,r)]:compare(b,pp[key],nr,nc,'new source-image polynomial '+key)
    eq(value,direct,r,r,'exact effective polynomial versus full source elimination')
    model_actions[action['label'],k]={'raw':K,'effective':eff,'lift':lift,'coefficients':[eff,s1,s2]}
    if k=='HERMITIAN':scalar(z[1]==0 and (h==0 or bool(s2)),'real Hermitian parameter and actual unavoidable quadratic interaction')
    if action['label']=='actual_graph_energy':
     scalar(rank(L,n,n)==n-1 and rank(eff,r,r)==r-1,'connected source energy kernel retained exactly');scalar(not defect,'graph stationary embedding although off-shell forcing can remain')
     if ci==2:scalar(bool(Cc) and bool(correction),'actual TWO source has nonzero off-shell forcing and nonzero elimination correction')
  computed.append(dict(n=n,r=r,h=h,I=I,N=N,split=split,inv=inv,R={(j,v):ONE for j,v in enumerate(piv)},H=H,actions=model_actions))
 for j,v in enumerate(x['arrows']):
  f=computed[v['from']];t=computed[v['to']];J={(i,k):ONE for i,k in enumerate(v['vertices'])};T=mul(f['R'],mul(J,t['I']));section=mul(inverse(t['H'],t['r']),mul(adj(T),f['H']));vertical=sub(eye(t['r']),mul(section,T))
  for key,b,nr,nc in [('T',T,f['r'],t['r']),('section',section,t['r'],f['r']),('vertical',vertical,t['r'],t['r'])]:compare(b,v[key],nr,nc,'accepted actual arrow parent '+key,True)
  for q in v['forms']:
   kind=q['kind'];coarse=unpack(q['coarse']);fine=mul(dual(T,kind),mul(coarse,T));desc=mul(dual(section,kind),mul(fine,section));defect=sub(fine,mul(dual(T,kind),mul(desc,T)))
   for key,b,nr,nc in [('fine',fine,t['r'],t['r']),('descended',desc,f['r'],f['r']),('defect',defect,t['r'],t['r']),('right_vertical',mul(fine,vertical),t['r'],t['r']),('left_vertical',mul(dual(vertical,kind),fine),t['r'],t['r'])]:compare(b,q[key],nr,nc,'new functional descent '+key)
   eq(desc,coarse,f['r'],f['r'],'unique descended coefficient recovered');scalar(not defect,'exact positive arrow functional, not projected equality')
  fine=t['H'];q=mul(adj(section),mul(fine,section));defect=sub(fine,mul(adj(T),mul(q,T)))
  for key,b in [('fine_metric',fine),('metric_defect',defect),('metric_right_vertical',mul(fine,vertical)),('metric_left_vertical',mul(adj(vertical),fine))]:compare(b,v[key],t['r'],t['r'],'new intrinsic-metric action comparison '+key)
  scalar(bool(defect)==(j==1),'nondegenerate fine form obstructed precisely on actual rank-loss arrow')
  if j==1:scalar(rank(fine,t['r'],t['r'])==t['r'] and rank(vertical,t['r'],t['r'])==1,'actual missing vertical kinetic direction is nonzero')
 scalar(len(x['frames'])==3,'one new nonunitary split-frame comparison per pairing convention')
 for f in x['frames']:
  d=computed[f['case']];n,r,h=d['n'],d['r'],d['h'];kind=f['kind'];gl=unpack(f['GL']);gh=unpack(f['GH']);block=add(gl,{(r+i,r+j):z for (i,j),z in gh.items()});G=mul(d['split'],mul(block,d['inv']));gi=inverse(G,n);gli=inverse(gl,r);model=d['actions']['actual_graph_energy' if kind=='HERMITIAN' else 'equipped_coupled_control',kind];raw=model['raw'];changed=mul(dual(gi,kind),mul(raw,gi));I,N=d['I'],d['N'];a2=mul(dual(I,kind),mul(changed,I));b2=mul(dual(I,kind),mul(changed,N));c2=mul(dual(N,kind),mul(changed,I));e2=mul(dual(N,kind),mul(changed,N));ei=inverse(e2,h) if h else {};s2=sub(a2,mul(b2,mul(ei,c2)));j2=sub(I,mul(N,mul(ei,c2)))
  for key,b,nr,nc in [('G',G,n,n),('raw',raw,n,n),('changed_raw',changed,n,n),('effective',model['effective'],r,r),('changed_effective',s2,r,r),('lift',model['lift'],n,r),('changed_lift',j2,n,r)]:compare(b,f[key],nr,nc,'new split-frame action '+key)
  eq(mul(G,I),mul(I,gl),n,r,'actual source light-frame square');eq(mul(G,N),mul(N,gh),n,h,'actual source complementary-frame square');eq(s2,mul(dual(gli,kind),mul(model['effective'],gli)),r,r,'global split-frame Schur covariance');eq(j2,mul(G,mul(model['lift'],gli)),n,r,'global full stationary lift covariance')
  for j,q in enumerate(f['coefficients']):
   scalar(q['degree']==j,'source-image coefficient degree retained');before=model['coefficients'][j];after=mul(dual(gli,kind),mul(before,gli));compare(before,q['before'],r,r,'source image before split frame');compare(after,q['after'],r,r,'source image after split frame')
 return {'status':'PASS','scope':'NEW S119C1 quadratic action/complete stationary elimination/functional descent/effective source-image polynomial/split-frame covariance; not physical source admission or full S','counts':dict(C),'included_accepted_parent_reconstruction':dict(PARENTS),'new_equation_matrix_identities':C['matrix_identities']-PARENTS['matrix_identities'],'new_equation_entry_comparisons':C['matrix_entry_comparisons']-PARENTS['matrix_entry_comparisons'],'old_acceptance_cohorts_run':False,'universal_proofs':'SESSION119_C1_DERIVATION.md; analytical, not inferred from finite examples','private_Java_claims':'Java only, not independently recertified'}

if __name__=='__main__':
 parser=argparse.ArgumentParser();parser.add_argument('--worktree',required=True);parser.add_argument('--freeze',required=True);parser.add_argument('--export',required=True);parser.add_argument('--receipt',required=True);a=parser.parse_args();start=time.monotonic();utc=datetime.datetime.now(datetime.timezone.utc).isoformat()
 try:r=run(a)
 except Exception as e:traceback.print_exc();r={'status':'FAIL','error':repr(e),'counts':dict(C)}
 r.update(started_utc=utc,ended_utc=datetime.datetime.now(datetime.timezone.utc).isoformat(),elapsed_seconds=time.monotonic()-start);pathlib.Path(a.receipt).write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2));sys.exit(0 if r['status']=='PASS' else 1)
