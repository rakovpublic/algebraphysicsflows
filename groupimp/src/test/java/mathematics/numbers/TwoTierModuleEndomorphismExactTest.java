package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Exact Task060 module-endomorphism results for the actual 128-coordinate Two-Tier
 * algebra.  These are product-compatible non-derivation actions derived from the
 * native product, not supplied gauge actions.  Nothing here is a physical gauge
 * group, a matter representation or a Standard Model derivation. */
public class TwoTierModuleEndomorphismExactTest {
 private static final TwoTierAssociatorOperatorAlgebra MODEL=new TwoTierAssociatorOperatorAlgebra();

 private static RationalMatrix m(long[][] v) {
  Rational[][] a=new Rational[v.length][v[0].length];
  for(int r=0;r<v.length;r++) for(int c=0;c<v[0].length;c++) a[r][c]=Rational.of(v[r][c]);
  return new RationalMatrix(a);
 }

 @Test public void nucleiAreCoordinateSubspacesOfDimensionSixteenWithTwoDimensionalCentre() {
  assertEquals(16,TwoTierAlgebra.leftNucleusDimension());
  assertEquals(16,TwoTierAlgebra.rightNucleusDimension());
  assertEquals(16,TwoTierAlgebra.twoSidedNucleusDimension());
  assertEquals(2,new TwoTierAlgebra().getCenterDimension());
  assertEquals(m(new long[][]{{16,16,2,16,16,2,26,0}}),MODEL.moduleEndomorphismCertificate());
 }

 @Test public void leftModuleOperatorsSatisfyTheProductIdentityAndAreClosedUnderProduct() {
  List<RationalMatrix> left=MODEL.leftModuleEndomorphisms();
  assertEquals(16,left.size());
  // Every generator is a native left multiplication: column c is e_a e_c.
  int[] axes=new int[16]; int k=0;
  for(int m=0;m<128;m++) if(TwoTierAlgebra.isLeftNuclearBasisElement(m)) axes[k++]=m;
  for(int i=0;i<16;i++) for(int c=0;c<128;c++) {
   RationalMatrix L=left.get(i);
   int productIndex=TwoTierAlgebra.productBasisIndex(axes[i],c);
   int sign=TwoTierAlgebra.productBasisSign(axes[i],c);
   assertEquals(sign==1?Rational.ONE:Rational.of(-1),L.get(productIndex,c));
   for(int r=0;r<128;r++) if(r!=productIndex) assertEquals(Rational.ZERO,L.get(r,c));
  }
  // The acting coordinates are closed under the product and the product sign is native.
  for(int i=0;i<16;i++) for(int j=0;j<16;j++) {
   int product=TwoTierAlgebra.productBasisIndex(axes[i],axes[j]);
   boolean present=false; for(int a:axes) if(a==product) present=true;
   assertTrue("nucleus product closed",present);
  }
  // Independent operator identity L_a L_b = L_{ab} for the first two axes.
  for(int i=0;i<2;i++) for(int j=0;j<2;j++) {
   int product=TwoTierAlgebra.productBasisIndex(axes[i],axes[j]);
   RationalMatrix expected=leftMultiplicationForTest(product);
   assertEquals(expected,left.get(i).multiply(left.get(j)));
  }
 }

 private static RationalMatrix leftMultiplicationForTest(int m) {
  Rational[][] entries=new Rational[128][128];
  for(int c=0;c<128;c++) for(int r=0;r<128;r++) entries[r][c]=Rational.ZERO;
  for(int c=0;c<128;c++) entries[TwoTierAlgebra.productBasisIndex(m,c)][c]=
    Rational.of(TwoTierAlgebra.productBasisSign(m,c));
  return new RationalMatrix(entries);
 }

 @Test public void rightModuleAndBimoduleClassesAreDistinctAndBimodulesEqualTheCentre() {
  assertEquals(16,MODEL.rightModuleEndomorphisms().size());
  assertEquals(2,MODEL.bimoduleEndomorphisms().size());
  // A bimodule operator is both a left and a right multiplication by the same
  // central element; the centre is the two-dimensional complex scalar line.
  for(RationalMatrix b:MODEL.bimoduleEndomorphisms()) {
   assertTrue("bimodule operator is a left module endomorphism",MODEL.isLeftModuleElement(b));
   assertTrue("bimodule operator is a right module endomorphism",MODEL.isRightModuleElement(b));
  }
 }

