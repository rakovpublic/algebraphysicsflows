#!/usr/bin/env python3
"""Finalize the single canonical task ledger and its requested audit projections.
No domain mathematics, physical adoption, release self-hash or fabricated producer IDs.
The frozen ledger alone never claims post-bundle acceptance: the detached release gate does.
"""
import argparse,collections,csv,graphlib,hashlib,json,re
from pathlib import Path
from governance_verification101 import canonical_hash
R=Path(__file__).resolve().parents[2];E=R/'docs/audit/evidence/session101'
def load(p):return json.loads(Path(p).read_text())
def sha(p):return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def save(p,d):Path(p).write_text(json.dumps(d,indent=2)+'\n')
def ids(a,b):return {'T'+str(i) for i in range(a,b+1)}
SCOPES={
 'A':'Actual repository/bundle/source/governance workflow;historical receipts retain their original trees. Published public Python startup failures are classified,not passed. No physical assertion follows.',
 'B':'Reviewed byte-bound source and implemented declared translation/source-axis/exact spectral branches. Gap/tie and frame/tensor cases remain distinct;AD-93 is conditional. Native UpdateLaw/intended physical state evolution is not supplied.',
 'C':'Exact declared same-region policy-compatible local words,actual supplied reset/post-state/transfer/capacity producers and compatible spatial ranks. Uniform-box/zero-mode comparisons are not native queue,fairness,full-state equivalence or permanent finality.',
 'D':'Actual addressed supplied finite polynomial/linear/scalar reset,explicit affine leaf,exact full/restricted kernels,regularity/stratum and supplied coefficient/module identities. Native complete physical reset/leaf and multi-field semantics are absent;no generic nonlinear ideal or stratification solver is claimed.',
 'E':'Actual fixed rank5 finite P7 data:16 complexes,17 components,81 occurrences,64 nonroots,277 single-fibre pairs and13 shared fibres. Exact bounded fields/native ideals,unit/projective candidates and stated equivalence only;not unrestricted affine/singular ideal solving,physical Q,A3 selection or family count.',
 'F':'Actual native Q/A3 route is obstructed and lacks the named physical module/Spin/connection/operator/domain data. Separate positive supplied finite Q(i) matrix triples and declared circle/orbifold operators have exact checks;they do not supply native physical objects or default zero anomalies.',
 'G':'Actual owner-bound current/legacy branch traces,provenance,independence and necessity audits. Five-owner possible-consumer inventory is not a physical bridge. Historical denominator10 is preserved;STRICT/SPLIT_ALL0/10 and fixtures do not close native arrows.',
 'H':'Scoped software/exact-mathematics/source-absence acceptance. Actual Maven,independent,controls,PIT,catalog and source hygiene evidence are distinct. Post-freeze bundle/public/fixpoint/report/hash claims require the real detached release envelope;CI_NOT_RUN and no native physical derivation.'}
