package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session84Premises;
import mathematics.topology.Session84StructGate;
import mathematics.topology.Session84TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 84 (T5341-T5510, SST-84 residue reduction, AD-46..AD-51) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow
 * transfer (DAOModuleFlow, "CCDRFinitePath.*-84"): Stream A (incidence, Pluecker, Cech, Groebner, GIT / Hilbert-Mumford / Kempf-Ness, deformation, extremal
 * principles, Jordan pair / Peirce, functional search), Stream B (theta frames, E8 branching, commutant, carrier search, index), Stream C (Clifford carrier,
 * deformation labels, unipotent transport, holonomy, Yukawa), Stream D (Chevalley bracket, theta characteristics k = 3, Z/5 grading), Block G (typed graph v19,
 * ledger, STRUCT84 matrix, SST-84 certificate, premise classes) and mutation tests. The slow operations census-84 (PR-NUM-4) and theta-char-84 k = 4 are
 * exercised by the export and the independent Python check, not here.
 */
public class Session84CriticalDerivationTest {
    static final ConcreteMathematics M = math();

    @Test public void streamAIncidenceAndGit() {                                                    // T5356-T5365
        RationalMatrix p = get(DAOModuleFlow.plucker84(M, v(0))); row(p, 5356, 84, 741, 741, 741, 84); row(p, 25356, 12, 12, 1, 360, 360, 360);
        row(get(DAOModuleFlow.clique84(M, v(0))), 5357, 84, 741, 741, 741, 741, 29, 29, 4, 4, 21);
        row(get(DAOModuleFlow.triangle84(M, v(0))), 5358, 84, 26, 13, 13, 0);
        row(get(DAOModuleFlow.cech84(M, v(0))), 5359, 84, 26, 13, 29, 0, 13);
        row(get(DAOModuleFlow.groebner84(M, v(0))), 5360, 7, 3, 4, 0);
        row(get(DAOModuleFlow.hmWeight84(M, v(0))), 5361, 84, 84, 6, 5, 13, 13);
        row(get(DAOModuleFlow.kempfNess84(M, v(0))), 5362, 4, 36, 5, 1, 6, 5, 1, 10, 1, 1);
        row(get(DAOModuleFlow.kempfNess84(M, v(1))), 5363, 3, 4, 80, 80, 1);
        row(get(DAOModuleFlow.deformStar84(M, v(0))), 5364, 84, 84, 84, 10, 4, 6, 9, 13);
        RationalMatrix e0 = get(DAOModuleFlow.extremal84(M, v(0))); row(e0, 5365, 8);                 // selections recorded before any A3 column
        RationalMatrix e1 = get(DAOModuleFlow.extremal84(M, v(1))); row(e1, 35365, 3, 1, 4);
        for (int i = 0; i < 8; i++) assertEquals("selection sha unchanged after the A3 join", "1", e1.get(i, 8).toString());
        rejects("mode", () -> get(DAOModuleFlow.extremal84(M, v(2))));
    }

    @Test public void streamAJordanAndTexts() {                                                     // T5381-T5384
        row(get(DAOModuleFlow.jordanPair84(M, v(0))), 5381, 40, 0, 0, 0, 0, 1, 1, 1);
        row(get(DAOModuleFlow.peirce84(M, v(0))), 5382, 84, 360, 360, 360, 234, 13, 13, 13);
        row(get(DAOModuleFlow.tripotentStar84(M, v(0))), 5383, 84, 13, 13, 1, 5, 1);
        row(get(DAOModuleFlow.functionalSearch84(M, v(0))), 5384, 2, 0);
    }

    @Test public void streamBFamily() {                                                             // T5397-T5405
        row(get(DAOModuleFlow.thetaFrame84(M, v(0))), 5397, 17, 2, 2, 0, 2, 0);
        RationalMatrix e = get(DAOModuleFlow.e8Branch84(M, v(0))); row(e, 15400, 5, 86, 81, 81, 3, 27, 27, 3, 1, 0);
        row(get(DAOModuleFlow.commutant84(M, v(0))), 5402, 19, 13, 6, 6, 1, 6, 1, 3, 3, 2, 1, 1, 1);
        RationalMatrix c = get(DAOModuleFlow.carrierSearch84(M, v(0))); row(c, 5404, 9, 0); row(c, 25404, 1, 0, 1, 1, 10, 16);
        row(get(DAOModuleFlow.index84(M, v(0))), 5405, 5, 1, 2, 1, 0);
    }

