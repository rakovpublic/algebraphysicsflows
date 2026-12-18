package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session86StructGate;
import mathematics.topology.Session86TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 86 (T5681-T5850, AD-58..AD-64) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow,
 * "CCDRFinitePath.*-86", gate-v21, struct86-matrix): Block B ([SEL]: NPU theorem, moment map, DEG, routes, FSB, building form, propagation, texts, terminal), Block C ([FAM]),
 * Block D (building, projection, fibre lifts, holonomy, curvature, terminals), Block E (normaliser, nilpotent classification, orbit closure, mixed BLOCKED), Stream T,
 * Block G (grammar, closure, residue matrix, PMT, flow, comparator isolation, SST-86, gate v21, ledger) with positive, negative (malformed input) and mutation tests.
 * theta-dual-cert-86 (about 150 s) has its own test method.
 */
public class Session86CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final String Z = "takes []";

    @Test public void blockBSelection() {                                                            // T5696-T5710
        RationalMatrix n = get(DAOModuleFlow.npu86(M, v(0))); row(n, 15696, 84, 13, 84, 84, 84, 84, 0, 4, 1); row(n, 25696, 1, 1);
        RationalMatrix d = get(DAOModuleFlow.npuDeg86(M, v(0))); row(d, 5698, 1, 10, "6/5", 1, 0); rowAt(d, 5698, 1, 2, 45, "7/10", 1, 0); row(d, 25698, 84, 13, 13, 0, 0); row(d, 35698, "7/10", "6/5", 1);
        RationalMatrix mm = get(DAOModuleFlow.npuMm86(M, v(0))); row(mm, 5705, 0, 1, 1, 1, 0); row(mm, 15705, 0, 0, 71, 32, "1/80", "3809/3400");
        RationalMatrix r = get(DAOModuleFlow.npuRoutes86(M, v(0))); int eqRoutes = 0; for (int i : rows(r, 5697)) if (r.get(i, 6).signum() == 0) { eqRoutes++; assertEquals("symbolic route agrees with NPU on every star", r.get(i, 2), r.get(i, 3)); }
        assertEquals("7 equivalent routes", 7, eqRoutes); rowAt(r, 5697, 7, 7, 84, 84, 0, 0, 1); rowAt(r, 5697, 8, 8, 84, 68, 16, 0, 2);
        RationalMatrix f = get(DAOModuleFlow.fsb86(M, v(0))); row(f, 15699, 1, 1, 1, 1, 10); row(f, 5706, 0, 12, 0); row(f, 5710, 71, 2, 413, 275);
        row(get(DAOModuleFlow.npuBuilding86(M, v(0))), 5700, 0, 4, 4, 4, 4, 6);
        RationalMatrix p = get(DAOModuleFlow.npuPropagation86(M, v(0))); row(p, 15701, 1, 0); row(p, 5707, 1, 24, 1, 24);
        RationalMatrix t = get(DAOModuleFlow.npuText86(M, v(0))); row(t, 25702, 0);
        row(get(DAOModuleFlow.selTerminal86(M, v(0))), 5703, 2, 0, 1, 1, 1, 0, 0);   // NO_GO_SCOPED[I86^{<=3}]; FSB never the terminal
        rejects(Z, () -> get(DAOModuleFlow.npu86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.fsb86(M, v(2)))); rejects(Z, () -> get(DAOModuleFlow.selTerminal86(M, v(3))));
        rejects(Z, () -> get(DAOModuleFlow.npuDeg86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.npuText86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.npuRoutes86(M, v(1))));
        rejects(Z, () -> get(DAOModuleFlow.npuMm86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.npuBuilding86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.npuPropagation86(M, v(1))));
    }

    @Test public void blockCFamily() {                                                               // T5721-T5735
        RationalMatrix og = get(DAOModuleFlow.ogNative86(M, v(0))); row(og, 15721, 189, 147, 21);
        RationalMatrix b = get(DAOModuleFlow.bwbNative86(M, v(0))); row(b, 15722, 147, 71, 147, 147, 1, 16, 1, 0, 0, 34, 924);
        row(get(DAOModuleFlow.indexCensus86(M, v(0))), 5734, 1, 147, 0);
        row(get(DAOModuleFlow.carrierTest86(M, v(0))), 15724, 0, 0, 0);
        RationalMatrix fc = get(DAOModuleFlow.familyClosure86(M, v(0))); row(fc, 5725, 257078, 21594552, 257078, 0, 0); row(fc, 5727, 1, 1, 16, 0, 0);
        row(get(DAOModuleFlow.famTerminal86(M, v(0))), 5735, 2, 0, 0, 1, 1);
        rejects(Z, () -> get(DAOModuleFlow.bwbNative86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.ogNative86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.indexCensus86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.carrierTest86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.familyClosure86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.famTerminal86(M, v(1, 2))));
    }

    @Test public void blockDGauge() {                                                                // T5746-T5764
        RationalMatrix b = get(DAOModuleFlow.building86(M, v(0))); row(b, 15746, 16, 129, 1, 45, 1); for (int i : rows(b, 5746)) { assertEquals("vertex stabiliser", "35", b.get(i, 5).toString()); assertEquals("edge algebra", "28", b.get(i, 6).toString()); }
        RationalMatrix tp = get(DAOModuleFlow.titsProjection86(M, v(0))); for (int i : rows(tp, 5754)) assertEquals("projection is not a connection (AD-61)", "0", tp.get(i, 6).toString());
        RationalMatrix fl = get(DAOModuleFlow.fibreLift86(M, v(0))); row(fl, 5749, 0, 5, 129, 0, 0, 0, 0, 0, 0);
        row(get(DAOModuleFlow.holonomyBuilding86(M, v(0))), 15758, 0, 0);
        row(get(DAOModuleFlow.curvature86(M, v(0))), 5759, 1, 1, 94, 0);
        RationalMatrix g = get(DAOModuleFlow.gaugeTerminal86(M, v(0))); row(g, 5762, 2, 1, 1, 1, 0, 0);
        RationalMatrix s = get(DAOModuleFlow.selbBuilding86(M, v(0))); row(s, 5751, 129, 0, 3, 2); row(s, 15751, 1);
        row(get(DAOModuleFlow.tensorTerminal86(M, v(0))), 5764, 0, 2, 0);
        rejects(Z, () -> get(DAOModuleFlow.building86(M, v(4)))); rejects(Z, () -> get(DAOModuleFlow.gaugeTerminal86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.tensorTerminal86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.titsProjection86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.fibreLift86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.holonomyBuilding86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.curvature86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.selbBuilding86(M, v(1))));
    }

    @Test public void blockEDStratAndStreamT() {                                                     // T5771-T5795
        row(get(DAOModuleFlow.thetaNormaliser86(M, v(0))), 5771, 600, 1, 1, 1, 1, 48, 20, 30, 1, 1);
        RationalMatrix nl = get(DAOModuleFlow.thetaNilp86(M, v(0))); row(nl, 5773, 70, 259550, 114, 106, 0, 7, 1, 0, 1, 1); row(nl, 45773, 48, 50, 50, 50, 50); row(nl, 35773, 241690691451663L);
        RationalMatrix oc = get(DAOModuleFlow.orbitClosure86(M, v(0))); rowAt(oc, 5775, 4, 5, 106, 5274, 248, 33, 0);
        RationalMatrix mx = get(DAOModuleFlow.thetaMixed86(M, v(0))); row(mx, 5774, 1, 0, 0, 3); row(mx, 5776, 0, 3, 0, 0);
        RationalMatrix st = get(DAOModuleFlow.streamTConsolidate86(M, v(0))); row(st, 5786, 1, 1, 1, 6); row(st, 15786, 1, 0, 3); row(st, 5789, 0, 0);
        rejects(Z, () -> get(DAOModuleFlow.thetaDualCert86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.thetaNilp86(M, v(7)))); rejects(Z, () -> get(DAOModuleFlow.streamTConsolidate86(M, v(2)))); rejects(Z, () -> get(DAOModuleFlow.thetaNormaliser86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.thetaMixed86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.orbitClosure86(M, v(1))));
    }

    @Test public void blockEDualCertificate() {                                                      // T5772 (about 150 s)
        RationalMatrix d = get(DAOModuleFlow.thetaDualCert86(M, v(0))); row(d, 5772, 0, 12, 12, 18, 12, 6, 6, 3, 1, 0);
    }

    @Test public void blockGClosureAndPmt() {                                                        // T5796-T5800, T5805, T5813
        row(get(DAOModuleFlow.grammar86(M, v(0))), 15796, 257078, 191429363974897L);
        RationalMatrix c = get(DAOModuleFlow.closure86(M, v(0))); row(c, 5797, 257078, 84, 21594552); assertEquals("closure complete", "1", c.get(0, 6).toString()); row(c, 35797, 8, 54, 8, 13, 71);
        RationalMatrix rm = get(DAOModuleFlow.residueMatrix86(M, v(0))); row(rm, 15798, 19, 257078, 4884482, 25968669899313L); for (int i : rows(rm, 5798)) assertEquals("no DERIVES cell", "0", rm.get(i, 4).toString());
        RationalMatrix e = get(DAOModuleFlow.pmtEntail86(M, v(0))); for (int j = 0; j < 7; j++) assertEquals("pmt " + j, new String[]{"1048576", "45864", "0", "1", "0", "20", "6"}[j], e.get(0, j).toString());
        RationalMatrix m = get(DAOModuleFlow.pmtMinimal86(M, v(1))); for (int i = 0; i < m.rows(); i++) assertEquals("leave-one-out fails", "0", m.get(i, 2).toString());
        RationalMatrix cons = get(DAOModuleFlow.pmtMinimal86(M, v(2))); for (int i = 0; i < cons.rows(); i++) assertTrue("configuration model exists", cons.get(i, 2).signum() >= 0);
        RationalMatrix g = get(DAOModuleFlow.gateV21(M, v(0, 0))); assertEquals("violations", "0", g.get(0, 3).toString()); assertEquals("pre-86 unchanged", "0", g.get(0, 7).toString());
        RationalMatrix rg = get(DAOModuleFlow.gateV21(M, v(2, 0))); long[] exp = {0, 0, 0, 0, 0, 0, 1, 0, 0}; for (int j = 0; j < exp.length; j++) assertEquals("regression " + j, String.valueOf(exp[j]), rg.get(0, j).toString());
        RationalMatrix l = get(DAOModuleFlow.ledger86(M, v(0))); assertEquals("|R86|", "15", l.get(0, 8).toString()); assertEquals("new evidence", "2", l.get(0, 10).toString()); assertEquals("relabels", "1", l.get(0, 12).toString());
        RationalMatrix pc = get(DAOModuleFlow.premiseClasses86(M, v(0))); assertEquals("unclassified", "0", pc.get(0, 5).toString()); assertEquals("S86 premises TARGET_SHAPED", "3", pc.get(0, 7).toString()); assertEquals("adopted", "0", pc.get(0, 9).toString());
        RationalMatrix sm = get(DAOModuleFlow.struct86Matrix(M, v(8))); assertEquals("P7 gate at I86 + P*", "1", sm.get(1, 12).toString());
        rejects("Supply [query, mode]", () -> get(DAOModuleFlow.gateV21(M, v(0)))); rejects("column in 0..8", () -> get(DAOModuleFlow.struct86Matrix(M, v(9))));
        rejects("mode in 0..2", () -> get(DAOModuleFlow.pmtEntail86(M, v(3)))); rejects("mode in 0..2", () -> get(DAOModuleFlow.pmtMinimal86(M, v(5)))); rejects("Supply [mode]", () -> get(DAOModuleFlow.ledger86(M, v())));
        rejects(Z, () -> get(DAOModuleFlow.grammar86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.residueMatrix86(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.closure86(M, v(1))));
    }

    @Test public void flowComparatorAndSst() {                                                       // T5801-T5812, T5803-T5804, T5827-T5833
        RationalMatrix f = get(DAOModuleFlow.smFlow86(M, v())); row(f, 5801, 8, 20, 1, 6, 1); row(f, 5806, 12, 11, 1, 2); row(f, 25806, 1); row(f, 5809, 6, 1); row(f, 5808, 16, 16, 1, 15, 1); row(f, 5813, 0, 0);
        String[] before = Session86Flow.outputHashes(); RationalMatrix c = get(DAOModuleFlow.smComparator86(M, v(0))); assertArrayEquals("comparator does not change flow outputs", before, Session86Flow.outputHashes());
        row(c, 15802, Session86Comparator.targetSha(), 1, 0); row(c, 5802, 0, 1);
        RationalMatrix s = get(DAOModuleFlow.sst86Certificate(M, v(0))); row(s, 5803, 1, 0, 20, 6, 1, 0, 0, 0); row(s, 25803, 2, 2, 2, 1);
        RationalMatrix fe = get(DAOModuleFlow.formalExport86(M, v(0))); row(fe, 5829, 12, 220, 0); row(fe, 15829, 1, 1); row(fe, 5830, 20, 1, 1);
        RationalMatrix ex = get(DAOModuleFlow.exportSession86(M, v(0))); row(ex, 15833, 41, 0);
        rejects("output 0..7", () -> get(DAOModuleFlow.smFlow86(M, v(8)))); rejects("sm-comparator-86 takes []", () -> get(DAOModuleFlow.smComparator86(M, v(1))));
        rejects("mode in 0..0", () -> get(DAOModuleFlow.sst86Certificate(M, v(1)))); rejects("mode in 0..1", () -> get(DAOModuleFlow.premiseClasses86(M, v(2)))); rejects("takes [] or [0]", () -> get(DAOModuleFlow.formalExport86(M, v(2)))); rejects("takes [] or [0]", () -> get(DAOModuleFlow.exportSession86(M, v(2))));
    }

    @Test public void mutationTests() {                                                              // T5833
        Session71TypedGraph g = Session86TypedGraph.spec(); Set<String> E = g.enabled(1);
        assertTrue("Session 86 premises not adopted (AD-64)", !g.author().contains("X.NPU.P7") && !g.author().contains("X.FSB.P7") && !g.author().contains("X.MAX_INSTABILITY.P7"));
        String[] pool = {"A1", "CLIFFOLD", "D_FOLD", "EXT_SEDS3", "H_UNIQUE", "INT_FLUX_SELECT", "INT_T2FLUX", "ISO_CARRIER", "N_DIST", "SCALAR_U1_FLUX", "SEL_B", "X23a", "X_GAUGE", "X_TENSOR", "X_TENSOR_SECT", "NPU", "FSB", "MULT_F_3", "P_KN_DEG", "MAX_INSTABILITY"};
        Set<String> full = new HashSet<>(); for (String a : pool) full.add("X." + a + ".P7"); for (String a : new String[]{"X10", "X22", "X23b", "D0_EQ_M", "F_ALIGN", "SPINZ4"}) full.add("X." + a + ".P7");
        assertTrue("full U_PM86 pool entails the gate", g.eval(full).status("P7.STRUCT86.GATE") <= 1);
        for (String x : new String[]{"X.SEL_B.P7", "X.X23a.P7", "X.X_GAUGE.P7", "X.X_TENSOR.P7"}) { Set<String> s = new HashSet<>(full); s.remove(x); assertTrue(x + " is in every entailing package of U_PM86", g.eval(s).status("P7.STRUCT86.GATE") > 1); }
        Set<String> noNpu = new HashSet<>(full); noNpu.remove("X.NPU.P7"); assertTrue("NPU route removable (other selection routes remain)", g.eval(noNpu).status("P7.STRUCT86.GATE") <= 1);
        assertEquals("BLOCKED", Session71TypedGraph.STATUS[Session86StructGate.status("P7.STRUCT86.GATE", 6)]);
        assertTrue("mixed k = 5 orbits stay BLOCKED", g.eval(E).status("P7.DSTRAT86_FULL") > 1 && g.eval(E).status("P7.DSTRAT86") == 0);
        assertTrue("[SEL] native is NO_GO_SCOPED", g.eval(E).status("SHARED.sel_native86") == 4);
    }
}
