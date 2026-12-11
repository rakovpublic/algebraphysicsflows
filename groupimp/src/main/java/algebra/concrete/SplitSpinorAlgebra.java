package algebra.concrete;
import mathematics.linear.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;

public final class SplitSpinorAlgebra extends ConcreteAlgebra<SplitSpinorState>{
    public SplitSpinorAlgebra(ConcreteMathematics m){
        super(carrier("SplitSpinor(Qi)",SplitSpinorState.class,"Minimal Q(i) spinor modules for split Cl(n,n), n=1..3",a->true),m.unit);
        unary("vacuum",m.naturals.algebra(),algebra(),true,n->SplitSpinorState.vacuum(index(n,3)));
        closed("add",true,SplitSpinorState::add);
        binary("scale",algebra(),m.complexRationals.algebra(),algebra(),false,SplitSpinorState::scale);
        unary("conjugate",algebra(),algebra(),false,SplitSpinorState::conjugate);
        unary("is-Majorana",algebra(),m.booleans.algebra(),false,SplitSpinorState::majorana);
        unary("chirality",algebra(),algebra(),false,SplitSpinorState::chirality);
        unary("Weyl-plus",algebra(),algebra(),false,a->a.weyl(true));
        unary("Weyl-minus",algebra(),algebra(),false,a->a.weyl(false));
        unary("is-Weyl-plus",algebra(),m.booleans.algebra(),false,a->a.isWeyl(true));
        unary("is-Weyl-minus",algebra(),m.booleans.algebra(),false,a->a.isWeyl(false));
        unary("dimension",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.dimension()));
        unary("real-coordinates",algebra(),m.finiteVectors.algebra(),false,SplitSpinorState::real);
        unary("imaginary-coordinates",algebra(),m.finiteVectors.algebra(),false,SplitSpinorState::imaginary);
        unary("chirality-matrix",algebra(),m.rectangularMatrices.algebra(),false,SplitSpinorState::chiralityMatrix);
        unary("verify-minimal-representation",algebra(),m.booleans.algebra(),false,SplitSpinorState::verifyMinimalRepresentation);
        binary("gamma-action",algebra(),m.naturals.algebra(),algebra(),true,(a,n)->a.gamma(index(n,5)));
        binary("gamma-matrix",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(a,n)->a.gammaMatrix(index(n,5)));
        binary("clifford-action",algebra(),m.clifford.algebra(),algebra(),true,SplitSpinorState::cliffordAction);
        binary("clifford-matrix",algebra(),m.clifford.algebra(),m.rectangularMatrices.algebra(),true,SplitSpinorState::representation);
        binary("Pin-action",algebra(),m.pin.algebra(),algebra(),true,SplitSpinorState::pinAction);
        binary("inner-product",algebra(),algebra(),m.complexRationals.algebra(),true,SplitSpinorState::innerProduct);
        binary("spin-connection-coefficient",algebra(),m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),true,SplitSpinorState::spinConnection);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,SplitSpinorState::equals);
        law("Cl(n,n) acts minimally on Lambda Q^n tensor Q(i), n=1..3: gamma_i=e_i wedge+insertion_i and gamma_(n+i)=e_i wedge-insertion_i. Span rank verifies the full endomorphism algebra, not a guessed minimal dimension.");
        law("Chirality=(-1)^exterior_degree; conjugation is actual Q(i) conjugation. Majorana and Weyl conditions are checked on data and commute for these split real forms. Not a general signature/Lorentz classification.");
        law("The standard Hermitian inner product is available but is not asserted invariant under the noncompact Spin(n,n) group. A supplied so(Q) matrix gives a finite spin-connection coefficient, not a differential-geometric connection.");
    }
    private static int index(BigInteger n,int max){if(n.signum()<0||n.compareTo(BigInteger.valueOf(max))>0)throw MathFailure.undefined("Split-spinor index outside supported range");return n.intValueExact();}
}
