package algebra.concrete;
import mathematics.linear.RationalSuperMatrix;
import mathematics.core.MathFailure;
import java.math.BigInteger;

public final class RationalSuperMatrixAlgebra extends ConcreteAlgebra<RationalSuperMatrix> {
    public RationalSuperMatrixAlgebra(ConcreteMathematics m) {
        super(carrier("SuperMatrix(Q)",RationalSuperMatrix.class,"Exact gl(p|q) endomorphism superalgebras",a->true),m.unit);
        closed("add",true,RationalSuperMatrix::add); closed("compose",true,RationalSuperMatrix::multiply);
        closed("superbracket",true,RationalSuperMatrix::bracket); closed("graded-tensor",true,RationalSuperMatrix::tensor);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,RationalSuperMatrix::scale);
        binary("grade",algebra(),m.naturals.algebra(),algebra(),true,(a,k)->a.grade(k.intValueExact()));
        unary("parity",algebra(),m.naturals.algebra(),true,a->BigInteger.valueOf(a.parity()));
        unary("supertrace",algebra(),m.rationals.algebra(),false,RationalSuperMatrix::supertrace);
        unary("matrix",algebra(),m.rectangularMatrices.algebra(),false,RationalSuperMatrix::matrix);
        binary("from-even-dimension",m.naturals.algebra(),m.rectangularMatrices.algebra(),algebra(),true,(p,a)->new RationalSuperMatrix(p.intValueExact(),a));
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,RationalSuperMatrix::equals);
        law("Standard Q^(p|q), even basis then odd, p+q<=4; homogeneous operator degree is row parity plus column parity mod two.");
        law("[A,B]=AB-(-1)^(|A||B|)BA on homogeneous matrices, bilinearly extended; gl(p|q) graded Jacobi and supertrace cyclic signs.");
        law("Graded tensor reorders composite basis into even then odd. No supersymmetry assumption, arbitrary superalgebra classifier, Casimir or irreducible decomposition.");
    }
}
