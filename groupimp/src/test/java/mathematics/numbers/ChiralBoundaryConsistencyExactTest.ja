package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.ComplexRationalMatrix;
import org.junit.Test;
import static org.junit.Assert.*;

/** Finite exact consistency controls, not physical CDT/CST/CFS maps or QCD/DP dynamics. */
public class ChiralBoundaryConsistencyExactTest {
 @Test public void reducingIsometricSpectralCodeCanDiscardAnomalyCancellation() {
  RationalMatrix v=new RationalMatrix(new Rational[][]{{Rational.ONE},{Rational.ZERO}}),t=new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ZERO},{Rational.ZERO,Rational.of(-1)}}),d=RationalMatrix.identity(2).scale(Rational.ZERO);
  assertEquals(RationalMatrix.identity(1),v.transpose().multiply(v));RationalMatrix tb=v.transpose().multiply(t).multiply(v);
  assertEquals(t.multiply(v),v.multiply(tb));assertTrue(d.multiply(v).isZero());assertEquals(Rational.ZERO,t.multiply(t).multiply(t).trace());assertEquals(Rational.ONE,tb.multiply(tb).multiply(tb).trace());
 }
 @Test public void traceSplittingRequiresDiscardedSectorAnomalyToVanish() {
  RationalMatrix t=new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.of(2),Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.of(-3)}});
  Rational full=t.multiply(t).multiply(t).trace();assertEquals(Rational.of(-18),full);assertEquals(full,Rational.ONE.add(Rational.of(8)).add(Rational.of(-27)));
 }
 @Test public void realEvenSpectralTracesDoNotSelectComplexMassPhase() {
  ComplexRationalMatrix z=new ComplexRationalMatrix(new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(3)},{Rational.of(3),Rational.ZERO}}),new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(4)},{Rational.of(-4),Rational.ZERO}}));
  ComplexRationalMatrix r=ComplexRationalMatrix.real(new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(5)},{Rational.of(5),Rational.ZERO}}));
  assertTrue(z.isHermitian());assertEquals(r.multiply(r),z.multiply(z));assertEquals(Rational.of(50),z.multiply(z).trace().real);assertEquals(Rational.of(1250),z.multiply(z).multiply(z).multiply(z).trace().real);assertNotEquals(z.get(0,1),r.get(0,1));
 }
 @Test public void nonnegativePairwiseCollapseRatesCanGiveNonPositiveSchurMultiplier() {
  Rational p=Rational.of(9,10),q=p.pow(9),det=Rational.ONE.add(p.pow(2).multiply(q).multiply(Rational.of(2))).subtract(p.pow(2).multiply(Rational.of(2))).subtract(q.pow(2));
  assertEquals(new Rational(new java.math.BigInteger("-142473443116999121"),new java.math.BigInteger("1000000000000000000")),det);assertTrue(det.signum()<0);
  RationalMatrix rates=new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ONE,Rational.of(9)},{Rational.ONE,Rational.ZERO,Rational.ONE},{Rational.of(9),Rational.ONE,Rational.ZERO}});mathematics.linear.RationalVector x=new mathematics.linear.RationalVector(Rational.ONE,Rational.of(-2),Rational.ONE);assertEquals(Rational.of(10),x.dot(rates.multiply(x)));
 }
 @Test public void positiveCommonDensityKernelHasConditionalNegativeDistanceRates() {
  Rational[] rho={Rational.of(-2),Rational.of(1),Rational.of(4)},x={Rational.ONE,Rational.of(-2),Rational.ONE};Rational lhs=Rational.ZERO,sum=Rational.ZERO;
  for(int i=0;i<3;i++){sum=sum.add(x[i].multiply(rho[i]));for(int j=0;j<3;j++)lhs=lhs.add(x[i].multiply(x[j]).multiply(rho[i].subtract(rho[j]).pow(2)));}
  assertEquals(sum.pow(2).multiply(Rational.of(-2)),lhs);assertTrue(lhs.signum()<=0);
 }
}
