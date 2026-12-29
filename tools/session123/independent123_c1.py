#!/usr/bin/env python3
"""Independent exact full native/scalar action-law and real-completion check.
Reuses only prior standalone arithmetic, BIT Clifford matrices and polynomial
parsing. Previously independently certified native geometry is SHA-bound and
compared in full; NEW action laws, kernels and Fock comparisons are recomputed.
No Java solver or producer verdict is imported. Physical equipment stays input.
"""
import argparse,pathlib,sys,json,hashlib,datetime,copy,itertools,collections
from fractions import Fraction as F
root=pathlib.Path(__file__).resolve().parents[2]
sys.path[:0]=[str(root/'tools'/x) for x in ('session123','session122','session121','session120')]
import independent123 as old
import independent121 as previous
n=old.n;M,Z,mm,eye,dec,inv,rank,kernel=n.M,n.Z,n.mm,n.eye,n.dec,n.inv,n.rank,n.kernel
counts=collections.Counter()
def ck(ok,label):
 counts['assertions']+=1
 if not ok:raise AssertionError(label)
def eq(a,b,label):
 counts['matrix_equalities']+=1;counts['matrix_entries']+=a.r*a.c
 ck(a==b,label+str(((a.r,a.c),(b.r,b.c))))
def same(a,b,label):
 ck((a.r,a.c)==(b.r,b.c) and rank(a)==a.c and rank(b)==b.c and rank(n.cat(a,b))==a.c,label)
def diag(xs):return previous.diag(xs)
def tr(x):return previous.trace(x)
def dense_hom(x,y):
 a=M(x.r*y.r,x.r*y.r)
 for (i,j),z in old.hom(x,y).items():a.d[i][j]=z
 return a
def comm(x,y):return mm(x,y)-mm(y,x)
def join(laws,keys,p):return previous.join(laws,keys,p)
def fieldsum(xs,c,N):
 a=M(N,N)
 for x,z in zip(xs,c):
  if z:a=a+x.scale(z)
 return a
def input_forms(z):
 N=z['n']*z['q'];m=z['m'];D=list(map(dec,z['D']));G=diag(list(map(dec,z['G'])));J=diag(list(map(dec,z['M'])));X=diag(list(map(dec,z['X'])));I,R=dec(z['I']),dec(z['R']);K=dec(z['K']);alpha=Z(*z['alpha'][0]);E=mm(X,previous.kron(I,z['q']));P=mm(E,mm(previous.kron(R,z['q']),inv(X)))
 H=[]
 for d in D:
  b=mm(J.H(),mm(G,d));H.append((b-b.T()).scale(alpha))
 variations=previous.potential_variations(previous.poly(z['V']),m);powers=sorted(set(k for row in variations for d in row for k in d))
 def defects(x,s):
  hs=[];ops=[]
  for b in range(m):
   h=mm(x.T(),H[b+1])+mm(H[b+1],x);d=comm(D[b+1],x)
   for a in range(m):h=h+H[a+1].scale(s.d[a][b]);d=d+D[a+1].scale(s.d[a][b])
   hs+=previous.flat(h);ops+=previous.flat(d)
  return {'odd-base':previous.flat(mm(x.T(),H[0])+mm(H[0],x)),'odd-affine':hs,'scalar-kinetic':previous.flat(mm(s.T(),K)+mm(K,s)),'scalar-potential':[sum((s.d[a][b]*Z(variations[a][b].get(k,F(0))) for a in range(m) for b in range(m)),Z()) for k in powers],'operator-base':previous.flat(comm(D[0],x)),'operator-affine':ops,'real-structure':previous.flat(mm(J,x.C())-mm(x,J)),'pairing':previous.flat(mm(x.H(),G)+mm(G,x)),'profile':previous.flat(mm(eye(N)-P,mm(x,E)))}
 return defects,E

