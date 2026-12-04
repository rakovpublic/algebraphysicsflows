package mathematics.numbers.bridges;

import algebra.concrete.ConcreteMathematics;
import algebra.concrete.RationalDixonZ2Algebra;
import mathematics.numbers.CCDRChiralFold;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalCyclotomic;
import mathematics.numbers.RationalTwistedHahnSeries;
import mathematics.topology.FiniteCausalTriangulation;
import org.junit.Test;

import java.math.BigInteger;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

/**
 * Tests for the CDT to Two-Tier toy bridge.
 *
 * <p>The tests establish that the bridge depends on triangulation-specific data
 * (the spatial-volume profile) and not only on the vertex count or the induced
 * causal order.  They do not claim that the bridge derives Standard Model
 * structure.</p>
 */
public final class CdtTwoTierDerivationTest {

    private static final ConcreteMathematics MATH = new ConcreteMathematics();
    private static final BigInteger FOUR = BigInteger.valueOf(4);

    private static CdtTwoTierDerivation derivation() {
        RationalTwistedHahnSeries target = RationalTwistedHahnSeries.fromRational(Rational.ONE);
        RationalDixonZ2Algebra dixon = MATH.dixonZ2;
        CCDRChiralFold fold = new CCDRChiralFold(1, 1, 1, 1);
        return new CdtTwoTierDerivation(target, dixon, fold);
    }

    @Test
    public void equalSizeTriangulationsWithDifferentVolumeProfilesHaveDifferentSignatures() {
        FiniteCausalTriangulation narrow = FiniteCausalTriangulation.fromLayers(new int[]{2, 4});
        FiniteCausalTriangulation wide = FiniteCausalTriangulation.fromLayers(new int[]{3, 3});

        // Same number of vertices, triangles and edges; only the volume profile differs.
        assertEquals(narrow.vertexCount(), wide.vertexCount());
        assertEquals(narrow.triangleCount(), wide.triangleCount());
        assertEquals(narrow.edgeCount(), wide.edgeCount());
        assertNotEquals(java.util.Arrays.toString(narrow.volumeProfile()),
                java.util.Arrays.toString(wide.volumeProfile()));

        assertNotEquals("the signature must see the spatial-volume profile",
                CdtTwoTierDerivation.signature(narrow), CdtTwoTierDerivation.signature(wide));
    }

    @Test
    public void identicalTriangulationsGiveIdenticalSignaturesAndImages() {
        FiniteCausalTriangulation first = FiniteCausalTriangulation.fromLayers(new int[]{3, 3, 3});
        FiniteCausalTriangulation second = FiniteCausalTriangulation.fromLayers(new int[]{3, 3, 3});
        assertEquals(CdtTwoTierDerivation.signature(first), CdtTwoTierDerivation.signature(second));

        CdtTwoTierDerivation derivation = derivation();
        assertEquals(derivation.deriveFromTriangulation(first, RationalCyclotomic.one(4)).toString(),
                derivation.deriveFromTriangulation(second, RationalCyclotomic.one(4)).toString());
    }

    @Test
    public void distinctSignatureClassesReachDistinctToyImages() {
        FiniteCausalTriangulation narrow = FiniteCausalTriangulation.fromLayers(new int[]{2, 4});
        FiniteCausalTriangulation wide = FiniteCausalTriangulation.fromLayers(new int[]{3, 3});

        assertNotEquals("the two profiles must occupy different toy classes",
                CdtTwoTierDerivation.signature(narrow).mod(FOUR),
                CdtTwoTierDerivation.signature(wide).mod(FOUR));

        CdtTwoTierDerivation derivation = derivation();
        assertNotEquals(derivation.deriveFromTriangulation(narrow, RationalCyclotomic.one(4)).toString(),
                derivation.deriveFromTriangulation(wide, RationalCyclotomic.one(4)).toString());
    }

    @Test
    public void derivationReturnsARepresentedHmnElement() {
        FiniteCausalTriangulation triangulation = FiniteCausalTriangulation.fromLayers(new int[]{2, 2, 2});
        RationalTwistedHahnSeries image = derivation().deriveFromTriangulation(
                triangulation, RationalCyclotomic.one(4));
        assertNotNull(image);
    }
}
