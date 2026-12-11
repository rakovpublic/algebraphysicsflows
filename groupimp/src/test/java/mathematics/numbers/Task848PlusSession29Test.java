package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Session 29 (T848 A_hol classification, canonical monodromy, T849 fibre functional, T851) through the typed flows. Expected values are the theorems /
 * finite results of docs/audit/TASK848_PLUS_MATHEMATICAL_RESULTS.md and are recomputed independently by tools/session29_controls.py (own octonion and
 * Dixon tables, g_u built as a quaternion pair, own dual-graph walk); they are not inputs of the operations. */
public class Task848PlusSession29Test {
    static RationalVector ints(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=Rational.of(x[i]); return new RationalVector(r); }
    static void row(RationalMatrix m,int r,long... v) { for(int c=0;c<v.length;c++) assertEquals("row "+r+" col "+c,Rational.of(v[c]),m.get(r,c)); }
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f) { return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }
    static RationalVector complex(int d,List<int[]> s) { long[] a=new long[2+s.size()*(d+1)]; a[0]=d; a[1]=s.size(); int k=2; for(int[] x:s) for(int y:x) a[k++]=y; return ints(a); }
    static List<int[]> boundarySimplex(int n) { List<int[]> out=new ArrayList<>(); int v=n+2; for(int omit=0;omit<v;omit++) { int[] s=new int[n+1]; int k=0; for(int i=0;i<v;i++) if(i!=omit) s[k++]=i; out.add(s); } return out; }
    static List<int[]> kuhn(int d,int L) { Set<String> seen=new HashSet<>(); List<int[]> out=new ArrayList<>(); int cells=1; for(int i=0;i<d;i++) cells*=L;
        List<int[]> perms=new ArrayList<>(); permute(new int[d],new boolean[d],0,perms);
        for(int c=0;c<cells;c++) { int[] x=new int[d]; int r=c; for(int i=0;i<d;i++) { x[i]=r%L; r/=L; }
            for(int[] pi:perms) { int[] cur=x.clone(); int[] s=new int[d+1]; s[0]=code(cur,L); for(int k=0;k<d;k++) { cur[pi[k]]++; s[k+1]=code(cur,L); }
                int[] srt=s.clone(); Arrays.sort(srt); if(seen.add(Arrays.toString(srt))) out.add(srt); } }
        return out; }
    static int code(int[] x,int L) { int c=0,m=1; for(int v:x) { c+=((v%L+L)%L)*m; m*=L; } return c; }
    static void permute(int[] a,boolean[] used,int k,List<int[]> out) { if(k==a.length) { out.add(a.clone()); return; } for(int i=0;i<a.length;i++) if(!used[i]) { used[i]=true; a[k]=i; permute(a,used,k+1,out); used[i]=false; } }

    /** T848.1-T848.2, T851: frame-free couplings are trivial; tensorial A4 lands in the C_4 class; spinorial 2T reaches C_2 but leaves sp(1);
     * the abelianisation A4 -> Z3 keeps su3_u; any (3,2)-patch extension inverts g_u and leaves so(3); no parallel quaternionic structure on W. */
    @Test public void task848G2PatchHolonomyClassification() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(long s:new long[]{1,-1}) {
            RationalMatrix r=get(DAOModuleFlow.g2PatchHolonomyFunctorCertificate(m,ints(s)));
            row(r,0,2,1,1,1,1,1,64,0);
            row(r,1,1,1,12,4,2,4,4,0);
            row(r,2,1,24,1,2,-1,2,8,3);
            row(r,3,1,1,3,2,-1,2,8,1);
            row(r,4,1,1,1,1,6,3,1,1);
            row(r,5,1,1,0,18,1,3,0,0);
            row(r,6,8,1,1,0,0,1,3,1);
            row(r,7,1,1,1,1,0,0,0,0);
        }
        try { get(DAOModuleFlow.g2PatchHolonomyFunctorCertificate(m,ints(2))); fail(); } catch(RuntimeException expected) { }
        try { get(DAOModuleFlow.g2PatchHolonomyFunctorCertificate(m,ints(1,1))); fail(); } catch(RuntimeException expected) { }
    }

    /** T848.3-T848.4: hinge holonomies are transpositions exactly at odd hinges; simply connected complexes give Young subgroups (no Z3 quotient);
     * Kuhn tori give the colour-shift group Z_(d+1) or 1, so Z3 occurs for d=2 but not for the 4-dimensional Kuhn family. */
    @Test public void task848CanonicalMonodromy() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix s2=get(DAOModuleFlow.simplicialCanonicalMonodromyCertificate(m,complex(2,boundarySimplex(2))));
        row(s2,0,2,4,6,0,6,3,1,2); row(s2,1,0,1,4,4,1,2,1,3); row(s2,2,0,1,4,2);
        RationalMatrix s4=get(TwoTierFlow.simplicialCanonicalMonodromyCertificate(m,complex(4,boundarySimplex(4))));
        row(s4,0,4,6,15,0,120,10,1,2); row(s4,1,0,1,20,20,1,2,1,60); row(s4,2,0,1,6,2);
        RationalMatrix t24=get(DAOModuleFlow.simplicialCanonicalMonodromyCertificate(m,complex(2,kuhn(2,4))));
        row(t24,0,2,32,48,0,3,0,0,3); row(t24,1,1,1,16,0,1,1,1,1); row(t24,2,0,1,16,0);
        RationalMatrix t23=get(DAOModuleFlow.simplicialCanonicalMonodromyCertificate(m,complex(2,kuhn(2,3))));
        row(t23,0,2,18,27,0,1,0,1,1); row(t23,2,1,1,9,0);
        RationalMatrix t33=get(DAOModuleFlow.simplicialCanonicalMonodromyCertificate(m,complex(3,kuhn(3,3))));
        row(t33,0,3,162,324,0,4,0,0,4); row(t33,1,0,0,189,0,1,1,0,1);
        RationalMatrix t43=get(TwoTierFlow.simplicialCanonicalMonodromyCertificate(m,complex(4,kuhn(4,3))));
        row(t43,0,4,1944,4860,0,5,0,0,5); row(t43,1,0,0,4050,0,1,1,0,1); row(t43,2,0,1,81,0);
        List<int[]> disc=new ArrayList<>(boundarySimplex(2)); disc.add(new int[]{10,11,12});
        try { get(DAOModuleFlow.simplicialCanonicalMonodromyCertificate(m,complex(2,disc))); fail(); } catch(RuntimeException expected) { }
        List<int[]> branch=new ArrayList<>(); branch.add(new int[]{0,1,2}); branch.add(new int[]{0,1,3}); branch.add(new int[]{0,1,4});
        try { get(DAOModuleFlow.simplicialCanonicalMonodromyCertificate(m,complex(2,branch))); fail(); } catch(RuntimeException expected) { }
        try { get(DAOModuleFlow.simplicialCanonicalMonodromyCertificate(m,ints(5,1,0,1,2,3,4,5,6))); fail(); } catch(RuntimeException expected) { }
    }

    /** T849: associator density 0 (H) and 21/16 for O, C(x)H(x)O and the Dixon algebra (it cannot separate them); commutator densities differ and
     * the selection flips with the sign of the term; the functional is not invariant along the GL orbit (scaling, degeneration to R + N). */
    @Test public void task849FibreFunctional() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix r=get(TwoTierFlow.fibreFunctionalInvarianceCertificate(m,ints(2)));
        Rational[] a={Rational.ZERO,Rational.of(21,16),Rational.of(21,16),Rational.of(21,16),Rational.of(3,2),Rational.of(21,8),Rational.of(69,32),Rational.of(63,32)};
        for(int c=0;c<8;c++) assertEquals(a[c],r.get(0,c));
        assertEquals(Rational.of(2),r.get(1,0)); assertEquals(Rational.ONE,r.get(1,1)); assertEquals(Rational.of(21,256),r.get(1,2));
        row(r,1,2,1); assertEquals(Rational.ONE,r.get(1,3)); assertEquals(Rational.ONE,r.get(1,4)); assertEquals(Rational.of(3),r.get(1,5)); assertEquals(Rational.ONE,r.get(1,6)); assertEquals(Rational.ONE,r.get(1,7));
        assertEquals(Rational.ONE,r.get(2,0));
        RationalMatrix r5=get(DAOModuleFlow.fibreFunctionalInvarianceCertificate(m,ints(5))); assertEquals(Rational.of(21,16).divide(Rational.of(625)),r5.get(1,2));
        try { get(DAOModuleFlow.fibreFunctionalInvarianceCertificate(m,ints(1))); fail(); } catch(RuntimeException expected) { }
    }
}
