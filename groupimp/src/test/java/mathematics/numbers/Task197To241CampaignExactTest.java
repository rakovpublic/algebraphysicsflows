package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 18 (Tasks197-241). Exact finite statements on actual native carriers; none is a Standard Model derivation. */
public class Task197To241CampaignExactTest {
    static Rational q(long n) { return Rational.of(n); }
    static void row(RationalMatrix m,int r,long... values) { for(int c=0;c<values.length;c++) assertEquals("row "+r+" col "+c,q(values[c]),m.get(r,c)); }
    static RationalVector vec(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=q(x[i]); return new RationalVector(r); }
    static RationalMatrix viaDao(String m,RationalVector v) { return viaFlow(true,m,v); }
    static RationalMatrix viaTwoTier(String m,RationalVector v) { return viaFlow(false,m,v); }
    static RationalMatrix viaFlow(boolean dao,String m,RationalVector v) {
        try { Class<?> c=dao?DAOModuleFlow.class:TwoTierFlow.class;
            algebraflow.IAlgebraFlow<RationalMatrix> f=(algebraflow.IAlgebraFlow<RationalMatrix>)c.getMethod(m,ConcreteMathematics.class,RationalVector.class).invoke(null,new ConcreteMathematics(),v);
            return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }
        catch(ReflectiveOperationException e) { throw new AssertionError(e); }
    }

