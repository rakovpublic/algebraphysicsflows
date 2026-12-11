package mathematics.structures;

import mathematics.analytic.Evidence;
import mathematics.analytic.MathStatus;
import mathematics.calculus.MultivariatePolynomial;
import mathematics.calculus.PolynomialMap;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * G2 extension of {@link PoissonElement}: Kontsevich graphs, graph bidifferential operators acting on formal generic
 * functions, and the order-hbar^3 star product.
 * <p>A graph of order k has internal vertices 0..k-1, each with an ordered pair of outgoing edges to distinct targets
 * among the other internal vertices and the two ground vertices L,R; it carries pi^{ij} at each internal vertex and
 * the operator B_G(f,g) = sum over edge indices of prod_v (d_{in(v)} pi^{i_v j_v}) d_{in(L)} f d_{in(R)} g.  Graphs
 * are reduced up to relabelling of internal vertices and edge swaps (sign -1 per swap); classes with an odd
 * automorphism are zero and dropped.  Operators are applied to formal generic functions f,g,h, so an identity between
 * tridifferential operators is decided exactly (coefficientwise) for a given polynomial Poisson structure.
 * <p>The order-3 weights are the unknowns of an ansatz over all admissible order-3 classes (L and R both receive
 * edges, giving the unit property); they are solved exactly from (i) associativity through hbar^3 on a declared set of
 * polynomial Poisson structures and (ii) the parity B_3(f,g) = -B_3(g,f), with B_1, B_2 the Campaign 32 Kontsevich
 * coefficients.  The solution is an associative order-3 deformation for every structure on which associativity is
 * verified; it is determined only up to the gauge/kernel directions reported, so it is not asserted to equal
 * Kontsevich's configuration-space integrals (which stay formal periods).
 */
