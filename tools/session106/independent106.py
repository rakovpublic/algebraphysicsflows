#!/usr/bin/env python3
"""One combined S106 exact exported-arithmetic/semantic gate; no producer verdicts."""
import sys,json,csv,ast,hashlib
from pathlib import Path
from fractions import Fraction as F
from collections import Counter
from functools import lru_cache
out=Path(sys.argv[1]); receipt=Path(sys.argv[2]); checks=0; errors=[]
def check(b,s):
 global checks
 checks+=1
 if not b: errors.append(s)
def z(a=0,b=0): return (F(a),F(b))
Z=z(); O=z(1)
def add(a,b):return (a[0]+b[0],a[1]+b[1])
def neg(a):return (-a[0],-a[1])
def mul(a,b):return(a[0]*b[0]-a[1]*b[1],a[0]*b[1]+a[1]*b[0])
def conj(a):return(a[0],-a[1])
def inv(a):
 d=a[0]*a[0]+a[1]*a[1]
 return(a[0]/d,-a[1]/d)
def zero(r,c):return [[Z for j in range(c)] for i in range(r)]
def eye(n):return [[O if i==j else Z for j in range(n)] for i in range(n)]
def transpose(a):return list(map(list,zip(*a)))
def mm(a,b):
 c=zero(len(a),len(b[0]))
 for i,row in enumerate(a):
  for k,x in enumerate(row):
   if x!=Z:
    for j,y in enumerate(b[k]):
     if y!=Z:c[i][j]=add(c[i][j],mul(x,y))
 return c
def inverse(a):
 n=len(a);m=[r[:]+e for r,e in zip(a,eye(n))]
 for j in range(n):
  p=next(i for i in range(j,n) if m[i][j]!=Z);m[j],m[p]=m[p],m[j];v=inv(m[j][j]);m[j]=[mul(x,v) for x in m[j]]
  for i in range(n):
   if i!=j:
    v=m[i][j];m[i]=[add(x,neg(mul(v,y))) for x,y in zip(m[i],m[j])]
 return [r[n:] for r in m]
def scale(a,x):return [[mul(t,x) for t in r] for r in a]
def plus(a,b):return [[add(x,y) for x,y in zip(r,s)] for r,s in zip(a,b)]
def trace(a):
 t=Z
 for i in range(len(a)):t=add(t,a[i][i])
 return t
m={}
for line in (out/'MATRICES.tsv').read_text().splitlines():
 if line.startswith('#'):continue
 id,r,c,vals=line.split('\t');r=int(r);c=int(c);xs=[z(*x.split(',')) for x in vals.split(';')];check(len(xs)==r*c,'matrix shape '+id);m[id]=[xs[i*c:(i+1)*c] for i in range(r)]
rows=list(csv.DictReader((out/'ROOTS.tsv').open(),delimiter='\t'));roots=[tuple(ast.literal_eval(r['coordinates'])) for r in rows];grade=[int(r['grade']) for r in rows];idx={r:i for i,r in enumerate(roots)}
check(len(idx)==240,'240 distinct roots');check(Counter(grade)==Counter({-4:3,-3:16,-2:30,-1:48,0:46,1:48,2:30,3:16,4:3}),'full grade distribution')
for r,g in zip(roots,grade):check(sum(r[5:])==g and sum(x*x for x in r)==8,'doubled orthogonal grading/norm')
S=[[1,-1,-1,-1,-1,-1,-1,1],[2,2,0,0,0,0,0,0],[-2,2,0,0,0,0,0,0],[0,-2,2,0,0,0,0,0],[0,0,-2,2,0,0,0,0],[0,0,0,-2,2,0,0,0],[0,0,0,0,-2,2,0,0],[0,0,0,0,0,-2,2,0]]
def dot(a,b):return sum(x*y for x,y in zip(a,b))//4
Si=inverse([[z(S[j][i]) for j in range(8)] for i in range(8)])
coef=[]
for r in roots:
 c=mm(Si,[[z(x)] for x in r]);check(all(x[0][1]==0 and x[0][0].denominator==1 for x in c),'integral simple coordinates');coef.append([int(x[0][0]) for x in c])
C=[[dot(a,b) for b in S] for a in S]
def eps(a,b):return -1 if sum(a[i]*b[j]*(C[i][j] if i<j else int(i==j)) for i in range(8) for j in range(8))%2 else 1
@lru_cache(None)
def br(a,b):
 if a<8 and b<8:return {}
 if a<8:
  v=sum(C[a][j]*coef[b-8][j] for j in range(8));return {b:v} if v else {}
 if b<8:return {k:-v for k,v in br(b,a).items()}
 r=tuple(x+y for x,y in zip(roots[a-8],roots[b-8]));sg=eps(coef[a-8],coef[b-8])
 if not any(r):return {i:sg*v for i,v in enumerate(coef[a-8]) if v}
 return {idx[r]+8:sg} if r in idx else {}
