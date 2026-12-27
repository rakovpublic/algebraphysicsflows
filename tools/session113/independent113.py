#!/usr/bin/env python3
"""S113 ONE combined independent math/semantic gate, not predecessor replay.
Recompute new maps and complete raw residual equations from exported lower data.
Sparse exact SymPy arithmetic only; no Java producer verdict as a proof oracle.
Private actual-parent/discovery claims are deliberately zero here (Java only).
"""
import argparse,json,hashlib,time,traceback,sys,copy
from pathlib import Path
import sympy as S
I=S.I
counts=dict(matrix_identities=0,entry_comparisons=0,scalar_identities=0,semantic_assertions=0,private_parent_claims=0)
def ck(b,msg):
 if not b:raise AssertionError(msg)
 counts['semantic_assertions']+=1
def can(a):return S.SparseMatrix(a.rows,a.cols,{k:S.expand(v) for k,v in a.todok().items() if v!=0})
def eq(a,b,msg):
 if a.shape!=b.shape or can(a-b).todok():raise AssertionError(msg)
 counts['matrix_identities']+=1;counts['entry_comparisons']+=a.rows*a.cols

def cm(a):return S.SparseMatrix([[S.Rational(z[0])+I*S.Rational(z[1]) for z in r] for r in a])
def rm(a):return S.SparseMatrix([[S.Rational(z) for z in r] for r in a])
def inv(a):return can(a.inv())
def proj(a):return can(a*inv(a.conjugate().T*a)*a.conjugate().T)
def sig(a):return a.conjugate().extract([(k+5)%10 for k in range(10)],range(a.cols))
def sc(a,b,msg):
 if S.expand(a-b)!=0:raise AssertionError(msg)
 counts['scalar_identities']+=1

