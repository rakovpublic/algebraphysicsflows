package mathematics.linear;

import mathematics.numbers.Rational;
import java.util.*;

/** Incremental exact homogeneous row reduction. Stores independent constraints only.
 * Complements the existing dense RationalRowReduction for streamed tensor equations.
 */
public final class RationalHomogeneousSystem {
    private final int width;
    private final Rational[][] pivots;
    private int rank;
    public RationalHomogeneousSystem(int width) {
        if(width<=0) throw new IllegalArgumentException("Positive width required");
        this.width=width; pivots=new Rational[width][];
    }
    public int rank() { return rank; }
    public boolean add(Rational[] input) {
        if(input.length!=width) throw new IllegalArgumentException("Equation width mismatch");
        Rational[] row=input.clone();
        for(int p=0;p<width;p++) if(row[p].signum()!=0) {
            if(pivots[p]==null) {
                Rational leading=row[p];
                for(int c=p;c<width;c++) if(row[c].signum()!=0) row[c]=row[c].divide(leading);
                pivots[p]=row; rank++; return true;
            }
            Rational factor=row[p]; row[p]=Rational.ZERO;
            for(int c=p+1;c<width;c++) if(pivots[p][c].signum()!=0) row[c]=row[c].subtract(factor.multiply(pivots[p][c]));
        }
        return false;
    }
    public List<RationalVector> nullspace() {
        List<RationalVector> result=new ArrayList<>();
        for(int free=0;free<width;free++) if(pivots[free]==null) {
            Rational[] v=new Rational[width]; Arrays.fill(v,Rational.ZERO); v[free]=Rational.ONE;
            for(int p=width-1;p>=0;p--) if(pivots[p]!=null) {
                Rational sum=Rational.ZERO;
                for(int c=p+1;c<width;c++) if(pivots[p][c].signum()!=0 && v[c].signum()!=0) sum=sum.add(pivots[p][c].multiply(v[c]));
                v[p]=sum.negate();
            }
            result.add(new RationalVector(v));
        }
        return Collections.unmodifiableList(result);
    }
    public boolean annihilates(Rational[] v) {
        if(v.length!=width) throw new IllegalArgumentException("Vector width mismatch");
        for(Rational[] row:pivots) if(row!=null) {
            Rational sum=Rational.ZERO;
            for(int c=0;c<width;c++) if(row[c].signum()!=0 && v[c].signum()!=0) sum=sum.add(row[c].multiply(v[c]));
            if(sum.signum()!=0) return false;
        }
        return true;
    }
}
