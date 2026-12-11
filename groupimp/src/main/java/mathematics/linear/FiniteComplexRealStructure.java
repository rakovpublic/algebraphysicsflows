package mathematics.linear;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Genuine antiunitary J=U K on Gaussian-rational finite Hilbert space, with the standard KO sign convention. */
public final class FiniteComplexRealStructure implements Serializable {
    private static final long serialVersionUID=1L;
    private static final int[] EPS={1,1,-1,-1,-1,-1,1,1},EPS_D={1,-1,1,1,1,-1,1,1};
    private final ComplexOperator u;
    private final int ko;
    public FiniteComplexRealStructure(ComplexOperator u,int ko){this.u=Objects.requireNonNull(u);this.ko=ko;if(ko<0||ko>7)throw MathFailure.invalid("KO dimension must be 0..7");if(!u.unitary())throw MathFailure.invalid("Antiunitary J needs unitary U");ComplexOperator expected=ComplexOperator.real(RationalMatrix.identity(u.matrix().rows())).scale(new RationalComplex(Rational.of(EPS[ko]),Rational.ZERO));if(!u.multiply(u.conjugate()).equals(expected))throw MathFailure.invalid("J squared disagrees with the supplied KO dimension");}
    public ComplexOperator unitaryPart(){return u;}
    public int koDimension(){return ko;}
    public ComplexOperator conjugateByJ(ComplexOperator a){return u.multiply(a.conjugate()).multiply(u.adjoint());}
    public boolean verify(FiniteComplexSpectralTriple triple){if(triple.dirac().matrix().rows()!=u.matrix().rows()||triple.even()!=((ko&1)==0))return false;if(!conjugateByJ(triple.dirac()).equals(triple.dirac().scale(new RationalComplex(Rational.of(EPS_D[ko]),Rational.ZERO))))return false;if(triple.even()){int sign=(ko%4)==0?1:-1;if(!conjugateByJ(triple.grading()).equals(triple.grading().scale(new RationalComplex(Rational.of(sign),Rational.ZERO))))return false;}
        List<ComplexOperator> star=new ArrayList<>(triple.generators());for(ComplexOperator a:triple.generators())if(!star.contains(a.adjoint()))star.add(a.adjoint());for(ComplexOperator a:star)for(ComplexOperator b:star){ComplexOperator opposite=conjugateByJ(b.adjoint());if(!a.commutator(opposite).matrix().isZero()||!triple.dirac().commutator(a).commutator(opposite).matrix().isZero())return false;}return true;}
    @Override public String toString(){return "AntiunitaryRealStructure(KO="+ko+",J=U K,U="+u+")";}
}
