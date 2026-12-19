package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 91 (T6531-T6700) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-91"):
 * B (cascade state, barycentric update, countermodels, update class, selectors), C (tensor catalogue, star frame, matching), D (vertex transport, holonomy, Fock model, gauge residual),
 * E (orientation), F (family over the frame space), G (provenance, gate v26, diagram, export), plus negative (malformed input) and mutation tests.
 */
public class Session91CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final String Z = "takes []";

    @Test public void blockBStateUpdate() {                                                             // T6546-T6567
        RationalMatrix cs = get(DAOModuleFlow.cascadeState91(M, v())); row(cs, 6546, 4, 1, 1, 1); rowAt(cs, 6548, 2, 3, 3977, 3977, 3977); row(cs, 6549, 3977, 0); row(cs, 6550, 1, 1, 1, 1, 600, 600, 600, 600);
        row(get(DAOModuleFlow.barycentric91(M, v())), 6551, 500, 500, 1500, 1500, 1500);
        RationalMatrix cm = get(DAOModuleFlow.countermodels91(M, v())); row(cm, 6552, 1, 1, "3/8", "1/2", 1, 1, 1); row(cm, 16553, 0, "1/2", 1, 1, 1); row(cm, 6554, "1/10", "531355/191844", 1, 1, 1, 8, 3977);
        RationalMatrix uc = get(DAOModuleFlow.updateClass91(M, v())); row(uc, 6555, 0, 0, 2); rowAt(uc, 6556, 0, 0, 1, 1, 1, 1, 1, 1); rowAt(uc, 6556, 1, 1, 1, 1, 0, 0, 0, 0); rowAt(uc, 6556, 4, 4, -1, -1, -1, 0, 0, 0); row(uc, 6557, 1, 0, 0, 0, 1);
        RationalMatrix se = get(DAOModuleFlow.selector91(M, v())); rowAt(se, 6558, 2, 3, 3994, 3977, 3756, 3557, 191); rowAt(se, 6561, 0, 3, 1, 84, 35, 21, 28); rowAt(se, 6561, 2, 4, 1, 210, 70, 56, 84);
        row(se, 6562, 2, 3); row(se, 6565, 3977, 149, 139, 76, 2, 1);                                                                     // S90 139/3977 reproduced; (1,1,1,2) path-dependent
        rejects(Z, () -> get(DAOModuleFlow.updateClass91(M, v(1))));
    }

    @Test public void blockCSelection() {                                                               // T6571-T6599
        RationalMatrix tc = get(DAOModuleFlow.tensorCatalogue91(M, v())); row(tc, 6573, 81, 81, 81, 81, 258, 258, 2, 2, 4, 3, 1, 31, 0); row(tc, 6595, 0, 1);  // complex Q type, no vertex-native selector
        RationalMatrix sf = get(DAOModuleFlow.starFrame91(M, v())); row(sf, 16575, 81, 2, 0, 0); rowAt(sf, 6575, 0, 7, 0, 5, 6, 5, 5, 192, 1, 0); rowAt(sf, 6575, 1, 15, 0, 5, 24, 5, 5, 768, 1, 0);
        for (int k = 0; k < 5; k++) assertEquals(sf.get(rows(sf, 6576).get(k), 4), sf.get(rows(sf, 6576).get(k), 5));                    // realisation equivariance on every vertex
        RationalMatrix ma = get(DAOModuleFlow.matching91(M, v())); row(ma, 6579, 2, 0, 0, 3); row(ma, 6583, 81, 81, 81, 243, 243, 243, 1); row(ma, 6587, 129, 177, 129, 0); row(ma, 6588, 0, 2, 3); row(ma, 6592, 129, 2);
        rejects(Z, () -> get(DAOModuleFlow.starFrame91(M, v(3))));
    }

    @Test public void blockDTransport() {                                                               // T6601-T6619
        RationalMatrix vt = get(DAOModuleFlow.vertexTransport91(M, v())); row(vt, 6601, 129, 129, 129, 129, 129, 129, 129, 129, 119, 10); row(vt, 16601, 2, 2); row(vt, 6604, 94, 60, 34, 102, 79, 79, 99); row(vt, 6614, 4); row(vt, 6616, 10, 10, 10, 0);
        for (int r : rows(vt, 6603)) assertEquals(vt.get(r, 2), vt.get(r, 3));
        RationalMatrix ho = get(DAOModuleFlow.holonomy91(M, v())); row(ho, 16605, 94, 60, 0, 34, 94, 1); row(ho, 16606, 81, 129, 17, 65, 94, 58, 36); row(ho, 6609, 2, 2, 3, 1, 16, 0); row(ho, 16609, 15, 0);
        row(ho, 6613, 258, 4, 4, "2/5", "1/5", 0);
        RationalMatrix fh = get(DAOModuleFlow.fockHolonomy91(M, v())); row(fh, 6607, 16, 80, 160, 65, 80, 160); row(fh, 16607, 65, 1920, 1920, 120, 16, 16, 1, 960, 1920); row(fh, 6608, 160, 160, 1);
        rowAt(fh, 26607, 1, 1, 0, 0, -1, 0, 0, 1);                                                                                        // triangle (0,{0,1},{0,2}): 1 + [[0,-1],[1,0]] + 1 + 1
        RationalMatrix gr = get(DAOModuleFlow.gaugeResidual91(M, v())); row(gr, 6617, 129, 129, 119, 1, 1, 0, 0); row(gr, 6618, 258, 1, 1); row(gr, 6612, 0, 1, 94); row(gr, 6619, 4, 1);
        rejects(Z, () -> get(DAOModuleFlow.holonomy91(M, v(4))));
    }

    @Test public void blockEFOrientationFamily() {                                                      // T6621-T6664
        RationalMatrix or = get(DAOModuleFlow.orientation91(M, v())); row(or, 6621, 1400, 350, 177, 700, 258, 0); row(or, 16625, 14, 13, 14, 13, 1); row(or, 6623, 129, 26, 0); row(or, 6628, 10, 10, 0); row(or, 6639, 5, 1);
        RationalMatrix ff = get(DAOModuleFlow.familyFrame91(M, v())); int[] chi = {1, 10, 50, 175}; for (int k = 0; k < 4; k++) rowAt(ff, 6650, k, k, chi[k]); for (int k = 0; k < 4; k++) rowAt(ff, 16650, k, k + 1, 0);
        row(ff, 6653, 4, 4, 0); row(ff, 6654, 1, 1, 1, 0, 1); row(ff, 16646, 16, 1, 1); row(ff, 6664, 3);
        rejects(Z, () -> get(DAOModuleFlow.familyFrame91(M, v(5))));
    }

    @Test public void blockGTerminal() {                                                                // T6666-T6690
        RationalMatrix pr = get(DAOModuleFlow.provenance91(M, v())); int st = 0; for (int r : rows(pr, 6666)) if (pr.get(r, 2).equals(Rational.ONE)) st++; assertEquals(83, st);
        RationalMatrix g = get(DAOModuleFlow.gate91(M, v())); row(g, 16674, 2); row(g, 16675, 2, 1, 0); row(g, 16677, 6, 6, 3);
        RationalMatrix d = get(DAOModuleFlow.diagram91(M, v())); assertEquals(12, rows(d, 6681).size()); row(d, 6682, 83, 83, 0);
        row(get(DAOModuleFlow.exportSession91(M, v())), 16688, 6701);
        rejects(Z, () -> get(DAOModuleFlow.gate91(M, v(1))));
    }

    @Test public void mutations() {
        // M1 gate: one CONDITIONAL layer gives CONDITIONAL; any layer >= 2 gives NOT_ESTABLISHED
        assertEquals(1, Session91Terminal.gate(new int[]{0, 0, 1, 0, 0, 0})); assertEquals(2, Session91Terminal.gate(new int[]{0, 0, 0, 0, 0, 3})); assertEquals(0, Session91Terminal.gate(new int[6]));
        // M2 Rule 47: a PROVEN label resting only on DECLARED support is capped
        assertEquals(1, Session91Terminal.capped(new int[]{6632}));
        // M3 diagram: an arrow whose source has no Session 91 verdict counts as NOT_DERIVED
        assertEquals(4, Session91Terminal.worst(new int[]{6999}));
        // M4 Bott: O(-1) on Gr_C(2,5) has vanishing Euler characteristic; O(1) gives Lambda^2 C^5
        assertEquals(0, Session91Family.bott(new long[]{-1, -1, 0, 0, 0})[1]); assertEquals(10, Session91Family.bott(new long[]{1, 1, 0, 0, 0})[1]);
        // M5 norm test: 3 is not a norm from Q(i), 5 = 1 + 4 is
        assertFalse(Session91Transport.isNorm(Rational.of(3))); assertTrue(Session91Transport.isNorm(Rational.of(5)));
        // M6 isotropy: a non-isotropic span is detected
        List<RationalComplex[]> b = new ArrayList<>(); RationalComplex[] e = Qi.unit(10, 0); e[5] = Session91Base.ONE; b.add(e); assertFalse(Session91State.isotropic(Session86Base.span(10, b)));
    }
}
