package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Exact structure of the colour-module commutant and its metric-skew Lie algebra.
 *
 * <p>The associative algebra {@code C} is verified to be closed, unital and semisimple;
 * its centre is three-dimensional with two primitive central idempotents of ranks 4 and
 * 12, giving the exact decomposition {@code M4(R) (+) M2(C)}.  The metric-skew algebra
 * {@code k} is verified to be a closed Lie algebra with one-dimensional centre, a
 * nine-dimensional derived algebra, a negative-semidefinite Killing form of rank 9, and
 * explicit compact {@code su(2)} subalgebras.  The compact {@code su(2)} is classified
 * as a derived module symmetry, not as the supplied physical weak group.</p>
 */
public final class DAOCommutantStructureTest {

    @Test
    public void associativeCommutantIsClosedUnitalAndSemisimple() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        List<RationalMatrix> commutant = derivation.commutantBasis();

        assertTrue("the implementation reports closure", derivation.commutantClosedUnderProduct());
        for (RationalMatrix left : commutant) {
            for (RationalMatrix right : commutant) {
                assertTrue("product must stay in C",
                        inSpan(commutant, left.multiply(right)));
            }
        }
        assertTrue("the identity belongs to C",
                inSpan(commutant, RationalMatrix.identity(16)));
        assertEquals("the trace form on C is nondegenerate", 24, derivation.traceFormRank());
        assertTrue("a nondegenerate trace form makes C semisimple", derivation.semisimple());
    }

    @Test
    public void associativeCentreHasThreeDimensionsAndTwoPrimitiveCentralIdempotents() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        assertEquals("centre dimension", 3, derivation.associativeCentreDimension());

        List<RationalMatrix> idempotents = derivation.centralIdempotents();
        assertEquals("two primitive central idempotents", 2, idempotents.size());
        assertArrayEquals("factor ranks", new int[]{4, 12},
                derivation.centralIdempotentRanks());
        assertArrayEquals("simple factor dimensions", new int[]{16, 8},
                derivation.simpleFactorDimensions());
        assertArrayEquals("simple factor centre dimensions", new int[]{1, 2},
                derivation.simpleFactorCentreDimensions());
        assertEquals("M4(R) (+) M2(C)", "M4(R) (+) M2(C)",
                derivation.associativeDecomposition());

        RationalMatrix first = idempotents.get(0);
        RationalMatrix second = idempotents.get(1);
        assertEquals("e1 + e2 = I", RationalMatrix.identity(16), first.add(second));
        assertTrue("e1 e2 = 0", first.multiply(second).isZero());
        for (RationalMatrix idempotent : idempotents) {
            assertEquals("e^2 = e", idempotent, idempotent.multiply(idempotent));
            for (RationalMatrix element : derivation.commutantBasis()) {
                assertEquals("e is central", idempotent.multiply(element),
                        element.multiply(idempotent));
            }
        }
    }

    @Test
    public void metricSkewAlgebraIsClosedAndSatisfiesJacobi() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        List<RationalMatrix> algebra = derivation.metricSkewBasis();

        assertTrue("the implementation reports closure", derivation.metricSkewClosedUnderBracket());
        for (RationalMatrix left : algebra) {
            for (RationalMatrix right : algebra) {
                assertTrue("bracket must stay in k",
                        inSpan(algebra, commutator(left, right)));
            }
        }
        Rational[][][] constants = derivation.structureConstants();
        assertTrue("structure constants are antisymmetric", derivation.bracketAntisymmetric());
        assertTrue("Jacobi identity holds", derivation.jacobi());

        // Recompute the Jacobi identity directly from the basis, independently of the flag.
        for (RationalMatrix a : algebra) {
            for (RationalMatrix b : algebra) {
                for (RationalMatrix c : algebra) {
                    RationalMatrix sum = commutator(commutator(a, b), c)
                            .add(commutator(commutator(b, c), a))
                            .add(commutator(commutator(c, a), b));
                    assertTrue("direct Jacobi identity", sum.isZero());
                }
            }
        }
        assertNotNull(constants);
    }

    @Test
    public void metricSkewAlgebraHasOneDimensionalCentreAndNineDimensionalDerivedAlgebra() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        assertEquals("Lie centre dimension", 1, derivation.lieCentreDimension());
        assertEquals("derived algebra dimension", 9, derivation.derivedDimension());

        Rational[][][] constants = derivation.structureConstants();
        int count = constants.length;

        // Correct Lie-centre system: X = sum_a x_a e_a is central iff
        // [X,e_b] = sum_a x_a c_{ab}^c e_c = 0 for all b,c.  The variable is a.
        Rational[][] centre = new Rational[count * count][count];
        for (int b = 0; b < count; b++) {
            for (int c = 0; c < count; c++) {
                for (int a = 0; a < count; a++) {
                    centre[b * count + c][a] = constants[a][b][c];
                }
            }
        }
        List<RationalVector> centreBasis = new RationalMatrix(centre).nullspace();
        assertEquals("recomputed centre dimension", 1, centreBasis.size());

        // The derived algebra is the span of all brackets, i.e. the column space of
        // the matrix with rows (a,b) and columns c, entries c_{ab}^c.
        Rational[][] derived = new Rational[count * count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                for (int c = 0; c < count; c++) {
                    derived[a * count + b][c] = constants[a][b][c];
                }
            }
        }
        assertEquals("recomputed derived dimension", 9,
                new RationalMatrix(derived).rank());

        // Directly verify the centre element: combine the nullspace vector with the
        // k basis and check that it commutes with every basis element.
        List<RationalMatrix> algebra = derivation.metricSkewBasis();
        RationalVector coefficients = centreBasis.get(0);
        RationalMatrix central = zero();
        for (int index = 0; index < count; index++) {
            if (coefficients.get(index).signum() != 0) {
                central = central.add(algebra.get(index).scale(coefficients.get(index)));
            }
        }
        assertFalse("the centre element is nonzero", central.isZero());
        assertEquals("the centre element has rank 12", 12, central.rank());
        for (int index = 0; index < count; index++) {
            assertTrue("centre element commutes with k[" + index + "]",
                    commutator(central, algebra.get(index)).isZero());
        }
    }

    @Test
    public void derivedLieAlgebraIsThreeCompactSu2FactorsPlusAOneDimensionalCentre() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        // The label is a consequence of the exact invariants (dimension 10, centre 1,
        // derived dimension 9, negative-semidefinite Killing form, explicit compact su(2))
        // together with the standard dimension classification of compact simple algebras:
        // no compact simple algebra has dimension 9, and 9 = 3 + 3 + 3.
        assertEquals("su(2) (+) su(2) (+) su(2) (+) u(1)",
                "su(2) (+) su(2) (+) su(2) (+) u(1)",
                derivation.lieAlgebraDecomposition());
        assertEquals(10, derivation.metricSkewDimension());
        assertEquals(1, derivation.lieCentreDimension());
        assertEquals(9, derivation.derivedDimension());
        assertTrue(derivation.hasCompactSu2());
    }

    @Test
    public void killingFormIsNegativeSemidefiniteWithNineDimensionalImage() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        RationalMatrix killing = derivation.killingForm();
        assertEquals("the Killing form is symmetric", killing, killing.transpose());
        assertEquals("Killing rank", 9, killing.rank());
        assertTrue("Killing form is negative semidefinite",
                derivation.killingNegativeSemidefinite());
        assertTrue("recomputed negative semidefiniteness", negativeSemidefinite(killing));

        Rational[][][] constants = derivation.structureConstants();
        int count = constants.length;
        Rational[][] recomputed = new Rational[count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                Rational sum = Rational.ZERO;
                for (int c = 0; c < count; c++) {
                    for (int d = 0; d < count; d++) {
                        sum = sum.add(constants[a][c][d].multiply(constants[b][d][c]));
                    }
                }
                recomputed[a][b] = sum;
            }
        }
        assertEquals("Killing form recomputed from structure constants",
                killing, new RationalMatrix(recomputed));
    }

    @Test
    public void metricSkewAlgebraContainsExactCompactSu2Subalgebras() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        assertTrue("a compact su(2) is present", derivation.hasCompactSu2());
        List<int[]> triples = derivation.compactSu2Triples();
        assertFalse("the search returns at least one triple", triples.isEmpty());

        List<RationalMatrix> algebra = derivation.metricSkewBasis();
        for (int[] triple : triples) {
            List<RationalMatrix> subalgebra = Arrays.asList(
                    algebra.get(triple[0]), algebra.get(triple[1]), algebra.get(triple[2]));
            assertEquals("the triple is independent", 3, spanRank(subalgebra));
            Rational[][][] constants = structureConstants(subalgebra);
            for (int a = 0; a < 3; a++) {
                for (int b = 0; b < 3; b++) {
                    RationalMatrix reconstructed = zero();
                    for (int c = 0; c < 3; c++) {
                        reconstructed = reconstructed.add(
                                subalgebra.get(c).scale(constants[a][b][c]));
                    }
                    assertEquals("the triple is closed", commutator(
                            subalgebra.get(a), subalgebra.get(b)), reconstructed);
                }
            }
            assertEquals("three-dimensional derived algebra", 3,
                    derivedDimension(constants));
            assertTrue("the subalgebra is compact",
                    negativeDefinite(killing(constants)));
        }

        int[] first = triples.get(0);
        RationalMatrix a = algebra.get(first[0]);
        RationalMatrix b = algebra.get(first[1]);
        RationalMatrix c = algebra.get(first[2]);
        assertEquals("first triple is normalized as [a,b]=c", c, commutator(a, b));
        assertEquals("first triple is normalized as [b,c]=a", a, commutator(b, c));
        assertEquals("first triple is normalized as [c,a]=b", b, commutator(c, a));
    }

    @Test
    public void compactModuleSymmetryIsDerivedAndDistinctFromTheSuppliedWeakGroup() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        assertEquals(DAOCommutantDerivation.Classification.DERIVED_MODULE_SYMMETRY,
                derivation.classification());

        WittGaugeAction gauge = WittGaugeAction.model();
        assertFalse("supplied weakSwap is not in k",
                inSpan(derivation.metricSkewBasis(), gauge.weakSwap()));
        assertFalse("supplied isospin is not in k",
                inSpan(derivation.metricSkewBasis(), gauge.isospin()));
        assertFalse("supplied weak third generator is not in k",
                inSpan(derivation.metricSkewBasis(), gauge.weakThirdGenerator()));
    }

    // ------------------------------------------------------------------ helpers

    private static RationalMatrix commutator(RationalMatrix left, RationalMatrix right) {
        return left.multiply(right).add(right.multiply(left).scale(Rational.ONE.negate()));
    }

    private static Rational[][][] structureConstants(List<RationalMatrix> basis) {
        int count = basis.size();
        RationalMatrix span = flatten(basis);
        RationalMatrix leftInverse = span.transpose().multiply(span).inverse()
                .multiply(span.transpose());
        Rational[][][] constants = new Rational[count][count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                RationalVector coefficients = leftInverse.multiply(
                        new RationalVector(flatten(commutator(basis.get(a), basis.get(b)))));
                for (int c = 0; c < count; c++) {
                    constants[a][b][c] = coefficients.get(c);
                }
            }
        }
        return constants;
    }

    private static RationalMatrix killing(Rational[][][] constants) {
        int count = constants.length;
        Rational[][] form = new Rational[count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                Rational sum = Rational.ZERO;
                for (int c = 0; c < count; c++) {
                    for (int d = 0; d < count; d++) {
                        sum = sum.add(constants[a][c][d].multiply(constants[b][d][c]));
                    }
                }
                form[a][b] = sum;
            }
        }
        return new RationalMatrix(form);
    }

    private static int derivedDimension(Rational[][][] constants) {
        int count = constants.length;
        Rational[][] rows = new Rational[count * count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                for (int c = 0; c < count; c++) {
                    rows[a * count + b][c] = constants[a][b][c];
                }
            }
        }
        return new RationalMatrix(rows).rank();
    }

    private static boolean negativeDefinite(RationalMatrix form) {
        int size = form.rows();
        for (int order = 1; order <= size; order++) {
            Rational[][] block = new Rational[order][order];
            for (int row = 0; row < order; row++) {
                for (int column = 0; column < order; column++) {
                    block[row][column] = form.get(row, column);
                }
            }
            int expected = (order % 2 == 0) ? 1 : -1;
            if (new RationalMatrix(block).determinant().signum() != expected) {
                return false;
            }
        }
        return true;
    }

    private static boolean negativeSemidefinite(RationalMatrix form) {
        int size = form.rows();
        for (int mask = 1; mask < (1 << size); mask++) {
            int count = Integer.bitCount(mask);
            Rational[][] block = new Rational[count][count];
            int row = 0;
            for (int i = 0; i < size; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                int column = 0;
                for (int j = 0; j < size; j++) {
                    if ((mask & (1 << j)) != 0) {
                        block[row][column] = form.get(i, j).negate();
                        column++;
                    }
                }
                row++;
            }
            if (new RationalMatrix(block).determinant().signum() < 0) {
                return false;
            }
        }
        return true;
    }

    private static RationalMatrix zero() {
        Rational[][] entries = new Rational[16][16];
        for (int row = 0; row < 16; row++) {
            Arrays.fill(entries[row], Rational.ZERO);
        }
        return new RationalMatrix(entries);
    }

    private static Rational[] flatten(RationalMatrix matrix) {
        Rational[] values = new Rational[256];
        for (int row = 0; row < 16; row++) {
            for (int column = 0; column < 16; column++) {
                values[row * 16 + column] = matrix.get(row, column);
            }
        }
        return values;
    }

    private static RationalMatrix flatten(List<RationalMatrix> matrices) {
        Rational[][] rows = new Rational[256][matrices.size()];
        for (int index = 0; index < matrices.size(); index++) {
            RationalMatrix matrix = matrices.get(index);
            for (int row = 0; row < 16; row++) {
                for (int column = 0; column < 16; column++) {
                    rows[row * 16 + column][index] = matrix.get(row, column);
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
        List<RationalMatrix> combined = new ArrayList<RationalMatrix>(basis);
        combined.add(matrix);
        return spanRank(combined) == spanRank(basis);
    }
}