SPECIAL={
 8235:'Exact S100-FINAL checker219/219,verifier269/269 and historical111 evidence-mutant checks retain their exact release scope. Actual baseline Maven and the known all1880 NPE are separately recorded. Fresh exact public Python attempts both fail before checks because published evidence100.json is missing;the verifier then reaches None E. No public pass or suppressed NPE is claimed.',
 8243:'No source-native update generator recovered within the byte-bound reviewed text/history scope. Exact negative search scope is preserved;not universal nonexistence and not an unimplemented software label.',
 8244:'Native full pre/post state-space reconstruction is blocked by the missing source update law;declared typed state spaces remain explicit.',
 8251:'Monotone ordering does not determine a unique update generator,well-posedness,local dynamics or reset;exact countermodels and typed rejection checks are separate from native-source discovery.',
 8253:'Rayleigh equality holds iff an admissible axis lies in the minimum eigenspace;non-eigenframe alone does not prove strict inequality.',
 8257:'A spectral cut through a repeated eigenvalue returns its full cluster and typed ambiguity,not an arbitrary rank-k plane.',
 8263:'Exact nonuniform witness U=(300,3,2700)/1001 has least-occupancy axis1 while the shortest region axis is0.',
 8264:'For A=22,the two declared deletions give Vprime6,phi6/11 versus Vprime3,phi3/11;no shortest-axis substitution for occupancy.',
 8275:'Actual named direct Java cascade/system-bridge call sites are inventoried and typed comparator-only;reflective/unprovided external clients are not claimed exhausted.',
 8279:'No total event-content transfer equation recovered in the reviewed byte-bound source scope. Matter,Weyl averaging,energy exchange,RVM and entropy/content loss remain distinct.',
 8288:'Only exact declared zero-mode/field-content comparison is supported. A native full physical state and certified truncation/intertwiner are not supplied;general physical intertwiner construction is not claimed.',
 8289:'Scalar box endpoint tension is computed;native queue,transfer,complete reset and fairness/finality hypotheses are missing. f>=phi is not permanent D-to4 finality.',
 8297:'No certified complete native multi-field reset is supplied in the reviewed source/code route;metric projections and supplied comparator maps are distinct.',
 8299:'The supplied injective affine leaf proves its own tangent inclusion,not the intended native physical spatial identification.',
 8302:'Full and restricted local fibre dimensions follow only from their separately certified constant-rank conditions;otherwise the corresponding dimension remains unknown.',
 8304:'Exact block example with invertible C and Bn nonzero has full nullity1 but spatial kernel0.',
 8306:'Actual SINGLE/PROJECTOR metric resets remain source-conditional comparisons. Their actual legacy traces are exported;neither is native full-state/event rank.',
 8307:'Supported square/absolute-value germs retain exact post-values and fibre distinctions;absolute value at0 has no ordinary derivative. General piecewise/set-valued stratification software is not claimed.',
 8308:'Supported scalar one-sided/tangent-stratum and critical-point rank distinctions are explicit;incompatible ranks are not averaged. General tangent-cone/gluing computation is not claimed.',
 8309:'Native event-wise rank comparison has no certified native reset and intended native spatial leaf. Native rank remains absent,not0,full nullity,q_metric or prescribed q_source.',
 8313:'Supplied finite polynomial generator/module identities and residual commutation are checked coefficientwise with actual parents. No search for an unsupplied generic nonlinear ideal/module witness is claimed.',
 8314:'Supplied addressed component identities are separate from native geometry,matter,Weyl,gauge and entropy semantics;preservation of one does not prove the others.',
 8328:'Actual native Inv2 Grassmann-product loci and bounded unit/projective graph components are classified. Nonunit affine singular incidence and unrestricted expanded saturation are not claimed;actual expansion/grid frontiers stay labelled.',
 8329:'Only actual component15:0 has the certified split(1,1)(4,1) rank set{0,1,4,5} and hence empty invariant2 locus;no label/holonomy shortcut or universal physical no-go.',
 8337:'Complete addressed fixed-native Hom kernel with native self labels or explicit DECLARED generator matching;unit/nonunit and K/Kbar branches separate. Partial determinant grids and coefficient expansions remain actual resource frontiers,not obstructions.',
 8338:'FOLD,POLAR,SIGMA,PAIRING and INTERTWINER maps/forms/antilinear/family data are separately checked or precisely absent under their actual hypotheses;no winner,fallback,native correspondence or physical connection is selected.',
 8340:'Every actual invertible native cycle fixes its Inv2 base while its vector holonomy may be nontrivial. This proves neither existence of a plane nor bundle triviality.',
 8341:'Whole root ideals pull back by the actual inverse exterior transport after explicit common-field embeddings;identical canonical shared-fibre scheme products use ideal sums. No unrelated distinct-fibre identification or generic ideal solver.',
 8342:'All277 actual single-fibre pairs:46 unique,190 nonunique,41 empty;all13 shared fibres separately addressed. Identity-glued union tallies are not substituted.',
 8343:'For this finite model/gluing,any global invariant2 section restricts to the empty actual15:0 locus,so global Q is obstructed. Not universal CCDR nonexistence.',
 8344:'No explicit source-native post-fold/spectral-to-P7 typed bridge is supplied. SpectralFlag is excluded from A3 inputs;type compatibility alone is insufficient.',
 8345:'Native positive A3 equivariance/existence is blocked first by DESCENDED_Q_OBJECT_OBSTRUCTED and absent native target group/action/selector. No unavailable positive computation is reported executed.',
 8346:'Native A3 uniqueness/edge compatibility is blocked by the actual obstructed Q object and missing native action/selector;ties or absence are not resolved by a star index.',
 8348:'Rank5 tautological finite path carrier on28 actual fibres is frame-independent as an object/isomorphism class;65 nonsingular maps and2 singular absences are explicit. It is not a global rank2 Q section,physical spinor module or family number.',
 8349:'Reference frames give20 histories,10 labels,common4 rays and equal10-dimensional spans;Ext data are category-specific. None is a derived physical family multiplicity.',
 8360:'DIRAC_NOT_DERIVED on the actual native route:carrier,spacetime Spin action,connection and compatible analytic operator domain are not supplied. Positive supplied finite matrix verification is implemented separately,not relabelled native.',
 8365:'Conditional interval/orbifold index uses its actual operator,endpoint parities and self-adjoint domain. Native elliptic index has no actual native operator/domain/spin/descent inputs.',
 8366:'Native burst/index comparison lacks actual compatible module/operator domains and a certified truncation/intertwiner. Queue ordering and zero-mode counts do not supply index transport.',
 8367:'Actual native modules are missing,so their full applicable anomalies are not computed or set to zero. Conditional reference charge checks are not actual-module admission.',
 8374:'Historical S89/S90/S100 records remain tied to their original inputs. Current stricter actual KK-hypothesis result is an additive source-bound reclassification,not a rewritten historical numerator.',
 8376:'Actual current STRICT0/10,SPLIT_ALL0/10 and nonadmitting FIXTURE are separate runs;the source-conditional KK relation is NOT_CHECKED. Historical1/10 receipts retain their old scope.',
 8378:'Actual registered owners,aliases,qualified carriers,methods and typed consumed parents are audited;possible consumers are not a complete positive physical DAG. No universal repository program proof is claimed.',
 8379:'Exact declared field/matrix/term/grid caps,source hashes,commands and measured timing/memory retain actual receipts. Xmx<=1024MiB is a per-JVM heap cap,not a <=1GiB RSS claim.',
 8387:'Actual13 established classes127/127 pass;the separately reproduced historical all1880 NPE is classified in the original baseline evidence,not suppressed or included as a pass.',
 8390:'Actual production PIT XML and source identities,not invalid inputs:all original24 test classes retained in8 sequential disjoint-target profiles. KILLED,SURVIVED,NO_COVERAGE and TIMED_OUT remain separate;PIT KILLED is not inferred to mean assertion-only. Release guard source mutants are separately counted.',
 8393:'Bundle tooling and actual available refs are verified by the detached envelope. Required historical named S87 input remains genuinely missing after local/public/workspace search;the nominal Session87 folder contains Session88 artifacts. No S87 alias or reference recovery is invented.',
 8394:'Post-freeze fresh actual bundle clone must regenerate authoritative artifacts to the identical committed tree;the detached certificate records the real command,exit,tree and clean diff.',
 8397:'The delivered report/handoff are post-fixpoint detached documents. Frozen source-core text does not self-embed its future commit,bundle or manifest hash.',
 8398:'Detached RELEASE_S101.json binds real FINAL/tree,bundle,public delta and fixpoint. A separate checksum envelope binds manifest/report/handoff without a cryptographic self-reference cycle.',
 8399:'All final integrity values and publication outcome are observed,not copied or assumed. CI_NOT_RUN remains explicit;post-freeze integrity is checked by the detached final gate.',
 8400:'Exactly170 contiguous scoped terminal records;T8401 advances only after the real detached release gate succeeds. Source/dependency gaps and software frontiers remain listed,not native physical closure.'}
