package mathematics.linear;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.io.Serializable;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Carrier of SpectralTripleDeformationAlgebra (Session 98, section 3.8, T7811): a finite real spectral-triple datum (A, H, D, J, Gamma) with A given by a real basis of matrices on H = Q^N,
 * a deformation type and an explicit governing cochain complex C^0 -d0-> C^1 -d1-> C^2 (exact matrices). The domain predicate checks: A closed under products and unital, order zero
 * [a, J b J^-1] = 0, D symmetric with J D = eps' D J, D Gamma = -Gamma D (if graded), optional first order, and d1 d0 = 0. D-, representation-, algebra- and Q-carrier deformations are separate types.
 */
public final class DeformationProblem implements Serializable {
    private static final long serialVersionUID = 1L;
    public enum Type { D_MODULI, REPRESENTATION, ALGEBRA_HOCHSCHILD, Q_CARRIER }
    public final String name; public final Type type; final List<Rational[][]> basis; final Rational[][] J, gamma, D; public final int epsPrime; public final boolean firstOrder; final Rational[][] d0, d1; public final int c0, c1, c2; final List<Rational[][]> c1Basis;
    private final String invalid;
    DeformationProblem(String name, Type type, List<Rational[][]> basis, Rational[][] J, Rational[][] gamma, Rational[][] D, int epsPrime, boolean firstOrder, Rational[][] d0, Rational[][] d1, int c0, int c1, int c2, List<Rational[][]> c1Basis) {
        this.name = name; this.type = type; this.basis = EquivariantOperatorFamily.copyAll(basis); this.J = J == null ? null : ExactMatrices.copy(J); this.gamma = gamma == null ? null : ExactMatrices.copy(gamma); this.D = D == null ? null : ExactMatrices.copy(D); this.epsPrime = epsPrime; this.firstOrder = firstOrder;
        this.d0 = d0; this.d1 = d1; this.c0 = c0; this.c1 = c1; this.c2 = c2; this.c1Basis = c1Basis == null ? Collections.emptyList() : EquivariantOperatorFamily.copyAll(c1Basis); invalid = check(); }
    /** Algebra-only problem (type REPRESENTATION or ALGEBRA_HOCHSCHILD): the governing complex is computed by the operation (Hochschild / H^1(A, End H)), not stored. */
    public static DeformationProblem algebraOnly(String name, Type type, List<Rational[][]> basis) { if (type != Type.REPRESENTATION && type != Type.ALGEBRA_HOCHSCHILD) throw MathFailure.invalid("algebra-only problems are REPRESENTATION or ALGEBRA_HOCHSCHILD");
        return new DeformationProblem(name, type, basis, null, null, null, 1, false, null, null, 0, 0, 0, null); }
    public int N() { return basis.get(0).length; } public int algebraDimension() { return basis.size(); }
    public List<Rational[][]> basis() { return basis; } public Rational[][] dirac() { return D == null ? null : ExactMatrices.copy(D); } public Rational[][] d0() { return d0; } public Rational[][] d1() { return d1; }
    static boolean inSpan(List<Rational[][]> b, Rational[][] x) { return SpectralTripleDeformationTheory.coords(b, x) != null; }
    private String check() { if (basis.isEmpty()) return "empty algebra basis"; int N = N(); for (Rational[][] a : basis) if (a.length != N || a[0].length != N) return "basis matrices must be N x N";
        if (!inSpan(basis, ExactMatrices.id(N))) return "algebra not unital in the representation"; for (Rational[][] a : basis) for (Rational[][] b : basis) if (!inSpan(basis, ExactMatrices.mul(a, b))) return "algebra not closed under products";
        if (J != null) { if (ExactMatrices.det(J).signum() == 0) return "J not invertible"; Rational[][] Ji = ExactMatrices.inverse(J); for (Rational[][] a : basis) for (Rational[][] b : basis) { Rational[][] bo = ExactMatrices.mul(ExactMatrices.mul(J, ExactMatrices.tr(b)), Ji); if (!ExactMatrices.isZero(SpectralTripleDeformationTheory.comm(a, bo))) return "order-zero condition fails"; } }
        if (D != null) { if (!ExactMatrices.symmetric(D)) return "D not symmetric"; if (J != null && !ExactMatrices.eq(ExactMatrices.mul(J, D), ExactMatrices.scale(Rational.of(epsPrime), ExactMatrices.mul(D, J)))) return "J D != eps' D J"; if (gamma != null && !ExactMatrices.isZero(ExactMatrices.add(ExactMatrices.mul(D, gamma), ExactMatrices.mul(gamma, D)))) return "D Gamma != -Gamma D";
            if (firstOrder && J != null) { Rational[][] Ji = ExactMatrices.inverse(J); for (Rational[][] a : basis) for (Rational[][] b : basis) { Rational[][] bo = ExactMatrices.mul(ExactMatrices.mul(J, ExactMatrices.tr(b)), Ji); if (!ExactMatrices.isZero(SpectralTripleDeformationTheory.comm(SpectralTripleDeformationTheory.comm(D, a), bo))) return "first-order condition fails"; } } }
        if (d0 != null && (d0.length != c1 || (c1 > 0 && d0[0].length != c0))) return "d0 dimension"; if (d1 != null && (d1.length != c2 || (c2 > 0 && d1[0].length != c1))) return "d1 dimension";
        if (d0 != null && d1 != null && c2 > 0 && c0 > 0 && c1 > 0 && !ExactMatrices.isZero(ExactMatrices.mul(d1, d0))) return "d1 d0 != 0"; return null; }
    public static boolean isValid(DeformationProblem p) { return p != null && p.invalid == null; }
    public String invalidReason() { return invalid; }
    public String hash() { StringBuilder b = new StringBuilder(name + "|" + type + "|" + epsPrime + "|" + firstOrder); for (Rational[][] a : basis) b.append(Arrays.deepToString(a)); b.append(Arrays.deepToString(J)).append(Arrays.deepToString(gamma)).append(Arrays.deepToString(D)).append(Arrays.deepToString(d0)).append(Arrays.deepToString(d1));
        try { byte[] d = MessageDigest.getInstance("SHA-256").digest(b.toString().getBytes(StandardCharsets.UTF_8)); StringBuilder o = new StringBuilder(); for (byte x : d) o.append(String.format("%02x", x)); return o.toString(); } catch (Exception e) { throw MathFailure.invalid(e.getMessage()); } }
}
