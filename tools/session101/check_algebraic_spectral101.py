#!/usr/bin/env python3
"""Independent exact verification of actual algebraic spectral certificates.
Characteristic polynomial: determinant expansion (not Java's trace recurrence).
Projectors: verify defining residue identities/ranks, not Java's construction.
"""
import argparse, hashlib, itertools, json
from fractions import Fraction as F
from pathlib import Path

Z=(F(0),);ONE=(F(1),);X=(F(0),F(1))
def norm(p):
 p=list(map(F,p)) or [F(0)]
 while len(p)>1 and not p[-1]:p.pop()
 return tuple(p)
def add(a,b):return norm([(a[i] if i<len(a) else 0)+(b[i] if i<len(b) else 0) for i in range(max(len(a),len(b)))])
def scale(a,c):return norm([c*x for x in a])
def sub(a,b):return add(a,scale(b,-1))
def mul(a,b):
 c=[F(0)]*(len(a)+len(b)-1)
 for i,x in enumerate(a):
  for j,y in enumerate(b):c[i+j]+=x*y
 return norm(c)
def div(a,b):
 assert b!=Z
 q=[F(0)]*max(1,len(a)-len(b)+1);a=norm(a)
 while a!=Z and len(a)>=len(b):
  k=len(a)-len(b);t=a[-1]/b[-1];q[k]+=t;a=sub(a,(F(0),)*k+scale(b,t))
 return norm(q),a
def monic(p):return scale(p,1/p[-1]) if p!=Z else Z
def derivative(p):return norm([i*p[i] for i in range(1,len(p))])
def gcd(a,b):
 while b!=Z:a,b=b,div(a,b)[1]
 return monic(a)
def sf(p):return monic(div(p,gcd(p,derivative(p)))[0])
def evaluate(p,t):
 v=F(0)
 for x in reversed(p):v=v*t+x
 return v
def sturm(p):
 a=[p,derivative(p)]
 if a[-1]==Z:return [p]
 while True:
  r=scale(div(a[-2],a[-1])[1],-1)
  if r==Z:return a
  a.append(r)
def variations(s,x):
 signs=[1 if evaluate(p,x)>0 else -1 for p in s if evaluate(p,x)]
 return sum(a!=b for a,b in zip(signs,signs[1:]))
def count(p,a,b):
 if len(p)<=1:return 0
 s=sturm(sf(p));return variations(s,a)-variations(s,b)
def matrix(x):return [[F(v) for v in row] for row in x]
def transpose(a):return [list(row) for row in zip(*a)]
def mm(a,b):return [[sum(x*y for x,y in zip(row,col)) for col in zip(*b)] for row in a]
def eye(n):return [[F(i==j) for j in range(n)] for i in range(n)]
def inverse(a):
 n=len(a);a=[row[:]+e for row,e in zip(a,eye(n))]
 for j in range(n):
  i=next(i for i in range(j,n) if a[i][j]);a[j],a[i]=a[i],a[j];v=a[j][j];a[j]=[x/v for x in a[j]]
  for i in range(n):
   if i!=j:
    v=a[i][j];a[i]=[x-v*y for x,y in zip(a[i],a[j])]
 return [row[n:] for row in a]
def determinant_polynomial(a):
 n=len(a);assert n<=7,'Independent determinant-expansion fixture cap7'
 out=Z
 for p in itertools.permutations(range(n)):
  term=ONE
  for i,j in enumerate(p):term=mul(term,a[i][j])
  out=add(out,scale(term,(-1)**sum(p[i]>p[j] for i in range(n) for j in range(i+1,n))))
 return out
def charpoly(a):return determinant_polynomial([[(-a[i][j],F(1)) if i==j else (-a[i][j],) for j in range(len(a))] for i in range(len(a))])
def det(a):return determinant_polynomial([[(x,) for x in row] for row in a])[0]
def pm(a,b,q):
 return [[div(sum_poly(mul(x,y) for x,y in zip(row,col)),q)[1] for col in zip(*b)] for row in a]
def sum_poly(values):
 p=Z
 for v in values:p=add(p,v)
 return p

