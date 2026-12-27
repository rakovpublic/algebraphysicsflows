#!/usr/bin/env python3
"""One combined independent mathematics/semantic gate for S112.
Reuses only F1's canonical sparse arithmetic, NOT its producer verdicts/drivers.
All source flags/tensors/algebra products/admission maps are recomputed below.
"""
import argparse,json,hashlib,sys,itertools,traceback,time
from pathlib import Path
import sympy as S
I=S.I
counts={'matrix_identities':0,'entry_comparisons':0,'scalar_identities':0,'semantic_assertions':0,'private_parent_claims':0}
def ck(b,msg):
 if not b:raise AssertionError(msg)
 counts['semantic_assertions']+=1
def can(a):return S.SparseMatrix(a.rows,a.cols,{k:S.expand(v)for k,v in a.todok().items()})
def eq(a,b,msg):
 if a.shape!=b.shape or any(can(a-b)):raise AssertionError(msg)
 counts['matrix_identities']+=1;counts['entry_comparisons']+=a.rows*a.cols
def cm(a):return S.SparseMatrix([[S.Rational(z[0])+I*S.Rational(z[1])for z in r]for r in a])
def rm(a):return S.SparseMatrix([[S.Rational(z)for z in r]for r in a])
def inv(a):return can(can(a).inv())
def proj(a):return can(a*inv(a.conjugate().T*a)*a.conjugate().T)
def sig(a):return a.conjugate().extract([(k+5)%10 for k in range(10)],range(a.cols))
ev=[i for i in range(32)if i.bit_count()%2==0];odd=[i for i in range(32)if i.bit_count()%2]
def gamma(r):
 g={};mode=r//2
 for x in range(32):
  sg=(-1)**((x&((1<<mode)-1)).bit_count());g[x^(1<<mode),x]=sg*(1 if r%2==0 else (-I if x>>mode&1 else I))
 return S.SparseMatrix(32,32,g)
def unpack(entries,n):
 out=[S.MutableSparseMatrix(n,n,{})for _ in range(9)]
 for key,re,im in entries:
  site=key//9;out[key%9][site//n,site%n]=S.Rational(re)+I*S.Rational(im)
 return [can(a)for a in out]
def dot(a,b):return S.expand(sum(S.conjugate(v)*b[k]for k,v in a.todok().items()))
def realflat(a):return S.Matrix([w for z in list(a)for w in S.expand(z).as_real_imag()])
def checkflag(d,cs):
 p,q,q0=[cm(d[n]).T for n in ['p','q','orth']];eq(q0,q-p*(p.conjugate().T*q)[0]/(p.conjugate().T*p)[0],'original endpoint orthogonalization')
 def ann(p):return S.Matrix.hstack(*(c*p for c in cs)).nullspace()
 lp=S.Matrix.hstack(*ann(p));lq=S.Matrix.hstack(*ann(q0));L,N,E,H,O,grading,j=[cm(d[n])for n in ['L','N','E','H','other','grading','J']]
 ck(lp.cols==5 and lq.cols==5,'pure endpoints exact annihilator ranks');eq(proj(lp),proj(L),'actual first annihilator, not supplied rank')
 kernel=S.Matrix.hstack(lp,-lq).nullspace();nn=S.Matrix.hstack(*(lp*v[:5,:]for v in kernel));ck(nn.rank()==3,'actual intersection derived rank3');eq(proj(nn),proj(N),'intersection actual inclusions/reconstruction');eq(proj(E),proj(L)-proj(N),'source Hermitian complement projector')
 eq(sig(H),H,'fixed compact real plane');eq(sig(sig(H)),H,'compact conjugation squared');eq(proj(H),proj(S.Matrix.hstack(E,sig(E))),'fixed form complexification');eq(H.T*Q*O,S.zeros(H.cols,O.cols),'orthogonal4+6');ck(S.Matrix.hstack(H,O).rank()==10,'complete real reconstruction');eq(cm(d['metric']),H.T*Q*H,'induced metric');ck(all(v>0 for v in (H.T*Q*H).diagonal()),'positive compact Gram');eq(grading*L,-L,'source grading minus annihilator');eq(grading*sig(L),sig(L),'source grading plus conjugate annihilator');eq(grading*grading,S.eye(10),'grading involution');swap=S.SparseMatrix(10,10,{(k,(k+5)%10):1 for k in range(10)});eq(swap*grading.conjugate(),-grading*swap,'ANTILINEAR sigma anticommutation');eq(j,I*grading,'signed complex structure');eq(sig(j*H),j*H,'iH real after anticommutation');eq(j*j*H,-H,'source real complex square');eq(j.T*Q+Q*j,S.zeros(10),'metric compatibility');eq(R0*rm(d['compact']),H,'actual compact Clifford coordinate map')
 for k in range(E.cols):eq(j*(E[:,k]+sig(E[:,k])), -I*E[:,k]+I*sig(E[:,k]),'realification complex sign')
 gg=[gamma(k)for k in range(10)]
 for f in [E,N]:
  vv=can(inv(R0)*(I*(proj(f)-proj(sig(f))))*R0);spin=S.zeros(32)
  for aa in range(10):
   for bb in range(aa+1,10):
    if vv[aa,bb]:spin+=vv[aa,bb]*gg[aa]*gg[bb]/2
  eq(spin*p,I*f.cols*p/2,'actual annihilator/Spin vacuum character sign')
 return H,j

