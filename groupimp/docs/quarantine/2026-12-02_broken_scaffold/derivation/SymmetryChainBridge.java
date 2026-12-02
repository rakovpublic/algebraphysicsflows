package algebra.derivation;

import algebra.concrete.RationalDixonZ2Algebra;
import algebra.concrete.SymmetricGroup;
import mathematics.numbers.*;
import mathematics.linear.RationalMatrix;
import mathematics.structures.Permutation;
import java.math.BigInteger;

/**
 * Bridges the S5 symmetry chain to the Standard Model derivation target.
 * Mapping: S5 -> A5 -> A4 -> V4 -> (Z3 x Z2 x U(1)_phase) / DixonZ2(Q)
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
     * 
     * Descent: S5 -> A5 (Z2 quotient) -> A4 -> V4 (Z3 quotient)
     */
    public RationalDixonZ2 mapSymmetryToDixon(Permutation p, RationalCyclotomic phase) {
        // 1. Identify V4 Kernel
        // Elements in the V4 kernel map to the zero-identity in the quotient.
        if (is_v4_kernel(p)) {
            Rational rationalCoord = new Rational(BigInteger.ZERO, BigInteger.ONE);
            RationalCyclotomic orientedPhase = chiralFold.orientCyclotomicPhase(phase);
            RationalComplex complexPart = orientedPhase.toComplex();
            RationalComplex finalComplex = new RationalComplex(rationalCoord, complexPart.imaginary);
            RationalDixonZ2 raw = dixon.fromComplex(finalComplex);
            return chiralFold.projectDixonParity(raw);
        }

        // 2. Identify Z2 Component (S5 -> A5 Quotient)
        // The parity of the permutation determines the Z2 component.
        int parity = p.sign(); // Corrected: removed .intValue()
        int z2Component = (parity == 1) ? 0 : 1;

        // 3. Identify Z3 Component (A4 -> V4 Quotient)
        // We derive the Z3 component from the orbital structure of the permutation 
        // on the 5 points. Specifically, for A4 elements that are not in the V4 kernel,
        // they form the Z3 structure.
        int z3Component = 0;
        if (parity == 1) { // In A5
            // A4 elements that are not in V4 are 3-cycles.
            // We identify the Z3 component by checking if it's a 3-cycle acting on {0,1,2,3}.
            
            int fixedPoint = -1;
            for (int i = 0; i < 4; i++) {
                if (p.image(i) == i) {
                    fixedPoint = i;
                    break;
                }
            }

            if (fixedPoint != -1) {
                // It's a 3-cycle on {0,1,2,3} or fixes 4. 
                // If it fixes 4 and is a 3-cycle on {0,1,2,3}, it's in A4 \ V4.
                if (p.image(4) == 4) {
                    // Identify the 3-cycle (a, b, c)
                    int a = -1, b = -1, c = -1;
                    for (int i = 0; i < 4; i++) {
                        if (i != fixedPoint) {
                            if (a == -1) a = i;
                            else if (b == -1) b = i;
                            else c = i;
                        }
                    }
                    // Now we have {a, b, c}. The 3-cycle can be (a,b,c) or (a,c,b).
                    if (p.image(a) == b && p.image(b) == c && p.image(c) == a) {
                        z3Component = 1;
                    } else if (p.image(a) == c && p.image(c) == b && p.image(b) == a) {
                        z3Component = 2;
                    }
                }
            }
        } else {
            // For odd permutations (not in A5), the Z3 component is structurally 
            // collapsed/shifted. In the current bridge, we use a secondary orbital 
            // mapping for the Z2-parity fold.
            z3Component = 0; 
        }
        
        // Combine into a rational coordinate: z3 + z2 * (base_scale)
        // Base scale 3 separates Z3 {0,1,2} from Z2 {0,3}.
        Rational rationalCoord = new Rational(BigInteger.valueOf(z3Component).add(BigInteger.valueOf(z2Component).multiply(BigInteger.valueOf(3))), BigInteger.ONE);

        // 4. Orient the U(1) phase component
        RationalCyclotomic orientedPhase = chiralFold.orientCyclotomicPhase(phase);
        RationalComplex complexPart = orientedPhase.toComplex();
        
        // Construct the complex coordinate:
        // Real part = rationalCoord (from Z3 x Z2 quotient)
        // Imaginary part = complexPart.imaginary (from U(1) phase)
        RationalComplex finalComplex = new RationalComplex(rationalCoord, complexPart.imaginary);
        
        RationalDixonZ2 raw = dixon.fromComplex(finalComplex);
        
        // 5. Apply Chiral Fold
        // The chirality of the resulting Dixon coordinate is oriented by the Synthesis v3.9 prediction.
        return chiralFold.projectDixonParity(raw);
    }

    /**
     * Determines if a permutation belongs to the V4 kernel of S5.
     * V4 = {id, (0,1)(2,3), (0,2)(1,3), (0,3)(1,2)}
     */
    private boolean is_v4_kernel(Permutation p) {
        // V4 = {id, (0,1)(2,3), (0,2)(1,3), (0,3)(1,2)}
        // In the context of S5 on 5 points {0,1,2,3,4}, the V4 kernel 
        // typically acts on {0,1,2,3} and fixes 4.
        
        // 1. Check for Identity
        boolean isId = true;
        for (int i = 0; i < s5.degree; i++) {
            if (p.image(i) != i) {
                isId = false;
                break;
            }
        }
        if (isId) return true;

        // 2. Check for the three specific double transpositions
        // (0,1)(2,3), (0,2)(1,3), (0,3)(1,2)
        // All must fix point 4.
        if (p.image(4) != 4) return false;

        // Check (0,1)(2,3)
        boolean is0123 = (p.image(0) == 1 && p.image(1) == 0 &&
                            p.image(2) == 3 && p.image(3) == 2);
        if (is0123) return true;

        // Check (0,2)(1,3)
        boolean is0213 = (p.image(0) == 2 && p.image(2) == 0 &&
                            p.image(1) == 3 && p.image(3) == 1);
        if (is0213) return true;

        // Check (0,3)(1,2)
        boolean is0312 = (p.image(0) == 3 && p.image(3) == 0 &&
                            p.image(1) == 2 && p.image(2) == 1);
        if (is0312) return true;

        return false;
    }
}