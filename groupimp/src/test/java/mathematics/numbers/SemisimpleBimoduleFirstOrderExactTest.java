package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Direct matrix-unit equations independently validate the conditional-expectation formula. */
public class SemisimpleBimoduleFirstOrderExactTest {
 static RationalMatrix descriptor(int[] dims,int[][] edges) {
  List<Rational[]> out=new ArrayList<>();
  for(int[] e:edges) for(int m=0;m<e[2];m++) for(int a=0;a<dims[e[0]];a++) for(int b=0;b<dims[e[1]];b++)
   out.add(new Rational[]{Rational.of(e[0]),Rational.of(a),Rational.of(e[1]),Rational.of(b),Rational.of(m)});
  return new RationalMatrix(out.toArray(new Rational[0][]));
 }
 static int v(RationalMatrix c,int r,int k){return c.get(r,k).numerator().intValue();}
 static List<RationalMatrix> actions(RationalMatrix c,boolean left) {
  int vertex=left?0:2,index=left?1:3,n=c.rows();Map<Integer,Integer> dims=new TreeMap<>();
  for(int r=0;r<n;r++) dims.put(v(c,r,vertex),Math.max(dims.getOrDefault(v(c,r,vertex),0),v(c,r,index)+1));
  List<RationalMatrix> out=new ArrayList<>();
  for(int i:dims.keySet())for(int a=0;a<dims.get(i);a++)for(int b=0;b<dims.get(i);b++) {
   Rational[][] z=new Rational[n][n];
   for(int r=0;r<n;r++)for(int s=0;s<n;s++) {
    boolean ok=v(c,r,vertex)==i&&v(c,s,vertex)==i&&v(c,r,index)==a&&v(c,s,index)==b;
    for(int k=0;k<5;k++)if(k!=index&&v(c,r,k)!=v(c,s,k))ok=false;
    z[r][s]=ok?Rational.ONE:Rational.ZERO;
   }out.add(new RationalMatrix(z));
  }return out;
 }
 static RationalMatrix unit(int n,int r,int s){return RegularBimoduleFirstOrderExactTest.unit(n,r,s);}
 static Rational[] flat(RationalMatrix a){Rational[] z=new Rational[a.rows()*a.columns()];for(int i=0;i<a.rows();i++)for(int j=0;j<a.columns();j++)z[i*a.columns()+j]=a.get(i,j);return z;}
 static RationalMatrix bracket(RationalMatrix a,RationalMatrix b){return a.multiply(b).subtract(b.multiply(a));}
 static void verify(RationalMatrix c) {
  int n=c.rows();List<RationalMatrix> left=actions(c,true),right=actions(c,false);
  RationalHomogeneousSystem image=new RationalHomogeneousSystem(n*n),equations=new RationalHomogeneousSystem(n*n);
  List<RationalMatrix> basis=new ArrayList<>();
  for(int r=0;r<n;r++)for(int s=0;s<n;s++) {
   RationalMatrix e=unit(n,r,s),p=FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection(e,c);basis.add(e);image.add(flat(p));
   assertEquals(p,FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection(p,c));
   for(RationalMatrix l:left)for(RationalMatrix rr:right)assertTrue(bracket(bracket(p,l),rr).isZero());
  }
  for(RationalMatrix l:left)for(RationalMatrix rr:right) {
   List<RationalMatrix> defects=new ArrayList<>();for(RationalMatrix e:basis)defects.add(bracket(bracket(e,l),rr));
   for(int a=0;a<n;a++)for(int b=0;b<n;b++){Rational[] row=new Rational[n*n];for(int k=0;k<row.length;k++)row[k]=defects.get(k).get(a,b);equations.add(row);}
  }
  int dim=FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderCertificate(unit(n,0,0),c).get(0,4).numerator().intValue();
  assertEquals(dim,image.rank());assertEquals(dim,n*n-equations.rank());
  for(int r=0;r<n;r++)for(int s=0;s<n;s++) {
   RationalMatrix p=FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection(unit(n,r,s),c);
   for(int a=0;a<n;a++)for(int b=0;b<n;b++)assertEquals(p.get(a,b),FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection(unit(n,a,b),c).get(r,s));
  }
 }
 @Test public void scalarMultiplicityAndRectangularRepresentationsHaveCompleteExactProjection(){
  verify(descriptor(new int[]{1},new int[][]{{0,0,2}}));
  verify(descriptor(new int[]{2,1},new int[][]{{0,1,1},{1,0,1}}));
 }
 @Test public void sharedEndpointAllowsLinksButDisjointEndpointsForbidThem(){
  RationalMatrix c=descriptor(new int[]{2,1},new int[][]{{0,1,1},{1,0,1},{1,1,1}});verify(c);
  assertTrue(FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection(unit(5,0,2),c).isZero());
  assertEquals(unit(5,0,4),FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection(unit(5,0,4),c));
 }
 @Test public void multiplicityDoesNotRemoveTheRectangleConstraint(){verify(descriptor(new int[]{1,1},new int[][]{{0,1,2},{1,0,2}}));}
 @Test public void simpleRegularProjectionIsRecoveredExactly(){
  RationalMatrix c=descriptor(new int[]{2},new int[][]{{0,0,1}});
  for(int r=0;r<4;r++)for(int s=0;s<4;s++)assertEquals(FiniteDiracSpectralAction.regularBimoduleFirstOrderProjection(unit(4,r,s)),FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection(unit(4,r,s),c));
 }
 @Test public void binaryTypedFlowsAreNativeDelegates(){
  ConcreteMathematics m=new ConcreteMathematics();RationalMatrix c=descriptor(new int[]{2,1},new int[][]{{0,1,1},{1,0,1}}),d=unit(4,0,2);
  assertTrue(DAOModuleFlow.semisimpleBimoduleProjection(m,d,c).<RationalMatrix>collectAlgebraItems().get(0).getResult().isZero());
  assertTrue(TwoTierFlow.semisimpleBimoduleProjection(m,d,c).<RationalMatrix>collectAlgebraItems().get(0).getResult().isZero());
  RationalMatrix cert=FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderCertificate(d,c);
  assertEquals(cert,DAOModuleFlow.semisimpleBimoduleCertificate(m,d,c).<RationalMatrix>collectAlgebraItems().get(0).getResult());
  assertEquals(cert,TwoTierFlow.semisimpleBimoduleCertificate(m,d,c).<RationalMatrix>collectAlgebraItems().get(0).getResult());
 }
 @Test public void canonicalGaugeImageHasTheCorrectKernelDimension(){
  RationalMatrix c=descriptor(new int[]{3,2},new int[][]{{0,1,1},{1,0,1}}),g=FiniteDiracSpectralAction.semisimpleBimoduleGaugeCertificate(c);
  assertEquals(Rational.of(13),g.get(0,1));assertEquals(Rational.ONE,g.get(0,3));assertEquals(Rational.of(12),g.get(0,4));assertEquals(Rational.ONE,g.get(0,5));
  ConcreteMathematics m=new ConcreteMathematics();assertEquals(g,DAOModuleFlow.semisimpleBimoduleGaugeCertificate(m,c).<RationalMatrix>collectAlgebraItems().get(0).getResult());assertEquals(g,TwoTierFlow.semisimpleBimoduleGaugeCertificate(m,c).<RationalMatrix>collectAlgebraItems().get(0).getResult());
 }
 @Test public void disconnectedLoopsHaveIndependentScalarKernels(){RationalMatrix g=FiniteDiracSpectralAction.semisimpleBimoduleGaugeCertificate(descriptor(new int[]{2,1},new int[][]{{0,0,1},{1,1,1}}));assertEquals(Rational.of(2),g.get(0,3));assertEquals(Rational.of(3),g.get(0,4));}
 @Test public void asymmetricMultiplicityDoesNotAdmitTheCanonicalReverseRealStructure(){RationalMatrix g=FiniteDiracSpectralAction.semisimpleBimoduleGaugeCertificate(descriptor(new int[]{2,1},new int[][]{{0,1,2},{1,0,1}}));assertEquals(Rational.ZERO,g.get(0,5));}
 @Test public void oneWayEdgeHasFaithfulLiftButNotBothFaithfulAlgebraActions(){RationalMatrix g=FiniteDiracSpectralAction.semisimpleBimoduleGaugeCertificate(descriptor(new int[]{3,2},new int[][]{{0,1,1}}));assertEquals(Rational.of(12),g.get(0,4));assertEquals(Rational.ZERO,g.get(0,6));assertEquals(Rational.ZERO,g.get(0,7));}
 @Test(expected=mathematics.core.MathFailure.class)public void incompleteRectangleRejected(){FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection(unit(1,0,0),new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ONE,Rational.ZERO,Rational.ONE,Rational.ZERO}}));}
 @Test(expected=mathematics.core.MathFailure.class)public void duplicateCoordinatesRejected(){FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection(unit(2,0,0),new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}}));}
 @Test(expected=mathematics.core.MathFailure.class)public void overflowingIncompleteRectangleRejected(){FiniteDiracSpectralAction.semisimpleBimoduleGaugeCertificate(new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(Integer.MAX_VALUE),Rational.ZERO,Rational.of(Integer.MAX_VALUE),Rational.ZERO}}));}
 @Test(expected=mathematics.core.MathFailure.class)public void fractionalCoordinatesRejected(){FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection(unit(1,0,0),new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(1,2),Rational.ZERO,Rational.ZERO,Rational.ZERO}}));}
 @Test(expected=mathematics.core.MathFailure.class)public void wrongOperatorShapeRejected(){FiniteDiracSpectralAction.semisimpleBimoduleFirstOrderProjection(unit(2,0,0),descriptor(new int[]{1},new int[][]{{0,0,1}}));}
}
