package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 90 (T6361-T6530) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-90"):
 * B (cascade state, update candidates, axioms, update theorem), C (spectral flag, A1 bridge), D (orientation), E (polar transport, edge intertwiner), F (family carrier),
 * G/H (ablation recount, topology, selection, typed outputs, diagram, SST-90, export), plus negative (malformed input) and mutation tests.
 */
public class Session90CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final String Z = "takes []";

    @Test public void blockAIntegration() {                                                             // T6367-T6373: S89 registrations still reachable after the S90 merge
        row(get(DAOModuleFlow.t2Update89(M, v())), 6235, 1605, 1605, 1605, 450, 1044);
        row(get(DAOModuleFlow.famHistory89(M, v())), 6315, 20, 10, 2, 1);
        row(get(DAOModuleFlow.orientationCover89(M, v())), 6281, 129, 258, 2, 0, 350, 238, 17);
    }

    @Test public void blockBUpdateLaw() {                                                               // T6376-T6405
        RationalMatrix cs = get(DAOModuleFlow.cascadeState90(M, v())); row(cs, 6380, 2132, 88, 1605); assertEquals(5, rows(cs, 6377).size());
        RationalMatrix uc = get(DAOModuleFlow.updateCandidates90(M, v()));
        row(uc, 6383, 1605, 1605, 1605, 1605, 1575); row(uc, 6384, 450, 666, 726, 120, 330); row(uc, 16384, 507, 717, 357); row(uc, 6386, 1605, 1605, 1605, 1605, 1575);
        row(uc, 6391, 1753, 373, 90, 176, 556, 0); row(uc, 6393, 84, 84); row(uc, 16393, "1/4", "1/12");                    // COV fails for U1; boxes lie on the coincidence locus
        RationalMatrix ax = get(DAOModuleFlow.updateAxioms90(M, v()));
        rowAt(ax, 6385, 0, 0, 6396, 0); rowAt(ax, 6385, 1, 1, 6396, 0); rowAt(ax, 6385, 2, 2, 6396, 4164); rowAt(ax, 6385, 3, 3, 6396, 3480);
        rowAt(ax, 6394, 0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 1); rowAt(ax, 6394, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 0); row(ax, 6395, 1, 1, 1, 1, 0);
        RationalMatrix ut = get(DAOModuleFlow.updateTheorem90(M, v()));
        rowAt(ut, 6398, 1, 1, 3, 2, 1); rowAt(ut, 6398, 2, 2, 1, 1, 0); rowAt(ut, 6398, 3, 3, 2, 1, 0); rowAt(ut, 6398, 4, 4, 0, 0, 0);
        row(ut, 6402, 450, 0, 3977, 149, 139, 76); row(ut, 16402, 0, 2, 1, "51/5", "173/20"); row(ut, 6404, 3, 2, 1, 1, 1);         // UNDERDETERMINED: U0, U1 both admissible, strict generic witness
        rejects(Z, () -> get(DAOModuleFlow.updateTheorem90(M, v(1))));
    }

    @Test public void blockCSpectral() {                                                                // T6406-T6430
        RationalMatrix sf = get(DAOModuleFlow.spectralFlag90(M, v()));
        row(sf, 6408, 45, 45, 45); row(sf, 6410, 90, 90, 90); row(sf, 6413, 45, 45); row(sf, 6411, 10, 10, 10, 10); row(sf, 6414, 15, 0, 0); row(sf, 16414, 2132, 42, 2122, 8, 2); row(sf, 6415, 1, 0, 1, 0);
        RationalMatrix ab = get(DAOModuleFlow.a1Bridge90(M, v()));
        row(ab, 6418, 25, 25, 25, 25, 25, 1, 0);                                                                 // u(5) stabiliser: complex-type irreducible on L_x, no invariant real structure
        row(ab, 6427, 0, 0, 0, 3, 3, 3); row(ab, 6425, 10, 10, 10); row(ab, 6423, 10, 10, 10, "1/2", 0); row(ab, 6429, 2, 0, 0);
        rejects(Z, () -> get(DAOModuleFlow.a1Bridge90(M, v(0, 1))));
    }

    @Test public void blockDEOrientationTransport() {                                                   // T6431-T6475
        RationalMatrix or = get(DAOModuleFlow.orientation90(M, v()));
        row(or, 6431, 129, 258, 258); row(or, 6433, 258, 258); row(or, 6432, 258, 258); row(or, 6437, 129, 0, 129, 0); row(or, 16442, 81, 129, 17, 65);
        row(or, 26442, 350, 17, 238, 14, 13, 81, 73); row(or, 6444, 129, 129, 129, 129); row(or, 6449, 3, 0, 1); assertEquals(129, rows(or, 6442).size());
        RationalMatrix pt = get(DAOModuleFlow.polarTransport90(M, v()));
        row(pt, 6451, 258, 258, 258, 258); for (int i = 0; i < 3; i++) assertEquals(Rational.of(2), pt.get(rows(pt, 6452).get(i), 3)); row(pt, 16452, 0); row(pt, 6463, 94, 94, 60); row(pt, 6464, 0, 1, 0);
        RationalMatrix ei = get(DAOModuleFlow.edgeIntertwiner90(M, v()));
        row(ei, 6466, 258, 258); row(ei, 6470, 258, 258, 258, 258); row(ei, 6468, 258); row(ei, 6461, 258); row(ei, 6469, 258, 258, 258); row(ei, 6473, 3, 0, 1);
        rejects(Z, () -> get(DAOModuleFlow.orientation90(M, v(2))));
    }

    @Test public void blockFFamily() {                                                                  // T6476-T6495
        RationalMatrix fc = get(DAOModuleFlow.familyCarrier90(M, v()));
        boolean seen = false; for (int r : rows(fc, 6480)) if (fc.get(r, 1).equals(Rational.of(5)) && fc.get(r, 2).equals(Rational.of(2)) && fc.get(r, 3).equals(Rational.ONE)) { seen = true;
            assertEquals(Rational.of(20), fc.get(r, 4)); assertEquals(Rational.ONE, fc.get(r, 5)); assertEquals(Rational.of(6), fc.get(r, 6)); assertEquals(Rational.of(1, 6), fc.get(r, 7)); }
        assertTrue(seen); row(fc, 6479, 1, 0, 1); row(fc, 6476, 20, 10, 2, 10, 4); row(fc, 6484, 3, 2, 1, 0, 0, 1); row(fc, 6489, 0, 1); row(fc, 6491, 1, 6, 0, 0, 1); row(fc, 6494, 2, 1);
    }

    @Test public void blockGHTerminal() {                                                               // T6496-T6530
        RationalMatrix ar = get(DAOModuleFlow.ablationRecount90(M, v())); row(ar, 6499, 960, 522, 18, 396, 24, 1, 1); row(ar, 16499, 80, 80, 80, 80);  // the S89 writer's 80/80/80/80 is the output-index count
        RationalMatrix tp = get(DAOModuleFlow.topology90(M, v())); int[] b = {1, 1, 1, 2, 2, 2, 2, 2, 1, 1, 1}; for (int i = 0; i < b.length; i++) rowAt(tp, 6504, i, i, b[i]); row(tp, 16504, 16, 1, 0);
        RationalMatrix se = get(DAOModuleFlow.selection90(M, v())); rowAt(se, 6506, 0, 0, 2, 0, 1, 2, 1, 1); rowAt(se, 6506, 1, 1, 1, 0, 1, 1, 1, 1); row(se, 6509, 1, 0); row(se, 6512, 1, 0, 0);
        RationalMatrix to = get(DAOModuleFlow.typedOutput90(M, v())); row(to, 16515, 15, 0, 2, 4, 2, 2, 1);
        RationalMatrix cd = get(DAOModuleFlow.cascadeDiagram90(M, v())); int[] s = {3, 8, 3, 7, 3, 0, 7, 0, 3, 9, 10, 8}; for (int i = 0; i < s.length; i++) rowAt(cd, 6522, i, i, s[i]);
        row(get(DAOModuleFlow.sst90Certificate(M, v())), 6528, 8, 0, 3, 7, 9, 8, 2, 1); row(get(DAOModuleFlow.exportSession90(M, v())), 16530, 6531);
        rejects(Z, () -> get(DAOModuleFlow.sst90Certificate(M, v(1))));
    }

    @Test public void mutations() {
        // M1 typed-output audit: a finite computation labelled PROVEN_AND_IMPLEMENTED is inconsistent; a numerical observation above NUMERICAL is inconsistent
        assertFalse(Session90Terminal.consistent(new Session90Terminal.Res("x", 2, 2, 0, "-"))); assertFalse(Session90Terminal.consistent(new Session90Terminal.Res("x", 3, 3, 1, "-")));
        assertTrue(Session90Terminal.consistent(new Session90Terminal.Res("x", 0, 1, 0, "-")));
        // M2 update law: the pushforward and the shadow-uniform law commute with fold order; the section law does not (witness simplex 2, axes 0, 2)
        long[][] S = Session89Cascade.simp3().get(2); assertFalse(Arrays.equals(Session90Update.finalLaw(S, 0, 2, 2), Session90Update.finalLaw(S, 2, 0, 2)));
        assertArrayEquals(Session90Update.finalLaw(S, 0, 2, 0), Session90Update.finalLaw(S, 2, 0, 0));
        // M3 frozen witness: perturbing W90 by one lattice unit keeps the strict U0 / U1 disagreement (open condition)
        long[][] W = new long[4][]; for (int i = 0; i < 4; i++) W[i] = Session90Update.W90[i].clone(); W[0][0] += 1; Session90Update.Step st = Session90Update.step(W, -1);
        assertNotNull(st); assertNotEquals(Session90Update.fold2(st.C0), Session90Update.fold2(st.C1)); assertNotEquals(3, Session90Update.fold2(st.C0)); assertNotEquals(3, Session90Update.fold2(st.C1));
        // M4 groupoid: discarding stabilisers (orbit set) loses the cardinality 1/6 of ordered 2-histories in 5 axes
        long[] g = Session90Family.groupoid(5, 2, true); assertEquals(1, g[1]); assertEquals(6, g[2]);
    }
}
