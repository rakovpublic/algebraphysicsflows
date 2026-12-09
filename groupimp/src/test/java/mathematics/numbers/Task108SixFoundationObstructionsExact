package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Foundation-specific controls; no claim that six scalar tensor lifts are six physical theories. */
public class Task108SixFoundationObstructionsExactTest {
    static FiniteCausalFermionSystem cfs(int orientation) {
        Rational z=Rational.ZERO,h=Rational.of(1,2),w=Rational.of(1,3);
        return FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(new Rational[][]{
            {w,h,z,z,h},{w,h,Rational.of(12,25),z,Rational.of(-7,50)},
            {w,h,z,Rational.of(12L*orientation,25),Rational.of(-7,50)}}));
    }
    static FiniteCausalSet diamond() { return FiniteCausalSet.fromStrictRelations(4,new int[][]{{0,1},{0,2},{1,3},{2,3},{0,3}}); }
    static FiniteCausalSet pentagon() { return FiniteCausalSet.fromStrictRelations(5,new int[][]{{0,1},{1,4},{0,2},{2,3},{3,4},{0,3},{0,4},{2,4}}); }
    static int diagonalGradings(RationalMatrix d) {
        int count=0,n=d.rows();
        for(int mask=0;mask<(1<<n);mask++) {
            boolean ok=true;
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(d.get(i,j).signum()!=0 && ((mask>>i)&1)==((mask>>j)&1)) ok=false;
            if(ok) count++;
        }
        return count;
    }
    @Test public void p1CdtCochainParityHasIndexOneNotPhysicalWeylOrThreeGenerations() {
        for(int[] layers:Arrays.asList(new int[]{2,2},new int[]{3,3},new int[]{2,3,2})) {
            FiniteCausalTriangulation t=FiniteCausalTriangulation.fromLayers(layers); CDTSpectralOperator spectral=new CDTSpectralOperator(t);
            RationalMatrix d=spectral.getDiracOperator(); assertTrue(spectral.verifySymmetries());
            assertEquals(1,d.rows()-d.rank()); assertEquals(1,t.vertexCount()+t.triangleCount()-t.edgeCount());
            assertEquals(8,8*(d.rows()-d.rank())); // algebraic O tensor kernel, not eight physical generations
        }
    }
    @Test public void p2CstDiamondHasAnIndependentOrderLoopButNoPreferredComplexAxis() {
        FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cst(diamond(),CCDRFinitePath.AlgebraicRoute.DAO);
        assertEquals(2,diagonalGradings(a.kernel())); assertTrue(a.kernel().add(a.kernel().transpose()).isZero());
        assertEquals(7,new FiniteAlgebraConnection(a).octonionParallelImaginaryProjector().rank());
        FiniteAlgebraConnection c=Task108P1OctonionTransportExactTest.chords(a,Task108P1OctonionTransportExactTest.cycle());
        assertTrue(c.productCompatible()); assertEquals(3,c.octonionParallelImaginaryProjector().rank());
    }
    @Test public void p3ActualCfsTriplePhaseIsLostByTheScalarWeightHessian() {
        FiniteCausalFermionSystem a=cfs(1),b=cfs(-1);
        assertEquals(a.action(),b.action()); assertEquals(a.boundednessFunctional(),b.boundednessFunctional());
        assertEquals(a.traceConstraintValue(),b.traceConstraintValue()); assertEquals(a.hermitianWeightHessian(),b.hermitianWeightHessian());
        RationalMatrix ta=a.hermitianTripleTraceTable(),tb=b.hermitianTripleTraceTable();
        assertEquals(Rational.of(81,625),ta.get(5,3)); assertEquals(Rational.of(144,625),ta.get(5,4)); assertEquals(ta.get(5,4).negate(),tb.get(5,4));
        assertEquals(ta,DAOModuleFlow.hermitianTripleTraceTable(new ConcreteMathematics(),a).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        FiniteAlgebraFieldAction ao=FiniteAlgebraFieldAction.cfs(a,CCDRFinitePath.AlgebraicRoute.DAO),bo=FiniteAlgebraFieldAction.cfs(b,CCDRFinitePath.AlgebraicRoute.DAO);
        assertEquals(ao.kernel(),bo.kernel()); // an exact information-loss witness, not a chiral CFS solution
    }
    @Test public void p4CdtDixonTensorIndexIs128AndTheInternalCliffordVolumeDoesNotRepairIt() {
        FiniteCausalTriangulation t=FiniteCausalTriangulation.fromLayers(new int[]{2,2});
        FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cdt(t,CCDRFinitePath.AlgebraicRoute.TWO_TIER);
        assertEquals(128,a.algebraDimension()); assertEquals(1,a.kernel().rows()-a.kernel().rank());
        assertEquals(128,a.algebraDimension()*(t.vertexCount()-t.edgeCount()+t.triangleCount()));
        assertEquals(128,a.algebraDimension()*(a.kernel().rows()-a.kernel().rank()));
    }
    @Test public void p5CstOrderDoesNotGenerallySupplyEvenASiteParityForTheDixonLift() {
        FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cst(pentagon(),CCDRFinitePath.AlgebraicRoute.TWO_TIER);
        assertEquals(0,diagonalGradings(a.kernel())); assertEquals(1,a.kernel().rows()-a.kernel().rank());
        // Odd cover cycle is the obstruction; it is not a borrowed CDT foliation.
        assertEquals(128,a.algebraDimension()*(a.kernel().rows()-a.kernel().rank()));
        for(int n=1;n<=6;n++) {
            RationalMatrix d=new CSTDiscreteOperator(FiniteCausalSet.chain(n)).getDiscreteOperator();
            assertEquals(n%2,d.rows()-d.rank());
        }
    }
    @Test public void p6CfsWeightHessianCannotBeAnOddDiracEvenWithArbitraryInternalMixing() {
        FiniteCausalFermionSystem measure=cfs(1);
        FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cfs(measure,CCDRFinitePath.AlgebraicRoute.TWO_TIER);
        assertEquals(Rational.of(3),a.kernel().trace()); assertEquals(3,a.kernel().rank());
        assertEquals(Rational.of(384),a.kernel().trace().multiply(Rational.of(a.algebraDimension())));
        // An invertible Gamma with {Gamma,D}=0 implies tr D=tr(-D)=0, contradicted here.
        assertEquals(measure.hermitianTripleTraceTable(),TwoTierFlow.hermitianTripleTraceTable(new ConcreteMathematics(),measure).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void noOctonionAuditIsSilentlyReusedAsADixonComplexSectionTheorem() {
        FiniteAlgebraConnection c=new FiniteAlgebraConnection(FiniteAlgebraFieldAction.cst(diamond(),CCDRFinitePath.AlgebraicRoute.TWO_TIER));
        try { c.octonionParallelImaginaryProjector(); fail("Wrong carrier must be rejected"); } catch(RuntimeException expected) { }
    }
}
