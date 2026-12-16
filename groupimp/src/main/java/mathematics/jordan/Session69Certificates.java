package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Bioctonion;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.numbers.RationalOctonion;

import java.util.*;

/**
 * Session 69: exact certificate tables returned by the registered operations of {@code ExceptionalJordanPairAlgebra} and the Session-69
 * CCDRFinitePath operations. Every row starts with the task identifier it certifies (e.g. 2809), followed by exact integers/rationals; rows
 * are zero-padded to a rectangle. Expensive certificates are memoised (they are deterministic functions of their arguments).
 */
public final class Session69Certificates {
    private Session69Certificates() {}
    private static final Map<String, RationalMatrix> CACHE = new HashMap<>();

    static final class Table {
        final List<Rational[]> rows = new ArrayList<>();
        Table row(long task, Object... values) {
            Rational[] r = new Rational[values.length + 1]; r[0] = Rational.of(task);
            for (int i = 0; i < values.length; i++) { Object v = values[i];
                if (v instanceof Rational) r[i + 1] = (Rational) v; else if (v instanceof Boolean) r[i + 1] = ((Boolean) v) ? Rational.ONE : Rational.ZERO; else if (v instanceof Number) r[i + 1] = Rational.of(((Number) v).longValue()); else throw MathFailure.invalid("Unsupported certificate value"); }
            rows.add(r); return this;
        }
        Table ints(long task, int[] values) { Object[] o = new Object[values.length]; for (int i = 0; i < values.length; i++) o[i] = values[i]; return row(task, o); }
        RationalMatrix matrix() {
            int w = 1; for (Rational[] r : rows) w = Math.max(w, r.length);
            Rational[][] m = new Rational[rows.size()][w];
            for (int i = 0; i < rows.size(); i++) { Arrays.fill(m[i], Rational.ZERO); System.arraycopy(rows.get(i), 0, m[i], 0, rows.get(i).length); }
            return new RationalMatrix(m);
        }
    }
    private static synchronized RationalMatrix cached(String key, java.util.function.Supplier<RationalMatrix> f) {
        RationalMatrix m = CACHE.get(key); if (m == null) { m = f.get(); CACHE.put(key, m); } return m;
    }
    static int integer(Rational r, String what) { if (!r.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid(what + " must be an integer"); return r.numerator().intValueExact(); }
    static int[] ints(RationalVector v, int len, String msg) {
        if (len >= 0 && v.dimension() != len) throw MathFailure.invalid(msg);
        int[] o = new int[v.dimension()]; for (int i = 0; i < o.length; i++) o[i] = integer(v.get(i), "Certificate argument"); return o;
    }
    /** Pair selector: 1 = matrix control (p,q follow), 2 = Albert, 3 = bi-Cayley, 4 = bi-Cayley literal column reading. */
    public static JordanPairStructure pair(int[] a) {
        switch (a[0]) {
            case 1: if (a.length != 3) throw MathFailure.invalid("Matrix control pair needs [1, p, q]"); return ExceptionalJordanPairs.matrixPair(a[1], a[2]);
            case 2: return ExceptionalJordanPairs.albertPair();
            case 3: return ExceptionalJordanPairs.biCayleyPair();
            case 4: return ExceptionalJordanPairs.biCayleyLiteralColumnPair();
            default: throw MathFailure.invalid("Pair code must be 1 (matrix), 2 (Albert), 3 (bi-Cayley) or 4 (literal bi-Cayley column reading)");
        }
    }
    /** Encodes a semisimple type summand, e.g. E6 -> 506 (A=1,B=2,C=3,D=4,E=5,F=6,G=7). */
    public static int typeCode(String summand) { return 100 * ("ABCDEFG".indexOf(summand.charAt(0)) + 1) + Integer.parseInt(summand.substring(1)); }
    static Object[] typeCodes(List<String> cands) { List<Object> o = new ArrayList<>(); o.add(cands.size()); for (String c : cands) { String[] parts = c.split("\\+"); if (parts.length == 1) o.add(typeCode(parts[0])); else o.add(-parts.length); } return o.toArray(); }

    // ---------------- Block B ----------------
    /** T2801-T2825 pair certificate. */
    public static RationalMatrix pairCertificate(RationalVector v) {
        int[] a = ints(v, -1, "Supply [pair code (, p, q)]"); if (a.length == 0) throw MathFailure.invalid("Supply [pair code (, p, q)]");
        return cached("pair" + Arrays.toString(a), () -> {
            JordanPairStructure p = pair(a); Table t = new Table();
            t.row(2801, p.dimension(1), p.dimension(-1));
            long outer; try { outer = p.outerSymmetry(); } catch (MathFailure f) { outer = -1; }
            t.row(2807, outer);
            for (int s : new int[]{1, -1}) { JordanPairStructure.IdentityReport r = p.pairIdentity(s); Object[] w = new Object[9]; w[0] = s; w[1] = r.checked; w[2] = r.failures; for (int k = 0; k < 6; k++) w[3 + k] = r.witness == null ? -1 : r.witness[k]; t.row(2809, w); }
            boolean ok = p.pairIdentity(1).holds() && p.pairIdentity(-1).holds();
            t.row(2811, ok ? p.innerDerivations().rank() : -1);
            t.row(2818, p.kappaInvolutive(), p.kappaCompatibilityDefects());
            RationalComplex[][] g = p.traceGram(); t.row(2824, JordanPairStructure.hermitian(g), ok && p.tracePositive());
            return t.matrix();
        });
    }
    /** T2844/T2863: the literal parenthesisations versus the Jordan-triple forms. */
    public static RationalMatrix literalAudit(RationalVector v) {
        ints(v, 1, "Supply [0]");
        return cached("literal", () -> {
            Table t = new Table(); long nonHerm = 0, differ = 0, total = 0; int[] witness = null;
            for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) for (int l = i; l < 27; l++) {
                total++; RationalOctonion[][] m = ExceptionalJordanPairs.albertLiteralMatrixFormula(ExceptionalJordanPairs.unitVec(27, i), ExceptionalJordanPairs.unitVec(27, j), ExceptionalJordanPairs.unitVec(27, l));
                boolean herm = ExceptionalJordanPairs.octonionHermitian(m);
                if (!herm) { nonHerm++; if (witness == null) witness = new int[]{i, j, l}; }
                else if (!Arrays.equals(ExceptionalJordanPairs.albertCoordinates(m), ExceptionalJordanPairs.albertTriple(i, j, l))) differ++;
            }
            t.row(2844, total, nonHerm, differ, witness == null ? -1 : witness[0], witness == null ? -1 : witness[1], witness == null ? -1 : witness[2]);
            JordanPairStructure lit = ExceptionalJordanPairs.biCayleyLiteralColumnPair();
            JordanPairStructure.IdentityReport r = lit.pairIdentity(-1);
            t.row(2863, r.checked, r.failures, r.witness[1], r.witness[2], r.witness[3], r.witness[4], r.witness[5]);
            return t.matrix();
        });
    }
    /** Tripotent selector: Albert codes 0,1,2 = E_kk; bi-Cayley code 1 = (u,0), 2 = (0,u), 3 = (1,0), 4 = (u*,0). */
    public static RationalComplex[] tripotent(int kind, int code) {
        if (kind == 2) { if (code < 0 || code > 2) throw MathFailure.invalid("Albert tripotent code 0..2"); return ExceptionalJordanPairs.albertDiagonal(code); }
        if (kind == 3) {
            Bioctonion u = ExceptionalJordanPairs.halfIdempotent(1, 1), us = ExceptionalJordanPairs.halfIdempotent(1, -1);
            switch (code) { case 1: return ExceptionalJordanPairs.column(u, Bioctonion.ZERO); case 2: return ExceptionalJordanPairs.column(Bioctonion.ZERO, u); case 3: return ExceptionalJordanPairs.column(Bioctonion.ONE, Bioctonion.ZERO); case 4: return ExceptionalJordanPairs.column(us, Bioctonion.ZERO); case 5: return ExceptionalJordanPairs.column(Bioctonion.ZERO, us); default: throw MathFailure.invalid("bi-Cayley tripotent code 1..5"); }
        }
        throw MathFailure.invalid("Tripotent kind must be 2 (Albert) or 3 (bi-Cayley)");
    }
    /** T2827, T2830-T2832, T2848-T2850, T2883-T2884 Peirce certificate. */
    public static RationalMatrix peirceCertificate(RationalVector v) {
        int[] a = ints(v, 2, "Supply [kind (2 Albert, 3 bi-Cayley), tripotent code]");
        return cached("peirce" + Arrays.toString(a), () -> {
            JordanPairStructure p = pair(new int[]{a[0]}); RationalComplex[] e = tripotent(a[0], a[1]); Table t = new Table();
            boolean trip = JordanTripleAnalysis.isTripotent(p, e); t.row(2827, trip);
            if (!trip) return t.matrix();
            JordanTripleAnalysis.Peirce pc = JordanTripleAnalysis.peirce(p, e);
            t.row(2831, pc.dim1, pc.dimHalf, pc.dim0, JordanTripleAnalysis.projectorDefects(pc));
            t.row(2884, JordanTripleAnalysis.peirceRuleDefects(p, pc), pc.minimal());
            return t.matrix();
        });
    }
    /** T2828-T2829, T2885: frames and rank. Albert frame E00,E11,E22; bi-Cayley frame (u,0),(u*,0). */
    public static RationalMatrix frameCertificate(RationalVector v) {
        int[] a = ints(v, 1, "Supply [kind (2 Albert, 3 bi-Cayley)]");
        return cached("frame" + a[0], () -> {
            JordanPairStructure p = pair(new int[]{a[0]}); List<RationalComplex[]> f = new ArrayList<>();
            if (a[0] == 2) for (int k = 0; k < 3; k++) f.add(tripotent(2, k)); else { f.add(tripotent(3, 1)); f.add(tripotent(3, 4)); }
            Table t = new Table(); t.ints(2829, JordanTripleAnalysis.frameCertificate(p, f));
            if (a[0] == 3) t.row(2885, JordanTripleAnalysis.orthogonal(p, tripotent(3, 1), tripotent(3, 2)), JordanTripleAnalysis.peirce(p, tripotent(3, 1)).dimHalf);
            return t.matrix();
        });
    }
    /** T2849, T2851, T2856: real Albert Peirce of E_kk, rank 3 of the Albert algebra, rank 2 of the Peirce-0 corner. */
    public static RationalMatrix albertRankCertificate(RationalVector v) {
        int[] a = ints(v, 1, "Supply [diagonal index 0..2]");
        return cached("rank" + a[0], () -> { Table t = new Table(); t.ints(2849, JordanTripleAnalysis.realAlbertPeirce(a[0])); t.ints(2856, JordanTripleAnalysis.albertRankCertificate()); t.ints(2851, JordanTripleAnalysis.peirceZeroRankCertificate(a[0])); return t.matrix(); });
    }
    /** T2852-T2854: bi-Cayley -> Albert embedding is a hermitian-triple homomorphism onto W_1/2(E22). */
    public static RationalMatrix embeddingCertificate(RationalVector v) {
        ints(v, 1, "Supply [0]");
        return cached("embed", () -> {
            JordanPairStructure b = ExceptionalJordanPairs.biCayleyPair(), a = ExceptionalJordanPairs.albertPair(); long bad = 0, checked = 0;
            for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) for (int l = i; l < 16; l++) { checked++;
                RationalComplex[] x = Qi.unit(16, i), y = Qi.unit(16, j), z = Qi.unit(16, l);
                if (!Qi.equal(ExceptionalJordanPairs.biCayleyToAlbert(b.herm(x, y, z)), a.herm(ExceptionalJordanPairs.biCayleyToAlbert(x), ExceptionalJordanPairs.biCayleyToAlbert(y), ExceptionalJordanPairs.biCayleyToAlbert(z)))) bad++; }
            JordanTripleAnalysis.Peirce pc = JordanTripleAnalysis.peirce(a, ExceptionalJordanPairs.albertDiagonal(2));
            int inHalf = 0; for (int i = 0; i < 16; i++) { RationalComplex[] w = ExceptionalJordanPairs.biCayleyToAlbert(Qi.unit(16, i)); if (Qi.equal(Qi.apply(pc.pHalf, w), w)) inHalf++; }
            Table t = new Table(); t.row(2853, checked, bad); t.row(2852, inHalf, pc.dimHalf, pc.dim1, pc.dim0);
            return t.matrix();
        });
    }
    /** T2911: nested Peirce flag 27 -> 16 -> 10 -> 6 (complex dimensions). */
    public static RationalMatrix nestedFlag(RationalVector v) {
        ints(v, 1, "Supply [0]");
        return cached("flag", () -> {
            BiCayleyStandardModelChain c = BiCayleyStandardModelChain.get();
            int d1 = c.peirce1.dimHalf, d2 = c.peirce2.dimHalf;
            List<RationalComplex[]> u = new ArrayList<>(c.peirce1.basis(1)); u.addAll(c.peirce2.basis(1));
            int sum = Qi.rank(Qi.transpose(Qi.columns(u, 16)));
            int inter = d1 + d2 - sum;
            JordanTripleAnalysis.Peirce alb = JordanTripleAnalysis.peirce(ExceptionalJordanPairs.albertPair(), ExceptionalJordanPairs.albertDiagonal(2));
            Table t = new Table(); t.row(2911, 27, alb.dimHalf, d1, inter, JordanTripleAnalysis.orthogonal(c.pair, c.e1, c.e2) ? 1 : 0);
            return t.matrix();
        });
    }

    // ---------------- Block E ----------------
    /** T2873-T2875, T2901: inner structure algebra certificate. */
    public static RationalMatrix innerCertificate(RationalVector v) {
        int[] a = ints(v, 1, "Supply [pair code 2 (Albert) or 3 (bi-Cayley)]");
        if (a[0] != 2 && a[0] != 3) throw MathFailure.invalid("Inner-structure certificate supports codes 2 and 3");
        return cached("inner" + a[0], () -> {
            ExceptionalLieCertificates.Inner inn = ExceptionalLieCertificates.inner(pair(a));
            ExceptionalLieCertificates.TypeCertificate c = ExceptionalLieCertificates.reductiveCertificate(inn.algebra());
            int[] comp = ExceptionalLieCertificates.compactness(ExceptionalLieCertificates.innTraceForm(inn), ExceptionalLieCertificates.innTheta(inn));
            Table t = new Table();
            t.row(2873, inn.dimension(), inn.containsGradingElement(), c.jacobiTriples, c.jacobiFailures);
            t.row(2873, c.centreDimension, c.derivedDimension, c.killingRank, c.rankBound);
            t.row(2874, typeCodes(c.candidates));
            t.ints(2875, comp);
            return t.matrix();
        });
    }
    /** T2896-T2900: TKK certificate including the compact real form for both signs of theta. */
    public static RationalMatrix tkkCertificate(RationalVector v) {
        int[] a = ints(v, -1, "Supply [pair code (, p, q)]"); if (a.length == 0) throw MathFailure.invalid("Supply [pair code]");
        return cached("tkk" + Arrays.toString(a), () -> {
            ExceptionalLieCertificates.TKK k = ExceptionalLieCertificates.tkk(pair(a));
            ExceptionalLieCertificates.TypeCertificate c = ExceptionalLieCertificates.semisimpleCertificate(k.algebra, true);
            Table t = new Table();
            t.row(2896, k.dimension(), k.nM, k.d, k.nP, k.gradingEigenvalues());
            t.row(2897, c.jacobiTriples, c.jacobiFailures);
            t.row(2898, c.killingRank, c.rankBound);
            t.row(2898, typeCodes(c.candidates));
            if (pair(a).hasKappa() && c.killingRank == k.dimension()) { Rational[][] K = k.algebra.killing();
                for (int s : new int[]{1, -1}) { Rational[][] th = k.theta(s); int[] comp = ExceptionalLieCertificates.compactness(K, th); t.row(2900, s, ExceptionalLieCertificates.automorphismDefects(k.algebra, th), comp[0], comp[1], comp[2], comp[3]); } }
            return t.matrix();
        });
    }
    /** T2859, T2901-T2904: f4 = Der(Albert). */
    public static RationalMatrix f4Certificate(RationalVector v) {
        ints(v, 1, "Supply [0]");
        return cached("f4", () -> {
            List<Rational[]> d = ExceptionalLieCertificates.albertInnerDerivations();
            ExactLieAlgebra f = ExactLieAlgebra.ofOperators("Der(Albert)", d, new int[]{27});
            ExceptionalLieCertificates.TypeCertificate c = ExceptionalLieCertificates.semisimpleCertificate(f, true);
            Table t = new Table();
            t.row(2859, d.size(), ExceptionalLieCertificates.albertDerivationDefects(d), ExceptionalLieCertificates.albertDerivationUpperBound());
            t.row(2859, c.jacobiFailures, c.killingRank, c.rankBound);
            t.row(2903, typeCodes(c.candidates));
            // f4 annihilates the unit and preserves trace: D(1) = 0 and tr(D x) = 0 for all basis x
            int unitBad = 0, traceBad = 0; Rational[] one = new Rational[27]; Arrays.fill(one, Rational.ZERO); one[0] = one[1] = one[2] = Rational.ONE;
            for (Rational[] op : d) { Rational[][] D = ExceptionalLieCertificates.block(op, 0, 27); for (Rational r : JordanPairStructure.mulVec(D, one)) if (r.signum() != 0) { unitBad++; break; } for (int x = 0; x < 27; x++) if (D[0][x].add(D[1][x]).add(D[2][x]).signum() != 0) { traceBad++; break; } }
            t.row(2904, unitBad, traceBad);
            return t.matrix();
        });
    }
    /** T2876, T2879, T2888-T2892: real-form chain on the bi-Cayley triple and the hypercharge computation. */
    public static RationalMatrix standardModelChain(RationalVector v) {
        ints(v, 1, "Supply [0]");
        return cached("sm", () -> {
            BiCayleyStandardModelChain c = BiCayleyStandardModelChain.get(); Table t = new Table();
            t.row(2876, c.kDimension(), c.kComplexRank(), c.kSkewHermitian(), c.kCompact(), c.orbitTangentDimension());
            List<RationalComplex[][]> der = c.derived(), z = c.centre();
            t.row(2888, c.gPrime.size(), c.gDoublePrime.size(), der.size(), z.size(), c.peirceProjectorsCommute(), c.sectorsInvariant());
            List<int[]> sec = c.sectors(); int[][] hom = c.sectorHomMatrix(); boolean idHom = true; for (int i = 0; i < hom.length; i++) for (int j = 0; j < hom.length; j++) if (hom[i][j] != (i == j ? 1 : 0)) idHom = false;
            t.row(2890, sec.size(), idHom);
            // eigenvalues of the centre element, normalised so that the charged one-dimensional sector has Y = 1
            RationalComplex[] ev = new RationalComplex[sec.size()]; int ref = -1;
            for (int s = 0; s < sec.size(); s++) { ev[s] = c.scalarOn(z.get(0), sec.get(s)[0], sec.get(s)[1]); if (ev[s].real.signum() != 0) throw MathFailure.undefined("Centre eigenvalue not imaginary"); if (sec.get(s)[2] == 1 && ev[s].imaginary.signum() != 0) ref = s; }
            Rational norm = ev[ref].imaginary; Rational[] y = new Rational[sec.size()];
            for (int s = 0; s < sec.size(); s++) { y[s] = ev[s].imaginary.divide(norm); t.row(2879, sec.get(s)[0], sec.get(s)[1], sec.get(s)[2], y[s]); }
            // ideals: kernel of the derived algebra on the 2-dim (weak doublet) and on a 3-dim (colour) sector
            int two = -1, three = -1, six = -1; for (int s = 0; s < sec.size(); s++) { if (sec.get(s)[2] == 2) two = s; if (sec.get(s)[2] == 3 && three < 0) three = s; if (sec.get(s)[2] == 6) six = s; }
            List<RationalComplex[][]> su3 = c.kernelOnSector(der, sec.get(two)[0], sec.get(two)[1]), su2 = c.kernelOnSector(der, sec.get(three)[0], sec.get(three)[1]);
            List<RationalComplex[][]> both = new ArrayList<>(su3); both.addAll(su2);
            t.row(2888, su3.size(), su2.size(), BiCayleyStandardModelChain.realRank(both));
            // colour triality by intertwiners with the 6-dim sector (3 x 2) under su(3)
            List<RationalComplex[][]> q = c.restrictAll(su3, c.sectorBasis(sec.get(six)[0], sec.get(six)[1]));
            int[][] data = new int[sec.size()][3]; int[] charges = BiCayleyStandardModelChain.primitive(y, ref);
            for (int s = 0; s < sec.size(); s++) {
                List<RationalComplex[][]> r3 = c.restrictAll(su3, c.sectorBasis(sec.get(s)[0], sec.get(s)[1])), r2 = c.restrictAll(su2, c.sectorBasis(sec.get(s)[0], sec.get(s)[1]));
                boolean colourTrivial = BiCayleyStandardModelChain.realRank(r3) == 0, weakTrivial = BiCayleyStandardModelChain.realRank(r2) == 0;
                int tri = 0;
                if (!colourTrivial) { int same = BiCayleyStandardModelChain.homDimension(r3, q), dualHom = BiCayleyStandardModelChain.homDimension(BiCayleyStandardModelChain.dual(r3), q); tri = same > 0 ? 1 : (dualHom > 0 ? 2 : -1); t.row(2892, s, same, dualHom); }
                data[s] = new int[]{tri, weakTrivial ? 0 : 1, charges[s]};
                t.row(2891, s, data[s][0], data[s][1], data[s][2]);
            }
            t.ints(2889, BiCayleyStandardModelChain.centralKernel(data));
            return t.matrix();
        });
    }
    /** T2874, T2877-T2878 (so(10) part): D5 identification, irreducibility of W by sector connectivity, half-spin dimension check, non-self-duality. */
    public static RationalMatrix so10Certificate(RationalVector v) {
        ints(v, 1, "Supply [0]");
        return cached("so10", () -> {
            BiCayleyStandardModelChain c = BiCayleyStandardModelChain.get(); Table t = new Table();
            // traceless part of k
            List<Rational[]> rows = new ArrayList<>(); Rational[] re = new Rational[c.k.size()], im = new Rational[c.k.size()];
            for (int m = 0; m < c.k.size(); m++) { RationalComplex tr = Qi.trace(c.k.get(m)); re[m] = tr.real; im[m] = tr.imaginary; } rows.add(re); rows.add(im);
            List<Rational[]> co = RationalEchelon.nullspace(rows, c.k.size()); List<RationalComplex[][]> so = new ArrayList<>();
            for (Rational[] x : co) { RationalComplex[][] s = Qi.zero(16, 16); for (int m = 0; m < x.length; m++) if (x[m].signum() != 0) s = Qi.add(s, Qi.scale(c.k.get(m), x[m])); so.add(s); }
            ExactLieAlgebra so10 = c.lie("so(10)", so);
            ExceptionalLieCertificates.TypeCertificate tc = ExceptionalLieCertificates.semisimpleCertificate(so10, true);
            t.row(2874, so.size(), tc.jacobiFailures, tc.killingRank, tc.rankBound);
            t.row(2874, typeCodes(tc.candidates));
            // g'' inside so(10)
            RationalEchelon e = new RationalEchelon(2 * 256); for (RationalComplex[][] s : so) e.add(Qi.flattenRealified(s));
            int inside = 0; for (RationalComplex[][] g : c.gDoublePrime) if (e.contains(RationalEchelon.sparse(Qi.flattenRealified(g)))) inside++;
            // sector graph connectivity under so(10)
            List<int[]> sec = c.sectors(); int m = sec.size(); boolean[][] edge = new boolean[m][m];
            for (int a = 0; a < m; a++) for (int b = 0; b < m; b++) { RationalComplex[][] pa = c.sectorProjector(sec.get(a)[0], sec.get(a)[1]), pb = c.sectorProjector(sec.get(b)[0], sec.get(b)[1]);
                for (RationalComplex[][] s : so) if (!Qi.isZero(Qi.mul(pb, Qi.mul(s, pa)))) { edge[a][b] = true; break; } }
            boolean[] seen = new boolean[m]; Deque<Integer> st = new ArrayDeque<>(); st.push(0); seen[0] = true; int reached = 1;
            while (!st.isEmpty()) { int a = st.pop(); for (int b = 0; b < m; b++) if (edge[a][b] && !seen[b]) { seen[b] = true; reached++; st.push(b); } }
            t.row(2877, inside, c.gDoublePrime.size(), reached, m);
            t.row(2898, ExactLieAlgebra.irrepsOfDimension("D", 5, 16, 2).size(), dimsUpTo("D", 5, 13));
            return t.matrix();
        });
    }
    private static int dimsUpTo(String type, int rank, int max) { int c = 0; for (int d = 2; d <= max; d++) c += ExactLieAlgebra.irrepsOfDimension(type, rank, d, 2).size(); return c; }
    /** T2898/T2901/T2907: discriminators between E6 and B6/C6 (27-dim irreducible module; D5 branching). */
    public static RationalMatrix e6Discriminator(RationalVector v) {
        ints(v, 1, "Supply [0]");
        return cached("e6", () -> {
            Table t = new Table();
            t.row(2898, ExactLieAlgebra.irrepsOfDimension("B", 6, 27, 2).size(), ExactLieAlgebra.irrepsOfDimension("C", 6, 27, 2).size(), ExactLieAlgebra.irrepsOfDimension("E", 6, 27, 1).size());
            ExceptionalLieCertificates.Inner inn = ExceptionalLieCertificates.inner(ExceptionalJordanPairs.albertPair());
            List<Rational[][]> ops = new ArrayList<>(); for (long s : new long[]{11, 29}) ops.add(ExceptionalLieCertificates.block(ExceptionalLieCertificates.combination(inn.basis, s), 0, 27));
            t.row(2901, ExceptionalLieCertificates.commutantUpperBound(ops, 27));
            Map<List<Integer>, Integer> dec = new mathematics.structures.RootSystem("D", 5).tensorDecomposition(new int[]{1, 0, 0, 0, 0}, new int[]{1, 0, 0, 0, 0});
            List<Object> dims = new ArrayList<>(); for (List<Integer> w : dec.keySet()) { int[] l = new int[5]; for (int i = 0; i < 5; i++) l[i] = w.get(i); dims.add(new mathematics.structures.RootSystem("D", 5).weylDimension(l).intValueExact()); }
            t.row(2907, dims.toArray());
            return t.matrix();
        });
    }

    // ---------------- Blocks F-H ----------------
    /** P7 CDT certificate on a T x L strip. */
    public static RationalMatrix cdtCertificate(RationalVector v) {
        int[] a = ints(v, 2, "Supply [slices, spatial length]"); if (a[0] < 2 || a[1] < 2 || a[0] * a[1] > 16) throw MathFailure.invalid("CDT strip needs slices >= 2, length >= 2, at most 16 vertices");
        return cached("cdt" + Arrays.toString(a), () -> {
            Table t = new Table(); int T = a[0], L = a[1];
            t.row(2916, Session69CausalJordanPaths.nonzeroFibreTriple(), T * L, 27 * T * L);
            JordanPairStructure sec = Session69CausalJordanPaths.sectionPair(ExceptionalJordanPairs.matrixPair(1, 2), 2);
            t.row(2917, sec.pairIdentity(1).failures, sec.pairIdentity(-1).failures, sec.pairIdentity(1).checked);
            Rational[][] f = Session69CausalJordanPaths.cdtForwardIncidence(T, L), avg = Session69CausalJordanPaths.cdtAveragingTransfer(T, L), rev = Session69CausalJordanPaths.cdtTimeReversal(T, L), tr = Session69CausalJordanPaths.cdtSpatialTranslation(T, L);
            t.row(2918, Session69CausalJordanPaths.homomorphismDefects(f, f), Session69CausalJordanPaths.derivationDefects(f), Session69CausalJordanPaths.homomorphismDefects(avg, avg), Session69CausalJordanPaths.derivationDefects(avg));
            t.row(2919, Session69CausalJordanPaths.homomorphismDefects(rev, rev), Session69CausalJordanPaths.homomorphismDefects(tr, tr), Session69CausalJordanPaths.derivationDefects(rev));
            int[] choice = new int[T * L]; for (int i = 0; i < choice.length; i++) choice[i] = (i % 4 == 3) ? -1 : i % 3;
            t.ints(2923, Session69CausalJordanPaths.asynchronousSelection(choice));
            int[] fr = JordanTripleAnalysis.frameCertificate(ExceptionalJordanPairs.albertPair(), Arrays.asList(tripotent(2, 0), tripotent(2, 1), tripotent(2, 2)));
            int fibreRank = fr[3] == 0 ? fr[0] : -1;
            for (int d = 1; d <= 3; d++) { int verts = 1 << d; t.row(2926, d, verts, fibreRank, fibreRank * verts); }
            Rational[][] pb = Session69CausalJordanPaths.refinementPullback(L), mid = Session69CausalJordanPaths.refinementMidpoint(L);
            t.row(2928, Session69CausalJordanPaths.rectangularHomomorphismDefects(pb), Session69CausalJordanPaths.rectangularHomomorphismDefects(mid));
            Rational[] e = new Rational[27]; Arrays.fill(e, Rational.ZERO); e[0] = Rational.of(2); e[1] = Rational.of(-1); e[2] = Rational.of(3); e[3] = Rational.ONE; e[12] = Rational.of(1, 2); e[20] = Rational.of(-2);
            t.ints(2929, Session69CausalJordanPaths.actionInvariance(e));
            return t.matrix();
        });
    }
    /** sum of |eigenvalues| of diag(t,1,1): exact, |t| + 2. */
    static Rational spectralAbs(Rational t) { RationalComplex[][] x = Qi.zero(3, 3); x[0][0] = Qi.of(t); x[1][1] = Qi.ONE; x[2][2] = Qi.ONE; Rational s = Rational.ZERO; for (int i = 0; i < 3; i++) { Rational e = x[i][i].real; s = s.add(e.signum() < 0 ? e.negate() : e); } return s; }
    /** P8 CST certificate: poset code 1 chain(4), 2 diamond, 3 antichain(3). */
    public static int[][] poset(int code) { switch (code) { case 1: return Session69CausalJordanPaths.chain(4); case 2: return Session69CausalJordanPaths.diamond(); case 3: return Session69CausalJordanPaths.antichain(3); default: throw MathFailure.invalid("Poset code 1 (chain4), 2 (diamond), 3 (antichain3)"); } }
    public static RationalMatrix cstCertificate(RationalVector v) {
        int[] a = ints(v, 1, "Supply [poset code 1, 2 or 3]");
        return cached("cst" + a[0], () -> {
            int[][] rel = poset(a[0]); int n = rel.length; Table t = new Table();
            List<int[]> aut = Session69CausalJordanPaths.orderAutomorphisms(rel);
            long autBad = 0; Set<String> ops = new HashSet<>(); for (int[] p : aut) { Rational[][] m = Session69CausalJordanPaths.permutation(p); autBad += Session69CausalJordanPaths.homomorphismDefects(m, m); ops.add(Arrays.deepToString(m)); }
            t.row(2935, n, aut.size(), autBad, ops.size());
            Rational[][] link = Session69CausalJordanPaths.links(rel), caus = Session69CausalJordanPaths.causal(rel);
            t.row(2933, Session69CausalJordanPaths.homomorphismDefects(link, link), Session69CausalJordanPaths.derivationDefects(link), Session69CausalJordanPaths.homomorphismDefects(caus, caus), Session69CausalJordanPaths.derivationDefects(caus));
            int pairs = n * (n - 1) / 2; t.row(2941, Session69CausalJordanPaths.relations(rel), pairs, pairs == 0 ? Rational.ZERO : Rational.of(Session69CausalJordanPaths.relations(rel), pairs), 3);
            int[] past = Session69CausalJordanPaths.pastCardinality(rel); int[] allE00 = new int[n], allE11 = new int[n]; Arrays.fill(allE11, 1);
            t.row(2939, Session69CausalJordanPaths.invariant(past, aut), Session69CausalJordanPaths.invariant(allE00, aut), Session69CausalJordanPaths.invariant(allE11, aut));
            int[] sub = n >= 3 ? new int[]{0, n - 1} : new int[]{0};
            t.row(2936, Session69CausalJordanPaths.rectangularHomomorphismDefects(Session69CausalJordanPaths.restriction(n, sub)));
            return t.matrix();
        });
    }
    /** P9 CFS certificate through the octonion unit e_k (k = 1..7). */
    public static RationalMatrix cfsCertificate(RationalVector v) {
        int[] a = ints(v, 1, "Supply [imaginary octonion unit 1..7]");
        return cached("cfs" + a[0], () -> {
            Table t = new Table(); int k = a[0], other = k == 1 ? 2 : 1;
            List<RationalComplex[][]> b = Session69CausalJordanPaths.hermitianBasis();
            int differ = 0; for (RationalComplex[][] x : b) if (!Arrays.equals(Session69CausalJordanPaths.embedHermitian(x, k), Session69CausalJordanPaths.embedHermitian(x, other))) differ++;
            t.row(2949, Session69CausalJordanPaths.embeddingDefects(k), Session69CausalJordanPaths.embeddingDefects(other), differ);
            t.ints(2950, Session69CausalJordanPaths.characteristicPolynomialCertificate(k));
            RationalComplex[][] x = Qi.zero(3, 3), y = Qi.zero(3, 3);
            x[0][0] = Qi.of(2, 0); x[1][1] = Qi.of(1, 0); x[0][1] = Qi.of(1, 1); x[1][0] = Qi.of(1, -1); x[2][2] = Qi.of(-1, 0); x[1][2] = Qi.of(0, 2); x[2][1] = Qi.of(0, -2);
            y[0][0] = Qi.of(1, 0); y[2][2] = Qi.of(3, 0); y[0][2] = Qi.of(2, -1); y[2][0] = Qi.of(2, 1); y[1][1] = Qi.of(-2, 0);
            Rational[] sq = Session69CausalJordanPaths.spectralSquareCertificate(x, y, k); t.row(2950, sq[0], sq[1]);
            // sum |lambda_i(x_t y)| along x_t = diag(t,1,1), y = 1: Lagrange interpolation through t = 1..5 (any polynomial of degree <= 4)
            // predicts f(-1), compared with the exact value
            Rational[] ts = new Rational[5], fs = new Rational[5];
            for (int i = 0; i < 5; i++) { ts[i] = Rational.of(i + 1); fs[i] = spectralAbs(ts[i]); }
            Rational pred = Rational.ZERO, at = Rational.of(-1);
            for (int i = 0; i < 5; i++) { Rational l = Rational.ONE; for (int j = 0; j < 5; j++) if (j != i) l = l.multiply(at.subtract(ts[j])).divide(ts[i].subtract(ts[j])); pred = pred.add(fs[i].multiply(l)); }
            t.row(2951, spectralAbs(at), pred);
            Rational[] e00 = ExceptionalJordanPairs.unitVec(27, 0), e11 = ExceptionalJordanPairs.unitVec(27, 1), e22 = ExceptionalJordanPairs.unitVec(27, 2);
            Rational[] pidm = new Rational[27]; Arrays.fill(pidm, Rational.ZERO); pidm[0] = pidm[1] = Rational.of(1, 2); pidm[3] = Rational.of(1, 2);
            t.row(2953, Session69CausalJordanPaths.pairFunctional(e00, e11), Session69CausalJordanPaths.pairFunctional(e00, e22), Session69CausalJordanPaths.pairFunctional(e00, e00), Session69CausalJordanPaths.pairFunctional(e00, pidm), Arrays.equals(ExceptionalJordanPairs.jordan(pidm, pidm), pidm));
            long[] dd = Session69CausalJordanPaths.multiplicationDerivationDefects(Session69CausalJordanPaths.embedHermitian(x, k), Session69CausalJordanPaths.embedHermitian(y, k));
            t.row(2955, dd[0], dd[1]);
            int[] corner = JordanTripleAnalysis.peirceZeroRankCertificate(2); t.row(2957, 3, corner[3], 0);
            return t.matrix();
        });
    }
}
