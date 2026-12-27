#!/usr/bin/env python3
"""Independent NEW equipped-tail/map-extension controls. No predecessor imports,
old census, Java arithmetic reuse or private-parent-identity claims."""
import argparse,hashlib,json,time
from pathlib import Path
import sympy as s
COUNTS=dict(matrix_identities=0,entry_comparisons=0,semantic_assertions=0,private_parent_claims=0)
def cm(a):return s.Matrix([[s.Rational(z[0])+s.I*s.Rational(z[1]) for z in row] for row in a])
def rm(a):return s.Matrix([[s.Rational(z) for z in row] for row in a])
def norm(a):return a.applyfunc(s.expand)
def eq(a,b,label):
 assert a.shape==b.shape,(label,a.shape,b.shape)
 for x,y in zip(a,b):assert s.expand(x-y)==0,(label,x,y)
 COUNTS['matrix_identities']+=1;COUNTS['entry_comparisons']+=a.rows*a.cols

def sem(ok,label):assert ok,label;COUNTS['semantic_assertions']+=1
def sha(p):return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def lin(mats,x):return norm(sum((x[i]*m for i,m in enumerate(mats)),s.zeros(mats[0].rows,mats[0].cols)))
def conjop(J,A):return norm(J*A.conjugate()*J.inv())
def fieldvec(o):return cm(o['coefficients'])
def mul(a,b,primes):
 # Independent polynomial reduction r_j^2=p_j in a root-mask monomial basis.
 n=1<<len(primes);out=[s.S.Zero]*n
 for i,x in enumerate(a):
  if x==0:continue
  for j,y in enumerate(b):
   if y==0:continue
   factor=1
   for k,p in enumerate(primes):
    if (i&j)>>k&1:factor*=p
   out[i^j]+=factor*x*y
 return [s.expand(x) for x in out]
def product_rows(A,b,primes):return s.Matrix([mul(list(A.row(i)),list(b),primes) for i in range(A.rows)])
def sumproducts(A,B,primes):
 out=s.zeros(1,A.cols)
 for i in range(A.rows):out+=s.Matrix([mul(list(A.row(i)),list(B.row(i)),primes)])
 return norm(out)
def weighted(mats,V,U,primes):
 out=s.zeros(mats[0].rows,U.cols)
 for i,M in enumerate(mats):out+=product_rows(norm(M*U),list(V.row(i)),primes)
 return norm(out)
def gamma_action(V,U,primes):
 # Bit insertion/deletion directly, rather than exported gamma matrices.
 out=s.zeros(32,U.cols)
 for j in range(5):
  for mask in range(32):
   sign=(-1)**((mask&((1<<j)-1)).bit_count());target=mask^(1<<j)
   w=[V[2*j,k]+s.I*(1 if not mask>>j&1 else -1)*V[2*j+1,k] for k in range(V.cols)]
   row=mul(w,list(U.row(mask)),primes)
   for k,z in enumerate(row):out[target,k]+=sign*z
 return norm(out)
