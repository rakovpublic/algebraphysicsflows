#!/usr/bin/env python3
"""Final-gate verification of supplied polynomial module witnesses;no witness/ideal solver."""
from pathlib import Path
from fractions import Fraction as Q
import argparse,json
from check_reset_component_records101 import poly,evalp,matrix

def add(a,b):
 out=dict(a)
 for p,c in b.items():out[p]=out.get(p,Q(0))+c
 return{p:c for p,c in out.items()if c}
def scale(a,q):return{p:c*q for p,c in a.items()if c*q}
def affine(a,b):
 n=len(a);out={tuple([0]*n):b}if b else{}
 for k,c in enumerate(a):
  if c:p=[0]*n;p[k]=1;out[tuple(p)]=c
 return out
def multiply_affine(a,b):
 if any(sum(p)>1 for p in b):raise ValueError('Only supplied-polynomial times affine-generator arithmetic')
 out={}
 for p,x in a.items():
  for q,y in b.items():
   key=tuple(i+j for i,j in zip(p,q))
   if sum(key)>8:raise ValueError('Product degree cap8')
   out[key]=out.get(key,Q(0))+x*y
 return{p:c for p,c in out.items()if c}
def derivative(a,k):
 out={}
 for p,c in a.items():
  if p[k]:q=list(p);q[k]-=1;out[tuple(q)]=c*p[k]
 return out
