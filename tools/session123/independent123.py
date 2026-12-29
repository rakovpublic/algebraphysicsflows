#!/usr/bin/env python3
"""Native input reconstruction + DIRECT full Hom trace products.
No Java charge table, anomaly formula or verdict is used as a premise.
The old independent bit-Clifford model reconstructs maximal native isotropy;
this verifier forms the elementary Hom action itself, not the production
factored cubic formula. Uses only the existing exact Q(i) arithmetic.
"""
import argparse,copy,datetime,hashlib,json,pathlib,sys
root=pathlib.Path(__file__).resolve().parents[2]
sys.path[:0]=[str(root/'tools/session122'),str(root/'tools/session120')]
import independent122_c2 as n
b=n.b
M,Z,dec,mm,eye,ck,eq=n.M,n.Z,n.dec,n.mm,n.eye,n.ck,n.eq

def sparse(a):return {(i,j):z for i,row in enumerate(a.d) for j,z in enumerate(row) if z}
def smul(a,c):
 rows={}
 for (k,j),z in c.items():rows.setdefault(k,[]).append((j,z))
 o={}
 for (i,k),z in a.items():
  for j,w in rows.get(k,[]):o[i,j]=o.get((i,j),Z())+z*w
 return {k:v for k,v in o.items() if v}
def trpair(a,c):
 z=Z()
 for (i,j),x in a.items():
  y=c.get((j,i))
  if y:z=z+x*y
 return z
def trace(a):return sum((z for (i,j),z in a.items() if i==j),Z())
def hom(x,y):
 dim=x.r*y.r;h=M(dim,dim)
 for i in range(x.r):
  for j in range(y.r):
   for k in range(x.r):h.d[i*y.r+j][k*y.r+j]=h.d[i*y.r+j][k*y.r+j]+x.d[i][k]
   for l in range(y.r):h.d[i*y.r+j][i*y.r+l]=h.d[i*y.r+j][i*y.r+l]-y.d[l][j]
 return sparse(h)
def tensors(xs):
 d=len(xs);q=[[smul(xs[a],xs[c]) for c in range(d)] for a in range(d)]
 linear=[trace(a) for a in xs]
 cubic=[[[trpair(xs[a],q[c][e])+trpair(xs[a],q[e][c]) for e in range(d)] for c in range(d)] for a in range(d)]
 return linear,cubic
def check_tensor(out,lin,cub,leftlin,leftcub,nr,sr):
 d=len(lin);ck((out['generators'],out['target_dimension'],out['source_dimension'])==(d,nr,sr),'complete actual tensor type')
 eq(dec(out['linear']),M(1,d,[lin]),'DIRECT full Hom linear trace')
 eq(dec(out['left_linear']),M(1,d,[leftlin]),'native left-only linear trace retained separately')
 ck(len(out['cubic'])==len(out['left_cubic'])==d,'full cubic tuple, not a sample')
 for a in range(d):
  eq(dec(out['cubic'][a]),M(d,d,cub[a]),'DIRECT elementary-Hom cubic tensor')
  eq(dec(out['left_cubic'][a]),M(d,d,leftcub[a]),'actual left-only cubic tensor')
 ck(out['linear_zero']==all(not z for z in lin),'computed linear-zero status')
 ck(out['cubic_zero']==all(not z for aa in cub for row in aa for z in row),'computed cubic-zero status')
def restricted(gs,k,size):return [n.lin(gs,n.column(k,a)) for a in range(k.c)]
def expected(src):
 d=src['g'].c;r=src['w'].c;xs=src['xs'];ys=src['sg'];hs=[hom(x,y) for x,y in zip(xs,ys)];lin,cub=tensors(hs);ll,lc=tensors([sparse(a) for a in xs])
 kl=n.kernel(M(1,d,[[Z(z.i) for z in lin]]));kn=mm(src['g'],kl)
 kx=restricted(xs,kl,16);ky=restricted(ys,kl,r);klin,kcub=tensors([hom(x,y) for x,y in zip(kx,ky)]);kll,klc=tensors([sparse(a) for a in kx])
 # Same ordered Clifford volume, reconstructed from the original BIT operators.
 vol=eye(32)
 for gamma in n.GA:vol=mm(vol,gamma)
 v=M(16,16,[[vol.d[i][j] for j in n.EVEN] for i in n.EVEN]);cs=[];z=eye(16)
 while True:
  cs.append(z);z=mm(z,v)
  if z.d==eye(16).d:break
  ck(len(cs)<=20,'finite Clifford volume order')
 return dict(d=d,r=r,xs=xs,ys=ys,hs=hs,lin=lin,cub=cub,ll=ll,lc=lc,kl=kl,kn=kn,kx=kx,ky=ky,klin=klin,kcub=kcub,kll=kll,klc=klc,volume=v,center=cs)
