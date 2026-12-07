package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.*;
import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.topology.CCDRBoxFoldGeometry;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class CCDRBoxFoldExactTest {
    private static RationalVector v(long... values) { Rational[] r=new Rational[values.length]; for(int i=0;i<r.length;i++) r[i]=Rational.of(values[i]); return new RationalVector(r); }
    @Test public void positiveSelfExtentDoesNotImplyLeastOccupancyIsIsoperimetricMinimizer() {
        CCDRBoxFoldGeometry box=CCDRBoxFoldGeometry.fromSelfExtent(v(1,1,1,1,2,3,100));
        assertEquals(v(2,3,4,101),box.extents());
        RationalMatrix s=box.scores();
        assertEquals(Rational.of(1212),s.get(0,0)); assertEquals(Rational.of(1438),s.get(0,1));
        assertEquals(Rational.of(371694959).divide(Rational.of(183618)),s.get(0,2));
        assertEquals(Rational.of(24),s.get(3,0)); assertEquals(Rational.of(52),s.get(3,1));
        assertEquals(Rational.of(2197).divide(Rational.of(9)),s.get(3,2));
        assertEquals(v(0,0,0,1),box.minimizers());
        RationalMatrix c=box.occupancyComparison(v(1,2,3,100));
        assertEquals(Rational.ONE,c.get(0,0)); assertEquals(Rational.ZERO,c.get(0,1));
        assertEquals(Rational.ZERO,c.get(3,0)); assertEquals(Rational.ONE,c.get(3,1));
    }
    @Test public void threeExtentCriterionDistinguishesShortestLongestAndTies() {
        assertEquals(v(1,0,0),new CCDRBoxFoldGeometry(v(2,6,12)).minimizers());
        assertEquals(v(0,0,1),new CCDRBoxFoldGeometry(v(2,3,12)).minimizers());
        assertEquals(v(1,0,1),new CCDRBoxFoldGeometry(v(2,4,8)).minimizers());
        assertEquals(v(1,1,1),new CCDRBoxFoldGeometry(v(3,3,3)).minimizers());
    }
    @Test public void normalizedScoreIsScaleInvariantButRawAreaOverVolumeIsNot() {
        RationalMatrix a=new CCDRBoxFoldGeometry(v(2,3,4,101)).scores(), b=new CCDRBoxFoldGeometry(v(6,9,12,303)).scores();
        for(int r=0;r<4;r++) {
            assertEquals(a.get(r,2),b.get(r,2));
            assertEquals(a.get(r,0).multiply(Rational.of(27)),b.get(r,0));
            assertEquals(a.get(r,1).multiply(Rational.of(9)),b.get(r,1));
        }
    }
    @Test public void allTiesAndRelabelledAxesAreRetained() {
        CCDRBoxFoldGeometry a=new CCDRBoxFoldGeometry(v(2,3,4,101)), b=new CCDRBoxFoldGeometry(v(101,4,2,3));
        int[] perm={3,2,0,1};
        for(int r=0;r<4;r++) assertEquals(a.scores().get(perm[r],2),b.scores().get(r,2));
        RationalMatrix c=new CCDRBoxFoldGeometry(v(2,2,2)).occupancyComparison(v(7,7,7));
        for(int r=0;r<3;r++) for(int k=0;k<2;k++) assertEquals(Rational.ONE,c.get(r,k));
    }
    @Test public void invalidGeometryAndOccupanciesAreRejectedNotZeroFilled() {
        assertThrows(MathFailure.class,()->new CCDRBoxFoldGeometry(v(1,2)));
        assertThrows(MathFailure.class,()->new CCDRBoxFoldGeometry(v(1,0,2)));
        assertThrows(MathFailure.class,()->CCDRBoxFoldGeometry.fromSelfExtent(v(1,-1,1,1,2,3)));
        assertThrows(MathFailure.class,()->CCDRBoxFoldGeometry.fromSelfExtent(v(1,1,0,1,2,3)));
        assertThrows(MathFailure.class,()->CCDRBoxFoldGeometry.fromSelfExtent(v(1,1,1,1,-2,3)));
        assertThrows(MathFailure.class,()->new CCDRBoxFoldGeometry(v(1,2,3)).occupancyComparison(v(1,2)));
        assertThrows(MathFailure.class,()->new CCDRBoxFoldGeometry(v(1,2,3)).occupancyComparison(v(1,-2,3)));
    }
    @Test public void allFiveOperationsUseNativeRegisteredFlows() {
        ConcreteMathematics math=new ConcreteMathematics();
        CCDRBoxFoldGeometry box=math.flow(math.finiteVectors,Collections.singletonList(v(2,3,4,101)))
                .performAlgebraTransfer("CCDRFinitePath.box-fold-geometry").<CCDRBoxFoldGeometry>collectAlgebraItems().get(0).getResult();
        CCDRBoxFoldGeometry from=math.flow(math.finiteVectors,Collections.singletonList(v(1,1,1,1,2,3,100)))
                .performAlgebraTransfer("CCDRFinitePath.box-fold-from-self-extent").<CCDRBoxFoldGeometry>collectAlgebraItems().get(0).getResult();
        assertEquals(box.extents(),from.extents());
        AlgebraFlow<CCDRBoxFoldGeometry> f=new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.boxFoldGeometries,Collections.singletonList(box)),math,math.ccdrFinitePaths.boxFoldGeometries.getAlgebraName());
        assertEquals(box.scores(),f.performAlgebraTransfer("CCDRFinitePath.box-fold-scores").<RationalMatrix>collectAlgebraItems().get(0).getResult());
        f=new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.boxFoldGeometries,Collections.singletonList(box)),math,math.ccdrFinitePaths.boxFoldGeometries.getAlgebraName());
        assertEquals(box.minimizers(),f.performAlgebraTransfer("CCDRFinitePath.box-fold-minimizers").<RationalVector>collectAlgebraItems().get(0).getResult());
        f=new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.boxFoldGeometries,Collections.singletonList(box)),math,math.ccdrFinitePaths.boxFoldGeometries.getAlgebraName());
        assertEquals(box.occupancyComparison(v(1,2,3,100)),f.performAlgebraUnsafe("CCDRFinitePath.box-fold-occupancy-comparison",v(1,2,3,100)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
}
