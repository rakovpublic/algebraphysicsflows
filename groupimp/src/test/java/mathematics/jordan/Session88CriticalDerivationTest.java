package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 88 (T6021-T6190, AD-65..AD-84) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-88",
 * gate-v23, struct88-matrix): Block B (typed semantics, Horn kernel L2, L3 common models, L4 minimality, X23a / A1), Block C (tripotent / colinear edge, compact edge
 * transitivity, EDGE-LEVI, representative independence, P*-driven flow, ablation), Block D (Lie type, comparator v2 after the flow hashes), Block E (graded N / L/N, Ext class,
 * building transport, X_GAUGE / SEL_B), Block F (symbolic BWB on OG+), Block G (X_TENSOR split, SST-88 certificate, truth table, gate v23, STRUCT88, ledger, formal export)
 * with positive, negative (malformed input) and mutation tests.
 */
public class Session88CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final String Z = "takes []";

    @Test public void blockBSemanticsAndLayers() {                                                    // T6036-T6066
        RationalMatrix ps = get(DAOModuleFlow.premiseSem88(M, v())); assertEquals(20, rows(ps, 6036).size()); row(ps, 16036, null, null, 20, 20);
        rowAt(ps, 6036, 10, 10, null, 4, 2, 1, 1, 0, 0, 0);                                                        // SEL_B: ALG, ALG, FIELD_CONTENT, LORENTZ
        RationalMatrix k = get(DAOModuleFlow.proofKernel88(M, v())); row(k, 16039, 20, 15, 2, 1, 2);             // 15 admissible, 2 finite, 1 L1-only, 2 unsound (Rule 38)
        RationalMatrix cm = get(DAOModuleFlow.countermodel88(M, v())); row(cm, 16038, 1, 10, 129, 129); for (int i : rows(cm, 6038)) assertEquals("every atom has a certified countermodel or redundancy", 1, cm.get(i, 3).numerator().intValue());
        RationalMatrix a = get(DAOModuleFlow.l2Entail88(M, v(0, 0))); row(a, 6040, 0, 0, 524288, 30720, 0, 0, 4, 5); row(a, 26040, 20, 4, 4);
        for (int i : rows(a, 16040)) { assertEquals("L1 entails each L2-minimal set", 1, a.get(i, 4).numerator().intValue()); assertEquals("proof reaches 13 steps", 13, a.get(i, 5).numerator().intValue()); }
        RationalMatrix b = get(DAOModuleFlow.l2Entail88(M, v(1, 0))); row(b, 6040, 1, 0, 1048576, 30720, 0, 0, 4, 6);
        row(get(DAOModuleFlow.l2Entail88(M, v(1, 1))), 6040, 1, 1, 1048576, 37120, 0, 0, 8, 6);                 // scoped column reported separately
        for (int p = 0; p < 2; p++) for (int var = 0; var < 2; var++) { RationalMatrix l3 = get(DAOModuleFlow.l3Model88(M, v(var, p))); row(l3, 16042, 4, p == 0 ? 0 : 4);
            for (int i : rows(l3, 6042)) { int und = l3.get(i, 5).numerator().intValue(); assertTrue("STRICT: >= 1 UNDEFINED atom (SEL_B / X_TENSOR_SECT LORENTZ clause); SPLIT_ALL: none", p == 0 ? und >= 1 && und <= 2 : und == 0); } }
        assertEquals(26, get(DAOModuleFlow.l3Provenance88(M, v(1, 0))).rows());
        row(get(DAOModuleFlow.l4Minimal88(M, v(0))), 6045, 0, null, 524288, 4, 1, 1); row(get(DAOModuleFlow.l4Minimal88(M, v(1))), 6045, 1, null, 1048576, 4, 1, 1);
        row(get(DAOModuleFlow.x23aA188(M, v())), 6046, 129, 129, 129, 1, 6, 5, 6, 5, 20, 20, 4, 4);
        assertEquals(13, get(DAOModuleFlow.chainOf88(M, v(0))).rows());
        rejects(Z, () -> get(DAOModuleFlow.premiseSem88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.countermodel88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.proofKernel88(M, v(1))));
        rejects("variant 0/1", () -> get(DAOModuleFlow.l2Entail88(M, v(2, 0)))); rejects("policy 0/1", () -> get(DAOModuleFlow.l3Model88(M, v(0, 3)))); rejects("variant 0/1", () -> get(DAOModuleFlow.l4Minimal88(M, v())));
        rejects(Z, () -> get(DAOModuleFlow.x23aA188(M, v(1)))); rejects("variant 0/1", () -> get(DAOModuleFlow.chainOf88(M, v(5))));
    }

    @Test public void blockCEdgeAndFlow() {                                                           // T6067-T6094
        row(get(DAOModuleFlow.tripotentSpinor88(M, v())), 16068, 81, 81, 81); row(get(DAOModuleFlow.tripotentSpinor88(M, v())), 6068, null, null, 1, 10, 5, null, "-4/5");
        row(get(DAOModuleFlow.colinearEdge88(M, v())), 16069, 182, 129, 129, 0, 182, 127);
        row(get(DAOModuleFlow.edgeTransitive88(M, v())), 16070, 129, 129);
        row(get(DAOModuleFlow.edgeLevi88(M, v())), 6072, 0, 28, 26, 17, 15, 11, 13, 13, 1, 1, 1, 0, 1, 28);
        row(get(DAOModuleFlow.repIndep88(M, v())), 16074, 129, 1, 24, 5, 1, 1);
        RationalMatrix f = get(DAOModuleFlow.smFlow88(M, v())); row(f, 16075, 8, 12, 11);
        for (int i : rows(f, 26075)) assertEquals("every output defined in every primary run", 1, f.get(i, 3).numerator().intValue());
        row(f, 5806, 12, 11, 1, 2); row(f, 5808, 16, 16, 1, 15, 1, 0); row(f, 5809, 6, 1);
        row(get(DAOModuleFlow.ablation88(M, v())), 16076, 8, 48, 576);
        rejects(Z, () -> get(DAOModuleFlow.tripotentSpinor88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.colinearEdge88(M, v(1)))); rejects("edge index", () -> get(DAOModuleFlow.edgeLevi88(M, v(999))));
        rejects("output 0..11", () -> get(DAOModuleFlow.smFlow88(M, v(12)))); rejects(Z, () -> get(DAOModuleFlow.ablation88(M, v(1))));
    }

    @Test public void blockDComparatorAfterFlow() {                                                   // T6095-T6109
        String[] before = Session88Flow.referenceHashes();
        RationalMatrix lt = get(DAOModuleFlow.lieType88(M, v())); row(lt, 6095, 0, 8, 1, 2, 1, 2, -1, -1, 2); rowAt(lt, 6095, 1, 1, 3, 1, 1, 2);
        RationalMatrix c = get(DAOModuleFlow.smComparator88(M, v())); int[] exp = {0, 2, 0, 0, 0, 4, 4, 4, 0, 4}; for (int i = 0; i < exp.length; i++) rowAt(c, 6096, i, i, exp[i]);
        row(c, 26096, 1, 0, 21, 17, 1); row(c, 36096, 0, 0, 0, 0, 0, 0);
        assertArrayEquals("comparator is read-only on the flow hashes", before, Session88Flow.referenceHashes());
        rejects(Z, () -> get(DAOModuleFlow.smComparator88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.lieType88(M, v(1))));
    }

    @Test public void blockEGradedExtTransport() {                                                    // T6110-T6133
        RationalMatrix g = get(DAOModuleFlow.grEdge88(M, v())); row(g, 6110, 0, 5, 3, 2, 1, 1, 0, 0, 1, 8, 3, 2, -3, 1); row(g, 6114, 0, 7, 6, 1, 0, 0, 6, 6, 0, 1, 1);
        row(get(DAOModuleFlow.extClass88(M, v())), 6113, 1, 0, 0, 1, 1, 129, 129);
        row(get(DAOModuleFlow.grTransport88(M, v())), 16115, 81, 31, 129, 129, 94, 60, 0);
        row(get(DAOModuleFlow.gaugeTerminal88(M, v())), 6119, 0, 1, 0, 1); row(get(DAOModuleFlow.selbGr88(M, v())), 6126, 3, 2, 8, 3, 2, -3, 1, 1, 0, 0);
        rejects("edge index", () -> get(DAOModuleFlow.grEdge88(M, v(-1)))); rejects(Z, () -> get(DAOModuleFlow.extClass88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.gaugeTerminal88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.selbGr88(M, v(1))));
    }

    @Test public void blockFSymbolicFamily() {                                                        // T6134-T6164
        row(get(DAOModuleFlow.famCategory88(M, v())), 6134, 4, 1, 1, 1, 147, 2, 1, 1);
        row(get(DAOModuleFlow.bwbSymbolic88(M, v())), 6136, 1920, 20, 16, 16, 16);
        row(get(DAOModuleFlow.bwbSymbolic88(M, v(0, 0, 0, 0, 1))), 16136, 0, 0, 0, 0, 0, 0, 1, 16);
        row(get(DAOModuleFlow.splusMult88(M, v())), 16139, 16, 1, 1, 1, 2, 2, 2, 2, 2, 1, 1, 1);
        RationalMatrix t = get(DAOModuleFlow.famTerminal88(M, v())); row(t, 6147, 2); for (int i : rows(t, 16147)) assertEquals("Rule 38: no statement equals the family count", 0, t.get(i, 2).numerator().intValue());
        rejects("five Dynkin labels", () -> get(DAOModuleFlow.bwbSymbolic88(M, v(1, 2)))); rejects(Z, () -> get(DAOModuleFlow.famTerminal88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.splusMult88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.famCategory88(M, v(1))));
    }

    @Test public void blockGTerminalAndGate() {                                                       // T6165-T6180
        row(get(DAOModuleFlow.tensorAlg88(M, v())), 6165, 0, 16, 6, 1, 64); row(get(DAOModuleFlow.tensorLorentz88(M, v())), 6166, 2, 0);
        RationalMatrix tr = get(DAOModuleFlow.terminalRule88(M, v())); int[] lab = {0, 1, 2, 3, 2, 2, 2, 2}; for (int i = 0; i < lab.length; i++) assertEquals("truth-table case " + i, lab[i], tr.get(rows(tr, 6170).get(i), 10).numerator().intValue());
        rowAt(tr, 16170, 0, 0, 2, 1); rowAt(tr, 16170, 1, 1, 2, 1);                                                // GRAPH_ONLY (STRICT, binding); CONDITIONAL only under SPLIT_ALL
        RationalMatrix s = get(DAOModuleFlow.sst88Certificate88(M, v())); rowAt(s, 6168, 0, 0, 4, 5, 0, 1, 1, 0, 0, 1, 4, 1, 2, 1); rowAt(s, 6168, 1, 1, 4, 6, 0, 1, 1, 0, 0, 1, 4, 1, 2, 1);
        RationalMatrix gv = get(DAOModuleFlow.gateV23(M, v())); row(gv, 6171, 1804, 18, 20, 1, 6); assertEquals(18, rows(gv, 16171).size());
        RationalMatrix sm = get(DAOModuleFlow.struct88Matrix(M, v())); for (int i = 0; i < sm.rows(); i += 2) assertEquals("one status per cell (variants agree)", sm.get(i, 3), sm.get(i + 1, 3));
        row(get(DAOModuleFlow.ledger88(M, v())), 16180, 10, 4, 6); row(get(DAOModuleFlow.formalExport88(M, v())), 16178, 2);
        row(get(DAOModuleFlow.exportSession88(M, v())), 16179, 2, 2, 2);
        rejects(Z, () -> get(DAOModuleFlow.terminalRule88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.gateV23(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.struct88Matrix(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.ledger88(M, v(1))));
        rejects(Z, () -> get(DAOModuleFlow.sst88Certificate88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.tensorAlg88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.tensorLorentz88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.formalExport88(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.exportSession88(M, v(1))));
    }

    @Test public void mutationTests() {                                                               // T6184 (Java side)
        // graph -> L2 laundering: an L1-only / unsound rule must never be admissible
        for (String[] r : Session88Semantics.RULES) if (r[3].startsWith("L1_ONLY") || r[3].startsWith("UNSOUND") || r[3].startsWith("FINITE_SCOPE")) assertFalse(r[0], Session88Semantics.admissible(r[3], false));
        // the cascade route only entails through the graph
        assertFalse(Session88Semantics.entails(Session88Semantics.maskOf(Arrays.asList("D_FOLD", "H_UNIQUE", "N_DIST", "EXT_SEDS3", "SEL_B", "X_GAUGE", "X_TENSOR")), true, false));
        // declared-data / undefined common model: a STRICT model with an UNDEFINED atom is not certified, and the terminal is not CONDITIONAL
        Session88Terminal.In strict = new Session88Terminal.In(false, false, false, 4, true, true, false, true); assertEquals(Session88Terminal.GRAPH_ONLY, Session88Terminal.choose(strict));
        // resource limitation is never an obstruction
        assertNotEquals(Session88Terminal.OBSTRUCTED, Session88Terminal.choose(new Session88Terminal.In(true, true, false, 4, true, true, true, true)));
        // X23a double counting: Variant A minimal sets never contain X23a
        for (List<String> P : Session88Semantics.antichain(true, false)) assertFalse(P.contains("X23a"));
        // Rule 38: flux rules never supply S6_count
        assertFalse(Session88Semantics.entails(Session88Semantics.maskOf(Arrays.asList("INT_T2FLUX", "INT_FLUX_SELECT", "SEL_B", "X_GAUGE", "X_TENSOR", "NPU")), true, false));
        // removing a necessary atom changes or undefines the flow (ablation) and the comparator cannot change flow hashes
        Session88Flow.Run r = Session88Flow.reference(); Set<String> P = new TreeSet<>(Arrays.asList(r.pstar.split(","))); P.remove("SEL_B"); assertEquals("UNDEFINED", Session88Flow.run(P, r.variantA).status[8]);
        Set<String> Q = new TreeSet<>(Arrays.asList(r.pstar.split(","))); Q.remove("NPU"); Q.remove("MAX_INSTABILITY"); assertEquals("UNDEFINED", Session88Flow.run(Q, r.variantA).status[0]);
        // fixed-coordinate path: the Session 88 production flow never coincides with the oracle-only S86 fixed pair object
        assertNotSame(BiCayleyStandardModelChain.get(), Session88Clifford.chainAt(Session86Selection.allCx().get(r.ci).V.get(r.x).p, Session86Selection.allCx().get(r.ci).V.get(r.y).p));
        // post-hash oracle: the general flow code reproduces the committed Session 86 flow hashes at the Session 86 fixed pair
        assertArrayEquals(Session88Oracle.s86Committed(), Session88Oracle.s86Regression());
        // direct-sum guard: family terminal is not DERIVED
        assertEquals(2, Session88Family.terminalCode());
    }
}
