package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import mathematics.topology.FiniteAlgebraFieldAction;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.v;
import static org.junit.Assert.*;

public class Session131A1ExchangeTensorComparisonTest {
    @Test public void matchingSectorsDoNotForceMatchingBilinearTransport(){
        var m=new ConcreteMathematics();var o=m.localCarrierDescent;var a=Session89Local.nativeEdgeAddresses()[0];
        var old=Session105TypedGraph.conditional(m,new FiniteAlgebraFieldAction.FoldPairInput(v(1,0,0,0),v(0,1,0,0),1),v(a[0],a[1],a[2],0));
        var p=old.comparison.parents.edge;
        var q=Session105TypedGraph.transfer(m,m.finiteVectors.algebra(),v(a[0],a[1],a[2],1),
                "LocalCarrierAtlas.a1-edge-action",Session89Local.LocalAction.class);
        var e=run(m,o.a1Actions(),p,"a1-exchange-squares-s131",Session131A1ExchangeSquares.Result.class);
        var sectors=run(m,o.session113.a1SectorExchangeInputs,new Session131A1SectorExchange.Request(e,q),
                "a1-sector-exchange-s131",Session131A1SectorExchange.Result.class);
        var phase=run(m,o.a1Actions(),p,"a1-endpoint-phases-s131",Session131A1EndpointPhases.Result.class);
        var periods=run(m,o.session105.krasnov,old.krasnov,"a1-phase-periods-s131",Session131A1PhasePeriods.Result.class);
        var tensors=run(m,o.session113.a1EndpointTensorInputs,new Session131A1EndpointTensors.Request(phase,periods),
                "a1-endpoint-tensors-s131",Session131A1EndpointTensors.Result.class);
        var r=run(m,o.session113.a1ExchangeTensorInputs,new Session131A1ExchangeTensorComparison.Request(sectors,tensors),
                "a1-exchange-tensor-compare-s131",Session131A1ExchangeTensorComparison.Result.class);
        assertSame(sectors,r.parents.sectors);
        assertTrue(r.firstSquareDistinguishes&&r.mixedBilinearDistinguishes);
        assertFalse(r.relativeSesquilinearDistinguishes);
        var singlet=run(m,o.session113.a1SingletExchangeInputs,new Session131A1SingletExchange.Request(r,old.forms),
                "a1-singlet-exchange-s131",Session131A1SingletExchange.Result.class);
        assertSame(old.forms,singlet.parents.forms);
        assertEquals(1,singlet.nativeRank);
        assertTrue(singlet.normalizedRelativeFixesLine);
        assertFalse(singlet.normalizedRelativeFixesEveryVector);
    }
    private static <T,Q> T run(ConcreteMathematics m,Algebra<Q> a,Q q,String op,Class<T> t){
        return Session105TypedGraph.transfer(m,a,q,Session107TypedGraph.NODES.get(op).algebra,t);
    }
}