def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--freeze',required=True);p.add_argument('--out',required=True);a=p.parse_args();start=time.time()
 data=json.loads(Path(a.export).read_text());freeze=json.loads(Path(a.freeze).read_text())
 for f,h in {**freeze['files'],**freeze['inputs']}.items():sem(sha(f)==h,'frozen as-used file '+f)
 records=Path(a.freeze).parent
 def record(name):return json.loads((records/name).read_text())
 ledger=record('SESSION115_TASK_LEDGER_CONTINUATION.json');oldledger=record('SESSION115_TASK_LEDGER.json');prov=record('SESSION115_INPUT_PROVENANCE_CONTINUATION.json');oldprov=record('SESSION115_INPUT_PROVENANCE.json');cov=record('SESSION115_COVERAGE_CONTINUATION.json');oldcov=record('SESSION115_COVERAGE.json');author=record('AUTHOR_DECISIONS_S115_EXECUTION_CONTINUATION.json');oldauthor=record('AUTHOR_DECISIONS_S115_EXECUTION.json')
 sem(ledger['assertions']==oldledger['assertions'] and len(ledger['assertions'])==128,'all original128 rows preserved exactly');sem([x['id'] for x in ledger['appended_assertions']]==['T9809','T9810','T9811','T9812'] and ledger['nextunused']=='T9813','new contiguous construction obligations')
 sem(prov['rows'][:98]==oldprov['rows'] and len(prov['rows'])==100,'all inherited98 provenance rows preserved exactly');sem(prov['classes']=={'Native fixed primitive':8,'Supplied equipment':35,'Imported proved theorem':18,'Derived object':37,'Comparison target':2},'only two Derived objects added')
 for k,v in oldcov.items():
  if k!='schema':sem(cov[k]==v,'inherited coverage unchanged '+k)
 for k,v in oldauthor.items():sem(author[k]==v,'effective author record preserved '+k)
 sem(author['continuation_execution']['new_adoptions']==[] and author['continuation_execution']['AD238']=='UNUSED','no new author adoption')
 C=cm(data['C']);Ci=norm(C.conjugate().T*(C*C.conjugate().T).inv());G0,J0,Gamma0=[cm(data[x]) for x in ('G0','J0','Gamma0')];H0,Q0=rm(data['H0']),rm(data['Q0']);h0,ymap=cm(data['h0']),cm(data['ymap']);beta=list(map(cm,data['beta']))
 oldM=cm(data['tails'][0]['arrow']['source']['inverse'])*C;oldR=Ci*cm(data['tails'][0]['arrow']['source']['fock']);oldRR=J0*oldR.conjugate();rootprefix=G0.inv()*J0*C.T;rootamps=[norm(rootprefix*b*C) for b in beta];oldamps=rootamps;oldP=s.eye(32);oldV=s.eye(10)
 for index,t in enumerate(data['tails']):
  ar=t['arrow'];F,Fi=cm(ar['target']['fock']),cm(ar['target']['inverse']);S=cm(ar['spin']);A=norm(Fi*S*cm(ar['source']['fock']));V=rm(ar['vector'])
  # New physical-extension expression reconstructed from the actual primitive spin.
  block=Ci*S*C;P=norm(block+conjop(J0,block));eq(P,cm(t['P']),'actual equipped delta from pair source spin')
  Pt=norm(P*oldP);Vt=norm(V*oldV);eq(Pt,cm(t['Ptotal']),'ordered physical composition');eq(Vt,rm(t['Vtotal']),'ordered vector composition')
  G=norm(Pt.inv().conjugate().T*G0*Pt.inv());J=norm(Pt*J0*Pt.conjugate().inv());Gamma=norm(Pt*Gamma0*Pt.inv())
  for name,m in [('G',G),('J',J),('Gamma',Gamma)]:eq(m,cm(t['frame'][name]),'actual cumulative Frame '+name)
  M,R=norm(Fi*C),norm(Ci*F);RR=norm(J*R.conjugate());MR=norm(M.conjugate()*J.inv())
  for name,m in [('M',M),('R',R),('RR',RR),('MR',MR)]:eq(m,cm(t[name]),'new actual pair comparison '+name)
  eq(M*R,s.eye(16),'pair inverse');eq(MR*RR,s.eye(16),'partner inverse');eq(M*RR,s.zeros(16),'cross zero');eq(MR*R,s.zeros(16),'opposite cross zero');eq(R*M+RR*MR,s.eye(32),'WHOLE equipped32 reconstruction');eq(Gamma*R,-R,'internal negative grading');eq(Gamma*RR,RR,'internal partner positive grading');eq(J*RR.conjugate(),R,'antilinear partner square')
  eq(M*P,A*oldM,'actual pair/full square');eq(P*oldR,R*A,'actual inclusion/full square');eq(P*oldRR,RR*A.conjugate(),'actual J-partner square')
  betas=[norm(F.T*b*F) for b in beta];prefix=G.inv()*J*C.T;amps=[norm(prefix*b*C) for b in beta];Pi=P.inv()
  for r in range(10):
   eq(betas[r],cm(t['polarizations'][r]),'new adapted polarization');eq(M.T*betas[r]*M,C.T*beta[r]*C,'new full polarization square');eq(amps[r],cm(t['amplitudes'][r]),'new full32 amplitude');eq(lin(amps,V[:,r]),P*oldamps[r]*Pi,'new all-ten PRECEDING operator squares')
  H,Q=Vt*H0,Q0*Vt.T;h=h0*(H0.T*H0).inv()*H0.T*Vt.T
  eq(H,rm(t['H']),'actual admitted plane basis');eq(Q,rm(t['Q']),'actual quotient');eq(h,cm(t['h']),'actual transported weak-coordinate map');eq(Q*H,s.zeros(Q.rows,4),'transported admission kernel')
  oldM,oldR,oldRR,oldamps,oldP,oldV=M,R,RR,amps,Pt,Vt
 for point in data['points']:
  x=cm(point['x']).T;Y=cm(point['Y']);amp=lin(amps,x);raw=[norm(amp*Y[i,j]+conjop(J,amp)*s.conjugate(Y[i,j])) for i in range(3) for j in range(3)]
  rootamp=lin(rootamps,Vt.T*x)
  for k,d in enumerate(raw):
   eq(d,cm(point['raw'][k]),'unprojected actual point block');rootd=rootamp*Y[k//3,k%3]+conjop(J0,rootamp)*s.conjugate(Y[k//3,k%3]);eq(d,Pt*rootd*Pt.inv(),'unprojected point covariance')
  admitted=Q*x==s.zeros(Q.rows,1);sem(admitted==point['source_admitted'],'actual quotient admission');sem((admitted or Y==s.zeros(3))==point['full_admitted'],'zero/coefficient full-domain stratum');sem((admitted and Y!=s.zeros(3) and x!=s.zeros(10,1))==point['active'],'activity including both zero strata')
  if admitted:
   yc=s.Matrix([z for i in range(3) for j in range(i,3) for z in (s.re(Y[i,j]),s.im(Y[i,j]))]);eq(h*x*(ymap*yc).T,cm(point['scalar']),'actual transported scalar coordinates')
  else:sem(point['scalar'] is None,'no invented outside-plane scalar coordinate')
 # Signed embedding of actual root-mask modules. Independent exact polynomial arithmetic.
 sp,tp=list(map(int,data['source_generators'])),list(map(int,data['target_generators']));sem(sp==[2] and tp==[2,3],'fresh nontrivial bounded field inputs')
 eta=s.Matrix.vstack(*[cm(v) for v in data['embedding_images']]);eq(eta,s.Matrix([[1,0,0,0],[0,-1,0,0]]),'actual nonidentity signed embedding')
 branch= data['tails'][-1]['arrow']['target']['branches'];creator=cm(data['tails'][-1]['arrow']['target']['creator']);W=s.zeros(10)
 for j in range(5):W[j,2*j]=W[j+5,2*j]=1;W[j,2*j+1]=s.I;W[j+5,2*j+1]=-s.I
 maps={'fock':F,'inverse_fock':Fi,'include':R,'project':M,'partner':RR,'partner_project':MR,'grading':Gamma,'creator':creator,'compact_coordinates':W.inv()}
 for k,b in enumerate(branch):maps['sector_include_'+str(k)]=cm(b['inclusion']);maps['sector_project_'+str(k)]=cm(b['projection'])
 for case in data['field_cases']:
  name=case['name']
  if name in maps or name=='J':
   X=fieldvec(case['input']);SX=norm(J*X.conjugate()) if name=='J' else norm(maps[name]*X);TX=norm(J*(X*eta).conjugate()) if name=='J' else norm(maps[name]*X*eta)
  elif name in ('clifford','amplitude','real_operator'):
   Vc,U=fieldvec(case['vector']),fieldvec(case['spinor']);SX=gamma_action(Vc,U,sp) if name=='clifford' else weighted(amps,Vc,U,sp);TX=gamma_action(norm(Vc*eta),norm(U*eta),tp) if name=='clifford' else weighted(amps,norm(Vc*eta),norm(U*eta),tp)
   if name=='real_operator':
    y=cm(case['y']);SX=product_rows(SX,list(y),sp)+norm(J*product_rows(weighted(amps,Vc,norm((J.inv()*U).conjugate()),sp),list(y),sp).conjugate());TX=product_rows(TX,list(y*eta),tp)+norm(J*product_rows(weighted(amps,norm(Vc*eta),norm((J.inv()*U*eta).conjugate()),tp),list(y*eta),tp).conjugate())
  elif name=='bilinear':
   Vc,Ac,Bc,U=[fieldvec(case[z]) for z in ('vector','a','b','u')];pb=s.zeros(1,1<<len(sp));pt=s.zeros(1,1<<len(tp))
   for i,b in enumerate(betas):
    pb+=s.Matrix([mul(list(Vc.row(i)),list(sumproducts(Ac,norm(b*Bc),sp)),sp)])
    pt+=s.Matrix([mul(list((Vc*eta).row(i)),list(sumproducts(norm(Ac*eta),norm(b*Bc*eta),tp)),tp)])
   metric=sumproducts(U.conjugate(),norm(G*U),sp);mt=sumproducts(norm((U*eta).conjugate()),norm(G*U*eta),tp)
   eq(pb,cm(case['polarization']),'independent K polarization');eq(metric,cm(case['metric']),'independent K Hermitian metric');eq(pt,cm(case['target_polarization']),'independent L polarization');eq(mt,cm(case['target_metric']),'independent L Hermitian metric');eq(pb*eta,pt,'polarization eta square');eq(metric*eta,mt,'Hermitian metric eta square');continue
  else:raise AssertionError('unknown field construction '+name)
  eq(norm(SX),fieldvec(case['source_output']),'actual K-map '+name);eq(norm(TX),fieldvec(case['target_output']),'actual L-map '+name);eq(norm(SX*eta),norm(TX),'actual eta naturality '+name)
 composition=data['field_composition'];theta=s.diag(1,-1,-1,1);X=fieldvec(composition['source']);eq(X*eta*theta,fieldvec(composition['via']),'actual ordered eta composition');eq(X*eta*theta,fieldvec(composition['composite']),'actual composite embedding map');U=fieldvec(composition['middle']);eq(U*theta,fieldvec(composition['middle_changed']),'actual nontrivial middle automorphism including sqrt3');eq(U,fieldvec(composition['middle_twice']),'actual automorphism square');eq(U,fieldvec(composition['identity']),'actual field identity arrow')
 receipt=dict(status='PASS',epoch=freeze['epoch'],freeze_sha256=sha(a.freeze),export_sha256=sha(a.export),counts=COUNTS,elapsed_seconds=round(time.time()-start,3),scope='NEW equipped-tail and actual bounded-field-map controls only; universal laws are in CONTINUATION_PROOFS.md',not_checked=['private Java object identity (Java controls only)','predecessor cohorts or independent drivers','old full Clifford/kernel/anomaly censuses','unprovided physical source U/constraint/family selector/Weyl/mirror/descent'])
 Path(a.out).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps(receipt,indent=2))
if __name__=='__main__':main()
