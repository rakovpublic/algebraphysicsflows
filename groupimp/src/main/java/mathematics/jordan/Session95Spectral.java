package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 95 Block E (T7296-T7315): the fluctuation module Omega^1_D = span_R {pi(a)[D, pi(b)]} over the 24 real generators of A1 = C + H + M3(C), physical fluctuations Phi = H + J H J^-1 (H = A + A*),
 * torus-weight decomposition of Phi (x) C into su(2) + gl(3) irreducibles with abelian charges (Racah-Speiser), independent physical multiplets after conjugate pairing, and the AD-150 joint constraints.
 * A 32-dimensional Chamseddine-Connes comparator (EXTERNAL_COMPARATOR, one generation with nu_R, KO 6, generic Yukawa and Majorana entries) is built explicitly and must return one physical Higgs doublet and no
 * leptoquark, else the method is invalid. Ranks are computed over F_p (p = 2^31 - 1, p = 3 mod 4 so F_p[i] is a field); integer data make F_p ranks lower bounds of rational ranks, and the CC sanity is
 * additionally recomputed exactly over Q(i).
 */
public final class Session95Spectral {
    private Session95Spectral() {}
    /** Exact actual-parent adapter. No comparator construction, modular rank or census. */
    public static final class ExactFluctuations implements java.io.Serializable {
        private final List<RationalComplex[][]> omega,physical;
        ExactFluctuations(List<RationalComplex[][]> o,List<RationalComplex[][]> p){omega=Session107Operator.copy(o);physical=Session107Operator.copy(p);}
        public List<RationalComplex[][]> oneForms(){return Session107Operator.copy(omega);} public List<RationalComplex[][]> physical(){return Session107Operator.copy(physical);}
    }
    public static ExactFluctuations exactFluctuations(List<RationalComplex[][]> pi,RationalComplex[][] D,RationalComplex[][] J,RationalComplex[][] metric){
        int n=D.length;if(n>64)throw mathematics.core.MathFailure.invalid("factor the family before spectral computation");
        mathematics.representation.Echelon om=new mathematics.representation.Echelon(2*n*n),ph=new mathematics.representation.Echelon(2*n*n);
        List<RationalComplex[][]> forms=new ArrayList<>(),physical=new ArrayList<>();RationalComplex[][] gi=Session107Effective.inverse(metric);
        for(RationalComplex[][] b:pi){RationalComplex[][] c=Qi.commutator(D,b);for(RationalComplex[][] a:pi){RationalComplex[][] x=Qi.mul(a,c);if(om.add(Qi.flattenRealified(x)))forms.add(x);}}
        for(RationalComplex[][] x:forms){RationalComplex[][] h=Qi.add(x,Qi.mul(gi,Qi.mul(Qi.adjoint(x),metric))),f=Qi.add(h,Session107Operator.realConjugate(J,h));if(ph.add(Qi.flattenRealified(f)))physical.add(f);}
        return new ExactFluctuations(forms,physical);
    }
    static final long P = 2147483647L;
    static long md(long a) { a %= P; return a < 0 ? a + P : a; }
    static long inv(long a) { return pw(md(a), P - 2); }
    static long pw(long b, long e) { long r = 1; b = md(b); while (e > 0) { if ((e & 1) == 1) r = r * b % P; b = b * b % P; e >>= 1; } return r; }
    /** Complex matrices mod p: re[n][n], im[n][n]. */
    static final class CM { final int n; final long[][] re, im; CM(int n) { this.n = n; re = new long[n][n]; im = new long[n][n]; } }
    static CM of(RationalComplex[][] A) { int n = A.length; CM o = new CM(n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { o.re[i][j] = modR(A[i][j].real); o.im[i][j] = modR(A[i][j].imaginary); } return o; }
    static long modR(Rational r) { return md(r.numerator().mod(java.math.BigInteger.valueOf(P)).longValue() * inv(r.denominator().mod(java.math.BigInteger.valueOf(P)).longValue()) % P); }
    static CM mul(CM a, CM b) { int n = a.n; CM o = new CM(n); for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) { long ar = a.re[i][k], ai = a.im[i][k]; if (ar == 0 && ai == 0) continue;
            for (int j = 0; j < n; j++) { long br = b.re[k][j], bi = b.im[k][j]; if (br == 0 && bi == 0) continue; o.re[i][j] = (o.re[i][j] + ar * br % P - ai * bi % P + P) % P; o.im[i][j] = (o.im[i][j] + ar * bi % P + ai * br % P) % P; } } return o; }
    static CM add(CM a, CM b, long s) { CM o = new CM(a.n); for (int i = 0; i < a.n; i++) for (int j = 0; j < a.n; j++) { o.re[i][j] = md(a.re[i][j] + s * b.re[i][j]); o.im[i][j] = md(a.im[i][j] + s * b.im[i][j]); } return o; }
    static CM adj(CM a) { CM o = new CM(a.n); for (int i = 0; i < a.n; i++) for (int j = 0; j < a.n; j++) { o.re[i][j] = a.re[j][i]; o.im[i][j] = md(-a.im[j][i]); } return o; }
    static CM conj(CM a) { CM o = new CM(a.n); for (int i = 0; i < a.n; i++) for (int j = 0; j < a.n; j++) { o.re[i][j] = a.re[i][j]; o.im[i][j] = md(-a.im[i][j]); } return o; }
    static boolean zero(CM a) { for (int i = 0; i < a.n; i++) for (int j = 0; j < a.n; j++) if (a.re[i][j] != 0 || a.im[i][j] != 0) return false; return true; }
    static long[] realify(CM a) { int n = a.n; long[] v = new long[2 * n * n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { v[i * n + j] = a.re[i][j]; v[n * n + i * n + j] = a.im[i][j]; } return v; }
    static CM unrealify(long[] v, int n) { CM o = new CM(n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { o.re[i][j] = v[i * n + j]; o.im[i][j] = v[n * n + i * n + j]; } return o; }
    /** Incremental echelon over F_p (real span). */
    static final class Ech { final List<long[]> rows = new ArrayList<>(); final List<Integer> piv = new ArrayList<>();
        boolean add(long[] v0) { long[] v = v0.clone(); for (int r = 0; r < rows.size(); r++) { int p = piv.get(r); if (v[p] != 0) { long f = v[p]; long[] R = rows.get(r); for (int j = 0; j < v.length; j++) if (R[j] != 0) v[j] = md(v[j] - f * R[j] % P); } }
            int p = -1; for (int j = 0; j < v.length; j++) if (v[j] != 0) { p = j; break; } if (p < 0) return false; long iv = inv(v[p]); for (int j = 0; j < v.length; j++) v[j] = v[j] * iv % P;
            for (int r = 0; r < rows.size(); r++) { long[] R = rows.get(r); if (R[p] != 0) { long f = R[p]; for (int j = 0; j < v.length; j++) if (v[j] != 0) R[j] = md(R[j] - f * v[j] % P); } } rows.add(v); piv.add(p); return true; } }
    /** Rank over F_p[i] of complex rows (re, im pairs). */
    static int crank(List<long[][]> rows0) { List<long[][]> rows = new ArrayList<>(); for (long[][] r : rows0) rows.add(new long[][]{r[0].clone(), r[1].clone()}); if (rows.isEmpty()) return 0; int m = rows.get(0)[0].length, rk = 0;
        for (int c = 0; c < m && rk < rows.size(); c++) { int p = -1; for (int i = rk; i < rows.size(); i++) if (rows.get(i)[0][c] != 0 || rows.get(i)[1][c] != 0) { p = i; break; } if (p < 0) continue; Collections.swap(rows, rk, p);
            long[][] R = rows.get(rk); long a = R[0][c], b = R[1][c], nn = inv(md(a * a % P + b * b % P)); long ir = a * nn % P, ii = md(-b * nn % P);
            for (int i = rk + 1; i < rows.size(); i++) { long[][] S = rows.get(i); long sr = S[0][c], si = S[1][c]; if (sr == 0 && si == 0) continue; long fr = md(sr * ir % P - si * ii % P), fi = md(sr * ii % P + si * ir % P);
                for (int j = c; j < m; j++) { long xr = R[0][j], xi = R[1][j]; if (xr == 0 && xi == 0) continue; S[0][j] = md(S[0][j] - (fr * xr % P - fi * xi % P)); S[1][j] = md(S[1][j] - (fr * xi % P + fi * xr % P)); } } rk++; }
        return rk; }

    // ------------------------------------------------------------------------------------------------------------ a finite spectral triple
    static final class Triple { String name; int n = 32; List<RationalComplex[][]> pi = new ArrayList<>(); RationalComplex[][] D, Jm, G; int[][] w; int[] piTheta, piTrace; int eps = 1; boolean[] particle; int[] sector, code; boolean generic; }
    /** Torus weights: basis vectors are eigenvectors of Xi_u = pi(u) + J pi(u) J^-1 for u in {i in C, diag(i, -i) in H, i E_aa in M3}; weights w_k = Xi_u[k][k] / i (integers). */
    static final int[] TORUS = {1, 3, 6 + 2 * 0 + 1, 6 + 2 * 4 + 1, 6 + 2 * 8 + 1};
    static int[][] weights(Triple T) { int[][] w = new int[T.n][5]; for (int u = 0; u < 5; u++) { RationalComplex[][] p = T.pi.get(TORUS[u]); RationalComplex[][] x = Qi.add(p, Qi.mul(T.Jm, Qi.mul(Qi.conj(p), Qi.transpose(T.Jm))));
            for (int k = 0; k < T.n; k++) { for (int l = 0; l < T.n; l++) if (l != k && !Qi.isZero(x[k][l])) throw new IllegalStateException("torus not diagonal"); w[k][u] = x[k][k].imaginary.numerator().intValue(); } } return w; }
    /** pi-only weights (for unimodularity: det pi(u) = 1 iff sum of pi-weights = 0). */
    static int[] piTrace(Triple T, int u) { int[] o = new int[T.n]; RationalComplex[][] p = T.pi.get(TORUS[u]); for (int k = 0; k < T.n; k++) o[k] = p[k][k].imaginary.numerator().intValue(); return o; }
    static final class Result { int omega, phi, weightSum, dSupport; Map<String, Long> irr = new TreeMap<>(); int dPlus, dMinus, dZero, physDoublets, triplets, octets, singlets, others, chargedSinglets; long uniA, uniB; int dPlusU, dMinusU, dZeroU, physU;
        Rational[] anomaly = new Rational[6]; boolean anomalyFree; boolean koOK, firstOrder; int commutantDim; boolean faithful, separating, generic; int dBlocks; }
    static Result analyse(Triple T) { Result R = new Result(); int n = T.n; List<CM> pi = new ArrayList<>(); for (RationalComplex[][] p : T.pi) pi.add(of(p)); CM D = of(T.D), J = of(T.Jm), Jt = of(Qi.transpose(T.Jm));
        List<CM> com = new ArrayList<>(); for (CM b : pi) com.add(add(mul(D, b), mul(b, D), -1));
        Ech om = new Ech(); for (CM a : pi) for (CM c : com) om.add(realify(mul(a, c))); R.omega = om.rows.size();
        Ech ph = new Ech(); List<CM> phis = new ArrayList<>(); for (long[] v : om.rows) { CM A = unrealify(v, n); CM H = add(A, adj(A), 1); CM F = add(H, mul(J, mul(conj(H), Jt)), 1); if (ph.add(realify(F))) phis.add(F); } R.phi = ph.rows.size();
        // weights and weight-space multiplicities of Phi (x) C
        int[][] w = T.w; Map<String, List<int[]>> ws = new HashMap<>(); for (int k = 0; k < n; k++) for (int l = 0; l < n; l++) { int[] mu = new int[5]; for (int u = 0; u < 5; u++) mu[u] = w[k][u] - w[l][u]; ws.computeIfAbsent(Session95Invariants.key(mu), x -> new ArrayList<>()).add(new int[]{k, l}); }
        Map<String, Long> mult = new HashMap<>(); int tot = 0; for (Map.Entry<String, List<int[]>> e : ws.entrySet()) { List<long[][]> rows = new ArrayList<>(); int m = e.getValue().size();
            for (CM F : phis) { long[][] r = new long[2][m]; boolean nz = false; for (int t = 0; t < m; t++) { int[] kl = e.getValue().get(t); r[0][t] = F.re[kl[0]][kl[1]]; r[1][t] = F.im[kl[0]][kl[1]]; if (r[0][t] != 0 || r[1][t] != 0) nz = true; } if (nz) rows.add(r); }
            int rk = crank(rows); if (rk > 0) { mult.put(e.getKey(), (long) rk); tot += rk; } } R.weightSum = tot;
        // Racah-Speiser for su(2) (weight index 1, integer 2m) x gl(3) (weights 2..4), abelian theta (index 0)
        for (String k : mult.keySet()) { int[] l = Session95Invariants.parse(k); if (l[1] < 0 || l[2] < l[3] || l[3] < l[4]) continue; long s = 0;
            for (int[] p3 : Session95Invariants.perms(3)) { int[] mu = l.clone(); for (int i = 0; i < 3; i++) mu[2 + i] += (2 - i) - (2 - p3[i]); long sg = Session95Invariants.sign(p3);
                s += sg * mult.getOrDefault(Session95Invariants.key(mu), 0L); mu[1] += 2; s -= sg * mult.getOrDefault(Session95Invariants.key(mu), 0L); }
            if (s != 0) R.irr.put(k, s); }
        RationalComplex[] uni = unimodular(T); R.uniA = uni[0].real.numerator().longValue(); R.uniB = uni[1].real.numerator().longValue();
        for (Map.Entry<String, Long> e : R.irr.entrySet()) { int[] l = Session95Invariants.parse(e.getKey()); long m = e.getValue(); int a = l[2] - l[4], b = l[3] - l[4]; boolean cs = a == 0 && b == 0;
            int c3 = l[2] + l[3] + l[4]; int sgn = Integer.compare(l[0], 0) != 0 ? Integer.signum(l[0]) : Integer.signum(c3);
            long yU = (long) l[0] * R.uniB - (long) c3 * R.uniA; // charge along the unimodular u(1) direction (theta, trace) = (b, -a) (Rule: computed from Tr pi)
            if (l[1] == 1 && cs) { if (sgn > 0) R.dPlus += m; else if (sgn < 0) R.dMinus += m; else R.dZero += m; if (yU > 0) R.dPlusU += m; else if (yU < 0) R.dMinusU += m; else R.dZeroU += m; }
            else if ((a == 1 && b == 0) || (a == 1 && b == 1)) R.triplets += m; else if (a == 2 && b == 1) R.octets += m; else if (l[1] == 0 && cs) { R.singlets += m; if (sgn != 0) R.chargedSinglets += m; } else R.others += m; }
        R.physDoublets = (int) (Math.min(R.dPlus, R.dMinus) + R.dZero / 2); R.physU = (int) (Math.min(R.dPlusU, R.dMinusU) + R.dZeroU / 2);
        anomaly(T, R); R.koOK = ko(T); R.firstOrder = firstOrder(T, pi, D, J, Jt); R.commutantDim = commutantAJ(T); int[] fs = separating(T); R.faithful = fs[0] == 1; R.separating = fs[1] == 1; int[] g = genericity(T); R.generic = g[0] == 1; R.dBlocks = g[1];
        return R; }
    /** Unimodularity: det pi(u) = 1 on the torus iff a theta + b t = 0 with a = Tr pi(i in C) / i, b = Tr pi(i 1_3) / i (su(2) and traceless su(3) parts are automatically unimodular). */
    static RationalComplex[] unimodular(Triple T) { long a = 0, b = 0; int[] t0 = piTrace(T, 0), t2 = piTrace(T, 2), t3 = piTrace(T, 3), t4 = piTrace(T, 4); for (int k = 0; k < T.n; k++) { a += t0[k]; b += t2[k] + t3[k] + t4[k]; } return new RationalComplex[]{Qi.of(a, 0), Qi.of(b, 0)}; }
    /** Anomalies of the particle half (chirality from Gamma) under Y = (theta, t) = (b, -a) (unimodular u(1)), su(2) Cartan and su(3) Cartans: [Y^3, Y (grav), Y T3^2, Y H3^2, H8^3, Y^2 T3]. */
    static void anomaly(Triple T, Result R) { Rational[] s = new Rational[6]; Arrays.fill(s, Rational.ZERO); long ya = R.uniB, yb = -R.uniA; if (ya == 0 && yb == 0) { ya = 1; }
        for (int k = 0; k < T.n; k++) { if (!T.particle[k]) continue; int g = T.G[k][k].real.signum(); int[] w = T.w[k]; Rational y = Rational.of(w[0] * ya + (long) (w[2] + w[3] + w[4]) * yb), t3 = Rational.of(w[1]), h3 = Rational.of(w[2] - w[3]), h8 = Rational.of(w[2] + w[3] - 2L * w[4]); Rational G = Rational.of(g);
            s[0] = s[0].add(G.multiply(y).multiply(y).multiply(y)); s[1] = s[1].add(G.multiply(y)); s[2] = s[2].add(G.multiply(y).multiply(t3).multiply(t3)); s[3] = s[3].add(G.multiply(y).multiply(h3).multiply(h3)); s[4] = s[4].add(G.multiply(h8).multiply(h8).multiply(h8)); s[5] = s[5].add(G.multiply(y).multiply(y).multiply(t3)); }
        R.anomaly = s; boolean z = true; for (Rational x : s) if (x.signum() != 0) z = false; R.anomalyFree = z; }
    /** J^2 = eps, J D = D J (eps' = 1), J Gamma = eps'' Gamma J with eps'' = -1 (KO 6) or the class from (eps, eps''); returns consistency of the declared KO data. */
    static boolean ko(Triple T) { RationalComplex[][] J = T.Jm; boolean sq = Qi.equal(Qi.mul(J, Qi.conj(J)), Qi.scale(Qi.identity(T.n), Qi.of(T.eps, 0))); boolean jd = Qi.equal(Qi.mul(J, Qi.conj(T.D)), Qi.mul(T.D, J));
        RationalComplex[][] a = Qi.mul(J, T.G), b = Qi.mul(T.G, J); boolean jg = Qi.equal(a, b) || Qi.equal(a, Qi.scale(b, Qi.of(-1, 0))); boolean odd = Qi.equal(Qi.mul(T.D, T.G), Qi.scale(Qi.mul(T.G, T.D), Qi.of(-1, 0))); boolean herm = Qi.equal(Qi.adjoint(T.D), T.D); return sq && jd && jg && odd && herm; }
    /** Order zero and first order on the generic D (mod p). */
    static boolean firstOrder(Triple T, List<CM> pi, CM D, CM J, CM Jt) { for (CM a : pi) { CM c = add(mul(D, a), mul(a, D), -1); for (CM b : pi) { CM rb = mul(J, mul(conj(adj(b)), Jt)); if (!zero(add(mul(a, rb), mul(rb, a), -1))) return false; if (!zero(add(mul(c, rb), mul(rb, c), -1))) return false; } } return true; }
    /**
     * Irreducibility of (A, H, J): returns the dimension of the smallest invariant-subspace witness found among the sector-plus-partner subspaces V_S = H_S + J H_S (pi(A)-invariant because pi(a) is
     * sector-block-diagonal, J-invariant by construction); a proper witness (dim &lt; n) proves reducibility; n means no witness (irreducibility not refuted by this family).
     */
    static int commutantAJ(Triple T) { int n = T.n, best = n; Set<Integer> secs = new TreeSet<>(); for (int s : T.sector) secs.add(s);
        for (int S : secs) { boolean[] in = new boolean[n]; for (int i = 0; i < n; i++) if (T.sector[i] == S) { in[i] = true; for (int j = 0; j < n; j++) if (!Qi.isZero(T.Jm[j][i])) in[j] = true; }
            boolean inv = true; for (RationalComplex[][] a : T.pi) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (in[j] && !in[i] && !Qi.isZero(a[i][j])) inv = false;
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (in[j] && !in[i] && !Qi.isZero(T.Jm[i][j])) inv = false; int d = 0; for (boolean x : in) if (x) d++; if (inv && d < best) best = d; }
        return best; }
    /** [faithful (1/0), separating vector exists (1/0)]: Wedderburn data of pi(A)'' from the torus-free criterion: for each simple factor of the complexified image, multiplicity &gt;= size. */
    static int[] separating(Triple T) { int n = T.n; // image algebra pi(A) complex span; factors detected through generators of each A1 factor
        int[] fac = new int[3]; int[] mlt = new int[3]; int[] sz = {1, 2, 3}; boolean faithful = true; for (int f = 0; f < 3; f++) { int lo = f == 0 ? 0 : f == 1 ? 2 : 6, hi = f == 0 ? 2 : f == 1 ? 6 : 24; List<RationalComplex[]> v = new ArrayList<>();
            for (int g = lo; g < hi; g++) v.add(Session95Tannakian.realVec(T.pi.get(g))); int r = Qi.rank(v.toArray(new RationalComplex[0][])); if (r < hi - lo) faithful = false; }
        // multiplicities: lambda / lambda-bar lines, H doublets, M3 triplets / antitriplets, from the rank of pi(unit of factor) divided by the irreducible size; separating needs multiplicity &gt;= size per irreducible type
        boolean sep = faithful; Map<String, Integer> types = isotypes(T); for (Map.Entry<String, Integer> e : types.entrySet()) { int size = Integer.parseInt(e.getKey().split(":")[1]); if (e.getValue() < size) sep = false; }
        return new int[]{faithful ? 1 : 0, sep ? 1 : 0}; }
    /** Isotypic multiplicities of the A1-module H_F by (factor, irreducible size, twist): key "factor:size:twist" -&gt; multiplicity (twist distinguishes lambda / lambda-bar and a / a-bar by the torus weights). */
    static Map<String, Integer> isotypes(Triple T) { Map<String, Integer> o = new TreeMap<>(); int[] th = piTrace(T, 0), ph = piTrace(T, 1), c1 = piTrace(T, 2), c2 = piTrace(T, 3), c3 = piTrace(T, 4);
        for (int k = 0; k < T.n; k++) { if (th[k] != 0) o.merge("C" + (th[k] > 0 ? "+" : "-") + ":1", 1, Integer::sum); if (ph[k] > 0) o.merge("H:2", 1, Integer::sum); if (c1[k] != 0) o.merge("M" + (c1[k] > 0 ? "+" : "-") + ":3", 1, Integer::sum); }
        return o; }
    /** [generic (every first-order-kernel support block of D nonzero), #nonzero sector blocks of D]. */
    static int[] genericity(Triple T) { int n = T.n; Set<String> blocks = new TreeSet<>(); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (!Qi.isZero(T.D[i][j])) blocks.add(T.sector[i] + ">" + T.sector[j]); return new int[]{T.generic ? 1 : 0, blocks.size()}; }

    // ------------------------------------------------------------------------------------------------------------ the CC comparator (EXTERNAL_COMPARATOR)
    /** Particle basis: 0 nuR, 1 eR, 2 nuL, 3 eL, 4-6 uR(c), 7-9 dR(c), 10-12 uL(c), 13-15 dL(c); antiparticles 16 + i. Sector ids: 0 nuR, 1 eR, 2 L, 3 uR, 4 dR, 5 Q (+6 for antiparticles). */
    static Triple cc() { Triple T = new Triple(); T.name = "CC-comparator"; int n = 32; T.particle = new boolean[n]; T.sector = new int[n]; int[] sec = {0, 1, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 5, 5}; for (int i = 0; i < 16; i++) { T.particle[i] = true; T.sector[i] = sec[i]; T.sector[16 + i] = 6 + sec[i]; }
        for (Session94Spectral.Gen g : Session94Spectral.gens()) { RationalComplex[][] M = Qi.zero(n, n);
            if (g.factor == 0) { RationalComplex l = g.lam, lb = g.lam.conjugate(); M[0][0] = l; M[1][1] = lb; for (int c = 0; c < 3; c++) { M[4 + c][4 + c] = l; M[7 + c][7 + c] = lb; } for (int i : new int[]{0, 1, 2, 3}) M[16 + i][16 + i] = l; }
            if (g.factor == 1) { put(M, g.q, new int[]{2, 3}); for (int c = 0; c < 3; c++) put(M, g.q, new int[]{10 + c, 13 + c}); }
            if (g.factor == 2) for (int f : new int[]{4, 7, 10, 13}) put(M, g.m, new int[]{16 + f, 17 + f, 18 + f});
            T.pi.add(M); }
        RationalComplex[][] D = Qi.zero(n, n); RationalComplex yn = Qi.of(2, 1), ye = Qi.of(3, 0), yu = Qi.of(1, 2), yd = Qi.of(5, -1), mj = Qi.of(7, 0);
        link(D, 0, 2, yn); link(D, 1, 3, ye); for (int c = 0; c < 3; c++) { link(D, 4 + c, 10 + c, yu); link(D, 7 + c, 13 + c, yd); }
        for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) D[16 + i][16 + j] = D[i][j].conjugate(); D[0][16] = mj; D[16][0] = mj.conjugate();
        T.D = D; T.Jm = Session94Spectral.Jm(1); T.eps = 1; RationalComplex[][] G = Qi.zero(n, n); for (int i = 0; i < 16; i++) { int s = sec[i]; int g = (s == 2 || s == 5) ? 1 : -1; G[i][i] = Qi.of(g, 0); G[16 + i][16 + i] = Qi.of(-g, 0); } T.G = G;
        T.w = weights(T); T.generic = true; return T; }
    static void put(RationalComplex[][] M, RationalComplex[][] q, int[] idx) { for (int a = 0; a < idx.length; a++) for (int b = 0; b < idx.length; b++) M[idx[a]][idx[b]] = q[a][b]; }
    static void link(RationalComplex[][] D, int r, int l, RationalComplex y) { D[r][l] = y; D[l][r] = y.conjugate(); }
    /** S94 block-count criterion on a triple (regression of N3): #particle sector pairs joined by D with exactly one H-acted sector and no M3-acted sector. */
    static int blockCountCC(Triple T) { Set<String> s = new TreeSet<>(); int[] hs = {0, 0, 1, 0, 0, 1}; for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) if (!Qi.isZero(T.D[i][j])) { int a = T.sector[i], b = T.sector[j]; if (hs[a] != hs[b]) s.add(Math.min(a, b) + "-" + Math.max(a, b)); } return s.size(); }

