#!/usr/bin/env python3
"""NEW S117 lower-formula reconstruction + immutable semantics, once at freeze.
Imports only exact sparse arithmetic definitions; never calls any old run/main.
"""
import argparse,json,pathlib,sys,hashlib,subprocess,time,traceback,re
sys.path.insert(0,str(pathlib.Path(__file__).resolve().parents[1]/'session116'))
from independent116_continuation import F,Z,ONE,II,C,plus,minus,times,bar,div,add,sub,scale,conj,adj,transpose,mul,comm,eye,block,unpack,eq,scalar,sem,inverse,eliminate,determinant,exterior_group,exterior_lie,EV,OD
for k in C:C[k]=0

def half(h):return(h['chirality'],unpack(h['even']),unpack(h['odd']))
def heq(a,b,s):
 scalar(a[0]==b[0],s+' chirality');eq(a[1],b[1],16,2,s+' even');eq(a[2],b[2],16,2,s+' odd')
def hadd(a,b):
 scalar(a[0]==b[0],'same total half for sum');return(a[0],add(a[1],b[1]),add(a[2],b[2]))
def hscale(a,z):return(a[0],scale(a[1],z),scale(a[2],z))
def hinternal(u,h):return(h[0],mul(block(u,EV,EV),h[1]),mul(block(u,OD,OD),h[2]))
def hspacetime(s,h,flip=False):
 e=0 if h[0]==1 else 2;o=2-e;te=2-e if flip else e;to=2-o if flip else o
 return(-h[0] if flip else h[0],mul(h[1],transpose(block(s,[te,te+1],[e,e+1]))),mul(h[2],transpose(block(s,[to,to+1],[o,o+1]))))
def evaluate(j,potential,omega,gamma):
 h=half(j['value']);d=[half(x) for x in j['partial']];out=(-h[0],{},{})
 for mu in range(4):
  spin={};n=0
  for a in range(4):
   for b in range(a+1,4):spin=add(spin,scale(mul(gamma[a],gamma[b]),(F(omega[mu][n])/2,F(0))));n+=1
  nabla=hadd(d[mu],hadd(hinternal(potential[mu],h),hspacetime(spin,h)))
  out=hadd(out,hscale(hspacetime(gamma[mu],nabla,True),II))
 return out

def chars(d):
 w=[(1,0),(-1,1),(0,-1)]
 return w if d==2 else [tuple(-x for x in v) for v in w] if d==4 else [tuple(w[(k+1)%3][a]-w[(k+2)%3][a] for a in range(2)) for k in range(3)]
def compact(n):
 out=[]
 for i in range(n):
  for j in range(i+1,n):out.extend([{(i,j):ONE,(j,i):minus(ONE)},{(i,j):II,(j,i):II}])
 for i in range(n-1):out.append({(i,i):II,(n-1,n-1):minus(II)})
 return out

