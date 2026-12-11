package mathematics.numbers;

import mathematics.linear.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Task102: exact parity and rank classification of every induced factor
 * sub-intersection form of the supplied six-factor A6 comparison.
 *
 * Q is the rank-one-minimal-projection chiral intersection.  For every subset
 * S of the six active factor labels, Q[S] is the principal submatrix on S.
 * The theorem used here is elementary: an antisymmetric matrix has even rank,
 * so for odd |S| the rank is at most |S|-1 and the nullity is odd, hence at
 * least one.  The exact rank table below is a finite computation on the actual
 * Task091 descriptor, not a physical Standard-Model theorem.
 */
public class Task102FactorSubsetParityExactTest {
    static final int FACTORS=6;

    static int[] labels(int mask) {
        int[] out=new int[Integer.bitCount(mask)];int k=0;
        for(int i=0;i<FACTORS;i++) if((mask&(1<<i))!=0) out[k++]=i;
        return out;
    }

    static RationalMatrix principal(RationalMatrix q,int mask) {
        int[] ids=labels(mask);Rational[][] out=new Rational[ids.length][ids.length];
        for(int i=0;i<ids.length;i++) for(int j=0;j<ids.length;j++) out[i][j]=q.get(ids[i],ids[j]);
        return new RationalMatrix(out);
    }

    static Rational pfaffian(RationalMatrix q) {
        int n=q.rows();
        if(n==0) return Rational.ONE;
        if(n==2) return q.get(0,1);
        Rational sum=Rational.ZERO;
        for(int j=1;j<n;j++) {
            int[] keep=new int[n-2];int k=0;
            for(int i=1;i<n;i++) if(i!=j) keep[k++]=i;
            Rational[][] minor=new Rational[n-2][n-2];
            for(int a=0;a<n-2;a++) for(int b=0;b<n-2;b++) minor[a][b]=q.get(keep[a],keep[b]);
            Rational term=q.get(0,j).multiply(pfaffian(new RationalMatrix(minor)));
            if(j%2==0) term=term.negate();
            sum=sum.add(term);
        }
        return sum;
    }

    static Map<Integer,Integer> rankCounts(RationalMatrix q,int size) {
        Map<Integer,Integer> counts=new TreeMap<>();
        for(int mask=1;mask<(1<<FACTORS);mask++) if(Integer.bitCount(mask)==size) {
            int rank=principal(q,mask).rank();counts.put(rank,counts.getOrDefault(rank,0)+1);
        }
        return counts;
    }

    static void assertCounts(String expected,Map<Integer,Integer> actual) {
        Map<Integer,Integer> want=new TreeMap<>();
        if(!expected.isEmpty()) for(String part:expected.split(",")) {
            String[] pair=part.split(":");want.put(Integer.parseInt(pair[0]),Integer.parseInt(pair[1]));
        }
        assertEquals(want,actual);
    }

    @Test public void actualSixFactorIntersectionIsAntisymmetricWithDeterminantOne() {
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(Task091SixFactorExactTest.descriptor(true));
        assertEquals(6,q.rows());
        assertTrue(q.add(q.transpose()).isZero());
        assertEquals(Rational.ONE,q.determinant());
        assertEquals(6,q.rank());
        assertEquals(Rational.of(-1),pfaffian(q));
        assertEquals(Rational.ONE,pfaffian(q).multiply(pfaffian(q)));
    }

    @Test public void everyPrincipalSubformIsAntisymmetricAndHasEvenRank() {
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(Task091SixFactorExactTest.descriptor(true));
        for(int mask=1;mask<(1<<FACTORS);mask++) {
            RationalMatrix sub=principal(q,mask);int size=sub.rows(),rank=sub.rank();
            assertTrue(sub.add(sub.transpose()).isZero());
            assertEquals(0,rank%2);
            assertTrue(rank<=size);
            if(size%2==1) {
                assertTrue("odd factor set must be singular",rank<size);
                assertEquals(1,(size-rank)%2);
                assertTrue(sub.nullspace().size()>=1);
            } else {
                assertEquals(0,(size-rank)%2);
                Rational pf=pfaffian(sub);
                assertEquals(sub.determinant(),pf.multiply(pf));
                assertEquals(rank==size,pf.signum()!=0);
            }
        }
    }

    @Test public void exactRankTableByNumberOfActiveFactors() {
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(Task091SixFactorExactTest.descriptor(true));
        assertCounts("0:6",rankCounts(q,1));
        assertCounts("0:8,2:7",rankCounts(q,2));
        assertCounts("0:3,2:17",rankCounts(q,3));
        assertCounts("2:9,4:6",rankCounts(q,4));
        assertCounts("4:6",rankCounts(q,5));
        assertCounts("6:1",rankCounts(q,6));
    }

    @Test public void nondegenerateSubsetsAreExactlyTheSevenEdgesSixFourFactorFormsAndTheFullSet() {
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(Task091SixFactorExactTest.descriptor(true));
        List<Integer> full=new ArrayList<>();
        for(int mask=1;mask<(1<<FACTORS);mask++) if(principal(q,mask).rank()==Integer.bitCount(mask)) full.add(mask);
        assertEquals(Arrays.asList(3,5,6,9,12,20,23,29,40,43,45,46,60,63),full);
        // The seven two-factor nondegenerate forms are exactly the seven supplied edges.
        List<Integer> pairs=new ArrayList<>();
        for(int mask:full) if(Integer.bitCount(mask)==2) pairs.add(mask);
        assertEquals(Arrays.asList(3,5,6,9,12,20,40),pairs);
    }

    @Test public void everySingleFactorDeletionLeavesAOneDimensionalKernel() {
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(Task091SixFactorExactTest.descriptor(true));
        for(int omitted=0;omitted<FACTORS;omitted++) {
            int mask=((1<<FACTORS)-1)^(1<<omitted);
            RationalMatrix sub=principal(q,mask);
            assertEquals(5,sub.rows());
            assertEquals(4,sub.rank());
            assertEquals(1,sub.nullspace().size());
            assertEquals(Rational.ZERO,sub.determinant());
        }
    }

    @Test public void fourFactorSingularityIsExactlyTheVanishingOfTheSignedPfaffian() {
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(Task091SixFactorExactTest.descriptor(true));
        int singular=0,regular=0;
        for(int mask=1;mask<(1<<FACTORS);mask++) if(Integer.bitCount(mask)==4) {
            RationalMatrix sub=principal(q,mask);Rational pf=pfaffian(sub);
            assertEquals(sub.determinant(),pf.multiply(pf));
            if(pf.signum()==0) {assertEquals(2,sub.rank());singular++;}
            else {assertEquals(4,sub.rank());regular++;}
        }
        // The three perfect matchings of a four-vertex signed graph cancel in
        // exactly nine of the fifteen induced forms.
        assertEquals(9,singular);assertEquals(6,regular);
    }

    @Test public void nondegeneracyIsNotMonotoneUnderFactorAddition() {
        RationalMatrix q=FiniteDiracSpectralAction.semisimpleChiralIntersection(Task091SixFactorExactTest.descriptor(true));
        // {0,1} is a nondegenerate edge; adding factors 2 and 5 makes the
        // four-factor form singular (rank 2, two-dimensional kernel).
        assertEquals(2,principal(q,3).rank());
        assertEquals(2,principal(q,39).rank());
        assertEquals(2,principal(q,39).nullspace().size());
        // Conversely a singular two-factor set can sit inside a nondegenerate
        // four-factor form.
        assertEquals(0,principal(q,17).rank());
        assertEquals(4,principal(q,29).rank());
    }
}
