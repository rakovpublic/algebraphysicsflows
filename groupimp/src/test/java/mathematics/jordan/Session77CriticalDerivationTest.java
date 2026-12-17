package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.topology.Session71StructGate;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session77StructGate;
import mathematics.topology.Session77TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 77 (T4151-T4320, structural mode AD-13) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer
 * (DAOModuleFlow, "CCDRFinitePath.*-77"). Block A (Whitney polarisation PR-AX-1, Jordan collinearity, stabiliser characterisations), Block B (native sources,
 * hard-core line census PR-LINE-1, isotropy strata / Michel, Neher grids), Block C (composite connection), Block D (composite carriers, S11-ALG separation),
 * Blocks E/F (family index PR-FAM-77, Peirce copies, one-family spine: primitive hypercharge lattice, anomalies, B-L), Block H (typed graph v12, STRUCT77 gate).
 */
public class Session77CriticalDerivationTest {
    static final ConcreteMathematics M = math();

    @Test public void blockAPolarisationTheorem() {                                              // T4166, T4178, T4184
        RationalMatrix p = get(DAOModuleFlow.polarisation77(M, v(0)));
        for (int k = 1; k <= 5; k++) rowAt(p, 4166, k - 1, k, 6, 12, 120, 0, (k + 1) * (k + 2) / 2, (k + 1) * (k + 2) / 2);
        row(p, 14166, 969, 228, 228, 1, 0, 588, 0); row(p, 24166, 1, 0, 1, 1, 1, 2, 1);
        RationalMatrix q = get(DAOModuleFlow.polarisation77(M, v(1)));
        row(q, 4178, 1, 1, 1, 3, 2, 3, 1, 1); row(q, 4184, 328, 1, 0);
        rejects("", () -> get(DAOModuleFlow.polarisation77(M, v(2))));
    }

    @Test public void blockAJordanCollinearityAndStabilisers() {                                 // T4167, T4176, T4182, T4168, T4177
        row(get(DAOModuleFlow.jordanCollinearity77(M, v(0))), 4167, 44, 39, 39, 44, 1, 10, 5, 1, 3);
        RationalMatrix j = get(DAOModuleFlow.jordanCollinearity77(M, v(1)));
        row(j, 14167, 276, 166, 166, 135, 135, 31, 166, 56, 56, 110, 54); row(j, 24167, 1, 1, 1, 1, 1);
        RationalMatrix j2 = get(DAOModuleFlow.jordanCollinearity77(M, v(2)));
        row(j2, 4182, 2, 1, 2, 1, 3, 2, 1, 1); row(j2, 4176, 276, 166, 166, 56, 0, 0, 1, 150);
        RationalMatrix s = get(DAOModuleFlow.stabiliserCharacterisations77(M, v(0)));
        row(s, 4168, 24, 25, 25, 1, 1, 3, 6, 3, 3, 21); row(s, 14168, 12, 12, 1, 13, 1, 12, 1, 11, 1); row(s, 24168, 25, 26, 22, 13, 1, 14); row(s, 34168, 52, 36, 0);
        row(get(DAOModuleFlow.stabiliserCharacterisations77(M, v(1))), 4177, 0, 12, 1, 10, 6, 1, 1, 1, 2, 2, 2, 1, 1, 10);
    }

    @Test public void blockBNativeSourcesAndHardCore() {                                        // T4169, T4170, T4174, T4171, T4184
        RationalMatrix n = get(DAOModuleFlow.nativeSources77(M, v(0)));
        long[] stab = {46, 28, 29, 46, 46, 45};
        for (int i = 0; i < 6; i++) row(n, 4169 + 10000 * i, i + 1, stab[i], 0, 0, 0, 0, 0, 0);        // no native object supplies e1, J, sigma, l, p
        row(n, 94169, 1, 1, 1, 0, 0, 1);
        RationalMatrix n1 = get(DAOModuleFlow.nativeSources77(M, v(1)));
        row(n1, 4170, 0, 0, 0, 1); row(n1, 4174, 52, 79, 36, 36, 36, 16, 62, 0, 1);
        RationalMatrix h = get(DAOModuleFlow.hardCoreLine77(M, v(0)));
        long[][] strips = {{3, 3, 9}, {4, 3, 12}, {4, 4, 16}, {5, 4, 20}};
        for (int i = 0; i < 4; i++) rowAt(h, 4171, i, strips[i][0], strips[i][1], strips[i][2], 2, 6, 13303161, 1, 7280, 434760, 12861120, 4, 76041, 75240);
        row(h, 14171, 1, 6, 1, 321, 1); row(h, 24184, 171, 171, 1, 0);
    }

