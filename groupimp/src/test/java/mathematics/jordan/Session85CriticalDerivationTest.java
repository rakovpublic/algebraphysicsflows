package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session85StructGate;
import mathematics.topology.Session85TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 85 (T5511-T5680, AD-52..AD-57) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow,
 * "CCDRFinitePath.*-85"): Stream T (dimensional transition), Block C (U85-CX, moment maps, derived incidence), Block D (highest weights, Tannaka, quiver,
 * K-theory, ISO_CARRIER, census), Block E (bundle, holonomy, deformation), Block F (Z/5 little Weyl group) and Block G (gate v20, ledger, SST-85), with negative
 * (malformed-input) and mutation tests. theta-k4-85 (about 150 s) is exercised by the export and the independent Python check, not here.
 */
public class Session85CriticalDerivationTest {
    static final ConcreteMathematics M = math();

    @Test public void streamT() {                                                                    // T5526-T5540
        RationalMatrix tr = get(DAOModuleFlow.trigger85(M, v(0))); row(tr, 15528, 1708, 1708, 1708, 0, 0);
        row(get(DAOModuleFlow.selector85(M, v(1))), 25530, 84, 81, 3, 38, 81, 81);
        row(get(DAOModuleFlow.eigmult85(M, v(0))), 15531, 2, 2, 3, 3, 1);
        row(get(DAOModuleFlow.isoBox85(M, v(2))), 5532, 2, 2, 28, 3, 7);
        row(get(DAOModuleFlow.retrigger85(M, v(0))), 5533, 18004, 18004, 0);
        row(get(DAOModuleFlow.successor85(M, v(0))), 15536, 2, 2, 0, 0, 0, -1, 1);
        RationalMatrix tt = get(DAOModuleFlow.streamTTerminal85(M, v(0))); row(tt, 15540, 3, 0, 0, 1); row(tt, 5540, 1, 1, 1, 0, 1, 1, 4, 1, 3, 4, 4, 5);
        rejects("selector-85 needs [0|1|2]", () -> get(DAOModuleFlow.selector85(M, v(7))));
        rejects("extents must be positive", () -> get(DAOModuleFlow.isoBox85(M, v(1, 2, 1, 0))));
    }

    @Test public void blockCSelection() {                                                            // T5561-T5570
        RationalMatrix cx = get(DAOModuleFlow.u85cx85(M, v(0))); row(cx, 15561, 10); rowAt(cx, 5561, 0, 0, 4, 6, 4, 4, 1, 3, 4, 4, 4, 0);
        RationalMatrix mm = get(DAOModuleFlow.momentMap85(M, v(0))); row(mm, 15562, 0, 84, 84, 84, 84, 84, 0); rowAt(mm, 15562, 1, 1, 84, 84, 84, 84, 84, 0);
        row(mm, 35562, 1, "14/5", "24/5", 3); row(mm, 25562, 84, 0, 1, 5);
        row(get(DAOModuleFlow.schemeIncidence85(M, v(0))), 15564, 84, 84, 29, 13);
        row(get(DAOModuleFlow.derivedTor85(M, v(0))), 15565, 84, 84, 29);
        RationalMatrix d = get(DAOModuleFlow.derivedDescent85(M, v(0))); row(d, 5566, 0, 4, 4, 1); row(d, 5568, 720, 1, 14); row(d, 5567, 0, 4, 0, 4, 4, 7, 7);
        rejects("takes [] or [0]", () -> get(DAOModuleFlow.momentMap85(M, v(1))));
    }

