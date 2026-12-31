package mathematics.jordan;

import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static mathematics.jordan.Session122ConnectionWilsonTest.*;
import static mathematics.jordan.Session120SingularFermionDescent.full;
import static org.junit.Assert.*;

public class Session131PositiveWilsonOverlapTest {
    @Test public void samePreOverlapGrassmannHessianCanGiveDifferentCertifiedOverlapKernels(){
        init();
        var zero=produce("zero_even_Wilson",request(source,0,0,Rational.ZERO));
        var positive=produce("positive_even_Wilson",request(source,0,0,Rational.ONE));
        var visibleA=run(owner.connections,zero,"source-edge-wilson-action-visibility-s131",Session131WilsonActionVisibility.Result.class);
        var visibleB=run(owner.connections,positive,"source-edge-wilson-action-visibility-s131",Session131WilsonActionVisibility.Result.class);
        eq(full(visibleA.action,1),full(visibleB.action,1));
        var key="source-edge-positive-overlap-s131";
        var b=run(owner.positiveWilsonOverlapInputs,new Session131PositiveWilsonOverlap.Request(positive,null,Rational.ONE),key,Session131PositiveWilsonOverlap.Result.class);
        var a=run(owner.positiveWilsonOverlapInputs,new Session131PositiveWilsonOverlap.Request(zero,b.comparisonMass,Rational.ONE),key,Session131PositiveWilsonOverlap.Result.class);
        assertSame(positive.wilson,b.overlap.parents.wilson);
        assertEquals(a.comparisonMass,b.comparisonMass);
        assertTrue(b.comparisonMass.compareTo(b.sufficientUpperMass)<0);
        assertEquals(zero.dimension,a.overlap.zeroModes);
        assertEquals(positive.parallelDimension,b.overlap.zeroModes);
        assertTrue(a.overlap.zeroModes>b.overlap.zeroModes);
        var odd=produce("odd_control",request(source,0,2,Rational.ONE));
        rejects(() -> run(owner.positiveWilsonOverlapInputs,new Session131PositiveWilsonOverlap.Request(odd,b.comparisonMass,Rational.ONE),key,
                Session131PositiveWilsonOverlap.Result.class),"actual even-only Wilson stratum");
    }
}
