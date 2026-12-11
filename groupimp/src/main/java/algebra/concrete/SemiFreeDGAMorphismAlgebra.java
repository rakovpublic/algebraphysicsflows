package algebra.concrete;

import algebra.imp.Algebra;

import mathematics.structures.*;
import mathematics.linear.*;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** D1: semi-free DGA morphisms (chain-map checked), composition, induced cohomology and bounded quasi-isomorphism certificates. */
public final class SemiFreeDGAMorphismAlgebra extends ConcreteAlgebra<SemiFreeDGAMorphism> {
    public SemiFreeDGAMorphismAlgebra(ConcreteMathematics m,Algebra<SemiFreeDGA> dga,Algebra<LieSuperElement> lie) {
        super(carrier("DGAMap(Q)",SemiFreeDGAMorphism.class,"Chain-map checked morphism of semi-free DGAs over Q",a->true),m.unit);
        closed("compose",true,SemiFreeDGAMorphism::compose);
        unary("identity",dga,algebra(),false,x->SemiFreeDGAMorphism.identity(x.presentation()));
        binary("apply",algebra(),dga,dga,true,SemiFreeDGAMorphism::apply);
        binary("induced-rank",algebra(),m.finiteVectors.algebra(),m.naturals.algebra(),true,(f,v)->{int[] p=pair(v);return nat(f.inducedRank(p[0],p[1]));});
        binary("quasi-isomorphism-on-pieces",algebra(),m.finiteVectors.algebra(),m.booleans.algebra(),true,(f,v)->{int[] p=pair(v);return f.quasiIsomorphismOnPieces(p[0],p[1]);});
        unary("ce-quotient-map",lie,algebra(),true,x->{LieSuperElement.Structure g=x.structure();List<RationalVector> i=g.generatedIdeal(Collections.singletonList(x.coordinates()));LieSuperElement.Structure q=g.quotient(i);
            mathematics.numbers.Rational[][] p=new mathematics.numbers.Rational[q.dimension()][g.dimension()];for(int c=0;c<g.dimension();c++){RationalVector v=g.projectToQuotient(i,ExactLinear.unit(g.dimension(),c));for(int r=0;r<q.dimension();r++)p[r][c]=v.get(r);}
            return SemiFreeDGAMorphism.chevalleyEilenberg(g,q,new RationalMatrix(p));});
        unary("ce-subalgebra-map",lie,algebra(),true,x->{LieSuperElement.Structure g=x.structure();List<RationalVector> s=g.generatedSubalgebra(Collections.singletonList(x.coordinates()));LieSuperElement.Structure h=g.restrict(s);
            return SemiFreeDGAMorphism.chevalleyEilenberg(h,g,ExactLinear.columns(s,g.dimension()));});
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,SemiFreeDGAMorphism::equals);
        law("Generator images must preserve degree, weight and total parity, and f d=d f is checked on generators; f extends uniquely as an algebra map, so composition and application are exact.");
        law("quasi-isomorphism-on-pieces [D,W] certifies bijectivity of H(f) on pieces |degree|<=D, 0<=weight<=W only. ce-quotient-map is the CE map induced by g->g/<x>; ce-subalgebra-map is induced by the inclusion <x> -> g.");
    }
}
