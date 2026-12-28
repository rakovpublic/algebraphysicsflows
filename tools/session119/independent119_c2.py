#!/usr/bin/env python3
"""One independent C2 equation reconstruction using only Python fractions.
No Java invocation, source-operator synthesis or predecessor acceptance imports.
Universal claims rely on the frozen proof, not extrapolation from these controls.
"""
import argparse,datetime,hashlib,json,math,pathlib,time,traceback
from fractions import Fraction as F
Z=(F(0),F(0));O=(F(1),F(0))
COUNTS={'new_matrix_checks':0,'new_entry_comparisons':0,'parent_matrix_comparisons':0,'parent_entry_comparisons':0,'scalar_checks':0,'administrative_checks':0}
def check(ok,label,admin=False):
 COUNTS['administrative_checks' if admin else 'scalar_checks']+=1
 if not ok:raise AssertionError(label)
def plus(a,b):return (a[0]+b[0],a[1]+b[1])
def neg(a):return (-a[0],-a[1])
def times(a,b):return (a[0]*b[0]-a[1]*b[1],a[0]*b[1]+a[1]*b[0])
def conj(a):return (a[0],-a[1])
def zero(n,m):return [[Z for j in range(m)] for i in range(n)]
def eye(n):return [[O if i==j else Z for j in range(n)] for i in range(n)]
def add(a,b):return [[plus(x,y) for x,y in zip(ar,br)] for ar,br in zip(a,b)]
def scale(a,z):return [[times(x,z) for x in row] for row in a]
def adj(a):return [[conj(a[i][j]) for i in range(len(a))] for j in range(len(a[0]))]
def mul(a,b):
 r=zero(len(a),len(b[0]));assert len(a[0])==len(b)
 for i in range(len(a)):
  for j in range(len(b[0])):
   for k in range(len(b)):r[i][j]=plus(r[i][j],times(a[i][k],b[k][j]))
 return r
def eq(a,b,label,parent=False):
 prefix='parent_' if parent else 'new_';COUNTS[prefix+('matrix_comparisons' if parent else 'matrix_checks')]+=1
 if len(a)!=len(b) or any(len(ar)!=len(br) for ar,br in zip(a,b)):raise AssertionError(label+' shape')
 for i,(ar,br) in enumerate(zip(a,b)):
  for j,(x,y) in enumerate(zip(ar,br)):
   COUNTS[prefix+'entry_comparisons']+=1
   if x!=y:raise AssertionError(f'{label} entry {i},{j}: {x} != {y}')
def unpack(v):
 check(set(v)=={'rows','columns','entries'},'explicit matrix schema',True);n=v['rows'];m=v['columns'];check(isinstance(n,int) and isinstance(m,int) and n>0 and m>0,'positive finite control shape',True);a=zero(n,m);seen=set()
 for i,j,re,im in v['entries']:
  if not (0<=i<n and 0<=j<m and (i,j) not in seen):raise AssertionError('malformed sparse coefficient')
  seen.add((i,j));a[i][j]=(F(re),F(im))
 return a
def compare(a,v,label,parent=False):eq(a,unpack(v),label,parent)
def model(n,m,seed):return [[(F((seed+3*i+j)%7-3),F((seed+i+2*j)%5-2)) for j in range(m)] for i in range(n)]
def polynomial(xs,y):
 out=zero(4,len(xs[0][0]))
 for k,x in enumerate(xs):out=add(out,scale(x,(F(y**k,math.factorial(k)),F(0))))
 return out
G=zero(4,4)
for _i,_s in enumerate([-1,-1,1,1]):G[_i][_i]=(F(_s),F(0))
def degree(eps,k):
 h=eps*(-1)**k;ids=[i for i,s in enumerate([-1,-1,1,1]) if s==h];I=zero(4,2)
 for j,i in enumerate(ids):I[i][j]=O
 R=adj(I);P=mul(I,R);C=add(eye(4),scale(G,(F(-h),F(0))))
 return h,C,I,R,P

