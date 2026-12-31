package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.RationalComplex;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.v;
import static org.junit.Assert.*;

public class Session131A1EndpointPhasesTest {
    private static int span(List<RationalComplex[][]> a,List<RationalComplex[][]> b){
        var all=new ArrayList<>(a);all.addAll(b);return Session89Local.realRank(all);
    }
    @Test public void actualOrientedCutsAreNotCommonPhaseOrOrientationBlind(){
        var m=new ConcreteMathematics();var owner=m.localCarrierDescent;
        var address=Session89Local.nativeEdgeAddresses()[0];
        Session131A1EndpointPhases.Result[] result=new Session131A1EndpointPhases.Result[2];
        var op=Session107TypedGraph.NODES.get("a1-endpoint-phases-s131").algebra;
        for(int i=0;i<2;i++){
            var p=Session105TypedGraph.transfer(m,m.finiteVectors.algebra(),v(address[0],address[1],address[2],i),
                    "LocalCarrierAtlas.a1-edge-action",Session89Local.LocalAction.class);
            result[i]=Session105TypedGraph.transfer(m,owner.a1Actions(),p,op,Session131A1EndpointPhases.Result.class);
            assertSame(p,result[i].parent);
        }
        var a=result[0];var b=result[1];
        assertEquals(13,a.rays);assertEquals(2,a.phase.rank());
        assertEquals(12,a.firstVector);assertEquals(11,a.bothVectors);
        assertEquals(12,span(a.fixedFirst(),b.fixedSecond()));
        assertEquals(13,span(a.fixedFirst(),b.fixedFirst()));
        assertEquals(12,span(a.equalPhase(),b.equalPhase()));
        assertEquals(13,span(a.fixedFirst(),a.equalPhase()));
        assertEquals(11,span(a.fixedBoth(),b.fixedBoth()));
        for(var r:result){
            assertEquals(1,r.firstCentreNullity);
            assertEquals(1,r.secondCentreNullity);
            assertEquals(0,r.commonCentreNullity);
            assertTrue(r.firstAndCommonNonconjugate&&r.secondAndCommonNonconjugate);
        }
    }
}
