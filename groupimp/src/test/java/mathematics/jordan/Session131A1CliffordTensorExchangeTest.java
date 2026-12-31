package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.v;
import static org.junit.Assert.*;

public class Session131A1CliffordTensorExchangeTest {
    @Test public void actualCliffordTensorDetectsTheRelativeVectorOnlyAwayFromItsFixedSpace(){
        var m=new ConcreteMathematics();var o=m.localCarrierDescent;
        var a=Session89Local.nativeEdgeAddresses()[0];
        var p=Session105TypedGraph.transfer(m,m.finiteVectors.algebra(),v(a[0],a[1],a[2],0),
                "LocalCarrierAtlas.a1-edge-action",Session89Local.LocalAction.class);
        var e=Session105TypedGraph.transfer(m,o.a1Actions(),p,Session107TypedGraph.NODES.get("a1-exchange-squares-s131").algebra,
                Session131A1ExchangeSquares.Result.class);
        var r=Session105TypedGraph.transfer(m,o.session113.a1ExchangeSquares,e,
                Session107TypedGraph.NODES.get("a1-clifford-tensor-exchange-s131").algebra,Session131A1CliffordTensorExchange.Result.class);
        assertSame(e,r.parent);
        assertEquals(10,r.vectorTensorRank);
        assertEquals(20,r.checkedCovarianceSquares);
        assertEquals(8,r.relativeFixedDimension);
        assertEquals(4,r.relativeWeakFixedDimension);
        assertEquals(4,r.relativeColourFixedDimension);
        assertEquals(2,r.relativeColourNegatedDimension);
    }
}
