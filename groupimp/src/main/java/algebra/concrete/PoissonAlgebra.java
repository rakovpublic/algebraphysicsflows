package algebra.concrete;

import mathematics.calculus.*;
import mathematics.structures.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** G1/G2: polynomial Poisson algebras with verified Jacobi identity, Casimirs, bounded Poisson cohomology slices, exact Moyal and order-2 Kontsevich star products. */
public final class PoissonAlgebra extends ConcreteAlgebra<PoissonElement> {
    public PoissonAlgebra(ConcreteMathematics m) {
        super(carrier("Poisson(Q)",PoissonElement.class,"Polynomial f in a Poisson algebra (Q[x_1..x_n], pi) with arbitrary polynomial pi satisfying the Jacobi identity (n<=8)",a->true),m.unit);
        binary("element",m.polynomialMaps.algebra(),m.multivariatePolynomials.algebra(),algebra(),true,(p,f)->new PoissonElement.Structure(p).element(f));
        binary("lie-poisson",m.tensors.algebra(),m.multivariatePolynomials.algebra(),algebra(),true,(c,f)->PoissonElement.Structure.liePoisson(c).element(f));
        binary("with-polynomial",algebra(),m.multivariatePolynomials.algebra(),algebra(),true,(x,f)->x.structure().element(f));
        closed("add",true,PoissonElement::add); closed("multiply",true,PoissonElement::multiply); closed("bracket",true,PoissonElement::bracket);
        unary("polynomial",algebra(),m.multivariatePolynomials.algebra(),false,PoissonElement::polynomial);
        unary("poisson-tensor",algebra(),m.polynomialMaps.algebra(),false,x->x.structure().upper());
        unary("variables",algebra(),m.naturals.algebra(),false,x->nat(x.structure().variables()));
        unary("hamiltonian-field",algebra(),m.polynomialMaps.algebra(),false,PoissonElement::hamiltonianField);
        unary("is-casimir",algebra(),m.booleans.algebra(),false,PoissonElement::isCasimir);
        flat("casimirs",algebra(),m.naturals.algebra(),algebra(),true,(x,d)->{List<PoissonElement> o=new ArrayList<>();for(MultivariatePolynomial c:x.structure().casimirs(index(d,PoissonElement.MAX_SPACE_DEGREE)))o.add(x.structure().element(c));return o;});
        binary("poisson-h1-slice",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(x,d)->nat(x.structure().poissonFirstCohomologySlice(index(d,PoissonElement.MAX_SPACE_DEGREE-1))));
        flat("star-order-2",algebra(),algebra(),algebra(),true,PoissonElement::star);
        flat("moyal",algebra(),algebra(),algebra(),true,PoissonElement::moyal);
        binary("associative-to-order-2-on-degree",algebra(),m.naturals.algebra(),m.booleans.algebra(),true,(x,d)->{int dd=index(d,2);PoissonElement.Structure s=x.structure();List<MultivariatePolynomial> b=s.monomialBasis(dd);
            for(MultivariatePolynomial f:b)for(MultivariatePolynomial g:b)for(MultivariatePolynomial h:b)for(MultivariatePolynomial r:s.associatorOrder2(f,g,h))if(!r.isZero())return false;return true;});
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,PoissonElement::equals);
        law("Poisson tensors are given by their n(n-1)/2 upper components pi^{ij}(x), i<j; antisymmetry is structural and the Jacobi identity is verified symbolically (every cyclic sum over (x_i,x_j,x_k)) before acceptance.");
        law("casimirs and poisson-h1-slice are exact kernels/ranks on the finite space of polynomials (or polynomial vector fields) of degree<=d: Casimirs {C,x_i}=0, and Poisson fields L_V pi=0 modulo Hamiltonian fields of the same degree bound. They are honest truncations, not full cohomology.");
        law("moyal is the exact all-order Moyal product for constant pi (finite on polynomials); star-order-2 returns the hbar^0..hbar^2 coefficients of Kontsevich's universal product, B1={f,g}, B2 = 1/2 pi pi d^2 d^2 + 1/3 pi d(pi)(d^2 f d g - d f d^2 g) - 1/6 d(pi) d(pi) df dg; associativity through hbar^2 is checked on all monomial triples.");
    }
}