    @Test public void streamCFields() {                                                             // T5426-T5434
        row(get(DAOModuleFlow.cliffordCarrier84(M, v(0))), 5426, 84, 84, 0, 1, -1, 1, 2, 1);
        row(get(DAOModuleFlow.deformLabels84(M, v(0))), 5429, 11, 5, 1, 1, 0, 2, 3, 2, 2, -3, 1);
        row(get(DAOModuleFlow.unipotentTransport84(M, v(0))), 5431, 84, 772, 772, 772, 20, 9, 1);
        row(get(DAOModuleFlow.holonomy84(M, v(0))), 5432, 84, 678, 678, 9, 0, 0, 0);
        row(get(DAOModuleFlow.yukawaClifford84(M, v(0))), 5434, 0, 1, 360, 360, 741, 741);
    }

    @Test public void streamDDstrat() {                                                             // T5456-T5459
        row(get(DAOModuleFlow.chevalley84(M, v(0))), 5456, 4, 0);
        RationalMatrix t = get(DAOModuleFlow.thetaChar84(M, v(3))); row(t, 25457, 3, 22940, 25, 25, 0, 1, 17, 10691027489250L);
        row(get(DAOModuleFlow.thetaZ584(M, v(1))), 25459, 7, 5, 48, 50, 50, 50, 50, 248, 10, 5, 5, 10, 48, 2, 5);
    }

    @Test public void blockGGraphLedgerSst() {                                                      // T5354, T5476-T5498
        RationalMatrix g = get(DAOModuleFlow.typedGraph84(M, v(0, 1)));
        long[] t = {1636, 3756, 97, 0, 44, 4, 94, 0, 12}; for (int j = 0; j < t.length; j++) assertEquals("typed graph column " + j, String.valueOf(t[j]), g.get(0, j).toString());
        RationalMatrix r = get(DAOModuleFlow.typedGraph84(M, v(2, 0))); long[] rg = {0, 0, 0, 0, 0, 0, 1, 0};
        for (int j = 0; j < rg.length; j++) assertEquals("regression column " + j, String.valueOf(rg[j]), r.get(0, j).toString());
        row(get(DAOModuleFlow.premiseClasses84(M, v(0))), 97, 34, 51, 10, 2, 0, 1, 1, 0, 0);
        row(get(DAOModuleFlow.ledger84(M, v(0))), 29, 8, 1, 20, 14, 6, 4, 10, 14, 68, 60, 1);
        row(get(DAOModuleFlow.ledger84(M, v(2))), 84, 84, 84);
        RationalMatrix s = get(DAOModuleFlow.sst84Certificate(M, v(0)));
        row(s, 5477, 2, 14, 8, 1, 4, 10, 2, 12, 10, 4); row(s, 25477, 4, 2, 3, 1, 1, 1, 2); row(s, 5478, 68, 68, 68, 1, 1, 1);
        row(s, 5480, 6, 1, 6, 6, 6, 1, 6, 1); row(s, 5495, 1, 0, 0, 0, 1);
        int[] want = {6, 1, 6, 6, 6, 1, 6, 1}; for (int c = 0; c < 8; c++) assertEquals("STRUCT84 gate column " + c, want[c], Session84StructGate.status("P7.STRUCT84.GATE", c));
        for (int c = 0; c < 8; c++) { RationalMatrix m = get(DAOModuleFlow.struct84Matrix(M, v(c))); assertEquals("DSTRAT84 derived (scoped)", "0", m.get(m.rows() - 1, 1).toString()); assertEquals("DSTRAT84_FULL blocked", "6", m.get(m.rows() - 1, 2).toString()); }
        assertEquals("TARGET_SHAPED", Session84Premises.classOf("X.P_KN_DEG.P7"));
        rejects("column", () -> get(DAOModuleFlow.struct84Matrix(M, v(8))));
    }

    @Test public void mutationTests() {                                                             // T5500-T5503
        Session71TypedGraph g = Session84TypedGraph.spec(); Set<String> E = g.enabled(1);
        Set<String> noK = new HashSet<>(E); noK.remove("X.P_KN_DEG.P7"); assertTrue("GIT route needs the TARGET_SHAPED degree premise", g.eval(noK).status("P7.L4.git_route84") > 1);
        assertEquals("GIT route conditional with all extensions", 1, g.eval(E).status("P7.L4.git_route84"));
        assertTrue("P_KN_DEG not adopted (AD-51)", !g.author().contains("X.P_KN_DEG.P7"));
        assertTrue("k = 4 exact / k = 5 completeness stays blocked", g.eval(E).status("P7.DSTRAT84_FULL") > 1 && g.eval(E).status("P7.DSTRAT84") == 0);
        Set<String> noT = new HashSet<>(E); noT.remove("X.X_TENSOR.P7"); assertTrue("X_TENSOR is in every sufficient package", g.eval(noT).status("P7.STRUCT84.GATE") > 1);
        assertEquals("BLOCKED", Session71TypedGraph.STATUS[Session84StructGate.status("P7.STRUCT84.GATE", 0)]);
    }
}
