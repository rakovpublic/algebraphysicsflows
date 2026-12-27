#!/usr/bin/env python3
"""E gate: independent native joint reduction and ACTUAL operator-frame squares.
No old full C3/Schur/CAR census; no private identity inferred from JSON.
"""
import argparse,json,hashlib,itertools,math,traceback
from pathlib import Path
import sympy as S
I=S.I
counts={'identities':0,'entries':0,'assertions':0,'labelled_transport_squares':0,'private_parent_checks':0}
def ck(b,msg):
 if not b:raise AssertionError(msg)
 counts['assertions']+=1
def can(a):return S.SparseMatrix(a.rows,a.cols,{k:S.expand(v)for k,v in a.todok().items()})
def inverse(a):return can(can(a).inv())
def eq(a,b,msg):
 ck(a.shape==b.shape,msg+' shape');ck(not any(can(a-b)),msg);counts['identities']+=1;counts['entries']+=a.rows*a.cols

def cm(a):return S.SparseMatrix([[S.Rational(z[0])+I*S.Rational(z[1]) for z in r]for r in a])
def rm(a):return S.SparseMatrix([[S.Rational(z)for z in r]for r in a])
def rr(a):return S.Matrix([v for z in list(a) for v in S.expand_complex(z).as_real_imag()])
def lin(bs,x):return can(sum((x[i]*b for i,b in enumerate(bs)),S.zeros(bs[0].rows,bs[0].cols)))
def projector(H):return H*(H.T*H).inv()*H.T
pairs=list(itertools.combinations(range(10),2));ev=[m for m in range(32)if m.bit_count()%2==0]
def gamma(r):
 g=S.zeros(32);m=r//2
 for x in range(32):
  s=(-1)**((x&((1<<m)-1)).bit_count())
  if x>>m&1:g[x^(1<<m),x]=s*(1 if r%2==0 else -I)
  else:g[x|(1<<m),x]=s*(1 if r%2==0 else I)
 return S.SparseMatrix(g)
def vg(a,b):
 x=S.zeros(10);x[a,b]=2;x[b,a]=-2;return x
def coeff(v):return S.Matrix([v[a,b]/2 for a,b in pairs])
def ucomplex(v):return S.Matrix(5,5,lambda a,b:v[2*a,2*b]+I*v[2*a+1,2*b])
def restrict(v,E):return (E.conjugate().T*E).inv()*E.conjugate().T*v*E

def equations(H,p,vs,zs,point):
 N=S.eye(10)-projector(H);cs=[N*v*H for v in vs];rows=[[c[i,j]for c in cs]for i in range(10)for j in range(H.cols)];pivot=next(i for i,z in enumerate(p)if z);zp=[z*p for z in zs]
 for i in range(16):
  vals=[z[i]if point else z[i]*p[pivot]-z[pivot]*p[i]for z in zp]
  rows.append([S.expand_complex(z).as_real_imag()[0]for z in vals]);rows.append([S.expand_complex(z).as_real_imag()[1]for z in vals])
 return S.Matrix(rows)
