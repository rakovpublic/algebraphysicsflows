package mathematics.jordan;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/** Optional focused final-gate selection;select this OR its classes,not both.
 * T8385 cases:
 * fabricated law -> NativeTransitionAndResetTest.rehashedAbsentLawCannotClaimWellPosednessOrConstraintInvariance
 * queue without policy -> LocalQueueEventTest.absentPolicyOrProducerCannotMakeAnEvent
 * CascadeState without post-state -> LocalQueueEventTest.actualResetCertificateWithoutPostStateCannotMakeACascadeEvent
 * metric-as-full reset -> ResetRankAdmissionTest.metricAndNumericalLabelsDoNotCertifyFullRank
 * full-nullity-as-spatial -> ResetRankAdmissionTest.fullNullityCannotBeConsumedAsSpatialNullity
 * absent post-fold transport -> PolynomialConstraintModuleTest (missing map/post-state and global-vs-point controls)
 * arbitrary flag at tie -> SpectralFlagSemanticBoundaryTest.freshlyRehashedLineAtATieIsRejected
 * sampled path -> Session101TypedGraphRejectionTest.sampledWalksDoNotCertifyCompletePathIndependence
 * unproven A3 -> Session101TypedGraphRejectionTest.declaredSelectedStatusCannotReplaceTheA3TheoremConditions
 * Runtime producer substitution is additionally covered by Session101GateAdmissionTest.
 * Suite existence is not execution,mutation coverage or full-session acceptance.
 */
@RunWith(Suite.class)
@Suite.SuiteClasses({NativeTransitionAndResetTest.class,LocalQueueEventTest.class,ResetRankAdmissionTest.class,PolynomialConstraintModuleTest.class,SpectralFlagSemanticBoundaryTest.class,SpectralRestrictionSemanticBoundaryTest.class,Session101TypedGraphRejectionTest.class,Session101GateAdmissionTest.class})
public class Session101RejectionSuite {}
