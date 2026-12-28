#!/usr/bin/env python3
"""New canonical-fold equations and preserved authority bindings only.
Imports arithmetic definitions, never a predecessor run/main/checker cohort.
"""
import pathlib,sys,json,argparse,hashlib,time,traceback
sys.path.insert(0,str(pathlib.Path(__file__).resolve().parents[1]/'session116'))
from independent116_continuation import F,Z,ONE,II,C,plus,minus,times,add,sub,scale,adj,transpose,mul,eye,unpack,eq,scalar,sem,eliminate,inverse
for k in C:C[k]=0

def diag(values):return {(i,i):(F(v),F(0)) for i,v in enumerate(values) if v}
def factor(a,coeff):
 out=[]
 for i in range(8):
  r={}
  for j in range(8):
   if (i,j) in a:r=add(r,scale(coeff[j],a[i,j]))
  out.append(r)
 return out
def tensors_equal(a,b,n,label):
 scalar(len(a)==len(b),label+' factored rows')
 for x,y in zip(a,b):eq(x,y,16,n,label)
def decoded(c):return [unpack(a) for a in c]
def pullback(c,R):return [mul(a,transpose(R)) for a in c]
def native_form(dual):
 # One required linear combination, from wedge/contraction and top exterior coefficient.
 ev=[m for m in range(32) if m.bit_count()%2==0];out={}
 for a,z in enumerate(dual):
  j=a%5
  for col,m in enumerate(ev):
   if (a<5 and not(m>>j&1)) or (a>=5 and (m>>j&1)):continue
   odd=m^(1<<j);u=31^odd;row=ev.index(u);d=u.bit_count();cross=sum((odd&((1<<b)-1)).bit_count() for b in range(5) if u>>b&1);exponent=(m&((1<<j)-1)).bit_count()+d*(d-1)//2+cross
   value=times(z,(F(-1 if exponent%2 else 1),F(0)));out[row,col]=plus(out.get((row,col),Z),value)
 return {k:v for k,v in out.items() if v!=Z}
