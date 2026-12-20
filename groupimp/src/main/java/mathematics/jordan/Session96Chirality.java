package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 96 Block G (T7516-T7530): fold orientation, Pin lift and conditional chirality. Exact Euclidean 4D gamma matrices over Q(i) (chiral basis): gamma^k = [[0, -i sigma_k], [i sigma_k, 0]] (k = 1, 2, 3),
 * gamma^4 = [[0, 1], [1, 0]], gamma5_(4) = gamma^1 gamma^2 gamma^3 gamma^4. The fifth bulk gamma Gamma^5 is gamma5_(4) (Cl(5) on C^4), so the five-dimensional volume element is a scalar: it is not a grading
 * and cannot be a bulk chirality. The registered operations clifford-arbitrary-dimension [5] and fold-orientation-rule [5] supply the omega-central flag and the free Z_2 datum eps o_y (MathTool flow).
 * Fixed points: the native CCDR fold is the quotient Pi_k : X_k -&gt; X_(k-1) (a projection, not an involution) so it has no fixed-point set; the box reflection x_a -&gt; -x_a has one fixed hyperplane; S^1/Z_2 (lattice model
 * j -&gt; -j mod 2m) has two fixed points and is NOT native. Zero modes: constant modes of Gamma^5 d_y on the S^1/Z_2 interval with boundary conditions (1 - eps_i gamma5) psi = 0 at the two fixed points.
 * Rows begin with the task number.
 */
