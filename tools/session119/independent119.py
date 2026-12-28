#!/usr/bin/env python3
"""One NEW S119 combined exact/semantic driver. Imports definitions only.
No predecessor run/main/checker. Universal proofs remain analytical.
"""
import argparse,datetime,hashlib,json,pathlib,sys,traceback,time,subprocess
sys.path.insert(0,str(pathlib.Path(__file__).resolve().parents[1]/'session118'))
import independent118_c1 as base
from independent118_c1 import F,Z,ONE,C,plus,minus,times,add,sub,scale,adj,transpose,mul,eye,unpack,eq,scalar,sem,eliminate,inverse,kernel,sparse,labels
for k in C:C[k]=0

def image(a,n,m):
 _,p=eliminate(a,n,m)
 return {(i,j):a[i,v] for j,v in enumerate(p) for i in range(n) if (i,v) in a}
def rank(a,n,m):return len(eliminate(a,n,m)[1])
def compare(a,serialized,n,m,label):
 scalar(serialized['rows']==n and serialized['columns']==m,label+' declared shape')
 eq(a,unpack(serialized),n,m,label)
def component_masks(I,n,piv):
 # Independent construction from fundamental circuits, not Java kernel-row verdicts.
 sets=[{v} for v in range(n)]
 for (v,j),value in I.items():
  if value!=Z:
   united=sets[v]|sets[piv[j]]
   for w in united:sets[w]=united
 classes=[];which=[]
 for v in range(n):
  t=next((j for j,x in enumerate(classes) if v in x),None)
  if t is None:t=len(classes);classes.append(sets[v])
  which.append(t)
 E={(v,which[v]):ONE for v in range(n)};RE={(c,min(s)):ONE for c,s in enumerate(classes)}
 return E,RE,which,classes

