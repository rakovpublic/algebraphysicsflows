package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import algebraflow.imp.*;
import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.topology.*;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class FiniteAlgebraFieldActionExactTest {
    private static RationalMatrix matrix(long... entries) {
        return new RationalMatrix(new Rational[][]{{Rational.of(entries[0]),Rational.of(entries[1])},{Rational.of(entries[2]),Rational.of(entries[3])}});
    }
    private static List<FiniteAlgebraFieldAction> six() {
        List<FiniteAlgebraFieldAction> result=new ArrayList<>();
        for(CCDRFinitePath.AlgebraicRoute a:CCDRFinitePath.AlgebraicRoute.values()) {
            result.add(FiniteAlgebraFieldAction.cdt(FiniteCausalTriangulation.fromLayers(new int[]{2,2}),a));
            result.add(FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(2),a));
            result.add(FiniteAlgebraFieldAction.cfs(FiniteCausalFermionSystem.of(
                    Arrays.asList(matrix(2,0,0,-1),matrix(3,1,1,-1)),Arrays.asList(Rational.of(1,3),Rational.of(2,3))),a));
        }
        return result;
    }
    private static RationalMatrix field(FiniteAlgebraFieldAction a,int site,int basis) {
        Rational[][] f=new Rational[a.kernel().rows()][a.algebraDimension()];
        for(Rational[] row:f) Arrays.fill(row,Rational.ZERO); f[site][basis]=Rational.ONE; return new RationalMatrix(f);
    }
    @Test public void allSixUseTheirOwnGeometricKernelAndActualAlgebraCoordinates() {
        List<FiniteAlgebraFieldAction> paths=six(); assertEquals(6,paths.size());
        for(FiniteAlgebraFieldAction a:paths) {
            RationalMatrix f=field(a,0,0),expected=a.kernel().multiply(f);
            assertEquals(expected,a.apply(f)); assertFalse(a.leibnizUnitResiduals().isZero());
            assertFalse(a.multiplicativeUnitResiduals().isZero());
            assertEquals(a.route()==CCDRFinitePath.AlgebraicRoute.DAO?8:128,a.algebraDimension());
            assertEquals(a.spacetime()==CCDRFinitePath.Spacetime.CST,a.metricSkewResidual().isZero());
            // The tensor action composes as endomorphisms, not as octonion multiplication.
            FiniteAlgebraFieldAction squared=a.withKernel(a.kernel().multiply(a.kernel()));
            assertEquals(a.apply(a.apply(f)),squared.apply(f));
            FiniteAlgebraFieldAction identity=a.withKernel(RationalMatrix.identity(a.kernel().rows()));
            assertEquals(f,identity.apply(f)); assertTrue(identity.preservesUnit());
            assertTrue(identity.multiplicativeUnitResiduals().isZero()); assertFalse(identity.leibnizUnitResiduals().isZero());
        }
        assertNotEquals(paths.get(1).kernel(),paths.get(2).kernel()); // CST != CFS
    }
    @Test public void everyUnitResidualMatchesNativeNonassociativeProducts() {
        for(FiniteAlgebraFieldAction a:Arrays.asList(six().get(1),six().get(4))) {
            int n=a.kernel().rows(); RationalMatrix r=a.leibnizUnitResiduals(),p=a.multiplicativeUnitResiduals();
            for(int s=0;s<n;s++) for(int t=0;t<n;t++) {
                RationalMatrix f=field(a,s,0),g=field(a,t,0);
                RationalMatrix left=a.apply(a.pointwiseProduct(f,g));
                RationalMatrix lr=left.subtract(a.pointwiseProduct(a.apply(f),g)).subtract(a.pointwiseProduct(f,a.apply(g)));
                RationalMatrix pr=left.subtract(a.pointwiseProduct(a.apply(f),a.apply(g)));
                for(int i=0;i<n;i++) { assertEquals(r.get(i,s*n+t),lr.get(i,0)); assertEquals(p.get(i,s*n+t),pr.get(i,0)); }
            }
            // Embedded octonion units i,j,l retain their nonzero associator.
            int i=a.algebraDimension()==8?1:2,j=a.algebraDimension()==8?2:4,l=a.algebraDimension()==8?4:8;
            RationalMatrix x=field(a,0,i),y=field(a,0,j),z=field(a,0,l);
            assertFalse(a.pointwiseProduct(a.pointwiseProduct(x,y),z).subtract(a.pointwiseProduct(x,a.pointwiseProduct(y,z))).isZero());
            // Arbitrary coordinate fields retain nonassociativity; no associative substitution.
            FiniteAlgebraFieldAction swap=a.withKernel(matrix(0,1,1,0));
            assertTrue(swap.multiplicativeUnitResiduals().isZero()); assertTrue(swap.preservesUnit());
            assertEquals(swap.apply(a.pointwiseProduct(x,y)),a.pointwiseProduct(swap.apply(x),swap.apply(y)));
            FiniteAlgebraFieldAction zero=a.withKernel(matrix(0,0,0,0));
            assertTrue(zero.leibnizUnitResiduals().isZero()); assertTrue(zero.multiplicativeUnitResiduals().isZero()); assertFalse(zero.preservesUnit());
        }
    }
    @Test public void completeSmallScalarClassificationIncludesNegativeExamples() {
        FiniteAlgebraFieldAction a=six().get(1);
        for(int mask=0;mask<81;mask++) {
            int m=mask; long[] values=new long[4]; for(int k=0;k<4;k++) { values[k]=m%3-1; m/=3; }
            FiniteAlgebraFieldAction x=a.withKernel(matrix(values));
            assertEquals(x.kernel().isZero(),x.leibnizUnitResiduals().isZero());
            boolean product=true;
            for(int row=0;row<2;row++) {
                int ones=0; for(int col=0;col<2;col++) { long v=values[2*row+col]; if(v<0) product=false; if(v==1) ones++; }
                if(ones>1) product=false;
            }
            assertEquals(product,x.multiplicativeUnitResiduals().isZero());
        }
    }
    @Test public void quotientRequiresInvariantKernelAndExactIntertwining() {
        FiniteAlgebraFieldAction a=six().get(1).withKernel(matrix(2,1,1,2));
        RationalMatrix f=new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ONE}});
        RationalMatrix induced=a.inducedKernel(f);
        assertEquals(Rational.of(3),induced.get(0,0)); assertEquals(f.multiply(a.kernel()),induced.multiply(f));
        FiniteAlgebraFieldAction bad=a.withKernel(matrix(1,0,0,2));
        assertThrows(MathFailure.class,()->bad.inducedKernel(f));
        assertThrows(MathFailure.class,()->a.apply(RationalMatrix.identity(2)));
        assertThrows(MathFailure.class,()->a.withKernel(RationalMatrix.identity(3)));
        // Linear descent is not a multiplicative quotient: averaging fails products.
        assertFalse(a.withKernel(matrix(1,1,0,0)).multiplicativeUnitResiduals().isZero());
    }
    private static AlgebraFlow<FiniteAlgebraFieldAction> flow(ConcreteMathematics math,FiniteAlgebraFieldAction a) {
        Algebra<FiniteAlgebraFieldAction> carrier=math.ccdrFinitePaths.fieldActions;
        return new AlgebraFlow<>(new ListAlgebraInput<>(carrier,Collections.singletonList(a)),math,carrier.getAlgebraName());
    }
    @Test public void allOperationsExecuteThroughNativeMathToolAndTypedFlow() {
        ConcreteMathematics math=new ConcreteMathematics();
        for(FiniteAlgebraFieldAction a:six()) {
            String[] ops={"kernel","leibniz-residuals","product-residuals","metric-skew-residual"};
            RationalMatrix[] values={a.kernel(),a.leibnizUnitResiduals(),a.multiplicativeUnitResiduals(),a.metricSkewResidual()};
            for(int i=0;i<ops.length;i++) {
                String id="CCDRFinitePath.field-action-"+ops[i];
                assertEquals(values[i],flow(math,a).<RationalMatrix>performAlgebraTransfer(id).<RationalMatrix>collectAlgebraItems().get(0).getResult());
                assertEquals(values[i],math.ccdrFinitePaths.fieldActions.buildAlgebraItem(a).<RationalMatrix>performAlgebraTransfer(id).perform().getResult());
            }
            assertEquals(a.preservesUnit(),flow(math,a).<Boolean>performAlgebraTransfer("CCDRFinitePath.field-action-unit-preserved").<Boolean>collectAlgebraItems().get(0).getResult());
            RationalMatrix f=field(a,0,0);
            assertEquals(a.apply(f),flow(math,a).performLeftProjectionOperation("CCDRFinitePath.field-action-apply",f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            RationalMatrix id=RationalMatrix.identity(a.kernel().rows());
            assertEquals(a.kernel(),flow(math,a).performLeftProjectionOperation("CCDRFinitePath.field-action-linear-descent",id).<RationalMatrix>collectAlgebraItems().get(0).getResult());
            FiniteAlgebraFieldAction changed=flow(math,a).performCustomMemberOperation("CCDRFinitePath.field-action-with-kernel",id).<FiniteAlgebraFieldAction>collectAlgebraItems().get(0).getResult();
            assertEquals(id,changed.kernel());
        }
    }
}
