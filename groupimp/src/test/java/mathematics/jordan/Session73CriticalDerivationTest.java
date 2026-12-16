package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.Session71StructGate;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session73StructGate;
import mathematics.topology.Session73TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 73 (T3471-T3640) focused test (fast exact checks; the P1 stack runs standalone). Every operation is called through its registered
 * Algebra -> AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-73"). Block B (P1 star tasks, PR-P1-2, PR-X7b), Block C (cohomogeneity one, Peirce
 * sequence / PR-SEQ / PR-MIN, invariants, idempotent route, pair functionals, PR-P7/P8/P9 selection), Block D (D_EJP, PR-SH-1), Block E (PR-DT-2),
 * Block F (e8, one Jacobi sample triple), Block H (typed graph v8, STRUCT73 with path differentiation, gate semantics).
 */
public class Session73CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static RationalVector q(String... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = parse(x[i]); return new RationalVector(r); }

    @Test public void blockBP1StarTasks() {                                                   // T3486-T3491
        RationalMatrix f = get(DAOModuleFlow.faceNormalisation73(M, q("3/4")));
        rowAt(f, 3486, 0, 1, "3/4", 45, 45, 45, 45, 45, 45); rowAt(f, 3486, 1, 2, 40, 40, 40, 40, 40, 4, 4); rowAt(f, 3486, 2, 3, 1, 5, 13, 65); rowAt(f, 3486, 3, 4, 1, 1);
        RationalMatrix b = get(DAOModuleFlow.routeB73(M, q("3/4")));
        rowAt(b, 3487, 0, 1, "3/4", 3, 1, 1, 1); rowAt(b, 3487, 1, 2, 8, 4, 2, 1, 8, 4, 2); rowAt(b, 3487, 2, 3, 3, 1, 8, 1); row(b, 3488, 2, 0, 1);
        RationalMatrix k = get(DAOModuleFlow.kdFirstOrder73(M, v(3, 1)));
        row(k, 3489, 1, 3, 1, 450, 15, 75, 150, 165); rowAt(k, 3489, 1, 2, 1, 150, 1, 3000, 1); row(k, 3490, 1, 165, 165, 1, 300); row(k, 3491, 1, 1, 1, 0, 0, 0, 15, 6);
        rejects("", () -> get(DAOModuleFlow.kdFirstOrder73(M, v(3))));
    }

    @Test public void blockBP1InternalMuDomainBridgeAndX7b() {                               // T3492-T3504 (PR-P1-2, PR-X7b)
        RationalMatrix in = get(DAOModuleFlow.p1Internal73(M, q("5", "3/4")));
        row(in, 3496, 1, 32, 4, 1, 1, 1, 1, 6); rowAt(in, 3496, 1, 2, 4, -1, 1, 6, 2, 1); row(in, 3498, 13, 13, 1, 1); row(in, 3499, 0, 10, 1, 2, 1);
        row(in, 3492, 1, 1, 4, 0, 1); rowAt(in, 3492, 1, 2, 25, 4); row(in, 3503, 1, 1, 1); row(in, 3504, 144, 0, 4, 3);
        RationalMatrix mu = get(DAOModuleFlow.p1Mu2Domain73(M, q("5", "3/4")));
        row(mu, 3497, 1, 6, 1); rowAt(mu, 3497, 1, 2, 1, 1, 3, -1, 0, -1); rowAt(mu, 3497, 2, 2, 2, "1/2", 12, -1, 0, -1); rowAt(mu, 3497, 3, 2, "3/2", 3, "3/2", -1, 0, -1);
        rowAt(mu, 3497, 4, 3, 1, 1); row(mu, 3500, 3, 1, 1, 4, 2);
        RationalMatrix br = get(DAOModuleFlow.p1Bridge73(M, q("5", "3/4")));
        row(br, 3494, 1, 4, 2, 2, 6, 6); rowAt(br, 3494, 1, 2, 2, 2, -12, -3); rowAt(br, 3494, 2, 3, 1, 0, 1, 1); row(br, 3495, 1, 1, 1, 3);
        row(get(DAOModuleFlow.p1HyperchargeX7b73(M, q("5", "3/4"))), 3501, 1, -1, 16, 16, 0, 1);
    }

    @Test public void blockCPeirceSequenceInvariantsAndIdempotents() {                       // T3511-T3515, T3525-T3528
        RationalMatrix c = get(DAOModuleFlow.ejpCohomogeneity73(M, v(0)));
        rowAt(c, 3511, 0, 46, 25, 22, 16, 21, 24, 30, 31, 1); rowAt(c, 3511, 1, 2, 1, 0, 1); rowAt(c, 3511, 2, "1/6", "1/12", "1/12", "1/6", 1, 1);
        RationalMatrix s = get(DAOModuleFlow.peirceSequence73(M, v(0)));
        row(s, 3512, 1, 10, 5, 1, 1, 0, 54, 54); row(s, 3525, 1, 1, 12, 0, 12);
        rowAt(s, 3513, 0, 1, 12, 11, 11, 1, 13); rowAt(s, 3513, 1, 2, 16, 15, 15, 1, 9); rowAt(s, 3513, 2, 3, 7, 6, 6, 1, 18); rowAt(s, 3513, 3, 4, 11, 10, 10, 1, 14);
        for (int i = 4; i < 8; i++) rowAt(s, 3513, i, i + 1, 7, 6, 6, 1, 18);
        row(s, 3526, 2, 13, 9, 1); row(s, 3527, 21, 21, 0, 1);                                          // PR-MIN selects u(4): falsification watch flag
        RationalMatrix inv = get(DAOModuleFlow.ejpPairInvariants73(M, v(0)));
        rowAt(inv, 3514, 2, 3, 0, 6, 3, 3, 0, 1); rowAt(inv, 3514, 9, 9, 1, 3, 4);                       // only I3 separates (6, 3, 3, 0)
        RationalMatrix id = get(DAOModuleFlow.ejpIdempotentRoute73(M, v(0)));
        rowAt(id, 3515, 0, 1, 1, 1, 1, 1, 1); rowAt(id, 3515, 1, 27, 24, 1);
    }

    @Test public void blockCPathSelection() {                                                // T3518-T3524 (PR-P7-2/3, PR-P8-2/3, PR-P9-2/3)
        RationalMatrix f = get(DAOModuleFlow.pairFunctionals73(M, v(0)));
        rowAt(f, 3518, 0, 0, 0, 2, 6, 0, 0, 1, 1, "1/2", "3520/81"); rowAt(f, 3518, 1, 0, 1, 1, 0, 6, 0, 0, "5/7", 0, "1984/81"); rowAt(f, 3518, 3, 0, 3, 0, 0, 0, 6, 0, "3/7", 0, "320/27");
        row(get(DAOModuleFlow.pairSelectionP773(M, v(3, 2, 1, 2))), 3520, 6, 14, 1, 2, "58/7", 64, 3, 3, 128, 256, 512);
        row(get(DAOModuleFlow.pairSelectionP773(M, v(3, 2, -1, 2))), 3520, 6, 14, -1, 2, -14, 4, 1, 0, 56);
        row(get(DAOModuleFlow.pairSelectionP773(M, v(4, 3, 1, 2))), 3520, 12, 30, 1, 2, "130/7", 26244, 314, 3, 87480, 349920, 349920);
        row(get(DAOModuleFlow.pairSelectionP873(M, v(1, 1, 2))), 3522, 4, 6, 3, 1, 1, 2, "1/14", 4, 1, 2, 8, 0, 16);
        row(get(DAOModuleFlow.pairSelectionP873(M, v(6, 1, 2))), 3522, 6, 12, 7, 1, 1, 2, "11/14", 4, 1, 2, 16, 0, 32);
        rejects("sigma8", () -> get(DAOModuleFlow.pairSelectionP873(M, v(1, 0, 2))));
        row(get(DAOModuleFlow.pairSelectionP973(M, v(2, 2))), 3524, 2, 2, 6, "640/27", 2, 1, 2, 0, 2);
        row(get(DAOModuleFlow.pairSelectionP973(M, v(0, 2))), 3524, 0, 2, "1984/81", "1984/81", "320/27", "3520/81", "320/27", 0, 1);
    }

    @Test public void blockDSpectralActionAndBlockEDoubletTriplet() {                        // T3541-T3551 (PR-SH-1), T3566-T3573 (PR-DT-2)
        RationalMatrix sa = get(DAOModuleFlow.ejpSpectralAction73(M, v(0)));
        row(sa, 3541, 52, 1, 1, 1, 188); row(sa, 3545, 1, 1, "5/3", "4/9", 1, "5/18", 1); row(sa, 3546, "5/9", "2/9", "2/9", 0, 0, 0, 1, 2);
        row(sa, 3529, "7/18", "1/6", 0, 1, "1/9", "1/9", 0, 1, "-2/3", "2/3", "-4/9", "4/9"); row(sa, 3547, "5/324", "1/108", "1/324", "2/27", 1, 1, 2);
        rowAt(sa, 3548, 0, "5/54", "5/54", "4/27", "1/27", 1, "1/3", 1); rowAt(sa, 3548, 1, 2, "5/54", "5/54", "4/27", "1/27", "5/54", "5/54", 0);
        row(sa, 3549, "1/8", "1/8", "1/8", "1/8", "1/16", "1/16", 1, 1, "5/54", "5/54", 0, 9, 7, 9); row(sa, 3551, 21, 13, 3, 3);
        RationalMatrix dt = get(DAOModuleFlow.doubletTripletPortal73(M, v(0)));
        row(dt, 3566, 1, 1, 3, 1, 2); rowAt(dt, 3567, 0, 1, 0, 0, "1/4", 0, "1/4", 0); rowAt(dt, 3567, 2, 1, 1, "1/4", "1/4", 0, 1, 0); rowAt(dt, 3567, 3, 0, 1, 0);
        rowAt(dt, 3568, 2, 3, 2, 2, 3, 0, 5); row(dt, 3569, 2, 1); row(dt, 3570, 1, 1, 0); row(dt, 3572, 21, 13, 3);
    }

    @Test public void blockFE8() {                                                           // T3586-T3589
        RationalMatrix e = get(DAOModuleFlow.e8Construction73(M, v(1)));
        row(e, 3586, 133, 3, 112, 248, 1, -24, 1, 0, 0); row(e, 3587, 12, -24, 1, 112, 136, 1, 0); row(e, 3588, 8, 8, 1, 3, 4); row(e, 3589, 6, 0, 6, 27, 27, 27, 27, 1);
        rejects("sample triples", () -> get(DAOModuleFlow.e8Construction73(M, v(0))));
    }

    @Test public void blockHTypedGraphV8AndStruct73() {                                     // T3538, T3631-T3633
        RationalMatrix g = get(DAOModuleFlow.typedGraph73(M, v(0, 0)));
        for (int j = 0; j < 8; j++) assertEquals(Rational.of(new long[]{691, 1200, 40, 0, 44, 4, 102, 1}[j]), g.get(0, j));   // 0 violations; Session 72 statuses unchanged
        RationalMatrix g2 = get(DAOModuleFlow.typedGraph73(M, v(2, 0)));
        for (int j = 0; j < 11; j++) assertEquals(Rational.of(new long[]{3, 3, 4, 4, 0, 0, 0, 0, 2, 2, 0}[j]), g2.get(0, j));  // P7 differs from P8 and P9 in S1, S2
        for (int p : new int[]{1, 7, 8, 9}) { RationalMatrix s = get(DAOModuleFlow.structGate73(M, v(p, 0))); assertEquals(Rational.of(2), s.get(11, 1)); assertEquals(Rational.of(11), s.get(11, 2)); }
        RationalMatrix p7 = get(DAOModuleFlow.structGate73(M, v(7, 0))), p8 = get(DAOModuleFlow.structGate73(M, v(8, 0))), p9 = get(DAOModuleFlow.structGate73(M, v(9, 0)));
        assertEquals(Rational.ZERO, p7.get(0, 8)); assertEquals(Rational.ONE, p7.get(0, 7));                // P7 S1: UNDERDETERMINED (PR-P7), not FALSIFIED
        assertEquals(Rational.ONE, p8.get(0, 8)); assertEquals(Rational.ONE, p9.get(0, 8));                 // P8, P9 S1: FALSIFIED (orthogonal selected)
        RationalMatrix p7x = get(DAOModuleFlow.structGate73(M, v(7, 1)));
        for (int s = 0; s < 10; s++) assertEquals(Rational.of(2), p7x.get(s, 1)); assertEquals(Rational.of(2), p7x.get(11, 1));
        // gate semantics: a tampered witness mismatches, a missing comparator never counts as good
        Session71TypedGraph tg = Session73TypedGraph.spec(); Session71TypedGraph.Eval ev = tg.eval(tg.enabled(1));
        Map<String, String> wit = new TreeMap<>(Session72Witness.witnesses()), cmp = new TreeMap<>(); cmp.put("S1", wit.get("S1")); wit.put("S1", "su3:8,su2:2,u1:1");
        Session71StructGate.Row bad = Session73StructGate.evaluate(tg, ev, "P7", wit, cmp); assertEquals(2, bad.comps[0].comparatorCode); assertTrue(bad.blocking.contains("S1"));
        Session71StructGate.Row none = Session73StructGate.evaluate(tg, ev, "P7", Session72Witness.witnesses(), new TreeMap<>()); for (int s : new int[]{0, 1, 2, 3, 4, 6, 8}) assertEquals(3, none.comps[s].comparatorCode);
        assertEquals(2, none.outcome);
    }
}
