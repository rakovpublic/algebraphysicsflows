package mathematics;

import algebra.concrete.ConcreteMathematics;
import mathematics.calculus.Polynomial;
import mathematics.structures.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign32NativeTestSupport.*;

/** G4: exact factorization, number-field arithmetic, embeddings, composita, splitting fields and Galois data with independent oracles. */
public class Campaign32GaloisExactTest {
    static List<String> names(List<Polynomial> l){ List<String> s=new ArrayList<>(); for(Polynomial p:l) s.add(p.toString()); Collections.sort(s); return s; }
    static int phi(int n){ int r=0; for(int k=1;k<=n;k++) if(BigInteger.valueOf(k).gcd(BigInteger.valueOf(n)).intValue()==1) r++; return r; }

    @Test public void zassenhausAgreesWithKroneckerAndCyclotomicOracle(){
        Random r=new Random(32); int compared=0;
        for(int t=0;t<120;t++){
            long[] x=new long[2+r.nextInt(3)],y=new long[2+r.nextInt(3)];
            for(int i=0;i<x.length;i++) x[i]=r.nextInt(9)-4; for(int i=0;i<y.length;i++) y[i]=r.nextInt(9)-4; x[x.length-1]=1+r.nextInt(2); y[y.length-1]=1;
            Polynomial p=poly(x).multiply(poly(y)); if(p.degree()<1) continue;
            List<Polynomial> k; try{ k=PolynomialIrreducibility.factor(p); }catch(MathFailure unresolved){ continue; }
            assertEquals(names(k),names(PolynomialFactorization.factor(p))); compared++;
        }
        assertTrue(compared>50);
        for(int n:new int[]{6,12,15,24,30}){
            long[] c=new long[n+1]; c[0]=-1; c[n]=1; List<Polynomial> f=PolynomialFactorization.factor(poly(c));
            List<Integer> degrees=new ArrayList<>(),expected=new ArrayList<>(); for(Polynomial g:f) degrees.add(g.degree());
            for(int d=1;d<=n;d++) if(n%d==0) expected.add(phi(d)); Collections.sort(degrees); Collections.sort(expected);
            assertEquals("x^"+n+"-1",expected,degrees);
        }
        // repeated factors and multiplicity: (x^2+1)^3 (x-1/2)
        List<Polynomial> f=PolynomialFactorization.factor(poly(1,0,1).multiply(poly(1,0,1)).multiply(poly(1,0,1)).multiply(new Polynomial(Rational.of(-1,2),q(1))));
        assertEquals(4,f.size()); assertEquals(1,f.get(0).degree());
        // x^n+x+1 is divisible by x^2+x+1 exactly when n = 2 mod 3 (omega is a root)
        assertTrue(PolynomialFactorization.factor(poly(1,1,0,0,0,0,0,0,0,0,0,0,0,0,1)).contains(poly(1,1,1)));
        assertFalse(PolynomialFactorization.factor(poly(1,1,0,0,0,0,0,0,0,0,0,0,0,1)).contains(poly(1,1,1)));
    }
    @Test public void fieldArithmeticAgainstClosedForms(){
        NumberFieldElement.Field k=new NumberFieldElement.Field(poly(-2,0,1)); NumberFieldElement s=k.generator(),one=k.constant(q(1));
        assertEquals(one.add(s).inverse(),s.subtract(one)); // 1/(1+sqrt2)=sqrt2-1
        for(int a=-3;a<=3;a++) for(int b=-3;b<=3;b++){ NumberFieldElement x=k.of(q(a),q(b)); assertEquals(q(a*a-2*b*b),x.norm()); assertEquals(q(2*a),x.trace()); }
        try{ new NumberFieldElement.Field(poly(-4,0,1)); fail(); }catch(MathFailure e){ assertEquals(MathFailure.Kind.INVALID_MEMBER,e.kind()); }
        NumberFieldElement c=new NumberFieldElement.Field(poly(-2,0,0,1)).generator().add(new NumberFieldElement.Field(poly(-2,0,0,1)).constant(q(1)));
        assertEquals(poly(-3,3,-3,1),c.minimalPolynomial()); // (x-1)^3-2
    }
    @Test public void discriminantAndGaloisAgainstIndependentOracles(){
        for(int p=-4;p<=4;p++) for(int qq=-4;qq<=4;qq++) assertEquals(q(-4*p*p*p-27*qq*qq),NumberFieldElement.discriminant(poly(qq,p,0,1)));
        Object[][] cases={{poly(1,-3,0,1),"C3",3},{poly(-2,0,0,1),"S3",6},{poly(1,0,0,0,1),"V4",4},{poly(1,1,1,1,1),"C4",4},{poly(-2,0,0,0,1),"D4",8},{poly(12,8,0,0,1),"A4",12}};
        for(Object[] c:cases){ Polynomial p=(Polynomial)c[0]; String g=NumberFieldElement.galoisGroup(p); assertEquals(c[1],g);
            List<NumberFieldElement> roots=NumberFieldElement.splittingRoots(p); assertEquals(p.degree(),roots.size());
            assertEquals("|Gal| = [splitting field:Q] for "+p,((Integer)c[2]).intValue(),roots.get(0).field().degree());
            Set<NumberFieldElement> distinct=new HashSet<>(roots); assertEquals(p.degree(),distinct.size());
            for(NumberFieldElement x:roots) assertTrue(NumberFieldElement.evaluate(p,x).isZero()); }
        assertEquals("S4",NumberFieldElement.galoisGroup(poly(1,1,0,0,1)));
    }
    @Test public void automorphismsEmbeddingsAndComposita(){
        NumberFieldElement.Field z5=new NumberFieldElement.Field(poly(1,1,1,1,1));
        List<NumberFieldElement> aut=NumberFieldElement.automorphisms(z5); assertEquals(4,aut.size());
        // the automorphism group is cyclic of order 4: some sigma has sigma(sigma(z)) != z
        boolean order4=false; for(NumberFieldElement g:aut){ NumberFieldElement gg=NumberFieldElement.image(g,g); if(!gg.equals(z5.generator())&&!g.equals(z5.generator())) order4=true; } assertTrue(order4);
        assertEquals(1,NumberFieldElement.automorphisms(new NumberFieldElement.Field(poly(-2,0,0,1))).size());
        NumberFieldElement[] c=NumberFieldElement.compositum(new NumberFieldElement.Field(poly(-2,0,1)),new NumberFieldElement.Field(poly(-3,0,1)));
        assertEquals(4,c[0].field().degree()); NumberFieldElement ab=c[0].multiply(c[1]);
        assertEquals(c[0].field().constant(q(2)),c[0].multiply(c[0])); assertEquals(c[0].field().constant(q(6)),ab.multiply(ab));
        // Q(sqrt2) embeds into Q(zeta8) (x^4+1) twice; Q(sqrt3) does not
        NumberFieldElement.Field z8=new NumberFieldElement.Field(poly(1,0,0,0,1));
        assertEquals(2,NumberFieldElement.embeddings(new NumberFieldElement.Field(poly(-2,0,1)),z8).size());
        assertEquals(0,NumberFieldElement.embeddings(new NumberFieldElement.Field(poly(-3,0,1)),z8).size());
        try{ NumberFieldElement.extend(new NumberFieldElement.Field(poly(-2,0,1)),NumberFieldElement.lift(new NumberFieldElement.Field(poly(-2,0,1)),poly(-8,0,1))); fail(); }catch(MathFailure expected){}
    }
    @Test public void nativeFlowGaloisData(){
        ConcreteMathematics m=new ConcreteMathematics();
        assertEquals(BigInteger.valueOf(8),run(m,m.numberFields,"galois-group-order",poly(-2,0,0,0,1),null));
        assertEquals(BigInteger.valueOf(8),run(m,m.numberFields,"splitting-degree",poly(-2,0,0,0,1),null));
        NumberFieldElement s=(NumberFieldElement)run(m,m.numberFields,"generator",poly(-2,0,1),null);
        assertEquals(q(-1),run(m,m.numberFields,"norm",run(m,m.numberFields,"add",s,s.field().constant(q(1))),null));
        assertEquals(2,((List<?>)run(m,m.numberFields,"roots-in",s,poly(-8,0,1))).size());
        assertEquals(Arrays.asList(BigInteger.ONE,BigInteger.ONE),run(m,m.numberFields,"factor-degrees-over-field",s,poly(-2,0,1)));
    }
}