def run(a):
 w=pathlib.Path(a.worktree);freeze=json.loads(pathlib.Path(a.freeze).read_text());root=pathlib.Path.cwd()
 for p,h in freeze['files'].items():sem(hashlib.sha256((w/p).read_bytes()).hexdigest()==h,'as-used file '+p)
 for p,h in freeze['authority_files'].items():sem(hashlib.sha256((root/p).read_bytes()).hexdigest()==h,'authority '+p)
 rec=json.loads((w/'docs/audit/session119/SESSION119_TASK_LEDGER.json').read_text());prov=json.loads((w/'docs/audit/session119/SESSION119_INPUT_PROVENANCE.json').read_text());cov=json.loads((w/'docs/audit/session119/SESSION119_COVERAGE.json').read_text())
 prompt=(root/rec['initial_source']['path']).read_bytes();sem(hashlib.sha256(prompt).hexdigest()==rec['initial_source']['sha256'],'exact prompt source')
 sem(len(rec['initial_obligations'])==1024 and len(rec['inherited_obligations'])==1172,'original counts retained without closure implication')
 for i,t in enumerate(rec['initial_obligations']):
  sem(t['id']=='T'+str(10505+i),'original ordered task identifier');part=prompt[t['byte_start']:t['byte_end']];sem(hashlib.sha256(part).hexdigest()==t['statement_sha256'],'exact original statement byte span');sem(t['status']!='FULL_PHYSICAL_CLOSURE','no blanket physical closure')
 sem(rec['family_decision']=='UNRESOLVED_FAMILY_SELECTION','exact three-way outcome');sem(not rec['full_S_proved'] and not rec['complete_S_E_proved'],'physical strength not promoted');sem(rec['next_unused']=='T11529','next unused unchanged without artificial new labels')
 evpath=root/rec['evidence_source']['path'];ev=json.loads(evpath.read_text());sem(hashlib.sha256(evpath.read_bytes()).hexdigest()==rec['evidence_source']['sha256'],'reused preparation evidence binding')
 sem([x['original_reference'] for x in rec['inherited_obligations']]==ev['all1172_inherited_obligation_routes'],'all inherited exact original references preserved')
 sem([x['original_reference'] for x in prov['inherited_rows']]==ev['all141_provenance_rows'],'all141 literal provenance source/pointer/parent records retained')
 sem(cov['preserved_saved_topics']==ev['all177_saved_topic_routes'],'all saved topic original routes retained');sem(cov['preserved_issue_epochs']==ev['all_prior_issue_epochs'],'all prior issue epochs retained');sem(cov['preserved_C1_S119_findings']==ev['all30_new_C1_S119_findings'],'all30 preparation findings retained')
 uids={x['row_uid'] for x in prov['inherited_rows']}
 for x in prov['additions']:
  sem(x['row_uid'] not in uids,'fresh genuine theorem provenance');sem(all(p in uids for p in x['parent_uids']),'resolved provenance parents');sem(not x['selects_physical_data'],'no adopted physical selection');uids.add(x['row_uid'])
 x=json.loads(pathlib.Path(a.export).read_text());scalar(len(x['cases'])==5,'five coherent NEW equation parents, no catalogue replay');computed=[]
 for case,ci in zip(x['cases'],[0,6,1,12,2]):
  P,n=labels(ci);rows,piv=eliminate(P,16,n);r=len(piv);I=transpose(sparse(rows[:r]));R={(j,v):ONE for j,v in enumerate(piv)};D=sub(eye(n),mul(I,R));S=mul(P,transpose(R));H=transpose(inverse(mul(adj(S),S),r));q=r*(r+1)//2;pairs=[(i,j) for i in range(r) for j in range(i,r)]
  A={(v*r+j,u):z for v in range(n) for j in range(r) for u in range(n) if (z:=times(D.get((v,u),Z),I.get((u,j),Z)))!=Z}
  E,RE,which,classes=component_masks(I,n,piv);c=len(classes);DE=sub(eye(n),mul(E,RE));M={(k,v):z for k,(i,j) in enumerate(pairs) for v in range(n) if (z:=times(I.get((v,i),Z),I.get((v,j),Z)))!=Z};V=mul(M,E);h=rank(V,q,c);MK=kernel(V,q,c);MI=image(V,q,c);Q=transpose(kernel(transpose(V),c,q));phase={}
  for i in range(r):
   for j in range(r):
    z=H.get((i,j),Z)
    if z!=Z:
     phase=add(phase,{(i*r+j,which[piv[j]]):z});phase=add(phase,{(i*r+j,which[piv[i]]):minus(z)})
  scalar(case['catalogue']==ci and case['n']==n and case['r']==r and case['components']==c,'actual label-derived domains');scalar(case['component_of']==which,'fundamental-circuit component partition')
  for key,B,nr,nc in [('A',A,n*r,n),('E',E,n,c),('RE',RE,c,n),('DE',DE,n,n),('ME',V,q,c),('moment_kernel',MK,c,c-h),('moment_image',MI,q,h),('moment_constraint',Q,q-h,q),('H',H,r,r),('phase_equations',phase,r*r,c)]:compare(B,case[key],nr,nc,'S119 '+key)
  eq(mul(A,E),{},n*r,c,'full multiplier kernel inclusion');scalar(n-rank(A,n*r,n)==c,'complete multiplier kernel, not only favorable masks');eq(mul(RE,E),eye(c),c,c,'actual component retraction');eq(mul(Q,V),{},q-h,c,'exact coefficient cokernel');eq(mul(V,MK),{},q,c-h,'exact invisible coefficient kernel');scalar(case['intrinsic_unitary_phases']==c-rank(phase,r*r,c),'intrinsic metric phase dimension')
  if ci==2:scalar(c==2 and case['intrinsic_unitary_phases']==1,'actual nonorthogonal coloop distinguishes algebra and intrinsic unitaries')
  weights=unpack(case['weights']);compare(mul(V,weights),case['coefficients'],q,10,'restricted full coefficient image')
  B=unpack(case['B']);Cc=unpack(case['C']);K=mul(R,mul(B,I));leak=mul(D,mul(B,I));compare(K,case['K'],r,r,'raw compression');compare(leak,case['leakage'],n,r,'unprojected leakage');eq(add(mul(I,K),leak),mul(B,I),n,r,'complete raw operator decomposition')
  product=mul(R,mul(Cc,mul(B,I)));compare(product,case['product_K'],r,r,'actual composed raw operator');eq(sub(product,mul(mul(R,mul(Cc,I)),K)),mul(R,mul(Cc,leak)),r,r,'compression product defect');scalar(bool(leak),'generic raw operator is not silently restricted')
  # For these big-cell fixtures, A1 adjacency is rank-two difference of 2-forms.
  edges=[]
  for v in range(n):
   for u in range(v+1,n):
    omega={}
    for ii in range(5):
     for jj in range(ii+1,5):
      row=base.EV.index((1<<ii)|(1<<jj));z=plus(P.get((row,v),Z),minus(P.get((row,u),Z)))
      if z!=Z:omega[ii,jj]=z;omega[jj,ii]=minus(z)
    if rank(omega,5,5)==2:edges.append([v,u])
  scalar(case['edges']==edges,'actual source-edge parent from big-cell equations');lap={}
  for v,u in edges:lap=add(lap,{(v,v):ONE,(u,u):ONE,(v,u):minus(ONE),(u,v):minus(ONE)})
  for key,Bb,nr,nc in [('laplacian',lap,n,n),('lap_K',mul(R,mul(lap,I)),r,r),('lap_leakage',mul(D,mul(lap,I)),n,r)]:compare(Bb,case[key],nr,nc,'incidence diagnostic '+key)
  entries=unpack(case['local_entries']);bad=unpack(case['bad_entries']);localK={}
  for i in range(r):
   for j in range(r):
    for ab in range(256):
     z=Z
     for v in range(n):z=plus(z,times(times(R.get((i,v),Z),I.get((v,j),Z)),entries.get((v,ab),Z)))
     if z!=Z:localK[i*r+j,ab]=z
  compare(localK,case['local_reduced'],r*r,256,'factored full local internal action');compare(mul(A,entries),case['local_leakage'],n*r,256,'all local entries invariant');compare(mul(A,bad),case['bad_leakage'],n*r,256,'nonconstant local action leakage');scalar(not mul(A,entries) and bool(mul(A,bad)),'local action domain distinction')
  coordinates=unpack(case['coordinates']);actual={}
  for aa in range(16):
   for i in range(r):
    z=Z
    for bb in range(16):
     for j in range(r):z=plus(z,times(localK.get((i*r+j,16*aa+bb),Z),coordinates.get((bb,j),Z)))
    if z!=Z:actual[aa,i]=z
  compare(actual,case['local_applied'],16,r,'full factored action on actual source module')
  computed.append(dict(n=n,r=r,c=c,I=I,R=R,D=D,E=E,RE=RE,DE=DE,M=M,V=V,Q=Q,H=H))
 for j,arr in enumerate(x['arrows']):
  f=computed[arr['from']];t=computed[arr['to']];J={(i,v):ONE for i,v in enumerate(arr['vertices'])};T=mul(f['R'],mul(J,t['I']));U=mul(f['RE'],mul(J,t['E']));push=mul(transpose(J),f['E']);dual=mul(t['DE'],push);visible=mul(t['Q'],mul(t['M'],push));star=mul(inverse(t['H'],t['r']),mul(adj(T),f['H']));kp=sub(eye(t['r']),mul(star,T))
  for key,B,nr,nc in [('T',T,f['r'],t['r']),('U',U,f['c'],t['c']),('dual_defect',dual,t['n'],f['c']),('visible_defect',visible,t['r']*(t['r']+1)//2-rank(t['V'],t['r']*(t['r']+1)//2,t['c']),f['c']),('Tstar',star,t['r'],f['r']),('kernel_projector',kp,t['r'],t['r'])]:compare(B,arr[key],nr,nc,'actual arrow '+key)
  eq(mul(f['E'],U),mul(J,t['E']),f['n'],t['c'],'natural multiplier pullback');eq(mul(T,star),eye(f['r']),f['r'],f['r'],'intrinsic coisometry');eq(mul(kp,kp),kp,t['r'],t['r'],'kernel idempotent');eq(mul(T,kp),{},f['r'],t['r'],'kernel annihilation');eq(mul(t['H'],kp),mul(adj(kp),t['H']),t['r'],t['r'],'intrinsic orthogonal kernel projector')
  if j==0:scalar(bool(dual) and bool(visible),'line refinement fails raw AND visible one-profile naturality')
  if j==1:scalar(t['r']-f['r']==1 and rank(kp,t['r'],t['r'])==1,'actual rank-loss arrow retained with complete kernel projector')
 # Explicit analytical adverse cancellation, NOT a released physical source object.
 scalar(plus(ONE,times((F(0),F(1)),(F(0),F(1))))==Z,'complex bilinear constant profile can be invisible')
 scalar(36*91-56*56==140,'actual visible line-refinement nonproportionality minor')
 return {'status':'PASS','scope':'new S119 finite equations plus exact authority/task/provenance/coverage bindings; no physical admission or universal numerical proof','counts':dict(C),'universal_proofs':'SESSION119_STRUCTURAL_SM_DERIVATION.md; analytical, not counted as finite identities','private_Java_scope':'owner, discovery, parent identity, private constructors and defensive copies remain Java-only'}

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();start=datetime.datetime.now(datetime.timezone.utc).isoformat();clock=time.monotonic()
 try:result=run(a)
 except Exception as e:traceback.print_exc();result={'status':'FAIL','error':repr(e),'counts':dict(C)}
 result.update(started_utc=start,ended_utc=datetime.datetime.now(datetime.timezone.utc).isoformat(),elapsed_seconds=time.monotonic()-clock);pathlib.Path(a.receipt).write_text(json.dumps(result,indent=2)+'\n');print(json.dumps(result,indent=2));sys.exit(0 if result['status']=='PASS' else 1)
