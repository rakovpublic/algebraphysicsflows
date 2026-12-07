package mathematics.numbers;

import mathematics.linear.RationalHomogeneousSystem;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.*;

/**
 * Exact Clifford and chirality structure of the octonion left-regular module
 * {@code O(Q)}.  This is a computational certificate class, not a new carrier:
 * every operator is the native octonion left multiplication
 * {@link RationalOctonion#leftMultiplicationMatrix()}.
 *
 * <p>Result: the seven left multiplications by the imaginary basis units
 * {@code i,j,k,l,il,jl,kl} satisfy the {@code Cl(0,7)} relations
 * {@code {L_i,L_j} = -2 delta_ij}.  Their volume element
 * {@code omega = L_1 L_2 ... L_7} equals {@code -1}.  The generated algebra is
 * all of {@code End(O)} (dimension 64 over Q) with one-dimensional commutant,
 * and the left nucleus is one-dimensional.  Therefore the real octonion
 * left-regular spinor module is a single irreducible volume-sign component of
 * {@code Cl(0,7)}, it carries no non-trivial chirality grading, and no real
 * complex structure commutes with the octonion Clifford action.  An internal
 * complex structure and a non-trivial chirality grading therefore cannot both
 * be supplied by the real octonion Clifford sector; they require the central
 * complexification and an additional parity or fold structure.
 *
 * <p>Nothing here is a physical chirality, Lorentzian spin structure or
 * Standard Model derivation.
 */
public final class OctonionSpinorModule {

    private OctonionSpinorModule() {}

    private static final int DIMENSION = 8;

    private static RationalOctonion basis(int n) {
        Rational[] coordinates = new Rational[DIMENSION];
        Arrays.fill(coordinates, Rational.ZERO);
        coordinates[n] = Rational.ONE;
        return new RationalOctonion(coordinates);
    }

    /** The seven imaginary left-multiplication operators {@code L_1..L_7}. */
    public static List<RationalMatrix> cliffordGenerators() {
        List<RationalMatrix> out = new ArrayList<RationalMatrix>();
        for (int i = 1; i < DIMENSION; i++) out.add(basis(i).leftMultiplicationMatrix());
        return Collections.unmodifiableList(out);
    }

    /** Rows {@code [i,j,rank({L_i,L_j}+2 delta_ij I)]}; rank zero certifies the
     * exact {@code Cl(0,7)} anticommutation on every pair. */
    public static RationalMatrix cliffordResiduals() {
        List<RationalMatrix> generators = cliffordGenerators();
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int i = 0; i < generators.size(); i++) {
            for (int j = 0; j < generators.size(); j++) {
                RationalMatrix residual = generators.get(i).multiply(generators.get(j))
                        .add(generators.get(j).multiply(generators.get(i)));
                if (i == j) {
                    Rational[][] entries = new Rational[DIMENSION][DIMENSION];
                    for (int r = 0; r < DIMENSION; r++) for (int c = 0; c < DIMENSION; c++)
                        entries[r][c] = residual.get(r, c).add(r == c ? Rational.of(2) : Rational.ZERO);
                    residual = new RationalMatrix(entries);
                }
                rows.add(new Rational[]{Rational.of(i + 1), Rational.of(j + 1), Rational.of(residual.rank())});
            }
        }
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    /** The volume element {@code omega = L_1 L_2 ... L_7} of the octonion
     * left-regular representation. */
    public static RationalMatrix chiralityElement() {
        List<RationalMatrix> generators = cliffordGenerators();
        RationalMatrix omega = generators.get(0);
        for (int i = 1; i < generators.size(); i++) omega = omega.multiply(generators.get(i));
        return omega;
    }

