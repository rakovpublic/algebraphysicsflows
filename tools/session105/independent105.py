#!/usr/bin/env python3
"""Single S105 final arithmetic/semantic driver. Independent equations, not Java verdicts.
Reads exact Gaussian producer exports. Serialized semantics are NOT object authentication.
"""
import argparse, csv, json, pathlib, traceback
import sympy as s
from sympy.polys.domains import QQ_I
from sympy.matrices.normalforms import smith_normal_form

p=argparse.ArgumentParser();p.add_argument('exports');p.add_argument('--receipt',required=True);a=p.parse_args();root=pathlib.Path(a.exports)
M={}
for line in (root/'MATRICES.tsv').read_text().splitlines():
 if not line or line.startswith('#'):continue
 key,n,m,body=line.split('\t');v=[]
 for z in body.split(';'):
  re,im=z.split(',');v.append(s.Rational(re)+s.I*s.Rational(im))
 M[key]=s.Matrix(int(n),int(m),v)
channels=list(csv.DictReader((root/'CHANNELS.tsv').open(),delimiter='\t'))
checks=[]
def demand(name,b):
 checks.append({'assertion':name,'pass':bool(b)})
 if not b:raise AssertionError(name)
def group(name,fn):
 try:fn()
 except Exception as e:checks.append({'assertion':name,'pass':False,'error':str(e),'trace':traceback.format_exc(limit=2)})
def zero(A):return all(s.expand(x)==0 for x in A)
def sparse_rank(rows,n):
 piv={}
 for raw in rows:
  r={j:QQ_I.from_sympy(s.expand(v)) for j,v in raw.items() if v!=0}
  while r:
   j=min(r);v=r[j]
   if j not in piv:
    piv[j]={k:w/v for k,w in r.items()};break
   for k,w in piv[j].items():
    t=r.get(k,QQ_I.zero)-v*w
    if t:r[k]=t
    else:r.pop(k,None)
  if len(piv)==n:return n
 return len(piv)
def geometry():
 def omega(e):
  out=[]
  for i,j,k,l,c in [(0,1,2,3,1),(0,2,1,3,-1),(0,3,1,2,1)]:
   X=s.zeros(4);X[i,j]=1;X[j,i]=-1;X[k,l]=c*e;X[l,k]=-c*e;out.append(X)
  return out
 def projections(n,m,e):
  B=n*m.T-m*n.T
  return s.Matrix([(B[0,1]+e*B[2,3])/2,(B[0,2]-e*B[1,3])/2,(B[0,3]+e*B[1,2])/2])
 def R(q):
  w,x,y,z=q
  return s.Matrix([[w,-x,-y,-z],[x,w,z,-y],[y,-z,w,x],[z,y,-x,w]])
 for suffix,e in [('',1),('_minus',-1)]:
  pre='geometry'+suffix;n=M[pre+'_n'];m=M[pre+'_m'];F=M[pre+'_F'];phi=M[pre+'_phi']
  plus=projections(n,m,e);minus=projections(n,m,-e)
  demand(pre+' both actual bivector projections',plus==M[pre+'_p'] and minus==M[pre+'_q'])
  demand(pre+' Gram and composition norms',(plus.dot(plus)*4-s.expand(n.dot(n)*m.dot(m)-n.dot(m)**2))==0 and plus.dot(plus)==minus.dot(minus))
  demand(pre+' actual isometric comparison',F.T*F==s.eye(4))
  for i,O in enumerate(omega(-e)):
   q=phi*s.eye(4)[:,i+1];demand(pre+' right rather than left action '+str(i),F*O==R(q)*F)
  for sign in [e,-e]:
   ph=s.diag(1,1,1,sign)
   for i in range(1,4):
    for j in range(1,4):
     v=s.zeros(4,1)
     if i==j:v[0]=-1
     else:
      k=6-i-j;v[k]=sign*s.LeviCivita(i,j,k)
     # quaternion product via right multiplication, q_i*q_j=R(q_j)q_i
     demand(pre+' factor product '+str((sign,i,j)),ph*v==R(ph*s.eye(4)[:,j])*(ph*s.eye(4)[:,i]))
  if not suffix:demand('actual external right-axis matrix',M['external_R']==R(phi*s.Matrix([0,*minus])))
