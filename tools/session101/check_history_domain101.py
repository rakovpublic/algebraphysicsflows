#!/usr/bin/env python3
"""Independent exact finite-word composition; observed Java results are claims, never expected values."""
from pathlib import Path
from fractions import Fraction as F
import argparse,hashlib,json,subprocess,sys,tempfile
p=argparse.ArgumentParser();p.add_argument('--observations',required=True);p.add_argument('--output',required=True);args=p.parse_args();rows=[json.loads(x) for x in Path(args.observations).read_text().splitlines() if x.strip()];checks=[];nodes={};events=[]
def h(s):return hashlib.sha256(s.encode()).hexdigest()
def check(k,v):checks.append({'id':k,'pass':bool(v)})
def rank(a):
 a=[[F(x) for x in r] for r in a];k=0
 for j in range(len(a[0])):
  z=next((i for i in range(k,len(a)) if a[i][j]),None)
  if z is None:continue
  a[k],a[z]=a[z],a[k];v=a[k][j];a[k]=[x/v for x in a[k]]
  for i in range(len(a)):
   if i!=k:
    v=a[i][j];a[i]=[x-v*y for x,y in zip(a[i],a[k])]
  k+=1
  if k==len(a):break
 return k
def identity(k,x,canonical,payload,region):
 check(k+'.producer',x['run_id'].startswith(x['operation']+':') and x['provenance']=='EXTERNAL_COMPARATOR' and x['region']==region)
 check(k+'.canonical_input',x['input_canonical']==canonical and x['input_sha256']==h(canonical))
 check(k+'.canonical_output',x['payload_canonical']==payload and x['output_sha256']==h(x['operation']+'\n'+x['input_sha256']+'\n'+region+'\nEXTERNAL_COMPARATOR\n'+payload));key=x['operation'],x['run_id'];check(k+'.consistent_reference',key not in nodes or nodes[key]==x);nodes[key]=x

def key(e):
 s=e['identity'];r=e['reset'];d=e['differential'];tr=e['transition'];n=len(e['J'][0]);m=len(e['J']);q=n-rank(e['J']);capacity=json.dumps(e['capacity'],ensure_ascii=False,separators=(',',':'))
 return s['region']+'#'+str(e['ordinal'])+'#'+str(n+1)+'->'+str(m+1)+'#'+str(e['axis'])+'#'+str(q)+'#COMPARATOR#DECLARED_PRODUCT_KK_EVENT#'+r['operation']+':'+r['output_sha256']+'#'+e['capacity']['operation']+':'+h(capacity)+'#event='+e['event_id']+'#policy='+e['policy']['sha256']+'#pre='+e['pre_state_hash']+'#post='+e['post_state_hash']+'#state='+s['output_sha256']+'#transition='+tr['operation']+':'+tr['output_sha256']+'#spatial='+d['operation']+':'+d['output_sha256']+'#qsource=1:HARD_CORE'

def compatible(policy,es):
 if es and (policy is None or len(es)>policy['max_events']):return False
 ids=set();previous=None
 for e in es:
  if e['status']!='DECLARED_COMPARATOR_EVENT' or not e['enabled'] or e['identity']['region']!=policy['region'] or e['policy']['sha256']!=policy['sha256']:return False
  if e['event_id'] in ids:return False
  ids.add(e['event_id'])
  if previous is not None:
   a=previous
   if a['post_state_hash']!=e['pre_state_hash'] or len(a['J'])!=len(e['J'][0]) or e['ordinal']<a['ordinal']:return False
   am=a['reset']['input_canonical'].split(';constraints=',1)[1];em=e['reset']['input_canonical'].split(';constraints=',1)[1]
   if am.split(';post=',1)[1].split(';T=',1)[0]!=em.split(';post=',1)[0]:return False
   elapsed=F(e['transition']['input_canonical'].splitlines()[3]);same=a['ordinal']==e['ordinal']
   if same and (policy['zero_time']=='ONE_EVENT_PER_ORDINAL' or elapsed!=0) or not same and elapsed<=0:return False
   if same and (len(a['tie_set'])>1 or len(e['tie_set'])>1) and (a['tie_set']!=e['tie_set'] or a['tie_set'].index(a['event_id'])>=e['tie_set'].index(e['event_id'])):return False
  previous=e
 return True

