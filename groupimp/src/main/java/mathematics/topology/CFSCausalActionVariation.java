package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.FiniteCausalFermionSystem;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Exact first and second operator-direction derivatives of the finite n=1 action.
 * x_i(t)=x_i+t*v_i; measure weights fixed. Restricted to strictly indefinite
 * operators and nonzero spectral discriminants on every positive-weight pair.
 * This is an unconstrained local variation, not a vacuum or constrained EL solver.
 */
public final class CFSCausalActionVariation implements Serializable {
    private static final long serialVersionUID=1L;
    private final FiniteCausalFermionSystem system;
    private final List<RationalMatrix> directions;
    public CFSCausalActionVariation(FiniteCausalFermionSystem system,List<RationalMatrix> directions) {
        this.system=Objects.requireNonNull(system);
        if(directions.size()!=system.size()) throw MathFailure.invalid("One tangent per support operator required");
        List<RationalMatrix> copy=new ArrayList<>();
        for(int i=0;i<system.size();i++) {
            RationalMatrix v=Objects.requireNonNull(directions.get(i));
            if(v.rows()!=2 || v.columns()!=2 || !v.equals(v.transpose()))
                throw MathFailure.invalid("Tangents must be symmetric 2 by 2 matrices");
            if(system.operator(i).determinant().signum()>=0)
                throw MathFailure.undefined("Strictly indefinite support required for an open admissible neighborhood");
            copy.add(v);
        }
        this.directions=Collections.unmodifiableList(copy);
    }
    /** Coefficients of det(x+t*v), in ascending order. */
    private static Rational[] determinantJet(RationalMatrix x,RationalMatrix v) {
        return new Rational[]{x.determinant(),
                x.get(0,0).multiply(v.get(1,1)).add(v.get(0,0).multiply(x.get(1,1)))
                .subtract(x.get(0,1).multiply(v.get(1,0))).subtract(v.get(0,1).multiply(x.get(1,0))),
                v.determinant()};
    }
    /** Coefficients of S(t) through t^2 on the certified local spectral branches. */
    private Rational[] jet() {
        Rational[] result={Rational.ZERO,Rational.ZERO,Rational.ZERO};
        for(int i=0;i<system.size();i++) for(int j=0;j<system.size();j++) {
            Rational w=system.weight(i).multiply(system.weight(j));
            if(w.signum()==0) continue;
            RationalMatrix x=system.operator(i),y=system.operator(j),u=directions.get(i),v=directions.get(j);
            Rational t0=x.multiply(y).trace(),t1=u.multiply(y).add(x.multiply(v)).trace(),t2=u.multiply(v).trace();
            Rational[] dx=determinantJet(x,u),dy=determinantJet(y,v);
            Rational d0=dx[0].multiply(dy[0]);
            Rational d1=dx[0].multiply(dy[1]).add(dx[1].multiply(dy[0]));
            Rational d2=dx[0].multiply(dy[2]).add(dx[1].multiply(dy[1])).add(dx[2].multiply(dy[0]));
            Rational delta0=t0.pow(2).subtract(d0.multiply(Rational.of(4)));
            if(delta0.signum()==0) throw MathFailure.undefined("Spectral branch boundary: no smooth-branch derivative certificate");
            if(delta0.signum()<0) continue; // equal eigenvalue moduli throughout a neighborhood
            Rational delta1=t0.multiply(t1).multiply(Rational.of(2)).subtract(d1.multiply(Rational.of(4)));
            Rational delta2=t1.pow(2).add(t0.multiply(t2).multiply(Rational.of(2))).subtract(d2.multiply(Rational.of(4)));
            result[0]=result[0].add(w.multiply(delta0).divide(Rational.of(2)));
            result[1]=result[1].add(w.multiply(delta1).divide(Rational.of(2)));
            result[2]=result[2].add(w.multiply(delta2).divide(Rational.of(2)));
        }
        if(!result[0].equals(system.action())) throw new IllegalStateException("Action branch certificate disagrees with native action");
        return result;
    }
    public Rational firstDerivative() { return jet()[1]; }
    public Rational secondDerivative() { return jet()[2].multiply(Rational.of(2)); }
}