    @Test public void blockDMatter() {                                                               // T5581-T5595
        RationalMatrix w = get(DAOModuleFlow.weights85(M, v(0))); row(w, 15581, 0, 16, 16, 16, 1); rowAt(w, 15581, 3, 3, 45, 45); rowAt(w, 15581, 5, 5, 120, 120);
        row(w, 25581, 0, 3, 256); rowAt(w, 25581, 1, 1, 3, 256); rowAt(w, 25581, 2, 2, 2, 160); row(w, 35581, 4, 4); for (int i = 0; i < 4; i++) rowAt(w, 45581, i, i, null, 6, 60303020101L, 6, 1);
        RationalMatrix t = get(DAOModuleFlow.tannaka85(M, v(0))); row(t, 5582, 0, 612, 2560, 565, 565, 565, 47, 47, 47, 47, 1); rowAt(t, 5582, 1, 1, 612, 2660, 566, 566, 566, 46, 46, 46, 46, 1);
        RationalMatrix q = get(DAOModuleFlow.quiver85(M, v(0))); for (int i = 0; i < 4; i++) rowAt(q, 15584, i, i, 6, 22, 0, 2, -16, -116);
        RationalMatrix k = get(DAOModuleFlow.ktheory85(M, v(0))); row(k, 5585, 0, 1920, 120, 16, 10, 8, 1); rowAt(k, 5585, 1, 1, 120, 12, 10, 6, 5, 0);
        rowAt(k, 5586, 10, 0, 0, 0, 0, 0); rowAt(k, 5586, 15, 0, 5, 16, 16, 0); rowAt(k, 5586, 0, 0, -10, 28314, 28314, 0);
        row(get(DAOModuleFlow.specseq85(M, v(0))), 5587, 3, 0, 1);
        RationalMatrix iso = get(DAOModuleFlow.isoCarrier85(M, v(0))); row(iso, 15588, 11, 1, 2); rowAt(iso, 5588, 1, 1, 1, 1, 0);
        RationalMatrix c = get(DAOModuleFlow.census85(M, v(0))); row(c, 15595, 9, 0, 0);
    }

    @Test public void blockEGauge() {                                                                // T5606-T5617
        RationalMatrix b = get(DAOModuleFlow.bundle85(M, v(0))); for (int i : rows(b, 5606)) assertEquals("vertex stabiliser = parabolic", "35", b.get(i, 6).toString());
        for (int i : rows(b, 25606)) assertEquals("single-chart triangle cocycles trivial", b.get(i, 2), b.get(i, 3)); for (int i : rows(b, 5613)) assertEquals("gauge law", "0", b.get(i, 3).toString());
        RationalMatrix h = get(DAOModuleFlow.holonomyCx85(M, v(0))); row(h, 5607, 0, 3, 3, 3); rowAt(h, 5607, 6, 6, 15, 15, 15);
        for (int i : rows(h, 15608)) if (h.get(i, 2).toString().equals("0") || h.get(i, 2).toString().equals("1")) assertEquals("single-chart holonomy trivial", "0", h.get(i, 4).toString());
        row(h, 15608, 0, 0, 3, 0); rowAt(h, 15608, 2, 0, 2, 3, 3, 0, 0);
        RationalMatrix s = get(DAOModuleFlow.selbDerived85(M, v(0))); row(s, 5611, 0, 4, 6, 31, 17, 14, 6); row(s, 15611, 0, 0);
        RationalMatrix g = get(DAOModuleFlow.gaugeTerminal85(M, v(0))); row(g, 5614, 1); row(g, 5615, 1, 1);
        RationalMatrix cw = get(DAOModuleFlow.chernWeil85(M, v(0))); row(cw, 5609, 1, 1); row(cw, 5610, 1, 2);
    }

    @Test public void blockFDStrat() {                                                               // T5627-T5628
        RationalMatrix z = get(DAOModuleFlow.thetaZ5Weyl85(M, v(0))); row(z, 5627, 30, 1, 1, 48, 2, 600, 48, 20, 30, 1);
        row(z, 15627, 0, 0, 0, 0, 0, 0, 0, 0, 1, 7, 1); row(z, 25627, 48, 50, 48, 50); row(z, 5628, 2, 20, 30, 0, 0, 1);
    }

