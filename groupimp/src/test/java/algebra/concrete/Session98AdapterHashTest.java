package algebra.concrete;

import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.AvalancheResult;
import mathematics.topology.CertifiedResult;
import mathematics.topology.StructuralResults.CascadeResult;
import org.junit.Test;

import java.util.Collections;

import static org.junit.Assert.*;

/**
 * Session 98 (T7790, T7885): fold-avalanche stays byte-identical to S97-FINAL (SHA-256 of its JSON, recorded from the S97 build at dce43eb2), and fold-cascade-recurrence with a FIXTURE of
 * constant (f, gamma), SHORTEST_EXTENT selection and immediate re-trigger reproduces fold-avalanche's chi sequence and event count exactly.
 */
public class Session98AdapterHashTest {
    static final String AVALANCHE_S97_SHA256 = "b9518643686e3e941bca2d0ccce87d59f87ef455b278a0d54983ae42f9aa652d";
    static Rational q(long a, long b) { return Rational.of(a, b); }
    @SuppressWarnings("unchecked") static <T> T run(ConcreteMathematics m, String op, Rational... x) { return (T) m.flow(m.finiteVectors, Collections.singletonList(new RationalVector(x))).performAlgebraTransfer("CCDRFinitePath." + op).collectAlgebraItems().get(0).getResult(); }

    @Test public void foldAvalancheIsByteIdenticalAndCascadeFixtureReproducesIt() {
        ConcreteMathematics m = new ConcreteMathematics(); Rational one = Rational.ONE, z = Rational.ZERO;
        AvalancheResult a = run(m, "fold-avalanche", q(7, 1), q(1, 1), q(2, 1), q(3, 1), q(5, 1), q(7, 1), q(11, 1), q(3, 1), q(1, 10), q(1, 2));
        assertEquals(AVALANCHE_S97_SHA256, CertifiedResult.sha256(a.json()));
        CascadeResult c = run(m, "fold-cascade-recurrence", q(7, 1), q(1, 1), q(2, 1), q(3, 1), q(5, 1), q(7, 1), q(11, 1), z, z, z, z, one, q(3, 1), q(1, 10), q(1, 10), q(1, 10), q(1, 2), q(1, 2), q(1, 2));
        assertTrue(c.valid()); assertArrayEquals(a.chi, c.rats("chi")); assertEquals(a.qEff, c.i("events")); assertEquals("FIXTURE", c.provenance().name());
    }
}