def run(args):
 w=pathlib.Path(args.worktree);freeze=json.loads(pathlib.Path(args.freeze).read_text());workspace=pathlib.Path(freeze['workspace'])
 for p,s in freeze['files'].items():sem(hashlib.sha256((w/p).read_bytes()).hexdigest()==s,'as-used '+p)
 for a in freeze['authority_files']:sem(hashlib.sha256((workspace/a['path']).read_bytes()).hexdigest()==a['sha256'],'authority '+a['path'])
 sem(freeze['selected_class']=='Session117SourceSelectionTest','new cohort only');sem(freeze['new_operations']==['e7-cartan-family-descent-s117','ordinary-equipped-kinetics-s117'],'concrete operation names')
 x=json.loads(pathlib.Path(args.export).read_text())
 # Exact source-matrix character certificates, not producer obstruction flags.
 for row in x['characters']:
  expected=chars(row['degree'])[row['family']];scalar(list(expected)==row['characters'],'derived integral torus character')
  v=unpack(row['v']);scalar(bool(v),'nonzero actual source evaluation')
  for a in range(2):
   h=unpack(row['h'][a]);b=comm(h,v);eq(b,unpack(row['bracket'][a]),56,56,'actual new torus bracket');eq(b,scale(v,(F(0),F(expected[a]))),56,56,'full56 character identity')
 # Complete 18x9 Hom equations. Entrywise weights give the entire solution, not samples.
 for row in x['homs']:
  f,t=chars(row['from']),chars(row['to']);e={}
  for a in range(2):
   for i in range(3):
    for j in range(3):
     v=t[i][a]-f[j][a]
     if v:e[9*a+3*i+j,3*i+j]=(F(v),F(0))
  eq(e,unpack(row['equations']),18,9,'complete two-generator Hom equations')
  basis=[]
  for i in range(3):
   for j in range(3):
    if t[i]==f[j]:basis.append({(i,j):ONE})
  scalar(len(basis)==len(row['basis']),'complete Hom dimension from disjoint weights')
  for a,b in zip(basis,row['basis']):eq(a,unpack(b),3,3,'actual Hom basis')
 # No common line twist: character sum zero and disjoint sets; arithmetic not adoption.
 for d in [0,2,4]:scalar([sum(v[a] for v in chars(d)) for a in range(2)]==[0,0],'three-character determinant trivial')
 for d,e in [(0,2),(0,4),(2,4)]:scalar(set(chars(d)).isdisjoint(chars(e)),'disjoint stabilizer characters')
 z=unpack(x['phases']);phases=[z.get((0,k),Z) for k in range(3)];product=ONE
 for q in phases:scalar(times(q,bar(q))==ONE,'compact torus phase');product=times(product,q)
 scalar(product==ONE,'determinant-one torus')
 for row in x['torus']:
  k=row['family'];u={}
  for i,m in enumerate(EV):u[i,i]=phases[k] if m.bit_count()==2 else bar(phases[k]) if m.bit_count()==4 else div(phases[(k+1)%3],phases[(k+2)%3])
  eq(u,unpack(row['action']),16,16,'sector-sensitive finite torus action');eq(mul(u,unpack(row['input'])),unpack(row['output']),16,1,'actual real-family torus square')
 eq(unpack(x['support_image_from']),unpack(x['support_image_to']),56,56,'new equal-support image example')
 supports=[]
 for l in x['support_lambda']:
  l=list(map(F,l));supports.append([int(v!=0) for v in l]+[int(l[i]!=l[j]) for i in range(3) for j in range(i+1,3)])
 scalar(supports[0]==supports[1]==x['support'],'fixed support signature; universal iff is analytic proof')
 # Original equipped metric, independently pulled from actual frame and bridge.
 q=x['finite'];K=unpack(q['metric']);B=unpack(q['bridge']);G=unpack(q['frame_metric']);R=unpack(q['R']);N=unpack(q['normalizer']);Ni=inverse(N,5)
 eq(K,mul(adj(B),mul(G,B)),32,32,'ORIGINAL equipped metric, not new Clifford Gram metric');eq(K,adj(K),32,32,'actual equipped Hermitian form');eq(sub(mul(adj(R),mul(K,R)),conj(K)),unpack(q['source_metric_defect']),32,32,'actual source antiunitarity defect')
 scalar(all(i==j and v[1]==0 and v[0]>0 for (i,j),v in K.items()) and len(K)==32,'positive diagonal actual fixture metric; no universal physical adoption')
 def creator(w,c,theta):
  d={(i,j):v for (i,j),v in w.items()};d.update({(i+2,j+2):v for (i,j),v in c.items()})
  for i in range(5):d=add(d,{(i,i):(F(0),F(theta)*(3 if i<2 else -2))})
  return mul(Ni,mul(d,N))
 generators=[exterior_lie(creator(a,{},0)) for a in compact(2)]+[exterior_lie(creator({},a,0)) for a in compact(3)]+[exterior_lie(creator({},{},1))]
 for i,a in enumerate(generators):
  defect=add(mul(adj(a),K),mul(K,a));eq(defect,unpack(q['gauge_defects'][i]),32,32,'new ordinary4D equipped-metric gauge defect');eq(defect,{},32,32,'ordinary gauge invariance WITHOUT Clifford10 Hermiticity')
 # Reconstruct finite U directly from five creator coordinates and all-degree minors.
 w2,c3=unpack(q['weak']),unpack(q['colour']);phase=tuple(map(F,q['phase']));z3=times(times(phase,phase),phase);zm2=times(bar(phase),bar(phase));v=scale(w2,z3);v.update({(i+2,j+2):times(a,zm2) for (i,j),a in c3.items()});v=mul(Ni,mul(v,N));U=exterior_group(v);eq(U,unpack(q['U']),32,32,'finite GSM exterior matrix from lower-dimensional group input');Ui=inverse(U,32)
 eq(mul(adj(U),mul(K,U)),K,32,32,'finite compact gauge invariant ORIGINAL metric')
 # SAME-pair vector/diagnostic-operator comparison, not physical scalar selection.
 creators=unpack(q['creator']);annihilators=unpack(q['annihilator']);frame=dict(creators);frame.update({(i,j+5):a for (i,j),a in annihilators.items()});diag=dict(v);diag.update({(i+5,j+5):bar(a) for (i,j),a in v.items()});rc=unpack(q['compact_coordinates']);rci=inverse(rc,10);vec=mul(rci,mul(frame,mul(diag,mul(inverse(frame,10),rc))));eq(vec,unpack(q['vector']),10,10,'actual compact vector action from same creator/annihilator frames');eq(mul(transpose(vec),vec),eye(10),10,10,'compact orthogonal vector action');scalar(determinant(vec,10)==ONE,'orientation-preserving vector action')
 coeff=unpack(q['operator_coefficients']);coeff_a={}
 for i in range(10):
  for parity in range(2):
   z=Z
   for j in range(10):z=plus(z,times(vec.get((i,j),Z),coeff.get((2*j+parity,0),Z)))
   if z!=Z:coeff_a[2*i+parity,0]=z
 eq(coeff_a,unpack(q['operator_coefficients_a']),20,1,'two real diagnostic coefficient vectors, not species count');operator=unpack(q['operator']);operator_a=unpack(q['operator_a']);eq(mul(U,mul(operator,Ui)),operator_a,32,32,'whole unprojected operator finite gauge square');eq(mul(R,conj(operator)),mul(operator,R),32,32,'same operator source-real condition, not a selector')
 logs=[exterior_lie(creator(unpack(a),unpack(b),t)) for a,b,t in zip(q['xi_weak'],q['xi_colour'],q['xi_theta'])]
 for a,b in zip(logs,q['X']):eq(a,unpack(b),32,32,'actual right-logarithmic derivative representation')
 field=half(q['jet']['value']);transformed=half(q['jet_a']['value']);heq(hinternal(U,field),transformed,'finite transformed field')
 for mu in range(4):
  expect=hadd(hinternal(U,half(q['jet']['partial'][mu])),hinternal(logs[mu],transformed));heq(expect,half(q['jet_a']['partial'][mu]),'finite inhomogeneous first jet')
 pot=[unpack(a) for a in q['potential']];pot_a=[unpack(a) for a in q['potential_a']]
 for mu in range(4):eq(sub(mul(U,mul(pot[mu],Ui)),logs[mu]),pot_a[mu],32,32,'finite inhomogeneous connection law')
 gamma=[unpack(a) for a in q['gamma4']];original=evaluate(q['jet'],pot,q['omega'],gamma);changed=evaluate(q['jet_a'],pot_a,q['omega'],gamma)
 heq(original,half(q['output']),'lower-formula original differential expression');heq(changed,half(q['output_a']),'finite transformed S116 differential expression');heq(changed,hinternal(U,original),'finite local gauge covariance, not only infinitesimal')
 def density(h,out):
  y=hspacetime(gamma[0],out,True);a=add(mul(adj(h[1]),mul(block(K,EV,EV),y[1])),mul(adj(h[2]),mul(block(K,OD,OD),y[2])))
  return plus(a.get((0,0),Z),a.get((1,1),Z))
 den=density(field,original);scalar(den==tuple(map(F,q['density'])),'original-equipped-metric kinetic coefficient');scalar(den==density(transformed,changed),'finite gauge invariance of ordinary kinetic coefficient')
 def odd_action(m,h):return(-h[0],mul(block(m,EV,OD),h[2]),mul(block(m,OD,EV),h[1]))
 heq(odd_action(operator_a,transformed),hinternal(U,odd_action(operator,field)),'same unprojected diagnostic operator on actual field');scalar(density(field,odd_action(operator,field))==density(transformed,odd_action(operator_a,transformed)),'same-field finite scalar-bilinear invariance, no scalar-copy/exclusivity law')
 comp=x['composition'];V=unpack(comp['V']);Vi=inverse(V,32);VU=mul(V,U);eq(VU,unpack(comp['VU']),32,32,'ordered finite transition product')
 for mu in range(4):eq(add(unpack(comp['Y'][mu]),mul(V,mul(unpack(comp['X'][mu]),Vi))),unpack(comp['Z'][mu]),32,32,'right-logarithmic derivative cocycle')
 eq(mul(unpack(comp['inverse']),VU),eye(32),32,32,'actual inverse transition')
 # Input semantics: preserve every row/assertion by immutable exact references.
 cache={}
 def ref(r):
  key=(r['commit'],r['path'])
  if key not in cache:
   data=subprocess.check_output(['git','-c','maintenance.auto=false','-c','gc.auto=0','show',r['commit']+':'+r['path']],cwd=w);sem(hashlib.sha256(data).hexdigest()==r['sha256'],'immutable referenced file '+r['path']);cache[key]=json.loads(data) if r['path'].endswith('.json') else data.decode()
  return cache[key]
 def pointer(j,p):
  for t in p.split('/')[1:]:j=j[int(t)] if isinstance(j,list) else j[t.replace('~1','/').replace('~0','~')]
  return j
 p=json.loads((w/'docs/audit/session117/SESSION117_INPUT_PROVENANCE.json').read_text());sem(len(p['historical_rows'])==117,'117 historical provenance rows')
 pr=p['historical_parent_resolution'];resolved_parents=pointer(ref(pr['source']),pr['json_pointer']);uids=set()
 for row in p['historical_rows']:
  old=pointer(ref(row['source']),row['json_pointer']);sem(hashlib.sha256(json.dumps(old,sort_keys=True,separators=(',',':')).encode()).hexdigest()==row['row_sha256'],'historical row unchanged '+row['row_uid']);sem(row['row_uid'] not in uids,'unique row_uid, not input_id');sem(row['class_unchanged']==old.get('initial_class',old.get('primary_class',old.get('class'))),'historical class not promoted '+row['row_uid']);expected_parents=resolved_parents[row['row_uid']] if row['row_uid'] in resolved_parents else old.get('parent_uids',old.get('parents',[]));sem(row['parent_uids']==expected_parents,'exact resolved historical parents '+row['row_uid']);uids.add(row['row_uid'])
 for row in p['additions']:
  sem(row['class']=='Derived object','new results not Native');sem(all(k in uids for k in row['parent_uids']),'resolved actual parent_uids');uids.add(row['row_uid'])
 ledger=json.loads((w/'docs/audit/session117/SESSION117_TASK_LEDGER.json').read_text());sem([a['id'] for a in ledger['assertions']]==['T'+str(i) for i in range(10008,10164)],'all156 initial obligations no omissions');prompt=(workspace/'co-scientist-outputs/CCDR Standard Model derivation audit/SESSION117_FINAL_PUSH_PROMPT_SOL61.md').read_text();original_text={tid:title+body for tid,title,body in re.findall(r'^\s*\*\*(T\d+)\s+—\s+(.*?)\*\*(.*)$',prompt,re.M)}
 for row in ledger['assertions']:sem(row['original_obligation']==original_text[row['id']],'exact original S117 hypothesis '+row['id'])
 sem(ledger['nextunused']=='T10164','actual nextunused');sem(ledger['family_decision']=='UNRESOLVED_FAMILY_SELECTION' and not ledger['full_S_proved'],'scientific residual not fake independence/SM closure')
 for session,n in [('S116',190),('S115',137),('S114',168),('S113',180)]:
  rows=ledger['original_assertions'][session];sem(len(rows)==n,'original assertion count '+session)
  for r in rows:
   old=pointer(ref(r['source']),r['json_pointer']);sem(hashlib.sha256(json.dumps(old,sort_keys=True,separators=(',',':')).encode()).hexdigest()==r['assertion_sha256'],'exact historical assertion '+session+' '+r['id']);sem(not r['entire_original_promoted'],'no finite-to-original closure')
 coverage=json.loads((w/'docs/audit/session117/SESSION117_COVERAGE.json').read_text())
 expected_counts={'P0_P9':10,'nine_goals':9,'all47_saved_suggestions':47,'all43_source_recovered_original_blind_spots':43,'all36_execution_blind_topics':36,'six_inherited_risks':6,'new_S115_audit_issues':11,'new_S116_audit_issues':15}
 for group,rows in coverage['preserved_topics'].items():
  sem(len(rows)==expected_counts[group],'exact saved-topic count '+group)
  for r in rows:
   old=pointer(ref(r['source']),r['json_pointer']);sem(hashlib.sha256(json.dumps(old,sort_keys=True,separators=(',',':')).encode()).hexdigest()==r['topic_sha256'],'exact immutable topic '+group);sem(not r['full_original_closure'],'topic preserved without blanket closure '+group)
 author=json.loads((w/'docs/audit/session117/AUTHOR_DECISIONS_S117_EXECUTION.json').read_text());ref(author['complete_effective_author_record']);sem(not author['AD238_used'] and not author['new_author_answers'] and not author['new_adoptions'] and not author['source_physical_axioms_added'],'no invented author adoption or Native selector')
 for risk in ['provenance/input promotion','signature/measure/domain switching','fake family-three','diagnostic-domain exclusivity','fullP7 scope relabelling','original AD150 repair/dependency shortcuts']:sem(risk in coverage['six_semantic_safeguards'],'focused safeguard '+risk)
 return {'status':'PASS','counts':dict(C),'analytic_proof_ids':['AUTH117','SUP117','CHAR117','DEC117','KIN117','FIN117','STR117'],'analytic_scope':'Analytic proofs reviewed separately; finite controls do not prove source physical laws or enumerate all parameters.','independent_private_Java_claims':0,'old_driver_run_calls':0,'full_SM_proved':False}

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();start=time.time()
 try:r=run(a)
 except Exception as e:r={'status':'FAIL','error':str(e),'traceback':traceback.format_exc(),'counts':dict(C)}
 r['elapsed_seconds']=time.time()-start;pathlib.Path(a.receipt).write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2));sys.exit(0 if r['status']=='PASS' else 1)