def restriction_expected(action,xs):
 defects,E=input_forms(action);m=action['m'];N=action['n']*action['q'];d=len(xs);p=d+m*m;columns=[]
 for c in range(p):
  x=xs[c] if c<d else M(N,N);s=M(m,m)
  if c>=d:s.d[(c-d)//m][(c-d)%m]=Z(1)
  columns.append(defects(x,s))
 laws={k:previous.trim(previous.cols([c[k] for c in columns],len(columns[0][k]))) for k in previous.STRICT};A=join(laws,previous.ACTION,p);T=join(laws,previous.STRICT,p);B=kernel(T);AB=kernel(A);image=n.image(B.sub(0,d,0,B.c)) if d else M(0,0)
 return dict(laws=laws,A=A,T=T,B=B,AB=AB,image=image,d=d,p=p,m=m,N=N,defects=defects,E=E,xs=xs)
def check_restriction(z,e):
 for k in previous.STRICT:eq(dec(z['laws'][k]),e['laws'][k],'FULL restricted law '+k)
 eq(dec(z['equations']),e['T'],'stacked strict laws');eq(dec(z['action_equations']),e['A'],'stacked action-only laws');same(dec(z['basis']),e['B'],'greatest strict joint kernel');same(dec(z['action_basis']),e['AB'],'greatest action-only joint kernel');same(dec(z['native_image']),e['image'],'existential native projection keeps scalar compensation')
 ck((z['dimension'],z['action_dimension'],z['native_image_dimension'],z['scalar_only_dimension'],z['parameter_dimension'],z['native_dimension'])==(e['B'].c,e['AB'].c,e['image'].c,e['B'].c-e['image'].c,e['p'],e['d']),'complete rank-nullity and scalar-only dimensions')

def native_spin(src,prior):
 ck(src==prior[src['complex']],'unchanged independently certified FULL native source data')
 g=dec(src['ray']);return [n.lin(n.SP,n.column(g,a)) for a in range(g.c)]
def bridge_expected(z,prior):
 src=z['source'];spin=native_spin(src,prior);action=z['action'];U=dec(z['coefficient_to_spin']);q=U.r;r=src['seed_rank'];N=action['n']*q;I=dec(action['I']);F=list(map(dec,action['X']));ph=dec(src['phases']);W=dec(src['span']);WR=dec(src['span_retraction']);ui=inv(U);hs=[];ls=[]
 ck(U.c==q==16 and rank(U)==q,'actual full invertible coefficient identification')
 # I itself follows uniquely from native label coordinates in its pivot span.
 eq(I,mm(WR,dec(src['labels'])).T(),'SAME native profile inclusion rebuilt from labels/span')
 for a,x in enumerate(spin):
  h=[];l=[]
  for v,f in enumerate(F):
   f=mm(f,ui);fi=inv(f);l.append(mm(f,mm(x,fi)));h.append(mm(f,mm(x-eye(q).scale(Z(0,ph.d[v][a].r)),fi)))
  hs.append(diag(h));ls.append(diag(l))
 he=restriction_expected(action,hs);le=restriction_expected(action,ls);phase=M(action['n'],he['p']).put(0,0,ph);expected=kernel(M(le['T'].r+phase.r,he['p']).put(0,0,le['T']).put(le['T'].r,0,phase));same(he['B'],expected,'universal strict Hom=left intersect ALL native phase kernels')
 eq(mm(ph,he['image']),M(ph.r,he['image'].c),'local invertible J forces every ray phase zero')
 # Build the ENTIRE profile coefficient identification, not one sample square.
 embed=M(N,q*r)
 for i,j in itertools.product(range(q),range(r)):
  c=M(q,r);c.d[i][j]=Z(1);raw=mm(mm(ui,c),I.T());f=M(q,len(F))
  for v,t in enumerate(F):f.put(0,v,mm(t,n.column(raw,v)))
  for v in range(len(F)):
   for k in range(q):embed.d[v*q+k][i*r+j]=f.d[k][v]
 ck(rank(embed)==q*r,'complete coefficient injection, no field deletion')
 for a,x in enumerate(spin):
  eq(mm(hs[a],embed),mm(embed,dense_hom(x,mm(WR,mm(x,W)))),'FULL elementary native Hom/profile square');eq(mm(ls[a],embed),mm(embed,dense_hom(x,M(r,r))),'FULL elementary left/profile square')
 c=dec(z['C']);f=dec(z['included']);flat=mm(embed,M(q*r,1,[[c.d[i][j]] for i in range(q) for j in range(r)]));eq(f,M(q,len(F),[[flat.d[v*q+i][0] for v in range(len(F))] for i in range(q)]),'actual included coefficient probe')
 volume=eye(16)
 for a in range(0,10,2):volume=mm(volume,n.SP[n.PAIRS.index((a,a+1))])
 cd=[]
 for t,m in zip(F,map(dec,action['M'])):
  f=mm(t,ui);zv=mm(f,mm(volume,inv(f)));defect=mm(m,zv.C())-mm(zv,m);ck(rank(defect)==q,'primitive center obstructs ANY invertible local J');cd.append(defect)
 return dict(hom=he,left=le,hs=hs,ls=ls,phase=phase,expected=expected,cd=cd,source=src)
def check_bridge(z,e):
 ck(z['source']==e['source'],'native source changed');check_restriction(z['hom'],e['hom']);check_restriction(z['left'],e['left']);eq(dec(z['phase_equations']),e['phase'],'all phase equations');same(dec(z['expected_hom_kernel']),e['expected'],'independently intersected kernel');ck(len(z['hom_fields'])==len(e['hs']) and len(z['left_fields'])==len(e['ls']),'complete native representation lists')
 for actual,expected in zip(z['hom_fields'],e['hs']):eq(dec(actual),expected,'actual full conjugation field generator')
 for actual,expected in zip(z['left_fields'],e['ls']):eq(dec(actual),expected,'actual full left field generator')
 ck(len(z['left_center_J_defects'])==len(e['cd']),'every local J center defect')
 for actual,expected in zip(z['left_center_J_defects'],e['cd']):eq(dec(actual),expected,'exact full-rank global center J defect')

def completion_expected(z,prior):
 xs=native_spin(z['source'],prior);q=16;J=M(32,32);K=M(32,32)
 for i in range(q):J.d[i][q+i]=J.d[q+i][i]=Z(1);K.d[i][q+i]=Z(1);K.d[q+i][i]=Z(-1)
 charge=eye(32)
 for j in range(5):charge=mm(charge,n.GA[j])
 P=M(32,32)
 for j,k in enumerate(n.EVEN):P.d[k][j]=Z(1);P.put(0,q+j,n.column(charge,k))
 eq(mm(P.H(),P),eye(32),'native full Fock comparison is unitary');eq(mm(charge,P.C()),mm(P,J),'native particle-hole involution compared, not another 32 by dimension')
 direct=lambda a:diag([a,a.C()])
 for k,(a,b) in enumerate(n.PAIRS):eq(mm(mm(n.GA[a],n.GA[b]),P),mm(P,direct(n.SP[k])),'all45 native Spin/Fock comparison squares')
 actions=[direct(x) for x in xs]
 for x in actions:
  eq(mm(J,x.C()),mm(x,J),'real J action');eq(mm(K,x.C()),mm(x,K),'quaternionic J action');eq(mm(x.T(),K)+mm(K,x),M(32,32),'full invariant alternating form')
 eq(mm(J,J.C()),eye(32),'real square+1');eq(mm(K,K.C()),eye(32).scale(Z(-1)),'quaternionic square-1')
 volume=eye(16)
 for a in range(0,10,2):volume=mm(volume,n.SP[n.PAIRS.index((a,a+1))])
 return dict(J=J,K=K,P=P,charge=charge,actions=actions,volume=direct(volume),N=q*z['source']['seed_rank'],source=z['source'])
def check_completion(z,e):
 ck(z['source']==e['source'],'completion source');ck((z['original_dimension'],z['completed_dimension'],z['extra_dimension'])==(e['N'],2*e['N'],e['N']),'computed sharp dimension bound; universal lower-bound proof separate')
 for key,k in [('J_plus','J'),('J_minus','K'),('odd_pairing','K'),('fock_identification','P'),('native_charge_conjugation','charge'),('volume','volume')]:eq(dec(z[key]),e[k],'exact auxiliary/Fock '+key)
 ck(len(z['spin_actions'])==len(e['actions']),'all native completion generators')
 for a,x in zip(z['spin_actions'],e['actions']):eq(dec(a),x,'actual factored conjugate representation')
def bump(a):
 ck(a['rows'] and a['columns'],'nonempty mutation target');old=dec(a).d[0][0]+Z(1);a['entries']=[e for e in a['entries'] if e[:2]!=[0,0]]+[[0,0,str(old.r),str(old.i)]]
def wreck_kernel(a):
 a['entries']=[]
 if a['columns']==0:a['columns']=1;a['entries']=[[0,0,'1','0']]
def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);args=p.parse_args();ep=pathlib.Path(args.export);data=json.loads(ep.read_text());priorpath=root/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';v=json.loads((root/'docs/audit/session123/VERIFICATION.json').read_text());ck(hashlib.sha256(priorpath.read_bytes()).hexdigest()==v['accepted_independent_native']['receipt']['export_sha256'],'prior independently verified geometry SHA256 pin');prior={x['source']['complex']:x['source'] for x in json.loads(priorpath.read_text())['configurations']}
 be=[];ce=[]
 for z in data['bridges']:print('S123C1 bridge',z['label'],flush=True);e=bridge_expected(z,prior);check_bridge(z,e);be.append(e)
 for z in data['completions']:print('S123C1 Fock completion',z['source']['complex'],flush=True);e=completion_expected(z,prior);check_completion(z,e);ce.append(e)
 controls=[]
 for z in data['restricted_controls']:
  previous.reconstruct(z['full']);e=restriction_expected(z['full'],list(map(dec,z['candidate_fields'])));check_restriction(z['restricted'],e);ck(e['m']==2 and e['B'].c>0 and any(e['B'].d[i][j] for i in range(e['d'],e['p']) for j in range(e['B'].c)),'positive scalar compensation, not inert-scalar restriction');controls.append(e)
 ck(len(be)==4 and len(ce)==16 and len(controls)==1,'all declared actual bridge/completion/control cases')
 positive=dict(counts);negative=[]
 def reject(label,z,change,check):
  x=copy.deepcopy(z);change(x)
  try:check(x)
  except (AssertionError,IndexError,KeyError,ValueError):negative.append(label);return
  raise AssertionError('corruption survived: '+label)
 b=data['bridges'][0];c=data['completions'][0]
 reject('wrong_Hom_generator',b,lambda x:bump(x['hom_fields'][0]),lambda x:check_bridge(x,be[0]))
 reject('wrong_left_generator',b,lambda x:bump(x['left_fields'][0]),lambda x:check_bridge(x,be[0]))
 reject('missing_J_law',b,lambda x:x['hom']['laws'].pop('real-structure'),lambda x:check_bridge(x,be[0]))
 reject('wrong_J_equations',b,lambda x:bump(x['hom']['laws']['real-structure']),lambda x:check_bridge(x,be[0]))
 reject('wrong_Hom_kernel',b,lambda x:wreck_kernel(x['hom']['basis']),lambda x:check_bridge(x,be[0]))
 reject('wrong_action_kernel',b,lambda x:wreck_kernel(x['hom']['action_basis']),lambda x:check_bridge(x,be[0]))
 reject('wrong_point_intersection',b,lambda x:wreck_kernel(x['expected_hom_kernel']),lambda x:check_bridge(x,be[0]))
 reject('hide_global_J_obstruction',b,lambda x:x['left_center_J_defects'][0].update(entries=[]),lambda x:check_bridge(x,be[0]))
 reject('fake_no_extra_completion',c,lambda x:x.update(extra_dimension=0),lambda x:check_completion(x,ce[0]))
 reject('wrong_real_square_matrix',c,lambda x:bump(x['J_plus']),lambda x:check_completion(x,ce[0]))
 reject('dimension_only_Fock_identification',c,lambda x:bump(x['fock_identification']),lambda x:check_completion(x,ce[0]))
 reject('wrong_native_charge_conjugation',c,lambda x:bump(x['native_charge_conjugation']),lambda x:check_completion(x,ce[0]))
 rebase=copy.deepcopy(data['restricted_controls'][0]['restricted'])
 for entry in rebase['basis']['entries']:
  if entry[1]==0:entry[2]=str(2*F(entry[2]));entry[3]=str(2*F(entry[3]))
 check_restriction(rebase,controls[0])
 out={'status':'PASS','scope':data['scope'],'bridge_cases':len(be),'native_Fock_completions':len(ce),'full_native_Fock_generator_squares_per_completion':45,'scalar_compensation_controls':len(controls),'corruption_controls_rejected':negative,'legitimate_basis_changes_accepted':1,'positive_counts':positive,'previous_S121_control_counts':dict(previous.counts),'prior_native_geometry_reuse':'Exact SHA-bound equality to previously independently verified complete source objects, not a fresh source-isotropy re-solve','prior_native_export_sha256':hashlib.sha256(priorpath.read_bytes()).hexdigest(),'export_sha256':hashlib.sha256(ep.read_bytes()).hexdigest(),'universal_proof':'docs/audit/session123/continuation1/DERIVATION.md','utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'dimensions':[{'label':z['label'],'Hom_strict':z['hom']['dimension'],'left_strict':z['left']['dimension'],'Hom_native':z['hom']['native_image_dimension'],'left_native':z['left']['native_image_dimension']} for z in data['bridges']]};pathlib.Path(args.receipt).write_text(json.dumps(out,indent=2)+'\n');print(json.dumps(out,indent=2))
if __name__=='__main__':main()
