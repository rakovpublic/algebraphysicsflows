package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class RationalOctonionDerivationsTest {

    @Test
    public void testDerivationDimension() {
        // The dimension of Der(O) is 14.
        List<RationalMatrix> derivations = new java.util.ArrayList<>();
        for (int a = 1; a <= 7; a++) {
            for (int b = a + 1; b <= 7; b++) {
                derivations.add(RationalOctonionDerivations.innerDerivation(a, b));
            }
        }
        try {
            java.lang.reflect.Method flatten = RationalOctonionDerivations.class.getDeclaredMethod("flatten", List.class);
            flatten.setAccessible(true);
            RationalMatrix flattened = (RationalMatrix) flatten.invoke(null, derivations);
            assertEquals("Dimension of Der(O) must be 14", 14, flattened.rank());
        } catch (Exception e) {
            fail("Failed to access private flatten method: " + e.getMessage());
        }
    }

    @Test
    public void testG2StabilizerDimension() {
        // The stabilizer of l=e4 in Der(O) is the 8-dimensional su(3).
        List<RationalMatrix> stabilizer = RationalOctonionDerivations.su3StabilizerCandidates();
        assertEquals("The su3 stabilizer of l=e4 must be 8-dimensional", 8, stabilizer.size());
    }

    @Test
    public void testLeibnizIdentity() {
        // Verify D(xy) = D(x)y + xD(y) for a basis derivation.
        int a = 1; // i
        int b = 2; // j
        RationalMatrix D_mat = RationalOctonionDerivations.innerDerivation(a, b);
        
        // Pick two octonions x and y from the basis.
        RationalOctonion x = new RationalOctonion(new Rational[]{Rational.ZERO, Rational.ONE, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO}); // e1
        RationalOctonion y = new RationalOctonion(new Rational[]{Rational.ZERO, Rational.ZERO, Rational.ONE, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO}); // e2
        
        // Left side: D(xy)
        RationalOctonion xy = x.multiply(y);
        RationalVector d_xy_vec = D_mat.multiply(new RationalVector(xy.components().toArray(new Rational[0])));
        
        // Right side: D(x)y + xD(y)
        RationalVector dx_vec = D_mat.multiply(new RationalVector(x.components().toArray(new Rational[0])));
        RationalVector dy_vec = D_mat.multiply(new RationalVector(y.components().toArray(new Rational[0])));
        
        // Debug prints
        System.out.println("D_mat: " + D_mat.rows() + "x" + D_mat.columns());
        System.out.println("xy_vec dim: " + d_xy_vec.dimension());
        System.out.println("dx_vec dim: " + dx_vec.dimension());
        System.out.println("dy_vec dim: " + dy_vec.dimension());

        RationalMatrix Ly = y.leftMultiplicationMatrix();
        RationalMatrix Lx = x.leftMultiplicationMatrix();
        
        System.out.println("Ly: " + Ly.rows() + "x" + Ly.columns());
        System.out.println("Lx: " + Lx.rows() + "x" + Lx.columns());

        // Check for dimension mismatch before multiplication
        if (Ly.columns() != dx_vec.dimension()) {
            fail("Dimension mismatch in term1: Ly cols (" + Ly.columns() + ") != dx_vec dim (" + dx_vec.dimension() + ")");
        }
        if (Lx.columns() != dy_vec.dimension()) {
            fail("Dimension mismatch in term2: Lx cols (" + Lx.columns() + ") != dy_vec dim (" + dy_vec.dimension() + ")");
        }

        RationalVector term1 = Ly.multiply(dx_vec);
        RationalVector term2 = Lx.multiply(dy_vec);
        RationalVector sum = term1.add(term2);
        
        // Check equality
        for (int i = 0; i < 8; i++) {
            assertEquals("Leibniz identity failed at index " + i, d_xy_vec.get(i), sum.get(i));
        }
    }
}