package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;
public class CFSCyclicShellExactTest {
 @Test public void piecewiseCurveMatchesAllNativePairProductsOnBothBranches() {
  for(Rational q:Arrays.asList(Rational.of(1,2),Rational.of(3,4),Rational.of(157,200),Rational.of(4,5),Rational.of(13,16),Rational.ONE,Rational.of(2))) {
   FiniteCausalFermionSystem f=FiniteCausalFermionSystem.cyclicShellMeasure(Rational.ONE,Rational.ONE,q);RationalMatrix c=FiniteCausalFermionSystem.cyclicShellCurve(q);
   assertEquals(12,f.size());assertEquals(Rational.ONE,f.traceConstraintValue());assertEquals(c.get(0,1),f.action());assertEquals(c.get(0,2),f.boundednessFunctional());
   assertEquals(Rational.ZERO,f.hermitianBoundednessCertificate().get(0,13));
  }
 }
 @Test public void strictlyBetterActionOccursAtASmallerBoundThanThePreviousCheckpoint() {
  RationalMatrix c=FiniteCausalFermionSystem.cyclicShellCurve(Rational.of(157,200));
  assertEquals(Rational.of(399406799,2400000000L),c.get(0,1));assertEquals(Rational.of(1111063201,600000000),c.get(0,2));
  assertTrue(c.get(0,1).compareTo(Rational.of(1,6))<0);assertTrue(c.get(0,2).compareTo(Rational.of(100595,49152))<0);
  assertEquals(Rational.ZERO,c.get(0,5)); // Cross-pair causal action is retained, not silently set to zero.
 }
 @Test public void oldAllCrossPairsSpacelikeWitnessIsRecoveredAsOneFamilyMember() {
  FiniteCausalFermionSystem f=FiniteCausalFermionSystem.cyclicShellMeasure(Rational.ONE,Rational.ONE,Rational.of(13,16));
  assertEquals(Rational.of(233,1536),f.action());for(int i=0;i<12;i++)for(int j=0;j<12;j++)if(i!=j)assertEquals(Rational.ZERO,f.lagrangian(i,j));
 }
 @Test public void volumeAndSignedTraceScalingAreExactIncludingZeroTrace() {
  Rational q=Rational.of(4,5),base=FiniteCausalFermionSystem.cyclicShellCurve(q).get(0,1);
  for(Rational t:Arrays.asList(Rational.of(-2),Rational.ZERO,Rational.of(2))) {
   FiniteCausalFermionSystem f=FiniteCausalFermionSystem.cyclicShellMeasure(Rational.of(3),t,q);
   assertEquals(t,f.traceConstraintValue());assertEquals(base.multiply(t.pow(4)).divide(Rational.of(9)),f.action());
  }
 }
 @Test public void invalidParametersFailExplicitly() {
  assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.cyclicShellCurve(Rational.ZERO));
  assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.cyclicShellMeasure(Rational.ZERO,Rational.ONE,Rational.ONE));
 }
 @Test public void bothNewOperationsRunThroughTheNativeTypedEngine() {
  ConcreteMathematics m=new ConcreteMathematics();Rational q=Rational.of(157,200);
  RationalMatrix curve=m.flow(m.rationals,Collections.singletonList(q)).performAlgebraTransfer("CCDRFinitePath.cfs-cyclic-shell-curve").<RationalMatrix>collectAlgebraItems().get(0).getResult();
  assertEquals(FiniteCausalFermionSystem.cyclicShellCurve(q),curve);
  FiniteCausalFermionSystem f=m.flow(m.finiteVectors,Collections.singletonList(new RationalVector(Rational.ONE,Rational.ONE,q))).performAlgebraTransfer("CCDRFinitePath.cfs-cyclic-shell").<FiniteCausalFermionSystem>collectAlgebraItems().get(0).getResult();assertEquals(curve.get(0,1),f.action());
 }
}
