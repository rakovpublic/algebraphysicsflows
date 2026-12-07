package mathematics.numbers;

import mathematics.calculus.Polynomial;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Exact simultaneous representation of the 16-dimensional Dixon occupation ideal under the
 * derived colour action and the compact module-symmetry algebra
 * {@code k = C cap so(G)} of {@link DAOCommutantDerivation}.
 *
 * <p>{@code k} is a compact reductive Lie algebra of dimension 10 with a one-dimensional
 * centre.  Its derived algebra is the sum of three simple three-dimensional ideals, each a
 * compact {@code su(2)}.  This class constructs those three ideals explicitly (by splitting
 * the associative commutant with its two central idempotents and by computing the centroid
 * of the {@code M4(R)} part), normalises them to the standard {@code [X,Y]=Z} relations,
 * and then computes, with exact rational arithmetic:</p>
 *
 * <ul>
 *   <li>the quadratic Casimir spectrum of every {@code su(2)} on the ideal;</li>
 *   <li>the joint decomposition with the derived colour Casimir;</li>
 *   <li>the decomposition of the distinguished complex structure {@code J};</li>
 *   <li>the exact centraliser in {@code C} of each colour-plus-{@code su(2)} action, its
 *       metric-skew part, and the abelian (central) generators of that metric-skew part;</li>
 *   <li>which factors, if any, are distinguished by the module action or by {@code J}.</li>
 * </ul>
 *
 * <p>No supplied Standard Model quantum number is used.  The result is a statement about the
 * derived module symmetry, not an identification with the physical weak group.</p>
 */
public final class DAOModuleDecomposition {

    private static final int DIM = 16;

    /** Index labels for the three simple {@code su(2)} ideals. */
    public static final int IDEAL_A = 0;
    public static final int IDEAL_B = 1;
    public static final int IDEAL_C = 2;

    /** What the derived compact factors are, and what they are not. */
    public enum Classification {
        /** The three compact su(2) ideals are exact derived module symmetries. */
        DERIVED_MODULE_SYMMETRY,
        /** The construction is incomplete or could not be verified. */
        UNRESOLVED
    }

    /** Outcome of the weak-sector question for the three simple ideals. */
    public enum WeakSectorStatus {
        /** No simple ideal acts on both the colour-singlet and colour-nontrivial sectors. */
        NO_SIMPLE_IDEAL_COUPLES_TO_BOTH_SECTORS,
        /** A simple ideal acts on both sectors; the weak question is not obstructed this way. */
        A_SIMPLE_IDEAL_COUPLES_TO_BOTH_SECTORS,
        UNRESOLVED
    }

    private static final DAOModuleDecomposition MODEL = compute();

    private final List<RationalMatrix> commutant;
    private final List<RationalMatrix> metricSkew;
    private final RationalMatrix metric;
    private final RationalMatrix idempotentSinglet;
    private final RationalMatrix idempotentTriplet;
    private final List<RationalMatrix> su2A;
    private final List<RationalMatrix> su2B;
    private final List<RationalMatrix> su2C;
    private final RationalMatrix centreGenerator;
    private final RationalMatrix complexStructure;
    private final RationalMatrix complexStructureSingletPart;
    private final RationalMatrix complexStructureTripletPart;
    private final int complexStructureIdealIndex;
    private final boolean complexStructureTripletPartIsCentre;

    private final RationalMatrix[] casimir;
    private final List<List<Rational>> casimirEigenvalues = new ArrayList<List<Rational>>();
    private final boolean[] actsOnSinglet;
    private final boolean[] actsOnTriplet;
    private final int[] centralizerDimension;
    private final int[] metricSkewCentralizerDimension;
    private final List<List<RationalMatrix>> abelianCentralizer = new ArrayList<List<RationalMatrix>>();

    private final List<Rational> colourCasimirEigenvalues;

    private DAOModuleDecomposition(List<RationalMatrix> commutant,
                                   List<RationalMatrix> metricSkew,
                                   RationalMatrix metric,
                                   RationalMatrix idempotentSinglet,
                                   RationalMatrix idempotentTriplet,
                                   List<RationalMatrix> su2A,
                                   List<RationalMatrix> su2B,
                                   List<RationalMatrix> su2C,
                                   RationalMatrix centreGenerator,
                                   RationalMatrix complexStructure,
                                   RationalMatrix complexStructureSingletPart,
                                   RationalMatrix complexStructureTripletPart,
                                   int complexStructureIdealIndex,
                                   boolean complexStructureTripletPartIsCentre,
                                   RationalMatrix[] casimir,
                                   List<List<Rational>> casimirEigenvalues,
                                   boolean[] actsOnSinglet,
                                   boolean[] actsOnTriplet,
                                   int[] centralizerDimension,
                                   int[] metricSkewCentralizerDimension,
                                   List<List<RationalMatrix>> abelianCentralizer,
                                   List<Rational> colourCasimirEigenvalues) {
        this.commutant = Collections.unmodifiableList(commutant);
        this.metricSkew = Collections.unmodifiableList(metricSkew);
        this.metric = metric;
        this.idempotentSinglet = idempotentSinglet;
        this.idempotentTriplet = idempotentTriplet;
        this.su2A = Collections.unmodifiableList(su2A);
        this.su2B = Collections.unmodifiableList(su2B);
        this.su2C = Collections.unmodifiableList(su2C);
        this.centreGenerator = centreGenerator;
        this.complexStructure = complexStructure;
        this.complexStructureSingletPart = complexStructureSingletPart;
        this.complexStructureTripletPart = complexStructureTripletPart;
        this.complexStructureIdealIndex = complexStructureIdealIndex;
        this.complexStructureTripletPartIsCentre = complexStructureTripletPartIsCentre;
        this.casimir = casimir;
        this.casimirEigenvalues.addAll(casimirEigenvalues);
        this.actsOnSinglet = actsOnSinglet;
        this.actsOnTriplet = actsOnTriplet;
        this.centralizerDimension = centralizerDimension;
        this.metricSkewCentralizerDimension = metricSkewCentralizerDimension;
        this.abelianCentralizer.addAll(abelianCentralizer);
        this.colourCasimirEigenvalues = Collections.unmodifiableList(colourCasimirEigenvalues);
    }

