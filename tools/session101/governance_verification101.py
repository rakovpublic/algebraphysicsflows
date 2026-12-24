#!/usr/bin/env python3
"""Current literal governance / runtime-evidence bindings, NOT full semantic acceptance."""
from pathlib import Path
import argparse,base64,hashlib,json,re,xml.etree.ElementTree as ET
from unified_verification101 import ROOT,load,sha,put,scoped_path,verify_bindings,report_count
ORDER=['R'+str(i)for i in range(197,209)]+['C'+str(i)for i in range(61,73)]
def canonical_hash(row):return hashlib.sha256(json.dumps({k:v for k,v in row.items()if k!='record_sha256'},sort_keys=True,ensure_ascii=False,separators=(',',':')).encode()).hexdigest()
def literal_requirements(text):
 rules=re.findall(r'^\| Rule (\d+) — ([^|]+?) \| (.+) \|$',text,re.M);locks=re.findall(r'^\| (C\d+) \| (.+) \|$',text,re.M)
 return {'R'+number:requirement for number,title,requirement in rules},{key:value for key,value in locks if key in ORDER}
def verify(root,epoch='B5'):
 if epoch not in('B5','B6'):raise ValueError('Unknown governance evidence epoch')
 root=Path(root).resolve();E=root/'docs/audit/evidence/session101';checks=[];gaps=[];prefix='V2_'+epoch+'_'
 def ck(id,value,detail=''):checks.append({'id':id,'pass':bool(value),'detail':str(detail)})
 contract=load(E/(prefix+'GOVERNANCE_CONTRACT.json'));prompt=scoped_path(root,contract['prompt']);ck('binding.prompt_sha256',sha(prompt)==contract['prompt_sha256']=='a6c80e43fdea2e1a99e3f00287ffe8db719413030e3b26f061651f8345d45095');rules,locks=literal_requirements(prompt.read_text());rb=load(root/'docs/audit/RULEBOOK_S101.json');lb=load(root/'docs/audit/CORRECTION_LOCKS_S101.json');ck('rules.exact_ids',[x['id']for x in rb['rules']]==ORDER[:12]);ck('locks.exact_ids',[x['id']for x in lb['locks']]==ORDER[12:]);ck('binding.author_master',rb['source_prompt_sha256']==lb['source_prompt_sha256']==contract['author_master_sha256']);ck('binding.literal_tables_complete',list(rules)==ORDER[:12]and list(locks)==ORDER[12:])
 for row in rb['rules']:ck('literal.'+row['id'],rules.get(row['id'])==row['requirement'])
 for row in lb['locks']:ck('literal.'+row['id'],locks.get(row['id'])==row['rejection'])
 runtime=scoped_path(root,contract['runtime_record']);source=scoped_path(root,contract['runtime_source_record']);ck('runtime.record_hash',sha(runtime)==contract['runtime_record_sha256']);ck('runtime.source_record_hash',sha(source)==contract['runtime_source_record_sha256']);execution=load(runtime);inputs=load(source);expected_methods=270 if epoch=='B5'else 282;ck('runtime.actual'+str(expected_methods),execution['status']=='PASS_SCOPED'and execution['actual_unique_methods']==expected_methods and execution['totals']=={'tests':expected_methods,'failures':0,'errors':0,'skipped':0});methods={s['name']+'#'+name for batch in execution['batches']for s in batch['suites']for name in s['methods']};coverage=contract['coverage'];ck('runtime.coverage_all24',[x['id']for x in coverage]==ORDER);tested_files=set();referenced=set()
 for row in coverage:
  for branch in['positive_contract_methods','negative_contract_methods']:
   refs=row.get(branch,[]);ck(row['id']+'.'+branch+'.nonempty',bool(refs))
   for ref in refs:
    cls,method=ref.split('#');path='groupimp/src/test/java/'+cls.replace('.','/')+'.java';ck(row['id']+'.'+branch+'.'+method,ref in methods,'Actual existing Maven method, not a fabricated execution');referenced.add(ref)
    if path not in tested_files:ck('runtime.current_file.'+path,path in inputs['files']and sha(scoped_path(root,path))==inputs['files'][path]);tested_files.add(path)
 ck('runtime.no_native_fixture_adopted',contract['native_positive_physical_inputs_supplied']is False);ck('runtime.no_full_semantic_inflation',contract['all_repository_rule_semantics_proved']is False and contract['full_170_acceptance']is False)
 migration=contract['s100_migration'];old_path=scoped_path(root,migration['source']);ck('migration.original_s100_hash',sha(old_path)==migration['source_sha256']);old=load(old_path);expected=[{'old':'R'+str(x['rule']),'current':'R'+str(x['rule']),'text':x['text'],'namespace':'S100_CARRIED_UNCHANGED'}for x in old['new']];ck('migration.no_rule_reuse',migration['unchanged_new_rules']==expected and max(x['rule']for x in old['new'])==196);ck('migration.legacy_namespace_distinct',contract['legacy_collision_policy']['live_namespace']!=contract['legacy_collision_policy']['legacy_namespace']);gaps.append('Original conflicting assistant-draft texts are not recovered; no legacy definition invented')
 ledger=load(E/'TASK_LEDGER_S101.json');rows=ledger['tasks'];ck('ledger.contiguous170',[x['task_id']for x in rows]==['T'+str(i)for i in range(8231,8401)]);ck('ledger.unique_assertions',len({x['assertion_id']for x in rows})==170)
 for row in rows:ck('ledger.record_digest.'+row['task_id'],row.get('record_sha256')==canonical_hash(row))
 actual={key:sum(x['work_state']==key for x in rows)for key in['VERIFIED','IN_PROGRESS','NOT_STARTED']};ck('ledger.counts',actual==ledger['current_work_state_counts']);ck('ledger.no_completion_inflation',ledger['full_170_acceptance']is False and ledger['release_ready']is False and ledger['T8401_advanced']is False and ledger['native_physical_arrows_newly_closed']==0)
 quotes=load(E/'SOURCE_QUOTES_S101.json');ns={'w':'http://schemas.openxmlformats.org/wordprocessingml/2006/main','m':'http://schemas.openxmlformats.org/officeDocument/2006/math'}
 for q in quotes['quotes']:
  raw=base64.b64decode(q['paragraph_xml_base64']);node=ET.fromstring(raw);text=''.join(x.text or''for x in node.iter()if x.tag in['{'+ns['w']+'}t','{'+ns['m']+'}t']);ck(q['quote_id']+'.xml_bytes',hashlib.sha256(raw).hexdigest()==q['paragraph_xml_sha256']);ck(q['quote_id']+'.quoted_bytes',text==q['exact_extracted_quote']and hashlib.sha256(text.encode()).hexdigest()==q['quote_utf8_sha256'])
 for source in quotes['sources']:ck('quoted_source.'+source['filename'],sha(scoped_path(root,source['filename']))==source['sha256'])
 unified=load(E/(prefix+'UNIFIED_RESULT.json'));ck('independent.all17_executed',unified['status']=='PASS_UNIFIED_BOUNDED_PROFILES'and unified['completed_profiles']==17 and len(unified['runs'])==17 and unified['source_raw_and_checker_inputs_unchanged']);ck('independent.no_full_promotion',unified['full_170_acceptance']is False);manifest=E/(prefix+'UNIFIED_INPUTS.json');ck('independent.current_manifest_hash',sha(manifest)==unified['manifest_sha256']);verify_bindings(root,load(manifest));ck('independent.current_bindings',True)
 for entry in unified['runs']:
  path=E/(prefix+'INDEPENDENT_RESULTS')/(entry['id']+'.json');ck('independent.report.'+entry['id'],sha(path)==entry['report_sha256']and report_count(load(path))==entry['assertion_executions_reported'])
 cross=next(x['report']for x in unified['runs']if x['id']=='cross_stream');ck('graph.separate_modes',set(cross['actual_modes'])=={'STRICT','SPLIT_ALL','FIXTURE'}and[cross['actual_modes'][m]['closed_count']for m in['STRICT','SPLIT_ALL','FIXTURE']]==[0,1,0]);ck('graph.historical_denominator',all(x['denominator']==10 for x in cross['actual_modes'].values()));ck('graph.source_label_is_not_proof',cross['SOURCE_DERIVED_label_alone_admitted_in_current_SST100']is False);ck('graph.no_physical_promotion',cross['physical_native_arrows_closed']==0 and cross['architecture_is_repository_wide_theorem']is False)
 units=load(E/(prefix+'ORCHESTRATOR_TESTS.json'));ck('controls.executed43',units['tests']==43 and units['passed']and units['failures']==units['errors']==0)
 for name,digest in units['source_sha256'].items():ck('controls.source.'+name,sha(scoped_path(root,name))==digest)
 ck('hygiene.no_root_monolith',not(root/'mathematics-coverage.json').exists());ck('hygiene.no_pax',not(root/'pax_global_header').exists())
 gaps+=['Mapped positive/negative contract examples are not a proof of all repository-wide rule/lock semantics','Native positive law, physical reset and bridge inputs are not supplied','All-area production mutation, bundle/public and fixpoint release profiles remain separate unfinished acceptance obligations']
 return {'profile':'CURRENT_LITERAL_GOVERNANCE_RUNTIME_EXAMPLES_QUOTES_LEDGER_AND_GATE_BINDINGS','evidence_epoch':epoch,'status':'PASS_SCOPED_BINDINGS'if all(x['pass']for x in checks)else'FAIL','checks':checks,'passed':sum(x['pass']for x in checks),'total':len(checks),'literal_rules':12,'literal_locks':12,'runtime_contract_methods':len(referenced),'work_state_counts':actual,'unified_assertion_executions_reported':unified.get('assertion_executions_reported'),'unresolved_acceptance':gaps,'full_original_semantic_gate':False,'full_170_acceptance':False,'verifier_executes_java':False,'runtime_evidence_reuse':('Actual B4 method results, current matching test-file bytes, same production source; not new execution of those270 methods'if epoch=='B5'else'Requires actual B6 focused282 execution and matching current source bytes; this binding verifier does not itself rerun Java')}
def main(argv=None):
 p=argparse.ArgumentParser();p.add_argument('--profile',choices=['governance-current'],required=True);p.add_argument('--output',required=True,type=Path);p.add_argument('--epoch',choices=['B5','B6'],default='B6');a=p.parse_args(argv)
 try:result=verify(ROOT,a.epoch)
 except Exception as e:result={'profile':'CURRENT_GOVERNANCE_BINDINGS','status':'ERROR','error_type':type(e).__name__,'error':str(e),'full_170_acceptance':False}
 put(a.output,result);print(result['status'],result.get('passed',0),'/',result.get('total',0),'full_original_semantic_gate=false');return 0 if result['status']=='PASS_SCOPED_BINDINGS'else 1
if __name__=='__main__':raise SystemExit(main())
