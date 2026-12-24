#!/usr/bin/env bash
# Actual bounded production-bytecode mutations. Independent JVM profiles retain every
# original test class; a failed baseline never contributes generated/executed/killed counts.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
OUT="${S101_PIT_CAMPAIGN_DIR:?an owned empty campaign directory is required}"
mkdir -p "$OUT"
for PROFILE in spectral queue reset p7 fermion legacy current gate; do
  case "$PROFILE" in
    spectral)
      CLASSES='mathematics.topology.SpectralFlag,mathematics.topology.SpectralRestrictionCertificate,mathematics.topology.OccupancySelectionTheory'
      TESTS='mathematics.jordan.AlgebraicSpectralFlagTest,mathematics.jordan.SpatialSpectralFlagTest,mathematics.jordan.OccupancyFirewallClassificationTest';;
    queue)
      CLASSES='mathematics.topology.UpdateLaw,mathematics.topology.TransitionState,mathematics.topology.CascadeState,mathematics.topology.ContentTransferCertificate,mathematics.topology.EventQueuePolicy,mathematics.topology.CompactificationCascadeTheory'
      TESTS='mathematics.jordan.LocalQueueEventTest,mathematics.jordan.NativeTransitionAndResetTest,mathematics.jordan.Session101SafeguardsTest';;
    reset)
      CLASSES='mathematics.topology.ResetDifferentialCertificate,mathematics.topology.ResetStateCertificate,mathematics.topology.CascadeHistory,mathematics.topology.ResetRankRecord,mathematics.topology.ResetRankAdmission,mathematics.topology.ResetFieldTransferCertificate'
      TESTS='mathematics.jordan.ResetStateTransportTest,mathematics.jordan.ResetRankAdmissionTest,mathematics.jordan.PolynomialConstraintModuleTest,mathematics.jordan.ResetFieldRankRecordTest';;
    p7)
      CLASSES='mathematics.topology.P7AuditInputs*,mathematics.topology.P7IntertwinerRequest,mathematics.topology.IntertwinerFamilyResult,mathematics.topology.S100Results$InvariantPlaneVariety,mathematics.topology.TransporterComparisonResult,mathematics.jordan.LocalCarrierDescentTheory'
      TESTS='mathematics.jordan.P7TransporterComparisonTest,mathematics.jordan.P7AddressedIntertwinerTest,mathematics.jordan.P7HolonomyVarietyActionTest,mathematics.jordan.P7IntertwinerFamilyIdealTest,mathematics.jordan.P7QEqualiserTest,mathematics.jordan.P7QDescentAuditTest,mathematics.jordan.P7ExactMatrixTest';;
    fermion)
      CLASSES='mathematics.topology.FermionicRealizationTheory,mathematics.topology.FiniteSpectralTripleCertificate,algebra.concrete.ComplexOperatorAlgebra'
      TESTS='mathematics.jordan.FermionicResultContractTest,mathematics.jordan.FermionicMissingInputContractTest,mathematics.jordan.FermionicCircleDomainTest,mathematics.jordan.SuppliedFiniteSpectralCertificateTest';;
    legacy)
      CLASSES='mathematics.jordan.Session100Integration*'
      TESTS='mathematics.jordan.Session100CriticalDerivationTest';;
    current)
      CLASSES='mathematics.jordan.Session101CurrentFlow*'
      TESTS='mathematics.jordan.Session101CurrentFlowTest';;
    gate)
      CLASSES='mathematics.topology.S100Results$A3SelectorTheoremResult'
      TESTS='mathematics.jordan.Session101GateAdmissionTest';;
  esac
  printf '\nACTUAL_PIT_PROFILE %s\n' "$PROFILE"
  bash "$ROOT/tools/session101/maven101.sh" -B test-compile org.pitest:pitest-maven:1.17.4:mutationCoverage \
    "-DtargetClasses=$CLASSES" "-DtargetTests=$TESTS" '-Dfeatures=+CLASSLIMIT(limit[10])' \
    -Dthreads=1 -DjvmArgs=-Xmx1024m -Dverbose=true -DtimeoutConstant=20000 -DtimeoutFactor=2.0 -DoutputFormats=XML \
    -DtimestampedReports=false "-DreportsDirectory=$OUT/$PROFILE" \
    -DmutationThreshold=0 -DcoverageThreshold=0 -DfailWhenNoMutations=true
 done
python3 -B - "$OUT" <<'PY'
import pathlib,sys,xml.etree.ElementTree as ET
root=pathlib.Path(sys.argv[1]);combined=ET.Element('mutations');profiles=('spectral','queue','reset','p7','fermion','legacy','current','gate')
for profile in profiles:
    source=root/profile/'mutations.xml'
    if not source.is_file():raise SystemExit('missing actual profile XML: '+profile)
    for mutation in ET.parse(source).getroot().findall('mutation'):
        mutation.set('campaignProfile',profile);combined.append(mutation)
ET.ElementTree(combined).write(root/'mutations.xml',encoding='utf-8',xml_declaration=True)
print('AGGREGATED_ACTUAL_XML_PROFILES',len(profiles),'ROWS',len(combined))
PY
