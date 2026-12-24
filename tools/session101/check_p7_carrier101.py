#!/usr/bin/env python3
"""Independent finite carrier/frame/history and actual Lie Ext1 recomputation.
Consumes raw observed generators/actions, never Java dimensions as the oracle.
"""
import argparse,itertools,json,time,hashlib
from fractions import Fraction as Q
from pathlib import Path
from check_p7_matrices101 import Field,Span,flat,dumps,digest
from check_p7_q101 import sparse,embed

def verify(folder):
 D=Path(folder);checks=0;start=time.monotonic()
 def check(ok,why):
  nonlocal checks
  if not ok:raise AssertionError(why)
  checks+=1
 def load(name):return json.loads((D/name).read_text())
 def gaussian(F,p):
  a=[Q(0)]*F.N;a[0]=Q(p[0]);a[F.n]=Q(p[1]);return tuple(a)
 def gaussmat(F,rows):return [[gaussian(F,p)for p in row]for row in rows]
 def cert(name,op):
  d=load(name);c=d['certificate'];e=c['execution'];p=json.loads(dumps(d));p['certificate'].pop('execution');check(e['payload_sha256']==digest(dumps(p)),'actual payload hash');check(e['operation_id']==d['operation']==op,'actual typed operation');check(e['input_hash']==digest(e['input_canonical']),'actual typed input hash');return c
 class SparseSpan:
  def __init__(self,F):self.F=F;self.rows={}
  def add(self,v):
   F=self.F;v={i:x for i,x in v.items()if x!=F.z}
   while v:
    p=min(v)
    if p not in self.rows:
     inv=F.inv(v[p]);self.rows[p]={i:F.mul(x,inv)for i,x in v.items()};return True
    scale=v[p]
    for i,x in self.rows[p].items():
     y=F.sub(v.get(i,F.z),F.mul(scale,x))
     if y==F.z:v.pop(i,None)
     else:v[i]=y
   return False
  def __len__(self):return len(self.rows)
 c=cert('intrinsic-carrier.json','LocalCarrierAtlas.p7-intrinsic-carrier');F=Field(c['field_generators_squared']);p=load('joint/glued-paths.json')['certificate'];fibres={v['vertex']:v for v in c['fibres']};expected={v['vertex']:(k,v)for k in p['components']for v in k['vertex_frames']}
 check(set(fibres)==set(expected)and c['rank']==5,'all intrinsic fibres, no source-frame assignment')
 for v,(k,source)in expected.items():
  r=fibres[v];B=gaussmat(F,r['basis']);check(r['basis']==source['rref_basis_gaussian_pairs']and F.rank(B)==5,'actual source plane and rank')
  Bt=[list(x)for x in zip(*B)];gram=F.mm(F.adj(Bt),Bt);gi=F.mi(gram);P=F.mm(F.mm(Bt,gi),F.adj(Bt))
  check(sparse(F,r['gram'])==gram and sparse(F,r['ambient_projector'])==P,'intrinsic ambient orthogonal projector from raw basis')
  check(F.mm(P,P)==P and F.adj(P)==P,'basis-free Hermitian idempotent')
 edges={tuple(e['edge']):e for e in c['edges']};base={tuple(e['edge']):(k,e)for k in p['components']for e in k['oriented_edge_pairs']};singular={tuple(e['edge'])for e in p['singular_edges']};check(set(edges)==set(base)|singular,'all actual native edges including singular absences')
 for pair,e in edges.items():
  if pair in singular:check(not e['defined']and e.get('forward')is None and e.get('reverse')is None,'no fake singular polar map');continue
  k,b=base[pair];G=Field(k['field_generators_squared']);forward=[[embed(F,G,x)for x in row]for row in G.mat(b['forward'])];reverse=[[embed(F,G,x)for x in row]for row in G.mat(b['reverse'])]
  check(e['defined']and sparse(F,e['forward'])==forward and sparse(F,e['reverse'])==reverse,'actual native maps, same fibre coordinates and field embedding')
  check(F.mm(reverse,forward)==F.eye(5),'actual inverse law')
 check(c['raw_edges']==len(edges)and c['defined_edges']==len(base)and c['singular_edges']==len(singular),'independent graph recount')
 for flag in ['source_frame_assigned','Q_selected','physical_family_derived','path_independent_trivialisation_claimed','physical_connection_claimed']:check(not c[flag],'finite path carrier is not a selected Q or physical family/connection')
 # Reference-frame spinors: Clifford action, all actual ordered histories, annihilators and spans.
 f=cert('frame-family.json','LocalCarrierAtlas.p7-frame-family-audit');G=Field([]);gamma=[sparse(G,x)for x in f['clifford_generators']];I=G.eye(32);Z=[[G.z]*32 for _ in range(32)]
 for i,j in itertools.product(range(10),repeat=2):check(G.ma(G.mm(gamma[i],gamma[j]),G.mm(gamma[j],gamma[i]))==(I if abs(i-j)==5 else Z),'actual hyperbolic creation/contraction Clifford relations')
 def action(v):
  M=[[G.z]*32 for _ in range(32)]
  for coefficient,A in zip(v,gamma):
   if coefficient!=G.z:
    for i,row in enumerate(A):
     for j,x in enumerate(row):
      if x!=G.z:M[i][j]=G.add(M[i][j],G.mul(coefficient,x))
  return M
 def sigma(v):return [G.conj(x)for x in v[5:]+v[:5]]
 check(len(f['sigma_basis_images'])==10,'all actual sigma basis images supplied')
 for i,image in enumerate(f['sigma_basis_images']):check([gaussian(G,p)for p in image]==sigma([G.o if j==i else G.z for j in range(10)]),'actual sigma conjugation/sign convention')
 psi=[( __import__('fractions').Fraction(x[0]),__import__('fractions').Fraction(x[1]))for x in f['reference_spinor']];ref=gaussmat(G,f['reference_fibre']);check(G.rank(ref)==5,'reference fibre rank')
 for v in ref:check(G.mv(action(v),psi)==[G.z]*32,'actual reference ray annihilated by reference fibre')
 images=[];labels=[]
 for frame in f['frames']:
  B=gaussmat(G,frame['basis']);check(G.rank(B)==5 and G.rank(B+ref)==5,'historical frames span the same actual source fibre')
  gram=G.mm(B,G.adj(B));check(all(gram[i][j]==G.z for i in range(5)for j in range(5)if i!=j)and all(gram[i][i][0]>0 and gram[i][i][1]==0 for i in range(5)),'actual h-orthogonal history frame; norms retained, not silently normalized')
  seen=set();S=Span(G);keys=set();vectors=[]
  for row in frame['histories']:
   a,b=row['ordered_axes'];check(a!=b and 0<=a<5 and 0<=b<5 and(a,b)not in seen,'every ordered distinct-axis history once');seen.add((a,b))
   wa=[G.sub(x,y)for x,y in zip(B[a],sigma(B[a]))];wb=[G.sub(x,y)for x,y in zip(B[b],sigma(B[b]))];computed=G.mv(action(wa),G.mv(action(wb),psi));target=[(__import__('fractions').Fraction(x[0]),__import__('fractions').Fraction(x[1]))for x in row['target_spinor']]
   check(any(x!=G.z for x in computed)and G.rank([computed,target])==1,'actual two-fold Clifford history ray, not a label count oracle')
   A=gaussmat(G,row['target_basis']);check(G.rank(A)==5,'actual target annihilator basis rank')
   for v in A:check(G.mv(action(v),target)==[G.z]*32,'every exported target axis annihilates its actual spinor')
   pivot=next(x for x in target if x!=G.z);key=tuple(G.mul(x,G.inv(pivot))for x in target);keys.add(key);S.add(target);vectors.append(target)
  check(len(seen)==20 and frame['ordered_histories']==len(seen)and frame['distinct_labels']==len(keys)and frame['linear_span_rank']==len(S),'independent histories, ray labels and linear dimensions')
  images.append(vectors);labels.append(keys)
 joint=G.rank(images[0]+images[1]);shared=len(labels[0]&labels[1]);check(f['shared_labels']==shared and f['joint_linear_span_rank']==joint,'common ray set and common linear span are different')
 # Actual Lie algebra extensions: CE differential on Hom(Q,N), full ambient brackets and actual splitting class.
 extensions=[]
 for name in ['extension_h','extension_lc']:
  e=f[name];ambient=[sparse(G,x)for x in e['ambient_generators']];module=[sparse(G,x)for x in e['module_actions']];B=gaussmat(G,e['adapted_basis']);Bt=[list(x)for x in zip(*B)];n,q=e['dimN'],e['dimQ'];m=len(ambient);d=n*q;check(n+q==len(B)and len(module)==m,'actual adapted module dimensions')
  aug=[flat(a)+r for a,r in zip(ambient,G.eye(m))];rows,piv=G.rref(aug,100);check(len(piv)==m,'independent actual ambient Lie generators')
  for a,r in zip(ambient,module):check(G.mm(a,Bt)==G.mm(Bt,r)and all(r[i][j]==G.z for i in range(n,n+q)for j in range(n)),'actual restricted module action and invariant N')
  rho=[]
  for r in module:
   A=[row[:n]for row in r[:n]];Qm=[row[n:]for row in r[n:]];cols=[]
   for index in range(d):
    T=[[G.o if i*q+j==index else G.z for j in range(q)]for i in range(n)];cols.append(flat(G.ms(G.mm(A,T),G.mm(T,Qm))))
   rho.append([list(row)for row in zip(*cols)])
  Z1=SparseSpan(G)
  for i,j in itertools.combinations(range(m),2):
   bracket=G.ms(G.mm(ambient[i],ambient[j]),G.mm(ambient[j],ambient[i]));v=flat(bracket);coeff=[G.z]*m
   for row,pivot in zip(rows,piv):
    s=v[pivot]
    if s!=G.z:
     v=[G.sub(x,G.mul(s,y))for x,y in zip(v,row[:100])];coeff=[G.add(x,G.mul(s,y))for x,y in zip(coeff,row[100:])]
   check(all(x==G.z for x in v),'actual ambient Lie bracket closure')
   expected=[[G.sum(G.mul(coeff[k],module[k][a][b])for k in range(m))for b in range(n+q)]for a in range(n+q)];check(expected==G.ms(G.mm(module[i],module[j]),G.mm(module[j],module[i])),'actual module respects ambient brackets')
   for u in range(d):
    row={}
    def put(k,x):
     y=G.add(row.get(k,G.z),x)
     if y==G.z:row.pop(k,None)
     else:row[k]=y
    for v in range(d):put(j*d+v,rho[i][u][v]);put(i*d+v,G.neg(rho[j][u][v]))
    for k in range(m):put(k*d+u,G.neg(coeff[k]))
    Z1.add(row)
  B1=SparseSpan(G);splitting=SparseSpan(G)
  for k in range(m):
   for u in range(d):
    row={v:x for v,x in enumerate(rho[k][u])if x!=G.z};B1.add(row);rhs=G.neg(module[k][u//q][n+u%q]);extended=dict(row)
    if rhs!=G.z:extended[d]=rhs
    splitting.add(extended)
  z=m*d-len(Z1);b=len(B1);ext=z-b;split=len(splitting)==b
  check((e['dimZ1'],e['dimB1'],e['dimExt1'],e['extension_split'])==(z,b,ext,split),'independent CE H1 and actual splitting equations, not a family count')
  extensions.append({'name':name,'generators':m,'dimZ1':z,'dimB1':b,'dimExt1':ext,'actual_extension_split':split})
 check(not f['physical_common_family_derived']and not f['extension_dimension_used_as_family_count']and not f['history_count_used_as_family_count'],'no physical family number from histories or Ext')
 return {'status':'PASS_SCOPED','checks':checks,'failures':0,'intrinsic_fibres':len(fibres),'intrinsic_rank':5,'edges':len(edges),'shared_history_rays':shared,'joint_history_span_rank':joint,'extensions':extensions,'full_170_acceptance':False,'physical_family_count':'NOT_DERIVED','elapsed_seconds':round(time.monotonic()-start,3),'checker_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest(),'input_sha256':{name:hashlib.sha256((D/name).read_bytes()).hexdigest()for name in ['intrinsic-carrier.json','frame-family.json','joint/glued-paths.json']}}
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('observations');p.add_argument('--output',required=True);a=p.parse_args();r=verify(a.observations);Path(a.output).write_text(json.dumps(r,indent=2)+'\n');print('PASS',r['checks'],'carrier/history/Ext checks',flush=True)
