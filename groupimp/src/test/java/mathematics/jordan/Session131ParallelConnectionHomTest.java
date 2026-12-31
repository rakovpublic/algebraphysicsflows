package mathematics.jordan;

import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session122ConnectionWilsonTest.*;
import static org.junit.Assert.*;

public class Session131ParallelConnectionHomTest {
    private static Session131ParallelConnectionHom.Result compare(Session122ConnectionWilson.Result a,
            Session122ConnectionWilson.Result b, boolean anti) {
        return run(owner.connectionHomInputs, new Session131ParallelConnectionHom.Request(a,b,anti),
                "source-edge-parallel-hom-s131", Session131ParallelConnectionHom.Result.class);
    }
    @Test public void equalCochainIndexDoesNotImplyEquippedParallelEquivalence() {
        init();
        var flat = produce("flat_equipped_local_system",request(source,0,1,Rational.ONE));
        var twist = produce("twisted_equipped_local_system",request(source,1,1,Rational.ONE));
        var flatHom = compare(flat,flat,false);
        var flatAnti = compare(flat,flat,true);
        assertEquals(2,flatHom.realDimension);
        assertEquals(flatHom.realDimension,flatAnti.realDimension);
        Rational[] identity = {Rational.ONE,Rational.ONE};
        assertTrue(flatHom.isIsometry(identity));
        assertTrue(flatAnti.isIsometry(identity));
        var different = compare(flat,twist,false);
        assertEquals(1,different.realDimension);
        for (var f : different.map(new Rational[]{Rational.ONE})) assertEquals(1,Qi.rank(f));
        assertFalse(different.isIsometry(new Rational[]{Rational.ONE}));
        var moved = run(owner.connectionTransports,new Session122ConnectionWilson.TransportRequest(twist,Session122OverlapSourceTest.frames(2,false)),
                "source-edge-wilson-frame-s122-c1", Session122ConnectionWilson.Result.class);
        assertEquals(different.realDimension,compare(flat,moved,false).realDimension);
        var anti = compare(flat,moved,true);
        assertEquals(different.realDimension,anti.realDimension);
        for (var f : anti.map(new Rational[]{Rational.ONE})) assertEquals(1,Qi.rank(f));
    }
}