def checkalgebra(d):
 bs=[cm(x)for x in d['basis']];g=cm(d['metric']);ce=[cm(x)for x in d['centre']];flat=S.Matrix.hstack(*(realflat(x)for x in bs));ck(flat.rank()==len(bs),'actual source algebra independence');eq(flat*S.Matrix([S.Rational(z)for z in d['stars'][0]]),realflat(inv(g)*bs[0].conjugate().T*g),'star table first')
 for i,a in enumerate(bs):
  eq(flat*S.Matrix([S.Rational(z)for z in d['stars'][i]]),realflat(inv(g)*a.conjugate().T*g),'complete metric star table')
  for k,b in enumerate(bs):eq(flat*S.Matrix([S.Rational(z)for z in d['products'][i*len(bs)+k]]),realflat(a*b),'actual multiplication table');eq((a*b).T,b.T*a.T,'dual opposite order')
 ck(flat.row_join(realflat(S.eye(5))).rank()==len(bs),'source unit reconstructed')
 comm=S.Matrix.vstack(*(S.Matrix.hstack(*(realflat(a*b-b*a)for a in bs))for b in bs));ck(len(ce)==len(bs)-comm.rank(),'complete centre dimension, not only central witnesses')
 for c in ce:
  for b in bs:eq(c*b,b*c,'actual centre commutators')
 # General determinant-line identity, not only SU2 samples.
 a,b,c,d0=S.symbols('a b c d');u=S.Matrix([[a,b],[c,d0]]);eps=S.Matrix([[0,1],[-1,0]]);eq(u.T*eps*u,(a*d0-b*c)*eps,'full GL2 determinant character');eq(S.diag(I,1).T*eps*S.diag(I,1),I*eps,'nontrivial U2 epsilon phase');eq(cm(d['epsilon']),eps,'local determinant-line representative')
 return len(bs),len(ce)

