package algebra.concrete;
import mathematics.linear.*;

public final class RationalPinAlgebra extends ConcreteAlgebra<RationalPinVersor>{
    public RationalPinAlgebra(ConcreteMathematics m){
        super(carrier("PinWitness(Q)",RationalPinVersor.class,"Factorization-certified unit-vector Pin subgroup in diagonal nondegenerate signatures",a->true),m.unit);
        unary("from-unit-vector",m.clifford.algebra(),algebra(),true,RationalPinVersor::fromUnitVector);
        closed("multiply",true,RationalPinVersor::multiply);
        unary("identity",algebra(),algebra(),false,RationalPinVersor::identity);
        unary("inverse",algebra(),algebra(),false,RationalPinVersor::inverse);
        unary("clifford-element",algebra(),m.clifford.algebra(),false,RationalPinVersor::value);
        unary("orthogonal-matrix",algebra(),m.rectangularMatrices.algebra(),false,RationalPinVersor::orthogonalMatrix);
        unary("verify-orthogonal",algebra(),m.booleans.algebra(),false,RationalPinVersor::verifyOrthogonal);
        unary("is-even-norm-one-spin",algebra(),m.booleans.algebra(),false,RationalPinVersor::spinNormOne);
        unaryFlat("unit-vector-factors",algebra(),m.finiteVectors.algebra(),false,RationalPinVersor::factors);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,RationalPinVersor::equals);
        law("A Pin witness is a product of <=16 supplied rational vectors with Q(v)=+1 or -1, nondegenerate diagonal dimension 1..8. Product and inverse preserve witnesses; twisted adjoint is checked for Q-isometry.");
        law("The even reverse-norm-one subgroup is separately tested as Spin norm one. This does not recognize every arbitrary Clifford element or cover all rational orthogonal transformations with nontrivial spinor norm.");
    }
}
