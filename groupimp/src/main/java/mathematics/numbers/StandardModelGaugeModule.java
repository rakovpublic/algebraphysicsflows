package mathematics.numbers;

import mathematics.linear.ComplexRationalMatrix;
import mathematics.linear.RationalMatrix;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Exact one-generation Standard Model gauge action on the 16 left-handed Weyl states.
 *
 * <p><b>Scope.</b> The fermion content and hypercharges are Standard Model input, not
 * derived from CCDR. What this class establishes is that the supplied content carries a
 * genuine representation of
 * {@code su(3) x su(2) x u(1)}: Hermitian generators, exact structure constants, the
 * representation homomorphism, mutual commutation of the three factors, the correct
 * quadratic Casimir values, and the vanishing of every anomaly coefficient. It is a
 * consistency module, not a CCDR derivation of the gauge group.</p>
 *
 * <p>Conventions. Generators are Hermitian, so commutators carry an explicit {@code i}:
 * {@code [T_a,T_b] = i f_abc T_c}. The rational Cartan basis uses
 * {@code diag(1,1,-2)/2} instead of the irrational {@code diag(1,1,-2)/(2 sqrt 3)};
 * the Gram matrix therefore has entries {@code 1/2} (seven directions) and
 * {@code 3/2} (the last), and the Casimir is formed with the inverse Gram matrix so
 * that the result is basis independent.</p>
 */
