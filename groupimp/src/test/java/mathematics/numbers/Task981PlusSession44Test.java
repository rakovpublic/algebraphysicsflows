package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import static org.junit.Assert.*;

/** Session 44 (T981+): Dixon module categories, polarisation classification, split-bimodule obstruction, Two-Tier gauge lattice,
 * non-abelian anomaly cubic, Z_n-equivariant finite Dirac index and generation criteria, explicit CDT complexes (Kahler-Dirac index,
 * fold defects, 2D spin transport), oriented CST fibres, the exact 2D BD ensemble, Riordan blocking of the strip transfer and real-type
 * Dirac moduli. All through the registered typed flows. Nothing here is a physical identification. */
public class Task981PlusSession44Test {
    static RationalVector v(long... a){Rational[] r=new Rational[a.length];for(int i=0;i<a.length;i++)r[i]=Rational.of(a[i]);return new RationalVector(r);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void row(RationalMatrix c,int r,long... values){
        for(int j=0;j<values.length;j++) if(!c.get(r,j).equals(Rational.of(values[j]))) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c));
    }
    static void rowS(RationalMatrix c,int r,String... values){
        for(int j=0;j<values.length;j++) { String[] p=values[j].split("/"); Rational e=p.length==1?Rational.of(Long.parseLong(p[0])):Rational.of(Long.parseLong(p[0]),Long.parseLong(p[1]));
            if(!c.get(r,j).equals(e)) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c)); }
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int i=0;i<c.rows();i++){b.append('\n'); for(int j=0;j<c.columns();j++) b.append(c.get(i,j)).append(' ');} return b.toString();}
    static void rejects(Runnable r){ try { r.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }

    @Test public void t981DixonModuleCategoriesAndRationalConstituents(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix c=get(DAOModuleFlow.dixonModuleCategoryCertificate(m,v(3)));
        row(c,0,64,8,8,1,2,512,1,16);      // Comm(L_T) = R_{N_R} (8 = M2(Q(i))), Env_L = M16(Q(i)) (512), *-closed
        row(c,1,2,1,2048,1,32,32,1,1);     // bimodule endomorphisms Q(i); M(T) = End_Q(i)(T); S+- of dim 32, Gamma in Comm(L_T)
        row(c,2,2,512,1,1,1,24,8,1);       // S+ simple (Comm = Q(i)), S+ ~ S-, pure doublets, colour 24 + 8 on S+
        row(c,3,1,1,-1,1,0,1,1,1);         // Cl(0,7) on T and on the twist T^sigma, opposite volume signs, Hom_LA(T,T^sigma)=0
        row(c,4,6,3,4,1,1,16,512,8);       // colour on O_T: Q-constituents 1+1+6; H_Q division (Schur index 2), split by Q(i); k_min = 16
        row(c,5,1,1,6); row(c,6,1,1,2);    // constituent dims and endomorphism dims (Q, Q, Q(i))
        rejects(() -> get(DAOModuleFlow.dixonModuleCategoryCertificate(m,v(0))));
        rejects(() -> get(DAOModuleFlow.dixonModuleCategoryCertificate(m,v(3,4))));
    }

    @Test public void t982SplitBimoduleAssociatorIdeals(){
        ConcreteMathematics m=new ConcreteMathematics();
        row(get(DAOModuleFlow.splitBimoduleOrderZeroCertificate(m,v(5))),0,4,0,0,4,0,0,4,5);         // H associative control: everything survives
        row(get(DAOModuleFlow.splitBimoduleOrderZeroCertificate(m,v(0))),0,8,7,8,0,0,0,8,0);         // O: ordinary image 0, alternative image 8
        row(get(DAOModuleFlow.splitBimoduleOrderZeroCertificate(m,v(1))),0,16,14,16,0,0,0,16,1);
        row(get(DAOModuleFlow.splitBimoduleOrderZeroCertificate(m,v(2))),0,32,28,32,0,28,32,0,2);    // H x O: both images 0
        row(get(DAOModuleFlow.splitBimoduleOrderZeroCertificate(m,v(3))),0,64,56,64,0,56,64,0,3);    // Dixon: both images 0
        rejects(() -> get(DAOModuleFlow.splitBimoduleOrderZeroCertificate(m,v(9))));
    }

    @Test public void t982TwoTierSplitBimodule(){
        ConcreteMathematics m=new ConcreteMathematics();
        row(get(DAOModuleFlow.splitBimoduleOrderZeroCertificate(m,v(4))),0,128,112,128,0,112,128,0,4);
    }

    @Test public void t996To998PolarisationClassification(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix a=get(DAOModuleFlow.dixonPolarisationClassification(m,v(0,0,1,0)));
        row(a,0,1,1,32,1,1,1,1,1); row(a,1,4,2,1,1,1,1,1,1);   // T970 Gamma_3; quadric tangent 4, orthogonal S^2 (2), Sp(1) transitive, Gamma_{-u} = -Gamma_u
        RationalMatrix b=get(DAOModuleFlow.dixonPolarisationClassification(m,q(Rational.of(3,5),Rational.of(4,5),Rational.ZERO,Rational.ZERO)));
        row(b,0,1,1,32,1,1,1,0,1); row(b,1,4,2,1,1,1,1,1,1);  // another point of S^2: equally admissible, colour does not select
        RationalMatrix t=get(DAOModuleFlow.dixonPolarisationClassification(m,v(0,0,1,2)));
        row(t,0,1,1,32,1,1,0,0,1); row(t,1,4,1,1,1,1,1,1,1);  // non-orthogonal involution (t != 0): admissible E-splitting, not symmetric
        rejects(() -> get(DAOModuleFlow.dixonPolarisationClassification(m,v(1,1,1))));
    }

    @Test public void t986To989TwoTierGaugeLattice(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix c=get(DAOModuleFlow.twoTierGaugeLatticeCertificate(m,v(3)));
        row(c,0,14,6,8,4,0,4,4,3);         // g2^alpha = so(4) (6); stab(e3) cap g2^alpha = 4: only 4 colour directions lift as TT derivations
        row(c,1,8,1,1,1,1,0,1,0);          // non-derivation lift C(D): su(3) (8), commutes with L_H, J, R_H, L_u, not R_u; Phi conjugates; D+D misses L_u
        row(c,2,3,1,16,1,64,1,1,1);        // L_H pure doublets on TT; right nucleus 16; Gamma lifts; P+ rank 64
        row(c,3,16,48,16,48,1);            // content = doubled Dixon content
        rejects(() -> get(DAOModuleFlow.twoTierGaugeLatticeCertificate(m,v(8))));
    }

    @Test public void t1002NonAbelianAnomalyCubic(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix c=get(DAOModuleFlow.nonAbelianAnomalyCertificate(m,v(3)));
        row(c,0,17,8,3,6,1,69,1,1);        // g = colour + weak + 6 abelian; Inv_3(g) = 69 = 1 + 12 + 56
        row(c,1,1,0,1,1,3,1,8,1);          // colour^3, weak^3, colour-weak-X vanish; linear abelian conditions rank 3; 8 doublets (no Witten anomaly)
        row(c,2,0,0,0,-2,0,0);
        rowS(c,3,"-1/2","-1/2","0","-3/2","0","-3/2");
        row(c,4,-16,0,0,-48,0,0);
        row(c,5,3,1,0,0);                  // 3-dim linear kernel, cubic a single monomial there (union of planes), quadratic traces vectorlike
        rejects(() -> get(DAOModuleFlow.nonAbelianAnomalyCertificate(m,v(0))));
    }

    @Test public void t1007EquivariantIndexAndT1008GenerationCriteria(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix a=get(DAOModuleFlow.z3EquivariantDiracIndex(m,v(3,0,1,4,5,3)));
        row(a,0,3,24,0,1,1,1,0,0); row(a,1,0,0,0,0,0,1,0,0); row(a,2,1,0,0,0,0,1,0,0); row(a,3,2,0,0,0,0,1,0,0); row(a,4,24,1,1);
        RationalMatrix b=get(DAOModuleFlow.z3EquivariantDiracIndex(m,v(3,1,1,4,5,3)));
        row(b,0,3,24,6,1,1,1,18,0); row(b,1,0,18,0,18,18,1,1,0); row(b,2,1,0,0,0,0,1,1,0); row(b,3,2,0,0,0,0,1,1,0);
        RationalMatrix z=get(DAOModuleFlow.z3EquivariantDiracIndex(m,v(3,1,0,0,5,3)));   // D = 0: index unchanged (McKean-Singer)
        row(z,0,3,24,6,1,1,1,21,3); row(z,1,0,21,3,18,18,1,1,1);
        RationalMatrix g=get(DAOModuleFlow.generationSelectionCertificate(m,v(7)));
        row(g,0,7,8,1,6,2,3);
        row(g,1,1,1,1,1,0,0,0,0); row(g,2,2,1,1,1,0,0,0,0); row(g,3,3,1,1,1,1,1,1,1);
        row(g,4,4,1,1,1,0,1,0,0); row(g,6,6,1,1,1,1,1,1,0); row(g,7,7,1,1,1,0,1,0,0);
        rejects(() -> get(DAOModuleFlow.z3EquivariantDiracIndex(m,v(7,0,1,4,5,3))));
        rejects(() -> get(DAOModuleFlow.generationSelectionCertificate(m,v(0))));
    }

    @Test public void t1009To1012CdtComplexesIndexAndFold(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix s2=get(DAOModuleFlow.cdtKahlerDiracSlabCertificate(m,v(2,0,1)));
        row(s2,0,2,4,6,4,0,6,0,1); row(s2,1,1,0,1); row(s2,2,2,2,0,2,1,2,1); row(s2,4,2,0,2,1,0,1);   // S^2 slice: chi 2, no global fold, 1 defect
        RationalMatrix slab=get(DAOModuleFlow.cdtKahlerDiracSlabCertificate(m,v(2,1,2)));
        row(slab,0,3,8,22,12,8,20,0,1); row(slab,1,1,0,1); row(slab,3,4,4,4);
        RationalMatrix s2s1=get(DAOModuleFlow.cdtKahlerDiracSlabCertificate(m,v(2,2,3)));
        row(s2s1,0,3,12,48,36,0,72,0,1); row(s2s1,1,1,1,1,1); row(s2s1,2,0,2,2,0,1,0,1); row(s2s1,3,12,12,12);
        RationalMatrix s3=get(DAOModuleFlow.cdtKahlerDiracSlabCertificate(m,v(3,0,1)));
        row(s3,1,1,0,0,1); row(s3,4,0,1,0,0,0,1);                                                      // S^3 slice: chi 0, global fold allowed
        RationalMatrix four=get(DAOModuleFlow.cdtKahlerDiracSlabCertificate(m,v(3,1,2)));
        row(four,0,4,10,35,20,10,45,0,1); row(four,1,1,0,0,1); row(four,2,0,1,1,0,1,0,1); row(four,3,5,5,5,5);   // explicit 4D CDT slab, four causal types
        RationalMatrix torus=get(DAOModuleFlow.cdtKahlerDiracSlabCertificate(m,v(1,2,3)));
        row(torus,0,2,9,27,18,0,27,0,1); row(torus,1,1,2,1); row(torus,3,9,9);
        row(get(DAOModuleFlow.cdtSpinTransport2D(m,v(4,3))),0,12,0,0,1,0,1,0,0);
        row(get(DAOModuleFlow.cdtSpinTransport2D(m,v(5,4))),0,20,0,0,1,0,1,0,0);
        rejects(() -> get(DAOModuleFlow.cdtKahlerDiracSlabCertificate(m,v(4,0,1))));
        rejects(() -> get(DAOModuleFlow.cdtKahlerDiracSlabCertificate(m,v(2,2,2))));
    }

    @Test public void t1009FourDimensionalCdtTorusSlab(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix c=get(DAOModuleFlow.cdtKahlerDiracSlabCertificate(m,v(3,2,3)));
        row(c,0,4,15,75,60,0,150,0,1); row(c,1,1,1,0,1,1); row(c,2,0,2,2,0,1,0,1); row(c,3,15,15,15,15);
    }

    @Test public void t1013OrientedCstFibresAndT1014ExactBdEnsemble(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix a=get(DAOModuleFlow.cstOrientedFibreCertificate(m,v(1,0,3,2)));
        row(a,0,4,4,2,1,4,1,1,1); row(a,1,4,4,1,1,2,2,1,1);           // automorphisms reverse orientation: orientation not intrinsic
        RationalMatrix b=get(DAOModuleFlow.cstOrientedFibreCertificate(m,v(2,0,4,1,3)));
        row(b,0,5,2,1,1,1,2,1,1); row(b,1,4,5,1,1,2,2,1,0);           // rigid order: fibre = Z2-torsor, orientation is a genuine extra bit
        RationalMatrix c=get(DAOModuleFlow.cstOrientedFibreCertificate(m,v(1,3,0,5,2,4)));
        row(c,0,6,2,1,1,1,2,1,1); row(c,1,4,6,1,1,2,2,1,0);
        RationalMatrix e=get(DAOModuleFlow.cstBdExactEnsemble(m,v(8)));
        for(int n=1;n<=8;n++) assertEquals(Rational.ONE,e.get(n-1,1));  // E[S_2D] = 1 for every N
        rowS(e,3,"4","1","26/3","29/12","1/2","1/12","-6","6");
        rowS(e,7,"8","1","54347/840","2369/280","89/28","391/280","-34","42");
        rejects(() -> get(DAOModuleFlow.cstOrientedFibreCertificate(m,v(0,1,2,3,4,5,6))));
        rejects(() -> get(DAOModuleFlow.cstBdExactEnsemble(m,v(9))));
    }

    @Test public void t1021RiordanBlockingOfStripTransfer(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix c=get(DAOModuleFlow.stripRiordanBlockingCertificate(m,q(Rational.of(12),Rational.of(1,4),Rational.of(5),Rational.of(4))));
        rowS(c,0,"1","0","1/4","-1/4","1","1","1","1");
        rowS(c,1,"2","-1/15","4/15","-4/15","1","1","2","1");
        rowS(c,4,"5","-14/195","209/780","-209/780","1","1","2","1");
        assertEquals(Rational.of(4),c.get(5,0)); assertTrue(c.get(5,1).signum()>0); assertEquals(Rational.ONE,c.get(5,2));
        assertTrue(c.get(5,3).signum()!=0); assertEquals(Rational.ONE,c.get(5,4)); assertEquals(Rational.ONE,c.get(5,5));
        rejects(() -> get(DAOModuleFlow.stripRiordanBlockingCertificate(m,q(Rational.of(12),Rational.of(1,4),Rational.of(9),Rational.of(4)))));
    }

    @Test public void t999RealTypeDiracModuli(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix r2=get(DAOModuleFlow.realTypeDiracModuli(m,v(1,2)));
        row(r2,0,1,2,2,8,6,6,1,1); row(r2,1,1,8,6,6,1,-1,-1);           // M2(R): same moduli as M2(C)
        RationalMatrix h=get(DAOModuleFlow.realTypeDiracModuli(m,v(2,1)));
        row(h,0,2,1,2,8,6,6,1,1);                                        // H: same moduli as its envelope M2(C)
        RationalMatrix rch=get(DAOModuleFlow.realTypeDiracModuli(m,v(1,0,2,1,1,1)));
        row(rch,0,1,1,1,2,0,0,1,1); row(rch,1,0,1,1,2,0,0,1,1); row(rch,2,2,1,2,8,6,6,1,1); row(rch,3,3,12,6,6,1,-1,-1);
        rejects(() -> get(DAOModuleFlow.realTypeDiracModuli(m,v(3,1))));
    }
}
