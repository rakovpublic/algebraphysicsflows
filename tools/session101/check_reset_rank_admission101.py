#!/usr/bin/env python3
"""Final-gate exact role semantics;raw parent ranks checked independently,not used as unchecked oracles."""
import argparse,hashlib,json,tempfile
from pathlib import Path
from check_reset_component_records101 import verify as verify_parent

def sha(s):return hashlib.sha256(s.encode()).hexdigest()
def java_json(x):
 if x is None:return 'null'
 if x is True:return 'true'
 if x is False:return 'false'
 if type(x)is int:return str(x)
 if isinstance(x,str):return '"'+''.join('\\'+c if c in('"','\\')else('\\u%04x'%ord(c)if ord(c)<32 else c)for c in x)+'"'
 if isinstance(x,list):return '['+','.join(java_json(v)for v in x)+']'
 if isinstance(x,dict):return '{'+','.join(java_json(k)+':'+java_json(v)for k,v in x.items())+'}'
 raise ValueError('unsupported exact JSON type')
def execution(d):
 e=d['certificate']['execution'];payload=dict(d);payload['certificate']=dict(d['certificate']);del payload['certificate']['execution'];p=java_json(payload)
 return(e['operation_id']==d['operation']and e['provenance']==d['provenance']and e['run_id'].startswith(d['operation']+':')and e['run_id'].rsplit(':',1)[-1].isdigit()and int(e['run_id'].rsplit(':',1)[-1])>0 and e['input_hash']==sha(e['input_canonical'])and e['payload_sha256']==sha(p)and e['output_hash']==sha(d['operation']+'\n'+e['input_hash']+'\n'+e['region']+'\n'+d['provenance']+'\n'+p))
