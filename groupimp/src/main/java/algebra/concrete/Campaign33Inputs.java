package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.analytic.RationalInterval;
import java.math.BigInteger;
import java.util.*;

/** Shared exact encodings for the campaign-33 analytic builders (vectors, coefficient tables and intervals on existing carriers). */
final class Campaign33Inputs {
    private Campaign33Inputs(){}
    static RationalVector vector(Rational... q) { return new RationalVector(q); }
    static RationalVector vector(List<Rational> q) { return new RationalVector(q.toArray(new Rational[0])); }
    static RationalVector ints(List<Integer> l) { Rational[] r=new Rational[l.size()]; for(int i=0;i<r.length;i++) r[i]=Rational.of(l.get(i)); return new RationalVector(r); }
    static RationalVector interval(RationalInterval i) { return vector(i.lo,i.hi); }
    static RationalMatrix rows(List<Rational[]> rows,int width) { if(rows.isEmpty()) { Rational[][] z=new Rational[1][width]; Arrays.fill(z[0],Rational.ZERO); return new RationalMatrix(z); } return new RationalMatrix(rows.toArray(new Rational[0][])); }
    /** Laurent coefficients from rows (k, Re c_k, Im c_k). */
    static SortedMap<Integer,RationalComplex> laurent(RationalMatrix m) { if(m.columns()!=3) throw MathFailure.undefined("Rows (k, Re, Im) required"); SortedMap<Integer,RationalComplex> c=new TreeMap<>();
        for(int i=0;i<m.rows();i++) { int k=Campaign32Inputs.integer(m.get(i,0)); if(Math.abs(k)>64) throw MathFailure.undefined("|k|<=64"); RationalComplex q=new RationalComplex(m.get(i,1),m.get(i,2)); RationalComplex old=c.get(k); q=old==null?q:old.add(q); if(q.real.signum()==0&&q.imaginary.signum()==0) c.remove(k); else c.put(k,q); }
        return c; }
    static RationalMatrix laurentRows(Map<Integer,RationalComplex> c) { List<Rational[]> r=new ArrayList<>(); for(Map.Entry<Integer,RationalComplex> e:c.entrySet()) r.add(new Rational[]{Rational.of(e.getKey()),e.getValue().real,e.getValue().imaginary}); return rows(r,3); }
    static BigInteger big(long n) { return BigInteger.valueOf(n); }
}
