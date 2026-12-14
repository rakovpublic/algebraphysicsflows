package mathematics;

import algebra.concrete.ConcreteMathematics;
import mathematics.analytic.NumberFieldMatrix;
import mathematics.analytic.NumberFieldSpectralCertificate;
import mathematics.core.MathFailure;
import mathematics.geometry.LocalBRSTCohomology;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.*;
import mathematics.structures.ExactScalarExtension;
import mathematics.structures.NumberFieldElement;
import mathematics.structures.RootSystem;
import org.junit.Test;

import java.math.BigInteger;
import java.util.*;

import static mathematics.AdvancedNativeTestSupport.*;
import static org.junit.Assert.*;

/**
 * Session 58 (T1391-T1401, T1416-T1419): generic exact capabilities and adversarial inputs, independent of the CDT carrier. Known closed-form values only
 * (su(2) Chevalley-Eilenberg (1,0,0,1), so(3) invariants 1,0,1,0,1, A2 3 x 3 = 6 + 3bar, Connes' KO sign table), plus the registered AlgebraFlow route.
 */
public class Session58CapabilityExactTest {
    static final Rational ONE=Rational.ONE, ZERO=Rational.ZERO;
    static Rational r(long a,long b){return Rational.of(a,b);}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(MathFailure e) { assertNotNull(e.getMessage()); } }
    static NumberFieldMatrix nf(NumberFieldElement.Field k,long[][] a){return NumberFieldMatrix.of(k,matrix(a));}
    static final long[][] SX={{0,1},{1,0}},SZ={{1,0},{0,-1}},ID={{1,0},{0,1}},JJ={{0,-1},{1,0}};

    @Test public void t1391ScalarExtensionsAreCanonicalAndNeverImplicit(){
        assertEquals(BigInteger.valueOf(-3),ExactScalarExtension.squareClass(Rational.of(-12)));
        assertEquals(BigInteger.valueOf(3),ExactScalarExtension.squareClass(r(27,4)));
        assertEquals(1,ExactScalarExtension.quadraticField(Rational.of(9)).degree());
        NumberFieldElement d=ExactScalarExtension.sqrt(Rational.of(12)); NumberFieldElement.Field L=d.field();
        assertEquals(2,L.degree()); assertEquals(L.constant(Rational.of(12)),d.multiply(d));
        assertTrue(ExactScalarExtension.containsSqrt(L,Rational.of(3))); assertFalse(ExactScalarExtension.containsSqrt(L,Rational.of(2))); assertFalse(ExactScalarExtension.containsSqrt(L,Rational.of(-1)));
        assertTrue(ExactScalarExtension.sqrtIn(L,Rational.of(-3)).isEmpty());
        NumberFieldElement s2=ExactScalarExtension.sqrt(Rational.of(2));
        assertFalse(ExactScalarExtension.compatible(d,s2));
        assertEquals(2,ExactScalarExtension.embeddings(s2.field(),s2.field()).size()); assertEquals(0,ExactScalarExtension.embeddings(s2.field(),L).size());
        rejects(() -> ExactScalarExtension.embed(s2,L.generator()));                      // sqrt3 is not a root of x^2 - 2
        Rational[] c=ExactScalarExtension.certificate(d); assertEquals(Rational.of(2),c[0]); assertEquals(Rational.of(-12),c[1]); assertEquals(ZERO,c[2]); assertEquals(Rational.of(-12),c[4]);
    }

    @Test public void t1393NumberFieldLinearAlgebraIsFieldChecked(){
        NumberFieldElement.Field K=ExactScalarExtension.quadraticField(Rational.of(2)), L=ExactScalarExtension.quadraticField(Rational.of(3));
        NumberFieldMatrix a=nf(K,ID).plus(nf(K,SX).scale(K.generator()));                     // [[1, s2], [s2, 1]]
        assertEquals(K.constant(Rational.of(-1)),a.determinant());
        assertEquals(NumberFieldMatrix.identity(K,2),a.times(a.inverse()));
        rejects(() -> nf(K,ID).plus(nf(L,ID)));                                                   // different fields: no coercion
        rejects(() -> nf(K,ID).times(nf(L,ID)));
        rejects(() -> nf(K,new long[][]{{1,1},{1,1}}).inverse());                                // singular
        assertEquals(1,nf(K,new long[][]{{1,1},{1,1}}).kernelDimension());
        assertFalse(a.isRational()); rejects(() -> a.toRational());
        assertEquals(nf(K,ID).plus(nf(K,SX).scale(K.generator().negate())),a.conjugate(K.generator().negate()));
        // intertwiners: J ~ J over Q (dim 2 = dim_Q End_J), J vs 2J: eigenvalues +-i vs +-2i: zero over Q(sqrt2)
        assertEquals(2,NumberFieldMatrix.intertwinerDimension(Collections.singletonList(nf(K,JJ)),Collections.singletonList(nf(K,JJ))));
        assertEquals(0,NumberFieldMatrix.intertwinerDimension(Collections.singletonList(nf(K,JJ)),Collections.singletonList(nf(K,JJ).scale(K.constant(Rational.of(2))))));
        // over Q(i) the commutant of J is still 2-dimensional over K; restriction of scalars doubles dimensions
        NumberFieldElement.Field Qi=ExactScalarExtension.quadraticField(Rational.of(-1));
        assertEquals(2,NumberFieldMatrix.intertwinerDimension(Collections.singletonList(nf(Qi,JJ)),Collections.singletonList(nf(Qi,JJ))));
        assertEquals(4,a.restrictionOfScalars().rows());
        rejects(() -> NumberFieldMatrix.intertwinerDimension(Collections.singletonList(nf(K,JJ)),Collections.singletonList(nf(L,JJ))));
    }

    @Test public void t1399CliffordAndKOSignsAreExact(){
        NumberFieldElement.Field Qi=ExactScalarExtension.quadraticField(Rational.of(-1));
        RationalMatrix c=NumberFieldSpectralCertificate.clifford(Arrays.asList(nf(Qi,SX),nf(Qi,SZ)),matrix(new long[][]{{1,0},{0,1}}));
        assertEquals(Rational.of(2),c.get(0,0)); assertEquals(Rational.of(2),c.get(0,1)); assertEquals(ONE,c.get(0,2)); assertEquals(ZERO,c.get(0,3)); assertEquals(ONE,c.get(0,4)); assertEquals(ONE,c.get(0,7));
        RationalMatrix bad=NumberFieldSpectralCertificate.clifford(Arrays.asList(nf(Qi,SX),nf(Qi,ID)),matrix(new long[][]{{1,0},{0,1}}));
        assertEquals(ZERO,bad.get(0,2));
        List<NumberFieldMatrix> alg=Collections.singletonList(NumberFieldMatrix.identity(Qi,2));
        RationalMatrix t=NumberFieldSpectralCertificate.triple(nf(Qi,SX),nf(Qi,SZ),nf(Qi,ID),null,alg);
        for(int j=2;j<8;j++) assertEquals("triple col "+j,ONE,t.get(0,j));
        assertEquals(ZERO,NumberFieldSpectralCertificate.triple(nf(Qi,SX),nf(Qi,SX),nf(Qi,ID),null,alg).get(0,5)); // Gamma = D does not anticommute
        NumberFieldElement conj=Qi.generator().negate();                                            // complex conjugation: antiunitary J = K
        RationalMatrix j0=NumberFieldSpectralCertificate.realStructure(0,nf(Qi,ID),conj,nf(Qi,SX),nf(Qi,SZ),nf(Qi,ID),alg);
        for(int j=1;j<8;j++) assertEquals("KO0 col "+j,ONE,j0.get(0,j)); assertEquals(ONE,j0.get(1,7));
        RationalMatrix j6=NumberFieldSpectralCertificate.realStructure(6,nf(Qi,ID),conj,nf(Qi,SX),nf(Qi,SZ),nf(Qi,ID),alg);
        assertEquals(ZERO,j6.get(1,7)); assertEquals(ZERO,j6.get(0,5));                         // epsilon'' = -1 required at KO 6
        rejects(() -> NumberFieldSpectralCertificate.realStructure(3,nf(Qi,ID),conj,nf(Qi,SX),nf(Qi,SZ),nf(Qi,ID),alg)); // odd KO with a grading
        rejects(() -> NumberFieldSpectralCertificate.realStructure(0,nf(Qi,ID),Qi.constant(Rational.of(2)),nf(Qi,SX),nf(Qi,SZ),nf(Qi,ID),alg)); // not an automorphism
    }

    @Test public void t1398RepresentationsInvariantsAndCohomology(){
        MatrixLieAlgebra so3=Campaign34NativeTestSupport.so3Lie(); List<RationalMatrix> g=Campaign34NativeTestSupport.so3();
        assertTrue(so3.isRepresentation(g));
        List<RationalMatrix> notRep=new ArrayList<>(g); notRep.set(2,RationalMatrix.identity(3)); assertFalse(so3.isRepresentation(notRep));
        assertEquals(1,so3.intertwiners(g).size()); assertEquals(1,so3.invariantBilinearForms(true).size());
        assertArrayEquals(new int[]{1,0,1,0,1},PolynomialLieInvariants.hilbert(so3,4));
        List<Rational[]> st=PolynomialLieInvariants.stabilizerAt(so3,new Rational[]{ONE,ZERO,ZERO});     // [dim L, orbit dim, stabiliser dim] + 1 vector
        assertEquals(2,st.size()); assertEquals(Rational.of(3),st.get(0)[0]); assertEquals(Rational.of(2),st.get(0)[1]); assertEquals(ONE,st.get(0)[2]);
        List<Rational[]> iso=so3.isotypicDecomposition(); assertEquals(1,iso.size()); assertEquals(Rational.of(3),iso.get(0)[0]);
        ExactGradedComplex ce=ExactGradedComplex.chevalleyEilenberg(ExactGradedComplex.structure(so3),3); assertEquals(0,ce.squareDefects());
        int[] b=new int[4]; for(int[] row:ce.cohomology()) b[row[0]]=row[5]; assertArrayEquals(new int[]{1,0,0,1},b);
        assertEquals(0,ExactGradedComplex.jacobiDefects(ExactGradedComplex.structure(so3)));
        assertTrue(ExactGradedComplex.fromTotal(matrix(new long[][]{{0,0,0},{1,0,0},{0,1,0}}),0,new int[]{1,1,1}).squareDefects()>0); // d^2 != 0 detected
    }

    @Test public void t1395WeightsAndCharacters(){
        RootSystem a2=new RootSystem("A",2);
        Map<List<Integer>,Integer> three=a2.character(new int[]{1,0}), prod=RootSystem.characterProduct(three,three), dec=a2.decompose(prod);
        assertEquals(2,dec.size()); assertEquals(Integer.valueOf(1),dec.get(Arrays.asList(2,0))); assertEquals(Integer.valueOf(1),dec.get(Arrays.asList(0,1)));
        assertEquals(2,a2.weightMultiplicity(new int[]{1,1},new int[]{0,0}));
        assertArrayEquals(new int[]{1,0,1},a2.dominantConjugate(new int[]{-1,1}));                   // labels + reducing word length
        assertEquals(3,a2.congruence(new int[]{1,0})[0]); assertEquals(3,a2.congruence(new int[]{1,0})[1]);   // |P/Q| = 3, the fundamental weight has order 3
        assertEquals(1,a2.congruence(new int[]{1,1})[1]); assertEquals(1,a2.congruence(new int[]{3,0})[1]);   // adjoint and (3,0) lie in the root lattice
    }

    @Test public void t1417AntifieldBVComplexOfSu2(){
        Rational[][] k={{ONE,ZERO,ZERO},{ZERO,ONE,ZERO},{ZERO,ZERO,ONE}};
        LocalBRSTCohomology c=new LocalBRSTCohomology(2,LocalBRSTCohomology.su2(),4,k);
        assertTrue(c.antifields());
        int[] chk=c.bvDifferentialChecks(); assertEquals(83,chk[0]); assertEquals(0,chk[1]);
        int[] cme=c.classicalMasterEquation(); assertEquals(18,cme[0]); assertEquals(0,cme[1]);
        assertTrue(c.masterActionGeneratesFieldTransformations().isEmpty());
        LocalBRSTCohomology.Sector s=c.relativeCohomology(1,2,0,new int[2]); assertEquals(1,s.cohomology());
        assertEquals(1,c.relativeRepresentatives(1,2,0,new int[2]).size());
        Rational[][] bad={{ONE,ZERO,ZERO},{ZERO,Rational.of(2),ZERO},{ZERO,ZERO,ONE}};                 // not ad-invariant
        rejects(() -> new LocalBRSTCohomology(2,LocalBRSTCohomology.su2(),4,bad));
        LocalBRSTCohomology u1=new LocalBRSTCohomology(2,LocalBRSTCohomology.abelian(1),4,new Rational[][]{{ONE}});
        assertEquals(0,u1.bvDifferentialChecks()[1]); assertEquals(0,u1.classicalMasterEquation()[1]); assertEquals(1,u1.relativeCohomology(1,2,0,new int[2]).cohomology());
    }

    @Test public void t1419IndexCharactersAreSupertracesAndAdditive(){
        RationalMatrix D=matrix(new long[][]{{0,0,1,0},{0,0,0,0},{1,0,0,0},{0,0,0,0}}), G=matrix(new long[][]{{1,0,0,0},{0,1,0,0},{0,0,-1,0},{0,0,0,-1}});
        RationalMatrix gI=RationalMatrix.identity(4), sw=matrix(new long[][]{{-1,0,0,0},{0,1,0,0},{0,0,-1,0},{0,0,0,1}});
        RationalMatrix c=EquivariantFiniteIndex.chiralIndexCertificate(D,G,Arrays.asList(gI,sw));
        assertEquals(ZERO,c.get(0,4)); assertEquals(ONE,c.get(0,5)); assertEquals(ONE,c.get(0,6)); assertEquals(ONE,c.get(1,3)); assertEquals(ONE,c.get(2,3));
        RationalMatrix G3=matrix(new long[][]{{1,0,0},{0,1,0},{0,0,-1}}), D3=matrix(new long[][]{{0,0,1},{0,0,0},{1,0,0}});
        assertEquals(ONE,EquivariantFiniteIndex.chiralIndexCertificate(D3,G3,Collections.singletonList(RationalMatrix.identity(3))).get(0,4)); // index = 2 - 1
        rejects(() -> EquivariantFiniteIndex.chiralIndexCertificate(G,G,Collections.singletonList(gI)).get(0,0));    // not odd
    }

    @Test public void t1391RegisteredThroughAlgebraFlow(){
        ConcreteMathematics m=new ConcreteMathematics();
        assertTrue(m.operations().containsKey("NumberFieldMatrix(K).intertwiner-dimension")||m.operations().keySet().stream().anyMatch(s->s.endsWith("intertwiner-dimension")));
        Object v=run(m,m.numberFields,"square-class",Rational.of(-12),null); assertEquals(BigInteger.valueOf(-3),v);
        Object d=run(m,m.numberFieldMatrices,"determinant",Session58NativeTestSupport.sample(),null); assertEquals(Session58NativeTestSupport.k().constant(ONE),d);
        Object b=run(m,m.matrixLie,"chevalley-eilenberg-betti",Campaign34NativeTestSupport.so3Lie(),null); assertEquals(v(1,0,0,1),b);
    }
}
