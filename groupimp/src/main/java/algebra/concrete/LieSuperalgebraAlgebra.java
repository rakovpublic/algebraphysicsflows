package algebra.concrete;

import algebra.imp.Algebra;

import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** C2: generic finite-dimensional Lie superalgebras over Q from structure constants, with the generic CE-DGA constructor. */
public final class LieSuperalgebraAlgebra extends ConcreteAlgebra<LieSuperElement> {
    public LieSuperalgebraAlgebra(ConcreteMathematics m) {
        super(carrier("LieSuper(Q)",LieSuperElement.class,"Element of a structure-constant Lie superalgebra over Q (dim<=16)",a->true),m.unit);
        closed("add",true,LieSuperElement::add); closed("bracket",true,LieSuperElement::bracket);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,LieSuperElement::scale);
        binary("from-structure",m.finiteVectors.algebra(),m.tensors.algebra(),algebra(),true,(p,t)->new LieSuperElement(new LieSuperElement.Structure(ints(p),t),ExactLinear.zeroVector(p.dimension())));
        unary("gl",m.finiteVectors.algebra(),algebra(),true,v->{int[] pq=pair(v);LieSuperElement.Structure g=LieSuperElement.Structure.gl(pq[0],pq[1]);return new LieSuperElement(g,ExactLinear.zeroVector(g.dimension()));});
        binary("from-supermatrix-pair",m.superMatrices.algebra(),m.superMatrices.algebra(),algebra(),true,(a,b)->{LieSuperElement.Structure g=LieSuperElement.Structure.generatedBySuperMatrices(Arrays.asList(a,b));return new LieSuperElement(g,ExactLinear.zeroVector(g.dimension()));});
        binary("basis",algebra(),m.naturals.algebra(),algebra(),true,(x,n)->x.structure().basis(index(n,LieSuperElement.MAX_DIMENSION-1)));
        binary("with-coordinates",algebra(),m.finiteVectors.algebra(),algebra(),true,(x,v)->new LieSuperElement(x.structure(),v));
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,LieSuperElement::coordinates);
        unary("parities",algebra(),m.finiteVectors.algebra(),false,x->ints2v(x.structure().parities()));
        unary("structure-constants",algebra(),m.tensors.algebra(),false,x->x.structure().constants());
        unary("parity",algebra(),m.naturals.algebra(),true,x->nat(x.parity()));
        binary("grade",algebra(),m.naturals.algebra(),algebra(),true,(x,n)->x.grade(index(n,1)));
        unary("adjoint-matrix",algebra(),m.rectangularMatrices.algebra(),false,LieSuperElement::adjointMatrix);
        unary("killing-form",algebra(),m.rectangularMatrices.algebra(),false,x->x.structure().killing());
        unaryFlat("center",algebra(),algebra(),false,x->wrap(x,x.structure().center()));
        unaryFlat("derived-subalgebra",algebra(),algebra(),false,x->wrap(x,x.structure().derived()));
        unary("lower-central-dimensions",algebra(),m.finiteVectors.algebra(),false,x->ints2v(x.structure().lowerCentralDimensions()));
        unary("derived-series-dimensions",algebra(),m.finiteVectors.algebra(),false,x->ints2v(x.structure().derivedDimensions()));
        unary("nilpotent",algebra(),m.booleans.algebra(),false,x->x.structure().nilpotent());
        unary("solvable",algebra(),m.booleans.algebra(),false,x->x.structure().solvable());
        unaryFlat("generated-ideal",algebra(),algebra(),false,x->wrap(x,x.structure().generatedIdeal(Collections.singletonList(x.coordinates()))));
        unaryFlat("generated-subalgebra",algebra(),algebra(),false,x->wrap(x,x.structure().generatedSubalgebra(Collections.singletonList(x.coordinates()))));
        binary("quotient-by-generated-ideal",algebra(),algebra(),algebra(),true,(x,y)->{LieSuperElement.Structure g=x.structure();List<RationalVector> i=g.generatedIdeal(Collections.singletonList(x.coordinates()));return new LieSuperElement(g.quotient(i),g.projectToQuotient(i,y.coordinates()));});
        unary("chevalley-eilenberg",algebra(),m.semiFreeDGAs.algebra(),true,x->x.structure().chevalleyEilenberg());
        unary("chevalley-eilenberg-exterior",algebra(),m.exteriorDGA.algebra(),true,x->x.structure().chevalleyEilenberg().toExterior());
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,LieSuperElement::equals);
        law("Bracket [e_i,e_j]=sum_k f[k][i][j] e_k with tensor shape [n,n,n]; homogeneity, super skew-symmetry and super-Jacobi [x,[y,z]]=[[x,y],z]+(-1)^{|x||y|}[y,[x,z]] are checked on all basis triples before acceptance.");
        law("Centre, derived/lower-central series, generated graded ideals/subalgebras and quotients are exact Q-linear algebra; quotient uses standard-vector complements. Classification of arbitrary Lie superalgebras is not attempted.");
        law("chevalley-eilenberg is the generic constructor: ghosts c^i of degree 1 and parity p_i, d c^k=-(1/2)sum (-1)^{p_i(p_j+1)} f^k_ij c^i c^j; SemiFreeDGA re-verifies d^2=0 on generators. Purely even input bridges to the existing exterior DGA.");
    }
    private static RationalVector ints2v(int[] a) { Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) r[i]=Rational.of(a[i]); return new RationalVector(r); }
    private static RationalVector ints2v(List<Integer> a) { Rational[] r=new Rational[a.size()]; for(int i=0;i<r.length;i++) r[i]=Rational.of(a.get(i)); return new RationalVector(r); }
    private static List<LieSuperElement> wrap(LieSuperElement x,List<RationalVector> vs) { List<LieSuperElement> out=new ArrayList<>(); for(RationalVector v:vs) out.add(new LieSuperElement(x.structure(),v)); return out; }
}
