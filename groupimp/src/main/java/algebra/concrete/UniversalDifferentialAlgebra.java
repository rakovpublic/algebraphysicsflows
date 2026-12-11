package algebra.concrete;
import mathematics.structures.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;

public final class UniversalDifferentialAlgebra extends ConcreteAlgebra<UniversalDifferentialForm>{
    public UniversalDifferentialAlgebra(ConcreteMathematics m){
        super(carrier("UniversalOmega(Q)",UniversalDifferentialForm.class,"Normalized universal NC forms over a checked finite associative algebra",a->true),m.unit);
        closed("add",true,UniversalDifferentialForm::add);closed("multiply",true,UniversalDifferentialForm::multiply);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,UniversalDifferentialForm::scale);
        unary("from-element",m.finiteAssociative.algebra(),algebra(),false,UniversalDifferentialForm::fromElement);
        unary("to-element",algebra(),m.finiteAssociative.algebra(),true,UniversalDifferentialForm::toElement);
        unary("differential",algebra(),algebra(),true,UniversalDifferentialForm::differential);
        unary("hochschild-boundary",algebra(),algebra(),true,UniversalDifferentialForm::boundary);
        unary("connes",algebra(),algebra(),true,UniversalDifferentialForm::connes);
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,UniversalDifferentialForm::coefficients);
        unary("degree",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.degree()));
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,UniversalDifferentialForm::equals);
        binary("hochschild-dimension",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(a,n)->BigInteger.valueOf(a.hochschildDimension(index(n))));
        binary("cyclic-dimension",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(a,n)->BigInteger.valueOf(a.cyclicDimension(index(n))));
        law("Omega^n=A tensor (A/Q1)^n, n<=4, basis<=4096. Product uses (da)b=d(ab)-a db; d^2=0 and graded Leibniz hold within output bounds.");
        law("The same normalized basis carries Hochschild b and Connes B for arbitrary validated finite presentations; HH/HC degrees<=3, dense matrices<=512. Not a continuum or general symbolic calculus.");
    }
    private static int index(BigInteger n){if(n.signum()<0||n.compareTo(BigInteger.valueOf(3))>0)throw MathFailure.undefined("Homology degree 0..3 required");return n.intValueExact();}
}
