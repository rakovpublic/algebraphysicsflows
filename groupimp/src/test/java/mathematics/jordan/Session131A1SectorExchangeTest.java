package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.util.List;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.v;
import static org.junit.Assert.*;

public class Session131A1SectorExchangeTest {
    @Test public void matchingActualChargesAndProjectorsDoNotSelectTheSectorMaps(){
        var m=new ConcreteMathematics();var o=m.localCarrierDescent;var a=Session89Local.nativeEdgeAddresses()[0];
        var p=Session105TypedGraph.transfer(m,m.finiteVectors.algebra(),v(a[0],a[1],a[2],0),
                "LocalCarrierAtlas.a1-edge-action",Session89Local.LocalAction.class);
        var q=Session105TypedGraph.transfer(m,m.finiteVectors.algebra(),v(a[0],a[1],a[2],1),
                "LocalCarrierAtlas.a1-edge-action",Session89Local.LocalAction.class);
        var e=Session105TypedGraph.transfer(m,o.a1Actions(),p,Session107TypedGraph.NODES.get("a1-exchange-squares-s131").algebra,
                Session131A1ExchangeSquares.Result.class);
        var r=Session105TypedGraph.transfer(m,o.session113.a1SectorExchangeInputs,new Session131A1SectorExchange.Request(e,q),
                Session107TypedGraph.NODES.get("a1-sector-exchange-s131").algebra,Session131A1SectorExchange.Result.class);
        assertSame(q,r.parents.reverse);
        assertEquals(6,r.checkedSectors);
        assertEquals(3,r.nonscalarRelativeSectors);
        assertEquals(List.of(3,3,6),r.nonscalarSectorDimensions.stream().sorted().toList());
    }
}