def complete(E,K,n,msg):ck(K.cols==n and K.rank()==n and E.rank()==45-n,msg+' complete');eq(E*K,S.zeros(E.rows,n),msg+' kernel')
def run(a):
 root=Path(a.source);f=json.loads(Path(a.freeze).read_text());d=json.loads(Path(a.export).read_text())
 for n,h in f['files'].items():ck(hashlib.sha256((root/n).read_bytes()).hexdigest()==h,'frozen '+n)
 print('F1: frozen inputs checked; native joint equations',flush=True)
 gs=[gamma(i)for i in range(10)];zs=[(gs[a]*gs[b]).extract(ev,ev)for a,b in pairs];vs=[vg(a,b)for a,b in pairs]
 for i,z in enumerate(zs):eq(z,cm(d['spin_generators'][i]),'actual native compact Spin generator')
 H=rm(d['H']);P=projector(H);J0=S.zeros(10)
 for i in range(5):J0[2*i+1,2*i]=1;J0[2*i,2*i+1]=-1
 eq(P,rm(d['plane']),'derived source plane projector');eq(J0,rm(d['I']),'native vacuum complex structure');eq(P*J0,J0*P,'derived plane is complex for native vacuum');p=S.eye(16)[:,0]
 L=equations(H,p,vs,zs,False);K=equations(H,p,vs,zs,True);eq(L,rm(d['ray_equations']),'entire ray joint equations');eq(K,rm(d['point_equations']),'entire framed joint equations');complete(L,rm(d['ray_basis']),13,'ray13');complete(K,rm(d['point_basis']),12,'framed12')
 F=cm(d['native_C']);nativep=cm(d['native_vacuum']);eq(F*p,nativep,'actual native bi-Cayley vacuum');ck(F.rank()==16,'actual native Fock isomorphism');B=rm(d['point_basis'])
 Fi=inverse(F)
 for j in range(12):eq(F*lin(zs,B[:,j])*Fi*nativep,S.zeros(16,1),'actual native source framed stabilizer')
 C=cm(d['C']);R=can(C.conjugate().T*inverse(C*C.conjugate().T));G,J,Gamma=[cm(d[n])for n in ['metric','J','Gamma']];extend=lambda s:can(R*s*C+J*(R*s*C).conjugate()*J)
 eq(C*R,S.eye(16),'actual source right inverse');GC=rm(d['gauge_coordinates']);ck(GC.rank()==12,'actual gauge independent12');eq(K*GC,S.zeros(K.rows,12),'all actual gauge in complete native point stabilizer')
 for i,(v,x)in enumerate(zip(d['vector_gauge'],d['physical_gauge'])):
  v,x=rm(v),cm(x);eq(v,lin(vs,GC[:,i]),'actual gauge native vector coordinates');eq(x,extend(lin(zs,GC[:,i])),'FULL fermion gauge equals native framed joint action')
 print('F1: native kernels and full gauge comparison checked',flush=True)
 E,W=cm(d['weak_frame']),cm(d['colour_frame']);m,n=E.cols,W.cols;ck((m,n)==(2,3),'derived complex ranks');eq(E*(E.conjugate().T*E).inv()*E.conjugate().T,ucomplex(P),'actual complex2 source plane');eq(W*(W.conjugate().T*W).inv()*W.conjugate().T,S.eye(5)-ucomplex(P),'actual complex3 orthogonal complement')
 gm=cm(d['weak_metric']);kap=cm(d['pseudoreality']);eps=S.Matrix([[0,1],[-1,0]]);eq(gm,E.conjugate().T*E,'intrinsic weak metric');eq(kap,gm.inv()*eps,'intrinsic pseudoreality');eq(kap*kap.conjugate(),-S.eye(2)/gm.det(),'negative pseudoreal square')
 qs=[cm(x)for x in d['quaternions']];QB=S.Matrix.hstack(*(rr(x)for x in qs));ck(len(qs)==4 and QB.rank()==4,'intrinsic quaternion real dimension4')
 def qcontains(x):return QB.row_join(rr(x)).rank()==4
 ck(qcontains(S.eye(2)),'quaternion unit')
 for x in qs:
  eq(x*kap,kap*x.conjugate(),'quaternion commutes with intrinsic antilinear structure');ck(qcontains(gm.inv()*x.conjugate().T*gm),'quaternion star closure')
  for y in qs:ck(qcontains(x*y),'quaternion full multiplication closure')
 ws=[];cs=[]
 for j in range(12):
  v=ucomplex(lin(vs,B[:,j]));w,c=restrict(v,E),restrict(v,W);eq(v*E,E*w,'actual weak restriction');eq(v*W,W*c,'actual colour restriction');w0=w-S.eye(2)*S.trace(w)/2;c0=c-S.eye(3)*S.trace(c)/3;ck(qcontains(w0),'actual traceless weak compact algebra lies in intrinsic H');ws.append(rr(w0));cs.append(rr(c0));eq(S.Matrix([[S.trace(v)]]),S.zeros(1),'framing gives native determinant trace zero')
 ck(S.Matrix.hstack(*ws).rank()==3 and S.Matrix.hstack(*cs).rank()==8,'actual su2 su3 derived image ranks')
 for j in range(13):
  c=rm(d['ray_basis'])[:,j];v=ucomplex(lin(vs,c));z=lin(zs,c);eq(S.Matrix([[z[0,0]]]),S.Matrix([[-S.trace(v)/2]]),'native pure-ray character is minus half determinant character')
 g=math.gcd(m,n);aw,bw=n//g,-m//g;cent=J0*(aw*P+bw*(S.eye(10)-P));eq(cent,rm(d['central']),'primitive central weights derived from source ranks');ck(d['weights']==[aw,bw]and(aw,bw)==(3,-2),'not input hypercharge');order=m*n//g;table=[[k,(-aw*k)%order,(-bw*k)%order]for k in range(order)];ck(d['kernel']==table and order==6,'complete derived determinant-cover kernel6')
 for k,sa,sb in table:ck(m*sa%order==0 and n*sb%order==0 and(sa+aw*k)%order==0 and(sb+bw*k)%order==0,'all and only central kernel phases')
 pis=[cm(x)for x in d['left']];rights=[cm(x)for x in d['right']];As=[cm(x)for x in d['amplitudes']];Ds=[cm(x)for x in d['raw_basis']];bet=[cm(x)for x in d['beta']];x=S.Matrix([S.Rational(z)for z in d['x']]);Y=cm(d['Y']);A0=lin(As,x);D0=lin(Ds,x);raw=[cm(x)for x in d['raw_family']];oldGi=inverse(G);Ji=inverse(J)
 def tensor(v):return sum(((v[2*i]+I*v[2*i+1])*bet[i+5]+(v[2*i]-I*v[2*i+1])*bet[i]for i in range(5)),S.zeros(16))
 def tuple_(pi,D,Gi,gg,jj,a,b):
  t=can(pi[a]*can(D*pi[b]-pi[b]*D));h=can(t+Gi*t.conjugate().T*gg);return can(h+jj*h.conjugate()*Ji)
 print('F1: intrinsic factors and global kernel checked; constructing576 reference squares',flush=True)
 labelled=[[tuple_(pis,D0,oldGi,G,J,a,b)for b in range(24)]for a in range(24)];cases=[]
 print('F1: reference squares ready',flush=True)
 for index,c in enumerate(d['cases']):
  print('F1: arrow',index,'started',flush=True)
  sp=S.eye(32);ov=S.eye(10)
  for aa,bb,t in c['steps']:
   t=S.Rational(t);cc,ss=(1-t*t)/(1+t*t),2*t/(1+t*t);sp=can((cc*S.eye(32)+ss*gs[aa]*gs[bb])*sp);v=S.eye(10);v[aa,aa]=v[bb,bb]=cc*cc-ss*ss;v[aa,bb]=2*cc*ss;v[bb,aa]=-2*cc*ss;ov=v*ov
  si=sp.extract(ev,ev);ui=extend(si);prev=c['previous'];ck(prev<index,'acyclic actual-arrow evidence order')
  if prev>=0:spin=can(si*cases[prev][0]);O=can(ov*cases[prev][1])
  else:spin,O=si,ov
  U=extend(spin);Ui=inverse(U);eq(si,cm(c['incoming_spin']),'incoming native spin');eq(ov,rm(c['incoming_vector']),'incoming native vector');eq(ui,cm(c['incoming_physical']),'incoming actual physical comparison');eq(spin,cm(c['spin']),'total actual spin');eq(O,rm(c['vector']),'total actual vector');eq(U,cm(c['physical']),'total actual fermion arrow');eq(C*U,spin*C,'native to fermion comparison');eq(U,J*U.conjugate()*J,'real physical arrow');eq(U*Gamma,Gamma*U,'even physical arrow');eq(O.T*O,S.eye(10),'actual native orthogonal rotor')
  Hp=O*H;pp=spin*p;Ip=O*J0*O.T;eq(Hp,rm(c['H']),'actual transported source plane');eq(pp,cm(c['vacuum']),'actual transported pure spinor');eq(Ip,rm(c['I']),'actual transported native complex structure');complete(equations(Hp,pp,vs,zs,True),rm(c['point_basis']),12,'transported native point12');complete(equations(Hp,pp,vs,zs,False),rm(c['ray_basis']),13,'transported native ray13')
  p32=S.zeros(32,1)
  for j,v in enumerate(ev):p32[v]=pp[j]
  for k in range(10):eq(lin(gs,Ip[:,k])*p32,I*gs[k]*p32,'transported complex structure actually determined by pure spinor')
  Gp=can(Ui.conjugate().T*G*Ui);eq(Gp,cm(c['metric']),'actual transported positive metric');eq(J,cm(c['J']),'actual transported J');eq(Gamma,cm(c['Gamma']),'actual transported Gamma');ps=[cm(z)for z in c['left']];rs=[cm(z)for z in c['right']]
  for old,new in zip(pis,ps):eq(new,U*old*Ui,'entire transported left algebra')
  for old,new in zip(rights,rs):eq(new,U*old*Ui,'entire transported opposite algebra')
  Gi=inverse(Gp)
  for k in range(10):
   aa=Gi*J*C.T*tensor(O[:,k])*C;dd=aa+J*aa.conjugate()*J;eq(dd,U*Ds[k]*Ui,'ALL raw source columns commute with transported lift')
  ap=Gi*J*C.T*tensor(O*x)*C;fam=[ap*Y[a,b]+J*ap.conjugate()*J*S.conjugate(Y[a,b])for a in range(3)for b in range(3)]
  for old,new,actual in zip(raw,fam,c['family']):eq(new,U*old*Ui,'whole family source naturality');eq(new,cm(actual),'actual complete transported operator')
  Dp=can(U*D0*Ui);eq(Dp,cm(c['dirac']),'existing Frame same actual source Dirac')
  for a0 in range(24):
   for b0 in range(24):eq(tuple_(ps,Dp,Gi,Gp,J,a0,b0),U*labelled[a0][b0]*Ui,'all actual labelled physical generating squares');counts['labelled_transport_squares']+=1
  ck(c['labelled_squares']==576,'existing producer square count after independent matrices')
  if prev>=0:
   eq(U,ui*cases[prev][2],'actual sequential cocycle');uiInv=inverse(ui);eq(Gp,uiInv.conjugate().T*cases[prev][3]*uiInv,'actual previous kinetic-metric parent')
  cases.append((spin,O,U,Gp))
  print('F1: arrow',index,'complete; labelled squares',counts['labelled_transport_squares'],flush=True)
 ck(len(cases)==4,'identity nontrivial composed and inverse cases');ck(any(cases[1][1]*P*cases[1][1].T-P),'actual native arrow changes old admitted plane');ck(any(cases[2][2]-cases[1][2]*cm(d['cases'][2]['incoming_physical'])),'noncommuting native word');eq(cases[3][2],S.eye(32),'actual inverse loop on fermions')
 for flag in ['native_plane_independently_selected','native_phase_framing_derived','whole_source_P7_transport_derived','full_native_SM']:ck(d[flag]is False,'no unproved promotion '+flag)
 ck(d['nodes']==65,'same owner graph65');return {'status':'PASS','counts':counts,'native_framed_joint_dimension':12,'native_ray_joint_dimension':13,'intrinsic_quaternion_real_dimension':4,'weak_colour_complex_ranks':[m,n],'primitive_weights':[aw,bw],'connected_framed_global_kernel_order':order,'arrows':len(cases),'scope':'actual framed/ray native joint reduction and supplied-lift Spin transport; NO independent source-plane/phase/P7/family/Weyl/full native SM selection','export_sha256':hashlib.sha256(Path(a.export).read_bytes()).hexdigest()}
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--source',required=True);p.add_argument('--export',required=True);p.add_argument('--freeze',required=True);p.add_argument('--receipt',required=True);a=p.parse_args()
 try:r=run(a)
 except Exception as ex:r={'status':'FAILED','error':str(ex),'traceback':traceback.format_exc(),'counts':counts}
 Path(a.receipt).write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2));raise SystemExit(0 if r['status']=='PASS'else 1)