def check_case(x,s,e):
 d=e['d'];r=e['r'];check_tensor(x['traces'],e['lin'],e['cub'],e['ll'],e['lc'],16,r)
 # Kernel BASIS is permitted to differ: complete IMAGE equality is required.
 n.same(e['kl'],dec(x['linear_kernel']),'maximal full mixed-trace kernel in original real Lie coordinates')
 n.same(e['kn'],dec(x['linear_kernel_native']),'complete embedded native trace-kernel algebra')
 connected=s['x']['gram_components']==1
 ck(x['connected_gram']==connected,'native Gram connectivity, not source graph')
 point=n.kernel(n.equations(s['points'],True));point_equal=point.c==e['kn'].c and n.rank(n.cat(point,e['kn']))==point.c
 ck(x['point_is_linear_kernel']==point_equal,'point/kernel comparison not guessed from dimensions')
 # Recompute on the EXPORTED basis too; equivalent bases need not have equal coordinates.
 k=dec(x['linear_kernel'])
 eq(mm(s['g'],k),dec(x['linear_kernel_native']),'SAME exported kernel coordinate embedding, not independently rebased columns')
 kx=restricted(e['xs'],k,16);ky=restricted(e['ys'],k,r)
 kl,kc=tensors([hom(a,c) for a,c in zip(kx,ky)]);ll,lc=tensors([sparse(a) for a in kx])
 check_tensor(x['kernel_traces'],kl,kc,ll,lc,16,r)
 cz=all(not z for aa in kc for row in aa for z in row);ck(x['maximal_local_trace_free_ideal']==cz,'greatest local-trace-free ideal criterion')
 if connected:
  ck(point_equal and cz,'connected-Gram theorem proved on actual input')
  phase=s['phase'];ch=M(1,d,[phase.d[0]])
  eq(dec(x['character']),ch,'canonical source-independent common ray character')
  for row in phase.d:ck(row==phase.d[0],'no averaged disconnected character')
  zeros=[]
  for a in range(d):
   y=e['ys'][a]-eye(r).scale(Z(0,1)*ch.d[0][a]);eq(y,M(r,r),'native character untwist annihilates ENTIRE seed action');zeros.append(y)
  ul,uc=tensors([hom(a,c) for a,c in zip(e['xs'],zeros)])
  check_tensor(x['twist'],ul,uc,e['ll'],e['lc'],16,r)
  ck(all(not z for z in ul) and all(not z for aa in uc for row in aa for z in row),'untwist has all linear/cubic tensors zero')
 else:ck(x['twist'] is None and x['character'] is None,'disconnected case not silently untwisted by averaging')
 eq(dec(x['volume']),e['volume'],'BIT Clifford volume, not a supplied central scalar')
 ck(len(x['central_actions'])==len(e['center'])==x['central_order'],'complete volume-generated group order')
 left=0;hk=0
 for saved,z in zip(x['central_actions'],e['center']):
  eq(dec(saved),z,'actual ordered central group action');zw=mm(s['wr'],mm(z,s['w']));phase=z.d[0][0]
  eq(z,eye(16).scale(phase),'native center scalar on full spin carrier');eq(zw,eye(r).scale(phase),'SAME central scalar on native source span')
  if z.d==eye(16).d:left+=1
  # DIRECT finite group Hom action on all elementary basis coefficients.
  zi=n.inv(zw)
  for i in range(16):
   for j in range(r):
    u=M(16,r);u.d[i][j]=Z(1);eq(mm(z,mm(u,zi)),u,'full central element acts trivially on EVERY Hom basis element')
  hk+=1
 ck((x['left_center_kernel_order'],x['hom_center_kernel_order'])==(left,hk),'different global central kernels retained')
 return {'complex':s['x']['complex'],'seed_rank':r,'gram_components':s['x']['gram_components'],'ray_dimension':d,'point_dimension':point.c,'linear_kernel_dimension':e['kl'].c,'linear_zero':all(not z for z in e['lin']),'cubic_zero':all(not z for aa in e['cub'] for row in aa for z in row),'greatest_local_trace_free_ideal':cz,'canonical_untwist':connected,'global_hom_kernel_order':hk,'left_central_kernel_order':left}

