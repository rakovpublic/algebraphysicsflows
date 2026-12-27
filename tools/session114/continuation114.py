#!/usr/bin/env python3
"""Fresh continuation verification only. No old driver.run or old census.
Accepted parent-kernel/tensor theorems are imports at exact source binding;
new grade kernels, fibre points, spurion systems and field maps are recomputed.
Private parent identity/discovery belongs solely to Java evidence.
"""
import argparse,collections,hashlib,json,pathlib,time
import sympy as s
C=collections.Counter(matrix_identities=0,entry_comparisons=0,scalar_identities=0,semantic_assertions=0,private_parent_claims=0)
def eq(a,b):
 assert a.shape==b.shape,(a.shape,b.shape)
 assert a==b,'new continuation equation failed'
 C['matrix_identities']+=1;C['entry_comparisons']+=a.rows*a.cols
def sc(a,b=0):
 assert s.simplify(a-b)==0,(a,b)
 C['scalar_identities']+=1
def sem(x,msg):
 assert x,msg
 C['semantic_assertions']+=1
def cm(a):return s.Matrix([[s.Rational(z[0])+s.I*s.Rational(z[1])for z in row]for row in a])
def rm(a):return s.Matrix([[s.Rational(z)for z in row]for row in a])
def vec(a):return s.Matrix([s.Rational(z)for z in a])
def flat(b):return s.Matrix([x for z in b for x in (s.re(z),s.im(z))])
def colvecs(vs,n):return s.Matrix.hstack(*[vec(v)for v in vs])if vs else s.zeros(n,0)
def comm(a,b):return a*b-b*a

def clifford():
 out=[]
 for j in range(5):
  c=s.zeros(32);a=s.zeros(32)
  for m in range(32):
   sign=(-1)**((m&((1<<j)-1)).bit_count())
   if m&(1<<j):a[m^(1<<j),m]=sign
   else:c[m|(1<<j),m]=sign
  out.extend((c+a,s.I*(c-a)))
 return out

