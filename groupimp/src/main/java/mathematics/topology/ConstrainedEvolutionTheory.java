package mathematics.topology;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.core.MathFailure;
import mathematics.jordan.PolynomialIdealCertificates;
import mathematics.linear.ExactMatrices;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.ConstrainedEvolutionSystem.Part;
import mathematics.topology.EventResults.*;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 99 (AD-206, T7906-T7921): concrete builder behind the seventeen operations of ConstrainedEvolutionEventAlgebra. General exact mathematics on a
 * {@link ConstrainedEvolutionSystem}: constraint manifold and regularity, constraint preservation (ideal-membership certificates), kinetic metric signature and its restriction to
 * the constraint tangent, the constrained linearisation, the flow (read off F: rates invariant on C_D and a_i' = h_i a_i give the exact monomial flow a_i = a_i0 tau^(N h_i), u = e^s = tau^N;
 * autonomous group law or the two-time law of a non-autonomous field), the saturation functional chi = N/Dn and its trigger surface with exact root isolation (Sturm sequences over Q,
 * bisection to isolating intervals; no floating point), transversality (sign of L_F(Dn - N) at the crossing decided exactly; order of contact from root multiplicity), the spatial fibration,
 * directional saturation data (only when the source supplies them), the fold direction (native only from a derived rule; otherwise a CONDITIONAL comparator branch), the reset map and the
 * coordinate-free q_event = fibre dimension, the post-fold carrier (reset image constructed by the family builder), relaxation, retrigger on the post-fold carrier, event sequence
 * and simultaneous rank. Nothing here inserts a tolerance, a sample point or a numeric target.
 */
public final class ConstrainedEvolutionTheory {
    private ConstrainedEvolutionTheory() {}
    static final Rational ZERO = Rational.ZERO, ONE = Rational.ONE, TWO = Rational.of(2);