    /** Row {@code [omegaIsMinusIdentity, omegaIsPlusIdentity, omegaSquaredIsIdentity,
     * generatedAlgebraDimension, commutantDimension, commutantSquareIsNegativeIdentity,
     * octonionLeftNucleusDimension]}.
     *
     * <p>The commutant entry is one exactly when the generated span is the full
     * matrix algebra; then its commutant is the scalar line.  The
     * {@code commutantSquareIsNegativeIdentity} entry tests whether the scalar
     * commutant can contain a complex structure, and is zero here: no real
     * complex structure commutes with {@code Cl(0,7)} on the octonion module.</p> */
    public static RationalMatrix chiralityCertificate() {
        List<RationalMatrix> generators = cliffordGenerators();
        RationalMatrix omega = chiralityElement();
        boolean minusIdentity = true, plusIdentity = true;
        for (int r = 0; r < DIMENSION; r++) for (int c = 0; c < DIMENSION; c++) {
            Rational expectedMinus = r == c ? Rational.of(-1) : Rational.ZERO;
            Rational expectedPlus = r == c ? Rational.ONE : Rational.ZERO;
            if (!omega.get(r, c).equals(expectedMinus)) minusIdentity = false;
            if (!omega.get(r, c).equals(expectedPlus)) plusIdentity = false;
        }
        RationalMatrix omegaSquared = omega.multiply(omega);
        boolean squaredIdentity = true;
        for (int r = 0; r < DIMENSION; r++) for (int c = 0; c < DIMENSION; c++)
            if (!omegaSquared.get(r, c).equals(r == c ? Rational.ONE : Rational.ZERO)) squaredIdentity = false;
        int generated = generatedAlgebraDimension();
        List<RationalVector> commutant = commutantBasis();
        int commutantDimension = commutant.size();
        int negativeSquare = 0;
        if (commutantDimension == 1) {
            RationalVector vector = commutant.get(0);
            Rational[][] entries = new Rational[DIMENSION][DIMENSION];
            for (int r = 0; r < DIMENSION; r++) for (int c = 0; c < DIMENSION; c++)
                entries[r][c] = vector.get(r * DIMENSION + c);
            RationalMatrix square = new RationalMatrix(entries).multiply(new RationalMatrix(entries));
            boolean scalarNegative = true;
            for (int r = 0; r < DIMENSION; r++) for (int c = 0; c < DIMENSION; c++) {
                Rational value = square.get(r, c);
                if (r == c) { if (value.signum() >= 0) scalarNegative = false; }
                else if (value.signum() != 0) scalarNegative = false;
            }
            negativeSquare = scalarNegative ? 1 : 0;
        }
        return new RationalMatrix(new Rational[][]{{minusIdentity ? Rational.ONE : Rational.ZERO,
                plusIdentity ? Rational.ONE : Rational.ZERO, squaredIdentity ? Rational.ONE : Rational.ZERO,
                Rational.of(generated), Rational.of(commutantDimension), Rational.of(negativeSquare),
                Rational.of(octonionLeftNucleusDimension())}});
    }

    /** Dimension of the associative algebra generated by {@code L_1..L_7},
     * by exact span closure. */
    public static int generatedAlgebraDimension() {
        List<RationalMatrix> generators = cliffordGenerators();
        RationalHomogeneousSystem span = new RationalHomogeneousSystem(DIMENSION * DIMENSION);
        List<RationalMatrix> frontier = new ArrayList<RationalMatrix>();
        for (RationalMatrix generator : generators) if (span.add(flatten(generator))) frontier.add(generator);
        while (!frontier.isEmpty() && span.rank() < DIMENSION * DIMENSION) {
            List<RationalMatrix> next = new ArrayList<RationalMatrix>();
            for (RationalMatrix a : frontier) for (RationalMatrix generator : generators) {
                for (RationalMatrix product : Arrays.asList(a.multiply(generator), generator.multiply(a))) {
                    if (span.add(flatten(product))) next.add(product);
                }
            }
            frontier = next;
        }
        return span.rank();
    }

