package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.structures.ExactLinear;
import mathematics.numbers.Rational;
import java.math.BigInteger;
import java.util.*;

/** Shared exact input decoding for the campaign-32 builders (integer indices and index lists carried by existing carriers). */
final class Campaign32Inputs {
    private Campaign32Inputs(){}
    static int index(BigInteger n,int bound) { if(n.signum()<0||n.compareTo(BigInteger.valueOf(bound))>0) throw MathFailure.undefined("Index must be 0.."+bound); return n.intValueExact(); }
    static int integer(Rational q) { if(!q.denominator().equals(BigInteger.ONE)||q.numerator().bitLength()>30) throw MathFailure.undefined("Integral entry required"); return q.numerator().intValueExact(); }
    static int[] ints(RationalVector v) { int[] a=new int[v.dimension()]; for(int i=0;i<a.length;i++) a[i]=integer(v.get(i)); return a; }
    static int[] pair(RationalVector v) { if(v.dimension()!=2) throw MathFailure.undefined("Exactly two integers are required"); return ints(v); }
    static List<RationalVector> columns(RationalMatrix m) { return ExactLinear.columnsOf(m); }
    static RationalMatrix matrixOf(List<RationalVector> cols,int n) { if(cols.isEmpty()) throw MathFailure.undefined("Empty column list"); return ExactLinear.columns(cols,n); }
    static BigInteger nat(int n) { return BigInteger.valueOf(n); }
}
