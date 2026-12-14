package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 58 (T1416): explicit finite-dimensional cochain complexes over Q with sparse exact differentials, as the matrix-level companion of the symbolic
 * {@code SemiFreeDGA} (which is limited to 600-monomial pieces) and {@code LocalBRSTCohomology}. A complex is C^lo -> ... -> C^hi with d_k : C^k -> C^{k+1}
 * stored column-sparse. Provided: d^2 = 0 certificates, ranks, cocycle/coboundary dimensions, cohomology dimensions and explicit representatives,
 * chain-map and anticommutation checks, and the Chevalley-Eilenberg complex of a {@link MatrixLieAlgebra} (trivial coefficients) built from its exact
 * structure constants with the Jacobi identity verified first.
 */
public final class ExactGradedComplex {
    final int lo; final int[] dims; final List<List<Map<Integer,Rational>>> d; // d.get(i): columns of d_{lo+i}

    public ExactGradedComplex(int lo,int[] dims,List<List<Map<Integer,Rational>>> d) {
        this.lo=lo; this.dims=dims.clone(); this.d=d; if(d.size()!=Math.max(0,dims.length-1)) throw MathFailure.invalid("Need one differential between consecutive degrees");
        for(int i=0;i<d.size();i++) { if(d.get(i).size()!=dims[i]) throw MathFailure.invalid("d_"+(lo+i)+" must have "+dims[i]+" columns"); for(Map<Integer,Rational> c:d.get(i)) for(int r:c.keySet()) if(r<0||r>=dims[i+1]) throw MathFailure.invalid("d_"+(lo+i)+" has a row outside C^"+(lo+i+1)); }
    }
    /** From a total differential on V = (+) C^k (block sizes dims, degrees lo..), which must raise degree by exactly one (checked). */
    public static ExactGradedComplex fromTotal(RationalMatrix total,int lo,int[] dims) {
        int N=0; int[] off=new int[dims.length+1]; for(int i=0;i<dims.length;i++) { if(dims[i]<0) throw MathFailure.invalid("Negative dimension"); off[i+1]=off[i]+dims[i]; } N=off[dims.length];
        if(total.rows()!=N||total.columns()!=N) throw MathFailure.invalid("Total differential must be "+N+" x "+N);
        List<List<Map<Integer,Rational>>> ds=new ArrayList<>();
        for(int i=0;i<dims.length;i++) { List<Map<Integer,Rational>> cols=new ArrayList<>(); for(int j=off[i];j<off[i+1];j++) { Map<Integer,Rational> c=new HashMap<>();
                for(int r=0;r<N;r++) { Rational q=total.get(r,j); if(q.signum()==0) continue; if(i+1>=dims.length||r<off[i+1]||r>=off[i+2]) throw MathFailure.invalid("Differential does not raise the degree by one (entry ("+r+","+j+"))"); c.put(r-off[i+1],q); }
                cols.add(c); } if(i+1<dims.length) ds.add(cols); }
        return new ExactGradedComplex(lo,dims,ds);
    }
    public int lowestDegree() { return lo; }
    public int[] dimensions() { return dims.clone(); }
    static Map<Integer,Rational> apply(List<Map<Integer,Rational>> m,Map<Integer,Rational> x) { Map<Integer,Rational> y=new HashMap<>(); for(Map.Entry<Integer,Rational> e:x.entrySet()) for(Map.Entry<Integer,Rational> t:m.get(e.getKey()).entrySet()) y.merge(t.getKey(),t.getValue().multiply(e.getValue()),Rational::add); y.values().removeIf(q->q.signum()==0); return y; }
    /** Number of basis vectors on which d_{k+1} d_k is nonzero (0 certifies d^2 = 0). */
    public int squareDefects() { int bad=0; for(int i=0;i+1<d.size();i++) for(Map<Integer,Rational> c:d.get(i)) if(!apply(d.get(i+1),c).isEmpty()) bad++; return bad; }
    public int rank(int i) { if(i<0||i>=d.size()) return 0; SparseRationalSystem s=new SparseRationalSystem(Math.max(1,dims[i+1])); for(Map<Integer,Rational> c:d.get(i)) if(!c.isEmpty()) s.add(c); return s.rank(); }
    /** Rows (one per degree k): [k, dim C^k, rank d_k, dim Z^k, dim B^k, dim H^k]. Requires d^2 = 0. */
    public List<int[]> cohomology() {
        if(squareDefects()!=0) throw MathFailure.undefined("d^2 != 0: not a complex"); List<int[]> out=new ArrayList<>(); int prev=0;
        for(int i=0;i<dims.length;i++) { int r=rank(i); int z=dims[i]-r; out.add(new int[]{lo+i,dims[i],r,z,prev,z-prev}); prev=r; } return out;
    }
    /** Explicit representatives of H^k (vectors in C^k): kernel basis vectors independent modulo the image of d_{k-1}. */
    public List<RationalVector> representatives(int k) {
        int i=k-lo; if(i<0||i>=dims.length) throw MathFailure.invalid("Degree out of range"); if(squareDefects()!=0) throw MathFailure.undefined("d^2 != 0");
        SparseRationalSystem ker=new SparseRationalSystem(Math.max(1,dims[i]));
        if(i<d.size()) { List<Map<Integer,Rational>> rows=new ArrayList<>(); for(int r=0;r<dims[i+1];r++) rows.add(new HashMap<>()); for(int j=0;j<dims[i];j++) for(Map.Entry<Integer,Rational> e:d.get(i).get(j).entrySet()) rows.get(e.getKey()).put(j,e.getValue()); for(Map<Integer,Rational> r:rows) if(!r.isEmpty()) ker.add(r); }
        SparseRationalSystem img=new SparseRationalSystem(Math.max(1,dims[i])); if(i>=1) for(Map<Integer,Rational> c:d.get(i-1)) if(!c.isEmpty()) img.add(c);
        List<RationalVector> out=new ArrayList<>(); if(dims[i]==0) return out;
        for(Map<Integer,Rational> z:ker.sparseNullspace()) if(img.add(new HashMap<>(z))) out.add(SparseRationalSystem.dense(z,dims[i]));
        return out;
    }
    /** Chain-map check f d = d' f for maps f_k : C^k -> C'^k (column-sparse, same degree range). Returns the number of failing basis vectors. */
    public int chainMapDefects(ExactGradedComplex target,List<List<Map<Integer,Rational>>> f) {
        if(target.lo!=lo||target.dims.length!=dims.length||f.size()!=dims.length) throw MathFailure.invalid("Chain map needs matching degree ranges"); int bad=0;
        for(int i=0;i+1<dims.length;i++) for(int j=0;j<dims[i];j++) { Map<Integer,Rational> a=apply(f.get(i+1),d.get(i).get(j)), b=apply(target.d.get(i),f.get(i).get(j)); Map<Integer,Rational> c=new HashMap<>(a); for(Map.Entry<Integer,Rational> e:b.entrySet()) c.merge(e.getKey(),e.getValue().negate(),Rational::add); c.values().removeIf(q->q.signum()==0); if(!c.isEmpty()) bad++; }
        return bad;
    }
    /** Two total differentials of the same multi-graded space: returns [defects of d1^2, d2^2, d1 d2 + d2 d1] (all zero = a double complex up to sign). */
    public static int[] anticommutation(RationalMatrix d1,RationalMatrix d2) {
        if(d1.rows()!=d1.columns()||d2.rows()!=d1.rows()||d2.columns()!=d1.columns()) throw MathFailure.invalid("Differentials must be square of equal size");
        return new int[]{nonzeroColumns(d1.multiply(d1)),nonzeroColumns(d2.multiply(d2)),nonzeroColumns(d1.multiply(d2).add(d2.multiply(d1)))};
    }
    static int nonzeroColumns(RationalMatrix m) { int c=0; for(int j=0;j<m.columns();j++) for(int i=0;i<m.rows();i++) if(m.get(i,j).signum()!=0) { c++; break; } return c; }

