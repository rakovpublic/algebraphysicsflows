package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.v;
import static org.junit.Assert.*;

public class Session131A1PhaseTraceAuditTest {
    @Test public void actualPerturbativeTraceTestsCannotSelectAnEndpointPhaseCut(){
        var m=new ConcreteMathematics();var o=m.localCarrierDescent;
        var a=Session89Local.nativeEdgeAddresses()[0];
        var p=Session105TypedGraph.transfer(m,m.finiteVectors.algebra(),v(a[0],a[1],a[2],0),
                "LocalCarrierAtlas.a1-edge-action",Session89Local.LocalAction.class);
        var f=Session105TypedGraph.transfer(m,o.a1Actions(),p,Session107TypedGraph.NODES.get("a1-endpoint-phases-s131").algebra,
                Session131A1EndpointPhases.Result.class);
        var r=Session105TypedGraph.transfer(m,o.session113.a1EndpointPhases,f,Session107TypedGraph.NODES.get("a1-phase-trace-audit-s131").algebra,
                Session131A1PhaseTraceAudit.Result.class);
        assertSame(f,r.parent);
        assertTrue(f.firstAndCommonNonconjugate);
        assertEquals(13,r.linearChecks);
        assertEquals(455,r.cubicChecks);
        assertEquals(Qi.of(0,16),r.scalarLinearControl);
        assertEquals(Qi.of(0,-16),r.scalarCubicControl);
    }
}