parser=argparse.ArgumentParser();parser.add_argument('--observations',required=True);parser.add_argument('--output',required=True);args=parser.parse_args()
checks=[]
def check(key,value):checks.append({'id':key,'pass':bool(value)})
rows=[json.loads(x) for x in Path(args.observations).read_text().splitlines() if x.strip()]
check('actual_record_count',len(rows)==10)
for o in rows:
 key=o['label'];h=lambda x:hashlib.sha256(x.encode()).hexdigest()
 check(key+'.input_hash',h(o['input_canonical'])==o['input_sha256'])
 check(key+'.output_hash',h(o['operation']+'\n'+o['input_sha256']+'\n'+o['region']+'\n'+o['provenance']+'\n'+o['payload_canonical'])==o['output_sha256'])
 check(key+'.operation_identity',o['operation']=='NativeLocalDynamics.spectral-flag' and o['run_id'].startswith(o['operation']+':'))
 check(key+'.non_native_provenance',o['provenance']=='EXTERNAL_COMPARATOR')
 g,u=matrix(o['g']),matrix(o['U']);n=len(g);a=mm(inverse(g),u)
 check(key+'.positive_metric_and_symmetric_tensor',g==transpose(g) and u==transpose(u) and all(det([row[:k] for row in g[:k]])>0 for k in range(1,n+1)))
 check(key+'.raised_tensor',a==matrix(o['M']))
 cp=charpoly(a);q=sf(cp)
 check(key+'.characteristic_by_determinant',cp==norm(o['characteristic']))
 check(key+'.square_free',q==norm(o['square_free']))
 roots=o['roots'];check(key+'.all_distinct_roots_present',len(roots)==len(q)-1)
 chain=[];p=cp
 while len(p)>1:chain.append(sf(p));p=gcd(p,derivative(p))
 total=0
 for i,r in enumerate(roots):
  lo,hi=F(r['lower']),F(r['upper']);m=sum(count(p,lo,hi)==1 for p in chain);total+=m
  check(key+f'.root{i}.isolated',lo<hi and count(q,lo,hi)==1)
  check(key+f'.root{i}.multiplicity',m==r['multiplicity'] and m>0)
  if i:check(key+f'.root{i}.ordered',F(roots[i-1]['upper'])<=lo)
 check(key+'.all_multiplicities',total==n and o['q_sel']==roots[0]['multiplicity'])
 cs=[matrix(x['c']) for x in o['coefficients']];check(key+'.coefficient_degree',len(cs)==len(q)-1)
 e=[[norm([c[i][j] for c in cs]) for j in range(n)] for i in range(n)];ap=[[(x,) for x in row] for row in a];gp=[[(x,) for x in row] for row in g]
 check(key+'.idempotent_mod_squarefree',pm(e,e,q)==e)
 ae=pm(ap,e,q)
 check(key+'.exact_eigenspace_equation',all(ae[i][j]==div(mul(X,e[i][j]),q)[1] for i in range(n) for j in range(n)))
 check(key+'.metric_adjoint',pm(transpose(e),gp,q)==pm(gp,e,q))
 trace=sum_poly(e[i][i] for i in range(n))
 for i,r in enumerate(roots):
  rank_polynomial=gcd(q,sub(trace,(F(r['multiplicity']),)))
  check(key+f'.root{i}.full_projector_rank',count(rank_polynomial,F(r['lower']),F(r['upper']))==1)
 start=0;below=[];tied=None
 for i,r in enumerate(roots):
  end=start+r['multiplicity']
  if start<o['cut']<end:tied=(i,start,r['multiplicity']);break
  if end<=o['cut']:below.append(i)
  start=end
 if tied:
  i,start,d=tied;rr=o['cut']-start
  check(key+'.tie_no_selected_subspace',o['status']=='SPECTRAL_FLAG_NOT_CANONICAL' and o['selected'] is None and o['selected_rank'] is None)
  check(key+'.whole_cluster_and_prefix',o['cluster']==[i] and o['cluster_rank']==d and o['lower']==below and o['lower_rank']==start)
  check(key+'.Grassmann_dimension',o['moduli_dimension']==rr*(d-rr))
 else:check(key+'.canonical_gap_prefix',o['status']=='CANONICAL_GAP_FLAG' and o['selected']==below and o['selected_rank']==o['cut'] and o['cluster']==[] and o['lower']==below)
 check(key+'.actual_budget_record',0<o['isolation_intervals']<=16384)
by_name={o['label']:o for o in rows}
a,b=by_name['quadratic'],by_name['metric_change'];s=matrix([[1,1],[0,1]])
check('cross_record.metric_change_inputs',matrix(b['g'])==mm(transpose(s),s) and matrix(b['U'])==mm(mm(transpose(s),matrix(a['U'])),s))
check('cross_record.every_coefficient_covariant',all(matrix(y['c'])==mm(mm(inverse(s),matrix(x['c'])),s) for x,y in zip(a['coefficients'],b['coefficients'])) and a['square_free']==b['square_free'])
passed=sum(c['pass'] for c in checks)
report={'profile':'INDEPENDENT_EXACT_ALGEBRAIC_SPECTRAL_CERTIFICATES','total':len(checks),'passed':passed,'actual_Java_observations_verified':len(rows),'uses_Java_expected_values':False,'characteristic_algorithm':'Leibniz determinant expansion, not Java trace recurrence','projector_algorithm':'verify residue idempotence/eigen/adjoint identities and isolated-root ranks, not Java divided-difference construction','physical_native_claims':0,'checks':checks}
Path(args.output).write_text(json.dumps(report,indent=2)+'\n');print(f'algebraic independent: {passed}/{len(checks)}; actual records {len(rows)}')
if passed!=len(checks):
 for c in checks:
  if not c['pass']:print('FAIL',c['id'])
 raise SystemExit(1)
