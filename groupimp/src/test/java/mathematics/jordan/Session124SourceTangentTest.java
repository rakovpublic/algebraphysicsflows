package mathematics.jordan;

import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import mathematics.numbers.*;
import algebra.concrete.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class Session124SourceTangentTest {
 private static RationalComplex[][] column(RationalComplex[] a){return Qi.columns(Collections.singletonList(a),a.length);}
 private static void equal(RationalComplex[][] a,RationalComplex[][] b){assertTrue(Qi.equal(a,b));}
 private static void rejects(Runnable r){try{r.run();fail("inadmissible tangent input accepted");}catch(mathematics.core.MathFailure|IllegalArgumentException expected){}}
 @Test public void actualTypedCatalogAndProfileArrows() throws Exception {
  Session123SourceProjectorOperatorsTest.init();
  Session123SourceProjectorOperatorsTest fixture=new Session123SourceProjectorOperatorsTest();
  fixture.aRecoverAllAmbientTupleAndAggregateStabilizers();
  CCDRSession120Operations.Structural owner=Session123SourceProjectorOperatorsTest.owner;
  Map<Integer,Session124SourceTangent.Result> all=new LinkedHashMap<>();List<Object> exported=new ArrayList<>();
  for(Map.Entry<Integer,Session123SourceProjectorOperators.Result> entry:Session123SourceProjectorOperatorsTest.objects.entrySet()){
   Session123SourceProjectorOperators.Result s=entry.getValue();
   Session124SourceTangent.Result t=Session123SourceProjectorOperatorsTest.run(owner.sourceProjectors,s,"source-tangents-s124",Session124SourceTangent.Result.class);
   assertSame(s,t.source);all.put(entry.getKey(),t);
   Map<String,Object> d=new LinkedHashMap<>();d.put("complex",entry.getKey());d.put("labels",Session121ActionSymmetryTest.mat(s.parents.labels()));
   int q=s.spinDimension,m=s.vertices,r=s.parents.seedRank;
   for(Session124SourceTangent.Kind k:Session124SourceTangent.Kind.values()){
    List<Object> fibres=new ArrayList<>();for(int v=0;v<m;v++){
     RationalComplex[][] B=t.fibre(v,k);fibres.add(Session121ActionSymmetryTest.mat(B));
     RationalComplex[] p=Qi.column(s.parents.labels(),v),u=Qi.column(B,0);RationalComplex[][] P=s.projectors().get(v),dP=t.differential(v,u);
     equal(dP,Qi.adjoint(dP));equal(dP,Qi.add(Qi.mul(P,dP),Qi.mul(dP,P)));equal(Qi.mul(dP,column(p)),column(u));
     RationalComplex[] perturbed=u.clone();for(int i=0;i<q;i++)perturbed[i]=u[i].add(Qi.I.multiply(p[i]));equal(dP,t.differential(v,perturbed));
    }
    RationalComplex[][] B=t.profileBasis(k),A=Qi.transpose(s.parents.parents.inclusion());
    for(int j=0;j<B[0].length;j++){
     RationalComplex[][] C=Qi.zero(q,r);for(int i=0;i<q;i++)for(int h=0;h<r;h++)C[i][h]=B[i*r+h][j];
     RationalComplex[][] U=Qi.mul(C,A);assertTrue(t.admits(U,k,true));
     if(j==0&&s.tupleDimension>0){RationalComplex[][] acted=t.act(0,U,k,true);assertTrue(t.admits(acted,k,true));
      RationalComplex[][] X=s.parents.generator(0);equal(t.differential(0,Qi.column(acted,0)),Qi.commutator(X,t.differential(0,Qi.column(U,0))));}
    }
    Map<String,Object> key=new LinkedHashMap<>();key.put("fibres",fibres);key.put("profile",Session121ActionSymmetryTest.mat(B));d.put(k.toString(),key);
   }
   exported.add(d);
  }
  assertEquals(Session91Base.cxs().size(),all.size());Session113GraphAssertions.assertRequiredGraph();
  assertTrue(Qi.isZero(arrow(owner,all.get(0),all.get(6),new int[]{0,2,4,6}).strictSupportWitness()));
  assertFalse(Qi.isZero(arrow(owner,all.get(1),all.get(9),new int[]{0,1,3,4}).strictSupportWitness()));
  Session124SourceTangent.Result t=all.get(0);int[] identity=new int[t.source.vertices];for(int i=0;i<identity.length;i++)identity[i]=i;
  equal(Qi.identity(identity.length),arrow(owner,t,t,identity).labelPullback());
  Session122NativeIsotropy.EdgeComparison marked=Session122NativeIsotropy.compare(new Session122NativeIsotropy.EdgeRequest(t.source.parents,0,1));
  boolean moves=false;for(int j=0;j<marked.markedDimension;j++)moves|=!Qi.isZero(t.markedVelocity(marked,j));
  assertTrue(moves);assertFalse(marked.markedPreservesWholeSource);
  RationalComplex[][] radial=t.source.parents.labels();assertFalse(t.admits(radial,Session124SourceTangent.Kind.PROJECTIVE,false));
  rejects(()->t.act(0,radial,Session124SourceTangent.Kind.PROJECTIVE,false));
  Path out=Paths.get(System.getProperty("s124.exports","/tmp/s124-exports"));Files.createDirectories(out);
  Files.write(out.resolve("S124_TANGENTS.json"),Session111TargetGradesTest.json(Collections.singletonMap("objects",exported)).getBytes(StandardCharsets.UTF_8));
 }
 private static Session124SourceTangent.Arrow arrow(CCDRSession120Operations.Structural owner,Session124SourceTangent.Result f,Session124SourceTangent.Result t,int[] map){
  Session122NativeIsotropy.Result fn=f.source.parents,tn=t.source.parents;
  Session109SourceMultiplicity.Restriction old=Session109SourceMultiplicity.restrict(new Session109SourceMultiplicity.RestrictionRequest(fn.parents.parents.source,tn.parents.parents.source,map));
  Session122NativeIsotropy.Arrow n=Session122NativeIsotropy.restrict(new Session122NativeIsotropy.ArrowRequest(fn,tn,fn.parents.arrowTo(tn.parents,old)));
  Session124SourceTangent.Arrow a=Session123SourceProjectorOperatorsTest.run(owner.sourceTangentArrowInputs,new Session124SourceTangent.ArrowRequest(f,t,n),"source-tangent-arrow-s124",Session124SourceTangent.Arrow.class);
  int q=t.source.spinDimension;RationalComplex[][] U=Qi.zero(q,t.source.vertices);RationalComplex[] u=Qi.column(t.fibre(map[0],Session124SourceTangent.Kind.PURE_SPINOR),0);
  for(int i=0;i<q;i++)U[i][map[0]]=u[i];
  equal(column(u),column(Qi.column(a.pullback(U,Session124SourceTangent.Kind.PURE_SPINOR,false),0)));
  RationalComplex[] w=Qi.zeros(map.length);Arrays.fill(w,Qi.ONE);
  RationalComplex[] pushed=a.pushWeights(w);Set<Integer> hit=new HashSet<>();for(int i:map)hit.add(i);
  for(int j=0;j<pushed.length;j++)assertEquals(hit.contains(j)?Qi.ONE:Qi.ZERO,pushed[j]);
  if(f!=t)rejects(()->new Session124SourceTangent.ArrowRequest(t,f,n));return a;
 }
}