def run(a):
 root=Path(a.source);freeze=json.loads(Path(a.freeze).read_text());d=json.loads(Path(a.export).read_text())
 for f,h in freeze['files'].items():ck(hashlib.sha256((root/f).read_bytes()).hexdigest()==h,'freeze file '+f)
 print('S113 independent: source binding; new reversal/algebra arrows',flush=True)
 f=d['flag'];L,N,E,H,J=[cm(f[k]) for k in ['L','N','E','H','J']]
 lq=N.row_join(sig(E));eq(proj(cm(d['reverse_L'])),proj(lq),'reverse annihilator actual N+sigmaE');eq(cm(d['reverse_E']),sig(E),'reversed complement actual sigmaE')
 jp=I*(S.eye(10)-2*proj(L));jq=I*(S.eye(10)-2*proj(lq));eq(J,jp,'actual first grading dictionary');eq(cm(d['reverse_J']),jq,'reverse grading from actual annihilator');eq(jq*H,-jp*H,'J reversed only on SAME real four-plane');eq(proj(H),proj(E.row_join(sig(E))),'same real plane complexification')
 R=S.zeros(10)
 for k in range(5):R[k,2*k]=R[k+5,2*k]=1;R[k,2*k+1]=I;R[k+5,2*k+1]=-I
 fs=[cm(d['frame'+str(i)]) for i in range(3)];g1,g2=[cm(d[k]) for k in ['map1','map2']];v1,v2=[rm(d[k]) for k in ['vector1','vector2']];G0,G1,G2=[cm(d['metric'+str(i)]) for i in range(3)]
 for k,(g,v) in enumerate([(g1,v1),(g2,v2)]):
  vc=R*v*inv(R);eq(fs[k+1]*g,vc*fs[k],'actual arrow square from ambient map');eq(g,inv(fs[k+1].conjugate().T*fs[k+1])*fs[k+1].conjugate().T*vc*fs[k],'independently reconstructed algebra arrow');eq(g.conjugate().T*[G1,G2][k]*g,[G0,G1][k],'metric arrow')
 ck(can(v2*v1-v1*v2).todok(),'genuine noncommuting ambient arrows');eq(cm(d['inverse1']),inv(g1),'actual inverse export')
 bs=[cm(x) for x in d['algebra_basis']];g=g2*g1;gi=inv(g)
 for x in bs:
  ax=can(g*x*gi);eq(g2*(g1*x*inv(g1))*inv(g2),ax,'preceding algebra arrow composition');eq(inv(g1)*(g1*x*inv(g1))*g1,x,'inverse on every source algebra basis vector');eq(g*inv(G0)*x.conjugate().T*G0*gi,inv(G2)*ax.conjugate().T*G2,'actual metric star law on every basis vector')
  for y in bs:eq(g*(x*y)*gi,(g*x*gi)*(g*y*gi),'complete new arrow multiplication square')
 aa,bb,cc,dd=S.symbols('a b c d');u=S.Matrix([[aa,bb],[cc,dd]]);eps=S.Matrix([[0,1],[-1,0]]);eq(u.T*eps*u,(aa*dd-bb*cc)*eps,'universal determinant-line tensor, no epsilon section')
 # Nonlinear elementary factorization and zero-family admission are checked on
 # actual examples. Universal statement is proved by the tensor-injectivity lemma.
 Q=rm(d['source_quotient_residual']);gam=cm(d['Gamma']);pp=(S.eye(32)+gam)/2;pm=(S.eye(32)-gam)/2;aj=cm(d['J']);aji=inv(aj);amps=[cm(t) for t in d['elementary_amplitudes']]
 for aa0 in [cm(t) for t in d['pi']+d['right']]:eq(gam*aa0,aa0*gam,'actual even algebra actions separate first-order chiral corners')
 for aa0 in amps:eq(pp*aa0*pm,aa0,'all real-vector amplitude basis corners, not a favourable coefficient')
 for z in d['elementary']:
  x=S.Matrix([S.Rational(t) for t in z['x']]);Y=cm(z['Y']);yy=[]
  for i in range(3):
   for j in range(i,3):yy.extend(S.expand(Y[i,j]).as_real_imag())
  T=x*S.Matrix(yy).T;eq(rm(z['factor']),T,'actual real10 x realified symmetric coefficient factor');ck(T.rank()<=1,'nonlinear decomposable rank<=1');admitted=not can(Q*x).todok() or not can(Y).todok();ck(z['admitted']==admitted,'zero-inclusive exact supplied-channel intersection');ck(z['source_admitted']==(not can(Q*x).todok()),'source quotient equation independently evaluated')
  amp=can(sum((x[k]*amps[k] for k in range(10)),S.zeros(32)));eq(cm(z['amplitude']),amp,'actual vector amplitude reconstructed from lower basis');eq(pp*amp*pm,amp,'oriented amplitude corner');eq(pm*aj*amp.conjugate()*aji*pp,aj*amp.conjugate()*aji,'opposite J-conjugate corner')
  for i in range(3):
   for j in range(3):eq(cm(z['operator'][3*i+j]),Y[i,j]*amp+S.conjugate(Y[i,j])*aj*amp.conjugate()*aji,'entire supplied elementary operator incl zero coefficient')
 print('S113 independent: all arbitrary raw residual/rejection equations',flush=True)
 pi=[cm(x) for x in d['pi']];rho=[cm(x) for x in d['right']];G,J,gamma,C,V=[cm(d[k]) for k in ['G','J','Gamma','C','V']];Gi=inv(G);Ji=inv(J)
 # Index omitted residuals by their actual law/generator pair. Every one of the
 # declared law slots is recomputed; omitted entries must be exactly zero.
 for case in d['raw_cases']:
  ss=[cm(x) for x in case['coefficients']];raw=[]
  for s in ss:
   amp=can(V*s*C);raw.append(can(amp+J*amp.conjugate()*Ji))
  for x,y in zip(raw,case['raw']):eq(x,cm(y),'raw VSC+Jconj(VSC)J^-1 before admission')
  exported={}
  for e in case['residuals']:
   key=(e['law'],*e['family'],e['left'],e['right']);ck(key not in exported,'unique residual key');entries={(int(k)//32,int(k)%32):S.Rational(r)+I*S.Rational(im) for k,r,im in e['entries']};exported[key]=S.SparseMatrix(32,32,entries)
  seen=set();allzero=True;slots=0
  def check(law,i,j,x,y,val):
   nonlocal slots,allzero
   key=(law,i,j,x,y);val=can(val);target=exported.get(key,S.zeros(32));eq(val,target,'full arbitrary '+str(key));slots+=1
   if val.todok():allzero=False;seen.add(key)
  for i in range(3):
   for j in range(3):
    x=raw[3*i+j];check('J',i,j,-1,-1,x-J*x.conjugate()*Ji);check('STAR',i,j,-1,-1,x-Gi*raw[3*j+i].conjugate().T*G);check('ODD',i,j,-1,-1,gamma*x+x*gamma)
    for p,A in enumerate(pi):
     comm=can(x*A-A*x)
     for q,B in enumerate(rho):check('FIRST_ORDER',i,j,p,q,comm*B-B*comm if comm.todok() else S.zeros(32))
  ck(seen==set(exported),'complete nonzero residual inventory');ck(slots==case['matrix_laws'],'all law slots counted independently');ck(allzero==case['admitted'],'admission recomputed, not producer verdict')
 print('S113 independent: Lorentzian Clifford/adjoint/spin dictionary',flush=True)
 sigma=[S.Matrix([[0,1],[1,0]]),S.Matrix([[0,-I],[I,0]]),S.diag(1,-1)];z=S.zeros(2);one=S.eye(2)
 gs=[z.row_join(one).col_join(one.row_join(z))]+[z.row_join(s).col_join((-s).row_join(z)) for s in sigma]
 for x,y in zip(gs,d['gamma']):eq(x,cm(y),'Lorentz gamma independently from Pauli')
 for k,x in enumerate(gs):
  for l,y in enumerate(gs):eq(x*y+y*x,2*([1,-1,-1,-1][k])*S.eye(4) if k==l else S.zeros(4),'signature +--- Clifford')
  eq(x.conjugate().T*gs[0],gs[0]*x,'Dirac adjoint')
 five=can(I*gs[0]*gs[1]*gs[2]*gs[3]);PL=(S.eye(4)-five)/2;PR=(S.eye(4)+five)/2;B=I*gs[2]
 for k,x in [('gamma5',five),('PL',PL),('PR',PR),('B',B),('charge_bilinear',B*gs[0])]:eq(cm(d[k]),x,'actual '+k)
 eq(B*B.conjugate(),S.eye(4),'Lorentz charge-conjugation square');eq(B*PL.conjugate()*B,PR,'charge conjugation EXCHANGES chirality');eq((B*gs[0]).T,-B*gs[0],'antisymmetric Lorentz bilinear')
 for x in gs:eq(B*x.conjugate()*B,-x,'charge-conjugation Clifford sign')
 s=cm(d['scope']['lorentz_g']);t=cm(d['scope']['lorentz_h'])
 def lift(s):return S.diag(s,inv(s).conjugate().T)
 sc(s.det(),1,'actual SL2 determinant');eq(cm(d['scope']['dirac_g']),lift(s),'independent SL2 Weyl lift');eq(lift(s*t),lift(s)*lift(t),'spin-lift composition');eq(lift(s).conjugate().T*gs[0]*lift(s),gs[0],'spin invariant adjoint')
 eq(rm(d['scope']['finite_curvature_changed']),rm(d['scope']['finite_curvature'])/3,'genuine nonflat finite curvature law');ck(bool(rm(d['scope']['finite_curvature']).todok()),'curvature is not a transition cocycle or assumed flat')
 print('S113 independent: action tensors and six-risk dependency semantics',flush=True)
 terms=d['action_terms'];ck(len(terms)==27,'actual 27 conditional operator families');ops=[t['operator'] for t in terms];ck(len(set(ops))==len(ops),'distinct operator families');ck(all(t['dimension']<=4 for t in terms),'renormalizable dimension scope')
 for t in terms:
  if t['operator'].startswith('epsilon_L'):ck(t['coefficient_space']=='COMPLEX_FAMILY' and t['dimension']==4,'four complex family Yukawa spaces')
  if t['operator'].startswith('i psi_'):ck(t['coefficient_space']=='HERMITIAN_FAMILY','Hermitian family kinetic pairing')
 ck(sum(t['operator'].startswith('epsilon_L') for t in terms)==4,'four actual Yukawa lines, not one symmetric Y');ck('R H^dagger H' in ops and 'Euler4' in ops and 'Pontryagin4' in ops,'curvature-inclusive background classification')
 # Hypercharge equations, independently from the comparison signature; not an
 # input selector. Flavour tensor counts are not a new old Hom census.
 charges={'Q':S.Rational(1,6),'u':-S.Rational(2,3),'d':S.Rational(1,3),'L':-S.Rational(1,2),'e':1,'n':0};h=S.Rational(1,2)
 for p,q,sig0 in [('Q','u',1),('Q','d',-1),('L','e',-1),('L','n',1)]:sc(charges[p]+charges[q]+sig0*h,0,'Yukawa line total hypercharge zero')
 # The raw formal-context record cannot certify physical implications.
 prov=json.loads((root/'docs/audit/session113/SESSION113_INPUT_PROVENANCE.json').read_text());rs={r['input_id']:r for r in prov['rows']};classes=set(prov['classes']);ck(len(rs)==len(prov['rows']),'stable unique provenance inputs')
 for r in rs.values():
  ck(r['primary_class'] in classes and r['initial_class']==r['final_class']==r['primary_class'],'one class/no equipment promotion '+r['input_id'])
  ck(bool(r['authority_or_proof']) and bool(r['signature_field_category_domain']) and bool(r['strongest_allowed_claim']),'explicit authority/domain/scope '+r['input_id'])
  for p in r['parent_ids']:ck(p in rs,'matched declared dependency ID '+p)
 for k in ['E01','E02','E05','E06','E07','E09','E13','E14','E15','E16','E17','E18','E19']:ck(rs[k]['primary_class']=='Supplied equipment','required equipment remains visible '+k)
 for k in ['D04','D05','D06','D07','D08','D09','D10']:ck(rs[k]['primary_class']=='Derived object' and rs[k]['fixed_or_variable']=='unresolved','not silently assumed '+k)
 ck(rs['N06']['object_or_equation'].startswith('X_TENSOR_alg') and 'Algebraic' in rs['N06']['signature_field_category_domain'],'X_TENSOR algebraic scope');ck('not recovered' in rs['N08']['remaining_obligation'],'formal HC_P7 unresolved formula not strengthened')
 # Specific six-risk adversaries: predicates below use input provenance and
 # required dependency sets, not success booleans supplied by a Java caller.
 def reject_native_selection(inputs):return any(rs[x]['primary_class']=='Supplied equipment' or rs[x]['fixed_or_variable']=='unresolved' for x in inputs)
 ck(reject_native_selection(['E01','L04']),'risk1: plane construction does not select supplied edge')
 ck(reject_native_selection(['E05','E06','L06','D08','D09']),'risk3: raw/external/common-B classification cannot close eligible rank3/B')
 ck(reject_native_selection(['E09','L10','D04','D05']),'risk4: supplied Domain-I cannot certify universal physical exclusivity')
 ck(reject_native_selection(['D10','L14']),'risk5: no full P7 repair without actual required-scope descent')
 ck('obstruction' in rs['L13']['object_or_equation'],'risk6: original AD150 obstruction retained independently')
 domain=(root/'groupimp/src/main/java/mathematics/jordan/Session113Lorentz.java').read_text();action=(root/'groupimp/src/main/java/mathematics/jordan/Session113Action.java').read_text();reg=(root/'groupimp/src/main/java/algebra/concrete/CCDRSession113Operations.java').read_text();graph=(root/'groupimp/src/main/java/mathematics/jordan/Session107TypedGraph.java').read_text()
 for text in ['eta=diag(+1,-1,-1,-1)','Spin^+(1,3)=SL2(C)','sqrt(abs(det g))','timeOrientation','spinStructure','compactly supported']:ck(text in domain,'risk2: exact physical domain '+text)
 ck('NOT_SOURCE_FUNCTIONAL_IMAGE' in action and 'same actual internal lift' in action,'action scope and matched actual lift guard present (identity itself Java-only)');registered_ops=['source-orthogonal-reversal-s113','source-algebra-arrow-s113','raw-channel-residual-s113','source-elementary-intersection-s113','lorentz-weyl-dictionary-s113','local-action-form-s113','finite-compatible-slice-s113','raw-residual-transport-s113','declared-vector-sum-s113','source-line-tensors-s113'];ck(reg.count('owner.unary(')==len(registered_ops) and all(('owner.unary("'+op+'"') in reg for op in registered_ops),'exact registered S113 operation families');ck('events(' not in reg,'no gratuitous event hook');ck('FULL_SOURCE_STRUCTURAL_SM' not in reg,'no public success wrapper for absent theorem')
 ck('15:0_DNT_RETAINED' in d['scope']['full_P7'],'retained original fullP7 boundary');ck(d['scope']['T9426']=='UNRESOLVED_NOT_PROVED_UNDERDETERMINED','no independence theorem inferred from missing antecedent');ck(d['scope']['original_AD150']=='FIXED_PI_OBSTRUCTION_RETAINED','independent AD150 boundary not gauge success')
 # Complete original assertion/coverage inventory is not a mathematical success.
 ledger=json.loads((root/'docs/audit/session113/SESSION113_TASK_LEDGER.json').read_text());ck([x['id'] for x in ledger['assertions']]==['T'+str(i) for i in range(9333,9513)],'exact original180 assertions/no padding');coverage=json.loads((root/'docs/audit/session113/SESSION113_COVERAGE.json').read_text());ck(len(coverage['saved_suggestions'])==47,'all saved47, not unseen live backlog');ck(len(coverage['nine_goals'])==9 and len(coverage['packages'])==10,'nine goals and P0-P9 present')
 return dict(status='PASS',counts=counts,export_sha256=hashlib.sha256(Path(a.export).read_bytes()).hexdigest(),freeze_sha256=hashlib.sha256(Path(a.freeze).read_bytes()).hexdigest(),claim_scope='New finite equations plus explicit conditional Lorentzian operator form; not native source physical identification or full S',universal_proofs='PROOFS.md; imported completeness used, no old Gram/kernel census replay',private_identity_scope='0; actual-parent identity/reachability is Java evidence only')
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--source',required=True);p.add_argument('--freeze',required=True);p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();start=time.time()
 try:r=run(a);code=0
 except Exception as e:r=dict(status='FAIL',error=str(e),traceback=traceback.format_exc(),counts=counts);code=1
 r['elapsed_seconds']=time.time()-start;Path(a.receipt).parent.mkdir(parents=True,exist_ok=True);Path(a.receipt).write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2),flush=True);sys.exit(code)
