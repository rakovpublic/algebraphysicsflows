package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import org.junit.Test;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 92 (T6701-T6870) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-92"):
 * B (event types, composition, local update, equivalence, orientation/stabiliser, bookkeeping), C (Path A functional audit, isotropy, mode Hessian), D (Path B Ky Fan, selectors,
 * cluster spectrum), E (Path C capacity, ratios, cascade, channels), F (Path D direct/sequential models), G (SM chain), H (provenance, gate v27, diagram, export),
 * plus negative (malformed input) and mutation tests.
 */
public class Session92CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final String Z = "takes []";

    @Test public void blockBFoundations() {                                                             // T6716-T6735
        RationalMatrix et = get(DAOModuleFlow.eventTypes92(M, v())); row(et, 6716, 8, 0, 1, 1, 1); row(et, 6720, 3, 1, 1, 0, 0); rowAt(et, 6729, 1, 4, 5, 1, 3, 1);
        RationalMatrix co = get(DAOModuleFlow.composition92(M, v())); row(co, 6719, "-1/2", "1/2", 0, 0); row(co, 16719, 40, 40); row(co, 26719, 42, 42, 38, 0); row(co, 36719, 4000, 4000);
        RationalMatrix eq = get(DAOModuleFlow.equivalence92(M, v())); row(eq, 6721, 1260, 10080, 5040, 0, 5040); row(eq, 16721, 1260, 0); for (int k = 0; k < 5; k++) rowAt(eq, 6723, k, k + 1, 1);
        get(DAOModuleFlow.localUpdate92(M, v())); get(DAOModuleFlow.orientationStabiliser92(M, v())); get(DAOModuleFlow.bookkeeping92(M, v()));
        rejects(Z, () -> get(DAOModuleFlow.composition92(M, v(1))));
    }

    @Test public void blockCPathA() {                                                                   // T6736-T6760
        RationalMatrix fa = get(DAOModuleFlow.functionalAudit92(M, v())); rowAt(fa, 6737, 4, 6, 46656, 5, 1); rowAt(fa, 6737, 0, 2, 4, 1, 1); row(fa, 6738, 0, 3);
        RationalMatrix mh = get(DAOModuleFlow.modeHessian92(M, v())); rowAt(mh, 16747, 0, 2, 0, 4, 6, 0); rowAt(mh, 16747, 4, 6, 0, 4, 5, 0);
        RationalMatrix aa = get(DAOModuleFlow.pathAAux92(M, v())); row(aa, 6753, 242, 5, 16, 0, 1); row(aa, 6754, 3, 3, 0);
        get(DAOModuleFlow.isotropy92(M, v()));
        rejects(Z, () -> get(DAOModuleFlow.modeHessian92(M, v(2))));
    }

    @Test public void blockDPathB() {                                                                   // T6761-T6785
        RationalMatrix kf = get(DAOModuleFlow.kyfan92(M, v())); row(kf, 6761, 1, 1, 1, 1, 0, 4204, 4204, 0); row(kf, 6763, 3994, 3994); row(kf, 16766, 0);
        RationalMatrix se = get(DAOModuleFlow.selectors92(M, v())); rowAt(se, 6767, 0, 1, 3994, 3994, 3994); rowAt(se, 6767, 1, 2, 1, 1, 1); row(se, 6770, 3994, 275);
        RationalMatrix cs = get(DAOModuleFlow.clusterSpectrum92(M, v())); rowAt(cs, 6776, 1, 2, 210, 126, 56, 21, 7); rowAt(cs, 6776, 2, 3, 3994, 3994, 0); rowAt(cs, 6776, 6, 7, 27, 15, 12);
        rowAt(cs, 6777, 0, 3, 84, 35, 21, 28, 7, 35, 21, 28); rowAt(cs, 6777, 1, 4, 210, 70, 56, 84, 28, 70, 56, 84);
        rejects(Z, () -> get(DAOModuleFlow.kyfan92(M, v(3))));
    }

    @Test public void blockEPathC() {                                                                   // T6786-T6810
        row(get(DAOModuleFlow.capacity92(M, v())), 6788, 8946, 8946);
        RationalMatrix ra = get(DAOModuleFlow.ratios92(M, v())); rowAt(ra, 6793, 0, 2, 1, 2, 1, 1); rowAt(ra, 6793, 1, 3, 1, 1, 0, 0); rowAt(ra, 6793, 2, 4, 1, 4, 1, -1); rowAt(ra, 6793, 4, 6, 3, 16, 1, -1);
        row(ra, 6794, 1092, 1092, 1, 1, 0, 0, -1); rowAt(ra, 6795, 0, 1, 0, 1092); rowAt(ra, 6795, 1, 2, 966, 1092);
        RationalMatrix ca = get(DAOModuleFlow.cascade92(M, v())); rowAt(ca, 6798, 2, 4, 1, 210, 210); rowAt(ca, 6798, 3, 4, 2, 210, 68, 132, 10); rowAt(ca, 6798, 5, 5, 2, 462, 0, 401, 55, 6);
        rowAt(ca, 16798, 0, 2, 1, 0, 1); rowAt(ca, 16798, 2, 4, 1, 1, -1);
        RationalMatrix ch = get(DAOModuleFlow.channels92(M, v())); rowAt(ch, 6802, 0, 1, 0, 2, 1, 1, 1, 1); rowAt(ch, 6802, 3, 2, 1, 3, 1, 1, 1, 1);
        rejects(Z, () -> get(DAOModuleFlow.cascade92(M, v(4))));
    }

    @Test public void blockFPathD() {                                                                   // T6811-T6835
        RationalMatrix ds = get(DAOModuleFlow.directSequential92(M, v()));
        rowAt(ds, 6816, 4, 4, 1, 1, 329, 329, 0, 0, 0, 1); rowAt(ds, 6816, 8, 4, 2, 2, 364, 95, 0, 269, 0, 0); rowAt(ds, 6816, 7, 4, 2, 1, 329, 78, 0, 0, 251, 1);
        for (int r : rows(ds, 6816)) if (ds.get(r, 2).equals(Rational.ONE)) assertEquals(ds.get(r, 4), ds.get(r, 5));                    // c = 1: every direct record outcome-equivalent
        rowAt(ds, 6818, 0, 3, 4, 8, 8, 4); rowAt(ds, 6818, 3, 6, 32, 160, 160, 80);
        RationalMatrix gm = get(DAOModuleFlow.genericModels92(M, v())); rowAt(gm, 6821, 0, 5, 3, 1, 3994, 3994, 3994, 0, 3994, 1); rowAt(gm, 6821, 2, 6, 3, 1, 25, 25, 25, 0, 25, 1);
        assertEquals(23, rows(gm, 6822).size()); rowAt(gm, 6822, 0, 5, 3, 1, 0, -149, 20, 1);
        RationalMatrix di = get(DAOModuleFlow.distributions92(M, v())); rowAt(di, 6823, 1, 2, 210, 126, 56, 21, 7, 0, 0, 126); rowAt(di, 6823, 3, 4, 924, 462, 252, 126, 56, 21, 7, 840);
        rowAt(di, 6824, 3, 4, 1, 4, 1, 3, 3); rowAt(di, 6824, 6, 5, 1, 5, 2, 4, 2);
        rejects(Z, () -> get(DAOModuleFlow.distributions92(M, v(5))));
    }

    @Test public void blockGSMChain() {                                                                 // T6836-T6855
        row(get(DAOModuleFlow.holonomyIso92(M, v())), 6837, 1920, 1920, 1920, 3686400, 3686400, 1, 960, 0, 1);
        RationalMatrix s2 = get(DAOModuleFlow.star2_92(M, v())); row(s2, 16838, 81, 2, 2, 2, 0); row(s2, 26838, 8, 8); rowAt(s2, 6839, 0, 7, 0, 5, 6); rowAt(s2, 6839, 1, 15, 0, 5, 24); row(s2, 6840, 0, 0);
        row(get(DAOModuleFlow.ecollQ92(M, v())), 6841, 81, 81, 2, 2, 1, 0, 0);
        RationalMatrix cv = get(DAOModuleFlow.cover92(M, v())); for (int k = 0; k < 4; k++) assertEquals(Rational.ZERO, cv.get(rows(cv, 6844).get(k), 4)); row(cv, 16844, 129, 26); row(cv, 26844, 94, 94, 14); row(cv, 6845, 0, 6);
        RationalMatrix sm = get(DAOModuleFlow.smChain92(M, v())); row(sm, 6852, 1112, 3, 1, 0, 1); row(sm, 6853, 1, 3, 0);
        rejects(Z, () -> get(DAOModuleFlow.cover92(M, v(6))));
    }

    @Test public void blockHTerminal() {                                                                // T6856-T6870
        RationalMatrix pr = get(DAOModuleFlow.provenance92(M, v())); assertEquals(125, rows(pr, 6734).size()); assertEquals(6, rows(pr, 26734).size());
        RationalMatrix g = get(DAOModuleFlow.gate92(M, v())); row(g, 16859, 2); row(g, 16860, 2, 1, 0); row(g, 16861, 6, 6, 3);
        RationalMatrix d = get(DAOModuleFlow.diagram92(M, v())); row(d, 6863, 106, 106, 0);
        row(get(DAOModuleFlow.exportSession92(M, v())), 16864, 6871);
        assertEquals(2, Session92Terminal.label(Session92Terminal.strictLayers())); assertEquals(2, Session92Terminal.label(Session92Terminal.splitLayers()));
        rejects(Z, () -> get(DAOModuleFlow.gate92(M, v(1))));
    }

    @Test public void mutations() {
        // M1 truth table: one CONDITIONAL layer gives B; a 3 anywhere gives D; all 0 gives A
        assertEquals(1, Session92Terminal.label(new int[]{0, 0, 1, 0, 0, 0})); assertEquals(3, Session92Terminal.label(new int[]{0, 0, 0, 3, 0, 0})); assertEquals(0, Session92Terminal.label(new int[6]));
        // M2 Rule 47: a PROVEN verdict resting only on DECLARED support is capped; THEOREM support is not
        assertEquals(1, Session92Terminal.capped(new int[]{6720})); assertEquals(0, Session92Terminal.capped(new int[]{6719}));
        // M3 diagram: a source without a Session 92 verdict counts as NOT_ESTABLISHED
        assertEquals(2, Session92Terminal.worst(new int[]{6999}));
        // M4 cluster rule: (1,1,1,2) has lambda_min multiplicity 3 (multiplicity is not rank); (1,2,3) is simple
        assertEquals(3, Session92Base.minMult(Session92Base.boxCov(new long[]{1, 1, 1, 2}))); assertEquals(1, Session92Base.minMult(Session92Base.boxCov(new long[]{1, 2, 3})));
        // M5 signed permutations: identity is neutral, sign masks compose by parity
        int[] id = {0, 1, 2, 3, 4, 0}, a = {1, 0, 2, 3, 4, 1}; assertArrayEquals(a, Session92SM.compose(a, id)); assertArrayEquals(a, Session92SM.compose(id, a));
        assertEquals(1, Session92SM.prodEps(Session92SM.compose(a, a)[5])); assertEquals(-1, Session92SM.prodEps(1));
    }
}
