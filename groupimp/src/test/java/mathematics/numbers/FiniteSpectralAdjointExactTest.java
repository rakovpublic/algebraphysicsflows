package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;
public class FiniteSpectralAdjointExactTest {
 @Test public void legacyHiggsDirectionIsSkewNotSelfAdjoint() {
  FiniteDiracSpectralAction f=FiniteDiracSpectralAction.model();RationalMatrix h=f.higgsDirection(),d=f.dirac(),i=RationalMatrix.identity(128);
  assertEquals(d,d.transpose());assertEquals(h.scale(Rational.of(-1)),h.transpose());assertEquals(i.scale(Rational.of(-1)),h.multiply(h));assertTrue(d.multiply(h).add(h.multiply(d)).isZero());
 }
 @Test public void exactAdjointDefectExcludesEveryNonzeroRealFluctuation() {
  FiniteSpectralActionAudit a=FiniteSpectralActionAudit.model();
  for(Rational p:Arrays.asList(Rational.ZERO,Rational.ONE,Rational.of(-1),Rational.of(2,3)))assertEquals(Rational.of(512).multiply(p.pow(2)),a.fluctuationSelfAdjointDefect(p));
 }
 @Test public void negativeQuadraticAndNilpotencyHaveTheSameNonHermitianOrigin() {
  FiniteDiracSpectralAction f=FiniteDiracSpectralAction.model();assertEquals(Rational.of(-256),f.quadraticNumerator());assertEquals(Rational.of(128),f.quarticNumerator());
  RationalMatrix a=f.fluctuated(Rational.ONE);assertFalse(a.isZero());assertTrue(a.multiply(a).isZero());assertFalse(a.equals(a.transpose()));
  for(Rational p:Arrays.asList(Rational.ZERO,Rational.of(1,2),Rational.of(2)))assertEquals(RationalMatrix.identity(128).scale(Rational.ONE.subtract(p.pow(2))),f.fluctuated(p).multiply(f.fluctuated(p)));
 }
 @Test public void nativeRegisteredDefectRunsInOriginalTypedFlow() {
  ConcreteMathematics m=new ConcreteMathematics();Rational p=Rational.of(2,3);
  assertEquals(Rational.of(2048,9),m.flow(m.rationals,Collections.singletonList(p)).performOneOperandOperation("CCDRFinitePath.finite-dirac-fluctuation-adjoint-defect").collectAlgebraItems().get(0).getResult());
 }
}
