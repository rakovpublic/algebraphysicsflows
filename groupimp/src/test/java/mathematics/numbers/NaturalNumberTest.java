package mathematics.numbers;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests for NaturalNumber implementation with exact arithmetic.
 */
public class NaturalNumberTest {
    
    @Test
    public void testZero() {
        NaturalNumber zero = NaturalNumber.ZERO;
        assertEquals(0, zero.value);
        assertTrue(zero.isZero());
    }
    
    @Test
    public void testOne() {
        NaturalNumber one = NaturalNumber.ONE;
        assertEquals(1, one.value);
        assertFalse(one.isZero());
        assertTrue(one.isOne());
    }
    
    @Test
    public void testAddition() {
        NaturalNumber a = new NaturalNumber(3);
        NaturalNumber b = new NaturalNumber(4);
        NaturalNumber sum = a.add(b);
        assertEquals(7, sum.value);
    }
    
    @Test
    public void testAdditionStatic() {
        NaturalNumber sum = NaturalNumber.add(2, 3);
        assertEquals(5, sum.value);
    }
    
    @Test
    public void testSubtraction() {
        NaturalNumber a = new NaturalNumber(10);
        NaturalNumber b = new NaturalNumber(3);
        NaturalNumber diff = a.subtract(b);
        assertEquals(7, diff.value);
        
        // Subtraction with saturation at zero
        NaturalNumber c = new NaturalNumber(5);
        NaturalNumber d = new NaturalNumber(10);
        NaturalNumber saturating = c.subtract(d);
        assertTrue(saturating.isZero());
    }
    
    @Test
    public void testMultiplication() {
        NaturalNumber a = new NaturalNumber(6);
        NaturalNumber b = new NaturalNumber(7);
        NaturalNumber product = a.multiply(b);
        assertEquals(42, product.value);
    }
    
    @Test
    public void testPower() {
        NaturalNumber base = new NaturalNumber(2);
        NaturalNumber power = base.power(10);
        assertEquals(1024, power.value);
        
        // Test zero power
        NaturalNumber zero = new NaturalNumber(0);
        NaturalNumber zeroPower = zero.power(5);
        assertTrue(zeroPower.isZero());
    }
    
    @Test
    public void testGCD() {
        NaturalNumber a = new NaturalNumber(48);
        NaturalNumber b = new NaturalNumber(18);
        NaturalNumber gcd = a.gcd(b);
        assertEquals(6, gcd.value);
        
        // Test with primes
        NaturalNumber p1 = new NaturalNumber(7);
        NaturalNumber p2 = new NaturalNumber(11);
        NaturalNumber result = p1.gcd(p2);
        assertTrue(result.isZero());
    }
    
    @Test
    public void testLCM() {
        NaturalNumber a = new NaturalNumber(12);
        NaturalNumber b = new NaturalNumber(8);
        NaturalNumber lcm = a.lcm(b);
        assertEquals(24, lcm.value);
        
        // Test with coprime numbers
        NaturalNumber c = new NaturalNumber(5);
        NaturalNumber d = new NaturalNumber(7);
        NaturalNumber result = c.lcm(d);
        assertEquals(35, result.value);
    }
    
    @Test
    public void testFactorial() {
        NaturalNumber five = new NaturalNumber(5);
        NaturalNumber fact = five.factorial();
        assertEquals(120, fact.value);
        
        // Test 0! = 1
        NaturalNumber zero = NaturalNumber.ZERO;
        NaturalNumber factZero = zero.factorial();
        assertEquals(1, factZero.value);
    }
    
    @Test
    public void testComparison() {
        NaturalNumber a = new NaturalNumber(5);
        NaturalNumber b = new NaturalNumber(7);
        
        assertTrue(a.lessOrEqual(b));
        assertFalse(a.lessOrEqual(new NaturalNumber(3)));
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testNegativeConstructorThrows() {
        new NaturalNumber(-5);
    }
}