    // ------------------------------------------------------------------ Chevalley-Eilenberg
    /** Jacobi defect count of structure constants f[a][b][c] = coefficient of X_c in [X_a, X_b]. */
    public static int jacobiDefects(Rational[][][] f) { int d=f.length,bad=0;
        for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int c=0;c<d;c++) for(int e=0;e<d;e++) { Rational s=Rational.ZERO; for(int m=0;m<d;m++) s=s.add(f[a][b][m].multiply(f[m][c][e])).add(f[b][c][m].multiply(f[m][a][e])).add(f[c][a][m].multiply(f[m][b][e])); if(s.signum()!=0) bad++; }
        return bad; }
    /**
     * Chevalley-Eilenberg complex Lambda^k g* (k = 0..dim g, or up to maxDegree) with d c^e = -1/2 f_ab^e c^a c^b extended as an odd derivation; basis of
     * Lambda^k = increasing index subsets in lexicographic order. The Jacobi identity is verified first (rejects non-Lie input).
     */
    public static ExactGradedComplex chevalleyEilenberg(Rational[][][] f,int maxDegree) {
        int d=f.length; if(d<1||d>24) throw MathFailure.invalid("Lie algebra dimension must be 1..24"); if(jacobiDefects(f)!=0) throw MathFailure.invalid("Structure constants violate the Jacobi identity");
        for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int c=0;c<d;c++) if(!f[a][b][c].equals(f[b][a][c].negate())) throw MathFailure.invalid("Structure constants must be antisymmetric");
        int top=Math.min(d,maxDegree+1); List<List<int[]>> bases=new ArrayList<>(); List<Map<String,Integer>> idx=new ArrayList<>();
        for(int k=0;k<=top;k++) { List<int[]> b=new ArrayList<>(); subsets(d,k,0,new int[k],0,b); Map<String,Integer> m=new HashMap<>(); for(int i=0;i<b.size();i++) m.put(Arrays.toString(b.get(i)),i); bases.add(b); idx.add(m); }
        // d c^e = sum_{a<b} (-f_ab^e) c^a c^b
        List<Map<String,Rational>> dc=new ArrayList<>(); for(int e=0;e<d;e++) { Map<String,Rational> t=new HashMap<>(); for(int a=0;a<d;a++) for(int b=a+1;b<d;b++) if(f[a][b][e].signum()!=0) t.put(a+","+b,f[a][b][e].negate()); dc.add(t); }
        List<List<Map<Integer,Rational>>> ds=new ArrayList<>(); int[] dims=new int[top+1]; for(int k=0;k<=top;k++) dims[k]=bases.get(k).size();
        for(int k=0;k<top;k++) { List<Map<Integer,Rational>> cols=new ArrayList<>();
            for(int[] I:bases.get(k)) { Map<Integer,Rational> col=new HashMap<>();
                for(int pos=0;pos<k;pos++) { int sign=(pos%2==0)?1:-1; for(Map.Entry<String,Rational> t:dc.get(I[pos]).entrySet()) { String[] ab=t.getKey().split(","); int a=Integer.parseInt(ab[0]),b=Integer.parseInt(ab[1]);
                        int[] word=new int[k+1]; int w=0; for(int q=0;q<pos;q++) word[w++]=I[q]; word[w++]=a; word[w++]=b; for(int q=pos+1;q<k;q++) word[w++]=I[q];
                        int s=sortSign(word); if(s==0) continue; col.merge(idx.get(k+1).get(Arrays.toString(word)),t.getValue().multiply(Rational.of((long)s*sign)),Rational::add); } }
                col.values().removeIf(q->q.signum()==0); cols.add(col); }
            ds.add(cols); }
        return new ExactGradedComplex(0,dims,ds);
    }
    static void subsets(int d,int k,int from,int[] cur,int pos,List<int[]> out) { if(pos==k) { out.add(cur.clone()); return; } for(int i=from;i<d;i++) { cur[pos]=i; subsets(d,k,i+1,cur,pos+1,out); } }
    /** Sorts in place; returns the permutation sign, or 0 on a repeated index. */
    static int sortSign(int[] w) { int s=1; for(int i=1;i<w.length;i++) { int x=w[i],j=i-1; while(j>=0&&w[j]>x) { w[j+1]=w[j]; j--; s=-s; } w[j+1]=x; } for(int i=1;i<w.length;i++) if(w[i]==w[i-1]) return 0; return s; }
    /** Structure constants of a matrix Lie algebra in the f[a][b][c] = coefficient-of-X_c-in-[X_a,X_b] convention. */
    public static Rational[][][] structure(MatrixLieAlgebra l) { return l.structureConstants(); }
}