    /** Exhaustive native-product closure residual norms on the occupation span.
     * This span is not an internal algebra; projection would change multiplication.
     * Only the even C tensor H tensor O product is sampled, not a transfer of the
     * Two-Tier crossed-product derivation classification.
     */
    public static RationalMatrix occupationProductClosureResiduals() {
        HistoricalIdealInvariance h=HistoricalIdealInvariance.model();RationalMatrix b=h.basis(),left=h.gramInverse().multiply(b.transpose());
        Rational[][] out=new Rational[16][16];
        for(int i=0;i<16;i++) for(int j=0;j<16;j++) {
            RationalVector p=RationalDixonZ2.fromVector(b.column(i)).multiply(RationalDixonZ2.fromVector(b.column(j))).toVector();
            RationalVector error=p.add(b.multiply(left.multiply(p)).scale(Rational.of(-1)));Rational norm=Rational.ZERO;
            for(int r=0;r<128;r++) norm=norm.add(error.get(r).pow(2));out[i][j]=norm;
        }
        return new RationalMatrix(out);
    }
    /** Compact colour/J commutant fixing the selected Witt vacuum. Necessary
     * for ambient unital automorphisms fixing i_C and e4, not sufficient for
     * product covariance. No particle charge enters the linear system.
     */
    public static List<RationalMatrix> occupationCompactVacuumStabilizer() {
        return occupationCompactActions(true);
    }
    /** Full compact colour/J commutant; no vacuum-fixing assumption. */
    public static List<RationalMatrix> occupationCompactComplexActions() {
        return occupationCompactActions(false);
    }
    private static List<RationalMatrix> occupationCompactActions(boolean fixVacuum) {
        HistoricalIdealInvariance h=HistoricalIdealInvariance.model();RationalMatrix b=h.basis(),g=b.transpose().multiply(b),j=h.complexStructureCoordinates();
        List<RationalMatrix> gs=new ArrayList<>(RestrictedColorStabilizer.model().generators());gs.add(j);
        List<RationalMatrix> cs=DAOJointModuleDecomposition.commutant(gs);
        RationalVector vacuum=h.gramInverse().multiply(b.transpose()).multiply(DixonMinimalLeftIdeal.wittVacuum().toVector());
        Rational[][] eq=new Rational[fixVacuum?272:256][cs.size()];
        for(int k=0;k<cs.size();k++) {
            RationalMatrix a=cs.get(k),skew=a.transpose().multiply(g).add(g.multiply(a));RationalVector v=a.multiply(vacuum);
            for(int r=0;r<16;r++){if(fixVacuum) eq[256+r][k]=v.get(r);for(int c=0;c<16;c++)eq[r*16+c][k]=skew.get(r,c);}
        }
        List<RationalMatrix> result=new ArrayList<>();
        for(RationalVector v:new RationalMatrix(eq).nullspace()) {
            RationalMatrix a=RationalMatrix.identity(16).scale(Rational.ZERO);for(int k=0;k<cs.size();k++)a=a.add(cs.get(k).scale(v.get(k)));result.add(a);
        }
        return Collections.unmodifiableList(result);
    }

