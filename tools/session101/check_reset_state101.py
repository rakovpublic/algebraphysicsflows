#!/usr/bin/env python3
"""Independently check actual parent reset and child state/module records with Fractions."""
import argparse,ast,hashlib,json,re
from fractions import Fraction as F
from pathlib import Path

def mat(x):return None if x is None else [[F(y) for y in row] for row in x]
def vec(x):return None if x is None else [F(y) for y in x]
def mm(a,b):return [[sum(x*y for x,y in zip(row,col)) for col in zip(*b)] for row in a]
def mv(a,x):return [sum(u*v for u,v in zip(row,x)) for row in a]
def sub(a,b):return [x-y for x,y in zip(a,b)]
def ms(a,b):return [sub(x,y) for x,y in zip(a,b)]
def rank(a):
 if not a:return 0
 a=[row[:] for row in a];r=0
 for j in range(len(a[0])):
  p=next((i for i in range(r,len(a)) if a[i][j]),None)
  if p is None:continue
  a[r],a[p]=a[p],a[r];v=a[r][j];a[r]=[x/v for x in a[r]]
  for i in range(len(a)):
   if i!=r:
    v=a[i][j];a[i]=[x-v*y for x,y in zip(a[i],a[r])]
  r+=1
  if r==len(a):break
 return r
