package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.AdvancedNativeTestSupport;
import mathematics.core.MathFailure;
import mathematics.foundations.Unit;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.representation.FiniteDiracModuli;
import mathematics.representation.NonAssociativeBimodule;
import mathematics.representation.SparseAlgebra;
import org.junit.Test;

import java.math.BigInteger;

import static org.junit.Assert.*;

/** Session 41 (T935+): polarised native doubling of the literal T911 carrier, multi-factor unordered doubles (T936) and the
 * regular Dixon bimodule (T938), all through the registered typed flows. Polarisation is an explicit axiom; the swap grading
 * of T936 is supplied; nothing here is a physical selection. */
public class Task935PlusSession41Test {
    static RationalVector v(long... a){Rational[] r=new Rational[a.length];for(int i=0;i<a.length;i++)r[i]=Rational.of(a[i]);return new RationalVector(r);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void row(RationalMatrix c,int r,long... values){
        for(int j=0;j<values.length;j++) if(!c.get(r,j).equals(Rational.of(values[j]))) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c));
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int i=0;i<c.rows();i++){b.append('\n'); for(int j=0;j<Math.min(c.columns(),16);j++) b.append(c.get(i,j)).append(' ');} return b.toString();}

    @Test public void polarisedKo6ModuliAndGaugeInvariantLineForAllOrientations(){
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) for(int s:new int[]{-1,1}){
            RationalMatrix c=get(DAOModuleFlow.polarisedDoublingCertificate(m,v(eps,s,6)));
            row(c,0,6,1,-1,1,1,66,1,1);                 // KO-6 signs, Gamma even, order zero for pi~, 66 violations for pi_C, lemma, Gamma noncentral
            row(c,1,1056,512,544,32,512,1,512,544);      // S, S^+, S^-, touching, forbidden, family verified, forbidden rank, moduli = 544
            row(c,2,2,1,1,1,eps,s,196);                  // gauge-invariant dim 2 on the singlet edge, residual U(1) rotates it
            row(c,3,1,2,1,14,1);
        }
    }

    @Test public void polarisedOtherEvenKoCandidatesHaveNoGaugeInvariantDirac(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix k0=get(DAOModuleFlow.polarisedDoublingCertificate(m,v(1,1,0)));
        row(k0,0,0,1,1,1,1,66,1,1); row(k0,1,1024,512,512,32,480,1,480,544); row(k0,2,0,1,1,1);
        RationalMatrix k2=get(DAOModuleFlow.polarisedDoublingCertificate(m,v(1,1,2)));
        row(k2,0,2,-1,-1,1,1,66,1,1); row(k2,1,992,512,480,30,450,1,450,542); row(k2,2,0,1,1,1);
        RationalMatrix k4=get(DAOModuleFlow.polarisedDoublingCertificate(m,v(1,1,4)));
        row(k4,0,4,-1,1,1,1,66,1,1); row(k4,1,1024,512,512,32,480,1,480,544); row(k4,2,0,1,1,1);
    }

    @Test public void majoranaDiracIsSymmetricSingletAndSquaresToAProjectorMultiple(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix d=get(DAOModuleFlow.polarisedMajoranaDirac(m,v(1,1)));
        assertEquals(128,d.rows()); assertEquals(d,d.transpose()); assertFalse(d.isZero());
        RationalMatrix d2=d.multiply(d),d3=d2.multiply(d);
        Rational lambda=d2.multiply(d2).trace().divide(d2.trace());
        assertEquals(d.scale(lambda),d3);                            // a single nonzero |eigenvalue|: D^2 = lambda * (projector)
        assertEquals(Rational.of(4),d2.multiply(d2).trace().divide(lambda.multiply(lambda))); // rank of D^2 is 4 real = 2 complex lines
    }

    @Test public void polarisedInputsAreValidated(){
        for(long[] bad:new long[][]{{1,1},{2,1,6},{1,1,3},{1,1,8}}){
            try { mathematics.topology.FiniteAlgebraFieldAction.polarisedDoublingCertificate(v(bad)); fail("accepted "+java.util.Arrays.toString(bad)); }
            catch(MathFailure expected) { }
        }
    }

    @Test public void multiFactorUnorderedDoubleClassification(){
        ConcreteMathematics m=new ConcreteMathematics();
        long[][][] cases={
            {{1},{1,2,0,0,1,1,1,1},{-1,-1,4,3,1,0,0,1}},
            {{2},{1,8,6,6,1,1,1,1},{-1,-1,4,3,1,6,2,1}},
            {{1,1},{2,4,0,0,1,1,1,1},{-1,-1,8,6,2,0,0,1}},
            {{1,2},{2,10,6,6,1,1,1,1},{-1,-1,8,6,2,6,2,1}},
            {{2,2},{2,16,12,12,1,1,1,1},{-1,-1,8,6,2,12,4,1}},
            {{1,1,2},{3,12,6,6,1,1,1,1},{-1,-1,12,9,3,6,2,1}}};
        for(long[][] c:cases){
            RationalMatrix r=get(DAOModuleFlow.unorderedDoubleMultiFactorDirac(m,v(c[0])));
            row(r,0,c[1]); row(r,1,c[2]);
        }
        for(int[] bad:new int[][]{{},{0},{5},{1,1,1,1,1},{4,4}}){
            try { FiniteDiracModuli.unorderedDoubleMultiFactor(bad); fail("accepted "+java.util.Arrays.toString(bad)); } catch(MathFailure expected) { }
        }
    }

    @Test public void regularDixonBimoduleCommutantIsTwoByTwoIndependentMethods(){
        ConcreteMathematics m=new ConcreteMathematics();
        SparseAlgebra dx=(SparseAlgebra)AdvancedNativeTestSupport.run(m,m.naAlgebras,"dixon",Unit.INSTANCE,null);
        NonAssociativeBimodule reg=(NonAssociativeBimodule)AdvancedNativeTestSupport.run(m,m.naBimodules,"regular",dx,null);
        assertEquals(v(2,8,8),AdvancedNativeTestSupport.run(m,m.naBimodules,"monomial-commutant-dimensions",reg,null));
        assertEquals(BigInteger.valueOf(2),AdvancedNativeTestSupport.run(m,m.naBimodules,"commutant-dimension",reg,null)); // elimination, not 16
        assertEquals(BigInteger.valueOf(64),AdvancedNativeTestSupport.run(m,m.naBimodules,"left-action-span-dimension",reg,null));
        assertEquals(BigInteger.valueOf(8),AdvancedNativeTestSupport.run(m,m.naBimodules,"left-commutant-dimension",reg,null));
        assertEquals(Boolean.TRUE,AdvancedNativeTestSupport.run(m,m.naBimodules,"left-order-zero-obstructed",reg,null));
        SparseAlgebra tt=(SparseAlgebra)AdvancedNativeTestSupport.run(m,m.naAlgebras,"two-tier",Unit.INSTANCE,null);
        NonAssociativeBimodule treg=(NonAssociativeBimodule)AdvancedNativeTestSupport.run(m,m.naBimodules,"regular",tt,null);
        assertEquals(v(2,16,16),AdvancedNativeTestSupport.run(m,m.naBimodules,"monomial-commutant-dimensions",treg,null));
    }

    @Test public void orderZeroObstructionControlsOnAssociativeAndOctonionModules(){
        NonAssociativeBimodule h=NonAssociativeBimodule.regular(SparseAlgebra.quaternions());
        assertFalse(h.leftOrderZeroObstructed());                      // associative: right multiplications realise the opposite action
        assertArrayEquals(new int[]{1,4,4},h.monomialCommutantDimensions());
        NonAssociativeBimodule o=NonAssociativeBimodule.regular(SparseAlgebra.octonions());
        assertTrue(o.leftOrderZeroObstructed());                       // span{L_a}=8 > 1 = dim L(O)'
        assertArrayEquals(new int[]{1,1,1},o.monomialCommutantDimensions());
        java.util.List<RationalMatrix> notMonomial=java.util.Collections.singletonList(new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ONE},{Rational.ZERO,Rational.ONE}}));
        assertEquals(-1,NonAssociativeBimodule.monomialCommutantDimension(notMonomial,2));
    }
}
