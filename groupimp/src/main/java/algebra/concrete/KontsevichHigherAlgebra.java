package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.calculus.MultivariatePolynomial;
import mathematics.structures.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign33Inputs.*;

/** G2: Kontsevich graph operators and the universal star product through hbar^3 with weights solved from associativity, validated on unseen Poisson structures. */
public final class KontsevichHigherAlgebra extends ConcreteAlgebra<KontsevichGraphs.WeightSystem> {
    public KontsevichHigherAlgebra(ConcreteMathematics m,Algebra<PoissonElement> poisson) {
        super(carrier("KontsevichWeights",KontsevichGraphs.WeightSystem.class,"Universal Kontsevich weight system through hbar^3 (order-3 weights solved lazily from associativity on training structures)",a->true),m.unit);
        constant("universal",KontsevichGraphs.WeightSystem.UNIVERSAL);
        unary("graph-classes",m.naturals.algebra(),m.naturals.algebra(),true,k->nat(KontsevichGraphs.classes(index(k,3)).size()));
        unary("order3-nonzero-weights",algebra(),m.naturals.algebra(),true,w->nat(w.order3().weights.size()));
        unary("order3-linear-system",algebra(),m.finiteVectors.algebra(),true,w->ints(Arrays.asList(w.order3().rank,w.order3().nullity,w.order3().equations)));
        unary("wedge-cubed-weight",algebra(),m.rationals.algebra(),true,w->w.order3().weights.getOrDefault(new KontsevichGraphs.Graph(new int[][]{{KontsevichGraphs.L,KontsevichGraphs.R},{KontsevichGraphs.L,KontsevichGraphs.R},{KontsevichGraphs.L,KontsevichGraphs.R}}),Rational.ZERO));
        binary("associative-through-order-3",algebra(),poisson,m.booleans.algebra(),true,(w,x)->{for(int s:new KontsevichGraphs(x.structure()).associatorSizes(w.coefficients(),3)) if(s!=0) return false; return true;});
        binary("order2-matches-existing",poisson,poisson,m.booleans.algebra(),true,(x,y)->{if(!x.structure().equals(y.structure())) throw MathFailure.undefined("Same Poisson structure required"); KontsevichGraphs kg=new KontsevichGraphs(x.structure()); List<Map<KontsevichGraphs.Graph,Rational>> b=Arrays.asList(null,KontsevichGraphs.order1(),KontsevichGraphs.order2()); return kg.star(b,x.polynomial(),y.polynomial()).equals(x.structure().starOrder2(x.polynomial(),y.polynomial()));});
        flat("star-order-3",poisson,poisson,m.multivariatePolynomials.algebra(),true,(x,y)->{if(!x.structure().equals(y.structure())) throw MathFailure.undefined("Same Poisson structure required"); return new KontsevichGraphs(x.structure()).star(KontsevichGraphs.WeightSystem.UNIVERSAL.coefficients(),x.polynomial(),y.polynomial());});
        law("Graphs: k internal vertices each with two ordered edges to other vertices or to the ground points L,R (no loops); classes are taken modulo vertex relabelling with the edge-orientation sign, and graph operators are evaluated exactly on polynomial Poisson tensors (n<=4).");
        law("The order-3 weights are the unique solution (within the stated parity constraint) of the associativity equations on three training structures; they are cached after the first use and never hardcoded. associative-through-order-3 checks the generic associator (symbolic in f,g,h) on any other Poisson structure, which is a validation, not a proof of universality.");
        law("order2-matches-existing compares the graph-built order-2 product with the hand-written Campaign-32 formula; star-order-3 returns B_0..B_3 for f,g in the same Poisson algebra.");
    }
}
