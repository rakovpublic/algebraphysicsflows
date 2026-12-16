package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 71 (T3131-T3300) focused test: every operation runs through its registered Algebra -> AlgebraFlow transfer (DAOModuleFlow).
 * Block A: exact u*(6), u*(7) certificates; orbit checker; Java typed graph (S68/S70 statuses unchanged, 54 N-gates) and the STRUCT gate.
 * Block B: stabiliser lattice / roots / Albert isotropy (Michel stationarity kept separate from selection). Block C: real structure, Higgs orbit,
 * B-L, Yukawa inventory. Block D: Freudenthal triple / e7. Blocks F/G/H: selector orbits, vertex-built connections, CFS isotropy.
 */
public class Session71CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static RationalVector m2(long m) { return new RationalVector(new Rational[]{Rational.of(m), Rational.of(11, 10)}); }

    @Test public void blockAExactUStarAndOrbitChecker() {                                  // T3137, T3143-T3144
        RationalMatrix a = get(DAOModuleFlow.mtwoCertificate71(M, m2(6)));
        row(a, 3143, 6, 174, 1, 1, 1, 1); rowAt(a, 3143, 1, "18254909039/2399022840", "499796425/65682216", "1966897/1000000", "983449/500000", 1, 1);
        row(a, 3144, "10817939/5000000", 1, 1);
        RationalMatrix b = get(DAOModuleFlow.mtwoCertificate71(M, m2(7)));
        row(b, 3143, 7, 969, 1, 1, 1, 1); rowAt(b, 3143, 1, "39669585/3652672", "31608241909/2910404400", "2214533/1000000", "1107267/500000", 1, 1);
        row(b, 3144, "12179937/5000000", 1, 1);
        RationalMatrix o = get(DAOModuleFlow.orbitChecker71(M, v(3, 3, 1, 6, 0, 1, 2, 0, 2, 1, 1, 0, 2, 1, 2, 0, 2, 0, 1, 2, 1, 0, 2, 1, 2, 0, 1, 0, 2)));
        row(o, 3137, 6, 6, 1, 1, 1, 6, 6);
        RationalMatrix o2 = get(DAOModuleFlow.orbitChecker71(M, v(3, 3, 0, 3, 0, 0, 0, 1, 1, 1, 0, 1, 2, 1, 1, 2, 0)));
        row(o2, 3137, 3, 3, 3, 0, 0, 3, 1);
        rejects("", () -> get(DAOModuleFlow.mtwoCertificate71(M, m2(8))));
    }

    @Test public void blockATypedGraphAndStructGate() {                                    // T3135-T3140, T3286-T3290
        RationalMatrix g = get(DAOModuleFlow.typedGraph71(M, v(0, 0)));
        row(g, 493, 739, 29, 0, 54, 99, 9);                                                  // rows begin with #nodes here (no task code)
        assertEquals(Rational.of(0), g.get(2, 0)); assertEquals(Rational.of(54), g.get(2, 2)); assertEquals(Rational.of(203), g.get(2, 3)); assertEquals(Rational.of(119), g.get(2, 4));
        assertEquals(Rational.ONE, g.get(2, 6)); assertEquals(Rational.ONE, g.get(2, 7));      // S68 statuses unchanged; no old node rewired
        RationalMatrix gx = get(DAOModuleFlow.typedGraph71(M, v(0, 1))); assertEquals(Rational.of(18), gx.get(2, 1)); assertEquals(Rational.of(36), gx.get(2, 2));
        RationalMatrix t3 = get(DAOModuleFlow.typedGraph71(M, v(3, 1))); for (int j = 0; j < 4; j++) assertEquals(Rational.ZERO, t3.get(0, j)); // no X1a/X3/X4 tag in STRUCT, isolation rules
        RationalMatrix e = get(DAOModuleFlow.extensionRegister71(M, v(1))); for (int j = 0; j < 7; j++) assertEquals(Rational.of(new long[]{29, 1, 2, 26, 1, 1, 2}[j]), e.get(0, j));
        for (int p : new int[]{1, 7, 8, 9}) { RationalMatrix s = get(DAOModuleFlow.structGate71(M, v(p, 0))); assertEquals(Rational.of(2), s.get(11, 1)); assertEquals(Rational.of(11), s.get(11, 2)); }
        RationalMatrix p7 = get(DAOModuleFlow.structGate71(M, v(7, 1)));
        for (int s = 0; s < 7; s++) { assertEquals(Rational.of(2), p7.get(s, 1)); assertEquals(Rational.of(2), p7.get(s, 2)); }   // S1-S7 CONDITIONAL_ON[X10.P7, X14 | X16.P7]
        assertEquals(Rational.ONE, p7.get(0, 4)); assertEquals(Rational.ONE, p7.get(0, 5));    // orbit node in cone; comparator match
        assertEquals(Rational.of(4), p7.get(8, 1)); assertEquals(Rational.of(2), p7.get(9, 1)); assertEquals(Rational.of(3), p7.get(10, 1));
        RationalMatrix ch = get(DAOModuleFlow.structGate71(M, v(0, 0)));
        assertEquals(Rational.ONE, ch.get(0, 1)); assertEquals(Rational.ONE, ch.get(0, 2)); assertEquals(Rational.ZERO, ch.get(0, 3));   // MICHEL, ORBIT, not SELECTED
    }

    @Test public void blockBSelectionChain() {                                             // T3146-T3160
        RationalMatrix c = get(DAOModuleFlow.ejpStabiliserChain71(M, v(0)));
        row(c, 3146, 46, 45, 25, 26, 25, 1, 24, 0); row(c, 3147, 24, 24, 1, 1, 1, 5, 5); row(c, 3148, 12, 14, 13, 12, 11, 0, 11, 11, 1, 14, 13);
        rowAt(c, 3149, 3, 1, 1, 6, -1, 1, 1); rowAt(c, 3149, 4, 1, 2, 1, -6, 0, 1);
        rowAt(c, 3150, 1, 1, 11, 0, 0); rowAt(c, 3150, 2, 2, 12, 1, 1, 3, -2, 4, -1, -6, 0); rowAt(c, 3150, 3, 3, 12, 0, 1, 3, 4, -2, -1, 0, -6); rowAt(c, 3150, 4, 4, 13, 0, 2);
        rowAt(c, 3150, 9, 9, 0, 1, 1); row(c, 3151, 40, 5, 20, 5, 20, 1, 4, 1, 1, 4, 0); row(c, 3152, 4, 8, 4, 8, 1, 3, 2, 1, 2, 1); row(c, 3153, 36, 35, 10, 1, 26);
        RationalMatrix a = get(DAOModuleFlow.ejpAlbertIsotropy71(M, v(0)));
        row(a, 3154, 79, 1, 46, 0, 47); rowAt(a, 3155, 0, 1, 46, 47, 33, 2, 1, 47, 1, 1); rowAt(a, 3155, 3, 4, 28, 29, 51, 6, 5, 31, 3, 0);
        row(a, 3156, 63, 62, 16, 1, 47); row(a, 3157, 52, 78, 26, 52, 0); row(a, 3158, 1, 1, 9, 16);
        RationalMatrix p = get(DAOModuleFlow.ejpNativePotential71(M, v(0)));
        row(p, 3159, 1, 1, "1/6", "1/12", 1, 25); rowAt(p, 3160, 0, 1, 12, 1, 11, 4, 1); rowAt(p, 3160, 1, 2, 16, 1, 15, 4, 0);
    }

    @Test public void blockCHiggsSectorAndYukawa() {                                      // T3176-T3196
        RationalMatrix r = get(DAOModuleFlow.ejpRealStructure71(M, v(0)));
        row(r, 3161, 4, 1, 0); row(r, 3162, 1, 1, 1); row(r, 3163, 64, 0, 0, 0, 0, 9); row(r, 3164, 4, 1, 1, 1, 2, 1);
        rowAt(r, 3165, 0, -3, 2, 2); rowAt(r, 3165, 3, 3, 2, 2);
        RationalMatrix h = get(DAOModuleFlow.ejpHiggsSector71(M, v(0)));
        row(h, 3171, 12, 3, 9, 8, 1, 3, 3, 1); assertEquals(7, rows(h, 3172).size()); rowAt(h, 3172, 3, 0, 2);
        row(h, 3173, 46, 25, 12, 9, 21, 13, 3); row(h, 3174, 2, 1, 3, 1, 1, -1, -3, -3, 1); row(h, 3175, 1, 0, 0, 1); row(h, 3176, 2, 0);
        RationalMatrix y = get(DAOModuleFlow.ejpYukawaInventory71(M, v(0)));
        assertEquals(9, rows(y, 3189).size()); for (int i : rows(y, 3189)) { assertEquals(Rational.ONE, y.get(i, 4)); assertEquals(Rational.ZERO, y.get(i, 5)); }
        row(y, 3190, 9, 9, 4, 5, 0, 1, 1);
    }

    @Test public void blockDFreudenthalE7() {                                              // T3202, T3205
        RationalMatrix f = get(DAOModuleFlow.ejpFtsE771(M, v(0)));
        row(f, 3191, 56, 1, 54, 133, 0, 1, 4, 4, -4); row(f, 3192, 4, 532, 0, 1); row(f, 3193, 1, 27, 79, 27, 1); row(f, 3194, 54, 79, 0, 1); row(f, 3195, 1, 27, 27, 1, 1);
    }

    @Test public void blocksFGHSelectorsConnectionsCfs() {                                 // T3162-T3164, T3251, T3267, T3276-T3279
        RationalMatrix s = get(DAOModuleFlow.selectorOrbits71(M, v(3, 2, -1)));
        row(s, 3201, 6, 14, 16, 16); row(s, 3202, 729, -14, 3, 1, 1, 1, 1); row(s, 3203, 1, 1, 1);
        RationalMatrix sp = get(DAOModuleFlow.selectorOrbits71(M, v(3, 2, 1))); row(sp, 3202, 729, 2, 108, 3, 3, 18, 0);
        RationalMatrix s33 = get(DAOModuleFlow.selectorOrbits71(M, v(3, 3, 1))); row(s33, 3201, 9, 21, 12, 12); row(s33, 3202, 19683, 0, 6, 1, 1, 1, 1); row(s33, 3203, 0, 3, 3);
        int[][] bd = {{4, 6, 3, 1, 81, -1, 6, 1}, {4, 5, 4, 2, 81, 0, 12, 2}, {3, 0, 0, 6, 27, 0, 27, 3}, {5, 10, 4, 1, 243, -2, 6, 1}, {4, 2, 2, 2, 81, 0, 36, 5}};
        for (int k = 1; k <= 5; k++) { RationalMatrix b = get(DAOModuleFlow.bdOrbits71(M, v(k))); int[] e = bd[k - 1]; row(b, 3211, e[0], e[1], e[2], e[3]); row(b, 3212, e[4], k == 2 ? "-1/2" : (Object) e[5], e[6], e[7]); }
        RationalMatrix c = get(DAOModuleFlow.vertexConnection71(M, v(0))); row(c, 3207, 8, 0, 8); row(c, 3215, 1, 0, 1);
        RationalMatrix f = get(DAOModuleFlow.cfsIsotropy71(M, v(0))); row(f, 3219, 14, 8, 6, 1); row(f, 3220, 1, 1, 8); row(f, 3221, 52, 36, 16, 28); row(f, 3222, 3);
        rejects("", () -> get(DAOModuleFlow.selectorOrbits71(M, v(5, 2, 1))));
        rejects("", () -> get(DAOModuleFlow.bdOrbits71(M, v(6))));
    }
}
