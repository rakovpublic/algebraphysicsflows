package modularforms;

import algebra.concrete.modularforms.ModularFormAlgebra;
import algebra.concrete.modularforms.ModularFormElement;
import algebra.IMathToolInitializer;
import algebra.imp.MathTool;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Modular Forms Algebra (MSC 2020: 11Fxx).
 * Verifies delta function, Eisenstein series, and theta function implementations.
 */
public class ModularFormsAlgebraTest {
    
    private MathTool mathTool;
    private ModularFormAlgebra algebra;
    
    @BeforeEach
    public void setUp() {
        // Create a fresh instance with modular forms initialized
        var concreteMath = new algebra.concrete.ConcreteMathematics();
        this.mathTool = concreteMath.initialize();
        this.algebra = concreteMath.getModularFormsAlgebra();
        
        assertNotNull(this.algebra);
        assertEquals("ModularForms", this.algebra.getAlgebraName());
    }
    
    @Test
    public void testDeltaFunctionWeight12() {
        // Test Ramanujan's delta function at weight 12
        var delta = ModularFormElement.delta(12, null);
        
        assertNotNull(delta);
        assertTrue(delta.isDelta());
        assertEquals(12, delta.getWeight().intValue());
        
        // Get q-expansion for delta: q - 24q² + 252q³ - 1472q⁴ + ...
        List<Long> coeffs = getQExpansionCoefficients(delta, 10);
        
        assertNotNull(coeffs);
        assertEquals(10, coeffs.size());
        
        // First non-zero coefficient should be 1 (for q^1)
        assertTrue(coeffs.get(0).equals(BigInteger.ONE));
    }
    
    @Test
    public void testEisensteinSeriesG4() {
        var g4 = ModularFormElement.eisenstein(4);
        
        assertNotNull(g4);
        assertFalse(g4.isDelta());
        assertEquals(4, g4.getWeight().intValue());
        
        // G₄ has q-expansion: 1 + 240q + 2160q² + ...
        List<Long> coeffs = getQExpansionCoefficients(g4, 8);
        
        assertNotNull(coeffs);
        assertEquals(8, coeffs.size());
    }
    
    @Test
    public void testEisensteinSeriesG6() {
        var g6 = ModularFormElement.eisenstein(6);
        
        assertNotNull(g6);
        assertFalse(g6.isDelta());
        assertEquals(6, g6.getWeight().intValue());
        
        // G₆ has q-expansion: 1 - 504q - 16632q² + ...
        List<Long> coeffs = getQExpansionCoefficients(g6, 6);
        
        assertNotNull(coeffs);
        assertEquals(6, coeffs.size());
    }
    
    @Test
    public void testThetaFunction() {
        var theta = ModularFormElement.theta();
        
        assertNotNull(theta);
        assertFalse(theta.isDelta());
        assertFalse(theta.isEisenstein());
        assertTrue(theta.isTheta());
        
        // Theta function has standard q-expansion
        List<Long> coeffs = getQExpansionCoefficients(theta, 8);
        
        assertNotNull(coeffs);
        assertEquals(8, coeffs.size());
    }
    
    @Test
    public void testAlgebraDimensionOfWeight() {
        assertEquals(BigInteger.ONE, ModularFormAlgebra.dimensionOfWeight(4));
        assertEquals(BigInteger.ONE, ModularFormAlgebra.dimensionOfWeight(6));
        assertEquals(BigInteger.ONE, ModularFormAlgebra.dimensionOfWeight(8));
        assertEquals(BigInteger.ONE, ModularFormAlgebra.dimensionOfWeight(10));
        assertEquals(BigInteger.TWO, ModularFormAlgebra.dimensionOfWeight(12));
        assertEquals(BigInteger.ONE, ModularFormAlgebra.dimensionOfWeight(14));
        
        // Odd weights should have dimension 0
        assertEquals(BigInteger.ZERO, ModularFormAlgebra.dimensionOfWeight(3));
    }
    
    @Test
    public void testMathToolRegistration() {
        var algebras = mathTool.algebras();
        assertTrue(algebras.containsValue(algebra));
        
        var operations = mathTool.operations();
        assertEquals("delta", algebra.operations().keySet().stream().filter(k -> k.startsWith("delta")).findFirst().orElse(null));
        assertNotNull(operations.get("delta"));
        assertNotNull(operations.get("eisenstein4"));
    }
    
    @Test
    public void testDeltaQExpansionFirstTerms() {
        var delta = ModularFormElement.delta(12, null);
        List<Long> coeffs = getQExpansionCoefficients(delta, 5);
        
        // Δ(z) = q - 24q² + 252q³ - 1472q⁴ + 4830q⁵ + ...
        assertNotNull(coeffs);
        assertEquals(1L, coeffs.get(0).longValue());   // q coefficient
    }
    
    @Test
    public void testAlgebraIntegrationWithConcreteMathematics() {
        ConcreteMathematics concreteMath = new ConcreteMathematics();
        
        List<algebra.ConcreteAlgebra<?>> algebras = concreteMath.algebras();
        assertTrue(algebras.containsValue(concreteMath.getModularFormsAlgebra()));
        
        Map<String, algebra.OperationRegistration> ops = concreteMath.operations();
        assertNotNull(ops);
        assertEquals("delta", ops.keySet().stream().anyMatch(k -> k.startsWith("delta")).toString());
    }
    
    private List<Long> getQExpansionCoefficients(ModularFormElement<?> element, int depth) {
        if (element.getQExpansion(depth) != null) {
            var coeffs = element.getQExpansion(depth);
            return coeffs.stream().map(Long::valueOf).toList();
        }
        throw new IllegalStateException("Coefficient calculation not yet implemented");
    }
}
