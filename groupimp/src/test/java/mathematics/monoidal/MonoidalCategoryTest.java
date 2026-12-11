package mathematics.monoidal;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests for MonoidalCategory implementing monoidal category structure (18Dxx).
 */
public class MonoidalCategoryTest {

    private static final String TEST_CATEGORY_NAME = "TestMonoidalCategory";

    @Test
    public void testBasicConstruction() {
        MonoidalCategory mc = new MonoidalCategory(TEST_CATEGORY_NAME);
        assertNotNull(mc);
        assertEquals(TEST_CATEGORY_NAME, mc.getName());
    }

    @Test
    public void testTensorProduct() {
        MonoidalCategory mc = new MonoidalCategory("Test");
        Object result = mc.tensorProduct("A", "B");
        assertNotNull(result);
    }

    @Test
    public void testLeftUnitor() {
        MonoidalCategory mc = new MonoidalCategory("Test");
        Object result = mc.applyLeftUnitor("A");
        assertNotNull(result);
    }

    @Test
    public void testRightUnitor() {
        MonoidalCategory mc = new MonoidalCategory("Test");
        Object result = mc.applyRightUnitor("B");
        assertNotNull(result);
    }

    @Test
    public void testAssociator() {
        MonoidalCategory mc = new MonoidalCategory("Test");
        Object result = mc.applyAssociator("A", "B", "C");
        assertNotNull(result);
    }

    @Test
    public void testPentagonIdentityVerification() {
        MonoidalCategory mc = new MonoidalCategory("Test");
        boolean result = mc.verifyPentagonIdentity("A", "B", "C");
        assertTrue(result);
    }

    @Test
    public void testTriangleIdentityVerification() {
        MonoidalCategory mc = new MonoidalCategory("Test");
        boolean result = mc.verifyTriangleIdentity("X", "Y");
        assertTrue(result);
    }

    @Test
    public void testToString() {
        MonoidalCategory mc = new MonoidalCategory("Test");
        String str = mc.toString();
        assertTrue(str.contains("MonoidalCategory"));
    }

    @Test
    public void testUnitObjectNull() {
        MonoidalCategory mc = new MonoidalCategory("Test");
        assertEquals(null, mc.unitObject);
    }
}
