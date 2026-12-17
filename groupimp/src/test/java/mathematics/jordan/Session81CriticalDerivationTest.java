package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session81Premises;
import mathematics.topology.Session81StructGate;
import mathematics.topology.Session81TypedGraph;
import org.junit.Test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 81 (T4831-T5000, structural mode, AD-28..AD-33) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow
 * transfer (DAOModuleFlow, "CCDRFinitePath.*-81"). Block B (Clifford annihilators, pair theorem, CA-A3, CA-Sigma, Clifford folds, native-map inventory),
 * Block C (D-STRAT remainder), Block D (finite / lattice / geometric family index), Block E (sedenion Cl(10)-S3 reproduction, triality, E8 screens),
 * Block H (typed graph v16, STRUCT81 gate with the S6 split, antichains, premise classes) and mutation tests. Lattice size 6 is exported, not tested (runtime).
 */
public class Session81CriticalDerivationTest {
    static final ConcreteMathematics M = math();

    @Test public void blockBCliffordAnnihilators() {                                              // T4846, T4847, T4870
        RationalMatrix a = get(DAOModuleFlow.annihilator81(M, v(0)));
        row(a, 4846, 0, 10, 1, 0, 1, 1, 0);                                                                 // Clifford defects 0, dim L_x = 5 / Ann = [x] for pure x
        for (int k = 0; k < 3; k++) rowAt(a, 14846, k, k + 1, 0, 1, 8, 0, 0, 0);                              // non-pure: L_x a line, Ann of dim 8
        row(a, 24846, 1, 8, 1, 1, 1, 0, 0);                                                                 // isotropic n: rank M(n) = 8, nilpotent
        RationalMatrix p = get(DAOModuleFlow.annihilator81(M, v(1)));
        row(p, 4847, 16, 1, 3, 1, 1, 1); row(p, 14847, 1, 0, 5, 1, 1, 0); rowAt(p, 14847, 1, 5, 1, 1, 0, 0, 0); rowAt(p, 14847, 2, 10, 2, 3, 1, 0, 0);
        row(get(DAOModuleFlow.annihilator81(M, v(2))), 24847, 15, 15, 0, 0, 0, 3, 6, 6);                     // 15 random pure pairs, 0 violations
        rejects("mode", () -> get(DAOModuleFlow.annihilator81(M, v(3))));
    }

    @Test public void blockBCaA3AndProfiles() {                                                    // T4848, T4849, T4851, T4859
        RationalMatrix c = get(DAOModuleFlow.caA381(M, v(0)));
        assertEquals(10, rows(c, 4848).size()); for (int i : rows(c, 14848)) assertEquals("Ann(N_j) = span(w_p, w_j)", "2", c.get(i, 2).toString());
        row(c, 24848, 3, 3, 0);
        RationalMatrix s = get(DAOModuleFlow.caA381(M, v(1)));
        row(s, 34848, 1, 3, 1, 1, 3, 1, 1, 1); rowAt(s, 34848, 1, 2, 4, 0, 0, 1, 0, 0, 1); rowAt(s, 34848, 2, 3, 0, 2, 0, -1, 1, 1, 1); rowAt(s, 34848, 3, 4, 4, 0, 0, 2, 0, 0, 1);
        row(s, 14851, 4, 2, 2, 2, 1, 4, 2, 0);                                                              // plane star: pencil of N, common 2-plane
        row(get(DAOModuleFlow.caA381(M, v(2))), 4849, 34, 1, 2, 7, 23, 0);
        RationalMatrix g = get(DAOModuleFlow.caA381(M, v(3))); row(g, 24849, 1, 2, 3, 3); rowAt(g, 24849, 1, 2, 3, 1, 3); rowAt(g, 24849, 2, 3, 4, 0, 3);
        RationalMatrix r = get(DAOModuleFlow.caA381(M, v(4))); row(r, 44859, 1, 1, 2, 0, 1, 2, 1); rowAt(r, 44859, 3, 2, 1, 2, 0, 1, 2, 0);
    }

