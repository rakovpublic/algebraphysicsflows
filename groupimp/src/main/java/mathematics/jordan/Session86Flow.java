package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 86 end-to-end typed flow (T5801, T5806-T5812; PR-PMT86 flow schema). Inputs: the native bi-Cayley triple W (k = inn_R(W)), the colinear minimal tripotent pair
 * selected under P* (S1, S2 of the chain; the P* premise status is read from the v21 gate), and registered native operations. Outputs (eight tables, each hashed):
 * g'' structure constants, centre generator and its spectrum on W (primitive integer normalisation, reference = largest sector), chirality (W versus W*), sector content,
 * family structure (native commutant and the [FAM] terminal; no multiplicity is supplied), Yukawa selection pattern (structural Hom dimensions only, no coupling values),
 * doublet / triplet data (irreducible dimensions per minimal ideal, computed), anomaly sums (computed from the derived spectrum).
 * No comparator row, target value, sector count or group name is used: sectors, ideals and dimensions are computed.
 */
public final class Session86Flow {
    private Session86Flow() {}
    static final String[] OUTPUTS = {"gpp_structure_constants", "hypercharge_generator_and_spectrum_on_W", "chirality_assignment", "sector_content_and_multiplicities", "family_structure", "yukawa_selection_pattern", "doublet_triplet_sector", "anomaly_sums"};
    static BiCayleyStandardModelChain C() { return BiCayleyStandardModelChain.get(); }

    static final class Flow { List<RationalComplex[][]> g, D, centre; List<List<RationalComplex[][]>> ideals = new ArrayList<>(); List<int[]> sec; List<List<RationalComplex[]>> basis = new ArrayList<>(); int[] y; int ref;
        List<List<Object[]>> tables = new ArrayList<>(); long[] sha = new long[8]; String[] sha256 = new String[8]; long[] gate; }
    private static Flow FLOW;

    static Rational[] flat(RationalComplex[][] a) { return Qi.flattenRealified(a); }
    static int realRank(List<RationalComplex[][]> ops) { return BiCayleyStandardModelChain.realRank(ops); }
    /** Real coordinates of x in the real span of basis (exact; throws if x is not in the span). */
    static Rational[] coords(List<RationalComplex[][]> basis, RationalComplex[][] x) { int n = basis.size(); List<Rational[]> F = new ArrayList<>(); for (RationalComplex[][] b : basis) F.add(flat(b)); Rational[] v = flat(x); List<Rational[]> eq = new ArrayList<>();
        for (int i = 0; i < v.length; i++) { Rational[] r = new Rational[n + 1]; boolean any = v[i].signum() != 0; for (int k = 0; k < n; k++) { r[k] = F.get(k)[i]; any |= r[k].signum() != 0; } r[n] = v[i].negate(); if (any) eq.add(r); }
        List<Rational[]> ns = RationalEchelon.nullspace(eq, n + 1); need(ns.size() == 1 && ns.get(0)[n].signum() != 0, "bracket lies in the span"); Rational[] c = new Rational[n]; for (int k = 0; k < n; k++) c[k] = ns.get(0)[k].divide(ns.get(0)[n]); return c; }
    static boolean contained(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { List<RationalComplex[][]> u = new ArrayList<>(b); u.addAll(a); return realRank(u) == realRank(b); }
    static RationalComplex[][] kron(RationalComplex[][] A, RationalComplex[][] B) { int a = A.length, b = B.length; RationalComplex[][] o = Qi.zero(a * b, a * b);
        for (int i = 0; i < a; i++) for (int j = 0; j < a; j++) for (int k = 0; k < b; k++) for (int l = 0; l < b; l++) o[i * b + k][j * b + l] = A[i][j].multiply(B[k][l]); return o; }
    static RationalComplex[][] eye(int n) { RationalComplex[][] o = Qi.zero(n, n); for (int i = 0; i < n; i++) o[i][i] = Qi.ONE; return o; }
    static List<RationalComplex[][]> tensor(List<RationalComplex[][]> A, List<RationalComplex[][]> B) { List<RationalComplex[][]> o = new ArrayList<>(); int a = A.get(0).length, b = B.get(0).length; for (int g = 0; g < A.size(); g++) o.add(Qi.add(kron(A.get(g), eye(b)), kron(eye(a), B.get(g)))); return o; }
    static Rational re(RationalComplex z) { need(z.imaginary.signum() == 0, "real trace"); return z.real; }
    static List<RationalComplex[][]> res(List<RationalComplex[][]> ops, List<RationalComplex[]> b) { List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[][] a : ops) o.add(BiCayleyStandardModelChain.restrict(a, b)); return o; }
    static RationalComplex[][] test(List<RationalComplex[][]> I, List<RationalComplex[]> b) { RationalComplex[][] T = null; for (int j = 0; j < I.size(); j++) { RationalComplex[][] x = Qi.scale(BiCayleyStandardModelChain.restrict(I.get(j), b), Qi.I); x = Qi.scale(x, Rational.of(j + 1)); T = T == null ? x : Qi.add(T, x); } return T; }
    static String sha256(String s) { try { byte[] h = java.security.MessageDigest.getInstance("SHA-256").digest(s.getBytes(java.nio.charset.StandardCharsets.UTF_8)); StringBuilder b = new StringBuilder(); for (byte x : h) b.append(String.format("%02x", x)); return b.toString(); } catch (Exception e) { throw new IllegalStateException(e); } }
    static String str(List<Object[]> rows) { StringBuilder b = new StringBuilder(); for (Object[] r : rows) { for (int i = 0; i < r.length; i++) b.append(i > 0 ? "," : "").append(r[i]); b.append(";"); } return b.toString(); }

