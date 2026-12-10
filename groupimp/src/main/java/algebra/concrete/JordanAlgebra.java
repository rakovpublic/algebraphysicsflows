package algebra.concrete;

import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.core.MathFailure;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** G3: generic finite-dimensional Jordan algebras over Q with exact identity checks, special/spin/Hermitian constructors, U-operators, Peirce data, derivations and trace-form semisimplicity. */
public final class JordanAlgebra extends ConcreteAlgebra<JordanElement> {
    public JordanAlgebra(ConcreteMathematics m) {
        super(carrier("Jordan(Q)",JordanElement.class,"Element of a validated finite-dimensional Jordan algebra over Q given by structure constants (dim<=16)",a->true),m.unit);
        binary("from-structure",m.tensors.algebra(),m.finiteVectors.algebra(),algebra(),true,(t,v)->new JordanElement(new JordanElement.Structure(t),v));
        unary("special-from-associative",m.finiteAssociative.algebra(),algebra(),true,a->new JordanElement(JordanElement.special(a.presentation()),a.coefficients()));
        binary("spin-factor",m.rectangularMatrices.algebra(),m.finiteVectors.algebra(),algebra(),true,(b,v)->new JordanElement(JordanElement.spinFactor(b),v));
        binary("symmetric-matrices",m.naturals.algebra(),m.naturals.algebra(),algebra(),true,(k,i)->JordanElement.symmetricMatrices(index(k,5)).basis(index(i,JordanElement.MAX_DIMENSION-1)));
        binary("basis",algebra(),m.naturals.algebra(),algebra(),true,(x,i)->x.structure().basis(index(i,x.structure().dimension()-1)));
        binary("with-coordinates",algebra(),m.finiteVectors.algebra(),algebra(),true,(x,v)->new JordanElement(x.structure(),v));
        closed("add",true,JordanElement::add); closed("multiply",true,JordanElement::multiply);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,JordanElement::scale);
        binary("quadratic-representation",algebra(),algebra(),algebra(),true,JordanElement::quadratic);
        binary("power",algebra(),m.naturals.algebra(),algebra(),true,(x,k)->x.pow(index(k,64)));
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,JordanElement::coordinates);
        unary("structure-tensor",algebra(),m.tensors.algebra(),false,x->x.structure().tensor());
        unary("dimension",algebra(),m.naturals.algebra(),false,x->nat(x.structure().dimension()));
        unary("unit",algebra(),algebra(),true,x->{RationalVector u=x.structure().unit();if(u==null)throw MathFailure.undefined("No unit element");return new JordanElement(x.structure(),u);});
        unary("minimal-polynomial",algebra(),m.polynomials.algebra(),true,JordanElement::minimalPolynomial);
        unary("is-idempotent",algebra(),m.booleans.algebra(),false,JordanElement::isIdempotent);
        unaryFlat("peirce-dimensions",algebra(),m.naturals.algebra(),true,x->{List<java.math.BigInteger> o=new ArrayList<>();for(int d:x.peirce())o.add(nat(d));return o;});
        unary("left-multiplication",algebra(),m.rectangularMatrices.algebra(),false,x->x.structure().left(x.coordinates()));
        unary("trace-form",algebra(),m.rectangularMatrices.algebra(),false,x->x.structure().traceForm());
        unary("is-semisimple",algebra(),m.booleans.algebra(),false,x->x.structure().semisimple());
        unary("trace-radical-dimension",algebra(),m.naturals.algebra(),false,x->nat(x.structure().traceRadicalDimension()));
        unary("derivation-dimension",algebra(),m.naturals.algebra(),true,x->nat(x.structure().derivationDimension()));
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,JordanElement::equals);
        law("Structure constants c[k][i][j] must be commutative and satisfy the fully linearised Jordan identity on every basis quadruple (equivalent to (x^2 y)x = x^2(yx) in characteristic 0); violations are INVALID_MEMBER.");
        law("quadratic-representation U_x(y)=2x(xy)-x^2 y; triple {xyz}=(xy)z+(zy)x-(xz)y; minimal-polynomial by exact linear dependence of powers (power-associativity); peirce-dimensions [J_0,J_1/2,J_1] after checking L_e(L_e-1/2)(L_e-1)=0.");
        law("is-semisimple uses the characteristic-0 criterion: a finite-dimensional Jordan algebra is semisimple iff the trace form tr L_{x o y} is nondegenerate; trace-radical-dimension is the dimension of that form's radical. derivation-dimension is the exact kernel of D(xy)=D(x)y+xD(y).");
    }
}
