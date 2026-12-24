#!/usr/bin/env python3
"""Reconcile B5 partial records, then export a clean-commit checkpoint (not FINAL)."""
from pathlib import Path
import argparse,collections,datetime,gzip,hashlib,json,os,subprocess,tempfile
from unified_verification101 import ROOT as R,load,put,sha,verify_bindings,require
from governance_verification101 import canonical_hash
E=R/'docs/audit/evidence/session101';BASE='661a814e059e59262906f1616b4b47cd6d6b32fa'
def git(*args):return subprocess.check_output(['git','-C',str(R),*args])
def prepare():
 ledger=load(E/'TASK_LEDGER_S101.json');states={r['task_id']:r['work_state']for r in ledger['tasks']};u=load(E/'V2_B5_UNIFIED_RESULT.json');require(u['status']=='PASS_UNIFIED_BOUNDED_PROFILES','Unified incomplete')
 scope={
 'T8237':('V2_B5_GOVERNANCE_RESULT.json','24 exact live definitions, S100 migration, source quotes,170 row digests and executed examples bound. Full rule/lock semantics and original conflicting draft texts not recovered.'),
 'T8293':('V2_B5_QUEUE_MUTATIONS.json','Actual115 production sites:103 killed,10 survived,2 uncovered. No equivalent waivers; full requested semantic-mutant coverage not complete.'),
 'T8294':('V2_B5_TASK_ACCEPTANCE_REVIEW.json','1516 queue checks;380 history checks plus2801 constituents;10 queue falsification controls. Full independent rejected-mutant inventory remains unfinished, so task not advanced.'),
 'T8295':('V2_B5_UNIFIED_RESULT.json','Queue/history independently reexecuted; declared comparator status is not a native physical queue/transfer/cascade.'),
 'T8373':('V2_B5_INDEPENDENT_RESULTS/cross_stream.json','Actual STRICT/SPLIT_ALL/FIXTURE closed counts0/1/0 with historical10-arrow denominators; physical native arrows0. Not full positive bridge construction.'),
 'T8376':('V2_B5_UNIFIED_INPUTS.json','17 checker roles,67 raw/dependency inputs and19 checker/tool hashes bound before/after execution. Not a repository-wide provenance theorem.'),
 'T8380':('V2_B5_GOVERNANCE_RESULT.json','492 binding checks on literal rules/locks, actual method examples, quotes, ledger and current modes. Full semantic/source entailment still incomplete.'),
 'T8388':('V2_B5_UNIFIED_RESULT.json','Designated --profile unified now actually executes17 independent exact profiles,93960 assertion executions. Remaining positive/native/full-family/release obligations are not hidden by this bounded profile.'),
 'T8389':('V2_B5_GOVERNANCE_RESULT.json','Designated --profile governance-current passes492 bindings;18 falsification controls pass. Original full semantic gate explicitly false.'),
 'T8390':('V2_B5_QUEUE_MUTATIONS.json','B4 remains its historical255-killed bounded set. B5 adds an actual queue profile115 sites/103 killed/10 survived/2 uncovered. All-area mutation acceptance remains false.')}
 for row in ledger['tasks']:
  if row['task_id']in scope:
   path,text=scope[row['task_id']];row['b5_functional_supplement']={'evidence_path':path,'scope':text,'full_original_acceptance':False}
  row['record_sha256']=canonical_hash(row)
 require(states=={r['task_id']:r['work_state']for r in ledger['tasks']},'Reconciliation must not advance tasks');ledger['accepted_bounded_mutation_records']=['V2_B4_CURRENT_MUTATIONS.json','V2_B5_QUEUE_MUTATIONS.json'];ledger['current_governance_manifest']='V2_B5_GOVERNANCE_RESULT.json';put(E/'TASK_LEDGER_S101.json',ledger)
 attempts=[];relative='docs/audit/evidence/session101/V2_B5_UNIFIED_RESULT.json'
 for ref in['02aa737a','5e8af453','7a4f47ab']:
  raw=git('show',ref+':'+relative);d=json.loads(raw);failed=d.get('failed_run',{});attempts.append({'commit':git('rev-parse',ref).decode().strip(),'report_sha256':hashlib.sha256(raw).hexdigest(),'status':d['status'],'completed_profiles':len(d['runs']),'failed_role':failed.get('id'),'error_type':d.get('error_type'),'error':d.get('error'),'failed_checker_report_status':failed.get('report',{}).get('status'),'failed_checker_report_profile':failed.get('report',{}).get('profile'),'failed_checker_report_sha256':failed.get('report_sha256'),'log_tail':failed.get('log_tail'),'not_counted_as_a_pass':True})
 history={'prior_unified_attempts':attempts,'queue_intermediate_repair':'V2_B5_QUEUE_CHECKER_REPAIR.json','current_complete_run':'V2_B5_UNIFIED_RESULT.json','post_review_resource_interruption':{'combined_command_timeout_seconds':180,'review_applied':True,'current_governance_492_passed_before_timeout':True,'18_control_rerun_completed_separately':True,'not_a_mathematical_failure':True},'git_private_lock_recovery':'V2_B5_GIT_LOCK_RECOVERY.json','full_170_acceptance':False};put(E/'V2_B5_EXECUTION_HISTORY.json',history);print('Prepared evidence supplements;work states unchanged',ledger['current_work_state_counts'])
