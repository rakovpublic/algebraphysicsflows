package algebra.concrete;
import mathematics.structures.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;

/** Validated finite unital associative presentations, not a general symbolic rewriting engine. */
public final class FiniteAssociativeAlgebra extends ConcreteAlgebra<FiniteAssociativeElement> {
    public FiniteAssociativeAlgebra(ConcreteMathematics m){
        super(carrier("FiniteAssociative(Q)",FiniteAssociativeElement.class,"Validated unital structure constants over Q, dimension<=8",a->true),m.unit);
        closed("add",true,FiniteAssociativeElement::add);closed("multiply",true,FiniteAssociativeElement::multiply);closed("commutator",true,FiniteAssociativeElement::commutator);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,FiniteAssociativeElement::scale);
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,FiniteAssociativeElement::coefficients);
        unary("structure-constants",algebra(),m.tensors.algebra(),false,a->a.presentation().tensor());
        unary("unit",algebra(),algebra(),false,a->a.presentation().basis(0));
        unary("dimension",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.dimension()));
        unary("left-matrix",algebra(),m.rectangularMatrices.algebra(),false,FiniteAssociativeElement::leftMatrix);
        unaryFlat("center-basis",algebra(),algebra(),false,FiniteAssociativeElement::centerBasis);
        unary("opposite",algebra(),algebra(),false,FiniteAssociativeElement::opposite);
        binary("quotient",algebra(),m.rectangularMatrices.algebra(),algebra(),true,FiniteAssociativeElement::quotient);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,FiniteAssociativeElement::equals);
        binary("from-structure",m.tensors.algebra(),m.finiteVectors.algebra(),algebra(),true,(t,v)->new FiniteAssociativeElement(new FiniteAssociativeElement.Presentation(t),v));
        unary("matrix-two-unit",m.unit,algebra(),false,u->FiniteAssociativeElement.matrixTwo().basis(0));
        unary("truncated-polynomial-unit",m.naturals.algebra(),algebra(),true,n->{if(n.signum()<1||n.compareTo(BigInteger.valueOf(8))>0)throw MathFailure.undefined("Nilpotency 1..8 required");return FiniteAssociativeElement.truncatedPolynomial(n.intValueExact()).basis(0);});
        unary("from-group-algebra",m.groupHopf.algebra(),algebra(),true,FiniteAssociativeElement::fromGroup);
        unary("from-quadratic-field",m.quadraticFields.algebra(),algebra(),false,a->a.finiteAlgebra());
        law("Basis e0=1; c[output,left,right]. Both unit laws and all associativity basis equations are checked on construction, dimension<=8.");
        law("Quotient checks an independent proper two-sided ideal, keeps the quotient unit first, and computes its projected multiplication. Isomorphic presentations are not silently identified.");
    }
}
