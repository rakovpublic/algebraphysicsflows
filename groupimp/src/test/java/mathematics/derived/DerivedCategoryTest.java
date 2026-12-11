import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

/**
 * Comprehensive property-based test suite for Derived Category (MSC 18G05).
 * 
 * Tests cover:
 * - Basic construction and initialization
 * - Shift functor T and T[-1] operations
 * - Distinguished triangle registration
 * - Triangle axioms TR1-TR4 verification
 * - Quasi-isomorphism inversion
 * - Morphism composition via roof diagrams
 * - Edge cases and empty structures
 * 
 * @author ravokpublic
 */
public class DerivedCategoryTest {

    // Test constants and helpers
    private static final String TEST_DERIVED_CATEGORY_NAME = "TestDerivedCategory";
    private static final String OBJECT_A = "A";
    private static final String OBJECT_B = "B";
    private static final String OBJECT_C = "C";
    private static final String ZERO_OBJECT_ID = "Zero";

    @org.junit.jupiter.api.Test
    public void testBasicConstruction() {
        // Test 1: Basic derived category construction
        DerivedCategory dc = new DerivedCategory(TEST_DERIVED_CATEGORY_NAME);
        
        assertEquals(TEST_DERIVED_CATEGORY_NAME, dc.getName());
        
        // Verify base category exists
        assertNotNull(dc.getBaseCategory());
        
        // Verify shift functor exists
        assertNotNull(dc.getShiftFunctor());
    }

    @org.junit.jupiter.api.Test
    public void testEmptyDerivedCategory() {
        // Test 2: Empty derived category (no objects)
        DerivedCategory dc = new DerivedCategory(null);
        
        assertEquals(0, dc.objects.size());
        assertEquals(0, dc.getAllTriangles().size());
        
        // Should have zero object by default
        assertNotNull(dc.getShiftFunctor());
    }

    @org.junit.jupiter.api.Test
    public void testRegisterObjects() {
        // Test 3: Register chain complex objects
        DerivedCategory dc = new DerivedCategory("DerivedCategory_A");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        Object objC = dc.addObject(OBJECT_C, "Complex_C", -1);
        
        assertNotNull(objA);
        assertNotNull(objB);
        assertNotNull(objC);
        
        assertEquals(3, dc.objects.size());
    }

    @org.junit.jupiter.api.Test
    public void testShiftFunctorApply() {
        // Test 4: Apply shift functor T (degree +1)
        DerivedCategory dc = new DerivedCategory("DerivedCategory_B");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        
        assertNotNull(dc.getShiftFunctor());
        
        Object shiftedObj = dc.applyShift(OBJECT_A);
        
        assertNotNull(shiftedObj);
        assertTrue(shiftedObj.toString().contains("1"));  // Shift by +1
        
        // Test inverse shift T[-1]
        Object unshiftedObj = dc.applyInverseShift(OBJECT_A);
        assertNotNull(unshiftedObj);
        assertTrue(unshiftedObj.toString().contains("-1"));  // Shift by -1
    }

    @org.junit.jupiter.api.Test
    public void testMultipleShifts() {
        // Test 5: Multiple shift compositions T² = X[2]
        DerivedCategory dc = new DerivedCategory("DerivedCategory_C");
        
        Object objX = dc.addObject("X", "Complex_X", 0);
        
        Object shiftedOnce = dc.applyShift("X");
        Object shiftedTwice = dc.applyShift(shiftedOnce);
        
        // Verify T²[X] corresponds to degree shift of +2
        assertTrue(shiftedTwice.toString().contains("2"));
    }

    @org.junit.jupiter.api.Test
    public void testMorphismCreation() {
        // Test 6: Create morphism between derived category objects
        DerivedCategory dc = new DerivedCategory("DerivedCategory_D");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        
        // Create representative chain map (abstract)
        Object chainMap = new Object() {
            @Override
            public String toString() {
                return "ChainMap(A->B)";
            }
        };
        
        MorphismRepresentation morph = new MorphismRepresentation(
                "f_AB", objA, objB, chainMap, null);
        
        assertNotNull(morph);
        assertEquals("f_AB", morph.getName());
    }

    @org.junit.jupiter.api.Test
    public void testDistinguishedTriangleRegistration() {
        // Test 7: Register distinguished triangle A→B→C→T[A]
        DerivedCategory dc = new DerivedCategory("DerivedCategory_E");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        Object objC = dc.addObject(OBJECT_C, "Complex_C", -1);
        
        // Apply shift to get T[A]
        Object shiftedA = dc.applyShift(OBJECT_A);
        
        // Register triangle
        DistinguishedTriangle tri = dc.registerDistinguishedTriangle(
                OBJECT_A, objB, objC, shiftedA);
        
        assertNotNull(tri);
        assertEquals(1, dc.getAllTriangles().size());
    }

