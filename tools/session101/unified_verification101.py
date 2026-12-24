#!/usr/bin/env python3
"""Orchestrate existing exact identity checkers; not a new mathematical/production engine."""
from pathlib import Path
from concurrent.futures import ThreadPoolExecutor
import argparse,hashlib,json,subprocess,sys,tempfile,time,traceback
ROOT=Path(__file__).resolve().parents[2]
REQUIRED=('foundations','frame_occupancy','spectral','algebraic_spectral','reset_state','polynomial_identity','queue','history','p7_matrices','p7_paths','p7_orientation','p7_transporters','p7_q','p7_qdescent','p7_carrier','fermionic','cross_stream')
SCRIPTS=dict(zip(REQUIRED,('check_independent101.py','check_b3_firewall101.py','check_spectral_wave101.py','check_algebraic_spectral101.py','check_reset_state101.py','check_polynomial_reset101.py','check_queue_event101.py','check_history_domain101.py','check_p7_matrices101.py','check_p7_paths101.py','check_p7_orientation101.py','check_p7_transporters101.py','check_p7_q101.py','check_p7_qdescent101.py','check_p7_carrier101.py','check_fermionic101.py','check_cross_stream101.py')))
class VerificationError(ValueError):pass
class CheckerFailure(VerificationError):
 def __init__(self,message,evidence):super().__init__(message);self.evidence=evidence
def require(condition,message):
 if not condition:raise VerificationError(message)
def sha(path):return hashlib.sha256(Path(path).read_bytes()).hexdigest()
def load(path):return json.loads(Path(path).read_text())
def put(path,obj):
 path=Path(path);path.parent.mkdir(parents=True,exist_ok=True);tmp=path.with_suffix(path.suffix+'.pending');tmp.write_text(json.dumps(obj,indent=2)+'\n');tmp.replace(path)
def scoped_path(root,relative):
 require(isinstance(relative,str)and relative and not Path(relative).is_absolute(),'Expected repository-relative path')
 p=(root/relative).resolve();require(p.is_relative_to(root.resolve()),'Path escaped repository');return p

def numeric_failure_schema(report):
 # This existing checker raises on every failure and emits PASS_SCOPED only after completion.
 legacy=report.get('profile')=='EXACT_NATIVE_VERTEX_OVERLAP_JOINT_GRAPH_DESCENT_AND_A3_NECESSARY_CONDITIONS'and report.get('status')=='PASS_SCOPED'
 require('failures'in report or legacy,'Missing failure count')

def report_count(report):
 require(isinstance(report,dict),'Report must be an object')
 require(report.get('failures',0)==0,'Checker reports failures')
 scoped_statuses={'INDEPENDENT_NATIVE_FERMIONIC_INPUT_ABSENCE_CONTRACTS':'PASS_SCOPED_INPUT_ABSENCE','INDEPENDENT_SUPPLIED_FINITE_SPECTRAL_RELATIONS_AND_BASIS_COVARIANCE':'PASS_SCOPED_FINITE_DATA','INDEPENDENT_RESET_COMPONENT_IDENTITIES_AND_SEPARATE_RANKS':'PASS_SCOPED_RESET_RECORDS','INDEPENDENT_SUPPLIED_POLYNOMIAL_CONSTRAINT_MODULES':'PASS_SCOPED_POLYNOMIAL_MODULES','INDEPENDENT_ROLE_SPECIFIC_RESET_RANK_ADMISSION':'PASS_SCOPED_RANK_ADMISSION'}
 if'status'in report:require(report['status']in('PASS','PASS_SCOPED')or scoped_statuses.get(report.get('profile'))==report['status'],'Nonpassing or mismatched checker status')
 if 'total'in report:
  total=report['total'];passed=report.get('passed');require(type(total)is int and total>0 and type(passed)is int and passed==total,'Incomplete passed/total report')
 elif type(report.get('checks'))is int:numeric_failure_schema(report);total=report['checks']
 elif'new_checks'in report:numeric_failure_schema(report);total=report['new_checks']
 elif'assertions'in report:numeric_failure_schema(report);total=report['assertions']
 else:raise VerificationError('No supported positive assertion-count schema')
 require(type(total)is int and total>0,'Invalid assertion count')
 checks=report.get('checks')
 if isinstance(checks,list):
  require(len(checks)==total,'Assertion list/count mismatch')
  require(all(isinstance(x,dict)and x.get('pass')is True for x in checks),'Failing or malformed assertion')
 require(report.get('uses_Java_expected_values',False)is False and report.get('uses_Java_expected_values_as_oracles',False)is False,'Java expected-answer oracle forbidden')
 require(report.get('full_170_acceptance',False)is False,'Checker may not promote full170 acceptance')
 return total