QUANTITIES={'METRIC':'q_metric','FULL_JACOBIAN_NULLITY':'q_fullJac','SPATIAL_COMPARATOR_NULLITY':'q_event_comparator','NATIVE_SPATIAL_EVENT':'q_event_native','FULL_FIBRE_DIMENSION':'q_fibre_full','SPATIAL_FIBRE_DIMENSION':'q_fibre','SOURCE_HARD_CORE':None}
EVIDENCE={'EXACT_PARENT','NUMERICAL_ESTIMATE','METRIC_ONLY','SOURCE_PRESCRIPTION'}
def verify(observations):
 d=json.loads(Path(observations).read_text());rows=d['cases'];checks=[];parents={};roles=set();evidence=set();positives=negatives=0
 if d.get('schema')!='ResetRankAdmissionCases-v1'or not rows:raise ValueError('actual typed admission cases required')
 def ck(name,value):checks.append({'id':name,'pass':bool(value)})
 with tempfile.TemporaryDirectory(prefix='s101-rank-parent-')as tmp:
  folder=Path(tmp)
  for i,row in enumerate(rows):
   c=row['certificate'];label=str(i);role=c['quantity'];kind=c['evidence'];roles.add(role);evidence.add(kind)
   if role not in QUANTITIES or kind not in EVIDENCE or type(c['claimed_value'])is not int or not 0<=c['claimed_value']<=12:raise ValueError('rank request domain')
   parent_raw=c['parent_payload'];parent=json.loads(parent_raw)if parent_raw is not None else None;valid=False
   if parent is not None:
    key=sha(parent_raw)
    if key not in parents:
     parent_path=folder/'parent.json';parent_path.write_text(parent_raw)
     try:
      report=verify_parent(folder);p=parent['certificate'];run=p['parent_run_id'];op=p['parent_operation'];e=parent['certificate']['execution']
      registered=op in{'NativeResetDifferential.'+name for name in('validate-map','rank-comparison','differentiate','spatial-kernel','full-nullity','fibre-analysis')}
      binding=(p['parent_input_hash']==sha(p['map_input'])and p['parent_output_hash']==sha(op+'\n'+p['parent_input_hash']+'\n'+e['region']+'\n'+parent['provenance']+'\n'+p['parent_payload'])and run.startswith(op+':'))
      valid=report['status']=='PASS_SCOPED_RESET_RECORDS'and execution(parent)and registered and binding
     except(Exception):valid=False
     parents[key]=valid
    valid=parents[key];ck(label+'.parent_hash',c['parent_result_hash']==key)
   value=None
   if valid and kind=='EXACT_PARENT'and QUANTITIES[role]is not None:value=parent['certificate']['quantities'][QUANTITIES[role]]
   admitted=value is not None and value==c['claimed_value'];positives+=int(admitted);negatives+=int(not admitted)
   reason=('SOURCE_PRESCRIPTION_IS_NOT_COMPUTED_RANK'if role=='SOURCE_HARD_CORE'else'EXACT_ROLE_SPECIFIC_CERTIFICATE_REQUIRED'if kind!='EXACT_PARENT'else'EXACT_PARENT_NOT_SUPPLIED_OR_INVALID'if not valid else('NATIVE_FULL_RESET_NOT_DERIVED'if role=='NATIVE_SPATIAL_EVENT'else'REQUESTED_QUANTITY_NOT_DERIVED')if value is None else'EXACT_ROLE_VALUE_CONFIRMED'if admitted else'ROLE_VALUE_MISMATCH')
   ck(label+'.operation',row['operation']=='NativeResetDifferential.rank-claim');ck(label+'.execution',execution(row));ck(label+'.value',c['exact_role_value']==value);ck(label+'.reason',c['reason']==reason);ck(label+'.admission',c['admitted']is admitted);ck(label+'.status',row['status']==('RANK_ROLE_ADMITTED'if admitted else'RANK_ROLE_REJECTED'));ck(label+'.provenance',row['provenance']==(parent['provenance']if valid else'DECLARED'));ck(label+'.no_native_promotion',c['native_physical_rank_claim']is False)
   expected_input='ResetRankRequest-v1\n'+role+'\n'+kind+'\n'+str(c['claimed_value'])+'\n'+(parent_raw if parent_raw is not None else'PARENT_NOT_SUPPLIED')
   expected_region=parent['certificate']['execution']['region']if valid else'RANK_PARENT_NOT_SUPPLIED'
   ck(label+'.request_binding',row['certificate']['execution']['input_canonical']==expected_input and row['certificate']['execution']['region']==expected_region);ck(label+'.parent_operation',c['parent_operation']==(parent['operation']if parent is not None else None))
   expected_h={'actual exact parent':valid,'exact rather than numeric/metric/source evidence':kind=='EXACT_PARENT','requested role derived':value is not None,'role value matches':admitted};ck(label+'.hypotheses',row['hypotheses']=={k:'PASS'if v else'FAIL'for k,v in expected_h.items()})
 ck('role_coverage',roles==set(QUANTITIES));ck('evidence_coverage',evidence==EVIDENCE);ck('positive_and_negative',positives>0 and negatives>0)
 return {'profile':'INDEPENDENT_ROLE_SPECIFIC_RESET_RANK_ADMISSION','status':'PASS_SCOPED_RANK_ADMISSION'if all(c['pass']for c in checks)else'FAIL','checks':checks,'passed':sum(c['pass']for c in checks),'total':len(checks),'positive_cases':positives,'negative_cases':negatives,'uses_Java_expected_values_as_oracles':False,'full_170_acceptance':False,'scope':'Independent raw matrix/polynomial rank and fibre checks plus typed role/evidence comparison;no native reset or source proof inferred.'}
def main(argv=None):
 p=argparse.ArgumentParser();p.add_argument('--observations',type=Path,required=True);p.add_argument('--output',type=Path,required=True);a=p.parse_args(argv)
 try:result=verify(a.observations)
 except Exception as e:result={'status':'ERROR','error_type':type(e).__name__,'error':str(e),'full_170_acceptance':False}
 a.output.parent.mkdir(parents=True,exist_ok=True);a.output.write_text(json.dumps(result,indent=2)+'\n');print(result['status']);return 0 if result['status']=='PASS_SCOPED_RANK_ADMISSION'else 1
if __name__=='__main__':raise SystemExit(main())
