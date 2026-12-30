package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.RationalComplex;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 94 (T7041-T7210) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-94"):
 * B (projector field, Kato transport, holonomy algebras, labels, two-patch, continuum, spin lift), C (A3 certificates, stabilisers, Plucker-Gram), D (Spin(n) classes, carrier),
 * E (spectral setup, first-order census, gauge), F (twisted Dirac family), G (chi_k shape, transition), H (E8 grading, provenance, gate v29, diagram, export), plus negative and mutation tests.
 * Runtime: the first-order census (about 4 min) and the two-patch closure (about 1 min) dominate.
 */
public class Session94CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final String Z = "takes []";

    @Test public void sparseOrbitRankMatchesFullMatrixInBothRealStructures() {
        List<Map<Long, RationalComplex>> sparse = new ArrayList<>();
        List<RationalComplex[][]> dense = new ArrayList<>();
        for (int[] ij : new int[][]{{0,0},{0,16},{16,0},{16,16},{1,0},{1,16},{17,0},{17,16}}) {
            for (RationalComplex scalar : Arrays.asList(Qi.ONE, Qi.I)) {
                sparse.add(Collections.singletonMap(ij[0] * 32L + ij[1], scalar));
                RationalComplex[][] x = Qi.zero(32, 32);
                x[ij[0]][ij[1]] = scalar;
                dense.add(x);
            }
        }
        for (int eps : new int[]{1, -1}) {
            RationalComplex[][] j = Session94Spectral.Jm(eps);
            int reference = Session71Lie.realKernel(dense, d -> {
                RationalComplex[][] h = Qi.sub(d, Qi.adjoint(d));
                RationalComplex[][] jd = Qi.sub(Qi.mul(j, Qi.conj(d)), Qi.mul(d, j));
                RationalComplex[] image = new RationalComplex[2048];
                for (int i = 0; i < 32; i++) {
                    System.arraycopy(h[i], 0, image, 32 * i, 32);
                    System.arraycopy(jd[i], 0, image, 1024 + 32 * i, 32);
                }
                return image;
            }).size();
            assertEquals(reference, Session94Spectral.realOrbitKernel(sparse, eps));
        }
    }

    @Test public void blockBConnection() {                                                              // T7056-T7080
        RationalMatrix pr = get(DAOModuleFlow.projectors94(M, v())); row(pr, 7056, 1, 1); row(pr, 27056, 81, 81);
        RationalMatrix ka = get(DAOModuleFlow.kato94(M, v())); row(ka, 27057, 129, 129, 2, 127); assertEquals(2, rows(ka, 7058).size());
        for (int r : rows(ka, 17057)) { assertEquals(ka.get(r, 2), ka.get(r, 3)); assertEquals(ka.get(r, 2), ka.get(r, 4)); }
        RationalMatrix ho = get(DAOModuleFlow.holonomy94(M, v())); row(ho, 17064, 16, 17, 2, 14, 1, 63, 92); assertEquals(94, rows(ho, 7062).size()); assertEquals(63, rows(ho, 7063).size());
        for (int r : rows(ho, 7063)) assertEquals(1, ho.get(r, 6).numerator().intValue());
        rowAt(ho, 7067, 0, 7, 0, 3, 3, 3); rowAt(ho, 7067, 1, 14, 0, 3, 3, 3);
        RationalMatrix lb = get(DAOModuleFlow.labels94(M, v())); row(lb, 17071, 84, 19, 0, 2, 26, 13, 13); row(lb, 7068, 360, 360);
        RationalMatrix cn = get(DAOModuleFlow.continuum94(M, v())); row(cn, 7060, 20, 1, 1); row(cn, 7075, 380, 25, 1, 25, 1);
        RationalMatrix sl = get(DAOModuleFlow.spinLift94(M, v())); rowAt(sl, 7072, 0, 7, 0, 10, 32, 2, 1, 1434);
        for (int r : rows(sl, 7147)) assertEquals(0, sl.get(r, 3).numerator().intValue());
        rejects(Z, () -> get(DAOModuleFlow.kato94(M, v(1))));
    }

    @Test public void blockBTwoPatch() {                                                                // T7070, T7094
        RationalMatrix tp = get(DAOModuleFlow.twoPatch94(M, v())); row(tp, 17070, 1);
        rejects(Z, () -> get(DAOModuleFlow.twoPatch94(M, v(2))));
    }

    @Test public void blockCA3() {                                                                      // T7081-T7100
        RationalMatrix ac = get(DAOModuleFlow.a3Cert94(M, v())); row(ac, 7084, 71, 68, 3, 2, 1, 70, 13, 13); assertEquals(9, rows(ac, 7085).size());
        RationalMatrix as = get(DAOModuleFlow.a3Stab94(M, v())); row(as, 7087, 84, 84, 13, 71); row(as, 7088, 71, 71, 0, 13);
        RationalMatrix ag = get(DAOModuleFlow.a3Gram94(M, v())); row(ag, 7091, 84, 84); row(ag, 7092, 0, 1);
        rejects(Z, () -> get(DAOModuleFlow.a3Gram94(M, v(3))));
    }

    @Test public void blockDCarrier() {                                                                 // T7101-T7120
        RationalMatrix sc = get(DAOModuleFlow.spinClasses94(M, v())); row(sc, 17102, 7, 0); row(sc, 37102, 7, 4, 2, 1); row(sc, 57102, 17, 1, 6, 0); row(sc, 27103, 16, 16); row(sc, 47103, 62, 62);
        RationalMatrix cr = get(DAOModuleFlow.carrier94(M, v())); row(cr, 7105, 10, 1, 10, 0, 1); row(cr, 7108, 21041204, 1); row(cr, 7110, 1, 0); row(cr, 7111, 0, 5, 1); row(cr, 7114, 2, 4, 10);
        rejects(Z, () -> get(DAOModuleFlow.carrier94(M, v(4))));
    }

    @Test public void blockESpectral() {                                                                // T7121-T7145
        RationalMatrix ss = get(DAOModuleFlow.spectralSetup94(M, v())); row(ss, 17126, 5, 0); assertEquals(3, rows(ss, 7123).size());
        RationalMatrix sx = get(DAOModuleFlow.spectralCensus94(M, v())); row(sx, 7127, 7776, 5568, 384, 2592, 2592); row(sx, 7129, 5568, 5464, 0, 512, 5464, 272); row(sx, 7130, 3704, 5264);
        row(sx, 7134, 1728, 1152, 8, 0); row(sx, 7135, 3376, 2088);
        RationalMatrix sg = get(DAOModuleFlow.spectralGauge94(M, v())); row(sg, 7137, 5464, 5080, 121); assertEquals(1, sg.get(rows(sg, 7138).get(0), 8).numerator().intValue());
        rejects(Z, () -> get(DAOModuleFlow.spectralSetup94(M, v(5))));
    }

    @Test public void blockFFamily() {                                                                  // T7146-T7160
        RationalMatrix fa = get(DAOModuleFlow.family94(M, v())); row(fa, 17146, 0, 0); row(fa, 7154, 15, 11); row(fa, 7155, 17, 4, 2, 16); assertEquals(17, rows(fa, 7151).size());
        for (int r : rows(fa, 7152)) { assertEquals(2, fa.get(r, 3).numerator().intValue()); assertEquals(2, fa.get(r, 4).numerator().intValue()); }
        rejects(Z, () -> get(DAOModuleFlow.family94(M, v(6))));
    }

    @Test public void blockGTransition() {                                                              // T7161-T7180
        RationalMatrix ch = get(DAOModuleFlow.chiShape94(M, v())); for (int r : rows(ch, 7164)) assertEquals(1, ch.get(r, 5).numerator().intValue());
        rowAt(ch, 7163, 0, 3); assertEquals(mathematics.numbers.Rational.of(-4, 15), ch.get(rows(ch, 7163).get(0), 4).divide(ch.get(rows(ch, 7163).get(0), 5)));
        RationalMatrix tr = get(DAOModuleFlow.transition94(M, v())); row(tr, 17175, 2, 0, 1); row(tr, 7177, 0); for (int r : rows(tr, 7175)) assertEquals(0, tr.get(r, 5).signum());
        rejects(Z, () -> get(DAOModuleFlow.transition94(M, v(7))));
    }

    @Test public void blockHTerminal() {                                                                // T7181-T7210
        RationalMatrix e8 = get(DAOModuleFlow.e8Grading94(M, v())); row(e8, 7182, 2511496, 0, 6, 1); row(e8, 7183, 50, 50, 2, 2, 2, 1); row(e8, 7184, 48, 0, 1); rowAt(e8, 7181, 0, 0, 48);
        RationalMatrix pr = get(DAOModuleFlow.provenance94(M, v())); assertEquals(120, rows(pr, 7079).size()); assertEquals(11, rows(pr, 27079).size());
        RationalMatrix g = get(DAOModuleFlow.gate94(M, v())); row(g, 17190, 2); row(g, 17191, 2, 1, 0); row(g, 17192, 7, 7, 3); assertEquals(8, rows(g, 7187).size());
        RationalMatrix d = get(DAOModuleFlow.diagram94(M, v())); row(d, 7194, 119, 119, 0); assertEquals(13, rows(d, 7193).size());
        row(get(DAOModuleFlow.exportSession94(M, v())), 17210, 7211);
        for (Session94Terminal.V x : Session94Terminal.verdicts()) assertFalse(x.label, x.label.startsWith("UNRESOLVED["));
        rejects(Z, () -> get(DAOModuleFlow.gate94(M, v(1))));
    }

    @Test public void mutations() {
        // M1 truth table over 11 layers: one CONDITIONAL gives B; a 3 anywhere gives D; all 0 gives A
        int[] z = new int[11]; assertEquals(0, Session94Terminal.label(z)); z[3] = 1; assertEquals(1, Session94Terminal.label(z)); z[3] = 3; assertEquals(3, Session94Terminal.label(z));
        // M2 Rule 47 cap: a PROVEN verdict resting only on DECLARED support is capped; FINITE_COMPUTATION support is not
        Session94Terminal.verdicts(); assertEquals(1, Session94Terminal.capped(new int[]{7161})); assertEquals(0, Session94Terminal.capped(new int[]{7056}));
        // M3 a source without a verdict counts as NOT_ESTABLISHED
        assertEquals(2, Session94Terminal.worst(new int[]{7999}));
        // M4 Kato transport: unitarity fails if the lambda^(-1/2) normalisation is dropped (T*T = lambda Pi with lambda != 1 on a non-geodesic-trivial edge)
        assertTrue(Session94Kato.normalisationMatters());
        // M5 (T7201) hard-coded zero first-order kernel: the solved Lambda0 -> Wbar-Lambda0 block for the all-lambda action is nonzero (a hard-coded zero list would fail)
        int ker = 0; for (int S = 0; S < 12; S++) for (int T = 0; T < 12; T++) ker += Session94Spectral.kernelST(S, T, new int[6], 1).size(); assertTrue(ker > 0);
        // M6 (T7201) supplied invariant plane: a degenerate holonomy type (1,5) has a positive-dimensional family of invariant 2-planes, never a unique one; (1,2)(3,1) has exactly one
        assertEquals(2, Session94Kato.twoPlanes(java.util.Arrays.asList(new int[]{1, 5}))[0]); assertEquals(1, Session94Kato.twoPlanes(java.util.Arrays.asList(new int[]{1, 2}, new int[]{3, 1}))[0]);
        assertEquals(0, Session94Kato.twoPlanes(java.util.Arrays.asList(new int[]{1, 1}, new int[]{4, 1}))[0]);
    }
}
