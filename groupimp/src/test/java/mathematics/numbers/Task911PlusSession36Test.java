package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session36 (T911-T915): exact finite certificates through typed flows; theorems and their scope live in TASK911_PLUS_MATHEMATICAL_RESULTS.md. */
public class Task911PlusSession36Test {
    static RationalVector v(long... a) { Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) r[i]=Rational.of(a[i]); return new RationalVector(r); }
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f) { return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }
    static void row(RationalMatrix m,int r,long... a) { for(int i=0;i<a.length;i++) assertEquals("row="+r+" col="+i,Rational.of(a[i]),m.get(r,i)); }
    static RationalMatrix anomaly(ConcreteMathematics m,int eps,int s,int mode,long... y) { long[] in=new long[9]; in[0]=eps; in[1]=s; in[2]=mode; System.arraycopy(y,0,in,3,6); return get(DAOModuleFlow.separateSlotAnomalyCertificate(m,v(in))); }

    @Test public void separateSlotCarrierAllOrientationsAndFoldSigns() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) for(int s:new int[]{-1,1}) {
            RationalMatrix a=get(DAOModuleFlow.separateSlotCarrierCertificate(m,v(eps,s)));
            row(a,0,1,1,1,8,1,1,2,eps);            // derivations, [d,dbar]=0, d fixes H, su3_n, L_n^2=-1, [L_n,su3]=0, only L_1,L_n commute with su3_n
            row(a,1,20,6,4,3,0,1,1,s);             // 8-dim commutants; native End(d,dbar,alpha)=R^3 has no skew part
            row(a,2,1,3,4,3,9,12,1,1);              // complex block dimensions; Gamma-odd = weak doublets
            row(a,3,1,1,-1,1,1,-1,32,32);
            row(a,4,0,0,3,0,0,3);
            row(a,5,0,8,3,0,8,3);
            for(int k=0;k<3;k++) assertEquals(Rational.ZERO,a.get(6,k));
            for(int k=3;k<6;k++) assertEquals(Rational.of(4,3),a.get(6,k)); // trace-form su(3) Casimir, derived not supplied
            row(a,7,120,80,12,1,1,1,1,1);           // tensor commutants; KO-0 (J,Gamma) and KO-6 (J,Gamma') sign patterns both native
        }
    }
    @Test public void gf1PlusHasExactlyTwoRays() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) for(int s:new int[]{-1,1}) {
            RationalMatrix bl=anomaly(m,eps,s,1,-3,-3,-3,1,1,1);
            row(bl,0,0,0,0,0,0,1,1,1); row(bl,1,0,8,8,2,2,0,eps,s);
            row(bl,2,3,3,3,-1,-1,-1,0,0); row(bl,3,21,-15,-6,-7,5,2,0,0);
            row(anomaly(m,eps,s,1,21,-15,-6,-7,5,2),0,0,0,0,0,0,1,1,1);
        }
        // a GF1 point that is not on a GF1+ ray: dbar^2 Y anomaly nonzero
        RationalMatrix g=anomaly(m,1,1,1,21,-15,-6,2,2,2); assertEquals(Rational.ZERO,g.get(0,5)); assertNotEquals(Rational.ZERO,g.get(0,2));
    }
    @Test public void gf1LocusIsRationalNodalCurve() {
        ConcreteMathematics m=new ConcreteMathematics();
        long[][] pts={{21,-15,-6,2,2,2},{-18,-18,-18,-21,15,6},{96,-120,-66,103,-5,22},{57,165,138,116,-100,-46},{-3,-3,-3,1,1,1}};
        for(long[] y:pts) { RationalMatrix a=anomaly(m,1,1,0,y); assertEquals(Rational.ONE,a.get(0,5)); row(a,1,0,8,8,3,-1); }
        RationalMatrix bad=anomaly(m,-1,1,0,1,1,1,1,1,1); assertEquals(Rational.ZERO,bad.get(0,5)); assertEquals(Rational.ZERO,bad.get(0,3)); assertEquals(Rational.ZERO,bad.get(0,4)); assertEquals(Rational.of(-48),bad.get(0,1)); assertEquals(Rational.of(48),bad.get(0,2));
        RationalMatrix cubicOnly=anomaly(m,1,1,0,21,-15,-6,2,2,3); assertEquals(Rational.ZERO,cubicOnly.get(0,5));
        row(anomaly(m,1,1,0,0,0,0,0,0,0),0,0,0,0,0,0,1,1,0);
    }
    @Test public void discreteIndexMatchesSmoothFormulaAndIsRefinementInvariant() {
        ConcreteMathematics m=new ConcreteMathematics();
        long[][] fv={{6,15,20,15,6},{9,36,84,90,36},{16,84,216,240,96},{13,62,158,175,70},{13,62,158,175,70}};
        long[] chi={2,3,4,4,4},sig={0,1,0,0,2};
        for(int code=0;code<5;code++) for(int st=0;st<3;st++) for(int o:new int[]{-1,1}) for(int eps:new int[]{-1,1}) {
            RationalMatrix a=get(DAOModuleFlow.discreteSelfDualComplexCertificate(m,v(eps,o,code,st)));
            long[] f=fv[code]; long[] df={st,5*st,10*st,10*st,4*st};
            row(a,0,f[0]+df[0],f[1]+df[1],f[2]+df[2],f[3]+df[3],f[4]+df[4],chi[code],o,eps);
            long sigma=o*sig[code], index=-(chi[code]+eps*sigma)/2;
            assertEquals(Rational.of(sigma),a.get(1,5));
            row(a,2,0,-index,index,index,1,1,1,st);
            assertEquals(Rational.ONE,a.get(3,6)); assertEquals(Rational.ONE,a.get(3,7));
        }
        // orientation-blind counts cannot see the index: same f-vector, different index under reversal
        RationalMatrix p=get(DAOModuleFlow.discreteSelfDualComplexCertificate(m,v(1,1,1,0))),q=get(DAOModuleFlow.discreteSelfDualComplexCertificate(m,v(1,-1,1,0)));
        for(int k=0;k<5;k++) assertEquals(p.get(0,k),q.get(0,k));
        assertEquals(Rational.of(-2),p.get(2,2)); assertEquals(Rational.of(-1),q.get(2,2));
    }
    @Test public void dixonFoldIdempotentOnActualProduct() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int s:new int[]{-1,1}) { RationalMatrix a=get(TwoTierFlow.dixonFoldIdempotentCertificate(m,v(s))); row(a,0,1,64,32,1,0,1,1,s); row(a,1,1,0,8,3,8,1,1,1); }
    }
    @Test public void orientationTorsorAndFoldConjugation() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) { RationalMatrix a=get(DAOModuleFlow.orientationTorsorCarrierCertificate(m,v(eps))); row(a,0,1,1,1,1,1,1,1,eps); row(a,1,1,1,1); }
    }
    @Test public void invalidInputs() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(RationalVector b:new RationalVector[]{v(),v(1),v(0,1),v(1,2),v(1,1,1)}) try {get(DAOModuleFlow.separateSlotCarrierCertificate(m,b));fail();}catch(RuntimeException expected){}
        for(RationalVector b:new RationalVector[]{v(),v(1,1,0),v(1,1,2,0,0,0,0,0,0),v(0,1,0,0,0,0,0,0,0),v(1,1,0,0,0,0,0,0,0,0)}) try {get(DAOModuleFlow.separateSlotAnomalyCertificate(m,b));fail();}catch(RuntimeException expected){}
        for(RationalVector b:new RationalVector[]{v(),v(1,1,1),v(2,1,1,0),v(1,0,1,0),v(1,1,5,0),v(1,1,1,7),v(1,1,-1,0),v(1,1,1,-1)}) try {get(DAOModuleFlow.discreteSelfDualComplexCertificate(m,b));fail();}catch(RuntimeException expected){}
        try {get(DAOModuleFlow.discreteSelfDualComplexCertificate(m,new RationalVector(new Rational[]{Rational.ONE,Rational.ONE,Rational.of(1,2),Rational.ZERO})));fail();}catch(RuntimeException expected){}
        for(RationalVector b:new RationalVector[]{v(),v(0),v(2),v(1,1)}) try {get(TwoTierFlow.dixonFoldIdempotentCertificate(m,b));fail();}catch(RuntimeException expected){}
        for(RationalVector b:new RationalVector[]{v(),v(0),v(1,1)}) try {get(DAOModuleFlow.orientationTorsorCarrierCertificate(m,b));fail();}catch(RuntimeException expected){}
    }
    @Test public void registrations() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(String op:new String[]{"separate-slot-carrier-certificate","separate-slot-anomaly-certificate","discrete-self-dual-complex-certificate","dixon-fold-idempotent-certificate","orientation-torsor-carrier-certificate"})
            assertTrue(op,m.operations().containsKey("CCDRFinitePath."+op));
    }
}
