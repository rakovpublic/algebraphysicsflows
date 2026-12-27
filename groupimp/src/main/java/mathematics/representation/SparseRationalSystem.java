package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Incremental exact homogeneous elimination over Q with sparse rows.
 *
 * <p>Rows are reduced against stored pivot rows whose leading coefficient is one, so the stored rows form an echelon
 * basis of the row space seen so far. The rank is exact; the nullspace is obtained by exact back substitution. No
 * floating point, modular reduction or tolerance is used. A work budget bounds the number of stored nonzero entries and
 * is reported as an implementation failure, never as a mathematical answer.</p>
 */
public final class SparseRationalSystem implements Serializable {
    private static final long serialVersionUID=1L;
    public static final long DEFAULT_ENTRY_BUDGET=60_000_000L;
    private final int width;
    private final Map<Integer,Row> pivots=new HashMap<>();
    private long storedEntries;
    private final long budget;

    /** Immutable sparse row: strictly increasing column indices and nonzero values. */
    static final class Row implements Serializable {
        private static final long serialVersionUID=1L;
        final int[] c; final Rational[] v;
        Row(int[] c,Rational[] v) { this.c=c; this.v=v; }
        int lead() { return c.length==0?-1:c[0]; }
    }

    public SparseRationalSystem(int width) { this(width,DEFAULT_ENTRY_BUDGET); }
    public SparseRationalSystem(int width,long budget) {
        if(width<0) throw MathFailure.invalid("Nonnegative width required");
        this.width=width; this.budget=budget;
    }
    public int width() { return width; }
    public int rank() { return pivots.size(); }
    public int nullity() { return width-pivots.size(); }