public final class StandardModelGaugeModule implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final StandardModelGaugeModule MODEL = build();

    public enum ColorRep { TRIPLET, ANTITRIPLET, SINGLET }
    public enum WeakRep { DOUBLET, SINGLET }

    /** One left-handed Weyl state. Right-handed fields are stored as their conjugates. */
    public static final class State implements Serializable {
        private static final long serialVersionUID = 1L;
        private final String name;
        private final ColorRep colorRep;
        private final int colorIndex;
        private final WeakRep weakRep;
        private final int weakIndex;
        private final Rational hypercharge;

        private State(String name, ColorRep colorRep, int colorIndex,
                WeakRep weakRep, int weakIndex, Rational hypercharge) {
            this.name = name;
            this.colorRep = colorRep;
            this.colorIndex = colorIndex;
            this.weakRep = weakRep;
            this.weakIndex = weakIndex;
            this.hypercharge = hypercharge;
        }

        public String name() { return name; }
        public ColorRep colorRep() { return colorRep; }
        public int colorIndex() { return colorIndex; }
        public WeakRep weakRep() { return weakRep; }
        public int weakIndex() { return weakIndex; }
        public Rational hypercharge() { return hypercharge; }
        public Rational thirdComponentOfWeakIsospin() {
            return weakRep == WeakRep.DOUBLET
                    ? (weakIndex == 0 ? Rational.of(1, 2) : Rational.of(-1, 2))
                    : Rational.ZERO;
        }
        public Rational electricCharge() {
            return thirdComponentOfWeakIsospin().add(hypercharge);
        }
        @Override public String toString() {
            return name + " (" + colorRep + ", " + weakRep + ", Y=" + hypercharge
                    + ", Q=" + electricCharge() + ")";
        }
    }

    private final List<State> states;
    private final List<ComplexRationalMatrix> colorGenerators;
    private final List<ComplexRationalMatrix> weakGenerators;
    private final ComplexRationalMatrix hyperchargeGenerator;
    private final List<ComplexRationalMatrix> colorDefining;
    private final List<ComplexRationalMatrix> weakDefining;
    private final RationalMatrix colorGram;
    private final RationalMatrix weakGram;
    private final RationalComplex[][][] colorStructureConstants;
    private final RationalComplex[][][] weakStructureConstants;
    private final ComplexRationalMatrix colorCasimir;
    private final ComplexRationalMatrix weakCasimir;
    private final ComplexRationalMatrix colorFundamentalCasimir;
    private final ComplexRationalMatrix weakFundamentalCasimir;

    private StandardModelGaugeModule(List<State> states,
            List<ComplexRationalMatrix> colorGenerators, List<ComplexRationalMatrix> weakGenerators,
            ComplexRationalMatrix hyperchargeGenerator,
            List<ComplexRationalMatrix> colorDefining, List<ComplexRationalMatrix> weakDefining,
            RationalMatrix colorGram, RationalMatrix weakGram,
            RationalComplex[][][] colorStructureConstants, RationalComplex[][][] weakStructureConstants,
            ComplexRationalMatrix colorCasimir, ComplexRationalMatrix weakCasimir,
            ComplexRationalMatrix colorFundamentalCasimir, ComplexRationalMatrix weakFundamentalCasimir) {
        this.states = Collections.unmodifiableList(states);
        this.colorGenerators = Collections.unmodifiableList(colorGenerators);
        this.weakGenerators = Collections.unmodifiableList(weakGenerators);
        this.hyperchargeGenerator = hyperchargeGenerator;
        this.colorDefining = Collections.unmodifiableList(colorDefining);
        this.weakDefining = Collections.unmodifiableList(weakDefining);
        this.colorGram = colorGram;
        this.weakGram = weakGram;
        this.colorStructureConstants = colorStructureConstants;
        this.weakStructureConstants = weakStructureConstants;
        this.colorCasimir = colorCasimir;
        this.weakCasimir = weakCasimir;
        this.colorFundamentalCasimir = colorFundamentalCasimir;
        this.weakFundamentalCasimir = weakFundamentalCasimir;
    }

    public static StandardModelGaugeModule model() { return MODEL; }

    public List<State> states() { return states; }
    public int complexDimension() { return states.size(); }
    public List<ComplexRationalMatrix> colorGenerators() { return colorGenerators; }
    public List<ComplexRationalMatrix> weakGenerators() { return weakGenerators; }
    public ComplexRationalMatrix hyperchargeGenerator() { return hyperchargeGenerator; }
    /** The 3-dimensional defining colour matrices, in the same rational Cartan basis. */
    public List<ComplexRationalMatrix> colorDefining() { return colorDefining; }
    /** The 2-dimensional defining weak matrices tau_i/2. */
    public List<ComplexRationalMatrix> weakDefining() { return weakDefining; }
    public RationalMatrix colorGram() { return colorGram; }
    public RationalMatrix weakGram() { return weakGram; }
    public RationalComplex[][][] colorStructureConstants() { return colorStructureConstants; }
    public RationalComplex[][][] weakStructureConstants() { return weakStructureConstants; }
    public ComplexRationalMatrix colorCasimir() { return colorCasimir; }
    public ComplexRationalMatrix weakCasimir() { return weakCasimir; }
    public ComplexRationalMatrix colorFundamentalCasimir() { return colorFundamentalCasimir; }
    public ComplexRationalMatrix weakFundamentalCasimir() { return weakFundamentalCasimir; }

    // ------------------------------------------------------------------ construction

    private static StandardModelGaugeModule build() {
        List<State> states = new ArrayList<State>();
        ColorRep triplet = ColorRep.TRIPLET, anti = ColorRep.ANTITRIPLET, singlet = ColorRep.SINGLET;
        WeakRep doublet = WeakRep.DOUBLET, weakSinglet = WeakRep.SINGLET;
        Rational sixth = Rational.of(1, 6);

        states.add(new State("nu_L", singlet, 0, doublet, 0, Rational.of(-1, 2)));
        states.add(new State("e_L", singlet, 0, doublet, 1, Rational.of(-1, 2)));
        String[] colors = {"r", "g", "b"};
        for (int c = 0; c < 3; c++) states.add(new State("u_L^" + colors[c], triplet, c, doublet, 0, sixth));
        for (int c = 0; c < 3; c++) states.add(new State("d_L^" + colors[c], triplet, c, doublet, 1, sixth));
        states.add(new State("e_R^c", singlet, 0, weakSinglet, 0, Rational.ONE));
        states.add(new State("nu_R^c", singlet, 0, weakSinglet, 0, Rational.ZERO));
        for (int c = 0; c < 3; c++) states.add(new State("u_R^{c," + colors[c] + "}", anti, c, weakSinglet, 0,
                Rational.of(-2, 3)));
        for (int c = 0; c < 3; c++) states.add(new State("d_R^{c," + colors[c] + "}", anti, c, weakSinglet, 0,
                Rational.of(1, 3)));

        List<ComplexRationalMatrix> colorDefining = new ArrayList<ComplexRationalMatrix>();
        for (int a = 1; a <= 8; a++) colorDefining.add(colorDefiningMatrix(a));
        List<ComplexRationalMatrix> weakDefining = new ArrayList<ComplexRationalMatrix>();
        for (int i = 1; i <= 3; i++) weakDefining.add(weakDefiningMatrix(i));

        List<ComplexRationalMatrix> color = new ArrayList<ComplexRationalMatrix>();
        for (ComplexRationalMatrix defining : colorDefining) color.add(colorAction(states, defining));
        List<ComplexRationalMatrix> weak = new ArrayList<ComplexRationalMatrix>();
        for (ComplexRationalMatrix defining : weakDefining) weak.add(weakAction(states, defining));

        ComplexRationalMatrix hypercharge = build(states.size(), (row, column) -> {
            if (row != column) return zero();
            return new RationalComplex(states.get(row).hypercharge(), Rational.ZERO);
        });

        RationalMatrix colorGram = gram(colorDefining);
        RationalMatrix weakGram = gram(weakDefining);
        RationalComplex[][][] colorF = structureConstants(colorDefining, colorGram);
        RationalComplex[][][] weakF = structureConstants(weakDefining, weakGram);

        ComplexRationalMatrix colorCasimir = casimir(color, colorGram);
        ComplexRationalMatrix weakCasimir = casimir(weak, weakGram);
        ComplexRationalMatrix colorFundamentalCasimir = casimir(colorDefining, colorGram);
        ComplexRationalMatrix weakFundamentalCasimir = casimir(weakDefining, weakGram);

        return new StandardModelGaugeModule(states, color, weak, hypercharge, colorDefining, weakDefining,
                colorGram, weakGram, colorF, weakF, colorCasimir, weakCasimir,
                colorFundamentalCasimir, weakFundamentalCasimir);
    }

    private interface Entry {
        RationalComplex at(int row, int column);
    }

    private static RationalComplex zero() {
        return new RationalComplex(Rational.ZERO, Rational.ZERO);
    }

    private static RationalComplex of(long real) {
        return new RationalComplex(Rational.of(real), Rational.ZERO);
    }

    private static RationalComplex of(long realNumerator, long realDenominator) {
        return new RationalComplex(Rational.of(realNumerator, realDenominator), Rational.ZERO);
    }

    private static RationalComplex imaginary(long numerator, long denominator) {
        return new RationalComplex(Rational.ZERO, Rational.of(numerator, denominator));
    }

    private static ComplexRationalMatrix build(int size, Entry entry) {
        Rational[][] real = new Rational[size][size];
        Rational[][] imag = new Rational[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                RationalComplex value = entry.at(r, c);
                real[r][c] = value.real;
                imag[r][c] = value.imaginary;
            }
        }
        return new ComplexRationalMatrix(new RationalMatrix(real), new RationalMatrix(imag));
    }

    /** Gell-Mann matrices lambda_a/2, with a rational Cartan direction for a = 8. */
    private static ComplexRationalMatrix colorDefiningMatrix(int index) {
        int n = 3;
        switch (index) {
            case 1: return build(n, (r, c) -> (r == 0 && c == 1) || (r == 1 && c == 0) ? of(1, 2) : zero());
            case 2: return build(n, (r, c) -> r == 0 && c == 1 ? imaginary(-1, 2)
                    : r == 1 && c == 0 ? imaginary(1, 2) : zero());
            case 3: return build(n, (r, c) -> r == c ? (r == 0 ? of(1, 2) : r == 1 ? of(-1, 2) : zero()) : zero());
            case 4: return build(n, (r, c) -> (r == 0 && c == 2) || (r == 2 && c == 0) ? of(1, 2) : zero());
            case 5: return build(n, (r, c) -> r == 0 && c == 2 ? imaginary(-1, 2)
                    : r == 2 && c == 0 ? imaginary(1, 2) : zero());
            case 6: return build(n, (r, c) -> (r == 1 && c == 2) || (r == 2 && c == 1) ? of(1, 2) : zero());
            case 7: return build(n, (r, c) -> r == 1 && c == 2 ? imaginary(-1, 2)
                    : r == 2 && c == 1 ? imaginary(1, 2) : zero());
            case 8: return build(n, (r, c) -> r == c ? (r < 2 ? of(1, 2) : of(-1)) : zero());
            default: throw new IllegalArgumentException("colour generator index must be 1..8");
        }
    }

    private static ComplexRationalMatrix weakDefiningMatrix(int index) {
        int n = 2;
        switch (index) {
            case 1: return build(n, (r, c) -> (r == 0 && c == 1) || (r == 1 && c == 0) ? of(1, 2) : zero());
            case 2: return build(n, (r, c) -> r == 0 && c == 1 ? imaginary(-1, 2)
                    : r == 1 && c == 0 ? imaginary(1, 2) : zero());
            case 3: return build(n, (r, c) -> r == c ? (r == 0 ? of(1, 2) : of(-1, 2)) : zero());
            default: throw new IllegalArgumentException("weak generator index must be 1..3");
        }
    }

    private static ComplexRationalMatrix colorAction(List<State> states, ComplexRationalMatrix defining) {
        return build(states.size(), (row, column) -> {
            State a = states.get(row), b = states.get(column);
            if (a.colorRep != b.colorRep || a.weakRep != b.weakRep || a.weakIndex != b.weakIndex
                    || !a.hypercharge.equals(b.hypercharge)) return zero();
            if (a.colorRep == ColorRep.SINGLET) return zero();
            if (a.colorRep == ColorRep.TRIPLET) {
                return defining.get(a.colorIndex, b.colorIndex);
            }
            // Antifundamental: rho(T) = -T^T. For Hermitian T, (-T^T)_{ab} = -conj(T_{ab}).
            RationalComplex value = defining.get(a.colorIndex, b.colorIndex);
            return new RationalComplex(value.real.negate(), value.imaginary);
        });
    }

    private static ComplexRationalMatrix weakAction(List<State> states, ComplexRationalMatrix defining) {
        return build(states.size(), (row, column) -> {
            State a = states.get(row), b = states.get(column);
            if (a.colorRep != b.colorRep || a.colorIndex != b.colorIndex
                    || !a.hypercharge.equals(b.hypercharge)) return zero();
            if (a.weakRep != WeakRep.DOUBLET || b.weakRep != WeakRep.DOUBLET) return zero();
            return defining.get(a.weakIndex, b.weakIndex);
        });
    }

    private static RationalMatrix gram(List<ComplexRationalMatrix> generators) {
        int count = generators.size();
        Rational[][] entries = new Rational[count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                RationalComplex trace = generators.get(a).multiply(generators.get(b)).trace();
                if (trace.imaginary.signum() != 0) {
                    throw new IllegalStateException("Hermitian Gram entry must be real");
                }
                entries[a][b] = trace.real;
            }
        }
        return new RationalMatrix(entries);
    }

    /** Coefficients c in [X_a,X_b] = sum_c c_c X_c, solved by the exact trace form. */
    private static RationalComplex[][][] structureConstants(List<ComplexRationalMatrix> defining,
            RationalMatrix gram) {
        int count = defining.size();
        RationalMatrix inverse = gram.inverse();
        RationalComplex[][][] coefficients = new RationalComplex[count][count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                ComplexRationalMatrix bracket = commutator(defining.get(a), defining.get(b));
                for (int c = 0; c < count; c++) {
                    RationalComplex coefficient = zero();
                    for (int d = 0; d < count; d++) {
                        RationalComplex trace = bracket.multiply(defining.get(d)).trace();
                        coefficient = coefficient.add(trace.multiply(new RationalComplex(inverse.get(d, c), Rational.ZERO)));
                    }
                    coefficients[a][b][c] = coefficient;
                }
            }
        }
        return coefficients;
    }

    private static ComplexRationalMatrix commutator(ComplexRationalMatrix a, ComplexRationalMatrix b) {
        return a.multiply(b).subtract(b.multiply(a));
    }

    /**
     * Quadratic Casimir with the Standard Model normalisation fixed by the defining
     * representation, {@code Tr_fund(X_a X_b) = (1/2) delta_ab}:
     * {@code C = (1/2) sum_{a,b} (G_fund^{-1})_{ab} T_a T_b}.
     * The factor 1/2 is exactly the index of the defining representation, so this is
     * the same operator as {@code sum_a (lambda_a/2)^2}. No square root is needed.
     */
    private static ComplexRationalMatrix casimir(List<ComplexRationalMatrix> generators, RationalMatrix gram) {
        RationalMatrix inverse = gram.inverse().scale(Rational.of(1, 2));
        int dimension = generators.get(0).rows();
        ComplexRationalMatrix result = ComplexRationalMatrix.zero(dimension, dimension);
        for (int a = 0; a < generators.size(); a++) {
            for (int b = 0; b < generators.size(); b++) {
                Rational coefficient = inverse.get(a, b);
                if (coefficient.signum() == 0) continue;
                result = result.add(generators.get(a).multiply(generators.get(b)).scale(coefficient));
            }
        }
        return result;
    }

    // ------------------------------------------------------------------ exact queries

    public boolean allGeneratorsAreHermitian() {
        for (ComplexRationalMatrix generator : colorGenerators) if (!generator.isHermitian()) return false;
        for (ComplexRationalMatrix generator : weakGenerators) if (!generator.isHermitian()) return false;
        return hyperchargeGenerator.isHermitian();
    }

    /** Verifies [rho(X_a),rho(X_b)] = sum_c c_abc rho(X_c) with c from the defining rep. */
    public boolean representationIsALieAlgebraHomomorphism() {
        return homomorphismHolds(colorGenerators, colorDefining, colorStructureConstants)
                && homomorphismHolds(weakGenerators, weakDefining, weakStructureConstants);
    }

    private static boolean homomorphismHolds(List<ComplexRationalMatrix> module,
            List<ComplexRationalMatrix> defining, RationalComplex[][][] coefficients) {
        for (int a = 0; a < module.size(); a++) {
            for (int b = 0; b < module.size(); b++) {
                ComplexRationalMatrix left = commutator(module.get(a), module.get(b));
                ComplexRationalMatrix right = ComplexRationalMatrix.zero(
                        module.get(0).rows(), module.get(0).columns());
                for (int c = 0; c < module.size(); c++) {
                    right = right.add(module.get(c).scale(coefficients[a][b][c]));
                }
                if (!left.equals(right)) return false;
            }
        }
        return true;
    }

    public boolean factorsCommute() {
        for (ComplexRationalMatrix color : colorGenerators) {
            for (ComplexRationalMatrix weak : weakGenerators) {
                if (!commutator(color, weak).isZero()) return false;
            }
            if (!commutator(color, hyperchargeGenerator).isZero()) return false;
        }
        for (ComplexRationalMatrix weak : weakGenerators) {
            if (!commutator(weak, hyperchargeGenerator).isZero()) return false;
        }
        return true;
    }

    public Rational hyperchargeTrace() {
        RationalComplex trace = hyperchargeGenerator.trace();
        return trace.real;
    }

    public Rational cubicHyperchargeTrace() {
        RationalComplex trace = hyperchargeGenerator.multiply(hyperchargeGenerator)
                .multiply(hyperchargeGenerator).trace();
        return trace.real;
    }

    /** Tr(Y T_a T_b) for SU(2); every entry must vanish. */
    public RationalComplex[][] mixedWeakHyperchargeTraces() {
        return mixedTraces(weakGenerators);
    }

    /** Tr(Y C_a C_b) for SU(3); every entry must vanish. */
    public RationalComplex[][] mixedColorHyperchargeTraces() {
        return mixedTraces(colorGenerators);
    }

    private RationalComplex[][] mixedTraces(List<ComplexRationalMatrix> generators) {
        RationalComplex[][] result = new RationalComplex[generators.size()][generators.size()];
        for (int a = 0; a < generators.size(); a++) {
            for (int b = 0; b < generators.size(); b++) {
                result[a][b] = hyperchargeGenerator.multiply(generators.get(a))
                        .multiply(generators.get(b)).trace();
            }
        }
        return result;
    }

    /** Tr(C_a {C_b,C_c}); every entry must vanish for an anomaly-free colour sector. */
    public RationalComplex[][][] cubicColorAnomaly() {
        return cubicAnomaly(colorGenerators);
    }

    public RationalComplex[][][] cubicWeakAnomaly() {
        return cubicAnomaly(weakGenerators);
    }

    private RationalComplex[][][] cubicAnomaly(List<ComplexRationalMatrix> generators) {
        int count = generators.size();
        RationalComplex[][][] result = new RationalComplex[count][count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                for (int c = 0; c < count; c++) {
                    ComplexRationalMatrix anticommutator = generators.get(b).multiply(generators.get(c))
                            .add(generators.get(c).multiply(generators.get(b)));
                    result[a][b][c] = generators.get(a).multiply(anticommutator).trace();
                }
            }
        }
        return result;
    }

    /** Conditional anomaly equations on SUPPLIED representation types
     * Q=(3,2), U,D=(bar3,1), L=(1,2), E,N=(1,1), all left-handed.
     * Input [q,u,d,l,e,n]. Output [SU3^3,SU3^2Y,SU2^2Y,grav^2Y,Y^3,Witten].
     * Common Dynkin 1/2 factors omitted in mixed rows. Representation content
     * is an explicit hypothesis, not derived by this calculation. n=0 also
     * gives the minimal-SM equations with an absent or neutral N. */
    public static mathematics.linear.RationalMatrix conditionalGenerationAnomalies(mathematics.linear.RationalVector charges) {
        if(charges.dimension()!=6)throw mathematics.core.MathFailure.invalid("Charges [q,u,d,l,e,n] required");
        Rational q=charges.get(0),u=charges.get(1),d=charges.get(2),l=charges.get(3),e=charges.get(4),n=charges.get(5);
        Rational gravity=q.multiply(Rational.of(6)).add(u.add(d).multiply(Rational.of(3))).add(l.multiply(Rational.of(2))).add(e).add(n);
        Rational cubic=q.pow(3).multiply(Rational.of(6)).add(u.pow(3).add(d.pow(3)).multiply(Rational.of(3)))
                .add(l.pow(3).multiply(Rational.of(2))).add(e.pow(3)).add(n.pow(3));
        return new mathematics.linear.RationalMatrix(new Rational[][]{{Rational.ZERO,q.multiply(Rational.of(2)).add(u).add(d),
                q.multiply(Rational.of(3)).add(l),gravity,cubic,Rational.ZERO}});
    }
    /** Solve the linear anomaly constraints, retaining free [q,n,s].
     * Returns [q,-q+s,-q-s,-3q,6q-n,n]; cubic anomaly is exactly
     * 18*q*((3*q-n)^2-s^2). Thus q=0 is a separate branch; for q!=0,
     * s=+/- (3q-n). This is charge freedom on assumed matter, not Y selection. */
    public static mathematics.linear.RationalVector conditionalLinearAnomalyCharges(mathematics.linear.RationalVector parameters) {
        if(parameters.dimension()!=3)throw mathematics.core.MathFailure.invalid("Parameters [q,n,s] required");
        Rational q=parameters.get(0),n=parameters.get(1),s=parameters.get(2);
        return new mathematics.linear.RationalVector(q,q.negate().add(s),q.negate().subtract(s),q.multiply(Rational.of(-3)),
                q.multiply(Rational.of(6)).subtract(n),n);
    }

    public boolean allAnomalyCoefficientsVanish() {
        if (hyperchargeTrace().signum() != 0) return false;
        if (cubicHyperchargeTrace().signum() != 0) return false;
        for (RationalComplex[] row : mixedWeakHyperchargeTraces()) {
            for (RationalComplex value : row) if (!value.equals(zero())) return false;
        }
        for (RationalComplex[] row : mixedColorHyperchargeTraces()) {
            for (RationalComplex value : row) if (!value.equals(zero())) return false;
        }
        for (RationalComplex[][] plane : cubicColorAnomaly()) {
            for (RationalComplex[] row : plane) {
                for (RationalComplex value : row) if (!value.equals(zero())) return false;
            }
        }
        for (RationalComplex[][] plane : cubicWeakAnomaly()) {
            for (RationalComplex[] row : plane) {
                for (RationalComplex value : row) if (!value.equals(zero())) return false;
            }
        }
        return wittenAnomalyParity() == 0;
    }

    public int weakDoubletCount() {
        int count = 0;
        for (State state : states) if (state.weakRep == WeakRep.DOUBLET) count++;
        return count / 2;
    }

    /** Global SU(2) anomaly: an odd number of doublets is inconsistent. */
    public int wittenAnomalyParity() {
        return weakDoubletCount() % 2;
    }

    /** Trace of the colour Casimir on the 3-dimensional defining module. */
    public Rational colorFundamentalCasimirTrace() {
        return colorFundamentalCasimir.trace().real;
    }

    /** Trace of the weak Casimir on the 2-dimensional defining module. */
    public Rational weakFundamentalCasimirTrace() {
        return weakFundamentalCasimir.trace().real;
    }

    /**
     * The fundamental quadratic Casimir derived from
     * {@code Tr_fund(C) = T(fund) * dim(g)}: for SU(3), {@code 4 * 3 / 3 = 4/3};
     * for SU(2), {@code (3/2) / 2 = 3/4}. Returns the eigenvalue only if the Casimir
     * is scalar on the irreducible defining module.
     */
    public Rational colorFundamentalCasimirValue() {
        return scalarEigenvalue(colorFundamentalCasimir, 3);
    }

    public Rational weakFundamentalCasimirValue() {
        return scalarEigenvalue(weakFundamentalCasimir, 2);
    }

    private static Rational scalarEigenvalue(ComplexRationalMatrix matrix, int dimension) {
        Rational value = null;
        for (int i = 0; i < dimension; i++) {
            RationalComplex diagonal = matrix.get(i, i);
            if (diagonal.imaginary.signum() != 0) {
                throw new IllegalStateException("Casimir must be real");
            }
            for (int j = 0; j < dimension; j++) {
                if (i == j) continue;
                if (!matrix.get(i, j).equals(zero())) {
                    throw new IllegalStateException("Casimir must be scalar on an irreducible module");
                }
            }
            if (value == null) value = diagonal.real;
            else if (!value.equals(diagonal.real)) {
                throw new IllegalStateException("Casimir eigenvalue is not constant");
            }
        }
        return value;
    }

    /** The multiset of hypercharges, sorted ascending. */
    public List<Rational> hyperchargeMultiset() {
        List<Rational> values = new ArrayList<Rational>();
        for (State state : states) values.add(state.hypercharge());
        Collections.sort(values);
        return Collections.unmodifiableList(values);
    }

    /**
     * True when the representation is not isomorphic to its complex conjugate. This is
     * the precise sense in which the module is chiral: all sixteen fields are
     * left-handed Weyl fields, and the gauge representation is complex.
     */
    public boolean isComplexRepresentation() {
        List<Rational> original = hyperchargeMultiset();
        List<Rational> conjugate = new ArrayList<Rational>();
        for (Rational value : original) conjugate.add(value.negate());
        Collections.sort(conjugate);
        return !original.equals(conjugate);
    }

    /**
     * Pairs (i,j), i &lt;= j, for which a gauge-invariant fermion bilinear can be written.
     * A charged Dirac mass requires one SU(2) doublet and one SU(2) singlet, which can
     * never form a weak singlet, so no such pair can exist.
     */
    public List<int[]> gaugeInvariantBilinearPairs() {
        List<int[]> pairs = new ArrayList<int[]>();
        for (int i = 0; i < states.size(); i++) {
            for (int j = i; j < states.size(); j++) {
                State a = states.get(i), b = states.get(j);
                if (!a.hypercharge.add(b.hypercharge).equals(Rational.ZERO)) continue;
                if (!colorCanFormSinglet(a, b)) continue;
                if (!weakCanFormSinglet(a, b)) continue;
                pairs.add(new int[]{i, j});
            }
        }
        return Collections.unmodifiableList(pairs);
    }

    /** A charged Dirac mass would need i a doublet and j a singlet; that is never a singlet. */
    public int chargedDiracMassTermCount() {
        int count = 0;
        for (int[] pair : gaugeInvariantBilinearPairs()) {
            State a = states.get(pair[0]), b = states.get(pair[1]);
            boolean mixedWeak = a.weakRep != b.weakRep;
            boolean charged = a.electricCharge().signum() != 0 || b.electricCharge().signum() != 0;
            if (mixedWeak && charged) count++;
        }
        return count;
    }

    private static boolean colorCanFormSinglet(State a, State b) {
        if (a.colorRep == ColorRep.SINGLET && b.colorRep == ColorRep.SINGLET) return true;
        return (a.colorRep == ColorRep.TRIPLET && b.colorRep == ColorRep.ANTITRIPLET)
                || (a.colorRep == ColorRep.ANTITRIPLET && b.colorRep == ColorRep.TRIPLET);
    }

    private static boolean weakCanFormSinglet(State a, State b) {
        return a.weakRep == WeakRep.SINGLET && b.weakRep == WeakRep.SINGLET
                || a.weakRep == WeakRep.DOUBLET && b.weakRep == WeakRep.DOUBLET;
    }

    /**
     * GUT normalisation check: the Standard Model hypercharge satisfies
     * {@code 3 Tr(Y^2) = 5 Tr(T3^2)} for one generation. Returns the common value.
     */
    public Rational gutNormalisationCommonValue() {
        Rational y2 = hyperchargeGenerator.multiply(hyperchargeGenerator).trace().real;
        ComplexRationalMatrix t3 = weakGenerators.get(2);
        Rational t32 = t3.multiply(t3).trace().real;
        if (!Rational.of(3).multiply(y2).equals(Rational.of(5).multiply(t32))) {
            throw new IllegalStateException("GUT normalisation 3 Tr(Y^2) = 5 Tr(T3^2) fails");
        }
        return Rational.of(3).multiply(y2);
    }

    /** All electric charges are integral multiples of 1/3. */
    public boolean chargesAreQuantisedInThirds() {
        for (State state : states) {
            Rational threeQ = state.electricCharge().multiply(Rational.of(3));
            if (!threeQ.equals(Rational.of(threeQ.numerator().longValueExact()))) return false;
        }
        return true;
    }

    public List<String> stateNames() {
        List<String> names = new ArrayList<String>();
        for (State state : states) names.add(state.name());
        return Collections.unmodifiableList(names);
    }

    /** Exposed for diagnostics only. */
    public List<Rational> hyperchargeList() {
        List<Rational> values = new ArrayList<Rational>();
        for (State state : states) values.add(state.hypercharge());
        return Collections.unmodifiableList(values);
    }

    static List<Rational> unmodifiable(List<Rational> values) {
        return Collections.unmodifiableList(new ArrayList<Rational>(values));
    }

    static List<State> asList(State... values) {
        return Collections.unmodifiableList(Arrays.asList(values));
    }
}