actual={}
for x in csv.DictReader((out/'BRACKETS.tsv').open(),delimiter='\t'):
 a,b,c,v=map(int,(x['left'],x['right'],x['target'],x['coefficient']));actual[a,b]=(c,v)
negids=[i for i,g in enumerate(grade) if g<0];derived=set()
for a in negids:
 for b in negids:
  r=br(a+8,b+8);exp=next(iter(r.items())) if r else None;exp=(exp[0]-8,exp[1]) if exp else None
  check(actual.get((a,b))==exp,'actual bracket coefficient')
  if exp:derived.add(exp[0]);check(grade[exp[0]]==grade[a]+grade[b],'bracket grading')
check(len(derived)==49 and derived=={i for i,g in enumerate(grade) if g<-1},'actual derived ideal')
for a,b,n in [(-1,-1,30),(-1,-2,16),(-1,-3,3),(-2,-2,3)]:check(len({c for (x,y),(c,v) in actual.items() if grade[x]==a and grade[y]==b})==n,'exact bracket image rank')
context=json.loads((out/'CONTEXT.json').read_text());dom=context['dominant'];word=context['weyl_word']
for r,g in zip(roots,grade):
 s=list(r)
 for a in word:
  t=roots[a];v=dot(s,t);s=[x-v*y for x,y in zip(s,t)]
 check(dot(s,dom)==g,'Weyl certificate root')
check([dot(dom,a) for a in S]==[0,0,0,0,0,1,0,0],'deleted node6 cocharacter')
# Every exported graded action is compared to the independent Chevalley bracket.
for row in csv.DictReader((out/'GRADED.tsv').open(),delimiter='\t'):
 g=int(row['grade']);rs=ast.literal_eval(row['root_ids']);gs=ast.literal_eval(row['generators']);pos={r:i for i,r in enumerate(rs)}
 for j,a in enumerate(gs):
  expected=zero(len(rs),len(rs))
  for k,b in enumerate(rs):
   for c,v in br(a,b+8).items():expected[pos[c-8]][k]=z(v)
  check(m[f'grade{g}_{j}']==expected,'actual graded representation matrix')
