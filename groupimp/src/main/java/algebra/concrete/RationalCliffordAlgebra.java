package algebra.concrete;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.math.BigInteger;

/** Native exact diagonal rational Clifford family; no implicit identification of quadratic spaces. */
public final class RationalCliffordAlgebra extends ConcreteAlgebra<RationalClifford> {
    public RationalCliffordAlgebra(ConcreteMathematics m) {
        super(carrier("Clifford(Q,diag)",RationalClifford.class,"Sparse exact diagonal rational Clifford algebras",a->true),m.unit);
        closed("add",true,RationalClifford::add);
        closed("multiply",true,RationalClifford::multiply);
        closed("wedge",true,RationalClifford::wedge);
        closed("left-contraction",true,RationalClifford::contract);
        closed("commutator",true,RationalClifford::commutator);
        closed("orthogonal-action",true,RationalClifford::orthogonalAction);
        unary("reverse",algebra(),algebra(),false,RationalClifford::reverse);
        unary("grade-involution",algebra(),algebra(),false,RationalClifford::involution);
        unary("conjugate",algebra(),algebra(),false,RationalClifford::conjugate);
        unary("even",algebra(),algebra(),false,RationalClifford::even);
        unary("odd",algebra(),algebra(),false,RationalClifford::odd);
        unary("versor-inverse",algebra(),algebra(),true,RationalClifford::versorInverse);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,RationalClifford::scale);
        binary("grade",algebra(),m.naturals.algebra(),algebra(),false,(a,k)->a.grade(k.compareTo(BigInteger.valueOf(a.dimension()))>0?a.dimension()+1:k.intValue()));
        binary("isometry-map",algebra(),m.rectangularMatrices.algebra(),algebra(),true,RationalClifford::isometryMap);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,RationalClifford::equals);
        unary("is-central",algebra(),m.booleans.algebra(),false,RationalClifford::isCentral);
        unary("algebra-dimension",algebra(),m.naturals.algebra(),false,RationalClifford::algebraDimension);
        unary("quadratic-form",algebra(),m.finiteVectors.algebra(),false,RationalClifford::quadratic);
        unary("coordinates",algebra(),m.exterior.algebra(),false,RationalClifford::coordinates);
        unary("left-matrix",algebra(),m.rectangularMatrices.algebra(),true,RationalClifford::leftMatrix);
        unaryFlat("center-basis",algebra(),algebra(),true,RationalClifford::centerBasis);
        binary("from-coordinates",m.finiteVectors.algebra(),m.exterior.algebra(),algebra(),true,RationalClifford::new);
        law("e_i e_j + e_j e_i = 2 delta_ij q_i; rational diagonal q, including radical directions; n<=20.");
        law("Ordered blades identify the underlying graded vector space with Exterior(Q); the geometric product is associative.");
        law("Regular representation has dimension 2^n, not the minimal spinor dimension; reverse-norm inversion is partial.");
    }
}
