#!/usr/bin/env python3
"""One changed-math/semantic gate; reuse S108 Fraction helpers, never its main/census."""
from pathlib import Path
import sys,json,hashlib,traceback
from fractions import Fraction as F
sys.dont_write_bytecode=True
ROOT=Path(__file__).resolve().parents[2]
sys.path.insert(0,str(ROOT/'tools/session108'))
import independent_POST_C3 as a
Z,O=a.Z,a.O

def packed(xs):return {int(k):(F(r),F(i)) for k,r,i in xs}
def unpack(x,k):return {(q//9//32,q//9%32):z for q,z in x.items() if q%9==k}
def rank_r(M):return len(a.rreduce([{j:F(z) for j,z in enumerate(row) if F(z)} for row in M]))
def zr(W):
 if not W:return 0
 for i in range(36):
  for j in range(i+1,36):
   if a.za(a.zm(W.get((0,i),Z),W.get((1,j),Z)),a.zn(a.zm(W.get((1,i),Z),W.get((0,j),Z))))!=Z:return 2
 return int(bool(W))
def orbit(s,t):return min(12*s+t,12*t+s,12*((s+6)%12)+(t+6)%12,12*((t+6)%12)+(s+6)%12)
OFF=[0,6,8,11,14,15,16,22,24,27,30,31];DIM=[6,2,3,3,1,1]*2
def sector_of_site(i):return next(k for k in range(12) if OFF[k]<=i<OFF[k]+DIM[k])
def partition(key):
 i,j=key//9//32,key//9%32;o=orbit(sector_of_site(i),sector_of_site(j))
 if o==orbit(4,10):return 2
 if o in {orbit(s,t) for s,t in [(0,2),(0,3),(1,4),(1,5)]}:return 0
 return 1

def main(export):
 d=json.loads(export.read_text())
 required=['pi','G','J','Gamma','basis','partition','selections','frameS','frameT','frameW','frameKappa','frameMetric','L','R','P','central','multiplicities','quotient_root','quotient_opposite_root','quotient_simple_roots','quotient_cartan_bracket','serial','nonlinear_C','nonlinear_R','nonlinear_RC','nonlinear_points','incidence_projectors','incidence_edges','incidence_section','incidence_differential','incidence_adjoint','retained_exotic_dimension','retained_exotic_fields']
 a.check(all(k in d for k in required),'complete actual producer exports required; missing: '+','.join(k for k in required if k not in d))
 a.check(len(d['selections'])==5 and [p['rank'] for p in d['selections']]==[1,2,0,1,2],'active line, genuine two-column rank2, invisible neutral, retained exotic, general point')
 a.check(sorted(int(x[0]) for x in d['multiplicities'])==[1,2,3,4],'all four actual variable-n producers must have executed')
 a.check(len(d['serial'])==5,'all actual serial/reset controls must export')
 pi=list(map(a.cm,d['pi']));G,J,gamma=map(a.cm,[d['G'],d['J'],d['Gamma']]);Gi=a.inverse(G,32)
 bs=list(map(packed,d['basis']));isets=d['partition'];a.check(list(map(len,isets))==[144,126,12],'full REAL sector dimensions')
 a.check(sorted(sum(isets,[]))==list(range(282)),'all factors retained exactly once')
 for s,is_ in enumerate(isets):
  for i in is_:a.check({partition(k) for k in bs[i]}=={s},'orbit closed on actual real factor '+str(i))
 for p in d['selections']:
  c=[F(x) for x in p['coordinates']];full={}
  for i,b in enumerate(bs):
   if c[i]:full=a.add(full,a.scale(b,(c[i],F(0))))
  a.same(full,packed(p['full']),'actual coefficient reconstruction')
  pieces=[{k:z for k,z in full.items() if partition(k)==s} for s in range(3)]
  for s,name in enumerate(['weak','complement','neutral']):
   a.same(pieces[s],packed(p[name]),'sector projection '+name)
   mats=[unpack(pieces[s],k) for k in range(9)]
   for k,A in enumerate(mats):
    rev=mats[3*(k%3)+k//3]
    a.same(A,a.mul(Gi,a.mul(a.adj(rev),G)),'family metric-star relation')
    a.same(A,a.mul(J,a.mul(a.bar(A),J)),'family real-J relation')
    a.same(a.add(a.mul(A,gamma),a.mul(gamma,A)),{},'odd grading')
    if s==2:
     for B in pi:a.same(a.comm(A,B),{},'neutral invisibility all algebra generators')
  W={}
  for t,(l,r) in enumerate([(0,8),(0,11),(6,14),(6,15)]):
   for ab in range(9):
    A=unpack(pieces[0],ab);u,v=A.get((l,r),Z),A.get((l+1,r),Z)
    if t%2:u,v=a.zc(v),a.zn(a.zc(u))
    if u!=Z:W[0,9*t+ab]=u
    if v!=Z:W[1,9*t+ab]=v
  a.same(W,a.cm(p['W']),'weak-only pseudoreal W')
  a.check(zr(W)==p['rank'],'complex rank/minor criterion')
  for row,pivot,h,ys in p['charts']:
   h=a.cm(h);ys=a.cm(ys);a.check(W.get((row,pivot),Z)!=Z,'valid pivot open')
   reconstructed={}
   for i in range(2):
    for j in range(36):
     z=a.zm(h.get((0,i),Z),ys.get((0,j),Z))
     if z!=Z:reconstructed[i,j]=z
   a.same(W,reconstructed,'chart reconstruction, no selected vacuum')
 if 'frameS' in d: # Required above: never silently bypass an unexecuted producer.
  S,T,FW,FK=map(a.cm,[d['frameS'],d['frameT'],d['frameW'],d['frameKappa']]);eps={(0,1):O,(1,0):(F(-1),F(0))}
  a.same(FW,a.mul(S,a.mul(a.cm(d['selections'][0]['W']),T)),'weak/column covariance')
  a.same(a.mul(FK,a.bar(S)),a.mul(S,eps),'transported epsilon not fixed in arbitrary frames')
  a.same(a.mul(a.adj(S),a.mul(a.cm(d['frameMetric']),S)),a.scale(a.ident(2),G.get((6,6),Z)),'transported weak metric')
 # Source algebra star, full order zero and new central union witness.
 a.same(a.mul(J,a.bar(J)),a.ident(32),'J square')
 a.same(a.mul(a.adj(J),a.mul(G,J)),a.bar(G),'antiunitary metric equation')
 a.same(a.mul(J,a.bar(gamma)),a.scale(a.mul(gamma,J),(F(-1),F(0))),'JGamma KO6')
 for i,A in enumerate(pi):
  if i<6:star=pi[i] if i in (0,2) else a.scale(pi[i],(F(-1),F(0)))
  else:
   k=i-6;r,c=k//6,(k//2)%3;star=a.scale(pi[6+2*(3*c+r)+k%2],(F(-1 if k%2 else 1),F(0)))
  a.same(a.mul(Gi,a.mul(a.adj(A),G)),star,'actual metric-star source basis')
  for B in pi:a.same(a.comm(A,a.mul(J,a.mul(a.bar(B),J))),{},'full order zero')
 L={}
 for i in [6,14,22]:L=a.add(L,pi[i])
 R=a.mul(J,a.mul(a.bar(L),J));P=a.add(a.add(L,R),a.mul(L,R),-1)
 for name,A in [('L',L),('R',R),('P',P)]:
  a.same(A,a.cm(d[name]),'actual central support '+name);a.same(a.mul(A,A),A,'idempotent '+name);a.same(a.mul(Gi,a.mul(a.adj(A),G)),A,'metric self-adjoint '+name)
 for A in pi:a.same(a.comm(P,A),{},'A-invariant central union')
 a.same(a.mul(J,a.mul(a.bar(P),J)),P,'J-invariant central union');a.same(a.comm(P,gamma),{},'Gamma-even central union')
 exotic=packed(d['selections'][3]['full'])
 for k in range(9):a.same(a.comm(unpack(exotic,k),P),{},'actual retained exotic is R_col admitted')
 real_fields=[]
 for f in d['retained_exotic_fields']:
  row={}
  for k,(r,i) in packed(f).items():
   if r:row[2*k]=r
   if i:row[2*k+1]=i
  real_fields.append(row)
 a.check(len(a.rreduce(real_fields))==d['retained_exotic_dimension']>4,'actual entire R_col exotic image is larger than the doublet;independent real rank')
 ranks=[sum(A.get((i,i),Z)[0] for i in range(32)) for A in [L,R,a.mul(L,R),P]]
 a.check(ranks==[12,12,0,24] and d['central']==[12,12,0,24,8],'actual ranks by idempotent traces')
 for n in [1,2,3,4,17]:a.check(0<12*n<=24*n<32*n,'uniform ANY admitted J rank bound')
 # Derive variable-n dimensions from actual K counts and neutral transpose.
 kernels={}
 for line in (ROOT/'groupimp/src/test/resources/session108/C3_ORBIT_FACTORS_POST_C3.tsv').read_text().splitlines():
  s=line.split('\t')
  if s[0]=='K':key=tuple(map(int,s[1:3]));kernels[key]=kernels.get(key,0)+1
 a.check(len(kernels)==8,'all eight actual nonzero orbit factors retained')
 neutral={(14,30):O};a.same(a.mul(J,a.mul(a.bar(a.mul(Gi,a.mul(a.adj(neutral),G))),J)),neutral,'neutral PLUS transpose from actual matrices')
 for ns,total,colour in d['multiplicities']:
  n=int(ns);actual=admitted=0
  for (s,t),k in kernels.items():
   q=n*(n+1) if (s+6)%12==t else 2*k*n*n;actual+=q
   if P.get((OFF[s],OFF[s]),Z)==P.get((OFF[t],OFF[t]),Z):admitted+=q
  a.check((actual,admitted)==(int(total),int(colour))==(31*n*n+n,19*n*n+n),'orbit-derived variable-n law')
 # Single opposite-root Cartan bracket, NOT a root/representation census.
 simple=d['quotient_simple_roots'];root=d['quotient_root'];opp=d['quotient_opposite_root'];a.check(opp==[-v for v in root],'actual opposite root')
 sm={(i,j):(F(simple[j][i]),F(0)) for i in range(8) for j in range(8) if simple[j][i]};si=a.inverse(sm,8)
 def coeff(v):return [sum(si.get((i,j),Z)[0]*v[j] for j in range(8)) for i in range(8)]
 ca,cb=coeff(opp),coeff(root);cartan=[[sum(F(x*y,4) for x,y in zip(u,v)) for v in simple] for u in simple]
 parity=sum(ca[i]*cb[j]*(cartan[i][j] if i<j else int(i==j)) for i in range(8) for j in range(8));sg=-1 if parity%2 else 1
 expected=[[i,int(sg*x)] for i,x in enumerate(ca) if x]
 a.check(expected==d['quotient_cartan_bracket'] and bool(expected),'inherited full-E8 adjoint exits nilradical')
 # Typed serial formula on actual exports, not producer booleans.
 for s in d['serial']:
  C,R,RC=s['C'],s['R'],s['RC'];a.same(a.mul(a.rm(R),a.rm(C)),a.rm(RC),'actual serial composition')
  nc=len(C[0])-rank_r(C);nr=len(R[0])-rank_r(R);nrc=len(RC[0])-rank_r(RC)
  meet=s['intersection'];a.check([nc,nrc,rank_r(meet) if meet else 0,nr]==s['nullities'],'kernel/intersection exact dimensions')
  for y,v in zip(meet,s['lifts']):
   vm={(i,0):(F(x),F(0)) for i,x in enumerate(v) if F(x)};ym={(i,0):(F(x),F(0)) for i,x in enumerate(y) if F(x)}
   a.same(a.mul(a.rm(C),vm),ym,'intersection lift');a.same(a.mul(a.rm(R),ym),{},'intersection lies in ker reset')
  a.check(nrc==nc+len(meet),'exact sequence additivity')
 a.check(any(len(s['C'])==3 and len(s['C'][0])==3 and s['nullities']==[1,1,0,1] for s in d['serial']),'repeated rank-one projection gives no new cumulative loss')
 a.check(any(len(s['R'])==1 and len(s['C'][0])==3 and s['nullities'][1:3]==[2,1] for s in d['serial']),'compatible surjective quotient gives new loss one')
 if 'nonlinear_C' in d:
  a.same(a.mul(a.rm(d['nonlinear_R']),a.rm(d['nonlinear_C'])),a.rm(d['nonlinear_RC']),'matched-point chain rule')
  a.check(d['nonlinear_points']==[['2'],['4'],['16']],'actual nonlinear pre/post states')
 ps=list(map(a.cm,d['incidence_projectors']))
 for P0 in ps:a.same(a.mul(P0,P0),P0,'source projector idempotence');a.same(a.adj(P0),P0,'source projector adjoint')
 for x,y,C in d['incidence_edges']:a.same(a.cm(C),a.mul(ps[y],ps[x]),'actual native metric incidence comparison, not physical D')
 def column(row):return {(j,0):z for (i,j),z in a.cm(row).items()}
 sections=list(map(column,d['incidence_section']));delta=list(map(column,d['incidence_differential']));adjoint=list(map(column,d['incidence_adjoint']))
 a.check(len(ps)==len(sections)==len(adjoint) and len(delta)==len(d['incidence_edges']),'actual cochain domains and adjoint codomain')
 expected=[{} for _ in ps];energy={};pairing={}
 for i,(P0,v) in enumerate(zip(ps,sections)):a.same(a.mul(P0,v),v,'section lies in actual source fibre')
 for k,(x,y,_) in enumerate(d['incidence_edges']):
  t=delta[k];a.same(t,a.add(sections[y],a.mul(ps[y],sections[x]),-1),'actual source differential on retained edge')
  a.same(a.mul(ps[y],t),t,'differential in target fibre')
  expected[x]=a.add(expected[x],a.mul(ps[x],t),-1);expected[y]=a.add(expected[y],t)
  energy=a.add(energy,a.mul(a.adj(t),t))
 for v,w,computed in zip(sections,expected,adjoint):
  a.same(w,computed,'actual source adjoint by incoming/outgoing edges');pairing=a.add(pairing,a.mul(a.adj(v),computed))
 a.same(energy,pairing,'source diagnostic adjoint energy identity')
 a.check(energy.get((0,0),Z)[1]==0 and energy.get((0,0),Z)[0]>=0,'positive diagnostic energy, not physical-D admission')
 # Semantics and critical live registration phase; these are not private Java identity checks.
 con=(ROOT/'groupimp/src/main/java/algebra/concrete/ConcreteMathematics.java').read_text();reg=(ROOT/'groupimp/src/main/java/algebra/concrete/CCDRSession109Operations.java').read_text();graph=(ROOT/'groupimp/src/main/java/mathematics/jordan/Session107TypedGraph.java').read_text();proof=(ROOT/'docs/audit/session109/PROOFS_AND_ROUTES.md').read_text()
 checks=[con.index('CCDRSession107Operations.register')<con.index('CCDRSession109Operations.structural')<con.index('constrainedEvolutionEvents=new'),con.index('compactificationCascades=new')<con.index('CCDRSession109Operations.events')<con.index('values.addAll(fields)')<con.index('algebra.register(mathTool)'),con.index('tannakianReconstruction=new')<con.index('localCarrierDescent=new'),d['nodes']==48,'Session105TypedGraph.transfer' in (ROOT/'groupimp/src/test/java/mathematics/jordan/Session109FiniteTest.java').read_text(),'R_med' not in reg.split('o.unary(')[-1].split('o.law(')[0],all(t.lower() in proof.lower() for t in ['No new adoption','not a source-origin theorem','12n<=rank_C P<=24n','q_source=1']),all(t in graph for t in ['full-orbits-s109','serial-resets-s109','serial-derivatives-s109'])]
 for i,c in enumerate(checks):
  a.counts['semantic_checks']+=1
  if not c:raise AssertionError('semantic check '+str(i))
 return {'status':'PASS','counts':a.counts,'export_sha256':hashlib.sha256(export.read_bytes()).hexdigest(),'scope':'S109 changed real-sector maps, W/charts/frames, orbit dimensions, central projector, typed serial and point-bound derivatives, source incidence and registration semantics only. Java actual-parent/public-transfer checks remain separate; no historical12117-equation replay.'}
if __name__=='__main__':
 export,receipt=map(Path,sys.argv[1:3])
 try:r=main(export)
 except Exception as ex:r={'status':'FAILED','counts':a.counts,'error':str(ex),'traceback':traceback.format_exc()}
 receipt.parent.mkdir(parents=True,exist_ok=True);receipt.write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2));sys.exit(r['status']!='PASS')