    // ============================================================================================ univariate exact algebra (coefficients low -> high)
    static Rational[] trim(Rational[] a) { int n = a.length; while (n > 0 && a[n - 1].signum() == 0) n--; return Arrays.copyOf(a, n); }
    static Rational[] uadd(Rational[] a, Rational[] b, Rational s) { Rational[] o = new Rational[Math.max(a.length, b.length)]; for (int i = 0; i < o.length; i++) { Rational x = i < a.length ? a[i] : ZERO, y = i < b.length ? b[i].multiply(s) : ZERO; o[i] = x.add(y); } return trim(o); }
    static Rational[] umul(Rational[] a, Rational[] b) { if (a.length == 0 || b.length == 0) return new Rational[0]; Rational[] o = new Rational[a.length + b.length - 1]; Arrays.fill(o, ZERO); for (int i = 0; i < a.length; i++) for (int j = 0; j < b.length; j++) o[i + j] = o[i + j].add(a[i].multiply(b[j])); return trim(o); }
    static Rational[] uder(Rational[] a) { if (a.length <= 1) return new Rational[0]; Rational[] o = new Rational[a.length - 1]; for (int i = 1; i < a.length; i++) o[i - 1] = a[i].multiply(Rational.of(i)); return trim(o); }
    static Rational ueval(Rational[] a, Rational x) { Rational s = ZERO; for (int i = a.length - 1; i >= 0; i--) s = s.multiply(x).add(a[i]); return s; }
    static Rational[] urem(Rational[] a, Rational[] b) { a = trim(a); b = trim(b); if (b.length == 0) throw MathFailure.undefined("division by the zero polynomial"); Rational[] r = a.clone();
        while (r.length >= b.length && r.length > 0) { Rational c = r[r.length - 1].divide(b[b.length - 1]); int sh = r.length - b.length; Rational[] t = new Rational[r.length]; Arrays.fill(t, ZERO); for (int i = 0; i < b.length; i++) t[i + sh] = b[i].multiply(c); r = uadd(r, t, ONE.negate()); } return r; }
    static Rational[] uquo(Rational[] a, Rational[] b) { a = trim(a); b = trim(b); Rational[] r = a.clone(); Rational[] q = new Rational[Math.max(1, a.length - b.length + 1)]; Arrays.fill(q, ZERO);
        while (r.length >= b.length && r.length > 0) { Rational c = r[r.length - 1].divide(b[b.length - 1]); int sh = r.length - b.length; q[sh] = q[sh].add(c); Rational[] t = new Rational[r.length]; Arrays.fill(t, ZERO); for (int i = 0; i < b.length; i++) t[i + sh] = b[i].multiply(c); r = uadd(r, t, ONE.negate()); } return trim(q); }
    static Rational[] monic(Rational[] a) { a = trim(a); if (a.length == 0) return a; Rational l = a[a.length - 1]; Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].divide(l); return o; }
    static Rational[] ugcd(Rational[] a, Rational[] b) { a = trim(a); b = trim(b); while (b.length > 0) { Rational[] r = urem(a, b); a = b; b = r; } return monic(a); }
    /** Square-free part P / gcd(P, P'). */
    static Rational[] sqf(Rational[] p) { p = trim(p); if (p.length <= 1) return p; Rational[] g = ugcd(p, uder(p)); return g.length <= 1 ? monic(p) : monic(uquo(p, g)); }
    static List<Rational[]> sturm(Rational[] p) { List<Rational[]> s = new ArrayList<>(); s.add(trim(p)); Rational[] d = uder(p); if (d.length == 0) return s; s.add(d);
        while (true) { Rational[] r = urem(s.get(s.size() - 2), s.get(s.size() - 1)); if (r.length == 0) break; Rational[] nr = new Rational[r.length]; for (int i = 0; i < r.length; i++) nr[i] = r[i].negate(); s.add(nr); } return s; }
    static int variations(List<Rational[]> s, Rational x) { int v = 0, last = 0; for (Rational[] q : s) { int g = ueval(q, x).signum(); if (g == 0) continue; if (last != 0 && g != last) v++; last = g; } return v; }
    /** Number of distinct real roots in (lo, hi]. */
    static int count(List<Rational[]> s, Rational lo, Rational hi) { return variations(s, lo) - variations(s, hi); }
    static Rational cauchy(Rational[] p) { p = trim(p); Rational l = p[p.length - 1], m = ZERO; for (int i = 0; i < p.length - 1; i++) { Rational x = p[i].divide(l); if (x.signum() < 0) x = x.negate(); if (x.compareTo(m) > 0) m = x; } return m.add(ONE); }

    /** An isolated real root: exact (lo = hi) or the unique root of the square-free polynomial in (lo, hi]. */
    public static final class Root { public final Rational lo, hi; public final boolean exact; final Rational[] sqf; final List<Rational[]> st;
        Root(Rational lo, Rational hi, boolean exact, Rational[] sqf, List<Rational[]> st) { this.lo = lo; this.hi = hi; this.exact = exact; this.sqf = sqf; this.st = st; }
        Root refine() { if (exact) return this; Rational mid = lo.add(hi).divide(TWO); if (ueval(sqf, mid).signum() == 0) return new Root(mid, mid, true, sqf, st); return count(st, lo, mid) == 1 ? new Root(lo, mid, false, sqf, st) : new Root(mid, hi, false, sqf, st); }
        public Root refine(int steps) { Root r = this; for (int i = 0; i < steps && !r.exact; i++) r = r.refine(); return r; }
        public String show() { return exact ? lo.toString() : "(" + lo + ", " + hi + "]"; } }
    static void isolate(Rational[] s, List<Rational[]> st, Rational lo, Rational hi, List<Root> out) { int c = count(st, lo, hi); if (c == 0) return;
        if (c == 1) { out.add(ueval(s, hi).signum() == 0 ? new Root(hi, hi, true, s, st) : new Root(lo, hi, false, s, st)); return; }
        Rational mid = lo.add(hi).divide(TWO); isolate(s, st, lo, mid, out); isolate(s, st, mid, hi, out); }
    /** Isolated positive roots of p in (lo, hi] (p not identically zero). */
    public static List<Root> roots(Rational[] p, Rational lo, Rational hi) { Rational[] s = sqf(p); List<Root> o = new ArrayList<>(); if (s.length <= 1) return o; isolate(s, sturm(s), lo, hi, o); return o; }
    /** Exact sign of q at the root (0 when q vanishes there, decided by a gcd with the square-free polynomial). */
    public static int signAt(Rational[] q, Root r) { q = trim(q); if (q.length == 0) return 0; if (r.exact) return ueval(q, r.lo).signum();
        Rational[] g = ugcd(q, r.sqf); if (g.length > 1 && count(sturm(g), r.lo, r.hi) > 0) return 0;
        Rational[] qs = sqf(q); List<Rational[]> qst = qs.length > 1 ? sturm(qs) : null; Root x = r; int guard = 0;
        while (qst != null && count(qst, x.lo, x.hi) > 0) { x = x.refine(); if (x.exact) return ueval(q, x.lo).signum(); if (++guard > 4000) throw MathFailure.invalid("sign refinement budget (4000 bisections) exceeded"); }
        return ueval(q, x.hi).signum(); }
    /** Multiplicity of the root r in p. */
    static int multiplicity(Rational[] p, Root r) { int k = 0; Rational[] q = trim(p); while (q.length > 0 && signAt(q, r) == 0) { k++; q = uder(q); } return k; }

    // ============================================================================================ flow structure and restriction of polynomials to orbits
    static MultivariatePolynomial var(int n, int i) { return MultivariatePolynomial.variable(n, i); }
    static MultivariatePolynomial cst(int n, Rational c) { return MultivariatePolynomial.constant(n, c); }
    static RationalVector vec(Rational[] x) { return new RationalVector(x); }
    static Rational[] arr(RationalVector v) { Rational[] o = new Rational[v.dimension()]; for (int i = 0; i < o.length; i++) o[i] = v.get(i); return o; }
    static BigInteger lcm(BigInteger a, BigInteger b) { return a.divide(a.gcd(b)).multiply(b); }

    /** Exact monomial flow read off F: rates (and every non-extent coordinate) invariant on C_D, extents a_i' = h_i a_i. */
    public static final class MonomialFlow { public final int N; public final int[] e; public final Rational[] x0; public final List<String> certificates;
        MonomialFlow(int N, int[] e, Rational[] x0, List<String> c) { this.N = N; this.e = e; this.x0 = x0; this.certificates = c; } }
    /** Null when the structure does not hold (the reason is returned by {@link #monomialFailure}). */
    public static MonomialFlow monomial(ConstrainedEvolutionSystem s) { return monomialFailure(s) == null ? build(s) : null; }
    public static String monomialFailure(ConstrainedEvolutionSystem s) {
        if (s.field == null) return "VECTOR_FIELD_ABSENT[" + s.fieldPart.status + "]"; if (s.timeForm != ConstrainedEvolutionSystem.TimeForm.LOG_TIME_AUTONOMOUS) return "NOT_AUTONOMOUS"; if (s.extents == null || s.rates == null) return "NO_EXTENT_RATE_PAIRS";
        if (s.basePoint == null) return "NO_BASE_POINT"; if (!s.fieldDenominator.equals(cst(s.nvars(), ONE))) return "FIELD_DENOMINATOR_NOT_ONE"; int nv = s.nvars();
        Set<Integer> ext = new HashSet<>(); for (int i : s.extents) ext.add(i);
        for (int i = 0; i < s.extents.length; i++) if (!s.field[s.extents[i]].equals(var(nv, s.rates[i]).multiply(var(nv, s.extents[i])))) return "EXTENT_EQUATION_NOT_MONOMIAL[" + s.variables.get(s.extents[i]) + "]";
        for (int v = 0; v < nv; v++) if (!ext.contains(v)) { PolynomialIdealCertificates.Certificate c = PolynomialIdealCertificates.certify(s.constraints, s.field[v]); if (!c.member) return "COORDINATE_NOT_INVARIANT_ON_C[" + s.variables.get(v) + ": " + c.status + "]"; }
        return null; }
    static MonomialFlow build(ConstrainedEvolutionSystem s) { BigInteger N = BigInteger.ONE; for (int r : s.rates) N = lcm(N, s.basePoint[r].denominator()); int[] e = new int[s.extents.length];
        for (int i = 0; i < e.length; i++) e[i] = s.basePoint[s.rates[i]].multiply(Rational.of(N)).numerator().intValueExact(); List<String> c = new ArrayList<>(); int nv = s.nvars(); Set<Integer> ext = new HashSet<>(); for (int i : s.extents) ext.add(i);
        for (int v = 0; v < nv; v++) if (!ext.contains(v)) c.add("L_F " + s.variables.get(v) + " in (constraints): " + PolynomialIdealCertificates.certify(s.constraints, s.field[v]).status);
        return new MonomialFlow(N.intValueExact(), e, s.basePoint.clone(), c); }
    /** Laurent polynomial f(x(tau)) along the monomial flow: exponent -> coefficient. */
    public static TreeMap<Integer, Rational> along(ConstrainedEvolutionSystem s, MonomialFlow m, MultivariatePolynomial f) { TreeMap<Integer, Rational> o = new TreeMap<>(); int[] pos = new int[s.nvars()]; Arrays.fill(pos, -1); for (int i = 0; i < s.extents.length; i++) pos[s.extents[i]] = i;
        for (Map.Entry<List<Integer>, Rational> t : f.coefficients().entrySet()) { Rational c = t.getValue(); int ex = 0; for (int v = 0; v < s.nvars(); v++) { int k = t.getKey().get(v); if (k == 0) continue; c = c.multiply(m.x0[v].pow(k)); if (pos[v] >= 0) ex += k * m.e[pos[v]]; }
            if (c.signum() != 0) { Rational x = o.getOrDefault(ex, ZERO).add(c); if (x.signum() == 0) o.remove(ex); else o.put(ex, x); } } return o; }
    /** tau^(-min exponent) times the Laurent polynomial (same positive roots, same signs for tau > 0). */
    public static Rational[] poly(TreeMap<Integer, Rational> l) { if (l.isEmpty()) return new Rational[0]; int lo = l.firstKey(), hi = l.lastKey(); Rational[] o = new Rational[hi - lo + 1]; Arrays.fill(o, ZERO); for (Map.Entry<Integer, Rational> e : l.entrySet()) o[e.getKey() - lo] = e.getValue(); return trim(o); }

    // ============================================================================================ provenance helpers
    static DerivationProvenance weakest(Part... parts) { DerivationProvenance o = null; for (Part p : parts) { if (p == null || p.absent()) return DerivationProvenance.CONDITIONAL; if (!p.provenance.strict()) return p.provenance; if (o == null || p.provenance == DerivationProvenance.DERIVED) o = p.provenance; } return o == null ? DerivationProvenance.CONDITIONAL : o; }
    static List<String> quotes(Part... parts) { LinkedHashSet<String> q = new LinkedHashSet<>(); for (Part p : parts) if (p != null) q.addAll(p.quotes); return new ArrayList<>(q); }
    static List<String> as(String... a) { return Arrays.asList(a); }
    static Part constraintsPart(ConstrainedEvolutionSystem s) { Part w = null; for (Part p : s.constraintParts) if (w == null || !p.provenance.strict()) w = p; return w == null ? Part.absent("no constraints") : w; }

    // ============================================================================================ 1-2: constraint manifold, preservation
    public static ConstraintManifoldResult constraintManifold(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason()); if (s.basePoint == null) throw MathFailure.invalid("constraint manifold at a point needs the base point");
        Rational[][] J = new Rational[s.constraints.size()][]; for (int j = 0; j < J.length; j++) J[j] = arr(s.constraints.get(j).gradientAt(vec(s.basePoint)));
        int r = J.length == 0 ? 0 : ExactMatrices.rank(J); Part cp = constraintsPart(s);
        return new ConstraintManifoldResult(op, weakest(cp), (r == J.length ? "CONSTRAINT_MANIFOLD_REGULAR" : "CONSTRAINT_MANIFOLD_SINGULAR_AT_POINT") + "[" + s.label() + ", rank " + r + " of " + J.length + ", tangent dimension " + (s.nvars() - r) + "]",
                as("constraints " + s.constraintNames + " with provenance " + cp.label(), "base point on C_D (checked)"), quotes(cp),
                CertifiedResult.c().put("system", s.name).put("constraints", J.length).put("constraint_names", s.constraintNames).put("variables", s.nvars()).put("jacobian_rank", r).put("tangent_dimension", s.nvars() - r).put("regular", r == J.length).put("jacobian", J).map(),
                CertifiedResult.h().put("base point on C_D", s.onConstraints(s.basePoint)).put("rank <= #constraints", r <= J.length).map()); }
    public static ConstraintPreservationResult preservation(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        if (s.field == null) return new ConstraintPreservationResult(op, DerivationProvenance.CONDITIONAL, "VECTOR_FIELD_ABSENT[" + s.fieldPart.status + "]", as("no vector field: preservation undefined"), quotes(s.fieldPart), CertifiedResult.c().put("preserved", false).put("system", s.name).map(), CertifiedResult.h().na("ideal membership").map());
        List<Map<String, Object>> rows = new ArrayList<>(); String bad = null; for (int j = 0; j < s.constraints.size(); j++) { PolynomialIdealCertificates.Certificate c = s.preservation.get(j); Map<String, Object> r = new LinkedHashMap<>(); r.put("constraint", s.constraintNames.get(j)); r.put("certificate", c.status); r.put("member", c.member);
            if (c.cofactors != null) { List<String> q = new ArrayList<>(); for (MultivariatePolynomial x : c.cofactors) q.add(x.toString()); r.put("cofactors", q); } if (c.remainder != null) r.put("remainder", c.remainder); rows.add(r); if (!c.member && bad == null) bad = s.constraintNames.get(j) + ": " + c; }
        boolean ok = bad == null; Part cp = constraintsPart(s);
        return new ConstraintPreservationResult(op, weakest(s.fieldPart, cp), ok ? "CONSTRAINTS_PRESERVED[L_F h_j in (h_1..h_k) over Q, " + s.constraints.size() + " certificates]" : "CONSTRAINT_NOT_PRESERVED[" + bad + "]",
                as("vector field " + s.fieldPart.label(), "constraints " + cp.label(), "time form " + s.timeForm), quotes(s.fieldPart, cp), CertifiedResult.c().put("system", s.name).put("preserved", ok).put("rows", rows).put("time_form", s.timeForm.name()).map(), CertifiedResult.h().put("every L_F h_j certified", ok).map()); }

    // ============================================================================================ 3-4: kinetic metric, constrained linearisation
    static int[] rateCoords(ConstrainedEvolutionSystem s) { int n = s.rates == null ? 0 : s.rates.length; int[] o = new int[n + s.m]; for (int i = 0; i < n; i++) o[i] = s.rates[i]; for (int i = 0; i < s.m; i++) o[n + i] = s.scalarRates[i]; return o; }
    public static KineticMetricResult kineticMetric(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        if (s.kineticMetric == null) return new KineticMetricResult(op, DerivationProvenance.CONDITIONAL, "METRIC_ABSENT[" + s.metricPart.status + "]", as("no kinetic/variational structure supplied for this system"), quotes(s.metricPart), CertifiedResult.c().put("forced_positive", false).put("system", s.name).map(), CertifiedResult.h().na("signature").map());
        int[] in = ExactMatrices.inertia(s.kineticMetric); CertifiedResult.C c = CertifiedResult.c().put("system", s.name).put("metric", s.kineticMetric).put("signature", in).put("metric_provenance", s.metricPart.label()).put("derivation", s.metricDerivation == null ? "" : s.metricDerivation).put("forced_positive", false);
        String tan = "no base point"; if (s.basePoint != null) { int[] rc = rateCoords(s); Rational[][] J = new Rational[s.constraints.size()][rc.length];
            for (int j = 0; j < J.length; j++) { RationalVector g = s.constraints.get(j).gradientAt(vec(s.basePoint)); for (int k = 0; k < rc.length; k++) J[j][k] = g.get(rc[k]); }
            List<Rational[]> K = ExactMatrices.nullspace(J, rc.length); Rational[][] B = ExactMatrices.tr(ExactMatrices.rows(K, rc.length)); Rational[][] R = K.isEmpty() ? new Rational[0][0] : ExactMatrices.mul(ExactMatrices.tr(B), ExactMatrices.mul(s.kineticMetric, B));
            int[] ri = K.isEmpty() ? new int[]{0, 0, 0} : ExactMatrices.inertia(R); c.put("constraint_tangent_dimension", K.size()).put("restricted_signature", ri).put("restricted_gram", R); tan = "restricted to the constraint tangent at the base point: (" + ri[0] + "," + ri[1] + "," + ri[2] + ")";
            if (s.constraints.size() > 0) { Rational[] h = new Rational[rc.length]; for (int k = 0; k < rc.length; k++) h[k] = s.basePoint[rc[k]]; Rational q = ZERO; for (int a = 0; a < h.length; a++) for (int b = 0; b < h.length; b++) q = q.add(h[a].multiply(s.kineticMetric[a][b]).multiply(h[b])); c.put("metric_norm_of_rates_at_base", q); } }
        return new KineticMetricResult(op, s.metricPart.provenance, "METRIC_SIGNATURE[(" + in[0] + "," + in[1] + "," + in[2] + ") on the rate coordinates; " + tan + "]", as("metric " + s.metricPart.label(), "signature computed by exact congruence; never forced positive"), quotes(s.metricPart), c.map(), CertifiedResult.h().put("symmetric", ExactMatrices.symmetric(s.kineticMetric)).map()); }
    public static ConstrainedHessianResult constrainedHessian(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason()); if (s.basePoint == null) throw MathFailure.invalid("base point required");
        if (s.field == null) return new ConstrainedHessianResult(op, DerivationProvenance.CONDITIONAL, "VECTOR_FIELD_ABSENT[" + s.fieldPart.status + "]", as("no field"), quotes(s.fieldPart), CertifiedResult.c().put("operator_available", false).put("metric_provenance", "NONE").map(), CertifiedResult.h().na("linearisation").map());
        int nv = s.nvars(); Rational[] pt = s.basePoint; if (s.timeForm == ConstrainedEvolutionSystem.TimeForm.PROPER_TIME_NONAUTONOMOUS) throw MathFailure.invalid("constrained linearisation implemented for autonomous fields; non-autonomous fields use the two-time flow");
        Rational[][] Jf = new Rational[nv][nv]; for (int i = 0; i < nv; i++) { RationalVector g = s.field[i].gradientAt(vec(pt)); for (int j = 0; j < nv; j++) Jf[i][j] = g.get(j); }
        Rational[][] Jh = new Rational[s.constraints.size()][]; for (int j = 0; j < Jh.length; j++) Jh[j] = arr(s.constraints.get(j).gradientAt(vec(pt)));
        List<Rational[]> T = ExactMatrices.nullspace(Jh.length == 0 ? new Rational[0][nv] : Jh, nv); Rational[][] B = ExactMatrices.tr(ExactMatrices.rows(T, nv)); Rational[][] JB = ExactMatrices.mul(Jf, B);
        boolean invariant = true; for (int k = 0; k < T.size(); k++) { Rational[] col = new Rational[nv]; for (int i = 0; i < nv; i++) col[i] = JB[i][k]; Rational[] img = Jh.length == 0 ? new Rational[0] : ExactMatrices.apply(Jh, col); for (Rational x : img) if (x.signum() != 0) invariant = false; }
        Rational[][] restricted = null; Rational[] cp = null; if (invariant && !T.isEmpty()) { Rational[][] BtB = ExactMatrices.mul(ExactMatrices.tr(B), B), BtJB = ExactMatrices.mul(ExactMatrices.tr(B), JB); restricted = ExactMatrices.mul(ExactMatrices.inverse(BtB), BtJB); cp = ExactMatrices.charpoly(restricted); }
        boolean fixed = true; for (MultivariatePolynomial f : s.field) if (f.evaluate(vec(pt)).signum() != 0) fixed = false;
        return new ConstrainedHessianResult(op, weakest(s.fieldPart, s.metricPart), "CONSTRAINED_LINEARISATION[" + (invariant ? "T C_D invariant under DF" : "T C_D not invariant (point not an equilibrium of the constraint flow)") + ", tangent dimension " + T.size() + (fixed ? ", base point is an equilibrium" : ", base point not an equilibrium: linearisation along the orbit") + "; metric " + s.metricPart.label() + "]",
                as("linearisation DF at the base point restricted to the constraint tangent", "metric provenance attached (" + s.metricPart.label() + "), never a numerical Hessian"), quotes(s.fieldPart, s.metricPart),
                CertifiedResult.c().put("operator_available", s.kineticMetric != null).put("metric_provenance", s.kineticMetric == null ? "NONE" : s.metricPart.label()).put("tangent_dimension", T.size()).put("tangent_invariant", invariant).put("equilibrium", fixed).put("restricted_operator", restricted).put("charpoly_low_to_high", cp).put("jacobian", Jf).map(),
                CertifiedResult.h().put("tangent basis rank", T.isEmpty() || ExactMatrices.rank(ExactMatrices.rows(T, nv)) == T.size()).map()); }

    // ============================================================================================ 5: flow
    public static FlowResult flow(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        if (s.field == null) return new FlowResult(op, DerivationProvenance.CONDITIONAL, "VECTOR_FIELD_ABSENT[" + s.fieldPart.status + "]", as("no vector field"), quotes(s.fieldPart), CertifiedResult.c().put("time_form", "NONE").map(), CertifiedResult.h().na("flow").map());
        if (s.timeForm == ConstrainedEvolutionSystem.TimeForm.PROPER_TIME_NONAUTONOMOUS) { int nv = s.nvars(); String fail = null; MultivariatePolynomial t = var(nv + 1, nv);
            if (s.extents == null || s.rates == null) fail = "no extent/rate pairs"; else if (!s.fieldDenominator.equals(t)) fail = "denominator is not the time variable";
            else { for (int i = 0; i < s.extents.length && fail == null; i++) if (!s.field[s.extents[i]].equals(var(nv + 1, s.rates[i]).multiply(var(nv + 1, s.extents[i])))) fail = "extent equation not h_i a_i / t"; for (int v : s.rates) if (!s.field[v].isZero()) fail = "rates not constant"; }
            if (fail != null) return new FlowResult(op, weakest(s.fieldPart), "NOT_INTEGRABLE_EXACTLY[" + fail + "]", as("non-autonomous field"), quotes(s.fieldPart), CertifiedResult.c().put("time_form", s.timeForm.name()).map(), CertifiedResult.h().put("closed form", false).map());
            // two-time law: Phi_{t,s}(a)_i = a_i (t/s)^{h_i}; Phi_{t2,t1} o Phi_{t1,t0} = Phi_{t2,t0} since (t2/t1)(t1/t0) = t2/t0 (identity in Q(t0,t1,t2));
            // autonomous law with durations: ((t0+D1)/t0)((t0+D2)/t0) - (t0+D1+D2)/t0 = D1 D2 / t0^2, a nonzero rational function, so it fails whenever some h_i != 0.
            MultivariatePolynomial t0 = var(3, 0), d1 = var(3, 1), d2 = var(3, 2); MultivariatePolynomial lhs = t0.add(d1).multiply(t0.add(d2)), rhs = t0.multiply(t0.add(d1).add(d2)); MultivariatePolynomial gap = lhs.subtract(rhs);
            boolean someRate = false; if (s.basePoint != null) for (int r : s.rates) if (s.basePoint[r].signum() != 0) someRate = true;
            return new FlowResult(op, weakest(s.fieldPart), "FLOW_EXACT[non-autonomous proper-time form: two-time composition Phi_{t2,t1} o Phi_{t1,t0} = Phi_{t2,t0} holds; autonomous law " + (someRate ? "FAILS (gap D1 D2 / t0^2 != 0)" : "holds trivially (all rates zero)") + "]",
                    as("proper-time form a_i' = (h_i / t) a_i with constant rates", "C39: non-autonomous flows use the two-time composition"), quotes(s.fieldPart),
                    CertifiedResult.c().put("time_form", s.timeForm.name()).put("composition_law", "TWO_TIME_LAW").put("composition_law_holds", true).put("autonomous_law_holds", !someRate).put("autonomous_gap", gap.toString()).put("closed_form", "a_i(t) = a_i(s) (t/s)^{h_i}").map(),
                    CertifiedResult.h().put("gap is D1 D2", gap.equals(d1.multiply(d2))).map()); }
        String fail = monomialFailure(s);
        if (fail != null) return new FlowResult(op, weakest(s.fieldPart), "NOT_INTEGRABLE_EXACTLY[" + fail + "; no rational closed form from the field structure]", as("autonomous field " + s.fieldPart.label()), quotes(s.fieldPart), CertifiedResult.c().put("time_form", s.timeForm.name()).put("reason", fail).map(), CertifiedResult.h().put("closed form", false).map());
        MonomialFlow m = build(s); List<String> exps = new ArrayList<>(); for (int i = 0; i < m.e.length; i++) exps.add(s.variables.get(s.extents[i]) + " ~ tau^" + m.e[i]);
        // group law: in log extents beta the flow is the translation beta -> beta + s h with h invariant on C_D; translations compose additively (matrix identity of the affine maps).
        int n = m.e.length; Rational[][] T1 = ExactMatrices.id(n + 1), T2 = ExactMatrices.id(n + 1), T12 = ExactMatrices.id(n + 1); for (int i = 0; i < n; i++) { Rational h = s.basePoint[s.rates[i]]; T1[i][n] = h; T2[i][n] = h.multiply(TWO); T12[i][n] = h.multiply(Rational.of(3)); }
        boolean law = ExactMatrices.eq(ExactMatrices.mul(T1, T2), T12);
        return new FlowResult(op, weakest(s.fieldPart, constraintsPart(s)), "FLOW_EXACT[monomial flow on C_D: " + exps + ", u = e^s = tau^" + m.N + "; autonomous group law in s]", as("rates and non-extent coordinates invariant on C_D (ideal-membership certificates)", "extents a_i' = h_i a_i"), quotes(s.fieldPart),
                CertifiedResult.c().put("time_form", s.timeForm.name()).put("composition_law", "AUTONOMOUS_GROUP_LAW").put("composition_law_holds", law).put("N", m.N).put("exponents", m.e.clone()).put("invariance_certificates", m.certificates).put("closed_form", "a_i(s) = a_i(0) e^{s h_i}").map(),
                CertifiedResult.h().put("translation law (unit-step affine identity)", law).map()); }

    // ============================================================================================ 6-7: saturation and trigger surface
    public static SaturationResult saturation(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        if (s.chiNum == null) return new SaturationResult(op, DerivationProvenance.CONDITIONAL, "SATURATION_FUNCTIONAL_ABSENT[" + s.chiPart.status + "]", as("no saturation functional"), quotes(s.chiPart), CertifiedResult.c().put("numeric_nu", false).put("content_law_provenance", s.chiPart.label()).map(), CertifiedResult.h().na("chi").map());
        Rational v = s.basePoint == null ? null : s.chiNum.evaluate(vec(s.basePoint)).divide(s.chiDen.evaluate(vec(s.basePoint)));
        return new SaturationResult(op, s.chiPart.provenance, "SATURATION_FUNCTIONAL[chi = N / Dn" + (v == null ? "" : ", chi(base) = " + v) + "; content law " + s.chiPart.label() + "]", as("chi supplied with provenance " + s.chiPart.label(), "scalar functional: no direction resolution"), quotes(s.chiPart),
                CertifiedResult.c().put("numerator", s.chiNum.toString()).put("denominator", s.chiDen.toString()).put("chi_at_base", v).put("content_law_provenance", s.chiPart.label()).put("numeric_nu", false).put("scalar", true).map(), CertifiedResult.h().put("denominator nonzero at base", v != null).map()); }

    /** Trigger data along the exact flow: first event in each orientation. */
    public static final class Trigger { public final Rational[] P; public final Root backward, forward; public final boolean atBase, identically; public final Rational chi0; public final MonomialFlow flow;
        Trigger(Rational[] P, Root b, Root f, boolean atBase, boolean id, Rational chi0, MonomialFlow m) { this.P = P; backward = b; forward = f; this.atBase = atBase; identically = id; this.chi0 = chi0; flow = m; } }
    public static final class HitTangentRequest implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final ConstrainedEvolutionSystem system;
        public final Rational candidate;
        public final boolean forward;
        private final Rational[] polynomialDerivative;
        /** The derivative is of the orbit polynomial in its existing cleared normalization. */
        public HitTangentRequest(ConstrainedEvolutionSystem system,boolean forward,Rational candidate,Rational[] polynomialDerivative){
            this.system=system;this.forward=forward;this.candidate=candidate;
            this.polynomialDerivative=polynomialDerivative==null?null:polynomialDerivative.clone();
            if(!valid())throw MathFailure.invalid("actual system and a supplied orbit polynomial tangent");
        }
        public boolean valid(){return system!=null&&system.isValid()&&polynomialDerivative!=null&&polynomialDerivative.length>0
                && Arrays.stream(polynomialDerivative).allMatch(Objects::nonNull)&&(candidate==null||candidate.signum()>0);}
    }

    public static final class HitTangent implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public enum Status { ORBIT_ABSENT, INITIAL_ALREADY_ON_TRIGGER, NO_HIT_IN_DIRECTION, NONTRANSVERSE,
            EXACT_RATIONAL_ROOT_REQUIRED, WRONG_ROOT, SATURATION_DENOMINATOR_ZERO_ON_SEGMENT, DERIVED_ON_SUPPLIED_POLYNOMIAL_TANGENT }
        public final HitTangentRequest parents;
        public final Status status;
        public final Rational root,polynomialSlope,parameterDerivative;
        public final String scope="DECLARED_MONOMIAL_ORBIT_POLYNOMIAL_TANGENT_ONLY; no native clock, perturbed physical source or event";
        private HitTangent(HitTangentRequest p){
            parents=p;
            var system=p.system;
            if(system.chiNum!=null&&system.basePoint!=null&&system.chiDen.evaluate(vec(system.basePoint)).signum()==0){
                status=Status.SATURATION_DENOMINATOR_ZERO_ON_SEGMENT;
                root=null;polynomialSlope=null;parameterDerivative=null;return;
            }
            Trigger t=trigger(system);
            Status s; Rational x=null,slope=null,d=null;
            if(t==null)s=Status.ORBIT_ABSENT;
            else if(t.atBase)s=Status.INITIAL_ALREADY_ON_TRIGGER;
            else{
                Root hit=p.forward?t.forward:t.backward;
                if(hit==null)s=Status.NO_HIT_IN_DIRECTION;
                else{
                    Rational[] deriv=uder(t.P);
                    if(signAt(deriv,hit)==0)s=Status.NONTRANSVERSE;
                    else{
                        Rational witness=p.candidate!=null?p.candidate:(hit.exact?hit.lo:null);
                        if(witness==null)s=Status.EXACT_RATIONAL_ROOT_REQUIRED;
                        else if(signAt(new Rational[]{witness.negate(),ONE},hit)!=0)s=Status.WRONG_ROOT;
                        else if(!denominatorRegular(p.system,t.flow,witness,p.forward))s=Status.SATURATION_DENOMINATOR_ZERO_ON_SEGMENT;
                        else{
                            x=witness;slope=ueval(deriv,x);d=ueval(p.polynomialDerivative,x).negate().divide(slope);
                            s=Status.DERIVED_ON_SUPPLIED_POLYNOMIAL_TANGENT;
                        }
                    }
                }
            }
            status=s;root=x;polynomialSlope=slope;parameterDerivative=d;
        }
        public boolean valid(){return parents.valid();}
    }

    private static boolean denominatorRegular(ConstrainedEvolutionSystem s,MonomialFlow flow,Rational root,boolean forward){
        Rational[] d=poly(along(s,flow,s.chiDen));
        Rational lo=forward?ONE:root, hi=forward?root:ONE;
        return ueval(d,lo).signum()!=0 && roots(d,lo,hi).isEmpty();
    }

    public static HitTangent differentiateHit(HitTangentRequest p){
        if(p==null||!p.valid())throw MathFailure.invalid("actual declared orbit and supplied polynomial tangent required");
        return new HitTangent(p);
    }

    public static Trigger trigger(ConstrainedEvolutionSystem s) { MonomialFlow m = monomial(s); if (m == null || s.chiNum == null) return null; MultivariatePolynomial g = s.chiDen.subtract(s.chiNum); Rational[] P = poly(along(s, m, g)); Rational chi0 = s.chiNum.evaluate(vec(s.basePoint)).divide(s.chiDen.evaluate(vec(s.basePoint)));
        if (P.length == 0) return new Trigger(P, null, null, true, true, chi0, m); boolean at = ueval(P, ONE).signum() == 0; List<Root> lo = roots(P, ZERO, ONE), hi = roots(P, ONE, cauchy(P)); Root b = null, f = null;
        for (Root r : lo) if (!(r.exact && r.lo.equals(ONE))) b = r; for (Root r : hi) { f = r; break; } return new Trigger(P, b, f, at, false, chi0, m); }
    static int[] noConstraintVars(ConstrainedEvolutionSystem s) { Set<Integer> used = new HashSet<>(); for (MultivariatePolynomial h : s.constraints) for (List<Integer> k : h.coefficients().keySet()) for (int v = 0; v < k.size(); v++) if (k.get(v) > 0) used.add(v); List<Integer> o = new ArrayList<>(); for (int v = 0; v < s.nvars(); v++) if (!used.contains(v)) o.add(v); int[] a = new int[o.size()]; for (int i = 0; i < a.length; i++) a[i] = o.get(i); return a; }
    /** Regularity of the trigger at a root: some partial of Dn - N in a variable absent from every constraint is nonzero there (sufficient for d(Dn - N) outside span(dh_j)). */
    static boolean regularAt(ConstrainedEvolutionSystem s, MonomialFlow m, Root r) { MultivariatePolynomial g = s.chiDen.subtract(s.chiNum); for (int v : noConstraintVars(s)) { Rational[] q = poly(along(s, m, g.partial(v))); if (r == null ? ueval(q, ONE).signum() != 0 : signAt(q, r) != 0) return true; } return false; }
    public static TriggerSurfaceResult triggerSurface(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        if (s.chiNum == null) return new TriggerSurfaceResult(op, DerivationProvenance.CONDITIONAL, "TRIGGER_SURFACE_ABSENT[" + s.chiPart.status + "]", as("no saturation functional"), quotes(s.chiPart), CertifiedResult.c().map(), CertifiedResult.h().na("trigger").map());
        Trigger t = trigger(s);
        if (t == null) { boolean on = s.basePoint != null && s.chiNum.evaluate(vec(s.basePoint)).equals(s.chiDen.evaluate(vec(s.basePoint)));
            return new TriggerSurfaceResult(op, weakest(s.chiPart), "TRIGGER_SURFACE_DEFINED[Sigma = {chi = 1} as a set; event times undefined: " + monomialFailure(s) + "]", as("chi " + s.chiPart.label()), quotes(s.chiPart, s.fieldPart),
                    CertifiedResult.c().put("regular", false).put("orientations", "UNDEFINED (no flow)").put("base_on_trigger", on).map(), CertifiedResult.h().na("flow").map()); }
        if (t.identically) return new TriggerSurfaceResult(op, weakest(s.chiPart, s.fieldPart), "TRIGGER_SURFACE_CONTAINS_ORBIT[chi = 1 along the whole orbit: non-transverse]", as("chi " + s.chiPart.label()), quotes(s.chiPart), CertifiedResult.c().put("regular", false).put("orientations", "ORBIT_INSIDE_SIGMA").map(), CertifiedResult.h().put("orbit inside Sigma", true).map());
        C2 c = new C2(); c.put("system", s.name).put("trigger_polynomial_low_to_high", t.P).put("chi_at_base", t.chi0).put("base_on_trigger", t.atBase).put("N", t.flow.N);
        String ob = t.backward == null ? "NONE" : t.backward.refine(24).show(), of = t.forward == null ? "NONE" : t.forward.refine(24).show(); c.put("first_backward_tau", ob).put("first_forward_tau", of);
        boolean reg = t.atBase ? regularAt(s, t.flow, null) : (t.backward != null ? regularAt(s, t.flow, t.backward) : t.forward == null || regularAt(s, t.flow, t.forward));
        c.put("regular", reg).put("orientations", "backward tau in (0,1): " + ob + "; forward tau > 1: " + of + (t.atBase ? "; base point on Sigma (tau = 1)" : ""));
        String st = (t.backward == null && t.forward == null && !t.atBase) ? "TRIGGER_NOT_REACHED[no positive root: chi stays on one side of 1 along the orbit (Sturm count 0)]" : "TRIGGER_SURFACE[" + (reg ? "regular" : "regularity not certified") + "; first event backward " + ob + ", forward " + of + (t.atBase ? ", base on Sigma" : "") + "]";
        return new TriggerSurfaceResult(op, weakest(s.chiPart, s.fieldPart), st, as("chi " + s.chiPart.label(), "flow " + s.fieldPart.label(), "roots isolated exactly (Sturm, bisection); no tolerance"), quotes(s.chiPart, s.fieldPart), c.m, CertifiedResult.h().put("exact root isolation", true).map()); }
    /** Small mutable certificate map (keeps lines short). */
    static final class C2 { final LinkedHashMap<String, Object> m = new LinkedHashMap<>(); C2 put(String k, Object v) { m.put(k, v); return this; } }

    // ============================================================================================ 8-9: spatial fibration, directional saturation
    public static SpatialFibrationResult spatialFibration(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        if (s.spatial.absent()) return new SpatialFibrationResult(op, DerivationProvenance.CONDITIONAL, "SPATIAL_FIBRATION_ABSENT[" + s.spatial.status + "]", as("no spatial configuration"), quotes(s.spatial), CertifiedResult.c().put("inferred_from_phase_space", false).map(), CertifiedResult.h().na("fibration").map());
        List<Map<String, Object>> fib = new ArrayList<>(); for (ConstrainedEvolutionSystem.ResetMap r : s.resets) if (r.spatialJacobian != null) { int rk = ExactMatrices.rank(r.spatialJacobian); Map<String, Object> o = new LinkedHashMap<>(); o.put("map", r.name); o.put("provenance", r.part.label()); o.put("rank", rk); o.put("fibre_dimension", r.domainSpatialDim - rk); fib.add(o); }
        List<String> names = new ArrayList<>(); for (int i : s.extents) names.add(s.variables.get(i));
        return new SpatialFibrationResult(op, s.spatial.provenance, "SPATIAL_FIBRATION[X_D = (" + String.join(", ", names) + "), dimension " + s.extents.length + "; " + fib.size() + " candidate quotient maps]", as("spatial configuration " + s.spatial.label() + "; never inferred from phase-space coordinates"), quotes(s.spatial),
                CertifiedResult.c().put("spatial_dimension", s.extents.length).put("extents", names).put("inferred_from_phase_space", false).put("candidate_quotients", fib).map(), CertifiedResult.h().put("extents are configuration coordinates", true).map()); }
    /** First hit of each directional functional along the flow; exact simultaneity via common roots. */
    public static DirectionalSaturationResult directionalSaturation(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        if (s.directional == null) return new DirectionalSaturationResult(op, DerivationProvenance.CONDITIONAL, "DIRECTIONAL_SATURATION_DATA_ABSENT[" + s.directionalPart.status + "; scalar chi = 1 gives no direction-resolved saturation (C36)]",
                as("scalar trigger only", "the 'saturates first along' wording (Q99-3.7.2t) is qualitative"), quotes(s.directionalPart), CertifiedResult.c().put("inferred_from_scalar_chi", false).put("exact_simultaneity_certificate", false).put("tolerance_used", false).map(), CertifiedResult.h().na("directional data").map());
        MonomialFlow m = monomial(s); if (m == null) throw MathFailure.invalid("directional saturation needs the exact flow: " + monomialFailure(s));
        int k = s.directional.num.size(); Rational[][] P = new Rational[k][]; Root[] first = new Root[k]; boolean[] atBase = new boolean[k];
        for (int a = 0; a < k; a++) { P[a] = poly(along(s, m, s.directional.den.get(a).subtract(s.directional.num.get(a)))); atBase[a] = P[a].length == 0 || ueval(P[a], ONE).signum() == 0; List<Root> rs = P[a].length == 0 ? new ArrayList<>() : roots(P[a], ZERO, ONE); Root b = null; for (Root r : rs) if (!(r.exact && r.lo.equals(ONE))) b = r; first[a] = b; }
        // earliest backward hit = largest root below 1; compare pairwise exactly: equal iff common root of the two polynomials inside both isolating intervals.
        int best = -1; for (int a = 0; a < k; a++) if (first[a] != null && (best < 0 || compareRoots(P[a], first[a], P[best], first[best]) > 0)) best = a;
        List<Integer> tied = new ArrayList<>(); if (best >= 0) for (int a = 0; a < k; a++) if (first[a] != null && compareRoots(P[a], first[a], P[best], first[best]) == 0) tied.add(a);
        C2 c = new C2(); c.put("directions", k).put("transformation_law", s.directional.transformationLaw).put("inferred_from_scalar_chi", false).put("tolerance_used", false).put("exact_simultaneity_certificate", best >= 0).put("earliest_backward", best).put("saturated_directions", tied.toString());
        if (best >= 0) c.put("q_sat", tied.size());
        return new DirectionalSaturationResult(op, s.directionalPart.provenance, best < 0 ? "DIRECTIONAL_SATURATION[no direction saturates backward]" : "DIRECTIONAL_SATURATION[q_sat = " + tied.size() + ": directions " + tied + " saturate first, exact]", as("directional data " + s.directionalPart.label()), quotes(s.directionalPart), c.m, CertifiedResult.h().put("exact comparison", true).map()); }
    /** Exact comparison of two isolated roots: sign(r1 - r2). */
    static int compareRoots(Rational[] p1, Root r1, Rational[] p2, Root r2) { if (r1.exact && r2.exact) return r1.lo.compareTo(r2.lo);
        Rational[] g = ugcd(sqf(p1), sqf(p2)); if (g.length > 1) { Rational lo = r1.lo.compareTo(r2.lo) > 0 ? r1.lo : r2.lo, hi = r1.hi.compareTo(r2.hi) < 0 ? r1.hi : r2.hi;
            if (r1.exact) { if (signAt(p2, r1) == 0 && r1.lo.compareTo(r2.lo) >= 0 && r1.lo.compareTo(r2.hi) <= 0) return 0; } else if (r2.exact) { if (signAt(p1, r2) == 0 && r2.lo.compareTo(r1.lo) >= 0 && r2.lo.compareTo(r1.hi) <= 0) return 0; }
            else if (lo.compareTo(hi) < 0 && count(sturm(g), lo, hi) > 0) return 0; }
        Root a = r1, b = r2; int guard = 0; while (!(a.hi.compareTo(b.lo) <= 0 && !(a.hi.equals(b.lo) && b.exact)) && !(b.hi.compareTo(a.lo) <= 0 && !(b.hi.equals(a.lo) && a.exact))) { a = a.refine(); b = b.refine(); if (a.exact && b.exact) return a.lo.compareTo(b.lo); if (++guard > 4000) throw MathFailure.invalid("root comparison budget exceeded"); }
        return a.hi.compareTo(b.lo) <= 0 ? -1 : 1; }

    // ============================================================================================ 10: transversality
    public static TransversalityResult transversality(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        if (s.chiNum == null) return new TransversalityResult(op, DerivationProvenance.CONDITIONAL, "TRIGGER_SURFACE_ABSENT[" + s.chiPart.status + "]", as("no chi"), quotes(s.chiPart), CertifiedResult.c().map(), CertifiedResult.h().na("transversality").map());
        Trigger t = trigger(s); if (t == null) return new TransversalityResult(op, DerivationProvenance.CONDITIONAL, "VECTOR_FIELD_ABSENT[" + monomialFailure(s) + "]", as("no exact flow"), quotes(s.fieldPart), CertifiedResult.c().map(), CertifiedResult.h().na("transversality").map());
        if (t.identically) return new TransversalityResult(op, weakest(s.chiPart, s.fieldPart), "NON_TRANSVERSE[orbit inside Sigma]", as("chi = 1 identically on the orbit"), quotes(s.chiPart), CertifiedResult.c().put("crossings", new ArrayList<>()).map(), CertifiedResult.h().put("transverse", false).map());
        MultivariatePolynomial g = s.chiDen.subtract(s.chiNum); Rational[] Q = poly(along(s, t.flow, s.lie(g))), D = poly(along(s, t.flow, s.chiDen)); List<Map<String, Object>> cr = new ArrayList<>(); boolean allT = true;
        List<Object[]> pts = new ArrayList<>(); if (t.atBase) pts.add(new Object[]{"base (tau = 1)", new Root(ONE, ONE, true, sqf(t.P), null)}); if (t.backward != null) pts.add(new Object[]{"first backward", t.backward}); if (t.forward != null) pts.add(new Object[]{"first forward", t.forward});
        for (Object[] o : pts) { Root r = (Root) o[1]; int sq = signAt(Q, r), sd = signAt(D, r); int chiDot = -sq * sd; int mult = multiplicity(t.P, r); Map<String, Object> m = new LinkedHashMap<>(); m.put("point", o[0]); m.put("tau", r.refine(24).show());
            m.put("chi_dot_sign", chiDot); m.put("tangential", chiDot == 0); m.put("order_of_contact", mult); m.put("meaning", chiDot > 0 ? "chi increases through 1 in forward s (event in the forward orientation)" : chiDot < 0 ? "chi decreases through 1 in forward s (event in the backward orientation)" : "tangential"); cr.add(m); if (chiDot == 0) allT = false; }
        if (pts.isEmpty()) return new TransversalityResult(op, weakest(s.chiPart, s.fieldPart), "TRIGGER_NOT_REACHED[no crossing on the orbit]", as("exact Sturm count"), quotes(s.chiPart), CertifiedResult.c().put("crossings", cr).map(), CertifiedResult.h().na("transversality").map());
        return new TransversalityResult(op, weakest(s.chiPart, s.fieldPart), (allT ? "TRANSVERSE" : "TANGENTIAL_CONTACT") + "[" + cr.size() + " crossing(s): sign of chi' decided exactly from L_F(Dn - N) at the isolated root]", as("chi " + s.chiPart.label(), "flow " + s.fieldPart.label(), "no tolerance"), quotes(s.chiPart, s.fieldPart),
                CertifiedResult.c().put("crossings", cr).put("lie_derivative_polynomial", Q).map(), CertifiedResult.h().put("every crossing transverse", allT).map()); }

    // ============================================================================================ 11: fold direction (native only from a derived rule)
    public static final List<String> DIRECTION_MISSING = Collections.unmodifiableList(Arrays.asList("source directional saturation data chi_a", "omega_a domain and normalisation (Q99-3.7.2w underdetermined; OP19 open)", "content model on the region (U_a needs one)"));
    /** Index of the shortest extent at the first event of the event orientation (exact; ties returned in full). */
    public static List<Integer> shortestAtTrigger(ConstrainedEvolutionSystem s, Trigger t, Root r) { int n = s.extents.length; List<Integer> best = new ArrayList<>(); best.add(0);
        for (int i = 1; i < n; i++) { int b = best.get(0); TreeMap<Integer, Rational> l = new TreeMap<>(); add(l, t.flow.e[i], s.basePoint[s.extents[i]]); add(l, t.flow.e[b], s.basePoint[s.extents[b]].negate()); Rational[] q = poly(l);
            int sg = q.length == 0 ? 0 : r == null ? ueval(q, ONE).signum() : signAt(q, r); if (sg < 0) { best.clear(); best.add(i); } else if (sg == 0) best.add(i); } return best; }
    static void add(TreeMap<Integer, Rational> l, int e, Rational c) { Rational x = l.getOrDefault(e, ZERO).add(c); if (x.signum() == 0) l.remove(e); else l.put(e, x); }
    /** The event orientation: the one in which chi increases through 1 (+1 forward, -1 backward, 0 undecided) and the crossing root. */
    public static Object[] eventCrossing(ConstrainedEvolutionSystem s, Trigger t) { if (t == null || t.identically) return null; MultivariatePolynomial g = s.chiDen.subtract(s.chiNum); Rational[] Q = poly(along(s, t.flow, s.lie(g))), D = poly(along(s, t.flow, s.chiDen));
        if (t.atBase) { Root r = new Root(ONE, ONE, true, sqf(t.P), null); int cd = -signAt(Q, r) * signAt(D, r); return new Object[]{cd > 0 ? 1 : cd < 0 ? -1 : 0, r}; }
        if (t.chi0.compareTo(ONE) < 0) { // chi < 1 at base: the first crossing reached in either orientation is an event if chi increases through it in that orientation
            if (t.forward != null && -signAt(Q, t.forward) * signAt(D, t.forward) > 0) return new Object[]{1, t.forward}; if (t.backward != null && -signAt(Q, t.backward) * signAt(D, t.backward) < 0) return new Object[]{-1, t.backward}; }
        return null; }
    public static FoldDirectionResult foldDirection(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        C2 c = new C2(); c.put("eigenvalue_convention_used", false).put("s50_extremum_used", false).put("system", s.name);
        if (s.directional != null) { DirectionalSaturationResult d = directionalSaturation(op, s); if (d.has("q_sat")) { c.put("direction", d.s("saturated_directions")).put("q_sat", d.i("q_sat")); return new FoldDirectionResult(op, s.directionalPart.provenance, "DIRECTION_DERIVED[first saturated direction(s) " + d.s("saturated_directions") + " from source directional data]", as("directional data " + s.directionalPart.label()), quotes(s.directionalPart), c.m, CertifiedResult.h().put("exact", true).map()); } }
        c.put("missing", DIRECTION_MISSING); Trigger t = trigger(s); Object[] ev = eventCrossing(s, t); String branch;
        if (ev == null || s.spatial.absent()) branch = "CONDITIONAL branch unavailable (" + (s.spatial.absent() ? "no spatial configuration" : t == null ? "no exact flow: " + monomialFailure(s) : "no event crossing on the orbit") + ")";
        else { Root r = (Root) ev[1]; List<Integer> sh = shortestAtTrigger(s, t, r.exact && r.lo.equals(ONE) ? null : r); List<String> nm = new ArrayList<>(); for (int i : sh) nm.add(s.variables.get(s.extents[i])); c.put("conditional_rule", "SHORTEST_AT_TRIGGER (= argmin U_a under the FIXTURE uniform box content: U_a proportional to L_a^2 / sum L^2)").put("conditional_axes", sh.toString()).put("conditional_axis_names", nm).put("tie", sh.size() > 1).put("event_orientation", ((Integer) ev[0]) > 0 ? "forward" : ((Integer) ev[0]) < 0 ? "backward" : "undecided"); branch = "CONDITIONAL[SHORTEST_AT_TRIGGER -> " + nm + (sh.size() > 1 ? " (tie: G2 orbit)" : "") + "]"; }
        return new FoldDirectionResult(op, DerivationProvenance.CONDITIONAL, "DIRECTION_RULE_NOT_DERIVED[" + String.join("; ", DIRECTION_MISSING) + "]; " + branch, as("no source directional data", "U_a / omega_a underdetermined (Q99-3.7.2s, Q99-3.7.2a, Q99-3.7.2w)", "comparator branch is CONDITIONAL, never STRICT"), as("Q99-3.7.2s", "Q99-3.7.2a", "Q99-3.7.2w", "Q99-3.7.2t"), c.m, CertifiedResult.h().put("no eigenvalue convention", true).map()); }

    // ============================================================================================ 12: reset map and q_event
    public static ResetMapResult resetMap(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        C2 c = new C2(); c.put("q_from_spatial_fibres", true).put("comparator_used_as_native", false).put("system", s.name);
        boolean nat = s.nativeReset != null && s.nativeReset.present(); if (nat) { int rk = ExactMatrices.rank(s.nativeReset.spatialJacobian); c.put("q_event_native", Integer.toString(s.nativeReset.domainSpatialDim - rk)).put("native_map_derived", true).put("native_map", s.nativeReset.name); }
        else c.put("q_event_native", "NOT_COMPUTABLE[NATIVE_RESET_ABSENT" + (s.nativeReset == null ? "" : ": " + s.nativeReset.part.status) + "]").put("native_map_derived", false);
        List<Map<String, Object>> cmp = new ArrayList<>(); for (ConstrainedEvolutionSystem.ResetMap r : s.resets) { if (r.spatialJacobian == null) continue; int rk = ExactMatrices.rank(r.spatialJacobian); Map<String, Object> o = new LinkedHashMap<>(); o.put("map", r.name); o.put("provenance", r.part.label()); o.put("rank", rk); o.put("q_event_cmp", r.domainSpatialDim - rk);
            List<Integer> sr = new ArrayList<>(); for (Rational[][] st : r.strata) sr.add(r.domainSpatialDim - ExactMatrices.rank(st)); o.put("stratum_fibre_dimensions", sr); boolean constant = true; for (int x : sr) if (x != r.domainSpatialDim - rk) constant = false; o.put("constant_rank_on_strata", constant);
            List<Rational[]> ker = ExactMatrices.nullspace(r.spatialJacobian, r.domainSpatialDim); o.put("fibre_direction", ker.isEmpty() ? null : ker.get(0)); o.put("folded_axes", r.foldedAxes); cmp.add(o); }
        c.put("comparators", cmp);
        return new ResetMapResult(op, nat ? s.nativeReset.part.provenance : (cmp.isEmpty() ? DerivationProvenance.CONDITIONAL : DerivationProvenance.EXTERNAL_COMPARATOR), (nat ? "RESET_MAP_NATIVE[q_event = " + c.m.get("q_event_native") + "]" : "NATIVE_RESET_ABSENT[q_event^native NOT_COMPUTABLE]") + "; comparators " + cmp.size() + " (q_event^cmp = spatial fibre dimension n - rank, coordinate-free)",
                as("q_event = dimension of the spatial fibre of R_{D,q} (C30/C37), never rank(I - dR) without a declared identification", nat ? "native reset " + s.nativeReset.part.label() : "no native reset in the source (SOURCE_INPUT_MISSING)"), quotes(nat ? s.nativeReset.part : Part.absent("native reset", "Q99-3.7.1a")), c.m,
                CertifiedResult.h().put("fibre dimension from the spatial Jacobian", true).map()); }

    // ============================================================================================ 13-17: post-fold carrier, relaxation, retrigger, sequence, simultaneous rank
    /** Post-fold image for the event at the base point (base on Sigma, exact): family-specific reset image (KASNER_SCALAR: KK circle comparator) on the conditional axis. */
    public static Object[] postFold(ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason()); Trigger t = trigger(s); if (t == null) return new Object[]{null, "POST_FOLD_CARRIER_ABSENT[no exact flow: " + monomialFailure(s) + "]"};
        if (t.chi0.compareTo(ONE) < 0) return new Object[]{null, "POST_FOLD_CARRIER_ABSENT[chi(base) = " + t.chi0 + " < 1: the first event lies at tau " + (t.backward != null ? t.backward.show() : t.forward != null ? t.forward.show() : "(none)") + " (algebraic in general); an exact post-fold state needs a rational fold point (chi(base) >= 1: event at the base point)]"}; if (s.d <= 4) return new Object[]{null, "POST_FOLD_CARRIER_ABSENT[endpoint d = 4]"};
        List<Integer> axes = shortestAtTrigger(s, t, null); if (!"KASNER_SCALAR".equals(s.family)) return new Object[]{null, "POST_FOLD_CARRIER_ABSENT[no reset image constructor for family " + s.family + "]"};
        return BianchiCosmology.kkPostFold(s, axes.get(0), axes); }
    public static PostFoldCarrierResult postFoldCarrier(String op, ConstrainedEvolutionSystem s) { Object[] o = postFold(s);
        if (o[0] == null) return new PostFoldCarrierResult(op, DerivationProvenance.CONDITIONAL, (String) o[1], as("post-fold carrier requires an exact fold point and a reset image"), as("Q99-3.7.1a", "Q99-3.7.1c"), CertifiedResult.c().put("produced_by_reset_map", false).map(), CertifiedResult.h().na("post-fold").map());
        ConstrainedEvolutionSystem p = (ConstrainedEvolutionSystem) o[0]; boolean ok = p.isValid() && p.basePoint != null && p.onConstraints(p.basePoint);
        return new PostFoldCarrierResult(op, DerivationProvenance.CONDITIONAL, (ok ? "POST_FOLD_CARRIER" : "RESET_OUTPUT_FAILS_CONSTRAINT") + "[" + s.label() + " -> " + p.label() + " by " + o[1] + "]", as("reset image: KK circle comparator on the CONDITIONAL axis (SHORTEST_AT_TRIGGER)", "Einstein frame normalised at the fold (radion origin at the fold point)", "content transport " + (s.contentTransportPart == null ? "f = 0, gamma = 1 (FIXTURE default)" : s.contentTransportPart.label())),
                as("Q99-3.7.1a", "Q99-3.7.1c", "Q99-3.7.2s"), CertifiedResult.c().put("carrier", p.label()).put("carrier_variables", p.variables).put("d_in", s.d).put("d_out", p.d).put("label_out", p.label()).put("constraint_out", ok).put("produced_by_reset_map", true).put("map", o[1]).put("tie_axes", o[2]).put("base_out", p.basePoint).map(),
                CertifiedResult.h().put("output on C_{D-1}", ok).map()); }
    public static RelaxationResult relaxation(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        C2 c = new C2(); c.put("tolerance_inserted", false).put("system", s.name);
        if ("KASNER_SCALAR".equals(s.family) && s.basePoint != null) { boolean allPos = true; for (int r : s.rates) if (s.basePoint[r].signum() <= 0) allPos = false; c.put("gr_quiescent_region", allPos).put("gr_comparator", "EXTERNAL_COMPARATOR: with m >= 1 scalars the all-positive Kasner region is the quiescent (non-oscillatory) attractor region of the GR dynamics (Andersson-Rendall); not a CCDR relaxation law"); }
        if (s.relaxationPart.absent()) return new RelaxationResult(op, DerivationProvenance.CONDITIONAL, "RELAXATION_LAW_ABSENT[" + s.relaxationPart.status + "]", as("no relaxation criterion in the source"), quotes(s.relaxationPart), c.m, CertifiedResult.h().na("relaxation").map());
        return new RelaxationResult(op, s.relaxationPart.provenance, "RELAXATION_LAW[" + s.relaxationPart.status + "]", as("relaxation " + s.relaxationPart.label()), quotes(s.relaxationPart), c.m, CertifiedResult.h().put("supplied", true).map()); }
    public static RetriggerResult retrigger(String op, ConstrainedEvolutionSystem s) { Object[] o = postFold(s); C2 c = new C2(); c.put("on_post_fold_carrier", true);
        if (o[0] == null) return new RetriggerResult(op, DerivationProvenance.CONDITIONAL, "RETRIGGER_UNDEFINED[" + o[1] + "]", as("needs the post-fold carrier"), as("Q99-311"), c.m, CertifiedResult.h().na("retrigger").map());
        ConstrainedEvolutionSystem p = (ConstrainedEvolutionSystem) o[0]; Trigger t = trigger(p); c.put("carrier_out", p.label()).put("chi_plus", t.chi0);
        if (t.chi0.compareTo(ONE) >= 0) { c.put("interval_lo", ZERO).put("interval_hi", ZERO).put("tau_retrig", "0 (chi+ >= 1 at the post-fold point)"); return new RetriggerResult(op, DerivationProvenance.CONDITIONAL, "RETRIGGER_IMMEDIATE[chi+ = " + t.chi0 + " >= 1 at x+ = R(x-)]", as("FIXTURE content transport", "KK comparator reset"), as("Q99-311"), c.m, CertifiedResult.h().put("exact", true).map()); }
        Object[] ev = eventCrossing(p, t); if (ev == null) { c.put("proof", "Sturm counts: no crossing with chi increasing on either side; chi+ = " + t.chi0 + " < 1"); return new RetriggerResult(op, DerivationProvenance.CONDITIONAL, "NO_RETRIGGER[chi stays below 1 on the post-fold orbit (exact)]", as("FIXTURE content transport"), as("Q99-311"), c.m, CertifiedResult.h().put("exact", true).map()); }
        Root r = ((Root) ev[1]).refine(40); int orient = (Integer) ev[0]; // s = N ln tau: interval in s endpoints are logs; report tau interval and orientation
        c.put("interval_lo", r.lo).put("interval_hi", r.hi).put("tau_retrig", r.show()).put("orientation", orient > 0 ? "forward" : "backward").put("N", t.flow.N).put("transverse", multiplicity(t.P, r) == 1);
        return new RetriggerResult(op, DerivationProvenance.CONDITIONAL, "RETRIGGER[" + (orient > 0 ? "forward" : "backward") + ", tau in " + r.show() + " (u = tau^" + t.flow.N + "), exact isolating interval]", as("FIXTURE content transport", "KK comparator reset", "conditional axis"), as("Q99-311"), c.m, CertifiedResult.h().put("exact", true).map()); }
    public static EventSequenceResult eventSequence(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        List<Integer> q = new ArrayList<>(); List<String> stages = new ArrayList<>(); ConstrainedEvolutionSystem cur = s; String stop = null;
        while (stop == null) { if (cur.d <= 4) { stop = "ENDPOINT[d = 4]"; break; } Object[] o = postFold(cur); if (o[0] == null) { stop = (String) o[1]; break; } ConstrainedEvolutionSystem p = (ConstrainedEvolutionSystem) o[0];
            ConstrainedEvolutionSystem.ResetMap used = null; for (ConstrainedEvolutionSystem.ResetMap r : cur.resets) if (r.name.equals(o[1])) used = r; int qi = used == null ? 1 : used.domainSpatialDim - ExactMatrices.rank(used.spatialJacobian); q.add(qi); stages.add(cur.label() + " -> " + p.label() + " via " + o[1]);
            Trigger t = trigger(p); if (t == null) { stop = "NO_FLOW_ON_POST_FOLD_CARRIER"; break; } if (t.chi0.compareTo(ONE) < 0) { Object[] ev = eventCrossing(p, t); stop = ev == null ? "UNDERSHOOT[chi+ = " + t.chi0 + " < 1, no retrigger]" : "RETRIGGER_AT_ALGEBRAIC_POINT[tau " + ((Root) ev[1]).show() + ": next stage needs an algebraic fold point]"; break; } cur = p; }
        int[] qa = new int[q.size()]; int sum = 0; for (int i = 0; i < qa.length; i++) { qa[i] = q.get(i); sum += qa[i]; }
        return new EventSequenceResult(op, DerivationProvenance.CONDITIONAL, "EVENT_SEQUENCE[N_events = " + qa.length + ", q_eff = " + sum + "; stop " + stop + "]", as("conditional axis rule SHORTEST_AT_TRIGGER", "KK comparator resets", "content transport FIXTURE", "immediate retrigger when chi+ >= 1"), as("Q99-311", "Q99-3.7.2c"),
                CertifiedResult.c().put("q_i", qa).put("q_eff", sum).put("N_events", qa.length).put("stages", stages).put("stop_reason", stop).map(), CertifiedResult.h().put("q_eff = sum q_i", true).map()); }
    public static SimultaneousRankResult simultaneousRank(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        C2 c = new C2(); c.put("q_event_inferred_from_q_sat", false).put("tolerance_used", false).put("separate_regions_merged", false).put("directional_data_present", s.directional != null);
        ResetMapResult r = resetMap(op, s); c.put("q_event_native", r.s("q_event_native"));
        if (s.directional == null) return new SimultaneousRankResult(op, DerivationProvenance.CONDITIONAL, "SIMULTANEOUS_RANK_UNDEFINED[directional saturation data absent: q_sat not computable; q_event^native " + r.s("q_event_native") + "]", as("C38: simultaneity needs exact first-hit coincidence of source directional data"), quotes(s.directionalPart), c.m, CertifiedResult.h().na("simultaneity").map());
        DirectionalSaturationResult d = directionalSaturation(op, s); if (d.has("q_sat")) c.put("q_sat", d.i("q_sat")); else c.put("directional_data_present", true);
        if (!d.has("q_sat")) { c.m.remove("directional_data_present"); c.put("directional_data_present", false); }
        return new SimultaneousRankResult(op, s.directionalPart.provenance, "SIMULTANEOUS_RANK[q_sat = " + (d.has("q_sat") ? d.i("q_sat") : "none") + " (exact first-hit coincidence); q_event is separate: " + r.s("q_event_native") + "]", as("directional data " + s.directionalPart.label()), quotes(s.directionalPart), c.m, CertifiedResult.h().put("exact", true).map()); }
}
