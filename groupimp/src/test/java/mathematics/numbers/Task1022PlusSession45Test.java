package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import static org.junit.Assert.*;

/** Session 45 (T1022+): exact self-adjoint fibre (Task 8), CFS polarisation penalty (Task 9, CFS-A/B/C P3), native first-order Dirac /
 * scalar / coupling / Majorana sector (Tasks 27, 28, 32, 33), Lie-algebra-cohomology input of the BRST descent (Task 30), Two-Tier
 * abelian centraliser and anomaly re-run (Tasks 13, 14, 34, 31), independent Two-Tier derivation structure (Task 11), the native CDT
 * soldered carrier (Tasks 15, 17, 18, 19, 22, 4/20 CDT row) and the certified Wilson-Kahler-Dirac overlap gap (Task 41).
 * All through the registered typed flows. Nothing here is a physical identification. */
public class Task1022PlusSession45Test {
    static RationalVector v(long... a){Rational[] r=new Rational[a.length];for(int i=0;i<a.length;i++)r[i]=Rational.of(a[i]);return new RationalVector(r);}
    static Rational r(long a,long b){return Rational.of(a,b);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rowS(RationalMatrix c,int r,String... values){
        for(int j=0;j<values.length;j++) { String[] p=values[j].split("/"); Rational e=p.length==1?Rational.of(Long.parseLong(p[0])):Rational.of(Long.parseLong(p[0]),Long.parseLong(p[1]));
            if(!c.get(r,j).equals(e)) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c)); }
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int i=0;i<c.rows();i++){b.append('\n'); for(int j=0;j<c.columns();j++) b.append(c.get(i,j)).append(' ');} return b.toString();}
    static void rejects(Runnable r){ try { r.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();

    @Test public void t1022SelfAdjointFibreLorentzCone(){
        RationalMatrix in=get(DAOModuleFlow.dixonSelfAdjointFibre(M,q(r(2,1),r(1,1),r(1,2),r(1,1))));
        rowS(in,0,"8","4","1","1","1","1","1","1");          // Sym(Comm L_T) = span{1, R_iq} spin factor; fibre over S+ is a ray
        rowS(in,1,"3","7/4","1","64","0","0","1","64");       // Sylvester minors positive <-> exact 64x64 inertia (64,0,0)
        rowS(in,2,"1","1","1","2","0","1","1","1");
        RationalMatrix bd=get(DAOModuleFlow.dixonSelfAdjointFibre(M,v(5,3,4,0)));
        rowS(bd,1,"5","0","0","32","0","32","1","32");        // boundary ray: rank 32
        rowS(bd,2,"1","1","1","5","0","1","1","1");           // = 2 a0 P_u, a T997 polarisation projector
        RationalMatrix out=get(DAOModuleFlow.dixonSelfAdjointFibre(M,v(1,0,2,0)));
        rowS(out,1,"1","-3","0","32","32","0","1","64");      // outside the cone: indefinite (32,32)
        rejects(() -> get(DAOModuleFlow.dixonSelfAdjointFibre(M,v(1,0,0))));
    }

    static RationalVector octahedron(Rational b){ Rational z=Rational.ZERO,o=Rational.ONE,m=Rational.of(-1),s=r(1,6);
        return q(Rational.ONE,b,Rational.of(6),o,z,z,s,m,z,z,s,z,o,z,s,z,m,z,s,z,z,o,s,z,z,m,s); }
    @Test public void t1023CfsPolarisationPenalty(){
        RationalMatrix a=get(DAOModuleFlow.cfsPolarisationPenalty(M,octahedron(Rational.ZERO)));
        rowS(a,0,"16/3","1024/3","1","1","-1","0","16","1");  // b = 0: S = 16 a^4 / 3 at the octahedron
        rowS(a,1,"0","1/3","1","16/3","1","1","8","9");        // 2-design attains the bound; Jacobian rank 8, 9 flat directions
        rowS(a,2,"6","1","1","16","0","1","1","0");
        RationalMatrix b=get(DAOModuleFlow.cfsPolarisationPenalty(M,octahedron(r(1,3))));
        rowS(b,0,"512/243","143360/243","1","1","1/2","0","1024/81","1");
        RationalMatrix d=get(DAOModuleFlow.cfsPolarisationPenalty(M,q(Rational.ONE,r(1,3),Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ONE,Rational.ONE)));
        rowS(d,0,"1024/81","102400/81","1","1","1/2","0","1024/81","1");   // a single polarisation: S = 16 (a^2-b^2)^2
        RationalMatrix ap=get(DAOModuleFlow.cfsPolarisationPenalty(M,q(Rational.ONE,r(1,3),Rational.of(2),Rational.ZERO,Rational.ZERO,Rational.ONE,r(1,2),Rational.ZERO,Rational.ZERO,Rational.of(-1),r(1,2))));
        rowS(ap,0,"512/81");                                     // antipodal pair halves it: delta_u is never a minimiser
        RationalMatrix eq=get(DAOModuleFlow.cfsPolarisationPenalty(M,q(Rational.ONE,Rational.ONE,Rational.of(2),Rational.ZERO,Rational.ZERO,Rational.ONE,r(1,3),r(3,5),r(4,5),Rational.ZERO,r(2,3))));
        rowS(eq,0,"0","4096","1","1","1","1","0","1");          // a = b: L == 0, total degeneracy
        rejects(() -> get(DAOModuleFlow.cfsPolarisationPenalty(M,q(Rational.ONE,Rational.ZERO,Rational.ONE,Rational.ONE,Rational.ONE,Rational.ZERO,Rational.ONE)))); // |u| != 1
        rejects(() -> get(DAOModuleFlow.cfsPolarisationPenalty(M,q(Rational.ONE,Rational.of(2),Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ONE,Rational.ONE)))); // b > a
    }

    @Test public void t1029NativeDiracScalarCouplingsMajorana(){
        RationalMatrix c=get(DAOModuleFlow.nativeDiracScalarSector(M,v(3)));
        rowS(c,0,"2","1","1","1","1","1","1","1");   // first-order odd D = R_{iv}, v perp u: no fluctuations, breaks chiral weak only
        rowS(c,1,"6","1","6","3","3","2","64","1");   // chiral-weak orbit transverse; 3 neutral abelian directions, 2 of them anomaly-free
        rowS(c,2,"32","1","1","4","0","4","0","2");   // Majorana space 32 (Gamma-even), no real structure, 4 weights, minimal rank 2
        rowS(c,3,"4","0","0","1","20","1","1","2");   // every Majorana weight plane in K_lin is ONE anomaly-free plane: no unique ray
        rejects(() -> get(DAOModuleFlow.nativeDiracScalarSector(M,v(0))));
    }

    @Test public void t1028LieCohomologyDescent(){
        RationalMatrix c=get(DAOModuleFlow.lieCohomologyDescent(M,v(3)));
        rowS(c,0,"17","6","11","0","11","0","2","2");   // reductive, compact semisimple part, two absolutely simple ideals
        rowS(c,1,"8","1","3","1");
        rowS(c,2,"1","0","0","1","0","1","0","0","1");  // H*(su3): (1+t^3)(1+t^5)
        rowS(c,3,"1","0","0","1");                      // H*(su2): 1+t^3
        rowS(c,4,"22","22","37","37","2","1","69","69","1","1");
        rejects(() -> get(DAOModuleFlow.lieCohomologyDescent(M,v(8))));
    }

    @Test public void t1027TwoTierAbelianLattice(){
        RationalMatrix c=get(DAOModuleFlow.twoTierAbelianLattice(M,v(3)));
        rowS(c,0,"96","6","240","6","6","1","6","1");   // TT abelian family = Phi-transfer of the Dixon family (recomputed, then compared)
        rowS(c,1,"17","69","1","1","1","3","16","1");
        rowS(c,2,"3","1","0","0","1","2","1","0");   // K_lin 3, cubic = three linear forms, chiral form rank 2
        rowS(c,3,"16","8","8","4","4","1","0","0");     // Comm(L_TT) = 16, centre 4: polarisation variety S^2 x S^2
    }

    @Test public void t1027TwoTierDerivationStructure(){
        RationalMatrix c=get(DAOModuleFlow.twoTierDerivationStructure(M,v(0)));
        rowS(c,0,"13","26","26","1","1","0","1","12");  // full-Leibniz Der(B) = 13, Der(TT) = 26 reproduced independently
        rowS(c,1,"0","12","0","4","4","3","3","3");     // derived algebra compact, four 3-dim ideals
        rowS(c,2,"1","1","1","9","4","2","13","0");     // tier-even 9 / odd 4; all 13 annihilate u
        rejects(() -> get(DAOModuleFlow.twoTierDerivationStructure(M,v(1))));
    }

    @Test public void t1024NativeCdtSolderedCarrier(){
        RationalMatrix c=get(DAOModuleFlow.cdtNativeSolderedCarrier(M,q(Rational.ONE,r(3,4),Rational.ONE)));
        rowS(c,0,"1","3/4","3","1","1","3","1","1");          // Lorentzian (3,1) simplex, spacelike slice, Wick g_E positive
        rowS(c,1,"9/16","1","3/16","1","2","2","1","1");      // D square: so(V, g_E) splits over Q into two ideals
        rowS(c,2,"-1","1","1","1","1","-18","1","1");         // native quaternion algebra Q_eps; O_eps alternative
        rowS(c,3,"14","8","1","1","0","6","2","0");           // Der = 14, colour stab(l) = 8 compact; native C is Q(sqrt -2), weak does not commute with colour
        rowS(c,4,"3","1","1","0","1","4","1","16");           // T992-T994 on one carrier
        rowS(c,5,"3","1","9/2","1","1","1","1","3");          // native soldering W -> I_eps; relabelling covariance with epsilon flip
        RationalMatrix g=get(DAOModuleFlow.cdtNativeSolderedCarrier(M,q(Rational.ONE,Rational.ONE,Rational.ONE)));
        rowS(g,1,"11/16","0","5/16","1","2","1","2","1");     // alpha = 1: ideals only over Q(sqrt 11), Galois-conjugate
        RationalMatrix t=get(DAOModuleFlow.cdtNativeSolderedCarrier(M,q(Rational.of(2),r(1,6),Rational.of(-1))));
        rowS(t,1,"9/16","1","-5/16","0");                     // alpha = 1/6: the AJL continuation is not Euclidean, the foliation Wick rotation is
        rejects(() -> get(DAOModuleFlow.cdtNativeSolderedCarrier(M,q(Rational.of(5),Rational.ONE,Rational.ONE))));
        rejects(() -> get(DAOModuleFlow.cdtNativeSolderedCarrier(M,q(Rational.ONE,Rational.ONE,Rational.ZERO))));
    }

    @Test public void t1030WilsonOverlapGap(){
        RationalMatrix a=get(DAOModuleFlow.cdtWilsonOverlapGap(M,q(Rational.of(2),Rational.ONE,Rational.of(2),Rational.ONE,r(1,2),Rational.ZERO)));
        rowS(a,0,"3","70","2","2","1","1","1","1");
        rowS(a,1,"1","1/2","1/4","68","0","2","1","1");       // certified gap m^2 attained on harmonic cochains
        rowS(a,2,"-2","-2","1","2","1","2");                  // overlap index = -chi
        RationalMatrix b=get(DAOModuleFlow.cdtWilsonOverlapGap(M,q(Rational.of(2),Rational.ONE,Rational.of(2),Rational.ONE,Rational.of(2),r(1,3))));
        rowS(b,1,"1","2","7/4","70","0","0","1","1");         // 2 r m > 1: bound m/r - 1/(4 r^2), weight independent
        RationalMatrix t=get(DAOModuleFlow.cdtWilsonOverlapGap(M,q(Rational.ONE,Rational.of(2),Rational.of(3),r(1,2),r(3,2),Rational.ZERO)));
        rowS(t,2,"0","0","1","4","1","4");
        rejects(() -> get(DAOModuleFlow.cdtWilsonOverlapGap(M,q(Rational.of(2),Rational.ONE,Rational.of(2),Rational.ONE,Rational.ZERO,Rational.ZERO))));
    }
}