def validate_patch(patch,head):
 with tempfile.TemporaryDirectory(prefix='s101-b5-patch-')as temporary:
  folder=Path(temporary);path=folder/'changes.patch';path.write_bytes(patch);env=dict(os.environ,GIT_INDEX_FILE=str(folder/'isolated-index'));command=['git','-C',str(R)]
  for args in [['read-tree',BASE],['apply','--cached','--check','--binary',str(path)],['apply','--cached','--binary','--whitespace=nowarn',str(path)]]:
   done=subprocess.run(command+args,env=env,capture_output=True,text=True);require(done.returncode==0,'Isolated-index patch validation: '+done.stderr[-2000:])
  tree=subprocess.check_output(command+['write-tree'],env=env,text=True).strip();require(tree==git('rev-parse',head+'^{tree}').decode().strip(),'Patch does not reconstruct exact HEAD tree');return tree

def export(out):
 require(not git('status','--porcelain').strip(),'Commit current project before export');u=load(E/'V2_B5_UNIFIED_RESULT.json');g=load(E/'V2_B5_GOVERNANCE_RESULT.json');ledger=load(E/'TASK_LEDGER_S101.json');require(u['status']=='PASS_UNIFIED_BOUNDED_PROFILES'and g['status']=='PASS_SCOPED_BINDINGS','Unaccepted execution');verify_bindings(R,load(E/'V2_B5_UNIFIED_INPUTS.json'));require(g['work_state_counts']==ledger['current_work_state_counts']=={'VERIFIED':86,'IN_PROGRESS':84,'NOT_STARTED':0},'Count mismatch');require(all(r['record_sha256']==canonical_hash(r)for r in ledger['tasks']),'Invalid task digests');controls={name:load(E/file)for name,file in[('orchestrator','V2_B5_ORCHESTRATOR_TESTS.json'),('queue','V2_B5_QUEUE_TESTS.json'),('governance','V2_B5_GOVERNANCE_TESTS.json')]}
 for name,result in controls.items():
  require(result['passed']and result['failures']==result['errors']==result['skipped']==0,'Control failure');require(all(sha(R/path)==h for path,h in result['source_sha256'].items()),'Stale control-source binding')
 require(sum(x['tests']for x in controls.values())==71,'Wrong control count');head=git('rev-parse','HEAD').decode().strip();out.mkdir(parents=True,exist_ok=True);patch=git('-c','color.ui=false','diff','--no-ext-diff','--binary','--full-index',BASE,head);reconstructed_tree=validate_patch(patch,head);patchpath=out/'SESSION101_V2_B5_CHANGES.patch.gz';patchpath.write_bytes(gzip.compress(patch,compresslevel=9,mtime=0));require(gzip.decompress(patchpath.read_bytes())==patch,'Patch roundtrip failed');mutation=load(E/'V2_B5_QUEUE_MUTATIONS.json');capture=load(E/'V2_B5_EXPORT_EXECUTION.json');review=load(E/'V2_B5_TASK_ACCEPTANCE_REVIEW.json');bundle={'checkpoint':'B5_PARTIAL_NOT_FINAL','source_commit':head,'unified':u,'unified_inputs':load(E/'V2_B5_UNIFIED_INPUTS.json'),'governance':g,'controls':controls,'task_acceptance_review':review,'execution_history':load(E/'V2_B5_EXECUTION_HISTORY.json'),'private_git_lock_recovery':load(E/'V2_B5_GIT_LOCK_RECOVERY.json'),'full_170_acceptance':False,'native_physical_arrows_newly_closed':0};put(out/'B5_EVIDENCE_V2.json',bundle);put(out/'TASK_LEDGER_S101_B5_V2.json',ledger);put(out/'B5_EXPORT_EXECUTION_V2.json',capture);put(out/'B5_QUEUE_MUTATIONS_V2.json',mutation)
 blocks=[]
 for block in sorted({r['block']for r in ledger['tasks']}):
  rows=[r for r in ledger['tasks']if r['block']==block];blocks.append('| '+block+' | '+str(sum(r['work_state']=='VERIFIED'for r in rows))+' | '+str(sum(r['work_state']=='IN_PROGRESS'for r in rows))+' |')
 remaining=[]
 for r in ledger['tasks']:
  if r['work_state']!='VERIFIED':remaining.append('- **'+r['task_id']+' — '+r['title']+'**: '+r.get('b5_functional_supplement',{}).get('scope','Recorded falsifier/outstanding condition: '+r['falsifier_or_outstanding_acceptance']))
 report=f'''# Session101 v2 — B5 implementation checkpoint (PARTIAL)

**86 VERIFIED /84 IN_PROGRESS /0 NOT_STARTED. Full170 acceptance is false.** Three literal conditional-model tasks, T8355/T8357/T8365, were accepted after task-specific review; T8294 was reviewed and explicitly deferred. This is not completion of all87 previously remaining tasks, not a FINAL release and not a native Standard Model/fermion derivation. T8401 is not advanced; new native physical arrows:0.

## Actual implementation and execution

- The designated `check_independent101.py --profile unified` now orchestrates17 independently implemented existing exact checkers. It binds67 raw/dependency inputs and19 checker/tool hashes, checks current Java/test inputs before/after, and fails closed on missing/stale/substituted/false reports. All17 actually reexecuted and passed **93,960 reported assertion executions**. Repeated prerequisites are executions, not distinct theorems; nested counters are not blindly added.
- Current queue serialization was repaired in the independent checker: exact7-line differential schema, correct rank/kernel lines, explicit parent run/operation/hash and recomputed verification flag. Actual results:1,516 queue checks and380 history checks plus2,801 constituent checks. No production mathematics changed.
- Numeric report handling rejects missing counters except the explicitly recognized legacy Q-descent success profile. Unknown status-only formats still reject. The polynomial checker now emits an explicit failure counter. Failed/incomplete attempts are retained in Git and summarized in the evidence bundle; none became a green result by waiver.
- `verify_session101.py --profile governance-current` now binds the exact12 rules/12 locks, carried S100 texts, actual B4 method examples/current test bytes, quote XML/source hashes, all170 task-row digests, current unified reports and modes. It passes **492/492 binding checks**. This is **not** the original full repository-wide semantic gate.
- Python controls:43 orchestration,10 queue and18 governance tests, **71/71 PASS**. These are verifier/input falsification controls, not production mutants.
- Fresh Maven work in B5: **7 export methods/6 classes PASS** and an actual **53-method** unmutated queue baseline PASS, with0 failures/errors/skips. The prospective estimate54 was not an executed method and is not counted. Existing B4 actual270 focused/116 regression method evidence is retained only with matching source/compiled identities; it was not rerun in full in B5.
- Actual bounded queue PIT: **115 sites =103 KILLED +10 SURVIVED +2 NO_COVERAGE**, no timeout/error outcomes. Kills executed tests; source/class bytes remained unchanged. The12 nonkills remain open; no equivalent waivers. B4's255-killed bounded set is a distinct historical profile, not all-area acceptance.

## Task-specific acceptance, not physical promotion

- **T8355:** the literal task permits a declared Dirac operator. Both circle spin structures, positive exact radius/H1 twisted domain, all-integer zero-mode condition and seven exported window cases pass. Periodic zero sectors(1,1), antiperiodic(0,0); no native spin selection or even chiral index on the odd circle.
- **T8357:** the literal task asks for a separate conditional orbifold branch. All four endpoint-sign pairs carry explicit operator/domain, parity action, added premise, exact eigen-equations, endpoint projectors and boundary-form proof. No orientation-to-native-projection implication is adopted.
- **T8365:** the defined conditional interval operator/domain and analytic hypotheses support index=(eta0+etaPi)/2, independently checked for all four endpoint pairs. This is not an index on a missing native physical module, not a chirality count and not an anomaly/transport theorem.
- **T8294 remains unfinished:** the passing finite queue/history corpus is not yet a complete independent inventory tying every required rejected semantic mutant to its recomputed outcome. That requirement was not weakened to obtain a fourth closure.

The missing positive native physical-module constructor/verifier remains unfinished software in its own tasks. Missing source inputs are not used to call that software complete. In particular, T8360 is not closed: the current J/gamma/D input route reports `NOT_APPLICABLE[...]`, not the explicitly requested `DIRAC_NOT_DERIVED` terminal, and a constructive positive native operator verifier is not implemented.

## Evidence, identity and recovery

Implementation/evidence commit: `{head}`. Patch base: B4 `{BASE}` (`S101-V2-B4-PARTIAL-R2`). Production tree remains `{u['production_tree']}`; test tree remains `{u['test_tree']}`. Java production/test sources and runtime registration counts are unchanged; this wave changes verification/orchestration and evidence, not a parallel production engine. No generic equation/ideal-solver research was performed.

A stale unowned private `session101_v2/index.lock` was preserved byte-for-byte under its timestamped `.stale-...` name, not deleted or used to replace the index. HEAD was unchanged during recovery; no peer was stopped. The exact preserved path/hash is in `B5_EVIDENCE_V2.json`.

- `TASK_LEDGER_S101_B5_V2.json`: all170 original IDs, separate work/science states, exact row digests and B5 supplements.
- `B5_EVIDENCE_V2.json`: all17 complete results/inputs, current492 checks,71 controls, conditional-task review, prior failure summaries and lock recovery.
- `B5_EXPORT_EXECUTION_V2.json` and `B5_QUEUE_MUTATIONS_V2.json`: standalone actual Maven/mutation records.
- `SESSION101_V2_B5_CHANGES.patch.gz`: exact binary-capable Git delta from B4 to the commit above; gzip roundtrip and exact HEAD-tree reconstruction in an isolated temporary Git index verified. Apply to a clean B4 checkout with `gzip -dc SESSION101_V2_B5_CHANGES.patch.gz | git apply --binary`. This is not a source ZIP or history bundle and does not transport intermediate Git commits.
- `B5_CHECKPOINT_V2.json`: output hashes, source identities, partial flags and patch identity. Prior B4 reports/RELEASE/ZIP remain historical B4 artifacts, not silently relabelled B5.

## What still prevents all170 completion

Native update/content/transfer law, physical reset/spatial-leaf/queue inputs, actual positive native fermion/Spin/J/gamma/D/descent/anomaly construction, original AD224/225/228 records and unresolved AD226/227/229 collisions remain fail-closed. Full required P7 family/intertwiner/naturality results, original complete semantic gate, all-area mutations, and FINAL/history-bundle/public/fresh-clone/fixpoint release acceptance remain unfinished. No public push, CI run or full unchunked regression repair is claimed.

| Block | VERIFIED | IN_PROGRESS |
|---|---:|---:|
'''+ '\n'.join(blocks)+'''

## Resume the same project

Do not clone/reset/copy the project or edit/build/stage the concurrently running original `session101` worktree. Use the existing `session101_v2` worktree and private target/cache; one own Maven, test JVM<=1GiB, freeze executing source/scripts. Actual Maven remains `tools/session101/maven101.sh` from `groupimp/`. Scratch/cache may disappear independently of the binaries; verify identities, not old report existence.

Next concrete software work: establish the full independent C rejection inventory; address the12 actual queue mutation nonkills in a prospectively registered test packet; complete semantic/provenance/release profiles without native-premise substitution. A changed Java/test epoch requires new applicable source/raw/class bindings, not reuse of a green status alone. `review_b5_acceptance101.py --apply` is intentionally one-shot and refuses already-applied rows.

Recheck current bindings with `python3 -B tools/session101/verify_session101.py --profile governance-current --output /tmp/s101-b5-governance.json`. The unified command and every actual selector are recorded in the bundle/manifest; run from this project, not its peer.

## All84 unfinished task records

The following list is not a claim that every item is source-blocked; it includes unfinished software and verification/release obligations. Exact literal task bodies, original evidence and science/work distinctions remain in the ledger.

'''+ '\n'.join(remaining)+'\n'
 (out/'SESSION101_B5_REPORT.md').write_text(report)
 names=['SESSION101_B5_REPORT.md','TASK_LEDGER_S101_B5_V2.json','B5_EVIDENCE_V2.json','B5_EXPORT_EXECUTION_V2.json','B5_QUEUE_MUTATIONS_V2.json','SESSION101_V2_B5_CHANGES.patch.gz'];checkpoint={'checkpoint':'SESSION101_V2_B5_PARTIAL_NOT_FINAL','source_commit':head,'base_commit':BASE,'production_tree':u['production_tree'],'test_tree':u['test_tree'],'work_state_counts':ledger['current_work_state_counts'],'unified_profiles':17,'assertion_executions_reported':93960,'distinct_theorems_claimed':False,'governance_binding_checks':g['total'],'full_original_semantic_gate':False,'python_controls':71,'actual_queue_mutation_counts':mutation['counts'],'actual_baseline_methods':53,'actual_fresh_export_methods':7,'full_170_acceptance':False,'release_ready':False,'T8401_advanced':False,'native_physical_arrows_newly_closed':0,'patch_uncompressed_sha256':hashlib.sha256(patch).hexdigest(),'patch_uncompressed_bytes':len(patch),'patch_roundtrip_verified':True,'patch_isolated_index_reconstructed_tree':reconstructed_tree,'patch_reconstructs_exact_head_tree':True,'intermediate_history_transported_by_patch':False,'artifacts':{name:{'bytes':(out/name).stat().st_size,'sha256':sha(out/name)}for name in names},'self_hash_excluded':True};put(out/'B5_CHECKPOINT_V2.json',checkpoint)
 for name,entry in checkpoint['artifacts'].items():require(sha(out/name)==entry['sha256'],'Output hash mismatch')
 require(not git('status','--porcelain').strip(),'Project changed during export');print('EXPORTED7 files;clean source',head,'86 VERIFIED/84 IN_PROGRESS;full170=false')
def main():
 p=argparse.ArgumentParser();p.add_argument('--prepare',action='store_true');p.add_argument('--output-dir',type=Path);a=p.parse_args();require(a.prepare or a.output_dir,'Choose preparation or export')
 if a.prepare:prepare()
 if a.output_dir:export(a.output_dir)
if __name__=='__main__':main()
