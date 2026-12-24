#!/usr/bin/env python3
"""Final-gate checker code:exact supplied component identities and separately typed reset ranks;no solver."""
from pathlib import Path
from fractions import Fraction as Q
import argparse,json
FIELDS=('GEOMETRY','MATTER','WEYL','GAUGE','CONTENT','OTHER')
def poly(raw,n):
 if not isinstance(raw,list)or len(raw)>4096:raise ValueError('Coefficient table cap4096')
 out={}
 for row in raw:
  p=tuple(row['powers'])
  if len(p)!=n or any(type(k)is not int or k<0 or k>8 for k in p)or sum(p)>8:raise ValueError('Polynomial degree/domain cap')
  out[p]=out.get(p,Q(0))+Q(row['coefficient'])
 return{k:v for k,v in out.items()if v}
def evalp(p,x):
 out=Q(0)
 for powers,c in p.items():
  v=c
  for q,k in zip(x,powers):v*=q**k
  out+=v
 return out
def matrix(raw):
 if not isinstance(raw,list)or not 1<=len(raw)<=12 or not isinstance(raw[0],list)or not 1<=len(raw[0])<=12 or any(len(row)!=len(raw[0])for row in raw):raise ValueError('Exact matrix dimensions1..12')
 return[[Q(v)for v in row]for row in raw]
def rank(a):
 if not a:return 0
 a=[row[:]for row in a];r=0
 for j in range(len(a[0])):
  pivot=next((i for i in range(r,len(a))if a[i][j]),None)
  if pivot is None:continue
  a[r],a[pivot]=a[pivot],a[r];v=a[r][j];a[r]=[x/v for x in a[r]]
  for i in range(len(a)):
   if i!=r:
    v=a[i][j];a[i]=[x-v*y for x,y in zip(a[i],a[r])]
  r+=1
  if r==len(a):break
 return r