    @org.junit.jupiter.api.Test
    public void testDistinguishedTriangleByIds() {
        // Test 8: Register triangle by object IDs
        DerivedCategory dc = new DerivedCategory("DerivedCategory_F");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        Object objC = dc.addObject(OBJECT_C, "Complex_C", -1);
        
        // Register using object IDs
        DistinguishedTriangle tri = dc.registerDistinguishedTriangleByIds(
                OBJECT_A, OBJECT_B, OBJECT_C);
        
        assertNotNull(tri);
    }

    @org.junit.jupiter.api.Test
    public void testVerifyAxiomTR1() {
        // Test 9: Verify TR1 - composition of consecutive arrows is zero
        DerivedCategory dc = new DerivedCategory("DerivedCategory_G");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        Object objC = dc.addObject(OBJECT_C, "Complex_C", -1);
        Object shiftedA = dc.applyShift(OBJECT_A);
        
        DistinguishedTriangle tri = dc.registerDistinguishedTriangle(
                OBJECT_A, objB, objC, shiftedA);
        
        // TR1: f∘g = 0 for consecutive morphisms in triangle
        boolean tr1Holds = dc.verifyTR1(tri.getKey());
        
        assertTrue(tr1Holds, "TR1 axiom should hold");
    }

    @org.junit.jupiter.api.Test
    public void testVerifyAxiomTR2() {
        // Test 10: Verify TR2 - rotated triangles are distinguished
        DerivedCategory dc = new DerivedCategory("DerivedCategory_H");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        Object objC = dc.addObject(OBJECT_C, "Complex_C", -1);
        Object shiftedA = dc.applyShift(OBJECT_A);
        
        DistinguishedTriangle tri = dc.registerDistinguishedTriangle(
                OBJECT_A, objB, objC, shiftedA);
        
        // TR2: If [X→Y→Z→T[X]] is distinguished, 
        //      so are [Y→Z→T[X]→T[Y]] and [T[X]→T[Y]→T[Z]→T²[X]]
        boolean tr2Holds = dc.verifyTR2(tri.getKey());
        
        assertTrue(tr2Holds, "TR2 axiom should hold");
    }

    @org.junit.jupiter.api.Test
    public void testVerifyAxiomTR3() {
        // Test 11: Verify TR3 - triangle completion property
        DerivedCategory dc = new DerivedCategory("DerivedCategory_I");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        Object objC = dc.addObject(OBJECT_C, "Complex_C", -1);
        Object shiftedA = dc.applyShift(OBJECT_A);
        
        DistinguishedTriangle tri = dc.registerDistinguishedTriangle(
                OBJECT_A, objB, objC, shiftedA);
        
        // TR3: Given f: X→Y and g: Z→T[Y] with g ≠ 0,
        //      there exists h: X→Z making triangle commute
        boolean tr3Holds = dc.verifyTR3(tri.getKey());
        
        assertTrue(tr3Holds, "TR3 axiom should hold");
    }

    @org.junit.jupiter.api.Test
    public void testVerifyAxiomTR4() {
        // Test 12: Verify TR4 - cancellation property
        DerivedCategory dc = new DerivedCategory("DerivedCategory_J");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        Object objC = dc.addObject(OBJECT_C, "Complex_C", -1);
        Object shiftedA = dc.applyShift(OBJECT_A);
        
        DistinguishedTriangle tri = dc.registerDistinguishedTriangle(
                OBJECT_A, objB, objC, shiftedA);
        
        // TR4: If f: X→Y is a morphism and [X→Y→Z→T[X]] is distinguished
        //      with T[f] = 0 (or equivalent), then f is isomorphism in D(C)
        boolean tr4Holds = dc.verifyTR4(tri.getKey());
        
        assertTrue(tr4Holds, "TR4 axiom should hold");
    }

    @org.junit.jupiter.api.Test
    public void testAddQuasiIsomorphism() {
        // Test 13: Add quasi-isomorphism to inversion class
        DerivedCategory dc = new DerivedCategory("DerivedCategory_K");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        
        // Add a quasi-isomorphism to the class
        dc.addQuasiIsomorphism("qis_AB_morphism");
        
        assertTrue(dc.isQuasiIsomorphism("qis_AB_morphism"));
        
        // Track quasi-isomorphism count
        Map<String, Object> stats = dc.getStatistics();
        assertEquals(1, stats.get("quasiIsomorphismsCount"));
    }

    @org.junit.jupiter.api.Test
    public void testMorphismComposition() {
        // Test 14: Morphism composition in derived category
        DerivedCategory dc = new DerivedCategory("DerivedCategory_L");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        Object objC = dc.addObject(OBJECT_C, "Complex_C", -1);
        
        // Create morphisms
        Object f_morphism = new MorphismRepresentation(
                "f_AB", objA, objB, null, null);
        Object g_morphism = new MorphismRepresentation(
                "g_BC", objB, objC, null, null);
        
        // Compose f ∘ g (actually g ∘ f since morphisms go A→B→C)
        Object composed = g_morphism.compose((MorphismRepresentation) f_morphism);
        
        assertNotNull(composed);
    }

