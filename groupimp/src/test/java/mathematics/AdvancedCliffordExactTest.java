package mathematics;
import algebra.concrete.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;

public class AdvancedCliffordExactTest {
    private RationalClifford product(ConcreteMathematics m,RationalClifford a,RationalClifford b) { return (RationalClifford)run(m,m.clifford,"multiply",a,b); }
    @Test public void diagonalRelationsIncludeDegenerateAndMixedSignatures() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(RationalVector metric:Arrays.asList(v(1,1,1),v(1,-1,-1),v(0,2,-3))) {
            RationalClifford one=RationalClifford.basis(metric,0);
            for(int i=0;i<3;i++) for(int j=0;j<3;j++) {
                RationalClifford a=RationalClifford.basis(metric,1<<i),b=RationalClifford.basis(metric,1<<j);
                assertEquals(one.scale(i==j?metric.get(i).multiply(q(2)):q(0)),product(m,a,b).add(product(m,b,a)));
            }
            for(int i=0;i<8;i++) for(int j=0;j<8;j++) for(int k=0;k<8;k++) {
                RationalClifford a=RationalClifford.basis(metric,i),b=RationalClifford.basis(metric,j),c=RationalClifford.basis(metric,k);
                assertEquals(product(m,product(m,a,b),c),product(m,a,product(m,b,c)));
            }
        }
    }
    @Test public void involutionsExteriorBridgeAndRegularRepresentations() {
        ConcreteMathematics m=new ConcreteMathematics(); RationalVector metric=v(1,-1,2);
        for(int i=0;i<8;i++) for(int j=0;j<8;j++) {
            RationalClifford a=RationalClifford.basis(metric,i),b=RationalClifford.basis(metric,j),ab=product(m,a,b);
            assertEquals(ab.reverse(),product(m,b.reverse(),a.reverse()));
            assertEquals(ab.involution(),product(m,a.involution(),b.involution()));
            assertEquals(a.leftMatrix().multiply(b.leftMatrix()),((RationalMatrix)run(m,m.clifford,"left-matrix",ab,null)));
            assertEquals(a.coordinates().wedge(b.coordinates()),((RationalClifford)run(m,m.clifford,"wedge",a,b)).coordinates());
        }
        RationalClifford x=RationalClifford.basis(metric,1).add(RationalClifford.basis(metric,3)).add(RationalClifford.basis(metric,7));
        assertEquals(x,x.even().add(x.odd())); assertEquals(x,x.conjugate().conjugate());
    }
    @Test public void pinReflectionsSpinRotationsAndDoubleCover() {
        ConcreteMathematics m=new ConcreteMathematics(); RationalVector metric=v(1,1);
        RationalClifford e1=RationalClifford.basis(metric,1),e2=RationalClifford.basis(metric,2),one=RationalClifford.basis(metric,0);
        assertEquals(e1.scale(q(-1)),run(m,m.clifford,"orthogonal-action",e1,e1));
        assertEquals(e2,run(m,m.clifford,"orthogonal-action",e1,e2));
        RationalClifford rotor=one.scale(Rational.of(3,5)).add(product(m,e1,e2).scale(Rational.of(4,5)));
        RationalClifford rotated=(RationalClifford)run(m,m.clifford,"orthogonal-action",rotor,e1);
        assertEquals(e1.scale(Rational.of(-7,25)).add(e2.scale(Rational.of(-24,25))),rotated);
        assertEquals(rotated,run(m,m.clifford,"orthogonal-action",rotor.scale(q(-1)),e1));
        assertEquals(one,product(m,rotor,rotor.reverse()));
    }
    @Test public void finiteGammaChiralityAndIsometryHomomorphism() {
        ConcreteMathematics m=new ConcreteMathematics(); RationalVector metric=v(1,1,1,1);
        RationalClifford volume=RationalClifford.basis(metric,15); RationalMatrix gamma5=(RationalMatrix)run(m,m.clifford,"left-matrix",volume,null);
        assertEquals(RationalMatrix.identity(16),gamma5.multiply(gamma5)); assertEquals(q(0),gamma5.trace()); assertEquals(8,gamma5.subtract(RationalMatrix.identity(16)).rank());
        for(int i=0;i<4;i++) { RationalMatrix gamma=RationalClifford.basis(metric,1<<i).leftMatrix(); assertTrue(gamma5.multiply(gamma).add(gamma.multiply(gamma5)).isZero()); }
        RationalMatrix swap=matrix(new long[][]{{0,1},{1,0}}); RationalVector q2=v(1,1);
        for(int a=0;a<4;a++) for(int b=0;b<4;b++) {
            RationalClifford x=RationalClifford.basis(q2,a),y=RationalClifford.basis(q2,b);
            assertEquals(product(m,x.isometryMap(swap),y.isometryMap(swap)),run(m,m.clifford,"isometry-map",product(m,x,y),swap));
        }
        assertEquals(2,RationalClifford.basis(v(1,1,1),0).centerBasis().size());
        assertEquals(1,RationalClifford.basis(v(1,1),0).centerBasis().size());
    }
    @Test public void domainAndResourceFailuresAreExplicit() {
        ConcreteMathematics m=new ConcreteMathematics();
        try { product(m,RationalClifford.basis(v(1),1),RationalClifford.basis(v(-1),1)); fail(); } catch(MathFailure e) { assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,e.kind()); }
        try { run(m,m.clifford,"versor-inverse",RationalClifford.basis(v(0),1),null); fail(); } catch(MathFailure expected) {}
        RationalClifford mixed=RationalClifford.basis(v(1,1),0).add(RationalClifford.basis(v(1,1),1));
        try { run(m,m.clifford,"orthogonal-action",mixed,RationalClifford.basis(v(1,1),1)); fail(); } catch(MathFailure expected) {}
        Rational[] q=new Rational[9]; Arrays.fill(q,Rational.ONE);
        try { run(m,m.clifford,"left-matrix",RationalClifford.basis(new RationalVector(q),0),null); fail(); } catch(MathFailure e) { assertEquals(MathFailure.Kind.IMPLEMENTATION_FAILURE,e.kind()); }
    }
}
