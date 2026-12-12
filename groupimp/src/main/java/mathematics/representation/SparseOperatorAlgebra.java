package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Session 43 (T969+). Exact sparse square matrices over Q and the commutant / centre / skew-centre solvers used by the
 * alternative order-zero, Dixon weak/colour lattice and triality certificates. Entries are kept as row maps; all linear
 * algebra goes through {@link SparseRationalSystem}, so every dimension reported is an exact rank over Q.
 */
public final class SparseOperatorAlgebra implements Serializable {
    private static final long serialVersionUID=1L;
    private SparseOperatorAlgebra() {}

    /** An exact sparse n x n rational matrix. */
    public static final class Op implements Serializable {
        private static final long serialVersionUID=1L;
        public final int n; final List<Map<Integer,Rational>> rows;
        public Op(int n) { this.n=n; rows=new ArrayList<>(n); for(int i=0;i<n;i++) rows.add(new HashMap<>()); }
        public static Op of(RationalMatrix m) { if(m.rows()!=m.columns()) throw MathFailure.invalid("Square matrix required"); Op o=new Op(m.rows());
            for(int i=0;i<o.n;i++) for(int j=0;j<o.n;j++) if(m.get(i,j).signum()!=0) o.rows.get(i).put(j,m.get(i,j)); return o; }
        public static Op identity(int n) { Op o=new Op(n); for(int i=0;i<n;i++) o.rows.get(i).put(i,Rational.ONE); return o; }
        public Rational get(int i,int j) { Rational r=rows.get(i).get(j); return r==null?Rational.ZERO:r; }
        public void put(int i,int j,Rational v) { if(v.signum()==0) rows.get(i).remove(j); else rows.get(i).put(j,v); }
        public void addTo(int i,int j,Rational v) { if(v.signum()==0) return; Rational r=rows.get(i).merge(j,v,Rational::add); if(r.signum()==0) rows.get(i).remove(j); }
        public Op multiply(Op b) { check(b); Op r=new Op(n);
            for(int i=0;i<n;i++) { Map<Integer,Rational> acc=r.rows.get(i); for(Map.Entry<Integer,Rational> e:rows.get(i).entrySet()) for(Map.Entry<Integer,Rational> f:b.rows.get(e.getKey()).entrySet()) acc.merge(f.getKey(),e.getValue().multiply(f.getValue()),Rational::add);
                acc.values().removeIf(q->q.signum()==0); }
            return r; }
        public Op add(Op b) { return combine(b,Rational.ONE); }
        public Op subtract(Op b) { return combine(b,Rational.of(-1)); }
        public Op combine(Op b,Rational f) { check(b); Op r=copy(); for(int i=0;i<n;i++) for(Map.Entry<Integer,Rational> e:b.rows.get(i).entrySet()) r.addTo(i,e.getKey(),e.getValue().multiply(f)); return r; }
        public Op scale(Rational f) { Op r=new Op(n); if(f.signum()==0) return r; for(int i=0;i<n;i++) for(Map.Entry<Integer,Rational> e:rows.get(i).entrySet()) r.rows.get(i).put(e.getKey(),e.getValue().multiply(f)); return r; }
        public Op transpose() { Op r=new Op(n); for(int i=0;i<n;i++) for(Map.Entry<Integer,Rational> e:rows.get(i).entrySet()) r.rows.get(e.getKey()).put(i,e.getValue()); return r; }
        public Op copy() { Op r=new Op(n); for(int i=0;i<n;i++) r.rows.get(i).putAll(rows.get(i)); return r; }
        public Op bracket(Op b) { return multiply(b).subtract(b.multiply(this)); }
        public boolean isZero() { for(Map<Integer,Rational> r:rows) if(!r.isEmpty()) return false; return true; }
        public boolean commutesWith(Op b) { return bracket(b).isZero(); }
        public Rational trace() { Rational t=Rational.ZERO; for(int i=0;i<n;i++) t=t.add(get(i,i)); return t; }
        public int nonzeros() { int c=0; for(Map<Integer,Rational> r:rows) c+=r.size(); return c; }
        /** Flattened sparse coordinates i*n+j. */
        public Map<Integer,Rational> flat() { Map<Integer,Rational> f=new HashMap<>(); for(int i=0;i<n;i++) for(Map.Entry<Integer,Rational> e:rows.get(i).entrySet()) f.put(i*n+e.getKey(),e.getValue()); return f; }
        public RationalMatrix dense() { Rational[][] a=new Rational[n][n]; for(Rational[] r:a) Arrays.fill(r,Rational.ZERO); for(int i=0;i<n;i++) for(Map.Entry<Integer,Rational> e:rows.get(i).entrySet()) a[i][e.getKey()]=e.getValue(); return new RationalMatrix(a); }
        private void check(Op b) { if(b.n!=n) throw MathFailure.invalid("Operator size mismatch"); }
        @Override public boolean equals(Object o) { if(!(o instanceof Op)) return false; Op b=(Op)o; if(b.n!=n) return false; for(int i=0;i<n;i++) { Map<Integer,Rational> x=new HashMap<>(rows.get(i)),y=new HashMap<>(b.rows.get(i)); x.values().removeIf(q->q.signum()==0); y.values().removeIf(q->q.signum()==0); if(!x.equals(y)) return false; } return true; }
        @Override public int hashCode() { return n; }
    }

