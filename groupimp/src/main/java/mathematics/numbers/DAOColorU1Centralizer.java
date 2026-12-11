package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Exact investigation of a derived central u(1) commuting with the derived colour
 * su(3) on the 16-dimensional Dixon occupation ideal.
 *
 * <p>The candidate central generator is the coordinate restriction {@code J} of the
 * central complex phase {@code i_C} (left multiplication by the complex unit) to the
 * occupation span, exposed by {@link HistoricalIdealInvariance#complexStructureCoordinates()}.
 * Because {@code i_C} is central and orthogonal with {@code i_C^2 = -I}, and the
 * occupation ideal is a left module over the algebra, {@code i_C} preserves the ideal
 * exactly and {@code J} is a genuine complex structure commuting with every real
 * operator that is itself induced from the (central) algebra action — in particular the
 * eight derived colour generators.</p>
 *
 * <p>This class does not claim that {@code J} is the physical hypercharge.  The supplied
 * diagonal hypercharge {@code Y} is a separate datum; whether it commutes with colour and
 * whether it is proportional to {@code J} are decided here by exact computation.</p>
 */
public final class DAOColorU1Centralizer {

    private final RationalMatrix j;                 // 16x16 complex structure
    private final RationalMatrix jSquared;          // J^2
    private final int jRank;
    private final Rational jTrace;
    private final boolean complexPhasePreservesIdeal;
    private final int complexPhaseAugmentedRank;
    private final List<RationalMatrix> colourCommutators; // [J, T_a]
    private final int[] colourCommutatorRanks;
    private final int colourSpanRank;               // rank of the 8 colour generators
    private final int combinedRank;                 // rank of {J, T_0..T_7}
    private final int nineAlgebraCentreDimension;   // centre of span{J, T_a}
    private final boolean metricSkew;               // J^T G + G J = 0
    private final List<RationalMatrix> yCommutators; // [Y, T_a]
    private final int[] yCommutatorRanks;
    private final int hyperchargeNonCommutingCount;
    private final boolean yProportionalToJ;
    private final int commutantDimension;
    private final int complexCentralizerDimension;
    private final int colourCentreDimension;

    private DAOColorU1Centralizer(RationalMatrix j, RationalMatrix jSquared, int jRank, Rational jTrace,
            boolean complexPhasePreservesIdeal, int complexPhaseAugmentedRank,
            List<RationalMatrix> colourCommutators, int[] colourCommutatorRanks,
            int colourSpanRank, int combinedRank, int nineAlgebraCentreDimension, boolean metricSkew,
            List<RationalMatrix> yCommutators, int[] yCommutatorRanks, int hyperchargeNonCommutingCount,
            boolean yProportionalToJ, int commutantDimension, int complexCentralizerDimension,
            int colourCentreDimension) {
        this.j = j;
        this.jSquared = jSquared;
        this.jRank = jRank;
        this.jTrace = jTrace;
        this.complexPhasePreservesIdeal = complexPhasePreservesIdeal;
        this.complexPhaseAugmentedRank = complexPhaseAugmentedRank;
        this.colourCommutators = colourCommutators;
        this.colourCommutatorRanks = colourCommutatorRanks;
        this.colourSpanRank = colourSpanRank;
        this.combinedRank = combinedRank;
        this.nineAlgebraCentreDimension = nineAlgebraCentreDimension;
        this.metricSkew = metricSkew;
        this.yCommutators = yCommutators;
        this.yCommutatorRanks = yCommutatorRanks;
        this.hyperchargeNonCommutingCount = hyperchargeNonCommutingCount;
        this.yProportionalToJ = yProportionalToJ;
        this.commutantDimension = commutantDimension;
        this.complexCentralizerDimension = complexCentralizerDimension;
        this.colourCentreDimension = colourCentreDimension;
    }

    private static DAOColorU1Centralizer MODEL = null;

    public static synchronized DAOColorU1Centralizer model() {
        if (MODEL == null) MODEL = compute();
        return MODEL;
    }

    public RationalMatrix j() { return j; }
    public RationalMatrix jSquared() { return jSquared; }
    public int jRank() { return jRank; }
    public Rational jTrace() { return jTrace; }
    public boolean complexPhasePreservesIdeal() { return complexPhasePreservesIdeal; }
    public int complexPhaseAugmentedRank() { return complexPhaseAugmentedRank; }
    public List<RationalMatrix> colourCommutators() { return colourCommutators; }
    public int[] colourCommutatorRanks() { return colourCommutatorRanks.clone(); }
    public int colourSpanRank() { return colourSpanRank; }
    public int combinedRank() { return combinedRank; }
    public int nineAlgebraCentreDimension() { return nineAlgebraCentreDimension; }
    public boolean metricSkew() { return metricSkew; }
    public List<RationalMatrix> yCommutators() { return yCommutators; }
    public int[] yCommutatorRanks() { return yCommutatorRanks.clone(); }
    public int hyperchargeNonCommutingCount() { return hyperchargeNonCommutingCount; }
    public boolean yProportionalToJ() { return yProportionalToJ; }
    public int commutantDimension() { return commutantDimension; }
    public int complexCentralizerDimension() { return complexCentralizerDimension; }
    public int colourCentreDimension() { return colourCentreDimension; }

    /** Whether J commutes exactly with all eight derived colour generators. */
    public boolean jCommutesWithColour() {
        for (int rank : colourCommutatorRanks) if (rank != 0) return false;
        return true;
    }

    /** Whether the nine generators {J, T_a} form a 9-dimensional su(3) (+) u(1). */
    public boolean formsSu3PlusU1() {
        return complexPhasePreservesIdeal
                && jRank == 16
                && jCommutesWithColour()
                && combinedRank == 9
                && nineAlgebraCentreDimension == 1
                && colourCentreDimension == 0
                && metricSkew;
    }

    private static DAOColorU1Centralizer compute() {
        HistoricalIdealInvariance invariance = HistoricalIdealInvariance.model();
        RationalMatrix basis = invariance.basis();          // 128 x 16
        RationalMatrix gramInverse = invariance.gramInverse(); // 16 x 16
        RationalMatrix phase = RationalDixonZ2.complexPhaseGeneratorMatrix(); // 128 x 128

        // Coordinate restriction J = (B^T B)^{-1} B^T i_C B.
        RationalMatrix j = gramInverse.multiply(basis.transpose().multiply(phase).multiply(basis));
        RationalMatrix jSquared = j.multiply(j);
        int jRank = j.rank();
        Rational jTrace = j.trace();

        // Does i_C preserve the ideal exactly?  rank([B | i_C B]) == 16.
        RationalMatrix phaseImage = phase.multiply(basis);
        int augmented = augmentedRank(basis, phaseImage);
        boolean preserves = augmented == 16;

        // Metric compatibility: J^T G + G J = 0, with G = B^T B = gramInverse^{-1}.
        RationalMatrix gram = basis.transpose().multiply(basis);
        RationalMatrix metricResidual = j.transpose().multiply(gram).add(gram.multiply(j));
        boolean metricSkew = metricResidual.isZero();

        RestrictedColorStabilizer color = RestrictedColorStabilizer.model();
        List<RationalMatrix> colourGenerators = color.generators();

        // [J, T_a] for all eight colour generators.
        List<RationalMatrix> colourCommutators = new ArrayList<RationalMatrix>();
        int[] colourRanks = new int[colourGenerators.size()];
        for (int a = 0; a < colourGenerators.size(); a++) {
            RationalMatrix commutator = commutator(j, colourGenerators.get(a));
            colourCommutators.add(commutator);
            colourRanks[a] = commutator.rank();
        }

        // Colour span rank and combined rank with J.
        List<RationalMatrix> withJ = new ArrayList<RationalMatrix>(colourGenerators);
        withJ.add(j);
        int colourSpanRank = spanRank(colourGenerators);
        int combinedRank = spanRank(withJ);

        // Centre of the nine-dimensional algebra span{J, T_a} from its structure constants.
        Rational[][][] f = structureConstants(withJ);
        int nineCentre = centreDimension(f);
        int colourCentre = color.centerDimension();

        // Supplied hypercharge Y commutators with colour.
        RationalMatrix y = WittGaugeAction.model().hypercharge();
        List<RationalMatrix> yCommutators = new ArrayList<RationalMatrix>();
        int[] yRanks = new int[colourGenerators.size()];
        int yFailures = 0;
        for (int a = 0; a < colourGenerators.size(); a++) {
            RationalMatrix commutator = commutator(y, colourGenerators.get(a));
            yCommutators.add(commutator);
            yRanks[a] = commutator.rank();
            if (commutator.rank() != 0) yFailures++;
        }
        boolean yProportional = proportional(y, j);

        return new DAOColorU1Centralizer(j, jSquared, jRank, jTrace, preserves, augmented,
                colourCommutators, colourRanks, colourSpanRank, combinedRank, nineCentre, metricSkew,
                yCommutators, yRanks, yFailures, yProportional,
                color.commutantDimension(), color.complexCentralizerDimension(), colourCentre);
    }

    // ------------------------------------------------------------------

    private static RationalMatrix commutator(RationalMatrix a, RationalMatrix b) {
        return a.multiply(b).add(b.multiply(a).scale(Rational.ONE.negate()));
    }

    private static int augmentedRank(RationalMatrix basis, RationalMatrix image) {
        int rows = basis.rows();
        int cols = basis.columns();
        Rational[][] all = new Rational[rows][cols + image.columns()];
        for (int column = 0; column < cols; column++)
            for (int row = 0; row < rows; row++) all[row][column] = basis.get(row, column);
        for (int column = 0; column < image.columns(); column++)
            for (int row = 0; row < rows; row++) all[row][cols + column] = image.get(row, column);
        return new RationalMatrix(all).rank();
    }

    private static int spanRank(List<RationalMatrix> matrices) {
        if (matrices.isEmpty()) return 0;
        int size = matrices.get(0).rows();
        Rational[][] rows = new Rational[size * size][matrices.size()];
        for (int k = 0; k < matrices.size(); k++)
            for (int r = 0; r < size; r++)
                for (int c = 0; c < size; c++) rows[r * size + c][k] = matrices.get(k).get(r, c);
        return new RationalMatrix(rows).rank();
    }

    private static Rational[][][] structureConstants(List<RationalMatrix> generators) {
        int count = generators.size();
        int size = generators.get(0).rows();
        RationalMatrix span = flatten(generators);
        RationalMatrix solve = span.transpose().multiply(span).inverse().multiply(span.transpose());
        Rational[][][] result = new Rational[count][count][count];
        for (int a = 0; a < count; a++)
            for (int b = 0; b < count; b++) {
                RationalMatrix bracket = commutator(generators.get(a), generators.get(b));
                Rational[] rhs = new Rational[size * size];
                for (int row = 0; row < size; row++)
                    for (int column = 0; column < size; column++) rhs[row * size + column] = bracket.get(row, column);
                RationalVector coefficients = solve.multiply(new RationalVector(rhs));
                for (int c = 0; c < count; c++) result[a][b][c] = coefficients.get(c);
            }
        return result;
    }

    private static RationalMatrix flatten(List<RationalMatrix> matrices) {
        int size = matrices.get(0).rows();
        Rational[][] rows = new Rational[size * size][matrices.size()];
        for (int k = 0; k < matrices.size(); k++)
            for (int r = 0; r < size; r++)
                for (int c = 0; c < size; c++) rows[r * size + c][k] = matrices.get(k).get(r, c);
        return new RationalMatrix(rows);
    }

    private static int centreDimension(Rational[][][] f) {
        int count = f.length;
        Rational[][] rows = new Rational[count * count][count];
        for (int a = 0; a < count; a++)
            for (int b = 0; b < count; b++)
                for (int c = 0; c < count; c++) rows[a * count + b][c] = f[a][b][c];
        return new RationalMatrix(rows).nullspace().size();
    }

    private static boolean proportional(RationalMatrix a, RationalMatrix b) {
        int n = a.rows();
        Rational lambda = null;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                Rational x = a.get(i, j), y = b.get(i, j);
                if (y.signum() == 0) {
                    if (x.signum() != 0) return false;
                } else {
                    Rational candidate = x.divide(y);
                    if (lambda == null) lambda = candidate;
                    else if (!lambda.equals(candidate)) return false;
                }
            }
        return true;
    }

    public static void main(String[] args) {
        DAOColorU1Centralizer a = model();
        System.out.println("J is 16x16 = " + a.j().rows() + "x" + a.j().columns());
        System.out.println("complex phase preserves ideal = " + a.complexPhasePreservesIdeal()
                + " (augmented rank " + a.complexPhaseAugmentedRank() + ")");
        System.out.println("J^2 = -I ? " + a.jSquared().equals(RationalMatrix.identity(16).scale(Rational.ONE.negate())));
        System.out.println("rank J = " + a.jRank());
        System.out.println("trace J = " + a.jTrace());
        System.out.println("metric skew (J^T G + G J = 0) = " + a.metricSkew());
        System.out.println("colour commutator ranks = " + Arrays.toString(a.colourCommutatorRanks()));
        System.out.println("J commutes with colour = " + a.jCommutesWithColour());
        System.out.println("colour span rank = " + a.colourSpanRank());
        System.out.println("combined rank {J,T_a} = " + a.combinedRank());
        System.out.println("nine-algebra centre dim = " + a.nineAlgebraCentreDimension());
        System.out.println("colour centre dim = " + a.colourCentreDimension());
        System.out.println("forms su(3) (+) u(1) = " + a.formsSu3PlusU1());
        System.out.println("Y commutator ranks = " + Arrays.toString(a.yCommutatorRanks()));
        System.out.println("Y non-commuting count = " + a.hyperchargeNonCommutingCount());
        System.out.println("Y proportional to J = " + a.yProportionalToJ());
        System.out.println("commutant dim = " + a.commutantDimension());
        System.out.println("complex centralizer dim = " + a.complexCentralizerDimension());
    }
}