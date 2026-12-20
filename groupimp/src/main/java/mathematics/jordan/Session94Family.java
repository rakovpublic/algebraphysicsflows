package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 94 Block F (T7146-T7160): orientation from the unitary Kato holonomy and its spin lift, and the family kernel of the twisted discrete Dirac operator
 * D = [[0, d*], [d, 0]] on C^0(X; W) + C^1(X; W), (d f)(x -&gt; y) = f(y) - U^W_{yx} f(x), W = Lambda^even L (the 16), U^W = Lambda^even of the polar Kato transport (exact over K).
 * Theorems used (all finite-dimensional and exact): ker d = parallel sections = holonomy invariants of W at the root (per component); rank-nullity gives coker d;
 * index(d) = 16 (|V| - |E|); d_1 d_0 f (triangle) = (H_triangle - 1) f, so d^2 = 0 iff every defined triangle holonomy is trivial (curvature obstruction).
 */
public final class Session94Family {
    private Session94Family() {}

    static RationalComplex[][] wedgeVec(Session94Field K, List<RationalComplex[][]> vs) { int k = vs.size(); List<int[]> S = Session94Connection.subsets(5, k); RationalComplex[][] o = new RationalComplex[16][]; for (int i = 0; i < 16; i++) o[i] = K.zero();
        int off = k == 0 ? 0 : k == 2 ? 1 : 11; for (int i = 0; i < S.size(); i++) { if (k == 0) { o[off] = K.one(); break; } RationalComplex[][][] m = new RationalComplex[k][k][]; for (int a = 0; a < k; a++) for (int b = 0; b < k; b++) m[a][b] = vs.get(b)[S.get(i)[a]]; o[off + i] = K.det(m); } return o; }
    /** Sector spans of W in root coordinates from an adapted basis (q1, q2 | p1, p2, p3): index = sector of Session94Spectral (Lambda0, Lambda2Q, QxQp, Lambda2Qp, Lambda2QxLambda2Qp, QxLambda3Qp). */
    static List<List<RationalComplex[][]>> sectors(Session94Field K, RationalComplex[][][] Q, List<RationalComplex[][]> P) { List<List<RationalComplex[][]>> o = new ArrayList<>(); for (int s = 0; s < 6; s++) o.add(new ArrayList<>());
        o.get(0).add(wedgeVec(K, new ArrayList<>())); o.get(1).add(wedgeVec(K, Arrays.asList(Q[0], Q[1])));
        for (RationalComplex[][] q : Q) for (RationalComplex[][] p : P) o.get(2).add(wedgeVec(K, Arrays.asList(q, p)));
        for (int i = 0; i < 3; i++) for (int j = i + 1; j < 3; j++) { o.get(3).add(wedgeVec(K, Arrays.asList(P.get(i), P.get(j)))); o.get(4).add(wedgeVec(K, Arrays.asList(Q[0], Q[1], P.get(i), P.get(j)))); }
        for (RationalComplex[][] q : Q) o.get(5).add(wedgeVec(K, Arrays.asList(q, P.get(0), P.get(1), P.get(2)))); return o; }
    static int capDim(Session94Field K, List<RationalComplex[][]> A, List<RationalComplex[][]> B) { Session94Kato.Ech a = new Session94Kato.Ech(K), b = new Session94Kato.Ech(K), ab = new Session94Kato.Ech(K);
        for (RationalComplex[][] x : A) { a.add(x); ab.add(x); } for (RationalComplex[][] x : B) { b.add(x); ab.add(x); } return a.dim() + b.dim() - ab.dim(); }