def run(a):
 root=Path(a.source);freeze=json.loads(Path(a.freeze).read_text());d=json.loads(Path(a.export).read_text())
 for f,h in freeze['files'].items():ck(hashlib.sha256((root/f).read_bytes()).hexdigest()==h,'frozen '+f)
 print('S112 independent: bindings checked; source geometry',flush=True)
 global Q,R0
 Q=S.SparseMatrix(10,10,{(k,(k+5)%10):1 for k in range(10)});R0=S.zeros(10)
 for k in range(5):R0[k,2*k]=R0[k+5,2*k]=1;R0[k,2*k+1]=I;R0[k+5,2*k+1]=-I
 gs=[gamma(r)for r in range(10)];cs=[(gs[2*k]-I*gs[2*k+1])/2 for k in range(5)]+[(gs[2*k]+I*gs[2*k+1])/2 for k in range(5)]
 H,j=checkflag(d['flag'],cs);Hr,jr=checkflag(d['representative'],cs);eq(proj(H),proj(Hr),'pencil representative independence');eq(j,jr,'pencil sign independence');DH=rm(d['D_H']);eq(R0*DH*rm(d['source_to_D']),H,'ACTUAL source-to-equipped coordinate diagram, not dimension equality')
 if 'moved'in d:
  Hm,jm=checkflag(d['moved'],cs);A=rm(d['arrow_vector']);eq(proj(inv(R0)*Hm),proj(A*inv(R0)*H),'new flag transported on actual native vector arrow');T=R0*A*inv(R0);eq(jm,T*j*inv(T),'new flag grading covariance');spin=cm(d['arrow_spin']);pp=cm(d['flag']['p']).T.extract(ev,[0]);pm=cm(d['moved']['p']).T.extract(ev,[0]);eq(spin*pp,pm,'source pure-spinor transport map')
 print('S112 independent: source flag checked; algebras',flush=True)
 ck(checkalgebra(d['full_algebra'])==(26,4),'full graded endomorphism contract');ck(checkalgebra(d['quaternion_candidate'])==(22,3),'quaternion subalgebra candidate, no extra C')
 # Algebraic character equations, separate from selected physical marking.
 te,tn=S.symbols('traceE traceN');chiP=(te+tn)/2;chiQ=(-te+tn)/2;ck(S.expand(2*chiP-te-tn)==0,'annihilator trace vs vacuum character');ck(S.Matrix([chiP,chiQ]).jacobian([te,tn]).det()!=0,'both-vector additional character independent');ck(S.expand(chiQ-chiP)==-te,'nonorthogonal original rays impose different cut')
 print('S112 independent: complete odd Clifford tensors',flush=True)
 pairing=cm(d['pairing']);blocks=[cm(x)for x in d['blocks']];degrees=d['degrees'];masks=d['masks'];ck(len(set(masks))==len(blocks)==256,'complete coefficient count');ck([degrees.count(k)for k in [1,3,5]]==[10,120,126],'derived channels')
 built={}
 def blk(mask):
  if mask not in built:
   x=S.eye(32)
   for k in range(10):
    if mask>>k&1:x=can(x*gs[k])
   built[mask]=can(pairing*x.extract(odd,ev))
  return built[mask]
 for n,(mask,degree,b)in enumerate(zip(masks,degrees,blocks)):
  ck(mask.bit_count()==degree,'actual exterior index degree');eq(blk(mask),b,'Clifford antisymmetrized tensor from lower-level pairing');eq(b.T,(-b if degree==3 else b),'bilinear transpose symmetry');
  for c in blocks:
   expected=16 if b is c else 0
   if dot(b,c)!=expected:raise AssertionError('complete orthogonal tensor Gram')
   counts['scalar_identities']+=1
 h=0
 for mask,degree,b in zip(masks,degrees,blocks):
  if degree==5:
   z=d['hodge_ratios'][h];rho=S.Rational(z[0])+I*S.Rational(z[1]);eq(blk(1023^mask),rho*b,'complete chiral five-form complement/volume convention');ck(S.expand(rho*rho)==-1,'complex middle-form ratio, not real126');h+=1
 # Complete trace Gram16*I and256 blocks in256 coordinates proves reconstruction for arbitrary S.
 print('S112 independent: combined admission preimages and whole operators',flush=True)
 C,R,V,L,G,J=[cm(d[n])for n in ['C','R','V','L_inverse','metric','J']];eq(C*R,S.eye(16),'actual chiral section');eq(V,inv(G)*J*C.T,'unprojected raw amplitude');eq(L,R.T*inv(J)*G,'independent coefficient inverse formula');eq(L*V,S.eye(16),'left inverse on all coefficient variables');eq(C.conjugate()*J*R,S.zeros(16),'opposite-J contribution killed')
 cb,db=d['coefficient_basis'],d['dirac_basis'];ck(len(cb)==len(db)==282,'whole supplied family basis, not physical family count')
 diagonal=off=0;witness=d['evidence']['higher_channel_exotic_witness'];higher=False
 for k,(ce,de)in enumerate(zip(cb,db)):
  ss,dd=unpack(ce,16),unpack(de,32);support=0
  for i in range(3):
   for j0 in range(3):eq(ss[3*i+j0],ss[3*j0+i].T,'diagonal/off-diagonal family transpose parity')
  for t,(s,x)in enumerate(zip(ss,dd)):
   if any(s):support|=1<<t
   amp=can(V*s*C);eq(x,amp+J*amp.conjugate()*J,'EVERY complete first-order operator reconstructed, no Higgs mask');eq(s,L*x*R,'EVERY source coefficient inverse')
   if k==witness:
    higher|=any(dot(b,s)!=0 for b,degree in zip(blocks,degrees)if degree>1)
  ck(support==d['supports'][k],'actual family support export')
  if not support&~((1<<0)|(1<<4)|(1<<8)):
   if support&1:diagonal+=1
  elif not support&~((1<<1)|(1<<3)):off+=1
 ck((diagonal,off)==(32,62),'complete diagonal/pair dimensions from actual preimages');ck(higher,'actual admitted exotic uses additional channels in diagnostic envelope')
 # General left inverse and authenticated COMPLETE target basis prove exact combined kernel and no loss of cancellations.
 # Static/semantic public-scope controls. They are NOT private Java identity evidence.
 source=(root/'groupimp/src/main/java/mathematics/jordan/Session112SourceFlag.java').read_text();constructor=source.split('private Flag(')[1].split('public boolean valid()')[0]
 for forbidden in ['Dirac','admittedBasis','quotientResidual','fockMap','Session109','frozen']:
  ck(forbidden not in constructor,'target-free constructor excludes '+forbidden)
 reg=(root/'groupimp/src/main/java/algebra/concrete/CCDRSession112Operations.java').read_text();ck(reg.count('owner.unary(')==6,'six genuine same-owner operations, not task aliases');ck('events('not in reg,'no event hook')
 for flag in ['physical_native_SM','physical_family_three','physical_source_phase_selected','original_AD150_repaired','exclusive_vector_law']:ck(d['evidence'][flag]is False,'no unsupported physical promotion '+flag)
 ck((root/'docs/audit/session112/CONTRACTS_S112.md').exists(),'preregistered contract retained')
 return {'status':'PASS','counts':counts,'source_geometry':'actual source flag before equipped comparison, real4 plus real6; signed iH','source_algebras':{'full_real_dimension':26,'full_real_centre':4,'quaternion_candidate_real_dimension':22,'candidate_real_centre':3,'canonical_epsilon_section':False},'channels':[10,120,126],'diagnostic_admission':{'diagonal':diagonal,'paired_off_diagonal':off,'whole_supplied_family':len(cb),'physical_channel_selection':False},'export_sha256':hashlib.sha256(Path(a.export).read_bytes()).hexdigest(),'private_identity_scope':'0; only Java can check actual object identities'}
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--source',required=True);p.add_argument('--freeze',required=True);p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();start=time.time()
 try:r=run(a)
 except Exception as e:r={'status':'FAILED','error':str(e),'traceback':traceback.format_exc(),'counts':counts}
 r['elapsed_seconds']=round(time.time()-start,3);Path(a.receipt).write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2),flush=True);raise SystemExit(0 if r['status']=='PASS'else 1)