def verify_bindings(root,manifest):
 require(manifest.get('profile')=='S101_B5_UNIFIED_EXISTING_EXACT_CHECKERS','Wrong manifest profile')
 specs=manifest.get('checkers',[]);require([x.get('id')for x in specs]==list(REQUIRED),'Required checker set/order incomplete or duplicated')
 source=scoped_path(root,manifest['source_record']);require(sha(source)==manifest['source_record_sha256'],'Source record hash mismatch');record=load(source)
 require(record['production_tree']==manifest['production_tree']and record['test_tree']==manifest['test_tree'],'Recorded source tree mismatch')
 files=record['files'];require(files and all(p.startswith('groupimp/')for p in files),'Incomplete source file manifest')
 with ThreadPoolExecutor(max_workers=6)as pool:
  observed=dict(pool.map(lambda kv:(kv[0],sha(scoped_path(root,kv[0]))),files.items()))
 require(observed==files,'Current Java/pom source bytes differ from tested inputs')
 require(isinstance(manifest.get('input_hashes'),dict)and len(manifest['input_hashes'])>=7,'Incomplete raw input bindings')
 require(isinstance(manifest.get('checker_hashes'),dict)and len(manifest['checker_hashes'])>=len(REQUIRED),'Incomplete checker bindings')
 for name,digest in manifest['input_hashes'].items():require(sha(scoped_path(root,name))==digest,'Raw/dependency input hash mismatch: '+name)
 for name,digest in manifest['checker_hashes'].items():require(sha(scoped_path(root,name))==digest,'Checker code hash mismatch: '+name)
 for spec in specs:
  script=spec.get('script');require(script=='tools/session101/'+SCRIPTS[spec['id']],'Checker role/script mismatch');require(script in manifest['checker_hashes']and script.startswith('tools/session101/check_')and script.endswith('.py'),'Unknown checker script')
  require(isinstance(spec.get('arguments'),list)and spec['arguments'].count('{output}')==1,'Checker needs exactly one controlled output')
  for arg in spec['arguments']:
   require(isinstance(arg,str),'String checker arguments required')
   if arg=='{output}'or arg.startswith('--'):continue
   require(not Path(arg).is_absolute()and '..'not in Path(arg).parts,'External checker input path forbidden')
   candidate=root/arg
   if candidate.is_file():require(arg in manifest['input_hashes'],'Unbound checker input: '+arg)
   elif candidate.is_dir():
    leaves=[p for p in candidate.rglob('*')if p.is_file()];require(leaves and all(str(p.relative_to(root))in manifest['input_hashes']for p in leaves),'Partially bound input directory: '+arg)
 return record

