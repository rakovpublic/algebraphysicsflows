package algebra.concrete;

import mathematics.structures.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** E1: finitely presented associative algebras Q<x>/(R) via Groebner-Shirshov (diamond-lemma) completion with explicit bounds, normal forms, Hilbert functions and a bridge to FiniteAssociative(Q). */
public final class NCQuotientAlgebra extends ConcreteAlgebra<NCQuotientElement> {
    public NCQuotientAlgebra(ConcreteMathematics m) {
        super(carrier("NCAlgebra(Q)",NCQuotientElement.class,"Normal form in a finitely presented algebra Q<x_0..x_{k-1}>/(R) with a completed Groebner-Shirshov basis (deglex)",a->true),m.unit);
        binary("free-generator",m.naturals.algebra(),m.naturals.algebra(),algebra(),true,(k,i)->NCQuotientElement.free(index(k,NCQuotientElement.MAX_GENERATORS)).generator(index(i,NCQuotientElement.MAX_GENERATORS-1)));
        binary("generator",algebra(),m.naturals.algebra(),algebra(),true,(x,i)->x.presentation().generator(index(i,x.presentation().generators()-1)));
        unary("one",algebra(),algebra(),false,x->x.presentation().one());
        closed("add",true,NCQuotientElement::add); closed("multiply",true,NCQuotientElement::multiply); closed("commutator",true,NCQuotientElement::commutator);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,NCQuotientElement::scale);
        binary("power",algebra(),m.naturals.algebra(),algebra(),true,(x,e)->x.pow(index(e,64)));
        binary("quotient",algebra(),algebra(),algebra(),true,(x,r)->{ if(!x.presentation().equals(r.presentation())) throw MathFailure.undefined("Relation must live in the same presentation"); return x.imageIn(r.asRelationOf(x.presentation())); });
        unary("is-zero",algebra(),m.booleans.algebra(),false,NCQuotientElement::isZero);
        unary("degree",algebra(),m.integers.algebra(),false,x->BigInteger.valueOf(x.degree()));
        unary("term-count",algebra(),m.naturals.algebra(),false,x->nat(x.normalForm().size()));
        unary("generator-count",algebra(),m.naturals.algebra(),false,x->nat(x.presentation().generators()));
        unary("groebner-basis-size",algebra(),m.naturals.algebra(),false,x->nat(x.presentation().basisSize()));
        flat("hilbert-function",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(x,d)->{List<BigInteger> o=new ArrayList<>();for(int h:x.presentation().hilbertFunction(index(d,NCQuotientElement.MAX_WORD)))o.add(nat(h));return o;});
        unary("finite-dimension",algebra(),m.integers.algebra(),true,x->BigInteger.valueOf(x.presentation().finiteDimension()));
        unary("to-finite-associative",algebra(),m.finiteAssociative.algebra(),true,NCQuotientElement::toFiniteAssociative);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,NCQuotientElement::equals);
        law("Normal forms are taken modulo a Groebner-Shirshov basis for deglex completed by resolving every overlap composition (diamond lemma); if completion exceeds word length 14, 160 basis elements or 20000 compositions the presentation is INCOMPLETE and every element operation fails with IMPLEMENTATION_FAILURE instead of returning a partial normal form.");
        law("quotient(x,r) adds r (in normal form) to the relations and maps x to the new quotient; hilbert-function counts normal words by length (the associated graded of the length filtration); finite-dimension is -1 when normal words of length 14 still exist.");
        law("to-finite-associative builds structure constants on the normal-word basis (empty word = unit) and is re-validated by FiniteAssociativeElement (unit and associativity checks), dimension<=8.");
    }
}