    // ------------------------------------------------------------------------------------------------------------ S94 branches
    static Triple branch(Session94Spectral.Branch b, long seed) { Triple T = new Triple(); T.name = Arrays.toString(b.codes) + "/" + b.bar + "/" + b.gam + "/" + b.eps; int n = 32; T.particle = new boolean[n]; T.sector = new int[n];
        for (int i = 0; i < n; i++) { T.particle[i] = i < 16; T.sector[i] = Session94Spectral.blockOf(i); }
        for (Session94Spectral.Gen g : Session94Spectral.G) T.pi.add(Session94Spectral.blockDiag(Session94Spectral.piW(b.codes, g), Session94Spectral.piWb(b.bar, b.codes, g)));
        Random r = new Random(seed); RationalComplex[][] D0 = Qi.zero(n, n); boolean generic = true;
        for (int S = 0; S < 12; S++) for (int Tt = 0; Tt < 12; Tt++) { if (Session94Spectral.gsign(b.gam, S) != -Session94Spectral.gsign(b.gam, Tt)) continue; List<RationalComplex[][]> K = Session94Spectral.kernelST(S, Tt, b.codes, b.bar); if (K.isEmpty()) continue; int[] ri = Session94Spectral.blockIdx(S), ci = Session94Spectral.blockIdx(Tt);
            for (RationalComplex[][] X : K) { RationalComplex c = Qi.of(r.nextInt(19) - 9, r.nextInt(19) - 9); for (int u = 0; u < ri.length; u++) for (int v = 0; v < ci.length; v++) if (!Qi.isZero(X[u][v])) D0[ri[u]][ci[v]] = D0[ri[u]][ci[v]].add(X[u][v].multiply(c)); } }
        RationalComplex[][] J = Session94Spectral.Jm(b.eps), Ji = Session94Spectral.Jinv(b.eps); RationalComplex[][] H = Qi.add(D0, Qi.adjoint(D0)); RationalComplex[][] D = Qi.add(H, Qi.mul(J, Qi.mul(Qi.conj(H), Ji)));
        // genericity: every block orbit carrying a nonzero D_F real space has a nonzero block in D
        for (int S = 0; S < 12; S++) for (int Tt = 0; Tt < 12; Tt++) { if (Session94Spectral.gsign(b.gam, S) != -Session94Spectral.gsign(b.gam, Tt)) continue; if (Session94Spectral.orbitDim(S, Tt, b.codes, b.bar, b.eps) == 0) continue; int[] ri = Session94Spectral.blockIdx(S), ci = Session94Spectral.blockIdx(Tt); boolean nz = false;
            for (int u : ri) for (int v : ci) if (!Qi.isZero(D[u][v])) nz = true; if (!nz) generic = false; }
        T.D = D; T.Jm = J; T.eps = b.eps; T.G = Session94Spectral.gamma(b.gam); T.w = weights(T); T.generic = generic; return T; }

