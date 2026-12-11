package algebra.concrete;

import algebra.imp.Algebra;

import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** C3: validated finite-dimensional super representations, Koszul tensor/dual, intertwiners, submodules and irreducibility. */
public final class SuperRepresentationAlgebra extends ConcreteAlgebra<SuperRepresentation> {
    public SuperRepresentationAlgebra(ConcreteMathematics m,Algebra<LieSuperElement> lie) {
        super(carrier("SuperRep(Q)",SuperRepresentation.class,"Finite-dimensional representation of a Lie superalgebra over Q (dim<=16)",a->true),m.unit);
        closed("tensor",true,SuperRepresentation::tensor); closed("direct-sum",true,SuperRepresentation::directSum);
        unary("dual",algebra(),algebra(),false,SuperRepresentation::dual);
        binary("from-tensor",lie,m.tensors.algebra(),algebra(),true,(x,t)->SuperRepresentation.fromTensor(x.structure(),t));
        unary("adjoint",lie,algebra(),true,x->SuperRepresentation.adjoint(x.structure()));
        unary("to-tensor",algebra(),m.tensors.algebra(),false,SuperRepresentation::toTensor);
        unary("defining-gl",m.finiteVectors.algebra(),algebra(),true,v->{int[] pq=pair(v);return SuperRepresentation.definingGl(pq[0],pq[1]);});
        binary("trivial",lie,m.finiteVectors.algebra(),algebra(),true,(x,g)->SuperRepresentation.trivial(x.structure(),ints(g)));
        unary("dimension",algebra(),m.naturals.algebra(),false,r->nat(r.dimension()));
        unary("superdimension",algebra(),m.rationals.algebra(),false,r->Rational.of(r.superDimension()));
        binary("action-of",algebra(),lie,m.rectangularMatrices.algebra(),true,(r,x)->{if(!x.structure().equals(r.algebra()))throw MathFailure.undefined("Element of a different Lie superalgebra");return r.of(x.coordinates());});
        flat("even-intertwiners",algebra(),algebra(),m.rectangularMatrices.algebra(),true,(a,b)->a.intertwiners(b,0));
        flat("odd-intertwiners",algebra(),algebra(),m.rectangularMatrices.algebra(),true,(a,b)->a.intertwiners(b,1));
        flat("generated-submodule",algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,SuperRepresentation::generatedSubmodule);
        binary("quotient-by-generated-submodule",algebra(),m.finiteVectors.algebra(),algebra(),true,(r,v)->r.quotient(r.generatedSubmodule(v)));
        unary("envelope-dimension",algebra(),m.naturals.algebra(),false,r->nat(r.envelopeDimension()));
        unary("absolutely-irreducible",algebra(),m.booleans.algebra(),false,SuperRepresentation::absolutelyIrreducible);
        unaryFlat("proper-submodule-witness",algebra(),m.finiteVectors.algebra(),false,r->{List<RationalVector> w=r.properSubmoduleWitness();return w==null?Collections.<RationalVector>emptyList():w;});
        binary("weights",algebra(),m.finiteVectors.algebra(),m.rectangularMatrices.algebra(),true,(r,c)->{List<Integer> l=new ArrayList<>();for(int i:ints(c))l.add(i);return r.weights(l);});
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,SuperRepresentation::equals);
        law("rho(e_i) homogeneous of parity p_i and rho([x,y])=rho(x)rho(y)-(-1)^{|x||y|}rho(y)rho(x) are checked on all basis pairs. Tensor layout [n+1,d,d] with the +/-1 grading operator first.");
        law("Tensor products use x.(v tensor w)=x.v tensor w+(-1)^{|x||v|}v tensor x.w; duals (x.f)(v)=-(-1)^{|x||f|}f(x.v). Intertwiners of parity p solve T rho_V(x)=(-1)^{p|x|}rho_W(x)T exactly.");
        law("absolutely-irreducible is Burnside's criterion (envelope = End V). proper-submodule-witness is a bounded search: an empty result is not an irreducibility proof; use absolutely-irreducible for that.");
    }
}
