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
 * Session 70 (T2961-T3130) focused test: every operation runs through its registered Algebra -> AlgebraFlow transfer (DAOModuleFlow).
 * Block B (P1): exact coupling dictionary, M-2 decision (exact m &lt;= 5), entropy window and sector parity. Block E (P9 exceptional algebra):
 * global form Z4 (C11), chirality and anomalies, Albert Peirce-0 Higgs sector, Yukawa invariants, structure group and tripotent order.
 * Blocks F/G/H: exceptional transport, selectors and the CFS action, each path tested separately.
 */
public class Session70CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static RationalVector q(long a, long b, long... rest) { Rational[] r = new Rational[2 + rest.length]; r[0] = Rational.of(a); r[1] = Rational.of(b); for (int i = 0; i < rest.length; i++) r[2 + i] = Rational.of(rest[i]); return new RationalVector(r); }
    static RationalVector m2(long m) { return new RationalVector(new Rational[]{Rational.of(m), Rational.of(11, 10)}); }

    @Test public void blockBDictionaryDecisionEntropyParity() {                     // T2976-T2985, T2996
        int[] counts = {16, 35, 104, 449};
        for (int m = 1; m <= 4; m++) { RationalMatrix d = get(DAOModuleFlow.couplingDictionary70(M, v(m, 4))); row(d, 2976, m, 4, counts[m - 1], 1, 1, 1, 1); row(d, 2977, "1/2", -6, 0, 0, -1, 0, "1/2"); }
        String[][] br = {{"8667/25000", "173341/500000"}, {"555909/1000000", "555911/1000000"}, {"846599/1000000", "4233/5000"}, {"307039/250000", "1228157/1000000"}};
        for (int m = 1; m <= 4; m++) { RationalMatrix d = get(DAOModuleFlow.m2Decision70(M, m2(m))); row(d, 2978, m, null, br[m - 1][0], br[m - 1][1], null, 1, 1); rowAt(d, 2978, 1, 1, 1, null, null, "1/4"); }
        RationalMatrix d5 = get(DAOModuleFlow.m2Decision70(M, m2(5))); row(d5, 2978, 5, 43, "1626001/1000000", "813001/500000", "8943011/5000000", 1, 1); rowAt(d5, 2978, 1, 1, -1);
        RationalMatrix d7 = get(DAOModuleFlow.m2Decision70(M, m2(7))); row(d7, 2978, 7, 969, null, null, null, -1, -1);        // NUMERICAL branch
        double u7 = d7.get(0, 4).numerator().doubleValue() / d7.get(0, 4).denominator().doubleValue(); assertEquals(2.2145, u7, 1e-3);
        RationalMatrix e = get(DAOModuleFlow.entropyWindow70(M, v(6)));
        int[] st = {1, 1, 1, 3, 7, 30, 131}, tr = {1, 1, 1, 2, 3, 6, 10};
        for (int k = 0; k < 7; k++) rowAt(e, 2981, k, 5 + k, st[k], null, 1, tr[k], 1);
        row(e, 2982, "5187/10000", "5189/10000", 1, 1, "10000/5189", "256/27");
        RationalMatrix p = get(DAOModuleFlow.sectorParity70(M, new RationalVector(new Rational[]{Rational.of(4), Rational.of(11, 10), Rational.of(1, 4), Rational.of(4)})));
        row(p, 2983, 4, 1, 1, 1, 8);
        rejects("", () -> get(DAOModuleFlow.m2Decision70(M, m2(8))));
        rejects("", () -> get(DAOModuleFlow.couplingDictionary70(M, v(5, 4))));
    }

    @Test public void blockEGlobalFormChiralityAnomalies() {                         // T3041-T3046, T3051-T3052
        RationalMatrix g = get(DAOModuleFlow.ejpGlobalForm70(M, v(0)));
        row(g, 3041, 6, 1, 40, 1, 20, 5, 1); rowAt(g, 3041, 1, 1, 0, 0, 0, 0); rowAt(g, 3041, 2, 0, 1, 0, 0, 0);
        row(g, 3042, 4, 1, 3, 2, 1, 4);                                              // centre exp(2 pi i h) acts by i, -i, -1 on S+, S-, V: order 4
        row(g, 3043, 4, 1, 1, 0);                                                    // kernel Z4, connected centre: the Z2 quotient is impossible (C11)
        row(g, 3044, 6, 1, 1, 6, 1, 6);                                              // native Z6 (X11 closed natively)
        RationalMatrix c = get(DAOModuleFlow.ejpChiralityAnomaly70(M, v(0)));
        row(c, 3046, 6, 1, 12, 1, 1); row(c, 3045, 1, 1); row(c, 3051, 1, 6, 1); row(c, 3052, 0, 0, 0, 0, 4, 1);
    }

    @Test public void blockEAlbertHiggsYukawaStructureTripotents() {                // T3047-T3050, T3053-T3060
        RationalMatrix a = get(DAOModuleFlow.ejpAlbertHiggs70(M, v(0)));
        row(a, 3047, 46, 1, 4646);
        rowAt(a, 3047, 1, 2, 0, 1, -3); rowAt(a, 3047, 2, 3, 1, 0, -2); rowAt(a, 3047, 3, 3, 2, 0, 2); rowAt(a, 3047, 4, 2, 0, 1, 3);
        row(a, 3050, "4/3", "2/3", 1, 10, 1, 4, -2, 0);                              // e6-traceless charges 1 : -2 : 4
        row(a, 3048, 12, 9, 0, 1, 4, 1, 46, 36);                                     // native kappa is not a g''-real structure on A0
        row(a, 3049, 4, 1);
        row(a, 3058, 16, 16, 16, 8, 8, 8, 24, 10);
        RationalMatrix y = get(DAOModuleFlow.ejpYukawa70(M, v(0)));
        row(y, 3060, 224, 9, 4, 45, 1, 4, 46, 0);                                    // 9 g''-invariant, 1 so(10)-invariant, 0 for k
        assertEquals(9, rows(y, 3059).size());
        RationalMatrix s = get(DAOModuleFlow.ejpStructureGroup70(M, v(12))); row(s, 3053, 12, 0, 0, 0, 0, 0, 0);
        RationalMatrix t = get(DAOModuleFlow.ejpTripotentOrder70(M, v(0)));
        row(t, 3055, 0, 0, 0); row(t, 3056, 8, 4, 4, 8, 2); row(t, 3057, 0, 1, 4, 0, 0, 4);
    }

    @Test public void p7CdtTransportAndSelectors() {                                 // T3067-T3080
        RationalMatrix c = get(DAOModuleFlow.cdtTransport70(M, v(3, 2)));
        row(c, 3067, 14, 0, 0); row(c, 3068, 8, 6, 0, 0); row(c, 3071, 0, 1, 1); row(c, 3078, 16, 0, 0);
        RationalMatrix s = get(DAOModuleFlow.cdtSelector70(M, q(3, 2, -1)));
        row(s, 3073, 729, -14, 3, 1, 1); row(s, 3072, 1, 2, 2, 3); row(s, 3079, 2, 1); row(s, 3080, 10, 16, 1);
        RationalMatrix sp = get(DAOModuleFlow.cdtSelector70(M, q(3, 2, 1))); row(sp, 3073, 729, 2, 108, 1, 1);
        rejects("", () -> get(DAOModuleFlow.cdtTransport70(M, v(5, 4))));
    }

    @Test public void p8CstTransport() {                                              // T3087-T3093
        RationalMatrix ch = get(DAOModuleFlow.cstTransport70(M, v(1)));
        row(ch, 3087, 3, 1, 0, 0, 0); row(ch, 3088, 1, 0, 0); row(ch, 3089, 0, 64); row(ch, 3090, 93, 28); row(ch, 3093, 81, 6, 1, 1);
        RationalMatrix di = get(DAOModuleFlow.cstTransport70(M, v(2)));
        row(di, 3087, 4, 2, 0, 6, 1); row(di, 3088, 2, 0, 0); row(di, 3089, 0, 64); row(di, 3090, 73, 24); row(di, 3093, 81, 12, 1, 1);
        RationalMatrix an = get(DAOModuleFlow.cstTransport70(M, v(3))); row(an, 3093, 27, 27, 1, 1);
        rejects("", () -> get(DAOModuleFlow.cstTransport70(M, v(9))));
    }

    @Test public void p9CfsAction() {                                                 // T3103-T3109
        RationalMatrix c = get(DAOModuleFlow.cfsAction70(M, v(0)));
        row(c, 3104, 0, 0); row(c, 3103, 0); rowAt(c, 3106, 0, 3, 0, 0, 1); rowAt(c, 3106, 1, 4, "2/27", "2/27", 1); row(c, 3105, 0); row(c, 3108, 1, 0); row(c, 3109, 0);
    }
}
