package mathematics.jordan;

import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static mathematics.jordan.Session122ConnectionWilsonTest.*;
import static org.junit.Assert.*;

public class Session131CertifiedOverlapHomTest {
    private static Session122OverlapSource.Result overlap(Session122ConnectionWilson.Result w,Rational[] sign) {
        var r = run(owner.connectionOverlapInputs,new Session122ConnectionWilson.OverlapRequest(w,Rational.of(3,4),Rational.ONE,sign),
                "source-edge-overlap-input-s122-c1",Session122OverlapSource.Request.class);
        return run(owner.overlapInputs,r,"certified-source-overlap-s122",Session122OverlapSource.Result.class);
    }
    @Test public void actualSignNaturalityDoesNotRequireSamePolynomialOrRealFrame() {
        init();
        var a = produce("assembled_Wilson", request(source,0,2,Rational.ZERO));
        var b = run(owner.connectionTransports,new Session122ConnectionWilson.TransportRequest(a,Session122OverlapSourceTest.frames(2,false)),
                "source-edge-wilson-frame-s122-c1",Session122ConnectionWilson.Result.class);
        var h = run(owner.connectionHomInputs,new Session131ParallelConnectionHom.Request(a,b,true),"source-edge-parallel-hom-s131",Session131ParallelConnectionHom.Result.class);
        var wh = run(owner.connectionHoms,h,"source-edge-wilson-hom-s131",Session131WilsonOperatorHom.Result.class);
        var o = overlap(a,new Rational[]{Rational.ZERO,Rational.of(49,30),Rational.ZERO,Rational.of(-8,15)});
        var p = overlap(b,new Rational[]{Rational.of(225,256),Rational.of(49,30),Rational.of(-17,8),Rational.of(-8,15),Rational.ONE});
        var c = run(owner.certifiedOverlapHomInputs,new Session131CertifiedOverlapHom.Request(wh,o,p),
                "source-edge-overlap-hom-s131",Session131CertifiedOverlapHom.Result.class);
        assertTrue(c.verifiedHomDimension>0);
        assertEquals(wh.fullyCompatible,c.verifiedHomDimension);
        assertEquals(c.fromChirality.cutoffRank,c.toChirality.cutoffRank);
        assertNotEquals(o.parents.polynomial().length,p.parents.polynomial().length);
        rejects(() -> new Session131CertifiedOverlapHom.Request(wh,o,o),"actual Wilson parent identity");
    }
}
