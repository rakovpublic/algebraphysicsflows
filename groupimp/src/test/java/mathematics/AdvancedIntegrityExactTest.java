package mathematics;
import algebra.concrete.*;
import mathematics.linear.*;
import mathematics.calculus.*;
import mathematics.numbers.*;
import mathematics.structures.*;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.io.*;
import java.math.BigInteger;
import java.util.*;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;

public class AdvancedIntegrityExactTest {
    @Test public void zeroElementsStillRetainTheirMathematicalDomains() {
        ConcreteMathematics m=new ConcreteMathematics();
        PolynomialBV zero1=new PolynomialBV(PolynomialDifferentialForm.zero(1)),zero2=new PolynomialBV(PolynomialDifferentialForm.zero(2));
        assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,assertThrows(MathFailure.class,()->run(m,m.bv,"antibracket",zero1,zero2)).kind());
        // Checking only E12 against J E12^T J^-1=E12 would incorrectly pass order zero.
        // Its generated *-algebra also contains E21, and [E12,E21] is nonzero.
        RationalOperator nilpotent=new RationalOperator(matrix(new long[][]{{0,1},{0,0}}));
        FiniteRealSpectralTriple nonStarClosedInput=new FiniteRealSpectralTriple(Collections.singletonList(nilpotent),new RationalOperator(matrix(new long[][]{{0,0},{0,0}})),null);
        assertEquals(false,run(m,m.operators,"real-J-first-order",nonStarClosedInput,new RationalOperator(matrix(new long[][]{{0,1},{1,0}}))));
        assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,assertThrows(MathFailure.class,()->run(m,m.groupHopf,"multiply",cyclic(2),cyclic(3))).kind());
        assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,assertThrows(MathFailure.class,()->run(m,m.superMatrices,"add",new RationalSuperMatrix(1,RationalMatrix.identity(2)),new RationalSuperMatrix(0,RationalMatrix.identity(2)))).kind());
    }
    @Test public void contextsAreImmutableAndResourceFailuresPrecedeOversizedConstruction() {
        int[][] table={{0,1},{1,0}}; FiniteGroupHopf h=new FiniteGroupHopf(table,false,v(1,0)); table[1][1]=1;
        assertEquals(h.unit(),h.basis(1).multiply(h.basis(1)));
        FiniteHochschildChain top=new FiniteHochschildChain(h,4,v(1,0)); ConcreteMathematics m=new ConcreteMathematics();
        assertEquals(MathFailure.Kind.IMPLEMENTATION_FAILURE,assertThrows(MathFailure.class,()->run(m,m.hochschild,"connes-B",top,null)).kind());
        int[] degrees={-1}; BoundedAInfinity a=new BoundedAInfinity(degrees,Arrays.asList(new RationalTensor(new int[]{1,1},q(0)),ones(1,1,1))); degrees[0]=0;
        assertTrue(a.verify()); assertThrows(UnsupportedOperationException.class,()->a.operations().clear());
    }
    @Test public void crossCategoryFlowsUseRealResultCarriersAndExistingSpectralAlgorithms() {
        ConcreteMathematics m=new ConcreteMathematics();
        List<String> spectrum=m.flow(m.rationals,Collections.singletonList(q(3)))
            .performAlgebraTransfer("Operator(Q).two-point-triple")
            .performAlgebraTransfer("Operator(Q).dirac")
            .performAlgebraTransfer("matrix")
            .performFlatAlgebraTransfer("rational-eigenvalues").collect();
        assertEquals(Arrays.asList("-3","3"),spectrum);
        RationalClifford gamma=RationalClifford.basis(v(1,1),1);
        assertEquals(Collections.singletonList("1"),m.flow(m.clifford,Collections.singletonList(gamma))
            .performAlgebraTransfer("left-matrix")
            .performAlgebraTransfer("Operator(Q).from-matrix")
            .performAlgebraTransfer("norm-squared").collect());
        List<String> zero=m.flow(m.groupHopf,Collections.singletonList(cyclic(2).basis(1)))
            .performAlgebraTransfer("HochschildChain(Q[G]).degree-zero")
            .performOneOperandOperation("connes-B").performOneOperandOperation("boundary")
            .performAlgebraTransfer("coordinates").collect();
        assertEquals(Collections.singletonList("[0, 0]"),zero);
    }
    @Test public void sparseExactMatrixProductRetainsCancellationAndZeroRows() {
        Rational z=Rational.ZERO, a=Rational.of(1,2), b=Rational.of(-1,3), c=Rational.of(2), d=Rational.of(3);
        mathematics.linear.RationalMatrix x=new mathematics.linear.RationalMatrix(new Rational[][]{{a,z,b},{z,z,z}});
        mathematics.linear.RationalMatrix y=new mathematics.linear.RationalMatrix(new Rational[][]{{c,z},{d,c},{d,b}});
        mathematics.linear.RationalMatrix xy=x.multiply(y);
        assertEquals(z,xy.get(0,0)); assertEquals(Rational.of(1,9),xy.get(0,1));
        assertEquals(z,xy.get(1,0)); assertEquals(z,xy.get(1,1));
    }
    @Test public void nativeCliffordFlowSerializesAndReexecutesWithoutASecondEngine() throws Exception {
        ConcreteMathematics m=new ConcreteMathematics(); RationalClifford e=RationalClifford.basis(v(1,-1),2);
        Object flow=m.flow(m.clifford,Collections.singletonList(e)).performOperation("multiply",e).performAlgebraTransfer("coordinates");
        ByteArrayOutputStream bytes=new ByteArrayOutputStream(); try(ObjectOutputStream output=new ObjectOutputStream(bytes)) { output.writeObject(flow); }
        Object restored; try(ObjectInputStream input=new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) { restored=input.readObject(); }
        algebraflow.IAlgebraFlow<?> original=(algebraflow.IAlgebraFlow<?>)flow,copy=(algebraflow.IAlgebraFlow<?>)restored;
        assertEquals(Collections.singletonList("Exterior(Q^2){0=-1}"),copy.collect()); assertEquals(original.collect(),copy.collect()); assertEquals(copy.collect(),copy.collect());
    }
}
