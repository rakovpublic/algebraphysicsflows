package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 58 (T1412): exact continuous (infinitesimal) Lie-algebra actions on homogeneous polynomial spaces Sym^d(V*), for a Lie algebra given as a
 * {@link MatrixLieAlgebra} acting on V = Q^n (no finiteness of the group is assumed: invariants are the joint kernel of the induced derivations).
 *
 * <p>Monomials x^e of degree d are listed in lexicographic order of the exponent vector e (decreasing x_0 power first). The induced action is the
 * derivation (X f)(x) = - sum_{i,j} X_ij x_j d f / d x_i (the contragredient action, a Lie homomorphism on V*). Invariants of degree d are the exact null space;
 * covariants of type W are the invariants of W (x) Sym^d(V*) under rho_W (x) 1 + 1 (x) X. Completeness is ONLY claimed degree by degree up to the stated
 * bound: a truncated Hilbert function does not prove generators of the full invariant ring.</p>
 */
public final class PolynomialLieInvariants {
    private PolynomialLieInvariants() {}
    public static final int MAX_MONOMIALS=6000;

    public static List<int[]> monomials(int n,int d) {
        List<int[]> out=new ArrayList<>(); rec(new int[n],0,d,out); if(out.size()>MAX_MONOMIALS) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Sym^"+d+" of dimension "+out.size()+" exceeds the cap "+MAX_MONOMIALS); return out;
    }
    private static void rec(int[] e,int i,int left,List<int[]> out) {
        if(i==e.length-1) { e[i]=left; out.add(e.clone()); return; } for(int k=left;k>=0;k--) { e[i]=k; rec(e,i+1,left-k,out); } e[i]=0;
    }
    static Map<String,Integer> index(List<int[]> mons) { Map<String,Integer> m=new HashMap<>(); for(int i=0;i<mons.size();i++) m.put(Arrays.toString(mons.get(i)),i); return m; }
    /** Sparse matrix (row = output monomial, column = input monomial) of the induced derivation of X on Sym^d(V*). */
    public static List<Map<Integer,Rational>> induced(RationalMatrix x,List<int[]> mons,Map<String,Integer> idx) {
        int n=x.rows(); List<Map<Integer,Rational>> cols=new ArrayList<>();
        for(int[] e:mons) { Map<Integer,Rational> col=new HashMap<>();
            for(int i=0;i<n;i++) if(e[i]>0) for(int j=0;j<n;j++) { Rational c=x.get(i,j); if(c.signum()==0) continue; int[] f=e.clone(); f[i]--; f[j]++; col.merge(idx.get(Arrays.toString(f)),c.multiply(Rational.of(e[i])).negate(),Rational::add); }
            col.values().removeIf(q->q.signum()==0); cols.add(col); }
        return cols;
    }
    /** Basis (coefficient vectors over {@link #monomials}) of the degree-d invariants. */
    public static List<RationalVector> invariants(MatrixLieAlgebra l,int d) {
        int n=l.representationDimension(); List<int[]> mons=monomials(n,d); Map<String,Integer> idx=index(mons); SparseRationalSystem s=new SparseRationalSystem(mons.size());
        for(RationalMatrix x:l.basis()) addRows(s,induced(x,mons,idx),mons.size(),null,0);
        return s.nullspace();
    }
    private static void addRows(SparseRationalSystem s,List<Map<Integer,Rational>> cols,int size,RationalMatrix w,int dummy) {
        List<Map<Integer,Rational>> rows=new ArrayList<>(); for(int i=0;i<size;i++) rows.add(new HashMap<>());
        for(int j=0;j<cols.size();j++) for(Map.Entry<Integer,Rational> e:cols.get(j).entrySet()) rows.get(e.getKey()).put(j,e.getValue());
        for(Map<Integer,Rational> r:rows) if(!r.isEmpty()) s.add(r);
    }
    /** Hilbert function dim Sym^d(V*)^L for d = 0..D (truncated; not a proof of finite generation data). */
    public static int[] hilbert(MatrixLieAlgebra l,int maxDegree) { int[] h=new int[maxDegree+1]; for(int d=0;d<=maxDegree;d++) h[d]=invariants(l,d).size(); return h; }
    /**
     * Covariants: basis of (W (x) Sym^d(V*))^L for a representation rho of L on W = Q^m (validated bracket relations); coordinates index (w, monomial)
     * as w * #monomials + monomial.
     */
    public static List<RationalVector> covariants(MatrixLieAlgebra l,List<RationalMatrix> rho,int d) {
        if(!l.isRepresentation(rho)) throw MathFailure.invalid("Covariant target is not a representation of the Lie algebra");
        int n=l.representationDimension(), m=rho.get(0).rows(); List<int[]> mons=monomials(n,d); Map<String,Integer> idx=index(mons); int M=mons.size();
        SparseRationalSystem s=new SparseRationalSystem(m*M);
        for(int a=0;a<l.dimension();a++) { List<Map<Integer,Rational>> ind=induced(l.basis().get(a),mons,idx); RationalMatrix r=rho.get(a);
            List<Map<Integer,Rational>> rows=new ArrayList<>(); for(int i=0;i<m*M;i++) rows.add(new HashMap<>());
            for(int w=0;w<m;w++) for(int j=0;j<M;j++) { int col=w*M+j; for(Map.Entry<Integer,Rational> e:ind.get(j).entrySet()) rows.get(w*M+e.getKey()).merge(col,e.getValue(),Rational::add);
                for(int u=0;u<m;u++) if(r.get(u,w).signum()!=0) rows.get(u*M+j).merge(col,r.get(u,w),Rational::add); }
            for(Map<Integer,Rational> row:rows) { row.values().removeIf(q->q.signum()==0); if(!row.isEmpty()) s.add(row); } }
        return s.nullspace();
    }
    /** Product of two polynomials given by coefficient vectors over the degree-d1 and degree-d2 monomial bases (n variables). */
    public static RationalVector multiply(int n,int d1,RationalVector f,int d2,RationalVector g) {
        List<int[]> m1=monomials(n,d1), m2=monomials(n,d2), m3=monomials(n,d1+d2); Map<String,Integer> idx=index(m3); Rational[] out=new Rational[m3.size()]; Arrays.fill(out,Rational.ZERO);
        for(int i=0;i<m1.size();i++) if(f.get(i).signum()!=0) for(int j=0;j<m2.size();j++) if(g.get(j).signum()!=0) { int[] e=new int[n]; for(int k=0;k<n;k++) e[k]=m1.get(i)[k]+m2.get(j)[k]; int t=idx.get(Arrays.toString(e)); out[t]=out[t].add(f.get(i).multiply(g.get(j))); }
        return new RationalVector(out);
    }
    /** True iff f (degree d) is annihilated by every induced derivation (exact invariance test). */
    public static boolean isInvariant(MatrixLieAlgebra l,int d,RationalVector f) {
        int n=l.representationDimension(); List<int[]> mons=monomials(n,d); Map<String,Integer> idx=index(mons);
        for(RationalMatrix x:l.basis()) { List<Map<Integer,Rational>> c=induced(x,mons,idx); Rational[] y=new Rational[mons.size()]; Arrays.fill(y,Rational.ZERO);
            for(int j=0;j<mons.size();j++) if(f.get(j).signum()!=0) for(Map.Entry<Integer,Rational> e:c.get(j).entrySet()) y[e.getKey()]=y[e.getKey()].add(e.getValue().multiply(f.get(j)));
            for(Rational q:y) if(q.signum()!=0) return false; }
        return true;
    }
    /** Multiplication compatibility: products of the degree-d1 and degree-d2 invariant bases are invariant of degree d1 + d2. Returns the number of products checked (all passing) or throws. */
    public static int productClosure(MatrixLieAlgebra l,int d1,int d2) {
        List<RationalVector> a=invariants(l,d1), b=invariants(l,d2); int n=l.representationDimension(), c=0;
        for(RationalVector f:a) for(RationalVector g:b) { if(!isInvariant(l,d1+d2,multiply(n,d1,f,d2,g))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Product of invariants is not invariant"); c++; }
        return c;
    }
    /** Orbit/stabilizer data at a point v of V: [dim L, orbit dimension = rank{X_a v}, stabilizer dimension], followed by stabilizer coefficient vectors. */
    public static List<Rational[]> stabilizerAt(MatrixLieAlgebra l,Rational[] v) {
        int n=l.representationDimension(), d=l.dimension(); if(v.length!=n) throw MathFailure.invalid("Point must have "+n+" coordinates");
        SparseRationalSystem s=new SparseRationalSystem(d); Rational[][] xv=new Rational[d][]; for(int a=0;a<d;a++) xv[a]=Echelon.apply(l.basis().get(a),v);
        for(int i=0;i<n;i++) { Map<Integer,Rational> eq=new HashMap<>(); for(int a=0;a<d;a++) if(xv[a][i].signum()!=0) eq.put(a,xv[a][i]); if(!eq.isEmpty()) s.add(eq); }
        List<RationalVector> st=s.nullspace(); List<Rational[]> out=new ArrayList<>(); out.add(new Rational[]{Rational.of(d),Rational.of(d-st.size()),Rational.of(st.size())});
        for(RationalVector x:st) out.add(SparseAlgebra.toArray(x)); return out;
    }
}
