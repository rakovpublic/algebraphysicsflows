package mathematics.jordan;

import java.util.*;
import algebra.concrete.CCDRSession120Operations;
import mathematics.numbers.RationalComplex;
import org.junit.Test;
import static org.junit.Assert.*;

public final class Session124ConfigurationJetsTest {
 @Test public void actualCatalogueAndProfileJetPullbacks(){
  Session123SourceProjectorOperatorsTest.init();
  new Session123SourceProjectorOperatorsTest().aRecoverAllAmbientTupleAndAggregateStabilizers();
  CCDRSession120Operations.Structural o=Session123SourceProjectorOperatorsTest.owner;
  Map<Integer,Session124ConfigurationJets.Result> jets=new LinkedHashMap<>();
  for(Map.Entry<Integer,Session123SourceProjectorOperators.Result> e:Session123SourceProjectorOperatorsTest.objects.entrySet()){
   Session124SourceTangent.Result t=Session123SourceProjectorOperatorsTest.run(o.sourceProjectors,e.getValue(),"source-tangents-s124",Session124SourceTangent.Result.class);
   Session124ConfigurationJets.Result j=Session123SourceProjectorOperatorsTest.run(o.sourceTangents,t,"configuration-jets-s124-c1",Session124ConfigurationJets.Result.class);
   assertSame(t.normal(),j.incidence.parent);jets.put(e.getKey(),j);
   int q=t.source.spinDimension,n=t.source.vertices;
   RationalComplex[][] G=j.basis(Session124ConfigurationJets.Domain.AFFINE_GENERATED),P=j.basis(Session124ConfigurationJets.Domain.PROJECTIVIZED_GENERATED);
   RationalComplex[][] H=Qi.zero(n*q,G[0].length);
   for(int k=0;k<G[0].length;k++){
    RationalComplex[][] U=Qi.zero(q,n);for(int v=0;v<n;v++)for(int i=0;i<q;i++)U[i][v]=G[v*q+i][k];
    RationalComplex[][] V=j.project(U);for(int v=0;v<n;v++)for(int i=0;i<q;i++)H[v*q+i][k]=V[i][v];
   }
   assertTrue(Session122NativeIsotropy.same(P,Qi.columns(Qi.image(H),n*q)));
   int dim=j.orbitQuotientDimension;List<RationalComplex[]> actions=new ArrayList<>();
   for(int a=0;a<t.source.parents.rayDimension;a++){
    RationalComplex[][] action=j.quotientAction(a);assertEquals(dim,action.length);
    if(dim>0)actions.add(Session110Deformation.flatten(action));
   }
   if(dim>0)assertEquals(1,Qi.rank(Qi.columns(actions,dim*dim)));
   int[] all=new int[n];for(int i=0;i<n;i++)all[i]=i;
   Session124LocalJetSupports.Result localAll=support(o,j,all);
   assertEquals(Qi.rank(G),localAll.affineDimension);assertEquals(dim,localAll.affineQuotientDimension);
   assertTrue(localAll.affineJointDefect>0);assertEquals(0,localAll.quotientJointDefect);
   assertEquals(0,support(o,j).affineDimension);
  }
  assertEquals(Session91Base.cxs().size(),jets.size());assertEquals(2,jets.get(0).lostByHorizontalFirst);
  assertEquals(1,jets.get(4).orbitQuotientDimension);assertEquals(4,jets.get(10).orbitQuotientDimension);
  Session124ConfigurationJets.Arrow a06=arrow(o,jets.get(0),jets.get(6),new int[]{0,2,4,6});assertEquals(0,a06.quotientRank);
  Session124LocalJetSupports.Result s06=support(o,jets.get(6),0,1,2);
  Session124LocalJetSupports.Pullback p06=Session123SourceProjectorOperatorsTest.run(o.localJetPullbackInputs,new Session124LocalJetSupports.PullbackRequest(s06,a06),"local-jet-pullback-s124-c4",Session124LocalJetSupports.Pullback.class);
  BitSet expected=new BitSet();expected.set(0);expected.set(1);assertEquals(expected,p06.smaller.parents.sites());
  Session124LocalJetSupports.Result sitePair=support(o,jets.get(0),0,1);
  assertEquals(0,sitePair.labelFreedom);assertEquals(0,sitePair.affineDimension);assertEquals(1,sitePair.projectiveDimension);
  assertEquals(0,arrow(o,jets.get(1),jets.get(9),new int[]{0,1,3,4}).quotientRank);
  Session124ConfigurationJets.Result x=jets.get(10);int[] identity=new int[x.tangent.source.vertices];for(int i=0;i<identity.length;i++)identity[i]=i;
  Session124ConfigurationJets.Arrow id=arrow(o,x,x,identity);assertEquals(4,id.quotientRank);assertTrue(Qi.equal(Qi.identity(id.fieldMap().length),id.fieldMap()));
  assertEquals(4,support(o,x,0).affineQuotientDimension);assertEquals(2,support(o,x,2).affineQuotientDimension);
  assertEquals(0,support(o,x,0).observedQuotientDimension);assertEquals(11,support(o,x,0).orbitInvisibleObservationRank);
  assertEquals(2,support(o,x,0,1,2).unrestrictedLinearDisplacementRankBound);
  assertEquals(1,support(o,jets.get(4),0,1,3,4).unrestrictedLinearDisplacementRankBound);
  Session124LocalJetSupports.Result at40=support(o,jets.get(4),0);
  Session124LocalStraightJet.Result yes=line(o,at40,Qi.unit(16,0)),no=line(o,at40,Qi.add(Qi.unit(16,2),Qi.unit(16,9)));
  assertEquals(Session124LocalStraightJet.Status.STRAIGHT_LINE_ON_OPEN_RANK_STRATUM,yes.status);
  assertEquals(Session124LocalStraightJet.Status.PURE_CONE_QUADRATIC_OBSTRUCTION,no.status);assertFalse(Qi.isZero(no.pureQuadratic()));
  try{line(o,support(o,jets.get(0),0),Qi.unit(16,0));fail("nonadmitted singleton direction");}catch(mathematics.core.MathFailure expectedFail){}
  assertEquals(1,support(o,jets.get(4),3).affineQuotientDimension);assertEquals(0,support(o,jets.get(4),1).affineQuotientDimension);
  try{new Session124LocalJetSupports.PullbackRequest(s06,id);fail("off-parent localization");}catch(mathematics.core.MathFailure expectedFail){}
  try{new Session124LocalJetSupports.Request(x,0,0);fail("duplicate support label");}catch(mathematics.core.MathFailure expectedFail){}
  Session113GraphAssertions.assertRequiredGraph();
 }
 private static Session124LocalStraightJet.Result line(CCDRSession120Operations.Structural o,Session124LocalJetSupports.Result p,RationalComplex[] u){
  return Session123SourceProjectorOperatorsTest.run(o.localStraightJetInputs,new Session124LocalStraightJet.Request(p,u),"local-straight-jet-s124-c4",Session124LocalStraightJet.Result.class);
 }
 private static Session124LocalJetSupports.Result support(CCDRSession120Operations.Structural o,Session124ConfigurationJets.Result p,int... s){
  return Session123SourceProjectorOperatorsTest.run(o.localJetSupportInputs,new Session124LocalJetSupports.Request(p,s),"local-jet-support-s124-c4",Session124LocalJetSupports.Result.class);
 }
 static Session124ConfigurationJets.Arrow arrow(CCDRSession120Operations.Structural o,Session124ConfigurationJets.Result f,Session124ConfigurationJets.Result t,int[] m){
  Session122NativeIsotropy.Result a=f.tangent.source.parents,b=t.tangent.source.parents;
  Session109SourceMultiplicity.Restriction r=Session109SourceMultiplicity.restrict(new Session109SourceMultiplicity.RestrictionRequest(a.parents.parents.source,b.parents.parents.source,m));
  Session122NativeIsotropy.Arrow z=Session122NativeIsotropy.restrict(new Session122NativeIsotropy.ArrowRequest(a,b,a.parents.arrowTo(b.parents,r)));
  Session124SourceTangent.Arrow e=Session124SourceTangent.transport(new Session124SourceTangent.ArrowRequest(f.tangent,t.tangent,z));
  return Session123SourceProjectorOperatorsTest.run(o.configurationJetArrowInputs,new Session124ConfigurationJets.ArrowRequest(f,t,e),"configuration-jet-arrow-s124-c1",Session124ConfigurationJets.Arrow.class);
 }
}
