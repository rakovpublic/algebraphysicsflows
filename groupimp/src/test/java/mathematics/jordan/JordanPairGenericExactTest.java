package mathematics.jordan;

import mathematics.numbers.Bioctonion;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import org.junit.Test;

import java.util.Arrays;

import static mathematics.jordan.Session69Rows.rejects;
import static org.junit.Assert.*;

/** Session 69 Block B (T2801-T2835) and the bioctonion carrier (T2840-T2842): the generic exact Jordan-pair engine on the matrix control pair. */
public class JordanPairGenericExactTest {
    static RationalComplex c(long a, long b) { return Qi.of(a, b); }
    static RationalComplex[] vec(int n, long seed) { RationalComplex[] x = new RationalComplex[n]; for (int i = 0; i < n; i++) x[i] = c((seed * (i + 3)) % 5 - 2, (seed * (2 * i + 1)) % 3 - 1); return x; }

    @Test public void matrixControlPairSatisfiesEveryExactAxiom() {                 // T2801-T2815, T2818-T2825, T2834
        JordanPairStructure p = ExceptionalJordanPairs.matrixPair(2, 3);
        assertEquals(6, p.dimension(1)); assertEquals(6, p.dimension(-1));
        assertEquals(432, p.outerSymmetry());
        for (int s : new int[]{1, -1}) { JordanPairStructure.IdentityReport r = p.pairIdentity(s); assertEquals(7776, r.checked); assertEquals(0, r.failures); }
        p.validate();
        assertEquals(12, p.innerDerivations().rank());                              // gl2 + gl3 modulo the kernel (scalars act trivially)
        assertTrue(p.kappaInvolutive()); assertEquals(0, p.kappaCompatibilityDefects()); p.requireHermitianInvolution();
        assertTrue(JordanPairStructure.hermitian(p.traceGram())); assertTrue(p.tracePositive());
        long[] h = p.hermitianIdentity(10000); assertEquals(7776, h[0]); assertEquals(0, h[1]);   // T2820, exhaustive
    }

    @Test public void quadraticIdentitiesHoldOnMixedGaussianElements() {            // T2810, T2822
        JordanPairStructure p = ExceptionalJordanPairs.matrixPair(2, 3);
        for (long s = 1; s <= 4; s++) {
            RationalComplex[] x = vec(6, s), y = vec(6, s + 7), z = vec(6, 3 * s + 1);
            for (int sign : new int[]{1, -1}) { assertTrue(Qi.isZero(p.jp3Residual(sign, x, y, z))); assertTrue(Qi.isZero(p.jp2Residual(sign, x, y))); }
        }
        // Q_x is antilinear on the hermitian triple: Q_x(i y) = -i Q_x(y)
        RationalComplex[] x = vec(6, 2), y = vec(6, 5);
        RationalComplex[][] m = p.quadraticAntilinearMatrix(x);
        assertArrayEquals(p.herm(x, y, x), Qi.apply(m, Qi.conj(y)));
        assertArrayEquals(Qi.scale(p.herm(x, y, x), c(0, -1)), p.herm(x, Qi.scale(y, Qi.I), x));
    }

    @Test public void morphismsAndTheOppositePair() {                               // T2816, T2817
        JordanPairStructure p = ExceptionalJordanPairs.matrixPair(2, 3);
        assertEquals(0, p.morphismDefects(JordanPairStructure.id(6), JordanPairStructure.id(6), p));
        Rational[][] two = scaled(6, Rational.of(2)), half = scaled(6, Rational.of(1, 2));
        assertEquals(0, p.morphismDefects(two, half, p));                          // (2, 1/2) is an automorphism
        assertTrue(p.morphismDefects(two, JordanPairStructure.id(6), p) > 0);      // (2, 1) is not
        JordanPairStructure op = p.opposite(); op.validate();
        assertEquals(0, p.opposite().opposite().morphismDefects(JordanPairStructure.id(6), JordanPairStructure.id(6), p));
        // the sign swap V -> V^op is an isomorphism for the matrix pair: transposition (the real part of kappa)
        assertEquals(0, p.morphismDefects(p.kappaMatrix(1), p.kappaMatrix(-1), op));
        assertEquals(0, op.morphismDefects(JordanPairStructure.id(6), JordanPairStructure.id(6), ExceptionalJordanPairs.matrixPair(3, 2)));
    }
    static Rational[][] scaled(int n, Rational s) { Rational[][] a = JordanPairStructure.id(n); for (int i = 0; i < n; i++) a[i][i] = s; return a; }

