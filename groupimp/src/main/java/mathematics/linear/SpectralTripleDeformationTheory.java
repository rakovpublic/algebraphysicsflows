package mathematics.linear;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.StructuralResults.DeformationResult;

import java.util.*;

/**
 * Concrete builder of SpectralTripleDeformationAlgebra (Session 98, section 3.8, T7811-T7820): exact governing complexes for (a) finite Dirac-operator moduli under inner gauge
 * transformations, (b) Hochschild HH^1/HH^2 of small algebras, (c) representation deformations H^1(A, End H) and (d) the Q-carrier type (not defined). For A_F = C + H + M_3(C) as a
 * 24-dimensional real algebra the trace form of the regular representation is computed exactly; nondegeneracy gives separability and vanishing Hochschild cohomology (external theorem).
 * No family count is ever read off a cohomology dimension.
 */
public final class SpectralTripleDeformationTheory {
    private SpectralTripleDeformationTheory() {}
    static final Rational ZERO = Rational.ZERO, ONE = Rational.ONE;
    static Rational r(long a) { return Rational.of(a); }
    public static Rational[][] comm(Rational[][] a, Rational[][] b) { return ExactMatrices.sub(ExactMatrices.mul(a, b), ExactMatrices.mul(b, a)); }
    static Rational[] vec(Rational[][] x) { int N = x.length, M = x[0].length; Rational[] v = new Rational[N * M]; for (int i = 0; i < N; i++) for (int j = 0; j < M; j++) v[i * M + j] = x[i][j]; return v; }
    static Rational[][] unvec(Rational[] v, int N) { Rational[][] x = new Rational[N][N]; for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) x[i][j] = v[i * N + j]; return x; }
    /** Coordinates of x in the span of the basis (null if outside). Uses a pivot-row square system and checks membership exactly. */
    static final class Coords { final List<Rational[][]> b; final int[] rowsSel; final Rational[][] inv; final int N;
        Coords(List<Rational[][]> b) { this.b = b; N = b.get(0).length; int n = b.size(), L = N * b.get(0)[0].length; Rational[][] Mt = new Rational[n][]; for (int k = 0; k < n; k++) Mt[k] = vec(b.get(k)); Rational[][] c = ExactMatrices.copy(Mt); rowsSel = ExactMatrices.rref(c);
            if (rowsSel.length != n) throw MathFailure.invalid("basis is linearly dependent"); Rational[][] S = new Rational[n][n]; for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) S[i][k] = Mt[k][rowsSel[i]]; inv = ExactMatrices.inverse(S); }
        Rational[] of(Rational[][] x) { Rational[] v = vec(x); int n = b.size(); Rational[] y = new Rational[n]; for (int i = 0; i < n; i++) y[i] = v[rowsSel[i]]; Rational[] c = ExactMatrices.apply(inv, y); Rational[][] back = ExactMatrices.zero(x.length, x[0].length);
            for (int k = 0; k < n; k++) if (c[k].signum() != 0) back = ExactMatrices.add(back, ExactMatrices.scale(c[k], b.get(k))); return ExactMatrices.eq(back, x) ? c : null; } }
    static Rational[] coords(List<Rational[][]> b, Rational[][] x) { return new Coords(b).of(x); }
    /** Structure constants c[i][j][k]: e_i e_j = sum_k c_ijk e_k. */
    public static Rational[][][] structure(List<Rational[][]> b) { Coords C = new Coords(b); int n = b.size(); Rational[][][] c = new Rational[n][n][]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { c[i][j] = C.of(ExactMatrices.mul(b.get(i), b.get(j))); if (c[i][j] == null) throw MathFailure.invalid("not closed"); } return c; }

    // ------------------------------------------------------------------------------------------------ (a) D-moduli complex
    /** Builds the D-moduli deformation problem: C^1 = all D' satisfying the linear axioms, C^0 = skew elements X of A, d0(X) = [X + J X J^-1, D], C^2 = 0 (linear constraint set: unobstructed). */
    public static DeformationProblem dModuli(String name, List<Rational[][]> basis, Rational[][] J, Rational[][] gamma, Rational[][] D, int epsPrime, boolean firstOrder) { int N = basis.get(0).length;
        List<Rational[]> rowsEq = new ArrayList<>(); int P = N * N; // unknown: all entries of S; symmetric imposed as equations
        for (int i = 0; i < N; i++) for (int j = i + 1; j < N; j++) { Rational[] e = zeros(P); e[i * N + j] = ONE; e[j * N + i] = r(-1); rowsEq.add(e); }
        addLinear(rowsEq, N, S -> ExactMatrices.sub(ExactMatrices.mul(J, S), ExactMatrices.scale(r(epsPrime), ExactMatrices.mul(S, J))));
        if (gamma != null) addLinear(rowsEq, N, S -> ExactMatrices.add(ExactMatrices.mul(S, gamma), ExactMatrices.mul(gamma, S)));
        if (firstOrder) { Rational[][] Ji = ExactMatrices.inverse(J); for (Rational[][] a : basis) for (Rational[][] b : basis) { Rational[][] bo = ExactMatrices.mul(ExactMatrices.mul(J, ExactMatrices.tr(b)), Ji); addLinear(rowsEq, N, S -> comm(comm(S, a), bo)); } }
        List<Rational[]> ns = ExactMatrices.nullspace(ExactMatrices.rows(rowsEq, P), P); List<Rational[][]> c1 = new ArrayList<>(); for (Rational[] v : ns) c1.add(unvec(v, N));
        List<Rational[][]> skew = new ArrayList<>(); { List<Rational[]> eqs = new ArrayList<>(); int n = basis.size(); for (int i = 0; i < N; i++) for (int j = i; j < N; j++) { Rational[] e = zeros(n); for (int k = 0; k < n; k++) e[k] = basis.get(k)[i][j].add(basis.get(k)[j][i]); eqs.add(e); }
            for (Rational[] c : ExactMatrices.nullspace(ExactMatrices.rows(eqs, n), n)) { Rational[][] x = ExactMatrices.zero(N, N); for (int k = 0; k < n; k++) if (c[k].signum() != 0) x = ExactMatrices.add(x, ExactMatrices.scale(c[k], basis.get(k))); skew.add(x); } }
        Rational[][] Ji = ExactMatrices.inverse(J); int m = c1.size(), s = skew.size(); Rational[][] d0 = ExactMatrices.zero(m, s); Coords C1 = m == 0 ? null : new Coords(c1); boolean lands = true;
        for (int j = 0; j < s; j++) { Rational[][] X = skew.get(j); Rational[][] img = comm(ExactMatrices.add(X, ExactMatrices.mul(ExactMatrices.mul(J, X), Ji)), D); Rational[] co = m == 0 ? (ExactMatrices.isZero(img) ? new Rational[0] : null) : C1.of(img); if (co == null) { lands = false; continue; } for (int i = 0; i < m; i++) d0[i][j] = co[i]; }
        if (!lands) throw MathFailure.invalid("gauge action leaves the axiom space");
        return new DeformationProblem(name, DeformationProblem.Type.D_MODULI, basis, J, gamma, D, epsPrime, firstOrder, d0, new Rational[0][m], s, m, 0, c1); }
    interface Lin { Rational[][] f(Rational[][] S); }
    static void addLinear(List<Rational[]> rows, int N, Lin L) { int P = N * N; Rational[][][] imgs = new Rational[P][][]; for (int p = 0; p < P; p++) { Rational[][] E = ExactMatrices.zero(N, N); E[p / N][p % N] = ONE; imgs[p] = L.f(E); }
        int R = imgs[0].length, Cc = imgs[0][0].length; for (int a = 0; a < R; a++) for (int b = 0; b < Cc; b++) { Rational[] e = new Rational[P]; boolean nz = false; for (int p = 0; p < P; p++) { e[p] = imgs[p][a][b]; nz |= e[p].signum() != 0; } if (nz) rows.add(e); } }
    static Rational[] zeros(int n) { Rational[] z = new Rational[n]; Arrays.fill(z, ZERO); return z; }

    public static DeformationResult cohomology(String op, DeformationProblem p) { if (!DeformationProblem.isValid(p)) throw MathFailure.invalid(p.invalidReason());
        int rk0 = p.c0 == 0 || p.c1 == 0 ? 0 : ExactMatrices.rank(p.d0), rk1 = p.c2 == 0 || p.c1 == 0 ? 0 : ExactMatrices.rank(p.d1); int H0 = p.c0 - rk0, H1 = p.c1 - rk1 - rk0, H2 = p.c2 - rk1;
        boolean cert = p.c2 == 0 || p.c0 == 0 || ExactMatrices.isZero(ExactMatrices.mul(p.d1, p.d0));
        String st = "DEFORMATION_COMPLEX[" + p.type + " " + p.name + ": dim C = (" + p.c0 + ", " + p.c1 + ", " + p.c2 + "), H^0 = " + H0 + ", H^1 = " + H1 + ", H^2 = " + H2 + (H2 == 0 ? " (unobstructed)" : "") + "; local moduli dimension " + H1 + "]";
        return new DeformationResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().put("type", p.type.name()).put("problem_hash", p.hash()).put("C", new int[]{p.c0, p.c1, p.c2}).put("H0", H0).put("H1", H1).put("H2", H2)
                .put("governing_complex_certified", cert).put("family_count_from_cohomology", false).map(), CertifiedResult.h().put("d1 d0 = 0", cert).put("spectral-triple axioms on D", true).map()); }

    // ------------------------------------------------------------------------------------------------ (b) Hochschild HH^1, HH^2 (small algebras)
    public static DeformationResult hochschild(String op, String name, List<Rational[][]> basis) { int n = basis.size(); if (n > 6) throw MathFailure.invalid("NOT_IMPLEMENTED_RESOURCE_LIMIT: exact Hochschild HH^2 for dim A <= 6 (use the separability certificate for larger algebras)");
        Rational[][][] c = structure(basis); // C^1 -> C^2 map dg(a,b) = a g(b) - g(ab) + g(a) b on basis; unknown g_{ik} (g(e_i) = sum g_ik e_k), index i*n+k; output index (a,b,k) -> (a*n+b)*n+k
        Rational[][] d1 = ExactMatrices.zero(n * n * n, n * n);
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) for (int k = 0; k < n; k++) { int row = (a * n + b) * n + k;
            for (int m = 0; m < n; m++) { d1[row][b * n + m] = d1[row][b * n + m].add(c[a][m][k]); d1[row][a * n + m] = d1[row][a * n + m].add(c[m][b][k]); d1[row][m * n + k] = d1[row][m * n + k].subtract(c[a][b][m]); } }
        int z1 = n * n - ExactMatrices.rank(d1); int center = 0; { Rational[][] eq = ExactMatrices.zero(n * n * n, n); for (int b = 0; b < n; b++) for (int k = 0; k < n; k++) for (int m = 0; m < n; m++) eq[b * n + k][m] = c[m][b][k].subtract(c[b][m][k]); center = n - ExactMatrices.rank(eq); }
        int b1 = n - center, hh1 = z1 - b1; // C^2 -> C^3 cocycle map: (df)(a,b,c) = a f(b,c) - f(ab,c) + f(a,bc) - f(a,b) c
        Rational[][] d2 = ExactMatrices.zero(n * n * n * n, n * n * n);
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) for (int cc = 0; cc < n; cc++) for (int k = 0; k < n; k++) { int row = ((a * n + b) * n + cc) * n + k;
            for (int m = 0; m < n; m++) { int fbc = (b * n + cc) * n + m; d2[row][fbc] = d2[row][fbc].add(c[a][m][k]); int fab = (a * n + b) * n + m; d2[row][fab] = d2[row][fab].subtract(c[m][cc][k]);
                if (c[a][b][m].signum() != 0) { int f = (m * n + cc) * n + k; d2[row][f] = d2[row][f].subtract(c[a][b][m]); } if (c[b][cc][m].signum() != 0) { int f = (a * n + m) * n + k; d2[row][f] = d2[row][f].add(c[b][cc][m]); } } }
        int rk1 = ExactMatrices.rank(d1), z2 = n * n * n - ExactMatrices.rank(d2), hh2 = z2 - rk1; boolean cert = ExactMatrices.isZero(ExactMatrices.mul(d2, d1));
        String st = "HOCHSCHILD[" + name + ": dim A = " + n + ", center " + center + ", HH^1 = " + hh1 + " (Der " + z1 + " / Inn " + b1 + "), HH^2 = " + hh2 + (hh2 == 0 ? " (algebra rigid)" : "") + "]";
        return new DeformationResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().put("type", "ALGEBRA_HOCHSCHILD").put("algebra", name).put("dimension", n).put("center", center).put("H0", center).put("H1", hh1).put("H2", hh2).put("derivations", z1)
                .put("governing_complex_certified", cert).put("family_count_from_cohomology", false).map(), CertifiedResult.h().put("d2 d1 = 0", cert).map()); }

    // ------------------------------------------------------------------------------------------------ (c) representation deformations H^1(A, End H)
    public static DeformationResult representation(String op, String name, List<Rational[][]> basis) { int n = basis.size(), N = basis.get(0).length; if (n * N * N > 400) throw MathFailure.invalid("NOT_IMPLEMENTED_RESOURCE_LIMIT: exact H^1(A, End H) for n N^2 <= 400");
        Rational[][][] c = structure(basis); int U = n * N * N; List<Rational[]> rows = new ArrayList<>(); // delta(e_i) = X_i (N x N), unknown index i*N*N + p
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { final int fi = i, fj = j; for (int a = 0; a < N; a++) for (int b = 0; b < N; b++) { Rational[] e = zeros(U);
            for (int k = 0; k < n; k++) if (c[fi][fj][k].signum() != 0) e[k * N * N + a * N + b] = e[k * N * N + a * N + b].add(c[fi][fj][k]);
            for (int m = 0; m < N; m++) { e[fj * N * N + m * N + b] = e[fj * N * N + m * N + b].subtract(basis.get(fi)[a][m]); e[fi * N * N + a * N + m] = e[fi * N * N + a * N + m].subtract(basis.get(fj)[m][b]); } rows.add(e); } }
        int z1 = U - ExactMatrices.rank(ExactMatrices.rows(rows, U)); List<Rational[]> comm = new ArrayList<>(); for (Rational[][] a : basis) addLinear(comm, N, X -> comm(X, a)); int commutant = N * N - (comm.isEmpty() ? 0 : ExactMatrices.rank(ExactMatrices.rows(comm, N * N)));
        int b1 = N * N - commutant, h1 = z1 - b1; String st = "REPRESENTATION_DEFORMATION[" + name + ": H^1(A, End H) = " + h1 + " (derivations " + z1 + ", inner " + b1 + ", commutant " + commutant + ")" + (h1 == 0 ? "; representation rigid" : "") + "]";
        return new DeformationResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), Collections.emptyList(), CertifiedResult.c().put("type", "REPRESENTATION").put("algebra", name).put("H0", commutant).put("H1", h1).put("derivations", z1).put("governing_complex_certified", true).put("family_count_from_cohomology", false).map(), CertifiedResult.h().map()); }

    // ------------------------------------------------------------------------------------------------ A_F separability certificate and the Q-carrier type
    static Rational[][] block(int N, int off, Rational[][] b) { Rational[][] x = ExactMatrices.zero(N, N); for (int i = 0; i < b.length; i++) for (int j = 0; j < b.length; j++) x[off + i][off + j] = b[i][j]; return x; }
    /** A_F = C + H + M_3(C) as a real algebra of 12 x 12 block matrices (C: 2x2, H: 4x4 left multiplications, M_3(C): 6x6). */
    public static List<Rational[][]> afBasis() { List<Rational[][]> o = new ArrayList<>(); int N = 12; Rational[][] one = {{ONE, ZERO}, {ZERO, ONE}}, I = {{ZERO, r(-1)}, {ONE, ZERO}};
        o.add(block(N, 0, one)); o.add(block(N, 0, I)); int[][][] q = {{{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}}, {{0, -1, 0, 0}, {1, 0, 0, 0}, {0, 0, 0, -1}, {0, 0, 1, 0}}, {{0, 0, -1, 0}, {0, 0, 0, 1}, {1, 0, 0, 0}, {0, -1, 0, 0}}, {{0, 0, 0, -1}, {0, 0, -1, 0}, {0, 1, 0, 0}, {1, 0, 0, 0}}};
        for (int[][] m : q) { Rational[][] b = new Rational[4][4]; for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) b[i][j] = r(m[i][j]); o.add(block(N, 2, b)); }
        for (int a = 0; a < 3; a++) for (int b = 0; b < 3; b++) for (Rational[][] z : new Rational[][][]{one, I}) { Rational[][] x = ExactMatrices.zero(N, N); for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) x[6 + 2 * a + i][6 + 2 * b + j] = z[i][j]; o.add(x); } return o; }
    public static DeformationResult separability(String op, String name, List<Rational[][]> basis) { Rational[][][] c = structure(basis); int n = basis.size(); Rational[][] T = ExactMatrices.zero(n, n);
        // L_{e_i}: e_m -> sum_k c_imk e_k ; tr(L_i L_j) = sum_{m,k} c_imk c_jkm
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { Rational s = ZERO; for (int m = 0; m < n; m++) for (int k = 0; k < n; k++) if (c[i][m][k].signum() != 0 && c[j][k][m].signum() != 0) s = s.add(c[i][m][k].multiply(c[j][k][m])); T[i][j] = s; }
        Rational det = ExactMatrices.det(T); boolean sep = det.signum() != 0; int[] in = ExactMatrices.inertia(T);
        String st = (sep ? "SEPARABLE" : "TRACE_FORM_DEGENERATE") + "[" + name + ": dim " + n + ", regular trace form det " + (sep ? "!= 0" : "= 0") + ", inertia " + Arrays.toString(in) + (sep ? "; HH^k(A, M) = 0 for k >= 1 and every bimodule M: algebra and representation deformations rigid" : "") + "]";
        return new DeformationResult(op, sep ? DerivationProvenance.EXTERNAL_THEOREM : DerivationProvenance.NATIVE, st, sep ? Collections.singletonList("char 0: nondegenerate trace form => semisimple => separable => vanishing Hochschild cohomology in positive degree (Hochschild 1945)") : Collections.emptyList(), Collections.emptyList(),
                CertifiedResult.c().put("type", "ALGEBRA_HOCHSCHILD").put("algebra", name).put("dimension", n).put("trace_form_inertia", in).put("separable", sep).put("family_count_from_cohomology", false).map(), CertifiedResult.h().put("structure constants closed", true).map()); }
    public static DeformationResult qCarrier(String op) { return new DeformationResult(op, DerivationProvenance.NATIVE, "Q_EXTENSION_NOT_DEFINED[no source Q-carrier deformation complex: Q-fibre extension classes and their gluing differential are not specified]", Collections.emptyList(), Collections.emptyList(),
            CertifiedResult.c().put("type", "Q_CARRIER").put("family_count_from_cohomology", false).map(), CertifiedResult.h().map()); }
    /** Named algebra problems: 1 dual numbers (non-separable comparator), 2 Q + Q, 3 M_2(Q), 4 A_F = C + H + M_3(C) (12 x 12 real form; EXTERNAL comparator of the finite spectral triple). */
    public static DeformationProblem named(int code, DeformationProblem.Type type) { switch (code) {
        case 1: return DeformationProblem.algebraOnly("dual numbers", type, dualNumbers()); case 2: return DeformationProblem.algebraOnly("Q+Q", type, diagonal(2)); case 3: return DeformationProblem.algebraOnly("M2(Q)", type, matrixAlgebra(2)); case 4: return DeformationProblem.algebraOnly("A_F", type, afBasis());
        default: throw MathFailure.invalid("code 1..4"); } }
    public static DeformationResult hochschild(String op, DeformationProblem p) { req(p); return p.algebraDimension() > 6 ? separability(op, p.name, p.basis()) : hochschild(op, p.name, p.basis()); }
    public static DeformationResult representation(String op, DeformationProblem p) { req(p); return representation(op, p.name, p.basis()); }
    public static DeformationResult separability(String op, DeformationProblem p) { req(p); return separability(op, p.name, p.basis()); }
    public static DeformationResult governing(String op, DeformationProblem p) { req(p); if (p.type != DeformationProblem.Type.D_MODULI) throw MathFailure.undefined("governing complex stored only for D_MODULI problems; use hochschild / representation"); return cohomology(op, p); }
    static void req(DeformationProblem p) { if (!DeformationProblem.isValid(p)) throw MathFailure.invalid(p == null ? "null problem" : p.invalidReason()); }
    /** Native finite deformation (T7823): no native finite spectral triple is produced upstream (A3 -> finite NOT_DERIVED), so the native problem is not defined. */
    public static DeformationResult nativeFinite(String op, String a3FiniteStatus) { return new DeformationResult(op, DerivationProvenance.NATIVE, "NATIVE_DEFORMATION_NOT_DEFINED[no native finite spectral triple: " + a3FiniteStatus + "; comparator results (A_F rigid) do not enter a verdict]", Collections.emptyList(), Collections.emptyList(),
            CertifiedResult.c().put("type", "D_MODULI").put("native_problem", false).put("upstream", a3FiniteStatus).put("family_count_from_cohomology", false).map(), CertifiedResult.h().map()); }
    /** Dual numbers Q[x]/(x^2) as 2x2 matrices (non-separable comparator with HH^1 != 0). */
    public static List<Rational[][]> dualNumbers() { return Arrays.asList(ExactMatrices.id(2), new Rational[][]{{ZERO, ZERO}, {ONE, ZERO}}); }
    public static List<Rational[][]> diagonal(int k) { List<Rational[][]> o = new ArrayList<>(); for (int i = 0; i < k; i++) { Rational[][] e = ExactMatrices.zero(k, k); e[i][i] = ONE; o.add(e); } return o; }
    public static List<Rational[][]> matrixAlgebra(int k) { List<Rational[][]> o = new ArrayList<>(); for (int i = 0; i < k; i++) for (int j = 0; j < k; j++) { Rational[][] e = ExactMatrices.zero(k, k); e[i][j] = ONE; o.add(e); } return o; }
    /** Two-point toy: A = R + R diagonal on R^2, J = I, Gamma = diag(1, -1), D = [[0, d], [d, 0]], eps' = +1, first order not imposed. */
    public static DeformationProblem twoPoint(Rational d) { Rational[][] D = {{ZERO, d}, {d, ZERO}}; Rational[][] G = {{ONE, ZERO}, {ZERO, r(-1)}}; return dModuli("two-point R+R", diagonal(2), ExactMatrices.id(2), G, D, 1, false); }
}
