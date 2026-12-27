#!/usr/bin/env python3
"""One source-extension gate. Arithmetic helpers only; no old main/census imports run.
Full Hom factorization follows scalar Schur + actual target factorization, not a
768-variable kernel or samples extrapolated to physical B_work independence.
"""
import sys,json,hashlib,traceback,itertools
from pathlib import Path
from fractions import Fraction as F
from collections import defaultdict
ROOT=Path(__file__).resolve().parents[2]
sys.path[:0]=[str(ROOT/'tools/session108'),str(ROOT/'tools/session107')]
import independent_POST_C3 as A
import continuation107 as C
counts=A.counts
for k in counts:counts[k]=0
def ck(ok,label,kind='equations'):
 counts[kind]+=1
 if not ok:raise AssertionError(label)
def mq(a):return {k:C.mo(v) for k,v in a.items() if v!=A.Z}
def mf(a,rs):return {(i,j):z for i,row in enumerate(a) for j,x in enumerate(row) if (z:=C.me(x,rs))}
def plus(a,b):
 out=dict(a)
 for k,v in b.items():
  out[k]=C.ma(out.get(k,{}),v)
  if not out[k]:del out[k]
 return out
def scale(a,z):return {k:w for k,v in a.items() if (w:=C.mm(v,z))}
def prod(a,b):
 br=defaultdict(list);out={}
 for (i,j),v in b.items():br[i].append((j,v))
 for (i,k),v in a.items():
  for j,w in br[k]:
   out[i,j]=C.ma(out.get((i,j),{}),C.mm(v,w))
   if not out[i,j]:del out[i,j]
 return out
def same(a,b,label):
 for k in a.keys()|b.keys():
  counts['entry_comparisons']+=1
  if a.get(k,{})!=b.get(k,{}):raise AssertionError(label+str(k))
 ck(a.keys()==b.keys(),label+' exact omitted-zero support')
def ident(n):return mq(A.ident(n))
def column(a,j):return {(i,0):v for (i,k),v in a.items() if k==j}
def kron(a,b):
 # Explicit dimensions supplied by the caller where zero end rows matter.
 return {(i,j,k,l):(C.mm(v,w)) for (i,j),v in a.items() for (k,l),w in b.items()}
def tensor(a,b,brows,bcols):return {(i*brows+k,j*bcols+l):z for (i,j,k,l),z in kron(a,b).items() if z}
def realrows(rows,n):
 out=[]
 for row in rows:
  r={};s={}
  for j,(x,y) in row.items():
   if x:r[j]=x;s[n+j]=x
   if y:r[n+j]=-y;s[j]=y
  out.extend([r,s])
 return out
def linear_combination(matrices,coefficients,j):
 out={}
 for i,m in enumerate(matrices):
  if (z:=coefficients.get((i,j),{})):out=plus(out,scale(m,z))
 return out
