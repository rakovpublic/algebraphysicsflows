#!/usr/bin/env python3
"""Create immutable selected-input freeze. No compile/classloading/test/checker."""
import pathlib,json,hashlib,datetime,subprocess,argparse
p=argparse.ArgumentParser();p.add_argument('--epoch',choices=['K0','K1'],required=True);a=p.parse_args()
w=pathlib.Path(__file__).resolve().parents[2];ws=next(q for q in w.parents if (q/'uploads').is_dir() and (q/'co-scientist-outputs').is_dir())
def git(*args):return subprocess.check_output(['git','-c','maintenance.auto=false','-c','gc.auto=0',*args],cwd=w).decode().strip()
head=git('rev-parse','HEAD');dest=w/'docs/audit/session117'/('FREEZE_S117_'+a.epoch+'.json')
if dest.exists():raise SystemExit('Immutable freeze already exists')
if git('diff','--name-only','HEAD','--','groupimp','tools/session117','docs/audit/session117'):raise SystemExit('Commit finished owned changes before freeze')
files=git('diff','--name-only','022a12324d1ddc4c0661745eb8cc86b03f6fbc33','HEAD','--','groupimp','tools/session117','docs/audit/session117').splitlines()
files+=[
 'groupimp/pom.xml','tools/session116/independent116_continuation.py',
 'groupimp/src/main/java/mathematics/jordan/Session116Adjoint.java',
 'groupimp/src/main/java/mathematics/jordan/Session116AdjointSpectral.java',
 'groupimp/src/main/java/mathematics/jordan/Session116Fock.java',
 'groupimp/src/main/java/mathematics/jordan/Session116RealGauge.java',
 'groupimp/src/main/java/mathematics/jordan/Session116EquippedBridge.java',
 'groupimp/src/main/java/mathematics/jordan/Session116FermionForms.java',
 'groupimp/src/main/java/mathematics/jordan/Session116D7.java',
 'groupimp/src/main/java/mathematics/jordan/Session113Lorentz.java',
 'groupimp/src/main/java/mathematics/jordan/Session112SourceFlag.java',
 'groupimp/src/main/java/mathematics/jordan/Session114SourcePairStandardModel.java',
 'groupimp/src/test/java/mathematics/jordan/Session115ContinuationTest.java',
 'groupimp/src/test/java/mathematics/jordan/Session111SourceInteractionTest.java',
 'groupimp/src/test/java/mathematics/jordan/Session116ContinuationTest.java',
 'groupimp/src/test/java/mathematics/jordan/Session111TargetGradesTest.java']
files=[s for s in sorted(set(files)) if not any('/'+e+'/' in '/'+s for e in ['K0','K1']) and not s.endswith(('VERIFICATION_S117.json','SESSION117_HANDOFF.md')) and '/FREEZE_S117_' not in s]
files={s:hashlib.sha256((w/s).read_bytes()).hexdigest() for s in files}
authorities=['uploads/Synthesis_v3_9_EN(3).docx','uploads/CCDR_v7_10_EN(1).docx','co-scientist-outputs/CCDR Standard Model derivation audit/SESSION117_FINAL_PUSH_PROMPT_SOL61.md','co-scientist-outputs/CCDR Standard Model derivation audit/AUTHOR_DECISIONS_S117.json','co-scientist-outputs/CCDR Standard Model derivation audit/AUTHOR_DECISIONS_S116.json']
r={'schema':'S117_IMMUTABLE_AS_USED_FREEZE','epoch':a.epoch,'created_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'as_used_source_commit':head,'workspace':str(ws),'worktree':str(w),'files':files,'as_used_roots':{p:git('rev-parse',head+':'+p) for p in ['groupimp/src/main/java','groupimp/src/test/java','groupimp/src/main/resources','groupimp/src/test/resources','tools/session117']},'authority_files':[{'path':s,'sha256':hashlib.sha256((ws/s).read_bytes()).hexdigest()} for s in authorities],'selected_class':'Session117SourceSelectionTest','selected_methods':['aActualSourceAnsatzSupportAndCompleteCharacterEquations','bOriginalMetricAndFiniteInhomogeneousGaugeJets','cOrderedCompositionInverseAndCocycle','dNormalDiscoveryParentsAndDefensiveExports'],'new_operations':['e7-cartan-family-descent-s117','ordinary-equipped-kinetics-s117'],'scope':'actual new support/character/finite-gauge/original-metric/whole-operator comparisons and exact provenance/assertion semantics; no old cohort, source physical-U theorem or fullSM','source_status':'committed statically reviewed, runtime not yet executed at freeze','post_gate_annotations_are_not_frozen_inputs':True}
dest.write_text(json.dumps(r,indent=2)+'\n');print(str(dest.relative_to(ws)));print('SHA256',hashlib.sha256(dest.read_bytes()).hexdigest())
