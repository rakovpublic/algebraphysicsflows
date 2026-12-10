package algebra.concrete;
import mathematics.structures.FiniteGroupHopf;
import mathematics.linear.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;

public final class FiniteGroupHopfAlgebra extends ConcreteAlgebra<FiniteGroupHopf> {
    public FiniteGroupHopfAlgebra(ConcreteMathematics m) {
        super(carrier("FiniteGroupHopf(Q)",FiniteGroupHopf.class,"Validated Q[G] and finite dual Q^G",a->true),m.unit);
        closed("add",true,FiniteGroupHopf::add); closed("multiply",true,FiniteGroupHopf::multiply);
        unary("antipode",algebra(),algebra(),false,FiniteGroupHopf::antipode);
        unary("unit",algebra(),algebra(),false,FiniteGroupHopf::unit);
        unary("dual-coordinates",algebra(),algebra(),false,FiniteGroupHopf::dualCoordinates);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,FiniteGroupHopf::scale);
        binary("basis",algebra(),m.naturals.algebra(),algebra(),true,(a,k)->a.basis(k.intValueExact()));
        unary("coproduct",algebra(),m.tensors.algebra(),false,FiniteGroupHopf::coproduct);
        unary("counit",algebra(),m.rationals.algebra(),false,FiniteGroupHopf::counit);
        unary("coefficients",algebra(),m.finiteVectors.algebra(),false,FiniteGroupHopf::coefficients);
        unary("dimension",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.dimension()));
        unary("is-group-like",algebra(),m.booleans.algebra(),false,FiniteGroupHopf::groupLike);
        unary("is-primitive",algebra(),m.booleans.algebra(),false,FiniteGroupHopf::primitive);
        unary("verify-identities",algebra(),m.booleans.algebra(),true,FiniteGroupHopf::verifyIdentities);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,FiniteGroupHopf::equals);
        binary("from-group-table",m.rectangularMatrices.algebra(),m.finiteVectors.algebra(),algebra(),true,(a,c)->{
            if(a.rows()!=a.columns()) throw MathFailure.invalid("Square group table required");
            if(a.rows()>32) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Group table limit 32");
            int[][] t=new int[a.rows()][a.rows()];
            for(int i=0;i<a.rows();i++) for(int j=0;j<a.rows();j++) {
                if(!a.get(i,j).denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("Integral group table required");
                t[i][j]=a.get(i,j).numerator().intValueExact();
            }
            return new FiniteGroupHopf(t,false,c);
        });
        law("Identity label 0; supplied table checked for closure, associativity, unit and inverses, order<=32.");
        law("Q[G]: Delta(g)=g tensor g, epsilon(g)=1, S(g)=g^-1; dual uses pointwise multiplication and Delta(f)(g,h)=f(gh).");
        law("Basis-exhaustive coassociativity, counit, antipode and bialgebra validators capped at order 8; no quantum group claimed.");
    }
}
