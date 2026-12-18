package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session83Premises;
import mathematics.topology.Session83StructGate;
import mathematics.topology.Session83TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 83 (T5171-T5340, structural mode, AD-40..AD-45) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer
 * (DAOModuleFlow, "CCDRFinitePath.*-83"): Block B (U83, line-span theorem, Gamma / R1 analysis, Curie), Block C (Levi summands, tau ladder, folds, dictionary search,
 * CHR readings), Block E (G_fam, census, carrier test), Block F (theta character, characteristics), Blocks D/G (typed graph v18, gate matrix, ledger, SST-83
 * certificate, premise classes) and mutation tests.
 */
public class Session83CriticalDerivationTest {
    static final ConcreteMathematics M = math();

    @Test public void blockBUniverseAndLineSpan() {                                                // T5186-T5203
        row(get(DAOModuleFlow.universeU83Finite83(M, v(0))), 5189, 86, 84, 13, 24, 0, 11);
        row(get(DAOModuleFlow.universeU83Finite83(M, v(1))), 5186, 84, 84, 84, 84, 0);                   // line-span theorem: no violation on 84 T_nat models
        RationalMatrix nf = get(DAOModuleFlow.universeU83Finite83(M, v(2))); rowAt(nf, 5190, 0, 1, 2, 1, 1); rowAt(nf, 5190, 2, 3, 17, 6, 11); rowAt(nf, 5190, 3, 4, 38, 15, 23);
        RationalMatrix g = get(DAOModuleFlow.universeU83Finite83(M, v(3)));
        row(g, 5193, 84, 20, 16, 1, 0, 3, 3, 1, 1, 4, 2, 0, 1, 0); row(g, 5194, 84, 20, 0, 16, 0, 1); row(g, 5196, 1842, 0, 0, 84, 84);
        row(get(DAOModuleFlow.universeU83Finite83(M, v(4))), 5203, 84, 84, 13, 84);                     // CURIE is R1-equivalent to A3
        rejects("mode", () -> get(DAOModuleFlow.universeU83Finite83(M, v(9))));
    }

    @Test public void blockCSummandsTauFolds() {                                                   // T5187-T5221
        row(get(DAOModuleFlow.sigmaSummand83(M, v(0))), 5187, 3, 8, 6, 2, 6, 6);
        row(get(DAOModuleFlow.sigmaSummand83(M, v(1))), 5188, 6, 6, 6, 0, 0);
        RationalMatrix cr = get(DAOModuleFlow.sigmaSummand83(M, v(2))); row(cr, 5200, 8, 8, 1, 0); rowAt(cr, 15200, 0, 0, 1, -1, 2);   // loop = cross-ratio; harmonic -1
        row(get(DAOModuleFlow.sigmaSummand83(M, v(3))), 5201, 6, 6); row(get(DAOModuleFlow.sigmaSummand83(M, v(4))), 5202, 3, 0, 0);
        row(get(DAOModuleFlow.foldReflect83(M, v(0))), 5210, 6, 6, 1, 0, 0);
        row(get(DAOModuleFlow.foldPair83(M, v(0))), 5211, 9, 9, 9, 9, 9, 0);                           // fold-plane theorem on D0..D4
        row(get(DAOModuleFlow.foldPair83(M, v(1))), 5213, 7, 7, 7, 2, 1, 7);
        row(get(DAOModuleFlow.foldPair83(M, v(2))), 5214, 4, 4, 10, 1);
        row(get(DAOModuleFlow.foldPair83(M, v(3))), 5220, 4, 1, 1, 0, 1, 1);                           // patching countermodel: union not A3
        row(get(DAOModuleFlow.foldStar83(M, v(0))), 5215, 10, 5, 4, 0, 0, 5);
        RationalMatrix d = get(DAOModuleFlow.dictionarySearch83(M, v(0))); row(d, 5208, 2, 1, 0, 0); rowAt(d, 15208, 0, 0, 1, 865, 50, 26, 2, 1);
        row(get(DAOModuleFlow.chrReading83(M, v(0))), 5209, 6, 0, 1, 3, 1);                           // no NATIVE_A3 reading
    }

    @Test public void blockEFamilies() {                                                           // T5256-T5279
        row(get(DAOModuleFlow.gfamGrammar83(M, v(0))), 5258, 34560, 20, 1, 264, 200, 33464, 0, 1, 1, 1);
        RationalMatrix w = get(DAOModuleFlow.gfamGrammar83(M, v(1))); row(w, 5261, 15, 0); for (int i : rows(w, 15261)) assertEquals("no weaker candidate sufficient", "0", w.get(i, 3).toString());
        row(get(DAOModuleFlow.gfamGrammar83(M, v(2))), 5264, 48, 48, 1, 20);
        row(get(DAOModuleFlow.gfamGrammar83(M, v(3))), 5270, 1, 1);
        RationalMatrix ind = get(DAOModuleFlow.gfamGrammar83(M, v(4))); row(ind, 5271, 1); rowAt(ind, 15271, 2, 2, 20, 0, 0);   // SPINZ4 entailed by D0_EQ_M
        row(get(DAOModuleFlow.familyCensus83(M, v(0))), 5264, 14, 11057418654996L);
        row(get(DAOModuleFlow.familyCensus83(M, v(1))), 5265, 2, 0, 1);                                // two entries equal 3, no carrier
        row(get(DAOModuleFlow.familyCensus83(M, v(2))), 5267, 3, 0, 27);
    }

