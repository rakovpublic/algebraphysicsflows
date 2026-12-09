package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session25 (T749-T757; shared T751/T752/T753): registered operations through typed flows only. Expected values are the
 * invariants derived in docs/audit/TASK749_PLUS_MATHEMATICAL_RESULTS.md and independently recomputed by
 * tools/session25_controls.py; they are not inputs of the operations. */
public class Task749PlusSession25Test {
    static RationalVector vector(Rational... x) { return new RationalVector(x); }
    static RationalVector ints(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=Rational.of(x[i]); return new RationalVector(r); }
    static void eq(long n,Rational x) { assertEquals(Rational.of(n),x); }
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f) { return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }
    static RationalMatrix channel(long[][] entries) {
        Rational[][] a=new Rational[16][16]; for(Rational[] r:a) java.util.Arrays.fill(r,Rational.ZERO);
        for(long[] e:entries) { a[(int)e[0]][(int)e[1]]=a[(int)e[0]][(int)e[1]].add(Rational.of(e[2])); if(e[0]!=e[1]) a[(int)e[1]][(int)e[0]]=a[(int)e[1]][(int)e[0]].add(Rational.of(e[2])); }
        return new RationalMatrix(a);
    }
    static RationalMatrix outer(long[] phi) { Rational[][] a=new Rational[16][16]; for(int i=0;i<16;i++) for(int j=0;j<16;j++) a[i][j]=Rational.of(phi[i]*phi[j]); return new RationalMatrix(a); }

    @Test public void task749FoliationSuppliesTheCompactRealFormForAllLorentzianVertexTypes() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int kind:new int[]{41,32}) for(int v=0;v<5;v++) for(Rational t2:new Rational[]{Rational.of(-1),Rational.of(-7,12)}) {
            RationalMatrix r=get(DAOModuleFlow.cdtFoliationCompactRealFormCertificate(m,vector(Rational.of(kind),Rational.of(v),t2)));
            assertTrue(r.get(0,0).signum()>0); eq(1,r.get(0,1));
            eq(8,r.get(0,2)); eq(8,r.get(0,3));            // B_G has split signature (8,8): a CFS-type spin space of spin dimension 8
            eq(16,r.get(0,4)); eq(0,r.get(0,5));           // P_n = B_G Lambda(R_n) positive definite
            eq(1,r.get(0,6)); eq(1,r.get(0,7));
            eq(4,r.get(1,0)); eq(8,r.get(1,1)); eq(6,r.get(1,2));   // u(2)_n; u(2)+u(2) with L_u; derived su(2)+su(2)
            for(int j=3;j<8;j++) eq(1,r.get(1,j));
            eq(6,r.get(2,0)); eq(6,r.get(2,1)); eq(1,r.get(2,2)); eq(0,r.get(2,3)); eq(4,r.get(2,4)); eq(1,r.get(2,5)); eq(1,r.get(2,6)); eq(-1,r.get(2,7));
        }
    }
    @Test public void task749WickRotatedGramIsNotTheFoliationCartanForm() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix r=get(DAOModuleFlow.cdtFoliationCompactRealFormCertificate(m,vector(Rational.of(41),Rational.of(4),Rational.ONE)));
        assertTrue(r.get(0,0).signum()<0); eq(0,r.get(0,1)); eq(16,r.get(0,2)); eq(0,r.get(0,3)); eq(6,r.get(1,0)); eq(1,r.get(2,7));
        try { get(DAOModuleFlow.cdtFoliationCompactRealFormCertificate(m,vector(Rational.of(41),Rational.of(4)))); fail(); } catch(RuntimeException expected) { }
    }
    @Test public void task750AssociativeFirstOrderSelectsTheChiralSingletRankOneChannel() {
        ConcreteMathematics m=new ConcreteMathematics();
        long[] tm1=new long[16]; tm1[8]=1; long[] tp1=new long[16]; tp1[0]=1; long[] tmw=new long[16]; tmw[9]=1; long[] tmx=new long[16]; tmx[8]=1; tmx[9]=1;
        long[] ent=new long[16]; ent[8]=1; ent[13]=1;
        RationalMatrix seg=get(DAOModuleFlow.majoranaFirstOrderSubalgebraCertificate(m,outer(tm1)));
        eq(1,seg.get(0,0)); eq(1,seg.get(0,1)); eq(0,seg.get(0,2)); eq(32,seg.get(0,3)); eq(30,seg.get(0,4)); eq(24,seg.get(0,5)); eq(24,seg.get(0,6)); eq(1,seg.get(0,7));
        eq(14,seg.get(1,0)); eq(13,seg.get(1,1)); eq(1,seg.get(1,2)); eq(1,seg.get(1,3));
        RationalMatrix segp=get(DAOModuleFlow.majoranaFirstOrderSubalgebraCertificate(m,outer(tp1))); eq(32,segp.get(0,3)); eq(24,segp.get(0,5));
        RationalMatrix w=get(DAOModuleFlow.majoranaFirstOrderSubalgebraCertificate(m,outer(tmw))); eq(28,w.get(0,3)); eq(22,w.get(0,4)); eq(20,w.get(0,5)); eq(16,w.get(0,6)); eq(0,w.get(1,2));
        RationalMatrix x=get(DAOModuleFlow.majoranaFirstOrderSubalgebraCertificate(m,outer(tmx))); eq(26,x.get(0,3)); eq(20,x.get(0,4));
        RationalMatrix e=get(DAOModuleFlow.majoranaFirstOrderSubalgebraCertificate(m,outer(ent))); eq(22,e.get(0,3)); eq(18,e.get(0,4));
        // rank two on T- x 1: SAME Lie stabiliser as the Segre channel (the T736 criterion ties) but a strictly smaller first-order algebra
        RationalMatrix r2=get(DAOModuleFlow.majoranaFirstOrderSubalgebraCertificate(m,channel(new long[][]{{8,12,1}})));
        eq(2,r2.get(0,0)); eq(14,r2.get(1,0)); eq(13,r2.get(1,1)); eq(28,r2.get(0,3)); eq(28,r2.get(0,4)); eq(23,r2.get(0,5)); eq(0,r2.get(0,7));
        // Majorana pairing T+ with T- is KO-0, excluded by the Lorentzian KO-6 signs
        RationalMatrix mix=get(DAOModuleFlow.majoranaFirstOrderSubalgebraCertificate(m,channel(new long[][]{{0,8,1}}))); eq(0,mix.get(0,1)); eq(1,mix.get(0,2)); eq(0,mix.get(0,7));
        try { get(DAOModuleFlow.majoranaFirstOrderSubalgebraCertificate(m,channel(new long[][]{}))); fail(); } catch(RuntimeException expected) { }
        Rational[][] ns=new Rational[16][16]; for(Rational[] row:ns) java.util.Arrays.fill(row,Rational.ZERO); ns[0][1]=Rational.ONE;
        try { get(DAOModuleFlow.majoranaFirstOrderSubalgebraCertificate(m,new RationalMatrix(ns))); fail(); } catch(RuntimeException expected) { }
    }
    @Test public void task755OrderZeroRepresentationIsUniqueUpToTheJMirror() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int mode=0;mode<2;mode++) {
            RationalMatrix r=get(DAOModuleFlow.connesOrderZeroRepresentationClassification(m,ints(mode)));
            eq(256,r.get(0,0)); eq(2,r.get(0,3)); eq(2,r.get(0,4)); eq(1,r.get(0,5)); eq(1,r.get(0,6)); }
        try { get(DAOModuleFlow.connesOrderZeroRepresentationClassification(m,ints(2))); fail(); } catch(RuntimeException expected) { }
    }
    @Test public void task756HyperchargeRayFromAnomalyOrUnimodularity() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix u=get(DAOModuleFlow.nativeHyperchargeUnimodularityCertificate(m,ints(0)));
        eq(0,u.get(0,0)); eq(30,u.get(0,1)); eq(15,u.get(0,2)); eq(4,u.get(0,3)); eq(3,u.get(0,4)); eq(1,u.get(0,5)); eq(3,u.get(0,6)); eq(1,u.get(0,7));
        long[] ray={1,-3,4,-2,0,-6}; for(int k=0;k<6;k++) eq(ray[k],u.get(1,k)); eq(1,u.get(1,6)); eq(1,u.get(1,7));
        eq(16,u.get(2,0)); eq(8,u.get(2,1)); eq(0,u.get(2,2)); eq(1,u.get(2,3));
        RationalMatrix q=get(DAOModuleFlow.nativeHyperchargeUnimodularityCertificate(m,ints(1)));
        eq(1,q.get(0,0)); eq(24,q.get(0,1)); eq(2,q.get(0,4)); eq(1,q.get(0,5)); eq(1,q.get(0,6)); eq(1,q.get(0,7));
        for(int k=0;k<6;k++) eq(ray[k],q.get(1,k)); eq(1,q.get(1,6));
        eq(8,q.get(2,0)); eq(4,q.get(2,1)); eq(1,q.get(2,2)); eq(1,q.get(2,3));
    }
    @Test public void task751NoEquivariantOctonionUnitSelector() {
        ConcreteMathematics m=new ConcreteMathematics();
        long[][] units={{0,0,0,0,0,0,0,1},{0,1,0,0,0,0,0,0},{0,0,0,0,1,0,0,0}};
        int[] parity={-1,1,-1}, so4Tangent={3,2,3}, cap={3,4,3};
        for(int t=0;t<units.length;t++) for(int flow=0;flow<2;flow++) {
            RationalMatrix r=flow==0?get(DAOModuleFlow.octonionUnitSelectorOrbitCertificate(m,ints(units[t]))):get(TwoTierFlow.octonionUnitSelectorOrbitCertificate(m,ints(units[t])));
            eq(1,r.get(0,0)); eq(0,r.get(0,1)); eq(8,r.get(0,2)); eq(20,r.get(0,3)); eq(4,r.get(0,4)); eq(6,r.get(0,5)); eq(parity[t],r.get(0,6)); eq(6,r.get(0,7));
            eq(0,r.get(1,0)); eq(so4Tangent[t],r.get(1,1)); eq(cap[t],r.get(1,2)); eq(1,r.get(1,3)); eq(1,r.get(1,4)); eq(parity[t]<0?1:0,r.get(1,5)); }
        // a non-basis rational unit (3/5 e1 + 4/5 e7): same su3/envelope dimensions, mixed alpha parity
        RationalMatrix mixed=get(DAOModuleFlow.octonionUnitSelectorOrbitCertificate(m,vector(Rational.ZERO,Rational.of(3,5),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.of(4,5))));
        eq(8,mixed.get(0,2)); eq(20,mixed.get(0,3)); eq(0,mixed.get(0,6)); eq(1,mixed.get(1,4)); eq(0,mixed.get(1,5));
        try { get(DAOModuleFlow.octonionUnitSelectorOrbitCertificate(m,ints(0,1,1,0,0,0,0,0))); fail(); } catch(RuntimeException expected) { }
    }
    @Test public void task752LayeredCdtSphereCircleHasEulerIndexZeroAndNoThreefoldZeroModes() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(int k=3;k<=5;k++) {
            RationalMatrix r=get(DAOModuleFlow.cdtLayeredSphereCircleEulerIndex(m,ints(k)));
            assertEquals(r,get(TwoTierFlow.cdtLayeredSphereCircleEulerIndex(m,ints(k))));
            eq(k,r.get(0,0)); eq(5L*k,r.get(0,1)); eq(20L*k,r.get(0,5)); eq(0,r.get(0,6)); eq(0,r.get(0,7));
            long[] betti={1,1,0,1,1}; for(int d=0;d<5;d++) eq(betti[d],r.get(1,d)); eq(1,r.get(1,5)); eq(10L*k,r.get(1,6)); eq(10L*k,r.get(1,7)); }
        try { get(DAOModuleFlow.cdtLayeredSphereCircleEulerIndex(m,ints(2))); fail(); } catch(RuntimeException expected) { }
    }
}
