package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.v;
import static org.junit.Assert.*;

public class Session131A1ExchangeSquaresTest {
    @Test public void sameActualRaysHaveTwoExchangesButNotOneVectorMapWithTwoSquares(){
        var m=new ConcreteMathematics();var owner=m.localCarrierDescent;
        var a=Session89Local.nativeEdgeAddresses()[0];
        var p=Session105TypedGraph.transfer(m,m.finiteVectors.algebra(),v(a[0],a[1],a[2],0),
                "LocalCarrierAtlas.a1-edge-action",Session89Local.LocalAction.class);
        var r=Session105TypedGraph.transfer(m,owner.a1Actions(),p,Session107TypedGraph.NODES.get("a1-exchange-squares-s131").algebra,
                Session131A1ExchangeSquares.Result.class);
        assertSame(p,r.parent);
        assertEquals(-1,r.oldExchange.normalizedSquare);
        assertEquals(1,r.changedVectorExchange.normalizedSquare);
        assertFalse(Qi.equal(r.oldExchange.vector(),r.changedVectorExchange.vector()));
        var s=r.oldExchange.spin();var minus=Qi.scale(s,Qi.ONE.negate());
        assertTrue(Qi.equal(Qi.mul(s,s),Qi.mul(minus,minus)));
    }
}
