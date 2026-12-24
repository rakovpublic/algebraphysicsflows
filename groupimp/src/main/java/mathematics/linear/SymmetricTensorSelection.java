package mathematics.linear;

import mathematics.numbers.Rational;
import mathematics.calculus.Polynomial;
import java.io.Serializable;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 100 (T8076-T8085, Rules 182-184, locks C40-C42, C53, C54): exact spectral analysis of a symmetric covariant 2-tensor U on a spatial slice with a positive-definite metric g.
 * All spectral statements are about the self-adjoint endomorphism U# = g^{-1} U (C54), never the raw coordinate components. Exact rational arithmetic only:
 * characteristic polynomial (Faddeev-LeVerrier), square-free part and the derivative gcd chain (multiplicity, Rule 183), Sturm isolation of lambda_min, a rational-root certificate,
 * a diagonalisability certificate (square-free part annihilates U#), the exact minimum eigenspace when lambda_min is rational, inertia by Descartes' rule (exact for real-rooted
 * polynomials), Rayleigh / frame values, g-orthonormality and the exact codimension of the eigenvalue-multiplicity stratum by tangent rank (C42).
 */
public final class SymmetricTensorSelection {
    private SymmetricTensorSelection() {}
    static final Rational Z = Rational.ZERO, O = Rational.ONE;

