package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;

/** Shared exact linear-algebra helpers over Q for campaign-32 carriers (zero-size safe wrappers of RationalMatrix). */
public final class ExactLinear {
    private ExactLinear() {}
    public static Rational[] zeros(int n) { Rational[] v=new Rational[n]; Arrays.fill(v,Rational.ZERO); return v; }
    public static RationalVector zeroVector(int n) { return new RationalVector(zeros(n)); }
    public static RationalVector unit(int n,int i) { Rational[] v=zeros(n); v[i]=Rational.ONE; return new RationalVector(v); }
    public static boolean isZero(RationalVector v) { for(int i=0;i<v.dimension();i++) if(v.get(i).signum()!=0) return false; return true; }
    /** Rank of the given row vectors, all of the same length n. */
    public static int rank(List<RationalVector> rows,int n) {
        if(rows.isEmpty()||n==0) return 0;
        Rational[][] a=new Rational[rows.size()][n];
        for(int i=0;i<rows.size();i++) { if(rows.get(i).dimension()!=n) throw MathFailure.invalid("Vector length mismatch"); for(int j=0;j<n;j++) a[i][j]=rows.get(i).get(j); }
        return new RationalMatrix(a).rank();
    }
    /** Basis of {x in Q^n : A x = 0} for a rows x n matrix given as Rational[][]; rows may be zero. */
    public static List<RationalVector> nullspace(Rational[][] a,int n) {
        if(n==0) return Collections.emptyList();
        if(a.length==0) { List<RationalVector> out=new ArrayList<>(); for(int i=0;i<n;i++) out.add(unit(n,i)); return out; }
        return new RationalMatrix(a).nullspace();
    }
    /** Row-reduced independent basis of span(vectors). */
    public static List<RationalVector> basis(List<RationalVector> vectors,int n) {
        List<RationalVector> out=new ArrayList<>(); int r=0;
        for(RationalVector v:vectors) { List<RationalVector> t=new ArrayList<>(out); t.add(v); int s=rank(t,n); if(s>r) { out.add(v); r=s; } }
        return out;
    }
    public static boolean inSpan(List<RationalVector> basis,RationalVector v,int n) {
        if(isZero(v)) return true; List<RationalVector> t=new ArrayList<>(basis); t.add(v); return rank(t,n)==rank(basis,n);
    }
    /** Coordinates c with sum c_i basis_i = v, basis independent; null when v is outside the span. */
    public static RationalVector coordinates(List<RationalVector> basis,RationalVector v,int n) {
        int k=basis.size(); if(k==0) return isZero(v)?new RationalVector():null;
        Rational[][] a=new Rational[n][k+1];
        for(int i=0;i<n;i++) { for(int j=0;j<k;j++) a[i][j]=basis.get(j).get(i); a[i][k]=v.get(i).negate(); }
        for(RationalVector s:new RationalMatrix(a).nullspace()) if(s.get(k).signum()!=0) { Rational[] c=new Rational[k]; for(int j=0;j<k;j++) c[j]=s.get(j).divide(s.get(k)); return new RationalVector(c); }
        return null;
    }
    public static RationalMatrix columns(List<RationalVector> cols,int n) {
        if(cols.isEmpty()) throw MathFailure.undefined("Empty column list has no positive matrix representation");
        Rational[][] a=new Rational[n][cols.size()]; for(int i=0;i<n;i++) for(int j=0;j<cols.size();j++) a[i][j]=cols.get(j).get(i); return new RationalMatrix(a);
    }
    public static List<RationalVector> columnsOf(RationalMatrix m) { List<RationalVector> out=new ArrayList<>(); for(int j=0;j<m.columns();j++) out.add(m.column(j)); return out; }
    public static RationalMatrix kronecker(RationalMatrix a,RationalMatrix b) {
        Rational[][] c=new Rational[a.rows()*b.rows()][a.columns()*b.columns()];
        for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) for(int k=0;k<b.rows();k++) for(int l=0;l<b.columns();l++) c[i*b.rows()+k][j*b.columns()+l]=a.get(i,j).multiply(b.get(k,l));
        return new RationalMatrix(c);
    }
    public static RationalMatrix zeroMatrix(int r,int c) { Rational[][] a=new Rational[r][c]; for(Rational[] row:a) Arrays.fill(row,Rational.ZERO); return new RationalMatrix(a); }
    /** Basis of the subspace spanned by the columns, extended to a basis of Q^n by standard vectors; first k columns span the subspace. */
    public static List<RationalVector> extendBasis(List<RationalVector> sub,int n) {
        List<RationalVector> out=new ArrayList<>(basis(sub,n));
        for(int i=0;i<n&&out.size()<n;i++) { RationalVector e=unit(n,i); if(!inSpan(out,e,n)) out.add(e); }
        return out;
    }
}
