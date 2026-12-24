#!/usr/bin/env python3
"""Independent Fraction verification of actual declared queue/event producer records."""
from pathlib import Path
from fractions import Fraction as F
import argparse,ast,hashlib,json,math,re

def frac(x):return None if x is None else F(x)
def parse(s):
 if s=='null':return None
 x=ast.literal_eval(re.sub(r'-?\d+(?:/\d+)?',lambda m:repr(m.group()),s))
 def conv(x):return [conv(y) for y in x] if isinstance(x,list) else F(x)
 return conv(x)
def mat(x):return None if x is None else [[F(y) for y in r] for r in x]
def vec(x):return None if x is None else list(map(F,x))
def mv(a,x):return [sum(u*v for u,v in zip(r,x)) for r in a]
def mm(a,b):return [[sum(x*y for x,y in zip(r,c)) for c in zip(*b)] for r in a]
def sub(a,b):return [x-y for x,y in zip(a,b)]
def zero(x):return all(not y for y in x)
def ms(a,b):return [sub(x,y) for x,y in zip(a,b)]
def rank(a):
 if not a:return 0
 a=[r[:] for r in a];r=0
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
def vs(x):return '['+', '.join(map(str,x))+']'
def mats(x):return '['+', '.join(vs(r) for r in x)+']'
def tf(x):return 'true' if x else 'false'
def comparison(x):return 'UNDETERMINED' if x is None else 'BELOW' if x<1 else 'EQUAL' if x==1 else 'ABOVE'
def snapshot(x,l,s,chi):return h(vs(x)+';L='+vs(l)+';S='+str(s)+';chi='+str(chi))
def h(s):return hashlib.sha256(s.encode()).hexdigest()
p=argparse.ArgumentParser();p.add_argument('--observations',required=True);p.add_argument('--output',required=True);p.add_argument('--expected-observations',type=int,default=30);args=p.parse_args();rows=[json.loads(x) for x in Path(args.observations).read_text().splitlines() if x.strip()];checks=[];nodes={}
def check(k,x):checks.append({'id':k,'pass':bool(x)})
def identity(k,x):
 check(k+'.input_hash',h(x['input_canonical'])==x['input_sha256']);check(k+'.output_hash',h(x['operation']+'\n'+x['input_sha256']+'\n'+x['region']+'\n'+x['provenance']+'\n'+x['payload_canonical'])==x['output_sha256']);check(k+'.actual_run',x['run_id'].startswith(x['operation']+':'));key=(x['operation'],x['run_id']);check(k+'.consistent_reference',key not in nodes or nodes[key]==x);nodes[key]=x