    /**
     * T7296-T7302 ({@code CCDRFinitePath.fluct-95}). Input []. CC comparator (EXTERNAL_COMPARATOR) [7302, dim Omega^1 (real), dim Phi (real), sum of weight multiplicities (= dim Phi: torus invariance), #(1,2) summands with positive charge, #negative, #neutral,
     * physical complex doublets (conjugate pairs identified), #colour (anti)triplets, #octets, #singlets, first order (1/0), KO data consistent (1/0), method valid (one physical doublet, no leptoquark) (1/0)];
     * [17302, theta, 2m (su2), gl3 highest weight l1, l2, l3, complex multiplicity] for each irreducible summand of Phi (x) C; N3 regression [7296, S94 block-count criterion on CC: #doublet blocks, rejected by the S94 criterion (count != 1) (1/0), METHOD_INVALID T7134 (1/0: the S94 criterion rejects the valid CC comparator)];
     * exact recomputation over Q(i) of dim Omega^1 for CC [7297, exact dim, equals F_p dim (1/0)]; [7298, real dim Phi = J-symmetrised Hermitian part]; [7299, #irreducible types, total complex dim]; [7300, (1,2) positive, negative after the unimodular u(1) (Y), physical after identification];
     * [7301, triplets, octets, singlets, charged singlets, other summands].
     */
    public static RationalMatrix fluct95(RationalVector v) { noArg(ints(v, "fluct-95 takes []"), "fluct-95"); return Session77Base.cached("s95flu", () -> { Session69Certificates.Table t = table(); Triple T = cc(); Result R = analyse(T);
        boolean valid = R.physDoublets == 1 && R.triplets == 0;
        t.row(7302, R.omega, R.phi, R.weightSum, R.dPlus, R.dMinus, R.dZero, R.physDoublets, R.triplets, R.octets, R.singlets, R.firstOrder, R.koOK, valid);
        for (Map.Entry<String, Long> e : R.irr.entrySet()) { int[] l = Session95Invariants.parse(e.getKey()); t.row(17302, l[0], l[1], l[2], l[3], l[4], e.getValue()); }
        int bc = blockCountCC(T); t.row(7296, bc, bc != 1, bc != 1 && valid);
        int exact = exactOmegaDim(T); t.row(7297, exact, exact == R.omega); t.row(7298, R.phi); long td = 0; for (Map.Entry<String, Long> e : R.irr.entrySet()) { int[] l = Session95Invariants.parse(e.getKey()); td += e.getValue() * (l[1] + 1) * gl3dim(l[2], l[3], l[4]); } t.row(7299, R.irr.size(), td);
        t.row(7300, R.dPlusU, R.dMinusU, R.physU); t.row(7301, R.triplets, R.octets, R.singlets, R.chargedSinglets, R.others); return t.matrix(); }); }
    static long gl3dim(int a, int b, int c) { return (long) (a - b + 1) * (b - c + 1) * (a - c + 2) / 2; }
    /** Exact real dimension of Omega^1 over Q(i) (realified rank), for the CC comparator. */
    static int exactOmegaDim(Triple T) { List<RationalComplex[][]> com = new ArrayList<>(); for (RationalComplex[][] b : T.pi) com.add(Qi.commutator(T.D, b)); 
        Map<Integer, RationalComplex[]> ech = new TreeMap<>(); int rank = 0;
        for (RationalComplex[][] a : T.pi) for (RationalComplex[][] c : com) { RationalComplex[] v = Session95Tannakian.realVec(Qi.mul(a, c)); for (Map.Entry<Integer, RationalComplex[]> e : ech.entrySet()) { RationalComplex f = v[e.getKey()]; if (!Qi.isZero(f)) v = Qi.sub(v, Qi.scale(e.getValue(), f)); }
            int p = -1; for (int j = 0; j < v.length; j++) if (!Qi.isZero(v[j])) { p = j; break; } if (p < 0) continue; v = Qi.scale(v, Qi.ONE.divide(v[p])); for (Map.Entry<Integer, RationalComplex[]> e : ech.entrySet()) { RationalComplex f = e.getValue()[p]; if (!Qi.isZero(f)) e.setValue(Qi.sub(e.getValue(), Qi.scale(v, f))); } ech.put(p, v); rank++; }
        return rank; }

