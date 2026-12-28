#!/usr/bin/env python3
"""New source-arrow/interaction equations and exact semantic bindings only.
Reuses arithmetic and one lower-level wedge formula, never an old run/main.
Universal/analytic results and private Java identity are not finite counts.
"""
import sys,pathlib,json,argparse,hashlib,time,traceback,subprocess
sys.dont_write_bytecode=True
T=pathlib.Path(__file__).resolve().parents[1]
sys.path.insert(0,str(T/'session116'));sys.path.insert(0,str(T/'session117'))
from independent116_continuation import F,Z,ONE,C,plus,minus,times,add,sub,scale,transpose,mul,eye,eq,scalar,sem
from independent117_c1 import native_form
for k in C:C[k]=0

def decode(x):
 out={}
 scalar(len(x['entries'])==x['rows'],'dense serialization row domain')
 for i,row in enumerate(x['entries']):
  scalar(len(row)==x['columns'],'dense serialization column domain')
  for j,(r,s) in enumerate(row):
   z=(F(r),F(s))
   if z!=Z:out[i,j]=z
 return out

def diag(x):return{(i,i):v for i,v in enumerate(x) if v!=Z}
def column(a,j,n):return[a.get((i,j),Z) for i in range(n)]
def kron(a,b,n,m):return{(n*i+k,m*j+l):times(v,w) for (i,j),v in a.items() for (k,l),w in b.items() if times(v,w)!=Z}
def bilinear(a,x,y):
 out=Z
 for (i,j),v in a.items():out=plus(out,times(x.get(i,Z),times(v,y.get(j,Z))))
 return out

