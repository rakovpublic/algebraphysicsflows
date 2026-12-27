#!/usr/bin/env python3
"""NEW coupled-tail equations only. Standalone bitset Clifford and root-mask
polynomial formulas, no Java engine/predecessor driver import/private ID claim."""
import argparse,hashlib,json,time
from pathlib import Path
import sympy as s
counts=dict(matrix_identities=0,entry_comparisons=0,semantic_assertions=0,private_parent_claims=0)
def cm(a):return s.Matrix([[s.Rational(z[0])+s.I*s.Rational(z[1]) for z in row] for row in a])
def rm(a):return s.Matrix([[s.Rational(z) for z in row] for row in a])
def norm(a):return a.applyfunc(s.expand)
def eq(a,b,label):
 assert a.shape==b.shape,(label,a.shape,b.shape)
 for x,y in zip(a,b):assert s.expand(x-y)==0,(label,x,y)
 counts['matrix_identities']+=1;counts['entry_comparisons']+=a.rows*a.cols

def sem(ok,label):assert ok,label;counts['semantic_assertions']+=1
def sha(p):return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def coeff(v):return cm(v['coefficients'])
def lin(mats,v):return norm(sum((v[i]*m for i,m in enumerate(mats)),s.zeros(mats[0].rows,mats[0].cols)))
def gammas():
 out=[]
 for j in range(5):
  c=s.zeros(32);a=s.zeros(32)
  for mask in range(32):
   sign=(-1)**((mask&((1<<j)-1)).bit_count())
   if mask>>j&1:a[mask^(1<<j),mask]=sign
   else:c[mask|(1<<j),mask]=sign
  out.extend([c+a,s.I*(c-a)])
 return out

def mul(a,b,primes):
 out=[s.S.Zero]*(1<<len(primes))
 for i,x in enumerate(a):
  if x==0:continue
  for j,y in enumerate(b):
   if y==0:continue
   factor=1
   for k,p in enumerate(primes):
    if (i&j)>>k&1:factor*=p
   out[i^j]+=factor*x*y
 return [s.expand(x) for x in out]
def times(A,b,primes):return s.Matrix([mul(list(A.row(i)),list(b),primes) for i in range(A.rows)])
def dot(A,B,primes):
 out=s.zeros(1,A.cols)
 for i in range(A.rows):out+=s.Matrix([mul(list(A.row(i)),list(B.row(i)),primes)])
 return norm(out)
def weighted(mats,V,U,primes):
 out=s.zeros(mats[0].rows,U.cols)
 for i,m in enumerate(mats):out+=times(norm(m*U),list(V.row(i)),primes)
 return norm(out)
def realop(q,V,y,U,primes):
 A=[cm(m) for m in q['amplitudes']];J=cm(q['J']);first=times(weighted(A,V,U,primes),list(y),primes);second=norm(J*times(weighted(A,V,norm((J.inv()*U).conjugate()),primes),list(y),primes).conjugate());return norm(first+second)
def fixed(q,name):
 p=q['pair'];maps={'fock':cm(p['fock']),'inverse_fock':cm(p['inverse']),'include':cm(q['R']),'project':cm(q['M']),'partner_include':cm(q['RR']),'partner_retraction':cm(q['MR']),'grading':cm(q['Gamma']),'creator':cm(p['creator']),'compact_coordinates':W.inv()}
 for k,b in enumerate(p['branches']):maps['sector_include_'+str(k)]=cm(b['inclusion']);maps['sector_project_'+str(k)]=cm(b['projection'])
 return maps.get(name)
def polarization(q,V,A,B,primes):
 out=s.zeros(1,V.cols)
 for i,b in enumerate(q['beta']):out+=s.Matrix([mul(list(V.row(i)),list(dot(A,norm(cm(b)*B),primes)),primes)])
 return norm(out)
def evaluate(q,name,inputs,primes):
 if name in ('to_conjugate','from_conjugate'):return inputs.conjugate()
 if name=='J':return norm(cm(q['J'])*inputs.conjugate())
 f=fixed(q,name)
 if f is not None:return norm(f*inputs)
 V,U=inputs['v'],inputs['spinor']
 if name=='clifford':return weighted(GAMMA,V,U,primes)
 if name=='amplitude':return weighted([cm(m) for m in q['amplitudes']],V,U,primes)
 if name=='real_operator':return realop(q,V,inputs['y'],U,primes)
 if name=='complex_vector_split':
  r,w=norm((V+V.conjugate())/2),norm((V-V.conjugate())/(2*s.I));return norm(realop(q,r,inputs['y'],U,primes)+realop(q,w,s.I*inputs['y'],U,primes))
 raise AssertionError(name)
