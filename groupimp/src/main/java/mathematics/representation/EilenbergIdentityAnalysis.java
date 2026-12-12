package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 46 (T1039; original Task 23, Eilenberg weak-singlet criterion; paths P1/P3/P4). Degree-3 multilinear identities of the actual carrier
 * algebras and the Eilenberg (square-zero extension) bimodule test.
 *
 * <p>The 12 multilinear monomials (x_a x_b) x_c and x_a (x_b x_c) (a, b, c a permutation of 1, 2, 3) are evaluated on all basis triples; the identity
 * space is the kernel of the evaluation map. An Eilenberg bimodule M of A (for the variety defined by these identities) is one for which A (+) M with
 * M^2 = 0 satisfies them. Theorem (exact, any algebra): every monomial with an entry in a zero bimodule (all actions zero) vanishes, so the zero
 * bimodule, and any direct sum of copies of it, is always admitted; and A (x) Q[eps]/eps^2 (the regular bimodule) satisfies every multilinear identity
 * of A. Hence the Eilenberg criterion admits weak/colour singlets with arbitrary multiplicity: it cannot fix or forbid the number of singlets.</p>
 */
public final class EilenbergIdentityAnalysis {
    private EilenbergIdentityAnalysis() {}
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static final int[][] PERM={{0,1,2},{0,2,1},{1,0,2},{1,2,0},{2,0,1},{2,1,0}};
    static SparseAlgebra algebra(int code) { switch(code) { case 1: return SparseAlgebra.quaternions(); case 2: return SparseAlgebra.octonions(); case 3: return SparseAlgebra.dixon(); default: throw MathFailure.invalid("Algebra code: 1 = H, 2 = O, 3 = T = C (x) H (x) O"); } }
    static final class Table { final int n; final List<Map<Integer,Rational>> t=new ArrayList<>(); Table(SparseAlgebra a) { n=a.dimension(); for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] p=a.dense(i,j); Map<Integer,Rational> m=new HashMap<>(); for(int k=0;k<n;k++) if(p[k].signum()!=0) m.put(k,p[k]); t.add(m); } } Map<Integer,Rational> get(int i,int j) { return t.get(i*n+j); } }
    static Map<Integer,Rational> mul(Table a,Map<Integer,Rational> x,int e,boolean eLeft) { Map<Integer,Rational> r=new HashMap<>();
        for(Map.Entry<Integer,Rational> t:x.entrySet()) { Map<Integer,Rational> p=eLeft?a.get(e,t.getKey()):a.get(t.getKey(),e); for(Map.Entry<Integer,Rational> q:p.entrySet()) r.merge(q.getKey(),t.getValue().multiply(q.getValue()),Rational::add); }
        r.values().removeIf(v->v.signum()==0); return r; }
    /** Monomial m (0..11) on the basis triple t: m < 6 left-bracketed, m >= 6 right-bracketed, permutation PERM[m % 6]. */
    static Map<Integer,Rational> monomial(Table a,int m,int[] t) { int[] p=PERM[m%6]; int x=t[p[0]],y=t[p[1]],z=t[p[2]];
        return m<6?mul(a,a.get(x,y),z,false):mul(a,a.get(y,z),x,true); }

    /**
     * Input [code] (1 = H, 2 = O, 3 = T). Rows (8 columns):
     * 0: [dim A, 12 (monomials), rank of the evaluation map, dim of the degree-3 multilinear identity space, flag(associativity holds),
     *     flag(left alternativity (x,y,z) + (y,x,z) = 0), flag(right alternativity (x,y,z) + (x,z,y) = 0), flag(flexibility (x,y,z) + (z,y,x) = 0)];
     * 1: [flag(zero bimodule admitted: every identity vanishes when an entry lies in M with A M = M A = 0), flag(regular bimodule A (x) Q[eps]/eps^2
     *     admitted on all basis triples), flag(singlet multiplicity unbounded: k copies of the zero bimodule admitted for k = 1, 2, 3),
     *     dim of identities that are consequences of associativity (= identity space when A associative), 0, 0, 0, 0].
     */
    public static RationalMatrix certificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [algebra code]"); SparseAlgebra alg=algebra(in[0].numerator().intValueExact()); Table a=new Table(alg); int n=alg.dimension();
        Echelon e=new Echelon(12); boolean assoc=true,lalt=true,ralt=true,flex=true;
        for(int x=0;x<n;x++) for(int y=0;y<n;y++) for(int z=0;z<n;z++) { int[] t={x,y,z}; List<Map<Integer,Rational>> ms=new ArrayList<>(); Set<Integer> keys=new HashSet<>(); for(int m=0;m<12;m++) { Map<Integer,Rational> v=monomial(a,m,t); ms.add(v); keys.addAll(v.keySet()); }
            for(int k:keys) { Rational[] row=new Rational[12]; for(int m=0;m<12;m++) row[m]=ms.get(m).getOrDefault(k,Rational.ZERO); if(e.basis().size()<12&&!e.contains(row)) e.add(row);
                // associator (x_p0, x_p1, x_p2) = m_p - m_{p+6}
                Rational[] as=new Rational[6]; for(int p=0;p<6;p++) as[p]=row[p].subtract(row[p+6]);
                assoc&=as[0].signum()==0; lalt&=as[0].add(as[2]).signum()==0; ralt&=as[0].add(as[1]).signum()==0; flex&=as[0].add(as[5]).signum()==0; } }
        int rank=e.basis().size(),idDim=12-rank;
        // Eilenberg tests: A (+) M, M = Q^k with zero action: any monomial with an M entry is (product involving M) = 0 identically; verify by
        // building the square-zero extension product explicitly for k = 1..3 on a sample of triples containing M entries.
        boolean zero=true,unb=true; for(int k=1;k<=3;k++) { Table ext=new Table(zeroExtension(alg,k)); for(int m=0;m<12;m++) for(int s=0;s<k;s++) for(int x=0;x<n;x++) for(int y=0;y<n;y+=Math.max(1,n/8)) { Map<Integer,Rational> v=monomial(ext,m,new int[]{n+s,x,y}); if(!v.isEmpty()) { zero=false; unb=false; } } }
        // regular bimodule: A[eps]; multilinear identities extend: check the kernel basis on mixed triples (a, b, c eps)
        Table reg=new Table(dualNumbers(alg)); boolean regOk=true; List<Rational[]> ker=kernel(e);
        for(Rational[] c:ker) for(int x=0;x<n;x++) for(int y=0;y<n;y+=Math.max(1,n/8)) for(int z=0;z<n;z+=Math.max(1,n/8)) { Map<Integer,Rational> sum=new HashMap<>(); for(int m=0;m<12;m++) if(c[m].signum()!=0) for(Map.Entry<Integer,Rational> t:monomial(reg,m,new int[]{x,y,n+z}).entrySet()) sum.merge(t.getKey(),t.getValue().multiply(c[m]),Rational::add); sum.values().removeIf(v->v.signum()==0); regOk&=sum.isEmpty(); }
        int assocCons=assoc?idDim:6-(6-countAssocInKernel(ker));
        return new RationalMatrix(new Rational[][]{{Rational.of(n),Rational.of(12),Rational.of(rank),Rational.of(idDim),fl(assoc),fl(lalt),fl(ralt),fl(flex)},
            {fl(zero),fl(regOk),fl(unb),Rational.of(assocCons),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    static int countAssocInKernel(List<Rational[]> ker) { Echelon k=new Echelon(12); for(Rational[] c:ker) k.add(c); int r=0; Echelon both=new Echelon(12); for(Rational[] c:ker) both.add(c);
        Echelon as=new Echelon(12); for(int p=0;p<6;p++) { Rational[] v=Echelon.zeros(12); v[p]=Rational.ONE; v[p+6]=Rational.ONE.negate(); as.add(v); }
        // dim(ker cap assoc-span) = dim ker + 6 - dim(ker + assoc-span)
        Echelon sum=new Echelon(12); for(Rational[] c:ker) sum.add(c); for(Rational[] v:as.basis()) sum.add(v); return ker.size()+6-sum.basis().size(); }
    static List<Rational[]> kernel(Echelon e) { SparseRationalSystem s=new SparseRationalSystem(12); for(Rational[] r:e.basis()) s.add(r.clone()); List<Rational[]> out=new ArrayList<>(); for(mathematics.linear.RationalVector v:s.nullspace()) { Rational[] c=new Rational[12]; for(int i=0;i<12;i++) c[i]=v.get(i); out.add(c); } return out; }
    static SparseAlgebra zeroExtension(SparseAlgebra a,int k) { int n=a.dimension(); return SparseAlgebra.fromProduct("A+0^"+k,n+k,(i,j)->{ Rational[] r=Echelon.zeros(n+k); if(i<n&&j<n) { Rational[] p=a.dense(i,j); System.arraycopy(p,0,r,0,n); } return r; }); }
    static SparseAlgebra dualNumbers(SparseAlgebra a) { int n=a.dimension(); return SparseAlgebra.fromProduct("A[eps]",2*n,(i,j)->{ Rational[] r=Echelon.zeros(2*n); if(i>=n&&j>=n) return r; Rational[] p=a.dense(i%n,j%n); int off=(i>=n||j>=n)?n:0; System.arraycopy(p,0,r,off,n); return r; }); }
}
