package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session24 (T733, T736, T745): registered operations through typed flows only. Expected values are the
 * mathematical invariants proved in docs/audit/TASK733_PLUS_MATHEMATICAL_RESULTS.md; they are not inputs. */
public class Task733PlusSession24Test {
    static RationalVector vector(Rational... x) { return new RationalVector(x); }
    static RationalVector ints(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=Rational.of(x[i]); return new RationalVector(r); }
    static void eq(long n,Rational x) { assertEquals(Rational.of(n),x); }
    static RationalMatrix gram(ConcreteMathematics m,int kind,int v,Rational t2) {
        RationalMatrix g=DAOModuleFlow.cdtSimplexVertexGram(m,vector(Rational.of(kind),Rational.of(v),t2)).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        assertEquals(g,TwoTierFlow.cdtSimplexVertexGram(m,vector(Rational.of(kind),Rational.of(v),t2)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        return g;
    }
    static RationalMatrix fibre(ConcreteMathematics m,RationalMatrix g) {
        return DAOModuleFlow.cdtOctonionVertexFibreCertificate(m,g).<RationalMatrix>collectAlgebraItems().get(0).getResult();
    }
    @Test public void task733LorentzianAndWickRotatedVertexFibres() {
        ConcreteMathematics m=new ConcreteMathematics();
        Object[][] cases={{41,4,Rational.of(-1),3,1},{32,0,Rational.of(-1),3,1},{32,3,Rational.ONE,4,0}};
        for(Object[] c:cases) {
            RationalMatrix r=fibre(m,gram(m,(Integer)c[0],(Integer)c[1],(Rational)c[2]));
            eq((Integer)c[3],r.get(0,1)); eq((Integer)c[4],r.get(0,2));
            for(int j=3;j<8;j++) eq(1,r.get(0,j));                       // Clifford, volumes, wL wR = det Gamma_deg, even-form locking
            eq(16,r.get(1,0)); eq(16,r.get(1,1)); eq(8,r.get(1,2)); eq(8,r.get(1,3)); eq(256,r.get(1,4));
            eq(14,r.get(2,0)); eq(8,r.get(2,1)); eq(1,r.get(2,2)); eq(20,r.get(2,3)); eq(4,r.get(2,4)); eq(6,r.get(2,5)); eq(2,r.get(2,6)); eq(1,r.get(2,7));
            eq(0,r.get(3,0)); eq(32,r.get(3,1)); eq(1,r.get(3,2)); eq(7,r.get(3,3)); eq(1,r.get(3,4));
        }
        assertTrue(fibre(m,gram(m,41,4,Rational.of(-1))).get(0,0).signum()<0);
    }
    @Test public void task733AllLorentzianCdtVertexTypesHaveSignatureThreeOne() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int kind:new int[]{41,32}) for(int v=0;v<5;v++) for(Rational t2:new Rational[]{Rational.of(-1),Rational.of(-7,12)}) {
            RationalMatrix r=fibre(m,gram(m,kind,v,t2)); eq(3,r.get(0,1)); eq(1,r.get(0,2)); eq(1,r.get(0,7)); }
    }
    @Test public void task733RejectsDegenerateOrIllTypedInput() {
        ConcreteMathematics m=new ConcreteMathematics();
        Rational[][] z=new Rational[4][4]; for(int i=0;i<4;i++) for(int j=0;j<4;j++) z[i][j]=i==j&&i<3?Rational.ONE:Rational.ZERO;
        try { fibre(m,new RationalMatrix(z)); fail("degenerate Gram accepted"); } catch(RuntimeException expected) {}
        Rational[][] a=new Rational[4][4]; for(int i=0;i<4;i++) for(int j=0;j<4;j++) a[i][j]=i==j?Rational.ONE:(i==0&&j==1?Rational.ONE:Rational.ZERO);
        try { fibre(m,new RationalMatrix(a)); fail("asymmetric Gram accepted"); } catch(RuntimeException expected) {}
        try { gram(m,33,0,Rational.ONE); fail("unknown simplex accepted"); } catch(RuntimeException expected) {}
    }
    static RationalMatrix stab(ConcreteMathematics m,long[] phi) {
        return DAOModuleFlow.patiSalamMajoranaStabilizerCertificate(m,ints(phi)).<RationalMatrix>collectAlgebraItems().get(0).getResult();
    }
    static long[] e(int... idx) { long[] p=new long[16]; for(int k=0;k<idx.length;k+=2) p[idx[k]]+=idx[k+1]; return p; }
    @Test public void task736RankOneMajoranaOrbitsAndStandardModelStabiliser() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix tm=stab(m,e(8,1));                                   // T- line tensor octonionic singlet
        eq(15,tm.get(0,0)); eq(14,tm.get(0,1)); eq(6,tm.get(0,2)); eq(1,tm.get(0,3)); eq(3,tm.get(0,4)); eq(4,tm.get(0,5)); eq(23,tm.get(0,6)); eq(1,tm.get(0,7));
        RationalMatrix tp=stab(m,e(0,1));                                   // mirror orbit
        eq(14,tp.get(0,1)); eq(6,tp.get(0,2)); eq(1,tp.get(0,7));
        RationalMatrix tt=stab(m,e(9,1));                                   // U(4)-conjugate (octonion triplet direction)
        eq(14,tt.get(0,1)); eq(6,tt.get(0,2));
        RationalMatrix mixed=stab(m,e(0,1,8,1));
        eq(11,mixed.get(0,1)); eq(0,mixed.get(0,7));
        RationalMatrix ent=stab(m,e(8,1,13,1));
        eq(11,ent.get(0,1)); eq(5,ent.get(0,2)); eq(0,ent.get(0,7));
        RationalMatrix gen=stab(m,e(0,1,9,2,15,3));
        eq(4,gen.get(0,1)); eq(0,gen.get(0,7));
        for(RationalMatrix r:new RationalMatrix[]{tm,tp,tt,mixed,ent,gen}) eq(1,r.get(0,3));
        try { stab(m,new long[16]); fail("zero form accepted"); } catch(RuntimeException expected) {}
    }
    @Test public void task745DixonColourConjugateCompletion() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix r=TwoTierFlow.dixonColourConjugateCompletionCertificate(m,ints(7,3)).<RationalMatrix>collectAlgebraItems().get(0).getResult();
        eq(1,r.get(0,0)); eq(32,r.get(0,1)); eq(16,r.get(0,2)); eq(16,r.get(0,3)); eq(8,r.get(0,4)); eq(1,r.get(0,5));
        assertTrue(r.get(0,6).signum()!=0); assertEquals(r.get(0,6).negate(),r.get(0,7));
        for(int j=0;j<5;j++) eq(1,r.get(1,j));
        assertTrue(r.get(1,5).compareTo(Rational.of(5))>=0); eq(3,r.get(1,6));
        for(int j=0;j<4;j++) eq(1,r.get(2,j)); eq(8,r.get(2,4)); eq(8,r.get(2,5));
        try { TwoTierFlow.dixonColourConjugateCompletionCertificate(m,ints(3,1)).collectAlgebraItems(); fail("alpha-even unit accepted"); } catch(RuntimeException expected) {}
    }
}
