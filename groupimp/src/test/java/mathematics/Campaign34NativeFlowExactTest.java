package mathematics;

import algebra.concrete.*;
import mathematics.geometry.LocalBRSTCohomology;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.representation.*;
import mathematics.topology.TwistedKahlerDirac;
import mathematics.foundations.Unit;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign34NativeTestSupport.*;

/** Every campaign-34 registration executes through AlgebraFlow; cross-builder chains run natively end to end. */
public class Campaign34NativeFlowExactTest {
    @Test public void everyCampaign34RegistrationExecutesThroughTheNativeFlow(){
        ConcreteMathematics m=new ConcreteMathematics(); int builders=0,ops=0;
        for(ConcreteAlgebra<?> a:m.algebras()) if(Campaign34NativeTestSupport.owns(a)){ AdvancedNativeTestSupport.exerciseBuilder(m,a); builders++; ops+=a.operations().size(); assertTrue(AdvancedNativeTestSupport.owns(a)); }
        assertEquals(8,builders); assertTrue(ops>=150);
    }
    @Test public void octonionTableToRegularBimoduleToNortonIrreducibility(){
        ConcreteMathematics m=new ConcreteMathematics(); Unit u=Unit.INSTANCE;
        SparseAlgebra o=(SparseAlgebra)run(m,m.naAlgebras,"octonions",u,null);
        assertEquals(Boolean.TRUE,run(m,m.naAlgebras,"is-alternative",o,null));
        assertEquals(Boolean.FALSE,run(m,m.naAlgebras,"is-associative",o,null));
        assertEquals(BigInteger.valueOf(168),run(m,m.naAlgebras,"nonzero-associator-count",o,null));
        assertEquals(BigInteger.valueOf(7),run(m,m.naAlgebras,"associator-span-dimension",o,null));
        NonAssociativeBimodule reg=(NonAssociativeBimodule)run(m,m.naBimodules,"regular",o,null);
        assertEquals(Boolean.TRUE,run(m,m.naBimodules,"is-bimodule-for",reg,BigInteger.ONE));
        assertEquals(Boolean.FALSE,run(m,m.naBimodules,"is-bimodule-for",reg,BigInteger.ZERO));
        assertEquals(v(1,2,12),run(m,m.naBimodules,"module-law-violation",reg,BigInteger.ZERO));
        assertEquals(BigInteger.ONE,run(m,m.naBimodules,"commutant-dimension",reg,null));
        assertEquals(BigInteger.valueOf(64),run(m,m.naBimodules,"multiplication-algebra-dimension",reg,null));
        assertEquals(BigInteger.valueOf(21),run(m,m.naBimodules,"left-multiplicativity-defect-rank",reg,null));
        assertEquals(Boolean.TRUE,run(m,m.naBimodules,"is-irreducible",reg,null));
        assertEquals(BigInteger.ONE,run(m,m.naBimodules,"endomorphism-type-code",reg,null));
        SparseAlgebra ext=(SparseAlgebra)run(m,m.naBimodules,"split-null-extension",reg,null);
        assertEquals(Boolean.TRUE,run(m,m.naAlgebras,"is-alternative",ext,null));
        assertEquals(BigInteger.valueOf(16),run(m,m.naAlgebras,"dimension",ext,null));
    }
    @Test public void octonionDerivationsGiveCompactG2AndTheE1StabiliserIsSu3(){
        ConcreteMathematics m=new ConcreteMathematics();
        MatrixLieAlgebra g2=(MatrixLieAlgebra)run(m,m.matrixLie,"compact-derivation-algebra",SparseAlgebra.octonions(),null);
        assertEquals(BigInteger.valueOf(14),run(m,m.matrixLie,"dimension",g2,null));
        assertEquals(Boolean.TRUE,run(m,m.matrixLie,"compact-certificate",g2,null));
        assertEquals(matrix(new long[][]{{14,1,1}}),run(m,m.matrixLie,"simple-ideal-summary",g2,null));
        assertEquals(new RationalMatrix(new Rational[][]{{q(0),q(1)},{Rational.of(1,2),q(7)}}),run(m,m.matrixLie,"casimir-spectrum",g2,BigInteger.ZERO));
        MatrixLieAlgebra su3=(MatrixLieAlgebra)run(m,m.matrixLie,"stabilizer",g2,unitRows(8,1));
        assertEquals(BigInteger.valueOf(8),run(m,m.matrixLie,"dimension",su3,null));
        assertEquals(new RationalMatrix(new Rational[][]{{q(0),q(2)},{Rational.of(4,9),q(6)}}),run(m,m.matrixLie,"casimir-spectrum",su3,BigInteger.ZERO));
        assertEquals(BigInteger.valueOf(6),run(m,m.matrixLie,"module-commutant-dimension",su3,null));
        // the so(3) structure constants feed the local BRST complex (ghost sector = Chevalley-Eilenberg cohomology)
        LocalBRSTCohomology c=(LocalBRSTCohomology)run(m,m.localBRST,"from-lie-algebra",so3Lie(),v(2,2));
        assertEquals(Boolean.TRUE,run(m,m.localBRST,"differentials-verified",c,null));
        assertEquals(BigInteger.ONE,run(m,m.localBRST,"chevalley-eilenberg",c,BigInteger.valueOf(3)));
        assertEquals(BigInteger.ZERO,run(m,m.localBRST,"chevalley-eilenberg",c,BigInteger.ONE));
    }
    @Test public void cliffordIdealFeedsNortonAndTwistedDiracChainRuns(){
        ConcreteMathematics m=new ConcreteMathematics();
        CliffordMinimalIdeal s=(CliffordMinimalIdeal)run(m,m.cliffordIdeals,"minimal-ideal",BigInteger.ONE,BigInteger.valueOf(3));
        assertEquals(BigInteger.valueOf(8),run(m,m.cliffordIdeals,"ideal-dimension",s,null));
        assertEquals(BigInteger.valueOf(4),run(m,m.cliffordIdeals,"endomorphism-type-code",s,null));
        NonAssociativeBimodule sm=(NonAssociativeBimodule)run(m,m.cliffordIdeals,"as-left-module",s,null);
        assertEquals(Boolean.TRUE,run(m,m.naBimodules,"is-bimodule-for",sm,BigInteger.ZERO));
        assertEquals(Boolean.TRUE,run(m,m.naBimodules,"is-irreducible",sm,null));
        assertEquals(BigInteger.valueOf(4),run(m,m.naBimodules,"commutant-dimension",sm,null));
        assertEquals(BigInteger.valueOf(4),run(m,m.naBimodules,"endomorphism-type-code",sm,null));
        for(int i=0;i<4;i++) assertEquals(s.gammas.get(i),sm.leftActions().get(1<<i));
        TwistedKahlerDirac rp2=(TwistedKahlerDirac)run(m,m.kahlerDirac,"projective-plane",Unit.INSTANCE,null);
        TwistedKahlerDirac tw=(TwistedKahlerDirac)run(m,m.kahlerDirac,"twist-by-h1-basis",rp2,BigInteger.ZERO);
        assertEquals(v(0,0,1),run(m,m.kahlerDirac,"betti-numbers",tw,null));
        assertEquals(BigInteger.ONE,run(m,m.kahlerDirac,"dirac-index",tw,null));
    }
}
