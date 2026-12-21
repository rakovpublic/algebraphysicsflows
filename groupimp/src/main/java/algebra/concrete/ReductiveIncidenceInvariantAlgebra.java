package algebra.concrete;

import mathematics.jordan.IncidenceInvariantRing;
import java.math.BigInteger;
import mathematics.jordan.SubspaceConfigurationStability;
import mathematics.core.MathFailure;

/**
 * Session 95 / T7251-T7271: ReductiveIncidenceInvariantAlgebra. Carrier: {@link IncidenceInvariantRing}, the polynomial ring on k copies of Lambda^2 C^5 with the diagonal SL5 action, a native
 * ideal and optionally a native star point. Every operation is computed by the concrete builder from the carrier and its argument; polynomials are typed Poly(Q) elements.
 */
public final class ReductiveIncidenceInvariantAlgebra extends ConcreteAlgebra<IncidenceInvariantRing> {
    public ReductiveIncidenceInvariantAlgebra(ConcreteMathematics m) {
        super(carrier("ReductiveIncidenceInvariant(Q)",IncidenceInvariantRing.class,"Polynomial ring Q[p^(1..k)] on k copies of Lambda^2 C^5 with the diagonal SL5 action, a native ideal (none, Pluecker, meet, equal, pairwise meeting) and optionally a native star point (Pluecker coordinates of its labels)",IncidenceInvariantRing::valid),m.unit);
        unary("plucker-ring",m.naturals.algebra(),algebra(),true,IncidenceInvariantRing::plucker);
        unary("incidence-ring",m.naturals.algebra(),algebra(),true,IncidenceInvariantRing::incidence);
        unary("star",m.naturals.algebra(),algebra(),true,IncidenceInvariantRing::ofStar);
        unary("copies",algebra(),m.naturals.algebra(),false,r->BigInteger.valueOf(r.copies));
        unary("plucker-ideal",algebra(),m.naturals.algebra(),false,IncidenceInvariantRing::generators);
        unary("groebner-basis",algebra(),m.finiteVectors.algebra(),true,IncidenceInvariantRing::groebnerBasis);
        unary("hilbert-series",algebra(),m.finiteVectors.algebra(),true,IncidenceInvariantRing::hilbertSeries);
        binary("hilbert-function",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,IncidenceInvariantRing::hilbertFunction);
        binary("normal-form",algebra(),m.multivariatePolynomials.algebra(),m.multivariatePolynomials.algebra(),true,IncidenceInvariantRing::normalForm);
        binary("ideal-member",algebra(),m.multivariatePolynomials.algebra(),m.booleans.algebra(),true,IncidenceInvariantRing::idealMember);
        binary("decomposable",algebra(),m.naturals.algebra(),m.booleans.algebra(),true,IncidenceInvariantRing::decomposable);
        binary("incidence-covariant",algebra(),m.finiteVectors.algebra(),m.booleans.algebra(),true,IncidenceInvariantRing::incidenceCovariant);
        binary("character-decomposition",algebra(),m.finiteVectors.algebra(),m.rectangularMatrices.algebra(),true,IncidenceInvariantRing::characterDecomposition);
        binary("invariant-dimension",algebra(),m.finiteVectors.algebra(),m.naturals.algebra(),true,IncidenceInvariantRing::invariantDimension);
        binary("molien-weyl",algebra(),m.finiteVectors.algebra(),m.naturals.algebra(),true,IncidenceInvariantRing::molienWeyl);
        unary("bracket-invariants",algebra(),m.naturals.algebra(),true,IncidenceInvariantRing::bracketInvariants);
        unary("one-ps-weights",algebra(),m.finiteVectors.algebra(),true,IncidenceInvariantRing::onePsWeights);
        unary("nullcone-certificate",algebra(),m.booleans.algebra(),true,IncidenceInvariantRing::nullconeCertificate);
        unary("hesselink-stratum",algebra(),m.rationals.algebra(),true,IncidenceInvariantRing::hesselinkStratum);
        unary("trace-invariants",algebra(),m.finiteVectors.algebra(),true,IncidenceInvariantRing::traceInvariants);
        unary("orbit-closure",algebra(),m.finiteVectors.algebra(),true,IncidenceInvariantRing::orbitClosure);
        unary("stabiliser",algebra(),m.naturals.algebra(),true,IncidenceInvariantRing::stabiliser);
        unary("descent-ideal",algebra(),m.finiteVectors.algebra(),true,IncidenceInvariantRing::descentIdeal);
        CCDRFinitePathSession97Operations.Carriers s97=m.ccdrFinitePaths.session97;
        unary("a3-mumford-certificate",algebra(),s97.mumford,true,r->SubspaceConfigurationStability.mumford(starOf(r)));
        unary("a3-hn-filtration",algebra(),s97.hn,true,r->SubspaceConfigurationStability.hn(starOf(r)));
        unary("kempf-certification-scope",algebra(),m.ccdrFinitePaths.session98.extension,true,r->mathematics.jordan.AlgebraExtensionScopes.kempfScope(starOf(r)));
        law("Session 98: kempf-certification-scope records the SL(5) Kempf/Hesselink certification scope of a star point (Mumford decided, direct Kempf weights, model equivalence open).");
        law("Session 97: a3-mumford-certificate decides Mumford's subspace criterion for SL5 on Gr(2,5)^k with O(1,...,1) exactly (D(d) = max sum dim(N_i cap U)); instability carries a rational destabilising subspace checked by Hilbert-Mumford weights.");
        law("Session 97: a3-hn-filtration is the incidence-polygon (HN) filtration with direct Kempf weights (slope - 2k/5); the Kempf = HN quiver correspondence is EXTERNAL_COMPARATOR_ONLY.");
        law("Groebner bases are reduced grevlex bases computed by Buchberger with criteria 1 and 2 under explicit budgets; an exceeded budget is BLOCKED_WITH_EXACT_REASON, never a value.");
        law("normal-form(R, f) is the remainder of f modulo the reduced basis of R; ideal-member(R, f) holds iff it is zero.");
        law("character-decomposition and invariant-dimension decompose the GL5 character of the multidegree component of the free ring (total degree at most 6) into SL5 irreducibles.");
        law("Point operations (decomposable, incidence-covariant, brackets, nullcone, Hesselink, traces, closures, stabiliser) are undefined on rings without a star point; nullcone data are torus-level (standard and flag-adapted torus).");
        law("molien-weyl is NOT_RUN: Molien-Weyl residue integration is not implemented; the character route is the implemented invariant count.");
            CCDRFinitePathSession99Operations.extendReductive(this, m); // Session 99 section 6.5 extension
    }
    static int starOf(IncidenceInvariantRing r) { if(r.star<0) throw MathFailure.undefined("Mumford/HN need a ring with a native star point (build it with star)"); return r.star; }
}
