package mathematics;

import algebra.concrete.*;
import mathematics.analytic.*;
import mathematics.geometry.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign33NativeTestSupport.*;

/** Every campaign-33 registration executes through AlgebraFlow; cross-category chains run natively end to end. */
public class Campaign33NativeFlowExactTest {
    @Test public void everyCampaign33RegistrationExecutesThroughTheNativeFlow(){
        ConcreteMathematics m=new ConcreteMathematics(); int builders=0,ops=0;
        for(ConcreteAlgebra<?> a:m.algebras()) if(Campaign33NativeTestSupport.owns(a)){ AdvancedNativeTestSupport.exerciseBuilder(m,a); builders++; ops+=a.operations().size(); assertTrue(AdvancedNativeTestSupport.owns(a)); assertFalse(a.laws().isEmpty()); }
        assertEquals(11,builders); assertTrue(ops>=150);
    }
    @Test public void sphereSpinAtlasHeatCoefficientsMatchTheSpectralRoute(){
        ConcreteMathematics m=new ConcreteMathematics();
        ChartAtlas s2=(ChartAtlas)run(m,m.spinAtlases,"round-s2",mathematics.foundations.Unit.INSTANCE,null);
        assertEquals(Boolean.TRUE,run(m,m.spinAtlases,"lichnerowicz",s2,null));
        RationalVector a=(RationalVector)run(m,m.spinAtlases,"integrated-heat-coefficients",s2,null);
        assertEquals(rv(q(2),r(-1,3),r(-1,30)),a);
        SpectralAnalysis.DiagonalSpec d=(SpectralAnalysis.DiagonalSpec)run(m,m.analyticSpectra,"sphere-dirac",mathematics.foundations.Unit.INSTANCE,null);
        assertEquals(Boolean.TRUE,run(m,m.analyticSpectra,"matches-atlas-heat",d,s2));
        // a torus atlas has R=0 and is not radial: the integration route must refuse rather than guess
        ChartAtlas t2=(ChartAtlas)run(m,m.spinAtlases,"flat-torus",v(1,-1),null);
        try { run(m,m.spinAtlases,"integrated-heat-coefficients",t2,null); fail("non-radial chart integrated"); } catch(RuntimeException expected) {}
    }
    @Test public void lieAlgebraFeedsBRSTGhostsAndAffineVertexAlgebra(){
        ConcreteMathematics m=new ConcreteMathematics(); LieSuperElement sl2=sl2();
        JetBicomplex j=(JetBicomplex)run(m,m.jetBicomplexes,"from-lie-algebra",sl2,v(2,2));
        assertEquals(Boolean.TRUE,run(m,m.jetBicomplexes,"ghost-sector-is-chevalley-eilenberg",j,null));
        assertEquals(Boolean.TRUE,run(m,m.jetBicomplexes,"russian-formula",j,null));
        assertEquals(Boolean.TRUE,run(m,m.jetBicomplexes,"differentials-check",j,null));
        LambdaBracketAlgebra aff=(LambdaBracketAlgebra)run(m,m.lambdaBrackets,"affine-from-lie-algebra",sl2,q(3));
        assertEquals(Boolean.TRUE,run(m,m.lambdaBrackets,"is-lie-conformal",aff,null));
        // Killing form of sl2 in (e,f,h): K(e,f)=4, so [e_m,f_n] has central term 4*3*m
        mathematics.calculus.MultivariatePolynomial c=(mathematics.calculus.MultivariatePolynomial)run(m,m.lambdaBrackets,"mode-commutator-central",aff,v(0,1));
        assertEquals(q(12),c.evaluate(v(1,-1)));
    }
    @Test public void freeAlgebraRelationsCompleteAndAgreeWithTheBoundedQuotient(){
        ConcreteMathematics m=new ConcreteMathematics();
        NCQuotientElement x=(NCQuotientElement)run(m,m.ncAlgebras,"free-generator",BigInteger.valueOf(2),BigInteger.ZERO);
        NCQuotientElement y=(NCQuotientElement)run(m,m.ncAlgebras,"free-generator",BigInteger.valueOf(2),BigInteger.ONE);
        NCQuotientElement xyx=(NCQuotientElement)run(m,m.ncAlgebras,"multiply",(NCQuotientElement)run(m,m.ncAlgebras,"multiply",x,y),x);
        NCQuotientElement yxy=(NCQuotientElement)run(m,m.ncAlgebras,"multiply",(NCQuotientElement)run(m,m.ncAlgebras,"multiply",y,x),y);
        NCQuotientElement braid=(NCQuotientElement)run(m,m.ncAlgebras,"add",xyx,(NCQuotientElement)run(m,m.ncAlgebras,"scale",yxy,q(-1)));
        NCCompletion c=(NCCompletion)run(m,m.ncCompletions,"complete",braid,v(7,10,2000));
        assertEquals(Boolean.TRUE,run(m,m.ncCompletions,"is-budget-exhausted",c,null));
        try { run(m,m.ncCompletions,"hilbert-function",c,BigInteger.valueOf(4)); fail("Hilbert function claimed for an incomplete basis"); } catch(RuntimeException expected) {}
        NCCompletion k=(NCCompletion)run(m,m.ncCompletions,"complete",commutatorRelation(),v(50,12,1000));
        NCQuotientElement inBounded=new NCQuotientElement.Presentation(2,Collections.singletonList(commutatorRelation().normalForm())).generator(0);
        assertEquals(Boolean.TRUE,run(m,m.ncCompletions,"agrees-with-quotient-algebra",k,inBounded));
    }
    @Test public void toeplitzIndexAgreesAcrossOperatorAndKTheoryBuilders(){
        ConcreteMathematics m=new ConcreteMathematics();
        LaurentLoop u=(LaurentLoop)run(m,m.laurentLoops,"scalar-loop",loop3(),null);
        assertEquals(BigInteger.valueOf(-1),run(m,m.laurentLoops,"toeplitz-index",u,null));
        assertEquals(BigInteger.valueOf(-1),run(m,m.laurentLoops,"hardy-index-pairing",u,null));
        // the same index from the Fock representation of S in the Toeplitz builder
        assertEquals(BigInteger.valueOf(-1),run(m,m.toeplitz,"monomial-index",BigInteger.ONE,BigInteger.ZERO));
        ToeplitzAlgebra.Element t=(ToeplitzAlgebra.Element)run(m,m.toeplitz,"toeplitz-of-symbol",loop3(),null);
        assertEquals(matrix(new long[][]{{-1,0,1},{0,1,0},{1,3,0}}),run(m,m.toeplitz,"symbol",t,null)); // rows sorted by k
    }
}