    // -------------------------------------------------------------------------------------------- matrices
    public static Rational[][] zero(int n, int m) { Rational[][] a = new Rational[n][m]; for (Rational[] r : a) Arrays.fill(r, Z); return a; }
    public static Rational[][] identity(int n) { Rational[][] a = zero(n, n); for (int i = 0; i < n; i++) a[i][i] = O; return a; }
    public static Rational[][] mul(Rational[][] a, Rational[][] b) { int n = a.length, m = b[0].length, k = b.length; Rational[][] o = zero(n, m);
        for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) { Rational s = Z; for (int t = 0; t < k; t++) s = s.add(a[i][t].multiply(b[t][j])); o[i][j] = s; } return o; }
    public static Rational[][] transpose(Rational[][] a) { Rational[][] o = new Rational[a[0].length][a.length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[j][i] = a[i][j]; return o; }
    public static Rational[][] add(Rational[][] a, Rational[][] b, Rational s) { Rational[][] o = new Rational[a.length][a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[i][j] = a[i][j].add(b[i][j].multiply(s)); return o; }
    public static Rational[][] scale(Rational[][] a, Rational s) { Rational[][] o = new Rational[a.length][a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[i][j] = a[i][j].multiply(s); return o; }
    public static Rational[] apply(Rational[][] a, Rational[] v) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) { Rational s = Z; for (int j = 0; j < v.length; j++) s = s.add(a[i][j].multiply(v[j])); o[i] = s; } return o; }
    public static Rational dot(Rational[] a, Rational[] b) { Rational s = Z; for (int i = 0; i < a.length; i++) s = s.add(a[i].multiply(b[i])); return s; }
    /** Bilinear form B(v, w) = v^T B w. */
    public static Rational form(Rational[][] b, Rational[] v, Rational[] w) { return dot(v, apply(b, w)); }
    public static boolean symmetric(Rational[][] a) { for (int i = 0; i < a.length; i++) { if (a[i].length != a.length) return false; for (int j = 0; j < i; j++) if (!a[i][j].equals(a[j][i])) return false; } return true; }
    public static Rational trace(Rational[][] a) { Rational s = Z; for (int i = 0; i < a.length; i++) s = s.add(a[i][i]); return s; }
    public static boolean isZero(Rational[][] a) { for (Rational[] r : a) for (Rational x : r) if (x.signum() != 0) return false; return true; }
    public static Rational det(Rational[][] a0) { int n = a0.length; Rational[][] a = copy(a0); Rational d = O;
        for (int c = 0; c < n; c++) { int p = -1; for (int r = c; r < n; r++) if (a[r][c].signum() != 0) { p = r; break; } if (p < 0) return Z;
            if (p != c) { Rational[] t = a[p]; a[p] = a[c]; a[c] = t; d = d.negate(); } d = d.multiply(a[c][c]);
            for (int r = c + 1; r < n; r++) { Rational f = a[r][c].divide(a[c][c]); if (f.signum() != 0) for (int k = c; k < n; k++) a[r][k] = a[r][k].subtract(f.multiply(a[c][k])); } } return d; }
    public static Rational[][] copy(Rational[][] a) { Rational[][] o = new Rational[a.length][]; for (int i = 0; i < a.length; i++) o[i] = a[i].clone(); return o; }
    public static Rational[][] inverse(Rational[][] a0) { int n = a0.length; Rational[][] a = copy(a0), b = identity(n);
        for (int c = 0; c < n; c++) { int p = -1; for (int r = c; r < n; r++) if (a[r][c].signum() != 0) { p = r; break; } if (p < 0) throw new ArithmeticException("singular");
            Rational[] t = a[p]; a[p] = a[c]; a[c] = t; t = b[p]; b[p] = b[c]; b[c] = t; Rational iv = O.divide(a[c][c]);
            for (int k = 0; k < n; k++) { a[c][k] = a[c][k].multiply(iv); b[c][k] = b[c][k].multiply(iv); }
            for (int r = 0; r < n; r++) if (r != c && a[r][c].signum() != 0) { Rational f = a[r][c]; for (int k = 0; k < n; k++) { a[r][k] = a[r][k].subtract(f.multiply(a[c][k])); b[r][k] = b[r][k].subtract(f.multiply(b[c][k])); } } } return b; }
    /** Exact rank of a list of row vectors. */
    public static int rank(List<Rational[]> rows) { if (rows.isEmpty()) return 0; Rational[][] a = rows.toArray(new Rational[0][]); a = copy(a); int m = a[0].length, r = 0;
        for (int c = 0; c < m && r < a.length; c++) { int p = -1; for (int i = r; i < a.length; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) continue;
            Rational[] t = a[p]; a[p] = a[r]; a[r] = t; for (int i = r + 1; i < a.length; i++) if (a[i][c].signum() != 0) { Rational f = a[i][c].divide(a[r][c]); for (int k = c; k < m; k++) a[i][k] = a[i][k].subtract(f.multiply(a[r][k])); } r++; } return r; }
    public static int rank(Rational[][] a) { return rank(Arrays.asList(a)); }
    /** Exact kernel basis (reduced row echelon). */
    public static List<Rational[]> kernel(Rational[][] a0) { int n = a0.length, m = a0[0].length; Rational[][] a = copy(a0); int[] piv = new int[n]; Arrays.fill(piv, -1); int r = 0;
        for (int c = 0; c < m && r < n; c++) { int p = -1; for (int i = r; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) continue;
            Rational[] t = a[p]; a[p] = a[r]; a[r] = t; Rational iv = O.divide(a[r][c]); for (int k = 0; k < m; k++) a[r][k] = a[r][k].multiply(iv);
            for (int i = 0; i < n; i++) if (i != r && a[i][c].signum() != 0) { Rational f = a[i][c]; for (int k = 0; k < m; k++) a[i][k] = a[i][k].subtract(f.multiply(a[r][k])); } piv[r] = c; r++; }
        Set<Integer> pc = new HashSet<>(); for (int i = 0; i < r; i++) pc.add(piv[i]); List<Rational[]> out = new ArrayList<>();
        for (int f = 0; f < m; f++) if (!pc.contains(f)) { Rational[] v = new Rational[m]; Arrays.fill(v, Z); v[f] = O; for (int i = 0; i < r; i++) v[piv[i]] = a[i][f].negate(); out.add(v); } return out; }
    /** Sylvester criterion: all leading principal minors positive. */
    public static boolean positiveDefinite(Rational[][] g) { if (!symmetric(g)) return false; for (int k = 1; k <= g.length; k++) { Rational[][] s = new Rational[k][k]; for (int i = 0; i < k; i++) s[i] = Arrays.copyOf(g[i], k); if (det(s).signum() <= 0) return false; } return true; }
    /** U# = g^{-1} U (C54); g must be symmetric positive definite and U symmetric. */
    public static Rational[][] sharp(Rational[][] g, Rational[][] u) { if (!positiveDefinite(g)) throw new IllegalArgumentException("spatial metric not positive definite"); if (!symmetric(u)) throw new IllegalArgumentException("U not symmetric"); return mul(inverse(g), u); }

    // -------------------------------------------------------------------------------------------- polynomials (coefficients low -> high)
    public static Rational[] trim(Rational[] p) { int d = p.length - 1; while (d >= 0 && p[d].signum() == 0) d--; return Arrays.copyOf(p, d + 1); }
    public static Rational eval(Rational[] p, Rational x) { Rational s = Z; for (int i = p.length - 1; i >= 0; i--) s = s.multiply(x).add(p[i]); return s; }
    public static Rational[] der(Rational[] p) { if (p.length <= 1) return new Rational[0]; Rational[] o = new Rational[p.length - 1]; for (int i = 1; i < p.length; i++) o[i - 1] = p[i].multiply(Rational.of(i)); return trim(o); }
    static Rational[][] divmod(Rational[] a, Rational[] b) { a = trim(a); b = trim(b); if (b.length == 0) throw new ArithmeticException("division by zero polynomial"); if (a.length < b.length) return new Rational[][]{new Rational[0], a};
        Rational[] q = new Rational[a.length - b.length + 1]; Arrays.fill(q, Z); Rational[] r = a.clone(); Rational lb = b[b.length - 1];
        for (int i = a.length - b.length; i >= 0; i--) { Rational c = r[i + b.length - 1].divide(lb); q[i] = c; if (c.signum() != 0) for (int j = 0; j < b.length; j++) r[i + j] = r[i + j].subtract(c.multiply(b[j])); }
        return new Rational[][]{trim(q), trim(r)}; }
    public static Rational[] monic(Rational[] p) { p = trim(p); if (p.length == 0) return p; Rational l = p[p.length - 1]; Rational[] o = new Rational[p.length]; for (int i = 0; i < p.length; i++) o[i] = p[i].divide(l); return o; }
    public static Rational[] gcd(Rational[] a, Rational[] b) { a = trim(a); b = trim(b); while (b.length > 0) { Rational[] r = divmod(a, b)[1]; a = b; b = r; } return monic(a); }
    public static Rational[] pmul(Rational[] a, Rational[] b) { if (a.length == 0 || b.length == 0) return new Rational[0]; Rational[] o = new Rational[a.length + b.length - 1]; Arrays.fill(o, Z); for (int i = 0; i < a.length; i++) for (int j = 0; j < b.length; j++) o[i + j] = o[i + j].add(a[i].multiply(b[j])); return trim(o); }
    public static Rational[] quotient(Rational[] a, Rational[] b) { Rational[][] qr = divmod(a, b); if (qr[1].length != 0) throw new ArithmeticException("not divisible"); return qr[0]; }
    /** det(x I - A) by Faddeev-LeVerrier (exact). */
    public static Rational[] charPoly(Rational[][] a) { int n = a.length; Rational[] c = new Rational[n + 1]; c[n] = O; Rational[][] m = zero(n, n);
        for (int k = 1; k <= n; k++) { Rational[][] am = mul(a, m); for (int i = 0; i < n; i++) am[i][i] = am[i][i].add(c[n - k + 1]); m = am; Rational[][] am2 = mul(a, m); c[n - k] = trace(am2).divide(Rational.of(-k)); } return c; }
    /** Evaluate a polynomial at a square matrix (Horner). */
    public static Rational[][] evalAt(Rational[] p, Rational[][] a) { int n = a.length; Rational[][] s = zero(n, n); for (int i = p.length - 1; i >= 0; i--) { s = mul(s, a); for (int j = 0; j < n; j++) s[j][j] = s[j][j].add(p[i]); } return s; }
    static List<Rational[]> sturm(Rational[] p) { List<Rational[]> s = new ArrayList<>(); s.add(trim(p)); Rational[] d = der(p); if (d.length == 0) return s; s.add(d);
        while (true) { Rational[] r = divmod(s.get(s.size() - 2), s.get(s.size() - 1))[1]; if (r.length == 0) break; Rational[] nr = new Rational[r.length]; for (int i = 0; i < r.length; i++) nr[i] = r[i].negate(); s.add(nr); } return s; }
    static int variations(List<Rational[]> s, Rational x) { int v = 0, last = 0; for (Rational[] p : s) { int sg = eval(p, x).signum(); if (sg == 0) continue; if (last != 0 && sg != last) v++; last = sg; } return v; }
    /** Number of distinct real roots of p in (lo, hi]. */
    public static int count(Rational[] p, Rational lo, Rational hi) { List<Rational[]> s = sturm(p); return variations(s, lo) - variations(s, hi); }
    public static Rational cauchy(Rational[] p) { p = trim(p); Rational l = p[p.length - 1], m = Z; for (int i = 0; i < p.length - 1; i++) { Rational a = p[i].divide(l); if (a.signum() < 0) a = a.negate(); if (a.compareTo(m) > 0) m = a; } return m.add(O); }
    static int signChanges(Rational[] p) { int v = 0, last = 0; for (Rational x : p) { int s = x.signum(); if (s == 0) continue; if (last != 0 && s != last) v++; last = s; } return v; }

    // -------------------------------------------------------------------------------------------- spectrum
    /** Exact spectral record of U# = g^{-1}U. */
    public static final class Spectrum {
        public final int n; public final Rational[] charPoly, squareFree; public final Rational lo, hi, lambdaMin; public final int multiplicity, distinctRoots; public final boolean diagonalisable, realRooted;
        public final List<Rational[]> eMin; public final int[] inertia; public final List<Integer> gcdChainDegrees;
        Spectrum(int n, Rational[] cp, Rational[] sq, Rational lo, Rational hi, Rational lm, int mult, int distinct, boolean diag, boolean real, List<Rational[]> e, int[] in, List<Integer> ch) {
            this.n = n; charPoly = cp; squareFree = sq; this.lo = lo; this.hi = hi; lambdaMin = lm; multiplicity = mult; distinctRoots = distinct; diagonalisable = diag; realRooted = real; eMin = e; inertia = in; gcdChainDegrees = ch; }
        public boolean exact() { return lambdaMin != null; }
        public String lambdaMinForm() { return lambdaMin != null ? lambdaMin.toString() : "root of " + Arrays.toString(squareFree) + " in (" + lo + ", " + hi + "]"; }
    }
    public static Spectrum spectrum(Rational[][] g, Rational[][] u) { Rational[][] a = sharp(g, u); int n = a.length; Rational[] cp = charPoly(a);
        Rational[] g1 = gcd(cp, der(cp)); Rational[] sq = monic(quotient(monic(cp), g1.length == 0 ? new Rational[]{O} : g1));
        List<Rational[]> chain = new ArrayList<>(); chain.add(monic(cp)); Rational[] cur = monic(cp); while (trim(cur).length > 1) { cur = gcd(cur, der(cur)); chain.add(cur); }
        List<Integer> deg = new ArrayList<>(); for (Rational[] c : chain) deg.add(trim(c).length - 1);
        Rational b = cauchy(sq), lo = b.negate(), hi = b; int distinct = count(sq, lo, hi); boolean real = distinct == sq.length - 1;
        // isolate the smallest root: shrink hi while (lo, hi] still contains a root and the interval holds more than one
        while (count(sq, lo, hi) > 1) { Rational mid = lo.add(hi).divide(Rational.of(2)); if (count(sq, lo, mid) >= 1) hi = mid; else lo = mid; }
        BigInteger lead = sqIntegerLead(sq); Rational width = Rational.of(1, 1);
        while (hi.subtract(lo).multiply(Rational.of(lead)).compareTo(width) >= 0) { Rational mid = lo.add(hi).divide(Rational.of(2)); if (count(sq, lo, mid) == 1) hi = mid; else lo = mid; }
        Rational lm = null; // a rational root k/lead with k in (lead*lo, lead*hi]
        Rational kl = lo.multiply(Rational.of(lead)), kh = hi.multiply(Rational.of(lead)); BigInteger k = floor(kh);
        if (Rational.of(k).compareTo(kl) > 0) { Rational cand = Rational.of(k).divide(Rational.of(lead)); if (eval(sq, cand).signum() == 0) lm = cand; }
        int mult = 0; for (Rational[] c : chain) if (trim(c).length > 1 && (lm != null ? eval(c, lm).signum() == 0 : count(c, lo, hi) == 1)) mult++;
        boolean diag = isZero(evalAt(sq, a)); List<Rational[]> e = null;
        if (lm != null) { Rational[][] sh = copy(a); for (int i = 0; i < n; i++) sh[i][i] = sh[i][i].subtract(lm); e = kernel(sh); }
        int[] in = new int[3]; Rational[] p = trim(cp); int z = 0; while (z < p.length && p[z].signum() == 0) z++;
        Rational[] pm = new Rational[p.length]; for (int i = 0; i < p.length; i++) pm[i] = (i % 2 == 1) ? p[i].negate() : p[i];
        in[0] = signChanges(p); in[1] = signChanges(pm); in[2] = z;
        return new Spectrum(n, cp, sq, lo, hi, lm, mult, distinct, diag, real, e, in, deg); }
    static BigInteger sqIntegerLead(Rational[] p) { BigInteger l = BigInteger.ONE; for (Rational x : p) l = l.divide(l.gcd(x.denominator())).multiply(x.denominator()); Rational lead = p[p.length - 1].multiply(Rational.of(l)); return lead.numerator().abs().max(BigInteger.ONE); }
    static BigInteger floor(Rational x) { BigInteger[] qr = x.numerator().divideAndRemainder(x.denominator()); return x.signum() < 0 && qr[1].signum() != 0 ? qr[0].subtract(BigInteger.ONE) : qr[0]; }

    /** An actual declared computational-budget boundary, not a mathematical no-go. */
    public static final class SpectralLimit extends RuntimeException {
        private static final long serialVersionUID=1L;
        SpectralLimit(String message){super(message);}
    }
    public static final int DEFAULT_ISOLATION_BUDGET=16384;
    public static final class RootInterval implements Serializable {
        private static final long serialVersionUID=1L;
        public final Rational lower,upper;
        public final int multiplicity;
        private RootInterval(Rational l,Rational h,int m){lower=l;upper=h;multiplicity=m;}
        @Override public String toString(){return "("+lower+","+upper+"]:"+multiplicity;}
    }
    /** E(alpha)=sum_j coefficients[j]*alpha^j, with alpha the chosen isolated root of squareFree.
     * Columns of E(alpha) span its entire eigenspace. No basis or preferred line is selected. */
    public static final class AlgebraicResolution implements Serializable {
        private static final long serialVersionUID=1L;
        public final Polynomial characteristic,squareFree;
        public final int dimension,isolationIntervals;
        private final List<RootInterval> roots;
        private final List<RationalMatrix> coefficients;
        private AlgebraicResolution(Polynomial cp,Polynomial q,int n,int work,List<RootInterval> r,List<RationalMatrix> c){
            characteristic=cp;squareFree=q;dimension=n;isolationIntervals=work;
            roots=Collections.unmodifiableList(new ArrayList<>(r));coefficients=Collections.unmodifiableList(new ArrayList<>(c));
        }
        public List<RootInterval> roots(){return roots;}
        public List<RationalMatrix> projectorCoefficients(){return coefficients;}
        public Polynomial projectorEntry(int row,int column){Rational[] p=new Rational[coefficients.size()];for(int k=0;k<p.length;k++)p[k]=coefficients.get(k).get(row,column);return new Polynomial(p);}
        public ProjectorSum sum(List<Integer> indices){return new ProjectorSum(this,indices);}
        public String canonical(){return characteristic+";sf="+squareFree+";roots="+roots+";E="+coefficients;}
    }
    /** Exact matrix entry sum_{i in indices} E(alpha_i); distinct indexed root evaluations need no common primitive field. */
    public static final class ProjectorSum implements Serializable {
        private static final long serialVersionUID=1L;
        public final AlgebraicResolution resolution;
        public final int rank;
        private final List<Integer> indices;
        private ProjectorSum(AlgebraicResolution r,List<Integer> ids){
            resolution=r;List<Integer> copy=new ArrayList<>(ids);int total=0,last=-1;
            for(Integer i:copy){if(i==null||i<=last||i>=r.roots.size())throw new IllegalArgumentException("ordered distinct root indices required");last=i;total+=r.roots.get(i).multiplicity;}
            indices=Collections.unmodifiableList(copy);rank=total;
        }
        public List<Integer> rootIndices(){return indices;}
        @Override public String toString(){return "sum E(alpha_i), i="+indices+", rank="+rank;}
    }
    private static void spectralBits(Rational x,int max,String stage){if(x==null)throw new IllegalArgumentException("null coefficient");if(x.numerator().bitLength()>max||x.denominator().bitLength()>max)throw new SpectralLimit(stage+" coefficient bit budget "+max+" exceeded");}
    public static AlgebraicResolution algebraicResolution(Rational[][] g,Rational[][] u){return algebraicResolution(g,u,DEFAULT_ISOLATION_BUDGET);}
    /** Reuses the established characteristic/Sturm engine. Square-free derivative-chain factors avoid endpoint errors at repeated rational roots. */
    public static AlgebraicResolution algebraicResolution(Rational[][] g,Rational[][] u,int intervalBudget){
        if(g==null||u==null||g.length==0||g.length!=u.length||intervalBudget<1)throw new IllegalArgumentException("nonempty compatible tensors and positive budget required");
        int n=g.length;if(n>32)throw new SpectralLimit("spatial dimension budget32 exceeded");
        for(Rational[][] a:new Rational[][][]{g,u})for(Rational[] row:a){if(row==null||row.length!=n)throw new IllegalArgumentException("square tensors required");for(Rational x:row)spectralBits(x,4096,"input");}
        Rational[][] a=sharp(g,u);Rational[] cp=charPoly(a);for(Rational x:cp)spectralBits(x,131072,"characteristic");
        Rational[] sq=monic(quotient(cp,gcd(cp,der(cp))));int d=sq.length-1;
        if(!isZero(evalAt(sq,a)))throw new IllegalStateException("self-adjoint square-free annihilator failed");
        List<Rational[]> st=sturm(sq);Rational bound=cauchy(sq);
        if(variations(st,bound.negate())-variations(st,bound)!=d)throw new IllegalStateException("self-adjoint spectrum not real");
        List<Rational[]> chain=new ArrayList<>();Rational[] current=cp;
        while(current.length>1){chain.add(monic(quotient(current,gcd(current,der(current)))));current=gcd(current,der(current));}
        Deque<Rational[]> pending=new ArrayDeque<>();pending.push(new Rational[]{bound.negate(),bound});List<RootInterval> roots=new ArrayList<>();int work=0,total=0;
        while(!pending.isEmpty()){
            if(++work>intervalBudget)throw new SpectralLimit("isolation interval budget "+intervalBudget+" exceeded after "+(work-1)+" processed intervals");
            Rational[] box=pending.pop();int count=variations(st,box[0])-variations(st,box[1]);if(count==0)continue;
            if(count==1){int m=0;for(Rational[] f:chain)if(count(f,box[0],box[1])==1)m++;if(m<1)throw new IllegalStateException("missing root multiplicity");roots.add(new RootInterval(box[0],box[1],m));total+=m;}
            else{Rational mid=box[0].add(box[1]).divide(Rational.of(2));pending.push(new Rational[]{mid,box[1]});pending.push(new Rational[]{box[0],mid});}
        }
        if(total!=n||roots.size()!=d)throw new IllegalStateException("incomplete real spectrum");
        Polynomial q=new Polynomial(sq),r0=q,r1=q.derivative(),s0=Polynomial.ZERO,s1=Polynomial.ONE;
        while(r1.degree()>=0){Polynomial quotient=r0.quotient(r1),rem=r0.remainder(r1),next=s0.subtract(quotient.multiply(s1));r0=r1;r1=rem;s0=s1;s1=next;}
        if(r0.degree()!=0)throw new IllegalStateException("square-free derivative not invertible");
        Polynomial inverse=s0.scale(O.divide(r0.coefficient(0))).remainder(q);
        List<Rational[][]> powers=new ArrayList<>();powers.add(identity(n));for(int k=1;k<d;k++)powers.add(mul(powers.get(k-1),a));
        Rational[][][] divided=new Rational[d][][];for(int j=0;j<d;j++){divided[j]=zero(n,n);for(int k=j+1;k<=d;k++)divided[j]=add(divided[j],powers.get(k-1-j),sq[k]);}
        Rational[][][] out=new Rational[d][][];for(int k=0;k<d;k++)out[k]=zero(n,n);
        for(int i=0;i<n;i++)for(int j=0;j<n;j++){
            Rational[] p=new Rational[d];for(int k=0;k<d;k++)p[k]=divided[k][i][j];Polynomial e=new Polynomial(p).multiply(inverse).remainder(q);
            for(int k=0;k<d;k++){out[k][i][j]=e.coefficient(k);}
        }
        List<RationalMatrix> matrices=new ArrayList<>();for(Rational[][] m:out)matrices.add(new RationalMatrix(m));
        return new AlgebraicResolution(new Polynomial(cp),q,n,work,roots,matrices);
    }

    // -------------------------------------------------------------------------------------------- frames, Rayleigh, strata
    /** Rows of frame are vectors; checks g(e_a, e_b) = delta_ab exactly. */
    public static boolean gOrthonormal(Rational[][] g, Rational[][] frame) { for (int a = 0; a < frame.length; a++) for (int b = 0; b < frame.length; b++) if (!form(g, frame[a], frame[b]).equals(a == b ? O : Z)) return false; return true; }
    public static Rational[] frameValues(Rational[][] u, Rational[][] frame) { Rational[] o = new Rational[frame.length]; for (int a = 0; a < frame.length; a++) o[a] = form(u, frame[a], frame[a]); return o; }
    /** Frame diagonalises U: U(e_a, e_b) = 0 for a != b. */
    public static boolean eigenframe(Rational[][] u, Rational[][] frame) { for (int a = 0; a < frame.length; a++) for (int b = 0; b < frame.length; b++) if (a != b && form(u, frame[a], frame[b]).signum() != 0) return false; return true; }
    public static boolean inEigenspace(Rational[][] g, Rational[][] u, Rational lam, Rational[] v) { Rational[] l = apply(u, v), r = apply(g, v); for (int i = 0; i < v.length; i++) if (!l[i].equals(r[i].multiply(lam))) return false; return true; }
    static Rational[] symVec(Rational[][] m) { int n = m.length; Rational[] o = new Rational[n * (n + 1) / 2]; int t = 0; for (int i = 0; i < n; i++) for (int j = i; j < n; j++) o[t++] = m[i][j]; return o; }
    /** Exact tangent rank of the stratum {lambda_min of multiplicity q} at A0 = diag(0 (q times), 1, ..., n - q) in Sym(n): {ambient, stratum dimension, codimension}. */
    public static int[] strataDimension(int n, int q) { if (q < 1 || q > n) throw new IllegalArgumentException("1 <= q <= n"); Rational[][] a0 = zero(n, n); for (int i = q; i < n; i++) a0[i][i] = Rational.of(i - q + 1);
        List<Rational[]> t = new ArrayList<>();
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { Rational[][] x = zero(n, n); x[i][j] = O; x[j][i] = O.negate(); t.add(symVec(add(mul(x, a0), mul(a0, x), O.negate()))); }
        Rational[][] blk = zero(n, n); for (int i = 0; i < q; i++) blk[i][i] = O; t.add(symVec(blk));
        for (int i = q; i < n; i++) { Rational[][] e = zero(n, n); e[i][i] = O; t.add(symVec(e)); }
        int amb = n * (n + 1) / 2, r = rank(t); return new int[]{amb, r, amb - r}; }
    /** Diagonal sector: diag matrices with the first q entries equal; {ambient n, dimension, codimension}. */
    public static int[] diagonalStratum(int n, int q) { List<Rational[]> t = new ArrayList<>(); Rational[] blk = new Rational[n]; Arrays.fill(blk, Z); for (int i = 0; i < q; i++) blk[i] = O; t.add(blk);
        for (int i = q; i < n; i++) { Rational[] e = new Rational[n]; Arrays.fill(e, Z); e[i] = O; t.add(e); } int r = rank(t); return new int[]{n, r, n - r}; }
    /** Metric covariance: under x = A y, U' = A^T U A and g' = A^T g A; the characteristic polynomial of g'^{-1}U' equals that of g^{-1}U. */
    public static boolean covariant(Rational[][] g, Rational[][] u, Rational[][] a) { Rational[][] at = transpose(a); Rational[][] u2 = mul(mul(at, u), a), g2 = mul(mul(at, g), a);
        return Arrays.equals(charPoly(sharp(g, u)), charPoly(sharp(g2, u2))); }
}
