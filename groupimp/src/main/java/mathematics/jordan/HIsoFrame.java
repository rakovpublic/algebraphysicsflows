package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

/**
 * Concrete builder (Session 95, T7283-T7285 extension of CliffordSpinorModuleAlgebra / ExceptionalJordanPairAlgebra): a frame u_1..u_n in L = C^5 over Q(i), given as a rational matrix with
 * rows [Re u_j (5), Im u_j (5)], and the star Peirce data. The H-ISO test and the E_C splitting stabiliser are computed from the frame itself; joint Peirce data from the star itself.
 */
public final class HIsoFrame {
    private HIsoFrame() {}
    static final int N = 5;
    static List<RationalComplex[]> frame(RationalMatrix m) { if (m.columns() != 2 * N || m.rows() < 1 || m.rows() > N) throw MathFailure.invalid("frame rows must be [Re u (5), Im u (5)], 1..5 rows");
        List<RationalComplex[]> o = new ArrayList<>(); for (int r = 0; r < m.rows(); r++) { RationalComplex[] u = new RationalComplex[N]; for (int a = 0; a < N; a++) u[a] = new RationalComplex(m.get(r, a), m.get(r, N + a)); o.add(u); } return o; }
    /** H-ISO test: the frame is h-orthonormal and totally real (omega = Im h vanishes on it), i.e. spans an isotropic real subspace isometric to R^n. */
    public static Boolean hIsoTest(RationalMatrix m) { return Session95Tannakian.totallyRealOrthonormal(frame(m)); }
    /** E_C splitting: dim of the u(5) ∩ su(5) stabiliser of E_C = span_C(frame) (commutes with the projector onto E_C); undefined unless the frame passes the H-ISO test. */
    public static BigInteger ecSplitting(RationalMatrix m) { List<RationalComplex[]> f = frame(m); if (!Session95Tannakian.totallyRealOrthonormal(f)) throw MathFailure.undefined("frame fails the H-ISO test: no E_C splitting");
        RationalComplex[][] P = Session95Tannakian.proj(f); List<Session95Tannakian.Con> cs = new ArrayList<>(Arrays.asList(Session95Tannakian.hCon(), Session95Tannakian.epsCon())); cs.add(X -> Session95Tannakian.flat(Qi.commutator(X, P)));
        return BigInteger.valueOf(2L * N * N - Session95Tannakian.conRank(cs)); }
    /** Joint Peirce data of a native star in the alternating Jordan pair Lambda^2 C^5: [dim joint V2 span, dim joint V0 intersection, #pairs p_j in V2 + V1 (p_i), #pairs p_j in V2 + V0 (p_i)]. */
    public static RationalVector starJointPeirce(BigInteger star) { Session84Base.Star s = Session94A3.byIdx(star.intValueExact()); List<Session86Base.Sp> L = Session94A3.labels(s); List<RationalComplex[]> P = Session95Invariants.pl(s); int k = L.size();
        List<Session86Base.Sp[]> pe = new ArrayList<>(); for (Session86Base.Sp l : L) pe.add(Session95Invariants.peirce(l)); List<RationalComplex[]> v2 = new ArrayList<>(); for (Session86Base.Sp[] x : pe) v2.addAll(x[2].vecs());
        int j2 = Session86Base.span(10, v2).dim(); Session86Base.Sp j0 = pe.get(0)[0]; for (Session86Base.Sp[] x : pe) j0 = Session86Base.cap(j0, x[0]); int c21 = 0, c20 = 0;
        for (int i = 0; i < k; i++) for (int j = 0; j < k; j++) { if (Session95Invariants.in(Session86Base.sum(pe.get(i)[2], pe.get(i)[1]), P.get(j))) c21++; if (Session95Invariants.in(Session86Base.sum(pe.get(i)[2], pe.get(i)[0]), P.get(j))) c20++; }
        return new RationalVector(Rational.of(j2), Rational.of(j0.dim()), Rational.of(c21), Rational.of(c20)); }
}
