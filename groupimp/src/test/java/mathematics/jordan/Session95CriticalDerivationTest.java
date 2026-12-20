package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import org.junit.Test;

import java.math.BigInteger;
import java.util.Collections;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 95 (T7211-T7380) focused test. Every CCDRFinitePath operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-95"):
 * B (path groupoid, certified Wedderburn, gluing, Dirichlet energy), C (Pluecker ideal, nullcone, U5 traces), D (Tannakian reconstruction, H-ISO), E (fluctuation module on the CC comparator),
 * F (orientation, internal Dirac, quiver), G (homogeneity, modes, post-event map, transfer gap, quotient chain), H (E8 Vinberg supports), the three new concrete algebras, and mutations.
 * The joint constraint census (joint-95, about 25 min) and the terminal operations that depend on it (gate-95, diagram-95, provenance-95, export-session95) are exercised by the
 * evidence export (Session95Export) and re-checked by tools/session95/verify_session95.py; they are deliberately not run here.
 */
public class Session95CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final String Z = "takes []";
    static int at(RationalMatrix m, int r, int c) { return m.get(r, c).numerator().intValue(); }

    @Test public void blockBConnection() {                                                              // T7226-T7247
        RationalMatrix gr = get(DAOModuleFlow.groupoid95(M, v())); row(gr, 17226, 16, 81, 129, 2, 94); row(gr, 17230, 17, 63, 24, 10);
        for (int r : rows(gr, 7228)) assertEquals(gr.get(r, 2), gr.get(r, 3));
        RationalMatrix wd = get(DAOModuleFlow.wedderburn95(M, v())); row(wd, 17235, 17, 17, 17); for (int r : rows(wd, 7231)) assertEquals(1, at(wd, r, 5));
        RationalMatrix gl = get(DAOModuleFlow.gluing95(M, v())); row(gl, 7241, 81, 28); assertEquals(1, rows(gl, 7243).size());
        RationalMatrix di = get(DAOModuleFlow.dirichlet95(M, v())); row(di, 7247, 0); row(di, 17246, 84);
        rejects(Z, () -> get(DAOModuleFlow.groupoid95(M, v(1))));
    }

    @Test public void blockCInvariants() {                                                              // T7251-T7272
        RationalMatrix pl = get(DAOModuleFlow.plucker95(M, v())); rowAt(pl, 7252, 0, 0); assertEquals(5, at(pl, rows(pl, 7252).get(0), 7)); row(pl, 7253, 7, 5, 1, 3, 1); row(pl, 27252, 1);
        RationalMatrix nu = get(DAOModuleFlow.nullcone95(M, v())); assertEquals(13, rows(nu, 7259).size()); row(nu, 7261, 0, 0);
        for (int r : rows(nu, 7259)) assertEquals(1, at(nu, r, 4));
        RationalMatrix tr = get(DAOModuleFlow.traces95(M, v())); assertEquals(5, rows(tr, 7264).size()); for (int r : rows(tr, 7264)) assertEquals(1, at(tr, r, 3));
        rejects(Z, () -> get(DAOModuleFlow.nullcone95(M, v(2))));
    }

    @Test public void blockDTannakian() {                                                               // T7276-T7292
        RationalMatrix ta = get(DAOModuleFlow.tannaka95(M, v())); row(ta, 7276, 9, 1, 1, 1); row(ta, 7279, 24, 24, 0, 0, 24, 0, 4, 1, 1); row(ta, 7281, 1, 1); row(ta, 17279, 1, 1, 1);
        RationalMatrix hi = get(DAOModuleFlow.hiso95(M, v())); rowAt(hi, 7284, 0, 2, 3, 3, 9, 9, 10, 10, 13, 13); rowAt(hi, 7284, 2, 4, 3, 3, 1, 1, 7, 7, 17, 17);
        row(hi, 7287, 0, 4, 5, 1, 1, 0, 0); row(hi, 7289, 12, 12, 1, 1); row(hi, 7291, 8, 0);
        rejects(Z, () -> get(DAOModuleFlow.hiso95(M, v(3))));
    }

    @Test public void blockESpectralComparator() {                                                      // T7296-T7302
        RationalMatrix fl = get(DAOModuleFlow.fluct95(M, v())); assertEquals(1, at(fl, rows(fl, 7302).get(0), 13)); assertEquals(8, at(fl, rows(fl, 7302).get(0), 1));
        row(fl, 7300); assertEquals(1, at(fl, rows(fl, 7300).get(0), 3)); assertEquals(0, at(fl, rows(fl, 7301).get(0), 1));
        rejects(Z, () -> get(DAOModuleFlow.fluct95(M, v(4))));
    }

    @Test public void blockFOrientationFamily() {                                                       // T7316-T7324
        RationalMatrix or = get(DAOModuleFlow.orientation95(M, v())); assertEquals(55, at(or, rows(or, 7318).get(0), 1)); row(or, 7319, 0);
        RationalMatrix dr = get(DAOModuleFlow.dirac95(M, v())); assertEquals(16, rows(dr, 7321).size()); for (int r : rows(dr, 7321)) assertEquals(1, at(dr, r, 4));
        RationalMatrix qu = get(DAOModuleFlow.quiver95(M, v())); row(qu, 17323, 84, 13);
        rejects(Z, () -> get(DAOModuleFlow.dirac95(M, v(5))));
    }

    @Test public void blockGTrigger() {                                                                 // T7326-T7352
        RationalMatrix ho = get(DAOModuleFlow.homog95(M, v())); for (int r : rows(ho, 17329)) assertEquals(0, at(ho, r, 3)); for (int r : rows(ho, 7327)) assertEquals(1, at(ho, r, 4));
        RationalMatrix mo = get(DAOModuleFlow.modes95(M, v())); for (int r : rows(mo, 7336)) assertEquals(0, at(mo, r, 1)); for (int r : rows(mo, 7337)) assertEquals(1, at(mo, r, 4));
        RationalMatrix pv = get(DAOModuleFlow.postevent95(M, v())); for (int r : rows(pv, 7339)) { assertEquals(1, at(pv, r, 3)); assertEquals(1, at(pv, r, 4)); }
        RationalMatrix tf = get(DAOModuleFlow.transfer95(M, v())); assertEquals(1, at(tf, rows(tf, 7341).get(0), 9)); row(tf, 7342, 0);
        RationalMatrix qo = get(DAOModuleFlow.quotient95(M, v())); for (int r : rows(qo, 7349)) assertEquals(1, at(qo, r, 7)); assertEquals(2, at(qo, rows(qo, 7352).get(0), 5));
        rejects(Z, () -> get(DAOModuleFlow.quotient95(M, v(6))));
    }

    @Test public void blockHE8Supports() {                                                              // T7361-T7362
        RationalMatrix e8 = get(DAOModuleFlow.e8Supports95(M, v())); row(e8, 17361, 40, 50, 1);
        rowAt(e8, 7361, 0, 1, 50, 1); rowAt(e8, 7361, 1, 2, 975, 3); rowAt(e8, 7361, 2, 3, 9600, 6); rowAt(e8, 7361, 3, 4, 51900, 14); row(e8, 7362, 4, 0, 0);
    }

    @Test public void newConcreteAlgebras() {                                                           // T7226, T7251, T7276, T7368 (Algebra -> concrete builder -> MathTool flow)
        Object g = flow(M.naturals, BigInteger.valueOf(3)).performAlgebraTransfer("GraphHolonomyStar(K).complex").collectAlgebraItems().get(0).getResult();
        assertTrue(g instanceof HolonomyTransportGraph);
        assertEquals(BigInteger.ONE, res(flow(M.graphHolonomyStars, (HolonomyTransportGraph) g).performAlgebraTransfer("path-groupoid")));
        RationalMatrix w = res(flow(M.graphHolonomyStars, (HolonomyTransportGraph) g).performAlgebraUnsafe("wedderburn", BigInteger.ZERO));
        assertEquals(1, w.rows()); assertEquals(1, at(w, 0, 0)); assertEquals(5, at(w, 0, 1));
        assertEquals(BigInteger.valueOf(25), res(flow(M.graphHolonomyStars, (HolonomyTransportGraph) g).performLeftProjectionOperation("commutant", BigInteger.ZERO)));
        assertEquals(Boolean.TRUE, res(flow(M.graphHolonomyStars, (HolonomyTransportGraph) g).performAlgebraUnsafe("path-independence", vec(0, 1, 0))));
        assertThrows(RuntimeException.class, () -> res(flow(M.graphHolonomyStars, (HolonomyTransportGraph) g).performAlgebraUnsafe("path-independence", vec(0, 1))));
        assertThrows(RuntimeException.class, () -> flow(M.naturals, BigInteger.valueOf(16)).performAlgebraTransfer("GraphHolonomyStar(K).complex").collectAlgebraItems());
        Object p = flow(M.naturals, BigInteger.ONE).performAlgebraTransfer("ReductiveIncidenceInvariant(Q).plucker-ring").collectAlgebraItems().get(0).getResult();
        mathematics.linear.RationalVector gb = res(flow(M.incidenceInvariants, (IncidenceInvariantRing) p).performAlgebraTransfer("groebner-basis"));
        assertEquals(5, gb.get(0).numerator().intValue());                                                      // Pluecker grevlex basis 5
        assertEquals(BigInteger.valueOf(50), res(flow(M.incidenceInvariants, (IncidenceInvariantRing) p).performLeftProjectionOperation("hilbert-function", BigInteger.valueOf(2))));
        assertEquals(Boolean.FALSE, res(flow(M.incidenceInvariants, (IncidenceInvariantRing) p).performAlgebraUnsafe("ideal-member", mathematics.calculus.MultivariatePolynomial.variable(10, 0))));
        Object s0 = flow(M.naturals, BigInteger.ZERO).performAlgebraTransfer("ReductiveIncidenceInvariant(Q).star").collectAlgebraItems().get(0).getResult();
        assertEquals(Boolean.TRUE, res(flow(M.incidenceInvariants, (IncidenceInvariantRing) s0).performAlgebraTransfer("nullcone-certificate")));
        assertThrows(RuntimeException.class, () -> res(flow(M.incidenceInvariants, (IncidenceInvariantRing) p).performAlgebraTransfer("nullcone-certificate")));
        Object L = flow(M.naturals, BigInteger.ONE).performAlgebraTransfer("TannakianReconstruction(Q(i)).object").collectAlgebraItems().get(0).getResult();
        TannakianCategoryObject l = (TannakianCategoryObject) L;
        assertEquals(Boolean.TRUE, res(flow(M.tannakianReconstruction, l).performAlgebraTransfer("schur-test")));
        assertEquals(BigInteger.valueOf(24), res(flow(M.tannakianReconstruction, l).performAlgebraTransfer("reconstruct-lie")));
        TannakianCategoryObject ll = res(flow(M.tannakianReconstruction, l).performOperation("tensor", l));
        assertEquals(BigInteger.valueOf(2), res(flow(M.tannakianReconstruction, ll).performAlgebraTransfer("end")));     // L (x) L = Sym^2 + Lambda^2
        assertEquals(BigInteger.ZERO, res(flow(M.tannakianReconstruction, l).performCustomResultOperation("hom", l.dual())));
        assertEquals(BigInteger.valueOf(8), res(flow(M.tannakianReconstruction, TannakianCategoryObject.basic(BigInteger.valueOf(8))).performCustomResultOperation("hom-character", TannakianCategoryObject.basic(BigInteger.valueOf(8)))));
        mathematics.linear.RationalVector pe = res(flow(M.naturals, BigInteger.valueOf(71)).performAlgebraTransfer("ExceptionalJordanPair(Q(i)).star-joint-peirce"));
        assertEquals(4, pe.get(0).numerator().intValue());
        RationalMatrix fr = frame(new long[][]{{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 1, 0, 0, 0, 0, 0, 0, 0, 0}}), bad = frame(new long[][]{{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 1, 0, 0, 0, 0}});
        assertEquals(Boolean.TRUE, res(flow(M.rectangularMatrices, fr).performAlgebraTransfer("CliffordMinimalIdeal(Q).h-iso-test")));
        assertEquals(Boolean.FALSE, res(flow(M.rectangularMatrices, bad).performAlgebraTransfer("CliffordMinimalIdeal(Q).h-iso-test")));
        assertEquals(BigInteger.valueOf(12), res(flow(M.rectangularMatrices, fr).performAlgebraTransfer("CliffordMinimalIdeal(Q).ec-splitting")));
        assertFalse(HolonomyTransportGraph.valid(null)); assertFalse(TannakianCategoryObject.valid(null)); assertFalse(IncidenceInvariantRing.valid(null));
    }
    static <T> algebraflow.IAlgebraFlow<T> flow(algebra.concrete.ConcreteAlgebra<T> a, T x) { return M.flow(a, Collections.singletonList(x)); }
    @SuppressWarnings("unchecked") static <K> K res(algebraflow.IAlgebraFlow<?> f) { return (K) f.collectAlgebraItems().get(0).getResult(); }
    static mathematics.linear.RationalVector vec(long... x) { mathematics.numbers.Rational[] r = new mathematics.numbers.Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = mathematics.numbers.Rational.of(x[i]); return new mathematics.linear.RationalVector(r); }
    static RationalMatrix frame(long[][] x) { mathematics.numbers.Rational[][] r = new mathematics.numbers.Rational[x.length][]; for (int i = 0; i < x.length; i++) { r[i] = new mathematics.numbers.Rational[x[i].length]; for (int j = 0; j < x[i].length; j++) r[i][j] = mathematics.numbers.Rational.of(x[i][j]); } return new RationalMatrix(r); }

    @Test public void mutations() {
        // M1 (T7326) hard-coded literal: the S94 row 7166 claims a critical point, the S95 dilation derivation has none
        RationalMatrix ho = get(DAOModuleFlow.homog95(M, v())); boolean crit = false; for (int r : rows(ho, 17329)) crit |= at(ho, r, 3) != 0; assertFalse(crit);
        // M2 (T7296) block-count criterion on the valid CC comparator rejects it: method invalid
        RationalMatrix fl = get(DAOModuleFlow.fluct95(M, v())); row(fl, 7296, 4, 1, 1);
        // M3 Rule 117: an SL5-invariant selector cannot separate nullcone configurations (all one-line stars have zero brackets)
        RationalMatrix nu = get(DAOModuleFlow.nullcone95(M, v())); for (int r : rows(nu, 7259)) assertEquals(0, at(nu, r, 5));
        // M4 gate truth table over 11 layers
        int[] z = new int[11]; assertEquals(0, Session94Terminal.label(z)); z[3] = 1; assertEquals(1, Session94Terminal.label(z)); z[10] = 2; assertEquals(2, Session94Terminal.label(z));
    }
}
