package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.jordan.ExceptionalLieAlgorithms;
import mathematics.jordan.ExceptionalLieData;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.math.BigInteger;

/**
 * Session 98 / section 3.9 (T7836-T7855): ExceptionalLieRepresentationAlgebra. Carrier: {@link ExceptionalLieData} - a finite-type Cartan matrix with symmetriser and positive roots, and
 * for E8 the S94 exact integral bracket (hash-checked). Operations: Jacobi certificate, Weyl dimension and Freudenthal multiplicities, fundamental weights by dimension, carrier
 * subalgebras and branchings, G_0 bounds and the bounded classification. Types are named from computed invariants only.
 */
public final class ExceptionalLieRepresentationAlgebra extends ConcreteAlgebra<ExceptionalLieData> {
    static final String[] TYPES = {"G2", "F4", "E8"};
    public ExceptionalLieRepresentationAlgebra(ConcreteMathematics m) {
        super(carrier("ExceptionalLieRepresentation(Q)", ExceptionalLieData.class, "Finite-type Cartan datum with positive roots (and the S94 integral E8 bracket, hash-checked)", ExceptionalLieData::isValid), m.unit);
        CCDRFinitePathSession98Operations.Carriers c = m.ccdrFinitePaths.session98;
        unary("exceptional-type", m.naturals.algebra(), algebra(), true, k -> { int i = k.intValueExact(); if (i < 0 || i > 2) throw MathFailure.invalid("type code 0 G2, 1 F4, 2 E8"); return ExceptionalLieData.of(TYPES[i]); });
        unary("lie-dimension", algebra(), m.naturals.algebra(), false, L -> BigInteger.valueOf(L.dimension()));
        unary("jacobi-certificate", algebra(), c.exceptional, true, L -> ExceptionalLieAlgorithms.jacobiCertificate("jacobi-certificate", L));
        binary("highest-weight-module", algebra(), m.finiteVectors.algebra(), c.exceptional, true, (L, v) -> ExceptionalLieAlgorithms.module("highest-weight-module", L, weight(L, v)));
        binary("weyl-dimension", algebra(), m.finiteVectors.algebra(), m.rationals.algebra(), true, (L, v) -> ExceptionalLieAlgorithms.weylDimension(L, weight(L, v)));
        binary("fundamental-of-dimension", algebra(), m.naturals.algebra(), m.finiteVectors.algebra(), true, (L, d) -> { java.util.List<Integer> o = ExceptionalLieAlgorithms.fundamentalOfDimension(L, d.intValueExact()); Rational[] x = new Rational[o.size()]; for (int i = 0; i < x.length; i++) x[i] = Rational.of(o.get(i)); return new RationalVector(x); });
        binary("carrier-subalgebra", algebra(), m.naturals.algebra(), c.embedding, true, (L, k) -> { e8(L); return ExceptionalLieAlgorithms.subalgebra("carrier-subalgebra", k.intValueExact()); });
        binary("carrier-branching", algebra(), m.naturals.algebra(), c.branching, true, (L, k) -> { e8(L); return ExceptionalLieAlgorithms.branching("carrier-branching", k.intValueExact()); });
        binary("carrier-classification", algebra(), m.naturals.algebra(), c.conjugacy, true, (L, k) -> { e8(L); return ExceptionalLieAlgorithms.classification("carrier-classification", k.intValueExact()); });
        law("jacobi-certificate checks antisymmetry on all ordered pairs and the Jacobi identity on all unordered basis triples of the integral E8 bracket; for G2/F4 no exact structure constants exist in the repository (NOT_IMPLEMENTED_RESOURCE_LIMIT).");
        law("highest-weight-module: Weyl dimension prod (lambda + rho, alpha)/(rho, alpha) equals the Freudenthal total; multiplicities are integral and constant on Weyl orbits (E8: 248 = 240 x 1 + 8; 3875 = 2160 x 1 + 240 x 7 + 35).");
        law("carrier-subalgebra / carrier-branching / carrier-classification are E8-only; types are read from (rank, #roots) per component; classification stays PARTIAL without an exhaustiveness proof.");
            CCDRFinitePathSession99Operations.extendExceptional(this, m); // Session 99 section 6.5 extension
    }
    static void e8(ExceptionalLieData L) { if (!"E8".equals(L.type)) throw MathFailure.undefined("carrier operations are defined for E8 only"); }
    static int[] weight(ExceptionalLieData L, RationalVector v) { if (v.dimension() != L.rank) throw MathFailure.invalid("highest weight needs " + L.rank + " fundamental coordinates"); int[] o = new int[L.rank]; for (int i = 0; i < o.length; i++) { Rational q = v.get(i); if (!q.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("integral weight"); o[i] = q.numerator().intValueExact(); } return o; }
}
