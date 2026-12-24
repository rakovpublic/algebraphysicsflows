#!/usr/bin/env python3
"""Bind literal requirements to actual executed test methods; preserve all scientific states."""
from pathlib import Path
import hashlib,json
from unified_verification101 import ROOT as R,put,sha,load
E=R/'docs/audit/evidence/session101'
def ref(cls,method):return 'mathematics.jordan.'+cls+'#'+method
N='NativeTransitionAndResetTest';S='SpatialSpectralFlagTest';L='LocalQueueEventTest';O='OccupancyFirewallClassificationTest';Z='ResetStateTransportTest';P='P7TransporterComparisonTest';A='Session101SafeguardsTest'
def main():
 pairs={
 'R197':([ref(N,'declaredTranslationIsExactAndNotNative')],[ref(N,'missingOrderingAndQueueNeverSupplyALaw'),ref(N,'rehashedAbsentLawCannotClaimWellPosednessOrConstraintInvariance')]),
 'R198':([ref(N,'declaredTranslationIsExactAndNotNative')],[ref(N,'alteredActualTransitionCannotPassItsValidityPredicate')]),
 'R199':([ref(N,'explicitSemigroupCompositionAndIdentity')],[ref(N,'missingOrderingAndQueueNeverSupplyALaw')]),
 'R200':([ref(L,'realProducersRankAndHardCoreContextRemainSeparate')],[ref(L,'sourcePointsRegionsAndInstanceOwnershipAreChecked'),ref(N,'compositionRejectsDifferentLawStateAndRegion')]),
 'R201':([ref(O,'allFiveClassificationLabelsComeFromActualRegisteredOperations')],[ref(O,'contradictoryMissingDataFlagsAndBogusTensorsReject'),ref(O,'equalCountsDoNotPromoteANonEigenframe')]),
 'R202':([ref(S,'actualGapProjectorAndEigenspaces')],[ref(S,'tiesReturnWholeClusterNotAnAssignedLine')]),
 'R203':([ref(S,'restrictionStaysConditionalAndChecksPostTensor')],[ref(S,'nonEigenlineCompressionDoesNotDeleteAnEigenvalue')]),
 'R204':([ref(N,'blockJacobiansKeepFullAndSpatialKernelsSeparate')],[ref(N,'missingResetNeverFillsAnyRank')]),
 'R205':([ref(N,'arbitrarySpatialInclusionIsActuallyUsed')],[ref(L,'actualSpatialRankCannotBeReplacedByPrescribedOne')]),
 'R206':([ref(N,'nonsmoothAndSingularFibresAreNotJacobianNullities')],[ref(N,'nonsmoothAndSingularFibresAreNotJacobianNullities')]),
 'R207':([ref(Z,'actualPostStateAndProducerAreRetained')],[ref(Z,'absentMapOrPointNeverUsesThePreStateAsPostState'),ref(Z,'prefoldSatisfactionCannotReplacePostfoldSatisfaction')]),
 'R208':([ref(L,'serializationPreservesPolicyAndActualParents'),ref(P,'registeredComparisonExportsFiveDifferentlyTypedCandidates')],[ref(L,'historyCompositionIsAssociativeOnlyOnCompatibleActualWords'),ref(P,'winnerFallbackOrPhysicalPromotionAndMutableOutputRejected')])}
 aliases={'C61':'R199','C62':'R198','C63':'R201','C65':'R202','C66':'R203','C67':'R205','C68':'R206','C69':'R204','C70':'R208','C71':'R207','C72':'R208'}
 pairs.update({key:pairs[value]for key,value in aliases.items()});pairs['C69']=([ref(N,'blockJacobiansKeepFullAndSpatialKernelsSeparate')],[ref(N,'blockJacobiansKeepFullAndSpatialKernelsSeparate'),ref(L,'actualSpatialRankCannotBeReplacedByPrescribedOne')]);pairs['C64']=([ref(A,'strictFrameCaseAndMetricSharp')],[ref(A,'nonEigenframeCanAttainMinimum')]);order=['R'+str(i)for i in range(197,209)]+['C'+str(i)for i in range(61,73)]
 coverage=[]
 for key in order:
  positive,negative=pairs[key];row={'id':key,'positive_contract_methods':positive,'negative_contract_methods':negative,'scope':'Executed contract examples on declared/comparator or valid absent-input branches, NOT a supplied native physical law'}
  if key in['R206','C68']:row['branch_explanation']='The same existing method tests differentiable nonzero points and the nondifferentiable zero point; it also separates smooth singular nullity from fibre dimension.'
  coverage.append(row)
 old=load(R/'docs/audit/RULEBOOK_S100.json');source='docs/prompts/SESSION101_PROMPT_T8231-T8400_SOL61.md';contract={'profile':'S101_LITERAL_GOVERNANCE_AND_EXECUTED_EXAMPLE_BINDING','prompt':source,'prompt_sha256':sha(R/source),'author_master_sha256':'799daea900716b912ef82d6aaac9a70a0beac10ec306dcbbd82e711ab6cb14f2','runtime_record':'docs/audit/evidence/session101/V2_B4_FOCUSED.json','runtime_record_sha256':sha(E/'V2_B4_FOCUSED.json'),'runtime_source_record':'docs/audit/evidence/session101/V2_B4_FOCUSED_INPUTS.json','runtime_source_record_sha256':sha(E/'V2_B4_FOCUSED_INPUTS.json'),'coverage':coverage,'s100_migration':{'source':'docs/audit/RULEBOOK_S100.json','source_sha256':sha(R/'docs/audit/RULEBOOK_S100.json'),'unchanged_new_rules':[{'old':'R'+str(x['rule']),'current':'R'+str(x['rule']),'text':x['text'],'namespace':'S100_CARRIED_UNCHANGED'}for x in old['new']],'earlier_chain':'Rules1–181 remain carried by the original S100/S99 references, not independently re-proved here'},'legacy_collision_policy':{'live_namespace':'AUTHOR_MASTER_799daea9_SOL61_a6c80e43','legacy_namespace':'LEGACY_ASSISTANT_DRAFT_NOT_AUTHOR_MASTER','unrecovered_conflicting_original_texts':'NOT_RECOVERED_NO_TEXT_INVENTED','full_all_ref_history_search':'NOT_COMPLETED: git log --all on rulebook exceeded120-second read-only budget'},'native_positive_physical_inputs_supplied':False,'all_repository_rule_semantics_proved':False,'full_170_acceptance':False};put(E/'V2_B5_GOVERNANCE_CONTRACT.json',contract)
 ledger=load(E/'TASK_LEDGER_S101.json');before=ledger['current_work_state_counts'];
 for row in ledger['tasks']:
  row.pop('record_sha256',None);row['record_sha256']=hashlib.sha256(json.dumps(row,sort_keys=True,ensure_ascii=False,separators=(',',':')).encode()).hexdigest()
 ledger['record_hash_schema']={'field':'record_sha256','algorithm':'SHA256 canonical UTF8 JSON sort_keys=True ensure_ascii=False separators=(comma,colon), excluding only record_sha256','legacy_output_sha256':'Preserved verbatim; historically mixed producer/artifact/legacy roles; NOT reinterpreted as the new row digest','refresh_itself_does_not_advance_work_states':True};assert ledger['current_work_state_counts']==before;put(E/'TASK_LEDGER_S101.json',ledger);print('Bound24 literal requirements to executed examples;170 explicit record digests;task states unchanged')
if __name__=='__main__':main()
