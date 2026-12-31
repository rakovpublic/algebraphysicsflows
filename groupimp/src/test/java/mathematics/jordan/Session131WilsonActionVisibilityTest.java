package mathematics.jordan;

import mathematics.numbers.Rational;
import org.junit.Test;
import static mathematics.jordan.Session122ConnectionWilsonTest.*;
import static mathematics.jordan.Session120SingularFermionDescent.full;
import static org.junit.Assert.*;

public class Session131WilsonActionVisibilityTest {
    private static Session131WilsonActionVisibility.Result visible(Session122ConnectionWilson.Result p){
        return run(owner.connections,p,"source-edge-wilson-action-visibility-s131",Session131WilsonActionVisibility.Result.class);
    }
    @Test public void actualFullGrassmannHessianCannotRecoverEvenWilsonStabilisation(){
        init();
        var x=produce("zero_Wilson_weight", request(source,0,2,Rational.ZERO));
        var y=produce("nonzero_Wilson_weight", request(source,0,2,Rational.ONE));
        var a=visible(x);var b=visible(y);
        assertTrue(b.gradingCompatibleRealStructure);
        assertFalse(Qi.equal(x.operator(),y.operator()));
        assertTrue(a.evenInvisible&&b.evenInvisible);
        assertFalse(b.oddInvisible);
        eq(full(a.action,1),full(b.action,1));
        eq(b.invisibleOperator(),y.laplacian());
        eq(b.visibleOperator(),y.kinetic());
        var z=run(owner.connectionTransports,new Session122ConnectionWilson.TransportRequest(y,Session122OverlapSourceTest.frames(2,false)),
                "source-edge-wilson-frame-s122-c1",Session122ConnectionWilson.Result.class);
        var c=visible(z);
        assertTrue(c.evenInvisible);
        eq(c.invisibleOperator(),z.laplacian());
        eq(c.visibleOperator(),z.kinetic());
    }
}
