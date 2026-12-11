package mathematics.structures;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * G8: finitely presented Lie conformal algebra (lambda-bracket presentation) R = C[d] (x) span(generators) + C*|0>,
 * the data of a universal enveloping vertex algebra V(R).  The bracket [a_lambda b] = sum_j lambda^j/j! a_(j)b is
 * given on generators and extended by sesquilinearity [da_lambda b] = -lambda [a_lambda b],
 * [a_lambda db] = (lambda+d)[a_lambda b].  Skew-symmetry and the Jacobi identity
 * [a_lambda [b_mu c]] - [b_mu [a_lambda c]] = [[a_lambda b]_{lambda+mu} c] are verified as exact polynomial identities in
 * (lambda, mu), i.e. for all modes simultaneously.  Mode commutators follow from the Borcherds commutator formula
 * [a_(m), b_(n)] = sum_j C(m,j) (a_(j)b)_(m+n-j) with symbolic m, n (graded modes a_m = a_(m+Delta_a-1)).
 * The vacuum |0> is central with d|0> = 0 and |0>_(k) = delta_{k,-1}.
 */
public final class LambdaBracketAlgebra implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int VACUUM=-1;
    /** Element of R: (generator or VACUUM, derivative order) -> coefficient. */
    public static final class Elem implements Serializable {
        private static final long serialVersionUID=1L;
        final TreeMap<List<Integer>,Rational> c=new TreeMap<>((Comparator<List<Integer>>&java.io.Serializable)(x,y)->{ int a=Integer.compare(x.get(0),y.get(0)); return a!=0?a:Integer.compare(x.get(1),y.get(1)); });
        public static Elem of(int g,int d,Rational q) { Elem e=new Elem(); e.add(g,d,q); return e; }
        public static Elem vacuum(Rational q) { return of(VACUUM,0,q); }
        public Elem plus(int g,int d,Rational q) { Elem e=copy(); e.add(g,d,q); return e; }
        void add(int g,int d,Rational q) { if(q.signum()==0) return; if(g==VACUUM&&d>0) return; List<Integer> k=Arrays.asList(g,d); Rational s=c.getOrDefault(k,Rational.ZERO).add(q); if(s.signum()==0) c.remove(k); else c.put(k,s); }
        Elem copy() { Elem e=new Elem(); e.c.putAll(c); return e; }
        Elem d() { Elem e=new Elem(); for(Map.Entry<List<Integer>,Rational> t:c.entrySet()) e.add(t.getKey().get(0),t.getKey().get(1)+1,t.getValue()); return e; }
        public boolean isZero() { return c.isEmpty(); }
        public Map<List<Integer>,Rational> terms() { return Collections.unmodifiableMap(c); }
        @Override public boolean equals(Object o) { return o instanceof Elem&&c.equals(((Elem)o).c); }
        @Override public int hashCode() { return c.hashCode(); }
        @Override public String toString() { return c.toString(); }
    }
    /** Polynomial in (lambda, mu) with coefficients in R: key (pl, pm, g, d). */
    static final class LPoly implements java.io.Serializable { final Map<List<Integer>,Rational> t=new HashMap<>();
        void add(int pl,int pm,int g,int d,Rational q) { if(q.signum()==0||(g==VACUUM&&d>0)) return; List<Integer> k=Arrays.asList(pl,pm,g,d); Rational s=t.getOrDefault(k,Rational.ZERO).add(q); if(s.signum()==0) t.remove(k); else t.put(k,s); }
        void addAll(LPoly o,Rational s) { for(Map.Entry<List<Integer>,Rational> e:o.t.entrySet()) add(e.getKey().get(0),e.getKey().get(1),e.getKey().get(2),e.getKey().get(3),e.getValue().multiply(s)); }
        boolean isZero() { return t.isEmpty(); } }
    final int n; final int[] weight; final Map<Integer,Elem>[][] table; final String name;
    /** products[a][b] = map j -> a_(j)b; every ordered pair of generators must be present (possibly empty). */
    @SuppressWarnings("unchecked")
    public LambdaBracketAlgebra(String name,int[] weights,List<List<Map<Integer,Elem>>> products) {
        this.name=name; n=weights.length; if(n<1||n>8) throw MathFailure.invalid("1..8 generating fields"); weight=weights.clone(); table=new Map[n][n];
        if(products.size()!=n) throw MathFailure.invalid("Need an n x n table of j-products");
        for(int a=0;a<n;a++) { if(products.get(a).size()!=n) throw MathFailure.invalid("Need an n x n table of j-products"); for(int b=0;b<n;b++) { table[a][b]=new TreeMap<>(products.get(a).get(b)); for(Map.Entry<Integer,Elem> e:table[a][b].entrySet()) { if(e.getKey()<0||e.getKey()>8) throw MathFailure.invalid("j-products are indexed 0..8"); for(List<Integer> k:e.getValue().c.keySet()) if(k.get(0)<VACUUM||k.get(0)>=n||k.get(1)<0) throw MathFailure.invalid("Bracket value outside R"); } } }
    }
    public int generators() { return n; }
    public int weight(int g) { return g==VACUUM?0:weight[g]; }
    public String name() { return name; }
    static Rational fact(int j) { BigInteger f=BigInteger.ONE; for(int i=2;i<=j;i++) f=f.multiply(BigInteger.valueOf(i)); return new Rational(f,BigInteger.ONE); }
    static long binom(int n,int k) { if(k<0||k>n) return 0; long r=1; for(int i=1;i<=k;i++) r=r*(n-k+i)/i; return r; }
    /**
     * [ (d^dl gl) _x (d^dr gr) ] where x = alpha*lambda + beta*mu, as an LPoly (coefficient factor q, extra powers
     * lambda^pl0 mu^pm0).  Uses (-x)^dl (x+d)^dr [gl_x gr].
     */
    void bracketTerm(int gl,int dl,int gr,int dr,int alpha,int beta,Rational q,int pl0,int pm0,LPoly out) {
        if(gl==VACUUM||gr==VACUUM) return;
        for(Map.Entry<Integer,Elem> e:table[gl][gr].entrySet()) { int j=e.getKey(); Rational cj=q.divide(fact(j));
            // x^j (-x)^dl (x+d)^dr = sum_k C(dr,k) (-1)^dl x^{j+dl+dr-k} d^k
            for(int k=0;k<=dr;k++) { int p=j+dl+dr-k; Rational ck=cj.multiply(Rational.of(binom(dr,k))).multiply(Rational.of(dl%2==0?1:-1));
                for(Map.Entry<List<Integer>,Rational> t:e.getValue().c.entrySet()) { int g=t.getKey().get(0),d=t.getKey().get(1)+k; if(g==VACUUM&&d>0) continue;
                    // x^p = (alpha lambda + beta mu)^p
                    for(int i=0;i<=p;i++) { long bc=binom(p,i); Rational coef=ck.multiply(t.getValue()).multiply(Rational.of(bc)); if(alpha==0&&i>0) continue; if(beta==0&&p-i>0) continue; int li=alpha==0?0:i, mi=beta==0?0:p-i; out.add(pl0+li,pm0+mi,g,d,coef); } } } }
    }
    /** Exact Jacobi identity for generators (a,b,c). */
    public boolean jacobi(int a,int b,int c) {
        LPoly lhs=new LPoly(),rhs=new LPoly();
        // [a_l [b_m c]]
        for(Map.Entry<Integer,Elem> e:table[b][c].entrySet()) { int j=e.getKey(); for(Map.Entry<List<Integer>,Rational> t:e.getValue().c.entrySet()) bracketTerm(a,0,t.getKey().get(0),t.getKey().get(1),1,0,t.getValue().divide(fact(j)),0,j,lhs); }
        // - [b_m [a_l c]]
        LPoly t2=new LPoly(); for(Map.Entry<Integer,Elem> e:table[a][c].entrySet()) { int j=e.getKey(); for(Map.Entry<List<Integer>,Rational> t:e.getValue().c.entrySet()) bracketTerm(b,0,t.getKey().get(0),t.getKey().get(1),0,1,t.getValue().divide(fact(j)),j,0,t2); }
        lhs.addAll(t2,Rational.of(-1));
        // [[a_l b]_{l+m} c]
        for(Map.Entry<Integer,Elem> e:table[a][b].entrySet()) { int j=e.getKey(); for(Map.Entry<List<Integer>,Rational> t:e.getValue().c.entrySet()) bracketTerm(t.getKey().get(0),t.getKey().get(1),c,0,1,1,t.getValue().divide(fact(j)),j,0,rhs); }
        lhs.addAll(rhs,Rational.of(-1)); return lhs.isZero();
    }
    /** Exact skew-symmetry [b_lambda a] = -[a_{-lambda-d} b]. */
    public boolean skew(int a,int b) {
        LPoly l=new LPoly(); for(Map.Entry<Integer,Elem> e:table[b][a].entrySet()) for(Map.Entry<List<Integer>,Rational> t:e.getValue().c.entrySet()) l.add(e.getKey(),0,t.getKey().get(0),t.getKey().get(1),t.getValue().divide(fact(e.getKey())));
        for(Map.Entry<Integer,Elem> e:table[a][b].entrySet()) { int j=e.getKey(); for(int k=0;k<=j;k++) { // (-l-d)^j = sum_k C(j,k) (-l)^{j-k} (-d)^k
                Rational coef=Rational.of(binom(j,k)).multiply(Rational.of(j%2==0?1:-1)).divide(fact(j));
                for(Map.Entry<List<Integer>,Rational> t:e.getValue().c.entrySet()) l.add(j-k,0,t.getKey().get(0),t.getKey().get(1)+k,coef.multiply(t.getValue())); } }
        return l.isZero();
    }
    /** All skew-symmetry and Jacobi checks; returns the failing instances (empty = valid Lie conformal algebra). */
    public List<String> violations() { List<String> out=new ArrayList<>(); for(int a=0;a<n;a++) for(int b=0;b<n;b++) if(!skew(a,b)) out.add("skew("+a+","+b+")"); for(int a=0;a<n;a++) for(int b=0;b<n;b++) for(int c=0;c<n;c++) if(!jacobi(a,b,c)) out.add("jacobi("+a+","+b+","+c+")"); return out; }
    /** Locality order N(a,b) = 1 + max{j : a_(j)b != 0} (0 if the fields commute): (z-w)^N [a(z),b(w)] = 0. */
    public int locality(int a,int b) { int m=-1; for(Map.Entry<Integer,Elem> e:table[a][b].entrySet()) if(!e.getValue().isZero()) m=Math.max(m,e.getKey()); return m+1; }
    /** Homogeneity: a_(j)b has conformal weight Delta_a + Delta_b - j - 1 in every term (Delta(d^k g)=Delta_g+k). */
    public boolean graded() { for(int a=0;a<n;a++) for(int b=0;b<n;b++) for(Map.Entry<Integer,Elem> e:table[a][b].entrySet()) for(List<Integer> k:e.getValue().c.keySet()) if(weight(k.get(0))+k.get(1)!=weight[a]+weight[b]-e.getKey()-1) return false; return true; }
    /**
     * Graded mode commutator [a_m, b_n] = sum_g P_g(m,n) g_{m+n} + Q(m,n) delta_{m+n,0} |0> with symbolic m, n
     * (polynomials in two variables, index 0 = m, 1 = n).  Returns map generator (VACUUM for the central term) -> polynomial.
     */
    public Map<Integer,MultivariatePolynomial> modeCommutator(int a,int b) {
        if(!graded()) throw MathFailure.undefined("Graded modes need a homogeneous presentation");
        Map<Integer,MultivariatePolynomial> out=new TreeMap<>(); MultivariatePolynomial m=MultivariatePolynomial.variable(2,0),nn=MultivariatePolynomial.variable(2,1),one=MultivariatePolynomial.constant(2,Rational.ONE);
        MultivariatePolynomial M=m.add(one.scale(Rational.of(weight[a]-1))),N=nn.add(one.scale(Rational.of(weight[b]-1)));
        for(Map.Entry<Integer,Elem> e:table[a][b].entrySet()) { int j=e.getKey(); MultivariatePolynomial cmj=falling(M,j).scale(Rational.ONE.divide(fact(j))); MultivariatePolynomial K=M.add(N).subtract(one.scale(Rational.of(j)));
            for(Map.Entry<List<Integer>,Rational> t:e.getValue().c.entrySet()) { int g=t.getKey().get(0),d=t.getKey().get(1); MultivariatePolynomial coef=cmj.multiply(falling(K,d)).scale(t.getValue()).scale(Rational.of(d%2==0?1:-1));
                out.merge(g,coef,MultivariatePolynomial::add); } }
        out.values().removeIf(MultivariatePolynomial::isZero); return out;
    }
    static MultivariatePolynomial falling(MultivariatePolynomial x,int k) { MultivariatePolynomial r=MultivariatePolynomial.constant(x.variableCount(),Rational.ONE); for(int i=0;i<k;i++) r=r.multiply(x.subtract(MultivariatePolynomial.constant(x.variableCount(),Rational.of(i)))); return r; }
    // ------------------------------------------------------------------ standard presentations
    static Map<Integer,Elem> prod(Object... jv) { Map<Integer,Elem> m=new TreeMap<>(); for(int i=0;i<jv.length;i+=2) m.put((Integer)jv[i],(Elem)jv[i+1]); return m; }
    /** Heisenberg: [a_lambda a] = kappa lambda |0>. */
    public static LambdaBracketAlgebra heisenberg(Rational kappa) { return new LambdaBracketAlgebra("Heisenberg(kappa="+kappa+")",new int[]{1},Collections.singletonList(Collections.singletonList(prod(1,Elem.vacuum(kappa))))); }
    /** Virasoro: [L_lambda L] = (d + 2 lambda) L + (c/12) lambda^3 |0>. */
    public static LambdaBracketAlgebra virasoro(Rational c) { return new LambdaBracketAlgebra("Virasoro(c="+c+")",new int[]{2},Collections.singletonList(Collections.singletonList(prod(0,Elem.of(0,1,Rational.ONE),1,Elem.of(0,0,Rational.of(2)),3,Elem.vacuum(c.divide(Rational.of(2))))))); }
    /** Affine current algebra of a Lie algebra with structure constants f[a][b][c] ([x_a,x_b] = sum_c f_ab^c x_c) and invariant form kappa(a,b), level k: [J^a_lambda J^b] = J^{[a,b]} + k lambda (a|b) |0>. */
    public static LambdaBracketAlgebra affine(String name,Rational[][][] f,Rational[][] form,Rational level) {
        int n=form.length; List<List<Map<Integer,Elem>>> t=new ArrayList<>();
        for(int a=0;a<n;a++) { List<Map<Integer,Elem>> row=new ArrayList<>(); for(int b=0;b<n;b++) { Elem e0=new Elem(); for(int c=0;c<n;c++) e0.add(c,0,f[a][b][c]); Map<Integer,Elem> m=new TreeMap<>(); if(!e0.isZero()) m.put(0,e0); Rational k=level.multiply(form[a][b]); if(k.signum()!=0) m.put(1,Elem.vacuum(k)); row.add(m); } t.add(row); }
        int[] w=new int[n]; Arrays.fill(w,1); return new LambdaBracketAlgebra(name,w,t);
    }
    /** sl2 in the basis (e,f,h): [e,f]=h, [h,e]=2e, [h,f]=-2f; trace form (e|f)=1, (h|h)=2. */
    public static LambdaBracketAlgebra affineSl2(Rational level) {
        Rational[][][] f=new Rational[3][3][3]; for(Rational[][] x:f) for(Rational[] y:x) Arrays.fill(y,Rational.ZERO);
        f[0][1][2]=Rational.ONE; f[1][0][2]=Rational.of(-1); f[2][0][0]=Rational.of(2); f[0][2][0]=Rational.of(-2); f[2][1][1]=Rational.of(-2); f[1][2][1]=Rational.of(2);
        Rational[][] form=new Rational[3][3]; for(Rational[] r:form) Arrays.fill(r,Rational.ZERO); form[0][1]=Rational.ONE; form[1][0]=Rational.ONE; form[2][2]=Rational.of(2);
        return affine("affine sl2 level "+level,f,form,level);
    }
}
