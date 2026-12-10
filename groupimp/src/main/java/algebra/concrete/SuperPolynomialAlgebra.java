package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.math.BigInteger;
import static algebra.concrete.Campaign32Inputs.*;

/** C1/C4/D3: free graded-commutative superpolynomials (Z-degree plus Z/2 parity, Koszul signs), superderivatives, Berezin integral, linear supercharts and BV calculus. */
public final class SuperPolynomialAlgebra extends ConcreteAlgebra<SuperPolynomial> {
    public SuperPolynomialAlgebra(ConcreteMathematics m) {
        super(carrier("SuperPoly(Q)",SuperPolynomial.class,"Element of the free graded-commutative algebra on <=24 typed generators over Q",a->true),m.unit);
        closed("add",true,SuperPolynomial::add); closed("subtract",true,SuperPolynomial::subtract); closed("multiply",true,SuperPolynomial::multiply);
        closed("supercommutator",true,SuperPolynomial::supercommutator); closed("antibracket",true,SuperPolynomial::antibracket);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,SuperPolynomial::scale);
        unary("from-signature",m.rectangularMatrices.algebra(),algebra(),true,s->SuperPolynomial.one(SuperPolynomial.Signature.fromMatrix(s)));
        unary("signature",algebra(),m.rectangularMatrices.algebra(),false,x->x.signature().toMatrix());
        binary("generator",algebra(),m.naturals.algebra(),algebra(),true,(x,n)->SuperPolynomial.generator(x.signature(),index(n,SuperPolynomial.MAX_VARIABLES-1)));
        binary("left-derivative",algebra(),m.naturals.algebra(),algebra(),true,(x,n)->x.leftDerivative(index(n,SuperPolynomial.MAX_VARIABLES-1)));
        binary("right-derivative",algebra(),m.naturals.algebra(),algebra(),true,(x,n)->x.rightDerivative(index(n,SuperPolynomial.MAX_VARIABLES-1)));
        unary("berezin-integral",algebra(),algebra(),false,SuperPolynomial::berezin);
        unary("body",algebra(),algebra(),false,SuperPolynomial::body);
        unary("constant-term",algebra(),m.rationals.algebra(),false,SuperPolynomial::constantTerm);
        unary("degree",algebra(),m.integers.algebra(),true,x->BigInteger.valueOf(x.degree()));
        unary("weight",algebra(),m.naturals.algebra(),true,x->BigInteger.valueOf(x.weight()));
        unary("total-parity",algebra(),m.naturals.algebra(),true,x->BigInteger.valueOf(x.totalParity()));
        unary("is-homogeneous",algebra(),m.booleans.algebra(),false,SuperPolynomial::isHomogeneous);
        unary("bv-laplacian",algebra(),algebra(),true,SuperPolynomial::bvLaplacian);
        unary("classical-master-equation",algebra(),m.booleans.algebra(),true,x->x.antibracket(x).isZero());
        binary("quantum-master-defect",algebra(),m.rationals.algebra(),algebra(),true,SuperPolynomial::quantumMasterDefect);
        closed("canonical-transform",true,SuperPolynomial::canonicalTransform);
        closed("gauge-fix",true,SuperPolynomial::gaugeFix);
        binary("linear-superchart-pullback",algebra(),m.rectangularMatrices.algebra(),algebra(),true,SuperPolynomial::linearChange);
        binary("berezinian",algebra(),m.rectangularMatrices.algebra(),m.rationals.algebra(),true,SuperPolynomial::berezinian);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,SuperPolynomial::equals);
        law("Generators carry (Z-degree, intrinsic Z/2 parity, weight>=1, conjugate); total parity=degree+parity mod 2 (Bernstein convention) governs every Koszul sign, shared by SemiFreeDGA, CE and BV.");
        law("Antibracket (F,G)=sum d_rF/dphi^A d_lG/dphi*_A - d_rF/dphi*_A d_lG/dphi^A; Delta=sum (-1)^{|phi^A|} d_l/dphi^A d_l/dphi*_A; Delta^2=0 and the BV Leibniz rule are machine tested. quantum-master-defect is (1/2)(S,S)+hbar Delta S.");
        law("canonical-transform is exp(ad_Psi) for odd Psi, exact only when ad_Psi is nilpotent on F (else resource failure). Supercharts are linear (block-diagonal) changes; berezinian=det(A)/det(D). Finite-dimensional/formal BV only; no regularized path integral.");
    }
}