public final class KontsevichGraphs implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int L=-1,R=-2;
    // ------------------------------------------------------------------ graphs
    public static final class Graph implements Serializable {
        private static final long serialVersionUID=1L;
        public final int order; final int[][] t;
        public Graph(int[][] targets) { order=targets.length; t=new int[order][]; for(int v=0;v<order;v++) { if(targets[v].length!=2) throw MathFailure.invalid("Each internal vertex has two edges"); t[v]=targets[v].clone(); for(int x:t[v]) if(x==v||x<R||x>=order) throw MathFailure.invalid("Edge target out of range or a loop"); if(t[v][0]==t[v][1]) throw MathFailure.invalid("Double edge"); } }
        public int target(int v,int e) { return t[v][e]; }
        String code() { StringBuilder s=new StringBuilder(); for(int[] e:t) s.append(sym(e[0])).append(sym(e[1])).append(' '); return s.toString().trim(); }
        static String sym(int x) { return x==L?"L":x==R?"R":Integer.toString(x); }
        /** Apply vertex permutation p (old v -> p[v]) and swap mask; returns the relabelled graph. */
        Graph relabel(int[] p,int mask) { int[][] n=new int[order][2]; for(int v=0;v<order;v++) { int a=map(t[v][0],p),b=map(t[v][1],p); if(((mask>>v)&1)==1) { int x=a; a=b; b=x; } n[p[v]]=new int[]{a,b}; } return new Graph(n); }
        static int map(int x,int[] p) { return x<0?x:p[x]; }
        Graph opposite() { int[][] n=new int[order][2]; for(int v=0;v<order;v++) for(int e=0;e<2;e++) n[v][e]=t[v][e]==L?R:t[v][e]==R?L:t[v][e]; return new Graph(n); }
        @Override public boolean equals(Object o) { return o instanceof Graph&&code().equals(((Graph)o).code()); }
        @Override public int hashCode() { return code().hashCode(); }
        @Override public String toString() { return "G["+code()+"]"; }
    }
    /** Canonical form: [canonical graph, sign] or null when the class is zero (odd automorphism). */
    static Object[] canonical(Graph g) {
        String best=null; Graph bg=null; int bs=0; Map<String,Integer> signs=new HashMap<>();
        for(int[] p:GaloisResolvents.permutations(g.order)) for(int mask=0;mask<(1<<g.order);mask++) { Graph h=g.relabel(p,mask); int sign=Integer.bitCount(mask)%2==0?1:-1; String c=h.code();
            Integer old=signs.get(c); if(old!=null&&old!=sign) return null; signs.put(c,sign); if(best==null||c.compareTo(best)<0) { best=c; bg=h; bs=sign; } }
        return new Object[]{bg,bs};
    }
    /** Admissible order-k graph classes (both ground vertices receive at least one edge), non-zero classes only. */
    public static List<Graph> classes(int k) {
        if(k<1||k>3) throw MathFailure.undefined("Graph enumeration supports orders 1..3");
        Set<Graph> out=new LinkedHashSet<>(); int[] opts=new int[k+2]; List<int[]> pairs=new ArrayList<>();
        List<Integer> targets=new ArrayList<>(); targets.add(L); targets.add(R); for(int v=0;v<k;v++) targets.add(v);
        int combos=1; for(int v=0;v<k;v++) combos*=targets.size()*targets.size();
        for(int c=0;c<combos;c++) { int x=c; int[][] t=new int[k][2]; boolean ok=true; for(int v=0;v<k;v++) { t[v][0]=targets.get(x%targets.size()); x/=targets.size(); t[v][1]=targets.get(x%targets.size()); x/=targets.size(); if(t[v][0]==t[v][1]||t[v][0]==v||t[v][1]==v) ok=false; }
            if(!ok) continue; boolean l=false,r=false; for(int[] e:t) for(int y:e) { if(y==L) l=true; if(y==R) r=true; } if(!l||!r) continue;
            Object[] cf=canonical(new Graph(t)); if(cf!=null) out.add((Graph)cf[0]); }
        return new ArrayList<>(out);
    }
    // ------------------------------------------------------------------ formal differential expressions in generic f,g,h
    /** Sum of c(x) * d^a f * d^b g * d^c h, key = derivative counts (3n entries); slots record which generic functions occur. */
    public static final class Expr implements Serializable {
        private static final long serialVersionUID=1L;
        final int n; final boolean[] slots; final Map<List<Integer>,MultivariatePolynomial> terms=new HashMap<>();
        Expr(int n,boolean[] slots) { this.n=n; this.slots=slots.clone(); }
        static Expr generic(int n,int slot) { boolean[] s=new boolean[3]; s[slot]=true; Expr e=new Expr(n,s); e.terms.put(new ArrayList<>(Collections.nCopies(3*n,0)),MultivariatePolynomial.constant(n,Rational.ONE)); return e; }
        void add(List<Integer> k,MultivariatePolynomial c) { if(c.isZero()) return; MultivariatePolynomial o=terms.get(k); MultivariatePolynomial s=o==null?c:o.add(c); if(s.isZero()) terms.remove(k); else terms.put(k,s); }
        Expr plus(Expr b,Rational scale) { boolean[] s=new boolean[3]; for(int i=0;i<3;i++) s[i]=slots[i]||b.slots[i]; Expr o=new Expr(n,s); for(Map.Entry<List<Integer>,MultivariatePolynomial> e:terms.entrySet()) o.add(e.getKey(),e.getValue()); for(Map.Entry<List<Integer>,MultivariatePolynomial> e:b.terms.entrySet()) o.add(e.getKey(),e.getValue().scale(scale)); return o; }
        Expr times(Expr b) { boolean[] s=new boolean[3]; for(int i=0;i<3;i++) { if(slots[i]&&b.slots[i]) throw MathFailure.undefined("Expressions share a generic function"); s[i]=slots[i]||b.slots[i]; } Expr o=new Expr(n,s);
            for(Map.Entry<List<Integer>,MultivariatePolynomial> x:terms.entrySet()) for(Map.Entry<List<Integer>,MultivariatePolynomial> y:b.terms.entrySet()) { List<Integer> k=new ArrayList<>(); for(int i=0;i<3*n;i++) k.add(x.getKey().get(i)+y.getKey().get(i)); o.add(k,x.getValue().multiply(y.getValue())); } return o; }
        Expr scale(MultivariatePolynomial c) { Expr o=new Expr(n,slots); for(Map.Entry<List<Integer>,MultivariatePolynomial> e:terms.entrySet()) o.add(e.getKey(),e.getValue().multiply(c)); return o; }
        Expr partial(int i) { Expr o=new Expr(n,slots); for(Map.Entry<List<Integer>,MultivariatePolynomial> e:terms.entrySet()) { o.add(e.getKey(),e.getValue().partial(i)); for(int s=0;s<3;s++) if(slots[s]) { List<Integer> k=new ArrayList<>(e.getKey()); k.set(s*n+i,k.get(s*n+i)+1); o.add(k,e.getValue()); } } return o; }
        public boolean isZero() { return terms.isEmpty(); }
        public int size() { return terms.size(); }
        /** Evaluate on concrete polynomials (f,g,h); absent slots are ignored. */
        public MultivariatePolynomial evaluate(MultivariatePolynomial f,MultivariatePolynomial g,MultivariatePolynomial h) {
            MultivariatePolynomial[] fs={f,g,h}; MultivariatePolynomial s=MultivariatePolynomial.constant(n,Rational.ZERO);
            for(Map.Entry<List<Integer>,MultivariatePolynomial> e:terms.entrySet()) { MultivariatePolynomial t=e.getValue(); for(int sl=0;sl<3;sl++) if(slots[sl]) { MultivariatePolynomial d=fs[sl]; for(int i=0;i<n;i++) for(int r=0;r<e.getKey().get(sl*n+i);r++) d=d.partial(i); t=t.multiply(d); if(t.isZero()) break; } s=s.add(t); } return s;
        }
    }
    // ------------------------------------------------------------------ operators
    final PoissonElement.Structure pi; final int n; final Map<String,MultivariatePolynomial> piCache=new HashMap<>();
    public KontsevichGraphs(PoissonElement.Structure pi) { this.pi=pi; n=pi.variables(); if(n>4) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Order-3 graph operators support <=4 variables"); }
    MultivariatePolynomial dPi(int a,int b,List<Integer> idx) { List<Integer> s=new ArrayList<>(idx); Collections.sort(s); String key=a+","+b+":"+s; MultivariatePolynomial r=piCache.get(key); if(r==null) { r=pi.pi(a,b); for(int i:s) r=r.partial(i); piCache.put(key,r); } return r; }
    static Expr derive(Expr x,List<Integer> idx,Map<List<Integer>,Expr> cache) { List<Integer> s=new ArrayList<>(idx); Collections.sort(s); Expr r=cache.get(s); if(r!=null) return r; if(s.isEmpty()) r=x; else { List<Integer> head=s.subList(0,s.size()-1); r=derive(x,head,cache).partial(s.get(s.size()-1)); } cache.put(new ArrayList<>(s),r); return r; }
    /** B_G(X,Y) for formal expressions X,Y with disjoint generic functions. */
    public Expr apply(Graph g,Expr x,Expr y) {
        int k=g.order,m=2*k; int[] idx=new int[m]; boolean[] s=new boolean[3]; for(int i=0;i<3;i++) s[i]=x.slots[i]||y.slots[i]; Expr out=new Expr(n,s);
        Map<List<Integer>,Expr> cx=new HashMap<>(),cy=new HashMap<>(); long total=1; for(int i=0;i<m;i++) total*=n;
        for(long c=0;c<total;c++) { long z=c; for(int i=0;i<m;i++) { idx[i]=(int)(z%n); z/=n; }
            MultivariatePolynomial coef=MultivariatePolynomial.constant(n,Rational.ONE); boolean zero=false;
            for(int v=0;v<k&&!zero;v++) { if(pi.pi(idx[2*v],idx[2*v+1]).isZero()) { zero=true; break; } List<Integer> in=new ArrayList<>(); for(int u=0;u<k;u++) for(int e=0;e<2;e++) if(g.t[u][e]==v) in.add(idx[2*u+e]); MultivariatePolynomial d=dPi(idx[2*v],idx[2*v+1],in); if(d.isZero()) zero=true; else coef=coef.multiply(d); }
            if(zero) continue; List<Integer> inL=new ArrayList<>(),inR=new ArrayList<>(); for(int u=0;u<k;u++) for(int e=0;e<2;e++) { if(g.t[u][e]==L) inL.add(idx[2*u+e]); if(g.t[u][e]==R) inR.add(idx[2*u+e]); }
            Expr dx=derive(x,inL,cx),dy=derive(y,inR,cy); if(dx.isZero()||dy.isZero()) continue; out=out.plus(dx.times(dy).scale(coef),Rational.ONE); }
        return out;
    }
    /** Weighted graph sum. */
    public Expr apply(Map<Graph,Rational> op,Expr x,Expr y) { boolean[] s=new boolean[3]; for(int i=0;i<3;i++) s[i]=x.slots[i]||y.slots[i]; Expr out=new Expr(n,s); for(Map.Entry<Graph,Rational> e:op.entrySet()) out=out.plus(apply(e.getKey(),x,y),e.getValue()); return out; }
    /** Campaign 32 coefficients as weighted graphs: B_1 = pi, B_2 = 1/2 pi^2 + 1/3 (G_a - G_b) - 1/6 G_c. */
    public static Map<Graph,Rational> order1() { Map<Graph,Rational> m=new LinkedHashMap<>(); m.put(new Graph(new int[][]{{L,R}}),Rational.ONE); return m; }
    public static Map<Graph,Rational> order2() { Map<Graph,Rational> m=new LinkedHashMap<>();
        m.put(new Graph(new int[][]{{L,R},{L,R}}),Rational.of(1,2)); m.put(new Graph(new int[][]{{L,1},{L,R}}),Rational.of(1,3)); m.put(new Graph(new int[][]{{R,1},{L,R}}),Rational.of(-1,3)); m.put(new Graph(new int[][]{{L,1},{R,0}}),Rational.of(-1,6)); return m; }
    static Expr unit(int n) { Expr e=new Expr(n,new boolean[3]); e.terms.put(new ArrayList<>(Collections.nCopies(3*n,0)),MultivariatePolynomial.constant(n,Rational.ONE)); return e; }
    /** Associator coefficient at hbar^order for the given coefficient list B_0..B_order (B_0 = product). */
    public Expr associator(List<Map<Graph,Rational>> b,int order) {
        Expr f=Expr.generic(n,0),g=Expr.generic(n,1),h=Expr.generic(n,2); boolean[] all={true,true,true}; Expr out=new Expr(n,all);
        for(int a=0;a<=order;a++) { int c=order-a; Expr fg=a==0?f.times(g):apply(b.get(a),f,g), gh=a==0?g.times(h):apply(b.get(a),g,h);
            Expr left=c==0?fg.times(h):apply(b.get(c),fg,h), right=c==0?f.times(gh):apply(b.get(c),f,gh); out=out.plus(left,Rational.ONE).plus(right,Rational.of(-1)); }
        return out;
    }
    // ------------------------------------------------------------------ order-3 solve
    public static final class Order3 implements Serializable {
        private static final long serialVersionUID=1L;
        public final List<Graph> classes; public final Map<Graph,Rational> weights; public final int rank,nullity,equations; public final List<RationalVector> kernel; public final Evidence evidence;
        Order3(List<Graph> c,Map<Graph,Rational> w,int r,int nl,int eq,List<RationalVector> k,Evidence e) { classes=c; weights=w; rank=r; nullity=nl; equations=eq; kernel=k; evidence=e; }
        public List<Map<Graph,Rational>> coefficients() { return Arrays.asList(null,order1(),order2(),weights); }
    }
    /** Solve the order-3 weights from associativity on the given structures and the parity constraint. */
    public static Order3 solveOrder3(List<PoissonElement.Structure> structures) {
        List<Graph> cls=classes(3); int m=cls.size(); Map<Graph,Integer> pos=new HashMap<>(); for(int i=0;i<m;i++) pos.put(cls.get(i),i);
        List<Rational[]> rows=new ArrayList<>();
        // parity: B_c(g,f) = s B_{c'}(f,g); require w_d + s_{d'} w_{d'} = 0
        for(int d=0;d<m;d++) { Object[] cf=canonical(cls.get(d).opposite()); if(cf==null) continue; int dp=pos.get((Graph)cf[0]); Rational[] r=ExactLinear.zeros(m+1); r[d]=r[d].add(Rational.ONE); r[dp]=r[dp].add(Rational.of((Integer)cf[1])); rows.add(r); }
        for(PoissonElement.Structure s:structures) {
            KontsevichGraphs kg=new KontsevichGraphs(s); List<Map<Graph,Rational>> b=Arrays.asList(null,order1(),order2(),new LinkedHashMap<Graph,Rational>());
            Expr known=kg.associator(b,3); Expr f=Expr.generic(kg.n,0),g=Expr.generic(kg.n,1),h=Expr.generic(kg.n,2);
            List<Expr> lc=new ArrayList<>(); for(Graph c:cls) { Expr e=kg.apply(c,f,g).times(h).plus(kg.apply(c,f.times(g),h),Rational.ONE).plus(f.times(kg.apply(c,g,h)),Rational.of(-1)).plus(kg.apply(c,f,g.times(h)),Rational.of(-1)); lc.add(e); }
            Set<List<Integer>> keys=new HashSet<>(known.terms.keySet()); for(Expr e:lc) keys.addAll(e.terms.keySet());
            for(List<Integer> k:keys) { Set<List<Integer>> mons=new HashSet<>(); if(known.terms.containsKey(k)) mons.addAll(known.terms.get(k).coefficients().keySet()); for(Expr e:lc) if(e.terms.containsKey(k)) mons.addAll(e.terms.get(k).coefficients().keySet());
                for(List<Integer> mon:mons) { Rational[] r=ExactLinear.zeros(m+1); for(int c=0;c<m;c++) { MultivariatePolynomial p=lc.get(c).terms.get(k); if(p!=null) r[c]=p.coefficients().getOrDefault(mon,Rational.ZERO); } MultivariatePolynomial p=known.terms.get(k); r[m]=p==null?Rational.ZERO:p.coefficients().getOrDefault(mon,Rational.ZERO).negate(); rows.add(r); } }
        }
        Object[] sol=solve(rows,m); if(sol==null) return new Order3(cls,null,-1,-1,rows.size(),null,Evidence.of(MathStatus.UNKNOWN,"order-3 weights").obligation("Associativity system is inconsistent on the declared structures: no graph-ansatz solution"));
        Rational[] w=(Rational[])sol[0]; Map<Graph,Rational> weights=new LinkedHashMap<>(); for(int c=0;c<m;c++) if(w[c].signum()!=0) weights.put(cls.get(c),w[c]);
        @SuppressWarnings("unchecked") List<RationalVector> ker=(List<RationalVector>)sol[2]; int rank=(Integer)sol[1];
        Evidence ev=Evidence.of(MathStatus.CONDITIONAL,"order-hbar^3 graph weights over Q").truncation(3).certificate("exact solution of "+rows.size()+" linear equations (associativity on "+structures.size()+" structures + parity), rank "+rank+" of "+m+" classes")
            .obligation("Universality for all Poisson structures is not proved; verify associativity per structure").obligation((m-rank)+" undetermined directions (gauge or operator-kernel) set to zero");
        return new Order3(cls,weights,rank,m-rank,rows.size(),ker,ev);
    }
    /** Exact Gaussian elimination: [particular solution, rank, kernel basis] or null when inconsistent. */
    static Object[] solve(List<Rational[]> rows,int m) {
        List<Rational[]> a=new ArrayList<>(); for(Rational[] r:rows) a.add(r.clone()); int[] pivCol=new int[m]; Arrays.fill(pivCol,-1); int rank=0;
        for(int col=0;col<m;col++) { int p=-1; for(int i=rank;i<a.size();i++) if(a.get(i)[col].signum()!=0) { p=i; break; } if(p<0) continue; Collections.swap(a,p,rank); Rational[] pr=a.get(rank); Rational inv=Rational.ONE.divide(pr[col]); for(int j=0;j<=m;j++) pr[j]=pr[j].multiply(inv);
            for(int i=0;i<a.size();i++) if(i!=rank&&a.get(i)[col].signum()!=0) { Rational f=a.get(i)[col]; Rational[] ri=a.get(i); for(int j=0;j<=m;j++) if(pr[j].signum()!=0) ri[j]=ri[j].subtract(f.multiply(pr[j])); } pivCol[rank]=col; rank++; }
        for(int i=rank;i<a.size();i++) if(a.get(i)[m].signum()!=0) return null;
        Rational[] x=ExactLinear.zeros(m); boolean[] isPiv=new boolean[m]; for(int i=0;i<rank;i++) { x[pivCol[i]]=a.get(i)[m]; isPiv[pivCol[i]]=true; }
        List<RationalVector> ker=new ArrayList<>(); for(int f=0;f<m;f++) if(!isPiv[f]) { Rational[] v=ExactLinear.zeros(m); v[f]=Rational.ONE; for(int i=0;i<rank;i++) v[pivCol[i]]=a.get(i)[f].negate(); ker.add(new RationalVector(v)); }
        return new Object[]{x,rank,ker};
    }
    /** Exact associativity check through hbar^order (<=3) of a coefficient list on this structure: list of associator sizes (0 = vanishes). */
    public List<Integer> associatorSizes(List<Map<Graph,Rational>> b,int order) { List<Integer> out=new ArrayList<>(); for(int k=1;k<=order;k++) out.add(associator(b,k).size()); return out; }
    /** Star product coefficients B_0..B_3 on concrete polynomials. */
    public List<MultivariatePolynomial> star(List<Map<Graph,Rational>> b,MultivariatePolynomial f,MultivariatePolynomial g) {
        Expr F=Expr.generic(n,0),G=Expr.generic(n,1); List<MultivariatePolynomial> out=new ArrayList<>(); out.add(f.multiply(g)); MultivariatePolynomial z=MultivariatePolynomial.constant(n,Rational.ZERO);
        for(int k=1;k<b.size();k++) out.add(apply(b.get(k),F,G).evaluate(f,g,z)); return out;
    }
    /** D_2(f) for a one-argument graph operator (edges into the ground go to L only). */
    public MultivariatePolynomial applyUnary(Map<Graph,Rational> d2,MultivariatePolynomial f) { MultivariatePolynomial z=MultivariatePolynomial.constant(n,Rational.ZERO); return apply(d2,Expr.generic(n,0),unit(n)).evaluate(f,z,z); }
    /**
     * Star product f *' g = D(D^{-1} f * D^{-1} g) mod hbar^4 for the gauge D = 1 + hbar^2 D_2 (D^{-1} = 1 - hbar^2 D_2 + O(hbar^4)),
     * computed on concrete polynomials.  Gauge-equivalent products are associative whenever * is.
     */
    public List<MultivariatePolynomial> gaugedStar(List<Map<Graph,Rational>> b,Map<Graph,Rational> d2,MultivariatePolynomial f,MultivariatePolynomial g) {
        MultivariatePolynomial z=MultivariatePolynomial.constant(n,Rational.ZERO); List<MultivariatePolynomial> out=new ArrayList<>(Collections.nCopies(4,z));
        MultivariatePolynomial df=applyUnary(d2,f),dg=applyUnary(d2,g); List<MultivariatePolynomial> s0=star(b,f,g),s1=star(b,df,g),s2=star(b,f,dg);
        for(int k=0;k<4;k++) { MultivariatePolynomial t=s0.get(k); if(k>=2) t=t.subtract(s1.get(k-2)).subtract(s2.get(k-2)).add(applyUnary(d2,s0.get(k-2))); out.set(k,t); }
        return out;
    }
    /** Coefficients of (f*g)*h - f*(g*h) through hbar^3 on concrete polynomials for a product given as a function. */
    public List<MultivariatePolynomial> concreteAssociator(java.util.function.BiFunction<MultivariatePolynomial,MultivariatePolynomial,List<MultivariatePolynomial>> star,MultivariatePolynomial f,MultivariatePolynomial g,MultivariatePolynomial h) {
        MultivariatePolynomial z=MultivariatePolynomial.constant(n,Rational.ZERO); List<MultivariatePolynomial> out=new ArrayList<>(Collections.nCopies(4,z)); List<MultivariatePolynomial> fg=star.apply(f,g),gh=star.apply(g,h);
        for(int a=0;a<4;a++) for(int c=0;a+c<4;c++) { out.set(a+c,out.get(a+c).add(star.apply(fg.get(a),h).get(c)).subtract(star.apply(f,gh.get(a)).get(c))); } return out;
    }
    public int variables() { return n; }
    // ------------------------------------------------------------------ lazily solved universal weights
    private static Order3 universal;
    /**
     * The order-3 weights solved (once, lazily) from associativity on three training structures: the quadratic-cubic
     * plane bracket x^2 y + y^3, the Nambu bracket of x y z + x^2 and the Nambu bracket of x^2+y^2+z^2, together with
     * the parity constraint.  Validation on further structures is the caller's job (tests use different brackets).
     */
    public static synchronized Order3 universalOrder3() { if(universal==null) { universal=solveOrder3(trainingStructures()); } return universal; }
    public static List<PoissonElement.Structure> trainingStructures() {
        MultivariatePolynomial x2=MultivariatePolynomial.variable(2,0),y2=MultivariatePolynomial.variable(2,1); MultivariatePolynomial x=MultivariatePolynomial.variable(3,0),y=MultivariatePolynomial.variable(3,1),z=MultivariatePolynomial.variable(3,2);
        return Arrays.asList(new PoissonElement.Structure(new PolynomialMap(new MultivariatePolynomial[]{x2.multiply(x2).multiply(y2).add(y2.multiply(y2).multiply(y2))})),nambu(x.multiply(y).multiply(z).add(x.multiply(x))),nambu(x.multiply(x).add(y.multiply(y)).add(z.multiply(z)))); }
    /** Nambu-Poisson bracket {x_i,x_j} = eps_ijk dC/dx_k on R^3 (upper components pi^01, pi^02, pi^12). */
    public static PoissonElement.Structure nambu(MultivariatePolynomial C) { return new PoissonElement.Structure(new PolynomialMap(new MultivariatePolynomial[]{C.partial(2),C.partial(1).negate(),C.partial(0)})); }
    /** Handle on the universal weight system through hbar^3; the order-3 weights are solved on first use only. */
    public static final class WeightSystem implements Serializable { private static final long serialVersionUID=1L; public static final WeightSystem UNIVERSAL=new WeightSystem(); private WeightSystem(){}
        public Order3 order3() { return universalOrder3(); }
        public List<Map<Graph,Rational>> coefficients() { return order3().coefficients(); }
        @Override public String toString() { return "Kontsevich weights through hbar^3"; }
        private Object readResolve() { return UNIVERSAL; } }
}
