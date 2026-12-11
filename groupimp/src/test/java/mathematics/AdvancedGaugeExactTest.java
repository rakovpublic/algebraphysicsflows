package mathematics;
import algebra.concrete.*;
import mathematics.linear.*;
import mathematics.calculus.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.math.BigInteger;
import java.util.*;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;

public class AdvancedGaugeExactTest {
    private RationalExterior e(int n,int mask) { return new RationalExterior(n,Collections.singletonMap(mask,q(1))); }
    private ExteriorDifferentialElement d(ConcreteMathematics m,ExteriorDifferentialElement a) { return (ExteriorDifferentialElement)run(m,m.exteriorDGA,"differential",a,null); }
    @Test public void chevallleyEilenbergBRSTAndPhysicalDegreeZeroCohomology() {
        ConcreteMathematics m=new ConcreteMathematics(); List<RationalExterior> heisenberg=Arrays.asList(e(3,0).scale(q(0)),e(3,0).scale(q(0)),e(3,3));
        ExteriorDifferentialElement complex=new ExteriorDifferentialElement(heisenberg,e(3,0));
        int[] betti={1,2,2,1};
        for(int k=0;k<=3;k++) assertEquals(BigInteger.valueOf(betti[k]),run(m,m.exteriorDGA,"cohomology-dimension",complex,BigInteger.valueOf(k)));
        ExteriorDifferentialElement boundary=new ExteriorDifferentialElement(heisenberg,e(3,3));
        assertEquals(true,run(m,m.exteriorDGA,"is-boundary",boundary,null));
        assertEquals(false,run(m,m.exteriorDGA,"is-boundary",new ExteriorDifferentialElement(heisenberg,e(3,1)),null));
        for(int i=0;i<8;i++) for(int j=0;j<8;j++) {
            ExteriorDifferentialElement a=new ExteriorDifferentialElement(heisenberg,e(3,i)),b=new ExteriorDifferentialElement(heisenberg,e(3,j));
            ExteriorDifferentialElement product=(ExteriorDifferentialElement)run(m,m.exteriorDGA,"multiply",a,b);
            assertTrue(d(m,d(m,a)).value().isZero());
            assertEquals(d(m,a).multiply(b).add(a.multiply(d(m,b)).scale(q(Integer.bitCount(i)%2==0?1:-1))),d(m,product));
        }
        List<RationalExterior> su2=Arrays.asList(e(3,6),e(3,5).scale(q(-1)),e(3,3));
        ExteriorDifferentialElement ce=new ExteriorDifferentialElement(su2,e(3,0));
        int[] su2betti={1,0,0,1}; for(int k=0;k<=3;k++) assertEquals(BigInteger.valueOf(su2betti[k]),run(m,m.exteriorDGA,"cohomology-dimension",ce,BigInteger.valueOf(k)));
    }
    @Test public void grassmannSignsBerezinAndJacobiObstruction() {
        ConcreteMathematics m=new ConcreteMathematics();
        assertEquals(q(1),run(m,m.exteriorDGA,"berezin-integral",e(3,7),null));
        assertEquals(e(3,5).scale(q(-1)),run(m,m.exteriorDGA,"left-grassmann-derivative",e(3,7),BigInteger.ONE));
        try { new ExteriorDifferentialElement(Arrays.asList(e(3,3),e(3,6),e(3,0).scale(q(0))),e(3,0)); fail(); } catch(MathFailure failure) { assertEquals(MathFailure.Kind.INVALID_MEMBER,failure.kind()); }
    }
    private RationalSuperMatrix bracket(ConcreteMathematics m,RationalSuperMatrix a,RationalSuperMatrix b) { return (RationalSuperMatrix)run(m,m.superMatrices,"superbracket",a,b); }
    @Test public void glOneOneGradedJacobiSupertraceAndKoszulTensor() {
        ConcreteMathematics m=new ConcreteMathematics(); List<RationalSuperMatrix> basis=new ArrayList<>();
        for(int i=0;i<2;i++) for(int j=0;j<2;j++) { long[][] a=new long[2][2]; a[i][j]=1; basis.add(new RationalSuperMatrix(1,matrix(a))); }
        RationalSuperMatrix zero=basis.get(0).scale(q(0));
        for(RationalSuperMatrix a:basis) for(RationalSuperMatrix b:basis) {
            assertEquals(zero,bracket(m,a,b).add(bracket(m,b,a).scale(q((a.parity()*b.parity())%2==0?1:-1))));
            assertEquals(q(0),run(m,m.superMatrices,"supertrace",bracket(m,a,b),null));
            for(RationalSuperMatrix c:basis) {
                RationalSuperMatrix jacobi=bracket(m,a,bracket(m,b,c)).scale(q((a.parity()*c.parity())%2==0?1:-1))
                    .add(bracket(m,b,bracket(m,c,a)).scale(q((b.parity()*a.parity())%2==0?1:-1)))
                    .add(bracket(m,c,bracket(m,a,b)).scale(q((c.parity()*b.parity())%2==0?1:-1)));
                assertEquals(zero,jacobi);
            }
        }
        assertEquals(new RationalSuperMatrix(1,RationalMatrix.identity(2)),bracket(m,basis.get(1),basis.get(2)));
        RationalSuperMatrix odd=new RationalSuperMatrix(1,matrix(new long[][]{{0,1},{1,0}}));
        RationalSuperMatrix tensor=(RationalSuperMatrix)run(m,m.superMatrices,"graded-tensor",odd,odd);
        assertEquals(RationalMatrix.identity(4).scale(q(-1)),tensor.multiply(tensor).matrix());
    }
    private PolynomialBV bv(int mask,MultivariatePolynomial p) { return new PolynomialBV(new PolynomialDifferentialForm(2,Collections.singletonMap(mask,p))); }
    private PolynomialBV bracket(ConcreteMathematics m,PolynomialBV a,PolynomialBV b) { return (PolynomialBV)run(m,m.bv,"antibracket",a,b); }
    @Test public void canonicalBVRelationsNilpotencyAndOddJacobi() {
        ConcreteMathematics m=new ConcreteMathematics(); MultivariatePolynomial one=MultivariatePolynomial.constant(2,q(1)),x=MultivariatePolynomial.variable(2,0),y=MultivariatePolynomial.variable(2,1);
        List<PolynomialBV> basis=Arrays.asList(bv(0,x),bv(0,y),bv(1,one),bv(2,one),bv(3,one),bv(2,x)); int[] parity={0,0,1,1,0,1};
        PolynomialBV zero=bv(0,one.scale(q(0)));
        assertEquals(bv(0,one),bracket(m,basis.get(0),basis.get(2)));
        assertEquals(bv(0,one.scale(q(-1))),bracket(m,basis.get(2),basis.get(0)));
        for(int i=0;i<basis.size();i++) {
            PolynomialBV delta=(PolynomialBV)run(m,m.bv,"laplacian",basis.get(i),null);
            assertEquals(zero,run(m,m.bv,"laplacian",delta,null));
            for(int j=0;j<basis.size();j++) for(int k=0;k<basis.size();k++) {
                PolynomialBV jacobi=bracket(m,basis.get(i),bracket(m,basis.get(j),basis.get(k))).scale(q(((parity[i]+1)*(parity[k]+1))%2==0?1:-1))
                    .add(bracket(m,basis.get(j),bracket(m,basis.get(k),basis.get(i))).scale(q(((parity[j]+1)*(parity[i]+1))%2==0?1:-1)))
                    .add(bracket(m,basis.get(k),bracket(m,basis.get(i),basis.get(j))).scale(q(((parity[k]+1)*(parity[j]+1))%2==0?1:-1)));
                assertEquals(zero,jacobi);
            }
        }
    }
    @Test public void classicalMasterCanHoldWhileQuantumObstructionRemains() {
        ConcreteMathematics m=new ConcreteMathematics(); MultivariatePolynomial x=MultivariatePolynomial.variable(2,0),one=MultivariatePolynomial.constant(2,q(1));
        PolynomialBV action=bv(3,x),zero=bv(0,one.scale(q(0)));
        assertEquals(zero,run(m,m.bv,"classical-master-residual",action,null));
        assertEquals(bv(2,one.scale(q(-1))),run(m,m.bv,"quantum-master-residual",action,q(1)));
        for(int mask=0;mask<4;mask++) {
            PolynomialBV observable=bv(mask,x.multiply(x)); PolynomialBV first=(PolynomialBV)run(m,m.bv,"differential-on",action,observable);
            assertEquals(zero,run(m,m.bv,"differential-on",action,first));
        }
        try { run(m,m.bv,"classical-master-residual",bv(1,x),null); fail(); } catch(MathFailure expected) {}
    }
}