    @Test public void tripotentsAndIdempotentsAreDistinctNotions() {                // T2827
        JordanPairStructure a = ExceptionalJordanPairs.albertPair();
        RationalComplex[] e = ExceptionalJordanPairs.albertDiagonal(0), minus = Qi.scale(e, c(-1, 0)), ie = Qi.scale(e, Qi.I), two = Qi.scale(e, c(2, 0));
        assertTrue(JordanTripleAnalysis.isTripotent(a, e)); assertTrue(JordanTripleAnalysis.isRealAlbertIdempotent(e));
        assertTrue(JordanTripleAnalysis.isTripotent(a, minus)); assertFalse(JordanTripleAnalysis.isRealAlbertIdempotent(minus));
        assertTrue(JordanTripleAnalysis.isTripotent(a, ie));
        rejects("[SCALAR_FIELD]", () -> JordanTripleAnalysis.isRealAlbertIdempotent(ie));
        assertFalse(JordanTripleAnalysis.isTripotent(a, two)); assertFalse(JordanTripleAnalysis.isRealAlbertIdempotent(two));
        RationalComplex[] e01 = Qi.add(e, ExceptionalJordanPairs.albertDiagonal(1));
        assertTrue(JordanTripleAnalysis.isTripotent(a, e01)); assertTrue(JordanTripleAnalysis.isRealAlbertIdempotent(e01));
    }

    @Test public void invalidStructuresFailWithTypedErrors() {                      // T2802, T2835
        rejects("[DIMENSION]", () -> new JordanPairElement(new int[]{3}, 1, Qi.zeros(5)));
        rejects("[SIGN]", () -> new JordanPairElement(new int[]{3}, 2, Qi.zeros(16)));
        rejects("[SIGN]", () -> new JordanPairElement(new int[]{3}, 1, Qi.zeros(16)).add(new JordanPairElement(new int[]{3}, -1, Qi.zeros(16))));
        rejects("[SIGN]", () -> new JordanPairElement(new int[]{3}, 1, Qi.zeros(16)).quadratic(new JordanPairElement(new int[]{3}, 1, Qi.zeros(16))));
        JordanPairStructure.BasisProduct skew = (i, j, l) -> { Rational[] o = {Rational.ZERO, Rational.ZERO}; if (i == 0 && j == 0 && l == 1) o[0] = Rational.ONE; return o; };
        rejects("[OUTER_SYMMETRY]", () -> new JordanPairStructure("skew", 2, 2, skew, skew, null, null).outerSymmetry());
        JordanPairStructure.BasisProduct cube = (i, j, l) -> new Rational[]{Rational.ONE};
        rejects("[PAIR_IDENTITY]", () -> new JordanPairStructure("cube", 1, 1, cube, (i, j, l) -> new Rational[]{Rational.of(2)}, null, null).validate());
        rejects("[PAIR_IDENTITY]", () -> ExceptionalJordanPairs.biCayleyLiteralColumnPair().validate());
        JordanPairStructure p = ExceptionalJordanPairs.matrixPair(2, 3);
        Rational[][] k2 = p.kappaMatrix(1); for (Rational[] r : k2) for (int j = 0; j < r.length; j++) r[j] = r[j].multiply(Rational.of(2));
        JordanPairStructure bad = new JordanPairStructure("badKappa", 6, 6, (i, j, l) -> p.basisTriple(1, i, j, l), (i, j, l) -> p.basisTriple(-1, i, j, l), k2, p.kappaMatrix(-1));
        rejects("[KAPPA_INVOLUTION]", bad::requireHermitianInvolution);
        Rational[][] kp = neg(p.kappaMatrix(1)), km = neg(p.kappaMatrix(-1));
        JordanPairStructure negative = new JordanPairStructure("negKappa", 6, 6, (i, j, l) -> p.basisTriple(1, i, j, l), (i, j, l) -> p.basisTriple(-1, i, j, l), kp, km);
        negative.requireHermitianInvolution();                                      // x -> -x^dagger is still a hermitian involution ...
        rejects("[NOT_POSITIVE]", negative::requirePositive);                       // ... but its trace form is negative definite
        JordanPairStructure bc = ExceptionalJordanPairs.biCayleyPair();
        RationalComplex[] notTripotent = Qi.scale(Session69Certificates.tripotent(3, 1), c(2, 0));
        rejects("[NOT_TRIPOTENT]", () -> JordanTripleAnalysis.peirce(bc, notTripotent));
        rejects("[SCALAR_FIELD]", () -> JordanTripleAnalysis.isRealAlbertIdempotent(Qi.scale(ExceptionalJordanPairs.albertDiagonal(2), Qi.I)));
    }
    static Rational[][] neg(Rational[][] a) { Rational[][] o = new Rational[a.length][]; for (int i = 0; i < a.length; i++) { o[i] = new Rational[a[i].length]; for (int j = 0; j < a[i].length; j++) o[i][j] = a[i][j].negate(); } return o; }

