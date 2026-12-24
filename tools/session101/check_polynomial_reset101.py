#!/usr/bin/env python3
"""Independent Fraction verification of actual declared polynomial reset exports; no system/ideal solver."""
import argparse,hashlib,json
from fractions import Fraction as Q
from pathlib import Path

P=argparse.ArgumentParser();P.add_argument('--observations',required=True,type=Path);P.add_argument('--output',required=True,type=Path);args=P.parse_args();checks=0

def ck(value,where):
 global checks
 checks+=1
 if not value:raise AssertionError(where)
def qarray(a):return [Q(x)for x in a]
def matrix(a):return [qarray(row)for row in a]
def rank(a):
 a=[row[:]for row in a];r=0
 if not a:return 0
 for j in range(len(a[0])):
  k=next((k for k in range(r,len(a))if a[k][j]),None)
  if k is None:continue
  a[r],a[k]=a[k],a[r];d=a[r][j];a[r]=[x/d for x in a[r]]
  for k in range(len(a)):
   if k!=r:
    d=a[k][j];a[k]=[x-d*y for x,y in zip(a[k],a[r])]
  r+=1
  if r==len(a):break
 return r
def mul(a,b):return [[sum((x*y for x,y in zip(row,col)),Q(0))for col in zip(*b)]for row in a]
def normalize(terms,n):
 d={}
 for t in terms:
  power=tuple(t['powers']);ck(len(power)==n and all(isinstance(k,int)and 0<=k<=8 for k in power)and sum(power)<=8,'bounded raw polynomial domain');d[power]=d.get(power,Q(0))+Q(t['coefficient'])
 return {k:v for k,v in d.items()if v}
def evaluate(p,x):return sum((c*prod(v**k for v,k in zip(x,power))for power,c in p.items()),Q(0))
def prod(a):
 y=Q(1)
 for x in a:y*=x
 return y
def derivative(p,j):
 d={}
 for power,c in p.items():
  if power[j]:
   k=list(power);k[j]-=1;key=tuple(k);d[key]=d.get(key,Q(0))+c*power[j]
 return {k:v for k,v in d.items()if v}
def add(d,k,v):d[k]=d.get(k,Q(0))+v

def execution(o,state=False):
 pre='state_'if state else'';operation=o[pre+'operation'];canonical=o[pre+'input_canonical'];payload=o[pre+'payload_canonical'];ih=hashlib.sha256(canonical.encode()).hexdigest();ck(o[pre+'input_sha256']==ih,'execution actual input bytes');output=hashlib.sha256((operation+'\n'+ih+'\n'+o['region']+'\n'+o['provenance']+'\n'+payload).encode()).hexdigest();ck(output==o[pre+'output_sha256'],'execution payload bytes');ck(o[pre+'run_id'].startswith(operation+':'),'per-call identity shape')