    @Test public void blockBIsotropyMichelGrids() {                                             // T4172, T4180, T4181, T4183, T4173, T4247
        RationalMatrix s = get(DAOModuleFlow.isotropyStrata77(M, v(0)));
        assertEquals(34, rows(s, 4172).size());
        rowAt(s, 4172, 0, 0, 0, 0, 5, 24, 25, 21, 1); rowAt(s, 4172, 1, 1, 1, 0, 3, 12, 13, 33, 1); rowAt(s, 4172, 33, 33, 10, 15, 0, 4, 5, 41, 1);
        row(s, 4183, 34, 13, 13, 1, 5, 3, 1, 1);
        RationalMatrix m = get(DAOModuleFlow.isotropyStrata77(M, v(1)));
        row(m, 14181, 26, 66, 0, 21, 1); row(m, 24181, 14, 54, 0, 34, 1); row(m, 34181, 13, 54, 0, 34, 1); row(m, 44181, 8, 54, 0, 41, 1); row(m, 54181, 10, 54, 0, 39, 1); row(m, 94181, 5, 1, 1, 0);
        row(get(DAOModuleFlow.isotropyStrata77(M, v(2))), 4180, 1, 1, 1, 1, 1);
        RationalMatrix g = get(DAOModuleFlow.neherGrids77(M, v(0)));
        row(g, 4173, 16, 1, 10, 5, 1, 16, 40, 2, 80, 40, 3); row(g, 14173, 14, 18, 26, 20, 1, 0, 2, 3, 1, 1, 0);
        row(get(DAOModuleFlow.neherGrids77(M, v(1))), 4247, 5, 4, 5, 13, 1, 5, 1);
    }

    @Test public void blocksCDCompositeConnectionCarriers() {                                   // T4196-T4206, T4221-T4229
        row(get(DAOModuleFlow.compositeConnection77(M, v(0))), 4196, 46, 13, 33, 1, 0, 2, 0, 26, 1, 1, 13, 0);
        RationalMatrix c1 = get(DAOModuleFlow.compositeConnection77(M, v(1)));
        row(c1, 4197, 1, 0, 1, 2, 0, 0, 0, 0); row(c1, 4199, 13, 1, 0, 1);
        RationalMatrix c2 = get(DAOModuleFlow.compositeConnection77(M, v(2)));
        row(c2, 4201, 11, 2, 6, 6, 6, 6, 3, 3, 1, 1, 9); row(c2, 4206, 5, 3, 5);
        RationalMatrix k = get(DAOModuleFlow.compositeCarriers77(M, v(0)));
        row(k, 4221, 1, 5, 1, 2, 0, 3, 0, 2); row(k, 14221, 2, 7, 1, 2, 0, 3, 2, 4); row(k, 24221, 3, 3, 1, 0, 0, 3, 0, 0); row(k, 34221, 4, 0);
        row(k, 44221, 5, 3, 1, 0, 0, 3, 0, 0); row(k, 54221, 6, 3, 1, 0, 0, 3, 0, 0); row(k, 64221, 7, 5, 1, 2, 0, 3, 0, 2); row(k, 94221, 2, 3, 3, 2, 1, 0, 0);
        RationalMatrix k1 = get(DAOModuleFlow.compositeCarriers77(M, v(1)));
        row(k1, 4225, 4, 1, 1, 1, 0); row(k1, 4226, 4, 1, 0); row(k1, 4229, 8, 9, 1);
    }