    /** Necessary Leibniz relations for an ambient extension of the ACTUAL compact
     * colour/J commutant. All products lie in the even native C tensor H tensor O
     * subalgebra; no crossed-product derivation classification is imported.
     * Rows [input span dimension, parameter count, expanded span, constraint rank].
     * Full parameter rank excludes every nonzero linear combination, even before
     * imposing ambient metric, grading, e4 or vacuum conditions. Zero restriction
     * does NOT imply that the ambient derivation itself is zero.
     */
    public static RationalMatrix occupationCompactExtensionCertificate() { return ExtensionHolder.AUDIT.summary; }
    /** Independent constraint rows [round,word column,ambient coordinate,c_0,...].
     * A putative extension with coefficients u must obey sum c_k u_k=0.
     * Words are the old independent basis followed by its row-major binary products;
     * the new independent basis uses native RationalMatrix pivotColumns().
     */
    public static RationalMatrix occupationCompactExtensionRelations() { return ExtensionHolder.AUDIT.relations; }
    private static final class ExtensionHolder { static final ExtensionAudit AUDIT=extensionAudit(); }
    private static final class ExtensionAudit {
        final RationalMatrix summary,relations;
        ExtensionAudit(RationalMatrix s,RationalMatrix r) { summary=s;relations=r; }
    }
    private static final class ProductWord {
        final RationalDixonZ2 value;
        final List<RationalDixonZ2> derivatives;
        ProductWord(RationalDixonZ2 v,List<RationalDixonZ2> d) { value=v;derivatives=d; }
        ProductWord multiply(ProductWord b) {
            List<RationalDixonZ2> d=new ArrayList<>();
            for(int k=0;k<derivatives.size();k++)
                d.add(derivatives.get(k).multiply(b.value).add(value.multiply(b.derivatives.get(k))));
            return new ProductWord(value.multiply(b.value),d);
        }
    }
    private static RationalMatrix wordColumns(List<ProductWord> words,int derivative) {
        Rational[][] a=new Rational[128][words.size()];
        for(int c=0;c<words.size();c++) {
            RationalVector v=(derivative<0?words.get(c).value:words.get(c).derivatives.get(derivative)).toVector();
            for(int r=0;r<128;r++) a[r][c]=v.get(r);
        }
        return new RationalMatrix(a);
    }
    private static ExtensionAudit extensionAudit() {
        RationalMatrix b=HistoricalIdealInvariance.model().basis();
        List<RationalMatrix> actions=occupationCompactComplexActions();int p=actions.size();
        List<RationalMatrix> images=new ArrayList<>();for(RationalMatrix x:actions) images.add(b.multiply(x));
        List<ProductWord> basis=new ArrayList<>();
        for(int c=0;c<b.columns();c++) {
            List<RationalDixonZ2> d=new ArrayList<>();for(RationalMatrix a:images) d.add(RationalDixonZ2.fromVector(a.column(c)));
            basis.add(new ProductWord(RationalDixonZ2.fromVector(b.column(c)),d));
        }
        mathematics.linear.RationalHomogeneousSystem constraints=new mathematics.linear.RationalHomogeneousSystem(p);
        List<Rational[]> records=new ArrayList<>(),summaries=new ArrayList<>();
        // Two bounded word rounds give necessary relations, not a generic symbolic engine.
        for(int round=0;round<2;round++) {
            List<ProductWord> words=new ArrayList<>(basis);
            for(ProductWord x:basis) for(ProductWord y:basis) words.add(x.multiply(y));
            RationalMatrix all=wordColumns(words,-1);List<ProductWord> selected=new ArrayList<>();
            for(int c:all.pivotColumns()) selected.add(words.get(c));
            RationalMatrix span=wordColumns(selected,-1);
            RationalMatrix coordinates=span.transpose().multiply(span).inverse().multiply(span.transpose()).multiply(all);
            if(!span.multiply(coordinates).equals(all)) throw new IllegalStateException("Word span reconstruction failed");
            List<RationalMatrix> residuals=new ArrayList<>();
            for(int k=0;k<p;k++) residuals.add(wordColumns(words,k).subtract(wordColumns(selected,k).multiply(coordinates)));
            for(int c=0;c<words.size();c++) for(int r=0;r<128;r++) {
                Rational[] row=new Rational[p];for(int k=0;k<p;k++) row[k]=residuals.get(k).get(r,c);
                if(constraints.add(row)) {
                    Rational[] record=new Rational[p+3];record[0]=Rational.of(round);record[1]=Rational.of(c);record[2]=Rational.of(r);
                    System.arraycopy(row,0,record,3,p);records.add(record);
                }
            }
            summaries.add(new Rational[]{Rational.of(basis.size()),Rational.of(p),Rational.of(selected.size()),Rational.of(constraints.rank())});
            basis=selected;
        }
        if(records.isEmpty()) { Rational[] zero=new Rational[p+3];Arrays.fill(zero,Rational.ZERO);records.add(zero); }
        return new ExtensionAudit(new RationalMatrix(summaries.toArray(new Rational[0][])),new RationalMatrix(records.toArray(new Rational[0][])));
    }

    public static DAOModuleDecomposition model() {
        return MODEL;
    }

    // ------------------------------------------------------------------ simple ideals

    /** The three simple {@code su(2)} ideals of {@code k}, each in standard normalisation. */
    public List<List<RationalMatrix>> su2Ideals() {
        List<List<RationalMatrix>> result = new ArrayList<List<RationalMatrix>>();
        result.add(su2A);
        result.add(su2B);
        result.add(su2C);
        return Collections.unmodifiableList(result);
    }

    public List<RationalMatrix> su2Ideal(int index) {
        return su2Ideals().get(index);
    }

    /** The one-dimensional centre generator of {@code k}. */
    public RationalMatrix centreGenerator() {
        return centreGenerator;
    }

    public RationalMatrix metric() {
        return metric;
    }

    /** Actual ambient occupation-basis columns, not an inferred minimal-ideal claim. */
    public List<RationalMatrix> getOccupationBasis() {
        RationalMatrix b=HistoricalIdealInvariance.model().basis();
        List<RationalMatrix> result=new ArrayList<>();
        for(int c=0;c<b.columns();c++) {
            Rational[][] column=new Rational[b.rows()][1];
            for(int r=0;r<b.rows();r++) column[r][0]=b.get(r,c);
            result.add(new RationalMatrix(column));
        }
        return Collections.unmodifiableList(result);
    }

    public List<RationalMatrix> commutantBasis() {
        return commutant;
    }

    public List<RationalMatrix> metricSkewBasis() {
        return metricSkew;
    }

