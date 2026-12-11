package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session35: exact finite certificates; analytic/functorial theorems live in the proof report. */
public class Task903PlusSession35Test {
    static RationalVector v(long... a) { Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) r[i]=Rational.of(a[i]); return new RationalVector(r); }
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f) { return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }
    static void row(RationalMatrix m,int r,long... a) { for(int i=0;i<a.length;i++) assertEquals("row="+r+" col="+i,Rational.of(a[i]),m.get(r,i)); }
    @Test public void nativeCliffordAndEnvelope() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) {
            RationalMatrix a=get(DAOModuleFlow.nativeCarrierCategoryCertificate(m,v(eps)));
            row(a,0,16,8,2,4,4,1,1,eps);
            row(a,1,3,5,20,5,2,1,1,1);
            row(a,2,3,8,2,3,1,1,1,1);
            row(a,3,1,0,1,1,8,6,4,3);
        }
    }
    @Test public void symbolAndNormalization() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) for(long[] xi:new long[][]{{1,0,0,0},{1,2,-3,4},{0,0,0,0}}) {
            long n=0;for(long x:xi)n+=x*x;
            RationalMatrix a=get(DAOModuleFlow.solderedDiracSymbolCertificate(m,v(eps,xi[0],xi[1],xi[2],xi[3])));
            row(a,0,n,n==0?0:4,1,1,1,1,n==0?1:0,eps);
        }
    }
    @Test public void rationalSymbol() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix a=get(DAOModuleFlow.solderedDiracSymbolCertificate(m,new RationalVector(new Rational[]{Rational.ONE,Rational.of(1,2),Rational.of(-2,3),Rational.of(3,5),Rational.ZERO})));
        assertEquals(Rational.of(949,900),a.get(0,0)); assertEquals(Rational.ONE,a.get(0,2));
    }
    @Test public void dixonActualProductCorners() {
        RationalMatrix a=get(TwoTierFlow.dixonPeirceCornerCertificate(new ConcreteMathematics(),v()));
        row(a,0,32,32,32,32,1,1,1,1); row(a,1,32,1,2,0,1,1,1,1);
    }
    @Test public void invalidInputs() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(RationalVector b:new RationalVector[]{v(),v(0),v(2),v(1,1)}) try {get(DAOModuleFlow.nativeCarrierCategoryCertificate(m,b));fail();}catch(RuntimeException expected){}
        for(RationalVector b:new RationalVector[]{v(),v(1),v(0,1,0,0,0),v(2,1,0,0,0),v(1,1,0,0,0,0)}) try {get(DAOModuleFlow.solderedDiracSymbolCertificate(m,b));fail();}catch(RuntimeException expected){}
        try {get(TwoTierFlow.dixonPeirceCornerCertificate(m,v(1)));fail();}catch(RuntimeException expected){}
    }
    @Test public void registrationAndBounds() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(String op:new String[]{"native-carrier-category-certificate","soldered-dirac-symbol-certificate","dixon-peirce-corner-certificate"}) assertTrue(m.operations().containsKey("CCDRFinitePath."+op));
        assertEquals(20,RationalClifford.MAX_DIMENSION);assertEquals(8,RationalClifford.MAX_MATRIX_DIMENSION);
        try {mathematics.linear.SplitSpinorState.vacuum(4);fail();}catch(RuntimeException expected){}
    }
}