def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();path=pathlib.Path(a.export);data=json.loads(path.read_text());sources={};expect={};results=[]
 for x in data['configurations']:
  ci=x['source']['complex'];print('S123 native reconstruction',ci,flush=True);s=n.reconstruct(x['source']);e=expected(s);sources[ci]=s;expect[ci]=e;results.append(check_case(x,s,e))
 ck(sorted(sources)==list(range(16)),'entire original native catalog, including zero Lie algebra and source obstruction')
 # A common invertible coordinate change is legitimate; inconsistent cross-field
 # changes are not. The reference kernel has identically zero trace tensors.
 rebased=copy.deepcopy(data['configurations'][0])
 for key in ['linear_kernel','linear_kernel_native']:
  for entry in rebased[key]['entries']:
   if entry[1]==0:entry[2]=str(2*n.F(entry[2]));entry[3]=str(2*n.F(entry[3]))
 check_case(rebased,sources[0],expect[0])
 accepted=dict(b.counts);rejected=[]
 def negative(label,change):
  x=copy.deepcopy(data['configurations'][0]);change(x)
  try:check_case(x,sources[0],expect[0])
  except (AssertionError,ValueError,ZeroDivisionError,IndexError,StopIteration):rejected.append(label);return
  raise AssertionError('corruption survived: '+label)
 def bump(m):m['entries'].append([0,0,'999','0'])
 negative('wrong_full_Hom_linear_trace',lambda x:bump(x['traces']['linear']))
 negative('wrong_full_Hom_cubic_tensor',lambda x:bump(x['traces']['cubic'][0]))
 negative('left_only_trace_substituted_for_Hom',lambda x:x['traces'].__setitem__('linear',copy.deepcopy(x['traces']['left_linear'])))
 negative('corrupt_trace_kernel',lambda x:bump(x['linear_kernel']))
 negative('corrupt_embedded_trace_kernel',lambda x:bump(x['linear_kernel_native']))
 negative('false_Gram_connectivity',lambda x:x.__setitem__('connected_gram',not x['connected_gram']))
 negative('false_maximality_status',lambda x:x.__setitem__('maximal_local_trace_free_ideal',not x['maximal_local_trace_free_ideal']))
 negative('wrong_common_character',lambda x:bump(x['character']))
 negative('wrong_untwisted_cubic',lambda x:bump(x['twist']['cubic'][0]))
 negative('fake_volume',lambda x:bump(x['volume']))
 negative('omit_nontrivial_center',lambda x:x['central_actions'].pop())
 negative('wrong_center_order',lambda x:x.__setitem__('central_order',1))
 negative('conjugation_kernel_claimed_faithful',lambda x:x.__setitem__('hom_center_kernel_order',1))
 negative('left_only_kernel_claimed_equal_to_Hom',lambda x:x.__setitem__('left_center_kernel_order',x['hom_center_kernel_order']))
 # Raw source corruption is checked against the same original chart construction,
 # not accepted because the subsequent Java-derived tensors are self-consistent.
 bad=copy.deepcopy(data['configurations'][0]['source']['vertices'][0]);bad['chart']=1-bad['chart']
 try:eq(n.nativepoint(bad)[1],sources[0]['points'][0],'corrupted actual chart must fail original label equality')
 except AssertionError:rejected.append('corrupt_native_chart')
 else:raise AssertionError('native chart mutation survived')
 r={'status':'PASS','scope':'native finite representation trace/character/global-kernel certificates; no physical chirality, group selection or author adoption','export_sha256':hashlib.sha256(path.read_bytes()).hexdigest(),'positive_counts':accepted,'configurations':results,'java_rejections':data['java_rejections'],'corruption_controls_rejected':rejected,'legitimate_basis_changes_accepted':['consistent_invertible_kernel_rebasing_in_coordinate_and_native_exports'],'universal_proof':'docs/audit/session123/DERIVATION.md; computation is finite verification, not a substitute for proof','utc':datetime.datetime.now(datetime.timezone.utc).isoformat()}
 pathlib.Path(a.receipt).write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2))
if __name__=='__main__':main()
