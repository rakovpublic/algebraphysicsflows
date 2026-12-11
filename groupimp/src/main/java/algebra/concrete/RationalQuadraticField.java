package algebra.concrete;
import mathematics.numbers.*;
import mathematics.linear.RationalVector;
import mathematics.core.MathFailure;
import java.math.BigInteger;

public final class RationalQuadraticField extends ConcreteAlgebra<RationalQuadratic> {
    public RationalQuadraticField(ConcreteMathematics m) {
        super(carrier("QuadraticField(Q)",RationalQuadratic.class,"Exact squarefree quadratic field family",a->true),m.unit);
        closed("add",true,RationalQuadratic::add); closed("multiply",true,RationalQuadratic::multiply);
        unary("conjugate",algebra(),algebra(),false,RationalQuadratic::conjugate);
        unary("inverse",algebra(),algebra(),true,RationalQuadratic::inverse);
        unary("trace",algebra(),m.rationals.algebra(),false,RationalQuadratic::trace);
        unary("norm",algebra(),m.rationals.algebra(),false,RationalQuadratic::norm);
        unary("minimal-polynomial",algebra(),m.polynomials.algebra(),false,RationalQuadratic::minimalPolynomial);
        unary("to-rational",algebra(),m.rationals.algebra(),true,RationalQuadratic::toRational);
        unary("extension-degree",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(2));
        unaryFlat("galois-orbit",algebra(),algebra(),false,RationalQuadratic::orbit);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,RationalQuadratic::equals);
        binary("from-radicand-coordinates",m.integers.algebra(),m.finiteVectors.algebra(),algebra(),true,(d,v)->{
            if(v.dimension()!=2) throw MathFailure.invalid("Quadratic coordinates must be [a,b]");
            if(d.abs().compareTo(BigInteger.valueOf(1000000))>0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Quadratic radicand bound 10^6");
            return new RationalQuadratic(d.intValue(),v.get(0),v.get(1));
        });
        unary("regular-matrix",algebra(),m.rectangularMatrices.algebra(),false,RationalQuadratic::regularMatrix);
        unary("galois-action-matrix",algebra(),m.rectangularMatrices.algebra(),false,RationalQuadratic::galoisMatrix);
        binary("from-regular-matrix",algebra(),m.rectangularMatrices.algebra(),algebra(),true,RationalQuadratic::fromRegularMatrix);
        law("Q(sqrt(d)), squarefree integer d!=0,1, |d|<=10^6; canonical [a,b], exact Q arithmetic, no numerical roots.");
        law("Nontrivial automorphism sends sqrt(d) to -sqrt(d); Gal=C2, fixed field Q, normal separable splitting field of x^2-d.");
        law("Minimal polynomial reduces to x-a when b=0. No general splitting-field construction or polynomial factorization over arbitrary extensions.");
    }
}