def run(a):
 w=pathlib.Path(a.worktree);f=json.loads(pathlib.Path(a.freeze).read_text());check(f['epoch']=='S119C2K0','distinct new frozen epoch',True)
 for p,h in f['files'].items():check(hashlib.sha256((w/p).read_bytes()).hexdigest()==h,'actual frozen source/proof/control '+p,True)
 for p,h in f['authority_files'].items():check(hashlib.sha256(pathlib.Path(p).read_bytes()).hexdigest()==h,'actual unchanged authority '+p,True)
 records=json.loads((w/'docs/audit/session119/continuation2/SESSION119_C2_RECORDS.json').read_text());check(records['baseline']=='acfd4565b45a9fbe0f4b5688b55b80d7db9fef82','accepted original owned baseline',True)
 for p,h in records['preserved_record_sha256'].items():check(hashlib.sha256((w/p).read_bytes()).hexdigest()==h,'preserved old record '+p,True)
 check([t['id'] for t in records['appended_tasks']]==['T11537','T11538','T11539'] and records['next_unused']=='T11540','three genuine delta obligations only',True)
 check(not records['scientific_status']['full_S'] and records['scientific_status']['actual_source_leakage']=='NOT_COMPUTED' and records['scientific_status']['T10688']=='UNRESOLVED_FAMILY_SELECTION','no physical promotion',True)
 x=json.loads(pathlib.Path(a.export).read_text());expected=[(eps,q) for eps in [1,-1] for q in [0,1,4]];check(len(x['cases'])==len(expected),'six new sign/degree controls')
 for v,(eps,q) in zip(x['cases'],expected):
  m=1 if q==0 else 2 if q==1 else 5;check((v['epsilon'],v['order'],v['coefficient_columns'])==(eps,q,m),'explicit parity/order/arbitrary untouched columns');check(v['spin_jet_dimension']==2*(q+1) and v['zero_trace_spin_dimension']==2*q,'factored dimensions, no selected physical family')
  compare(G,v['gamma5'],'existing ordinary chirality dictionary representative',True);check(len(v['degrees'])==q+1,'all normal derivative degrees')
  for key in ['coordinates','derivatives','raw','projected','zero_trace_coordinates','zero_trace_derivatives']:check(len(v[key])==q+1,'complete serialized jet '+key)
  check(len(v['polynomial_evaluations'])==2,'both polynomial samples')
  xs=[];zs=[]
  for k,z in enumerate(v['degrees']):
   h,C,I,R,P=degree(eps,k);check(z['degree']==k and z['chirality']==h,'differentiated parity sign')
   for label,b in [('constraint',C),('inclusion',I),('retraction',R),('projector',P)]:compare(b,z[label],f'degree {k} {label}')
   eq(mul(C,I),zero(4,2),'complete parity-kernel inclusion');eq(mul(R,I),eye(2),'coordinate retraction');eq(mul(P,P),P,'parity projector idempotence');eq(adj(P),P,'dictionary parity projector adjoint');eq(mul(C,P),zero(4,4),'projected jet satisfies constraint');eq(scale(P,(F(2),F(0))),add(eye(4),scale(G,(F(h),F(0)))),'explicit parity projector; not source physical admission')
   c=model(2,m,7+k);raw=model(4,m,13+k);xx=mul(I,c);zc=zero(2,m) if k==0 else model(2,m,31+k);zz=mul(I,zc);xs.append(xx);zs.append(zz)
   compare(c,v['coordinates'][k],'fresh coefficient control');compare(xx,v['derivatives'][k],'actual included derivative');compare(raw,v['raw'][k],'fresh raw coefficient control');compare(mul(P,raw),v['projected'][k],'mathematical raw-jet parity projection');eq(mul(R,xx),c,'complete derivative coordinate recovery');compare(zc,v['zero_trace_coordinates'][k],'arbitrary higher zero-trace coordinate');compare(zz,v['zero_trace_derivatives'][k],'full zero-trace kernel inclusion')
  check(len(v['derivatives'])==q+1 and len(v['zero_trace_derivatives'])==q+1,'no missing higher derivatives');eq(zs[0],zero(4,m),'zero value trace')
  if q:
   check(any(t!=Z for row in zs[1] for t in row),'nonzero higher derivative with zero field trace');compare(zs[1],v['derivative_trace_of_zero_trace_jet'],'normal derivative need not preserve zero-trace kernel');eq(mul(degree(eps,0)[3],zs[1]),zero(2,m),'retained-chirality first derivative vanishes for smooth parity extension')
   check(len(v['derivative'])==q and len(v['derivative_of_zero_trace_primitive'])==q,'correct opposite-parity derivative order');check(len(v['zero_trace_primitive'])==q+1 and len(v['constant_jet'])==q+1,'complete primitive and constant split')
   for k in range(q+1):
    lift=zero(4,m) if k==0 else xs[k];constant=xs[0] if k==0 else zero(4,m);compare(lift,v['zero_trace_primitive'][k],'unique zero-trace primitive');compare(constant,v['constant_jet'][k],'constant kernel of normal derivative');eq(add(constant,lift),xs[k],'complete constant plus zero-value jet splitting')
   for k in range(q):
    compare(xs[k+1],v['derivative_of_zero_trace_primitive'][k],'derivative and zero-trace primitive are inverse on derivative jets')
    compare(xs[k+1],v['derivative'][k],'derivative shift WITHOUT factorial factors');eq(mul(degree(-eps,k)[1],xs[k+1]),zero(4,m),'normal derivative has opposite parity codomain')
   compare(xs[1],v['derivative_of_order_one_truncation'][0],'differentiate after actual truncation');compare(xs[1],v['order_zero_truncation_of_derivative'][0],'actual truncate after differentiation')
   if q>=2:
    check(len(v['second_derivative'])==q-1,'second derivative order')
    for k in range(q-1):compare(xs[k+2],v['second_derivative'][k],'second derivative restores original parity')
  else:check('derivative' not in v,'no derivative defined from value-only jet')
  for ev,y in zip(v['polynomial_evaluations'],[1,2]):
   check(ev['y']==y,'nontrivial polynomial sample');pp=polynomial(xs,y);pm=polynomial(xs,-y);compare(pp,ev['positive'],'local realizing polynomial positive');compare(pm,ev['negative'],'local realizing polynomial negative');eq(pp,scale(mul(G,pm),(F(eps),F(0))),'polynomial realizes parity at sample; general proof frozen separately')
 check(x['large_order_descriptor']==[2**31-1,2**32,2**32-2],'dimension arithmetic and factored constructor without order-sized allocation');check(x['graph_node_count']==115,'new typed graph inventory only',True)
 return {'cases':6,'epsilon_values':[1,-1],'orders':[0,1,4],'coefficient_column_controls':[1,2,5],'scope':'new local source-conditional parity jets only; no D_CDT, physical K, global/operator domain or actual leakage','counts':dict(COUNTS)}

def main():
 p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();dest=pathlib.Path(a.receipt)
 if dest.exists():raise RuntimeError('No overwrite/replay of an existing independent C2 receipt')
 start=time.monotonic();r={'schema':'S119C2K0_INDEPENDENT_RECONSTRUCTION','started_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'predecessor_acceptance_called':False,'source_operator_synthesized':False,'as_used_sha256':hashlib.sha256(pathlib.Path(a.freeze).read_bytes()).hexdigest()}
 try:r.update(run(a));r['status']='PASS'
 except Exception as e:r.update(status='FAIL',error=repr(e),counts=dict(COUNTS));traceback.print_exc()
 r['elapsed_seconds']=time.monotonic()-start;r['ended_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();dest.parent.mkdir(parents=True,exist_ok=True);dest.write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2));return 0 if r['status']=='PASS' else 1
if __name__=='__main__':raise SystemExit(main())