    @Test public void blockGGate() {                                                                 // T5641-T5650
        RationalMatrix g = get(DAOModuleFlow.typedGraph85(M, v(0, 0))); assertEquals("violations", "0", g.get(0, 3).toString()); assertEquals("pre-85 unchanged", "0", g.get(0, 7).toString());
        assertEquals("one firewalled transition node", "1", g.get(0, 9).toString());
        RationalMatrix r = get(DAOModuleFlow.typedGraph85(M, v(2, 0))); long[] exp = {0, 0, 0, 0, 0, 0, 1, 0, 0}; for (int j = 0; j < exp.length; j++) assertEquals("regression " + j, String.valueOf(exp[j]), r.get(0, j).toString());
        RationalMatrix l = get(DAOModuleFlow.ledger85(M, v(0))); assertEquals("conditional-on-ISO_CARRIER atoms", "3", l.get(0, 12).toString());
        RationalMatrix s = get(DAOModuleFlow.sst85Certificate(M, v(0))); row(s, 25477, 4, 2, 3, 1, 1, 1); row(s, 5495, 0, 0, 0, 0, 1);
        RationalMatrix pc = get(DAOModuleFlow.premiseClasses85(M, v(0))); assertEquals("unclassified", "0", pc.get(0, 5).toString()); assertEquals("adopted S85 premises", "0", pc.get(0, 9).toString());
        rejects("Supply [query, mode]", () -> get(DAOModuleFlow.typedGraph85(M, v(0))));
    }

    @Test public void formalExportAndPromptNamedOperations() {                                      // T5599, T5619, T5635, T5656-T5659, T5664
        RationalMatrix f = get(DAOModuleFlow.formalExport85(M, v(0))); row(f, 5657, 59049, 0); row(f, 5658, 5, 4); rowAt(f, 5658, 1, 8, 1);
        for (int i : rows(f, 5659)) if (f.get(i, 1).toString().equals("2")) { long l1 = Long.parseLong(f.get(i, 2).toString()), l2 = Long.parseLong(f.get(i, 3).toString()), l3 = Long.parseLong(f.get(i, 4).toString()), m = Long.parseLong(f.get(i, 6).toString());
            long sgn = Long.signum(l2 * l2 - l1 * l3); assertTrue("box criterion: argmin set of I2", sgn > 0 ? (m & 1) != 0 : sgn < 0 ? (m & 4) != 0 : (m & 5) == 5); }
        assertEquals(get(DAOModuleFlow.ktheory85(M, v(0))).toString(), get(DAOModuleFlow.chiralKernel85(M, v(0))).toString());
        assertEquals(get(DAOModuleFlow.chernWeil85(M, v(0))).toString(), get(DAOModuleFlow.bordism85(M, v(0))).toString());
        assertEquals(get(DAOModuleFlow.typedGraph85(M, v(0, 0))).toString(), get(DAOModuleFlow.gateV20(M, v(0, 0))).toString());
        RationalMatrix e = get(DAOModuleFlow.exportSession85(M, v(0))); assertTrue(rows(e, 5664).size() >= 34);
        rejects("takes [] or [0]", () -> get(DAOModuleFlow.formalExport85(M, v(2))));
        rejects("Supply [column]", () -> get(DAOModuleFlow.struct85MatrixAlias(M, v())));
    }

    @Test public void mutationTests() {                                                              // T5661-T5664
        Session71TypedGraph g = Session85TypedGraph.spec(); Set<String> E = g.enabled(1);
        Set<String> noI = new HashSet<>(E); noI.remove("X.ISO_CARRIER.P7");
        assertTrue("completeW reachable with all extensions", g.eval(E).status("P7.L5.s6_completew85") <= 1);
        assertTrue("ISO_CARRIER not adopted (AD-57)", !g.author().contains("X.ISO_CARRIER.P7"));
        assertTrue("k = 5 orbit classification stays open", g.eval(E).status("P7.DSTRAT85_FULL") > 1 && g.eval(E).status("P7.DSTRAT85") == 0);
        Set<String> noT = new HashSet<>(E); noT.remove("X.X_TENSOR.P7"); assertTrue("X_TENSOR is in every sufficient package", g.eval(noT).status("P7.STRUCT85.GATE") > 1);
        assertEquals("BLOCKED", Session71TypedGraph.STATUS[Session85StructGate.status("P7.STRUCT85.GATE", 0)]);
        assertEquals("transition node has no dependants (regression column 8)", "0", get(DAOModuleFlow.typedGraph85(M, v(2, 0))).get(0, 8).toString());
    }
}