    static synchronized Flow flow() { if (FLOW != null) return FLOW; Flow f = new Flow(); BiCayleyStandardModelChain c = C(); f.g = c.gDoublePrime; f.D = c.derived(); f.centre = c.centre(); f.sec = c.sectors();
        for (int[] s : f.sec) f.basis.add(c.sectorBasis(s[0], s[1]));
        f.gate = mathematics.topology.Session86StructGate.flowGate();
        // minimal ideals of D: minimal non-zero kernels of D on unions of sectors
        int m = f.sec.size(); List<List<RationalComplex[][]>> kers = new ArrayList<>();
        for (int S = 1; S < (1 << m); S++) { List<RationalComplex[][]> K = f.D; for (int i = 0; i < m && !K.isEmpty(); i++) if ((S & (1 << i)) != 0) K = c.kernelOnSector(K, f.sec.get(i)[0], f.sec.get(i)[1]); if (!K.isEmpty() && realRank(K) > 0) kers.add(K); }
        for (List<RationalComplex[][]> K : kers) { boolean minimal = true; for (List<RationalComplex[][]> L : kers) if (realRank(L) < realRank(K) && contained(L, K)) { minimal = false; break; } if (!minimal) continue; boolean dup = false; for (List<RationalComplex[][]> I : f.ideals) if (realRank(I) == realRank(K) && contained(I, K)) dup = true; if (!dup) f.ideals.add(K); }
        f.ideals.sort(Comparator.comparingInt((List<RationalComplex[][]> I) -> -realRank(I)));
        // centre spectrum (primitive integer, reference = first sector of maximal dimension)
        f.ref = 0; for (int i = 0; i < m; i++) if (f.sec.get(i)[2] > f.sec.get(f.ref)[2]) f.ref = i;
        if (f.centre.size() == 1) { Rational[] ev = new Rational[m]; for (int i = 0; i < m; i++) { RationalComplex z = c.scalarOn(f.centre.get(0), f.sec.get(i)[0], f.sec.get(i)[1]); need(z.real.signum() == 0, "centre eigenvalue in iQ"); ev[i] = z.imaginary; } f.y = BiCayleyStandardModelChain.primitive(ev, f.ref); }
        // ---- output 0: g'' structure constants
        List<Object[]> t0 = new ArrayList<>(); int n = f.g.size(); t0.add(new Object[]{5806, n, realRank(f.D), f.centre.size(), f.ideals.size()}); for (List<RationalComplex[][]> I : f.ideals) t0.add(new Object[]{15806, realRank(I)});
        boolean directSum = true; { List<RationalComplex[][]> u = new ArrayList<>(); int sum = 0; for (List<RationalComplex[][]> I : f.ideals) { u.addAll(I); sum += realRank(I); } directSum = realRank(u) == sum && sum == realRank(f.D); } t0.add(new Object[]{25806, directSum ? 1 : 0});
        for (int a = 0; a < n; a++) for (int b = a + 1; b < n; b++) { Rational[] cc = coords(f.g, Qi.commutator(f.g.get(a), f.g.get(b))); for (int k = 0; k < n; k++) if (cc[k].signum() != 0) t0.add(new Object[]{35806, a, b, k, cc[k]}); }
        f.tables.add(t0);
        // ---- output 1: centre generator spectrum on W
        List<Object[]> t1 = new ArrayList<>(); t1.add(new Object[]{5807, f.centre.size(), f.y == null ? 0 : 1, f.ref}); if (f.y != null) for (int i = 0; i < m; i++) t1.add(new Object[]{15807, i, f.sec.get(i)[0], f.sec.get(i)[1], f.sec.get(i)[2], f.y[i]}); f.tables.add(t1);
        // ---- output 2: chirality (W versus W*)
        List<Object[]> t2 = new ArrayList<>(); List<List<RationalComplex[][]>> rep = new ArrayList<>(), dual = new ArrayList<>(); for (List<RationalComplex[]> b : f.basis) { List<RationalComplex[][]> r = res(f.g, b); rep.add(r); dual.add(BiCayleyStandardModelChain.dual(r)); }
        int unpaired = 0, pairs = 0; for (int i = 0; i < m; i++) { int partner = -1; for (int j = 0; j < m; j++) if (f.sec.get(i)[2] == f.sec.get(j)[2] && BiCayleyStandardModelChain.homDimension(rep.get(j), dual.get(i)) > 0) partner = j; if (partner < 0) unpaired += f.sec.get(i)[2]; else pairs++; t2.add(new Object[]{15808, i, partner}); }
        t2.add(0, new Object[]{5808, 16, 16, pairs, unpaired, unpaired > 0 ? 1 : 0, 0}); f.tables.add(t2);
        // ---- output 3: sector content and multiplicities
        List<Object[]> t3 = new ArrayList<>(); int[][] H = c.sectorHomMatrix(); boolean irr = true; for (int i = 0; i < m; i++) for (int j = 0; j < m; j++) if (H[i][j] != (i == j ? 1 : 0)) irr = false;
        t3.add(new Object[]{5809, m, irr ? 1 : 0}); for (int i = 0; i < m; i++) t3.add(new Object[]{15809, i, f.sec.get(i)[2], 1}); f.tables.add(t3);
        // ---- output 4: family structure (native commutant; [FAM] terminal; no multiplicity supplied)
        List<Object[]> t4 = new ArrayList<>(); long famCode = Session86Selection.row(Session86Family.famTerminal86(new RationalVector(new Rational[0])), 5735, 1); int endW = 0; for (int i = 0; i < m; i++) endW += Session77Spine.commutantDim(rep.get(i), f.sec.get(i)[2]);
        t4.add(new Object[]{5810, endW, famCode, 0}); f.tables.add(t4);
        // ---- output 5: Yukawa selection pattern (structural Hom dimensions; centre-charge filter is a necessary condition, the Hom dimension decides)
        List<Object[]> t5 = new ArrayList<>(); int allowed = 0, pairsN = 0; for (int s = 0; s < m; s++) for (int t = s; t < m; t++) { pairsN++; List<RationalComplex[][]> T = null;
            for (int u = 0; u < m; u++) for (int conj = 0; conj < 2; conj++) { if (f.y == null) continue; int sum = f.y[s] + f.y[t] + (conj == 0 ? f.y[u] : -f.y[u]); if (sum != 0) continue; if (T == null) T = tensor(rep.get(s), rep.get(t));
                int h = BiCayleyStandardModelChain.homDimension(T, conj == 0 ? dual.get(u) : rep.get(u)); if (h > 0) { allowed++; t5.add(new Object[]{15811, s, t, u, conj, h}); } } }
        t5.add(0, new Object[]{5811, pairsN, allowed, 0}); f.tables.add(t5);
        // ---- output 6: doublet / triplet data (irreducible dimension and multiplicity per minimal ideal per sector)
        List<Object[]> t6 = new ArrayList<>(); t6.add(new Object[]{5812, f.ideals.size()}); for (int i = 0; i < m; i++) for (int k = 0; k < f.ideals.size(); k++) { int d = f.sec.get(i)[2]; int e = Session77Spine.commutantDim(res(f.ideals.get(k), f.basis.get(i)), d); int mult = (int) Math.round(Math.sqrt(e)); need(mult * mult == e && d % mult == 0, "isotypic sector"); t6.add(new Object[]{15812, i, k, d / mult, mult}); }
        f.tables.add(t6);
        // ---- output 7: anomaly sums from the derived spectrum
        List<Object[]> t7 = new ArrayList<>(); if (f.y != null) { long trY = 0, trY3 = 0; for (int i = 0; i < m; i++) { long d = f.sec.get(i)[2], y = f.y[i]; trY += d * y; trY3 += d * y * y * y; } t7.add(new Object[]{5813, trY, trY3});
            for (int k = 0; k < f.ideals.size(); k++) { Rational t2y = Rational.ZERO, t3v = Rational.ZERO; for (int i = 0; i < m; i++) { RationalComplex[][] T = test(f.ideals.get(k), f.basis.get(i)); t2y = t2y.add(re(Qi.trace(Qi.mul(T, T))).multiply(Rational.of(f.y[i]))); t3v = t3v.add(re(Qi.trace(Qi.mul(Qi.mul(T, T), T)))); } t7.add(new Object[]{15813, k, t2y, t3v}); } }
        f.tables.add(t7);
        for (int o = 0; o < 8; o++) { String s = str(f.tables.get(o)); f.sha256[o] = sha256(s); f.sha[o] = sha48(s); }
        FLOW = f; return f; }

