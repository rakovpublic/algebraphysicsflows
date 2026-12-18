package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import org.junit.Test;

import java.nio.file.*;
import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 89 (T6191-T6360, AD-76..AD-91) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-89",
 * comparator-v21, gate-v24, struct89-matrix): Block B (B89, edge-Levi centre, central cuts, orientation reversal, LOCAL-SM, fold transport, spin lift, holonomy, two-fold edges),
 * Block C (cascade T1-T5 and cascade terminal), Block D (M89 semantics, L2 kernel, L3 models, role-object flow, ablation, orientation cover), Blocks E/F (field and family
 * terminals), Block G (comparator v2.1, truth table incl. all four terminals, SST-89, gate v24, STRUCT89, ledger, diagram, formal export) with positive, negative (malformed input)
 * and mutation tests.
 */
public class Session89CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final String Z = "takes []";

    @Test public void blockBLocalTheorem() {                                                             // T6206-T6230
        row(get(DAOModuleFlow.b89Base(M, v())), 16206, 6, 1, 0, 1);
        RationalMatrix lc = get(DAOModuleFlow.leviCentre89(M, v())); row(lc, 16207, 258, 258, 258, 258, 258, 258);
        rowAt(lc, 6207, 0, 0, 0, 0, 1, 0, 13, 11, 2);                                                           // l_c 13 = derived 11 + centre 2
        RationalMatrix cc = get(DAOModuleFlow.centralCut89(M, v())); row(cc, 16208, 258, 258, 258, 258);         // three endpoint candidates agree on every oriented edge
        row(cc, 6208, 0, 1, -5); rowAt(cc, 6208, 1, 1, 5, -1); row(cc, 46208, 1, 1, 4); rowAt(cc, 46208, 1, 1, -1, 3); // reversal-invariant cuts are non-SM (4 / 3 distinct charges)
        RationalMatrix eo = get(DAOModuleFlow.edgeOrient89(M, v())); row(eo, 16210, 258, 258, 258, 258, 258, 258, 258, 258, 258); row(eo, 46210, 129, 129);
        row(get(DAOModuleFlow.edgeReverse89(M, v())), 46209, 2, 4);                                              // 2 cells fixed, 4 exchanged
        for (int o = 0; o < 2; o++) { RationalMatrix ls = get(DAOModuleFlow.localSm89(M, v(o))); row(ls, 26213, 258, 258); rowAt(ls, 6213, 0, o, 0, 8); rowAt(ls, 6213, 1, o, 1, 3); }
        row(get(DAOModuleFlow.foldTransport89(M, v())), 6291, 1, 1, 1, 1, 1); row(get(DAOModuleFlow.foldTransport89(M, v())), 36291, 258, 258, 258);
        row(get(DAOModuleFlow.spinLift89(M, v())), 16293, 258, 258, 258); row(get(DAOModuleFlow.holonomy89(M, v())), 6299, 94, 127, 1, 2);
        RationalMatrix tf = get(DAOModuleFlow.twoFoldEdge89(M, v())); row(tf, 6241, 40, 40, 40, 40, 10, 10, 10); row(tf, 36241, 16, 8, 8);
        rejects(Z, () -> get(DAOModuleFlow.b89Base(M, v(1)))); rejects("orientation 0/1", () -> get(DAOModuleFlow.localSm89(M, v(2)))); rejects("levi-centre-89", () -> get(DAOModuleFlow.leviCentre89(M, v(0, 1))));
    }

    @Test public void blockCCascade() {                                                                  // T6231-T6270
        assertEquals(12, rows(get(DAOModuleFlow.transitionState89(M, v())), 6231).size()); row(get(DAOModuleFlow.transitionState89(M, v(3, 2, 3, 4))), 26231, 3, 24, 52, "6/13", 1, 1);
        RationalMatrix t1 = get(DAOModuleFlow.t1Selector89(M, v())); row(t1, 16232, 2132, 42, 2122, 8, 2); row(t1, 26233, 88, 88, 88); row(t1, 36234, 3, 84, 56, 28); rowAt(t1, 36234, 1, 4, 210, 126, 84);
        row(get(DAOModuleFlow.t2Update89(M, v())), 6235, 1605, 1605, 1605, 450, 1044);                         // update underdetermined: every unique-first state has differing covariances
        row(get(DAOModuleFlow.t3Retrigger89(M, v())), 16237, 3458, 3458);
        RationalMatrix t4 = get(DAOModuleFlow.t4History89(M, v())); row(t4, 6238, 3, 84, 35, 21, 28, 35, 35); rowAt(t4, 6238, 1, 4, 210, 70, 56, 84, 35, 35);
        row(get(DAOModuleFlow.dFold89(M, v())), 26240, 10, 10);
        row(get(DAOModuleFlow.cascadeTerminal89(M, v())), 6244, 1, 2, 2, 3, 0, 1, 1);                           // T1 covariant reading, T2 underdetermined, T3 conditional, T4 path dependent, D_FOLD not native
        rejects("d, l_1..l_d", () -> get(DAOModuleFlow.transitionState89(M, v(3, 1)))); rejects(Z, () -> get(DAOModuleFlow.t2Update89(M, v(1))));
    }

    @Test public void blockDSelection() {                                                                // T6271-T6290
        row(get(DAOModuleFlow.l2Kernel89(M, v(0))), 6273, 0, 22, 2097152, 135680, 0, 0, 6, 5);
        row(get(DAOModuleFlow.l2Kernel89(M, v(1))), 6273, 1, 22, 4194304, 135680, 0, 0, 6, 6);
        row(get(DAOModuleFlow.l2Kernel89(M, v(2))), 6273, 2, 20, 524288, 30720, 0, 0, 4, 5);                  // S88-pool compatibility reproduces S88 (4 minimal, min 5)
        for (int var = 0; var < 3; var++) row(get(DAOModuleFlow.l2Kernel89(M, v(var))), 26273, 1, 1);
        for (int var = 0; var < 2; var++) { row(get(DAOModuleFlow.l3Model89(M, v(var, 0))), 16274, var, 0, 0, 0, 6); row(get(DAOModuleFlow.l3Model89(M, v(var, 1))), 16274, var, 1, 0, 6, 0); }
        RationalMatrix f = get(DAOModuleFlow.smFlow89(M, v())); assertEquals(12, rows(f, 6275).size());
        RationalMatrix oc = get(DAOModuleFlow.orientationCover89(M, v())); row(oc, 6281, 129, 258, 2, 0, 350, 238, 17); row(oc, 26281, 81, 73);
        int[] cls = new int[Session89Selection.NOUT]; for (int o = 0; o < cls.length; o++) cls[o] = Session89Selection.outputClass(o); assertArrayEquals(new int[]{1, 2, 1, 1, 0, 2, 0, 1, 0, 0, 2, 1}, cls);
        rejects("variant 0/1/2", () -> get(DAOModuleFlow.l2Kernel89(M, v(3)))); rejects("policy 0/1", () -> get(DAOModuleFlow.l3Model89(M, v(0, 2))));
    }

    @Test public void blockEFFieldsAndFamily() {                                                          // T6291-T6330
        row(get(DAOModuleFlow.gaugeTerminal89(M, v())), 6294, 1, 1, 1, 1, 1, 0);
        row(get(DAOModuleFlow.selbTerminal89(M, v())), 6295, 3, 2, 8, 3, 2, -3, 1, 1, 2);
        RationalMatrix h = get(DAOModuleFlow.higgsTerminal89(M, v())); row(h, 6296, 2, 1, 0, 0, 4); row(h, 26301, 4);
        row(get(DAOModuleFlow.gradedTransport89(M, v())), 6297, 1, 1, 2); row(get(DAOModuleFlow.famCext89(M, v())), 6311, 3, 2, 1, 0, 0, 1);
        row(get(DAOModuleFlow.famLabel89(M, v())), 6314, 16, 147, 2, 1, 1, 1);
        RationalMatrix fh = get(DAOModuleFlow.famHistory89(M, v())); row(fh, 6315, 20, 10, 2, 1); row(fh, 16316, 10, 4); row(fh, 26317, 0, 0, 0);
        row(get(DAOModuleFlow.famTerminal89(M, v())), 6318, 2, 1, 0, 0);
        rejects(Z, () -> get(DAOModuleFlow.famTerminal89(M, v(1))));
    }

    @Test public void blockGTerminal() {                                                                  // T6331-T6350
        RationalMatrix c = get(DAOModuleFlow.comparatorV21(M, v())); int[] want = {0, 0, 0, 0, 0, 2, 4, 4, 4, 4, 4, 0};
        for (int i = 0; i < want.length; i++) rowAt(c, 6331, i, i, want[i]);
        row(c, 26331, 0, 0, 0, 0, 0, 0); rowAt(c, 26331, 1, 1, 0, 0, 0, 0, 0); row(c, 36331, 0, 2, -1, -1, 2, 2); row(c, 46331, 1, 1, 1, 1);
        RationalMatrix tr = get(DAOModuleFlow.terminalRule89(M, v())); int[] codes = {0, 1, 2, 3, 2, 1, 2, 2, 1};             // all four terminals reachable; precedence cases
        List<Integer> r = rows(tr, 6334); assertEquals(codes.length, r.size()); for (int i = 0; i < codes.length; i++) assertEquals("case " + i, codes[i], tr.get(r.get(i), 16).numerator().intValue());
        row(tr, 16334, 0, 2); rowAt(tr, 16334, 1, 1, 1);                                                             // STRICT -> C (GRAPH_ONLY); SPLIT_ALL -> B
        row(get(DAOModuleFlow.sst89Certificate(M, v())), 6332, 0, 1, 2, 1, 1, 1, 6, 5, 6, 6, 1, 1, 0, 0, 1, 2, 1);
        RationalMatrix g = get(DAOModuleFlow.gateV24(M, v())); row(g, 6335, 27); assertEquals(27, rows(g, 16335).size());
        assertEquals(54, get(DAOModuleFlow.struct89Matrix(M, v())).rows()); row(get(DAOModuleFlow.ledger89(M, v())), 16337, 10, 4, 8);
        assertEquals(12, get(DAOModuleFlow.cascadeDiagram89(M, v())).rows()); row(get(DAOModuleFlow.formalExport89(M, v())), 6346, 0, 12);
        row(get(DAOModuleFlow.exportSession89(M, v())), 16350, 2, 1, 2, 1, 1);
        rejects(Z, () -> get(DAOModuleFlow.comparatorV21(M, v(1)))); rejects(Z, () -> get(DAOModuleFlow.gateV24(M, v(1))));
    }

    @Test public void mutations() throws Exception {
        // M1 truth table: a contradicted layer gives D unless resource-limited; a rule-only cascade layer forces C even with L1-L4
        assertEquals(Session89Terminal.D, Session89Terminal.choose(new Session89Terminal.In(new int[]{0, 1, 3, 1, 1}, false, false, true, true, true, true, false, false, true)));
        assertEquals(Session89Terminal.C, Session89Terminal.choose(new Session89Terminal.In(new int[]{0, 2, 1, 1, 1}, false, false, true, true, true, true, false, false, true)));
        assertEquals(Session89Terminal.A, Session89Terminal.choose(new Session89Terminal.In(new int[]{0, 0, 0, 0, 0}, false, true, true, true, true, true, true, true, false)));
        assertNotEquals(Session89Terminal.A, Session89Terminal.choose(new Session89Terminal.In(new int[]{0, 0, 0, 0, 0}, false, true, true, true, true, true, false, true, false)));
        // M2 comparator: a sign-flipped hypercharge target is a mismatch
        List<String> got = new ArrayList<>(), bad = new ArrayList<>(); for (Session89Terminal.Sector x : Session89Terminal.sectors(false)) got.add(Arrays.toString(new int[]{x.cdim, x.wdim, x.y}));
        for (int[] t : Session89Terminal.TARGET_SM16) bad.add(Arrays.toString(new int[]{t[0], t[1], -t[2] + (t[2] == 0 ? 1 : 0)})); Collections.sort(got); Collections.sort(bad); assertNotEquals(bad, got);
        // M3 orientation: hypercharge digest changes under reversal, anomaly digest does not
        Session89Local.Edge e = Session89Local.ref(false), f = Session89Local.ref(true);
        assertNotEquals(Session89Selection.digest(e, 1, 0, false), Session89Selection.digest(f, 1, 0, true)); assertEquals(Session89Selection.digest(e, 7, 0, false), Session89Selection.digest(f, 7, 0, true));
        // M4 proof kernel: dropping the last proof step breaks the replay
        Session89Selection.Kernel K = Session89Selection.kernel(0); List<String> P = Session89Selection.antichain(0).get(0); List<String[]> pr = new ArrayList<>(Session89Selection.proof(K, P));
        assertTrue(Session89Selection.checkProof(K, P, pr)); pr.remove(pr.size() - 1); assertFalse(Session89Selection.checkProof(K, P, pr));
        // M5 declared family dimension is read from PR-SEM89, not from code
        Path tmp = Files.createTempDirectory("s89pr"); Path pr89 = tmp.resolve("docs/audit/evidence/session89/preregistration/PR-SEM89.json"); Files.createDirectories(pr89.getParent());
        Files.write(pr89, "{\"declared_family_dimension\": {\"EXT_SEDS3\": 5, \"MULT_F_3\": 5}}".getBytes()); String old = System.getProperty("ccdr.root");
        try { System.setProperty("ccdr.root", tmp.toString()); assertEquals(5, Session89Selection.declaredDim("EXT_SEDS3")); } finally { if (old == null) System.clearProperty("ccdr.root"); else System.setProperty("ccdr.root", old); }
    }
}
