package mathematics.numbers.bridges;

import algebra.concrete.RationalDixonZ2Algebra;
import algebra.concrete.SymmetricGroup;
import mathematics.numbers.*;
import mathematics.structures.Permutation;
import java.math.BigInteger;

/**
 * Bridges the S5 symmetry chain to the Standard Model derivation target.
 * 
 * This class provides the mathematical mapping required to connect causal/symmetry 
 * structures to the algebraic tiers of the CCDR architecture.
 * 
 * Descent: S5 -> A5 (Z2 quotient) -> A4 -> V4 (Z3 quotient)
 */
public final class SymmetryChainBridge {
    private final SymmetricGroup s5;
    private final RationalDixonZ2Algebra dixon;
    private final CCDRChiralFold chiralFold;

    public SymmetryChainBridge(SymmetricGroup s5, RationalDixonZ2Algebra dixon, CCDRChiralFold chiralFold) {
        this.s5 = s5;
        this.dixon = dixon;
        this.chiralFold = chiralFold;
    }

    /**
     * Maps an S5 permutation to its coordinates in the Dixon model
     * via the V4 kernel and the Z3 x Z2 quotient.
     */
    public RationalDixonZ2 mapSymmetryToDixon(Permutation p, RationalCyclotomic phase) {
        // 1. Identify V4 Kernel
        if (is_v4_kernel(p)) {
            Rational rationalCoord = new Rational(BigInteger.ZERO, BigInteger.ONE);
            RationalCyclotomic orientedPhase = chiralFold.orientCyclotomicPhase(phase);
            RationalComplex complexPart = orientedPhase.toComplex();
            RationalComplex finalComplex = new RationalComplex(rationalCoord, complexPart.imaginary);
            // Use the static conversion method for Complex to DixonZ2
            RationalDixonZ2 raw = RationalDixonZ2.fromComplex(finalComplex);
            return chiralFold.projectDixonParity(raw);
        }

        // 2. Identify Z2 Component (S5 -> A5 Quotient)
        int parity = p.sign(); // Corrected: removed .intValue()
        int z2Component = (parity == 1) ? 0 : 1;

        // 3. Identify Z3 Component (A4 -> V4 Quotient)
        int z3Component = 0;
        if (parity == 1) { // In A5
            int fixedPoint = -1;
            for (int i = 0; i < 4; i++) {
                if (p.image(i) == i) {
                    fixedPoint = i;
                    break;
                }
            }

            if (fixedPoint != -1) {
                int a = -1, b = -1, c = -1;
                for (int i = 0; i < 4; i++) {
                    if (i != fixedPoint) {
                        if (a == -1) a = i;
                        else if (b == -1) b = i;
                        else c = i;
                    }
                }
                if (p.image(a) == b && p.image(b) == c && p.image(c) == a) {
                    z3Component = 1;
                } else if (p.image(a) == c && p.image(c) == b && p.image(b) == a) {
                    z3Component = 2;
                }
            }
        } else {
            z3Component = 0;
        }
        
        // Combine into a rational coordinate: z3 + z2 * (base_scale)
        Rational rationalCoord = new Rational(BigInteger.valueOf(z3Component).add(BigInteger.valueOf(z2Component).multiply(BigInteger.valueOf(3))), BigInteger.ONE);

        // 4. Orient the U(1) phase component
        RationalCyclotomic orientedPhase = chiralFold.orientCyclotomicPhase(phase);
        RationalComplex complexPart = orientedPhase.toComplex();
        
        // Construct the complex coordinate:
        // Real part = rationalCoord (from Z3 x Z2 quotient)
        // Imaginary part = complexPart.imaginary (from U(1) phase)
        RationalComplex finalComplex = new RationalComplex(rationalCoord, complexPart.imaginary);
        
        RationalDixonZ2 raw = RationalDixonZ2.fromComplex(finalComplex);
        
        // 5. Apply Chiral Fold
        return chiralFold.projectDixonParity(raw);
    }

    /**
     * Determines if a permutation belongs to the V4 kernel of S5.
     * V4 = {id, (0,1)(2,3), (0,2)(1,3), (0,3)(1,2)}
     */
    private boolean is_v4_kernel(Permutation p) {
        boolean isId = true;
        for (int i = 0; i < s5.degree; i++) {
            if (p.image(i) != i) {
                isId = false;
                break;
            }
        }
        if (isId) return true;

        if (p.image(4) != 4) return false;

        boolean is0123 = (p.image(0) == 1 && p.image(1) == 0 &&
                            p.image(2) == 3 && p.image(3) == 2);
        if (is0123) return true;

        boolean is0213 = (p.image(0) == 2 && p.image(2) == 0 &&
                            p.image(1) == 3 && p.image(3) == 1);
        if (is0213) return true;

        boolean is0312 = (p.image(0) == 3 && p.image(3) == 0 &&
                            p.image(1) == 2 && p.image(2) == 1);
        if (is0312) return true;

        return false;
    }
}