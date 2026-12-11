package mathematics;

import mathematics.structures.*;
import mathematics.calculus.Polynomial;
import mathematics.analytic.MathStatus;
import mathematics.numbers.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign33NativeTestSupport.*;

/** E1/G4: budgeted NC completion with honest status; quintic Galois groups by two routes, including the corrected F20 case x^5-2. */
public class Campaign33NCGaloisExactTest {
    static Map<List<Integer>,Rational> rel(Object... a){ Map<List<Integer>,Rational> m=new HashMap<>(); for(int i=0;i<a.length;i+=2) m.merge(word((String)a[i+1]),q((Integer)a[i]),Rational::add); return m; }
    static List<Integer> word(String s){ List<Integer> w=new ArrayList<>(); for(char ch:s.toCharArray()) w.add(ch-'0'); return w; }
    @Test public void completedAlgebrasHaveTheRightHilbertSeries(){
        NCCompletion k=polynomialRing(); assertEquals(NCCompletion.Status.COMPLETE_WITH_CERTIFICATE,k.status());
        assertEquals(Arrays.asList(1,2,3,4,5,6),k.hilbertFunction(5)); assertTrue(k.anickEulerCheck(3,6));
        NCCompletion ext=NCCompletion.start(2,Arrays.asList(rel(1,"00"),rel(1,"11"),rel(1,"10",1,"01")),null,50,12,1000);
        assertEquals(NCCompletion.Status.COMPLETE_WITH_CERTIFICATE,ext.status()); assertTrue(ext.finiteNormalWords()); assertEquals(Arrays.asList(1,2,1,0,0),ext.hilbertFunction(4));
        // U(sl2): PBW gives dim of the length filtration pieces binom(d+2,2)
        NCCompletion u=NCCompletion.start(3,Arrays.asList(rel(1,"20",-1,"02",-2,"0"),rel(1,"21",-1,"12",2,"1"),rel(1,"01",-1,"10",-1,"2")),null,50,12,1000);
        assertEquals(NCCompletion.Status.COMPLETE_WITH_CERTIFICATE,u.status()); assertEquals(Arrays.asList(1,3,6,10,15),u.hilbertFunction(4));
    }
    @Test public void budgetsAndInvalidPresentationsAreReportedHonestly(){
        NCCompletion b=NCCompletion.start(2,Collections.singletonList(rel(1,"010",-1,"101")),null,7,10,2000);
        assertEquals(NCCompletion.Status.INCOMPLETE_BUDGET,b.status()); assertFalse(b.unresolvedPairs().isEmpty());
        NCCompletion more=b.resume(4,12,5000); assertTrue(more.leadingWords().size()>=b.leadingWords().size());
        assertNotEquals(NCCompletion.Status.COMPLETE_WITH_CERTIFICATE,b.status());
        NCCompletion bad=NCCompletion.start(2,Arrays.asList(rel(1,"01",-1,"10",-1,""),rel(1,"0")),null,50,12,1000);
        assertEquals(NCCompletion.Status.INVALID_PRESENTATION,bad.status()); assertNotNull(bad.invalidReason());
        assertEquals(NCCompletion.Status.UNRESOLVED_CRITICAL_PAIR,NCCompletion.verifyCandidate(2,Collections.singletonList(rel(1,"010",-1,"101")),null)[0]);
        // the bounded Campaign-32 quotient agrees where both complete
        NCQuotientElement.Presentation p=new NCQuotientElement.Presentation(2,Collections.singletonList(rel(1,"10",-1,"01")));
        assertEquals(p.hilbertFunction(8),polynomialRing().hilbertFunction(8));
    }
    @Test public void quinticGaloisGroupsByTwoRoutes(){
        Object[][] cases={{poly(-2,0,0,0,0,1),"F20",20,"50000"},{poly(-1,-1,0,0,0,1),"S5",120,"2869"},{poly(16,20,0,0,0,1),"A5",60,"1024000000"},{poly(12,-5,0,0,0,1),"D5",10,"64000000"},{cyclicQuintic(),"C5",5,null}};
        for(Object[] c:cases) { GaloisResolvents.QuinticGalois g=GaloisResolvents.quintic((Polynomial)c[0]); assertEquals(c[1],g.group); assertEquals(c[2],g.order);
            // discriminant oracle for x^5 + a x + b: 5^5 b^4 + 4^4 a^5
            if(c[3]!=null) assertEquals(new Rational(new java.math.BigInteger((String)c[3]),java.math.BigInteger.ONE),g.discriminant);
            for(String t:g.cycleTypes.keySet()) assertNotNull(t); }
        GaloisResolvents.SplittingField sf=GaloisResolvents.splittingField(poly(-2,0,0,0,0,1));
        assertTrue(sf.complete()); assertEquals(20,sf.permutations.size()); assertEquals(20,sf.field.degree());
        assertEquals(MathStatus.EXACT_EVALUATED,GaloisResolvents.quintic(poly(-2,0,0,0,0,1)).evidence.status());
        assertEquals(6,GaloisResolvents.thetaOrbitSize());
    }
}