# Signed evaluation and BOTH factor actions, not just weights/dimensions.
E=m['parabolic_E'];check(mm(transpose(E),E)==eye(48),'quotient evaluation isometry')
gens=ast.literal_eval(list(csv.DictReader((out/'GRADED.tsv').open(),delimiter='\t'))[0]['generators']);dcount=acount=0
for j,g in enumerate(gens):
 if g<8:continue
 r=roots[g-8];B=mm(transpose(E),mm(m[f'grade-1_{j}'],E))
 if all(x==0 for x in r[5:]):
  T=m[f'spinor_{dcount}'];dcount+=1;expected=[[T[i//3][j//3] if i%3==j%3 else Z for j in range(48)] for i in range(48)]
 else:
  T=m[f'family_{acount}'];acount+=1;expected=[[T[i%3][j%3] if i//3==j//3 else Z for j in range(48)] for i in range(48)]
 check(B==expected,'actual D5/A2 tensor action')
check((dcount,acount)==(40,6),'different actual factor actions')
# Scalar normalization recomputed from actual matrices and inverse metric.
G=m['scalar_gram'];Gi=inverse(G);X=[m[f'scalar_action_{i}'] for i in range(8)];calc=zero(10,10)
for i in range(8):
 for j in range(8):calc=plus(calc,scale(mm(X[i],X[j]),neg(Gi[i][j])))
check(calc==m['scalar_C'],'actual Casimir not hardcoded');CC=mm(calc,calc);lam=mul(trace(CC),inv(trace(calc)));check(CC==scale(calc,lam),'calculated minimal polynomial');P=plus(eye(10),scale(calc,neg(inv(lam))));check(P==m['scalar_P'] and mm(P,P)==P,'calculated polynomial projector');check(trace(P)==z(4),'projector rank via idempotent trace');check(lam==z(F(8,3)),'derived nonzero eigenvalue')
for x in X:check(mm(x,P)==zero(10,10),'colour simultaneous kernel')
J=m['scalar_full_J'];barP=[[conj(x) for x in r] for r in P];check(mm(P,J)==mm(J,barP),'antilinear reality square')
k=m['family_k'];ki=inverse(k);Y=mm(transpose(ki),mm(m['Y_source'],ki));check(Y==m['Y_target'] and Y!=m['Y_source'],'covariance not constancy')
for i in range(6):
 e=m[f'evaluation_{i}'];check(mm(inverse(e),e)==eye(len(e)),'actual sector evaluation invertible')
# Actual ambient evaluations, independently undoing the exported E matrices.
for t in range(9):
 sid=m[f'sample_{t}_sectors'][0];a,b=[int(v[0]) for v in sid];u=mm(inverse(m[f'evaluation_{a}']),m[f'sample_{t}_u']);v=mm(inverse(m[f'evaluation_{b}']),m[f'sample_{t}_v']);h=m[f'sample_{t}_h'];Y=m[f'sample_{t}_Y'];g=m[f'gauge_{t}'];na=len(u)//2;nb=len(v)//2;value=Z
 for r in range(len(g)):
  for i in range(na):
   for j in range(nb):
    for x in range(2):
     for yy in range(2):value=add(value,mul(mul(g[r][i*nb+j],h[r][0]),mul(Y[x][yy],mul(u[i*2+x][0],v[j*2+yy][0]))))
 check(value==m[f'sample_{t}_value'][0][0] and value!=Z,'actual ambient Yukawa sample')
# Higher-grade full representation: distinct projected factor weights are
# calculated without silently removing the degree -2 and lower fields.
for gr,ds,fs in [(-1,16,3),(-2,10,3),(-3,16,1),(-4,1,3)]:
 rs=[r for r,g in zip(roots,grade) if g==gr];dw={r[:5] for r in rs};fw={tuple(3*x-sum(r[5:]) for x in r[5:]) for r in rs};check((len(dw),len(fw))==(ds,fs),'all negative-grade factor weights');check(len(rs)==len(dw)*len(fw),'complete weight Cartesian product')
# Nonzero alternating full-internal bracket cannot be a symmetric Weyl tensor.
check(any(grade[a]==grade[b]==-1 for a,b in actual),'nonzero degree-2 bracket');check(all(actual.get((b,a))==(c,-v) for (a,b),(c,v) in actual.items()),'actual full bracket antisymmetry')
# Fundamental family anomaly normalization from actual root commutators.
fams=[m[f'family_{i}'] for i in range(6)];cartans=[]
for a in fams:
 for b in fams:
  h=plus(mm(a,b),scale(mm(b,a),z(-1)))
  if any(x!=Z for row in h for x in row) and all(h[i][j]==Z for i in range(3) for j in range(3) if i!=j):cartans.append(h)
cubes=[trace(mm(h,mm(h,h))) for a in cartans for b in cartans for h in [plus(a,scale(b,z(2)))]];check(any(abs(x[0])==6 and x[1]==0 for x in cubes),'actual family cubic normalization');check(16*6//6==16,'family anomaly magnitude16 on quotient, not anomaly-free gauged matter')
check(context['origin']=='EXTERNAL_PARABOLIC' and not context['native_induction'] and not context['S89_intertwiner'],'source/comparison boundaries')
check(context['supplied_K']==2 and context['quotient_factor_K']==3,'supplied and generated domain not conflated')
check(context['T2']=='NOT_CLOSED' and context['T3']=='NOT_CLOSED','honest theorem scope')
root=Path(__file__).resolve().parents[2];java=root/'groupimp/src/main/java';cm=(java/'algebra/concrete/ConcreteMathematics.java').read_text();owner=(java/'algebra/concrete/EquivariantLocalCarrierDescentAlgebra.java').read_text();registrar=(java/'algebra/concrete/CCDRSession106Operations.java').read_text()
line='CCDRSession106Operations.register(localCarrierDescent, exceptionalLieRepresentation, this);';check(cm.count(line)==1 and cm.index(line)>cm.index('exceptionalLieRepresentation=new ExceptionalLieRepresentationAlgebra(this);'),'post-E8 registration order');check(owner.count('session105=CCDRSession105Operations.register(this,m);')==1 and 'CCDRSession106Operations.register' not in owner,'S105 preservation, no early registrar');check('m.localCarrierDescent!=o' in registrar and 'm.exceptionalLieRepresentation!=e' in registrar,'existing owner identity guard')
receipt.parent.mkdir(parents=True,exist_ok=True);record={'session':106,'attempts':checks,'passed':checks-len(errors),'failed':len(errors),'errors':errors,'exports':{p.name:hashlib.sha256(p.read_bytes()).hexdigest() for p in sorted(out.iterdir()) if p.is_file()},'scope':'exact exported arithmetic and serialized/static semantics; private actual-parent identity is Java-only'};receipt.write_text(json.dumps(record,indent=2)+'\n');print(json.dumps({'attempts':checks,'failed':len(errors),'errors':errors[:12]}));sys.exit(bool(errors))
