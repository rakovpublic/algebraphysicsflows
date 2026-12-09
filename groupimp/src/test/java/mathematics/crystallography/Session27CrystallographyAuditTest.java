package mathematics.crystallography;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Session 27 (T818) regression tests for the crystallography source audit: Bravais conventional-cell indices on several
 * skewed primitive bases (every type, four deterministic unimodular basis changes: the identity, two explicit skews and a cyclic permutation; wording corrected in Session 28) and the frame-metric semantics of MaterialTensor.isInvariantUnder. */
public class Session27CrystallographyAuditTest {
    static Rational q(long n) { return Rational.of(n); }
    static Rational q(long n,long d) { return Rational.of(n,d); }
    static final Rational[] CUB={q(1),q(1),q(1),q(0),q(0),q(0)};

    @Test public void bravaisIndicesAreTheConventionalCentringMultiplicitiesOnSeveralSkews() {
        Object[][] cases={{'P',CUB,"cP",1},{'I',CUB,"cI",2},{'F',CUB,"cF",4},{'P',new Rational[]{q(1),q(1),q(2),q(0),q(0),q(0)},"tP",1},{'I',new Rational[]{q(1),q(1),q(3),q(0),q(0),q(0)},"tI",2},
            {'P',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oP",1},{'I',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oI",2},{'F',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oF",4},
            {'C',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oS",2},{'P',new Rational[]{q(1),q(1),q(2),q(0),q(0),q(-1,2)},"hP",1},{'R',new Rational[]{q(1),q(1),q(5),q(0),q(0),q(-1,2)},"hR",3},
            {'P',new Rational[]{q(2),q(3),q(5),q(0),q(1,3),q(0)},"mP",1},{'C',new Rational[]{q(2),q(3),q(5),q(0),q(1,3),q(0)},"mS",2},{'P',new Rational[]{q(2),q(3),q(5),q(1,5),q(1,3),q(1,7)},"aP",1}};
        long[][][] skews={{{1,0,0},{0,1,0},{0,0,1}},{{2,1,0},{1,1,0},{3,-1,1}},{{1,2,3},{0,1,4},{0,0,1}},{{0,1,0},{0,0,1},{1,0,0}}};
        for(long[][] s:skews) { Rational[][] m=new Rational[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) m[i][j]=q(s[i][j]); RationalMatrix skew=new RationalMatrix(m);
            for(Object[] c:cases) {
                Lattice l=Lattice.fromConventional((Character)c[0],(Rational[])c[1]);
                BravaisType t=BravaisType.classify(l.changeBasis(skew));
                assertEquals(c[2],t.symbol());
                if(!"aP".equals(c[2])) assertEquals(q((Integer)c[3]),t.multiplicity());
            } }
    }

    @Test public void invariancePredicateAgreesWithSymmetrizeOnTheFrameMetric() {
        PointGroup cubic=PointGroup.CrystalClasses.get("m-3m");
        Rational[][] g=new Rational[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) g[i][j]=i==j?q(1):q(0);
        Rational[] delta=new Rational[9]; for(int f=0;f<9;f++) delta[f]=(f/3==f%3)?q(1):q(0);
        MaterialTensor iso=MaterialTensor.of(MaterialTensor.Kind.DIELECTRIC,g,delta);
        assertTrue(iso.isInvariantUnder(cubic));
        assertEquals(iso,iso.symmetrize(cubic));
        // same components in a tetragonally stretched frame: the cubic group is not a symmetry of the frame metric
        Rational[][] gt=new Rational[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) gt[i][j]=i==j?(i==2?q(4):q(1)):q(0);
        MaterialTensor stretched=MaterialTensor.of(MaterialTensor.Kind.DIELECTRIC,gt,delta);
        assertFalse(stretched.isInvariantUnder(cubic));
        try { stretched.symmetrize(cubic); fail(); } catch(RuntimeException expected) { }
        try { MaterialTensor.invariantBasis(MaterialTensor.Kind.DIELECTRIC,new RationalMatrix(gt),cubic); fail(); } catch(RuntimeException expected) { }
        // the tetragonal group 4/mmm preserves the stretched frame and fixes the tensor
        assertTrue(stretched.isInvariantUnder(PointGroup.CrystalClasses.get("4/mmm")));
    }
}