ABSENT={8243,8244,8279,8297,8344,8360}
BLOCKED={8288,8289,8309,8345,8346,8351,8352,8353,8354,8359,8361,8362,8363,8364,8366,8367,8393}
OBSTRUCTED={8329,8343}
IMPLEMENTED={8240,8242,8245,8250,8252,8265,8267,8268,8270,8271,8272,8273,8274,8280,8283,8284,8290,8291,8292,8293,8295,8296,8298,8310,8311,8312,8314,8315,8316,8317,8318,8320,8331,8347,8368,8369,8371,8373,8374,8375,8376,8377,8378,8380}|set(range(8381,8401))|set(range(8231,8243))
PROFILES={
 'A':['foundations','current-flow-structure'],'B':['foundations','frame_occupancy','spectral','algebraic_spectral'],'C':['queue','history','current-flow-structure'],'D':['reset_state','polynomial_identity','reset-component-records','polynomial-constraint-modules','reset-rank-admission'],'E':['p7_matrices','p7_paths','p7_orientation','p7_transporters','p7_q','p7_qdescent','p7_carrier','p7-addressed-intertwiners'],'F':['fermionic','fermionic-input-absence','supplied-finite-spectral'],'G':['cross_stream','current-flow-structure'],'H':['cross_stream','current-flow-structure']}
