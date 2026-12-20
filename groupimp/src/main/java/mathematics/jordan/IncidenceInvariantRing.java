package mathematics.jordan;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Concrete builder and carrier of {@code ReductiveIncidenceInvariantAlgebra} (Session 95, T7251-T7271): the polynomial ring Q[p^(1), ..., p^(k)] on k copies of Lambda^2 C^5 (Pluecker
 * coordinates p_ab, a &lt; b, 10 variables per copy) with the diagonal SL5 / GL5 action, a native ideal (none, Pluecker, incidence) and optionally a native star point (the Pluecker coordinates
 * of its labels). Operations compute Groebner bases, normal forms, Hilbert series, GL5 characters and torus nullcone data from this object and their argument with the exact Session 95
 * primitives (Session95Poly, Session95Invariants); no certified table is read. Budgets are explicit: an exceeded budget is reported as BLOCKED_WITH_EXACT_REASON, never as a value.
 */
public final class IncidenceInvariantRing implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    /** Ideal codes. */
    public static final int NONE = 0, PLUCKER = 1, MEET = 2, EQUAL = 3, PAIRWISE_MEET = 4;
    public final int copies, ideal, star;
    private IncidenceInvariantRing(int copies, int ideal, int star) { this.copies = copies; this.ideal = ideal; this.star = star; }
    /** Q[p^(1..k)] / (Pluecker quadrics of every copy), k = 1..3. */
    public static IncidenceInvariantRing plucker(BigInteger k) { if (k.signum() <= 0 || k.compareTo(BigInteger.valueOf(3)) > 0) throw MathFailure.invalid("copies must lie in 1..3"); return new IncidenceInvariantRing(k.intValue(), PLUCKER, -1); }
    /** Native incidence ideals: 1 meet (k = 2, Pluecker + p ^ q), 2 equal (k = 2, Pluecker + 2 x 2 minors), 3 pairwise meeting (k = 3). */
    public static IncidenceInvariantRing incidence(BigInteger kind) { switch (kind.intValue()) { case 1: return new IncidenceInvariantRing(2, MEET, -1); case 2: return new IncidenceInvariantRing(2, EQUAL, -1);
        case 3: return new IncidenceInvariantRing(3, PAIRWISE_MEET, -1); default: throw MathFailure.invalid("incidence kind must be 1 (meet), 2 (equal) or 3 (pairwise meeting)"); } }
    /** The Pluecker ring of a native star (k = #labels) with the star's Pluecker point. */
    public static IncidenceInvariantRing ofStar(BigInteger s) { Session84Base.Star st = Session94A3.byIdx(s.intValueExact()); return new IncidenceInvariantRing(st.u.size(), PLUCKER, st.idx); }
    public static boolean valid(IncidenceInvariantRing r) { if (r == null || r.copies < 1 || r.ideal < NONE || r.ideal > PAIRWISE_MEET) return false; if (r.star >= 0) try { return Session94A3.byIdx(r.star).u.size() == r.copies; } catch (MathFailure f) { return false; } return true; }

    public int variables() { return 10 * copies; }
    private static final Map<String, Session95Poly.GB> GB = new ConcurrentHashMap<>();
    List<Session95Poly.P> generatorList() { int n = variables(); Comparator<Session95Poly.Mono> o = Session95Invariants.GREVLEX; List<Session95Poly.P> F = new ArrayList<>(); if (ideal == NONE) return F;
        for (int c = 0; c < copies; c++) F.addAll(Session95Invariants.pluckerQuadrics(n, 10 * c, o));
        if (ideal == MEET) F.addAll(Session95Invariants.wedgeForms(n, 0, 10, o));
        if (ideal == PAIRWISE_MEET) { F.addAll(Session95Invariants.wedgeForms(n, 0, 10, o)); F.addAll(Session95Invariants.wedgeForms(n, 0, 20, o)); F.addAll(Session95Invariants.wedgeForms(n, 10, 20, o)); }
        if (ideal == EQUAL) for (int a = 0; a < 10; a++) for (int b = a + 1; b < 10; b++) F.add(minor(a, b)); return F; }
    private Session95Poly.P minor(int a, int b) { int n = variables(); Comparator<Session95Poly.Mono> o = Session95Invariants.GREVLEX; return Session95Invariants.quad(n, o, a, 10 + b, 1).add(Session95Invariants.quad(n, o, b, 10 + a, 1), Rational.ONE.negate(), null); }
    Session95Poly.GB gb() { return GB.computeIfAbsent(copies + ":" + ideal, k -> { int budget = ideal == PAIRWISE_MEET ? 3000 : 20000;
        try { return Session95Poly.groebner(generatorList(), budget, 2000); } catch (Session95Poly.Budget b) { return null; } }); }
    private Session95Poly.GB gbOrBlocked() { Session95Poly.GB g = gb(); if (g == null) throw MathFailure.undefined("BLOCKED_WITH_EXACT_REASON: Buchberger budget (" + (ideal == PAIRWISE_MEET ? 3000 : 20000) + " S-pairs / 2000 basis elements) exceeded for this ideal"); return g; }
    private long[] numerator() { return Session95Poly.hilbertNumerator(Session95Poly.leading(gbOrBlocked().basis)); }
    private static RationalVector vec(long... xs) { Rational[] o = new Rational[xs.length]; for (int i = 0; i < xs.length; i++) o[i] = Rational.of(xs[i]); return new RationalVector(o); }
    private Session84Base.Star point() { if (star < 0) throw MathFailure.undefined("this ring carries no star point; build it with ofStar"); return Session94A3.byIdx(star); }

    /** Polynomials are typed {@link MultivariatePolynomial} elements of Poly(Q) in exactly 10 k variables (k &lt;= 3 keeps within the Poly(Q) variable bound). */
    Session95Poly.P poly(MultivariatePolynomial f) { int n = variables(); if (f.variableCount() != n) throw MathFailure.invalid("polynomial must have " + n + " variables (10 per copy)"); Session95Poly.P p = new Session95Poly.P(n, Session95Invariants.GREVLEX);
        for (Map.Entry<List<Integer>, Rational> e : f.coefficients().entrySet()) { int[] x = new int[n]; for (int i = 0; i < n; i++) x[i] = e.getKey().get(i); p.addTerm(new Session95Poly.Mono(x), e.getValue()); } return p; }
    MultivariatePolynomial typed(Session95Poly.P p) { Map<List<Integer>, Rational> c = new HashMap<>(); for (Map.Entry<Session95Poly.Mono, Rational> e : p.t.entrySet()) { List<Integer> k = new ArrayList<>(); for (int x : e.getKey().e) k.add(x); c.put(k, e.getValue()); }
        return new MultivariatePolynomial(p.n, c); }

    public BigInteger generators() { return BigInteger.valueOf(generatorList().size()); }
    /** Reduced grevlex Groebner basis: [basis size, maximal degree, S-pairs reduced]. */
    public RationalVector groebnerBasis() { Session95Poly.GB g = gbOrBlocked(); int md = 0; for (Session95Poly.P p : g.basis) md = Math.max(md, p.deg()); return vec(g.basis.size(), md, g.pairs); }
    /** Hilbert series: [Krull dimension, degree, reduced numerator coefficients...]. */
    public RationalVector hilbertSeries() { return vec(Session95Poly.dimDeg(numerator(), variables())); }
    public BigInteger hilbertFunction(BigInteger d) { if (d.signum() < 0 || d.bitLength() > 10) throw MathFailure.invalid("degree must lie in 0..1023"); return Session95Poly.hilbertFunction(numerator(), variables(), d.intValue()); }
    public MultivariatePolynomial normalForm(MultivariatePolynomial f) { return typed(Session95Poly.reduce(poly(f), gbOrBlocked().basis)); }
    public Boolean idealMember(MultivariatePolynomial f) { return Session95Poly.member(poly(f), gbOrBlocked().basis); }
    /** Label i of the star point is decomposable (Pluecker relations vanish). */
    public Boolean decomposable(BigInteger i) { List<RationalComplex[]> P = Session95Invariants.pl(point()); if (i.signum() < 0 || i.intValue() >= P.size()) throw MathFailure.invalid("label index out of range"); return Session95Invariants.decomposable(P.get(i.intValue())); }
    /** Incidence covariant p_i ^ p_j (Lambda^4 = Lambda^1* valued) vanishes: the two labels meet. */
    public Boolean incidenceCovariant(RationalVector ij) { int[] a = Session69Certificates.ints(ij, 2, "label pair (i, j)"); List<RationalComplex[]> P = Session95Invariants.pl(point()); for (int x : a) if (x < 0 || x >= P.size()) throw MathFailure.invalid("label index out of range");
        for (RationalComplex z : Session95Invariants.wedge4(P.get(a[0]), P.get(a[1]))) if (!mathematics.jordan.Qi.isZero(z)) return false; return true; }
    private Map<String, Long> irreps(RationalVector multidegree) { int[] d = Session69Certificates.ints(multidegree, -1, "multidegree"); int tot = 0; if (d.length == 0 || d.length > copies) throw MathFailure.invalid("multidegree has 1.." + copies + " entries");
        for (int x : d) { if (x < 0) throw MathFailure.invalid("degrees are natural"); tot += x; } if (tot > 6) throw MathFailure.undefined("BLOCKED_WITH_EXACT_REASON: total degree above 6 exceeds the character budget");
        Map<String, Long> ch = null; for (int x : d) { Map<String, Long> s = Session95Invariants.symPower(x); ch = ch == null ? s : Session95Invariants.conv(ch, s); }
        Map<String, Long> o = new TreeMap<>(); for (Map.Entry<String, Long> e : Session95Invariants.decompose(ch).entrySet()) { int[] l = Session95Invariants.parse(e.getKey()); int s = l[4]; for (int i = 0; i < 5; i++) l[i] -= s; o.merge(Session95Invariants.key(l), e.getValue(), Long::sum); } return o; }
    /** GL5 character of the multidegree component of the free ring, decomposed into SL5 irreducibles: rows [lambda_1..lambda_5 (lambda_5 = 0), multiplicity]. */
    public RationalMatrix characterDecomposition(RationalVector multidegree) { Map<String, Long> ir = irreps(multidegree); Rational[][] o = new Rational[ir.size()][]; int r = 0;
        for (Map.Entry<String, Long> e : ir.entrySet()) { int[] l = Session95Invariants.parse(e.getKey()); Rational[] row = new Rational[6]; for (int i = 0; i < 5; i++) row[i] = Rational.of(l[i]); row[5] = Rational.of(e.getValue()); o[r++] = row; } return new RationalMatrix(o); }
    /** dim of the SL5 invariants in the multidegree component (multiplicity of the trivial representation). */
    public BigInteger invariantDimension(RationalVector multidegree) { return BigInteger.valueOf(irreps(multidegree).getOrDefault(Session95Invariants.key(new int[5]), 0L)); }
    /** Molien-Weyl integration is not implemented; reported as NOT_RUN (the character route above is the implemented one). */
    public BigInteger molienWeyl(RationalVector multidegree) { throw MathFailure.undefined("NOT_RUN: Molien-Weyl residue integration is not implemented; use character-decomposition / invariant-dimension"); }
    /** Number of nonzero degree-5 SL5 bracket invariants [p_a p_b p_c p_d p_e] at the star point. */
    public BigInteger bracketInvariants() { return BigInteger.valueOf(Session95Invariants.nonzeroBrackets(Session95Invariants.pl(point()))); }
    private Rational[] beta() { Session84Base.Star s = point(); return Session95Invariants.minNorm(Session95Invariants.support(Session95Invariants.pl(s), Session95Invariants.adapted(Session95Invariants.flag(Session94A3.labels(s))))); }
    /** Optimal flag-torus 1-PS beta (Hilbert-Mumford, minimal-norm point of the convex hull of the weight support); zero vector = no destabilising 1-PS in this torus. */
    public RationalVector onePsWeights() { Rational[] b = beta(); if (b == null) return vec(0, 0, 0, 0, 0); return new RationalVector(b); }
    /** Torus nullcone certificate: unstable in the standard or the flag-adapted torus. */
    public Boolean nullconeCertificate() { Session84Base.Star s = point(); List<RationalComplex[]> P = Session95Invariants.pl(s); return !Session95Invariants.allZeroBeta(Session95Invariants.minNorm(Session95Invariants.support(P, Qi.identity(5)))) || !Session95Invariants.allZeroBeta(beta()); }
    /** Hesselink stratum label |beta|^2 of the flag torus (0 = semistable in this torus). */
    public Rational hesselinkStratum() { Rational[] b = beta(); Rational s = Rational.ZERO; if (b != null) for (Rational x : b) s = s.add(x.multiply(x)); return s; }
    /** U5 trace invariants tr(P_i P_j), i &lt; j, of the label projectors. */
    public RationalVector traceInvariants() { List<Session86Base.Sp> L = Session94A3.labels(point()); List<RationalComplex[][]> Ps = new ArrayList<>(); for (Session86Base.Sp N : L) Ps.add(Session94A3.proj(N)); List<Rational> o = new ArrayList<>();
        for (int i = 0; i < L.size(); i++) for (int j = i + 1; j < L.size(); j++) { RationalComplex z = Session95Invariants.tr(Ps, i, j); if (z.imaginary.signum() != 0) throw MathFailure.undefined("non-real trace"); o.add(z.real); }
        if (o.isEmpty()) return vec(0); return new RationalVector(o.toArray(new Rational[0])); }
    private static long[] cls(String c) { String[] p = c.split(":"); long[] o = new long[p.length]; for (int i = 0; i < p.length; i++) o[i] = Long.parseLong(p[i]); return o; }
    /** Flag-torus 1-PS limit: [limit exists (1/0), #distinct lines, #meeting pairs, dim cap, dim sum] of the limit configuration (the point itself if no 1-PS). */
    public RationalVector orbitClosure() { Session84Base.Star s = point(); List<RationalComplex[]> P = Session95Invariants.pl(s); Rational[] b = beta(); boolean ex = !Session95Invariants.allZeroBeta(b);
        List<RationalComplex[]> lim = ex ? Session95Invariants.limit(P, Session95Invariants.adapted(Session95Invariants.flag(Session94A3.labels(s))), b) : P; long[] c = cls(Session95Invariants.classOf(lim)); return vec(ex ? 1 : 0, c[0], c[1], c[2], c[3]); }
    /** sl5 stabiliser dimension of the line set of the star point. */
    public BigInteger stabiliser() { return BigInteger.valueOf(Session95Invariants.stabDim(Session95Invariants.pl(point()))); }
    /** Descent ideal I_desc (2 x 2 minors p_I q_J - p_J q_I, k = 2): [#generators, #in this ring's ideal by normal form]. */
    public RationalVector descentIdeal() { if (copies != 2) throw MathFailure.undefined("the descent ideal lives on two copies"); List<Session95Poly.P> g = gbOrBlocked().basis; int gen = 0, mem = 0;
        for (int a = 0; a < 10; a++) for (int b = a + 1; b < 10; b++) { gen++; if (Session95Poly.member(minor(a, b), g)) mem++; } return vec(gen, mem); }
    @Override public boolean equals(Object o) { if (!(o instanceof IncidenceInvariantRing)) return false; IncidenceInvariantRing r = (IncidenceInvariantRing) o; return r.copies == copies && r.ideal == ideal && r.star == star; }
    @Override public int hashCode() { return Objects.hash(copies, ideal, star); }
    @Override public String toString() { return "IncidenceInvariantRing(k=" + copies + ", ideal=" + ideal + (star >= 0 ? ", star=" + star : "") + ")"; }
}
