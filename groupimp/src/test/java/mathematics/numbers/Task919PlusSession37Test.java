package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session37 (T919/T920): exact real-structure / finite-Dirac no-go on the T911 separate-slot carrier and the
 * GF3 axis-stabiliser irreducibility. Theorems and scope live in docs/audit/TASK919_PLUS_MATHEMATICAL_RESULTS.md. */
public class Task919PlusSession37Test {
    static RationalVector v(long... a) { Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) r[i]=Rational.of(a[i]); return new RationalVector(r); }
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f) { return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }
    static void row(RationalMatrix m,int r,long... a) { for(int i=0;i<a.length;i++) assertEquals("row="+r+" col="+i,Rational.of(a[i]),m.get(r,i)); }

    @Test public void realStructureNoGoAllOrientationsAndFoldSigns() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) for(int s:new int[]{-1,1}) {
            RationalMatrix a=get(DAOModuleFlow.realStructureDiracNoGoCertificate(m,v(eps,s)));
            // native algebra A = <d,dbar> (x) <su3_n>: 26*19 = 494 > 18 = A'
            row(a,0,26,3,19,6,494,18,0,eps);
            // both factors noncommutative; J_C fails order-zero on each; J_S fails order-zero on A (witness [d_0,su3_0] has 4 nonzero entries)
            row(a,1,1,1,0,0,0,4,1,s);
            // J_C realises the KO-0 (Gamma) and KO-6 (Gamma') sign patterns; J_S realises neither sign
            row(a,2,1,1,0,0,1,1,0,0);
            // canonical soldered Dirac: self-adjoint, Gamma-odd, but [D,I]!=0 and the first-order witness is nonzero
            row(a,3,1,1,0,1,40,24,256,128);
            // colour factor 1 (x) B2: J_S does give order-zero there, but swap carries Gamma to 1 (x) alpha != +-Gamma
            row(a,4,384,1,1,0,0,0,0,0);
            row(a,5,1,-20,64,0,0,0,0,0);
            row(a,6,256,2560,34816,532480,0,0,0,0);
            row(a,7,20,12,12,0,0,0,0,0);   // exact finite graded index of D_cl is 0
        }
    }
    @Test public void witnessMatricesAreActuallyNonzero() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix a=get(DAOModuleFlow.realStructureDiracNoGoCertificate(m,v(1,1)));
        assertEquals(Rational.ONE,a.get(1,0));        // B1 noncommutative
        assertEquals(Rational.ZERO,a.get(1,4));       // J_S not order-zero on A
        assertNotEquals(Rational.ZERO,a.get(3,7));    // first-order witness nonzero
    }
    @Test public void gf3HasNoGloballyFixedInvariantLine() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) {
            RationalMatrix a=get(DAOModuleFlow.gf3AxisStabilizerCertificate(m,v(eps)));
            row(a,0,6,3,1,1,1,1,eps,3);               // so(4), stabiliser dim 3, commutant = scalars; span{x,g.x} rank 3, tangent orbit rank 2
            assertEquals(Rational.of(-2),a.get(1,0));   // so(3) Casimir = -2 I
            assertEquals(Rational.of(1,2),a.get(1,1));  // n^e_1 self-dual component along Omega_0
            assertEquals(Rational.of(1,2),a.get(1,4));  // n^e_2 along Omega_1
            assertEquals(Rational.of(1,2),a.get(2,0));  // n^e_3 along Omega_2
            assertEquals(Rational.ONE,a.get(2,1));
        }
    }
    @Test public void invalidInputs() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(RationalVector b:new RationalVector[]{v(),v(1),v(0,1),v(1,0),v(2,1),v(1,1,0)}) try {get(DAOModuleFlow.realStructureDiracNoGoCertificate(m,b));fail();}catch(RuntimeException expected){}
        for(RationalVector b:new RationalVector[]{v(),v(0),v(2),v(1,1)}) try {get(DAOModuleFlow.gf3AxisStabilizerCertificate(m,b));fail();}catch(RuntimeException expected){}
    }
}
