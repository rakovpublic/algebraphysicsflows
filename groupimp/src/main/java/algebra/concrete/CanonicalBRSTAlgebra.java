package algebra.concrete;
import mathematics.calculus.*;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;

public final class CanonicalBRSTAlgebra extends ConcreteAlgebra<CanonicalBRSTState>{
    public CanonicalBRSTAlgebra(ConcreteMathematics m){
        super(carrier("CanonicalBRST(Q)",CanonicalBRSTState.class,"Checked polynomial BFV constraint systems with ghosts and antighost momenta",a->true),m.unit);
        closed("add",true,CanonicalBRSTState::add);closed("multiply",true,CanonicalBRSTState::multiply);closed("poisson",true,CanonicalBRSTState::poisson);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,CanonicalBRSTState::scale);
        binary("from-constraints",m.polynomialMaps.algebra(),m.tensors.algebra(),algebra(),true,CanonicalBRSTState::fromConstraints);
        unary("translation-system",m.unit,algebra(),false,u->CanonicalBRSTState.translation());
        unary("affine-line-system",m.unit,algebra(),false,u->CanonicalBRSTState.affineLine());
        unary("charge",algebra(),algebra(),false,CanonicalBRSTState::charge);
        unary("differential",algebra(),algebra(),true,CanonicalBRSTState::differential);
        unary("is-cocycle",algebra(),m.booleans.algebra(),true,a->a.differential().coordinates().isZero());
        unary("ghost-number",algebra(),m.integers.algebra(),true,a->BigInteger.valueOf(a.ghostNumber()));
        unary("filtration",algebra(),m.integers.algebra(),false,a->BigInteger.valueOf(a.filtration()));
        unary("coordinates",algebra(),m.polynomialForms.algebra(),false,CanonicalBRSTState::coordinates);
        binary("with-coordinates",algebra(),m.polynomialForms.algebra(),algebra(),true,(a,f)->new CanonicalBRSTState(a.constraints(),f));
        binary("physical-coordinate",algebra(),m.naturals.algebra(),algebra(),true,(a,n)->a.physicalCoordinate(index(n,3)));
        binary("ghost-antighost-coordinate",algebra(),m.naturals.algebra(),algebra(),true,(a,n)->a.oddCoordinate(index(n,5)));
        unaryFlat("constraint-generators",algebra(),algebra(),false,a->{List<CanonicalBRSTState> out=new ArrayList<>();for(MultivariatePolynomial p:a.constraints().generators())out.add(new CanonicalBRSTState(a.constraints(),PolynomialDifferentialForm.scalar(p)));return out;});
        binary("cohomology-dimension",algebra(),m.finiteVectors.algebra(),m.naturals.algebra(),true,(a,v)->{int[] s=sector(v);return BigInteger.valueOf(a.cohomologyDimension(s[0],s[1]));});
        flat("cohomology-representatives",algebra(),m.finiteVectors.algebra(),algebra(),true,(a,v)->{int[] s=sector(v);return a.cohomologyRepresentatives(s[0],s[1]);});
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,CanonicalBRSTState::equals);
        law("Even Poisson brackets {q_i,p_j}=delta_ij, {c^a,b_b}=delta^a_b; c and b odd, ghost numbers +1 and -1. Left odd derivatives fix all signs.");
        law("Omega=c^a G_a-(1/2) f^a_bc c^b c^c b_a. Supplied quadratic constraints must close exactly and {Omega,Omega}=0 is checked before accepting the problem; s={Omega,-}.");
        law("Finite cohomology is computed on the invariant filtration deg_physical + max(1,max deg G)*antighost_count<=B, B<=3; sector basis<=256. No projection of s out of the subcomplex is allowed. Boundary-cutoff classes are not automatically full physical-state cohomology.");
    }
    private static int index(BigInteger n,int max){if(n.signum()<0||n.compareTo(BigInteger.valueOf(max))>0)throw MathFailure.undefined("BRST coordinate index outside implementation range");return n.intValueExact();}
    private static int[] sector(RationalVector v){if(v.dimension()!=2)throw MathFailure.undefined("Cohomology sector is [ghost number,filtration cutoff]");int[] s=new int[2];for(int i=0;i<2;i++){Rational q=v.get(i);if(!q.denominator().equals(BigInteger.ONE)||q.numerator().abs().compareTo(BigInteger.valueOf(3))>0)throw MathFailure.undefined("Integral BRST sector in -3..3 required");s[i]=q.numerator().intValueExact();}if(s[1]<0)throw MathFailure.undefined("Filtration cutoff must be nonnegative");return s;}
}
