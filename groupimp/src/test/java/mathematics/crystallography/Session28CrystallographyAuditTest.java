package mathematics.crystallography;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 28 (T843) continuation of the Session 27 crystallography audit: the Bravais classification is checked on deterministic
 * orientation-REVERSING unimodular basis changes (det -1) for all 14 types, and the documented failure modes (non-unimodular or
 * non-integral basis changes, singular transformations, unknown centring letters, wrong parameter counts, indefinite metrics) are exercised. */
public class Session28CrystallographyAuditTest {
    static Rational q(long n) { return Rational.of(n); }
    static Rational q(long n,long d) { return Rational.of(n,d); }
    static RationalMatrix m(long[][] s) { Rational[][] a=new Rational[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) a[i][j]=q(s[i][j]); return new RationalMatrix(a); }
    static final Rational[] CUB={q(1),q(1),q(1),q(0),q(0),q(0)};
    static final Object[][] CASES={{'P',CUB,"cP",1},{'I',CUB,"cI",2},{'F',CUB,"cF",4},{'P',new Rational[]{q(1),q(1),q(2),q(0),q(0),q(0)},"tP",1},{'I',new Rational[]{q(1),q(1),q(3),q(0),q(0),q(0)},"tI",2},
        {'P',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oP",1},{'I',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oI",2},{'F',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oF",4},
        {'C',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oS",2},{'P',new Rational[]{q(1),q(1),q(2),q(0),q(0),q(-1,2)},"hP",1},{'R',new Rational[]{q(1),q(1),q(5),q(0),q(0),q(-1,2)},"hR",3},
        {'P',new Rational[]{q(2),q(3),q(5),q(0),q(1,3),q(0)},"mP",1},{'C',new Rational[]{q(2),q(3),q(5),q(0),q(1,3),q(0)},"mS",2},{'P',new Rational[]{q(2),q(3),q(5),q(1,5),q(1,3),q(1,7)},"aP",1}};

    @Test public void bravaisClassificationIsInvariantUnderOrientationReversingBasisChanges() {
        long[][][] skews={{{-1,0,0},{0,1,0},{0,0,1}},{{1,1,0},{1,0,0},{2,3,1}},{{0,0,1},{0,1,0},{1,0,0}},{{1,2,0},{0,1,0},{0,5,-1}}};
        for(long[][] s:skews) { RationalMatrix sk=m(s); assertEquals(q(-1),sk.determinant());
            for(Object[] c:CASES) { BravaisType t=BravaisType.classify(Lattice.fromConventional((Character)c[0],(Rational[])c[1]).changeBasis(sk));
                assertEquals(c[2],t.symbol()); if(!"aP".equals(c[2])) assertEquals(q((Integer)c[3]),t.multiplicity()); } }
    }

    @Test public void documentedFailureModes() {
        Lattice cub=Lattice.fromConventional('P',CUB);
        try { cub.changeBasis(m(new long[][]{{2,0,0},{0,1,0},{0,0,1}})); fail("det 2"); } catch(RuntimeException expected) { }
        try { cub.changeBasis(new RationalMatrix(new Rational[][]{{q(1,2),q(0),q(0)},{q(0),q(2),q(0)},{q(0),q(0),q(1)}})); fail("non-integral"); } catch(RuntimeException expected) { }
        try { cub.supercell(m(new long[][]{{1,0,0},{0,1,0},{1,0,0}})); fail("singular"); } catch(RuntimeException expected) { }
        try { Lattice.fromConventional('X',CUB); fail("centring"); } catch(RuntimeException expected) { }
        try { Lattice.fromConventional('P',new Rational[]{q(1),q(1),q(1)}); fail("parameter count"); } catch(RuntimeException expected) { }
        try { Lattice.fromConventional('P',new Rational[]{q(1),q(1),q(1),q(0),q(0),q(2)}); fail("indefinite metric"); } catch(RuntimeException expected) { }
    }
}
