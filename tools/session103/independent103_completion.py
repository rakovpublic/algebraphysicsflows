#!/usr/bin/env python3
"""One consolidated continuation gate, including the original raw gate, never a Java verdict replay."""
import importlib.util,json,sys,time
from pathlib import Path
from fractions import Fraction as Q
from itertools import combinations,product
spec=importlib.util.spec_from_file_location('s103raw',Path(__file__).with_name('independent103.py'));d=importlib.util.module_from_spec(spec);spec.loader.exec_module(d)
check=d.check
Z=({},{});ONE=({0:Q(1)},{})
def za(a,b):return(d.add(a[0],b[0]),d.add(a[1],b[1]))
def zn(a):return(d.neg(a[0]),d.neg(a[1]))
def zs(a,b):return za(a,zn(b))
def zm(a,b):return(d.sub(d.mul(a[0],b[0]),d.mul(a[1],b[1])),d.add(d.mul(a[0],b[1]),d.mul(a[1],b[0])))
def conj(a):return(a[0],d.neg(a[1]))
def dense(A):return [[({m:Q(z[0]) for m,z in enumerate(v) if Q(z[0])},{m:Q(z[1]) for m,z in enumerate(v) if Q(z[1])}) for v in row] for row in A]
def scalar(v):return({m:Q(z[0]) for m,z in enumerate(v) if Q(z[0])},{m:Q(z[1]) for m,z in enumerate(v) if Q(z[1])})
def sp(A):
 B=[[Z for _ in range(A['columns'])] for _ in range(A['rows'])]
 for i,j,c in A['entries']:B[i][j]=({m:Q(re) for m,re,im in c if Q(re)},{m:Q(im) for m,re,im in c if Q(im)})
 return B
def mm(A,B):
 C=[[Z for _ in B[0]] for _ in A]
 for i,row in enumerate(A):
  for k,x in enumerate(row):
   if x!=Z:
    for j,y in enumerate(B[k]):
     if y!=Z:C[i][j]=za(C[i][j],zm(x,y))
 return C
def adj(A):return [[conj(x) for x in row] for row in zip(*A)]
def add(A,B):return[[za(x,y) for x,y in zip(r,s)] for r,s in zip(A,B)]
def neg(A):return[[zn(x) for x in r] for r in A]
def scale(A,z):return[[zm(x,z) for x in r] for r in A]
def eye(n):return[[ONE if i==j else Z for j in range(n)] for i in range(n)]
def trace(A):
 z=Z
 for i in range(len(A)):z=za(z,A[i][i])
 return z
def real(A):
 if any(z[1] for row in A for z in row):raise AssertionError('real subfield required')
 return [[z[0] for z in row] for row in A]
def zflat(A):return[x[0] for row in A for x in row]+[x[1] for row in A for x in row]
def spin(c,j,raw):
 block=next(b for b in j['finite_image_simple_modules'] if b['root_simple_dimension']==4);gamma=[dense(A) for A in block['clifford_generator_images']];blades={}
 for mask in range(16):
  A=eye(4)
  for k in range(4):
   if mask&(1<<k):A=mm(A,gamma[k])
  blades[mask]=A
 check('explicit lifts cover all raw free generators',len(c['spin_lifts'])==len(raw['components'][0]['holonomies']))
 for x in c['spin_lifts']:
  U=dense(x['unnormalized_spinor_matrix']);R=dense(x['reversion_matrix']);s=scalar(x['norm_squared']);H=dense(x['vector_action']);i=x['cycle_index'];rawH=real(sp(raw['components'][0]['holonomies'][i]));expected=[row[1:] for row in rawH[1:]]
  check('lift covers the actual raw loop matrix',real(H)==expected and x['cycle_edge']==raw['components'][0]['cycle_edges'][i])
  check('lift exact algebraic reversion normalization',s!=Z and not s[1] and mm(U,R)==scale(eye(4),s) and adj(U)==R)
  rebuilt=scale(eye(4),Z);norm=Z
  for mask,co in zip(x['even_blade_masks'],x['real_clifford_coefficients']):
   z=scalar(co);check('Clifford lift coefficients in real subfield',not z[1]);rebuilt=add(rebuilt,scale(blades[mask],z));norm=za(norm,zm(z,z))
  check('explicit even Clifford coordinates and positive sum-of-squares witness',rebuilt==U and norm==s)
  for k in range(4):
   target=scale(eye(4),Z)
   for t in range(4):target=add(target,scale(gamma[t],H[t][k]))
   check('actual lifted Clifford vector covariance',mm(U,gamma[k])==mm(target,U))
  check('coordinate lift signs not physical selection',x['source_preferred_sign'] is False)
def lies(c):
 for key in ['root_unit_lie','parallel_lie','root_derivation_lie','quadratic_spin_lie']:
  a=c[key];B=[dense(x) for x in a['basis']];n=len(B);E=d.Echelon()
  for b in B:E.add(zflat(b))
  check('actual compact Lie basis independent '+key,len(E)==n)
  constants={}
  for i,j,k,v in a['structure_constants']:constants.setdefault((i,j),{})[k]=Q(v)
  equations=d.Echelon();derived=d.Echelon()
  for i in range(n):
   for j in range(n):
    rhs=scale(B[0],Z)
    for k,v in constants.get((i,j),{}).items():rhs=add(rhs,scale(B[k],({0:v},{})))
    check('actual matrix bracket equals exported structure constants',rhs==add(mm(B[i],B[j]),neg(mm(B[j],B[i]))))
    derived.add([{0:constants.get((i,j),{}).get(k,Q(0))} if constants.get((i,j),{}).get(k,Q(0)) else {} for k in range(n)])
  for j in range(n):
   for k in range(n):equations.add([{0:constants.get((i,j),{}).get(k,Q(0))} if constants.get((i,j),{}).get(k,Q(0)) else {} for i in range(n)])
  check('independent derived and centre ranks',len(derived)==a['derived_dimension'] and n-len(equations)==a['centre_dimension'])
  for i,j,k in combinations(range(n),3):
   acc={}
   for x,y,z in [(i,j,k),(j,k,i),(k,i,j)]:
    for t,v in constants.get((x,y),{}).items():
     for u,w in constants.get((t,z),{}).items():acc[u]=acc.get(u,Q(0))+v*w
   if any(acc.values()):raise AssertionError('independent Jacobi')
  check('independent exhaustive Jacobi '+key,True)
