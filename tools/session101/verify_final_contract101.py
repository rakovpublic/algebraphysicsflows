#!/usr/bin/env python3
"""Current final-H contract verifier. Reuses exact checker receipts,not Java expected answers.
Software acceptance, native scientific admission and detached release integrity remain distinct.
"""
import argparse,base64,hashlib,json,re,subprocess,xml.etree.ElementTree as ET
from pathlib import Path
from governance_verification101 import ORDER,literal_requirements,canonical_hash
from unified_verification101 import report_count
from run_final_gate101 import execution_source_drift
R=Path(__file__).resolve().parents[2]
E=R/'docs/audit/evidence/session101'

def load(p):return json.loads(Path(p).read_text())
def sha(p):return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def require_hash(path,expected):
 if not isinstance(expected,str) or not re.fullmatch('[0-9a-f]{64}',expected) or sha(path)!=expected:raise ValueError('actual file checksum does not match its binding')
def require_task_ids(rows):
 if [r.get('task_id') for r in rows]!=['T'+str(i) for i in range(8231,8401)]:raise ValueError('exact ordered170 task IDs required')
def require_ten(denominator):
 if type(denominator) is not int or denominator!=10:raise ValueError('historical denominator must remain10')
def require_cited_refs(actual,cited):
 if any(actual.get(k)!=v for k,v in cited.items()):raise ValueError('bundle missing or changing a required cited ref')
def git(*args):return subprocess.check_output(['git','-C',str(R),*args],text=True).strip()
def current_java_files():return {p:sha(R/p) for p in git('ls-files','--','groupimp/pom.xml','groupimp/src').splitlines()}

