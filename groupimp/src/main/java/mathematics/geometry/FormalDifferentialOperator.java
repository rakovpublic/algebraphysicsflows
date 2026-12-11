package mathematics.geometry;

import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * Linear differential operator P = sum_alpha a_alpha(x) d^alpha acting on Cl(d)-valued functions of n variables, with
 * coefficients CliffordFunction acting by left multiplication.  Composition uses the exact Leibniz rule
 * a d^alpha (b d^beta) = sum_{gamma<=alpha} C(alpha,gamma) a (d^gamma b) d^{alpha-gamma+beta}; equality is exact.
 */
public final class FormalDifferentialOperator implements Serializable {
    private static final long serialVersionUID=1L;
    final int d,n; final TreeMap<List<Integer>,CliffordFunction> terms;
    static final Comparator<List<Integer>> ORDER=(x,y)->{ int sx=0,sy=0; for(int v:x) sx+=v; for(int v:y) sy+=v; if(sx!=sy) return Integer.compare(sy,sx); for(int i=0;i<x.size();i++) if(!x.get(i).equals(y.get(i))) return Integer.compare(y.get(i),x.get(i)); return 0; };
    FormalDifferentialOperator(int d,int n) { this.d=d; this.n=n; terms=new TreeMap<>(ORDER); }
    public static FormalDifferentialOperator zero(int d,int n) { return new FormalDifferentialOperator(d,n); }
    public static FormalDifferentialOperator multiplication(CliffordFunction a) { FormalDifferentialOperator p=new FormalDifferentialOperator(a.d,a.n); p.put(zeroIndex(a.n),a); return p; }
    public static FormalDifferentialOperator partial(int d,int n,int i) { FormalDifferentialOperator p=new FormalDifferentialOperator(d,n); List<Integer> k=new ArrayList<>(zeroIndex(n)); k.set(i,1); p.put(k,CliffordFunction.scalar(d,RationalFunction.constant(n,Rational.ONE))); return p; }
    static List<Integer> zeroIndex(int n) { List<Integer> z=new ArrayList<>(); for(int i=0;i<n;i++) z.add(0); return z; }
    void put(List<Integer> k,CliffordFunction a) { CliffordFunction s=terms.containsKey(k)?terms.get(k).add(a):a; if(s.isZero()) terms.remove(k); else terms.put(new ArrayList<>(k),s); }
    public int order() { int m=0; for(List<Integer> k:terms.keySet()) { int s=0; for(int v:k) s+=v; m=Math.max(m,s); } return m; }
    public Map<List<Integer>,CliffordFunction> terms() { return Collections.unmodifiableMap(terms); }
    public CliffordFunction coefficient(List<Integer> k) { CliffordFunction c=terms.get(k); return c==null?CliffordFunction.zero(d,n):c; }
    public FormalDifferentialOperator add(FormalDifferentialOperator o) { FormalDifferentialOperator r=copy(); for(Map.Entry<List<Integer>,CliffordFunction> e:o.terms.entrySet()) r.put(e.getKey(),e.getValue()); return r; }
    public FormalDifferentialOperator scale(RationalFunction f) { FormalDifferentialOperator r=new FormalDifferentialOperator(d,n); for(Map.Entry<List<Integer>,CliffordFunction> e:terms.entrySet()) r.put(e.getKey(),e.getValue().scale(f)); return r; }
    public FormalDifferentialOperator negate() { return scale(RationalFunction.constant(n,Rational.of(-1))); }
    public FormalDifferentialOperator subtract(FormalDifferentialOperator o) { return add(o.negate()); }
    /** Left multiplication by a Clifford function: a * P. */
    public FormalDifferentialOperator leftMultiply(CliffordFunction a) { FormalDifferentialOperator r=new FormalDifferentialOperator(d,n); for(Map.Entry<List<Integer>,CliffordFunction> e:terms.entrySet()) r.put(e.getKey(),a.multiply(e.getValue())); return r; }
    FormalDifferentialOperator copy() { FormalDifferentialOperator r=new FormalDifferentialOperator(d,n); r.terms.putAll(terms); return r; }
    /** this o other. */
    public FormalDifferentialOperator compose(FormalDifferentialOperator o) {
        if(order()+o.order()>6) throw MathFailure.undefined("Composition order limited to 6");
        FormalDifferentialOperator r=new FormalDifferentialOperator(d,n);
        for(Map.Entry<List<Integer>,CliffordFunction> a:terms.entrySet()) for(Map.Entry<List<Integer>,CliffordFunction> b:o.terms.entrySet()) {
            List<Integer> alpha=a.getKey(); List<int[]> gammas=new ArrayList<>(); sub(alpha,0,new int[n],gammas);
            for(int[] g:gammas) { long coef=1; CliffordFunction db=b.getValue(); List<Integer> k=new ArrayList<>(); for(int i=0;i<n;i++) { coef*=binom(alpha.get(i),g[i]); for(int t=0;t<g[i];t++) db=db.partial(i); k.add(alpha.get(i)-g[i]+b.getKey().get(i)); }
                if(db.isZero()) continue; r.put(k,a.getValue().multiply(db).scale(Rational.of(coef))); } }
        return r;
    }
    static void sub(List<Integer> a,int i,int[] cur,List<int[]> out) { if(i==a.size()) { out.add(cur.clone()); return; } for(int v=0;v<=a.get(i);v++) { cur[i]=v; sub(a,i+1,cur,out); } }
    static long binom(int n,int k) { long r=1; for(int i=1;i<=k;i++) r=r*(n-k+i)/i; return r; }
    /** Apply to a Cl-valued function. */
    public CliffordFunction apply(CliffordFunction psi) { CliffordFunction r=CliffordFunction.zero(d,n); for(Map.Entry<List<Integer>,CliffordFunction> e:terms.entrySet()) { CliffordFunction v=psi; for(int i=0;i<n;i++) for(int t=0;t<e.getKey().get(i);t++) v=v.partial(i); r=r.add(e.getValue().multiply(v)); } return r; }
    public boolean sameAs(FormalDifferentialOperator o) { FormalDifferentialOperator z=subtract(o); return z.terms.isEmpty(); }
    @Override public String toString() { return "FDO(order "+order()+", "+terms.size()+" terms)"; }
}