def verify(folder):
 checks=[];observations=[]
 def ck(name,value):checks.append({'id':name,'pass':bool(value)})
 paths=sorted(Path(folder).glob('*.json'))
 if not paths:raise ValueError('Actual final-gate module observations required')
 for path in paths:
  if path.stat().st_size>16*1024*1024:raise ValueError('Observation cap16MiB')
  d=json.loads(path.read_text());name=path.stem
  ck(name+'.schema',d['schema']=='S101_SUPPLIED_POLYNOMIAL_CONSTRAINT_MODULE-v1');ck(name+'.no_native_reset_or_rank',d['native_reset']is False and d['q_event_native']is None);ck(name+'.registered_producer_labels',d['operation']in('NativeResetDifferential.apply-reset','NativeResetDifferential.constraint-transport')and d['reset_operation']in tuple('NativeResetDifferential.'+s for s in('validate-map','rank-comparison','differentiate','spatial-kernel','full-nullity','fibre-analysis')))
  if d['map_kind']=='NATIVE_MAP_ABSENT'or d['pre_state']is None:
   ck(name+'.absent_propagation',d['status']=='RESET_TRANSPORT_NOT_DERIVED'and d['post_state']is None and d['pre_residual']is None and d['post_residual']is None and d['T_at_point']is None and d['generator_residuals']==[]and d['differential_modulo_ideal_residuals']==[]and d['global_module_verified']is False and d['event_constraint_preserved']is False);observations.append(path.name);continue
  if d['map_kind']!='DECLARED_POLYNOMIAL_MAP':raise ValueError('This profile requires actual addressed polynomial resets')
  point=[Q(x)for x in d['pre_state']];n=len(point)
  if not 1<=n<=12:raise ValueError('Domain cap1..12')
  outputs=[poly(p,n)for p in d['map_outputs']]
  if not 1<=len(outputs)<=12:raise ValueError('Codomain cap1..12')
  post=[evalp(p,point)for p in outputs];ck(name+'.actual_post_state',[Q(x)for x in d['post_state']]==post)
  if d['A']is None:
   ck(name+'.missing_constraint_module',d['status']=='CONSTRAINT_MAP_ABSENT'and d['global_module_verified']is False and d['event_constraint_preserved']is False and d['T_at_point']is None);observations.append(path.name);continue
  a=matrix(d['A']);c=matrix(d['C']);b=[Q(x)for x in d['b']];constant=[Q(x)for x in d['d']];s=len(a);t=len(c)
  if len(a[0])!=n or len(c[0])!=len(outputs)or len(b)!=s or len(constant)!=t or len(d['T_polynomials'])!=t or any(len(row)!=s for row in d['T_polynomials']):raise ValueError('Actual map/generator/witness dimensions disagree')
  ts=[[poly(p,n)for p in row]for row in d['T_polynomials']]
  if sum(len(p)for row in ts for p in row)>256 or any(sum(p)>7 for row in ts for polynomial in row for p in polynomial):raise ValueError('Witness caps:total256terms,degree7')
  generators=[affine(row,-q)for row,q in zip(a,b)];pre_residual=[evalp(p,point)for p in generators];post_residual=[sum((x*y for x,y in zip(row,post)),Q(0))-q for row,q in zip(c,constant)];at_point=[[evalp(p,point)for p in row]for row in ts];residuals=[];differentials=[]
  for i in range(t):
   lhs=affine([Q(0)]*n,-constant[i])
   for weight,p in zip(c[i],outputs):lhs=add(lhs,scale(p,weight))
   rhs={}
   for coefficient,g in zip(ts[i],generators):rhs=add(rhs,multiply_affine(coefficient,g))
   residual=add(lhs,scale(rhs,Q(-1)));residuals.append(residual)
   # Differentiate the independently formed generator image,not Java's product-rule output.
   for k in range(n):differentials.append(derivative(residual,k))
  global_ok=all(not p for p in residuals)and all(not p for p in differentials);event_ok=global_ok and all(x==0 for x in pre_residual+post_residual)
  ck(name+'.pre_residual',[Q(x)for x in d['pre_residual']]==pre_residual);ck(name+'.post_residual',[Q(x)for x in d['post_residual']]==post_residual);ck(name+'.point_multiplier',matrix(d['T_at_point'])==at_point);ck(name+'.generator_coefficient_identities',[poly(p,n)for p in d['generator_residuals']]==residuals);ck(name+'.differential_modulo_ideal',[poly(p,n)for p in d['differential_modulo_ideal_residuals']]==differentials);ck(name+'.global_module_verdict',d['global_module_verified']is global_ok);ck(name+'.event_is_not_abstract_ideal',d['event_constraint_preserved']is event_ok);ck(name+'.status',d['status']==('DECLARED_CONSTRAINT_TRANSPORT_VERIFIED'if global_ok else'CONSTRAINT_TRANSPORT_FAILED'))
  if global_ok:ck(name+'.point_residual_square_commutes',post_residual==[sum((x*y for x,y in zip(row,pre_residual)),Q(0))for row in at_point])
  observations.append(path.name)
 return{'profile':'INDEPENDENT_SUPPLIED_POLYNOMIAL_CONSTRAINT_MODULES','status':'PASS_SCOPED_POLYNOMIAL_MODULES'if all(c['pass']for c in checks)else'FAIL','checks':checks,'passed':sum(c['pass']for c in checks),'total':len(checks),'observations':observations,'uses_Java_expected_values_as_oracles':False,'full_170_acceptance':False,'scope':'Supplied affine constraint generators,polynomial map and bounded polynomial multiplier witnesses;actual source/execution binding remains a separate final-gate obligation.'}
def main(argv=None):
 p=argparse.ArgumentParser();p.add_argument('--observations',type=Path,required=True);p.add_argument('--output',type=Path,required=True);a=p.parse_args(argv)
 try:r=verify(a.observations)
 except Exception as e:r={'status':'ERROR','error_type':type(e).__name__,'error':str(e),'full_170_acceptance':False}
 a.output.parent.mkdir(parents=True,exist_ok=True);a.output.write_text(json.dumps(r,indent=2)+'\n');print(r['status'],r.get('passed'),r.get('total'));return 0 if r['status']=='PASS_SCOPED_POLYNOMIAL_MODULES'else 1
if __name__=='__main__':raise SystemExit(main())
