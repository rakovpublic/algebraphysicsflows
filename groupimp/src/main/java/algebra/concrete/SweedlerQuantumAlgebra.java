package algebra.concrete;
import mathematics.structures.*;
import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import java.math.BigInteger;

public final class SweedlerQuantumAlgebra extends ConcreteAlgebra<SweedlerHopfElement>{
    public SweedlerQuantumAlgebra(ConcreteMathematics m){
        super(carrier("TaftH4(Q)",SweedlerHopfElement.class,"Triangular Sweedler quantum Hopf algebra at q=-1",a->true),m.unit);
        closed("add",false,SweedlerHopfElement::add);closed("multiply",false,SweedlerHopfElement::multiply);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,SweedlerHopfElement::scale);
        unary("from-coordinates",m.finiteVectors.algebra(),algebra(),true,SweedlerHopfElement::new);
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,SweedlerHopfElement::coefficients);
        unary("associative-element",algebra(),m.finiteAssociative.algebra(),false,SweedlerHopfElement::associative);
        unary("coproduct",algebra(),m.tensors.algebra(),false,SweedlerHopfElement::coproduct);
        unary("counit",algebra(),m.rationals.algebra(),false,SweedlerHopfElement::counit);
        unary("antipode",algebra(),algebra(),false,SweedlerHopfElement::antipode);
        unary("universal-R",algebra(),m.tensors.algebra(),false,a->SweedlerHopfElement.universalR());
        unary("verify-hopf",algebra(),m.booleans.algebra(),false,SweedlerHopfElement::verifyHopf);
        unary("verify-quasitriangular",algebra(),m.booleans.algebra(),false,SweedlerHopfElement::verifyQuasitriangular);
        unary("fundamental-action",algebra(),m.rectangularMatrices.algebra(),false,SweedlerHopfElement::fundamentalAction);
        unary("tensor-action",algebra(),m.rectangularMatrices.algebra(),false,SweedlerHopfElement::tensorAction);
        unary("fundamental-braiding",algebra(),m.rectangularMatrices.algebra(),false,SweedlerHopfElement::fundamentalBraiding);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,SweedlerHopfElement::equals);
        binary("q-integer",m.rationals.algebra(),m.naturals.algebra(),m.rationals.algebra(),true,(q,n)->SweedlerHopfElement.qInteger(q,index(n)));
        binary("q-factorial",m.rationals.algebra(),m.naturals.algebra(),m.rationals.algebra(),true,(q,n)->SweedlerHopfElement.qFactorial(q,index(n)));
        binary("q-binomial",m.rationals.algebra(),m.finiteVectors.algebra(),m.rationals.algebra(),true,(q,v)->{if(v.dimension()!=2)throw MathFailure.undefined("Binomial indices are [n,k]");return SweedlerHopfElement.qBinomial(q,integral(v.get(0)),integral(v.get(1)));});
        law("H4: g^2=1, x^2=0, gx=-xg, Delta x=1 tensor x+x tensor g, Sx=gx; basis (1,g,x,gx). Ordinary finite group algebras are not relabelled quantum groups.");
        law("R=(1 tensor 1+1 tensor g+g tensor 1-g tensor g)/2. Full Hopf, quasitriangular, triangular and Yang-Baxter equations computed, not stored flags. Fundamental braiding comes from this actual R.");
        law("Gaussian q-integers/factorials/binomials are polynomial sums/recurrences, valid at roots of unity without division by q-factorials; q!=0 and n<=32. This is one Taft example, not general U_q(g).");
    }
    private static int index(BigInteger n){if(n.signum()<0||n.compareTo(BigInteger.valueOf(32))>0)throw MathFailure.undefined("q-polynomial index 0..32 required");return n.intValueExact();}
    private static int integral(Rational q){if(!q.denominator().equals(BigInteger.ONE))throw MathFailure.undefined("Integral q-binomial indices required");return index(q.numerator());}
}