def parse_array(s):return mat(ast.literal_eval(re.sub(r'-?\d+(?:/\d+)?',lambda m:repr(m.group()),s)))
def zero(x):return all(not y for y in x)
p=argparse.ArgumentParser();p.add_argument('--observations',required=True);p.add_argument('--output',required=True);args=p.parse_args()
rows=[json.loads(x) for x in Path(args.observations).read_text().splitlines() if x.strip()];checks=[]
def check(key,value):checks.append({'id':key,'pass':bool(value)})
check('actual_records',len(rows)==12)
for o in rows:
 k=o['label'];h=lambda s:hashlib.sha256(s.encode()).hexdigest()
 for prefix in ['', 'parent_']:
  check(k+'.'+prefix+'input_hash',h(o[prefix+'input_canonical'])==o[prefix+'input_sha256'])
  digest=h(o[prefix+'operation']+'\n'+o[prefix+'input_sha256']+'\n'+o[prefix+'region']+'\n'+o[prefix+'provenance']+'\n'+o[prefix+'payload_canonical'])
  check(k+'.'+prefix+'output_hash',digest==o[prefix+'output_sha256'])
  check(k+'.'+prefix+'actual_identity',o[prefix+'run_id'].startswith(o[prefix+'operation']+':'))
 new_schema='\nspatialConstantRank='in o['parent_payload_canonical']
 binding=o['parent_run_id']+';operation='+o['parent_operation']+';hash='+o['parent_output_sha256']+';pre=' if new_schema else o['parent_output_sha256']+';pre='
 check(k+'.parent_child_binding',o['input_canonical'].startswith(binding) and o['region']==o['parent_region'])
 check(k+'.no_native_promotion',o['native_reset'] is False and o['provenance']=='EXTERNAL_COMPARATOR')
 j,inc=mat(o['J']),mat(o['inclusion']);kind=o['kind'];point=None if o['point'] is None else F(o['point'])
 raw=o['parent_input_canonical'].splitlines();check(k+'.parent_kind_region',raw[0]==kind and raw[1]==o['parent_region'] and (None if raw[4]=='null' else F(raw[4]))==point)
 if kind=='DECLARED_LINEAR_MAP':
  check(k+'.actual_parent_map_input',parse_array(raw[2])==j and parse_array(raw[3])==inc)
  r,rs=rank(j),rank(mm(j,inc));nums=[r,len(j[0])-r,rs,len(inc[0])-rs,len(j[0])-r,len(inc[0])-rs];defined=True;constant=True;status='COMPARATOR_DIFFERENTIAL';effective=j;space=mm(j,inc)
 elif kind=='NATIVE_MAP_ABSENT':nums=[None]*6;defined=False;constant=False;status='NATIVE_RESET_NOT_DERIVED';effective=space=None
 elif kind=='ABSOLUTE_VALUE' and not point:nums=[None]*4+[0,0];defined=False;constant=False;status='DIFFERENTIAL_NOT_DEFINED';effective=space=None
 else:
  derivative=2*point if kind=='SQUARE' else F(1 if point>0 else -1);r=int(bool(derivative));nums=[r,1-r,r,1-r,0,0];defined=True;constant=bool(derivative);status='COMPARATOR_DIFFERENTIAL';effective=space=[[derivative]]
 payload=o['parent_payload_canonical'].splitlines();offset=1 if new_schema else 0;actual_nums=[None if x=='null' else int(x) for x in payload[3+offset].split(':')]
 if new_schema:check(k+'.separate_spatial_constant_rank',payload[3]=='spatialConstantRank='+str(constant).lower())
 check(k+'.parent_differential_status',payload[0]==status and (payload[1]=='true')==defined and (payload[2]=='true')==constant and o['differential_defined']==defined)
 check(k+'.full_spatial_fibre_separation',actual_nums==nums and o['full_nullity']==nums[1] and o['spatial_nullity']==nums[3])
 if effective is not None:
  for label,a,raw_basis,dimension in [('full',effective,payload[4+offset],nums[1]),('spatial',space,payload[5+offset],nums[3])]:
   basis=parse_array(raw_basis);check(k+'.'+label+'_kernel_basis',len(basis)==dimension and rank(basis)==dimension and all(len(v)==len(a[0]) and zero(mv(a,v)) for v in basis))
 pre,post=vec(o['pre']),vec(o['post']);a,c,t=mat(o['A']),mat(o['C']),mat(o['T']);b,d=vec(o['b']),vec(o['d'])
 if kind=='NATIVE_MAP_ABSENT' or pre is None:
  check(k+'.absent_post_not_replaced',post is None and o['status']=='RESET_TRANSPORT_NOT_DERIVED' and not o['module_verified'] and o['pre_residual'] is None and o['post_residual'] is None)
  continue
 expected=mv(j,pre) if kind=='DECLARED_LINEAR_MAP' else [point*point if kind=='SQUARE' else abs(point)]
 check(k+'.actual_map_value',post==expected and (kind=='DECLARED_LINEAR_MAP' or pre==[point]))
 if a is None:
  check(k+'.constraints_not_invented',o['status']=='CONSTRAINT_MAP_ABSENT' and not o['module_verified'] and o['generator_residual'] is None and o['constant_residual'] is None and o['pre_residual'] is None and o['post_residual'] is None)
  continue
 pr,qr=sub(mv(a,pre),b),sub(mv(c,post),d)
 check(k+'.actual_pre_post_residuals',vec(o['pre_residual'])==pr and vec(o['post_residual'])==qr)
 if kind!='DECLARED_LINEAR_MAP':
  check(k+'.nonlinear_fixture_not_global_transport',o['status']=='NONLINEAR_CONSTRAINT_TRANSPORT_NOT_DERIVED' and not o['module_verified'] and o['generator_residual'] is None and o['constant_residual'] is None)
  continue
 gr,cr=ms(mm(c,j),mm(t,a)),sub(mv(t,b),d);verified=all(zero(row) for row in gr) and zero(cr)
 check(k+'.generator_constant_identity',mat(o['generator_residual'])==gr and vec(o['constant_residual'])==cr)
 check(k+'.global_witness_not_point_test',o['module_verified']==verified and o['status']==('DECLARED_CONSTRAINT_TRANSPORT_VERIFIED' if verified else 'CONSTRAINT_TRANSPORT_FAILED'))
 if verified:check(k+'.residual_commutation',qr==mv(t,pr))
passed=sum(x['pass'] for x in checks);out={'profile':'INDEPENDENT_ACTUAL_RESET_AND_AFFINE_MODULE_CERTIFICATES','total':len(checks),'passed':passed,'actual_Java_observations_verified':len(rows),'parent_and_child_operation_references':2*len(rows),'uses_Java_expected_values':False,'algorithm':'Fraction Gauss-Jordan ranks/kernels, direct map evaluation and independently recomputed generator/constant/residual identities','native_physical_claims':0,'checks':checks}
Path(args.output).write_text(json.dumps(out,indent=2)+'\n');print(f'reset-state independent: {passed}/{len(checks)}; {len(rows)} actual parent/child records')
if passed!=len(checks):
 for x in checks:
  if not x['pass']:print('FAIL',x['id'])
 raise SystemExit(1)
