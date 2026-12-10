package algebra.concrete;

import algebra.imp.Algebra;

import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** B1-B3: generic finite-dimensional coalgebra/bialgebra/Hopf presentations with exact axiom checks, tensor, dual, quotient and sub-Hopf closure. */
public final class FiniteHopfAlgebra extends ConcreteAlgebra<FiniteHopfElement> {
    public FiniteHopfAlgebra(ConcreteMathematics m) {
        super(carrier("FiniteHopf(Q)",FiniteHopfElement.class,"Element of a presented finite-dimensional coalgebra, bialgebra or Hopf algebra over Q (dim<=16)",a->true),m.unit);
        closed("add",true,FiniteHopfElement::add); closed("multiply",true,FiniteHopfElement::multiply); closed("tensor",true,FiniteHopfElement::tensor);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,FiniteHopfElement::scale);
        binary("coalgebra",m.tensors.algebra(),m.finiteVectors.algebra(),algebra(),true,(d,e)->new FiniteHopfElement.Presentation(null,null,d,e,null).basis(0));
        binary("algebra",m.tensors.algebra(),m.finiteVectors.algebra(),algebra(),true,(t,u)->new FiniteHopfElement.Presentation(t,u,null,null,null).basis(0));
        binary("bialgebra",algebra(),algebra(),algebra(),true,(a,c)->{FiniteHopfElement.Presentation p=a.presentation(),q=c.presentation();if(!p.hasAlgebra()||!q.hasCoalgebra())throw MathFailure.undefined("First argument supplies the algebra, second the coalgebra");
            return new FiniteHopfElement(new FiniteHopfElement.Presentation(p.multiplicationTensor(),unitOf(p),q.comultiplicationTensor(),counitOf(q),null),a.coordinates());});
        binary("with-antipode",algebra(),m.rectangularMatrices.algebra(),algebra(),true,(a,s)->{FiniteHopfElement.Presentation p=a.presentation();return new FiniteHopfElement(new FiniteHopfElement.Presentation(p.multiplicationTensor(),unitOf(p),p.comultiplicationTensor(),counitOf(p),s),a.coordinates());});
        unary("from-group-hopf",m.groupHopf.algebra(),algebra(),true,g->new FiniteHopfElement(FiniteHopfElement.fromGroup(g),g.coefficients()));
        unary("from-sweedler",m.sweedler.algebra(),algebra(),false,h->new FiniteHopfElement(FiniteHopfElement.fromSweedler(),h.coefficients()));
        unary("truncated-tensor-coalgebra",m.finiteVectors.algebra(),algebra(),true,v->{int[] p=pair(v);return FiniteHopfElement.tensorCoalgebra(p[0],p[1]).basis(0);});
        binary("basis",algebra(),m.naturals.algebra(),algebra(),true,(x,n)->x.presentation().basis(index(n,FiniteHopfElement.MAX_DIMENSION-1)));
        binary("with-coordinates",algebra(),m.finiteVectors.algebra(),algebra(),true,(x,v)->new FiniteHopfElement(x.presentation(),v));
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,FiniteHopfElement::coordinates);
        unary("coproduct",algebra(),m.rectangularMatrices.algebra(),true,FiniteHopfElement::coproduct);
        unary("counit",algebra(),m.rationals.algebra(),true,FiniteHopfElement::counit);
        unary("antipode",algebra(),algebra(),true,FiniteHopfElement::antipode);
        unary("dual",algebra(),algebra(),false,FiniteHopfElement::dual);
        unary("is-hopf",algebra(),m.booleans.algebra(),false,x->x.presentation().hasAntipode());
        unary("is-bialgebra",algebra(),m.booleans.algebra(),false,x->x.presentation().hasAlgebra()&&x.presentation().hasCoalgebra());
        unaryFlat("primitives",algebra(),algebra(),true,FiniteHopfElement::primitives);
        unaryFlat("left-integrals",algebra(),algebra(),true,FiniteHopfElement::leftIntegrals);
        unary("semisimple",algebra(),m.booleans.algebra(),true,FiniteHopfElement::semisimple);
        unary("antipode-order",algebra(),m.naturals.algebra(),true,x->nat(x.antipodeOrder()));
        unaryFlat("generated-subcoalgebra",algebra(),m.finiteVectors.algebra(),true,FiniteHopfElement::subcoalgebraGenerated);
        unaryFlat("generated-sub-hopf",algebra(),m.finiteVectors.algebra(),true,FiniteHopfElement::subHopfGenerated);
        binary("is-hopf-ideal",algebra(),m.rectangularMatrices.algebra(),m.booleans.algebra(),true,(x,i)->x.isHopfIdeal(columns(i)));
        binary("quotient",algebra(),m.rectangularMatrices.algebra(),algebra(),true,(x,i)->x.quotient(columns(i)));
        binary("quasitriangular",algebra(),m.rectangularMatrices.algebra(),m.booleans.algebra(),true,FiniteHopfElement::quasitriangular);
        unary("identity-map",algebra(),algebra(),false,x->FiniteHopfElement.identityMap(x.presentation()));
        unary("as-linear-map",algebra(),m.rectangularMatrices.algebra(),true,FiniteHopfElement::asLinearMap);
        unary("is-morphism",algebra(),m.booleans.algebra(),true,FiniteHopfElement::isMorphism);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,FiniteHopfElement::equals);
        law("Structure tensors: m[k][i][j] (e_i e_j=sum m e_k), Delta[i][j][k] (Delta e_k=sum Delta e_i tensor e_j). Associativity/unit, coassociativity/counit, multiplicativity of Delta and epsilon and both antipode identities are checked exhaustively before any presentation is accepted.");
        law("Tensor/dual presentations are computed; in A* tensor B the product is convolution, so a linear map A->B is an element there; identity-map * S = epsilon tensor 1 is an executable antipode check. Quotients need verified Hopf ideals; sub-Hopf closure iterates products, coproduct slices and S.");
        law("semisimple uses Larson-Sweedler/Maschke (epsilon(Lambda)!=0). truncated-tensor-coalgebra [k,N] is the honest finite subcoalgebra T^{<=N}(Q^k) of the deconcatenation coalgebra, not a truncation of an infinite object. Dimension<=16, work budget 5e7.");
    }
    private static RationalVector unitOf(FiniteHopfElement.Presentation p) { return p.unitVector(); }
    private static RationalVector counitOf(FiniteHopfElement.Presentation p) { return p.counitVector(); }
}
