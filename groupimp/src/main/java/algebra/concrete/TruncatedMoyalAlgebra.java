package algebra.concrete;
import mathematics.calculus.TruncatedMoyal;
import mathematics.core.MathFailure;
import java.math.BigInteger;

public final class TruncatedMoyalAlgebra extends ConcreteAlgebra<TruncatedMoyal> {
    public TruncatedMoyalAlgebra(ConcreteMathematics m) {
        super(carrier("Moyal(Q[q,p],h)",TruncatedMoyal.class,"Exact formal one/two-pair canonical Moyal family with declared finite h-order",a->true),m.unit);
        closed("add",true,TruncatedMoyal::add); closed("star",true,TruncatedMoyal::multiply);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,TruncatedMoyal::scale);
        unary("multiply-by-h",algebra(),algebra(),false,TruncatedMoyal::shift);
        binary("coefficient",algebra(),m.naturals.algebra(),m.multivariatePolynomials.algebra(),true,(a,k)->{if(k.signum()<0||k.compareTo(BigInteger.valueOf(a.order()))>0)throw MathFailure.undefined("Coefficient outside declared h-order");return a.coefficient(k.intValueExact());});
        unary("order",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.order()));
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,TruncatedMoyal::equals);
        binary("constant-series",m.multivariatePolynomials.algebra(),m.naturals.algebra(),algebra(),true,(a,k)->{
            if(k.compareTo(BigInteger.valueOf(6))>0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Moyal order limit 6"); return TruncatedMoyal.constant(a,k.intValue());
        });
        binary("canonical-poisson",m.multivariatePolynomials.algebra(),m.multivariatePolynomials.algebra(),m.multivariatePolynomials.algebra(),true,TruncatedMoyal::poisson);
        unary("is-Poisson-Casimir",algebra(),m.booleans.algebra(),false,TruncatedMoyal::poissonCasimir);
        unary("is-canonical-Poisson-map",m.polynomialMaps.algebra(),m.booleans.algebra(),true,TruncatedMoyal::poissonMap);
        binary("affine-Poisson-pullback",algebra(),m.polynomialMaps.algebra(),algebra(),true,TruncatedMoyal::affinePoissonPullback);
        unary("inverse-affine-Poisson-map",m.polynomialMaps.algebra(),m.polynomialMaps.algebra(),true,TruncatedMoyal::inverseAffinePoisson);
        law("One or two ordered canonical pairs (q0,p0,...), {qi,pj}=delta_ij. Legacy algebra name is retained for compatibility. The multi-index exponential star product is exact modulo h^(N+1), N<=6.");
        law("Coefficients exact rational polynomials; real formal h, no imaginary unit inserted. Equality includes truncation order.");
        law("Degree<=32 and <=256 terms per coefficient; aggregate product budget 10^6. No all-orders output or general Poisson-manifold quantization.");
    }
}