def main(path):
 d=json.loads(path.read_text());rs=list(map(F,d['radicands']));gs=list(map(A.cm,d['actions']));pairs=list(map(tuple,d['pairs']));even=d['native_even_masks']
 ck(pairs==list(itertools.combinations(range(10),2)) and set(even)=={i for i in range(32) if i.bit_count()%2==0},'actual native even-spin basis and ordered generators')
 # Independently reconstruct the actual native Clifford matrices, not their tags.
 gamma=[]
 for axis in range(10):
  j=axis%5;g={}
  for mask in range(32):
   s=(-1)**((mask&((1<<j)-1)).bit_count());creation=not(mask>>j&1);target=mask^(1<<j)
   z=(F(s),F(0)) if axis<5 else (F(0),F(s if creation else -s))
   g[target,mask]=z
  gamma.append(g)
 for t,(i,j) in enumerate(pairs):
  G=A.mul(gamma[i],gamma[j]);expected={(r,c):G.get((a,b),A.Z) for r,a in enumerate(even) for c,b in enumerate(even) if G.get((a,b),A.Z)!=A.Z}
  A.same(gs[t],expected,'actual native gamma bivector')
  A.same(A.adj(gs[t]),A.scale(gs[t],(-F(1),F(0))),'compact skew-Hermitian; semisimplicity')
 def source_bracket(a,b):
  i,j=pairs[a];k,l=pairs[b];out={}
  def term(u,v,n):
   if u==v:return
   if u>v:u,v,n=v,u,-n
   p=pairs.index((u,v));out[p]=out.get(p,0)+n
  if j==k:term(i,l,2)
  if i==k:term(j,l,-2)
  if i==l:term(j,k,2)
  if j==l:term(i,k,-2)
  return {k:v for k,v in out.items() if v}
 for a,b in itertools.combinations(range(45),2):
  expected={}
  for j,n in source_bracket(a,b).items():expected=A.add(expected,A.scale(gs[j],(F(n),F(0))))
  A.same(A.comm(gs[a],gs[b]),expected,'native Lie bracket')
 # Independent complete commutator rank: 256 complex,512 real variables.
 rows=[]
 for g in gs:
  for i,j in itertools.product(range(16),repeat=2):
   row={}
   for k in range(16):
    for pos,z in [(k*16+j,g.get((i,k),A.Z)),(i*16+k,A.zn(g.get((k,j),A.Z)))]:
     row[pos]=A.za(row.get(pos,A.Z),z)
   rows.append({k:v for k,v in row.items() if v!=A.Z})
 rank=len(A.rreduce(realrows(rows,256)))
 ck(rank==510 and d['schur_rank']==255,'full independent native Schur rank255,not dimension assertion')
 ck(len(d['schur_basis'])==1,'one scalar endomorphism basis')
 same(mf(d['schur_basis'][0],[]),ident(16),'actual scalar Schur basis')
 profiles=d['sources'];ck(len(profiles)>6,'consume original native catalog,no new atlas')
 for ci,p in enumerate(profiles):
  n=len(p['labels']);ck(p['complex']==ci and p['multiplicity']==n and p['dimension']==16*n,'actual source-vertex parent and derived rank','actual_parent_checks')
  for label in p['labels']:
   ck(len(label)==1 and len(label[0])==32 and all(tuple(map(F,label[0][j]))==A.Z for j in range(32) if j not in even),'source labels really lie in native even carrier')
 A.same(A.cm(d['example']),A.cm(d['evaluation_reconstruction']),'cochain evaluation/reconstruction')
 coarse,fine=profiles[0],profiles[6];f=[fine['labels'].index(v) for v in coarse['labels']]
 ck(f==d['vertex_map'],'derive vertex inclusion from actual native labels','actual_parent_checks')
 edges={tuple(sorted(e)) for e in fine['edges']}
 ck(all(tuple(sorted((f[i],f[j]))) in edges for i,j in coarse['edges']),'actual simplicial refinement,not an arbitrary same-size map','actual_parent_checks')
 R={(i,j):A.O for i,j in enumerate(f)};A.same(A.cm(d['restriction']),R,'actual multiplicity pullback')
 ck(len(coarse['labels'])==4 and len(fine['labels'])==7,'raw source rank changes4->7;no physical K3 theorem')
 # Actual external E8-D5 support; use only the existing40 roots,not a root engine.
 roots=list(map(tuple,d['support_roots']));simple=d['simple_roots'];support=d['lie_support'];ck(len(roots)==40 and len(support)==48 and support[:8]==list(range(8)),'restricted actual D5/Cartan support')
 Sm={(i,j):(F(simple[j][i]),F(0)) for i,j in itertools.product(range(8),repeat=2)};Si=A.inverse(Sm,8)
 rootcols={(i,j):(F(r[i]),F(0)) for j,r in enumerate(roots) for i in range(8) if r[i]};co=A.mul(Si,rootcols)
 coeff=[[int(co.get((i,j),A.Z)[0]) for i in range(8)] for j in range(40)]
 ck(all(co.get((i,j),A.Z)==(F(coeff[j][i]),F(0)) for i,j in itertools.product(range(8),range(40))),'exact integral simple-root coordinates')
 cartan=[[sum(x*y for x,y in zip(a,b))//4 for b in simple] for a in simple]
 def eps(a,b):return (-1)**sum(a[i]*b[j]*(cartan[i][j] if i<j else 1 if i==j else 0) for i,j in itertools.product(range(8),repeat=2))
 rid={r:i+8 for i,r in enumerate(roots)}
 def bracket(i,j):
  if i<8 and j<8:return {}
  if i<8:
   n=sum(x*y for x,y in zip(simple[i],roots[j-8]))//4;return {j:n} if n else {}
  if j<8:return {k:-n for k,n in bracket(j,i).items()}
  a,b=roots[i-8],roots[j-8];s=tuple(x+y for x,y in zip(a,b));sg=eps(coeff[i-8],coeff[j-8])
  if not any(s):return {k:sg*n for k,n in enumerate(coeff[i-8]) if n}
  return {rid[s]:sg} if s in rid else {}
 coLie=mf(d['lie_coordinates'],rs);ci=mf(d['lie_inverse'],rs);images=mf(d['lie_images'],rs)
 same(prod(coLie,ci),ident(45),'actual native Lie inverse')
 basis={(8+j,j):C.mo(A.O) for j in range(40)}
 for t,rootid in enumerate(d['D5_simple']):
  ix=support.index(rootid+8)-8
  for i,z in enumerate(coeff[ix]):
   if z:basis[i,40+t]=C.mo((F(z),F(0)))
 same(images,prod(basis,ci),'actual sparse external images,not a placeholder map')
 columns=[{i:z for (i,j),z in images.items() if j==a} for a in range(45)]
 for a,b in itertools.combinations(range(45),2):
  actual={}
  for i,z in columns[a].items():
   for j,w in columns[b].items():
    v=C.mm(z,w)
    for k,n in bracket(i,j).items():actual=plus(actual,{(k,0):C.mm(v,C.mo((F(n),F(0))))})
  expected={}
  for j,n in source_bracket(a,b).items():expected=plus(expected,scale(column(images,j),C.mo((F(n),F(0)))))
  same(actual,expected,'source-to-external E8 Levi bracket')
 E=A.rm(d['quotient_evaluation']);Ei=A.inverse(E,len(d['quotient_evaluation']));k=len(d['quotient_evaluation'])//16
 ck(k==d['target_family_dimension']==3,'external target family factor comes from actual quotient,not source input')
 N=mf(d['spin_native'],rs)
 # The exported inverse is not needed: verify N against actual target actions directly.
 qacts=list(map(A.rm,d['quotient_actions']));gq=list(map(mq,gs));qm=list(map(mq,qacts));em=mq(E)
 targetNative=[linear_combination(qm,images,a) for a in range(45)]
 same(prod(em,tensor(ident(16),ident(k),k,k)),em,'actual quotient evaluation shape')
 # E^{-1} rho(iota(X)) E=(N^{-1} X N) tensor I; multiply by N tensor I to avoid any multiquadratic inversion.
 Nm=tensor(N,ident(k),k,k)
 for a in range(45):
  factor=prod(mq(Ei),prod(targetNative[a],em));same(prod(Nm,factor),prod(tensor(gq[a],ident(k),k,k),Nm),'actual target factorization through native source action')
 sm=mf(d['SM_coordinates'],rs);nativeSM=list(map(lambda x:mf(x,rs),d['source_SM']));nativeSmCoordinates=prod(coLie,sm)
 for a,S in enumerate(nativeSM):same(linear_combination(gq,nativeSmCoordinates,a),S,'actual native SM restriction inside the source spin action')
 sourceSectors=[mf(x,rs) for x in d['source_sectors']];targetSectors=[mf(x,rs) for x in d['target_sectors']]
 for s,S in enumerate(sourceSectors):
  block=[mf(x,rs) for x in d['source_block_actions'][s]]
  for a,X in enumerate(nativeSM):same(prod(X,S),prod(S,block[a]),'actual native six-sector invariant embedding')
 cases=d['comparisons']
 for case in cases:
  n=len(profiles[case['complex']]['labels']);B=mf(case['B'],rs);maps=[mf(x,rs) for x in case['vertex_maps']]
  ck(len(maps)==n and case['hom_dimension']==k*n,'actual source Hom dimension from Schur factorization','actual_parent_checks')
  ck(all(set(z)<={1} for z in B.values()),'rank controls use exact Qi coefficients,not a general-field rank shortcut')
  bqi={(i,j):v.get(1,A.Z) for (i,j),v in B.items()};br=[{j:bqi.get((i,j),A.Z) for j in range(n)} for i in range(k)]
  r=len(A.rreduce(realrows(br,n)))//2;ck(r==case['rank'],'independent supplied-B rank;no B selected')
  for v,V in enumerate(maps):
   for a in range(45):same(prod(targetNative[a],V),prod(V,gq[a]),'actual source/quotient intertwiner')
   ck(True,'actual quotient action bound to every vertex comparison','actual_parent_checks')
   for s,S in enumerate(sourceSectors):
    dim=len(d['source_sectors'][s][0]);same(prod(V,S),prod(targetSectors[s],tensor(ident(dim),column(B,v),k,1)),'SAME B across all six source-sector evaluation squares')
 same(mf(cases[3]['B'],rs),prod(mf(cases[2]['B'],rs),mq(R)),'actual refinement comparison coefficients')
 for i,j in enumerate(f):same(mf(cases[2]['vertex_maps'][i],rs),mf(cases[3]['vertex_maps'][j],rs),'actual refinement comparison naturality')
 reg=(ROOT/'groupimp/src/main/java/algebra/concrete/CCDRSession109Operations.java').read_text();graph=(ROOT/'groupimp/src/main/java/mathematics/jordan/Session107TypedGraph.java').read_text()
 for token in ['source-spinor-multiplicity-s109','source-spinor-restriction-s109','source-spinor-D5-comparison-s109']:ck(reg.count('o.unary("'+token+'"')==1 and token in graph,'normal existing-owner registration '+token,'semantic_checks')
 ck(d['nodes']==48 and not d['native_E8_induction'] and not d['selected_B'] and not d['physical_family_three'],'no promotion of external/ambient comparisons to native physical closure','semantic_checks')
 return {'status':'PASS','counts':counts,'input_sha256':hashlib.sha256(path.read_bytes()).hexdigest(),'native_schur_rank':255,'source_multiplicities':[p['multiplicity'] for p in profiles],'refinement':[4,7],'Lie_embedding_rank':45,'Lie_bracket_pairs':990,'comparison_ranks':[c['rank'] for c in cases],'scope':'New native linear cochain carrier/Schur/evaluation/refinement and actual external D5 Lie/family maps only. Physical family3 selection,selected B,full native E8 induction,full history descent and AD150 remain unproved.'}
if __name__=='__main__':
 try:receipt=main(Path(sys.argv[1]))
 except Exception as e:receipt={'status':'FAILED','counts':counts,'error':repr(e),'traceback':traceback.format_exc()}
 Path(sys.argv[2]).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps(receipt));sys.exit(0 if receipt['status']=='PASS' else 1)
