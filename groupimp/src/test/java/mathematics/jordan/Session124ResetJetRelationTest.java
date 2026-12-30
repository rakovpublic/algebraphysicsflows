package mathematics.jordan;

import java.util.*;
import algebra.concrete.CCDRSession120Operations;
import mathematics.numbers.*;
import mathematics.topology.*;
import org.junit.Test;
import static org.junit.Assert.*;

public final class Session124ResetJetRelationTest {
 private static void rejects(Runnable x){try{x.run();fail("invalid quotient/reset accepted");}catch(mathematics.core.MathFailure|IllegalArgumentException expected){}}
 @Test public void actualRegisteredBlocksAndStrictCompositionDefect(){
  Session123SourceProjectorOperatorsTest.init();new Session123SourceProjectorOperatorsTest().aRecoverAllAmbientTupleAndAggregateStabilizers();
  CCDRSession120Operations.Structural o=Session123SourceProjectorOperatorsTest.owner;
  Map<Integer,Session124ConfigurationJets.Result> jets=new LinkedHashMap<>();
  ResetDifferentialCertificate id=block(Rational.ONE,Rational.ONE),twice=block(Rational.of(2),Rational.of(2)),half=block(Rational.ONE.divide(Rational.of(2)),Rational.ONE.divide(Rational.of(2)));
  ResetDifferentialCertificate bar=block(Rational.ONE,Rational.of(-1)), re=block(Rational.ONE,Rational.ZERO),neg=block(Rational.of(-1),Rational.of(-1));
  for(Map.Entry<Integer,Session123SourceProjectorOperators.Result> e:Session123SourceProjectorOperatorsTest.objects.entrySet()){
   Session124SourceTangent.Result t=Session123SourceProjectorOperatorsTest.run(o.sourceProjectors,e.getValue(),"source-tangents-s124",Session124SourceTangent.Result.class);
   Session124ConfigurationJets.Result j=Session123SourceProjectorOperatorsTest.run(o.sourceTangents,t,"configuration-jets-s124-c1",Session124ConfigurationJets.Result.class);
   jets.put(e.getKey(),j);Session124ResetJetRelation.Result x=run(o,j,id,id,-1);
   assertTrue(x.definesTotalMap()&&x.allAdmittedLiftsTransport);assertEquals(2*j.orbitQuotientDimension,x.realImage);
   Session124LiftMatching.Result m=match(o,x,x);
   assertEquals(x.realBeforeDimension,m.realStrictGraphDimension);assertTrue(m.agreesWithQuotientComposition());
   assertEquals(m.realGapDimension,m.realEndpointInvisibleGapDimension);
   assertEquals(m.realStrictGraphDimension,path(o,Arrays.asList(x,x,x)).realGraphDimension);
   Session124ResetCommonCarrier.Result cc=common(o,j,Collections.singletonList(x));
   assertEquals(0,cc.realForcedZeroDimension);assertEquals(x.realBeforeDimension,cc.realRemainingDimension);
  }
  for(int ci:new int[]{4,10}){
   Session124ConfigurationJets.Result j=jets.get(ci);int coordinate=ci==4?9:2;
   Session124ResetJetRelation.Result f=run(o,j,id,twice,coordinate),b=run(o,j,id,half,coordinate);
   Session124LocalBlockAlgebra.Result local=blockAlgebra(o,j,0),wrongSite=blockAlgebra(o,j,1);
   assertTrue(local.admittedParameters>local.descendedParameters);
   Session124LocalBlockAlgebra.Audit audit=Session123SourceProjectorOperatorsTest.run(o.localJetBlockAuditInputs,new Session124LocalBlockAlgebra.AuditRequest(local,f),"local-jet-block-audit-s124-c4",Session124LocalBlockAlgebra.Audit.class);
   assertTrue(audit.transportsEveryAffineLift);assertFalse(audit.descendsOnAllLifts);
   assertEquals(Qi.ONE,audit.displacementParameters()[4*coordinate]);assertEquals(Qi.ONE,audit.displacementParameters()[4*coordinate+3]);
   rejects(()->Session124LocalBlockAlgebra.audit(new Session124LocalBlockAlgebra.AuditRequest(wrongSite,f)));
   assertEquals(ci==4?42:50,local.admittedParameters);assertEquals(ci==4?38:34,local.descendedParameters);
   assertEquals(ci==4?2:8,local.quotientDisplacementDimension);assertEquals(0,local.quotientActionDimension);
   List<Session124LocalBlockAlgebra.Result> localAll=new ArrayList<>(Arrays.asList(local,wrongSite));
   for(int v=2;v<j.tangent.source.vertices;v++)localAll.add(blockAlgebra(o,j,v));
   Session124LocalBlockAlgebra.Combination joint=Session123SourceProjectorOperatorsTest.run(o.localJetJointBlockInputs,new Session124LocalBlockAlgebra.CombinationRequest(localAll),"local-jet-joint-blocks-s124-c4",Session124LocalBlockAlgebra.Combination.class);
   assertEquals(ci==4?102:122,joint.allAdmittedParameters);assertEquals(ci==4?94:78,joint.descendedParameters);assertEquals(0,joint.quotientActionDimension);
   rejects(()->new Session124LocalBlockAlgebra.CombinationRequest(Arrays.asList(local,local)));
   assertTrue(f.totalRelation&&f.allAdmittedLiftsTransport&&b.allAdmittedLiftsTransport);assertFalse(f.singleValued);assertEquals(2,f.realIndeterminacy);
   RationalComplex[][] witness=f.indeterminacyBasis();assertEquals(2,Qi.rank(witness));
   f.liftPair(Qi.zeros(f.realBeforeDimension),Qi.column(witness,0));rejects(()->f.evaluate(Qi.zeros(f.realBeforeDimension)));
   Session124ResetJetRelation.Composition z=Session123SourceProjectorOperatorsTest.run(o.resetJetCompositionInputs,new Session124ResetJetRelation.CompositionRequest(f,b),"reset-jet-compose-s124-c2",Session124ResetJetRelation.Composition.class);
   assertEquals(2,z.realIndeterminacy);assertEquals(0,run(o,j,id,id,-1).realIndeterminacy);
   Session124ResetJetRelation.Result c=run(o,j,bar,bar,-1),r=run(o,j,re,re,-1);
   assertTrue(c.definesTotalMap()&&r.definesTotalMap());assertEquals(c.realBeforeDimension,c.realImage);
   assertEquals(j.orbitQuotientDimension,r.realImage);
   assertFalse(Qi.equal(c.sourceQuotientMap(),c.targetQuotientMap()));
   Session124ResetJetRelation.Result identity=run(o,j,id,id,-1);
   for(Session124ResetJetRelation.Result p:Arrays.asList(identity,f,b,c,r))for(Session124ResetJetRelation.Result q:Arrays.asList(identity,f,b,c,r)){
    Session124LiftMatching.Result m=match(o,p,q);
    assertEquals(m.realGapDimension-m.realEndpointInvisibleGapDimension,m.realDefectDimension);
    assertEquals(m.realRelaxedParameterDimension-m.realStrictParameterDimension,m.realGapDimension);
    for(int h=0;h<m.realStrictGraphDimension;h++){
     RationalComplex[] e=Qi.column(m.strictGraph(),h),left=Arrays.copyOfRange(e,0,p.realBeforeDimension),right=Arrays.copyOfRange(e,p.realBeforeDimension,e.length);
     assertTrue(Qi.isZero(m.endpointObstruction(left,right)));
     RationalComplex[] v=m.matchedLiftCoefficients(left,right),v1=Arrays.copyOfRange(v,0,p.realAdmittedLiftDimension),v2=Arrays.copyOfRange(v,p.realAdmittedLiftDimension,v.length);
     assertArrayEquals(Qi.apply(p.landingLiftBasis(),v1),Qi.apply(q.admissibleLiftBasis(),v2));
     assertArrayEquals(left,Qi.apply(p.sourceQuotientMap(),v1));assertArrayEquals(right,Qi.apply(q.targetQuotientMap(),v2));
    }
    for(int h=0;h<m.realDefectDimension;h++){
     RationalComplex[] e=Qi.column(m.defectEndpoints(),h),left=Arrays.copyOfRange(e,0,p.realBeforeDimension),right=Arrays.copyOfRange(e,p.realBeforeDimension,e.length);
     assertFalse(Qi.isZero(m.endpointObstruction(left,right)));rejects(()->m.matchedLiftCoefficients(left,right));
     assertFalse(Qi.isZero(Qi.column(m.defectMiddleGaps(),h)));
    }
    if((p==f&&q==b)||(p==b&&q==f)){assertEquals(2,m.realDefectDimension);assertEquals(p.realBeforeDimension,m.realStrictGraphDimension);assertEquals(0,m.realStrictIndeterminacy);}
   }
   Session124LiftPath.Result serial=path(o,Arrays.asList(f,b,r));
   assertEquals(r.realImage,serial.realImage);assertEquals(r.realBeforeDimension,serial.realGraphDimension);assertEquals(0,serial.realIndeterminacy);
   Session124LiftPath.Result two=path(o,Arrays.asList(f,b));
   assertSame(f,two.parents.steps.get(0));assertTrue(Qi.equal(two.initialLiftBasis(),two.finalLiftImages()));
   assertEquals(match(o,f,b).realStrictGraphDimension,two.realGraphDimension);
   Session124ResetCommonCarrier.Result cr=common(o,j,Arrays.asList(identity,f,b,c,r));
   assertEquals(ci==4?0:3,cr.realRemainingDimension);assertEquals(0,common(o,j,Arrays.asList(identity,c)).realForcedZeroDimension);
   assertEquals(cr.realRemainingDimension*(cr.realRemainingDimension+1)/2,cr.realDescendedSymmetricFormDimension);
   assertEquals(cr.realDescendedSymmetricFormDimension,cr.realOriginalSymmetricFormDimension);
   assertEquals(cr.realForcedZeroDimension,common(o,j,Arrays.asList(r,c,b,f,identity)).realForcedZeroDimension);
   for(int dim:cr.realDescendedGraphDimensions)assertEquals(cr.realRemainingDimension,dim);
   rejects(()->run(o,j,neg,neg,-1));
  }
  Session124ResetJetRelation.Result a=run(o,jets.get(4),id,id,-1),b=run(o,jets.get(10),id,id,-1);
  rejects(()->new Session124ResetJetRelation.CompositionRequest(a,b));
  rejects(()->new Session124ResetJetRelation.Request(jets.get(10),jets.get(10),a.parents.comparator));
  rejects(()->new Session124ResetCommonCarrier.Request(jets.get(4),Arrays.asList(a,b)));
  rejects(()->new Session124LiftPath.Request(Arrays.asList(a,b)));
  rejects(()->new Session124LiftPath.Request(Collections.emptyList()));
  rejects(()->new Session124ResetCommonCarrier.Request(jets.get(4),Collections.emptyList()));Session113GraphAssertions.assertRequiredGraph();
 }
 private static Session124LocalBlockAlgebra.Result blockAlgebra(CCDRSession120Operations.Structural o,Session124ConfigurationJets.Result j,int v){
  Session124LocalJetSupports.Result s=Session123SourceProjectorOperatorsTest.run(o.localJetSupportInputs,new Session124LocalJetSupports.Request(j,v),"local-jet-support-s124-c4",Session124LocalJetSupports.Result.class);
  return Session123SourceProjectorOperatorsTest.run(o.localJetSupports,s,"local-jet-block-algebra-s124-c4",Session124LocalBlockAlgebra.Result.class);
 }
 private static Session124LiftMatching.Result match(CCDRSession120Operations.Structural o,Session124ResetJetRelation.Result a,Session124ResetJetRelation.Result b){
  Session124ResetJetRelation.Composition p=Session123SourceProjectorOperatorsTest.run(o.resetJetCompositionInputs,new Session124ResetJetRelation.CompositionRequest(a,b),"reset-jet-compose-s124-c2",Session124ResetJetRelation.Composition.class);
  return Session123SourceProjectorOperatorsTest.run(o.resetJetCompositions,p,"reset-jet-lift-match-s124-c3",Session124LiftMatching.Result.class);
 }
 private static Session124LiftPath.Result path(CCDRSession120Operations.Structural o,List<Session124ResetJetRelation.Result> a){
  return Session123SourceProjectorOperatorsTest.run(o.resetJetLiftPathInputs,new Session124LiftPath.Request(a),"reset-jet-lift-path-s124-c3",Session124LiftPath.Result.class);
 }
 private static Session124ResetCommonCarrier.Result common(CCDRSession120Operations.Structural o,Session124ConfigurationJets.Result j,List<Session124ResetJetRelation.Result> a){
  return Session123SourceProjectorOperatorsTest.run(o.resetJetCommonCarrierInputs,new Session124ResetCommonCarrier.Request(j,a),"reset-jet-common-carrier-s124-c3",Session124ResetCommonCarrier.Result.class);
 }
 private static ResetDifferentialCertificate block(Rational rr,Rational ii){
  Rational[][] I={{Rational.ONE,Rational.ZERO},{Rational.ZERO,Rational.ONE}},D={{rr,Rational.ZERO},{Rational.ZERO,ii}};
  algebra.concrete.ConcreteMathematics m=Session123SourceProjectorOperatorsTest.math;
  return Session105TypedGraph.transfer(m,m.nativeResetDifferentials.inputs(),ResetDifferentialInput.linear("S124c2-declared-block",D,I),"NativeResetDifferential.differentiate",ResetDifferentialCertificate.class);
 }
 private static Session124ResetJetRelation.Result run(CCDRSession120Operations.Structural o,Session124ConfigurationJets.Result j,ResetDifferentialCertificate ordinary,ResetDifferentialCertificate exceptional,int coordinate){
  List<List<ResetDifferentialCertificate>> blocks=new ArrayList<>();
  for(int v=0;v<j.tangent.source.vertices;v++){
   List<ResetDifferentialCertificate> d=new ArrayList<>();for(int k=0;k<16;k++)d.add(v==0&&k==coordinate?exceptional:ordinary);blocks.add(d);
  }
  Session110Maps.ResetRequest c=new Session110Maps.ResetRequest(j.incidence,j.incidence,blocks,Session110Velocity.Slice.AFFINE_CONE,"BLOCK_FACTORED_INTERNAL_SPINOR_INTERLEAVED_RE_IM");
  return Session123SourceProjectorOperatorsTest.run(o.resetJetRelationInputs,new Session124ResetJetRelation.Request(j,j,c),"reset-jet-relation-s124-c2",Session124ResetJetRelation.Result.class);
 }
}