    /** Task198-202: exact overlap index = -Q with the orientation-odd (non-real) Clifford grading; gauge covariant, C-odd, orientation-odd. */
    @Test public void task198ExactOverlapIndexTracksTopologicalCharge() {
        for(int Q=-2;Q<=2;Q++) {
            RationalMatrix c=FiniteAlgebraFieldAction.cdtWilsonOverlapIndexCertificate(4,Q,1,0,10+Q);
            assertEquals(q(Q),c.get(0,3));
            row(c,1,-Q,0,-Q,Q,Q,-Q);
            row(c,2,1,1,1,1,1);
        }
        // charge-2 representation doubles the index; the measured charge of the represented field is 2Q
        RationalMatrix c2=FiniteAlgebraFieldAction.cdtWilsonOverlapIndexCertificate(4,1,2,0,5);
        assertEquals(q(2),c2.get(0,3)); assertEquals(q(-2),c2.get(1,0)); assertEquals(q(1),c2.get(2,0));
        // doubler window m=3: spectral flow through the two m=2 doublers adds +2Q
        RationalMatrix c1=FiniteAlgebraFieldAction.cdtWilsonOverlapIndexCertificate(4,1,1,0,1);
        assertEquals(q(1),c1.get(2,5));
        assertEquals(c1,viaDao("cdtWilsonOverlapIndexCertificate",vec(4,1,1,0,1)));
        assertEquals(c1,viaTwoTier("cdtWilsonOverlapIndexCertificate",vec(4,1,1,0,1)));
    }
    /** Task200: a non-abelian (U(2), gauge-rotated by rational SU(2)) background on the 3x3 torus. */
    @Test public void task200NonAbelianBackgroundIndex() {
        RationalMatrix c=FiniteAlgebraFieldAction.cdtWilsonOverlapIndexCertificate(3,1,1,1,8);
        row(c,0,3,2,1,1,1,8); row(c,1,-1,0,-1,1,1,-1); row(c,2,1,1,1,1,1);
    }
    /** Task203/204: E mu_f = sum over the link; 3D isotropic in mean (3/2), 4D coordination dependent (1+7n_f/20); total multiplicity invariant. */
    @Test public void task203OrderingAveragedWilsonMultiplicity() {
        RationalMatrix s2=FiniteAlgebraFieldAction.wilsonOrderingAverageCertificate(0);
        row(s2,0,2,4,4,4,1,1); assertEquals(q(1),s2.get(1,5));
        for(int v:new int[]{1,2,5}) { RationalMatrix c=FiniteAlgebraFieldAction.wilsonOrderingAverageCertificate(v);
            assertEquals(q(3),c.get(0,0)); assertEquals(q(1),c.get(0,4)); assertEquals(q(1),c.get(0,5)); assertEquals(q(1),c.get(1,0));
            assertEquals(Rational.of(3,2),c.get(1,1)); assertEquals(Rational.of(3,2),c.get(1,2)); assertEquals(Rational.of(9,20),c.get(1,3)); assertEquals(Rational.of(9,20),c.get(1,4)); assertEquals(q(1),c.get(1,5)); }
        RationalMatrix s4=FiniteAlgebraFieldAction.wilsonOrderingAverageCertificate(4);
        row(s4,0,4,7,30,65,1,1); assertEquals(q(1),s4.get(1,0)); assertEquals(Rational.of(41,20),s4.get(1,1)); assertEquals(Rational.of(12,5),s4.get(1,2)); assertEquals(q(1),s4.get(1,5));
        assertEquals(q(2),s4.get(2,2)); assertEquals(q(3),s4.get(2,3)); assertEquals(q(4),s4.get(2,4)); assertEquals(q(5040),s4.get(2,5));
        assertEquals(s4,viaDao("wilsonOrderingAverageCertificate",vec(4)));
        assertEquals(s4,viaTwoTier("wilsonOrderingAverageCertificate",vec(4)));
    }
    /** Task207/208: rank M_d = floor(d/2)+floor((d-1)^2/4) = floor(d^2/4), with the sigma-eigenspace certificate. */
    @Test public void task207FoliatedMoveRankTheoremAllTestedDimensions() {
        for(int d=2;d<=12;d++) { RationalMatrix c=FiniteAlgebraFieldAction.cdtFoliatedMoveRankTheorem(d);
            row(c,0,d,d+d*(d+1)/2,d+(d+1)*d*(d-1)/6,d/2,(d-1)*(d-1)/4,d*d/4);
            row(c,1,1,1,1,(d-1)*(d-1)/4,1,d+d*(d+1)/2-d*d/4);
            if(d<=8) assertEquals(FiniteAlgebraFieldAction.cdtFoliatedMoveLawGeneral(d).get(0,3),c.get(0,5)); }
        RationalMatrix c4=FiniteAlgebraFieldAction.cdtFoliatedMoveRankTheorem(4);
        assertEquals(c4,viaDao("cdtFoliatedMoveRankTheorem",vec(4))); assertEquals(c4,viaTwoTier("cdtFoliatedMoveRankTheorem",vec(4)));
    }
    /** Task213/214: certified exact census (modular Pfaffian with Hadamard lift), Catalan count, mean 2^{-k}, twin lemma. */
    @Test public void task213PfaffianCensusAndTwinLemma() {
        long[][] expect={{1,0,0,1},{2,1,0,1},{3,0,0,6},{4,7,1,16},{5,0,0,120},{6,135,45,540},{7,0,0,5040},{8,5292,2772,32256}};
        for(long[] e:expect) { RationalMatrix c=FiniteCausalSet.pauliJordanModularCensus((int)e[0]);
            row(c,0,e[0],e[1],e[2],e[3],1,1,1,1,1);
            if(e[0]<=8) { RationalMatrix ex=FiniteCausalSet.pauliJordanPfaffianDistribution((int)e[0]); int r=(int)e[0]-1;
                assertEquals(ex.get(r,1),c.get(0,1)); assertEquals(ex.get(r,2),c.get(0,2)); assertEquals(ex.get(r,3),c.get(0,3)); } }
        RationalMatrix c6=FiniteCausalSet.pauliJordanModularCensus(6);
        assertEquals(c6,viaDao("cstTwoOrderPfaffianModularCensus",vec(6))); assertEquals(c6,viaTwoTier("cstTwoOrderPfaffianModularCensus",vec(6)));
    }
    @Test public void task214CertifiedCensusAtTen() {
        RationalMatrix c=FiniteCausalSet.pauliJordanModularCensus(10);
        row(c,0,10,359100,245700,3024000,1,1,1,1,1);
        assertEquals(q(604800),c.get(0,1).add(c.get(0,2)));   // = C_5 (5!)^2 = 42*14400
    }
    /** Task215/216: exact Pf(A_U) = det(iK_U), gauge invariance, sign = (-1)^{n_-}, link independence on forests. */
    @Test public void task215ExactGaugedPfaffianIdentity() {
        int[][] perms={{0,1,2,3},{0,2,1,3,4},{0,1,2,3,4,5},{1,3,0,2,5,4},{1,0,2},{0,1}};
        for(int k=0;k<perms.length;k++) for(int seed=0;seed<3;seed++) {
            RationalMatrix c=FiniteCausalSet.u1GaugedPauliJordanCertificate(perms[k],seed,8);
            assertEquals(q(1),c.get(0,5)); assertEquals(q(1),c.get(1,1)); assertEquals(q(1),c.get(2,2));
            if(c.get(0,3).signum()!=0) assertEquals(q(1),c.get(1,4)); }
        // forest (star 0<2, 1<2): link-independent (here det = 0 for every link field)
        RationalMatrix star=FiniteCausalSet.u1GaugedPauliJordanCertificate(new int[]{1,0,2},4,8);
        assertEquals(q(0),star.get(2,1)); assertEquals(star.get(1,2),star.get(0,3)); assertEquals(q(0),star.get(1,5));
        // odd N: trivial links force det = 0, U(1) links do not (Session 17 claim, now exact)
        RationalMatrix odd=FiniteCausalSet.u1GaugedPauliJordanCertificate(new int[]{0,2,1,3,4},2,8);
        assertEquals(q(0),odd.get(1,2)); assertTrue(odd.get(0,3).signum()!=0);
        // complete 6-chain: the parity changes along a path of link fields (spectral-flow walls)
        RationalMatrix chain=FiniteCausalSet.u1GaugedPauliJordanCertificate(new int[]{0,1,2,3,4,5},3,8);
        assertEquals(q(10),chain.get(2,1)); assertTrue(chain.get(1,5).signum()>0);
        long[] in={3,8,0,1,2,3,4,5};
        assertEquals(chain,viaDao("cstU1GaugedPauliJordanCertificate",vec(in))); assertEquals(chain,viaTwoTier("cstU1GaugedPauliJordanCertificate",vec(in)));
    }
    /** Task218: corrected CFS sign: Q_S <= 0 at minimisers, strict chirality iff Q_S < 0; and the exact n=1 identity Q_B = 2 Q_S. */
    @Test public void task218MirrorMixtureSignAndBoundednessIdentity() {
        Random r=new Random(18); int neg=0,pos=0,zero=0;
        for(int t=0;t<300;t++) { int k=2+r.nextInt(3); Rational[][] tab=new Rational[k][5];
            for(int i=0;i<k;i++) { int vx=r.nextInt(7)-3,vy=r.nextInt(7)-3,vz=r.nextInt(7)-3; int n2=vx*vx+vy*vy+vz*vz; if(n2==0) { vz=1; n2=1; } int aa=r.nextInt(3)-1; if(aa*aa>n2) aa=0;
                tab[i]=new Rational[]{q(1+r.nextInt(3)),q(aa),q(vx),q(vy),q(vz)}; }
            FiniteCausalFermionSystem m=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(tab));
            RationalMatrix g=m.hermitianMirrorEnergyGap(); Rational s=g.get(0,0),sc=g.get(0,1),sm=g.get(0,2),qs=g.get(0,3),qb=g.get(1,3);
            assertEquals(s,sc); assertEquals(g.get(1,0),g.get(1,1));
            // definition and the mixture identity S(mix) = S/2 + S(conj)/2 - Q_S/4
            assertEquals(qs,s.multiply(q(2)).add(sc.multiply(q(2))).subtract(sm.multiply(q(4))));
            assertEquals(sm,s.add(sc).multiply(Rational.of(1,2)).subtract(qs.multiply(Rational.of(1,4))));
            // minimiser inequality: Q_S > 0 means the mixture has STRICTLY lower action, so rho cannot be a minimiser over a convex class
            if(qs.signum()>0) assertTrue(sm.compareTo(s)<0);
            if(qs.signum()<0) assertTrue(sm.compareTo(s)>0);   // strict energetic chirality
            // exact n=1 identity (P4): B(x,y)-B(x,conj y) = 2 [L(x,y)-L(x,conj y)] pairwise, hence Q_B = 2 Q_S
            assertEquals(qb,qs.multiply(q(2)));
            if(qs.signum()<0) neg++; else if(qs.signum()>0) pos++; else zero++; }
        assertTrue(neg>0 && pos>0 && zero>0);
        // equality case: a real (conjugation-invariant) measure has Q_S = 0
        RationalMatrix real=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(new Rational[][]{{q(1),q(0),q(1),q(0),q(2)},{q(2),q(1),q(-2),q(0),q(1)}})).hermitianMirrorEnergyGap();
        assertEquals(q(0),real.get(0,3)); assertEquals(q(0),real.get(1,3));
    }
    /** Task224: explicit su(2) and su(3) on so(8) minus g2 with Killing-normalised Casimirs 3/8 (doublets) and 4/9 (triplets). */
    @Test public void task224CanonicalSu2RepresentationCertificate() {
        RationalMatrix c=FiniteAlgebraFieldAction.octonionColourSu2RepresentationCertificate();
        row(c,0,14,8,5,3,2,1); row(c,1,3,12,1,12,1,1);
        row(c,2,1,1,1,2,1); assertEquals(Rational.of(9,2),c.get(2,5));
        assertEquals(c,viaDao("octonionColourSu2RepresentationCertificate",vec(1)));
    }
}
