package mathematics.structures;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.geometry.RationalFunction;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;

/**
 * G8 modules: the Virasoro Verma module M(c,h) with PBW basis L_{-m1}..L_{-mk}|h> (m1>=..>=mk>=1), exact action of
 * every mode L_n by straightening with [L_m,L_n]=(m-n)L_{m+n}+c/12(m^3-m)delta_{m+n,0}, coefficients in Q[c,h].
 * Shapovalov (Gram) matrices, their determinants as polynomials in (c,h) (fraction-free Bareiss), singular vectors
 * (kernel of the Gram matrix, re-verified by L_1 v = L_2 v = 0), graded dimensions of the simple quotient L(c,h)
 * (rank of Gram matrices) versus the universal vacuum module V^c = M(c,0)/<L_{-1}|0>>.
 */
public final class VirasoroVerma implements java.io.Serializable {
    private VirasoroVerma() {}
    public static final int MAX_LEVEL=7;
    static MultivariatePolynomial c() { return MultivariatePolynomial.variable(2,0); }
    static MultivariatePolynomial h() { return MultivariatePolynomial.variable(2,1); }
    static MultivariatePolynomial k(Rational q) { return MultivariatePolynomial.constant(2,q); }
    /** Partitions of N as nonincreasing lists. */
    public static List<List<Integer>> partitions(int N) { List<List<Integer>> out=new ArrayList<>(); part(N,N,new ArrayList<Integer>(),out); return out; }
    private static void part(int n,int max,List<Integer> cur,List<List<Integer>> out) { if(n==0) { out.add(new ArrayList<>(cur)); return; } for(int p=Math.min(n,max);p>=1;p--) { cur.add(p); part(n-p,p,cur,out); cur.remove(cur.size()-1); } }
    static void acc(Map<List<Integer>,MultivariatePolynomial> v,List<Integer> w,MultivariatePolynomial q) { if(q.isZero()) return; MultivariatePolynomial s=v.containsKey(w)?v.get(w).add(q):q; if(s.isZero()) v.remove(w); else v.put(w,s); }
    /** L_n applied to the PBW word w (memoised). */
    static Map<List<Integer>,MultivariatePolynomial> apply(int n,List<Integer> w,Map<String,Map<List<Integer>,MultivariatePolynomial>> memo) {
        String key=n+":"+w; Map<List<Integer>,MultivariatePolynomial> r=memo.get(key); if(r!=null) return r; r=new HashMap<>();
        if(w.isEmpty()) { if(n==0) acc(r,w,h()); else if(n<0) acc(r,Collections.singletonList(-n),k(Rational.ONE)); }
        else if(n<0&&-n>=w.get(0)) { List<Integer> nw=new ArrayList<>(); nw.add(-n); nw.addAll(w); acc(r,nw,k(Rational.ONE)); }
        else { int m1=w.get(0); List<Integer> rest=w.subList(1,w.size());
            for(Map.Entry<List<Integer>,MultivariatePolynomial> e:apply(n,rest,memo).entrySet()) for(Map.Entry<List<Integer>,MultivariatePolynomial> f:apply(-m1,e.getKey(),memo).entrySet()) acc(r,f.getKey(),e.getValue().multiply(f.getValue()));
            if(n+m1!=0) for(Map.Entry<List<Integer>,MultivariatePolynomial> e:apply(n-m1,rest,memo).entrySet()) acc(r,e.getKey(),e.getValue().scale(Rational.of(n+m1)));
            if(n==m1) { Rational cc=Rational.of((long)n*n*n-n,12); acc(r,new ArrayList<>(rest),c().scale(cc)); } }
        memo.put(key,r); return r;
    }
    /** L_n v for a vector v in M(c,h). */
    public static Map<List<Integer>,MultivariatePolynomial> act(int n,Map<List<Integer>,MultivariatePolynomial> v) { Map<String,Map<List<Integer>,MultivariatePolynomial>> memo=new HashMap<>(); Map<List<Integer>,MultivariatePolynomial> out=new HashMap<>(); for(Map.Entry<List<Integer>,MultivariatePolynomial> e:v.entrySet()) for(Map.Entry<List<Integer>,MultivariatePolynomial> f:apply(n,e.getKey(),memo).entrySet()) acc(out,f.getKey(),e.getValue().multiply(f.getValue())); return out; }
    /** Shapovalov matrix at level N with entries in Q[c,h]. */
    public static MultivariatePolynomial[][] gram(int N) {
        if(N<0||N>MAX_LEVEL) throw MathFailure.undefined("Level 0.."+MAX_LEVEL); List<List<Integer>> b=partitions(N); int d=b.size(); MultivariatePolynomial[][] g=new MultivariatePolynomial[d][d]; Map<String,Map<List<Integer>,MultivariatePolynomial>> memo=new HashMap<>();
        for(int j=0;j<d;j++) { for(int i=0;i<d;i++) { Map<List<Integer>,MultivariatePolynomial> v=new HashMap<>(); v.put(b.get(j),k(Rational.ONE)); List<Integer> u=b.get(i);
                for(int t=0;t<u.size();t++) { Map<List<Integer>,MultivariatePolynomial> nv=new HashMap<>(); for(Map.Entry<List<Integer>,MultivariatePolynomial> e:v.entrySet()) for(Map.Entry<List<Integer>,MultivariatePolynomial> f:apply(u.get(t),e.getKey(),memo).entrySet()) acc(nv,f.getKey(),e.getValue().multiply(f.getValue())); v=nv; }
                MultivariatePolynomial x=v.get(Collections.<Integer>emptyList()); g[i][j]=x==null?k(Rational.ZERO):x; } }
        return g;
    }
    /** Fraction-free (Bareiss) determinant over Q[c,h] using exact multivariate division. */
    public static MultivariatePolynomial determinant(MultivariatePolynomial[][] a) {
        int n=a.length; if(n==0) return k(Rational.ONE); MultivariatePolynomial[][] m=new MultivariatePolynomial[n][]; for(int i=0;i<n;i++) m[i]=a[i].clone(); MultivariatePolynomial prev=k(Rational.ONE); int sign=1;
        for(int p=0;p<n-1;p++) { if(m[p][p].isZero()) { int s=-1; for(int r=p+1;r<n;r++) if(!m[r][p].isZero()) { s=r; break; } if(s<0) return k(Rational.ZERO); MultivariatePolynomial[] t=m[p]; m[p]=m[s]; m[s]=t; sign=-sign; }
            for(int i=p+1;i<n;i++) for(int j=p+1;j<n;j++) { MultivariatePolynomial num=m[i][j].multiply(m[p][p]).subtract(m[i][p].multiply(m[p][j])); MultivariatePolynomial q=RationalFunction.divideExact(num,prev); if(q==null) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Bareiss division not exact"); m[i][j]=q; }
            prev=m[p][p]; }
        return sign>0?m[n-1][n-1]:m[n-1][n-1].negate();
    }
    static RationalMatrix evaluate(MultivariatePolynomial[][] g,Rational cv,Rational hv) { RationalVector pt=new RationalVector(new Rational[]{cv,hv}); Rational[][] r=new Rational[g.length][g.length]; for(int i=0;i<g.length;i++) for(int j=0;j<g.length;j++) r[i][j]=g[i][j].evaluate(pt); return new RationalMatrix(r); }
    /** dim L(c,h)_N for N=0..maxLevel: rank of the Gram matrix at (c,h). */
    public static List<Integer> simpleQuotientDimensions(Rational cv,Rational hv,int maxLevel) { List<Integer> out=new ArrayList<>(); for(int N=0;N<=maxLevel;N++) out.add(evaluate(gram(N),cv,hv).rank()); return out; }
    /** dim V^c_N = #partitions of N with no part 1 (PBW basis L_{-n}, n>=2, of the universal Virasoro vertex algebra). */
    public static List<Integer> universalVacuumDimensions(int maxLevel) { List<Integer> out=new ArrayList<>(); for(int N=0;N<=maxLevel;N++) { int c=0; for(List<Integer> p:partitions(N)) if(!p.contains(1)) c++; out.add(c); } return out; }
    /** Singular vectors at level N for (c,h): kernel of the Gram matrix, each verified by L_1 v = 0 and L_2 v = 0 exactly. */
    public static List<Map<List<Integer>,Rational>> singularVectors(Rational cv,Rational hv,int N) {
        List<List<Integer>> b=partitions(N); RationalMatrix g=evaluate(gram(N),cv,hv); List<Map<List<Integer>,Rational>> out=new ArrayList<>(); Rational[][] arr=new Rational[b.size()][b.size()]; for(int i=0;i<b.size();i++) for(int j=0;j<b.size();j++) arr[i][j]=g.get(i,j);
        for(RationalVector v:ExactLinear.nullspace(arr,b.size())) { Map<List<Integer>,MultivariatePolynomial> vec=new HashMap<>(); Map<List<Integer>,Rational> plain=new LinkedHashMap<>(); for(int i=0;i<b.size();i++) if(v.get(i).signum()!=0) { vec.put(b.get(i),k(v.get(i))); plain.put(b.get(i),v.get(i)); }
            RationalVector pt=new RationalVector(new Rational[]{cv,hv}); for(int n=1;n<=2;n++) for(MultivariatePolynomial q:act(n,vec).values()) if(q.evaluate(pt).signum()!=0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Gram-kernel vector is not singular (L_"+n+" v != 0)");
            out.add(plain); }
        return out;
    }
    /** Kac oracle at c = 13 - 6(t + 1/t): h_{r,s}(t) = (r^2-1)t/4 - (rs-1)/2 + (s^2-1)/(4t). */
    public static Rational centralCharge(Rational t) { return Rational.of(13).subtract(Rational.of(6).multiply(t.add(Rational.ONE.divide(t)))); }
    public static Rational kacWeight(int r,int s,Rational t) { return Rational.of((long)r*r-1).multiply(t).divide(Rational.of(4)).subtract(Rational.of((long)r*s-1,2)).add(Rational.of((long)s*s-1).divide(Rational.of(4).multiply(t))); }
}