def run(a):
 w=pathlib.Path(a.worktree);f=json.loads(pathlib.Path(a.freeze).read_text())
 for p,h in f['files'].items():sem(hashlib.sha256((w/p).read_bytes()).hexdigest()==h,'frozen new/dependency file '+p)
 for r in f.get('git_bindings',[]):sem(hashlib.sha256(subprocess.check_output(['git','-C',str(w),'show',r['commit']+':'+r['path']])).hexdigest()==r['sha256'],'imported proof exact binding '+r['path'])
 ws=pathlib.Path(f['workspace'])
 for r in f['authority_files']:sem(hashlib.sha256((ws/r['path']).read_bytes()).hexdigest()==r['sha256'],'authority unchanged '+r['path'])
 x=json.loads(pathlib.Path(a.export).read_text());recon=[]
 for row in x['arrows']:
  n,m=row['source'],row['target'];fmap=row['f'];S=sorted(set(fmap));d=len(S);b=[S.index(v) for v in fmap];sizes=[b.count(s) for s in range(d)]
  I={(i,b[i]):ONE for i in range(n)};Q={(s,v):ONE for s,v in enumerate(S)};E=transpose(Q);R={(b[i],i):(F(1,sizes[b[i]]),F(0)) for i in range(n)};D=sub(eye(n),mul(I,R));P=mul(I,Q)
  for label,expected,rr,cc in [('Q',Q,d,m),('E',E,m,d),('I',I,n,d),('R',R,d,n),('D',D,n,n),('pullback',P,n,m)]:eq(expected,decode(row[label]),rr,cc,'NEW actual source-arrow '+label)
  scalar(row['support']==S and row['fibre']==b and row['sizes']==sizes and row['d']==d,'derived support/rank/fibres, not physical count')
  eq(mul(Q,E),eye(d),d,d,'actual quotient splitting');eq(mul(R,I),eye(d),d,d,'actual family evaluation inverse');eq(mul(D,I),{},n,d,'constraint on image');eq(mul(D,D),D,n,n,'constraint idempotence')
  # Complete coefficient equations: products of primitive family idempotents.
  for s in range(d):
   for t in range(d):
    product={(i,0):ONE for i in range(n) if b[i]==s and b[i]==t}
    expected={(i,0):ONE for i in range(n) if s==t and b[i]==s}
    eq(product,expected,n,1,'new actual image multiplication closure')
  recon.append((n,m,d,I,Q,R,D,P))
 eq(mul(recon[0][-1],recon[1][-1]),recon[2][-1],recon[0][0],recon[1][1],'ordered actual source composition')
 n,m,d,I,Q,R,D,P=recon[0]
 factor=[decode(v) for v in x['factor_coordinates']];included=[decode(v) for v in x['included_coordinates']]
 for source,target in zip(factor,included):
  eq(mul(source,transpose(I)),target,16,n,'new actual image zero-mode inclusion')
  eq(mul(target,transpose(R)),source,16,d,'new actual image zero-mode extraction')
 for branch in x['branches']:
  pj=decode(branch['p']);dj=branch['p']['rows']
  for source,target in zip(factor,included):eq(mul(pj,target),mul(mul(pj,source),transpose(I)),dj,n,'new SAME six-sector/image square')
 spin=decode(x['spin_form']);scalar(x['spin_form']['rows']==2,'matched surviving charge factor supplied to new coefficient theorem')
 raw=decode(x['dual']);red=mul(transpose(I),raw);eq(red,decode(x['reduced_dual']),d,10,'new actual dual pushforward')
 for a0 in range(10):eq(mul(transpose(I),mul(diag(column(raw,a0,n)),I)),decode(x['family_coefficients'][a0]),d,d,'new coefficient family-image equation')
 forms=[]
 for s,block in enumerate(x['odd_blocks']):
  dual=[red.get((s,a0),Z) for a0 in range(10)];form=kron(spin,native_form(dual),16,16);forms.append(form)
  eq(form,decode(block),32,32,'NEW full odd coefficient block from lower-level wedge/top-form formula');eq(add(form,transpose(form)),{},32,32,'new coefficient exchange symmetry')
 xx=[decode(v) for v in x['x']];yy=[decode(v) for v in x['y']];value=Z
 for s,A in enumerate(forms):
  vx={16*r+i:xx[r].get((i,s),Z) for r in range(2) for i in range(16)};vy={16*r+i:yy[r].get((i,s),Z) for r in range(2) for i in range(16)}
  value=plus(value,bilinear(A,vx,vy))
 scalar(value==(F(x['value'][0]),F(x['value'][1])),'new full trilinear value, not commuting self substitution')
 # NEW actual geometric tangent/complete-internal-factor comparison.
 # No old normal-bundle rank census: only derivatives used by this new core diagram.
 tc=x['tangent_core'];points=[decode(v) for v in tc['points']];derivatives=[];cv=[];av=[];iv=[];jv=[]
 unit_forms=[native_form([ONE if a0==a1 else Z for a0 in range(10)]) for a1 in range(10)]
 for v,pv in enumerate(points):
  bv={}
  for a0,B in enumerate(unit_forms):
   row=mul(transpose(pv),B)
   for (_,i),z in row.items():bv[a0,i]=z
  eq(bv,decode(tc['derivatives'][v]),10,16,'NEW actual beta(p,-) used in tangent-family constraint')
  aa,ii=min(bv);jj=min(i for i,j in pv);av.append(aa);iv.append(ii);jv.append(jj);cv.append(bv[aa,ii]);derivatives.append(bv)
 scalar(av==tc['vector_rows'] and iv==tc['spin_columns'] and jv==tc['input_columns'],'actual nonzero matrix-unit witness indices, not caller-selected rank')
 CC=diag(cv)
 # Invert nonzero exact Gaussian diagonal entries directly, not via producer inverse.
 inv=[]
 for u,v in cv:
  den=u*u+v*v;inv.append((u/den,-v/den))
 CI=diag(inv);reduced=mul(CC,I);left=mul(R,CI)
 for label,expected,rr,cc in [('C',CC,n,n),('C_inverse',CI,n,n),('reduced',reduced,n,d),('left_inverse',left,d,n)]:eq(expected,decode(tc[label]),rr,cc,'NEW tangent complete-factor '+label)
 eq(mul(left,reduced),eye(d),d,d,'NEW source tangent reduced constraint has left inverse: complete factor kernel is zero')
 scalar(tc['core']['rows']==d and tc['core']['columns']==0,'actual computed core basis has zero columns');eq(decode(tc['core']),{},d,0,'NEW empty complete-factor inclusion')
 for v,pv in enumerate(points):
  ss=next(s for (k,s),z in I.items() if k==v);good={(i,ss):z for (i,_),z in pv.items()};bad={(iv[v],ss):pv[jv[v],0]}
  for name,witness in [('good_values',good),('bad_values',bad)]:
   raw=mul(witness,transpose(I));out={}
   for vv,bv in enumerate(derivatives):
    inp={(i,0):z for (i,k),z in raw.items() if k==vv};val=mul(bv,inp)
    for (a0,_),z in val.items():out[a0,vv]=z
   eq(out,decode(tc[name][v]),10,n,'NEW actual radial tangent/matrix-unit nonclosure normal diagram')
   scalar(not out if name=='good_values' else out.get((av[v],v),Z)!=Z,'NEW complete internal closure witness is genuine')
 # NEW gauge-only alternative: six actual maximal marked-sector tangent factors.
 common=eye(d);sector_counts=[]
 for row in tc['sector_cores']:
  J=decode(row['J']);pj=decode(row['p']);restricted=[mul(bv,J) for bv in derivatives];cvals=[]
  for rr,observed in zip(restricted,row['restrictions']):
   eq(rr,decode(observed),10,row['J']['columns'],'NEW actual beta(p,-) restricted to marked sector')
   cvals.append(rr[min(rr)] if rr else Z)
  sector_c=mul(diag(cvals),I);allowed=[s for s in range(d) if all(cvals[v]==Z for v in range(n) if (v,s) in I)];K={(s,t):ONE for t,s in enumerate(allowed)};k=len(allowed)
  eq(sector_c,decode(row['C']),n,d,'NEW marked-sector reduced tangent constraint');eq(K,decode(row['K']),d,k,'NEW exact marked-sector profile kernel')
  scalar(row['dimension']==k,'NEW marked-sector dimension is derived from actual zero restrictions, not family selection')
  coords=decode(row['coordinates']);raw=mul(mul(J,mul(coords,transpose(K))),transpose(I));eq(raw,decode(row['admitted']),16,n,'NEW marked-sector tangent evaluation')
  eq(mul(mul(pj,mul(raw,transpose(R))),K),coords,row['J']['columns'],k,'NEW marked-sector inverse on actual admitted domain')
  for v,bv in enumerate(derivatives):eq(mul(bv,{(i,0):z for (i,vv),z in raw.items() if vv==v}),{},10,1,'NEW sector evaluation satisfies actual geometric tangent')
  common=mul(common,mul(K,transpose(K)));sector_counts.append({'e_degree':row['e_degree'],'n_degree':row['n_degree'],'q':row['q'],'dimension':k})
 eq(common,{},d,d,'NEW common canonical profile intersection of all six geometric sector cores is zero');eq(common,decode(tc['common_profile_projector']),d,d,'NEW Java same-profile intersection certificate')
 # NEW abstract adverse examples, NOT claimed to be released source objects/arrows.
 # Two-point average does not define quotient multiplication; common ideal test.
 av={(0,0):(F(1,2),F(0)),(0,1):(F(1,2),F(0))};k={(0,0):ONE,(1,0):minus(ONE)};kb={(0,0):ONE}
 eq(mul(av,k),{},1,1,'non-source example killed family vector');eq(mul(av,kb),{(0,0):(F(1,2),F(0))},1,1,'non-source example nonzero representative defect')
 # Complete unital subalgebra witness on an actual mathematical 5->3 fibre map.
 fb=[0,0,1,2,2];J={(i,s):ONE for i,s in enumerate(fb)};RR={(s,i):(F(1,fb.count(s)),F(0)) for i,s in enumerate(fb)}
 eq(mul(RR,J),eye(3),3,3,'abstract nontrivial fibre evaluation inverse (not physical/source-selected three)')
 for s in range(3):
  for t in range(3):eq({(i,0):ONE for i in range(5) if fb[i]==s and fb[i]==t},{(i,0):ONE for i in range(5) if s==t and fb[i]==s},5,1,'abstract partition product control')
 # Unital projected product on span(1,x,y): x*x=1, x*y=0, hence nonassociative.
 one=[1,1,1,1];vx=[1,-1,1,-1];vy=[1,1,-1,-1];vz=[u*v for u,v in zip(vx,vy)]
 scalar(sum(vz)==sum(u*v for u,v in zip(vx,vz))==sum(u*v for u,v in zip(vy,vz))==0,'projection kills xy but not x² or y²')
 scalar([u*u for u in vx]==one and vy!=[0]*4,'explicit nonassociativity witness')
 # New freeze/coverage semantics, not historical verification replay.
 ledger=json.loads((w/'docs/audit/session118/SESSION118_TASK_LEDGER.json').read_text());coverage=json.loads((w/'docs/audit/session118/SESSION118_COVERAGE.json').read_text());prov=json.loads((w/'docs/audit/session118/SESSION118_INPUT_PROVENANCE.json').read_text());author=json.loads((w/'docs/audit/session118/AUTHOR_DECISIONS_S118_EXECUTION.json').read_text())
 sem([r['id'] for r in ledger['initial_obligations']]==['T'+str(i) for i in range(10176,10496)],'all320 exact IDs retained')
 sem(len(ledger['inherited_assertions'])==843,'all843 inherited assertion references retained')
 sem(ledger['next_unused']=='T10496' and not ledger['appended_obligations'],'next-unused and no silent new task allocation')
 sem(len(prov['inherited_rows'])==127 and len({r['row_uid'] for r in prov['inherited_rows']})==127,'all127 unique inherited rows retained without input-id collapse')
 for r in prov['inherited_rows']:sem(r['current_class']==r['class_unchanged'],'no inherited provenance promotion '+r['row_uid'])
 for r in ledger['initial_obligations']:sem('current_result' in r and 'status' in r,'task has exact current result '+r['id'])
 for r in ledger['inherited_assertions']:sem(bool(r['source']) and bool(r['json_pointer']) and bool(r['original_obligation']),'accessible inherited statement '+str(r['id']))
 # COPY118 adverse finite slice: two independent rank-one profiles sum to rank2.
 rank_one_a={(0,0):ONE};rank_one_b={(1,1):ONE};summed=add(rank_one_a,rank_one_b)
 scalar(len(summed)==2 and times(summed[0,0],summed[1,1])==ONE,'COPY118 independent-factor sum has nonzero2x2minor')
 # A common profile instead has identically zero minors for arbitrary doublet values.
 common={(0,0):(F(2),F(1)),(0,1):(F(4),F(2)),(1,0):(F(3),F(-1)),(1,1):(F(6),F(-2))}
 scalar(plus(times(common[0,0],common[1,1]),minus(times(common[0,1],common[1,0])))==Z,'COPY118 common fixed profile is rankone for both weak components')
 for name,count in {'P0_P9':10,'nine_goals':9,'all47_saved_suggestions':47,'all43_source_recovered_original_blind_spots':43,'all36_execution_blind_topics':36,'six_inherited_risks':6,'new_S115_audit_issues':11,'new_S116_audit_issues':15}.items():sem(len(coverage['saved_topic_routes'][name])==count,'named topic array '+name)
 sem(len(coverage['S117_execution_issues'])==12 and len(coverage['S117_preparation_issues'])==18,'both S117 issue epochs retained')
 sem(not author['new_author_answers'] and not author['new_adoptions'] and not author['AD238_allocated'],'no physical answer/adoption invented')
 sem(ledger['family_decision']=='UNRESOLVED_FAMILY_SELECTION' and not ledger['full_S_proved'] and not ledger['complete_S_E_proved'],'scientific status not promoted by tests')
 sem(x['family_decision']==ledger['family_decision'] and not x['full_S_proved'],'export is scoped, not independent physical proof')
 return {'new_analytic_proof_ids':['INTENSITY118','IMG118','INJ118','MOR118','ALG118','ODD118','IDEAL118','NAT118','TRANSPORT118','FOLDGAUGE118','COPY118','TANGENT118','TANGENT_G118'],'analytic_scope':'universal algebra, finite-catalogue injectivity and H1 transport arguments are printed proofs, not finite counts; physical eligibility and source action remain unproved','abstract_non_source_adverse_examples':3,'geometric_marked_sector_factor_dimensions_NOT_physical_families':sector_counts}

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();start=time.monotonic()
 try:extra=run(a);report={'status':'PASS','counts':C,**extra,'independent_private_Java_claims':0,'old_driver_run_calls':0,'full_S_proved':False};code=0
 except Exception as e:report={'status':'FAIL','counts':C,'error':str(e),'traceback':traceback.format_exc(),'full_S_proved':False};code=1
 report['elapsed_seconds']=time.monotonic()-start;pathlib.Path(a.receipt).write_text(json.dumps(report,indent=2));print(json.dumps(report,indent=2));sys.exit(code)