def run_checker(root,spec,work,timeout):
 output=work/(spec['id']+'.json');output.unlink(missing_ok=True);log=work/(spec['id']+'.log');command=[sys.executable,'-B',str(scoped_path(root,spec['script']))]+[str(output)if x=='{output}'else x for x in spec['arguments']]
 started=time.monotonic()
 try:
  with log.open('w')as stream:completed=subprocess.run(command,cwd=root,stdout=stream,stderr=subprocess.STDOUT,timeout=timeout)
  require(completed.returncode==0,'Nonzero checker exit: '+spec['id']);require(output.is_file(),'Missing checker report: '+spec['id']);report=load(output);count=report_count(report)
  return {'id':spec['id'],'command':command,'exit_code':completed.returncode,'report_sha256':sha(output),'log_sha256':sha(log),'assertion_executions_reported':count,'elapsed_seconds':round(time.monotonic()-started,3),'report':report}
 except Exception as error:
  evidence={'id':spec['id'],'command':command,'error_type':type(error).__name__,'error':str(error)}
  if log.exists():evidence.update(log_sha256=sha(log),log_tail=log.read_text(errors='replace')[-6000:])
  if output.exists():
   evidence['report_sha256']=sha(output)
   try:evidence['report']=load(output)
   except Exception:evidence['report_parse_error']=True
  raise CheckerFailure(str(error),evidence)from error

def run(root,manifest_path,output,results_dir=None,timeout=900):
 root=Path(root).resolve();manifest_path=Path(manifest_path);result={'profile':'UNIFIED_EXISTING_INDEPENDENT_EXACT_IDENTITY_CHECKERS','status':'RUNNING','full_170_acceptance':False,'java_executed_by_this_driver':False,'generic_equation_or_ideal_solver':False,'runs':[],'required_profiles':list(REQUIRED),'count_semantics':'Sum of top-level reported assertion executions; repeated prerequisites are not distinct theorems. Nested counters reported separately and not blindly added.','remaining_acceptance':['Native scientific inputs and unresolved author decisions','Full physical P7 family/intertwiner/naturality and positive native bridges','All-area production mutation acceptance','Original full semantic and final release/fixpoint acceptance']}
 def save():result['assertion_executions_reported_so_far']=sum(x['assertion_executions_reported']for x in result['runs']);put(output,result)
 try:
  require(type(timeout)is int and timeout>0,'Positive timeout required');manifest=load(manifest_path);result['manifest_sha256']=sha(manifest_path);verify_bindings(root,manifest);result['production_tree']=manifest['production_tree'];result['test_tree']=manifest['test_tree'];save()
  with tempfile.TemporaryDirectory(prefix='s101-b5-independent-')as temporary:
   work=Path(temporary)
   for spec in manifest['checkers']:
    print('START',spec['id'],flush=True);entry=run_checker(root,spec,work,timeout)
    if results_dir:
     dst=Path(results_dir)/(spec['id']+'.json');put(dst,entry['report']);entry['persisted_report']=str(dst)
    result['runs'].append(entry);save();print('PASS',spec['id'],entry['assertion_executions_reported'],flush=True)
  require(sha(manifest_path)==result['manifest_sha256'],'Manifest changed during execution');verify_bindings(root,manifest)
  result.update(status='PASS_UNIFIED_BOUNDED_PROFILES',completed_profiles=len(result['runs']),assertion_executions_reported=sum(x['assertion_executions_reported']for x in result['runs']),source_raw_and_checker_inputs_unchanged=True,distinct_theorems_claimed=False)
 except Exception as error:
  result.update(status='FAIL_OR_INCOMPLETE',error_type=type(error).__name__,error=str(error),traceback=traceback.format_exc())
  if isinstance(error,CheckerFailure):result['failed_run']=error.evidence
 finally:save()
 return result

def main(argv=None):
 p=argparse.ArgumentParser();p.add_argument('--profile',choices=['unified'],required=True);p.add_argument('--manifest',required=True,type=Path);p.add_argument('--output',required=True,type=Path);p.add_argument('--results-dir',type=Path);p.add_argument('--timeout',type=int,default=900);a=p.parse_args(argv);result=run(ROOT,a.manifest,a.output,a.results_dir,a.timeout);print(result['status'],result.get('completed_profiles',len(result['runs'])),result.get('assertion_executions_reported',0),flush=True);return 0 if result['status']=='PASS_UNIFIED_BOUNDED_PROFILES'else 1
if __name__=='__main__':raise SystemExit(main())
