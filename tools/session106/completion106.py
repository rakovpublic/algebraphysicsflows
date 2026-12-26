#!/usr/bin/env python3
"""Single final S106 affected-regression + continuation arithmetic/semantic gate.
No Java producer verdict is accepted as an arithmetic proof. New multiquadratic
exports are recomputed over exact Gaussian rationals in an independent field.
"""
import sys,json,csv,ast,re,hashlib,subprocess,itertools,math
from pathlib import Path
from fractions import Fraction as F
from functools import lru_cache
out=Path(sys.argv[1]);receipt=Path(sys.argv[2]);root=Path(__file__).resolve().parents[2]
receipt.parent.mkdir(parents=True,exist_ok=True)
oldreceipt=receipt.with_name('AFFECTED_ORIGINAL_INDEPENDENT.json')
old=subprocess.run([sys.executable,str(Path(__file__).with_name('independent106.py')),str(out),str(oldreceipt)],capture_output=True,text=True)
oldrecord=json.loads(oldreceipt.read_text()) if oldreceipt.exists() else {'failed':1,'error':old.stderr}
errors=[];scalar_checks=0;matrix_equations=0;entries_compared=0

def ck(b,s):
 global scalar_checks
 scalar_checks+=1
 if not b:errors.append(s)
records=[json.loads(x) for x in (out/'COMPLETION_MATRICES.jsonl').read_text().splitlines()]
primes=[int(x) for x in records.pop(0)['field']];degree=1<<len(primes)
z=(F(0),F(0));o=(F(1),F(0));Z=tuple(z for _ in range(degree));O=(o,)+Z[1:]
def scalar(a=0,b=0):return ((F(a),F(b)),)+Z[1:]
I=scalar(0,1)
@lru_cache(maxsize=32768)
def add(a,b):return tuple((x[0]+y[0],x[1]+y[1]) for x,y in zip(a,b))
def neg(a):return tuple((-x,-y) for x,y in a)
def sub(a,b):return add(a,neg(b))
factors=[]
for mask in range(degree):
 p=1
 for j,q in enumerate(primes):
  if mask>>j&1:p*=q
 factors.append(p)
ck(len(primes)<=6 and all(math.isqrt(v)**2!=v for v in factors[1:]),'independent multiquadratic square classes and six-generator bound')
@lru_cache(maxsize=65536)
def mul(a,b):
 if a==Z or b==Z:return Z
 if a==O:return b
 if b==O:return a
 c=[[F(0),F(0)] for _ in range(degree)]
 for i,(x,y) in enumerate(a):
  if x or y:
   for j,(u,v) in enumerate(b):
    if u or v:
     f=factors[i&j];c[i^j][0]+=(x*u-y*v)*f;c[i^j][1]+=(x*v+y*u)*f
 return tuple(map(tuple,c))
def bar(a):return tuple((x,-y) for x,y in a)
@lru_cache(maxsize=4096)
def inv(a):
 active=[i for i,x in enumerate(a) if x!=z]
 if not active:raise ZeroDivisionError('zero field element')
 mask=0
 for i in active:mask|=i
 if not mask:
  x,y=a[0];d=x*x+y*y;return scalar(x/d,-y/d)
 bit=1<<(mask.bit_length()-1);conj=tuple((-x,-y) if i&bit else (x,y) for i,(x,y) in enumerate(a));norm=mul(a,conj)
 assert all(norm[i]==z for i in range(degree) if i&bit)
 return mul(conj,inv(norm))
def div(a,b):return mul(a,inv(b))
def zero(r,c):return [[Z for _ in range(c)] for _ in range(r)]
def eye(n):return [[O if i==j else Z for j in range(n)] for i in range(n)]
def trans(a):return list(map(list,zip(*a)))
def conj(a):return [[bar(x) for x in row] for row in a]
def adj(a):return trans(conj(a))
def scale(a,c):return [[mul(x,c) for x in row] for row in a]
def plus(a,b):return [[add(x,y) for x,y in zip(r,s)] for r,s in zip(a,b)]
def minus(a,b):return plus(a,scale(b,scalar(-1)))
def mm(a,b):
 c=zero(len(a),len(b[0]));sparse=[[(j,x) for j,x in enumerate(row) if x!=Z] for row in b]
 for i,row in enumerate(a):
  for k,x in enumerate(row):
   if x!=Z:
    for j,y in sparse[k]:c[i][j]=add(c[i][j],mul(x,y))
 return c
