package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.CompactificationRankTheory;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 98 / section 3.7 (T7741-T7760): EquivariantBifurcationAlgebra. Carrier: {@link EquivariantOperatorFamily} - a polynomial family L(lambda) = sum lambda^k L_k of exact
 * operators between two finite-group representations, with an optional Gram matrix of declared provenance; the predicate checks equivariance of every coefficient, representation
 * homomorphism laws and Gram symmetry/positivity. Operations call {@link EquivariantBifurcationTheory}: spectral data, isotypic and isotropy decompositions, signed spectral flow,
 * Morse index, crossing classification, Lyapunov-Schmidt reduction / equivariant branching (declared equation families), persistence.
 */
public final class EquivariantBifurcationAlgebra extends ConcreteAlgebra<EquivariantOperatorFamily> {
    public EquivariantBifurcationAlgebra(ConcreteMathematics m) {
        super(carrier("EquivariantBifurcation(Q)", EquivariantOperatorFamily.class, "Polynomial family L(lambda) of exact G-equivariant operators between finite-group representations with an optional Gram matrix of declared provenance", EquivariantOperatorFamily::isValid), m.unit);
        CCDRFinitePathSession98Operations.Carriers c = m.ccdrFinitePaths.session98;
        unary("symmetric-standard-family", m.naturals.algebra(), algebra(), true, n -> BifurcationExamples.symmetricStandard(n.intValueExact()));
        unary("kasner-circle-tidal-family", m.finiteVectors.algebra(), algebra(), true, v -> { if (v.dimension() != 0) throw MathFailure.invalid("argument []"); return CompactificationRankTheory.kasnerCircleTidal(); });
        unary("operator-family", m.finiteVectors.algebra(), algebra(), true, EquivariantBifurcationAlgebra::decode);
        binary("spectral-decomposition", algebra(), m.rationals.algebra(), c.spectral, true, (f, l) -> { if (!f.endomorphism()) throw MathFailure.undefined("spectral data need an endomorphism family"); return EquivariantBifurcationTheory.spectral("spectral-decomposition", f.at(l), f.gram(), f.gramProvenance); });
        unary("isotypic-decomposition", algebra(), c.isotypic, true, f -> EquivariantBifurcationTheory.isotypic("isotypic-decomposition", f.group, reps(f), null));
        unary("isotropy-lattice", algebra(), c.isotropy, true, f -> EquivariantBifurcationTheory.isotropy("isotropy-lattice", f.group, reps(f), null));
        binary("spectral-flow", algebra(), m.finiteVectors.algebra(), c.flow, true, (f, v) -> { Rational[] x = rats(v, 2, "[a, b]"); return EquivariantBifurcationTheory.spectralFlow("spectral-flow", f, x[0], x[1]); });
        binary("morse-index", algebra(), m.finiteVectors.algebra(), c.morse, true, (f, v) -> { Rational[] x = rats(v, 3, "[lambda, forward 0/1, convention 0 GENERATOR / 1 HESSIAN]"); return EquivariantBifurcationTheory.morse("morse-index", f, x[0], bit(x[1]), bit(x[2]) ? "HESSIAN" : "GENERATOR"); });
        binary("crossing-classify", algebra(), m.rationals.algebra(), c.crossing, true, (f, l) -> EquivariantBifurcationTheory.classifyCrossing("crossing-classify", f, l));
        binary("persistence", algebra(), m.finiteVectors.algebra(), c.persistence, true, (f, v) -> { Rational[] x = rats(v, 3, "[lambda, lo, hi]"); return EquivariantBifurcationTheory.persistence("persistence", f, x[0], x[1], x[2]); });
        unary("linear-only-branching", algebra(), c.bifurcation, true, f -> EquivariantBifurcationTheory.linearOnly("linear-only-branching", f, "no declared nonlinear equation family for this operator family", false));
        unary("symmetric-standard-branching", m.naturals.algebra(), c.bifurcation, true, n -> EquivariantBifurcationTheory.branching("symmetric-standard-branching", BifurcationExamples.symmetricStandardEquation(n.intValueExact())));
        binary("symmetric-standard-lyapunov-schmidt", m.naturals.algebra(), m.naturals.algebra(), c.bifurcation, true, (n, o) -> EquivariantBifurcationTheory.lyapunovSchmidt("symmetric-standard-lyapunov-schmidt", BifurcationExamples.symmetricStandardEquation(n.intValueExact()), o.intValueExact()));
        unary("symmetric-standard-admissibility", m.naturals.algebra(), c.bifurcation, true, n -> EquivariantBifurcationTheory.admissibility("symmetric-standard-admissibility", BifurcationExamples.symmetricStandardEquation(n.intValueExact())));
        law("Every coefficient L_k intertwines the declared representations (rho_W(g) L_k = L_k rho_V(g)); the domain predicate rejects non-equivariant families.");
        law("spectral-flow is the signed count of eigenvalue crossings of a self-adjoint family (declared Gram matrix) on [a, b]; it equals the change of the positive inertia between regular endpoints.");
        law("morse-index records its sign convention (GENERATOR: unstable eigenvalues > 0; HESSIAN: negative eigenvalues) and the time orientation; both orientations are reported by the CCDR layer.");
        law("isotypic-decomposition uses exact character projectors over Q; isotropy-lattice lists all subgroups with fixed-space dimensions, axial subgroups (dim Fix = 1) and the monotonicity of Fix under inclusion.");
        law("Lyapunov-Schmidt reduction and branching apply to declared polynomial equation families only; a family without a native nonlinear equation gives a linear-only result, never a branch.");
    }
    static List<Rational[][]> reps(EquivariantOperatorFamily f) { List<Rational[][]> o = new ArrayList<>(); for (int g = 0; g < f.group.order; g++) o.add(f.rhoV(g)); return o; }
    static boolean bit(Rational q) { if (!q.equals(Rational.ZERO) && !q.equals(Rational.ONE)) throw MathFailure.invalid("flag 0/1 expected"); return q.equals(Rational.ONE); }
    static Rational[] rats(RationalVector v, int n, String what) { if (v.dimension() != n) throw MathFailure.invalid("argument " + what); Rational[] o = new Rational[n]; for (int i = 0; i < n; i++) o[i] = v.get(i); return o; }
    static int whole(Rational q) { if (!q.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("integer entry expected"); return q.numerator().intValueExact(); }
    /** [n, g, permutation generators (g x n, 0-based), k, coefficients L_0..L_(k-1) (k x n x n row-major)]; Gram = identity (DECLARED). */
    static EquivariantOperatorFamily decode(RationalVector v) { int p = 0; int n = whole(v.get(p++)), g = whole(v.get(p++)); if (n < 1 || n > 8 || g < 0 || g > 4) throw MathFailure.invalid("1 <= n <= 8, 0 <= g <= 4");
        List<int[]> gens = new ArrayList<>(); for (int i = 0; i < g; i++) { int[] x = new int[n]; for (int j = 0; j < n; j++) x[j] = whole(v.get(p++)); gens.add(x); } int k = whole(v.get(p++)); if (k < 1 || k > 4 || v.dimension() != p + k * n * n) throw MathFailure.invalid("argument [n, g, gens, k, L_0..L_(k-1)]");
        List<Rational[][]> L = new ArrayList<>(); for (int t = 0; t < k; t++) { Rational[][] M = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) M[i][j] = v.get(p++); L.add(M); }
        FiniteGroup G = FiniteGroup.ofPermutations(n, gens, FiniteGroup.MAX_ORDER); EquivariantOperatorFamily f = EquivariantOperatorFamily.permutation("declared family", G, L, ExactMatrices.id(n), "DECLARED"); if (!EquivariantOperatorFamily.isValid(f)) throw MathFailure.invalid(f.invalidReason()); return f; }
}
