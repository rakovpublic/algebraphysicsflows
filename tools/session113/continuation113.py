#!/usr/bin/env python3
"""ONE new continuation math/semantic driver; does not run the old driver.
Imports only its exact parsing/equality counters. Actual-parent identity is Java-only.
"""
import argparse,json,hashlib,time,traceback,sys,itertools
from pathlib import Path
import sympy as S
from independent113 import cm,rm,can,inv,eq,ck,sc,counts
I=S.I

def inventory(xs):
 out={}
 for e in xs:
  k=(e['law'],*e['family'],e['left'],e['right']);ck(k not in out,'unique residual slot')
  out[k]=S.SparseMatrix(32,32,{(int(i)//32,int(i)%32):S.Rational(r)+I*S.Rational(im) for i,r,im in e['entries']})
 return out

def laws(raw,pi,rho,J,G,gamma):
 out={};Gi=inv(G);Ji=inv(J)
 def put(k,m):
  m=can(m)
  if m.todok():out[k]=m
 for a in range(3):
  for b in range(3):
   d=raw[3*a+b];put(('J',a,b,-1,-1),d-J*d.conjugate()*Ji);put(('STAR',a,b,-1,-1),d-Gi*raw[3*b+a].conjugate().T*G);put(('ODD',a,b,-1,-1),gamma*d+d*gamma)
   for x,A in enumerate(pi):
    c=can(d*A-A*d)
    for y,B in enumerate(rho):
     if c.todok():put(('FIRST_ORDER',a,b,x,y),c*B-B*c)
 return out

def check_laws(actual,exported,pi,rho):
 ck(set(actual)==set(exported),'all and only nonzero residual slots, not producer verdict')
 for a in range(3):
  for b in range(3):
   keys=[(k,a,b,-1,-1) for k in ['J','STAR','ODD']]+[('FIRST_ORDER',a,b,x,y) for x in range(len(pi)) for y in range(len(rho))]
   for k in keys:eq(actual.get(k,S.zeros(32)),exported.get(k,S.zeros(32)),'every full residual law '+str(k))

def coeffraw(coeff,C,V,J):
 return [can(V*s*C+J*(V*s*C).conjugate()*inv(J)) for s in coeff]

def masks(n,k):return [i for i in range(1<<n) if i.bit_count()==k]
def pair(n,k):
 a,b=masks(n,k),masks(n,n-k);B=S.zeros(len(a),len(b))
 for i,u in enumerate(a):
  for j,v in enumerate(b):
   if u&v:continue
   B[i,j]=(-1)**sum(1 for x in range(n) for y in range(x) if (u>>x)&1 and (v>>y)&1)
 return S.SparseMatrix(B)
def exterior(A,k):
 n=A.rows;ms=masks(n,k)
 return S.SparseMatrix([[A.extract([r for r in range(n) if u>>r&1],[c for c in range(n) if v>>c&1]).det() if k else S.Integer(1) for v in ms] for u in ms])

def run(a):
 root=Path(a.source);freeze=json.loads(Path(a.freeze).read_text());d=json.loads(Path(a.export).read_text())
 for p,h in freeze['files'].items():ck(hashlib.sha256((root/p).read_bytes()).hexdigest()==h,'frozen current source '+p)
 C,V,G,J,gamma=[cm(d[k]) for k in ['C','V','G','J','Gamma']];pi=[cm(x) for x in d['pi']];rho=[cm(x) for x in d['right']];basis=[cm(x) for x in d['vector_tensors']]
 print('S113 continuation: supplied sum factors, whole image and every residual',flush=True)
 ranks=[]
 for z in d['sums']:
  T=S.zeros(10,12);ss=[S.zeros(16) for _ in range(9)]
  for t in z['terms']:
   x=S.Matrix([S.Rational(q) for q in t['x']]);Y=cm(t['Y']);y=[]
   for i in range(3):
    for j in range(i,3):y.extend(S.expand(Y[i,j]).as_real_imag())
   T+=x*S.Matrix(y).T;b=sum((x[v]*basis[v] for v in range(10)),S.zeros(16))
   for i in range(3):
    for j in range(3):ss[3*i+j]+=Y[i,j]*b
  eq(T,rm(z['T']),'entire real factored sum, not termwise admission');ck(T.rank()==z['rank'] and T.rank()<=len(z['terms']),'exact rank/zero strata of declared copy count');ranks.append(T.rank())
  for s,v in zip(ss,z['coefficients']):eq(s,cm(v),'raw chiral coefficient from actual ten vector tensors')
  raw=coeffraw(ss,C,V,J)
  for r,v in zip(raw,z['raw']):eq(r,cm(v),'whole raw sum before membership/projection')
  E=laws(raw,pi,rho,J,G,gamma);check_laws(E,inventory(z['residuals']),pi,rho);ck(bool(not E)==z['admitted'],'sum admission independently reconstructed')
 ck(ranks==[0,1,2,1,1,0],'empty, rank-one, rank-two, rejected, nonzero cancellation, zero cancellation strata')
 ck(not d['sums'][3]['admitted'] and d['sums'][4]['admitted'],'rejected summand can cancel in declared vector copies')
 for r,s in zip(d['sums'][4]['raw'],d['sums'][1]['raw']):eq(cm(r),cm(s),'nonzero admitted total after rejected-copy cancellation')
 ck(any(cm(x).todok() for x in d['sums'][4]['raw']),'cancellation example not silently zero')
 print('S113 continuation: all transported rejected/exotic/neutral/zero residuals',flush=True)
 previous=[]
 for z in d['roots']:
  coeff=[cm(x) for x in z['coefficients']];raw=coeffraw(coeff,C,V,J)
  for r,x in zip(raw,z['raw']):eq(r,cm(x),'root raw operator from lower coefficients')
  E=laws(raw,pi,rho,J,G,gamma);check_laws(E,inventory(z['residuals']),pi,rho);ck((not E)==z['admitted'],'root admission independently reconstructed');previous.append((raw,E))
 oldG,oldJ,oldgamma,oldpi,oldrho=G,J,gamma,pi,rho;cum=S.eye(32)
 for step in d['arrows']:
  P=cm(step['incoming']);Pi=inv(P);cum=can(P*cum);eq(cm(step['cumulative']),cum,'actual preceding noncommuting physical composition');gg,jj,ga=[cm(step[k]) for k in ['G','J','Gamma']];pp=[cm(x) for x in step['pi']];rr=[cm(x) for x in step['right']]
  eq(gg,Pi.conjugate().T*oldG*Pi,'actual target metric');eq(jj,P*oldJ*Pi.conjugate(),'actual anti-linear J frame');eq(ga,P*oldgamma*Pi,'actual target grading')
  for x,y in zip(pp,oldpi):eq(x,P*y*Pi,'whole left action frame')
  for x,y in zip(rr,oldrho):eq(x,P*y*Pi,'whole right action frame')
  ss=cm(step['spin']);si=inv(ss);vv=inv(gg)*jj*C.T;new=[]
  for i,z in enumerate(step['cases']):
   cc=[can(si.T*cm(x)*si) for x in d['roots'][i]['coefficients']]
   for x,y in zip(cc,z['coefficients']):eq(x,cm(y),'actual cumulative bilinear coefficient congruence')
   raw=coeffraw(cc,C,vv,jj)
   for x,y,before in zip(raw,z['raw'],previous[i][0]):eq(x,cm(y),'transported coefficient/operator square');eq(x,P*before*Pi,'actual step raw covariance')
   E=laws(raw,pp,rr,jj,gg,ga);check_laws(E,inventory(z['residuals']),pp,rr);ck(set(E)==set(previous[i][1]),'invertible transport preserves every rejection slot')
   for k,val in E.items():eq(val,P*previous[i][1][k]*Pi,'full rejection/admission residual covariance')
   ck((not E)==z['admitted']==d['roots'][i]['admitted'],'kernel/rejection preserved, not assumed');new.append((raw,E))
  previous=new;oldG,oldJ,oldgamma,oldpi,oldrho=gg,jj,ga,pp,rr
 print('S113 continuation: every E/N/volume exterior duality and conjugate character',flush=True)
 for z in d['lines']:
  A,B=cm(z['map1']),cm(z['map2']);n=A.rows;G0,G1,G2=[cm(z[k]) for k in ['G','G1','G2']]
  eq(A.conjugate().T*G1*A,G0,'line actual metric first arrow');eq(B.conjugate().T*G2*B,G1,'line actual metric second arrow')
  for k in range(n+1):
   H=pair(n,k);eq(cm(z['pairings'][k]),H,'independent ordered complementary wedge signs');eq(H*H.T,S.eye(H.rows),'perfect duality, not chosen epsilon section');ea,eb=exterior(A,k),exterior(B,k)
   eq(ea,cm(z['exterior1'][k]),'actual source exterior minor map');eq(eb,cm(z['exterior2'][k]),'actual target exterior minor map');eq(exterior(B*A,k),eb*ea,'all-degree source exterior composition')
   eq(ea.T*H*exterior(A,n-k),A.det()*H,'actual det-valued pairing arrow');eq(eb.T*H*exterior(B,n-k),B.det()*H,'second actual det-valued pairing arrow')
  sc(S.conjugate((B*A).det()),S.conjugate(B.det())*S.conjugate(A.det()),'conjugate determinant character, not epsilon invariance')
 sc(cm(d['lines'][2]['map1']).det(),cm(d['lines'][0]['map1']).det()*cm(d['lines'][1]['map1']).det(),'actual det(E+N)=det(E)det(N)')
 U=cm(d['lines'][0]['map1']);j0,j1=[cm(d[k]) for k in ['line_j0','line_j1']];eps=pair(2,1)
 eq(j0,inv(cm(d['lines'][0]['G']))*eps,'source metric-raised alternating tensor');eq(j1,inv(cm(d['line_G1']))*eps,'target metric-raised alternating tensor');eq(j1*U.conjugate(),S.conjugate(U.det())*U*j0,'actual pseudoreality determinant twist')
 for n in [2,3]:
  symbols=S.symbols('u0:'+str(n*n));M=S.Matrix(n,n,symbols)
  for k in range(n+1):eq(exterior(M,k).T*pair(n,k)*exterior(M,n-k),M.det()*pair(n,k),'universal GL'+str(n)+' line duality polynomial')
 ledger=json.loads((root/'docs/audit/session113/SESSION113_TASK_LEDGER.json').read_text());ck([z['id'] for z in ledger['assertions']]==['T'+str(i) for i in range(9333,9513)],'original unfinished IDs retained, not replaced')
 prov=json.loads((root/'docs/audit/session113/SESSION113_INPUT_PROVENANCE.json').read_text());rs={z['input_id']:z for z in prov['rows']}
 for k in ['E01','E02','E05','E06','E07','E09','E13','E14','E15','E16','E17','E18','E19']:ck(rs[k]['primary_class']=='Supplied equipment','equipment not promoted '+k)
 for k in ['D04','D05','D06','D07','D08','D09','D10']:ck(rs[k]['fixed_or_variable']=='unresolved','source physical obligation not closed '+k)
 reg=(root/'groupimp/src/main/java/algebra/concrete/CCDRSession113Operations.java').read_text()
 for op in ['raw-residual-transport-s113','declared-vector-sum-s113','source-line-tensors-s113']:ck(('owner.unary("'+op+'"') in reg,'same-owner discoverable operation '+op)
 ck('FULL_SOURCE_STRUCTURAL_SM' not in reg,'no theorem-success wrapper');ck('PHYSICAL_EXCLUSIVITY' in d['scope'],'explicit unresolved physical scope');ck(counts['private_parent_claims']==0,'private identity/discovery is Java evidence only')
 return dict(status='PASS',counts=counts,claim_scope='New finite transported residuals, supplied vector-sum equations and E/N/volume line tensors only; no physical source theorem',export_sha256=hashlib.sha256(Path(a.export).read_bytes()).hexdigest(),freeze_sha256=hashlib.sha256(Path(a.freeze).read_bytes()).hexdigest())

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--source',required=True);p.add_argument('--freeze',required=True);p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();start=time.time()
 try:r=run(a);code=0
 except Exception as e:r=dict(status='FAIL',error=str(e),traceback=traceback.format_exc(),counts=counts);code=1
 r['elapsed_seconds']=time.time()-start;Path(a.receipt).parent.mkdir(parents=True,exist_ok=True);Path(a.receipt).write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2),flush=True);sys.exit(code)
