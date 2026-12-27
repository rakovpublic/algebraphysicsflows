"""Final-only independent actual-pair branch/defect/root-group arithmetic.
Called by independent111.py in ONE combined invocation. No Java/producer call.
Accepted native source tensors are input parents, not reclassified by old suites.
"""
import json,hashlib
from functools import lru_cache
import sympy as S

def verify(path,target,ck):
 d=json.loads(open(path).read());ck(len(d['cases'])==8 and len(d['full_defects'])==7 and len(d['equivalence'])==4,'complete written continuation control cohort, not a partial export');stats={'matrix_identities':0,'matrix_entries_compared':0,'direct_opposite_pairs':0,'direct_same_sign_pairs':0,'private_parent_checks':0}
 def eq(A,B,why):
  ck(A.shape==B.shape,why+' carrier');D=(A-B).applyfunc(S.expand);ck(D==S.zeros(*D.shape),why);stats['matrix_identities']+=1;stats['matrix_entries_compared']+=A.rows*A.cols
 def qm(a):return S.SparseMatrix([[S.Rational(v[0])+S.I*S.Rational(v[1]) for v in row] for row in a])
 rad=[S.Rational(x) for x in d['radicands']]
 def fm(a):
  nr=len(a);nc=len(a[0]) if nr else 0;v={}
  for i,row in enumerate(a):
   for j,co in enumerate(row):
    z=S.expand(sum((S.Rational(c[0])+S.I*S.Rational(c[1]))*S.sqrt(S.prod(rad[k] for k in range(len(rad)) if mask>>k&1)) for mask,c in enumerate(co)))
    if z!=0:v[i,j]=z
  return S.SparseMatrix(nr,nc,v)
 def expand(A):return A.applyfunc(S.expand)
 roots=target['roots'];co=target['root_coefficients'];cart=target['cartan'];ids={tuple(x):i for i,x in enumerate(roots)};g=target['grades'];brackets={}
 # This complete table was already recomputed independently by the enclosing
 # target driver from Euclidean roots and the cocycle before this call.
 for x,y,z,c in target['brackets']:brackets.setdefault((x,y),{})[z]=S.Integer(c)
 @lru_cache(None)
 def br(x,y):
  if x==y:return {}
  if x>y:return {z:-c for z,c in br(y,x).items()}
  return brackets.get((x,y),{})
 def vec(gs,A,j):return {v:A[i,j] for i,v in enumerate(gs) if A[i,j]!=0}
 def bv(a,b):
  out={}
  for x,u in a.items():
   for y,v in b.items():
    for z,c in br(x,y).items():out[z]=out.get(z,0)+c*u*v
  return {z:S.expand(v) for z,v in out.items() if S.expand(v)!=0}
 def vm(v,gs):
  ck(set(v)<=set(gs),'no omitted actual bracket/central component');pos={x:i for i,x in enumerate(gs)};return S.SparseMatrix(len(gs),1,{(pos[x],0):v for x,v in v.items()})
 def act(z,gs,A):return S.SparseMatrix.hstack(*(vm(bv(z,vec(gs,A,j)),gs) for j in range(A.cols)))
 def embed(old,A,new):
  out=S.zeros(len(new),A.cols);pos={x:i for i,x in enumerate(new)}
  for i,x in enumerate(old):out[pos[x],:]=A[i,:]
  return S.SparseMatrix(out)
 def neg(r):return ids[tuple(-v for v in roots[r])]
 P=qm(d['P']);C=qm(d['source_C']);dm=list(map(qm,d['Dminus']));dp=list(map(qm,d['Dplus']));Q=qm(d['source_Q']);DC=qm(d['delta_coordinates']);gens=d['inner_generators']
 ck(len(dm)==len(dp)==256,'distinct complete actual native pair operator tensors');ck(P.rank()==16 and C.rank()==16,'actual source trace and native/Fock map nonsingular')
 BI=S.SparseMatrix.hstack(*(S.Matrix(list(dp[16*i+j])+list(-dm[16*i+j])) for i,j in gens))
 ck(BI.shape==(512,46) and BI.rank()==46,'actual native inner basis, not46-dimensional relabelling')
 for k in range(256):
  eq(BI*DC[:,k],S.Matrix(list(dp[k])+list(-dm[k])),'every actual source delta relation');i,j=divmod(k,16);ck(P[i,j]==S.trace(dp[k]),'native trace normalization');eq(dp[k].T*P,P*dm[k],'source bilinear duality on both distinct grades')
 # Independently construct just the Fock coordinates of the accepted45 action.
 # No CAR/Schur/990/type census is rerun.
 creators=[];ann=[]
 for k in range(5):
  M=S.zeros(32);N=S.zeros(32)
  for mask in range(32):
   sign=(-1)**((mask&((1<<k)-1)).bit_count())
   if not mask>>k&1:M[mask|(1<<k),mask]=sign
   if mask>>k&1:N[mask^(1<<k),mask]=sign
  creators.append(M);ann.append(N)
 ev=[i for i in range(32) if i.bit_count()%2==0];gamma=[creators[i]+ann[i] for i in range(5)]+[S.I*(creators[i]-ann[i]) for i in range(5)];compact=[(gamma[i]*gamma[j])[ev,ev] for i in range(10) for j in range(i+1,10)]
 Ci=C.inv();Pti=P.T.inv()
 for t,A in enumerate(compact):
  minus=C*A*Ci;plus=-Pti*minus.T*P.T;eq(BI*Q[:,t],S.Matrix(list(plus)+list(minus)),'actual source Clifford/inner/D5 square')
 eq(BI*Q[:,45],S.Matrix(list(S.eye(16))+list(-S.eye(16))),'actual source E_J, no grading scale presumed');ck(Q.det()!=0,'native D5 plus grading-center split')
 par=target['pieces'];parts={x['grade']:x['roots'] for x in par};mi1=[x+8 for x in parts[-1]];pi1=[neg(x)+8 for x in parts[-1]];mi3=[x+8 for x in parts[3]];pi3=[neg(x)+8 for x in parts[3]];zero=list(range(8))+[r+8 for r in parts[0]];mixminus=mi1+mi3;mixplus=pi1+pi3;mixzero=zero+[r+8 for r in parts[-4]+parts[4]]
 def H(mi,pi):return S.diag(*(sum(v for z,v in br(x,pi[i]).items() if z<8 and co[x-8][z]) / sum(co[x-8][z] for z in br(x,pi[i]) if z<8 and co[x-8][z]) for i,x in enumerate(mi)))
 # Use a single nonzero Cartan coordinate, keeping cocycle signs exactly.
 def pairing(mi,pi):return S.diag(*(next(v/S.Integer(co[x-8][z]) for z,v in br(x,pi[i]).items() if z<8 and co[x-8][z]) for i,x in enumerate(mi)))
 E=S.SparseMatrix(d['evaluation']);SS=fm(d['spin_to_native']).inv()*C.inv();B1=[];F1=[]
 for i in range(3):
  e=S.eye(3)[:,i];B1.append(expand(E*S.kronecker_product(SS,e)));F1.append(expand(pairing(mi1,pi1).inv()*E*S.kronecker_product(SS.inv().T*P.T,e)))
 hh={(x['reference_grade'],x['grade']):x for x in target['homs']};ck(d['homogeneous_branches']==[[k,e,len(hh[-1,-e*k]['basis']),len(hh[1,e*k]['basis'])] for k in [1,3] for e in [1,-1]],'complete actual-source homogeneous branch table after native fixed-j square');B3=None
 for basis in hh[-1,-1]['basis']:
  N=qm(basis).T*B1[0]
  if N.rank()==16:B3=expand(qm(hh[-1,3]['basis'][0])*N);break
 ck(B3 is not None,'actual native minus-to-reference-to-degree3 intertwiner');F3=expand(pairing(mi3,pi3).inv()*B3.inv().T*P.T)
 def measured_alpha(mi,pi,M,F):
  for i in range(16):
   for j in range(16):
    z=bv(vec(pi,F,i),vec(mi,M,j));actual=act(z,mi,M);expected=-M*dm[16*i+j]
    for r,c in expected.todok():
     if expected[r,c]!=0:return S.simplify(actual[r,c]/expected[r,c])
  raise AssertionError('no nonzero parent-bound normalization component')
 alpha1=measured_alpha(mi1,pi1,B1[0],F1[0]);alpha3=measured_alpha(mi3,pi3,B3,F3);ck(alpha1==alpha3 and alpha1!=0,'same nonzero normalization derived in BOTH actual homogeneous branches')
 BM=[embed(mi1,M,mixminus) for M in B1]+[embed(mi3,B3,mixminus)];BF=[embed(pi1,F/alpha1,mixplus) for F in F1]+[embed(pi3,F3/alpha3,mixplus)]
 rb=S.zeros(len(zero),45)
 for j,r in enumerate(target['d5_roots']):rb[zero.index(r+8),j]=1
 for j,r in enumerate(target['d5_simple']):
  for i in range(8):rb[i,40+j]=co[r][i]
 wanted=S.SparseMatrix(rb*fm(d['native_lie_coordinates']).inv());casedata=[]
 def coeff4(case,key):
  v=fm(case[key]);out=S.zeros(4,1);off=3 if case['branch']=='REVERSED_THREE' else 0;out[off:off+v.rows,0]=v;return out
 for n,case in enumerate(d['cases']):
  b=case['branch'];mi,pi,zi=case['negative'],case['positive'],case['zero'];u=fm(case['u']);p=fm(case['phi']);s=S.expand((p.T*u)[0]);M=fm(case['M']);F=fm(case['F']);Z=fm(case['Z']);GH=fm(case['H']);aa=fm(case['alpha'])[0]
  if b=='STRICT_ONE':bs,fs,al,mm,pp,zz=B1,F1,alpha1,mi1,pi1,zero
  elif b=='REVERSED_THREE':bs,fs,al,mm,pp,zz=[B3],[F3],alpha3,mi3,pi3,zero
  else:bs,fs,al,mm,pp,zz=BM,BF,S.Integer(1),mixminus,mixplus,mixzero
  ck(mi==mm and pi==pp and zi==zz,'actual complete branch carriers and signs');eq(M,expand(sum((u[i]*bs[i] for i in range(len(bs))),S.zeros(len(mi),16))),'complete negative coefficient evaluation');eq(F,expand(sum((p[i]*fs[i]/al for i in range(len(fs))),S.zeros(len(pi),16))),'complete independent positive coefficient evaluation');ck(aa==al,'normalization measured, not fitted');ck(fm(case['contraction'])[0]==s,'field-valued bilinear contraction')
  eq(Z*Q[:,0:45],expand(s*embed(zero,wanted,zi)),'full fixed-D5 projection is contraction times j');eq(GH,expand(Z*Q[:,45]),'source grading element pulled through actual inner coordinates');eq(act(vec(zi,GH,0),mi,M),expand(-s*M),'negative grading action');eq(act(vec(zi,GH,0),pi,F),expand(s*F),'positive grading action')
  pairs=[];td=rd=sg=0
  for i in range(16):
   for j in range(16):
    k=16*i+j;z=bv(vec(pi,F,i),vec(mi,M,j));zz=vm(z,zi);pairs.append(zz);stats['direct_opposite_pairs']+=1
    am=expand(act(z,mi,M)+M*dm[k]);ap=expand(act(z,pi,F)-F*dp[k]);td+=int(am!=S.zeros(*am.shape));td+=int(ap!=S.zeros(*ap.shape));rd+=int(expand(zz-Z*DC[:,k])!=S.zeros(len(zi),1))
    eq(am,expand((1-s)*M*dm[k]),'universal full negative triple residual');eq(ap,expand((s-1)*F*dp[k]),'universal full positive triple residual')
  for i in range(16):
   for j in range(i+1,16):sg+=bool(bv(vec(mi,M,i),vec(mi,M,j)));sg+=bool(bv(vec(pi,F,i),vec(pi,F,j)));stats['direct_same_sign_pairs']+=2
  ck(case['defects']==[td,rd,sg],'all actual same/opposite/relation defects independently reconstructed');ck(case['closed']==(td==rd==sg==0) and case['fixed']==(s==1) and case['embedding']==(s==1),'necessity/sufficiency, including zero and zero-contraction strata')
  if s==1:ck(M.rank()==F.rank()==16 and Z.rank()==46,'actual injective factored78 image')
  casedata.append(dict(M=M,F=F,Z=Z,H=GH,mi=mi,pi=pi,zi=zi,pairs=S.SparseMatrix.hstack(*pairs),s=s,u=coeff4(case,'u'),p=coeff4(case,'phi')))
 # Full free F0 equations; construct every central basis column independently.
 cc=qm(target['centralizer_cartan'])
 for case in d['full_defects']:
  r=casedata[case['case']];mixed=d['cases'][case['case']]['branch']=='MIXED';rs=target['a2_roots']+(parts[-4]+parts[4] if mixed else []);B=S.zeros(len(r['zi']),3+len(rs))
  for i in range(8):B[r['zi'].index(i),:3]=cc[i,:]
  for j,x in enumerate(rs):B[r['zi'].index(x+8),3+j]=1
  eq(fm(case['basis']),B,'complete free centralizer coefficient basis, no dimension subtraction');center=B*fm(case['center']);Z=expand(S.SparseMatrix.hstack(embed(zero,wanted,r['zi']),center)*Q.inv());opp=expand(r['pairs']-Z*DC);am=expand(act(vec(r['zi'],center,0),r['mi'],r['M'])+r['M']);ap=expand(act(vec(r['zi'],center,0),r['pi'],r['F'])-r['F']);eq(fm(case['Z']),Z,'general fixed-j F0 with free central image');eq(fm(case['opposite']),opp,'ALL opposite/A2/central/delta residual coefficients');eq(fm(case['minus']),am,'both-action negative free-center defects');eq(fm(case['plus']),ap,'both-action positive free-center defects');ck(case['closed']==(opp==S.zeros(*opp.shape) and am==S.zeros(*am.shape) and ap==S.zeros(*ap.shape)),'full free-center closure verdict from exact equations')
 # Actual elementary matrices integrate ALL twelve target-centralizer roots.
 action={};positions=set()
 for root in d['root_action']:
  r=root['root'];A=fm(root['A']);nz=list(A.todok());ck(len(nz)==1 and nz[0]==(root['row'],root['column']) and root['row']!=root['column'],'actual root elementary matrix');positions.add(nz[0]);action[r]=A
  for j in range(4):
   eq(act({r+8:S.Integer(1)},mixminus,BM[j]),expand(sum((A[k,j]*BM[k] for k in range(4)),S.zeros(64,16))),'all actual root actions on native minus coefficient basis');eq(act({r+8:S.Integer(1)},mixplus,BF[j]),expand(-sum((A[j,k]*BF[k] for k in range(4)),S.zeros(64,16))),'actual dual root action on distinct plus basis')
 ck(positions=={(i,j) for i in range(4) for j in range(4) if i!=j},'full faithful elementary SL4, not Lie dimension as group transitivity')
 # No extra component or finite kernel: the two64s generate E8, and a
 # nonzero invariant four-multiplicity tensor forces determinant ONE for ANY
 # pointwise-D5 ambient automorphism (not only the connected root subgroup).
 initial=set(mixminus+mixplus);generated=set(initial)
 for x,y,z,c in target['brackets']:
  if x in initial and y in initial:generated.add(z)
 ck(len([x for x in generated if x>=8])==d['generated_root_directions']==240,'actual complete target generation, no hidden group kernel');Cgen=S.Matrix.hstack(*(S.Matrix(co[x-8]) for x in initial));ck(Cgen.rank()==d['generated_cartan_rank']==8,'generated Cartan span, no dense248 representation')
 p0,q0,r0,s0=d['quartic_roots']
 for j,x in enumerate([p0,q0,r0,s0]):ck(any(BM[j][mixminus.index(x+8),c]!=0 for c in range(16)),'actual quartic roots in ordered multiplicity supports')
 z=bv(bv({p0+8:1},{q0+8:1}),bv({r0+8:1},{s0+8:1}));h=roots[d['quartic_h']];value=sum(v*sum(u*w for u,w in zip(target['simple'][i],h))/4 for i,v in z.items() if i<8);ck(value==d['quartic_value'] and value!=0,'actual nonzero determinant-volume quartic excludes GL4/disconnected enlargement')
 def stab(u,p,grading,images):
  P=u*p.T;rows=[]
  for i in range(4):
   for j in range(4):
    X=S.zeros(4);X[i,j]=1;v=[S.trace(X)]
    if grading:v +=[X[k,3] for k in range(3)]+[X[3,k] for k in range(3)]
    v+=list(X*P-P*X) if images else list(X*u)+list(p.T*X)
    rows.append(v)
  return S.SparseMatrix(rows).T
 for case in d['equivalence']:
  r,t=casedata[case['from']],casedata[case['to']];A=fm(case['A']);ck(S.simplify(A.det())==1,'field-rational SL4 transporter determinant');eq(A*r['u'],t['u'],'vector covariance');eq(r['p'].T*A.inv(),t['p'].T,'covector covariance, never Hermitian');P=r['u']*r['p'].T;eq(fm(case['P']),P,'marked source versus image projector');eq(fm(case['P_to']),t['u']*t['p'].T,'target image projector');ck(case['same_image']==(P==t['u']*t['p'].T),'exact image quotient, not marked-map identification')
  product=S.eye(4)
  for st in case['steps']:
   X=S.eye(4)+fm(st['parameter'])[0]*action[st['root']];eq(X-S.eye(4),fm(st['coefficient'])[0]*S.eye(4)[:,st['row']]*S.eye(4)[st['column'],:],'actual root parameter/elementary coefficient');product=expand(product*X)
  eq(product,A,'complete actual root-exponential transporter product');eq(expand(A*P*A.inv()),t['u']*t['p'].T,'image covariance')
  for key,images in [('marked_stabilizer',False),('image_stabilizer',True)]:
   T=stab(r['u'],r['p'],case['grading'],images);B=fm(case[key]);eq(T*B,S.zeros(T.rows,B.cols),'actual full stabilizer equations');ck(T.rank()+B.cols==16 and B.rank()==B.cols,'complete stabilizer kernel, not dimension guess')
  T=stab(r['u'],r['p'],False,False);ck(16-T.rank()==8,'full E8 centralizer constrained inside full D5 centralizer');Z=fm(case['centralizer']);gs=case['centralizer_carrier'];ck(gs==mixzero and Z.rank()==8,'independent actual full centralizer basis');M=embed(r['mi'],r['M'],mixminus);F=embed(r['pi'],r['F'],mixplus)
  for j in range(8):eq(act(vec(gs,Z,j),mixminus,M),S.zeros(64,16),'full E8 centralizer acts zero on minus');eq(act(vec(gs,Z,j),mixplus,F),S.zeros(64,16),'full E8 centralizer acts zero on plus')
  central=S.zeros(len(gs),15)
  for i in range(8):central[gs.index(i),:3]=cc[i,:]
  for j,x in enumerate(target['centralizer_roots']):central[gs.index(x+8),3+j]=1
  ck(S.SparseMatrix.hstack(central,Z).rank()==15,'computed vectors belong to actual full D5 centralizer, enabling completeness argument')
  # E_J formula is a consequence of brackets, independently compared afterwards.
  for rr in [r,t]:
   W=(S.eye(4)-4*rr['u']*rr['p'].T)/3;GH=embed(rr['zi'],rr['H'],mixzero);eq(act(vec(mixzero,GH,0),mixminus,S.SparseMatrix.hstack(*(BM[j][:,0] for j in range(4)))),S.SparseMatrix.hstack(*(BM[j][:,0] for j in range(4)))*W,'bracket-derived entire grading image (I-4P)/3 on faithful multiplicity4')
 # Actual supplied source anti-linear reversal transported to its image only.
 r=casedata[d['reversal_case']];kp=qm(d['source_kp']);km=qm(d['source_km']);T=fm(d['source_reversal_inner']);eq(kp*km,S.eye(16),'old signed source reversal involution on actual carriers');eq(T*T,S.eye(46),'old source inner reversal involution')
 for t,(i,j) in enumerate(gens):
  pp=km*(-dm[16*i+j])*kp;mm=kp*dp[16*i+j]*km;eq(BI*T[:,t],S.Matrix(list(pp)+list(mm)),'actual source inner reversal, not copied carrier')
 Rmp=fm(d['reversal_mp']);Rpm=fm(d['reversal_pm']);R0=fm(d['reversal_inner']);eq(Rmp*r['M'].conjugate(),r['F']*km,'actual target-image minus-to-plus anti-linear square');eq(Rpm*r['F'].conjugate(),r['M']*kp,'actual target-image plus-to-minus anti-linear square');eq(R0*r['Z'].conjugate(),r['Z']*T,'actual target-image inner reversal');eq(R0*r['H'].conjugate(),-r['H'],'actual target-image grading sign reversal')
 # Actual AMBIENT root reversal and its explicitly computed K-linear source
 # automorphism are a separate marking from the original anti-linear kappa.
 mp=fm(d['ambient_source_mp']);pm=fm(d['ambient_source_pm']);T0=fm(d['ambient_source_inner']);RT=fm(d['ambient_target_inner']);targetRT=S.zeros(len(r['zi']))
 for j,x in enumerate(r['zi']):targetRT[r['zi'].index(x if x<8 else neg(x-8)+8),j]=-1 if x<8 else 1
 eq(RT,targetRT,'actual ambient target root/Cartan reversal, no hypothetical sign');eq(r['F']*mp,r['M'],'actual ambient reversal/minus source square');eq(r['M']*pm,r['F'],'actual ambient reversal/plus source square');eq(r['Z']*T0,targetRT*r['Z'],'all actual ambient/source inner squares');eq(mp*pm,S.eye(16),'source K-linear reversal involutive');eq(T0*T0,S.eye(46),'source inner reversal involutive')
 for i in range(16):
  for j in range(16):
   rhs=S.zeros(46,1)
   for a in range(16):
    for b in range(16):
     if pm[a,i] and mp[b,j]:rhs-=pm[a,i]*mp[b,j]*DC[:,16*b+a]
   eq(T0*DC[:,16*i+j],expand(rhs),'actual K-linear source reversal preserves full signed delta product')
 ck('NOT_NATIVE_KAPPA' in d['ambient_marking'],'linear transported reversal not silently native anti-linear kappa','semantic_checks')
 for key in ['native_E8_induction','physical_family_three','physical_full_D_map']:ck(d[key] is False,'no physical/source-history promotion '+key,'semantic_checks')
 ck(d['native_pair_bridge_consumed'] is True and d['finite_native_pair_external_extension_solved'] is True,'native extension claims only after actual tensor/equation checks','semantic_checks');ck(d['nodes']==65,'same accepted graph plus six S111 nodes, including native source interaction/reduction','semantic_checks')
 stats.update({'cases':len(d['cases']),'full_free_center_cases':len(d['full_defects']),'integrated_equivalences':len(d['equivalence']),'alpha_one':str(alpha1),'alpha_three':str(alpha3),'field':'Q(i) with actual exported supported radical generators '+str(rad),'scope':'FIELD_VALUED_FIXED_D5_HOMOGENEOUS_AND_MIXED_EXTERNAL_EXTENSIONS; full pointwise D5 centralizer from elementary action/determinant quartic/faithful generation; actual ambient K-linear reversal with explicit source marking and separate image anti-linear kappa; NO_NATIVE_E8_INDUCTION_OR_PHYSICAL_SM_CLOSURE','export_sha256':hashlib.sha256(open(path,'rb').read()).hexdigest()})
 return stats