check('actual_records',len(rows)==args.expected_observations)
for o in rows:
 k=o['label'];root=o['identity'];identity(k+'.queue',root);region=root['region'];n=len(o['extents']);l=list(map(F,o['extents']));axis=o['axis'];chi=F(o['chi_before']);policy=o['policy'];transition=o['transition'];reset=o['reset'];loss=o['transfer'];product=o['geometry']=='DECLARED_ORTHOGONAL_CONSTANT_PRODUCT';check(k+'.no_native_or_fairness_promotion',not o['native_state'] and o['native_event_rank'] is None and not o['fairness_proven'] and not o['physical_queue_closure'])
 for name,x in [('transition',transition),('reset',reset),('transfer',None if loss is None else loss['identity'])]:
  check(k+'.'+name+'_binding',';'+name+'='+('ABSENT' if x is None else x['output_sha256']) in root['input_canonical'])
  if x is not None:identity(k+'.'+name,x);check(k+'.'+name+'_region',x['region']==region)
 if policy is not None:check(k+'.policy_definition',h(policy['canonical'])==policy['sha256'] and ';policy='+policy['sha256'] in root['input_canonical'] and not policy['native'])
 else:check(k+'.no_default_policy',';policy=ABSENT' in root['input_canonical'])
 flowpre=flowpost=None;flowok=False
 if transition is not None:
  law=o['law_canonical'].splitlines();tr=transition['input_canonical'].splitlines();generator=parse(law[3]);flowpre=parse(tr[2]);elapsed=F(tr[3]);flowpost=[x+elapsed*v for x,v in zip(flowpre,generator)];a,b=parse(tr[4]),parse(tr[5]);tangent=zero(mv(a,generator));pres=zero(sub(mv(a,flowpre),b));posts=zero(sub(mv(a,flowpost),b));expected='TRANSITION_COMPARATOR\n'+vs(flowpost)+'\ntrue\n'+tf(tangent)+'\n'+tf(pres)+'\n'+tf(posts);flowok=tangent and pres and posts
  check(k+'.actual_translation_input',h(o['law_canonical'])==o['law_sha256']==tr[0] and law[0]=='DECLARED_TRANSLATION' and law[1]==tr[1]==region and int(law[2])==len(flowpre)==len(generator) and elapsed>=0)
  check(k+'.translation_recomputed',vec(o['flow_pre'])==flowpre and vec(o['flow_post'])==flowpost and transition['payload_canonical']==expected)
 before=after=fraction=None
 if loss is not None:
  before,after=frac(loss['before']),frac(loss['after']);symbol=loss['symbol'];expected='TRANSFER_LAW_ABSENT' if symbol is None else 'SYMBOLIC_RATIO_EQUATION' if before is None else 'TRANSFER_RATIO_UNDEFINED' if not before else 'DECLARED_LOSS_RATIO';fraction=None if before is None or not before else 1-after/before
  check(k+'.transfer_equation_ratio',loss['status']==expected and frac(loss['fraction'])==fraction and not loss['native'] and (before is None or 0<=after<=before))
  check(k+'.no_symbol_without_equation',(symbol is None)==(';form=ABSENT;' in loss['identity']['input_canonical']))
 ph=None
 if product:
  volume=math.prod(l);area=2*sum(volume/x for x in l);vp=volume/l[axis];ap=2*sum(vp/x for i,x in enumerate(l) if i!=axis);ph=2*vp/area;c=o['capacity']['certificate'];check(k+'.product_boundary_identity',area==l[axis]*ap+2*vp and 0<ph<1);check(k+'.capacity_ratio_recomputed',F(c['phi'])==ph and F(c['capacity_ratio'])==1-ph and F(c['chi_minus'])==chi and c['f_numeric_production'] is False)
  raw=json.dumps(o['capacity'],ensure_ascii=False,separators=(',',':'));check(k+'.capacity_actual_constituent_hash',';capacity='+h(raw) in root['payload_canonical'])
 else:check(k+'.nonproduct_not_flattened',o['capacity'] is None and o['phi'] is None)
 known=before is not None;normalization=known and ((not before and not chi) or (before>0 and chi>0));cp=None if ph is None or not normalization else F(0) if not before else chi*(after/before)/(1-ph)
 check(k+'.actual_post_trigger',frac(o['phi'])==ph and frac(o['chi_after'])==cp and o['pre_comparison']==comparison(chi) and o['post_comparison']==comparison(cp))
 decision=None if policy is None else chi if policy['side']=='LEFT_LIMIT_INPUT' else cp;check(k+'.declared_side_evaluation',frac(o['decision_trigger'])==decision)
 pred=None if policy is None or cp is None or policy['boundary']=='EXTERNAL_EVENT_REQUIRED' else cp>1 if policy['boundary']=='STRICT_ABOVE' else cp>=1;check(k+'.post_predicate_not_future_execution',o['post_predicate']==pred)
 shape=rankok=intertwines=inside=False;spatial=dropdim=None;rp=rpost=None;moduleok=False
 if reset is not None:
  d=o['differential'];identity(k+'.differential',d);j,inc=mat(o['J']),mat(o['inclusion']);rj,rs=rank(j),rank(mm(j,inc));spatial=len(inc[0])-rs;nums=[rj,len(j[0])-rj,rs,spatial,len(j[0])-rj,spatial];payload=d['payload_canonical'].splitlines();check(k+'.linear_differential_schema',len(payload)==7 and payload[:4]==['COMPARATOR_DIFFERENTIAL','true','true','spatialConstantRank=true']);check(k+'.actual_full_spatial_ranks',[int(x) for x in payload[4].split(':')]==nums and o['full_nullity']==nums[1] and o['spatial_nullity']==spatial)
  for name,a,raw,dimension in [('full',j,payload[5],nums[1]),('spatial',mm(j,inc),payload[6],spatial)]:
   basis=parse(raw);check(k+'.'+name+'_kernel',len(basis)==rank(basis)==dimension and all(len(v)==len(a[0]) and zero(mv(a,v)) for v in basis))
  check(k+'.reset_parent_binding',reset['input_canonical'].startswith(d['run_id']+';operation='+d['operation']+';hash='+d['output_sha256']+';pre='));rp=vec(o['reset_pre']);rpost=mv(j,rp);dropdim=len(rp)-len(rpost);check(k+'.actual_reset_value',vec(o['reset_post'])==rpost and (transition is None or flowpost==rp))
  module=reset['input_canonical'].split(';constraints=',1)[1];left,rest=module.split(';post=');right,tt=rest.split(';T=');aa,bb=left.split('=',1);cc,dd=right.split('=',1);a,b,c,d0,t=parse(aa),parse(bb),parse(cc),parse(dd),parse(tt);gr,cr=ms(mm(c,j),mm(t,a)),sub(mv(t,b),d0);pr,qr=sub(mv(a,rp),b),sub(mv(c,rpost),d0);verified=all(zero(x) for x in gr) and zero(cr);moduleok=verified and zero(pr) and zero(qr)
  expected=('DECLARED_CONSTRAINT_TRANSPORT_VERIFIED' if verified else 'CONSTRAINT_TRANSPORT_FAILED')+';post='+vs(rpost)+';preResidual='+vs(pr)+';postResidual='+vs(qr)+';AJ-TA='+mats(gr)+';Tb-d='+vs(cr)+';verified='+tf(verified)
  check(k+'.affine_parent_not_trusted_boolean',o['module_verified']==verified and reset['payload_canonical']==expected)
  shape=len(rp)==n and len(rpost)==n-1;rankok=shape and spatial==dropdim and inc==[[F(int(i==j)) for j in range(n)] for i in range(n)];delete=[[F(int(j==i)) for j in range(n)] for i in range(n) if i!=axis];intertwines=rankok and j==delete;inside=intertwines and flowpre is not None and all(0<=x<=bound for x,bound in zip(flowpre,l)) and all(0<=x<=bound for x,bound in zip(rp,l))
 check(k+'.rank_not_source_count',o['spatial_rank']==spatial and o['geometry_drop']==dropdim)
 prehash=None if transition is None or not known else snapshot(flowpre,l,before,chi);posthash=None if not inside or cp is None else snapshot(rpost,[x for i,x in enumerate(l) if i!=axis],after,cp)
 check(k+'.actual_state_snapshots',o['pre_state_hash']==prehash and o['post_state_hash']==posthash)
 if not product:status='NONPRODUCT_CAPACITY_NOT_DERIVED'
 elif policy is None:status='QUEUE_SEMANTICS_ABSENT'
 elif transition is None:status='LOCAL_TRANSITION_NOT_DERIVED'
 elif loss is None or loss['symbol'] is None:status='TRANSFER_LAW_ABSENT'
 elif not known:status='POST_CONTENT_UNDETERMINED'
 elif not normalization:status='TRIGGER_CONTENT_NORMALIZATION_INCONSISTENT'
 elif reset is None:status='RESET_TRANSPORT_NOT_DERIVED'
 elif not moduleok or not flowok:status='CONSTRAINT_TRANSPORT_NOT_VERIFIED'
 elif not shape:status='RESET_NOT_ELEMENTARY_COMPARATOR'
 elif not rankok:status='RESET_SPATIAL_RANK_GEOMETRY_MISMATCH'
 elif not intertwines:status='RESET_GEOMETRY_INTERTWINING_NOT_VERIFIED'
 elif not inside:status='POINT_OUTSIDE_DECLARED_BOX'
 elif len(o['tie_set'])>1 and policy['ties']=='RETURN_TIE_SET':status='EVENT_TIE_UNDERDETERMINED'
 elif policy['boundary']=='EXTERNAL_EVENT_REQUIRED':status='EXTERNAL_EVENT_CERTIFICATE_REQUIRED'
 elif not (decision>1 if policy['boundary']=='STRICT_ABOVE' else decision>=1):status='EVENT_NOT_ENABLED_NO_FINALITY'
 else:status='DECLARED_COMPARATOR_EVENT'
 enabled=status=='DECLARED_COMPARATOR_EVENT';check(k+'.exact_policy_outcome',o['status']==status and o['enabled']==enabled)
 history=o['history'];check(k+'.no_history_from_disabled_candidate',(history is not None)==enabled)
 if history is not None:
  identity(k+'.event_history',history['identity']);check(k+'.certified_event_rank',history['rank']==spatial==history['from_D']-history['to_D'] and history['from_D']==len(rp)+1 and history['to_D']==len(rpost)+1 and history['rank_kind']=='COMPARATOR');check(k+'.actual_history_parents',history['transition_hash']==transition['output_sha256'] and history['spatial_certificate_hash']==o['differential']['output_sha256'] and root['output_sha256'] in history['event_key'] and history['identity']['input_canonical']==policy['sha256']+history['event_key']+';');check(k+'.hard_core_not_native_aggregate',history['q_source_prescribed']==1 and history['q_source_provenance']=='HARD_CORE' and history['native_q_eff'] is None)
passed=sum(x['pass'] for x in checks);out={'profile':'INDEPENDENT_ACTUAL_DECLARED_QUEUE_EVENT_CERTIFICATES','passed':passed,'total':len(checks),'actual_Java_observations_verified':len(rows),'unique_actual_operation_references':len(nodes),'uses_Java_expected_values':False,'production_mutants_tested':0,'input_cases_are_code_mutants':False,'scope':'Actual single-event boundary/transfer/local-translation/affine-reset/capacity/state-hash and event-history records. No complete physical queue, fairness or native rank; multi-event associativity remains a separate Maven proof/test scope.','checks':checks};Path(args.output).write_text(json.dumps(out,indent=2)+'\n');print(f'queue/event independent: {passed}/{len(checks)}; {len(rows)} records; {len(nodes)} unique actual producer refs')
if passed!=len(checks):
 for x in checks:
  if not x['pass']:print('FAIL',x['id'])
 raise SystemExit(1)
