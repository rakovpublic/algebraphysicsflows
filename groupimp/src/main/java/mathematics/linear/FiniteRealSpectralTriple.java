package mathematics.linear;
import mathematics.core.MathFailure;
import mathematics.numbers.*;
import java.io.Serializable;
import java.util.*;

/** Supplied finite real matrix *-algebra generators on standard Euclidean H, self-adjoint D, optional even grading. */
public final class FiniteRealSpectralTriple implements Serializable {
    private static final long serialVersionUID=1L;
    private final List<RationalOperator> generators;
    private final RationalOperator dirac,grading;
    public FiniteRealSpectralTriple(List<RationalOperator> generators,RationalOperator dirac,RationalOperator grading) {
        this.dirac=Objects.requireNonNull(dirac); this.grading=grading; int n=dirac.matrix().rows();
        if(!dirac.selfAdjoint()) throw MathFailure.invalid("Finite spectral D must be self-adjoint");
        List<RationalOperator> copy=new ArrayList<>();
        for(RationalOperator a:generators) {
            if(a.matrix().rows()!=n) throw MathFailure.invalid("Representation dimension mismatch"); copy.add(a);
        }
        if(copy.isEmpty()) throw MathFailure.invalid("Supply at least one represented algebra generator");
        this.generators=Collections.unmodifiableList(copy);
        if(grading!=null) {
            if(grading.matrix().rows()!=n||!grading.selfAdjoint()||!grading.multiply(grading).matrix().equals(RationalMatrix.identity(n))) throw MathFailure.invalid("Even grading must be a self-adjoint involution");
            if(!grading.multiply(dirac).add(dirac.multiply(grading)).matrix().isZero()) throw MathFailure.invalid("Grading must anticommute with D");
            for(RationalOperator a:copy) if(!grading.commutator(a).matrix().isZero()) throw MathFailure.invalid("Grading must commute with the algebra representation");
        }
    }
    public RationalOperator dirac() { return dirac; }
    public boolean even() { return grading!=null; }
    public RationalOperator grading() { if(grading==null) throw MathFailure.undefined("Odd triple has no supplied grading"); return grading; }
    public List<RationalOperator> generators() { return generators; }
    public List<RationalOperator> commutators() {
        List<RationalOperator> out=new ArrayList<>(); for(RationalOperator a:generators) out.add(dirac.commutator(a)); return out;
    }
    /** Real linear J candidate: only order-zero/order-one equations checked, no antiunitary complex interpretation. */
    public boolean firstOrderForRealJ(RationalOperator j) {
        if(j.matrix().rows()!=dirac.matrix().rows()||!j.unitary()) throw MathFailure.undefined("J must be an orthogonal real matrix of the represented dimension");
        // The represented algebra is a *-algebra: supplied generators alone need not be *-closed.
        List<RationalOperator> starGenerators=new ArrayList<>(generators);
        for(RationalOperator a:generators) if(!starGenerators.contains(a.adjoint())) starGenerators.add(a.adjoint());
        for(RationalOperator a:starGenerators) for(RationalOperator b:starGenerators) {
            RationalOperator opposite=j.multiply(b.adjoint()).multiply(j.adjoint());
            if(!a.commutator(opposite).matrix().isZero()||!dirac.commutator(a).commutator(opposite).matrix().isZero()) return false;
        }
        return true;
    }
    public static FiniteRealSpectralTriple twoPoint(Rational d) {
        Rational z=Rational.ZERO,o=Rational.ONE;
        RationalOperator a=new RationalOperator(new RationalMatrix(new Rational[][]{{o,z},{z,z}}));
        RationalOperator b=new RationalOperator(new RationalMatrix(new Rational[][]{{z,z},{z,o}}));
        RationalOperator dirac=new RationalOperator(new RationalMatrix(new Rational[][]{{z,d},{d,z}}));
        RationalOperator g=new RationalOperator(new RationalMatrix(new Rational[][]{{o,z},{z,o.negate()}}));
        return new FiniteRealSpectralTriple(Arrays.asList(a,b),dirac,g);
    }
    /** Connes distance only for the explicit two-point diagonal representation, including its actual D. */
    public Rational twoPointDistance() {
        if(dirac.matrix().rows()!=2||!generators.equals(twoPoint(Rational.ONE).generators)||dirac.matrix().get(0,0).signum()!=0||dirac.matrix().get(1,1).signum()!=0)
            throw MathFailure.undefined("Distance implementation restricted to canonical two-point triples");
        Rational d=dirac.matrix().get(0,1); if(d.signum()==0) throw MathFailure.undefined("Two-point distance is infinite for disconnected D=0");
        return Rational.ONE.divide(d.signum()<0?d.negate():d);
    }
    @Override public String toString() { return "FiniteRealTriple(A="+generators+",D="+dirac+",grading="+grading+")"; }
}
