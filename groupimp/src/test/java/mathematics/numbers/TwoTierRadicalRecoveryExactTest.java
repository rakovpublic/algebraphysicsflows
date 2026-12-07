package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;
public class TwoTierRadicalRecoveryExactTest {
 private static final TwoTierAssociatorOperatorAlgebra A=new TwoTierAssociatorOperatorAlgebra();
 private static RationalDixonZ2 axis(int i){Rational[] v=new Rational[128];Arrays.fill(v,Rational.ZERO);v[i]=Rational.ONE;return RationalDixonZ2.fromVector(new RationalVector(v));}
 @Test public void everyRecoveryPairUsesNativeMultiplicationAndLiesInW() {
  RationalMatrix pairs=A.radicalProductRecoveryCertificate(),p=A.associatorRadicalProjector();assertEquals(16,pairs.rows());Set<Integer> seen=new HashSet<>();
  for(int k=0;k<pairs.rows();k++) {
   int c=pairs.get(k,0).numerator().intValueExact(),i=pairs.get(k,1).numerator().intValueExact(),j=pairs.get(k,2).numerator().intValueExact();seen.add(c);
   assertEquals(Rational.ONE,p.get(c,c));assertEquals(Rational.ZERO,p.get(i,i));assertEquals(Rational.ZERO,p.get(j,j));
   assertEquals(axis(c).scale(pairs.get(k,3)),axis(i).multiply(axis(j)));
  }assertEquals(16,seen.size());
 }
 @Test public void arbitraryNoncompactRadicalOperatorIsRecoveredNotOnlyCompactBasisElements() {
  RationalMatrix pairs=A.radicalProductRecoveryCertificate();Rational[][] x=new Rational[128][128];for(Rational[] row:x)Arrays.fill(row,Rational.ZERO);
  for(int a=0;a<16;a++)for(int b=0;b<16;b++)x[pairs.get(a,0).numerator().intValueExact()][pairs.get(b,0).numerator().intValueExact()]=Rational.of(3*a-2*b+1,7);
  RationalMatrix input=new RationalMatrix(x),out=A.radicalBinaryDefectRecovery(input);
  for(int b=0;b<16;b++)for(int r=0;r<128;r++)assertEquals(input.get(r,pairs.get(b,0).numerator().intValueExact()),out.get(r,b));
 }
 @Test public void mixedCompactDirectionsCannotCancelTheEntireBinaryDefect() {
  List<RationalMatrix> xs=A.compactRadicalOperators(false);RationalMatrix x=xs.get(0).add(xs.get(7).scale(Rational.of(3))).add(xs.get(23).scale(Rational.of(-5)));
  assertFalse(A.radicalBinaryDefectRecovery(x).isZero());assertTrue(A.radicalBinaryDefectRecovery(RationalMatrix.identity(128).scale(Rational.ZERO)).isZero());
 }
 @Test public void invalidShapeAndUnsupportedOperatorsAreRejected() {
  assertThrows(MathFailure.class,()->A.radicalBinaryDefectRecovery(RationalMatrix.identity(2)));
  assertThrows(MathFailure.class,()->A.radicalBinaryDefectRecovery(RationalMatrix.identity(128)));
 }
 @Test public void bothOperationsExecuteThroughOriginalTypedTwoTierFlow() {
  ConcreteMathematics m=new ConcreteMathematics();RationalMatrix x=A.compactRadicalOperators(true).get(3);
  assertEquals(A.radicalProductRecoveryCertificate(),m.flow(m.twoTierOperators,Collections.singletonList(A)).performAlgebraTransfer("radical-product-recovery-certificate").<RationalMatrix>collectAlgebraItems().get(0).getResult());
  assertEquals(A.radicalBinaryDefectRecovery(x),m.flow(m.twoTierOperators,Collections.singletonList(A)).performLeftProjectionOperation("radical-binary-defect-recovery",x).collectAlgebraItems().get(0).getResult());
 }
}
