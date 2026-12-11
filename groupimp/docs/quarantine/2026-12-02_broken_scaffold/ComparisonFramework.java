package mathematics.numbers;

import java.math.BigInteger;
import java.util.*;

/** Framework for comparing derived results against experimental data. */
public class ComparisonFramework {
    public static void compare(Rational derived, Rational experimental) {
        double diff = derived.toDouble() - experimental.toDouble();
        System.out.println("Difference: " + diff);
    }

    public static void compare(Rational derived, double experimental) {
        double diff = derived.toDouble() - experimental;
        System.out.println("Difference: " + diff);
    }

    public static void compare(Rational derived, Rational experimental, int tolerance) {
        compare(derived, experimental, BigInteger.valueOf(tolerance));
    }

    public static void compare(Rational derived, Rational experimental, BigInteger tolerance) {
        double diff = derived.toDouble() - experimental.toDouble();
        if (Math.abs(diff) < tolerance.doubleValue()) {
            System.out.println("Match within tolerance");
        } else {
            System.out.println("No match");
        }
    }

    public static void compare(Rational derived, Rational experimental, int tolerance_int) {
        compare(derived, experimental, BigInteger.valueOf(tolerance_int));
    }
}
