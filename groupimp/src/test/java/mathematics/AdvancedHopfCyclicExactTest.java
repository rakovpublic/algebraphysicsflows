package mathematics;
import algebra.concrete.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.structures.*;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.math.BigInteger;
import java.util.*;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;

public class AdvancedHopfCyclicExactTest {
    @Test public void groupAndFunctionHopfIdentitiesIncludingNonabelianS3() {
        ConcreteMathematics m=new ConcreteMathematics();
        int[][] s3=new int[6][6]; // (r,s) means r^a t^s, t r t = r^-1; labels a+3s.
        for(int i=0;i<6;i++) for(int j=0;j<6;j++) s3[i][j]=Math.floorMod(i%3+(i/3==0?1:-1)*(j%3),3)+3*((i/3+j/3)%2);
        FiniteGroupHopf nonabelian=new FiniteGroupHopf(s3,false,v(1,0,0,0,0,0));
        for(FiniteGroupHopf h:Arrays.asList(cyclic(1),cyclic(2),cyclic(3),nonabelian)) {
            assertEquals(true,run(m,m.groupHopf,"verify-identities",h,null));
            FiniteGroupHopf dual=(FiniteGroupHopf)run(m,m.groupHopf,"dual-coordinates",h,null);
            assertEquals(true,run(m,m.groupHopf,"verify-identities",dual,null));
            for(int i=0;i<h.dimension();i++) {
                FiniteGroupHopf g=h.basis(i);
                assertEquals(true,run(m,m.groupHopf,"is-group-like",g,null));
                assertEquals(h.unit(),run(m,m.groupHopf,"multiply",g,g.antipode()));
                assertEquals(q(1),run(m,m.groupHopf,"counit",g,null));
                assertEquals(g,run(m,m.groupHopf,"antipode",g.antipode(),null));
            }
            assertEquals(true,run(m,m.groupHopf,"is-primitive",h.scale(q(0)),null));
        }
        assertFalse(nonabelian.basis(1).multiply(nonabelian.basis(3)).equals(nonabelian.basis(3).multiply(nonabelian.basis(1))));
        RationalTensor coproduct=nonabelian.dualCoordinates().basis(1).coproduct();
        assertFalse(coproduct.get(3,4).equals(coproduct.get(4,3)));
    }
    @Test public void finiteGroupTableFailuresAreNotAcceptedAsHopfAlgebras() {
        try { new FiniteGroupHopf(new int[][]{{0,1},{1,1}},false,v(1,0)); fail(); } catch(MathFailure expected) {}
        try { new FiniteGroupHopf(new int[][]{{1,0},{0,1}},false,v(1,0)); fail(); } catch(MathFailure expected) {}
    }
    private Rational norm(RationalVector v) { return v.dot(v); }
    private FiniteHochschildChain b(ConcreteMathematics m,FiniteHochschildChain a) { return (FiniteHochschildChain)run(m,m.hochschild,"boundary",a,null); }
    private FiniteHochschildChain B(ConcreteMathematics m,FiniteHochschildChain a) { return (FiniteHochschildChain)run(m,m.hochschild,"connes-B",a,null); }
    @Test public void normalizedMixedComplexIdentitiesHoldOnEverySmallBasisChain() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int order=2;order<=3;order++) for(int degree=0;degree<=2;degree++) {
            int size=order; for(int k=0;k<degree;k++) size*=order-1;
            for(int index=0;index<size;index++) {
                Rational[] c=new Rational[size]; Arrays.fill(c,q(0)); c[index]=q(1);
                FiniteHochschildChain chain=new FiniteHochschildChain(cyclic(order),degree,new RationalVector(c));
                assertEquals(q(0),norm(B(m,B(m,chain)).coefficients()));
                if(degree>=2) assertEquals(q(0),norm(b(m,b(m,chain)).coefficients()));
                FiniteHochschildChain first=b(m,B(m,chain));
                if(degree>0) first=first.add(B(m,b(m,chain)));
                assertEquals(q(0),norm(first.coefficients()));
            }
        }
    }
    @Test public void exactHochschildAndOrdinaryCyclicDimensionsFromActualBoundaries() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int order=1;order<=3;order++) {
            FiniteHochschildChain zero=new FiniteHochschildChain(cyclic(order),0,cyclic(order).coefficients());
            for(int degree=0;degree<=3;degree++) {
                assertEquals(BigInteger.valueOf(degree==0?order:0),run(m,m.hochschild,"hochschild-dimension",zero,BigInteger.valueOf(degree)));
                assertEquals(BigInteger.valueOf(degree%2==0?order:0),run(m,m.hochschild,"cyclic-dimension",zero,BigInteger.valueOf(degree)));
            }
        }
    }
    @Test public void pointedFusionSuperBraidingAndYangBaxter() {
        ConcreteMathematics m=new ConcreteMathematics(); PointedBraidedCategory category=new PointedBraidedCategory(ones(2,2,2),matrix(new long[][]{{1,1},{1,-1}}));
        assertEquals(true,run(m,m.braided,"verify-coherence",category,null));
        assertEquals(BigInteger.ZERO,run(m,m.braided,"fusion",category,v(1,1))); assertEquals(q(-1),run(m,m.braided,"braiding-scalar",category,v(1,1)));
        RationalMatrix braiding=(RationalMatrix)run(m,m.braided,"braiding-matrix",category,null);
        assertEquals(RationalMatrix.identity(4),braiding.multiply(braiding));
        // Three adjacent braidings on |a,b,c>: compare permutation and exact scalar, all eight triples.
        for(int a=0;a<2;a++) for(int b=0;b<2;b++) for(int c=0;c<2;c++) {
            Rational left=category.r(a,b).multiply(category.r(a,c)).multiply(category.r(b,c));
            Rational right=category.r(b,c).multiply(category.r(a,c)).multiply(category.r(a,b)); assertEquals(left,right);
        }
    }
    @Test public void nontrivialGaugeEquivalentAssociatorsAndBadCoherence() {
        ConcreteMathematics m=new ConcreteMathematics(); int n=3; Rational[] omega=new Rational[27]; Rational[][] r=new Rational[3][3];
        Rational[][] f=new Rational[3][3]; for(Rational[] row:f) Arrays.fill(row,q(1)); f[1][2]=q(2);
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) {
            r[a][b]=f[b][a].divide(f[a][b]);
            for(int c=0;c<n;c++) omega[(a*n+b)*n+c]=f[b][c].multiply(f[a][(b+c)%n]).divide(f[(a+b)%n][c].multiply(f[a][b]));
        }
        PointedBraidedCategory category=(PointedBraidedCategory)run(m,m.braided,"from-associator-braiding",new RationalTensor(new int[]{3,3,3},omega),new RationalMatrix(r));
        assertTrue(category.verify()); assertFalse(category.associator().equals(ones(3,3,3)));
        omega[13]=omega[13].multiply(q(3));
        try { new PointedBraidedCategory(new RationalTensor(new int[]{3,3,3},omega),new RationalMatrix(r)); fail(); } catch(MathFailure expected) {}
    }
}