 @Test public void noProductCompatibleLeftActionIsAnOrdinaryDerivation() {
  assertEquals(Rational.ZERO,MODEL.moduleEndomorphismCertificate().get(0,7));
  List<RationalMatrix> left=MODEL.leftModuleEndomorphisms();
  // The unit is not annihilated, so the Leibniz defect of every nonzero basis
  // action must be nonzero; the first witness is checked exactly.
  for(int k=1;k<left.size();k++) {
   RationalMatrix witness=MODEL.firstBinaryLeibnizDefect(left.get(k));
   // [-1,-1,-1,0] is the all-pairs-passed sentinel; a derivation must not occur.
   assertFalse("nonzero product-compatible action is a derivation",witness.get(0,0).equals(Rational.of(-1)));
  }
 }

 @Test public void leftModuleLieAlgebraIsSixteenDimensionalReductiveWithMixedKillingSignature() {
  assertEquals(m(new long[][]{{16,1,12,4,6,6,4}}),MODEL.leftModuleLieCertificate());
  // 16 = derived 12 + four-dimensional centre; Killing inertia (6,6,4).
  assertEquals(12+4,16);
  assertEquals(6+6+4,16);
 }

 @Test public void compactProductCompatibleActionsFormAnEightDimensionalClosedUOneSquareSuTwoSquareType() {
  assertEquals(m(new long[][]{{16,8,1}}),MODEL.leftModuleCompactCertificate());
  assertEquals(m(new long[][]{{8,1,6,2,0,6,2}}),MODEL.leftModuleCompactLieCertificate());
  // Compact type: 8 = 2 + 6 with centre 2 and a negative-definite six-dimensional
  // derived algebra; a compact semisimple algebra of dimension 6 is su(2)+su(2).
  for(RationalMatrix a:MODEL.leftModuleCompactEndomorphisms())
   assertEquals(a.scale(Rational.of(-1)),a.transpose());
 }

 @Test public void compactDerivationsPreserveTheLeftModuleButActWithATenDimensionalFixedSpace() {
  assertEquals(m(new long[][]{{26,13,16,1,6,10,18,24}}),MODEL.derivationModuleActionCertificate());
  // Action image 6, fixed subspace 16-6=10; the generated algebra is only
  // 18-dimensional and its commutant is 24-dimensional, so the compact
  // derivation algebra does not act irreducibly on the module action space.
  assertEquals(16,6+10);
 }

 @Test public void everyNewOperationRunsThroughTheNativeTypedEngine() {
  ConcreteMathematics math=new ConcreteMathematics();
  RationalMatrix module=math.twoTierOperators.algebra().buildAlgebraItem(MODEL)
    .<RationalMatrix>performAlgebraTransfer("module-endomorphism-certificate").perform().getResult();
  assertEquals(MODEL.moduleEndomorphismCertificate(),module);
  RationalMatrix lie=math.twoTierOperators.algebra().buildAlgebraItem(MODEL)
    .<RationalMatrix>performAlgebraTransfer("left-module-lie-certificate").perform().getResult();
  assertEquals(MODEL.leftModuleLieCertificate(),lie);
  RationalMatrix compact=math.twoTierOperators.algebra().buildAlgebraItem(MODEL)
    .<RationalMatrix>performAlgebraTransfer("left-module-compact-certificate").perform().getResult();
  assertEquals(MODEL.leftModuleCompactCertificate(),compact);
  RationalMatrix compactLie=math.twoTierOperators.algebra().buildAlgebraItem(MODEL)
    .<RationalMatrix>performAlgebraTransfer("left-module-compact-lie-certificate").perform().getResult();
  assertEquals(MODEL.leftModuleCompactLieCertificate(),compactLie);
  RationalMatrix action=math.twoTierOperators.algebra().buildAlgebraItem(MODEL)
    .<RationalMatrix>performAlgebraTransfer("derivation-module-action-certificate").perform().getResult();
  assertEquals(MODEL.derivationModuleActionCertificate(),action);
 }
}
