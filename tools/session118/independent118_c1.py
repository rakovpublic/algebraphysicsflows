#!/usr/bin/env python3
"""New cyclic-source and quadratic-moment maps only. Arithmetic imports only;
never invokes predecessor run/main/checker/test cohorts. Labels reconstructed
from defining exterior exponentials, not exported Java success/rank flags.
"""
import sys,pathlib,json,argparse,hashlib,time,datetime,traceback
sys.path.insert(0,str(pathlib.Path(__file__).resolve().parents[1]/'session116'))
from independent116_continuation import F,Z,ONE,C,plus,minus,times,add,sub,scale,adj,transpose,mul,eye,unpack,eq,scalar,sem,eliminate,inverse
sys.path.insert(0,str(pathlib.Path(__file__).resolve().parents[1]/'session117'))
from independent117_c1 import native_form
for key in C:C[key]=0
EV=[m for m in range(32) if m.bit_count()%2==0];OD=[m for m in range(32) if m.bit_count()%2]
def sparse(rows):return {(i,j):v for i,row in enumerate(rows) for j,v in enumerate(row) if v!=Z}
def kernel(a,n,m):
 rows,piv=eliminate(a,n,m);free=[j for j in range(m) if j not in piv];out={}
 for k,j in enumerate(free):
  out[j,k]=ONE
  for i,p in enumerate(piv):
   if rows[i][j]!=Z:out[p,k]=minus(rows[i][j])
 return out

def wedge(a,b):
 out={}
 for m,v in a.items():
  for n,w in b.items():
   if m&n:continue
   sign=sum((n&((1<<i)-1)).bit_count() for i in range(5) if m>>i&1)%2;z=times(v,w);z=minus(z) if sign else z;k=m|n;out[k]=plus(out.get(k,Z),z)
 return {k:v for k,v in out.items() if v!=Z}
def gamma(v,j):return {m^(1<<j):(minus(z) if (m&((1<<j)-1)).bit_count()%2 else z) for m,z in v.items()}
def point(terms,beta=False):
 w={((1<<i)|(1<<j)):(F(c),F(0)) for i,j,c in terms};p={0:ONE};p.update(w)
 for m,z in wedge(w,w).items():p[m]=plus(p.get(m,Z),times((F(1,2),F(0)),z))
 return gamma(gamma(p,1),0) if beta else p

def labels(ci):
 e12=(0,1,1);e13=(0,2,1);e34=(2,3,1);e35=(2,4,1)
 if ci in (0,6,12):
  vals=list(range(4)) if ci==0 else ([F(i,2) for i in range(7)] if ci==6 else list(range(3)));ps=[point([(0,1,t)]) for t in vals]
 elif ci==1:ps=[point(t) for t in [[],[e12],[e13],[e12,e13]]]
 elif ci==2:ps=[point(t) for t in [[],[e12],[e34],[(0,1,2)]]]
 elif ci==8:ps=[point(t) for t in [[],[e12],[e12,e34],[e34]]]+[point(t,True) for t in [[],[e34],[e35]]]
 else:raise AssertionError('unfrozen catalogue address')
 return {(EV.index(m),j):v for j,p in enumerate(ps) for m,v in p.items() if v!=Z},len(ps)

