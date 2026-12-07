package mathematics.numbers;
import mathematics.linear.*;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Algebraic grading does not select physical chirality. */
public class OctonionGradedDoubleExactTest {
 @Test public void oppositeVolumeDoubleHasGradingButStillNoCommutingRealComplexStructure(){
  List<RationalMatrix> gs=OctonionSpinorModule.gradedDoubleGenerators(false);
  RationalMatrix gamma=OctonionSpinorModule.gradedDoubleGrading(false),i=RationalMatrix.identity(16),omega=i;
  for(RationalMatrix g:gs){assertTrue(gamma.multiply(g).add(g.multiply(gamma)).isZero());omega=omega.multiply(g);}
  assertEquals(i,gamma.multiply(gamma));
  assertEquals(8,i.add(omega).rank());assertEquals(8,i.subtract(omega).rank());
  // Independently expanded entry equations, not production Kronecker centralizers.
  List<RationalMatrix> comm=AssociativeClosureExactTest.directCommutant(gs);
  assertEquals(2,comm.size());
  for(RationalMatrix c:comm) {
   for(int r=0;r<16;r++)for(int col=0;col<16;col++)
    assertEquals(r==col?c.get(r<8?0:8,r<8?0:8):Rational.ZERO,c.get(r,col));
  }
  // Thus C=R+R, whose elements cannot square to -I over the reals.
 }
 @Test public void centralComplexificationSuppliesCommutingJAndGradingTogether(){
  assertEquals(AssociativeClosureExactTest.m(new long[][]{{32,0,0,0,16,16}}),OctonionSpinorModule.gradedComplexDoubleCertificate());
  RationalMatrix j=OctonionSpinorModule.gradedDoubleComplexStructure();
  assertEquals(j.scale(Rational.of(-1)),j.transpose());
  RationalMatrix gamma=OctonionSpinorModule.gradedDoubleGrading(true);
  assertEquals(16,RationalMatrix.identity(32).add(gamma).rank());
  assertEquals(16,RationalMatrix.identity(32).subtract(gamma).rank());
  // Each eigenspace exists, but neither is selected by the construction.
 }
 @Test public void realStructureIsComplexConjugationNotAnUnlabelledLinearJ(){
  Rational[][] a=new Rational[32][32];for(Rational[] r:a)Arrays.fill(r,Rational.ZERO);
  for(int k=0;k<32;k++)a[k][k]=Rational.of(k%2==0?1:-1);
  RationalMatrix k=new RationalMatrix(a),j=OctonionSpinorModule.gradedDoubleComplexStructure();
  assertEquals(RationalMatrix.identity(32),k.multiply(k));assertTrue(k.multiply(j).add(j.multiply(k)).isZero());
  for(RationalMatrix g:OctonionSpinorModule.gradedDoubleGenerators(true))assertEquals(k.multiply(g),g.multiply(k));
  assertEquals(k.multiply(OctonionSpinorModule.gradedDoubleGrading(true)),OctonionSpinorModule.gradedDoubleGrading(true).multiply(k));
 }
 @Test public void certificateAndGeneratorsUseNativeOperationDispatch(){
  ConcreteMathematics m=new ConcreteMathematics();
  assertEquals(OctonionSpinorModule.gradedComplexDoubleCertificate(),DAOModuleFlow.gradedOctonionDouble(m).<RationalMatrix>collectAlgebraItems().get(0).getResult());
 }
}