    /** The rank-four central idempotent of {@code C}, projecting onto the colour-singlet sector. */
    public RationalMatrix idempotentSinglet() {
        return idempotentSinglet;
    }

    /** The rank-twelve central idempotent of {@code C}, projecting onto the colour-nontrivial sector. */
    public RationalMatrix idempotentTriplet() {
        return idempotentTriplet;
    }

    /** True when the three ideals commute pairwise. */
    public boolean pairwiseCommute() {
        for (int i = 0; i < 3; i++) {
            for (int j = i + 1; j < 3; j++) {
                for (RationalMatrix a : su2Ideal(i)) {
                    for (RationalMatrix b : su2Ideal(j)) {
                        if (!commutator(a, b).isZero()) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    /** Rank of the union of the three ideals; equals the derived dimension of {@code k} when 9. */
    public int idealsSpanRank() {
        List<RationalMatrix> all = new ArrayList<RationalMatrix>();
        all.addAll(su2A);
        all.addAll(su2B);
        all.addAll(su2C);
        return spanRank(all);
    }

    /** True when the three ideals together with the centre span all of {@code k}. */
    public boolean idealsPlusCentreSpanK() {
        List<RationalMatrix> all = new ArrayList<RationalMatrix>();
        all.addAll(su2A);
        all.addAll(su2B);
        all.addAll(su2C);
        all.add(centreGenerator);
        return spanRank(all) == metricSkew.size();
    }

    /** True when the centre is not already contained in the span of the three ideals. */
    public boolean centreIsIndependent() {
        List<RationalMatrix> all = new ArrayList<RationalMatrix>();
        all.addAll(su2A);
        all.addAll(su2B);
        all.addAll(su2C);
        return !inSpan(all, centreGenerator);
    }

    // ------------------------------------------------------------------ Casimir and module action

    public RationalMatrix casimir(int idealIndex) {
        return casimir[idealIndex];
    }

    public List<Rational> casimirEigenvalues(int idealIndex) {
        return Collections.unmodifiableList(casimirEigenvalues.get(idealIndex));
    }

    public int casimirMultiplicity(int idealIndex, Rational eigenvalue) {
        return casimir[idealIndex].eigenvalueMultiplicity(eigenvalue);
    }

    /** True when the ideal acts nontrivially on the colour-singlet sector (image of e1). */
    public boolean actsOnColourSingletSector(int idealIndex) {
        return actsOnSinglet[idealIndex];
    }

    /** True when the ideal acts nontrivially on the colour-nontrivial sector (image of e2). */
    public boolean actsOnColourTripletSector(int idealIndex) {
        return actsOnTriplet[idealIndex];
    }

    public List<Rational> colourCasimirEigenvalues() {
        return colourCasimirEigenvalues;
    }

    /**
     * Dimension of the joint eigenspace of the colour Casimir (eigenvalue
     * {@code colourEigenvalue}) and the {@code su(2)} Casimir (eigenvalue
     * {@code idealEigenvalue}) on the 16-dimensional ideal.
     */
    public int jointDimension(int idealIndex, Rational colourEigenvalue, Rational idealEigenvalue) {
        RationalMatrix colourCasimir = RestrictedColorStabilizer.model().casimir();
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int row = 0; row < DIM; row++) {
            Rational[] equation = new Rational[DIM];
            for (int column = 0; column < DIM; column++) {
                Rational diagonal = (row == column) ? Rational.ONE : Rational.ZERO;
                equation[column] = colourCasimir.get(row, column)
                        .subtract(colourEigenvalue.multiply(diagonal));
            }
            rows.add(equation);
        }
        RationalMatrix idealCasimir = casimir[idealIndex];
        for (int row = 0; row < DIM; row++) {
            Rational[] equation = new Rational[DIM];
            for (int column = 0; column < DIM; column++) {
                Rational diagonal = (row == column) ? Rational.ONE : Rational.ZERO;
                equation[column] = idealCasimir.get(row, column)
                        .subtract(idealEigenvalue.multiply(diagonal));
            }
            rows.add(equation);
        }
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size();
    }

    // ------------------------------------------------------------------ complex structure

    public RationalMatrix complexStructure() {
        return complexStructure;
    }

    public RationalMatrix complexStructureSingletPart() {
        return complexStructureSingletPart;
    }

    public RationalMatrix complexStructureTripletPart() {
        return complexStructureTripletPart;
    }

    /**
     * Index of the simple ideal that contains the singlet part {@code e1 J e1} of the complex
     * structure, or {@code -1} if it lies in no single ideal.  This distinguishes one of the
     * two ideals inside the {@code M4(R)} factor from the other.
     */
    public int complexStructureIdealIndex() {
        return complexStructureIdealIndex;
    }

    /** True when {@code e2 J e2} equals the centre generator (up to a nonzero scalar). */
    public boolean complexStructureTripletPartIsCentre() {
        return complexStructureTripletPartIsCentre;
    }

    // ------------------------------------------------------------------ centralisers

    /** Dimension of {@code {X in C : [X, colour] = 0 and [X, su(2)_i] = 0}}. */
    public int centralizerDimension(int idealIndex) {
        return centralizerDimension[idealIndex];
    }

    /** Dimension of the metric-skew part of the above centraliser. */
    public int metricSkewCentralizerDimension(int idealIndex) {
        return metricSkewCentralizerDimension[idealIndex];
    }

    /** Dimension of the Lie centre of the metric-skew centraliser. */
    public int abelianCentralizerDimension(int idealIndex) {
        return abelianCentralizer.get(idealIndex).size();
    }

    /** Basis of the Lie centre of the metric-skew centraliser. */
    public List<RationalMatrix> abelianCentralizerBasis(int idealIndex) {
        return Collections.unmodifiableList(abelianCentralizer.get(idealIndex));
    }

    /** The unique abelian central generator, or {@code null} when the centre is not one-dimensional. */
    public RationalMatrix abelianGenerator(int idealIndex) {
        List<RationalMatrix> basis = abelianCentralizer.get(idealIndex);
        return basis.size() == 1 ? basis.get(0) : null;
    }

    /**
     * True when the abelian central generator of every candidate coincides with the centre of
     * {@code k} up to a nonzero rational scalar.  The central generator is then not a new
     * hypercharge direction: it is the same complex structure on the colour-nontrivial sector.
     */
    public boolean abelianGeneratorIsCentre(int idealIndex) {
        RationalMatrix generator = abelianGenerator(idealIndex);
        return generator != null && proportional(generator, centreGenerator);
    }

    // ------------------------------------------------------------------ diagonal candidate

    /**
     * One diagonal compact {@code su(2)} subalgebra built from the {@code M4(R)} ideal and the
     * {@code M2(C)} ideal.  Unlike a simple ideal it acts on both colour sectors, but the
     * isomorphism between the two simple factors is not canonical, so this is one member of a
     * family rather than a derived gauge group.
     */
    public List<RationalMatrix> diagonalSu2() {
        List<RationalMatrix> diagonal = new ArrayList<RationalMatrix>();
        for (int index = 0; index < 3; index++) {
            diagonal.add(su2A.get(index).add(su2C.get(index)));
        }
        return Collections.unmodifiableList(diagonal);
    }

    public boolean diagonalSu2ActsOnBothColourSectors() {
        RationalMatrix casimirMatrix = zero();
        for (RationalMatrix generator : diagonalSu2()) {
            casimirMatrix = casimirMatrix.add(generator.multiply(generator));
        }
        return !casimirMatrix.multiply(idempotentSinglet).isZero()
                && !casimirMatrix.multiply(idempotentTriplet).isZero();
    }

    // ------------------------------------------------------------------ classification

    public Classification classification() {
        boolean verified = su2A.size() == 3 && su2B.size() == 3 && su2C.size() == 3
                && pairwiseCommute() && idealsSpanRank() == 9 && idealsPlusCentreSpanK()
                && centreIsIndependent();
        return verified ? Classification.DERIVED_MODULE_SYMMETRY : Classification.UNRESOLVED;
    }

    public WeakSectorStatus weakSectorStatus() {
        for (int index = 0; index < 3; index++) {
            if (actsOnColourSingletSector(index) && actsOnColourTripletSector(index)) {
                return WeakSectorStatus.A_SIMPLE_IDEAL_COUPLES_TO_BOTH_SECTORS;
            }
        }
        return WeakSectorStatus.NO_SIMPLE_IDEAL_COUPLES_TO_BOTH_SECTORS;
    }

    /**
     * Number of simple ideals distinguished by the derived data: the ideal carrying the
     * singlet part of {@code J}, and the ideal acting on the colour-nontrivial sector.  When
     * this is not one, there is no unique simple weak candidate.
     */
    public int distinguishedIdealCount() {
        boolean[] distinguished = new boolean[3];
        if (complexStructureIdealIndex >= 0) {
            distinguished[complexStructureIdealIndex] = true;
        }
        for (int index = 0; index < 3; index++) {
            if (actsOnColourTripletSector(index)) {
                distinguished[index] = true;
            }
        }
        int count = 0;
        for (boolean value : distinguished) {
            if (value) {
                count++;
            }
        }
        return count;
    }

    // ------------------------------------------------------------------ computation

    private static DAOModuleDecomposition compute() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        List<RationalMatrix> commutant = derivation.commutantBasis();
        List<RationalMatrix> metricSkew = derivation.metricSkewBasis();
        RationalMatrix metric = derivation.metric();
        List<RationalMatrix> idempotents = derivation.centralIdempotents();
        if (idempotents.size() != 2) {
            throw new IllegalStateException("expected two central idempotents");
        }
        RationalMatrix idempotentSinglet = idempotents.get(0);
        RationalMatrix idempotentTriplet = idempotents.get(1);

        List<RationalMatrix> kSinglet = independent(project(metricSkew, idempotentSinglet));
        List<RationalMatrix> kTriplet = independent(project(metricSkew, idempotentTriplet));
        if (kSinglet.size() != 6 || kTriplet.size() != 4) {
            throw new IllegalStateException("unexpected metric-skew factor dimensions");
        }

        List<RationalMatrix> su2A;
        List<RationalMatrix> su2B;
        List<RationalMatrix> centroid = centroid(kSinglet);
        if (centroid.size() != 2) {
            throw new IllegalStateException("the M4(R) centroid must be two-dimensional");
        }
        List<RationalMatrix> firstIdeal = null;
        List<RationalMatrix> secondIdeal = null;
        for (int parameter = 1; parameter <= 8 && firstIdeal == null; parameter++) {
            RationalMatrix separating = centroid.get(0);
            for (int index = 1; index < centroid.size(); index++) {
                separating = separating.add(centroid.get(index)
                        .scale(Rational.of((long) Math.pow(parameter, index))));
            }
            Polynomial minimal = separating.minimalPolynomial();
            List<Rational> roots = minimal.rationalRoots();
            if (roots.size() != 2) {
                continue;
            }
            Rational first = roots.get(0);
            Rational second = roots.get(1);
            RationalMatrix projector = separating
                    .add(RationalMatrix.identity(kSinglet.size()).scale(second.negate()))
                    .scale(Rational.ONE.divide(first.subtract(second)));
            if (!projector.multiply(projector).equals(projector)
                    || projector.isZero()
                    || projector.equals(RationalMatrix.identity(kSinglet.size()))) {
                continue;
            }
            RationalMatrix complement = RationalMatrix.identity(kSinglet.size()).subtract(projector);
            firstIdeal = imageBasis(projector, kSinglet);
            secondIdeal = imageBasis(complement, kSinglet);
            if (firstIdeal.size() != 3 || secondIdeal.size() != 3) {
                firstIdeal = null;
                secondIdeal = null;
            }
        }
        if (firstIdeal == null) {
            throw new IllegalStateException("could not split the M4(R) factor into two su(2) ideals");
        }
        su2A = standardizeSu2(firstIdeal);
        su2B = standardizeSu2(secondIdeal);

        List<RationalMatrix> centreBasis = centreBasisOf(metricSkew);
        if (centreBasis.size() != 1) {
            throw new IllegalStateException("k must have a one-dimensional centre");
        }
        RationalMatrix centreGenerator = centreBasis.get(0);

        List<RationalMatrix> derivedTriplet = independent(brackets(kTriplet));
        if (derivedTriplet.size() != 3) {
            throw new IllegalStateException("the M2(C) factor must contain a three-dimensional derived algebra");
        }
        List<RationalMatrix> su2C = standardizeSu2(derivedTriplet);

        RationalMatrix complexStructure = derivation.complexStructure();
        RationalMatrix complexStructureSingletPart = idempotentSinglet.multiply(complexStructure)
                .multiply(idempotentSinglet);
        RationalMatrix complexStructureTripletPart = idempotentTriplet.multiply(complexStructure)
                .multiply(idempotentTriplet);
        int complexStructureIdealIndex = -1;
        if (!complexStructureSingletPart.isZero()) {
            if (inSpan(su2A, complexStructureSingletPart)) {
                complexStructureIdealIndex = IDEAL_A;
            } else if (inSpan(su2B, complexStructureSingletPart)) {
                complexStructureIdealIndex = IDEAL_B;
            }
        }
        boolean tripletPartIsCentre = proportional(complexStructureTripletPart, centreGenerator);

        List<List<RationalMatrix>> ideals = Arrays.asList(su2A, su2B, su2C);
        RationalMatrix[] casimir = new RationalMatrix[3];
        List<List<Rational>> casimirEigenvalues = new ArrayList<List<Rational>>();
        boolean[] actsOnSinglet = new boolean[3];
        boolean[] actsOnTriplet = new boolean[3];
        for (int index = 0; index < 3; index++) {
            RationalMatrix value = zero();
            for (RationalMatrix generator : ideals.get(index)) {
                value = value.add(generator.multiply(generator));
            }
            casimir[index] = value;
            casimirEigenvalues.add(value.rationalEigenvalues());
            actsOnSinglet[index] = !value.multiply(idempotentSinglet).isZero();
            actsOnTriplet[index] = !value.multiply(idempotentTriplet).isZero();
        }

        List<Rational> colourCasimirEigenvalues =
                RestrictedColorStabilizer.model().casimir().rationalEigenvalues();

        int[] centralizerDimension = new int[3];
        int[] metricSkewCentralizerDimension = new int[3];
        List<List<RationalMatrix>> abelianCentralizer = new ArrayList<List<RationalMatrix>>();
        for (int index = 0; index < 3; index++) {
            List<RationalMatrix> centralizer = centralizerInCommutant(ideals.get(index), commutant,
                    derivation.productStructureConstants());
            centralizerDimension[index] = centralizer.size();
            List<RationalMatrix> metricSkewCentralizer = metricSkewPart(centralizer, metric);
            metricSkewCentralizerDimension[index] = metricSkewCentralizer.size();
            abelianCentralizer.add(centreBasisOf(metricSkewCentralizer));
        }

        return new DAOModuleDecomposition(commutant, metricSkew, metric,
                idempotentSinglet, idempotentTriplet, su2A, su2B, su2C, centreGenerator,
                complexStructure, complexStructureSingletPart, complexStructureTripletPart,
                complexStructureIdealIndex, tripletPartIsCentre, casimir, casimirEigenvalues,
                actsOnSinglet, actsOnTriplet, centralizerDimension, metricSkewCentralizerDimension,
                abelianCentralizer, colourCasimirEigenvalues);
    }

    // ------------------------------------------------------------------ linear algebra helpers

    private static List<RationalMatrix> project(List<RationalMatrix> elements, RationalMatrix idempotent) {
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (RationalMatrix element : elements) {
            result.add(idempotent.multiply(element).multiply(idempotent));
        }
        return result;
    }

    private static List<RationalMatrix> independent(List<RationalMatrix> matrices) {
        List<RationalMatrix> nonZero = new ArrayList<RationalMatrix>();
        for (RationalMatrix matrix : matrices) {
            if (!matrix.isZero()) {
                nonZero.add(matrix);
            }
        }
        if (nonZero.isEmpty()) {
            return nonZero;
        }
        List<Integer> pivots = flatten(nonZero).pivotColumns();
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (int pivot : pivots) {
            result.add(nonZero.get(pivot));
        }
        return result;
    }

    private static List<RationalMatrix> imageBasis(RationalMatrix projector, List<RationalMatrix> basis) {
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (RationalVector coordinates : projector.columnSpace()) {
            Rational[] coefficients = new Rational[basis.size()];
            for (int index = 0; index < basis.size(); index++) {
                coefficients[index] = coordinates.get(index);
            }
            result.add(combine(basis, coefficients));
        }
        return result;
    }

    private static List<RationalMatrix> brackets(List<RationalMatrix> basis) {
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (RationalMatrix left : basis) {
            for (RationalMatrix right : basis) {
                result.add(commutator(left, right));
            }
        }
        return result;
    }

    private static List<RationalMatrix> centroid(List<RationalMatrix> algebra) {
        int count = algebra.size();
        Rational[][][] constants = structureConstants(algebra);
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int x = 0; x < count; x++) {
            for (int b = 0; b < count; b++) {
                for (int c = 0; c < count; c++) {
                    Rational[] equation = new Rational[count * count];
                    Arrays.fill(equation, Rational.ZERO);
                    for (int u = 0; u < count; u++) {
                        equation[c * count + u] = equation[c * count + u].add(constants[x][b][u]);
                        equation[u * count + b] = equation[u * count + b].subtract(constants[x][u][c]);
                    }
                    rows.add(equation);
                }
            }
        }
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (RationalVector vector : new RationalMatrix(rows.toArray(new Rational[0][])).nullspace()) {
            Rational[][] entries = new Rational[count][count];
            for (int row = 0; row < count; row++) {
                for (int column = 0; column < count; column++) {
                    entries[row][column] = vector.get(row * count + column);
                }
            }
            result.add(new RationalMatrix(entries));
        }
        return result;
    }

    private static List<RationalMatrix> centreBasisOf(List<RationalMatrix> algebra) {
        int count = algebra.size();
        Rational[][][] constants = structureConstants(algebra);
        Rational[][] rows = new Rational[count * count][count];
        for (int b = 0; b < count; b++) {
            for (int c = 0; c < count; c++) {
                Rational[] row = new Rational[count];
                for (int a = 0; a < count; a++) {
                    row[a] = constants[a][b][c];
                }
                rows[b * count + c] = row;
            }
        }
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (RationalVector vector : new RationalMatrix(rows).nullspace()) {
            Rational[] coefficients = new Rational[count];
            for (int index = 0; index < count; index++) {
                coefficients[index] = vector.get(index);
            }
            result.add(combine(algebra, coefficients));
        }
        return result;
    }

    private static Rational[][][] structureConstants(List<RationalMatrix> basis) {
        int count = basis.size();
        RationalMatrix span = flatten(basis);
        RationalMatrix leftInverse = span.transpose().multiply(span).inverse()
                .multiply(span.transpose());
        Rational[][][] result = new Rational[count][count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                RationalVector coefficients = leftInverse.multiply(
                        new RationalVector(flatten(commutator(basis.get(a), basis.get(b)))));
                for (int c = 0; c < count; c++) {
                    result[a][b][c] = coefficients.get(c);
                }
            }
        }
        return result;
    }

    /**
     * Centraliser of the ideal inside the associative commutant {@code C}.  Writing
     * {@code C = span(C_a)} and {@code s = sum_j s_j C_j}, the condition {@code [X,s] = 0}
     * for {@code X = sum_a x_a C_a} is
     * {@code sum_a x_a (c_{aj}^c - c_{ja}^c) = 0} for every output index {@code c}.
     */
    private static List<RationalMatrix> centralizerInCommutant(List<RationalMatrix> ideal,
                                                               List<RationalMatrix> commutant,
                                                               Rational[][][] product) {
        int count = commutant.size();
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (RationalMatrix generator : ideal) {
            RationalVector coordinates = coordinates(commutant, generator);
            for (int c = 0; c < count; c++) {
                Rational[] equation = new Rational[count];
                Arrays.fill(equation, Rational.ZERO);
                for (int a = 0; a < count; a++) {
                    Rational sum = Rational.ZERO;
                    for (int j = 0; j < count; j++) {
                        sum = sum.add(coordinates.get(j)
                                .multiply(product[a][j][c].subtract(product[j][a][c])));
                    }
                    equation[a] = sum;
                }
                rows.add(equation);
            }
        }
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (RationalVector vector : new RationalMatrix(rows.toArray(new Rational[0][])).nullspace()) {
            Rational[] coefficients = new Rational[count];
            for (int index = 0; index < count; index++) {
                coefficients[index] = vector.get(index);
            }
            result.add(combine(commutant, coefficients));
        }
        return result;
    }

    private static List<RationalMatrix> metricSkewPart(List<RationalMatrix> basis,
                                                       RationalMatrix metric) {
        int count = basis.size();
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (int row = 0; row < DIM; row++) {
            for (int column = 0; column < DIM; column++) {
                Rational[] equation = new Rational[count];
                Arrays.fill(equation, Rational.ZERO);
                for (int index = 0; index < count; index++) {
                    Rational sum = Rational.ZERO;
                    RationalMatrix element = basis.get(index);
                    for (int k = 0; k < DIM; k++) {
                        sum = sum.add(element.get(k, row).multiply(metric.get(k, column)));
                        sum = sum.add(metric.get(row, k).multiply(element.get(k, column)));
                    }
                    equation[index] = sum;
                }
                rows.add(equation);
            }
        }
        List<RationalMatrix> result = new ArrayList<RationalMatrix>();
        for (RationalVector vector : new RationalMatrix(rows.toArray(new Rational[0][])).nullspace()) {
            Rational[] coefficients = new Rational[count];
            for (int index = 0; index < count; index++) {
                coefficients[index] = vector.get(index);
            }
            result.add(combine(basis, coefficients));
        }
        return result;
    }

    private static List<RationalMatrix> standardizeSu2(List<RationalMatrix> raw) {
        if (raw.size() != 3) {
            throw new IllegalStateException("an su(2) ideal must have three generators");
        }
        int[][] permutations = {{0, 1, 2}, {0, 2, 1}, {1, 0, 2},
                {1, 2, 0}, {2, 0, 1}, {2, 1, 0}};
        Rational[] factors = {Rational.ONE, Rational.ONE.negate(),
                Rational.of(2), Rational.of(-2), Rational.of(1, 2), Rational.of(-1, 2),
                Rational.of(3), Rational.of(1, 3), Rational.of(4), Rational.of(1, 4)};
        for (int[] permutation : permutations) {
            for (Rational first : factors) {
                for (Rational second : factors) {
                    for (Rational third : factors) {
                        RationalMatrix a = raw.get(permutation[0]).scale(first);
                        RationalMatrix b = raw.get(permutation[1]).scale(second);
                        RationalMatrix c = raw.get(permutation[2]).scale(third);
                        if (isStandardSu2(a, b, c)) {
                            return Collections.unmodifiableList(Arrays.asList(a, b, c));
                        }
                    }
                }
            }
        }
        throw new IllegalStateException("could not normalise an su(2) ideal to [X,Y]=Z");
    }

    private static boolean isStandardSu2(RationalMatrix a, RationalMatrix b, RationalMatrix c) {
        return commutator(a, b).equals(c)
                && commutator(a, c).equals(b.scale(Rational.ONE.negate()))
                && commutator(b, c).equals(a)
                && spanRank(Arrays.asList(a, b, c)) == 3;
    }

    // ------------------------------------------------------------------ small helpers

    private static RationalVector coordinates(List<RationalMatrix> basis, RationalMatrix matrix) {
        RationalMatrix span = flatten(basis);
        return span.transpose().multiply(span).inverse().multiply(span.transpose())
                .multiply(new RationalVector(flatten(matrix)));
    }

    private static boolean proportional(RationalMatrix left, RationalMatrix right) {
        if (left.isZero() || right.isZero()) {
            return left.isZero() && right.isZero();
        }
        RationalMatrix span = flatten(Arrays.asList(left, right));
        return span.rank() == 1;
    }

    private static RationalMatrix combine(List<RationalMatrix> basis, Rational[] coefficients) {
        RationalMatrix result = zero();
        for (int index = 0; index < basis.size(); index++) {
            if (coefficients[index].signum() != 0) {
                result = result.add(basis.get(index).scale(coefficients[index]));
            }
        }
        return result;
    }

    private static RationalMatrix commutator(RationalMatrix left, RationalMatrix right) {
        return left.multiply(right).add(right.multiply(left).scale(Rational.ONE.negate()));
    }

    private static RationalMatrix zero() {
        Rational[][] entries = new Rational[DIM][DIM];
        for (int row = 0; row < DIM; row++) {
            Arrays.fill(entries[row], Rational.ZERO);
        }
        return new RationalMatrix(entries);
    }

    private static Rational[] flatten(RationalMatrix matrix) {
        Rational[] values = new Rational[DIM * DIM];
        for (int row = 0; row < DIM; row++) {
            for (int column = 0; column < DIM; column++) {
                values[row * DIM + column] = matrix.get(row, column);
            }
        }
        return values;
    }

    private static RationalMatrix flatten(List<RationalMatrix> matrices) {
        Rational[][] rows = new Rational[DIM * DIM][matrices.size()];
        for (int index = 0; index < matrices.size(); index++) {
            RationalMatrix matrix = matrices.get(index);
            for (int row = 0; row < DIM; row++) {
                for (int column = 0; column < DIM; column++) {
                    rows[row * DIM + column][index] = matrix.get(row, column);
                }
            }
        }
        return new RationalMatrix(rows);
    }

    private static int spanRank(List<RationalMatrix> matrices) {
        if (matrices.isEmpty()) {
            return 0;
        }
        return flatten(matrices).rank();
    }

    private static boolean inSpan(List<RationalMatrix> basis, RationalMatrix matrix) {
        int rank = spanRank(basis);
        List<RationalMatrix> combined = new ArrayList<RationalMatrix>(basis);
        combined.add(matrix);
        return spanRank(combined) == rank;
    }
}
