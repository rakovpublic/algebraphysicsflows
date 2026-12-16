package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.Session71StructGate;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session72StructGate;
import mathematics.topology.Session72TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 72 (T3301-T3470) focused test (fast exact checks only; the m = 8 certificate runs in the standalone P1 stack, not here). Every operation is
 * called through its registered Algebra -> AlgebraFlow transfer (DAOModuleFlow). Block B: admissible quartic class, orbit values, phase diagram,
 * stabilisers, two-field invariants. Block C: native Higgs real structure, doublet-triplet operators and portal. Block D: symbolic Freudenthal
 * quartic, irreducible 56, triality. Block E: Bergman links, CFS kernel invariants. Block F: slab spin topology / index, spectral moments, shared
 * certificate. Block H: typed graph v7, STRUCT gate with native witnesses and the comparator-semantics repair.
 */
public class Session72CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static RationalVector q(String... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) { String[] f = x[i].split("/"); r[i] = f.length == 1 ? Rational.of(Long.parseLong(f[0])) : Rational.of(Long.parseLong(f[0]), Long.parseLong(f[1])); } return new RationalVector(r); }

    @Test public void blockBAdmissibleClassAndSelection() {                                // T3316-T3318, T3331, T3337
        RationalMatrix s = get(DAOModuleFlow.ejpSelectionClass72(M, v(0)));
        rowAt(s, 3316, 0, 6, 6, 0, 0, 1); rowAt(s, 3316, 1, 36, 72, 6, 0, 2, 0); rowAt(s, 3316, 2, 8, 2, 0, 1, 1);
        rowAt(s, 3317, 0, "1/6", "1/12", 1, 6); rowAt(s, 3317, 1, "1/12", "1/6", 1, 1, 1);
        rowAt(s, 3318, 0, -1, 1, 3, 1, 2, "-1/5", "5/4"); rowAt(s, 3318, 1, -1, 1, -3, 1, 1, "-1/2", "1/2"); rowAt(s, 3318, 2, -1, 1, 0, 1, 0, "-1/4", 1);
        rowAt(s, 3318, 3, 1, 1, 3, 1, -1, 0, "5/4"); rowAt(s, 3318, 4, -1, 1, -12, 0, 1, 0, -1);
        row(s, 3331, 25, 22, 16, 24, 21, 15, 12, 1);
        rowAt(s, 3337, 0, 1, 36, 0, 3, 0, 12); rowAt(s, 3337, 1, 2, 36, 0, 0, 0, 16); rowAt(s, 3337, 2, 3, 36, 36, 6, 6, 24); rowAt(s, 3337, 3, 1, 1);
        RationalMatrix sp = get(DAOModuleFlow.spectralMoments72(M, v(1, 1, 1)));                       // T3325-T3326 (PR-P1-1)
        rowAt(sp, 3325, 0, 1, 1, "1/2", 1, 1); rowAt(sp, 3325, 2, "3/2", "5/2", "11/4", 1, 0);
        rowAt(sp, 3326, 0, "1/4", "1/2", 1, "1/2", 1); rowAt(sp, 3326, 1, 1, -1, -1, "1/2", 1); rowAt(sp, 3326, 6, 1, 1, 1, "1/2");
        rejects("", () -> get(DAOModuleFlow.spectralMoments72(M, v(1, 0, 1))));
    }

    @Test public void blockCHiggsRealStructureAndDoubletTriplet() {                        // T3346-T3349, T3352, T3358
        RationalMatrix h = get(DAOModuleFlow.ejpHiggsRealStructure72(M, v(0)));
        rowAt(h, 3358, 0, 1, 4, 0, 0); rowAt(h, 3358, 1, 1, 1, 1, 1, 2); rowAt(h, 3358, 2, 58, 100, 1000, 1000, 100, 10); rowAt(h, 3358, 3, 0, 1, 1, 1);
        rowAt(h, 3358, 4, 36, 9, 36); rowAt(h, 3358, 5, 1, 9, 0, 0, 10, 0, 1); rowAt(h, 3358, 6, 1, 1, 4);
        rowAt(h, 3352, 0, -3, 2, 1, 4); rowAt(h, 3352, 1, -2, 3, 1, 6); rowAt(h, 3352, 2, 2, 3, 1, 6); rowAt(h, 3352, 3, 3, 2, 1, 4); rowAt(h, 3352, 4, 1, 1, 0);
        RationalMatrix d = get(DAOModuleFlow.ejpDoubletTriplet72(M, v(0)));
        row(d, 3346, 4, 4, 1, 1); row(d, 3347, 2, 1, 1, 0, 2, -2, 0, 0, 4);
        rowAt(d, 3348, 0, 1, "-3/4", "3/4", "-3/4", "3/4", 1, 1, 0); rowAt(d, 3348, 1, 2, "3/4", "3/4", "-3/4", "-3/4", 1, 1, 0); rowAt(d, 3348, 2, 3, "-3/4", "-3/4", "3/4", "3/4", 0, 1, 0);
        rowAt(d, 3348, 3, 1, 2, 1); rowAt(d, 3348, 4, 0, "3/2", "-3/2", 0, "-3/2", "3/2"); rowAt(d, 3348, 5, 9, 33, 1); row(d, 3349, 1, 0);
    }

    @Test public void blockDFreudenthalAndTriality() {                                     // T3366, T3373-T3374, T3385
        RationalMatrix f = get(DAOModuleFlow.ejpFreudenthalSymbolic72(M, v(0)));
        rowAt(f, 3366, 0, 56, 1, 54, 133, 0); rowAt(f, 3366, 1, 2771, 54, 26244, 1, 1, 4, 4, -4, 54); rowAt(f, 3366, 2, 1, 1, 27, 27, 1);
        rowAt(f, 3385, 0, 27, 27, 27, 1); rowAt(f, 3385, 1, 1, 0, 1);
        row(get(DAOModuleFlow.ejpTriality72(M, v(0))), 3374, 14, 8, 0, 1, 2, 1, 3, 0);
    }

    @Test public void blockELinksAndKernelTransport() {                                   // T3402-T3403, T3405, T3409
        RationalMatrix b = get(DAOModuleFlow.ejpBergmanLinks72(M, v(0)));
        rowAt(b, 3409, 0, 1, 0, 14, "1269319/86436", 0); rowAt(b, 3409, 1, 8, 8, 0, 7); rowAt(b, 3409, 2, 1, 0, 1);
        RationalMatrix c = get(DAOModuleFlow.ejpCfsConnection72(M, v(0)));
        row(c, 3402, 1, 1, 1); row(c, 3403, -13, -33, 1, 1, 1, 0);
    }

    @Test public void blockFSpinTopologyIndexAndSharedCertificate() {                      // T3306, T3416, T3426
        RationalMatrix t = get(DAOModuleFlow.spinTopology72(M, v(0)));
        rowAt(t, 3416, 0, 10, 35, 60, 55, 20, 1, 1); rowAt(t, 3416, 1, 1, 0, 0, 1, 0, 1, 1, 1); rowAt(t, 3416, 2, 1, 0, 1, 0, 0, 1); row(t, 3426, 0, 0, 0, 0, 0, 0, 0);
        RationalMatrix a = get(DAOModuleFlow.mtwoCertificate72(M, q("6", "11/10")));               // shared Collatz-Wielandt routine: Session 71 values reproduced
        rowAt(a, 3306, 0, 6, 174, 1, 1, 1, 1); rowAt(a, 3306, 1, "18254909039/2399022840", "499796425/65682216", "1966897/1000000", "983449/500000", 1, 1);
        RationalMatrix a71 = get(DAOModuleFlow.mtwoCertificate71(M, q("6", "11/10"))); row(a71, 3143, 6, 174, 1, 1, 1, 1); row(a71, 3144, "10817939/5000000", 1, 1);
        rejects("", () -> get(DAOModuleFlow.mtwoCertificate72(M, q("10", "11/10"))));
    }

    @Test public void blockHTypedGraphGateAndNativeWitnesses() {                           // T3308, T3454-T3459
        RationalMatrix g = get(DAOModuleFlow.typedGraph72(M, v(0, 0)));
        for (int j = 0; j < 8; j++) assertEquals(Rational.of(new long[]{589, 963, 34, 0, 44, 4, 96, 1}[j]), g.get(0, j));   // 0 violations; pre-existing statuses unchanged
        RationalMatrix g2 = get(DAOModuleFlow.typedGraph72(M, v(2, 1))); for (int j = 0; j < 7; j++) assertEquals(Rational.of(new long[]{0, 0, 0, 0, 0, 4, 1}[j]), g2.get(0, j));
        RationalMatrix w = get(DAOModuleFlow.ejpStructWitness72(M, v(0)));
        rowAt(w, 3456, 0, 1, 8, 3, 1); rowAt(w, 3456, 1, 2, 6, 1); rowAt(w, 3456, 2, 3, 1, 0); rowAt(w, 3456, 7, 3, 6, 1); rowAt(w, 3456, 8, 4, 1); rowAt(w, 3456, 9, 5, 0, 0, 1, 1);
        rowAt(w, 3456, 10, 7, 3, 1); rowAt(w, 3456, 11, 9, 9, 1);
        for (int p : new int[]{1, 7, 8, 9}) { RationalMatrix s = get(DAOModuleFlow.structGate72(M, v(p, 0))); assertEquals(Rational.of(2), s.get(11, 1)); assertEquals(Rational.of(11), s.get(11, 2)); }
        RationalMatrix p7 = get(DAOModuleFlow.structGate72(M, v(7, 0)));
        for (int s : new int[]{0, 1, 2, 3, 4, 6, 8}) assertEquals(Rational.ONE, p7.get(s, 5));          // natively computed witnesses S1-S5, S7, S9 match the comparator
        assertEquals(Rational.of(7), p7.get(11, 8));
        RationalMatrix p7x = get(DAOModuleFlow.structGate72(M, v(7, 1)));
        for (int s = 0; s < 10; s++) assertEquals(Rational.of(2), p7x.get(s, 1));                     // all-extension counterfactual: S1-S10 CONDITIONAL_ON
        assertEquals(Rational.of(3), p7x.get(10, 1)); assertEquals(Rational.of(2), p7x.get(11, 1));   // S11 NO_GO -> BLOCKED
        RationalMatrix p1x = get(DAOModuleFlow.structGate72(M, v(1, 1))); assertEquals(Rational.of(4), p1x.get(8, 1)); assertEquals(Rational.of(4), p1x.get(10, 1));
        // semantic independence of the gate: a tampered witness mismatches, a missing comparator never counts as good
        Session71TypedGraph tg = Session72TypedGraph.spec(); Session71TypedGraph.Eval ev = tg.eval(tg.enabled(1));
        Map<String, String> wit = new TreeMap<>(Session72Witness.witnesses()); Map<String, String> cmp = new TreeMap<>(); cmp.put("S1", "su3:8,su2:3,u1:1"); cmp.put("S2", "Z6");
        Session71StructGate.Row ok = Session72StructGate.evaluate(tg, ev, "P7", wit, cmp); assertEquals(1, ok.comps[0].comparatorCode); assertEquals(3, ok.comps[2].comparatorCode);
        assertTrue(ok.blocking.contains("S3")); assertNotEquals(0, ok.outcome);
        wit.put("S1", "su3:8,su2:2,u1:1"); Session71StructGate.Row bad = Session72StructGate.evaluate(tg, ev, "P7", wit, cmp); assertEquals(2, bad.comps[0].comparatorCode); assertTrue(bad.blocking.contains("S1"));
        Session71StructGate.Row none = Session72StructGate.evaluate(tg, ev, "P7", Session72Witness.witnesses(), new TreeMap<>()); for (int s : new int[]{0, 1, 2, 3, 4, 6, 8}) assertEquals(3, none.comps[s].comparatorCode);
        assertEquals(2, none.outcome);
    }
}
