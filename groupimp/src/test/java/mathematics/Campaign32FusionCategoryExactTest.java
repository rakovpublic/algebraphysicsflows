package mathematics;

import algebra.concrete.ConcreteMathematics;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign32NativeTestSupport.*;

/** G9: fusion categories with exact pentagon/hexagon verification over number fields, checked against closed-form invariants. */
public class Campaign32FusionCategoryExactTest {
    @Test public void fibonacciAndIsingInvariantsMatchClosedForms(){
        FusionCategoryElement.Structure fib=FusionCategoryElement.fibonacci(); NumberFieldElement.Field k=fib.field(); NumberFieldElement z=k.generator();
        NumberFieldElement phi=fib.dimensions()[1]; assertEquals(phi.multiply(phi),phi.add(k.constant(q(1)))); // phi^2=phi+1
        assertEquals(z.pow(2),fib.twists()[1]); // theta_tau = e^{4 pi i/5}
        assertEquals(phi.add(k.constant(q(2))),fib.globalDimension());
        assertTrue(fib.modular()); assertTrue(fib.verlinde());
        FusionCategoryElement.Structure is=FusionCategoryElement.ising(); NumberFieldElement w=is.field().generator();
        assertEquals(is.field().constant(q(2)),is.dimensions()[1].multiply(is.dimensions()[1]));
        assertEquals(w,is.twists()[1]); assertEquals(is.field().constant(q(-1)),is.twists()[2]); // theta_sigma = e^{2 pi i/16}
        assertEquals(is.field().constant(q(4)),is.globalDimension()); assertTrue(is.verlinde());
        // Grothendieck ring: tau x tau = 1 + tau, sigma x sigma = 1 + psi
        FusionCategoryElement t=fib.simple(1); assertEquals(fib.simple(0).add(t),t.multiply(t));
        FusionCategoryElement s=is.simple(1); assertEquals(is.simple(0).add(is.simple(2)),s.multiply(s));
        assertEquals(phi.add(k.constant(q(1))),t.multiply(t).dimension());
    }
    @Test public void corruptedDataIsRejected(){
        FusionCategoryElement.Structure fib=FusionCategoryElement.fibonacci();
        Map<Long,NumberFieldElement> bad=new HashMap<>(fib.fSymbols()); long key=((((1L*2+1)*2+1)*2+1)*2+0)*2+1; bad.put(key,fib.field().constant(q(2)));
        try{ new FusionCategoryElement.Structure(fib.fusionRules(),fib.field(),bad,null); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("Pentagon")); }
        Map<Long,NumberFieldElement> badR=new HashMap<>(fib.rSymbols()); badR.put(1L*4+1*2+1,fib.field().generator());
        try{ new FusionCategoryElement.Structure(fib.fusionRules(),fib.field(),fib.fSymbols(),badR); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("Hexagon")); }
        int[][][] nonassoc={{{1,0},{0,1}},{{0,1},{0,0}}};
        try{ new FusionCategoryElement.Structure(nonassoc,null,null,null); fail(); }catch(MathFailure expected){}
    }
    @Test public void gaugeInvarianceIsCheckedNotAssumed(){
        FusionCategoryElement.Structure fib=FusionCategoryElement.fibonacci();
        Map<Long,NumberFieldElement> u=FusionCategoryElement.symbolsFromTensor(fib,fib.field(),gaugeTensor(fib),3);
        FusionCategoryElement.Structure g=fib.gauge(u); assertNotEquals(fib.fSymbols(),g.fSymbols());
        assertEquals(fib.globalDimension(),g.globalDimension()); assertArrayEquals(fib.twists(),g.twists());
        assertEquals(fib.pentagon(),g.pentagon()); assertTrue(g.verlinde());
    }
    @Test public void pointedAndTambaraYamagamiFamilies(){
        for(int n=1;n<=5;n++) for(int kk=0;kk<n;kk++){ FusionCategoryElement.Structure s=FusionCategoryElement.pointed(n,kk,null);
            assertEquals(s.field().constant(q(n)),s.globalDimension()); for(int a=0;a<n;a++) assertEquals(s.field().constant(q(1)),s.normSquared(a)); }
        // bicharacter braiding zeta^{ab} on Z_n: modular iff n odd (S_ab = zeta^{-2ab})
        for(int n=2;n<=5;n++) assertEquals(n%2==1,FusionCategoryElement.pointed(n,0,1).modular());
        for(int n=2;n<=5;n++) for(int sg:new int[]{1,-1}){ FusionCategoryElement.Structure ty=FusionCategoryElement.tambaraYamagami(n,sg);
            assertEquals(ty.field().constant(q(2*n)),ty.globalDimension());
            assertEquals(ty.field().constant(q(n)),ty.normSquared(n)); }
        assertEquals(4,FusionCategoryElement.tambaraYamagami(3,1).field().degree()); // Q(zeta_3, sqrt 3) via the exact compositum
        assertEquals(4,FusionCategoryElement.tambaraYamagami(5,1).field().degree()); // sqrt 5 already in Q(zeta_5)
    }
    @Test public void nativeFlowRoundTrip(){
        ConcreteMathematics m=new ConcreteMathematics();
        FusionCategoryElement fib=(FusionCategoryElement)run(m,m.fusionCategories,"fibonacci",mathematics.foundations.Unit.INSTANCE,null);
        RationalTensor N=(RationalTensor)run(m,m.fusionCategories,"fusion-tensor",fib,null);
        Object ring=run(m,m.fusionCategories,"fusion-ring",N,null);
        Object ringK=run(m,m.fusionCategories,"with-field",ring,run(m,m.fusionCategories,"coefficient-field-modulus",fib,null));
        Object withF=run(m,m.fusionCategories,"with-F",ringK,run(m,m.fusionCategories,"f-symbol-tensor",fib,null));
        Object withR=run(m,m.fusionCategories,"with-R",withF,run(m,m.fusionCategories,"r-symbol-tensor",fib,null));
        assertEquals(Boolean.TRUE,run(m,m.fusionCategories,"verlinde-holds",withR,null));
        assertEquals(Boolean.FALSE,run(m,m.fusionCategories,"is-braided",run(m,m.fusionCategories,"tambara-yamagami",BigInteger.valueOf(3),BigInteger.ONE),null));
        NumberFieldElement d=(NumberFieldElement)run(m,m.fusionCategories,"global-dimension",withR,null);
        assertEquals(BigInteger.valueOf(4),run(m,m.numberFields,"field-degree",d,null));
    }
}
