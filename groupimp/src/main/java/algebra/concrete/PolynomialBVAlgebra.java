package algebra.concrete;
import mathematics.calculus.PolynomialBV;

public final class PolynomialBVAlgebra extends ConcreteAlgebra<PolynomialBV> {
    public PolynomialBVAlgebra(ConcreteMathematics m) {
        super(carrier("PolynomialBV(Q)",PolynomialBV.class,"Exact polynomial odd cotangent BV coordinate algebra",a->true),m.unit);
        closed("add",true,PolynomialBV::add); closed("multiply",true,PolynomialBV::multiply);
        closed("antibracket",true,PolynomialBV::antibracket); closed("differential-on",true,PolynomialBV::differentialOn);
        unary("laplacian",algebra(),algebra(),false,PolynomialBV::laplacian);
        unary("classical-master-residual",algebra(),algebra(),true,PolynomialBV::classicalMasterResidual);
        binary("quantum-master-residual",algebra(),m.rationals.algebra(),algebra(),true,PolynomialBV::quantumMasterResidual);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,PolynomialBV::scale);
        unary("coordinates",algebra(),m.polynomialForms.algebra(),false,PolynomialBV::coordinates);
        unary("from-coordinates",m.polynomialForms.algebra(),algebra(),true,PolynomialBV::new);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,PolynomialBV::equals);
        law("q_i even, theta_i odd; reuses polynomial-form coordinates only as a graded algebra, not their geometric pullback law.");
        law("Delta=sum partial_q_i partial_theta_i (left odd derivative); bracket {q_i,theta_j}=delta_ij, odd degree -1; Delta^2=0.");
        law("S must be even. CME=1/2{S,S}=0; QME residual=1/2{S,S}-h Delta S in exp(S/h) convention, with rational h specialization.");
        law("At most 8 pairs and 4096 coefficient terms; no renormalized QFT measure, general BV cohomology solver or quantum anomaly-cancellation claim.");
    }
}