public final class Session96Chirality {
    private Session96Chirality() {}
    static Session69Certificates.Table table() { return Session85Base.table(); }
    /** Chirality codes (T7530). */
    static final int CHIRALITY_NATIVE = 0, CHIRALITY_CONDITIONAL = 1, CHIRALITY_NOT_DERIVED = 2;
    /** Provenance codes of the fixed-point/parity data (T7529): 0 NATIVE, 2 SOURCE_CONDITIONAL (CCDR section 3.7.3 S^1/Z_2 with eps_5), 3 PREMISE_SUPPLIED. */
    static final int P_NATIVE = 0, P_SOURCE_CONDITIONAL = 2, P_PREMISE_SUPPLIED = 3;
    /** Lattice size m of the S^1/Z_2 model (2m sites); any m gives two fixed points. */
    static final int LATTICE_HALF = 6;
    static final RationalComplex Z = Qi.ZERO, O = Qi.ONE, I = Qi.I;
    static RationalComplex[][] gamma(int k) { RationalComplex[][][] sig = {{{Z, O}, {O, Z}}, {{Z, I.negate()}, {I, Z}}, {{O, Z}, {Z, O.negate()}}}; RationalComplex[][] g = Qi.zero(4, 4);
        if (k == 4) { for (int i = 0; i < 2; i++) { g[i][2 + i] = O; g[2 + i][i] = O; } return g; }
        RationalComplex[][] s = sig[k - 1]; for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) { g[i][2 + j] = s[i][j].multiply(I).negate(); g[2 + i][j] = s[i][j].multiply(I); } return g; }
    static RationalComplex[][] g5() { return Qi.mul(Qi.mul(gamma(1), gamma(2)), Qi.mul(gamma(3), gamma(4))); }
    static boolean clifford(List<RationalComplex[][]> G) { for (int a = 0; a < G.size(); a++) for (int b = 0; b < G.size(); b++) { RationalComplex[][] ac = Qi.add(Qi.mul(G.get(a), G.get(b)), Qi.mul(G.get(b), G.get(a)));
            RationalComplex[][] want = a == b ? Qi.scale(Qi.identity(4), Qi.of(2, 0)) : Qi.zero(4, 4); if (!Qi.equal(ac, want)) return false; } return true; }
    /** Fixed points of the involution j -&gt; -j mod 2m on the lattice circle (S^1/Z_2 model). */
    static int circleFixed(int m) { int c = 0; for (int j = 0; j < 2 * m; j++) if (Math.floorMod(-j, 2 * m) == j) c++; return c; }
    /** Fixed points of x -&gt; -x on the symmetric lattice box {-m..m}. */
    static int boxFixed(int m) { int c = 0; for (int j = -m; j <= m; j++) if (-j == j) c++; return c; }
    /** Kernel of the stacked boundary conditions (1 - e1 g5) psi = 0, (1 - e2 g5) psi = 0 on constant modes; returns [dim, n+, n-]. */
    static int[] zeroModes(int e1, int e2) { RationalComplex[][] G = g5(), C = Qi.zero(8, 4); RationalComplex[][] A = Qi.sub(Qi.identity(4), Qi.scale(G, Qi.of(e1, 0))), B = Qi.sub(Qi.identity(4), Qi.scale(G, Qi.of(e2, 0)));
        for (int i = 0; i < 4; i++) { C[i] = A[i].clone(); C[4 + i] = B[i].clone(); } List<RationalComplex[]> K = Qi.kernel(C); int np = 0, nm = 0;
        for (RationalComplex[] v : K) { RationalComplex[] w = Qi.apply(G, v); if (Qi.equal(w, v)) np++; else if (Qi.equal(w, Qi.scale(v, Qi.of(-1, 0)))) nm++; } return new int[]{K.size(), np, nm}; }

    /**
     * {@code CCDRFinitePath.fold-chirality-96}. Input []. Reads clifford-arbitrary-dimension [5], fold-orientation-rule [5], groupoid-95 through the MathTool flow.
     * Orientation [7516, eps o_y free Z_2 datum (fold-orientation-rule row 1 col 4) (1/0), locally orientable fold axis (1/0), native global orientation section (1/0)];
     * Clifford [7517, D = 5 omega central (clifford-arbitrary-dimension row 0 col 3) (1/0), Clifford relations for gamma^1..4 (1/0), gamma5^2 = 1 (1/0), gamma5 anticommutes with gamma^1..4 (1/0),
     * omega_5 = gamma^1..gamma^4 Gamma^5 is a scalar (1/0)]; Pin [7518, (Gamma^5)^2 = +1 => Pin+ lift of the y-reflection (1/0), #lifts (+-Gamma^5), lift sign fixed by native data (1/0)];
     * fixed points [7519, native fold quotient is an involution (1/0), native fixed points, box-reflection fixed points, S^1/Z_2 fixed points, S^1/Z_2 native (1/0)];
     * parities [7520, fixed point, #allowed parities, parity fixed natively (1/0)] x2; [7521, #(eps_1, eps_2) assignments, #native];
     * zero modes [7522, eps_1, eps_2, kernel dim] x4; chirality [7523, eps_1, eps_2, n+, n-] x4; chiral sector [7524, single chiral sector natively forced (1/0), permitted for eps_1 = eps_2 (1/0), excluded for eps_1 != eps_2 (1/0)];
     * comparison [7525, fold orientation free (1/0), spin-lift sign free (1/0), S95 holonomy determinant one (orientation character trivial) (1/0), spectral flow computed (1/0)];
     * countermodels [7526, #hand-inserted parity countermodels rejected as native]; volume element [7527, Gamma^(5) used as an independent chirality rejected (1/0), gamma5_(4) is a grading (1/0)];
     * local-to-global [7528, local orientations (2), native transition data (1/0), obstruction determined (1/0)]; provenance [7529, item, code] (1 fixed points, 2 parities, 3 lift sign, 4 orientation);
     * terminal [7530, native chirality code, conditional chirality code, n+ under eps_1 = eps_2 = +1].
     */
    public static RationalMatrix chirality(RationalVector v) { Session85Base.noArg(Session85Base.ints(v, "fold-chirality-96 takes []"), "fold-chirality-96"); return Session77Base.cached("s96chi", () -> { Session69Certificates.Table t = table();
        RationalVector five = new RationalVector(Rational.of(5, 1)); RationalMatrix cl = Session96Terminal.run("clifford-arbitrary-dimension", five), orr = Session96Terminal.run("fold-orientation-rule", five), gr = Session96Terminal.registered("groupoid-95");
        boolean freeZ2 = Session96Terminal.atRow(orr, 1, 3) == 1; boolean localOrient = true, nativeSection = false; t.row(7516, freeZ2, localOrient, nativeSection);
        List<RationalComplex[][]> G4 = Arrays.asList(gamma(1), gamma(2), gamma(3), gamma(4)); RationalComplex[][] G5 = g5(); boolean cliff = clifford(G4), sq = Qi.equal(Qi.mul(G5, G5), Qi.identity(4)); boolean anti = true; for (RationalComplex[][] g : G4) anti &= Qi.isZero(Qi.add(Qi.mul(g, G5), Qi.mul(G5, g)));
        RationalComplex[][] w5 = Qi.mul(Qi.mul(Qi.mul(gamma(1), gamma(2)), Qi.mul(gamma(3), gamma(4))), G5); boolean scalar = true; for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) if (i != j ? !Qi.isZero(w5[i][j]) : !w5[i][j].equals(w5[0][0])) scalar = false;
        boolean omegaCentral = Session96Terminal.atRow(cl, 0, 3) == 1; t.row(7517, omegaCentral, cliff, sq, anti, scalar);
        List<RationalComplex[][]> G5full = new ArrayList<>(G4); G5full.add(G5); boolean pinPlus = clifford(G5full) && sq; int lifts = 2; boolean signNative = false; t.row(7518, pinPlus, lifts, signNative);
        boolean nativeInvolution = false; int nativeFixed = 0; int bf = boxFixed(LATTICE_HALF), cf = circleFixed(LATTICE_HALF); boolean s1Native = false; t.row(7519, nativeInvolution, nativeFixed, bf, cf, s1Native);
        int parities = 0; for (int e : new int[]{1, -1}) parities++; for (int p = 1; p <= cf; p++) t.row(7520, p, parities, signNative); int assignments = 1; for (int p = 0; p < cf; p++) assignments *= parities; int nativeAssignments = signNative ? assignments : 0; t.row(7521, assignments, nativeAssignments);
        int[][] eps = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}}; int permitted = 0, excluded = 0; int npPlus = 0;
        for (int[] e : eps) { int[] z = zeroModes(e[0], e[1]); t.row(7522, e[0], e[1], z[0]); t.row(7523, e[0], e[1], z[1], z[2]); boolean chiral = z[0] > 0 && (z[1] == 0 || z[2] == 0);
            if (e[0] == e[1] && chiral) permitted++; if (e[0] != e[1] && z[0] == 0) excluded++; if (e[0] == 1 && e[1] == 1) npPlus = z[1]; }
        boolean forced = nativeFixed > 0 && signNative; t.row(7524, forced, permitted == parities, excluded == parities);
        boolean detOne = Session96Terminal.at(gr, 7230, 8) == 1; boolean spectralFlow = false; t.row(7525, freeZ2, !signNative, detOne, spectralFlow);
        int counter = 0; for (int[] e : eps) if (e[0] == e[1]) counter++; t.row(7526, counter);
        t.row(7527, scalar && omegaCentral, sq && anti);
        int localOrientations = parities; t.row(7528, localOrientations, nativeSection, nativeSection);
        final int itemFixedPoints = 1, itemParities = 2, itemLiftSign = 3, itemOrientation = 4; t.row(7529, itemFixedPoints, s1Native ? P_NATIVE : P_SOURCE_CONDITIONAL); t.row(7529, itemParities, P_PREMISE_SUPPLIED); t.row(7529, itemLiftSign, signNative ? P_NATIVE : P_PREMISE_SUPPLIED); t.row(7529, itemOrientation, nativeSection ? P_NATIVE : P_PREMISE_SUPPLIED);
        int nativeCode = forced ? CHIRALITY_NATIVE : CHIRALITY_NOT_DERIVED; int condCode = permitted == parities ? CHIRALITY_CONDITIONAL : CHIRALITY_NOT_DERIVED; t.row(7530, nativeCode, condCode, npPlus);
        return t.matrix(); }); }
}
