package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.representation.ChargeFamilyClassifier;
import mathematics.topology.FiniteCausalSet;
import org.junit.Test;

import java.util.*;

import static org.junit.Assert.*;

/** Session 43 (T969+): ordinary versus alternative order zero, the Dixon colour/weak/abelian lattice and its derived charge family,
 * the exact charge-family classifier (with Standard-Model content only as a supplied CONTROL), octonion triality, edge-length
 * simplex metrics and CDT Wick thresholds, the CST Benincasa-Dowker operator and 2D-order orientation realizers. All through the
 * registered typed flows. Nothing here is a physical identification. */
public class Task969PlusSession43Test {
    static RationalVector v(long... a){Rational[] r=new Rational[a.length];for(int i=0;i<a.length;i++)r[i]=Rational.of(a[i]);return new RationalVector(r);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void row(RationalMatrix c,int r,long... values){
        for(int j=0;j<values.length;j++) if(!c.get(r,j).equals(Rational.of(values[j]))) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c));
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int i=0;i<c.rows();i++){b.append('\n'); for(int j=0;j<c.columns();j++) b.append(c.get(i,j)).append(' ');} return b.toString();}
    static RationalMatrix mat(long[][] a,int width){ Rational[][] r=new Rational[a.length][width]; for(int i=0;i<a.length;i++){ Arrays.fill(r[i],Rational.ZERO); for(int j=0;j<a[i].length;j++) r[i][j]=Rational.of(a[i][j]); } return new RationalMatrix(r); }
    static RationalMatrix order(FiniteCausalSet c){ int n=c.size(); Rational[][] a=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=c.precedes(i,j)?Rational.ONE:Rational.ZERO; return new RationalMatrix(a); }
    static Set<String> rows(RationalMatrix c,int from,int to){ Set<String> s=new HashSet<>(); for(int r=from;r<to;r++){ StringBuilder b=new StringBuilder(); for(int j=0;j<c.columns();j++) b.append(c.get(r,j)).append(','); s.add(b.toString()); } return s; }
    static String key(long... a){ StringBuilder b=new StringBuilder(); for(long x:a) b.append(x).append(','); return b.toString(); }

    @Test public void t969OrdinaryAndAlternativeOrderZeroOnActualTables(){
        ConcreteMathematics m=new ConcreteMathematics();
        // [n, alternative, flexible, dim associator span, dim D_ord, dim D_alt, dim left nucleus, dim flexible nucleus]
        row(get(DAOModuleFlow.alternativeOrderZeroCertificate(m,v(5))),0,4,1,1,0,0,0,4,4);      // H: associative control, both defects vanish
        row(get(DAOModuleFlow.alternativeOrderZeroCertificate(m,v(6))),0,8,1,1,0,0,0,8,8);      // C x H
        RationalMatrix o=get(DAOModuleFlow.alternativeOrderZeroCertificate(m,v(0)));
        row(o,0,8,1,1,7,21,0,1,8); row(o,1,42,0,64,1,1,1,1,0);                                     // O: D_ord = 21 but D_alt = 0 (relaxed identity holds, ordinary fails)
        row(get(DAOModuleFlow.alternativeOrderZeroCertificate(m,v(1))),0,16,1,1,14,42,0,2,16);  // C x O alternative
        RationalMatrix ho=get(DAOModuleFlow.alternativeOrderZeroCertificate(m,v(2)));
        row(ho,0,32,0,0,28,336,126,4,4); row(ho,1,672,252,1024,1,1,1,1,2);                        // H x O not flexible: D_alt = 126, flexible nucleus = H
        RationalMatrix dx=get(DAOModuleFlow.alternativeOrderZeroCertificate(m,v(3)));
        row(dx,0,64,0,0,56,672,252,8,8); row(dx,1,2688,1008,4096,1,1,1,1,3);                      // Dixon: alternative order zero FAILS too (252), nucleus C x H
        RationalMatrix tt=get(DAOModuleFlow.alternativeOrderZeroCertificate(m,v(4)));
        row(tt,0,128,0,0,112,3840,1872,16,16); row(tt,1,10752,5088,16384,1,1,1,1,4);             // Two-Tier: both defects nonzero; nucleus 16
        try { get(DAOModuleFlow.alternativeOrderZeroCertificate(m,v(9))); fail("invalid code accepted"); } catch(RuntimeException e) { assertTrue(e instanceof MathFailure||e.getCause() instanceof MathFailure||e.getMessage()!=null); }
    }

    @Test public void t970DixonColourWeakLatticeChiralSplitAndDerivedChargeFamily(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix c=get(DAOModuleFlow.dixonWeakColourLatticeCertificate(m,v(3)));
        row(c,0,14,8,8,1,0,2,48,3);          // Der(O_T)=g2 (14), stab(e_u)=su3 (8, compact, centreless), Casimir {0, lambda}, 48-dim non-singlet part
        row(c,1,3,1,3,8,3,16,48,1);          // L_H: su(2) with ONE Casimir eigenvalue 3/8 (pure doublets); ad_H: 16 singlets + 48 (triplets), ratio 8/3
        row(c,2,1,1,1,1,96,3,1,1);           // colour commutes with L_H, R_H, J; commutant(colour+L_H)=96, centre 3, skew centre 1 (zero on colour singlets)
        row(c,3,1,1,1,32,32,1,6,32);         // Gamma^2=1 commuting; W=L_H P+ closes su(2), 32 doublet dims; Gamma_1..3 conjugate in commutant
        row(c,4,60,6,1,6);                   // commutant(colour,W,Gamma,J)=60, skew centre 6, all scalar on blocks
        row(c,5,1,0,2,1,2,8); row(c,6,3,1,2,1,1,12); row(c,7,3,-1,2,1,1,12);   // P+: 2(1,2) + (3,2) + (3bar,2)
        row(c,8,1,0,1,-1,4,8); row(c,9,3,1,1,-1,2,12); row(c,10,3,-1,1,-1,2,12); // P-: 4(1,1) + 2(3,1) + 2(3bar,1)
        RationalMatrix f=get(DAOModuleFlow.dixonDerivedChargeFamily(m,v(3)));
        row(f,0,6,0,3,3,0,0,ChargeFamilyClassifier.HIGHER_THREE_PLANES,6,3,0);    // 6-dim derived family, rank-3 linear anomaly, cubic = l1 l2 l3
        for(int r=1;r<=6;r++) assertEquals("q[(1,2)+] = q[(1,1)-] on every surviving charge",f.get(r,0),f.get(r,3));
        Set<String> planes=rows(f,1,7);
        assertTrue(planes.contains(key(0,1,-1,0,0,0,0,0,0,0))&&planes.contains(key(0,0,0,0,1,-1,0,0,0,0)));   // real plane q(3) = -q(3bar)
        assertTrue(planes.contains(key(3,-2,0,3,-2,0,0,0,0,0))&&planes.contains(key(3,0,-2,3,0,-2,0,0,0,0)));  // colour-type-only plane
        try { get(DAOModuleFlow.dixonWeakColourLatticeCertificate(m,v(8))); fail("u=8 accepted"); } catch(RuntimeException e) { assertNotNull(e); }
    }

    static final long[][] SM_ONE_GENERATION={{1,3,1,2,1,1,0},{1,1,0,2,1,1,0},{1,3,1,1,-1,1,0},{1,3,1,1,-1,1,0},{1,1,0,1,-1,1,0}}; // Q, L, u_R, d_R, e_R (SUPPLIED CONTROL)
    static final long[] NU_R={1,1,0,1,-1,1,0};
    static final long[][] YUKAWA={{2,0,-1,3,1,0,1},{2,0,-1,2,1,0,-1},{2,1,-1,4,1,0,1},{2,1,-1,5,1,0,-1}}; // Qbar H d, Qbar H~ u, Lbar H e, Lbar H~ nu
    static long[][] cat(long[][]... parts){ List<long[]> l=new ArrayList<>(); for(long[][] p:parts) l.addAll(Arrays.asList(p)); return l.toArray(new long[0][]); }

    @Test public void t975ChargeClassifierControlsYukawaAndMajoranaSelection(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix a=get(DAOModuleFlow.chargeFamilyClassification(m,mat(SM_ONE_GENERATION,7)));
        row(a,0,5,0,3,2,0,0,ChargeFamilyClassifier.BINARY_RAYS,3);           // anomalies alone: three rational rays
        Set<String> rays=rows(a,1,4);
        assertTrue(rays.contains(key(1,-3,4,-2,-6,0,0,0,0,0))&&rays.contains(key(1,-3,-2,4,-6,0,0,0,0,0))&&rays.contains(key(0,0,1,-1,0,0,0,0,0,0)));
        RationalMatrix b=get(DAOModuleFlow.chargeFamilyClassification(m,mat(cat(SM_ONE_GENERATION,new long[][]{YUKAWA[0],YUKAWA[1],YUKAWA[2]}),7)));
        row(b,0,5,1,5,1,0,0,ChargeFamilyClassifier.RAY_OK,1); row(b,1,1,-3,4,-2,-6);                          // + Yukawas: unique hypercharge ray
        RationalMatrix c=get(DAOModuleFlow.chargeFamilyClassification(m,mat(cat(SM_ONE_GENERATION,new long[][]{NU_R},YUKAWA),7)));
        row(c,0,6,1,5,2,0,0,ChargeFamilyClassifier.PLANE_IDENTICALLY,2);                                      // + nu_R Dirac: (Y, B-L) plane, cubic identically 0
        RationalMatrix d=get(DAOModuleFlow.chargeFamilyClassification(m,mat(cat(SM_ONE_GENERATION,new long[][]{NU_R},YUKAWA,new long[][]{{3,5,0,0,0,0,0}}),7)));
        row(d,0,6,1,6,1,0,0,ChargeFamilyClassifier.RAY_OK,1); row(d,1,1,-3,4,-2,-6,0);                       // Majorana channel on nu_R selects the ray
        RationalMatrix w=get(DAOModuleFlow.chargeFamilyClassification(m,mat(new long[][]{{1,1,0,2,1,1,0}},7)));
        row(w,0,1,0,1,0,0,1,ChargeFamilyClassifier.NO_NONZERO);                                               // a lone doublet: Witten parity odd, no charge
        RationalMatrix z=get(DAOModuleFlow.chargeFamilyClassification(m,mat(new long[][]{{1,3,1,1,1,1,0}},7)));
        row(z,0,1,0,1,0,1,0,ChargeFamilyClassifier.NO_NONZERO);                                               // SU(3)^3 = 1 reported
        for(long[][] bad:new long[][][]{{{1,2,0,2,1,1,0}},{{1,3,1,3,1,1,0}},{{4,0,0,0,0,0,0}},{{1,1,0,2,1,0,0}}})
            try { get(DAOModuleFlow.chargeFamilyClassification(m,mat(bad,7))); fail("invalid content accepted"); } catch(RuntimeException e) { assertNotNull(e); }
    }

    @Test public void t971OctonionTrialityAndGenerationScope(){
        RationalMatrix c=get(DAOModuleFlow.octonionTrialityCertificate(new ConcreteMathematics(),v(1)));
        row(c,0,28,6,1,1,14,1);              // tri(O)=so(8), S3 of slot maps (one flag pattern each), Der(O) diagonal
        row(c,1,1,2,0,5,1,1,14,14);          // theta = (1,2,0; flags 101): order 3, fixed 14, omega part 14
        row(c,2,1,24,1,1,8,16,1);            // fixed subalgebra = g2; sigma on O^3: fixed 8, one non-trivial 16 (complex pair), commutes with g2
        row(c,3,2,8,8,8,2,8,1);              // slot representations pairwise inequivalent: theta is outer
        row(c,4,2,3,1,1,1,1);                // 2 cycles, 3 transpositions; cyclic shifts of n copies commute with so(8) for n=1..4 (no n selected)
        try { get(DAOModuleFlow.octonionTrialityCertificate(new ConcreteMathematics(),v(2))); fail(); } catch(RuntimeException e) { assertNotNull(e); }
    }

    @Test public void t976T977EdgeLengthMetricsWhitneyMassAndCdtWickThresholds(){
        ConcreteMathematics m=new ConcreteMathematics();
        long[][] expected={{2,1,1,4},{2,2,1,4},{3,1,1,3},{3,2,1,2},{3,3,1,3},{4,1,3,8},{4,2,7,12},{4,3,7,12},{4,4,3,8}};
        for(long[] e:expected){ RationalMatrix c=get(DAOModuleFlow.cdtWickRotationThreshold(m,v(e[0],e[1]))); row(c,0,e[0],e[1],e[2],e[3]); row(c,0,e[0],e[1],e[2],e[3],c.get(0,4).numerator().longValue(),c.get(0,5).numerator().longValue(),1,1); row(c,1,1,e[0]-1,1); assertEquals(1,c.get(1,4).signum()); }
        RationalMatrix w=get(DAOModuleFlow.simplexEdgeWhitneyCertificate(m,v(2,1,1,1)));
        assertEquals(Rational.of(3,4),w.get(0,1)); assertEquals(Rational.of(3,16),w.get(0,2)); row(w,0,2); assertEquals(Rational.ONE,w.get(0,5));
        assertEquals(Rational.of(4,3),w.get(1,0)); assertEquals(Rational.of(-2,3),w.get(1,1)); assertEquals(Rational.of(5,9),w.get(4,0)); assertEquals(Rational.of(1,4),w.get(7,1));
        assertEquals(Rational.of(3),w.get(0,7)); assertEquals(Rational.ZERO,w.get(0,6));                       // Whitney mass positive definite
        RationalMatrix l=get(DAOModuleFlow.simplexEdgeWhitneyCertificate(m,v(2,-1,-1,1)));
        row(l,0,2); assertEquals(Rational.of(-5,4),l.get(0,1)); assertEquals(Rational.ONE,l.get(0,3)); assertEquals(Rational.ZERO,l.get(0,5)); assertEquals(Rational.ONE,l.get(0,6)); // Lorentzian: indefinite
        RationalVector d4=DAOModuleFlow.equilateralReggeDeficit(m,v(4)).<RationalVector>collectAlgebraItems().get(0).getResult();
        assertEquals(Rational.of(4),d4.get(2)); assertEquals(Rational.of(4),d4.get(3)); assertEquals(Rational.ONE,d4.get(4));
        RationalVector d3=DAOModuleFlow.equilateralReggeDeficit(m,v(3)).<RationalVector>collectAlgebraItems().get(0).getResult();
        assertEquals(Rational.of(5),d3.get(3));
        try { get(DAOModuleFlow.simplexEdgeWhitneyCertificate(m,v(2,1,1,4))); fail("degenerate simplex accepted"); } catch(RuntimeException e) { assertNotNull(e); }
        try { get(DAOModuleFlow.cdtWickRotationThreshold(m,v(4,5))); fail(); } catch(RuntimeException e) { assertNotNull(e); }
    }

    @Test public void t978BenincasaDowkerActionOperatorAndIndex(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix ch=get(DAOModuleFlow.cstBenincasaDowkerCertificate(m,order(FiniteCausalSet.chain(5))));
        row(ch,0,5,4,3,2,1,5,4,10); row(ch,1,1,5,5,0,0,0,1,5); row(ch,2,3,2,0,-1);   // chain: S_2D = N; B = -2 + nilpotent, invertible, index 0
        RationalMatrix an=get(DAOModuleFlow.cstBenincasaDowkerCertificate(m,order(FiniteCausalSet.antichain(4))));
        row(an,0,4,0,0,0,0,4,4,0); row(an,1,1,4,4,0,0,0,0,4);
        RationalMatrix di=get(DAOModuleFlow.cstBenincasaDowkerCertificate(m,order(FiniteCausalSet.causalDiamond(2))));
        row(di,0,15,20,12,12,2,-1,-73,55); row(di,1,1,15,15,0,0,0,1,15); row(di,2,7,8,0,-1);
        for(int seed=0;seed<6;seed++){ int[] p=new int[7]; for(int i=0;i<7;i++) p[i]=(i*(seed+1)+seed)%7; FiniteCausalSet c=FiniteCausalSet.twoDimensionalOrder(p);
            RationalMatrix r=get(DAOModuleFlow.cstBenincasaDowkerCertificate(m,order(c))); assertEquals(Rational.ONE,r.get(1,0)); assertEquals(Rational.of(7),r.get(1,1)); assertEquals(Rational.ZERO,r.get(1,5)); }
    }

    @Test public void t979OrientationRealizersOfTwoDimensionalOrders(){
        ConcreteMathematics m=new ConcreteMathematics();
        row(get(DAOModuleFlow.cstOrientationRealizerCertificate(m,v(1,3,0,2))),0,4,5,1,1,1,0,1,0);  // rigid prime order: unique realizer, mirror isomorphic, no internal reversal
        row(get(DAOModuleFlow.cstOrientationRealizerCertificate(m,v(1,0,3,2))),0,4,4,2,1,4,1,1,0);  // decomposable: two realizers, an automorphism reverses orientation
        row(get(DAOModuleFlow.cstOrientationRealizerCertificate(m,v(0,1,2))),0,3,1,1,1,1,1,1,1);     // chain
        int[] p={0,1,2,3,4,5}; do { RationalMatrix c=get(DAOModuleFlow.cstOrientationRealizerCertificate(m,v(Arrays.stream(p).asLongStream().toArray()))); assertEquals(Rational.ONE,c.get(0,3)); assertTrue(c.get(0,2).signum()>0); } while(next(p));
        try { get(DAOModuleFlow.cstOrientationRealizerCertificate(m,v(0,0,1))); fail(); } catch(RuntimeException e) { assertNotNull(e); }
    }
    static boolean next(int[] a){ int i=a.length-2; while(i>=0&&a[i]>=a[i+1]) i--; if(i<0) return false; int j=a.length-1; while(a[j]<=a[i]) j--; int t=a[i]; a[i]=a[j]; a[j]=t; for(int l=i+1,r=a.length-1;l<r;l++,r--){ t=a[l]; a[l]=a[r]; a[r]=t; } return true; }
}