    /**
     * T5801, T5806-T5812 ({@code CCDRFinitePath.sm-flow-86}). Input [] (all tables) or [o] for output o = 0..7. Header [5801, #outputs, #minimal P*, status of P7.STRUCT86.GATE at I86 + P*, at I86, flow conditional on P* (1)];
     * [25801, o, sha48(table o)]; then the rows of the requested tables (task-coded 5806-5813, see the class comment).
     */
    public static RationalMatrix smFlow86(RationalVector v) { int[] a = ints(v, "sm-flow-86 takes [] or [output 0..7]"); need(a.length <= 1, "sm-flow-86 takes [] or [output]"); if (a.length == 1) need(a[0] >= 0 && a[0] < 8, "output 0..7");
        Flow f = flow(); Session69Certificates.Table t = table(); t.row(5801, 8, f.gate[0], f.gate[1], f.gate[2], f.gate[0] > 0 ? 1 : 0); for (int o = 0; o < 8; o++) t.row(25801, o, f.sha[o]);
        for (int o = 0; o < 8; o++) if (a.length == 0 || a[0] == o) for (Object[] r : f.tables.get(o)) put(t, r); return t.matrix(); }
    public static String[] outputHashes() { Flow f = flow(); return f.sha256.clone(); }
    static void put(Session69Certificates.Table t, Object[] r) { t.row(((Number) r[0]).longValue(), Arrays.copyOfRange(r, 1, r.length)); }
    static List<Object[]> out(int o) { return Collections.unmodifiableList(flow().tables.get(o)); }
}