    /** Opposite-volume graded double G_i=diag(L_i,-L_i), with optional
     * realification of its central complexification. The latter repeats each
     * real coordinate as (real,imaginary), without changing octonion products. */
    public static List<RationalMatrix> gradedDoubleGenerators(boolean complexified) {
        List<RationalMatrix> out=new ArrayList<>();
        for(RationalMatrix g:cliffordGenerators()) {
            Rational[][] a=zeros(16);
            for(int r=0;r<8;r++)for(int c=0;c<8;c++) {a[r][c]=g.get(r,c);a[r+8][c+8]=g.get(r,c).negate();}
            out.add(complexified?realify(new RationalMatrix(a)):new RationalMatrix(a));
        }
        return Collections.unmodifiableList(out);
    }
    public static RationalMatrix gradedDoubleGrading(boolean complexified) {
        Rational[][] a=zeros(16);
        for(int i=0;i<8;i++){a[i][i+8]=Rational.ONE;a[i+8][i]=Rational.ONE;}
        return complexified?realify(new RationalMatrix(a)):new RationalMatrix(a);
    }
    /** Central i on the 32-real-dimensional complexified opposite-volume double. */
    public static RationalMatrix gradedDoubleComplexStructure() {
        Rational[][] a=zeros(32);
        for(int i=0;i<16;i++){a[2*i+1][2*i]=Rational.ONE;a[2*i][2*i+1]=Rational.of(-1);}
        return new RationalMatrix(a);
    }
    private static Rational[][] zeros(int n){Rational[][] a=new Rational[n][n];for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);return a;}
    private static RationalMatrix realify(RationalMatrix g) {
        Rational[][] a=zeros(2*g.rows());
        for(int r=0;r<g.rows();r++)for(int c=0;c<g.columns();c++)a[2*r][2*c]=a[2*r+1][2*c+1]=g.get(r,c);
        return new RationalMatrix(a);
    }
    /** Row [realDimension, CliffordFailures, gradingFailures, complexFailures,
     * volumeMinusRank, volumePlusRank]. This is an algebraic graded module,
     * NOT a Weyl representation of Lorentz spacetime or a chirality selector. */
    public static RationalMatrix gradedComplexDoubleCertificate() {
        List<RationalMatrix> gs=gradedDoubleGenerators(true);int n=32;
        RationalMatrix identity=RationalMatrix.identity(n),gamma=gradedDoubleGrading(true),j=gradedDoubleComplexStructure();
        int clifford=0,grading=0,complex=0;
        if(!gamma.multiply(gamma).equals(identity))grading++;
        if(!j.multiply(j).equals(identity.scale(Rational.of(-1))))complex++;
        if(!j.multiply(gamma).equals(gamma.multiply(j)))complex++;
        RationalMatrix volume=identity;
        for(int i=0;i<7;i++) {
            RationalMatrix g=gs.get(i);volume=volume.multiply(g);
            if(!gamma.multiply(g).add(g.multiply(gamma)).isZero())grading++;
            if(!j.multiply(g).equals(g.multiply(j)))complex++;
            for(int k=0;k<7;k++) {
                RationalMatrix residual=g.multiply(gs.get(k)).add(gs.get(k).multiply(g));
                if(i==k)residual=residual.add(identity.scale(Rational.of(2)));
                if(!residual.isZero())clifford++;
            }
        }
        return new RationalMatrix(new Rational[][]{{Rational.of(n),Rational.of(clifford),Rational.of(grading),Rational.of(complex),
                Rational.of(identity.subtract(volume).rank()),Rational.of(identity.add(volume).rank())}});
    }

    /** Conditional constant-mode orbifold projector using the supplied internal
     * grading as a proposed image of spacetime gamma5. Both endpoint signs are
     * required; matching endpoints retain one sector, opposite endpoints none.
     * This operation does not identify an internal grading with spacetime
     * chirality and supplies no foundation spinor reconstruction. */
    public static RationalMatrix orbifoldConstantModeProjector(RationalVector signs) {
        if(signs.dimension()!=2)throw mathematics.core.MathFailure.invalid("Two endpoint parities required");
        for(int i=0;i<2;i++)if(!signs.get(i).equals(Rational.ONE) && !signs.get(i).equals(Rational.of(-1)))
            throw mathematics.core.MathFailure.invalid("Endpoint parities must be +1 or -1");
        RationalMatrix identity=RationalMatrix.identity(32),gamma=gradedDoubleGrading(true);
        return identity.add(gamma.scale(signs.get(0))).multiply(identity.add(gamma.scale(signs.get(1))))
                .scale(Rational.of(1,4));
    }
    /** Columns [realDimension,constantModeRank,projectorDefectRank,
     * centralComplexCommutatorRank,oddCompressedRank,oddLeakageRank].
     * The last column demonstrates that a retained sector is not a module for
     * the full odd internal Clifford action, though its even action descends. */
    public static RationalMatrix orbifoldConstantModeCertificate(RationalVector signs) {
        RationalMatrix p=orbifoldConstantModeProjector(signs),g=gradedDoubleGenerators(true).get(0);
        RationalMatrix j=gradedDoubleComplexStructure(),identity=RationalMatrix.identity(32);
        return new RationalMatrix(new Rational[][]{{Rational.of(32),Rational.of(p.rank()),
                Rational.of(p.multiply(p).subtract(p).rank()),Rational.of(p.multiply(j).subtract(j.multiply(p)).rank()),
                Rational.of(p.multiply(g).multiply(p).rank()),Rational.of(identity.subtract(p).multiply(g).multiply(p).rank())}});
    }

    /** Conditional parallel-zero-mode projector with supplied endpoint transport U.
     * Intersects ker(I-eta0 Gamma) with ker((I-eta1 Gamma) U). U must be
     * orthogonal and central-complex-linear; it need not preserve Gamma.
     * This is not a construction of CDT/CST/CFS spin transport. */
    public static RationalMatrix transportedEndpointProjector(RationalVector signs,RationalMatrix transport) {
        // Reuse the existing exact parity/domain validation.
        orbifoldConstantModeProjector(signs);
        if(transport.rows()!=32 || transport.columns()!=32)
            throw mathematics.core.MathFailure.invalid("32 by 32 endpoint transport required");
        RationalMatrix identity=RationalMatrix.identity(32),gamma=gradedDoubleGrading(true),j=gradedDoubleComplexStructure();
        if(!transport.transpose().multiply(transport).equals(identity))
            throw mathematics.core.MathFailure.invalid("Orthogonal endpoint transport required");
        if(!transport.multiply(j).equals(j.multiply(transport)))
            throw mathematics.core.MathFailure.invalid("Central-complex-linear transport required");
        RationalMatrix first=identity.subtract(gamma.scale(signs.get(0)));
        RationalMatrix second=identity.subtract(gamma.scale(signs.get(1))).multiply(transport);
        Rational[][] equations=new Rational[64][32];
        for(int r=0;r<32;r++) for(int c=0;c<32;c++) {equations[r][c]=first.get(r,c);equations[r+32][c]=second.get(r,c);}
        List<RationalVector> kernel=new RationalMatrix(equations).nullspace();
        if(kernel.isEmpty()) return identity.scale(Rational.ZERO);
        Rational[][] columns=new Rational[32][kernel.size()];
        for(int r=0;r<32;r++) for(int c=0;c<kernel.size();c++) columns[r][c]=kernel.get(c).get(r);
        RationalMatrix q=new RationalMatrix(columns),qt=q.transpose();
        return q.multiply(qt.multiply(q).inverse()).multiply(qt);
    }

    private static Rational[] flatten(RationalMatrix matrix) {
        Rational[] out = new Rational[matrix.rows() * matrix.columns()];
        for (int r = 0; r < matrix.rows(); r++) for (int c = 0; c < matrix.columns(); c++)
            out[r * matrix.columns() + c] = matrix.get(r, c);
        return out;
    }

    private static List<RationalVector> commutantBasis() {
        List<RationalMatrix> generators = cliffordGenerators();
        RationalHomogeneousSystem system = new RationalHomogeneousSystem(DIMENSION * DIMENSION);
        for (RationalMatrix generator : generators) for (int r = 0; r < DIMENSION; r++) for (int c = 0; c < DIMENSION; c++) {
            Rational[] row = new Rational[DIMENSION * DIMENSION];
            Arrays.fill(row, Rational.ZERO);
            for (int k = 0; k < DIMENSION; k++) {
                row[r * DIMENSION + k] = row[r * DIMENSION + k].add(generator.get(k, c));
                row[k * DIMENSION + c] = row[k * DIMENSION + c].subtract(generator.get(r, k));
            }
            system.add(row);
        }
        return system.nullspace();
    }

    /** Exact dimension of the commutant of the octonion Clifford action. */
    public static int cliffordCommutantDimension() {
        return commutantBasis().size();
    }

    /** Exact dimension of the octonion left nucleus {@code {a : a(xy)=(ax)y}}.
     * For a division algebra the left nucleus is the scalar line. */
    public static int octonionLeftNucleusDimension() {
        int count = 0;
        for (int m = 0; m < DIMENSION; m++) {
            boolean ok = true;
            for (int x = 0; x < DIMENSION && ok; x++) for (int y = 0; y < DIMENSION; y++)
                if (!basis(m).multiply(basis(x)).multiply(basis(y)).equals(basis(m).multiply(basis(x).multiply(basis(y))))) {
                    ok = false; break;
                }
            if (ok) count++;
        }
        return count;
    }
}
