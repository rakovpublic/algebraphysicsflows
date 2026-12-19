package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import org.junit.Test;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 93 (T6871-T7040) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-93"):
 * B (rank premises, telescoping, outcome maps, routes), C (collar local map, overlaps, curved error), D (capacity triad, tensor, OP19), E (A3 GIT, closed orbits, gluing),
 * F (Q carrier, orientation), G (bundle, spectral triple, family), H (stratification, provenance, gate v28, diagram, export), plus negative (malformed input) and mutation tests.
 */
public class Session93CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final String Z = "takes []";

    @Test public void blockBRank() {                                                                    // T6886-T6905
        RationalMatrix rp = get(DAOModuleFlow.rankPremises93(M, v())); row(rp, 16886, 1, 3, 0); rowAt(rp, 6889, 0, 5, 1, 462, 462, 462, 462); rowAt(rp, 6889, 3, 6, 2, 924, 924, 924, 924);
        row(rp, 16889, 5, 1, 1, 2, 16); row(rp, 6891, 1, 1); row(rp, 6892, 4, 210, 210, 0);
        RationalMatrix te = get(DAOModuleFlow.telescoping93(M, v())); rowAt(te, 6893, 7, 6, 2, 182952, 182952); row(te, 26893, 2, "4/3", 2, 0, 0);
        rowAt(te, 6894, 1, 3, 2, 252, 252, 96); rowAt(te, 6896, 0, 0, 1); rowAt(te, 6896, 1, 1, 1); rowAt(te, 6896, 2, 2, 0); rowAt(te, 6902, 0, 0, 4, 4, 1);
        RationalMatrix rr = get(DAOModuleFlow.rankRoutes93(M, v())); rowAt(rr, 6898, 1, 2, 2, 72); rowAt(rr, 6899, 14, 6, 5, -120, -120, 1); row(rr, 6901, 0, 1, 1);
        rejects(Z, () -> get(DAOModuleFlow.rankRoutes93(M, v(1))));
    }

    @Test public void blockCLocal() {                                                                   // T6906-T6925
        RationalMatrix co = get(DAOModuleFlow.collar93(M, v())); rowAt(co, 6907, 0, 2, 625, 400, 81, 0, 32); rowAt(co, 6908, 1, 3, 6678, 6678); row(co, 6911, 6, 3, 3);
        RationalMatrix ov = get(DAOModuleFlow.overlap93(M, v())); rowAt(ov, 6912, 0, 1, 380, 204, 380); rowAt(ov, 6912, 2, 3, 420, 420, 420); rowAt(ov, 6918, 0, 1, 2028, 2028, 1); row(ov, 6919, 64, 64);
        RationalMatrix lc = get(DAOModuleFlow.localCurved93(M, v())); row(lc, 6921, 4, 1, 21, 8); row(lc, 6922, 1, 1, 1, 1);
        rejects(Z, () -> get(DAOModuleFlow.overlap93(M, v(2))));
    }

    @Test public void blockDCapacity() {                                                                // T6926-T6945
        RationalMatrix ct = get(DAOModuleFlow.capacityTriad93(M, v())); rowAt(ct, 6931, 0, 1, 74592, 74592); rowAt(ct, 6933, 2, 2, 4, 2, 1260, 1026, 1026, 0); row(ct, 6928, 0, 3);
        RationalMatrix tn = get(DAOModuleFlow.tensor93(M, v())); rowAt(tn, 6936, 0, 1, "3/2", "-1/2", "3/2", 1, 1, 49); row(tn, 6937, 0, 1);
        RationalMatrix op = get(DAOModuleFlow.op19_93(M, v())); row(op, 16940, 84, 38, 38, 84); rowAt(op, 6940, 3, 4, 2, 210, 67, 143);
        rejects(Z, () -> get(DAOModuleFlow.tensor93(M, v(3))));
    }

    @Test public void blockEA3() {                                                                      // T6946-T6970
        RationalMatrix ag = get(DAOModuleFlow.a3Git93(M, v())); rowAt(ag, 6946, 0, 1, 13); rowAt(ag, 6946, 1, 2, 71); row(ag, 16951, 13, 13); row(ag, 26951, 71, 68, 3); row(ag, 6954, 13, 0); row(ag, 6956, 3, 39, 39);
        RationalMatrix ao = get(DAOModuleFlow.a3Orbit93(M, v())); row(ao, 6958, 84, 360, 360); row(ao, 6963, 4, 1, 1, 0, 1, 0); row(ao, 6964, 66, 66);
        rejects(Z, () -> get(DAOModuleFlow.a3Orbit93(M, v(4))));
    }

    @Test public void blockFCarrier() {                                                                 // T6971-T6990
        RationalMatrix ca = get(DAOModuleFlow.carrier93(M, v())); row(ca, 6971, 81, 81); row(ca, 6972, 81, 81, 0); row(ca, 6974, 129, 0, 129); row(ca, 6976, 9, 1, 54);
        for (int r : rows(ca, 6977)) assertEquals(0, ca.get(r, 2).signum());
        RationalMatrix or = get(DAOModuleFlow.orientation93(M, v())); row(or, 6982, 94, 92, 2, 0, 0); row(or, 16982, 65, 61, 4, 0, 0); row(or, 6983, 0, 94);
        rejects(Z, () -> get(DAOModuleFlow.carrier93(M, v(5))));
    }

    @Test public void blockGCarriers() {                                                                // T6991-T7015
        RationalMatrix bu = get(DAOModuleFlow.bundle93(M, v())); row(bu, 6992, 129, 127, 0); row(bu, 6993, 94, 0, 60); row(bu, 6997, 129, 129); row(bu, 16997, 74, 24);
        RationalMatrix sp = get(DAOModuleFlow.spectral93(M, v())); row(sp, 7000, 1, 1, 6, 1); row(sp, 7001, 60, 6, 6); row(sp, 7002, 1, 0); row(sp, 7004, 1, 1, 1, 2); row(sp, 7005, 21, 4, 7);
        RationalMatrix fa = get(DAOModuleFlow.family93(M, v())); row(fa, 7007, 84, 63, 0); rowAt(fa, 7009, 3, 3, 175); row(fa, 7010, 6, 0);
        for (int r : rows(fa, 7011)) assertEquals(0, fa.get(r, 2).signum());
        rejects(Z, () -> get(DAOModuleFlow.spectral93(M, v(6))));
    }

    @Test public void blockHTerminal() {                                                                // T7016-T7040
        RationalMatrix st = get(DAOModuleFlow.strat93(M, v())); row(st, 7017, 8, 2, 600, 0); row(st, 7020, 48, 50, 248, 1, 1);
        RationalMatrix pr = get(DAOModuleFlow.provenance93(M, v())); assertEquals(127, rows(pr, 6904).size()); assertEquals(9, rows(pr, 26904).size());
        RationalMatrix g = get(DAOModuleFlow.gate93(M, v())); row(g, 7022, 1, 1, 0, 0); row(g, 17025, 2); row(g, 17026, 2, 1, 0); row(g, 17027, 7, 7, 3); assertEquals(9, rows(g, 7024).size());
        RationalMatrix d = get(DAOModuleFlow.diagram93(M, v())); row(d, 7029, 122, 122, 0); assertEquals(11, rows(d, 7028).size());
        row(get(DAOModuleFlow.exportSession93(M, v())), 17030, 7041);
        for (Session93Terminal.V x : Session93Terminal.verdicts()) assertFalse(x.label, x.label.startsWith("UNRESOLVED["));
        rejects(Z, () -> get(DAOModuleFlow.gate93(M, v(1))));
    }

    @Test public void mutations() {
        // M1 truth table over 9 layers: one CONDITIONAL gives B; a 3 anywhere gives D; all 0 gives A
        assertEquals(1, Session93Terminal.label(new int[]{0, 0, 1, 0, 0, 0, 0, 0, 0})); assertEquals(3, Session93Terminal.label(new int[]{0, 0, 0, 3, 0, 0, 0, 0, 0})); assertEquals(0, Session93Terminal.label(new int[9]));
        // M2 Rule 47: a PROVEN verdict resting only on PREMISE_SUPPLIED support is capped; FINITE_COMPUTATION support is not
        Session93Terminal.verdicts(); assertEquals(1, Session93Terminal.capped(new int[]{6906})); assertEquals(0, Session93Terminal.capped(new int[]{6886}));
        // M3 diagram: a source without a Session 93 verdict counts as NOT_ESTABLISHED
        assertEquals(2, Session93Terminal.worst(new int[]{7999}));
        // M4 telescoping: unit 5-cube direct rank-2 box ratio equals the product of the two sequential ratios (c = 1)
        long[] x = {1, 1, 1, 1, 1}; assertEquals(Session93Base.boxRho(x, new int[]{0, 1}, 1), Session93Base.boxRho(x, new int[]{0}, 1).multiply(Session93Base.boxRho(Session93Base.dropIdx(x, new int[]{0}), new int[]{0}, 1)));
        // M5 Weyl dimension: Lambda^2 C^5 = 10, adjoint sl5 = 24
        assertEquals(10, Session93Bundle.weylDim(new int[]{0, 1, 0, 0})); assertEquals(24, Session93Bundle.weylDim(new int[]{1, 0, 0, 1}));
    }
}