def word(k,w):
 policy=w['policy'];es=w['event_records'];events.extend(es);keys=[key(e) for e in es];canonical=('EMPTY_OR_LEGACY' if policy is None else policy['sha256'])+''.join(x+';' for x in keys)
 check(k+'.policy',policy is None or h(policy['canonical'])==policy['sha256']);check(k+'.valid_word',compatible(policy,es));check(k+'.actual_event_keys',keys==w['event_keys'] and canonical==w['canonical']);check(k+'.events_and_rank',w['events']==len(es) and w['comparator_rank']==sum(len(e['J'][0])-rank(e['J']) for e in es));check(k+'.not_native_fair_or_closed',not w['native'] and w['native_q_eff'] is None and not w['fairness'] and not w['physical_queue_closure']);identity(k,w['identity'],canonical,'events='+str(len(es)),'EMPTY_HISTORY' if policy is None else policy['region']);return policy,es,keys
check('actual_composition_attempts',len(rows)==15)
for r in rows:
 label=r['label'];pa,ea,ka=word(label+'.left',r['left']);pb,eb,kb=word(label+'.right',r['right']);ps=pa if pa is not None else pb;valid=(pa is None or pb is None or pa['sha256']==pb['sha256']) and compatible(ps,ea+eb);check(label+'.actual_registered_attempt',r['attempt_operation']=='CascadeHistory.policy-compose');check(label+'.acceptance_recomputed',(r['output'] is not None)==valid and (r['error'] is None)==valid)
 if r['output'] is not None:
  po,eo,ko=word(label+'.output',r['output']);check(label+'.concatenation_not_sorting',ko==ka+kb and (None if po is None else po['sha256'])==(None if ps is None else ps['sha256']));groups=[]
  for e in ea+eb:
   x=e['identity']['region'],e['ordinal']
   if not groups or groups[-1][0]!=x:groups.append([x,1])
   else:groups[-1][1]+=1
  check(label+'.unique_maximal_same_ordinal_segments',[x[1] for x in groups]==r['output']['burst_lengths'] and sum(x[1] for x in groups)==len(eo))
check('associative_word_result',rows[0]['output']['canonical']==rows[1]['output']['canonical'])
# Re-run the established independent event checker on every fully observed constituent.
with tempfile.TemporaryDirectory(prefix='s101-history-independent-') as tmp:
 obs=Path(tmp)/'events.jsonl';out=Path(tmp)/'checks.json';obs.write_text(''.join(json.dumps(x,separators=(',',':'))+'\n' for x in events));subprocess.run([sys.executable,str(Path(__file__).with_name('check_queue_event101.py')),'--observations',str(obs),'--output',str(out),'--expected-observations',str(len(events))],check=True);event_checks=json.loads(out.read_text())
check('all_actual_event_mathematics_recomputed',event_checks['passed']==event_checks['total']);passed=sum(x['pass'] for x in checks);out={'profile':'INDEPENDENT_ACTUAL_FINITE_LOCAL_WORDS_NOT_PHYSICAL_BURST_CLOSURE','passed':passed,'total':len(checks),'actual_composition_attempts':len(rows),'actual_constituent_records':len(events),'constituent_exact_checks':event_checks['total'],'unique_constituent_operation_references':event_checks['unique_actual_operation_references'],'unique_word_operation_references':len(nodes),'uses_Java_expected_values':False,'native_queue_or_fairness_or_physical_closure':False,'checks':checks};Path(args.output).write_text(json.dumps(out,indent=2)+'\n');print(f'history independent: {passed}/{len(checks)} word checks +{event_checks["total"]} constituent checks over {len(rows)} actual attempts')
for x in checks:
 if not x['pass']:print('FAIL',x['id'])
sys.exit(0 if passed==len(checks) else 1)