    public static Op kron(Op a,Op b) { int p=a.n,q=b.n; Op r=new Op(p*q);
        for(int i=0;i<p;i++) for(Map.Entry<Integer,Rational> e:a.rows.get(i).entrySet()) for(int k=0;k<q;k++) for(Map.Entry<Integer,Rational> f:b.rows.get(k).entrySet()) r.rows.get(i*q+k).put(e.getKey()*q+f.getKey(),e.getValue().multiply(f.getValue()));
        return r; }

    /** Exact dimension of the span of the operators. */
    public static int spanDimension(List<Op> ops) { if(ops.isEmpty()) return 0; int n=ops.get(0).n; SparseRationalSystem s=new SparseRationalSystem(n*n); for(Op o:ops) { Map<Integer,Rational> f=o.flat(); if(!f.isEmpty()) s.add(f); } return s.rank(); }
    /** Linearly independent subfamily (greedy, exact). */
    public static List<Op> independent(List<Op> ops) { List<Op> out=new ArrayList<>(); if(ops.isEmpty()) return out; int n=ops.get(0).n; SparseRationalSystem s=new SparseRationalSystem(n*n);
        for(Op o:ops) { Map<Integer,Rational> f=o.flat(); if(!f.isEmpty()&&s.add(f)) out.add(o); } return out; }

    /** Exact basis of {X : [X,g] = 0 for all g in ops} (unknown X_ij at i*n+j). */
    public static List<Op> commutant(List<Op> ops,int n) {
        SparseRationalSystem s=new SparseRationalSystem(n*n);
        for(Op g:ops) { Op gt=g.transpose();
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>();
                // (X g)_ij = sum_k X_ik g_kj ; (g X)_ij = sum_k g_ik X_kj
                for(Map.Entry<Integer,Rational> e:gt.rows.get(j).entrySet()) eq.merge(i*n+e.getKey(),e.getValue(),Rational::add);
                for(Map.Entry<Integer,Rational> e:g.rows.get(i).entrySet()) eq.merge(e.getKey()*n+j,e.getValue().negate(),Rational::add);
                eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) s.add(eq); } }
        List<Op> out=new ArrayList<>(); for(Map<Integer,Rational> v:s.sparseNullspace()) { Op o=new Op(n); for(Map.Entry<Integer,Rational> e:v.entrySet()) o.put(e.getKey()/n,e.getKey()%n,e.getValue()); out.add(o); }
        return out;
    }
    /** Coefficient vectors z (over the given basis B) with sum z_i B_i central in span(B) and, if skew, also skew-symmetric. */
    public static List<Op> centre(List<Op> basis,boolean skewOnly) {
        int m=basis.size(); if(m==0) return new ArrayList<>(); int n=basis.get(0).n; SparseRationalSystem s=new SparseRationalSystem(m);
        for(int j=0;j<m;j++) { Map<Integer,Map<Integer,Rational>> eq=new HashMap<>();
            for(int i=0;i<m;i++) { if(i==j) continue; for(Map.Entry<Integer,Rational> e:basis.get(i).bracket(basis.get(j)).flat().entrySet()) eq.computeIfAbsent(e.getKey(),k->new HashMap<>()).put(i,e.getValue()); }
            for(Map<Integer,Rational> r:eq.values()) { r.values().removeIf(q->q.signum()==0); if(!r.isEmpty()) s.add(r); } }
        if(skewOnly) { Map<Integer,Map<Integer,Rational>> eq=new HashMap<>();
            for(int i=0;i<m;i++) for(Map.Entry<Integer,Rational> e:basis.get(i).add(basis.get(i).transpose()).flat().entrySet()) eq.computeIfAbsent(e.getKey(),k->new HashMap<>()).put(i,e.getValue());
            for(Map<Integer,Rational> r:eq.values()) { r.values().removeIf(q->q.signum()==0); if(!r.isEmpty()) s.add(r); } }
        List<Op> out=new ArrayList<>();
        for(Map<Integer,Rational> z:s.sparseNullspace()) { Op c=new Op(n); for(Map.Entry<Integer,Rational> e:z.entrySet()) c=c.combine(basis.get(e.getKey()),e.getValue()); out.add(c); }
        return out;
    }
    /** Exact rank of an operator. */
    public static int rank(Op a) { SparseRationalSystem s=new SparseRationalSystem(a.n); for(Map<Integer,Rational> r:a.rows) if(!r.isEmpty()) s.add(new HashMap<>(r)); return s.rank(); }
}
