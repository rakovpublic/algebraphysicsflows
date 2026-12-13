package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 48 (T1119; crystallographic branch substitution, original Task 38). Point-group (combinatorial automorphism) symmetry of the spatial CDT
 * slices S^3 used by P1 (boundary of the 4-simplex, its 1-4 refinement, the 2-3 moved complex) and its action on co-closed 1-cochains
 * V = ker d0^T (the spatial gauge-field modes). Characters are exact integers: chi_{C^1}(g) = sum over setwise fixed edges of +-1 (orientation),
 * chi_{C^0}(g) = #fixed vertices, chi_V = chi_{C^1} - chi_{C^0} + 1 (C^1 = im d0 (+) V, im d0 = C^0 / constants). <chi, chi>_G is the real
 * commutant dimension. For the boundary of the 4-simplex Aut = S_5 and V is the irreducible 6-dimensional representation; under the rotation
 * subgroup A_5 it splits as 3 (+) 3' (two inequivalent 3-dimensional icosahedral irreducibles, exchanged by S_5). Refinement destroys this
 * symmetry (Aut shrinks), so a "three" from the icosahedral point group is a property of one triangulation, not of the P1 dynamics.
 */
public final class SpatialSliceSymmetry {
    private SpatialSliceSymmetry() {}
    static Rational R(long a) { return Rational.of(a); }
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static boolean next(int[] a) { int i=a.length-2; while(i>=0&&a[i]>=a[i+1]) i--; if(i<0) return false; int j=a.length-1; while(a[j]<=a[i]) j--; int t=a[i]; a[i]=a[j]; a[j]=t; for(int l=i+1,r=a.length-1;l<r;l++,r--) { t=a[l]; a[l]=a[r]; a[r]=t; } return true; }
    static int sign(int[] p) { int s=1; boolean[] seen=new boolean[p.length]; for(int i=0;i<p.length;i++) { if(seen[i]) continue; int len=0,j=i; while(!seen[j]) { seen[j]=true; j=p[j]; len++; } if(len%2==0) s=-s; } return s; }
    /**
     * T1119. Input [which] (0, 1, 2 as in {@link CDTRefinementDynamics#sphere}). Rows (8 cols):
     * 0: [which, #vertices, #tetrahedra, |Aut|, |Aut cap even permutations|, dim V (co-closed 1-cochains), <chi_V, chi_V>_Aut, <chi_V, chi_V>_even];
     * 1: [<chi_V, 1>_Aut, <chi_V, 1>_even, flag(V irreducible under Aut), flag(V = 3 (+) 3' under the even subgroup: <chi, chi> = 2, no invariant vector, dim 6,
     *     Aut = S_5 so the even subgroup is A_5 whose irreducible dimensions are 1, 3, 3, 4, 5), #edges, flag(the symmetry is triangulation dependent: |Aut|
     *     differs from that of the boundary of the 4-simplex), 0, 0].
     */
    public static RationalMatrix sliceSymmetryCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [which]"); int w=CDTGluedCarrier.intOf(in[0]); if(w<0||w>2) throw MathFailure.invalid("which in 0..2");
        List<int[]> sp=CDTRefinementDynamics.sphere(w); int nv=0; for(int[] t:sp) for(int v:t) nv=Math.max(nv,v+1);
        Set<String> tets=new HashSet<>(); for(int[] t:sp) { int[] c=t.clone(); Arrays.sort(c); tets.add(Arrays.toString(c)); }
        TreeSet<String> edgeSet=new TreeSet<>(); List<int[]> edges=new ArrayList<>(); for(int[] t:sp) for(int i=0;i<4;i++) for(int j=i+1;j<4;j++) { int a=Math.min(t[i],t[j]),b=Math.max(t[i],t[j]); if(edgeSet.add(a+","+b)) edges.add(new int[]{a,b}); }
        int dimV=edges.size()-(nv-1);
        int[] p=new int[nv]; for(int i=0;i<nv;i++) p[i]=i; long G=0,E=0; Rational sGG=Rational.ZERO,sEE=Rational.ZERO,sG1=Rational.ZERO,sE1=Rational.ZERO;
        do { boolean aut=true; for(int[] t:sp) { int[] c=new int[4]; for(int k=0;k<4;k++) c[k]=p[t[k]]; Arrays.sort(c); if(!tets.contains(Arrays.toString(c))) { aut=false; break; } } if(!aut) continue;
            int c1=0; for(int[] e:edges) { int a=p[e[0]],b=p[e[1]]; if(a==e[0]&&b==e[1]) c1++; else if(a==e[1]&&b==e[0]) c1--; }
            int c0=0; for(int i=0;i<nv;i++) if(p[i]==i) c0++; long chi=c1-c0+1;
            G++; sGG=sGG.add(R(chi*chi)); sG1=sG1.add(R(chi)); if(sign(p)>0) { E++; sEE=sEE.add(R(chi*chi)); sE1=sE1.add(R(chi)); } } while(next(p));
        Rational gg=sGG.divide(R(G)),ee=sEE.divide(R(E)),g1=sG1.divide(R(G)),e1=sE1.divide(R(E));
        boolean split=w==0&&G==120&&E==60&&dimV==6&&ee.equals(R(2))&&e1.signum()==0;
        Rational[] r0={R(w),R(nv),R(sp.size()),R(G),R(E),R(dimV),gg,ee};
        Rational[] r1={g1,e1,fl(gg.equals(Rational.ONE)),fl(split),R(edges.size()),fl(G!=120),Rational.ZERO,Rational.ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