    /** Adds the equation sum_j row[j] x_j = 0 given as a column-to-coefficient map; returns true when the rank grows. */
    public boolean add(Map<Integer,Rational> equation) {
        TreeMap<Integer,Rational> row=new TreeMap<>();
        for(Map.Entry<Integer,Rational> e:equation.entrySet()) {
            int col=e.getKey(); if(col<0||col>=width) throw MathFailure.invalid("Equation column out of range");
            if(e.getValue().signum()!=0) row.merge(col,e.getValue(),Rational::add);
        }
        row.values().removeIf(q->q.signum()==0);
        return reduceAndInsert(row);
    }
    public boolean add(Rational[] dense) {
        if(dense.length!=width) throw MathFailure.invalid("Equation width mismatch");
        TreeMap<Integer,Rational> row=new TreeMap<>();
        for(int i=0;i<width;i++) if(dense[i].signum()!=0) row.put(i,dense[i]);
        return reduceAndInsert(row);
    }
    private boolean reduceAndInsert(TreeMap<Integer,Rational> row) {
        while(!row.isEmpty()) {
            Map.Entry<Integer,Rational> first=row.firstEntry();
            Row p=pivots.get(first.getKey());
            if(p==null) {
                Rational lead=first.getValue(); int[] c=new int[row.size()]; Rational[] v=new Rational[row.size()]; int k=0;
                for(Map.Entry<Integer,Rational> e:row.entrySet()) { c[k]=e.getKey(); v[k]=e.getValue().divide(lead); k++; }
                storedEntries+=c.length;
                if(storedEntries>budget) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Sparse exact elimination entry budget "+budget+" exhausted");
                pivots.put(c[0],new Row(c,v)); return true;
            }
            Rational factor=first.getValue();
            for(int i=0;i<p.c.length;i++) {
                Rational updated=row.getOrDefault(p.c[i],Rational.ZERO).subtract(factor.multiply(p.v[i]));
                if(updated.signum()==0) row.remove(p.c[i]); else row.put(p.c[i],updated);
            }
        }
        return false;
    }
    /** Canonical representative modulo the stored row space, using the SAME exact echelon.
     * Free columns are retained; pivot columns are eliminated in increasing order. */
    public Map<Integer,Rational> remainder(Map<Integer,Rational> vector) {
        TreeMap<Integer,Rational> out=new TreeMap<>();
        for(Map.Entry<Integer,Rational> e:vector.entrySet()) {
            if(e.getKey()<0||e.getKey()>=width) throw MathFailure.invalid("Vector column out of range");
            if(e.getValue().signum()!=0) out.put(e.getKey(),e.getValue());
        }
        List<Integer> order=new ArrayList<>(pivots.keySet()); Collections.sort(order);
        for(int pc:order) {
            Rational f=out.get(pc); if(f==null) continue; Row p=pivots.get(pc);
            for(int i=0;i<p.c.length;i++) {
                Rational q=out.getOrDefault(p.c[i],Rational.ZERO).subtract(f.multiply(p.v[i]));
                if(q.signum()==0) out.remove(p.c[i]); else out.put(p.c[i],q);
            }
        }
        return Collections.unmodifiableMap(out);
    }
    /** Exact nullspace basis, one vector per free column, in increasing free-column order. */
    public List<Map<Integer,Rational>> sparseNullspace() {
        List<Integer> pivotColumns=new ArrayList<>(pivots.keySet()); Collections.sort(pivotColumns,Collections.reverseOrder());
        List<Map<Integer,Rational>> out=new ArrayList<>();
        for(int free=0;free<width;free++) {
            if(pivots.containsKey(free)) continue;
            Map<Integer,Rational> x=new HashMap<>(); x.put(free,Rational.ONE);
            for(int pc:pivotColumns) {
                if(pc>free) continue; // pivot rows with lead > free cannot see the free variable through back substitution
                Row r=pivots.get(pc); Rational sum=Rational.ZERO;
                for(int i=1;i<r.c.length;i++) { Rational xv=x.get(r.c[i]); if(xv!=null) sum=sum.add(r.v[i].multiply(xv)); }
                if(sum.signum()!=0) x.put(pc,sum.negate());
            }
            out.add(x);
        }
        return out;
    }
    public List<RationalVector> nullspace() {
        List<RationalVector> out=new ArrayList<>();
        for(Map<Integer,Rational> s:sparseNullspace()) out.add(dense(s,width));
        return out;
    }
    /** True when the dense vector satisfies every stored equation (and hence every added equation). */
    public boolean annihilates(Rational[] x) {
        if(x.length!=width) throw MathFailure.invalid("Vector width mismatch");
        for(Row r:pivots.values()) { Rational s=Rational.ZERO; for(int i=0;i<r.c.length;i++) if(x[r.c[i]].signum()!=0) s=s.add(r.v[i].multiply(x[r.c[i]])); if(s.signum()!=0) return false; }
        return true;
    }
    /** True when the vector lies in the row space of the added equations. */
    public boolean inRowSpace(Map<Integer,Rational> equation) {
        TreeMap<Integer,Rational> row=new TreeMap<>(); for(Map.Entry<Integer,Rational> e:equation.entrySet()) if(e.getValue().signum()!=0) row.put(e.getKey(),e.getValue());
        while(!row.isEmpty()) {
            Map.Entry<Integer,Rational> first=row.firstEntry(); Row p=pivots.get(first.getKey()); if(p==null) return false;
            Rational factor=first.getValue();
            for(int i=0;i<p.c.length;i++) { Rational u=row.getOrDefault(p.c[i],Rational.ZERO).subtract(factor.multiply(p.v[i])); if(u.signum()==0) row.remove(p.c[i]); else row.put(p.c[i],u); }
        }
        return true;
    }
    public static RationalVector dense(Map<Integer,Rational> s,int n) {
        Rational[] v=new Rational[n]; Arrays.fill(v,Rational.ZERO); for(Map.Entry<Integer,Rational> e:s.entrySet()) v[e.getKey()]=e.getValue(); return new RationalVector(v);
    }
    /** Exact rank of a finite list of sparse vectors of the given width. */
    public static int rank(List<Map<Integer,Rational>> rows,int width) {
        SparseRationalSystem s=new SparseRationalSystem(width); for(Map<Integer,Rational> r:rows) s.add(r); return s.rank();
    }
}