    @Test public void blocksEFFamiliesAndOneFamilySpine() {                                     // T4246-T4273
        RationalMatrix f = get(DAOModuleFlow.familyIndex77(M, v(0)));
        row(f, 4246, 1, 10, 20, 16, 16, 1, 16, 1); row(f, 14246, 2, 6, 12, 10, 10, 1, 10, 1); row(f, 24246, 3, 15, 30, 80, 80, 1); row(f, 34246, 4, 16, 32, 160, 160, 1);
        row(f, 44246, 5, -1, 33, -1, 0, 0); row(f, 94246, 6, 5, 1, 0, 1);
        row(get(DAOModuleFlow.familyIndex77(M, v(1))), 4255, 5, 1, 4, 1, 2, 2, 0, 1);
        row(get(DAOModuleFlow.peirceCopies77(M, v(0))), 4248, 1, 1, 8, 8, 8, 0, 24, 0, 8, 8, 0, 0);
        RationalMatrix s = get(DAOModuleFlow.oneFamilySpine77(M, v(0)));
        long[][] sec = {{0, 0, 2, 0, 1, -3}, {0, 1, 3, 2, 0, 2}, {1, 0, 3, 2, 0, -4}, {1, 1, 6, 1, 1, 1}, {1, 2, 1, 0, 0, 6}, {2, 1, 1, 0, 0, 0}};
        for (int i = 0; i < 6; i++) { Object[] r = new Object[6]; for (int j = 0; j < 6; j++) r[j] = sec[i][j]; row(s, 4266 + 10000 * i, r); }
        row(s, 94267, 6, 1, 1, -3, -2, 2, 3, 6, 1, 6);
        RationalMatrix a = get(DAOModuleFlow.oneFamilySpine77(M, v(1)));
        row(a, 4268, 0, 0, 0, 0, 0, 0); row(a, 4269, 1, 1, 0, 1);
        RationalMatrix b = get(DAOModuleFlow.oneFamilySpine77(M, v(2)));
        row(b, 4251, 1, 0, 1); row(b, 4250, 6, 1, 0); row(b, 4270, 1, 3, 3, 2, 3, 3, 1); row(b, 4272, 0, 1); row(b, 4273, 2, 3, 1, -3, -1, -1, 1, 3, 3);
    }

    @Test public void blockHTypedGraphV12AndStruct77() {                                        // T4185, T4206, T4226, T4249, T4286
        RationalMatrix g = get(DAOModuleFlow.typedGraph77(M, v(0, 0)));
        for (int j = 0; j < 8; j++) assertEquals(Rational.of(new long[]{1012, 2080, 57, 0, 44, 4, 72, 0}[j]), g.get(0, j));   // 0 violations, no Session 76 status change
        assertTrue(Session77TypedGraph.changed(0).isEmpty());
        row(get(DAOModuleFlow.typedGraph77(M, v(2, 0))), 4, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1);
        for (int p : new int[]{1, 7, 8, 9}) { RationalMatrix s = get(DAOModuleFlow.structGate77(M, v(p, 0))); assertEquals(Rational.of(2), s.get(11, 1)); assertEquals(Rational.of(11), s.get(11, 2)); }
        Session71TypedGraph tg = Session77TypedGraph.spec(); Session71TypedGraph.Eval a = tg.eval(tg.enabled(0));
        assertTrue(a.blockers("P7.STRUCT77.S11").contains("X.X25"));                                // AD-11: S11-ALG blocked by the missing bosonic carrier only among the new nodes
        assertFalse(a.blockers("P7.STRUCT77.S11").contains("P7.L4.portal_nolink76"));              // dynamical (AD-3) blockers no longer in the operative S11
        assertTrue(a.status("P7.L4.triplet_fate76") >= 0);                                         // historical AD-3 row preserved (lookup throws if absent)
        Session71TypedGraph.Eval ev = tg.eval(tg.enabled(1));
        Map<String, String> wit = new TreeMap<>(Session72Witness.witnesses()), cmp = new TreeMap<>(); cmp.put("S1", wit.get("S1")); wit.put("S1", "tampered");
        Session71StructGate.Row bad = Session77StructGate.evaluate(tg, ev, "P7", wit, cmp); assertEquals(2, bad.comps[0].comparatorCode); assertTrue(bad.blocking.contains("S1"));
    }
}