    @Test public void bioctonionsKeepThreeConjugationsAndAnIsotropicBilinearNorm() { // T2840-T2842
        int nonzero = 0;
        for (int a = 0; a < 8; a++) for (int b = 0; b < 8; b++) for (int d = 0; d < 8; d++) {
            Bioctonion x = Bioctonion.unit(a), y = Bioctonion.unit(b), z = Bioctonion.unit(d), as = Bioctonion.associator(x, y, z);
            assertTrue(as.add(Bioctonion.associator(y, x, z)).isZero()); assertTrue(as.add(Bioctonion.associator(x, z, y)).isZero());
            if (!as.isZero()) nonzero++;
        }
        assertEquals(168, nonzero);                                                 // 42 ordered imaginary pairs x 4 units outside their quaternion subalgebra
        Bioctonion x = Bioctonion.unit(1).scale(c(2, 3)).add(Bioctonion.unit(0).scale(c(1, -1))), y = Bioctonion.unit(2).add(Bioctonion.unit(5).scale(c(0, 3)));
        assertNotEquals(x.complexConjugate(), x.octonionConjugate()); assertNotEquals(x.dagger(), x.complexConjugate()); assertNotEquals(x.dagger(), x.octonionConjugate());
        assertEquals(x, x.complexConjugate().complexConjugate()); assertEquals(x, x.octonionConjugate().octonionConjugate()); assertEquals(x, x.dagger().dagger());
        assertEquals(x.multiply(y).octonionConjugate(), y.octonionConjugate().multiply(x.octonionConjugate()));
        assertEquals(x.multiply(y).bilinearNorm(), x.bilinearNorm().multiply(y.bilinearNorm()));
        Bioctonion u = ExceptionalJordanPairs.halfIdempotent(1, 1), ubar = ExceptionalJordanPairs.halfIdempotent(1, -1);
        assertEquals(u, u.multiply(u)); assertTrue(u.multiply(ubar).isZero());      // zero divisors: no inverses in O_C
        assertTrue(Qi.isZero(u.bilinearNorm()));                                    // isotropic: the bilinear norm is not a positive Hermitian norm
        assertEquals(c(1, 0), u.trace());
    }
}
