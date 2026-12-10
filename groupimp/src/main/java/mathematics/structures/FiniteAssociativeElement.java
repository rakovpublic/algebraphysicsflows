package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** An element of a supplied unital associative Q-algebra, in a basis whose first vector is 1. */
public final class FiniteAssociativeElement implements Serializable {
    private static final long serialVersionUID=1L;
    public static final class Presentation implements Serializable {
        private static final long serialVersionUID=1L;
        private final RationalTensor multiplication;
        private final int dimension;
        public Presentation(RationalTensor multiplication) {
            this.multiplication=Objects.requireNonNull(multiplication);
            List<Integer> s=multiplication.shape();
            if(s.size()!=3||!s.get(0).equals(s.get(1))||!s.get(1).equals(s.get(2))||s.get(0)<1) throw MathFailure.invalid("Multiplication tensor is [output,left,right], with equal positive dimensions");
            dimension=s.get(0);
            if(dimension>8) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Finite associative presentations support dimension<=8");
            for(int i=0;i<dimension;i++) for(int k=0;k<dimension;k++) {
                Rational expected=i==k?Rational.ONE:Rational.ZERO;
                if(!c(k,0,i).equals(expected)||!c(k,i,0).equals(expected)) throw MathFailure.invalid("Basis vector zero must be the two-sided unit");
            }
            for(int a=0;a<dimension;a++) for(int b=0;b<dimension;b++) for(int c=0;c<dimension;c++) for(int o=0;o<dimension;o++) {
                Rational left=Rational.ZERO,right=Rational.ZERO;
                for(int j=0;j<dimension;j++) { left=left.add(c(j,a,b).multiply(c(o,j,c))); right=right.add(c(j,b,c).multiply(c(o,a,j))); }
                if(!left.equals(right)) throw MathFailure.invalid("Supplied multiplication is not associative");
            }
        }
        public int dimension() { return dimension; }
        public RationalTensor tensor() { return multiplication; }
        public Rational c(int out,int left,int right) { return multiplication.get(out,left,right); }
        public FiniteAssociativeElement basis(int index) {
            if(index<0||index>=dimension) throw MathFailure.undefined("Algebra basis index out of range");
            Rational[] v=zeros(dimension); v[index]=Rational.ONE; return new FiniteAssociativeElement(this,new RationalVector(v));
        }
        public FiniteAssociativeElement zero() { return new FiniteAssociativeElement(this,new RationalVector(zeros(dimension))); }
        @Override public boolean equals(Object o) { return o instanceof Presentation&&multiplication.equals(((Presentation)o).multiplication); }
        @Override public int hashCode() { return multiplication.hashCode(); }
        @Override public String toString() { return "UnitalAssociative(Q,"+multiplication+")"; }
    }
    private final Presentation presentation;
    private final RationalVector coefficients;
    public FiniteAssociativeElement(Presentation presentation,RationalVector coefficients) {
        this.presentation=Objects.requireNonNull(presentation); this.coefficients=Objects.requireNonNull(coefficients);
        if(coefficients.dimension()!=presentation.dimension()) throw MathFailure.invalid("Associative coordinate dimension mismatch");
    }
    public static Rational[] zeros(int n) { Rational[] v=new Rational[n]; Arrays.fill(v,Rational.ZERO); return v; }
    public Presentation presentation() { return presentation; }
    public RationalVector coefficients() { return coefficients; }
    public int dimension() { return presentation.dimension(); }
    private void same(FiniteAssociativeElement b) { if(!presentation.equals(b.presentation)) throw MathFailure.undefined("Associative presentations differ"); }
    public FiniteAssociativeElement add(FiniteAssociativeElement b) { same(b); return new FiniteAssociativeElement(presentation,coefficients.add(b.coefficients)); }
    public FiniteAssociativeElement scale(Rational q) { return new FiniteAssociativeElement(presentation,coefficients.scale(q)); }
    public FiniteAssociativeElement multiply(FiniteAssociativeElement b) {
        same(b); Rational[] out=zeros(dimension());
        for(int i=0;i<dimension();i++) if(coefficients.get(i).signum()!=0) for(int j=0;j<dimension();j++) if(b.coefficients.get(j).signum()!=0)
            for(int k=0;k<dimension();k++) out[k]=out[k].add(coefficients.get(i).multiply(b.coefficients.get(j)).multiply(presentation.c(k,i,j)));
        return new FiniteAssociativeElement(presentation,new RationalVector(out));
    }
    public FiniteAssociativeElement commutator(FiniteAssociativeElement b) { return multiply(b).add(b.multiply(this).scale(Rational.of(-1))); }
    public RationalMatrix leftMatrix() {
        Rational[][] a=new Rational[dimension()][dimension()];
        for(int j=0;j<dimension();j++) { RationalVector v=multiply(presentation.basis(j)).coefficients; for(int i=0;i<dimension();i++) a[i][j]=v.get(i); }
        return new RationalMatrix(a);
    }
    public List<FiniteAssociativeElement> centerBasis() {
        int d=dimension(); Rational[][] equations=new Rational[d*d][d];
        for(int j=0;j<d;j++) for(int k=0;k<d;k++) for(int i=0;i<d;i++) equations[j*d+k][i]=presentation.c(k,i,j).subtract(presentation.c(k,j,i));
        List<FiniteAssociativeElement> out=new ArrayList<>(); for(RationalVector v:new RationalMatrix(equations).nullspace()) out.add(new FiniteAssociativeElement(presentation,v)); return Collections.unmodifiableList(out);
    }
    public FiniteAssociativeElement opposite() {
        int d=dimension(); Rational[] data=zeros(d*d*d);
        for(int o=0;o<d;o++) for(int a=0;a<d;a++) for(int b=0;b<d;b++) data[(o*d+a)*d+b]=presentation.c(o,b,a);
        return new FiniteAssociativeElement(new Presentation(new RationalTensor(new int[]{d,d,d},data)),coefficients);
    }
    /** Project to A/I after checking an independent proper two-sided ideal basis (matrix columns). */
    public FiniteAssociativeElement quotient(RationalMatrix ideal) {
        int d=dimension(),k=ideal.columns();
        if(ideal.rows()!=d||k>=d||ideal.rank()!=k) throw MathFailure.undefined("Ideal basis must be independent and proper");
        for(int j=0;j<k;j++) for(int i=0;i<d;i++) {
            FiniteAssociativeElement v=new FiniteAssociativeElement(presentation,ideal.column(j)),e=presentation.basis(i);
            if(appendRank(ideal,v.multiply(e).coefficients)>k||appendRank(ideal,e.multiply(v).coefficients)>k) throw MathFailure.undefined("Subspace is not a two-sided ideal");
        }
        List<RationalVector> basis=new ArrayList<>(); for(int j=0;j<k;j++) basis.add(ideal.column(j));
        if(appendRank(columns(basis),presentation.basis(0).coefficients)==k) throw MathFailure.undefined("The zero quotient has no nonzero unit in this presentation carrier");
        basis.add(presentation.basis(0).coefficients);
        for(int j=1;basis.size()<d&&j<d;j++) if(appendRank(columns(basis),presentation.basis(j).coefficients)>basis.size()) basis.add(presentation.basis(j).coefficients);
        RationalMatrix inverse=columns(basis).inverse(); int q=d-k; Rational[] tensor=zeros(q*q*q);
        for(int a=0;a<q;a++) for(int b=0;b<q;b++) {
            RationalVector product=inverse.multiply(new FiniteAssociativeElement(presentation,basis.get(k+a)).multiply(new FiniteAssociativeElement(presentation,basis.get(k+b))).coefficients);
            for(int o=0;o<q;o++) tensor[(o*q+a)*q+b]=product.get(k+o);
        }
        RationalVector transformed=inverse.multiply(coefficients); Rational[] v=zeros(q); for(int i=0;i<q;i++) v[i]=transformed.get(k+i);
        return new FiniteAssociativeElement(new Presentation(new RationalTensor(new int[]{q,q,q},tensor)),new RationalVector(v));
    }
    private static RationalMatrix columns(List<RationalVector> columns) {
        int n=columns.get(0).dimension(); Rational[][] a=new Rational[n][columns.size()]; for(int i=0;i<n;i++) for(int j=0;j<columns.size();j++) a[i][j]=columns.get(j).get(i); return new RationalMatrix(a);
    }
    private static int appendRank(RationalMatrix a,RationalVector v) { List<RationalVector> columns=new ArrayList<>(); for(int j=0;j<a.columns();j++) columns.add(a.column(j)); columns.add(v); return columns(columns).rank(); }
    public static Presentation truncatedPolynomial(int nilpotency) {
        if(nilpotency<1||nilpotency>8) throw MathFailure.undefined("Nilpotency order must be 1..8"); int d=nilpotency; Rational[] t=zeros(d*d*d);
        for(int i=0;i<d;i++) for(int j=0;i+j<d;j++) t[((i+j)*d+i)*d+j]=Rational.ONE;
        return new Presentation(new RationalTensor(new int[]{d,d,d},t));
    }
    public static Presentation matrixTwo() {
        Rational Z=Rational.ZERO,O=Rational.ONE;
        RationalMatrix[] b={RationalMatrix.identity(2),new RationalMatrix(new Rational[][]{{Z,O},{Z,Z}}),new RationalMatrix(new Rational[][]{{Z,Z},{O,Z}}),new RationalMatrix(new Rational[][]{{O,Z},{Z,Z}})};
        Rational[] t=zeros(64);
        for(int i=0;i<4;i++) for(int j=0;j<4;j++) { RationalMatrix p=b[i].multiply(b[j]); Rational[] v={p.get(1,1),p.get(0,1),p.get(1,0),p.get(0,0).subtract(p.get(1,1))}; for(int k=0;k<4;k++) t[(k*4+i)*4+j]=v[k]; }
        return new Presentation(new RationalTensor(new int[]{4,4,4},t));
    }
    public static FiniteAssociativeElement fromGroup(FiniteGroupHopf g) {
        if(g.isFunctionAlgebra()) throw MathFailure.undefined("Group basis has unit first; function-dual delta basis does not");
        int d=g.dimension(); if(d>8) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Group algebra presentation bound dimension<=8"); Rational[] t=zeros(d*d*d);
        for(int i=0;i<d;i++) for(int j=0;j<d;j++) { RationalVector v=g.basis(i).multiply(g.basis(j)).coefficients(); for(int k=0;k<d;k++) t[(k*d+i)*d+j]=v.get(k); }
        return new FiniteAssociativeElement(new Presentation(new RationalTensor(new int[]{d,d,d},t)),g.coefficients());
    }
    @Override public boolean equals(Object o) { return o instanceof FiniteAssociativeElement&&presentation.equals(((FiniteAssociativeElement)o).presentation)&&coefficients.equals(((FiniteAssociativeElement)o).coefficients); }
    @Override public int hashCode() { return Objects.hash(presentation,coefficients); }
    @Override public String toString() { return "FiniteAssociative("+presentation+","+coefficients+")"; }
}
