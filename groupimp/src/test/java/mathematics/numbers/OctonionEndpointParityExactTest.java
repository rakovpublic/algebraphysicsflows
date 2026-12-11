package mathematics.numbers;
import mathematics.linear.*;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import org.junit.Test;
import static org.junit.Assert.*;

/** Conditional internal projector; no spacetime gamma5 identification assumed. */
public class OctonionEndpointParityExactTest {
 @Test public void allEndpointSignPairsGiveCorrectConstantModeCount(){
  for(int a:new int[]{-1,1})for(int b:new int[]{-1,1}){
   RationalMatrix c=OctonionSpinorModule.orbifoldConstantModeCertificate(new RationalVector(Rational.of(a),Rational.of(b)));
   int rank=a==b?16:0;
   assertEquals(new RationalMatrix(new Rational[][]{{Rational.of(32),Rational.of(rank),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.of(rank)}}),c);
  }
 }
 @Test public void matchingBoundarySectorsAreComplementaryAndEvenCliffordInvariant(){
  RationalMatrix p=OctonionSpinorModule.orbifoldConstantModeProjector(new RationalVector(Rational.ONE,Rational.ONE));
  RationalMatrix q=OctonionSpinorModule.orbifoldConstantModeProjector(new RationalVector(Rational.of(-1),Rational.of(-1)));
  assertEquals(RationalMatrix.identity(32),p.add(q));assertTrue(p.multiply(q).isZero());assertEquals(p,p.transpose());
  java.util.List<RationalMatrix> gs=OctonionSpinorModule.gradedDoubleGenerators(true);
  for(RationalMatrix g:gs){RationalMatrix even=gs.get(0).multiply(g);assertEquals(p.multiply(even),even.multiply(p));}
 }
 @Test public void actualTypedFacadeDispatchesRegisteredConditionalCertificate(){
  ConcreteMathematics m=new ConcreteMathematics();RationalVector s=new RationalVector(Rational.ONE,Rational.ONE);
  assertEquals(OctonionSpinorModule.orbifoldConstantModeCertificate(s),DAOModuleFlow.conditionalOrbifold(m,s).<RationalMatrix>collectAlgebraItems().get(0).getResult());
 }
 @Test(expected=mathematics.core.MathFailure.class) public void nonInvolutiveBoundarySignsFail(){
  OctonionSpinorModule.orbifoldConstantModeProjector(new RationalVector(Rational.ZERO,Rational.ONE));
 }
 @Test(expected=mathematics.core.MathFailure.class) public void missingSecondEndpointFails(){
  OctonionSpinorModule.orbifoldConstantModeProjector(new RationalVector(Rational.ONE));
 }
}
