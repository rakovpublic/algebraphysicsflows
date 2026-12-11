package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/** Exact incremental span of dense rational vectors: keeps the inserted independent vectors and a reduced echelon copy. */
public final class Echelon implements Serializable {
    private static final long serialVersionUID=1L;
    private final int n;
    private final List<Rational[]> basis=new ArrayList<>();
    private final Map<Integer,Rational[]> reduced=new TreeMap<>();
    private final Map<Integer,Map<Integer,Rational>> combos=new HashMap<>(); // reduced row = sum combo_j basis_j
    public Echelon(int n) { if(n<0) throw MathFailure.invalid("Nonnegative ambient dimension"); this.n=n; }
    public int ambient() { return n; }
    public int dimension() { return basis.size(); }
    private Rational[] reduce(Rational[] v) {
        Rational[] r=v.clone();
        for(Map.Entry<Integer,Rational[]> e:reduced.entrySet()) { int p=e.getKey(); if(r[p].signum()==0) continue; Rational f=r[p]; Rational[] q=e.getValue(); for(int i=p;i<n;i++) if(q[i].signum()!=0) r[i]=r[i].subtract(f.multiply(q[i])); }
        return r;
    }
    public boolean contains(Rational[] v) { check(v); for(Rational q:reduce(v)) if(q.signum()!=0) return false; return true; }
    /** Adds v when independent; returns true when the span grows. */
    public boolean add(Rational[] v) {
        check(v); Rational[] r=v.clone(); Map<Integer,Rational> combo=new HashMap<>(); combo.put(basis.size(),Rational.ONE);
        for(Map.Entry<Integer,Rational[]> e:reduced.entrySet()) { int p=e.getKey(); if(r[p].signum()==0) continue; Rational f=r[p]; Rational[] q=e.getValue(); for(int i=p;i<n;i++) if(q[i].signum()!=0) r[i]=r[i].subtract(f.multiply(q[i])); for(Map.Entry<Integer,Rational> c:combos.get(p).entrySet()) combo.merge(c.getKey(),f.multiply(c.getValue()).negate(),Rational::add); }
        int p=-1; for(int i=0;i<n;i++) if(r[i].signum()!=0) { p=i; break; }
        if(p<0) return false;
        Rational lead=r[p]; for(int i=p;i<n;i++) r[i]=r[i].divide(lead); for(Map.Entry<Integer,Rational> c:combo.entrySet()) c.setValue(c.getValue().divide(lead)); combo.values().removeIf(q->q.signum()==0);
        for(Map.Entry<Integer,Rational[]> e:reduced.entrySet()) { Rational[] q=e.getValue(); if(q[p].signum()==0) continue; Rational f=q[p]; for(int i=p;i<n;i++) if(r[i].signum()!=0) q[i]=q[i].subtract(f.multiply(r[i])); Map<Integer,Rational> cq=combos.get(e.getKey()); for(Map.Entry<Integer,Rational> c:combo.entrySet()) cq.merge(c.getKey(),f.multiply(c.getValue()).negate(),Rational::add); cq.values().removeIf(z->z.signum()==0); }
        reduced.put(p,r); combos.put(p,combo); basis.add(v.clone()); return true;
    }
    private void check(Rational[] v) { if(v.length!=n) throw MathFailure.invalid("Vector length "+v.length+" differs from ambient "+n); }
    public List<Rational[]> basis() { List<Rational[]> out=new ArrayList<>(); for(Rational[] b:basis) out.add(b.clone()); return out; }
    public List<RationalVector> basisVectors() { List<RationalVector> out=new ArrayList<>(); for(Rational[] b:basis) out.add(new RationalVector(b)); return out; }
    /** Columns are the retained basis vectors; requires a nonzero span. */
    public RationalMatrix basisMatrix() { if(basis.isEmpty()) throw MathFailure.undefined("Zero subspace has no column basis matrix"); Rational[][] a=new Rational[n][basis.size()]; for(int j=0;j<basis.size();j++) for(int i=0;i<n;i++) a[i][j]=basis.get(j)[i]; return new RationalMatrix(a); }
    /** Exact coordinates of v in the retained basis, or null when v is outside the span. */
    public Rational[] coordinates(Rational[] v) {
        check(v); Rational[] r=v.clone(); Rational[] c=zeros(basis.size());
        for(Map.Entry<Integer,Rational[]> e:reduced.entrySet()) { int p=e.getKey(); if(r[p].signum()==0) continue; Rational f=r[p]; Rational[] q=e.getValue(); for(int i=p;i<n;i++) if(q[i].signum()!=0) r[i]=r[i].subtract(f.multiply(q[i])); for(Map.Entry<Integer,Rational> x:combos.get(p).entrySet()) c[x.getKey()]=c[x.getKey()].add(f.multiply(x.getValue())); }
        for(Rational q:r) if(q.signum()!=0) return null;
        return c;
    }
    public static Rational[] zeros(int n) { Rational[] z=new Rational[n]; Arrays.fill(z,Rational.ZERO); return z; }
    public static Rational[] unit(int n,int i) { Rational[] z=zeros(n); z[i]=Rational.ONE; return z; }
    public static Rational[] apply(RationalMatrix a,Rational[] v) { Rational[] r=zeros(a.rows()); for(int i=0;i<a.rows();i++) { Rational s=Rational.ZERO; for(int j=0;j<a.columns();j++) if(v[j].signum()!=0&&a.get(i,j).signum()!=0) s=s.add(a.get(i,j).multiply(v[j])); r[i]=s; } return r; }
    public static Rational[] flatten(RationalMatrix a) { Rational[] r=new Rational[a.rows()*a.columns()]; for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) r[i*a.columns()+j]=a.get(i,j); return r; }
    public static RationalMatrix unflatten(Rational[] v,int rows,int cols) { Rational[][] a=new Rational[rows][cols]; for(int i=0;i<rows;i++) for(int j=0;j<cols;j++) a[i][j]=v[i*cols+j]; return new RationalMatrix(a); }
    /** Smallest subspace containing the seeds and invariant under every matrix in the list. */
    public static Echelon invariantClosure(List<RationalMatrix> operators,List<Rational[]> seeds,int n) {
        Echelon e=new Echelon(n); Deque<Rational[]> queue=new ArrayDeque<>();
        for(Rational[] s:seeds) if(e.add(s)) queue.add(s);
        while(!queue.isEmpty()) { Rational[] v=queue.poll(); for(RationalMatrix a:operators) { Rational[] w=apply(a,v); if(e.add(w)) queue.add(w); } }
        return e;
    }
}
