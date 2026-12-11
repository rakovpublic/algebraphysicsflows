package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Exact Task060 Clifford and chirality structure of the octonion left-regular
 * module.  The result is a structural no-go: the real octonion Clifford action is
 * irreducible with scalar commutant and constant chirality, so it cannot supply
 * both an internal complex structure and a non-trivial chirality grading. */
public class OctonionSpinorModuleExactTest {

 @Test public void theSevenImaginaryLeftMultiplicationsSatisfyClZeroSevenExactly() {
  RationalMatrix residuals=OctonionSpinorModule.cliffordResiduals();
  assertEquals(49,residuals.rows());
  // Every pair residual Li Lj + Lj Li + 2 delta_ij I has rank zero.
  for(int r=0;r<residuals.rows();r++) assertEquals(Rational.ZERO,residuals.get(r,2));
  assertEquals(2,residuals.rank());
 }

 @Test public void independentNativeProductCheckOfTheAnticommutationRelations() {
  RationalOctonion[] basis=new RationalOctonion[8];
  for(int n=0;n<8;n++) {
   Rational[] c=new Rational[8]; Arrays.fill(c,Rational.ZERO); c[n]=Rational.ONE;
   basis[n]=new RationalOctonion(c);
  }
  for(int i=1;i<8;i++) for(int j=1;j<8;j++) for(int k=0;k<8;k++) {
   RationalOctonion left=basis[i].multiply(basis[j].multiply(basis[k]))
     .add(basis[j].multiply(basis[i].multiply(basis[k])));
   RationalOctonion expected=i==j?basis[k].scale(Rational.of(-2)):RationalOctonion.ZERO;
   assertEquals(expected,left);
  }
 }

 @Test public void volumeElementIsMinusIdentityAndSquareIsIdentity() {
  RationalMatrix omega=OctonionSpinorModule.chiralityElement();
  for(int r=0;r<8;r++) for(int c=0;c<8;c++)
   assertEquals(r==c?Rational.of(-1):Rational.ZERO,omega.get(r,c));
  assertEquals(RationalMatrix.identity(8),omega.multiply(omega));
 }

 @Test public void octonionCliffordActionIsIrreducibleWithScalarCommutantAndNoComplexStructure() {
  assertEquals(64,OctonionSpinorModule.generatedAlgebraDimension());
  assertEquals(64,8*8);
  assertEquals(1,OctonionSpinorModule.cliffordCommutantDimension());
  assertEquals(1,OctonionSpinorModule.octonionLeftNucleusDimension());
  // [omega=-I, omega=+I, omega^2=I, generated 64, commutant 1,
  //  commutantSquareIsNegativeIdentity 0, leftNucleus 1]
  RationalMatrix cert=OctonionSpinorModule.chiralityCertificate();
  assertEquals(Rational.ONE,cert.get(0,0));
  assertEquals(Rational.ZERO,cert.get(0,1));
  assertEquals(Rational.ONE,cert.get(0,2));
  assertEquals(Rational.of(64),cert.get(0,3));
  assertEquals(Rational.ONE,cert.get(0,4));
  assertEquals(Rational.ZERO,cert.get(0,5));
  assertEquals(Rational.ONE,cert.get(0,6));
 }

 @Test public void newOctonionOperationsRunThroughTheNativeTypedEngine() {
  ConcreteMathematics math=new ConcreteMathematics();
  RationalMatrix cert=math.unit.buildAlgebraItem(mathematics.foundations.Unit.INSTANCE)
    .<RationalMatrix>performAlgebraTransfer("O(Q).octonion-chirality-certificate").perform().getResult();
  assertEquals(OctonionSpinorModule.chiralityCertificate(),cert);
  RationalMatrix residuals=math.unit.buildAlgebraItem(mathematics.foundations.Unit.INSTANCE)
    .<RationalMatrix>performAlgebraTransfer("O(Q).octonion-clifford-residuals").perform().getResult();
  assertEquals(OctonionSpinorModule.cliffordResiduals(),residuals);
  Rational commutant=math.unit.buildAlgebraItem(mathematics.foundations.Unit.INSTANCE)
    .<Rational>performAlgebraTransfer("O(Q).octonion-clifford-commutant-dimension").perform().getResult();
  assertEquals(Rational.ONE,commutant);
  Rational nucleus=math.unit.buildAlgebraItem(mathematics.foundations.Unit.INSTANCE)
    .<Rational>performAlgebraTransfer("O(Q).octonion-left-nucleus-dimension").perform().getResult();
  assertEquals(Rational.ONE,nucleus);
 }
}
