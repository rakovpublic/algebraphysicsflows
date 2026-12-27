"""Independent continuation arithmetic, called by the single combined final driver.
No Java verdict, string, JSON hash or producer identity substitutes for an equation.
"""
import json,hashlib,itertools
from functools import lru_cache
import sympy as S

def verify(path,old,need,eq,mat,sparse,pivots,gamma,spin):
 raw=open(path,'rb').read();d=json.loads(raw)
 rad=[S.Rational(r) for r in d['radicands']]
 # The Java field basis is indexed by products of the independent generators.
 def fm(a):
  # A legitimate full-rank equation system has an n-by-ZERO kernel matrix.
  # Preserve its row domain: SparseMatrix([[],...]) collapses this to0-by0.
  values=[[S.expand(sum((S.Rational(z[0])+S.I*S.Rational(z[1]))*S.sqrt(S.prod(rad[j] for j in range(len(rad)) if m>>j&1)) for m,z in enumerate(v))) for v in row] for row in a]
  nr=len(a);nc=len(a[0]) if nr else 0
  return S.SparseMatrix(nr,nc,{(i,j):values[i][j] for i in range(nr) for j in range(nc) if values[i][j]!=0})
 C=mat(d['bridge_even']);O=mat(d['bridge_plus_odd']);P=mat(d['trace']);L=mat(d['L']);R=mat(d['R']);g=mat(d['native_g']);B=mat(d['fock_pairing']);ev=[m for m in range(32) if m.bit_count()%2==0];od=[m for m in range(32) if m.bit_count()%2]
 eq(L.T*2*g*R,S.eye(5),'actual native Witt dual normalization');eq(L.T*g*L,S.zeros(5),'native annihilator isotropic');eq(R.T*g*R,S.zeros(5),'native creator isotropic')
 M=list(map(mat,d['native_M']));N=list(map(mat,d['native_N']));rawodd=[];raweven=[]
 for mask in range(32):
  v=C[:,0];plus=True
  for i in reversed(range(5)):
   if mask>>i&1:v=(M[i] if plus else N[i])*v;plus=not plus
  (raweven if plus else rawodd).append(v)
 E=S.SparseMatrix.hstack(*raweven);W=S.SparseMatrix.hstack(*rawodd);eq(E,C,'native creation product gives full even comparison');need(E.rank()==16 and W.rank()==16,'both actual Clifford/Fock maps invertible')
 for a in range(10):
  eq(M[a]*E,W*gamma[a][od,ev],'native/Fock M intertwiner');eq(N[a]*W,E*gamma[a][ev,od],'native/Fock N intertwiner')
  for b in range(10):
   q=int(a%5==b%5 and (a<5)!=(b<5));eq(N[a]*M[b]+N[b]*M[a],q*S.eye(16),'native full CAR top');eq(M[a]*N[b]+M[b]*N[a],q*S.eye(16),'native full CAR bottom')
 eq(O,B.inv()*C.T*P.T,'opposite pair carrier is trace dual, not kappa')
 dm=list(map(mat,d['Dminus']));dp=list(map(mat,d['Dplus']));need(len(dm)==len(dp)==256,'all actual pair operators exported')
 for k in range(256):
  i,j=divmod(k,16);need(P[i,j]==S.trace(dp[k]),'native trace normalization');eq(dp[k].T*P,P*dm[k],'native pair trace invariance')
 roots=list(map(tuple,d['roots']));simple=S.Matrix(d['simple']).T;si=simple.inv();co=[tuple(si*S.Matrix(r)) for r in roots];index={r:i for i,r in enumerate(roots)};cartan=(simple.T*simple)/4
 @lru_cache(None)
 def br(x,y):
  if x<8 and y<8:return {}
  if x<8:
   v=sum(cartan[x,j]*co[y-8][j] for j in range(8));return {y:v} if v else {}
  if y<8:return {j:-q for j,q in br(y,x).items()}
  a,b=roots[x-8],roots[y-8];ab=tuple(u+v for u,v in zip(a,b));ca,cb=co[x-8],co[y-8]
  sg=-1 if int(sum(ca[i]*cb[j]*(cartan[i,j] if i<j else int(i==j)) for i in range(8) for j in range(8)))%2 else 1
  if all(v==0 for v in ab):return {i:sg*q for i,q in enumerate(ca) if q}
  return {index[ab]+8:sg} if ab in index else {}
 def vec(ids,A,j):return {ids[i]:A[i,j] for i in range(len(ids)) if A[i,j]}
 def bv(a,b):
  out={}
  for i,x in a.items():
   for j,y in b.items():
    for k,q in br(i,j).items():out[k]=out.get(k,0)+x*y*q
  return {k:S.expand(v) for k,v in out.items() if S.expand(v)!=0}
 def vm(a,ids):
  need(all(k in ids for k in a),'computed bracket support in actual factored grade');return S.SparseMatrix(len(ids),1,{(j,0):a[i] for j,i in enumerate(ids) if i in a})
 def act(z,ids,X):return S.SparseMatrix.hstack(*(vm(bv(z,vec(ids,X,j)),ids) for j in range(X.cols)))
 def cols(ids,X):return [vec(ids,X,j) for j in range(X.cols)]
 gens=d['inner_generators'];ico=S.Matrix([[S.Rational(q) for q in r] for r in d['inner_coordinates']]);ops=[]
 for i,j in gens:ops.append(S.Matrix(list(dp[16*i+j])+list(-dm[16*i+j])))
 BI=S.SparseMatrix.hstack(*ops);_,pr=BI.T.rref();pr=list(pr);left=BI[pr,:].inv();need(BI.rank()==46,'actual native pair operator basis independent')
 # Build accepted S88 compact generators from native Fock creation/contraction,
 # not by rerunning its old990 bracket or Schur computation.
 G=[gamma[i]+gamma[i+5] for i in range(5)]+[S.I*(gamma[i]-gamma[i+5]) for i in range(5)];compact=[(G[a]*G[b])[ev,ev] for a in range(10) for b in range(a+1,10)];ci=C.inv();pt=P.T;pti=pt.inv();sourceco=[]
 for a in compact:
  am=C*a*ci;ap=-pti*am.T*pt;v=S.Matrix(list(ap)+list(am));c=left*v[pr,:];eq(BI*c,v,'native D5 lies in actual native pair inner space');sourceco.append(c)
 sourceco=S.SparseMatrix.hstack(*sourceco);gv=S.Matrix(list(S.eye(16))+list(-S.eye(16)));gradingco=left*gv[pr,:];eq(BI*gradingco,gv,'actual native TKK grading operator');kScale=sum(sum(cartan[0,j]*c[j] for j in range(8))**2 for c in co)/cartan[0,0]
 E48=S.SparseMatrix(d['evaluation']);SN=fm(d['spin_to_native']);SS=SN.inv()*ci;D5roots=[i for i,r in enumerate(roots) if r[5:]==(0,0,0)];ds=[i for i in d['levi_simple'] if i in D5roots]
 need(len(d['cases'])==5,'all unit/mixed/zero/orthogonal/unnormalized cases present');case_results=[]
 for case in d['cases']:
  mi,pi,zi=case['negative'],case['positive'],case['zero'];A=fm(case['minus_map']);F=fm(case['plus_map']);Z=fm(case['zero_map']);alpha=fm(case['alpha'])[0];u=mat(case['u']).T;phi=mat(case['phi']).T;q=(phi.T*u)[0]
  H=S.diag(*(next(v/co[r-8][j] for j,v in br(r,pi[i]).items() if j<8 and co[r-8][j]) for i,r in enumerate(mi)))
  eq(A,E48*S.kronecker_product(SS,u),'actual negative coefficient vector parameterization');rawF=H.inv()*E48*S.kronecker_product(SS.inv().T*P.T,phi);eq(F,(rawF/alpha).applyfunc(S.expand),'actual opposite coefficient covector and measured bracket normalization')
  rb=S.zeros(len(zi),45)
  for j,r in enumerate(D5roots):rb[zi.index(r+8),j]=1
  for j,r in enumerate(ds):
   for i in range(8):rb[zi.index(i),40+j]=co[r][i]
  wanted=rb*fm(d['native_lie_coordinates']).inv();actualD5=(Z*sourceco).applyfunc(S.expand);fixed=actualD5==wanted
  eq(actualD5,(q*wanted).applyfunc(S.expand),'derived D5 coefficient projection is contraction times fixed map');need(fixed==case['fixed_D5'],'actual fixed-D5 verdict, not exported Boolean as evidence')
  eq(fm(case['grading']),(Z*gradingco).applyfunc(S.expand),'actual native grading-element square');eq(mat(case['source_Killing']),2*P,'factored TKK Killing form is twice pair trace');need(case['target_Killing_scale']==kScale,'actual E8 Killing scalar from full root weights, no dense adjoint');eq(fm(case['target_Killing']),(kScale*q*P/alpha).applyfunc(S.expand),'actual opposite-grade Killing comparison');gz=vec(zi,fm(case['grading']),0);eq(act(gz,mi,A),(-q*A).applyfunc(S.expand),'actual negative central charge');eq(act(gz,pi,F),(q*F).applyfunc(S.expand),'actual positive central charge')
  td=rd=sg=0;pair=[]
  for i in range(16):
   for j in range(16):
    k=16*i+j;z=bv(vec(pi,F,i),vec(mi,A,j));pair.append(z);actual=vm(z,zi)
    if act(z,mi,A)!=(-A*dm[k]).applyfunc(S.expand):td+=1
    if act(z,pi,F)!=(F*dp[k]).applyfunc(S.expand):td+=1
    if actual!=(Z*ico[k,:].T).applyfunc(S.expand):rd+=1
  for i in range(16):
   for j in range(i+1,16):
    sg+=bool(bv(vec(mi,A,i),vec(mi,A,j)));sg+=bool(bv(vec(pi,F,i),vec(pi,F,j)))
  need([td,rd,sg]==case['defects'],'independently reconstructed all same/opposite/inner-relation residual counts');need(case['closed']==(td==rd==sg==0),'actual bracket closure, including zero homomorphism stratum');need(fixed==(q==1),'fixed-map normalization necessary and sufficient on actual cases');case_results.append(dict(contraction=str(q),defects=[td,rd,sg],fixed_D5=fixed))
 # Completeness of the centralizer: independently reconstruct every graded equation.
 unit=d['cases'][0];mi,pi=unit['negative'],unit['positive'];A=fm(unit['minus_map']);F=fm(unit['plus_map']);pieces=d['centralizer'];basisvec=[];dim=0
 def ids(gr):return (list(range(8)) if gr==0 else [])+[i+8 for i,r in enumerate(roots) if sum(r[5:])==gr]
 for piece in pieces:
  gr=piece['grade'];gs=piece['generators'];K=fm(piece['basis']);need(K.rows==len(gs),'kernel row domain retained also at zero nullity');need(gs==ids(gr),'complete actual root/Cartan support for centralizer grade');rows=[]
  for j in range(16):
   for gr2,xx,yy in [(gr-1,mi,A),(gr+1,pi,F)]:
    os=ids(gr2);D=S.SparseMatrix(len(os),len(gs),{})
    for i,r in enumerate(gs):D[:,i]=vm(bv({r:1},vec(xx,yy,j)),os)
    rows.extend([list(D.row(i)) for i in range(D.rows)])
  Q=S.SparseMatrix(rows);eq(Q,fm(piece['equations']),'all graded centralizer equations independently reconstructed');eq(Q*K,S.zeros(Q.rows,K.cols),'computed centralizer vectors annihilate all32 source generators');need(Q.rank()+K.cols==len(gs) and K.rank()==K.cols,'complete graded kernel, not just found vectors');basisvec.extend([vec(gs,K,j) for j in range(K.cols)]);dim+=K.cols
 need(dim==8,'full E8 centralizer dimension obtained from all graded kernels');structure=fm(d['centralizer_structure']);kill=fm(d['centralizer_killing'])
 for i in range(dim):
  for j in range(dim):
   actual=bv(basisvec[i],basisvec[j]);claimed={}
   for k in range(dim):
    for r,v in basisvec[k].items():claimed[r]=claimed.get(r,0)+structure[k,dim*i+j]*v
   claimed={r:S.expand(v) for r,v in claimed.items() if S.expand(v)!=0};need(actual==claimed,'actual centralizer structure constants')
 ads=[S.SparseMatrix(dim,dim,lambda r,c:structure[r,dim*i+c]) for i in range(dim)];KK=S.SparseMatrix(dim,dim,lambda i,j:S.trace(ads[i]*ads[j]));eq(KK,kill,'centralizer Killing trace from computed brackets');need(KK.rank()==8,'nondegenerate actual centralizer Killing form')
 profiles={p['complex']:p for p in old['profiles']}
 def rem(v,p):
  v=dict(v)
  for j,r in sorted(p.items()):
   a=v.get(j,0)
   for k,b in r.items():
    x=v.get(k,0)-a*b
    if x:v[k]=x
    else:v.pop(k,None)
  return v
 def restrict(c,blocks,f):
  out={}
  for i,j in enumerate(f):
   w=S.Matrix([S.Rational(c.get(2*(11*j+k),0))+S.I*S.Rational(c.get(2*(11*j+k)+1,0)) for k in range(11)]);v=blocks[i]*w
   for k,x in enumerate(v):
    re,im=S.expand(x).as_real_imag()
    if re:out[2*(11*i+k)]=re
    if im:out[2*(11*i+k)+1]=im
  return out
 rr=d['restriction'];cp=profiles[rr['coarse']];fp=profiles[rr['fine']];blocks=list(map(mat,rr['blocks']));f=rr['vertices'];action=pivots(sparse(cp['actions']));images=[]
 for i,j in enumerate(f):eq(mat(cp['vertices'][i]['T'])*blocks[i],mat(fp['vertices'][j]['T']),'actual local tangent restriction square');eq(mat(cp['vertices'][i]['p']),mat(fp['vertices'][j]['p']),'actual point label preservation')
 for v in sparse(fp['tangents']):
  w=restrict(v,blocks,f)
  for row in sparse(cp['constraints']):need(sum(a*w.get(j,0) for j,a in row.items())==0,'all restricted tangent constraints')
 for v in sparse(fp['actions']):need(not rem(restrict(v,blocks,f),action),'restriction transports actual action image')
 for v in sparse(fp['quotients']):images.append(rem(restrict(v,blocks,f),action))
 need(images==sparse(rr['images']) and len(pivots(images))==rr['real_rank'],'actual descended quotient restriction and rank')
 for aa in d['adjoints']:
  pp=profiles[aa['complex']];edges=pp['edges'];verts=pp['vertices'];edgesv=mat(aa['edge']);answer=[S.zeros(10,1) for _ in verts]
  for i,e in enumerate(edges):
   x,y=e['x'],e['y'];p=mat(verts[x]['L']);proj=p*(p.conjugate().T*p).inv()*p.conjugate().T;t=edgesv[i,:].T;answer[x]-=proj*t;answer[y]+=t
  expected=[mat(v['beta']).conjugate().T*answer[i] for i,v in enumerate(verts)];eq(mat(aa['adjoint']),S.SparseMatrix.hstack(*expected).T,'actual beta-star delta-star at every catalog object')
 reset=d['reset'];J=S.Matrix([[S.Rational(q) for q in row] for row in reset['J']]);eq(J,S.eye(32),'actual declared product-reset fixture, not inferred native reset');need(sparse(reset['images'])==sparse(profiles[0]['quotients']),'identity derivative descends to actual quotient representatives');need(reset['rank']==2*profiles[0]['ranks'][-1],'actual real reset quotient rank')
 need(d['nodes']==59,'six new normal registered paths');need(all(d[k] is False for k in ['native_reset_derived','native_E8_induction','selected_pair','physical_D_map_defined']),'physical nonclaims preserved','semantic_checks')
 return dict(export_sha256=hashlib.sha256(raw).hexdigest(),triple_operator_comparisons=2560,inner_relation_comparisons=1280,same_grade_comparisons=1200,cases=case_results,centralizer_dimension=dim,centralizer_Killing_rank=KK.rank(),restriction_real_rank=rr['real_rank'],reset_real_rank=reset['rank'],actual_object_parent_checks=0,scope='actual Java identities are separate; independent exported arithmetic is not object provenance')