def eq(a,b,s):
 global matrix_equations,entries_compared
 matrix_equations+=1
 if len(a)!=len(b) or any(len(r)!=len(t) for r,t in zip(a,b)):errors.append(s+' (shape)');return
 entries_compared+=sum(map(len,a))
 if a!=b:
  mismatch=next((i,j) for i in range(len(a)) for j in range(len(a[0])) if a[i][j]!=b[i][j]);errors.append(s+' at '+str(mismatch))
def inverse(a):
 n=len(a);m=[row[:]+e for row,e in zip(a,eye(n))]
 for j in range(n):
  p=next(i for i in range(j,n) if m[i][j]!=Z);m[j],m[p]=m[p],m[j];m[j]=[mul(x,inv(m[j][j])) for x in m[j]]
  for i in range(n):
   if i!=j and m[i][j]!=Z:
    v=m[i][j];m[i]=[sub(x,mul(v,y)) for x,y in zip(m[i],m[j])]
 return [row[n:] for row in m]
def rank(a):
 if not a:return 0
 m=[row[:] for row in a];r=0
 for j in range(len(m[0])):
  p=next((i for i in range(r,len(m)) if m[i][j]!=Z),None)
  if p is None:continue
  m[r],m[p]=m[p],m[r];m[r]=[mul(x,inv(m[r][j])) for x in m[r]]
  for i in range(r+1,len(m)):
   if m[i][j]!=Z:
    v=m[i][j];m[i]=[sub(x,mul(v,y)) for x,y in zip(m[i],m[r])]
  r+=1
  if r==len(m):break
 return r
def kernel(a,n):
 m=[row[:] for row in a];pivots=[];r=0
 for j in range(n):
  p=next((i for i in range(r,len(m)) if m[i][j]!=Z),None)
  if p is None:continue
  m[r],m[p]=m[p],m[r];d=m[r][j];m[r]=[mul(x,inv(d)) for x in m[r]]
  for i in range(len(m)):
   if i!=r and m[i][j]!=Z:
    v=m[i][j];m[i]=[sub(x,mul(v,y)) for x,y in zip(m[i],m[r])]
  pivots.append(j);r+=1
  if r==len(m):break
 free=[j for j in range(n) if j not in pivots];B=zero(n,len(free))
 for c,j in enumerate(free):
  B[j][c]=O
  for row,p in enumerate(pivots):B[p][c]=neg(m[row][j])
 return B
def trace(a):
 s=Z
 for i in range(len(a)):s=add(s,a[i][i])
 return s