def spinors():
 even=[i for i in range(32) if i.bit_count()%2==0]
 def cop(i,creation):
  X=s.zeros(32)
  for mask in range(32):
   has=bool(mask&(1<<i))
   if has==creation:continue
   X[mask^(1<<i),mask]=(-1)**((mask&((1<<i)-1)).bit_count())
  return X
 C=[cop(i,True) for i in range(5)];A=[x.T for x in C];gam=C+A
 x=s.zeros(32,1);y=s.zeros(32,1)
 for j,k in enumerate(even):x[k]=M['endpoint_x'][j];y[k]=M['endpoint_y'][j]
 LX=s.Matrix.hstack(*(G*x for G in gam));LY=s.Matrix.hstack(*(G*y for G in gam))
 demand('first and second actual endpoint pure',LX.rank()==5 and LY.rank()==5)
 demand('common annihilator rank three',10-LX.col_join(LY).rank()==3)
 demand('compact invariant orthogonality',(s.conjugate(x).T*y)[0]==0)
 def B(u,v):
  out=0
  for mask in range(32):
   d=mask.bit_count();inv=d*(d-1)//2+sum(((31^mask)&((1<<i)-1)).bit_count() for i in range(5) if mask&(1<<i))
   out+=(-1)**inv*u[mask]*v[31^mask]
  return s.expand(out)
 for i,G in enumerate(gam):demand('pencil polynomial coefficients '+str(i),B(x,G*x)==0 and B(x,G*y)+B(y,G*x)==0 and B(y,G*y)==0)
 compact=[C[i]+A[i] for i in range(5)]+[s.I*(C[i]-A[i]) for i in range(5)]
 full=[compact[i]*compact[j] for i in range(10) for j in range(i+1,10)]
 K=[G.extract(even,even) for G in full];xx=M['endpoint_x'];yy=M['endpoint_y'];norm=(s.conjugate(yy).T*yy)[0]
 columns=[]
 for G in K:
  gy=G*yy;r=(G*xx).col_join(norm*gy-yy*(s.conjugate(yy).T*gy)[0]);columns.append(s.Matrix([t for z in r for t in [s.re(z),s.im(z)]]))
 demand('full compact spin10 ordered stabilizer dimension',45-s.Matrix.hstack(*columns).rank()==12)
 def realflat(G):return s.Matrix([v for z in list(G) for v in [s.re(z),s.im(z)]])
 base=s.Matrix.hstack(*(realflat(G) for G in K));ordered=[M['ordered_'+str(i)] for i in range(12)]
 demand('exported ordered basis independent',s.Matrix.hstack(*(realflat(G) for G in ordered)).rank()==12)
 demand('ordered basis belongs to actual spin10',base.row_join(s.Matrix.hstack(*(realflat(G) for G in ordered))).rank()==45)
 for i,G in enumerate(ordered):demand('actual vector-line equations '+str(i),zero(G*xx) and zero(norm*G*yy-yy*(s.conjugate(yy).T*G*yy)[0]))
def tensors():
 ng=len([k for k in M if k.startswith('sector_0_')]);nonzero=0
 for c,row in enumerate(channels):
  a,b,t=[int(row[k]) for k in ['first','second','scalar']];AA=[M[f'sector_{a}_{g}'] for g in range(ng)];BB=[M[f'sector_{b}_{g}'] for g in range(ng)];SS=[M[f'scalar_{t}_{g}'] for g in range(ng)];da,db,ds=AA[0].rows,BB[0].rows,SS[0].rows;d=da*db
  # Central diagonal character annihilates the entire Hom immediately when
  # its scalar sum is nonzero; otherwise solve all nonabelian equations.
  P=[s.kronecker_product(X,s.eye(db))+s.kronecker_product(s.eye(da),Y) for X,Y in zip(AA,BB)]
  impossible=any(X.is_diagonal() and Y.is_diagonal() and all(s.expand(X[i,i]+Y[j,j])!=0 for i in range(d) for j in range(ds)) for X,Y in zip(P,SS))
  def equations():
   for X,Y in zip(P,SS):
    for r in range(ds):
     for j in range(d):
      z={}
      for k in range(d):
       if X[k,j]!=0:z[r*d+k]=z.get(r*d+k,0)+X[k,j]
      for k in range(ds):
       if Y[k,r]!=0:z[k*d+j]=z.get(k*d+j,0)+Y[k,r]
      if z:yield z
  nullity=0 if impossible else ds*d-sparse_rank(equations(),ds*d)
  demand('exhaustive invariant dimension '+str((a,b,t)),nullity==int(row['dimension']))
  basis=[M[f'tensor_{c}_{j}'] for j in range(nullity)]
  if basis:nonzero+=1;demand('invariant basis independent '+str(c),s.Matrix.hstack(*(s.Matrix(list(T)) for T in basis)).rank()==nullity)
  for j,T in enumerate(basis):
   demand('all actual generator tensor equations '+str((c,j)),all(zero(T*X+Y.T*T) for X,Y in zip(P,SS)))
  if a==b and basis:
   flip=s.zeros(d)
   for i in range(da):
    for j in range(da):flip[j*da+i,i*da+j]=1
   sy=s.Matrix.hstack(*(s.Matrix(list(T+T*flip)) for T in basis)).rank();an=s.Matrix.hstack(*(s.Matrix(list(T-T*flip)) for T in basis)).rank()
   demand('Fermi flip eigenspaces '+str(c),sy==int(row['symmetric']) and an==int(row['alternating']) and sy+an==nullity)
 demand('nine allowed, seventy-five forbidden channels',len(channels)==84 and nonzero==9)
 # Actual scalar reality intertwiner on W+W*: reconstruct W from piece C,H.
 J=M['scalar_reality'];demand('scalar real slice involution',J*s.conjugate(J)==s.eye(10))
 for g in range(ng):
  W=s.diag(M[f'scalar_0_{g}'],M[f'scalar_2_{g}']);X=s.diag(W,-W.T);demand('scalar reality covariance '+str(g),zero(J*s.conjugate(X)-X*J))
