package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.crystallography.PointGroup;
import mathematics.linear.*;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Session 30 (T861 soldering S_sol derived from an oriented Euclidean 4-space, T862 global SU(3)_n, T863 graded Dixon lifts, T865-T867, T874 crystal
 * bridge) through the typed flows. Expected values are the theorems / finite results of docs/audit/TASK861_PLUS_MATHEMATICAL_RESULTS.md and are
 * recomputed independently by tools/session30_controls.py (sympy construction of the soldered product, solved composition equations, own Dixon table);
 * they are not inputs of the operations. */
public class Task861PlusSession30Test {
    static RationalVector ints(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=Rational.of(x[i]); return new RationalVector(r); }
    static void row(RationalMatrix m,int r,long... v) { for(int c=0;c<v.length;c++) assertEquals("row "+r+" col "+c,Rational.of(v[c]),m.get(r,c)); }
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f) { return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }
    static RationalVector crystal(int eps,List<RationalMatrix> el) { long[] a=new long[2+9*el.size()]; a[0]=eps; a[1]=el.size(); int k=2;
        for(RationalMatrix r:el) for(int i=0;i<3;i++) for(int j=0;j<3;j++) a[k++]=r.get(i,j).numerator().longValueExact(); return ints(a); }
    static boolean orthogonal(List<RationalMatrix> el) { for(RationalMatrix r:el) if(!r.multiply(r.transpose()).equals(RationalMatrix.identity(3))) return false; return true; }
    /** Independent character count dim (R^3)^P+ + dim (Sym^2_0 R^3)^P+ over the proper rotations (basis-independent traces). */
    static Rational character(List<RationalMatrix> el) { Rational s=Rational.ZERO; int n=0; for(RationalMatrix r:el) { Rational d=r.determinant(); if(d.signum()<0) continue; n++;
            Rational t=Rational.ZERO,t2=Rational.ZERO; RationalMatrix r2=r.multiply(r); for(int i=0;i<3;i++) { t=t.add(r.get(i,i)); t2=t2.add(r2.get(i,i)); }
            s=s.add(t).add(t2.add(t.multiply(t)).divide(Rational.of(2))).subtract(Rational.ONE); } return s.divide(Rational.of(n)); }

    /** T861 (S_sol derived from (V, g, or) up to the equivariant sign on Lambda^2 and scales), T862 (SU(3)_n, centre acts faithfully on W, u -> -u
     * antilinear), T865 (Lambda^2_- is a second, commuting quaternion algebra not realised by octonion multiplication), T866 (no colour-commuting compact
     * su(2) on O), T867 (unimodular colour-commuting u(1) on O has charges (-3, 1), Majorana singlet charge -6), for both orientations; invalid inputs. */
    @Test public void task861SolderedOctonionDerivation() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(long eps:new long[]{1,-1}) {
            RationalMatrix r=get(DAOModuleFlow.solderedOctonionStructureCertificate(m,ints(eps,0)));
            row(r,0,eps,1,14,1,2,3,6,1);
            row(r,1,8,8,1,1,1,2,1,1);
            row(r,2,1,1,16,0,0,6,4,2);
            row(r,3,1,3,1,-6,-18,-3,-6,0);
            row(r,4,0,0,0,0,0,0,0,0);
        }
        for(RationalVector bad:new RationalVector[]{ints(0,0),ints(2,0),ints(1,49),ints(1,1,1,0,0),ints(1,1,2,0,0,0,1,0,0,0,1),ints(1)}) {
            try { get(DAOModuleFlow.solderedOctonionStructureCertificate(m,bad)); fail("accepted "+bad); } catch(RuntimeException expected) { } }
    }
    /** T874 crystal bridge: every orthonormal-basis crystal class lifts through SO(V) into the soldered G2, proper elements fix the fold and improper ones
     * reverse it; the colour centraliser of the proper subgroup equals the independent character count dim (R^3)^P+ + dim (Sym^2_0)^P+; with any
     * improper element the centraliser is at most so(3) (3). Hexagonal-basis classes are checked through the character count only. */
    @Test public void task874CrystalBridge() {
        ConcreteMathematics m=new ConcreteMathematics(); Map<String,Integer> expected=new HashMap<>();
        String[] k={"1","-1","2","m","2/m","222","mm2","mmm","4","-4","4/m","422","4mm","-42m","4/mmm","23","m-3","432","-43m","m-3m","3","-3","32","3m","-3m","6","-6","6/m","622","6mm","-6m2","6/mmm"};
        int[] v={8,8,4,8,4,2,4,2,2,4,2,1,2,2,1,0,0,0,0,0,2,2,1,2,1,2,2,2,1,2,1,1}; for(int i=0;i<k.length;i++) expected.put(k[i],v[i]);
        int orth=0;
        for(String s:PointGroup.CrystalClasses.symbols()) { List<RationalMatrix> el=PointGroup.CrystalClasses.get(s).elements(); Rational ch=character(el);
            assertEquals(s,Rational.of(expected.get(s)),ch);
            if(!orthogonal(el)) continue; orth++;
            RationalMatrix r=get(DAOModuleFlow.solderedOctonionStructureCertificate(m,crystal(1,el)));
            assertEquals(Rational.of(el.size()),r.get(4,0)); assertEquals(Rational.ONE,r.get(4,1)); assertEquals(Rational.ONE,r.get(4,3)); assertEquals(Rational.ONE,r.get(4,4));
            assertEquals(s,ch,r.get(4,5)); assertEquals(s,ch,r.get(4,6));
            boolean improper=false; for(RationalMatrix x:el) if(x.determinant().signum()<0) improper=true;
            if(improper) assertTrue(s,r.get(4,7).compareTo(Rational.of(3))<=0); else assertEquals(s,r.get(4,5),r.get(4,7)); }
        assertEquals(20,orth);
    }
    /** T863: graded lifts to the actual Dixon product exist exactly when [g, alpha] = 0 (then w is in the centre C); the octonion-index maps admitting a
     * graded derivation lift are exactly so(4)_alpha (dim 6, z = 0); su(3)_u realised by graded Dixon derivations is u(2) (4), so(3) (3) or 1-dim for
     * alpha-even, alpha-odd and mixed u'. */
    @Test public void task863DixonGradedLifts() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix even=get(TwoTierFlow.dixonGradedLiftClassificationCertificate(m,ints(1,1,1,0,0,0,0)));
        row(even,0,1,1,1,2,1,1,1,0); row(even,1,6,0,1,1,1,8,4,0);
        RationalMatrix odd=get(TwoTierFlow.dixonGradedLiftClassificationCertificate(m,ints(0,0,0,1,1,1,0)));
        row(odd,0,1,0,-1,0,1,0,1,0); row(odd,1,6,0,1,1,1,8,3,0);
        RationalMatrix mixed=get(TwoTierFlow.dixonGradedLiftClassificationCertificate(m,ints(1,0,0,1,0,0,1)));
        row(mixed,0,1,0,0,0,1,0,1,0); row(mixed,1,6,0,1,1,1,8,1,0);
        for(RationalVector bad:new RationalVector[]{ints(1,0,0,0,0,0,0),ints(0,0,0,0,0,0,0),ints(1,1,1)}) {
            try { get(TwoTierFlow.dixonGradedLiftClassificationCertificate(m,bad)); fail("accepted "+bad); } catch(RuntimeException expected) { } }
    }
    @Test public void session30Registration() {
        ConcreteMathematics m=new ConcreteMathematics();
        assertTrue(m.operations().containsKey("CCDRFinitePath.soldered-octonion-structure-certificate"));
        assertTrue(m.operations().containsKey("CCDRFinitePath.dixon-graded-lift-classification-certificate"));
    }
}
