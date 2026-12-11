package mathematics;

import mathematics.analytic.*;
import mathematics.calculus.Polynomial;
import mathematics.numbers.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign33NativeTestSupport.*;

/** E3/E4: exact zeta/heat data of explicit spectra, certified enclosures checked against independent double-precision sums. */
public class Campaign33SpectralExactTest {
    static double d(Rational x){ return new java.math.BigDecimal(x.numerator()).divide(new java.math.BigDecimal(x.denominator()),java.math.MathContext.DECIMAL64).doubleValue(); }
    @Test public void sphereZetaValuesAgreeWithRiemannZetaAndBernoulliNumbers(){
        SpectralAnalysis.DiagonalSpec s=SpectralAnalysis.sphereDirac();
        assertEquals(q(1),s.eigenvalue(0)); assertEquals(4,s.multiplicity(0)); assertEquals(12,s.multiplicity(2));
        // zeta_D(s) = 4 zeta_R(s-1); zeta_R(-n) = -B_{n+1}/(n+1) with B_2=1/6, B_3=0, B_4=-1/30
        assertEquals(q(4).multiply(r(-1,12)),s.zetaAtNonPositive(0));
        assertEquals(q(0),s.zetaAtNonPositive(1));
        assertEquals(q(4).multiply(r(1,120)),s.zetaAtNonPositive(2));
        assertEquals(Collections.singletonMap(2,q(4)),new HashMap<>(s.zetaPoles()));
        assertEquals(2,s.spectralDimension()); assertTrue(s.heatZetaConsistent());
        assertEquals(r(1,6),SpectralAnalysis.bernoulli(2)); assertEquals(r(-1,30),SpectralAnalysis.bernoulli(4));
    }
    @Test public void heatTraceEnclosureContainsTheDirectSum(){
        SpectralAnalysis.DiagonalSpec s=SpectralAnalysis.sphereDirac();
        for(Rational t:new Rational[]{r(1,50),q(1)}) { RationalInterval e=s.heatTraceEnclosure(t,t.equals(q(1))?12:60); double sum=0; for(int k=1;k<20000;k++) sum+=4.0*k*Math.exp(-d(t)*k*k);
            assertTrue(d(e.lo)<=sum+1e-9&&sum-1e-9<=d(e.hi)); assertTrue(d(e.width())<1e-6); }
        // the asymptotic series is not the trace, but at t=1/50 they differ by about -t^2/126
        Rational t=r(1,50); Rational series=q(0); for(SpectralAnalysis.HeatTerm h:s.heatExpansion(4)) if(h.exponent.compareTo(q(1))<=0) { assertEquals(q(0),h.sqrtPi); series=series.add(h.rational.multiply(h.exponent.equals(q(-1))?q(1).divide(t):h.exponent.equals(q(0))?q(1):t)); }
        assertEquals(q(100).subtract(r(1,3)).subtract(r(1,1500)),series); double diff=d(s.heatTraceEnclosure(t,60).lo)-d(series);
        assertEquals(-1.0/126,diff/(d(t)*d(t)),1e-3);
    }
    @Test public void flatTorusHeatTraceSatisfiesPoissonDuality(){
        RationalInterval[] r=SpectralAnalysis.torusHeat(2,new Rational[]{q(0),r(1,2)},r(1,10),12);
        assertFalse(r[0].hi.compareTo(r[1].lo)<0||r[1].hi.compareTo(r[0].lo)<0);
        double direct=0; for(int a=-60;a<=60;a++) for(int b=-60;b<=60;b++) { double x=a,y=b+0.5; direct+=2*Math.exp(-0.1*4*Math.PI*Math.PI*(x*x+y*y)); }
        assertTrue(d(r[0].lo)<=direct+1e-9&&direct-1e-9<=d(r[0].hi));
    }
    @Test public void connesDistanceOnTheTwoPointSpace(){
        Object[] a=SpectralAnalysis.twoPointDistance(q(3),q(4)); assertEquals(q(25),a[0]); assertEquals(RationalInterval.point(r(1,5)),a[1]);
        Object[] b=SpectralAnalysis.twoPointDistance(q(1),q(1)); RationalInterval i=(RationalInterval)b[1]; assertTrue(d(i.lo)<=1/Math.sqrt(2)&&1/Math.sqrt(2)<=d(i.hi));
        assertTrue(SpectralAnalysis.commutatorIdentity(q(3),q(4),q(2),q(-1)));
        try { SpectralAnalysis.twoPointDistance(q(0),q(0)); fail(); } catch(RuntimeException expected) {}
    }
    @Test public void certifiedOptimisationAgreesWithADenseGrid(){
        Polynomial one=poly(1);
        SpectralAnalysis.Optimum mx=SpectralAnalysis.maximize(one,poly(1,-1,1),q(0),q(2),r(1,1L<<40));
        assertEquals(RationalInterval.point(r(4,3)),mx.value); assertEquals(RationalInterval.point(r(1,2)),mx.argument);
        Polynomial p=poly(1,-3,0,1); // x^3 - 3x + 1 on [0,2]: minimum -1 at x=1
        SpectralAnalysis.Optimum mn=SpectralAnalysis.minimize(p,one,q(0),q(2),r(1,1L<<40));
        double best=1e9; for(int k=0;k<=200000;k++) { double x=2.0*k/200000; best=Math.min(best,x*x*x-3*x+1); }
        assertTrue(d(mn.value.lo)<=best+1e-9&&best-1e-6<=d(mn.value.hi));
        assertEquals(RationalInterval.point(q(-1)),mn.value);
        try { SpectralAnalysis.minimize(one,poly(-1,1),q(0),q(2),r(1,1L<<20)); fail("pole inside the interval"); } catch(RuntimeException expected) {}
    }
}