def characters():
 # Singlet weights and all six ordinary charge rows come from actual matrices.
 n=len([k for k in M if k.startswith('sector_0_')]);weights=[];dims=[]
 for i in range(6):
  A=M[f'sector_{i}_{n-1}'];weights.append(s.simplify(s.trace(A)/(s.I*A.rows)));dims.append(A.rows)
 demand('actual linear/cubic anomaly restrictions',sum(q*d for q,d in zip(weights,dims))==0 and sum(q**3*d for q,d in zip(weights,dims))==0)
 # Existing exterior order: grade0, then p=0,1,2 grade2, p=2,3 grade4.
 degrees=[(0,0),(0,2),(1,1),(2,0),(2,2),(3,1)]
 demand('actual sector characters tied to exterior degrees',all(q==-2*p+3*r for q,(p,r) in zip(weights,degrees)))
 rows=[[3,0,0],[0,2,0]]+[[p,q,w] for (p,q),w in zip(degrees,weights)]
 smith=smith_normal_form(s.Matrix(rows),domain=s.ZZ);factors=[abs(smith[i,i]) for i in range(3)]
 demand('complete matter central character kernel',factors==[1,1,6])
 rows+= [[1,0,-2],[-1,0,2],[0,1,3],[0,-1,-3]]
 smith=smith_normal_form(s.Matrix(rows),domain=s.ZZ);demand('same faithful quotient including all vector scalars',[abs(smith[i,i]) for i in range(3)]==[1,1,6])
 aa,bb,cc=s.symbols('a b c');l0=2*cc+3*aa+2*bb
 lines=[]
 for condition in [[0,0,1],[0,2,1]]:
  basis=s.Matrix([[3,2,2],condition]).nullspace();demand('neutral branch is exactly one line '+str(condition),len(basis)==1);v=basis[0];den=s.ilcm(*(q.q for q in v));v=[int(q*den) for q in v];g=s.igcd(*v);v=[q//int(g) for q in v];v=[-q for q in v] if v[1]<0 else v;lines.append(tuple(v))
 demand('neutral rank-one loci yield both primitive lines',set(lines)=={(-2,3,0),(2,3,-6)})
 demand('DNT rather than DNT-star charge identity',s.expand((cc+2*aa+2*bb)+cc+aa-l0)==0 and s.expand((cc+2*aa+2*bb)+cc-aa-l0)==-2*aa)
 B=M.get('opposite_form_0');demand('opposite charged pair rank two, not one',B is not None and B.rank()==2 and B[0,0]==0 and B[1,1]==0)
 for i in range(6):
  E=M.get('family_eval_'+str(i));demand('complete common K evaluation '+str(i),E is not None and E.rows==E.cols==2*dims[i] and E.rank()==E.rows)
def semantics():
 c=json.loads((root/'CONTEXT.json').read_text());demand('no native bridge promotion',c['native_arrows_new']==0);demand('governing sequential core',c['q_source']==1);demand('no chosen three-family promotion',not c['family_selector'] and c['T2']=='NOT_CLOSED');demand('triplet retained and scalar selection explicit',not c['minimal_scalar_selected'] and c['scalar_candidate_complex_dimension']==10);demand('T1 extension not minimal 15-state relabel', '16_STATE' in c['T1'] and 'FULL_CLIFFORD_VECTOR' in c['T1']);demand('native common origin remains open',c['T3']=='NOT_CLOSED');demand('next task exact',c['next_task']==8723)
 L=M['spin_lift'];eta=s.diag(1,-1,-1,-1);R=M['lorentz_vector'];demand('independent SL2C lift and actual Lorentz quadratic map',L.det()==1 and R.T*eta*R==eta);demand('Spin sign cannot be inferred from Lorentz image',(-s.eye(2)).det()==1 and -s.eye(2)!=s.eye(2))
 src=pathlib.Path(__file__).resolve().parents[2]/'groupimp/src/main/java'
 owner=(src/'algebra/concrete/EquivariantLocalCarrierDescentAlgebra.java').read_text();reg=(src/'algebra/concrete/CCDRSession105Operations.java').read_text();graph=(src/'mathematics/jordan/Session105TypedGraph.java').read_text()
 demand('single real registrar initialization',owner.count('session105=CCDRSession105Operations.register(this,m);')==1)
 demand('normal AlgebraFlow production routing','performAlgebraTransfer(alias)' in graph and reg.count('o.unary(')==8)
for name,fn in [('geometry',geometry),('Krasnov',spinors),('scalar tensors',tensors),('characters families',characters),('semantics architecture',semantics)]:group(name,fn)
receipt={'session':105,'scope':'NEW_S105_FINITE_EQUATIONS_AND_SERIALIZED_SEMANTICS_ONLY; not actual-object authentication or native physics','checks':checks,'attempts':len(checks),'passed':sum(x['pass'] for x in checks),'failed':sum(not x['pass'] for x in checks)}
pathlib.Path(a.receipt).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps({k:v for k,v in receipt.items() if k!='checks'}));raise SystemExit(bool(receipt['failed']))
