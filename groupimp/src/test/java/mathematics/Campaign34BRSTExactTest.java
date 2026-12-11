package mathematics;

import mathematics.core.MathFailure;
import mathematics.geometry.LocalBRSTCohomology;
import org.junit.Test;
import static org.junit.Assert.*;

/** Package C: exact local BRST cohomology sectors H^{g,p}_w(s|d) with refusal outside the declared jet bound. */
public class Campaign34BRSTExactTest {
    static int h(LocalBRSTCohomology c,int g,int p,int w,boolean torus){ return c.relativeCohomology(g,p,w,torus?new int[c.dimension()]:null).cohomology(); }
    @Test public void chevalleyEilenbergOfSu2(){
        LocalBRSTCohomology c=new LocalBRSTCohomology(1,LocalBRSTCohomology.su2(),1);
        int[] e={1,0,0,1}; for(int g=0;g<=3;g++) assertEquals(e[g],c.absoluteCohomology(g,0,0).cohomology());
    }
    @Test public void twoDimensionalAbelianAndSu2(){
        LocalBRSTCohomology u=new LocalBRSTCohomology(2,LocalBRSTCohomology.abelian(1),2);
        assertTrue(u.differentialChecks().isEmpty());
        assertEquals(1,h(u,1,2,0,false)); assertEquals(1,h(u,0,1,0,false)); assertEquals(1,h(u,0,0,0,false)); assertEquals(1,h(u,1,0,0,false)); assertEquals(0,h(u,2,2,0,false));
        assertTrue(u.abelianAnomalyIsNontrivial(0));
        LocalBRSTCohomology s=new LocalBRSTCohomology(2,LocalBRSTCohomology.su2(),2);
        assertTrue(s.differentialChecks().isEmpty());
        assertEquals(1,h(s,1,2,0,false)); assertEquals(1,h(s,2,1,0,false)); assertEquals(1,h(s,0,0,0,false)); assertEquals(0,h(s,1,0,0,false));
        // C^a dA^a alone is not a cocycle for a non-abelian index (the non-abelian completion is needed)
        assertFalse(s.abelianAnomalyIsCocycle(0));
    }
    @Test public void fourDimensionalAbelianAnomalySector(){
        LocalBRSTCohomology u=new LocalBRSTCohomology(4,LocalBRSTCohomology.abelian(1),4);
        LocalBRSTCohomology.Sector s=u.relativeCohomology(1,4,0,null);
        assertEquals(1442,s.dimension); assertEquals(1087,s.cocycles); assertEquals(1066,s.coboundaries); assertEquals(21,s.cohomology());
        assertEquals(20,h(u,0,4,0,false));
        assertEquals(3,h(u,1,4,0,true)); assertEquals(2,h(u,0,4,0,true));
        assertTrue(u.abelianAnomalyIsCocycle(0)); assertTrue(u.abelianAnomalyIsNontrivial(0));
    }
    @Test public void fourDimensionalSu2HasNoTorusInvariantAnomaly(){
        LocalBRSTCohomology s=new LocalBRSTCohomology(4,LocalBRSTCohomology.su2(),4);
        assertEquals(0,h(s,1,4,0,true)); assertEquals(2,h(s,0,4,0,true));
    }
    @Test public void sectorsBeyondTheJetBoundAreRefusedNotTruncated(){
        LocalBRSTCohomology u=new LocalBRSTCohomology(2,LocalBRSTCohomology.abelian(1),2);
        try { u.relativeCohomology(1,2,1,null); fail(); } catch(MathFailure f) { assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,f.kind()); }
        try { new LocalBRSTCohomology(3,LocalBRSTCohomology.abelian(1),2).abelianAnomalyCandidate(0); fail(); } catch(MathFailure f) { assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,f.kind()); }
        try { new LocalBRSTCohomology(4,LocalBRSTCohomology.su2(),4).relativeCohomology(1,4,0,null); fail(); } catch(MathFailure f) { assertEquals(MathFailure.Kind.IMPLEMENTATION_FAILURE,f.kind()); }
    }
}