result={'status':'FAIL','failures':1,'profile':'INDEPENDENT_EXACT_POLYNOMIAL_RESET_IDENTITY_VERIFICATION_NOT_GENERIC_IDEAL_SOLVING','full_170_acceptance':False}
try:
 rows=[json.loads(s)for s in args.observations.read_text().splitlines()if s.strip()];ck(len(rows)==13,'all thirteen actual producer cases');ids=set();labels=set()
 for o in rows:
  label=o['label'];ck(label not in labels,'unique actual case');labels.add(label);execution(o);execution(o,True)
  for k in ['run_id','state_run_id']:ck(o[k]not in ids,'distinct invocation identity');ids.add(o[k])
  ck(o['provenance']=='EXTERNAL_COMPARATOR'and not o['native_map']and o['q_metric']is None and o['q_event_native']is None,'no declared-to-native promotion');ck(o['field']=='R_WITH_Q_COEFFICIENTS','real fibre convention');n=o['domain_dimension'];m=o['codomain_dimension'];x=qarray(o['point']);inc=matrix(o['inclusion']);polys=[normalize(ts,n)for ts in o['polynomials']];ck(len(x)==n and len(polys)==m,'map domain/codomain');k=len(inc[0]);ck(len(inc)==n and rank(inc)==k,'injective actual leaf');j=[[evaluate(derivative(p,c),x)for c in range(n)]for p in polys];ck(j==matrix(o['jacobian']),'analytic polynomial derivative');restricted=mul(j,inc);r=rank(j);s=rank(restricted);ck(o['full_nullity']==n-r,'full rank-nullity');ck(o['spatial_nullity']==k-s,'restricted rank-nullity');affine=all(sum(power)<=1 for p in polys for power in p);full=affine or r==min(m,n);spatial=affine or s==min(m,k);ck(o['full_constant_rank']==full,'full local constant-rank hypothesis');ck(o['spatial_constant_rank']==spatial,'separate leaf constant-rank hypothesis');ck(o['full_fibre']==(n-r if full else None),'full real fibre theorem/unknown');ck(o['spatial_fibre']==(k-s if spatial else None),'spatial real fibre theorem/unknown');post=[evaluate(p,x)for p in polys];ck(post==qarray(o['post_state']),'actual map value,not Jx')
  if 'full_kernel'in o:
   for name,basis,operator,nullity in [('full_kernel',matrix(o['full_kernel']),j,n-r),('spatial_kernel',matrix(o['spatial_kernel']),restricted,k-s)]:
    ck(len(basis)==nullity and rank(basis)==nullity,name+' independent complete basis')
    for v in basis:ck(all(sum((a*b for a,b in zip(row,v)),Q(0))==0 for row in operator),name+' annihilation')
  if 'A'not in o:ck(not o['module_verified']and o['state_status']=='CONSTRAINT_MAP_ABSENT','no fabricated constraint identity');continue
  A=matrix(o['A']);b=qarray(o['b']);C=matrix(o['C']);d=qarray(o['d']);T=matrix(o['T']);ta=mul(T,A);tb=[sum((u*v for u,v in zip(row,b)),Q(0))for row in T];residuals=[]
  for row,cd in enumerate(C):
   res={}
   for c,p in zip(cd,polys):
    for power,v in p.items():add(res,power,c*v)
   for col,v in enumerate(ta[row]):
    power=[0]*n;power[col]=1;add(res,tuple(power),-v)
   add(res,(0,)*n,tb[row]-d[row]);residuals.append({power:v for power,v in res.items()if v})
  verified=all(not p for p in residuals);ck(o['module_verified']==verified,'supplied constant-coefficient global identity');ck(o['state_status']==('DECLARED_CONSTRAINT_TRANSPORT_VERIFIED'if verified else'CONSTRAINT_TRANSPORT_FAILED'),'constraint status from identity,not sample')
 ck(rows[3]['full_constant_rank']and not rows[3]['spatial_constant_rank'],'decisive curved zero-point falsifier');ck(labels=={'curved/'+str(x)for x in range(-3,4)}|{'square_zero','constant','cancellation/0','cancellation/3','deceptive','translation'},'exact coverage labels');result.update(status='PASS',failures=0,checks=checks,actual_cases=len(rows),distinct_invocations=len(ids),kernel_bases_exported=all('full_kernel'in o for o in rows),raw_sha256=hashlib.sha256(args.observations.read_bytes()).hexdigest(),checker_sha256=hashlib.sha256(Path(__file__).read_bytes()).hexdigest(),scope='Exact derivatives/ranks/local constant-rank sufficient conditions and supplied polynomial identities over R with Q coefficients. No generic ideal membership,fibre decomposition or native reset is inferred.')
except Exception as e:result.update(checks=checks,error=repr(e));raise
finally:args.output.parent.mkdir(parents=True,exist_ok=True);args.output.write_text(json.dumps(result,indent=2)+'\n');print(json.dumps(result))
