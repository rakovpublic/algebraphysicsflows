package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;

/**
 * Session 98 / section 3.8 (T7811-T7825): SpectralTripleDeformationAlgebra. Carrier: {@link DeformationProblem} - a finite real spectral-triple datum (A, H, D, J, Gamma) with its
 * deformation type (D-moduli, representation, algebra/Hochschild, Q-carrier) and, for D-moduli, the explicit governing complex; the predicate checks closure/unit, order zero, the
 * J / Gamma relations, optional first order and d1 d0 = 0. D-, representation-, algebra- and Q-carrier deformations are kept separate; cohomology never yields a family count.
 */
public final class SpectralTripleDeformationAlgebra extends ConcreteAlgebra<DeformationProblem> {
    public SpectralTripleDeformationAlgebra(ConcreteMathematics m) {
        super(carrier("SpectralTripleDeformation(Q)", DeformationProblem.class, "Finite real spectral-triple deformation problem (A, H, D, J, Gamma) with deformation type and governing complex", DeformationProblem::isValid), m.unit);
        CCDRFinitePathSession98Operations.Carriers c = m.ccdrFinitePaths.session98;
        unary("two-point-problem", m.rationals.algebra(), algebra(), true, d -> { if (d.signum() == 0) throw MathFailure.invalid("d != 0"); return SpectralTripleDeformationTheory.twoPoint(d); });
        unary("algebra-problem", m.naturals.algebra(), algebra(), true, k -> SpectralTripleDeformationTheory.named(k.intValueExact(), DeformationProblem.Type.ALGEBRA_HOCHSCHILD));
        unary("representation-problem", m.naturals.algebra(), algebra(), true, k -> SpectralTripleDeformationTheory.named(k.intValueExact(), DeformationProblem.Type.REPRESENTATION));
        unary("deformation-cohomology", algebra(), c.deformation, true, p -> SpectralTripleDeformationTheory.governing("deformation-cohomology", p));
        unary("hochschild-cohomology", algebra(), c.deformation, true, p -> { if (p.type != DeformationProblem.Type.ALGEBRA_HOCHSCHILD) throw MathFailure.undefined("Hochschild cohomology of an ALGEBRA_HOCHSCHILD problem"); return SpectralTripleDeformationTheory.hochschild("hochschild-cohomology", p); });
        unary("representation-deformation", algebra(), c.deformation, true, p -> { if (p.type != DeformationProblem.Type.REPRESENTATION) throw MathFailure.undefined("H^1(A, End H) of a REPRESENTATION problem"); return SpectralTripleDeformationTheory.representation("representation-deformation", p); });
        unary("separability-certificate", algebra(), c.deformation, true, p -> SpectralTripleDeformationTheory.separability("separability-certificate", p));
        unary("q-carrier-deformation", m.finiteVectors.algebra(), c.deformation, true, v -> { if (v.dimension() != 0) throw MathFailure.invalid("argument []"); return SpectralTripleDeformationTheory.qCarrier("q-carrier-deformation"); });
        law("deformation-cohomology: H^0 = ker d0, H^1 = ker d1 / im d0, H^2 = coker d1 of the governing complex (symmetric J/Gamma-compatible perturbations of D modulo the inner gauge action); H^1 is the local moduli dimension when H^2 = 0.");
        law("hochschild-cohomology: HH^1 = Der / Inn and HH^2 = Z^2 / B^2 by exact linear algebra for dim A <= 6; larger algebras use the trace-form separability certificate (char 0: nondegenerate trace form => separable => HH^k = 0, k >= 1).");
        law("representation-deformation: H^1(A, End H) = derivations A -> End H modulo inner ones; separable algebras have rigid representations.");
        law("q-carrier-deformation is Q_EXTENSION_NOT_DEFINED: the source supplies no Q-carrier deformation complex.");
        law("No deformation result is a family count (family_count_from_cohomology = false).");
            CCDRFinitePathSession99Operations.extendSpectralTriple(this, m); // Session 99 section 6.5 extension
    }
}
