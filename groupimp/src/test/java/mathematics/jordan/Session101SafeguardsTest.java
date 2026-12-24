package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalVector;
import mathematics.linear.SymmetricTensorSelection;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import mathematics.topology.S100Results.*;
import mathematics.topology.EventResults.ConstraintPreservationResult;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** S101 scoped regression suite. Executed successfully using the provisioned JDK/Maven outside PATH.
 * Production slices use the existing registered operations, MathTool and typed100 graph.
 * Direct helper calls below are unit tests only, for missing-data and exact matrix cases not expressible by the legacy vector schema.
 */
public class Session101SafeguardsTest {
    static final ConcreteMathematics M = new ConcreteMathematics();
    static Rational q(long n, long d) { return Rational.of(n, d); }
    static RationalVector v(long... xs) { Rational[] a = new Rational[xs.length]; for (int i=0;i<a.length;i++) a[i]=Rational.of(xs[i]); return new RationalVector(a); }
    static <T> T op(String id, RationalVector x) { return DAOModuleFlow.typed100(M,id,x); }
    static void rejects(Runnable r) { try { r.run(); fail("must reject"); } catch (RuntimeException expected) { assertNotNull(expected); } }
    static Rational[][] diag(long... xs) { Rational[][] a=SymmetricTensorSelection.zero(xs.length,xs.length); for(int i=0;i<xs.length;i++) a[i][i]=Rational.of(xs[i]); return a; }
    static SourceFrameSelectionResult sf(Rational[][] g,Rational[][] u,Rational[][] f) { SourceFrameSelectionResult r=OccupancySelectionTheory.sourceFrame("unit-source-frame",g,u,f,"FIXTURE"); assertTrue(r.status(),r.valid()); return r; }

    @Test public void distinctMissingInputsThroughMathTool() {
        SourceFrameSelectionResult f=op("fold-source-frame-selection",v(2,0,1,2,0,0));
        SourceFrameSelectionResult u=op("fold-source-frame-selection",v(2,1,1,2,0,1,1,0,0,1));
        SourceFrameSelectionResult both=op("fold-source-frame-selection",v(2,1,1,2,0,0));
        assertTrue(f.valid()); assertTrue(u.valid()); assertTrue(both.valid());
        assertTrue(f.status().startsWith("SOURCE_FRAME_DATA_ABSENT"));
        assertTrue(u.status().startsWith("OCCUPANCY_TENSOR_ABSENT"));
        assertTrue(both.status().startsWith("FRAME_AND_TENSOR_ABSENT"));
        assertFalse(f.has("q_frame")); assertFalse(u.has("q_frame")); assertFalse(both.has("q_frame"));
    }
    @Test public void nonEigenframeCanAttainMinimum() {
        Rational[][] f={{Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.ZERO,q(3,5),q(4,5)},{Rational.ZERO,q(-4,5),q(3,5)}};
        SourceFrameSelectionResult r=sf(diag(1,1,1),diag(1,2,3),f);
        assertFalse(r.z("eigenframe")); assertTrue(r.z("frame_attains_lambda_min"));
        assertTrue(r.status().contains(" = lambda_min ")); assertFalse(r.status().contains(" > lambda_min "));
        assertFalse(r.z("q_frame_identified_with_q_sel"));
    }
    @Test public void strictFrameCaseAndMetricSharp() {
        Rational[][] f={{q(3,5),q(4,5)},{q(-4,5),q(3,5)}};
        SourceFrameSelectionResult s=sf(diag(1,1),diag(1,3),f);
        assertFalse(s.z("frame_attains_lambda_min")); assertTrue(s.status().contains(" > lambda_min "));
        Rational[][] nonEuclideanFrame={{q(1,2),Rational.ZERO},{Rational.ZERO,Rational.ONE}};
        SourceFrameSelectionResult g=sf(diag(4,1),diag(4,3),nonEuclideanFrame);
        assertTrue(g.z("frame_attains_lambda_min")); assertEquals("1",g.s("lambda_min"));
    }
    @Test public void rejectIncompleteAndNonUnitFrames() {
        rejects(()->sf(diag(1,1),diag(1,3),new Rational[][]{{Rational.ONE,Rational.ZERO}}));
        rejects(()->sf(diag(1,1),diag(1,3),new Rational[][]{{q(2,1),Rational.ZERO},{Rational.ZERO,Rational.ONE}}));
        rejects(()->sf(diag(1,-1),diag(1,3),diag(1,1)));
    }
    @Test public void comparatorQueueDoesNotFireOrChooseTie() {
        for(int flag=0;flag<=1;flag++) {
            BurstResult b=op("cascade-burst",v(4,1,2,3,5,3,flag));
            assertTrue(b.valid()); assertEquals(DerivationProvenance.EXTERNAL_COMPARATOR,b.provenance());
            assertEquals(0,b.i("q_burst")); assertTrue(b.list("events").isEmpty());
            assertEquals(2,b.i("candidate_word_length")); assertFalse(b.z("queue_semantics_complete"));
        }
        BurstResult tie=op("cascade-burst",v(3,1,1,2,3,1));
        assertEquals(0,tie.i("candidate_word_length")); assertTrue(tie.status().contains("TIE"));
        rejects(()->op("cascade-history",v(4,1,2,3,5,3)));
        rejects(()->op("cascade-endpoint",v(3,1,1,2,3)));
    }
    @Test public void fieldCountsAreNotFullEquivalence() {
        DirectBurstResult d=op("cascade-direct-vs-burst",v(10,6));
        assertTrue(d.valid()); assertTrue(d.status().startsWith("FIELD_CONTENT_EQUAL"));
        assertFalse(d.status().contains("HARD_CORE_INDISTINGUISHABLE"));
        rejects(()->op("cascade-capacity-ratio",v(1,2,0,0)));
    }
    @Test public void registeredResetTransportNeverReportsPreStateAsPostState() {
        ConstraintPreservationResult r=(ConstraintPreservationResult) DAOModuleFlow.algebra100(M,M.finiteVectors,Session100Pipeline.i1off(),"ConstrainedEvolutionSystem.kasner-scalar-system","reset-constraint-transport");
        assertTrue(r.valid()); assertTrue(r.status().startsWith("RESET_TRANSPORT_NOT_DERIVED"));
        assertFalse(r.z("transport_derived")); assertFalse(r.z("pre_fold_used_as_post_fold")); assertFalse(r.z("preserved"));
    }
    @Test public void nonuniformCounterexampleIsExact() {
        Rational[] L={q(1,1),q(2,1),q(3,1)},lo={Rational.ZERO,Rational.ZERO,Rational.ZERO},hi={q(1,1),q(1,10),q(3,1)};
        OccupancySelectionTheory.Model m=new OccupancySelectionTheory.Model(L,0,Collections.singletonList(new OccupancySelectionTheory.Piece(q(10,1),lo,hi)));
        Rational[][] u=OccupancySelectionTheory.tensor(m);
        assertEquals(q(300,1001),u[0][0]); assertEquals(q(3,1001),u[1][1]); assertEquals(q(2700,1001),u[2][2]);
        assertEquals(q(6,11),OccupancySelectionTheory.phi(L)[0]); assertEquals(q(3,11),OccupancySelectionTheory.phi(L)[1]);
    }
}