    @Test public void blockFTheta() {                                                              // T5281-T5300
        RationalMatrix c = get(DAOModuleFlow.thetaCharacter83(M, v(0))); row(c, 5281, 4);
        rowAt(c, 15281, 3, 4, 240, 8, 40, 40, 30, 20, 10, 4, 1, 8);
        RationalMatrix w = get(DAOModuleFlow.thetaCharacter83(M, v(1))); long[] o = {16, 216, 4032, 241920}; for (int k = 1; k <= 4; k++) rowAt(w, 15284, k - 1, k, o[k - 1]);
        RationalMatrix k = get(DAOModuleFlow.thetaCharacteristic83(M, v(0))); rowAt(k, 15282, 2, 3, 17, 5, 4032, 2187, 1); row(k, 5282, 1, 0);
    }

    @Test public void blocksDGGraphLedgerSst() {                                                   // T5236-T5255, T5301-T5330
        RationalMatrix g = get(DAOModuleFlow.typedGraph83(M, v(0, 1)));
        long[] t = {1542, 3502, 96, 0, 44, 4, 90, 0, 12}; for (int j = 0; j < t.length; j++) assertEquals("typed graph column " + j, String.valueOf(t[j]), g.get(0, j).toString());
        RationalMatrix r = get(DAOModuleFlow.typedGraph83(M, v(2, 0))); assertEquals("pre-83 nodes unchanged", "0", r.get(0, 0).toString());
        for (int j = 1; j < 6; j++) assertEquals("regression column " + j, "0", r.get(0, j).toString()); assertEquals("1", r.get(0, 6).toString()); assertEquals("0", r.get(0, 7).toString());
        row(get(DAOModuleFlow.premiseClasses83(M, v(0))), 96, 34, 50, 10, 2, 0, 2, 2, 0, 0);
        row(get(DAOModuleFlow.ledger83(M, v(0))), 28, 7, 1, 20, 14, 0, 3, 3, 2, 12, 60, 20, 7, 0);
        RationalMatrix s = get(DAOModuleFlow.sst83Certificate(M, v(0)));
        row(s, 5322, 60, 52, 60, 1, 1); row(s, 5323, 60, 15, 60, 1, 1); row(s, 5325, 1, 6, 6, 6, 1); row(s, 5326, 2, 7, 0, 0, 0);
        RationalMatrix au = get(DAOModuleFlow.struct83Gate(M, v(0))), full = get(DAOModuleFlow.struct83Gate(M, v(7))), sel = get(DAOModuleFlow.struct83Gate(M, v(8))), fam = get(DAOModuleFlow.struct83Gate(M, v(9))), chr = get(DAOModuleFlow.struct83Gate(M, v(5)));
        for (int i = 0; i < 4; i++) for (int c = 1; c <= 15; c++) assertEquals("author BLOCKED", "6", au.get(i, c).toString());
        for (int c = 1; c <= 15; c++) { assertEquals("Lambda_gen^- + [SEL] + [FAM] CONDITIONAL", "1", full.get(1, c).toString()); assertEquals("D_FOLD + H_UNIQUE replaces [SEL]", "1", chr.get(1, c).toString()); }
        assertEquals("[FAM] necessary", "6", sel.get(1, 12).toString()); assertEquals("[SEL] necessary", "6", fam.get(1, 12).toString());
        assertEquals("D-STRAT83 DERIVED (scoped) in its own row", "0", full.get(4, 1).toString()); assertEquals("D-STRAT complete BLOCKED", "6", full.get(4, 2).toString());
        assertEquals("TARGET_SHAPED", Session83Premises.classOf("X.D_FOLD.P7")); assertEquals("TARGET_SHAPED", Session83Premises.classOf("X.H_UNIQUE.P7"));
        rejects("column", () -> get(DAOModuleFlow.struct83Gate(M, v(10))));
    }

    @Test public void mutationTests() {                                                            // T5331-T5335
        Session71TypedGraph g = Session83TypedGraph.spec(); Set<String> E = g.enabled(1);
        Set<String> noH = new HashSet<>(E); noH.remove("X.H_UNIQUE.P7"); assertTrue("D_FOLD without H_UNIQUE does not select", g.eval(noH).status("P7.L4.chr_route83") > 1);
        Set<String> noD = new HashSet<>(E); noD.remove("X.D_FOLD.P7"); assertTrue("H_UNIQUE without D_FOLD does not select", g.eval(noD).status("P7.L4.chr_route83") > 1);
        assertTrue("no Session 83 premise adopted", !g.author().contains("X.D_FOLD.P7") && !g.author().contains("X.H_UNIQUE.P7"));
        assertTrue("dim N = 3 is a coincidence node without dependants", g.eval(E).status("COIN.dimN3_83") >= 0);
        assertTrue("k = 3, 4 completeness stays blocked", g.eval(E).status("P7.DSTRAT83_FULL") > 1 && g.eval(E).status("P7.DSTRAT83") == 0);
        assertEquals("BLOCKED", Session71TypedGraph.STATUS[Session83StructGate.status("P7.STRUCT83.GATE", 6)]);
    }
}
