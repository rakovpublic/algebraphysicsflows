package mathematics.jordan;

import algebra.concrete.CCDRSession120Operations;
import java.io.*;
import java.util.Arrays;
import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.topology.CascadeState;
import mathematics.topology.ResetStateCertificate;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.jordan.Session124ConfigurationJets.Domain.*;
import static mathematics.jordan.Session125ConstrainedJetSquare.*;

public final class Session125ConstrainedJetSquareTest {
 private static Rational[][] q(long[]... rows){
  return Arrays.stream(rows).map(row->Arrays.stream(row).mapToObj(Rational::of).toArray(Rational[]::new)).toArray(Rational[][]::new);
 }
 private static RationalVector point(long... values){return new RationalVector(q(values)[0]);}
 private static Tangent eventTangent(CascadeState e){assertTrue(e.currentEventEnabled);return Session125ConstrainedJetSquare.tangent(e.input.reset);}
 private static CascadeState synthetic(long a,long b,long c){
  return LocalQueueEventTest.session125SyntheticControl(q(new long[]{a,b,c}),q(new long[]{0,0}),q(new long[]{0}));
 }
 private static void rejects(Runnable r,String reason){
  try{r.run();fail("accepted: "+reason);}catch(MathFailure ex){assertTrue(ex.toString(),ex.getMessage().contains(reason));}
 }
 @Test public void actualZeroAndSyntheticNonzeroConstraintsChangeTheTangentRank(){
  CascadeState e=LocalQueueEventTest.session124ComparatorEvent();
  Tangent zero=eventTangent(e), retained=eventTangent(synthetic(0,1,0)), scaled=eventTangent(synthetic(0,-3,0)), deleted=eventTangent(synthetic(0,0,1));
  assertSame(e.input.reset,zero.reset);assertFalse(zero.reset.nativeReset());
  assertEquals(3,zero.preDimension);assertEquals(2,zero.postDimension);assertEquals(2,zero.rank);assertEquals(1,zero.nullity);
  assertEquals(2,retained.preDimension);assertEquals(2,retained.postDimension);assertEquals(1,retained.rank);
  assertEquals(1,retained.nullity);assertEquals(1,retained.cokernelDimension);
  assertTrue(Qi.equal(retained.preBasis(),scaled.preBasis()));assertTrue(Qi.equal(retained.map(),scaled.map()));
  assertArrayEquals(new RationalComplex[]{Qi.ONE,Qi.ZERO},Qi.column(retained.imageBasis(),0));
  assertArrayEquals(new RationalComplex[]{Qi.ZERO,Qi.ONE},Qi.column(retained.cokernelRepresentatives(),0));
  assertEquals(2,deleted.rank);assertEquals(0,deleted.nullity);
 }
 @Test public void generalRankCompositionAndFailedTransport(){
  Rational[][] j=q(new long[]{2,0,1},new long[]{0,1,0}), k=q(new long[]{1,0});
  Rational[][] a=q(new long[]{0,1,0}),b=q(new long[]{0,1}),c=q(new long[]{0});
  RationalVector x=point(1,2,3),y=point(5,2);
  Tangent f=tangent(LocalQueueEventTest.session125SyntheticReset(j,a,b,q(new long[]{1}),x));
  Tangent g=tangent(LocalQueueEventTest.session125SyntheticReset(k,b,c,q(new long[]{0}),y));
  Tangent gf=tangent(LocalQueueEventTest.session125SyntheticReset(q(new long[]{2,0,1}),a,c,q(new long[]{0}),x));
  assertEquals(f.reset.postState,g.reset.input.preState);assertTrue(Qi.equal(f.postBasis(),g.preBasis()));
  assertTrue(Qi.equal(gf.map(),Qi.mul(g.map(),f.map())));assertEquals(1,gf.rank);assertEquals(1,gf.nullity);
  ResetStateCertificate falseWitness=LocalQueueEventTest.session125SyntheticReset(j,a,b,q(new long[]{0}),x);
  assertTrue(falseWitness.preSatisfiesConstraints());assertTrue(falseWitness.postSatisfiesConstraints());
  assertFalse(falseWitness.eventConstraintTransportVerified());rejects(()->tangent(falseWitness),"constraint transport");
  Tangent pinned=tangent(LocalQueueEventTest.session125SyntheticReset(q(new long[]{1}),q(new long[]{1}),q(new long[]{1}),q(new long[]{1}),point(3)));
  assertEquals(0,pinned.preDimension);assertEquals(0,pinned.postDimension);assertEquals(0,pinned.rank);
  Tangent unreachable=tangent(LocalQueueEventTest.session125SyntheticReset(q(new long[]{1}),q(new long[]{1}),q(new long[]{0}),q(new long[]{0}),point(3)));
  assertEquals(0,unreachable.rank);assertEquals(1,unreachable.cokernelDimension);
 }
 @Test public void typedSquareSeesOnlyReachableObstructionsAndPreservesParentIdentity() throws Exception {
  Session123SourceProjectorOperatorsTest.init();
  new Session123SourceProjectorOperatorsTest().aRecoverAllAmbientTupleAndAggregateStabilizers();
  CCDRSession120Operations.Structural owner=Session123SourceProjectorOperatorsTest.owner;
  Session124ConfigurationJets.Result coarse=jet(owner,3);
  CascadeState zero=LocalQueueEventTest.session124ComparatorEvent(), retained=synthetic(0,1,0);
  Tangent z=eventTangent(zero),t=eventTangent(retained);
  for(int site:new int[]{5,8}){
   Session124SourceExtensions.Result e=Session123SourceProjectorOperatorsTest.run(owner.configurationJetArrows,
     Session124ConfigurationJetsTest.arrow(owner,coarse,jet(owner,site),site==5?new int[]{0,2,4,6}:new int[]{0,1,2,3}),
     "source-jet-extension-s124-c5",Session124SourceExtensions.Result.class);
   Session124EventBridgeAudit.Result full=audit(zero,e),restricted=audit(retained,e);
   Session124SourceExtensions.Lift affine=e.domain(AFFINE_GENERATED);
   RationalComplex[][] c=Qi.zero(affine.smallDimension,2);
   int bad=0;while(bad<affine.smallDimension&&Qi.isZero(affine.obstruction(Qi.column(affine.small,bad))))bad++;
   assertTrue(bad<affine.smallDimension);c[bad][1]=Qi.ONE;
   Result no=run(owner,new Request(full,e,AFFINE_GENERATED,z,c));
   assertFalse(no.admitsSquare);assertEquals(1,no.obstructionRank);assertEquals(2,no.obstructionSpaceDimension);
   assertFalse(Qi.isZero(no.obstructionColumns()));rejects(no::particularFineDerivative,"no commuting lift");
   Result yes=run(owner,new Request(restricted,e,AFFINE_GENERATED,t,c));
   assertTrue(yes.admitsSquare);assertEquals(1,yes.obstructionSpaceDimension);assertEquals(2*affine.freeDimension,yes.freeSquareDimension);
   assertTrue(Qi.isZero(yes.particularFineDerivative()));assertFalse(yes.nativeDerivativeDerived());
   Session124SourceExtensions.Lift ray=e.domain(PROJECTIVIZED_GENERATED);
   RationalComplex[][] projected=Qi.zero(ray.smallDimension,2);projected[0][0]=Qi.ONE;
   Request input=new Request(restricted,e,PROJECTIVIZED_GENERATED,t,projected);
   Result r=run(owner,input);assertTrue(r.admitsSquare);assertEquals(0,r.obstructionSpaceDimension);
   assertArrayEquals(Qi.column(ray.small,0),Qi.column(Qi.mul(e.parent.fieldMap(),r.particularFineDerivative()),0));
   assertTrue(Qi.equal(r.particularFineDerivative(),run(owner,input).particularFineDerivative()));
   rejects(()->new Request(restricted,e,AFFINE_GENERATED,eventTangent(synthetic(0,1,0)),c),"identical event reset");
   rejects(()->new Request(restricted,e,AFFINE_GENERATED,t,Qi.zero(affine.smallDimension,3)),"coarse derivative");
   try(ByteArrayOutputStream bytes=new ByteArrayOutputStream()){
    try(ObjectOutputStream stream=new ObjectOutputStream(bytes)){stream.writeObject(r);}
    try(ObjectInputStream stream=new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))){
     Result restored=(Result)stream.readObject();assertTrue(restored.valid());
     assertSame(restored.parents.event.parents.event.input.reset,restored.parents.tangent.reset);
     assertSame(restored.parents.event.parents.chartComparison,restored.parents.extension.parent);
     assertTrue(Qi.equal(r.particularFineDerivative(),restored.particularFineDerivative()));
    }
   }
  }
  Session113GraphAssertions.assertRequiredGraph();
 }
 private static Session124ConfigurationJets.Result jet(CCDRSession120Operations.Structural owner,int site){
  Session124SourceTangent.Result t=Session123SourceProjectorOperatorsTest.run(owner.sourceProjectors,Session123SourceProjectorOperatorsTest.objects.get(site),"source-tangents-s124",Session124SourceTangent.Result.class);
  return Session123SourceProjectorOperatorsTest.run(owner.sourceTangents,t,"configuration-jets-s124-c1",Session124ConfigurationJets.Result.class);
 }
 private static Session124EventBridgeAudit.Result audit(CascadeState x,Session124SourceExtensions.Result e){
  return Session124EventBridgeAudit.construct(new Session124EventBridgeAudit.Request(x,e.parent));
 }
 private static Result run(CCDRSession120Operations.Structural owner,Request p){
  return Session123SourceProjectorOperatorsTest.run(owner.constrainedJetSquareInputs,p,"constrained-jet-square-s125",Result.class);
 }
}