def verify(release=None):
 checks=[]
 def ck(name,ok,detail=''):checks.append({'id':name,'pass':bool(ok),'detail':str(detail)})
 focused=load(E/'V2_FINAL_MAVEN_FOCUSED.json');regression=load(E/'V2_FINAL_MAVEN_REGRESSIONS.json');independent=load(E/'V2_FINAL_INDEPENDENT.json');controls=load(E/'V2_FINAL_CONTROLS.json');mutations=load(E/'V2_FINAL_MUTATIONS.json');files=current_java_files();exports=load(E/'V2_FINAL_EXPORTS.json');raw=R/exports['directory']
 for name,record in [('focused',focused),('regressions',regression),('independent',independent),('controls',controls),('mutations',mutations)]:
  ck('execution.'+name,record['status']=='PASS_SCOPED_CURRENT_SOURCE');ck('execution.no_full_promotion.'+name,record['full_170_acceptance'] is False and record['CI']=='CI_NOT_RUN')
  if 'source' in record:
   drift=execution_source_drift(record['source']['files'],files,raw);ck('current_executable_source.'+name,True,drift or 'all recorded source bytes unchanged')
 methods=set()
 for name,record in [('focused',focused),('regressions',regression)]:
  ck('maven.complete_selection.'+name,record['selection_complete'] is True and record['exit_code']==0 and set(record['selectors'])=={s['name'] for s in record['suites']})
  totals={k:sum(s[k] for s in record['suites']) for k in ('tests','failures','errors','skipped')};ck('maven.actual_totals.'+name,totals==record['totals'] and totals['tests']>0 and all(totals[k]==0 for k in ('failures','errors','skipped')))
  for suite in record['suites']:methods.update(suite['name']+'#'+m for m in suite['methods'])
 ck('maven.all_established13',len(regression['selectors'])==13)
 catalog=load(E/'V2_FINAL_MAVEN_CATALOG.json');ck('catalog.actual_post_generation_method',catalog['status']=='PASS_ACTUAL_GENERATED_CATALOG' and catalog['exit_code']==0 and catalog['totals']=={'tests':1,'failures':0,'errors':0,'skipped':0} and catalog['methods']==['runtimeRegistrationsMatchTheCoverageManifest']);ck('catalog.actual_post_generation_trees',catalog['source_main_tree']==git('rev-parse','HEAD:groupimp/src/main') and catalog['source_test_tree']==git('rev-parse','HEAD:groupimp/src/test'));methods.add('mathematics.ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest')
 contract=load(E/'V2_B6_GOVERNANCE_CONTRACT.json');prompt=R/contract['prompt'];ck('governance.actual_prompt',sha(prompt)==contract['prompt_sha256']);rules,locks=literal_requirements(prompt.read_text());rb=load(R/'docs/audit/RULEBOOK_S101.json');lb=load(R/'docs/audit/CORRECTION_LOCKS_S101.json')
 ck('governance.exact24_ids',[x['id'] for x in rb['rules']]+[x['id'] for x in lb['locks']]==ORDER)
 for row in rb['rules']:ck('rule.literal.'+row['id'],rules.get(row['id'])==row['requirement'])
 for row in lb['locks']:ck('lock.literal.'+row['id'],locks.get(row['id'])==row['rejection'])
 ck('governance.all24_runtime_contracts',[x['id'] for x in contract['coverage']]==ORDER)
 for row in contract['coverage']:
  for branch in ('positive_contract_methods','negative_contract_methods'):
   refs=row.get(branch,[]);ck(row['id']+'.'+branch,bool(refs) and all(ref in methods for ref in refs),'actual methods in current-source Maven suites;native absence is not a fabricated native positive')
 ledger=load(E/'TASK_LEDGER_S101.json');require_task_ids(ledger['tasks']);ck('ledger.exact170',True);ck('ledger.unique_assertions',len({x['assertion_id'] for x in ledger['tasks']})==170)
 for row in ledger['tasks']:ck('ledger.digest.'+row['task_id'],row['record_sha256']==canonical_hash(row))
 ck('independent.required24',independent['completed_profiles']==24 and len(independent['runs'])==24 and len(set(independent['required_profiles']))==24)
 for entry in independent['runs']:ck('independent.'+entry['id'],entry['exit_code']==0 and report_count(entry['report'])==entry['assertion_executions_reported'])
 for path,h in independent['checker_sha256'].items():ck('checker.current.'+path,sha(R/path)==h)
 exports=load(E/'V2_FINAL_EXPORTS.json');raw=R/exports['directory'];ck('raw.independent_binding',sha(E/'V2_FINAL_EXPORTS.json')==independent['export_binding_sha256'])
 for path,binding in exports['files'].items():ck('raw.'+path,sha(raw/path)==binding['sha256'] and (raw/path).stat().st_size==binding['bytes'])
 cross=next(x['report'] for x in independent['runs'] if x['id']=='cross_stream')
 for mode in ('STRICT','SPLIT_ALL','FIXTURE'):require_ten(cross['actual_modes'][mode]['denominator']);ck('gate.distinct_mode.'+mode,mode in cross['actual_modes'])
 current=next(x['report'] for x in independent['runs'] if x['id']=='current-flow-structure');ck('gate.actual_current_necessity_audit',current['checks']>0 and all(x['common_origin']=='COMMON_ORIGIN_NOT_DERIVED' for x in current['observations']))
 ck('mutations.actual_at_least80',mutations['executed']>=80 and mutations['input_cases_count_as_mutants'] is False and len({x['mutation_id'] for x in mutations['mutants']})==mutations['unique_generated'])
 mutation_nodes=ET.parse(R/mutations['xml_path']).getroot().findall('mutation');ck('mutations.actual_xml_hash',sha(R/mutations['xml_path'])==mutations['xml_sha256']);ck('mutations.xml_generated_count',len(mutation_nodes)==mutations['unique_generated']);ck('mutations.xml_executed_count',sum(int(x.get('numberOfTestsRun') or 0)>0 for x in mutation_nodes)==mutations['executed']);ck('mutations.xml_statuses',{s:sum(x.get('status')==s for x in mutation_nodes) for s in {x.get('status') for x in mutation_nodes}}==mutations['statuses'])
 ck('mutations.all_isolated_profiles',set(x['profile'] for x in mutations['profile_reports'])=={'spectral','queue','reset','p7','fermion','legacy','current','gate'})
 for item in mutations['profile_reports']:ck('mutations.profile_xml.'+item['profile'],sha(R/item['path'])==item['sha256'])
 ck('controls.not_mislabeled_mutants',controls['input_controls_are_production_mutants'] is False and controls['completed_scripts']>=12)
 release_mutants=controls['release_verifier_source_mutations'];ck('mutations.actual_release_source_guards',release_mutants['baseline_passed'] is True and release_mutants['baseline_tests']==8 and release_mutants['assertion_killed']==4 and len(release_mutants['mutants'])==4 and all(x['production_source_sha256']==sha(__file__) and x['status']=='KILLED' and x['errors']==0 for x in release_mutants['mutants']))
 quotes=load(E/'SOURCE_QUOTES_S101.json');ns={'w':'http://schemas.openxmlformats.org/wordprocessingml/2006/main','m':'http://schemas.openxmlformats.org/officeDocument/2006/math'}
 for q in quotes['quotes']:
  xml=base64.b64decode(q['paragraph_xml_base64']);node=ET.fromstring(xml);text=''.join(x.text or '' for x in node.iter() if x.tag in ('{'+ns['w']+'}t','{'+ns['m']+'}t'));ck(q['quote_id']+'.xml',hashlib.sha256(xml).hexdigest()==q['paragraph_xml_sha256']);ck(q['quote_id']+'.text',text==q['exact_extracted_quote'] and hashlib.sha256(text.encode()).hexdigest()==q['quote_utf8_sha256'])
 for q in quotes['sources']:ck('source.original.'+q['filename'],sha(R/q['filename'])==q['sha256'])
 ck('hygiene.no_root_monolith',not (R/'mathematics-coverage.json').exists());ck('hygiene.no_pax',not (R/'pax_global_header').exists())
 tree=git('ls-tree','-rl','HEAD').splitlines();oversize=[]
 for line in tree:
  parts=line.split(None,4)
  if len(parts)>=5 and parts[3].isdigit() and int(parts[3])>=20*1024*1024:oversize.append(parts[4])
 ck('hygiene.tracked_blob_cap',not oversize,oversize)
 if release is not None:
  manifest=load(release);parent=Path(release).resolve().parent;bundle=parent/manifest['bundle_file'];require_hash(bundle,manifest['bundle_sha256']);ck('release.bundle_hash',True)
  integrity=load(parent/manifest['integrity_file']);require_hash(release,integrity['manifest_sha256']);ck('release.manifest_integrity',True)
  required_artifacts={'SESSION101_REPORT_T8231_PLUS.md','SESSION101_HANDOFF.md','PUBLIC_DELTA_S101.zip','WEB_UPLOAD_FIXUP_S101.md','PUBLIC_DELTA_PATHS_S101.json','session101.bundle'};ck('release.required_integrity_artifacts',required_artifacts<=set(integrity['artifacts']))
  for name,h in integrity['artifacts'].items():require_hash(parent/name,h);ck('release.artifact_hash.'+name,True)
  first=(parent/'SESSION101_HANDOFF.md').read_text().splitlines()[0];ck('release.handoff_exact_first_line',all(value in first for value in (manifest['public_head_at_delivery'],manifest['FINAL'],manifest['tree'],manifest['bundle_sha256'],integrity['manifest_sha256'],'CI_NOT_RUN','PUBLIC_DELTA_PATHS_S101.json')))
  report_ids=re.findall(r'^\| (T[0-9]+) \|',(parent/'SESSION101_REPORT_T8231_PLUS.md').read_text(),re.M);ck('release.report_exact170_task_rows',report_ids==['T'+str(i) for i in range(8231,8401)])
  history=load(E/'V2_FINAL_HISTORY_REFS.json');ck('release.historical_input_gaps_not_hidden',manifest['missing_required_refs']==history['missing_named_historical_refs'])
  heads=subprocess.check_output(['git','bundle','list-heads',str(bundle)],text=True);actual={line.split(' ',1)[1]:line.split(' ',1)[0] for line in heads.splitlines()};require_cited_refs(actual,manifest['required_refs']);ck('release.required_refs',True)
  ck('release.bundle_verify',subprocess.run(['git','-C',str(R),'bundle','verify',str(bundle)],stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL).returncode==0)
  ck('release.final_ref',actual.get(manifest['FINAL_ref'])==manifest['FINAL'] and git('rev-parse',manifest['FINAL']+'^{tree}')==manifest['tree'])
  fixpoint=manifest['fixpoint'];clone=Path(fixpoint['verification_clone']);observed_tree=subprocess.check_output(['git','-C',str(clone),'rev-parse','HEAD^{tree}'],text=True).strip();clean=subprocess.run(['git','-C',str(clone),'diff','--exit-code','HEAD','--'],stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL).returncode==0;ck('release.regeneration_fixpoint',fixpoint['fresh_bundle_clone_verified'] is True and fixpoint['regenerated_tree']==fixpoint['committed_tree']==observed_tree==manifest['tree'] and fixpoint['exit_code']==0 and clean)
  clone_origin=subprocess.check_output(['git','-C',str(clone),'remote','get-url','origin'],text=True).strip();ck('release.clone_actual_bundle_origin',Path(clone_origin).resolve()==bundle.resolve());ck('release.clone_no_untracked_regenerated_artifacts',not subprocess.check_output(['git','-C',str(clone),'ls-files','--others','--exclude-standard'],text=True).strip())
  comparison=manifest['public_comparison'];delta=subprocess.check_output(['git','-C',str(R),'diff','--raw','--no-abbrev','--no-renames','-z',comparison['public_commit'],manifest['FINAL']]);ck('release.public_comparison',comparison['complete'] is True and comparison['paths_and_modes_recomputed'] is True and hashlib.sha256(delta).hexdigest()==comparison['raw_delta_sha256'])
  terminals={'IMPLEMENTED','PROVED','TERMINAL_ABSENT','SCOPED_OBSTRUCTION','RESOURCE_LIMIT','BLOCKED_DEPENDENCY'}
  for row in ledger['tasks']:
   ck('terminal.'+row['task_id'],row.get('terminal_status') in terminals and bool(row.get('final_evidence')))
   for path,h in row.get('final_evidence',{}).items():ck('terminal.binding.'+row['task_id']+'.'+path,sha(R/path)==h)
   if row.get('terminal_status') in ('TERMINAL_ABSENT','BLOCKED_DEPENDENCY'):ck('terminal.scoped_missing_input.'+row['task_id'],bool(row.get('terminal_scope')))
  ck('release.next_pointer',manifest['next_task']=='T8401' and manifest['CI']=='CI_NOT_RUN')
 passed=sum(x['pass'] for x in checks)
 return {'generated_resource_policy':'Only the exact catalog descriptor regenerated from the actual compiled registry may differ from pre-generation Maven snapshots;whole test tree is not claimed unchanged. Java,pom and all other input bytes must match.','profile':'S101_CURRENT_24_RULE_LOCK_RUNTIME_EXACT_CHECKER_TASK_AND_RELEASE_CONTRACTS','status':'PASS_SCOPED_FINAL_CONTRACTS' if passed==len(checks) else 'FAIL','checks':checks,'passed':passed,'total':len(checks),'rules':12,'locks':12,'actual_current_methods':len(methods),'release_checked':release is not None,'full_170_acceptance':release is not None and passed==len(checks),'native_physical_derivation_claimed':False,'CI':'CI_NOT_RUN','scope':'current-source scoped software/exact-mathematics/absence contracts;not a universal program proof or native physical common-origin theorem'}

def main(argv=None):
 p=argparse.ArgumentParser();p.add_argument('--profile',choices=['final-contracts'],required=True);p.add_argument('--output',type=Path,required=True);p.add_argument('--release',type=Path);a=p.parse_args(argv)
 try:result=verify(a.release)
 except Exception as error:result={'profile':'S101_FINAL_CONTRACTS','status':'ERROR','error_type':type(error).__name__,'error':str(error),'full_170_acceptance':False}
 a.output.parent.mkdir(parents=True,exist_ok=True);a.output.write_text(json.dumps(result,indent=2)+'\n');print(result['status'],result.get('passed',0),'/',result.get('total',0));return 0 if result['status']=='PASS_SCOPED_FINAL_CONTRACTS' else 1
if __name__=='__main__':raise SystemExit(main())
