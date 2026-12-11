package algebra.concrete;
import mathematics.linear.*;
import java.math.BigInteger;
import algebra.imp.Algebra;

/** Finite real operator, special Jordan, projection K0 and finite spectral foundations. */
public final class RationalOperatorAlgebra extends ConcreteAlgebra<RationalOperator> {
    public final Algebra<FiniteRealSpectralTriple> triples=carrier("FiniteRealSpectralTriple",FiniteRealSpectralTriple.class,"Supplied bounded finite real spectral geometry",a->true);
    public RationalOperatorAlgebra(ConcreteMathematics m) {
        super(carrier("Operator(Q)",RationalOperator.class,"Rational matrices in finite real operator algebras",a->true),m.unit);
        closed("add",true,RationalOperator::add); closed("compose",true,RationalOperator::multiply);
        closed("commutator",true,RationalOperator::commutator); closed("jordan",true,RationalOperator::jordan);
        unary("adjoint",algebra(),algebra(),false,RationalOperator::adjoint);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,RationalOperator::scale);
        unary("matrix",algebra(),m.rectangularMatrices.algebra(),false,RationalOperator::matrix);
        unary("from-matrix",m.rectangularMatrices.algebra(),algebra(),true,RationalOperator::new);
        unary("is-self-adjoint",algebra(),m.booleans.algebra(),false,RationalOperator::selfAdjoint);
        unary("is-normal",algebra(),m.booleans.algebra(),false,RationalOperator::normal);
        unary("is-unitary",algebra(),m.booleans.algebra(),false,RationalOperator::unitary);
        unary("is-projection",algebra(),m.booleans.algebra(),false,RationalOperator::projection);
        unary("is-positive",algebra(),m.booleans.algebra(),false,RationalOperator::positive);
        unary("is-density",algebra(),m.booleans.algebra(),false,RationalOperator::density);
        unary("is-pure-density",algebra(),m.booleans.algebra(),false,RationalOperator::pureDensity);
        unary("norm-squared",algebra(),m.rationals.algebra(),true,RationalOperator::normSquared);
        unary("projection-K0-rank",algebra(),m.rationals.algebra(),true,RationalOperator::projectionRank);
        binary("expectation",algebra(),algebra(),m.rationals.algebra(),true,RationalOperator::expectation);
        binary("functional-calculus",algebra(),m.polynomials.algebra(),algebra(),true,RationalOperator::functionalCalculus);
        unaryFlat("commutant-basis",algebra(),algebra(),true,RationalOperator::commutantBasis);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,RationalOperator::equals);
        unary("two-point-triple",m.rationals.algebra(),triples,false,FiniteRealSpectralTriple::twoPoint);
        unary("dirac",triples,algebra(),false,FiniteRealSpectralTriple::dirac);
        unary("grading",triples,algebra(),true,FiniteRealSpectralTriple::grading);
        unaryFlat("represented-generators",triples,algebra(),false,FiniteRealSpectralTriple::generators);
        unaryFlat("dirac-commutators",triples,algebra(),false,FiniteRealSpectralTriple::commutators);
        unary("two-point-distance",triples,m.rationals.algebra(),true,FiniteRealSpectralTriple::twoPointDistance);
        binary("real-J-first-order",triples,algebra(),m.booleans.algebra(),true,FiniteRealSpectralTriple::firstOrderForRealJ);
        law("Matrices are rational entries inside M_n(R), standard Euclidean adjoint, 1<=n<=8; Q is not norm-complete.");
        law("Positivity checks all principal minors exactly. Norm squared is partial: requires a rational spectrum of A^T A.");
        law("A o B=(AB+BA)/2 is the special matrix Jordan product. Projection rank is the K0 coordinate of M_n(C) after complexification, not general K-theory/KK.");
        law("Finite real triples validate self-adjoint D and supplied even grading. Real J checks are equations on real matrices, not a general antiunitary/KO real structure.");
    }
}
