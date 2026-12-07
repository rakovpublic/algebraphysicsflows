package mathematics.numbers;
import mathematics.linear.RationalMatrix;
import algebra.concrete.ConcreteMathematics;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Conditional C+C model; not a CCDR-selected finite algebra or SM Higgs. */
public class SelfAdjointTwoPointSpectralExactTest {
 static RationalComplex z(long r,long i){return new RationalComplex(Rational.of(r),Rational.of(i));}
 @Test public void realEvenFirstOrderSpectralDataAndPositiveQuarticAreExact(){
  for(RationalComplex h:Arrays.asList(z(0,0),z(1,0),z(2,3),new RationalComplex(Rational.of(2,3),Rational.of(-4,5)))) {
   RationalMatrix c=FiniteDiracSpectralAction.twoPointSpectralCertificate(h);
   Rational norm=h.real.pow(2).add(h.imaginary.pow(2));
   assertEquals(Rational.of(8),c.get(0,0));
   assertEquals(Rational.ZERO,c.get(0,1));assertEquals(Rational.ZERO,c.get(0,2));
   for(int j=3;j<=5;j++)assertEquals(Rational.ONE,c.get(0,j));
   assertEquals(norm.multiply(Rational.of(16)),c.get(0,6));
   assertEquals(norm.pow(2).multiply(Rational.of(64)),c.get(0,7));
  }
  RationalMatrix j=FiniteDiracSpectralAction.twoPointRealStructure(),g=FiniteDiracSpectralAction.twoPointGrading();
  assertEquals(RationalMatrix.identity(8),j.multiply(j));assertEquals(RationalMatrix.identity(8),g.multiply(g));assertEquals(j.multiply(g),g.multiply(j));
 }
 @Test public void arbitraryComplexLinkIsActuallyAnInnerFluctuation(){
  RationalMatrix d0=FiniteDiracSpectralAction.twoPointDirac(z(1,0));
  RationalMatrix p=FiniteDiracSpectralAction.twoPointRepresentation(z(1,0),z(0,0));
  for(RationalComplex h:Arrays.asList(z(0,0),z(2,3),z(-1,2))) {
   // A=pi(-(conj(h)-1), h-1)[D0,p] is self-adjoint.
   RationalComplex c1=new RationalComplex(Rational.ONE.subtract(h.real),h.imaginary);
   RationalComplex c2=new RationalComplex(h.real.subtract(Rational.ONE),h.imaginary);
   RationalMatrix a=FiniteDiracSpectralAction.twoPointRepresentation(c1,c2).multiply(FiniteDiracSpectralAction.commutator(d0,p));
   assertEquals(a,a.transpose());RationalMatrix j=FiniteDiracSpectralAction.twoPointRealStructure();
   assertEquals(FiniteDiracSpectralAction.twoPointDirac(h),d0.add(a).add(j.multiply(a).multiply(j)));
  }
 }
 @Test public void unitaryGaugeCovarianceActsOnLinkNotByRequiringFixedD(){
  RationalMatrix j=FiniteDiracSpectralAction.twoPointRealStructure();
  RationalMatrix u=FiniteDiracSpectralAction.twoPointRepresentation(z(0,1),z(1,0));
  RationalMatrix gauge=u.multiply(j).multiply(u).multiply(j);
  RationalMatrix d=FiniteDiracSpectralAction.twoPointDirac(z(2,3));
  // h -> u_1 h conjugate(u_0) = -i h, for left label 0 -> 1.
  assertEquals(FiniteDiracSpectralAction.twoPointDirac(z(3,-2)),gauge.multiply(d).multiply(gauge.transpose()));
 }
 @Test public void nativeDispatchProducesTheConditionalModelNotTheLegacyAnsatz(){
  ConcreteMathematics m=new ConcreteMathematics();RationalComplex h=z(2,3);
  RationalMatrix actual=m.flow(m.complexRationals,Collections.singletonList(h)).performAlgebraTransfer("CCDRFinitePath.conditional-two-point-spectral-certificate").<RationalMatrix>collectAlgebraItems().get(0).getResult();
  assertEquals(FiniteDiracSpectralAction.twoPointSpectralCertificate(h),actual);
 }
}
