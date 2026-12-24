package mathematics.topology;

import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/** A local state, an actual law or absence witness, and declared linear constraints A*x=c. */
public final class LocalTransitionRequest implements Serializable {
    private static final long serialVersionUID = 1L;
    public final UpdateLaw law;
    public final String region;
    public final RationalVector preState;
    public final Rational parameter;
    private final Rational[][] constraints;
    private final Rational[] constants;

    public LocalTransitionRequest(UpdateLaw law, String region, RationalVector preState, Rational parameter, Rational[][] constraints, Rational[] constants) {
        this.law = Objects.requireNonNull(law);
        this.region = DerivationIdentity.requireText(region);
        this.preState = Objects.requireNonNull(preState);
        this.parameter = Objects.requireNonNull(parameter);
        if (!law.isValid() || !region.equals(law.region) || preState.dimension() != law.dimension || parameter.signum() < 0) throw new IllegalArgumentException("local region/state/law/parameter mismatch");
        Objects.requireNonNull(constraints); Objects.requireNonNull(constants);
        if (constraints.length != constants.length || constraints.length > 12) throw new IllegalArgumentException("constraint dimensions/cap");
        this.constraints = new Rational[constraints.length][];
        this.constants = constants.clone();
        for (int i = 0; i < constraints.length; i++) {
            if (constraints[i] == null || constraints[i].length != law.dimension) throw new IllegalArgumentException("constraint row dimension");
            this.constraints[i] = constraints[i].clone();
            for (Rational r : this.constraints[i]) Objects.requireNonNull(r);
            Objects.requireNonNull(this.constants[i]);
        }
    }
    public static LocalTransitionRequest unconstrained(UpdateLaw law, RationalVector state, Rational parameter) {
        return new LocalTransitionRequest(law, law.region, state, parameter, new Rational[0][], new Rational[0]);
    }
    public Rational[][] constraints() { Rational[][] a = new Rational[constraints.length][]; for (int i=0;i<a.length;i++) a[i]=constraints[i].clone(); return a; }
    public Rational[] constants() { return constants.clone(); }
    public String canonical() { return law.hash() + "\n" + region + "\n" + preState + "\n" + parameter + "\n" + Arrays.deepToString(constraints) + "\n" + Arrays.toString(constants); }
    public boolean isValid() { return law.isValid() && region.equals(law.region) && preState.dimension() == law.dimension && parameter.signum() >= 0; }
}