def run(a):
 w=pathlib.Path(a.worktree);freeze=json.loads(pathlib.Path(a.freeze).read_text());ws=pathlib.Path(freeze['workspace'])
 for p,h in freeze['files'].items():sem(hashlib.sha256((w/p).read_bytes()).hexdigest()==h,'as-used '+p)
 for x in freeze['authority_files']:sem(hashlib.sha256((ws/x['path']).read_bytes()).hexdigest()==x['sha256'],'authority '+x['path'])
 records=json.loads((w/'docs/audit/session118/continuation1/SESSION118_C1_RECORDS.json').read_text())
 for r in records['preserved_records']:sem(hashlib.sha256((w/r['path']).read_bytes()).hexdigest()==r['sha256'],'preserved exact record '+r['path'])
 old=json.loads((w/'docs/audit/session118/SESSION118_TASK_LEDGER.json').read_text());sem(len(old['initial_obligations'])==320 and len(old['inherited_assertions'])==843,'320 initial plus843 inherited retained without altered statuses');sem(old['next_unused']=='T10496','actual first unallocated task');sem([r['id'] for r in records['appended_tasks']]==['T'+str(i) for i in range(10496,10505)],'nine genuine tasks, no inherited reallocation')
 prov=json.loads((w/'docs/audit/session118/SESSION118_INPUT_PROVENANCE.json').read_text());uids={r['row_uid'] for r in prov['inherited_rows']+prov['additions']};sem(len(prov['inherited_rows'])==127 and len(prov['additions'])==6 and len(uids)==133,'127 inherited plus6 original S118 provenance rows unchanged')
 for r in records['provenance_additions']:
  sem(r['row_uid'] not in uids,'fresh real provenance row');sem(all(p in uids for p in r['parent_uids']),'resolved real provenance parents');sem(not r['selects_physical_data'],'no physical selection from numerical rank');uids.add(r['row_uid'])
 x=json.loads(pathlib.Path(a.export).read_text())
 def shapes(v):
  if isinstance(v,dict):
   if all(k in v for k in ['rows','columns','entries']):
    nr,nc=v['rows'],v['columns'];sem(0<=nr<=64 and 0<=nc<=64,'bounded explicit matrix domain');seen=set()
    for cell in v['entries']:
     sem(len(cell)==4 and 0<=cell[0]<nr and 0<=cell[1]<nc,'exact serialized matrix entry domain');sem(tuple(cell[:2]) not in seen,'no duplicate sparse coordinate');seen.add(tuple(cell[:2]))
   else:
    for y in v.values():shapes(y)
  elif isinstance(v,list):
   for y in v:shapes(y)
 shapes(x)
 scalar(len(x['cases'])==6,'six new equation fixtures, not old census');bs=[native_form([ONE if j==i else Z for j in range(10)]) for i in range(10)];reconstructed=[];results=[]
 for case,ci in zip(x['cases'],[0,6,1,8,12,2]):
  P,n=labels(ci);erows,piv=eliminate(P,16,n);r=len(piv);I=transpose(sparse(erows[:r]));R={(j,v):ONE for j,v in enumerate(piv)};D=sub(eye(n),mul(I,R));N=kernel(P,16,n);S=mul(P,transpose(R));L=mul(inverse(mul(adj(S),S),r),adj(S));pairs=[(i,j) for i in range(r) for j in range(i,r)];q=len(pairs);M={(k,v):t for k,(i,j) in enumerate(pairs) for v in range(n) if (t:=times(I.get((v,i),Z),I.get((v,j),Z)))!=Z};mr,mp=eliminate(M,q,n);h=len(mp);MK=kernel(M,q,n);MI={(i,j):M[i,v] for j,v in enumerate(mp) for i in range(q) if (i,v) in M};Q={}
  for k,beta in enumerate(bs):
   H=mul(transpose(S),mul(beta,S))
   for t,(i,j) in enumerate(pairs):
    z=times(H.get((i,j),Z),(F(1 if i==j else 2),F(0)))
    if z!=Z:Q[k,t]=z
  scalar(case['catalogue']==ci and case['n']==n and case['r']==r and case['h']==h,'ranks from actual source exterior formulas');scalar(case['pivots']==piv,'source-determined pivot addresses')
  for name,A,nr,nc in [('P',P,16,n),('I',I,n,r),('R',R,r,n),('D',D,n,n),('N',N,n,n-r),('C',S,16,r),('L',L,r,16),('M',M,q,n),('moment_kernel',MK,n,n-h),('moment_image',MI,q,h),('Q',Q,10,q)]:eq(A,unpack(case[name]),nr,nc,'new generated '+name)
  eq(mul(Q,M),{},10,n,'purity-imposed moment relations');eq(mul(transpose(N),I),{},n-r,r,'label-relation annihilator');eq(mul(R,I),eye(r),r,r,'actual family retraction');eq(mul(L,S),eye(r),r,r,'source algebra lift section');eq(mul(D,I),{},n,r,'actual generated inclusion constraint')
  coords=unpack(case['coordinates']);ev=mul(coords,transpose(I));eq(ev,unpack(case['evaluation']),16,n,'actual source-field evaluation');eq(mul(coords,L),unpack(case['operator_lift']),16,16,'operator representative in existing native envelope');eq(mul(mul(coords,L),P),ev,16,n,'source state generates every claimed field');eq(mul(ev,transpose(R)),coords,16,r,'complete inverse, not dimension agreement')
  one={(v,0):ONE for v in range(n)};eq(mul(D,one),unpack(case['unit_defect']),n,1,'actual unit defect');i,j=case['product_pair'];product={(v,0):z for v in range(n) if (z:=times(I.get((v,i),Z),I.get((v,j),Z)))!=Z};defect=mul(D,product);eq(defect,unpack(case['product_defect']),n,1,'actual product defect');scalar(bool(defect),'proper generated family space is not silently called algebra')
  raw=unpack(case['raw_coefficients']);Ycoords=mul(M,raw);eq(Ycoords,unpack(case['symmetric_coefficients']),q,10,'exact quadratic coefficient image');ys=[]
  for k in range(10):
   Y={}
   for t,(i,j) in enumerate(pairs):
    if (t,k) in Ycoords:Y[i,j]=Y[j,i]=Ycoords[t,k]
   eq(Y,unpack(case['Y'][k]),r,r,'full symmetric family coefficient, not forced diagonal');ys.append(Y)
  # Explicit constructive finite-function-algebra certificate, not an admission gate.
  for t in range(1,2+n*(n+1)*max(1,r-1)):
   ac={(i,0):(F(t**i),F(0)) for i in range(r)};val=mul(I,ac);vv=[val.get((v,0),Z) for v in range(n)]
   if Z not in vv and len(set(vv))==n:break
  else:raise AssertionError('separating nonzero linear function not found')
  V={}
  for v,z in enumerate(vv):
   u=ONE
   for k in range(n):u=times(u,z);V[v,k]=u
  scalar(len(eliminate(V,n,n)[1])==n,'powers of actual source profile generate all raw functions')
  reconstructed.append((P,n,r,I,R,D,M,pairs,ys));results.append({'catalogue':ci,'vertices':n,'derived_family_rank':r,'quadratic_image_rank':h,'restricted_purity_quadric_rank':len(eliminate(Q,10,q)[1]),'closure_certificate_profile_parameter':t})
 for f in x['arrows']:
  pf,nf,rf,If,Rf,Df,Mf,pairsf,yf=reconstructed[f['from']];pt,nt,rt,It,Rt,Dt,Mt,pairst,yt=reconstructed[f['to']];addr=f['vertices'];PB={(i,j):ONE for i,j in enumerate(addr)};T=mul(Rf,mul(PB,It));eq(mul(pt,transpose(PB)),pf,16,nf,'actual label-preserving source arrow');eq(T,unpack(f['T']),rf,rt,'family map from source pullback, no supplied B');eq(mul(If,T),mul(PB,It),nf,rt,'generated evaluation/source square');scalar(len(eliminate(T,rf,rt)[1])==rf,'generated family map surjective');eq(kernel(T,rf,rt),unpack(f['kernel']),rt,rt-rf,'actual family kernel including rank-dropping arrow');c=unpack(f['coordinates']);eq(mul(c,transpose(T)),unpack(f['pulled']),16,rf,'factor pullback');raw=unpack(f['raw']);push=mul(transpose(PB),raw);eq(push,unpack(f['pushed_raw']),nt,10,'dual of actual source arrow');ys=mul(Mf,raw);targetys=mul(Mt,push)
  for k in range(10):
   A={};B={}
   for j,(s,t) in enumerate(pairsf):
    if (j,k) in ys:A[s,t]=A[t,s]=ys[j,k]
   for j,(s,t) in enumerate(pairst):
    if (j,k) in targetys:B[s,t]=B[t,s]=targetys[j,k]
   eq(B,mul(transpose(T),mul(A,T)),rt,rt,'source coefficient/family congruence square');eq(B,unpack(f['pushed_Y'][k]),rt,rt,'actual pushed interaction coefficients')
 # Canonical NPU-spinor lemma: three common contraction annihilators leave {1,e12}.
 contractions={}
 for a,j in enumerate([2,3,4]):
  for k,m in enumerate(EV):
   if m>>j&1:contractions[16*a+OD.index(m^(1<<j)),k]=(F(-1 if (m&((1<<j)-1)).bit_count()%2 else 1),F(0))
 scalar(len(eliminate(contractions,48,16)[1])==14,'common isotropic3 spinor annihilator has dimension2')
 for index in [0,1,4]:eq(mul(contractions,reconstructed[index][0]),{},48,reconstructed[index][1],'actual pencil labels killed by common N3')
 plane=reconstructed[2];P,n,r,I,R,D,M,pairs,ys=plane;c=[unpack(v) for v in x['fold_coordinates']];ev=[mul(a,transpose(I)) for a in c]
 for a,b in zip(ev,x['fold_evaluation']):eq(a,unpack(b),16,n,'full same-source normal-zero evaluation of generated family')
 sum0={}
 for br in x['branches']:
  J,p=unpack(br['J']),unpack(br['p']);d=br['J']['columns'];part=mul(p,ev[0]);eq(part,unpack(br['part0']),d,n,'actual sector extraction after generated evaluation');sum0=add(sum0,mul(J,part))
  SP=mul(p,P);rows,piv=eliminate(SP,d,n);sr=len(piv);SI=transpose(sparse(rows[:sr]));SR={(i,v):ONE for i,v in enumerate(piv)};SD=sub(eye(n),mul(SI,SR));scalar(br['seed_rank']==sr and sr<=d,'marked cyclic multiplicity derived, not inherited full-Spin rank')
  for name,A,nr,nc in [('seed_P',SP,d,n),('seed_I',SI,n,sr),('seed_R',SR,sr,n),('seed_D',SD,n,n)]:eq(A,unpack(br[name]),nr,nc,'minimal marked-seed '+name);scalar(br[name]['rows']==nr and br[name]['columns']==nc,'explicit zero-domain matrix shape')
  sc=unpack(br['seed_coordinates']);sev=mul(J,mul(sc,transpose(SI)));eq(sev,unpack(br['seed_evaluation']),16,n,'actual minimal marked-sector evaluation including empty sectors')
 eq(sum0,ev[0],16,n,'all six retained, common source-generated factor');scalar(len(x['branches'])==6,'six-sector complete including neutral')
 spin={(0,1):ONE,(1,0):minus(ONE)};eq(spin,unpack(x['spin']),2,2,'released left-charge form on this periodic fold');dual=[Y.get((1,2),Z) for Y in ys];beta=native_form(dual);odd={(16*s+i,16*t+j):times(u,v) for (s,t),u in spin.items() for (i,j),v in beta.items()};eq(odd,unpack(x['odd_block12']),32,32,'native wedge formula composed with genuine offdiagonal family coefficient');eq(odd,scale(transpose(odd),(F(-1),F(0))),32,32,'odd exterior2, not ordinary scalar substitution');scalar(bool(odd),'new offdiagonal block is nonzero');sem(not x['full_S_proved'] and records['new_physical_axioms']==[],'no full-S or physical adoption from these algebraic maps')
 return {'new_cases':results,'matrix_bounds':{'largest_compared_square_order':32,'canonical_NPU_equation_shape':[48,16]},'scope':'new cyclic-source, actual arrow, quadratic coefficient and fold/sector composition maps only; no old acceptance cohort','new_physical_implications':0,'minimal_marked_seed_ranks':[b['seed_rank'] for b in x['branches']]}
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();t=time.monotonic();receipt={'start_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'freeze_sha256':hashlib.sha256(pathlib.Path(a.freeze).read_bytes()).hexdigest()};code=0
 try:receipt.update(run(a));receipt['status']='PASS'
 except BaseException:receipt['status']='FAIL';receipt['exception']=traceback.format_exc();code=1
 receipt['counts']=dict(C);receipt['elapsed_seconds']=time.monotonic()-t;receipt['end_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat()
 if pathlib.Path(a.export).exists():receipt['export_sha256']=hashlib.sha256(pathlib.Path(a.export).read_bytes()).hexdigest()
 pathlib.Path(a.receipt).parent.mkdir(parents=True,exist_ok=True);pathlib.Path(a.receipt).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps(receipt,indent=2));sys.exit(code)
