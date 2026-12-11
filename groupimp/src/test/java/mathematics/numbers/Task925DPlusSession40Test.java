package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import static org.junit.Assert.*;

/** Session 40 audit of the Session 39 (T925.D+) operations, all through the typed flows.
 * Supplied carriers, metrics, lifts and tensors are comparison models, not native selections. */
public class Task925DPlusSession40Test {
    static RationalVector v(long... a){Rational[] r=new Rational[a.length];for(int i=0;i<a.length;i++)r[i]=Rational.of(a[i]);return new RationalVector(r);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void row(RationalMatrix c,int r,long... values){
        for(int j=0;j<values.length;j++) if(!c.get(r,j).equals(Rational.of(values[j]))) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c));
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int i=0;i<c.rows();i++){b.append('\n'); for(int j=0;j<Math.min(c.columns(),16);j++) b.append(c.get(i,j)).append(' ');} return b.toString();}

    @Test public void literalCarrierSelfAdjointCommutantIsCentralForAllSigns(){
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) for(int s:new int[]{-1,1}){
            RationalMatrix c=get(DAOModuleFlow.nativeNoncentralGradingCertificate(m,v(eps,s)));
            row(c,0,3,6,4,2,0,2,1,1);
            row(c,1,1,0,64,1,1,0,1,1);
            row(c,2,1,1,eps,s,4,1,1,1);
            row(c,3,1,1,12,6,1,1,0,0);
        }
    }

    @Test public void unorderedDoubleFullFirstOrderSystem(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix one=get(DAOModuleFlow.unorderedDoubleSwapDirac(m,v(1)));
        row(one,0,1,4,8,0,1,1,0,1);
        row(one,1,8,0,8,1,0,1,1,1);
        row(one,2,1,1,1,0,1,1,1,64);
        assertEquals(3,one.rows());
        RationalMatrix two=get(DAOModuleFlow.unorderedDoubleSwapDirac(m,v(2)));
        assertEquals(128,two.columns()); assertEquals(3+6,two.rows());
        row(two,0,2,16,56,6,1,1,1,1);
        row(two,1,128,12,56,1,6,1,1,1);
        row(two,2,1,1,1,6,1,1,1,16384);
        Rational[][] basis=new Rational[6][];
        for(int i=0;i<6;i++){ basis[i]=new Rational[128]; for(int j=0;j<128;j++) basis[i][j]=two.get(3+i,j); }
        assertEquals(6,new RationalMatrix(basis).rank());
    }

    @Test public void rankTwoTensorStabiliserOfSuppliedAnisotropicTensor(){
        RationalMatrix c=get(DAOModuleFlow.gf3InvariantTensorCertificate(new ConcreteMathematics(),v()));
        row(c,0,6,1,0,24,1,1,1,1);
        // Stab_O diag(1,2,3) = Klein four group of half turns: fixes the three axes as lines but reverses each one.
        row(c,1,1,3,4,8,3,1,1,1);
    }

    @Test public void higherRankCubicInvariantsNeverSelectAnAxis(){
        RationalMatrix c=get(DAOModuleFlow.gf3HigherRankTensorCertificate(new ConcreteMathematics(),v()));
        row(c,0,1,3,0,0,0,0,0,0);
        row(c,1,2,6,1,1,1,1,1,1);
        row(c,2,3,10,0,1,1,0,0,0);
        row(c,3,4,15,1,2,2,2,2,2);
        row(c,4,12,24,24,24,48,1,1,1);
        row(c,5,8,1,1,24,48,1,1,1);
    }

    @Test public void abelianAlgebraAuditCubicTraceAndCasimirs(){
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) for(int s:new int[]{-1,1}){
            RationalMatrix c=get(DAOModuleFlow.abelianDescentCasimirCertificate(m,v(eps,s)));
            row(c,0,1,1,1,1,3,4,eps,s);
            Rational f=Rational.of(4,3);
            assertEquals(Rational.ZERO,c.get(1,0)); assertEquals(Rational.ZERO,c.get(1,2)); assertEquals(f,c.get(1,3)); assertEquals(f,c.get(1,5));
            row(c,2,0,0,3,0,0,3,7,27);
            row(c,3,1,1,1,1,1,1,1,32);
            assertEquals(Rational.of(10,3),c.get(4,0));
            for(int j=1;j<6;j++) assertEquals(Rational.ONE,c.get(4,j));
            assertEquals(Rational.of(3),c.get(4,6)); assertEquals(Rational.of(s),c.get(4,7));
        }
    }

    @Test public void spinCoveringLiftsAndPlaquetteSigns(){
        RationalMatrix c=get(DAOModuleFlow.spinCoveringPlaquetteCertificate(new ConcreteMathematics(),v()));
        row(c,0,4,1,1,-1,1,1,0,0);
        row(c,1,4,1,1,1,1,1,0,0);
        row(c,2,3,1,1,1,1,1,0,0);
        row(c,3,1,1,1,1,-2,-1,0,0);
    }

    @Test public void dixonJqHasRealStructureAndGradingButFailsOrderZero(){
        ConcreteMathematics m=new ConcreteMathematics();
        for(int s:new int[]{-1,1}){
            RationalMatrix c=get(TwoTierFlow.dixonJqKo6AuditCertificate(m,v(s)));
            for(int qq=1;qq<=3;qq++) row(c,qq-1,qq,1,1,1,1,8064,1,1);
            row(c,3,1,1,1,1,1,64,1,1);
            row(c,4,1,1,1,1,1,9,0,0);
            row(c,5,1,1,1,s,0,0,0,0);
        }
    }

    @Test public void orientedTwoSimplexAssemblyWithDistinctMetrics(){
        ConcreteMathematics m=new ConcreteMathematics();
        Rational[][] g=new Rational[8][4];
        for(int i=0;i<8;i++) for(int j=0;j<4;j++) g[i][j]=Rational.of(i%4==j?1:0);
        g[7][3]=Rational.of(4);
        int[] faces={6,14,16,9,2};
        for(int k=0;k<=4;k++){
            RationalMatrix c=get(DAOModuleFlow.whitneyTwoSimplexAssembly(m,new RationalMatrix(g),q(Rational.of(k),Rational.of(1,24),Rational.of(1,12))));
            int f=faces[k]; assertEquals(f+1,c.rows());
            row(c,f,1,1,1,1,1,1,1,f);
        }
        RationalMatrix c=get(DAOModuleFlow.whitneyTwoSimplexAssembly(m,new RationalMatrix(g),q(Rational.ZERO,Rational.of(1,24),Rational.of(1,12))));
        assertEquals(Rational.of(1,120),c.get(0,0)); assertEquals(Rational.of(1,360),c.get(0,5)); assertEquals(Rational.of(1,180),c.get(5,5)); assertEquals(Rational.ZERO,c.get(4,5));
        RationalMatrix unit=get(DAOModuleFlow.whitneyTwoSimplexAssembly(m,new RationalMatrix(g),q(Rational.ZERO,Rational.ONE,Rational.ONE)));
        RationalMatrix old=get(DAOModuleFlow.whitneyTwoSimplexVertexMass(m,RationalMatrix.identity(4)));
        for(int i=0;i<6;i++) for(int j=0;j<6;j++) assertEquals(old.get(i,j),unit.get(i,j));
        row(unit,6,1,1,1,1,1,0,0,6);
    }

    @Test public void invalidSession40InputsFail(){
        ConcreteMathematics m=new ConcreteMathematics();
        try{get(DAOModuleFlow.gf3HigherRankTensorCertificate(m,v(1)));fail();}catch(RuntimeException expected){}
        try{get(DAOModuleFlow.spinCoveringPlaquetteCertificate(m,v(0)));fail();}catch(RuntimeException expected){}
        try{get(TwoTierFlow.dixonJqKo6AuditCertificate(m,v(2)));fail();}catch(RuntimeException expected){}
        try{get(DAOModuleFlow.nativeNoncentralGradingCertificate(m,v(0,1)));fail();}catch(RuntimeException expected){}
        Rational[][] g=new Rational[8][4];
        for(int i=0;i<8;i++) for(int j=0;j<4;j++) g[i][j]=Rational.of(i%4==j?1:0);
        g[4][4-4]=Rational.of(2); // shared-face metrics differ
        try{get(DAOModuleFlow.whitneyTwoSimplexAssembly(m,new RationalMatrix(g),q(Rational.ZERO,Rational.ONE,Rational.ONE)));fail();}catch(RuntimeException expected){}
        g[4][0]=Rational.ONE;
        try{get(DAOModuleFlow.whitneyTwoSimplexAssembly(m,new RationalMatrix(g),q(Rational.ZERO,Rational.ZERO,Rational.ONE)));fail();}catch(RuntimeException expected){}
        try{get(DAOModuleFlow.whitneyTwoSimplexAssembly(m,RationalMatrix.identity(4),q(Rational.ZERO,Rational.ONE,Rational.ONE)));fail();}catch(RuntimeException expected){}
        try{get(DAOModuleFlow.unorderedDoubleSwapDirac(m,v(0)));fail();}catch(RuntimeException expected){}
    }
}