def run(a):
 w=pathlib.Path(a.worktree);f=json.loads(pathlib.Path(a.freeze).read_text());ws=pathlib.Path(f['workspace'])
 for p,h in f['files'].items():sem(hashlib.sha256((w/p).read_bytes()).hexdigest()==h,'frozen '+p)
 for r in f['authority_files']:sem(hashlib.sha256((ws/r['path']).read_bytes()).hexdigest()==r['sha256'],'source authority '+r['path'])
 x=json.loads(pathlib.Path(a.export).read_text());g0={(0,2):ONE,(1,3):ONE,(2,0):ONE,(3,1):ONE};pauli=[{(0,1):ONE,(1,0):ONE},{(0,1):minus(II),(1,0):II},{(0,0):ONE,(1,1):minus(ONE)}];gamma=[g0]
 for s in pauli:
  q={}
  for (i,j),v in s.items():q[i,2+j]=v;q[2+i,j]=minus(v)
  gamma.append(q)
 G=diag([-1,-1,1,1]);charge=mul(scale(gamma[2],II),g0)
 for p,q in zip(gamma,x['gamma']):eq(p,unpack(q),4,4,'inherited Lorentz dictionary used as input to new fold')
 eq(G,unpack(x['gamma5']),4,4,'Lorentzian not Euclidean chirality sign');eq(charge,unpack(x['charge']),4,4,'charge bilinear dictionary')
 for row in x['blocks']:
  e=row['orientation'];periodic=row['spin']=='PERIODIC';nu=(F(row['k'])+(F(0) if periodic else F(1,2)))/F(row['radius']);scalar(F(row['frequency'])==nu,'actual rational Fourier frequency')
  P=diag([-e,-e,e,e,e,e,-e,-e]);D={};N={}
  for i in range(4):
   chi=-1 if i<2 else 1
   if nu:D[i,4+i]=(nu,F(0));D[4+i,i]=(-nu,F(0));N[i,4+i]=(-nu*chi,F(0));N[4+i,i]=(nu*chi,F(0))
  eq(P,unpack(row['P']),8,8,'integrated source reflection parity');eq(D,unpack(row['derivative']),8,8,'cosine sine derivative');eq(N,unpack(row['N']),8,8,'normal expression -gamma5 derivative')
  eq(mul(P,P),eye(8),8,8,'reflection involution');eq(add(mul(N,P),mul(P,N)),{},8,8,'opposite parity normal target');eq(mul(N,N),scale(eye(8),(-nu*nu,F(0))),8,8,'exact normal square and nonzero-mode invertibility')
  E=dict(N)
  for (i,j),v in sub(P,eye(8)).items():E[8+i,j]=v
  if nu==0:
   for j in range(4):E[16+j,4+j]=ONE
  eq(E,unpack(row['equations']),20 if nu==0 else 16,8,'complete normal/parity/sine-zero constraint equations')
  kept_indices=([0,1] if e==-1 else [2,3]) if nu==0 else []
  B={(i,j):ONE for j,i in enumerate(kept_indices)};eq(B,unpack(row['kernel']),8,len(kept_indices),'entire finite-factor kernel, not producer dimension flag');scalar(row['kernel']['columns']==len(kept_indices),'actual zero or two kernel columns')
  inp=decoded(row['input']);kept=factor(scale(add(eye(8),P),(F(1,2),F(0))),inp);n=x['source_multiplicity'];tensors_equal(kept,decoded(row['kept']),n,'actual kept source coefficients');tensors_equal(factor(N,kept),decoded(row['normal']),n,'normal operator on actual source tensor');tensors_equal([scale(c,(nu*nu,F(0))) for c in kept],decoded(row['mass_squared']),n,'positive squared normal masses')
 # The NEW all-sector zero inclusion/pullback theorem, not old source-census replay.
 n=x['source_multiplicity'];m=x['target_multiplicity'];R=unpack(x['source_pullback']);scalar(n==4 and m==7,'actual fixture raw source counts, not selected physical families')
 for row in x['zero_maps']:
  periodic=row['spin']=='PERIODIC';inds=([0,1] if row['orientation']==-1 else [2,3]) if periodic else [];B={(i,j):ONE for j,i in enumerate(inds)};eq(B,unpack(row['basis']),8,len(inds),'computed raw-kernel inclusion')
  z=decoded(row['fine_coordinates']);scalar(len(z)==len(inds),'actual kernel-coordinate domain');want=[{} for _ in range(8)]
  for i,j in enumerate(inds):want[j]=z[i]
  tensors_equal(want,decoded(row['fine_zero']),m,'source-labelled normal-zero evaluation');coarse=pullback(want,R);tensors_equal(coarse,decoded(row['coarse_zero']),n,'existing source arrow on actual zero mode');tensors_equal(pullback(z,R),decoded(row['coarse_coordinates']),n,'same raw family factor extraction square')
  fm=decoded(row['fine_mode']);cm=decoded(row['coarse_mode']);tensors_equal(pullback(fm,R),cm,n,'source Fourier coefficient naturality');tensors_equal(pullback(decoded(row['fine_normal']),R),decoded(row['coarse_normal']),n,'normal/source restriction naturality')
  # Existing pair projectors may be nonorthogonal; use their actual inclusion/retraction.
  for j in inds:
   whole={}
   for b in x['branches']:
    inc,ret=unpack(b['inclusion']),unpack(b['projection']);dim=b['inclusion']['columns'];part=mul(ret,coarse[j]);whole=add(whole,mul(inc,part));eq(mul(ret,mul(inc,part)),part,dim,n,'actual retained sector retraction after fold')
   eq(whole,coarse[j],16,n,'all-six-sector complete raw zero reconstruction')
 scalar(len(x['branches'])==6,'neutral retained, not five charged-only sectors')
 for row in x['bilinears']:
  e=row['orientation'];Q=scale(add(eye(4),scale(G,(F(e),F(0)))),(F(1,2),F(0)));eq(Q,unpack(row['projector']),4,4,'actual spacetime Weyl projector')
  eq(mul(adj(Q),mul(g0,Q)),unpack(row['dirac']),4,4,'same-chirality ordinary Dirac overlap');eq(unpack(row['dirac']),{},4,4,'ordinary scalar Dirac compression vanishes')
  cb=mul(transpose(Q),mul(charge,Q));eq(cb,unpack(row['charge']),4,4,'same-chirality charge-contracted overlap');scalar(len(eliminate(cb,4,4)[1])==2,'charge channel rank two, no no-Yukawa inference')
 # Native pointwise polarization x folded charge contraction: actual odd2 coefficients.
 dv=unpack(x['dual']);T=native_form([dv.get((0,j),Z) for j in range(10)]);sl2=unpack(x['sl2']);right=adj(inverse(sl2,2));S=dict(sl2);S.update({(i+2,j+2):v for (i,j),v in right.items()});eq(S,unpack(x['spin_lift']),4,4,'actual nonunitary ordinarySpin lift in new charge-form square');eq(mul(transpose(S),mul(charge,S)),charge,4,4,'ordinarySpin charge-congruence on folded field parents')
 for row in x['charge_tensors']:
  ids=([0,1] if row['orientation']==-1 else [2,3]) if row['spin']=='PERIODIC' else [];cs={(i,j):charge.get((u,v),Z) for i,u in enumerate(ids) for j,v in enumerate(ids) if charge.get((u,v),Z)!=Z}
  eq(cs,unpack(row['spin_form']),len(ids),len(ids),'computed charge contraction on actual normal kernel');eq(T,unpack(row['internal_form']),16,16,'required native polarization linear combination from exterior formulas')
  A={(16*r+i,16*s+j):times(c,t) for (r,s),c in cs.items() for (i,j),t in T.items()};size=16*len(ids);eq(A,unpack(row['odd_form']),size,size,'actual Lorentz/native-polarization exterior2 form');eq(A,scale(transpose(A),(F(-1),F(0))),size,size,'odd2 antisymmetry, not commuting-field scalar evaluation');scalar(bool(A)==bool(ids),'nonzero odd form exactly when canonical normal zero sector exists')
  xx,yy=decoded(row['x']),decoded(row['y']);value={};spin_restricted={(i,j):S[u,v] for i,u in enumerate(ids) for j,v in enumerate(ids) if (u,v) in S};lifted={(16*r+i,16*s+i):v for (r,s),v in spin_restricted.items() for i in range(16)};eq(mul(transpose(lifted),mul(A,lifted)),A,size,size,'same normal-zero odd2 Lorentz covariance')
  for original,changed in [(xx,decoded(row['spin_x'])),(yy,decoded(row['spin_y']))]:
   expected=[]
   for i in range(len(ids)):
    c={}
    for j in range(len(ids)):
     if (i,j) in spin_restricted:c=add(c,scale(original[j],spin_restricted[i,j]))
    expected.append(c)
   tensors_equal(expected,changed,n,'actual Lorentz-transformed zero-source fields')
  for v in range(n):
   z=Z
   for (i,j),aij in A.items():z=plus(z,times(aij,times(xx[i//16].get((i%16,v),Z),yy[j//16].get((j%16,v),Z))))
   if z!=Z:value[0,v]=z
  eq(value,unpack(row['value']),1,n,'actual pointwise bilinear on distinct source fields');eq(mul(unpack(row['fine_value']),transpose(R)),value,1,n,'source pullback preserves pointwise charge form')
 # No old driver execution: exact accepted-record hashes preserve all earlier obligations.
 p=json.loads((w/'docs/audit/session117/continuation1/SESSION117_C1_PROVENANCE.json').read_text());uids=set()
 old=json.loads((w/'docs/audit/session117/SESSION117_INPUT_PROVENANCE.json').read_text());uids.update(r['row_uid'] for r in old['historical_rows']);uids.update(r['row_uid'] for r in old['additions'])
 for r in p['preserved_records']:sem(hashlib.sha256((w/r['path']).read_bytes()).hexdigest()==r['sha256'],'unchanged accepted original '+r['path'])
 sem(len(uids)==121,'all117 original plus4 S117 initial additions unchanged')
 for r in p['additions']:sem(r['row_uid'] not in uids,'fresh provenance UID');uids.add(r['row_uid'])
 for r in p['additions']:
  for q in r['parent_uids']:sem(q in uids,'resolved real parent '+q)
  sem(not r['selects_physical_data'],'no physical law supplied by success flag')
  if isinstance(r.get('source_authority'),dict):sem(hashlib.sha256((w/r['source_authority']['path']).read_bytes()).hexdigest()==r['source_authority']['sha256'],'actual imported theorem bytes, not new acceptance')
 sem(p['additions'][0]['class']=='Supplied equipment','product-circle/operator hypothesis is NOT Native')
 led=json.loads((w/'docs/audit/session117/continuation1/SESSION117_C1_LEDGER.json').read_text());sem([r['id'] for r in led['tasks']]==['T'+str(i) for i in range(10164,10176)],'contiguous indispensable continuation tasks');sem(led['nextunused']=='T10176','actual nextunused');sem(led['family_decision']=='UNRESOLVED_FAMILY_SELECTION' and not led['full_S_proved'],'no fake SM closure')
 sem(f['selected_class']=='Session117FoldDescentTest' and f['old_cohorts_executed']==0,'fresh focused continuation only')

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();start=time.time();report={}
 try:run(a);report={'status':'PASS','counts':C,'analytic_scope':'complete Sobolev/Fourier kernel proof is analytic; finite blocks do not identify native D_CDT or physical matter','full_S_proved':False,'independent_private_Java_claims':0,'old_driver_run_calls':0}
 except Exception as e:report={'status':'FAIL','counts':C,'error':str(e),'traceback':traceback.format_exc()}
 report['elapsed_seconds']=time.time()-start;pathlib.Path(a.receipt).write_text(json.dumps(report,indent=2)+'\n');print(json.dumps(report,indent=2));sys.exit(0 if report['status']=='PASS' else 1)