def mul(a,b):return[[sum((a[i][k]*b[k][j]for k in range(len(b))),Q(0))for j in range(len(b[0]))]for i in range(len(a))]
def verify(folder):
 checks=[];records=[]
 def ck(k,v):checks.append({'id':k,'pass':bool(v)})
 paths=sorted(Path(folder).glob('*.json'))
 if not paths:raise ValueError('No actual final-gate observations')
 for path in paths:
  if path.stat().st_size>16*1024*1024:raise ValueError('Observation cap16MiB')
  d=json.loads(path.read_text());c=d['certificate'];name=path.stem;ck(name+'.no_native_promotion',c['native_full_reset_derived']is False and d['provenance']in('EXTERNAL_COMPARATOR','DECLARED'))
  if c['schema']=='ResetFieldTransfer-v1':
   ck(name+'.operation',d['operation']=='NativeResetDifferential.field-transfer-audit');ck(name+'.field_set',set(c['fields'])==set(FIELDS));ck(name+'.no_native_rank',c['q_event_native']is None);ck(name+'.point_is_not_proof',c['pointwise_equality_used_as_global_proof']is False);ck(name+'.post_availability',c['post_state_available']is(c['post_state']is not None));schema=c['field_schema_available'];ins=c['map_input_components'];outs=c['map_output_components'];ps=[]
   if schema:
    n=len(ins)
    if not 1<=n<=12 or not 1<=len(outs)<=12 or len(c['map_outputs'])!=len(outs):raise ValueError('Addressed finite map dimensions1..12')
    ck(name+'.unique_input_addresses',len({a['address']for a in ins})==len(ins));ck(name+'.unique_output_addresses',len({a['address']for a in outs})==len(outs));ck(name+'.known_fields',all(a['field']in FIELDS for a in ins+outs));ps=[poly(p,n)for p in c['map_outputs']]
    if c['pre_state']is not None:
     point=[Q(x)for x in c['pre_state']];ck(name+'.actual_post',c['post_state']is not None and[Q(x)for x in c['post_state']]==[evalp(p,point)for p in ps])
    else:ck(name+'.no_post_without_state',c['post_state']is None)
   else:ck(name+'.absent_schema',not ins and not outs and not c['map_outputs'])
   named=True;all_id=True
   for field in FIELDS:
    r=c['fields'][field];ii=[i for i,a in enumerate(ins)if a['field']==field];oo=[i for i,a in enumerate(outs)if a['field']==field];matched=0;all_equal=True;ck(name+'.'+field+'.counts',r['input_components']==len(ii)and r['output_components']==len(oo));ck(name+'.'+field+'.rows',len(r['rows'])==len(oo))
    for k,row in zip(oo,r['rows']):
     j=next((i for i in ii if ins[i]['address']==outs[k]['address']),None);ck(name+'.'+field+'.address'+str(k),row['input_index']==j and row['output_index']==k and row['output_address']==outs[k]['address'])
     if j is None:all_equal=False;ck(name+'.'+field+'.unmatched'+str(k),row['global_coordinate_identity']is None and row['polynomial_residual']is None);continue
     matched+=1;delta=dict(ps[k]);p=[0]*len(ins);p[j]=1;p=tuple(p);delta[p]=delta.get(p,Q(0))-1;delta={a:b for a,b in delta.items()if b};same=not delta;all_equal&=same;ck(name+'.'+field+'.coefficients'+str(k),poly(row['polynomial_residual'],len(ins))==delta);ck(name+'.'+field+'.identity'+str(k),row['global_coordinate_identity']is same);point_equal=None if c['pre_state']is None or c['post_state']is None else Q(c['pre_state'][j])==Q(c['post_state'][k]);ck(name+'.'+field+'.point'+str(k),row['point_value_equal']is point_equal)
    covered=len(ii)>0 and len(ii)==len(oo)==matched;ck(name+'.'+field+'.coverage',r['matched_components']==matched);ck(name+'.'+field+'.verdict',r['global_coordinate_identity']is(all_equal if covered else None))
    if field!='OTHER':named&=covered
    if ii or oo:all_id&=covered and all_equal
   ck(name+'.all_five_named',c['all_five_named_fields_supplied']is(bool(schema)and named));ck(name+'.all_declared',c['all_declared_field_identities_verified']is(bool(schema)and all_id))
  elif c['schema']=='ResetRankRecord-v1':
   ck(name+'.operation',d['operation']=='NativeResetDifferential.rank-record');q=c['quantities'];ck(name+'.separate_quantity_names',set(q)=={'q_metric','q_fullJac','q_event_native','q_fibre','q_fibre_full','q_event_comparator'});ck(name+'.source_rank_not_substituted',q['q_metric']is None and q['q_event_native']is None and c['q_source_reused_as_computed_rank']is False);kind=c['map_kind']
   if not c['differential_defined']:
    ck(name+'.no_jacobian',c['jacobian']is None and c['spatial_inclusion']is None and q['q_fullJac']is None and q['q_event_comparator']is None)
    if kind=='NATIVE_MAP_ABSENT':ck(name+'.all_absent',all(v is None for v in q.values()))
    else:ck(name+'.absolute_interface',kind=='ABSOLUTE_VALUE'and Q(c['scalar_point'])==0 and q['q_fibre']==q['q_fibre_full']==0)
   else:
    j=matrix(c['jacobian']);inc=matrix(c['spatial_inclusion']);ck(name+'.injective_inclusion',len(inc)==len(j[0])and rank(inc)==len(inc[0]));restricted=mul(j,inc);fr=rank(j);sr=rank(restricted);fn=len(j[0])-fr;sn=len(inc[0])-sr;ck(name+'.full_rank',c['full_rank']==fr and q['q_fullJac']==fn);ck(name+'.spatial_rank',c['spatial_rank']==sr and q['q_event_comparator']==sn)
    if kind=='DECLARED_POLYNOMIAL_MAP':
     point=[Q(x)for x in c['ambient_point']];ps=[poly(p,len(point))for p in c['polynomial_outputs']];actual=[]
     for p in ps:
      row=[]
      for k in range(len(point)):
       derivative={}
       for powers,a in p.items():
        if powers[k]:new=list(powers);new[k]-=1;derivative[tuple(new)]=a*powers[k]
       row.append(evalp(derivative,point))
      actual.append(row)
     ck(name+'.polynomial_derivative',actual==j);affine=all(sum(p)<=1 for polynomial in ps for p in polynomial);cf=affine or fr==min(len(j),len(j[0]));cs=affine or sr==min(len(j),len(inc[0]));ff=fn if cf else None;sf=sn if cs else None
    elif kind in('SQUARE','ABSOLUTE_VALUE'):
     point=Q(c['scalar_point']);derivative=2*point if kind=='SQUARE'else(1 if point>0 else-1);ck(name+'.scalar_derivative',j==[[derivative]]and inc==[[Q(1)]]);cf=cs=bool(derivative);ff=sf=0
    else:cf=cs=True;ff=fn;sf=sn
    ck(name+'.constant_rank_hypotheses',c['constant_full_rank_near_point']is cf and c['constant_spatial_rank_near_point']is cs);ck(name+'.fibre_not_nullity_by_default',q['q_fibre']==sf and q['q_fibre_full']==ff)
    for key,a,dim in(('full_kernel',j,fn),('spatial_kernel_in_inclusion_coordinates',restricted,sn)):
     basis=[[Q(x)for x in v]for v in c[key]];ck(name+'.'+key,len(basis)==dim and rank(basis)==dim and all(len(v)==len(a[0])and all(sum((x*y for x,y in zip(row,v)),Q(0))==0 for row in a)for v in basis))
   ck(name+'.regularity_explicit',isinstance(c['regularity'],str)and isinstance(c['stratum'],str)and bool(c['stratum']))
  else:raise ValueError('Unknown component/rank schema')
  records.append(path.name)
 return {'profile':'INDEPENDENT_RESET_COMPONENT_IDENTITIES_AND_SEPARATE_RANKS','status':'PASS_SCOPED_RESET_RECORDS'if all(x['pass']for x in checks)else'FAIL','checks':checks,'passed':sum(x['pass']for x in checks),'total':len(checks),'observations':records,'full_170_acceptance':False,'uses_Java_expected_values_as_oracles':False,'scope':'Exact supplied map/field identities and differential ranks only;execution/source bindings remain separately required.'}
def main(argv=None):
 p=argparse.ArgumentParser();p.add_argument('--observations',required=True,type=Path);p.add_argument('--output',required=True,type=Path);a=p.parse_args(argv)
 try:r=verify(a.observations)
 except Exception as e:r={'status':'ERROR','error_type':type(e).__name__,'error':str(e),'full_170_acceptance':False}
 a.output.parent.mkdir(exist_ok=True,parents=True);a.output.write_text(json.dumps(r,indent=2)+'\n');print(r['status'],r.get('passed'),r.get('total'));return 0 if r['status']=='PASS_SCOPED_RESET_RECORDS'else 1
if __name__=='__main__':raise SystemExit(main())
