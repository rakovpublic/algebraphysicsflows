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

/** Exact first and second simultaneous weight/operator derivatives of the finite n=1 action.
 * x_i(t)=x_i+t*v_i, w_i(t)=w_i+t*dw_i; the two-argument constructor fixes weights.
 * Restricted to strictly indefinite operators and nonzero spectral discriminants
 * on every positive-weight pair. Zero weights must have zero weight tangent.
 * These are local jets, not a vacuum or full minimizing-measure EL solver.
 */
public final class CFSCausalActionVariation implements Serializable {
    private static final long serialVersionUID=1L;
    private final FiniteCausalFermionSystem system;
    private final List<RationalMatrix> directions;
    private final List<Rational> weightDirections;
    public CFSCausalActionVariation(FiniteCausalFermionSystem system,List<RationalMatrix> directions) {
        this(system,directions,Collections.nCopies(system.size(),Rational.ZERO));
    }
    /** Simultaneous straight-line weight and symmetric-operator variation. */
    public CFSCausalActionVariation(FiniteCausalFermionSystem system,List<RationalMatrix> directions,
            List<Rational> weightDirections) {
        this.system=Objects.requireNonNull(system);
        if(weightDirections.size()!=system.size()) throw MathFailure.invalid("One weight direction per atom required");
        List<Rational> dw=new ArrayList<>();
        for(int i=0;i<system.size();i++) {
            Rational value=Objects.requireNonNull(weightDirections.get(i));
            if(system.weight(i).signum()==0 && value.signum()!=0)
                throw MathFailure.undefined("Two-sided weight variation at a zero atom is not certified");
            dw.add(value);
        }
        this.weightDirections=Collections.unmodifiableList(dw);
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
    /** Coefficients through t^2 of either S(t) or the corrected B(t). */
    private Rational[] jet(boolean boundedness) {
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
            Rational[] f=new Rational[3];
            Rational[] ts={t0.pow(2),t0.multiply(t1).multiply(Rational.of(2)),
                    t1.pow(2).add(t0.multiply(t2).multiply(Rational.of(2)))};
            Rational[] ds={d0,d1,d2};
            for(int k=0;k<3;k++) {
                if(boundedness) f[k]=delta0.signum()<0?ds[k].multiply(Rational.of(4)):ts[k];
                else f[k]=delta0.signum()<0?Rational.ZERO:
                        ts[k].subtract(ds[k].multiply(Rational.of(4))).divide(Rational.of(2));
            }
            Rational w1=weightDirections.get(i).multiply(system.weight(j))
                    .add(system.weight(i).multiply(weightDirections.get(j)));
            Rational w2=weightDirections.get(i).multiply(weightDirections.get(j));
            result[0]=result[0].add(w.multiply(f[0]));
            result[1]=result[1].add(w.multiply(f[1])).add(w1.multiply(f[0]));
            result[2]=result[2].add(w.multiply(f[2])).add(w1.multiply(f[1])).add(w2.multiply(f[0]));
        }
        Rational expected=boundedness?system.boundednessFunctional():system.action();
        if(!result[0].equals(expected)) throw new IllegalStateException("Spectral jet disagrees with native functional");
        return result;
    }
    public Rational firstDerivative() { return jet(false)[1]; }
    public Rational secondDerivative() { return jet(false)[2].multiply(Rational.of(2)); }
    public Rational boundednessFirstDerivative() { return jet(true)[1]; }
    public Rational boundednessSecondDerivative() { return jet(true)[2].multiply(Rational.of(2)); }
    public Rational volumeFirstDerivative() {
        Rational result=Rational.ZERO; for(Rational value:weightDirections) result=result.add(value); return result;
    }
    public Rational traceFirstDerivative() {
        Rational result=Rational.ZERO;
        for(int i=0;i<system.size();i++) result=result.add(weightDirections.get(i).multiply(system.operator(i).trace()))
                .add(system.weight(i).multiply(directions.get(i).trace()));
        return result;
    }
    public Rational traceSecondDerivative() {
        Rational result=Rational.ZERO;
        for(int i=0;i<system.size();i++) result=result.add(weightDirections.get(i).multiply(directions.get(i).trace()));
        return result.multiply(Rational.of(2));
    }
}