GAMMA=gammas();EVEN=[m for m in range(32) if m.bit_count()%2==0];W=s.zeros(10)
for j in range(5):W[j,2*j]=W[j+5,2*j]=1;W[j,2*j+1]=s.I;W[j+5,2*j+1]=-s.I

def main():
 ap=argparse.ArgumentParser();ap.add_argument('--export',required=True);ap.add_argument('--freeze',required=True);ap.add_argument('--out',required=True);a=ap.parse_args();start=time.time();data=json.loads(Path(a.export).read_text());freeze=json.loads(Path(a.freeze).read_text())
 for n,h in {**freeze['files'],**freeze['inputs']}.items():sem(sha(n)==h,'as-used source '+n)
 r=Path(a.freeze).parent
 def read(n):return json.loads((r/n).read_text())
 old=read('SESSION115_INPUT_PROVENANCE_CONTINUATION.json');new=read('SESSION115_INPUT_PROVENANCE_CONTINUATION2.json');sem(new['rows'][:100]==old['rows'] and len(new['rows'])==102,'prior100 rows unchanged and only2 Derived added');sem(new['classes']=={'Native fixed primitive':8,'Supplied equipment':35,'Imported proved theorem':18,'Derived object':39,'Comparison target':2},'no new premises or target-shaped selector')
 old=read('SESSION115_TASK_LEDGER_CONTINUATION.json');new=read('SESSION115_TASK_LEDGER_CONTINUATION2.json');sem(old['assertions']==new['assertions'] and old['appended_assertions']==new['appended_assertions'][:4],'original128 and prior4 task rows unchanged');sem([x['id'] for x in new['appended_assertions'][4:]]==['T9813','T9814','T9815','T9816','T9817'] and new['nextunused']=='T9818','new contiguous genuine constructions')
 old=read('SESSION115_COVERAGE_CONTINUATION.json');new=read('SESSION115_COVERAGE_CONTINUATION2.json')
 for k,v in old.items():
  if k!='schema':sem(new[k]==v,'prior coverage unchanged '+k)
 old=read('AUTHOR_DECISIONS_S115_EXECUTION_CONTINUATION.json');new=read('AUTHOR_DECISIONS_S115_EXECUTION_CONTINUATION2.json')
 for k,v in old.items():sem(new[k]==v,'effective author decisions unchanged '+k)
 arrows=[]
 for index,o in enumerate(data['arrows']):
  src,dst=o['source'],o['target'];T=s.eye(32)
  for i,j,t0 in o['steps']:
   z=s.Rational(t0);T=norm((((1-z*z)*s.eye(32)+2*z*GAMMA[i]*GAMMA[j])/(1+z*z))*T)
  S=T.extract(EVEN,EVEN);V=s.Matrix(10,10,lambda i,j:s.expand(s.trace(GAMMA[i]*T*GAMMA[j]*T.conjugate().T)/32));Fs,Ft=cm(src['pair']['fock']),cm(dst['pair']['fock']);A=norm(Ft.inv()*S*Fs);Cs,Ct=cm(src['pair']['creator']),cm(dst['pair']['creator']);U=norm((Ct.conjugate().T*Ct).inv()*Ct.conjugate().T*W*V*W.inv()*Cs)
  P=norm(cm(dst['R'])*A*cm(src['M'])+cm(dst['RR'])*A.conjugate()*cm(src['MR']));maps={'ADAPTED_EVEN':A,'CONJUGATE_ADAPTED':A.conjugate(),'NATIVE_EVEN':S,'EQUIPPED':P,'CLIFFORD_SPINOR':T,'CLIFFORD_VECTOR':V,'CREATOR':U,'WITT_VECTOR':norm(W*V*W.inv())}
  for k,(b,c) in enumerate(zip(src['pair']['branches'],dst['pair']['branches'])):maps['SECTOR'+str(k)]=norm(cm(c['projection'])*S*cm(b['inclusion']))
  for k,B in maps.items():eq(B,cm(o['maps'][k]),'new actual coupled coefficient map '+k)
  for j in range(10):eq(T*GAMMA[j],lin(GAMMA,V[:,j])*T,'NEW full32 rotor/vector-column naturality')
  eq(P.conjugate().T*cm(dst['G'])*P,cm(src['G']),'actual kinetic metric square');eq(P*cm(src['J']),cm(dst['J'])*P.conjugate(),'actual antilinear J square');eq(cm(dst['Gamma'])*P,P*cm(src['Gamma']),'actual internal grading square');eq(rm(dst['Q'])*V,rm(src['Q']),'transported actual quotient');eq(cm(dst['h'])*V,cm(src['h']),'transported actual weak coordinate map')
  for j in range(10):eq(A.T*lin([cm(b) for b in dst['beta']],V[:,j])*A,cm(src['beta'][j]),'all-ten adapted polarization coefficients');eq(lin([cm(m) for m in dst['amplitudes']],V[:,j])*P,P*cm(src['amplitudes'][j]),'all-ten full amplitude coefficients')
  eta=s.Matrix.vstack(*[cm(m) for m in o['embedding_images']]);sp,tp=list(map(int,src['generators'])),list(map(int,dst['generators']));expected=s.Matrix([[1,0,0,0],[0,-1,0,0]]) if index==0 else s.diag(1,-1,-1,1);eq(eta,expected,'actual nontrivial signed eta');sem(sp==([2] if index==0 else [2,3]) and tp==[2,3],'genuine bounded field extension inputs');arrows.append((maps,eta,sp,tp))
 for case in data['naturality_cases']:
  ix,name=case['arrow'],case['name'];o=data['arrows'][ix];src,dst=o['source'],o['target'];maps,eta,sp,tp=arrows[ix]
  def transport(v):return norm(maps[v['kind']]*coeff(v)*eta)
  if name=='scalar_tensors':
   V,A,B,X,Y=[coeff(case[k]) for k in ('v','a','b','x','y')];Vt,At,Bt,Xt,Yt=[transport(case[k]) for k in ('v','a','b','x','y')];pol=polarization(src,V,A,B,sp);pt=polarization(dst,Vt,At,Bt,tp);metric=dot(X.conjugate(),norm(cm(src['G'])*Y),sp);mt=dot(Xt.conjugate(),norm(cm(dst['G'])*Yt),tp)
   for label,val in [('source_polarization',pol),('target_polarization',pt),('source_metric',metric),('target_metric',mt)]:eq(val,cm(case[label]),'actual scalar tensor '+label)
   eq(pol*eta,pt,'semilinear polarization');eq(metric*eta,mt,'semilinear Hermitian metric');continue
  obj=case['input']
  if 'kind' in obj:X=coeff(obj);Xt=transport(obj)
  else:
   X={k:coeff(obj[k]) for k in ('v','spinor')};Xt={k:transport(obj[k]) for k in ('v','spinor')}
   if 'y' in obj:X['y']=cm(obj['y']);Xt['y']=norm(X['y']*eta)
   if name=='complex_vector_split':eq(norm((X['v']+X['v'].conjugate())/2),coeff(obj['real_part']),'ACTUAL compact-vector real part');eq(norm((X['v']-X['v'].conjugate())/(2*s.I)),coeff(obj['imaginary_part']),'ACTUAL compact-vector imaginary part')
  before=evaluate(src,name,X,sp);after=evaluate(dst,name,Xt,tp);outkind=case['source_output']['kind'];eq(before,coeff(case['source_output']),'independent source evaluation '+name);eq(after,coeff(case['target_output']),'independent target evaluation '+name);eq(norm(maps[outkind]*before*eta),coeff(case['via']),'actual coupled arrow on output '+name);eq(norm(maps[outkind]*before*eta),after,'NEW coupled naturality '+name)
 A,e1,sp,tp=arrows[0];B,e2,_,_=arrows[1];total=norm(e1*e2)
 for k in A:eq(B[k]*A[k],cm(data['path_maps'][k]),'ordered path matrix '+k)
 sem(norm(A['EQUIPPED']*B['EQUIPPED']-B['EQUIPPED']*A['EQUIPPED'])!=s.zeros(32),'genuinely noncommuting source histories')
 for c in data['path_cases']:
  k=c['kind'];X=coeff(c['input']);out=norm(B[k]*A[k]*X*total);direct=norm(A[k]*X*e1)
  for key in ('ordered','path','joined','left_unit','right_unit'):eq(out,coeff(c[key]),'actual ordered composition/unit '+k+' '+key)
  eq(X,coeff(c['identity']),'actual identity path '+k)
  for key in ('direct','field_then_spin','spin_then_field'):eq(direct,coeff(c[key]),'actual source/field interchange '+k+' '+key)
 receipt=dict(status='PASS',epoch=freeze['epoch'],counts=counts,elapsed_seconds=round(time.time()-start,3),freeze_sha256=sha(a.freeze),export_sha256=sha(a.export),scope='NEW coupled tail/field arrows, conjugate-module variance, complete real32 blocks, paths/units/interchange and vector reality split',not_checked=['private Java parent identity (Java controls only)','predecessor acceptance/census drivers','full physical U/family-three/commonB/Weyl/mirror/scalar-exclusivity or allP7 descent'])
 Path(a.out).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps(receipt,indent=2))
if __name__=='__main__':main()
