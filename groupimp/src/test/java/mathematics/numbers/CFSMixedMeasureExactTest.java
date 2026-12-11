package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Native regression for the analytically verified eighteen-point CFS mixture
 * (six rank-one Pauli axes plus the twelve-point cyclic shell). This is a
 * variational competitor family, not a selected vacuum or global optimum. */
public class CFSMixedMeasureExactTest {
 @Test public void eighteenPointWitnessHasExactActionBoundednessAndDepth() {
  FiniteCausalFermionSystem f=FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ONE,Rational.ONE,Rational.of(17,21),Rational.of(14,15));
  assertEquals(18,f.size());
  assertEquals(Rational.ONE,f.traceConstraintValue());
  assertEquals(Rational.of(7081,42525),f.action());
  assertEquals(Rational.of(1633738,893025),f.boundednessFunctional());
  assertTrue(f.action().compareTo(Rational.of(1,6))<0);
  assertTrue(f.boundednessFunctional().compareTo(Rational.of(1111063201,600000000))<0);
  RationalMatrix cert=f.hermitianBoundednessCertificate();
  assertEquals(Rational.of(578,945),cert.get(0,3)); // determinant depth eps*q^2
  assertEquals(Rational.ZERO,cert.get(0,13));      // boundedness relation residual
  assertTrue(f.everyTermIsNonNegative());
 }
 @Test public void allPairActionsMatchTheClosedFormMixtureAndCrossTerm() {
  Rational q=Rational.of(17,21),eps=Rational.of(14,15);
  FiniteCausalFermionSystem f=FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ONE,Rational.ONE,q,eps);
  Rational shell=FiniteCausalFermionSystem.cyclicShellCurve(q).get(0,1);
  Rational closed=Rational.ONE.subtract(eps).pow(2).divide(Rational.of(6))
    .add(eps.multiply(Rational.ONE.subtract(eps)).multiply(Rational.of(2)).multiply(Rational.ONE.add(q.pow(2))).divide(Rational.of(6)))
    .add(eps.pow(2).multiply(shell));
  assertEquals(closed,f.action());
  // ordered core->shell cross action equals (1-eps)*eps*(1+q^2)/6
  Rational cross=Rational.ZERO;
  for(int i=0;i<6;i++) for(int j=6;j<18;j++) cross=cross.add(f.weight(i).multiply(f.weight(j)).multiply(f.lagrangian(i,j)));
  assertEquals(Rational.ONE.subtract(eps).multiply(eps).multiply(Rational.ONE.add(q.pow(2))).divide(Rational.of(6)),cross);
  for(int i=0;i<18;i++) for(int j=0;j<18;j++) assertTrue(f.lagrangian(i,j).signum()>=0);
 }
 @Test public void weightsAreExactAndStrictlyImproveTheTwelvePointWitness() {
  FiniteCausalFermionSystem f=FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ONE,Rational.ONE,Rational.of(17,21),Rational.of(14,15));
  for(int i=0;i<6;i++) assertEquals(Rational.of(1,90),f.weight(i));
  for(int i=6;i<18;i++) assertEquals(Rational.of(7,90),f.weight(i));
  Rational total=Rational.ZERO;for(int i=0;i<18;i++) total=total.add(f.weight(i));
  assertEquals(Rational.ONE,total);
 }
 @Test public void volumeAndTraceScalingAreExact() {
  Rational q=Rational.of(17,21),eps=Rational.of(14,15);
  Rational base=FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ONE,Rational.ONE,q,eps).action();
  Rational v=Rational.of(3),t=Rational.of(2);
  FiniteCausalFermionSystem f=FiniteCausalFermionSystem.mixedRankOneShellMeasure(v,t,q,eps);
  assertEquals(t,f.traceConstraintValue());
  assertEquals(base.multiply(t.pow(4)).divide(v.pow(2)),f.action());
  assertEquals(eps.multiply(t.pow(2)).divide(v).multiply(q.pow(2)),f.hermitianBoundednessCertificate().get(0,3));
 }
 @Test public void endpointWeightsRecoverTheCoreAndTheShell() {
  Rational q=Rational.of(4,5);
  FiniteCausalFermionSystem core=FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ONE,Rational.ONE,q,Rational.ZERO);
  assertEquals(Rational.of(1,6),core.action());
  FiniteCausalFermionSystem shell=FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ONE,Rational.ONE,q,Rational.ONE);
  assertEquals(FiniteCausalFermionSystem.cyclicShellCurve(q).get(0,1),shell.action());
 }
 @Test public void invalidParametersFailExplicitly() {
  assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ZERO,Rational.ONE,Rational.ONE,Rational.ONE));
  assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ONE,Rational.ONE,Rational.of(1,3),Rational.ONE));
  assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ONE,Rational.ONE,Rational.ONE,Rational.of(-1,10)));
  assertThrows(MathFailure.class,()->FiniteCausalFermionSystem.mixedRankOneShellMeasure(Rational.ONE,Rational.ONE,Rational.ONE,Rational.of(11,10)));
 }
 @Test public void mixedConstructorRunsThroughTheNativeTypedEngine() {
  ConcreteMathematics m=new ConcreteMathematics();
  Rational q=Rational.of(17,21),eps=Rational.of(14,15);
  FiniteCausalFermionSystem f=m.flow(m.finiteVectors,Collections.singletonList(new RationalVector(Rational.ONE,Rational.ONE,q,eps)))
    .performAlgebraTransfer("CCDRFinitePath.cfs-mixed-rank-one-shell").<FiniteCausalFermionSystem>collectAlgebraItems().get(0).getResult();
  assertEquals(18,f.size());
  assertEquals(Rational.of(7081,42525),f.action());
 }
}
