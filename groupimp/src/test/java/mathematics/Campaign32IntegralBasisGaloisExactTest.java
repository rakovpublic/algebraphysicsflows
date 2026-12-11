package mathematics;

import algebra.concrete.ConcreteMathematics;
import mathematics.structures.*;
import mathematics.calculus.Polynomial;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign32NativeTestSupport.poly;

/** G4: maximal orders/field discriminants vs closed formulas, Galois permutation groups vs resolvent classification and known groups. */
public class Campaign32IntegralBasisGaloisExactTest {
    static boolean squarefree(int d){ int a=Math.abs(d); for(int p=2;p*p<=a;p++) if(a%(p*p)==0) return false; return true; }
    static NumberFieldElement.Field field(long... c){ return new NumberFieldElement.Field(poly(c)); }
    @Test public void quadraticFieldDiscriminants(){
        for(int d=-30;d<=30;d++){ if(d==0||d==1||!squarefree(d)) continue;
            long expected=Math.floorMod(d,4)==1?d:4L*d; assertEquals("Q(sqrt "+d+")",BigInteger.valueOf(expected),NumberFieldArithmetic.fieldDiscriminant(field(-d,0,1)));
            // equation order Z[2 sqrt d]: index 2 in Z[sqrt d] (=O for d!=1 mod 4), 4 in Z[(1+sqrt d)/2]
            assertEquals(BigInteger.valueOf(Math.floorMod(d,4)==1?4:2),NumberFieldArithmetic.equationOrderIndex(field(-4L*d,0,1))); }
    }
    @Test public void cyclotomicPureCubicAndDedekindDiscriminants(){
        assertEquals(BigInteger.valueOf(-3),NumberFieldArithmetic.fieldDiscriminant(field(1,1,1)));
        assertEquals(BigInteger.valueOf(125),NumberFieldArithmetic.fieldDiscriminant(field(1,1,1,1,1)));          // 5^3
        assertEquals(BigInteger.valueOf(-16807),NumberFieldArithmetic.fieldDiscriminant(field(1,1,1,1,1,1,1)));  // -7^5
        assertEquals(BigInteger.valueOf(-108),NumberFieldArithmetic.fieldDiscriminant(field(-2,0,0,1)));        // -27*4
        assertEquals(BigInteger.valueOf(-2048),NumberFieldArithmetic.fieldDiscriminant(field(-2,0,0,0,1)));     // Q(2^(1/4))
        NumberFieldElement.Field ded=field(-8,-2,-1,1);                                                           // Dedekind's x^3-x^2-2x-8
        assertEquals(BigInteger.valueOf(-503),NumberFieldArithmetic.fieldDiscriminant(ded)); assertEquals(BigInteger.valueOf(2),NumberFieldArithmetic.equationOrderIndex(ded));
        assertEquals(BigInteger.valueOf(8),NumberFieldArithmetic.fieldDiscriminant(new NumberFieldElement.Field(new Polynomial(new Rational[]{Rational.of(-1,2),q(0),q(1)}))));
        NumberFieldElement.Field k=field(-5,0,1); NumberFieldElement t=k.generator();
        assertTrue(NumberFieldArithmetic.isIntegral(t.add(k.constant(q(1))).multiply(k.constant(Rational.of(1,2))))); // golden ratio
        assertFalse(NumberFieldArithmetic.isIntegral(t.multiply(k.constant(Rational.of(1,2)))));
    }
    @Test public void galoisPermutationGroupsAgreeWithResolventsAndTables(){
        long[][] polys={{-2,0,1},{1,-3,0,1},{-2,0,0,1},{1,1,1,1,1},{-2,0,0,0,1},{1,0,-4,0,1},{5,0,1,0,1},{3,0,1,0,1}};
        for(long[] c:polys){ Polynomial p=poly(c); assertEquals(p.toString(),NumberFieldElement.galoisOrder(NumberFieldElement.galoisGroup(p)),NumberFieldArithmetic.galoisPermutations(p).size()); }
        List<int[]> c3=NumberFieldArithmetic.galoisPermutations(poly(1,-3,0,1)); assertTrue(NumberFieldArithmetic.isCyclic(c3)); assertTrue(NumberFieldArithmetic.isTransitive(c3));
        List<int[]> d4=NumberFieldArithmetic.galoisPermutations(poly(-2,0,0,0,1)); assertEquals(8,d4.size()); assertFalse(NumberFieldArithmetic.isAbelian(d4)); assertTrue(NumberFieldArithmetic.isSolvable(d4));
        List<int[]> red=NumberFieldArithmetic.galoisPermutations(poly(-1,1,0,0,0,1)); // x^5+x-1 = (x^2-x+1)(x^3+x^2-1): C2 x S3
        assertEquals(12,red.size()); List<Integer> orb=new ArrayList<>(NumberFieldArithmetic.orbitLengths(red)); Collections.sort(orb); assertEquals(Arrays.asList(2,3),orb); assertFalse(NumberFieldArithmetic.isTransitive(red));
        List<int[]> c5=NumberFieldArithmetic.galoisPermutations(poly(1,3,-3,-4,1,1)); assertEquals(5,c5.size()); assertTrue(NumberFieldArithmetic.isCyclic(c5)); // real subfield of Q(zeta_11)
        try { NumberFieldArithmetic.galoisPermutations(poly(-2,0,0,0,0,1)); fail("F20 splitting field exceeds the factorisation bound"); } catch(MathFailure expected) {}
    }
    @Test public void operationsRunThroughAlgebraFlow(){
        ConcreteMathematics m=new ConcreteMathematics(); NumberFieldElement g=field(-7,0,1).generator();
        assertEquals(BigInteger.valueOf(28),run(m,m.numberFields,"field-discriminant",g,null));
        assertEquals(BigInteger.valueOf(6),run(m,m.numberFields,"galois-permutations",poly(-2,0,0,1),null) instanceof mathematics.linear.RationalMatrix?BigInteger.valueOf(((mathematics.linear.RationalMatrix)run(m,m.numberFields,"galois-permutations",poly(-2,0,0,1),null)).rows()):null);
        assertEquals(Boolean.TRUE,run(m,m.numberFields,"galois-is-cyclic",poly(1,1,1,1,1),null));
    }
}
