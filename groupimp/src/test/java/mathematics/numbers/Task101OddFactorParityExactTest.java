package mathematics.numbers;

import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Task101 scoped obstruction: odd-factor parity of the chiral intersection form.
 *
 * The rank-one-minimal-projection intersection is antisymmetric by construction.
 * For an odd number n of active simple factors, det Q = det Q^T = det(-Q) =
 * (-1)^n det Q = -det Q, so det Q = 0.  The form is necessarily singular.  This
 * is a parity obstruction, not a derivation of the Standard Model; the even
 * six-factor form can be (and in the actual Task091 descriptor is) nondegenerate.
 */
public class Task101OddFactorParityExactTest {
    static RationalMatrix genericOddForm(int n) {
        Rational[][] a=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=Rational.of(i-j);
        return new RationalMatrix(a);
    }

    @Test public void everyOddDimensionalAntisymmetricFormIsSingular() {
        for(int n=1;n<=9;n+=2) {
            RationalMatrix q=genericOddForm(n);
            assertEquals(q.scale(Rational.of(-1)),q.transpose());
            assertEquals(Rational.ZERO,q.determinant());
            assertTrue(q.rank()<n);
        }
    }

    @Test public void actualFiveFactorLockedIntersectionHasRankFourAndOneDimensionalKernel() {
        int[][] edges={{0,1,1,1},{2,0,1,1},{3,0,1,1},{1,2,1,1},{2,4,1,1},
                {1,0,1,-1},{0,2,1,-1},{0,3,1,-1},{2,1,1,-1},{4,2,1,-1}};
        RationalMatrix d=SemisimpleChiralAnomalyExactTest.descriptor(new int[]{3,2,1,1,1},edges);
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(d);
        assertEquals(5,q.rows());
        assertEquals(q.scale(Rational.of(-1)),q.transpose());
        assertEquals(4,q.rank());
        assertEquals(Rational.ZERO,q.determinant());
        assertEquals(1,q.nullspace().size());
    }

    @Test public void actualSixFactorFormIsNondegenerateWithDeterminantOne() {
        RationalMatrix d=Task091SixFactorExactTest.descriptor(true);
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(d);
        assertEquals(6,q.rows());
        assertEquals(Rational.ONE,q.determinant());
        assertEquals(6,q.rank());
    }
}
