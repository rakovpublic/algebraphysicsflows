package operations;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalDixonZ2;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

/**
 * Exact finite-case audit of the registered commutator on the 64-coordinate
 * Dixon crossed product. The algebra is nonassociative, so neither Lie closure
 * nor the Jacobi identity may be assumed; both are computed from the exact
 * multiplication table.
 *
 * <p>Established here (exact rational arithmetic, finite basis):
 * the commutators of the 64 basis elements span a 63-dimensional subspace of
 * the 128-dimensional real coordinate space, that subspace is closed under the
 * commutator, and the commutator nevertheless violates the Jacobi identity.
 * Consequently the raw commutator is a closed bilinear bracket but not a Lie
 * algebra, and it cannot be reported as a derived gauge Lie algebra.</p>
 */
public final class DixonCommutatorClosureTest {

    /** All 64 crossed-product basis elements: 32 even-block and 32 odd-block. */
    private static List<RationalDixonZ2> algebraBasis() {
        List<RationalDixonZ2> result = new ArrayList<RationalDixonZ2>();
        for (int q = 0; q < 4; q++) {
            for (int o = 0; o < 8; o++) {
                RationalDixonZ2 even = RationalDixonZ2.basis(q, o);
                result.add(even);
                result.add(RationalDixonZ2.U.multiply(even));
            }
        }
        assertEquals(64, result.size());
        return Collections.unmodifiableList(result);
    }

    private static Rational[] flatten(RationalDixonZ2 value) {
        RationalVector vector = value.toVector();
        Rational[] entries = new Rational[vector.dimension()];
        for (int i = 0; i < entries.length; i++) entries[i] = vector.get(i);
        return entries;
    }

    private static RationalDixonZ2 fromFlat(Rational[] entries) {
        return RationalDixonZ2.fromVector(new RationalVector(entries));
    }

    private static RationalMatrix rows(List<Rational[]> vectors) {
        Rational[][] entries = new Rational[vectors.size()][];
        for (int i = 0; i < vectors.size(); i++) entries[i] = vectors.get(i);
        return new RationalMatrix(entries);
    }

    @Test
    public void commutatorIsBilinearlyDefinedAndAntisymmetricOnEveryBasisPair() {
        List<RationalDixonZ2> basis = algebraBasis();
        for (int i = 0; i < basis.size(); i++) {
            for (int j = 0; j < basis.size(); j++) {
                RationalDixonZ2 a = basis.get(i);
                RationalDixonZ2 b = basis.get(j);
                assertEquals("registered bracket must equal ab-ba",
                        a.multiply(b).subtract(b.multiply(a)), a.commutator(b));
                assertEquals("bracket must be antisymmetric",
                        a.commutator(b), b.commutator(a).negate());
                assertEquals("bracket vanishes on equal arguments",
                        RationalDixonZ2.ZERO, a.commutator(a));
            }
        }
    }

    @Test
    public void exactCommutatorSpanIsClosedButJacobiFails() {
        List<RationalDixonZ2> basis = algebraBasis();
        List<Rational[]> brackets = new ArrayList<Rational[]>();
        for (int i = 0; i < basis.size(); i++) {
            for (int j = i + 1; j < basis.size(); j++) {
                brackets.add(flatten(basis.get(i).commutator(basis.get(j))));
            }
        }

        // One exact row reduction gives the Q-span of all brackets.
        List<RationalVector> spanRows = rows(brackets).rowSpace();
        int spanDimension = spanRows.size();
        assertEquals("commutator span of the 64-basis has the computed dimension",
                63, spanDimension);

        // Exact orthogonal projector onto the span, built without floating point.
        Rational[][] columns = new Rational[128][spanDimension];
        for (int c = 0; c < spanDimension; c++) {
            RationalVector column = spanRows.get(c);
            for (int r = 0; r < 128; r++) columns[r][c] = column.get(r);
        }
        RationalMatrix span = new RationalMatrix(columns);
        RationalMatrix gram = span.transpose().multiply(span);
        RationalMatrix projector = span.multiply(gram.inverse()).multiply(span.transpose());

        List<RationalDixonZ2> spanElements = new ArrayList<RationalDixonZ2>();
        for (RationalVector row : spanRows) {
            Rational[] entries = new Rational[128];
            for (int i = 0; i < 128; i++) entries[i] = row.get(i);
            spanElements.add(fromFlat(entries));
        }

        boolean closed = true;
        for (int i = 0; i < spanElements.size() && closed; i++) {
            for (int j = i + 1; j < spanElements.size(); j++) {
                RationalVector bracket = spanElements.get(i).commutator(spanElements.get(j)).toVector();
                if (!projector.multiply(bracket).equals(bracket)) {
                    closed = false;
                    break;
                }
            }
        }
        assertEquals("the computed commutator span is closed under the commutator", true, closed);

        // Locate one exact Jacobi witness; a single failure falsifies the identity.
        RationalDixonZ2 jacobiWitness = null;
        for (int i = 0; i < spanElements.size() && jacobiWitness == null; i++) {
            for (int j = i + 1; j < spanElements.size() && jacobiWitness == null; j++) {
                for (int k = j + 1; k < spanElements.size(); k++) {
                    RationalDixonZ2 a = spanElements.get(i);
                    RationalDixonZ2 b = spanElements.get(j);
                    RationalDixonZ2 c = spanElements.get(k);
                    RationalDixonZ2 sum = a.commutator(b).commutator(c)
                            .add(b.commutator(c).commutator(a))
                            .add(c.commutator(a).commutator(b));
                    if (!sum.isZero()) {
                        jacobiWitness = sum;
                        System.out.println("DIXON_JACOBI_WITNESS_INDICES=" + i + "," + j + "," + k);
                        break;
                    }
                }
            }
        }
        assertNotNull("a nonzero Jacobi sum must be exhibited", jacobiWitness);
        assertFalse("the exhibited Jacobi sum must be nonzero", jacobiWitness.isZero());
    }
}
