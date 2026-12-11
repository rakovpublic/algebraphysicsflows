package algebra.concrete;

import mathematics.calculus.Polynomial;
import mathematics.structures.*;
import mathematics.analytic.MathStatus;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign33Inputs.*;

/** G4: Galois groups of irreducible quintics by two independent routes (F20 resolvent + discriminant; explicit splitting-field automorphisms or tower degrees) with a Frobenius cycle-type census. */
public final class GaloisResolventAlgebra extends ConcreteAlgebra<GaloisResolvents.QuinticGalois> {
    public GaloisResolventAlgebra(ConcreteMathematics m) {
        super(carrier("QuinticGalois(Q)",GaloisResolvents.QuinticGalois.class,"Certified Galois group of an irreducible monic integral quintic with its resolvent, discriminant and Frobenius census",a->true),m.unit);
        unary("quintic",m.polynomials.algebra(),algebra(),true,GaloisResolvents::quintic);
        unary("order",algebra(),m.naturals.algebra(),false,g->nat(g.order));
        unary("is-solvable",algebra(),m.booleans.algebra(),false,g->g.order<=20);
        unary("discriminant",algebra(),m.rationals.algebra(),false,g->g.discriminant);
        unary("discriminant-is-square",algebra(),m.booleans.algebra(),false,g->NumberFieldElement.isSquare(g.discriminant));
        unary("f20-resolvent",algebra(),m.polynomials.algebra(),true,g->{if(g.resolvent==null) throw MathFailure.undefined("No squarefree resolvent found"); return g.resolvent;});
        unary("resolvent-has-rational-root",algebra(),m.booleans.algebra(),true,g->{if(g.resolvent==null) throw MathFailure.undefined("No squarefree resolvent found"); return !g.resolvent.rationalRoots().isEmpty();});
        unary("exactly-evaluated",algebra(),m.booleans.algebra(),false,g->g.evidence.status()==MathStatus.EXACT_EVALUATED);
        unary("cycle-type-count",algebra(),m.naturals.algebra(),false,g->nat(g.cycleTypes.size()));
        unary("automorphism-count",m.polynomials.algebra(),m.naturals.algebra(),true,f->{GaloisResolvents.SplittingField s=GaloisResolvents.splittingField(f); if(!s.complete()) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Splitting field not completed within degree bounds; certified lower bound "+s.certifiedDegreeLowerBound()); return nat(s.permutations.size());});
        unary("splitting-degree-lower-bound",m.polynomials.algebra(),m.naturals.algebra(),true,f->nat(GaloisResolvents.splittingField(f).certifiedDegreeLowerBound()));
        binary("frobenius-cycle-type",m.polynomials.algebra(),m.naturals.algebra(),m.finiteVectors.algebra(),true,(f,p)->{int[] c=GaloisResolvents.cycleType(f,p.longValueExact()); if(c==null) throw MathFailure.undefined("Prime divides the discriminant or the leading coefficient"); List<Integer> l=new ArrayList<>(); for(int x:c) l.add(x); return ints(l);});
        law("Two independent routes must agree or the operation fails with IMPLEMENTATION_FAILURE: (i) the F20 sextic resolvent (Stab(theta) index 6, theta = sum x_i^2(x_{i+1}x_{i+4} + x_{i+2}x_{i+3})) computed from power sums, with a squarefree Tschirnhaus shift, plus the discriminant square class; (ii) the splitting field built by adjoining roots with LLL-recovered root expressions and exact verification, reading the group from its automorphisms, or tower degrees divisible by 60.");
        law("Every Frobenius cycle type at good primes p<600 must occur in the identified group; this census is evidence consistent with the group (Chebotarev), never the identification itself.");
        law("This corrects the Campaign-32 audit: x^5-2 has Galois group F20 of order 20; the earlier failure was the factorisation bound deg(p)[K:Q]<=24 inside the iterated splitting-field construction, not the splitting degree.");
    }
}
