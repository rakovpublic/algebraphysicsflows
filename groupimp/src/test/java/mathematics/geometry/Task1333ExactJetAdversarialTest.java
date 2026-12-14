package mathematics.geometry;

import mathematics.numbers.Rational;
import org.junit.Test;

import static org.junit.Assert.*;

/** Session 56 (T1333): adversarial tests of the exact truncated jet arithmetic and of the induced-curvature pipeline used by the Session 55 hypersphere
 * work. Each test targets a failure mode the Session 55 report relies on: truncation, exact reciprocal series, derivative order loss, unit-pivot inversion,
 * cofactor determinants, singular jets, and a known non-flat curvature (round S^2 in stereographic coordinates). */
public class Task1333ExactJetAdversarialTest {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static void rejects(Runnable x){ try { x.run(); fail("expected failure"); } catch(RuntimeException e) { assertNotNull(e); } }
    static void zeroFrom(ExactJet p,int from) { for(int i=from;i<p.c.length;i++) assertEquals("coefficient "+i,p.c[i],Rational.ZERO); }

    @Test public void reciprocalIsExactInTruncatedRing(){
        ExactJet.Space sp=new ExactJet.Space(2,1,4,2);
        ExactJet u0=sp.variable(0,Rational.ZERO), u1=sp.variable(1,Rational.ZERO), e=sp.variable(2,Rational.ZERO);
        ExactJet f=sp.constant(r(2,1)).add(u0).add(u1.scale(r(3,1))).add(e);
        ExactJet p=f.multiply(f.reciprocal());
        assertEquals(Rational.ONE,p.c[0]); zeroFrom(p,1);
        ExactJet g=sp.constant(r(-5,3)).add(u0.scale(r(2,7))).subtract(u1);
        p=g.multiply(g.reciprocal()); assertEquals(Rational.ONE,p.c[0]); zeroFrom(p,1);
    }

    @Test public void zeroConstantTermIsRejected(){
        ExactJet.Space sp=new ExactJet.Space(1,0,2,0);
        rejects(() -> sp.variable(0,Rational.ZERO).reciprocal());
        rejects(() -> sp.zero().reciprocal());
    }

    @Test public void derivativeLosesOneOrderAndStopsAtZero(){
        ExactJet.Space sp=new ExactJet.Space(1,0,3,0);
        ExactJet u=sp.variable(0,Rational.ZERO);
        ExactJet d1=u.pow(3).derivative(0);
        assertEquals(Rational.of(3),d1.c[sp.indexOf(2)]);
        ExactJet d2=d1.derivative(0);
        assertEquals(Rational.of(6),d2.c[sp.indexOf(1)]);
        ExactJet d3=d2.derivative(0);
        assertEquals(Rational.of(6),d3.value());
        assertTrue(d3.derivative(0).isZeroAtBasePoint());
        for(Rational x:d3.derivative(0).c) assertEquals(Rational.ZERO,x);
    }

    @Test public void epsilonTruncationAndUnitPivotInverse(){
        ExactJet.Space sp=new ExactJet.Space(0,1,0,1);
        ExactJet e=sp.variable(0,Rational.ZERO);
        for(Rational x:e.multiply(e).c) assertEquals(Rational.ZERO,x);
        ExactJet one=sp.constant(Rational.ONE);
        ExactJet q=one.add(e).multiply(one.subtract(e));
        assertEquals(Rational.ONE,q.c[0]); for(int i=1;i<q.c.length;i++) assertEquals(Rational.ZERO,q.c[i]);
        ExactJet.Space s2=new ExactJet.Space(2,1,2,2);
        ExactJet u=s2.variable(0,Rational.ZERO), v=s2.variable(1,Rational.ZERO), ee=s2.variable(2,Rational.ZERO);
        ExactJet[][] g={{s2.constant(r(2,1)).add(u),v},{v,s2.constant(r(2,1)).add(ee)}};
        ExactJet[][] gi=ExactJet.inverse(g), prod=new ExactJet[2][2];
        for(int i=0;i<2;i++) for(int j=0;j<2;j++) { prod[i][j]=s2.zero(); for(int k=0;k<2;k++) prod[i][j]=prod[i][j].add(g[i][k].multiply(gi[k][j])); }
        for(int i=0;i<2;i++) for(int j=0;j<2;j++) { assertEquals(i==j?Rational.ONE:Rational.ZERO,prod[i][j].c[0]); zeroFrom(prod[i][j],1); }
    }

    @Test public void singularAndNonSquareDataAreRejected(){
        ExactJet.Space sp=new ExactJet.Space(1,0,1,0);
        ExactJet u=sp.variable(0,Rational.ZERO);
        ExactJet[][] sing={{u,sp.zero()},{sp.zero(),sp.constant(Rational.ONE)}};
        rejects(() -> ExactJet.inverse(sing));
        ExactJet[][] diag={{sp.constant(r(2,1)).add(u),sp.zero()},{sp.zero(),sp.constant(r(3,1))}};
        assertEquals(Rational.of(6),ExactJet.determinant(diag).value());
    }

    @Test public void roundSphereScalarCurvatureAndFlatControl(){
        for(long R0:new long[]{1,2}) {
            ExactJet.Space sp=new ExactJet.Space(2,0,2,0);
            ExactJet u=sp.variable(0,Rational.ZERO), v=sp.variable(1,Rational.ZERO);
            ExactJet a=sp.constant(Rational.of(4*R0*R0*R0*R0));
            ExactJet f=sp.constant(Rational.of(R0*R0)).add(u.pow(2)).add(v.pow(2));
            ExactJet c=a.divide(f.pow(2));
            ExactJet[][] g={{c,sp.zero()},{sp.zero(),c}};
            ExactJet.Curvature cur=new ExactJet.Curvature(g);
            assertEquals(Rational.of(2,R0*R0),cur.scal.value());
            for(int i=0;i<2;i++) for(int j=0;j<2;j++) assertEquals(Rational.ZERO,cur.einstein[i][j].value());
        }
        ExactJet.Space fl=new ExactJet.Space(2,0,1,0);
        ExactJet[][] g={{fl.constant(Rational.ONE),fl.zero()},{fl.zero(),fl.constant(Rational.ONE)}};
        ExactJet.Curvature cur=new ExactJet.Curvature(g);
        assertEquals(Rational.ZERO,cur.scal.value());
        for(int i=0;i<2;i++) for(int j=0;j<2;j++) assertEquals(Rational.ZERO,cur.ricci[i][j].value());
        ExactJet.Space bad=new ExactJet.Space(2,0,1,0);
        ExactJet[][] wrong={{bad.constant(Rational.ONE)}};
        rejects(() -> new ExactJet.Curvature(wrong));
    }
}