OP_FIX={8243:'NativeLocalDynamics.update-law-inspect',8244:'NativeLocalDynamics.update-law-inspect',8245:'NativeLocalDynamics.update-law-inspect',8246:'NativeLocalDynamics.transition-apply',8247:'NativeLocalDynamics.well-posedness-check',8248:'NativeLocalDynamics.locality-check',8249:'NativeLocalDynamics.constraint-action',8250:'NativeLocalDynamics.transition-apply',8251:'NativeLocalDynamics.update-law-inspect',8252:'NativeLocalDynamics.source-frame-selection',8253:'NativeLocalDynamics.source-frame-selection',8263:'NativeLocalDynamics.source-frame-selection',8264:'CascadeHistory.capacity-ratio',8273:'CascadeHistory.event-history',8277:'CascadeHistory.event-history',8280:'CascadeHistory.content-transfer',8281:'CascadeHistory.capacity-ratio',8282:'CascadeHistory.queue-boundary',8283:'CascadeHistory.queue-step',8284:'CascadeHistory.burst-history',8286:'CascadeHistory.burst-decomposition',8287:'CascadeHistory.q-eff',8293:'CascadeHistory.queue-step',8296:'NativeResetDifferential.field-transfer-audit',8297:'NativeResetDifferential.validate-map',8301:'NativeResetDifferential.spatial-kernel',8303:'NativeResetDifferential.differentiate',8304:'NativeResetDifferential.differentiate',8305:'NativeResetDifferential.differentiate',8309:'NativeResetDifferential.rank-comparison',8313:'NativeResetDifferential.full-declared-field-identity',8317:'NativeResetDifferential.rank-record',8337:'LocalCarrierAtlas.p7-intertwiner-family',8345:'LocalCarrierAtlas.p7-a3-consume-descent',8346:'LocalCarrierAtlas.p7-a3-consume-descent',8361:'LocalCarrierAtlas.p7-native-fermionic-audit',8362:'LocalCarrierAtlas.p7-native-fermionic-audit',8363:'LocalCarrierAtlas.p7-native-fermionic-audit',8371:'CCDRFinitePath.sst101-current-strict',8372:'CCDRFinitePath.sst101-current-strict',8373:'CCDRFinitePath.sst101-current-strict',8376:'CCDRFinitePath.sst101-current-strict',8377:'CCDRFinitePath.sst101-current-strict',8386:None}
DOCS={'B':'NATIVE_LOCAL_DYNAMICS_S101.md','C':'QUEUE_TRANSFER_CASCADE_S101.md','D':'RESET_RANK_THEOREM_S101.md','E':'P7_EXACT_OBSTRUCTION_A3_S101.md','F':'FERMIONIC_LORENTZ_CHIRALITY_S101.md','G':'ARCHITECTURE_INVENTORY_S101.md','H':'ARCHITECTURE_INVENTORY_S101.md','A':'ARCHITECTURE_INVENTORY_S101.md'}

