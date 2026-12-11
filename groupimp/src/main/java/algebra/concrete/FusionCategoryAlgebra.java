package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** G9: multiplicity-free fusion categories with exact F/R-symbols over number fields; pentagon/hexagon verification, gauge action, dimensions, twists, S-matrix and Verlinde. */
public final class FusionCategoryAlgebra extends ConcreteAlgebra<FusionCategoryElement> {
    public FusionCategoryAlgebra(ConcreteMathematics m,Algebra<NumberFieldElement> fields) {
        super(carrier("Fusion(Qbar)",FusionCategoryElement.class,"Grothendieck-ring element of a validated multiplicity-free fusion category with exact F/R-symbols in a number field (rank<=8)",a->true),m.unit);
        constant("fibonacci",FusionCategoryElement.fibonacci().simple(1));
        constant("ising",FusionCategoryElement.ising().simple(1));
        binary("pointed",m.naturals.algebra(),m.integers.algebra(),algebra(),true,(n,k)->FusionCategoryElement.pointed(index(n,FusionCategoryElement.MAX_RANK),k.intValueExact(),null).simple(0));
        binary("pointed-braided",m.naturals.algebra(),m.integers.algebra(),algebra(),true,(n,q)->FusionCategoryElement.pointed(index(n,FusionCategoryElement.MAX_RANK),0,q.intValueExact()).simple(0));
        binary("tambara-yamagami",m.naturals.algebra(),m.integers.algebra(),algebra(),true,(n,s)->FusionCategoryElement.tambaraYamagami(index(n,FusionCategoryElement.MAX_RANK-1),s.intValueExact()).simple(0));
        unary("fusion-ring",m.tensors.algebra(),algebra(),true,t->new FusionCategoryElement.Structure(FusionCategoryElement.fusionFromTensor(t),null,null,null).simple(0));
        binary("with-F",algebra(),m.tensors.algebra(),algebra(),true,(x,t)->{FusionCategoryElement.Structure s=x.structure();NumberFieldElement.Field k=fieldOf(s,t);return new FusionCategoryElement(new FusionCategoryElement.Structure(s.fusionRules(),k,FusionCategoryElement.symbolsFromTensor(s,k,t,6),null),x.coordinates());});
        binary("with-field",algebra(),m.polynomials.algebra(),algebra(),true,(x,p)->{FusionCategoryElement.Structure s=x.structure();if(s.hasF())throw MathFailure.undefined("Field can only be chosen before F-symbols are supplied");return new FusionCategoryElement(new FusionCategoryElement.Structure(s.fusionRules(),new NumberFieldElement.Field(p),null,null),x.coordinates());});
        binary("with-R",algebra(),m.tensors.algebra(),algebra(),true,(x,t)->{FusionCategoryElement.Structure s=x.structure();if(!s.hasF())throw MathFailure.undefined("Supply F-symbols first");return new FusionCategoryElement(new FusionCategoryElement.Structure(s.fusionRules(),s.field(),s.fSymbols(),FusionCategoryElement.symbolsFromTensor(s,s.field(),t,3)),x.coordinates());});
        binary("gauge-transform",algebra(),m.tensors.algebra(),algebra(),true,(x,t)->{FusionCategoryElement.Structure s=x.structure();return new FusionCategoryElement(s.gauge(FusionCategoryElement.symbolsFromTensor(s,s.field(),t,3)),x.coordinates());});
        binary("simple",algebra(),m.naturals.algebra(),algebra(),true,(x,a)->x.structure().simple(index(a,x.structure().rank()-1)));
        closed("add",true,FusionCategoryElement::add); closed("multiply",true,FusionCategoryElement::multiply);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,FusionCategoryElement::scale);
        unary("dual",algebra(),algebra(),false,FusionCategoryElement::dual);
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,FusionCategoryElement::coordinates);
        unary("rank",algebra(),m.naturals.algebra(),false,x->nat(x.structure().rank()));
        binary("fusion-matrix",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(x,a)->x.structure().fusionMatrix(index(a,x.structure().rank()-1)));
        binary("fusion-characteristic-polynomial",algebra(),m.naturals.algebra(),m.polynomials.algebra(),true,(x,a)->x.structure().fusionMatrix(index(a,x.structure().rank()-1)).characteristicPolynomial());
        unary("pentagon-equations-checked",algebra(),m.naturals.algebra(),true,x->{if(!x.structure().hasF())throw MathFailure.undefined("No F-symbols");return java.math.BigInteger.valueOf(x.structure().pentagon());});
        unary("hexagon-equations-checked",algebra(),m.naturals.algebra(),true,x->{if(!x.structure().hasR())throw MathFailure.undefined("No R-symbols");return java.math.BigInteger.valueOf(x.structure().hexagons());});
        unary("has-F",algebra(),m.booleans.algebra(),false,x->x.structure().hasF());
        unary("is-braided",algebra(),m.booleans.algebra(),false,x->x.structure().hasR());
        unary("quantum-dimension",algebra(),fields,true,FusionCategoryElement::dimension);
        unary("global-dimension",algebra(),fields,true,x->x.structure().globalDimension());
        binary("norm-squared-dimension",algebra(),m.naturals.algebra(),fields,true,(x,a)->x.structure().normSquared(index(a,x.structure().rank()-1)));
        binary("twist",algebra(),m.naturals.algebra(),fields,true,(x,a)->x.structure().twists()[index(a,x.structure().rank()-1)]);
        unary("s-matrix-determinant",algebra(),fields,true,x->FusionCategoryElement.sDeterminant(x.structure()));
        unary("is-modular",algebra(),m.booleans.algebra(),true,x->x.structure().modular());
        unary("verlinde-holds",algebra(),m.booleans.algebra(),true,x->x.structure().verlinde());
        unary("fusion-tensor",algebra(),m.tensors.algebra(),false,x->FusionCategoryElement.fusionToTensor(x.structure()));
        unary("f-symbol-tensor",algebra(),m.tensors.algebra(),true,x->FusionCategoryElement.symbolsToTensor(x.structure(),x.structure().fSymbols(),6));
        unary("r-symbol-tensor",algebra(),m.tensors.algebra(),true,x->FusionCategoryElement.symbolsToTensor(x.structure(),x.structure().rSymbols(),3));
        unary("coefficient-field-modulus",algebra(),m.polynomials.algebra(),true,x->{if(x.structure().field()==null)throw MathFailure.undefined("No coefficient field");return x.structure().field().modulus();});
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,FusionCategoryElement::equals);
        law("Fusion rules N in {0,1} must be associative, unital (label 0) and duality-compatible; F-matrices must be invertible and unit-normalised; the pentagon is checked on every admissible label tuple and, with R, both hexagons, exactly in K.");
        law("Symbol tensors: F has shape [r]^6 x [K:Q] indexed (a,b,c,d,e,f) for F^{abc}_d[e][f]; R and gauges have shape [r]^3 x [K:Q] indexed (a,b,c). Gauge transformations re-run every check (pentagon/hexagon invariance is tested, not assumed).");
        law("quantum-dimension uses d_a=1/F^{a a* a}_a[1][1] (trivial Frobenius-Schur gauge) and is checked to be a fusion character; global-dimension and norm-squared-dimension use the gauge-invariant d_a d_{a*}. Twists theta_a=(1/d_a) sum_c d_c R^{aa}_c, S_ab=sum_c N_{a*b}^c d_c theta_c/(theta_a theta_b); Verlinde is verified label by label.");
        law("Fibonacci (Q(zeta_5)), Ising (Q(zeta_16)), Vec_{Z_n}^{omega_k}, bicharacter braidings on Z_n and Tambara-Yamagami TY(Z_n,chi,+-1/sqrt n) over the exact compositum Q(zeta_n,sqrt n) are built from formulas and then validated by the same checks.");
    }
    private static NumberFieldElement.Field fieldOf(FusionCategoryElement.Structure s,RationalTensor t) { if(s.field()==null) throw MathFailure.undefined("Choose the coefficient field first (with-field)"); return s.field(); }
}
