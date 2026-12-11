package mathematics;

import mathematics.geometry.*;
import mathematics.analytic.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign33NativeTestSupport.*;

/** A3/E3: exact spin atlases, Dirac operators and heat densities with negative controls. */
public class Campaign33SpinGeometryExactTest {
    @Test public void roundSphereAtlasIsAConsistentSpinManifold(){
        ChartAtlas s=GeometryExamples.sphere(false,false);
        assertEquals(2,s.dimension()); assertTrue(s.inverseTransitions());
        assertTrue(s.coordinateCocycleFailures().isEmpty()); assertTrue(s.metricFailures().isEmpty()); assertTrue(s.frameFailures().isEmpty());
        assertTrue(s.liftFailures().isEmpty()); assertTrue(s.spinCocycleFailures().isEmpty());
        for(ChartAtlas.Transition t:s.transitions()) assertTrue(s.liftNormCertified(t));
        assertTrue(s.bundleCocycleFailures(s.tangentCocycle()).isEmpty());
        // oracle: the unit sphere has Gaussian curvature 1, scalar curvature 2, at every point of every chart
        for(int c=0;c<s.charts().size();c++) for(long[] p:new long[][]{{0,0},{1,2},{-3,1},{5,-7}}) assertEquals(q(2),s.scalarCurvature(c).evaluate(v(p)));
    }
    @Test public void diracOperatorIsCovariantAndSatisfiesLichnerowicz(){
        ChartAtlas s=GeometryExamples.sphere(false,false); SpinDirac d=new SpinDirac(s);
        for(int c=0;c<s.charts().size();c++) { assertTrue(d.cliffordCompatible(c)); assertTrue(d.connectionIsBivector(c)); assertTrue(d.symbolIsMetric(c)); assertTrue(d.lichnerowicz(c)); }
        for(ChartAtlas.Transition t:s.transitions()) assertTrue(d.covariant(t));
    }
    @Test public void heatDensitiesMatchTheGilkeyFormulaAndTheSpectralRoute(){
        ChartAtlas s=GeometryExamples.sphere(false,false); SpinDirac d=new SpinDirac(s);
        RationalFunction[] h=d.heatDensities(0);
        // Gilkey: a_0 = rank = 2, a_2 = rank (R/6 - R/4) = 2 (1/3 - 1/2) = -1/3 at R=2
        assertEquals(q(2),h[0].constantValue()); assertEquals(r(-1,3),h[1].constantValue());
        // area of the unit sphere is 4 pi: chart 0 has conformal factor 4/(1+u)^2
        assertEquals(q(4),d.chartAreaOverPi(0));
        assertEquals(q(4),SpinDirac.radialAreaOverPi(poly(4),2));
        // spectral route: |D| on S^2 has eigenvalues k>=1 with multiplicity 4k; heat coefficients 2/t, -1/3, -t/30
        List<SpectralAnalysis.HeatTerm> heat=SpectralAnalysis.sphereDirac().heatExpansion(2);
        Rational[] want={q(2),r(-1,3),r(-1,30)}; int i=0;
        for(SpectralAnalysis.HeatTerm x:heat.subList(0,3)) { assertEquals(q(i-1),x.exponent); assertEquals(want[i],x.rational); assertEquals(q(0),x.sqrtPi); i++; }
        // integrated a_4 = density * Area/(4 pi) = density * 4/4
        assertEquals(r(-1,30),h[2].constantValue());
    }
    @Test public void flatTorusHasZeroCurvatureAndEveryChoiceOfSpinStructure(){
        for(int[] eps:new int[][]{{1,1},{1,-1},{-1,-1}}) { ChartAtlas t=GeometryExamples.flatTorus(2,eps); SpinDirac d=new SpinDirac(t);
            assertTrue(t.metricFailures().isEmpty()); assertTrue(t.liftFailures().isEmpty()); assertTrue(t.spinCocycleFailures().isEmpty());
            assertTrue(t.scalarCurvature(0).isZero()); assertTrue(d.lichnerowicz(0));
            for(ChartAtlas.Transition x:t.transitions()) assertTrue(d.covariant(x)); }
    }
    @Test public void negativeControlsAreDetected(){
        ChartAtlas flipped=GeometryExamples.sphere(true,false);
        assertTrue(flipped.liftFailures().isEmpty());
        assertEquals(6,flipped.spinCocycleFailures().size());
        ChartAtlas wrong=GeometryExamples.sphere(false,true);
        assertFalse(wrong.liftFailures().isEmpty());
        assertTrue(wrong.liftFailures().get(0).contains("twisted adjoint"));
    }
}