def graded(d):
 gs=clifford();pair=cm(d['pairing']);even=[i for i in range(32)if i.bit_count()%2==0];odd=[i for i in range(32)if i.bit_count()%2==1]
 blocks=[]
 for mask in d['masks']:
  b=s.eye(32)
  for j,g in enumerate(gs):
   if mask&(1<<j):b=b*g
  blocks.append(pair*b.extract(odd,even))
 sparse=[[(i,j,b[i,j].conjugate())for i in range(16)for j in range(16)if b[i,j]]for b in blocks]
 def projections(b):
  out={k:s.zeros(16)for k in (1,3,5)}
  for block,entries,degree in zip(blocks,sparse,d['degrees']):
   c=sum((z*b[i,j]for i,j,z in entries),s.S.Zero)/16
   if c:out[degree]+=c*block
  return out
 for slot in d['slots']:
  basis=[cm(b)for b in slot['basis']];k=slot['dimension'];M=s.Matrix.hstack(*[flat(b)for b in basis]);sc(M.rank(),k)
  ps=[projections(b)for b in basis];dirs=[]
  for degree in slot['degrees']:
   dd=degree['degree'];L=s.Matrix.hstack(*[flat(b-p[dd])for b,p in zip(basis,ps)]);eq(L,rm(degree['equations']))
   K=colvecs(degree['directions'],k);eq(L*K,s.zeros(512,K.cols));sc(K.rank(),K.cols);sc(k-L.rank(),degree['dimension']);dirs.append(K)
  pure=s.Matrix.hstack(*dirs);sc(pure.rank(),pure.cols);sc(k-pure.cols,slot['mixed'])
 sc(3*sum(t['mixed']for t in d['slots']),d['mixed_total'])
 Cmat,V,J,G,gamma=[cm(d[k])for k in ('C','V','J','G','Gamma')];ls=[cm(a)for a in d['left']];rs=[cm(a)for a in d['right']]
 for case in d['mixed_witnesses']:
  b=cm(case['coefficient']);ps=projections(b);eq(sum(ps.values(),s.zeros(16)),b)
  for part in case['pieces']:
   z=cm(part['coefficient']);eq(z,ps[part['degree']])
   if not part['admitted']:
    r=part['rejection'];ss=[s.zeros(16)for _ in range(9)];slot=case['slot'];ss[slot]=z
    if slot==1:ss[3]=z.T
    def raw(a,b):
     amp=V*ss[3*a+b]*Cmat
     return amp+J*amp.conjugate()*J
    D=raw(r['row'],r['col']);law=r['law']
    if law=='FIRST_ORDER':R=comm(comm(D,ls[r['left']]),rs[r['right']])
    elif law=='STAR':R=D-G.inv()*raw(r['col'],r['row']).conjugate().T*G
    elif law=='J':R=D-J*D.conjugate()*J
    elif law=='ODD':R=D*gamma+gamma*D
    else:raise AssertionError(law)
    exported=s.zeros(32)
    for key,re,im in r['entries']:exported[key//32,key%32]=s.Rational(re)+s.I*s.Rational(im)
    eq(R,exported);sem(R!=s.zeros(32),'mixed piece must really be rejected')
 return projections

def fibres(d):
 for case in d['fibres']:
  T=rm(case['T']);r=T.rank();m=case['m'];sc(r,case['rank'])
  feasible=lambda a,b:r<=a<=min(10,m)and r<=b<=min(12,m)and a+b<=m+r
  ranks={(a,b)for a in range(r,min(10,m)+1)for b in range(r,min(12,m)+1)if feasible(a,b)}
  maxima={(a,b)for a,b in ranks if not feasible(a+1,b)and not feasible(a,b+1)}
  sem(maxima=={(a,b)for a,b,_ in case['components']},'all and only maximal feasible fibre ranks')
  def dim(a,b):
   A,B,N,P,Q=a-r,b-r,m-r,10-r,12-r
   return 2*m*r-r*r+A*(P-A)+B*(Q-B)+N*(A+B)-A*B
  for a,b,dim0 in case['components']:sc(dim(a,b),dim0)
  sem(ranks=={(p['a'],p['b'])for p in case['points']},'every feasible stratum represented')
  for index,p in enumerate(case['points']):
   X=s.zeros(10,m);Y=s.zeros(12,m)
   for j,v in p['X']:X[:,j]=vec(v)
   for j,v in p['Y']:Y[:,j]=vec(v)
   eq(X*Y.T,T);sc(X.rank(),p['a']);sc(Y.rank(),p['b']);sc(dim(p['a'],p['b']),p['dimension'])
   sc(p['local_dimension'],max(dim(a,b)for a,b in maxima if a>=p['a']and b>=p['b']))
   sc(p['scheme_tangent'],22*m-10*p['b']-12*p['a']+p['a']*p['b'])
   if index==0:
    # Actual derivative of multiplication, not just a repeated dimension formula.
    D=s.zeros(120,22*m)
    for label in range(m):
     for i in range(10):
      for j in range(12):D[12*i+j,10*label+i]=Y[j,label];D[12*i+j,10*m+12*label+j]=X[i,label]
    sc(22*m-D.rank(),p['scheme_tangent'])

def flavour(d):
 ambient=[]
 for i in range(3):
  for j in range(3):
   a=s.zeros(3);a[i,j]=1;ambient.extend((a,s.I*a))
 edges=((0,1),(0,2),(3,4),(3,5))
 expected={0:54,1:18,2:12,3:6,4:2,5:1,7:108,8:78}
 for index,case in enumerate(d['flavour']):
  gs=[cm(a)for a in case['kinetic']];ys=[cm(a)for a in case['Y']];n=None if case['M']is None else cm(case['M']);L=s.zeros(180 if n is None else 198,108)
  for k in range(108):
   species,basis=divmod(k,18);x=ambient[basis];g=gs[species]
   L[18*species:18*(species+1),k]=flat(x.conjugate().T*g+g*x)
   for edge,(left,right)in enumerate(edges):
    z=(x.T*ys[edge]if species==left else s.zeros(3))+(ys[edge]*x if species==right else s.zeros(3))
    L[108+18*edge:126+18*edge,k]=flat(z)
   if n is not None and species==5:L[180:198,k]=flat(x.T*n+n*x)
  eq(L,rm(case['equations']));K=colvecs(case['kernel'],108);eq(L*K,s.zeros(L.rows,K.cols));sc(K.rank(),K.cols);sc(108-L.rank(),case['dimension'])
  if index in expected:sc(case['dimension'],expected[index])
  for a,b in zip(ambient,case['bases']):eq(a,cm(b))
  # A finite, nontrivial baryon-frame phase and all-field -1 both obey the FULL equations.
  us=[s.I*s.eye(3),-s.I*s.eye(3),-s.I*s.eye(3),s.eye(3),s.eye(3),s.eye(3)]
  for u,g in zip(us,gs):eq(u.conjugate().T*g*u,g)
  for (a,b),y in zip(edges,ys):eq(us[a].T*y*us[b],y)
  if n is not None:eq(us[5].T*n*us[5],n)

def fields(d):
 def coefficients(a):return list(cm(a).T)
 def mul(a,b,gens):
  n=1<<len(gens);out=[s.S.Zero]*n
  for i,x in enumerate(a):
   for j,y in enumerate(b):
    f=s.prod(g for k,g in enumerate(gens)if(i&j)&(1<<k));out[i^j]+=x*y*f
  return s.Matrix([s.expand(z)for z in out])
 for case in d['fields']:
  gs=case['source_generators'];gt=case['target_generators'];a,b=coefficients(case['a']),coefficients(case['b']);eq(mul(a,b,gs),s.Matrix(coefficients(case['product'])));one=s.zeros(len(a),1);one[0]=1;eq(mul(a,coefficients(case['inverse']),gs),one)
  images=[s.Matrix(coefficients(x))for x in case['basis_images']];E=s.Matrix.hstack(*images);eq(E*s.Matrix(a),s.Matrix(coefficients(case['mapped_a'])));sc(E.rank(),len(a))
  for i in range(len(a)):
   for j in range(len(a)):
    ei=s.eye(len(a))[:,i];ej=s.eye(len(a))[:,j];eq(E*mul(ei,ej,gs),mul(images[i],images[j],gt))

def records(root,freeze):
 f=json.loads(pathlib.Path(freeze).read_text())
 for path,h in f['files'].items():sem(hashlib.sha256(pathlib.Path(path).read_bytes()).hexdigest()==h,'continuation as-used hash '+path)
 old=json.loads((root/'SESSION114_TASK_LEDGER.json').read_text());new=json.loads((root/'SESSION114_TASK_LEDGER_CONTINUATION.json').read_text());sem([x['id']for x in old['assertions']]==[x['id']for x in new['assertions']],'all original168 IDs preserved')
 sem(new['claim_strength']['S']=='NOT_PROVED','finite completion must not promote full S');sem(new['claim_strength']['T9543']=='UNRESOLVED_FAMILY_SELECTION','unknown physical eligibility is not proved independence')
 p=json.loads((root/'SESSION114_INPUT_PROVENANCE_CONTINUATION.json').read_text());oldp=json.loads((root/'SESSION114_INPUT_PROVENANCE.json').read_text());sem(p['inherited_rows']==oldp['inherited_rows'],'all77 historical rows preserved verbatim');sem(len(p['rows'])>=len(oldp['rows']),'provenance extension only')
 for row in p['rows'][len(oldp['rows']):]:sem(row['primary_class']in('Supplied equipment','Derived object'),'no new native primitive')
 proof=(root/'PROOFS.md').read_text();el=proof[proof.index('## 5. T9521'):proof.index('## 6. Family')];k0=json.loads((root/'FREEZE_S114_K0.json').read_text());sem(hashlib.sha256(el.encode()).hexdigest()==k0['eligibility_section_sha256'],'EL114-v1 unchanged')
 sem(new['original_package']=={'AD150':'ORIGINAL_OBSTRUCTION_RETAINED','fullP7':'UNREPAIRED','AD229':'UNRESOLVED','completed_S_elimination':False},'no false original-package repair')

def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--records',required=True);p.add_argument('--freeze',required=True);p.add_argument('--out',required=True);a=p.parse_args();start=time.time();data=json.loads(pathlib.Path(a.export).read_text());graded(data);fibres(data);flavour(data);fields(data);records(pathlib.Path(a.records),a.freeze)
 result={'epoch':'CONTINUATION_C0','status':'PASS','counts':dict(C),'elapsed_seconds':time.time()-start,'export_sha256':hashlib.sha256(pathlib.Path(a.export).read_bytes()).hexdigest(),'scope':'New grade decomposition, all labelled fibre rank components, all PSD kinetic/four-Yukawa/optional-Majorana linear symmetry strata and exact field embeddings; imported kernel theorem not replayed; no full S'}
 pathlib.Path(a.out).write_text(json.dumps(result,indent=2)+'\n');print(json.dumps(result,indent=2))
if __name__=='__main__':main()