    /**
     * T7146-T7157 ({@code CCDRFinitePath.family-94}). Input []. Per complex and component [7151, complex, component, |V|, |E| (non-singular), #cycles, dim ker d (= dim W^hol), dim coker d, index 16(|V| - |E|), ker D = ker d + coker d];
     * curvature obstruction [17151, complex, #defined triangles, #with H != 1 (d^2 != 0 there)]; chiral kernel on components with a derived Q (Gamma_Q = Lambda(R_Q) commutes with hol)
     * [7152, complex, component, dim ker cap W+, dim ker cap W-, dim W+ (8), dim W- (8)]; sector multiplicities [7153, complex, component, dim ker cap sector s (s = 0..5), common multiplicity (min_s dim/dim sector, integer floor)];
     * anomaly on the kernel module [7156, complex, component, Tr Y (num, den), Tr Y^3 (num, den)] (Y = 1/2 on Q, -1/3 on Q-perp; constraint only);
     * orientation [7149, complex, #cycles, #with det_R = |det_C|^2 &gt; 0 (orientation character +1), w1 = 0 (1/0)]; spectral flow [7148, complex, #cycles, SF = 0 for every loop (finite-dimensional isospectral endpoints: theorem) (1)];
     * Pfaffian [17146, invariant bilinear form on L preserved by SU(5) (0), on the 16 (0): Pfaffian NOT_APPLICABLE]; complex dependence [7155, #components, #distinct (dim ker d) values, min, max]; index vs kernel [7154, #components with coker d != 0, #with index &lt; 0].
     */
    public static RationalMatrix family94(RationalVector v) { noArg(ints(v, "family-94 takes []"), "family-94"); return Session77Base.cached("s94fam", () -> { Session69Certificates.Table t = table();
        Set<Integer> kers = new TreeSet<>(); int ncomp = 0, cokNZ = 0, idxNeg = 0;
        for (int ci = 0; ci < Session94Connection.ncx(); ci++) { Session94Kato.Result r = Session94Connection.cx(ci); Session94Field K = r.K; int ncyc = 0, orient = 0;
            for (int k = 0; k < r.comps.size(); k++) { Session94Kato.Comp c = r.comps.get(k); int nV = c.verts.size(), nE = 0; Set<Integer> vs = new HashSet<>(c.verts);
                for (Session94Kato.Edge e : r.edges) if (!e.singular && vs.contains(e.x) && vs.contains(e.y)) nE++;
                List<RationalComplex[][]> rows = new ArrayList<>(); for (RationalComplex[][][] H : c.hol) { RationalComplex[][][] W = K.subM(Session94Connection.even(K, H), K.idM(16)); rows.addAll(Arrays.asList(W)); ncyc++;
                    RationalComplex[] dt = K.det(H); RationalComplex[] n2 = K.mul(dt, K.conj(dt)); if (K.inQi(n2) && n2[0].imaginary.signum() == 0 && n2[0].real.signum() > 0) orient++; }
                List<RationalComplex[][]> inv = K.kernel(rows.toArray(new RationalComplex[0][][]), 16); int kd = inv.size(), cok = 16 * nE - 16 * nV + kd, index = 16 * (nV - nE);
                need(c.hol.size() == nE - nV + 1, "cycle rank = |E| - |V| + 1"); t.row(7151, ci, k, nV, nE, c.hol.size(), kd, cok, index, kd + cok); kers.add(kd); ncomp++; if (cok != 0) cokNZ++; if (index < 0) idxNeg++;
                if (c.qExtracted == 1 && c.qInvariantChecked == 1) { Session86Base.Sp L = r.g.L.get(c.root); List<RationalComplex[]> B = L.vecs(); int d = B.size();
                    RationalComplex[][][] rowsP = new RationalComplex[2][d][]; for (int a = 0; a < 2; a++) for (int j = 0; j < d; j++) { RationalComplex[] s = K.zero(); for (int i = 0; i < d; i++) s = K.add(s, K.mul(K.conj(c.Qbasis[a][i]), K.of(Session94Kato.herm(B.get(i), B.get(j))))); rowsP[a][j] = s; }
                    List<RationalComplex[][]> P = K.kernel(rowsP, d); need(P.size() == 3, "Q-perp has dimension 3"); List<List<RationalComplex[][]>> sec = sectors(K, c.Qbasis, P);
                    List<RationalComplex[][]> Wp = new ArrayList<>(), Wm = new ArrayList<>(); for (int s = 0; s < 6; s++) (Session94Spectral.SECTORS[s][0] % 2 == 0 ? Wp : Wm).addAll(sec.get(s));
                    t.row(7152, ci, k, capDim(K, inv, Wp), capDim(K, inv, Wm), Wp.size(), Wm.size());
                    int[] m = new int[6]; int common = Integer.MAX_VALUE; Rational trY = Rational.ZERO, trY3 = Rational.ZERO; for (int s = 0; s < 6; s++) { m[s] = capDim(K, inv, sec.get(s)); common = Math.min(common, m[s] / sec.get(s).size());
                        Rational y = Session94Spectral.Y(s); trY = trY.add(y.multiply(R(m[s]))); trY3 = trY3.add(y.multiply(y).multiply(y).multiply(R(m[s]))); }
                    t.row(7153, ci, k, m[0], m[1], m[2], m[3], m[4], m[5], common); t.row(7156, ci, k, trY.numerator().longValue(), trY.denominator().longValue(), trY3.numerator().longValue(), trY3.denominator().longValue()); } }
            int def = 0, curv = 0; for (int i = 0; i < r.g.tri.size(); i++) { if (!r.triDefined.get(i)) continue; def++; if (!K.eqM(r.triHol.get(i), K.idM(5))) curv++; }
            t.row(17151, ci, def, curv); t.row(7149, ci, ncyc, orient, orient == ncyc); t.row(7148, ci, ncyc, true); }
        t.row(17146, 0, 0); t.row(7155, ncomp, kers.size(), kers.isEmpty() ? 0 : ((TreeSet<Integer>) kers).first(), kers.isEmpty() ? 0 : ((TreeSet<Integer>) kers).last()); t.row(7154, cokNZ, idxNeg);
        return t.matrix(); }); }
}