def kron(a,b):return [[mul(a[i//len(b)][j//len(b[0])],b[i%len(b)][j%len(b[0])]) for j in range(len(a[0])*len(b[0]))] for i in range(len(a)*len(b))]
def block(ms):
 rows=sum(map(len,ms));cols=sum(len(a[0]) for a in ms);c=zero(rows,cols);r=s=0
 for a in ms:
  for i in range(len(a)):
   for j in range(len(a[0])):c[r+i][s+j]=a[i][j]
  r+=len(a);s+=len(a[0])
 return c
def det(a):
 n=len(a)
 if not n:return O
 if n==1:return a[0][0]
 s=Z
 for j,x in enumerate(a[0]):
  if x!=Z:
   term=mul(x,det([[row[k] for k in range(n) if k!=j] for row in a[1:]]));s=add(s,term if j%2==0 else neg(term))
 return s
def wedge(a,d):
 sets=list(itertools.combinations(range(len(a)),d));return [[det([[a[i][j] for j in v] for i in u]) for v in sets] for u in sets]
def even_group(a):return block([wedge(a,d) for d in range(0,len(a)+1,2)])
def basis_from_cols(rows,indices):
 a=zero(rows,len(indices))
 for j,i in enumerate(indices):a[i][j]=O
 return a
M={}
for record in records:
 r,c=record['rows'],record['cols'];xs=[tuple((F(z[0]),F(z[1])) for z in v) for v in record['entries']]
 ck(all(len(x)==degree for x in xs) and len(xs)==r*c,'canonical field/matrix masks '+record['id']);ck(record['id'] not in M,'unique export '+record['id']);M[record['id']]=[xs[i*c:(i+1)*c] for i in range(r)]
ctx=json.loads((out/'COMPLETION_CONTEXT.json').read_text());oldctx=json.loads((out/'CONTEXT.json').read_text())
oldM={}
for line in (out/'MATRICES.tsv').read_text().splitlines():
 if line.startswith('#'):continue
 ident,r,c,text=line.split('\t');r=int(r);c=int(c);xs=[scalar(*x.split(',')) for x in text.split(';')];oldM[ident]=[xs[i*c:(i+1)*c] for i in range(r)]
rr=list(csv.DictReader((out/'ROOTS.tsv').open(),delimiter='\t'));roots=[ast.literal_eval(x['coordinates']) for x in rr];grades=[int(x['grade']) for x in rr];qroots=[i for i,g in enumerate(grades) if g==-1];dr=[i for i,r in enumerate(roots) if not any(r[5:])];ds=[i for i in oldctx['levi_simple'] if i in dr];ar=[i for i,r in enumerate(roots) if not any(r[:5]) and grades[i]==0]
E=M['quotient_E'];Ei=inverse(E);copies=ctx['families'];spin_dim=len(E)//copies
spin_ops=[oldM['spinor_'+str(i)] for i in range(len(dr))]
weights=[]
for i in range(spin_dim):
 row=next(j for j in range(len(E)) if E[j][i*copies]!=Z);weights.append(roots[qroots[row]][:5])
for r in ds:
 h=zero(spin_dim,spin_dim)
 for i,w in enumerate(weights):h[i][i]=scalar(F(sum(x*y for x,y in zip(roots[r][:5],w)),4))
 spin_ops.append(h)
# Construct actual bitmask Clifford matrices independently.
def fermion(bit,create):
 a=zero(32,32)
 for mask in range(32):
  if bool(mask>>bit&1)!=create:
   target=mask^(1<<bit);a[target][mask]=scalar(-1 if (mask&((1<<bit)-1)).bit_count()%2 else 1)
 return a
cre=[fermion(i,True) for i in range(5)];ann=[fermion(i,False) for i in range(5)]
masks=[sum(1<<i for i in s) for d in (0,2,4) for s in itertools.combinations(range(5),d)]
Tf=M['spin_fock'];Tfi=inverse(Tf)
for j,rid in enumerate(dr):
 ids=[i for i,x in enumerate(roots[rid][:5]) if x];a,b=ids;full=mm(ann[a] if roots[rid][a]>0 else cre[a],ann[b] if roots[rid][b]>0 else cre[b]);standard=[[full[i][j] for j in masks] for i in masks];actual=mm(Tf,mm(spin_ops[j],Tfi));row,col=next((i,j) for i in range(16) for j in range(16) if standard[i][j]!=Z);ratio=div(actual[row][col],standard[row][col]);ck(ratio!=Z,'nonzero actual root scale');eq(actual,scale(standard,ratio),'root-specific Clifford square '+str(j))
for prefix in ('','target_'):
 native=M[prefix+'spin_native'];co=M[prefix+'native_coordinates'];eq(native,mm(M[prefix+'native_fock'],Tf),prefix+'actual Fock/native composite');eq(M['spin_exterior_target' if prefix else 'spin_exterior'],mm(inverse(M[prefix+'comparison']),native),prefix+'actual S89/exterior composite')
 for j,X in enumerate(spin_ops):
  image=zero(16,16)
  for i in range(45):image=plus(image,scale(M['native_spin_'+str(i)],co[i][j]))
  eq(mm(native,X),mm(image,native),prefix+'actual D5/native span '+str(j))
Rx=M['spin_exterior'];Rxi=inverse(Rx);smCo=M['sm_coordinates'];Q=[]
for j in range(12):
 x=mm(Rxi,mm(M['exterior_SM_'+str(j)],Rx));declared=zero(16,16)
 for i,S in enumerate(spin_ops):declared=plus(declared,scale(S,smCo[i][j]))
 eq(x,declared,'actual SM to D5 Lie coordinates '+str(j));actual=mm(E,mm(kron(x,eye(copies)),Ei));Q.append(actual);eq(actual,M['quotient_SM_'+str(j)],'actual quotient SM action '+str(j))
blocks=ctx['blocks'];sector_indices=[]
for b,(p,q,d,charge) in enumerate(blocks):
 ids=[i for i,m in enumerate(masks) if (m&7).bit_count()==p and (m>>3).bit_count()==q];sector_indices.append(ids);B=M['sector_B_'+str(b)];ee=M['sector_E_'+str(b)];ck(len(ids)==d,'calculated exterior sector dimension')
 for j in range(12):
  small=mm(ee,mm(kron(M['simple_'+str(b)+'_'+str(j)],eye(copies)),inverse(ee)));eq(mm(Q[j],B),mm(B,small),'quotient sector/evaluation '+str((b,j)))
# Heterogeneous linear arrows and curvature.
for edge in range(2):
 p='edge_'+str(edge)+'_';w=M[p+'w'];r=M[p+'r'];h=M[p+'h'];k=M[p+'k'];eq(r,even_group(w),'actual exterior matter overlap '+str(edge));eq(h,block([w,trans(inverse(w))]),'actual vector scalar overlap '+str(edge));Js=M['scalar_J' if edge==0 else 'target_scalar_J'];Jt=M['target_scalar_J' if edge==0 else 'scalar_J'];eq(mm(h,Js),mm(Jt,conj(h)),'actual heterogeneous scalar reality '+str(edge));L=M[p+'lie']
 for j in range(12):
  X=M[('fundamental_SM_' if edge==0 else 'target_fundamental_SM_')+str(j)];image=mm(w,mm(X,inverse(w)));target=zero(5,5)
  for i in range(12):target=plus(target,scale(M[('target_fundamental_SM_' if edge==0 else 'fundamental_SM_')+str(i)],L[i][j]))
  eq(image,target,'actual heterogeneous Lie identification '+str((edge,j)))
 for b,ids in enumerate(sector_indices):
  J=basis_from_cols(16,ids);small=mm(trans(J),mm(r,J));Es=M[('sector_E_' if edge==0 else 'target_sector_E_')+str(b)];Et=M[('target_sector_E_' if edge==0 else 'sector_E_')+str(b)];A=M[p+'A_'+str(b)];eq(mm(inverse(Et),mm(A,Es)),kron(small,k),'every-entry common-K extraction '+str((edge,b)));Bs=M[('sector_B_' if edge==0 else 'target_sector_B_')+str(b)];Bt=M[('target_sector_B_' if edge==0 else 'sector_B_')+str(b)];Rs=M['spin_exterior' if edge==0 else 'spin_exterior_target'];Rt=M['spin_exterior_target' if edge==0 else 'spin_exterior'];full=mm(E,mm(kron(mm(inverse(Rt),mm(r,Rs)),k),Ei));eq(mm(Bt,A),mm(full,Bs),'actual quotient-derived ambient overlap '+str((edge,b)))
for suffix in ('r','h','k','spin'):eq(mm(M['edge_1_'+suffix],M['edge_0_'+suffix]),eye(len(M['edge_0_'+suffix])),'full signed cell '+suffix)
eq(M['connection_loop'],mm(M['edge_1_T'],M['edge_0_T']),'actual curved connection loop');ck(M['connection_loop']!=eye(3),'nonflat connection retained')
for j in range(2):
 gs=M['frame_g'+str(j)];gt=M['frame_g'+str(1-j)];eq(M['changed_T_'+str(j)],mm(gt,mm(M['edge_'+str(j)+'_T'],inverse(gs))),'actual connection endpoint frame '+str(j))
eq(M['reframed_k'],mm(M['frame_g1'],mm(M['edge_0_k'],inverse(M['frame_g0']))),'actual common-K frame change');eq(M['reframed_loop'],mm(M['frame_g0'],mm(M['connection_loop'],inverse(M['frame_g0']))),'actual curvature frame square')
for b,ids in enumerate(sector_indices):eq(M['reframed_E_'+str(b)],mm(M['sector_E_'+str(b)],kron(eye(len(ids)),inverse(M['frame_g0']))),'actual Hom/K evaluation reidentification '+str(b))
for j in range(2):
 delta=M['det_section_'+str(j)][0][0];target=M['det_section_'+str(1-j)][0][0];ck(target==mul(det(M['edge_'+str(j)+'_w']),delta),'actual determinant-line vector section '+str(j));ck(det(M['det_reduced_w_'+str(j)])==O,'actual physical determinant-one presentation '+str(j))
phase_delta=M['anti_phase_section'][0][0];ck(phase_delta==mul(det(M['anti_phase_w']),bar(phase_delta)) and phase_delta!=Z,'actual semilinear determinant-line section, not a ray');ck(det(M['anti_phase_reduced'])==O and det(M['phase_w'])!=O,'semilinear reduction works and nontrivial linear loop is obstructed')
# Tensor-line character and evaluated global trilinears, including conjugation.
def scalar_basis(piece):
 off=(0 if piece%2==0 else 5)+(0 if piece<2 else 3);d=3 if piece<2 else 2;return basis_from_cols(10,list(range(off,off+d)))
def contract(G,Y,u,v,h):
 n=len(Y);da=len(u)//n;db=len(v)//n;s=Z
 for rr in range(len(G)):
  for a in range(da):
   for b in range(db):
    for i in range(n):
     for j in range(n):s=add(s,mul(mul(G[rr][a*db+b],h[rr][0]),mul(Y[i][j],mul(u[a*n+i][0],v[b*n+j][0]))))
 return s
for sample in ctx['samples']:
 tag=sample['tag'];anti=sample['anti'];edge=sample['edge'];first,second,piece,ix=[sample[k] for k in ('first','second','piece','local_tensor')];prefix='anti_' if anti else 'edge_'+str(edge)+'_';r=even_group(M[prefix+'w']) if anti else M[prefix+'r'];h=M[prefix+'h'];k=M[prefix+'k'];B=scalar_basis(piece);hs=mm(trans(B),mm(h,B));firstB=basis_from_cols(16,sector_indices[first]);secondB=basis_from_cols(16,sector_indices[second]);ri=mm(trans(firstB),mm(r,firstB));rj=mm(trans(secondB),mm(r,secondB));G=M['gauge_'+str(ix)];Gt=G if anti else M['target_gauge_'+str(ix)];S=conj(G) if anti else G;pull=mm(trans(hs),mm(Gt,kron(ri,rj)));ii,jj=next((i,j) for i in range(len(S)) for j in range(len(S[0])) if S[i][j]!=Z);lam=div(pull[ii][jj],S[ii][jj]);eq(pull,scale(S,lam),'actual tensor-line character '+tag);Y=M[tag+'_Y'];Yt=scale(mm(trans(inverse(k)),mm(conj(Y) if anti else Y,inverse(k))),inv(lam));eq(Yt,M[tag+'_Yt'],'full tensor-line coefficient covariance '+tag);u,v,hh=[M[tag+'_'+x] for x in ('u','v','h')];us=mm(inverse(M['sector_E_'+str(first)]),u);vs=mm(inverse(M['sector_E_'+str(second)]),v);source=contract(G,Y,us,vs,hh);ut=mm(M[prefix+'A_'+str(first)],conj(u) if anti else u);vt=mm(M[prefix+'A_'+str(second)],conj(v) if anti else v);Ht=mm(hs,conj(hh) if anti else hh);Etfirst=M['sector_E_'+str(first) if anti else 'target_sector_E_'+str(first)];Etsecond=M['sector_E_'+str(second) if anti else 'target_sector_E_'+str(second)];value=contract(Gt,Yt,mm(inverse(Etfirst),ut),mm(inverse(Etsecond),vt),Ht);ck(value==M[tag+'_value'][0][0] and value!=Z,'actual nonzero ambient target value '+tag);ck(value==(bar(source) if anti else source),'heterogeneous/semilinear evaluated square '+tag)
ck(len(ctx['samples'])==8,'all four generated doublet tensors in both linear and semilinear domains')
eq(mm(M['anti_k'],conj(M['anti_k'])),eye(3),'semilinear family cell');epsilon=[[Z,O],[scalar(-1),Z]]
for j in range(2):eq(mm(trans(M['edge_'+str(j)+'_spin']),mm(epsilon,M['edge_'+str(j)+'_spin'])),epsilon,'actual Lorentz epsilon '+str(j))
neutral=next(i for i,b in enumerate(blocks) if all(M['simple_'+str(i)+'_'+str(j)]==zero(b[2],b[2]) for j in range(12)))
for r in range(4):
 Y=M['majorana_M_'+str(r)];Yt=M['majorana_Mt_'+str(r)];ki=inverse(M['edge_0_k']);eq(Yt,mm(trans(ki),mm(Y,ki)),'arbitrary-rank Majorana section '+str(r));ck(rank(Yt)==r,'Majorana rank '+str(r));u=M['majorana_u_'+str(r)];ut=mm(M['edge_0_A_'+str(neutral)],u);x=mm(inverse(M['target_sector_E_'+str(neutral)]),ut);actual=mm(trans(x),mm(Yt,x))[0][0];ck(actual==M['majorana_value_'+str(r)][0][0],'actual ambient Majorana '+str(r))
for symmetry,count,signum in [('symmetric',6,1),('alternating',3,-1)]:
 for b in range(count):
  form=M['singlet_'+symmetry+'_'+str(b)];eq(form,scale(trans(form),scalar(signum)),'actual full quotient '+symmetry+' form '+str(b))
  for j,X in enumerate(Q):eq(plus(mm(trans(X),form),mm(form,X)),zero(48,48),'full SM bilinear invariance '+str((symmetry,b,j)))
ck(all(F(a[3])+F(b[3])!=0 for i,a in enumerate(blocks) for j,b in enumerate(blocks) if not (i==neutral and j==neutral)),'actual charge sums prove complete 6/3 singlet-form dimensions without a dense Hom')
# Additional nontrivial GL5 tensor-line control, not silently lambda=1.
eq(M['phase_r'],even_group(M['phase_w']),'nontrivial determinant Fock overlap');nontrivial=False
for ix in sorted({s['local_tensor'] for s in ctx['samples']}):
 s=next(s for s in ctx['samples'] if s['local_tensor']==ix);B=scalar_basis(s['piece']);hh=mm(trans(B),mm(M['phase_h'],B));Bi=basis_from_cols(16,sector_indices[s['first']]);Bj=basis_from_cols(16,sector_indices[s['second']]);ri=mm(trans(Bi),mm(M['phase_r'],Bi));rj=mm(trans(Bj),mm(M['phase_r'],Bj));G=M['gauge_'+str(ix)];pulled=mm(trans(hh),mm(G,kron(ri,rj)));a,b=next((a,b) for a in range(len(G)) for b in range(len(G[0])) if G[a][b]!=Z);lam=div(pulled[a][b],G[a][b]);nontrivial|=lam!=O;eq(pulled,scale(G,lam),'nontrivial gauge tensor-line actual pullback '+str(ix))
ck(nontrivial,'nontrivial actual tensor-line character exists')
# Grade -2 actual D5/vector/K-dual factorization.
graded={int(x['grade']):x for x in csv.DictReader((out/'GRADED.tsv').open(),delimiter='\t')};g2ids=ast.literal_eval(graded[-2]['root_ids']);gens=ast.literal_eval(graded[-2]['generators']);g2D=[oldM['grade-2_'+str(gens.index(r+8))] for r in dr]
for r in ds:
 h=zero(30,30)
 for i,rr in enumerate(g2ids):h[i][i]=scalar(F(sum(x*y for x,y in zip(roots[r],roots[rr])),4))
 g2D.append(h)
HE=M['higher_E'];ck(rank(HE)==30,'higher-grade actual complete evaluation rank')
for j,X in enumerate(g2D):eq(mm(X,HE),mm(HE,kron(M['higher_vector_'+str(j)],eye(3))),'actual higher-grade D5 evaluation '+str(j))
for j in range(12):
 actual=zero(10,10)
 for i in range(45):actual=plus(actual,scale(M['higher_vector_'+str(i)],smCo[i][j]))
 eq(actual,oldM['scalar_action_'+str(j)],'actual selected vector, not a dimension-matched scalar '+str(j))
H=M['higher_dual_K'];Hi=inverse(H)
for j,r in enumerate(ar):
 target=oldM['grade-2_'+str(gens.index(r+8))];dual=scale(trans(oldM['family_'+str(j)]),scalar(-1));F2=mm(H,mm(dual,Hi));eq(mm(target,HE),mm(HE,kron(eye(10),F2)),'actual higher-grade contragredient family '+str(j))
HR=mm(HE,kron(M['scalar_B'],eye(3)));eq(HR,M['higher_reduced_E'],'actual selected scalar restriction of grade -2');ck(rank(HR)==12,'higher colour-fixed rank12, not a single scalar');B=M['grade_fixed_1'];left=mm(inverse(mm(adj(B),B)),adj(B));eq(mm(B,mm(left,HR)),HR,'complete colour-fixed image equality')
# All four negative grades: new small scalar Hom queries, not the old tensor census.
full_hom_dims=[];reduced_hom_dims=[]
for gi in range(4):
 grow=graded[-gi-1];rootids=ast.literal_eval(grow['root_ids']);generatorids=ast.literal_eval(grow['generators']);n=len(rootids);D5=[oldM['grade'+str(-gi-1)+'_'+str(generatorids.index(r+8))] for r in dr]
 for r in ds:
  h=zero(n,n)
  for a,rrr in enumerate(rootids):h[a][a]=scalar(F(sum(x*y for x,y in zip(roots[r],roots[rrr])),4))
  D5.append(h)
 T=[M['grade_SM_'+str(gi)+'_'+str(j)] for j in range(12)]
 for j in range(12):
  actual=zero(n,n)
  for i in range(45):
   if smCo[i][j]!=Z:actual=plus(actual,scale(D5[i],smCo[i][j]))
  eq(actual,T[j],'actual all-grade SM restriction '+str((gi,j)))
 fixed=M['grade_fixed_'+str(gi)];colour=[row for X in T[:8] for row in X];ck(rank(fixed)==len(fixed[0])==n-rank(colour),'complete all-grade colour kernel '+str(gi))
 full_dim=selected_dim=0
 for piece in range(4):
  J=scalar_basis(piece);S=[mm(trans(J),mm(oldM['scalar_action_'+str(j)],J)) for j in range(12)];d=len(S[0]);charge=S[-1][0][0];eq(S[-1],scale(eye(d),charge),'actual scalar-piece central character '+str((gi,piece)));eig=kernel(minus(T[-1],scale(eye(n),charge)),n);k=len(eig[0]);dimension=0
  if k:
   left=mm(inverse(mm(adj(eig),eig)),adj(eig));restricted=[mm(left,mm(X,eig)) for X in T];constraints=[]
   for X,Y in zip(restricted,S):
    for a in range(k):
     for b in range(d):
      row=[Z]*(k*d)
      for p in range(k):row[p*d+b]=add(row[p*d+b],X[a][p])
      for q in range(d):row[a*d+q]=sub(row[a*d+q],Y[q][b])
      constraints.append(row)
   dimension=k*d-rank(constraints)
  maps=[v for key,v in sorted(M.items()) if key.startswith('grade_scalar_'+str(gi)+'_'+str(piece)+'_')];ck(len(maps)==dimension and rank([[x for row in v for x in row] for v in maps])==dimension,'independently complete scalar-piece Hom '+str((gi,piece)))
  for b,hom_map in enumerate(maps):
   for j in range(12):eq(mm(T[j],hom_map),mm(hom_map,S[j]),'actual grade/scalar Hom '+str((gi,piece,b,j)))
  full_dim+=dimension
  if piece>=2:selected_dim+=dimension
 reduced=[v for key,v in sorted(M.items()) if key.startswith('grade_reduced_'+str(gi)+'_')];ck(len(reduced)==selected_dim and rank([[x for row in v for x in row] for v in reduced])==selected_dim,'independently complete reduced-scalar Hom '+str(gi));sB=M['scalar_B'];sleft=mm(inverse(mm(adj(sB),sB)),adj(sB))
 for b,hom_map in enumerate(reduced):
  for j in range(12):eq(mm(T[j],hom_map),mm(hom_map,mm(sleft,mm(oldM['scalar_action_'+str(j)],sB))),'actual reduced-scalar image '+str((gi,b,j)))
 full_hom_dims.append(full_dim);reduced_hom_dims.append(selected_dim)
ck(full_hom_dims==[6,12,2,0] and reduced_hom_dims==[3,6,1,0],'derived all-grade full/reduced scalar Hom dimensions')
# Faithful joint action and central kernel: compute the family Cartans, not a label.
fams=[oldM['family_'+str(i)] for i in range(6)];family=fams[:]
for a in fams:
 for b in fams:
  h=minus(mm(a,b),mm(b,a))
  if h!=zero(3,3) and all(h[i][j]==Z for i in range(3) for j in range(3) if i!=j):
   before=rank([[x for row in t for x in row] for t in family]);after=rank([[x for row in t for x in row] for t in family+[h]])
   if after>before:family.append(h)
ck(len(family)==8,'actual family Lie algebra rank8')
for i in range(12):eq(M['joint_'+str(i)],Q[i],'actual joint SM factor '+str(i))
for i,Fm in enumerate(family):eq(M['joint_'+str(12+i)],mm(E,mm(kron(eye(16),Fm),Ei)),'actual joint family factor '+str(i))
eq(M['joint_20'],scale(eye(48),scalar(0,-1)),'actual retained grading, not hypercharge');ck(rank([[x for row in M['exterior_SM_'+str(i)] for x in row] for i in range(12)])==12,'faithful SM Lie factor');ck(all(trace(M['exterior_SM_'+str(i)])==Z for i in range(12)) and all(trace(x)==Z for x in family),'traceless factors are independent from grading and from each other')
computed=[]
for c,w,f,y in itertools.product(range(3),range(2),range(3),range(6)):
 t=F(y,6);p=F(f,3)
 if all((F(c*b[0],3)+F(w*b[1],2)+F(b[3])*t+F(f,3)-p).denominator==1 for b in blocks):computed.append((F(c),F(w),F(f),t,p))
recorded=[tuple(F(x) for x in row) for row in ctx['kernel']];ck(set(recorded)==set(computed) and len(computed)==18,'full explicit joint central kernel');ck(sum(f==p==0 for c,w,f,y,p in computed)==6,'physical SM quotient kernel on all retained fields')
witness=ctx['spin_sign_witness'];ck(sum(witness)%2==1 and sum(a*b[0] for a,b in zip(witness,blocks))%3==0 and sum(a*b[1] for a,b in zip(witness,blocks))%2==0 and sum(a*F(b[3]) for a,b in zip(witness,blocks))==0,'actual odd integer relation forbids compensating independent Spin sign')
A={k:F(v) for k,v in ctx['anomalies'].items()};checkY=sum(b[2]*F(b[3]) for b in blocks);checkY2=sum(b[2]*F(b[3])**2 for b in blocks);checkY3=sum(b[2]*F(b[3])**3 for b in blocks);ck(A['P_Y2_primitive']==-copies*checkY2 and A['P2_Y_primitive']==copies*checkY and A['Y3_primitive']==copies*checkY3,'actual abelian mixed and cubic traces');ck(A['P_gravity']==-48 and A['P3']==-48 and A['P_SU3F2']==-8 and A['SU3F3_magnitude']==16,'retained extra-symmetry anomalies are NOT erased')
# Actual geometry module and pure-pencil functors.
eq(mm(M['geometry_target_weak_B'],M['geometry_weak']),mm(M['geometry_external'],M['geometry_source_weak_B']),'actual right-axis eigenspace/weak fundamental');eq(mm(M['geometry_target_colour_B'],M['geometry_colour']),mm(M['geometry_octonion'],M['geometry_source_colour_B']),'actual fold octonion/colour fundamental');eq(M['geometry_even'],even_group(M['geometry_w']),'actual associated Fock functor')
p=[x[0] for x in M['geometry_pure_first']];q=[x[0] for x in M['geometry_pure_second']];gammas=[g for pair in zip(cre,ann) for g in pair]
def apply(a,x):return [row[0] for row in mm(a,[[v] for v in x])]
def annmatrix(x):return trans([apply(g,x) for g in gammas])
ck(10-rank(annmatrix(p))==5 and 10-rank(annmatrix(q))==5 and 10-rank(annmatrix(p)+annmatrix(q))==3,'actual pure-pair and common-annihilator dimensions')
def sign(mask):
 d=mask.bit_count();inversions=d*(d-1)//2;other=31^mask
 for i in range(5):
  if mask>>i&1:inversions+=(other&((1<<i)-1)).bit_count()
 return -1 if inversions%2 else 1
def pair(a,b):
 s=Z
 for i in range(32):s=add(s,mul(scalar(sign(i)),mul(a[i],b[31^i])))
 return s
for gamma in gammas:
 gp,gq=apply(gamma,p),apply(gamma,q);ck(pair(p,gp)==Z and add(pair(p,gq),pair(q,gp))==Z and pair(q,gq)==Z,'full Cartan pencil polynomial coefficients')
eq(mm(M['half_fock'],M['half_fock']),scale(eye(32),scalar(-1)),'actual half-determinant Spin sign');eq(mm(M['half_inverse'],M['half_fock']),eye(32),'actual opposite Spin cover signs compose to identity');ck(M['charged_fock'][0][0]==I,'charged vacuum is not a chosen trivial unit')
# Serialized/architecture boundaries are additional checks, not arithmetic proofs.
ck(ctx['bridge_produced'] and ctx['T2_conditional_SM3'] and ctx['families']==3,'conditional generated theorem export');ck(not ctx['native_induction'] and not ctx['author_adoption'] and not ctx['T3_native'],'no native induction, adoption or source selector fabricated');registrar=(root/'groupimp/src/main/java/algebra/concrete/CCDRSession106Operations.java').read_text();graph=(root/'groupimp/src/main/java/mathematics/jordan/Session106TypedGraph.java').read_text();ck(ctx['graph_nodes']==20 and len(re.findall(r'node\(n,',graph))==20,'one existing typed graph, all twenty families');ck('generated-parabolic-family' in registrar and 'generated-family-reframe' in registrar and 'compose-structural-theorem-v3' in registrar,'new operations registered on existing owner');theory=(root/'groupimp/src/main/java/mathematics/jordan/Session106Interactions.java').read_text();ck('Session106Complements.Result completed' in theory and 'completed=c' in theory and 't.parents.scalars==' in theory,'v3 consumes the actual compatible completed diagram, not disconnected flags')
result={'session':106,'continuation':True,'accepted':not errors and old.returncode==0,'modules':{'affected_original':{'exit_code':old.returncode,'checks':oldrecord.get('attempts'),'failed':oldrecord.get('failed')},'continuation':{'scalar_checks':scalar_checks,'matrix_equations':matrix_equations,'entries_compared':entries_compared,'failed':len(errors)}},'errors':errors,'exports':{p.name:hashlib.sha256(p.read_bytes()).hexdigest() for p in sorted(out.iterdir()) if p.is_file()},'scope':'exact independent Gaussian-multiquadratic arithmetic on exported matrices and scoped serialization/architecture; actual-parent identity and public transfer are Java controls'}
receipt.write_text(json.dumps(result,indent=2)+'\n');print(json.dumps({k:result[k] for k in ('accepted','modules','errors')}));sys.exit(0 if result['accepted'] else 1)
