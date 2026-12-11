package mathematics.numbers;
import mathematics.linear.RationalMatrix;
import algebra.concrete.ConcreteMathematics;
import org.junit.Test;
import static org.junit.Assert.*;

public class TwoTierMixedModuleSpectralExactTest {
 private static final TwoTierAssociatorOperatorAlgebra M=new TwoTierAssociatorOperatorAlgebra();
 @Test public void mixedDerivationAndProductCompatibleLeftActionsCloseInDimensionTwentyOne(){
  assertEquals(AssociativeClosureExactTest.m(new long[][]{{13,8,0,1,21}}),M.compactMixedActionCertificate());
 }
 @Test public void solveJGradingDiracAndRealConstraintsOnFullCoefficientSpace(){
  assertEquals(AssociativeClosureExactTest.m(new long[][]{{8,8,8,4,4,3}}),M.compactLeftSpectralCompatibilityCertificate());
 }
 @Test public void nucleusContainsTwoSplitCentralIdempotentsButTheyAreNotCentralInFullAlgebra(){
  assertTrue(TwoTierAlgebra.isLeftNuclearBasisElement(64));
  assertFalse(TwoTierAlgebra.isCentralBasisElement(64));
  assertEquals(0,TwoTierAlgebra.productBasisIndex(64,64));
  assertEquals(1,TwoTierAlgebra.productBasisSign(64,64));
  for(int i=0;i<128;i++)if(TwoTierAlgebra.isLeftNuclearBasisElement(i))
   assertEquals(TwoTierAlgebra.productBasisSign(i,64),TwoTierAlgebra.productBasisSign(64,i));
 }
 @Test public void allNewCertificatesUseNativeRegisteredOperations(){
  ConcreteMathematics math=new ConcreteMathematics();
  assertEquals(M.compactMixedActionCertificate(),math.twoTierOperators.algebra().buildAlgebraItem(M).<RationalMatrix>performAlgebraTransfer("compact-mixed-action-certificate").perform().getResult());
  assertEquals(M.compactLeftSpectralCompatibilityCertificate(),math.twoTierOperators.algebra().buildAlgebraItem(M).<RationalMatrix>performAlgebraTransfer("compact-left-spectral-compatibility").perform().getResult());
 }
}
