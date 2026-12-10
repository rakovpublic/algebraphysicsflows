package algebra.concrete;
import mathematics.structures.FiniteHochschildChain;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.Arrays;

public final class FiniteHochschildAlgebra extends ConcreteAlgebra<FiniteHochschildChain> {
    public FiniteHochschildAlgebra(ConcreteMathematics m) {
        super(carrier("HochschildChain(Q[G])",FiniteHochschildChain.class,"Exact normalized finite group-algebra Hochschild mixed complex",a->true),m.unit);
        closed("add",true,FiniteHochschildChain::add);
        unary("boundary",algebra(),algebra(),true,FiniteHochschildChain::boundary);
        unary("connes-B",algebra(),algebra(),true,FiniteHochschildChain::connes);
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,FiniteHochschildChain::coefficients);
        unary("degree",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.degree()));
        unary("degree-zero",m.groupHopf.algebra(),algebra(),true,a->new FiniteHochschildChain(a,0,a.coefficients()));
        binary("hochschild-dimension",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(a,k)->BigInteger.valueOf(a.hochschildDimension(k.intValueExact())));
        binary("cyclic-dimension",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(a,k)->BigInteger.valueOf(a.cyclicDimension(k.intValueExact())));
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,FiniteHochschildChain::equals);
        law("Normalized complex C_n=Q[G] tensor (Q[G]/Q1)^n, labels 1..|G|-1 in bar slots, |G|<=4, n<=4.");
        law("Hochschild b and normalized Connes B use cyclic signs; HH and ordinary HC dimensions computed by exact matrix ranks through degree 3.");
        law("No general algebra presentation, induced maps, reduced cyclic homology or unbounded tensor materialization is claimed.");
    }
}
