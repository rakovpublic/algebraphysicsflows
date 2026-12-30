package mathematics.jordan;

import java.util.*;
import algebra.concrete.CCDRSession120Operations;
import mathematics.numbers.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.jordan.Session124ConfigurationJets.Domain.*;

public final class Session124SourceExtensionsTest {
 private static final int[][] MAPS={{0,6,0,2,4,6},{1,9,0,1,3,4},{3,5,0,2,4,6},{3,8,0,1,2,3},{7,15,0,1,2,3},{11,13,0,2,4,6},
   {12,0,0,1,2},{12,2,0,1,3},{12,6,0,2,4},{12,9,0,1,2},{12,11,0,1,2},{12,13,0,2,4}};
 private static final int[] AFF_NULL={0,8,0,6,5,0,0,8,0,14,8,8}, STRICT_OB={0,1,2,1,0,1,0,0,0,0,0,0};
 private static void rejects(Runnable r){try{r.run();fail("off-domain extension accepted");}catch(mathematics.core.MathFailure|IllegalArgumentException expected){}}
 @Test public void actualSourceChangeAndRayVersusFiniteLift(){
  Session123SourceProjectorOperatorsTest.init();new Session123SourceProjectorOperatorsTest().aRecoverAllAmbientTupleAndAggregateStabilizers();
  CCDRSession120Operations.Structural o=Session123SourceProjectorOperatorsTest.owner;
  Map<Integer,Session124ConfigurationJets.Result> jets=new LinkedHashMap<>();
  for(Map.Entry<Integer,Session123SourceProjectorOperators.Result> e:Session123SourceProjectorOperatorsTest.objects.entrySet()){
   Session124SourceTangent.Result t=Session123SourceProjectorOperatorsTest.run(o.sourceProjectors,e.getValue(),"source-tangents-s124",Session124SourceTangent.Result.class);
   jets.put(e.getKey(),Session123SourceProjectorOperatorsTest.run(o.sourceTangents,t,"configuration-jets-s124-c1",Session124ConfigurationJets.Result.class));
  }
  List<Session124ConfigurationJets.Arrow> arrows=new ArrayList<>();Map<String,Session124SourceExtensions.Result> e=new HashMap<>();
  for(int i=0;i<MAPS.length;i++){
   int[] m=MAPS[i];Session124ConfigurationJets.Arrow a=Session124ConfigurationJetsTest.arrow(o,jets.get(m[0]),jets.get(m[1]),Arrays.copyOfRange(m,2,m.length));arrows.add(a);
   Session124SourceExtensions.Result x=Session123SourceProjectorOperatorsTest.run(o.configurationJetArrows,a,"source-jet-extension-s124-c5",Session124SourceExtensions.Result.class);e.put(m[0]+":"+m[1],x);
   assertEquals(AFF_NULL[i],x.domain(AFFINE_GENERATED).freeDimension);assertEquals(STRICT_OB[i],x.domain(STRICT_HORIZONTAL).obstructionDimension);
   assertEquals(m[0]==3?1:0,x.domain(AFFINE_GENERATED).obstructionDimension);assertEquals(0,x.domain(PROJECTIVIZED_GENERATED).obstructionDimension);
   assertEquals(0,x.obstructionRank(Session124SourceExtensions.Stage.PURE));assertEquals(m[0]==3?1:0,x.obstructionRank(Session124SourceExtensions.Stage.MIXED));
   assertEquals(x.obstructionRank(Session124SourceExtensions.Stage.MIXED),x.obstructionRank(Session124SourceExtensions.Stage.RANK_SEVEN));
   assertEquals(x.fibreDimension(Session124SourceExtensions.Stage.MIXED),x.fibreDimension(Session124SourceExtensions.Stage.RANK_SEVEN));
  }
  Session124SourceExtensions.Result a35=e.get("3:5"),a38=e.get("3:8");RationalComplex[][] p=jets.get(3).tangent.source.parents.labels();
  mathematics.topology.CascadeState event=LocalQueueEventTest.session124ComparatorEvent();
  Session124EventBridgeAudit.Result previous=null;
  for(Session124SourceExtensions.Result branch:Arrays.asList(a35,a38)){
   Session124EventBridgeAudit.Result audit=Session123SourceProjectorOperatorsTest.run(o.eventBridgeAuditInputs,new Session124EventBridgeAudit.Request(event,branch.parent),"event-bridge-audit-s124-c6",Session124EventBridgeAudit.Result.class);
   assertSame(event,audit.parents.event);assertSame(branch.parent,audit.parents.chartComparison);assertTrue(audit.chartSourceChanges);
   assertTrue(audit.representedComparatorStep);assertFalse(audit.nativeEventLiftDerived());
   assertTrue(audit.gaps.contains(Session124EventBridgeAudit.Gap.EVENT_TO_LABEL_ENDPOINT_MARKING_ABSENT));
   if(previous!=null){assertEquals(previous.gaps,audit.gaps);assertNotSame(previous.parents.chartComparison.parents.to,audit.parents.chartComparison.parents.to);}
   mathematics.linear.RationalVector h=new mathematics.linear.RationalVector(Rational.of(1,3),Rational.of(1,2));
   Session124EndpointCalibration.Result cal=Session123SourceProjectorOperatorsTest.run(o.endpointCalibrationInputs,new Session124EndpointCalibration.Request(audit,Collections.singletonList(h),new Rational[]{Rational.of(2),Rational.of(-3)}),"endpoint-calibration-s124-c7",Session124EndpointCalibration.Result.class);
   assertEquals(Rational.ONE,cal.afterScale(h));assertEquals(Rational.ONE,cal.afterScale(cal.postBase));assertFalse(cal.nativeEndpointMapDerived());
   assertArrayEquals(new Rational[]{Rational.of(2),Rational.of(-3),Rational.ZERO},cal.beforeCovectorAtBase());
   assertTrue(cal.commutesAt(new mathematics.linear.RationalVector(Rational.of(3,5),Rational.of(2,5),Rational.of(7))));
   assertTrue(Qi.equal(Qi.scale(p,Rational.of(2)),cal.afterVelocityAtBase(new mathematics.linear.RationalVector(Rational.ONE,Rational.ZERO))));
   RationalComplex[][] da=Qi.zero(64,2);for(int j=0;j<16;j++)da[j][0]=p[j][0];
   Session124ComparatorJetSquare.Result noSquare=Session123SourceProjectorOperatorsTest.run(o.comparatorJetSquareInputs,new Session124ComparatorJetSquare.Request(audit,branch,AFFINE_GENERATED,da),"comparator-jet-square-s124-c7",Session124ComparatorJetSquare.Result.class);
   assertFalse(noSquare.admitsSquare);assertEquals(2,noSquare.obstructionSpaceDimension);assertFalse(Qi.isZero(noSquare.obstructionColumns()));rejects(noSquare::particularFineDerivative);
   RationalComplex[][] dr=Qi.zero(64,2),rb=branch.domain(PROJECTIVIZED_GENERATED).liftableCoarseBasis();for(int j=0;j<64;j++)dr[j][0]=rb[j][0];
   Session124ComparatorJetSquare.Result ray=Session123SourceProjectorOperatorsTest.run(o.comparatorJetSquareInputs,new Session124ComparatorJetSquare.Request(audit,branch,PROJECTIVIZED_GENERATED,dr),"comparator-jet-square-s124-c7",Session124ComparatorJetSquare.Result.class);
   assertTrue(ray.admitsSquare);assertEquals(0,ray.obstructionSpaceDimension);assertEquals(branch==a35?6:18,ray.freeSquareDimension);
   assertTrue(Qi.isZero(Qi.column(ray.particularFineDerivative(),2)));
   previous=audit;
  }
  RationalComplex[] bad=Qi.zeros(64);for(int j=0;j<16;j++)bad[j]=p[j][0];
  for(Session124SourceExtensions.Result a:Arrays.asList(a35,a38)){
   assertEquals(1,a.radialOnlyCokernelDimension);assertFalse(Qi.isZero(a.domain(AFFINE_GENERATED).obstruction(bad)));rejects(()->a.domain(AFFINE_GENERATED).lift(bad));
   Session124SourceExtensions.Representative r=Session123SourceProjectorOperatorsTest.run(o.sourceJetRepresentativeInputs,new Session124SourceExtensions.RepresentativeRequest(a,bad),"source-jet-representative-s124-c5",Session124SourceExtensions.Representative.class);
   assertFalse(r.exactAffineLift);assertTrue(Qi.isZero(r.correctedCoarseVelocity()));assertArrayEquals(Qi.scale(bad,Qi.of(-1,0)),r.radialCorrection());
  }
  assertEquals(0,a35.rawProfileFreedom);assertEquals(16,a38.rawProfileFreedom);
  rejects(()->new Session124FiniteRadialExtension.Request(a38,new RationalComplex[]{Qi.ONE,Qi.ONE,Qi.ONE,Qi.ONE}));
  RationalComplex half=Qi.of(Rational.ONE.divide(Rational.of(2))),threeHalves=Qi.ONE.add(half),twoThirds=Qi.ONE.divide(threeHalves);
  Session124FiniteRadialExtension.Result no=finite(o,a35,new RationalComplex[]{threeHalves,Qi.ONE,half,Qi.ONE});
  assertFalse(no.admitted);assertEquals(-1,no.firstBadVertex);assertTrue(no.failures.contains(Session124FiniteRadialExtension.Failure.MIXED_POLARIZATION));rejects(no::admittedLabels);
  assertTrue(finite(o,a35,new RationalComplex[]{threeHalves,Qi.ONE,twoThirds,Qi.ONE}).admitted);
  Session124ForkJetLifts.Result fork=Session123SourceProjectorOperatorsTest.run(o.sourceJetForkInputs,new Session124ForkJetLifts.Request(a35,a38),"source-jet-fork-s124-c5",Session124ForkJetLifts.Result.class);
  assertEquals(36,fork.projectivePairDimension);assertEquals(37,fork.affinePairDimension);assertEquals(2,fork.radialAdjustmentRank);assertEquals(3,fork.possibleGapRank);assertEquals(1,fork.obstructionDimension);
  RationalComplex[] d0=Qi.zeros(64);for(int j=0;j<16;j++){d0[j]=p[j][0];d0[48+j]=p[j][3];}
  RationalComplex[] left=a35.domain(AFFINE_GENERATED).lift(d0);
  RationalComplex[][] h5=Session124LocalJetSupports.horizontalize(jets.get(5),Qi.columns(Collections.singletonList(left),left.length));
  RationalComplex[] hf=Qi.column(h5,0),hs=Qi.zeros(16*jets.get(8).tangent.source.vertices);
  assertFalse(Qi.isZero(hf));assertFalse(Qi.isZero(fork.obstruction(hf,hs)));rejects(()->fork.liftPair(hf,hs));
  assertTrue(Qi.isZero(fork.liftPair(Qi.zeros(hf.length),hs)));
  Session124ExtensionSequence.Result seq=Session123SourceProjectorOperatorsTest.run(o.sourceJetSequenceInputs,new Session124ExtensionSequence.Request(e.get("12:11"),e.get("11:13"),e.get("12:13")),"source-jet-sequence-s124-c5",Session124ExtensionSequence.Result.class);
  assertEquals(0,seq.sequence(AFFINE_GENERATED).newCoarseObstruction);
  assertEquals(1,seq.sequence(STRICT_HORIZONTAL).middleKernelNotReachable);
  rejects(()->new Session124ExtensionSequence.Request(e.get("12:11"),e.get("11:13"),a35));
  List<Session124ConfigurationJets.Result> objs=new ArrayList<>(jets.values());
  Session124SourceDiagram.Result A=diagram(o,objs,arrows,Session124SourceDiagram.Mode.AFFINE),B=diagram(o,objs,arrows,Session124SourceDiagram.Mode.PROJECTIVE),O=diagram(o,objs,arrows,Session124SourceDiagram.Mode.COMMON_SPIN_ORBIT),Q=diagram(o,objs,arrows,Session124SourceDiagram.Mode.ORBIT_QUOTIENT);
  assertEquals(6,Q.connectedComponents);assertEquals(5,Q.dimension);
  assertEquals(232,A.dimension);assertEquals(209,B.dimension);assertEquals(204,O.dimension);
  Session124DiagramReduction.Result d=Session123SourceProjectorOperatorsTest.run(o.sourceJetReductionInputs,new Session124DiagramReduction.Request(A,B,O,Q),"source-jet-reduction-s124-c5",Session124DiagramReduction.Result.class);
  assertEquals(0,d.quotientObstruction);assertEquals(5,d.quotientRank);assertEquals(159,d.orbitCoherenceExcess);
  assertEquals(45,d.diagonalOrbitDimension);assertEquals(0,d.diagonalRawRayLieDimension);
  assertEquals(24,d.radialKernel);assertEquals(1,d.projectiveLiftingObstruction);assertEquals(164,d.diagonalOnlyReducedDimension);
  Session124IndependentIsotropy.Result k=Session123SourceProjectorOperatorsTest.run(o.independentIsotropyInputs,new Session124IndependentIsotropy.Request(Q,jets.get(4),jets.get(10)),"independent-isotropy-s124-c6",Session124IndependentIsotropy.Result.class);
  assertEquals(0,k.firstFixed);assertEquals(2,k.secondFixed);assertEquals(1,k.firstCommutant);assertEquals(8,k.secondCommutant);
  assertEquals(1,k.firstHermitian);assertEquals(8,k.secondHermitian);assertEquals(0,k.firstToSecond);assertEquals(0,k.secondToFirst);
  rejects(()->new Session124IndependentIsotropy.Request(A,jets.get(4),jets.get(10)));
  rejects(()->new Session124IndependentIsotropy.Request(Q,jets.get(4),jets.get(4)));
  Session113GraphAssertions.assertRequiredGraph();
 }
 private static Session124FiniteRadialExtension.Result finite(CCDRSession120Operations.Structural o,Session124SourceExtensions.Result e,RationalComplex[] x){
  return Session123SourceProjectorOperatorsTest.run(o.fineRadialExtensionInputs,new Session124FiniteRadialExtension.Request(e,x),"fine-radial-extension-s124-c5",Session124FiniteRadialExtension.Result.class);
 }
 private static Session124SourceDiagram.Result diagram(CCDRSession120Operations.Structural o,List<Session124ConfigurationJets.Result> p,List<Session124ConfigurationJets.Arrow> a,Session124SourceDiagram.Mode m){
  return Session123SourceProjectorOperatorsTest.run(o.sourceJetDiagramInputs,new Session124SourceDiagram.Request(p,a,m),"source-jet-diagram-s124-c5",Session124SourceDiagram.Result.class);
 }
}