def modules(c,raw):
 edges={tuple(e['edge']):e for e in raw['edges'] if e['defined']};oc=c['occurrences'];addresses=[tuple(x['address']) for x in oc]
 q=json.loads((d.INPUT/'q-equalisers.json').read_text())['certificate'];native={tuple(x['address']) for x in q['rows']}
 check('all source occurrences,including15:0',set(addresses)==native and len(addresses)==len(native) and any(x[:2]==(15,0) for x in addresses))
 counts={}
 for x in oc:counts[x['global_vertex']]=counts.get(x['global_vertex'],0)+1
 check('all exact identity-overlap pairs exported',len(c['identity_overlaps'])==sum(n*(n-1)//2 for n in counts.values()))
 for b in c['module_classes']:
  vs={x['vertex']:x for x in b['vertices']}
  for x in vs.values():
   B=dense(x['simple_embedding']);L=dense(x['simple_left_inverse']);P=dense(x['isotypic_projector'])
   check('actual simple embedding left inverse',mm(L,B)==eye(b['n']))
   check('isotypic projector contains simple model',mm(P,B)==B and mm(P,P)==P)
  for a in b['arrows']:
   u,v=a['edge'];T=sp(edges[(u,v)]['forward']);A=dense(a['simple_action']);Ai=dense(a['inverse']);Bx=dense(vs[u]['simple_embedding']);By=dense(vs[v]['simple_embedding'])
   check('all actual simple descent squares',mm(T,Bx)==mm(By,A) and mm(A,Ai)==eye(b['n']))
  root=b['root'];G=sp(raw['fibres'][root]['gram']);central=dense(vs[root]['isotypic_projector'])
  for key,number in [('root_unit_torus_projectors',b['n']),('parallel_torus_projectors',b['m'])]:
   projectors=[dense(P) for P in b[key]];total=scale(central,Z)
   check('actual torus projector count',len(projectors)==number)
   for i,P in enumerate(projectors):
    check('actual Hermitian periodic-torus projector',mm(P,P)==P and mm(adj(P),G)==mm(G,P) and P!=scale(P,Z))
    for Qp in projectors[:i]:check('orthogonal actual torus characters',mm(P,Qp)==scale(P,Z))
    total=add(total,P)
   check('actual torus resolves native central block',total==central)
def fock(c,raw):
 edges={tuple(e['edge']):e for e in raw['edges']};grade_dims=[]
 for e in c['fock_edges']:
  rawedge=edges[tuple(e['edge'])]
  if not rawedge['defined']:check('no singular Fock identity fill',e['Fock_arrow'] is None);continue
  T=real(sp(rawedge['forward']));Ti=real(sp(rawedge['reverse']))
  for grade in e['exterior_grades']:
   k=grade['degree'];subsets=list(combinations(range(5),k));W=[[d.det([[T[i][j] for j in cols] for i in rows]) if k else d.ONE for cols in subsets] for rows in subsets];actual=real(sp(grade['matrix']));inverse=real(sp(grade['inverse']))
   check('every Fock grade independently recomputed from raw minors',actual==W and d.mm(actual,inverse)==d.eye(len(subsets)))
  check('Fock even/odd dimensions and parity',sum(len(list(combinations(range(5),k))) for k in [0,2,4])==e['even_dimension']==16 and e['parity_preserved'])
 # independent even exterior kernel identity: all pair products=1 implies a common sign in dimension>=3
 good=[]
 for signs in product([-1,1],repeat=5):
  if all(signs[i]*signs[j]==1 for i,j in combinations(range(5),2)):good.append(signs)
 check('even Fock sign kernel,not a claimed SM quotient',good==[(-1,)*5,(1,)*5])
def main():
 start=time.time();d.main();raw=json.loads((d.INPUT/'intrinsic-carrier.json').read_text())['certificate'];j=json.loads((d.OUTPUT/'intrinsic-symmetry.json').read_text())['certificate'];c=json.loads((d.OUTPUT/'intrinsic-completion.json').read_text())['certificate']
 modules(c,raw);spin(c,j,raw);lies(c);fock(c,raw)
 check('no physical promotion from completed finite software',c['native_arrows_closed']==0 and not c['physical_gauge_derived'] and not c['premise_identifiability']['positive_global_minimal_cut_claimed'])
 return {'status':'PASS','assertion_count':len(d.checks),'seconds':time.time()-start,'scope':'original raw gate plus all-occurrence module squares,actual exact-algebraic Spin matrices,all Lie brackets/Jacobi and all exterior Fock matrices;no physical closure','checks':d.checks}
if __name__=='__main__':
 try:r=main()
 except Exception as e:r={'status':'FAIL','error':repr(e),'assertion_count':len(d.checks),'checks':d.checks}
 (d.OUTPUT/'CONTINUATION_INDEPENDENT_S103.json').write_text(json.dumps(r,indent=2));print(json.dumps({k:v for k,v in r.items() if k!='checks'}));sys.exit(0 if r['status']=='PASS' else 1)