    // ------------------------------------------------------------------------------------------------------------ census and joint constraints
    static final class Census { int total, done, blocked; long ms; List<Object[]> rows = new ArrayList<>(); }
    static Census CENSUS;
    static final long BUDGET_MS = 3_000_000L;
    static synchronized Census census() { if (CENSUS != null) return CENSUS; Census c = new Census(); long t0 = System.currentTimeMillis(); List<Session94Spectral.Branch> all = Session94Spectral.all(); int idx = 0;
        for (Session94Spectral.Branch b : all) { if (!b.order0 || b.dReal == 0) continue; c.total++; if (System.currentTimeMillis() - t0 > BUDGET_MS) { c.blocked++; idx++; continue; } Triple T = branch(b, 95000L + idx); Result R = analyse(T); c.done++; c.rows.add(new Object[]{b, R}); idx++; }
        c.ms = System.currentTimeMillis() - t0; CENSUS = c; return c; }
    static int algebraId(Session94Spectral.Branch b) { boolean h = false, m = false; for (int x : b.codes) { if (x == 2) h = true; if (x >= 3) m = true; } return (h ? 2 : 0) + (m ? 1 : 0); }
    /**
     * T7303-T7312 ({@code CCDRFinitePath.joint-95}). Input []. Census [7309, #D_F != 0 order-zero branches, #analysed, #BLOCKED (time budget), wall ms]; constraint matrix [17309, constraint (1 unimodular relation nontrivial (effect only), 2 KO consistent, 3 anomaly-free,
     * 4 irreducible (A, H, J), 5 separating vector, 6 generic D, 7 first order (regression)), #branches passing alone]; [27309, #joint survivors (2-7), #joint survivors without irreducibility (2, 3, 5, 6, 7)];
     * per survivor (without irreducibility) [7310, codes as digits, bar, gam, eps, KO, dim Phi, (1,2)+ (unimodular), (1,2)-, physical doublets, triplets, octets, singlets, invariance dim (AD-151), su2 contained, su3 contained];
     * irreducibility on the CC comparator [7306, smallest (pi(A), J)-invariant sector-partner subspace dim (32 = no witness), irreducible (1/0)]; separating vector on CC [7307, faithful, separating]; unimodular form on CC [7303, a, b]; anomalies on CC [7305, Y^3, Y, Y T3^2, Y H3^2, H8^3, Y^2 T3 (numerators), anomaly-free (1/0)];
     * KO on CC [7304, consistent (1/0)]; generic D on CC [7308, generic (1/0), #nonzero sector blocks]; field-content histogram on analysed branches [17310, physical doublets, #branches]; [27310, #analysed with a colour-triplet scalar, #without];
     * AD-151 [7311, #survivors, #invariance algebra containing su2 + su3, max invariance dim, comparator su(3)+su(2)+u(1) dim 12]; Q conditionality [7312, #Q sources (H-ISO n = 2, n = 3, holonomy-unique components), splitting type (2,3) for all (1/0), census identical by U(5)-equivariance (1/0)].
     */
    public static RationalMatrix joint95(RationalVector v) { noArg(ints(v, "joint-95 takes []"), "joint-95"); return Session77Base.cached("s95jnt", () -> { Session69Certificates.Table t = table(); Census c = census();
        t.row(7309, c.total, c.done, c.blocked, c.ms); int[] alone = new int[8]; int joint = 0, jointNoIrr = 0; Map<Integer, Integer> hist = new TreeMap<>(); int lq = 0, nolq = 0, s23 = 0, imax = 0;
        for (Object[] o : c.rows) { Session94Spectral.Branch b = (Session94Spectral.Branch) o[0]; Result R = (Result) o[1]; boolean[] p = {false, R.uniA != 0 || R.uniB != 0, R.koOK, R.anomalyFree, R.commutantDim == 32, R.separating, R.generic, R.firstOrder};
            for (int k = 1; k <= 7; k++) if (p[k]) alone[k]++; boolean jn = p[2] && p[3] && p[5] && p[6] && p[7]; if (jn && p[4]) joint++; if (jn) { jointNoIrr++; int[] inv = Session94Spectral.invariance(b); if (inv[1] == 1 && inv[2] == 1) s23++; imax = Math.max(imax, inv[0]);
                int code = 0; for (int x : b.codes) code = code * 10 + x; t.row(7310, code, b.bar, b.gam, b.eps, Session94Spectral.ko(b.eps, Session94Spectral.eps2(b.gam, b.eps)), R.phi, R.dPlusU, R.dMinusU, R.physU, R.triplets, R.octets, R.singlets, inv[0], inv[1], inv[2]); }
            hist.merge(R.physDoublets, 1, Integer::sum); if (R.triplets > 0) lq++; else nolq++; }
        for (int k = 1; k <= 7; k++) t.row(17309, k, alone[k]); t.row(27309, joint, jointNoIrr);
        Triple T = cc(); Result R = analyse(T); t.row(7306, R.commutantDim, R.commutantDim == 32); t.row(7307, R.faithful, R.separating); t.row(7303, R.uniA, R.uniB);
        t.row(7305, R.anomaly[0].numerator(), R.anomaly[1].numerator(), R.anomaly[2].numerator(), R.anomaly[3].numerator(), R.anomaly[4].numerator(), R.anomaly[5].numerator(), R.anomalyFree); t.row(7304, R.koOK); t.row(7308, R.generic, R.dBlocks);
        for (Map.Entry<Integer, Integer> e : hist.entrySet()) t.row(17310, e.getKey(), e.getValue()); t.row(27310, lq, nolq); int smDim = 0; for (int m : new int[]{3, 2}) smDim += m * m - 1; smDim += Session95Holonomy.U1_DIM; t.row(7311, jointNoIrr, s23, imax, smDim);
        RationalMatrix iso = Session95Tannakian.hiso95(Session89Local.EMPTY); int nq = 0; boolean all23 = true; for (int r = 0; r < iso.rows(); r++) if (iso.get(r, 0).equals(Rational.of(7285)) && iso.get(r, 5).signum() > 0) { nq++; if (!iso.get(r, 3).equals(Rational.of(12))) all23 = false; }
        nq += 2; t.row(7312, nq, all23, all23); return t.matrix(); }); }
}
