package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.representation.*;
import java.math.BigInteger;
import java.util.*;

/** Shared exact encodings for the campaign-34 builders (non-associative structure, KO spectral data, BRST, Kähler-Dirac, invariants). */
final class Campaign34Inputs {
    private Campaign34Inputs(){}
    static List<Rational[]> rowList(RationalMatrix m) { List<Rational[]> r=new ArrayList<>(); for(int i=0;i<m.rows();i++) { Rational[] x=new Rational[m.columns()]; for(int j=0;j<x.length;j++) x[j]=m.get(i,j); r.add(x); } return r; }
    /** Basis rows; an empty basis is reported as undefined rather than encoded ambiguously. */
    static RationalMatrix basisRows(List<Rational[]> basis,String what) { if(basis.isEmpty()) throw MathFailure.undefined(what+" is the zero subspace"); return new RationalMatrix(basis.toArray(new Rational[0][])); }
    static RationalMatrix stack(List<RationalMatrix> blocks,String what) { if(blocks.isEmpty()) throw MathFailure.undefined(what+" is empty"); int c=blocks.get(0).columns(); List<Rational[]> r=new ArrayList<>(); for(RationalMatrix b:blocks) { if(b.columns()!=c) throw MathFailure.invalid("Blocks must share a width"); r.addAll(rowList(b)); } return new RationalMatrix(r.toArray(new Rational[0][])); }
    /** Vertical stack of square blocks of size = columns. */
    static List<RationalMatrix> blocks(RationalMatrix stacked) { int c=stacked.columns(); if(stacked.rows()%c!=0) throw MathFailure.invalid("Stacked square blocks need rows divisible by columns"); List<RationalMatrix> out=new ArrayList<>(); for(int b=0;b<stacked.rows()/c;b++) { Rational[][] x=new Rational[c][c]; for(int i=0;i<c;i++) for(int j=0;j<c;j++) x[i][j]=stacked.get(b*c+i,j); out.add(new RationalMatrix(x)); } return out; }
    /** Complex N x N matrix from an N x 2N rational matrix [Re | Im]. */
    static ComplexRationalMatrix complex(RationalMatrix m) { int n=m.rows(); if(m.columns()!=2*n) throw MathFailure.invalid("Complex matrices are encoded as N x 2N [Re | Im]"); Rational[][] re=new Rational[n][n],im=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { re[i][j]=m.get(i,j); im[i][j]=m.get(i,n+j); } return new ComplexRationalMatrix(new RationalMatrix(re),new RationalMatrix(im)); }
    static RationalMatrix encode(ComplexRationalMatrix c) { int n=c.rows(); Rational[][] r=new Rational[n][2*n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { r[i][j]=c.realPart().get(i,j); r[i][n+j]=c.imaginaryPart().get(i,j); } return new RationalMatrix(r); }
    /** Vertical stack of complex N x 2N blocks. */
    static List<ComplexRationalMatrix> complexBlocks(RationalMatrix stacked) { int n=stacked.columns()/2; if(stacked.columns()!=2*n||n==0||stacked.rows()%n!=0) throw MathFailure.invalid("Stacked complex blocks need an N x 2N block shape"); List<ComplexRationalMatrix> out=new ArrayList<>(); for(int b=0;b<stacked.rows()/n;b++) { Rational[][] x=new Rational[n][2*n]; for(int i=0;i<n;i++) for(int j=0;j<2*n;j++) x[i][j]=stacked.get(b*n+i,j); out.add(complex(new RationalMatrix(x))); } return out; }
    static RationalVector ints(int... a) { Rational[] r=new Rational[a.length]; for(int i=0;i<a.length;i++) r[i]=Rational.of(a[i]); return new RationalVector(r); }
    static int integer(Rational q,String what) { if(!q.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid(what+" must be an integer"); return q.numerator().intValueExact(); }
    static int small(BigInteger k,int lo,int hi,String what) { if(k.compareTo(BigInteger.valueOf(lo))<0||k.compareTo(BigInteger.valueOf(hi))>0) throw MathFailure.undefined(what+" must be "+lo+".."+hi); return k.intValueExact(); }
    static Rational[] array(RationalVector v) { Rational[] r=new Rational[v.dimension()]; for(int i=0;i<r.length;i++) r[i]=v.get(i); return r; }
    /** Structure matrix: row i*n+j holds the coordinates of e_i e_j. */
    static SparseAlgebra fromStructure(RationalMatrix m) { int n=m.columns(); if(m.rows()!=n*n) throw MathFailure.invalid("Structure matrix must be n^2 x n"); Rational[][][] c=new Rational[n][n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) c[i][j][k]=m.get(i*n+j,k); return new SparseAlgebra("structure("+n+")",c); }
    static RationalMatrix structure(SparseAlgebra a) { int n=a.dimension(); Rational[][] r=new Rational[n*n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) r[i*n+j][k]=a.coefficient(i,j,k); return new RationalMatrix(r); }
    static RationalMatrix spectrumRows(SortedMap<Rational,Integer> s) { if(s.isEmpty()) throw MathFailure.undefined("Spectrum has no rational eigenvalues"); Rational[][] r=new Rational[s.size()][]; int t=0; for(Map.Entry<Rational,Integer> e:s.entrySet()) r[t++]=new Rational[]{e.getKey(),Rational.of(e.getValue())}; return new RationalMatrix(r); }
    /** Codes: REAL 1, COMPLEX 2, QUATERNIONIC 4, REAL_SPLIT 5, NOT_DIVISION 6, UNDETERMINED 0. */
    static BigInteger typeCode(DivisionAlgebraType t) { switch(t.type) { case REAL: return BigInteger.ONE; case COMPLEX: return BigInteger.valueOf(2); case QUATERNIONIC: return BigInteger.valueOf(4); case REAL_SPLIT: return BigInteger.valueOf(5); case NOT_DIVISION: return BigInteger.valueOf(6); default: return BigInteger.ZERO; } }
    static SparseAlgebra.Identity identity(BigInteger k) { SparseAlgebra.Identity[] v=SparseAlgebra.Identity.values(); return v[small(k,0,v.length-1,"Identity index")]; }
    static SparseAlgebra.Variety variety(BigInteger k) { SparseAlgebra.Variety[] v=SparseAlgebra.Variety.values(); return v[small(k,0,v.length-1,"Variety index")]; }
    static SparseAlgebra.Nucleus nucleus(BigInteger k) { SparseAlgebra.Nucleus[] v=SparseAlgebra.Nucleus.values(); return v[small(k,0,v.length-1,"Nucleus index")]; }
}
