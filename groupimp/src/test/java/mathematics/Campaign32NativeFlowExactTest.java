package mathematics;

import algebra.concrete.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign32NativeTestSupport.*;

/** Every campaign-32 registration executes through AlgebraFlow; cross-builder chains run natively end to end. */
public class Campaign32NativeFlowExactTest {
    @Test public void everyCampaign32RegistrationExecutesThroughTheNativeFlow(){
        ConcreteMathematics m=new ConcreteMathematics(); int builders=0,ops=0;
        for(ConcreteAlgebra<?> a:m.algebras()) if(Campaign32NativeTestSupport.owns(a)){ AdvancedNativeTestSupport.exerciseBuilder(m,a); builders++; ops+=a.operations().size(); assertTrue(AdvancedNativeTestSupport.owns(a)); }
        assertEquals(14,builders); assertTrue(ops>=130);
    }
    @Test public void nativeChainLieSuperalgebraToCEToCohomology(){
        ConcreteMathematics m=new ConcreteMathematics();
        LieSuperElement gl21=(LieSuperElement)run(m,m.lieSuperalgebras,"gl",v(2,1),null);
        assertEquals(9,gl21.structure().dimension());
        SemiFreeDGA ce=(SemiFreeDGA)run(m,m.lieSuperalgebras,"chevalley-eilenberg",gl21,null);
        assertEquals(BigInteger.ONE,run(m,m.semiFreeDGAs,"cohomology-dimension",ce,v(1,1)));
        SemiFreeDGA c0=(SemiFreeDGA)run(m,m.semiFreeDGAs,"generator",ce,BigInteger.valueOf(1));
        SemiFreeDGA dc=(SemiFreeDGA)run(m,m.semiFreeDGAs,"differential",c0,null);
        assertEquals(Boolean.TRUE,run(m,m.semiFreeDGAs,"is-cocycle",dc,null));
        assertEquals(Boolean.TRUE,run(m,m.semiFreeDGAs,"is-coboundary",dc,null));
        SemiFreeDGA p=(SemiFreeDGA)run(m,m.semiFreeDGAs,"primitive",dc,null);
        assertEquals(dc,p.differential());
    }
    @Test public void nativeChainSuperMatricesToRepresentationsAndIntertwiners(){
        ConcreteMathematics m=new ConcreteMathematics();
        LieSuperElement sl11=(LieSuperElement)run(m,m.lieSuperalgebras,"from-supermatrix-pair",odd(0,1),odd(1,0));
        assertEquals(3,sl11.structure().dimension()); // span{E01,E10,E00+E11}
        assertEquals(Boolean.TRUE,run(m,m.lieSuperalgebras,"nilpotent",sl11,null));
        SuperRepresentation v=(SuperRepresentation)run(m,m.superRepresentations,"defining-gl",v(1,1),null);
        SuperRepresentation vv=(SuperRepresentation)run(m,m.superRepresentations,"tensor",v,v);
        @SuppressWarnings("unchecked") List<Object> even=(List<Object>)run(m,m.superRepresentations,"even-intertwiners",vv,vv);
        assertEquals(2,even.size());
        assertEquals(Rational.ZERO,run(m,m.superRepresentations,"superdimension",vv,null));
    }
    @Test public void nativeChainGroupAndSweedlerIntoGenericHopf(){
        ConcreteMathematics m=new ConcreteMathematics();
        FiniteHopfElement h=(FiniteHopfElement)run(m,m.finiteHopf,"from-sweedler",SweedlerHopfElement.basis(2),null);
        assertEquals(Boolean.FALSE,run(m,m.finiteHopf,"semisimple",h,null));
        assertEquals(BigInteger.valueOf(4),run(m,m.finiteHopf,"antipode-order",h,null));
        FiniteHopfElement g=(FiniteHopfElement)run(m,m.finiteHopf,"from-group-hopf",cyclic(3),null);
        assertEquals(Boolean.TRUE,run(m,m.finiteHopf,"semisimple",g,null));
        FiniteHopfElement id=(FiniteHopfElement)run(m,m.finiteHopf,"identity-map",h,null);
        assertEquals(Boolean.TRUE,run(m,m.finiteHopf,"is-morphism",id,null));
    }
    @Test public void nativeChainKoszulTateAndBV(){
        ConcreteMathematics m=new ConcreteMathematics(); SuperPolynomial.Signature s=bv();
        SuperPolynomial S=g(s,1).multiply(g(s,2));
        assertEquals(Boolean.TRUE,run(m,m.superPolynomials,"classical-master-equation",S,null));
        SemiFreeDGA brst=(SemiFreeDGA)run(m,m.semiFreeDGAs,"from-master-action",S,null);
        // s x = (S,x) = +-c, so x is not a cocycle and c is.
        assertEquals(Boolean.FALSE,run(m,m.semiFreeDGAs,"is-cocycle",brst.generator(0),null));
        assertEquals(Boolean.TRUE,run(m,m.semiFreeDGAs,"is-cocycle",brst.generator(2),null));
        assertEquals(BigInteger.ZERO,run(m,m.semiFreeDGAs,"cohomology-dimension",brst,v(0,1)));
    }
    @Test public void invalidInputsAreRejectedThroughTheFlow(){
        ConcreteMathematics m=new ConcreteMathematics();
        try{ run(m,m.lieSuperalgebras,"from-structure",v(0,0),new RationalTensor(new int[]{2,2,2},q(0),q(0),q(0),q(0),q(1),q(0),q(0),q(0))); fail(); }catch(Throwable expected){ }
        try{ run(m,m.lieSuperalgebras,"chevalley-eilenberg-exterior",identity11(),null); fail(); }catch(Throwable expected){ }
        try{ run(m,m.finiteHopf,"with-antipode",h4().withoutAntipode().basis(0),RationalMatrix.identity(4)); fail(); }catch(Throwable expected){ }
    }
}
