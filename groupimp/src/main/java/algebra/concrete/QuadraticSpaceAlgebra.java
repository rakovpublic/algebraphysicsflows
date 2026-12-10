package algebra.concrete;

import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** A1: rational quadratic spaces with arbitrary symmetric Gram matrices: congruence diagonalisation, reflections, local invariants, Hasse-Minkowski classification/isotropy and the bridge to diagonal Clifford algebras. */
public final class QuadraticSpaceAlgebra extends ConcreteAlgebra<QuadraticSpaceElement> {
    public QuadraticSpaceAlgebra(ConcreteMathematics m) {
        super(carrier("QuadraticSpace(Q)",QuadraticSpaceElement.class,"Vector in (Q^n,B) for an arbitrary symmetric rational Gram matrix B (n<=12)",a->true),m.unit);
        binary("vector",m.rectangularMatrices.algebra(),m.finiteVectors.algebra(),algebra(),true,(b,v)->new QuadraticSpaceElement(new QuadraticSpaceElement.Space(b),v));
        binary("with-vector",algebra(),m.finiteVectors.algebra(),algebra(),true,(x,v)->new QuadraticSpaceElement(x.space(),v));
        closed("add",true,QuadraticSpaceElement::add);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,QuadraticSpaceElement::scale);
        unary("quadratic-value",algebra(),m.rationals.algebra(),false,QuadraticSpaceElement::norm);
        binary("bilinear",algebra(),algebra(),m.rationals.algebra(),true,QuadraticSpaceElement::bilinear);
        binary("reflect",algebra(),algebra(),algebra(),true,QuadraticSpaceElement::reflect);
        unary("gram",algebra(),m.rectangularMatrices.algebra(),false,x->x.space().gram());
        unary("diagonal-form",algebra(),m.finiteVectors.algebra(),false,x->x.space().diagonal());
        unary("diagonalizing-basis",algebra(),m.rectangularMatrices.algebra(),false,x->x.space().diagonalizingBasis());
        unary("rank",algebra(),m.naturals.algebra(),false,x->nat(x.space().rank()));
        unaryFlat("signature",algebra(),m.naturals.algebra(),false,x->{List<BigInteger> o=new ArrayList<>();for(int s:x.space().signature())o.add(nat(s));return o;});
        unary("discriminant",algebra(),m.integers.algebra(),false,x->x.space().discriminant());
        binary("hasse-invariant",algebra(),m.naturals.algebra(),m.integers.algebra(),true,(x,p)->{if(p.signum()!=0&&!p.isProbablePrime(50))throw MathFailure.undefined("Place must be 0 (real) or a prime");return BigInteger.valueOf(x.space().hasse(p));});
        binary("isometric",algebra(),algebra(),m.booleans.algebra(),true,(x,y)->x.space().isometric(y.space()));
        unary("isotropic",algebra(),m.booleans.algebra(),true,x->x.space().isotropic());
        unary("clifford-image",algebra(),m.clifford.algebra(),true,QuadraticSpaceElement::cliffordImage);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,QuadraticSpaceElement::equals);
        binary("is-isometry",algebra(),m.rectangularMatrices.algebra(),m.booleans.algebra(),false,(x,a)->OrthogonalGroupTools.isIsometry(x.space(),a));
        flat("reflection-factorization",algebra(),m.rectangularMatrices.algebra(),m.finiteVectors.algebra(),true,(x,a)->OrthogonalGroupTools.reflectionFactorization(x.space(),a));
        binary("spinor-norm",algebra(),m.rectangularMatrices.algebra(),m.integers.algebra(),true,(x,a)->OrthogonalGroupTools.spinorNorm(x.space(),a));
        binary("isometry-versor",algebra(),m.rectangularMatrices.algebra(),m.clifford.algebra(),true,(x,a)->OrthogonalGroupTools.versor(x.space(),a));
        binary("clifford-brauer-invariant",algebra(),m.naturals.algebra(),m.integers.algebra(),true,(x,p)->{if(p.signum()!=0&&!p.isProbablePrime(50))throw MathFailure.undefined("Place must be 0 (real) or a prime");return BigInteger.valueOf(OrthogonalGroupTools.cliffordBrauerInvariant(x.space(),p));});
        unary("clifford-split",algebra(),m.booleans.algebra(),true,x->OrthogonalGroupTools.cliffordSplit(x.space()));
        unary("clifford-minimal-module-dimension",algebra(),m.naturals.algebra(),true,x->nat(OrthogonalGroupTools.minimalModuleDimension(x.space())));
        unary("clifford-twisted-adjoint",m.clifford.algebra(),m.rectangularMatrices.algebra(),true,c->{RationalMatrix t=OrthogonalGroupTools.twistedAdjoint(c);if(t==null)throw MathFailure.undefined("Element is not in the Clifford group");return t;});
        unary("in-clifford-group",m.clifford.algebra(),m.booleans.algebra(),true,OrthogonalGroupTools::inCliffordGroup);
        unary("clifford-norm",m.clifford.algebra(),m.rationals.algebra(),true,OrthogonalGroupTools::cliffordNorm);
        unary("in-pin",m.clifford.algebra(),m.booleans.algebra(),true,OrthogonalGroupTools::inPin);
        unary("in-spin",m.clifford.algebra(),m.booleans.algebra(),true,OrthogonalGroupTools::inSpin);
        law("reflection-factorization returns anisotropic r_1..r_k, k<=2n, with a = s_{r_1}...s_{r_k} re-multiplied exactly; spinor-norm is prod Q(r_i) as a squarefree integer; isometry-versor is r_1...r_k in the diagonal Clifford model.");
        law("Clifford-group recognition is decided for arbitrary elements of nondegenerate diagonal Clifford algebras (n<=8): parity-homogeneous, invertible (left-regular determinant), and twisted adjoint alpha(x) v x^{-1} preserving V; Pin means |N(x)|=1, Spin additionally even.");
        law("clifford-brauer-invariant is the local invariant of Cl(q) (even rank) or Cl_0(q) (odd rank) from Cl(<a,b>+q')=(a,b) tensor Cl(-ab q'); clifford-split checks all relevant places.");
        law("Gram matrices may be non-diagonal and degenerate; diagonal-form/diagonalizing-basis give D=P^T B P by exact symmetric elimination (zero-diagonal pivots repaired by e_i+e_j) and the certificate is re-multiplied before acceptance.");
        law("Hilbert symbols use the standard formulas at odd p, at 2 (epsilon/omega) and at the real place (place 0); hasse-invariant is prod_{i<j}(a_i,a_j)_p of the nondegenerate diagonal. isometric applies Hasse-Minkowski (rank, radical, signature, discriminant class, all Hasse invariants); isotropic applies the rank-2/3/4/>=5 local criteria.");
        law("clifford-image writes v in the diagonalising basis and lands in Clifford(Q,diag) for D, so clifford-image(v)^2 = Q(v): a non-diagonal Clifford algebra is presented through the exact isometry to its diagonal model.");
    }
}