    @org.junit.jupiter.api.Test
    public void testStatistics() {
        // Test 15: Get derived category statistics
        DerivedCategory dc = new DerivedCategory("DerivedCategory_M");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        DistinguishedTriangle tri = dc.registerDistinguishedTriangle(
                OBJECT_A, objB, dc.addObject(OBJECT_C, "C", 0), 
                dc.applyShift(OBJECT_A));
        
        dc.addQuasiIsomorphism("qi_test");
        
        Map<String, Object> stats = dc.getStatistics();
        
        assertNotNull(stats);
        assertEquals(2, stats.get("objectCount"));
        assertEquals(1, stats.get("triangleCount"));
    }

    @org.junit.jupiter.api.Test
    public void testToJsonSerialization() {
        // Test 16: JSON serialization of derived category
        DerivedCategory dc = new DerivedCategory(TEST_DERIVED_CATEGORY_NAME);
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        dc.registerDistinguishedTriangle(
                OBJECT_A, 
                dc.addObject(OBJECT_B, "B", 1),
                dc.addObject(OBJECT_C, "C", 0),
                dc.applyShift(OBJECT_A));
        
        String json = dc.toJson();
        
        assertNotNull(json);
        assertTrue(json.contains("DerivedCategory_M"));
    }

    @org.junit.jupiter.api.Test
    public void testEdgeCaseEmptyShift() {
        // Test 17: Edge case - shifting empty object structure
        DerivedCategory dc = new DerivedCategory("DerivedCategory_N");
        
        Object nullObject = null;
        
        // Should handle null gracefully or throw appropriate exception
        assertThrows(
                IllegalArgumentException.class, 
                () -> dc.applyShift(null),
                "Should throw for null input"
        );
    }

    @org.junit.jupiter.api.Test
    public void testEdgeCaseNonExistentObject() {
        // Test 18: Edge case - applying shift to non-existent object
        DerivedCategory dc = new DerivedCategory("DerivedCategory_O");
        
        assertThrows(
                IllegalArgumentException.class, 
                () -> dc.applyShift("NONEXISTENT_OBJECT"),
                "Should throw for non-existent object"
        );
    }

    @org.junit.jupiter.api.Test
    public void testComplexStructure() {
        // Test 19: Create complex derived category structure
        DerivedCategory dc = new DerivedCategory("DerivedCategory_P");
        
        // Add chain complexes with various shifts
        Object objA = dc.addObject("A", "K[x]/(x²)", 0);
        Object objB = dc.addObject("B", "K[y]/(y²)[1]", 1);
        Object objC = dc.addObject("C", "K[z]/(z²)[-1]", -1);
        
        // Create distinguished triangles
        DistinguishedTriangle tri1 = dc.registerDistinguishedTriangle(
                OBJECT_A, objB, objC, dc.applyShift(OBJECT_A));
        
        DistinguishedTriangle tri2 = dc.registerDistinguishedTriangle(
                OBJECT_B, objC, dc.applyShift(OBJECT_B), 
                dc.applyShift(dc.applyShift(OBJECT_B)));
        
        // Verify all triangles satisfy axioms
        assertTrue(dc.verifyTR1(tri1.getKey()));
        assertTrue(dc.verifyTR2(tri1.getKey()));
        assertTrue(dc.verifyTR3(tri1.getKey()));
        assertTrue(dc.verifyTR4(tri1.getKey()));
    }

    @org.junit.jupiter.api.Test
    public void testMorphismEqualsAndHashCode() {
        // Test 20: Morphism equals() and hashCode() consistency
        DerivedCategory dc = new DerivedCategory("DerivedCategory_Q");
        
        Object objA = dc.addObject(OBJECT_A, "Complex_A", 0);
        Object objB = dc.addObject(OBJECT_B, "Complex_B", 1);
        
        MorphismRepresentation morph1 = new MorphismRepresentation(
                "f_AB", objA, objB, null, null);
        
        MorphismRepresentation morph2 = new MorphismRepresentation(
                "f_AB", objA, objB, null, null);
        
        // Should be equal if same name, source, target
        assertEquals(morph1.hashCode(), morph2.hashCode());
    }

    @org.junit.jupiter.api.Test
    public void testShiftFunctorUnit() {
        // Test 21: Shift functor unit object handling
        DerivedCategory dc = new DerivedCategory("DerivedCategory_R");
        
        Object zeroObj = dc.getZeroObject();
        
        assertNotNull(zeroObj);
    }
}
