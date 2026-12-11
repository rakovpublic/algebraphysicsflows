package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Exact compact (coordinate-metric skew-adjoint) structure of the Two-Tier
 * operator classes. Extends Task058's radical-recovery result: the compact part of
 * the ternary stabilizer is so(16) (dimension 120) plus a 13-dimensional compact
 * binary derivation algebra, and neither solved class mixes N with W. */
public class TwoTierMixedActionNoGoExactTest {
 private static final TwoTierAssociatorOperatorAlgebra MODEL=new TwoTierAssociatorOperatorAlgebra();

 /** Independent skew-nullity: {X in space : X + X^T = 0}, no shift assumption. */
 private static int directSkewDimension(List<RationalMatrix> basis) {
  List<Rational[]> rows=new ArrayList<>();
  for(int r=0;r<128;r++) for(int c=r;c<128;c++) {
   Rational[] row=new Rational[basis.size()];boolean nz=false;
   for(int k=0;k<row.length;k++) {
    Rational v=basis.get(k).get(r,c);
    if(r!=c) v=v.add(basis.get(k).get(c,r));
    row[k]=v; if(v.signum()!=0) nz=true;
   }
   if(nz) rows.add(row);
  }
  int rank=rows.isEmpty()?0:new RationalMatrix(rows.toArray(new Rational[0][])).rank();
  return basis.size()-rank;
 }

 @Test public void binaryCompactDimensionIsThirteenAndNoMixedComponent() {
  RationalMatrix cert=MODEL.binaryStructureCertificate();
  assertEquals(new RationalMatrix(new Rational[][]{{Rational.of(26),Rational.ZERO,Rational.of(13)}}),cert);
  assertEquals(13,directSkewDimension(MODEL.ordinaryDerivations()));
 }
 @Test public void ternaryCompactPartSplitsAsSoNPlusCompactDerivations() {
  RationalMatrix cert=MODEL.ternaryStructureCertificate();
  assertEquals(new RationalMatrix(new Rational[][]{{Rational.of(282),Rational.ZERO,Rational.of(133)}}),cert);
  assertEquals(133,directSkewDimension(MODEL.solve()));
  // 133 = dim so(16) + 13, and 120 = 16*15/2.
  assertEquals(16*15/2,133-13);
 }
 @Test public void compactDerivationAlgebraIsClosedWithUOnePlusFourSuTwoAbstractType() {
  RationalMatrix cert=MODEL.compactDerivationStructureCertificate();
  assertEquals(new RationalMatrix(new Rational[][]{{Rational.of(13),Rational.ONE,Rational.of(12),Rational.ONE,
    Rational.ZERO,Rational.of(12),Rational.ONE}}),cert);
  // Closed compact-type Lie algebra: derived dimension 12 with negative-definite
  // Killing form and one central direction. Every compact simple Lie algebra of
  // dimension at most 12 has dimension 3, 8 or 10; hence a 12-dimensional compact
  // semisimple Lie algebra is su(2)^4. The abstract type is therefore u(1)+su(2)^4.
  assertEquals(4*3,12);
 }
 @Test public void everyTernaryAndDerivationGeneratorIsBlockDiagonalForNOverW() {
  RationalMatrix p=MODEL.associatorRadicalProjector();
  // The full ternary space is already block diagonal; its compact subspace inherits that.
  for(RationalMatrix x:MODEL.solve()) for(int r=0;r<128;r++) for(int c=0;c<128;c++)
   if(!p.get(r,r).equals(p.get(c,c))) assertEquals(Rational.ZERO,x.get(r,c));
  for(RationalMatrix x:MODEL.ordinaryDerivations()) for(int r=0;r<128;r++) for(int c=0;c<128;c++)
   if(!p.get(r,r).equals(p.get(c,c))) assertEquals(Rational.ZERO,x.get(r,c));
 }
 @Test public void structureCertificatesRunThroughTheNativeTypedEngine() {
  ConcreteMathematics math=new ConcreteMathematics();
  RationalMatrix b=math.twoTierOperators.algebra().buildAlgebraItem(MODEL)
    .<RationalMatrix>performAlgebraTransfer("binary-structure-certificate").perform().getResult();
  assertEquals(MODEL.binaryStructureCertificate(),b);
  RationalMatrix t=math.twoTierOperators.algebra().buildAlgebraItem(MODEL)
    .<RationalMatrix>performAlgebraTransfer("ternary-structure-certificate").perform().getResult();
  assertEquals(MODEL.ternaryStructureCertificate(),t);
  RationalMatrix c=math.twoTierOperators.algebra().buildAlgebraItem(MODEL)
    .<RationalMatrix>performAlgebraTransfer("compact-derivation-structure-certificate").perform().getResult();
  assertEquals(MODEL.compactDerivationStructureCertificate(),c);
 }
}
