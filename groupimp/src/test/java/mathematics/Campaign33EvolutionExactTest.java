package mathematics;

import mathematics.analytic.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign33NativeTestSupport.*;

/** F2/F3: closed-form exp(-itH), certified evaluation against double-precision cos/sin, Magnus versus Dyson. */
public class Campaign33EvolutionExactTest {
    static double d(Rational x){ return x.numerator().doubleValue()/x.denominator().doubleValue(); }
    @Test public void pauliXClosedFormSatisfiesSchrodingerAndGroupLaw(){
        SymbolicOperatorExponential e=SymbolicOperatorExponential.of(matrix(new long[][]{{0,1},{1,0}}));
        assertEquals(TruthValue.TRUE,e.verifySchrodinger()); assertEquals(TruthValue.TRUE,e.verifyGroupLaw()); assertEquals(TruthValue.TRUE,e.unitary());
        assertEquals(RationalMatrix.identity(2),e.atZero()); assertEquals(1,e.nilpotencyIndex()); assertEquals(2,e.frequencyCount());
        // oracle: exp(-i t X) = cos t I - i sin t X
        Rational t=r(1,2); Object[] c=SymbolicOperatorExponential.certifiedEvaluation(e.hamiltonian(),t,30); ComplexRationalMatrix u=(ComplexRationalMatrix)c[0]; double err=d(((Evidence)c[1]).errorBound());
        assertTrue(err<1e-20);
        assertEquals(Math.cos(0.5),d(u.realPart().get(0,0)),1e-15); assertEquals(-Math.sin(0.5),d(u.imaginaryPart().get(0,1)),1e-15); assertEquals(0.0,d(u.realPart().get(0,1)),1e-15);
    }
    @Test public void nilpotentAndIrreducibleCubicHamiltonians(){
        SymbolicOperatorExponential n=SymbolicOperatorExponential.of(matrix(new long[][]{{0,1},{0,0}}));
        assertEquals(2,n.nilpotencyIndex()); assertEquals(TruthValue.TRUE,n.verifySchrodinger()); assertEquals(TruthValue.FALSE,n.unitary());
        // companion matrix of x^3 - x - 1 (irreducible over Q): three conjugate frequencies in one cubic field
        SymbolicOperatorExponential c=SymbolicOperatorExponential.of(matrix(new long[][]{{0,0,1},{1,0,1},{0,1,0}}));
        assertEquals(3,c.frequencyCount()); assertEquals(1,c.terms().size()); assertEquals(3,c.terms().get(0).field.degree());
        assertEquals(RationalMatrix.identity(3),c.atZero()); assertEquals(TruthValue.TRUE,c.verifySchrodinger()); assertEquals(TruthValue.TRUE,c.verifyGroupLaw());
        // formal series coefficient of t^2 is (-iH)^2/2 = -H^2/2 (real part)
        List<ComplexRationalMatrix> f=SymbolicOperatorExponential.formalSeries(matrix(new long[][]{{0,1},{1,0}}),3);
        assertEquals(RationalMatrix.identity(2).scale(r(-1,2)),f.get(2).realPart());
    }
    @Test public void magnusAgreesWithDysonAndHasTheExpectedCommutatorTerm(){
        RationalMatrix H0=matrix(new long[][]{{1,0},{0,-1}}),H1=matrix(new long[][]{{0,1},{1,0}});
        TimeDependentEvolution ev=new TimeDependentEvolution(Arrays.asList(H0,H1));
        assertEquals(TruthValue.TRUE,ev.verifyMagnusAgainstDyson());
        // M_1 = H0 t + H1 t^2/2; M_2 t^3-coefficient = -[H0,H1]/12
        List<RationalMatrix> m1=ev.magnusTerm(1); assertEquals(H0,m1.get(1)); assertEquals(H1.scale(r(1,2)),m1.get(2));
        RationalMatrix comm=H0.multiply(H1).subtract(H1.multiply(H0)); assertEquals(comm.scale(r(-1,12)),ev.magnusTerm(2).get(3));
        assertEquals(MathStatus.CERTIFIED_WITH_HYPOTHESES,ev.magnusConvergence(r(1,10)).status());
        assertNotEquals(MathStatus.CERTIFIED_WITH_HYPOTHESES,ev.magnusConvergence(q(5)).status());
        // Dyson at t=1/10, order 8, encloses the constant-H limit check: H1=0 reduces to diagonal phases
        TimeDependentEvolution diag=new TimeDependentEvolution(Collections.singletonList(H0)); ComplexRationalMatrix u=(ComplexRationalMatrix)diag.certifiedDyson(r(1,10),8)[0];
        assertEquals(Math.cos(0.1),d(u.realPart().get(0,0)),1e-9); assertEquals(-Math.sin(0.1),d(u.imaginaryPart().get(0,0)),1e-9);
    }
}