    @Test public void blockBCaSigma() {                                                            // T4850, T4878
        RationalMatrix s = get(DAOModuleFlow.caSigma81(M, v(0)));
        row(s, 4850, 6, 3, 2, 1, 14, 14, 14, 30, 30, 24, 2, 2, 2, 0, 13, 12, 1, 12, 1);
        row(s, 14850, 0, 2, 14, 1, 1, 1, 30, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0); rowAt(s, 14850, 2, 2, 5, 14, 1, 1, 1, 24, 0, 0, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0);
        row(get(DAOModuleFlow.caSigma81(M, v(1))), 4878, 14, 11, 6, 3, 8, 6, 1, 1);
    }

    @Test public void blockBCliffordFoldsAndNativeMap() {                                         // T4852-T4858, T4866
        RationalMatrix f = get(DAOModuleFlow.cliffordFold81(M, v(0))); row(f, 4852, 13, 13, 13, 1, 1, 0, 0);
        RationalMatrix b = get(DAOModuleFlow.cliffordFold81(M, v(1))); row(b, 14853, 7, 1, 3, 1); row(b, 24853, 6, 6, 6, 0);
        RationalMatrix z = get(DAOModuleFlow.cliffordFold81(M, v(2))); row(z, 34852, 4, 4); row(z, 44852, 1, 8); row(z, 54852, 1, 1);
        RationalMatrix st = get(DAOModuleFlow.cliffordFold81(M, v(3))); row(st, 4856, 1, 4, 4, 4, 2); rowAt(st, 4856, 1, 2, 4, 4, 4, 4);
        RationalMatrix n = get(DAOModuleFlow.nativeMap81(M, v(0)));
        row(n, 14854, 1, 45, 1, 0, 0, 0, 0); rowAt(n, 14854, 1, 2, 26, 2, 0, 1, 0, 0); rowAt(n, 14854, 2, 3, 14, 4, 0, 1, 1, 1); row(n, 4854, 1, 1, 1, 0, 0, 0, 0);
        RationalMatrix q = get(DAOModuleFlow.nativeMap81(M, v(1))); row(q, 24866, 1, 5, 0, 0); rowAt(q, 24866, 1, 2, 10, 1, 1);
    }