def main():
 p=argparse.ArgumentParser();p.add_argument('--final-gate',action='store_true');p.add_argument('--pre-contract',type=Path,required=True);a=p.parse_args();assert a.final_gate,'explicit final-H only';pre=load(a.pre_contract);assert pre['status']=='PASS_SCOPED_FINAL_CONTRACTS' and not pre['full_170_acceptance']
 focused=load(E/'V2_FINAL_MAVEN_FOCUSED.json');reg=load(E/'V2_FINAL_MAVEN_REGRESSIONS.json');ind=load(E/'V2_FINAL_INDEPENDENT.json');controls=load(E/'V2_FINAL_CONTROLS.json');mut=load(E/'V2_FINAL_MUTATIONS.json');cat=load(E/'V2_FINAL_MAVEN_CATALOG.json');binding=load(E/'V2_FINAL_EXPORTS.json');raw=R/binding['directory']
 assert all(x['status']=='PASS_SCOPED_CURRENT_SOURCE' for x in (focused,reg,ind,controls,mut));assert ind['completed_profiles']==24 and controls['completed_scripts']==12 and mut['executed']>=80 and cat['status']=='PASS_ACTUAL_GENERATED_CATALOG'
 ledger=load(E/'TASK_LEDGER_S101.json');rows=ledger['tasks'];assert [x['task_id'] for x in rows]==['T'+str(i) for i in range(8231,8401)]
 catalog={x['id']:x for x in csv.DictReader((raw/'catalog.tsv').open(),delimiter='\t')};refs=collections.defaultdict(list)
 def walk(x,path,file,op=None):
  if isinstance(x,dict):
   op=next((x[k] for k in ('operation','operation_id','operationId','producer_operation','producer') if isinstance(x.get(k),str) and x[k] in catalog),op);run=x.get('run_id',x.get('runId'));ih=x.get('input_hash',x.get('inputHash'));oh=x.get('output_hash',x.get('outputHash'))
   if op and run and isinstance(ih,str) and isinstance(oh,str) and re.fullmatch('[0-9a-f]{64}',ih) and re.fullmatch('[0-9a-f]{64}',oh) and len(refs[op])<3:refs[op].append({'operation':op,'run_id':run,'input_hash':ih,'output_hash':oh,'raw_file':file,'json_pointer':path})
   for k,v in x.items():
    if k=='definition_canonical':continue
    if k in ('output_canonical','input_canonical') and isinstance(v,str) and v.startswith('{'):
     try:walk(json.loads(v),path+'/'+k+'[JSON]',file,op)
     except (ValueError,RecursionError):pass
    elif isinstance(v,(dict,list)):walk(v,path+'/'+k,file,op)
  elif isinstance(x,list):
   for i,v in enumerate(x):walk(v,path+'/'+str(i),file,op)
 for name in sorted(binding['files']):
  if not name.endswith(('.json','.jsonl')):continue
  f=raw/name
  if name.endswith('.json'):walk(load(f),'',str(f.relative_to(R)))
  else:
   for i,line in enumerate(f.read_text().splitlines()):
    if line.strip():walk(json.loads(line),'/line/'+str(i+1),str(f.relative_to(R)))
 deps={x['task_id']:set(x['dependency_ids']) for x in rows}
 for n in range(8243,8381):deps['T'+str(n)].add('T8242')
 deps['T8242'].update('T'+str(i) for i in range(8236,8242))
 for n in range(8371,8381):deps['T'+str(n)].update(('T8270','T8295','T8320','T8350','T8370'))
 h={8381:[8380],8382:[8381],8383:[8382],8384:[8383],8385:[8384],8386:[8385],8387:[8386],8388:[8386],8389:[8388,8237],8390:[8386,8385],8391:[8386,8388],8395:[8388],8396:[8381,8389],8393:[8387,8390,8391,8395,8396],8394:[8393],8392:[8393,8394],8398:[8392,8393,8394],8397:[8398,8395,8396],8399:[8397,8398],8400:[8399]}
 for n,values in h.items():deps['T'+str(n)]={'T'+str(v) for v in values}
 assert len(list(graphlib.TopologicalSorter(deps).static_order()))==170
 assert not [(d,t) for t,ds in deps.items() if t in ids(8321,8350)-{'T8344'} for d in ds if d in ids(8243,8320)]
 depfile=E/'DEPENDENCIES_S101.json';save(depfile,{'scope':'Complete declared170-task workflow prerequisites;nonminimal evidence/status dependencies,not native physical implication or a universal repository producer DAG','physical_bridge_assumptions_invented':False,'nodes':list(deps),'edges':[{'from':d,'to':t,'kind':'EVIDENCE_OR_STATUS_PREREQUISITE'} for t,ds in deps.items() for d in sorted(ds)],'topological_order':list(graphlib.TopologicalSorter(deps).static_order())})
 evidence_names=['V2_FINAL_MAVEN_FOCUSED.json','V2_FINAL_MAVEN_REGRESSIONS.json','V2_FINAL_INDEPENDENT.json','V2_FINAL_CONTROLS.json','V2_FINAL_MUTATIONS.json','V2_FINAL_MAVEN_CATALOG.json','V2_FINAL_EXPORTS.json']
 evidence={str((E/n).relative_to(R)):sha(E/n) for n in evidence_names};profile_ids={x['id'] for x in ind['runs']};quotes=[x['quote_id'] for x in load(E/'SOURCE_QUOTES_S101.json')['quotes']]
 for row in rows:
  n=int(row['task_id'][1:]);block=row['block'];status='TERMINAL_ABSENT' if n in ABSENT else 'BLOCKED_DEPENDENCY' if n in BLOCKED else 'SCOPED_OBSTRUCTION' if n in OBSTRUCTED else 'IMPLEMENTED' if n in IMPLEMENTED else 'PROVED';scope=SPECIAL.get(n,SCOPES[block]);op=OP_FIX.get(n,row.get('producer_algebra_op_id'))
  if op is not None and op not in catalog:op=None
  row.update(terminal_status=status,terminal_scope=scope,scope_boundary=SCOPES[block],work_state='VERIFIED',verdict='SCOPED_'+status,scientific_verdict=('NO_NATIVE_PHYSICAL_ADMISSION;'+scope),provenance='DECLARED_WORKFLOW_RECORD' if block in ('A','H') else 'DERIVED',dependency_ids=sorted(deps[row['task_id']]),dependency_scope='Complete declared workflow prerequisites;consumes upstream status/evidence,not an assumption of native positive truth',producer_algebra_op_id=op,run_id=focused['work'],run_id_kind='ACTUAL_OWN_FOCUSED_MAVEN_INVOCATION;not_an_invented_algebra_run',actual_producer_references=refs.get(op,[]) if op else [],certificate_checker_ids=[x for x in PROFILES[block] if x in profile_ids],requirements_closed=status!='BLOCKED_DEPENDENCY',positive_implementation_or_proof=status in ('IMPLEMENTED','PROVED'),native_physical_admission_claimed=False,java_execution='ACTUAL_FOCUSED375_AND_ESTABLISHED127;individual_methods_in_receipts',input_sha256_kind='ORIGINAL_TASK_SPECIFICATION_BINDING',legacy_output_sha256_kind='HISTORICAL_FIELD_RETAINED;record_sha256_is_the_active_row_digest',falsifier_or_outstanding_acceptance='A rehashed unsupported promotion,failed exact coefficient/domain/parent check,wrong source/quote/hash,missing stated hypothesis or mismatching detached release certificate falsifies this scoped record. '+('Supply the actually missing native/source dependency;do not fill it with a declared fixture.' if status in ('TERMINAL_ABSENT','BLOCKED_DEPENDENCY') else 'No claim beyond terminal_scope.'))
  if n in (8243,8244,8279,8297):row['source_quote_ids']=sorted(set(row.get('source_quote_ids',[]))|set(quotes));row['source_quote_scope']='Reviewed byte-bound corpus/search scope;not an assertion that every quote is a direct positive premise.'
  if n in (8361,8362,8363):row['separate_positive_supplied_operation']='ComplexOperator(Qi).certify-real-triple';row['separate_positive_supplied_references']=refs.get('ComplexOperator(Qi).certify-real-triple',[])
  doc=R/'docs/audit'/DOCS[block];row['final_evidence']=dict(evidence,**{str(doc.relative_to(R)):sha(doc),str(depfile.relative_to(R)):sha(depfile)})
  extras=['docs/audit/evidence/session101/SOURCE_QUOTES_S101.json']
  if n==8235:extras+=['docs/audit/evidence/session101/REPRO_CHECK_INDEPENDENT100.json','docs/audit/evidence/session101/REPRO_VERIFY100.json','docs/audit/evidence/session101/MAVEN_REGRESSION_S101.json','docs/audit/evidence/session101/V2_FINAL_PUBLIC_S100_PROFILES.json']
  if n in (8237,8238,8389,8396):extras+=['docs/audit/RULEBOOK_S101.json','docs/audit/CORRECTION_LOCKS_S101.json','docs/audit/AUTHOR_DECISIONS_S101.json','docs/audit/evidence/session101/V2_B6_GOVERNANCE_CONTRACT.json']
  if n in (8231,8232,8392,8393,8398):extras+=['docs/audit/evidence/session101/V2_FINAL_HISTORY_REFS.json']
  for name in extras:row['final_evidence'][name]=sha(R/name)
  row['evidence_state']={'status':'CURRENT_SCOPED_FINAL_H_RECEIPTS;DETACHED_RELEASE_REQUIRED_FOR_POST_FREEZE_CLAIMS','source_exports':binding['directory'],'actual_producer_reference_scope':'Only identities actually found in frozen producer observations;an empty list is not a fabricated algebra run ID.'}
 matrix=E/'PROVENANCE_MATRIX_S101.json';save(matrix,{'derived_from':'TASK_LEDGER_S101.json','scope':'Projection of canonical scoped task claims,not a second ledger or physical admission','rows':[{k:x.get(k) for k in ('task_id','assertion_id','terminal_status','provenance','producer_algebra_op_id','run_id','run_id_kind','actual_producer_references','native_physical_admission_claimed')} for x in rows]})
 for row in rows:row['final_evidence'][str(matrix.relative_to(R))]=sha(matrix);row['record_sha256']=canonical_hash(row)
 ledger['current_implementation_checkpoint']={'status':'CURRENT_EXECUTABLE_SOURCE_VERIFIED;POST_FREEZE_DETACHED_RELEASE_GATE_REQUIRED','focused':focused['totals'],'regressions':reg['totals'],'independent_profiles':24,'independent_assertions':ind['assertion_executions_reported'],'control_scripts':12,'production_mutants_generated':mut['unique_generated'],'production_mutants_executed':mut['executed'],'historical_gate_denominator':10,'native_physical_admission_claimed':False,'full_170_acceptance':False,'source_tree_snapshot_policy':'Original Maven full trees preserved;only actual-runtime regenerated catalog descriptor may differ,not Java/pom/other inputs'}
 ledger['terminal_accounting']={'rows':170,'counts':dict(collections.Counter(x['terminal_status'] for x in rows)),'requirements_closed':sum(x['requirements_closed'] for x in rows),'positive_implementation_or_proof':sum(x['positive_implementation_or_proof'] for x in rows),'next_task_after_real_detached_release_acceptance':'T8401','not_all_native_or_all_original_positive_requirements_claimed':True};save(E/'TASK_LEDGER_S101.json',ledger);print('CANONICAL_SCOPED_TERMINAL_RECORDS',ledger['terminal_accounting'])
if __name__=='__main__':main()
