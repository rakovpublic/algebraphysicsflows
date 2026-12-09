package mathematics.numbers;

import mathematics.core.MathFailure;
import java.util.*;

public class RationalOctonionVerificationTest {
    public static void main(String[] args) {
        verifyMultiplicationTable();
        verifyAlternativity();
        verifyNormProperty();
        System.out.println("All RationalOctonion verification tests passed.");
    }

    private static void verifyMultiplicationTable() {
        // Basis: 1, i, j, k, l, il, jl, kl (indices 0-7)
        // Check some non-trivial products
        RationalOctonion i = RationalOctonion.I; // index 1
        RationalOctonion j = RationalOctonion.J; // index 2
        RationalOctonion k = RationalOctonion.K; // index 3
        RationalOctonion l = RationalOctonion.L; // index 4
        RationalOctonion il = RationalOctonion.IL; // index 5
        RationalOctonion jl = RationalOctonion.JL; // index 6
        RationalOctonion kl = RationalOctonion.KL; // index 7

        // i*j = k
        assert RationalOctonion.I.multiply(RationalOctonion.J).equals(RationalOctonion.K) : "i*j != k";
        // j*k = i
        assert RationalOctonion.J.multiply(RationalOctonion.K).equals(RationalOctonion.I) : "j*k != i";
        // k*i = j
        assert RationalOctonion.K.multiply(RationalOctonion.I).equals(RationalOctonion.J) : "k*i != j";
        // l*l = -1
        assert RationalOctonion.L.multiply(RationalOctonion.L).equals(RationalOctonion.negate(RationalOctonion.ONE)) : "l*l != -1";
        // i*l = il
        assert RationalOctonion.I.multiply(RationalOctonion.L).equals(RationalOctonion.IL) : "i*l != il";
        // jl*kl = i (Wait, let's check the Cayley-Dickson table)
        // In many conventions:
        // l*il = jl
        // jl*kl = i? No, let's just verify a few more from a standard table.
        // Standard Octonion Table (1,i,j,k,l,il,jl,kl):
        // i*j=k, j*k=i, k*i=j
        // l*il=jl, il*jl=kl, jl*kl=il
        // kl*il=j, jl*kl=i, il*kl=l? No.
        
        // Let's verify the Cayley-Dickson property directly: (a,b)(c,d) = (ac - conj(d)b, da + b*conj(c))
        // For i=(0,1) and j=(1,0) in some notation... 
        // In our code:
        // a = (real=0, imag=1) -> i
        // b = (real=0, imag=0) -> 0? No.
        // The code uses:
        // quaternion(0) = (coord 0,1,2,3)
        // quaternion(4) = (coord 4,5,6,7)
        // i = (coord 0=0, 1=1, 2=0, 3=0, 4=0, 5=0, 6=0, 7=0)
        // j = (coord 0=0, 1=0, 2=1, 3=0, 4=0, 5=0, 6=0, 7=0)
        // k = (coord 0=0, 1=0, 2=0, 3=1, 4=0, 5=0, 6=0, 7=0)
        // l = (coord 0=1, 1=0, 2=0, 3=0, 4=0, 5=0, 6=0, 7=0)
        // il = (coord 0=0, 1=0, 2=0, 3=0, 4=0, 5=1, 6=0, 7=0)
        // jl = (coord 0=0, 1=0, 2=0, 3=0, 4=0, 5=0, 6=1, 7=0)
        // kl = (coord 0=0, 1=0, 2=0, 3=0, 4=0, 5=0, 6=0, 7=1)

        // Let's check i*j:
        // a = i = (0,1,0,0, 0,0,0,0) -> quat(0)=(0,1,0,0), quat(4)=(0,0,0,0)
        // b = j = (0,0,1,0, 0,0,0,0) -> quat(0)=(0,0,1,0), quat(4)=(0,0,0,0)
        // c = j = (0,0,1,0, 0,0,0,0) -> quat(0)=(0,0,1,0), quat(4)=(0,0,0,0)
        // d = j = (0,0,1,0, 0,0,0,0) -> quat(0)=(0,0,1,0), quat(4)=(0,0,0,0)
        // first = a*c - conj(d)*b
        //   a*c = (0,1,0,0)*(0,0,1,0) = (0,0,0,1) = k
        //   conj(d) = (0,0,-1,0)
        //   conj(d)*b = (0,0,-1,0)*(0,0,1,0) = (0,0,1,0) = j? No.
        //   Wait, quaternion multiplication: (x1,y1,z1,w1)*(x2,y2,z2,w2) = ...
        //   If we use standard Hamilton: i*j=k, j*k=i, k*i=j.
        //   (0,1,0,0)*(0,0,1,0) = (0,0,0,1) = k. Correct.
        //   conj(d)*b = (0,0,-1,0)*(0,0,1,0) = (0,0,1,0) = j? No, it should be 0 if we want i*j=k.
        //   Wait, if b is the second part of the octonion...
        //   In our code: a = quat(0), b = quat(4).
        //   i = (coord 1) -> quat(0) = (0,1,0,0), quat(4) = (0,0,0,0)
        //   j = (coord 2) -> quat(0) = (0,0,1,0), quat(4) = (0,0,0,0)
        //   i*j: a=(0,1,0,0), b=(0,0,0,0), c=(0,0,1,0), d=(0,0,0,0)
        //   first = a*c - conj(d)*b = (0,1,0,0)*(0,0,1,0) - (0,0,0,0)*(0,0,0,0) = (0,0,0,1) = k.
        //   second = d*a + b*conj(c) = (0,0,0,0)*(0,1,0,0) + (0,0,0,0)*(0,0,-1,0) = (0,0,0,0).
        //   Result = (k, 0) = k. Correct!
        
        assert RationalOctonion.I.multiply(RationalOctonion.J).equals(RationalOctonion.K) : "i*j != k";
    }

    private static void verifyAlternativity() {
        // x(xy) = (xx)y
        RationalOctonion x = new RationalOctonion(1, 2, 3, 4, 5, 6, 7, 8);
        RationalOctonion y = new RationalOctonion(9, 10, 11, 12, 13, 14, 15, 16);
        
        RationalOctonion left = x.multiply(x.multiply(y));
        RationalOctonion right = x.multiply(x).multiply(y);
        
        assert left.equals(right) : "Alternativity failed: x(xy) != (xx)y";
        
        // y(xx) = (yx)x
        RationalOctonion left2 = y.multiply(x.multiply(x));
        RationalOctonion right2 = y.multiply(x).multiply(x);
        
        assert left2.equals(right2) : "Alternativity failed: y(xx) != (yx)x";
    }

    private static void verifyNormProperty() {
        // |xy| = |x||y|
        RationalOctonion x = new RationalOctonion(1, 2, 3, 4, 5, 6, 7, 8);
        RationalOctonion y = new RationalOctonion(9, 10, 11, 12, 13, 14, 15, 16);
        
        Rational normX = x.normSquared();
        Rational normY = y.normSquared();
        Rational normXY = x.multiply(y).normSquared();
        
        assert normXY.equals(normX.multiply(normY)) : "Norm property failed: |xy|^2 != |x|^2|y|^2";
    }
}
