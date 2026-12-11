package algebra.concrete.modularforms;

import algebra.IAlgebraItem;
import org.junit.Assert;
import org.junit.Test;
import java.math.BigInteger;
import java.util.List;

/**
 * Comprehensive tests for Modular Forms Algebra (MSC 11Fxx).
 */
public class ModularFormsTest {
    
    /**
     * Test dimension of modular forms spaces.
     */
    @Test
    public void testDimensionOfWeight() {
        // Even weights have non-zero dimensions
        Assert.assertEquals("E_4 has dimension 1", BigInteger.ONE, 
            ModularFormAlgebra.dimensionOfWeight(4));
        Assert.assertEquals("E_6 has dimension 1", BigInteger.ONE, 
            ModularFormAlgebra.dimensionOfWeight(6));
        Assert.assertEquals("E_8 has dimension 1", BigInteger.ONE, 
            ModularFormAlgebra.dimensionOfWeight(8));
        Assert.assertEquals("E_10 has dimension 1", BigInteger.ONE, 
            ModularFormAlgebra.dimensionOfWeight(10));
        Assert.assertEquals("E_12 has dimension 2 (E4^3 and Delta)", BigInteger.valueOf(2), 
            ModularFormAlgebra.dimensionOfWeight(12));
        Assert.assertEquals("E_14 has dimension 1", BigInteger.ONE, 
            ModularFormAlgebra.dimensionOfWeight(14));
        
        // Odd weights should have dimension 0
        Assert.assertEquals("Odd weight 3 has no modular forms", BigInteger.ZERO, 
            ModularFormAlgebra.dimensionOfWeight(3));
        Assert.assertEquals("Odd weight 5 has no modular forms", BigInteger.ZERO, 
            ModularFormAlgebra.dimensionOfWeight(5));
        
        // Weight < 2 should be zero
        Assert.assertEquals("k=1 is invalid for modular forms", BigInteger.ZERO, 
            ModularFormAlgebra.dimensionOfWeight(1));
    }
    
    /**
     * Test Ramanujan tau function coefficients.
     */
    @Test
    public void testRamanujanTau() {
        ModularFormElement<BigInteger> delta = ModularFormElement.delta(12, 1);
        List<BigInteger> qExpansion = delta.getQExpansion(15);
        
        Assert.assertEquals("First coefficient (n=0) should be 0", BigInteger.ZERO, qExpansion.get(0));
        Assert.assertEquals("tau(1) = 24", BigInteger.valueOf(24), qExpansion.get(1));
        Assert.assertEquals("tau(2) = -504", BigInteger.valueOf(-504), qExpansion.get(2));
        Assert.assertEquals("tau(3) = 4872", BigInteger.valueOf(4872), qExpansion.get(3));
        Assert.assertEquals("tau(4) = -60480", BigInteger.valueOf(-60480), qExpansion.get(4));
        
        // Verify all first 15 tau coefficients match known values
        int[] expectedTau = {
            0, 24, -504, 4872, -60480, 487830, -3391752, 19647088, -123984780,
            643215072, -3576525720, 20455903656, -126914804760, 770862075240,
            -4562519105352L
        };
        
        for (int n = 0; n < expectedTau.length && n <= qExpansion.size(); n++) {
            Assert.assertEquals("tau(" + n + ") mismatch", 
                BigInteger.valueOf(expectedTau[n]), qExpansion.get(n));
        }
    }
    
    /**
     * Test Eisenstein series Q-expansion coefficients.
     */
    @Test
    public void testEisensteinCoefficients() {
        ModularFormElement<BigInteger> e4 = ModularFormElement.eisenstein(4);
        List<BigInteger> e4Expansion = e4.getQExpansion(10);
        
        // E_4(q) = 1 + 240 * sum_{n=1}^inf sigma_3(n) q^n
        Assert.assertEquals("E_4 constant term", BigInteger.ONE, e4Expansion.get(0));
        Assert.assertEquals("sigma_3(1) = 1", BigInteger.ONE, e4Expansion.get(1));
        Assert.assertEquals("sigma_3(2) = 1^3 + 2^3 = 9", BigInteger.valueOf(9), e4Expansion.get(2));
        Assert.assertEquals("sigma_3(3) = 1^3 + 3^3 = 28", BigInteger.valueOf(28), e4Expansion.get(3));
        Assert.assertEquals("sigma_3(4) = 1^3 + 2^3 + 4^3 = 73", BigInteger.valueOf(73), e4Expansion.get(4));
        
        ModularFormElement<BigInteger> e6 = ModularFormElement.eisenstein(6);
        List<BigInteger> e6Expansion = e6.getQExpansion(5);
        
        // E_6(q) = 1 - 504 * sum_{n=1}^inf sigma_5(n) q^n
        Assert.assertEquals("E_6 constant term", BigInteger.ONE, e6Expansion.get(0));
    }
    
    /**
     * Test theta function Q-expansion.
     */
    @Test
    public void testThetaExpansion() {
        ModularFormElement<BigInteger> theta = ModularFormElement.theta("theta3");
        List<BigInteger> thetaExpansion = theta.getQExpansion(10);
        
        // theta_3(q)^2 = 1 + 8q + 8q^4 + 8q^9 + ... (only perfect squares)
        Assert.assertEquals("Theta constant term", BigInteger.ONE, thetaExpansion.get(0));
        Assert.assertEquals("Theta q coefficient (n=1=1^2)", BigInteger.valueOf(8), thetaExpansion.get(1));
        Assert.assertEquals("Theta q^2 coefficient (no square root)", BigInteger.ZERO, thetaExpansion.get(2));
        Assert.assertEquals("Theta q^3 coefficient", BigInteger.ZERO, thetaExpansion.get(3));
        Assert.assertEquals("Theta q^4 coefficient (n=4=2^2)", BigInteger.valueOf(8), thetaExpansion.get(4));
        Assert.assertEquals("Theta q^8 coefficient (no perfect square)", BigInteger.ZERO, thetaExpansion.get(8));
    }
    
    /**
     * Test modular form element properties.
     */
    @Test
    public void testModularFormElementProperties() {
        IAlgebraItem<BigInteger> delta = ModularFormElement.delta(12, 1);
        
        Assert.assertFalse("Delta should not be constant", delta.isConstant());
        Assert.assertEquals("Delta algebra name", "ModularForms", delta.getAlgebraName());
        
        IAlgebraItem<BigInteger> eisenstein = ModularFormElement.eisenstein(8);
        Assert.assertFalse("Eisenstein should not be constant", eisenstein.isConstant());
        
        IAlgebraItem<BigInteger> thetaForm = ModularFormElement.theta("theta3");
        Assert.assertFalse("Theta form should not be constant", thetaForm.isConstant());
    }
}
