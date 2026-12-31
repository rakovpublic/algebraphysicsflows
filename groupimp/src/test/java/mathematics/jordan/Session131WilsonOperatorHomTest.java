package mathematics.jordan;

import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session122ConnectionWilsonTest.*;
import static org.junit.Assert.*;

public class Session131WilsonOperatorHomTest {
    private static Session131WilsonOperatorHom.Result compare(Session122ConnectionWilson.Result from,Session122ConnectionWilson.Result to) {
        var h = run(owner.connectionHomInputs,new Session131ParallelConnectionHom.Request(from,to,false),
                "source-edge-parallel-hom-s131",Session131ParallelConnectionHom.Result.class);
        return run(owner.connectionHoms,h,"source-edge-wilson-hom-s131",Session131WilsonOperatorHom.Result.class);
    }
    @Test public void actualOperatorRequiresBothOddAndWeightedEvenIntertwining() {
        init();
        var full = produce("odd_and_even",request(source,0,1,Rational.ONE));
        var even = produce("even_only",request(source,0,0,Rational.ONE));
        var zero = produce("zero_operator",request(source,0,0,Rational.ZERO));
        var a = compare(even,full);
        assertEquals(a.parent.realDimension,a.evenCompatible);
        assertTrue(a.oddCompatible < a.parent.realDimension);
        assertEquals(a.oddCompatible,a.fullyCompatible);
        var b = compare(zero,even);
        assertEquals(b.parent.realDimension,b.oddCompatible);
        assertTrue(b.evenCompatible < b.parent.realDimension);
        assertEquals(b.evenCompatible,b.fullyCompatible);
        var both = compare(even,even);
        assertEquals(both.parent.realDimension,both.fullyCompatible);
        assertTrue(both.isIsometry(new Rational[]{Rational.ONE,Rational.ONE}));
        var framed = run(owner.connectionTransports,new Session122ConnectionWilson.TransportRequest(full,Session122OverlapSourceTest.frames(2,false)),
                "source-edge-wilson-frame-s122-c1",Session122ConnectionWilson.Result.class);
        var frameHom = compare(full,framed);
        assertEquals(compare(full,full).fullyCompatible,frameHom.fullyCompatible);
    }
}
