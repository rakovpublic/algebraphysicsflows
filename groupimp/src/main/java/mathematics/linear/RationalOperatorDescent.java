package mathematics.linear;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import java.util.*;

/** Exact descent of a supplied operator X through a supplied linear map F.
 * Exists iff F X kills ker(F). The chosen extension on the ambient target is
 * barX=F X F^+; unique only when F is surjective. No algebra homomorphism is implied.
 */
public final class RationalOperatorDescent {
    private RationalOperatorDescent() { }
    public static boolean descends(RationalMatrix f,RationalMatrix x) {
        dimensions(f,x); RationalMatrix fx=f.multiply(x);
        for(RationalVector v:f.nullspace()) if(!isZero(fx.multiply(v))) return false;
        return true;
    }
    public static RationalMatrix induced(RationalMatrix f,RationalMatrix x) {
        dimensions(f,x);
        if(!descends(f,x)) throw MathFailure.undefined("Operator does not descend: it does not preserve ker(F)");
        RationalMatrix result=f.multiply(x).multiply(f.pseudoinverse());
        if(!result.multiply(f).equals(f.multiply(x))) throw new IllegalStateException("Intertwining residual is nonzero");
        return result;
    }
    public static boolean unique(RationalMatrix f) { return f.rank()==f.rows(); }
    private static boolean isZero(RationalVector v) { for(int i=0;i<v.dimension();i++) if(v.get(i).signum()!=0) return false; return true; }
    private static void dimensions(RationalMatrix f,RationalMatrix x) {
        Objects.requireNonNull(f); Objects.requireNonNull(x);
        if(x.rows()!=x.columns() || x.rows()!=f.columns()) throw new IllegalArgumentException("F and X dimensions differ");
    }
}