    @Test public void blockBCatalogueHasNoA0TypedFoldNormal() throws Exception {                  // T4854 (PR-NATSRC-2 inventory)
        BufferedReader r = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("/mathematics/concrete-catalog.tsv"), "UTF-8")); String line; int ops = 0, a0 = 0;
        while ((line = r.readLine()) != null) { if (!line.startsWith("CCDRFinitePath.")) continue; ops++; String nm = line.split("\t")[0].toLowerCase(Locale.ROOT);
            if ((nm.contains("fold") && nm.contains("normal")) || nm.contains("a0-vector") || nm.contains("fold-to-a0")) a0++; }
        r.close(); assertTrue(ops > 100); assertEquals("no registered operation outputs an A0-typed fold normal", 0, a0);
    }

    @Test public void blockCDstratRemainder() {                                                   // T4876, T4877, T4883
        row(get(DAOModuleFlow.dstratRemainder81(M, v(0))), 4876, 35, 25, 10, 1, 24, 1, 10, 10, 0, 5, 1);
        RationalMatrix o = get(DAOModuleFlow.dstratRemainder81(M, v(1)));
        row(o, 14876, 1, 1, 1, 16, 6, 9); rowAt(o, 14876, 1, 1, 2, 0, 19, 9, 9);
        int[] dim = {0, 9, 16, 21, 24, 24, 24, 21, 16, 9, 0}; for (int k = 0; k <= 10; k++) { RationalMatrix x = o; int i = rows(x, 24876).get(k); assertEquals(String.valueOf(dim[k]), x.get(i, 2).toString()); assertEquals(k == 5 ? "1" : "0", x.get(i, 4).toString()); }
        RationalMatrix h = get(DAOModuleFlow.dstratRemainder81(M, v(2))); for (int s = 0; s < 3; s++) rowAt(h, 4877, s, 5, 5, 10, 15, 20, 1, 1);
    }

    @Test public void blockDFamilyIndex() {                                                       // T4896, T4901-T4912, T4979
        RationalMatrix f = get(DAOModuleFlow.finiteIndex81(M, v(0))); row(f, 4896, 13, 13, 1, 0, 0, 0, 0);
        RationalMatrix l = get(DAOModuleFlow.latticeIndex81(M, v(4)));
        row(l, 4902, 4, 7, 7, 7, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        for (int k = 0; k < 7; k++) { int i = rows(l, 14902).get(k); assertEquals(String.valueOf(k - 3), l.get(i, 3).toString()); assertEquals(String.valueOf(3 - k), l.get(i, 8).toString()); assertEquals("0", l.get(i, 7).toString()); assertEquals("1", l.get(i, 13).toString()); }
        rejects("L", () -> get(DAOModuleFlow.latticeIndex81(M, v(5))));
        RationalMatrix t = get(DAOModuleFlow.familyIndex81(M, v(0))); row(t, 4901, 1, 0, 0, 0); for (int k = 0; k < 7; k++) assertEquals(String.valueOf(k - 3), t.get(rows(t, 14901).get(k), 4).toString());
        RationalMatrix c = get(DAOModuleFlow.familyIndex81(M, v(1))); rowAt(c, 14911, 2, 2, 3, 4, 1, 3); row(c, 4938, 4, 3, 1, 1, 0);
        RationalMatrix g = get(DAOModuleFlow.familyIndex81(M, v(2))); row(g, 4912, 1, 6, 5, 0, 0); rowAt(g, 4912, 1, 2, 10, 8, 1, 0);
        RationalMatrix kd = get(DAOModuleFlow.familyIndex81(M, v(3))); for (int i : rows(kd, 14979)) assertEquals("0", kd.get(i, 6).toString());
        RationalMatrix u = get(DAOModuleFlow.familyIndex81(M, v(4))); row(u, 14900, 1, 16, 16, 16, 1, 0, 0, 0); row(u, 4909, 4, 1, 1, 0, 0, 0, 0, 0);
    }

    @Test public void blockESedenionS3Reproduction() {                                            // T4931-T4936
        row(get(DAOModuleFlow.sedenionS381(M, v(0))), 4931, 16, 15, 0, 42, 256, 1, 1, 1, 1, 1);
        row(get(DAOModuleFlow.sedenionS381(M, v(1))), 14931, 0, 0, 1, 7, 1, 1, 7, 0, 1, 1, 0, 1, 7);
        row(get(DAOModuleFlow.sedenionS381(M, v(2))), 24932, 0, 0, 1, 32, 96, 1, 8, 3, 1, 1, 1, 1, 1, 1);
        RationalMatrix w = get(DAOModuleFlow.sedenionS381(M, v(4)));
        for (int s = 0; s < 3; s++) { rowAt(w, 44933, 2 * s, s + 1, 1, 32, 8, 16, 0, 6, 5, 1); rowAt(w, 44933, 2 * s + 1, s + 1, -1, 32, 8, 16, 1, 3, 1, 1); }   // W (+) W* only with Q1 -> -Q1
        row(get(DAOModuleFlow.sedenionS381(M, v(5))), 54935, 0, 0);                                         // sigma-only variant: T, P not invariant
    }

    @Test public void blockEScreens() {                                                           // T4937, T4939
        row(get(DAOModuleFlow.familyScreens81(M, v(0))), 4937, 12, 4, 1, 2, 1, 1, 1);
        row(get(DAOModuleFlow.familyScreens81(M, v(1))), 4939, 248, 78, 8, 27, 3, 1, 0, 1);
    }

    @Test public void blockHTypedGraphGateAndClasses() {                                          // T4842, T4966-T4985
        RationalMatrix g = get(DAOModuleFlow.typedGraph81(M, v(0, 0)));
        long[] t = {1364, 3014, 90, 0, 44, 4, 103, 0, 12}; for (int j = 0; j < t.length; j++) assertEquals("typed graph column " + j, String.valueOf(t[j]), g.get(0, j).toString());
        RationalMatrix r = get(DAOModuleFlow.typedGraph81(M, v(2, 0)));
        for (int j = 0; j < 6; j++) assertEquals("regression column " + j, "0", r.get(0, j).toString()); assertEquals("1", r.get(0, 6).toString()); assertEquals("0", r.get(0, 7).toString());
        RationalMatrix au = get(DAOModuleFlow.structGate81(M, v(0))), all = get(DAOModuleFlow.structGate81(M, v(1))), cl = get(DAOModuleFlow.structGate81(M, v(6))), ds = get(DAOModuleFlow.structGate81(M, v(5)));
        for (int i = 0; i < 4; i++) for (int s = 1; s <= 15; s++) assertEquals("author BLOCKED", "6", au.get(i, s).toString());
        for (int s = 1; s <= 15; s++) assertEquals("P7 all-extensions CONDITIONAL", "1", all.get(1, s).toString());
        for (int s : new int[]{1, 2, 3, 4, 5, 7}) assertEquals("NTS + X-CLIFFOLD + descent recovers selection-chain components", "1", cl.get(1, s).toString());
        for (int s : new int[]{6, 8, 9, 10, 11, 12}) assertEquals("downstream A3-typed nodes stay BLOCKED", "6", cl.get(1, s).toString());
        assertEquals("D-STRAT scoped DERIVED", "0", ds.get(1, 1).toString());
        RationalMatrix ac = get(DAOModuleFlow.gateAntichain81(M, v(7)));
        rowAt(ac, 18, 0, 1, 0, 1, 0, 0, 0, 0, 0); rowAt(ac, 19, 0, 0, -1, 0, -1, 0, 0, 0, 0);
        RationalMatrix pc = get(DAOModuleFlow.premiseClasses81(M, v(0)));
        long[] e = {90, 33, 45, 10, 2, 0, 6, 0, 12, 0, 0, 1, 1, 1, 1, 0}; for (int j = 0; j < e.length; j++) assertEquals("premise classes column " + j, String.valueOf(e[j]), pc.get(0, j).toString());
        assertEquals("TARGET_SHAPED", Session81Premises.classOf("X.CLIFFOLD.P7")); assertEquals("GENERIC", Session81Premises.classOf("X.SP_3.P7")); assertTrue(Session81Premises.provisional("X.X_TENSOR_SECT.P7"));
        rejects("query", () -> get(DAOModuleFlow.typedGraph81(M, v(3, 0))));
    }

    @Test public void mutationTests() {                                                           // T4968-T4970, T4977
        Session71TypedGraph g = Session81TypedGraph.spec(); Set<String> E = g.enabled(1);
        Set<String> noClif = new HashSet<>(Session81StructGate.ntsPlusCliffold()); noClif.remove("X.DESCENT.P7"); assertTrue("X-CLIFFOLD without descent does not select", g.eval(noClif).status("P7.L4.selection_chain81") > 1);
        Set<String> noSed = new HashSet<>(E); noSed.remove("X.EXT_SEDS3.P7"); noSed.remove("X.MULT_F_3.P7"); noSed.remove("X.INT_FLUX_SELECT.P7"); noSed.remove("X.INT_T2FLUX.P7"); noSed.remove("X.SCALAR_U1_FLUX.P7");
        assertTrue("S6.count needs an imported integer", g.eval(noSed).status("P7.L5.s6_count81") > 1);
        Set<String> noAlign = new HashSet<>(E); noAlign.remove("X.F_ALIGN.P7"); noAlign.remove("X.EXT_SEDS3.P7"); assertTrue(g.eval(noAlign).status("P7.L5.s6_count81") <= 1); assertTrue("F_ALIGN not needed to count", g.eval(noAlign).status("P7.L5.s6_align81") > 1);
        Set<String> sedOnly = new HashSet<>(E); sedOnly.remove("X.X_TENSOR.P7"); sedOnly.remove("X.D0_EQ_M.P7"); assertTrue("external S3 alone does not give complete W copies", g.eval(sedOnly).status("P7.L5.s6_completew81") > 1);
        assertTrue("special D-STRAT orbits OPEN: complete D-STRAT not derived", g.eval(E).status("P7.DSTRAT81_FULL") > 1 && g.eval(E).status("P7.DSTRAT81") == 0);
        assertTrue("no Session 81 premise adopted", Session81Premises.isNew("X.CLIFFOLD.P7") && !g.author().contains("X.CLIFFOLD.P7") && !g.author().contains("X.EXT_SEDS3.P7"));
    }
}
