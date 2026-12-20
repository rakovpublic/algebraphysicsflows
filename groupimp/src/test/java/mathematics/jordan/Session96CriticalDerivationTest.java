package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.AlgebraFlow;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.ListAlgebraInput;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.topology.CCDRBoxFoldGeometry;
import org.junit.Test;

import java.util.Collections;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 96 (T7381-T7550) focused test. Every CCDRFinitePath operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*"):
 * B (occupancy, projection, Rayleigh, stability, cascade; carriers OccupancyTensor / FoldDirection), C (coarea / transition chain, box ops fold-coarea-law and fold-occupancy-moment),
 * D (Q generator and gluing), E (A3 / Kempf), F (CC08 and CCM07 comparators), G (chirality), H (E8 supports, two implementations), and mutations.
 * comparator-native-96, e8-vinberg-carrier and the terminal operations (provenance-96, gate-96, diagram-96, export-session96) are exercised by the evidence export (Session96Export)
 * and re-checked by tools/session96/verify_session96.py.
 */
public class Session96CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final String Z = "takes []";
    static int at(RationalMatrix m, int r, int c) { return m.get(r, c).numerator().intValue(); }
    static int count(RationalMatrix m, int task, int col, int value) { int k = 0; for (int r : rows(m, task)) if (at(m, r, col) == value) k++; return k; }
    static RationalMatrix sym(long[][] x) { Rational[][] r = new Rational[x.length][x.length]; for (int i = 0; i < x.length; i++) for (int j = 0; j < x.length; j++) r[i][j] = Rational.of(x[i][j]); return new RationalMatrix(r); }

    @Test public void blockBOccupancyAndDirection() {                                                   // T7396-T7430
        RationalMatrix oc = get(DAOModuleFlow.foldOccupancy96(M, v())); row(oc, 7396, 3, 3, 1); row(oc, 7400, 1, 1, 1006, 21); row(oc, 7402, -117, 1, -16, 1, 1); row(oc, 7403, 5, 5, 5); row(oc, 7404, 1, 4, 1);
        RationalMatrix pr = get(DAOModuleFlow.foldProjection96(M, v())); row(pr, 7405, 8, 8, 8, 1, 1); row(pr, 7407, 8, 1, 2, 1, 2, 1, 1, 4, 2, 2, 1, 9, 8, 1); row(pr, 7408, 1);
        RationalMatrix ra = get(DAOModuleFlow.foldRayleigh96(M, v())); row(ra, 7410, 3, 15, 15, 3); row(ra, 7412, 2, 1, 3);
        RationalMatrix st = get(DAOModuleFlow.foldStability96(M, v())); for (int r : rows(st, 7424)) { assertEquals(0, at(st, r, 4)); assertEquals(1, at(st, r, 5)); }
        assertEquals(4, count(st, 7425, 8, 1)); assertEquals(2, count(st, 7425, 10, 0));
        RationalMatrix ca = get(DAOModuleFlow.foldCascade96(M, v())); row(ca, 7427, 1, 1, 0, 1); row(ca, 7428, 0);
        rejects(Z, () -> get(DAOModuleFlow.foldProjection96(M, v(1))));
    }

    @Test public void carriersOccupancyTensorAndFoldDirection() {                                       // T7396, T7411-T7414 (concrete builders as CCDRFinitePath carriers)
        RationalMatrix c = get(DAOModuleFlow.foldDirectionCertificate(M, sym(new long[][]{{1, 0, 0}, {0, 2, 0}, {0, 0, 3}})));
        assertEquals(1, at(c, 0, 2)); assertEquals(1, at(c, 0, 3)); assertEquals(0, at(c, 0, 8)); assertEquals(0, at(c, 0, 9)); assertEquals(1, at(c, 0, 10));
        assertNotEquals(0, at(c, 1, 1)); assertEquals(0, at(c, 1, 2)); assertEquals(0, at(c, 1, 3));                // line = span(e1), unoriented
        RationalMatrix d = get(DAOModuleFlow.foldDirectionCertificate(M, sym(new long[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 2}})));
        assertEquals(0, at(d, 0, 2)); assertEquals(2, at(d, 0, 3));                                            // degenerate minimum: NO_SELECTION
        RationalMatrix s = get(DAOModuleFlow.foldRayleighCertificate(M, sym(new long[][]{{-1, 0}, {0, 1}})));
        assertEquals(-1, at(s, 0, 7));                                                                         // signed tensor: not PSD (AD-166)
        rejects("symmetric", () -> DAOModuleFlow.foldOccupancyTensor(M, new RationalMatrix(new Rational[][]{{Rational.ONE, Rational.ONE}, {Rational.ZERO, Rational.ONE}})).collectAlgebraItems());
        rejects("n >= 2", () -> DAOModuleFlow.foldOccupancyTensor(M, sym(new long[][]{{1}})).collectAlgebraItems());
    }

    @Test public void blockCCoareaAndTransition() {                                                     // T7431-T7450
        RationalMatrix tr = get(DAOModuleFlow.foldTransition96(M, v())); row(tr, 7438, 5, 16, 16, 16); row(tr, 7450, 0, 1, 1, 1, 1, 0); assertEquals(9, count(tr, 7436, 5, 1));
        CCDRBoxFoldGeometry box = M.flow(M.finiteVectors, Collections.singletonList(v(2, 3, 4))).performAlgebraTransfer("CCDRFinitePath.box-fold-geometry").<CCDRBoxFoldGeometry>collectAlgebraItems().get(0).getResult();
        RationalMatrix c0 = boxFlow(box).performAlgebraUnsafe("CCDRFinitePath.fold-coarea-law", v(0, 0)).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(Rational.of(52), c0.get(0, 0)); assertEquals(Rational.of(14), c0.get(0, 1)); assertEquals(Rational.of(26, 7), c0.get(0, 2)); assertEquals(Rational.of(26, 7), c0.get(0, 3)); assertEquals(0, at(c0, 0, 5));
        RationalMatrix c1 = boxFlow(box).performAlgebraUnsafe("CCDRFinitePath.fold-coarea-law", v(1, 0)).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(Rational.of(13, 7), c1.get(0, 2)); assertEquals(-1, at(c1, 0, 4)); assertEquals(1, at(c1, 0, 5));
        RationalMatrix mo = boxFlow(box).performAlgebraTransfer("CCDRFinitePath.fold-occupancy-moment").<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(Rational.of(8), mo.get(0, 2)); assertEquals(Rational.of(18), mo.get(1, 2)); assertEquals(Rational.of(32), mo.get(2, 2));
        assertThrows(RuntimeException.class, () -> boxFlow(box).performAlgebraUnsafe("CCDRFinitePath.fold-coarea-law", v(2, 0)).collectAlgebraItems());
        assertThrows(RuntimeException.class, () -> boxFlow(box).performAlgebraUnsafe("CCDRFinitePath.fold-coarea-law", v(0, 3)).collectAlgebraItems());
        rejects(Z, () -> get(DAOModuleFlow.foldTransition96(M, v(2))));
    }
    static AlgebraFlow<CCDRBoxFoldGeometry> boxFlow(CCDRBoxFoldGeometry box) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(M.ccdrFinitePaths.boxFoldGeometries, Collections.singletonList(box)), M, M.ccdrFinitePaths.boxFoldGeometries.getAlgebraName()); }

    @Test public void blockDQGenerators() {                                                             // T7451-T7475
        RationalMatrix qg = get(DAOModuleFlow.qGenerator96(M, v())); row(qg, 17452, 84, 84, 23, 23, 23, 13); assertEquals(5, count(qg, 7472, 2, 1));
        RationalMatrix gl = get(DAOModuleFlow.qGluing96(M, v())); row(gl, 7460, 92, 58, 0); row(gl, 7475, 1); row(gl, 7463, 63, 39, 9);
        rejects(Z, () -> get(DAOModuleFlow.qGluing96(M, v(3))));
    }

    @Test public void blockEKempf() {                                                                   // T7476-T7495
        RationalMatrix ke = get(DAOModuleFlow.a3Kempf96(M, v())); row(ke, 7476, 84, 13, 71, 84); row(ke, 7479, 64, 17, 3); row(ke, 17480, 64, 13); row(ke, 7494, 3);
    }

    @Test public void blockFComparators() {                                                             // T7496-T7506
        RationalMatrix c8 = get(DAOModuleFlow.comparatorCc0896(M, v())); row(c8, 7497, 48, 2, 2, 1, 48, 1); row(c8, 7498, 40, 1, 1); row(c8, 7499, 24, 1, 1, 28, 28, 1); row(c8, 7500, 32, 16, 16, 1, 1, 1);
        RationalMatrix c7 = get(DAOModuleFlow.comparatorCcm0796(M, v())); row(c7, 7501, 28, 1, 1, 1, 28); row(c7, 7504, 24, 1, 1); row(c7, 7506, 1, 0, 1);
        rejects(Z, () -> get(DAOModuleFlow.comparatorCc0896(M, v(4))));
    }

    @Test public void blockGChirality() {                                                               // T7516-T7530
        RationalMatrix ch = get(DAOModuleFlow.foldChirality96(M, v())); row(ch, 7517, 1, 1, 1, 1, 1); row(ch, 7530, 2, 1, 2); assertEquals(8, rows(ch, 7522).size() + rows(ch, 7523).size());
        rejects(Z, () -> get(DAOModuleFlow.foldChirality96(M, v(5))));
    }

    @Test public void blockHE8Supports() {                                                              // T7531-T7535
        RationalMatrix b = get(DAOModuleFlow.e8SupportIndependent(M, v())); row(b, 27534, 810425, 107, 0);
        long[][] exp = {{1, 50, 1}, {2, 975, 3}, {3, 9600, 6}, {4, 51900, 14}, {5, 156600, 21}, {6, 262500, 30}, {7, 231600, 22}, {8, 97200, 10}};
        for (int k = 0; k < exp.length; k++) rowAt(b, 17534, k, exp[k][0], exp[k][1], exp[k][2]);
        RationalMatrix a = get(DAOModuleFlow.e8SupportEnumerate(M, v())); row(a, 17533, 810425, 107, 0);
        for (int k = 0; k < exp.length; k++) rowAt(a, 7533, k, exp[k][0], exp[k][1], exp[k][2]);
    }

    @Test public void mutations() {
        // M1 (T7424) genericity: the diagonal box family is not transversal (a transversality claim would be a mutant)
        RationalMatrix st = get(DAOModuleFlow.foldStability96(M, v())); for (int r : rows(st, 7424)) assertNotEquals(1, at(st, r, 4));
        // M2 (T7499) order one fails on A^ev; maximality comes from the quadratic certificate, not from the linear closure (28 != 24)
        RationalMatrix c8 = get(DAOModuleFlow.comparatorCc0896(M, v())); assertEquals(1, at(c8, rows(c8, 7499).get(0), 3)); assertNotEquals(at(c8, rows(c8, 7499).get(0), 1), at(c8, rows(c8, 7499).get(0), 4));
        // M3 (T7428) cascade equality is not asserted
        RationalMatrix ca = get(DAOModuleFlow.foldCascade96(M, v())); assertEquals(0, at(ca, rows(ca, 7428).get(0), 1));
        // M4 gate truth table over 13 layers
        int[] z = new int[13]; assertEquals(0, Session94Terminal.label(z)); z[4] = 1; assertEquals(1, Session94Terminal.label(z)); z[12] = 2; assertEquals(2, Session94Terminal.label(z)); z[0] = 3; assertEquals(3, Session94Terminal.label(z));
    }
}
